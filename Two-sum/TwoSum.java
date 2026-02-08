import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static void main(String[] args) {
        TwoSum duasSomas = new TwoSum();
        System.out.println(Arrays.toString(duasSomas.twoSum(new int[]{2,7,11,15}, 9)));
    }

    public int[] twoSum(int[] nums, int target) {    
        Map<Integer, Integer> mapa = new HashMap<>();
        for(int i = 0; i< nums.length;i++){
            int x = target - nums[i];
            if(mapa.containsKey(x)){
                return new int[]{mapa.get(x),i};
            }
            mapa.put(nums[i], i);
        }   
        return null;
    }
}

