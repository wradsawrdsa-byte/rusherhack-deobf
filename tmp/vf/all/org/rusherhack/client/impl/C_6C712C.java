package org.rusherhack.client.impl;

import java.awt.Font;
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
import net.minecraft.class_1299;
import net.minecraft.class_151;
import net.minecraft.class_1792;
import net.minecraft.class_2248;
import net.minecraft.class_2561;
import org.rusherhack.client.C_50E836;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.config.TextConfiguration;
import org.rusherhack.client.api.events.internal.EventCommand;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.CommandManager;
import org.rusherhack.core.command.processing.CommandProcessor;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.serialize.TextSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.Setting$ValueHolder;
import org.rusherhack.local.LocalAccess;

public final class C_6C712C extends CommandManager implements TextSerializable {
   public String ų;
   private final C_DBFDE9 р;
   private final TextConfiguration Ѵ;
   private static final C_8F5BBE ʋ;
   private static int[] у;
   private static final long a = C_D10D50.a(-8170185784169000280L, -6293786746109363267L, MethodHandles.lookup().lookupClass()).a(221927752300153L);
   private static final String[] d;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final Object[] i = new Object[75];
   private static final String[] j = new String[75];

   @Subscribe(
      priority = -9999
   )
   private void ӌ(EventCommand var1) {
      long var2 = a ^ 95279907057423L;
      c<"¤">(
         var1,
         (class_2561)c<"¤">(
            c<"A">(this, 9035513325521895311L, var2), c<"ô">(9036359541152732689L, var2), c<"¤">(var1, 9035846286229982226L, var2), 9035158567075866265L, var2
         ),
         9035820894612303918L,
         var2
      );
   }

   public String Ƌ() {
      long var1 = a ^ 31348116103019L;
      long var10001 = -3674253951944295794L;
      return this.getPrefix();
   }

   @Override
   public void registerFeature(AbstractCommand var1) {
      long var2 = a ^ 15915148466080L;
      super.registerFeature(var1);
      long var6 = -8804497115936836623L;
      long var10001 = -8806637815032738581L;
      C_9A59AA var7 = C_D4316F.π.Ĥ();
      long var10002 = -8805753231960918851L;
      var7.register(var1);
   }

   public void ɽ(String var1) {
      long var2 = a ^ 25725325386529L;
      long var10002 = 8163010125603768142L;
      this.ą(var1);
      long var10001 = 8165375328324601712L;
      var10002 = 8163459942297931390L;
      C_75C6FC var6 = C_D4316F.π.ʬ();
      long var10003 = 8164524032323384511L;
      var10003 = 8164408856799917345L;
      var6.saveConfig(this.Ѵ);
   }

   public boolean ą(String var1) {
      long var2 = a ^ 78559244936296L;
      int var6 = 3 >> 1;
      long var10005 = -5330690058060208414L;
      this.ų = var1;
      long var10003 = -5331920494520663667L;
      String var10002 = this.getPrefix();
      var10003 = -5330690058060208414L;
      this.ų = var10002;
      boolean var7 = true;
      return (boolean)var6;
   }

   @Override
   public boolean shouldSerialize(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_6C712C.a J
      // 03: ldc2_w 112334199136974
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1107557397622530399
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_6C712C.ś ()[I
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: iload 0
      // 18: aload 4
      // 1a: ifnonnull 48
      // 1d: ifne 44
      // 20: goto 30
      // 23: ldc2_w -1106389725441142718
      // 26: lload 2
      // 27: pop2
      // 28: pop2
      // 29: checkcast net/minecraft/class_151
      // 2c: invokestatic org/rusherhack/client/impl/C_6C712C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f: athrow
      // 30: bipush 2
      // 31: bipush 3
      // 32: ixor
      // 33: dup
      // 34: dup
      // 35: pop2
      // 36: ireturn
      // 37: ldc2_w -1106389725441142718
      // 3a: lload 2
      // 3b: pop2
      // 3c: pop2
      // 3d: checkcast net/minecraft/class_151
      // 40: invokestatic org/rusherhack/client/impl/C_6C712C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 43: athrow
      // 44: bipush 0
      // 45: bipush 1
      // 46: dup
      // 47: pop2
      // 48: ireturn
   }

   static {
      long var9 = a ^ 53348742250198L;
      b();
      c<"B">(null, 7834476563246148415L, var9);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[2];
      int var5 = 0;
      String var4 = "l®\u0018éc\u0012\u0012\u0002Ó$õ|\u001b6rºã\u0017e\bÓ[ qh@¥ì>\u008fÇ\u0003 \u001bÐUúC\u008eE§+Zþ\u009a\r1ð0²L\u009bh/\u0000æ\u0098V¶HS±»\u0016Ç";
      int var6 = "l®\u0018éc\u0012\u0012\u0002Ó$õ|\u001b6rºã\u0017e\bÓ[ qh@¥ì>\u008fÇ\u0003 \u001bÐUúC\u008eE§+Zþ\u009a\r1ð0²L\u009bh/\u0000æ\u0098V¶HS±»\u0016Ç"
         .length();
      char var3 = ' ';
      int var2 = -1;

      while (true) {
         byte[] var8 = var0.doFinal(var4.substring(++var2, var2 + var3).getBytes("ISO-8859-1"));
         String var13 = b(var8).intern();
         byte var10001 = -1;
         var7[var5++] = var13;
         if ((var2 += var3) >= var6) {
            d = var7;
            e = new String[2];
            ʋ = new C_8F5BBE();
            return;
         }

         var3 = var4.charAt(var2);
      }
   }

   private void ƥ() {
      long var1 = a ^ 120903297451464L;
      long var10016 = 1710022290190135844L;
      CommandProcessor var10015 = super.commandProcessor;
      C_F0F09E var10017 = new C_F0F09E();
      long var10018 = 1704012082752986755L;
      var10015.addArgumentParser(IFeature.class, var10017);
      long var42 = 1710022290190135844L;
      CommandProcessor var10014 = super.commandProcessor;
      C_8145E5 var45 = new C_8145E5();
      long var47 = 1704012082752986755L;
      var10014.addArgumentParser(Font.class, var45);
      long var39 = 1710022290190135844L;
      CommandProcessor var10013 = super.commandProcessor;
      C_6C0681 var43 = new C_6C0681();
      var10016 = 1704012082752986755L;
      var10013.addArgumentParser(IKey.class, var43);
      long var36 = 1710022290190135844L;
      CommandProcessor var10012 = super.commandProcessor;
      C_AE9583 var40 = new C_AE9583();
      long var44 = 1704012082752986755L;
      var10012.addArgumentParser(Setting.class, var40);
      long var33 = 1710022290190135844L;
      CommandProcessor var10011 = super.commandProcessor;
      C_A73B74 var37 = new C_A73B74();
      long var41 = 1704012082752986755L;
      var10011.addArgumentParser(Setting$ValueHolder.class, var37);
      long var30 = 1710022290190135844L;
      CommandProcessor var10010 = super.commandProcessor;
      C_B3C945 var34 = new C_B3C945();
      long var38 = 1704012082752986755L;
      var10010.addArgumentParser(PlayerReference.class, var34);
      long var27 = 1710022290190135844L;
      CommandProcessor var10009 = super.commandProcessor;
      C_18A6F8 var31 = new C_18A6F8();
      long var35 = 1704012082752986755L;
      var10009.addArgumentParser(class_1299.class, var31);
      long var24 = 1710022290190135844L;
      CommandProcessor var10008 = super.commandProcessor;
      C_3A31B8 var28 = new C_3A31B8();
      long var32 = 1704012082752986755L;
      var10008.addArgumentParser(class_2248.class, var28);
      long var21 = 1710022290190135844L;
      CommandProcessor var10007 = super.commandProcessor;
      C_D11BB8 var25 = new C_D11BB8();
      long var29 = 1704012082752986755L;
      var10007.addArgumentParser(BlockReference.class, var25);
      long var18 = 1710022290190135844L;
      CommandProcessor var10006 = super.commandProcessor;
      C_B2BB85 var22 = new C_B2BB85();
      long var26 = 1704012082752986755L;
      var10006.addArgumentParser(class_1792.class, var22);
      long var15 = 1710022290190135844L;
      CommandProcessor var10005 = super.commandProcessor;
      C_AEA0EB var19 = new C_AEA0EB();
      long var23 = 1704012082752986755L;
      var10005.addArgumentParser(ItemReference.class, var19);
      long var12 = 1710022290190135844L;
      CommandProcessor var10004 = super.commandProcessor;
      C_2BED50 var16 = new C_2BED50();
      long var20 = 1704012082752986755L;
      var10004.addArgumentParser(EnchantReference.class, var16);
      long var9 = 1710022290190135844L;
      CommandProcessor var10003 = super.commandProcessor;
      C_98F851 var13 = new C_98F851();
      long var17 = 1704012082752986755L;
      var10003.addArgumentParser(C_17A0D4.class, var13);
      long var6 = 1710022290190135844L;
      CommandProcessor var10002 = super.commandProcessor;
      C_4E6970 var10 = new C_4E6970();
      long var14 = 1704012082752986755L;
      var10002.addArgumentParser(Waypoint.class, var10);
      long var4 = 1710022290190135844L;
      CommandProcessor var10001 = super.commandProcessor;
      C_B1B18D var7 = new C_B1B18D();
      long var11 = 1704012082752986755L;
      var10001.addArgumentParser(IModule.class, var7);
      long var3 = 1710022290190135844L;
      CommandProcessor var10000 = super.commandProcessor;
      C_B1B18D var5 = new C_B1B18D();
      long var8 = 1704012082752986755L;
      var10000.addArgumentParser(Module.class, var5);
   }

   public EventCommand ƴ(String param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_6C712C.a J
      // 003: ldc2_w 91919568214912
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -3895860134384670737
      // 00b: lload 3
      // 00c: invokedynamic B (JJ)[I bsm=org/rusherhack/client/impl/C_6C712C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 5
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: aload 1
      // 019: ldc2_w -3897546189223100827
      // 01c: lload 3
      // 01d: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_6C712C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: aload 5
      // 024: ifnonnull 058
      // 027: ldc2_w -3895308859708707932
      // 02a: lload 3
      // 02b: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_6C712C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: ifeq 06b
      // 033: goto 040
      // 036: ldc2_w -3896909059159267060
      // 039: lload 3
      // 03a: invokedynamic B (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_6C712C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: athrow
      // 040: aload 0
      // 041: aload 1
      // 042: ldc2_w -3897546189223100827
      // 045: lload 3
      // 046: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_6C712C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: goto 058
      // 04e: ldc2_w -3896909059159267060
      // 051: lload 3
      // 052: invokedynamic B (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_6C712C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: athrow
      // 058: ldc2_w -3896013571165455228
      // 05b: lload 3
      // 05c: invokedynamic ¤ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_6C712C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: ldc2_w -3896443591020017100
      // 064: lload 3
      // 065: invokedynamic ¤ (Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_6C712C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: astore 0
      // 06b: new org/rusherhack/client/api/events/internal/EventCommand
      // 06e: dup
      // 06f: aload 0
      // 070: invokespecial org/rusherhack/client/api/events/internal/EventCommand.<init> (Ljava/lang/String;)V
      // 073: astore 0
      // 074: ldc2_w -3896383282586134592
      // 077: lload 3
      // 078: invokedynamic ô (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/client/impl/C_6C712C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: aload 0
      // 07e: ldc2_w -3897756640156108810
      // 081: lload 3
      // 082: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_6C712C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: ldc2_w -3896383282586134592
      // 08a: lload 3
      // 08b: invokedynamic ô (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/client/impl/C_6C712C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: aload 0
      // 091: ldc2_w -3895346844606424970
      // 094: lload 3
      // 095: invokedynamic ô (JJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/client/impl/C_6C712C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: ldc2_w -3896672371420852289
      // 09d: lload 3
      // 09e: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_6C712C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: iload 2
      // 0a4: ifeq 123
      // 0a7: aload 0
      // 0a8: aload 5
      // 0aa: ifnonnull 124
      // 0ad: goto 0ba
      // 0b0: ldc2_w -3896909059159267060
      // 0b3: lload 3
      // 0b4: invokedynamic B (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_6C712C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: ldc2_w -3895214106674146852
      // 0bd: lload 3
      // 0be: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/C_6C712C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: ifnull 123
      // 0c6: goto 0d3
      // 0c9: ldc2_w -3896909059159267060
      // 0cc: lload 3
      // 0cd: invokedynamic B (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_6C712C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: athrow
      // 0d3: ldc2_w -3897288930156822105
      // 0d6: lload 3
      // 0d7: invokedynamic ô (JJ)Lorg/rusherhack/client/impl/C_4DBC7D; bsm=org/rusherhack/client/impl/C_6C712C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: bipush 2
      // 0dd: bipush 3
      // 0de: ixor
      // 0df: dup
      // 0e0: dup
      // 0e1: pop2
      // 0e2: ldc2_w -3896516840913693045
      // 0e5: lload 3
      // 0e6: invokedynamic Ã (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_6C712C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: aload 0
      // 0ec: ldc2_w -3895214106674146852
      // 0ef: lload 3
      // 0f0: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/C_6C712C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: ldc2_w -3896131290599022031
      // 0f8: lload 3
      // 0f9: invokedynamic B (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_6C712C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: ldc2_w -3897288930156822105
      // 101: lload 3
      // 102: invokedynamic ô (JJ)Lorg/rusherhack/client/impl/C_4DBC7D; bsm=org/rusherhack/client/impl/C_6C712C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: bipush 3
      // 108: bipush 4
      // 109: iand
      // 10a: bipush 1
      // 10b: dup
      // 10c: pop2
      // 10d: ldc2_w -3896516840913693045
      // 110: lload 3
      // 111: invokedynamic Ã (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_6C712C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: goto 123
      // 119: ldc2_w -3896909059159267060
      // 11c: lload 3
      // 11d: invokedynamic B (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_6C712C.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: athrow
      // 123: aload 0
      // 124: areturn
   }

   public C_6C712C() {
      long var1 = a ^ 42076395861782L;
      short var10006 = 3759;
      long var10007 = 5637880625592500210L ^ var1;
      short var10009 = 12843;
      long var10010 = 2275559313153278839L ^ var1;
      super(RusherHackAPI.createLogger(C_50E836.ˤ("vrXpTsQn")));
      long var10008 = 2694585479024271961L;
      String var8 = SubscriberBase.$("command_prefix");
      var10008 = 2699954406213765395L;
      this.Ѵ = TextConfiguration.createConfiguration(var8);
      C_027B03 var7 = new C_027B03(this);
      var10007 = 2701569973975328662L;
      super.dispatcher = var7;
      long var10005 = 2701021322239997340L;
      this.ų = "*";
      long var10003 = 2695268789972222333L;
      this.ƥ();
      long var10002 = 2700414545836963489L;
      this.ԉ();
      long var10001 = 2694855412897256263L;
      var10002 = 2701419469125573193L;
      C_75C6FC var3 = C_D4316F.π.ʬ();
      var10003 = 2700196566643712136L;
      long var10004 = 2694730713914279604L;
      var3.registerConfig(this.Ѵ, this);
      this.р = new C_DBFDE9(this);
      long var10000 = 2700807177290398550L;
      var10002 = 2701731764619996995L;
      C_D4316F.Վ.subscribe(this);
   }

   public C_DBFDE9 ӎ() {
      long var1 = a ^ 133919062630230L;
      long var10001 = -3663814467771404491L;
      return this.р;
   }

   private void ԉ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_6C712C.a J
      // 003: ldc2_w 121175606363217
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -3008929612871075778
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_6C712C.ś ()[I
      // 011: astore 3
      // 012: ldc2_w -3009697499874414065
      // 015: lload 1
      // 016: pop2
      // 017: pop2
      // 018: getstatic org/rusherhack/client/C_D4316F.ծ Z
      // 01b: aload 3
      // 01c: ifnonnull 0a4
      // 01f: ifeq 070
      // 022: goto 032
      // 025: ldc2_w -3009996129950468387
      // 028: lload 1
      // 029: pop2
      // 02a: pop2
      // 02b: checkcast net/minecraft/class_151
      // 02e: invokestatic org/rusherhack/client/impl/C_6C712C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 031: athrow
      // 032: new org/rusherhack/client/impl/C_201A79
      // 035: aload 0
      // 036: dup_x1
      // 037: dup_x2
      // 038: dup
      // 039: pop2
      // 03a: dup
      // 03b: invokespecial org/rusherhack/client/impl/C_201A79.<init> ()V
      // 03e: ldc2_w -3017093036152859461
      // 041: lload 1
      // 042: pop2
      // 043: pop2
      // 044: checkcast org/rusherhack/core/command/AbstractCommand
      // 047: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 04a: new org/rusherhack/client/impl/C_FFB7DA
      // 04d: aload 0
      // 04e: dup
      // 04f: pop2
      // 050: dup
      // 051: invokespecial org/rusherhack/client/impl/C_FFB7DA.<init> ()V
      // 054: ldc2_w -3017093036152859461
      // 057: lload 1
      // 058: pop2
      // 059: pop2
      // 05a: checkcast org/rusherhack/core/command/AbstractCommand
      // 05d: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 060: goto 070
      // 063: ldc2_w -3009996129950468387
      // 066: lload 1
      // 067: pop2
      // 068: pop2
      // 069: checkcast net/minecraft/class_151
      // 06c: invokestatic org/rusherhack/client/impl/C_6C712C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06f: athrow
      // 070: aload 0
      // 071: dup
      // 072: new org/rusherhack/client/impl/C_F1875B
      // 075: dup
      // 076: invokespecial org/rusherhack/client/impl/C_F1875B.<init> ()V
      // 079: ldc2_w -3017093036152859461
      // 07c: lload 1
      // 07d: pop2
      // 07e: pop2
      // 07f: checkcast org/rusherhack/core/command/AbstractCommand
      // 082: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 085: new org/rusherhack/client/impl/C_A2CE92
      // 088: aload 0
      // 089: dup
      // 08a: pop2
      // 08b: dup
      // 08c: invokespecial org/rusherhack/client/impl/C_A2CE92.<init> ()V
      // 08f: ldc2_w -3017093036152859461
      // 092: lload 1
      // 093: pop2
      // 094: pop2
      // 095: checkcast org/rusherhack/core/command/AbstractCommand
      // 098: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 09b: ldc2_w -3008471328730490701
      // 09e: lload 1
      // 09f: pop2
      // 0a0: pop2
      // 0a1: getstatic org/rusherhack/client/C_D4316F.Ƴ Z
      // 0a4: aload 3
      // 0a5: ifnonnull 330
      // 0a8: ifeq 0e2
      // 0ab: goto 0bb
      // 0ae: ldc2_w -3009996129950468387
      // 0b1: lload 1
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: checkcast net/minecraft/class_151
      // 0b7: invokestatic org/rusherhack/client/impl/C_6C712C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ba: athrow
      // 0bb: new org/rusherhack/client/impl/C_9DC813
      // 0be: aload 0
      // 0bf: dup_x1
      // 0c0: dup
      // 0c1: pop2
      // 0c2: dup
      // 0c3: invokespecial org/rusherhack/client/impl/C_9DC813.<init> ()V
      // 0c6: ldc2_w -3017093036152859461
      // 0c9: lload 1
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: checkcast org/rusherhack/core/command/AbstractCommand
      // 0cf: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 0d2: goto 0e2
      // 0d5: ldc2_w -3009996129950468387
      // 0d8: lload 1
      // 0d9: pop2
      // 0da: pop2
      // 0db: checkcast net/minecraft/class_151
      // 0de: invokestatic org/rusherhack/client/impl/C_6C712C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e1: athrow
      // 0e2: aload 0
      // 0e3: dup
      // 0e4: dup2
      // 0e5: dup2
      // 0e6: dup2
      // 0e7: dup2
      // 0e8: dup2
      // 0e9: dup2
      // 0ea: dup2
      // 0eb: dup2
      // 0ec: dup2
      // 0ed: dup2
      // 0ee: dup2
      // 0ef: new org/rusherhack/client/impl/C_D57058
      // 0f2: dup
      // 0f3: invokespecial org/rusherhack/client/impl/C_D57058.<init> ()V
      // 0f6: ldc2_w -3017093036152859461
      // 0f9: lload 1
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: checkcast org/rusherhack/core/command/AbstractCommand
      // 0ff: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 102: new org/rusherhack/client/impl/C_B90E68
      // 105: aload 0
      // 106: dup_x2
      // 107: dup
      // 108: pop2
      // 109: dup
      // 10a: invokespecial org/rusherhack/client/impl/C_B90E68.<init> ()V
      // 10d: ldc2_w -3017093036152859461
      // 110: lload 1
      // 111: pop2
      // 112: pop2
      // 113: checkcast org/rusherhack/core/command/AbstractCommand
      // 116: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 119: new org/rusherhack/client/impl/C_DB147B
      // 11c: aload 0
      // 11d: dup
      // 11e: pop2
      // 11f: dup
      // 120: invokespecial org/rusherhack/client/impl/C_DB147B.<init> ()V
      // 123: ldc2_w -3017093036152859461
      // 126: lload 1
      // 127: pop2
      // 128: pop2
      // 129: checkcast org/rusherhack/core/command/AbstractCommand
      // 12c: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 12f: new org/rusherhack/client/impl/C_AE4C69
      // 132: aload 0
      // 133: dup
      // 134: pop2
      // 135: dup
      // 136: invokespecial org/rusherhack/client/impl/C_AE4C69.<init> ()V
      // 139: ldc2_w -3017093036152859461
      // 13c: lload 1
      // 13d: pop2
      // 13e: pop2
      // 13f: checkcast org/rusherhack/core/command/AbstractCommand
      // 142: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 145: new org/rusherhack/client/impl/C_88E34E
      // 148: aload 0
      // 149: dup
      // 14a: pop2
      // 14b: dup
      // 14c: invokespecial org/rusherhack/client/impl/C_88E34E.<init> ()V
      // 14f: ldc2_w -3017093036152859461
      // 152: lload 1
      // 153: pop2
      // 154: pop2
      // 155: checkcast org/rusherhack/core/command/AbstractCommand
      // 158: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 15b: new org/rusherhack/client/impl/C_F1327D
      // 15e: aload 0
      // 15f: dup
      // 160: pop2
      // 161: dup
      // 162: invokespecial org/rusherhack/client/impl/C_F1327D.<init> ()V
      // 165: ldc2_w -3017093036152859461
      // 168: lload 1
      // 169: pop2
      // 16a: pop2
      // 16b: checkcast org/rusherhack/core/command/AbstractCommand
      // 16e: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 171: new org/rusherhack/client/impl/C_204676
      // 174: aload 0
      // 175: dup
      // 176: pop2
      // 177: dup
      // 178: invokespecial org/rusherhack/client/impl/C_204676.<init> ()V
      // 17b: ldc2_w -3017093036152859461
      // 17e: lload 1
      // 17f: pop2
      // 180: pop2
      // 181: checkcast org/rusherhack/core/command/AbstractCommand
      // 184: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 187: new org/rusherhack/client/impl/C_AFC0B0
      // 18a: aload 0
      // 18b: dup
      // 18c: pop2
      // 18d: dup
      // 18e: invokespecial org/rusherhack/client/impl/C_AFC0B0.<init> ()V
      // 191: ldc2_w -3017093036152859461
      // 194: lload 1
      // 195: pop2
      // 196: pop2
      // 197: checkcast org/rusherhack/core/command/AbstractCommand
      // 19a: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 19d: new org/rusherhack/client/impl/C_84F525
      // 1a0: aload 0
      // 1a1: dup
      // 1a2: pop2
      // 1a3: dup
      // 1a4: invokespecial org/rusherhack/client/impl/C_84F525.<init> ()V
      // 1a7: ldc2_w -3017093036152859461
      // 1aa: lload 1
      // 1ab: pop2
      // 1ac: pop2
      // 1ad: checkcast org/rusherhack/core/command/AbstractCommand
      // 1b0: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 1b3: new org/rusherhack/client/impl/C_5A4EA1
      // 1b6: aload 0
      // 1b7: dup
      // 1b8: pop2
      // 1b9: dup
      // 1ba: invokespecial org/rusherhack/client/impl/C_5A4EA1.<init> ()V
      // 1bd: ldc2_w -3017093036152859461
      // 1c0: lload 1
      // 1c1: pop2
      // 1c2: pop2
      // 1c3: checkcast org/rusherhack/core/command/AbstractCommand
      // 1c6: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 1c9: new org/rusherhack/client/impl/C_DAF589
      // 1cc: aload 0
      // 1cd: dup
      // 1ce: pop2
      // 1cf: dup
      // 1d0: invokespecial org/rusherhack/client/impl/C_DAF589.<init> ()V
      // 1d3: ldc2_w -3017093036152859461
      // 1d6: lload 1
      // 1d7: pop2
      // 1d8: pop2
      // 1d9: checkcast org/rusherhack/core/command/AbstractCommand
      // 1dc: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 1df: new org/rusherhack/client/impl/C_24AC8F
      // 1e2: aload 0
      // 1e3: dup
      // 1e4: pop2
      // 1e5: dup
      // 1e6: invokespecial org/rusherhack/client/impl/C_24AC8F.<init> ()V
      // 1e9: ldc2_w -3017093036152859461
      // 1ec: lload 1
      // 1ed: pop2
      // 1ee: pop2
      // 1ef: checkcast org/rusherhack/core/command/AbstractCommand
      // 1f2: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 1f5: new org/rusherhack/client/impl/C_B2AA74
      // 1f8: aload 0
      // 1f9: dup
      // 1fa: pop2
      // 1fb: dup
      // 1fc: invokespecial org/rusherhack/client/impl/C_B2AA74.<init> ()V
      // 1ff: ldc2_w -3017093036152859461
      // 202: lload 1
      // 203: pop2
      // 204: pop2
      // 205: checkcast org/rusherhack/core/command/AbstractCommand
      // 208: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 20b: new org/rusherhack/client/impl/C_4B4109
      // 20e: aload 0
      // 20f: dup
      // 210: pop2
      // 211: dup
      // 212: invokespecial org/rusherhack/client/impl/C_4B4109.<init> ()V
      // 215: ldc2_w -3017093036152859461
      // 218: lload 1
      // 219: pop2
      // 21a: pop2
      // 21b: checkcast org/rusherhack/core/command/AbstractCommand
      // 21e: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 221: new org/rusherhack/client/impl/C_2B0262
      // 224: aload 0
      // 225: dup
      // 226: pop2
      // 227: dup
      // 228: invokespecial org/rusherhack/client/impl/C_2B0262.<init> ()V
      // 22b: ldc2_w -3017093036152859461
      // 22e: lload 1
      // 22f: pop2
      // 230: pop2
      // 231: checkcast org/rusherhack/core/command/AbstractCommand
      // 234: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 237: new org/rusherhack/client/impl/C_E8E748
      // 23a: aload 0
      // 23b: dup
      // 23c: pop2
      // 23d: dup
      // 23e: invokespecial org/rusherhack/client/impl/C_E8E748.<init> ()V
      // 241: ldc2_w -3017093036152859461
      // 244: lload 1
      // 245: pop2
      // 246: pop2
      // 247: checkcast org/rusherhack/core/command/AbstractCommand
      // 24a: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 24d: new org/rusherhack/client/impl/C_3F4F98
      // 250: aload 0
      // 251: dup
      // 252: pop2
      // 253: dup
      // 254: invokespecial org/rusherhack/client/impl/C_3F4F98.<init> ()V
      // 257: ldc2_w -3017093036152859461
      // 25a: lload 1
      // 25b: pop2
      // 25c: pop2
      // 25d: checkcast org/rusherhack/core/command/AbstractCommand
      // 260: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 263: new org/rusherhack/client/impl/C_27BC2F
      // 266: aload 0
      // 267: dup
      // 268: pop2
      // 269: dup
      // 26a: invokespecial org/rusherhack/client/impl/C_27BC2F.<init> ()V
      // 26d: ldc2_w -3017093036152859461
      // 270: lload 1
      // 271: pop2
      // 272: pop2
      // 273: checkcast org/rusherhack/core/command/AbstractCommand
      // 276: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 279: new org/rusherhack/client/impl/C_E86424
      // 27c: aload 0
      // 27d: dup
      // 27e: pop2
      // 27f: dup
      // 280: invokespecial org/rusherhack/client/impl/C_E86424.<init> ()V
      // 283: ldc2_w -3017093036152859461
      // 286: lload 1
      // 287: pop2
      // 288: pop2
      // 289: checkcast org/rusherhack/core/command/AbstractCommand
      // 28c: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 28f: new org/rusherhack/client/impl/C_D4A89A
      // 292: aload 0
      // 293: dup
      // 294: pop2
      // 295: dup
      // 296: invokespecial org/rusherhack/client/impl/C_D4A89A.<init> ()V
      // 299: ldc2_w -3017093036152859461
      // 29c: lload 1
      // 29d: pop2
      // 29e: pop2
      // 29f: checkcast org/rusherhack/core/command/AbstractCommand
      // 2a2: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 2a5: new org/rusherhack/client/impl/C_6E9AC7
      // 2a8: aload 0
      // 2a9: dup
      // 2aa: pop2
      // 2ab: dup
      // 2ac: invokespecial org/rusherhack/client/impl/C_6E9AC7.<init> ()V
      // 2af: ldc2_w -3017093036152859461
      // 2b2: lload 1
      // 2b3: pop2
      // 2b4: pop2
      // 2b5: checkcast org/rusherhack/core/command/AbstractCommand
      // 2b8: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 2bb: new org/rusherhack/client/impl/C_FBB3FC
      // 2be: aload 0
      // 2bf: dup
      // 2c0: pop2
      // 2c1: dup
      // 2c2: invokespecial org/rusherhack/client/impl/C_FBB3FC.<init> ()V
      // 2c5: ldc2_w -3017093036152859461
      // 2c8: lload 1
      // 2c9: pop2
      // 2ca: pop2
      // 2cb: checkcast org/rusherhack/core/command/AbstractCommand
      // 2ce: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 2d1: new org/rusherhack/client/impl/C_7F859D
      // 2d4: aload 0
      // 2d5: dup
      // 2d6: pop2
      // 2d7: dup
      // 2d8: invokespecial org/rusherhack/client/impl/C_7F859D.<init> ()V
      // 2db: ldc2_w -3017093036152859461
      // 2de: lload 1
      // 2df: pop2
      // 2e0: pop2
      // 2e1: checkcast org/rusherhack/core/command/AbstractCommand
      // 2e4: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 2e7: new org/rusherhack/client/impl/C_DB947F
      // 2ea: aload 0
      // 2eb: dup
      // 2ec: pop2
      // 2ed: dup
      // 2ee: invokespecial org/rusherhack/client/impl/C_DB947F.<init> ()V
      // 2f1: ldc2_w -3017093036152859461
      // 2f4: lload 1
      // 2f5: pop2
      // 2f6: pop2
      // 2f7: checkcast org/rusherhack/core/command/AbstractCommand
      // 2fa: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 2fd: new org/rusherhack/client/impl/C_780F4E
      // 300: aload 0
      // 301: dup
      // 302: pop2
      // 303: dup
      // 304: invokespecial org/rusherhack/client/impl/C_780F4E.<init> ()V
      // 307: ldc2_w -3017093036152859461
      // 30a: lload 1
      // 30b: pop2
      // 30c: pop2
      // 30d: checkcast org/rusherhack/core/command/AbstractCommand
      // 310: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 313: aload 3
      // 314: ifnonnull 3c9
      // 317: ldc2_w -3008471328730490701
      // 31a: lload 1
      // 31b: pop2
      // 31c: pop2
      // 31d: getstatic org/rusherhack/client/C_D4316F.Ƴ Z
      // 320: goto 330
      // 323: ldc2_w -3009996129950468387
      // 326: lload 1
      // 327: pop2
      // 328: pop2
      // 329: checkcast net/minecraft/class_151
      // 32c: invokestatic org/rusherhack/client/impl/C_6C712C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32f: athrow
      // 330: ifeq 35a
      // 333: new org/rusherhack/client/impl/C_975617
      // 336: aload 0
      // 337: dup_x1
      // 338: dup
      // 339: pop2
      // 33a: dup
      // 33b: invokespecial org/rusherhack/client/impl/C_975617.<init> ()V
      // 33e: ldc2_w -3017093036152859461
      // 341: lload 1
      // 342: pop2
      // 343: pop2
      // 344: checkcast org/rusherhack/core/command/AbstractCommand
      // 347: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 34a: goto 35a
      // 34d: ldc2_w -3009996129950468387
      // 350: lload 1
      // 351: pop2
      // 352: pop2
      // 353: checkcast net/minecraft/class_151
      // 356: invokestatic org/rusherhack/client/impl/C_6C712C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 359: athrow
      // 35a: aload 0
      // 35b: dup
      // 35c: dup2
      // 35d: new org/rusherhack/client/impl/C_556FD2
      // 360: dup
      // 361: invokespecial org/rusherhack/client/impl/C_556FD2.<init> ()V
      // 364: ldc2_w -3017093036152859461
      // 367: lload 1
      // 368: pop2
      // 369: pop2
      // 36a: checkcast org/rusherhack/core/command/AbstractCommand
      // 36d: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 370: new org/rusherhack/client/impl/C_AF7537
      // 373: aload 0
      // 374: dup_x2
      // 375: dup
      // 376: pop2
      // 377: dup
      // 378: invokespecial org/rusherhack/client/impl/C_AF7537.<init> ()V
      // 37b: ldc2_w -3017093036152859461
      // 37e: lload 1
      // 37f: pop2
      // 380: pop2
      // 381: checkcast org/rusherhack/core/command/AbstractCommand
      // 384: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 387: new org/rusherhack/client/impl/C_6E2003
      // 38a: aload 0
      // 38b: dup
      // 38c: pop2
      // 38d: dup
      // 38e: invokespecial org/rusherhack/client/impl/C_6E2003.<init> ()V
      // 391: ldc2_w -3017093036152859461
      // 394: lload 1
      // 395: pop2
      // 396: pop2
      // 397: checkcast org/rusherhack/core/command/AbstractCommand
      // 39a: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 39d: new org/rusherhack/client/impl/C_872F98
      // 3a0: aload 0
      // 3a1: dup
      // 3a2: pop2
      // 3a3: dup
      // 3a4: invokespecial org/rusherhack/client/impl/C_872F98.<init> ()V
      // 3a7: ldc2_w -3017093036152859461
      // 3aa: lload 1
      // 3ab: pop2
      // 3ac: pop2
      // 3ad: checkcast org/rusherhack/core/command/AbstractCommand
      // 3b0: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 3b3: new org/rusherhack/client/impl/C_20C327
      // 3b6: aload 0
      // 3b7: dup
      // 3b8: pop2
      // 3b9: dup
      // 3ba: invokespecial org/rusherhack/client/impl/C_20C327.<init> ()V
      // 3bd: ldc2_w -3017093036152859461
      // 3c0: lload 1
      // 3c1: pop2
      // 3c2: pop2
      // 3c3: checkcast org/rusherhack/core/command/AbstractCommand
      // 3c6: invokevirtual org/rusherhack/client/impl/C_6C712C.registerFeature (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 3c9: return
   }

   @Override
   public String getPrefix() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_6C712C.a J
      // 03: ldc2_w 95891113598105
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -8145292680259165962
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_6C712C.ś ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w -8145738602215809517
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/C_6C712C.ų Ljava/lang/String;
      // 1c: aload 3
      // 1d: ifnonnull 57
      // 20: ldc2_w -8148815483522414306
      // 23: lload 1
      // 24: pop2
      // 25: pop2
      // 26: invokevirtual java/lang/String.isBlank ()Z
      // 29: ifeq 4d
      // 2c: goto 3c
      // 2f: ldc2_w -8146341622226211307
      // 32: lload 1
      // 33: pop2
      // 34: pop2
      // 35: checkcast net/minecraft/class_151
      // 38: invokestatic org/rusherhack/client/impl/C_6C712C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b: athrow
      // 3c: ldc_w "*"
      // 3f: areturn
      // 40: ldc2_w -8146341622226211307
      // 43: lload 1
      // 44: pop2
      // 45: pop2
      // 46: checkcast net/minecraft/class_151
      // 49: invokestatic org/rusherhack/client/impl/C_6C712C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4c: athrow
      // 4d: aload 0
      // 4e: ldc2_w -8145738602215809517
      // 51: lload 1
      // 52: pop2
      // 53: pop2
      // 54: getfield org/rusherhack/client/impl/C_6C712C.ų Ljava/lang/String;
      // 57: areturn
   }

   public static void ʒ(int[] var0) {
      у = var0;
   }

   public static int[] ś() {
      return у;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 21547;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_6C712C", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_6C712C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      } else {
         Object var5 = i[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 39;
               case 1 -> 22;
               case 2 -> 26;
               case 3 -> 40;
               case 4 -> 18;
               case 5 -> 25;
               case 6 -> 24;
               case 7 -> 62;
               case 8 -> 35;
               case 9 -> 9;
               case 10 -> 27;
               case 11 -> 8;
               case 12 -> 45;
               case 13 -> 63;
               case 14 -> 61;
               case 15 -> 31;
               case 16 -> 51;
               case 17 -> 21;
               case 18 -> 11;
               case 19 -> 58;
               case 20 -> 32;
               case 21 -> 10;
               case 22 -> 4;
               case 23 -> 23;
               case 24 -> 52;
               case 25 -> 54;
               case 26 -> 20;
               case 27 -> 49;
               case 28 -> 36;
               case 29 -> 2;
               case 30 -> 38;
               case 31 -> 17;
               case 32 -> 46;
               case 33 -> 15;
               case 34 -> 43;
               case 35 -> 34;
               case 36 -> 60;
               case 37 -> 3;
               case 38 -> 57;
               case 39 -> 41;
               case 40 -> 42;
               case 41 -> 6;
               case 42 -> 1;
               case 43 -> 0;
               case 44 -> 53;
               case 45 -> 48;
               case 46 -> 59;
               case 47 -> 16;
               case 48 -> 7;
               case 49 -> 37;
               case 50 -> 13;
               case 51 -> 29;
               case 52 -> 47;
               case 53 -> 56;
               case 54 -> 19;
               case 55 -> 30;
               case 56 -> 14;
               case 57 -> 5;
               case 58 -> 28;
               case 59 -> 50;
               case 60 -> 12;
               case 61 -> 33;
               case 62 -> 55;
               default -> 44;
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

            j[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      i[0] = "\u0012\u001e*e\f>\u000e\u0004(9\u0016*\u001e\u0007c(\u00119\u0018B.$\u0013&\u001c\u0002)e\u001a\"\u000e\u001c,?\u001d#S%\u000e$\u0013&\u001c\u0002)\u000f\u00178\r\r9(\u0016.\u000f";
      i[1] = "#w*S!\"?m(\u000f;6/nc\u001e<%)+.\u0012>:-k)S\u001a\u0014#h \u001c=3\u001fj8\u000f02";
      i[2] = "\u0003#yW'L\b,h\u0018ZT\u001b+aQ";
      i[3] = "w^3)X\u001a|Q\"f9\u0014wZ&<";
      i[4] = "d?6cJ)x%4?P=h&\u007f.T5n#%cQ1{!\u007fҵ";
      i[5] = "=\u001eY;[\u0019!\u0004[gA\r1\u0007\u0010vE\u00057\u0002J;@\u0001\"\u0000\u0010ӆ";
      i[6] = "mZ+`7dq@)<-paCb-*cg\u0006/!(|cF(`\u0006~oE- !\\cF-) c";
      i[7] = ")\u007f\u00131- 5e\u0011m74%fZ|3<#c\u00001>%/#\u0011i:;2~Zv1!#\u007f\u001a~3{\u0003{\u0011q+\u0016)`\u0019~11";
      i[8] = "\u0007}0\u00028W\u0007}'^4X\u001d6'@4M\u001aGv\u0019c\u000f";
      i[9] = void.class;
      j[9] = "java/lang/Void";
      i[10] = boolean.class;
      j[10] = "java/lang/Boolean";
      i[11] = "2.\u001as|c.4\u0018/fw>7S>b\u007f82\tsg{-0S¦";
      i[12] = "53(9\u0011Y))*e\u000bM9*at\u000fE?/;9\u0002\\3o,x\rJ3&aT\fB<((b\u0011M.( y";
      i[13] = "\u0006D)\nPO\u001a^+VJ[\n]`GNS\fX:\nCJ\u0000\u0018-KL\\\u0000Q`pGB\u001du!JDS\u000eC<EVS\u0006X";
      i[14] = "\u001e_O\t?\u0016\u0002EMU%\u0002\u0012F\u0006D!\n\u0014C\\\tВ";
      i[15] = "|\u0010SL*K`\nQ\u00100_p\t\u001a\u00017LvLQ\u0014=PgLq\u0014=Pg A\u0011";
      i[16] = "Iuw\rF*UouQ\\>El>@[-C)uUQ1R)dZD:\bBfFZ+";
      i[17] = "MRf;0\u0016QHdg*\u0002AK/v-\u0011G\u000edc'\rV\u000era#\u0004G\u000eRa#\u0004G";
      i[18] = "eiw-W\u0004ysuqM\u0010ip>`I\u0018oud-L\u001czw>ϐ";
      i[19] = ":,";
      i[20] = "l%IE\u0017}l%^\u0019\u001brvn^\u0007\u001bgq\u001f\f^K";
      i[21] = "X(F\u000b2ID2DW(]T1\u000fF,UR4U\u000b!L^tTQ)PDtbM!Hb.HI3";
      i[22] = int.class;
      j[22] = "java/lang/Integer";
      i[23] = "p8\u0000\u0015](l\"\u0002IG<|!IXC4z$\u0013\u0015F0o&IЦ";
      i[24] = "? ";
      i[25] = "\\oq\u001a#W@usF9CPv8W>PV3u[<ORsr\u001a\u0010@@idU2Vpr{Y0LW";
      i[26] = ">$Si\u00053\">Q5\u001f'2=\u001a$\u001844xW(\u001a+08Pi\u00074>5Q4\u0004/?1\u001a\u0004\u0018+<7Z#'4>5Q4\u0004)#";
      i[27] = "!\fr[3@*\u0003c\u0014^@*\u001ew";
      i[28] = "Z\t\u0005'~lF\u0013\u0007{dxV\u0010LjckPU\u0001fatT\u0015\u0006'mkR\u000e\u000flbm\u001b\u000b\u0003{\u007f|GU+H~~";
      i[29] = "1&/\u0016^O-<-JD[=?f[CH;z-NIT*z;MNI=&!ZI\u0014\r!*KOH76-Jn[-1";
      i[30] = "z1E~\tkf+G\"\u0013\u007fv(\f3\u0014lpmQ5\twt/K*\u001e0\\\u0010G\"\u0012\u007fy*X1\u0019rp";
      i[31] = "g)OJ3\r{3M\u0016)\u0019k0\u0006\u0007-\u0011m5\\J(\u0015x7\u0006ɸ";
      i[32] = "\u0010\u001c+pP7\f\u0006),J#\u001c\u0005b=M0\u001a@%0V'\r\b-=G1Q'\u001e;D'\r\u000b\"=G#\u001d\u0002)";
      i[33] = ".7L\u0001Ww/0E\u00071)x&tD\\(t*,\u0007@)j3JCS()Z";
      i[34] = "\u000ei\u0007wH\u0011\u000fn\u000eq.ƣ5=\u0016'QISy\u0005&\u0012 ";
      i[35] = "%~MTZo$yDR<œ\u001e*\\\u0004C7xnO\u0005\u0000^!~\u0012\u000bYblv\u001c\u0005<";
      i[36] = "V\u0017\\;\u001ddO\u001f_{{~X\t^\u0006\u0011o\u0007\u0015\u0018e\u000b|\u0004\u0016\"8\u001a>P\u0012[i\u0000zMr";
      i[37] = "\t\u0015\u0012\u0003gC\u0010\u001d\u0011C\u0001Z\u001d\u001a\u0017U{@\n\u001dl\u0004aH]\u000f\u0010BlP\u0002pR_9N\u0000\t\u0003E}S`";
      i[38] = "4|J/n\u0017lxV~^Ŋ]sO{f\u0006/xR~<f";
      i[39] = "9!ST-U8&ZRK˧\u0002wIW,\u001d`uJ\u0006,";
      i[40] = "2>\u0006tps39\u000fr\u0016+\t>\rv{%58W4}Bd8[&q~bb\u0019 \u0016";
      i[41] = " 0c5utx4\u007fdEʡIdv5:}p8bs5\u0005";
      i[42] = "]`6tZ6V}3.:>To87F)C\u0000<0KxSa&+\u000b89>8tU$@o\"0HD";
      i[43] = "*\u0004U\u0000\"\u001dp\u001dR_EMw\u001dV\r9Jv\u000bTdu\u001b\u007f[@\u0015y\u0018.";
      i[44] = "wk\u0006H\u000eT/o\u001a\u0019>Ճ\u001e?\u000eL^@\"r\u0006BP";
      i[45] = "je\u0010}b\tgt]j\rƂ\u0001o\fxu\\;b\u001d5b";
      i[46] = "QF\u0018g:\b\u0014\u001c\u000es[\n\u0001\u0004 g#\u0018\u0010xXp4\u001a\u0005\u001e\u001cc5Yl";
      i[47] = "\u0019zJ\u0001\u0001k\\ \\\u0015`}I8t\u001a\u001c~Y83Z\u00128T%\r\t\u0004i\u0015D\r\u0006XiD=\\\u001c\u001ct$";
      i[48] = "\u0016\u000bv\n-\u0003N\u000fj[\u001dԴ\u007f\tvO \u0014\u001d\u0010~L`";
      i[49] = "\u001f.\u001aM\u001d$[=\u001b\u000et9[5\u000eN\u000e#@0u\\\bzT?\u001b^\u001f \u001e_LC\u001b=O9\bP\u001a~&";
      i[50] = "\u000f\u0002F\u0003{O\u0013TH\u0006\u0004E\u0002\u0003nDkQ\u000b\u0002AB\\E\u0014\u0014JD\u0004M\u0010\u0001\u0018Om\u0013\u0010\u000eG>fM\u000fRNE{E\u0011\r'\u0000e\u0014\u0001\u000f^Q\u007fP\u001co";
      i[51] = "\"WPa\u0012\u007f#PYgtĵ\u0019\u0003A1\u000b'\u007fGR0H";
      i[52] = "1rA^x'=q\u0010c{&l#U\u001f{V8uP\u000fm';7O\t\u0016op'W\np+c&\u0014c,6huW\u001fj;p*(";
      i[53] = "w`@\u0002\bRnhCBnHy~B?\u0004Y&b\u0004\\\u001eJ%a>U\u001eM\u007f{X\u0000U\t/\u0005\u0000^V_~|QD\u0012B\u001e";
      i[54] = "H<\u0010E{zE-]R\u0014ý#b\u0000\u0002t%\u001f/\b\fz";
      i[55] = "\u0001\u0005\u0013-\u001bu]\u0011U\"c7W\u000bE\u0019\u0004*P\u0014GRS/\\M\u00128\u000e#\\\r(m\u000es^\u0010\u0014 \u0006}Pu";
      i[56] = "\u001f7Hj\"y\u001e0AlDд$k\u0019::3\\;\u0018(/";
      i[57] = "S=\u0010}63R:\u0019{Pőh0M~=m\u0012,K\u007f0\u0002";
      i[58] = "@D]s\u000fcACTuiˈ{I\u0000p\u0004=\u0001U\u0006q\tREH\u0005#\t+\u0014RA>i";
      i[59] = "4\fx@\u0015\u00135\u000bqFsԣ\u000f_yG\u001cBv\u000ec\u0003\u0001\"";
      i[60] = "r\u001a4\u00133<\"\u001b&\u0006H/9F2\u0011%\u000f$M5\f'99B'\f/\"C\u0012*\u00027-%V9\u0003tDr\u001a4\u00133<\"\u001b&\u0006H";
      i[61] = "b7\rVMhl2\u0018_.ou*\u0014@.*}u\u0002]\u0010yk$C<\u0010v7$\u0012EAls9r";
      i[62] = "fi\u0013@Z1>m\u000f\u0011jǻ\u000f=\u001bD\n%3p\u0013J\u0004";
      i[63] = "V+c.ZX\u00128bm3Z\u0002<c-S>\u0001&4#SP\u00031ni3";
      i[64] = "_rb^AP\u001a(tJ R\u000f0\\E\\E\u001f0RCkZ\u00074|^M[\u001eL&J\u001eM\u0003ru\\O\fb";
      i[65] = ")?UIEKm,T\n,Vl'@JWrq2Z6\u0015\\\u007f1SPQO~r:\tA\u0012p+\u0006DI\u001c~N";
      i[66] = "2^0pvc3Y9v\u0010ǿ\t\r1w\u007f2p\\+3bR";
      i[67] = "\u0006/\u007fAF_\u0007(vG Ц=-!\u001d\u001b\tW~a\u001f\\";
      i[68] = "u\u001dsLuh-\u0019o\u001dEϑ\u001c\u001f}\u0012~)mGy\u000e/";
      i[69] = ">;K{o>?<B}\tuh9J?ub\u007f\u0018F-ur\u007f;+$br4+\u001a}4daV\u0015%1`e/D?u}\u0005";
      i[70] = "x\u000fp,\u0005\t-D4|{7U$QM\u0011\u001fo\u001es+DT+N";
      i[71] = "\u001cJ|g6@XY}$_G^qwq9E%\u0004~'?C\u0019Iv)1&";
      i[72] = "R^R\u0011o]J\u001e\u0003Q\r\u00011WHErDW\u0013[D1-\b\u001fVUdKL\fW\u0016\r";
      i[73] = "\u0015]6bwnOD1=\u00109NZ(ov>qE*m})RX7\u0006q?H\u00022emiF\u0007";
      i[74] = "{\bz06s'\u001c<?N0)\u0017 42'>3&) ++xq,,r~\u0012, ,2D\u001cqq~-{\b+\u007f Jz\u0019y .3+\u0003==N";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4]);
            i[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = j[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               i[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     i[var4] = var13;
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
               var12 = f(251875292315131L, 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = j[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               i[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(251875292315131L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     i[var4] = var19;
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
               var23 = f(251875292315131L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'A' && var8 != 195 && var8 != 244 && var8 != 'i') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 164) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'B') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'A') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 195) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 244) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_6C712C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
