package DesignPattern;

import java.util.*;

class Demo {
    public static void main(String[] args) {
        String[] words = {"apple", "ant", "bat", "ball"};

        Map<Character, List<String>> map = new HashMap<>();

        for (String word : words) {
            char key = word.charAt(0);

            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(word);
        }

        System.out.println(map);
    }
}