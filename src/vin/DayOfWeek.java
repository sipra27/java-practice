package vin;

public enum DayOfWeek {
	SUNDAY("sunday", 0){
		@Override
		public int getDayCount() {
			// TODO Auto-generated method stub
			return super.getDayCount();
		}
	},
	MONDAY("monday", 1),
	TUESDAY("tuesday",2),
	WEDNESDAY("wednesday", 3);
	
	private String value;
	
	private int dayCount;
	
	DayOfWeek(String value, int dayCount) {
		this.dayCount= dayCount;
		this.value = value;
	}
	
	public int getDayCount() {
		return dayCount;
	}
	
	public String getValue() {
		return value;
	}

}
