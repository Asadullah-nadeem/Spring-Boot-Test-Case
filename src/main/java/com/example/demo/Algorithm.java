package com.example.demo;

import java.util.Arrays;

public class Algorithm {

    private int[] numbers;


    public Algorithm(int[] numbers) {
        this.numbers = Arrays.copyOf(numbers, numbers.length);
    }

    public int getSum(){
        int total = 0;
        for (int n : numbers){
            total += n;
        }
        return total;
    }

    public int[] getSorted() {
        int[] copy = Arrays.copyOf(numbers, numbers.length);
        Arrays.sort(copy);
        return copy;
    }
    public int search(int key){
        for (int i = 0; i <= numbers.length; i++){
            if (numbers[i] == key){
                return i;
            }
        }
        return -1;
    }
}


