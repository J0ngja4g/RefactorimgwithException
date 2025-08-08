package Lib;
/*
 * check Exception หาสินค้าไม่เจอ
 */
public class ProductNotFoundException extends Exception {
    public ProductNotFoundException(String message){
        super(message);
    }
}
