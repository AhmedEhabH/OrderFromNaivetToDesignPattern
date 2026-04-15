public enum OrderTypes {
    REGULAR("Regular"),
    EXPRESS("Express"),
    INTERNATIONAL("International");

    private final String displayName;
    OrderTypes(String displayName){
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static OrderTypes fromString(String text){
        for (OrderTypes ot: OrderTypes.values()){
            if(ot.displayName.equalsIgnoreCase(text)){
                return ot;
            }
        }
        return null;
    }
}
