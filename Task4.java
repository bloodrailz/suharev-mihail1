public class Task4 {
 private static int lestniza(int n, boolean prov) {
  if (n == 0) {
   return 1;
  }
  if (n < 0) {
   return 0;
  }
  int res = lestniza(n - 1, false);
  if (!prov) {
   res += lestniza(n - 2, true);
  }
  return res;
 }

 public static void main(String[] args) {
  Scanner scanner = new Scanner(System.in);
  int n = scanner.nextInt();
  System.out.println(lestniza(n, false));
 }
}