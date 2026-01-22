import java.util.ArrayList;
import java.util.List;

public class BeautifulArrList {
    public static List<Integer> beautifulArray(int n) {
        List<Integer> result = new ArrayList<>();
        generateBeautifulArray(result, n);
        return result;
    }

    private static void generateBeautifulArray(List<Integer> result, int n) {
        if (n == 1) {
            result.add(1);
            return;
        }

        // Generate the beautiful array for odd numbers
        for (int i = 1; i <= n; i += 2) {
            result.add(i);
        }

        // Generate the beautiful array for even numbers
        for (int i = 2; i <= n; i += 2) {
            result.add(i);
        }
    }

    public static void main(String[] args) {
        int n = 5; // Example input
        List<Integer> beautifulArray = beautifulArray(n);
        System.out.println(beautifulArray);
    }
}