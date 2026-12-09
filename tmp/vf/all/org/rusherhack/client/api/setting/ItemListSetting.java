package org.rusherhack.client.api.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1792;
import net.minecraft.class_2561;
import net.minecraft.class_5250;
import org.rusherhack.client.api.utils.registry.ItemRegistry;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.local.LocalAccess;

public class ItemListSetting extends ListSetting<class_1792> {
   private static final long a = C_D10D50.a(8663371257332046682L, -8002776011090541930L, MethodHandles.lookup().lookupClass()).a(230250038862444L);
   private static final String[] l;
   private static final String[] m;
   private static final Map n = new HashMap(13);
   private static final Object[] v = new Object[43];
   private static final String[] w = new String[43];

   public String[] getElementAttributes(class_1792 var1) {
      long var2 = a ^ 55825032290891L;
      class_1792 var5 = var1;

      try {
         if (var5 == null) {
            int var11 = 5 >> 2;
            String[] var8 = new String[5 >> 2];
            int var12 = 1;
            var12 = 2 & 5;
            boolean var14 = true;
            short var10003 = 3978;
            long var15 = 2284690689230832296L ^ var2;
            long var16 = -4510773352903100703L;
            var8[var12] = "Item";
            return var8;
         }
      } catch (class_151 var4) {
         long var10001 = -4510646514626475897L;
         throw c(var4);
      }

      int var10002 = 1;
      String[] var7 = new String[1];
      var10002 = (boolean)1;
      var10002 = 3 ^ 3;
      boolean var10004 = true;
      long var10005 = -4510082080872052488L;
      var7[var10002] = this.getElementDisplayName(var1);
      return var7;
   }

   @Override
   public AbstractCommand createAddCommand(AbstractCommand var1) {
      long var2 = a ^ 139566402262984L;
      short var10004 = 5765;
      long var10005 = 8614230064797511208L ^ var2;
      var10005 = -5411320339106517613L;
      String var6 = "Y.\\";
      short var8 = 14699;
      long var10006 = 9105118653581967821L ^ var2;
      var10006 = -5411691081198353566L;
      return new ItemListSetting$1(this, var1, var6, "add");
   }

   public class_1792 parseElement(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/setting/ItemListSetting.a J
      // 03: ldc2_w 1200458014724
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 4838220197674417896
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/setting/ColorSetting.ʚ ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: ldc2_w 4838580052060344172
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: checkcast java/lang/String
      // 21: invokestatic org/rusherhack/client/api/utils/registry/ItemRegistry.getItems (Ljava/lang/String;)[Lnet/minecraft/class_1792;
      // 24: dup
      // 25: astore 0
      // 26: aload 4
      // 28: ifnull 4f
      // 2b: arraylength
      // 2c: ifne 4e
      // 2f: goto 3f
      // 32: ldc2_w 4839616114393762504
      // 35: lload 2
      // 36: pop2
      // 37: pop2
      // 38: checkcast net/minecraft/class_151
      // 3b: invokestatic org/rusherhack/client/api/setting/ItemListSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e: athrow
      // 3f: aconst_null
      // 40: areturn
      // 41: ldc2_w 4839616114393762504
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast net/minecraft/class_151
      // 4a: invokestatic org/rusherhack/client/api/setting/ItemListSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d: athrow
      // 4e: aload 0
      // 4f: bipush 2
      // 50: bipush 5
      // 51: iand
      // 52: bipush 1
      // 53: dup
      // 54: pop2
      // 55: aaload
      // 56: areturn
   }

   public JsonElement serializeElement(class_1792 var1) {
      long var2 = a ^ 76478893874931L;
      long var10003 = -4765360524757251850L;
      return new JsonPrimitive(ItemRegistry.getID(var1));
   }

   @Override
   public AbstractCommand createCommand(AbstractCommand var1) {
      return super.createCommand(var1);
   }

   public String getElementDisplayName(class_1792 var1) {
      long var2 = a ^ 103434021994257L;
      long var10001 = -7188739483865831045L;
      String var10000 = var1.method_7876();
      var10001 = -7188088594947078237L;
      class_5250 var4 = class_2561.method_43471(var10000);
      var10001 = -7188514287396401548L;
      return var4.getString();
   }

   @Override
   public AbstractCommand createRemoveCommand(AbstractCommand param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/setting/ItemListSetting.a J
      // 03: ldc2_w 78646477137482
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: aload 1
      // 0a: astore 0
      // 0b: astore 1
      // 0c: ldc2_w -4221410852663035738
      // 0f: lload 2
      // 10: pop2
      // 11: pop2
      // 12: invokestatic org/rusherhack/client/api/setting/ColorSetting.ʚ ()Ljava/lang/String;
      // 15: new org/rusherhack/client/api/setting/ItemListSetting$2
      // 18: dup
      // 19: aload 1
      // 1a: aload 0
      // 1b: sipush 16252
      // 1e: ldc2_w 6565650130732889690
      // 21: lload 2
      // 22: lxor
      // 23: pop2
      // 24: pop
      // 25: ldc "8]'W<]"
      // 27: ldc2_w -4222940786935407599
      // 2a: lload 2
      // 2b: pop2
      // 2c: pop2
      // 2d: checkcast java/lang/String
      // 30: sipush 29241
      // 33: ldc2_w 6423529589030746904
      // 36: lload 2
      // 37: lxor
      // 38: pop2
      // 39: pop
      // 3a: ldc "Removes an item from the list"
      // 3c: ldc2_w -4222134776757964064
      // 3f: lload 2
      // 40: pop2
      // 41: pop2
      // 42: checkcast java/lang/String
      // 45: invokespecial org/rusherhack/client/api/setting/ItemListSetting$2.<init> (Lorg/rusherhack/client/api/setting/ItemListSetting;Lorg/rusherhack/core/command/AbstractCommand;Ljava/lang/String;Ljava/lang/String;)V
      // 48: dup
      // 49: astore 0
      // 4a: bipush 3
      // 4b: bipush 1
      // 4c: dup
      // 4d: pop2
      // 4e: anewarray 32
      // 51: bipush 1
      // 52: dup
      // 53: pop2
      // 54: dup
      // 55: bipush 3
      // 56: bipush 2
      // 57: ishr
      // 58: bipush 1
      // 59: dup
      // 5a: pop2
      // 5b: sipush 18089
      // 5e: ldc2_w 8505970691635171214
      // 61: lload 2
      // 62: lxor
      // 63: pop2
      // 64: pop
      // 65: ldc "8U"
      // 67: ldc2_w -4222940786935407599
      // 6a: lload 2
      // 6b: pop2
      // 6c: pop2
      // 6d: checkcast java/lang/String
      // 70: pop
      // 71: ldc "remove"
      // 73: aastore
      // 74: dup
      // 75: bipush 5
      // 76: bipush 2
      // 77: ishr
      // 78: dup
      // 79: dup
      // 7a: pop2
      // 7b: sipush 10000
      // 7e: ldc2_w 8330234306417700402
      // 81: lload 2
      // 82: lxor
      // 83: pop2
      // 84: pop
      // 85: ldc "delete"
      // 87: ldc2_w -4222134776757964064
      // 8a: lload 2
      // 8b: pop2
      // 8c: pop2
      // 8d: checkcast java/lang/String
      // 90: pop
      // 91: ldc "rm"
      // 93: aastore
      // 94: dup
      // 95: bipush 2
      // 96: bipush 1
      // 97: dup
      // 98: pop2
      // 99: sipush 19154
      // 9c: ldc2_w 9008676175484175346
      // 9f: lload 2
      // a0: lxor
      // a1: pop2
      // a2: pop
      // a3: ldc "\\/T"
      // a5: ldc2_w -4222940786935407599
      // a8: lload 2
      // a9: pop2
      // aa: pop2
      // ab: checkcast java/lang/String
      // ae: pop
      // af: ldc "del"
      // b1: aastore
      // b2: ldc2_w -4221613708513935187
      // b5: lload 2
      // b6: invokedynamic V (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/setting/ItemListSetting.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: astore 4
      // bd: aload 0
      // be: aload 4
      // c0: ifnonnull fa
      // c3: ldc2_w -4221839228212502253
      // c6: lload 2
      // c7: pop2
      // c8: pop2
      // c9: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // cc: ifeq f0
      // cf: goto df
      // d2: ldc2_w -4222261375638385530
      // d5: lload 2
      // d6: pop2
      // d7: pop2
      // d8: checkcast net/minecraft/class_151
      // db: invokestatic org/rusherhack/client/api/setting/ItemListSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // de: athrow
      // df: bipush 0
      // e0: goto f1
      // e3: ldc2_w -4222261375638385530
      // e6: lload 2
      // e7: pop2
      // e8: pop2
      // e9: checkcast net/minecraft/class_151
      // ec: invokestatic org/rusherhack/client/api/setting/ItemListSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ef: athrow
      // f0: bipush 1
      // f1: ldc2_w -4222660711905795492
      // f4: lload 2
      // f5: pop2
      // f6: pop2
      // f7: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // fa: areturn
   }

   public class_1792 deserializeElement(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/setting/ItemListSetting.a J
      // 03: ldc2_w 94091977613379
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 244209393354784431
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/setting/ColorSetting.ʚ ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: astore 5
      // 16: aload 1
      // 17: aload 4
      // 19: ifnull 43
      // 1c: instanceof com/google/gson/JsonPrimitive
      // 1f: ifeq 54
      // 22: goto 32
      // 25: ldc2_w 247295223469378191
      // 28: lload 2
      // 29: pop2
      // 2a: pop2
      // 2b: checkcast net/minecraft/class_151
      // 2e: invokestatic org/rusherhack/client/api/setting/ItemListSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 31: athrow
      // 32: aload 1
      // 33: goto 43
      // 36: ldc2_w 247295223469378191
      // 39: lload 2
      // 3a: pop2
      // 3b: pop2
      // 3c: checkcast net/minecraft/class_151
      // 3f: invokestatic org/rusherhack/client/api/setting/ItemListSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 42: athrow
      // 43: checkcast com/google/gson/JsonPrimitive
      // 46: dup
      // 47: astore 0
      // 48: ldc2_w 243727943847809397
      // 4b: lload 2
      // 4c: pop2
      // 4d: pop2
      // 4e: invokevirtual com/google/gson/JsonPrimitive.isString ()Z
      // 51: ifne 63
      // 54: aconst_null
      // 55: areturn
      // 56: ldc2_w 247295223469378191
      // 59: lload 2
      // 5a: pop2
      // 5b: pop2
      // 5c: checkcast net/minecraft/class_151
      // 5f: invokestatic org/rusherhack/client/api/setting/ItemListSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 62: athrow
      // 63: aload 5
      // 65: aload 0
      // 66: ldc2_w 247697259963834405
      // 69: lload 2
      // 6a: pop2
      // 6b: pop2
      // 6c: invokevirtual com/google/gson/JsonPrimitive.getAsString ()Ljava/lang/String;
      // 6f: ldc2_w 243637238960352394
      // 72: lload 2
      // 73: pop2
      // 74: pop2
      // 75: checkcast java/lang/String
      // 78: invokevirtual org/rusherhack/client/api/setting/ItemListSetting.parseElement (Ljava/lang/String;)Lnet/minecraft/class_1792;
      // 7b: areturn
   }

   @Override
   public Collection<class_1792> getPossibleElements() {
      long var1 = a ^ 98963609774376L;
      long var10000 = -8501484054733168592L;
      long var10001 = -8499602999335252115L;
      return ItemRegistry.ITEMS.values();
   }

   public ItemListSetting(String var1, String var2, class_1792... var3) {
      super(var1, var2, new HashSet<>(List.of(var3)));
   }

   public ItemListSetting(String var1, class_1792... var2) {
      super(var1, "", new HashSet<>(List.of(var2)));
   }

   @Override
   public AbstractCommand createListCommand(AbstractCommand var1) {
      long var2 = a ^ 131105435845668L;
      short var10004 = 5752;
      long var10005 = 3880480076387695923L ^ var2;
      var10005 = 7424683646214148238L;
      String var6 = "list";
      short var8 = 32314;
      long var10006 = 7694787981291410810L ^ var2;
      var10006 = 7425073492314259071L;
      return new ItemListSetting$3(this, var1, var6, "List the items in the list");
   }

   public ItemListSetting(String var1, String var2, boolean var3, class_1792... var4) {
      super(var1, var2, var3, new HashSet<>(List.of(var4)));
   }

   static {
      c();
      long var0 = a ^ 38652863726098L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[10];
      int var7 = 0;
      String var6 = "E\u0000'É«ãOÌ´®\"\t<Ì1t\u0010\u0001íl\u0010dO\u0001A\u0092?£9Ý:¹î8\u008d\u001a\u001f\"Àâ\t\u009ftõpà\u0012\u0093\u0016eqå«\u0005¬W¨\u00959&¢y\u0081\u001bDL\u0084\u009c×PÑÅ·M.F2F2\u0090\u0087\u0005l¨©3²Ã\u008e:\u0010Ðgq\u001dÄË2 Û´*\u0001\u008aR~©\u0010\u000f£Àk\u0018\u0012îÿ¿9o\u001d\u0098:#\u0095\u00107\u001a\u009b·nMÚO\u009d^±\\\u0084J÷¸\u0010î!ïÍ\u0080Û\u0087\u0002ñ\u0096\u0088\u001a\u0082Øfg8\u0085äÜáùNPé9Ký\u0091¨¬):«<\u0006\u0007?`ÐÒ\u001dÒH4L\fÍ¸\u0019â²e)¬n¬Ýy\u0001ü`\b&7\u0094æ©Ë\u0091(¦ä";
      int var8 = "E\u0000'É«ãOÌ´®\"\t<Ì1t\u0010\u0001íl\u0010dO\u0001A\u0092?£9Ý:¹î8\u008d\u001a\u001f\"Àâ\t\u009ftõpà\u0012\u0093\u0016eqå«\u0005¬W¨\u00959&¢y\u0081\u001bDL\u0084\u009c×PÑÅ·M.F2F2\u0090\u0087\u0005l¨©3²Ã\u008e:\u0010Ðgq\u001dÄË2 Û´*\u0001\u008aR~©\u0010\u000f£Àk\u0018\u0012îÿ¿9o\u001d\u0098:#\u0095\u00107\u001a\u009b·nMÚO\u009d^±\\\u0084J÷¸\u0010î!ïÍ\u0080Û\u0087\u0002ñ\u0096\u0088\u001a\u0082Øfg8\u0085äÜáùNPé9Ký\u0091¨¬):«<\u0006\u0007?`ÐÒ\u001dÒH4L\fÍ¸\u0019â²e)¬n¬Ýy\u0001ü`\b&7\u0094æ©Ë\u0091(¦ä"
         .length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = c(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     l = var9;
                     m = new String[10];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "Èy($r7\u009c«T9Smæ\u008b\u00823v\u0015í\u000fÎè&e»»\u001b\u009d\u0097Ì?\u0007\u0018\u00977Í-íw\u0016@A»ðE\"XÍê\u0014ÓOØ½Ü\u009f\u0010\u0093\"8M|!ý\u0096ïÆ\n\u0002O¤)¿";
                  var8 = "Èy($r7\u009c«T9Smæ\u008b\u00823v\u0015í\u000fÎè&e»»\u001b\u009d\u0097Ì?\u0007\u0018\u00977Í-íw\u0016@A»ðE\"XÍê\u0014ÓOØ½Ü\u009f\u0010\u0093\"8M|!ý\u0096ïÆ\n\u0002O¤)¿"
                     .length();
                  var5 = '8';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static class_151 c(class_151 var0) {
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
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 19529;
      if (m[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])n.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/api/setting/ItemListSetting", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = l[var5].getBytes("ISO-8859-1");
         m[var5] = c(((Cipher)var4[0]).doFinal(var9));
      }

      return m[var5];
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/setting/ItemListSetting" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (w[var4] != null) {
         return var4;
      } else {
         Object var5 = v[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 4;
               case 1 -> 11;
               case 2 -> 45;
               case 3 -> 51;
               case 4 -> 41;
               case 5 -> 17;
               case 6 -> 18;
               case 7 -> 31;
               case 8 -> 48;
               case 9 -> 0;
               case 10 -> 7;
               case 11 -> 2;
               case 12 -> 23;
               case 13 -> 59;
               case 14 -> 50;
               case 15 -> 36;
               case 16 -> 22;
               case 17 -> 8;
               case 18 -> 58;
               case 19 -> 14;
               case 20 -> 57;
               case 21 -> 28;
               case 22 -> 33;
               case 23 -> 15;
               case 24 -> 63;
               case 25 -> 9;
               case 26 -> 60;
               case 27 -> 20;
               case 28 -> 3;
               case 29 -> 13;
               case 30 -> 47;
               case 31 -> 6;
               case 32 -> 52;
               case 33 -> 34;
               case 34 -> 62;
               case 35 -> 40;
               case 36 -> 27;
               case 37 -> 24;
               case 38 -> 1;
               case 39 -> 16;
               case 40 -> 21;
               case 41 -> 25;
               case 42 -> 35;
               case 43 -> 26;
               case 44 -> 46;
               case 45 -> 38;
               case 46 -> 39;
               case 47 -> 43;
               case 48 -> 61;
               case 49 -> 37;
               case 50 -> 53;
               case 51 -> 30;
               case 52 -> 56;
               case 53 -> 19;
               case 54 -> 54;
               case 55 -> 12;
               case 56 -> 29;
               case 57 -> 44;
               case 58 -> 49;
               case 59 -> 55;
               case 60 -> 42;
               case 61 -> 32;
               case 62 -> 5;
               default -> 10;
            };
            int[] var7 = new int[6];

            for (int var8 = 0; var8 < 6; var8++) {
               int var9 = 7 * (5 - var8);
               int var10 = (int)(var0 >>> var9 & 127L);
               var10 -= var6;
               if (var10 < 0) {
                  var10 += 128;
               }

               var7[var8] = var10;
            }

            char[] var13 = ((String)var5).toCharArray();

            for (int var14 = 0; var14 < var13.length; var14++) {
               int var16 = var7[var14 % var7.length];
               if (var16 == 0) {
                  break;
               }

               var13[var14] = (char)(var13[var14] ^ var16);
            }

            w[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      v[0] = "J+9%\t:V1;y\u0013.F2ph\u0017&@7*%\u001a?Lw-n\u000f;L79%2;@4\u0012b\b;v<*\u007f\u0012!B";
      v[1] = "R\u000bMyuBR\u000bZ%yMH@Z;yXO1\b`!\u0019";
      v[2] = "\u0018(\u0006$!jm\b\r+0%\u0010\u0010\u001e,9lx";
      v[3] = "&Up4\u0007\u0005:Orh\u001d\u0011*L9y\u001a\u0002,\tbn\u001c\u001c:\tDn\u0007\u0019'@Bn\u001c\u001c:";
      v[4] = ".M@`r\u0017%BQ/\u000f\u000f6EXf";
      v[5] = "G\u001aaRkh[\u0000c\u000eq|K\u0003(\u001fvoMFs\bpq[FR\u0015txZ";
      v[6] = ":uP)x\t&oRub\u001d6l\u0019df\u00150iC)k\f<)Db~\b<iP)I\u00139hETo\b!nY`";
      v[7] = "H,j{\u0002dD$k0KlX,i{/xD-W'\ffB7n#\u0000";
      v[8] = boolean.class;
      w[8] = "java/lang/Boolean";
      v[9] = "3bG({G3bPtwH))Pjw].X\u00023'";
      v[10] = "\u0005s5RGX\t{4\u0019\u000eP\u0015s6RjD\tr\u001d\u0010EZ\u0003r,";
      v[11] = "S8\u001d\u0007\u0005 O\"\u001f[\u001f4_!TJ\u0018'Yd\tL\u0003!U$\u001d\u0007$0H>\u0013G\u0010";
      v[12] = ",f\u001d%tm0|\u001fyny \u007fThij&:\u0019dku\"z\u001e%Gz0`\bjel\u0000{\u0017fgv'";
      v[13] = "x}]\u0005\nl\r]V\n\u001b#pEE\r\u0012j\u0018";
      v[14] = void.class;
      w[14] = "java/lang/Void";
      v[15] = "\u0018o\u007f(z!\u0006geg\u00195\u0002";
      v[16] = "I\n\u0001+\"\\W\u0002\u001bdOFO\u0007\u0012)x@L\u0005";
      v[17] = "Qz*\u0017A8M`(K[,]ccZ_$[f9\u0017R=W&8MZ!M&?\\T$M|?@\u001d\u0004Jm kV*W{9KJ";
      v[18] = "SWW\u0014a7SW@Hm8I\u001c@Vm-Nm\u0016\b9n";
      v[19] = "'W\u0012@Dn'W\u0005\u001cHa=\u001c\u0005\u0002Ht:mT[\u001f6";
      v[20] = "LY\u001fSL\u0003z|\u001fS[_vs\u0005\u0018[Avf\u0002i\t\u001a.'J";
      v[21] = "H\u0004Q@pkC\u000b@\u000f\u0011eH\u0000DU";
      v[22] = "\\8dN\u0018\u0016_>s'\u0012\u0002K4wF\u0017\u000bQ+`j\u001a\u0002U4k[~PR7a\u0018\u0000\u0001@\"p'GP\n4qYG\u001e\u000ef\r";
      v[23] = "\u0016Ay~$gP\u001d`rNʎ*\u0017nq/lKHn)+\u001c";
      v[24] = "VT;\u0019\u00169^C-\u0007w#V]?\u001a\f]U\t>\u000f\f Q\u00020Ow";
      v[25] = "Z\u0003;`C\u0015\u001f\u001a n:εeD{'W\u0013\u0004\u001f7y\nn";
      v[26] = "tWl\t\u0017N}\u000bn\u000fxF(_]\u0016\u0019F?^orI\u0015/Hs\u001e\bF8C\u0014C\u0007I#Qi\u0019@Dz3";
      v[27] = "$|5!\u001b\t'z\"H\u0012\u001d4P8%\u0018\u001d.a\u0010)\u0006\b,t-\u000e\u0014\u0015%\u001dewG\u001d4ce9COH&0,\u001c\u0000)y0t\u0018p";
      v[28] = "7W?h\u0001E1F tgC0V\u0011x\nI&*kh\u0003M-K4h[I]G0`\n\u001dePlz\\,";
      v[29] = "(+?;B[+-(R_O>+?6EP)\u00072?AO\"6Vk\u001b\u0018)6(kU\u001c{Ji0JN{48\"__D";
      v[30] = "AB)}\u001d\u0002\u0005];sv\u0004\u0006g+j\u0017\u0003\u0012<i.N\b\u0000]2b\u0010U}";
      v[31] = "Jb\"7L^Id5^RN\\x&\u0013NJCn-\"*\u001cJg*.KCJ?.^\u0013\u0018\u001cn7 \u0013V\u0018<K";
      v[32] = "\u0000\u007f>-\u001c;\u00001:\u007f` T<d'\f\u0012\u0006p;~`~U$e0\u0001!U|a@";
      v[33] = "34;\u000b^\u00075%$\u00178\u000145\u0015+8Wfs9\u001bFW(wkg\u0003\u0002=($\u0006\\\u0002e,T";
      v[34] = "0Y)09\u0004mC'wAM\n\u0005)/ \u0011kZ)w$a1R!*1\u0000nRy.A";
      v[35] = ",4`:8]/2wS5$~%2j1\u00142o8<^\u001a0n0<nVzdfS";
      v[36] = "IPs\frR\\Rn\u001b\rFOIW\u001ewHDZ\fYaMCEm\u0006a\u0015G5";
      v[37] = "iaV\u0002\\a,xM\f%ǾV&\u0016EHg7}Z\u001b\u0015\u001aggN\u001aGg= CC%";
      v[38] = "\nU%ZOFNJ7T$N[W\u0012L\u007f]LJ=X$\u001aZO:GEEZ\u0017>7";
      v[39] = "*|\u001b?Z|,m\u0004#<T\u001cL1\b<|-x\u001a2Xt:n\u0004";
      v[40] = "8[\u000bO\u0015w;]\u001c&\u001cc(w\u0006K\u0016c2F+Z\u000ft5P\u001fZ\u001euT\u0003]\u001c\u001er*\u0003\u0013\u0018L\u000ee\u0000\t]\u0014b$S\u001eVs";
      v[41] = "\u0016K&r#'J\u000esr\u0019y-\u000e!kx%LQ!3|U\u0016Y)ni4IYqj\u0019";
      v[42] = "GF%I@6GPgS/jF\\}OCX\u0017\u001b!\u0017\u0016\u000f\u0010LyI_nOL!M/dN_sWTqLBd(";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = v[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(w[var4]);
            v[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = f(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = v[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = w[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               v[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     v[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals("java.lang.Object")) {
               StringBuffer var19 = new StringBuffer();
               var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = j(1536563851539860L, 0L);
            }
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = f(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = v[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = w[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         int var11 = -1;
         int var12 = var9;

         do {
            var11++;
            var12++;
         } while ((var12 = var6.indexOf(8, var12)) > -1);

         int var13;
         Class[] var14 = new Class[var13 = var11 - 1];
         Class var15 = null;
         var12 = var9 + 1;

         for (int var16 = 0; var16 < var11; var16++) {
            int var17 = var6.indexOf(8, var12);
            var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = e(var23, var10, var15, var13, var14);
            if (var26 != null) {
               v[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(1536563851539860L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = f(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     v[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals("java.lang.Object")) {
               StringBuffer var28 = new StringBuffer();
               var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append(", ");
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(1536563851539860L, 0L);
            }
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'o' && var8 != 'v' && var8 != 'Z' && var8 != 'S') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'V') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'y') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'o') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'v') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Z') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite g(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/setting/ItemListSetting" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
