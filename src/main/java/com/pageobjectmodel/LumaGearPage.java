package com.pageobjectmodel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.lumabase.LumaBaseClass;

import srcmainresources.LumaFileReaderManager;

public class LumaGearPage extends LumaBaseClass {

	@FindBy(xpath="//span[text()='Gear']")
	private  WebElement  gear;
	
	@FindBy(xpath="//span[text()='Bags']")
	private WebElement bags;
	
	@FindBy(xpath="//a[contains(text(),'Overnight Duffle')]")
	private WebElement Duffle;
	
	@FindBy(xpath="//button[@title='Add to Cart']")
	private WebElement addtocart;
	
	public LumaGearPage() {

		PageFactory.initElements(driver,this);
	}
	
	public boolean gearpagelogin() {

		LumaFileReaderManager data= new LumaFileReaderManager();
		implicitWait(30);
		hovertheelement(gear);
		elementClic(bags);
		scrolldown();
		elementClic(Duffle);
		elementClic(addtocart);
		scrollUp();
		
		
		
		return true;
		
		
	}
	
	
}
