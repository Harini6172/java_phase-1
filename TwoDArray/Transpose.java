package TwoDArray;
import java.util.Scanner;
public class Transpose {
		public static void main(String[] args) {
		    int arr[][] = new int[3][3];
		    Scanner abc = new Scanner(System.in);
		    for (int i = 0; i < arr.length; i++) {
		       for (int j = 0; j < arr[i].length; j++) {
		           System.out.print("Enter the data: ");
		           arr[i][j] = abc.nextInt();
		       }
		    }
	        System.out.println("\nOriginal Matrix:");
		    for (int i = 0; i < arr.length; i++) {
		       for (int j = 0; j < arr[i].length; j++) {
		           System.out.print(arr[i][j] + " ");
		       }
		       System.out.println();
		    }
	        System.out.println("\nTranspose of Matrix:");
		    for (int i = 0; i < arr.length; i++) {
		        for (int j = 0; j < arr[i].length; j++) {
		            System.out.print(arr[j][i] + " ");
		        }
		        System.out.println();
		        }
		    }
		}


