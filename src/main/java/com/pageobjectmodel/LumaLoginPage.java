package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.interfaceelements.LumaApplicationElements;
import com.lumabase.LumaBaseClass;


import srcmainresources.LumaFileReaderManager;

public class LumaLoginPage extends LumaBaseClass implements LumaApplicationElements {

	
	@FindBy(xpath=sigin_xpath)
	private WebElement signin;
	
	@FindBy(id=email_id)
	private WebElement email;
	
	@FindBy(id=pass_id)
	private WebElement password;
	
	@FindBy(xpath=login_xpath)
	private WebElement login;
	

	public LumaLoginPage(WebDriver driver) {

		PageFactory.initElements(driver,this);
		
	}

	public  boolean validUserAndvalidPassword() throws IOException {
		LumaFileReaderManager data=new LumaFileReaderManager();
		launchUrl(data.getDataProperty("url"));
		implicitWait(30);
		elementClic(signin);
		passInput(email,data.getDataProperty("loginemailid"));
		passInput(password,data.getDataProperty("loginpassword"));
		scrolldown();
		elementClic(login);
		
		
		return true;
		
	}
	
	

}
