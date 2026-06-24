package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Tags;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

public class FonctionTest{
  @Test
  @Tag("smoke")
  public void shouldinsertTrue(){
    int x=10,y=8;
    Operationarethmetique oa =new Operationarethmetique(x,y);
    if(x>=0 && y>=0){
        if(x-y>=0){
            assertEquals(2, oa.soustractionpositive());
        }else {
            assertEquals(0, oa.soustractionpositive());
        }
    }else{
        assertThrows(RuntimeException.class,()->oa.soustractionpositive());
    }
  }  
  @ParameterizedTest // pour utiliser les jeux de donnes 
  @CsvFileSource(resources = "./resource/jdd.csv",numLinesToSkip = 1)
  @Tags({@Tag("regression"),@Tag("e2e")})
  public void jdd_test(int x,int y, String resultat){
    Operationarethmetique oa =new Operationarethmetique(x,y);
    if(x>=0 && y>=0){
      assertEquals(Integer.parseInt(resultat), oa.soustractionpositive());
    }else{
      assertThrows(RuntimeException.class,()->oa.soustractionpositive());
    }
  }
}


