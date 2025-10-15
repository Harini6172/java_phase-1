package collection;
import java.util.ArrayList;
import java.util.Scanner;
public class ArrayListEg {
	public static void main(String[]args) {
		ArrayList<String> st=new ArrayList<>();
		Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int numberOfElements = sc.nextInt();
        sc.nextLine();
		for(int i=0;i<numberOfElements;i++) {
			System.out.println("Enter the string:");
			String str = sc.nextLine();
			st.add(str);
		}	
		System.out.println(st);
	}
}
	


	

