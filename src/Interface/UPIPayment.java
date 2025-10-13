package Interface;

public class UPIPayment implements PaymentGateway {

	@Override
	public void processPayment(double amount) {
		// TODO Auto-generated method stub
		System.out.println("Rs." + amount + " is processing through UPI Payment.");		
	}
}
