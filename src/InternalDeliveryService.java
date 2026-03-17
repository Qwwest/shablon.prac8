public interface InternalDeliveryService {
    void deliverOrder(String orderId);
    String getDeliveryStatus(String orderId);
}