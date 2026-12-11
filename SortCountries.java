import java.util.*;

class SortCountries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of countries: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] countries = new String[n];
        System.out.println("Enter country names:");
        for (int i = 0; i < n; i++) {
            countries[i] = sc.nextLine();
        }

        Arrays.sort(countries);
        System.out.println("Ascending:");
        for (String c : countries) System.out.println(c);

        Arrays.sort(countries, Collections.reverseOrder());
        System.out.println("Descending:");
        for (String c : countries) System.out.println(c);
    }
}
