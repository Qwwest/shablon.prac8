public class ExternalLogisticsServiceB {

    public void sendPackage(String packageInfo) {
        System.out.println("ServiceB sending: " + packageInfo);
    }

    public String checkPackageStatus(String code) {
        return "ServiceB: Delivered";
    }
}