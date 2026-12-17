package Sample_Project;

import org.testng.Assert;
import org.testng.annotations.Test;

public class assert_true_and_false {

	@Test
	public void method1()//true
	{
		int a =10;
		int b=20;
		boolean c= a<b;
		Assert.assertTrue(c, "method1:10<20");
	}
	
	@Test
	public void method2()//false
	{
		int a=10;
		int b=20;
		boolean c=a>b;
		Assert.assertTrue(c, "method2:10>20");
	}
	
	@Test
	public void method3()//true
	{
		int a=20;
		int b=10;
		boolean c=a<b;
		Assert.assertFalse(c, "method3:20<10");
	}
	
	@Test
	public void method4()//false
	{
		int a=20;
		int b=10;
		boolean c=a>b;
		Assert.assertFalse(c, "method4:20>10");
	}
}
