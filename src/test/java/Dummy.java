import io.cucumber.java.hu.Ha;

import java.lang.reflect.Array;
import java.util.*;

public class Dummy {

        public static void main(String[] args) {
            String s="abcabcbb";
            int start=0;
            int end=0;
            int maxlength=0;
            List<Character> list=new ArrayList<>();
            while(end<s.length()){
                if(!list.contains(s.charAt(end))){
                    list.add(s.charAt(end));
                    end++;
                    maxlength=Math.max(maxlength, list.size());


                }
                else{
                    list.remove(Character.valueOf(s.charAt(start)));
                    start++;
                }
            }
            System.out.println( maxlength);
            }
        }