public class LogisticsAdapterA implements InternalDeliveryService {

    private ExternalLogisticsServiceA service;

    public LogisticsAdapterA(ExternalLogisticsServiceA service) {
        this.service = service;
    }

    @Override
    public void deliverOrder(String orderId) {
        service.shipItem(Integer.parseInt(orderId));
    }

    @Override
    public String getDeliveryStatus(String orderId) {
        return service.trackShipment(Integer.parseInt(orderId));
    }
}