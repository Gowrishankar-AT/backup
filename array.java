import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class Array {

	public static void main(String[] args) {
		int n = 10;
		int b = 8;
		int add = 0;
		
		//ArrayList List
		ArrayList<Integer> myArrayList = new ArrayList<>();
		// TODO Auto-generated method stub
		for (int i = 0; i <= n; i++) {
			if (i != b) {
				myArrayList.add(i);
			}
			
		}
		for(int j=0; j<myArrayList.size(); j++) {
		add = add + myArrayList.get(j);
		}
		
		
		myArrayList.remove(6);
		myArrayList.add(6, 6);
	// Array	
		int [] a = new int [5];
		a[0] = 3;
		a[1] = 4;
		a[3] = 5;
		a[2] = 6;
		a[4] =3 ;
		
		
		int [] c = new int [5];
		a[0] = 3;
		a[1] = 4;
		a[3] = 7;
		a[2] = 8;
		a[4] =3 ;
		System.out.println(myArrayList);
		System.out.println(add);
		System.out.println(Arrays.toString(a));
		//Set
		  HashSet<int[]> setOfArrays = new HashSet<>();
		  setOfArrays.add(a);
		  setOfArrays.add(c);
		  
		   for (int[] arr : setOfArrays) {
	            System.out.println(Arrays.toString(arr));
	        }
		  
	}

}
