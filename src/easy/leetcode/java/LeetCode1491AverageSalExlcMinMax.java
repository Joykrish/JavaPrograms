package easy.leetcode.java;

public class LeetCode1491AverageSalExlcMinMax {
	
	public static void main(String[] args) {
		int [] sal= {4000,3000,1000,2000};
		
		System.out.println(averageSal(sal));
	}
	
	public static double  averageSal(int [] salary) {
		
		int min=salary[0];
		int max=salary[0];
		int sumSalary=0;
		for(int i=0;i<salary.length;i++) {
			if(salary[i]<min) {
				min=salary[i];
			}
			else if(salary[i]>max) {
				max=salary[i];
			}
			sumSalary+=salary[i];
		}
		
		sumSalary=sumSalary-min-max;
		double averageSalary=(double) sumSalary/(salary.length-2);
		
		return averageSalary;
		
		
	}

}
