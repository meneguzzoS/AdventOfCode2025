package aoc.challenge.day1;

import java.io.IOException;
import java.util.List;
import java.util.Random;

import aoc.interfaces.IDay0;
import aoc.utils.IOUtils;

public class Day1 implements IDay0 {

	@Override
	public void execute() {
		List<String> inputList = IOUtils.readFile("src/aoc/challenge/day1/input.txt");
		partOne(inputList);
		partTwo(inputList);
	}
	
	private void partOne(List<String> inputList) {
		int start = 50;
		int result = 0;
		for (String input: inputList) {
			char command = input.charAt(0);
	        int value = Integer.parseInt(input.substring(1));

	        if (command == 'R') {
	            start += value;
	        } else {
	            start -= value;
	        }

	        start = ((start % 100) + 100) % 100;

	        if (start == 0) {
	            result++;
	        }
		}
		
		System.out.println("result: " + result);
	}
	
	private void partTwo(List<String> inputList) {
	        int dial = 50;
	        int counter = 0;
	        for (String s : inputList) {
	            char direction = s.charAt(0);
	            int number = Integer.parseInt(s.substring(1));

	            boolean left = direction == ('L') ? true : false;

	            while (number > 0) {
	                if (left) {
	                    dial--;
	                } else {
	                    dial++;
	                }

	                if (Math.abs(dial) == 100) {
	                    dial = 0;
	                }
	                if (dial == 0) {
	                    counter++;
	                }
	                number--;
	            }
	        }

	        System.out.println("counter: " + counter);
	}
	
}
