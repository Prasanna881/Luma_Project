package com.pageobjectmanager;

import com.lumabase.LumaBaseClass;
import com.pageobjectmodel.LumaGearPage;
import com.pageobjectmodel.LumaLoginPage;


import srcmainresources.LumaFileReaderManager;

public class LumaPageObjectManager extends LumaBaseClass {

	private LumaLoginPage loginpage;

	public LumaLoginPage getLoginpage() {
		if(loginpage==null) {
			loginpage= new LumaLoginPage(driver);
		}
		
	return loginpage;
		
		
	}
	
	private LumaGearPage gearpg;
	
	
	
	public LumaGearPage getGearpg() {
		if(gearpg==null) {
			gearpg=new LumaGearPage();
		}
		
		
		return gearpg;
	}

	private LumaFileReaderManager fileReader;

	public LumaFileReaderManager getFileReader() {
		if(fileReader==null) {
			fileReader=new LumaFileReaderManager();
		}
		
		return fileReader;
	}


	

	

	
}
