package Lib;
/*
 * Check Exception วนลูปแล้วไม่เจอสินค้าที่จะลบใน Catalog
 */
public class InvalidOperationException extends Exception {
    public InvalidOperationException(String message){
        super(message);
    }
}
