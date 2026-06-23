package internship;
import java.util.Scanner;
public class Exercise9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter your Salary:");
        double basicsalary=sc.nextDouble();
        
        double HRA= basicsalary*0.2;
        double DA = basicsalary*0.1;
        double Tax =basicsalary*0.05;
        
        System.out.println("===SALARY SLIP===");
        System.out.println("BASIC SALARY ="+basicsalary);
        System.out.println("HRA ="+HRA);
        System.out.println("DA ="+DA);
        System.out.println("TAX ="+Tax);
	}

}
