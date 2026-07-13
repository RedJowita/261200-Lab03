public class Patient {

    private int id;        // patient's ID
    private String name;   // patient's full name
    private int birthYear; // patient's year of birth (CE)
    private double height; // patient's height in centimeters
    private double weight; // patient's weight in kilograms

    private String bloodGroup;
    private String phoneNumber;

    public Patient(int id, String name, int birthYear, double height, double weight){
        this(id, name, birthYear, height, weight, "Unknown", "Unknown");
    }

    public Patient(int id, String name, int birthYear, double height, double weight, String bloodGroup, String phoneNumber){
        this.id = (id > 0) ? id : -1;
        this.name = (name != null && !name.isEmpty()) ? name : "Unknown";
        this.birthYear = (birthYear >= 1900 && birthYear <= 2026) ? birthYear : 1900;
        this.height = (height >= 30 && height <= 300) ? height : 0.0;
        this.weight = (weight >= 0.5 && weight <= 500) ? weight : 0.0;
        this.bloodGroup = (bloodGroup != null && !bloodGroup.isEmpty()) ? bloodGroup : "Unknown";
        this.phoneNumber = (phoneNumber != null && !phoneNumber.isEmpty()) ? phoneNumber : "Unknown";
    }


    public double getBMI(){
        if (height > 0) {
            double heightInMeters = height / 100.0;
            return weight / (heightInMeters * heightInMeters);
        }
        return 0.0;
    }

    int getID(){
        if (id > 0){
            this.id = id;
        }else{
            this.id = -1;
        }
        return id;
    }

    public int getAge(int currentYear){

     // currentYear - birthYear = birthYear;

        return birthYear;
    }

    public String getDetails(int currentYear){


        return "Patient Name: " + name + "\n" + "Patient Age: " + getAge(currentYear) + "\n" + "Patient Height (cm):  " + height + "\n" + "Patient Weight (kg): " + weight;
    }
        // Delete below

    //String getName(){

    //    return name;
    //}


    public double getHeight(){

        return height;
    }

    public double getWeight(){

        return weight;
    }

    public String getBloodGroup(){
        return bloodGroup;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }

}
