import java.util.*;

public class UnionOfArrays {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5, 6, 7, 8};
        int[] arr2 = {6, 7, 8, 9, 10, 11, 12};
        System.out.println(lenghtOfUnion (  arr1 , arr2 ));;
    }
    public static int lenghtOfUnion ( int[] arr1 , int[] arr2 ) {

        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < arr1.length; i++) {
            set.add(arr1[i]);
        }
        for (int j = 0; j < arr2.length; j++) {
            set.add(arr2[j]);
        }
        return set.size();
    }
}
