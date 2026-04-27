package multiThreading;

import java.util.concurrent.atomic.AtomicInteger;

public class ThreadBookings {
	static AtomicInteger book=new AtomicInteger(1);

	public static void main(String[] args) {

		Thread t1=new Thread(()->bookings());
		Thread t2=new Thread(()->bookings());
		Thread t3=new Thread(()->bookings());


		t1.start();
		t2.start();
		t3.start();

		
	}
	static synchronized void bookings() {
		int value=book.getAndDecrement();
		
		if(value>0) {
			System.out.println("booked Tickets"+Thread.currentThread().getName() );
		
		}else {
			System.out.println("tickets not available");
		}
	}

}
