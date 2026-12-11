package org.example;

import java.util.Arrays;

public class PracticaArray2 {
static void main(String[] args) {

    int v1[] = {2,1,4,5,6};
    int v2[] = new int[v1.length];

    for (int i = 0; i <(v1.length); i++) {

       v2[i] = v1[v1.length-i-1];

    }

    System.out.println(Arrays.toString(v2));
}
}

