import java.util.ArrayList;
import java.util.Collections;

public class FindLonlyNums {
    public ArrayList<Integer> PrintLonelynums(ArrayList<Integer> nums) {
        Collections.sort(nums); // Sort the numbers
        ArrayList<Integer> list = new ArrayList<>();

        // Check for lonely numbers in the middle
        for (int i = 1; i < nums.size() - 1; i++) {
            if (nums.get(i - 1) + 1 < nums.get(i) && nums.get(i) + 1 < nums.get(i + 1)) {
                list.add(nums.get(i));
            }
        }

        // Handle the edge cases for the first and last elements
        if (nums.size() == 1) {
            list.add(nums.get(0));
        }
        if (nums.size() > 1) {
            if (nums.get(0) + 1 < nums.get(1)) {
                list.add(nums.get(0));
            }
            if (nums.get(nums.size() - 2) + 1 < nums.get(nums.size() - 1)) {
                list.add(nums.get(nums.size() - 1));
            }
        }
        return list;
    }
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(10);
        nums.add(6);
        nums.add(5);
        nums.add(8);

        // Create an instance of FindLonelyNums to call the method
        FindLonelyNums finder = new FindLonelyNums();
        ArrayList<Integer> lonelyNums = finder.PrintLonelynums(nums);

        // Print the result
        System.out.println("Lonely Numbers: " + lonelyNums);
    }
}
