package flights;

public class flightsUser {

	public static void main(String[] args) {

		System.out.println("flight");
		Flight myflight = new Flight("Tel aviv", "London", 10, 35, 4,50);
		System.out.println(myflight.toString());

//		Flight myflight2 = new Flight(myflight);
//		myflight2.setOrigin("Paris");
//		myflight2.setduration(260);
//		myflight2.setdestination("Hungary");
//		myflight2.setdefTime(new Time (14,30));
//		System.out.println(myflight2.toString());
//		System.out.println(myflight.toString());
		

		String origin = myflight.getOrigin();	
		int duration = myflight.getduration();	
		String destination = myflight.getdestination();	
		Time defTime = myflight.getdefTime();
		
		origin = "Paris";
		duration = 800;
		destination = "Hungary";
		defTime = new Time(12, 40);
		
//		myflight.setOrigin("Paris");
//		myflight.setduration(260);
//		myflight.setdestination("Hungary");
//		myflight.setdefTime(new Time (14,30));
		
		System.out.println(myflight);
	
	}

}
