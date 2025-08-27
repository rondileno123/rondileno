import java.util.*;

public class Main {
    public static void main(String[] args) {
      double nota1 = 10;
      double nota2 = 7;
      double nota3 = 10;
      double nota4 = 4;
      double nota5 = 10;
      double nota6 = 9;
      double nota7 = 9;
      double nota8 = 7;

      double bimestre1 = (nota1+nota2)/2;
      double bimestre2 = (nota3+nota4)/2;
      double bimestre3 = (nota5+nota6)/2;
      double bimestre4 = (nota7+nota8)/2;
      double semestre1 = (nota1+nota2+nota3+nota4)/4;
      double semestre2 = (nota5+nota6+nota7+nota8)/4;
      System.out.println("rondileno");
      System.out.println("a nota do primeiro bimestre é:"+bimestre1);
      System.out.println("a nota segundo bimestre é:"+bimestre2);
      System.out.println("a nota do terceiro bimestre é:"+bimestre3);
      System.out.println("a nota do quarto bimestre é:"+bimestre4);   
      System.out.println("a nota do primeiro semestre é:"+semestre1);
      System.out.println("a nota do segundo semestre é:"+semestre2);
      double notafinal = (semestre1+semestre2)/2;
      System.out.println("a nota final é:"+notafinal);
     
     
     
      
       
      
  }
}