import java.util.Arrays;

public class Q1a_23055687{
    public static void main(String args[]) {
        oddIntCheck sqrcheck = new oddIntCheck();
        sqrcheck.checkOdd(args);
        int value = sqrcheck.sqrValue;
        int[][]magicsquare = magicnum(value);
        //System.out.println(Arrays.deepToString(magicsquare));
        showsquare(magicsquare);
    }

    public static class oddIntCheck{

        public int sqrValue;
        public oddIntCheck(){

        }

        public void checkOdd(String args[]){
            int value = 1;
            if(args.length == 0){
                System.out.println("Please enter an odd integer in the command-line:");
            }
            try {
                sqrValue = Integer.parseInt(args[0]);
                if(value %2 == 0){
                    System.out.println("Please enter an ODD integer:");
                    return;
                }
            
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid value!");
                return;
            }

        }
    }


    public static class magicarray{
        int[][] magic;
        public magicarray(int num)
        {
            magic = new int[num][num];
        }

        public void insert(int val, int n, int x, int y){
            
            x= Math.abs((x+n)%n);
            y= Math.abs((y+n)%n);
            magic[x][y] = val;

        }

        public int[][] getmagic(){
            return magic;
        }

        public int getvalue(int x, int y){
           // x= Math.abs((x+n)%n);
           // y= Math.abs((y+n)%n);
            return magic[x][y];
        }
    }

    /*public static int[][] magicnum(int n){
        magicarray square = new magicarray(n);
        int x= 0;
        int y = n/2;
        square.insert(1, n, x, y);
        for (int i = 2; i < n*n; i++) {
            if(square.getvalue(n, x-1, y-1) == 0){
                x = x-1;
                y = y-1;
            }
            else{
                x = x+1;
            }
            square.insert(i, n, x, y);
        }
        return square.getmagic();
    }*/
       public static int[][] magicnum(int n){
        magicarray square = new magicarray(n);
        int x= 0;
        int y = n/2;
        square.insert(1, n, x, y);
        for (int i = 2; i < n*n+1; i++) {
            int nextX = (x-1+n)%n;
            int nextY = (y-1+n)%n;
            if (square.getvalue(nextX, nextY) != 0){
                nextX = (x+1)%n;
                nextY =y;
            }
            square.insert(i, n, nextX, nextY);

            x = nextX;
            y = nextY;
        }
        return square.getmagic();
    }


    public static void showsquare(int[][] square){
        String DisplayLine;
        for(int[] i: square){
            DisplayLine = Arrays.toString(i);
            System.out.println(DisplayLine.replace(","," |"));
        }

    }
}