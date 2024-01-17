package app;
/**
 * Creates the Car class and gives it privates 
 * classes for year, make, model, odometer, and
 * engineLiters.
 */
public class Car {
	private int year;
	private String make;
	private String model;
	private int odometer;
	private double engineLiters;
	
	/**
	 * Creates the public Car and initializes
	 * the values for year, make, model,
	 * odometer and engoneLiters
	 */
	public Car() {
		year = 0;
		make = "";
		model = "";
		odometer = 0;
		engineLiters = 0;
	}
	
	
	/**
	 *
	 * 
	 * @param year  the year of the car
	 * @param make  the make of the car
	 * @param model the model of the car
	 * @param odometer the amount of miles on the odometer
	 * @param engineLiters  the size of the engine in liters
	 */
	public Car(int year, String make, String model, int odometer, double engineLiters) {
		super();
		this.year = year;
		this.make = make;
		this.model = model;
		this.odometer = odometer;
		this.engineLiters = engineLiters;
	}
	
	/**
	 * 
	 * @return the values for year
	 * to the main string
	 */
	public int getYear() {
		return year;
	}
	
	/**
	 * 
	 * @return the value of the Make
	 * to the main string
	 * 
	 */
	public String getMake() {
		return make;
	}
	
	/**
	 *
	 * 
	 * @return the value of the Model
	 * to the main string 
	 * 
	 */
	public String getModel() {
		return model;
	}
	
	/**
	 * 
	 * 
	 * @return the value of Odometer 
	 * to the main string 
	 * 
	 */
	public int getOdometer() {
		return odometer;
	}
	
	/**
	 * 
	 * @return the value of the EngineLiters
	 * to the main string
	 */
	public double getEngingeLiters() {
		return engineLiters;
	}
	
	
	/**
	 * Sets the year of the car
	 * 
	 * @param year  the year of the car stored as a int
	 * 
	 */
	public void setYear(int year) {
		this.year = year;
	}
	
	/**
	 * Sets the make of the car
	 * 
	 * @param make  the make of the car stored as a String
	 * 
	 */
	public void setMake(String make) {
		this.make = make;
	}
	
	/**
	 * Sets the model of the car
	 * 
	 * @param model  the model of the car stored as a String
	 * 
	 */
	public void setModel(String model) {
		this.model = model;
	}
	
	/**
	 * Sets the odometer of the car
	 * 
	 * @param odometer  the odometer of the car stored as a int
	 * 
	 */
	public void setOdometer(int odometer) {
		this.odometer = odometer;
	}
	
	/**
	 * Sets the engineLiters of the car
	 * 
	 * @param engineLiters  the engineLiter of the car stored as a double
	 *  
	 */
	public void setEngingeLiters(double engineLiters) {
		this.engineLiters = engineLiters;
	}
}