import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamApiDemo {

    public  static String[] str={"aasd","erty","afyu","deee","eee"};
     public static Integer [] arr={3,1,3,1000000,2000000,3000000,400040};
    public static String strin = "isa=e,isc=d";
    public  static String str3= "aaabbcds";

    public static void problem1(){

        ArrayList<String> list =new ArrayList(Arrays.asList(str));
        ArrayList<Integer> listInt =new ArrayList(Arrays.asList(arr));


        List<String> abc=list.stream().filter(i-> i.startsWith("a")|| i.startsWith("e")).collect(Collectors.toList());
//        List<String> abc2 =list.stream().filter(i->i.contains("ee")).collect(Collectors.toList());
        System.out.println(abc);

//        List<String>no=list.stream().filter(i->i.startsWith("e")).collect(Collectors.toList());
//        System.out.println("Strats with e-"+ no);


//        List<String>no1=list.stream().filter(i->i.equals("ee")).collect(Collectors.toList());
//        System.out.println("Strats with ee-"+ no1);


//        ///find maximum no
//        Integer no = listInt.stream().min(Integer::compare).orElseThrow();
//        System.out.println(no);
           Integer no =listInt.stream().min(Integer::compare).orElseThrow();
//          Integer no3=listInt.stream().max(Integer::compare).orElseThrow();
//        System.out.println("Maximum no="+no3);

//        ////count even no
//        long evenno=listInt.stream().filter(i->i % 2 == 0).mapToInt(Integer::intValue).sum();
//        System.out.println(evenno);

            long evanno=listInt.stream().filter(i->i%2==0).mapToInt(Integer::intValue).sum();

//        int no4= listInt.stream().filter(i->i % 2 == 0).mapToInt(Integer::intValue).sum();
//        System.out.println("even no count ="+no4);
//
//        long noqwe= listInt.stream().filter(integer -> integer % 2 == 0).count();
//        System.out.println("DIVISIBAL BY 5="+noqwe);

//        long no5=listInt.stream().filter(i->i % 5 == 0).count();
//        System.out.println("divisible by 5="+no5);
//
        List<String>bnm=list.stream().map(String:: toUpperCase).collect(Collectors.toUnmodifiableList());
        System.out.println("uppercase ="+ bnm);

//        List<String>list1=list.stream().map(String::toUpperCase).collect(Collectors.toList());
//        System.out.println(list1);
              List<String>list1=list.stream().map(String::toUpperCase).collect(Collectors.toList());
//        List<String> no6=list.stream().map(String:: toUpperCase).collect(Collectors.toList());
//        System.out.println("upper case ="+ no6);

//        Integer aaa= listInt.stream().min(Integer::compare).orElseThrow();
//
          Integer abcdfg=listInt.stream().min(Integer::compare).orElseThrow();
          Set<Integer>set=new HashSet<>();
//        List<Integer>dup=listInt.stream().filter(n->!set.add(n)).toList();

//           List<Integer>dup=listInt.stream().filter(n-> !set.add(n)).toList();
//           System.out.println("dup no ="+dup);

//
//        List<Integer>firstthree=listInt.stream().limit(3).toList();//for skip user Skip ()method
//        System.out.println(firstthree);
//
        List<Integer>three=listInt.stream().skip(3).toList();
        System.out.println(three);


//        boolean divby5=listInt.stream().anyMatch(n->n % 5==0);

//        System.out.println(divby5);
//
//
//        List<Integer>sort=listInt.stream().sorted(Comparator.reverseOrder()).toList();
        List<Integer>sort=listInt.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println("sort ="+sort);
//
//        List<Integer>unique =listInt.stream().distinct().toList();
        List<Integer>uni=listInt.stream().distinct().toList();
        System.out.println(uni);
//
//        int i1 = listInt.stream().mapToInt(i -> i).max().orElseThrow();

        Integer adg=listInt.stream().min(Integer::compare).orElseThrow();
        System.out.println("minum no-"+adg);

        Integer gh=listInt.stream().mapToInt(i->i).max().orElseThrow();
        System.out.println("maximum no-"+gh);
//        System.out.println(i1);
//
//        double average=listInt.stream().mapToInt(i->i).average().orElse(0.0);
//        System.out.println(average);
//
        Map<Integer,List<String>>groupd=list.stream().collect(Collectors.groupingBy(String :: length));
        Map<String, Long> group = list.stream().collect(Collectors.groupingBy(x -> x, Collectors.counting()));

        Map<String,Long>group1=list.stream().collect(Collectors.groupingBy(x->x ,Collectors.counting()));

        System.out.println("gropuhj="+groupd);
//
//        String joined =list.stream().collect(Collectors.joining(","));
//        System.out.println(joined);

          Map<String, String> strmap=Arrays.stream(strin.split(",")).map(s->s.split("="))
                  .collect(Collectors.toMap(a->a[0],a->a[1]));
        List<String>list10 = Arrays.stream(strin.split(",")).map(k->k.trim())
                .collect(Collectors.toList());
        strmap.forEach((k, v) -> System.out.println("Key: " + k + ", Value: " + v));
        System.out.println(",,,,,,"+list10);

    }


    public static void main(String args[]){
        problem1();
        int [] arr={1,2,3,4};
        Arrays.stream(arr).skip(arr.length-2).limit(1).forEach(System.out::println);


        String str = "isa=e,isc=d";


    }
}
