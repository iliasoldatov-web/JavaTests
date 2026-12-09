package tests.threads;

public class ThreadTest12Steps {
	public volatile int i = 0;
	
	/**Робот с двумя ногами ходит поочередно 1 2 1 2 1 2 ... никогда не делает два шага подряд одной и той же ногой
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		ThreadTest12Steps threadTest12Steps =  new ThreadTest12Steps();
		
		Thread thread1 = new Thread() {
			public void run() {
				while(true) {
					synchronized(threadTest12Steps) {
						if(threadTest12Steps.i%2==0) {
							System.out.println("step 1");
							threadTest12Steps.i++;
							try {
								this.sleep(500);
							} catch (InterruptedException e) {
								// TODO Auto-generated catch block
								e.printStackTrace();
							}
						}
					}
				}
			}
		};
		
		Thread thread2 = new Thread() {
			public void run() {
				while(true) {
					synchronized(threadTest12Steps) {
						if(threadTest12Steps.i%2==1) {
							System.out.println("step 2");
							threadTest12Steps.i++;
							try {
								this.sleep(500);
							} catch (InterruptedException e) {
								// TODO Auto-generated catch block
								e.printStackTrace();
							}
						}
					}
				}
			}
		};
		
		thread1.start();
		thread2.start();
		
		
	}
	
	

}
