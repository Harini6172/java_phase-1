package TwoDArray;

public class SizeAcess {
	public static void main(String[]args) {
		int arr[][]= {{1,2,3,4},{4,5,6,7},{7,8,9,6}};
		System.out.println("row size"+arr.length);
		System.out.println("column size"+arr[0].length);
		for(int i=0;i<arr.length;i++){
			for(int j=0;j<arr[i].length;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();		
		}
	}
}
