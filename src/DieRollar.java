import java.util.Random;
public class DieRollar {
    public static void main(String[] args)
    {
        Random gen = new Random();
        int die1 = 0;
        int die2 = -1;
        int die3 = 0;
        int rollCount = 0;
        System.out.printf("       Roll Die1 Die2 Die3 Sum\n");

        while(!(die1 == die2 && die2 == die3))
        {
            die1 = gen.nextInt(6) + 1;
            die2 = gen.nextInt(6) + 1;
            die3 = gen.nextInt(6) + 1;
            rollCount ++;
            int sum = 0;
            sum = die1 + die2 + die3;
            System.out.printf("Roll %3d: %3d %4d %4d %6d\n", rollCount, die1, die2, die3, sum);

        }


    }
}

