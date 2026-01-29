package example.demoapp.service;
import example.demoapp.model.Product;
import java.util.*;
import org.springframework.stereotype.Service;



@Service //also a component
public class ProductService{
    List<Product> list = new ArrayList<>(Arrays.asList(new Product(101,"Iphone",100000) , new Product(102,"Samson",9000), new Product(103,"Galaxy",99000)));
   public List<Product> getProducts()
   {
       return list;
   }
   public Product getProductById(int prodId)
   {
       for(Product p : list)
       {
           if(p.getProdId() == prodId)
           {
              return p;
           }
       }
       return null;
   }
   public Product addProducts(Product p)
   {
      list.add(p);
      return p;
   }
   public List<Product> updateProduct(int prodId , Product p)
   {
      for(Product prod : list)
      {
          if(prod.getProdId()==prodId)
          {
               list.set(list.indexOf(prod),p);
               
          }
      }
      return list;
   }
   public void deleteProduct(int prodId)
   {
    for(Product prod : list)
      {
          if(prod.getProdId()==prodId)
          {
               list.remove(prod);
               
          }
      }
   }
}