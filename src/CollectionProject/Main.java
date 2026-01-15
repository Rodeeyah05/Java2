package CollectionProject;

import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //List
        ArrayList<String> product = new ArrayList<>();
//		ArrayList<String> products = new ArrayList<>();
        product.add("Money Gun");
        product.add("Tripod Stand");
        product.add("Refrigerator");
        product.add("Air condition");
        product.add(1, "Air condition");
        product.add(2, "Washing Machine");
        //product.addFirst("Sofa");

//		System.out.println("Get: "+product.get(4));
//		System.out.println("Set: " +product.set(4, "Samsung Smart TV"));
//		System.out.println("Remove: " + product.remove(4));
//		System.out.println("Size: " + product.size());
//		System.out.println("Index of: " + product.indexOf("Air condition"));
//		System.out.println("is empty: " + product.isEmpty());
//		System.out.println("Contains: " + product.contains("Refrigerator"));







        int select;
        String newProduct;
        String searchProduct;

        do {
            System.out.println("\tWelcome to A&B store..");
            System.out.println("What will you like to do?");
            System.out.println("There is about " + product.size() + " products in stock!");
            System.out.println("1. View Product\n2. Add Product\n3. Search Product\n4. Exit");
            System.out.print("\nSelect an operation: ");
            select = input.nextInt();

            switch(select) {
                case 1:
//			System.out.println("\n");
                    for(String p : product) {
                        System.out.println(p);
                    }
                    break;
                case 2:
                    System.out.print("Enter product: ");
                    input.nextLine();
                    newProduct = input.nextLine();
                    product.add(newProduct);

                    System.out.print(newProduct + " added successfully..");
                    break;
                case 3:
                    System.out.print("Search product: ");
                    input.nextLine();
                    searchProduct = input.nextLine();
                    if(product.contains(searchProduct)) {
                        int getProduct = product.indexOf(searchProduct);
                        System.out.println(product.get(getProduct) + " is available..\n\n");
                    }else {
                        System.out.println("Sorry " + searchProduct + " is not available..\n\n");
                    }
                    break;
                case 4:
                    System.out.println("Thank you for shopping with us..");
                    break;
                default: System.out.println("Enter a valid input (1 - 4).");
            }
        }while(select != 4);
    }
}