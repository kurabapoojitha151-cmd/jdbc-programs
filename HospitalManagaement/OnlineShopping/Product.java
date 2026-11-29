import java.util.stream.DoubleStream;
import java.sql.*;
public class Product {
  private int productId;
  private String productName;
  private Double price;
  public Product(int productId,String productName,Double price){
    this.productId=productId;
    this.productName=productName;
    this.price=price;
  } 
  public int getproductId(){
    return productId;
  }
  public String getproductName(){
    return productName;
  }
  public Double getprice(){
    return price;
  }
  public void setproductName(String productName){
    this.productName=productName;
  }
  public void setprice(Double price){
    this.price=price;
  }
}