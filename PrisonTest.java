public class PrisonTest {
    public static void main(String[] args){
        int x = 1;
        int y = 2;
        x = y;

        x = 1;
        y = 2;

        System.out.println(x); //1
        System.out.println(x == y); //false

        //Bubba
        Prisoner bubba = new Prisoner();
        bubba.prisonername = "Bubba";
        bubba.height = 2.08;
        bubba.sentence = 4;
        //Twitch
        Prisoner twitch = new Prisoner();
        twitch.prisonername = "Twitch";
        twitch.height = 2.08;
        twitch.sentence = 4;
        //Identification
        System.out.println(bubba); //Prisoner@28a418fc
        System.out.println(twitch); //Prisoner@5305068a
        System.out.println(bubba == twitch); //false
        bubba = twitch;

        System.out.println(bubba.prisonername); //Twitch
        System.out.println(bubba == twitch); //True
        }//end method main
}//end class PrisonTest

