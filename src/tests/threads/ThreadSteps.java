package tests.threads;


/**Робот с N ногами , которые должны поочередно шагать в строго определенной последовательности 0 1 2 3 4 0 1 2 3 4 
 * 
 */
public class ThreadSteps {

	    //public volatile int i = 0;
	    public int i = 0;
		
		/**Робот с N ногами ходит поочередно 0 1 2 3 0 1 2 3 ... никогда не делает два шага подряд одной и той же ногой
		 * 
		 * @param args
		 */
		public static void main(String[] args) {
			ThreadSteps threadTest12Steps =  new ThreadSteps();
			
			for(int j=0;j<4;j++) {
				MyStep myStep = new MyStep(j,threadTest12Steps);
				new Thread(myStep).start();
			}
						
		}
				
	}

class MyStep extends Thread {
	int ii;
	public static int cnt=0;
	
	ThreadSteps threadTest12Steps;
	MyStep(int ii, ThreadSteps threadSteps){
		this.ii=ii;
		threadTest12Steps = threadSteps;
		cnt++;
	}
	
	@Override
	public void run() {
		while(true) {
			synchronized(threadTest12Steps) {
				if(threadTest12Steps.i%cnt==ii) {
					System.out.println("step "+ii);
					threadTest12Steps.i++;
					try {
						sleep(500);
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}
			//System.out.println("step ..."+ii);
		}
	}
};

