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

WebUI.click(findTestObject('Page_Trang TruyenHot/a_HOT NHAT'))

WebUI.click(findTestObject('Object Repository/New Folder (1)/Tìm kiếm khi đọc Hot nhat/a_Vo Luyen dinh Phong'))

WebUI.click(findTestObject('Object Repository/New Folder (1)/Tìm kiếm khi đọc Hot nhat/a_doc ngay'))

WebUI.click(findTestObject('Object Repository/New Folder (1)/Tìm kiếm khi đọc Hot nhat/i_Chapter 1_icon-arrow-down-1'))

WebUI.setText(findTestObject('Object Repository/New Folder (1)/Tìm kiếm khi đọc Hot nhat/input_Chapter 1_form-control'), '1080')

WebUI.click(findTestObject('Object Repository/New Folder (1)/Tìm kiếm khi đọc Hot nhat/a_Chapter 1080'))

WebUI.verifyElementPresent(findTestObject('Object Repository/New Folder (1)/Tìm kiếm khi đọc Hot nhat/h1_doc Vo Luyen dinh Phong - Chapter 1080'), 0)

WebUI.verifyElementText(findTestObject('Object Repository/New Folder (1)/Tìm kiếm khi đọc Hot nhat/h1_doc Vo Luyen dinh Phong - Chapter 1080'), 'Đọc Võ Luyện Đỉnh Phong - Chapter 1080')

WebUI.click(findTestObject('Object Repository/New Folder (1)/Tìm kiếm khi đọc Hot nhat/div_doc Vo Luyen dinh Phong - Chapter 1080'))

WebUI.closeBrowser()

