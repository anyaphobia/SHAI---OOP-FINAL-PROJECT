// this is the Person class (a blueprint for account holders in the library system)
public class Person {  //setters and getters
    // attributes
    private int id;
    private String fname;
    private String mname;
    private String lname;
    private String gender;
    private String bday; 
    private int cnumber;
    private String email;
    private int numOfViolations; // number of violations
    

    // attribute for id
    public void setID(int newID) {
        this.id = newID;
    }

    public int getID() {
        return this.id;
    }

    //fname
    public void setFname(String newFname) {
        this.fname = newFname;
    }
    public String getFname() {
        return this.fname;
    }

    //mname
    public void setMname(String newMname) {
        this.mname = newMname;
    }
    public String getMname() {
        return this.mname;
    }

    //lname
    public void setLname(String newLname) {
        this.lname = newLname;
    }
    public String getLname() {
        return this.lname;
    }

    public void setGender(String newGender) {
        this.gender = newGender;
    }
    public String getGender() {
        return this.gender;
    }

    public void setBday(String newBday) {
        this.bday = newBday;
    }
    public String getBday() {
        return this.bday;
    }

    public void setCnumber(int newCnumber) {
        this.cnumber = newCnumber;
    }
    public int getCnumber() {
        return this.cnumber;
    }
    public void setEmail(String newEmail) {
        this.email = newEmail;
    }
    public String getEmail() {
        return this.email;
    }
    public void setNumOfViolations(int newNumOfViolations) {
        this.numOfViolations = newNumOfViolations;
    }
    public int getNumOfViolations() {
        return this.numOfViolations;
    }

    public Person() {
        this.id = 0;
        this.fname = "";
        this.mname = "";
        this.lname = "";
        this.gender = "";   
        this.bday = "";
        this.cnumber = 0;
        this.email = "";
        this.numOfViolations = 0;
    }

    public void displayInfo() {
        System.out.println("ID: " + this.id);
        System.out.println("First Name: " + this.fname);
        System.out.println("Middle Name: " + this.mname);
        System.out.println("Last Name: " + this.lname);
        System.out.println("Gender: " + this.gender);
        System.out.println("Birthday: " + this.bday);
        System.out.println("Contact Number: " + this.cnumber);
        System.out.println("Email: " + this.email);
        System.out.println("Number of Violations: " + this.numOfViolations);
    }




}
