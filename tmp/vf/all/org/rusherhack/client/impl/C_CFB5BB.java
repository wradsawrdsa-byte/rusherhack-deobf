package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.C_50E836;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.IHudElement;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.system.IRusherHackRegistry;
import org.rusherhack.local.LocalAccess;

public final class C_CFB5BB extends C_964CFF {
   private final C_C07718 ȭ;
   private static final long c = C_D10D50.a(6317167304483721668L, 858982954071187868L, MethodHandles.lookup().lookupClass()).a(26718344082589L);
   private static final String e;
   private static final Object[] j = new Object[55];
   private static final String[] k = new String[55];

   @Override
   public void renderElements(RenderContext var1, double var2, double var4) {
      super.renderElements(var1, var2, var4);
   }

   @Override
   public void render(RenderContext param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_CFB5BB.c J
      // 003: ldc2_w 35624521848260
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -6243798397087699363
      // 00c: lload 6
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_964CFF.ж ()I
      // 013: istore 8
      // 015: aload 0
      // 016: astore 10
      // 018: aload 10
      // 01a: ldc2_w -6245296464235106736
      // 01d: lload 6
      // 01f: pop2
      // 020: pop2
      // 021: getfield org/rusherhack/client/impl/C_CFB5BB.ȭ Lorg/rusherhack/client/impl/C_C07718;
      // 024: ldc2_w -6242087768787219148
      // 027: lload 6
      // 029: pop2
      // 02a: pop2
      // 02b: invokevirtual org/rusherhack/client/api/ui/ElementBase.getX ()D
      // 02e: dconst_0
      // 02f: dcmpg
      // 030: iload 8
      // 032: ifne 09f
      // 035: ifge 071
      // 038: goto 049
      // 03b: ldc2_w -6243157583710576645
      // 03e: lload 6
      // 040: pop2
      // 041: pop2
      // 042: checkcast net/minecraft/class_151
      // 045: invokestatic org/rusherhack/client/impl/C_CFB5BB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 048: athrow
      // 049: aload 10
      // 04b: ldc2_w -6245296464235106736
      // 04e: lload 6
      // 050: pop2
      // 051: pop2
      // 052: getfield org/rusherhack/client/impl/C_CFB5BB.ȭ Lorg/rusherhack/client/impl/C_C07718;
      // 055: dconst_0
      // 056: ldc2_w -6243655792474528175
      // 059: lload 6
      // 05b: pop2
      // 05c: pop2
      // 05d: invokevirtual org/rusherhack/client/api/ui/ElementBase.setX (D)V
      // 060: goto 071
      // 063: ldc2_w -6243157583710576645
      // 066: lload 6
      // 068: pop2
      // 069: pop2
      // 06a: checkcast net/minecraft/class_151
      // 06d: invokestatic org/rusherhack/client/impl/C_CFB5BB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 070: athrow
      // 071: aload 10
      // 073: ldc2_w -6245296464235106736
      // 076: lload 6
      // 078: pop2
      // 079: pop2
      // 07a: getfield org/rusherhack/client/impl/C_CFB5BB.ȭ Lorg/rusherhack/client/impl/C_C07718;
      // 07d: iload 8
      // 07f: ifne 0bf
      // 082: ldc2_w -6242207801918589064
      // 085: lload 6
      // 087: pop2
      // 088: pop2
      // 089: invokevirtual org/rusherhack/client/api/ui/ElementBase.getY ()D
      // 08c: dconst_0
      // 08d: dcmpg
      // 08e: goto 09f
      // 091: ldc2_w -6243157583710576645
      // 094: lload 6
      // 096: pop2
      // 097: pop2
      // 098: checkcast net/minecraft/class_151
      // 09b: invokestatic org/rusherhack/client/impl/C_CFB5BB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09e: athrow
      // 09f: ifge 0ca
      // 0a2: aload 10
      // 0a4: ldc2_w -6245296464235106736
      // 0a7: lload 6
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: getfield org/rusherhack/client/impl/C_CFB5BB.ȭ Lorg/rusherhack/client/impl/C_C07718;
      // 0ae: goto 0bf
      // 0b1: ldc2_w -6243157583710576645
      // 0b4: lload 6
      // 0b6: pop2
      // 0b7: pop2
      // 0b8: checkcast net/minecraft/class_151
      // 0bb: invokestatic org/rusherhack/client/impl/C_CFB5BB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0be: athrow
      // 0bf: dconst_0
      // 0c0: ldc2_w -6242190008986922992
      // 0c3: lload 6
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: invokevirtual org/rusherhack/client/api/ui/ElementBase.setY (D)V
      // 0ca: ldc2_w -6242509383244293063
      // 0cd: lload 6
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0d4: ldc2_w -6242044130887823696
      // 0d7: lload 6
      // 0d9: pop2
      // 0da: pop2
      // 0db: invokevirtual net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 0de: astore 9
      // 0e0: aload 10
      // 0e2: dup
      // 0e3: dup_x1
      // 0e4: ldc2_w -6243938969966905072
      // 0e7: lload 6
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: invokevirtual org/rusherhack/client/impl/C_964CFF.getScale ()F
      // 0ee: fstore 0
      // 0ef: ldc2_w -6245296464235106736
      // 0f2: lload 6
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: getfield org/rusherhack/client/impl/C_CFB5BB.ȭ Lorg/rusherhack/client/impl/C_C07718;
      // 0f9: ldc2_w -6243491125434573440
      // 0fc: lload 6
      // 0fe: pop2
      // 0ff: pop2
      // 100: invokevirtual org/rusherhack/client/api/ui/ScaledElementBase.getScaledWidth ()D
      // 103: dstore 11
      // 105: iload 8
      // 107: ifne 182
      // 10a: ldc2_w -6245296464235106736
      // 10d: lload 6
      // 10f: pop2
      // 110: pop2
      // 111: getfield org/rusherhack/client/impl/C_CFB5BB.ȭ Lorg/rusherhack/client/impl/C_C07718;
      // 114: ldc2_w -6242087768787219148
      // 117: lload 6
      // 119: pop2
      // 11a: pop2
      // 11b: invokevirtual org/rusherhack/client/api/ui/ElementBase.getX ()D
      // 11e: fload 0
      // 11f: f2d
      // 120: dmul
      // 121: dload 11
      // 123: dadd
      // 124: aload 9
      // 126: ldc2_w -6245163421478821138
      // 129: lload 6
      // 12b: pop2
      // 12c: pop2
      // 12d: invokevirtual net/minecraft/class_1041.method_4486 ()I
      // 130: i2d
      // 131: dcmpl
      // 132: ifle 180
      // 135: goto 146
      // 138: ldc2_w -6243157583710576645
      // 13b: lload 6
      // 13d: pop2
      // 13e: pop2
      // 13f: checkcast net/minecraft/class_151
      // 142: invokestatic org/rusherhack/client/impl/C_CFB5BB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 145: athrow
      // 146: aload 10
      // 148: ldc2_w -6245296464235106736
      // 14b: lload 6
      // 14d: pop2
      // 14e: pop2
      // 14f: getfield org/rusherhack/client/impl/C_CFB5BB.ȭ Lorg/rusherhack/client/impl/C_C07718;
      // 152: aload 9
      // 154: ldc2_w -6245163421478821138
      // 157: lload 6
      // 159: pop2
      // 15a: pop2
      // 15b: invokevirtual net/minecraft/class_1041.method_4486 ()I
      // 15e: i2d
      // 15f: dload 11
      // 161: dsub
      // 162: fload 0
      // 163: f2d
      // 164: ddiv
      // 165: ldc2_w -6243655792474528175
      // 168: lload 6
      // 16a: pop2
      // 16b: pop2
      // 16c: invokevirtual org/rusherhack/client/api/ui/ElementBase.setX (D)V
      // 16f: goto 180
      // 172: ldc2_w -6243157583710576645
      // 175: lload 6
      // 177: pop2
      // 178: pop2
      // 179: checkcast net/minecraft/class_151
      // 17c: invokestatic org/rusherhack/client/impl/C_CFB5BB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17f: athrow
      // 180: aload 10
      // 182: aload 1
      // 183: dload 2
      // 184: dload 4
      // 186: invokespecial org/rusherhack/client/impl/C_964CFF.render (Lorg/rusherhack/client/api/render/RenderContext;DD)V
      // 189: return
   }

   @Override
   public void initialize() {
      long var1 = c ^ 44672866789746L;
      C_CFB5BB var4 = this;
      long var10000 = -3031033913145535765L;
      int var8 = C_964CFF.ж();
      long var10003 = -3034802506159877402L;
      var10003 = -3031556230180626581L;
      this.addPanel(this.ȭ);
      int var3 = var8;
      var10000 = -3031693659335065922L;
      IRusherHackRegistry var10001 = RusherHackAPI.getRegistry();
      var10003 = -3034802506159877402L;
      var10003 = -3031312762882258643L;
      var10001.register(this.ȭ);
      long var15 = -3034802506159877402L;
      long var16 = -3031090121361001685L;
      List var10 = this.ȭ.getItemList();
      long var17 = -3030982410889338571L;
      var10.clear();
      var10000 = -3033066292933029347L;
      long var18 = -3031953108444564124L;
      C_D0D219 var12 = C_D4316F.π.Ü();
      long var19 = -3034590175961899624L;
      CopyOnWriteArrayList var13 = var12.K();
      long var20 = -3031235280564036563L;
      Iterator var7;
      Iterator var14 = var7 = var13.iterator();

      while (true) {
         long var21 = -3031832690230872624L;
         if (!var14.hasNext()) {
            long var24 = -3034802506159877402L;
            long var25 = -3031462456806089342L;
            var4.ȭ.sort();
            break;
         }

         long var22 = -3031706048197863175L;
         IHudElement var5 = (IHudElement)var7.next();

         try {
            if (var3 != 0) {
               break;
            }

            var14 = var7;
            long var10002 = -3034802506159877402L;
            var10003 = -3031350063196540045L;
            var4.ȭ.addItem(var5);
         } catch (class_151 var6) {
            long var23 = -3031536600316746931L;
            throw a(var6);
         }
      }
   }

   @Override
   public void setDefaultPositions() {
      long var1 = c ^ 44075894030221L;
      long var10002 = 4836082615724966937L;
      long var10003 = 4833237969370811416L;
      this.ȭ.setX(200.0);
      long var10001 = 4836082615724966937L;
      var10002 = 4834122933690333785L;
      this.ȭ.setY(50.0);
   }

   public C_CFB5BB(C_801BC5 var1, C_632E92 var2) {
      long var3 = c ^ 75804961557785L;
      this.Ҁ = var1;
      super(var2);
      long var10006 = -5655527700701758366L;
      this.ȭ = new C_6C92A5(this, this, C_50E836.ˤ(e));
   }

   static {
      f();
      long var0 = c ^ 45877710974058L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("2µ\u001bTJÎÿ\u000eÙÆ¦Ë¨&¬\b".getBytes("ISO-8859-1"));
      String var5 = b(var4).intern();
      byte var10001 = -1;
      e = var5;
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

   private static int u(long var0, long var2) {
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
               case 0 -> 7;
               case 1 -> 18;
               case 2 -> 30;
               case 3 -> 11;
               case 4 -> 44;
               case 5 -> 31;
               case 6 -> 29;
               case 7 -> 38;
               case 8 -> 33;
               case 9 -> 63;
               case 10 -> 2;
               case 11 -> 20;
               case 12 -> 49;
               case 13 -> 0;
               case 14 -> 39;
               case 15 -> 59;
               case 16 -> 55;
               case 17 -> 37;
               case 18 -> 60;
               case 19 -> 12;
               case 20 -> 57;
               case 21 -> 14;
               case 22 -> 9;
               case 23 -> 34;
               case 24 -> 28;
               case 25 -> 61;
               case 26 -> 58;
               case 27 -> 42;
               case 28 -> 26;
               case 29 -> 13;
               case 30 -> 52;
               case 31 -> 1;
               case 32 -> 17;
               case 33 -> 21;
               case 34 -> 27;
               case 35 -> 10;
               case 36 -> 36;
               case 37 -> 43;
               case 38 -> 5;
               case 39 -> 47;
               case 40 -> 16;
               case 41 -> 4;
               case 42 -> 3;
               case 43 -> 46;
               case 44 -> 62;
               case 45 -> 48;
               case 46 -> 19;
               case 47 -> 35;
               case 48 -> 8;
               case 49 -> 23;
               case 50 -> 6;
               case 51 -> 54;
               case 52 -> 15;
               case 53 -> 32;
               case 54 -> 40;
               case 55 -> 24;
               case 56 -> 53;
               case 57 -> 56;
               case 58 -> 50;
               case 59 -> 22;
               case 60 -> 51;
               case 61 -> 45;
               case 62 -> 41;
               default -> 25;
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

   private static void f() {
      j[0] = "3,\u00124u\u000e/6\u0010ho\u001a?5[yk\u001290\u00014n\u0016,2[Ѭ";
      j[1] = "_(\u000b\u007f\u00066C2\t#\u001c\"S1B2\u0018*U4\u0018\u007f\u001d.@6B¡";
      j[2] = "O\u0015>t-\fQ\u001d$;`\u0016K\u0017=gq\u001cK\u0000fVl\t\\;&Bq\u0010Q\u0011\tgq\u0018\\8!fw";
      j[3] = "H\u0006zep\u001eV\u000e`*\u0017\u001fG\u0015mp1\u0019";
      j[4] = "* ?20h6:=n*|&9v\u007f.t <,2+p5>vԻ";
      j[5] = ">acT1g\"{a\b+s2x*\u0019/{4}pT\"b8=w\u00030f4~*3\u0011g\"{a\b\u000bs2xV\u001f${\"gv\u0003";
      j[6] = "\u0018|yYFi\u0004f{\u0005\\}\u0014e0\u0014[n\u0012 w\u0019@y\u0005h\u007f\u0014QoYGL\u0012Ry\u0005kp\u0014Q}\u0015b{";
      j[7] = void.class;
      k[7] = "java/lang/Void";
      j[8] = "[\u001e[s(\u0013G\u0004Y/2\u0007W\u0007\u0012>6\u000fQ\u0002Hs;\u0016]Bn()\u000eQ\u001et<9\ru<u";
      j[9] = "\u001e\u000eiE\t\u0003\u0015\u0001x\nh\r\u001e\n|P";
      j[10] = "\u001e\u0000\u000f\u00139O\u001e\u0000\u0018O5@\u0004K\u0018Q5U\u0003:J\be";
      j[11] = "t<pJX\u0001h&r\u0016B\u0015x%9\u0007F\u001d~ cJK\u0004r`b\r\u0004\u0004z r\b\u0004$z r\bb\u0015u*{\u0001X6z=r";
      j[12] = "#\nR\u0014j2?\u0010PHp&/\u0013\u001bYt.)\u0016A\u0014y7%V@S6\u0002 \u001dX_v3\u000e\u0019F_";
      j[13] = "\u0002(Q?5f\u001e2Sc/r\u000e1\u0018r+z\b4B?И";
      j[14] = boolean.class;
      k[14] = "java/lang/Boolean";
      j[15] = ";(wA\u0014\\'2u\u001d\u000eH71>\f\n@14dA\u0007Y=te\u0006HY54u\u0003Hy54u\u0003$H'?";
      j[16] = "5v>(,\u000f+~$gN\u0013,c";
      j[17] = "`y4~\u001cn|c6\"\u0006zl`}3\u0002rje'~\u0007v\u007fg}Ӛ";
      j[18] = int.class;
      k[18] = "java/lang/Integer";
      j[19] = "q\u00055\u000f,\nm\u001f7S6\u001e}\u001c|B1\r{Y4D?\u000bk\u00057\u000f\u00179{\u0016&T,\u001a";
      j[20] = "\u001d\u0010:\u0014%\u0019\u0001\n8H?\r\u0011\tsY;\u0005\u0017\f)\u00146\u001c\u001bL(Sy\u001c\u0013\f8Vy%\"\u00033_;%\u0006\u00070";
      j[21] = double.class;
      k[21] = "java/lang/Double";
      j[22] = "fU\u001d\u001aJKfU\nFFD|\u001e\nXFQ{oX\u0004\u0013\u0013";
      j[23] = "72\u0014\u0010l472\u0003L`;-y\u0003R`.*\bS\u000f1";
      j[24] = "\u0006\u001bD?}$\u001a\u0001Fcg0\n\u0002\rrc8\f\u0007W?n!\u0000GVx!\u0002\n\bOtk\u0014\u0005\fNta%+\bPt";
      j[25] = float.class;
      k[25] = "java/lang/Float";
      j[26] = "lta55\rpnci/\u0019`m(x+\u0011fhr5&\bj(Aw(\u001abju";
      j[27] = "KP0\u000f'\u000bWJ2S=\u001fGIyB9\u0017AL#\u000fΑ";
      j[28] = "pO\u0005f\u001b){@\u0014)f1hG\u001d`";
      j[29] = "JsWO\u0011g\u00110\u0000&ɄV\u00122Y]\u001f<\u0015u\u0019\u001f";
      j[30] = ":LKTA\u0005d\u001fYC})\u0001O[\u001eC\b|\nKG\u001dj";
      j[31] = "Fj\u007fV}\u0005\u0019zyB\u0007XEmuNkj\u0014-%\u0017\u0007VP)tO}LB~t)";
      j[32] = "|$Ur_Z2rSd-M/alxBC9aLd-\u0019$'DnBO\" \t\u0015";
      j[33] = ",\u0006j\u0001E\u0002h\u000e!^}\u0019{\u0011,1C\u0005z\r!S\u001e\u0002*\u0019P";
      j[34] = "g\u001f/[%!<\\x2<\u00109\u0000$_%ljY'WU/gZrB)|>Yz2";
      j[35] = "\u001d\r\u0017:46\u0017\u0015\u0016%W9A\b\"41=IdJ?o.S\u0015A2k\"-Y\u0017e,j\\YD%kP";
      j[36] = "\u0000L 8k-\bZto\n\u009e1\u000f\"jxv^QqxoJ";
      j[37] = "0Y\u0001\r\u0002!;T\u0005\u0001|+mGis\u0011\"\u007fCGJ\u001b-lT9N\u0011h{\u0001HNB(<;";
      j[38] = "K\u0013\u0013G p\u000f\u001bX\u0018\u0018m\u0018\u000fo\u001ahqq\u001d\u0013Lui\u000f\u0012E\u000b%\r";
      j[39] = "\u001c\u0002MQ)4\u000b\u0004H\u0007R#\u001e\u0002+\u0000;(\u001e\u0012/\n>0\u0013~\u001d\u0019-4\rG\u0017\u0016>#s";
      j[40] = "_\u0013\u001d\u0005GG\u000b\u001b\u000b\u0017&H[\u000e-\u0015KBr\u0013\u0017\u0015&M]\u001c\bSA]U\u0013\fi";
      j[41] = "I*\"l\u00101\u0019\u007f-~nnO8\u001cj\u0007eOD'`VhBx*=^s\"";
      j[42] = "n\t+EdR~\u0001$A^^`\u000f,[^\biZ>\u001b/\b:\u001ay!";
      j[43] = "%Q\u000eU*du\u0004\u0001GTѪNT\u0013\u0000524N\u0001W5T";
      j[44] = "LMb*F\u0010\u0018Et8'\u0019I@R:J\u0015%@#zZ\u0002C\u0010m,^pHCq-K\u001cJA+-'";
      j[45] = "B-#l%HEjc.[Y\u001cha\u0017fOCi'ff\u001c\u0003.\u001d";
      j[46] = "\t~u$\u0005QLn,zgMLi7s\u001bKJ\u0004w}]\u001c\by3u\u0016C0";
      j[47] = "DHQ\u001dPU\u0012NVP+@\u0012A\n\u0014WW\u0005.W\u0015N\u0003\u0005\\\b\u0016PD\u007f\u0013\u0006WP\u0000\u000e\u0013U\u0017\u0017:";
      j[48] = "Us\u001797k^~\u00135Ia\bm~G$h\u001aiQ~.g\t~/z$\"\u001e+^zwbY\u0011";
      j[49] = "euN~s\rnxJr\r\u00138k'\u0000`\u000e*o\b9j\u00019xv";
      j[50] = "<\u000f\u001dGjV3Y\u000e\u0007\u0017^>\u001c\u001e\u001b{liZ@L,;=\u001b\u0014\u0003m\u0003b\u000b\u0012\u0017\u0017";
      j[51] = "anK2F6jcO>8(<p#LU5.t\ru_:=cs";
      j[52] = "\u00038#'\n#\u000b.wpkΌ2qc'S%Uyus\u0004";
      j[53] = "$M \" ;4@vs@%..v\"#{8Cyt0;";
      j[54] = "&D\u001aC/\b K\u0010P\u001eʃGT\u0007Nw\u0015(\u000f\u0006C o%Q\u000fHd\u0000~P\u0002\u001f\u001e";
   }

   private static Class v(long var0, long var2) {
      Class var5 = null;
      int var4 = u(var0, var2);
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

   private static Field k(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field l(Class var0, String var1, Class var2) {
      Field var3 = k(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = l(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field w(long var0, long var2) {
      int var4 = u(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = v(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = v(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = k(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = l(var14[var15], var10, var11);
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
               var12 = v(686578828550281L, 0L);
            }
         }
      }
   }

   private static Method k(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method l(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = k(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = l(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method x(long var0, long var2) {
      int var4 = u(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = v(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = v(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = k(var23, var10, var15, var13, var14);
            if (var26 != null) {
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = v(686578828550281L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = l(var27[var18], var10, var15, var13, var14);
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
               var23 = v(686578828550281L, 0L);
            }
         }
      }
   }

   private static MethodHandle f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'X' && var8 != 'j' && var8 != 221 && var8 != 233) {
            var11 = x(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 236) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'x') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = w(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'X') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'j') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 221) {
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

   private static Object f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = f(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("f".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_CFB5BB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
