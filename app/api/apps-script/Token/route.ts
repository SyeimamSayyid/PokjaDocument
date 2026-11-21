// app/api/apps-script/token/route.ts
// Pengamanan keempat (Tabel 3.27) — PENERBIT TOKEN UNGGAH.
// Peramban yang ingin memanggil web app Apps Script secara langsung harus
// meminta token di sini dulu. Token hanya diberikan kepada pengguna yang
// sudah login dengan peran yang diizinkan, berlaku 10 menit, dan hanya
// bisa dipakai SATU KALI (dicatat oleh Apps Script).
//
// Format token: <action>.<kedaluwarsa_unix>.<nonce>.<tanda_tangan_hex>
// tanda_tangan = HMAC-SHA256(APPS_SCRIPT_SECRET, "<action>.<kedaluwarsa>.<nonce>")

import { NextRequest, NextResponse } from 'next/server';
import { jwtVerify } from 'jose';
import { createHmac, randomUUID } from 'crypto';

export const runtime = 'nodejs';

const SESSION_COOKIE = 'paktasign_session';   // sama dengan SESSION_COOKIE di file sesi
const UMUR_TOKEN_DETIK = 10 * 60;             // 10 menit

// Action yang boleh dipanggil langsung dari peramban + peran yang diizinkan.
const AKSI_DIIZINKAN: Record<string, string[]> = {
  uploadScanTtdBasah: ['admin', 'superadmin'],
  hapusScanTtdBasah:  ['admin', 'superadmin'],
  uploadArsipDokumen: ['admin', 'superadmin'],
};

export async function POST(req: NextRequest) {
  const rahasia = process.env.APPS_SCRIPT_SECRET;
  const jwtSecret = process.env.JWT_SECRET;
  if (!rahasia || !jwtSecret) {
    return NextResponse.json({ message: 'Konfigurasi server belum lengkap (APPS_SCRIPT_SECRET).' }, { status: 500 });
  }

  // 1) Periksa sesi login
  const sesi = req.cookies.get(SESSION_COOKIE)?.value;
  if (!sesi) {
    return NextResponse.json({ message: 'Tidak diizinkan. Silakan login.' }, { status: 401 });
  }
  let role = '';
  try {
    const { payload } = await jwtVerify(sesi, new TextEncoder().encode(jwtSecret));
    role = String(payload.role || '');
  } catch {
    return NextResponse.json({ message: 'Sesi tidak valid. Silakan login ulang.' }, { status: 401 });
  }

  // 2) Periksa action dan peran
  let action = '';
  try {
    const body = await req.json();
    action = String(body?.action || '');
  } catch { /* body kosong / bukan JSON */ }

  const peranBoleh = AKSI_DIIZINKAN[action];
  if (!peranBoleh) {
    return NextResponse.json({ message: 'Aksi tidak dikenal.' }, { status: 400 });
  }
  if (!peranBoleh.includes(role)) {
    return NextResponse.json({ message: 'Peran Anda tidak diizinkan untuk aksi ini.' }, { status: 403 });
  }

  // 3) Terbitkan token sekali pakai
  const kedaluwarsa = Math.floor(Date.now() / 1000) + UMUR_TOKEN_DETIK;
  const nonce = randomUUID().replace(/-/g, '');
  const isi = `${action}.${kedaluwarsa}.${nonce}`;
  const tandaTangan = createHmac('sha256', rahasia).update(isi, 'utf8').digest('hex');

  return NextResponse.json(
    { token: `${isi}.${tandaTangan}`, berlakuSampai: kedaluwarsa },
    { headers: { 'Cache-Control': 'no-store' } }
  );
}