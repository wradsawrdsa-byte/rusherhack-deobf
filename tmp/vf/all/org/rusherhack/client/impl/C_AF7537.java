package org.rusherhack.client.impl;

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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_243;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class C_AF7537 extends Command {
   private static String Ӵ;
   private static final long b = C_D10D50.a(-5124882858913165722L, -5639616912200830877L, MethodHandles.lookup().lookupClass()).a(162058076074874L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[33];
   private static final String[] i = new String[33];

   @CommandExecutor
   @CommandExecutor$Argument({"value"})
   public String ԍ(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_AF7537.b J
      // 03: ldc2_w 68761250075894
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 28120561290831066
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_AF7537.ʇ ()Ljava/lang/String;
      // 11: astore 5
      // 13: ldc2_w 30427809542755710
      // 16: lload 3
      // 17: pop2
      // 18: pop2
      // 19: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1c: aload 5
      // 1e: ifnull 56
      // 21: ldc2_w 27615665527425974
      // 24: lload 3
      // 25: pop2
      // 26: pop2
      // 27: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 2a: ifnull 77
      // 2d: goto 3d
      // 30: ldc2_w 27425686659808705
      // 33: lload 3
      // 34: pop2
      // 35: pop2
      // 36: checkcast net/minecraft/class_151
      // 39: invokestatic org/rusherhack/client/impl/C_AF7537.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c: athrow
      // 3d: ldc2_w 30427809542755710
      // 40: lload 3
      // 41: pop2
      // 42: pop2
      // 43: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 46: goto 56
      // 49: ldc2_w 27425686659808705
      // 4c: lload 3
      // 4d: pop2
      // 4e: pop2
      // 4f: checkcast net/minecraft/class_151
      // 52: invokestatic org/rusherhack/client/impl/C_AF7537.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 55: athrow
      // 56: ldc2_w 27500695076594795
      // 59: lload 3
      // 5a: pop2
      // 5b: pop2
      // 5c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 5f: aload 5
      // 61: ifnull b3
      // 64: ifnonnull a1
      // 67: goto 77
      // 6a: ldc2_w 27425686659808705
      // 6d: lload 3
      // 6e: pop2
      // 6f: pop2
      // 70: checkcast net/minecraft/class_151
      // 73: invokestatic org/rusherhack/client/impl/C_AF7537.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 76: athrow
      // 77: new org/rusherhack/core/command/exceptions/ValidationException
      // 7a: dup
      // 7b: sipush 5583
      // 7e: ldc2_w 6131217533584758632
      // 81: lload 3
      // 82: lxor
      // 83: pop2
      // 84: pop
      // 85: ldc "You must be in-game to use this command."
      // 87: ldc2_w 27658703794239356
      // 8a: lload 3
      // 8b: pop2
      // 8c: pop2
      // 8d: checkcast java/lang/String
      // 90: invokespecial org/rusherhack/core/command/exceptions/ValidationException.<init> (Ljava/lang/String;)V
      // 93: athrow
      // 94: ldc2_w 27425686659808705
      // 97: lload 3
      // 98: pop2
      // 99: pop2
      // 9a: checkcast net/minecraft/class_151
      // 9d: invokestatic org/rusherhack/client/impl/C_AF7537.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a0: athrow
      // a1: ldc2_w 30427809542755710
      // a4: lload 3
      // a5: pop2
      // a6: pop2
      // a7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // aa: ldc2_w 27500695076594795
      // ad: lload 3
      // ae: pop2
      // af: pop2
      // b0: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // b3: dload 1
      // b4: d2f
      // b5: ldc2_w 27734460675933283
      // b8: lload 3
      // b9: pop2
      // ba: pop2
      // bb: invokevirtual net/minecraft/class_1297.method_36456 (F)V
      // be: sipush 10024
      // c1: ldc2_w 7433369810698724750
      // c4: lload 3
      // c5: lxor
      // c6: pop2
      // c7: pop
      // c8: ldc "<enc:57c06659>"
      // ca: ldc2_w 27518439084262398
      // cd: lload 3
      // ce: pop2
      // cf: pop2
      // d0: checkcast java/lang/String
      // d3: invokestatic org/rusherhack/core/command/CommandUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // d6: bipush 2
      // d7: bipush 3
      // d8: ixor
      // d9: dup
      // da: dup
      // db: pop2
      // dc: anewarray 100
      // df: bipush 1
      // e0: dup
      // e1: pop2
      // e2: dup
      // e3: bipush 3
      // e4: bipush 2
      // e5: ishr
      // e6: bipush 1
      // e7: dup
      // e8: pop2
      // e9: dload 1
      // ea: ldc2_w 27289943676971084
      // ed: lload 3
      // ee: pop2
      // ef: pop2
      // f0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // f3: aastore
      // f4: ldc2_w 28070860414398067
      // f7: lload 3
      // f8: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_AF7537.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // fd: areturn
   }

   @CommandExecutor
   @CommandExecutor$Argument({"waypoint"})
   public String ƛ(Waypoint var1) {
      long var2 = b ^ 27154939953810L;
      long var10002 = 6198951198376403896L;
      class_243 var10001 = var1.getPos();
      var10002 = 6198867900434512128L;
      float[] var6 = RotationUtils.getRotations(var10001);
      int var9 = 3 >> 2;
      boolean var10004 = true;
      double var7 = (double)var6[var9];
      var10002 = 6198423426718681446L;
      return this.ԍ(var7);
   }

   public C_AF7537() {
      long var1 = b ^ 101081363664816L;
      short var10001 = 8690;
      long var10002 = 321231645908580368L ^ var1;
      short var3 = 16676;
      long var10003 = 7875825882667112647L ^ var1;
      super("oea", "Change your yaw");
   }

   public static void Ǉ(String var0) {
      Ӵ = var0;
   }

   public static String ʇ() {
      return Ӵ;
   }

   static {
      long var9 = b ^ 138973510177988L;
      d();
      long var10001 = -9200556436763863936L;
      Ǉ("x0phEc");
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[4];
      int var5 = 0;
      String var4 = "\"È\u0014eGõ*\u0096\u0014SM\u0087wW\u0005´`Ð·õ£ãV\u0017)ç7£ÚN\u0092\u009a\u0018\u0087>\\T«\u0005SÃ\u0000\u008aL°Ák\u0018ú\u0099p\u001f¦r{¿ë";
      int var6 = "\"È\u0014eGõ*\u0096\u0014SM\u0087wW\u0005´`Ð·õ£ãV\u0017)ç7£ÚN\u0092\u009a\u0018\u0087>\\T«\u0005SÃ\u0000\u008aL°Ák\u0018ú\u0099p\u001f¦r{¿ë"
         .length();
      char var3 = ' ';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         byte var15 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var20 = b(var8).intern();
            switch (var15) {
               case 0:
                  var7[var5++] = var20;
                  if ((var12 += var3) >= var6) {
                     c = var7;
                     d = new String[4];
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var20;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "\u008eÇ\u001aÒ\u0002º¿s\u0018W=1ZÚ\u0096çoã*?\u001b¦j\u001bi¬Ê\u0015æFÛ^Ç\u0002Z*\u0001\fZ7\u0093½g\r^sYÈØò;\u0001XM_\u0090 ½\tæ\u001c6é\u0086§\u0018\u0015Á}MT¯(É³Ä\u0096\u0099\nýn»Üá±Zû-6ê\u009dY\u0099\u0096ûã\u001c?\u0019Wþø'\u0082Qâ ±q\u008c\u0092\u0086Û";
                  var6 = "\u008eÇ\u001aÒ\u0002º¿s\u0018W=1ZÚ\u0096çoã*?\u001b¦j\u001bi¬Ê\u0015æFÛ^Ç\u0002Z*\u0001\fZ7\u0093½g\r^sYÈØò;\u0001XM_\u0090 ½\tæ\u001c6é\u0086§\u0018\u0015Á}MT¯(É³Ä\u0096\u0099\nýn»Üá±Zû-6ê\u009dY\u0099\u0096ûã\u001c?\u0019Wþø'\u0082Qâ ±q\u008c\u0092\u0086Û"
                     .length();
                  var3 = 'H';
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var15 = 0;
         }
      }
   }

   private static class_151 a(class_151 var0) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17089;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])g.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_AF7537", var10);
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
         d[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_AF7537" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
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
               case 0 -> 31;
               case 1 -> 58;
               case 2 -> 55;
               case 3 -> 12;
               case 4 -> 45;
               case 5 -> 22;
               case 6 -> 35;
               case 7 -> 30;
               case 8 -> 23;
               case 9 -> 63;
               case 10 -> 5;
               case 11 -> 28;
               case 12 -> 54;
               case 13 -> 1;
               case 14 -> 57;
               case 15 -> 17;
               case 16 -> 56;
               case 17 -> 8;
               case 18 -> 40;
               case 19 -> 41;
               case 20 -> 9;
               case 21 -> 38;
               case 22 -> 52;
               case 23 -> 59;
               case 24 -> 32;
               case 25 -> 25;
               case 26 -> 34;
               case 27 -> 4;
               case 28 -> 27;
               case 29 -> 44;
               case 30 -> 49;
               case 31 -> 3;
               case 32 -> 21;
               case 33 -> 11;
               case 34 -> 37;
               case 35 -> 15;
               case 36 -> 60;
               case 37 -> 33;
               case 38 -> 18;
               case 39 -> 6;
               case 40 -> 39;
               case 41 -> 7;
               case 42 -> 48;
               case 43 -> 26;
               case 44 -> 29;
               case 45 -> 10;
               case 46 -> 43;
               case 47 -> 16;
               case 48 -> 42;
               case 49 -> 13;
               case 50 -> 51;
               case 51 -> 24;
               case 52 -> 61;
               case 53 -> 47;
               case 54 -> 14;
               case 55 -> 20;
               case 56 -> 62;
               case 57 -> 2;
               case 58 -> 36;
               case 59 -> 46;
               case 60 -> 0;
               case 61 -> 50;
               case 62 -> 53;
               default -> 19;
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

   private static void d() {
      h[0] = "Q3LKFdM)N\u0017\\p]*\u0005\u0006Xx[/_K]|N-\u0005ŝ";
      h[1] = "swZ\u007f\u0015dxxK0h|k\u007fBy";
      h[2] = void.class;
      i[2] = "java/lang/Void";
      h[3] = "\r>^k%n\u00061O$Om\u0012=Do";
      h[4] = double.class;
      i[4] = "java/lang/Double";
      h[5] = "B\u001c08\"0B\u001c'd.?XW'z.*_&u#~";
      h[6] = "\u0018y;${\u0014\u0018y,xw\u001b\u00022,fw\u000e\u0005C|;&";
      h[7] = ".b\u0011\u001dv\r.b\u0006Az\u00024)\u0006_z\u00173XR\u0007-";
      h[8] = "\u0018Sq\u001af5\u0004IsF|!\u0014J8W{2\u0012\u000fu[y-\u0016Or\u001aW/\u001aLwZp\u0015\u0003HzG";
      h[9] = "g7{DaJg7l\u0018mE}|l\u0006mPz\r9Y4";
      h[10] = "\u0015S<\n\u0005|\tI>V\u001fh\u0019JuG\u0018{\u001f\u000f9M\u0019mTc2J\u0013D\u001bO:C\u0012{8@(A";
      h[11] = float.class;
      i[11] = "java/lang/Float";
      h[12] = "@tT\u001b#r5T_\u00142=TZT\u001f6g ";
      h[13] = "\f\u001c{w:\u001f\u0010\u0006y+ \u000b\u0000\u00052:$\u0003\u0006\u0000hw)\u001a\n@[5'\b\u0002\u0002o";
      h[14] = "\u00145\u007fG9\u0007\b/}\u001b#\u0013\u0018,6\n'\u001b\u001e)lG*\u0002\u0012im\u001d\"\u001e\biJ\u0006?\u0013\u000f.w\u0007\u001e\u0006\u0012+k";
      h[15] = "}s(2;\u0018}s?n7\u0017g8?p7\u0002`In(e";
      h[16] = "1E";
      h[17] = "\u0003\u0013^\u0017|n\u001f\t\\Kfz\u000f\n\u0017Zbr\t\u000fM\u0017ok\u0005OJ@}o\t\f\u0017Nob\u001c\u000ePWz5;\u0000@Iar\u0002\u0015";
      h[18] = "M?3\u001b9}F0\"TXsM;&\u000e";
      h[19] = "*& Xpa~$&YKmy+\"\u0005\f}\u0010u-\nsxpt$\u000f \u0013*& Xpa~$&YK";
      h[20] = "NRxnK<\u001bIvRԯB\u001dB\u007fjA\"\u001cKz9*{\u001fNm T)NQgR";
      h[21] = "xMB})\u001c-VLA!b-\u0013@8*\\(\u0011E.H^-H^#v[/MHA";
      h[22] = "\n)}e\u0006\u001dZk1`;\u001cW<ijlK\tk1\u0006\u0006BS`ngZ\u0011G(";
      h[23] = "j/vw6n8.36\u000f>Wiq2\u007f`); -u\u0012nh7<}l<9(6\u000f";
      h[24] = "%(YeNQuj\u0015`sPx=Mj$\u0007'`\u0016\u0006MFek\u00168\u001c[{*";
      h[25] = "\u0018tr\u0016aKFurZ[Y'.;T+\u0007Y|jK!u\u001e/}Z)\u000bL~bP[";
      h[26] = "1@!\u001365m\u00135[U1a\f$E9\u00037Nx\u001fkT<N/Km:r\u0010y\u001bUmjL'@$90\u000f9\"";
      h[27] = "$!W\u0006#\u00025u\u0016\u0004X\u0015 m2\u0011$\u00131p\u000f\u0010#z$s\u0003\u0007e\u0014w(\b\u0012X\u00105z\u0014F3A'o\tv";
      h[28] = "\\U8B:TJDdCWKZB\u0004B,$^\\7TjJ\r\u0007<AW";
      h[29] = "\b+v=O%]0x\u0001ǡ[Xqmq\\%\n r{.b\u0007upc_6]6n\u0001";
      h[30] = "y\f\u007f/M\u0004+]`%?\u0014'Nd6Czy\f\u007f/M\u0004+]`%?J,Do%R\u001d0\t0_\u0006B>Ds!T\u0013!N\u0001";
      h[31] = "D\u001bzHsy\u0011\u0000ttʝ\u0007\u0014Aa\u0004`yF\u0010~\u000e\u0012";
      h[32] = "-^oy\u0011`,Vdn-xw41z]~![a8\u0011{";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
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

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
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
               var12 = n(1317281701632171L, 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(1317281701632171L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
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
               var23 = n(1317281701632171L, 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'H' && var8 != 'n' && var8 != 165 && var8 != 'F') {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 222) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 186) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'H') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'n') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 165) {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_AF7537" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
