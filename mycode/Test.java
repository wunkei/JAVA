import java.io.*;
		
public class Test {
		
    public Test( ) {
		
        System.out.println("default");
    }
		
    public Test( int i ) {
		
        System.out.println("non-default");
    }
		
    public static void main(String[] args) {
		
        Test t = new Test(2);
    }
}
