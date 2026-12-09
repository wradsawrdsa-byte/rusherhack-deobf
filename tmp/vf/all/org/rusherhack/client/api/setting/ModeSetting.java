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
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.setting.OptionSetting;
import org.rusherhack.local.LocalAccess;

public final class ModeSetting<T extends INamed> extends OptionSetting<T> {
   private static final long a = C_D10D50.a(-1057701378175634160L, -449111205330023408L, MethodHandles.lookup().lookupClass()).a(54717793867989L);
   private static final String[] c;
   private static final String[] h;
   private static final Map i = new HashMap(13);
   private static final Object[] l = new Object[45];
   private static final String[] m = new String[45];

   @Override
   public boolean deserializeValue(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/setting/ModeSetting.a J
      // 03: ldc2_w 24805288636706
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2386945269523119772
      // 0b: lload 2
      // 0c: invokedynamic ñ (JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/setting/ModeSetting.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: ldc2_w 2390887352280418835
      // 1b: lload 2
      // 1c: invokedynamic ä (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/setting/ModeSetting.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: aload 4
      // 23: ifnull 7c
      // 26: ifeq 6b
      // 29: goto 36
      // 2c: ldc2_w 2386985752127308964
      // 2f: lload 2
      // 30: invokedynamic ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/setting/ModeSetting.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: ldc2_w 2390941748067040281
      // 3a: lload 2
      // 3b: invokedynamic ä (Ljava/lang/Object;JJ)Lcom/google/gson/JsonPrimitive; bsm=org/rusherhack/client/api/setting/ModeSetting.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: ldc2_w 2390998541539965208
      // 43: lload 2
      // 44: invokedynamic ä (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/setting/ModeSetting.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: aload 4
      // 4b: ifnull 7c
      // 4e: goto 5b
      // 51: ldc2_w 2386985752127308964
      // 54: lload 2
      // 55: invokedynamic ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/setting/ModeSetting.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: ifne 7d
      // 5e: goto 6b
      // 61: ldc2_w 2386985752127308964
      // 64: lload 2
      // 65: invokedynamic ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/setting/ModeSetting.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: bipush 0
      // 6c: bipush 1
      // 6d: dup
      // 6e: pop2
      // 6f: goto 7c
      // 72: ldc2_w 2386985752127308964
      // 75: lload 2
      // 76: invokedynamic ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/setting/ModeSetting.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: ireturn
      // 7d: aload 1
      // 7e: aload 0
      // 7f: ldc2_w 2390319890409699444
      // 82: lload 2
      // 83: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/setting/ModeSetting.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: bipush 3
      // 89: bipush 1
      // 8a: ishr
      // 8b: dup
      // 8c: dup
      // 8d: pop2
      // 8e: ldc2_w 2391397953205096286
      // 91: lload 2
      // 92: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;ZJJ)Lorg/rusherhack/core/interfaces/INamed; bsm=org/rusherhack/client/api/setting/ModeSetting.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: ifnull ab
      // 9a: bipush 4
      // 9b: bipush 5
      // 9c: ixor
      // 9d: dup
      // 9e: dup
      // 9f: pop2
      // a0: ireturn
      // a1: ldc2_w 2386985752127308964
      // a4: lload 2
      // a5: invokedynamic ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/setting/ModeSetting.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: athrow
      // ab: bipush 0
      // ac: bipush 1
      // ad: dup
      // ae: pop2
      // af: ireturn
   }

   @Override
   public String getDisplayValue() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/setting/ModeSetting.a J
      // 03: ldc2_w 23358874422504
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 6695200778916332374
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/setting/ColorSetting.ʚ ()Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: astore 4
      // 15: aload 4
      // 17: ldc2_w 6693797591791681425
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 20: checkcast org/rusherhack/core/interfaces/INamed
      // 23: dup
      // 24: astore 0
      // 25: aload 3
      // 26: ifnull 63
      // 29: ifnonnull 62
      // 2c: goto 3c
      // 2f: ldc2_w 6695240026482342254
      // 32: lload 1
      // 33: pop2
      // 34: pop2
      // 35: checkcast net/minecraft/class_151
      // 38: invokestatic org/rusherhack/client/api/setting/ModeSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b: athrow
      // 3c: sipush 15556
      // 3f: ldc2_w 4888310839595055726
      // 42: lload 1
      // 43: lxor
      // 44: pop2
      // 45: pop
      // 46: ldc "<enc:591e27f1>"
      // 48: ldc2_w 6694124371797560841
      // 4b: lload 1
      // 4c: pop2
      // 4d: pop2
      // 4e: checkcast java/lang/String
      // 51: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 54: areturn
      // 55: ldc2_w 6695240026482342254
      // 58: lload 1
      // 59: pop2
      // 5a: pop2
      // 5b: checkcast net/minecraft/class_151
      // 5e: invokestatic org/rusherhack/client/api/setting/ModeSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 61: athrow
      // 62: aload 0
      // 63: ldc2_w 6694288786299031161
      // 66: lload 1
      // 67: pop2
      // 68: pop2
      // 69: invokeinterface org/rusherhack/core/interfaces/INamed.getDisplayName ()Ljava/lang/String; 1
      // 6e: areturn
   }

   public ModeSetting<T> setVisibility(BooleanSupplier var1) {
      return (ModeSetting<T>)super.setVisibility(var1);
   }

   public ModeSetting<T> setHidden(boolean var1) {
      return (ModeSetting<T>)super.setHidden(var1);
   }

   public ModeSetting(String var1, T var2, T... var3) {
      super(var1, (T)var2, (T[])var3);
   }

   public T parseValue(String param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/setting/ModeSetting.a J
      // 003: ldc2_w 76234231591016
      // 006: lxor
      // 007: lstore 3
      // 008: aload 0
      // 009: astore 7
      // 00b: ldc2_w -2275881550424260650
      // 00e: lload 3
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/api/setting/ColorSetting.ʚ ()Ljava/lang/String;
      // 014: aload 7
      // 016: ldc2_w -2275623227974698719
      // 019: lload 3
      // 01a: pop2
      // 01b: pop2
      // 01c: getfield org/rusherhack/core/setting/OptionSetting.options Ljava/util/ArrayList;
      // 01f: ldc2_w -2275571425161099687
      // 022: lload 3
      // 023: pop2
      // 024: pop2
      // 025: invokevirtual java/util/ArrayList.iterator ()Ljava/util/Iterator;
      // 028: astore 6
      // 02a: astore 5
      // 02c: aload 6
      // 02e: ldc2_w -2275707799773776345
      // 031: lload 3
      // 032: pop2
      // 033: pop2
      // 034: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 039: ifeq 10a
      // 03c: aload 6
      // 03e: ldc2_w -2277137285346215435
      // 041: lload 3
      // 042: pop2
      // 043: pop2
      // 044: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 049: checkcast org/rusherhack/core/interfaces/INamed
      // 04c: dup
      // 04d: astore 0
      // 04e: aload 5
      // 050: ifnull 079
      // 053: ifnonnull 078
      // 056: goto 066
      // 059: ldc2_w -2275983297943812626
      // 05c: lload 3
      // 05d: pop2
      // 05e: pop2
      // 05f: checkcast net/minecraft/class_151
      // 062: invokestatic org/rusherhack/client/api/setting/ModeSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 065: athrow
      // 066: aload 6
      // 068: goto 02e
      // 06b: ldc2_w -2275983297943812626
      // 06e: lload 3
      // 06f: pop2
      // 070: pop2
      // 071: checkcast net/minecraft/class_151
      // 074: invokestatic org/rusherhack/client/api/setting/ModeSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 077: athrow
      // 078: aload 0
      // 079: ldc2_w -2276115943328795241
      // 07c: lload 3
      // 07d: pop2
      // 07e: pop2
      // 07f: invokeinterface org/rusherhack/core/interfaces/INamed.getAliases ()[Ljava/lang/String; 1
      // 084: dup
      // 085: astore 8
      // 087: arraylength
      // 088: istore 9
      // 08a: bipush 2
      // 08b: bipush 5
      // 08c: iand
      // 08d: bipush 1
      // 08e: dup
      // 08f: pop2
      // 090: dup
      // 091: istore 10
      // 093: iload 9
      // 095: if_icmpge 02c
      // 098: aload 8
      // 09a: iload 10
      // 09c: aaload
      // 09d: astore 11
      // 09f: aload 1
      // 0a0: aload 11
      // 0a2: ldc2_w -2277383044792261297
      // 0a5: lload 3
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: checkcast java/lang/String
      // 0ab: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 0ae: aload 5
      // 0b0: ifnull 039
      // 0b3: aload 5
      // 0b5: ifnull 039
      // 0b8: aload 5
      // 0ba: ifnull 107
      // 0bd: ifeq 102
      // 0c0: goto 0d0
      // 0c3: ldc2_w -2275983297943812626
      // 0c6: lload 3
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: checkcast net/minecraft/class_151
      // 0cc: invokestatic org/rusherhack/client/api/setting/ModeSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cf: athrow
      // 0d0: iload 2
      // 0d1: ifeq 100
      // 0d4: goto 0e4
      // 0d7: ldc2_w -2275983297943812626
      // 0da: lload 3
      // 0db: pop2
      // 0dc: pop2
      // 0dd: checkcast net/minecraft/class_151
      // 0e0: invokestatic org/rusherhack/client/api/setting/ModeSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e3: athrow
      // 0e4: aload 7
      // 0e6: aload 0
      // 0e7: ldc2_w -2275760872183460646
      // 0ea: lload 3
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: invokevirtual org/rusherhack/core/setting/Setting.setValue (Ljava/lang/Object;)V
      // 0f0: goto 100
      // 0f3: ldc2_w -2275983297943812626
      // 0f6: lload 3
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: checkcast net/minecraft/class_151
      // 0fc: invokestatic org/rusherhack/client/api/setting/ModeSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ff: athrow
      // 100: aload 0
      // 101: areturn
      // 102: iinc 10 1
      // 105: iload 10
      // 107: goto 093
      // 10a: aconst_null
      // 10b: areturn
   }

   public ModeSetting<T> setDescription(String var1) {
      return (ModeSetting<T>)super.setDescription(var1);
   }

   public ModeSetting(String var1, String var2, T var3, T... var4) {
      super(var1, var2, (T)var3, (T[])var4);
   }

   @Override
   public JsonElement serializeValue() {
      long var1 = a ^ 59161331162973L;
      long var10001 = 1103387964380212260L;
      INamed var5 = this.getValue();

      JsonPrimitive var10000;
      String var10002;
      label17: {
         try {
            var10000 = new JsonPrimitive;
            var7 = var10000;
            if (var5 == null) {
               short var8 = 20261;
               long var9 = 3514716165108734523L ^ var1;
               var9 = 1104404654699213932L;
               var10002 = "null";
               break label17;
            }
         } catch (class_151 var4) {
            var10001 = 1107715792486378203L;
            throw c(var4);
         }

         long var10003 = 1106773947351572102L;
         var10002 = var5.getName();
      }

      var7./* $VF: Unable to resugar constructor */<init>(var10002);
      return var10000;
   }

   public ModeSetting<T> setShouldSerialize(boolean var1) {
      return (ModeSetting<T>)super.setShouldSerialize(var1);
   }

   public ModeSetting<T> onChange(Runnable var1) {
      return (ModeSetting<T>)super.onChange(var1);
   }

   public ModeSetting<T> onChange(Consumer<T> var1) {
      return (ModeSetting<T>)super.onChange(var1);
   }

   static {
      c();
      long var0 = a ^ 92852275175427L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "¾\u0097K\u000e\u009bY\u0099\u0000O}\r\u0015m\u009e=t\u0010R¯syÈ%\u009a\"ß¹â\u0092LE\u0081p";
      int var8 = "¾\u0097K\u000e\u009bY\u0099\u0000O}\r\u0015m\u009e=t\u0010R¯syÈ%\u009a\"ß¹â\u0092LE\u0081p".length();
      char var5 = 16;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = b(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            c = var9;
            h = new String[2];
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static class_151 c(class_151 var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23113;
      if (h[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])i.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/api/setting/ModeSetting", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         h[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return h[var5];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/setting/ModeSetting" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      } else {
         Object var5 = l[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 48;
               case 1 -> 50;
               case 2 -> 5;
               case 3 -> 30;
               case 4 -> 31;
               case 5 -> 1;
               case 6 -> 3;
               case 7 -> 55;
               case 8 -> 22;
               case 9 -> 19;
               case 10 -> 47;
               case 11 -> 12;
               case 12 -> 7;
               case 13 -> 39;
               case 14 -> 49;
               case 15 -> 16;
               case 16 -> 24;
               case 17 -> 17;
               case 18 -> 36;
               case 19 -> 40;
               case 20 -> 57;
               case 21 -> 45;
               case 22 -> 0;
               case 23 -> 52;
               case 24 -> 9;
               case 25 -> 51;
               case 26 -> 13;
               case 27 -> 20;
               case 28 -> 27;
               case 29 -> 28;
               case 30 -> 54;
               case 31 -> 38;
               case 32 -> 44;
               case 33 -> 2;
               case 34 -> 14;
               case 35 -> 23;
               case 36 -> 63;
               case 37 -> 62;
               case 38 -> 4;
               case 39 -> 35;
               case 40 -> 32;
               case 41 -> 61;
               case 42 -> 15;
               case 43 -> 42;
               case 44 -> 25;
               case 45 -> 8;
               case 46 -> 34;
               case 47 -> 21;
               case 48 -> 56;
               case 49 -> 46;
               case 50 -> 43;
               case 51 -> 33;
               case 52 -> 41;
               case 53 -> 60;
               case 54 -> 18;
               case 55 -> 59;
               case 56 -> 6;
               case 57 -> 26;
               case 58 -> 11;
               case 59 -> 10;
               case 60 -> 53;
               case 61 -> 58;
               case 62 -> 29;
               default -> 37;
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

            m[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      l[0] = "Qn\u0002Z\u0012[Mt\u0000\u0006\bO]wK\u0017\fG[r\u0011Z\u0001^W2\u0016\u0011\u0014ZWr\u0002Z-AZy6\u0011\u0014ZWr\u0002";
      l[1] = "2%\u000b$Xq9*\u001ak%i*-\u0013\"";
      l[2] = boolean.class;
      m[2] = "java/lang/Boolean";
      l[3] = "\u0016{6\u0019$M\na4E>Y\u001ab\u007fT9J\u001c'8Y\"]\u000bo0T3KW@\u001fV;]\u001d";
      l[4] = "\u0003I\r!\u0014k\u001dA\u0017n\\k\u0007K\u000f)UpGk\u0014.Ik\u0004M\t";
      l[5] = "\u001e6U;b\u0017\u0002,Wgx\u0003\u0012/\u001cv|\u000b\u0014*F;q\u0012\u0018j@p~\u0006\u00146\u001cGu\f\u0015!@V\u007f\f\u0005!Ja";
      l[6] = "\u0010\u0010Wc!\u0001\u0010\u0010@?-\u000e\n[@!-\u001b\r*\u0012x}";
      l[7] = "#_I%\u001c\u0018?EKy\u0006\f/F\u0000h\u0001\u001f)\u0003]n\u001a\u0019%CI%=\b8YGe\t";
      l[8] = "f\u001a\u0014=,Fm\u0015\u0005rMHf\u001e\u0001(";
      l[9] = "\u000fod.~\u0010\u0004`ua\u0002\t\u000b`s-<\u0019";
      l[10] = "\u0017w9yA.\t\u007f#6\t.\u0013u;q\u00005ST w\u0003>\u001cx\u001cm\u001f+\u0011\u007f*j";
      l[11] = "bVd\u0000\u0000&n^eKI.rVg\u0000-:nWLB\u0002$dW}";
      l[12] = "9\no\u001b5Z%\u0010mG/N5\u0013&V+F3\u0016|\u001b&_?V{P3[?\u0016o\u001b\u0004@:\u0017zf\"[\"\u0011fR";
      l[13] = "6\n&L\fP:\u0002'\u0007EX&\n%L!L:\u000b\u001b\u0010\u0002R<\u0011\"\u0014\u000e";
      l[14] = "F\u0000#u\t\bZ\u001a!)\u0013\u001cJ\u0019j8\u0017\u0014L\u001c0u\u0012\u0010Y\u001ej)\u001e\u0013M\u00176uŢ";
      l[15] = "W\u0015T\u001d\u0003@I\u001dNRlGO\u0015[0DFI";
      l[16] = "M\b:;GdS\u0000 t eB\u001b-.\u0006c";
      l[17] = void.class;
      m[17] = "java/lang/Void";
      l[18] = "29I\u00005nG\u0019B\u000f$!:\u0001Q\b-hR";
      l[19] = "a8\u0005+S\u0006}\"\u0007wI\u0012m!LfN\u0001kd\u0011`U\u0007g$\u0005+n\u0003z#\rkr\u0016z>\u000bkF";
      l[20] = ":\u001b\u0015L8\u0014j\u0015\u0014\u0002\tKh\u0016,FRX\u007f\u000b\u0003R\tZh\u0001\u0004\u00057^o\u0013e";
      l[21] = "\u0006\u0015crnjSAo|\u0010Ұo\u0001\u007f(qmQ\u0005x:\u0010+\u0002\u0014s{./\u0005\u0006\u0012";
      l[22] = "\r$.C\bLK -\u001a1Y69xOPM\b=\u007f]1\u000b[,t\u001c\u000f\u000f\\>\u0015";
      l[23] = "_! O\u001d\u000e\f!&\u0015e\u0005\b$\b\u0014\u001e\u0012\u0001153\f\u000f\bX:\u0018\u000e\u000b]f>\u001f\u001cj";
      l[24] = "k\u007f\bH#z20\u0010K\u001e%;>3\u001az7;BSM\"'o~\u001cNe0V";
      l[25] = "m{?6M)i|-W\u0018nn\u007f0,4xuq.:>~h{T)\u0018|r.j-\u001fn\u0013/01J|a)(jE\u0017";
      l[26] = "&H\u000f:f\n6\u0015\u0004\u007f\u0014\u0011!\u0005\n@*Ip\u0018O|eJ7\u000fv";
      l[27] = "\u0018\u001e'uZAG@>\u000fPZ\u0000\u00077QAW\u0007\u0011ZqEX\u001bDduBJzE>i\u0017X\bC&2\u00183@\u0005>5PW\u0013\u00058o(";
      l[28] = "?OFg\u001d0oAG),a{|MqJXz_SwPa~S6/Hf?UD)P=0>";
      l[29] = "\u0005DQ%&-UJPk\u0017rWIh/Uf]Sy.vx[I@*z\u001d\u000b\u000bN)vpWT\u0010o\u0017";
      l[30] = "%tO\u001eoby+\u0011X\u000eno\u0011\\\u0019oi{J\u0019\u0007h0\u007f8\u001f\u001f3?\u0014";
      l[31] = "8\u0000L>k\u0013g^UDb\f&\"P(u\f<b\b \u007f^1\u0010\u000e8$QZ\u0000S9c\u0013(_\r \u0019";
      l[32] = "oH\u001b/n\"{I\u001bf\u000b|{L\u00151m`\u0003ZMlw%`@D7b";
      l[33] = "C*DP\f{SwO\u0015~f@l{G\u000ez).YLAm[(A\u0017N\u0006";
      l[34] = "J\u000be\"y\u0017\u0015U|Xp\bT2x?v\u0001D2u\"j\fL\bj5\u000b\\L\u000f'3yZTT(Xi\u0007U\u0013j*6YLi";
      l[35] = "S\u001abe\u0011~I\u00139p/|EN\"pSzC#2$VgK^\"y]\"9";
      l[36] = "Zy\u0017\u001d8jQq\u0019\r\u0005ʙjm\u0017\u0018d3Ti\u0010\n\u0005";
      l[37] = "kK`\u007f8~4\u0015y\u0005!\f5Scc6v4YvlJ0sW{y01yBt\u0005";
      l[38] = "xa&y\u007f\u0012!.>zBY( \u001d+&_(\\}|~O|`2\u007f9XE6=y&\u001a~><,!\"";
      l[39] = "0lk\tn{o2rs{o\u0019n\u007f\u0015sdR5.\r bc~o\u0011~\t0lk\tn{o2rs";
      l[40] = "(9\"yn'{9$#\u0016,\u007f<\u0000*s.\u0012>+(w{,:,:\u0016";
      l[41] = "q}X*OQ.#APFNoAD+\\Ir{D,L#,q\u001f<M^,tH<=Aqb_\"O\u001e/{%";
      l[42] = "\n\\.\u001eB3U\u00027dK,\u0014r>\u001f[;\tF/\u0005W'h@>\u000fQyVD9\u001d0#\nC)\u0016B|TZS";
      l[43] = "\u0001,'PP\u0005R,!\n(\u000eV)\n\u000eI\b@88jC\u001f[;}ZW\u0011\u000b.C";
      l[44] = "\u0005\u0016Rbx\tZHK\u0018m\u001d,\u0014F~e\u0016gJA#o\u0003YMMef{\u0005\u0016Rbx\tZHK\u0018";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4]);
            l[var4] = var5;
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               l[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     l[var4] = var13;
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
               var12 = j(626630399842779L, 0L);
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = m[var4];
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
               l[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(626630399842779L, 0L);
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
                     l[var4] = var19;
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
               var23 = j(626630399842779L, 0L);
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
         if (var8 != 246 && var8 != 216 && var8 != 'g' && var8 != 240) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 228) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 241) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 246) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 216) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'g') {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/setting/ModeSetting" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
