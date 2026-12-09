package org.rusherhack.core.setting;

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
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.local.LocalAccess;

public class EnumSetting<T extends Enum<?>> extends Setting<T> {
   private static Setting[] G;
   private static final long b = C_D10D50.a(-5712984464616262889L, 5235802568788802654L, MethodHandles.lookup().lookupClass()).a(139300797632349L);
   private static final Object[] c = new Object[43];
   private static final String[] h = new String[43];

   @Override
   public String getDisplayValue() {
      long var1 = b ^ 127974954437520L;
      long var10001 = 6693780185490385305L;
      Enum var10000 = this.getValue();
      var10001 = 6695301156294092669L;
      String var3 = var10000.name();
      var10001 = 6695597839114493309L;
      return StringUtils.toTitleCase(var3);
   }

   public EnumSetting<T> onChange(Consumer<T> var1) {
      return (EnumSetting<T>)super.onChange(var1);
   }

   public EnumSetting<T> setDescription(String var1) {
      return (EnumSetting<T>)super.setDescription(var1);
   }

   public EnumSetting<T> setHidden(boolean var1) {
      return (EnumSetting<T>)super.setHidden(var1);
   }

   public void decrement() {
      long var1 = b ^ 64369519299801L;
      EnumSetting var3 = this;
      long var10001 = 6605755300229541584L;
      Class var10000 = this.getValue().getClass();
      var10001 = 6605707379170094516L;
      Enum[] var6 = (Enum[])var10000.getEnumConstants();
      var10001 = 6605755300229541584L;
      Enum var7 = this.getValue();
      var10001 = 6602302582934960469L;
      int var8 = var7.ordinal();
      int var10003 = 3 >> 1;
      int var4;
      int var9 = var4 = var8 - (3 >> 1);

      try {
         if (var9 < 0) {
            int var16 = var6.length;
            int var10005 = 2 ^ 3;
            Enum var15 = var6[var16 - (2 ^ 3)];
            long var17 = 6606709835323032261L;
            var3.setValue(var15);
            return;
         }
      } catch (class_151 var5) {
         var10001 = 6602392118981681903L;
         throw a(var5);
      }

      Enum var14 = var6[var4];
      long var10002 = 6606709835323032261L;
      this.setValue((T)var14);
   }

   public EnumSetting<T> onChange(Runnable var1) {
      return (EnumSetting<T>)super.onChange(var1);
   }

   public EnumSetting(String var1, T var2) {
      super(var1, (T)var2);
   }

   @Override
   public JsonElement serializeValue() {
      long var1 = b ^ 92995822704677L;
      long var10003 = 1103440651711330860L;
      Enum var10002 = this.getValue();
      var10003 = 1107705315503289544L;
      return new JsonPrimitive(var10002.name());
   }

   public EnumSetting<T> setShouldSerialize(boolean var1) {
      return (EnumSetting<T>)super.setShouldSerialize(var1);
   }

   public String[] getOptions(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/setting/EnumSetting.b J
      // 03: ldc2_w 139329130624312
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: astore 5
      // 0b: ldc2_w 2468853452304317122
      // 0e: lload 2
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/core/setting/BooleanSetting.i ()Z
      // 14: aload 5
      // 16: ldc2_w 2471666136582100785
      // 19: lload 2
      // 1a: pop2
      // 1b: pop2
      // 1c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1f: checkcast java/lang/Enum
      // 22: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 25: ldc2_w 2471750448036402261
      // 28: lload 2
      // 29: pop2
      // 2a: pop2
      // 2b: invokevirtual java/lang/Class.getEnumConstants ()[Ljava/lang/Object;
      // 2e: checkcast [Ljava/lang/Enum;
      // 31: dup
      // 32: astore 7
      // 34: arraylength
      // 35: anewarray 75
      // 38: bipush 1
      // 39: dup
      // 3a: pop2
      // 3b: astore 6
      // 3d: istore 4
      // 3f: bipush 3
      // 40: bipush 2
      // 41: ishr
      // 42: bipush 1
      // 43: dup
      // 44: pop2
      // 45: dup
      // 46: istore 0
      // 47: aload 7
      // 49: arraylength
      // 4a: if_icmpge b7
      // 4d: aload 6
      // 4f: iload 4
      // 51: ifeq b9
      // 54: goto 64
      // 57: ldc2_w 2468303091699456782
      // 5a: lload 2
      // 5b: pop2
      // 5c: pop2
      // 5d: checkcast net/minecraft/class_151
      // 60: invokestatic org/rusherhack/core/setting/EnumSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 63: athrow
      // 64: iload 0
      // 65: iload 1
      // 66: ifeq a2
      // 69: goto 79
      // 6c: ldc2_w 2468303091699456782
      // 6f: lload 2
      // 70: pop2
      // 71: pop2
      // 72: checkcast net/minecraft/class_151
      // 75: invokestatic org/rusherhack/core/setting/EnumSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 78: athrow
      // 79: aload 7
      // 7b: iload 0
      // 7c: aaload
      // 7d: ldc2_w 2468665501930133973
      // 80: lload 2
      // 81: pop2
      // 82: pop2
      // 83: invokevirtual java/lang/Enum.name ()Ljava/lang/String;
      // 86: ldc2_w 2468957891054248917
      // 89: lload 2
      // 8a: pop2
      // 8b: pop2
      // 8c: checkcast java/lang/String
      // 8f: invokestatic org/rusherhack/core/utils/StringUtils.toTitleCase (Ljava/lang/String;)Ljava/lang/String;
      // 92: goto af
      // 95: ldc2_w 2468303091699456782
      // 98: lload 2
      // 99: pop2
      // 9a: pop2
      // 9b: checkcast net/minecraft/class_151
      // 9e: invokestatic org/rusherhack/core/setting/EnumSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a1: athrow
      // a2: aload 7
      // a4: iload 0
      // a5: aaload
      // a6: ldc2_w 2468665501930133973
      // a9: lload 2
      // aa: pop2
      // ab: pop2
      // ac: invokevirtual java/lang/Enum.name ()Ljava/lang/String;
      // af: aastore
      // b0: iinc 0 1
      // b3: iload 0
      // b4: goto 47
      // b7: aload 6
      // b9: areturn
   }

   public EnumSetting(String var1, String var2, T var3) {
      super(var1, var2, (T)var3);
   }

   public EnumSetting<T> setVisibility(BooleanSupplier var1) {
      return (EnumSetting<T>)super.setVisibility(var1);
   }

   @Override
   public AbstractCommand createCommand(AbstractCommand var1) {
      return new EnumSetting$1(this, var1, this);
   }

   public void increment() {
      long var1 = b ^ 69860531022947L;
      EnumSetting var3 = this;
      long var10001 = -353991682332406166L;
      Class var10000 = this.getValue().getClass();
      var10001 = -354048385584755442L;
      Enum[] var6 = (Enum[])var10000.getEnumConstants();
      var10001 = -353991682332406166L;
      Enum var7 = this.getValue();
      var10001 = -352949600257254929L;
      int var8 = var7.ordinal();
      int var10003 = 3 & 5;
      int var4;
      int var9 = var4 = var8 + (3 & 5);

      try {
         int var14 = var6.length;
         int var10002 = 5 >> 2;
         int var10004 = 5 >> 2;
         if (var9 > var14 - var10002) {
            var10002 = 3 >> 2;
            boolean var20 = true;
            Enum var16 = var6[var10002];
            long var19 = -354171842355404161L;
            var3.setValue(var16);
            return;
         }
      } catch (class_151 var5) {
         var10001 = -352849068951977387L;
         throw a(var5);
      }

      Enum var15 = var6[var4];
      long var17 = -354171842355404161L;
      this.setValue((T)var15);
   }

   public T parseValue(String param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/setting/EnumSetting.b J
      // 003: ldc2_w 126287103895244
      // 006: lxor
      // 007: lstore 3
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w -1029304228512159434
      // 00e: lload 3
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/core/setting/BooleanSetting.i ()Z
      // 014: aload 6
      // 016: ldc2_w -1028769999152003899
      // 019: lload 3
      // 01a: pop2
      // 01b: pop2
      // 01c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 01f: checkcast java/lang/Enum
      // 022: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 025: ldc2_w -1028677187504535647
      // 028: lload 3
      // 029: pop2
      // 02a: pop2
      // 02b: invokevirtual java/lang/Class.getEnumConstants ()[Ljava/lang/Object;
      // 02e: checkcast [Ljava/lang/Enum;
      // 031: dup
      // 032: astore 9
      // 034: arraylength
      // 035: istore 7
      // 037: istore 5
      // 039: bipush 2
      // 03a: bipush 5
      // 03b: iand
      // 03c: bipush 1
      // 03d: dup
      // 03e: pop2
      // 03f: dup
      // 040: istore 8
      // 042: iload 7
      // 044: if_icmpge 103
      // 047: aload 9
      // 049: iload 8
      // 04b: aaload
      // 04c: dup
      // 04d: astore 0
      // 04e: ldc2_w -1029500970835424735
      // 051: lload 3
      // 052: pop2
      // 053: pop2
      // 054: invokevirtual java/lang/Enum.name ()Ljava/lang/String;
      // 057: dup
      // 058: astore 10
      // 05a: aload 1
      // 05b: ldc2_w -1028614276188524785
      // 05e: lload 3
      // 05f: pop2
      // 060: pop2
      // 061: checkcast java/lang/String
      // 064: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 067: iload 5
      // 069: ifeq 0da
      // 06c: ifne 0c2
      // 06f: goto 07f
      // 072: ldc2_w -1029880698781087494
      // 075: lload 3
      // 076: pop2
      // 077: pop2
      // 078: checkcast net/minecraft/class_151
      // 07b: invokestatic org/rusherhack/core/setting/EnumSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07e: athrow
      // 07f: aload 10
      // 081: ldc2_w -1029199519267524575
      // 084: lload 3
      // 085: pop2
      // 086: pop2
      // 087: checkcast java/lang/String
      // 08a: invokestatic org/rusherhack/core/utils/StringUtils.toTitleCase (Ljava/lang/String;)Ljava/lang/String;
      // 08d: aload 1
      // 08e: ldc2_w -1028614276188524785
      // 091: lload 3
      // 092: pop2
      // 093: pop2
      // 094: checkcast java/lang/String
      // 097: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 09a: iload 5
      // 09c: ifeq 100
      // 09f: goto 0af
      // 0a2: ldc2_w -1029880698781087494
      // 0a5: lload 3
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: checkcast net/minecraft/class_151
      // 0ab: invokestatic org/rusherhack/core/setting/EnumSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ae: athrow
      // 0af: ifeq 0fb
      // 0b2: goto 0c2
      // 0b5: ldc2_w -1029880698781087494
      // 0b8: lload 3
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: checkcast net/minecraft/class_151
      // 0be: invokestatic org/rusherhack/core/setting/EnumSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c1: athrow
      // 0c2: aload 0
      // 0c3: iload 5
      // 0c5: ifeq 0fa
      // 0c8: goto 0d8
      // 0cb: ldc2_w -1029880698781087494
      // 0ce: lload 3
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: checkcast net/minecraft/class_151
      // 0d4: invokestatic org/rusherhack/core/setting/EnumSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d7: athrow
      // 0d8: astore 0
      // 0d9: iload 2
      // 0da: ifeq 0f9
      // 0dd: aload 6
      // 0df: aload 0
      // 0e0: ldc2_w -1028237127220926256
      // 0e3: lload 3
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: invokevirtual org/rusherhack/core/setting/Setting.setValue (Ljava/lang/Object;)V
      // 0e9: goto 0f9
      // 0ec: ldc2_w -1029880698781087494
      // 0ef: lload 3
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: checkcast net/minecraft/class_151
      // 0f5: invokestatic org/rusherhack/core/setting/EnumSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f8: athrow
      // 0f9: aload 0
      // 0fa: areturn
      // 0fb: iinc 8 1
      // 0fe: iload 8
      // 100: goto 042
      // 103: aconst_null
      // 104: areturn
   }

   @Override
   public boolean deserializeValue(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/setting/EnumSetting.b J
      // 03: ldc2_w 131759843866202
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2387401076445899191
      // 0b: lload 2
      // 0c: invokedynamic Ê (JJ)Z bsm=org/rusherhack/core/setting/EnumSetting.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: ldc2_w 2390911101935032179
      // 1b: lload 2
      // 1c: invokedynamic î (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/setting/EnumSetting.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: iload 4
      // 23: ifne 7c
      // 26: ifeq 6b
      // 29: goto 36
      // 2c: ldc2_w 2387793975581382764
      // 2f: lload 2
      // 30: invokedynamic Ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/core/setting/EnumSetting.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: ldc2_w 2390942639649872639
      // 3a: lload 2
      // 3b: invokedynamic î (Ljava/lang/Object;JJ)Lcom/google/gson/JsonPrimitive; bsm=org/rusherhack/core/setting/EnumSetting.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: ldc2_w 2391082871843928865
      // 43: lload 2
      // 44: invokedynamic î (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/setting/EnumSetting.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: iload 4
      // 4b: ifne 7c
      // 4e: goto 5b
      // 51: ldc2_w 2387793975581382764
      // 54: lload 2
      // 55: invokedynamic Ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/core/setting/EnumSetting.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: ifne 7d
      // 5e: goto 6b
      // 61: ldc2_w 2387793975581382764
      // 64: lload 2
      // 65: invokedynamic Ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/core/setting/EnumSetting.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: bipush 0
      // 6c: bipush 1
      // 6d: dup
      // 6e: pop2
      // 6f: goto 7c
      // 72: ldc2_w 2387793975581382764
      // 75: lload 2
      // 76: invokedynamic Ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/core/setting/EnumSetting.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: ireturn
      // 7d: aload 1
      // 7e: aload 0
      // 7f: ldc2_w 2390455249466817985
      // 82: lload 2
      // 83: invokedynamic î (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/setting/EnumSetting.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: bipush 3
      // 89: bipush 1
      // 8a: ishr
      // 8b: dup
      // 8c: dup
      // 8d: pop2
      // 8e: ldc2_w 2387955260195943379
      // 91: lload 2
      // 92: invokedynamic î (Ljava/lang/Object;Ljava/lang/Object;ZJJ)Ljava/lang/Enum; bsm=org/rusherhack/core/setting/EnumSetting.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: ifnull ab
      // 9a: bipush 4
      // 9b: bipush 5
      // 9c: ixor
      // 9d: dup
      // 9e: dup
      // 9f: pop2
      // a0: ireturn
      // a1: ldc2_w 2387793975581382764
      // a4: lload 2
      // a5: invokedynamic Ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/core/setting/EnumSetting.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: athrow
      // ab: bipush 0
      // ac: bipush 1
      // ad: dup
      // ae: pop2
      // af: ireturn
   }

   public static void Š(Setting[] var0) {
      G = var0;
   }

   public static Setting[] љ() {
      return G;
   }

   static {
      long var0 = b ^ 56956136900652L;
      a();
      long var10000 = -6964348924002369150L;
      if (љ() == null) {
         b<"Ê">(new Setting[5], -6964600347951303428L, var0);
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      } else {
         Object var5 = c[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 17;
               case 1 -> 4;
               case 2 -> 25;
               case 3 -> 61;
               case 4 -> 42;
               case 5 -> 35;
               case 6 -> 50;
               case 7 -> 44;
               case 8 -> 9;
               case 9 -> 54;
               case 10 -> 60;
               case 11 -> 62;
               case 12 -> 1;
               case 13 -> 6;
               case 14 -> 22;
               case 15 -> 29;
               case 16 -> 11;
               case 17 -> 53;
               case 18 -> 57;
               case 19 -> 37;
               case 20 -> 7;
               case 21 -> 2;
               case 22 -> 10;
               case 23 -> 40;
               case 24 -> 52;
               case 25 -> 45;
               case 26 -> 38;
               case 27 -> 55;
               case 28 -> 8;
               case 29 -> 24;
               case 30 -> 20;
               case 31 -> 0;
               case 32 -> 58;
               case 33 -> 41;
               case 34 -> 14;
               case 35 -> 28;
               case 36 -> 5;
               case 37 -> 47;
               case 38 -> 51;
               case 39 -> 49;
               case 40 -> 31;
               case 41 -> 39;
               case 42 -> 33;
               case 43 -> 19;
               case 44 -> 12;
               case 45 -> 63;
               case 46 -> 23;
               case 47 -> 27;
               case 48 -> 48;
               case 49 -> 46;
               case 50 -> 26;
               case 51 -> 43;
               case 52 -> 3;
               case 53 -> 30;
               case 54 -> 13;
               case 55 -> 16;
               case 56 -> 56;
               case 57 -> 34;
               case 58 -> 21;
               case 59 -> 18;
               case 60 -> 36;
               case 61 -> 32;
               case 62 -> 59;
               default -> 15;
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

            h[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      c[0] = "$\u0005\u0013;\u007f\u00078\u001f\u0011ge\u0013(\u001cZvb\u0000.Y\u0007py\u0006\"\u0019\u0013;^\u0017?\u0003\u001d{j";
      c[1] = "Qbo\u0016\u001e#Zm~Y\u007f-Qfz\u0003";
      c[2] = "Z}=?Y\tFg?cC\u001dVdtrD\u000eP!/eB\u0010F!\teY\u0015[h\u000feB\u0010F";
      c[3] = "0U5o{x;Z$ \u0006`(]-i";
      c[4] = "V6\"t[y]93;0{I:";
      c[5] = void.class;
      h[5] = "java/lang/Void";
      c[6] = "ZdQ8`>Qk@w\r>QvT";
      c[7] = "a<I(\u0014\\\u0014\u001cB'\u0005\u0013u\u0012I,\u0001I\u0001";
      c[8] = boolean.class;
      h[8] = "java/lang/Boolean";
      c[9] = ".x\b1D/2b\nm^;\"aA|Y($$\u001czB.(d\b1t5.f\n~X\t$~\u001bvX=";
      c[10] = "=4o\u001f@\u0005!.mCZ\u00111-&R]\u00027h{TF\u0004;(o\u001fw\u001e'+[TF\u0004;(o";
      c[11] = "1\"m$(p1\"zx$\u007f+izf$j,\u0018(?t";
      c[12] = ",6;V7,\u0005\u000f'L5p\u001f\u001b7O~a\u0018\b1\n#g\u0003\u000e=J7,$\u001f P9l\u0010A";
      c[13] = "Hbz90Ka[f#2\u0017{Ov y\u0006|\\pe$\u0000gZ|%0K@Ka?>\u000bt\u0015";
      c[14] = "\u0015\u001b\u000fx\u001cU\u001e\u0014\u001e7`L\u0011\u0014\u0018{^\\";
      c[15] = "@\u0014DI<o^\u001c^\u0006toD\u0016FA}t\u00046]FaoG\u0010@";
      c[16] = int.class;
      h[16] = "java/lang/Integer";
      c[17] = "% 2[\u0015Y;((\u0014]Y!\"0STBa\u0003+UWI./\u0017OK\\#(!H";
      c[18] = "\r \n8}x\u0001(\u000bs4p\u001d \t8Pd\u0001!\"z\u007fz\u000b!\u0013";
      c[19] = "Q\u0015;*\\R]\u001d:a\u0015ZA\u00158*qN]\u0014\u0006vRP[\u000e?r^";
      c[20] = "8's+\u001b\bx).2|\u0006a\\~+\u001a\u000ej\u0017w,M\\cvaz\u001a\f\u0007(./\u0015\u0006nh r\fa";
      c[21] = "wF\u0000B\u0005\u001f7H][b\r%\n6K\u0005\u000b,\u001a6F\u0018\u0017!\u0012\fY\u000fvvI\u001d\u0016\u0004\r5\u0004\u001cRbIx\u001b\u0004L\u000b\tvF\u001d+";
      c[22] = "\u001c-jov.\u0017<,h\u0016*\u001a0^/M9\r-q;\u0016\u007f\u0019.*+v4L\"/T";
      c[23] = "F(\u001fX&&\u00161\u001b>g4\u0005\u0010\tZa4yw\t\u000e&b\u0006t\rLfYB)\u0000L{9\u0007.\u001a\u0005\u001c";
      c[24] = "%X g[\u000euA$\u0001\u000e\u001cf`6e\u001c\u001c\u001a\u000761[Je\u00042s\u001bq";
      c[25] = "eMJ\u0013GQ9\u0014\u0018\b?\u000e4S<\u0016B\u0004\u0012H\u0017\u000bC\b?S\np\u0002\u0000&\u0014O\u0001\u0002\n;Pq";
      c[26] = "\u0007y\u0014\u0014t\u001eL,\u0018\u0011\u000b\u0013Dj\u001fMp?Rq\u0011Sf5Tl\u001b)1\u0010_*\tIzES/v\u00174\u000e\u0000q\rTy\u000fD\u0017";
      c[27] = "}3\u000e5L\"==S,+КB2\u0006?L\"zb\ba\u0016K";
      c[28] = "~C\u000f/(MuRI(HGn`\ts.~oC\u0017u4GkOr*wV(D\ti:Wl\"";
      c[29] = "80]j\u0007-3!\u001bmg)>-i*%=47x+\u0006#2-A/\nF?1F8\u000e82k\\)g";
      c[30] = "\u0015\u0011`;_\u001dU\u001f=\"8Ĝ*\u0010h1_\u001d\u0012@fo\u0005t\u0011Fm _\u0014TAwi8";
      c[31] = "(\u007fqQq\u0012%%k@\u0018\r?DkBy\n+\u001f)\u0007hQ\"djJi\u0015D";
      c[32] = "\u0014+=\u0000\u0012xV#e\u0002|%*\u007fb\fA\"Q</\r\u0005D";
      c[33] = "\u00002\u0000\u001d\u0001(@<]\u0004f:R~3\u0015\u001d Uc\t\u0015\u001a0?i\u0002\u0019Y=]9U\u000e\u0019A\u00002\u0000\u001d\u0001(@<]\u0004f";
      c[34] = "TT=2I\u007f\u000e\\e9x\u007f\no=/\u001cn&Z'>x9\u0003Qa,\u0018rV]dSBm\u000f\u000e#3\t8\u0003\u000b\\";
      c[35] = "\u0016.`\u001f\tHT&8\u001dgˈ(z?\u0013Z\u0012S9r\u0012\u001et";
      c[36] = "v\tnM4\u00066\u00073TS\b/rcM5\u0000$9jN9W5CyZk\u0010I\u00063I:\b F=\u0014#o";
      c[37] = "\u0001JR\u0004\u0007f\u0007@\u001e\tezR_Oh_rY\u0007]\b\u0014'U\u0002\"";
      c[38] = "Lzv\"_\u0001\ft+;8\u0013\u001e6W&C\u0003\t+c7Y\u000f\u0015J!%ZU\f*jpVPsu+&Q\u000f\u001a5%{Hh";
      c[39] = "\u000bmnM_\u001cKc3T8\u000eY!CET\u0019Y;\u0003\u001a\u0007\u0005\t;xYJ\u0004M]<\u0014U\u001cS4|\u001a\b\u00054";
      c[40] = "oPkx\u000eU/^6aiUPP>\u007f\r\u0003<\u0007dn\u0003<`XhuVP7\u0002y{i";
      c[41] = ")\u0015\u0001T/\r/\u001fMYM\u0010i\t\u0010^$\u0013\u0013\u000fO^p\tz\u001eM\u0007!w";
      c[42] = "%p\rz\u001b(e~Pc|9s:\u001b~\"(~=\r\u0013F/x}\u001fs\rztx`-C1'&\u001bn\u000e0c@Zc\f-x:\\i@ \u001a";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4]);
            c[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = b(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = h[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               c[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     c[var4] = var13;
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
               var12 = b(130402557879399L, 0L);
            }
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = b(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = h[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = a(var23, var10, var15, var13, var14);
            if (var26 != null) {
               c[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(130402557879399L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = b(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     c[var4] = var19;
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
               var23 = b(130402557879399L, 0L);
            }
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 243 && var8 != 198 && var8 != 242 && var8 != 164) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 238) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 202) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 243) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 198) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 242) {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/setting/EnumSetting" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
