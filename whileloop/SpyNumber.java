package whileloop;

import java.util.Scanner;

public class SpyNumber {
	public static void main(String[]args) {
		try (Scanner sc = new Scanner(System.in)) {
			int num=sc.nextInt();
			int temp=num;
			int sum=0;
			int product=1;
			while(temp>0) {
				int digit=temp%10;
				sum=sum+digit;
				product=product*digit;
				temp=temp/10;
			}
			if(sum == product) {
				System.out.println(temp+"is a spy number");
			}
			else {
				System.out.println(temp+"is not a spy number");
			}
		}
		}
			
	}


