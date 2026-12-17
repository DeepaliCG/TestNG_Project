package Sample_Project;

import org.testng.Assert;
import org.testng.annotations.Test;

public class assert_null_notNull {
	
	@Test
	public void method1()//true
	{
		String a = null;
		Assert.assertNull(a,"method1:a=null");
	}
	
	@Test
	public void method2()//false
	{
		String a="abc";
		Assert.assertNull(a, "method2:a=abc");
	}
	
	@Test
	public void method3()//false
	{
		String a=null;
		Assert.assertNotNull(a, "method3:a=null");
	}
	
	@Test
	public void method4()//true
	{
		String a="abc";
		Assert.assertNotNull(a, "method4:a=abc");
	}

}
