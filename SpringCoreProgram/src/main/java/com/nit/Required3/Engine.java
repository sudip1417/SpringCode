package com.nit.Required3;

import org.springframework.beans.factory.annotation.Required;

public class Engine {

	private String engineType;
	private int horsePower;
	
	public String getEngineType() {
		return engineType;
	}
	@Required
	public void setEngineType(String engineType) {
		this.engineType = engineType;
	}
	public int getHorsePower() {
		return horsePower;
	}
	@Required
	public void setHorsePower(int horsePower) {
		this.horsePower = horsePower;
	}
	@Override
	public String toString() {
		return "Engine [engineType=" + engineType + ", horsePower=" + horsePower + "]";
	}
	
	
}
