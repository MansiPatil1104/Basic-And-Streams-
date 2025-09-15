import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Mainmethod {
    //Reverse string
    public static void problem() {
        String Ori = "mansi";
        String rev;
        for (int i = Ori.length() - 1; i >= 0; i--) {
            System.out.print(Ori.charAt(i));
        }

        StringBuilder builder = new StringBuilder(Ori);
        builder.reverse().toString();
        System.out.println("reverse==" + builder);

    }

    ///////////pallendrom
    public static void problem2() {
        int no = 1213;
        int a = no;
        int reverseno = 0;


        while (no != 0) {
            int digit = no % 10;
            reverseno = reverseno * 10 + digit;
            no = no / 10;
        }

        if (a == reverseno) {
            System.out.println("pallendrome");
        } else {
            System.out.println("not pallendrome");
        }
    }

    ////////////pallendrome
    String str = "121";

    public static boolean ispallendrome(String str) {
        return str.equals(new StringBuilder(str).reverse().toString());
    }

    ///////fibonacci
    public static void problem3() {
        int n = 10;
        int a = 0;
        int b = 1;
        for (int i = 0; i < n; i++) {
            System.out.print("Fibonacci series" + a + " ");
            int sum = a + b;
            a = b;
            b = sum;
        }

    }

    ////////remove duplicate from array
    public static void problem4() {
        int arr[] = {1, 1, 1, 1, 3, 2, 4, 4, 5};
        Set set = new HashSet();
        for (int a : arr) {
            set.add(a);
        }
//        System.out.println(set);


        String dup = "aaabbcd";
        Set<Character> strset = new HashSet<>();
        for (int i = 0; i < dup.length(); i++) {
            strset.add(dup.charAt(i));
        }
//        StringBuilder builder=new StringBuilder();
//        for(char c: strset)
//         builder.append(c);
        System.out.println(strset);

    }

    /// count of each charecter
    public static void problem5() {
        String dup = "aaabbcd";
        char noum;
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < dup.length(); i++) {
            noum = (dup.charAt(i));
            map.put(noum, map.getOrDefault(noum, 0) + 1);

        }
        System.out.println(map);
    }

    //swap
    public static void problem6() {
        int a = 1;
        int b = 2;
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("a=" + a + "  " + "b=" + b);
    }

    //sort Asending or Decending
    public static void problem7() {
        Integer[] arr = {1, 3, 3, 2, 4, 5, 6};
//        TreeSet set=new TreeSet();
//        for (int i:arr){
//        set.add(i);}
//        System.out.println(set.reversed()
//        );


        ArrayList<Integer> list = new ArrayList(Arrays.asList(arr));
        List<Integer> abc = list.stream().sorted((Comparator.reverseOrder())).toList();
        System.out.print(abc);
    }

    /// reversre
    public static void problem8() {
        String a = "asdfg";
        String b = "";

////               for (int ) {
//                   b = String.valueOf(a.charAt(i));
//               }
//               System.out.println(b);

//        StringBuilder builder=new StringBuilder(a);
//        builder.reverse().toString();
//               System.out.println(builder);
//           }
    }

    //
    public static void problem9() {
        int a = 1213;
        int b = a;
        int reverse = 0;

        while (a != 0) {
            int digit = a % 10;
            reverse = reverse * 10 + digit;
            a = a / 10;

        }
        if (b == reverse) {
            System.out.println("pallendrome ");
        } else {
            System.out.println("not pallendome ");
        }


    }

    public static boolean ispallendome(String str) {

    return str.equals(new StringBuilder().reverse().toString());
    }


    public  static void problem10(){

   Integer[]  arr={1,1,1,4,4,5,6};

   Set<Integer> set=new HashSet<>();
   for (Integer a:arr){
       set.add(a);
   }
//        System.out.println(set);



   String str="aabbcdrf";
   Set<Character> sett=new HashSet<>();
   for(char i: str.toCharArray()){
       sett.add(i);
   }
     StringBuilder builder=new StringBuilder();
   for(char abc:sett)
     builder.append(abc);

     System.out.println(builder);


    }
    public  static void problem11(){
        String count="aabbccddssghh";
        char no = 0;
        Map<Character,Integer>map=new HashMap<>();

        for (char a:count.toCharArray()){
           map.put(no,map.getOrDefault(no,0)+1);
        }
        //System.out.println(map);


    }
    public  static void problem12(){
        String str="aabbcdrf";
       char target ='a';
       int count=0;

       for(int i=0;i<str.length();i++){
           if(target==str.charAt(i)){
               count++;

           }
       }
        System.out.println(count);
    }
    public  static void problem13(){

        String str="aabbcdrf";
            StringBuilder builder=new StringBuilder(str);
            builder.reverse();
        System.out.println(builder);


        for(int i=str.length()-1;i>=0;i--){
            System.out.print(str.charAt(i));
        }

        Set<Character>set=new HashSet<>();
//        for(char i :str.toCharArray()){
            for(int i =0;i<str.length(); i++){
                set.add(str.charAt(i));

            }
        System.out.println(set);
char no;
Map<Character, Integer>map=new HashMap<>();
for(int j=0;j<str.length();j++){
    no=str.charAt(j);
    map.put(no ,map.getOrDefault(no ,0)+1);
}
        System.out.println(map);

    }


    public static void main(String[] args) {
        System.out.println("Hello world!");

        // problem();
        //problem2();
//        boolean a =ispallendrome("121");
//        System.out.println("result="+a);

       //problem4();
      problem5();
        //problem6();
      problem7();


        //problem8();
       // problem9();
        boolean b=ispallendrome("1215");
        System.out.println(b);

       // problem10();
        problem11();
        problem12();
        problem13();
    }
}





