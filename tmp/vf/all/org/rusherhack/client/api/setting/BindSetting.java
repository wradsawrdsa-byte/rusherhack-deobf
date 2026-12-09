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
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.bind.IBindManager;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class BindSetting extends Setting<IKey> {
   private static final long a = C_D10D50.a(-317824570539476563L, -5835167753107604370L, MethodHandles.lookup().lookupClass()).a(187614382404198L);
   private static final Object[] c = new Object[35];
   private static final String[] h = new String[35];

   public BindSetting onChange(Consumer<IKey> var1) {
      return (BindSetting)super.onChange(var1);
   }

   public BindSetting onChange(Runnable var1) {
      return (BindSetting)super.onChange(var1);
   }

   public BindSetting setShouldSerialize(boolean var1) {
      return (BindSetting)super.setShouldSerialize(var1);
   }

   public BindSetting(String var1, String var2, IKey var3) {
      super(var1, var2, var3);
   }

   public BindSetting setHidden(boolean var1) {
      return (BindSetting)super.setHidden(var1);
   }

   public BindSetting setDescription(String var1) {
      return (BindSetting)super.setDescription(var1);
   }

   public BindSetting(String var1, IKey var2) {
      super(var1, var2);
   }

   @Override
   public JsonElement serializeValue() {
      long var1 = a ^ 75774429174464L;
      long var10003 = 1104319783122638413L;
      IKey var10002 = (IKey)this.getValue();
      int var3 = 3 & 5;
      int var10005 = 3 & 5;
      long var10004 = 1103630066771784736L;
      return new JsonPrimitive(var10002.getLabel((boolean)var3));
   }

   public BindSetting setVisibility(BooleanSupplier var1) {
      return (BindSetting)super.setVisibility(var1);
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
      // 00: getstatic org/rusherhack/client/api/setting/BindSetting.a J
      // 03: ldc2_w 113985875948735
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2390752875277634036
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
      // 18: ldc2_w 2390429068453196927
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokevirtual com/google/gson/JsonElement.isJsonPrimitive ()Z
      // 21: aload 4
      // 23: ifnull 88
      // 26: ifeq 74
      // 29: goto 39
      // 2c: ldc2_w 2387271857870102703
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/client/api/setting/BindSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: aload 0
      // 3a: ldc2_w 2390532829294904612
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: invokevirtual com/google/gson/JsonElement.getAsJsonPrimitive ()Lcom/google/gson/JsonPrimitive;
      // 43: ldc2_w 2391156415344638276
      // 46: lload 2
      // 47: pop2
      // 48: pop2
      // 49: invokevirtual com/google/gson/JsonPrimitive.isString ()Z
      // 4c: aload 4
      // 4e: ifnull c3
      // 51: goto 61
      // 54: ldc2_w 2387271857870102703
      // 57: lload 2
      // 58: pop2
      // 59: pop2
      // 5a: checkcast net/minecraft/class_151
      // 5d: invokestatic org/rusherhack/client/api/setting/BindSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 60: athrow
      // 61: ifne 89
      // 64: goto 74
      // 67: ldc2_w 2387271857870102703
      // 6a: lload 2
      // 6b: pop2
      // 6c: pop2
      // 6d: checkcast net/minecraft/class_151
      // 70: invokestatic org/rusherhack/client/api/setting/BindSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 73: athrow
      // 74: bipush 0
      // 75: bipush 1
      // 76: dup
      // 77: pop2
      // 78: goto 88
      // 7b: ldc2_w 2387271857870102703
      // 7e: lload 2
      // 7f: pop2
      // 80: pop2
      // 81: checkcast net/minecraft/class_151
      // 84: invokestatic org/rusherhack/client/api/setting/BindSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 87: athrow
      // 88: ireturn
      // 89: aload 1
      // 8a: ldc2_w 2390703122836986055
      // 8d: lload 2
      // 8e: pop2
      // 8f: pop2
      // 90: invokestatic org/rusherhack/client/api/RusherHackAPI.getBindManager ()Lorg/rusherhack/client/api/bind/IBindManager;
      // 93: aload 0
      // 94: ldc2_w 2390532829294904612
      // 97: lload 2
      // 98: pop2
      // 99: pop2
      // 9a: invokevirtual com/google/gson/JsonElement.getAsJsonPrimitive ()Lcom/google/gson/JsonPrimitive;
      // 9d: ldc2_w 2390987346422104449
      // a0: lload 2
      // a1: pop2
      // a2: pop2
      // a3: invokevirtual com/google/gson/JsonPrimitive.getAsString ()Ljava/lang/String;
      // a6: ldc2_w 2391244959426840068
      // a9: lload 2
      // aa: pop2
      // ab: pop2
      // ac: checkcast java/lang/String
      // af: invokeinterface org/rusherhack/client/api/bind/IBindManager.parseKey (Ljava/lang/String;)Lorg/rusherhack/core/bind/key/IKey; 2
      // b4: ldc2_w 2390290607034635452
      // b7: lload 2
      // b8: pop2
      // b9: pop2
      // ba: invokevirtual org/rusherhack/core/setting/Setting.setValue (Ljava/lang/Object;)V
      // bd: bipush 4
      // be: bipush 5
      // bf: ixor
      // c0: dup
      // c1: dup
      // c2: pop2
      // c3: ireturn
   }

   public IKey parseValue(String var1, boolean var2) {
      long var3 = a ^ 53964198611740L;
      BindSetting var8 = this;
      long var9 = -7021624822793033884L;
      IBindManager var10 = RusherHackAPI.getBindManager();
      long var10002 = -7022169407877924441L;
      IKey var7 = var10.parseKey(var1);

      try {
         if (var2) {
            var10002 = -7021303016300598497L;
            var8.setValue(var7);
         }

         return var7;
      } catch (class_151 var5) {
         long var10001 = -7025019874809946356L;
         throw a(var5);
      }
   }

   @Override
   public String getDisplayValue() {
      long var1 = a ^ 110065527179637L;
      long var10001 = 6694165499011352056L;
      IKey var10000 = (IKey)this.getValue();
      var10001 = 6695589161358649660L;
      return var10000.getDisplayLabel();
   }

   static {
      a();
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
               case 0 -> 59;
               case 1 -> 43;
               case 2 -> 35;
               case 3 -> 30;
               case 4 -> 50;
               case 5 -> 23;
               case 6 -> 15;
               case 7 -> 58;
               case 8 -> 7;
               case 9 -> 42;
               case 10 -> 54;
               case 11 -> 10;
               case 12 -> 3;
               case 13 -> 39;
               case 14 -> 8;
               case 15 -> 21;
               case 16 -> 29;
               case 17 -> 37;
               case 18 -> 48;
               case 19 -> 4;
               case 20 -> 38;
               case 21 -> 16;
               case 22 -> 49;
               case 23 -> 46;
               case 24 -> 25;
               case 25 -> 14;
               case 26 -> 28;
               case 27 -> 9;
               case 28 -> 18;
               case 29 -> 1;
               case 30 -> 52;
               case 31 -> 44;
               case 32 -> 0;
               case 33 -> 53;
               case 34 -> 60;
               case 35 -> 24;
               case 36 -> 41;
               case 37 -> 19;
               case 38 -> 11;
               case 39 -> 26;
               case 40 -> 2;
               case 41 -> 40;
               case 42 -> 32;
               case 43 -> 63;
               case 44 -> 47;
               case 45 -> 20;
               case 46 -> 34;
               case 47 -> 61;
               case 48 -> 36;
               case 49 -> 5;
               case 50 -> 12;
               case 51 -> 33;
               case 52 -> 45;
               case 53 -> 57;
               case 54 -> 17;
               case 55 -> 27;
               case 56 -> 62;
               case 57 -> 13;
               case 58 -> 51;
               case 59 -> 6;
               case 60 -> 55;
               case 61 -> 22;
               case 62 -> 31;
               default -> 56;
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
      c[0] = "\u0012\br~aH\u000e\u0012p\"{\\\u001e\u0011;3\u007fT\u0018\u0014a~rM\u0014Tf5gI\u0014\u0014r~QT\u0013\u001eF5gI\u0014\u0014r";
      c[1] = "u:\u000b\u001f)W~5\u001aPTOm2\u0013\u0019";
      c[2] = boolean.class;
      h[2] = "java/lang/Boolean";
      c[3] = ".^Y~nA2D[\"tU\"G\u00103sF$\u0002\\9rPoG[)2}\nIG";
      c[4] = "3\u0005u]w^/\u001fw\u0001mJ?\u001c<\u0010jY9Ya\u0016q_5\u0019u]VN(\u0003{\u001db";
      c[5] = "EL!W\nrNC0\u0018k|EH4B";
      c[6] = "\u0006\u0019yvNY\u001a\u0003{*TM\n\u00000;PE\f\u0005jv]\\\u0000EL-OD\f\u0019V9_G(;W";
      c[7] = "Z/\\<&wF5^`<cV6\u0015q8kP3O<5r\\sY{:f\u001b\u0014y{:fx<Us3gG";
      c[8] = "{oX\u0017\\\u0016guZKF\u0002wv\u0011ZB\nqsK\u0017O\u0013}3L\\Z\u0017}sX\u0017m\fxrMjK\u0017`tQ^";
      c[9] = void.class;
      h[9] = "java/lang/Void";
      c[10] = "%\u0001\f^\u001bT)\t\r\u0015R\\5\u0001\u000f^6H)\u0000$\u001c\u0019V#\u0000\u0015";
      c[11] = "3@?>E\u001a?H>u\f\u0012#@<>h\u0006?A\u0002bK\u00189[;fG";
      c[12] = "{\u0017\u0007\u001b\u00053{\u0017\u0010G\t<a\\\u0010Y\t)f-B\u0000Y";
      c[13] = "\u001ec/L%9\u0000k5\u0003m9\u001aa-Dd\"ZA6Cx9\u0019g+";
      c[14] = "`\\e0NJkSt\u007f2SdSr3\fC";
      c[15] = "$8~C\u0018\u0012:0d\fP\u0012 :|KY\t`\u001bgMZ\u0002/7[WF\u0017\"0mP";
      c[16] = "gYTO\u001e}iFH&Yey\\IxHh~J$\u001f\u001fh<HF^\u001d||'\u001d@BpqH^\u001f]2\u0003\u001d\u001aY\u001d0eGVM^\f";
      c[17] = "JHVfp9OENjM'\u001bRuy+$3GYq\"%\f.\u0002s-$O\u0015T\"s'v";
      c[18] = "iPK(W#=\b\u001c&1˟T\u000f\u001e'\u000e\"6N\u001c3NM";
      c[19] = "\u0017HH\\v)\u0019WT5.>8VQS&5s\u0007Z\f2'\u0016VYR4X\u0017HH\\v)\u0019WT5";
      c[20] = "\bJ%:\u0017oZXq'l}^_F\"\b{^##0\u0016z\u000bG!:\u0000a3\u001drp\u0010?XSe*\u0006\u0006";
      c[21] = "Ht#k\u007f\u0014\u001afwv\u0004\u0012\u001ea@s`\u0000\u001e\u001d%a~\u0001Ky'kh\u001as";
      c[22] = "k\u001d\u0000]qH-@UW\nG/a\u0011Ql~.B\u000fWvG*Nj\u000flE(Q\u0005L3Zj#";
      c[23] = "t\\\u0012\u00070n2\u0001G\rKo&\u001e1\u0017\t{,\u0004 \u0016*e*\u001e\u0019\u0012&\u0000t\u001fE\u00050ow\u0013\u0018\u0011K";
      c[24] = "\b\f]Qh?\u000b\u0000\u0000E\u00131L*\u001cBr6XqY^p,E\u001e\u001a\u0001on7";
      c[25] = "teMr{\u001a\"4\u0013qBY tVs\u0001L8\u000e\u0014 &\u001e&lU\"2^I4\u0013a~\u001d/n_u=!";
      c[26] = "F;\u001bX\u0014lH$\u00071Pp^\u0005\n]GpDERWHaP*\u0011\bW#\"!\u0015AB\"S/\n]+";
      c[27] = "I\n\u0017$]\u0007\u0013F\u0003ga\u000e\u001eH,q\u000b\f\u00174Q~\u0002\u001d\u0001[\u0012!\u001d_s\rV|^\u000e\u0011LTh\u001ea";
      c[28] = "A+YS1\"O4E:u>Y\u000bHAo9D1HF\u007fSL6\u0016\u0002rj\u0019hT\u0002\u000e7[%@\u0005\u007f9D9)";
      c[29] = "\\S,<c\u0010__q(\u0018\u0010\u000eRX.C\u0003\u0019Ow:\u0018F]J.:z\u0007_^nU";
      c[30] = "\u001a\r\u001bm'\u0002\u0014\u0012\u0007\u0004c\u001e\u0002?\u0006\u007fs\t\u001f\u000b\u0017e\u007f\u0015~JU`'\u001c\u001c\u000bWtgs\u001a\r\u001bm'\u0002\u0014\u0012\u0007\u0004";
      c[31] = "d\u00154d\u0018\u000fj\n(\r@\u0018K\u000b-kH\u0013\u0000\u0002{<K\u0005y\u000b9t[~d\u00154d\u0018\u000fj\n(\r";
      c[32] = "C$8\u0007\u0002*M;$nF6[\u0001(\t@?K\u0001%\u0014\\2C;:\u0003=bA94\u001cR!\u001e&vnY%W3w\u001fW:KZ";
      c[33] = "@6\u007fYM\u0004N)c0\u001bu\u00143q\b\u0000NU:\u007f_rE_67BI\u0004V8`0";
      c[34] = "ai':wY;%3yKP6+\u0014g0G?>)B\"U63X?u[d8:~wO$W";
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
               var12 = b(385849941895500L, 0L);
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
               var23 = b(385849941895500L, 0L);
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
               var23 = b(385849941895500L, 0L);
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
         if (var8 != 224 && var8 != 'q' && var8 != 232 && var8 != 'D') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'V') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'F') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 224) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'q') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 232) {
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
         throw new RuntimeException("org/rusherhack/client/api/setting/BindSetting" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
