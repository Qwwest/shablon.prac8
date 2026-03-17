public class DeliveryServiceFactory {

    public static InternalDeliveryService getService(String type) {

        switch (type) {
            case "internal":
                return new InternalDeliveryServiceImpl();
            case "A":
                return new LogisticsAdapterA(new ExternalLogisticsServiceA());
            case "B":
                return new LogisticsAdapterB(new ExternalLogisticsServiceB());
            default:
                throw new IllegalArgumentException("Unknown service type");
        }
    }
}