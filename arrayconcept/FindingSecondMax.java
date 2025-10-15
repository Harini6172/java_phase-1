package arrayconcept;

public class FindingSecondMax {
	public static void main(String[]args) {
		int arr[]= {1,2,3,4,5,6};
		int max=arr[0];
		int secmax=arr[0];
		if(arr[0]>arr[1]) {
			max=arr[0];
			secmax=arr[1];
		}
		else {
			max=arr[0];
			secmax=arr[0];
		}
		for(int i=2;i<arr.length;i++) {
			if(arr[i]>max) {
				secmax=max;
				max=arr[i];
			}
			else if(arr[i]>secmax && arr[i]!=max) {
				secmax=arr[i];
			}
			
		}
		System.out.println("First max : " +max);
		System.out.println("Second max : " +secmax);
				
	}

}