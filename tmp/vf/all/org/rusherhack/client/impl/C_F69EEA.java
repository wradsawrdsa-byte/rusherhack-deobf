package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.client.api.ui.theme.IThemeManager;
import org.rusherhack.local.LocalAccess;

public final class C_F69EEA extends ҿ<C_8509E6> {
   private final List<C_8509E6> ʃ;
   private final C_DEDF8D Ҥ;
   private static final long b = C_D10D50.a(3516961047059501806L, 4665381280889804634L, MethodHandles.lookup().lookupClass()).a(88346977967688L);
   private static final long f;
   private static final Object[] n = new Object[46];
   private static final String[] o = new String[46];

   @Override
   public IFontRenderer getFontRenderer() {
      long var1 = b ^ 132627893683096L;
      long var10000 = -5937790525953750622L;
      long var10001 = -5938702630271133828L;
      C_B4FC8B var3 = C_D4316F.π.Է();
      var10001 = -5937760948276236211L;
      PanelHandlerBase var4 = var3.getClickGuiHandler();
      var10001 = -5937704317509930460L;
      return var4.getFontRenderer();
   }

   @Override
   public void ӣ(boolean var1) {
      int var10003 = 3 & 5;
      super.ӣ((boolean)(3 & 5));
   }

   @Override
   public List<C_8509E6> ϵ() {
      long var1 = b ^ 79927120346680L;
      long var10001 = -8055349102364153743L;
      return this.ʃ;
   }

   @Override
   public boolean charTyped(char var1) {
      return super.charTyped(var1);
   }

   @Override
   public IRenderer2D getRenderer() {
      long var1 = b ^ 71843838664070L;
      long var10000 = -5510572846191028292L;
      long var10001 = -5509234245777438366L;
      C_B4FC8B var3 = C_D4316F.π.Է();
      var10001 = -5510457436814119341L;
      PanelHandlerBase var4 = var3.getClickGuiHandler();
      var10001 = -5509466584886527304L;
      return var4.getRenderer();
   }

   @Override
   public Color þ() {
      long var1 = b ^ 79892826514665L;
      long var10000 = 5397998251589643987L;
      long var10001 = 5396523304753573901L;
      C_B4FC8B var3 = C_D4316F.π.Է();
      var10001 = 5398468984376528590L;
      ITheme var4 = var3.getClickGuiTheme();
      var10001 = 5396699796381983201L;
      return var4.getPrimaryColor();
   }

   @Override
   public double getScale() {
      long var1 = b ^ 38063642700806L;
      long var10000 = -4465843290928901902L;
      IThemeManager var3 = RusherHackAPI.getThemeManager();
      long var10001 = -4466068469002431872L;
      PanelHandlerBase var4 = var3.getClickGuiHandler();
      var10001 = -4464564273717293922L;
      return (double)var4.getScale();
   }

   public C_F69EEA(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_F69EEA.b J
      // 003: ldc2_w 81935970237914
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: aload 5
      // 00d: dup
      // 00e: iload 1
      // 00f: invokespecial org/rusherhack/client/impl/C_399573.<init> (I)V
      // 012: new java/util/ArrayList
      // 015: aload 5
      // 017: dup_x2
      // 018: dup
      // 019: pop2
      // 01a: dup
      // 01b: invokespecial java/util/ArrayList.<init> ()V
      // 01e: putfield org/rusherhack/client/impl/C_F69EEA.ʃ Ljava/util/List;
      // 021: new org/rusherhack/client/impl/C_DEDF8D
      // 024: aload 5
      // 026: dup
      // 027: pop2
      // 028: dup
      // 029: aload 5
      // 02b: invokespecial org/rusherhack/client/impl/C_DEDF8D.<init> (Lorg/rusherhack/client/impl/C_304BA0;)V
      // 02e: putfield org/rusherhack/client/impl/C_F69EEA.Ҥ Lorg/rusherhack/client/impl/C_DEDF8D;
      // 031: ldc2_w 6042534342163910010
      // 034: lload 2
      // 035: pop2
      // 036: pop2
      // 037: invokestatic org/rusherhack/client/impl/C_75C3F6.l ()[I
      // 03a: ldc2_w 6042292359008565216
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 043: ldc2_w 6041384796621973822
      // 046: lload 2
      // 047: pop2
      // 048: pop2
      // 049: invokevirtual org/rusherhack/client/C_D4316F.Է ()Lorg/rusherhack/client/impl/C_B4FC8B;
      // 04c: ldc2_w 6042396912858238479
      // 04f: lload 2
      // 050: pop2
      // 051: pop2
      // 052: invokevirtual org/rusherhack/client/impl/C_B4FC8B.getClickGuiHandler ()Lorg/rusherhack/client/api/ui/panel/PanelHandlerBase;
      // 055: ldc2_w 6041200329788815141
      // 058: lload 2
      // 059: pop2
      // 05a: pop2
      // 05b: invokevirtual org/rusherhack/client/api/ui/panel/PanelHandlerBase.getElements ()Ljava/util/List;
      // 05e: ldc2_w 6042045371099628253
      // 061: lload 2
      // 062: pop2
      // 063: pop2
      // 064: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 069: astore 1
      // 06a: astore 4
      // 06c: aload 1
      // 06d: ldc2_w 6042187524043929246
      // 070: lload 2
      // 071: pop2
      // 072: pop2
      // 073: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 078: ifeq 0e7
      // 07b: aload 1
      // 07c: ldc2_w 6041735218886558253
      // 07f: lload 2
      // 080: pop2
      // 081: pop2
      // 082: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 087: checkcast org/rusherhack/client/api/ui/ElementBase
      // 08a: dup
      // 08b: astore 0
      // 08c: aload 4
      // 08e: ifnull 0bd
      // 091: instanceof org/rusherhack/client/impl/C_C07718
      // 094: aload 4
      // 096: ifnull 107
      // 099: goto 0a9
      // 09c: ldc2_w 6041821336198987954
      // 09f: lload 2
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: checkcast net/minecraft/class_151
      // 0a5: invokestatic org/rusherhack/client/impl/C_F69EEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a8: athrow
      // 0a9: ifeq 06c
      // 0ac: goto 0bc
      // 0af: ldc2_w 6041821336198987954
      // 0b2: lload 2
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: checkcast net/minecraft/class_151
      // 0b8: invokestatic org/rusherhack/client/impl/C_F69EEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0bb: athrow
      // 0bc: aload 0
      // 0bd: checkcast org/rusherhack/client/impl/C_C07718
      // 0c0: astore 0
      // 0c1: aload 5
      // 0c3: ldc2_w 6041478431909702547
      // 0c6: lload 2
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: getfield org/rusherhack/client/impl/C_F69EEA.ʃ Ljava/util/List;
      // 0cc: new org/rusherhack/client/impl/C_8C03A7
      // 0cf: dup
      // 0d0: aload 5
      // 0d2: aload 0
      // 0d3: invokespecial org/rusherhack/client/impl/C_8C03A7.<init> (Lorg/rusherhack/client/impl/C_F69EEA;Lorg/rusherhack/client/impl/C_C07718;)V
      // 0d6: ldc2_w 6041306602516127376
      // 0d9: lload 2
      // 0da: pop2
      // 0db: pop2
      // 0dc: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0e1: pop
      // 0e2: aload 4
      // 0e4: ifnonnull 06c
      // 0e7: aload 5
      // 0e9: ldc2_w 6041478431909702547
      // 0ec: lload 2
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: getfield org/rusherhack/client/impl/C_F69EEA.ʃ Ljava/util/List;
      // 0f2: new org/rusherhack/client/impl/C_554476
      // 0f5: dup
      // 0f6: aload 5
      // 0f8: dup
      // 0f9: invokespecial org/rusherhack/client/impl/C_554476.<init> (Lorg/rusherhack/client/impl/C_F69EEA;Lorg/rusherhack/client/impl/C_F69EEA;)V
      // 0fc: ldc2_w 6041306602516127376
      // 0ff: lload 2
      // 100: pop2
      // 101: pop2
      // 102: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 107: pop
      // 108: return
   }

   @Override
   public boolean keyTyped(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_F69EEA.b J
      // 03: ldc2_w 15734593291582
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 3116244867986568606
      // 0c: lload 4
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/C_75C3F6.l ()[I
      // 13: astore 6
      // 15: aload 0
      // 16: iload 3
      // 17: istore 0
      // 18: astore 3
      // 19: iload 1
      // 1a: getstatic org/rusherhack/client/impl/C_F69EEA.f J
      // 1d: l2i
      // 1e: bipush 1
      // 1f: dup
      // 20: pop2
      // 21: aload 6
      // 23: ifnull 8c
      // 26: if_icmpne 8a
      // 29: goto 3a
      // 2c: ldc2_w 3115532944420780118
      // 2f: lload 4
      // 31: pop2
      // 32: pop2
      // 33: checkcast net/minecraft/class_151
      // 36: invokestatic org/rusherhack/client/impl/C_F69EEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 39: athrow
      // 3a: iload 0
      // 3b: bipush 2
      // 3c: bipush 1
      // 3d: dup
      // 3e: pop2
      // 3f: iand
      // 40: aload 6
      // 42: ifnull 8e
      // 45: goto 56
      // 48: ldc2_w 3115532944420780118
      // 4b: lload 4
      // 4d: pop2
      // 4e: pop2
      // 4f: checkcast net/minecraft/class_151
      // 52: invokestatic org/rusherhack/client/impl/C_F69EEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 55: athrow
      // 56: ifeq 8a
      // 59: goto 6a
      // 5c: ldc2_w 3115532944420780118
      // 5f: lload 4
      // 61: pop2
      // 62: pop2
      // 63: checkcast net/minecraft/class_151
      // 66: invokestatic org/rusherhack/client/impl/C_F69EEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 69: athrow
      // 6a: bipush 4
      // 6b: bipush 5
      // 6c: ixor
      // 6d: aload 3
      // 6e: ldc2_w 3115369464185825555
      // 71: lload 4
      // 73: pop2
      // 74: pop2
      // 75: invokevirtual org/rusherhack/client/impl/C_F69EEA.ΰ ()V
      // 78: bipush 1
      // 79: dup
      // 7a: pop2
      // 7b: ireturn
      // 7c: ldc2_w 3115532944420780118
      // 7f: lload 4
      // 81: pop2
      // 82: pop2
      // 83: checkcast net/minecraft/class_151
      // 86: invokestatic org/rusherhack/client/impl/C_F69EEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 89: athrow
      // 8a: bipush 0
      // 8b: bipush 1
      // 8c: dup
      // 8d: pop2
      // 8e: ireturn
   }

   private void ΰ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_F69EEA.b J
      // 03: ldc2_w 949836757235
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -7569936757902309293
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_75C3F6.l ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: astore 4
      // 15: ldc2_w -7569492440180329783
      // 18: lload 1
      // 19: pop2
      // 1a: pop2
      // 1b: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 1e: ldc2_w -7566604625305801705
      // 21: lload 1
      // 22: pop2
      // 23: pop2
      // 24: invokevirtual org/rusherhack/client/C_D4316F.Է ()Lorg/rusherhack/client/impl/C_B4FC8B;
      // 27: ldc2_w -7569515635301037274
      // 2a: lload 1
      // 2b: pop2
      // 2c: pop2
      // 2d: invokevirtual org/rusherhack/client/impl/C_B4FC8B.getClickGuiHandler ()Lorg/rusherhack/client/api/ui/panel/PanelHandlerBase;
      // 30: dup
      // 31: astore 0
      // 32: aload 3
      // 33: ifnull 5d
      // 36: instanceof org/rusherhack/client/impl/C_88FB25
      // 39: ifeq 91
      // 3c: goto 4c
      // 3f: ldc2_w -7570104406024354405
      // 42: lload 1
      // 43: pop2
      // 44: pop2
      // 45: checkcast net/minecraft/class_151
      // 48: invokestatic org/rusherhack/client/impl/C_F69EEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4b: athrow
      // 4c: aload 0
      // 4d: goto 5d
      // 50: ldc2_w -7570104406024354405
      // 53: lload 1
      // 54: pop2
      // 55: pop2
      // 56: checkcast net/minecraft/class_151
      // 59: invokestatic org/rusherhack/client/impl/C_F69EEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5c: athrow
      // 5d: checkcast org/rusherhack/client/impl/C_88FB25
      // 60: aload 4
      // 62: ldc2_w -7570518348725886405
      // 65: lload 1
      // 66: pop2
      // 67: pop2
      // 68: getfield org/rusherhack/client/impl/C_F69EEA.Ҥ Lorg/rusherhack/client/impl/C_DEDF8D;
      // 6b: ldc2_w -7566217439752498037
      // 6e: lload 1
      // 6f: pop2
      // 70: pop2
      // 71: checkcast org/rusherhack/client/impl/C_304BA0
      // 74: invokevirtual org/rusherhack/client/impl/C_88FB25.У (Lorg/rusherhack/client/impl/C_304BA0;)V
      // 77: aload 4
      // 79: ldc2_w -7570518348725886405
      // 7c: lload 1
      // 7d: pop2
      // 7e: pop2
      // 7f: getfield org/rusherhack/client/impl/C_F69EEA.Ҥ Lorg/rusherhack/client/impl/C_DEDF8D;
      // 82: bipush 2
      // 83: bipush 3
      // 84: ixor
      // 85: dup
      // 86: dup
      // 87: pop2
      // 88: ldc2_w -7570380725875801780
      // 8b: lload 1
      // 8c: pop2
      // 8d: pop2
      // 8e: invokevirtual org/rusherhack/client/impl/C_304BA0.ԃ (Z)V
      // 91: return
   }

   static {
      c();
      long var0 = b ^ 120410450633459L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -7116630482906967267L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)((int)(var4 >>> 56)),
            (byte)((int)(var4 >>> 48)),
            (byte)((int)(var4 >>> 40)),
            (byte)((int)(var4 >>> 32)),
            (byte)((int)(var4 >>> 24)),
            (byte)((int)(var4 >>> 16)),
            (byte)((int)(var4 >>> 8)),
            (byte)((int)var4)
         }
      );
      long var7 = ((long)var6[0] & 255L) << 56
         | ((long)var6[1] & 255L) << 48
         | ((long)var6[2] & 255L) << 40
         | ((long)var6[3] & 255L) << 32
         | ((long)var6[4] & 255L) << 24
         | ((long)var6[5] & 255L) << 16
         | ((long)var6[6] & 255L) << 8
         | (long)var6[7] & 255L;
      byte var10001 = -1;
      f = var7;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (o[var4] != null) {
         return var4;
      } else {
         Object var5 = n[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 12;
               case 1 -> 44;
               case 2 -> 0;
               case 3 -> 8;
               case 4 -> 26;
               case 5 -> 43;
               case 6 -> 62;
               case 7 -> 38;
               case 8 -> 33;
               case 9 -> 45;
               case 10 -> 30;
               case 11 -> 13;
               case 12 -> 20;
               case 13 -> 34;
               case 14 -> 29;
               case 15 -> 56;
               case 16 -> 17;
               case 17 -> 31;
               case 18 -> 40;
               case 19 -> 18;
               case 20 -> 16;
               case 21 -> 37;
               case 22 -> 21;
               case 23 -> 63;
               case 24 -> 5;
               case 25 -> 60;
               case 26 -> 6;
               case 27 -> 52;
               case 28 -> 1;
               case 29 -> 32;
               case 30 -> 51;
               case 31 -> 57;
               case 32 -> 55;
               case 33 -> 19;
               case 34 -> 22;
               case 35 -> 41;
               case 36 -> 4;
               case 37 -> 50;
               case 38 -> 36;
               case 39 -> 3;
               case 40 -> 35;
               case 41 -> 49;
               case 42 -> 61;
               case 43 -> 2;
               case 44 -> 48;
               case 45 -> 47;
               case 46 -> 9;
               case 47 -> 14;
               case 48 -> 27;
               case 49 -> 46;
               case 50 -> 42;
               case 51 -> 54;
               case 52 -> 39;
               case 53 -> 59;
               case 54 -> 25;
               case 55 -> 53;
               case 56 -> 28;
               case 57 -> 10;
               case 58 -> 15;
               case 59 -> 58;
               case 60 -> 23;
               case 61 -> 7;
               case 62 -> 11;
               default -> 24;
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

            o[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      n[0] = "\u001d%\u0005U'G\u0001?\u0007\t=S\u0011<L\u00189[\u00179\u0016U4B\u001by\u0010\u001e;V\u0017%L2\u0007W\u001c3\u0007\t4P\u001e2P?";
      n[1] = "3\u0017\u0015\u001d\u0005o/\r\u0017A\u001f{?\u000e\\P\u001bs9\u000b\u0006\u001d\u0016j5K\u0000V\u0019~9\u0017\\z%\u007f2\u0001\u0017A\u0012hn!";
      n[2] = "\u001e\u001e\u0000\u001cU\u0018\u0002\u0004\u0002@O\f\u0012\u0007IQK\u0004\u0014\u0002\u0013\u001cѸ";
      n[3] = "-\u0010-;\u0004%1\n/g\u001e1!\tdv\u001a9'\f>;\u001f=2\u000edҵ";
      n[4] = "(\u00198\u001cXi4\u0003:@B}$\u0000qQFu\"\u0005+\u001cKl.E*[\u0004l&\u0005:^\u0004L&\u0005:^b})\u000f3WX^&\u0018:";
      n[5] = "}[%\u001f\u0007naA'C\u001dzqBlR\u0019rwG6\u001f\u0014k{\u00077X[ozL/T[RFA'\\\u0010";
      n[6] = "W\u000b6I}yJ\u001enk<tR\u0018";
      n[7] = "\u0010\u0014|`\u0017I\f\u000e~<\r]\u001c\r5-\tU\u001a\bo`\fQ\u000f\n5\u0080";
      n[8] = "\u001a\n3\u001a\u0004\u000f\u0006\u00101F\u001e\u001b\u0016\u0013zW\u001a\u0013\u0010\u0016 \u001a\u001f\u0017\u0005\u0014zӆ";
      n[9] = void.class;
      o[9] = "java/lang/Void";
      n[10] = "Ik\u000b\u0000\u0006\u007fUq\t\\\u001ckErBM\u0018cCw\u0018\u0000\u001dgVuBʠ";
      n[11] = "sEC=s\u001asETa\u007f\u0015i\u000eT\u007f\u007f\u0000n\u007f\u0006&/";
      n[12] = "{]M?]]gGOcGIwD\u0004rCAqA^?FEdC\u0004ǿ";
      n[13] = boolean.class;
      o[13] = "java/lang/Boolean";
      n[14] = "\u00026\u001fGSG\u001e,\u001d\u001bIS\u000e/V\nM[\b*\fGH_\u001d(VЁ";
      n[15] = "\u0019.";
      n[16] = "{,QA\u00027g6S\u001d\u0018#w5\u0018\f\u001c+q0BA\u00112}pC\u0006^\u0007x;[\n\u001e6\\?X\u000b\u001c'f\u001cW\u001c\u0015";
      n[17] = float.class;
      o[17] = "java/lang/Float";
      n[18] = "\u0005\u0019VKn \u0019\u0003T\u0017t4\t\u0000\u001f\u0006p<\u000f\u0005EK}%\u0003ED\f2!\u0002\u000e\\\u00002\u001c>\u0003T\by\u0018\u000b\u0005P\u0002y'";
      n[19] = "RN{UVPNTy\tLD^W2\u0018HLXRhUEUT\u0012N\u000eWMXNT\u001aGN|lU";
      n[20] = "lF5aaLp\\7={X`_|,\u007fPfZ&arIj\u001a *}]fF|)|Ww\u001a\u001b\t|Wwf7!w\\qQ ";
      n[21] = "aT \u0014,)\u007f\\:[N5xA";
      n[22] = "kp\u0002_O3`\u007f\u0013\u0010.=kt\u0017J";
      n[23] = "\rc=|&Y\u0013k'3AX\u0002p*ig^";
      n[24] = ")\rlD\u0002w \u000bj=\u0016v8:y[\u0015v>\rn=@! \u001dm\f\u001bw;\u000e\u0014";
      n[25] = "\bC\u001dz]6PN\u001f?lѱ4\u0003\u001f)\u0001\"H\u0006]y\\Z\n\\\\%\u000f!V^\u00028l";
      n[26] = "\u000f\n&q(<^\u000ft1\u0012h\b\u000e\u001f${c\br/wjj\u0002C.(cye";
      n[27] = "\u0001#\u001c[TnR8\u0011Q9:V/?VT0V5\u000eI98Xn\rH\u0002m\u00069\u00122";
      n[28] = "\u0019\u0016]\u0010\"7\u0011X^_Bմ SO\u0019:7\u001c\u0006]\u0007#K";
      n[29] = "C7V^x\u0003\u0016i\u0001A\u0002QB8kO3W\u0013*TNmD\u0014TZEkX\u0013dS\u001drU.";
      n[30] = "'R2U\u0012ga\u001c2V/4q\\\fSN>uZ%bH?{ZT\u0015\u001fdsN4J_6n ";
      n[31] = "!1{\u000f*Jx1g]Pʨ\u001ec`\t/Y%6>^0";
      n[32] = "Qh\"m4\b\bh>?Nϙni8g.\u0002\u00155:93a";
      n[33] = "@\u0006\u0017\t M\u0015\u0014\t\u0010\\\u001e\u0017\u001a'\u0015=\u001a\u0019)\u0011\u0010\u0000\u0011\u0017\u0003\u0001qg\u0003\u001c\u001aQM!M\u001c\u0019l";
      n[34] = "(Bc~a.qB\u007f,\u001b.\u0017B|8j&,C'tgG(\u001af4z|)A*9\u001b";
      n[35] = "ZEX0[)ND\u0002p`,XY\u0018\t\u000e{Z\u0014\u001a6\u000f%I\u0013d";
      n[36] = "\f/H.\u0013[U/T|iҞ3 @oU\\Q!Av\r";
      n[37] = "UE[+\u00016\u000e\u0019\f-m7SY}u\f3]jKp-1XIR|\u0017X\u0004UXx\u0000cWNUrm";
      n[38] = "#\u0003W\u000bik&A\u0007V\u0011Ԝ\u001e@_\u000fq*.I\u0007\u0016|\u0017 \u0013\n\u0006rl|\u0011T\u001b\u0011";
      n[39] = "{?!@yE.av_\u0003\u001fj1fV\u007f\u0019l\\sS?G-?gRe\u0007\u0016";
      n[40] = "Z\\_F3\u0006X\u000b\r\u001a\u0003\u0003[N<\u001dn\t[w\t\u001bj\u0003[H`\u0016c\u0001\f^\u000eM?V\n2";
      n[41] = "l'\u0010zz&x&J:A%j0j.19\u0003zH*!x3s\u00103,E";
      n[42] = "\u0006PUgYeSBK~%6QLe{D2_\u007fS~e0Z\\Jr_Y\u0006@@vHbU[M|%";
      n[43] = "K]/,I}C\u0013,c)ωr\u001b\",[a\u000e\u0013l/\u0014";
      n[44] = "S_1N`\u001c\u000e[e^\r\u001ebKvFvB\u001c@mRnz";
      n[45] = "\u007f3_k_\u0002,(Ra2V(?\u007feTE\u001f.Wn_C(91o\u000bV:)\u0000fCY+C";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = n[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(o[var4]);
            n[var4] = var5;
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
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = o[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               n[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     n[var4] = var13;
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
               var12 = n(1550055936707606L, 0L);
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
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = o[var4];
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
               n[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(1550055936707606L, 0L);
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
                     n[var4] = var19;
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
               var23 = n(1550055936707606L, 0L);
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
         if (var8 != 237 && var8 != 'e' && var8 != 'R' && var8 != 209) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 225) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 219) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 237) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'e') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'R') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_F69EEA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
