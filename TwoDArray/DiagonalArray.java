package TwoDArray;
import java.util.Scanner;
public class DiagonalArray {
		     public static void main(String[] args) {
	    	 int arr[][]= new int [3][3];
	 		Scanner abc = new Scanner(System.in);
	 		for(int i=0;i<arr.length;i++){
	 			for(int j=0;j<arr[i].length;j++) {
	 				System.out.print("Enter the data :");
	 				arr[i][j]=abc.nextInt();
	 			}
	 		}
	 		for(int i=0;i<arr.length;i++) {
				for(int j=0;j<arr[i].length;j++) {
					if(i==j||i+j==arr.length-1) {
		//((i==j) will print 159)((i+j==arr.length-1) will print 357)
						System.out.print(arr[i][j]+" ");
					}
					else {
						System.out.print("  ");
					}
				}
				System.out.println();
		    }
	 		
	     }
	}