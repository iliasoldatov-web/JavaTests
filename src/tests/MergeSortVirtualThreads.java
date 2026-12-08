package tests;

import java.lang.Thread.Builder.OfVirtual;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashSet;

/*Сортировка слиянием рекурсивным путем
 * через создание потоков, каждый из которых обрабатывает свой кусок массива
 * при большом количестве элементов в массиве получаем OutOfMemory
 * поскольку потоков становится слишком много
 * 
 */

public class MergeSortVirtualThreads implements Runnable{
			int[] unsorted;
			
			HashSet<String> set;
			
			public int[] getUnsorted() {
				return unsorted;
			}


			public void setUnsorted(int[] unsorted) {
				this.unsorted = unsorted;
				
			}


			MergeSortVirtualThreads(int[] unsorted, HashSet<String> set){
				this.unsorted = unsorted;
				this.set=set;
			}
			
			
			public static void main(String [] args) {
				int cnt = 100000; // 100000 1минута 10 sec
				HashSet<String> set = new HashSet<String>();
				
				int[] arr = new int[cnt];
				
				for(int i=0;i<cnt;i++) {
					arr[i]=Math.round((int)(Math.random()*100));
				}
				
				SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss");
				System.out.println("begin "+sdf.format(Calendar.getInstance().getTime()));
				MergeSortThreads ms = new MergeSortThreads(arr, set);
				//ms.printArr(ms.getUnsorted());
				Thread th = new Thread(ms);
				th.start();
				try {
					th.join();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}		
						
				
				//ms.printArr(ms.getUnsorted());
				System.out.println("end "+sdf.format(Calendar.getInstance().getTime()));
				System.out.println("set size = "+ms.getSet().size());
			}

			public HashSet<String> getSet() {
				return set;
			}


			public void setSet(HashSet<String> set) {
				this.set = set;
			}


			@Override
			public void run() {
				set.add(Thread.currentThread().toString());
				if(unsorted.length==1) {
					return;
				}
				if(unsorted.length==2) {
					int i1=unsorted[0];
					int i2=unsorted[1];
					if (i1<=i2) {
						return;
					}else {
						unsorted =new int[] {i2,i1}; 
						return;
					}
					
				}
				
				int first[] = createCopy(unsorted, 0, unsorted.length/2-1);
				int second[] = createCopy(unsorted, unsorted.length/2, unsorted.length-1);
				//System.out.println("first");
				//printArr(first);
				//System.out.println("second");
				//printArr(second);
				
				MergeSortThreads mergeSortThreadsFirst = new MergeSortThreads(first, set);
				MergeSortThreads mergeSortThreadsSecond = new MergeSortThreads(second, set);
				
				//Thread th1 = new Thread();
				//Thread th2 = new Thread();
				Thread thread1 = Thread.ofVirtual().start(mergeSortThreadsFirst);
				Thread thread2 = Thread.ofVirtual().start(mergeSortThreadsSecond);
				//OfVirtual ov1 = Thread.ofVirtual();
				//OfVirtual ov2 = Thread.ofVirtual();
				//
				//
				
				//ov1.start(mergeSortThreadsFirst);
				//ov2.start(mergeSortThreadsSecond);
				
				try {
					Thread.currentThread().join();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				try {
					Thread.currentThread().join();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				//first = getSorted(first);
				//second = getSorted(second);
				
				//merge
				unsorted = merge(mergeSortThreadsFirst.getUnsorted(), mergeSortThreadsSecond.getUnsorted());
				return;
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
				//printArr(second);
				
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
				//printArr(merged);
				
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


