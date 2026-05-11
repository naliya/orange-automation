import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

int randomNum = new Random().nextInt(90) + 10

WebUI.openBrowser('')

WebUI.navigateToUrl('https://opensource-demo.orangehrmlive.com/web/index.php/auth/login')

WebUI.setText(findTestObject('Page_OrangeHRM/input_Username'), 'admin')

WebUI.setEncryptedText(findTestObject('Page_OrangeHRM/input_Password'), 'hUKwJTbofgPU9eVlw/CnDQ==')

WebUI.click(findTestObject('Page_OrangeHRM/button_Login'))

WebUI.click(findTestObject('Page_OrangeHRM/a_PIM'))

WebUI.click(findTestObject('Page_OrangeHRM/a_Add Employee'))

WebUI.setText(findTestObject('Page_OrangeHRM/input_First Name'), 'James')

WebUI.setText(findTestObject('Page_OrangeHRM/input_Middle Name'), ' ' + randomNum)

WebUI.setText(findTestObject('Page_OrangeHRM/input_Last Name'), ' ')

WebUI.click(findTestObject('Page_OrangeHRM/span_oxd-switch-input oxd-switch-input-active -l'))

WebUI.setText(findTestObject('Page_OrangeHRM/input_oxd-input oxd-input-active'), 'james' + randomNum)

WebUI.setEncryptedText(findTestObject('Page_OrangeHRM/input_oxd-input oxd-input-active_1'), 'd57UGSkEIXiVSRJtczGHmg==')

WebUI.setEncryptedText(findTestObject('Page_OrangeHRM/input_oxd-input oxd-input-active_2'), 'd57UGSkEIXiVSRJtczGHmg==')

WebUI.click(findTestObject('Page_OrangeHRM/button_Save'))

WebUI.verifyElementVisible(findTestObject('Page_OrangeHRM/div_James WalkerPersonal DetailsContact DetailsE'))

WebUI.closeBrowser()

