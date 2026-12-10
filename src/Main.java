public static void main(String[] args){
       //Car Car = new Car ( "AMQ123", new Account( "Alexander Perez", "AND123"));
       //Car.passenger = 4;
       //Car.PrintDataCar();

       //Car Car2 = new Car( "QWE567", new Account( "Eduardo sanchez", "AND876"));
       //Car.passenger = 3;
       //Car.PrintDataCar();

        UberX uberX = new UberX( "AMQ1223", new Account( "Andres Herrera", "AND123"), "Chevrolet", "Sonic");
        uberX.passenger = 4;
        uberX.PrintDataCar();

        UberPool uberPool = new UberPool( "TYU567", new Account( "Andres Ferran", "AND765"), "Dodge", "Nissan");
        uberPool.passenger = 3;
        uberPool.PrintDataCar();

        // marca aceptadas: marca -> (Modelo -> año minimo)
    Map<String, Map<String,Integer>> typeCarAccepta = Map.of(
            "Audi", Map.of( "A6", 2018),
            "BMW", Map.of( "Series 5", 2019));

    ArrayList<String> seatsMaterial = new ArrayList<>(List.of("piel", "Tesla Premium"));
    }