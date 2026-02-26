package autimation_testing23jan.automationtesting;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class printnum {
	@Parameters({"s"})
	@Test
void num(int num)
{
	System.out.println("the number is:"+num);
}
}
