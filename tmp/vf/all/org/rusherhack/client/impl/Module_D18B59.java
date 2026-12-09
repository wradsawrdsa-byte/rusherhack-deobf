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
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.џ;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.local.LocalAccess;

public final class Module_D18B59 extends ToggleableModule {
   public static Module_D18B59 ƶ;
   private static final long a = C_D10D50.a(8477281131650664207L, 8040559917281535994L, MethodHandles.lookup().lookupClass()).a(129906116140971L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] g = new Object[54];
   private static final String[] i = new String[54];

   @Override
   public void onEnable() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_D18B59.a J
      // 03: ldc2_w 126057475510538
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 4
      // 0b: ldc2_w -4362986737999315150
      // 0e: lload 1
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 14: ldc2_w -4362290699389105361
      // 17: lload 1
      // 18: pop2
      // 19: pop2
      // 1a: getstatic org/rusherhack/client/џ.π Lorg/rusherhack/client/џ;
      // 1d: ldc2_w -4360356486579229442
      // 20: lload 1
      // 21: invokedynamic H (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_B4FC8B; bsm=org/rusherhack/client/impl/Module_D18B59.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: ldc2_w -4363819410022811634
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: invokevirtual org/rusherhack/client/impl/C_B4FC8B.Ζ ()Lorg/rusherhack/client/impl/C_0DF0B1;
      // 2f: dup
      // 30: astore 0
      // 31: ldc2_w -4362177994916851434
      // 34: lload 1
      // 35: pop2
      // 36: pop2
      // 37: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3a: ldc2_w -4363907962579448719
      // 3d: lload 1
      // 3e: pop2
      // 3f: pop2
      // 40: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 43: ldc2_w -4363201317025160716
      // 46: lload 1
      // 47: pop2
      // 48: pop2
      // 49: checkcast net/minecraft/class_437
      // 4c: invokevirtual org/rusherhack/client/impl/C_93551E.ʰ (Lnet/minecraft/class_437;)V
      // 4f: ldc2_w -4362177994916851434
      // 52: lload 1
      // 53: pop2
      // 54: pop2
      // 55: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 58: aload 0
      // 59: ldc2_w -4361872226554417446
      // 5c: lload 1
      // 5d: pop2
      // 5e: pop2
      // 5f: checkcast net/minecraft/class_437
      // 62: invokevirtual net/minecraft/class_310.method_1507 (Lnet/minecraft/class_437;)V
      // 65: astore 3
      // 66: aload 3
      // 67: ifnull d1
      // 6a: ldc2_w -4363944618975016280
      // 6d: lload 1
      // 6e: pop2
      // 6f: pop2
      // 70: getstatic org/rusherhack/client/impl/C_4DBC7D.ƹ Lorg/rusherhack/client/impl/C_4DBC7D;
      // 73: ldc2_w -4363632922444665540
      // 76: lload 1
      // 77: pop2
      // 78: pop2
      // 79: invokevirtual org/rusherhack/client/api/feature/window/Window.isHidden ()Z
      // 7c: ifne c6
      // 7f: goto 8f
      // 82: ldc2_w -4361801846208755487
      // 85: lload 1
      // 86: pop2
      // 87: pop2
      // 88: checkcast net/minecraft/class_151
      // 8b: invokestatic org/rusherhack/client/impl/Module_D18B59.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8e: athrow
      // 8f: ldc2_w -4362290699389105361
      // 92: lload 1
      // 93: pop2
      // 94: pop2
      // 95: getstatic org/rusherhack/client/џ.π Lorg/rusherhack/client/џ;
      // 98: ldc2_w -4363298803971542531
      // 9b: lload 1
      // 9c: invokedynamic H (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_00B3D6; bsm=org/rusherhack/client/impl/Module_D18B59.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: ldc2_w -4363944618975016280
      // a4: lload 1
      // a5: pop2
      // a6: pop2
      // a7: getstatic org/rusherhack/client/impl/C_4DBC7D.ƹ Lorg/rusherhack/client/impl/C_4DBC7D;
      // aa: ldc2_w -4360473903474096170
      // ad: lload 1
      // ae: pop2
      // af: pop2
      // b0: checkcast org/rusherhack/client/api/feature/window/Window
      // b3: invokevirtual org/rusherhack/client/impl/C_00B3D6.moveToTop (Lorg/rusherhack/client/api/feature/window/Window;)V
      // b6: goto c6
      // b9: ldc2_w -4361801846208755487
      // bc: lload 1
      // bd: pop2
      // be: pop2
      // bf: checkcast net/minecraft/class_151
      // c2: invokestatic org/rusherhack/client/impl/Module_D18B59.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c5: athrow
      // c6: aload 4
      // c8: ldc2_w -4361935576132348634
      // cb: lload 1
      // cc: pop2
      // cd: pop2
      // ce: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.toggle ()V
      // d1: return
   }

   public Module_D18B59() {
      long var1 = a ^ 29026330296254L;
      int var10001 = 2 & 5;
      short var10004 = 25433;
      long var10005 = 8029141071950357040L ^ var1;
      short var7 = 6387;
      long var10006 = 6120029277770963355L ^ var1;
      var10006 = 7909587934299302306L;
      super("Windows", "Opens the rusherhack window manager", ModuleCategory.CLIENT);
      long var10003 = 7909289440253358459L;
      ƶ = this;
      long var10002 = 7909006459302290843L;
      C_2EDE41 var3 = d<"H">(џ.π, 7909902584452264714L, var1);
      int var10 = (int)f;
      boolean var10008 = true;
      KeyboardKey var6 = new KeyboardKey(var10);
      var10005 = 7910809844703462742L;
      var3.setBind(this, (IBindable)var6);
      boolean var5 = true;
      var10002 = 7910346645209650850L;
      this.setNotify((boolean)var10001);
   }

   @Override
   public boolean reset() {
      long var1 = a ^ 116574773281266L;
      long var10000 = -3202588094908654633L;
      C_00B3D6 var3 = d<"H">(џ.π, -3203631107826474747L, var1);
      long var10001 = -3203695129739092796L;
      Iterable var4 = var3.getFeatures();
      Consumer var5 = Window::reset;
      long var10002 = -3203979504386570498L;
      var4.forEach(var5);
      return super.reset();
   }

   @Override
   public boolean isListening() {
      int var10002 = 4 ^ 5;
      return (boolean)(4 ^ 5);
   }

   @Override
   public AbstractCommand createCommand() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_D18B59.a J
      // 03: ldc2_w 28803759214593
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: ldc2_w 4789831340073025081
      // 0e: lload 1
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 14: aload 5
      // 16: invokespecial org/rusherhack/client/api/feature/module/ToggleableModule.createCommand ()Lorg/rusherhack/core/command/AbstractCommand;
      // 19: astore 4
      // 1b: ldc2_w 4791107816737114660
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: getstatic org/rusherhack/client/џ.π Lorg/rusherhack/client/џ;
      // 24: ldc2_w 4789888607080493302
      // 27: lload 1
      // 28: invokedynamic H (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_00B3D6; bsm=org/rusherhack/client/impl/Module_D18B59.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: ldc2_w 4789930548185599287
      // 30: lload 1
      // 31: pop2
      // 32: pop2
      // 33: invokevirtual org/rusherhack/client/impl/C_00B3D6.getFeatures ()Ljava/lang/Iterable;
      // 36: ldc2_w 4790124205554734112
      // 39: lload 1
      // 3a: pop2
      // 3b: pop2
      // 3c: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 41: astore 0
      // 42: astore 3
      // 43: aload 0
      // 44: ldc2_w 4790360264340599651
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 4f: ifeq ac
      // 52: aload 0
      // 53: ldc2_w 4789744393417379688
      // 56: lload 1
      // 57: pop2
      // 58: pop2
      // 59: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 5e: checkcast org/rusherhack/client/api/feature/window/Window
      // 61: ldc2_w 4789415542055108134
      // 64: lload 1
      // 65: pop2
      // 66: pop2
      // 67: invokevirtual org/rusherhack/client/api/feature/window/Window.createCommand ()Lorg/rusherhack/core/command/AbstractCommand;
      // 6a: dup
      // 6b: astore 6
      // 6d: aload 3
      // 6e: ifnull ae
      // 71: aload 3
      // 72: ifnull 9a
      // 75: goto 85
      // 78: ldc2_w 4790894047584520682
      // 7b: lload 1
      // 7c: pop2
      // 7d: pop2
      // 7e: checkcast net/minecraft/class_151
      // 81: invokestatic org/rusherhack/client/impl/Module_D18B59.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 84: athrow
      // 85: ifnull 43
      // 88: goto 98
      // 8b: ldc2_w 4790894047584520682
      // 8e: lload 1
      // 8f: pop2
      // 90: pop2
      // 91: checkcast net/minecraft/class_151
      // 94: invokestatic org/rusherhack/client/impl/Module_D18B59.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 97: athrow
      // 98: aload 4
      // 9a: aload 6
      // 9c: ldc2_w 4789717979373251749
      // 9f: lload 1
      // a0: pop2
      // a1: pop2
      // a2: checkcast org/rusherhack/core/command/AbstractCommand
      // a5: invokevirtual org/rusherhack/core/command/AbstractCommand.registerSubCommand (Lorg/rusherhack/core/command/AbstractCommand;)V
      // a8: aload 3
      // a9: ifnonnull 43
      // ac: aload 4
      // ae: areturn
   }

   static {
      b();
      long var5 = a ^ 92257592263114L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[2];
      int var12 = 0;
      String var11 = "Hò\u0016B$\u001d\n|\r!÷\u001d\u00ad¯±\u001d«9G\u0080ÇÓ\tª\u0090©c\u0085dQÅÉ¨\u0094\u0016ã¥½Ð$IÅz\u008da}½y\"Þ\u0018³\u008f\u0081ÍÖ\u0010D\u0003\f¨dðêt\u0013j*Ô;\f\u008fÎ";
      int var13 = "Hò\u0016B$\u001d\n|\r!÷\u001d\u00ad¯±\u001d«9G\u0080ÇÓ\tª\u0090©c\u0085dQÅÉ¨\u0094\u0016ã¥½Ð$IÅz\u008da}½y\"Þ\u0018³\u008f\u0081ÍÖ\u0010D\u0003\f¨dðêt\u0013j*Ô;\f\u008fÎ"
         .length();
      char var10 = '8';
      int var9 = -1;

      while (true) {
         byte[] var15 = var7.doFinal(var11.substring(++var9, var9 + var10).getBytes("ISO-8859-1"));
         String var20 = a(var15).intern();
         byte var10001 = -1;
         var14[var12++] = var20;
         if ((var9 += var10) >= var13) {
            b = var14;
            c = new String[2];
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var2 = 7110305391597879580L;
            byte[] var4 = var0.doFinal(
               new byte[]{
                  (byte)((int)(var2 >>> 56)),
                  (byte)((int)(var2 >>> 48)),
                  (byte)((int)(var2 >>> 40)),
                  (byte)((int)(var2 >>> 32)),
                  (byte)((int)(var2 >>> 24)),
                  (byte)((int)(var2 >>> 16)),
                  (byte)((int)(var2 >>> 8)),
                  (byte)((int)var2)
               }
            );
            long var23 = ((long)var4[0] & 255L) << 56
               | ((long)var4[1] & 255L) << 48
               | ((long)var4[2] & 255L) << 40
               | ((long)var4[3] & 255L) << 32
               | ((long)var4[4] & 255L) << 24
               | ((long)var4[5] & 255L) << 16
               | ((long)var4[6] & 255L) << 8
               | (long)var4[7] & 255L;
            var10001 = -1;
            f = var23;
            return;
         }

         var10 = var11.charAt(var9);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 11431;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_D18B59", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_D18B59" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 46;
               case 1 -> 35;
               case 2 -> 39;
               case 3 -> 47;
               case 4 -> 58;
               case 5 -> 51;
               case 6 -> 61;
               case 7 -> 43;
               case 8 -> 9;
               case 9 -> 60;
               case 10 -> 41;
               case 11 -> 28;
               case 12 -> 50;
               case 13 -> 16;
               case 14 -> 23;
               case 15 -> 1;
               case 16 -> 15;
               case 17 -> 2;
               case 18 -> 13;
               case 19 -> 48;
               case 20 -> 40;
               case 21 -> 24;
               case 22 -> 30;
               case 23 -> 44;
               case 24 -> 12;
               case 25 -> 49;
               case 26 -> 42;
               case 27 -> 53;
               case 28 -> 10;
               case 29 -> 11;
               case 30 -> 32;
               case 31 -> 27;
               case 32 -> 6;
               case 33 -> 59;
               case 34 -> 33;
               case 35 -> 3;
               case 36 -> 52;
               case 37 -> 62;
               case 38 -> 17;
               case 39 -> 54;
               case 40 -> 7;
               case 41 -> 8;
               case 42 -> 5;
               case 43 -> 57;
               case 44 -> 22;
               case 45 -> 29;
               case 46 -> 25;
               case 47 -> 4;
               case 48 -> 36;
               case 49 -> 18;
               case 50 -> 14;
               case 51 -> 26;
               case 52 -> 56;
               case 53 -> 34;
               case 54 -> 21;
               case 55 -> 20;
               case 56 -> 0;
               case 57 -> 38;
               case 58 -> 63;
               case 59 -> 31;
               case 60 -> 37;
               case 61 -> 45;
               case 62 -> 19;
               default -> 55;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      g[0] = "R}%j+5Ng'61!^dl'5)Xa6j80T!$!84H}'j.)Sk-3w\u0017Ta&+.";
      g[1] = "M+\u0007g\fDQ1\u0005;\u0016PA2N*\u0011CGw\u0003&\u0013\\C7\u0004g?SQ-\u0012(\u001dEa6\r$\u001f_F";
      g[2] = void.class;
      i[2] = "java/lang/Void";
      g[3] = "\u0013\fAA\u0019q\u000f\u0016C\u001d\u0003e\u001f\u0015\b\f\u0007m\u0019\u0010RA\u0002i\f\u0012\bȶ";
      g[4] = "Fw\fX*\u001aoN\u0010B(FuZ\u0000AcWrI\u0006\u0004>QiO\nD*\u001aN^\u0017^$Zz\u0000";
      g[5] = "C\u0016\u0000&\f\u000e]\u001e\u001aik\u000fL\u0005\u00173M\t";
      g[6] = "\u0007)Py>6\f&A6_8\u0007-El";
      g[7] = "^\u0005{~g@B\u001fy\"}TR\u001c23y\\T\u0019h~|XA\u001b2ơ";
      g[8] = "?5RYq|4:C\u0016\u0016d0&EZ3u";
      g[9] = "XC\u0003\u0004zDDY\u0001X`PTZJIdXR_\u0010\u0004ї";
      g[10] = boolean.class;
      i[10] = "java/lang/Boolean";
      g[11] = "Xz2Y.kD`0\u00054\u007fTc{\u00140wRf!Y5sGd{Я";
      g[12] = "~X\u0017~<-~X\u0000\"0\"d\u0013\u0000<07cbRe`";
      g[13] = "Gq2_Uj[k0\u0003O~Kh{\u0012KvMm!_FoA-3\u0014Fk]q0_JpLv9\u0014\tRGg \u001dB\\Iw0\u0016HmQ";
      g[14] = "m\u0013Yp$)q\t[,>=a\n\u0010=9.gO\\788,#W02\u0011c\u000f_93.@\u0000M;";
      g[15] = "e1!\\Uyy+#\u0000Omi(h\u0011H~om$\u001bIh$\n\u0004\u001bIhk!*\u0017";
      g[16] = "\u0010 (AU\u0004\f:*\u001dO\u0010\u001c9a\fH\u0003\u001a|-\u0006I\u0015Q9*\u0016\t8476";
      g[17] = "\u0013</\u0004]o\u000f&-XG{\u001f%fICs\u0019 <\u0004Nj\u0015`.ONn\t<-\u0004Bu\u0018;$O\u0001W\u0013*=FJ";
      g[18] = "ME<[\\GQ_>\u0007FSA\\u\u0016B[GY/[G_R[uŵ";
      g[19] = "\u001b%]_*3\u0007?_\u00030'\u0017<\u0014\u00124/\u00119N_1+\u0004;\u0014ӑ";
      g[20] = "?1S:O\t#+QfU\u001d3(\u001awQ\u00155-@:\\\f9mRq\\\b%1Q:P\u001346Xq\u0013(?$SxX\u001d2/QYR\u0018%/Q";
      g[21] = "CR\u00113Xm_H\u0013oByOKX~FqIN\u00023Cu\\LXĎ";
      g[22] = "\u001cSG\u0014\u0013\f\u001cSPH\u001f\u0003\u0006\u0018PV\u001f\u0016\u0001i\u0007\tI";
      g[23] = "VA5=H\bVA\"aD\u0007L\n\"\u007fD\u0012K{r\"\u0015";
      g[24] = "9\u001aH+\u000b&%\u0000Jw\u001125\u0003\u0001f\u0015:3\u0006[+\u0010>&\u0004\u0001ϖ";
      g[25] = "\u0013\u0002t0z\u001a\u000f\u0018vl`\u000e\u001f\u001b=}d\u0006\u0019\u001eg0a\u0002\f\u001c=ͤ";
      g[26] = "Xh|$']Dr~x=ITq5i9ARto$4X^4\\f:JVvh";
      g[27] = " >VVf\u0011>6L\u0019.\u0011$<T^'\nd\u001cOY;\u0011':R";
      g[28] = "Ax\rjj^AjH\u000e?H\u0015{Mc\u001fU\u001dwXh82AxU7-C\u0004|MbT";
      g[29] = "0zhL\u001eda};Pyxj>9p\u001eAj8T\u0015\u0013!i~8\u0015\u0001d\ry4@\u001dpr!,JE\u001d";
      g[30] = "TK}Ja3A\u000b!M\u001b(P\b\rT}?=\u001d>O&!\u0000\u00185\r`SW\r'R \"D\r}\\\u001bj]\u0018#Xd2E\u0012{5";
      g[31] = "\u001fK?\b,\u0018OC&RM՜!\u0016-\n/\n\u0019E%\n3c";
      g[32] = "Y]GE--\u001cY_\u0010T&\rXB\u0007(1\u001al^\u0016\u001f;\u0005RJ\u001a8\\Y]GE--\u001cY_\u0010Te\u0000[G\u0011+=\u0018Q\u001f|";
      g[33] = "!x\"j\u0015Z$r':d\u0010'5\u001ff\u0018\n$8Y>\u000b\u0010sq$n\u001bTqI`a\b\u000f'68y\u0002WJ";
      g[34] = "p<o\u0002D(!=6\\xˊJd\"^\b4%2-W\u0012I";
      g[35] = "sMjf\u0002\u0000?\u001b:rp\u0018\"\u0006x\u0000LN>\u0015`eI\u0003qM\u0004";
      g[36] = "`i\u0007;\u001fh1nT'x~0/u6\u0011m )V x,:mGb\u001d-c?\u0000[";
      g[37] = "\u0010!\u0012=.\u001b@)\u000bgOű.-Cg/\u0007W|D43`";
      g[38] = "<fbG'W=?0\u0000\u001eS}l&RbU{\u0001`\u0000pTs\u007f,V @\u0001";
      g[39] = "\n\"\u007fRp6\\%|RMʿg/~\u0002qz\u001d($Dr\u0007^!qX x\u00069{\u0000M";
      g[40] = "8[s\fN?9\u0002!Kw4bF\u0000\u0019\u001c:\u0005^|\u0012\u001b<jZ*AJZ<\\!\u0014\u001a%dD+Lw";
      g[41] = "'\r\u0019\b\u0004y'\u001f\\l[n^\u0006I\u0000Ws\u001eXJ\u0017\u0003-c\bZS\u0001\u0015";
      g[42] = "\u001eL\u0016m].R\u001aFy/0K\f>f_,\"H\u0017p\u0016h_\u0018\u00074\u0014P";
      g[43] = "\u0002\u007f2A@BRw+\u001b!Ӑ<\"aK[H\u0007$<BN9";
      g[44] = "&WCF\u000fK5ZJ\tlƝIE\\U\u001dO.VQ\\R";
      g[45] = "\u001eS`Kk\u001b\u001a[eN\u001a\u0018\u0010\\;GMON\fb+t\u0015O\r\"QsO\t\u000e";
      g[46] = "z2'5\u0001o):')hω\u0016+1fX*(t?%\u0005W";
      g[47] = "P\u001a\u0002\u0004\u0006~\f\u0001\u0017\bl\n%< 30AP\u001a\u0002\u0004\u0006~\f\u0001\u0017\b";
      g[48] = "Su(\u00101g\u0011\"5\n\u000fƴc|s\u000bv4\u000e>$\u0016l";
      g[49] = "XQ\u0012\u0016\u0016dMZ\u0018\u0001(%R^\f\u0017EY\fQ\u000f\u0017E&TI\u0005O(";
      g[50] = ";\nx\u001b[\r?\u0002}\u001e*\u00059\u0014'\u001cF7mU\u007fD*\u000e7V{\u0006P\tm\u0010x{\u0013\u00008\f*\u0004K\u00182TG";
      g[51] = "N\u001c'{N\u001e\fK:ap\u001a~\u0015\"9\r\u001a\u0012O'd\u0000sNB~\u007f\u0019\u001f\u0014G#rp";
      g[52] = "zI\u0014]\u001dK*A\r\u0007|ϸDFNP\u001aQ?\u0016FI@";
      g[53] = "?(iE\u001b\u001d:qe]*\u00065\u0013fA\u0015\u0003/~bI\u0010\u0006";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     g[var4] = var13;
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
               var12 = D(431517929986299L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(431517929986299L, 0L);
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
                     g[var4] = var19;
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
               var23 = D(431517929986299L, 0L);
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
         if (var8 != 'z' && var8 != 165 && var8 != 225 && var8 != 'r') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'H') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 208) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 165) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 225) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_D18B59" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
