public class Car {
    Integer id;
    String license;
    String driver;
    Integer passenger;


    public Car(Integer id, String license, String driver, Integer passenger) {
        this.id = id;
        this.license = license;
        this.driver = driver;
        this.passenger = passenger;
    }

    public void mostrardetalles(){
        System.out.println(" Car " + id + " " + license + " " + driver + " " + passenger);
    }

}