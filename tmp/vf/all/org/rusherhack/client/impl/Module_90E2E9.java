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
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_90E2E9 extends ToggleableModule {
   private boolean þ;
   private final BooleanSetting Ӝ;
   private final BooleanSetting ɩ;
   private static final long a = C_D10D50.a(6384132594464378412L, -768945000221233735L, MethodHandles.lookup().lookupClass()).a(151715563557181L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[50];
   private static final String[] g = new String[50];

   public Module_90E2E9() {
      long var1 = a ^ 84910740583772L;
      short var10005 = 23263;
      long var10006 = 3230462369002148754L ^ var1;
      short var11 = 23680;
      long var10007 = 4690719873123472846L ^ var1;
      var10007 = 6180666460866034475L;
      super("AntiQuit", "Prevents accidental disconnects and game closes", ModuleCategory.MISC);
      short var12 = 5500;
      var10007 = 1145868352842374195L ^ var1;
      var10007 = 6181249334861534703L;
      int var19 = 3 >> 1;
      int var10009 = 3 >> 1;
      long var10008 = 6181129174986478822L;
      this.Ӝ = new BooleanSetting("Disconnect", Boolean.valueOf((boolean)var19));
      var10005 = 12774;
      var10006 = 4890218702107261103L ^ var1;
      var10006 = 6181391605542304005L;
      int var15 = 2 ^ 3;
      int var21 = 2 ^ 3;
      var10007 = 6181129174986478822L;
      this.ɩ = new BooleanSetting("GameClose", Boolean.valueOf((boolean)var15));
      int var10003 = 1;
      Setting[] var10001 = new Setting[2];
      var10003 = (boolean)1;
      var10003 = 3 & 4;
      int var7 = 1;
      long var8 = 6180622684494847095L;
      var10001[var10003] = this.Ӝ;
      var10003 = 3 & 5;
      var7 = 3 & 5;
      long var10 = 6180320391816336091L;
      var10001[var10003] = this.ɩ;
      d<"x">(this, var10001, 6180542727632795004L, var1);
   }

   @Subscribe(
      stage = Stage.PRE
   )
   private void Т(EventQuit param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_90E2E9.a J
      // 003: ldc2_w 15418008237594
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -7597972029233049684
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w -7600628497163802361
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_90E2E9.þ Z
      // 021: iload 4
      // 023: ifeq 057
      // 026: ifeq 03a
      // 029: goto 039
      // 02c: ldc2_w -7598093622453233877
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/Module_90E2E9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: return
      // 03a: ldc2_w -7601679741371613636
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: getstatic org/rusherhack/client/impl/C_BCB0AD.v [I
      // 043: aload 1
      // 044: ldc2_w -7597681843235846367
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: invokevirtual org/rusherhack/client/api/events/client/EventQuit.getReason ()Lorg/rusherhack/client/api/events/client/EventQuit$Reason;
      // 04d: ldc2_w -7602074225409545919
      // 050: lload 2
      // 051: pop2
      // 052: pop2
      // 053: invokevirtual java/lang/Enum.ordinal ()I
      // 056: iaload
      // 057: lookupswitch 440 2 1 25 2 246
      // 070: aload 5
      // 072: bipush 0
      // 073: ifne 14a
      // 076: ldc2_w -7601028706686361807
      // 079: lload 2
      // 07a: pop2
      // 07b: pop2
      // 07c: getfield org/rusherhack/client/impl/Module_90E2E9.Ӝ Lorg/rusherhack/core/setting/BooleanSetting;
      // 07f: ldc2_w -7601569476073855744
      // 082: lload 2
      // 083: pop2
      // 084: pop2
      // 085: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 088: checkcast java/lang/Boolean
      // 08b: ldc2_w -7601125720349808271
      // 08e: lload 2
      // 08f: pop2
      // 090: pop2
      // 091: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 094: ifne 0b5
      // 097: goto 0a7
      // 09a: ldc2_w -7598093622453233877
      // 09d: lload 2
      // 09e: pop2
      // 09f: pop2
      // 0a0: checkcast net/minecraft/class_151
      // 0a3: invokestatic org/rusherhack/client/impl/Module_90E2E9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a6: athrow
      // 0a7: return
      // 0a8: ldc2_w -7598093622453233877
      // 0ab: lload 2
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: checkcast net/minecraft/class_151
      // 0b1: invokestatic org/rusherhack/client/impl/Module_90E2E9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b4: athrow
      // 0b5: aload 1
      // 0b6: bipush 5
      // 0b7: bipush 2
      // 0b8: ishr
      // 0b9: dup
      // 0ba: dup
      // 0bb: pop2
      // 0bc: ldc2_w -7601477095839782936
      // 0bf: lload 2
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 0c5: ldc2_w -7600582717744994264
      // 0c8: lload 2
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ce: ldc2_w -7601276369864121281
      // 0d1: lload 2
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 0d7: checkcast net/minecraft/class_433
      // 0da: astore 0
      // 0db: ldc2_w -7600582717744994264
      // 0de: lload 2
      // 0df: pop2
      // 0e0: pop2
      // 0e1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0e4: new net/minecraft/class_410
      // 0e7: dup
      // 0e8: aload 5
      // 0ea: aload 0
      // 0eb: invokedynamic accept (Lorg/rusherhack/client/impl/Module_90E2E9;Lnet/minecraft/class_433;)Lit/unimi/dsi/fastutil/booleans/BooleanConsumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Z)V, org/rusherhack/client/impl/Module_90E2E9.lambda$onQuitRequest$0 (Lnet/minecraft/class_433;Z)V, (Z)V ]
      // 0f0: sipush 23113
      // 0f3: ldc2_w 4835675661763383363
      // 0f6: lload 2
      // 0f7: lxor
      // 0f8: pop2
      // 0f9: pop
      // 0fa: ldc "[rusherhack] AntiQuit"
      // 0fc: ldc2_w -7598004983800637783
      // 0ff: lload 2
      // 100: pop2
      // 101: pop2
      // 102: checkcast java/lang/String
      // 105: pop
      // 106: ldc "[rusherhack] AntiQuit"
      // 108: ldc2_w -7601921582251619550
      // 10b: lload 2
      // 10c: pop2
      // 10d: pop2
      // 10e: checkcast java/lang/String
      // 111: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 114: sipush 5981
      // 117: ldc2_w 3197554491711085907
      // 11a: lload 2
      // 11b: lxor
      // 11c: pop2
      // 11d: pop
      // 11e: ldc_w "Are you sure you want to disconnect?"
      // 121: ldc2_w -7597865221124851133
      // 124: lload 2
      // 125: pop2
      // 126: pop2
      // 127: checkcast java/lang/String
      // 12a: pop
      // 12b: ldc_w "Are you sure you want to disconnect?"
      // 12e: ldc2_w -7601921582251619550
      // 131: lload 2
      // 132: pop2
      // 133: pop2
      // 134: checkcast java/lang/String
      // 137: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 13a: invokespecial net/minecraft/class_410.<init> (Lit/unimi/dsi/fastutil/booleans/BooleanConsumer;Lnet/minecraft/class_2561;Lnet/minecraft/class_2561;)V
      // 13d: ldc2_w -7601402559164410385
      // 140: lload 2
      // 141: pop2
      // 142: pop2
      // 143: checkcast net/minecraft/class_437
      // 146: invokevirtual net/minecraft/class_310.method_1507 (Lnet/minecraft/class_437;)V
      // 149: return
      // 14a: goto 072
      // 14d: aload 5
      // 14f: ldc2_w -7601324539742514787
      // 152: lload 2
      // 153: pop2
      // 154: pop2
      // 155: getfield org/rusherhack/client/impl/Module_90E2E9.ɩ Lorg/rusherhack/core/setting/BooleanSetting;
      // 158: ldc2_w -7601569476073855744
      // 15b: lload 2
      // 15c: pop2
      // 15d: pop2
      // 15e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 161: checkcast java/lang/Boolean
      // 164: ldc2_w -7601125720349808271
      // 167: lload 2
      // 168: pop2
      // 169: pop2
      // 16a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 16d: ifne 17e
      // 170: return
      // 171: ldc2_w -7598093622453233877
      // 174: lload 2
      // 175: pop2
      // 176: pop2
      // 177: checkcast net/minecraft/class_151
      // 17a: invokestatic org/rusherhack/client/impl/Module_90E2E9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17d: athrow
      // 17e: aload 1
      // 17f: bipush 3
      // 180: bipush 5
      // 181: iand
      // 182: dup
      // 183: dup
      // 184: pop2
      // 185: ldc2_w -7601477095839782936
      // 188: lload 2
      // 189: pop2
      // 18a: pop2
      // 18b: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 18e: ldc2_w -7600582717744994264
      // 191: lload 2
      // 192: pop2
      // 193: pop2
      // 194: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 197: ldc2_w -7601276369864121281
      // 19a: lload 2
      // 19b: pop2
      // 19c: pop2
      // 19d: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 1a0: astore 0
      // 1a1: ldc2_w -7600582717744994264
      // 1a4: lload 2
      // 1a5: pop2
      // 1a6: pop2
      // 1a7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1aa: new net/minecraft/class_410
      // 1ad: dup
      // 1ae: aload 5
      // 1b0: aload 0
      // 1b1: invokedynamic accept (Lorg/rusherhack/client/impl/Module_90E2E9;Lnet/minecraft/class_437;)Lit/unimi/dsi/fastutil/booleans/BooleanConsumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Z)V, org/rusherhack/client/impl/Module_90E2E9.lambda$onQuitRequest$1 (Lnet/minecraft/class_437;Z)V, (Z)V ]
      // 1b6: sipush 9135
      // 1b9: ldc2_w 7662685826606786979
      // 1bc: lload 2
      // 1bd: lxor
      // 1be: pop2
      // 1bf: pop
      // 1c0: ldc "[rusherhack] AntiQuit"
      // 1c2: ldc2_w -7598004983800637783
      // 1c5: lload 2
      // 1c6: pop2
      // 1c7: pop2
      // 1c8: checkcast java/lang/String
      // 1cb: pop
      // 1cc: ldc "[rusherhack] AntiQuit"
      // 1ce: ldc2_w -7601921582251619550
      // 1d1: lload 2
      // 1d2: pop2
      // 1d3: pop2
      // 1d4: checkcast java/lang/String
      // 1d7: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 1da: sipush 149
      // 1dd: ldc2_w 8755898409938045592
      // 1e0: lload 2
      // 1e1: lxor
      // 1e2: pop2
      // 1e3: pop
      // 1e4: ldc_w "Are you sure you want to quit the game?"
      // 1e7: ldc2_w -7597865221124851133
      // 1ea: lload 2
      // 1eb: pop2
      // 1ec: pop2
      // 1ed: checkcast java/lang/String
      // 1f0: pop
      // 1f1: ldc_w "Are you sure you want to quit the game?"
      // 1f4: ldc2_w -7601921582251619550
      // 1f7: lload 2
      // 1f8: pop2
      // 1f9: pop2
      // 1fa: checkcast java/lang/String
      // 1fd: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 200: invokespecial net/minecraft/class_410.<init> (Lit/unimi/dsi/fastutil/booleans/BooleanConsumer;Lnet/minecraft/class_2561;Lnet/minecraft/class_2561;)V
      // 203: ldc2_w -7601402559164410385
      // 206: lload 2
      // 207: pop2
      // 208: pop2
      // 209: checkcast net/minecraft/class_437
      // 20c: invokevirtual net/minecraft/class_310.method_1507 (Lnet/minecraft/class_437;)V
      // 20f: return
   }

   static {
      b();
      long var0 = a ^ 115615682879769L;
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
      String var6 = "c\u008bùO}AÏ\u0099¶\u007f\u0080\u0013\u0090\n\u0093þåÆg\u009a\u009d\u0084ô\u0091\u00adÝbDnY\u0095üàCÇy\u001cüà]ªÓ9À÷\u0016ª+\u00809YÎ\u001as=À(=å÷4vý\u0095ÃHXÌý×ct©\u008c\u0095]\u0000\u0018Ðgè\u001cÒÀ4(\n<Qf|D;ôR\u0084õ\u0018_\u001aËvG\u0002\u0082[ý\u0016'ý\u0006#y\u00861\"ö}LqÉ\u0083@É¾hRÒÑ;]×L4\"Î:@~lÈÆ\u007f\u0099Å\u000b¨8,\u0016êûÏá¯5L\u0088CàÏ;`·éf{,(!¯³ß\u0088\u001d÷aðO\u0087\u0086º¡Ä±:3 Bçqa\u00050©`¾fÅ;ÕR¹oW\u0097KG]²4ÄÍ \u0081\u0093µ\u008c\u0098 Xïx\n\u0010Âo\u0015|\u0085í^\u0085\u007f\u008a]EÛ~\u001eùóóÆ\u009fw7ÕsÞ}^òr¯±~\u0017È¬\u0087AJ+ùq\u008bZ\u0005¤û 7\t!\u0088ð\u0089\u008e-M\u0019D*Z\u0094ÒJö\u009fÁ'\u0014\u0083ù\u0006\u007fjB!5ÙÉDV\u008e:\u0080º";
      int var8 = "c\u008bùO}AÏ\u0099¶\u007f\u0080\u0013\u0090\n\u0093þåÆg\u009a\u009d\u0084ô\u0091\u00adÝbDnY\u0095üàCÇy\u001cüà]ªÓ9À÷\u0016ª+\u00809YÎ\u001as=À(=å÷4vý\u0095ÃHXÌý×ct©\u008c\u0095]\u0000\u0018Ðgè\u001cÒÀ4(\n<Qf|D;ôR\u0084õ\u0018_\u001aËvG\u0002\u0082[ý\u0016'ý\u0006#y\u00861\"ö}LqÉ\u0083@É¾hRÒÑ;]×L4\"Î:@~lÈÆ\u007f\u0099Å\u000b¨8,\u0016êûÏá¯5L\u0088CàÏ;`·éf{,(!¯³ß\u0088\u001d÷aðO\u0087\u0086º¡Ä±:3 Bçqa\u00050©`¾fÅ;ÕR¹oW\u0097KG]²4ÄÍ \u0081\u0093µ\u008c\u0098 Xïx\n\u0010Âo\u0015|\u0085í^\u0085\u007f\u008a]EÛ~\u001eùóóÆ\u009fw7ÕsÞ}^òr¯±~\u0017È¬\u0087AJ+ùq\u008bZ\u0005¤û 7\t!\u0088ð\u0089\u008e-M\u0019D*Z\u0094ÒJö\u009fÁ'\u0014\u0083ù\u0006\u007fjB!5ÙÉDV\u008e:\u0080º"
         .length();
      char var5 = '8';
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
                     c = new String[8];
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

                  var6 = "Î¦\nä{\u008f3³×\r¿\u0014\u0011}ô\u000bgy=%\nXî¤\u0003z\u0093û\u009fA-~(+\u0011¿'\u0092\u0097°äf ´t\u009e6\u00955\u0001\b!ô[\u000e\u0010xaóG}i+\u009fÒ2ëNc\u0006A¶\u0085";
                  var8 = "Î¦\nä{\u008f3³×\r¿\u0014\u0011}ô\u000bgy=%\nXî¤\u0003z\u0093û\u009fA-~(+\u0011¿'\u0092\u0097°äf ´t\u009e6\u00955\u0001\b!ô[\u000e\u0010xaóG}i+\u009fÒ2ëNc\u0006A¶\u0085"
                     .length();
                  var5 = ' ';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23684;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_90E2E9", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_90E2E9" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 58;
               case 1 -> 55;
               case 2 -> 14;
               case 3 -> 20;
               case 4 -> 30;
               case 5 -> 23;
               case 6 -> 28;
               case 7 -> 42;
               case 8 -> 7;
               case 9 -> 46;
               case 10 -> 47;
               case 11 -> 62;
               case 12 -> 11;
               case 13 -> 29;
               case 14 -> 31;
               case 15 -> 63;
               case 16 -> 49;
               case 17 -> 57;
               case 18 -> 1;
               case 19 -> 53;
               case 20 -> 17;
               case 21 -> 60;
               case 22 -> 48;
               case 23 -> 5;
               case 24 -> 41;
               case 25 -> 4;
               case 26 -> 2;
               case 27 -> 13;
               case 28 -> 35;
               case 29 -> 34;
               case 30 -> 32;
               case 31 -> 25;
               case 32 -> 24;
               case 33 -> 52;
               case 34 -> 59;
               case 35 -> 45;
               case 36 -> 6;
               case 37 -> 27;
               case 38 -> 15;
               case 39 -> 8;
               case 40 -> 51;
               case 41 -> 16;
               case 42 -> 12;
               case 43 -> 21;
               case 44 -> 19;
               case 45 -> 39;
               case 46 -> 40;
               case 47 -> 43;
               case 48 -> 18;
               case 49 -> 3;
               case 50 -> 50;
               case 51 -> 36;
               case 52 -> 26;
               case 53 -> 33;
               case 54 -> 61;
               case 55 -> 38;
               case 56 -> 44;
               case 57 -> 22;
               case 58 -> 37;
               case 59 -> 0;
               case 60 -> 54;
               case 61 -> 56;
               case 62 -> 10;
               default -> 9;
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
      f[0] = "\u0003yT6\u001eQ\u001fcVj\u0004E\u000f`\u001d{\u0003V\t%Rv\u0005I\r\u007fZw\u0002\n-eZu\rP\u0005d]";
      f[1] = "zr\b\u0019]Cq}\u0019V [bz\u0010\u001f";
      f[2] = "\u000b/4nGI\u0017562]]\u00076}#YU\u00013'nTL\rs!%[X\u0001/}\u0012PR\u00008!\u0003ZR\u00108+4";
      f[3] = "yQWf**r^F)F)|\\Dfj";
      f[4] = boolean.class;
      g[4] = "java/lang/Boolean";
      f[5] = "8)?\u0014b\u000e$3=Hx\u001a40vY|\u001225,\u0014q\u000b>u>_q\u000f\")=\u0014}\u00143.4_>68?-Vu86/=]\u007f\t.";
      f[6] = "5RD\"_k)HF~E\u007f9K\roAw?NW\"Ln3\u000eEiLj/RF\"@q>UOi\u0003S5DV`H";
      f[7] = "\u0002q`u\u00122+H|o\u0010n1\\ll[\u007f6Oj)\u0006y-Ifi\u00122\nX{s\u001cr>\u0006";
      f[8] = void.class;
      g[8] = "java/lang/Void";
      f[9] = "ndNDhlr~L\u0018rxb}\u0007\tvpdx]Dstqz\u0007\u0012";
      f[10] = "\"\u001d5l1\u0001>\u000770+\u0015.\u0004|!,\u0006(A!'7\u0000$\u00015l\u0001\u001b\"\u00037#-'(\u001b&+-\u0013";
      f[11] = "K\u0015Pl)\u0019W\u000fR03\rG\f\u0019!7\u0005A\tCl:\u001cMIR4>\u0002P\u0014\u0019!7\u0005A\tCl\u001e\u001aA\tC\u0013.\u0005P";
      f[12] = ",TAK6]0NC\u0017,I M\b\u0006(A&HRK%X*\bC\u0013!F7U\b\u0006(A&HRK\u0001^&HR41A7\u0002t\u0000%[,H";
      f[13] = "5\u007fEQ!\u00005\u007fR\r-\u000f/4R\u0013-\u001a(E\u0000J}";
      f[14] = "a\u0017F\u007ff\u0005}\rD#|\u0011m\u000e\u000f2x\u0019k\u000bU\u007f}\u001d~\t\u000f̭";
      f[15] = int.class;
      g[15] = "java/lang/Integer";
      f[16] = "\u007fJ\u0004P!\fcP\u0006\f;\u0018sSM\u001d?\u0010uV\u0017P:\u0014`TMħ";
      f[17] = "\u0002v";
      f[18] = "\u0017\u0011XZW\u000e\u000b\u000bZ\u0006M\u001a\u001b\b\u0011\u0017J\t\u001dML\u0011Q\u000f\u0011\rXZv\u001e\f\u0017V\u001aB";
      f[19] = "\u0015\u000fZK~\t\u001e\u0000K\u0004\u001f\u0007\u0015\u000bO^";
      f[20] = "\u0012x\r\u0003a\t\u0012x\u001a_m\u0006\b3\u001aAm\u0013\u000fBK\u0018:Q";
      f[21] = "jB\f5AGjB\u001biMHp\t\u001bwM]wxM)\u0019\u001e";
      f[22] = "\u0014<aJ\u001d3\u0014<v\u0016\u0011<\u000ewv\b\u0011)\t\u0006&U@";
      f[23] = "{\u00018\u001cH\t{\u0001/@D\u0006aJ/^D\u0013f;x\u0001\u0012";
      f[24] = "bYX:b5~CZfx!n@\u0011w\u007f2h\u0005Zbu.y\u0005Km`%#nIq~4NJQwu,aJ]xu";
      f[25] = "\u0007x \u0018Iz\u001bb\"DSn\u000baiUWf\rd3\u0018Z\u007f\u0001$\u0000ZTm\tf4";
      f[26] = "Z&\u0007\u0000\nkF<\u0005\\\u0010\u007fV?NM\u0014wP:\u0014\u0000\u0019n\\z\u0001M\u001b{F'\u000f\\\u000b0R!\t\u00001S\\,\t@(\u007f@'\u0005}\u001blP1\u000e";
      f[27] = "p\u0010]\u0015\u001dF/CIUe\u0015-Vz\t\f\u0001'L T\u000b\u0014$A@\u000e\u001a\u0013-*";
      f[28] = "p{\u001f?\u0011jj5\u0000_@\f/>Rb\b`qiU4l5,8S;\u0000k{?\u0005_";
      f[29] = "\u001b~\\0s\u0019N{\u001d:\n@%7A<rOWmO7{)\u0014gG#l[NiL*\n";
      f[30] = "y/_\";Q?3S!B\u001f@x\bf\u007fW,&_a)3y{\u000eg&_',\t1B";
      f[31] = "Hm:;\u0019.\u0017o8r Ӟyz22\u001fo\u0013|$;Q\u0013";
      f[32] = "'\nH~|\u001a,HIl\u0012\bM]@klN?Z\b~*";
      f[33] = "+ya>b7'p:(\t9+a6?o3'q!X7j.\u007f:*4opw]";
      f[34] = "'Gk+@f7\u001bw,<1!\\O!X#! }(U:6N/,\u00058L";
      f[35] = "E\u001eA|]u\u001b__yde\u0016DGk#u\u007f\u001bUkXa@[\u0007`\u0018\u001bE\u001eA|]u\u001b__yd";
      f[36] = "f;rH-7&{i\u0004A\u001d\u001bXIy}`*2n\u0016= 1~";
      f[37] = "p\u000e<;\u0011S*\u001f;2zT:\f39\u0013W@\t\"fEO*\u000f4o\u000b3";
      f[38] = "K6\u0002d+<\u00144\u0000-\u0012Ǒz!\nm-}\u0010'\u001cdc\u0001";
      f[39] = "7hGmc\u001b>=Ge\u0007\u00127}Upk f:\t(?wc;\t*c\u001b=l\u000e|\u0007\u001a?=Q'h\u000ekb\n\u0017";
      f[40] = "~p9\u001fZ\u0002 1'\u001ac\u0006#)&\b\n\n\u001a'&\u0018\u000el\u007f!/Y\u0019S?s$\u0019c";
      f[41] = ">6E3|9<\u007fO8G-4aL8GxobR25{j<ZU";
      f[42] = "}\u0012AU\f\u0018}_\u0012\u00101Y,B\u001a\u0016MN;v\u0016\u0011MB'B\u0000m\f\u001c|F@]ZL|N{S\u000eG$J\tP\u000b\u0019,-";
      f[43] = "auQ8\u0003/4p\u00102zӋ_2\u00114\bo5w\\l\u0007";
      f[44] = "\rgC,K/\u000f.I'p5\u000e+Q-\u001c\u0007Zj\tup>\u0012iLu\u001b?\r,PJNo\u00072V8MjY:1";
      f[45] = "&;F,\u001a\u001f-f\\.%_$!l>CO$9C:I$r2Jk_\u001b2`A+%\u001av9B0W\u0019sgJW";
      f[46] = ">I\u0002*\u000ey<\u0000\b!5h1\u0014\u0014 b?oDML[wn\u0004O'Zh+\u0018";
      f[47] = "-c5tz)xft~\u0003ɸ\u0013$uxqiya8 ~";
      f[48] = "uud\n\u001di+s/\r~w~\u0011:C\ft.n8\n\u0006\u007f";
      f[49] = "N&Ff\u000f5\u001b#\u0007lvópeU`J\u007fO%\u0007k\n";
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
               var12 = D(1369069317274379L, 0L);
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
               var23 = D(1369069317274379L, 0L);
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
               var23 = D(1369069317274379L, 0L);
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
         if (var8 != 'v' && var8 != 221 && var8 != 'H' && var8 != 'W') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'x') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'A') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'v') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 221) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'H') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_90E2E9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
