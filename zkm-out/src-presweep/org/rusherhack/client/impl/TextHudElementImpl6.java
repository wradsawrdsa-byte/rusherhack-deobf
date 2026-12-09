package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_7439;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class TextHudElementImpl6 extends TextHudElement {
   private final EnumSetting<Û> C_0258;
   private static final Timer Rusherhack$30 = new Timer();
   private static final Map p = new HashMap(13);

   private String ArgImpl13(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: invokestatic org/rusherhack/client/impl/Ӟ.Ϸ ()[Ljava/lang/String;
      // 03: getstatic java/util/concurrent/TimeUnit.MILLISECONDS Ljava/util/concurrent/TimeUnit;
      // 06: lload 1
      // 07: invokestatic java/util/concurrent/TimeUnit.toHours (J)J
      // 0a: lstore 6
      // 0c: lload 1
      // 0d: getstatic java/util/concurrent/TimeUnit.HOURS Ljava/util/concurrent/TimeUnit;
      // 10: lload 6
      // 12: invokestatic java/util/concurrent/TimeUnit.toMillis (J)J
      // 15: lsub
      // 16: lstore 1
      // 17: astore 5
      // 19: getstatic java/util/concurrent/TimeUnit.MILLISECONDS Ljava/util/concurrent/TimeUnit;
      // 1c: lload 1
      // 1d: invokestatic java/util/concurrent/TimeUnit.toMinutes (J)J
      // 20: lstore 8
      // 22: lload 1
      // 23: getstatic java/util/concurrent/TimeUnit.MINUTES Ljava/util/concurrent/TimeUnit;
      // 26: lload 8
      // 28: invokestatic java/util/concurrent/TimeUnit.toMillis (J)J
      // 2b: lsub
      // 2c: lstore 1
      // 2d: getstatic java/util/concurrent/TimeUnit.MILLISECONDS Ljava/util/concurrent/TimeUnit;
      // 30: lload 1
      // 31: invokestatic java/util/concurrent/TimeUnit.toSeconds (J)J
      // 34: lstore 1
      // 35: aload 0
      // 36: checkcast org/rusherhack/client/impl/TextHudElementImpl6
      // 39: getfield org/rusherhack/client/impl/TextHudElementImpl6.C_0258 Lorg/rusherhack/core/setting/EnumSetting;
      // 3c: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3f: checkcast org/rusherhack/client/impl/Û
      // 42: invokestatic org/rusherhack/client/impl/Û.ordinal ()I
      // 45: lookupswitch 27 2 0 105 1 37
      // 60: new java/lang/MatchException
      // 63: dup
      // 64: aconst_null
      // 65: dup
      // 66: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 69: athrow
      // 6a: ldc "\u0014r\u0003&\u000bg\u0001pUx\u0014r\u0003&"
      // 6c: checkcast java/lang/String
      // 6f: invokestatic org/rusherhack/client/api/feature/command/arg/EnchantReference.$ (Ljava/lang/String;)Ljava/lang/String;
      // 72: bipush 3
      // 73: bipush 1
      // 74: dup
      // 75: pop2
      // 76: anewarray 77
      // 79: bipush 1
      // 7a: dup
      // 7b: pop2
      // 7c: dup
      // 7d: bipush 3
      // 7e: bipush 2
      // 7f: ishr
      // 80: bipush 1
      // 81: dup
      // 82: pop2
      // 83: lload 6
      // 85: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 88: aastore
      // 89: dup
      // 8a: bipush 2
      // 8b: bipush 3
      // 8c: ixor
      // 8d: dup
      // 8e: dup
      // 8f: pop2
      // 90: lload 8
      // 92: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 95: aastore
      // 96: dup
      // 97: bipush 2
      // 98: bipush 1
      // 99: dup
      // 9a: pop2
      // 9b: lload 1
      // 9c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9f: aastore
      // a0: astore 14
      // a2: checkcast java/lang/String
      // a5: aload 14
      // a7: checkcast [Ljava/lang/Object;
      // aa: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // ad: areturn
      // ae: ldc "`pe|*a7gi4`pey,z0` gi4`peg w*z!g"
      // b0: bipush 0
      // b1: ifne b0
      // b4: checkcast java/lang/String
      // b7: invokestatic org/rusherhack/client/api/ui/ElementBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // ba: bipush 3
      // bb: bipush 1
      // bc: dup
      // bd: pop2
      // be: aload 5
      // c0: ifnonnull b1
      // c3: anewarray 77
      // c6: bipush 1
      // c7: dup
      // c8: pop2
      // c9: dup
      // ca: bipush 2
      // cb: bipush 5
      // cc: iand
      // cd: bipush 1
      // ce: dup
      // cf: pop2
      // d0: lload 6
      // d2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d5: aastore
      // d6: dup
      // d7: bipush 4
      // d8: bipush 5
      // d9: ixor
      // da: dup
      // db: dup
      // dc: pop2
      // dd: lload 8
      // df: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // e2: aastore
      // e3: dup
      // e4: bipush 2
      // e5: bipush 1
      // e6: dup
      // e7: pop2
      // e8: lload 1
      // e9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ec: aastore
      // ed: astore 15
      // ef: checkcast java/lang/String
      // f2: aload 15
      // f4: checkcast [Ljava/lang/Object;
      // f7: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // fa: areturn
   }

   public TextHudElementImpl6() {
      int var10000 = 3 & 5;
      String var10005 = ElementBase.$("\nz)}+q\u0011}(q");
      int var10006 = 3 ^ 3;
      boolean var10008 = true;
      super(var10005, (var10006 != 0));
      this.C_0258 = new EnumSetting<>(EnchantReference.$("w-C/P6"), Û.LONG);
      HudElement.setDescription(
         ElementBase.$(
            "\u0011| 41}(qe`-qed)u<q74-u64'q zex*s\"q!4,z1{e`-qeg f3q74,ze`-}646q6g,{+:eA6q#a)4#{74!q1q7y,z,z\"4-{24(a&|e`,y 4<{04-u3qex r14*z)}+qev r*f 4wvw`e\u007f,w.gem*a"
         )
      );
      int var10004 = 1;
      Setting[] var10002 = new Setting[this];
      var10004 = true;
      var10004 = 2 & 5;
      boolean var3 = true;
      var10002[var10004] = this.C_0258;
      IFeatureConfigurable.registerSettings(var10002);
   }

   @Subscribe
   private void Rusherhack$57(EventPacket$Receive var1) {
      String[] var4 = Ӟ.Ϸ();
      class_2596 var5;
      if (var4 != null || (var5 = EventPacket.getPacket()) instanceof class_7439) {
         class_7439.comp_763();
         String var6 = class_2561.getString();
         if (String.equalsIgnoreCase(ElementBase.$("\u0006{+z w1q!41{e`-qeg f3q7:"))) {
            Timer.reset();
         }
      }
   }

   @Subscribe(stage = Stage.PRE)
   private void URLClassLoaderImpl(EventLoadWorld var1) {
      if (Globals.mc.field_1724 == null) {
         Timer.reset();
      }
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public String getText() {
      if (Globals.mc.field_1724 == null) {
         EnchantReference.$("\u0017\u007f\t\u007f\rf\f");
      }

      Object var10002;
      return "Online for " + var10002_1;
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
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
