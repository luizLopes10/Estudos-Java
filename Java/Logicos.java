package Java;

public class Logicos {
   public static void main(String[] var0) {
      byte var1 = 19;
      float var2 = 3500.0F;

      boolean var3 = var1 >= 30 && var2 >= 4212.0F;
      boolean var4 = var1 < 30 && var2 >= 3381.0F; 

      System.out.println("isDentroDaLeiMaiorQueTrinta " + var3);
      System.out.println("isDentroDaLeiMenorQueTrinta " + var4);

      short var5 = 200;
      float var6 = 7500.0F;

      double var7 = (double)3300.0F;
      boolean var9 = (double)var5 > var7 || (double)var6 > var7;

      System.out.println("playstationCincoCompravel " + var9);

   }
}
