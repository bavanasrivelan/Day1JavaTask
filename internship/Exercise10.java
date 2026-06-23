package internship;
import java.util.Scanner;
public class Exercise10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub 
       int a=18;
       int b=24;
       System.out.println("BEFORE SWAPPING:");
       System.out.println("N1="+a+" N2="+b);
       System.out.println("AFTER SWAPPING:");
      System.out.println("==USING TEMPORARY VARIABLE==");
      int temp=a;
      a=b;
      b=temp;
      
      System.out.println("N1="+a+" N2="+b);
      
      System.out.println("== WITHOUT USING TEMPORARY VARIABLE==");
      a=a+b;
      b=a-b;
      a=a-b;

      System.out.println("N1="+a+" N2="+b);
	}

}
