package tests.threads;

public class JoinTest {
	
	
	public static void main(String [] args) {
		
		
		Thread th1 = new Thread() {
			@Override
			public void run() {
				try {
					Thread.sleep(5000);
					System.out.println("th1 finish");
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			
		};
		
		Thread th2 = new Thread() {
			@Override
			public void run() {
				try {
					Thread.sleep(1000);
					System.out.println("th2 finish");
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			
		};
		
		th2.start();
		th1.start();
		
		try {
			th2.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			th1.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("OK");		
	}
	

}
