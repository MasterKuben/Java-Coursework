import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;


public class Q1b_23055687 extends Q1a_23055687{

	public static void main(String args[]){
		boolean rightInput =  false;
		boolean validInput = false;
		boolean winOrCont = false;
		Q1a_23055687.oddIntCheck numChecker = new Q1a_23055687.oddIntCheck();
		numChecker.checkOdd(args);
		int value = numChecker.sqrValue;
		WinCon gamEnder = new WinCon(value);
		int magicNumber = gamEnder.magicNumber(value);
		char[] userInput;
		int [][] magicSquare = Q1a_23055687.magicnum(value);
		Shuffler dealer = new Shuffler();
		magicSquare = dealer.placeShuffle(value, magicSquare);
		userSwapper userPlayer = new userSwapper();
		Q1a_23055687.showsquare(magicSquare);
		while(winOrCont == false){
			userInput = userPlayer.promptUser();
			rightInput = userPlayer.forbiddenMoves(userInput, magicSquare);
			validInput = userPlayer.validInput(userInput, magicSquare);
			if(validInput && rightInput){
				Mover moveSqr = new Mover();
				int x = Integer.parseInt(String.valueOf(userInput[0]))-1;
				int y = Integer.parseInt(String.valueOf(userInput[1]))-1;
				int d = userPlayer.direcToInt(userInput[2]);
				magicSquare = moveSqr.dirCases(d, x, y, magicSquare);
				Q1a_23055687.showsquare(magicSquare);

			}
			winOrCont = gamEnder.checkSquare(magicSquare, value, magicNumber);
			if(winOrCont == true){
				System.out.println("Square is correct. Well done!");
				break;
			}

		}

	
	}


	public static class WinCon extends checkMagic{

		int winNumber;
		public WinCon(int n){
			setWinNumber(n);

		}

		private void setWinNumber(int n){
			winNumber = magicNumber(n);
		}

		public int magicNumber(int n){//This calulates the win condition value for the magic square
			int num = (n*(n*n+1))/2;
			return num;
		}

		public boolean checkSquare(int[][] square, int n, int winNumber){
			boolean rowBool = checkRows(square, winNumber);
			boolean colBool = checkCols(square, n, winNumber);
			boolean dieBool = checkDies(square, n, winNumber);
			if(rowBool == true && colBool == true && dieBool == true){
				return true;
			}
			else{
				return false;
			}

		}

	}

	public static class Shuffler{

		int ranX;
		int ranY;
		int ranDir;
		Mover shuffsqr = new Mover();

		public Shuffler(){

		}

		public int[][]placeShuffle(int n, int[][] square){
			for(int i = 0; i < (n*n); i++){
				ranX = (int)(Math.random()*n)%n;
				ranY = (int)(Math.random()*n)%n;
				ranDir =(int)(Math.random()*7)%4;//this randomness is flawed, find better one later
				square = shuffsqr.shuffArrayEl(ranDir, ranX, ranY, square);

			}
			return square;

		}

	}

	public static class checkMagic{

		int magNum;


		public int magicNumber(int n){//This calulates the win condition value for the magic square
			int num = (n*(n*n+1))/2;

			return num;
		}

		protected boolean checkRows(int[][] square, int magNum){
			for(int[] i:square){
				int totalRnum = 0;
				for(int j:i){
					totalRnum += j;
				}
				if(totalRnum != magNum){
					return false;
				}
			}
			return true;

		}

		protected boolean checkCols(int[][] square, int n, int magNum){
			for(int i = 0; i < square.length; i++){
				int totalCnum = 0;
				for(int[] elem:square){
					totalCnum += elem[i];
				}
				if(totalCnum != magNum){
					return false;
				}
			}
			return true;
		}

		protected boolean checkDies(int[][] square, int n, int magNum){
			int totalD1num = 0;
			int totalD2num = 0;

			for(int pos = 0; pos < n; pos++){
				totalD1num += square[pos][pos];
			}
			for(int colPos = n-1, rowPos = 0; colPos >= 0; colPos--, rowPos++){
				totalD2num +=square[rowPos][colPos];
			}
			return(totalD1num == magNum) && (totalD2num == magNum);
		}
	}

	public static class Mover{//this class is what allows the elements to be moved

		public Mover(){

		}
		private int[][] shuffArrayEl(int d, int x, int y, int[][] square){
			int[][] movedsquare =  new int[square.length][square.length];

			if(x == 0 && (y == 0 && (d == 0||d==3))){//this is for moving the upper left corner
				d = redoRanDir(d, new int[] {0,3});
			}
			else if(x == 0 && y == square.length-1 && (d == 0||d==1)){//This is for moving the upper right corner
				d = redoRanDir(d, new int[] {0,1});
			}
			else if(x == square.length -1 && y == 0 && (d == 2||d==3)){
				d = redoRanDir(d, new int[] {2,3});
			}
			else if(x == square.length-1 && y == square.length-1 && (d == 1||d==2)){
				d = redoRanDir(d,new int[] {2,1});
			}
			else if(x == 0 && d == 0){
				d= redoRanDir(d, new int[] {0});
			}
			else if(x== square.length-1 && d==2){
				d = redoRanDir(d, new int[] {2});
			}
			else if(y == 0 && d== 3){
				d = redoRanDir(d, new int[] {3});
			}
			else if(y == square.length-1 && d== 1){
				d = redoRanDir(d, new int[] {1});
			}
			movedsquare = dirCases(d, x, y, square);
			return movedsquare;

		}

		public int[][] userMoveEl(int d, int x, int y, int[][] square){// this is whats used to move the users things
			int [][] userSquare =  new int[square.length][square.length];
			userSquare = dirCases(d, x, y, square);
			return userSquare;


		}

		private int redoRanDir(int d, int[] undesriables){// redo do the direction if not possbile in the position
			List<Integer> directions = Arrays.asList(0,1,2,3);
			Collections.shuffle(directions);

			for(int nextDir: directions){
				boolean rightd = false;
				rightd = true;
				for(int i:undesriables){
					if(nextDir == i){
						rightd = false;
						break;
					}
				}
				if(rightd){
					return nextDir;
				}
			}
			return d;

		}

		private int[][] swapElements(int ax, int ay, int bx, int by,int[][] square){
			int holder = square[ax][ay];
			square[ax][ay] = square[bx][by];
			square[bx][by] = holder;
			return square;
		}

		public int[][] dirCases(int d, int x, int y, int[][] square){
			int[][] newsquare = square;
			switch(d){
				case 0:
					newsquare = swapElements(x, y, x-1, y, square);
					break;
				case 1:
					newsquare = swapElements(x, y, x, y+1, square);
					break;
				case 2:
					newsquare = swapElements(x, y, x+1, y, square);
					break;
				case 3:
					newsquare = swapElements(x, y, x, y-1, square);
					break;
			}
			return newsquare;
		}

	}

	public static class userSwapper{
		Scanner userInput;
		char[] xydinput;
    	public userSwapper(){
			userInput = new Scanner(System.in);
    	}

		public char[] promptUser(){//GETS THE USER INPPUT
			System.out.println("Please enter the row, coloumn and either U(Up), D(Down),L(Left) or R(Right) for direction.");
			System.out.println("In the format x y direction");
			String direction = userInput.nextLine();
			direction = direction.toUpperCase();
			direction = direction.replaceAll("\\s","");
			xydinput = direction.toCharArray();
			return xydinput;

		}

		public void userMove(int direction){
			


		}

		public int direcToInt(char direction){
			//After verifying the user direction is valid, converts the char into an int
			int dirInt = 4;
			switch(xydinput[2]){
				case'U': // 0 is up, 1 is right, 2 is down, 3 is left
					dirInt = 0;
					break;
				case 'D':
					dirInt = 2;
					break;
				case'R':
					dirInt = 1;
					break;
				case 'L':
					dirInt = 3;
					break;
				default:
					dirInt = 4;
					break;

			}
			return dirInt;
		}

		public boolean forbiddenMoves(char[] xydinput, int[][] square){
			int arrayMax = square.length -1;
			int x = Integer.parseInt(String.valueOf(xydinput[0]))-1;
			int y = Integer.parseInt(String.valueOf(xydinput[1]))-1;
			if(x == 0  && xydinput[2] == 'U'){
				System.out.println("That move is not possible");
				return false;
			}
			else if(y == 0  && xydinput[2] == 'L'){
				System.out.println("That move is not possible");
				return false;
			}
			else if(x == arrayMax && xydinput[2] == 'D'){
				System.out.println("That move is not possible");
				return false;
			}
			else if (y == arrayMax && xydinput[2] == 'R'){
				System.out.println("That move is not possible");
				return false;
			}
			else{
				return true;
			}

		}

		public boolean validInput(char[] xydinput, int[][] square){
			int d = direcToInt(xydinput[2]);
			int x = Integer.parseInt(String.valueOf(xydinput[0]))-1;
			int y = Integer.parseInt(String.valueOf(xydinput[1]))-1;
			try {
				if(d < 0 || d > 3){
					System.out.println("Please enter the instruction in the correct format");
					return false;
				}
				else if(x < 0 || x >= square.length){
					System.out.println("Please enter a valid value for row");
					return false;
				}
				else if(y < 0|| y  >= square.length){
					System.out.println("Please enter valid value for coloumn");
					return false;

				}
				return true;

				
        	} catch (Exception e) {
            	System.out.println("Enter a valid value!");
				return false;
        	}
		}
		




	}

}