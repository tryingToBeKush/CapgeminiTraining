/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
import java.util.*;
class Student{
    String name; int[] m1;
    Student(String name, int[] x){
        this.name = name;
        this.m1 = x;
    }
}
public class Main
{
	public static void main(String[] args) {
		ArrayList<Student> arr = new ArrayList<>();
		
		arr.add(new Student("A", new int[]{1, 1, 3}));
		arr.add(new Student("B", new int[]{1, 2, 3}));
		arr.add(new Student("C", new int[]{2, 2, 1}));
// 		arr.add(new Student(2, 1));
// 		arr.add(new Student(2, 2));
	    
	    int n = 3;
	    	
		for(int i = n - 1; i > 0; i--){
		    for(int j = 0; j < i; j++){
		        Student a = arr.get(j);
		        Student b = arr.get(j + 1);
		        
		        int k = 0;
		        while(a.m1[k] == b.m1[k]) k++;
		        
		        if(a.m1[k] < b.m1[k]){
		            arr.set(j + 1, a);
		            arr.set(j, b);
		        }
		    }
		}
		
	    for(Student it: arr){
	        System.out.println(it.name);
	    }
	}
}