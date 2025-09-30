package com.pluralsight;

public class format {
    public static void main(String[] args) {

        String fullName = formatName("Bob", "Smith");
        System.out.println(fullName);
    }

        public static String formatName(String first, String last) {
            String fullName = String.format("%s, %s",last, first);
            return fullName;
        }
    }
