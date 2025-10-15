package collection;
import java.util.Scanner;
import java.util.LinkedList;
public class LinkedListAddMethod {
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	LinkedList<Integer> ll=new LinkedList<>();
	ll.add(2);
	ll.add(39);
	ll.add(59);
	ll.add(7);
	ll.add(15);
	ll.add(66);
	System.out.println("Original"+ll);
	ll.addFirst(3);
	System.out.println("Add At First "+ll);
	ll.addLast(2);
	System.out.println("Add At Last "+ll);
	ll.add(1,1);
	System.out.println("Add "+ll);
	}
}
