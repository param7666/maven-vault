package sbeans;

import java.time.LocalTime;

public class WishMessageGenerator {
	private LocalTime lt;
	
	public WishMessageGenerator() {
		
	}
	public void setLt(LocalTime lt) {
		this.lt=lt;
	}
	public String generateMessage(String name) {
		int hour=lt.getHour();
		if(hour<12) return "Good Morning: "+name;
		else if(hour<16) return "Good Afternoon: "+name;
		else if(hour<20) return "Good Evining: "+name;
		else return "Good Night: "+name;
	}
}
