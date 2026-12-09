package org.rusherhack.client.impl;

import java.io.IOException;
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
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_11910;
import net.minecraft.class_151;
import net.minecraft.class_332;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_A5A566 extends C_93551E {
   public static IGraphic π;
   public static boolean Ƌ;
   private static final long a = C_D10D50.a(2660353248341708527L, -1257238192596331127L, MethodHandles.lookup().lookupClass()).a(206586234008321L);
   private static final String[] d;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;
   private static final Object[] l = new Object[70];
   private static final String[] m = new String[70];

   @Override
   public void method_25419() {
      long var1 = a ^ 84367129537443L;
      long var10000 = 2303734319695635124L;
      int var8 = C_93551E.ϵ();
      int var10008 = 2 & 5;
      boolean var10010 = true;
      int var10009 = 3 ^ 3;
      boolean var10011 = true;
      class_11909 var10002 = new class_11909(0.0, 0.0, new class_11910(var10008, var10009));
      long var10003 = 2305636540237518789L;
      this.method_25406(var10002);
      long var11 = 2298972400085658051L;
      var10003 = 2305819661007372749L;
      C_B4FC8B var12 = C_D4316F.π.Է();
      var10003 = 2303965549025626461L;
      ITheme var6 = var12.getClickGuiTheme();
      long var13 = 2298972400085658051L;
      var10003 = 2305519321263923988L;
      C_75C6FC var14 = C_D4316F.π.ʬ();
      var10003 = 2298972400085658051L;
      long var10004 = 2305819661007372749L;
      C_B4FC8B var19 = C_D4316F.π.Է();
      long var10005 = 2303816660730623923L;
      Configuration var20 = var19.ը(var6);
      var10004 = 2304368282441595059L;
      var14.saveConfig(var20);
      super.method_25419();
      int var3 = var8;

      try {
         var10000 = 2304508981633615325L;
         if (Setting.ԉ()) {
            var3++;
            long var10 = 2304985599593050014L;
            C_93551E.Ψ(var3);
         }
      } catch (class_151 var5) {
         long var10001 = 2303898721283466721L;
         throw a(var5);
      }
   }

   static {
      long var20 = a ^ 98610206991783L;
      c();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[3];
      int var16 = 0;
      String var15 = "8\u0006\u0003÷\u001f\u0092@?H¥Ç\u0093-µüµø¸Å\u0014\u007f£iq¬ÓÓsÆ%9knæ\u00adÿÁ\u009dMoë\u001c[}\nT=\u008c\u0087Ö\"¾ÕÇK'PÉ\u0090\u007f¦aîw¦È\rçAì9\u0017e\u0082òï£#\u0005\u009d±}`#¡m\u0007¿¶¥éMiR¸\u008c{XÅp\u009e~è_Pu±Mpù+§\u001fæK\u0081Oß¦®ø\u0001å\u0001\u008bÛ\u00048\u0094æ\u0091\tÌMìÆÆ ek£êû\u0087\u001dÂ«\u0012d`Ø\u0004IÃñ^-î\u0091²¢b\u0091Þ\u0080âÙ´t\u0010";
      int var17 = "8\u0006\u0003÷\u001f\u0092@?H¥Ç\u0093-µüµø¸Å\u0014\u007f£iq¬ÓÓsÆ%9knæ\u00adÿÁ\u009dMoë\u001c[}\nT=\u008c\u0087Ö\"¾ÕÇK'PÉ\u0090\u007f¦aîw¦È\rçAì9\u0017e\u0082òï£#\u0005\u009d±}`#¡m\u0007¿¶¥éMiR¸\u008c{XÅp\u009e~è_Pu±Mpù+§\u001fæK\u0081Oß¦®ø\u0001å\u0001\u008bÛ\u00048\u0094æ\u0091\tÌMìÆÆ ek£êû\u0087\u001dÂ«\u0012d`Ø\u0004IÃñ^-î\u0091²¢b\u0091Þ\u0080âÙ´t\u0010"
         .length();
      char var14 = '8';
      int var13 = -1;

      while (true) {
         byte[] var19 = var11.doFinal(var15.substring(++var13, var13 + var14).getBytes("ISO-8859-1"));
         String var29 = b(var19).intern();
         int var10001 = -1;
         var18[var16++] = var29;
         if ((var13 += var14) >= var17) {
            d = var18;
            e = new String[3];
            i = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[2];
            int var3 = 0;
            String var4 = "´}\u0017\u0006ûøßhAFÀ/ÕÇ\u008b|";
            int var5 = "´}\u0017\u0006ûøßhAFÀ/ÕÇ\u008b|".length();
            byte var2 = 0;

            do {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               var10001 = var3++;
               long var8 = ((long)var7[0] & 255L) << 56
                  | ((long)var7[1] & 255L) << 48
                  | ((long)var7[2] & 255L) << 40
                  | ((long)var7[3] & 255L) << 32
                  | ((long)var7[4] & 255L) << 24
                  | ((long)var7[5] & 255L) << 16
                  | ((long)var7[6] & 255L) << 8
                  | (long)var7[7] & 255L;
               byte[] var10 = var0.doFinal(
                  new byte[]{
                     (byte)((int)(var8 >>> 56)),
                     (byte)((int)(var8 >>> 48)),
                     (byte)((int)(var8 >>> 40)),
                     (byte)((int)(var8 >>> 32)),
                     (byte)((int)(var8 >>> 24)),
                     (byte)((int)(var8 >>> 16)),
                     (byte)((int)(var8 >>> 8)),
                     (byte)((int)var8)
                  }
               );
               long var10004 = ((long)var10[0] & 255L) << 56
                  | ((long)var10[1] & 255L) << 48
                  | ((long)var10[2] & 255L) << 40
                  | ((long)var10[3] & 255L) << 32
                  | ((long)var10[4] & 255L) << 24
                  | ((long)var10[5] & 255L) << 16
                  | ((long)var10[6] & 255L) << 8
                  | (long)var10[7] & 255L;
               byte var34 = -1;
               var6[var10001] = var10004;
            } while (var2 < var5);

            g = var6;
            h = new Integer[2];
            int var24 = 5 >> 3;
            boolean var32 = true;
            long var28 = -7928407072734892418L;
            Ƌ = (boolean)var24;
            return;
         }

         var14 = var15.charAt(var13);
      }
   }

   public boolean method_25404(class_11908 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_A5A566.a J
      // 03: ldc2_w 47447908976824
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: astore 7
      // 0b: ldc2_w -224082993480842833
      // 0e: lload 2
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/impl/C_93551E.ϵ ()I
      // 14: aload 1
      // 15: dup
      // 16: dup_x1
      // 17: ldc2_w -225093642013146773
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: invokevirtual net/minecraft/class_11908.comp_4795 ()I
      // 20: istore 5
      // 22: ldc2_w -217177263880334672
      // 25: lload 2
      // 26: pop2
      // 27: pop2
      // 28: invokevirtual net/minecraft/class_11908.comp_4796 ()I
      // 2b: istore 6
      // 2d: ldc2_w -221903426196903074
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: invokevirtual net/minecraft/class_11908.comp_4797 ()I
      // 36: istore 0
      // 37: istore 4
      // 39: ldc2_w -217034061762032936
      // 3c: lload 2
      // 3d: pop2
      // 3e: pop2
      // 3f: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 42: ldc2_w -223898639053937962
      // 45: lload 2
      // 46: pop2
      // 47: pop2
      // 48: invokevirtual org/rusherhack/client/C_D4316F.Է ()Lorg/rusherhack/client/impl/C_B4FC8B;
      // 4b: ldc2_w -217242422240722442
      // 4e: lload 2
      // 4f: pop2
      // 50: pop2
      // 51: invokevirtual org/rusherhack/client/impl/C_B4FC8B.getClickGuiHandler ()Lorg/rusherhack/client/api/ui/panel/PanelHandlerBase;
      // 54: iload 5
      // 56: iload 6
      // 58: iload 0
      // 59: ldc2_w -223469464003423361
      // 5c: lload 2
      // 5d: pop2
      // 5e: pop2
      // 5f: invokevirtual org/rusherhack/client/api/ui/ElementHandlerBase.keyTyped (III)Z
      // 62: iload 4
      // 64: ifeq b0
      // 67: ifeq 9d
      // 6a: goto 7a
      // 6d: ldc2_w -224493670767261958
      // 70: lload 2
      // 71: pop2
      // 72: pop2
      // 73: checkcast net/minecraft/class_151
      // 76: invokestatic org/rusherhack/client/impl/C_A5A566.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 79: athrow
      // 7a: bipush 3
      // 7b: bipush 1
      // 7c: ishr
      // 7d: dup
      // 7e: dup
      // 7f: pop2
      // 80: ldc2_w -222979522731424927
      // 83: lload 2
      // 84: pop2
      // 85: pop2
      // 86: putstatic org/rusherhack/client/impl/C_A5A566.Ƌ Z
      // 89: bipush 3
      // 8a: bipush 1
      // 8b: ishr
      // 8c: dup
      // 8d: dup
      // 8e: pop2
      // 8f: ireturn
      // 90: ldc2_w -224493670767261958
      // 93: lload 2
      // 94: pop2
      // 95: pop2
      // 96: checkcast net/minecraft/class_151
      // 99: invokestatic org/rusherhack/client/impl/C_A5A566.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9c: athrow
      // 9d: bipush 0
      // 9e: bipush 1
      // 9f: dup
      // a0: pop2
      // a1: ldc2_w -222979522731424927
      // a4: lload 2
      // a5: pop2
      // a6: pop2
      // a7: putstatic org/rusherhack/client/impl/C_A5A566.Ƌ Z
      // aa: aload 7
      // ac: aload 1
      // ad: invokespecial org/rusherhack/client/impl/C_93551E.method_25404 (Lnet/minecraft/class_11908;)Z
      // b0: ireturn
   }

   @Override
   public boolean method_25403(class_11909 var1, double var2, double var4) {
      return super.method_25403(var1, var2, var4);
   }

   public C_A5A566() {
      long var1 = a ^ 29908230008892L;
      C_A5A566 var3 = this;
      short var10001 = 11265;
      long var10002 = 860249880214346725L ^ var1;
      super("ClickGui");

      try {
         short var10003 = 20785;
         long var17 = 6835148017706559190L ^ var1;
         var17 = -8900952778558730788L;
         String var13 = "rusherhack/graphics/screens/clickgui.svg";
         int var19 = b<"v">(16208, 5086642892788779346L ^ var1);
         boolean var20 = true;
         int var10005 = b<"v">(18109, 6969783217988939966L ^ var1);
         boolean var10007 = true;
         VectorGraphic var8 = new VectorGraphic(var13, var19, var10005);
         long var14 = -8908041951723799002L;
         π = var8;
         var10002 = -8907752331039302435L;
         var3.R(var8);
      } catch (IOException var4) {
         long var10000 = -8907580295626649437L;
         Logger var5 = C_D4316F.Ԥ;
         var10001 = 2317;
         var10002 = 4436156998512328427L ^ var1;
         var10002 = -8906095898738016542L;
         String var7 = "Failed to load ClickGUI icon";
         int var10004 = 3 & 5;
         Object[] var11 = new Object[3 & 5];
         int var15 = 1;
         var15 = 3 ^ 3;
         boolean var10006 = true;
         var11[var15] = var4;
         d<"á">(var5, var7, var11, -8906798247932349272L, var1);
      }
   }

   @Override
   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      long var5 = a ^ 135057996218203L;
      PanelHandlerBase var8 = d<"á">(d<"á">(d<"$">(801536663470898491L, var5), 794846495669933365L, var5), 801467946870486549L, var5);
      super.method_25394(var1, var2, var3, var4);
      d<"á">(var8, new RenderContext(var1, var4), (double)var2, (double)var3, 793840736878774009L, var5);
   }

   @Override
   public boolean method_25402(class_11909 param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_A5A566.a J
      // 03: ldc2_w 76306898191903
      // 06: lxor
      // 07: lstore 3
      // 08: aload 0
      // 09: astore 10
      // 0b: ldc2_w -989228605345579053
      // 0e: lload 3
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/impl/C_93551E.Ғ ()I
      // 14: aload 1
      // 15: dup
      // 16: dup_x1
      // 17: ldc2_w -990459093663046542
      // 1a: lload 3
      // 1b: pop2
      // 1c: pop2
      // 1d: invokevirtual net/minecraft/class_11909.comp_4798 ()D
      // 20: dstore 6
      // 22: ldc2_w -989014496828129315
      // 25: lload 3
      // 26: pop2
      // 27: pop2
      // 28: invokevirtual net/minecraft/class_11909.comp_4799 ()D
      // 2b: dstore 8
      // 2d: ldc2_w -983343648648526059
      // 30: lload 3
      // 31: pop2
      // 32: pop2
      // 33: invokevirtual net/minecraft/class_11909.method_74245 ()I
      // 36: istore 0
      // 37: istore 5
      // 39: ldc2_w -983017363864648577
      // 3c: lload 3
      // 3d: pop2
      // 3e: pop2
      // 3f: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 42: ldc2_w -989697774982124431
      // 45: lload 3
      // 46: pop2
      // 47: pop2
      // 48: invokevirtual org/rusherhack/client/C_D4316F.Է ()Lorg/rusherhack/client/impl/C_B4FC8B;
      // 4b: ldc2_w -983089380472172719
      // 4e: lload 3
      // 4f: pop2
      // 50: pop2
      // 51: invokevirtual org/rusherhack/client/impl/C_B4FC8B.getClickGuiHandler ()Lorg/rusherhack/client/api/ui/panel/PanelHandlerBase;
      // 54: dload 6
      // 56: dload 8
      // 58: iload 0
      // 59: ldc2_w -989044722646473092
      // 5c: lload 3
      // 5d: pop2
      // 5e: pop2
      // 5f: invokevirtual org/rusherhack/client/api/ui/ElementHandlerBase.mouseClicked (DDI)Z
      // 62: iload 5
      // 64: ifne 95
      // 67: ifeq 8e
      // 6a: goto 7a
      // 6d: ldc2_w -989351060011939747
      // 70: lload 3
      // 71: pop2
      // 72: pop2
      // 73: checkcast net/minecraft/class_151
      // 76: invokestatic org/rusherhack/client/impl/C_A5A566.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 79: athrow
      // 7a: bipush 3
      // 7b: bipush 1
      // 7c: ishr
      // 7d: dup
      // 7e: dup
      // 7f: pop2
      // 80: ireturn
      // 81: ldc2_w -989351060011939747
      // 84: lload 3
      // 85: pop2
      // 86: pop2
      // 87: checkcast net/minecraft/class_151
      // 8a: invokestatic org/rusherhack/client/impl/C_A5A566.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8d: athrow
      // 8e: aload 10
      // 90: aload 1
      // 91: iload 2
      // 92: invokespecial org/rusherhack/client/impl/C_93551E.method_25402 (Lnet/minecraft/class_11909;Z)Z
      // 95: iload 5
      // 97: ifne c5
      // 9a: ifeq c1
      // 9d: goto ad
      // a0: ldc2_w -989351060011939747
      // a3: lload 3
      // a4: pop2
      // a5: pop2
      // a6: checkcast net/minecraft/class_151
      // a9: invokestatic org/rusherhack/client/impl/C_A5A566.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ac: athrow
      // ad: bipush 3
      // ae: bipush 5
      // af: iand
      // b0: dup
      // b1: dup
      // b2: pop2
      // b3: ireturn
      // b4: ldc2_w -989351060011939747
      // b7: lload 3
      // b8: pop2
      // b9: pop2
      // ba: checkcast net/minecraft/class_151
      // bd: invokestatic org/rusherhack/client/impl/C_A5A566.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c0: athrow
      // c1: bipush 0
      // c2: bipush 1
      // c3: dup
      // c4: pop2
      // c5: ireturn
   }

   @Override
   public boolean method_25406(class_11909 var1) {
      long var2 = a ^ 20857555786949L;
      long var10004 = 7537751637244460712L;
      double var4 = var1.comp_4798();
      long var10003 = 7537907645041304839L;
      double var6 = var1.comp_4799();
      long var10002 = 7530055649117380047L;
      int var9 = var1.method_74245();
      long var10001 = 7530521554685599397L;
      var10002 = 7537253916812621483L;
      C_B4FC8B var10 = C_D4316F.π.Է();
      var10002 = 7530312095376921995L;
      PanelHandlerBase var11 = var10.getClickGuiHandler();
      long var10005 = 7530443960859613041L;
      var11.mouseReleased(var4, var6, var9);
      super.method_25406(var1);
      int var14 = 2 ^ 3;
      return (boolean)(2 ^ 3);
   }

   public boolean method_25400(class_11905 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_A5A566.a J
      // 03: ldc2_w 47640950056949
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: astore 5
      // 0b: ldc2_w -3193362440960381214
      // 0e: lload 2
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/impl/C_93551E.ϵ ()I
      // 14: aload 1
      // 15: dup
      // 16: ldc2_w -3193497584932418638
      // 19: lload 2
      // 1a: pop2
      // 1b: pop2
      // 1c: invokevirtual net/minecraft/class_11905.comp_4793 ()I
      // 1f: istore 0
      // 20: ldc2_w -3193925405980608053
      // 23: lload 2
      // 24: pop2
      // 25: pop2
      // 26: invokevirtual net/minecraft/class_11905.comp_4794 ()I
      // 29: pop
      // 2a: istore 4
      // 2c: ldc2_w -3192505847596538475
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 35: ldc2_w -3194867236911575653
      // 38: lload 2
      // 39: pop2
      // 3a: pop2
      // 3b: invokevirtual org/rusherhack/client/C_D4316F.Է ()Lorg/rusherhack/client/impl/C_B4FC8B;
      // 3e: ldc2_w -3192714207408197957
      // 41: lload 2
      // 42: pop2
      // 43: pop2
      // 44: invokevirtual org/rusherhack/client/impl/C_B4FC8B.getClickGuiHandler ()Lorg/rusherhack/client/api/ui/panel/PanelHandlerBase;
      // 47: iload 0
      // 48: i2c
      // 49: ldc2_w -3194640822764173197
      // 4c: lload 2
      // 4d: pop2
      // 4e: pop2
      // 4f: invokevirtual org/rusherhack/client/api/ui/ElementHandlerBase.charTyped (C)Z
      // 52: iload 4
      // 54: ifeq 84
      // 57: ifeq 7e
      // 5a: goto 6a
      // 5d: ldc2_w -3193210185405617737
      // 60: lload 2
      // 61: pop2
      // 62: pop2
      // 63: checkcast net/minecraft/class_151
      // 66: invokestatic org/rusherhack/client/impl/C_A5A566.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 69: athrow
      // 6a: bipush 2
      // 6b: bipush 3
      // 6c: ixor
      // 6d: dup
      // 6e: dup
      // 6f: pop2
      // 70: ireturn
      // 71: ldc2_w -3193210185405617737
      // 74: lload 2
      // 75: pop2
      // 76: pop2
      // 77: checkcast net/minecraft/class_151
      // 7a: invokestatic org/rusherhack/client/impl/C_A5A566.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7d: athrow
      // 7e: aload 5
      // 80: aload 1
      // 81: invokespecial org/rusherhack/client/impl/C_93551E.method_25400 (Lnet/minecraft/class_11905;)Z
      // 84: ireturn
   }

   @Override
   public void method_25426() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_A5A566.a J
      // 03: ldc2_w 11008142514181
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 4
      // 0b: ldc2_w -1414197668793835063
      // 0e: lload 1
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/impl/C_93551E.Ғ ()I
      // 14: ldc2_w -1422625591149094299
      // 17: lload 1
      // 18: pop2
      // 19: pop2
      // 1a: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 1d: ldc2_w -1415910960952954261
      // 20: lload 1
      // 21: pop2
      // 22: pop2
      // 23: invokevirtual org/rusherhack/client/C_D4316F.Է ()Lorg/rusherhack/client/impl/C_B4FC8B;
      // 26: ldc2_w -1422836150101585589
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: invokevirtual org/rusherhack/client/impl/C_B4FC8B.getClickGuiHandler ()Lorg/rusherhack/client/api/ui/panel/PanelHandlerBase;
      // 2f: astore 0
      // 30: istore 3
      // 31: aload 4
      // 33: iload 3
      // 34: ifne a5
      // 37: checkcast org/rusherhack/client/api/accessors/gui/IMixinScreen
      // 3a: ldc2_w -1415846257083046304
      // 3d: lload 1
      // 3e: pop2
      // 3f: pop2
      // 40: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinScreen.isInitialized ()Z 1
      // 45: ifne a3
      // 48: goto 58
      // 4b: ldc2_w -1414322601023105465
      // 4e: lload 1
      // 4f: pop2
      // 50: pop2
      // 51: checkcast net/minecraft/class_151
      // 54: invokestatic org/rusherhack/client/impl/C_A5A566.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 57: athrow
      // 58: aload 0
      // 59: iload 3
      // 5a: ifne 9a
      // 5d: goto 6d
      // 60: ldc2_w -1414322601023105465
      // 63: lload 1
      // 64: pop2
      // 65: pop2
      // 66: checkcast net/minecraft/class_151
      // 69: invokestatic org/rusherhack/client/impl/C_A5A566.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6c: athrow
      // 6d: ldc2_w -1415274169195793104
      // 70: lload 1
      // 71: pop2
      // 72: pop2
      // 73: getfield org/rusherhack/client/api/ui/ElementHandlerBase.positionsInitialized Z
      // 76: ifne a3
      // 79: goto 89
      // 7c: ldc2_w -1414322601023105465
      // 7f: lload 1
      // 80: pop2
      // 81: pop2
      // 82: checkcast net/minecraft/class_151
      // 85: invokestatic org/rusherhack/client/impl/C_A5A566.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 88: athrow
      // 89: aload 0
      // 8a: goto 9a
      // 8d: ldc2_w -1414322601023105465
      // 90: lload 1
      // 91: pop2
      // 92: pop2
      // 93: checkcast net/minecraft/class_151
      // 96: invokestatic org/rusherhack/client/impl/C_A5A566.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 99: athrow
      // 9a: ldc2_w -1416686994929283394
      // 9d: lload 1
      // 9e: pop2
      // 9f: pop2
      // a0: invokevirtual org/rusherhack/client/api/ui/ElementHandlerBase.setDefaultPositions ()V
      // a3: aload 4
      // a5: invokespecial org/rusherhack/client/impl/C_93551E.method_25426 ()V
      // a8: return
   }

   public void method_16014(double var1, double var3) {
      long var5 = a ^ 45553175741501L;
      long var10000 = -5730281994959796643L;
      long var10001 = -5737147122446864813L;
      C_B4FC8B var7 = C_D4316F.π.Է();
      var10001 = -5730494751742161549L;
      PanelHandlerBase var8 = var7.getClickGuiHandler();
      long var10003 = -5736580251987540878L;
      var8.mouseMoved(var1, var3);
      super.method_16014(var1, var3);
   }

   @Override
   public float Ǩ() {
      long var1 = a ^ 124481891225469L;
      long var10000 = 4267629845630504221L;
      long var10001 = 4260923459461571859L;
      C_B4FC8B var3 = C_D4316F.π.Է();
      var10001 = 4267557825663239731L;
      PanelHandlerBase var4 = var3.getClickGuiHandler();
      var10001 = 4261995133179532437L;
      return var4.getScale();
   }

   public boolean method_25401(double param1, double param3, double param5, double param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_A5A566.a J
      // 03: ldc2_w 116214873356091
      // 06: lxor
      // 07: lstore 9
      // 09: ldc2_w 243378141473717804
      // 0c: lload 9
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/C_93551E.ϵ ()I
      // 13: istore 11
      // 15: ldc2_w 252116085753476443
      // 18: lload 9
      // 1a: pop2
      // 1b: pop2
      // 1c: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 1f: ldc2_w 245393175240498517
      // 22: lload 9
      // 24: pop2
      // 25: pop2
      // 26: invokevirtual org/rusherhack/client/C_D4316F.Է ()Lorg/rusherhack/client/impl/C_B4FC8B;
      // 29: ldc2_w 252045165849394805
      // 2c: lload 9
      // 2e: pop2
      // 2f: pop2
      // 30: invokevirtual org/rusherhack/client/impl/C_B4FC8B.getClickGuiHandler ()Lorg/rusherhack/client/api/ui/panel/PanelHandlerBase;
      // 33: dload 1
      // 34: dload 3
      // 35: dload 7
      // 37: ldc2_w 243689726832855826
      // 3a: lload 9
      // 3c: pop2
      // 3d: pop2
      // 3e: invokevirtual org/rusherhack/client/api/ui/ElementHandlerBase.mouseScrolled (DDD)Z
      // 41: iload 11
      // 43: ifeq 79
      // 46: ifeq 6f
      // 49: goto 5a
      // 4c: ldc2_w 243531548004252025
      // 4f: lload 9
      // 51: pop2
      // 52: pop2
      // 53: checkcast net/minecraft/class_151
      // 56: invokestatic org/rusherhack/client/impl/C_A5A566.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 59: athrow
      // 5a: bipush 4
      // 5b: bipush 5
      // 5c: ixor
      // 5d: dup
      // 5e: dup
      // 5f: pop2
      // 60: ireturn
      // 61: ldc2_w 243531548004252025
      // 64: lload 9
      // 66: pop2
      // 67: pop2
      // 68: checkcast net/minecraft/class_151
      // 6b: invokestatic org/rusherhack/client/impl/C_A5A566.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6e: athrow
      // 6f: aload 0
      // 70: dload 1
      // 71: dload 3
      // 72: dload 5
      // 74: dload 7
      // 76: invokespecial org/rusherhack/client/impl/C_93551E.method_25401 (DDDD)Z
      // 79: ireturn
   }

   @Override
   public void method_25393() {
      long var1 = a ^ 61109227759840L;
      super.method_25393();
      long var10000 = 6675720139764214400L;
      long var10001 = 6682376392248492686L;
      C_B4FC8B var3 = C_D4316F.π.Է();
      var10001 = 6675512878795121070L;
      PanelHandlerBase var4 = var3.getClickGuiHandler();
      var10001 = 6682544963528259176L;
      var4.tick();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 13198;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_A5A566", var10);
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
         e[var5] = b(((Cipher)var4[0]).doFinal(var9));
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
         throw new RuntimeException("org/rusherhack/client/impl/C_A5A566" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29291;
      if (h[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)((int)(var1 >>> 56)),
            (byte)((int)(var1 >>> 48)),
            (byte)((int)(var1 >>> 40)),
            (byte)((int)(var1 >>> 32)),
            (byte)((int)(var1 >>> 24)),
            (byte)((int)(var1 >>> 16)),
            (byte)((int)(var1 >>> 8)),
            (byte)((int)var1)
         };
         long var5 = g[var3];
         byte[] var7 = new byte[]{
            (byte)((int)(var5 >>> 56)),
            (byte)((int)(var5 >>> 48)),
            (byte)((int)(var5 >>> 40)),
            (byte)((int)(var5 >>> 32)),
            (byte)((int)(var5 >>> 24)),
            (byte)((int)(var5 >>> 16)),
            (byte)((int)(var5 >>> 8)),
            (byte)((int)var5)
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])i.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_A5A566", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         h[var3] = var15;
      }

      return h[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_A5A566" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      } else {
         Object var5 = l[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 54;
               case 1 -> 30;
               case 2 -> 46;
               case 3 -> 25;
               case 4 -> 2;
               case 5 -> 56;
               case 6 -> 1;
               case 7 -> 57;
               case 8 -> 52;
               case 9 -> 39;
               case 10 -> 45;
               case 11 -> 13;
               case 12 -> 63;
               case 13 -> 4;
               case 14 -> 14;
               case 15 -> 33;
               case 16 -> 22;
               case 17 -> 9;
               case 18 -> 0;
               case 19 -> 21;
               case 20 -> 35;
               case 21 -> 12;
               case 22 -> 8;
               case 23 -> 37;
               case 24 -> 49;
               case 25 -> 34;
               case 26 -> 28;
               case 27 -> 61;
               case 28 -> 26;
               case 29 -> 6;
               case 30 -> 15;
               case 31 -> 43;
               case 32 -> 23;
               case 33 -> 7;
               case 34 -> 59;
               case 35 -> 29;
               case 36 -> 27;
               case 37 -> 24;
               case 38 -> 40;
               case 39 -> 55;
               case 40 -> 10;
               case 41 -> 20;
               case 42 -> 17;
               case 43 -> 47;
               case 44 -> 11;
               case 45 -> 38;
               case 46 -> 44;
               case 47 -> 58;
               case 48 -> 42;
               case 49 -> 53;
               case 50 -> 60;
               case 51 -> 62;
               case 52 -> 41;
               case 53 -> 31;
               case 54 -> 36;
               case 55 -> 32;
               case 56 -> 16;
               case 57 -> 5;
               case 58 -> 48;
               case 59 -> 3;
               case 60 -> 50;
               case 61 -> 18;
               case 62 -> 19;
               default -> 51;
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

            m[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      l[0] = "A\b\u0017i=I]\u0012\u00155']M\u0011^$#UK\u0014\u0004iА";
      l[1] = "*\u0011QNW/6\u000bS\u0012M;&\b\u0018\u0003I3 \rBNL75\u000f\u0018Ӏ";
      l[2] = "\b#v;X\u0006\u00149tgB\u0012\u0004:?vF\u001a\u0002?e;C\u001e\u0017=?ȫ";
      l[3] = "hy)7\u0002Dhy>k\u000eKr2>u\u000e^uCl,^";
      l[4] = "!qS(F}=kQt\\i-h\u001aeXa+m@(Ux'-Ao\u001aM\"fYcZ|\u0006bZbXm<AUuQ";
      l[5] = double.class;
      m[5] = "java/lang/Double";
      l[6] = boolean.class;
      m[6] = "java/lang/Boolean";
      l[7] = ">A\u0002Rmh\"[\u0000\u000ew|2XK\u001fst4]\u0011Rvp!_Ků";
      l[8] = int.class;
      m[8] = "java/lang/Integer";
      l[9] = "Z\t>czaF\u0013<?`uV\u0010w.d}P\u0015-cid\\U,$&dT\u0015<!&DT\u0015<!@u[\u001f5(zVT\b<";
      l[10] = "\u00011\u0019o\u0001\u0011\u00011\u000e3\r\u001e\u001bz\u000e-\r\u000b\u001c\u000b\\pUHW";
      l[11] = void.class;
      m[11] = "java/lang/Void";
      l[12] = float.class;
      m[12] = "java/lang/Float";
      l[13] = "\u001d!\t\u0005\u0003L\u0001;\u000bY\u0019X\u00118@H\u001eK\u0017}\u0002D\u0016^\u001b=\t\u00058u\u001d4";
      l[14] = "\u000b)z,\u0004W\u0000&kcyO\u0013!b*";
      l[15] = "G\u0000:S>t2 1\\/;S.:W+a'";
      l[16] = "\u0004]%Qs/\u0018G'\ri;\bDl\u001cm3\u000eA6Q`*\u0002\u00010\u001ao>\u000e]l\u0018s;\u001bG+\u001c/\u0013,]#\u000fi3\b";
      l[17] = "lsqbaIpis>{]`j8/|Nf/z#t[joqb_Sdfs>";
      l[18] = "B8\"\u000bzP^\" W`DN!kFgWHd0QaI^d\u0016QzLC-\u0010QaI^";
      l[19] = "4s'\u007fB\u0004(i%#X\u00108jn2_\u0003>/5%Y\u001d(/\u00148]\u0014)";
      l[20] = "\u0010\u0019Etg\u001a\u0010\u0019R(k\u0015\nRR6k\u0000\r#\u0000k3CG";
      l[21] = "CFa2dA_\\cn~UO_(\u007fz]IZr2wDE\u001ag\u007fuQ_Gine\u001aKAo2_yELorEW^Qcr";
      l[22] = " 3\u001a\u0019\ba<)\u0018E\u0012u,*ST\u0015f*o\u000eR\u000e`&/\u001a\u0019)q;5\u0014Y\u001d";
      l[23] = "\u000e`e~o\r\u0012zg\"u\u0019\u0002y,3q\u0011\u0004|v~t\u0015\u0011~,«";
      l[24] = "\u0010wy\u007fE9\fm{#_-\u001cn02[%\u001akj\u007fV<\u0016+}>Y*\u0016b0\u0012X\"\u0019ly$E-\u000blq?";
      l[25] = "$R^xc\u000b8H\\$y\u001f(K\u00175}\u0017.NMxp\u000e\"\u000eL??\n#ET3?7\u001fH\\;t";
      l[26] = "(\nF~Mu(\nQ\"Az2AQ<Ao50\u0003a\u0019,s";
      l[27] = char.class;
      m[27] = "java/lang/Character";
      l[28] = "ijj\u0013?.uphO%:es#^!2cvy\u0013,+o6\u007fX#?cj#o(5b}\u007f~\"5r}uI";
      l[29] = "i%9n\rvb*(!lxi!,{";
      l[30] = "ztfN\u0001\u0013$zs\u0014|\u0014\"sz(@@t)\u0002AAE u\u007f\u0019\u001d\u001c&\u0016";
      l[31] = "F<\u001fq:\u0012\u0004/\u0007sH\u0019\u00111!s&\u000b\u0001)\u0011F/\u0019\u001d1\fy.\u0019|}\u0004%(\u001cG-\u0015!*b";
      l[32] = "U^E\r\u001d,\fFWR\u007ft\u0001_TV\u0013FV\u001e\b\tA\u0011\u0001JFW\u0015l\fS\u000e\u0001\u007f-\u000eE\u000b\u0000\u0013w\u000eYM1";
      l[33] = "Rd0\u001c\u0006s\u000b|\"CdΆks8E\u0014pZ ,F\u001a";
      l[34] = "zN{?G\u0006-\u0000$\u0001ԅ8j\u000f81\u0006BrN~\u0001";
      l[35] = "s*\u0012\u0012\u001eotwNOlhe\b\u0011\u0010\u0010hw-\u0016\u0003\u0001e\u001eu\u0015\u0017S8r/\u0015\u000b\u0015\t";
      l[36] = "Jc-h.#\bp5j\\/\u0011y<\u0007l:Kr!<<+Op_";
      l[37] = "\u0014]\u0011}<hQ\bJ;\u0006@)\u0006\u000fdv$\u0018U\u001bgx\u001a\u0019\u0005Max!I\u0014Ic\u0006";
      l[38] = "NZb +~\u0019\u0014=\u001e˲@J^'}7#\u0018\\=\u007fV";
      l[39] = "&2z\u0000b\u000fq|%>Գ1&2$O}Vp39G";
      l[40] = "ok\u001bPD\n-x\u0003R6\u00198k5NN\u00179\u001aW\u0002\f\u001f6g\u000f^U\u0019U$T\u0005S\u0019(|\b\\Uzk'SZU\u00073{\n\\6F7|V\u000eZ\u001c7`\u0010?";
      l[41] = "<}\u007fR\r\t1d7\u0004g\u001f6quc[K`$\r\u000f\u001aD5zu]\u001bJ;\u0014";
      l[42] = "i.c+T\u0019+={)&\f4\"j)c\u000e-2}D\u001d\u0014c;\u007f<O\u0015m5\u0011\u007f[Y71i-ZW9_!-\u001d\t-dq<\u0019\u000bS";
      l[43] = "z\u0011 1X)8\u000283*!'\u001b3\"K>&\u001b\u00138K%!\t6?X4,`n<Lfq\f4<P ";
      l[44] = "6?u\u0010m\nt,m\u0012\u001f\u0000a(k\u0012ezn0{G'\u00154/hO\u001fAq~c\u0011g\u0013ppm\u007f$\u0007<*i\u0007v\u00062$\u0007OvAl0<\u001fgEnN";
      l[45] = "mCmZK4/PuX9/7[eiH<:^\u001fW\u0003?/^y[T\u007f-2#W_{f^yWC=W";
      l[46] = "v@E{\u0014U3\u0015\u001e=.·KO\u001f=KD6\u0017CdM'{\u0018\u0019gP\u001c+\t\u001de.";
      l[47] = "_\u001fj/&o\u0006\u0007xpDǑf^yu{c\n\u0004yi=";
      l[48] = "\u0019Rx\u0014|\u000e\u0013Yj\u0015\u000eյw\u000ef\u001c1E\u001bTf\u0000wt";
      l[49] = "\u0010\u0002ti?2N\fa3B5H\u0005h\u000f~a\u001e]\u0010f\u007fdJ\u0003m>#=L`";
      l[50] = "\u0019qR>U|\u0013s\b;:tRfW;:(Y{V>VeX$RAS}\u0018dI?_d\u0012y0qS\"Hb\u000b!B&J\u001c";
      l[51] = "~\t%lLk<\u001a=n>t)\u0004\fhW\u007f)xgrEf%\u001712\u0004cD";
      l[52] = "*`mX{a'y%\u000e\u0011w lgi-#v8\u001f\u0005l,#ggWm\"-\t";
      l[53] = "n\u001cv<XI,\u000fn>*\\3\u0010\u007f>a]5\u0006g>F9o\u001047DA=\u0011:9*\u0002)]`=RP(SnS\u0014\u0004n\bg.LX7\u000e\u0004oH_k\\h5HC-m";
      l[54] = "\u0016,$\u0018zbD.>\u001a\u001bz\u0010h30|g\u0017w1{tx\u0013y1\u0014&n\u001b{^GygF'2\u001dy{\u0000\u0016";
      l[55] = "k^\u001f7/Lz\u0004B4\u0010MmY[X,\u0019;\u0000#1-\u001co_^iqEi<";
      l[56] = "O\\\u0019\u0013@\u0003W\u001d_#\u0013\u0014Hh\u0001B\u0017\u001a{^\u0004\u007f\u001c\u0014QNeC\u0018\bVG\u0001\u0018G\u0013]#";
      l[57] = "XBe^%D\u0001Zw\u0001G\u0010a\u0005)^y\u001d\u0005SyR6y[\u0002(\\#\u001d\rR$\u0013G";
      l[58] = "i\u001acw\u001b6+\t{ui#4\u0016ju2-)\fu|\u0004*SPl(\r(+\u0002m&\u0003Fh\u0016!|\u0007>:\u0017/ri}.[uv\u0011//U{\u0018U$5T t\u000f$)\u0012\u0011";
      l[59] = "\t,\u0003\u000fo LyXIUӈ4#YI01I{\u0005\u00106R";
      l[60] = "dZ\u0017\u0007\u000b\u0010kO\u0014\f`Y\u000f\u000e\u0005\u0006\u0006\ncC\u0004Y\u0002u>N\u0013\u0007\u001f\u0019sOL\u0003`";
      l[61] = "=`\u001ff\u0010h,:Be/i;g[\t\u0013=m9#`\u001289a^8Na?\u0002";
      l[62] = " \u000e{'}O8O=\u0017ԡ5;\u0015vu%Q`Jm~AZ\"\u001bhx.\b4\u0013j\u0017";
      l[63] = "7ET.\f}r\u0010\u000fh6ϲ\nJ\u000ehSlw\u0012R1U\u000f";
      l[64] = "GbWUu\u0013_#\u0011e&\u0004@VO\u0004\"\ns`J% \u000fPyF\u001fIW_|\u0015\u000f-\u0017^d[e";
      l[65] = "\u0018gsD3\"Fif\u001eN%@`o\"rq\u0016;\u0017KstBfj\u0013/-D\u0005";
      l[66] = "ehXm\u001d0'{@oo%8dQo5-;tCy\u0002,_\"W2\u000b.'pV<\u0005@dd\u001af\u000186e\u0014ho~b#Oa\u0012&>zI\u0002_)dyT9\u000f8`{*";
      l[67] = "\u001e\u0013nw9\"I]1IΌ\u001c\u001e\u0013nw9\"I]1";
      l[68] = "d\u0012@\u001d\u0004/i\u000b\bKn7d\u0007R\u001c\u0002\u00056G\bGSR7F\b\u001e\r/o\u001aQ\u0018n";
      l[69] = "Y\u0006\u000f/Os\u000e\b\u0003*\u007f<5PNq\u0019oY\u001dO.\u001d\u0010\u0004\u0010Xp\u0000|I\u0011\u0007t\u007f";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4]);
            l[var4] = var5;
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               l[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     l[var4] = var13;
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
               var12 = j(2049611172925850L, 0L);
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = m[var4];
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
               l[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(2049611172925850L, 0L);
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
                     l[var4] = var19;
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
               var23 = j(2049611172925850L, 0L);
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
         if (var8 != 194 && var8 != 253 && var8 != '$' && var8 != 'O') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 225) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 223) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 194) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 253) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == '$') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_A5A566" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
