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

WebUI.verifyElementPresent(findTestObject('Page_TimKiem/NangCao_TheoTag_TheoTheLoai_Ngay/a_Nang cao'), 0)

WebUI.click(findTestObject('Page_TimKiem/NangCao_TheoTag_TheoTheLoai_Ngay/a_Nang cao'), FailureHandling.STOP_ON_FAILURE)

WebUI.scrollToElement(findTestObject('Object Repository/Page_TimKiem/NangCao_TheoTag_TheoTheLoai_Ngay/span_Bo loc'), 0)

WebUI.click(findTestObject('Object Repository/Page_TimKiem/NangCao_TheoTag_TheoTheLoai_Ngay/a_Sap xep'))

WebUI.click(findTestObject('Object Repository/Page_TimKiem/NangCao_TheoTag_TheoTheLoai_Ngay/a_Ngay cap nhat tang dan'))

WebUI.click(findTestObject('Object Repository/Page_TimKiem/NangCao_TheoTag_TheoTheLoai_Ngay/input_The loai_all'))

WebUI.click(findTestObject('Object Repository/Page_TimKiem/NangCao_TheoTag_TheoTheLoai_Ngay/span_co mau'))

WebUI.click(findTestObject('Object Repository/Page_TimKiem/NangCao_TheoTag_TheoTheLoai_Ngay/a_Tim kiem'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Page_TimKiem/NangCao_TheoTag_TheoTheLoai_Ngay/div_Ket qua tim kiem'), 
    0)

WebUI.closeBrowser()

