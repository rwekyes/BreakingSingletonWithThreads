package com.BreakingSingleton;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.IntStream;
import java.lang.Runnable;

public class Main implements Runnable {

    private String name;

    private Random random;

    public Main(String name) {
        this.name = name;
        random = new Random(55243);
    }

    public static void main() {

        /*
        LazySingleton lazy = LazySingleton.getInstance(3);
        LazySingleton lasy = LazySingleton.getInstance(4);
        String hash = "Hashcode";
        System.out.println(lazy.hashCode());
        System.out.println(lasy.hashCode());
        System.out.println(hash.hashCode());
        System.out.println(lazy.getID());
        System.out.println(lasy.getID());

        Main m1 = new Main();
        Main m2 = new Main();
        System.out.println(m1.hashCode());
        System.out.println(m2.hashCode());
        */

        List<Thread> list = new ArrayList<>();

        IntStream.range(0, 10).forEach(
                (i) -> {
                    list.add(new Thread(new Main("Thread "+i)));
                });

        for(Thread t : list) {
            t.start();
        }

    }

    public String getName() {
        return this.name;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(random.nextInt(1,900));
        }
        catch (InterruptedException e){
            throw new RuntimeException(e);
        }
        LazySingleton lazy = LazySingleton.getInstance(this.hashCode());
        System.out.println("Hello World " + this.getName() + "  " + lazy.hashCode());
    }
}
