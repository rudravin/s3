package slip;

import java.util.*;

class s31{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of cities: ");
        int n = sc.nextInt();
        String cities[] = new String[n];

        System.out.println("Enter city names:");
        for (int i = 0; i < n; i++) {
            cities[i] = sc.next();
        }

        Arrays.sort(cities);

        System.out.println("\nCities in Ascending Order:");
        for (String c : cities) System.out.println(c);
    }
}
