import java.util.LinkedHashSet;


// Least Recently Used
public class WebCacheExample {

    LinkedHashSet<Integer> list; // Data structure to implement cache
    int MAXSIZE; // Maximum size of the cache
    static int faults; // Count total number of page faults

    // Constructor
    public WebCacheExample(int cacheSize) {
        list = new LinkedHashSet<>();
        MAXSIZE = cacheSize;
        faults = 0;
    }

    // Handle page fault
    public void refer(int page) {
        if (!list.contains(page)) {
            faults++;

            if (list.size() == MAXSIZE) {
                // Eviction policy: remove the least recently used page
                int first = list.iterator().next();
                list.remove(first);
            }

            list.add(page);
        } else {
            // Move the recently used page to the end
            list.remove(page);
            list.add(page);
        }
    }

    public static void main(String[] args) {
        int[] pages = {7, 0, 1, 2, 0, 3, 0, 4, 2, 3, 0, 3};

        int cacheSize = 5;
        WebCacheExample webCache = new WebCacheExample(cacheSize);

        // Process each page
        for (int page : pages) {
            webCache.refer(page);

            System.out.println("Page:" + page + " Cache:" + webCache.list);
        }
        System.out.println("\nTotal Page Faults:" + faults);
    }
}
