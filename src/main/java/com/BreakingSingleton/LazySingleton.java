package com.BreakingSingleton;

public class LazySingleton {

    private static LazySingleton instance;

    private static int id;

    private LazySingleton(){}

        public static synchronized LazySingleton getInstance(int n) {
        if (instance == null) {
            instance = new LazySingleton();
            instance.id = n;
        }
        return instance;
    }

    public static int getID(){
        return id;
    }

}
