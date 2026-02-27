import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FindSmallestNumber {

    void main() {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(3);
        list.add(4);
        list.add(-1);
        list.add(1);
        System.out.println(findSmallestMissingPositive(list));
    }

    public static int findSmallestMissingPositive(List<Integer> orderNumbers) {
        long smalInt = 1;
        if(orderNumbers != null && !orderNumbers.isEmpty()){
             if(orderNumbers.size() <= 1000){
                Collections.sort(orderNumbers);
                for(int i=0 ;i<orderNumbers.size()-1;i++){
                    long value = orderNumbers.get(i);
                    long value1 = orderNumbers.get(i++);
                   if(value>=(1000*(Math.pow(-10,9))) && value <= (1000*Math.pow(10,9)) && value1 >= (1000*(Math.pow(-10,9))) &&
                           value1 <= (1000*Math.pow(10,9))) {
                       smalInt = value1 - value;
                       System.out.println(value1 +"-"+ value +":"+smalInt);
                       /* if(smalInt == 1){
                           System.out.println(smalInt);
                        }*/
                   }
                }
            }


        }


        return (int)smalInt;
    }
}
