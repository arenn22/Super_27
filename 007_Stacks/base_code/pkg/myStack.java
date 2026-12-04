package pkg;
import java.util.Scanner;

public class myStack {
	/*  LAST IN FIRST OUT  */
	Node top;

	/* 
		Postcondition: The top will be null.
	*/
	public myStack() {
		top = null;
	}

	/*
		Insert a new Node on top of the stack
	*/
	public void push(int data){
		Node newNode = new Node(data);
		newNode.next = top;
		top = newNode;
	}

	/*
		Removes the top node of the stack
	*/
	public int pop(){
		if (top == null) {
			throw new NoSuchElementException("Stack is empty");
		}
		int data = top.data;
		top = top.next;
		return data;
	}

	/*
		Returns the top value of the stack. Doesn't pop. 
	*/
	public int peek(){
		if (top == null) {
			throw new NoSuchElementException("Stack is empty");
		}
		return top.data;
	}

	/*
		Checks if the stack is empty. 
	*/
	public boolean isEmpty(){
		return top == null;
	}
}
