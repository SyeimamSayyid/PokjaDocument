import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// Test object dinamis khusus untuk input file (tidak bergantung pada Object Repository)
TestObject inputFile = new TestObject('inputFile')
inputFile.addProperty('xpath', ConditionType.EQUALS, "(//input[@type='file'])[1]")

// 1. Buka browser dan halaman
WebUI.openBrowser('')
WebUI.maximizeWindow()
WebUI.navigateToUrl('https://pokja-document.vercel.app/')

// 2. Klik tombol Ajukan Kerja Sama
WebUI.waitForElementClickable(findTestObject('Page_E-POKJA HUKER  Hubungan  Kerja Sama/button_Ajukan Kerja Sama'), 10)
WebUI.click(findTestObject('Page_E-POKJA HUKER  Hubungan  Kerja Sama/button_Ajukan Kerja Sama'))

// 3. Isi data instansi dan tujuan
WebUI.waitForElementVisible(findTestObject('Page_E-POKJA HUKER  Hubungan  Kerja Sama/input_Contoh_ Universitas Hasanuddin'), 10)
WebUI.setText(findTestObject('Page_E-POKJA HUKER  Hubungan  Kerja Sama/input_Contoh_ Universitas Hasanuddin'), 'Universitas Negeri Makassar')

WebUI.setText(findTestObject('Page_E-POKJA HUKER  Hubungan  Kerja Sama/textarea_Jelaskan tujuan, ruang lingkup, dan man'), 'Uji coba 1')

// 4. Upload dokumen (file harus ada di folder Data Files project)
// Jangan klik area "Tarik letakkan..." karena membuka dialog file Windows dan membuat test macet
WebUI.waitForElementPresent(inputFile, 10)
WebUI.uploadFile(inputFile, RunConfiguration.getProjectDir() + '/Data Files/Blackbox 1.docx')
WebUI.delay(2)

// 5. Isi data penanggung jawab
WebUI.click(findTestObject('Page_E-POKJA HUKER  Hubungan  Kerja Sama/div_import url(https_fonts.googleapis.com_css2_1'))

WebUI.setText(findTestObject('Page_E-POKJA HUKER  Hubungan  Kerja Sama/input_Nama lengkap penanggung jawab'), 'Syekh Imam')
WebUI.setText(findTestObject('Page_E-POKJA HUKER  Hubungan  Kerja Sama/input_emailinstitusi.go.id'), 'syeikhimam313@gmail.com')
WebUI.setText(findTestObject('Page_E-POKJA HUKER  Hubungan  Kerja Sama/input_081234567890'), '081243241465')

// 6. Kirim pengajuan
WebUI.click(findTestObject('Page_E-POKJA HUKER  Hubungan  Kerja Sama/button_Kirim Pengajuan'))

// 7. Verifikasi hasil (sesuaikan teks dengan yang muncul di aplikasi)
WebUI.waitForElementClickable(findTestObject('Page_E-POKJA HUKER  Hubungan  Kerja Sama/button_Salin Kode'), 15)
WebUI.verifyElementPresent(findTestObject('Page_E-POKJA HUKER  Hubungan  Kerja Sama/button_Salin Kode'), 10, FailureHandling.STOP_ON_FAILURE)
WebUI.click(findTestObject('Page_E-POKJA HUKER  Hubungan  Kerja Sama/button_Salin Kode'))

// 8. Tutup browser
WebUI.closeBrowser()