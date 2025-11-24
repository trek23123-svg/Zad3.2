import java.util.Scanner;
// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.Test;

public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Podaj wymair: ");
    int n = scanner.nextInt();
    System.out.println("Podaj znak: ");
    char c = scanner.next().charAt(0);
    for (int i = 0; i < n; i++){
      for (int j = 0; j < n; j++){
        if (i == 0 || i == n - 1 || j == 0 || j == n - 1){
          System.out.print(c);
        }
        else {
          System.out.print(" ");
        }
      }
      System.out.println();
    }
  }

  // @Test
  // void addition() {
  //     assertEquals(2, 1 + 1);
  // }
}