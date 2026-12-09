package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import org.rusherhack.local.LocalAccess;

public final class C_4FB4CF extends Setting_68FECE {
   private static final long a = C_D10D50.a(-540732429412055673L, -5205403370898446383L, MethodHandles.lookup().lookupClass()).a(39443371511002L);
   private static final Object[] p = new Object[35];
   private static final String[] q = new String[35];

   public C_4FB4CF(Module_20654F var1, String var2, String var3) {
      super(var2, var3);
      this.ß = var1;
   }

   @Override
   public boolean f(class_1297 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_4FB4CF.a J
      // 003: ldc2_w 82779209382227
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -3909101898456156230
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: instanceof net/minecraft/class_1701
      // 01b: aload 4
      // 01d: ifnonnull 09b
      // 020: ifeq 097
      // 023: goto 033
      // 026: ldc2_w -3908637929982160473
      // 029: lload 2
      // 02a: pop2
      // 02b: pop2
      // 02c: checkcast net/minecraft/class_151
      // 02f: invokestatic org/rusherhack/client/impl/C_4FB4CF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 032: athrow
      // 033: aload 1
      // 034: ldc2_w -3908752978882645641
      // 037: lload 2
      // 038: pop2
      // 039: pop2
      // 03a: getfield org/rusherhack/client/impl/C_4FB4CF.ß Lorg/rusherhack/client/impl/Module_20654F;
      // 03d: ldc2_w -3904820639246729036
      // 040: lload 2
      // 041: pop2
      // 042: pop2
      // 043: getfield org/rusherhack/client/impl/Module_20654F.Ҝ Lorg/rusherhack/core/setting/BooleanSetting;
      // 046: ldc2_w -3908499172337678363
      // 049: lload 2
      // 04a: pop2
      // 04b: pop2
      // 04c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 04f: checkcast java/lang/Boolean
      // 052: ldc2_w -3908839441813454829
      // 055: lload 2
      // 056: pop2
      // 057: pop2
      // 058: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 05b: aload 4
      // 05d: ifnonnull 09b
      // 060: goto 070
      // 063: ldc2_w -3908637929982160473
      // 066: lload 2
      // 067: pop2
      // 068: pop2
      // 069: checkcast net/minecraft/class_151
      // 06c: invokestatic org/rusherhack/client/impl/C_4FB4CF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06f: athrow
      // 070: ifeq 097
      // 073: goto 083
      // 076: ldc2_w -3908637929982160473
      // 079: lload 2
      // 07a: pop2
      // 07b: pop2
      // 07c: checkcast net/minecraft/class_151
      // 07f: invokestatic org/rusherhack/client/impl/C_4FB4CF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 082: athrow
      // 083: bipush 5
      // 084: bipush 2
      // 085: ishr
      // 086: dup
      // 087: dup
      // 088: pop2
      // 089: ireturn
      // 08a: ldc2_w -3908637929982160473
      // 08d: lload 2
      // 08e: pop2
      // 08f: pop2
      // 090: checkcast net/minecraft/class_151
      // 093: invokestatic org/rusherhack/client/impl/C_4FB4CF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 096: athrow
      // 097: aload 0
      // 098: instanceof net/minecraft/class_7260
      // 09b: aload 4
      // 09d: ifnonnull 11b
      // 0a0: ifeq 117
      // 0a3: goto 0b3
      // 0a6: ldc2_w -3908637929982160473
      // 0a9: lload 2
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: checkcast net/minecraft/class_151
      // 0af: invokestatic org/rusherhack/client/impl/C_4FB4CF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b2: athrow
      // 0b3: aload 1
      // 0b4: ldc2_w -3908752978882645641
      // 0b7: lload 2
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: getfield org/rusherhack/client/impl/C_4FB4CF.ß Lorg/rusherhack/client/impl/Module_20654F;
      // 0bd: ldc2_w -3908106880791036991
      // 0c0: lload 2
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: getfield org/rusherhack/client/impl/Module_20654F.Ѭ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0c6: ldc2_w -3908499172337678363
      // 0c9: lload 2
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0cf: checkcast java/lang/Boolean
      // 0d2: ldc2_w -3908839441813454829
      // 0d5: lload 2
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0db: aload 4
      // 0dd: ifnonnull 11b
      // 0e0: goto 0f0
      // 0e3: ldc2_w -3908637929982160473
      // 0e6: lload 2
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: checkcast net/minecraft/class_151
      // 0ec: invokestatic org/rusherhack/client/impl/C_4FB4CF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ef: athrow
      // 0f0: ifeq 117
      // 0f3: goto 103
      // 0f6: ldc2_w -3908637929982160473
      // 0f9: lload 2
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: checkcast net/minecraft/class_151
      // 0ff: invokestatic org/rusherhack/client/impl/C_4FB4CF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 102: athrow
      // 103: bipush 3
      // 104: bipush 5
      // 105: iand
      // 106: dup
      // 107: dup
      // 108: pop2
      // 109: ireturn
      // 10a: ldc2_w -3908637929982160473
      // 10d: lload 2
      // 10e: pop2
      // 10f: pop2
      // 110: checkcast net/minecraft/class_151
      // 113: invokestatic org/rusherhack/client/impl/C_4FB4CF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 116: athrow
      // 117: aload 0
      // 118: instanceof net/minecraft/class_1657
      // 11b: aload 4
      // 11d: ifnonnull 22c
      // 120: ifeq 227
      // 123: goto 133
      // 126: ldc2_w -3908637929982160473
      // 129: lload 2
      // 12a: pop2
      // 12b: pop2
      // 12c: checkcast net/minecraft/class_151
      // 12f: invokestatic org/rusherhack/client/impl/C_4FB4CF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 132: athrow
      // 133: aload 0
      // 134: checkcast net/minecraft/class_1657
      // 137: astore 5
      // 139: ldc2_w -3908956544388420903
      // 13c: lload 2
      // 13d: pop2
      // 13e: pop2
      // 13f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 142: ldc2_w -3908439174456295559
      // 145: lload 2
      // 146: pop2
      // 147: pop2
      // 148: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 14b: aload 5
      // 14d: ldc2_w -3908597994078548686
      // 150: lload 2
      // 151: pop2
      // 152: pop2
      // 153: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 156: aload 4
      // 158: ifnonnull 22c
      // 15b: ifne 227
      // 15e: goto 16e
      // 161: ldc2_w -3908637929982160473
      // 164: lload 2
      // 165: pop2
      // 166: pop2
      // 167: checkcast net/minecraft/class_151
      // 16a: invokestatic org/rusherhack/client/impl/C_4FB4CF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16d: athrow
      // 16e: aload 1
      // 16f: ldc2_w -3908752978882645641
      // 172: lload 2
      // 173: pop2
      // 174: pop2
      // 175: getfield org/rusherhack/client/impl/C_4FB4CF.ß Lorg/rusherhack/client/impl/Module_20654F;
      // 178: ldc2_w -3904657408682835274
      // 17b: lload 2
      // 17c: pop2
      // 17d: pop2
      // 17e: getfield org/rusherhack/client/impl/Module_20654F.Ӻ Lorg/rusherhack/core/setting/BooleanSetting;
      // 181: ldc2_w -3908499172337678363
      // 184: lload 2
      // 185: pop2
      // 186: pop2
      // 187: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 18a: checkcast java/lang/Boolean
      // 18d: ldc2_w -3908839441813454829
      // 190: lload 2
      // 191: pop2
      // 192: pop2
      // 193: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 196: aload 4
      // 198: ifnonnull 22c
      // 19b: goto 1ab
      // 19e: ldc2_w -3908637929982160473
      // 1a1: lload 2
      // 1a2: pop2
      // 1a3: pop2
      // 1a4: checkcast net/minecraft/class_151
      // 1a7: invokestatic org/rusherhack/client/impl/C_4FB4CF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1aa: athrow
      // 1ab: ifeq 227
      // 1ae: goto 1be
      // 1b1: ldc2_w -3908637929982160473
      // 1b4: lload 2
      // 1b5: pop2
      // 1b6: pop2
      // 1b7: checkcast net/minecraft/class_151
      // 1ba: invokestatic org/rusherhack/client/impl/C_4FB4CF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1bd: athrow
      // 1be: ldc2_w -3908305193409618675
      // 1c1: lload 2
      // 1c2: pop2
      // 1c3: pop2
      // 1c4: invokestatic org/rusherhack/client/api/RusherHackAPI.getRelationManager ()Lorg/rusherhack/client/api/system/IRelationManager;
      // 1c7: aload 5
      // 1c9: ldc2_w -3909036291997872217
      // 1cc: lload 2
      // 1cd: pop2
      // 1ce: pop2
      // 1cf: invokevirtual net/minecraft/class_1657.method_5477 ()Lnet/minecraft/class_2561;
      // 1d2: ldc2_w -3904892797289601997
      // 1d5: lload 2
      // 1d6: pop2
      // 1d7: pop2
      // 1d8: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 1dd: ldc2_w -3908350724414254854
      // 1e0: lload 2
      // 1e1: pop2
      // 1e2: pop2
      // 1e3: checkcast java/lang/String
      // 1e6: invokeinterface org/rusherhack/client/api/system/IRelationManager.isEnemy (Ljava/lang/String;)Z 2
      // 1eb: aload 4
      // 1ed: ifnonnull 22c
      // 1f0: goto 200
      // 1f3: ldc2_w -3908637929982160473
      // 1f6: lload 2
      // 1f7: pop2
      // 1f8: pop2
      // 1f9: checkcast net/minecraft/class_151
      // 1fc: invokestatic org/rusherhack/client/impl/C_4FB4CF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ff: athrow
      // 200: ifeq 227
      // 203: goto 213
      // 206: ldc2_w -3908637929982160473
      // 209: lload 2
      // 20a: pop2
      // 20b: pop2
      // 20c: checkcast net/minecraft/class_151
      // 20f: invokestatic org/rusherhack/client/impl/C_4FB4CF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 212: athrow
      // 213: bipush 2
      // 214: bipush 3
      // 215: ixor
      // 216: dup
      // 217: dup
      // 218: pop2
      // 219: ireturn
      // 21a: ldc2_w -3908637929982160473
      // 21d: lload 2
      // 21e: pop2
      // 21f: pop2
      // 220: checkcast net/minecraft/class_151
      // 223: invokestatic org/rusherhack/client/impl/C_4FB4CF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 226: athrow
      // 227: aload 1
      // 228: aload 0
      // 229: invokespecial org/rusherhack/client/impl/Setting_68FECE.f (Lnet/minecraft/class_1297;)Z
      // 22c: dup
      // 22d: istore 5
      // 22f: aload 4
      // 231: ifnonnull 2a6
      // 234: ifeq 2a4
      // 237: goto 247
      // 23a: ldc2_w -3908637929982160473
      // 23d: lload 2
      // 23e: pop2
      // 23f: pop2
      // 240: checkcast net/minecraft/class_151
      // 243: invokestatic org/rusherhack/client/impl/C_4FB4CF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 246: athrow
      // 247: aload 0
      // 248: instanceof net/minecraft/class_1657
      // 24b: aload 4
      // 24d: ifnonnull 2a6
      // 250: goto 260
      // 253: ldc2_w -3908637929982160473
      // 256: lload 2
      // 257: pop2
      // 258: pop2
      // 259: checkcast net/minecraft/class_151
      // 25c: invokestatic org/rusherhack/client/impl/C_4FB4CF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 25f: athrow
      // 260: ifne 2a4
      // 263: goto 273
      // 266: ldc2_w -3908637929982160473
      // 269: lload 2
      // 26a: pop2
      // 26b: pop2
      // 26c: checkcast net/minecraft/class_151
      // 26f: invokestatic org/rusherhack/client/impl/C_4FB4CF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 272: athrow
      // 273: aload 0
      // 274: ldc2_w -3908893723003140491
      // 277: lload 2
      // 278: pop2
      // 279: pop2
      // 27a: invokevirtual net/minecraft/class_1297.method_5854 ()Lnet/minecraft/class_1297;
      // 27d: ifnull 2a4
      // 280: goto 290
      // 283: ldc2_w -3908637929982160473
      // 286: lload 2
      // 287: pop2
      // 288: pop2
      // 289: checkcast net/minecraft/class_151
      // 28c: invokestatic org/rusherhack/client/impl/C_4FB4CF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 28f: athrow
      // 290: bipush 5
      // 291: bipush 3
      // 292: ishr
      // 293: bipush 1
      // 294: dup
      // 295: pop2
      // 296: ireturn
      // 297: ldc2_w -3908637929982160473
      // 29a: lload 2
      // 29b: pop2
      // 29c: pop2
      // 29d: checkcast net/minecraft/class_151
      // 2a0: invokestatic org/rusherhack/client/impl/C_4FB4CF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a3: athrow
      // 2a4: iload 5
      // 2a6: ireturn
   }

   static {
      f();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int u(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (q[var4] != null) {
         return var4;
      } else {
         Object var5 = p[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 25;
               case 1 -> 36;
               case 2 -> 14;
               case 3 -> 49;
               case 4 -> 18;
               case 5 -> 17;
               case 6 -> 2;
               case 7 -> 39;
               case 8 -> 61;
               case 9 -> 23;
               case 10 -> 29;
               case 11 -> 63;
               case 12 -> 24;
               case 13 -> 62;
               case 14 -> 27;
               case 15 -> 1;
               case 16 -> 46;
               case 17 -> 31;
               case 18 -> 12;
               case 19 -> 41;
               case 20 -> 3;
               case 21 -> 55;
               case 22 -> 43;
               case 23 -> 13;
               case 24 -> 21;
               case 25 -> 42;
               case 26 -> 10;
               case 27 -> 35;
               case 28 -> 47;
               case 29 -> 38;
               case 30 -> 51;
               case 31 -> 8;
               case 32 -> 54;
               case 33 -> 22;
               case 34 -> 59;
               case 35 -> 48;
               case 36 -> 20;
               case 37 -> 0;
               case 38 -> 60;
               case 39 -> 40;
               case 40 -> 58;
               case 41 -> 34;
               case 42 -> 4;
               case 43 -> 28;
               case 44 -> 16;
               case 45 -> 15;
               case 46 -> 11;
               case 47 -> 19;
               case 48 -> 53;
               case 49 -> 32;
               case 50 -> 5;
               case 51 -> 7;
               case 52 -> 9;
               case 53 -> 37;
               case 54 -> 30;
               case 55 -> 6;
               case 56 -> 44;
               case 57 -> 50;
               case 58 -> 45;
               case 59 -> 52;
               case 60 -> 33;
               case 61 -> 57;
               case 62 -> 26;
               default -> 56;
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

            q[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void f() {
      p[0] = "J[%iW\u0002VA'5M\u0016FBl$I\u001e@G6iL\u001aUElȾ";
      p[1] = "Y.R3*&E4Po02U7\u001b~7!SrFx,'_2R3\u001a<Y0P|6\u0000S(At64";
      p[2] = "t\u0001\u0004[:0t\u0001\u0013\u00076?nJ\u0013\u00196*i;CDg";
      p[3] = ".N,/F\u0013.N;sJ\u001c4\u0005;mJ\t3to5\u001d";
      p[4] = "3ax4{\u000e/{zha\u001a?x1yf\t9=l\u007f}\u000f5}x4Z\u001e(gvtn";
      p[5] = "ELU\u0006B5NCDI#;EH@\u0013";
      p[6] = "uQL\u001dX\u0013iKNAB\u0007yH\u0005PF\u000f\u007fM_\u001dK\u0016s\ryFY\u000e\u007fQcRI\r[sb";
      p[7] = "ZaL\u0000~_F{N\\dKVx\u0005M`CP}_\u0000mZ\\=XW\u007f^P~\u0005g^OYr_GcDxrEOkOG";
      p[8] = "\u0006?\u001bD!n\r0\n\u000b\\v\u001e7\u0003B";
      p[9] = boolean.class;
      q[9] = "java/lang/Boolean";
      p[10] = "\u001dgG\u000f<B\u0001}ES&V\u0011~\u000eB\"^\u0017{T\u000f'Z\u0002y\u000eՒ";
      p[11] = "`B<m\u0019HkM-\"uKeO/mY";
      p[12] = "@Zgd/5@Zp8#:Z\u0011p&#/]`\"\u007fs";
      p[13] = "7&N4D07&YhH?-mYvH**\u001c\u000b,\u001cn";
      p[14] = "\u0014}\u001f-%3\u0014}\bq)<\u000e6\bo))\tGY6~k";
      p[15] = "6\u0001tA\u0007\t*\u001bv\u001d\u001d\u001d:\u0018=\f\u0019\u0015<\u001dgA\u001c\u0011)\u001f=ǂ";
      p[16] = "?4";
      p[17] = "^2\u0013+*z^2\u0004w&uDy\u0004i&`C\bV7~$";
      p[18] = "\u0012hiz$M\u000erk&>Y\u001eq 7:Q\u0018tzz7H\u00144I89Z\u001cv}";
      p[19] = "1R\r+\u0005>4\u0011\\MќZ%Q\u0019sBjk\u0015\u000f";
      p[20] = "(Uw4t$)[s,NqpW*:\u0019&.\u0000rVtru_?,'\u007f/]";
      p[21] = "\u0001Uu vfPQ4+\u0018qW\u0013Rx|cWo7jt.\u0001\u00010|us:";
      p[22] = "dd?4\u0015<?7!2ei5'\u0019g\u0001o$:$l o>2,g\u001f\u0006d*-i_i)1=xe";
      p[23] = "lA=N\u0019Q!Z-_#_+}5@FOP\r(S@F9PlS\u001c>nW*\u0012\\\u0003)R!W#";
      p[24] = "`\u0007+LS\u0005c\u0004:O<¬_\r.]ZF;\bm\f";
      p[25] = "\u0017]L<]\u001cGZS<lGO]G>\u0005KvSG.\u0001-\u0016]Zl\u0013\u0010QXQ)l";
      p[26] = "d9Fa\u0014+74\u001cce<')K`\u001eQe/N4^?b9Oieo9-\u001d{X(<&X\u0004";
      p[27] = "D\u0016<fL-G\u0015-e#:{F*&L#\u001f\t=aRSK\u0018zwS7\u0004\u000f=i#";
      p[28] = "HZ;)}@\tXy~GN\u0014D`v+|D\u0004?.GBGS>,\u007fGBTy\u0011";
      p[29] = "n\u001bdZk$`GrMZǁ\u0007\u00150\fk\"}\u0012nKe[";
      p[30] = ";eN\u001f\b\u00115~\u000b\u0006m\u0015<e\u0010\u0001\u0001'l)MZm\u001a-'\t\u0003\f\u00146b\u0010f";
      p[31] = "q\u001a~\u001cxIx\u0004z^\u0011\u001cqk)\u0001(\u001b P(\u000f,\u0003";
      p[32] = "%Q\u0003?B4 \u0012RYӫP1R\u0017g\u0005`\u007f\u0016\u0001";
      p[33] = "jD\u0003\t\u001dqoA\u0004N &n\u00063KZ(e\u0015h\n[7`\u0002\u0001W\u001f7<z";
      p[34] = "6Y\u0002BO93\u001aS$Ҁ]\"Z\u0016\u001a\bml\u001e\u0000";
   }

   private static Class v(long var0, long var2) {
      Class var5 = null;
      int var4 = u(var0, var2);
      Object var6 = p[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(q[var4]);
            p[var4] = var5;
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = q[var4];
         int var7 = var6.indexOf(8);
         Class var8 = v(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = v(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = k(var12, var10, var11);
            if (var13 != null) {
               p[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = l(var14[var15], var10, var11);
                  if (var13 != null) {
                     p[var4] = var13;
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
               var12 = v(384707302604006L, 0L);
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = q[var4];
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
               p[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = v(384707302604006L, 0L);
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
                     p[var4] = var19;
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
               var23 = v(384707302604006L, 0L);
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
         if (var8 != 203 && var8 != 'P' && var8 != 'N' && var8 != 211) {
            var11 = x(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'z') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'd') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = w(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 203) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'P') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'N') {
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

   private static CallSite g(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("f".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_4FB4CF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
