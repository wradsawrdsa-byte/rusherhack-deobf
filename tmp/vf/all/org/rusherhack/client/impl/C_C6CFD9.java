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
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class C_C6CFD9 extends ModuleCommand {
   private C_D12DF5 Ƭ;
   private static final long d = C_D10D50.a(2226496042642287088L, -1220462139870189747L, MethodHandles.lookup().lookupClass()).a(11908431519385L);
   private static final String[] m;
   private static final String[] n;
   private static final Map o = new HashMap(13);
   private static final Object[] p = new Object[39];
   private static final String[] q = new String[39];

   @Subscribe
   private void Ε(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_C6CFD9.d J
      // 03: ldc2_w 29789606172176
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -6703663081583709337
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: iload 4
      // 1a: ifeq 69
      // 1d: ldc2_w -6704488161889188750
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/impl/C_C6CFD9.Ƭ Lorg/rusherhack/client/impl/C_D12DF5;
      // 26: ifnull 86
      // 29: goto 39
      // 2c: ldc2_w -6702792156634565482
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/client/impl/C_C6CFD9.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: ldc2_w -6702900201758076350
      // 3c: lload 2
      // 3d: pop2
      // 3e: pop2
      // 3f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 42: aload 1
      // 43: ldc2_w -6704488161889188750
      // 46: lload 2
      // 47: pop2
      // 48: pop2
      // 49: getfield org/rusherhack/client/impl/C_C6CFD9.Ƭ Lorg/rusherhack/client/impl/C_D12DF5;
      // 4c: ldc2_w -6702971392898121028
      // 4f: lload 2
      // 50: pop2
      // 51: pop2
      // 52: checkcast net/minecraft/class_437
      // 55: invokevirtual net/minecraft/class_310.method_1507 (Lnet/minecraft/class_437;)V
      // 58: aload 1
      // 59: goto 69
      // 5c: ldc2_w -6702792156634565482
      // 5f: lload 2
      // 60: pop2
      // 61: pop2
      // 62: checkcast net/minecraft/class_151
      // 65: invokestatic org/rusherhack/client/impl/C_C6CFD9.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 68: athrow
      // 69: aconst_null
      // 6a: ldc2_w -6704488161889188750
      // 6d: lload 2
      // 6e: pop2
      // 6f: pop2
      // 70: putfield org/rusherhack/client/impl/C_C6CFD9.Ƭ Lorg/rusherhack/client/impl/C_D12DF5;
      // 73: ldc2_w -6702654586488579519
      // 76: lload 2
      // 77: pop2
      // 78: pop2
      // 79: getstatic org/rusherhack/client/џ.Վ Lorg/rusherhack/core/event/EventBus;
      // 7c: aload 1
      // 7d: ldc2_w -6703016561753188771
      // 80: lload 2
      // 81: pop2
      // 82: pop2
      // 83: invokevirtual org/rusherhack/core/event/EventBus.unsubscribe (Ljava/lang/Object;)V
      // 86: return
   }

   public C_C6CFD9(Module_1091C1 var1, IModule var2) {
      long var3 = d ^ 79633113976606L;
      int var10001 = 3 >> 1;
      this.ϰ = var1;
      super(var2);
      long var10004 = -289764250500145796L;
      this.Ƭ = null;
      int var10003 = 1;
      String[] var7 = new String[var10001];
      var10003 = (boolean)1;
      var10003 = 3 & 4;
      boolean var10005 = true;
      short var10 = 22590;
      long var11 = 1030096384585363064L ^ var3;
      long var12 = -291184606346663994L;
      var7[var10003] = Timer.$("8])Q:]");
      d<"V">(this, var7, -289918997757917919L, var3);
   }

   @CommandExecutor(
      subCommand = {"get"}
   )
   @CommandExecutor$Argument({"recipe name"})
   private String ҙ(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_C6CFD9.d J
      // 03: ldc2_w 64907447124030
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 3808638383071282924
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w 3808518154032072758
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/C_C6CFD9.ϰ Lorg/rusherhack/client/impl/Module_1091C1;
      // 21: ldc2_w 3808880771261569460
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: getfield org/rusherhack/client/impl/Module_1091C1.ƈ Ljava/util/HashMap;
      // 2a: aload 0
      // 2b: ldc2_w 3808395942854192801
      // 2e: lload 2
      // 2f: pop2
      // 30: pop2
      // 31: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 34: checkcast net/minecraft/class_8786
      // 37: dup
      // 38: astore 0
      // 39: iload 4
      // 3b: ifne 75
      // 3e: ifnonnull 74
      // 41: goto 51
      // 44: ldc2_w 3806885376303637176
      // 47: lload 2
      // 48: pop2
      // 49: pop2
      // 4a: checkcast net/minecraft/class_151
      // 4d: invokestatic org/rusherhack/client/impl/C_C6CFD9.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 50: athrow
      // 51: sipush 26167
      // 54: ldc2_w 2682471721753321296
      // 57: lload 2
      // 58: lxor
      // 59: pop2
      // 5a: pop
      // 5b: ldc "Recipe not found"
      // 5d: ldc2_w 3808711472247644676
      // 60: lload 2
      // 61: pop2
      // 62: pop2
      // 63: checkcast java/lang/String
      // 66: areturn
      // 67: ldc2_w 3806885376303637176
      // 6a: lload 2
      // 6b: pop2
      // 6c: pop2
      // 6d: checkcast net/minecraft/class_151
      // 70: invokestatic org/rusherhack/client/impl/C_C6CFD9.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 73: athrow
      // 74: aload 0
      // 75: ldc2_w 3808840690764726924
      // 78: lload 2
      // 79: invokedynamic V (Ljava/lang/Object;JJ)Lnet/minecraft/class_1860; bsm=org/rusherhack/client/impl/C_C6CFD9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: bipush 3
      // 7f: bipush 1
      // 80: dup
      // 81: pop2
      // 82: bipush 3
      // 83: bipush 1
      // 84: dup
      // 85: pop2
      // 86: ldc2_w 3806979118730251646
      // 89: lload 2
      // 8a: invokedynamic Ù (Ljava/lang/Object;IIJJ)Lnet/minecraft/class_3545; bsm=org/rusherhack/client/impl/C_C6CFD9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: astore 0
      // 90: sipush 3923
      // 93: ldc2_w 2972307757566948919
      // 96: lload 2
      // 97: lxor
      // 98: pop2
      // 99: pop
      // 9a: ldc "Ogeyes eetige"
      // 9c: new org/rusherhack/client/impl/C_D12DF5
      // 9f: aload 1
      // a0: dup_x1
      // a1: dup
      // a2: pop2
      // a3: dup
      // a4: aload 0
      // a5: invokespecial org/rusherhack/client/impl/C_D12DF5.<init> (Lnet/minecraft/class_3545;)V
      // a8: ldc2_w 3808637456660042332
      // ab: lload 2
      // ac: pop2
      // ad: pop2
      // ae: putfield org/rusherhack/client/impl/C_C6CFD9.Ƭ Lorg/rusherhack/client/impl/C_D12DF5;
      // b1: ldc2_w 3807022958942358639
      // b4: lload 2
      // b5: pop2
      // b6: pop2
      // b7: getstatic org/rusherhack/client/џ.Վ Lorg/rusherhack/core/event/EventBus;
      // ba: aload 1
      // bb: ldc2_w 3808237758252193427
      // be: lload 2
      // bf: pop2
      // c0: pop2
      // c1: invokevirtual org/rusherhack/core/event/EventBus.subscribe (Ljava/lang/Object;)V
      // c4: ldc2_w 3807215424631335142
      // c7: lload 2
      // c8: pop2
      // c9: pop2
      // ca: checkcast java/lang/String
      // cd: invokestatic org/rusherhack/core/utils/Timer.$ (Ljava/lang/String;)Ljava/lang/String;
      // d0: areturn
   }

   static {
      h();
      long var0 = d ^ 20048040060725L;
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
      String var6 = "ÿ\u0000NeÄ\u009ey»ìQè`Ë\u008eB£(µîou\u0092ÐV\u001eôÛ]{¨\n\u0005\u0015e\u0010áÎ±á¶nUÑº\u0018ä'\u008b<EÉðè#Ø\u0092\u0011 \u009fõ¯¡çP\u008b-W¾°²U/þ\t1ÛÎD0v¥\u001e\u0089c\u0090¦rÃ¬\\";
      int var8 = "ÿ\u0000NeÄ\u009ey»ìQè`Ë\u008eB£(µîou\u0092ÐV\u001eôÛ]{¨\n\u0005\u0015e\u0010áÎ±á¶nUÑº\u0018ä'\u008b<EÉðè#Ø\u0092\u0011 \u009fõ¯¡çP\u008b-W¾°²U/þ\t1ÛÎD0v¥\u001e\u0089c\u0090¦rÃ¬\\"
         .length();
      char var5 = 16;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = d(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            m = var9;
            n = new String[3];
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static class_151 e(class_151 var0) {
      return var0;
   }

   private static String d(byte[] var0) {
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 19898;
      if (n[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])o.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               o.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_C6CFD9", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = m[var5].getBytes("ISO-8859-1");
         n[var5] = d(((Cipher)var4[0]).doFinal(var9));
      }

      return n[var5];
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_C6CFD9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (q[var4] != null) {
         return var4;
      } else {
         Object var5 = p[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 14;
               case 1 -> 8;
               case 2 -> 10;
               case 3 -> 35;
               case 4 -> 26;
               case 5 -> 56;
               case 6 -> 2;
               case 7 -> 7;
               case 8 -> 63;
               case 9 -> 59;
               case 10 -> 37;
               case 11 -> 41;
               case 12 -> 36;
               case 13 -> 11;
               case 14 -> 23;
               case 15 -> 57;
               case 16 -> 62;
               case 17 -> 15;
               case 18 -> 45;
               case 19 -> 19;
               case 20 -> 32;
               case 21 -> 0;
               case 22 -> 58;
               case 23 -> 6;
               case 24 -> 46;
               case 25 -> 16;
               case 26 -> 34;
               case 27 -> 51;
               case 28 -> 5;
               case 29 -> 24;
               case 30 -> 33;
               case 31 -> 39;
               case 32 -> 17;
               case 33 -> 20;
               case 34 -> 21;
               case 35 -> 12;
               case 36 -> 47;
               case 37 -> 9;
               case 38 -> 22;
               case 39 -> 3;
               case 40 -> 60;
               case 41 -> 55;
               case 42 -> 18;
               case 43 -> 44;
               case 44 -> 50;
               case 45 -> 25;
               case 46 -> 53;
               case 47 -> 49;
               case 48 -> 31;
               case 49 -> 42;
               case 50 -> 48;
               case 51 -> 4;
               case 52 -> 40;
               case 53 -> 54;
               case 54 -> 38;
               case 55 -> 52;
               case 56 -> 43;
               case 57 -> 61;
               case 58 -> 1;
               case 59 -> 29;
               case 60 -> 13;
               case 61 -> 28;
               case 62 -> 30;
               default -> 27;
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

            q[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void h() {
      p[0] = "\u007feF\t\bnc\u007fDU\u0012zs|\u000fD\u0016ruyU\t\u0013v`{\u000f͛";
      p[1] = int.class;
      q[1] = "java/lang/Integer";
      p[2] = "G7sj5\u000b[-q6/\u001fK.:'+\u0017M+`j.\u0013X):Ē";
      p[3] = ")G=D\u0005`5]?\u0018\u001ft%^t\t\u001b|#[.D\u001ex6Ytϋ";
      p[4] = ";\u001cj@\u0015\u0011;\u001c}\u001c\u0019\u001e!W}\u0002\u0019\u000b&&-_H";
      p[5] = "\r\u0019HMM1\r\u0019_\u0011A>\u0017R_\u000fA+\u0010#\bP\u0017";
      p[6] = void.class;
      q[6] = "java/lang/Void";
      p[7] = "\b\u0001\u00050{}\u0014\u001b\u0007lai\u0004\u0018L}fz\u0002]\u0007hlf\u0013]'hlf\u00131\u0017m";
      p[8] = "_k%pI@Td4?(N_o0e";
      p[9] = ">\u0003O{Hb>\u0003X'Dm$HX9Dx#9\n`\u0014";
      p[10] = "9p,\u0016|]%j.JfI5ie[bA3l?\u0016oX?,\fTaJ7n8";
      p[11] = "V0|dl\"J*~8v6Z)5)r>\\,odс";
      p[12] = "ba\f&\u000f\u0003~{\u000ez\u0015\u0017nxEk\u0012\u0004h=\bg\u0010\u001bl}\u000f&<\u0014~g\u0019i\u001e\u0002N|\u0006e\u001c\u0018i";
      p[13] = "1l.T\u0011$DL%[\u0000k9T6\\\t\"Q";
      p[14] = "\u0001d\nRW0\u001d~\b\u000eM$\r}C\u001fJ7\u000b8\u0018\bL)\u001d89\u0015H \u001c";
      p[15] = "`E\tb{KkJ\u0018-\u0006SxM\u0011d";
      p[16] = "\u0018zYR\u0003\u0005\u0006rC\u001de\u0011\u0001sbR]";
      p[17] = "\"%l@JY>?n\u001cPM.<%\rTE(9\u007f@QA=;%՛";
      p[18] = "\u007f\\~05\u0013cF|l/\u0007sE7}(\u0014u\u0000zq*\u000bq@}0\"\u001esKij.\t~]7Z.\u0015`Om}/#hM|n3\u000f\u007f@";
      p[19] = "*b E\u000fl*b7\u0019\u0003c0)7\u0007\u0003v7Xl\\Z3";
      p[20] = "](%l\u0012&](20\u001e)Gc2.\u001e<@\u0012`zI\u007f";
      p[21] = "T&hG)MT&\u007f\u001b%BNm\u007f\u0005%WI\u001c/\\p\u0011";
      p[22] = "`_i({GoPx\u0015ӈw5\u000ea/c\u001c<]\u007fp\u0005";
      p[23] = "O6A8vSNjTd\u0011W\u000ff@bkM\u0018a;4wB\nlEj(T\u0003\f\u0007fcTIe\\s+Fr";
      p[24] = "}NO\\\u001fg<CX\u001a}4!Ax\u0001\u001c46@JeLc\"_\u000fXBawB1Y\u0012/5\u0016X\u0002\u0007g'-";
      p[25] = "8+l\u0005ZK#1oS<\u001a?6\u001e\u0002Z\u001b**`\\\u0005\r#J#YR\r24}\u0006D\u0004R";
      p[26] = "qMDfT\u00016\f\u001f=0ǇH\b\u001cn_\u0004rP\u0011hU";
      p[27] = "9Jz=PG~\u000b!f4ϝ\u0000^qbKO8L#2\u000f";
      p[28] = "\u00137Cg\u0013$\u001f1\u0000c*ix'Ca\u00164\u0000'O8\u0016E\u00112\u0005g[=\u0011>\\g*";
      p[29] = "vT_\u001e: y[N#Ɣ\u0010#\u0005W\u0019\"{*VIFD";
      p[30] = "J&\nS*fXtZ\u0017@Ǟ!}U^z8\u001ffO],";
      p[31] = "B\u000f\u0014i\f=UZ\u0015g`/I\u0000\fPYu\u0015^tjX P\u001e\u0004hZ+Oe";
      p[32] = ">,H'{.4o\u001a&\u0000{hn\u0010~lI</H&\u0000\"?v\u001e\u007f\u007fu\u007f#M\u0019<qwjKpgd?xp";
      p[33] = "2dk:9k38~f^ii%la%\u007fu?{f^)i0ik w6&`\u000bb{}&*b9n54\u0011";
      p[34] = "\u0002J}7\u0016XE\u000b&lrW;\u000b?9\u0000U@M}gC:\u0005M($\u001dAC\u000fvgr";
      p[35] = "\u0011M*yRC\u0014Ea~#\u0017E}*9\u001bLUM zIM";
      p[36] = "\u0001\u0012t8\u0016\u001fG\u001ehznզ>^+;_GA_w.\u0003";
      p[37] = "y7\u0018r\"_keH6Hɒ\u0012k\u001ei6\u001cbi\u001cb)g+9^7.\f\"j@hH^-~\u001ck#W~`C\r%\u0017qj\u001a|%\fv{&";
      p[38] = ":\u0018c)F\u001e)\u0017}y,\u0002S@|}\u0010_+@p$\u0010.:U:{]V:Yc{,";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = p[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(q[var4]);
            p[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field o(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field p(Class var0, String var1, Class var2) {
      Field var3 = o(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = p(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field E(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = q[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               p[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     p[var4] = var13;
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
               var12 = D(573916274161846L, 0L);
            }
         }
      }
   }

   private static Method o(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method p(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = o(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = p(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method F(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = q[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = D(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = o(var23, var10, var15, var13, var14);
            if (var26 != null) {
               p[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(573916274161846L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = p(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     p[var4] = var19;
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
               var23 = D(573916274161846L, 0L);
            }
         }
      }
   }

   private static MethodHandle h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 202 && var8 != 'o' && var8 != 241 && var8 != 248) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'V') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 217) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 202) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'o') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 241) {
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

   private static Object h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = h(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_C6CFD9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
