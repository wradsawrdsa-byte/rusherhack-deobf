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
import net.minecraft.class_2793;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.local.LocalAccess;

public final class Module_BD6CC3 extends ToggleableModule {
   private class_2793 į;
   private static final long a = C_D10D50.a(-4762787993643474693L, 7055414634221267210L, MethodHandles.lookup().lookupClass()).a(4086873750805L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[40];
   private static final String[] g = new String[40];

   @Subscribe
   private void ʪ(EventQuit var1) {
      long var2 = a ^ 45917419769374L;
      long var10002 = -8592309203913130677L;
      this.į = null;
   }

   public Module_BD6CC3() {
      long var1 = a ^ 108503474062488L;
      short var10001 = 23716;
      long var10002 = 8114885183026337695L ^ var1;
      String var3 = C_86EDD6.p("PortalGodMode");
      short var4 = 23290;
      long var10003 = 7013184666508169666L ^ var1;
      var10003 = 4776621250309352533L;
      super(var3, "Go into god mode when you enter a portal", ModuleCategory.PLAYER);
   }

   @Subscribe
   private void ʀ(EventMove var1) {
      long var2 = a ^ 43403644787631L;
      EventMove var5 = var1;
      Module_BD6CC3 var6 = this;

      try {
         long var7 = 6733148585016879354L;
         if (var6.į != null) {
            int var8 = 5 >> 2;
            int var10003 = 5 >> 2;
            long var10002 = 6737141986368948377L;
            var5.setCancelled((boolean)var8);
         }
      } catch (class_151 var4) {
         long var10001 = 6736907875793227486L;
         throw a(var4);
      }
   }

   @Override
   public void onEnable() {
      long var1 = a ^ 140364782552483L;
      long var10001 = -4362890814066453444L;
      short var10002 = 11426;
      long var10003 = 3696492547695535779L ^ var1;
      var10003 = -4360153453811872080L;
      String var3 = "You should only enable this module when you need it!";
      var10003 = -4360065757054599929L;
      this.sendNotification(NotificationType.WARNING, (NotificationType)var3);
   }

   @Override
   public void onDisable() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_BD6CC3.a J
      // 03: ldc2_w 87985746067586
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4155811514636308795
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 11: istore 3
      // 12: iload 3
      // 13: ifeq dd
      // 16: ldc2_w -4155853502426876324
      // 19: lload 1
      // 1a: pop2
      // 1b: pop2
      // 1c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1f: ldc2_w -4156190919667234285
      // 22: lload 1
      // 23: pop2
      // 24: pop2
      // 25: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 28: ifnull d2
      // 2b: goto 3b
      // 2e: ldc2_w -4155914841412315661
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast net/minecraft/class_151
      // 37: invokestatic org/rusherhack/client/impl/Module_BD6CC3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a: athrow
      // 3b: ldc2_w -4155853502426876324
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 44: ldc2_w -4156066210276583026
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: invokevirtual net/minecraft/class_310.method_1542 ()Z
      // 4d: ifne d2
      // 50: goto 60
      // 53: ldc2_w -4155914841412315661
      // 56: lload 1
      // 57: pop2
      // 58: pop2
      // 59: checkcast net/minecraft/class_151
      // 5c: invokestatic org/rusherhack/client/impl/Module_BD6CC3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5f: athrow
      // 60: aload 0
      // 61: iload 3
      // 62: ifeq d3
      // 65: goto 75
      // 68: ldc2_w -4155914841412315661
      // 6b: lload 1
      // 6c: pop2
      // 6d: pop2
      // 6e: checkcast net/minecraft/class_151
      // 71: invokestatic org/rusherhack/client/impl/Module_BD6CC3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 74: athrow
      // 75: ldc2_w -4153016450792197161
      // 78: lload 1
      // 79: pop2
      // 7a: pop2
      // 7b: getfield org/rusherhack/client/impl/Module_BD6CC3.į Lnet/minecraft/class_2793;
      // 7e: ifnull d2
      // 81: goto 91
      // 84: ldc2_w -4155914841412315661
      // 87: lload 1
      // 88: pop2
      // 89: pop2
      // 8a: checkcast net/minecraft/class_151
      // 8d: invokestatic org/rusherhack/client/impl/Module_BD6CC3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 90: athrow
      // 91: ldc2_w -4155853502426876324
      // 94: lload 1
      // 95: pop2
      // 96: pop2
      // 97: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 9a: ldc2_w -4153386284503099019
      // 9d: lload 1
      // 9e: pop2
      // 9f: pop2
      // a0: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // a3: ldc2_w -4152907359688277449
      // a6: lload 1
      // a7: pop2
      // a8: pop2
      // a9: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // ac: aload 0
      // ad: ldc2_w -4153016450792197161
      // b0: lload 1
      // b1: pop2
      // b2: pop2
      // b3: getfield org/rusherhack/client/impl/Module_BD6CC3.į Lnet/minecraft/class_2793;
      // b6: ldc2_w -4152418834759817982
      // b9: lload 1
      // ba: pop2
      // bb: pop2
      // bc: checkcast net/minecraft/class_2596
      // bf: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // c2: goto d2
      // c5: ldc2_w -4155914841412315661
      // c8: lload 1
      // c9: pop2
      // ca: pop2
      // cb: checkcast net/minecraft/class_151
      // ce: invokestatic org/rusherhack/client/impl/Module_BD6CC3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // d1: athrow
      // d2: aload 0
      // d3: aconst_null
      // d4: ldc2_w -4153016450792197161
      // d7: lload 1
      // d8: pop2
      // d9: pop2
      // da: putfield org/rusherhack/client/impl/Module_BD6CC3.į Lnet/minecraft/class_2793;
      // dd: return
   }

   @Subscribe
   private void ѱ(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_BD6CC3.a J
      // 03: ldc2_w 5196725234955
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 3158153999048492653
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.Ō ()I
      // 11: istore 4
      // 13: aload 0
      // 14: astore 6
      // 16: aload 1
      // 17: ldc2_w 3158231653781417788
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 20: dup
      // 21: astore 0
      // 22: iload 4
      // 24: ifne 4e
      // 27: instanceof net/minecraft/class_2793
      // 2a: ifeq cf
      // 2d: goto 3d
      // 30: ldc2_w 3159958780138862714
      // 33: lload 2
      // 34: pop2
      // 35: pop2
      // 36: checkcast net/minecraft/class_151
      // 39: invokestatic org/rusherhack/client/impl/Module_BD6CC3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c: athrow
      // 3d: aload 0
      // 3e: goto 4e
      // 41: ldc2_w 3159958780138862714
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast net/minecraft/class_151
      // 4a: invokestatic org/rusherhack/client/impl/Module_BD6CC3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d: athrow
      // 4e: checkcast net/minecraft/class_2793
      // 51: astore 5
      // 53: ldc2_w 3159879862120717269
      // 56: lload 2
      // 57: pop2
      // 58: pop2
      // 59: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 5c: ldc2_w 3158537994351375612
      // 5f: lload 2
      // 60: pop2
      // 61: pop2
      // 62: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 65: ldc2_w 3158452194454582914
      // 68: lload 2
      // 69: pop2
      // 6a: pop2
      // 6b: invokevirtual net/minecraft/class_1309.method_5805 ()Z
      // 6e: ifeq cf
      // 71: aload 1
      // 72: bipush 3
      // 73: bipush 1
      // 74: ishr
      // 75: aload 6
      // 77: dup_x2
      // 78: aload 5
      // 7a: ldc2_w 3158379271168761438
      // 7d: lload 2
      // 7e: pop2
      // 7f: pop2
      // 80: putfield org/rusherhack/client/impl/Module_BD6CC3.į Lnet/minecraft/class_2793;
      // 83: bipush 1
      // 84: dup
      // 85: pop2
      // 86: ldc2_w 3160120874917854781
      // 89: lload 2
      // 8a: pop2
      // 8b: pop2
      // 8c: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 8f: ldc2_w 3160294365951687828
      // 92: lload 2
      // 93: pop2
      // 94: pop2
      // 95: getstatic org/rusherhack/core/notification/NotificationType.WARNING Lorg/rusherhack/core/notification/NotificationType;
      // 98: sipush 15825
      // 9b: ldc2_w 4591051525465186171
      // 9e: lload 2
      // 9f: lxor
      // a0: pop2
      // a1: pop
      // a2: ldc "<enc:b0e7bde>"
      // a4: ldc2_w 3158915182089735612
      // a7: lload 2
      // a8: pop2
      // a9: pop2
      // aa: checkcast java/lang/String
      // ad: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // b0: ldc2_w 3158593834994931119
      // b3: lload 2
      // b4: pop2
      // b5: pop2
      // b6: checkcast java/lang/String
      // b9: checkcast org/rusherhack/core/notification/NotificationType
      // bc: invokevirtual org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V
      // bf: goto cf
      // c2: ldc2_w 3159958780138862714
      // c5: lload 2
      // c6: pop2
      // c7: pop2
      // c8: checkcast net/minecraft/class_151
      // cb: invokestatic org/rusherhack/client/impl/Module_BD6CC3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ce: athrow
      // cf: return
   }

   static {
      b();
      long var0 = a ^ 83979077589393L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[4];
      int var7 = 0;
      String var6 = "£}ß)Ø<ÉÉ\u009bQöÂ\u0004ÓO\u0088\u00871E \u0004Ð\u0015V÷G·-U\u0087\u0005FÏâß\u0004\u001c\tKdmùËòÛ]ïéË©A¸Gäy\rtë§Uër±÷X0\u0002 nOl\u009a3Â$\u00904¡ó1?ýº¹\u0011`\u0012\u009d\u007f/íÊ\b\u0096¾G¯A¸\u0002\u009aÒ\u0089¯\u0010¤\u0000\u001cdÊ?SH\u009dÈ\u0092qÑMg\u0011\u0089íù\u008dZ0\u0099´\"±.6\u0010\u0004¯²Â\u0014ç\u0004n°u®séÛ\u008fa¬å\u0002ËâÇ¸Nà\u0019\u008c\u0014Nt \u008cúcI.ýïv5Ò\u009cêÏ[¦\u0083àõLõ";
      int var8 = "£}ß)Ø<ÉÉ\u009bQöÂ\u0004ÓO\u0088\u00871E \u0004Ð\u0015V÷G·-U\u0087\u0005FÏâß\u0004\u001c\tKdmùËòÛ]ïéË©A¸Gäy\rtë§Uër±÷X0\u0002 nOl\u009a3Â$\u00904¡ó1?ýº¹\u0011`\u0012\u009d\u007f/íÊ\b\u0096¾G¯A¸\u0002\u009aÒ\u0089¯\u0010¤\u0000\u001cdÊ?SH\u009dÈ\u0092qÑMg\u0011\u0089íù\u008dZ0\u0099´\"±.6\u0010\u0004¯²Â\u0014ç\u0004n°u®séÛ\u008fa¬å\u0002ËâÇ¸Nà\u0019\u008c\u0014Nt \u008cúcI.ýïv5Ò\u009cêÏ[¦\u0083àõLõ"
         .length();
      char var5 = 'p';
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
                     c = new String[4];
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

                  var6 = "éKa=ò'Ë\u0085JÉaÊ\"\u0093§\u008dD\u000b¯(ÂÂ6\u0016P\u0095L'¤×Þ\u0099U\u0002Ï\u000eû¦£@«/¦\u0004G|bi¶îÜ\u0097þr\u008dml\u001b_hH\u009fÓÙ\u0095¼M\u0010Îyø¿\u0096N\u000eí6*.\u009f6þ\u001f1\u001d\u0090?MªÇ\u000f\u0096fJ×\"=\u0007\u001bW\u000er7Ü¾";
                  var8 = "éKa=ò'Ë\u0085JÉaÊ\"\u0093§\u008dD\u000b¯(ÂÂ6\u0016P\u0095L'¤×Þ\u0099U\u0002Ï\u000eû¦£@«/¦\u0004G|bi¶îÜ\u0097þr\u008dml\u001b_hH\u009fÓÙ\u0095¼M\u0010Îyø¿\u0096N\u000eí6*.\u009f6þ\u001f1\u001d\u0090?MªÇ\u000f\u0096fJ×\"=\u0007\u001bW\u000er7Ü¾"
                     .length();
                  var5 = 24;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2425;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_BD6CC3", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_BD6CC3" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 47;
               case 1 -> 53;
               case 2 -> 0;
               case 3 -> 61;
               case 4 -> 46;
               case 5 -> 7;
               case 6 -> 62;
               case 7 -> 17;
               case 8 -> 13;
               case 9 -> 18;
               case 10 -> 8;
               case 11 -> 12;
               case 12 -> 35;
               case 13 -> 19;
               case 14 -> 54;
               case 15 -> 33;
               case 16 -> 57;
               case 17 -> 34;
               case 18 -> 55;
               case 19 -> 11;
               case 20 -> 45;
               case 21 -> 1;
               case 22 -> 59;
               case 23 -> 6;
               case 24 -> 24;
               case 25 -> 22;
               case 26 -> 29;
               case 27 -> 39;
               case 28 -> 21;
               case 29 -> 26;
               case 30 -> 27;
               case 31 -> 20;
               case 32 -> 5;
               case 33 -> 15;
               case 34 -> 43;
               case 35 -> 49;
               case 36 -> 16;
               case 37 -> 60;
               case 38 -> 63;
               case 39 -> 56;
               case 40 -> 36;
               case 41 -> 51;
               case 42 -> 23;
               case 43 -> 25;
               case 44 -> 32;
               case 45 -> 30;
               case 46 -> 42;
               case 47 -> 37;
               case 48 -> 4;
               case 49 -> 2;
               case 50 -> 41;
               case 51 -> 52;
               case 52 -> 50;
               case 53 -> 3;
               case 54 -> 58;
               case 55 -> 9;
               case 56 -> 38;
               case 57 -> 14;
               case 58 -> 44;
               case 59 -> 28;
               case 60 -> 40;
               case 61 -> 48;
               case 62 -> 10;
               default -> 31;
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
      f[0] = "n2!b\u001b\u000br(#>\u0001\u001fb+h/\u0006\fdn%#\u0004\u0013`.\"b\f\u0006b%68\u0000\u0011o3h\b\u0000\rq!2/\u0001;y##<\u001d\u0017n.";
      f[1] = "$\u0000\u0019M&\u0003/\u000f\b\u0002[\u001b<\b\u0001K";
      f[2] = "7$\tx\u0003\u0005+>\u000b$\u0019\u0011;=@5\u001d\u0019=8\u001ax\u0010\u00001x\b3\u0010\u0004-$\u000bx\u001c\u001f<#\u00023_=72\u001b:\u0014";
      f[3] = "a\u0001L\u0002)~}\u001bN^3jm\u0018\u0005O4yk]EC/bh\u001aHM/ba\u001d\u0005b4\u007fg\u0015BO:\u007fg\u001cEx\"{k";
      f[4] = void.class;
      g[4] = "java/lang/Void";
      f[5] = "#\u0012ja0n?\bh=*z/\u000b#,.r)\u000eya#k%Nk*#o9\u0012ha/t(\u0015a*lV#\u0004x#'X-\u0014h(-i5";
      f[6] = "/~2\u001b\u0001y3d0G\u001bm#g{V\u001fe%b!\u001b\u001aa0`{ν";
      f[7] = "\u0017W\u0004\bK`\u0017W\u0013TGo\r\u001c\u0013JGz\nmC\u0017\u0016";
      f[8] = "Bi\u0019O-xBi\u000e\u0013!wX\"\u000e\r!b_SZUv";
      f[9] = boolean.class;
      g[9] = "java/lang/Boolean";
      f[10] = "Y<Y\u0010T\u000eE&[LN\u001aU%\u0010]J\u0012S J\u0010G\u000b_`[HC\u0015B=\u0010PC\u000fA!LU\b>@+PJv\u001aU%[J";
      f[11] = "zqJ9w\u0005zq]e{\n`:]{{\u001fgK\f\"#Z";
      f[12] = "vP\u0007\u0004FsjJ\u0005X\\gzINIXo|L\u0014\u0004]kiNNȲ";
      f[13] = int.class;
      g[13] = "java/lang/Integer";
      f[14] = "b\u000f\u000b`\fV~\u0015\t<\u0016Bn\u0016B-\u0012Jh\u0013\u0018`\u0017N}\u0011Bъ";
      f[15] = "P<\u0005\u0010 PP<\u0012L,_Jw\u0012R,JM\u0006C\tt\n";
      f[16] = "F9y\"\u0003\u0017Z#{~\u0019\u0003J 0o\u001e\u0010Le{z\u0014\f]eju\u0001\u0007\u0007\u000ehi\u001f\u0016j*po\u0014\u000eE*|`\u0014";
      f[17] = "g$\u007fSg,g$h\u000fk#}oh\u0011k6z\u001e:H;";
      f[18] = "lS!bM^pI#>WJ`Jh/SBfO2b^[j\u000f\u0001 PIbM5";
      f[19] = "7\f~;\t\u00117\fig\u0005\u001e-Giy\u0005\u000b*6<&P";
      f[20] = "\u0003z_,`V\u0003zHplY\u00191HnlL\u001e@\u001d15";
      f[21] = "ZGn,\u0005\tQH\u007fcd\u0007ZC{9";
      f[22] = "@\n\u000e\u001d\u0014[\u0011U\u000f\u0011*YAF\n\u0007Fk\u0011\u0000UP\u0015<\u001c\u0006VP[VV^\u0018\u000b*\u0007F\u0003\u0004_T\u0004RX\u0010`";
      f[23] = "v,!\u0000S%,55\u001f(3J62\u001a\u0014z;+0\u0019(:'=cQY'%>_";
      f[24] = "\u0019g\u001fmtfJ~H~\u0013jEc\u001dbD=\u001b4E\u000e.|E`\u0015`q<V\u007f";
      f[25] = "f\u0013w\u001be~9Sd\u0004\tu6\u0017v\u0012eGf[.H\t.&\u001b.\tiu$T\u007fu";
      f[26] = "8\b:\u001c\u0011Wb\u0012nrY%)\u000f*NDT4\r)r\u0004H\"^a\u0003\u0019J!b";
      f[27] = "EFT=\u001bIML\b>r\t\u0011@\u0001\u001a\u0015\u000e\u001dH\f7\u001b\u000e\u001dA\u000b\\H\u0017C\u001b\u0013d\u0010\tLDm-\u001f\b@\u0017\u001c0\u001d\u000b|\u001d\u0007e\u001cM\u0002\u001e\u0013>\br";
      f[28] = "R0\"1$\\\u000ex-#CV\u0000|E#(Z\u0000|\u001dz\u007f\u0005]qw0'K\u0006\u0000";
      f[29] = "N!!M4TE#+\u001dRű~w{\u001c=UO\u007fz\u001b25";
      f[30] = "o$\u007f7Wz5nn0nħ^?g9\u00111,&|t\u0003";
      f[31] = "c#\u0015B\b7<c\u0006]d7?6\u0010@3bogH,\bi:&JKY6;*";
      f[32] = "EB]]\ry\u0016[\nNju\u0019F_R=\"F\u001b\u0004>\u0007+\u0005\u0012@\u0005QvDP";
      f[33] = "LDI \u0012$L\u0005\biv2K\u0006{q\u0010\"K\u001eTu\u001aI\u0018\u0007@ \n)C\u0005\u000fqvrLC^'\bqX\u0018J\u0018";
      f[34] = "IbQfGW\u001a{\u0006u P\u0019wWbLbM6\u000b? \u000b\t{\u000fy@P\u000b4^\u0005";
      f[35] = "\\fYr\f#\u0004xV-rD/Y \u000e4Tf9\u0003pOe^a\u001d\u007f\u0010";
      f[36] = "\u001dZR\u00077zG\u0010C\u0000\u000ei,C\f\u0016o0\u0013QM\bl\u0000G\u0016]\u0018>?UWC\u001b\u000e";
      f[37] = "K&N\f~\\IyLKN\u0001KFHY(\u0007G$\u001b@\u007f\u0014";
      f[38] = "L4P\u001b/fG6ZKIύ|b\nJ&gMj\u000bM)\u0007";
      f[39] = "w\u0019e\u00013&uA2\u001dPA\b5[5\n\u0019w\u0019e\u00013&uA2\u001d";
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
               var12 = D(1507834611249952L, 0L);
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
               var23 = D(1507834611249952L, 0L);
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
               var23 = D(1507834611249952L, 0L);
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
         if (var8 != 209 && var8 != 'T' && var8 != 220 && var8 != 207) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'X') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 199) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 209) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'T') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 220) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_BD6CC3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
