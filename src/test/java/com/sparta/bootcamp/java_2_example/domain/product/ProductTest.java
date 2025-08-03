package com.sparta.bootcamp.java_2_example.domain.product;

import com.sparta.bootcamp.java_2_example.domain.product.entity.Product;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.AssertionErrors;

public class ProductTest {

  @Test
  void 재고감소_테스트(){
    Product product = Product.builder()
        .name("노트북")
        .description("레노버 노트북")
        .price(new BigDecimal("1000000"))
        .stock(10)
        .category(null)
        .build();

    product.reduceStock(3);

    //AssertionErrors.assertEquals(7,product.getStock());



  }


}
