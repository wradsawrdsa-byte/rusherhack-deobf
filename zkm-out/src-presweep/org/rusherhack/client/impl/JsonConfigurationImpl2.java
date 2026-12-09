package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.core.serialize.JsonSerializable;

public final class JsonConfigurationImpl2 extends JsonConfiguration implements JsonSerializable {
   private final HashMap<String, JsonSerializable> Module_425F2B;
   private static final long c = 27205815644898L;
   private static final Map l = new HashMap(13);
   private static final long m;

   public HashMap<String, JsonSerializable> ListItemContent$6() {
      return this.Module_425F2B;
   }

   public boolean C_0401(IReferenceable var1) {
      boolean var4 = ConfigManagerImpl.Module_BE0AEA();
      if (var1 instanceof JsonSerializable var5) {
         HashMap.put(IReferenceable.getReferenceKey(), var5);
         int var10004 = 5 >> 2;
         return (5 >> 2 != 0);
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   public boolean ResizeableHudElementImpl(IReferenceable var1) {
      boolean var4 = ConfigManagerImpl.Ë();
      IReferenceable var5 = var1;
      JsonConfigurationImpl2 var6 = this;
      boolean var7 = var5 instanceof JsonSerializable;
      if (var4) {
         if (var7) {
            HashMap var8 = HashMap.containsKey(IReferenceable.getReferenceKey());
            if (var4) {
               if (var8 == false) {
                  int var9 = 3 >> 2;
                  boolean var10004 = true;
                  return (var9 != 0);
               }

               var8 = var6.Module_425F2B;
               HashMap.remove(IReferenceable.getReferenceKey());
               int var10006 = 2 ^ 3;
            }

            return (boolean)var8;
         }

         var7 = false;
         boolean var10002 = true;
      }

      return var7;
   }

   @Override
   public Object serialize() {
      return C_020D();
   }

   public JsonConfigurationImpl2() {
      ConfigManagerImpl.Module_BE0AEA();
      int var10002 = (int)m;
      super(
         org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("\u007f\u0019w\u0017y\u00195\u0016w\u001b~\u001c\u007f"),
         RusherHackAPI.getConfigPath().resolve(SubscriberBase.$(" $(*&$i\"4')")).toFile()
      );
      this.Module_425F2B = new HashMap<>();
      boolean var10004 = true;
      int var8 = var10002;
      this.loadPriority = var8;
   }

   public boolean friendCommand(JsonElement var1) {
      boolean var4 = ConfigManagerImpl.Module_BE0AEA();
      boolean var10000 = var1 instanceof JsonArray;
      if (!var4) {
         if (var10000) {
            JsonArray var18 = (JsonArray)var1;
            HashMap.clear();
            Iterator var21 = JsonArray.iterator();

            label77:
            while (Iterator.hasNext()) {
               Object var10004 = Iterator.next();

               label75:
               while (true) {
                  JsonElement var19;
                  JsonElement var23 = var19 = (JsonElement)var10004;
                  if (!var4) {
                     if (!(var23 instanceof JsonObject)) {
                        break;
                     }

                     var23 = var19;
                  }

                  var10004 = (JsonObject & JsonElement)var23;
                  JsonObject.entrySet();
                  Iterator var20 = Set.iterator();

                  while (true) {
                     String var6;
                     IReferenceable var10011;
                     while (true) {
                        if (!Iterator.hasNext()) {
                           continue label77;
                        }

                        Entry var7 = (Entry)Iterator.next();
                        var6 = (String)Entry.getKey();
                        org.rusherhack.client.RusherhackImpl49.TextHudElementImpl9();
                        IReferenceable var8;
                        var10011 = var8 = Ȝ.get(var6);
                        if (var4 || var4) {
                           continue label75;
                        }

                        if (!var4) {
                           if (var10011 == null) {
                              String var28 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56(
                                 "3y\u001ct\u0010|Ul\u001a8\u0013q\u001b|UcEeUq\u001b8\u0007}\u0012q\u0006l\u0007a"
                              );
                              int var32 = 3 & 5;
                              Object[] var29 = new Object[3 & 5];
                              int var33 = 1;
                              var33 = 5 >> 3;
                              boolean var35 = true;
                              var29[var33] = var6;
                              Object[] var14 = var29;
                              ILog.warn(var28, var14);
                              continue;
                           }

                           var10011 = var8;
                        }

                        if (var4) {
                           break;
                        }

                        if (var10011 instanceof JsonSerializable) {
                           var10011 = var8;
                           break;
                        }

                        String var10012 = SubscriberBase.$("\u0001'2&#h,->h<x:h.&g:\"/.;3:>dg*2<g!3h.;g&(<g;\":.)+!=)%$\"");
                        int var10015 = 3 >> 1;
                        Object[] var10013 = new Object[3 >> 1];
                        int var30 = 1;
                        var30 = 3 >> 2;
                        boolean var10017 = true;
                        var10013[var30] = var6;
                        Object[] var15 = var10013;
                        ILog.warn(var10012, var15);
                     }

                     JsonSerializable var9 = (JsonSerializable)var10011;

                     try {
                        ISerializable.deserialize((JsonElement)Entry.getValue());
                        HashMap.put(var6, var9);
                     } catch (Throwable var17) {
                        String var10001 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56(
                           "^\u0014q\u0019}\u00118\u0001wUt\u001ay\u00118\u000e(\b8\u0013j\u001auU\u007f\u0019w\u0017y\u00198\u0016w\u001b~\u001c\u007f"
                        );
                        boolean var24 = true;
                        Object[] var22 = new Object[2];
                        boolean var25 = true;
                        int var26 = 2 & 5;
                        int var10006 = 1;
                        var22[var26] = var6;
                        var10004 = 3 >> 1;
                        var10006 = 3 >> 1;
                        var22[3 >> 1] = var17;
                        Object[] var16 = var22;
                        ILog.error(var10001, var16);
                        if (var4) {
                           break label77;
                        }
                     }
                  }
               }
            }

            boolean var10005 = true;
            return true;
         }

         var10000 = false;
         boolean var10002 = true;
      }

      return var10000;
   }

   public JsonElement C_020D() {
      JsonArray var3 = new JsonArray();
      HashMap.entrySet();
      Iterator var4 = Set.iterator();

      while (Iterator.hasNext()) {
         Entry var12 = (Entry)Iterator.next();
         JsonObject var6 = new JsonObject();
         String var10006 = (String)Entry.getKey();
         JsonSerializable var10008 = (JsonSerializable)Entry.getValue();
         JsonElement var11 = (JsonElement)ISerializable.serialize();
         JsonObject.add((String)var10008, var11);
         JsonArray.add((JsonElement)var6);
      }

      return var3;
   }

   @Override
   public boolean deserialize(Object var1) {
      Object var2 = var1;
      return friendCommand((JsonElement & JsonElement)var2);
   }

   static {
      long var5 = c ^ 140723373084523L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 5876916106809422159L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var7 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      m = var7;
   }

   private static Throwable b(Throwable var0) {
      return var0;
   }

   private static String c(byte[] var0) {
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
