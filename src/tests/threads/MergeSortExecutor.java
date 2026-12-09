package tests.threads;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashSet;
import java.util.concurrent.*;

/*Сортировка слиянием рекурсивным путем
 * через создание ExecutorService с виртуальными потоками
 *
 */

public class MergeSortExecutor implements Callable<int[]> {
        public static boolean print = false;
        int[] unsorted;

        HashSet<String> set;

        public int[] getUnsorted() {
            return unsorted;
        }
        ExecutorService es;

        public void setUnsorted(int[] unsorted) {
            this.unsorted = unsorted;

        }


        MergeSortExecutor(int[] unsorted, HashSet<String> set, ExecutorService es){
            this.unsorted = unsorted;
            this.set=set;
            this.es=es;
        }


        public static void main(String [] args) throws ExecutionException, InterruptedException {
            ExecutorService es = Executors.newVirtualThreadPerTaskExecutor();
            int cnt = 1000000; // 100000 1минута 10 sec
            HashSet<String> set = new HashSet<String>();

            int[] arr = new int[cnt];
            //int[] arr = new int[]{3, 23, 44,10,2,5,4,23,67,43,23,12,34};

            SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss");
            System.out.println("begin init "+sdf.format(Calendar.getInstance().getTime()));

            for(int i=0;i<cnt;i++) {
                arr[i]=Math.round((int)(Math.random()*100));
            }


            System.out.println("begin sort "+sdf.format(Calendar.getInstance().getTime()));
            MergeSortExecutor ms = new MergeSortExecutor(arr, set, es);
            if(print) {
                ms.printArr(ms.getUnsorted());
            }

            Future future = es.submit(ms);

            int [] arrSorted =(int[])future.get();
            if(print) {
                ms.printArr(ms.getUnsorted());
            }
            System.out.println("end sort "+sdf.format(Calendar.getInstance().getTime()));
            System.out.println("set size = "+ms.getSet().size());
        }

        public HashSet<String> getSet() {
            return set;
        }


        public void setSet(HashSet<String> set) {
            this.set = set;
        }


        @Override
        public int[] call() throws ExecutionException, InterruptedException {
            set.add(Thread.currentThread().toString());
            if(unsorted.length==1) {
                return unsorted;
            }
            if(unsorted.length==2) {
                int i1=unsorted[0];
                int i2=unsorted[1];
                if (i1<=i2) {
                    return unsorted;
                }else {
                    unsorted =new int[] {i2,i1};
                    return unsorted;
                }

            }

            int first[] = createCopy(unsorted, 0, unsorted.length/2-1);
            int second[] = createCopy(unsorted, unsorted.length/2, unsorted.length-1);
            if(print) {
                System.out.println("first");
                printArr(first);
                System.out.println("second");
                printArr(second);
            }

            MergeSortExecutor mergeSortThreadsFirst = new MergeSortExecutor(first, set, es);
            MergeSortExecutor mergeSortThreadsSecond = new MergeSortExecutor(second, set, es);

            Future fut1 = es.submit(mergeSortThreadsFirst);
            Future fut2 = es.submit(mergeSortThreadsSecond);

            int[] arr1 = (int[])fut1.get();
            int[] arr2 = (int[])fut2.get();

            //merge
            unsorted = merge(arr1, arr2);
            return unsorted;
        }


        public int[] createCopy(int[] arr, int beg , int end) {
            int[] copy = new int[end-beg+1];
            for(int i=0;i<end-beg+1;i++) {
                copy[i]=arr[beg+i];
            }
            return copy;

        }

        public int[] merge(int[] first, int[] second) {
            if(print) {
                System.out.println("first");
                printArr(first);
                System.out.println("second");
                printArr(second);
            }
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

            if(print) {
                System.out.println("merged");
                printArr(merged);
            }
            return merged;
        }

        public void printArr(int[] arr) {
            if(print) {
                System.out.println("[");
                for (int i = 0; i < arr.length; i++) {
                    System.out.println(arr[i]);
                }
                System.out.println("]");
            }
        }
    }



