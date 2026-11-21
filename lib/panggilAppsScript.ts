// lib/panggilAppsScript.ts
// Dipakai oleh halaman ('use client') yang memanggil web app Apps Script
// LANGSUNG dari peramban (unggah berkas besar tanpa lewat Vercel).
//
// Pengamanan keempat (Tabel 3.27): sebelum memanggil Apps Script, peramban
// meminta TOKEN UNGGAH sekali pakai berumur pendek ke /api/apps-script/token.
// Rute itu memeriksa sesi dan peran dulu. Apps Script menolak permintaan
// tanpa token, dengan token kedaluwarsa, atau dengan token yang sudah dipakai.

export interface HasilAppsScript {
  success?: boolean;
  message?: string;
  error?: string;
  fileId?: string;
  fileUrl?: string;
  namaFile?: string;
  [key: string]: unknown;
}

export async function panggilAppsScript(
  action: string,
  data: Record<string, unknown>
): Promise<HasilAppsScript> {
  const url = process.env.NEXT_PUBLIC_APPS_SCRIPT_WEBAPP_URL;
  if (!url) throw new Error('URL Apps Script belum dikonfigurasi (NEXT_PUBLIC_APPS_SCRIPT_WEBAPP_URL).');

  // 1) Minta token unggah ke server (sesi & peran diperiksa di sana)
  const t = await fetch('/api/apps-script/token', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ action }),
  });
  const td = await t.json().catch(() => ({} as { token?: string; message?: string }));
  if (!t.ok || !td.token) throw new Error(td.message || 'Gagal mendapatkan token unggah.');

  // 2) Kirim ke Apps Script bersama token.
  // Content-Type text/plain SENGAJA: Apps Script tidak menangani preflight
  // OPTIONS, jadi application/json akan diblokir CORS oleh peramban.
  const r = await fetch(url, {
    method: 'POST',
    headers: { 'Content-Type': 'text/plain;charset=utf-8' },
    body: JSON.stringify({ ...data, action, token: td.token }),
    redirect: 'follow',
  });
  return (await r.json()) as HasilAppsScript;
}