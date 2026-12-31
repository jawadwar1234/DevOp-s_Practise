import org.junit.* ;
public class addTest  {
    @Test
    public void test1forAdd() {
        add add_var = new add();
        Assert.assertEquals(7, add_var.addnumbers(4, 3));
        Assert.assertEquals(Math.addExact(-4, -3), add_var.addnumbers(-4, -3));
        Assert.assertEquals(201, add_var.addnumbers(201, 0));
       // Assert.assertEquals(1, add_var.addnumbers(5, 0)); error : 5!=1 
    }
    
}