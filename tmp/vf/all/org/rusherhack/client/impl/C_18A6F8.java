package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1299;
import net.minecraft.class_151;
import org.rusherhack.client.api.utils.registry.EntityTypeRegistry;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class C_18A6F8 implements IArg<class_1299<?>> {
   private static final long a = C_D10D50.a(-3568774634427188084L, -7935470342618118108L, MethodHandles.lookup().lookupClass()).a(174419893377678L);
   private static final String c;
   private static final Object[] d = new Object[27];
   private static final String[] e = new String[27];

   public class_1299<?> ի(CommandProcessingSink param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_18A6F8.a J
      // 03: ldc2_w 92954032573924
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 3445225979136691826
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_4E6970.å ()Z
      // 11: istore 5
      // 13: aload 0
      // 14: aload 2
      // 15: astore 0
      // 16: astore 2
      // 17: aload 0
      // 18: ldc2_w 3445090716017639544
      // 1b: lload 3
      // 1c: pop2
      // 1d: pop2
      // 1e: checkcast java/lang/String
      // 21: invokestatic org/rusherhack/client/api/utils/registry/EntityTypeRegistry.getEntityTypes (Ljava/lang/String;)[Lnet/minecraft/class_1299;
      // 24: dup
      // 25: astore 1
      // 26: iload 5
      // 28: ifeq 5f
      // 2b: arraylength
      // 2c: ifne 5e
      // 2f: goto 3f
      // 32: ldc2_w 3445009381236748900
      // 35: lload 3
      // 36: pop2
      // 37: pop2
      // 38: checkcast net/minecraft/class_151
      // 3b: invokestatic org/rusherhack/client/impl/C_18A6F8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e: athrow
      // 3f: new org/rusherhack/core/command/exceptions/ArgumentException
      // 42: dup
      // 43: aload 0
      // 44: getstatic org/rusherhack/client/impl/C_18A6F8.c Ljava/lang/String;
      // 47: swap
      // 48: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 4d: invokespecial org/rusherhack/core/command/exceptions/ArgumentException.<init> (Ljava/lang/String;)V
      // 50: athrow
      // 51: ldc2_w 3445009381236748900
      // 54: lload 3
      // 55: pop2
      // 56: pop2
      // 57: checkcast net/minecraft/class_151
      // 5a: invokestatic org/rusherhack/client/impl/C_18A6F8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5d: athrow
      // 5e: aload 1
      // 5f: bipush 3
      // 60: bipush 4
      // 61: iand
      // 62: bipush 1
      // 63: dup
      // 64: pop2
      // 65: aaload
      // 66: areturn
   }

   @Override
   public List<String> getSuggestions(CommandProcessingSink var1, CommandData$ArgumentData var2, String var3) {
      long var4 = a ^ 89078149307847L;
      long var10000 = -5379597633446319L;
      boolean var11 = C_4E6970.å();
      ArrayList var10 = new ArrayList();
      boolean var6 = var11;
      var10000 = -5339986444626764L;
      long var10001 = -5741316183041920L;
      Set var13 = EntityTypeRegistry.ENTITY_TYPES.keySet();
      var10001 = -5185156209054384L;
      Iterator var9 = var13.iterator();

      while (true) {
         var10001 = -5072115791783752L;
         if (!var9.hasNext()) {
            break;
         }

         var10001 = -4941089976395539L;
         String var7;
         String var14 = var7 = (String)var9.next();

         label25: {
            try {
               long var10002 = -5006261170505054L;
               String var20 = var3.toLowerCase();
               var10002 = -5446007871323189L;
               boolean var15 = var14.contains(var20);
               if (!var6) {
                  break label25;
               }

               if (!var15) {
                  continue;
               }
            } catch (class_151 var8) {
               var10001 = -5589602712362425L;
               throw a(var8);
            }

            long var22 = -5261446784222821L;
            var10.add(var7);
         }

         if (!var6) {
            break;
         }
      }

      return var10;
   }

   static {
      b();
      long var0 = a ^ 50455186458920L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("Þ·`ûPWÖ\t\u0012ÒvÅ\u001e¤\u0018Í".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      c = var5;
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

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      } else {
         Object var5 = d[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 55;
               case 1 -> 32;
               case 2 -> 19;
               case 3 -> 28;
               case 4 -> 9;
               case 5 -> 30;
               case 6 -> 59;
               case 7 -> 29;
               case 8 -> 62;
               case 9 -> 3;
               case 10 -> 14;
               case 11 -> 6;
               case 12 -> 51;
               case 13 -> 4;
               case 14 -> 26;
               case 15 -> 46;
               case 16 -> 54;
               case 17 -> 7;
               case 18 -> 48;
               case 19 -> 15;
               case 20 -> 56;
               case 21 -> 31;
               case 22 -> 2;
               case 23 -> 25;
               case 24 -> 43;
               case 25 -> 12;
               case 26 -> 21;
               case 27 -> 34;
               case 28 -> 23;
               case 29 -> 5;
               case 30 -> 24;
               case 31 -> 27;
               case 32 -> 37;
               case 33 -> 58;
               case 34 -> 18;
               case 35 -> 41;
               case 36 -> 40;
               case 37 -> 20;
               case 38 -> 1;
               case 39 -> 44;
               case 40 -> 17;
               case 41 -> 45;
               case 42 -> 42;
               case 43 -> 8;
               case 44 -> 22;
               case 45 -> 47;
               case 46 -> 10;
               case 47 -> 57;
               case 48 -> 39;
               case 49 -> 0;
               case 50 -> 49;
               case 51 -> 50;
               case 52 -> 61;
               case 53 -> 63;
               case 54 -> 33;
               case 55 -> 16;
               case 56 -> 36;
               case 57 -> 11;
               case 58 -> 52;
               case 59 -> 35;
               case 60 -> 60;
               case 61 -> 53;
               case 62 -> 38;
               default -> 13;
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

            e[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      d[0] = "z[\u0011\u0004 2dS\u000bKB.cN";
      d[1] = "6I\u001dvv\b=F\f9\u0017\u00066M\bc";
      d[2] = boolean.class;
      e[2] = "java/lang/Boolean";
      d[3] = "w1F\tgwk+DU}c{(\u000fDyk}-U\ttrqmTS|nkmSBrkk7S^;Gv7HSlVa3Dupeq0UUl";
      d[4] = "\fOo=\u0011)\u0012Gurr=\u0016";
      d[5] = "\u001bQr\u0000/\u0004\u0005YhOH\u0005\u0014Be\u0015n\u0003";
      d[6] = "8LJ$\u001fj3C[kbr DR\"";
      d[7] = "\u000b{\u00179|\u000f\u0015s\rv\u0001\u001f\u0015";
      d[8] = "\u0011||UD\r\rf~\t^\u0019\u001de5\u0018Z\u0011\u001b`oU_\u0015\u000eb5ϛ";
      d[9] = "0~F\u00189?0~QD50*5QZ5%-D\u0003\u0003e";
      d[10] = " ]XVj*<GZ\np>,D\u0011\u001bt6*AKVq2?C\u0011Ӝ";
      d[11] = "$k&%7v/d7jZr/x\u0003!ho+d3!";
      d[12] = "cDRRLLUaRR[\u0010YnH\u0019[\u000eY{Oh\tP\u00011\u0007";
      d[13] = "dl8GaZxv:\u001b{Nhuq\n|]n0<\u0006~Bjp;Gc]d}:\u001a`Feyq*|Bf\u007f1\rC]d}:\u001a`Fey\f\u0000}D";
      d[14] = ";-R\b$0;-ET(?!fEJ(*&\u0017\u0017\u0014p`";
      d[15] = "JOi;l\u0007\tCzl\u0011X\u001cRYjm;LAi?\u007fZ\u001cY3e\u0011";
      d[16] = "EEgyFO\u0002\u001enz \u001b\u0012SMx\\\u0015\u0003^\\oX\u0019\u0004/<z\u0010\u0004\u001fHqz^K\u007f\u001fx.EE\u0002Qcp\u001ct";
      d[17] = "\u000b\tD\u0015z\u0011KIH\u001c\u0003\u001e6O\\\u0004l\u0015N\u001a\u0002Bzw\b\u0017F\u0017a\u000f]I\u0000\u0001\u0003";
      d[18] = "Rm>k-u\u000ftpa\u0012õm?7s( T9>t,\u0018";
      d[19] = ">\u0000M\u007f/\u001ds\u0000\u00030O\u0011e\u0002\u0001f.\u001cydM6/\u0004r\u000f\u0013c.\u0016\u0002]\u0006vuB;[\u000fqqz";
      d[20] = "\u001aA o'\u0000B]`V/Q\u0016/ki=\u0001KAq8!=CTil~\u0004E]nhF";
      d[21] = "KO)D/t\f\u0014 GI\u00027y\u000f\u007f\u0018\u0018-t\u0016n\u0012OJI%\u001f4s\tE6H";
      d[22] = "\u0016Ny_\n_BI(_2TDU\u0000XBH-\u0017=L\b\f\u0014\u00114K\f4";
      d[23] = "\ba\u0004n\u0019{Xy^4w{In\u0015?\u000b}O\u0003T6Hp\rh\u00001\u0019p5";
      d[24] = "4\u0012\u0010s\u0001\u000b`\u0015As9\u0006b\u0002S\u0019B_tN\u001ewX\u000ehr";
      d[25] = "\u000f\u001f-T`'B\u001fc\u001b\u0000<T?z[m:x\u0012fI\u0000|WKmDg1W\u0005\"$";
      d[26] = "\u001at\u0011^\"5Z4\u001dW[\u0530'=S\u000fclE1\rT5S\u001bh_C;4Vh\u0011\f[:Lv\u000b\bf-\\0U3";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4]);
            d[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = e[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               d[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     d[var4] = var13;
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
               var12 = f(79600834167828L, 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = e[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               d[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(79600834167828L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     d[var4] = var19;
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
               var23 = f(79600834167828L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 197 && var8 != 213 && var8 != 208 && var8 != 253) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 220) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'f') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 197) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 213) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 208) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_18A6F8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
