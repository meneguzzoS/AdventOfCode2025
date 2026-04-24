package aoc.challenge.day4;

import java.util.Arrays;
import java.util.List;

import aoc.interfaces.IDay0;
import aoc.utils.IOUtils;

public class Day4 implements IDay0 {

	@Override
	public void execute() {
		List<String> inputFile = IOUtils.readFile("src/aoc/challenge/day4/input.txt/");
		int height = inputFile.size();
		int width = inputFile.get(0).length();

		char[][] grid = new char[height][width];

		for (int i = 0; i < height; i++) {
		    String line = inputFile.get(i);
		    for (int j = 0; j < width; j++) {
		        grid[i][j] = line.charAt(j);
		    }
		}
		
//		partOne(grid, height, width);
		partTwo(grid, height, width);
		
	}
	
	private void partOne(char[][] array, int height, int width) {
		long result = 0;
		int counter;
		
		for (int i = 0; i < height; i++) {
		    for (int j = 0; j < width; j++) {
		    	counter = 0;
		    	if(array[i][j] != '@') continue;
		    	
		    	if(i > 0 && j > 0 && array[i-1][j-1] == '@') counter++;
		    	if(i > 0 && array[i-1][j] == '@') counter++;
		    	if(i > 0 && j < width-1 && array[i-1][j+1] == '@') counter++;

		    	if(i < height-1 && j > 0 && array[i+1][j-1] == '@') counter++;
		    	if(i < height-1 && array[i+1][j] == '@') counter++;
		    	if(i < height-1 && j < width-1 && array[i+1][j+1] == '@') counter++;

		    	if(j > 0 && array[i][j-1] == '@') counter++;
		    	if(j < width-1 && array[i][j+1] == '@') counter++;
		    	
		    	if(counter < 4) result++;
		    }
		}
		System.out.println(result);
	}

	private void partTwo(char[][] array, int height, int width) {
		long result = 0;
		int counter;
		boolean flag = false;
		
		do {
			flag = false;
			for (int i = 0; i < height; i++) {
			    for (int j = 0; j < width; j++) {
			    	counter = 0;
			    	if(array[i][j] != '@') continue;
			    	
			    	if(i > 0 && j > 0 && array[i-1][j-1] == '@') counter++;
			    	if(i > 0 && array[i-1][j] == '@') counter++;
			    	if(i > 0 && j < width-1 && array[i-1][j+1] == '@') counter++;

			    	if(i < height-1 && j > 0 && array[i+1][j-1] == '@') counter++;
			    	if(i < height-1 && array[i+1][j] == '@') counter++;
			    	if(i < height-1 && j < width-1 && array[i+1][j+1] == '@') counter++;

			    	if(j > 0 && array[i][j-1] == '@') counter++;
			    	if(j < width-1 && array[i][j+1] == '@') counter++;
			    	
			    	if(counter < 4) {
			    		array[i][j] = 'X';
			    		result ++;
			    		flag = true;
			    	}
			    }
			}
		} while(flag);
		
		System.out.println(result);
	}

	

}
