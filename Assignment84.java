package assignmentFolder;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Stack;
import java.util.TreeSet;
import java.util.Vector;

public class Assignment84 {
	public static void main(String[] args) {
		ArrayList<Integer>a=new ArrayList<Integer>();
		a.add(10);a.add(7);a.add(null);
		System.out.println("ArrayList allow null"+a);
		LinkedList<Integer>a2=new LinkedList<Integer>();
		a2.add(10);a2.add(7);a2.add(null);
		System.out.println("LinkedList allow null"+a2);
		Vector<Integer>a3=new Vector<Integer>();
		a3.add(10);a3.add(7);a3.add(null);
		System.out.println("vector allow null"+a3);
		Stack<Integer>a4=new Stack <Integer>();
		a4.add(10);a4.add(7);a4.add(null);
		System.out.println("stack allow null"+a4);
		HashSet<Integer>a9=new LinkedHashSet<Integer>();
		a9.add(10);a9.add(7);a9.add(null);
		System.out.println("LinkedHashSet allow null"+a9);
		Queue<Integer>a6=new LinkedList <Integer>();
		a6.add(10);a6.add(7);a6.add(null);
		System.out.println("LinkedList(queue) allow null"+a6);
		HashSet<Integer>a8=new HashSet<Integer>();
		a8.add(10);a8.add(7);a8.add(null);
		System.out.println("Hashset allow null"+a8);
		
	System.out.println("below will not allow null queue and treeset and arraydeque");
		Queue<Integer>a5=new PriorityQueue <Integer>();
		a5.add(10);a5.add(7);a5.add(null);
		System.out.println("queue not allow null"+a5);
		
		Queue<Integer>a7=new ArrayDeque<Integer>();
		a7.add(10);a7.add(7);a7.add(null);
		System.out.println("ArrayDeque will not llow null"+a7);
		

		
		TreeSet<Integer>a10=new TreeSet<Integer>();
		a10.add(10);a10.add(7);a10.add(null);
		System.out.println("treeset not allow null"+a10);
		
}}
