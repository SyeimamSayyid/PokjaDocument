import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.llm.keyword.LlmKeywords as LLM
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser(null)

WebUI.navigateToUrl('https://pokja-document.vercel.app/')

WebUI.click(findTestObject('Page_E-POKJA HUKER  Hubungan  Kerja Sama/span_Daftar Sekarang'))

WebUI.click(findTestObject('Page_E-POKJA HUKER  Hubungan  Kerja Sama/a_1 rencana kerja sama dibuka untuk pendaftaran'))

WebUI.setText(findTestObject('Page_E-POKJA HUKER  Hubungan  Kerja Sama/input_Contoh_ Universitas Hasanuddin'), 'Unm')

WebUI.setText(findTestObject('Page_E-POKJA HUKER  Hubungan  Kerja Sama/input_Contoh_ Teknik Informatika'), 'JTIK')

WebUI.setText(findTestObject('Page_E-POKJA HUKER  Hubungan  Kerja Sama/input_Nama lengkap penanggung jawab'), 'Syekh Imam')

WebUI.setText(findTestObject('Page_E-POKJA HUKER  Hubungan  Kerja Sama/input_emailinstitusi.id'), 'sayyidopimam@gmail.com')

WebUI.setText(findTestObject('Page_E-POKJA HUKER  Hubungan  Kerja Sama/input_081234567890'), '081243424146')

WebUI.setText(findTestObject('Page_E-POKJA HUKER  Hubungan  Kerja Sama/textarea_Jelaskan tujuan bergabung dan kontribus'), 
    'Nope')

WebUI.click(findTestObject('Page_E-POKJA HUKER  Hubungan  Kerja Sama/div_import url(https_fonts.googleapis.com_css2'))

WebUI.click(findTestObject('Page_E-POKJA HUKER  Hubungan  Kerja Sama/button_Daftar Sekarang'))

WebUI.click(findTestObject('Page_E-POKJA HUKER  Hubungan  Kerja Sama/button_Salin Kode'))

