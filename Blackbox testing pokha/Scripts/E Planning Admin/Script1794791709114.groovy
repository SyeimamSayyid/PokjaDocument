import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.Keys as Keys

String halaman = 'Page_E-POKJA HUKER  Hubungan  Kerja Sama/'

// Isi input date via JavaScript (format nilai: yyyy-MM-dd, tampil sebagai dd/MM/yyyy)
def isiTanggal = { int urutan, String iso ->
    TestObject tgl = new TestObject('tgl' + urutan)
    tgl.addProperty('xpath', ConditionType.EQUALS, "(//input[@type='date'])[" + urutan + "]")
    WebUI.waitForElementVisible(tgl, 10)
    WebUI.executeJavaScript(
        "var el = arguments[0];" +
        "Object.getOwnPropertyDescriptor(HTMLInputElement.prototype, 'value').set.call(el, arguments[1]);" +
        "el.dispatchEvent(new Event('input', {bubbles: true}));" +
        "el.dispatchEvent(new Event('change', {bubbles: true}));",
        [WebUI.findWebElement(tgl), iso])
}

WebUI.openBrowser('')
WebUI.maximizeWindow()
WebUI.navigateToUrl('https://pokja-document.vercel.app/')

// Login admin
WebUI.click(findTestObject(halaman + 'button_Masuk ke Sistem'))
WebUI.click(findTestObject(halaman + 'div_Login sebagai Admin'))
WebUI.setText(findTestObject(halaman + 'input_input'), 'pokjabnnp@gmail.com')
WebUI.setEncryptedText(findTestObject(halaman + 'input_password'), 'hUKwJTbofgPU9eVlw/CnDQ==')
WebUI.sendKeys(findTestObject(halaman + 'input_password'), Keys.chord(Keys.ENTER))

// Buka E-Planning dan form kegiatan baru
WebUI.click(findTestObject(halaman + 'a_E-Planning'))
WebUI.click(findTestObject(halaman + 'button_Kegiatan Baru'))

// Divisi (pilih 4)
WebUI.click(findTestObject(halaman + 'button_Pencegahan'))
WebUI.click(findTestObject(halaman + 'button_Rehabilitasi'))
WebUI.click(findTestObject(halaman + 'button_Pemberantasan'))
WebUI.click(findTestObject(halaman + 'button_Pemberdayaan'))

// Judul, deskripsi, kuota, wilayah
WebUI.setText(findTestObject(halaman + 'input_Contoh_ Sosialisasi P4GN di Kampus'), 'Sosialisasi P4GN di Kampus UNM')
WebUI.setText(findTestObject(halaman + 'textarea_Jelaskan kegiatan secara singkat'), 'Uji coba')
WebUI.setText(findTestObject(halaman + 'input_number'), '1')
WebUI.setText(findTestObject(halaman + 'input_Contoh_ Makassar'), 'Makassar')

// Tanggal (sama dengan tampilan: 27/11/2026, 16/07/2027, 30/11/2026, 04/12/2027)
isiTanggal(1, '2026-11-27')   // Tanggal Mulai Kegiatan
isiTanggal(2, '2027-07-16')   // Tanggal Target Kegiatan

// Masa Berlaku MOU/PKS (pilih PKS dulu bila bagian ini baru muncul setelahnya)
WebUI.click(findTestObject(halaman + 'div_Masa Berlaku MOU_PKS'))
isiTanggal(3, '2026-11-30')   // Tanggal Ditetapkan
isiTanggal(4, '2027-12-04')   // Tanggal Berakhir

WebUI.click(findTestObject(halaman + 'button_Buat Kegiatan'))