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
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BlockListSetting;
import org.rusherhack.client.impl.events.game.C_DB2AA1;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_14C56F extends ToggleableModule {
   public static class_2338 ӗ;
   public static class_243 ц;
   private final BlockListSetting ə;
   private static final long a = C_D10D50.a(6849301748817173598L, -8735892406272965603L, MethodHandles.lookup().lookupClass()).a(93224044753242L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[52];
   private static final String[] g = new String[52];

   public Module_14C56F() {
      long var1 = a ^ 89339434986765L;
      short var10001 = 30944;
      long var10002 = 5205128936719531632L ^ var1;
      String var3 = C_7B66BF.Ӿ("igOwJ");
      var10002 = -317113576194037443L;
      super(var3, ModuleCategory.CLIENT);
      int var10003 = 1172;
      long var10004 = 6324655003439776262L ^ var1;
      var10004 = -318973048828477022L;
      String var6 = "Blocks1";
      short var11 = 31677;
      long var10005 = 1817642858928913710L ^ var1;
      var10005 = -318363887789284995L;
      String var12 = C_7B66BF.Ӿ("$8)1.02%\"w%;(4,$");
      int var14 = 3 >> 2;
      boolean var10007 = true;
      class_2248[] var15 = new class_2248[var14];
      var10007 = true;
      this.ə = new BlockListSetting(var6, var12, var15);
      var10003 = 4 ^ 5;
      Setting[] var4 = new Setting[4 ^ 5];
      int var8 = 1;
      var8 = 3 ^ 3;
      boolean var16 = true;
      var10005 = -317680170682124344L;
      var4[var8] = this.ə;
      d<"Ð">(this, var4, -318466990499683673L, var1);
   }

   @Subscribe
   private void Э(C_DB2AA1 var1) {
      long var2 = a ^ 71123843406496L;
      long var10001 = 5492968857742638674L;
      class_2338 var10000 = var1.ͳ();
      var10001 = 5491154746019765246L;
      ӗ = var10000;
   }

   @Subscribe
   private void ã(EventRender3D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_14C56F.a J
      // 003: ldc2_w 86000907651822
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -7173098324114047344
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/ə.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: ldc2_w -7172323372534255095
      // 019: lload 2
      // 01a: pop2
      // 01b: pop2
      // 01c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01f: ldc2_w -7173895441078441126
      // 022: lload 2
      // 023: pop2
      // 024: pop2
      // 025: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 028: aload 4
      // 02a: ifnull 053
      // 02d: ifnonnull 041
      // 030: goto 040
      // 033: ldc2_w -7172211609964622840
      // 036: lload 2
      // 037: pop2
      // 038: pop2
      // 039: checkcast net/minecraft/class_151
      // 03c: invokestatic org/rusherhack/client/impl/ɐ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03f: athrow
      // 040: return
      // 041: ldc2_w -7172323372534255095
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 04a: ldc2_w -7173895441078441126
      // 04d: lload 2
      // 04e: pop2
      // 04f: pop2
      // 050: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 053: dup
      // 054: astore 0
      // 055: aload 4
      // 057: ifnull 081
      // 05a: instanceof net/minecraft/class_3965
      // 05d: ifeq 086
      // 060: goto 070
      // 063: ldc2_w -7172211609964622840
      // 066: lload 2
      // 067: pop2
      // 068: pop2
      // 069: checkcast net/minecraft/class_151
      // 06c: invokestatic org/rusherhack/client/impl/ɐ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06f: athrow
      // 070: aload 0
      // 071: goto 081
      // 074: ldc2_w -7172211609964622840
      // 077: lload 2
      // 078: pop2
      // 079: pop2
      // 07a: checkcast net/minecraft/class_151
      // 07d: invokestatic org/rusherhack/client/impl/ɐ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 080: athrow
      // 081: checkcast net/minecraft/class_3965
      // 084: astore 5
      // 086: aload 1
      // 087: ldc2_w -7173818389816015275
      // 08a: lload 2
      // 08b: pop2
      // 08c: pop2
      // 08d: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer3D;
      // 090: astore 5
      // 092: ldc2_w -7172323372534255095
      // 095: lload 2
      // 096: pop2
      // 097: pop2
      // 098: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 09b: ldc2_w -7173895441078441126
      // 09e: lload 2
      // 09f: pop2
      // 0a0: pop2
      // 0a1: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 0a4: ldc2_w -7172908816179892852
      // 0a7: lload 2
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: invokevirtual net/minecraft/class_239.method_17784 ()Lnet/minecraft/class_243;
      // 0ad: astore 0
      // 0ae: aload 5
      // 0b0: dup
      // 0b1: dup_x1
      // 0b2: aload 1
      // 0b3: ldc2_w -7172567989369795029
      // 0b6: lload 2
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getMatrixStack ()Lnet/minecraft/class_4587;
      // 0bc: ldc2_w -7172747569593408410
      // 0bf: lload 2
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: checkcast net/minecraft/class_4587
      // 0c5: invokeinterface org/rusherhack/client/api/render/IRenderer3D.begin (Lnet/minecraft/class_4587;)V 2
      // 0ca: ldc2_w -7172375450334881054
      // 0cd: lload 2
      // 0ce: pop2
      // 0cf: pop2
      // 0d0: getstatic java/awt/Color.RED Ljava/awt/Color;
      // 0d3: ldc 0.3
      // 0d5: ldc2_w -7172451222856411717
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: checkcast java/awt/Color
      // 0de: invokestatic org/rusherhack/core/utils/ColorUtils.transparency (Ljava/awt/Color;F)Ljava/awt/Color;
      // 0e1: ldc2_w -7172640360201990516
      // 0e4: lload 2
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: invokevirtual java/awt/Color.getRGB ()I
      // 0ea: istore 1
      // 0eb: ldc2_w -7172323372534255095
      // 0ee: lload 2
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0f4: ldc2_w -7172811075978866147
      // 0f7: lload 2
      // 0f8: invokedynamic c (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_14C56F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: ldc2_w -7172512208674950722
      // 100: lload 2
      // 101: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_14C56F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: dup
      // 107: dup2
      // 108: dconst_1
      // 109: dconst_0
      // 10a: dup2
      // 10b: ldc2_w -7172125130562286592
      // 10e: lload 2
      // 10f: pop2
      // 110: pop2
      // 111: invokevirtual net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 114: astore 5
      // 116: dconst_0
      // 117: dconst_1
      // 118: dup2_x2
      // 119: ldc2_w -7172125130562286592
      // 11c: lload 2
      // 11d: pop2
      // 11e: pop2
      // 11f: invokevirtual net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 122: astore 0
      // 123: dconst_0
      // 124: dup2
      // 125: dconst_1
      // 126: ldc2_w -7172125130562286592
      // 129: lload 2
      // 12a: pop2
      // 12b: pop2
      // 12c: invokevirtual net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 12f: astore 7
      // 131: aload 5
      // 133: aload 0
      // 134: aload 7
      // 136: iload 1
      // 137: ldc2_w -7171377594211994728
      // 13a: lload 2
      // 13b: pop2
      // 13c: pop2
      // 13d: checkcast net/minecraft/class_243
      // 140: checkcast net/minecraft/class_243
      // 143: checkcast net/minecraft/class_243
      // 146: checkcast net/minecraft/class_243
      // 149: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawQuad (Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_243;I)V 6
      // 14e: ldc2_w -7171199749041606925
      // 151: lload 2
      // 152: pop2
      // 153: pop2
      // 154: invokeinterface org/rusherhack/client/api/render/IRenderer3D.end ()V 1
      // 159: return
   }

   @Subscribe
   private void Ӂ(EventUpdate var1) {
   }

   static {
      long var9 = a ^ 87832080428591L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[3];
      int var5 = 0;
      String var4 = "Ô\u001cÈ\u0082%Ë\u0092\u0089\u0014\u0011\u001fòüK\f\u00840q×f\u0018ïuáwy$\u0001ª6\u009e¢)Xc#\n(È\u0011üÃV.Å\u009d2á*]\u0011Ïþ¥\u0011\u008f_Í\u0010ÃNâÔ°O\u0010){¬{\u0004mà\u0082\u009cÙî\u0095\u000f\u00865G";
      int var6 = "Ô\u001cÈ\u0082%Ë\u0092\u0089\u0014\u0011\u001fòüK\f\u00840q×f\u0018ïuáwy$\u0001ª6\u009e¢)Xc#\n(È\u0011üÃV.Å\u009d2á*]\u0011Ïþ¥\u0011\u008f_Í\u0010ÃNâÔ°O\u0010){¬{\u0004mà\u0082\u009cÙî\u0095\u000f\u00865G"
         .length();
      char var3 = 16;
      int var2 = -1;

      while (true) {
         byte[] var8 = var0.doFinal(var4.substring(++var2, var2 + var3).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var7[var5++] = var14;
         if ((var2 += var3) >= var6) {
            b = var7;
            c = new String[3];
            long var13 = -5138414051830570119L;
            ц = null;
            return;
         }

         var3 = var4.charAt(var2);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 15628;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_14C56F", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_14C56F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 50;
               case 1 -> 31;
               case 2 -> 35;
               case 3 -> 52;
               case 4 -> 28;
               case 5 -> 45;
               case 6 -> 57;
               case 7 -> 15;
               case 8 -> 40;
               case 9 -> 11;
               case 10 -> 3;
               case 11 -> 0;
               case 12 -> 21;
               case 13 -> 58;
               case 14 -> 33;
               case 15 -> 63;
               case 16 -> 6;
               case 17 -> 43;
               case 18 -> 9;
               case 19 -> 59;
               case 20 -> 5;
               case 21 -> 10;
               case 22 -> 37;
               case 23 -> 62;
               case 24 -> 32;
               case 25 -> 4;
               case 26 -> 38;
               case 27 -> 17;
               case 28 -> 23;
               case 29 -> 1;
               case 30 -> 25;
               case 31 -> 51;
               case 32 -> 34;
               case 33 -> 56;
               case 34 -> 8;
               case 35 -> 44;
               case 36 -> 55;
               case 37 -> 12;
               case 38 -> 30;
               case 39 -> 46;
               case 40 -> 41;
               case 41 -> 48;
               case 42 -> 20;
               case 43 -> 53;
               case 44 -> 27;
               case 45 -> 42;
               case 46 -> 36;
               case 47 -> 61;
               case 48 -> 18;
               case 49 -> 24;
               case 50 -> 13;
               case 51 -> 26;
               case 52 -> 60;
               case 53 -> 14;
               case 54 -> 49;
               case 55 -> 2;
               case 56 -> 19;
               case 57 -> 54;
               case 58 -> 22;
               case 59 -> 29;
               case 60 -> 47;
               case 61 -> 39;
               case 62 -> 16;
               default -> 7;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      f[0] = "\u0013_GxGf\u000fEE$]r\u001fF\u000e5Yz\u0019CTxTc\u0015\u0003R3[w\u0019_\u000e\u001fgv\u0012IE$PaOi";
      f[1] = "\u001a;\u0011I;.\u001a;\u0006\u00157!\u0000p\u0006\u000b74\u0007\u0001WSe";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = void.class;
      g[3] = "java/lang/Void";
      f[4] = ",>L\u001f\u000e\",>[C\u0002-6u[]\u000281\u0004\f\u0004[|";
      f[5] = "~op\b\u0004K~ogT\bDd$gJ\bQcU7\u0017Y";
      f[6] = "({>H8h({)\u00144g20)\n4r5A}Rc";
      f[7] = "\u0015\"x \fa\t8z|\u0016u\u0019;1m\u0012}\u001f>k \u001fd\u0013~zx\u001bz\u000e#1|\u001bz\u001e5m ;b\u001f>k\\\u001bz\u001e5m=:";
      f[8] = "h\u0012.\u0017Vwu\u0007v5\u0017zm\u0001";
      f[9] = "b{\u0007R\u0001#~a\u0005\u000e\u001b7nbN\u001f\u001f?hg\u0014R\u001a;}eNȥ";
      f[10] = "I*,8M\u0012`\u00130\"ONz\u0007 !\u0004_}\u0014&dYYf\u0012*$M\u0012A\u00037>CRu]";
      f[11] = "LBb%p\u0007LBuy|\bV\tug|\u001dQx$8$";
      f[12] = double.class;
      g[12] = "java/lang/Double";
      f[13] = ")\u001c\n1\u0012\u00035\u0006\bm\b\u0017%\u0005C|\f\u001f#\u0000\u00191\t\u001b6\u0002Cɏ";
      f[14] = "\u0006-\n \u0002\u0001\u0006-\u001d|\u000e\u000e\u001cf\u001db\u000e\u001b\u001b\u0017O;^";
      f[15] = "A\u0007D\u0017Dz]\u001dFK^nM\u001e\rZY}K[VM_c][`VZ`\\ WPZ|";
      f[16] = float.class;
      g[16] = "java/lang/Float";
      f[17] = "\t\u0004\rHVZ\u0015\u001e\u000f\u0014LN\u0005\u001dD\u0005HF\u0003\u0018\u001eHE_\u000fX-\nKM\u0007\u001a\u0019";
      f[18] = "N\u0005G@x?R\u001fE\u001cb+B\u001c\u000e\rf#D\u0019T@k:HYF\u000bk>T\u0005E@g%E\u0002L\u000b$\u0007N\u0013U\u0002o\t@\u0003E\te8X";
      f[19] = "-%~\u00160c1?|J*w!<7[.\u007f'9m\u0016#f+yj]6b+9~\u0016\u0000z-4rt+e6\u0004|L6\u007f,0";
      f[20] = ";\u0003\"5a)'\u0019 i{=7\u001akx\u007f51\u001f15z1$\u001dkÚ";
      f[21] = "y[\u0014h\u000e\u0006rT\u0005's\u001eaS\fn";
      f[22] = "X?Jhe\u001bD%H4\u007f\u000fT&\u0003%{\u0007R#Yhv\u001e^cK#v\u001aB?Hhz\u0001S8A#9#X)X*r";
      f[23] = "\u0012I\u0011S\u0003t;p\rI\u0001(!d\u001dJJ9&w\u001b\u000f\u0017?=q\u0017O\u0003t\u001a`\nU\r4.>";
      f[24] = "Wf9;\u001a\u001bK|;g\u0000\u000f[\u007fpv\u0007\u001c]:=z\u0005\u0003Yz:;\u0018\u001cWw;f\u001b\u0007VspV\u0007\u0003Uu0q8\u001cWw;f\u001b\u0007Vs\r|\u0006\u0005";
      f[25] = "(\u001a[@$\"(\u001aL\u001c(-2QL\u0002(85 \u001d]zs";
      f[26] = "\u001c1q\u001e/o\u0000+sB5{\u0010(8S1s\u0016-b\u001e4w\u0003/8U+\u007f\u001d7e\u001e:{\u001e&8Ü";
      f[27] = " YR:)Y+VCuHW ]G/";
      f[28] = "'K$\u0018pb|D\"\u0001\u0001D\bxW9]\u000f'K$\u0018pb|D\"\u0001";
      f[29] = "o4[Sa-bp\f\"2.fv8_78\u000fx\u0005E=h6l\u001cA^%kn\u0002\u001eg1rjaS:3l5XG#7\u000fx\u0005E=h6l\u001cA^mv3P\u0018%$q5P\"d0qf\u0001\\2it9a";
      f[30] = "|Lj\u000bf\u000bq\b=z4\u0014pqj\u001e'\u001d|\u000f<G\"B\u001c";
      f[31] = "K\u0002.\tkJ\u0018\u000f'_\u0014ӭz\u0004cJhCJ\u001f~W,";
      f[32] = "-vU4Ra 2\u0002E\u0007u\"*\tEV&7p\u0014$\u001da*.o\u007f\tf\"+\u0011)Pc}K";
      f[33] = "K5Gq\u001by\u0016{_nt&\u0011'Rm#qOp\n\u0001H-\u001b-G1\u00154As";
      f[34] = "33\u0014\u0001\u0018,c=\u0018Rdyb=3\u0001\u0018ln1-\u0014\r}lAMV\u001e-t \u0006\u0011\u0003s\u000f";
      f[35] = "\u007f9[r\u007f)(tNg\u0005>,xzBOQx}\u001a<?*1z\u001c<\u0005";
      f[36] = "w*\t\u001ao&$'\u0000L\u0010ȏF E\u001du=/ [^!";
      f[37] = "Z\u000fq\u00033\u000b\n\bg\fIˢd\u00079\u00013Y\\Y{\\7a";
      f[38] = "ej\nuK\u0012}<\u00043%͙\u0004;\brYS4 \u0015o\u001d\"";
      f[39] = "yh/\u0016\u0007.<{?\u0011:-+k5MV\u001f\u007f(j\u001a\u0006H7s2I\u0006q#j6*";
      f[40] = "\u0001xFv0P\u0015aB\u0015i\u0004\f|Fy[PH'\u0018\u0015<\u0014J'Lzl\u0017\n'!%qSKqNur\u0013K\u001c\u0011h6R\u001dsAkvRpmEroUIy\\v\f";
      f[41] = "$\u0015vMm\u001fw\u0018\u007f\u001b\u0012\u000e\u0015B6\u0013x\u000exC6\u0015(g$\u0002!\u001f{\n%\u0002'O\u0012";
      f[42] = "\fu\u001dB$$\u0004;A\n\u001bҿa'KCx#\u001a'\u001c\u0001\"I\u000frI\u0019q2\u000f%\u000bC\u001b";
      f[43] = "I\u001d-ZeQ\\\u00190Q\u0017TJ\u001f*CkC]+&DkOA\u001f08x\u001eE\ns\u0000&\\\u0018\u000eK\u0002sPH\u00105T*U\u0017p";
      f[44] = "\"aV\u001e\u0000A2!\u0015EzQ22\u000f_\u0002D26\u000fO\u000b-vf\u0012[\u0000U!+\u0007NzG&8SJC\u0011' \u001b$D\u00103$\u0013\\\u0013]&1i";
      f[45] = "K\u000e\u0018m=\u0014\u0016\u0017B3LA\u001a\u0017\u0013m sHPJ:}$\u0006\u000f\u0014ip\u001d\u0012\u0016\u0010\n";
      f[46] = "][\u007f?X.T\u0004u)$)]5)1U<Y\u0004t\u007fM#";
      f[47] = "m\u001eFf\u0014\b:SSsn*\u001eo='S\u000b,YEp\u001e\u001e9";
      f[48] = "^g\u0007\\sI\u000ei\u000b\u000f\u000f\u001c\u000fi?Xi\u001f\u000fo\bO\u000f\u0013_/\u0014\nv\u001e\u001bxe";
      f[49] = "\u001f\u0014uG.;BZmXAdE\u0006`[\u00163\u001bU97~u^W9Q;fNP";
      f[50] = "GI:\u0004.&C^/\u0004B6(YfS!pSY1\u0011{\u001aF\fd\t(aF[&SB";
      f[51] = "3\u0015niRC`\u0018g?-ѵ\u0002\u0002;6N\u0007;\u0016\"2";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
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
               var12 = D(1924988879391427L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(1924988879391427L, 0L);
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
                     f[var4] = var19;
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
               var23 = D(1924988879391427L, 0L);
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
         if (var8 != 'c' && var8 != 162 && var8 != 212 && var8 != 237) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 208) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 213) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'c') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 162) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 212) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_14C56F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
