package stringconcept;

public class IndexOfMethod {
	public static void main(String[]args) {
		String st1= "Kavin is a excellent in VCET";
		System.out.println(st1.indexOf("i"));
		System.out.println(st1.indexOf("is"));		
		System.out.println(st1.indexOf("bad"));		
		System.out.println(st1.indexOf("i"));		
		System.out.println(st1.indexOf("e"));		
		System.out.println(st1.indexOf("e",15));		
		System.out.println(st1.indexOf("e",18,25));
		System.out.println(st1.indexOf("pro"));
	    System.out.println(st1.indexOf("protected"));
		
	}

}
