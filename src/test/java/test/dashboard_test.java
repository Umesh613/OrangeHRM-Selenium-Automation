package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.base_class;
import pages.Dashboardpage;

public class dashboard_test extends base_class {
	
	@Test (priority=1)
	public void tabs() {
		
		Dashboardpage dp = new Dashboardpage(driver);
		dp.tabfunction();
	}
	
	@Test (priority=2)
	public void admin_tab() throws InterruptedException {
		
		Dashboardpage dp = new Dashboardpage(driver);
		dp.add_employee("Peteri", "Dashrath", "Ishwaku");
		dp.employee_admin("Peteri","Peters122", "Umeshuk@2810");
		dp.logout("Peters122", "Umeshuk@2810");
		dp.MyInfo();
		dp.delete_emp("Admin","admin123");
		Assert.assertEquals(dp.norecordtext(),true);
	}

}
