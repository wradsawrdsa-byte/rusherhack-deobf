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
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.events.game.C_5D8593;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_7B8EFD extends ToggleableModule {
   private final BooleanSetting Խ;
   private final BooleanSetting ő;
   private static final long a = C_D10D50.a(-581564579451157706L, -5487635282987608830L, MethodHandles.lookup().lookupClass()).a(196731789896778L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] g = new Object[51];
   private static final String[] i = new String[51];

   @Subscribe
   private void ԁ(C_5D8593 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_7B8EFD.a J
      // 003: ldc2_w 28291258490665
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 6256383348178796800
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 1
      // 017: ldc2_w 6259254503980872949
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/client/impl/events/game/C_5D8593.Ʊ ()Lnet/minecraft/class_2680;
      // 020: dup
      // 021: astore 0
      // 022: aload 4
      // 024: ifnull 083
      // 027: ldc2_w 6259090792260661962
      // 02a: lload 2
      // 02b: pop2
      // 02c: pop2
      // 02d: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 030: ldc2_w 6257972889575918301
      // 033: lload 2
      // 034: pop2
      // 035: pop2
      // 036: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 039: ldc2_w 6259555448305190570
      // 03c: lload 2
      // 03d: pop2
      // 03e: pop2
      // 03f: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 042: aload 1
      // 043: ldc2_w 6259329782545758100
      // 046: lload 2
      // 047: pop2
      // 048: pop2
      // 049: invokevirtual org/rusherhack/client/impl/events/game/C_ED5F54.ͳ ()Lnet/minecraft/class_2338;
      // 04c: ldc2_w 6256422264623600006
      // 04f: lload 2
      // 050: pop2
      // 051: pop2
      // 052: checkcast net/minecraft/class_2338
      // 055: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 058: ldc2_w 6259090792260661962
      // 05b: lload 2
      // 05c: pop2
      // 05d: pop2
      // 05e: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 061: if_acmpne 082
      // 064: goto 074
      // 067: ldc2_w 6259824961000060812
      // 06a: lload 2
      // 06b: pop2
      // 06c: pop2
      // 06d: checkcast net/minecraft/class_151
      // 070: invokestatic org/rusherhack/client/impl/Module_7B8EFD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 073: athrow
      // 074: return
      // 075: ldc2_w 6259824961000060812
      // 078: lload 2
      // 079: pop2
      // 07a: pop2
      // 07b: checkcast net/minecraft/class_151
      // 07e: invokestatic org/rusherhack/client/impl/Module_7B8EFD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 081: athrow
      // 082: aload 0
      // 083: ldc2_w 6259420746150508506
      // 086: lload 2
      // 087: pop2
      // 088: pop2
      // 089: invokevirtual net/minecraft/class_4970$class_4971.method_26215 ()Z
      // 08c: dup
      // 08d: istore 0
      // 08e: aload 4
      // 090: ifnull 0f0
      // 093: ifeq 0ef
      // 096: goto 0a6
      // 099: ldc2_w 6259824961000060812
      // 09c: lload 2
      // 09d: pop2
      // 09e: pop2
      // 09f: checkcast net/minecraft/class_151
      // 0a2: invokestatic org/rusherhack/client/impl/Module_7B8EFD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a5: athrow
      // 0a6: aload 5
      // 0a8: ldc2_w 6256603365774268249
      // 0ab: lload 2
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: getfield org/rusherhack/client/impl/Module_7B8EFD.Խ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0b1: ldc2_w 6258922806788870349
      // 0b4: lload 2
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0ba: checkcast java/lang/Boolean
      // 0bd: ldc2_w 6259705097730285895
      // 0c0: lload 2
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0c6: aload 4
      // 0c8: ifnull 0f0
      // 0cb: goto 0db
      // 0ce: ldc2_w 6259824961000060812
      // 0d1: lload 2
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: checkcast net/minecraft/class_151
      // 0d7: invokestatic org/rusherhack/client/impl/Module_7B8EFD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0da: athrow
      // 0db: ifne 0ef
      // 0de: goto 0ee
      // 0e1: ldc2_w 6259824961000060812
      // 0e4: lload 2
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: checkcast net/minecraft/class_151
      // 0ea: invokestatic org/rusherhack/client/impl/Module_7B8EFD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ed: athrow
      // 0ee: return
      // 0ef: iload 0
      // 0f0: aload 4
      // 0f2: ifnull 170
      // 0f5: ifne 151
      // 0f8: goto 108
      // 0fb: ldc2_w 6259824961000060812
      // 0fe: lload 2
      // 0ff: pop2
      // 100: pop2
      // 101: checkcast net/minecraft/class_151
      // 104: invokestatic org/rusherhack/client/impl/Module_7B8EFD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 107: athrow
      // 108: aload 5
      // 10a: ldc2_w 6256537652918867507
      // 10d: lload 2
      // 10e: pop2
      // 10f: pop2
      // 110: getfield org/rusherhack/client/impl/Module_7B8EFD.ő Lorg/rusherhack/core/setting/BooleanSetting;
      // 113: ldc2_w 6258922806788870349
      // 116: lload 2
      // 117: pop2
      // 118: pop2
      // 119: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 11c: checkcast java/lang/Boolean
      // 11f: ldc2_w 6259705097730285895
      // 122: lload 2
      // 123: pop2
      // 124: pop2
      // 125: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 128: aload 4
      // 12a: ifnull 170
      // 12d: goto 13d
      // 130: ldc2_w 6259824961000060812
      // 133: lload 2
      // 134: pop2
      // 135: pop2
      // 136: checkcast net/minecraft/class_151
      // 139: invokestatic org/rusherhack/client/impl/Module_7B8EFD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13c: athrow
      // 13d: ifne 151
      // 140: goto 150
      // 143: ldc2_w 6259824961000060812
      // 146: lload 2
      // 147: pop2
      // 148: pop2
      // 149: checkcast net/minecraft/class_151
      // 14c: invokestatic org/rusherhack/client/impl/Module_7B8EFD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14f: athrow
      // 150: return
      // 151: aload 1
      // 152: aload 4
      // 154: ifnull 18b
      // 157: ldc2_w 6258953587092990396
      // 15a: lload 2
      // 15b: pop2
      // 15c: pop2
      // 15d: invokevirtual org/rusherhack/client/impl/events/game/C_5D8593.ʣ ()I
      // 160: goto 170
      // 163: ldc2_w 6259824961000060812
      // 166: lload 2
      // 167: pop2
      // 168: pop2
      // 169: checkcast net/minecraft/class_151
      // 16c: invokestatic org/rusherhack/client/impl/Module_7B8EFD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16f: athrow
      // 170: getstatic org/rusherhack/client/impl/Module_7B8EFD.f J
      // 173: l2i
      // 174: bipush 1
      // 175: dup
      // 176: pop2
      // 177: if_icmpne 19a
      // 17a: aload 1
      // 17b: goto 18b
      // 17e: ldc2_w 6259824961000060812
      // 181: lload 2
      // 182: pop2
      // 183: pop2
      // 184: checkcast net/minecraft/class_151
      // 187: invokestatic org/rusherhack/client/impl/Module_7B8EFD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 18a: athrow
      // 18b: bipush 5
      // 18c: bipush 2
      // 18d: ishr
      // 18e: dup
      // 18f: dup
      // 190: pop2
      // 191: ldc2_w 6257824208906612073
      // 194: lload 2
      // 195: pop2
      // 196: pop2
      // 197: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 19a: return
   }

   public Module_7B8EFD() {
      long var1 = a ^ 75786316236318L;
      short var10005 = 5623;
      long var10006 = 5382770556305765626L ^ var1;
      short var12 = 21318;
      long var10007 = 1496864348789682762L ^ var1;
      String var13 = C_78E698.ġ("W'b#b;s&'6k<b;sxt<c0'2o:t!'7k:d>t");
      var10007 = -8076838092393866965L;
      super("NoGlitchBlocks", var13, ModuleCategory.WORLD);
      short var14 = 23967;
      var10007 = 208817316226284688L ^ var1;
      var10007 = -8076539339929733601L;
      int var21 = 3 & 5;
      int var10009 = 3 & 5;
      long var10008 = -8076112068043130663L;
      this.ő = new BooleanSetting("NoGlitchBlocks", Boolean.valueOf((boolean)var21));
      var10005 = 22346;
      var10006 = 5793717406250677828L ^ var1;
      var10006 = -8075149968268177287L;
      String var7 = C_78E698.ġ("E'b4l");
      int var17 = 4 ^ 5;
      int var23 = 4 ^ 5;
      var10007 = -8076112068043130663L;
      this.Խ = new BooleanSetting(var7, Boolean.valueOf((boolean)var17));
      int var10003 = 1;
      Setting[] var10001 = new Setting[2];
      var10003 = (boolean)1;
      var10003 = 2 & 5;
      int var8 = 1;
      long var9 = -8078065136876056828L;
      var10001[var10003] = this.ő;
      var10003 = 3 >> 1;
      var8 = 3 >> 1;
      long var11 = -8078130849416884626L;
      var10001[var10003] = this.Խ;
      d<"D">(this, var10001, -8077096930834741032L, var1);
   }

   @Override
   public boolean isListening() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_7B8EFD.a J
      // 03: ldc2_w 138848380613869
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4821309615955039548
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: invokespecial org/rusherhack/client/api/feature/module/ToggleableModule.isListening ()Z
      // 16: aload 3
      // 17: ifnull b7
      // 1a: ifeq b3
      // 1d: goto 2d
      // 20: ldc2_w -4820194852601406392
      // 23: lload 1
      // 24: pop2
      // 25: pop2
      // 26: checkcast net/minecraft/class_151
      // 29: invokestatic org/rusherhack/client/impl/Module_7B8EFD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2c: athrow
      // 2d: ldc2_w -4819785237464850151
      // 30: lload 1
      // 31: pop2
      // 32: pop2
      // 33: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 36: ldc2_w -4820028244140664989
      // 39: lload 1
      // 3a: pop2
      // 3b: pop2
      // 3c: invokevirtual net/minecraft/class_310.method_1542 ()Z
      // 3f: aload 3
      // 40: ifnull b7
      // 43: goto 53
      // 46: ldc2_w -4820194852601406392
      // 49: lload 1
      // 4a: pop2
      // 4b: pop2
      // 4c: checkcast net/minecraft/class_151
      // 4f: invokestatic org/rusherhack/client/impl/Module_7B8EFD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 52: athrow
      // 53: ifne b3
      // 56: goto 66
      // 59: ldc2_w -4820194852601406392
      // 5c: lload 1
      // 5d: pop2
      // 5e: pop2
      // 5f: checkcast net/minecraft/class_151
      // 62: invokestatic org/rusherhack/client/impl/Module_7B8EFD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 65: athrow
      // 66: ldc2_w -4820315505854462831
      // 69: lload 1
      // 6a: pop2
      // 6b: pop2
      // 6c: getstatic org/rusherhack/client/impl/Module_7488B7.ӈ Lorg/rusherhack/client/impl/Module_7488B7;
      // 6f: ldc2_w -4820110743114670135
      // 72: lload 1
      // 73: pop2
      // 74: pop2
      // 75: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 78: aload 3
      // 79: ifnull b7
      // 7c: goto 8c
      // 7f: ldc2_w -4820194852601406392
      // 82: lload 1
      // 83: pop2
      // 84: pop2
      // 85: checkcast net/minecraft/class_151
      // 88: invokestatic org/rusherhack/client/impl/Module_7B8EFD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8b: athrow
      // 8c: ifne b3
      // 8f: goto 9f
      // 92: ldc2_w -4820194852601406392
      // 95: lload 1
      // 96: pop2
      // 97: pop2
      // 98: checkcast net/minecraft/class_151
      // 9b: invokestatic org/rusherhack/client/impl/Module_7B8EFD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9e: athrow
      // 9f: bipush 2
      // a0: bipush 3
      // a1: ixor
      // a2: dup
      // a3: dup
      // a4: pop2
      // a5: ireturn
      // a6: ldc2_w -4820194852601406392
      // a9: lload 1
      // aa: pop2
      // ab: pop2
      // ac: checkcast net/minecraft/class_151
      // af: invokestatic org/rusherhack/client/impl/Module_7B8EFD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b2: athrow
      // b3: bipush 0
      // b4: bipush 1
      // b5: dup
      // b6: pop2
      // b7: ireturn
   }

   static {
      b();
      long var5 = a ^ 127447131216500L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[4];
      int var12 = 0;
      String var11 = "½\u0093x\u0091\u00adENZÓTxÏøí{rÔÃ\u0085H ]\u0015º÷\u007fºh\t¶\u0013\u0090@$\u007f·ñHûmðzÉ\u001böÀæ\nùhÞ\u009d.é\u0016\u001f\u0085Ñ¸åS\u009dÚê#¶2*ðÁÍÝ7q\u0005Ãä´öà\u0088\u009b|ÔT\u0093\u000e\u000bßYo8ê\u0097SEd";
      int var13 = "½\u0093x\u0091\u00adENZÓTxÏøí{rÔÃ\u0085H ]\u0015º÷\u007fºh\t¶\u0013\u0090@$\u007f·ñHûmðzÉ\u001böÀæ\nùhÞ\u009d.é\u0016\u001f\u0085Ñ¸åS\u009dÚê#¶2*ðÁÍÝ7q\u0005Ãä´öà\u0088\u009b|ÔT\u0093\u000e\u000bßYo8ê\u0097SEd"
         .length();
      char var10 = ' ';
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = a(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     b = var14;
                     c = new String[4];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -1644407735158568499L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)((int)(var2 >>> 56)),
                           (byte)((int)(var2 >>> 48)),
                           (byte)((int)(var2 >>> 40)),
                           (byte)((int)(var2 >>> 32)),
                           (byte)((int)(var2 >>> 24)),
                           (byte)((int)(var2 >>> 16)),
                           (byte)((int)(var2 >>> 8)),
                           (byte)((int)var2)
                        }
                     );
                     long var30 = ((long)var4[0] & 255L) << 56
                        | ((long)var4[1] & 255L) << 48
                        | ((long)var4[2] & 255L) << 40
                        | ((long)var4[3] & 255L) << 32
                        | ((long)var4[4] & 255L) << 24
                        | ((long)var4[5] & 255L) << 16
                        | ((long)var4[6] & 255L) << 8
                        | (long)var4[7] & 255L;
                     var10001 = -1;
                     f = var30;
                     return;
                  }

                  var10 = var11.charAt(var17);
                  break;
               default:
                  var14[var12++] = var26;
                  if ((var17 += var10) < var13) {
                     var10 = var11.charAt(var17);
                     continue label37;
                  }

                  var11 = "â\u0006°µ\u0094\b\u0017\u0013÷\u0001¢áÁ\u0010ý\u0090\u0010éG-=èå\u000f,õ\u0086r\u0014ò©rØ";
                  var13 = "â\u0006°µ\u0094\b\u0017\u0013÷\u0001¢áÁ\u0010ý\u0090\u0010éG-=èå\u000f,õ\u0086r\u0014ò©rØ".length();
                  var10 = 16;
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
            var10001 = 0;
         }
      }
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 28398;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_7B8EFD", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes("ISO-8859-1");
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_7B8EFD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 19;
               case 1 -> 5;
               case 2 -> 52;
               case 3 -> 45;
               case 4 -> 17;
               case 5 -> 0;
               case 6 -> 44;
               case 7 -> 3;
               case 8 -> 32;
               case 9 -> 48;
               case 10 -> 34;
               case 11 -> 30;
               case 12 -> 33;
               case 13 -> 36;
               case 14 -> 11;
               case 15 -> 38;
               case 16 -> 2;
               case 17 -> 6;
               case 18 -> 28;
               case 19 -> 56;
               case 20 -> 63;
               case 21 -> 25;
               case 22 -> 27;
               case 23 -> 57;
               case 24 -> 8;
               case 25 -> 23;
               case 26 -> 53;
               case 27 -> 10;
               case 28 -> 50;
               case 29 -> 9;
               case 30 -> 31;
               case 31 -> 51;
               case 32 -> 20;
               case 33 -> 61;
               case 34 -> 18;
               case 35 -> 47;
               case 36 -> 60;
               case 37 -> 41;
               case 38 -> 21;
               case 39 -> 26;
               case 40 -> 46;
               case 41 -> 40;
               case 42 -> 12;
               case 43 -> 16;
               case 44 -> 54;
               case 45 -> 4;
               case 46 -> 22;
               case 47 -> 29;
               case 48 -> 62;
               case 49 -> 15;
               case 50 -> 39;
               case 51 -> 13;
               case 52 -> 58;
               case 53 -> 1;
               case 54 -> 35;
               case 55 -> 7;
               case 56 -> 14;
               case 57 -> 43;
               case 58 -> 55;
               case 59 -> 59;
               case 60 -> 37;
               case 61 -> 24;
               case 62 -> 42;
               default -> 49;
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

   private static void b() {
      g[0] = "s:\u0001_[_o \u0003\u0003AK\u007f#H\u0012ECy&\u0012_@Gl$Hǡ";
      g[1] = "~\r\u001a\u0000@\u0011\u000b-\u0011\u000fQ^v5\u0002\bX\u0017\u001e";
      g[2] = ")\b\\?8&5\u0012^c\"2%\u0011\u0015r&:#\u0014O?#>6\u0016\u0015Ӣ";
      g[3] = "M\b'\u001cWAQ\u0012%@MUA\u0011nQI]G\u00144\u001cLYR\u0016nм";
      g[4] = "#\bh=o\u0019#\b\u007fac\u00169C\u007f\u007fc\u0003>2-&3";
      g[5] = "S\"\bJ+>O8\n\u00161*_;A\u00075\"Y>\u001bJ8;U~\t\u00018?I\"\nJ4$X%\u0003\u0001w\u001fS7\b\b<*^<\n)6/I<\n";
      g[6] = boolean.class;
      i[6] = "java/lang/Boolean";
      g[7] = "l\rcy\b-l\rt%\u0004\"vFt;\u00047q7$fU";
      g[8] = "\u0003GPX\u000bt\u001f]R\u0004\u0011`\u000f^\u0019\u0015\u0015h\t[CX\u0018q\u0005\u001bp\u001a\u0016c\rYD";
      g[9] = "SI\u001fU\\SSI\b\tP\\I\u0002\b\u0017PINs]H\t";
      g[10] = "ur:73\u0012ur-k?\u001do9-u?\bhH|*mC";
      g[11] = "\u0005I^\u0019gY\u0005IIEkV\u001f\u0002I[kC\u0018s\u0018\u00012\u0000";
      g[12] = "yO^?}1eU\\cg%uV\u0017r`6s\u0013Jt{0\u007fS^?M+yQ\\pa\u0017sIMxa#";
      g[13] = "CU\u0011|.\u0011_O\u0013 4\u0005OLX10\rII\u0002|5\t\\KX7*\u0001BS\u0005|;\u0005ABXԦ";
      g[14] = int.class;
      i[14] = "java/lang/Integer";
      g[15] = "-\u000bn`@O1\u0011l<Z[!\u0012'-]H'Wz+FN+\u0017n`a_6\r` U";
      g[16] = "\u0007\u0016,9G(\f\u0019=v&&\u0007\u00129,";
      g[17] = "T\u001a_5e{T\u001aHiitNQHwiaI \u0019)<*";
      g[18] = "\u0000A\b_\u000e4\u001c[\n\u0003\u0014 \fXA\u0012\u0010(\n]\u001b_\u0015,\u001f_A\u0014\n$\u0001G\u001c_\u001b \u0002VA\u009d";
      g[19] = ">Y4zf%5V%5\n&;T'z&";
      g[20] = "<5@/OY /BsUM0,\tbR^6iBwXB'iSxMI}\u0002QdSX\u0010&IbX@?&EmX";
      g[21] = void.class;
      i[21] = "java/lang/Void";
      g[22] = "M\u0001}R[tQ\u001b\u007f\u000eA`A\u00184\u001fEhG\u001dnRHqK]o\u0015\u0007vK\u001d~\u0013^/u\u001at\u0018Fvt\u001a\u007f\u000ba`L\u0017v\u0019[CC\u0000\u007f";
      g[23] = "@J:\u0014\u001a>KE+[g&XB\"\u0012";
      g[24] = "\u000f\u001c6@1B\u0013\u00064\u001c+V\u0003\u0005\u007f\r/^\u0005\u0000%@\"G\t@7\u000b\"C\u0015\u001c4@.X\u0004\u001b=\u000bmz\u000f\n$\u0002&t\u0001\u001a4\t,E\u0019";
      g[25] = "0:\"V4s,  \n.g<#k\u001b*o:&1V'v6f#\u001d'r*: V+i;=)\u001dhK0,0\u0014#";
      g[26] = "_\u0015\u0018.wuv,\u00044u)l8\u00147>8k+\u0012rc>p-\u001e2wuW<\u0003(y5cb";
      g[27] = "]\u00036M\n=A\u00194\u0011\u0010)Q\u001a\u007f\u0000\u0014!W\u001f%M\u0011%B\u001d\u007fğ";
      g[28] = "\u0017\u0017\u0007b3iH\u0016YmRsD\u0010\u0004:>A\u0019W^eR)GP],-zBS\n]mj\u0013\u0015\u0015`.gR\u0015d";
      g[29] = "\u0000V\u0014rV=\u001b\u001bJ\fʕB^\u0005DwS{\u001d\u0002G3-";
      g[30] = "`~=\u0012.\u001f;\u007f-\u0003S\u0558Z.4\u0002n\u0006'p(\b\"";
      g[31] = "V\u0003lW\u0006#\r\u0002|F{ĈlSeGF:\u0011\ryM\n";
      g[32] = "@YO\u0010&L\t\u0004[\u0014Bʗq\u0004S\u000f+\u0003\u0011^E\n}<";
      g[33] = "w,$\u001bL3\"2xF}es,\u001b\u0016\u0019wsP/\u0006\u0005vwm8\u0004\u0017w\u001e";
      g[34] = "2M\u0010,`Zq@Q,\u0011\u0002`MJ2}07\u000f\u0010m-gf\\[>aYn\u0001V)\u0011";
      g[35] = "7[[ix\u007f*S\twAc2TMd\u0006s[\f\u0000j>}?@[t-\u001d7[[ix\u007f*S\twA";
      g[36] = "\u001d\niBt\rTW}F\u0010Ǆ,Yy\u001bi\f\u0011\u001atZi}";
      g[37] = "UqDW\r'@d\u001b\u00023`;bE\u0002JpJtE\u000e\bLTmI\u0017\u000f=BmEU3";
      g[38] = ",L-5mUoAl5\u001c\r~Lw+p?)\u000e-u!h/\u0000t3|\fc[j \u001c";
      g[39] = "\u0003e\u0016$$\u000f\u0014\"G.I͌h$\u0011jpF\u0017w\u0014i'7";
      g[40] = "]ri\u0004F}\u0003ky\u0011x(\u0000`a\u0013/\u007f_=:\u007fF=\u00022d\u0000\u0019<\\=";
      g[41] = "Q-\u0016\u000fFvU%\u0014\u000f|XvO,!|g\tk\nW\rc\u0001i\n";
      g[42] = "\u0019\u001e>[c\u001c\u0004\u0016lEZ\u0014\u0012\u00121V3\u0018+\u001c1F7~IE6D:\u001a\u0005\u001e(WZ";
      g[43] = "\u000b\u001f\tm$>P\u0011\u0002a@Ҟ2H\u0007n#:R\u0013\te/";
      g[44] = "\u001e/[?D=E.K.9&$t\u0018!\\1Bp[2\u0005O\u001fwA%G)\u001b4R|9";
      g[45] = "}wP~ozxpBoT{p`[}(lgTWz(`{`A\u00065:mn\u0007}>{fc:k1=rtWih>,\u000f";
      g[46] = ")u;u^?\u007f/,r= n\u0011&yR%x!A*\r\"j-%fV<yM";
      g[47] = "\u0016P\u001a^\u001czHI\nK\"$GS\u0016BN\u0016\u0013\u0012J\u001f\"}\u001aL\tEF1AR\u001a%";
      g[48] = "oUT\u0016|bz\u0005QIBco\u0012x\u0018$so\nW\u001c.\u0018>^P\u000e\"|r\u0005N\u001dBugR\\\n/w>Q\u0002q";
      g[49] = "\u000f\u001c{Ra\u0019\u0017\b:W\u000eŀn\nf^wU\u001f\u001cfR5i\u0001\u0005jK2\u0018\u0017\u0005f\t\u000e";
      g[50] = "YyqN\n8\u00008a@s!\fC#\u0001\u001f?Yx}\u0018\u000f*";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     g[var4] = var13;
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
               var12 = D(1192531226232810L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(1192531226232810L, 0L);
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
                     g[var4] = var19;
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
               var23 = D(1192531226232810L, 0L);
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
         if (var8 != 'O' && var8 != 186 && var8 != 237 && var8 != 'g') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'D') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 201) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'O') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 186) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 237) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_7B8EFD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
