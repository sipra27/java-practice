package Abstract;

public class SUV extends Car{

	@Override
	public int getSeats() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public String getCarName() {
		// TODO Auto-generated method stub
		return null;
	}
@Override //optional method
public int getWheels() {
	// TODO Auto-generated method stub
	return super.getWheels();
}
}
