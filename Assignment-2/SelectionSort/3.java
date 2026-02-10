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
		
		arr.add(new Student(2, 1));
		arr.add(new Student(1, 1));
		arr.add(new Student(2, 2));
		arr.add(new Student(1, 3));
		arr.add(new Student(1, 2));
		
		int n = 5;
		
		for(int i = 0; i < n - 1; i++){
		    int min_idx = i;
		    for(int j = i + 1; j < n; j++){
		        Student a = arr.get(min_idx);
		        Student b = arr.get(j);
		        if(a.m1 == b.m1){
		            if(a.m2 > b.m2){
		                min_idx = j;
		            }
		        }
		        if(a.m1 > b.m1) min_idx = j;
		    }
		    Student c = arr.get(i);
		    Student d = arr.get(min_idx);
		    arr.set(min_idx, c);
		    arr.set(i, d);
		}
		
		for(Student it: arr){
		    System.out.println(it.m1 + "" + it.m2);
		}
	}
}