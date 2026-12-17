package com.app.bean;

public class Heart {
	
	private String nameOfAnimal;
	private String noOfHeart;
	public Heart() {
		super();
	}
	public String getNameOfAnimal() {
		return nameOfAnimal;
	}
	public void setNameOfAnimal(String nameOfAnimal) {
		this.nameOfAnimal = nameOfAnimal;
	}
	public String getNoOfHeart() {
		return noOfHeart;
	}
	public void setNoOfHeart(String noOfHeart) {
		this.noOfHeart = noOfHeart;
	}
	
	public void pumping() {
		System.out.println("Heart is live");
	}

}
