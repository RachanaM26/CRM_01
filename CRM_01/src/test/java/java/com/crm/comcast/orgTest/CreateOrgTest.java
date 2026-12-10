package com.crm.comcast.orgTest;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.comcast.crm.objectrepositoryutility.ContactPage;
import com.comcast.crm.objectrepositoryutility.CreatingNewContactPage;
import com.comcast.crm.objectrepositoryutility.CreatingNewOrganizationPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.OrganizationsPage;
import com.crm.comcast.baseTest.BaseClass;



public class CreateOrgTest extends BaseClass {
	@Test(groups = {"smokeTest"})
	public void createOrgTest() throws Throwable {
		//read testScript data from Excel file
		String lastName= eLib.getDataFromExcel("contact", 1, 2) + jLib.getRandomNumber() ;
		//2. navigate to contact module
		HomePage hp= new HomePage(driver);
		hp.getContactLink().click();
		//3. click on "create contact" button
		ContactPage cp= new ContactPage(driver);
		cp.getCreateNewOrgBtn().click();
		//4. enter all details & create new contact
		CreatingNewContactPage ccp= new CreatingNewContactPage(driver);
		ccp.createContact(lastName);
		//verify header phone number info expected result
		String actLastName= driver.findElement(By.id("dtlview_Last Name")).getText();//assertion is used instead of hard coding WE xpath
		if(actLastName.equals(lastName)) {
			System.out.println(lastName+"PASS");
			}else {
				System.out.println(lastName+"FAIL");
			}
		}
	@Test(groups = {"regressionTest"})
	
	public void createOrgWithSupportDateTest() throws Throwable {
		//read testScript data from Excel file
				String lastName= eLib.getDataFromExcel("contact", 4, 2) + jLib.getRandomNumber() ;
				//2. navigate to contact module
				HomePage hp= new HomePage(driver);
				hp.getCreateNewOrgBtn().click();
				//3. click on "create contact" button
				ContactPage cp= new ContactPage(driver);
				cp.getCreateNewOrgBtn().click();
				//4. enter all details & create new contact
				String endDate= jLib.getSystemDateYYYYDDMM();
				String startDate= jLib.getRequiredDateYYYYDDMM(30);
				CreatingNewContactPage ccp= new CreatingNewContactPage(driver);
				ccp.createContactWithSupportDate(lastName,startDate,endDate);
				//verify header phone number info expected result
				String actStartDate=driver.findElement(By.id("dtlview_Support Start Date")).getText();
				if(actStartDate.equals(startDate)) {
					System.out.println("PASS"+ startDate);
				}else {
					System.out.println("FAIL"+startDate);
				}
				
				String actEndDate=driver.findElement(By.id("dtlview_Support End Date")).getText();
				if(actEndDate.equals(endDate)) {
					System.out.println("PASS"+ endDate);
				}else {
					System.out.println("FAIL"+endDate);
				}
				
		}
	
@Test(groups = {"regressionTest"})
	
	public void createOrgWithIndustryTest() throws Throwable {
	//read testscript data from Excel file
			String orgName= eLib.getDataFromExcel("contact",7,2)+jLib.getRandomNumber();
			String contactLastName= eLib.getDataFromExcel("contact",7,3)+jLib.getRandomNumber();
			//navigate to org module
			HomePage hp= new HomePage(driver);
			hp.getCreateNewOrgBtn().click();
			//click on create organization Button
			OrganizationsPage cnp=new OrganizationsPage(driver);
			cnp.getCreateNewOrgBtn().click();
			//enter all details & create new Organization
			CreatingNewOrganizationPage cnop=new CreatingNewOrganizationPage(driver);
			cnop.createOrg(orgName);
			//verify header orgName info expected result
			String actOrgName= driver.findElement(By.id("mouseArea_Organization Name")).getText();
			if(actOrgName.trim().equals(orgName)) {
				System.out.println("PASS"+ orgName);
			}else {
				System.out.println("FAIL"+ orgName);
			}
			//5. navigate to contact module
			hp.getContactLink().click();
			//6. click on create contact button
			ContactPage cp= new ContactPage(driver);
			cp.getCreateNewOrgBtn().click();
			//7.enter all details & create new contact 
			CreatingNewContactPage ccp= new CreatingNewContactPage(driver);
			ccp.createContactWithOrg(contactLastName,orgName);
			//verify header orgName info expected result
			actOrgName= driver.findElement(By.id("mouseArea_Organization Name")).getText();
			if(actOrgName.trim().equals(orgName)) {
				System.out.println("PASS"+ orgName);
			}else {
				System.out.println("FAIL"+ orgName);
			}
			
}
	
	

	
}
