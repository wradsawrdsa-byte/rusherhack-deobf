package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectSet;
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
import net.minecraft.class_151;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_A4B63F {
   private static Setting[] Ȗ;
   private static final long a = C_D10D50.a(5631323127300010618L, 6751697772302365104L, MethodHandles.lookup().lookupClass()).a(187428666414878L);
   private static final Object[] b = new Object[45];
   private static final String[] c = new String[45];

   public boolean Ƽ(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_A4B63F.a J
      // 03: ldc2_w 138938277378221
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 4510602334837740427
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_A4B63F.ռ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 0
      // 19: ldc2_w 4511093332065603012
      // 1c: lload 2
      // 1d: pop2
      // 1e: pop2
      // 1f: checkcast java/lang/String
      // 22: invokevirtual org/rusherhack/client/impl/C_A4B63F.ҝ (Ljava/lang/String;)Lorg/rusherhack/client/impl/C_17A0D4;
      // 25: dup
      // 26: astore 0
      // 27: aload 4
      // 29: ifnull 7a
      // 2c: ifnonnull 53
      // 2f: goto 3f
      // 32: ldc2_w 4509678885404884358
      // 35: lload 2
      // 36: pop2
      // 37: pop2
      // 38: checkcast net/minecraft/class_151
      // 3b: invokestatic org/rusherhack/client/impl/C_A4B63F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e: athrow
      // 3f: bipush 3
      // 40: bipush 2
      // 41: ishr
      // 42: bipush 1
      // 43: dup
      // 44: pop2
      // 45: ireturn
      // 46: ldc2_w 4509678885404884358
      // 49: lload 2
      // 4a: pop2
      // 4b: pop2
      // 4c: checkcast net/minecraft/class_151
      // 4f: invokestatic org/rusherhack/client/impl/C_A4B63F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 52: athrow
      // 53: ldc2_w 4509753308546720028
      // 56: lload 2
      // 57: pop2
      // 58: pop2
      // 59: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 5c: ldc2_w 4509639406574498956
      // 5f: lload 2
      // 60: pop2
      // 61: pop2
      // 62: invokevirtual org/rusherhack/client/C_D4316F.ӡ ()Lorg/rusherhack/client/impl/C_2EDE41;
      // 65: ldc2_w 4510788102458462828
      // 68: lload 2
      // 69: pop2
      // 6a: pop2
      // 6b: invokevirtual org/rusherhack/core/bind/BindManagerBase.getBindRegistry ()Lit/unimi/dsi/fastutil/objects/Object2ObjectMap;
      // 6e: aload 0
      // 6f: ldc2_w 4509342416165867160
      // 72: lload 2
      // 73: pop2
      // 74: pop2
      // 75: invokeinterface it/unimi/dsi/fastutil/objects/Object2ObjectMap.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 7a: pop
      // 7b: bipush 4
      // 7c: bipush 5
      // 7d: ixor
      // 7e: dup
      // 7f: dup
      // 80: pop2
      // 81: ireturn
   }

   public List<C_17A0D4> Ŭ() {
      long var1 = a ^ 20944476949434L;
      long var10000 = -3634530529468096356L;
      Setting[] var11 = ռ();
      ArrayList var4 = new ArrayList();
      Setting[] var3 = var11;
      var10000 = -3638149921286057461L;
      long var10001 = -3638318661404915813L;
      C_2EDE41 var13 = C_D4316F.π.ӡ();
      var10001 = -3634716401007550085L;
      Object2ObjectMap var14 = var13.getBindRegistry();
      var10001 = -3634448416162827440L;
      ObjectSet var15 = var14.keySet();
      var10001 = -3634563544875537135L;
      ObjectIterator var5 = var15.iterator();

      while (true) {
         var10001 = -3638259682934603702L;
         if (!var5.hasNext()) {
            break;
         }

         var10001 = -3638787946496088348L;
         IBindable var9;
         IBindable var16 = var9 = (IBindable)var5.next();

         label33: {
            try {
               if (var3 == null) {
                  break label33;
               }

               if (!(var16 instanceof C_17A0D4)) {
                  continue;
               }
            } catch (class_151 var8) {
               var10001 = -3638076872499933551L;
               throw a(var8);
            }

            var16 = var9;
         }

         C_17A0D4 var10 = (C_17A0D4)var16;
         long var10002 = -3634763196169428717L;
         var4.add(var10);
         if (var3 == null) {
            break;
         }
      }

      try {
         var10001 = -3634654964426322363L;
         if (!Setting.ϓ()) {
            a<"ä">(new Setting[4], -3638706101319973340L, var1);
         }

         return var4;
      } catch (class_151 var7) {
         var10001 = -3638076872499933551L;
         throw a(var7);
      }
   }

   public C_17A0D4 Õ(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_A4B63F.a J
      // 03: ldc2_w 20895600099503
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5087534519736888201
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_A4B63F.ռ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 4
      // 13: aload 0
      // 14: astore 5
      // 16: aload 5
      // 18: aload 1
      // 19: ldc2_w 5087081998940255686
      // 1c: lload 2
      // 1d: pop2
      // 1e: pop2
      // 1f: checkcast java/lang/String
      // 22: invokevirtual org/rusherhack/client/impl/C_A4B63F.ҝ (Ljava/lang/String;)Lorg/rusherhack/client/impl/C_17A0D4;
      // 25: aload 4
      // 27: ifnull 53
      // 2a: ifnull 4c
      // 2d: goto 3d
      // 30: ldc2_w 5086802936019436932
      // 33: lload 2
      // 34: pop2
      // 35: pop2
      // 36: checkcast net/minecraft/class_151
      // 39: invokestatic org/rusherhack/client/impl/C_A4B63F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c: athrow
      // 3d: aconst_null
      // 3e: areturn
      // 3f: ldc2_w 5086802936019436932
      // 42: lload 2
      // 43: pop2
      // 44: pop2
      // 45: checkcast net/minecraft/class_151
      // 48: invokestatic org/rusherhack/client/impl/C_A4B63F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4b: athrow
      // 4c: new org/rusherhack/client/impl/C_17A0D4
      // 4f: dup
      // 50: invokespecial org/rusherhack/client/impl/C_17A0D4.<init> ()V
      // 53: dup
      // 54: astore 0
      // 55: aload 1
      // 56: ldc2_w 5086218512207487574
      // 59: lload 2
      // 5a: pop2
      // 5b: pop2
      // 5c: checkcast java/lang/String
      // 5f: invokevirtual org/rusherhack/client/impl/C_17A0D4.б (Ljava/lang/String;)V
      // 62: ldc2_w 5086729887166273822
      // 65: lload 2
      // 66: pop2
      // 67: pop2
      // 68: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 6b: ldc2_w 5086561214683712654
      // 6e: lload 2
      // 6f: pop2
      // 70: pop2
      // 71: invokevirtual org/rusherhack/client/C_D4316F.ӡ ()Lorg/rusherhack/client/impl/C_2EDE41;
      // 74: aload 0
      // 75: dup_x1
      // 76: ldc2_w 5087692774092942723
      // 79: lload 2
      // 7a: pop2
      // 7b: pop2
      // 7c: checkcast org/rusherhack/core/bind/IBindable
      // 7f: invokeinterface org/rusherhack/client/api/bind/IBindManager.register (Lorg/rusherhack/core/bind/IBindable;)V 2
      // 84: areturn
   }

   public boolean ƛ(C_17A0D4 var1) {
      long var2 = a ^ 61021690174531L;
      long var10000 = -7315088659029408270L;
      long var10001 = -7315187168912584606L;
      C_2EDE41 var4 = C_D4316F.π.ӡ();
      long var10002 = -7315962090833491935L;
      var4.unregister(var1);
      int var5 = 3 & 5;
      return (boolean)(3 & 5);
   }

   public C_17A0D4 ҝ(String var1) {
      long var2 = a ^ 128885699095780L;
      long var10000 = -6137865841340217406L;
      Setting[] var8 = ռ();
      long var10002 = -6138384056727837820L;
      List var10001 = this.Ŭ();
      var10002 = -6133941241112659878L;
      Iterator var7 = var10001.iterator();
      Setting[] var4 = var8;

      label19:
      while (true) {
         long var11 = -6134984422130538732L;
         if (!var7.hasNext()) {
            return null;
         }

         long var12 = -6134452928213892678L;
         C_17A0D4 var6;
         C_17A0D4 var9 = var6 = (C_17A0D4)var7.next();

         do {
            long var13 = -6133990966464285149L;
            String var10 = var9.getName();
            var10002 = -6134364047819606050L;
            if (!var10.equalsIgnoreCase(var1)) {
               continue label19;
            }

            var9 = var6;
         } while (var4 == null);

         return var6;
      }
   }

   public static String U(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_A4B63F.a J
      // 03: ldc2_w 78885793298334
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 4
      // 0c: bipush 3
      // 0d: ishl
      // 0e: bipush 3
      // 0f: bipush 5
      // 10: ixor
      // 11: ixor
      // 12: bipush 4
      // 13: dup
      // 14: ishl
      // 15: bipush 2
      // 16: bipush 3
      // 17: ixor
      // 18: dup
      // 19: ishl
      // 1a: ixor
      // 1b: bipush 3
      // 1c: dup
      // 1d: ishl
      // 1e: bipush 2
      // 1f: bipush 5
      // 20: ixor
      // 21: ixor
      // 22: aload 5
      // 24: checkcast java/lang/String
      // 27: dup
      // 28: astore 5
      // 2a: ldc2_w -1034297223807871682
      // 2d: lload 1
      // 2e: pop2
      // 2f: pop2
      // 30: invokevirtual java/lang/String.length ()I
      // 33: dup
      // 34: newarray 5
      // 36: bipush 1
      // 37: dup
      // 38: pop2
      // 39: swap
      // 3a: bipush 3
      // 3b: bipush 5
      // 3c: iand
      // 3d: isub
      // 3e: dup_x2
      // 3f: istore 0
      // 40: astore 3
      // 41: istore 6
      // 43: dup_x2
      // 44: pop2
      // 45: istore 4
      // 47: iflt 9b
      // 4a: aload 3
      // 4b: aload 5
      // 4d: iload 0
      // 4e: dup_x1
      // 4f: ldc2_w -1033031031562966657
      // 52: lload 1
      // 53: pop2
      // 54: pop2
      // 55: invokevirtual java/lang/String.charAt (I)C
      // 58: iinc 0 -1
      // 5b: iload 4
      // 5d: ixor
      // 5e: i2c
      // 5f: castore
      // 60: iload 0
      // 61: iflt 9b
      // 64: goto 74
      // 67: ldc2_w -1033962113415515467
      // 6a: lload 1
      // 6b: pop2
      // 6c: pop2
      // 6d: checkcast net/minecraft/class_151
      // 70: invokestatic org/rusherhack/client/impl/C_A4B63F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 73: athrow
      // 74: aload 3
      // 75: aload 5
      // 77: iload 0
      // 78: iinc 0 -1
      // 7b: dup_x1
      // 7c: ldc2_w -1033031031562966657
      // 7f: lload 1
      // 80: pop2
      // 81: pop2
      // 82: invokevirtual java/lang/String.charAt (I)C
      // 85: iload 6
      // 87: ixor
      // 88: i2c
      // 89: castore
      // 8a: iload 0
      // 8b: goto 47
      // 8e: ldc2_w -1033962113415515467
      // 91: lload 1
      // 92: pop2
      // 93: pop2
      // 94: checkcast net/minecraft/class_151
      // 97: invokestatic org/rusherhack/client/impl/C_A4B63F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9a: athrow
      // 9b: new java/lang/String
      // 9e: dup
      // 9f: aload 3
      // a0: invokespecial java/lang/String.<init> ([C)V
      // a3: areturn
   }

   public static void Š(Setting[] var0) {
      Ȗ = var0;
   }

   public static Setting[] ռ() {
      return Ȗ;
   }

   static {
      long var0 = a ^ 109112655627958L;
      a();
      long var10000 = 4648838023225699728L;
      if (ռ() == null) {
         a<"ä">(new Setting[3], 4651312572610988840L, var0);
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 38;
               case 1 -> 39;
               case 2 -> 17;
               case 3 -> 31;
               case 4 -> 40;
               case 5 -> 57;
               case 6 -> 43;
               case 7 -> 58;
               case 8 -> 33;
               case 9 -> 49;
               case 10 -> 13;
               case 11 -> 50;
               case 12 -> 3;
               case 13 -> 20;
               case 14 -> 12;
               case 15 -> 5;
               case 16 -> 16;
               case 17 -> 7;
               case 18 -> 46;
               case 19 -> 2;
               case 20 -> 29;
               case 21 -> 21;
               case 22 -> 32;
               case 23 -> 52;
               case 24 -> 35;
               case 25 -> 9;
               case 26 -> 47;
               case 27 -> 28;
               case 28 -> 24;
               case 29 -> 59;
               case 30 -> 19;
               case 31 -> 23;
               case 32 -> 10;
               case 33 -> 26;
               case 34 -> 60;
               case 35 -> 25;
               case 36 -> 51;
               case 37 -> 61;
               case 38 -> 53;
               case 39 -> 54;
               case 40 -> 27;
               case 41 -> 62;
               case 42 -> 8;
               case 43 -> 56;
               case 44 -> 1;
               case 45 -> 14;
               case 46 -> 63;
               case 47 -> 34;
               case 48 -> 44;
               case 49 -> 36;
               case 50 -> 30;
               case 51 -> 15;
               case 52 -> 55;
               case 53 -> 4;
               case 54 -> 48;
               case 55 -> 11;
               case 56 -> 45;
               case 57 -> 18;
               case 58 -> 6;
               case 59 -> 37;
               case 60 -> 42;
               case 61 -> 0;
               case 62 -> 22;
               default -> 41;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      b[0] = "9\rf>Up2\u0002wq(h!\u0005~8";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = char.class;
      c[2] = "java/lang/Character";
      b[3] = "! :I.&=:8\u001542-9s\u00040:+<)I5>>>sώ";
      b[4] = "[DCwf4[DT+j;A\u000fT5j.F~\u0006l:";
      b[5] = "KOHX\nhbvTB\b4xbDAC%\u007fqB\u0004\u001e#dwND\nhCfS^\u0004(w8";
      b[6] = ")b]O\b\u0013\u0000[AU\nO\u001aOQVA^\u001d\\W\u0013\u001cX\u0006Z[S\b\u0013!KFI\u0006S\u0015\u0015";
      b[7] = void.class;
      c[7] = "java/lang/Void";
      b[8] = "f!Q~79z;S\"--j8\u00183*>l}T9+('\u0011_>!\u0001h=W7 >K2E5";
      b[9] = "|l)IQ\u0002`v+\u0015K\u0016pu`\u0004L\u0005v0,\u000eM\u0013=W\f\u000eM\u0013r|\"\u0002";
      b[10] = "\u0011\u0003\u0007\u0010X/\r\u0019\u0005LB;\u001d\u001aN]F3\u001b\u001f\u0014\u0010ѵ";
      b[11] = "$?!M\b\f8%#\u0011\u0012\u0018(&h\u0000\u0016\u0010.#2M\u0013\u0014;!hţ";
      b[12] = "n\tN i\u001dr\u0013L|s\tb\u0010\u0007mw\u0001d\u0015] r\u0005q\u0017\u0007ǵ";
      b[13] = "DR\u0005L7J@O\u0005]*J\u0003@JJ-VYOG\u00176AGCHM*\rbDA\\:W\u001fiIS<@YkJI";
      b[14] = "a8\u0007\u00115!j7\u0016^T/a<\u0012\u0004";
      b[15] = "\u000f\u0003~),0\u0011\u000bdfN,\u0016\u0016";
      b[16] = boolean.class;
      c[16] = "java/lang/Boolean";
      b[17] = "0Dx\u001db=,^zAx)<]1P\u007f::\u0018lVd<6Xx\u001dC-+Bv]w";
      b[18] = "\u0011Q\u000el\u0017,\u0015L\u000e}\n,VCAj\r0\fLL7\u0016'\u0012@Cm\nk7GJ|\u001a1+@T";
      b[19] = "\u0017\u000f8V,\u0010\u0013\u00128G1\u0010P\u001dwP6\f\n\u0012z\r-\u001b\u0014\u001euW1W1\u0019|F!\r7\u000fsQ#\r\u0011\t";
      b[20] = "g\u0012*K@\u0018y\u001a0\u0004'\u0019h\u0001=^\u0001\u001f";
      b[21] = "<}e$\u001f\u0002 ggx\u0005\u00160d,i\u0001\u001e6av$\f\u0007:!`c\u0003\u0013}F@c\u0003\u0013\u001enlk\n\u0012!";
      b[22] = "\u0002K#e\u0013 @P:\u001eD!WZ\u000bb/x\u000eI=\u007fH9O_|\u001e\u00169C]~rAz\u0006IB";
      b[23] = "\u007fS0\u001a!K'C<P@ҠE\u0000'J;\t$B<S@\u0005?\u0007uW<\u0005=_(+";
      b[24] = "\u000e\u0006&dR\u000b\b\u0004*9-\u001f\u000e\u0014;}Q\b\u0019{d6]U\u001f\u001a;dNZcFbt\u001cUZ\u001d;=\u0014e";
      b[25] = "sJ\u000ef\rR+Z\u0002,lňIOK7\tU7G\u0019;S,";
      b[26] = "\u00029WY>g\nk[\u0003Gp\u0004l7Uw#\u000e?WC$b\u0015\u0000]\u0000zb\fbQ\u0005%kh";
      b[27] = "\u0018\u0006cH{\u000e^KtFF\u000fH\bD[ \f\u007f\u0019a[=\u001c_\u0005\u000e\u000b|\u000f]DpX!^Dt";
      b[28] = "i\u001f\u0002\t:-?UM\u0004^Ϗ\u0003\u0005AP%pa\tD\u000f,\u0014";
      b[29] = " 3N.[t{k\rb$m7=M:Xk1P[5E='\"M/\u001bmK";
      b[30] = "9(Oc%pa8C)Dպ\u0003{^k*5;\u007fTl5\u000e";
      b[31] = "O:\u007f\u001ah]\u001cg.\u0003X@\u0013qK\u000f$#\u0015ci\u001f'[N;*SX";
      b[32] = "\nj34 \u000bHq*Oq\u0013Kh64]\u0005Pf(\"W\u0003MlRsw\u000bM=31l\u00126knrg\u000eTgk-nj";
      b[33] = "`Pxc,&oIyyI9`Ad\u0000 o7W'`6<vL\u0018";
      b[34] = "\u0010\"lCdTH2`\t\u0005ł*q}Kk\u0011\u0012uwLt*\u0017ubC5\u0013L,+K\u0005";
      b[35] = ">m Jmo>ox\u0017\u0011Ъ\u000e+p\u0012j/oik\u000b\u0011.6e*C(uo,\"s";
      b[36] = "6m\\\u007f;1tvE\u0004c=liAd\u0007i:oBe`({y\u0003\u0004";
      b[37] = "\u000b\u001fz<.!MRm2\u00132P\u0017z!r4J\u0000mN-\u007fF]k/r-UR\u0017s+=\u0007].(rt\u000fm";
      b[38] = "\u000e\u0006rXjt\u0006T~\u0002\u0013k\u0018RhTom\u001e?\u007f\\si\u0001FpErsd";
      b[39] = "Lc\u0018R{?La@\u000f\u0007,\u0011ee\u0002b.|%H\n|\u007f\u001dgS\u0013\u0007";
      b[40] = "HC-y\u0014AJ\u0018zj{ғw\u0010+s\u0005\u0013\u0005C\u007fr\u0015z";
      b[41] = "W'\u0011\u0002\rvX>\u0010\u0018hoS=7\f\u0018s:,M\\\u0013kX H\u0003\u001a\u000f";
      b[42] = "`dI<dtb?\u001e/\u000b·_8\u0012o` d:I8s";
      b[43] = "$[ix\u001e||Ke2\u007fk\u001e\u000f( \u0003:'\fj.\u0002\u0002%\t|5G;&Kr4\u007f";
      b[44] = "[O:\u001der\b\u0012k\u0004Uv\u0007\u00102\u001b8\f\u0003Eo\u0003jl\u0015\u0016.\u0018UeZO3Z5s\t\u000e(e";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4]);
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     b[var4] = var13;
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
               var12 = b(1038375693602382L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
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
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1038375693602382L, 0L);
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
                     b[var4] = var19;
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
               var23 = b(1038375693602382L, 0L);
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
         if (var8 != 'I' && var8 != 'a' && var8 != 'F' && var8 != 245) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'x') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 228) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'I') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'a') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'F') {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_A4B63F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
