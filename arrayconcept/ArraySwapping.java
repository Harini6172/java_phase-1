package arrayconcept;

public class ArraySwapping {
	public static void main(String[]args) {
		int arr[]= {25,99,15,46,78,93};
	    int temp = arr[0];
		arr[0]=arr[2];
		for(int i=0;i<arr.length;i++) {
			System.out.println(i+":" +arr[i]);
		}
		System.out.println("for each loop");
		for(int n:arr) {
			System.out.println(n);
			
		}
	}

}
