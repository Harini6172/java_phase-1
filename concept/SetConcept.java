package concept;
import java.util.HashSet;
import java.util.Set;
public class SetConcept {
	public static void main(String[]args) {
		Set<String> st=new HashSet<>();
		st.add("Harini");
		st.add("Harini");
		st.add("Charulatha");
		st.add("Charulatha");
		st.add("Sound");
		st.add("Sound");
		st.add("Shanavas");
		st.add("Shanavas");
		System.out.println(st);
		System.out.println("size of this set is : "+st.size());
	}
}
