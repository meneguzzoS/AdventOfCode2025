package aoc;

import aoc.challenge.day1.Day1;
import aoc.challenge.day2.Day2;
import aoc.challenge.day3.Day3;
import aoc.challenge.day4.Day4;

public class main {

    public static void main(String[] args) {
        int day = 4;

        switch (day) {
            case 1 -> new Day1().execute();
            case 2 -> new Day2().execute();
            case 3 -> new Day3().execute();
            case 4 -> new Day4().execute();
            default -> System.out.println("Giorno non implementato");
        }
    }
}