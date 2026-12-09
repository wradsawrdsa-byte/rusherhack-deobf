package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.SharedConstants;
import net.minecraft.WorldVersion;
import org.rusherhack.core.setting.Setting;

public final class RusherhackImpl31 {
   private String[] member_01E8;
   private String Render$21;
   private String member_0185;
   private String[] field_0539;
   private String member_01E4;
   private String[] ListHudElement$ListItem$4;
   private String[] CommandImpl9;
   private String RusherhackImpl32;
   private final String member_016A;
   private static int Render$4;
   private static final long keyCodec = 134177314788532L;
   private static final Map d = new HashMap(13);
   private static final long e;

   public void Rusherhack$119(String[] var1) {
      String[] var9 = var1;
      RusherhackImpl31 var10 = this;
      String[] var8 = var9;
      var10.CommandImpl9 = var8;
   }

   @Override
   public String toString() {
      String var10000 = this.member_016A;
      String var10001 = this.member_01E4;
      String var10002 = this.Render$21;
      String var10003 = Arrays.toString(this.field_0539);
      String var10004 = this.member_0185;
      String var10005 = this.RusherhackImpl32;
      String var10006 = Arrays.toString(this.member_01E8);
      String var3 = Arrays.toString(this.CommandImpl9);
      String var4 = var10006;
      String var5 = var10005;
      String var6 = var10004;
      String var7 = var10003;
      String var8 = var10002;
      String var9 = var10001;
      String var10 = var10000;
      return "CorePluginMetadata[pluginClass="
         + var10
         + ", name="
         + var9
         + ", version="
         + var8
         + ", supportedMinecraftVersions="
         + var7
         + ", description="
         + var6
         + ", url="
         + var5
         + ", authors="
         + var4
         + ", mixinConfigs="
         + var3
         + "]";
   }

   public String[] Module_76BBAF() {
      return this.ListHudElement$ListItem$4;
   }

   public String member_017D() {
      return this.member_01E4;
   }

   public void Rusherhack$141(String[] var1) {
      String[] var9 = var1;
      RusherhackImpl31 var10 = this;
      String[] var8 = var9;
      var10.field_0539 = var8;
   }

   public RusherhackImpl31(String var1) {
      String var16 = var1;
      RusherhackImpl31 var17 = this;
      int var10001 = 3 >> 1;
      super();
      Object var8 = null;
      var17.member_01E4 = (String)var8;
      Object var9 = null;
      var17.Render$21 = (String)var9;
      Object var10 = null;
      var17.member_0185 = (String)var10;
      Object var11 = null;
      var17.RusherhackImpl32 = (String)var11;
      Object var12 = null;
      var17.member_01E8 = (String[])var12;
      int var10003 = 1;
      String[] var18 = new String[var10001];
      var10003 = true;
      var10003 = 3 ^ 3;
      boolean var10005 = true;
      ((Object[])var10003)[SharedConstants.getCurrentVersion()] = (int)WorldVersion.name();
      String[] var13 = var18;
      ((RusherhackImpl31)var18).field_0539 = var13;
      Object var14;
      Object var10004 = var14 = null;
      var17.CommandImpl9 = (String[])var14;
      Object var15 = var10004;
      var17.ListHudElement$ListItem$4 = (String[])var15;
      var17.member_016A = var16;
   }

   public void K(String[] var1) {
      String[] var9 = var1;
      RusherhackImpl31 var10 = this;
      String[] var8 = var9;
      var10.member_01E8 = var8;
   }

   public void member_0504(String var1) {
      String var9 = var1;
      RusherhackImpl31 var10 = this;
      String var8 = var9;
      var10.RusherhackImpl32 = var8;
   }

   public String[] C_0199() {
      return this.member_01E8;
   }

   @Override
   public boolean equals(Object var1) {
      int var4 = Module_43DA93();
      Object var11 = var1;
      var1 = this;
      if (var11 == var1) {
         int var16 = 2 ^ 3;
         return true ^ true;
      }

      if (var11 != null && var11.getClass() == var1.getClass()) {
         this = (RusherhackImpl31)var11;
         if (Objects.equals(var1.member_016A, this.member_016A) && Objects.equals(var1.member_01E4, this.member_01E4) && Objects.equals(var1.Render$21, this.Render$21)) {
            String[] var9 = this.field_0539;
            if (Arrays.equals(var1.field_0539, var9) && Objects.equals(var1.member_0185, this.member_0185)) {
               String[] var10 = this.member_01E8;
               if (Arrays.equals(var1.member_01E8, var10)) {
                  int var15 = 5 >> 2;
                  return (5 >> 2 != 0);
               }
            }
         }

         boolean var14 = true;
         return false;
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   public String member_0123() {
      return this.Render$21;
   }

   public String Module_812EEF() {
      return this.member_016A;
   }

   public String[] ScaledElementBaseImpl() {
      return this.field_0539;
   }

   public String[] BindSetting$2() {
      return this.CommandImpl9;
   }

   public void BooleanSetting$8(String var1) {
      String var9 = var1;
      RusherhackImpl31 var10 = this;
      String var8 = var9;
      var10.Render$21 = var8;
   }

   public String GlobalsImpl9() {
      return this.RusherhackImpl32;
   }

   public void Module_646CB5(String var1) {
      String var9 = var1;
      RusherhackImpl31 var10 = this;
      String var8 = var9;
      var10.member_0185 = var8;
   }

   public void Rusherhack$107(String var1) {
      String var9 = var1;
      RusherhackImpl31 var10 = this;
      String var8 = var9;
      var10.member_01E4 = var8;
   }

   public JsonObject member_0392() {
      RusherhackImpl31 var5 = this;
      int var10000 = Module_43DA93();
      JsonObject var4 = new JsonObject();
      int var3 = var10000;
      String var10003 = org.rusherhack.client.RusherhackImpl15.CommandImpl4("eq@z\\s\u0018^Y|Fn");
      String var14 = var5.member_016A;
      JsonObject.addProperty(var10003, var14);
      var10003 = RusherhackImpl25.C_0121((String)var4);
      String var15 = var5.member_01E4;
      JsonObject.addProperty(var10003, var15);
      String var10002 = ((RusherhackImpl31)"\u001bf8b").Render$21;
      if (var3 != 0) {
         if (((RusherhackImpl31)"\u001bf8b").Render$21 != null) {
            var10003 = org.rusherhack.client.RusherhackImpl15.CommandImpl4("KPoFtZs");
            String var16 = var5.Render$21;
            JsonObject.addProperty(var10003, var16);
         }

         var10002 = var5.member_0185;
      }

      if (var3 != 0) {
         if (var10002 != null) {
            var10003 = RusherhackImpl25.C_0121("C0t6u<w!n:i");
            String var17 = var5.member_0185;
            JsonObject.addProperty(var10003, var17);
         }

         var10002 = var5.RusherhackImpl32;
      }

      if (var10002 != null) {
         var10003 = org.rusherhack.client.RusherhackImpl15.CommandImpl4("HgQ");
         String var18 = var5.RusherhackImpl32;
         JsonObject.addProperty(var10003, var18);
      }

      JsonArray var23 = new JsonArray();
      String[] var7 = var5.member_01E8;
      int var6 = var5.member_01E8.length;
      JsonArray var39 = 5 >> 3;
      boolean var10004 = true;
      JsonArray var8 = var39;

      do {
         if (!(var39 < var6)) {
            var10003 = RusherhackImpl25.C_0121("F s=h't");
            JsonArray var19 = var23;
            JsonObject.add(var10003, (JsonElement)var19);
            break;
         }

         String var9 = var7[var8];
         var8++;
         var39 = var23;
         JsonArray.add(var9);
      } while (var3 != 0);

      JsonArray var30 = new JsonArray();
      String[] var27 = var5.field_0539;
      int var33 = var5.field_0539.length;
      JsonArray var45 = 3 >> 2;
      boolean var10005 = true;
      JsonArray var36 = var45;

      label118:
      while (true) {
         JsonArray var46;
         if (var45 < var33) {
            String var24 = var27[var36];
            var36++;
            var45 = var30;
            JsonArray.add(var24);
            var46 = var36;
            if (var3 != 0) {
               continue;
            }
         } else {
            label130: {
               String var47 = org.rusherhack.client.RusherhackImpl15.CommandImpl4("xt[xVoT{A0cxGn\\r[n");
               JsonArray var20 = var30;
               JsonObject.add(var47, (JsonElement)var20);
               var48 = var5.CommandImpl9;
               label114:
               if (var3 != 0) {
                  if (var5.CommandImpl9 != null) {
                     var48 = var5.CommandImpl9;
                     if (var3 == 0) {
                        break label114;
                     }

                     if (var5.CommandImpl9.length > 0) {
                        JsonArray var28 = new JsonArray();
                        String[] var34 = var5.CommandImpl9;
                        int var37 = var5.CommandImpl9.length;
                        var46 = 2 & 5;
                        boolean var10006 = true;
                        JsonArray var25 = var46;

                        while (var46 < var37) {
                           String var31 = var34[var25];
                           var25++;
                           var46 = var28;
                           JsonArray.add(var31);
                           if (var3 == 0) {
                              break label130;
                           }
                        }

                        String var50 = RusherhackImpl25.C_0121("J<\u007f<ixD:i3n2t");
                        JsonArray var21 = var28;
                        JsonObject.add(var50, (JsonElement)var21);
                     }
                  }

                  var48 = var5.ListHudElement$ListItem$4;
               }

               if (var3 != 0) {
                  if (var48 == null) {
                     break;
                  }

                  var48 = var5.ListHudElement$ListItem$4;
               }

               var46 = var48.length;
            }
         }

         if (var46 > 0) {
            JsonArray var29 = new JsonArray();
            String[] var35 = var5.ListHudElement$ListItem$4;
            int var38 = var5.ListHudElement$ListItem$4.length;
            JsonArray var49 = 3 & 4;
            boolean var52 = true;
            JsonArray var26 = var49;

            while (var49 < var38) {
               String var32 = var35[var26];
               var26++;
               var49 = var29;
               JsonArray.add(var32);
               if (var3 == 0) {
                  break label118;
               }
            }

            String var51 = org.rusherhack.client.RusherhackImpl15.CommandImpl4("\\V~PnF0btQx[xGn");
            JsonArray var22 = var29;
            JsonObject.add(var51, (JsonElement)var22);
         }
         break;
      }

      if (var3 == 0) {
         Setting.member_01EC(!Setting.ResizeableWindowImpl3());
      }

      return var4;
   }

   @Override
   public int hashCode() {
      int var10000 = (int)e;
      int var10002 = 1;
      Object[] var1 = new Object[var10000];
      var10002 = true;
      var10002 = 2 & 5;
      int var10004 = 1;
      var1[var10002] = this.member_016A;
      var10004 = 5 >> 2;
      var1[5 >> 2] = this.member_01E4;
      boolean var5 = true;
      var1[2] = this.Render$21;
      var5 = true;
      var1[3] = Arrays.hashCode(this.field_0539);
      var5 = true;
      var1[4] = this.member_0185;
      var5 = true;
      var1[5] = Arrays.hashCode(this.member_01E8);
      return Objects.hash(var1);
   }

   public String Rusherhack$152() {
      return this.member_0185;
   }

   public void Module_10B7E8(String[] var1) {
      String[] var9 = var1;
      RusherhackImpl31 var10 = this;
      String[] var8 = var9;
      var10.ListHudElement$ListItem$4 = var8;
   }

   public static String p(String var0) {
      String var5 = var0;
      int var10000 = 5 << 4 ^ 3 << 2 ^ 3;
      int var10001 = 4 << 4 ^ (3 & 5) << (3 & 5);
      int var10002 = 4 << 4 ^ 5 << (2 ^ 3);
      String var9;
      String var10003 = var9 = var5;
      int var10004 = String.length();
      int var10005 = (int)(new char[var10004]);
      boolean var10007 = true;
      Object var7;
      Object var12 = var7 = var10004 - (5 >> 2);
      char[] var3 = (char[])var10005;
      String var6 = var10003;
      var10001 = (int)var12;
      int var4 = var10002;

      while (var10001 >= 0) {
         var10001 = (int)var3;
         var10002 = (int)var7;
         var10004 = String.charAt((int)var7);
         var7--;
         ((Object[])var10002)[var9] = (char)(var10004 ^ var4);
         if (var7 < 0) {
            break;
         }

         var10004 = (int)(var7--);
         ((Object[])var10004)[var9] = (char)(String.charAt(var10004) ^ var6);
      }

      return new String(var3);
   }

   public static void o(int var0) {
      Render$4 = var0;
   }

   public static int Module_43DA93() {
      return Render$4;
   }

   public static int member_0397() {
      int var0 = Module_43DA93();
      return var0 == 0 ? 13 : 0;
   }

   static {
      long var14 = keyCodec ^ 25105421390560L;
      o(92);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 7353216529842639606L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var16 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      e = var16;
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }

   private static String keyCodec(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
