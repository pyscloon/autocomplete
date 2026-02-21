import java.util.Arrays;
import java.util.Comparator;
import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdIn;
import edu.princeton.cs.algs4.StdOut;
public class Autocomplete {
    private final Term[] terms; // sorted lexicographically by query

    // Initializes the data structure from the given array of terms.
    public Autocomplete(Term[] terms) {
        if (terms == null) throw new IllegalArgumentException("terms array is null");
        // defensive copy & null entry check
        Term[] copy = Arrays.copyOf(terms, terms.length);
        for (Term t : copy) {
            if (t == null) throw new IllegalArgumentException("entry in terms is null");
        }
        Arrays.sort(copy); // natural order: Term.compareTo => lexicographic by query
        this.terms = copy;
    }

    // Returns all terms that start with the given prefix, in descending order of weight.
    public Term[] allMatches(String prefix) {
        if (prefix == null) throw new IllegalArgumentException("prefix is null");
        int r = prefix.length();
        Comparator<Term> prefixComparator = Term.byPrefixOrder(r);
        Term key = new Term(prefix, 0L);

        int first = BinarySearchDeluxe.firstIndexOf(terms, key, prefixComparator);
        if (first == -1) return new Term[0];

        int last = BinarySearchDeluxe.lastIndexOf(terms, key, prefixComparator);
        int count = last - first + 1;
        Term[] matches = Arrays.copyOfRange(terms, first, last + 1);

        // sort matches in descending order by weight
        Arrays.sort(matches, Term.byReverseWeightOrder());
        return matches;
    }

    // Returns the number of terms that start with the given prefix.
    public int numberOfMatches(String prefix) {
        if (prefix == null) throw new IllegalArgumentException("prefix is null");
        int r = prefix.length();
        Comparator<Term> prefixComparator = Term.byPrefixOrder(r);
        Term key = new Term(prefix, 0L);

        int first = BinarySearchDeluxe.firstIndexOf(terms, key, prefixComparator);
        if (first == -1) return 0;
        int last = BinarySearchDeluxe.lastIndexOf(terms, key, prefixComparator);
        return last - first + 1;
    }

    public static void main(String[] args) {

        // read in the terms from a file
        String filename = args[0];
        In in = new In(filename);
        int n = in.readInt();
        Term[] terms = new Term[n];

        for (int i = 0; i < n; i++) {
            long weight = in.readLong();   // read weight
            in.readChar();                 // skip the tab
            String query = in.readLine();  // read query
            terms[i] = new Term(query, weight);
        }

        // number of top matches to print
        int k = Integer.parseInt(args[1]);

        Autocomplete autocomplete = new Autocomplete(terms);

        // read prefixes from standard input
        while (StdIn.hasNextLine()) {
            String prefix = StdIn.readLine();
            Term[] results = autocomplete.allMatches(prefix);

            StdOut.printf("%d matches\n", autocomplete.numberOfMatches(prefix));

            for (int i = 0; i < Math.min(k, results.length); i++) {
                StdOut.println(results[i]);
            }
        }
    }
}
