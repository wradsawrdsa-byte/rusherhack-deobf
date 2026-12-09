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
import net.minecraft.class_2248;
import org.rusherhack.client.api.utils.registry.BlockRegistry;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class C_3A31B8 implements IArg<class_2248> {
   private static final long a = C_D10D50.a(-7819788337715550905L, 7911352989580793382L, MethodHandles.lookup().lookupClass()).a(103891640529474L);
   private static final String c;
   private static final Object[] d = new Object[27];
   private static final String[] e = new String[27];

   @Override
   public List<String> getSuggestions(CommandProcessingSink var1, CommandData$ArgumentData var2, String var3) {
      long var4 = a ^ 19332581047864L;
      ArrayList var10 = new ArrayList();
      long var10000 = -5389028763835652L;
      boolean var11 = C_4E6970.å();
      long var10001 = -5139995946316785L;
      long var10002 = -5716177315059629L;
      Set var14 = BlockRegistry.BLOCKS.keySet();
      var10002 = -5070478869304003L;
      Iterator var9 = var14.iterator();
      boolean var6 = var11;

      while (true) {
         var10001 = -5324650973873517L;
         if (!var9.hasNext()) {
            break;
         }

         var10001 = -5031685580066777L;
         String var7;
         String var12 = var7 = (String)var9.next();

         label25: {
            try {
               var10002 = -4850105174425795L;
               String var18 = var3.toLowerCase();
               var10002 = -5439892188936777L;
               boolean var13 = var12.contains(var18);
               if (!var6) {
                  break label25;
               }

               if (!var13) {
                  continue;
               }
            } catch (class_151 var8) {
               var10001 = -5600050153622601L;
               throw a(var8);
            }

            var10002 = -5219119522058800L;
            var10.add(var7);
         }

         if (!var6) {
            break;
         }
      }

      return var10;
   }

   public class_2248 Ø(CommandProcessingSink param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_3A31B8.a J
      // 03: ldc2_w 106620422690526
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 6272014380654873114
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
      // 18: ldc2_w 6271846106471320157
      // 1b: lload 3
      // 1c: pop2
      // 1d: pop2
      // 1e: checkcast java/lang/String
      // 21: invokestatic org/rusherhack/client/api/utils/registry/BlockRegistry.getBlocks (Ljava/lang/String;)[Lnet/minecraft/class_2248;
      // 24: dup
      // 25: astore 1
      // 26: iload 5
      // 28: ifeq 5f
      // 2b: arraylength
      // 2c: ifne 5e
      // 2f: goto 3f
      // 32: ldc2_w 6271943787482045265
      // 35: lload 3
      // 36: pop2
      // 37: pop2
      // 38: checkcast net/minecraft/class_151
      // 3b: invokestatic org/rusherhack/client/impl/C_3A31B8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e: athrow
      // 3f: new org/rusherhack/core/command/exceptions/ArgumentException
      // 42: dup
      // 43: aload 0
      // 44: getstatic org/rusherhack/client/impl/C_3A31B8.c Ljava/lang/String;
      // 47: swap
      // 48: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 4d: invokespecial org/rusherhack/core/command/exceptions/ArgumentException.<init> (Ljava/lang/String;)V
      // 50: athrow
      // 51: ldc2_w 6271943787482045265
      // 54: lload 3
      // 55: pop2
      // 56: pop2
      // 57: checkcast net/minecraft/class_151
      // 5a: invokestatic org/rusherhack/client/impl/C_3A31B8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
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

   static {
      b();
      long var0 = a ^ 66518205817670L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("e4´ Oº\bð\u001d1xÖ<«¨\u001c".getBytes("ISO-8859-1"));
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
               case 0 -> 13;
               case 1 -> 43;
               case 2 -> 42;
               case 3 -> 55;
               case 4 -> 2;
               case 5 -> 53;
               case 6 -> 10;
               case 7 -> 30;
               case 8 -> 46;
               case 9 -> 40;
               case 10 -> 44;
               case 11 -> 1;
               case 12 -> 28;
               case 13 -> 49;
               case 14 -> 27;
               case 15 -> 39;
               case 16 -> 14;
               case 17 -> 59;
               case 18 -> 23;
               case 19 -> 45;
               case 20 -> 32;
               case 21 -> 41;
               case 22 -> 26;
               case 23 -> 25;
               case 24 -> 3;
               case 25 -> 8;
               case 26 -> 20;
               case 27 -> 61;
               case 28 -> 47;
               case 29 -> 57;
               case 30 -> 54;
               case 31 -> 33;
               case 32 -> 52;
               case 33 -> 63;
               case 34 -> 51;
               case 35 -> 6;
               case 36 -> 19;
               case 37 -> 29;
               case 38 -> 4;
               case 39 -> 56;
               case 40 -> 62;
               case 41 -> 24;
               case 42 -> 35;
               case 43 -> 0;
               case 44 -> 18;
               case 45 -> 22;
               case 46 -> 12;
               case 47 -> 21;
               case 48 -> 11;
               case 49 -> 9;
               case 50 -> 50;
               case 51 -> 60;
               case 52 -> 5;
               case 53 -> 16;
               case 54 -> 48;
               case 55 -> 34;
               case 56 -> 17;
               case 57 -> 7;
               case 58 -> 15;
               case 59 -> 38;
               case 60 -> 31;
               case 61 -> 37;
               case 62 -> 58;
               default -> 36;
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
      d[0] = ")'&_K`5=$\u0003Qt%>o\u0012U|#;5_Px69oȟ";
      d[1] = "\u000f^k\u0016=Y\u000f^|J1V\u0015\u0015|T1C\u0012d.\ra";
      d[2] = "={\u0016Q#o#s\f\u001eAs$n";
      d[3] = "2B\u0004\u0006TU9M\u0015I5[2F\u0011\u0013";
      d[4] = boolean.class;
      e[4] = "java/lang/Boolean";
      d[5] = "TW,\\\u0004\u000eHM.\u0000\u001e\u001aXNe\u0011\u001a\u0012^K?\\\u0017\u000bR\u000b>\u0006\u001f\u0017H\u000b9\u0017\u0011\u0012HQ9\u000bX9WJ(\u0019$\u001e\\L8\u0006\u0004\u0002";
      d[6] = "\u001ex$Rs\u0007\u0000p>\u001d\u0010\u0013\u0004";
      d[7] = "oX\u0011'\u0006DqP\u000bhaE`K\u00062GC";
      d[8] = "\n\u0014pXe4\u0001\u001ba\u0017\u0018,\u0012\u001ch^";
      d[9] = "HM% z.VE?o\u0007>V";
      d[10] = "N \u0002h\u001e$R:\u00004\u00040B9K%\u00008D<\u0011h\u0005<Q>KӢ";
      d[11] = "^OT\u0013\u0010jU@E\\}nU\\q\u0017OsQ@A\u0017";
      d[12] = "\u0002\u00129@\"p\u001e\b;\u001c8d\u000e\u000bp\r?w\bN=\u0001=h\f\u000e:@ w\u0002\u0003;\u001d#l\u0003\u0007p-?h\u0000\u00010\n\u0000w\u0002\u0003;\u001d#l\u0003\u0007\r\u0007>n";
      d[13] = "%\b/$t\u0004%\b8xx\u000b?C8fx\u001e82i8-U";
      d[14] = "n\u00144%\tjX14%\u001e6T>.n\u001e(T+)\u001fOv\u0001`a";
      d[15] = "\u0014B{\u001e`.\u0015Ay\u0002\u0005rE\r\u001d\u0016y\u0011\u0016\u0007yBa!Y\u0004&\u001e\u0005";
      d[16] = "h0C:4i;i\u0015<\u000b{9q97l\u007f7vsm4,/0\u0019(o$:\r\u001ah0.(a\u001ekyqT";
      d[17] = "lHy$,Vf\f8\u0019>.4O\u007fe)@3N=\"W\u00172\r~g9\u00103O9\u0019";
      d[18] = ",o\u0000@B\nc,\u0001\n,\u009b\u0013lV\tS\u0018loFHUv";
      d[19] = "h&s,\\6-}{9a71\u007f7>\u0000:-\u0019t&\n='wwoX`V\" l\u001e2)!0-\u0018\\";
      d[20] = "\u0007\u0018W++]\\\u0018E~\u0012OR\u0004)tvGD\nC s\u001d\\h\u0012%)YP\u0017\u00115h_>";
      d[21] = ",]e\u0010d!{\u000bw\u0002\\-x\u0016X\u0010,1\u0011VuF##nUe\u0007%M";
      d[22] = "a&~*~z.%!v\u001a+#0;zf-%]|#a'g1+us5_";
      d[23] = "\b293U\u0017[ko5j pHB\u00191j\b14?\u000fU\t26#";
      d[24] = "\u000e(\u001cF\u0015X\u0004l]{¾ _}\u001eC\u000b\u001c\u0013w\u0007\u0011n\u001eP(\u001cF\u0004[\u000b \t{_N\u0005q\u0015B\u001e\u001f\u0000-g";
      d[25] = "W\u0005|d@D\u0000SnvxN\u0007E{\tBL\u000bOec\u0016IQW\u0007";
      d[26] = "oF\u000fLkP*\u001d\u0007YVF6=PH;@\u001a\u0010LZV\u0004nAL\n<A5IY7";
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
               var12 = f(263833717526623L, 0L);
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
               var23 = f(263833717526623L, 0L);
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
               var23 = f(263833717526623L, 0L);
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
         if (var8 != 162 && var8 != 235 && var8 != 210 && var8 != 254) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 229) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'h') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 162) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 235) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 210) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_3A31B8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
