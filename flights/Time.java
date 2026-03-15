package flights;

public class Time
{
	private int _hour;
	private int _minutes;

	public static final int DEF_HOUR = 8;
	public static final int DEF_MINUTES = 10;

	public Time(int hour, int minutes)
	{
		_hour = DEF_HOUR;
		if(validHour(hour))
			_hour = hour;
		_minutes = DEF_MINUTES;
		if(validMinutes(minutes))
			_minutes = minutes;
	}
	
	public Time(Time t)
	{
		_hour = t._hour;
		_minutes = t._minutes;
	}

	private boolean validHour(int hour)
	{
		return hour >= 0 && hour <= 23;
	}

	private boolean validMinutes(int minutes)
	{
		return minutes >= 0 && minutes <= 59;
	}

	public int getHour()
	{
		return _hour;
	}

	public void setHour(int hour)
	{
		if(validHour(hour))
			_hour = hour;
	}

	public int getMinute()
	{
		return _minutes;
	}

	public void setMinute(int minutes)
	{
		if(validMinutes(minutes))
			_minutes = minutes;
	}
	
	public boolean equals(Time t)
	{
		return this._hour == t._hour && this._minutes == t._minutes;
	}

	public boolean before(Time t)
	{
		return _hour * 60 + _minutes < t._hour * 60 + t._minutes;
	}

	public boolean after(Time t)
	{
		return t.before(this);
	}

	public int minFromMid()
	{
		return _hour * 60 + _minutes;
	}

	public int diff(Time t)
	{
		return Math.abs(this.minFromMid() - t.minFromMid());
	}
	
	public Time getNext()
	{
		int mfm = this.minFromMid() + 1;
		int hours = mfm / 60 % 24;
		int minutes = mfm % 60;
		return new Time (hours, minutes);
	}
	
	public Time getNext(int minutes)
	{
		int mfm = this.minFromMid() + minutes;
		int t_hours = mfm / 60 % 24;
		int t_minutes = mfm % 60;
		return new Time (t_hours, t_minutes);
	}
	
	public Time getNext(int hours, int minutes)
	{
		int mfm = this.minFromMid() + hours * 60 + minutes;
		int t_hours = mfm / 60 % 24;
		int t_minutes = mfm % 60;
		return new Time (t_hours, t_minutes);
	}

	public String toString()
	{
		return (_hour < 10 ? "0" : "") + _hour + ":" + (_minutes < 10 ? "0" : "") + _minutes;
	}
}
