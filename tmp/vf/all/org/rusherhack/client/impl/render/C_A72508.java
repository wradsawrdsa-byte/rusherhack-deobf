package org.rusherhack.client.impl.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.local.LocalAccess;

public record C_A72508() implements INamed, IHideable {
   private final C_89BE2A ɑ;
   private final String Ү;
   private final C_89BE2A r;
   private final C_89BE2A ȁ;
   private final C_89BE2A Ȫ;
   private static final long a = C_D10D50.a(1994736041188723192L, 3988960368206014789L, MethodHandles.lookup().lookupClass()).a(118924261025730L);
   private static final Object[] b = new Object[36];
   private static final String[] c = new String[36];

   public C_89BE2A í() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_A72508.a J
      // 03: ldc2_w 138599659598595
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -3495719727415739054
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/render/C_416E32.ѭ ()[Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w -3495881532228914021
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: invokevirtual org/rusherhack/client/impl/render/C_A72508.Ǜ ()Lorg/rusherhack/client/impl/render/C_89BE2A;
      // 1c: aload 3
      // 1d: ifnull 55
      // 20: ifnull 4b
      // 23: goto 33
      // 26: ldc2_w -3495840768986559585
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/render/C_A72508.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w -3495881532228914021
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: invokevirtual org/rusherhack/client/impl/render/C_A72508.Ǜ ()Lorg/rusherhack/client/impl/render/C_89BE2A;
      // 3d: areturn
      // 3e: ldc2_w -3495840768986559585
      // 41: lload 1
      // 42: pop2
      // 43: pop2
      // 44: checkcast net/minecraft/class_151
      // 47: invokestatic org/rusherhack/client/impl/render/C_A72508.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4a: athrow
      // 4b: aload 0
      // 4c: ldc2_w -3499034033678441213
      // 4f: lload 1
      // 50: pop2
      // 51: pop2
      // 52: invokevirtual org/rusherhack/client/impl/render/C_A72508.ȷ ()Lorg/rusherhack/client/impl/render/C_89BE2A;
      // 55: aload 3
      // 56: ifnull 8e
      // 59: ifnull 84
      // 5c: goto 6c
      // 5f: ldc2_w -3495840768986559585
      // 62: lload 1
      // 63: pop2
      // 64: pop2
      // 65: checkcast net/minecraft/class_151
      // 68: invokestatic org/rusherhack/client/impl/render/C_A72508.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6b: athrow
      // 6c: aload 0
      // 6d: ldc2_w -3499034033678441213
      // 70: lload 1
      // 71: pop2
      // 72: pop2
      // 73: invokevirtual org/rusherhack/client/impl/render/C_A72508.ȷ ()Lorg/rusherhack/client/impl/render/C_89BE2A;
      // 76: areturn
      // 77: ldc2_w -3495840768986559585
      // 7a: lload 1
      // 7b: pop2
      // 7c: pop2
      // 7d: checkcast net/minecraft/class_151
      // 80: invokestatic org/rusherhack/client/impl/render/C_A72508.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 83: athrow
      // 84: aload 0
      // 85: ldc2_w -3495498888883437840
      // 88: lload 1
      // 89: pop2
      // 8a: pop2
      // 8b: invokevirtual org/rusherhack/client/impl/render/C_A72508.ė ()Lorg/rusherhack/client/impl/render/C_89BE2A;
      // 8e: aload 3
      // 8f: ifnull c7
      // 92: ifnull bd
      // 95: goto a5
      // 98: ldc2_w -3495840768986559585
      // 9b: lload 1
      // 9c: pop2
      // 9d: pop2
      // 9e: checkcast net/minecraft/class_151
      // a1: invokestatic org/rusherhack/client/impl/render/C_A72508.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a4: athrow
      // a5: aload 0
      // a6: ldc2_w -3495498888883437840
      // a9: lload 1
      // aa: pop2
      // ab: pop2
      // ac: invokevirtual org/rusherhack/client/impl/render/C_A72508.ė ()Lorg/rusherhack/client/impl/render/C_89BE2A;
      // af: areturn
      // b0: ldc2_w -3495840768986559585
      // b3: lload 1
      // b4: pop2
      // b5: pop2
      // b6: checkcast net/minecraft/class_151
      // b9: invokestatic org/rusherhack/client/impl/render/C_A72508.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // bc: athrow
      // bd: aload 0
      // be: ldc2_w -3495188844453001899
      // c1: lload 1
      // c2: pop2
      // c3: pop2
      // c4: invokevirtual org/rusherhack/client/impl/render/C_A72508.ȼ ()Lorg/rusherhack/client/impl/render/C_89BE2A;
      // c7: aload 3
      // c8: ifnull f8
      // cb: ifnull f9
      // ce: goto de
      // d1: ldc2_w -3495840768986559585
      // d4: lload 1
      // d5: pop2
      // d6: pop2
      // d7: checkcast net/minecraft/class_151
      // da: invokestatic org/rusherhack/client/impl/render/C_A72508.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // dd: athrow
      // de: aload 0
      // df: ldc2_w -3495188844453001899
      // e2: lload 1
      // e3: pop2
      // e4: pop2
      // e5: invokevirtual org/rusherhack/client/impl/render/C_A72508.ȼ ()Lorg/rusherhack/client/impl/render/C_89BE2A;
      // e8: goto f8
      // eb: ldc2_w -3495840768986559585
      // ee: lload 1
      // ef: pop2
      // f0: pop2
      // f1: checkcast net/minecraft/class_151
      // f4: invokestatic org/rusherhack/client/impl/render/C_A72508.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // f7: athrow
      // f8: areturn
      // f9: aconst_null
      // fa: areturn
   }

   public C_89BE2A ȷ() {
      long var1 = a ^ 74066047109865L;
      long var10001 = -5290127180894016556L;
      return this.ɑ;
   }

   @Override
   public boolean isHidden() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_A72508.a J
      // 03: ldc2_w 126408872822101
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 4
      // 0b: ldc2_w 4119308855320562436
      // 0e: lload 1
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/impl/render/C_416E32.ѭ ()[Ljava/lang/String;
      // 14: ldc2_w 4117980930447371252
      // 17: lload 1
      // 18: pop2
      // 19: pop2
      // 1a: getstatic org/rusherhack/client/impl/Module_A04050.ę Lorg/rusherhack/client/impl/Module_A04050;
      // 1d: ldc2_w 4118587580523259119
      // 20: lload 1
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/impl/Module_A04050.я Lorg/rusherhack/client/api/setting/ModeSetting;
      // 26: ldc2_w 4119538664374124268
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2f: checkcast org/rusherhack/core/locale/Language
      // 32: astore 0
      // 33: astore 3
      // 34: aload 4
      // 36: ldc2_w 4118102351049047780
      // 39: lload 1
      // 3a: pop2
      // 3b: pop2
      // 3c: invokevirtual org/rusherhack/client/impl/render/C_A72508.í ()Lorg/rusherhack/client/impl/render/C_89BE2A;
      // 3f: dup
      // 40: astore 7
      // 42: ifnull e4
      // 45: aload 0
      // 46: ldc2_w 4119607342225830888
      // 49: lload 1
      // 4a: pop2
      // 4b: pop2
      // 4c: invokevirtual org/rusherhack/core/locale/Language.getLocale ()Ljava/util/Locale;
      // 4f: aload 0
      // 50: ldc2_w 4119607342225830888
      // 53: lload 1
      // 54: pop2
      // 55: pop2
      // 56: invokevirtual org/rusherhack/core/locale/Language.getLocale ()Ljava/util/Locale;
      // 59: ldc2_w 4119095338523592505
      // 5c: lload 1
      // 5d: pop2
      // 5e: pop2
      // 5f: checkcast java/util/Locale
      // 62: invokevirtual java/util/Locale.getDisplayLanguage (Ljava/util/Locale;)Ljava/lang/String;
      // 65: ldc2_w 4118809153518978612
      // 68: lload 1
      // 69: pop2
      // 6a: pop2
      // 6b: invokevirtual java/lang/String.toCharArray ()[C
      // 6e: dup
      // 6f: astore 0
      // 70: arraylength
      // 71: istore 6
      // 73: bipush 3
      // 74: bipush 2
      // 75: ishr
      // 76: bipush 1
      // 77: dup
      // 78: pop2
      // 79: dup
      // 7a: istore 5
      // 7c: iload 6
      // 7e: if_icmpge e4
      // 81: aload 7
      // 83: aload 0
      // 84: iload 5
      // 86: caload
      // 87: istore 8
      // 89: ldc2_w 4119374693102801498
      // 8c: lload 1
      // 8d: pop2
      // 8e: pop2
      // 8f: getfield org/rusherhack/client/impl/render/C_89BE2A.Ȣ Ljava/awt/Font;
      // 92: iload 8
      // 94: ldc2_w 4118934618508189318
      // 97: lload 1
      // 98: pop2
      // 99: pop2
      // 9a: invokevirtual java/awt/Font.canDisplay (C)Z
      // 9d: aload 3
      // 9e: ifnull e8
      // a1: aload 3
      // a2: ifnull e1
      // a5: goto b5
      // a8: ldc2_w 4119188020982562249
      // ab: lload 1
      // ac: pop2
      // ad: pop2
      // ae: checkcast net/minecraft/class_151
      // b1: invokestatic org/rusherhack/client/impl/render/C_A72508.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b4: athrow
      // b5: ifne dc
      // b8: goto c8
      // bb: ldc2_w 4119188020982562249
      // be: lload 1
      // bf: pop2
      // c0: pop2
      // c1: checkcast net/minecraft/class_151
      // c4: invokestatic org/rusherhack/client/impl/render/C_A72508.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c7: athrow
      // c8: bipush 2
      // c9: bipush 3
      // ca: ixor
      // cb: dup
      // cc: dup
      // cd: pop2
      // ce: ireturn
      // cf: ldc2_w 4119188020982562249
      // d2: lload 1
      // d3: pop2
      // d4: pop2
      // d5: checkcast net/minecraft/class_151
      // d8: invokestatic org/rusherhack/client/impl/render/C_A72508.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // db: athrow
      // dc: iinc 5 1
      // df: iload 5
      // e1: goto 7c
      // e4: bipush 0
      // e5: bipush 1
      // e6: dup
      // e7: pop2
      // e8: ireturn
   }

   public String Ա() {
      long var1 = a ^ 31096758468980L;
      long var10001 = 4398417751492126860L;
      return this.Ү;
   }

   public C_89BE2A ė() {
      long var1 = a ^ 84680770886090L;
      long var10001 = -6505628979307274741L;
      return this.ȁ;
   }

   public C_A72508(String var1, C_89BE2A var2, C_89BE2A var3, C_89BE2A var4, C_89BE2A var5) {
      this.Ү = var1;
      this.r = var2;
      this.ɑ = var3;
      this.ȁ = var4;
      this.Ȫ = var5;
   }

   public C_89BE2A Ǜ() {
      long var1 = a ^ 17624305628998L;
      long var10001 = -3802591296502371329L;
      return this.r;
   }

   public C_89BE2A ȼ() {
      long var1 = a ^ 20499291803810L;
      long var10001 = -5993789473200260089L;
      return this.Ȫ;
   }

   @Override
   public String getName() {
      long var1 = a ^ 132855627751762L;
      long var10001 = -7121258393054721878L;
      return this.Ү;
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
               case 0 -> 34;
               case 1 -> 11;
               case 2 -> 18;
               case 3 -> 48;
               case 4 -> 32;
               case 5 -> 17;
               case 6 -> 45;
               case 7 -> 49;
               case 8 -> 36;
               case 9 -> 26;
               case 10 -> 47;
               case 11 -> 59;
               case 12 -> 10;
               case 13 -> 41;
               case 14 -> 56;
               case 15 -> 58;
               case 16 -> 6;
               case 17 -> 35;
               case 18 -> 16;
               case 19 -> 29;
               case 20 -> 19;
               case 21 -> 44;
               case 22 -> 14;
               case 23 -> 12;
               case 24 -> 15;
               case 25 -> 9;
               case 26 -> 21;
               case 27 -> 7;
               case 28 -> 3;
               case 29 -> 57;
               case 30 -> 25;
               case 31 -> 46;
               case 32 -> 33;
               case 33 -> 8;
               case 34 -> 55;
               case 35 -> 28;
               case 36 -> 50;
               case 37 -> 53;
               case 38 -> 0;
               case 39 -> 13;
               case 40 -> 40;
               case 41 -> 22;
               case 42 -> 23;
               case 43 -> 5;
               case 44 -> 24;
               case 45 -> 42;
               case 46 -> 52;
               case 47 -> 62;
               case 48 -> 1;
               case 49 -> 2;
               case 50 -> 51;
               case 51 -> 20;
               case 52 -> 27;
               case 53 -> 43;
               case 54 -> 38;
               case 55 -> 30;
               case 56 -> 37;
               case 57 -> 63;
               case 58 -> 54;
               case 59 -> 31;
               case 60 -> 60;
               case 61 -> 61;
               case 62 -> 4;
               default -> 39;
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
      b[0] = "B-\u0002=V\u000e^7\u0000aL\u001aN4KpH\u0012H1\u0011=M\u0016]3KaA\u0015I:\u0017=Զ";
      b[1] = "l\u001a<|~\"l\u001a+ r-vQ+>r8q yg\"";
      b[2] = "P<SZ\u0004TL&Q\u0006\u001e@\\%\u001a\u0017\u001aHZ @Z\u001fLO\"\u001a\u0006\u0013O[+FZɬ";
      b[3] = "F\u0016\n\u001bIs36\u0001\u0014X<N.\u0012\u0013Qu&";
      b[4] = "'.G~\u0010\f;4E\"\n\u0018+7\u000e3\u000e\u0010-2T~\u000b\u001480\u000e\"\u0007\u0017,9R~ű";
      b[5] = "\u001f\bw6ub\u0002\u001d/\u00114m\u0001";
      b[6] = "H\u000e\u0011X3\u0010T\u0014\u0013\u0004)\u0004D\u0017X\u0015.\u0017BR\u0005\u00135\u0011N\u0012\u0011X\u0012\u0000S\b\u001f\u0018&";
      b[7] = "B\u0017mr\u0016CI\u0018|=wMB\u0013xg";
      b[8] = "3o!=IN/u#aSZ?vhpTI93*|XZ0xh_ZU;h't^";
      b[9] = "%r_&\u0018K;zEizQ,rE\"";
      b[10] = "\u0013nl\"]n\u000ftn~Gz\u001fw%oCr\u0019r\u007f\"Fv\fp%ΰ";
      b[11] = "{\bb$\u0018<g\u0012`x\u0002(w\u0011+i\u0006 q\u0014q$\u000b9}Tvo\u001e=}\u0014b$'&p\u001fVo\u001e=}\u0014b";
      b[12] = "\t.\"\u001e\u0014/\u0002!3Qi7\u0011&:\u0018";
      b[13] = "c9";
      b[14] = char.class;
      c[14] = "java/lang/Character";
      b[15] = boolean.class;
      c[15] = "java/lang/Boolean";
      b[16] = "MA\u001c@0\u0002\u0017]Y9Ɯ;GPKT.Y\u0016_GIO";
      b[17] = "J=\u0007x\u0003c\u0010!B\u0001\u0015Z\u00040@aMc\u000b%T\u0001\u00024\u0003>\b8\r!\u0017^";
      b[18] = "q+%#\u0014_2+(rlчH~5z\u000f\\#$*)\u0000\"";
      b[19] = "\u0003Kf{B#RDjf#ɫ9\u00056tZ;\\Ub.X";
      b[20] = "Xh3\u007f\rc\u0002tv\u0006ӔZXmr=\u000ba\u0006rid";
      b[21] = "*14b'Dp-q\u001bŇ}  cv9\u001fq/okX";
      b[22] = "='\u001eF\tCmu\fYpLl8.V\u0014^lDM\u0001\u001cM?t\u001d]\b[\u0001";
      b[23] = "(D\tb;vk@I.Wwx\\v5<qqM2l1|w\u001a\nb%gs ";
      b[24] = "\u0019*A\u001eZ\u001bWz\u001e\u0000!Ѡ&\u007f\\\u0002DWW%C[A";
      b[25] = "3v}i\u0006\u0005ij8\u0010ɰ<9g*}\u0018^hh&`";
      b[26] = "\u0003j\u001c\u001a\u001d2YvYcɖ\u000b\t{K\u000e\u0003iXtG\u0013b";
      b[27] = "N~p\u001d\u0012L\u0010akDk\u000b\u0019SoO\u0011>\u0004bfWkFG s\u001c\u001b\u000b\u000e{c&";
      b[28] = "7x&\u0011~;mdch{\u0002=iq\u0005``lf}\u0018";
      b[29] = "\u0005wUk^hU#\u000fi$fP({s_u]'F\u0012\u0015pZvK*EbU#7{Bd\u00054\r.\u001d0\u0003N";
      b[30] = "|\u000b\b\u001ee/&\u0017MgɃ\u0016v\u001a_\n{t'\u0015S\u0017";
      b[31] = "E\u001bO]c\\K\u000fTYY\u000b\u0016\u0001g^\"\u001c\u001f\u0014Z{0\u0002\u0014\u0000BP4dE\u001bO]c\\K\u000fTYYT\u001d\u0002\u0010Fb\n\u0002\u0019I?";
      b[32] = "\u0013 !Mr\u0002]p~S\tį,u,TwE\u0010;|\u000bi";
      b[33] = "_'_~\u000b\u0006\u0005;\u001a\u0007\u0091?U6\bj\u0015]\u00049\u0004wt";
      b[34] = "p3&\u001e\u001d\u0016*/cgɀ/z\"q\n\u0003M+-}\u0017";
      b[35] = "6'tg$Kl;1\u001eɤr<6#s:\u0010m9/n[";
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
               var12 = b(525778205567821L, 0L);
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
               var23 = b(525778205567821L, 0L);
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
               var23 = b(525778205567821L, 0L);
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
         if (var8 != 'X' && var8 != 249 && var8 != 211 && var8 != 229) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 223) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'n') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'X') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 249) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 211) {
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
         throw new RuntimeException("org/rusherhack/client/impl/render/C_A72508" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
