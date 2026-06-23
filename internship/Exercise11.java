package internship;

public class Exercise11 {
		public static void main(String[] args) {
			Student s1=new Student();
			s1.studentId=101;
			s1.studentName="Bavana";
			s1.department="IT";
			Student s2=new Student();
			s2.studentId=102;
			s2.studentName="Priya";
			s2.department="AD";
			Student s3=new Student();
			s3.studentId=103;
			s3.studentName="Navaneetha";
			s3.department="AD";
			s1.display();
			s2.display();
			s3.display();
		}
	}
	class Student{
		int studentId;
		String studentName;
		String department;
		void display() {
			System.out.println("Student ID   : " + studentId);
			System.out.println("Student Name : " + studentName);
			System.out.println("Department   : " + department);
			System.out.println();
		}
	}

