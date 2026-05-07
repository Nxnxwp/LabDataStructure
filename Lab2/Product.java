
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

public class Product {

    private int id;
    private String name;
    private String supplier;
    private double price;
    private int stock;

    // name of product 20 characters
    // supplier 100 characters
    // 4 + 20 + 100 + 8 + 4 = 136 bytes
    public Product(int id, String name, String supplier, double price, int stock) {
        this.id = id;
        this.name = name;
        this.supplier = supplier;
        this.price = price;
        this.stock = stock;
    }
9
    public Product() {
    }

    public void addProduct() {
        try {
            RandomAccessFile filePointer = new RandomAccessFile("product.data", "rw");
            filePointer.seek(filePointer.length()); //move the file pointer to the end of the file.
            filePointer.writeInt(id);

            byte[] productName = new byte[20];
            // productName = name.concat("                    ").getBytes();
            productName = (name + " ".repeat(20)).getBytes();
            filePointer.write(productName, 0, 20);

            byte[] productSupplier = new byte[100];
            productSupplier = (supplier + " ".repeat(100)).getBytes();
            filePointer.write(productSupplier, 0, 100);

            filePointer.writeDouble(price);
            filePointer.writeInt(stock);

            filePointer.close();
        } catch (FileNotFoundException ex) {
            System.getLogger(Product.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (IOException ex) {
            System.getLogger(Product.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSupplier() {
        return supplier;
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String readProduct() {
        try {
            RandomAccessFile fpt = new RandomAccessFile("product.data", "r");
            int productID = fpt.readInt();
            byte[] productName = new byte[20];
            fpt.read(productName, 0, 20);
            byte[] productSupplier = new byte[100];
            fpt.read(productSupplier, 0, 100);
            double productPrice = fpt.readDouble();
            int productStock = fpt.readInt();

            return productID + ", " + new String(productName) + new String(productSupplier) + ", " + productPrice + ", " + productStock;
        } catch (FileNotFoundException ex) {
            System.getLogger(Product.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (IOException ex) {
            System.getLogger(Product.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return "";
    }

    public String readProduct(int recordNumber) {
        try {
            RandomAccessFile fpt = new RandomAccessFile("product.data", "r");
            fpt.seek(136 * (recordNumber - 1));
            int productID = fpt.readInt();
            byte[] productName = new byte[20];
            fpt.read(productName, 0, 20);
            byte[] productSupplier = new byte[100];
            fpt.read(productSupplier, 0, 100);
            double productPrice = fpt.readDouble();
            int productStock = fpt.readInt();

            return productID + ", " + new String(productName) + new String(productSupplier) + ", " + productPrice + ", " + productStock;
        } catch (FileNotFoundException ex) {
            System.getLogger(Product.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (IOException ex) {
            System.getLogger(Product.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return "";
    }

    public String searchByName(String pname) {
        try {
            byte[] productName = new byte[20];
            RandomAccessFile fpt = new RandomAccessFile("product.data", "r");
            int i = 0;
            boolean found = false;
            for (i = 0; fpt.getFilePointer() < fpt.length(); i++) {
                if (136 * i < fpt.length()) {
                    fpt.seek(136 * i + 4); //4 skip product id
                    fpt.read(productName, 0, 20);
                    if ((new String(productName).trim()).equalsIgnoreCase(pname)) {
                        found = true;
                        break;
                    }
                } else {
                    break; // fpt pass the end of file.
                }
            }
            if (found) {
                fpt.seek(i * 136);
                int productID = fpt.readInt();
                // byte[] productName = new byte[20];
                fpt.read(productName, 0, 20);
                byte[] productSupplier = new byte[100];
                fpt.read(productSupplier, 0, 100);
                double productPrice = fpt.readDouble();
                int productStock = fpt.readInt();
                return productID + ", " + new String(productName) + new String(productSupplier) + ", " + productPrice + ", " + productStock;
            } else {
                return "Not found";
            }

        } catch (FileNotFoundException ex) {
            System.getLogger(Product.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (IOException ex) {
            System.getLogger(Product.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return "";
    }

    // public String searchByRangeOfPrice(double min, double max) {

    // }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void addStock(int more) {
        this.stock += more;
    }

    public void sell(int amount) {
        this.stock -= amount;
    }

}
