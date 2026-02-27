public class PartB5 {

    public static void main(String[] args) {
        for(int row = 1; row <=5; row++)
        {int num=0;
            for(int col = 1; col <=row; col++)
            {

                System.out.printf("* ",row * col - 1);
            }System.out.println();
        }

    }
}
