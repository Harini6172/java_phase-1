package mutablestring;
public class StringBufferConcept {
	public static void main(String[]args) {
		String st1 ="Kavin";
		StringBuffer sb=new StringBuffer() ;
		System.out.println(sb.capacity());
		System.out.println(sb.length());
		sb.append(st1);
		System.out.println(sb);
		System.out.println(sb.capacity());
		System.out.println(sb.length());
		sb.append("Kumar is a good boy");
		System.out.println(sb);
		System.out.println(sb.capacity());
		System.out.println(sb.length());
		System.out.println(sb);
		sb.reverse();
		System.out.println(sb);
	}
}
		
		
		
		
