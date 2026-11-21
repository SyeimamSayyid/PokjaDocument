import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// ===== Pengajuan kerja sama gagal (data tidak valid) =====
// Hasil yang diharapkan: pengajuan ditolak, pesan validasi tampil, kode pengajuan tidak dibuat

String halaman = 'Page_E-POKJA HUKER  Hubungan  Kerja Sama/'
String bukti = 'C:/Bot/BNN Project/bukti/'
new File(bukti).mkdirs()

// Cek file uji: harus lebih dari 1 MB (1.048.576 byte)
String pathFile = RunConfiguration.getProjectDir() + '/Data Files/Blackbox 2.docx'
File f = new File(pathFile)
println('FILE ADA: ' + f.exists() + ' | UKURAN (byte): ' + f.length())
if (f.length() <= 1048576) {
    println('PERINGATAN: Blackbox 2.docx tidak lebih dari 1 MB, pesan "File terlalu besar" tidak akan muncul!')
}

// Test object dinamis
TestObject inputFile = new TestObject('inputFile')
inputFile.addProperty('xpath', ConditionType.EQUALS, "(//input[@type='file'])[1]")

TestObject tombolSalinKode = new TestObject('tombolSalinKode')
tombolSalinKode.addProperty('xpath', ConditionType.EQUALS, "//button[contains(normalize-space(.), 'Salin Kode')]")

TestObject body = new TestObject('body')
body.addProperty('xpath', ConditionType.EQUALS, '//body')

// 1. Buka aplikasi dan form pengajuan
WebUI.openBrowser('')
WebUI.maximizeWindow()
WebUI.navigateToUrl('https://pokja-document.vercel.app/')
WebUI.click(findTestObject(halaman + 'button_Ajukan Kerja Sama'))

// 2. Isi data instansi
WebUI.setText(findTestObject(halaman + 'input_Contoh_ Universitas Hasanuddin'), 'Universitas Negeri Makassar')
WebUI.setText(findTestObject(halaman + 'textarea_Jelaskan tujuan, ruang lingkup, dan man'), 'Uji coba 2')

// 3. Upload file melebihi batas
WebUI.waitForElementPresent(inputFile, 10)
WebUI.uploadFile(inputFile, pathFile)
WebUI.delay(2)
WebUI.verifyTextPresent('terlalu besar', false, FailureHandling.CONTINUE_ON_FAILURE)

// 4. Isi kontak dengan data tidak valid
WebUI.setText(findTestObject(halaman + 'input_emailinstitusi.go.id'), 'syeikhimam@gmail.com')
WebUI.setText(findTestObject(halaman + 'input_Nama lengkap penanggung jawab'), '12345678')
WebUI.setText(findTestObject(halaman + 'input_081234567890'), '1234')
WebUI.setText(findTestObject(halaman + 'input_081234567890_1'), '12345678')

// 5. Kirim pengajuan
WebUI.click(findTestObject(halaman + 'button_Kirim Pengajuan'))
WebUI.delay(1)

// 6. Verifikasi penolakan
WebUI.comment('Pengajuan gagal: file > 1MB dan nomor WhatsApp tidak valid')
println('TEKS HALAMAN: ' + WebUI.getText(body))

WebUI.verifyTextPresent('10-12', false, FailureHandling.CONTINUE_ON_FAILURE)
WebUI.verifyElementNotPresent(tombolSalinKode, 3, FailureHandling.CONTINUE_ON_FAILURE)

WebUI.takeScreenshot(bukti + 'Pengajuan-gagal.png')

WebUI.closeBrowser()