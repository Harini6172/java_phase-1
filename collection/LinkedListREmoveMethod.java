package collection;

import java.util.LinkedList;
import java.util.Scanner;

public class LinkedListREmoveMethod {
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
		ll.removeFirst();
		System.out.println("Add At First "+ll);
		ll.removeLast();
		System.out.println("Add At Last "+ll);
		ll.remove(2);
		System.out.println("Add "+ll);
		ll.removeFirstOccurrence(2);
		System.out.println("afterFirstOccurrence : ");
		ll.removeFirstOccurrence(2);
		System.out.println("afterFirstOccurrence : ");
		ll.remove();
		System.out.println("after remove :"+ll);
		}
	}
}
//System.out.println("After.removeLastOccurrence(2).:."+ll);
//System.out.println("size.:.+ll.size());
//System.out.println("is.empty.:."+ll.isEmpty());
//System.out.println("Indexof.().:."+ll.indexof(0:59));
//ll,clear();
//System.out.println("clear.:.+ll");



















		
		
		
		