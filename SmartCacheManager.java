import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Real-World Core Java Project: Smart Cache Manager
 * Demonstrates an in-memory cache utilizing an LRU (Least Recently Used) eviction policy.
 */
public class SmartCacheManager {

    /**
     * Inner class representing the Cache. 
     * Extends LinkedHashMap to utilize its built-in ordering capabilities.
     */
    static class LRUCache<K, V> extends LinkedHashMap<K, V> {
        private final int capacity;
        private int hits;
        private int misses;
        private int evictions;

        // Constructor: capacity, loadFactor, accessOrder (true for LRU)
        public LRUCache(int capacity) {
            super(capacity, 0.75f, true);
            this.capacity = capacity;
            this.hits = 0;
            this.misses = 0;
            this.evictions = 0;
        }

        /**
         * Overridden method from LinkedHashMap.
         * Triggered automatically after every put() operation.
         * If it returns true, the oldest entry (Least Recently Used) is removed.
         */
        @Override
        protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
            if (size() > capacity) {
                evictions++;
                return true;
            }
            return false;
        }

        /**
         * Retrieves an item and tracks hits and misses.
         */
        @Override
        public V get(Object key) {
            V value = super.get(key);
            if (value != null) {
                hits++;
            } else {
                misses++;
            }
            return value;
        }

        // Getters for Cache Statistics
        public int getCapacity() { return capacity; }
        public int getHits() { return hits; }
        public int getMisses() { return misses; }
        public int getEvictions() { return evictions; }

        /**
         * Clears cache data and resets statistics.
         */
        public void clearCache() {
            super.clear();
            this.hits = 0;
            this.misses = 0;
            this.evictions = 0;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("====================================");
        System.out.println("   INITIALIZE SMART CACHE MANAGER   ");
        System.out.println("====================================");
        
        int capacity = 0;
        while (capacity <= 0) {
            try {
                System.out.print("Enter Maximum Cache Size (e.g., 3): ");
                capacity = scanner.nextInt();
                if (capacity <= 0) {
                    System.out.println("Error: Capacity must be greater than 0.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid integer.");
                scanner.next(); // clear the invalid input
            }
        }

        LRUCache<String, String> cache = new LRUCache<>(capacity);
        scanner.nextLine(); // Consume newline character

        while (true) {
            System.out.println("\n====================================");
            System.out.println("        SMART CACHE MANAGER         ");
            System.out.println("====================================");
            System.out.println("1. Add Data (PUT)");
            System.out.println("2. Get Data (GET)");
            System.out.println("3. Remove Data");
            System.out.println("4. Display Cache");
            System.out.println("5. Clear Cache");
            System.out.println("6. Exit");
            System.out.println("------------------------------------");
            System.out.printf("Current Cache Size : %d / %d\n", cache.size(), cache.getCapacity());
            System.out.printf("Cache Hits         : %d\n", cache.getHits());
            System.out.printf("Cache Misses       : %d\n", cache.getMisses());
            System.out.printf("Evictions (LRU)    : %d\n", cache.getEvictions());
            System.out.println("====================================");
            System.out.print("Enter Choice: ");

            int choice = -1;
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 6.");
                scanner.nextLine(); // Clear bad input
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter Key (e.g., StudentID): ");
                    String putKey = scanner.nextLine();
                    System.out.print("Enter Value (e.g., Student Name): ");
                    String putValue = scanner.nextLine();
                    cache.put(putKey, putValue);
                    System.out.println("-> Data successfully added to cache.");
                    break;

                case 2:
                    System.out.print("Enter Key to Retrieve: ");
                    String getKey = scanner.nextLine();
                    String retrievedValue = cache.get(getKey);
                    if (retrievedValue != null) {
                        System.out.println("-> CACHE HIT: Value is [" + retrievedValue + "]");
                    } else {
                        System.out.println("-> CACHE MISS: Data not found in cache.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Key to Remove: ");
                    String removeKey = scanner.nextLine();
                    if (cache.containsKey(removeKey)) {
                        cache.remove(removeKey);
                        System.out.println("-> Data removed from cache.");
                    } else {
                        System.out.println("-> Error: Key not found.");
                    }
                    break;

                case 4:
                    System.out.println("\n--- Current Cache Content ---");
                    if (cache.isEmpty()) {
                        System.out.println("Cache is currently empty.");
                    } else {
                        // LinkedHashMap maintains iteration order based on access (Oldest -> Newest)
                        System.out.println("[Least Recently Used -> Most Recently Used]");
                        for (Map.Entry<String, String> entry : cache.entrySet()) {
                            System.out.println("Key: " + entry.getKey() + " | Value: " + entry.getValue());
                        }
                    }
                    System.out.println("-----------------------------");
                    break;

                case 5:
                    cache.clearCache();
                    System.out.println("-> Cache has been completely cleared and statistics reset.");
                    break;

                case 6:
                    System.out.println("Exiting Smart Cache Manager. Goodbye!");
                    scanner.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("-> Invalid choice. Please select an option from 1 to 6.");
            }
        }
    }
}