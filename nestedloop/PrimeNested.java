package nestedloop;
import java.util.Scanner;
public class PrimeNested {
	public static void main(String[]args) {
		try (var sc = new Scanner(System.in)) {
			int start=sc.nextInt();
			int end=sc.nextInt();
			for(int num=start;num<=end;num++) {
			    int count=0;
			for (int i=1;i<=num;i++) {
				if(num%i==0) {
					count++;  
				} 
			}
			if(count==2) {
				System.out.println(num);
			}
}
		}

	}		
}


