package constructor;

public class Iplmatch {
    String Team;
    int Score;
    int Wicket;
    int over;;
    Iplmatch(String team, int score, int wicket ,int over) {


      this.Team  = team;

        this.Score =score;
       this. Wicket = wicket;
        this. over  =over;

    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println("Team\t\t\t\t\tscore\t\t\t wicket\t\t\t\t\t\tover");
        System.out.println("=========================================================================");
        Iplmatch sk = new Iplmatch("Mumbai", 120, 8, 20);
        System.out.println(sk.Team + "\t\t\t\t\t" + sk.Score + "/" + sk.Wicket + "\t\t\t\t\t\t" + sk.over);
        Iplmatch sk1=new Iplmatch("Rajasthan",189,6,20);
        System.out.println(sk1.Team+"\t\t\t\t"+sk1.Score+ "/" +sk1.Wicket+"\t\t\t\t\t\t"+sk1.over);
        Iplmatch sk2=new Iplmatch("Chennai",197,3,20);
        System.out.println(sk2.Team+"\t\t\t\t\t"+sk2.Score+"/"+sk2.Wicket+"\t\t\t\t\t\t"+sk2.over);
        Iplmatch sk3=new Iplmatch("Punjab",201,2,20);
        System.out.println(sk3.Team+"\t\t\t\t\t"+sk3.Score+"/"+sk3.Wicket+"\t\t\t\t\t\t"+sk3.over);
        Iplmatch sk4=new Iplmatch("Bangalore",198,8,20);
        System.out.printf(sk4.Team+"\t\t\t\t"+sk4.Score+"/"+sk4.Wicket+"\t\t\t\t\t\t"+sk4.over+"\t\t\t\t\t\t\t\t");
        System.out.printf("===============================================================================");

    }
}