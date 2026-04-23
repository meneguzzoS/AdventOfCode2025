package aoc.challenge.day2;

import java.util.List;

import aoc.interfaces.IDay0;
import aoc.utils.IOUtils;

public class Day2 implements IDay0 {

	@Override
	public void execute() {
		List<String> inputList = IOUtils.readFileInline("src/aoc/challenge/day2/input.txt");
		partOne(inputList);
		partTwo(inputList);
	}
	
	private void partOne(List<String> inputList) {
		long result = 0;
		
		for(String range: inputList) {
			String[] values = range.split("-");
			long start = Long.parseLong(values[0]);
			long end = Long.parseLong(values[1]);
			
			for(long i = start; i <= end; i++) {
				String number = String.valueOf(i);
				
				if(number.length() % 2 != 0) {
					continue;
				}
				
				String left = number.substring(0, number.length()/2);
				String right = number.substring(number.length()/2);
				
				if(left.equals(right)) {
					result += i;
				}
				
					
			}
		}
		
		System.out.println("result1: " + result);
	}

	
	private void partTwo(List<String> inputList) {
		long result = 0;
		
		for(String range: inputList) {
			String[] values = range.split("-");
			long start = Long.parseLong(values[0]);
			long end = Long.parseLong(values[1]);
			
			for(long i = start; i <= end; i++) {
				String number = String.valueOf(i);
				String seq = "";
				boolean flag = false;
				
				for(int j = 1; j <= (number.length() / 2); j++) {
					seq = number.substring(0, j);
					
					flag = findMatch(seq, number);
					
					if(flag) {
						result += i;
						break;
					}
				}
			}
		}
		
		System.out.println("result2: " + result);		
	}
	
	private boolean findMatch (String seq, String number) {
		int seqSize = seq.length();
		int numberSize = number.length();
		int resto = numberSize%seqSize;
		int limit = numberSize/seqSize;
		if(resto!=0) {
			return false;
		}
		
		for(int i = 1; i < limit; i++) {
			String match = number.substring(seqSize*i, seqSize*(i+1));

			if(!match.equals(seq)) {
				return false;
			}
		}
		
		return true;
	}
	
}
