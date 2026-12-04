import pkg.*;
import java.util.*;
import java.time.*;
import java.lang.*;

class main {
	public static void main(String args[]) {
		
	}

	public static void RadixSort(int[] arr) {
		myQueue[] buckets = new LinkedList[10];

		for (int i = 0; i < buckets.length; i++) {
			buckets[i] = new myQueue();
		}

		int max = 0;
		for (int i : arr) {
			max = Math.max(max, i);
		}

		for (int place = 1; max / place > 0; place *= 10) {
			for (int i : arr) {
				int digit = (i / place) % 10;
				buckets[digit].enqueue(i);
			}

			
		}
	}
}