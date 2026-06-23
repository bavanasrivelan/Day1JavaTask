package internship;
import java.util.Scanner;
public class Exercise8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Scanner sc=new Scanner(System.in);
      System.out.println("ENTER THE MARKS FOR");
      System.out.println("TAMIL:");
      int sub1=sc.nextInt();
      System.out.println("ENGLISH:");
      int sub2=sc.nextInt();
      System.out.println("MATHEMATICS:");
      int sub3=sc.nextInt();
      System.out.println("PHYSICS:");
      int sub4=sc.nextInt();
      System.out.println("CHEMISTRY:");
      int sub5=sc.nextInt();
      
      int total=sub1+sub2+sub3+sub4+sub5;
      int avg= total/5;
      double percent= ((double)total/500)*100;
      
      
     System.out.println("Total Marks: "+total);
     System.out.println("Average Marks: "+avg);
     System.out.println("Percentage: "+percent+"%");
	}

}
