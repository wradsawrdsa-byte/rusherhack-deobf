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
import java.util.HashSet;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2248;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.setting.ItemListSetting;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_150758 extends ToggleableModule {
   private final Timer Ż;
   private final BooleanSetting ʙ;
   private final NumberSetting<Integer> r;
   private final BooleanSetting ȿ;
   public static final HashSet<class_2248> ț;
   private final ItemListSetting І;
   private boolean Ɂ;
   private final BindSetting ȳ;
   private final BooleanSetting Ί;
   private int Έ;
   private static final long a = C_D10D50.a(3808315936216443182L, -4677006412781218037L, MethodHandles.lookup().lookupClass()).a(175565771213992L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[140];
   private static final String[] g = new String[140];

   @Override
   public String getMetadata() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_150758.a J
      // 03: ldc2_w 67080400684927
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2338691570142014357
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 7e
      // 17: ldc2_w 2338973031729403032
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: getfield org/rusherhack/client/impl/Module_150758.ȿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 20: ldc2_w 2340074311699425858
      // 23: lload 1
      // 24: pop2
      // 25: pop2
      // 26: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 29: checkcast java/lang/Boolean
      // 2c: ldc2_w 2340830707171581590
      // 2f: lload 1
      // 30: pop2
      // 31: pop2
      // 32: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 35: ifeq 7d
      // 38: goto 48
      // 3b: ldc2_w 2340162691856674897
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: checkcast java/lang/Throwable
      // 44: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 47: athrow
      // 48: ldc2_w 2341854621013072796
      // 4b: lload 1
      // 4c: invokedynamic Q (JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_150758.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: bipush 1
      // 52: dup
      // 53: pop2
      // 54: bipush 3
      // 55: bipush 3
      // 56: ixor
      // 57: bipush 3
      // 58: bipush 1
      // 59: ishr
      // 5a: dup_x1
      // 5b: dup
      // 5c: pop2
      // 5d: ldc2_w 2340352805758098331
      // 60: lload 1
      // 61: invokedynamic ã (Ljava/lang/Object;ZZJJ)I bsm=org/rusherhack/client/impl/Module_150758.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: ldc2_w 2339912380516495481
      // 69: lload 1
      // 6a: pop2
      // 6b: pop2
      // 6c: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 6f: areturn
      // 70: ldc2_w 2340162691856674897
      // 73: lload 1
      // 74: pop2
      // 75: pop2
      // 76: checkcast java/lang/Throwable
      // 79: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 7c: athrow
      // 7d: aload 0
      // 7e: invokespecial org/rusherhack/client/api/feature/module/ToggleableModule.getMetadata ()Ljava/lang/String;
      // 81: areturn
   }

   @Subscribe
   private void Đ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_150758.a J
      // 003: ldc2_w 120790336423616
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 2433185191966459813
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.Ō ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w 2446995249033181810
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 020: ldc2_w 2436008811209725574
      // 023: lload 2
      // 024: pop2
      // 025: pop2
      // 026: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 029: ifnonnull 03a
      // 02c: return
      // 02d: ldc2_w 2433840766159761902
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: checkcast java/lang/Throwable
      // 036: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 039: athrow
      // 03a: aload 1
      // 03b: ldc2_w 2446865758742087379
      // 03e: lload 2
      // 03f: pop2
      // 040: pop2
      // 041: invokevirtual org/rusherhack/client/impl/Module_150758.ӛ ()Z
      // 044: iload 4
      // 046: ifne 098
      // 049: ifeq 100
      // 04c: goto 05c
      // 04f: ldc2_w 2433840766159761902
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: checkcast java/lang/Throwable
      // 058: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 05b: athrow
      // 05c: ldc2_w 2446995249033181810
      // 05f: lload 2
      // 060: pop2
      // 061: pop2
      // 062: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 065: checkcast org/rusherhack/client/api/accessors/client/IMixinMinecraft
      // 068: iload 4
      // 06a: ifne 0d6
      // 06d: goto 07d
      // 070: ldc2_w 2433840766159761902
      // 073: lload 2
      // 074: pop2
      // 075: pop2
      // 076: checkcast java/lang/Throwable
      // 079: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 07c: athrow
      // 07d: ldc2_w 2436109526156717227
      // 080: lload 2
      // 081: pop2
      // 082: pop2
      // 083: invokeinterface org/rusherhack/client/api/accessors/client/IMixinMinecraft.getRightClickDelay ()I 1
      // 088: goto 098
      // 08b: ldc2_w 2433840766159761902
      // 08e: lload 2
      // 08f: pop2
      // 090: pop2
      // 091: checkcast java/lang/Throwable
      // 094: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 097: athrow
      // 098: aload 1
      // 099: ldc2_w 2447125935332997412
      // 09c: lload 2
      // 09d: pop2
      // 09e: pop2
      // 09f: getfield org/rusherhack/client/impl/Module_150758.r Lorg/rusherhack/core/setting/NumberSetting;
      // 0a2: ldc2_w 2433859052987509757
      // 0a5: lload 2
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0ab: checkcast java/lang/Integer
      // 0ae: ldc2_w 2435874564367796091
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: invokevirtual java/lang/Integer.intValue ()I
      // 0b7: if_icmple 100
      // 0ba: ldc2_w 2446995249033181810
      // 0bd: lload 2
      // 0be: pop2
      // 0bf: pop2
      // 0c0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0c3: checkcast org/rusherhack/client/api/accessors/client/IMixinMinecraft
      // 0c6: goto 0d6
      // 0c9: ldc2_w 2433840766159761902
      // 0cc: lload 2
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: checkcast java/lang/Throwable
      // 0d2: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d5: athrow
      // 0d6: aload 1
      // 0d7: ldc2_w 2447125935332997412
      // 0da: lload 2
      // 0db: pop2
      // 0dc: pop2
      // 0dd: getfield org/rusherhack/client/impl/Module_150758.r Lorg/rusherhack/core/setting/NumberSetting;
      // 0e0: ldc2_w 2433859052987509757
      // 0e3: lload 2
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0e9: checkcast java/lang/Integer
      // 0ec: ldc2_w 2435874564367796091
      // 0ef: lload 2
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: invokevirtual java/lang/Integer.intValue ()I
      // 0f5: ldc2_w 2447020756317843989
      // 0f8: lload 2
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: invokeinterface org/rusherhack/client/api/accessors/client/IMixinMinecraft.setRightClickDelay (I)V 2
      // 100: return
   }

   static {
      b();
      long var0 = a ^ 74941185344846L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[10];
      int var7 = 0;
      String var6 = "[ØØüµ#_\t\u0002ÃF\u008fÛ<ù\u008d\u0010\u0098Þj¬næ#\u0007IMþÿ\rö<Ø\u0010'\u00ad\u008f¶.nÒ\u001a\u0082\naÈh\u00ad\u00119 \u008dh;²=\u001cçÔ\u0004$rÜc\u0099h:s§æ\u001b\u009c\u0084\u008f\u0091\u001b[Ã\b\u0007|<Ä\u0010T\u000b©koÊ½\u0016Þ2\u0015\u000bäf~\u000f\u0010\u0012]\u001di(h8çò$u\u0089÷-H»\u0018\u0003?\u0011\u0010 äqÒÚÆ\u000eÑj¸E:&ÎRA4\u008bSz\u0010\u0000\u008b8¾®2\u000f¯ \u0010ÐG«°\u001fÆ";
      int var8 = "[ØØüµ#_\t\u0002ÃF\u008fÛ<ù\u008d\u0010\u0098Þj¬næ#\u0007IMþÿ\rö<Ø\u0010'\u00ad\u008f¶.nÒ\u001a\u0082\naÈh\u00ad\u00119 \u008dh;²=\u001cçÔ\u0004$rÜc\u0099h:s§æ\u001b\u009c\u0084\u008f\u0091\u001b[Ã\b\u0007|<Ä\u0010T\u000b©koÊ½\u0016Þ2\u0015\u000bäf~\u000f\u0010\u0012]\u001di(h8çò$u\u0089÷-H»\u0018\u0003?\u0011\u0010 äqÒÚÆ\u000eÑj¸E:&ÎRA4\u008bSz\u0010\u0000\u008b8¾®2\u000f¯ \u0010ÐG«°\u001fÆ"
         .length();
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
                     b = var9;
                     c = new String[10];
                     ț = new HashSet<>();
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

                  var6 = "q`\u0092\u007f7~\u0003èÀ6ßAC\u0013ä\u001b(ôªPÌfúñ¨@uzÎ£Â\u00189¹#Ê\u008b&«µmê?\u0092\fÛÂÇæÊ\u008e_\u001dQ\u009b3©";
                  var8 = "q`\u0092\u007f7~\u0003èÀ6ßAC\u0013ä\u001b(ôªPÌfúñ¨@uzÎ£Â\u00189¹#Ê\u008b&«µmê?\u0092\fÛÂÇæÊ\u008e_\u001dQ\u009b3©".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private boolean ӛ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_150758.a J
      // 003: ldc2_w 12256943846289
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -3127040000290513029
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 011: istore 3
      // 012: aload 0
      // 013: astore 4
      // 015: ldc2_w -3124337294910157021
      // 018: lload 1
      // 019: pop2
      // 01a: pop2
      // 01b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01e: ldc2_w -3128931622808119126
      // 021: lload 1
      // 022: pop2
      // 023: pop2
      // 024: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 027: iload 3
      // 028: ifeq 060
      // 02b: ifnull 122
      // 02e: goto 03e
      // 031: ldc2_w -3127789839961701185
      // 034: lload 1
      // 035: pop2
      // 036: pop2
      // 037: checkcast java/lang/Throwable
      // 03a: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 03d: athrow
      // 03e: ldc2_w -3124337294910157021
      // 041: lload 1
      // 042: pop2
      // 043: pop2
      // 044: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 047: ldc2_w -3128931622808119126
      // 04a: lload 1
      // 04b: pop2
      // 04c: pop2
      // 04d: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 050: goto 060
      // 053: ldc2_w -3127789839961701185
      // 056: lload 1
      // 057: pop2
      // 058: pop2
      // 059: checkcast java/lang/Throwable
      // 05c: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 05f: athrow
      // 060: iload 3
      // 061: ifeq 0ab
      // 064: ldc2_w -3127580609308746503
      // 067: lload 1
      // 068: pop2
      // 069: pop2
      // 06a: invokevirtual net/minecraft/class_239.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 06d: ldc2_w -3129584974634885302
      // 070: lload 1
      // 071: pop2
      // 072: pop2
      // 073: getstatic net/minecraft/class_239$class_240.field_1332 Lnet/minecraft/class_239$class_240;
      // 076: if_acmpne 122
      // 079: goto 089
      // 07c: ldc2_w -3127789839961701185
      // 07f: lload 1
      // 080: pop2
      // 081: pop2
      // 082: checkcast java/lang/Throwable
      // 085: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 088: athrow
      // 089: ldc2_w -3124337294910157021
      // 08c: lload 1
      // 08d: pop2
      // 08e: pop2
      // 08f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 092: ldc2_w -3128931622808119126
      // 095: lload 1
      // 096: pop2
      // 097: pop2
      // 098: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 09b: goto 0ab
      // 09e: ldc2_w -3127789839961701185
      // 0a1: lload 1
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: checkcast java/lang/Throwable
      // 0a7: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0aa: athrow
      // 0ab: checkcast net/minecraft/class_3965
      // 0ae: astore 7
      // 0b0: ldc2_w -3123455770054498762
      // 0b3: lload 1
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: getstatic org/rusherhack/client/impl/Module_150758.ț Ljava/util/HashSet;
      // 0b9: ldc2_w -3124337294910157021
      // 0bc: lload 1
      // 0bd: pop2
      // 0be: pop2
      // 0bf: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0c2: ldc2_w -3128376244939669901
      // 0c5: lload 1
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 0cb: aload 7
      // 0cd: ldc2_w -3123351955205420809
      // 0d0: lload 1
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 0d6: ldc2_w -3126655599833802150
      // 0d9: lload 1
      // 0da: pop2
      // 0db: pop2
      // 0dc: checkcast net/minecraft/class_2338
      // 0df: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 0e2: ldc2_w -3125691013246029741
      // 0e5: lload 1
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 0eb: ldc2_w -3127081037642798351
      // 0ee: lload 1
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: invokevirtual java/util/HashSet.contains (Ljava/lang/Object;)Z
      // 0f4: iload 3
      // 0f5: ifeq 121
      // 0f8: ifeq 122
      // 0fb: goto 10b
      // 0fe: ldc2_w -3127789839961701185
      // 101: lload 1
      // 102: pop2
      // 103: pop2
      // 104: checkcast java/lang/Throwable
      // 107: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 10a: athrow
      // 10b: bipush 3
      // 10c: bipush 2
      // 10d: ishr
      // 10e: bipush 1
      // 10f: dup
      // 110: pop2
      // 111: goto 121
      // 114: ldc2_w -3127789839961701185
      // 117: lload 1
      // 118: pop2
      // 119: pop2
      // 11a: checkcast java/lang/Throwable
      // 11d: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 120: athrow
      // 121: ireturn
      // 122: ldc2_w -3127399256497387303
      // 125: lload 1
      // 126: pop2
      // 127: pop2
      // 128: invokestatic net/minecraft/class_1268.values ()[Lnet/minecraft/class_1268;
      // 12b: dup
      // 12c: astore 7
      // 12e: arraylength
      // 12f: istore 5
      // 131: bipush 5
      // 132: bipush 3
      // 133: ishr
      // 134: bipush 1
      // 135: dup
      // 136: pop2
      // 137: dup
      // 138: istore 6
      // 13a: iload 5
      // 13c: if_icmpge 26b
      // 13f: aload 7
      // 141: iload 6
      // 143: aaload
      // 144: astore 0
      // 145: ldc2_w -3124337294910157021
      // 148: lload 1
      // 149: pop2
      // 14a: pop2
      // 14b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 14e: ldc2_w -3125753343818832937
      // 151: lload 1
      // 152: pop2
      // 153: pop2
      // 154: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 157: aload 0
      // 158: ldc2_w -3125863425828796928
      // 15b: lload 1
      // 15c: pop2
      // 15d: pop2
      // 15e: checkcast net/minecraft/class_1268
      // 161: invokevirtual net/minecraft/class_1309.method_5998 (Lnet/minecraft/class_1268;)Lnet/minecraft/class_1799;
      // 164: ldc2_w -3126806084975621846
      // 167: lload 1
      // 168: pop2
      // 169: pop2
      // 16a: invokevirtual net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 16d: astore 0
      // 16e: aload 4
      // 170: ldc2_w -3126758508627763082
      // 173: lload 1
      // 174: pop2
      // 175: pop2
      // 176: getfield org/rusherhack/client/impl/Module_150758.ȿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 179: ldc2_w -3127843298138349908
      // 17c: lload 1
      // 17d: pop2
      // 17e: pop2
      // 17f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 182: checkcast java/lang/Boolean
      // 185: ldc2_w -3129303518222669192
      // 188: lload 1
      // 189: pop2
      // 18a: pop2
      // 18b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 18e: iload 3
      // 18f: ifeq 26f
      // 192: iload 3
      // 193: ifeq 1fc
      // 196: goto 1a6
      // 199: ldc2_w -3127789839961701185
      // 19c: lload 1
      // 19d: pop2
      // 19e: pop2
      // 19f: checkcast java/lang/Throwable
      // 1a2: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1a5: athrow
      // 1a6: ifeq 1f8
      // 1a9: goto 1b9
      // 1ac: ldc2_w -3127789839961701185
      // 1af: lload 1
      // 1b0: pop2
      // 1b1: pop2
      // 1b2: checkcast java/lang/Throwable
      // 1b5: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1b8: athrow
      // 1b9: aload 0
      // 1ba: instanceof net/minecraft/class_1779
      // 1bd: iload 3
      // 1be: ifeq 1fc
      // 1c1: goto 1d1
      // 1c4: ldc2_w -3127789839961701185
      // 1c7: lload 1
      // 1c8: pop2
      // 1c9: pop2
      // 1ca: checkcast java/lang/Throwable
      // 1cd: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1d0: athrow
      // 1d1: ifeq 1f8
      // 1d4: goto 1e4
      // 1d7: ldc2_w -3127789839961701185
      // 1da: lload 1
      // 1db: pop2
      // 1dc: pop2
      // 1dd: checkcast java/lang/Throwable
      // 1e0: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1e3: athrow
      // 1e4: bipush 4
      // 1e5: bipush 5
      // 1e6: ixor
      // 1e7: dup
      // 1e8: dup
      // 1e9: pop2
      // 1ea: ireturn
      // 1eb: ldc2_w -3127789839961701185
      // 1ee: lload 1
      // 1ef: pop2
      // 1f0: pop2
      // 1f1: checkcast java/lang/Throwable
      // 1f4: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1f7: athrow
      // 1f8: aload 0
      // 1f9: instanceof net/minecraft/class_1747
      // 1fc: iload 3
      // 1fd: ifeq 268
      // 200: ifne 263
      // 203: goto 213
      // 206: ldc2_w -3127789839961701185
      // 209: lload 1
      // 20a: pop2
      // 20b: pop2
      // 20c: checkcast java/lang/Throwable
      // 20f: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 212: athrow
      // 213: aload 4
      // 215: ldc2_w -3125507383476243360
      // 218: lload 1
      // 219: pop2
      // 21a: pop2
      // 21b: getfield org/rusherhack/client/impl/Module_150758.І Lorg/rusherhack/client/api/setting/ItemListSetting;
      // 21e: aload 0
      // 21f: ldc2_w -3129058052452901870
      // 222: lload 1
      // 223: pop2
      // 224: pop2
      // 225: invokevirtual org/rusherhack/core/setting/ListSetting.contains (Ljava/lang/Object;)Z
      // 228: iload 3
      // 229: ifeq 268
      // 22c: goto 23c
      // 22f: ldc2_w -3127789839961701185
      // 232: lload 1
      // 233: pop2
      // 234: pop2
      // 235: checkcast java/lang/Throwable
      // 238: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 23b: athrow
      // 23c: ifeq 263
      // 23f: goto 24f
      // 242: ldc2_w -3127789839961701185
      // 245: lload 1
      // 246: pop2
      // 247: pop2
      // 248: checkcast java/lang/Throwable
      // 24b: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 24e: athrow
      // 24f: bipush 2
      // 250: bipush 3
      // 251: ixor
      // 252: dup
      // 253: dup
      // 254: pop2
      // 255: ireturn
      // 256: ldc2_w -3127789839961701185
      // 259: lload 1
      // 25a: pop2
      // 25b: pop2
      // 25c: checkcast java/lang/Throwable
      // 25f: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 262: athrow
      // 263: iinc 6 1
      // 266: iload 6
      // 268: goto 13a
      // 26b: bipush 0
      // 26c: bipush 1
      // 26d: dup
      // 26e: pop2
      // 26f: ireturn
   }

   @Subscribe
   private void Ƿ(EventPlayerUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_150758.a J
      // 003: ldc2_w 114143442190342
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 2814161828457016556
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 011: istore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 6
      // 018: ldc2_w 2813880355119174625
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_150758.ȿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w 2810465942985469243
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w 2811679872465689071
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: iload 4
      // 038: ifeq 061
      // 03b: ifne 04f
      // 03e: goto 04e
      // 041: ldc2_w 2810447668094580520
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast java/lang/Throwable
      // 04a: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 04d: athrow
      // 04e: return
      // 04f: ldc2_w 2812122537913244901
      // 052: lload 2
      // 053: invokedynamic Q (JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_150758.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: ldc2_w 2813369195798450218
      // 05b: lload 2
      // 05c: invokedynamic ã (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_150758.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: dup
      // 062: istore 7
      // 064: iload 4
      // 066: ifeq 19c
      // 069: bipush -1
      // 06a: bipush 1
      // 06b: dup
      // 06c: pop2
      // 06d: if_icmpne 17a
      // 070: goto 080
      // 073: ldc2_w 2810447668094580520
      // 076: lload 2
      // 077: pop2
      // 078: pop2
      // 079: checkcast java/lang/Throwable
      // 07c: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 07f: athrow
      // 080: aload 6
      // 082: ldc2_w 2813516836687609669
      // 085: lload 2
      // 086: pop2
      // 087: pop2
      // 088: getfield org/rusherhack/client/impl/Module_150758.ȳ Lorg/rusherhack/client/api/setting/BindSetting;
      // 08b: ldc2_w 2810465942985469243
      // 08e: lload 2
      // 08f: pop2
      // 090: pop2
      // 091: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 094: checkcast org/rusherhack/core/bind/key/IKey
      // 097: ldc2_w 2810589524562695783
      // 09a: lload 2
      // 09b: pop2
      // 09c: pop2
      // 09d: invokeinterface org/rusherhack/core/bind/key/IKey.isKeyDown ()Z 1
      // 0a2: iload 4
      // 0a4: ifeq 12d
      // 0a7: goto 0b7
      // 0aa: ldc2_w 2810447668094580520
      // 0ad: lload 2
      // 0ae: pop2
      // 0af: pop2
      // 0b0: checkcast java/lang/Throwable
      // 0b3: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b6: athrow
      // 0b7: ifeq 112
      // 0ba: goto 0ca
      // 0bd: ldc2_w 2810447668094580520
      // 0c0: lload 2
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: checkcast java/lang/Throwable
      // 0c6: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0c9: athrow
      // 0ca: aload 6
      // 0cc: ldc2_w 2812979613621838756
      // 0cf: lload 2
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: getfield org/rusherhack/client/impl/Module_150758.Ί Lorg/rusherhack/core/setting/BooleanSetting;
      // 0d5: ldc2_w 2810465942985469243
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0de: checkcast java/lang/Boolean
      // 0e1: ldc2_w 2811679872465689071
      // 0e4: lload 2
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0ea: iload 4
      // 0ec: ifeq 12d
      // 0ef: goto 0ff
      // 0f2: ldc2_w 2810447668094580520
      // 0f5: lload 2
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: checkcast java/lang/Throwable
      // 0fb: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0fe: athrow
      // 0ff: ifeq 179
      // 102: goto 112
      // 105: ldc2_w 2810447668094580520
      // 108: lload 2
      // 109: pop2
      // 10a: pop2
      // 10b: checkcast java/lang/Throwable
      // 10e: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 111: athrow
      // 112: aload 6
      // 114: ldc2_w 2811791904441816389
      // 117: lload 2
      // 118: pop2
      // 119: pop2
      // 11a: getfield org/rusherhack/client/impl/Module_150758.Ɂ Z
      // 11d: goto 12d
      // 120: ldc2_w 2810447668094580520
      // 123: lload 2
      // 124: pop2
      // 125: pop2
      // 126: checkcast java/lang/Throwable
      // 129: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 12c: athrow
      // 12d: iload 4
      // 12f: ifeq 158
      // 132: ifeq 179
      // 135: goto 145
      // 138: ldc2_w 2810447668094580520
      // 13b: lload 2
      // 13c: pop2
      // 13d: pop2
      // 13e: checkcast java/lang/Throwable
      // 141: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 144: athrow
      // 145: bipush 5
      // 146: bipush 3
      // 147: ishr
      // 148: goto 158
      // 14b: ldc2_w 2810447668094580520
      // 14e: lload 2
      // 14f: pop2
      // 150: pop2
      // 151: checkcast java/lang/Throwable
      // 154: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 157: athrow
      // 158: aload 6
      // 15a: dup_x1
      // 15b: ldc2_w 2814497981058605595
      // 15e: lload 2
      // 15f: pop2
      // 160: pop2
      // 161: getfield org/rusherhack/client/impl/Module_150758.Έ I
      // 164: ldc2_w 2811254465496437794
      // 167: lload 2
      // 168: pop2
      // 169: pop2
      // 16a: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 16d: bipush 1
      // 16e: dup
      // 16f: pop2
      // 170: ldc2_w 2811791904441816389
      // 173: lload 2
      // 174: pop2
      // 175: pop2
      // 176: putfield org/rusherhack/client/impl/Module_150758.Ɂ Z
      // 179: return
      // 17a: aload 6
      // 17c: ldc2_w 2813516836687609669
      // 17f: lload 2
      // 180: pop2
      // 181: pop2
      // 182: getfield org/rusherhack/client/impl/Module_150758.ȳ Lorg/rusherhack/client/api/setting/BindSetting;
      // 185: ldc2_w 2810465942985469243
      // 188: lload 2
      // 189: pop2
      // 18a: pop2
      // 18b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 18e: checkcast org/rusherhack/core/bind/key/IKey
      // 191: ldc2_w 2810589524562695783
      // 194: lload 2
      // 195: pop2
      // 196: pop2
      // 197: invokeinterface org/rusherhack/core/bind/key/IKey.isKeyDown ()Z 1
      // 19c: iload 4
      // 19e: ifeq 1f0
      // 1a1: ifeq 1ef
      // 1a4: goto 1b4
      // 1a7: ldc2_w 2810447668094580520
      // 1aa: lload 2
      // 1ab: pop2
      // 1ac: pop2
      // 1ad: checkcast java/lang/Throwable
      // 1b0: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1b3: athrow
      // 1b4: ldc2_w 2824728099268852916
      // 1b7: lload 2
      // 1b8: pop2
      // 1b9: pop2
      // 1ba: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1bd: ldc2_w 2814003492179121130
      // 1c0: lload 2
      // 1c1: pop2
      // 1c2: pop2
      // 1c3: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 1c6: ifnonnull 1ef
      // 1c9: goto 1d9
      // 1cc: ldc2_w 2810447668094580520
      // 1cf: lload 2
      // 1d0: pop2
      // 1d1: pop2
      // 1d2: checkcast java/lang/Throwable
      // 1d5: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1d8: athrow
      // 1d9: bipush 3
      // 1da: bipush 5
      // 1db: iand
      // 1dc: dup
      // 1dd: dup
      // 1de: pop2
      // 1df: goto 1f3
      // 1e2: ldc2_w 2810447668094580520
      // 1e5: lload 2
      // 1e6: pop2
      // 1e7: pop2
      // 1e8: checkcast java/lang/Throwable
      // 1eb: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1ee: athrow
      // 1ef: bipush 0
      // 1f0: bipush 1
      // 1f1: dup
      // 1f2: pop2
      // 1f3: istore 0
      // 1f4: ldc2_w 2824728099268852916
      // 1f7: lload 2
      // 1f8: pop2
      // 1f9: pop2
      // 1fa: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1fd: ldc2_w 2812633279493804096
      // 200: lload 2
      // 201: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_150758.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: ldc2_w 2824095038126131894
      // 209: lload 2
      // 20a: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_150758.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20f: ldc2_w 2813683908609342141
      // 212: lload 2
      // 213: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_150758.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: instanceof net/minecraft/class_1779
      // 21b: istore 5
      // 21d: ldc2_w 2824728099268852916
      // 220: lload 2
      // 221: pop2
      // 222: pop2
      // 223: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 226: ldc2_w 2824281029042880771
      // 229: lload 2
      // 22a: pop2
      // 22b: pop2
      // 22c: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 22f: ldc2_w 2824237565091435919
      // 232: lload 2
      // 233: pop2
      // 234: pop2
      // 235: getfield net/minecraft/class_315.field_1904 Lnet/minecraft/class_304;
      // 238: ldc2_w 2812360605147169136
      // 23b: lload 2
      // 23c: pop2
      // 23d: pop2
      // 23e: invokevirtual net/minecraft/class_304.method_1434 ()Z
      // 241: iload 4
      // 243: ifeq 296
      // 246: ifne 282
      // 249: goto 259
      // 24c: ldc2_w 2810447668094580520
      // 24f: lload 2
      // 250: pop2
      // 251: pop2
      // 252: checkcast java/lang/Throwable
      // 255: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 258: athrow
      // 259: iload 0
      // 25a: iload 4
      // 25c: ifeq 29a
      // 25f: goto 26f
      // 262: ldc2_w 2810447668094580520
      // 265: lload 2
      // 266: pop2
      // 267: pop2
      // 268: checkcast java/lang/Throwable
      // 26b: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 26e: athrow
      // 26f: ifeq 299
      // 272: goto 282
      // 275: ldc2_w 2810447668094580520
      // 278: lload 2
      // 279: pop2
      // 27a: pop2
      // 27b: checkcast java/lang/Throwable
      // 27e: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 281: athrow
      // 282: bipush 1
      // 283: dup
      // 284: dup
      // 285: pop2
      // 286: goto 296
      // 289: ldc2_w 2810447668094580520
      // 28c: lload 2
      // 28d: pop2
      // 28e: pop2
      // 28f: checkcast java/lang/Throwable
      // 292: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 295: athrow
      // 296: goto 29d
      // 299: bipush 0
      // 29a: bipush 1
      // 29b: dup
      // 29c: pop2
      // 29d: istore 8
      // 29f: iload 0
      // 2a0: iload 4
      // 2a2: ifeq 375
      // 2a5: ifeq 355
      // 2a8: goto 2b8
      // 2ab: ldc2_w 2810447668094580520
      // 2ae: lload 2
      // 2af: pop2
      // 2b0: pop2
      // 2b1: checkcast java/lang/Throwable
      // 2b4: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2b7: athrow
      // 2b8: iload 5
      // 2ba: iload 4
      // 2bc: ifeq 375
      // 2bf: goto 2cf
      // 2c2: ldc2_w 2810447668094580520
      // 2c5: lload 2
      // 2c6: pop2
      // 2c7: pop2
      // 2c8: checkcast java/lang/Throwable
      // 2cb: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2ce: athrow
      // 2cf: ifne 355
      // 2d2: goto 2e2
      // 2d5: ldc2_w 2810447668094580520
      // 2d8: lload 2
      // 2d9: pop2
      // 2da: pop2
      // 2db: checkcast java/lang/Throwable
      // 2de: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2e1: athrow
      // 2e2: aload 6
      // 2e4: ldc2_w 2811791904441816389
      // 2e7: lload 2
      // 2e8: pop2
      // 2e9: pop2
      // 2ea: getfield org/rusherhack/client/impl/Module_150758.Ɂ Z
      // 2ed: iload 4
      // 2ef: ifeq 33b
      // 2f2: goto 302
      // 2f5: ldc2_w 2810447668094580520
      // 2f8: lload 2
      // 2f9: pop2
      // 2fa: pop2
      // 2fb: checkcast java/lang/Throwable
      // 2fe: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 301: athrow
      // 302: ifne 339
      // 305: goto 315
      // 308: ldc2_w 2810447668094580520
      // 30b: lload 2
      // 30c: pop2
      // 30d: pop2
      // 30e: checkcast java/lang/Throwable
      // 311: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 314: athrow
      // 315: aload 6
      // 317: ldc2_w 2814208984758136822
      // 31a: lload 2
      // 31b: pop2
      // 31c: pop2
      // 31d: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 320: ldc2_w 2814497981058605595
      // 323: lload 2
      // 324: pop2
      // 325: pop2
      // 326: putfield org/rusherhack/client/impl/Module_150758.Έ I
      // 329: goto 339
      // 32c: ldc2_w 2810447668094580520
      // 32f: lload 2
      // 330: pop2
      // 331: pop2
      // 332: checkcast java/lang/Throwable
      // 335: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 338: athrow
      // 339: iload 7
      // 33b: ldc2_w 2811254465496437794
      // 33e: lload 2
      // 33f: pop2
      // 340: pop2
      // 341: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 344: aload 6
      // 346: bipush 4
      // 347: bipush 5
      // 348: ixor
      // 349: dup
      // 34a: dup
      // 34b: pop2
      // 34c: ldc2_w 2811791904441816389
      // 34f: lload 2
      // 350: pop2
      // 351: pop2
      // 352: putfield org/rusherhack/client/impl/Module_150758.Ɂ Z
      // 355: aload 6
      // 357: ldc2_w 2810297657474429810
      // 35a: lload 2
      // 35b: pop2
      // 35c: pop2
      // 35d: getfield org/rusherhack/client/impl/Module_150758.ʙ Lorg/rusherhack/core/setting/BooleanSetting;
      // 360: ldc2_w 2810465942985469243
      // 363: lload 2
      // 364: pop2
      // 365: pop2
      // 366: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 369: checkcast java/lang/Boolean
      // 36c: ldc2_w 2811679872465689071
      // 36f: lload 2
      // 370: pop2
      // 371: pop2
      // 372: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 375: iload 4
      // 377: ifeq 437
      // 37a: ifeq 436
      // 37d: goto 38d
      // 380: ldc2_w 2810447668094580520
      // 383: lload 2
      // 384: pop2
      // 385: pop2
      // 386: checkcast java/lang/Throwable
      // 389: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 38c: athrow
      // 38d: iload 5
      // 38f: iload 4
      // 391: ifeq 401
      // 394: goto 3a4
      // 397: ldc2_w 2810447668094580520
      // 39a: lload 2
      // 39b: pop2
      // 39c: pop2
      // 39d: checkcast java/lang/Throwable
      // 3a0: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3a3: athrow
      // 3a4: ifne 3ff
      // 3a7: goto 3b7
      // 3aa: ldc2_w 2810447668094580520
      // 3ad: lload 2
      // 3ae: pop2
      // 3af: pop2
      // 3b0: checkcast java/lang/Throwable
      // 3b3: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3b6: athrow
      // 3b7: aload 6
      // 3b9: ldc2_w 2812979613621838756
      // 3bc: lload 2
      // 3bd: pop2
      // 3be: pop2
      // 3bf: getfield org/rusherhack/client/impl/Module_150758.Ί Lorg/rusherhack/core/setting/BooleanSetting;
      // 3c2: ldc2_w 2810465942985469243
      // 3c5: lload 2
      // 3c6: pop2
      // 3c7: pop2
      // 3c8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3cb: checkcast java/lang/Boolean
      // 3ce: ldc2_w 2811679872465689071
      // 3d1: lload 2
      // 3d2: pop2
      // 3d3: pop2
      // 3d4: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3d7: iload 4
      // 3d9: ifeq 437
      // 3dc: goto 3ec
      // 3df: ldc2_w 2810447668094580520
      // 3e2: lload 2
      // 3e3: pop2
      // 3e4: pop2
      // 3e5: checkcast java/lang/Throwable
      // 3e8: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3eb: athrow
      // 3ec: ifeq 436
      // 3ef: goto 3ff
      // 3f2: ldc2_w 2810447668094580520
      // 3f5: lload 2
      // 3f6: pop2
      // 3f7: pop2
      // 3f8: checkcast java/lang/Throwable
      // 3fb: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3fe: athrow
      // 3ff: iload 8
      // 401: iload 4
      // 403: ifeq 437
      // 406: ifeq 436
      // 409: goto 419
      // 40c: ldc2_w 2810447668094580520
      // 40f: lload 2
      // 410: pop2
      // 411: pop2
      // 412: checkcast java/lang/Throwable
      // 415: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 418: athrow
      // 419: aload 1
      // 41a: ldc_w 90.0
      // 41d: ldc2_w 2814630519003016166
      // 420: lload 2
      // 421: pop2
      // 422: pop2
      // 423: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.setPitch (F)V
      // 426: goto 436
      // 429: ldc2_w 2810447668094580520
      // 42c: lload 2
      // 42d: pop2
      // 42e: pop2
      // 42f: checkcast java/lang/Throwable
      // 432: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 435: athrow
      // 436: iload 0
      // 437: iload 4
      // 439: ifeq 579
      // 43c: ifeq 578
      // 43f: goto 44f
      // 442: ldc2_w 2810447668094580520
      // 445: lload 2
      // 446: pop2
      // 447: pop2
      // 448: checkcast java/lang/Throwable
      // 44b: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 44e: athrow
      // 44f: iload 5
      // 451: iload 4
      // 453: ifeq 505
      // 456: goto 466
      // 459: ldc2_w 2810447668094580520
      // 45c: lload 2
      // 45d: pop2
      // 45e: pop2
      // 45f: checkcast java/lang/Throwable
      // 462: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 465: athrow
      // 466: ifne 4c1
      // 469: goto 479
      // 46c: ldc2_w 2810447668094580520
      // 46f: lload 2
      // 470: pop2
      // 471: pop2
      // 472: checkcast java/lang/Throwable
      // 475: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 478: athrow
      // 479: aload 6
      // 47b: ldc2_w 2812979613621838756
      // 47e: lload 2
      // 47f: pop2
      // 480: pop2
      // 481: getfield org/rusherhack/client/impl/Module_150758.Ί Lorg/rusherhack/core/setting/BooleanSetting;
      // 484: ldc2_w 2810465942985469243
      // 487: lload 2
      // 488: pop2
      // 489: pop2
      // 48a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 48d: checkcast java/lang/Boolean
      // 490: ldc2_w 2811679872465689071
      // 493: lload 2
      // 494: pop2
      // 495: pop2
      // 496: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 499: iload 4
      // 49b: ifeq 579
      // 49e: goto 4ae
      // 4a1: ldc2_w 2810447668094580520
      // 4a4: lload 2
      // 4a5: pop2
      // 4a6: pop2
      // 4a7: checkcast java/lang/Throwable
      // 4aa: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4ad: athrow
      // 4ae: ifeq 578
      // 4b1: goto 4c1
      // 4b4: ldc2_w 2810447668094580520
      // 4b7: lload 2
      // 4b8: pop2
      // 4b9: pop2
      // 4ba: checkcast java/lang/Throwable
      // 4bd: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4c0: athrow
      // 4c1: aload 6
      // 4c3: dup
      // 4c4: ldc2_w 2811165767394333197
      // 4c7: lload 2
      // 4c8: pop2
      // 4c9: pop2
      // 4ca: getfield org/rusherhack/client/impl/Module_150758.Ż Lorg/rusherhack/core/utils/Timer;
      // 4cd: swap
      // 4ce: ldc2_w 2824876376679530466
      // 4d1: lload 2
      // 4d2: pop2
      // 4d3: pop2
      // 4d4: getfield org/rusherhack/client/impl/Module_150758.r Lorg/rusherhack/core/setting/NumberSetting;
      // 4d7: ldc2_w 2810465942985469243
      // 4da: lload 2
      // 4db: pop2
      // 4dc: pop2
      // 4dd: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4e0: checkcast java/lang/Integer
      // 4e3: ldc2_w 2813620607466750397
      // 4e6: lload 2
      // 4e7: pop2
      // 4e8: pop2
      // 4e9: invokevirtual java/lang/Integer.intValue ()I
      // 4ec: ldc2_w 2812481989065400772
      // 4ef: lload 2
      // 4f0: pop2
      // 4f1: pop2
      // 4f2: invokevirtual org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 4f5: goto 505
      // 4f8: ldc2_w 2810447668094580520
      // 4fb: lload 2
      // 4fc: pop2
      // 4fd: pop2
      // 4fe: checkcast java/lang/Throwable
      // 501: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 504: athrow
      // 505: iload 4
      // 507: ifeq 579
      // 50a: ifeq 578
      // 50d: goto 51d
      // 510: ldc2_w 2810447668094580520
      // 513: lload 2
      // 514: pop2
      // 515: pop2
      // 516: checkcast java/lang/Throwable
      // 519: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 51c: athrow
      // 51d: ldc2_w 2824728099268852916
      // 520: lload 2
      // 521: pop2
      // 522: pop2
      // 523: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 526: ldc2_w 2810878002241506301
      // 529: lload 2
      // 52a: pop2
      // 52b: pop2
      // 52c: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 52f: ldc2_w 2824728099268852916
      // 532: lload 2
      // 533: pop2
      // 534: pop2
      // 535: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 538: ldc2_w 2812633279493804096
      // 53b: lload 2
      // 53c: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_150758.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 541: ldc2_w 2812890804026678996
      // 544: lload 2
      // 545: pop2
      // 546: pop2
      // 547: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 54a: ldc2_w 2811815476818769284
      // 54d: lload 2
      // 54e: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1269; bsm=org/rusherhack/client/impl/Module_150758.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 553: aload 6
      // 555: ldc2_w 2811165767394333197
      // 558: lload 2
      // 559: pop2
      // 55a: pop2
      // 55b: getfield org/rusherhack/client/impl/Module_150758.Ż Lorg/rusherhack/core/utils/Timer;
      // 55e: ldc2_w 2814078663814520337
      // 561: lload 2
      // 562: pop2
      // 563: pop2
      // 564: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 567: pop
      // 568: goto 578
      // 56b: ldc2_w 2810447668094580520
      // 56e: lload 2
      // 56f: pop2
      // 570: pop2
      // 571: checkcast java/lang/Throwable
      // 574: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 577: athrow
      // 578: iload 0
      // 579: iload 4
      // 57b: ifeq 5f4
      // 57e: ifeq 5d9
      // 581: goto 591
      // 584: ldc2_w 2810447668094580520
      // 587: lload 2
      // 588: pop2
      // 589: pop2
      // 58a: checkcast java/lang/Throwable
      // 58d: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 590: athrow
      // 591: aload 6
      // 593: ldc2_w 2812979613621838756
      // 596: lload 2
      // 597: pop2
      // 598: pop2
      // 599: getfield org/rusherhack/client/impl/Module_150758.Ί Lorg/rusherhack/core/setting/BooleanSetting;
      // 59c: ldc2_w 2810465942985469243
      // 59f: lload 2
      // 5a0: pop2
      // 5a1: pop2
      // 5a2: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 5a5: checkcast java/lang/Boolean
      // 5a8: ldc2_w 2811679872465689071
      // 5ab: lload 2
      // 5ac: pop2
      // 5ad: pop2
      // 5ae: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 5b1: iload 4
      // 5b3: ifeq 5f4
      // 5b6: goto 5c6
      // 5b9: ldc2_w 2810447668094580520
      // 5bc: lload 2
      // 5bd: pop2
      // 5be: pop2
      // 5bf: checkcast java/lang/Throwable
      // 5c2: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5c5: athrow
      // 5c6: ifeq 640
      // 5c9: goto 5d9
      // 5cc: ldc2_w 2810447668094580520
      // 5cf: lload 2
      // 5d0: pop2
      // 5d1: pop2
      // 5d2: checkcast java/lang/Throwable
      // 5d5: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5d8: athrow
      // 5d9: aload 6
      // 5db: ldc2_w 2811791904441816389
      // 5de: lload 2
      // 5df: pop2
      // 5e0: pop2
      // 5e1: getfield org/rusherhack/client/impl/Module_150758.Ɂ Z
      // 5e4: goto 5f4
      // 5e7: ldc2_w 2810447668094580520
      // 5ea: lload 2
      // 5eb: pop2
      // 5ec: pop2
      // 5ed: checkcast java/lang/Throwable
      // 5f0: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5f3: athrow
      // 5f4: iload 4
      // 5f6: ifeq 61f
      // 5f9: ifeq 640
      // 5fc: goto 60c
      // 5ff: ldc2_w 2810447668094580520
      // 602: lload 2
      // 603: pop2
      // 604: pop2
      // 605: checkcast java/lang/Throwable
      // 608: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 60b: athrow
      // 60c: bipush 3
      // 60d: bipush 4
      // 60e: iand
      // 60f: goto 61f
      // 612: ldc2_w 2810447668094580520
      // 615: lload 2
      // 616: pop2
      // 617: pop2
      // 618: checkcast java/lang/Throwable
      // 61b: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 61e: athrow
      // 61f: aload 6
      // 621: dup_x1
      // 622: ldc2_w 2814497981058605595
      // 625: lload 2
      // 626: pop2
      // 627: pop2
      // 628: getfield org/rusherhack/client/impl/Module_150758.Έ I
      // 62b: ldc2_w 2811254465496437794
      // 62e: lload 2
      // 62f: pop2
      // 630: pop2
      // 631: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 634: bipush 1
      // 635: dup
      // 636: pop2
      // 637: ldc2_w 2811791904441816389
      // 63a: lload 2
      // 63b: pop2
      // 63c: pop2
      // 63d: putfield org/rusherhack/client/impl/Module_150758.Ɂ Z
      // 640: return
   }

   public Module_150758() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_150758.a J
      // 003: ldc2_w 68168235884934
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: aload 4
      // 00d: dup
      // 00e: sipush 903
      // 011: ldc2_w 1761883655206519431
      // 014: lload 1
      // 015: lxor
      // 016: pop2
      // 017: pop
      // 018: ldc_w "FastUse"
      // 01b: sipush 30315
      // 01e: ldc2_w 2601792432816863074
      // 021: lload 1
      // 022: lxor
      // 023: pop2
      // 024: pop
      // 025: ldc_w "usE ItEmS FaStEr"
      // 028: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 02b: ldc2_w 5082050079424841057
      // 02e: lload 1
      // 02f: pop2
      // 030: pop2
      // 031: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.PLAYER Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 034: invokespecial org/rusherhack/client/api/feature/module/ToggleableModule.<init> (Ljava/lang/String;Ljava/lang/String;Lorg/rusherhack/client/api/feature/module/ModuleCategory;)V
      // 037: new org/rusherhack/core/setting/NumberSetting
      // 03a: aload 4
      // 03c: dup_x2
      // 03d: dup
      // 03e: pop2
      // 03f: dup
      // 040: sipush 22805
      // 043: ldc2_w 8800904124390709265
      // 046: lload 1
      // 047: lxor
      // 048: pop2
      // 049: pop
      // 04a: ldc_w "Delay"
      // 04d: ldc2_w 5093635625347980002
      // 050: lload 1
      // 051: pop2
      // 052: pop2
      // 053: checkcast java/lang/String
      // 056: pop
      // 057: ldc_w "Delay"
      // 05a: bipush 3
      // 05b: bipush 3
      // 05c: ixor
      // 05d: bipush 1
      // 05e: dup
      // 05f: pop2
      // 060: ldc2_w 5080620862803859502
      // 063: lload 1
      // 064: pop2
      // 065: pop2
      // 066: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 069: bipush 3
      // 06a: bipush 4
      // 06b: iand
      // 06c: bipush 1
      // 06d: dup
      // 06e: pop2
      // 06f: ldc2_w 5080620862803859502
      // 072: lload 1
      // 073: pop2
      // 074: pop2
      // 075: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 078: bipush 3
      // 079: bipush 1
      // 07a: dup
      // 07b: pop2
      // 07c: ldc2_w 5080620862803859502
      // 07f: lload 1
      // 080: pop2
      // 081: pop2
      // 082: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 085: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 088: putfield org/rusherhack/client/impl/Module_150758.r Lorg/rusherhack/core/setting/NumberSetting;
      // 08b: new org/rusherhack/client/api/setting/ItemListSetting
      // 08e: aload 4
      // 090: dup
      // 091: pop2
      // 092: dup
      // 093: sipush 2769
      // 096: ldc2_w 3511554055915686871
      // 099: lload 1
      // 09a: lxor
      // 09b: pop2
      // 09c: pop
      // 09d: ldc_w "b0\\,P4\\+A"
      // 0a0: ldc2_w 5080979025973138836
      // 0a3: lload 1
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: checkcast java/lang/String
      // 0a9: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 0ac: bipush 5
      // 0ad: bipush 3
      // 0ae: ishr
      // 0af: bipush 1
      // 0b0: dup
      // 0b1: pop2
      // 0b2: anewarray 428
      // 0b5: bipush 1
      // 0b6: dup
      // 0b7: pop2
      // 0b8: invokespecial org/rusherhack/client/api/setting/ItemListSetting.<init> (Ljava/lang/String;[Lnet/minecraft/class_1792;)V
      // 0bb: putfield org/rusherhack/client/impl/Module_150758.І Lorg/rusherhack/client/api/setting/ItemListSetting;
      // 0be: ldc2_w 5080686200591917283
      // 0c1: lload 1
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: invokestatic org/rusherhack/client/impl/Module_9EA2A6.Ō ()I
      // 0c7: aload 4
      // 0c9: dup
      // 0ca: new org/rusherhack/core/setting/BooleanSetting
      // 0cd: aload 4
      // 0cf: dup_x1
      // 0d0: dup
      // 0d1: pop2
      // 0d2: dup
      // 0d3: sipush 12882
      // 0d6: ldc2_w 8961955047690203984
      // 0d9: lload 1
      // 0da: lxor
      // 0db: pop2
      // 0dc: pop
      // 0dd: ldc_w "EXP"
      // 0e0: ldc2_w 5093635625347980002
      // 0e3: lload 1
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: checkcast java/lang/String
      // 0e9: pop
      // 0ea: ldc_w "EXP"
      // 0ed: bipush 4
      // 0ee: bipush 5
      // 0ef: ixor
      // 0f0: dup
      // 0f1: dup
      // 0f2: pop2
      // 0f3: ldc2_w 5081817270331422981
      // 0f6: lload 1
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0fc: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0ff: putfield org/rusherhack/client/impl/Module_150758.ȿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 102: new org/rusherhack/core/setting/BooleanSetting
      // 105: aload 4
      // 107: dup_x2
      // 108: dup
      // 109: pop2
      // 10a: dup
      // 10b: sipush 25775
      // 10e: ldc2_w 5122460664477197736
      // 111: lload 1
      // 112: lxor
      // 113: pop2
      // 114: pop
      // 115: ldc_w "e1A;]"
      // 118: ldc2_w 5080979025973138836
      // 11b: lload 1
      // 11c: pop2
      // 11d: pop2
      // 11e: checkcast java/lang/String
      // 121: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 124: bipush 2
      // 125: bipush 5
      // 126: iand
      // 127: bipush 1
      // 128: dup
      // 129: pop2
      // 12a: ldc2_w 5081817270331422981
      // 12d: lload 1
      // 12e: pop2
      // 12f: pop2
      // 130: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 133: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 136: putfield org/rusherhack/client/impl/Module_150758.ʙ Lorg/rusherhack/core/setting/BooleanSetting;
      // 139: new org/rusherhack/client/api/setting/BindSetting
      // 13c: aload 4
      // 13e: dup
      // 13f: pop2
      // 140: dup
      // 141: sipush 13920
      // 144: ldc2_w 3733151269324945249
      // 147: lload 1
      // 148: lxor
      // 149: pop2
      // 14a: pop
      // 14b: ldc_w "Throw"
      // 14e: ldc2_w 5093635625347980002
      // 151: lload 1
      // 152: pop2
      // 153: pop2
      // 154: checkcast java/lang/String
      // 157: pop
      // 158: ldc_w "Throw"
      // 15b: ldc2_w 5082732391594702891
      // 15e: lload 1
      // 15f: pop2
      // 160: pop2
      // 161: getstatic org/rusherhack/core/bind/key/NullKey.INSTANCE Lorg/rusherhack/core/bind/key/NullKey;
      // 164: invokespecial org/rusherhack/client/api/setting/BindSetting.<init> (Ljava/lang/String;Lorg/rusherhack/core/bind/key/IKey;)V
      // 167: putfield org/rusherhack/client/impl/Module_150758.ȳ Lorg/rusherhack/client/api/setting/BindSetting;
      // 16a: new org/rusherhack/core/setting/BooleanSetting
      // 16d: aload 4
      // 16f: dup
      // 170: pop2
      // 171: dup
      // 172: sipush 14929
      // 175: ldc2_w 1557779682533636946
      // 178: lload 1
      // 179: lxor
      // 17a: pop2
      // 17b: pop
      // 17c: ldc_w "f1Y=[,a0G7B"
      // 17f: ldc2_w 5080979025973138836
      // 182: lload 1
      // 183: pop2
      // 184: pop2
      // 185: checkcast java/lang/String
      // 188: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 18b: bipush 2
      // 18c: bipush 5
      // 18d: iand
      // 18e: bipush 1
      // 18f: dup
      // 190: pop2
      // 191: ldc2_w 5081817270331422981
      // 194: lload 1
      // 195: pop2
      // 196: pop2
      // 197: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 19a: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 19d: aload 4
      // 19f: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_150758;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_150758.lambda$new$0 ()Z, ()Z ]
      // 1a4: ldc2_w 5082997267341122810
      // 1a7: lload 1
      // 1a8: pop2
      // 1a9: pop2
      // 1aa: checkcast java/util/function/BooleanSupplier
      // 1ad: invokevirtual org/rusherhack/core/setting/BooleanSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/BooleanSetting;
      // 1b0: putfield org/rusherhack/client/impl/Module_150758.Ί Lorg/rusherhack/core/setting/BooleanSetting;
      // 1b3: istore 3
      // 1b4: new org/rusherhack/core/utils/Timer
      // 1b7: aload 4
      // 1b9: dup_x1
      // 1ba: dup
      // 1bb: pop2
      // 1bc: dup
      // 1bd: invokespecial org/rusherhack/core/utils/Timer.<init> ()V
      // 1c0: putfield org/rusherhack/client/impl/Module_150758.Ż Lorg/rusherhack/core/utils/Timer;
      // 1c3: ldc2_w 5093702419065697313
      // 1c6: lload 1
      // 1c7: pop2
      // 1c8: pop2
      // 1c9: getstatic org/rusherhack/client/impl/Module_150758.ț Ljava/util/HashSet;
      // 1cc: ldc2_w 5093907013779661092
      // 1cf: lload 1
      // 1d0: pop2
      // 1d1: pop2
      // 1d2: invokevirtual java/util/HashSet.clear ()V
      // 1d5: ldc2_w 5084161752565523278
      // 1d8: lload 1
      // 1d9: pop2
      // 1da: pop2
      // 1db: getstatic net/minecraft/class_7923.field_41175 Lnet/minecraft/class_7922;
      // 1de: invokedynamic accept ()Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/client/impl/Module_150758.lambda$new$1 (Lnet/minecraft/class_2248;)V, (Lnet/minecraft/class_2248;)V ]
      // 1e3: ldc2_w 5093809267812438620
      // 1e6: lload 1
      // 1e7: pop2
      // 1e8: pop2
      // 1e9: checkcast java/util/function/Consumer
      // 1ec: invokeinterface java/lang/Iterable.forEach (Ljava/util/function/Consumer;)V 2
      // 1f1: aload 4
      // 1f3: ldc2_w 5083635345354617441
      // 1f6: lload 1
      // 1f7: pop2
      // 1f8: pop2
      // 1f9: getfield org/rusherhack/client/impl/Module_150758.ȿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1fc: bipush 3
      // 1fd: bipush 1
      // 1fe: dup
      // 1ff: pop2
      // 200: anewarray 59
      // 203: bipush 1
      // 204: dup
      // 205: pop2
      // 206: dup
      // 207: bipush 5
      // 208: bipush 3
      // 209: ishr
      // 20a: bipush 1
      // 20b: dup
      // 20c: pop2
      // 20d: aload 4
      // 20f: ldc2_w 5080189004327899890
      // 212: lload 1
      // 213: pop2
      // 214: pop2
      // 215: getfield org/rusherhack/client/impl/Module_150758.ʙ Lorg/rusherhack/core/setting/BooleanSetting;
      // 218: aastore
      // 219: dup
      // 21a: bipush 3
      // 21b: bipush 1
      // 21c: ishr
      // 21d: dup
      // 21e: dup
      // 21f: pop2
      // 220: aload 4
      // 222: ldc2_w 5083372691545071301
      // 225: lload 1
      // 226: pop2
      // 227: pop2
      // 228: getfield org/rusherhack/client/impl/Module_150758.ȳ Lorg/rusherhack/client/api/setting/BindSetting;
      // 22b: aastore
      // 22c: dup
      // 22d: bipush 2
      // 22e: bipush 1
      // 22f: dup
      // 230: pop2
      // 231: aload 4
      // 233: ldc2_w 5082853284003643940
      // 236: lload 1
      // 237: pop2
      // 238: pop2
      // 239: getfield org/rusherhack/client/impl/Module_150758.Ί Lorg/rusherhack/core/setting/BooleanSetting;
      // 23c: aastore
      // 23d: ldc2_w 5080546408371662503
      // 240: lload 1
      // 241: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_150758.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: aload 4
      // 248: bipush 3
      // 249: bipush 1
      // 24a: dup
      // 24b: pop2
      // 24c: anewarray 59
      // 24f: bipush 1
      // 250: dup
      // 251: pop2
      // 252: dup
      // 253: bipush 3
      // 254: bipush 3
      // 255: ixor
      // 256: bipush 1
      // 257: dup
      // 258: pop2
      // 259: aload 4
      // 25b: ldc2_w 5094591760333495906
      // 25e: lload 1
      // 25f: pop2
      // 260: pop2
      // 261: getfield org/rusherhack/client/impl/Module_150758.r Lorg/rusherhack/core/setting/NumberSetting;
      // 264: aastore
      // 265: dup
      // 266: bipush 4
      // 267: bipush 5
      // 268: ixor
      // 269: dup
      // 26a: dup
      // 26b: pop2
      // 26c: aload 4
      // 26e: ldc2_w 5082524669852853879
      // 271: lload 1
      // 272: pop2
      // 273: pop2
      // 274: getfield org/rusherhack/client/impl/Module_150758.І Lorg/rusherhack/client/api/setting/ItemListSetting;
      // 277: aastore
      // 278: dup
      // 279: bipush 2
      // 27a: bipush 1
      // 27b: dup
      // 27c: pop2
      // 27d: aload 4
      // 27f: ldc2_w 5083635345354617441
      // 282: lload 1
      // 283: pop2
      // 284: pop2
      // 285: getfield org/rusherhack/client/impl/Module_150758.ȿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 288: aastore
      // 289: ldc2_w 5083059421646532504
      // 28c: lload 1
      // 28d: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_150758.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 292: new org/rusherhack/client/impl/C_238D57
      // 295: dup
      // 296: sipush 11559
      // 299: ldc2_w 8139502349034843183
      // 29c: lload 1
      // 29d: lxor
      // 29e: pop2
      // 29f: pop
      // 2a0: ldc_w "fastuse"
      // 2a3: ldc2_w 5093635625347980002
      // 2a6: lload 1
      // 2a7: pop2
      // 2a8: pop2
      // 2a9: checkcast java/lang/String
      // 2ac: pop
      // 2ad: ldc_w "fastuse"
      // 2b0: sipush 26313
      // 2b3: ldc2_w 1233535845133101004
      // 2b6: lload 1
      // 2b7: lxor
      // 2b8: pop2
      // 2b9: pop
      // 2ba: ldc_w "\\,P5F"
      // 2bd: ldc2_w 5080979025973138836
      // 2c0: lload 1
      // 2c1: pop2
      // 2c2: pop2
      // 2c3: checkcast java/lang/String
      // 2c6: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 2c9: invokespecial org/rusherhack/client/impl/C_238D57.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 2cc: dup
      // 2cd: astore 0
      // 2ce: iload 3
      // 2cf: ifne 316
      // 2d2: ldc2_w 5084342001058339446
      // 2d5: lload 1
      // 2d6: pop2
      // 2d7: pop2
      // 2d8: invokevirtual org/rusherhack/client/api/config/Configuration.getFile ()Ljava/io/File;
      // 2db: ldc2_w 5081957702786211218
      // 2de: lload 1
      // 2df: pop2
      // 2e0: pop2
      // 2e1: invokevirtual java/io/File.exists ()Z
      // 2e4: ifeq 36f
      // 2e7: goto 2f7
      // 2ea: ldc2_w 5080321428670469800
      // 2ed: lload 1
      // 2ee: pop2
      // 2ef: pop2
      // 2f0: checkcast java/lang/Throwable
      // 2f3: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2f6: athrow
      // 2f7: aload 0
      // 2f8: dup
      // 2f9: dup_x1
      // 2fa: ldc2_w 5080773401860878043
      // 2fd: lload 1
      // 2fe: pop2
      // 2ff: pop2
      // 300: checkcast org/rusherhack/core/serialize/ISerializable
      // 303: invokevirtual org/rusherhack/client/api/config/JsonConfiguration.read (Lorg/rusherhack/core/serialize/ISerializable;)V
      // 306: goto 316
      // 309: ldc2_w 5080321428670469800
      // 30c: lload 1
      // 30d: pop2
      // 30e: pop2
      // 30f: checkcast java/lang/Throwable
      // 312: invokestatic org/rusherhack/client/impl/Module_150758.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 315: athrow
      // 316: ldc2_w 5084270713588863754
      // 319: lload 1
      // 31a: pop2
      // 31b: pop2
      // 31c: invokevirtual org/rusherhack/client/impl/C_3FC5E3.ɖ ()Ljava/util/List;
      // 31f: ldc2_w 5081638279359582269
      // 322: lload 1
      // 323: pop2
      // 324: pop2
      // 325: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 32a: dup
      // 32b: astore 0
      // 32c: ldc2_w 5083121944542362527
      // 32f: lload 1
      // 330: pop2
      // 331: pop2
      // 332: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 337: ifeq 36f
      // 33a: aload 0
      // 33b: ldc2_w 5083217875700867489
      // 33e: lload 1
      // 33f: pop2
      // 340: pop2
      // 341: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 346: checkcast org/rusherhack/client/impl/C_F7B658
      // 349: astore 5
      // 34b: aload 0
      // 34c: aload 4
      // 34e: ldc2_w 5082524669852853879
      // 351: lload 1
      // 352: pop2
      // 353: pop2
      // 354: getfield org/rusherhack/client/impl/Module_150758.І Lorg/rusherhack/client/api/setting/ItemListSetting;
      // 357: aload 5
      // 359: ldc2_w 5082889146235356716
      // 35c: lload 1
      // 35d: pop2
      // 35e: pop2
      // 35f: invokevirtual org/rusherhack/client/impl/C_F7B658.ɗ ()Lnet/minecraft/class_1792;
      // 362: ldc2_w 5083441268722658942
      // 365: lload 1
      // 366: pop2
      // 367: pop2
      // 368: invokevirtual org/rusherhack/core/setting/ListSetting.add (Ljava/lang/Object;)Z
      // 36b: pop
      // 36c: goto 32c
      // 36f: return
   }

   private static Throwable a(Throwable var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1937;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_150758", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_150758" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 11;
               case 1 -> 60;
               case 2 -> 30;
               case 3 -> 6;
               case 4 -> 26;
               case 5 -> 36;
               case 6 -> 53;
               case 7 -> 0;
               case 8 -> 32;
               case 9 -> 10;
               case 10 -> 47;
               case 11 -> 62;
               case 12 -> 14;
               case 13 -> 34;
               case 14 -> 15;
               case 15 -> 51;
               case 16 -> 33;
               case 17 -> 8;
               case 18 -> 18;
               case 19 -> 3;
               case 20 -> 13;
               case 21 -> 5;
               case 22 -> 50;
               case 23 -> 59;
               case 24 -> 31;
               case 25 -> 63;
               case 26 -> 9;
               case 27 -> 12;
               case 28 -> 7;
               case 29 -> 46;
               case 30 -> 35;
               case 31 -> 41;
               case 32 -> 21;
               case 33 -> 2;
               case 34 -> 58;
               case 35 -> 61;
               case 36 -> 56;
               case 37 -> 44;
               case 38 -> 49;
               case 39 -> 45;
               case 40 -> 43;
               case 41 -> 42;
               case 42 -> 17;
               case 43 -> 54;
               case 44 -> 22;
               case 45 -> 29;
               case 46 -> 48;
               case 47 -> 23;
               case 48 -> 38;
               case 49 -> 1;
               case 50 -> 19;
               case 51 -> 28;
               case 52 -> 55;
               case 53 -> 57;
               case 54 -> 40;
               case 55 -> 25;
               case 56 -> 24;
               case 57 -> 4;
               case 58 -> 39;
               case 59 -> 37;
               case 60 -> 52;
               case 61 -> 20;
               case 62 -> 16;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      f[0] = "<\\B|\u0015b<\\U \u0019m&\u0017U>\u0019x!f\u0005cH";
      f[1] = "cCZ\u0019\fXcCME\u0000Wy\bM[\u0000B~y\u0019\u0003W";
      f[2] = "s\u001fnQ(To\u0005l\r2@\u007f\u0006'\u001c5SyCz\u001a.Uu\u0003nQ\tDh\u0019`\u0011=";
      f[3] = "POrb\u0014a[@c-uoPKgw";
      f[4] = "jBli\u0018\tvXn5\u0002\u001df[%$\u0006\u0015`^\u007fi\u0003\u0011u\\%\u0081";
      f[5] = "/&q\u0006&\u0010$)`I\\\u00147(p\u0006j\u0010 ";
      f[6] = "+KjEpt7Qh\u0019j`'R#\bnh!WyEcq-\u0017l\bad7Jb\u0019q/'Ud\u000elujp@\u0002zh*td\u0005gb6Xk\u001f";
      f[7] = int.class;
      g[7] = "java/lang/Integer";
      f[8] = "po\u001a;yXlu\u0018gcL|vSvgDzs\t;b@oqSȍ";
      f[9] = "4\u000f\u0012k\u00195?\u0000\u0003$~7*\u000b\u0003oE";
      f[10] = "tB\u0011KM=hX\u0013\u0017W)x[X\u0006S!~^\u0002K^8r\u001e1\tP*z\\\u0005";
      f[11] = boolean.class;
      g[11] = "java/lang/Boolean";
      f[12] = "\u001a\u00114r\u001a@\u0006\u000b6.\u0000T\u0016\b}?\u0007G\u0010M 9\u001cA\u001c\r4r&@\u0018\u00016.;P\u0001\u0017:2\u000f";
      f[13] = void.class;
      g[13] = "java/lang/Void";
      f[14] = "*\n>\u0000N\f\u00033\"\u001aLP\u0019'2\u0019\u0007A\u001e44\\ZG\u000528\u001cN\f\"#%\u0006@L\u0016}";
      f[15] = "*\u0006K#\u000fw6\u001cI\u007f\u0015c&\u001f\u0002n\u0012p Z_h\tv,\u001aK#?m*\u0018Il\u0013Q \u0000Xd\u0013e";
      f[16] = "*\u000ebcI\u001f6\u0014`?S\u000b&\u0017+.W\u0003 \u0012qcR\u00075\u0010+?^\u0004!\u0019wcԚ";
      f[17] = "<`\u0019+ 87o\bd] $h\u0001-";
      f[18] = ":\u0005\t\u0000x\f&\u001f\u000b\\b\u00186\u001c@Mf\u00100\u0019\u001a\u0000k\t<Y\u001dK~\r<\u0019\t\u0000C\r0\u001a\"Gy\r\u0006\u0012\u001aZc\u00172";
      f[19] = "\\\u00183{wHB\u0010)4\u0010IS\u000b$n6O";
      f[20] = "5B|A@[)X~\u001dZO9[5\f^G?^oAS^3\u001ex\u0000\\H3W5%AA4st\u0001TG=Ei\u000eFG5^";
      f[21] = "]g\\-&\u000fA}^q<\u001bQ~\u0015`;\bW;Hf&\u0013SyRy1T{F^q=\u001b^|Ab6\u0016W";
      f[22] = "9\u001b\t\u0019bX%\u0001\u000bExL5\u0002@T|D3\u0007\u001a\u0019q]?G\u001dRdY?\u0007\t\u0019RD8\r=RdY?\u0007\t";
      f[23] = "p\u001c\nP\u001d6l\u0006\b\f\u0007\"|\u0005C\u001d\u0003*z\u0000\u0019P\u0006.o\u0002CǠ";
      f[24] = "\u001f'z\u0007\"0\u001f'm[.?\u0005lmE.*\u0002\u001d?\u001evk";
      f[25] = "\u001frn{@;\u0001zt4\"'\u0006g";
      f[26] = "JUELD'T]_\u0003\f'NWGD\u0005<\u000ev\\B\u00067AZ`X\u001a\"L]V_";
      f[27] = "8aWUQw${U\tKc4x\u001e\u0018Ok2}DUBr>=V\u001eBv\"aUUNm3f\\\u001e\rO8wE\u0017F";
      f[28] = "\u0014\n/<}X=33&\u007f\u0004''#%4\u0015 4%`i\u0013;2) }X\u001c#4:s\u0018(}";
      f[29] = "{9x]Kgg#z\u0001Qsw 1\u0010U{q%k]Xb}ey\u0016Xfa9z]T}p>s\u0016\u0017_{/j\u001f\\Qu?z\u0014V`m";
      f[30] = "\u007f!\u001e?\u0017Zc;\u001cc\rNs8Wr\n]u}\nt\u0011[y=\u001e?)Fc'*t\u0011[y=\u001e";
      f[31] = "4g=\f\u001a\\(}?P\u0000H8~tA\u0004@>{.\f\tY2;9M\u0006O2rta\u0007G=|=W\u001aH/|5L";
      f[32] = ":08YW ?\u007f\bQ\u0015,";
      f[33] = "96<Gmb29-\b\u0001a<;/G-";
      f[34] = "b.\rkJPb.\u001a7F_xe\u001a)FJ\u007f\u0014N|\u0015\n";
      f[35] = "vpzS_,vpm\u000fS#l;m\u0011S6kJ9D\u0000w";
      f[36] = "RKwUxDNQu\tbP^R>\u0018fXXWdUc\\MU>˻";
      f[37] = "\u000eZ%\u000f\u001a\u0005\u0010R?@|\u0011\u0017S\u0000\u000b@";
      f[38] = "mp[A\u0015\fqjY\u001d\u000f\u0018ai\u0012\f\b\u000bg,I\u001b\u000e\u0015q,o\u001b\u0015\u0010lei\u001b\u000e\u0015q";
      f[39] = "\u001c'(\u0002\u000f3\u0000=*^\u0015'\u0010>aO\u00124\u0016{-E\u0013\"]>*US\b\u00069#g\u0018?";
      f[40] = "KZV\t\u000bJURLFCJOXT\u0001JQ\u000fxO\u0006VJL^R";
      f[41] = "3Z\u001dDOP/@\u001f\u0018UD?CT\tQL9F\u000eD\\U5\u0006\u000f\u001eTI/\u00063\u0004K@2\\\u0015\u0018Dp(A\u0016\u0019";
      f[42] = "aP }\u001e3aP7!\u0012<{\u001b7?\u0012)|jekCh";
      f[43] = "\u0014}\":\u0018d\bg f\u0002p\u0018dkw\u0005c\u001e!'}\u0004uUd mDX0j<";
      f[44] = "\\3yXRl@){\u0004HxP*0\u0015OkVok\u0002Iu@oJ\u001fM|A";
      f[45] = "v\u0011f-FPv\u0011qqJ_lZqoJJk+$0\u001d";
      f[46] = "O%!\"(-O%6~$\"Un6`$7R\u001fd:ps";
      f[47] = "I}?tT{I}((XtS6(6XaTGzh\u000f*";
      f[48] = "R01X0\u0013R0&\u0004<\u001cH{&\u001a<\tO\ntDkC";
      f[49] = "-\u001fUC\"4-\u001fB\u001f.;7TB\u0001..0%\u0015^x";
      f[50] = "\b\u001e@5$b\b\u001eWi(m\u0012UWw(x\u0015$\u0005,p2";
      f[51] = "sMx!{jsMo}wei\u0006ocwpnw??\"";
      f[52] = "9!u\u000bf{%;wW|o58<Fxg3=f\u000bu~?}wSq`\" <Uxo/6`\u000bQx3=fuxo/6`pdj7'w";
      f[53] = float.class;
      g[53] = "java/lang/Float";
      f[54] = "\u001dP0=Dg\u001dP'aHh\u0007\u001b'\u007fH}\u0000jw\"\u001c";
      f[55] = "]\u001e\u001c0V0]\u001e\u000blZ?GU\u000brZ*@$^-\u0003";
      f[56] = "d/\u0005s>ud/\u0012/2z~d\u001212oy\u0015Cn`$";
      f[57] = "\u001f_~ev\u0003\u001f_i9z\f\u0005\u0014i'z\u0019\u0002e8}#Z";
      f[58] = "Hd\u0001Y#CHd\u0016\u0005/LR/\u0016\u001b/YU^GDw";
      f[59] = "sB\\,\b9sBKp\u00046i\tKn\u0004#nx\u001a1\\t~KIq\u0016\u000f/\u0013\u0018";
      f[60] = "F\u0006\u001fr\u001amp#\u001fr\r1|,\u00059\r/|9\u0002H_q+rJ";
      f[61] = "\u0019gA\u0012\u001b=\u0019gVN\u00172\u0003,VP\u0017'\u0004]\u0007\u000eBl";
      f[62] = "F*]\b\u0006WF*JT\nX\\aJJ\nM[\u0010\u001a\u001f]\u000b";
      f[63] = "\u001d\b)*S)\u001d\b>v_&\u0007C>h_3\u00002l6\byW\u000e1eM3,Te1\u0007";
      f[64] = "[*D!\u0004H[*S}\bGAaSc\bRF\u0010\u00016Z\u0016";
      f[65] = "X3\u0001qp`No\r-I<^@Qe\u0005:Ze<+5e\u0019`]/5g\u001a\u0003";
      f[66] = "#-.))he .y\u0017dv%H9}Vw5o%qbaIq f4a#t9'b\u001axu:mc'4a9o\r";
      f[67] = "\u0017S5\u001aOBO\u00050G,P@Xq\u0014k@)\u0001`CEK\u0013\u0002f\u0002\u0010.\u0017S5\u001aOBO\u00050G,";
      f[68] = "\u0013\u0014uh@\u0010G\f{<y\u0014\u0010\u000ffk>\u0004yVw<\u0010\u000fCUq}Ej\u0013\u0014uh@\u0010G\f{<y";
      f[69] = "+WUZD=m\u0017WW+ˇ\u0010\u0007T\f\u0010=n\u000fG\u000f\u0015";
      f[70] = "\u0015\u0018kwK~S\u0015k'utA\u0000\bs\u0011fA|l`Dr\u0010D,\"\u0019x,";
      f[71] = " I\u000fuc~f\t\rx\f|\u001bK\u000fcupa\u001e\u001e(f\u0015 \r\taiou\u001cBr\f";
      f[72] = "*\u0018X@P\nlXZM?Ē\u0011\\Y\u0017\u0001]/@_\u0013_";
      f[73] = "1X{7i\u0005)I2s\u000fƂ[JueaW!\u001emk5n1_de6\u0014eGj1\u000f";
      f[74] = "Q\u0012FC>6E\u000b[CO$G\u000ehO\".a\u0015TU3KE\u0000B\t1sJ\u0010@COtVJ\u0015P.pVH\u00163p7\u0012NJRt7\u0010M)\u000e#qC\u0017\u0013\r%0\u0016r";
      f[75] = "2\tQT8{&\u0010LTI}$\u0015~C5l \u0013e@.zITR\u001e csWT_u\u0006x\u000f@^';4\u001bC\\I";
      f[76] = "DL>\n\u007f\u000bK\u001c H\u001fűzK.\fvP@H(M#5";
      f[77] = "esWKe];-Kv7\rn/Z!`S=r6\b$\n>wZF)\u0011z";
      f[78] = "\u0019@ tY\b\u001bE5!7K\u0019\u00115NZTOA<0IWI\u0005Y\u007fQO\u000e\u0016d3EL\fx";
      f[79] = "0\u001ej#*\u0007n@v\u001exW;BgI/\bf\u0019\u000b',ZnDuquH*K";
      f[80] = "r7\u007f6O{4w}; əI1~c\u001cs(5~a\u001f";
      f[81] = "CF5\u0015BDC\u00125\u0017y\u0010B\u0010i\u0016\u0010\u001c{\u001ei\u0006\u0014z\u001a\u000b5G\u001a\u001b\u001e\u000b7Dy";
      f[82] = "X\u001a'+\u000f\u001d\u0007\tf{u\u0015D\u0014#-\t\u0013By5&\u001e\f\u0000H6y\u0015\u00048";
      f[83] = "~DV3J\n0IMwv\u0003mEPi\u001a1:\b\t?v\u0019a\tYb\u0010\u0006rF\f\u000e\u0006X}\\\f\u007f\u001f\u0014cH0~\u0015\u0017:X\tb\t\u0004m9";
      f[84] = "XW2:K'DK!m*pIY'l}#\u0018\rz\u0000\u0013.\u0016Q=:\u0012/\u0014Fs";
      f[85] = "e\u007fHpo%ckT*\u0006rakZ)g\u007f}\r\u001c:7p:5\\xjz\u00062Zx:zg6Zz9\u0019";
      f[86] = "a\u001bqOS9!@.JR\\=HlQ\u00040\u000f\u0018-\u000e]bX\u001c+K[#)[o\t\ncX\u001c ]]=8\u0014bNXdX\u001c+\n\u001d\"<N{\u0000\\3XZq\u0001\n0>EbN_\\a\u001a/ZY>dU{\u000f\u0002\\(Fa\u000b\u0002e4Zr\\c";
      f[87] = "'<_RD=ybCo\u0016m,`R8A3\u007f9>VDb#=^UEj9u";
      f[88] = "H\u007fp\t\u001b\u0001\u0014/m\u0013q2oYN:+jH\u007fp\t\u001b\u0001\u0014/m\u0013";
      f[89] = "Bq\"^e\u0015[,iV\u001cBW#R\u0006f\u001aRsjF$GXOm@$\u0017X.i@&\u0014;";
      f[90] = "Zb}\u0001g-Fdy_[oFu$D\u0003z\\e*S[.K$.Za-Me{?do\u001f\"$^`o\u001d!G";
      f[91] = "oG#jM;y\u001aje4<pVz}X\u000e$\u0016!&4fa\u0012&yUba\u0010%\u001a";
      f[92] = "Pq_-L\"P%_/wb_$\u001a.0r6\u007f\u001b{K\u007fW{\u001byH\u001cPq_-L\"P%_/w";
      f[93] = "\u001dvK(xrC5V#8HJ+T o\u001f\u001dq\u0002~\u0003q\u00188U?9/[%^\u007f";
      f[94] = "i/$4{2ns7?\u00013|\"&%z^3?eeb?7?gf\u0001";
      f[95] = "+J0$qN'Gp{H[6H(*\u001f\u0005m\u0015sF'G<\u001f2~(W>U";
      f[96] = "\u0016\u001c(MG<\u000fP6Y{#\u0007O1D,pV\u001ae(\u000bs\u001bGiY\u0012?\u0005S";
      f[97] = "~\u0011GzrF;J\u0017\u007fJ6B+*\r\f<Ip\f%{I<AI~+L";
      f[98] = "\u0000\u0017Q*\n)OVQN\u00169\u0003\u0006S\"$iNW\u0004N\u0003j\u0002\u0003\b?\u001a&\u001c\u00174<\u0018oN\u0003O#\u00013\u001ef";
      f[99] = "Y\u0001\u0011l\nz\u001fA\u0013aeΓbQ\u0010:^z\u001cY\u00039[";
      f[100] = "t&MjW\u007f*xQW\u0005/\u007fz@\u0000Rq(\",(\u001a+vgQg[+";
      f[101] = "r\u0012\u001aX645VX\tvE.D\u001c\u0000.)\u001c\u0013^ZqyK\u0010^\u00017u.P\u0005^2tK";
      f[102] = "M2%P`RMp)\u001b\u000b\u0002\u001c6\u001f\bd\r\r\u0001!\b`\u000e='!\u0000zmL&\u007f\u0000nWO >U\u000b";
      f[103] = "!j\u000b\u0010N-g*\t\u001d!ш\u001a8\u000f\u0010S)`8\u0015\u001d\u001f";
      f[104] = "5L\u0014f\u001a56\u0013\u001fn\"b4^\u0003\u001e\u0018~hGC&X<5M\u007f";
      f[105] = "_`x\u00046iKye\u0004GzEf{5;yA@p\b-}^\u0000x\u0006,.Z8w\u0016.d$={N.q\u001e>}\u000f{\u0014";
      f[106] = "R]C0 N\n\u000bFmCC\nN$:'_\u00012G?yK\t\bD98\u001el";
      f[107] = "=\u0019yDK3{Y{I$ɣ\u0006NyGI>=FbQA";
      f[108] = "1\u000bK}\"\r5B\u001clKȨ_\u0016_hq\tg\u0019Oj;w";
      f[109] = "<\t,mR\u001e4\u001a/h9\u001b8\tI7B\u0001?\u0014s7E\u0011U\u0014|;\u0006\u000be\t|;\u0006`<\t,mR\u001e4\u001a/h9";
      f[110] = "\u0005)4^g2\u0017ht\u000eXu\n\u007f/N$b\u001dK#I$n\u0001\u007f55:k\u0016)5_?rW\u007fN\u0004>q\u001d~sH*r\u001f\u0010";
      f[111] = "\u0003:yedQ\u0000erm\\\u0000\u0006#Tp,\u001cogn%`\u0003\u000ecn'c`";
      f[112] = "!y\u001b\u007f}b\u007f'\u0007B/2*%\u0016\u0015xlz|z3.8#*G&.#z";
      f[113] = "UB\u000fP?\u007fL\u001fDXF*K\u001a\u0003[''W|EHw(\u0010D\u0005\n*\",C\u0003\nz\"MG\u0003\byA";
      f[114] = "\u0001\u000bS+7s\u000e[MiW·?\fC->(\u0005\u000fElkM";
      f[115] = "\u001au1PZJ\u0006s5\u000ef\u000e\nrf\u0012fE\u0001wq\u0000[\t\u0015tsn";
      f[116] = "UdcxP{Sp\u007f\"9.Zz\rrCv_*52\u0001+U\u001624\u0001{Uw64\u0003x6";
      f[117] = "k{QkUZtb\r;0Dtl\n=\\v&!Rk0Nk{P$\bA{y\u001aZ";
      f[118] = "\u0004&e9V[Bfg49ȇ?vdo\u0002[A~wl\u0007";
      f[119] = "-,\u0001Ac>{u\u0013\u0005l@q{\u0011\u0019f,C&VC9@--V\u0007\u007f$\u007f}\\Fn@--\u0017A~1jiU\u0010>@";
      f[120] = "pIoyy.p\u0016cl\u001d$x\r\u001cuy&\u0015\u0014>mp1y\u0013b~{K";
      f[121] = ";=V7\f\b}}T:cϣ\u00009G`\n\u0006::A!_";
      f[122] = "m\u001aE\u0006b*n\u001bM\u001c*J1KW\u0004<&\u0003\u001f\u0014[kqT\u001f\u0017\u001671nAT\u000b<qT";
      f[123] = ">CaV\u001e)>B<D\u0013X|\u0016p|\u001b$l\u001b\f\u001dCb:\u0006lK\u0002:uD\f\u0015\u001c&}\u00151Y\b%\u007f{";
      f[124] = " \u00121e=I9^/q\u0001F9H1mz8i\u0012rrbF>K-b?8";
      f[125] = "ED b|.Q]=b\r<SX\u0014\u007fi>UX\"~M4BN&hV7YXO/aiWAu,g(\u0002$";
      f[126] = "^[%&@z\u0002\u00019%=/X\b'%j}\u0000\\|t=&VU/*O{\u0006\b ";
      f[127] = "\u001e{\nK\u0013S\u00151F\u0001zȴyj\u0014O\u0015\u0010\u00105\u0007\u000eEj";
      f[128] = "ct(yD-z)cq=x~'1a=\"|4\"u\u0000nh7 \u001b";
      f[129] = "aP\u001a\u00148`.\u0011\u001ap$pbA\u0018\u001c\u0016#&\u001d@p3v%\u0010\u001a\u000b,oy@\u007f";
      f[130] = "G7:L\u0016Q\u0019i&qD\u0001Lk7&\u0013^\u00107[H\u0013\u001aZp:\n\u0011\u0002Gc";
      f[131] = "y@Hp>k;BPm-\n.\u0018_o-]yH\n7Ax-@Br#np\tM";
      f[132] = "m;\r\u00043Np%\u001bN\u000b\u001a\u0014-\nRe\u000fny\u0012\\16~8\u001bR2L* \u0015\u0006\u000b";
      f[133] = "W'2B\u0007H\u0011g0OhȰlgq_\nZR~,\u0014\u0002";
      f[134] = "\\\u0002l L]YM8u\u0017?\u0000P/+\u0011S2\u0004ltI\u0000e\u0004hp\bA\u0001V8zIPe";
      f[135] = "l\u0007W[rG1W\nT\u0011[l\u0012*^zU\u000b\u0013Y]pZk\u0016^Vt5:\u000e\u0019M\u007f\bv\u001a\u001aO\u0011";
      f[136] = "5<]}.dui\u0017g\u0011jaUA=p26d\u001fcl";
      f[137] = "R6%: \u001e\u0014v'7OҦi0$os\u0016\b4$mpu";
      f[138] = "\\\u0016\u0019J{=\u001aV\u001bG\u0014,g\u001f\bGxh\u000bR\u001aUp";
      f[139] = "G\u0005R\u0015l\u001dGG^^\u0007Y\u0016\u0001hMhB\u00076VMlA7\u0010VEv\"F\u0011\bEb\u0018E\u0017I\u0010\u0007\u0013\u001d\u0003HB:_\t\u0000J,";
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
               var12 = D(280017169263272L, 0L);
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
               var23 = D(280017169263272L, 0L);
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
               var23 = D(280017169263272L, 0L);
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
         if (var8 != 'E' && var8 != 'e' && var8 != 'Q' && var8 != 199) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'k') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 227) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'E') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'e') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Q') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_150758" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
