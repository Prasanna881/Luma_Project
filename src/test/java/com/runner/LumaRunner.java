package com.runner;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.lumabase.LumaBaseClass;
import com.pageobjectmanager.LumaPageObjectManager;

public class LumaRunner extends LumaBaseClass {

	LumaPageObjectManager pageObjectManager=new LumaPageObjectManager();

	@BeforeMethod
	public void setUp() throws IOException {
		launchBrowser(pageObjectManager.getFileReader().getDataProperty("browser"));
		//launchUrl(pageObjectManager.getFileReader().getDataProperty("url"));
		
	}
	
	@Test(priority = -2)
	private void validLoginTest() throws IOException {
		Assert.assertTrue(pageObjectManager.getLoginpage().validUserAndvalidPassword());
		
	}

	@Test(priority = 2)
	private void gearshoppingTest() {
		Assert.assertTrue(pageObjectManager.getGearpg().gearpagelogin());
		
	}
	
	
	
	

//	@AfterTest
//	private void terminatebrowser() {
//		terminatebrow();
//	}
	
}
