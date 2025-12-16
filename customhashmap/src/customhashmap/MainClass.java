package customhashmap;

import java.util.ArrayList;

public class MainClass {

    public static void main(String[] args) {

        CustomHashMap<String,Integer> map=new CustomHashMap();
        map.put("a",1);
        map.put("b",2);
        map.put("c",3);
        map.put("d",4);
        System.out.println(map.get( "a"));
        ArrayList<String> keys=map.keySet();
        for(int i=0;i<keys.size();i++){
            System.out.println(keys.get(i)+" "+map.get(keys.get(i)));
        }
    }

}
