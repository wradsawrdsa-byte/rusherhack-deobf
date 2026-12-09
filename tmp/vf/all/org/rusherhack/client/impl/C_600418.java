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
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class C_600418 extends TextHudElement {
   private final EnumSetting<Enum_A0F4D9> ɘ;
   private static final Timer Ԙ;
   private static final long e = C_D10D50.a(-4125684791350202164L, 5166886590596564209L, MethodHandles.lookup().lookupClass()).a(226322856557126L);
   private static final String[] f;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final Object[] q = new Object[58];
   private static final String[] u = new String[58];

   private String Ė(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "classStruct" because "classNode" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifyNewEnumSwitch(SwitchHelper.java:319)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplify(SwitchHelper.java:41)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:30)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:376)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_600418.e J
      // 003: ldc2_w 116588178766892
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 8431705074581873264
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_3677EA.Ϸ ()[Ljava/lang/String;
      // 011: ldc2_w 8431371600038774986
      // 014: lload 3
      // 015: pop2
      // 016: pop2
      // 017: getstatic java/util/concurrent/TimeUnit.MILLISECONDS Ljava/util/concurrent/TimeUnit;
      // 01a: lload 1
      // 01b: ldc2_w 8431895350039351530
      // 01e: lload 3
      // 01f: pop2
      // 020: pop2
      // 021: invokevirtual java/util/concurrent/TimeUnit.toHours (J)J
      // 024: lstore 6
      // 026: lload 1
      // 027: ldc2_w 8431398186214786038
      // 02a: lload 3
      // 02b: pop2
      // 02c: pop2
      // 02d: getstatic java/util/concurrent/TimeUnit.HOURS Ljava/util/concurrent/TimeUnit;
      // 030: lload 6
      // 032: ldc2_w 8432768243205511753
      // 035: lload 3
      // 036: pop2
      // 037: pop2
      // 038: invokevirtual java/util/concurrent/TimeUnit.toMillis (J)J
      // 03b: lsub
      // 03c: lstore 1
      // 03d: astore 5
      // 03f: ldc2_w 8431371600038774986
      // 042: lload 3
      // 043: pop2
      // 044: pop2
      // 045: getstatic java/util/concurrent/TimeUnit.MILLISECONDS Ljava/util/concurrent/TimeUnit;
      // 048: lload 1
      // 049: ldc2_w 8432209370104161733
      // 04c: lload 3
      // 04d: pop2
      // 04e: pop2
      // 04f: invokevirtual java/util/concurrent/TimeUnit.toMinutes (J)J
      // 052: lstore 8
      // 054: lload 1
      // 055: ldc2_w 8431509185173716851
      // 058: lload 3
      // 059: pop2
      // 05a: pop2
      // 05b: getstatic java/util/concurrent/TimeUnit.MINUTES Ljava/util/concurrent/TimeUnit;
      // 05e: lload 8
      // 060: ldc2_w 8432768243205511753
      // 063: lload 3
      // 064: pop2
      // 065: pop2
      // 066: invokevirtual java/util/concurrent/TimeUnit.toMillis (J)J
      // 069: lsub
      // 06a: lstore 1
      // 06b: ldc2_w 8431371600038774986
      // 06e: lload 3
      // 06f: pop2
      // 070: pop2
      // 071: getstatic java/util/concurrent/TimeUnit.MILLISECONDS Ljava/util/concurrent/TimeUnit;
      // 074: lload 1
      // 075: ldc2_w 8432594593995420057
      // 078: lload 3
      // 079: pop2
      // 07a: pop2
      // 07b: invokevirtual java/util/concurrent/TimeUnit.toSeconds (J)J
      // 07e: lstore 1
      // 07f: aload 0
      // 080: ldc2_w 8433281164787597031
      // 083: lload 3
      // 084: pop2
      // 085: pop2
      // 086: getfield org/rusherhack/client/impl/C_600418.ɘ Lorg/rusherhack/core/setting/EnumSetting;
      // 089: ldc2_w 8432513524119220050
      // 08c: lload 3
      // 08d: pop2
      // 08e: pop2
      // 08f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 092: checkcast org/rusherhack/client/impl/Enum_A0F4D9
      // 095: ldc2_w 8432450097742995074
      // 098: lload 3
      // 099: pop2
      // 09a: pop2
      // 09b: invokevirtual java/lang/Enum.ordinal ()I
      // 09e: lookupswitch 26 2 0 144 1 49
      // 0b8: new java/lang/MatchException
      // 0bb: dup
      // 0bc: aconst_null
      // 0bd: dup
      // 0be: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 0c1: athrow
      // 0c2: ldc2_w 8431513191927952721
      // 0c5: lload 3
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: checkcast java/lang/MatchException
      // 0cb: invokestatic org/rusherhack/client/impl/C_600418.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ce: athrow
      // 0cf: sipush 25529
      // 0d2: ldc2_w 6961706575006397768
      // 0d5: lload 3
      // 0d6: lxor
      // 0d7: pop2
      // 0d8: pop
      // 0d9: ldc "%02d:%02d:%02d"
      // 0db: ldc2_w 8432057329906048809
      // 0de: lload 3
      // 0df: pop2
      // 0e0: pop2
      // 0e1: checkcast java/lang/String
      // 0e4: bipush 3
      // 0e5: bipush 1
      // 0e6: dup
      // 0e7: pop2
      // 0e8: anewarray 118
      // 0eb: bipush 1
      // 0ec: dup
      // 0ed: pop2
      // 0ee: dup
      // 0ef: bipush 3
      // 0f0: bipush 2
      // 0f1: ishr
      // 0f2: bipush 1
      // 0f3: dup
      // 0f4: pop2
      // 0f5: lload 6
      // 0f7: ldc2_w 8431734363826402096
      // 0fa: lload 3
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 100: aastore
      // 101: dup
      // 102: bipush 2
      // 103: bipush 3
      // 104: ixor
      // 105: dup
      // 106: dup
      // 107: pop2
      // 108: lload 8
      // 10a: ldc2_w 8431734363826402096
      // 10d: lload 3
      // 10e: pop2
      // 10f: pop2
      // 110: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 113: aastore
      // 114: dup
      // 115: bipush 2
      // 116: bipush 1
      // 117: dup
      // 118: pop2
      // 119: lload 1
      // 11a: ldc2_w 8431734363826402096
      // 11d: lload 3
      // 11e: pop2
      // 11f: pop2
      // 120: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 123: aastore
      // 124: ldc2_w 8431631075508194763
      // 127: lload 3
      // 128: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_600418.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: areturn
      // 12e: sipush 7842
      // 131: ldc2_w 8213823474401151056
      // 134: lload 3
      // 135: lxor
      // 136: pop2
      // 137: pop
      // 138: ldc "`pe|*a7gi4`pey,z0` gi4`peg w*z!g"
      // 13a: bipush 0
      // 13b: ifne 13a
      // 13e: ldc2_w 8430798146227907436
      // 141: lload 3
      // 142: pop2
      // 143: pop2
      // 144: checkcast java/lang/String
      // 147: invokestatic org/rusherhack/client/api/ui/ElementBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 14a: bipush 3
      // 14b: bipush 1
      // 14c: dup
      // 14d: pop2
      // 14e: aload 5
      // 150: ifnonnull 13b
      // 153: anewarray 118
      // 156: bipush 1
      // 157: dup
      // 158: pop2
      // 159: dup
      // 15a: bipush 2
      // 15b: bipush 5
      // 15c: iand
      // 15d: bipush 1
      // 15e: dup
      // 15f: pop2
      // 160: lload 6
      // 162: ldc2_w 8431734363826402096
      // 165: lload 3
      // 166: pop2
      // 167: pop2
      // 168: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 16b: aastore
      // 16c: dup
      // 16d: bipush 4
      // 16e: bipush 5
      // 16f: ixor
      // 170: dup
      // 171: dup
      // 172: pop2
      // 173: lload 8
      // 175: ldc2_w 8431734363826402096
      // 178: lload 3
      // 179: pop2
      // 17a: pop2
      // 17b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17e: aastore
      // 17f: dup
      // 180: bipush 2
      // 181: bipush 1
      // 182: dup
      // 183: pop2
      // 184: lload 1
      // 185: ldc2_w 8431734363826402096
      // 188: lload 3
      // 189: pop2
      // 18a: pop2
      // 18b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 18e: aastore
      // 18f: ldc2_w 8431631075508194763
      // 192: lload 3
      // 193: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_600418.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: areturn
   }

   public C_600418() {
      long var1 = e ^ 82780373636171L;
      int var10001 = 3 & 5;
      short var10003 = 2262;
      long var10004 = 3746758712693962311L ^ var1;
      short var10005 = 21296;
      long var10006 = 2956181240734215584L ^ var1;
      int var12 = 3 ^ 3;
      boolean var10008 = true;
      super("OnlineTime", (boolean)var12);
      short var10007 = 15509;
      long var14 = 3012134939505230338L ^ var1;
      long var15 = 6729378639139206990L;
      String var13 = EnchantReference.$("w-C/P6");
      long var16 = 6729053306733658681L;
      this.ɘ = new EnumSetting<>(var13, Enum_A0F4D9.LONG);
      var10004 = 6730373999753593611L;
      String var4 = ElementBase.$(
         "The time the player has been logged into the server in this session. Useful for determining how much time you have left online before 2b2t kicks you"
      );
      var10004 = 6729199018819923096L;
      this.setDescription(var4);
      int var5 = 1;
      Setting[] var3 = new Setting[var10001];
      var5 = (boolean)1;
      var5 = 2 & 5;
      boolean var10 = true;
      long var11 = 6732364437104170624L;
      var3[var5] = this.ɘ;
      e<"ÿ">(this, var3, 6729319317061540220L, var1);
   }

   static {
      l();
      long var0 = e ^ 57312779336451L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[8];
      int var7 = 0;
      String var6 = "\u001bæ\u001c\\\u0084jÈqÎ©!võgQ5\u0018C{\u008d\u0089£ó\"\u008aD:\u0093\u0006¥\bH-â!º¡?\u00adÚA8½\\TÍe[\u0080Ê\u0096\u001e¯\u0080FìCLÒKy÷RX1®¯\r+\u009dz ãaaÛK\u0006\u0002\u0014+\u0093Ú\u0094\nâò{Ðxk\u0088c\u0002S_\u0018A8\u0000{ê\u0080Ç)Ùð\u0094Vo5\u0087v\u000f2\u0084\u007f<Q2+\u0001\u001eÄj\u001c\u0087¿\u001aã¾z«Ñb\u0002Á\u0006x\u009cÇ»ûÖ\u0089`\u001bø\u0007LB.\u000eí1\u0018\u0090_9or\u0086\u009e[ÓAL\u0082Y\u0002¦$à\u0086BYc\u000b\f@\u0010ìú+Á\u008cO\u009bb\t\u0001&ª.\u0019>Í";
      int var8 = "\u001bæ\u001c\\\u0084jÈqÎ©!võgQ5\u0018C{\u008d\u0089£ó\"\u008aD:\u0093\u0006¥\bH-â!º¡?\u00adÚA8½\\TÍe[\u0080Ê\u0096\u001e¯\u0080FìCLÒKy÷RX1®¯\r+\u009dz ãaaÛK\u0006\u0002\u0014+\u0093Ú\u0094\nâò{Ðxk\u0088c\u0002S_\u0018A8\u0000{ê\u0080Ç)Ùð\u0094Vo5\u0087v\u000f2\u0084\u007f<Q2+\u0001\u001eÄj\u001c\u0087¿\u001aã¾z«Ñb\u0002Á\u0006x\u009cÇ»ûÖ\u0089`\u001bø\u0007LB.\u000eí1\u0018\u0090_9or\u0086\u009e[ÓAL\u0082Y\u0002¦$à\u0086BYc\u000b\f@\u0010ìú+Á\u008cO\u009bb\t\u0001&ª.\u0019>Í"
         .length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = e(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     f = var9;
                     o = new String[8];
                     Ԙ = new Timer();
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

                  var6 = "7\u0013×\u001b´\u008c±x6~Ì¶\u0092\u0090`±æëCþ.Ë\u008dv\u0081\u00920\b2TZÍJxI®?¡É?_NS\u0089Ó$\u0099Ñ¦(\u0094\u0014Å{\u0000+\u0088ÅÎ\u0000Ó¬\u008e>ÃÉq2n*âVÍâ\u001c½×É»ÓSCÜkp²JOÊ/2;åÁl \u009b\n'úP¹W¢Ur\u0094úû6\u001dT~úÖ\u0019\u0013S[À2ê°*¸ÓÕ\u0015L\u0098FÙxY\u0098X\u001c\u0016«°½½\u008a$\u0010\fM\u0010[c6÷,Ì¨çp*\u0096þ)\u0096\u0093\u0002Hãä\u009a-Üà¯\u00820â*Ø\u0010*HA\u0083ì\u0013\u0094ÿ\u0017èø0\u008b.¦\u008eÕÓÍ&\tn\u0087\u001cíßuv\u008eÉø\u001bg\u0089\u0014\u0019Å!\fN\u0081\\=âÌb\u0014(cÞç}<V\u0018×\u001e\u0097\u00073×\u0016\u001a¨±µëjÛ¬ð[Sk,Å+\u009c\t";
                  var8 = "7\u0013×\u001b´\u008c±x6~Ì¶\u0092\u0090`±æëCþ.Ë\u008dv\u0081\u00920\b2TZÍJxI®?¡É?_NS\u0089Ó$\u0099Ñ¦(\u0094\u0014Å{\u0000+\u0088ÅÎ\u0000Ó¬\u008e>ÃÉq2n*âVÍâ\u001c½×É»ÓSCÜkp²JOÊ/2;åÁl \u009b\n'úP¹W¢Ur\u0094úû6\u001dT~úÖ\u0019\u0013S[À2ê°*¸ÓÕ\u0015L\u0098FÙxY\u0098X\u001c\u0016«°½½\u008a$\u0010\fM\u0010[c6÷,Ì¨çp*\u0096þ)\u0096\u0093\u0002Hãä\u009a-Üà¯\u00820â*Ø\u0010*HA\u0083ì\u0013\u0094ÿ\u0017èø0\u008b.¦\u008eÕÓÍ&\tn\u0087\u001cíßuv\u008eÉø\u001bg\u0089\u0014\u0019Å!\fN\u0081\\=âÌb\u0014(cÞç}<V\u0018×\u001e\u0097\u00073×\u0016\u001a¨±µëjÛ¬ð[Sk,Å+\u009c\t"
                     .length();
                  var5 = 232;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   @Subscribe
   private void ʭ(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_600418.e J
      // 03: ldc2_w 36562242213770
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2208211178956573142
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_3677EA.Ϸ ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: ldc2_w 2207094784362403987
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 21: dup
      // 22: astore 0
      // 23: aload 4
      // 25: ifnonnull 4f
      // 28: instanceof net/minecraft/class_7439
      // 2b: ifeq af
      // 2e: goto 3e
      // 31: ldc2_w 2208043489771249399
      // 34: lload 2
      // 35: pop2
      // 36: pop2
      // 37: checkcast java/lang/MatchException
      // 3a: invokestatic org/rusherhack/client/impl/C_600418.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3d: athrow
      // 3e: aload 0
      // 3f: goto 4f
      // 42: ldc2_w 2208043489771249399
      // 45: lload 2
      // 46: pop2
      // 47: pop2
      // 48: checkcast java/lang/MatchException
      // 4b: invokestatic org/rusherhack/client/impl/C_600418.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4e: athrow
      // 4f: checkcast net/minecraft/class_7439
      // 52: ldc2_w 2211190718014880191
      // 55: lload 2
      // 56: pop2
      // 57: pop2
      // 58: invokevirtual net/minecraft/class_7439.comp_763 ()Lnet/minecraft/class_2561;
      // 5b: ldc2_w 2208460046677231898
      // 5e: lload 2
      // 5f: pop2
      // 60: pop2
      // 61: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 66: dup
      // 67: astore 0
      // 68: sipush 16287
      // 6b: ldc2_w 7525771486904632010
      // 6e: lload 2
      // 6f: lxor
      // 70: pop2
      // 71: pop
      // 72: ldc_w "Connected to the server."
      // 75: ldc2_w 2208590619027226826
      // 78: lload 2
      // 79: pop2
      // 7a: pop2
      // 7b: checkcast java/lang/String
      // 7e: ldc2_w 2206905629168549134
      // 81: lload 2
      // 82: pop2
      // 83: pop2
      // 84: checkcast java/lang/String
      // 87: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 8a: ifeq af
      // 8d: ldc2_w 2207870946686714514
      // 90: lload 2
      // 91: pop2
      // 92: pop2
      // 93: getstatic org/rusherhack/client/impl/C_600418.Ԙ Lorg/rusherhack/core/utils/Timer;
      // 96: ldc2_w 2207477901025073868
      // 99: lload 2
      // 9a: pop2
      // 9b: pop2
      // 9c: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 9f: goto af
      // a2: ldc2_w 2208043489771249399
      // a5: lload 2
      // a6: pop2
      // a7: pop2
      // a8: checkcast java/lang/MatchException
      // ab: invokestatic org/rusherhack/client/impl/C_600418.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // ae: athrow
      // af: return
   }

   @Subscribe(
      stage = Stage.PRE
   )
   private void Ÿ(EventLoadWorld var1) {
      long var2 = e ^ 118058961250548L;

      try {
         long var10000 = 2439779765707273604L;
         long var6 = 2436892282443080419L;
         if (Globals.mc.field_1724 == null) {
            var10000 = 2440287936389709292L;
            var6 = 2440039966703150514L;
            Ԙ.reset();
         }
      } catch (MatchException var4) {
         long var10001 = 2439475202198528393L;
         throw a(var4);
      }
   }

   @Override
   public String getText() {
      long var1 = e ^ 66249848602452L;

      String var5;
      label17: {
         try {
            long var10000 = -5297497761323064796L;
            long var6 = -5300240323825715901L;
            if (Globals.mc.field_1724 != null) {
               var6 = -5296809384550176180L;
               long var10002 = -5296233970892392228L;
               var6 = Ԙ.getTime();
               var10002 = -5296335446579169884L;
               var5 = this.Ė(var6);
               break label17;
            }
         } catch (MatchException var3) {
            long var10001 = -5297756145351821783L;
            throw a(var3);
         }

         short var4 = 27950;
         long var7 = 4822272792478726307L ^ var1;
         var7 = -5297085013780816815L;
         var5 = EnchantReference.$("UNKNOWN");
      }

      short var11 = 12832;
      long var13 = 7262432893049169836L ^ var1;
      return "Online for " + var5;
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   private static String e(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 25598;
      if (o[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])p.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_600418", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = f[var5].getBytes("ISO-8859-1");
         o[var5] = e(((Cipher)var4[0]).doFinal(var9));
      }

      return o[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_600418" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int S(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (u[var4] != null) {
         return var4;
      } else {
         Object var5 = q[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 21;
               case 1 -> 12;
               case 2 -> 14;
               case 3 -> 40;
               case 4 -> 39;
               case 5 -> 43;
               case 6 -> 0;
               case 7 -> 5;
               case 8 -> 8;
               case 9 -> 10;
               case 10 -> 49;
               case 11 -> 15;
               case 12 -> 60;
               case 13 -> 19;
               case 14 -> 7;
               case 15 -> 32;
               case 16 -> 54;
               case 17 -> 31;
               case 18 -> 50;
               case 19 -> 47;
               case 20 -> 48;
               case 21 -> 41;
               case 22 -> 27;
               case 23 -> 3;
               case 24 -> 37;
               case 25 -> 28;
               case 26 -> 25;
               case 27 -> 30;
               case 28 -> 63;
               case 29 -> 24;
               case 30 -> 36;
               case 31 -> 61;
               case 32 -> 22;
               case 33 -> 1;
               case 34 -> 33;
               case 35 -> 46;
               case 36 -> 42;
               case 37 -> 62;
               case 38 -> 35;
               case 39 -> 18;
               case 40 -> 57;
               case 41 -> 45;
               case 42 -> 44;
               case 43 -> 29;
               case 44 -> 13;
               case 45 -> 53;
               case 46 -> 17;
               case 47 -> 52;
               case 48 -> 51;
               case 49 -> 59;
               case 50 -> 2;
               case 51 -> 23;
               case 52 -> 58;
               case 53 -> 4;
               case 54 -> 34;
               case 55 -> 6;
               case 56 -> 38;
               case 57 -> 20;
               case 58 -> 11;
               case 59 -> 55;
               case 60 -> 9;
               case 61 -> 26;
               case 62 -> 56;
               default -> 16;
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

            u[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void l() {
      q[0] = "\u00147}UGL\u00147j\tKC\u000e|j\u0017KV\t\r:J\u001a";
      q[1] = ".(\u0012i !.(\u00055,.4c\u0005+,;3\u0012Qs{";
      q[2] = "KZD-\u0003BW@Fq\u0019VGC\r`\u001d^AFW-\u0018ZTD\rė";
      q[3] = "-8V`\u0013*1\"T<\t>!!\u001f-\u000e-'dD:\b31de'\f:0";
      q[4] = "i\u0010l!oOb\u001f}n\fBw\u0012r\u00059@f\u0001n).M";
      q[5] = "\u000bq=Z\u0019`\u0017k?\u0006\u0003t\u0007ht\u0017\u0007|\u0001m.Z\ne\r-\u001d\u0018\u0004w\u0005o)";
      q[6] = void.class;
      u[6] = "java/lang/Void";
      q[7] = "^\b\u0016\u0000U;@\u0000\fO\u0018!Z\n\u0015\u0013\t+Z\u001dN5\u0012#Q<\u000e\b\u000f";
      q[8] = long.class;
      u[8] = "java/lang/Long";
      q[9] = "$K$qDe8Q&-^q(Rm<Yb.\u00170:Bd\"W$qs~>T\u0010:Bd\"W$";
      q[10] = "-#WbZ\u001f19U>@\u000b!:\u001e/G\u0018'\u007fC)\\\u001e+?Wb{\u000f6%Y\"O";
      q[11] = "e+`NQ^n$q\u00010Pe/u[";
      q[12] = "I?\u0018\u000e}jU%\u001aRg~E&QCcvC#\u000b\u000efrV!Qû";
      q[13] = int.class;
      u[13] = "java/lang/Integer";
      q[14] = "Udp[#CI~r\u00079WY}9\u0016=__xc[8[Jz9ҫ";
      q[15] = "l\u0012\u007f\u00199\u0013\u00192t\u0016(\\d*g\u0011!\u0015\f";
      q[16] = "|\u001aFww&w\u0015W8\n>d\u0012^q";
      q[17] = "j&\u0001~),\u001f\u0006\nq8c~\b\u0001z<9\n";
      q[18] = "\u0017\u0016R\\\f[\u001c\u0019C\u0013nX\u0013\u0010";
      q[19] = ",\u001fLm`g0\u0005N1zs \u0006\u0005 ~{&\u0003_msb*C^*<W/\bF&|f\u0001\fX&";
      q[20] = ",zQ9\\L0`SeFX c\u0018tBP&fB9OI*&PrOM6zS9MV.eWyJ\u0017\"zQ9kW `WyZk&nSeKW m";
      q[21] = " o/#i)<u-\u007fs=,vfnw5*s<#z,&3.hz(:o-#s)+3\u0000x\u007f\u0019#x%hu(";
      q[22] = "`\new^+|\u0010g+D?l\u0013,:C,jVd<M*z\ngwe\u0018j\u0019v,^;L\u0017l?E9z\nc;@;";
      q[23] = "u\u0013m28b\\*q(:>F>a+q/A-gn,)Z+k.8b}:v46\"Id";
      q[24] = "4\u0015}\u0014%\f4\u0015jH)\u0003.^jV)\u0016)/>\u000e{\\";
      q[25] = "+Tn*@\u001f+TyvL\u00101\u001fyhL\u00056n(1\u001bG";
      q[26] = boolean.class;
      u[26] = "java/lang/Boolean";
      q[27] = "pj5\u001b^Wlp7GDC|s|V@Kzv&\u001bMRv67CILkk|[IVhw ^\u0002gi}<A|C|s7A";
      q[28] = "kI {EDkI7'IKq\u000279I^vsf`\u0011\u001b";
      q[29] = "1\u000eh]\u0012=6F`ZtȖ\u000b\bi\u0000\u0005%7[}\u001e\u000e";
      q[30] = "\u00007\u001f2g.[fD6\u001d=\u0007o\\Y\"h[\nDnz+[m\u0015pog`";
      q[31] = "Jbh\u0003}H\u0014a*y-\u0013\u001e`>.zMI8R@\u007fI\b<l\u0007=K\u001c";
      q[32] = "\b\u0003cwG0NDhu'0ZD]{C\"Z8<t\u0018fMGgqV#7";
      q[33] = "CDaO\u000b\u0017\u0013Q=\u00110\u0002\tDa\u0011Y\u0001s\u00198\r\b\f\f\u0018f\u0013\u000ee";
      q[34] = "42%ZQs \"/\u0011,f'-/\u0007WJ16!\u0019A@7++cFi=i;\u001bRy7\"F\u0002F`\"3v\u001cGu:P";
      q[35] = ">\u001d\u0001}}$f\u000f\ry\u000fae8\u0012/h{n\u0018\u007fyrx~\u0002NzpwbcB9jacRA;e}\u0002";
      q[36] = "Z.\u0013\u0019\u0000\u0011P$\fMqOV\"3A\u001aCV\"kJ\u0000RYeQX\tCD^";
      q[37] = "\u000657R8\u001a^';VJ_]\u000e(\u000f.BAKt\u0016/_[zw\u0014 C:v4\u000e6B\u000bu6\u0001*#";
      q[38] = "^\u0019u\u001c4VYQ}\u001bRĳd\u001cdB.LU\u001ffM2-\u000eCz\u001e/U\u001aSpUR";
      q[39] = "D\u0010\\XTE\u0003C\u0005\u0004m\u0015\u0013\\d_\b\u0017~\u001dE[\u0011\u001bO\u001eGT\rz";
      q[40] = "\u0018/ko`T\u0016|mi_\u0016\u001b#0m#\u0001\f\u0017<j#\r\u0010#*\u00160\u000f\f1#.9\u0012\u0015pQ*\"\u0000K3lg5\u000f\u0017L";
      q[41] = "h\u001a#\u001ff\u00040\b/\u001b\u0014A3$:[nFTY Ch\\eZ\"Lt=i\u00198Zu\fj\u001b7F\u0014";
      q[42] = ",P,/o\rk\u0003usVH{\u001b%5V\u000ek\fu6kC|\u0003)I";
      q[43] = "4\u001c\u0005G4p T\u0016\u0013L3YG\u001aOub!S\nE>\u001f3O\u001b\u00151g'_\u0011^L";
      q[44] = "z<a\u0016 _*)=H\u001bi\r\u0016O.+A+h;\\{Tw6";
      q[45] = "+l\u0001*r\u0003s~\r.\u0000FpW\u001eu}Fzi\u007f.}_ksN-\u007fPw\u0012BneFv#AljZ\u0017";
      q[46] = "?v\u0007\\,<8=\u0018LH=<03[3-+-\u0007J)!7L\u0015T+\u007f,4\u0001D!4Qp\u0002Zu9l=\u0015U)F";
      q[47] = "\u0013Y=\u0016pS\u0014\u00115\u0011\u0016Ը)[aIp\u0011\u0016\u001c2\u0010,";
      q[48] = "P)%^\u001b]\b;)Zi$+\n\u0001<iX\u0012)b\u0015P\u0000\u0000%f";
      q[49] = "l\u001ak='\u00174\bg9Uk\u0011 QE\u000ec\u001b#SH\u000e.l\u001ak='\u00174\bg9";
      q[50] = "A{;J8FF33M^T{x=@c\u0006\u001e1o\u001fe=@)fLeX\t{9J^";
      q[51] = "o\u0005Z\"'w7\u0017V&U\u000b\u0012=yG\u0018\u0015SGZel<j\u001fHih";
      q[52] = ",/5Dh<8#*@\u0006ΩEz,\u0003g2ys>@mV";
      q[53] = "0)'B8Q$9-\tEG=1!\u00129)0)'B8Q$9-\tEC'(=\u0018\u007f[d6'{/K9r9\u0003;[39D";
      q[54] = "O\t+ZCh\u0014\u000b9S/<\u001fu{L\u0015#JO%OW";
      q[55] = "u&8q\u0001p$1#6bjw<' %z\u001ee'(\u001eu/f%'\u0002\u0014u&8q\u0001p$1#6b";
      q[56] = "C[X?\u0019B\u0012EMs\"JNGd>XDET?(@F\u001aFG<PLQ;";
      q[57] = "Htj\rV\u007f\u001ah}\u0014(b$ro\u0010\u00113\\f\u007f\u001aZNNznJU6Zjd\u0001(";
   }

   private static Class T(long var0, long var2) {
      Class var5 = null;
      int var4 = S(var0, var2);
      Object var6 = q[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(u[var4]);
            q[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field w(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field x(Class var0, String var1, Class var2) {
      Field var3 = w(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = x(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field U(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = T(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = w(var12, var10, var11);
            if (var13 != null) {
               q[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = x(var14[var15], var10, var11);
                  if (var13 != null) {
                     q[var4] = var13;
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
               var12 = T(776357637822821L, 0L);
            }
         }
      }
   }

   private static Method w(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method x(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = w(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = x(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method V(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = T(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = w(var23, var10, var15, var13, var14);
            if (var26 != null) {
               q[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = T(776357637822821L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = x(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     q[var4] = var19;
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
               var23 = T(776357637822821L, 0L);
            }
         }
      }
   }

   private static MethodHandle l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 216 && var8 != 208 && var8 != 'f' && var8 != 'h') {
            var11 = V(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 255) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 248) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = U(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 216) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 208) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'f') {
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

   private static Object l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = l(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("l".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_600418" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
