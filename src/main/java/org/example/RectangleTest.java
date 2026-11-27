package org.example;

class Rectangle {
	double length = 0;
	double breadth = 0;

	Rectangle() {
		length = 1;
		breadth = 1;
	}

	Rectangle(double length, double breadth) {
		setLength(length);
		setBreadth(breadth);
	}

	Rectangle(double meas) {
		length = breadth = meas;
		isValidInputs();
	}

	void setLength(double length) {
		if (length < 0)
			System.out.println("Length cannot be negative.");
		else
			this.length = length;
	}

	void setBreadth(double breadth) {
		if (breadth < 0)
			System.out.println("Breadth cannot be negative.");
		else
			this.breadth = breadth;
	}

	Object calculateArea() {
		if (this.isValidInputs() instanceof Boolean valid && valid == true)
			return length * breadth;
		else
			return "Please give valid input.";
	}

	double calculatePerimeter() {
		return 2 * (length + breadth);
	}

	boolean isSquare() {
		if (length == breadth)
			return true;
		else
			return false;
	}

	Object isValidInputs() {
		if (length < 0 || breadth < 0)
			return "false";
		else
			return true;
	}

}

class RectangleTest {

	public static void main(String[] args) {
		Rectangle rect = new Rectangle();
		System.out.println("Is the shape 1 a square? " + rect.isSquare());
		System.out.println("The area of the shape 1 is: " + rect.calculateArea());
		System.out.println("The perimeter of the shape 1 is: " + rect.calculatePerimeter());

		Rectangle rect1 = new Rectangle(3, 5);
		System.out.println("Is the shape 2 a square? " + rect1.isSquare());
		System.out.println("The area of the shape 2 is: " + rect1.calculateArea());
		System.out.println("The perimeter of the shape 2 is: " + rect1.calculatePerimeter());

		Rectangle rect2 = new Rectangle(3);
		System.out.println("Is the shape 3 a square? " + rect2.isSquare());
		System.out.println("The area of the shape 3 is: " + rect2.calculateArea());
		System.out.println("The perimeter of the shape 3 is: " + rect2.calculatePerimeter());
	}
}