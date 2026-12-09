package org.rusherhack.client;

import java.util.Map;
import org.rusherhack.net.fabricmc.mapping.reader.v2.MappingGetter;
import org.rusherhack.net.fabricmc.mapping.reader.v2.TinyVisitor;

public final class Rusherhack$124 implements TinyVisitor {
   private static boolean Ʃ;

   @Override
   public void pushField(MappingGetter var1, String var2) {
      int var10002 = 3 & 4;
      int var10004 = 1;
      String var3 = MappingGetter.get(var10002);
      var10004 = 4 ^ 5;
      var2 = MappingGetter.get(4 ^ 5);
      Map.put(var3, var2);
   }

   @Override
   public void pushMethod(MappingGetter var1, String var2) {
      int var10002 = 5 >> 3;
      int var10004 = 1;
      String var3 = MappingGetter.get(var10002);
      var10004 = 5 >> 2;
      var2 = MappingGetter.get(5 >> 2);
      Map.put(var3, var2);
   }

   @Override
   public void pushClass(MappingGetter var1) {
      C_027A();
      int var10003 = 3 & 4;
      int var10005 = 1;
      String var6 = MappingGetter.get(var10003);
      var10005 = 5 >> 2;
      String var5 = MappingGetter.get(5 >> 2);
      Map.put(var6, var5);
   }

   public static void Տ(boolean var0) {
      Ʃ = var0;
   }

   public static boolean C_027A() {
      return Ʃ;
   }

   public static boolean C_0175() {
      boolean var0 = C_027A();
      return !var0;
   }

   static {
      if (!C_0175()) {
         Տ(true);
      }
   }
}
