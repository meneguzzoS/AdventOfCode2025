package aoc.challenge.day4;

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
		
		partOne(grid);

		
	}
	
	private void partOne(char[][] array) {
		
	}
	

}
