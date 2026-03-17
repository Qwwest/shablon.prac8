public class LogisticsAdapterB implements InternalDeliveryService {

    private ExternalLogisticsServiceB service;

    public LogisticsAdapterB(ExternalLogisticsServiceB service) {
        this.service = service;
    }

    @Override
    public void deliverOrder(String orderId) {
        service.sendPackage(orderId);
    }

    @Override
    public String getDeliveryStatus(String orderId) {
        return service.checkPackageStatus(orderId);
    }
}