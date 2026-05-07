public class OnlineShopping {

    // 136 * 4 * 3 = 
        public static void main(String[] args) {
//             Product p1 = new Product(101, "computer", "HP, London, England",
//             3000.00, 10);
//             p1.addProduct();
//             Product p2 = new Product(102, "Microphone",
//             "Audio Technica", 100, 20);
//             p2.addProduct();
//             Product p3 = new Product(103, "Water",
//             "KMUTT Water", 2, 2000);
//             p3.addProduct();
//             Product p4 = new Product(104, "Pen",
//             "Parker", 30, 100);
//             p4.addProduct();

            Product p5 = new Product();
            System.out.println(p5.readProduct());
            System.out.println(p5.readProduct(2));
            System.out.println(p5.searchByName("Pencil"));
        }
}
