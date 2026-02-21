import java.util.Comparator;
import java.util.Objects;

public class Term implements Comparable<Term> {
    private final String query;
    private final long weight;

    // Initializes a term with the given query string and weight.
    public Term(String query, long weight) {
        if (query == null) throw new IllegalArgumentException("query is null");
        if (weight < 0) throw new IllegalArgumentException("weight is negative");
        this.query = query;
        this.weight = weight;
    }

    // Compares the two terms in descending order by weight.
    public static Comparator<Term> byReverseWeightOrder() {
        return new Comparator<Term>() {
            @Override
            public int compare(Term a, Term b) {
                // descending by weight
                return Long.compare(b.weight, a.weight);
            }
        };
    }

    // Compares the two terms in lexicographic order,
    // but using only the first r characters of each query.
    public static Comparator<Term> byPrefixOrder(final int r) {
        if (r < 0) throw new IllegalArgumentException("r is negative");
        return new Comparator<Term>() {
            @Override
            public int compare(Term a, Term b) {
                String sa = a.query;
                String sb = b.query;
                int na = sa.length();
                int nb = sb.length();
                int lim = Math.min(Math.min(na, nb), r);

                // compare char-by-char up to lim
                for (int i = 0; i < lim; i++) {
                    char ca = sa.charAt(i);
                    char cb = sb.charAt(i);
                    if (ca != cb) return ca - cb;
                }

                // if we compared r chars (or r==0), they are equal w.r.t. prefix order
                if (r <= lim) return 0;

                // we've compared all characters up to min(na, nb) and min < r
                // now if one string ended before r, shorter one is less
                if (na < nb) return -1;
                if (na > nb) return +1;
                return 0; // equal
            }
        };
    }

    // Compares the two terms in lexicographic order by query.
    @Override
    public int compareTo(Term that) {
        if (that == null) throw new IllegalArgumentException("that is null");
        return this.query.compareTo(that.query);
    }

    // Returns a string representation: weight, tab, query
    @Override
    public String toString() {
        return weight + "\t" + query;
    }

    // Accessors (not required by spec, but handy)
    public String getQuery() {
        return query;
    }

    public long getWeight() {
        return weight;
    }

    // unit testing
    public static void main(String[] args) {
        Term t1 = new Term("apple", 10);
        Term t2 = new Term("app", 5);
        Term t3 = new Term("banana", 20);

        System.out.println("compareTo (lexicographic): " + t1.compareTo(t2)); // >0 (apple > app)
        System.out.println("byReverseWeightOrder (t1 vs t3): " + Term.byReverseWeightOrder().compare(t1, t3)); // >0 (20 > 10 => t3 first)
        System.out.println("byPrefixOrder(3) (t1 vs t2): " + Term.byPrefixOrder(3).compare(t1, t2)); // compare "app" vs "app" => 0
        System.out.println(t1); // prints "10\tapple"
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Term)) return false;
        Term term = (Term) o;
        return weight == term.weight && query.equals(term.query);
    }

    @Override
    public int hashCode() {
        return Objects.hash(query, weight);
    }
}
