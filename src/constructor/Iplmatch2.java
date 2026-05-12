package constructor;

public  class  Iplmatch2  {
    String Team;
    int Match;
    int Win;
    int Lost;
    int Point;

    Iplmatch2(String team, int match, int win, int lost, int point) {
    this.Team=team;
    this.Match=match;
    this.Win =win;
    this.Lost=lost;
    this.Point=point;

    }

    public static void main(String[] args) {
        System.out.println("===================================================================");
        System.out.println("Team\t\tmatch\t\twin\t\tlost\t\tpoint" );
        System.out.println("===================================================================");
        Iplmatch2 stuv=new Iplmatch2("Punjab",8,8,0,16);
        System.out.println(stuv.Team+"\t\t\t"+stuv.Match+"\t\t"+stuv.Win+"\t\t"+stuv.Lost+"\t\t\t"+stuv.Point );
        Iplmatch2 wx=new Iplmatch2("Rajasthan",8,7,1,14);
        System.out.println(wx.Team+"\t\t"+wx.Match+"\t\t"+wx.Win+"\t\t"+wx.Lost+"\t\t\t"+wx.Point+"\t\t\t");
        Iplmatch2 OP=new Iplmatch2("Chennai",8,4,4,8);
        System.out.println(OP.Team+"\t\t\t"+OP.Match+"\t\t"+OP.Win+"\t\t"+OP.Lost+"\t\t\t"+OP.Point);
        System.out.println("=====================================================================");
    }
}