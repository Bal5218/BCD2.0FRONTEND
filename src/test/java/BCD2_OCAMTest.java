import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import CompanyMangementPage.CompanyManagementPage;
import TravelManagemnetPage.TravelMangementPage;
// import TravelManagemnetPage.TravelMangementPage;
// import TravelProfilingPage.TravelProfilingPage;
import base.BaseClass;
import loginPage.LoginPage;
import listeners.TestListener;
import modeles.CompanyManagementData;
import utilities.DataproviderUtil;
@Listeners(TestListener.class)
public class BCD2_OCAMTest extends BaseClass{
	
	
//	@Test(priority = 1,
//			dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//    retryAnalyzer = listeners.RetryAnalyser.class
//			)
//	public void ManagedivisionAddTest(CompanyManagementData data) {
//		  LoginPage loginPage = new LoginPage(getDriver());
//	        loginPage.LogIn(data);
//
//		CompanyManagementPage Divison=new CompanyManagementPage(getDriver());
//		
//		Divison.AddDivison(data);
//		
//		
//		
//	}
//	@Test(priority = 2,
//			dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
// retryAnalyzer = listeners.RetryAnalyser.class
//			)
//	public void ManagedivisionUpdateTest(CompanyManagementData data) {
//		  LoginPage loginPage = new LoginPage(getDriver());
//	        loginPage.LogIn(data);
//
//		CompanyManagementPage Divison=new CompanyManagementPage(getDriver());
//		
//		Divison.EditDivison(data);
//		
//		
//
//}
//	@Test(priority = 3,
//			dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//			 retryAnalyzer = listeners.RetryAnalyser.class
//			)
//	public void ManagedivisionDeleteTest(CompanyManagementData data) {
//		  LoginPage loginPage = new LoginPage(getDriver());
//	        loginPage.LogIn(data);
//
//		CompanyManagementPage Divison=new CompanyManagementPage(getDriver());
//		
//		Divison.DeleteDivison(data);
//		
//		
//
//}
//	@Test(priority = 4,
//			dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//			 retryAnalyzer = listeners.RetryAnalyser.class
//			)
//	public void CostCenterOverviewAddTest(CompanyManagementData data) {
//		  LoginPage loginPage = new LoginPage(getDriver());
//	        loginPage.LogIn(data);
//
//		CompanyManagementPage Divison=new CompanyManagementPage(getDriver());
//		
//		Divison.AddCostCentre(data);
//		
//		
//
//}
//	@Test(priority = 5,
//			dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//			 retryAnalyzer = listeners.RetryAnalyser.class
//			)
//	public void CostCenterOverviewEditTest(CompanyManagementData data) {
//		  LoginPage loginPage = new LoginPage(getDriver());
//	        loginPage.LogIn(data);
//
//		CompanyManagementPage Divison=new CompanyManagementPage(getDriver());
//		
//		Divison.EditCostCentre(data);
//		
//		
//
//}
//	@Test(priority = 6,
//			dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//			 retryAnalyzer = listeners.RetryAnalyser.class
//			)
//	public void CostCenterOverviewDeleteTest(CompanyManagementData data) {
//		  LoginPage loginPage = new LoginPage(getDriver());
//	        loginPage.LogIn(data);
//
//		CompanyManagementPage Divison=new CompanyManagementPage(getDriver());
//		
//		Divison.DeleteCostCentre(data);
//		
//		
//
//}
//	
//	@Test(priority = 7,
//			dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//			 retryAnalyzer = listeners.RetryAnalyser.class
//			)
//	public void ProjectsAddTest(CompanyManagementData data) {
//		  LoginPage loginPage = new LoginPage(getDriver());
//	        loginPage.LogIn(data);
//
//		CompanyManagementPage Project=new CompanyManagementPage(getDriver());
//		
//		Project.AddProject(data);
//		
//		
//
//}
//	@Test(priority = 8,
//			dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//			 retryAnalyzer = listeners.RetryAnalyser.class
//			)
//	public void ProjectsEditTest(CompanyManagementData data) {
//		  LoginPage loginPage = new LoginPage(getDriver());
//	        loginPage.LogIn(data);
//
//		CompanyManagementPage Project=new CompanyManagementPage(getDriver());
//		
//		Project.EditProject(data);
//		
//		
//
//}
//	@Test(priority = 9,
//			dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//			 retryAnalyzer = listeners.RetryAnalyser.class
//			)
//	public void ProjectsDeleteTest(CompanyManagementData data) {
//		  LoginPage loginPage = new LoginPage(getDriver());
//	        loginPage.LogIn(data);
//
//		CompanyManagementPage Project=new CompanyManagementPage(getDriver());
//		
//		Project.DeleteProject(data);
//		
//		
//
//}
//	@Test(priority = 10,
//			dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//			 retryAnalyzer = listeners.RetryAnalyser.class
//			)
//	public void CorporateCardAddTest(CompanyManagementData data) throws Throwable {
//		  LoginPage loginPage = new LoginPage(getDriver());
//	        loginPage.LogIn(data);
//
//		CompanyManagementPage Card=new CompanyManagementPage(getDriver());
//		
//		Card.AddCorporateCard(data);
//		
//		
//
//}
//	
//
//	@Test(priority = 11,
//			dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//			 retryAnalyzer = listeners.RetryAnalyser.class
//			)
//	public void CorporateCardEditTest(CompanyManagementData data) throws Throwable {
//		  LoginPage loginPage = new LoginPage(getDriver());
//	        loginPage.LogIn(data);
//
//		CompanyManagementPage Card=new CompanyManagementPage(getDriver());
//		
//		Card.EditCorporateCard(data);
//		
//		
//
//}
//	
//
//	@Test(priority = 12,
//			dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//			 retryAnalyzer = listeners.RetryAnalyser.class
//			)
//	public void CorporateCardDeleteTest(CompanyManagementData data) throws Throwable {
//		  LoginPage loginPage = new LoginPage(getDriver());
//	        loginPage.LogIn(data);
//
//		CompanyManagementPage Card=new CompanyManagementPage(getDriver());
//		
//		Card.DeleteCorporateCard(data);
//		
//		
//
//}
//	@Test(priority = 13,
//			dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//			 retryAnalyzer = listeners.RetryAnalyser.class
//			)
//	public void BusinessUnitOverviewAddTest(CompanyManagementData data) throws Throwable {
//		  LoginPage loginPage = new LoginPage(getDriver());
//	        loginPage.LogIn(data);
//
//		CompanyManagementPage Card=new CompanyManagementPage(getDriver());
//		
//		Card.AddBusinessUnit(data);
//		
//		
//
//}
//
//	@Test(priority = 14,
//			dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//			 retryAnalyzer = listeners.RetryAnalyser.class
//			)
//	public void BusinessUnitOverviewEditTest(CompanyManagementData data) throws Throwable {
//		  LoginPage loginPage = new LoginPage(getDriver());
//	        loginPage.LogIn(data);
//
//		CompanyManagementPage Card=new CompanyManagementPage(getDriver());
//		
//		Card.EditBusinessUnit(data);
//		
//		
//
//}
//	@Test(priority = 15,
//			dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//			 retryAnalyzer = listeners.RetryAnalyser.class
//			)
//	public void BusinessUnitOverviewDeleteTest(CompanyManagementData data) throws Throwable {
//		  LoginPage loginPage = new LoginPage(getDriver());
//	        loginPage.LogIn(data);
//
//		CompanyManagementPage Card=new CompanyManagementPage(getDriver());
//		
//		Card.DeleteBusinessUnit(data);
//		
//		
//
//}
//	// TC16 - Add Department
//	@Test(priority = 16, dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//			 retryAnalyzer = listeners.RetryAnalyser.class)
//	public void DepartmentAddTest(CompanyManagementData data) throws Throwable {
//
//	    LoginPage loginPage = new LoginPage(getDriver());
//	    loginPage.LogIn(data);
//
//	    TravelProfilingPage page = new TravelProfilingPage(getDriver());
//	    page.addDepartment(data);
//	   // page.openTravelProfilingDetails();
//	}
//
//	// TC17 - Update Department
//	@Test(priority = 17, dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//			 retryAnalyzer = listeners.RetryAnalyser.class)
//	public void DepartmentEditTest(CompanyManagementData data) throws Throwable {
//
//	    LoginPage loginPage = new LoginPage(getDriver());
//	    loginPage.LogIn(data);
//
//	    TravelProfilingPage page = new TravelProfilingPage(getDriver());
//	    page.EditDepartment(data.getDepartmentName(), data);
//	}
//
//	// TC18 - Delete Department
//	@Test(priority = 18, dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//			 retryAnalyzer = listeners.RetryAnalyser.class)
//	public void DepartmentDeleteTest(CompanyManagementData data) throws Throwable {
//
//	    LoginPage loginPage = new LoginPage(getDriver());
//	    loginPage.LogIn(data);
//
//	    TravelProfilingPage page = new TravelProfilingPage(getDriver());
//	    page.deleteDepartment(data);
//	}
//
//	// TC19 - Add Designation
//	@Test(priority = 19, dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//			 retryAnalyzer = listeners.RetryAnalyser.class)
//	public void DesignationAddTest(CompanyManagementData data) throws Throwable {
//
//	    LoginPage loginPage = new LoginPage(getDriver());
//	    loginPage.LogIn(data);
//
//	    TravelProfilingPage page = new TravelProfilingPage(getDriver());
//	    page.AddDesignation(data);
//	}
//
//	// TC20 - Update Designation
//	@Test(priority = 20, dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//			 retryAnalyzer = listeners.RetryAnalyser.class)
//	public void DesignationUpdateTest(CompanyManagementData data) throws Throwable {
//
//	    LoginPage loginPage = new LoginPage(getDriver());
//	    loginPage.LogIn(data);
//
//	    TravelProfilingPage page = new TravelProfilingPage(getDriver());
//	    page.EditDesignation(data);
//	}
//
//	// TC21 - Delete Designation
//	@Test(priority = 21, dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//			 retryAnalyzer = listeners.RetryAnalyser.class)
//	public void DesignationDeleteTest(CompanyManagementData data) throws Throwable {
//
//	    LoginPage loginPage = new LoginPage(getDriver());
//	    loginPage.LogIn(data);
//
//	    TravelProfilingPage page = new TravelProfilingPage(getDriver());
//	    page.DeleteDesignation(data.getDesignation());
//	}
//
//	// TC22 - Add Employee Grade
//	@Test(priority = 22, dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//			 retryAnalyzer = listeners.RetryAnalyser.class)
//	public void EmployeeGradeAddTest(CompanyManagementData data) throws Throwable {
//
//	    LoginPage loginPage = new LoginPage(getDriver());
//	    loginPage.LogIn(data);
//
//	    TravelProfilingPage page = new TravelProfilingPage(getDriver());
//	    page.AddEmployeeGrade(data);
//	}
//
//	// TC23 - Update Employee Grade
//	@Test(priority = 23, dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//			 retryAnalyzer = listeners.RetryAnalyser.class)
//	public void EmployeeGradeEditTest(CompanyManagementData data) throws Throwable {
//
//	    LoginPage loginPage = new LoginPage(getDriver());
//	    loginPage.LogIn(data);
//
//	    TravelProfilingPage page = new TravelProfilingPage(getDriver());
//	    page.EditEmployeeGrade(data);
//	}
//
//	// TC24 - Delete Employee Grade
//	@Test(priority = 24, dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//			 retryAnalyzer = listeners.RetryAnalyser.class)
//	public void EmployeeGradeDeleteTest(CompanyManagementData data) throws Throwable {
//
//	    LoginPage loginPage = new LoginPage(getDriver());
//	    loginPage.LogIn(data);
//
//	    TravelProfilingPage page = new TravelProfilingPage(getDriver());
//	    page.DeleteEmployeeGrade(data);
//	}
//
//	
//	// TC22 - Add Travel Category
//	@Test(priority = 22, dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//			 retryAnalyzer = listeners.RetryAnalyser.class)
//	public void TravelCategoryAddTest(CompanyManagementData data) throws Throwable {
//	    LoginPage loginPage = new LoginPage(getDriver());
//	    loginPage.LogIn(data);
//
//	    TravelProfilingPage page = new TravelProfilingPage(getDriver());
//	    page.AddTravelCategory(data);
//	}
//
//	// TC23 - Update Travel Category
//	@Test(priority = 23, dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//			 retryAnalyzer = listeners.RetryAnalyser.class)
//	public void TravelCategoryUpdateTest(CompanyManagementData data) throws Throwable {
//	    LoginPage loginPage = new LoginPage(getDriver());
//	    loginPage.LogIn(data);
//
//	    TravelProfilingPage page = new TravelProfilingPage(getDriver());
//	    page.EditTravelCategory(data);
//	}
//
//	// TC24 - Delete Travel Category
//	@Test(priority = 24, dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//			 retryAnalyzer = listeners.RetryAnalyser.class)
//	public void TravelCategoryDeleteTest(CompanyManagementData data) throws Throwable {
//	    LoginPage loginPage = new LoginPage(getDriver());
//	    loginPage.LogIn(data);
//
//	    TravelProfilingPage page = new TravelProfilingPage(getDriver());
//	    page.DeleteTravelCategory(data);
//	}
//
//	// TC25 - Add Pre Defined Reason
//	@Test(priority = 25, dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//			 retryAnalyzer = listeners.RetryAnalyser.class)
//	public void TravelPreDefinedReasonsAddTest(CompanyManagementData data) throws Throwable {
//	    LoginPage loginPage = new LoginPage(getDriver());
//	    loginPage.LogIn(data);
//
//	    TravelProfilingPage page = new TravelProfilingPage(getDriver());
//	    page.AddPreDefinedReason(data);
//	}
//
//	// TC26 - Update Pre Defined Reason
//	@Test(priority = 26, dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//			 retryAnalyzer = listeners.RetryAnalyser.class)
//	public void TravelPreDefinedReasonsUpdateTest(CompanyManagementData data) throws Throwable {
//	    LoginPage loginPage = new LoginPage(getDriver());
//	    loginPage.LogIn(data);
//
//	    TravelProfilingPage page = new TravelProfilingPage(getDriver());
//	    page.EditPreDefinedReason(data);
//	}
//
//	// TC27 - Delete Pre Defined Reason
//	@Test(priority = 27, dataProvider = "CompanyManagementData",
//			dataProviderClass = DataproviderUtil.class,
//			 retryAnalyzer = listeners.RetryAnalyser.class)
//	public void TravelPreDefinedReasonsDeleteTest(CompanyManagementData data) throws Throwable {
//	    LoginPage loginPage = new LoginPage(getDriver());
//	    loginPage.LogIn(data);
//
//	    TravelProfilingPage page = new TravelProfilingPage(getDriver());
//	    page.DeletePreDefinedReason(data);
//	}
	// TC31 - Add Manage Export
//	@Test(priority = 31, dataProvider = "CompanyManagementData",
//	      dataProviderClass = DataproviderUtil.class)
//	public void ManageExportAddTest(CompanyManagementData data) throws Throwable {
//
//	    LoginPage loginPage = new LoginPage(getDriver());
//	    loginPage.LogIn(data);
//
//	    TravelProfilingPage page = new TravelProfilingPage(getDriver());
//	    page.AddExpiryNotification(data);
//	}
	// TC31 - Add Branch

//	@Test(priority = 31, dataProvider = "CompanyManagementData",
//	      dataProviderClass = DataproviderUtil.class)
//
//	public void BranchAddTest(CompanyManagementData data) throws Throwable {
//
//	    LoginPage loginPage = new LoginPage(getDriver());
//	    loginPage.LogIn(data);
//
//	    CompanyManagementPage page = new CompanyManagementPage(getDriver());
//	    page.AddBranch(data);
//	}
	@Test(priority = 32, dataProvider = "CompanyManagementData",
	          dataProviderClass = DataproviderUtil.class)

	    public void PersonalInformationAddTest(CompanyManagementData data) throws Throwable {

	        String testCaseId = data.getTestCaseID();

	        if (!testCaseId.equalsIgnoreCase("TC32")) {
	            return;
	        }

	        LoginPage loginPage = new LoginPage(getDriver());
	        loginPage.LogIn(data);

	        TravelMangementPage page = new TravelMangementPage(getDriver());

	     
	        page.PersonelInformationDetails(data);;
		}
}
