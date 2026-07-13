//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


void main() {
   // Patient pt1 = new Patient(666);
   // System.out.println(pt1.getID());


    int currentYear = 2026;



   // Patient validPt0 = new Patient(1000, "Sven Svensson", 1989, 75.8);
    //System.out.println(validPt0.getDetails(currentYear));

    // Test valid patient
    Patient validPt1 = new Patient(1001, "John Doe", 1978, 175.5, 78.0);
    System.out.println(validPt1.getDetails(currentYear));

    Patient patient = new Patient(1001, "John Doe", 1978, 175.5, 78.0, "A", "123-456-7890");
    System.out.printf("Patient BMI: %.2f%n", patient.getBMI());

    // Test invalid patient
    Patient invalidPt2 = new Patient(1002, "Joe Dohn", 1990, -160.0, -65.0);
    System.out.println(invalidPt2.getDetails(currentYear));









}

