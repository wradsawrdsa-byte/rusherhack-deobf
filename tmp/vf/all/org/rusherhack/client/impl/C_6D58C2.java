package org.rusherhack.client.impl;

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.local.LocalAccess;

public final class C_6D58C2 extends ListItemContent {
   private final File Õ;
   private static final long c = C_D10D50.a(3002624420394852248L, -2990887576953059352L, MethodHandles.lookup().lookupClass()).a(230501828165724L);
   private static final String[] d;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final Object[] j = new Object[37];
   private static final String[] k = new String[37];

   public boolean ґ() {
      long var1 = c ^ 127091081428731L;
      long var10001 = 4270307426127701944L;
      String var10000 = this.Ԟ();
      var10001 = 4273244978028337400L;
      long var10002 = 4273031413320388330L;
      C_C0940A var4 = C_D4316F.π.Ū();
      var10002 = 4270239668336550074L;
      String var5 = var4.Я();
      var10002 = 4273780736335129179L;
      return var10000.equalsIgnoreCase(var5);
   }

   public C_6D58C2(C_D41B8A var1, Window var2, File var3) {
      long var4 = c ^ 18964014069448L;
      C_D41B8A var10004 = this.Ų = var1;
      long var10005 = 8322231238832422883L;
      super(var2, var10004.ѿ);
      this.Õ = var3;
   }

   public String Ԟ() {
      long var1 = c ^ 34066423922652L;
      long var10001 = -5014144645534856210L;
      var10001 = -5014206494423682235L;
      String var10000 = this.Õ.getName();
      short var4 = 30451;
      long var10002 = 6425396541100002482L ^ var1;
      var10002 = -5014710867516574560L;
      String var5 = ".json";
      long var10003 = -5013814180033614720L;
      return var10000.replace(var5, "");
   }

   @Override
   public void onDoubleClick() {
      long var1 = c ^ 88102693684583L;
      String var4 = d<"Ì">(this, -4548901374426080220L, var1);
      C_C0940A var10000 = d<"Ì">(d<"Z">(-4552648716353789084L, var1), -4552865608587414154L, var1);
      int var10004 = 3 & 5;
      d<"Ì">(var10000, var4, (boolean)(3 & 5), -4552979908072783874L, var1);
   }

   @Override
   public String getAsString(ListView$Column var1) {
      long var2 = c ^ 12277815480715L;
      ListView$Column var5 = var1;
      C_6D58C2 var6 = this;

      try {
         long var10002 = -7764339649952182898L;
         var10002 = -7767906965505276865L;
         if (var5 == var6.Ų.Ճ) {
            long var10 = -7767771170126280504L;
            return var6.Ԟ();
         }
      } catch (class_151 var4) {
         long var10001 = -7768114026523537306L;
         throw b(var4);
      }

      short var7 = 22465;
      long var8 = 8898334287823242197L ^ var2;
      var8 = -7765278445964372637L;
      return "null";
   }

   @Nullable
   @Override
   public List<ContextAction> getContextMenu() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_6D58C2.c J
      // 03: ldc2_w 126992067574865
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 4
      // 0b: new java/util/ArrayList
      // 0e: dup
      // 0f: invokespecial java/util/ArrayList.<init> ()V
      // 12: astore 0
      // 13: ldc2_w -5050767447706115472
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: invokestatic org/rusherhack/client/impl/C_4DBC7D.ę ()Z
      // 1c: new org/rusherhack/client/api/ui/window/context/ContextAction
      // 1f: aload 0
      // 20: dup_x1
      // 21: dup
      // 22: pop2
      // 23: dup
      // 24: sipush 5370
      // 27: ldc2_w 1492133366222417207
      // 2a: lload 1
      // 2b: lxor
      // 2c: pop2
      // 2d: pop
      // 2e: ldc "Load"
      // 30: ldc2_w -5051270559886935879
      // 33: lload 1
      // 34: pop2
      // 35: pop2
      // 36: checkcast java/lang/String
      // 39: aload 4
      // 3b: invokedynamic run (Lorg/rusherhack/client/impl/C_6D58C2;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/C_6D58C2.lambda$getContextMenu$0 ()V, ()V ]
      // 40: invokespecial org/rusherhack/client/api/ui/window/context/ContextAction.<init> (Ljava/lang/String;Ljava/lang/Runnable;)V
      // 43: ldc2_w -5051628493208233554
      // 46: lload 1
      // 47: pop2
      // 48: pop2
      // 49: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 4e: pop
      // 4f: istore 3
      // 50: aload 4
      // 52: ldc2_w -5051811374417847679
      // 55: lload 1
      // 56: pop2
      // 57: pop2
      // 58: invokevirtual org/rusherhack/client/impl/C_6D58C2.ґ ()Z
      // 5b: iload 3
      // 5c: ifne b4
      // 5f: ifne b5
      // 62: goto 72
      // 65: ldc2_w -5050675767246914116
      // 68: lload 1
      // 69: pop2
      // 6a: pop2
      // 6b: checkcast net/minecraft/class_151
      // 6e: invokestatic org/rusherhack/client/impl/C_6D58C2.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 71: athrow
      // 72: new org/rusherhack/client/api/ui/window/context/ContextAction
      // 75: aload 0
      // 76: dup_x1
      // 77: dup
      // 78: pop2
      // 79: dup
      // 7a: sipush 25229
      // 7d: ldc2_w 8044166131072867138
      // 80: lload 1
      // 81: lxor
      // 82: pop2
      // 83: pop
      // 84: ldc "Delete"
      // 86: ldc2_w -5051553835984013523
      // 89: lload 1
      // 8a: pop2
      // 8b: pop2
      // 8c: checkcast java/lang/String
      // 8f: aload 4
      // 91: invokedynamic run (Lorg/rusherhack/client/impl/C_6D58C2;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/C_6D58C2.lambda$getContextMenu$1 ()V, ()V ]
      // 96: invokespecial org/rusherhack/client/api/ui/window/context/ContextAction.<init> (Ljava/lang/String;Ljava/lang/Runnable;)V
      // 99: ldc2_w -5051628493208233554
      // 9c: lload 1
      // 9d: pop2
      // 9e: pop2
      // 9f: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // a4: goto b4
      // a7: ldc2_w -5050675767246914116
      // aa: lload 1
      // ab: pop2
      // ac: pop2
      // ad: checkcast net/minecraft/class_151
      // b0: invokestatic org/rusherhack/client/impl/C_6D58C2.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b3: athrow
      // b4: pop
      // b5: aload 0
      // b6: areturn
   }

   static {
      c();
      long var0 = c ^ 15720126815414L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[4];
      int var7 = 0;
      String var6 = "\u0019í(\u0016Ap\u009b80úAD\u0091\u0087½Ú\u0010y6\u0018jr·U\u0083ÙIî\bµ5Ö6";
      int var8 = "\u0019í(\u0016Ap\u009b80úAD\u0091\u0087½Ú\u0010y6\u0018jr·U\u0083ÙIî\bµ5Ö6".length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     d = var9;
                     e = new String[4];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "þ(\u009d{<Ó\u001b\u001bH\u0015mdIXN\u0084\u0010ºÙéá!õX\u0016Ó\u0011\u008a\u008fC\u0088F\u0093";
                  var8 = "þ(\u009d{<Ó\u001b\u001bH\u0015mdIXN\u0084\u0010ºÙéá!õX\u0016Ó\u0011\u008a\u008fC\u0088F\u0093".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static class_151 b(class_151 var0) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 16428;
      if (e[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])f.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_6D58C2", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = d[var5].getBytes("ISO-8859-1");
         e[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return e[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_6D58C2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      } else {
         Object var5 = j[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 22;
               case 1 -> 8;
               case 2 -> 3;
               case 3 -> 52;
               case 4 -> 53;
               case 5 -> 30;
               case 6 -> 61;
               case 7 -> 1;
               case 8 -> 31;
               case 9 -> 21;
               case 10 -> 27;
               case 11 -> 59;
               case 12 -> 36;
               case 13 -> 9;
               case 14 -> 4;
               case 15 -> 25;
               case 16 -> 6;
               case 17 -> 50;
               case 18 -> 35;
               case 19 -> 55;
               case 20 -> 12;
               case 21 -> 33;
               case 22 -> 41;
               case 23 -> 44;
               case 24 -> 39;
               case 25 -> 47;
               case 26 -> 7;
               case 27 -> 5;
               case 28 -> 20;
               case 29 -> 37;
               case 30 -> 49;
               case 31 -> 29;
               case 32 -> 28;
               case 33 -> 58;
               case 34 -> 45;
               case 35 -> 40;
               case 36 -> 15;
               case 37 -> 13;
               case 38 -> 54;
               case 39 -> 16;
               case 40 -> 11;
               case 41 -> 14;
               case 42 -> 43;
               case 43 -> 38;
               case 44 -> 46;
               case 45 -> 18;
               case 46 -> 26;
               case 47 -> 62;
               case 48 -> 19;
               case 49 -> 56;
               case 50 -> 24;
               case 51 -> 32;
               case 52 -> 63;
               case 53 -> 10;
               case 54 -> 57;
               case 55 -> 17;
               case 56 -> 48;
               case 57 -> 0;
               case 58 -> 23;
               case 59 -> 34;
               case 60 -> 2;
               case 61 -> 42;
               case 62 -> 51;
               default -> 60;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      j[0] = "~hyP\u000f\u0007{'IXM\u000b";
      j[1] = "-V\u007f#`|&Ynl\u001dd5^g%";
      j[2] = "?\fTlfV#\u0016V0|B3\u0015\u001d!xJ5\u0010GluS9PF6}O#P\\ ~F3\n@lDO1\u0007V0]M \u000bG";
      j[3] = "+\u000b=kAE \u0004,$,A \u0018\u0018o\u001e\\$\u0004(o";
      j[4] = " bUi)/<xW53;,{\u001c$73*~Fi27?|\u001cӋ";
      j[5] = boolean.class;
      k[5] = "java/lang/Boolean";
      j[6] = "J\u0013<}~\u000bV\t>!d\u001fF\nu0`\u0017@\u000f/}ѓ";
      j[7] = "RgOL\u0014\\N}M\u0010\u000eH^~\u0006\u0001\n@X{\\L\u000fDMy\u0006ˣ";
      j[8] = "\\?{LS\u0015@%y\u0010I\u0001P&2\u0001M\tV#hLH\rC!2Ч";
      j[9] = "p<\u001cp\u001c(l&\u001e,\u0006<|%U=\u00024z \u000fp\u000f-v`\u000e7@*v \u001f1\u0019si'\u001e)@\u0011v=\u000f\b\u00078h";
      j[10] = void.class;
      k[10] = "java/lang/Void";
      j[11] = "\u0003r\u0011)M\u0012\u001dz\u000bf/\u000e\u001ag";
      j[12] = " 5W\u0006D,+:FI%\" 1B\u0013";
      j[13] = "S8\u001c\u001d(;O\"\u001eA2/_!UP6'Y$\u000f\u001d;>Ud\u001dV;:I8\u001e\u001d9!Q'\u001a]>`]8\u001c\u001d\u0013:Y')V<+N/\u0015P?";
      j[14] = "PfD,|'L|Fpf3\\\u007f\rab;ZzW,g?Ox\rϑ";
      j[15] = "s\u0007||\u0012}s\u0007k \u001eriLk>\u001egn=9gN";
      j[16] = "b\u0005f\fH\u001d~\u001fdPR\tn\u001c/AV\u0001h\u0019u\f[\u0018dYtK\u0014\u001fd\u0019eMMF{\u001edU\u0014$d\u0004utS\rzSBMV\u001d`\u0019";
      j[17] = "p\u0010DmU24\\Hl-ӑK\u001bGx\\3&MMqTH";
      j[18] = "3LEcyw.GI\fd|#1Lif\u0011f\u001c\u0015k1oe\u0019\u001f=\u000b";
      j[19] = "\u0006yQgY0Dx\u0006a6ѕ;;_<\nb\u0007{\u001bpR\t";
      j[20] = "\u000f3VF\n8\\|H\b5*So4\u0006V.\u000ehLTY!N\u0003\u000fSY2DnYYP:?";
      j[21] = "9\u0018%J\u0015lb\\8\u0007n2\u0000^.G\t$~]+M_\u001e9\fu\u0010T`:\t\u007fFn";
      j[22] = "w8`!H\u001ft=jwr\f7.9\"\t !57<\u001f*'(=FK\n~4j8H\u000ftbP}\u0017\r?(=+\u001d\u00047S";
      j[23] = "JBy;yx\u000e\u000eu:\u0001ŸqObsgmH\rc$a";
      j[24] = "BG\u001ch&\"AB\u0016>\u001c&\u0016THfw1{\u0016Vvda\u0003N\u0017k%\\AVUw!$\u0019\u0017H6\u001ce\u0010\u001cK5bf\u0015\u0016\u001d\u000f";
      j[25] = "[WGnN7[\u0007F#twjW\u0016#\u0013a\u0014T\u0013)E[S\u0005MtN%P\u0000G\"t";
      j[26] = "JS6\u001d\t8\u001aJ4\u0000lǸw\n&S\u000b<\t\t#Y]\u0006LV!\u0012\u0017k\u001a\\(\u001al9H\u000eq\bPy\fB)c";
      j[27] = "k(\u001b\u0017^\u001942AB$ċWhJRZ\fi8SPGi";
      j[28] = "\u0010\t%\u0018\u000f*\r\u0002)w\u0011!\u0018_9\u001a}w\u0019^4\f\u0010!\u0013W<w";
      j[29] = "HZoO0\u0012\f\u0016cNHµs\u00062V'\u001a\u0015\u001b9Z";
      j[30] = "\r0!\u001cH]R*{I2ϥ1qm\u0013\fWA.wIY";
      j[31] = "\\qAme2\u001ep\u0016k\nѼa2\u0014wvd\u000f|Jna";
      j[32] = "xYTJ\u00170t\u0018\b\u0014rŊ\u0011]UH\u0003 |\u000b_A\u000b[";
      j[33] = "v>x%s%2rt$\u000b5Mg|?l%2~!1`_$l};q =1s7\u000b";
      j[34] = "\u00046\u001d\u0007\u0012kF7J\u0001}ԙ9!\u0017\u0000\r>\u0004w@\u0011\u0014";
      j[35] = "pv\b|i\u000b o\na\fВM/\u00182k\u000f3,\u001d8=5";
      j[36] = "\u0004\u0006:#T/@J6\",Ճ?\u000f7jKoA\f2`\u001dU";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4]);
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     j[var4] = var13;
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
               var12 = j(870019309323358L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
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
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(870019309323358L, 0L);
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
                     j[var4] = var19;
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
               var23 = j(870019309323358L, 0L);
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
         if (var8 != 228 && var8 != 253 && var8 != 'Z' && var8 != 218) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 204) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'g') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 228) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 253) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Z') {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_6D58C2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
