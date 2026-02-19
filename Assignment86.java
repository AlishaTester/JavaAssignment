package assignmentFolder;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Stack;
import java.util.TreeSet;
import java.util.Vector;

public class Assignment86 {
	public static void main(String[] args) {
		ArrayList<Integer>a=new ArrayList<Integer>();
		a.add(10);a.add(7);a.add(null);Collections.sort(a);
		System.out.println("ArrayList can be sorted"+a);
		LinkedList<Integer>a2=new LinkedList<Integer>();
		a2.add(10);a2.add(7);a2.add(null);Collections.sort(a2);
		System.out.println("LinkedListcan be sorted"+a2);
		Vector<Integer>a3=new Vector<Integer>();
		a3.add(10);a3.add(7);a3.add(null);Collections.sort(a3);
		System.out.println("vector can be sorted"+a3);
		Stack<Integer>a4=new Stack <Integer>();
		a4.add(10);a4.add(7);a4.add(null);Collections.sort(a4);
		System.out.println("Stack fcan be sorted"+a4);
		//PriorityQueue-no
		Queue<Integer>a5=new PriorityQueue <Integer>();
		a5.add(10);a5.add(7);a5.add(null);//Collections.sort(a5);
		System.out.println("queue can  not be be sorted"+a5);
		Queue<Integer>a6=new LinkedList <Integer>();
		a6.add(10);a6.add(7);a6.add(null);//Collections.sort(a6);
		System.out.println("LinkedList can be sorted"+a6);
		Queue<Integer>a7=new ArrayDeque<Integer>();
		a7.add(10);a7.add(7);a7.add(null);//Collections.sort(a7);
		System.out.println("ArrayDeque can  not be be sorted"+a7);
		HashSet<Integer>a8=new HashSet<Integer>();
		a8.add(10);a8.add(7);a8.add(null);//Collections.sort(a8);
		System.out.println("Hashset can  not be be sorted"+a8);

		HashSet<Integer>a9=new LinkedHashSet<Integer>();
		a9.add(10);a9.add(7);a9.add(null);//Collections.sort(a9);
		System.out.println("LinkedHashSet follow insertion order"+a9);
		TreeSet<Integer>a10=new TreeSet<Integer>();
		a10.add(10);a10.add(7);a10.add(null);//Collections.sort(a10);
		System.out.println("treeset can  not be be sorted directly"+a10);
		
}}
