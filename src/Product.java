public class Product {
    public Integer id;
    public String productName;
    public String thumbnail;
    public Double price;
    public Integer qty;
    public String description;


    public Product() {
        this.id = 0;
        this.productName = "Unknown Product";
        this.thumbnail = "default.png";
        this.price = 0.0;
        this.qty = 0;
        this.description = "No description available.";
    }

    public Product(Integer id, String productName, String thumbnail, Double price, Integer qty, String description) {
        this.id = id;
        this.productName = productName;
        this.thumbnail = thumbnail;
        this.price = price;
        this.qty = qty;
        this.description = description;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getThumbnail() {
        return thumbnail;
    }

    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = (price < 0) ? 0 : price;
    }

    public Integer getQty() {
        return qty;
    }

    public void setQty(Integer qty) {
        this.qty = (qty < 0) ? 0 : qty;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void displayInfo() {
        System.out.println("Product Details");
        System.out.println("ID: " + id);
        System.out.println("Name: " + productName);
        System.out.println("Price: $" + price);
        System.out.println("Quantity: " + qty);
        System.out.println("Description: " + description);
    }

    public boolean checkAvailability(int orderQty) {
        return orderQty > 0 && orderQty <= this.qty;
    }

    public double placeOrder(int orderQty) {
        if (checkAvailability(orderQty)) {
            this.qty -= orderQty;
            return orderQty * this.price;
        }
        return 0.0;
    }
}
