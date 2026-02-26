package autimation_testing23jan.automationtesting;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class annotation {
	@AfterSuite
void a()
{
	System.out.println("after suite");
}
	@AfterMethod
void b()
{
	System.out.println("after method");
}
	@BeforeTest
void c()
{
	System.out.println("before tst");
}
	@AfterClass
void d()
{
	System.out.println("afterclass");
}
	@BeforeMethod
void e()
{
	System.out.println("beforemethod");
}
	@BeforeSuite
void f()
{
	System.out.println("beforesuite");
}
	@BeforeClass
void g()
{
	System.out.println("beforeclass");
}
	@AfterTest
void h()
{
	System.out.println("aftertest");
}
	@Test
void i()
{
	System.out.println("test");
}
}
