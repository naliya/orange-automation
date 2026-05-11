import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')

WebUI.navigateToUrl('https://opensource-demo.orangehrmlive.com/web/index.php/auth/login')

WebUI.click(findTestObject('Page_OrangeHRM/button_Login'))

WebUI.verifyElementVisible(findTestObject('Page_OrangeHRM/span_Required'))

WebUI.verifyElementVisible(findTestObject('Page_OrangeHRM/span_Required_1'))

WebUI.closeBrowser()

