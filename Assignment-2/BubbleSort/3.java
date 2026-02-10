/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
import java.util.*;
class Student{
    int m1, m2;
    Student(int x, int y){
        this.m1 = x;
        this.m2 = y;
    }
}
public class Main
{
	public static void main(String[] args) {
		ArrayList<Student> arr = new ArrayList<>();
		
		arr.add(new Student(1, 1));
		arr.add(new Student(1, 2));
		arr.add(new Student(1, 3));
		arr.add(new Student(2, 1));
		arr.add(new Student(2, 2));
	    
	    int n = 5;
	    	
		for(int i = n - 1; i > 0; i--){
		    for(int j = 0; j < i; j++){
		        Student a = arr.get(j);
		        Student b = arr.get(j + 1);
		        
		        if(a.m1 == b.m1){
		            if(a.m2 < b.m2){
		                arr.set(j + 1, a);
		                arr.set(j, b);
		            }
		        }
		        else if(a.m1 > b.m1){
		            arr.set(j + 1, a);
		            arr.set(j, b);
		        }
		    }
		}
		
	    for(Student it: arr){
	        System.out.println(it.m1 + " " + it.m2);
	    }
	}
}