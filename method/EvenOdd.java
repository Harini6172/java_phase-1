package method;

public class EvenOdd {
	boolean isEven(int num) {
			if(num% 2==0) {
				return true;
			}
		return false;
	}
	public static void main(String[]args) {
		EvenOdd eo=new EvenOdd();
		System.out.println(eo.isEven(17)?"Even":"Odd");
		System.out.println(eo.isEven(12)?"Even":"Odd");
		
	}
}
