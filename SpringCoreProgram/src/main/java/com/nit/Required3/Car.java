package com.nit.Required3;

import org.springframework.beans.factory.annotation.Required;

public class Car {

	private String carName;
	private String carColor;
	private Engine engine;
	public String getCarName() {
		return carName;
	}
	@Required
	public void setCarName(String carName) {
		this.carName = carName;
	}
	public String getCarColor() {
		return carColor;
	}
	@Required
	public void setCarColor(String carColor) {
		this.carColor = carColor;
	}
	public Engine getEngine() {
		return engine;
	}
	@Required
	public void setEngine(Engine engine) {
		this.engine = engine;
	}
	@Override
	public String toString() {
		return "Car [carName=" + carName + ", carColor=" + carColor + ", engine=" + engine + "]";
	}
	
}
