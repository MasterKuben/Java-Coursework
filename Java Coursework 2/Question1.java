import java.util.ArrayList;
import java.util.Scanner;

public class Question1{
	public static void main(String[] args){
		ArrayList<weekdays> weekFacts = weekMaker();
		weekdays choosenDay = weekFacts.get(6);
		userConsole();
		//testPrint();

	}

	public static ArrayList<weekdays> weekMaker(){
		ArrayList<weekdays> weekList = new ArrayList<weekdays>();
		weekdays mon = new weekdays("Monday", 1000);
		weekdays tue = new weekdays("Tuesday", 5000);
		weekdays wed = new weekdays("Wednesday", 10000);
		weekdays thurs = new weekdays("Thursday", 50000);
		weekdays fri = new weekdays("Friday", 75000);
		weekdays sat = new weekdays("Saturday", 100000);
		weekdays sun = new weekdays("Sunday", 500000);
		weekList.add(mon);
		weekList.add(tue);
		weekList.add(wed);
		weekList.add(thurs);
		weekList.add(fri);
		weekList.add(sat);
		weekList.add(sun);
		return weekList;

	}
	
	public static class weekdays{
		public String day;
		public int itemAmount;
		public ArrayList<Integer> itemOrder = new ArrayList<Integer>();

		public weekdays(String new_day, int numOfItems){
			day = new_day;
			itemAmount = numOfItems;
			setItemOrder(itemAmount);
		}

		public void setItemOrder(int itemA){
			ArrayList<Integer> items = new ArrayList<Integer>();
			for (int i = 0; i < itemA; i++) {
				int z = (int) ((Math.random() * (500000 - 1000)) + 1000);
				items.add(z);
			}
			itemOrder = items;
		}



		public void revItemOrder(){
			ArrayList<Integer> revList = new ArrayList<Integer>();
			ArrayList<Integer> oList = orderItemOrder(true);
			for (int i = itemAmount-1; i >= 0; i--) {
				revList.add(oList.get(i));
			}
			itemOrder = revList;
		}

		public void orderItemOrder(){
			ArrayList<Integer> oList = new ArrayList<Integer>();
			oList = Rearrange(itemOrder);
			itemOrder = oList;
		}

		public ArrayList<Integer> orderItemOrder(boolean activate){
			ArrayList<Integer> oList = new ArrayList<Integer>();
			oList = Rearrange(itemOrder);
			return oList;
		}
		
	}
		


	public static ArrayList<Integer> Rearrange(ArrayList<Integer> unsorted){

		if(unsorted.size() <= 1){//return size = 1 when its just quicksort
			return unsorted;
		}

		ArrayList<Integer> tinyList = new ArrayList<Integer>();
		ArrayList<Integer> bigList = new ArrayList<Integer>();
		ArrayList<Integer> equaList = new ArrayList<Integer>();
		int pivot = unsorted.get(unsorted.size()/2);
		for(int i = 0; i < unsorted.size(); i++){
			int x = unsorted.get(i);
			if(pivot < x){
				bigList.add(x);
			}
			else if(pivot == x){
				equaList.add(pivot);
			}
			else{
				tinyList.add(x);
			}

		}
		//tinyList.add(pivot);
		ArrayList<Integer> frontList = Rearrange(tinyList);
		ArrayList<Integer> backList = Rearrange(bigList);
		frontList.addAll(equaList);
		frontList.addAll(backList);
		return frontList;

	}
	//rearragne for hybrid sort
	public static ArrayList<Integer> Rearrange(ArrayList<Integer> unsorted, int return_size){

		if(unsorted.size() <= return_size){
			ArrayList<Integer> newSort = selectionSort(unsorted);
			return newSort;
		}

		ArrayList<Integer> tinyList = new ArrayList<Integer>();
		ArrayList<Integer> bigList = new ArrayList<Integer>();
		ArrayList<Integer> equaList = new ArrayList<Integer>();
		int pivot = unsorted.get(unsorted.size()/2);
		for(int i = 0; i < unsorted.size(); i++){
			int x = unsorted.get(i);
			if(pivot < x){
				bigList.add(x);
			}
			else if(pivot == x){
				equaList.add(pivot);
			}
			else{
				tinyList.add(x);
			}

		}
		//tinyList.add(pivot);
		ArrayList<Integer> frontList = Rearrange(tinyList, return_size);
		ArrayList<Integer> backList = Rearrange(bigList, return_size);
		frontList.addAll(equaList);
		frontList.addAll(backList);
		return frontList;

	}


	public static ArrayList<Integer> selectionSort(ArrayList<Integer> unsorted){
		ArrayList<Integer> newArray = new ArrayList<Integer>();
		for(int i = 0; i < unsorted.size(); i++){
			int minInd = i;
			for(int j = i+1; j < unsorted.size(); j++){
				if(unsorted.get(j) < unsorted.get(minInd)){
					minInd = j;
				}
			}
			//newArray.add(unsorted.get(minInd));
			int tempInt = unsorted.get(i);
			unsorted.set(i,unsorted.get(minInd));
			unsorted.set(minInd, tempInt);
		}
		return unsorted;

	}

//eFFECIENCY

	public static void qSortTest(weekdays dayWeek, String sortOrder, String sortMeth){
		long startMil =0;
		long endMil=0;
		long totalMil = 0;
		ArrayList<Integer> effDay = dayWeek.itemOrder;
		for(int i = 0; i < 100; i++){
			if(sortMeth == "q"){
			startMil = System.currentTimeMillis();
			ArrayList<Integer> bruh = Rearrange(effDay);
			endMil = System.currentTimeMillis();
			}
			else if (sortMeth == "h") {
			startMil = System.currentTimeMillis();
			Rearrange(effDay, 100);
			endMil = System.currentTimeMillis();
			}
			totalMil += endMil - startMil;
		}
		float aveMil = (float)totalMil/100000;
		System.out.println("The average time using " + sortOrder+" for " + dayWeek.day +" is " + String.format("%.3f",aveMil) + "s.");
	}

	public static void userConsole(){

		System.out.println("Please enter which day(number) you would like to look at and its sort times:");
		System.out.println("1. Monday");
		System.out.println("2. Tuesday");
		System.out.println("3. Wednesday");
		System.out.println("4. Thursday");
		System.out.println("5. Friday");
		System.out.println("6. Saturday");
		System.out.println("7. Sunday");
		ArrayList<weekdays> weekFacts = weekMaker();
		try {
			System.out.println("Please enter your choosen sort method, q for quick or h for hybrid?");
			Scanner dayPut = new Scanner(System.in);
			int dayNum = dayPut.nextInt()-1;
			weekdays choosenDay = weekFacts.get(dayNum);
			if(dayNum < 7){
				System.out.println("For quicksort:");
				qSortTest(choosenDay, "random", "q");
				choosenDay.revItemOrder();
				qSortTest(choosenDay, "reverse", "q");
				choosenDay.orderItemOrder();
				qSortTest(choosenDay, "in order", "q");
				System.out.println("For hybrid selection-quicksort:");
				choosenDay.setItemOrder(choosenDay.itemAmount);
				qSortTest(choosenDay, "random", "h");
				choosenDay.revItemOrder();
				qSortTest(choosenDay, "reverse", "h");
				choosenDay.orderItemOrder();
				qSortTest(choosenDay, "in order", "h");
			}
			else{
				System.out.println("Please enter a valid number!");
			}
		} catch (Exception e) {
		}

	}

	public static void testPrint(){
		ArrayList<weekdays> weekFacts = weekMaker();
		for(int i = 0; i <7; i++){
				weekdays choosenDay = weekFacts.get(i);
				ArrayList<Integer> listPrint = new ArrayList<Integer>();
				System.out.println("For " + choosenDay.day +":");
				listprinter(choosenDay.itemOrder);
				listprinter(Rearrange(choosenDay.itemOrder,100));
				qSortTest(choosenDay, "random", "h");

								
								
				choosenDay.revItemOrder();
				listprinter(choosenDay.itemOrder);
				listprinter(Rearrange(choosenDay.itemOrder, 100));
				qSortTest(choosenDay, "reverse", "h");

				choosenDay.orderItemOrder();
				listprinter(choosenDay.itemOrder);
				listprinter(Rearrange(choosenDay.itemOrder, 100));
				qSortTest(choosenDay, "in order", "h");
	
		}

	}

	public static void listprinter(ArrayList<Integer> ahaha){
		ArrayList<Integer> listPrint = new ArrayList<Integer>();
		for (int i = 0; i < 10; i++) {
			listPrint.add(ahaha.get(i));
		}
		System.out.println(listPrint);

	}

}