package flights;

public class flights {

	public static void main(String[] args) {
		Flight myflight = new Flight("Tel aviv", "Paris", 17, 35, 4);
		System.out.println(myflight.toString());

		Flight myflight2 = new Flight("Tel aviv", "Paris", 17, 35, 4, 40);
		System.out.println(myflight2.toString());

		Flight myflight3 = new Flight("Tel aviv", "Paris", 22, 35, 4, 40);
		if (myflight3.checkNextDay())
			System.out.println(myflight3.toString2());
		else
			System.out.println(myflight3.newHour());
	}
}