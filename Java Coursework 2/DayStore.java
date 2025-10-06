import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.Random;

public class DayStore{
	
	public static class weekdays{
		public String day;
		public int itemAmount;
		public ArrayList<Integer> itemOrder = new ArrayList<Integer>();

		public weekdays(String new_day, int numOfItems){
			day = new_day;
			itemAmount = numOfItems;
			itemOrder = setItemOrder(itemAmount);
		}

		public ArrayList<Integer> setItemOrder(int itemA){
			ArrayList<Integer> items = new ArrayList<Integer>();
			for (int i = 0; i < itemA; i++) {
				int z = (int)(Math.random()*(itemA+1));
				items.add(z);
			}
			return items;
		}

		public void setItemOrder(ArrayList<Integer> newList){
			itemOrder = newList;
		}
		
}
}