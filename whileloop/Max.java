package whileloop;

public class Max {
	public static void main(String[]args) {
		  int num=234;
		  int max=0;
		  while(num!=0) {
			  if(max<num%10) {
				  max = num%10;
			  }
			  num=num/10;
		  }
		  System.out.println(max);
	}
}
				  
		
		  
	
	


