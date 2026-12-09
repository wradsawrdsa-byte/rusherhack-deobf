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
import org.rusherhack.client.api.events.render.EventRenderEntity$Nametag;
import org.rusherhack.client.api.events.render.EventRenderEntity$Nametag$Check;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_F870FC extends ToggleableModule {
   public static Module_F870FC Ʋ;
   private final BooleanSetting ʵ;
   private static final long a = C_D10D50.a(1100086204234824851L, 5938445046615066083L, MethodHandles.lookup().lookupClass()).a(6729127979949L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[45];
   private static final String[] g = new String[45];

   public Module_F870FC() {
      long var1 = a ^ 5531785746436L;
      int var10001 = 4 ^ 5;
      short var10005 = 25809;
      long var10006 = 3592496245651410727L ^ var1;
      short var9 = 14675;
      long var10007 = 4005845022676636324L ^ var1;
      String var10 = C_A4B63F.U("Tells you the identity of who tamed a mob");
      var10007 = 7645799943733647902L;
      super("MobOwner", var10, ModuleCategory.WORLD);
      short var11 = 23063;
      var10007 = 5385615754337530339L ^ var1;
      var10007 = 7645494126528144534L;
      int var15 = 3 >> 1;
      int var10009 = 3 >> 1;
      long var10008 = 7644208474225671319L;
      this.ʵ = new BooleanSetting("MobOwner", Boolean.valueOf((boolean)var15));
      long var10003 = 7645041036540490171L;
      Ʋ = this;
      boolean var4 = true;
      Setting[] var3 = new Setting[var10001];
      boolean var5 = true;
      int var6 = 2 & 5;
      boolean var7 = true;
      long var8 = 7645118073961815253L;
      var3[var6] = this.ʵ;
      d<"j">(this, var3, 7644971632275578074L, var1);
   }

   @Subscribe
   private void Ӄ(EventRenderEntity$Nametag$Check param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_F870FC.a J
      // 03: ldc2_w 24598008337441
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2752125231113338309
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: astore 6
      // 16: aload 1
      // 17: ldc2_w 2755686934146209640
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: invokevirtual org/rusherhack/client/api/events/render/EventRenderEntity$Nametag$Check.getEntity ()Lnet/minecraft/class_1297;
      // 20: dup
      // 21: astore 0
      // 22: instanceof net/minecraft/class_6025
      // 25: aload 4
      // 27: ifnull b6
      // 2a: ifeq 92
      // 2d: goto 3d
      // 30: ldc2_w 2756117930302412460
      // 33: lload 2
      // 34: pop2
      // 35: pop2
      // 36: checkcast net/minecraft/class_151
      // 39: invokestatic org/rusherhack/client/impl/Module_F870FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c: athrow
      // 3d: aload 0
      // 3e: aload 4
      // 40: ifnull 9e
      // 43: goto 53
      // 46: ldc2_w 2756117930302412460
      // 49: lload 2
      // 4a: pop2
      // 4b: pop2
      // 4c: checkcast net/minecraft/class_151
      // 4f: invokestatic org/rusherhack/client/impl/Module_F870FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 52: athrow
      // 53: checkcast net/minecraft/class_6025
      // 56: ldc2_w 2751813385648356203
      // 59: lload 2
      // 5a: pop2
      // 5b: pop2
      // 5c: invokeinterface net/minecraft/class_6025.method_66287 ()Lnet/minecraft/class_10583; 1
      // 61: ifnull 92
      // 64: goto 74
      // 67: ldc2_w 2756117930302412460
      // 6a: lload 2
      // 6b: pop2
      // 6c: pop2
      // 6d: checkcast net/minecraft/class_151
      // 70: invokestatic org/rusherhack/client/impl/Module_F870FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 73: athrow
      // 74: aload 1
      // 75: bipush 4
      // 76: bipush 5
      // 77: ixor
      // 78: dup
      // 79: dup
      // 7a: pop2
      // 7b: ldc2_w 2755206984715862254
      // 7e: lload 2
      // 7f: pop2
      // 80: pop2
      // 81: invokevirtual org/rusherhack/client/api/events/render/EventRenderEntity$Nametag$Check.setShouldShowName (Z)V
      // 84: return
      // 85: ldc2_w 2756117930302412460
      // 88: lload 2
      // 89: pop2
      // 8a: pop2
      // 8b: checkcast net/minecraft/class_151
      // 8e: invokestatic org/rusherhack/client/impl/Module_F870FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 91: athrow
      // 92: aload 1
      // 93: ldc2_w 2755686934146209640
      // 96: lload 2
      // 97: pop2
      // 98: pop2
      // 99: invokevirtual org/rusherhack/client/api/events/render/EventRenderEntity$Nametag$Check.getEntity ()Lnet/minecraft/class_1297;
      // 9c: dup
      // 9d: astore 0
      // 9e: aload 4
      // a0: ifnull ba
      // a3: instanceof net/minecraft/class_1684
      // a6: goto b6
      // a9: ldc2_w 2756117930302412460
      // ac: lload 2
      // ad: pop2
      // ae: pop2
      // af: checkcast net/minecraft/class_151
      // b2: invokestatic org/rusherhack/client/impl/Module_F870FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b5: athrow
      // b6: ifeq f8
      // b9: aload 0
      // ba: checkcast net/minecraft/class_1684
      // bd: astore 5
      // bf: aload 6
      // c1: ldc2_w 2755632570966921456
      // c4: lload 2
      // c5: pop2
      // c6: pop2
      // c7: getfield org/rusherhack/client/impl/Module_F870FC.ʵ Lorg/rusherhack/core/setting/BooleanSetting;
      // ca: ldc2_w 2751977403105243461
      // cd: lload 2
      // ce: pop2
      // cf: pop2
      // d0: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // d3: checkcast java/lang/Boolean
      // d6: ldc2_w 2755837464136172240
      // d9: lload 2
      // da: pop2
      // db: pop2
      // dc: invokevirtual java/lang/Boolean.booleanValue ()Z
      // df: ifeq f8
      // e2: aload 5
      // e4: checkcast org/rusherhack/client/api/accessors/entity/IMixinProjectile
      // e7: astore 0
      // e8: aload 1
      // e9: bipush 3
      // ea: bipush 1
      // eb: ishr
      // ec: dup
      // ed: dup
      // ee: pop2
      // ef: ldc2_w 2755206984715862254
      // f2: lload 2
      // f3: pop2
      // f4: pop2
      // f5: invokevirtual org/rusherhack/client/api/events/render/EventRenderEntity$Nametag$Check.setShouldShowName (Z)V
      // f8: return
   }

   @Subscribe
   private void ɉ(EventRenderEntity$Nametag param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_F870FC.a J
      // 003: ldc2_w 105462780550142
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -1590110532881829350
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 1
      // 017: ldc2_w -1589930924253552385
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/client/api/events/render/EventRenderEntity$Nametag.getEntity ()Lnet/minecraft/class_1297;
      // 020: dup
      // 021: astore 0
      // 022: instanceof net/minecraft/class_6025
      // 025: aload 4
      // 027: ifnull 0ef
      // 02a: ifeq 0cb
      // 02d: goto 03d
      // 030: ldc2_w -1593998211501237901
      // 033: lload 2
      // 034: pop2
      // 035: pop2
      // 036: checkcast net/minecraft/class_151
      // 039: invokestatic org/rusherhack/client/impl/Module_F870FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03c: athrow
      // 03d: aload 0
      // 03e: aload 4
      // 040: ifnull 0d7
      // 043: goto 053
      // 046: ldc2_w -1593998211501237901
      // 049: lload 2
      // 04a: pop2
      // 04b: pop2
      // 04c: checkcast net/minecraft/class_151
      // 04f: invokestatic org/rusherhack/client/impl/Module_F870FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 052: athrow
      // 053: checkcast net/minecraft/class_6025
      // 056: dup
      // 057: astore 5
      // 059: ldc2_w -1590001548327193420
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: invokeinterface net/minecraft/class_6025.method_66287 ()Lnet/minecraft/class_10583; 1
      // 064: ifnull 0cb
      // 067: aload 1
      // 068: aload 5
      // 06a: ldc2_w -1590001548327193420
      // 06d: lload 2
      // 06e: pop2
      // 06f: pop2
      // 070: invokeinterface net/minecraft/class_6025.method_66287 ()Lnet/minecraft/class_10583; 1
      // 075: ldc2_w -1590255162259258389
      // 078: lload 2
      // 079: pop2
      // 07a: pop2
      // 07b: invokevirtual net/minecraft/class_10583.method_66263 ()Ljava/util/UUID;
      // 07e: ldc2_w -1593585762322546023
      // 081: lload 2
      // 082: pop2
      // 083: pop2
      // 084: invokevirtual java/util/UUID.toString ()Ljava/lang/String;
      // 087: ldc2_w -1590124921850310686
      // 08a: lload 2
      // 08b: pop2
      // 08c: pop2
      // 08d: checkcast java/lang/String
      // 090: invokestatic org/rusherhack/client/C_FB8FB9.ձ (Ljava/lang/String;)Ljava/lang/String;
      // 093: sipush 3144
      // 096: ldc2_w 4898823070790837319
      // 099: lload 2
      // 09a: lxor
      // 09b: pop2
      // 09c: pop
      // 09d: ldc "Owned by "
      // 09f: swap
      // 0a0: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 0a5: ldc2_w -1593832327990741839
      // 0a8: lload 2
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: checkcast java/lang/String
      // 0ae: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 0b1: ldc2_w -1594075073410602850
      // 0b4: lload 2
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: checkcast net/minecraft/class_2561
      // 0ba: invokevirtual org/rusherhack/client/api/events/render/EventRenderEntity$Nametag.setDisplayName (Lnet/minecraft/class_2561;)V
      // 0bd: return
      // 0be: ldc2_w -1593998211501237901
      // 0c1: lload 2
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: checkcast net/minecraft/class_151
      // 0c7: invokestatic org/rusherhack/client/impl/Module_F870FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ca: athrow
      // 0cb: aload 1
      // 0cc: ldc2_w -1589930924253552385
      // 0cf: lload 2
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: invokevirtual org/rusherhack/client/api/events/render/EventRenderEntity$Nametag.getEntity ()Lnet/minecraft/class_1297;
      // 0d5: dup
      // 0d6: astore 0
      // 0d7: aload 4
      // 0d9: ifnull 0f3
      // 0dc: instanceof net/minecraft/class_1684
      // 0df: goto 0ef
      // 0e2: ldc2_w -1593998211501237901
      // 0e5: lload 2
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: checkcast net/minecraft/class_151
      // 0eb: invokestatic org/rusherhack/client/impl/Module_F870FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ee: athrow
      // 0ef: ifeq 1ae
      // 0f2: aload 0
      // 0f3: checkcast net/minecraft/class_1684
      // 0f6: astore 5
      // 0f8: aload 6
      // 0fa: ldc2_w -1593517198634901713
      // 0fd: lload 2
      // 0fe: pop2
      // 0ff: pop2
      // 100: getfield org/rusherhack/client/impl/Module_F870FC.ʵ Lorg/rusherhack/core/setting/BooleanSetting;
      // 103: ldc2_w -1589852668885221734
      // 106: lload 2
      // 107: pop2
      // 108: pop2
      // 109: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 10c: checkcast java/lang/Boolean
      // 10f: ldc2_w -1593717746484245233
      // 112: lload 2
      // 113: pop2
      // 114: pop2
      // 115: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 118: ifeq 1ae
      // 11b: aload 5
      // 11d: checkcast org/rusherhack/client/api/accessors/entity/IMixinProjectile
      // 120: dup
      // 121: astore 0
      // 122: ldc2_w -1594138732056334044
      // 125: lload 2
      // 126: pop2
      // 127: pop2
      // 128: invokeinterface org/rusherhack/client/api/accessors/entity/IMixinProjectile.getOwner ()Lnet/minecraft/class_10583; 1
      // 12d: aload 4
      // 12f: ifnull 161
      // 132: ifnull 1ae
      // 135: goto 145
      // 138: ldc2_w -1593998211501237901
      // 13b: lload 2
      // 13c: pop2
      // 13d: pop2
      // 13e: checkcast net/minecraft/class_151
      // 141: invokestatic org/rusherhack/client/impl/Module_F870FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 144: athrow
      // 145: aload 0
      // 146: ldc2_w -1594138732056334044
      // 149: lload 2
      // 14a: pop2
      // 14b: pop2
      // 14c: invokeinterface org/rusherhack/client/api/accessors/entity/IMixinProjectile.getOwner ()Lnet/minecraft/class_10583; 1
      // 151: goto 161
      // 154: ldc2_w -1593998211501237901
      // 157: lload 2
      // 158: pop2
      // 159: pop2
      // 15a: checkcast net/minecraft/class_151
      // 15d: invokestatic org/rusherhack/client/impl/Module_F870FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 160: athrow
      // 161: ldc2_w -1590255162259258389
      // 164: lload 2
      // 165: pop2
      // 166: pop2
      // 167: invokevirtual net/minecraft/class_10583.method_66263 ()Ljava/util/UUID;
      // 16a: astore 5
      // 16c: aload 1
      // 16d: aload 5
      // 16f: ldc2_w -1593585762322546023
      // 172: lload 2
      // 173: pop2
      // 174: pop2
      // 175: invokevirtual java/util/UUID.toString ()Ljava/lang/String;
      // 178: ldc2_w -1590124921850310686
      // 17b: lload 2
      // 17c: pop2
      // 17d: pop2
      // 17e: checkcast java/lang/String
      // 181: invokestatic org/rusherhack/client/C_FB8FB9.ձ (Ljava/lang/String;)Ljava/lang/String;
      // 184: sipush 13890
      // 187: ldc2_w 6021562139535072843
      // 18a: lload 2
      // 18b: lxor
      // 18c: pop2
      // 18d: pop
      // 18e: ldc "Thrown by "
      // 190: swap
      // 191: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 196: ldc2_w -1593832327990741839
      // 199: lload 2
      // 19a: pop2
      // 19b: pop2
      // 19c: checkcast java/lang/String
      // 19f: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 1a2: ldc2_w -1594075073410602850
      // 1a5: lload 2
      // 1a6: pop2
      // 1a7: pop2
      // 1a8: checkcast net/minecraft/class_2561
      // 1ab: invokevirtual org/rusherhack/client/api/events/render/EventRenderEntity$Nametag.setDisplayName (Lnet/minecraft/class_2561;)V
      // 1ae: return
   }

   static {
      b();
      long var0 = a ^ 37564943274795L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[5];
      int var7 = 0;
      String var6 = "\u0003\u0083\u001f,uxá_þm<'ËÂZ¼Î¦\u009dð!÷Ww;ÌÁ\u007f$Â\u001bÆG°\u0083\u0016\u008334\u0087¶û>\u00ad\u0001`»©íSr9Ö¦ni¸\u0095¹\u0011am\u0011}¨rÔÜI\u000fÄµ\u0089\u0088£µ(²fM \u0019ZT6\r\u001có~@Ú¨ \f\u0086Ä\"î->·¦§.ìm¿ÄvkoúW F= à¶ÒÍµ\u0086é©µ¹Qó\u001d\u001dØ\u008d=Ë\u000bª\u008fsAL\u0082ZF\u0094}";
      int var8 = "\u0003\u0083\u001f,uxá_þm<'ËÂZ¼Î¦\u009dð!÷Ww;ÌÁ\u007f$Â\u001bÆG°\u0083\u0016\u008334\u0087¶û>\u00ad\u0001`»©íSr9Ö¦ni¸\u0095¹\u0011am\u0011}¨rÔÜI\u000fÄµ\u0089\u0088£µ(²fM \u0019ZT6\r\u001có~@Ú¨ \f\u0086Ä\"î->·¦§.ìm¿ÄvkoúW F= à¶ÒÍµ\u0086é©µ¹Qó\u001d\u001dØ\u008d=Ë\u000bª\u008fsAL\u0082ZF\u0094}"
         .length();
      char var5 = 'P';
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
                     c = new String[5];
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

                  var6 = "Å\u0015\u0016L\u0098eè ^o®\\ÚýJ\\\u0018´\u008a¼GÅSÏ\u0099\u001bþ\u009cÎC2o\u0093\u001e?~áÂ(2B";
                  var8 = "Å\u0015\u0016L\u0098eè ^o®\\ÚýJ\\\u0018´\u008a¼GÅSÏ\u0099\u001bþ\u009cÎC2o\u0093\u001e?~áÂ(2B".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 485;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_F870FC", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_F870FC" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 1 -> 39;
               case 2 -> 8;
               case 3 -> 61;
               case 4 -> 18;
               case 5 -> 53;
               case 6 -> 55;
               case 7 -> 29;
               case 8 -> 24;
               case 9 -> 13;
               case 10 -> 11;
               case 11 -> 34;
               case 12 -> 40;
               case 13 -> 2;
               case 14 -> 45;
               case 15 -> 33;
               case 16 -> 16;
               case 17 -> 42;
               case 18 -> 36;
               case 19 -> 60;
               case 20 -> 3;
               case 21 -> 25;
               case 22 -> 10;
               case 23 -> 57;
               case 24 -> 47;
               case 25 -> 20;
               case 26 -> 27;
               case 27 -> 37;
               case 28 -> 14;
               case 29 -> 4;
               case 30 -> 21;
               case 31 -> 0;
               case 32 -> 52;
               case 33 -> 63;
               case 34 -> 58;
               case 35 -> 7;
               case 36 -> 43;
               case 37 -> 19;
               case 38 -> 23;
               case 39 -> 48;
               case 40 -> 54;
               case 41 -> 22;
               case 42 -> 44;
               case 43 -> 26;
               case 44 -> 9;
               case 45 -> 28;
               case 46 -> 1;
               case 47 -> 49;
               case 48 -> 6;
               case 49 -> 5;
               case 50 -> 41;
               case 51 -> 32;
               case 52 -> 15;
               case 53 -> 59;
               case 54 -> 38;
               case 55 -> 62;
               case 56 -> 46;
               case 57 -> 31;
               case 58 -> 12;
               case 59 -> 17;
               case 60 -> 56;
               case 61 -> 51;
               case 62 -> 30;
               default -> 35;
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
      f[0] = "TP\f.\u001d\n__\u001daq\tQ]\u001f.]";
      f[1] = boolean.class;
      g[1] = "java/lang/Boolean";
      f[2] = "s8\u001an^\u007fo\"\u00182Dk\u007f!S#Cxyd\u001e/Ag}$\u0019noeq'\u001c.H_h#\u00113";
      f[3] = "f\r\u0002\u0006\u0002Ym\u0002\u0013I\u007fA~\u0005\u001a\u0000";
      f[4] = "P+*-uDL1(qoP\\2c`kXZ79-fAVw+ffEJ+(-j^[,!f)|P=8obr^-(dhCF";
      f[5] = "u.dobqi4f3xey7-\"|m\u007f2woqtsre$qpo.fo}k~)o$>Iu8v-u";
      f[6] = "&M\u000b\u0003(\b\u000ft\u0017\u0019*T\u0015`\u0007\u001aaE\u0012s\u0001_<C\tu\r\u001f(\b.d\u0010\u0005&H\u001a:";
      f[7] = void.class;
      g[7] = "java/lang/Void";
      f[8] = "t}4#\u0000Dhg6\u007f\u001aPxd}n\u001eX~a'#\u001b\\kc}ѳ";
      f[9] = "P\u0007\u00173!xL\u001d\u0015o;l\\\u001e^~<\u007fZ[\u0003x'yV\u001b\u00173\u0011bP\u0019\u0015|=^Z\u0001\u0004t=j";
      f[10] = "Wu&o\u00172Wu13\u001b=M>1-\u001b(JOcqOc\n";
      f[11] = "-t.\u0018k\"3|4W\u0010\u0002\u000eQ";
      f[12] = "Ys\u0004\u0005\"gEi\u0006Y8sUjMH<{So\u0017\u0005̫";
      f[13] = "\u001a2P\u001fA=\u0006(RC[)\u0016+\u0019R_!\u0010.C\u001fZ%\u0005,\u0019ơ";
      f[14] = "by\u0007/\\\t\u0017Y\f MFjA\u001f'D\u000f\u0002";
      f[15] = "0\t!\u0012\u0003d0\t6N\u000fk*B6P\u000f~-3c\f\\8";
      f[16] = "ax\u001e<a}}b\u001c`{imaWq\u007fakd\r<rxg$\u001cdvfzyW`vfjo\u000b<V~kd\r@vfjo\u000bW}|g~\u00006]ico\rst";
      f[17] = "OB)6!TOB>j-[U\t>t-NRxl*u\n";
      f[18] = "*:8,U46 :pO &#qaH3 f,gS5,&8,t$1<6l@";
      f[19] = "JOl^\u001a\u001fA@}\u0011{\u0011JKyK";
      f[20] = "]*Z\u0007e.A0X[\u007f:Q3\u0013J{2W6I\u0007v+[v\\Jt>A+R[duW6I@c\"\u001c\u0011p@o2\\\bOF}>Q,TEr";
      f[21] = "ZZ!\u0002\\:ZZ6^P5@\u00116@P G`g\u0019\u0007b";
      f[22] = "\\\u007f\u001e\u007fp\t\\\u007f\t#|\u0006F4\t=|\u0013AE[d,";
      f[23] = "\u0014EZ\u0011w-\u0014EMM{\"\u000e\u000eMS{7\t\u007f\u001b\r/t";
      f[24] = "N`<z_\u000fRz>&E\u001bByu7A\u0013D|/zL\nH<>\"H\u0014Uau&H\u0014Ew)zh\fD|/\u0006H\u0014Ew)\u0011C\u000eHf\"pc\u001bLw/5J^bz>7F";
      f[25] = "\u0015\u0004_KZ#HSR\u001b\"4G\u0017N\u0013N\u0006\u0014U\u0014J\u0019Q\u001aUHO\\6L\u0001KK\"";
      f[26] = "Uf/E}-_l*M\u0013Ԩe.>Dv [s6\u0007iQ_\u007f.Zbo\u0002wmE\u0013";
      f[27] = "k nbc}*\u007f+.\u0006˹Z&k0cy'296cA";
      f[28] = "$9A\u0006!\t?;G\u0016\u0010W 5\u001d\u001d|eswGJ/2r&\fEh@/q\u0001\u0015\u0010";
      f[29] = "Y\u0006\"V\u0015\u001cNLdTe\u0015^A\u0011K\u0019\u001bOL\\F\fCOWm\u001c\b\nN=";
      f[30] = "\rk.\ft%\u000bk'\u0005\u001a1\u000bv\u001f\u0014~#\u000b\n-\u001fq/Vkp\u001bz2f";
      f[31] = "\tyJBM=\u001fjO}\f3\nf\\:\u001cZ\u0017c\u000bBI&VpC}\u00158\u0015$\u000e\u001a\u0003+\u0010\u001b";
      f[32] = "\rSm>R.\u000b\u000e96ni7Q<#\u000b4\t\f4`\u0014E\r\u0000,=\u001f{P\bo\"n";
      f[33] = "_it\u001d\u007f\u0000\u000b0oF\u0014P_,BYrRHP:Ie\u0000J\"g\u001ehP2";
      f[34] = "\u0004_xy\u001e4\u0013\u0015>{n)\u0003\u0018Jc\u0015*\n\rwD\u00077\u0003dka\b2^\u001ail\u0002,nXvc\u00000\n\u0014g`\u0010R";
      f[35] = "\u0011WYa%\u000eW\u001cG\"K\u001c/\u0000_` \u0012V\u000f\u000b(4uA\u0007\u000e3,\fNSF'K";
      f[36] = "\\kET\u0016{\u0005&HE+\u0018!Ap`+}\u0016jL\u0011\u0017$[g]";
      f[37] = "}\u0011\u000e,XUwVC7;WpSs8GYa^>5R\u0001aE\u000foVH`/";
      f[38] = "\u000bm}M7X\t`wS\u0007C\u000br{JkqZ5'\u0012?&\\e`Hv\u0018\u0001m#W\u0007I\u0002a'N~]\nr -";
      f[39] = "*R#\u000e\u001c&<A&1I&*T5XE\u001f$T%\\#85\ng\n_y&BX";
      f[40] = "\b9\u0013Z)S\b8\\EDU^)\u0003X8BI\u001d\u000f_8NU)\u0019#xA\u0002(Y]:VP*b\u001f4N]$\u0006S%MMF";
      f[41] = "k\u0015WN>\f=ATJ@\u0017<pM\u000f!\r4+\u000b\u001e;\u000e*\u0015V\u0016x\u0011[";
      f[42] = "\u001bUk7\u0002M]\u001eutlʋ%Rbl]OY\u0002\u007fk]";
      f[43] = "{rv%ru=9hf\u001cƴEu s%`>3kmf";
      f[44] = "\\RfQG]V\u0015+J$KQ\u0010\rCCMX\u0000\rCCOz\u00053N$IDVi\u0018X\bW\u001eV\u001fTQR\u000e2SERBl";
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
               var12 = D(1374895419912481L, 0L);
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
               var23 = D(1374895419912481L, 0L);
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
               var23 = D(1374895419912481L, 0L);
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
         if (var8 != 186 && var8 != 170 && var8 != 165 && var8 != 'w') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'j') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'v') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 186) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 170) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 165) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_F870FC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
