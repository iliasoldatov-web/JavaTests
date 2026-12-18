package tests.threads;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

/**Сортировка слиянием через обработку рекурсивного разделения массива на половину и далее опять на половину
 * в итоге массивы сливаются обратно в один массив
 * и вся обработка происходит через ForkJoinPool
 * вероятно самый эффективный метод из всех
 * 
 * 
 * 
 */
public class MergedSortForkJoinPool {
	
	
	public static void main(String [] args) {
        
		//int cnt = 500000000; //12 sec
		//int cnt = 50000000; //1 sec
		//int cnt = 5000000; //7 sec
		int cnt = 500000000; //12 sec
		
		int[] arr = new int[cnt];
		
		SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss");
		System.out.println("begin init "+sdf.format(Calendar.getInstance().getTime()));
		for(int i=0;i<cnt;i++) {
			arr[i]=Math.round((int)(Math.random()*100));
		}
		//MergedSortForkJoinPool.printArr(arr);
		
		
		System.out.println("begin sort "+sdf.format(Calendar.getInstance().getTime()));
		HashSet<String> s = new HashSet<String>();
		ArrSorter sorter = new ArrSorter(arr, s);
		ForkJoinPool forkJoinPool = new ForkJoinPool(30);
        arr = forkJoinPool.invoke(sorter);
        
        System.out.println("end sort "+sdf.format(Calendar.getInstance().getTime()));
        
        //System.out.println(s.toString());
        System.out.println("set size = "+s.size());
        //MergedSortForkJoinPool.printArr(arr);
        //MergedSortForkJoinPool.printArr(arr);
        //System.out.println("end "+sdf.format(Calendar.getInstance().getTime()));
        
	}
	

	
	public static void printArr(int[] arr) {
		System.out.println("[");
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
   	    System.out.println("]");
	}
	
	
		
}

class ArrSorter extends RecursiveTask<int[]> {
	Set<String> s;
	
    private int[] array;

    public ArrSorter(int[] array, Set s) {
        this.array = array;
        this.s=s;
    }

    @Override
    protected int[] compute() {
    	//System.out.println(Thread.currentThread());
    	s.add(Thread.currentThread().toString());
    	if(array.length==1) {
			return array;
		}
		if(array.length==2) {
			int i1=array[0];
			int i2=array[1];
			if (i1<=i2) {
				return array;
			}else {
				return new int[] {i2,i1};
			}
			
		}
		int first[] = createCopy(array, 0, array.length/2-1);
		int second[] = createCopy(array, array.length/2, array.length-1);
		
		ArrSorter firstHalfArrayValueSumCounter = new ArrSorter(first,s);
        ArrSorter secondHalfArrayValueSumCounter = new ArrSorter(second,s);
        firstHalfArrayValueSumCounter.fork();
        secondHalfArrayValueSumCounter.fork();
        return merge(firstHalfArrayValueSumCounter.join() , secondHalfArrayValueSumCounter.join());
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
		
		
		return merged;
	}

    
    
}

