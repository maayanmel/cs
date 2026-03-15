package flights;


public class Event
{
	private String _title;
	private int _duration;
	private Time _startTime;
	
	public static final int MIN_DURATION = 1;
	public static final int DEF_DURATION = 10;
	
	public Event(String title, int duration, int hour, int minutes)
	{
		_title = title;
		_duration = DEF_DURATION;
		if(checkDuration(duration))
			_duration = duration;
		_startTime = new Time (hour, minutes);
	}
	
	public Event(String title, int duration, Time startTime)
	{
		_title = title;
		_duration = DEF_DURATION;
		if(checkDuration(duration))
			_duration = duration;
		_startTime = new Time (startTime);
	}
	
	private boolean checkDuration(int duration)
	{
		return duration >= MIN_DURATION;
	}
	
	public String getTitle()
	{
		return _title;
	}
	
	public void setTitle(String title)
	{
		_title = title;
	}
	
	public int getDuration()
	{
		return _duration;
	}
	
	public void setDuration(int duration)
	{
		if(checkDuration(duration))
			_duration = duration;
	}
	
	public Time getStartTime()
	{
		return new Time(_startTime);
	}
	
	public void setStartTime(Time startTime)
	{
		_startTime = new Time(startTime);
	}
	
	public String toString()
	{
		return "Event " + _title + " starts at " + _startTime.toString() + " for " + _duration + " minutes";
	}
	
}
