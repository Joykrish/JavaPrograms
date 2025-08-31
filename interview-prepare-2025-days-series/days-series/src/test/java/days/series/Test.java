package days.series;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.stream.IntStream;

class Test {

	public static void main(String[] args) {
		
		
		Set<Integer> seen=new HashSet<>();
		
		int[] arr=new int[]{4, 3, 2, 7, 8, 2, 3, 1};
		
		
		List<Integer> deuplicates=Arrays.stream(arr).filter(n->!seen.add(n)).boxed().toList();
		System.out.println(deuplicates);
			   
	}
		   
		
		   
		   
	  
	
}


	

 


