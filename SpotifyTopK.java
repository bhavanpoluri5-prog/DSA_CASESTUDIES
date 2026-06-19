import java.util.*;

public class SpotifyTopK {

    public static void main(String[] args) {

        int[] listeners = {45,12,78,23,56,89,34,67,18,91,50,39};
        int k = 5;

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int x : listeners) {

            if (minHeap.size() < k) {
                minHeap.add(x);
            } else if (x > minHeap.peek()) {
                minHeap.poll();
                minHeap.add(x);
            }
        }

        ArrayList<Integer> result = new ArrayList<>(minHeap);
        Collections.sort(result, Collections.reverseOrder());

        System.out.println("Top " + k + " Artists:");

        for (int x : result) {
            System.out.println(x + " Million");
        }
    }
}