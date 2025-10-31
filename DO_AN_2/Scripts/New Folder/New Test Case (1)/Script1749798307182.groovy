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

WebUI.openBrowser('')

WebUI.navigateToUrl('https://hangtruyen.org/')

WebUI.maximizeWindow()

WebUI.verifyElementPresent(findTestObject('New Folder (1)/a_Hot nhat'), 0)

WebUI.click(findTestObject('New Folder (1)/a_Hot nhat'))

WebUI.delay(3)

WebUI.click(findTestObject('Object Repository/New Folder (1)/a_Vo Luyen dinh Phong'))

WebUI.scrollToElement(findTestObject('New Folder (1)/h3_DANH SACH CHUONG'), 0)

WebUI.delay(3)

WebUI.click(findTestObject('New Folder (1)/input_Chapter tim kiem_form-control'))

WebUI.setText(findTestObject('Object Repository/New Folder (1)/input_Chapter tim kiem_form-control'), '1080')

WebUI.delay(3)

WebUI.click(findTestObject('Object Repository/New Folder (1)/a_Chapter 1080'))

WebUI.verifyElementPresent(findTestObject('Object Repository/New Folder (1)/h1_doc Vo Luyen dinh Phong - Chapter 1080'), 
    0)

WebUI.verifyElementText(findTestObject('Object Repository/New Folder (1)/h1_doc Vo Luyen dinh Phong - Chapter 1080'), 'Đọc Võ Luyện Đỉnh Phong - Chapter 1080')

WebUI.delay(3)

WebUI.click(findTestObject('Object Repository/New Folder (1)/i_Vo Luyen dinh Phong_icon bao cao-info-circle'))

WebUI.verifyElementPresent(findTestObject('Object Repository/New Folder (1)/h5_Bao cao loi'), 0)

WebUI.verifyElementText(findTestObject('Object Repository/New Folder (1)/h5_Bao cao loi'), 'Báo cáo lỗi')

WebUI.delay(3)

WebUI.click(findTestObject('Object Repository/New Folder (1)/input_report-reason_3'))

WebUI.click(findTestObject('Object Repository/New Folder (1)/button_Bao cao'))

WebUI.verifyElementPresent(findTestObject('Object Repository/New Folder (1)/p_Cam on ban bao cao. Chung toi se fix trong thoi gian som nhat'), 
    0)

WebUI.verifyElementText(findTestObject('Object Repository/New Folder (1)/p_Cam on ban bao cao. Chung toi se fix trong thoi gian som nhat'), 
    'Cảm ơn bạn đã báo cáo. Chúng tôi sẽ fix trong thời gian sớm nhất')

WebUI.delay(3)

WebUI.click(findTestObject('Object Repository/New Folder (1)/i_icon-messages'))

WebUI.verifyElementPresent(findTestObject('Object Repository/New Folder (1)/h4_Binh luan (0)'), 0)

WebUI.click(findTestObject('Object Repository/New Folder (1)/i_Thoat binh luan_icon-close-circle'))

WebUI.delay(3)

WebUI.click(findTestObject('Object Repository/New Folder (1)/i_icon-setting-2'))

WebUI.verifyElementPresent(findTestObject('Object Repository/New Folder (1)/h4_Cai dat'), 0)

WebUI.delay(3)

WebUI.click(findTestObject('Object Repository/New Folder (1)/a_LightModeTi'))

WebUI.click(findTestObject('Object Repository/New Folder (1)/a_Sang'))

WebUI.verifyTextPresent('Sáng', false)

WebUI.delay(3)

WebUI.click(findTestObject('Object Repository/New Folder (1)/span_LightMode'))

WebUI.click(findTestObject('Object Repository/New Folder (1)/a_Toi'))

WebUI.verifyTextPresent('Tối', false)

WebUI.click(findTestObject('Object Repository/New Folder (1)/i_Thoat cai dat_icon-close-circle'))

WebUI.closeBrowser()

