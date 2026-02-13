package autopark.vehicles;

public enum VehicleType {
    CAR( "Легковушка" ), TRUCK( "Грузовик" ), BUS ("Автобус");

    private String value;

    private VehicleType(String s){
        this.value = s;
    }

    public String getValue(){
        return value;
    }
}
