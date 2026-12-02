package kitchen.app;

import kitchen.model.*;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        DaySales sales=new DaySales();

        Counter[] counters={
            new DineInCounter(
                new String[]{"Pizza","Soup","Sushi","Pasta"},sales
            ),

            new OnlineCounter(
                new String[]{"Soup","Pasta","Burger","Pizza"},sales
            )
        };

        Thread[] threads=new Thread[2];

        for (int i=0;i<2;i++) {

            threads[i]=new Thread(counters[i],counters[i].getName());

            threads[i].start();
        }

        for (int i=0;i<2;i++) {
            threads[i].join();
        }

        int rejected=counters[0].getRejected()+counters[1].getRejected();

        System.out.println("----*** Day summary ***----");

        for (int i=0;i<2;i++) {

            System.out.println(
                counters[i].getName()+": "+counters[i].getBills()+" bill(s), "+counters[i].getRejected()+" rejected, Rs. "+counters[i].getAmount()
            );
        }

        System.out.println("Total bills: "+sales.getBillCount());
        System.out.println("Rejected: "+rejected);
        System.out.println("Day total: Rs. "+sales.getTotal());
    }
}