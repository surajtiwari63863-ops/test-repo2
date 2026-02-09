public class MathmaxFindingLargestNumber {
    public static int largestNumbergs(int a,int b) {
       return  Math.max(a,b);
    }
     public static int largestNumbergs(int a,int b,int c){
        return Math.max(Math.max(a,b),c);
     }
      public static int largestNumbergs(int a,int b,int c,int d){
        return Math.max(Math.max(Math.max(a,b),c),d);
      }
      public static void main(String[] args) {
        int result1 = largestNumbergs(10,20);
        int result2 = largestNumbergs(10,20,30);
        int result3 = largestNumbergs(10,20,30,40);

        System.out.println(result1);
        System.out.println(result2);
        System.out.println(result3);
      }
}
