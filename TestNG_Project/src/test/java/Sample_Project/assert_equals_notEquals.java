package Sample_Project;

import org.testng.Assert;
import org.testng.annotations.Test;

public class assert_equals_notEquals {

	@Test
	public void method1()//true
	{
		String a = "abc";
		String b = "abc";
		Assert.assertEquals(a, b, "method1:abc=abc");
	}
	
	@Test
	public void method2()//false
	{
		String a="abc";
		String b= "xyz";
		Assert.assertEquals(a,b,"method2:abc=xyz");
	}
	
	@Test
	public void method3()//true
	{
		String a="abc";
		String b="xyz";
		Assert.assertNotEquals(a, b,"method3:abc!=xyz");
	}
	
	@Test
	public void method4()//false
	{
		String a="abc";
		String b ="abc";
		Assert.assertNotEquals(a, b,"method4:abc!=abc");
	}
}
