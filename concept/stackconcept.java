package concept;
import java.util.Stack;
public class stackconcept {
	public static void main(String[]args) {
		 Stack<Integer> st=new Stack<>();
		 st.push(25);
		 st.push(36);
		 st.push(23);
		 st.push(3);
		 st.push(31);
		 System.out.println(st);
		 System.out.println("Pop Method :"+st.pop());
		 System.out.println("After pop Method :"+st);
		 System.out.println("Peek Method :"+st.peek());
		 System.out.println("After peek Method :"+st);
		 System.out.println("Size Method :"+st.size());
		 System.out.println("Empty Method :"+st.empty());
		 st.clear();
		 System.out.println("After clear Method :"+st);
		 System.out.println("Capacity :"+st.capacity());
	   }
	}
	  