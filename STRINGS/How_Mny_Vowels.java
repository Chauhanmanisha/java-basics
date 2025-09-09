public class How_Mny_Vowels {
   
    public static void main(String[] args) {
         String str = "Manisha Chauhan";
         int count = 0;

         for(int i=0; i<str.length(); i++){

            char ch = str.charAt(i);

            if(ch == 'a' || ch == 'i' || ch == 'e' || ch =='o' || ch == 'u'){
                count++;
            }
         }

         System.out.println("count of vowels is :" +count);
    }
}
