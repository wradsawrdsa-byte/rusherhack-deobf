package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import net.minecraft.class_11231;
import net.minecraft.class_11244;
import net.minecraft.class_151;
import net.minecraft.class_4588;
import net.minecraft.class_8030;
import org.joml.Matrix3x2f;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public record C_3861C4() implements class_11244 {
   private final class_8030 ǰ;
   private final class_11231 ω;
   private final float ê;
   private final float ɭ;
   private final class_8030 Ƌ;
   private final int ɋ;
   private final RenderPipeline Ƙ;
   private final float č;
   private final C_0946A5 Ͱ;
   private final float ȵ;
   private final boolean ɩ;
   private final int ʁ;
   private final int Ŀ;
   private final Matrix3x2f Ϸ;
   private final int Տ;
   private static final long a = C_D10D50.a(8851800417588114870L, 8609458227311753088L, MethodHandles.lookup().lookupClass()).a(214233397028282L);
   private static final Object[] b = new Object[56];
   private static final String[] c = new String[56];

   public C_0946A5 Ľ() {
      long var1 = a ^ 32979097485341L;
      long var10001 = 5973643939667958748L;
      return this.Ͱ;
   }

   public class_8030 comp_4069() {
      long var1 = a ^ 53792364439081L;
      long var10001 = 8418600011812764619L;
      return this.ǰ;
   }

   private C_3861C4(
      RenderPipeline var1,
      class_11231 var2,
      class_8030 var3,
      class_8030 var4,
      Matrix3x2f var5,
      C_0946A5 var6,
      float var7,
      float var8,
      int var9,
      boolean var10,
      float var11,
      float var12,
      int var13,
      int var14,
      int var15
   ) {
      this.Ƙ = var1;
      this.ω = var2;
      this.ǰ = var3;
      this.Ƌ = var4;
      this.Ϸ = var5;
      this.Ͱ = var6;
      this.ȵ = var7;
      this.ɭ = var8;
      this.Տ = var9;
      this.ɩ = var10;
      this.ê = var11;
      this.č = var12;
      this.Ŀ = var13;
      this.ɋ = var14;
      this.ʁ = var15;
   }

   public Matrix3x2f ƙ() {
      long var1 = a ^ 19883731024243L;
      long var10001 = 3135397523187943885L;
      return this.Ϸ;
   }

   public int ԛ() {
      long var1 = a ^ 53127602824691L;
      long var10001 = -5255820042876546737L;
      return this.ɋ;
   }

   public float ʩ() {
      long var1 = a ^ 42774393951870L;
      long var10001 = -4285787410979819459L;
      return this.ɭ;
   }

   public float ϓ() {
      long var1 = a ^ 7326242176324L;
      long var10001 = -5782794173375495539L;
      return this.ê;
   }

   public boolean փ() {
      long var1 = a ^ 91123037285056L;
      long var10001 = -562412541480775212L;
      return this.ɩ;
   }

   public class_8030 comp_4274() {
      long var1 = a ^ 67138161108621L;
      long var10001 = 3779488508041176635L;
      return this.Ƌ;
   }

   public float Ӭ() {
      long var1 = a ^ 135535299477097L;
      long var10001 = 7824798219450805586L;
      return this.ȵ;
   }

   public void method_70917(class_4588 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_3861C4.a J
      // 03: ldc2_w 12471320353155
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -3787259828529627926
      // 0b: lload 2
      // 0c: invokedynamic I (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_3861C4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 4
      // 1a: ifnull 84
      // 1d: ldc2_w -3786769231349390697
      // 20: lload 2
      // 21: invokedynamic c (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_3861C4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: ifeq 83
      // 29: goto 36
      // 2c: ldc2_w -3787410639289182272
      // 2f: lload 2
      // 30: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_3861C4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: aload 1
      // 38: ldc2_w -3783810290579748168
      // 3b: lload 2
      // 3c: invokedynamic c (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/render/C_3861C4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: aload 1
      // 42: dup_x2
      // 43: ldc2_w -3785153818764761526
      // 46: lload 2
      // 47: invokedynamic c (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/render/C_3861C4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: fadd
      // 4d: aload 1
      // 4e: dup
      // 4f: ldc2_w -3784995394578743360
      // 52: lload 2
      // 53: invokedynamic c (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/render/C_3861C4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: swap
      // 59: ldc2_w -3783176166649875021
      // 5c: lload 2
      // 5d: invokedynamic c (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/render/C_3861C4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: fadd
      // 63: aload 1
      // 64: ldc2_w -3784005955239102191
      // 67: lload 2
      // 68: invokedynamic c (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_3861C4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: ldc2_w -3784801433372600696
      // 70: lload 2
      // 71: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;FFIJJ)V bsm=org/rusherhack/client/impl/render/C_3861C4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: goto 83
      // 79: ldc2_w -3787410639289182272
      // 7c: lload 2
      // 7d: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_3861C4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: aload 1
      // 84: aload 0
      // 85: aload 1
      // 86: dup
      // 87: ldc2_w -3783810290579748168
      // 8a: lload 2
      // 8b: invokedynamic c (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/render/C_3861C4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: swap
      // 91: ldc2_w -3784995394578743360
      // 94: lload 2
      // 95: invokedynamic c (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/render/C_3861C4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: aload 1
      // 9b: ldc2_w -3784948681741735232
      // 9e: lload 2
      // 9f: invokedynamic c (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_3861C4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: ldc2_w -3784801433372600696
      // a7: lload 2
      // a8: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;FFIJJ)V bsm=org/rusherhack/client/impl/render/C_3861C4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: return
   }

   public int Ɨ() {
      long var1 = a ^ 95486602717721L;
      long var10001 = 8711788060193919884L;
      return this.ʁ;
   }

   public int Τ() {
      long var1 = a ^ 124081930034246L;
      long var10001 = -8162218880148636460L;
      return this.Ŀ;
   }

   public float ӡ() {
      long var1 = a ^ 55335544693401L;
      long var10001 = 8098963438958448297L;
      return this.č;
   }

   public int œ() {
      long var1 = a ^ 126817593142621L;
      long var10001 = 9198410075804982814L;
      return this.Տ;
   }

   public class_11231 comp_4056() {
      long var1 = a ^ 139243601284959L;
      long var10001 = 2139182108706289728L;
      return this.ω;
   }

   public RenderPipeline comp_4055() {
      long var1 = a ^ 12695185339519L;
      long var10001 = 7386390517416477697L;
      return this.Ƙ;
   }

   private void Ȃ(class_4588 var1, float var2, float var3, int var4) {
      long var5 = a ^ 83305370284699L;
      C_3861C4 var9 = this;
      Iterator var7;
      Iterator var10000 = var7 = a<"ò">(a<"ò">(a<"c">(this, -6890239449973249702L, var5), -6890209028360513625L, var5), -6887671043877078708L, var5);

      while (a<"ò">(var10000, -6887506551691119314L, var5)) {
         C_8FF65F var8;
         C_FA591D var16 = a<"ò">(var8 = (C_8FF65F)a<"ò">(var7, -6887398638854862229L, var5), -6889320014469404241L, var5);
         float var18 = (float)((double)var2 + a<"ò">(var8, -6888907679819785716L, var5) + a<"ò">(var16, -6887989363226663789L, var5));
         float var10 = (float)((double)var3 + a<"ò">(var16, -6888772711365612157L, var5));
         float var11 = (float)((double)var18 + a<"ò">(var16, -6890079060523302281L, var5));
         float var12 = (float)((double)var10 + a<"ò">(var16, -6888430075821626404L, var5));
         var10000 = var7;
         float var13 = ((float)a<"ò">(var16, -6890390643007309727L, var5) + 0.5F) / (float)a<"c">(var9, -6888281941903997401L, var5);
         float var14 = ((float)a<"ò">(var16, -6888704271470673753L, var5) + 0.5F) / (float)a<"c">(var9, -6889275936851571954L, var5);
         float var15 = ((float)(a<"ò">(var16, -6890390643007309727L, var5) + a<"ò">(var16, -6889185125608095436L, var5)) - 0.5F)
            / (float)a<"c">(var9, -6888281941903997401L, var5);
         float var17 = ((float)(a<"ò">(var16, -6888704271470673753L, var5) + a<"ò">(var16, -6888335031589838256L, var5)) - 0.5F)
            / (float)a<"c">(var9, -6889275936851571954L, var5);
         a<"ò">(
            a<"ò">(
               a<"ò">(var1, a<"c">(var9, -6887285040754441691L, var5), var18, var10, -6887252428901622581L, var5), var13, var14, -6887577792265161500L, var5
            ),
            var4,
            -6888584273204517632L,
            var5
         );
         a<"ò">(
            a<"ò">(
               a<"ò">(var1, a<"c">(var9, -6887285040754441691L, var5), var18, var12, -6887252428901622581L, var5), var13, var17, -6887577792265161500L, var5
            ),
            var4,
            -6888584273204517632L,
            var5
         );
         a<"ò">(
            a<"ò">(
               a<"ò">(var1, a<"c">(var9, -6887285040754441691L, var5), var11, var12, -6887252428901622581L, var5), var15, var17, -6887577792265161500L, var5
            ),
            var4,
            -6888584273204517632L,
            var5
         );
         a<"ò">(
            a<"ò">(
               a<"ò">(var1, a<"c">(var9, -6887285040754441691L, var5), var11, var10, -6887252428901622581L, var5), var15, var14, -6887577792265161500L, var5
            ),
            var4,
            -6888584273204517632L,
            var5
         );
      }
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
               case 0 -> 27;
               case 1 -> 32;
               case 2 -> 51;
               case 3 -> 8;
               case 4 -> 39;
               case 5 -> 31;
               case 6 -> 0;
               case 7 -> 38;
               case 8 -> 9;
               case 9 -> 52;
               case 10 -> 53;
               case 11 -> 59;
               case 12 -> 28;
               case 13 -> 47;
               case 14 -> 57;
               case 15 -> 18;
               case 16 -> 34;
               case 17 -> 42;
               case 18 -> 11;
               case 19 -> 54;
               case 20 -> 61;
               case 21 -> 36;
               case 22 -> 48;
               case 23 -> 56;
               case 24 -> 29;
               case 25 -> 63;
               case 26 -> 21;
               case 27 -> 55;
               case 28 -> 60;
               case 29 -> 5;
               case 30 -> 7;
               case 31 -> 15;
               case 32 -> 46;
               case 33 -> 43;
               case 34 -> 16;
               case 35 -> 10;
               case 36 -> 30;
               case 37 -> 25;
               case 38 -> 45;
               case 39 -> 40;
               case 40 -> 50;
               case 41 -> 24;
               case 42 -> 12;
               case 43 -> 19;
               case 44 -> 41;
               case 45 -> 6;
               case 46 -> 3;
               case 47 -> 2;
               case 48 -> 58;
               case 49 -> 33;
               case 50 -> 44;
               case 51 -> 23;
               case 52 -> 14;
               case 53 -> 22;
               case 54 -> 13;
               case 55 -> 1;
               case 56 -> 35;
               case 57 -> 37;
               case 58 -> 62;
               case 59 -> 49;
               case 60 -> 4;
               case 61 -> 26;
               case 62 -> 17;
               default -> 20;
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
      b[0] = "~`QO{JbzS\u0013a^ry\u0018\u0002eVt|BO`Ra~\u0018\u0013lQuwDOΚ";
      b[1] = float.class;
      c[1] = "java/lang/Float";
      b[2] = int.class;
      c[2] = "java/lang/Integer";
      b[3] = "DomHLOXuo\u0014V[Hv$\u0005RSNs~HWW[q$\u0014[TOxxHҾ";
      b[4] = "Q\u0001\u0015x\bbM\u001b\u0017$\u0012v]\u0018\\5\u0016~[\u001d\u0006x\u0013zN\u001f\\$\u001fyZ\u0016\u0000xɅ";
      b[5] = double.class;
      c[5] = "java/lang/Double";
      b[6] = "@\u000f#\u000bl:B\u0011jhg!]\u0014<\u0016~gI";
      b[7] = "\u0015;59pw\u000b3/v\u0017v\u001a(\",1p";
      b[8] = "\u0018\u0017\u0012\u007f\u00143\u0013\u0018\u00030u=\u0018\u0013\u0007j";
      b[9] = "*\bok\u001cp*\bx7\u0010\u007f0Cx)\u0010j72/pI!";
      b[10] = "\u001b,kRUW\u00192\"1^L\u00067tOG\n\u0012=";
      b[11] = "\u0015\u001fB\u001cr\u0011\u000b\u0017XS\u0010\r\f\n";
      b[12] = "\u000btQ3[\u0011\u0017nSoA\u0005\u0007m\u0018~E\r\u0001hB3@\t\u0014j\u0018oL\n\u0000cD3ǖ";
      b[13] = boolean.class;
      c[13] = "java/lang/Boolean";
      b[14] = "\t:p8\u0000K\t:gd\fD\u0013qgz\fQ\u0014\u0000<&^\u0012";
      b[15] = "\u0018@=QPu\u0011N>\u0018\u0013x\u0017N*\u001a\u000e~U_9\u000fXv\u0012A5Qo\u007f\u0015K5\rms\u000bJ<\u0016S\u007f";
      b[16] = "=!U\u0000/Y=!B\\#V'jBB#C \u001b\u0010\u001fp\u0003b";
      b[17] = "\rq~!,;\rqi} 4\u0017:ic !\u0010K;:p";
      b[18] = "j2:8\u000eOv(8d\u0014[f+su\u0010S`.)8\u0015Wu,sd\u0019Ta%/8ɦ";
      b[19] = "adK-sF\u0014D@\"b\ti\\S%k@\u0001";
      b[20] = void.class;
      c[20] = "java/lang/Void";
      b[21] = "f,\u0019\u0000\\O?.$\t\"E5xD\u001cF\u001f4)^`I\u001f?#X\u0004\u0013\u001en9$";
      b[22] = "Ek0J\u0018\u000b\u0006d9\u000byŶ~:*^C\u000f\u0013>bLIn";
      b[23] = "ow=;0\u0011u0c;BЗ\u0004cg4z\u0002bknirr";
      b[24] = "\u0002-D[f}[/yτ\u0018 \r)B\u0004&`\u0006?G";
      b[25] = "[rs\tp\"\u0001w(\u001c\u0014 \u000bmjv) ZqsG{>\u0002p\u0016";
      b[26] = "y\u001ce\u0015VW \u001eXδ(\\{Cd\u0016\u0018Yp\u0012#";
      b[27] = "\u0010:\u001d+57\u0017+\u0000?PhC:\u001b5<Z\u0011~Kkm\r\u0011/\u0017?.l\u0015+JlP4E9\u00054hk\u0017z\tRifQ8\u001dj64\u00124{l,kW#Ak=vCF";
      b[28] = "\u0004@glzE\u0003Qzx\u001f\u001aW@ars(\u0000\u00060,$\u007f\u0003W~kyG\\\u0005=g\u001fFQC\u007fs'\u0019\u0003\u0000s\u0015!\u0003\\Ed/&\u0012AQ\u0001";
      b[29] = ",-SC0G$pS@\u0000\u001e`zQT|\u0018f\u0017\u0016Re\u0000xsLW>\u0015\u001c";
      b[30] = "5\u0013\u000bVM#l\u00116ɗ3so\u0015\u0007\f\u000b'-\u0003N";
      b[31] = "{e!|zC!`zi\u001eG/q\u0002nn[F;|j/\u001d~o>|f'";
      b[32] = "(^43\f-q\\\tɮru!Nw5J*s\r{";
      b[33] = "'w~\u000b\u0011j~uCǨo:;)=\u0002\u0016j#h$";
      b[34] = "zP\u001fMD\u001c#R\"ƽ:\u0014iR]N\u0001\u0012u]C";
      b[35] = "6\u000e\nX\u0000*lT\u001b\bk˔\f_\u001d\rQ9a[U\u001f[X";
      b[36] = "q1\u0014~Q](3)ʗ/\u0005b EsR\u0002(7@";
      b[37] = "*|'+\u0015_p&6{~І\u0010-#w\u0000Lun,~A-";
      b[38] = "\u001ezP4=\"GxmţCz\rk\u00019>}G|\u0004";
      b[39] = "I\u0018%MtY\n\u0017,\f\u0015ёrK7MyQ\u000fL}Z|<";
      b[40] = "\u0001Y\u001c\u0000\u0001oBV\u0015A`Ç:\b\u0006\u0014ZkW\fN\u0006P\n";
      b[41] = "<\n$\u001a\u0016@e\b\u0019ſh\u00185\u001ag\u001cPGgYk";
      b[42] = "-m\u0005 <!to8ȃBy>|T-?~tkQ";
      b[43] = "<\u0019;F\bw\u007f\u00162\u0007iá\u0007J)F\u0005\u007fzMcQ\u0000\u0012";
      b[44] = "*>\u001fuLCi1\u00164-Ӛ\u0011m\ruAKljGbD&";
      b[45] = "]9#te2\u001e6*5\u0004΄fh9`>6\u000blqr4W";
      b[46] = "\f*\u001ct1\r\u000b;\u0001`TR_*\u001aj8`\tgF4i7\u000b'\u0004a9J\fm\u0013dT\tN0\u0003hn\u000e_-\u0017\r";
      b[47] = "|p\u0003Wq\u0014%r>Ǐ\u000fD`.@^v\u0014xoY";
      b[48] = "\u0006\u0011THGJ_\u0013iկ9\u0012\u0015\u0000\u0005ED\u0015_\u0017\u0000";
      b[49] = "O`/9X|\u0014z727ó\u007f(s!I\"G .!J\u0012";
      b[50] = "P!OUN\u0013\t#rȿ0LN(\u000bP\nK_5\u001f5\t\u0019M0\u0014\rVK\u000e<r\f[\rL(JS\tN@NKDN\u001e_3L\u000eY\u001b2#KZJ\tU3C[^r";
      b[51] = "Y\u0018Vy_a\u001a\u0017_8>ǕbILm\u0004e\u000fM\u0004\u007f\u000e\u0004";
      b[52] = "H4q\u0010w\u0017\u000b;xQ\u0016՟sgc\u0010z\u001f\u000e`)\u0007\u007fr";
      b[53] = "oCpP%Q6AMÒ[\tfS3VcV4\u0010?";
      b[54] = "N\u00118.\fv\u0017\u0013\u0005̶r'T\u0018e!\u001c|N\u0000n";
      b[55] = ":j0F]\u001ech\rɃ#F3zs@\u001b\u0019a9\u007f";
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
               var12 = b(573028412192402L, 0L);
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
               var23 = b(573028412192402L, 0L);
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
               var23 = b(573028412192402L, 0L);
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
         if (var8 != 'c' && var8 != 253 && var8 != 'S' && var8 != 194) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 242) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'I') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'c') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 253) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'S') {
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
         throw new RuntimeException("org/rusherhack/client/impl/render/C_3861C4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
