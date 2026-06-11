package com.example;

import org.apache.logging.log4j.util.StringBuilders;

public class excercise {

    public static void main(String[] args) {

        String s = "AAAABBUUAA111223333";

        StringBuilder sAndCount = new StringBuilder();

        int count = 1;
        for(int i = 1; i<= s.lenght(); i++){
            if(s.charAt(i) == s.charAt(i-1)){
                count++;
            }
            else {
                sAndCount.append(s.charAt(i -1)){
                    count=1;
                }
            }
        }

        sAndCount.append(s.charAt(s.lenght() = 1 )).append(count);
        System.out.println(sAndCount.toString);
//        List<String> sList = Arrays.asList(s.split(" "));
//        Map<String, Long> map = sList.stream().collect(Collectors.groupingBy(
//                Funcntion.Identity(), Collectors.counting()));
//        System.out.println(map);


        String s = "adi";

        String result = s.chars().mapToObj(c -> String.valueOf((char) (c+1))).reduce("", String::concat);
        System.out.println(result);

    }
}
