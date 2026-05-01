package com.interfaceelements;

public interface GearElements {
	String gear_dropdown="//span[text()='Gear']";
	String bag="//span[text()='Bags']";
	String overnight_duffle="//a[contains(text(),'Overnight Duffle')]";
	String addtocart="//button[@title='Add to Cart']";
	String cart_detais="(//span[text()='My Cart'])[1]";
	String proceed_to_checkout_id="top-cart-btn-checkout";
	String firstname_name = "firstname";
	String lastname_xpath = "(//input[@type='text'])[2]";
	String address_xpath = "(//input[@type='text'])[4]";
	String city_name = "city";
	String state_xpath = "(//select[@class='select'])[1]";
	String zipcode_name = "postcode";
	String country_xpath = "(//select[@class='select'])[2]";
	String phonenumber_name = "telephone";
	String shippingmethod_xpath = "(//input[@type='radio'])[1]";
	String next_xpath = "//*[text()='Next']";
	String placeorder_xpath = "//*[text()='Place Order']";
	String text_xpath = "//*[text()='Thank you for your purchase!']"; 

}
