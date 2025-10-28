package OOPS;

public class ClassObj {
    public static void main(String[] args) {
        Hostel myObj = new Hostel();
        System.out.print(myObj.room[3] + " : " + myObj.BedNum[3]);
        System.out.println();
        // System.out.println(myObj.BedNum[3]);

        Bank myAccount = new Bank();
        System.out.print(myAccount.userID);
        System.out.println();
        myAccount.SetPassword("Vijay123");
        System.out.println(myAccount.getPassword());

        
    }
}

//Creating the class called Hostel
class Hostel{
    String room[] = {"Som", "Priyanshu", "Prathamesh", "Vivek"};
    String BedNum[] = {"Bed-A","Bed-B","Bed-C","Bed-D"};

}

//Creating a class to get an idea about Access spicefers
class Bank{
    public String userID = "Vivek";
    private String password;

    //Getter Function to Return the Password
    String getPassword(){
        return this.password;
    }

    //Creating a function 
    void SetPassword(String pw){
        password = pw;
    }
}