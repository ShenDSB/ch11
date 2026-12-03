public class Duration{
	
	//instance variable (attributes,fields)
	
	private int hours, minutes, seconds;
	
	//constructors
	
	public Duration(int h,int m, int s) { 
		floor = 1;
		top = topFloor;
		traval = 0;
	}
	
	public int getHours(){
		return floor;
	}
	
	public int getMinutes(){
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
