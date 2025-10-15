package concept;
import java.util.Queue;
import java.util.LinkedList;
public class QueueConcept {
	public static void main(String[]args) {
		Queue<String> q=new LinkedList<>();
		q.add("Haru");
		q.add("Sound");
		q.add("Charu");
		q.add("Priya");
		q.add("Anuja");
		q.add("kavi");
		q.add("Shalu");
		q.add("Kalaka");
		System.out.println("Poll element : "+q.poll());
		System.out.println("After pool Method "+q);
		System.out.println("Peek Method "+q.size());
		System.out.println("Size Method "+q.size());
		System.out.println("Empty Method "+q.isEmpty());
		q.clear();
		System.out.println("After clear Method "+q);
	}
}
