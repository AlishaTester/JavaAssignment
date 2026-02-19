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

/*Check whether Order of inserrtion is applicable for following or not.
1)ArrayList-yes
2)LinkedList-yes
3)Vector-yes
4)Stack-yes
5)PriorityQueue-no
6)LinkedList(Queue)-yes
7)ArrayDeque-yes
8)HashSet-no
9)LinkedHashSet-yes
10)TreeSet-no*/
public class Asssignment83 {
public static void main(String[] args) {
	ArrayList<Integer>a=new ArrayList<Integer>();
	a.add(10);a.add(7);a.add(null);
	System.out.println("ArrayList follow insertion order"+a);
	LinkedList<Integer>a2=new LinkedList<Integer>();
	a2.add(10);a2.add(7);a2.add(null);
	System.out.println("LinkedList follow insertion order"+a2);
	Vector<Integer>a3=new Vector<Integer>();
	a3.add(10);a3.add(7);a3.add(null);
	System.out.println("vector follow insertion order"+a3);
	Stack<Integer>a4=new Stack <Integer>();
	a4.add(10);a4.add(7);a4.add(null);
	System.out.println("Stack follow insertion order"+a4);
	//PriorityQueue-no
	Queue<Integer>a5=new PriorityQueue <Integer>();
	a5.add(10);a5.add(7);a5.add(null);
	System.out.println("queue not follow insertion order and"+a5);
	Queue<Integer>a6=new LinkedList <Integer>();
	a6.add(10);a6.add(7);a6.add(null);
	System.out.println("LinkedList(queue) follow insertion order"+a6);
	Queue<Integer>a7=new ArrayDeque<Integer>();
	a7.add(10);a7.add(7);a7.add(null);
	System.out.println("ArrayDeque follow insertion order"+a7);
	HashSet<Integer>a8=new HashSet<Integer>();
	a8.add(10);a8.add(7);a8.add(null);
	System.out.println("Hashset not follow insertion order"+a8);

	HashSet<Integer>a9=new LinkedHashSet<Integer>();
	a9.add(10);a9.add(7);a9.add(null);
	System.out.println("LinkedHashSet follow insertion order"+a9);
	TreeSet<Integer>a10=new TreeSet<Integer>();
	a10.add(10);a10.add(7);a10.add(null);
	System.out.println("treeset not follow insertion order"+a10);
	
}
}
