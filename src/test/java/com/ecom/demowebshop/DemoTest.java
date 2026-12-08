package com.ecom.demowebshop;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.ecom.demowebshop.genericutility.BaseClass;
import com.ecom.demowebshop.genericutility.pom.CheckoutPage;
import com.ecom.demowebshop.genericutility.pom.ComputersPage;
import com.ecom.demowebshop.genericutility.pom.DesktopsPage;
import com.ecom.demowebshop.genericutility.pom.Homepage;
import com.ecom.demowebshop.genericutility.pom.LoginPage;
import com.ecom.demowebshop.genericutility.pom.ProductDetailsPage;
import com.ecom.demowebshop.genericutility.pom.RegisterPage;
import com.ecom.demowebshop.genericutility.pom.ShoppingCartPage;

public class DemoTest extends BaseClass {

	@Test
	public void placeOrderTest() throws Throwable {
		String gender = eLib.getDataFromExcel("Sheet1", 0, 1);
		String firstName = eLib.getDataFromExcel("Sheet1", 1, 1);
		String lastName = eLib.getDataFromExcel("Sheet1", 2, 1);
		String email = eLib.getDataFromExcel("Sheet1", 3, 1);
		String password = eLib.getDataFromExcel("Sheet1", 4, 1);
		String confirmPassword = eLib.getDataFromExcel("Sheet1", 5, 1);
		String sortBy = eLib.getDataFromExcel("Sheet1", 6, 1);
		String display = eLib.getDataFromExcel("Sheet1", 7, 1);
		String viewAs = eLib.getDataFromExcel("Sheet1", 8, 1);
		String country = eLib.getDataFromExcel("Sheet1", 9, 1);
		String state = eLib.getDataFromExcel("Sheet1", 10, 1);
		String city = eLib.getDataFromExcel("Sheet1", 11, 1);
		String address = eLib.getDataFromExcel("Sheet1", 12, 1);
		String zip = eLib.getDataFromExcel("Sheet1", 13, 1);
		String phone = eLib.getDataFromExcel("Sheet1", 14, 1);

		Homepage home = new Homepage(driver);
		RegisterPage register = new RegisterPage(driver);
		LoginPage login = new LoginPage(driver);
		ComputersPage computers = new ComputersPage(driver);
		DesktopsPage desktops = new DesktopsPage(driver);
		ProductDetailsPage product = new ProductDetailsPage(driver);
		ShoppingCartPage cart = new ShoppingCartPage(driver);
		CheckoutPage checkout = new CheckoutPage(driver);

		home.clickRegister();
		register.registerUser(gender, firstName, lastName, email, password, confirmPassword);
		if (register.isRegistrationSuccessful()) {
			register.clickContinue();
			home.clickLogout();
		}

		home.clickLogin();
		login.login(email, password);

		home.clickComputers();
		computers.clickDesktops();

		desktops.selectSortBy(sortBy);
		desktops.selectDisplay(display);
		desktops.selectViewAs(viewAs);

		desktops.clickFirstAddToCart();
		product.configurePc();
		product.clickAddToCart();
		Assert.assertTrue(product.getNotificationMessage().contains("The product has been added to your shopping cart"));

		home.clickShoppingCart();
		cart.selectDeliveryAddress(country, state);
		cart.acceptTermsOfService();
		cart.clickCheckout();

		checkout.fillBillingAddressAndContinue(country, state, city, address, zip, phone);
		checkout.selectPickUpInStoreAndContinue();
		checkout.selectPaymentMethodAndContinue();
		checkout.continuePaymentInfo();
		checkout.confirmOrder();
		checkout.clickSuccessContinue();

		home.clickLogout();
	}
}
