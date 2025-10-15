package method;

public class OverLoading {
	void sum(int num1,int num2) {
		System.out.println(num1+num2);
	}
	void sum(int num1,float num2) {
		System.out.println(num1+num2);
	}
	void sum(int num1,int num2,int num3) {
		System.out.println(num1+num2+num3);
	}
	public static void main(String[]args) {
		OverLoading o=new OverLoading();
		o.sum(2, 2.0f);
		o.sum(4,6,7);
		o.sum(1,2);
	}
	
}	
//first checks for direct matching
//second checks for implicit matching
//if input matches the both method,then it is ambiguity exception.