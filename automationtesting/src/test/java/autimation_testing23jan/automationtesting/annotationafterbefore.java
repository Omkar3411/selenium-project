package autimation_testing23jan.automationtesting;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class annotationafterbefore {
	@AfterClass
void first()
{
	System.out.println("first test case");
}
@BeforeClass
void second()
{
	System.out.println("second test case");
}
@Test
void three()
{
	System.out.println("test case");
}
}
