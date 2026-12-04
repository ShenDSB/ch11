public class Duration{
	
	//instance variable (attributes,fields)
	
	private int hours, minutes, seconds, toas;
	
	//constructors
	
	public Duration(int h,int m, int s) { 
		toas = h*60*60+m*60+s;
		hours = toas/3600;
		minutes = toas%3600/60;
		seconds = toas%3600%60;
	}
	
	public Duration(int a) { 
		toas = a;
		hours = toas/3600;
		minutes = toas%3600/60;
		seconds = toas%3600%60;
	}
	
	public int getHours(){
		return hours;
	}
	
	public int getMinutes(){
		return minutes;
	}
	
	public int getSeconds(){
		return seconds;
	}
	
	public int getTotalSeconds(){
		return toas;
	}
	
	public String toString(){
		return String.format("%01d:%02d:%02d",this.hours, this.minutes, this.seconds);
	}
	
	public Duration add(Duration a){
		Duration c = new Duration(0);
		c.toas = this.toas + a.toas;
		c.hours = c.toas/3600;
		c.minutes = c.toas%3600/60;
		c.seconds = c.toas%3600%60;
		return c;
	}
	
	public void increment(int secs){
		this.toas = this.toas + secs;
		this.hours = this.toas/3600;
		this.minutes = this.toas%3600/60;
		this.seconds = this.toas%3600%60;
	}
	
	public boolean equals(Duration a){
		if (this.toas == a.toas) return true;
		return false;
	}
	
	
	
}
