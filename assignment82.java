package assignmentFolder;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Stack;
import java.util.Vector;
//Check whether indexing is applicable for following or not.
/*1)ArrayList=yes
2)LinkedList=yes
3)Vector=yes
4)Stack=yes
5)PriorityQueue=n0
6)LinkedList(Queue)
7)ArrayDeque
8)HashSet=no
9)LinkedHashSet=no
10)TreeSet=no*/
public class assignment82 {
public static void main(String[] args) {
	//ArrayList both it will follow indexing and orderinsertion
	ArrayList <Integer>a=new ArrayList <Integer>();
	a.add(30);a.add(20);a.add(100);
	System.out.println("ArrayLIST"+a);
	System.out.println("array indexing "+a.get(0));
	//it followindexand insertaionorder
	//LinkedList both it will follow indexing and orderinsertion
	LinkedList <Integer>a2=new LinkedList <Integer>();
	a2.add(80);a2.add(60);a2.add(1);
	System.out.println("LinkedLIST"+a2);
	System.out.println("linked list indexing "+a2.get(1));
	//vector both it will follow indexing and orderinsertion
	Vector <Integer>a3=new Vector <Integer>();
	a3.add(300);a3.add(260);a3.add(10);
	System.out.println("vector"+a3);
	System.out.println("vector indexing "+a3.get(1));
	//Stack both it will follow indexing and orderinsertion
	Stack<Integer>a4=new Stack <Integer>();
	a4.add(0);a4.add(7);a4.add(10);
	System.out.println("STACK"+a4);
	System.out.println("STACK indexing "+a4.get(1));
	//PriorityQueque both it will follow indexing and orderinsertion
	PriorityQueue<Integer>a5=new PriorityQueue <Integer>();
	a5.add(89);a5.add(7);a5.add(10);
	System.out.println("PriorityQueque"+a5);
	System.out.println("PriorityQueque indexing "+a5);
	//LinkedList(Queue),follow order of insertion not an indexing
	Queue<Integer> queue = new LinkedList<>();
	queue.add(90);queue.add(34);queue.add(44);queue.add(45);queue.add(78);
	System.out.println("LinkedListQueque "+queue);
	//ArrayDeque=follow order of insertion
	ArrayDeque<Integer> queue2 = new ArrayDeque<>();
	queue2.add(90);queue2.add(34);queue2.add(44);queue2.add(45);queue2.add(78);
	System.out.println("LinkedListQueque "+queue2);
	//

}
}
