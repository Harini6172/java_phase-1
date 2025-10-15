package operators;

public class TernaryOperators {
	public static void main(String[] args) {
		int mark=123;
		String res=(mark>=0&&mark<=100)?((mark>49)?"true":"false"):"invalid marks";
		System.out.println(res);
	}

}
