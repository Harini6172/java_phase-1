package whileloop;

public class Min {
	public static void main(String[]args) {
		  int num=2351;
		  int min=1;
		  while(num!=0) {
			  if(min>num%10) {
				  min = num%10;
			  }
			  num=num/10;
		  }
		  System.out.println(min);
	}
}
				  


