import java.util.*;

public class DuckRace {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    double nnn = 100.0;
    System.out.println("You currently have 100.0 DuckyPoints. Would you like to spend 36.0 DuckyPoints to buy an encouraging banner? (yes/no)");
    boolean bol = false;
    String banner = sc.nextLine();
    for (int i = 0; i <= banner.length()-3; i++) {
      if ((banner.substring(i,i+3)).equals("yes")) {
        bol = true;
        break;
      }
    }
    if (bol) {
      nnn-=36.0;
    }
    initial(nnn, "", bol);
    sc.close();
    System.exit(0);
  }

  public static void initial(double balance, String bck, boolean booll) {
    Scanner sc = new Scanner(System.in);
    String duckimg = "";
    String duckimg1 = "=o/_";
    String duckimg2 = "=0/_";
    String duckimg3 = "=@/_";
    String duckimg4 = "🐤";
    String duckimg5 = "🦆";
    int spc1 = 11;
    int spc2 = 11;
    int spc3 = 11;
    int spc4 = 11;
    int spc5 = 11;
    int wnrint = 0;
    String wnrStr = "";
    klearAll();
    System.out.println("Welcome "+ bck + "to the duck race!");
    System.out.println("Which duck number would you want to bet on? ");
    System.out.println("1. =o/_ \n    \'\'");
    System.out.println("2. =0/_ \n    \'\'");
    System.out.println("3. =@/_ \n    \'\'");
    System.out.println("4. 🐤 \n");
    System.out.println("5. 🦆 \n");
    System.out.print("\u001B[A\u001B[A\u001B[A\u001B[A\u001B[A\u001B[A\u001B[A\u001B[A\u001B[A\u001B[A\u001B[A");
    for (int i = 1; i <= 44; i++) {
      System.out.print("\u001B[C");
    }
    double duckynum = sc.nextDouble();
    duckynum = roundint(duckynum%5);
    int ducknum = (int) duckynum;
    if (ducknum == 0) {
      ducknum = 5;
    }
    if (ducknum == 1) {
      duckimg = "=o/_";
    } else if (ducknum == 2) {
      duckimg = "=0/_";
    } else if (ducknum == 3) {
      duckimg = "=@/_";
    } else if (ducknum == 4) {
      duckimg = "🐤";
    } else if (ducknum == 5) {
      duckimg = "🦆";
    }
    klearAll();
    System.out.println("You have selected duck " + ducknum + ": " + duckimg);
    System.out.print("You have a total of " + balance + " DuckyPoints. How much would you like to bet? ");
    double bet = sc.nextDouble();
    if (bet > balance) {
      System.out.println("ERROR: You have overdrawn your account.");
      sc.close();
      System.exit(0);
    } else if (bet <= 0) {
      System.out.println("ERROR: You must bet a positive amount.");
      sc.close();
      System.exit(0);
    } else {
      balance -= bet;
      klearAll();
      System.out.println("You have bet " + bet + " DuckyPoints on duck number " + ducknum + ". \nYou now have " + (balance) + " DuckyPoints.");
      System.out.println("The race is starting!");
      dla(0.5);
      System.out.print("3...");
      dla(1);
      System.out.print("2...");
      dla(1);
      System.out.print("1...");
      dla(1);
      System.out.println("GO!");
      dla(1);
      klearAll();
      if (booll) {
        System.out.println(" \t\t\t\t\u001B[4m                           \u001B[0m \n\t\t\t\t|\u001B[4m     Go Ducky " + ducknum + "!!! : )   \u001B[0m| \n\t\t\t\t|                         | \n\t\t\t\t|                         | \n");
      } else {
        System.out.println(" \t\t\t\t\u001B[4m                           \u001B[0m \n\t\t\t\t|\u001B[4m  May the best duck win  \u001B[0m| \n\t\t\t\t|                         | \n\t\t\t\t|                         | \n");
      }
      System.out.println(" G| \t\t\t\t\t\t\t\t\t\t\t " + duckimg1);
      System.out.println(" O| \t\t\t\t\t\t\t\t\t\t\t " + duckimg2);
      System.out.println(" A| \t\t\t\t\t\t\t\t\t\t\t " + duckimg3);
      System.out.println(" L| \t\t\t\t\t\t\t\t\t\t\t " + duckimg4);
      System.out.println(" !| \t\t\t\t\t\t\t\t\t\t\t " + duckimg5);
      dla(0.75);
      while (spc1 > 0 && spc2 > 0 && spc3 > 0 && spc4 > 0 && spc5 > 0) {
        rmvlns(5);
        spc1 = raceOp(spc1, duckimg1, 1, booll);
        spc2 = raceOp(spc2, duckimg2, 2, booll);
        spc3 = raceOp(spc3, duckimg3, 3, booll);
        spc4 = raceOp(spc4, duckimg4, 4, booll);
        spc5 = raceOp(spc5, duckimg5, 5, booll);
        dla(0.75);
      }
      if (spc1 == 0) {
        wnrint = 1;
        wnrStr = duckimg1;
      } else if (spc2 == 0) {
        wnrint = 2;
        wnrStr = duckimg2;
      } else if (spc3 == 0) {
        wnrint = 3;
        wnrStr = duckimg3;
      } else if (spc4 == 0) {
        wnrint = 4;
        wnrStr = duckimg4;
      } else if (spc5 == 0) {
        wnrint = 5;
        wnrStr = duckimg5;
      } else {
        wnrint = 4;
        wnrStr = duckimg4;
      }
      if (wnrStr.equals(duckimg) || wnrint == ducknum) {
        balance += bet * 2;
        System.out.println("Congrats! You won! You have earned " + bet + " DuckyPoints and now have " + balance + " DuckyPoints. \nThank you for playing!");
      } else {
        System.out.println("Sorry, your duck lost. You have lost " + bet + " DuckyPoints and now have " + balance + " DuckyPoints.");
      }
      afterRace(balance, booll);
    }
  }

  public static void afterRace(double balanc, boolean bol) {
    Scanner sc = new Scanner(System.in);
    if (balanc > 0) {
      System.out.println("Would you like to play again? (yes/no)");
      String playagain = sc.nextLine();
      if (playagain.equals("yes") || playagain.equals("Yes")) {
        initial(balanc, "back ", bol);
      } else if (playagain.equals("no") || playagain.equals("No")) {
        System.out.println("Thank you for playing!");
        sc.close();
        System.exit(0);
      } else {
        System.out.println("ERROR: \'" + playagain + "\' is not a valid input.");
        sc.close();
        System.exit(0);
      }
    } else {
      System.out.println("You do not have enough DuckyPoints to play again. Thank you for playing!");
      sc.close();
      System.exit(0);
    }
  }

  public static int raceOp(int spc, String dckimg, int duckynm, boolean bol) {
    if (dckimg.equals("=o/_")) {
      System.out.print(" G| ");
    } else if (dckimg.equals("=0/_")) {
      System.out.print(" O| ");
    } else if (dckimg.equals("=@/_")) {
      System.out.print(" A| ");
    } else if (dckimg.equals("🐤")) {
      System.out.print(" L| ");
    } else {
      System.out.print(" !| ");
    }
    spc = racelth(spc, duckynm, bol);
    System.out.println(dckimg);
    return spc;
  }

  public static int racelth(int space, int ducknm, boolean bl) {
    int n = (int) (Math.random()*2);
    int nn = (int) (Math.random()*2);
    int nnn = (int) (Math.random()*3);
    space -= n;
    for (int l = 1; l <= (space); l++) {
      System.out.print("\t");
    }
    if (ducknm == 4 && space > 1) {
      if (nn != 0) {
        System.out.print("\b");
        space--;
      }
    }
    if (bl && space > 1) {
      if (nnn == 0) {
        System.out.print("\b");
        space--;
      }
    }
    return space;
  }

  public static void dla(double dly) {
    dly *= 1000;
    long dlay = Math.round(dly);
    try {
      if (dly > 0) {
        Thread.sleep(dlay);
      }
    } catch (Exception e) {
      System.out.println(e);
    }
  }

  public static int roundint(double n) {
    return (int) Math.round(n);
  }

  public static double roundkoin(double n) {
    return Math.round(n*100)/100;
  }

  public static void rmvln() {
    System.out.print("\033[F\033[2K");
  }

  public static void rmvlns(int rmvnum) {
    for (int i = 1; i <= rmvnum; i++) {
      System.out.print("\033[F\033[2K");
    }
  }

  public static void klearAll() {
    System.out.print("\033[H\033[2J");
  }

  public static void klearLn() {
    System.out.print("\033[2K");
  }
}