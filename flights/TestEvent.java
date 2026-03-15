package flights;

public class TestEvent
{

	public static void main(String[] args)
	{
		Event e1 = new Event("e1", -120, 12, 30);
//		if(e1.getDuration() == Event.DEF_DURATION)
//			System.out.println("pass");
//		else
//			System.out.println("fail");
		Time t1 = e1.getStartTime();
		System.out.println(t1.toString());
		t1.setHour(16);
		System.out.println(t1.toString());
		System.out.println(e1.getStartTime().toString());
	}

}
