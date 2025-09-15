import java.util.*;

import static java.util.Arrays.stream;

public class StreamPractice {
    
    public  static  String str[] = {"aasdasdf","er","er","afy","deee","eeea","a"};
    public static Integer [] arr={1,2,3,4,6,5,7};

    static ArrayList<String> srtlist =new ArrayList<>(Arrays.asList(str)) ;
    static ArrayList<Integer> Intlist =new ArrayList<>(Arrays.asList(arr)) ;

    //Write a program to find the sum of all elements in a list using Java Stream API
    public static void program1() {
        Integer sum = Intlist.stream().mapToInt(Integer::intValue).sum();
        System.out.println("sum of all numbers=" + sum);
    }
        //Given a list of integers, write a program to find and print the maximum element using Java Stream API
        public static void program2() {
        Integer Max  =Intlist.stream().max(Integer::compare).orElseThrow();
        System.out.println("maximum of all numbers="+ Max);
    }

    //Write a program to filter out all the even numbers from a list using Java Stream API
    public static void program3() {
        List<Integer> evenList=Intlist.stream().filter(x->x%2==0).toList();
        System.out.println("even no  of all numbers="+ evenList);
    }

   // Write a program to convert a list of strings to uppercase using Java Stream API.
   public static void program4() {
       List<String> uppercase=srtlist.stream().map(s -> s.toUpperCase()).toList();
       System.out.println("Uppercase ="+ uppercase);
   }
    public static void program6() {
        List<String> sortedlist=srtlist.stream().sorted().toList();
        System.out.println("sorted="+ sortedlist);
    }
    public static void program7() {
        String string = "";
        for(String i : srtlist) {
            string = string + i;
        }
        System.out.println("Concat String "+string);

        //using stream
        Optional<String> reduce = srtlist.stream().reduce((a, b) -> (a + b));
        System.out.println(reduce.get());


    }
    //Write a program to find the longest string in a list of strings using Java Stream API.
    public static void program8() {
        String longeststring = srtlist.stream().max(Comparator.comparing(String::length)).get();
        System.out.println("Longest String= "+ longeststring);
    }

    //Given a list of integers, write a program to find and print the second largest number using Java Stream API.
    public static void program9() {
        Optional<Integer> secondLargest = Intlist.stream()
                .sorted(Comparator.reverseOrder()) // largest → smallest
                .skip(1)                           // skip the largest
                .findFirst();                      // now this is the second largest

        System.out.println("Largest no= "+ secondLargest);
    }

   // Write a program to remove all the duplicate elements from a list using Java Stream API.
    public static void program10(){
        String abc="";
        Set<String>newset=new HashSet<>();
        for(String a:srtlist){
            newset.add(a);

        }
        System.out.println("new list=="+newset);

        List<String>unique=srtlist.stream().distinct().toList();
        System.out.println("new list=="+unique);
    }
    //Given a list of strings, write a program to find and print the shortest string using Java Stream API.
    public static void program11(){
        String ShortString=srtlist.stream().min(Comparator.comparing(String::length)).get();
        System.out.println("Short String= "+ ShortString);
    }

      //Write a program to convert a list of integers to a list of their squares using Java Stream API.
    public static void program12(){
        List<Integer>Squares=Intlist.stream().toList();
        System.out.println("Squares= "+ Squares);
    }

    public static void main(String[] args) {
        //Write a program to find the sum of all elements in a list using Java Stream API
//        program1();
//        //Given a list of integers, write a program to find and print the maximum element using Java Stream API
//        program2();
//        //Write a program to filter out all the even numbers from a list using Java Stream API
//        program3();
//        //Given a list of strings, write a program to count the number of strings containing a specific character ‘a’ using Java Stream API.
//        program4();
//       //Write a program to convert a list of strings to uppercase using Java Stream API.
//       program5();
//        //Write a program to convert a list of strings to uppercase using Java Stream API.
//       program6();
//        //Write a program to sort a list of strings in alphabetical order using Java Stream API.
        program7();
//        //Given a list of strings, write a program to concatenate all the strings using Java Stream API.
        program8();
//        //Write a program to find the longest string in a list of strings using Java Stream API.
        program9();
//        //Given a list of integers, write a program to find and print the second largest number using Java Stream API.
        program10();
//        // Write a program to remove all the duplicate elements from a list using Java Stream API.
         program11();
//        //Given a list of strings, write a program to find and print the shortest string using Java Stream API.
       program12();
//        //Write a program to convert a list of integers to a list of their squares using Java Stream API.
//        program13();
//        //Given a list of strings, write a program to find and print the strings starting with a specific prefix ‘a’ using Java Stream API.
//        program14();
//        //Write a program to find the product of all elements in a list of integers using Java Stream API.
//        program15();
//        //Given a list of integers, write a program to find and print the prime numbers using Java Stream API.
//        program16();
//        //Write a program to check if a list of strings contains a specific string using Java Stream API.
//        program17();
//        //Given a list of strings, write a program to find and print the strings with length greater than a specified value 5 using Java Stream API.
//        program18();
//        //Write a program to filter out all the elements divisible by 3 and 5 from a list of integers using Java Stream API.
//        program19();
//        //Given a list of strings, write a program to find and print the strings with the maximum length using Java Stream API.
//        program20();
//        //Write a program to reverse a list of strings using Java Stream API.
//        program21();
//        //Given a list of integers, write a program to find and print the distinct odd numbers using Java Stream API.
//        program22();
//        //Write a program to remove all null values from a list of strings using Java Stream API.
//        program23();
//        //Given a list of integers, write a program to find and print the sum of all odd numbers using Java Stream API.
//        program24();
//        //Write a program to find the intersection of two lists of strings using Java Stream API.
//        program25();
//        //Given a list of strings, write a program to find and print the strings containing only vowels using Java Stream API.
//        program26();
//        //Write a program to convert a list of strings to a comma-separated string using Java Stream API.
//        program27();
//        //Given a list of integers, write a program to find and print the index of the first occurrence of a specific number using Java Stream API.
//        program28();
//        // Write a program to find the union of two lists of integers using Java Stream API.
//        program29();
//        //Given a list of strings, write a program to find and print the strings containing duplicate characters using Java Stream API.
//        program30();
//        //Write a program to check if all elements in a list of strings are of the same length using Java Stream API.
//        program31();
//        //Given a list of integers, write a program to find and print the difference between the maximum and minimum numbers using Java Stream API.
//        program32();
//        //Write a program to remove all whitespace from a list of strings using Java Stream API.
//        program33();
//        //Given a list of strings, write a program to find and print the strings containing a specific substring using Java Stream API.
//        program34();
//        //Write a program to find the mode of a list of integers using Java Stream API.
//        program35();
//        //Given a list of strings, write a program to find and print the strings with the minimum length using Java Stream API.
//        program36();


    }




}
