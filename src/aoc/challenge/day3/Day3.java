package aoc.challenge.day3;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import aoc.interfaces.IDay0;
import aoc.utils.IOUtils;

public class Day3 implements IDay0 {

	static final int LENGTH_STRING_REQUESTED = 12;

	
	@Override
	public void execute() {
		List<String> inputFile = IOUtils.readFile("src/aoc/challenge/day3/input.txt/");
		
		partOne(inputFile);
		partTwo(inputFile);
		
	}
	
	private void partOne(List<String> inputFile) {
		long result = 0;
		
		for(String input: inputFile) {
			int max = 0;
			for(int i = 0; i < input.length(); i++) {
				char a = input.charAt(i);
				for(int j = i+1; j < input.length(); j++) {
					char b = input.charAt(j);
					String number = ""+a+b;
					int value = Integer.parseInt(number);
					if(value>max)
						max = value;
				}
				
			}
			result += max;
		}
		System.out.println("result: " + result);
	}

	private void partTwo(List<String> inputFile) {
		long result = 0;
		Map<Character, Integer> valuesCounter = new TreeMap<>(Collections.reverseOrder());
		
		for(String input: inputFile) {
			StringBuilder sb = new StringBuilder();

			while(sb.length() < LENGTH_STRING_REQUESTED) {
				valuesCounter.clear();
				for (char c : input.toCharArray()) {
					valuesCounter.put(c, valuesCounter.getOrDefault(c, 0) + 1);
				}
					input = isItAValidString(input, valuesCounter, sb);
			}
			result += Long.parseLong(sb.toString());
		}
		System.out.println("result: " + result);
	}
	
	private String isItAValidString (String input, Map<Character, Integer> map, StringBuilder sb) {
		for (Map.Entry<Character, Integer> entry : map.entrySet()) {
		    Character key = entry.getKey();

			int indexSubString = input.indexOf(key);
			String newInput = input.substring(indexSubString+1);
			int sbSize = sb.length();
			
			int inputSize = newInput.length() + 1;
			int spaceLeft = LENGTH_STRING_REQUESTED - sbSize;
			if(inputSize >= spaceLeft) {
				sb.append(key);
				return newInput;
			}
		}
		return null;
	}

	

}
