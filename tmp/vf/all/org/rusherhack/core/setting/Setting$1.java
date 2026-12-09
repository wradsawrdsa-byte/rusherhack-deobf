package org.rusherhack.core.setting;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.client.impl.render.C_1DE792;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class Setting$1 extends Setting$SettingCommand<Setting<T>> {
   private static final long a = C_D10D50.a(-1528161799111862137L, -6491128598982470701L, MethodHandles.lookup().lookupClass()).a(36497502171048L);
   private static final String c;
   private static final Object[] h = new Object[15];
   private static final String[] i = new String[15];

   public Setting$1(Setting var1, AbstractCommand var2, Setting var3) {
      super(var2, var3);
   }

   @CommandExecutor
   @CommandExecutor$Argument({"value"})
   private String Չ(Setting$ValueHolder var1) {
      long var2 = a ^ 19243188900171L;
      String var6 = c;
      long var10002 = 1027595468691720874L;
      Setting var10001 = super.setting;
      long var10003 = 1027443367292340283L;
      Object var10 = var1.value();
      var10003 = 1027495264815525731L;
      var10001.setValueObj(var10);
      long var8 = 1027686145801733513L;
      var6 = C_1DE792.Ǥ(var6);
      boolean var12 = true;
      Object[] var9 = new Object[2];
      boolean var13 = true;
      int var14 = 2 & 5;
      int var10005 = 1;
      long var16 = 1027595468691720874L;
      long var17 = 1027747092789182503L;
      var9[var14] = super.setting.getName();
      int var15 = 3 & 5;
      var10005 = 3 & 5;
      long var19 = 1027595468691720874L;
      long var20 = 1027539639422978276L;
      var9[var15] = super.setting.getDisplayValue();
      return b<"º">(var6, var9, 1027864639883070200L, var2);
   }

   static {
      c();
      long var0 = a ^ 110309134894988L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("î\u0081³êaî°W\u0081Ø°\n/\u008ew=".getBytes("ISO-8859-1"));
      String var5 = b(var4).intern();
      byte var10001 = -1;
      c = var5;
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

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 9;
               case 1 -> 27;
               case 2 -> 24;
               case 3 -> 17;
               case 4 -> 12;
               case 5 -> 37;
               case 6 -> 50;
               case 7 -> 49;
               case 8 -> 23;
               case 9 -> 43;
               case 10 -> 1;
               case 11 -> 21;
               case 12 -> 63;
               case 13 -> 54;
               case 14 -> 4;
               case 15 -> 44;
               case 16 -> 22;
               case 17 -> 13;
               case 18 -> 14;
               case 19 -> 31;
               case 20 -> 46;
               case 21 -> 34;
               case 22 -> 36;
               case 23 -> 2;
               case 24 -> 38;
               case 25 -> 7;
               case 26 -> 48;
               case 27 -> 0;
               case 28 -> 52;
               case 29 -> 59;
               case 30 -> 11;
               case 31 -> 16;
               case 32 -> 55;
               case 33 -> 32;
               case 34 -> 33;
               case 35 -> 53;
               case 36 -> 15;
               case 37 -> 57;
               case 38 -> 58;
               case 39 -> 40;
               case 40 -> 62;
               case 41 -> 42;
               case 42 -> 10;
               case 43 -> 3;
               case 44 -> 47;
               case 45 -> 8;
               case 46 -> 45;
               case 47 -> 51;
               case 48 -> 56;
               case 49 -> 18;
               case 50 -> 20;
               case 51 -> 5;
               case 52 -> 39;
               case 53 -> 41;
               case 54 -> 25;
               case 55 -> 29;
               case 56 -> 28;
               case 57 -> 35;
               case 58 -> 30;
               case 59 -> 26;
               case 60 -> 19;
               case 61 -> 60;
               case 62 -> 61;
               default -> 6;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      h[0] = "`#Sn5\u001f|9Q2/\u000bl:\u001a#(\u0018j\u007fG%3\u001ef?Sn\u0014\u000f{%]. ";
      h[1] = "\u001d\u0011#\bEY\u0016\u001e2G$W\u001d\u00156\u001d";
      h[2] = void.class;
      i[2] = "java/lang/Void";
      h[3] = "g2\u001cG{o{(\u001e\u001ba{k+U\nfhmn\b\f}na.\u001cGZ\u007f|4\u0012\u0007n>[%\u000f\u001d`to\u0003\u0014\u0004d{f$";
      h[4] = "VCP\u0004t\u0002JYRXn\u0016ZZ\u0019Ij\u001e\\_C\u0004o\u001aI]\u0019Xc\u0019]TE\u0004ԧ";
      h[5] = "uTK7Km~[Zx6um\\S1";
      h[6] = "\u000bQN\u001bZ&\u0017KLG@2\u0007H\u0007VG!\u0001\rZP\\'\rMN\u001b{6\u0010W@[Ow2BE@M\u001b\u000bOMPZ";
      h[7] = "$\\\u001fu3tQ|\u0014z\";0r\u001fq&aD";
      h[8] = "\u0010\u0000Q{!\"\u0012\tGeS<E\u0001HxS>S\\Uy<:G\u00065";
      h[9] = "~b\u0013\n\u0017ev:\u001akPa`Z\u0003\u000fVa[n\bkWs%d\u0006\u0004Sg\u007f\u0004PRE3ce\u0003\u0015Dr\u001c";
      h[10] = "\u0017,D\u0015W\u001b\u001ftMt\u0004\u001f\t\u0006\\\u000f\u0013\u0016\u001c;c\u001d\u000f\u000f\u0018J\u0001OQM\u000f;L\u000b\u0013Bu";
      h[11] = "X;(\u0019\u0005z]f<\u0015c?\u000f&+D\u0005+b81\\\u0002x\u000b0iU";
      h[12] = "HC\b>#1\u0013\u0007A?\u001bơsB\u0003;$7\u0002\u000fGy+MOE\u0002>a<\u0002\u0001@1\u001b";
      h[13] = "MpB,B E(KM\u0011$SPR(\u0013I\u0013-\u0001r\u00048^iC}~";
      h[14] = ">\u0016\u001d\u0012\u0013isR_\u001diveWBD\u0015\u0018>\u0016\u001d\u0012\u0013isR_\u001di%=@]V\u0004`d@\u0016-U#8\u0012]\\\u0018gz\u001d'";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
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
               var12 = j(84323067888980L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(84323067888980L, 0L);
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
                     h[var4] = var19;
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
               var23 = j(84323067888980L, 0L);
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
         if (var8 != 'j' && var8 != 252 && var8 != 'x' && var8 != 't') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 221) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 186) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'j') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 252) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'x') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/setting/Setting$1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
