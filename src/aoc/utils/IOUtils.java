package aoc.utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class IOUtils {

	public static List<String> readFile(String path) {
		List<String> r = new ArrayList<String>();
		
		try(BufferedReader reader = new BufferedReader(new FileReader(path))) {
			String line = reader.readLine();
			while(line != null) {
				r.add(line);
				line = reader.readLine();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return r;
	}

	public static List<String> readFileInline (String path) {
		List<String> r = new ArrayList<String>();
		
		try(BufferedReader reader = new BufferedReader(new FileReader(path))) {
			String line = reader.readLine();
			String[] lines = line.split(",");
			for(String value: lines) {
				r.add(value);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return r;
	}
}
