package method;
import java.util.Scanner;
public class MethodIntroduction {
	void Harini() {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int res=a+b; 
		System.out.println(res);
	}
	public static void main(String[]args) {
		MethodIntroduction ob1=new MethodIntroduction();
		System.out.println("Meth calling 1");
		ob1.Harini();
		System.out.println("Meth return 1");
		System.out.println("Meth calling 2");
		ob1.Harini();
		System.out.println("Meth return 2");
		System.out.println("Meth calling 3");
		ob1.Harini();
		System.out.println("Meth calling 3");
	}
}
