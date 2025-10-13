package dsa;

public final class TimeConverter {
	private static final TimeConverter timeConverter = new TimeConverter();
	private TimeConverter() {
		
	}
	
	public static int hrsToMins(int hour) {
		return  60*hour;
	}
	public static int minToSec(int min) {
		return 60*min;
	}
	public static int daysToHrs(int days){
		return 24*days;
	}
	public static int dayToSec(int day) {
		return 24*60*60*day;
	}
	public static int minToHrs(int minute) {
		return (1/60)*minute;
	}
	public static int secToMin(int sec) {
		return (1/60)*sec;
	}
	public static int hrsToDays(int hrs) {
		return (1/24)*hrs;
	}
	public static int secToDays(int second) {
		return hrsToDays(minToHrs(secToMin(second)));
	}
	public static TimeConverter getInstance() {
		return timeConverter;
	}
}
