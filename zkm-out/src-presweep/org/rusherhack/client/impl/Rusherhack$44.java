package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_10442;
import net.minecraft.class_10444;
import net.minecraft.class_11566;
import net.minecraft.class_11661;
import net.minecraft.class_11684;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_2281;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2586;
import net.minecraft.class_2595;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2745;
import net.minecraft.class_2769;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4599;
import net.minecraft.class_4608;
import net.minecraft.class_4618;
import net.minecraft.class_638;
import net.minecraft.class_757;
import net.minecraft.class_811;
import net.minecraft.class_4597.class_4598;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.core.utils.ColorUtils;

public class Rusherhack$44 {
   private static class_11684 C_01D4;
   private static final org.rusherhack.client.impl.render.RenderImpl6 Զ;
   private List<class_1799> Ѥ;
   private static final class_11661 Ӆ;
   public final class_2338 BooleanSetting$8;
   private static boolean Ɵ;
   private static final long a = 69384491443630L;
   private static final long f;

   public void М(class_4587 var1) {
      Rusherhack$44 var12 = this;
      class_757.method_19418();
      class_243 var5 = class_4184.method_71156();
      double var6 = 0.0;
      double var8 = 0.0;
      String var10002 = Ѐ.Ǒ();
      double var10 = 0.5;
      String var4 = var10002;
      Iterator var33 = List.iterator();

      while (Iterator.hasNext()) {
         class_1799 var13 = (class_1799)Iterator.next();
         if (!class_1799.method_7960()) {
            double var34;
            double var10011;
            label44: {
               double var14 = class_2338.method_10263() + var6;
               double var16 = class_2338.method_10264() + 0.8 - var8;
               double var18 = class_2338.method_10260() + var10;
               Object var10012 = var14 - var5.field_1352;
               double var10013 = var16 - var5.field_1351;
               double var10014 = var18 - var5.field_1350;
               class_2338 var10016 = var12.BooleanSetting$8;
               int var24 = class_2338.hashCode();
               class_2338 var25 = var10016;
               double var26 = (double)0.25F;
               double var28 = var10014;
               double var30 = var10013;
               Object var32 = var10012;
               C_0183((class_4587)var13, (class_1799)var32, var30, var28, var26, (float)var25, var24);
               double var35;
               int var10010 = (var35 = (var6 = var1 + 0.15) - 1.0) == 0.0 ? 0 : (var35 < 0.0 ? -1 : 1);
               if (var4 == null) {
                  if (var10010 < 0) {
                     continue;
                  }

                  var6 = 0.0;
                  var34 = var8 += 0.15;
                  var10011 = 1.0;
                  if (var4 != null) {
                     break label44;
                  }

                  double var36;
                  var10010 = (var36 = var34 - 1.0) == 0.0 ? 0 : (var36 < 0.0 ? -1 : 1);
               }

               if (var10010 < 0) {
                  continue;
               }

               var8 = 0.0;
               var34 = var10;
               var10011 = 0.15;
            }

            var10 = var34 + var10011;
            if (var4 != null) {
               break;
            }
         }
      }
   }

   public List<class_1799> Ϊ() {
      Rusherhack$44 var5 = this;
      ArrayList var4 = new ArrayList();
      Ѐ.Ǒ();
      List var10001 = var5.Ѥ;
      Iterator var7 = List.iterator();
      List var3 = var10001;

      while (Iterator.hasNext()) {
         class_1799 var6 = (class_1799)Iterator.next();
         boolean var10004 = class_1799.method_7960();
         if (var3 == null) {
            if (var10004) {
               continue;
            }

            List.add(var6);
         }

         if (var3 != null) {
            break;
         }
      }

      return var4;
   }

   public boolean Ո(Predicate<class_1799> var1) {
      Ѐ.Ǒ();
      List var10002 = Ϊ();
      Iterator var7 = List.iterator();
      List var4 = var10002;

      while (Iterator.hasNext()) {
         class_1799 var6 = (class_1799)Iterator.next();
         int var10005 = Predicate.test(var6);

         while (var10005 != 0) {
            var10005 = 2 ^ 3;
            int var10007 = 2 ^ 3;
            if (var4 == null) {
               return (var10005 != 0);
            }
         }
      }

      boolean var8 = true;
      return false;
   }

   public int Module_B25C0B() {
      Rusherhack$44 var5 = this;
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      int var4 = var10000;
      Ѐ.Ǒ();
      List var10001 = var5.Ѥ;
      Iterator var6 = List.iterator();
      List var3 = var10001;

      while (true) {
         Iterator var7 = Iterator.hasNext();

         List var10004;
         do {
            if (var7 == false) {
               return (int)var10004;
            }

            var7 = var6;
            class_1799 var10003 = (class_1799)Iterator.next();
            var10004 = class_1799.method_7960();
            if (var3 != null) {
               return (int)var10004;
            }
         } while (var3 != null);

         if (var10004 != 0) {
            var4++;
            var10004 = var3;
            if (var3 != null) {
               return (int)var3;
            }
         }
      }
   }

   public boolean Module_77BB41() {
      Ϊ();
      return List.isEmpty();
   }

   public int EventImpl6() {
      return ColorUtils.transparency(Color.getRGB(), 0.25F);
   }

   public static void travelCommand() {
      String var2 = Ѐ.Ǒ();
      class_11684 var10000 = Ɵ;
      if (var2 == null) {
         if (!Ɵ) {
            return;
         }

         var10000 = Ԉ();
         class_11684.method_73002();
         class_11661.method_72954();
         class_310.method_22940();
         class_4599.method_23000();
         class_4598.method_22993();
         class_310.method_22940();
         class_4599.method_23001();
         class_4598.method_22993();
         class_310.method_22940();
         class_4599.method_23003();
         class_4618.method_23285();
         int var10011 = 3 >> 2;
         boolean var10013 = true;
      }

      Ɵ = (boolean)var10000;
   }

   private static class_11684 Ԉ() {
      String var2 = Ѐ.Ǒ();
      class_11684 var10000 = C_01D4;
      if (var2 == null) {
         if (C_01D4 == null) {
            new class_11684();
            class_310.method_1541();
            class_310.method_22940();
            class_4599.method_23000();
            class_310 var10008 = Globals.mc;
            this(Globals.mc, class_310.method_22940(), class_4599.method_23003(), Globals.mc, class_310.method_22940(), class_4599.method_23001(), Globals.mc.field_1772);
            C_01D4 = var10008;
         }

         var10000 = C_01D4;
      }

      return var10000;
   }

   public void Ĳ(IRenderer3D var1) {
      Rusherhack$44 var4 = this;
      class_2338[] var7;
      int var6 = (var7 = Ӿ()).length;
      class_638 var10001 = 5 >> 3;
      boolean var10003 = true;
      class_638 var5 = var10001;

      while (var10001 < var6) {
         class_2338 var23 = var7[var5];
         var10001 = Globals.mc.field_1687;
         class_638.method_8320(var23);
         class_2338 var13 = var23;
         class_265 var8 = class_2680.method_26218(Globals.mc.field_1687, var13);
         double var10006 = class_2338.method_10263();
         Object var10008 = class_2338.method_10264();
         double var10010 = class_2338.method_10260();
         double var10011 = (double)(3 & 4);
         boolean var10013 = true;
         int var10012 = 5 >> 2;
         int var10014 = 5 >> 2;
         var5++;
         int var14 = EventImpl6();
         Rusherhack$44 var15 = var4;
         int var16 = var10012;
         double var18 = var10011;
         double var20 = var10010;
         class_2338 var22 = var23;
         IRenderer3D.drawShape((class_265)var10008, (double)var22, var20, var18, (var16 != 0), (boolean)var15, var14);
      }
   }

   public Rusherhack$44(class_2338 var1, List<class_1799> var2) {
      List var10 = var2;
      Rusherhack$44 var11 = this;
      super();
      var11.BooleanSetting$8 = var1;
      List var9 = var10;
      var11.Ѥ = var9;
   }

   public void σ(List<class_1799> var1) {
      List var9 = var1;
      Rusherhack$44 var10 = this;
      List var8 = var9;
      var10.Ѥ = var8;
   }

   public List<class_1799> C_022E() {
      return this.Ѥ;
   }

   static {
      long var5 = a ^ 101109719926264L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 8137406489528564468L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var8 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      f = var8;
      Ӆ = new class_11661();
      boolean var10004 = true;
      int var10005 = 1;
      var10005 = 3 >> 2;
      boolean var10007 = true;
      Զ = new org.rusherhack.client.impl.render.RenderImpl6(Ӆ, (var10005 != 0), -1, (var10005 != 0));
      C_01D4 = null;
      int var7 = 3 & 4;
      boolean var9 = true;
      Ɵ = (var7 != 0);
   }

   public boolean Ǣ(class_2338 var1) {
      Rusherhack$44 var5 = this;
      Ѐ.Ǒ();
      class_2338[] var7;
      int var6 = (var7 = Ӿ()).length;
      Rusherhack$44 var4 = var5;
      class_2338 var10001 = 5 >> 3;
      boolean var10003 = true;
      class_2338 var8 = var10001;

      while (true) {
         if (!(var10001 < var6)) {
            var10001 = 0;
            var10003 = true;
            break;
         }

         var10001 = var7[var8];
         boolean var10002 = class_2338.equals(var1);
         if (var4 != null) {
            break;
         }

         if (var4 == null) {
            if (var10002) {
               int var10004 = 4 ^ 5;
               return true ^ true;
            }

            var8++;
         }
      }

      return (boolean)var10001;
   }

   public class_2338[] Ӿ() {
      Rusherhack$44 var4 = this;
      Ѐ.Ǒ();
      class_638 var10001 = Globals.mc.field_1687;
      class_2586 var6 = class_638.method_8321(var4.BooleanSetting$8);
      class_638 var3 = var10001;
      label52:
      if (var4.BooleanSetting$8 != null) {
         class_2586 var9 = var6;
         if (var3 == null) {
            if (var6 == null) {
               break label52;
            }

            var9 = var6;
         }

         var10001 = var9 instanceof class_2595;
         label45:
         if (var3 == null) {
            if (var10001 != 0) {
               label41: {
                  var10001 = Globals.mc.field_1687;
                  var7 = class_638.method_8320(var4.BooleanSetting$8);
                  Object var10003 = class_2281.field_10770;
                  if (var3 == null) {
                     if (!class_2680.method_28498(class_2281.field_10770)) {
                        break label41;
                     }

                     var10003 = var7;
                  }

                  class_2745 var13 = class_2680.method_11654((class_2769<class_2745>)var10003);
               }

               boolean var10004 = class_2745.equals(class_2745.field_12569);
               if (var3 != null) {
                  break label45;
               }

               if (!var10004) {
                  class_2350 var8 = class_2281.method_9758(var7);
                  int var10006 = 1;
                  class_2338[] var19 = new class_2338[2];
                  var10006 = true;
                  var10006 = 5 >> 3;
                  int var10008 = 1;
                  var19[var10006] = var4.BooleanSetting$8;
                  var10008 = 4 ^ 5;
                  ((Object[])(4 ^ 5))[var4.BooleanSetting$8] = (int)class_2338.method_10093(var8);
                  return var19;
               }
            }

            var10001 = true;
            boolean var14 = true;
         }

         class_2338[] var11 = new class_2338[var10001];
         int var15 = 1;
         var15 = 3 & 4;
         boolean var10005 = true;
         var11[var15] = var4.BooleanSetting$8;
         return var11;
      }

      boolean var17 = true;
      class_2338[] var12 = new class_2338[0];
      var17 = true;
      return var12;
   }

   public static void C_0183(class_4587 var0, class_1799 var1, double var2, double var4, double var6, float var8, int var9) {
      String var12 = Ѐ.Ǒ();
      class_4587 var13 = var0;
      if (Globals.mc.field_1687 != null && !class_1799.method_7960()) {
         class_10444 var27 = new class_10444();
         class_310.method_65386();
         int var18 = var9;
         Object var19 = null;
         class_638 var20 = Globals.mc.field_1687;
         class_811 var21 = class_811.field_4318;
         class_1799 var22 = var1;
         class_10442.method_65598(var27, var22, var21, var20, (class_11566)var19, var18);
         class_4587 var10004 = class_10444.method_65606();
         if (var12 == null) {
            if (var10004 != false) {
               return;
            }

            var10004 = var13;
            class_4587.method_22903();
            class_4587.method_22904((double)var13, var4, var6);
            class_4587.method_22905((float)var2, var8, var8);
            int var10011 = (int)f;
            int var10013 = 3 ^ 3;
            boolean var10015 = true;
            int var23 = var10013;
            int var24 = class_4608.field_21444;
            int var25 = var10011;
            org.rusherhack.client.impl.render.RenderImpl6 var26 = Զ;
            class_10444.method_65604(var13, var26, var25, var24, var23);
            class_4587.method_22909();
            var10011 = 2 ^ 3;
         }

         Ɵ = (boolean)var10004;
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
