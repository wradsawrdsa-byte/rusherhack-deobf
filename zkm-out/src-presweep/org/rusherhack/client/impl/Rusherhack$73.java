package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import it.unimi.dsi.fastutil.objects.Object2IntMap.FastEntrySet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1887;
import net.minecraft.class_1914;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_5321;
import net.minecraft.class_6880;
import net.minecraft.class_7922;
import net.minecraft.class_7923;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.serialize.JsonSerializable;

public final class Rusherhack$73 implements JsonSerializable {
   private final int a;
   public final int Ѐ;
   private final Object2IntOpenHashMap<class_5321<class_1887>> C_050D;
   private final int ƈ;
   private final class_1792 C_01EA;
   private final class_1792 À;
   private final class_1792 Rusherhack$160;
   private static final long b = 25951754611491L;
   private static final Map e = new HashMap(13);
   private static final long f;

   public Object2IntOpenHashMap<class_5321<class_1887>> Α() {
      return this.C_050D;
   }

   public class_1792 Module_F870FC() {
      return this.C_01EA;
   }

   public int ListHudElementImpl4() {
      return this.ƈ;
   }

   public JsonElement ArgImpl15() {
      Rusherhack$73 var4 = this;
      RusherhackImpl33.Ӆ();
      JsonObject var21 = new JsonObject();
      String var10002 = "#(\u00152.";
      String var10004 = ">D.N#E\u0019N\u001eD!M\u0000@5q?H.D";
      String var10006 = "42$8)3\u00138\u00142+;";
      String var10010 = Á.Ӿ("1.%4#\u00138\u00142+;");
      class_7922 var10011 = class_7923.field_41178;
      String var13 = String.valueOf(class_7922.method_10221(var4.C_01EA));
      JsonObject.addProperty((String)var10011, var13);
      var10010 = CommandUtils.$(var10010);
      Integer var14 = var4.a;
      JsonObject.addProperty(var10010, var14);
      String var10009 = Á.Ӿ((String)var21);
      class_7922 var25 = class_7923.field_41178;
      String var15 = String.valueOf(class_7922.method_10221(var4.À));
      JsonObject.addProperty((String)var25, var15);
      var10009 = CommandUtils.$(var10009);
      Integer var16 = var4.ƈ;
      JsonObject.addProperty(var10009, var16);
      String var10008 = Á.Ӿ("G$S>U\u0019N\u001eD!M\u0000@5q?H.D");
      class_7922 var23 = class_7923.field_41178;
      String var17 = String.valueOf(class_7922.method_10221(var4.Rusherhack$160));
      JsonObject.addProperty((String)var23, var17);
      JsonArray var5 = new JsonArray();
      String var3 = var10008;
      Object2IntOpenHashMap.object2IntEntrySet();
      ObjectIterator var6 = FastEntrySet.iterator();

      JsonObject var10012;
      while (true) {
         if (!Iterator.hasNext()) {
            var10012 = var21;
            String var10013 = CommandUtils.$("U\"c8X\bO.I,O9R");
            JsonArray var20 = var5;
            JsonObject.add(var10013, (JsonElement)var20);
            break;
         }

         Entry var7 = (Entry)Iterator.next();
         JsonObject var8;
         var10012 = var8 = new JsonObject();
         if (var3 == false) {
            break;
         }

         CommandUtils.$("$E");
         class_5321 var10015 = (class_5321)Entry.getKey();
         class_2960 var10016 = class_5321.method_29177();
         String var18 = class_2960.toString();
         JsonObject.addProperty((String)var10016, var18);
         String var10020 = Á.Ӿ(";\"!\";");
         Integer var19 = Entry.getIntValue();
         JsonObject.addProperty((String)var7, var19);
         JsonArray.add((JsonElement)var10020);
      }

      return var10012;
   }

   public int Շ() {
      return this.Ѐ;
   }

   @Override
   public boolean equals(Object var1) {
      Object var2 = var1;
      int var10002 = 3 & 4;
      boolean var10004 = true;
      return C_0573(var2, (var10002 != 0));
   }

   public int Ȧ() {
      return this.a;
   }

   @Override
   public boolean deserialize(Object var1) {
      Object var2 = var1;
      return ǩ((JsonElement & JsonElement)var2);
   }

   @Override
   public Object serialize() {
      return ArgImpl15();
   }

   @Override
   public String toString() {
      Rusherhack$73 var4 = this;
      RusherhackImpl33.RusherhackImpl10();
      StringJoiner var7 = new StringJoiner(Á.Ӿ("{"));
      Object2IntOpenHashMap var5 = var4.C_050D;
      FastEntrySet var10002 = Object2IntOpenHashMap.object2IntEntrySet();
      ObjectIterator var6 = FastEntrySet.iterator();
      FastEntrySet var3 = var10002;

      label34:
      while (true) {
         ObjectIterator var10003 = Iterator.hasNext();

         class_5321 var8;
         do {
            if (var10003 == false) {
               break label34;
            }

            var10003 = var6;
            Entry var15 = (Entry)Iterator.next();
            var8 = (class_5321)Entry.getKey();
         } while (var3 != false);

         int var16;
         if ((var16 = Entry.getIntValue()) > 0) {
            org.rusherhack.client.GlobalsImpl14.ColorSetting$9(var8);
            class_6880 var10008 = (class_6880)Optional.get();
            int var13 = var16;
            class_1887.method_8179(var10008, var13);
            StringJoiner.add(class_2561.getString());
            if (var3 != false) {
               break;
            }
         }
      }

      Object[] var17;
      Object[] var22;
      class_1792 var24;
      Object var26;
      label23: {
         CommandUtils.$("zhRm\u0004>|kzhRm\u0004>|`\u001f\u0016\u0004>\u0004>|");
         int var10004 = (int)f;
         int var18 = 1;
         var17 = new Object[var10004];
         var18 = true;
         var18 = 2 & 5;
         boolean var21 = true;
         ((Object[])var18)[var4.C_01EA] = (int)class_1792.method_7876();
         int var10009 = 3 >> 1;
         var17[3 >> 1] = var4.C_01EA;
         boolean var23 = true;
         ((Object[])2)[var4.À] = (Object)class_1792.method_7876();
         var26 = true;
         var17[3] = var4.À;
         var22 = 4;
         var26 = true;
         var24 = var4.Rusherhack$160;
         var26 = class_1792.method_7876();
         if (var3 == false) {
            ((Object[])4)[var24] = (Object)var26;
            var22 = var17;
            var24 = 5;
            boolean var10011 = true;
            var26 = var5;
            if (Object2IntOpenHashMap.isEmpty()) {
               String var27 = "";
               break label23;
            }

            String.valueOf(var7);
         }

         var26 = " " + var26;
      }

      var22[var24] = var26;
      Object[] var14 = var17;
      return String.format((String)var17, var14);
   }

   public boolean C_0573(Object var1, boolean var2) {
      int var5 = RusherhackImpl33.Ӆ();
      Object var9 = var1;
      var1 = this;
      Z var21 = (Z)var9;
      if (var5 != 0) {
         if (var9 == var1) {
            int var27 = 4 ^ 5;
            return true ^ true;
         }

         var21 = (Z)var9;
      }

      var21 = var21 instanceof Rusherhack$73;
      if (var5 != 0) {
         if (var22) {
            Rusherhack$73 var17;
            boolean var23 = (var17 = (Rusherhack$73)var9).C_01EA.equals(var1.C_01EA);
            if (var5 != 0) {
               if (var23) {
                  boolean var38 = var17.À.equals(var1.À);
                  if (var5 == 0) {
                     return var38;
                  }

                  label173:
                  if (var38) {
                     Rusherhack$73 var24 = var17;
                     if (var5 != 0) {
                        if (!var17.Rusherhack$160.equals(var1.Rusherhack$160)) {
                           break label173;
                        }

                        var24 = var17;
                     }

                     Object2IntOpenHashMap var19 = var24.C_050D;
                     Object2IntOpenHashMap var20 = var1.C_050D;
                     Object2IntOpenHashMap.isEmpty();
                     Object2IntOpenHashMap var25 = var20;
                     boolean var10003 = Object2IntOpenHashMap.isEmpty();
                     if (var5 != 0) {
                        if (var20 == var10003) {
                           var10003 = Object2IntOpenHashMap.equals(var20);
                           if (var5 == 0) {
                              return (boolean)var19;
                           }

                           if (var10003) {
                              int var30 = 3 & 5;
                              return true & true;
                           }
                        }

                        var25 = false;
                        var10003 = true;
                     }

                     return (boolean)var25;
                  }
               }

               var23 = false;
               boolean var26 = true;
            }

            return var23;
         }

         var22 = var9 instanceof class_1914;
      }

      if (var5 != 0) {
         if (var22) {
            class_1914 var6 = (class_1914)var9;
            class_1799 var7 = class_1914.method_19272();
            class_1799 var8 = class_1914.method_8247();
            class_1799 var10 = class_1914.method_8250();
            boolean var10004 = class_1799.method_31574(var1.C_01EA);
            if (var5 != 0) {
               if (var10004) {
                  boolean var10005 = class_1799.method_31574(var1.À);
                  if (var5 == 0) {
                     return (boolean)var8;
                  }

                  label239:
                  if (var10005) {
                     class_1799 var10006 = class_1799.method_31574(var1.Rusherhack$160);
                     if (var5 != 0) {
                        if (var10006 == false) {
                           break label239;
                        }

                        var10006 = var7;
                        class_1799.method_7947();
                     }

                     if (var5 != 0) {
                        label224:
                        if (var10006 <= var1.a) {
                           class_1914 var10007 = class_1799.method_7947();
                           if (var5 != 0) {
                              if (var10007 > var1.ƈ) {
                                 break label224;
                              }

                              var10007 = var1.Ѐ;
                           }

                           label213:
                           if (var5 != 0) {
                              if (var10007 > 0) {
                                 var10007 = var6;
                                 int var10008 = class_1914.method_8249();
                                 if (var5 == 0) {
                                    break label213;
                                 }

                                 if (var10008 > var1.Ѐ) {
                                    var10008 = 2 & 5;
                                    boolean var10010 = true;
                                    return (var10008 != 0);
                                 }
                              }

                              var10007 = (class_1914)var2;
                           }

                           if (var5 != 0) {
                              if (var10007 == false) {
                                 label260: {
                                    var11 = Module_C1821F.Զ(class_1799.method_58657());
                                    Object2IntOpenHashMap var13 = var1.C_050D;
                                    int var34 = Object2IntOpenHashMap.size();
                                    if (var5 != 0) {
                                       if (var13 != Object2IntOpenHashMap.size()) {
                                          int var35 = 5 >> 3;
                                          boolean var10012 = true;
                                          return (var35 != 0);
                                       }

                                       if (var5 == 0) {
                                          break label260;
                                       }

                                       Object2IntOpenHashMap.equals(var13);
                                    }

                                    if (var34 != 0) {
                                       int var10011 = 2 ^ 3;
                                       return true ^ true;
                                    }
                                 }

                                 Object2IntOpenHashMap.object2IntEntrySet();
                                 ObjectIterator var14 = FastEntrySet.iterator();

                                 label195:
                                 while (Iterator.hasNext()) {
                                    Entry var15 = (Entry)Iterator.next();
                                    class_5321 var18 = (class_5321)Entry.getKey();
                                    var6 = Entry.getIntValue();
                                    Object2IntOpenHashMap var10016 = Object2IntOpenHashMap.containsKey(var18);

                                    do {
                                       if (var5 != 0) {
                                          if (var10016 == 0) {
                                             int var36 = 2 & 5;
                                             boolean var37 = true;
                                             return (var36 != 0);
                                          }

                                          var10016 = var6;
                                       }

                                       if (var5 != 0) {
                                          if (var10016 == 0) {
                                             continue label195;
                                          }

                                          var10016 = var11;
                                          Object2IntOpenHashMap.getInt(var18);
                                       }

                                       if (var10016 == var6) {
                                          continue label195;
                                       }

                                       var10016 = 5 >> 3;
                                       boolean var10018 = true;
                                    } while (var5 == 0);

                                    return (boolean)var10016;
                                 }

                                 boolean var10014 = true;
                                 return true;
                              }

                              var10007 = 3 & 5;
                              int var10009 = 3 & 5;
                           }

                           return (boolean)var10007;
                        }

                        var10006 = false;
                        boolean var32 = true;
                     }

                     return (boolean)var10006;
                  }
               }

               var10004 = false;
               boolean var31 = true;
            }

            return var10004;
         }

         var22 = false;
         boolean var10002 = true;
      }

      return var22;
   }

   public class_1792 JsonSerializableImpl() {
      return this.À;
   }

   public boolean ǩ(JsonElement var1) {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   public class_1792 Ӈ() {
      return this.Rusherhack$160;
   }

   public Rusherhack$73(class_1792 var1, int var2, class_1792 var3, int var4, class_1792 var5, Object2IntOpenHashMap<class_5321<class_1887>> var6, int var7) {
      int var8 = var7;
      Rusherhack$73 var9 = this;
      super();
      var9.C_01EA = var1;
      var9.a = var2;
      var9.À = var3;
      var9.ƈ = var4;
      var9.Rusherhack$160 = var5;
      var9.C_050D = var6;
      var9.Ѐ = var8;
   }

   static {
      long var5 = b ^ 79570566126053L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -4541215661824043656L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var7 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      f = var7;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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
