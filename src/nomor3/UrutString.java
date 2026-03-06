/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nomor3;

/**
 *
 * @author HAAFIZ
 */

import java.util.Scanner;

public class UrutString {
    
    public static void main(String[] args) {
        String[] intList;
        int size;
        Scanner scan = new Scanner(System.in);

        System.out.print("\nHow many String do you want to sort? ");
        size = scan.nextInt();
        scan.nextLine();
        intList = new String[size];

        System.out.println("\nMasukkan String...");
        for (int i = 0; i < size; i++)
            intList[i] = scan.nextLine();

        // Note: As per original code, this may require 
        // Integer[] instead of int[] to work with Comparable[]
        Sorting.insertionSort(intList);

        System.out.println("\nString yang sudah diurutkan...");
        for (int i = 0; i < size; i++)
            System.out.print(intList[i] + " ");
        
        System.out.println();
    }
}
