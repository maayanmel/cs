package flights;

public class Flight {

	// Attributes (תכונות)
	private String _origin;    //City of origin
	private String _destination;   
	private Time _defTime;   //Departure Time
	private int _duration;  //Flight duration in minutes

	//Permanent
	public static final int MIN_DURATION = 60;
	public static final int MAX_DURATION = 720;
	public static final int DEF_DURATION = 120;
	
	public String getOrigin()
	{
		return _origin;
	}
	
	public String getdestination()
	{
		return _destination;
	}
	
	public int getduration()
	{
		return _duration;
	}
	
	public Time getdefTime()
	{
		return _defTime;
	}
	
	public void setOrigin(String origin)
	{
		_origin=origin;
	}
	
	public void setdestination(String destination)
	{
		_destination=destination;
	}

	private int checkForValidDuration(int minutesDuration) {
		if (validDuration(minutesDuration))
			return minutesDuration;
		return _duration=DEF_DURATION;
	}
	
	public void setduration(int duration)
	{
		_duration=checkForValidDuration(duration);
	}

	public void setdefTime(Time defTime)
	{
		_defTime= new Time(defTime);
	}
	
	private boolean validDuration(int duration) {
		return (duration >= MIN_DURATION && duration<=MAX_DURATION);
	}

	private int HoursToMinutes(int duration) {
		int minutesDuration=duration*60;
		return minutesDuration;
	}

	public Flight (String origin, String destination, int hour, int minutes, int duration) {
		int minutesDuration=HoursToMinutes(duration);
		_duration=checkForValidDuration(minutesDuration);
		_origin=origin;
		_destination=destination;
		_defTime = new Time(hour, minutes);
	}

	public Flight (String origin, String destination, int hour, int minutes, int durationH, int durationM) {
		int minutesDuration=HoursToMinutes(durationH);
		minutesDuration += durationM;
		if (validDuration(minutesDuration))
			_duration=minutesDuration;
		else
			_duration=DEF_DURATION;

		_origin=origin;

		_destination=destination;

		_defTime = new Time(hour, minutes);
	}

	public Flight (Flight other) {
		_duration=other._duration;
		_origin=other._origin;
		_destination=other._destination;
		_defTime = new Time(other._defTime);
	}

	
	public String toString() {
		return ("Flight from " +_origin + " to "+_destination + " depart at "+_defTime + ",duration is " + _duration+ " minutes" );	
	}

	public String newHour() {
		Time endTime = _defTime.getNext(_duration);
		return "Flight from " +_origin + " to "+_destination + " depart at "+_defTime + ", arrive at " + endTime.toString() ;
	}

	public boolean checkNextDay ()
	{
		int mfm = _defTime.minFromMid() + _duration;
		return mfm / 60 > 23;
	}
	public String toString2() {
		Time endTime = _defTime.getNext(_duration);
		return ("Flight from " +_origin + " to "+_destination + " depart at "+_defTime + ", arrive at " + endTime.toString() + " (+1)" );	
	}
}
