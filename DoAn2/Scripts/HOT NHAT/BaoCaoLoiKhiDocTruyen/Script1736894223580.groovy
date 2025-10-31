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

WebUI.click(findTestObject('Page_Trang TruyenHot/a_HOT NHAT'))

WebUI.click(findTestObject('Page_Trang TruyenHot/a_Truyen'))

WebUI.delay(3)

WebUI.click(findTestObject('Page_Trang TruyenHot/a_doc ngay'))

WebUI.click(findTestObject('Page_Trang TruyenHot/i_Bao cao loi'))

WebUI.verifyElementPresent(findTestObject('Page_Trang TruyenHot/i_Bao cao loi'), 0)

WebUI.click(findTestObject('Page_Trang TruyenHot/input_Loi1'))

WebUI.click(findTestObject('Page_Trang TruyenHot/input_Loi2'))

WebUI.click(findTestObject('Page_Trang TruyenHot/input_Loi3'))

WebUI.click(findTestObject('Page_Trang TruyenHot/input_Loi4'))

WebUI.click(findTestObject('Page_Trang TruyenHot/input_Loi5'))

WebUI.click(findTestObject('Page_Trang TruyenHot/textarea_Điền Lỗi'))

WebUI.setText(findTestObject('Page_Trang TruyenHot/textarea_Điền Lỗi'), 'Ảnh bị mờ')

WebUI.click(findTestObject('Page_Trang TruyenHot/button_Bao cao loi'))

WebUI.verifyElementPresent(findTestObject('Page_Trang TruyenHot/p_Cam on ban  bao cao'), 0)

WebUI.verifyElementText(findTestObject('Page_Trang TruyenHot/p_Cam on ban  bao cao'), 'Cảm ơn bạn đã báo cáo. Chúng tôi sẽ fix trong thời gian sớm nhất')

WebUI.closeBrowser()

