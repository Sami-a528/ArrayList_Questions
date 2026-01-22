import java.util.ArrayList;

public class PairSum1Twoptr {
    public static boolean PrintSum(ArrayList<Integer>list, int target) {
        int Lp = 0;
        int Rp = list.size()-1;
        while (Lp < Rp) {
            //case1
            if(list.get(Lp)+list.get(Rp)==target){
                return true;
            }
            // case2
            if(list.get(Lp)+list.get(Rp)<target){
                Lp++;
            }else{
                //case3
                Rp--;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        ArrayList<Integer>list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        int target = 5;
        System.out.println(PrintSum(list, target));
    }
}
