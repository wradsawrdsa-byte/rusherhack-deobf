package org.rusherhack.core.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.text.DecimalFormat;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import org.rusherhack.client.api.utils.objects.PlayerInput;

public class NumberSetting<T extends Number> extends Setting<T> {
   private boolean Մ;
   private final T Δ;
   private boolean Render$8;
   private final T ɸ;
   private boolean RusherhackImpl54;
   private double Ӯ;
   public static final DecimalFormat DISPLAY_FORMAT;

   public NumberSetting<T> setShouldSerialize(boolean var1) {
      boolean var2 = var1;
      NumberSetting var3 = this;
      return (NumberSetting<T>)var3.setShouldSerialize(var2);
   }

   @Override
   public String getDisplayValue() {
      return DecimalFormat.format(Setting.getValue());
   }

   public NumberSetting(String var1, T var2, T var3, T var4) {
      Number var5 = var4;
      NumberSetting var6 = this;
      this(var1, "", (T)var2, (T)var3, (T)var5);
   }

   public NumberSetting<T> clampMax() {
      int var7 = 3 & 5;
      this.Render$8 = (var7 != 0);
      return this;
   }

   @Override
   public boolean deserializeValue(JsonElement var1) {
      boolean var4 = BooleanSetting.i();
      boolean var10001 = JsonElement.isJsonPrimitive();
      if (var4) {
         label36:
         if (var10001) {
            JsonElement.getAsJsonPrimitive();
            if (var4) {
               if (!JsonPrimitive.isNumber()) {
                  break label36;
               }

               JsonElement.getAsJsonPrimitive();
            }

            Number var5 = JsonPrimitive.getAsNumber();
            Number var6;
            if (var4 && (var6 = ModuleCommand$4(Number.doubleValue())) == null) {
               int var10005 = 3 >> 2;
               boolean var10007 = true;
               return (var10005 != 0);
            }

            Setting.setValue(var5);
            int var10006 = 3 & 5;
            return true & true;
         }

         var10001 = false;
         boolean var10003 = true;
      }

      return var10001;
   }

   static {
      String var0 = "\r[\u001eV\u001eV\u001e";
      DISPLAY_FORMAT = new DecimalFormat(PlayerInput.$(var0));
   }

   public NumberSetting<T> incremental(double var1) {
      int var9 = 3 & 5;
      this.RusherhackImpl54 = (var9 != 0);
      double var10 = var1;
      this.Ӯ = var10;
      return this;
   }

   public NumberSetting<T> clampMin() {
      int var7 = 4 ^ 5;
      this.Մ = (var7 != 0);
      return this;
   }

   public void setValue(double param1, boolean param3, boolean param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: Invalid argument: OBJECT
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.getZeroConstant(ConstExprent.java:614)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:391)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:256)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:147)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/core/setting/BooleanSetting.i ()Z
      // 003: istore 7
      // 005: aload 0
      // 006: iload 3
      // 007: istore 0
      // 008: astore 3
      // 009: iload 0
      // 00a: iload 7
      // 00c: ifeq 02d
      // 00f: ifeq 0cd
      // 012: goto 01c
      // 015: checkcast java/lang/Throwable
      // 018: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 01b: athrow
      // 01c: aload 3
      // 01d: checkcast org/rusherhack/core/setting/NumberSetting
      // 020: getfield org/rusherhack/core/setting/NumberSetting.Render$8 Z
      // 023: goto 02d
      // 026: checkcast java/lang/Throwable
      // 029: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 02c: athrow
      // 02d: iload 7
      // 02f: ifeq 07e
      // 032: ifeq 077
      // 035: goto 03f
      // 038: checkcast java/lang/Throwable
      // 03b: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 03e: athrow
      // 03f: dload 1
      // 040: aload 3
      // 041: checkcast org/rusherhack/core/setting/NumberSetting
      // 044: getfield org/rusherhack/core/setting/NumberSetting.Δ Ljava/lang/Number;
      // 047: invokestatic java/lang/Number.doubleValue ()D
      // 04a: dcmpl
      // 04b: iload 7
      // 04d: ifeq 07e
      // 050: goto 05a
      // 053: checkcast java/lang/Throwable
      // 056: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 059: athrow
      // 05a: ifle 077
      // 05d: goto 067
      // 060: checkcast java/lang/Throwable
      // 063: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 066: athrow
      // 067: aload 3
      // 068: checkcast org/rusherhack/core/setting/NumberSetting
      // 06b: getfield org/rusherhack/core/setting/NumberSetting.Δ Ljava/lang/Number;
      // 06e: invokestatic java/lang/Number.doubleValue ()D
      // 071: dstore 1
      // 072: iload 4
      // 074: goto 0cf
      // 077: aload 3
      // 078: checkcast org/rusherhack/core/setting/NumberSetting
      // 07b: getfield org/rusherhack/core/setting/NumberSetting.Մ Z
      // 07e: iload 7
      // 080: ifeq 0b5
      // 083: ifeq 0cd
      // 086: goto 090
      // 089: checkcast java/lang/Throwable
      // 08c: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 08f: athrow
      // 090: dload 1
      // 091: iload 7
      // 093: ifeq 0cc
      // 096: goto 0a0
      // 099: checkcast java/lang/Throwable
      // 09c: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 09f: athrow
      // 0a0: aload 3
      // 0a1: checkcast org/rusherhack/core/setting/NumberSetting
      // 0a4: getfield org/rusherhack/core/setting/NumberSetting.ɸ Ljava/lang/Number;
      // 0a7: invokestatic java/lang/Number.doubleValue ()D
      // 0aa: dcmpg
      // 0ab: goto 0b5
      // 0ae: checkcast java/lang/Throwable
      // 0b1: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b4: athrow
      // 0b5: ifge 0cd
      // 0b8: aload 3
      // 0b9: checkcast org/rusherhack/core/setting/NumberSetting
      // 0bc: getfield org/rusherhack/core/setting/NumberSetting.ɸ Ljava/lang/Number;
      // 0bf: invokestatic java/lang/Number.doubleValue ()D
      // 0c2: goto 0cc
      // 0c5: checkcast java/lang/Throwable
      // 0c8: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0cb: athrow
      // 0cc: dstore 1
      // 0cd: iload 4
      // 0cf: ifeq 101
      // 0d2: aload 3
      // 0d3: iload 7
      // 0d5: ifeq 102
      // 0d8: goto 0e2
      // 0db: checkcast java/lang/Throwable
      // 0de: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e1: athrow
      // 0e2: checkcast org/rusherhack/core/setting/NumberSetting
      // 0e5: getfield org/rusherhack/core/setting/NumberSetting.RusherhackImpl54 Z
      // 0e8: ifeq 101
      // 0eb: goto 0f5
      // 0ee: checkcast java/lang/Throwable
      // 0f1: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f4: athrow
      // 0f5: dload 1
      // 0f6: aload 3
      // 0f7: checkcast org/rusherhack/core/setting/NumberSetting
      // 0fa: getfield org/rusherhack/core/setting/NumberSetting.Ӯ D
      // 0fd: invokestatic org/rusherhack/core/utils/MathUtils.round (DD)D
      // 100: dstore 1
      // 101: aload 3
      // 102: dload 1
      // 103: invokestatic org/rusherhack/core/setting/NumberSetting.ModuleCommand$4 (D)Ljava/lang/Number;
      // 106: dup
      // 107: astore 0
      // 108: ifnonnull 10c
      // 10b: return
      // 10c: aload 3
      // 10d: aload 0
      // 10e: invokestatic org/rusherhack/core/setting/Setting.setValue (Ljava/lang/Object;)V
      // 111: return
   }

   @Override
   public void setValueObj(Object var1) {
      boolean var4 = BooleanSetting.i();
      Object var5 = var1;
      Object var10000 = var5;
      if (var4) {
         if (!(var5 instanceof Number)) {
            return;
         }

         var10000 = var5;
      }

      var5 = (Number)var10000;
      setValue(Number.doubleValue());
   }

   @Override
   public JsonElement serializeValue() {
      JsonPrimitive var10001 = new JsonPrimitive();
      super((Number)Setting.getValue());
      return var10001;
   }

   public T getMaximum() {
      return this.Δ;
   }

   public NumberSetting<T> onChange(Consumer<T> var1) {
      Consumer var2 = var1;
      NumberSetting var3 = this;
      return (NumberSetting<T>)var3.onChange(var2);
   }

   public T getMinimum() {
      return this.ɸ;
   }

   public NumberSetting<T> setDescription(String var1) {
      String var2 = var1;
      NumberSetting var3 = this;
      return (NumberSetting<T>)var3.setDescription(var2);
   }

   public void setValue(double var1) {
      int var10002 = 2 & 5;
      boolean var10004 = true;
      int var10003 = 2 & 5;
      boolean var10005 = true;
      setValue(var1, (var10002 != 0), (var10003 != 0));
   }

   public NumberSetting<T> setHidden(boolean var1) {
      boolean var2 = var1;
      NumberSetting var3 = this;
      return (NumberSetting<T>)var3.setHidden(var2);
   }

   public NumberSetting<T> setVisibility(BooleanSupplier var1) {
      BooleanSupplier var2 = var1;
      NumberSetting var3 = this;
      return (NumberSetting<T>)var3.setVisibility(var2);
   }

   private T ModuleCommand$4(double var1) {
      boolean var5 = BooleanSetting.i();
      NumberSetting var10001 = Setting.getValue() instanceof Double;
      if (var5) {
         if (var10001 != false) {
            return (T)var1;
         }

         var10001 = this;
         boolean var10002 = Setting.getValue() instanceof Float;
      }

      if (var5) {
         if (var10001 != false) {
            return (T)(float)var1;
         }

         var10001 = this;
         boolean var6 = Setting.getValue() instanceof Long;
      }

      if (var5) {
         if (var10001 != false) {
            return (T)(long)var1;
         }

         var10001 = this;
         boolean var7 = Setting.getValue() instanceof Integer;
      }

      if (var5) {
         if (var10001 != false) {
            return (T)(int)var1;
         }

         var10001 = this;
         boolean var8 = Setting.getValue() instanceof Short;
      }

      if (var5) {
         if (var10001 != false) {
            return (T)(short)var1;
         }

         var10001 = this;
         boolean var9 = Setting.getValue() instanceof Byte;
      }

      if (var5) {
         if (var10001 == false) {
            return null;
         }

         var10001 = (byte)var1;
      }

      return (T)Byte.valueOf((byte)var10001);
   }

   public NumberSetting<T> onChange(Runnable var1) {
      Runnable var2 = var1;
      NumberSetting var3 = this;
      return (NumberSetting<T>)var3.onChange(var2);
   }

   public T parseValue(String var1, boolean var2) {
      String var4 = var1;

      try {
         Number var5 = ModuleCommand$4(Double.parseDouble(var4));
         if (var2) {
            Setting.setValue(var5);
         }

         return (T)var5;
      } catch (Throwable var3) {
         return null;
      }
   }

   public NumberSetting(String var1, String var2, T var3, T var4, T var5) {
      Number var17 = var5;
      NumberSetting var18 = this;
      int var10002 = 5 >> 3;
      int var10010 = 2 & 5;
      this(var1, var2, (T)var3);
      boolean var10012 = true;
      int var12 = var10010;
      var18.RusherhackImpl54 = (var12 != 0);
      double var13 = 1.0;
      var18.Ӯ = var13;
      var18.ɸ = (T)var4;
      var18.Δ = (T)var17;
      boolean var10004 = true;
      int var15;
      int var10001 = var15 = var10002;
      var18.Render$8 = (var15 != 0);
      int var16 = var10001;
      var18.Մ = (var16 != 0);
   }

   private static Throwable a(Throwable var0) {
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
