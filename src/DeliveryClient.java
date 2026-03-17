public class DeliveryClient {

    public static void main(String[] args) {

        InternalDeliveryService service = DeliveryServiceFactory.getService("A");

        service.deliverOrder("123");
        System.out.println(service.getDeliveryStatus("123"));
    }
}