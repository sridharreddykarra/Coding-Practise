public class countVoCo{
    public static void main(String[] args){
        String s1 = "Sridhar";
        int vowels=0;
        int consonants=0;

        for(int i=0 ; i<s1.length() ; i++){
            char ch=Character.toLowerCase(s1.charAt(i));
            if(Character.isLetter(ch)){
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
            vowels++;
            }
            else{
                consonants++;
            }
        }
        }

        System.out.println("vowels : "+vowels);
        System.out.println("consonants : "+consonants);
    }
}