import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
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

WebUI.openBrowser('https://hangtruyen.net/')

WebUI.maximizeWindow()

WebUI.click(findTestObject('Page_Trang RANDOM/a_RANDOM'))

WebUI.click(findTestObject('Page_Trang RANDOM/span_Truyen'))

WebUI.delay(3)

WebUI.scrollToElement(findTestObject('Page_Trang RANDOM/a_doc ngay'), 0)

WebUI.click(findTestObject('Page_Trang RANDOM/a_doc ngay'))

WebUI.click(findTestObject('Page_Trang RANDOM/i_BaoCaoLoi'))

WebUI.click(findTestObject('Page_Trang RANDOM/input_Loi1'))

WebUI.click(findTestObject('Page_Trang RANDOM/input_Loi2'))

WebUI.click(findTestObject('Page_Trang RANDOM/input_Loi3'))

WebUI.click(findTestObject('Page_Trang RANDOM/input_Loi4'))

WebUI.click(findTestObject('Page_Trang RANDOM/input_Loi5'))

WebUI.click(findTestObject('Page_Trang RANDOM/textarea_Dien li do loi'))

WebUI.setText(findTestObject('Page_Trang RANDOM/textarea_Dien li do loi'), 'Ảnh bị gãy, không nhìn rõ')

WebUI.click(findTestObject('Page_Trang RANDOM/button_Bao Cao'))

WebUI.verifyElementText(findTestObject('Page_Trang RANDOM/Cam on bao cao'), 'Cảm ơn bạn đã báo cáo. Chúng tôi sẽ fix trong thời gian sớm nhất')

WebUI.closeBrowser()

