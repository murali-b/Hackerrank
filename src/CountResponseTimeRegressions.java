import java.util.ArrayList;
import java.util.List;

public class CountResponseTimeRegressions {
    void main() {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(100);
        list.add(200);
        list.add(150);
        list.add(300);
        System.out.println(countResponseTimeRegressions(list));
    }
    public static int countResponseTimeRegressions(List<Integer> responseTimes) {
        // Write your code here
        if(responseTimes == null || responseTimes.isEmpty() ||
                responseTimes.size()>1000)
            return 0;

        int count=0;
        long prevValues = 0;
        for(int i =0; i < responseTimes.size(); i++){
            if(responseTimes.get(i) >= 1 && (responseTimes.get(i) <= (1000*Math.pow(10,9))) && i != 0){
                prevValues += responseTimes.get(i-1);
                if(responseTimes.get(i) > (prevValues/i))
                    count++;
            }
        }
        return count;
    }
}
