package slip;

import java.util.Scanner;

// User-defined Exception
class CovidException extends Exception {
    CovidException(String message) {
        super(message);
    }
}

class Patient {
    String name;
    int age;
    int oxylevel;
    int HRCTreport;

    Patient(String name, int age, int oxylevel, int HRCTreport) {
        this.name = name;
        this.age = age;
        this.oxylevel = oxylevel;
        this.HRCTreport = HRCTreport;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Patient name: ");
        String name = sc.next();
        System.out.print("Enter Patient Age: ");
        int age = sc.nextInt();
        System.out.print("Enter Patient oxygen level: ");
        int oxylevel = sc.nextInt();
        System.out.print("Enter Patient HRCT Report Score: ");
        int HRCTreport = sc.nextInt();

        Patient p = new Patient(name, age, oxylevel, HRCTreport);

        if (p.oxylevel < 95 && p.HRCTreport > 10) {
            try {
                throw new CovidException("Patient is Covid Positive and needs to be hospitalized");
            } catch (CovidException e) {
                System.out.println(e.getMessage());
            }
        } else {
            System.out.println("\nPatient Details:");
            System.out.println("Patient Name       : " + p.name);
            System.out.println("Patient Age        : " + p.age);
            System.out.println("Patient Oxygen Level: " + p.oxylevel);
            System.out.println("Patient HRCT Score : " + p.HRCTreport);
        }

        sc.close();
    }
}
