package org.rusherhack.core.feature;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public interface IFeatureConfigurable extends IFeature {
   long bb = C_D10D50.a(-401454252058188402L, -2149578224359498132L, MethodHandles.lookup().lookupClass()).a(104435032912248L);
   String eb;
   Object[] rb = new Object[37];
   String[] sb = new String[37];

   default void registerSettings(Setting<?>... var1) {
      long var2 = bb ^ 102153742521825L;
      IFeatureConfigurable var5 = this;
      Setting[] var8;
      int var6 = (var8 = var1).length;
      int var10000 = 2 & 5;
      boolean var10002 = true;

      for (int var7 = var10000; var10000 < var6; var10000 = var7) {
         Setting var4 = var8[var7];
         long var10001 = 4640686117548254787L;
         List var9 = var5.getSettings();
         long var10 = 4641728511354763609L;
         var9.add(var4);
         var7++;
         long var10003 = 4641646441202245255L;
         var4.setAttachedFeature(var5);
      }
   }

   List<Setting<?>> getSettings();

   default Setting<?> getSetting(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/feature/IFeatureConfigurable.bb J
      // 003: ldc2_w 84013119410499
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 8
      // 00b: ldc2_w -4267830028056130937
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/core/setting/NullSetting.Ħ ()[I
      // 014: aload 1
      // 015: ldc "P"
      // 017: ldc2_w -4266085379007816179
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: checkcast java/lang/String
      // 020: ldc "\u0007"
      // 022: ldc2_w -4266635115907936404
      // 025: lload 2
      // 026: pop2
      // 027: pop2
      // 028: checkcast java/lang/String
      // 02b: invokestatic org/rusherhack/core/utils/Pair.$ (Ljava/lang/String;)Ljava/lang/String;
      // 02e: ldc2_w -4266514974383921542
      // 031: lload 2
      // 032: pop2
      // 033: pop2
      // 034: checkcast java/lang/CharSequence
      // 037: checkcast java/lang/CharSequence
      // 03a: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 03d: getstatic org/rusherhack/core/feature/IFeatureConfigurable.eb Ljava/lang/String;
      // 040: ldc2_w -4266085379007816179
      // 043: lload 2
      // 044: pop2
      // 045: pop2
      // 046: checkcast java/lang/String
      // 049: invokestatic org/rusherhack/core/command/exceptions/DispatchException.$ (Ljava/lang/String;)Ljava/lang/String;
      // 04c: ldc2_w -4267155488847648856
      // 04f: lload 2
      // 050: pop2
      // 051: pop2
      // 052: checkcast java/lang/String
      // 055: invokevirtual java/lang/String.split (Ljava/lang/String;)[Ljava/lang/String;
      // 058: dup
      // 059: astore 11
      // 05b: bipush 5
      // 05c: bipush 3
      // 05d: ishr
      // 05e: bipush 1
      // 05f: dup
      // 060: pop2
      // 061: aaload
      // 062: astore 6
      // 064: aload 8
      // 066: ldc2_w -4267978752586784031
      // 069: lload 2
      // 06a: pop2
      // 06b: pop2
      // 06c: invokeinterface org/rusherhack/core/feature/IFeatureConfigurable.getSettings ()Ljava/util/List; 1
      // 071: ldc2_w -4266424238972035862
      // 074: lload 2
      // 075: pop2
      // 076: pop2
      // 077: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 07c: astore 7
      // 07e: astore 4
      // 080: aload 7
      // 082: ldc2_w -4267874183379328359
      // 085: lload 2
      // 086: pop2
      // 087: pop2
      // 088: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 08d: ifeq 163
      // 090: aload 7
      // 092: ldc2_w -4266169599637058394
      // 095: lload 2
      // 096: pop2
      // 097: pop2
      // 098: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 09d: checkcast org/rusherhack/core/setting/Setting
      // 0a0: dup
      // 0a1: astore 0
      // 0a2: ldc2_w -4266539906247488652
      // 0a5: lload 2
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: invokeinterface org/rusherhack/core/interfaces/INamed.getAliases ()[Ljava/lang/String; 1
      // 0ad: dup
      // 0ae: astore 9
      // 0b0: arraylength
      // 0b1: istore 10
      // 0b3: bipush 3
      // 0b4: bipush 2
      // 0b5: ishr
      // 0b6: bipush 1
      // 0b7: dup
      // 0b8: pop2
      // 0b9: dup
      // 0ba: istore 5
      // 0bc: iload 10
      // 0be: if_icmpge 080
      // 0c1: aload 9
      // 0c3: iload 5
      // 0c5: aaload
      // 0c6: aload 6
      // 0c8: ldc2_w -4266199034158645024
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: checkcast java/lang/String
      // 0d1: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 0d4: aload 4
      // 0d6: ifnull 0b9
      // 0d9: goto 0e9
      // 0dc: ldc2_w -4267782569361444511
      // 0df: lload 2
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: checkcast net/minecraft/class_151
      // 0e5: invokestatic org/rusherhack/core/feature/IFeatureConfigurable.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e8: athrow
      // 0e9: aload 4
      // 0eb: ifnull 08d
      // 0ee: aload 4
      // 0f0: ifnull 160
      // 0f3: ifeq 15b
      // 0f6: goto 106
      // 0f9: ldc2_w -4267782569361444511
      // 0fc: lload 2
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: checkcast net/minecraft/class_151
      // 102: invokestatic org/rusherhack/core/feature/IFeatureConfigurable.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 105: athrow
      // 106: aload 11
      // 108: arraylength
      // 109: bipush 3
      // 10a: bipush 5
      // 10b: iand
      // 10c: dup
      // 10d: dup
      // 10e: pop2
      // 10f: if_icmple 159
      // 112: goto 122
      // 115: ldc2_w -4267782569361444511
      // 118: lload 2
      // 119: pop2
      // 11a: pop2
      // 11b: checkcast net/minecraft/class_151
      // 11e: invokestatic org/rusherhack/core/feature/IFeatureConfigurable.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 121: athrow
      // 122: aload 0
      // 123: aload 1
      // 124: aload 6
      // 126: ldc2_w -4266335973548725294
      // 129: lload 2
      // 12a: pop2
      // 12b: pop2
      // 12c: invokevirtual java/lang/String.length ()I
      // 12f: bipush 3
      // 130: bipush 5
      // 131: iand
      // 132: dup
      // 133: dup
      // 134: pop2
      // 135: iadd
      // 136: ldc2_w -4268242465965212819
      // 139: lload 2
      // 13a: pop2
      // 13b: pop2
      // 13c: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 13f: ldc2_w -4266888488151866171
      // 142: lload 2
      // 143: pop2
      // 144: pop2
      // 145: checkcast java/lang/String
      // 148: invokevirtual org/rusherhack/core/setting/Setting.getSubSetting (Ljava/lang/String;)Lorg/rusherhack/core/setting/Setting;
      // 14b: areturn
      // 14c: ldc2_w -4267782569361444511
      // 14f: lload 2
      // 150: pop2
      // 151: pop2
      // 152: checkcast net/minecraft/class_151
      // 155: invokestatic org/rusherhack/core/feature/IFeatureConfigurable.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 158: athrow
      // 159: aload 0
      // 15a: areturn
      // 15b: iinc 5 1
      // 15e: iload 5
      // 160: goto 0bc
      // 163: aconst_null
      // 164: areturn
   }

   @Override
   default boolean reset() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/feature/IFeatureConfigurable.bb J
      // 03: ldc2_w 93063554696717
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -3203317179185029687
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/setting/NullSetting.Ħ ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: astore 4
      // 15: aload 4
      // 17: ldc2_w -3203450066021157457
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: invokeinterface org/rusherhack/core/feature/IFeatureConfigurable.getSettings ()Ljava/util/List; 1
      // 22: ldc2_w -3205290737209341020
      // 25: lload 1
      // 26: pop2
      // 27: pop2
      // 28: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 2d: dup
      // 2e: astore 0
      // 2f: ldc2_w -3203343813722475049
      // 32: lload 1
      // 33: pop2
      // 34: pop2
      // 35: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 3a: ifeq 7b
      // 3d: aload 0
      // 3e: ldc2_w -3204982288103433240
      // 41: lload 1
      // 42: pop2
      // 43: pop2
      // 44: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 49: checkcast org/rusherhack/core/setting/Setting
      // 4c: ldc2_w -3205144138856802660
      // 4f: lload 1
      // 50: pop2
      // 51: pop2
      // 52: invokevirtual org/rusherhack/core/setting/Setting.reset ()Z
      // 55: aload 3
      // 56: ifnull 7f
      // 59: goto 69
      // 5c: ldc2_w -3203235186533308881
      // 5f: lload 1
      // 60: pop2
      // 61: pop2
      // 62: checkcast net/minecraft/class_151
      // 65: invokestatic org/rusherhack/core/feature/IFeatureConfigurable.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 68: athrow
      // 69: pop
      // 6a: aload 0
      // 6b: goto 2f
      // 6e: ldc2_w -3203235186533308881
      // 71: lload 1
      // 72: pop2
      // 73: pop2
      // 74: checkcast net/minecraft/class_151
      // 77: invokestatic org/rusherhack/core/feature/IFeatureConfigurable.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7a: athrow
      // 7b: bipush 1
      // 7c: dup
      // 7d: dup
      // 7e: pop2
      // 7f: ireturn
   }

   static {
      f();
      long var0 = bb ^ 43034287573701L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("Ø\u0015ñS;\u0081¡Ò".getBytes("ISO-8859-1"));
      String var5 = c(var4).intern();
      byte var10001 = -1;
      eb = var5;
   }

   private static class_151 f(class_151 var0) {
      return var0;
   }

   private static String c(byte[] var0) {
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

   private static int u(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (sb[var4] != null) {
         return var4;
      } else {
         Object var5 = rb[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 59;
               case 1 -> 3;
               case 2 -> 5;
               case 3 -> 51;
               case 4 -> 40;
               case 5 -> 6;
               case 6 -> 12;
               case 7 -> 61;
               case 8 -> 49;
               case 9 -> 20;
               case 10 -> 0;
               case 11 -> 52;
               case 12 -> 34;
               case 13 -> 29;
               case 14 -> 19;
               case 15 -> 26;
               case 16 -> 44;
               case 17 -> 8;
               case 18 -> 36;
               case 19 -> 25;
               case 20 -> 28;
               case 21 -> 50;
               case 22 -> 56;
               case 23 -> 27;
               case 24 -> 9;
               case 25 -> 24;
               case 26 -> 14;
               case 27 -> 54;
               case 28 -> 57;
               case 29 -> 4;
               case 30 -> 62;
               case 31 -> 37;
               case 32 -> 42;
               case 33 -> 30;
               case 34 -> 11;
               case 35 -> 55;
               case 36 -> 43;
               case 37 -> 60;
               case 38 -> 38;
               case 39 -> 48;
               case 40 -> 46;
               case 41 -> 31;
               case 42 -> 7;
               case 43 -> 53;
               case 44 -> 32;
               case 45 -> 17;
               case 46 -> 13;
               case 47 -> 10;
               case 48 -> 1;
               case 49 -> 2;
               case 50 -> 33;
               case 51 -> 21;
               case 52 -> 41;
               case 53 -> 16;
               case 54 -> 18;
               case 55 -> 58;
               case 56 -> 39;
               case 57 -> 45;
               case 58 -> 47;
               case 59 -> 15;
               case 60 -> 35;
               case 61 -> 63;
               case 62 -> 23;
               default -> 22;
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

            sb[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void f() {
      rb[0] = "/ez\u0011\u001a\u001a3\u007fxM\u0000\u000e#|3\\\u0007\u001d%9nZ\u001c\u001b)yz\u0011;\n4ctQ\u000f";
      rb[1] = boolean.class;
      sb[1] = "java/lang/Boolean";
      rb[2] = "?I\u000e\u00181L!A\u0014WVM0Z\u0019\rpK";
      rb[3] = "%>M*a\b.1\\e\u0000\u0006%:X?";
      rb[4] = "z?B\u0017\u0017^d7XXuBc*";
      rb[5] = "qYi\u0012f\u0002mCkN|\u0016}@ _{\u0005{\u0005hYu\u0003kYk\u0012]1{JzIf\u0012]D`Z}\u0010kYo^x\u0012";
      rb[6] = "\u001e\u0005Fg\u0007N\u0002\u001fD;\u001dZ\u0012\u001c\u000f*\u001aI\u0014YR,\u0001O\u0018\u0019Fg;N\u001d\u001br,\u0001O\u0018\u0019F";
      rb[7] = "'o";
      rb[8] = "\u001e$]\u007f\u000e\n\u001e$J#\u0002\u0005\u0004oJ=\u0002\u0010\u0003\u001e\u0018dR";
      rb[9] = "\u000b,\u001d0\u0004>\u00176\u001fl\u001e*\u00075T}\u00199\u0001p\u001c{\u0017?\u0011,\u001f0?\r\u0001?\u000ek\u0004.";
      rb[10] = void.class;
      sb[10] = "java/lang/Void";
      rb[11] = "{?jWJCg%h\u000bPWw&#\u001aWDqcx\rQZgc]\u0018QD";
      rb[12] = "Cy&1\u0014\\Hv7~iD[q>7";
      rb[13] = "\nP\"gm\\\u007fp)h|\u0013\u0002h:ouZj";
      rb[14] = "J<Z#L4V&X\u007fV F%\u0013nQ3@`^bS,D Y#[9F+MyW.K=\u0013IW2U/InV\u0004]-X}J(J ";
      rb[15] = "~B\u000ev\u000b?bX\f*\u0011+r[G;\u00168t\u001e\u00006\r/cV\b;\u001c9?y'9\u0014/u";
      rb[16] = "R\u0004\b\fEw'$\u0003\u0003T8Z<\u0010\u0004]q2";
      rb[17] = "PXs?\u0002k[Wbpoo[KV;]r_Wf;";
      rb[18] = int.class;
      sb[18] = "java/lang/Integer";
      rb[19] = "UK:>(RY\u001crkPFeK<5l\r\u000fA&(ijU\u0004,f7\u0000_\u001e1cP";
      rb[20] = "he&u}Sb\u007f;p\u001aB ~(5\u001a\t'uu.p\u0003=hpIp@( &1z\\#eI";
      rb[21] = "\u001fW#M +\u0000F!rj!\u0001a9\u000ex'\u001dE)<|%\u0001U?\u001f\u0011r\u001eY=B.,\u0001Y(r/<\u001bK>Bt7\u0013AE";
      rb[22] = "q#0b&917$z@m'=M8:k$lwh\u007fuqQ?n*}p,3c0\u0004";
      rb[23] = "B\u001aB\u000e?!]\u000b@1a+\\>Y[U+\\\u0019EWaF\u0010\u001aK\ri,\u001a\u0000V\b\u000e$_\u0003\u001b\u0000i;N\u0001$";
      rb[24] = "^TJNNcAEHq\u0005iGFPq\rhVR\u0017\f\u0001eL+";
      rb[25] = ",,?o3c&6\"jTde.97/Hs57)9Bu(=Sdvso79nlnjP!8ceh--5y\u001c";
      rb[26] = "5@C2jEbT\u000fkSXaN\u0001\niDcQ@09\u0001}\u0004}";
      rb[27] = ",\u001c\u0003,.\u0018mPOn\u0016\r\u001d]B8*FwWX%/!-\u0012RkqK'\bOn\u0016";
      rb[28] = "'dY\u0003\u000eE3kJ\u001cj\u001b#u|\u0002\u000b\u001d5dNf\u0000\r>3Z\u001e\n\u00115v5";
      rb[29] = "Ttc\u0012SL^n~\u00174\\\tshG_Kd`1E\u000fH\u0000rl\u0011\b&\u000f6g\u0015ZB\u001dk3\u00124\u0016\u001bd0I^\u001c\u0001y5.";
      rb[30] = "+!)|q#k5=d\u0017\u007fm>.ukykSmb)&((:ve\u007f\u0011";
      rb[31] = "i/^`3\u007fc5CeTq46^ 4\u001521J5$,6!P>T";
      rb[32] = "fd~0Zaez}$:u0iZ1Ff<sn': /ha:\u0007`;|y\\";
      rb[33] = "i?MW\u0000J>+\u0001\u000e9Q9:5\u0002IMP3\u001f\u0005@\n-?\u0012\u001f9";
      rb[34] = "W\nc6rA\u001bPy4\u0003ğkTlvi\t\u0019Y$6z1";
      rb[35] = "\u0001\u00010\u0017,v\u0002\u001f3\u0003Lc:NpA&d[\b\"\u0017}\r\u0004Ou\u0011%lB\u001d#JL";
      rb[36] = "msE\u0019+\u0007giX\u001cL\u0016 fQY6\f;c*N-\u00164|\u0013J=\f?\f\u001aZ#Q:f\u0010@>T]";
   }

   private static Class v(long var0, long var2) {
      Class var5 = null;
      int var4 = u(var0, var2);
      Object var6 = rb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(sb[var4]);
            rb[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field k(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field l(Class var0, String var1, Class var2) {
      Field var3 = k(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = l(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field w(long var0, long var2) {
      int var4 = u(var0, var2);
      Object var5 = rb[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = sb[var4];
         int var7 = var6.indexOf(8);
         Class var8 = v(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = v(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = k(var12, var10, var11);
            if (var13 != null) {
               rb[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = l(var14[var15], var10, var11);
                  if (var13 != null) {
                     rb[var4] = var13;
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
               var12 = v(280578842194682L, 0L);
            }
         }
      }
   }

   private static Method k(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method l(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = k(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = l(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method x(long var0, long var2) {
      int var4 = u(var0, var2);
      Object var5 = rb[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = sb[var4];
         int var7 = var6.indexOf(8);
         Class var8 = v(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = v(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = k(var23, var10, var15, var13, var14);
            if (var26 != null) {
               rb[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = v(280578842194682L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = l(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     rb[var4] = var19;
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
               var23 = v(280578842194682L, 0L);
            }
         }
      }
   }

   private static MethodHandle f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'S' && var8 != 211 && var8 != 'x' && var8 != 'K') {
            var11 = x(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 240) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 251) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = w(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'S') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 211) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'x') {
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

   private static Object f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = f(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite k(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("f".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/feature/IFeatureConfigurable" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
