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
import net.minecraft.class_151;
import net.minecraft.class_1792;
import org.rusherhack.client.api.utils.registry.ItemRegistry;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class C_B2BB85 implements IArg<class_1792> {
   private static final long a = C_D10D50.a(8809066542008843252L, 6455377818960592759L, MethodHandles.lookup().lookupClass()).a(256988842192266L);
   private static final String c;
   private static final Object[] d = new Object[27];
   private static final String[] e = new String[27];

   public class_1792 ȃ(CommandProcessingSink param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_B2BB85.a J
      // 03: ldc2_w 34031384205745
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -7590204866996626820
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
      // 18: ldc2_w -7589819444969000613
      // 1b: lload 3
      // 1c: pop2
      // 1d: pop2
      // 1e: checkcast java/lang/String
      // 21: invokestatic org/rusherhack/client/api/utils/registry/ItemRegistry.getItems (Ljava/lang/String;)[Lnet/minecraft/class_1792;
      // 24: dup
      // 25: astore 1
      // 26: iload 5
      // 28: ifeq 5f
      // 2b: arraylength
      // 2c: ifne 5e
      // 2f: goto 3f
      // 32: ldc2_w -7590093013472343327
      // 35: lload 3
      // 36: pop2
      // 37: pop2
      // 38: checkcast net/minecraft/class_151
      // 3b: invokestatic org/rusherhack/client/impl/C_B2BB85.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e: athrow
      // 3f: new org/rusherhack/core/command/exceptions/ArgumentException
      // 42: dup
      // 43: aload 0
      // 44: getstatic org/rusherhack/client/impl/C_B2BB85.c Ljava/lang/String;
      // 47: swap
      // 48: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 4d: invokespecial org/rusherhack/core/command/exceptions/ArgumentException.<init> (Ljava/lang/String;)V
      // 50: athrow
      // 51: ldc2_w -7590093013472343327
      // 54: lload 3
      // 55: pop2
      // 56: pop2
      // 57: checkcast net/minecraft/class_151
      // 5a: invokestatic org/rusherhack/client/impl/C_B2BB85.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5d: athrow
      // 5e: aload 1
      // 5f: bipush 2
      // 60: bipush 5
      // 61: iand
      // 62: bipush 1
      // 63: dup
      // 64: pop2
      // 65: aaload
      // 66: areturn
   }

   @Override
   public List<String> getSuggestions(CommandProcessingSink var1, CommandData$ArgumentData var2, String var3) {
      long var4 = a ^ 9504390279415L;
      long var10000 = -5564953701977286L;
      boolean var11 = C_4E6970.å();
      ArrayList var10 = new ArrayList();
      boolean var6 = var11;
      var10000 = -4975191162565093L;
      long var10001 = -5534479776568498L;
      Set var13 = ItemRegistry.ITEMS.keySet();
      var10001 = -5090638364887988L;
      Iterator var9 = var13.iterator();

      while (true) {
         var10001 = -5303516370745270L;
         if (!var9.hasNext()) {
            break;
         }

         var10001 = -5056909334385665L;
         String var7;
         String var14 = var7 = (String)var9.next();

         label25: {
            try {
               long var10002 = -4843767695403999L;
               String var20 = var3.toLowerCase();
               var10002 = -5360691985271918L;
               boolean var15 = var14.contains(var20);
               if (!var6) {
                  break label25;
               }

               if (!var15) {
                  continue;
               }
            } catch (class_151 var8) {
               var10001 = -5483500130933849L;
               throw a(var8);
            }

            long var22 = -5224839523056525L;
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
      long var0 = a ^ 66008332637350L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("©·\u0082â\u001b\u0007úª¬Ç\u009d\u001bA¶IZ".getBytes("ISO-8859-1"));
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
               case 0 -> 37;
               case 1 -> 40;
               case 2 -> 24;
               case 3 -> 20;
               case 4 -> 26;
               case 5 -> 28;
               case 6 -> 14;
               case 7 -> 4;
               case 8 -> 48;
               case 9 -> 43;
               case 10 -> 12;
               case 11 -> 23;
               case 12 -> 8;
               case 13 -> 50;
               case 14 -> 45;
               case 15 -> 21;
               case 16 -> 33;
               case 17 -> 3;
               case 18 -> 9;
               case 19 -> 18;
               case 20 -> 19;
               case 21 -> 34;
               case 22 -> 39;
               case 23 -> 44;
               case 24 -> 53;
               case 25 -> 27;
               case 26 -> 54;
               case 27 -> 25;
               case 28 -> 56;
               case 29 -> 38;
               case 30 -> 52;
               case 31 -> 17;
               case 32 -> 41;
               case 33 -> 10;
               case 34 -> 22;
               case 35 -> 7;
               case 36 -> 11;
               case 37 -> 61;
               case 38 -> 47;
               case 39 -> 46;
               case 40 -> 6;
               case 41 -> 0;
               case 42 -> 51;
               case 43 -> 59;
               case 44 -> 1;
               case 45 -> 5;
               case 46 -> 13;
               case 47 -> 31;
               case 48 -> 62;
               case 49 -> 49;
               case 50 -> 36;
               case 51 -> 35;
               case 52 -> 2;
               case 53 -> 42;
               case 54 -> 30;
               case 55 -> 57;
               case 56 -> 16;
               case 57 -> 58;
               case 58 -> 63;
               case 59 -> 60;
               case 60 -> 32;
               case 61 -> 29;
               case 62 -> 15;
               default -> 55;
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
      d[0] = "~?\f\u0019X`b%\u000eEBtr&ETF|t#\u001f\u0019Kexc\u001eCCybc\u0019RM|b9\u0019N\u0004\\e(\u0006eOrx>\u001fES";
      d[1] = "\u0016r\b\r\u0012/\u001d}\u0019Bo7\u000ez\u0010\u000b";
      d[2] = "J\u0015%\bE<|0%\bR`p??CR~p*82\u0000%(kp";
      d[3] = "kA)~V\u0003w[+\"L\u0017gX`3H\u001fa]:~M\u001bt_`Ӵ";
      d[4] = boolean.class;
      e[4] = "java/lang/Boolean";
      d[5] = "\u0017L\u001e\u001a\tM\u000bV\u001cF\u0013Y\u001bUWW\u0017Q\u001dP\r\u001a\u0012U\bRWԱ";
      d[6] = "jpJH\u000e!jp]\u0014\u0002.p;]\n\u0002;wJ\u000fSR";
      d[7] = "yho6\u000f\rg`uym\u0011`}";
      d[8] = "g?A&XYl0Pi9Wg;T3";
      d[9] = "`']L\ne~/G\u0003mdo4JYKb";
      d[10] = "0Ws\u0016\n\u0019._iYi\r*";
      d[11] = "\u007f*$\r\u0011\fa\">Bl\u001ca";
      d[12] = "K{\u000f\"~1@t\u001em\u00135@h*&!(Dt\u001a&";
      d[13] = "\u001b>&Nz\\\u0007$$\u0012`H\u0017'o\u0003g[\u0011b\"\u000feD\u0015\"%Nx[\u001b/$\u0013{@\u001a+o#gD\u0019-/\u0004X[\u001b/$\u0013{@\u001a+\u0012\tfB";
      d[14] = "\u001aA\t\u0011\ft\u001aA\u001eM\u0000{\u0000\n\u001eS\u0000n\u0007{L\bX/";
      d[15] = "L*~DW\u0016\b:t\u0006iȣw`\"B\u001bE\u0015){W\b(Ni/^WYJl(PiAJ8t\u0001XPGm|:";
      d[16] = "JmZ\u001aD\u0000\f;\fJt\u0012\u0018,n\u0019\bqEdY\u001bMJD'E\nt";
      d[17] = "=<\u0016v\u001c\u00078.]c\u007fÕ\u0007d\u0007l\u0003\u00046%\u0014o\u00118";
      d[18] = "\bQ\\R_2\fT[\\a(V\u000fK_\u0000%Ji\u0007L\u000e:J\u001b\f\\_31R\\T\u001d\u007f\u0000\u0013OW\u000fC";
      d[19] = "\f\u001a\u0018CO&H\n\u0012\u0001qq7]^]N'P\u001eK_\u000b\u0018\u000b\u001dB\u0002N\u007fH\b@Gq";
      d[20] = "W\u001e\u0013{\u001fx\u0014G\u0010'{v\u0006Np{\u0004e\b^Hv\u0005$[\"K-\u0019cV\u0013\n>\u001aqj";
      d[21] = "Sg5\u007fT~P#gpdw\u0004gKv\u0014km'fy\u0018+\\fuz\n\u0017";
      d[22] = "#s+0<)\"07!\u0005so'=6yuiJy$=v##z`oy\u0013";
      d[23] = "\u0015N\u0005\\\u001a`PH\u00152H0T3\t_B&(KMYCcYOH^M]\u0011\u000f\u001f\u000b\u0018:Y\u000f\u0019R'";
      d[24] = "E\u0001`={k\u0000\u0007pS\u0007\n5xKSyf\u0017S \"?0A\u0003";
      d[25] = "R$;#5\u001dQ`i,\u0005\u0012\u0001/\u007fG8\u000b\u0016=\u007f\u007f5\nWn\u0003";
      d[26] = "\u0005m\u0007Oa0\u0001h\u0000A_=[\u0011\u000bT2;w<\u0017F_x\u0004>\b\u0015.|\u00019\u0006+";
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
               var12 = f(600234245608293L, 0L);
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
               var23 = f(600234245608293L, 0L);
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
               var23 = f(600234245608293L, 0L);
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
         if (var8 != 'j' && var8 != 'U' && var8 != 'h' && var8 != 218) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Q') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 241) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'j') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'U') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'h') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_B2BB85" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
