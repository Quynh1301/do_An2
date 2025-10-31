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

WebUI.click(findTestObject('Page_TimKiem/NangCao_TheoTen/input_TimKiem_form-control'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Page_TimKiem/NangCao_TheoTen/a_Nang cao'), 0)

WebUI.click(findTestObject('Object Repository/Page_TimKiem/NangCao_TheoTen/a_Nang cao'))

WebUI.scrollToElement(findTestObject('Page_TimKiem/NangCao_TheoTen/span_Bo loc'), 0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Page_TimKiem/NangCao_TheoTen/span_Bo loc'), 0)

WebUI.delay(0)

WebUI.setText(findTestObject('Object Repository/Page_TimKiem/NangCao_TheoTen/input_Bo loc_form-control'), TenTruyen)

WebUI.click(findTestObject('Object Repository/Page_TimKiem/NangCao_TheoTen/span_Tim kiem'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Page_TimKiem/NangCao_TheoTen/div_KetQua'), 0)

WebUI.delay(0)

WebUI.closeBrowser()

