package dsa;

public class Area {
	public static int circleArea(int radius) {
		return  (22/7)*(radius*radius);
	}
	public static int rectangleArea(int length, int width) {
		return length*width;
	}
	public static float triangleArea(int height, int base) {
		return (float) ((0.5)*height*base);
	}
}
