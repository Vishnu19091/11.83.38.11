package DSA;

import java.util.*;

public class SnakeDraft {
	public static long snakeDraft(int N, int[] a){
		if(N == 0) return 0;

		if(N == 1) return a[0];
		
		long teamA = 0;
		long teamB = 0;

        for (int i = 0; i < N; i++) {

            if (i / 2 % 2 == 0) {

                if (i % 2 == 0) {
                    teamA += a[i];
                } else {
                    teamB += a[i];
                }

            } else {

                if (i % 2 == 0) {
                    teamB += a[i];
                } else {
                    teamA += a[i];
                }
            }

            System.out.println(a[i]);
            System.out.println(teamA + " " + teamB);
        }
		long finalSum = Math.abs(teamA - teamB);
		
		System.out.println(finalSum);
		return finalSum;
	}


	public static void main(String[] args){
		snakeDraft(6, new int[]{7,6,5,4,3,2});
	}
}
