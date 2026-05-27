class Hillstations{
    void location(){
System.out.println("Location is :");
    }
    void famousfor(){
System.out.println("Famous for :");
    }
}

class Manali extends Hillstations {
    void location() {
System.out.println("It is in Himachal Pradesh");
    }
    void famousfor() {
System.out.println("It is famous for Hadimba temple and adventure sports");
    }
}

class Mussoorie extends Hillstations {
    void location() {
System.out.println("It is in Uttarakhand");
    }
    void famousfor() {
System.out.println("It is famous for Education Institutions");
    }
}

class Gulmarg extends Hillstations {
    void location() {
System.out.println("It is in J&K");
    }
    void famousfor() {
System.out.println("It is famous for Skiing!");
    }
}

class Main {
    public static void main(String[] args) {
        Hillstations A = new Hillstations();
        Hillstations M = new Manali();
        Hillstations U = new Mussoorie();
        Hillstations G = new Gulmarg();

        A.location();
        A.famousfor();

        M.location();
        M.famousfor();

        U.location();
        U.famousfor();

        G.location();
        G.famousfor();
    }
}