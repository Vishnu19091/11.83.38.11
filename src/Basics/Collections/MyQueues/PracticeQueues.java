package Basics.Collections.MyQueues;

import java.util.*;

public class PracticeQueues {
    public static void main(String[] args) {
        Queue<Integer> q = new ArrayDeque<>();

        q.offer(1);
        q.offer(2);
        q.offer(3);
        q.offer(4);
        q.offer(5);
        q.offer(6);

//        test();
//        binNum(5);
//        reverseQueue(q);
//        reverseFirstK(q, 3);
//        interleaveQueue(q);
        System.out.println(timeRequiredToBuy(new int[]{5,1,1,1}, 0));
    }


//    Problem statement
//    There are n people standing in a queue. Each person wants to buy a certain number of tickets.
//            - Each person buys exactly one ticket per turn.
//            - Buying one ticket takes 1 second.
//- After buying a ticket, if they still need more tickets, they go to the back of the queue.
//            - If they have bought all their tickets, they leave the queue.
//    Your task is to find how many seconds the person at index k needs to finish buying all their tickets.
    public static int timeRequiredToBuy(int[] tickets, int k) {
        Queue<Integer> q = new ArrayDeque<>();

        for(int i = 0; i < tickets.length; i++) q.offer(i);

        int time = 0;

        while(tickets[k] != 0){
            int curr = q.poll();
            tickets[curr]--;

            if(tickets[curr] > 0) q.offer(curr);

            time++;
        }

        return time;

    }

//    Given a queue of even length N, rearrange its elements by interleaving the first half with the second half.
//    In simple words:
//            - Take the first element from the first half.
//            - Take the first element from the second half.
//            - Repeat until all elements are processed.
    public static void interleaveQueue(Queue<Integer> q) {
        Queue<Integer> first = new ArrayDeque<>();

        int m = q.size()/2, i =0;

        while(i < m){
            first.offer(q.poll());
            i++;
        }

        while(!first.isEmpty()){
            q.offer(first.poll());
            q.offer(q.poll());
        }
        System.out.println(q);
    }

//    Use Queue and Deque.
//    Don't create another Queue.
//    Time complexity: O(n).
//    Auxiliary space: O(k).
    public static void reverseFirstK(Queue<Integer> q, int k) {
        if(k == 0){
            System.out.println(q);
            return;
        }

        Deque<Integer> stack = new ArrayDeque<>();
        int n = q.size();


        int remaining = n - k;

        int i = 0;
        while(i < k){
            stack.push(q.poll());
            i++;
        }


        while(i > 0){
            q.offer(stack.pop());
            i--;
        }

        while(i < remaining){
            q.offer(q.poll());
            i++;
        }

        System.out.println(q);
    }

    public static void reverseQueue(Queue<Integer> q) {
//        Use Java Collection Framework.
//        You can use Stack or ArrayDeque.
//        Don't use another Queue.
//        Aim for O(n) time complexity.

        Deque<Integer> stack = new ArrayDeque<>();
        while(!q.isEmpty()){
            stack.push(q.poll());
        }

        while(!stack.isEmpty()){
            q.offer(stack.pop());
        }
        System.out.println(q);
    }

    //    Easy
    //    Problem 1: Generate Binary Numbers from 1 to N
    //    Given an integer N, generate binary representations of all numbers from 1 to N in increasing order.
    public static void binNum(int n) {
        Queue<String> q = new ArrayDeque<>();

        q.offer("1");

        for (int i = 0; i < n; i++) {

            // 1. Remove front element
            String current = q.poll();

            // 2. Print it
            System.out.println(current);

            // 3. Generate next two binary numbers
            // 4. Insert them into queue
            q.offer(current+"0");
            q.offer(current+"1");
        }
    }

    public static void test(){
        Queue<Integer> q = new ArrayDeque<>();

        q.offer(1);
        q.offer(2);
        q.offer(3);
        q.offer(4);
        q.offer(5);

        System.out.println(q);
        System.out.println("Front: " + q.peek());
        System.out.println(q.poll());
        System.out.println(q.poll());
        System.out.println(q.poll());
        System.out.println(q.poll());
        System.out.println(q.poll());
        System.out.println(q.peek());
    }
}
