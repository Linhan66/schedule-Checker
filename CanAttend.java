import java.util.ArrayList;

public class CanAttend {

	//precondition: must be non null arraylist 
	//postcondition: return true if no meeting overlaps return false if any conflict is found
	public static boolean canAttend(ArrayList<MeetingInterval> meetings) {
		//your implementation here
		//a nest loop to compare the meeting to see if there is a overlap
		for (int i = 0; i < meetings.size(); i++) {
			MeetingInterval m1 = meetings.get(i);
			for(int j = i + 1; j < meetings.size(); j++){
				MeetingInterval m2 = meetings.get(j);
				if(m1.getStart() < m2.getEnd() && m2.getStart() < m1.getEnd()){
					return false;
				}
			}
		}
		System.out.println(meetings);
		return true; //replace me with actual logic please!
	}
	public static void main(String[] args) {
		ArrayList<MeetingInterval> meet = new ArrayList<MeetingInterval>();
		for(int i =0; i<10; i++) {
			int start = (int)(Math.random()*2399);
			int end = start + ((int)(Math.random()*(2399-start)));
			meet.add(new MeetingInterval(start, end));
		}
		System.out.println(canAttend(meet) ? "There is no conflict with attending "+meet+" meetings":"Can't attend "+meet+" meetings due to conflict");
		//please include additional testing here!

		ArrayList<MeetingInterval> meet2 = new ArrayList<MeetingInterval>();
		for(int i =0; i<10; i++) {
			int start = (int)(Math.random()*2399);
			int end = start + ((int)(Math.random()*(2399-start)));
			meet2.add(new MeetingInterval(start, end));
		}
		System.out.println(canAttend(meet2) ? "There is no conflict with attending "+meet2+" meetings":"Can't attend "+meet2+" meetings due to conflict");
	}
}
