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
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.local.LocalAccess;

public final class C_9DC813 extends Command {
   private static final long b = C_D10D50.a(-946641345478395225L, 7176939566699406371L, MethodHandles.lookup().lookupClass()).a(71919033462085L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[33];
   private static final String[] i = new String[33];

   @CommandExecutor
   @CommandExecutor$Argument({"command"})
   public void Ԣ(StringCapture param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_9DC813.b J
      // 03: ldc2_w 74455557293560
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 1723805318973150794
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_BA455E.ɖ ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: ldc2_w 1724181783124813521
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 20: aload 4
      // 22: ifnull 5a
      // 25: ldc2_w 1724106181979850750
      // 28: lload 2
      // 29: pop2
      // 2a: pop2
      // 2b: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 2e: ifnull 66
      // 31: goto 41
      // 34: ldc2_w 1721064387361657989
      // 37: lload 2
      // 38: pop2
      // 39: pop2
      // 3a: checkcast net/minecraft/class_151
      // 3d: invokestatic org/rusherhack/client/impl/C_9DC813.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 40: athrow
      // 41: ldc2_w 1724181783124813521
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4a: goto 5a
      // 4d: ldc2_w 1721064387361657989
      // 50: lload 2
      // 51: pop2
      // 52: pop2
      // 53: checkcast net/minecraft/class_151
      // 56: invokestatic org/rusherhack/client/impl/C_9DC813.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 59: athrow
      // 5a: ldc2_w 1723996348516009000
      // 5d: lload 2
      // 5e: pop2
      // 5f: pop2
      // 60: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 63: ifnonnull 90
      // 66: new org/rusherhack/core/command/exceptions/ValidationException
      // 69: dup
      // 6a: sipush 26859
      // 6d: ldc2_w 6543018519712172483
      // 70: lload 2
      // 71: lxor
      // 72: pop2
      // 73: pop
      // 74: ldc "You must be in-game to use this command."
      // 76: ldc2_w 1724824578803181317
      // 79: lload 2
      // 7a: pop2
      // 7b: pop2
      // 7c: checkcast java/lang/String
      // 7f: invokespecial org/rusherhack/core/command/exceptions/ValidationException.<init> (Ljava/lang/String;)V
      // 82: athrow
      // 83: ldc2_w 1721064387361657989
      // 86: lload 2
      // 87: pop2
      // 88: pop2
      // 89: checkcast net/minecraft/class_151
      // 8c: invokestatic org/rusherhack/client/impl/C_9DC813.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8f: athrow
      // 90: ldc2_w 1724724639231226731
      // 93: lload 2
      // 94: invokedynamic ª (JJ)Lbaritone/api/IBaritoneProvider; bsm=org/rusherhack/client/impl/C_9DC813.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: ldc2_w 1724653842949505672
      // 9c: lload 2
      // 9d: invokedynamic ã (Ljava/lang/Object;JJ)Lbaritone/api/IBaritone; bsm=org/rusherhack/client/impl/C_9DC813.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: ldc2_w 1724098250488299976
      // a5: lload 2
      // a6: invokedynamic ã (Ljava/lang/Object;JJ)Lbaritone/api/command/manager/ICommandManager; bsm=org/rusherhack/client/impl/C_9DC813.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: aload 0
      // ac: ldc2_w 1724787918998057668
      // af: lload 2
      // b0: pop2
      // b1: pop2
      // b2: invokevirtual org/rusherhack/core/command/argument/StringCapture.string ()Ljava/lang/String;
      // b5: ldc2_w 1724252697077691740
      // b8: lload 2
      // b9: invokedynamic ã (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_9DC813.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: pop
      // bf: return
   }

   public C_9DC813() {
      long var1 = b ^ 36845642423828L;
      int var10001 = 2 ^ 3;
      short var10003 = 30136;
      long var10004 = 8379449477066575743L ^ var1;
      String var4 = C_86EDD6.p("(#8+>-$'");
      short var8 = 26427;
      long var10005 = 5112339030270402046L ^ var1;
      super(var4, "Command wrapper for baritone");
      int var5 = 1;
      String[] var3 = new String[var10001];
      var5 = (boolean)1;
      var5 = 3 ^ 3;
      boolean var9 = true;
      var10005 = -3746943163506574107L;
      var3[var5] = C_86EDD6.p(" ");
      b<"ã">(this, var3, -3746765197880871546L, var1);
   }

   static {
      d();
      long var0 = b ^ 29707156987010L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[3];
      int var7 = 0;
      String var6 = "ôFr\u00822E\u0093d\u0014ZX\u009cùHnê³\u0010\u0003\u001a7R\u0081$\u0094$XÙÍ\u0096\u0095îÍ\u0011ø&\u00991\u008bæå_\u0087\u0090î\u0006¤ëH\u0085>\u009fª\u009f\u001bðæÜ\u0010\u0090\u0014\u0082X\u0005r\u008d\u000fhz\u0090\u000bØhÔ\u007f\u0013äþ{cû`\u008e\u000e\u0015§©RñØ\u008c\u0006Ñ\bzQTÂ\u00ad\u0094y\u0097\u001bE\u0018tÂ½ñCþh#{4ô\u0005v(\u0002X 0Ò±ëY\u000etE\u008b\u0001 K¼ÅT^èõÃ$ÑU0\u0089ÀÑ\u0089\\³Óß<";
      int var8 = "ôFr\u00822E\u0093d\u0014ZX\u009cùHnê³\u0010\u0003\u001a7R\u0081$\u0094$XÙÍ\u0096\u0095îÍ\u0011ø&\u00991\u008bæå_\u0087\u0090î\u0006¤ëH\u0085>\u009fª\u009f\u001bðæÜ\u0010\u0090\u0014\u0082X\u0005r\u008d\u000fhz\u0090\u000bØhÔ\u007f\u0013äþ{cû`\u008e\u000e\u0015§©RñØ\u008c\u0006Ñ\bzQTÂ\u00ad\u0094y\u0097\u001bE\u0018tÂ½ñCþh#{4ô\u0005v(\u0002X 0Ò±ëY\u000etE\u008b\u0001 K¼ÅT^èõÃ$ÑU0\u0089ÀÑ\u0089\\³Óß<"
         .length();
      char var5 = '0';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = b(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            c = var9;
            d = new String[3];
            return;
         }

         var5 = var6.charAt(var4);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 30403;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_9DC813", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_9DC813" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 15;
               case 1 -> 60;
               case 2 -> 8;
               case 3 -> 20;
               case 4 -> 62;
               case 5 -> 50;
               case 6 -> 12;
               case 7 -> 28;
               case 8 -> 6;
               case 9 -> 32;
               case 10 -> 30;
               case 11 -> 11;
               case 12 -> 55;
               case 13 -> 2;
               case 14 -> 24;
               case 15 -> 54;
               case 16 -> 61;
               case 17 -> 36;
               case 18 -> 26;
               case 19 -> 47;
               case 20 -> 21;
               case 21 -> 5;
               case 22 -> 9;
               case 23 -> 37;
               case 24 -> 49;
               case 25 -> 33;
               case 26 -> 22;
               case 27 -> 31;
               case 28 -> 34;
               case 29 -> 19;
               case 30 -> 52;
               case 31 -> 7;
               case 32 -> 57;
               case 33 -> 17;
               case 34 -> 38;
               case 35 -> 42;
               case 36 -> 59;
               case 37 -> 40;
               case 38 -> 44;
               case 39 -> 43;
               case 40 -> 25;
               case 41 -> 4;
               case 42 -> 16;
               case 43 -> 46;
               case 44 -> 51;
               case 45 -> 35;
               case 46 -> 27;
               case 47 -> 53;
               case 48 -> 14;
               case 49 -> 45;
               case 50 -> 0;
               case 51 -> 23;
               case 52 -> 48;
               case 53 -> 1;
               case 54 -> 10;
               case 55 -> 58;
               case 56 -> 3;
               case 57 -> 39;
               case 58 -> 18;
               case 59 -> 56;
               case 60 -> 29;
               case 61 -> 13;
               case 62 -> 41;
               default -> 63;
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
      h[0] = "\ty$[J.\u0005}xSN(EZ7@W5\u0004v3sn\b";
      h[1] = "5[TeZ%9_\bm^#ysdm\\##UHi~88LOhK8";
      h[2] = "l\u0018\f\u000bQ\u0001`\u001cP\u0003U\u0007 0<\u0003W\u0007z\u0016\u0010\u0007";
      h[3] = "F\u0007L\u001c-5Z\u001dN@7!J\u001e\u0005Q3)L\u001b_\u001c>0@[YW1$L\u0007\u0005`:.M\u0010Yq0.]\u0010SF";
      h[4] = "F64;r\nM9%t\u000f\u0012^>,=";
      h[5] = "\u0019x:z\u0000\u001f\u0005b8&\u001a\u000b\u0015as7\u001d\u0018\u0013$>;\u001f\u0007\u0017d9z\u0013\u0018\u0011\u007f01\u001c\u001eXY)&\u001b\u0004\u0011I<$\u0006\u001f\u0004o";
      h[6] = "\u0015\\\u0003\u000bU \tF\u0001WO4\u0019EJFK<\u001f@\u0010\u000bN8\nBJ\u009f";
      h[7] = "It\u0011{?bIt\u0006'3mS?\u000693xTNVdb";
      h[8] = "\u000f& v=P\u000f&7*1_\u0015m741J\u0012\u001cclf";
      h[9] = "|a\u000eFQ\u0000|a\u0019\u001a]\u000ff*\u0019\u0004]\u001aa[L[\u0004";
      h[10] = "}.5wY|q*i\u007f]z1,(s@rq+isL}~(\"l\u0003Z\\ *sL}{\u0002&pLtz=";
      h[11] = boolean.class;
      i[11] = "java/lang/Boolean";
      h[12] = "y\u007fr\u0016(^eepJ2Juf;[6Bsca\u0016;[\u007f#RT5Iwaf";
      h[13] = "A\u0000O#GT]\u001aM\u007f]@M\u0019\u0006nYHK\u001c\\#\\L^\u001e\u0006b";
      h[14] = "2KoG\u0015\u00062Kx\u001b\u0019\t(\u0000x\u0005\u0019\u001c/q*\\I";
      h[15] = "\tHO\u0012\u0004\u0004\u0015RMN\u001e\u0010\u0005Q\u0006_\u001a\u0018\u0003T\\\u0012\u001f\u001c\u0016V\u0006δ";
      h[16] = "@x\\R/L\\b^\u000e5XLa\u0015\u001f2KJ$X\u00130TNd_R\u001c[\\~I\u001d>MleV\u0011<WK";
      h[17] = "*`T)at_@_&p;\"XL!yrJ";
      h[18] = void.class;
      i[18] = "java/lang/Void";
      h[19] = "H\u0016'1?zC\u00196~^tH\u00122$";
      h[20] = "^9n/H\u0003\u00021>BZ\u0010\u0018Xu%K\u001c\bmuBI\u0012]\u007fu{W\u0019\\\u0000";
      h[21] = "\u001fA\u0000^Sh\u0001J\u0001!F<\u001fvC@L8\u0019_sHS0\u001fI_L)h\u0018\u0013UM\u0013h\t\u0011\u0007!";
      h[22] = "i\u001b\bt%\f,\u001a\n~UOS\u0010Xd4\u0005<L\u0004|(ch\u0012\u001dy3\f4N\u0005eU";
      h[23] = "I#\u0010h+7JwDu\u0015r\t`Joz\tN#Whsf\u0012\u007fOt\u0015";
      h[24] = "cI\u001fGy73EZOI3\n\u0015X](-eI\u0004E4K1\u0017\u001d@/$mK\u0005\\I";
      h[25] = "l>\u0010#g\u0010n!\u001b\u007fWȪPbY36\u0012?>\u0005+*t";
      h[26] = "%\f\u0010\u00003||\u0003AY\fyx\u001fEQ[.&H\u001d=2)d\u000fSDiuf\u0002";
      h[27] = "7o6E\u001e\u000e24.\u0018a\u00171e\u000eG\u0000\u0017&d<#\u000b\u000ea66Q\u001b\u001bd1GO]\u001a16=\u001b\nN\"\t";
      h[28] = "9{Rh5\u0015`t\u00031\n\u0010dh\u00079]G;5\\U4\u001a~l\\*5\u0015ht";
      h[29] = "\u001cTGPs?\u001cEE\u0002\u001fjHS1[z`LI\u0016yvcL@\u0017F\u001f:KMK\r`g@W\u0006<";
      h[30] = "\u0012vL\u0007.\u007fO}VJ\u001fm]uEKcm-#\u0017J~fB\u007fKRb\u0000\u0012a\u0015Dz=\u001d$\u0016R\u001f";
      h[31] = "3$\u0002y\u001eez:\u0010 \"nh_@d\u00136<4\u0019kBo";
      h[32] = "v\u001b\u0011M\u0018\n#KP\u0012r\u0002G\u0016\\\\\r\u0002?_BTKkv[QR\u001b\u0013?EY\u0014r";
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
               var12 = n(1401164618685759L, 0L);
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
               var23 = n(1401164618685759L, 0L);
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
               var23 = n(1401164618685759L, 0L);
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
         if (var8 != 244 && var8 != 235 && var8 != 254 && var8 != 202) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 227) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 170) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 244) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 235) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 254) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_9DC813" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
