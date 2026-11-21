import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// ===== A-02 Login admin dengan password salah =====
// Hasil yang diharapkan: login ditolak disertai pesan kesalahan

String halaman = 'Page_E-POKJA HUKER  Hubungan  Kerja Sama/'

TestObject pilihAdmin = new TestObject('pilihAdmin')
pilihAdmin.addProperty('xpath', ConditionType.EQUALS, "//button[contains(normalize-space(.), 'Login sebagai Admin')]")

// Pesan error: cocok dengan salah satu kata kunci (tidak peka huruf besar/kecil)
// Hanya elemen yang paling dalam (tanpa anak elemen) yang dicocokkan
String lower = "translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz')"
TestObject pesan = new TestObject('pesan')
pesan.addProperty('xpath', ConditionType.EQUALS,
    "//*[not(*) and (contains(" + lower + ", 'salah') or contains(" + lower + ", 'gagal') or " +
    "contains(" + lower + ", 'tidak valid') or contains(" + lower + ", 'terlalu banyak'))]")

TestObject body = new TestObject('body')
body.addProperty('xpath', ConditionType.EQUALS, '//body')

WebUI.openBrowser('')
WebUI.maximizeWindow()
WebUI.navigateToUrl('https://pokja-document.vercel.app/')
WebUI.click(findTestObject(halaman + 'button_Masuk ke Sistem'))
WebUI.click(pilihAdmin)
WebUI.setText(findTestObject(halaman + 'input_input'), 'pokjabnnp@gmail.com')
WebUI.setText(findTestObject(halaman + 'input_password'), 'PasswordSalah123')
WebUI.click(findTestObject(halaman + 'button_Masuk'))

WebUI.comment('A-02 Login admin dengan password salah')

// Tunggu pesan muncul, lalu tampilkan teks halaman di Console untuk memastikan pesan aslinya
WebUI.delay(2)
println('TEKS HALAMAN: ' + WebUI.getText(body))

WebUI.verifyElementPresent(pesan, 10, FailureHandling.CONTINUE_ON_FAILURE)

// Buat folder bukti jika belum ada, lalu ambil screenshot saat pesan masih tampil
new File('C:/Bot/BNN Project/bukti').mkdirs()
WebUI.takeScreenshot('C:/Bot/BNN Project/bukti/A-02.png')

// Pastikan tidak masuk ke halaman admin
WebUI.verifyTextNotPresent('Kelola Pengajuan', false, FailureHandling.CONTINUE_ON_FAILURE)

WebUI.closeBrowser()