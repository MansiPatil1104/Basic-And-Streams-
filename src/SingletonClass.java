public class SingletonClass {
    private static SingletonClass singletonClass = new SingletonClass();

    protected SingletonClass() {
        int i = 0;
        i++;
        System.out.println("Private Contructor  "+ i);
    }

    public static SingletonClass getSingletonClass() {
//        if(singletonClass == null) {
//            singletonClass = new SingletonClass();
//        }
        return singletonClass;
    }
}
