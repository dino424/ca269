import java.util.Scanner;

public class AlarmClock {
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);

		int a_hr = input.nextInt();
		int a_min = input.nextInt();

		int a_time = a_hr * 60 + a_min;


		int curr_hr = 0;
		int curr_min = 0;
		int curr_time = curr_hr * 60 + curr_min;

		int false_alarm = -1;

		do{
			false_alarm = false_alarm + 1;
			curr_hr = input.nextInt();
			curr_min = input.nextInt();
			curr_time = curr_hr * 60 + curr_min;
		}while (curr_time < a_time);

		System.out.println("false alarms: " + false_alarm);

	}
}
