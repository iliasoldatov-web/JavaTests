package tests;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;

/**Обычная сортировка слиянием сделанная рекурсивно
 * работает медленнее в несколько раз чем через ForkJoinPool
 * и обрабатывается одним потоком
 */
public class MergeSort {
	
	public static void main(String [] args) {
		int cnt = 50000000; //5 sec
		
		int[] arr = new int[cnt];
		
		for(int i=0;i<cnt;i++) {
			arr[i]=Math.round((int)(Math.random()*100));
		}
		
		MergeSort ms = new MergeSort();
		SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss");
		System.out.println("begin "+sdf.format(Calendar.getInstance().getTime()));
		//ms.printArr(arr);
		int[] sorted = ms.getSorted(arr);
		System.out.println("end "+sdf.format(Calendar.getInstance().getTime()));
		//ms.printArr(sorted);
	}

	public int[] getSorted(int[] unsorted) {
		if(unsorted.length==1) {
			return unsorted;
		}
		if(unsorted.length==2) {
			int i1=unsorted[0];
			int i2=unsorted[1];
			if (i1<=i2) {
				return unsorted;
			}else {
				return new int[] {i2,i1};
			}
			
		}
		
		int first[] = createCopy(unsorted, 0, unsorted.length/2-1);
		int second[] = createCopy(unsorted, unsorted.length/2, unsorted.length-1);
		//System.out.println("first");
		//printArr(first);
		//System.out.println("second");
		printArr(second);
		
		
		first = getSorted(first);
		second = getSorted(second);
		
		//merge
		int[] merged = merge(first, second);
		return merged;
	}
	
	
	public int[] createCopy(int[] arr, int beg , int end) {
		int[] copy = new int[end-beg+1];  
		for(int i=0;i<end-beg+1;i++) {
			copy[i]=arr[beg+i];
		}
		return copy;
		
	}
	
	public int[] merge(int[] first, int[] second) {
		//System.out.println("first");
		//printArr(first);
		//System.out.println("second");
		printArr(second);
		
		int f = 0;
		int f_cnt = first.length;
		int s = 0;
		int s_cnt=second.length;
		int cnt= first.length + second.length;
		int k = 0;
		int[] merged = new int[cnt];
		for(k=0;k<cnt;k++) {
			
			if(f<f_cnt && s<s_cnt && first[f] < second[s]) {
				merged[k] = first[f];
				f++;
			}else if(f<f_cnt && s<s_cnt && first[f] > second[s]) {
				merged[k] = second[s];
				s++;
			}else if(f<f_cnt && s<s_cnt && first[f] == second[s]) {
				merged[k] = second[s];
				merged[k+1] = second[s];
				f++;
				s++;
			    k++;
			}else if(f>=f_cnt && s<s_cnt) {
				merged[k]=second[s];
				s++;
			}else if(s>=s_cnt && f<f_cnt) {
				merged[k]=first[f];
				f++;
			}else if(s>=s_cnt && f>=f_cnt) {
				merged[k]=first[f];
				f++;
			}
				
					
		}
		
		//System.out.println("merged");
		printArr(merged);
		
		return merged;
	}

	public void printArr(int[] arr) {
		//System.out.println("[");
		for(int i=0;i<arr.length;i++) {
			//System.out.println(arr[i]);
		}
		//System.out.println("]");
	}
}


