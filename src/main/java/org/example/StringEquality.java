package org.example;

public class StringEquality {
    public static void main(String[] args) {
        String a = "tufin";
        String b = new String("tufin");

        System.out.println("a == b      : " + (a == b));
        System.out.println("a.equals(b) : " + a.equals(b));

        // == compares references (a is the pooled literal, b is a new object on the heap, so false),
        // while equals() compares the characters (true), so in a test always use equals() or assertEquals().
    }
}
