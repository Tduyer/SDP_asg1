package com.example.ms;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MsBuilder builder = new MsBuilder();

        System.out.println("To make your milkshaike pleas choose the type of Cup" + java.util.Arrays.toString(CupType.values()) + ": ");
        String cupInput = sc.nextLine().toUpperCase();
        builder.setCupType(CupType.valueOf(cupInput));

        System.out.println("Now choose the type of milkshaike " + java.util.Arrays.toString(MSType.values()) + ": ");
        String msInput = sc.nextLine().toUpperCase();
        builder.setMSType(MSType.valueOf(msInput));

        System.out.println("Choose the type of Decor " + java.util.Arrays.toString(DecorType.values()) + ": ");
        String decorInput = sc.nextLine().toUpperCase();
        builder.setDecorType(DecorType.valueOf(decorInput));

        System.out.println("Choose the type of Tube " + java.util.Arrays.toString(TubeType.values()) + ": ");
        String tubeInput = sc.nextLine().toUpperCase();
        builder.setTubeType(TubeType.valueOf(tubeInput));

        Ms ms = builder.getResult();

        System.out.println("Your order:");
        System.out.println(ms);
    }
}



