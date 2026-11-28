// Given an integer n, return a string array answer (1-indexed) where:

// answer[i] == "FizzBuzz" if i is divisible by 3 and 5.
// answer[i] == "Fizz" if i is divisible by 3.
// answer[i] == "Buzz" if i is divisible by 5.
// answer[i] == i (as a string) if none of the above conditions are true.
 

// Example 1:

// Input: n = 3
// Output: ["1","2","Fizz"]
// Example 2:

// Input: n = 5
// Output: ["1","2","Fizz","4","Buzz"]
// Example 3:

// Input: n = 15
// Output: ["1","2","Fizz","4","Buzz","Fizz","7","8","Fizz","Buzz","11","Fizz","13","14","FizzBuzz"]
package Leetcode;
import java.util.*;
public class Leetcode412 {
    public List<String> fizzBuzz(int n){
        List<String> answer = new ArrayList<>();
        for(int i = 1; i <=n; i++){
            if(i%3==0 && i%5==0 ){
                answer.add("FizzBuzz");
            }
            else if(i%3==0){
                answer.add("Fizz");
            }
            else if(i%5==0){
                answer.add("Buzz");
            }
            else{
                answer.add(String.valueOf(i));
            }
        }
        return answer;
    }

    public static void main(String[] args){
        
        Leetcode412 obj = new Leetcode412();
        int n = 15;
        List<String> result = obj.fizzBuzz(n);
        System.out.println(result);
    }
    
}