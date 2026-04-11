import java.util.*;

// 1.4 Maximum of All Subarrays of Size k
// (Deque-based sliding window max)
// Input: arr = [1,3,-1,-3,5,3,6,7], k = 3
// Output: [3,3,5,5,6,7]

public class Main{
    public static List <Integer> maxSubArray (int arr[], int k){
        List <Integer> list = new ArrayList<>();
        Deque <Integer> dq = new LinkedList<>();

        for (int i=0; i<arr.length; i++){
            while (!dq.isEmpty() && i-k >= dq.peekFirst()){
                dq.removeFirst();
            }
            while (!dq.isEmpty() && arr[i] >= dq.peekLast()){
                dq.removeLast();
            }
            dq.addLast(i);

            if (i >= k-1){
                list.add (arr[dq.peekFirst()]);
            }
        }
        return list;
    }
    public static void main(String args[]){
        int arr[]  = {1,3,-1,-3,5,3,6,7};
        int k = 3;
        System.out.print (maxSubArray(arr, k));
    }
}