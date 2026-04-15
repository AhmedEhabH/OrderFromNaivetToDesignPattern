public enum OrderTypes {
    REGULAR("Regular"){
        @Override
        public OrderProcessor orderMethod() {return new RegularOrderProcessor();};
    },
    EXPRESS("Express"){
        @Override
        public OrderProcessor orderMethod() {return new ExpressOrderProcessor();};
    },
    INTERNATIONAL("International"){
        @Override
        public OrderProcessor orderMethod() {return new InternationalOrderProcessor();};
    };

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

    public abstract OrderProcessor orderMethod();
}
