import java.util.ArrayList;

public class PairSum2Twoptr {
    public static boolean PrintSumPair(ArrayList<Integer>list, int target) {
        int bp = -1;  // bp=breaking Point
        int n = list.size();
        for(int i=0;i<n;i++){
            if(list.get(i) > list.get(i+1)){
                bp = i;
                break;
            }
        }
        int Lp = bp+1;
        int Rp = bp;
        while (Lp != Rp) {
            // Case1
            if(list.get(Lp)+list.get(Rp) == target){
                return true;
            }
            // Case2
            if(list.get(Lp)+list.get(Rp) < target){
                Lp = (Lp+1)%n;
            }else{
                // Case3
                Rp = (n+Rp-1)%n;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        ArrayList<Integer>list = new ArrayList<>();
        list.add(11);
        list.add(15);
        list.add(6);
        list.add(8);
        list.add(9);
        list.add(10);
        int target = 16;
        System.out.println(PrintSumPair(list, target));
    }
}
