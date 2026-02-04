import java.io.*;
import java.util.ArrayList;
import java.util.Dictionary;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        /*File dir = new File("/Users/admin/Documents/CODEGYM/java-core/demo-io/src/cars");
        dir.mkdir();

        if (dir.isDirectory()) {
            String[] dirContents = dir.list();
            for (String fileName : dirContents) {
                System.out.println(fileName);
            }
        }*/

        //System.out.println(dir.getAbsolutePath());

        File file = new File("/Users/admin/Documents/CODEGYM/java-core/demo-io/src/cars/list.dat");
        /*try {
            file.createNewFile();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }*/

        /*System.out.println(file.exists()); // true
        System.out.println(file.length()); // 3
        System.out.println(file.isFile());// true
        System.out.println(file.isDirectory()); // false
        System.out.println(file.getAbsolutePath()); // "...."
        System.out.println(file.canRead()); //true
        System.out.println(file.canWrite()); //true*/


        /*try{
            FileWriter fw = new FileWriter(file, false);
            fw.write("\nGoodbye");
            fw.close();
        }catch (IOException e){
            throw new RuntimeException(e);
        }*/

        /*try{
            FileWriter fw = new FileWriter(file, true);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write("\nSony");
            bw.close();
            fw.close();
        }catch (IOException e){
            throw new RuntimeException(e);
        }*/

        /*try {
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);
            String line;
            while ((line = br.readLine()) != null) {
                if (line.equals("Apple")) {
                    break;
                }
                System.out.println(line);
            }
            br.close();
            fr.close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }*/

        //String[] cars = {"Toyota", "Ford", "Bmw"};
        //writeDataToFile(file, cars);
        //readDataFromFile(file);

        //File file = new File("products.dat");
        List<Product> products = new ArrayList<>();
        products.add(new Product(1,"Toyota", 200.0));
        products.add(new Product(2,"Bmw", 300.0));
        products.add(new Product(3,"Ford", 400.0));
        //writeObjectToFile(file, products);
        List<Product> productList =  readObjectFromFile(file);

        //Product product = new Product(4,"SONY", 450.0);
        //writeOneObjectToFile(file, product);

        //Product product = new Product(9,"OPPO", 550.0);
        //writeOneObjectToFile(file, product);

        //List<Product> productList =  readObjectFromFile(file);

        /*try {
            file.createNewFile();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }*/
    }

    public static void writeDataToFile(File file, String[] data) {
        try {
            FileOutputStream fos = new FileOutputStream(file);
            BufferedOutputStream bos = new BufferedOutputStream(fos);
            for (String item : data) {
                bos.write(item.getBytes());
                bos.write('\n');
            }
            bos.close();
            fos.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void readDataFromFile(File file) {
        try {
            FileInputStream fis = new FileInputStream(file);
            BufferedInputStream bis = new BufferedInputStream(fis);
            int ch;
            while ((ch = bis.read()) != -1) {
                if((char)ch == 'a') break;
                System.out.print((char) ch);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void writeObjectToFile(File file, List<Product> products) {
        try {
            FileOutputStream fos = new FileOutputStream(file);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(products);
            oos.close();
            fos.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void writeOneObjectToFile(File file, Product product) {
        try {
            FileOutputStream fos = new FileOutputStream(file, true);
            if (file.length() == 0) {
                ObjectOutputStream oos = new ObjectOutputStream(fos);
                oos.writeObject(product);
                oos.close();
            } else {
                MyObjectOutputStream oos = null;
                oos = new MyObjectOutputStream(fos);
                oos.writeObject(product);
                oos.close();
            }
            fos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<Product> readObjectFromFile(File file){
        List<Product> products = new ArrayList<>();
        try{
            FileInputStream fis = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(fis);
            products = (List<Product>) ois.readObject();
            ois.close();
            fis.close();
        }catch(Exception ex){
        System.out.println(ex.getMessage());
    }
        return products;
    }

    /*public static List<Product> readFromFile(File file) {
        List<Product> products = new ArrayList<>();
        try {
            FileInputStream fis = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(fis);
            while (fis.available() > 0) {
                Product product = (Product) ois.readObject();
                products.add(product);
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return products;
    }*/
}