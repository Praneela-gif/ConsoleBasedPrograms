package Patterns;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ReplaceEvenIndex {

	public static void main(String[] args) {
	

		

		        List<Integer> list = new ArrayList<>(
		                Arrays.asList(5, 10, 15, 20, 25)
		        );

		        for(int i = 0; i < list.size(); i++) {

		            if(i % 2 == 0) {
		                list.set(i, 0);
		            }
		        }

		        System.out.println("Updated List: " + list);
		    }
		}

