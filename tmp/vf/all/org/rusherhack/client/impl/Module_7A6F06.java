package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_310;
import net.minecraft.class_357;
import net.minecraft.class_412;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_442;
import net.minecraft.class_500;
import net.minecraft.class_526;
import net.minecraft.class_639;
import net.minecraft.class_642;
import net.minecraft.class_9112;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.screen.EventScreen$BuildButtons;
import org.rusherhack.client.api.events.client.screen.EventScreen$Initialize;
import org.rusherhack.client.api.events.render.EventRenderScreen;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.events.game.C_830321;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_7A6F06 extends ToggleableModule {
   private final NumberSetting<Double> Ē;
   private long đ;
   private static class_642 ā;
   private class_4185 ԧ;
   public static Module_7A6F06 Ŀ;
   private final DecimalFormat ǒ;
   private class_4185 y;
   private class_357 Λ;
   private final BooleanSetting Ț;
   private static final long a = C_D10D50.a(-3063881923733483877L, -6064897219284302217L, MethodHandles.lookup().lookupClass()).a(4404858324051L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[112];
   private static final String[] k = new String[112];

   static {
      long var20 = a ^ 44039876410361L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[11];
      int var16 = 0;
      String var15 = "ä\u001cÃÙ>3O<#\u0080ý×¶Äá=\u0010.¥nùÜ\\øøq\u0094jÝ±»\u0085L 3yÐ¯¼ñg¡i^Sõ\u0006m\u001f\u0090\u000fxet\u0084÷v¦Ú\u0004#&\u0018L*D \u009b\u008düÏ\u0005¦\u0015ñ¢Ï\u0092\"\u0087`P&¿Üb ÔDL¥ü3\u00ad\u0085\u0094_\u008e]@´-'íÁ\f8V\u001d2\u0099í¨\u0082÷\u0006ð\u008b\u0002þ\u009e°É?!g?)\u0007¹S\u000e!/´õ¤\u001a¤ÿ)kÌ\fo\u0096¡\"Ç¸Tål\bð>\\¿\u008dV¯b\u0011\u0092 \u0094\u00056º\u0005éIJ\u0099àI\u009e\u0012=ýF\u000baÝèÌÆþLØâ\u001d!uX\u0096Ò\u0010\u0081e\u008a\u009eÙêZ\u0090Vy!^âê£\u0083\u0010¸D¦\u000fx6GÍæ\u000f\u0097×Ï\u0011Ã:\u0010:Æb5¶£\u0004J«\\Â\u000eøÝ¯C";
      int var17 = "ä\u001cÃÙ>3O<#\u0080ý×¶Äá=\u0010.¥nùÜ\\øøq\u0094jÝ±»\u0085L 3yÐ¯¼ñg¡i^Sõ\u0006m\u001f\u0090\u000fxet\u0084÷v¦Ú\u0004#&\u0018L*D \u009b\u008düÏ\u0005¦\u0015ñ¢Ï\u0092\"\u0087`P&¿Üb ÔDL¥ü3\u00ad\u0085\u0094_\u008e]@´-'íÁ\f8V\u001d2\u0099í¨\u0082÷\u0006ð\u008b\u0002þ\u009e°É?!g?)\u0007¹S\u000e!/´õ¤\u001a¤ÿ)kÌ\fo\u0096¡\"Ç¸Tål\bð>\\¿\u008dV¯b\u0011\u0092 \u0094\u00056º\u0005éIJ\u0099àI\u009e\u0012=ýF\u000baÝèÌÆþLØâ\u001d!uX\u0096Ò\u0010\u0081e\u008a\u009eÙêZ\u0090Vy!^âê£\u0083\u0010¸D¦\u000fx6GÍæ\u000f\u0097×Ï\u0011Ã:\u0010:Æb5¶£\u0004J«\\Â\u000eøÝ¯C"
         .length();
      char var14 = 16;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var37 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var37;
                  if ((var24 += var14) >= var17) {
                     b = var18;
                     c = new String[11];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[5];
                     int var3 = 0;
                     String var4 = "¶\u0002\u000b{\u0089\u000f>a\\áûß\u009fÚ;E=\u0001\u000fhyRÓ@";
                     int var5 = "¶\u0002\u000b{\u0089\u000f>a\\áûß\u009fÚ;E=\u0001\u000fhyRÓ@".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var41 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var44 = -1;

                        while (true) {
                           long var8 = var41;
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
                           long var46 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var44) {
                              case 0:
                                 var28[var10001] = var46;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new Integer[5];
                                    long var35 = -4068072005947596650L;
                                    ā = null;
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var46;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "¾\u001c³ø2Ö6\u0093]Ñ®î\u0098jÜñ";
                                 var5 = "¾\u001c³ø2Ö6\u0093]Ñ®î\u0098jÜñ".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var41 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var44 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var37;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label54;
                  }

                  var15 = "´,\u0006\u0082'öï\u0014ÔØ\u0080Ùhv¦µK\u0091\u0012\u0090\u008f\u0089\u0001o\u0007\u0080ë\rvºß\u0090\u0010¦Á\u0003\u008c¨\u007f\b\u0013\u0016|Ë\u0098\u0095ä\u00163";
                  var17 = "´,\u0006\u0082'öï\u0014ÔØ\u0080Ùhv¦µK\u0091\u0012\u0090\u008f\u0089\u0001o\u0007\u0080ë\rvºß\u0090\u0010¦Á\u0003\u008c¨\u007f\b\u0013\u0016|Ë\u0098\u0095ä\u00163"
                     .length();
                  var14 = ' ';
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
      }
   }

   @Subscribe(
      stage = Stage.ON
   )
   private void Ҷ(EventRenderScreen param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_7A6F06.a J
      // 003: ldc2_w 113615633243808
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 7124319623100232073
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w 7117394414360449010
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/api/events/render/EventRenderScreen.getScreen ()Lnet/minecraft/class_437;
      // 021: dup
      // 022: astore 5
      // 024: iload 4
      // 026: ifne 051
      // 029: instanceof net/minecraft/class_419
      // 02c: ifeq 059
      // 02f: goto 03f
      // 032: ldc2_w 7121119620919365630
      // 035: lload 2
      // 036: pop2
      // 037: pop2
      // 038: checkcast net/minecraft/class_151
      // 03b: invokestatic org/rusherhack/client/impl/Module_7A6F06.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03e: athrow
      // 03f: aload 5
      // 041: goto 051
      // 044: ldc2_w 7121119620919365630
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: checkcast net/minecraft/class_151
      // 04d: invokestatic org/rusherhack/client/impl/Module_7A6F06.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 050: athrow
      // 051: checkcast net/minecraft/class_419
      // 054: dup
      // 055: astore 0
      // 056: goto 05a
      // 059: return
      // 05a: instanceof org/rusherhack/client/impl/C_279F78
      // 05d: iload 4
      // 05f: ifne 0b1
      // 062: ifeq 09d
      // 065: goto 075
      // 068: ldc2_w 7121119620919365630
      // 06b: lload 2
      // 06c: pop2
      // 06d: pop2
      // 06e: checkcast net/minecraft/class_151
      // 071: invokestatic org/rusherhack/client/impl/Module_7A6F06.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 074: athrow
      // 075: aload 0
      // 076: checkcast org/rusherhack/client/impl/C_279F78
      // 079: dup
      // 07a: astore 6
      // 07c: ldc2_w 7117162987931652590
      // 07f: lload 2
      // 080: pop2
      // 081: pop2
      // 082: invokevirtual org/rusherhack/client/impl/C_279F78.Ҹ ()Z
      // 085: iload 4
      // 087: ifne 0b5
      // 08a: ifeq 0b4
      // 08d: goto 09d
      // 090: ldc2_w 7121119620919365630
      // 093: lload 2
      // 094: pop2
      // 095: pop2
      // 096: checkcast net/minecraft/class_151
      // 099: invokestatic org/rusherhack/client/impl/Module_7A6F06.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09c: athrow
      // 09d: bipush 1
      // 09e: dup
      // 09f: dup
      // 0a0: pop2
      // 0a1: goto 0b1
      // 0a4: ldc2_w 7121119620919365630
      // 0a7: lload 2
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: checkcast net/minecraft/class_151
      // 0ad: invokestatic org/rusherhack/client/impl/Module_7A6F06.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b0: athrow
      // 0b1: goto 0b8
      // 0b4: bipush 0
      // 0b5: bipush 1
      // 0b6: dup
      // 0b7: pop2
      // 0b8: istore 5
      // 0ba: aload 1
      // 0bb: ldc2_w 7121018800382168851
      // 0be: lload 2
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: getfield org/rusherhack/client/impl/Module_7A6F06.Ē Lorg/rusherhack/core/setting/NumberSetting;
      // 0c4: ldc2_w 7117465154188548924
      // 0c7: lload 2
      // 0c8: pop2
      // 0c9: pop2
      // 0ca: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0cd: checkcast java/lang/Double
      // 0d0: ldc2_w 7122777809897829372
      // 0d3: lload 2
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: invokevirtual java/lang/Double.doubleValue ()D
      // 0d9: ldc2_w 1000.0
      // 0dc: dmul
      // 0dd: ldc2_w 7120545756137618992
      // 0e0: lload 2
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: invokestatic java/lang/System.currentTimeMillis ()J
      // 0e6: aload 1
      // 0e7: ldc2_w 7122923788085823175
      // 0ea: lload 2
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: getfield org/rusherhack/client/impl/Module_7A6F06.đ J
      // 0f0: lsub
      // 0f1: l2d
      // 0f2: dsub
      // 0f3: d2l
      // 0f4: lstore 6
      // 0f6: aload 1
      // 0f7: ldc2_w 7122807924368750517
      // 0fa: lload 2
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: getfield org/rusherhack/client/impl/Module_7A6F06.ԧ Lnet/minecraft/class_4185;
      // 100: ifnull 238
      // 103: sipush 16936
      // 106: ldc2_w 7572787968262544612
      // 109: lload 2
      // 10a: lxor
      // 10b: pop2
      // 10c: pop
      // 10d: ldc_w "AutoReconnect"
      // 110: ldc2_w 7117540608282226380
      // 113: lload 2
      // 114: pop2
      // 115: pop2
      // 116: checkcast java/lang/String
      // 119: ldc2_w 7124459244957609048
      // 11c: lload 2
      // 11d: pop2
      // 11e: pop2
      // 11f: checkcast java/lang/String
      // 122: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 125: astore 0
      // 126: aload 1
      // 127: ldc2_w 7121041807901360404
      // 12a: lload 2
      // 12b: pop2
      // 12c: pop2
      // 12d: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 130: iload 4
      // 132: ifne 1a4
      // 135: ifeq 1d9
      // 138: goto 148
      // 13b: ldc2_w 7121119620919365630
      // 13e: lload 2
      // 13f: pop2
      // 140: pop2
      // 141: checkcast net/minecraft/class_151
      // 144: invokestatic org/rusherhack/client/impl/Module_7A6F06.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 147: athrow
      // 148: aload 0
      // 149: lload 6
      // 14b: ldc_w " "
      // 14e: dup_x2
      // 14f: pop
      // 150: sipush 3796
      // 153: ldc2_w 8954480613740138513
      // 156: lload 2
      // 157: lxor
      // 158: pop2
      // 159: pop
      // 15a: ldc_w "ms"
      // 15d: invokedynamic makeConcatWithConstants (Ljava/lang/String;JLjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 162: ldc2_w 7124459244957609048
      // 165: lload 2
      // 166: pop2
      // 167: pop2
      // 168: checkcast java/lang/String
      // 16b: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 16e: ldc2_w 7123667688882667435
      // 171: lload 2
      // 172: pop2
      // 173: pop2
      // 174: getstatic net/minecraft/class_124.field_1060 Lnet/minecraft/class_124;
      // 177: ldc2_w 7120389163744550346
      // 17a: lload 2
      // 17b: pop2
      // 17c: pop2
      // 17d: checkcast net/minecraft/class_124
      // 180: invokevirtual net/minecraft/class_5250.method_27692 (Lnet/minecraft/class_124;)Lnet/minecraft/class_5250;
      // 183: ldc2_w 7123431301824232269
      // 186: lload 2
      // 187: pop2
      // 188: pop2
      // 189: checkcast net/minecraft/class_2561
      // 18c: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 18f: pop
      // 190: lload 6
      // 192: lconst_0
      // 193: lcmp
      // 194: goto 1a4
      // 197: ldc2_w 7121119620919365630
      // 19a: lload 2
      // 19b: pop2
      // 19c: pop2
      // 19d: checkcast net/minecraft/class_151
      // 1a0: invokestatic org/rusherhack/client/impl/Module_7A6F06.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a3: athrow
      // 1a4: iload 4
      // 1a6: ifne 1be
      // 1a9: ifgt 221
      // 1ac: goto 1bc
      // 1af: ldc2_w 7121119620919365630
      // 1b2: lload 2
      // 1b3: pop2
      // 1b4: pop2
      // 1b5: checkcast net/minecraft/class_151
      // 1b8: invokestatic org/rusherhack/client/impl/Module_7A6F06.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1bb: athrow
      // 1bc: iload 5
      // 1be: ifeq 221
      // 1c1: aload 1
      // 1c2: ldc2_w 7123400911100737487
      // 1c5: lload 2
      // 1c6: pop2
      // 1c7: pop2
      // 1c8: invokevirtual org/rusherhack/client/impl/Module_7A6F06.ʞ ()V
      // 1cb: return
      // 1cc: ldc2_w 7121119620919365630
      // 1cf: lload 2
      // 1d0: pop2
      // 1d1: pop2
      // 1d2: checkcast net/minecraft/class_151
      // 1d5: invokestatic org/rusherhack/client/impl/Module_7A6F06.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d8: athrow
      // 1d9: aload 0
      // 1da: sipush 4733
      // 1dd: ldc2_w 1865781403122224306
      // 1e0: lload 2
      // 1e1: lxor
      // 1e2: pop2
      // 1e3: pop
      // 1e4: ldc_w " OFF"
      // 1e7: ldc2_w 7117863416157293189
      // 1ea: lload 2
      // 1eb: pop2
      // 1ec: pop2
      // 1ed: checkcast java/lang/String
      // 1f0: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1f3: ldc2_w 7124459244957609048
      // 1f6: lload 2
      // 1f7: pop2
      // 1f8: pop2
      // 1f9: checkcast java/lang/String
      // 1fc: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 1ff: ldc2_w 7120503838774480013
      // 202: lload 2
      // 203: pop2
      // 204: pop2
      // 205: getstatic net/minecraft/class_124.field_1061 Lnet/minecraft/class_124;
      // 208: ldc2_w 7120389163744550346
      // 20b: lload 2
      // 20c: pop2
      // 20d: pop2
      // 20e: checkcast net/minecraft/class_124
      // 211: invokevirtual net/minecraft/class_5250.method_27692 (Lnet/minecraft/class_124;)Lnet/minecraft/class_5250;
      // 214: ldc2_w 7123431301824232269
      // 217: lload 2
      // 218: pop2
      // 219: pop2
      // 21a: checkcast net/minecraft/class_2561
      // 21d: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 220: pop
      // 221: aload 1
      // 222: ldc2_w 7122807924368750517
      // 225: lload 2
      // 226: pop2
      // 227: pop2
      // 228: getfield org/rusherhack/client/impl/Module_7A6F06.ԧ Lnet/minecraft/class_4185;
      // 22b: aload 0
      // 22c: ldc2_w 7117735750830632303
      // 22f: lload 2
      // 230: pop2
      // 231: pop2
      // 232: checkcast net/minecraft/class_2561
      // 235: invokevirtual net/minecraft/class_339$class_12230.method_25355 (Lnet/minecraft/class_2561;)V
      // 238: return
   }

   private void ʞ() {
      long var1 = a ^ 79537485995919L;
      Runnable var10000 = () -> {
         long var0 = a ^ 25396507201560L;

         try {
            long var10000x = -1411191268344444041L;
            if (ā == null) {
               var10000x = -1410841958941158124L;
               class_310 var5 = Globals.mc;
               class_526 var8 = new class_526(new class_442());
               long var10 = -1412460969857528587L;
               var5.method_1507((class_437)var8);
               return;
            }
         } catch (class_151 var2) {
            long var10001x = -1410967138477735610L;
            throw a(var2);
         }

         class_500 var3 = new class_500(new class_442());
         long var6 = -1410841958941158124L;
         class_310 var7 = Globals.mc;
         long var10002 = -1411191268344444041L;
         long var10003 = -1413518636742392461L;
         var10003 = -1413657796732023972L;
         class_639 var9 = class_639.method_2950(ā.field_3761);
         var10003 = -1411191268344444041L;
         int var10004 = 5 >> 3;
         boolean var10006 = true;
         long var13 = -1405754483052765606L;
         class_412.method_36877(var3, var7, var9, ā, (boolean)var10004, (class_437)((class_310)((class_639)((class_642)((class_9112)null)))));
      };
      long var10001 = -2018371518394969765L;
      RusherHackAPI.schedule(var10000);
   }

   @Override
   public void onEnable() {
      long var1 = a ^ 70690211266323L;
      long var10001 = -4367816828405883005L;
      var10001 = System.currentTimeMillis();
      long var10002 = -4365515889037891724L;
      this.đ = var10001;
   }

   public Module_7A6F06() {
      long var1 = a ^ 92549004709131L;
      short var10013 = 19987;
      long var10014 = 565456473775670133L ^ var1;
      short var14 = 23686;
      long var10015 = 7028719326813950438L ^ var1;
      var10015 = 8172943794901767381L;
      super("AutoReconnect", "Automatically reconnect to servers", ModuleCategory.MISC);
      short var15 = 28455;
      var10015 = 1492611760488587851L ^ var1;
      var10015 = 8173057410776488238L;
      String var16 = "Delay";
      long var10016 = 8173580547380648286L;
      Double var24 = 5.0;
      long var10017 = 8173580547380648286L;
      Double var26 = 1.0;
      long var10018 = 8173580547380648286L;
      NumberSetting var10012 = new NumberSetting<>(var16, var24, var26, 60.0);
      var10014 = 8174261738319308424L;
      this.Ē = var10012.incremental(0.1);
      var10013 = 28662;
      var10014 = 9021310467833504403L ^ var1;
      var10014 = 8173371417726647655L;
      String var13 = "Hide";
      int var20 = 3 >> 2;
      boolean var27 = true;
      var10015 = 8174034725875665872L;
      this.Ț = new BooleanSetting(var13, Boolean.valueOf((boolean)var20));
      long var10010 = 8176446105640315288L;
      this.y = null;
      long var10008 = 8174736361147802654L;
      this.ԧ = null;
      long var10006 = 8175833695449885700L;
      this.Λ = null;
      short var10 = 14290;
      long var10007 = 3838920215962647217L ^ var1;
      var10007 = 8173057410776488238L;
      this.ǒ = new DecimalFormat("qFb");
      long var10003 = 8173954406606732814L;
      Ŀ = this;
      boolean var3 = true;
      Setting[] var10001 = new Setting[2];
      boolean var4 = true;
      int var5 = 3 & 4;
      int var10005 = 1;
      long var7 = 8176781723956239544L;
      var10001[var5] = this.Ē;
      int var6 = 5 >> 2;
      var10005 = 5 >> 2;
      long var9 = 8177240961409008636L;
      var10001[var6] = this.Ț;
      e<"ä">(this, var10001, 8175262751863339039L, var1);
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
      // 00: getstatic org/rusherhack/client/impl/Module_7A6F06.a J
      // 03: ldc2_w 73730978021752
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4825328784617327534
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 11: istore 3
      // 12: aload 0
      // 13: ldc2_w -4825481146613428337
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/Module_7A6F06.Ț Lorg/rusherhack/core/setting/BooleanSetting;
      // 1c: ldc2_w -4819286445534100252
      // 1f: lload 1
      // 20: pop2
      // 21: pop2
      // 22: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 25: checkcast java/lang/Boolean
      // 28: ldc2_w -4827820298943929198
      // 2b: lload 1
      // 2c: pop2
      // 2d: pop2
      // 2e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 31: iload 3
      // 32: ifeq 60
      // 35: ifne 5c
      // 38: goto 48
      // 3b: ldc2_w -4824647353765834714
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: checkcast net/minecraft/class_151
      // 44: invokestatic org/rusherhack/client/impl/Module_7A6F06.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 47: athrow
      // 48: bipush 3
      // 49: bipush 1
      // 4a: ishr
      // 4b: dup
      // 4c: dup
      // 4d: pop2
      // 4e: ireturn
      // 4f: ldc2_w -4824647353765834714
      // 52: lload 1
      // 53: pop2
      // 54: pop2
      // 55: checkcast net/minecraft/class_151
      // 58: invokestatic org/rusherhack/client/impl/Module_7A6F06.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5b: athrow
      // 5c: bipush 0
      // 5d: bipush 1
      // 5e: dup
      // 5f: pop2
      // 60: ireturn
   }

   @Subscribe
   private void Մ(C_830321 var1) {
      long var2 = a ^ 60251252162790L;
      long var10001 = 4368179460346961175L;
      class_642 var10000 = var1.Ɏ();
      var10001 = 4365202801425619849L;
      ā = var10000;
   }

   @Subscribe
   private void Ŕ(EventScreen$BuildButtons param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_7A6F06.a J
      // 003: ldc2_w 139556249207761
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -4638214025396439301
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w -4637700608084796437
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/api/events/client/screen/EventScreen.getScreen ()Lnet/minecraft/class_437;
      // 021: dup
      // 022: astore 8
      // 024: iload 4
      // 026: ifeq 051
      // 029: instanceof net/minecraft/class_419
      // 02c: ifeq 05a
      // 02f: goto 03f
      // 032: ldc2_w -4638051031317851505
      // 035: lload 2
      // 036: pop2
      // 037: pop2
      // 038: checkcast net/minecraft/class_151
      // 03b: invokestatic org/rusherhack/client/impl/Module_7A6F06.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03e: athrow
      // 03f: aload 8
      // 041: goto 051
      // 044: ldc2_w -4638051031317851505
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: checkcast net/minecraft/class_151
      // 04d: invokestatic org/rusherhack/client/impl/Module_7A6F06.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 050: athrow
      // 051: checkcast net/minecraft/class_419
      // 054: astore 7
      // 056: aload 0
      // 057: goto 05b
      // 05a: return
      // 05b: ldc2_w -4635386406152572862
      // 05e: lload 2
      // 05f: pop2
      // 060: pop2
      // 061: invokevirtual org/rusherhack/client/api/events/client/screen/EventScreen$BuildButtons.getElements ()Ljava/util/List;
      // 064: aload 1
      // 065: ldc2_w -4637941628807092414
      // 068: lload 2
      // 069: pop2
      // 06a: pop2
      // 06b: getfield org/rusherhack/client/impl/Module_7A6F06.y Lnet/minecraft/class_4185;
      // 06e: ldc2_w -4634451188448047654
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 079: aload 0
      // 07a: ldc2_w -4635386406152572862
      // 07d: lload 2
      // 07e: pop2
      // 07f: pop2
      // 080: invokevirtual org/rusherhack/client/api/events/client/screen/EventScreen$BuildButtons.getElements ()Ljava/util/List;
      // 083: aload 1
      // 084: ldc2_w -4636361634514015548
      // 087: lload 2
      // 088: pop2
      // 089: pop2
      // 08a: getfield org/rusherhack/client/impl/Module_7A6F06.ԧ Lnet/minecraft/class_4185;
      // 08d: ldc2_w -4634451188448047654
      // 090: lload 2
      // 091: pop2
      // 092: pop2
      // 093: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 098: aload 0
      // 099: ldc2_w -4635386406152572862
      // 09c: lload 2
      // 09d: pop2
      // 09e: pop2
      // 09f: invokevirtual org/rusherhack/client/api/events/client/screen/EventScreen$BuildButtons.getElements ()Ljava/util/List;
      // 0a2: aload 1
      // 0a3: ldc2_w -4635242310113664290
      // 0a6: lload 2
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: getfield org/rusherhack/client/impl/Module_7A6F06.Λ Lnet/minecraft/class_357;
      // 0ac: ldc2_w -4634451188448047654
      // 0af: lload 2
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 0b7: ldc2_w -4637925573673629987
      // 0ba: lload 2
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0c0: ldc2_w -4635279326596430882
      // 0c3: lload 2
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: invokevirtual net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 0c9: dup
      // 0ca: astore 8
      // 0cc: ldc2_w -4631994253047071713
      // 0cf: lload 2
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: invokevirtual net/minecraft/class_1041.method_4486 ()I
      // 0d5: istore 8
      // 0d7: aconst_null
      // 0d8: astore 5
      // 0da: aload 0
      // 0db: ldc2_w -4635386406152572862
      // 0de: lload 2
      // 0df: pop2
      // 0e0: pop2
      // 0e1: invokevirtual org/rusherhack/client/api/events/client/screen/EventScreen$BuildButtons.getElements ()Ljava/util/List;
      // 0e4: ldc2_w -4636103614773310845
      // 0e7: lload 2
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0ef: astore 0
      // 0f0: pop
      // 0f1: pop2
      // 0f2: aload 0
      // 0f3: ldc2_w -4634589604457502799
      // 0f6: lload 2
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0fe: ifeq 28e
      // 101: aload 0
      // 102: ldc2_w -4634216530614202347
      // 105: lload 2
      // 106: pop2
      // 107: pop2
      // 108: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 10d: checkcast net/minecraft/class_4068
      // 110: dup
      // 111: astore 6
      // 113: iload 4
      // 115: ifeq 130
      // 118: instanceof net/minecraft/class_4185
      // 11b: ifeq 0f2
      // 11e: goto 12e
      // 121: ldc2_w -4638051031317851505
      // 124: lload 2
      // 125: pop2
      // 126: pop2
      // 127: checkcast net/minecraft/class_151
      // 12a: invokestatic org/rusherhack/client/impl/Module_7A6F06.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12d: athrow
      // 12e: aload 6
      // 130: checkcast net/minecraft/class_4185
      // 133: dup
      // 134: astore 6
      // 136: ldc2_w -4635546232843494425
      // 139: lload 2
      // 13a: pop2
      // 13b: pop2
      // 13c: invokevirtual net/minecraft/class_339.method_46426 ()I
      // 13f: iload 8
      // 141: bipush 2
      // 142: bipush 1
      // 143: dup
      // 144: pop2
      // 145: idiv
      // 146: sipush 9337
      // 149: ldc2_w 4080502171287993916
      // 14c: lload 2
      // 14d: lxor
      // 14e: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_7A6F06.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: bipush 1
      // 154: dup
      // 155: pop2
      // 156: isub
      // 157: iload 4
      // 159: ifeq 1a7
      // 15c: if_icmplt 0f2
      // 15f: goto 16f
      // 162: ldc2_w -4638051031317851505
      // 165: lload 2
      // 166: pop2
      // 167: pop2
      // 168: checkcast net/minecraft/class_151
      // 16b: invokestatic org/rusherhack/client/impl/Module_7A6F06.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16e: athrow
      // 16f: aload 6
      // 171: iload 4
      // 173: ifeq 1bd
      // 176: ldc2_w -4635546232843494425
      // 179: lload 2
      // 17a: pop2
      // 17b: pop2
      // 17c: invokevirtual net/minecraft/class_339.method_46426 ()I
      // 17f: iload 8
      // 181: bipush 2
      // 182: bipush 1
      // 183: dup
      // 184: pop2
      // 185: idiv
      // 186: sipush 32220
      // 189: ldc2_w 4495760637336545176
      // 18c: lload 2
      // 18d: lxor
      // 18e: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_7A6F06.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: bipush 1
      // 194: dup
      // 195: pop2
      // 196: iadd
      // 197: goto 1a7
      // 19a: ldc2_w -4638051031317851505
      // 19d: lload 2
      // 19e: pop2
      // 19f: pop2
      // 1a0: checkcast net/minecraft/class_151
      // 1a3: invokestatic org/rusherhack/client/impl/Module_7A6F06.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a6: athrow
      // 1a7: if_icmple 1bb
      // 1aa: aload 0
      // 1ab: goto 0f3
      // 1ae: ldc2_w -4638051031317851505
      // 1b1: lload 2
      // 1b2: pop2
      // 1b3: pop2
      // 1b4: checkcast net/minecraft/class_151
      // 1b7: invokestatic org/rusherhack/client/impl/Module_7A6F06.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ba: athrow
      // 1bb: aload 5
      // 1bd: iload 4
      // 1bf: ifeq 218
      // 1c2: ifnull 213
      // 1c5: goto 1d5
      // 1c8: ldc2_w -4638051031317851505
      // 1cb: lload 2
      // 1cc: pop2
      // 1cd: pop2
      // 1ce: checkcast net/minecraft/class_151
      // 1d1: invokestatic org/rusherhack/client/impl/Module_7A6F06.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d4: athrow
      // 1d5: aload 6
      // 1d7: ldc2_w -4638561860289977904
      // 1da: lload 2
      // 1db: pop2
      // 1dc: pop2
      // 1dd: invokevirtual net/minecraft/class_339.method_46427 ()I
      // 1e0: aload 5
      // 1e2: ldc2_w -4638561860289977904
      // 1e5: lload 2
      // 1e6: pop2
      // 1e7: pop2
      // 1e8: invokevirtual net/minecraft/class_339.method_46427 ()I
      // 1eb: iload 4
      // 1ed: ifeq 246
      // 1f0: goto 200
      // 1f3: ldc2_w -4638051031317851505
      // 1f6: lload 2
      // 1f7: pop2
      // 1f8: pop2
      // 1f9: checkcast net/minecraft/class_151
      // 1fc: invokestatic org/rusherhack/client/impl/Module_7A6F06.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ff: athrow
      // 200: if_icmple 0f2
      // 203: goto 213
      // 206: ldc2_w -4638051031317851505
      // 209: lload 2
      // 20a: pop2
      // 20b: pop2
      // 20c: checkcast net/minecraft/class_151
      // 20f: invokestatic org/rusherhack/client/impl/Module_7A6F06.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 212: athrow
      // 213: aload 6
      // 215: dup
      // 216: astore 5
      // 218: ldc2_w -4635081529846692915
      // 21b: lload 2
      // 21c: pop2
      // 21d: pop2
      // 21e: invokevirtual net/minecraft/class_339.method_25368 ()I
      // 221: iload 4
      // 223: ifeq 256
      // 226: sipush 17067
      // 229: ldc2_w 5114892663130446061
      // 22c: lload 2
      // 22d: lxor
      // 22e: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_7A6F06.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: bipush 1
      // 234: dup
      // 235: pop2
      // 236: goto 246
      // 239: ldc2_w -4638051031317851505
      // 23c: lload 2
      // 23d: pop2
      // 23e: pop2
      // 23f: checkcast net/minecraft/class_151
      // 242: invokestatic org/rusherhack/client/impl/Module_7A6F06.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 245: athrow
      // 246: if_icmpne 0f2
      // 249: sipush 30859
      // 24c: ldc2_w 5708747270916694732
      // 24f: lload 2
      // 250: lxor
      // 251: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_7A6F06.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 256: aload 6
      // 258: dup
      // 259: dup_x2
      // 25a: ldc2_w -4635546232843494425
      // 25d: lload 2
      // 25e: pop2
      // 25f: pop2
      // 260: invokevirtual net/minecraft/class_339.method_46426 ()I
      // 263: sipush 5103
      // 266: ldc2_w 71421436925118895
      // 269: lload 2
      // 26a: lxor
      // 26b: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_7A6F06.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: bipush 1
      // 271: dup
      // 272: pop2
      // 273: isub
      // 274: ldc2_w -4634357718673390074
      // 277: lload 2
      // 278: pop2
      // 279: pop2
      // 27a: invokevirtual net/minecraft/class_339.method_46421 (I)V
      // 27d: bipush 1
      // 27e: dup
      // 27f: pop2
      // 280: ldc2_w -4638371300789247678
      // 283: lload 2
      // 284: pop2
      // 285: pop2
      // 286: invokevirtual net/minecraft/class_339.method_25358 (I)V
      // 289: iload 4
      // 28b: ifne 0f2
      // 28e: aload 1
      // 28f: sipush 8609
      // 292: ldc2_w 7243220597350965786
      // 295: lload 2
      // 296: lxor
      // 297: pop2
      // 298: pop
      // 299: ldc_w "Reconnect"
      // 29c: ldc2_w -4632078932164168771
      // 29f: lload 2
      // 2a0: pop2
      // 2a1: pop2
      // 2a2: checkcast java/lang/String
      // 2a5: ldc2_w -4634713818517278423
      // 2a8: lload 2
      // 2a9: pop2
      // 2aa: pop2
      // 2ab: checkcast java/lang/String
      // 2ae: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 2b1: aload 1
      // 2b2: invokedynamic onPress (Lorg/rusherhack/client/impl/Module_7A6F06;)Lnet/minecraft/class_4185$class_4241; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Lnet/minecraft/class_4185;)V, org/rusherhack/client/impl/Module_7A6F06.lambda$onGuiButtonInit$0 (Lnet/minecraft/class_4185;)V, (Lnet/minecraft/class_4185;)V ]
      // 2b7: ldc2_w -4632853474029012568
      // 2ba: lload 2
      // 2bb: pop2
      // 2bc: pop2
      // 2bd: checkcast net/minecraft/class_4185$class_4241
      // 2c0: checkcast net/minecraft/class_2561
      // 2c3: invokestatic net/minecraft/class_4185.method_46430 (Lnet/minecraft/class_2561;Lnet/minecraft/class_4185$class_4241;)Lnet/minecraft/class_4185$class_7840;
      // 2c6: aload 5
      // 2c8: ldc2_w -4635081529846692915
      // 2cb: lload 2
      // 2cc: pop2
      // 2cd: pop2
      // 2ce: invokevirtual net/minecraft/class_339.method_25368 ()I
      // 2d1: aload 5
      // 2d3: ldc2_w -4632515950504905476
      // 2d6: lload 2
      // 2d7: pop2
      // 2d8: pop2
      // 2d9: invokevirtual net/minecraft/class_339.method_25364 ()I
      // 2dc: ldc2_w -4634894906938932431
      // 2df: lload 2
      // 2e0: pop2
      // 2e1: pop2
      // 2e2: invokevirtual net/minecraft/class_4185$class_7840.method_46437 (II)Lnet/minecraft/class_4185$class_7840;
      // 2e5: aload 5
      // 2e7: ldc2_w -4635546232843494425
      // 2ea: lload 2
      // 2eb: pop2
      // 2ec: pop2
      // 2ed: invokevirtual net/minecraft/class_339.method_46426 ()I
      // 2f0: aload 5
      // 2f2: ldc2_w -4638561860289977904
      // 2f5: lload 2
      // 2f6: pop2
      // 2f7: pop2
      // 2f8: invokevirtual net/minecraft/class_339.method_46427 ()I
      // 2fb: aload 5
      // 2fd: ldc2_w -4632515950504905476
      // 300: lload 2
      // 301: pop2
      // 302: pop2
      // 303: invokevirtual net/minecraft/class_339.method_25364 ()I
      // 306: iadd
      // 307: bipush 2
      // 308: bipush 1
      // 309: dup
      // 30a: pop2
      // 30b: iadd
      // 30c: ldc2_w -4632244476093364968
      // 30f: lload 2
      // 310: pop2
      // 311: pop2
      // 312: invokevirtual net/minecraft/class_4185$class_7840.method_46433 (II)Lnet/minecraft/class_4185$class_7840;
      // 315: ldc2_w -4635914133763500324
      // 318: lload 2
      // 319: pop2
      // 31a: pop2
      // 31b: invokevirtual net/minecraft/class_4185$class_7840.method_46431 ()Lnet/minecraft/class_4185;
      // 31e: ldc2_w -4637941628807092414
      // 321: lload 2
      // 322: pop2
      // 323: pop2
      // 324: putfield org/rusherhack/client/impl/Module_7A6F06.y Lnet/minecraft/class_4185;
      // 327: sipush 31907
      // 32a: ldc2_w 4999508817124622100
      // 32d: lload 2
      // 32e: lxor
      // 32f: pop2
      // 330: pop
      // 331: ldc_w "<enc:30760c5>"
      // 334: ldc2_w -4632336318560397324
      // 337: lload 2
      // 338: pop2
      // 339: pop2
      // 33a: checkcast java/lang/String
      // 33d: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.$ (Ljava/lang/String;)Ljava/lang/String;
      // 340: ldc2_w -4634713818517278423
      // 343: lload 2
      // 344: pop2
      // 345: pop2
      // 346: checkcast java/lang/String
      // 349: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 34c: aload 1
      // 34d: dup_x1
      // 34e: invokedynamic onPress (Lorg/rusherhack/client/impl/Module_7A6F06;)Lnet/minecraft/class_4185$class_4241; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Lnet/minecraft/class_4185;)V, org/rusherhack/client/impl/Module_7A6F06.lambda$onGuiButtonInit$1 (Lnet/minecraft/class_4185;)V, (Lnet/minecraft/class_4185;)V ]
      // 353: ldc2_w -4632853474029012568
      // 356: lload 2
      // 357: pop2
      // 358: pop2
      // 359: checkcast net/minecraft/class_4185$class_4241
      // 35c: checkcast net/minecraft/class_2561
      // 35f: invokestatic net/minecraft/class_4185.method_46430 (Lnet/minecraft/class_2561;Lnet/minecraft/class_4185$class_4241;)Lnet/minecraft/class_4185$class_7840;
      // 362: aload 1
      // 363: ldc2_w -4637941628807092414
      // 366: lload 2
      // 367: pop2
      // 368: pop2
      // 369: getfield org/rusherhack/client/impl/Module_7A6F06.y Lnet/minecraft/class_4185;
      // 36c: ldc2_w -4635081529846692915
      // 36f: lload 2
      // 370: pop2
      // 371: pop2
      // 372: invokevirtual net/minecraft/class_339.method_25368 ()I
      // 375: aload 1
      // 376: ldc2_w -4637941628807092414
      // 379: lload 2
      // 37a: pop2
      // 37b: pop2
      // 37c: getfield org/rusherhack/client/impl/Module_7A6F06.y Lnet/minecraft/class_4185;
      // 37f: ldc2_w -4632515950504905476
      // 382: lload 2
      // 383: pop2
      // 384: pop2
      // 385: invokevirtual net/minecraft/class_339.method_25364 ()I
      // 388: ldc2_w -4634894906938932431
      // 38b: lload 2
      // 38c: pop2
      // 38d: pop2
      // 38e: invokevirtual net/minecraft/class_4185$class_7840.method_46437 (II)Lnet/minecraft/class_4185$class_7840;
      // 391: aload 1
      // 392: ldc2_w -4637941628807092414
      // 395: lload 2
      // 396: pop2
      // 397: pop2
      // 398: getfield org/rusherhack/client/impl/Module_7A6F06.y Lnet/minecraft/class_4185;
      // 39b: ldc2_w -4635546232843494425
      // 39e: lload 2
      // 39f: pop2
      // 3a0: pop2
      // 3a1: invokevirtual net/minecraft/class_339.method_46426 ()I
      // 3a4: aload 1
      // 3a5: ldc2_w -4637941628807092414
      // 3a8: lload 2
      // 3a9: pop2
      // 3aa: pop2
      // 3ab: getfield org/rusherhack/client/impl/Module_7A6F06.y Lnet/minecraft/class_4185;
      // 3ae: ldc2_w -4638561860289977904
      // 3b1: lload 2
      // 3b2: pop2
      // 3b3: pop2
      // 3b4: invokevirtual net/minecraft/class_339.method_46427 ()I
      // 3b7: aload 1
      // 3b8: ldc2_w -4637941628807092414
      // 3bb: lload 2
      // 3bc: pop2
      // 3bd: pop2
      // 3be: getfield org/rusherhack/client/impl/Module_7A6F06.y Lnet/minecraft/class_4185;
      // 3c1: ldc2_w -4632515950504905476
      // 3c4: lload 2
      // 3c5: pop2
      // 3c6: pop2
      // 3c7: invokevirtual net/minecraft/class_339.method_25364 ()I
      // 3ca: iadd
      // 3cb: bipush 2
      // 3cc: bipush 1
      // 3cd: dup
      // 3ce: pop2
      // 3cf: iadd
      // 3d0: ldc2_w -4632244476093364968
      // 3d3: lload 2
      // 3d4: pop2
      // 3d5: pop2
      // 3d6: invokevirtual net/minecraft/class_4185$class_7840.method_46433 (II)Lnet/minecraft/class_4185$class_7840;
      // 3d9: ldc2_w -4635914133763500324
      // 3dc: lload 2
      // 3dd: pop2
      // 3de: pop2
      // 3df: invokevirtual net/minecraft/class_4185$class_7840.method_46431 ()Lnet/minecraft/class_4185;
      // 3e2: ldc2_w -4636361634514015548
      // 3e5: lload 2
      // 3e6: pop2
      // 3e7: pop2
      // 3e8: putfield org/rusherhack/client/impl/Module_7A6F06.ԧ Lnet/minecraft/class_4185;
      // 3eb: new org/rusherhack/client/impl/C_E8B4E7
      // 3ee: aload 1
      // 3ef: dup
      // 3f0: pop2
      // 3f1: dup
      // 3f2: aload 1
      // 3f3: dup_x2
      // 3f4: aload 1
      // 3f5: ldc2_w -4636361634514015548
      // 3f8: lload 2
      // 3f9: pop2
      // 3fa: pop2
      // 3fb: getfield org/rusherhack/client/impl/Module_7A6F06.ԧ Lnet/minecraft/class_4185;
      // 3fe: ldc2_w -4635546232843494425
      // 401: lload 2
      // 402: pop2
      // 403: pop2
      // 404: invokevirtual net/minecraft/class_339.method_46426 ()I
      // 407: aload 1
      // 408: ldc2_w -4636361634514015548
      // 40b: lload 2
      // 40c: pop2
      // 40d: pop2
      // 40e: getfield org/rusherhack/client/impl/Module_7A6F06.ԧ Lnet/minecraft/class_4185;
      // 411: ldc2_w -4638561860289977904
      // 414: lload 2
      // 415: pop2
      // 416: pop2
      // 417: invokevirtual net/minecraft/class_339.method_46427 ()I
      // 41a: aload 1
      // 41b: ldc2_w -4636361634514015548
      // 41e: lload 2
      // 41f: pop2
      // 420: pop2
      // 421: getfield org/rusherhack/client/impl/Module_7A6F06.ԧ Lnet/minecraft/class_4185;
      // 424: ldc2_w -4632515950504905476
      // 427: lload 2
      // 428: pop2
      // 429: pop2
      // 42a: invokevirtual net/minecraft/class_339.method_25364 ()I
      // 42d: iadd
      // 42e: bipush 2
      // 42f: bipush 1
      // 430: dup
      // 431: pop2
      // 432: iadd
      // 433: aload 1
      // 434: ldc2_w -4636361634514015548
      // 437: lload 2
      // 438: pop2
      // 439: pop2
      // 43a: getfield org/rusherhack/client/impl/Module_7A6F06.ԧ Lnet/minecraft/class_4185;
      // 43d: ldc2_w -4635081529846692915
      // 440: lload 2
      // 441: pop2
      // 442: pop2
      // 443: invokevirtual net/minecraft/class_339.method_25368 ()I
      // 446: aload 1
      // 447: ldc2_w -4636361634514015548
      // 44a: lload 2
      // 44b: pop2
      // 44c: pop2
      // 44d: getfield org/rusherhack/client/impl/Module_7A6F06.ԧ Lnet/minecraft/class_4185;
      // 450: ldc2_w -4632515950504905476
      // 453: lload 2
      // 454: pop2
      // 455: pop2
      // 456: invokevirtual net/minecraft/class_339.method_25364 ()I
      // 459: aload 1
      // 45a: dup
      // 45b: ldc2_w -4634496086236287344
      // 45e: lload 2
      // 45f: pop2
      // 460: pop2
      // 461: getfield org/rusherhack/client/impl/Module_7A6F06.ǒ Ljava/text/DecimalFormat;
      // 464: swap
      // 465: ldc2_w -4637606562528718238
      // 468: lload 2
      // 469: pop2
      // 46a: pop2
      // 46b: getfield org/rusherhack/client/impl/Module_7A6F06.Ē Lorg/rusherhack/core/setting/NumberSetting;
      // 46e: ldc2_w -4632153011781777843
      // 471: lload 2
      // 472: pop2
      // 473: pop2
      // 474: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 477: ldc2_w -4635413822183061415
      // 47a: lload 2
      // 47b: pop2
      // 47c: pop2
      // 47d: invokevirtual java/text/Format.format (Ljava/lang/Object;)Ljava/lang/String;
      // 480: sipush 3733
      // 483: ldc2_w 4161711627041180973
      // 486: lload 2
      // 487: lxor
      // 488: pop2
      // 489: pop
      // 48a: ldc_w "Delay: "
      // 48d: swap
      // 48e: ldc_w "s"
      // 491: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 496: ldc2_w -4634713818517278423
      // 499: lload 2
      // 49a: pop2
      // 49b: pop2
      // 49c: checkcast java/lang/String
      // 49f: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 4a2: aload 1
      // 4a3: ldc2_w -4637606562528718238
      // 4a6: lload 2
      // 4a7: pop2
      // 4a8: pop2
      // 4a9: getfield org/rusherhack/client/impl/Module_7A6F06.Ē Lorg/rusherhack/core/setting/NumberSetting;
      // 4ac: ldc2_w -4632153011781777843
      // 4af: lload 2
      // 4b0: pop2
      // 4b1: pop2
      // 4b2: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4b5: checkcast java/lang/Double
      // 4b8: ldc2_w -4636410633873363315
      // 4bb: lload 2
      // 4bc: pop2
      // 4bd: pop2
      // 4be: invokevirtual java/lang/Double.doubleValue ()D
      // 4c1: aload 1
      // 4c2: ldc2_w -4637606562528718238
      // 4c5: lload 2
      // 4c6: pop2
      // 4c7: pop2
      // 4c8: getfield org/rusherhack/client/impl/Module_7A6F06.Ē Lorg/rusherhack/core/setting/NumberSetting;
      // 4cb: ldc2_w -4638428985573893209
      // 4ce: lload 2
      // 4cf: pop2
      // 4d0: pop2
      // 4d1: invokevirtual org/rusherhack/core/setting/NumberSetting.getMaximum ()Ljava/lang/Number;
      // 4d4: checkcast java/lang/Double
      // 4d7: ldc2_w -4636410633873363315
      // 4da: lload 2
      // 4db: pop2
      // 4dc: pop2
      // 4dd: invokevirtual java/lang/Double.doubleValue ()D
      // 4e0: ddiv
      // 4e1: invokespecial org/rusherhack/client/impl/C_E8B4E7.<init> (Lorg/rusherhack/client/impl/Module_7A6F06;IIIILnet/minecraft/class_2561;D)V
      // 4e4: ldc2_w -4635242310113664290
      // 4e7: lload 2
      // 4e8: pop2
      // 4e9: pop2
      // 4ea: putfield org/rusherhack/client/impl/Module_7A6F06.Λ Lnet/minecraft/class_357;
      // 4ed: aload 7
      // 4ef: checkcast org/rusherhack/client/api/accessors/gui/IMixinScreen
      // 4f2: aload 1
      // 4f3: ldc2_w -4637941628807092414
      // 4f6: lload 2
      // 4f7: pop2
      // 4f8: pop2
      // 4f9: getfield org/rusherhack/client/impl/Module_7A6F06.y Lnet/minecraft/class_4185;
      // 4fc: ldc2_w -4635036159262086079
      // 4ff: lload 2
      // 500: pop2
      // 501: pop2
      // 502: checkcast net/minecraft/class_364
      // 505: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinScreen.invokeAddRenderableWidget (Lnet/minecraft/class_364;)Lnet/minecraft/class_364; 2
      // 50a: pop
      // 50b: aload 7
      // 50d: checkcast org/rusherhack/client/api/accessors/gui/IMixinScreen
      // 510: aload 1
      // 511: ldc2_w -4636361634514015548
      // 514: lload 2
      // 515: pop2
      // 516: pop2
      // 517: getfield org/rusherhack/client/impl/Module_7A6F06.ԧ Lnet/minecraft/class_4185;
      // 51a: ldc2_w -4635036159262086079
      // 51d: lload 2
      // 51e: pop2
      // 51f: pop2
      // 520: checkcast net/minecraft/class_364
      // 523: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinScreen.invokeAddRenderableWidget (Lnet/minecraft/class_364;)Lnet/minecraft/class_364; 2
      // 528: pop
      // 529: aload 7
      // 52b: checkcast org/rusherhack/client/api/accessors/gui/IMixinScreen
      // 52e: aload 1
      // 52f: ldc2_w -4635242310113664290
      // 532: lload 2
      // 533: pop2
      // 534: pop2
      // 535: getfield org/rusherhack/client/impl/Module_7A6F06.Λ Lnet/minecraft/class_357;
      // 538: ldc2_w -4635036159262086079
      // 53b: lload 2
      // 53c: pop2
      // 53d: pop2
      // 53e: checkcast net/minecraft/class_364
      // 541: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinScreen.invokeAddRenderableWidget (Lnet/minecraft/class_364;)Lnet/minecraft/class_364; 2
      // 546: pop
      // 547: return
   }

   @Subscribe
   private void Ŏ(EventScreen$Initialize param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_7A6F06.a J
      // 03: ldc2_w 127950258871543
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2344609560120308702
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: iload 4
      // 19: ifne 5d
      // 1c: aload 0
      // 1d: ldc2_w 2343447870745445581
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: invokevirtual org/rusherhack/client/api/events/client/screen/EventScreen.getScreen ()Lnet/minecraft/class_437;
      // 26: instanceof net/minecraft/class_419
      // 29: ifne 4a
      // 2c: goto 3c
      // 2f: ldc2_w 2343102826826812841
      // 32: lload 2
      // 33: pop2
      // 34: pop2
      // 35: checkcast net/minecraft/class_151
      // 38: invokestatic org/rusherhack/client/impl/Module_7A6F06.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b: athrow
      // 3c: return
      // 3d: ldc2_w 2343102826826812841
      // 40: lload 2
      // 41: pop2
      // 42: pop2
      // 43: checkcast net/minecraft/class_151
      // 46: invokestatic org/rusherhack/client/impl/Module_7A6F06.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 49: athrow
      // 4a: aload 1
      // 4b: ldc2_w 2343650438620920935
      // 4e: lload 2
      // 4f: pop2
      // 50: pop2
      // 51: invokestatic java/lang/System.currentTimeMillis ()J
      // 54: ldc2_w 2345995497913074832
      // 57: lload 2
      // 58: pop2
      // 59: pop2
      // 5a: putfield org/rusherhack/client/impl/Module_7A6F06.đ J
      // 5d: return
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 15367;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_7A6F06", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_7A6F06" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9725;
      if (g[var3] == null) {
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
         long var5 = f[var3];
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_7A6F06", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         g[var3] = var15;
      }

      return g[var3];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_7A6F06" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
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
               case 0 -> 17;
               case 1 -> 57;
               case 2 -> 60;
               case 3 -> 22;
               case 4 -> 52;
               case 5 -> 0;
               case 6 -> 43;
               case 7 -> 23;
               case 8 -> 24;
               case 9 -> 63;
               case 10 -> 21;
               case 11 -> 27;
               case 12 -> 18;
               case 13 -> 38;
               case 14 -> 16;
               case 15 -> 4;
               case 16 -> 20;
               case 17 -> 5;
               case 18 -> 47;
               case 19 -> 3;
               case 20 -> 53;
               case 21 -> 41;
               case 22 -> 54;
               case 23 -> 15;
               case 24 -> 59;
               case 25 -> 36;
               case 26 -> 31;
               case 27 -> 14;
               case 28 -> 1;
               case 29 -> 55;
               case 30 -> 61;
               case 31 -> 28;
               case 32 -> 8;
               case 33 -> 51;
               case 34 -> 9;
               case 35 -> 37;
               case 36 -> 11;
               case 37 -> 35;
               case 38 -> 40;
               case 39 -> 32;
               case 40 -> 42;
               case 41 -> 19;
               case 42 -> 25;
               case 43 -> 48;
               case 44 -> 7;
               case 45 -> 2;
               case 46 -> 33;
               case 47 -> 50;
               case 48 -> 34;
               case 49 -> 13;
               case 50 -> 56;
               case 51 -> 12;
               case 52 -> 10;
               case 53 -> 44;
               case 54 -> 62;
               case 55 -> 49;
               case 56 -> 29;
               case 57 -> 26;
               case 58 -> 39;
               case 59 -> 30;
               case 60 -> 45;
               case 61 -> 46;
               case 62 -> 6;
               default -> 58;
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

   private static void b() {
      j[0] = "\u0016\u0001LH\u0001*\u001d\u000e]\u0007|?\u000f\u0014_D";
      j[1] = long.class;
      k[1] = "java/lang/Long";
      j[2] = "i#+\u0000dku9)\\~\u007fe:bMzwc?8\u0000\u007fsv=b͒";
      j[3] = int.class;
      k[3] = "java/lang/Integer";
      j[4] = "dpZI-\u0018xjX\u00157\fhi\u0013\u00043\u0004nlII>\u001db,X\u0011:\u0003\u007fq\u0013\u00043\u0004nlII,\u000eygX\tq(}gS\u0013\f\u000eygX\t";
      j[5] = "f.s?\u0007Uf.dc\u000bZ|ed}\u000bO{\u00143\"]";
      j[6] = "C(&qRe_2$-HqO1o<LyI45qI}\\6oŪ";
      j[7] = "\u0014@k\b<X\u0014@|T0W\u000e\u000b|J0B\tz.\u0013`";
      j[8] = "61C]X-61T\u0001T\",zT\u001fT7+\u000b\u0001G\u0007";
      j[9] = "m\u0000\u0007Wj\fq\u001a\u0005\u000bp\u0018a\u0019N\u001at\u0010g\u001c\u0014Wq\u0014r\u001eN\u001cn\u001cl\u0006\u0013W\u007f\u0018o\u0017NΛ";
      j[10] = "Z[\u007f6.6Z[hj\"9@\u0010ht\",Ga?){j";
      j[11] = "aW`2N\u001faWwnB\u0010{\u001cwpB\u0005|m&)\u0015G";
      j[12] = "`=\u0010Jj<`=\u0007\u0016f3zv\u0007\bf&}\u0007PU?`*;\b\u0005t&QlVP6";
      j[13] = "1KAU\u000fo1KV\t\u0003`+\u0000V\u0017\u0003u,q\u0001JZ3{MY\u001a\u0011u\u0000\u0019\rOR";
      j[14] = void.class;
      k[14] = "java/lang/Void";
      j[15] = "p\ro\u0018\u0012Wl\u0017mD\bC|\u0014&U\u000fPzQ{S\u0014Vv\u0011o\u00183Gk\u000baX\u0007";
      j[16] = ")\u001b)s|\u0002\"\u00148<\u001d\f)\u001f<f";
      j[17] = "*\u0017O\b.\u001b6\rMT4\u000f&\u000e\u0006E0\u0007 \u000b\\\b=\u001e,K]R5\u00026KGD6\u000b&\u0011[\b\f\u0002$\u001cMT\u0015\u00005\u0010\\";
      j[18] = "L1Ej\\kG>T%!sT9]l";
      j[19] = "l\u0010\u007fX\u0014\u001fl\u0010h\u0004\u0018\u0010v[h\u001a\u0018\u0005q*:FMG";
      j[20] = "u=n\u001e\u001emi'lB\u0004yy$'S\u0000q\u007f!}\u001e\rhsa|D\u0005tiafR\u0006}y;z\u001e<t{6lB!}i<hW\t";
      j[21] = "\u0010D\n\u001abf\u000eL\u0010U\u0005g\u001fW\u001d\u000f#a";
      j[22] = "qhe9K\rqhreG\u0002k#r{G\u0017lR$%\u0013T";
      j[23] = "N7|cd#P?f,\u0006?W\"";
      j[24] = "\u0013J\u001c*]\u0017\u0018E\re7\u0014\fI\u0006.";
      j[25] = double.class;
      k[25] = "java/lang/Double";
      j[26] = boolean.class;
      k[26] = "java/lang/Boolean";
      j[27] = "\t(]1\n-\u00061_~`<\u0000 F1H\u001f\f;F1P";
      j[28] = "59+\\k^)#)\u0000qJ9 b\u0011uB?%8\\x[3e)\u0004|E.8b\u0011uB?%8\\jH(.)\u001c7n,.\"\u0006JH(.)\u001c=i/\" \u0016[^.?#\u001cj";
      j[29] = "]\u0003w\\FlA\u0019u\u0000\\xQ\u001a>\u0011[kW_c\u0017@m[\u001fw\\zl_\u0013u\u0000g|F\u0005y\u001cS";
      j[30] = "\u0012\u001cQJ)t\u0019\u0013@\u0005Im\u0015\u001fBY";
      j[31] = "p\u00016\bQ\u001dl\u001b4TK\t|\u0018\u007fEO\u0001z\u001d%\bB\u0018v]0E@\rl\u0000>TPFx\u00068\bj%v\u000b8Hp\u000bm\u00164H";
      j[32] = "L4,E,?L4;\u0019 0V\u007f;\u0007 %Q\u000ek]u";
      j[33] = "\u001b|\u0012\f.V\u001b|\u0005P\"Y\u00017\u0005N\"L\u0006FU\u0013s";
      j[34] = "\u0012yaG\u000f5\u0012yv\u001b\u0003:\b2v\u0005\u0003/\u000fC&\\U";
      j[35] = " ^?t\"'<D=(83,Gv9<;*B,t1\"&\u0002\u001f6?0.@+";
      j[36] = "k\boZ\u000b\u0015w\u0012m\u0006\u0011\u0001g\u0011&\u0017\u0016\u0012aT{\u0011\r\u0014m\u0014oZ;\u000fk\u0016m\u0015\u00173a\u000e|\u001d\u0017\u0007";
      j[37] = "\u0005D\u001e.\u0002\u000f\u000eK\u000fan\f\u0000I\r.B";
      j[38] = "\u0015>,s\fz\t$./\u0016n\u0019'e>\u0012f\u001f\"?s\u001f\u007f\u0013b-8\u001f{\u000f>.s\u0013`\u001e9'8PB\u0015(>1\u001bL\u001b8.:\u0011}\u0003";
      j[39] = "\u0004O-OM@\u0018U/\u0013WT\bVd\u0002S\\\u000eS>O^E\u0002\u0013,\u0004^A\u001eO/ORZ\u000fH&\u0004\u0011x\u0004Y?\rZ";
      j[40] = "\u0015D\u007f^\u001e\\<}cD\u001c\u0000&isGW\u0011!zu\u0002\n\u0017:|yB\u001e\\\u001dmdX\u0010\u001c)3";
      j[41] = "\u001a\u007fl\u0001`\u0004\u0006en]z\u0010\u0016f%L~\u0018\u0010c\u007f\u0001{\u001c\u0005a%ε";
      j[42] = "\u001f#[\u001er5\u001f#LB~:\u0005hL\\~/\u0002\u0019\u001e\u0002+";
      j[43] = "Yuha1\u000fEoj=+\u001bUl!,/\u0013Si{a\"\n_)j9&\u0014Bt!=&\u0014Rb}a\u0006\fSi{\u001d&\u0014Rb}\u001c \bSba";
      j[44] = "UMbk[*IW`7A>YT+&E6_QqkH/S\u0011c H+OM`kD0^Ji \u0007\u000bUXb)L>XS`\bF;OS`";
      j[45] = "_;O\u001fK^_;XCGQEpX]GDB\u0001\u000f\u0000\u0014";
      j[46] = "\\'u=\u0004\u0001\\'ba\b\u000eFlb\u007f\b\u001bA\u001d7 P";
      j[47] = "\u0010S)xa}\u0010S>$mr\n\u0018>:mg\ridg=&";
      j[48] = "\u000f\n[b\u0001\u007f\u0013\u0010Y>\u001bk\u0003\u0013\u0012/\u001fc\u0005\u0016Hb\u0012z\tVn9\u0000b\u0005\nt-\u0010a!(u";
      j[49] = "\u0014\u00119WR\u0003\u001f\u001e(\u0018.\u001a\u0010\u001e.T\u0010\n";
      j[50] = "Uv\rX\u0004J\u0015.\r\u0011cąitZ@\u0012U\u00114\u0002@[";
      j[51] = "L6\u001a:Yl\u001c4\u001a{gs\u001e!\u0011m\u000bAI`J4[\u0016I:\nw\u0006'\u0018c\u0015ig";
      j[52] = "Y\u0010j\u0010?|_N{\u000f\\Ҭ\"\u0014v\t?fNKp\u00016\u001c";
      j[53] = "7)][m0,zE\u0010\u0012q>rILUaWvQYxv&&[\u001bt\u000f7)][m0,zE\u0010\u0012";
      j[54] = "fK\u0007/C\u0015$EX$:\u0015uVZ:V'#\u0014\nb\u0005p$\u0011V#\u0003\u000f'UT!:\u0016#@\u00031[H`F\u0006]E\u0011)\u0016V3@\n$\u001b:`D\f\u007f\u0013]\"X\u001ev*[<Y\u0013bF\u0004:Q\u001a\u0018UG2\u0000\u000f%L\u0002a\u0000p)Q\u0004>\u0005@(KT::";
      j[55] = "3\u0002\u0013[x!c\u0000\u0013\u001aF>a\u0015\u0018\f*\f0WDP~[3\u0010\u0014\u0005vep\f\u001c\u0012Fkq\u0007\u0019\u001a8k~\u000b\u0012kw`5\u0013\u001e\r|$a\u000bx";
      j[56] = "!By;*O>\u00031~KD0O\u0018l1F0UC;pG#\n<84E!3";
      j[57] = ":kKk\u0016\n)=\\ql\u0002=-pg\b\u0010=QD>\u0011\u001f1iAsUUP";
      j[58] = "H\"\r(\n3O8\tvxx#$Sw\u0000&St\rm\u0017TOs\u000fh\n$\u001f-\u0015\u007fx";
      j[59] = "\u0003\u0014=\u001dBt\n@8Osw\u0002V1\u0010\u001fES\u0016aIs(\bQ,\u0016ByQN2w";
      j[60] = "kzk}Ny,a36<RSEE\rEswn|c\u0002h/%";
      j[61] = "DohhF\n\u0014mh)x\u0015\u0016xc?\u0014'A98eEpD}o6HN\u0007ag!xA\u0000:`gH@\u001ajdX";
      j[62] = "y]vT(~k\u0006i\u0014Fo\u0014\u000b?K>1d[aQ)Cx\\cT43(\u0002yCF";
      j[63] = "Ik7q6jB/ciPi\u0015,nl<[Dn20k\fB7uv1=\u0013njhP6\u001f+sjagF4m\u000ba7A*hmjs\u00152\u000e";
      j[64] = "+*\u0018{\u000316t\u0010k\u007f$4(\rx\u0016(\r&\rh\u0012N2.\nv\u0005\"m(\u0002\u007f\u007f";
      j[65] = "\u007fC8i%!u\u0010niIxlM{{5~j lo4us\\fx*h\u0010";
      j[66] = "\u001a\u0002\u0002aR\u001fKYI=*ȶ$\u000f\u0006pMICM\u001abDp";
      j[67] = "ai{o\"1j-/wD2=.\"r(\u0000ll~.}Wo9)%z-?;)dD";
      j[68] = "\r\"2\u0015i\u0007\u0016q*^\u0016T\n`1\u000b{f\u0004y&\u0002\u0016X\be1\u0016g\b\u0002'=o";
      j[69] = "^xWLy\u0019\u001e W\u0005\u001eՎbyUV._\u0018)WVo";
      j[70] = "\u0005\rFmH\u001eEUF$/ſ9\nC|\u0012\u0005_NK{R";
      j[71] = "OMH# DJVE.LO]P\u0019x }\n\u001dD'LF\u000bK\u0001m<\u0016UQ\u0016\u001f3K\u0001\u0010\u0015q6P\f\u001dy";
      j[72] = "?L9%\u001b1oN9d%.m[2rI\u001c<\u0019n/\u001bK:@)hDzk\u00196v%";
      j[73] = "r\u0006\u0000\u0002,!0\u001a\u0012\u000b\u0015(.\u0015\u0018\tB}pFEey}(\u0000\u000e\u0015)#2\u0017";
      j[74] = "@jTE6~_0NDT+E!@K(EHkXP5}M&\u001c\u001aT)\u0019<]P$yG&J\"";
      j[75] = "qgU.\u0015E-#\u001btiZ\u007f!i+\u0004P\u007f;X4iZqd_#QP\"2_O";
      j[76] = "Gf6\f\u0005XZ8>\u001cyYVg:\u000f>I?b&\u0001\u001a]S= \t\u0013'Gf6\f\u0005XZ8>\u001cy";
      j[77] = "E\u001d& d\u0018\u0005E&i\u0003˶y\u00124o`_I\u0013.?d`";
      j[78] = "\u0011\n^\u0017y\u0018\u0012QR\u0015\u0006\r\u0012\u0017L\u001dj?FS\u001cG<h@\u0012@\u00146V\u0003\u000eH\u0003\u0006\u0006\u001e\u0019A\u0005v\u0005E\u0015Cz";
      j[79] = "\\h3yxGO=3l\nWYj4do[Y}'m\nVZy$p{\u0006P;(\ti_Bq<xz\nBdN";
      j[80] = "{+!K!\rs-*J\u0018\by1(Nu s#\u0015@~\u0005r5&G|\u0004@.#Bu\u0015\u001f*/QqX$0.Btiz/3D)R`. A\u0018";
      j[81] = "g4\u001bPbIa`\u0017\u0019\u0019\\zd\u0019\u0007N\u000b#7Eke\u000f}2\u0006\u0010c[q{";
      j[82] = "&\u000f\u001a=7\u0006-KN%Q\u0005zHC =7+\n\u001f|n`-SX:0Q|\nG$QZpO^&`\u000b)P@G`[.NE!k\u001fzV#";
      j[83] = ">j\t\u0005*N9q\u0015\u0018SL$d\b\u001f>0rpY\u0018l\u0000sj\t\u001cS";
      j[84] = "\u0015\n k\f>KI&n`:\u001eM*5\f\bI\u000btb[_\u001f\u000f&8Q9\u0016[#j`";
      j[85] = "<K\u000b\u0014kA|\u0013\u000b]\fΪ\u0000\u0013\u0007U4]=\u000f\bZ~";
      j[86] = "I0T\fR\u0013\u0017sR\t>\u0017Bw^RR%\u00166\u0006\n>N\u0014g@\fAMPeB5\u000f\t\u0011h\u0001\u0005\u000e\u0013Al>";
      j[87] = "\u007fU?\u0006|4/W?GB+-B4Q.\u0019z\u0003o\brNzY/K#\u007f+\u00000UB";
      j[88] = "\u0016g&~L\u0017\u001c4p~ U\u0014ax{M/\u00134bwA\u0017\u0016y&= N\u0018g|\u007fL\u0011\u001eou\u0005";
      j[89] = "%\u001b\u0011\u0017\u000evu\u0019\u0011V0iw\f\u001a@\\[&NF\u001d\t\f \u0017\u0001ZQ=qN\u001eD0=aN\u0019\u0018\u0000<{\u001e\u001d'";
      j[90] = "=\fQ^aJ?[\u0005\r\u001bǶ\u0007\u000e\t\u0018fG6_P\u0007x&";
      j[91] = "^\u0011%f){T\u0006;{Ja^\u001c$\n 7N\u001e92%z\nTX";
      j[92] = "55P|fgv)XkV<g0\\u:\u000e6w\u0000-nYfw[j$)6)A}V7k>Qm&402S\u0012";
      j[93] = "iB_|b#bSYl_3~B[l#$ivWk#(uBA\u0017$pl\u0016Qz$yr\u0014:&$wp\u0012\n'>'t-";
      j[94] = "\u0005zM^Er\u000fmSC&n\u0001|v_VrhfQQEt\u00049WYL\u000e";
      j[95] = "W,=rj|\u0017t=;\rǞkperjfPo?hk";
      j[96] = "\u000fNLGHN_LL\u0006vQ]YG\u0010\u001ac\n\u0018\u001cJF4\nB\\\n\u0017\u0005[\u001bC\u0014v\u0005K\u001bDHF\u0004QK@w";
      j[97] = "7Ala@\u0019w\u0019l('ɳ\u000b\u0007in\u0018^l\u001ffk\u001a";
      j[98] = "<>\u0011t*\u0019?e\u001dvU\f?#\u0003~9>h`](oi.b\u0005\".\u0012(6\tkU\u00073-\u000ef%\u0004h!\f\u0019";
      j[99] = "\u0018\u00195\t\u0014r\u001aNaZnӓ\"\u001bmO\u0013\u007f\u0013J4P\r\u001e";
      j[100] = "L'\u0015#[bJs\u0019j wQw\u0017tw \b$J\u0018\\$V!\bcZpZh";
      j[101] = "\u0013J\u0014\u0013\u0005L\u001dX\raU\u0000WL\u001d\u0007B!LS\u001d$_\u0019IW\u000ba\u0007\u0011M\u000b\u0013\u0007C\u0019JKp";
      j[102] = "y;C1\u0007,)9Cp93+,HfU\u0001zn\u0014;\u0006V|7S|Xg-nLb9";
      j[103] = "T9G\u000b[\u000eGlG\u001e)\u0010Z,\u007f\u0012Y\u001eR-_{J\u0001Y-\u0001BGOF(:";
      j[104] = "\u000bloiW\u0001K4o 0Ű7oxdW@P-dv^";
      j[105] = "o\u0010|8$@.\u0012e:_]t\u001ejl\"Br~vc$LfCnk!I\u001fO|><\u0019/Nfn8&";
      j[106] = "N\u007fI\u0000r+D&P\u0014\u001dx\u0018:i\u0004gz\u0018 2S&{\u000b\u007fMPby\tF";
      j[107] = "\u0019lR\u000fNQY4RF)ĳ%1R\u0003Y[T\"\u0007\u0003L";
      j[108] = "|l/\tzV{w3\u0014\u0003IzQ&\u0018lLlaA\u0016bKbw-IdCk\r";
      j[109] = "nW\u001aN)R.\u000f\u001a\u0007NCRT\u001cQ)\u0011,\b\u0002Cu*o\u0006\u001dXuT3\u0018\u000f\u0004N";
      j[110] = "\u001aw0xn;Z/01\t2&v2b9}\\&0bx";
      j[111] = "v<gsQna1p3`7zA}0\nk} #s\fn";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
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
               var12 = D(1142156604093444L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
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
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(1142156604093444L, 0L);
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
               var23 = D(1142156604093444L, 0L);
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
         if (var8 != 250 && var8 != 'u' && var8 != 'y' && var8 != 229) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 228) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 212) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 250) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'u') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'y') {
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

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_7A6F06" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
