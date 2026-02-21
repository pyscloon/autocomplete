import java.util.Comparator;
import java.util.Objects;

public class BinarySearchDeluxe {

    // Returns the index of the first key in the sorted array a[] that is equal to the search key, or -1 if no such key.
    public static <Key> int firstIndexOf(Key[] a, Key key, Comparator<Key> comparator) {
        if (a == null || key == null || comparator == null)
            throw new IllegalArgumentException("Arguments must not be null");

        int lo = 0;
        int hi = a.length - 1;
        int result = -1;

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int cmp = comparator.compare(a[mid], key);
            if (cmp < 0) {
                lo = mid + 1;
            } else if (cmp > 0) {
                hi = mid - 1;
            } else {
                // found a match, but continue search on left half to find first
                result = mid;
                hi = mid - 1;
            }
        }
        return result;
    }

    // Returns the index of the last key in the sorted array a[] that is equal to the search key, or -1 if no such key.
    public static <Key> int lastIndexOf(Key[] a, Key key, Comparator<Key> comparator) {
        if (a == null || key == null || comparator == null)
            throw new IllegalArgumentException("Arguments must not be null");

        int lo = 0;
        int hi = a.length - 1;
        int result = -1;

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int cmp = comparator.compare(a[mid], key);
            if (cmp < 0) {
                lo = mid + 1;
            } else if (cmp > 0) {
                hi = mid - 1;
            } else {
                // found a match, but continue search on right half to find last
                result = mid;
                lo = mid + 1;
            }
        }
        return result;
    }

    // unit testing
    public static void main(String[] args) {
        Integer[] a = {1, 2, 2, 2, 3, 4, 5};
        Comparator<Integer> cmp = Integer::compareTo;
        int first = firstIndexOf(a, 2, cmp);
        int last = lastIndexOf(a, 2, cmp);
        System.out.println("first index of 2: " + first); // 1
        System.out.println("last index of 2: " + last);   // 3
    }
}
