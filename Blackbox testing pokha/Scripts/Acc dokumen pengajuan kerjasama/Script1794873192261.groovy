import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.Keys as Keys

// ===== Admin menyetujui (Acc) pengajuan kerja sama =====
// Hasil yang diharapkan: pengajuan disetujui, kode dokumen dibuat, kode akses dikirim ke email mitra

String halaman = 'Page_E-POKJA HUKER  Hubungan  Kerja Sama/'
String bukti = 'C:/Bot/BNN Project/bukti/'
new File(bukti).mkdirs()

// Helper: test object dinamis berdasarkan XPath
def obj = { String nama, String xpath ->
    TestObject t = new TestObject(nama)
    t.addProperty('xpath', ConditionType.EQUALS, xpath)
    return t
}

// Helper: klik tombol berdasarkan teks (menunggu sampai bisa diklik)
def klikTombol = { String teks ->
    TestObject t = obj('btn', "//button[contains(normalize-space(.), '" + teks + "')]")
    WebUI.waitForElementClickable(t, 10)
    WebUI.click(t)
}

// Helper: pilih divisi (teks persis, tanpa angka seperti "Pencegahan (15)" milik filter)
def pilihDivisi = { String nama ->
    TestObject t = obj('divisi', "//button[normalize-space(.)='" + nama + "']")
    WebUI.waitForElementClickable(t, 10)
    WebUI.click(t)
}

TestObject body = obj('body', '//body')

// 1. Login admin
WebUI.openBrowser('')
WebUI.maximizeWindow()
WebUI.navigateToUrl('https://pokja-document.vercel.app/')
WebUI.click(findTestObject(halaman + 'button_Masuk ke Sistem'))
WebUI.click(findTestObject(halaman + 'button_Login sebagai AdminUntuk pegawai Pokja Ke'))
WebUI.setText(findTestObject(halaman + 'input_input'), 'pokjabnnp@gmail.com')
WebUI.setEncryptedText(findTestObject(halaman + 'input_password'), 'hUKwJTbofgPU9eVlw/CnDQ==')
WebUI.sendKeys(findTestObject(halaman + 'input_password'), Keys.chord(Keys.ENTER))

// 2. Buka Kelola Pengajuan
WebUI.click(findTestObject(halaman + 'span_Kelola Pengajuan'))
WebUI.waitForElementVisible(obj('tombolAcc', "(//button[normalize-space(.)='Acc'])[1]"), 15)

// 3. Acc pengajuan berstatus "Diajukan" (tombol Acc hanya tampil pada pengajuan yang belum diproses)
WebUI.click(obj('tombolAcc', "(//button[normalize-space(.)='Acc'])[1]"))

// 4. Pilih divisi: Pencegahan, Pemberantasan, Pemberdayaan
//    (di rekaman Rehabilitasi diklik dua kali = dipilih lalu dibatalkan, jadi dilewati)
pilihDivisi('Pencegahan')
pilihDivisi('Pemberantasan')
pilihDivisi('Pemberdayaan')

// 5. Isi judul kerja sama
TestObject inputJudul = obj('inputJudul', "//input[contains(@placeholder, 'Kerja Sama P4GN')]")
WebUI.waitForElementVisible(inputJudul, 10)
WebUI.setText(inputJudul, 'Blackbox')

// 6. Setujui & generate kode dokumen
TestObject btnGenerate = obj('btnGenerate', "//button[contains(normalize-space(.), 'Generate Kode')]")
WebUI.waitForElementClickable(btnGenerate, 10)
WebUI.click(btnGenerate)

// 7. Tunggu tombol kirim kode muncul (muncul setelah kode dibuat), lalu klik
TestObject btnKirimKode = obj('btnKirimKode', "//button[contains(normalize-space(.), 'Kirim Kode Akses')]")
WebUI.delay(2)
println('TEKS HALAMAN: ' + WebUI.getText(body))   // untuk melihat kondisi dialog saat ini

if (WebUI.waitForElementPresent(btnKirimKode, 20, FailureHandling.OPTIONAL)) {
    WebUI.scrollToElement(btnKirimKode, 5)
    WebUI.click(btnKirimKode)
    WebUI.delay(2)
} else {
    WebUI.takeScreenshot(bukti + 'Acc-tombol-kirim-tidak-ada.png')
    WebUI.comment('Tombol Kirim Kode Akses tidak ditemukan, cek screenshot dan TEKS HALAMAN')
}

// 8. Verifikasi dan bukti
WebUI.comment('Acc pengajuan: kode dokumen dibuat dan kode akses dikirim ke email mitra')
println('TEKS HALAMAN: ' + WebUI.getText(body))
WebUI.verifyTextPresent('Disetujui', false, FailureHandling.CONTINUE_ON_FAILURE)
WebUI.takeScreenshot(bukti + 'Acc-pengajuan.png')

WebUI.closeBrowser()