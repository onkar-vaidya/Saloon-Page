class Bank {
    double getRateOfInterest() { return 0; }
}

class SBI extends Bank {
    double getRateOfInterest() { return 6.5; }
}

class ICICI extends Bank {
    double getRateOfInterest() { return 7.0; }
}

class HDFC extends Bank {
    double getRateOfInterest() { return 7.5; }

    public static void main(String[] args) {
        System.out.println("SBI: " + new SBI().getRateOfInterest() + "%");
        System.out.println("ICICI: " + new ICICI().getRateOfInterest() + "%");
        System.out.println("HDFC: " + new HDFC().getRateOfInterest() + "%");
    }
}
