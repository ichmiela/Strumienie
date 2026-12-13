package pl.edu.wszib.java.strumienie.zadanie4;

public class ProductStats {
    private String productName;
    private long orderCount;

    public ProductStats(String productName, long orderCount) {
        this.productName = productName;
        this.orderCount = orderCount;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public long getOrderCount() {
        return orderCount;
    }

    public void setOrderCount(long orderCount) {
        this.orderCount = orderCount;
    }

    @Override
    public String toString() {
        return "ProductStats(\"" + productName + "\", " + orderCount + ")";
    }
}
