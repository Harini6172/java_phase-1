package forLoop;

public class Prime {
	public static void main(String[]args) {
		int num=31;
		int count=0;
		for(int i=1;i<=num;i++) {
			if(num%i==0) {
				count++;
				System.out.println(i);
			}
		}
		if(count == 2) {
			System.out.println(num+"is Prime number");
		}
		else {
			System.out.println(num+"is not prime number");
		}
	}
}
		
			
