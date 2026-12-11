import java.util.*;

class SortCities {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of cities: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] cities = new String[n];
        System.out.println("Enter city names:");
        for (int i = 0; i < n; i++) {
            cities[i] = sc.nextLine();
        }

        Arrays.sort(cities);
        System.out.println("Ascending:");
        for (String c : cities) System.out.println(c);

        Arrays.sort(cities, Collections.reverseOrder());
        System.out.println("Descending:");
        for (String c : cities) System.out.println(c);
    }
}
