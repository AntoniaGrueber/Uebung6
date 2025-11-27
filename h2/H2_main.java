package h2;

public class H2_main {
public static void main(String []args) {
	int [] c= {1,2,3};
	int [] d= {1,2,3};
	System.out.println(compareArrays(c,d));
}
public static boolean compareArrays(int [] a, int [] b) {
	if (a.length!=b.length) {
		return false;
	}
	for (int i=0; i<a.length; i++) {//nicht length-1, da wir < und nicht <= haben
		if (a[i]!=b[i]) {
			return false;
		} 
	}return true;
}
}
