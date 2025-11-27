package h3;

import java.util.Arrays;

public interface H3_main {
public static void main(String [] args) {
	 int [] c= {1,2,1};
	 int [] d= {2,3,1};
	System.out.println(compareArraysVal(c,d));
}
public static boolean compareArraysVal(int[] a, int[] b) {
	if (a.length!=b.length) {
		return false;
	}
	Arrays.sort(a);
	Arrays.sort(b);
	for (int i=0; i<a.length; i++) {
		if (a[i]!=b[i]) {
			return false;
		}
	}
	return true;
}
}
