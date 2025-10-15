package forLoop;

public class Primeflag {
	public static void main(String[]args) {
		int num=11;
		boolean flag=true;
		for(int i=2;i<=num/2;i++) {
			if(num%i==0) {
				flag=false;
				break;
			}
		}
		if(flag) {
			System.out.println(num+" is Prime number");
		}
		else {
			System.out.println(num+" is not prime number");
		}
	}
}
	
		