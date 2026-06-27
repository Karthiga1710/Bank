package com.wipro.bank.acc;

abstract class Account {
	int tenure;
	float principal;
	float rateOfInterest;
	
	public void setInterest(int age, String gender) {
		if (age<60 && gender.equals("male")) {
			rateOfInterest = 9.8f;
	    }
		else if (age>= 60 && gender.equals("male")) {
			rateOfInterest = 9.8f;
		}
		else if (age<58 && gender.equals("female")){
			rateOfInterest =10.2f;
		}
		else if (age>=58 && gender.equals("female")) {
			rateOfInterest=10.8f;
		}
		else {
				System.out.println("Invalid data");
			}
		
			
}
      public float calculateMaturityAmount(float totalPrincipalDeposited, float maturityInterest) {
    	  return totalPrincipalDeposited+maturityInterest;
      }
      public abstract float calculateInterest();
      public abstract float calculateAmountDeposit();
}





















