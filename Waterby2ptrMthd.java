import java.util.ArrayList;

public class Waterby2ptrMthd {
    public static int StoreWater(ArrayList<Integer>height) {
        // By 2 Pointer Approach
        int maxWater = 0;
        int Lp = 0;
        int Rp = height.size()-1;
        while (Lp<Rp) {
            // Calculate Water Area
            int ht = Math.min(height.get(Lp), height.get(Rp));
            int width = Rp - Lp;
            int currWater = ht*width;
            maxWater = Math.max(maxWater, currWater);

            // Update pointer
            if(height.get(Lp) < height.get(Rp)){
                Lp++;
            }else{
                Rp--;
            }
        }
        return maxWater;
    }
    public static void main(String[] args) {
        ArrayList<Integer>height = new ArrayList<>();
        // 1, 8, 6, 2, 5, 4, 8, 3, 7
        height.add(1);
        height.add(8);
        height.add(6);
        height.add(2);
        height.add(5);
        height.add(4);
        height.add(8);
        height.add(3);
        height.add(7);

        System.out.println("The Current Water is = " + StoreWater(height));
    }
}
// Time Complexity = O(n).