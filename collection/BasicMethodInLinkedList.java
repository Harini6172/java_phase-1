package collection;

import java.util.LinkedList;
import java.util.Scanner;

public class BasicMethodInLinkedList {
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
		System.out.println("After.removeLastOccurrence(2).:."+ll);
		System.out.println("Size:"+ll.size());
		System.out.println("is.empty:"+ll.isEmpty());
		System.out.println("Indexof:"+ll.indexOf(59));
		ll.clear();
		System.out.println("clear+ll");

		}
	}
}




