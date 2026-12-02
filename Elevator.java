public class Elevator{
	
	//instance variable (attributes,fields)
	
	private int floor, top, traval;
	
	//constructors
	
	public Elevator(int topFloor) { 
		floor = 1;
		top = topFloor;
		traval = 0;
	}
	
	public int getCurrentFloor(){
		return floor;
	}
	
	public int getHunger(){
		if (hunger <= 0) return 0;
		if (hunger >= 10) return 10;
		return hunger;
	}
	
	public int getHappiness(){
		if (happiness <= 0) return 0;
		if (happiness >= 10) return 10;
		return happiness;
	}
	
	public String toString(){
		return name+" (hunger " +hunger+", happiness "+happiness+")";
	}
	
	public void feed(){
		hunger -= 3;
		if (hunger <= 0) hunger = 0;
		if (hunger >= 10) hunger = 10;
	}
	
	public void play(){
		hunger += 1;
		if (hunger <= 0) hunger = 0;
		if (hunger >= 10) hunger = 10;
		happiness += 2;
		if (happiness <= 0) happiness = 0;
		if (happiness >= 10) happiness = 10;
	}
	
	
	public boolean isHappy(){
		if (happiness>7 && hunger<=4) return true;
		else return false;
	}
}
