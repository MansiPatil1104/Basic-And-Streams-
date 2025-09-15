public class Practice {
    public static int k = 1;

    public static void main(String[] args) {
        SingletonClass singletonClass = SingletonClass.getSingletonClass();
        System.out.println(singletonClass.hashCode());

        SingletonClass singletonClass1 = SingletonClass.getSingletonClass();
        System.out.println(singletonClass1.hashCode());
        for(int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 5; j++) {
                if( i+j < 5) {
                    System.out.print("   ");
                } else if(j - i >= 3) {
                    System.out.print("   ");
                } else {
                    System.out.print(" * ");
                }
            }
            System.out.println();
        }
    }
}
