package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_418E7C {
   public C_942C49 ʗ;
   public C_942C49 ʢ;
   public double Ͳ;
   public double Ѫ;
   private static final long a = C_D10D50.a(4030606452639918104L, 3755243937229489426L, MethodHandles.lookup().lookupClass()).a(10576539130632L);
   private static final Object[] b = new Object[43];
   private static final String[] c = new String[43];

   public void ķ(long param1, float param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_418E7C.a J
      // 003: ldc2_w 7702037676212
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w 8439449689077771696
      // 00c: lload 4
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 013: astore 6
      // 015: aload 0
      // 016: fload 3
      // 017: fstore 0
      // 018: astore 3
      // 019: aload 3
      // 01a: ldc2_w 8435573241548707450
      // 01d: lload 4
      // 01f: pop2
      // 020: pop2
      // 021: getfield org/rusherhack/client/impl/C_418E7C.ʗ Lorg/rusherhack/client/impl/C_942C49;
      // 024: ldc2_w 8439618124231383517
      // 027: lload 4
      // 029: pop2
      // 02a: pop2
      // 02b: getfield org/rusherhack/client/impl/C_942C49.Ҟ D
      // 02e: dconst_0
      // 02f: dcmpg
      // 030: aload 6
      // 032: ifnull 089
      // 035: ifge 072
      // 038: goto 049
      // 03b: ldc2_w 8439272155843701445
      // 03e: lload 4
      // 040: pop2
      // 041: pop2
      // 042: checkcast net/minecraft/class_151
      // 045: invokestatic org/rusherhack/client/impl/C_418E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 048: athrow
      // 049: aload 3
      // 04a: ldc2_w 8435573241548707450
      // 04d: lload 4
      // 04f: pop2
      // 050: pop2
      // 051: getfield org/rusherhack/client/impl/C_418E7C.ʗ Lorg/rusherhack/client/impl/C_942C49;
      // 054: ldc2_w 1000.0
      // 057: ldc2_w 8439618124231383517
      // 05a: lload 4
      // 05c: pop2
      // 05d: pop2
      // 05e: putfield org/rusherhack/client/impl/C_942C49.Ҟ D
      // 061: goto 072
      // 064: ldc2_w 8439272155843701445
      // 067: lload 4
      // 069: pop2
      // 06a: pop2
      // 06b: checkcast net/minecraft/class_151
      // 06e: invokestatic org/rusherhack/client/impl/C_418E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 071: athrow
      // 072: aload 3
      // 073: ldc2_w 8435573241548707450
      // 076: lload 4
      // 078: pop2
      // 079: pop2
      // 07a: getfield org/rusherhack/client/impl/C_418E7C.ʗ Lorg/rusherhack/client/impl/C_942C49;
      // 07d: ldc2_w 8438813956251319663
      // 080: lload 4
      // 082: pop2
      // 083: pop2
      // 084: getfield org/rusherhack/client/impl/C_942C49.ɶ D
      // 087: dconst_0
      // 088: dcmpg
      // 089: aload 6
      // 08b: ifnull 0e4
      // 08e: ifge 0cb
      // 091: goto 0a2
      // 094: ldc2_w 8439272155843701445
      // 097: lload 4
      // 099: pop2
      // 09a: pop2
      // 09b: checkcast net/minecraft/class_151
      // 09e: invokestatic org/rusherhack/client/impl/C_418E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a1: athrow
      // 0a2: aload 3
      // 0a3: ldc2_w 8435573241548707450
      // 0a6: lload 4
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: getfield org/rusherhack/client/impl/C_418E7C.ʗ Lorg/rusherhack/client/impl/C_942C49;
      // 0ad: ldc2_w 1000.0
      // 0b0: ldc2_w 8438813956251319663
      // 0b3: lload 4
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: putfield org/rusherhack/client/impl/C_942C49.ɶ D
      // 0ba: goto 0cb
      // 0bd: ldc2_w 8439272155843701445
      // 0c0: lload 4
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: checkcast net/minecraft/class_151
      // 0c7: invokestatic org/rusherhack/client/impl/C_418E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ca: athrow
      // 0cb: aload 3
      // 0cc: ldc2_w 8435573241548707450
      // 0cf: lload 4
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: getfield org/rusherhack/client/impl/C_418E7C.ʗ Lorg/rusherhack/client/impl/C_942C49;
      // 0d6: ldc2_w 8439618124231383517
      // 0d9: lload 4
      // 0db: pop2
      // 0dc: pop2
      // 0dd: getfield org/rusherhack/client/impl/C_942C49.Ҟ D
      // 0e0: ldc2_w 1000.0
      // 0e3: dcmpl
      // 0e4: aload 6
      // 0e6: ifnull 153
      // 0e9: ifle 124
      // 0ec: goto 0fd
      // 0ef: ldc2_w 8439272155843701445
      // 0f2: lload 4
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: checkcast net/minecraft/class_151
      // 0f9: invokestatic org/rusherhack/client/impl/C_418E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fc: athrow
      // 0fd: aload 3
      // 0fe: ldc2_w 8435573241548707450
      // 101: lload 4
      // 103: pop2
      // 104: pop2
      // 105: getfield org/rusherhack/client/impl/C_418E7C.ʗ Lorg/rusherhack/client/impl/C_942C49;
      // 108: dconst_0
      // 109: ldc2_w 8439618124231383517
      // 10c: lload 4
      // 10e: pop2
      // 10f: pop2
      // 110: putfield org/rusherhack/client/impl/C_942C49.Ҟ D
      // 113: goto 124
      // 116: ldc2_w 8439272155843701445
      // 119: lload 4
      // 11b: pop2
      // 11c: pop2
      // 11d: checkcast net/minecraft/class_151
      // 120: invokestatic org/rusherhack/client/impl/C_418E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 123: athrow
      // 124: aload 3
      // 125: aload 6
      // 127: ifnull 18b
      // 12a: ldc2_w 8435573241548707450
      // 12d: lload 4
      // 12f: pop2
      // 130: pop2
      // 131: getfield org/rusherhack/client/impl/C_418E7C.ʗ Lorg/rusherhack/client/impl/C_942C49;
      // 134: ldc2_w 8438813956251319663
      // 137: lload 4
      // 139: pop2
      // 13a: pop2
      // 13b: getfield org/rusherhack/client/impl/C_942C49.ɶ D
      // 13e: ldc2_w 1000.0
      // 141: dcmpl
      // 142: goto 153
      // 145: ldc2_w 8439272155843701445
      // 148: lload 4
      // 14a: pop2
      // 14b: pop2
      // 14c: checkcast net/minecraft/class_151
      // 14f: invokestatic org/rusherhack/client/impl/C_418E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 152: athrow
      // 153: ifle 17d
      // 156: aload 3
      // 157: ldc2_w 8435573241548707450
      // 15a: lload 4
      // 15c: pop2
      // 15d: pop2
      // 15e: getfield org/rusherhack/client/impl/C_418E7C.ʗ Lorg/rusherhack/client/impl/C_942C49;
      // 161: dconst_0
      // 162: ldc2_w 8438813956251319663
      // 165: lload 4
      // 167: pop2
      // 168: pop2
      // 169: putfield org/rusherhack/client/impl/C_942C49.ɶ D
      // 16c: goto 17d
      // 16f: ldc2_w 8439272155843701445
      // 172: lload 4
      // 174: pop2
      // 175: pop2
      // 176: checkcast net/minecraft/class_151
      // 179: invokestatic org/rusherhack/client/impl/C_418E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17c: athrow
      // 17d: ldc2_w 8439589918488626696
      // 180: lload 4
      // 182: pop2
      // 183: pop2
      // 184: invokestatic java/lang/System.currentTimeMillis ()J
      // 187: lload 1
      // 188: lsub
      // 189: lstore 1
      // 18a: aload 3
      // 18b: dup
      // 18c: dup_x1
      // 18d: dup2
      // 18e: ldc2_w 8439057292482674538
      // 191: lload 4
      // 193: pop2
      // 194: pop2
      // 195: getfield org/rusherhack/client/impl/C_418E7C.Ͳ D
      // 198: ldc2_w 50.0
      // 19b: ddiv
      // 19c: lload 1
      // 19d: l2d
      // 19e: dmul
      // 19f: dstore 1
      // 1a0: new org/rusherhack/client/impl/C_942C49
      // 1a3: aload 3
      // 1a4: dup_x2
      // 1a5: dup
      // 1a6: pop2
      // 1a7: dup
      // 1a8: aload 3
      // 1a9: ldc2_w 8435573241548707450
      // 1ac: lload 4
      // 1ae: pop2
      // 1af: pop2
      // 1b0: getfield org/rusherhack/client/impl/C_418E7C.ʗ Lorg/rusherhack/client/impl/C_942C49;
      // 1b3: ldc2_w 8439618124231383517
      // 1b6: lload 4
      // 1b8: pop2
      // 1b9: pop2
      // 1ba: getfield org/rusherhack/client/impl/C_942C49.Ҟ D
      // 1bd: ldc2_w 1001.0
      // 1c0: drem
      // 1c1: aload 3
      // 1c2: ldc2_w 8435573241548707450
      // 1c5: lload 4
      // 1c7: pop2
      // 1c8: pop2
      // 1c9: getfield org/rusherhack/client/impl/C_418E7C.ʗ Lorg/rusherhack/client/impl/C_942C49;
      // 1cc: ldc2_w 8438813956251319663
      // 1cf: lload 4
      // 1d1: pop2
      // 1d2: pop2
      // 1d3: getfield org/rusherhack/client/impl/C_942C49.ɶ D
      // 1d6: ldc2_w 1001.0
      // 1d9: drem
      // 1da: invokespecial org/rusherhack/client/impl/C_942C49.<init> (DD)V
      // 1dd: ldc2_w 8435573241548707450
      // 1e0: lload 4
      // 1e2: pop2
      // 1e3: pop2
      // 1e4: putfield org/rusherhack/client/impl/C_418E7C.ʗ Lorg/rusherhack/client/impl/C_942C49;
      // 1e7: ldc2_w 8435573241548707450
      // 1ea: lload 4
      // 1ec: pop2
      // 1ed: pop2
      // 1ee: getfield org/rusherhack/client/impl/C_418E7C.ʗ Lorg/rusherhack/client/impl/C_942C49;
      // 1f1: aload 3
      // 1f2: ldc2_w 8435758276039782416
      // 1f5: lload 4
      // 1f7: pop2
      // 1f8: pop2
      // 1f9: getfield org/rusherhack/client/impl/C_418E7C.ʢ Lorg/rusherhack/client/impl/C_942C49;
      // 1fc: dload 1
      // 1fd: ldc2_w 8435604631320129088
      // 200: lload 4
      // 202: pop2
      // 203: pop2
      // 204: invokevirtual org/rusherhack/client/impl/C_942C49.ʋ (D)Lorg/rusherhack/client/impl/C_942C49;
      // 207: ldc2_w 8435273898902075654
      // 20a: lload 4
      // 20c: pop2
      // 20d: pop2
      // 20e: checkcast org/rusherhack/client/impl/C_942C49
      // 211: invokevirtual org/rusherhack/client/impl/C_942C49.N (Lorg/rusherhack/client/impl/C_942C49;)Lorg/rusherhack/client/impl/C_942C49;
      // 214: ldc2_w 8435573241548707450
      // 217: lload 4
      // 219: pop2
      // 21a: pop2
      // 21b: putfield org/rusherhack/client/impl/C_418E7C.ʗ Lorg/rusherhack/client/impl/C_942C49;
      // 21e: ldc2_w 8438896345186233603
      // 221: lload 4
      // 223: pop2
      // 224: pop2
      // 225: getfield org/rusherhack/client/impl/C_418E7C.Ѫ D
      // 228: aload 3
      // 229: ldc2_w 8439057292482674538
      // 22c: lload 4
      // 22e: pop2
      // 22f: pop2
      // 230: getfield org/rusherhack/client/impl/C_418E7C.Ͳ D
      // 233: fload 0
      // 234: f2d
      // 235: ldc2_w 8438756931586975153
      // 238: lload 4
      // 23a: pop2
      // 23b: pop2
      // 23c: invokestatic org/rusherhack/core/utils/MathUtils.interpolate (DDD)D
      // 23f: ldc2_w 8439057292482674538
      // 242: lload 4
      // 244: pop2
      // 245: pop2
      // 246: putfield org/rusherhack/client/impl/C_418E7C.Ͳ D
      // 249: return
   }

   public void Է(int var1, int var2, float var3) {
      long var4 = a ^ 59316520360729L;
      long var10000 = 3365244679373895197L;
      Setting[] var6 = C_0737C0.ʋ();
      C_418E7C var17 = this;

      label34: {
         label38: {
            try {
               var21 = var17;
               if (var6 == null) {
                  break label34;
               }

               long var26 = 3368144600896462173L;
               var26 = 3364477065169617152L;
               var26 = 3365011394721803146L;
               Enum_5DBBDE var22 = var17.þ.ϗ.getValue();
               var26 = 3368076650099926547L;
               long var10002 = 3368350415255909841L;
               if (!var22.equals(Enum_5DBBDE.REPEL)) {
                  break label38;
               }
            } catch (class_151 var13) {
               long var10001 = 3365142902382588264L;
               throw a(var13);
            }

            long var30 = 3368144600896462173L;
            long var10003 = 3367601636528967127L;
            var10003 = 3368214148028980759L;
            C_942C49 var31 = this.þ.ś(this.ʗ);
            var10003 = 3364955332787487344L;
            double var7 = var31.Ҟ;
            long var38 = 3364613775162320578L;
            double var9 = var31.ɶ;
            var7 = (double)var1 - var7;
            var9 = (double)var2 - var9;
            var30 = 3368144600896462173L;
            var38 = 3367601636528967127L;
            var38 = 3368214148028980759L;
            C_942C49 var23 = this.þ.ś(this.ʗ);
            C_942C49 var33 = new C_942C49((double)var1, (double)var2);
            var38 = 3367967885094746381L;
            double var11;
            double var24 = var11 = var23.Ո(var33);

            try {
               var38 = 3368144600896462173L;
               var38 = 3365069606797373676L;
               var38 = 3365011394721803146L;
               Float var35 = var17.þ.ŧ.getValue();
               var38 = 3368054815506258689L;
               if (var24 > (double)var35.floatValue()) {
                  var38 = 3368144600896462173L;
                  var38 = 3364820185970062488L;
                  var10003 = 3365219684475230823L;
                  var17.ķ(var17.þ.Զ, var3);
                  return;
               }
            } catch (class_151 var14) {
               var30 = 3365142902382588264L;
               throw a(var14);
            }

            C_942C49 var25 = new C_942C49(var7 / var11, var9 / var11);
            var38 = 3367702153796892141L;
            C_942C49 var16 = var25.ʋ(-1.0);
            var38 = 3364399026286961863L;
            double var36 = this.Ͳ;
            var10003 = 3368144600896462173L;
            var10003 = 3367721681969766730L;
            var10003 = 3365011394721803146L;
            Float var48 = this.þ.տ.getValue();
            var10003 = 3368054815506258689L;
            double var37 = var36 * (double)var48.floatValue();
            var38 = 3364399026286961863L;
            this.Ͳ = var37;
            var38 = 3367821188095142845L;
            this.ʢ = var16;
         }

         var21 = this;
      }

      long var53 = 3368144600896462173L;
      var53 = 3364820185970062488L;
      long var62 = 3365219684475230823L;
      var21.ķ(var21.þ.Զ, var3);
   }

   public C_418E7C ҿ(double var1) {
      long var3 = a ^ 38958730405552L;
      long var10003 = 5987781910558657287L;
      this.Ѫ = var1;
      return this;
   }

   public C_418E7C ʭ(C_942C49 var1) {
      long var2 = a ^ 42254548212074L;
      long var10003 = 3229067852435155406L;
      this.ʢ = var1;
      return this;
   }

   public C_418E7C(C_374F11 var1, C_942C49 var2) {
      long var3 = a ^ 72390603057875L;
      this.þ = var1;
      super();
      long var10002 = 2267118196502527005L;
      this.ʗ = var2;
   }

   static {
      a();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 39;
               case 1 -> 25;
               case 2 -> 29;
               case 3 -> 37;
               case 4 -> 58;
               case 5 -> 43;
               case 6 -> 48;
               case 7 -> 13;
               case 8 -> 1;
               case 9 -> 46;
               case 10 -> 6;
               case 11 -> 12;
               case 12 -> 56;
               case 13 -> 63;
               case 14 -> 20;
               case 15 -> 42;
               case 16 -> 38;
               case 17 -> 36;
               case 18 -> 23;
               case 19 -> 2;
               case 20 -> 59;
               case 21 -> 45;
               case 22 -> 5;
               case 23 -> 16;
               case 24 -> 62;
               case 25 -> 21;
               case 26 -> 17;
               case 27 -> 35;
               case 28 -> 0;
               case 29 -> 8;
               case 30 -> 54;
               case 31 -> 49;
               case 32 -> 55;
               case 33 -> 14;
               case 34 -> 7;
               case 35 -> 31;
               case 36 -> 9;
               case 37 -> 52;
               case 38 -> 27;
               case 39 -> 19;
               case 40 -> 44;
               case 41 -> 3;
               case 42 -> 15;
               case 43 -> 40;
               case 44 -> 50;
               case 45 -> 28;
               case 46 -> 4;
               case 47 -> 41;
               case 48 -> 53;
               case 49 -> 33;
               case 50 -> 47;
               case 51 -> 30;
               case 52 -> 51;
               case 53 -> 18;
               case 54 -> 57;
               case 55 -> 11;
               case 56 -> 24;
               case 57 -> 26;
               case 58 -> 32;
               case 59 -> 10;
               case 60 -> 22;
               case 61 -> 60;
               case 62 -> 61;
               default -> 34;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      b[0] = "K\u001b\u001c#eVW\u0001\u001e\u007f\u007fBG\u0002Un{JA\u0007\u000f#~NT\u0005UΚ";
      b[1] = "a\u0007\u0011\nG|}\u001d\u0013V]hm\u001eXGY`k\u001b\u0002\n\\d~\u0019XՀ";
      b[2] = double.class;
      c[2] = "java/lang/Double";
      b[3] = "nh\u0019k\b^rr\u001b7\u0012JbqP&\u0015Yd4\u000b1\u0013Gr43$\u000eCTn\u0017)\t";
      b[4] = "?'9\u0017c\b4((X\u001e\u001d&2*\u001b";
      b[5] = long.class;
      c[5] = "java/lang/Long";
      b[6] = "\u0002\u0000\\!W\u0004\u0002\u0000K}[\u000b\u0018KKc[\u001e\u001f:\u0019:\u000b";
      b[7] = "5\u0004UH>-)\u001eW\u0014$99\u001d\u001c\u0005 1?\u0018FH%5*\u001a\u001cȿ";
      b[8] = "j!;yCdC\u0018'cA8Y\f7`\n)^\u001f1%W/E\u0019=eCdb\b \u007fM$VV";
      b[9] = ";\tdu\t.'\u0013f)\u0013:7\u0010-8\u001721\u0015wu\u00126$\u0017-\u0091";
      b[10] = "@_\u001d,\u0012A\\E\u001fp\bULFTa\u000fFJ\u0003\tg\u0014@FC\u001d,%ZZ@)g\u0014@FC\u001d";
      b[11] = "rC\u0007\u0006=}nY\u0005Z'i~ZNK zx\u001f\u0013M;|t_\u0007\u0006\u001cmiE\tF(";
      b[12] = "Z\u000bq\u000eieQ\u0004`A\bkZ\u000fd\u001b";
      b[13] = "Nxm)\u0006*Rbou\u001c>Ba$d\u001b-D$yb\u0000+Hdm):*Lhou':U~ci\u0013";
      b[14] = float.class;
      c[14] = "java/lang/Float";
      b[15] = void.class;
      c[15] = "java/lang/Void";
      b[16] = "\u007fWhCM\u0000cMj\u001fW\u0014sN!\u000eS\u001cuK{CV\u0018`I!ь";
      b[17] = "v_A\u0016rk}PPY\u001aks_C";
      b[18] = boolean.class;
      c[18] = "java/lang/Boolean";
      b[19] = "l:-\u001a5\u0017| )bͰi>;1\t;\u0015a1\u007f^";
      b[20] = "n=\u0019s\u0004M.-_t{\u00132-\u000b4\u0003\u001508\u001a#{K%.\r\u007f\u0007\u0014/`ZNB\u0003+:W2\u001d\temfw\n\r?`\u001a(\u0000ChQ_?\u0004\u0019e-\u00005JNT";
      b[21] = "hy\u00046Uv8\u007f\u001f-4φV8MyH&gh\u00146\u000b";
      b[22] = "\"w\nv3\u00182m\u000e\u000eѮfpv\u0016e=\u001a/|X2";
      b[23] = "^\u0004(A\u0015:\u000eZ8\u0011xȠg\u00072Q\u0013o\u001bX8\u001fD";
      b[24] = "ctx\u0016\u00073ilx\u0001hh$qk\u0014\u000e\u007f\u0005jt\u0014-b=op\u0002h8$prB\u001a{<f-y";
      b[25] = "l\u0003]on\u0018<\u0005Ft\u000fՉRFPdlL \u0005Hr3";
      b[26] = "\u0003\\^!\u0018\u0003X\u0019V#tWQ\\d,\u0010EQ \n:\u0005\u0002V[DuKS<";
      b[27] = "\u001efl\u0007C}N8|W.ҏ'ev\u0017E([:|Y\u0012";
      b[28] = "y\u0012en\u0015Ii\ba\u0016C7.\f=sU\tm\u0005bu*\u000b|Yci\u0014Hu\u0006e\u0016";
      b[29] = "s~A\u0014L&#xZ\u000f-ĦM1^\u000bS\"-pX[N";
      b[30] = "\u0002\u0010\\jWi\\\u0001\\g*ʑ>S\u001edC{F\\Vo\u0010\u0012";
      b[31] = "T\rBd\u0003hD\u0017F\u001că\u0016\u0004\u0000Z\u007f\u0007dG\u0018L <'O\r\u0019|\u0004/\u000fBP\u001cUkVD^$].\u0005\u001a!";
      b[32] = "@\rV#\u0019s\u0010SFstʔy\u000eL3\u001f&\u0005QF}H\u0017@\rV#\u0019s\u0010SFst";
      b[33] = "SQ\rU\t-CK\t-ʩS\u0001\u001b\u0005B[7QE\u0015\u0012";
      b[34] = "wOCP\\\u001cgUG(ˉb%\u0005KG\u000e\u0006u[[\u0017";
      b[35] = "\u007fM;gl\u0003/K |\rԛA\u0002$xs\u0007!C\"(n";
      b[36] = "u4Y\rsL%jI]\u001eըL7\b\tqE(gV\u0019!(u\u007fM\t/T*u\u0003^\u001e";
      b[37] = "m=\n\u0018\u0011\u0017=c\u001aH|5T>[\u001c\u0013\u001e0n\u0005\fCsm=\n\u0018\u0011\u0017=c\u001aH|";
      b[38] = "W>\f\u0013`\u0013OkM\u001a\u0006vp\nq2\u0006FQbY\u00109^\u0004#P";
      b[39] = "RNM+#\u0017VH[(QE]\u0011]7\u000fB]\u000bYK`[INTsh\u001b\u0006\u00074";
      b[40] = "\u0006<S\u000bZ\u0012V:H\u0010;Į8{\u0019\u0010T\u0010\\+G\u0000\u0004}\u0001xH\u0014V\u0019Q&XD;";
      b[41] = "\u0002\u0000\bhe\"\u0012\u001a\f\u0010¬\\W\u000e\u001b`;3\u0007\b\u0000{";
      b[42] = "N;\n9d\u000eVnK0\u0002\\]*S8y1\u0014(KfhJZg\u00057\u0002ZC3_,a[\u0014i]\\";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4]);
            b[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = b(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     b[var4] = var13;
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
               var12 = b(905424619144008L, 0L);
            }
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = b(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = a(var23, var10, var15, var13, var14);
            if (var26 != null) {
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(905424619144008L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = b(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     b[var4] = var19;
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
               var23 = b(905424619144008L, 0L);
            }
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 196 && var8 != 'W' && var8 != 230 && var8 != 202) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == '$') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'u') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 196) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'W') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 230) {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_418E7C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
