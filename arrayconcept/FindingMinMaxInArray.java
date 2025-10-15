package arrayconcept;
import java.util.Scanner;
public class FindingMinMaxInArray {
	public static void main(String[]args) {
		try (Scanner sc = new Scanner(System.in)) {
		}
		int arr[]= {25,99,15,56,45,34};
		int max=arr[0];
		int min=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
			if(arr[i]<max) {
				{
					max=arr[i];
				}
			}
		}
		
		System.out.println("Maximum Number in  array: "+max);
		System.out.println("Minimum Number in array: "+min);
				}
				
			
		}
		
	


