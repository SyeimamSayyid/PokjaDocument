import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// ===== Melihat daftar dan detail kegiatan di halaman publik =====
// Hasil yang diharapkan: tab Aktif, Proses Implementasi, dan Telah Selesai tampil; detail kegiatan bisa dibuka

String bukti = 'C:/Bot/BNN Project/bukti/'
new File(bukti).mkdirs()

// Helper: test object dinamis berdasarkan XPath
def obj = { String nama, String xpath ->
    TestObject t = new TestObject(nama)
    t.addProperty('xpath', ConditionType.EQUALS, xpath)
    return t
}

// Helper: klik tab/tombol berdasarkan teks (tahan terhadap teks yang terpecah)
def klikTombol = { String teks ->
    TestObject t = obj('btn',
        "(//button[contains(normalize-space(.), '" + teks + "')] | " +
        "//*[@role='tab'][contains(normalize-space(.), '" + teks + "')] | " +
        "//a[contains(normalize-space(.), '" + teks + "')])[1]")
    WebUI.waitForElementClickable(t, 15)
    WebUI.click(t)
    WebUI.delay(5)
}

def keBeranda = {
    TestObject t = obj('beranda', "//a[contains(normalize-space(.), 'Beranda')]")
    WebUI.waitForElementClickable(t, 10)
    WebUI.click(t)
    WebUI.delay(5)
}

TestObject body = obj('body', '//body')
TestObject kartuPertama = obj('kartuPertama', "(//*[normalize-space(text())='MOU' or normalize-space(text())='PKS'])[1]")

// 1. Buka aplikasi
WebUI.openBrowser('')
WebUI.maximizeWindow()
WebUI.navigateToUrl('https://pokja-document.vercel.app/')
WebUI.delay(3)

// 2. Buka daftar kegiatan, tab Aktif (jeda 5 detik di dalam klikTombol)
klikTombol('Kegiatan')
klikTombol('Aktif')
WebUI.verifyTextPresent('MOU', false, FailureHandling.OPTIONAL)
WebUI.takeScreenshot(bukti + 'Kegiatan-aktif.png')

// 3. Buka detail kegiatan pertama
WebUI.waitForElementClickable(kartuPertama, 10)
WebUI.click(kartuPertama)
WebUI.delay(5)
println('TEKS HALAMAN (detail aktif): ' + WebUI.getText(body))
WebUI.takeScreenshot(bukti + 'Kegiatan-detail-aktif.png')

// 4. Kembali ke beranda, buka tab Proses Implementasi
keBeranda()
klikTombol('Proses Implementasi')
WebUI.takeScreenshot(bukti + 'Kegiatan-proses-implementasi.png')

// 5. Buka detail kegiatan, buka bagian narasi
WebUI.waitForElementClickable(kartuPertama, 10)
WebUI.click(kartuPertama)
WebUI.delay(5)

println('TEKS HALAMAN (detail proses): ' + WebUI.getText(body))

TestObject narasi = obj('narasi',
    "(//*[contains(translate(normalize-space(text()), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'narasi')])[1]")

if (WebUI.waitForElementPresent(narasi, 10, FailureHandling.OPTIONAL)) {
    WebUI.scrollToElement(narasi, 5)
    WebUI.click(narasi, FailureHandling.OPTIONAL)
    WebUI.delay(5)
    WebUI.comment('Bagian narasi kegiatan ditemukan dan dibuka')
} else {
    WebUI.comment('Bagian narasi tidak ditemukan, cek screenshot dan TEKS HALAMAN')
}

WebUI.takeScreenshot(bukti + 'Kegiatan-narasi.png')

// 6. Kembali ke beranda, buka tab Telah Selesai
keBeranda()
klikTombol('Telah Selesai')
WebUI.takeScreenshot(bukti + 'Kegiatan-telah-selesai.png')

WebUI.closeBrowser()