package arrayconcept;
import java.util.Scanner;
public class ArrayNestedFor {
	public static void main(String[]args) {
		try (Scanner sc = new Scanner(System.in)) {
			int[]num= new int[5];
			num[0]= sc.nextInt();
			for(int i=0;i<num.length;i++) {
				num[i]=sc.nextInt();
			}
			for(int i=0;i<num.length;i++) {
				System.out.println(num[i]);
			}
		}
		
	}

}
