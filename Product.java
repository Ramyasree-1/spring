package example.demoapp.model;

import lombok.Data;
import lombok.AllArgsConstructor;

@Data
@AllArgsConstructor
public class Product{
   
   private int prodId;
   private String prodName;
   private int price;
   

}