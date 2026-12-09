package org.rusherhack.client.api.utils.objects;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_10185;
import net.minecraft.class_151;
import net.minecraft.class_241;
import net.minecraft.class_746;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class PlayerInput$Builder {
   private boolean Ļ;
   private boolean É;
   private boolean ӑ;
   private boolean ñ;
   private boolean Ɵ;
   private boolean ӵ;
   private static final long a = C_D10D50.a(618095479034693117L, 6658723261776591670L, MethodHandles.lookup().lookupClass()).a(226545159850909L);
   private static final Object[] b = new Object[42];
   private static final String[] c = new String[42];

   public boolean right() {
      long var1 = a ^ 109350005423138L;
      long var10001 = 5905652327932994385L;
      return this.ñ;
   }

   public boolean forward() {
      long var1 = a ^ 63567060903633L;
      long var10001 = 5407045973027492168L;
      return this.Ɵ;
   }

   public PlayerInput$Builder forward(boolean var1) {
      long var2 = a ^ 55255146805195L;
      long var10003 = 6490712062924324946L;
      this.Ɵ = var1;
      return this;
   }

   public PlayerInput$Builder backwards(boolean var1) {
      long var2 = a ^ 79761555657400L;
      long var10003 = -41277536688790998L;
      this.É = var1;
      return this;
   }

   public boolean jump() {
      long var1 = a ^ 67975066271202L;
      long var10001 = 5779697813436434385L;
      return this.ӵ;
   }

   public PlayerInput$Builder sneak(boolean var1) {
      long var2 = a ^ 80022886818329L;
      long var10003 = -3475143490945088794L;
      this.ӑ = var1;
      return this;
   }

   public PlayerInput build() {
      long var1 = a ^ 83004054022550L;
      long var10004 = 4922114467408420367L;
      var10004 = 4918873880336046340L;
      long var10006 = 4922432225059288286L;
      var10006 = 4918282127293462245L;
      long var10008 = 4918469713915351973L;
      var10008 = 4920970745475795305L;
      return new PlayerInput(this.Ɵ, this.É, this.Ļ, this.ñ, this.ӵ, this.ӑ);
   }

   public PlayerInput$Builder right(boolean var1) {
      long var2 = a ^ 108418178268662L;
      long var10003 = 5773920866188239493L;
      this.ñ = var1;
      return this;
   }

   public boolean left() {
      long var1 = a ^ 107438864479303L;
      long var10001 = -2765539141509338865L;
      return this.Ļ;
   }

   public boolean sneak() {
      long var1 = a ^ 32639506603992L;
      long var10001 = -5619197107925057753L;
      return this.ӑ;
   }

   public PlayerInput$Builder jump(boolean var1) {
      long var2 = a ^ 45857268619731L;
      long var10003 = 3748271338438157280L;
      this.ӵ = var1;
      return this;
   }

   public PlayerInput$Builder(class_10185 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/utils/objects/PlayerInput$Builder.a J
      // 003: ldc2_w 134633109021939
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: aload 1
      // 00a: astore 0
      // 00b: astore 1
      // 00c: ldc2_w -8562969404642781592
      // 00f: lload 2
      // 010: pop2
      // 011: pop2
      // 012: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput.Օ ()Ljava/lang/String;
      // 015: aload 0
      // 016: aload 1
      // 017: dup_x1
      // 018: aload 1
      // 019: aload 0
      // 01a: dup_x1
      // 01b: aload 0
      // 01c: aload 1
      // 01d: dup_x1
      // 01e: aload 1
      // 01f: aload 0
      // 020: dup_x1
      // 021: bipush 3
      // 022: bipush 4
      // 023: iand
      // 024: aload 1
      // 025: dup_x1
      // 026: bipush 2
      // 027: bipush 5
      // 028: iand
      // 029: dup
      // 02a: aload 1
      // 02b: dup_x1
      // 02c: bipush 3
      // 02d: bipush 3
      // 02e: ixor
      // 02f: dup
      // 030: aload 1
      // 031: dup_x1
      // 032: bipush 5
      // 033: bipush 3
      // 034: ishr
      // 035: aload 1
      // 036: invokespecial java/lang/Object.<init> ()V
      // 039: bipush 1
      // 03a: dup
      // 03b: pop2
      // 03c: ldc2_w -8562490744186317974
      // 03f: lload 2
      // 040: pop2
      // 041: pop2
      // 042: putfield org/rusherhack/client/api/utils/objects/PlayerInput$Builder.Ɵ Z
      // 045: bipush 1
      // 046: dup
      // 047: pop2
      // 048: ldc2_w -8564042515707833247
      // 04b: lload 2
      // 04c: pop2
      // 04d: pop2
      // 04e: putfield org/rusherhack/client/api/utils/objects/PlayerInput$Builder.É Z
      // 051: bipush 1
      // 052: dup
      // 053: pop2
      // 054: ldc2_w -8562804107820336709
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: putfield org/rusherhack/client/api/utils/objects/PlayerInput$Builder.Ļ Z
      // 05d: bipush 1
      // 05e: dup
      // 05f: pop2
      // 060: ldc2_w -8564704622462207104
      // 063: lload 2
      // 064: pop2
      // 065: pop2
      // 066: putfield org/rusherhack/client/api/utils/objects/PlayerInput$Builder.ñ Z
      // 069: bipush 1
      // 06a: dup
      // 06b: pop2
      // 06c: ldc2_w -8564479617414078784
      // 06f: lload 2
      // 070: pop2
      // 071: pop2
      // 072: putfield org/rusherhack/client/api/utils/objects/PlayerInput$Builder.ӵ Z
      // 075: bipush 1
      // 076: dup
      // 077: pop2
      // 078: ldc2_w -8561345239776214004
      // 07b: lload 2
      // 07c: pop2
      // 07d: pop2
      // 07e: putfield org/rusherhack/client/api/utils/objects/PlayerInput$Builder.ӑ Z
      // 081: ldc2_w -8563328894848290265
      // 084: lload 2
      // 085: pop2
      // 086: pop2
      // 087: invokevirtual net/minecraft/class_10185.comp_3159 ()Z
      // 08a: ldc2_w -8562490744186317974
      // 08d: lload 2
      // 08e: pop2
      // 08f: pop2
      // 090: putfield org/rusherhack/client/api/utils/objects/PlayerInput$Builder.Ɵ Z
      // 093: ldc2_w -8564359925838214281
      // 096: lload 2
      // 097: pop2
      // 098: pop2
      // 099: invokevirtual net/minecraft/class_10185.comp_3160 ()Z
      // 09c: ldc2_w -8564042515707833247
      // 09f: lload 2
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: putfield org/rusherhack/client/api/utils/objects/PlayerInput$Builder.É Z
      // 0a5: ldc2_w -8564390053274068301
      // 0a8: lload 2
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: invokevirtual net/minecraft/class_10185.comp_3161 ()Z
      // 0ae: ldc2_w -8562804107820336709
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: putfield org/rusherhack/client/api/utils/objects/PlayerInput$Builder.Ļ Z
      // 0b7: ldc2_w -8563132485352247606
      // 0ba: lload 2
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: invokevirtual net/minecraft/class_10185.comp_3162 ()Z
      // 0c0: ldc2_w -8564704622462207104
      // 0c3: lload 2
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: putfield org/rusherhack/client/api/utils/objects/PlayerInput$Builder.ñ Z
      // 0c9: ldc2_w -8564193532017211121
      // 0cc: lload 2
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: invokevirtual net/minecraft/class_10185.comp_3163 ()Z
      // 0d2: ldc2_w -8564479617414078784
      // 0d5: lload 2
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: putfield org/rusherhack/client/api/utils/objects/PlayerInput$Builder.ӵ Z
      // 0db: ldc2_w -8563399346127112929
      // 0de: lload 2
      // 0df: pop2
      // 0e0: pop2
      // 0e1: invokevirtual net/minecraft/class_10185.comp_3164 ()Z
      // 0e4: ldc2_w -8561345239776214004
      // 0e7: lload 2
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: putfield org/rusherhack/client/api/utils/objects/PlayerInput$Builder.ӑ Z
      // 0ed: astore 4
      // 0ef: aload 4
      // 0f1: ifnull 12b
      // 0f4: ldc2_w -8563101450693281398
      // 0f7: lload 2
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 0fd: ifeq 121
      // 100: goto 110
      // 103: ldc2_w -8561488820700313940
      // 106: lload 2
      // 107: pop2
      // 108: pop2
      // 109: checkcast net/minecraft/class_151
      // 10c: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput$Builder.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10f: athrow
      // 110: bipush 0
      // 111: goto 122
      // 114: ldc2_w -8561488820700313940
      // 117: lload 2
      // 118: pop2
      // 119: pop2
      // 11a: checkcast net/minecraft/class_151
      // 11d: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput$Builder.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 120: athrow
      // 121: bipush 1
      // 122: ldc2_w -8563584119675797881
      // 125: lload 2
      // 126: pop2
      // 127: pop2
      // 128: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 12b: return
   }

   public boolean backwards() {
      long var1 = a ^ 96558166925021L;
      long var10001 = -5546106972589625777L;
      return this.É;
   }

   public void release() {
      long var1 = a ^ 86855729769645L;
      int var10001 = 3 & 4;
      boolean var10003 = true;
      long var10002 = -9117743384838644753L;
      PlayerInput$Builder var10000 = this.forward((boolean)var10001);
      var10001 = 2 & 5;
      var10003 = true;
      var10002 = -9118196183359511626L;
      var10000 = var10000.backwards((boolean)var10001);
      var10001 = 2 & 5;
      var10003 = true;
      var10002 = -9118276917488996226L;
      var10000 = var10000.left((boolean)var10001);
      var10001 = 3 ^ 3;
      var10003 = true;
      var10002 = -9119495564773841767L;
      var10000 = var10000.right((boolean)var10001);
      var10001 = 3 & 4;
      var10003 = true;
      var10002 = -9118021863194116736L;
      var10000 = var10000.jump((boolean)var10001);
      var10001 = 3 ^ 3;
      var10003 = true;
      var10002 = -9117526012833601149L;
      var10000.sneak((boolean)var10001);
   }

   public PlayerInput$Builder left(boolean var1) {
      long var2 = a ^ 40709307021798L;
      long var10003 = 6070729689020179630L;
      this.Ļ = var1;
      return this;
   }

   public PlayerInput$Builder(class_746 var1) {
      long var2 = a ^ 65843378220673L;
      long var10002 = -8982158954358425002L;
      var10002 = -8982392502313769794L;
      this(var1.field_3913.field_54155);
   }

   public PlayerInput$Builder() {
      long var1 = a ^ 13916581508462L;
      int var10001 = 3 & 4;
      int var10003 = 3 >> 2;
      int var10005 = 3 >> 2;
      int var10007 = 2 & 5;
      int var10009 = 2 & 5;
      int var10011 = 5 >> 3;
      super();
      boolean var10013 = true;
      long var10012 = 6392466948947608311L;
      this.Ɵ = (boolean)var10011;
      boolean var7 = true;
      long var10010 = 6393737555046729212L;
      this.É = (boolean)var10009;
      boolean var6 = true;
      long var10008 = 6392782510259578918L;
      this.Ļ = (boolean)var10007;
      boolean var5 = true;
      long var10006 = 6393273484872034845L;
      this.ñ = (boolean)var10005;
      boolean var4 = true;
      long var10004 = 6393332395012198237L;
      this.ӵ = (boolean)var10003;
      boolean var3 = true;
      long var10002 = 6391323686693934481L;
      this.ӑ = (boolean)var10001;
   }

   public float y() {
      long var1 = a ^ 10988171583884L;
      PlayerInput$Builder var4 = this;
      long var10000 = -8334672809057217769L;
      String var7 = PlayerInput.Օ();
      float var6 = 0.0F;
      String var3 = var7;

      label25: {
         label24: {
            try {
               long var9 = -8332825695631289390L;
               var8 = var4.forward();
               if (var3 != null) {
                  break label25;
               }

               if (!var8) {
                  break label24;
               }
            } catch (class_151 var5) {
               long var10001 = -8336153238380411949L;
               throw a(var5);
            }

            var6++;
         }

         long var10 = -8335905559080541682L;
         var8 = this.backwards();
      }

      if (var8) {
         var6--;
      }

      return var6;
   }

   public class_241 movementVector() {
      long var1 = a ^ 20822045995169L;
      long var10003 = 6736116669263386914L;
      float var10002 = this.x();
      long var10004 = 6735493049376963793L;
      return new class_241(var10002, this.y());
   }

   public float x() {
      long var1 = a ^ 53368708185921L;
      PlayerInput$Builder var4 = this;
      long var10000 = 5951632571971227098L;
      String var7 = PlayerInput.Օ();
      float var6 = 0.0F;
      String var3 = var7;

      label25: {
         label24: {
            try {
               long var9 = 5951451826105882191L;
               var8 = var4.left();
               if (var3 != null) {
                  break label25;
               }

               if (!var8) {
                  break label24;
               }
            } catch (class_151 var5) {
               long var10001 = 5952968967418666270L;
               throw a(var5);
            }

            var6++;
         }

         long var10 = 5951009937287299859L;
         var8 = this.right();
      }

      if (var8) {
         var6--;
      }

      return var6;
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
               case 0 -> 62;
               case 1 -> 50;
               case 2 -> 46;
               case 3 -> 20;
               case 4 -> 23;
               case 5 -> 40;
               case 6 -> 63;
               case 7 -> 52;
               case 8 -> 17;
               case 9 -> 25;
               case 10 -> 45;
               case 11 -> 36;
               case 12 -> 12;
               case 13 -> 11;
               case 14 -> 30;
               case 15 -> 4;
               case 16 -> 54;
               case 17 -> 47;
               case 18 -> 32;
               case 19 -> 38;
               case 20 -> 34;
               case 21 -> 5;
               case 22 -> 59;
               case 23 -> 42;
               case 24 -> 6;
               case 25 -> 44;
               case 26 -> 41;
               case 27 -> 26;
               case 28 -> 31;
               case 29 -> 19;
               case 30 -> 8;
               case 31 -> 18;
               case 32 -> 3;
               case 33 -> 10;
               case 34 -> 49;
               case 35 -> 53;
               case 36 -> 60;
               case 37 -> 16;
               case 38 -> 9;
               case 39 -> 14;
               case 40 -> 33;
               case 41 -> 13;
               case 42 -> 2;
               case 43 -> 61;
               case 44 -> 35;
               case 45 -> 1;
               case 46 -> 43;
               case 47 -> 29;
               case 48 -> 55;
               case 49 -> 57;
               case 50 -> 48;
               case 51 -> 37;
               case 52 -> 24;
               case 53 -> 56;
               case 54 -> 39;
               case 55 -> 7;
               case 56 -> 0;
               case 57 -> 51;
               case 58 -> 15;
               case 59 -> 21;
               case 60 -> 58;
               case 61 -> 28;
               case 62 -> 27;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      b[0] = "+\u0015c\u0003`Q7\u000fa_zE'\f*N}V!IwHfP-\tc\u0003AA0\u0013mCu";
      b[1] = boolean.class;
      c[1] = "java/lang/Boolean";
      b[2] = "\u0003(x;Z9\u001f2zg@-\u000f11vD%\t4k;I<\u0005tjaA \u001ftpwB)\u000f.l;x \r#zga\"\u001c/k1j9\u00056{pZ";
      b[3] = "e\u0001s%\u0018,e\u0001dy\u0014#\u007fJdg\u00146x;6>D";
      b[4] = "A=STx'A=D\bt([vD\u0016t=\\\u0007\u0016J$v\u001a";
      b[5] = "\u0000s\rX~:\u001ci\u000f\u0004d.\fjD\u0015`&\no\u001eXm?\u0006/\u001f\u0002e#\u001c/\u0005\u0014f*\fu\u0019X\\#\u000ex\u000f\u0004E!\u001ft\u001e";
      b[6] = "t\"\u0017@IO\u007f-\u0006\u000f4Wl*\u000fF";
      b[7] = void.class;
      c[7] = "java/lang/Void";
      b[8] = "\u0003t3B\u001cy\u0003t$\u001e\u0010v\u0019?$\u0000\u0010c\u001eNpXE";
      b[9] = "\u0015H\u00057IX\u0015H\u0012kEW\u000f\u0003\u0012uEB\brF-\u0012";
      b[10] = float.class;
      c[10] = "java/lang/Float";
      b[11] = "24tK\u0014_9;e\u0004uQ20a^";
      b[12] = "\u0013S\u0001\u0004C7JP\u0014\u0005z2*\b\u0010\u001c\u00131D\u000b\u001c\u0010B[\u0010R\u0015\u0010\u00105\u0013^\u0019Az";
      b[13] = "\nGJ\u000b\u00005SD_\n9#RI[\n9#QCD\u001a\u0000=LG;OX(N\u001fW\u0016[=O&";
      b[14] = "njA?l\u00077iT>UҲWqR'*\u0007noO#";
      b[15] = "V\u0013*\\\u001dI\u000f\u0010?]$O\u0006\u00198^M_\u0003\t[[F@\u0010\u001ebE[Do";
      b[16] = "{d ZY\u0005\"g5[`\u000b?`)'\u001a\u000b'z=\u001e\u0004\u0016#\u0005hF\u0011\u0014{i1E\u0004\u0015B";
      b[17] = "3hxmZ\b3dfSǘx+ml,PA5phS\u0001A2ch.]Ehm\t";
      b[18] = "\\\u001f#\u001cf\u0013ZDlB]\t\u0000A$tf[Z\u0015\\Y?\u0007\u0018HeG\"\u0003g";
      b[19] = "!\u0001=\u000eKJ'ZrPpP}_:fK\u0002$\u0006BK\u0012^eV{U\u000fZ\u001a";
      b[20] = ">=<{\u0015hg>)z,j`&2oVh\u0007&/cSh>82g,=f-0?@de81\u0006";
      b[21] = "z:h\u0013hI#9}\u0012QUCdzQ/]3f&\u0007a%";
      b[22] = "\u0012?\u0003yK\u0012\u00123\u001dGԬb\n:\u00178A[\u0014'\u0013G";
      b[23] = "#`|\u001f\u00003%;3A;)\u007f>{w\u0000{&a\u0003ZY'g7:DD#\u0018";
      b[24] = ",yB {,j)[)K2s)G,\u001ca.}\u001e}Kg);\u001c{:artB";
      b[25] = ";\nLP}j8\u0014OY\u001dՎ\u0000U\u000fGmt<\u0016NNx\u0013";
      b[26] = "\tn\u00032bmPm\u00163[Ĳ0u\u0010*$m\tk\r.";
      b[27] = "\u0014y\u0002t\n'L,K?73K~\u0017#`f\u001b*HO\t`KsC?O0Rz";
      b[28] = "\u000b\u001aJcu\nR\u0019_bL\u0002_\u0015G\u001e6\u0004W\u0004W'(\u0019S{\u0002\u007f=\u001b\u000b\u0017[|(\u001a2";
      b[29] = "\u000f$&5\u0000yV'349d6z4wGmFxh!\t\u0015";
      b[30] = "8\u0012U/&Ma\u0011@.\u001fƶ\u0001\tF7`M8\u0017[3";
      b[31] = "4CP\n\u0011{m@E\u000b(}dIB\bAmaY!\rJrrN\u0018\u0013Wv\r\u001b@\u0006U.aBC\u0013T\u0017";
      b[32] = "n\u0003Z:;\u00107\u0000O;\u0002\u00066\rK;\u0002\u00065\u0007T+;\u0018(\u0003+";
      b[33] = "|#\u0014@\nf% \u0001A3óE8\u0007XLf|&\u001a\\";
      b[34] = " m\u000f5O_yn\u001a4vӎ\u0019v\u001c-\t_ h\u0001)";
      b[35] = ")\u0000T-\u0015\u0002p\u0003A,,\u0000w\u001bZ9V\u0002\u0010\u001bG5S\u0002)\u0005Z1,";
      b[36] = "[? \u001ave]doDM\u007f\u0007a'rv-^<__/q\u001fhfA2u`";
      b[37] = "\u0011c,h&t\u00178c6\u001dnM=+\u0000&<\u0014aS-\u007f`U4j3bd*";
      b[38] = "$Ka`x\u0017\"\u0010.>C\rx\u0015f\bx_!K\u001e%!\u0003`\u001c';<\u0007\u001f";
      b[39] = "=vl\u0004`}duy\u0005Yuiyay#sahq@=ne\u0017";
      b[40] = "\"S\u0010l-K{P\u0005m\u0014æ\u001bH\u0003tkK\"V\u001ep";
      b[41] = "Q\u0018ld\u00063\b\u001bye?$\u000e\u0014tz?%\n\u001cbu\u0006;\u0017\u0018\u001d ^.\u0015@qy];\u0014y";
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
               var12 = b(779042231482860L, 0L);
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
               var23 = b(779042231482860L, 0L);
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
               var23 = b(779042231482860L, 0L);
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
         if (var8 != 165 && var8 != 'u' && var8 != 217 && var8 != 202) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 242) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 233) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 165) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'u') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 217) {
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
         throw new RuntimeException("org/rusherhack/client/api/utils/objects/PlayerInput$Builder" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
