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
	
	public int getFloorsTravelled(){
		return traval;
	}
	
	public String toString(){
		return "Floor "+floor+" of "+top;
	}

	public boolean goTo(int fl){
		if (fl <= top&&fl != floor){
			traval += Math.abs(floor-fl);
			floor = fl;
			return true;
		}
		else return false;
		
	}
	
	
}
