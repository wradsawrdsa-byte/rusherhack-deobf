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
import net.minecraft.class_1934;
import net.minecraft.class_640;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinAbstractClientPlayer;
import org.rusherhack.client.api.accessors.entity.IMixinPlayerInfo;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_BFD738 extends ToggleableModule {
   private class_1934 A;
   private final EnumSetting<Enum_940FB0> ή;
   private static final long a = C_D10D50.a(-5063033715903024477L, 1059561580490490933L, MethodHandles.lookup().lookupClass()).a(3166185593239L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[65];
   private static final String[] g = new String[65];

   private void Ą(class_1934 var1) {
      long var2 = a ^ 44648288480494L;
      long var10000 = -8040296510276239535L;
      int var8 = C_95FCAA.ǘ();
      long var10001 = -8038615707034537560L;
      long var10002 = -8040515683739109995L;
      long var10003 = -8039207454197144658L;
      Globals.mc.field_1761.method_2907(var1);
      int var4 = var8;
      var10000 = -8038615707034537560L;
      var10001 = -8040658595566448387L;
      IMixinAbstractClientPlayer var10 = (IMixinAbstractClientPlayer)Globals.mc.field_1724;
      var10001 = -8039277759872787169L;
      class_640 var7;
      class_640 var11 = var7 = var10.invokeGetPlayerInfo();

      label20: {
         try {
            if (var4 != 0) {
               break label20;
            }

            if (var11 == null) {
               return;
            }
         } catch (class_151 var6) {
            var10001 = -8040454038856561322L;
            throw a(var6);
         }

         var11 = var7;
      }

      IMixinPlayerInfo var12 = (IMixinPlayerInfo)var11;
      var10002 = -8040566093137982099L;
      var12.invokeSetGameMode(var1);
   }

   @Override
   public String getMetadata() {
      long var1 = a ^ 57656027667687L;
      long var10001 = 2334436836081959163L;
      var10001 = 2333030387301744502L;
      return this.ή.getDisplayValue();
   }

   @Subscribe
   private void Ƀ(EventUpdate var1) {
      long var2 = a ^ 98514750199162L;
      long var10002 = -6198932181163964058L;
      var10002 = -6197959054970088766L;
      Enum_940FB0 var10001 = this.ή.getValue();
      var10002 = -6197885774221476981L;
      var10002 = -6197368194375904921L;
      this.Ą(var10001.gameType);
   }

   @Override
   public void onEnable() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_BFD738.a J
      // 03: ldc2_w 66387257442292
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4363649286906205109
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 11: istore 3
      // 12: iload 3
      // 13: ifne 78
      // 16: ldc2_w -4365380702033747278
      // 19: lload 1
      // 1a: pop2
      // 1b: pop2
      // 1c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1f: ldc2_w -4361990127657178250
      // 22: lload 1
      // 23: pop2
      // 24: pop2
      // 25: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 28: ifnull 6e
      // 2b: goto 3b
      // 2e: ldc2_w -4363841402889314740
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast net/minecraft/class_151
      // 37: invokestatic org/rusherhack/client/impl/Module_BFD738.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a: athrow
      // 3b: aload 0
      // 3c: ldc2_w -4365380702033747278
      // 3f: lload 1
      // 40: pop2
      // 41: pop2
      // 42: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 45: ldc2_w -4363902906051615089
      // 48: lload 1
      // 49: pop2
      // 4a: pop2
      // 4b: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 4e: ldc2_w -4362440620591103627
      // 51: lload 1
      // 52: pop2
      // 53: pop2
      // 54: invokevirtual net/minecraft/class_636.method_2920 ()Lnet/minecraft/class_1934;
      // 57: ldc2_w -4363432882813296303
      // 5a: lload 1
      // 5b: pop2
      // 5c: pop2
      // 5d: putfield org/rusherhack/client/impl/Module_BFD738.A Lnet/minecraft/class_1934;
      // 60: return
      // 61: ldc2_w -4363841402889314740
      // 64: lload 1
      // 65: pop2
      // 66: pop2
      // 67: checkcast net/minecraft/class_151
      // 6a: invokestatic org/rusherhack/client/impl/Module_BFD738.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6d: athrow
      // 6e: aload 0
      // 6f: ldc2_w -4362816071113900192
      // 72: lload 1
      // 73: pop2
      // 74: pop2
      // 75: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.toggle ()V
      // 78: return
   }

   public Module_BFD738() {
      long var1 = a ^ 46279322682039L;
      int var10001 = 2 ^ 3;
      int var10003 = 2 & 5;
      short var10006 = 31542;
      long var10007 = 8529687758684893633L ^ var1;
      short var11 = 17781;
      long var10008 = 9028837440659656579L ^ var1;
      var10008 = -4741813049352118609L;
      super("Gamemode", "Change your gamemode client-side", ModuleCategory.MISC);
      short var13 = 14058;
      long var10009 = 1611904002473327646L ^ var1;
      var10009 = -4740192041551418437L;
      var10009 = -4742185583491742025L;
      this.ή = new EnumSetting<>("Gamemode", Enum_940FB0.CREATIVE);
      long var10005 = -4740753067203548558L;
      long var10 = -4741465092731380718L;
      this.A = class_1934.field_9215;
      boolean var7 = true;
      long var10004 = -4740900344122573555L;
      this.setDrawn((boolean)var10003);
      int var4 = 1;
      Setting[] var3 = new Setting[var10001];
      var4 = (boolean)1;
      var4 = 3 ^ 3;
      boolean var8 = true;
      var10005 = -4740729615619055957L;
      var3[var4] = this.ή;
      d<"f">(this, var3, -4740969376087622314L, var1);
   }

   @Subscribe
   private void Ǵ(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_BFD738.a J
      // 03: ldc2_w 24638137650248
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 3516500005324414967
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 11: istore 4
      // 13: aload 0
      // 14: astore 5
      // 16: aload 1
      // 17: ldc2_w 3516650047111791878
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 20: dup
      // 21: astore 0
      // 22: iload 4
      // 24: ifne 4e
      // 27: instanceof net/minecraft/class_2703
      // 2a: ifeq ea
      // 2d: goto 3d
      // 30: ldc2_w 3516378189267414512
      // 33: lload 2
      // 34: pop2
      // 35: pop2
      // 36: checkcast net/minecraft/class_151
      // 39: invokestatic org/rusherhack/client/impl/Module_BFD738.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c: athrow
      // 3d: aload 0
      // 3e: goto 4e
      // 41: ldc2_w 3516378189267414512
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast net/minecraft/class_151
      // 4a: invokestatic org/rusherhack/client/impl/Module_BFD738.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d: athrow
      // 4e: checkcast net/minecraft/class_2703
      // 51: dup
      // 52: astore 1
      // 53: ldc2_w 3515489663521928890
      // 56: lload 2
      // 57: pop2
      // 58: pop2
      // 59: invokevirtual net/minecraft/class_2703.method_46329 ()Ljava/util/List;
      // 5c: ldc2_w 3516036447560939483
      // 5f: lload 2
      // 60: pop2
      // 61: pop2
      // 62: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 67: astore 0
      // 68: aload 0
      // 69: ldc2_w 3515630049947503184
      // 6c: lload 2
      // 6d: pop2
      // 6e: pop2
      // 6f: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 74: ifeq ea
      // 77: aload 0
      // 78: ldc2_w 3516568277221084673
      // 7b: lload 2
      // 7c: pop2
      // 7d: pop2
      // 7e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 83: checkcast net/minecraft/class_2703$class_2705
      // 86: astore 7
      // 88: aload 1
      // 89: ldc2_w 3516883011175974167
      // 8c: lload 2
      // 8d: pop2
      // 8e: pop2
      // 8f: invokevirtual net/minecraft/class_2703.method_46327 ()Ljava/util/EnumSet;
      // 92: ldc2_w 3515834106119709933
      // 95: lload 2
      // 96: pop2
      // 97: pop2
      // 98: invokevirtual java/util/AbstractCollection.iterator ()Ljava/util/Iterator;
      // 9b: astore 6
      // 9d: aload 6
      // 9f: ldc2_w 3515630049947503184
      // a2: lload 2
      // a3: pop2
      // a4: pop2
      // a5: invokeinterface java/util/Iterator.hasNext ()Z 1
      // aa: ifeq 68
      // ad: aload 6
      // af: ldc2_w 3516568277221084673
      // b2: lload 2
      // b3: pop2
      // b4: pop2
      // b5: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // ba: checkcast net/minecraft/class_2703$class_5893
      // bd: iload 4
      // bf: ifne 83
      // c2: ldc2_w 3515361127435386911
      // c5: lload 2
      // c6: pop2
      // c7: pop2
      // c8: getstatic net/minecraft/class_2703$class_5893.field_29137 Lnet/minecraft/class_2703$class_5893;
      // cb: if_acmpne 9d
      // ce: aload 5
      // d0: iload 4
      // d2: ifne ba
      // d5: aload 7
      // d7: ldc2_w 3515565917279682893
      // da: lload 2
      // db: pop2
      // dc: pop2
      // dd: invokevirtual net/minecraft/class_2703$class_2705.comp_1110 ()Lnet/minecraft/class_1934;
      // e0: ldc2_w 3516698748479820525
      // e3: lload 2
      // e4: pop2
      // e5: pop2
      // e6: putfield org/rusherhack/client/impl/Module_BFD738.A Lnet/minecraft/class_1934;
      // e9: return
      // ea: return
   }

   @Override
   public void onDisable() {
      long var1 = a ^ 21766940834517L;

      try {
         long var10000 = -4158473039244302445L;
         long var4 = -4155073433558274473L;
         if (Globals.mc.field_1687 != null) {
            long var10002 = -4156585761950096272L;
            var10002 = -4156316530027659576L;
            this.Ą(this.A);
         }
      } catch (class_151 var3) {
         long var10001 = -4156353026296063123L;
         throw a(var3);
      }
   }

   static {
      b();
      long var0 = a ^ 11290137706222L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[3];
      int var7 = 0;
      String var6 = "£\u0090tîÌÈ¤Y$¿\u0091\u0088\u009cYÌ\u009c±þ0@QN·qV\u0012s\u0012¦Oo ÞÀ\u0000ö;\u000f\r\u0087\u0006\u008bN.nN8\u0019N½\u0099¹ÿ´c÷Eóö\u0011¯\u0099Fnüë\u009e3È\u0000öv ¿\\0\u0017Ñ^gâ\u00817V¤(#Þ\b\bI¬\u0006Û¯\u0002ûG=L\u001eª¯Ý1 Ü¯Em\u001b5\u0091\u0097(\u0086\u008cº\u000bH#=\u0097(lêÃ\u0014o\u0082¥ÿÈ\u0003æf¿Ó";
      int var8 = "£\u0090tîÌÈ¤Y$¿\u0091\u0088\u009cYÌ\u009c±þ0@QN·qV\u0012s\u0012¦Oo ÞÀ\u0000ö;\u000f\r\u0087\u0006\u008bN.nN8\u0019N½\u0099¹ÿ´c÷Eóö\u0011¯\u0099Fnüë\u009e3È\u0000öv ¿\\0\u0017Ñ^gâ\u00817V¤(#Þ\b\bI¬\u0006Û¯\u0002ûG=L\u001eª¯Ý1 Ü¯Em\u001b5\u0091\u0097(\u0086\u008cº\u000bH#=\u0097(lêÃ\u0014o\u0082¥ÿÈ\u0003æf¿Ó"
         .length();
      char var5 = 'H';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new String[3];
            return;
         }

         var5 = var6.charAt(var4);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 29902;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_BFD738", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_BFD738" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 10;
               case 1 -> 20;
               case 2 -> 0;
               case 3 -> 12;
               case 4 -> 1;
               case 5 -> 22;
               case 6 -> 34;
               case 7 -> 13;
               case 8 -> 23;
               case 9 -> 36;
               case 10 -> 49;
               case 11 -> 52;
               case 12 -> 43;
               case 13 -> 6;
               case 14 -> 11;
               case 15 -> 16;
               case 16 -> 39;
               case 17 -> 53;
               case 18 -> 32;
               case 19 -> 61;
               case 20 -> 55;
               case 21 -> 7;
               case 22 -> 35;
               case 23 -> 19;
               case 24 -> 9;
               case 25 -> 62;
               case 26 -> 63;
               case 27 -> 8;
               case 28 -> 14;
               case 29 -> 40;
               case 30 -> 46;
               case 31 -> 27;
               case 32 -> 2;
               case 33 -> 42;
               case 34 -> 56;
               case 35 -> 25;
               case 36 -> 44;
               case 37 -> 38;
               case 38 -> 3;
               case 39 -> 17;
               case 40 -> 24;
               case 41 -> 21;
               case 42 -> 5;
               case 43 -> 51;
               case 44 -> 59;
               case 45 -> 48;
               case 46 -> 18;
               case 47 -> 57;
               case 48 -> 60;
               case 49 -> 31;
               case 50 -> 41;
               case 51 -> 54;
               case 52 -> 26;
               case 53 -> 50;
               case 54 -> 4;
               case 55 -> 15;
               case 56 -> 37;
               case 57 -> 28;
               case 58 -> 45;
               case 59 -> 33;
               case 60 -> 58;
               case 61 -> 30;
               case 62 -> 29;
               default -> 47;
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
      f[0] = "nE\u0000-RDr_\u0002qHPb\\I`LXdY\u0013-I\\q[Iʓ";
      f[1] = "m\u0011\u0017p~Fm\u0011\u0000,rIwZ\u00002r\\p+Rg \u001b";
      f[2] = "}.[y\u0001?a4Y%\u001b+q7\u00124\u001f#w2Hy\u001a'b0\u0012կ";
      f[3] = "C'hP\u0002\u0011_=j\f\u0018\u0005O>!\u001d\u001f\u0016I{|\u001b\u0004\u0010E;hP5\nY8\\\u001b\u0004\u0010E;h";
      f[4] = "_X*I5nCB(\u0015/zSAc\u0004+rUD9I&kY\u0004+\u0002&oEX(I*tT_!\u0002iV_N8\u000b\"XQ^(\u0000(iI";
      f[5] = ")a\u0018Ab<5{\u001a\u001dx(%xQ\f| #}\u000bAq9/=\u0019\nq=3a\u001aA}&\"f\u0013\n>\u0004)w\n\u0003u";
      f[6] = "Zx\u0018bS sA\u0004xQ|iU\u0014{\u001amnF\u0012>Gku@\u001e~S RQ\u0003d]`f\u000f";
      f[7] = void.class;
      g[7] = "java/lang/Void";
      f[8] = boolean.class;
      g[8] = "java/lang/Boolean";
      f[9] = "75t(im+/vtsy;,=etj=i}ioq>.pgoq7)=rbh=i]ioq>.pgoq7)";
      f[10] = "s\u0016\u0000wfBx\u0019\u00118\u001bZk\u001e\u0018q";
      f[11] = ",%?\nu)0?=Vo= <vGk5&9,\nn13;v͘";
      f[12] = int.class;
      g[12] = "java/lang/Integer";
      f[13] = "\u0015k\u0018@MJ\u0015k\u000f\u001cAE\u000f \u000f\u0002AP\bQ__\u0010";
      f[14] = "\u0016v37\u000b(\u0016v$k\u0007'\f=$u\u00072\u000bLq*P";
      f[15] = "6zax|.6zv$p!,1v:p4+@$c ";
      f[16] = "4hm </4hz|0 .#zb05)R/=i";
      f[17] = "\u0013MzLX\f\u000fWx\u0010B\u0018\u001fT3\u0001F\u0010\u0019QiLK\t\u0015\u0011{\u0007K\r\tMxLG\u0016\u0018Jq\u0007\u0004-\u0013Xz\u000eO\u0018\u001eSx/E\u001d\tSx";
      f[18] = "w\b\u00033\u001cjk\u0012\u0001o\u0006~{\u0011J~\u0002v}\u0014\u00103\u000foqT#q\u0001}y\u0016\u0017";
      f[19] = "NOI\u0019[cNO^EWlT\u0004^[WySu\n\u0003\u0000";
      f[20] = "uBo<dWiXm`~Cy[&qzK\u007f^|<wRs\u001eiquGiCg`e\f\u007f^|{b[4yE{nKt`dsoGhyfty";
      f[21] = "!g\u001e\u000b;~=}\u001cW!j-~WF%b+{\r\u000b({';\u0018F*n=f\u0016W:%+{\rL=r`\\4L1b T\u001bV=y/v\rf%b+{\ru%j7p\u000b";
      f[22] = "K\u001b.[NJK\u001b9\u0007BEQP9\u0019BPV!lA\u0013";
      f[23] = "D%d\u001bR$X?fGH0H<-VO#NypPT%B9d\u001bs4_#j[G";
      f[24] = "Y.[dyBR!J+\u0018LY*Nq";
      f[25] = "'Y\u0011\u000f$\u001d'Y\u0006S(\u0012=\u0012\u0006M(\u0007:cW\u0016yG";
      f[26] = "1r\b8P\u0017/z\u0012w;\f.~-<\n";
      f[27] = "70tD\tJ)8n\u000bnK8#cQHM";
      f[28] = ")[|0o\u00175A~lu\u0003%B5}q\u000b#Go0|\u0012/\u0007~hx\f2Z5px\u00161Fiu3'0LujM\u0003%B~j";
      f[29] = "w\f_gwFw\fH;{ImGH%{\\j6\u0019|#\u0019";
      f[30] = "tE^W+jtEI\u000b'en\u000eI\u0015'pi\u007f\u0018Nv0>CF\u00185pE\u0015\u0012@u";
      f[31] = "3v3xnx-~)7\fd*c";
      f[32] = "T\u000b\u0018\u000e\u00064T\u000b\u000fR\n;N@\u000fL\n.I1^\u0017[n\u001e\r\u0000A\u0018.e\\[\u0010^";
      f[33] = "\u000bfjt\u00122\u0002,iM+TwT[\f>C:,| Y|\u0006%6#";
      f[34] = "'P\u001a\u0007:\u0000-\u0003\b\u0007\u0006\tpG-^}\u001eyR\u0010ao\u0002`Va\u0000?\u0004xG\u000b]f\u0019x;";
      f[35] = "\u007f8 [g\fv6%\b\\\t/0 U\u000b^qgx90\u001c/`4]d_r;";
      f[36] = "\f55'lW\u0013zc*WG\u000ex\u0001<3U\u000e\u0004?dgI\u0018y1)6Xc";
      f[37] = "\n-%KID\u00164%\u00145O\u000718\u0011Y}VscL\n*\u000b-1\u0010ZNS.i\u00045";
      f[38] = "O\u0001n\u000b[\rD\u0004 \u001b 354Uy\u001b\u0018\u0004\u001de\u0002\u0010\u001dJ\r";
      f[39] = "\u000b-$e\u0005m\u0002g'\\\u00188_;\u0015-\u000f<:+$?\u0015*Z:7d";
      f[40] = "(]0\u001di\u001b'Y8\u0015Yǻ\u0018V&Hb\u0010v[5Ah+";
      f[41] = "/[\bX\u0003\\'\u0000U\bb] \u001bJg\u0002\n}\nM\u001a\fG,\u001b6";
      f[42] = "\u001d97\u0016o\u0018\u0019'h\n^K\u0012=V\u00045G\u0012=\u000e\u000e$H\u0003\"j\u000b!_\u0006A";
      f[43] = "Y\u0011(7L%\u0003\u001ck.\"Q`\f:,@c\u0000\u001d)w";
      f[44] = "\u0004n{\u001b\u0016D\u000b%fJ,\u001f\u000f!{@A%\u0004#SJI\u0013,8pN,\u0003\u0004<~XL\u0012\u0017g\u001c\u001f]C\u0018f!\u001cH\u001e\u0012_";
      f[45] = "MM-)>UDC(z\u0005P\u001dE-'R\u0007C\u0016pKlRC\u00161+8\u000e\u0019Y";
      f[46] = "0HaMa1jE\"T\u000fe\tAn\u000e?tn\u0019|\nk\f`X%\u0005wk8J!Q\u000f";
      f[47] = "t'?+.\\.*|2@ŭM:-0\"\u001a-+>k@]<z1j}^)';S";
      f[48] = "+S\u0006\f\u0016\u0001\"]\u0003_-\u0004{[\u0006\u0002zS$\u0006]nG\u0010`G\u0006TL\u0007}S";
      f[49] = "LT%E\t\u001fNJ\u007fDh\u0007TAaW\u0014\u0001R,y\u000eVYIKqU\u000b\t(";
      f[50] = "V*K\u001d\u0006!V\"V\u0014e'\u0000=E\f\u00190\u0017\tI\u000b\u0019<\u000b=_wYb\u0017nE\u0005\bm\u0010j$K\u0014`\u001ck\u0019H\u0001=\u0016R";
      f[51] = "\u0010Ff\u0005;\u000b\u0010N{\fX\fFBE\u00151\bM>4\u0016\"\u0012\u0013Uk\u0016'G+\u0002xR)N\u0016\u0001m\u000f#w";
      f[52] = "\u0004[tJ\bl\f\u0000)\u001aik\u000f\u0010\f\u0018\u0019wfV3\u000f\f3\r\t3\nY\u000b";
      f[53] = "\u0002@\u001fL{B\u0013SD.nC\u0012I\u0010y1\u0018F\u0010|SmA\u001dV\u001cB~\u001a";
      f[54] = "A!\u001eZwV\u001b,]C\u0019ύx{\nY!W\u001eqYK!";
      f[55] = "|K6Y\u000b\u0002$HnMd\u0007aF%V\u0018\u0001g+=\u000fZY|L5T\u0007\t\u001d";
      f[56] = "xe\u0012\u001cRc#y\u001c]h1zx\u0013J?e*,L\u0019h<kpM\u001cTgw~\f";
      f[57] = "\f=;\u000b\roXaaDuj\b-dR\u0019X_`>\rur\b2fN\u0015c\u001bi\u0004";
      f[58] = "g\u000eaW\u00165{\u0017a\bj>j\u0012|\r\u0006\f;P'P[[c\u0016\"\u0011\u000b\"a\bx\u0010j";
      f[59] = "{I(\u0003Y?y\u000bc\u0010%7y\u0013i=\u001ce'N\u0011\u0017H?|\rq\u0006[d\u001e";
      f[60] = "{$g\u0007\u0003kk?l\u0013fev;f\n\u000b\u0019-%4\u001f_$.0i\u0015f";
      f[61] = "\tQ[<}\u000fX\u0012\u0007-\u0003G7\u0013\u000f>f\u0017]NV#fk\b\u0015T9\u007f\u0001ULI9\u0003";
      f[62] = "\bD(F-\u001f\u0018\u00026S\u0010\u0015\u0003D0U};\bF\u000fRy\u0005\b@\u0016P~\u0013eT9Dq\u0014\u0005C2\bvt";
      f[63] = "P\u0001\u001dL[{\u0004]G\u0003#~T\u0011B\u0015OL\u0003\\\u001aM#fT\u000e@\tCwGU\"NR&HT\u001fMG{Bm";
      f[64] = "l\u001fUDfUi]\u0006X\u0017Hlg\u0006MsO<\f\u000fCv\u001c";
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
               var12 = D(1752577092104505L, 0L);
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
               var23 = D(1752577092104505L, 0L);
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
               var23 = D(1752577092104505L, 0L);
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
         if (var8 != 'e' && var8 != 222 && var8 != 't' && var8 != 'x') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'f') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 193) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'e') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 222) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 't') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_BFD738" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
