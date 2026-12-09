package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.local.LocalAccess;

public final class C_75DDD5 extends C_007646 {
   private String[] ѿ;
   private static final long c = C_D10D50.a(-6565864867534809005L, -8072390025987794099L, MethodHandles.lookup().lookupClass()).a(235705468218121L);
   private static final long g;
   private static final Object[] h = new Object[86];
   private static final String[] i = new String[86];

   private String ò() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_75DDD5.c J
      // 03: ldc2_w 35673425190070
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: ldc2_w 1744820313981097978
      // 0e: lload 1
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/impl/C_1842E9.Д ()Z
      // 14: ldc ""
      // 16: astore 4
      // 18: istore 3
      // 19: aload 5
      // 1b: ldc2_w 1741738686752968867
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: getfield org/rusherhack/client/impl/C_75DDD5.ѭ Lorg/rusherhack/client/impl/C_2BDEC8;
      // 24: ldc2_w 1741582532024923769
      // 27: lload 1
      // 28: pop2
      // 29: pop2
      // 2a: getfield org/rusherhack/client/impl/C_2BDEC8.Ĵ Lorg/rusherhack/client/impl/C_7CE98F;
      // 2d: dup
      // 2e: astore 0
      // 2f: iload 3
      // 30: ifeq 47
      // 33: ifnull 99
      // 36: goto 46
      // 39: ldc2_w 1742816233112738063
      // 3c: lload 1
      // 3d: pop2
      // 3e: pop2
      // 3f: checkcast net/minecraft/class_151
      // 42: invokestatic org/rusherhack/client/impl/C_75DDD5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 45: athrow
      // 46: aload 0
      // 47: iload 3
      // 48: ifeq 82
      // 4b: ldc2_w 1741774364577985128
      // 4e: lload 1
      // 4f: pop2
      // 50: pop2
      // 51: invokevirtual org/rusherhack/client/impl/C_7CE98F.Ѷ ()Z
      // 54: ifeq 81
      // 57: goto 67
      // 5a: ldc2_w 1742816233112738063
      // 5d: lload 1
      // 5e: pop2
      // 5f: pop2
      // 60: checkcast net/minecraft/class_151
      // 63: invokestatic org/rusherhack/client/impl/C_75DDD5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 66: athrow
      // 67: aload 0
      // 68: ldc2_w 1743581018547768848
      // 6b: lload 1
      // 6c: pop2
      // 6d: pop2
      // 6e: invokevirtual org/rusherhack/client/impl/C_7CE98F.Ϊ ()Ljava/lang/String;
      // 71: goto 97
      // 74: ldc2_w 1742816233112738063
      // 77: lload 1
      // 78: pop2
      // 79: pop2
      // 7a: checkcast net/minecraft/class_151
      // 7d: invokestatic org/rusherhack/client/impl/C_75DDD5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 80: athrow
      // 81: aload 0
      // 82: ldc2_w 1743612974055786792
      // 85: lload 1
      // 86: pop2
      // 87: pop2
      // 88: invokevirtual org/rusherhack/client/impl/C_A80DA6.Ց ()Lorg/rusherhack/core/setting/Setting;
      // 8b: checkcast org/rusherhack/core/setting/StringSetting
      // 8e: ldc2_w 1742501804640599515
      // 91: lload 1
      // 92: pop2
      // 93: pop2
      // 94: invokevirtual org/rusherhack/core/setting/StringSetting.getDisplayValue ()Ljava/lang/String;
      // 97: astore 4
      // 99: aload 4
      // 9b: areturn
   }

   @Override
   public boolean mouseClicked(double param1, double param3, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_75DDD5.c J
      // 003: ldc2_w 117977402957288
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -2779246572606280412
      // 00c: lload 6
      // 00e: invokedynamic ö (JJ)Z bsm=org/rusherhack/client/impl/C_75DDD5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: istore 8
      // 015: aload 0
      // 016: astore 15
      // 018: aload 15
      // 01a: dload 1
      // 01b: dload 3
      // 01c: ldc2_w -2780381804128849627
      // 01f: lload 6
      // 021: invokedynamic k (Ljava/lang/Object;DDJJ)Z bsm=org/rusherhack/client/impl/C_75DDD5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: iload 8
      // 028: ifne 149
      // 02b: ifeq 140
      // 02e: goto 03c
      // 031: ldc2_w -2778174391213631407
      // 034: lload 6
      // 036: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_75DDD5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: athrow
      // 03c: aload 15
      // 03e: dup
      // 03f: ldc2_w -2778393095665210219
      // 042: lload 6
      // 044: invokedynamic k (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/panel/PanelBase; bsm=org/rusherhack/client/impl/C_75DDD5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: ldc2_w -2777948526603942338
      // 04c: lload 6
      // 04e: invokedynamic k (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/impl/C_75DDD5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: ldc2_w -2777047558405955650
      // 056: lload 6
      // 058: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_75DDD5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: dconst_1
      // 05e: dadd
      // 05f: dstore 9
      // 061: dconst_0
      // 062: dstore 11
      // 064: ldc2_w -2777812636160587490
      // 067: lload 6
      // 069: invokedynamic l (Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/C_75DDD5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: dup
      // 06f: astore 13
      // 071: arraylength
      // 072: istore 14
      // 074: bipush 2
      // 075: bipush 5
      // 076: iand
      // 077: bipush 1
      // 078: dup
      // 079: pop2
      // 07a: dup
      // 07b: istore 0
      // 07c: iload 14
      // 07e: if_icmpge 140
      // 081: aload 13
      // 083: iload 0
      // 084: aaload
      // 085: astore 16
      // 087: dload 3
      // 088: aload 15
      // 08a: ldc2_w -2780029173267627572
      // 08d: lload 6
      // 08f: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_75DDD5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: dload 11
      // 096: dadd
      // 097: dcmpl
      // 098: iload 8
      // 09a: ifne 149
      // 09d: iload 8
      // 09f: ifne 13d
      // 0a2: goto 0b0
      // 0a5: ldc2_w -2778174391213631407
      // 0a8: lload 6
      // 0aa: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_75DDD5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: iflt 132
      // 0b3: goto 0c1
      // 0b6: ldc2_w -2778174391213631407
      // 0b9: lload 6
      // 0bb: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_75DDD5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: dload 3
      // 0c2: aload 15
      // 0c4: ldc2_w -2780029173267627572
      // 0c7: lload 6
      // 0c9: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_75DDD5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: dload 11
      // 0d0: dadd
      // 0d1: dload 9
      // 0d3: dadd
      // 0d4: dcmpg
      // 0d5: iload 8
      // 0d7: ifne 13d
      // 0da: goto 0e8
      // 0dd: ldc2_w -2778174391213631407
      // 0e0: lload 6
      // 0e2: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_75DDD5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: ifgt 132
      // 0eb: goto 0f9
      // 0ee: ldc2_w -2778174391213631407
      // 0f1: lload 6
      // 0f3: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_75DDD5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: athrow
      // 0f9: aload 15
      // 0fb: ldc2_w -2777123213806628355
      // 0fe: lload 6
      // 100: invokedynamic l (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_2BDEC8; bsm=org/rusherhack/client/impl/C_75DDD5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: ldc2_w -2778906422912428151
      // 108: lload 6
      // 10a: invokedynamic ö (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/C_75DDD5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: aload 16
      // 111: bipush 3
      // 112: bipush 1
      // 113: ishr
      // 114: dup_x2
      // 115: bipush 1
      // 116: dup
      // 117: pop2
      // 118: ldc2_w -2777722997982360515
      // 11b: lload 6
      // 11d: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;ZJJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_75DDD5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: pop
      // 123: bipush 1
      // 124: dup
      // 125: pop2
      // 126: ireturn
      // 127: ldc2_w -2778174391213631407
      // 12a: lload 6
      // 12c: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_75DDD5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: athrow
      // 132: dload 11
      // 134: iinc 0 1
      // 137: dload 9
      // 139: dadd
      // 13a: dstore 11
      // 13c: iload 0
      // 13d: goto 07c
      // 140: aload 15
      // 142: dload 1
      // 143: dload 3
      // 144: iload 5
      // 146: invokespecial org/rusherhack/client/impl/C_007646.mouseClicked (DDI)Z
      // 149: ireturn
   }

   public C_75DDD5(PanelBase<?> var1, C_007646 var2, C_007646 var3) {
      long var4 = c ^ 6995780388418L;
      int var10001 = 3 ^ 3;
      this.ѭ = var1;
      super(var2, var3);
      boolean var10003 = true;
      String[] var8 = new String[var10001];
      var10003 = true;
      long var10002 = 4816977002365850292L;
      this.ѿ = var8;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public void render(RenderContext var1, double var2, double var4) {
      long var6 = c ^ 90333759385050L;
      C_75DDD5 var15 = this;
      int var10000 = a<"ö">(-6243490409053477226L, var6);
      a<"Þ">(this, a<"k">(this, a<"k">(this, -6243969980297375523L, var6), -6242878750443829477L, var6), -6250710979661989588L, var6);
      IRenderer2D var22 = a<"k">(this, -6243717162482614715L, var6);
      IFontRenderer var23 = a<"k">(this, -6242437094926606388L, var6);
      String var3 = a<"k">(a<"l">(this, -6248862946076466737L, var6), -6243929763303814710L, var6);
      double var10006 = a<"k">(this, -6248928729677191798L, var6) + 20.0;
      int var10008 = 3 & 4;
      boolean var10010 = true;
      a<"k">(var22, 0.0, 0.0, var10006, a<"k">(this, (boolean)var10008, -6242815948027170663L, var6), (int)g, -6250298828517305410L, var6);
      double var9 = a<"k">(var23, -6248805432013705332L, var6) + 1.0;
      int var24 = a<"k">(a<"k">(a<"Æ">(-6242086176977423750L, var6), -6242574393964301056L, var6), -6250010072199056598L, var6);
      double var11 = 0.0;
      String[] var5;
      int var13 = (var5 = a<"l">(this, -6250710979661989588L, var6)).length;
      boolean var8 = (boolean)var10000;
      var10000 = 3 >> 2;
      boolean var10002 = true;

      for (int var14 = var10000; var10000 < var13; var10000 = ++var14) {
         String var21 = var5[var14];

         label86: {
            label78: {
               try {
                  double var30;
                  var10000 = (
                           var30 = a<"k">(var15, -6243850185194376706L, var6)
                              + var11
                              + var9
                              - a<"k">(a<"k">(var15, -6250130591314322265L, var6), -6250965469387326410L, var6)
                        )
                        == 0.0
                     ? 0
                     : (var30 < 0.0 ? -1 : 1);
                  if (!var8) {
                     break label86;
                  }

                  if (var10000 >= 0) {
                     break label78;
                  }
               } catch (class_151 var20) {
                  throw a<"ö">(var20, -6249931435960063901L, var6);
               }

               var11 += var9;

               try {
                  if (var8) {
                     continue;
                  }
               } catch (class_151 var19) {
                  boolean var10001 = false;
                  throw a<"ö">(var19, -6249931435960063901L, var6);
               }
            }

            try {
               double var31;
               var10000 = (
                        var31 = a<"k">(var15, -6243850185194376706L, var6)
                           + var11
                           - (
                              a<"k">(a<"k">(var15, -6250130591314322265L, var6), -6250965469387326410L, var6)
                                 + a<"k">(a<"k">(var15, -6250130591314322265L, var6), -6242908682992676493L, var6)
                           )
                     )
                     == 0.0
                  ? 0
                  : (var31 < 0.0 ? -1 : 1);
            } catch (class_151 var18) {
               boolean var28 = false;
               throw a<"ö">(var18, -6249931435960063901L, var6);
            }
         }

         label53: {
            try {
               if (!var8) {
                  break label53;
               }

               if (var10000 > 0) {
                  return;
               }
            } catch (class_151 var17) {
               throw a<"ö">(var17, -6249931435960063901L, var6);
            }

            var10000 = a<"k">(var21, var3, -6250643414037738741L, var6);
         }

         try {
            if (var10000 != 0) {
               a<"k">(var22, 0.0, var11 + 1.0, a<"k">(var15, -6248928729677191798L, var6), var9, var24, -6250298828517305410L, var6);
            }
         } catch (class_151 var16) {
            throw a<"ö">(var16, -6249931435960063901L, var6);
         }

         double var10003 = var11 + 2.0;
         boolean var29 = true;
         a<"k">(var23, var21, 2.0, var10003, -1, -6242668557802565187L, var6);
         var11 += var9;
      }
   }

   @Override
   public double getHeight(boolean var1) {
      long var2 = c ^ 65193510600665L;
      long var10002 = 8881232833146883748L;
      PanelBase var10001 = this.getPanel();
      var10002 = 8882205189365851151L;
      IFontRenderer var6 = var10001.getFontRenderer();
      var10002 = 8882402427075263887L;
      double var4 = var6.getFontHeight() + 1.0;
      long var7 = 8881778067315698479L;
      return (double)this.ѿ.length * var4 + 3.0;
   }

   public String[] ż(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_75DDD5.c J
      // 003: ldc2_w 22556331637606
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 9214468435156077482
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_1842E9.İ ()Z
      // 011: istore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w 9222196562564953971
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/C_75DDD5.ѭ Lorg/rusherhack/client/impl/C_2BDEC8;
      // 021: ldc2_w 9222672988763025298
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: checkcast org/rusherhack/client/impl/C_2BDEC8
      // 02a: invokestatic org/rusherhack/client/impl/C_2BDEC8.ԉ (Lorg/rusherhack/client/impl/C_2BDEC8;)Lorg/rusherhack/core/setting/Setting;
      // 02d: dup
      // 02e: astore 0
      // 02f: instanceof org/rusherhack/core/setting/EnumSetting
      // 032: iload 4
      // 034: ifne 087
      // 037: ifeq 06b
      // 03a: goto 04a
      // 03d: ldc2_w 9223247599850258143
      // 040: lload 2
      // 041: pop2
      // 042: pop2
      // 043: checkcast net/minecraft/class_151
      // 046: invokestatic org/rusherhack/client/impl/C_75DDD5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 049: athrow
      // 04a: aload 0
      // 04b: checkcast org/rusherhack/core/setting/EnumSetting
      // 04e: bipush 5
      // 04f: bipush 2
      // 050: ishr
      // 051: dup
      // 052: dup
      // 053: pop2
      // 054: ldc2_w 9215201494293599357
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: invokevirtual org/rusherhack/core/setting/EnumSetting.getOptions (Z)[Ljava/lang/String;
      // 05d: areturn
      // 05e: ldc2_w 9223247599850258143
      // 061: lload 2
      // 062: pop2
      // 063: pop2
      // 064: checkcast net/minecraft/class_151
      // 067: invokestatic org/rusherhack/client/impl/C_75DDD5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06a: athrow
      // 06b: aload 5
      // 06d: ldc2_w 9222196562564953971
      // 070: lload 2
      // 071: pop2
      // 072: pop2
      // 073: getfield org/rusherhack/client/impl/C_75DDD5.ѭ Lorg/rusherhack/client/impl/C_2BDEC8;
      // 076: ldc2_w 9223144639792731113
      // 079: lload 2
      // 07a: pop2
      // 07b: pop2
      // 07c: checkcast org/rusherhack/client/impl/C_2BDEC8
      // 07f: invokestatic org/rusherhack/client/impl/C_2BDEC8.ԑ (Lorg/rusherhack/client/impl/C_2BDEC8;)Lorg/rusherhack/core/setting/Setting;
      // 082: dup
      // 083: astore 0
      // 084: instanceof org/rusherhack/core/setting/StringSetting
      // 087: iload 4
      // 089: ifne 120
      // 08c: ifeq 0ef
      // 08f: goto 09f
      // 092: ldc2_w 9223247599850258143
      // 095: lload 2
      // 096: pop2
      // 097: pop2
      // 098: checkcast net/minecraft/class_151
      // 09b: invokestatic org/rusherhack/client/impl/C_75DDD5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09e: athrow
      // 09f: aload 0
      // 0a0: checkcast org/rusherhack/core/setting/StringSetting
      // 0a3: ldc2_w 9221724721117417994
      // 0a6: lload 2
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: invokevirtual org/rusherhack/core/setting/StringSetting.getOptions ()Ljava/util/LinkedHashSet;
      // 0ac: ldc2_w 9215319682865702530
      // 0af: lload 2
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: invokeinterface java/util/Collection.stream ()Ljava/util/stream/Stream; 1
      // 0b7: aload 1
      // 0b8: invokedynamic test (Ljava/lang/String;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/C_75DDD5.lambda$getOptions$0 (Ljava/lang/String;Ljava/lang/String;)Z, (Ljava/lang/String;)Z ]
      // 0bd: ldc2_w 9214369765316308060
      // 0c0: lload 2
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: checkcast java/util/function/Predicate
      // 0c6: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 0cb: invokedynamic apply ()Ljava/util/function/IntFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (I)Ljava/lang/Object;, org/rusherhack/client/impl/C_75DDD5.lambda$getOptions$1 (I)[Ljava/lang/String;, (I)[Ljava/lang/String; ]
      // 0d0: ldc2_w 9223070267697758835
      // 0d3: lload 2
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: checkcast java/util/function/IntFunction
      // 0d9: invokeinterface java/util/stream/Stream.toArray (Ljava/util/function/IntFunction;)[Ljava/lang/Object; 2
      // 0de: checkcast [Ljava/lang/String;
      // 0e1: areturn
      // 0e2: ldc2_w 9223247599850258143
      // 0e5: lload 2
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: checkcast net/minecraft/class_151
      // 0eb: invokestatic org/rusherhack/client/impl/C_75DDD5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ee: athrow
      // 0ef: aload 5
      // 0f1: ldc2_w 9222196562564953971
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: getfield org/rusherhack/client/impl/C_75DDD5.ѭ Lorg/rusherhack/client/impl/C_2BDEC8;
      // 0fa: ldc2_w 9215231646036031835
      // 0fd: lload 2
      // 0fe: pop2
      // 0ff: pop2
      // 100: checkcast org/rusherhack/client/impl/C_2BDEC8
      // 103: invokestatic org/rusherhack/client/impl/C_2BDEC8.Ӏ (Lorg/rusherhack/client/impl/C_2BDEC8;)Lorg/rusherhack/core/setting/Setting;
      // 106: dup
      // 107: astore 0
      // 108: iload 4
      // 10a: ifne 124
      // 10d: instanceof org/rusherhack/core/setting/OptionSetting
      // 110: goto 120
      // 113: ldc2_w 9223247599850258143
      // 116: lload 2
      // 117: pop2
      // 118: pop2
      // 119: checkcast net/minecraft/class_151
      // 11c: invokestatic org/rusherhack/client/impl/C_75DDD5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11f: athrow
      // 120: ifeq 19f
      // 123: aload 0
      // 124: checkcast org/rusherhack/core/setting/OptionSetting
      // 127: ldc2_w 9215767263434569457
      // 12a: lload 2
      // 12b: pop2
      // 12c: pop2
      // 12d: invokevirtual org/rusherhack/core/setting/OptionSetting.getOptions ()Ljava/util/ArrayList;
      // 130: ldc2_w 9215363714490473795
      // 133: lload 2
      // 134: pop2
      // 135: pop2
      // 136: invokeinterface java/util/Collection.stream ()Ljava/util/stream/Stream; 1
      // 13b: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/C_75DDD5.lambda$getOptions$2 (Ljava/lang/Object;)Z, (Ljava/lang/Object;)Z ]
      // 140: ldc2_w 9214369765316308060
      // 143: lload 2
      // 144: pop2
      // 145: pop2
      // 146: checkcast java/util/function/Predicate
      // 149: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 14e: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/C_75DDD5.lambda$getOptions$3 (Ljava/lang/Object;)Z, (Ljava/lang/Object;)Z ]
      // 153: ldc2_w 9214369765316308060
      // 156: lload 2
      // 157: pop2
      // 158: pop2
      // 159: checkcast java/util/function/Predicate
      // 15c: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 161: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, org/rusherhack/client/impl/C_75DDD5.lambda$getOptions$4 (Ljava/lang/Object;)Ljava/lang/String;, (Ljava/lang/Object;)Ljava/lang/String; ]
      // 166: ldc2_w 9221790896821687738
      // 169: lload 2
      // 16a: pop2
      // 16b: pop2
      // 16c: checkcast java/util/function/Function
      // 16f: invokeinterface java/util/stream/Stream.map (Ljava/util/function/Function;)Ljava/util/stream/Stream; 2
      // 174: aload 1
      // 175: invokedynamic test (Ljava/lang/String;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/C_75DDD5.lambda$getOptions$5 (Ljava/lang/String;Ljava/lang/String;)Z, (Ljava/lang/String;)Z ]
      // 17a: ldc2_w 9214369765316308060
      // 17d: lload 2
      // 17e: pop2
      // 17f: pop2
      // 180: checkcast java/util/function/Predicate
      // 183: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 188: invokedynamic apply ()Ljava/util/function/IntFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (I)Ljava/lang/Object;, org/rusherhack/client/impl/C_75DDD5.lambda$getOptions$6 (I)[Ljava/lang/String;, (I)[Ljava/lang/String; ]
      // 18d: ldc2_w 9223070267697758835
      // 190: lload 2
      // 191: pop2
      // 192: pop2
      // 193: checkcast java/util/function/IntFunction
      // 196: invokeinterface java/util/stream/Stream.toArray (Ljava/util/function/IntFunction;)[Ljava/lang/Object; 2
      // 19b: checkcast [Ljava/lang/String;
      // 19e: areturn
      // 19f: aconst_null
      // 1a0: areturn
   }

   static {
      f();
      long var0 = c ^ 99643997363750L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 3127865477570609340L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)((int)(var4 >>> 56)),
            (byte)((int)(var4 >>> 48)),
            (byte)((int)(var4 >>> 40)),
            (byte)((int)(var4 >>> 32)),
            (byte)((int)(var4 >>> 24)),
            (byte)((int)(var4 >>> 16)),
            (byte)((int)(var4 >>> 8)),
            (byte)((int)var4)
         }
      );
      long var7 = ((long)var6[0] & 255L) << 56
         | ((long)var6[1] & 255L) << 48
         | ((long)var6[2] & 255L) << 40
         | ((long)var6[3] & 255L) << 32
         | ((long)var6[4] & 255L) << 24
         | ((long)var6[5] & 255L) << 16
         | ((long)var6[6] & 255L) << 8
         | (long)var6[7] & 255L;
      byte var10001 = -1;
      g = var7;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int q(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 6;
               case 1 -> 26;
               case 2 -> 20;
               case 3 -> 62;
               case 4 -> 42;
               case 5 -> 49;
               case 6 -> 32;
               case 7 -> 57;
               case 8 -> 54;
               case 9 -> 4;
               case 10 -> 15;
               case 11 -> 3;
               case 12 -> 59;
               case 13 -> 48;
               case 14 -> 1;
               case 15 -> 21;
               case 16 -> 8;
               case 17 -> 58;
               case 18 -> 61;
               case 19 -> 50;
               case 20 -> 51;
               case 21 -> 16;
               case 22 -> 44;
               case 23 -> 24;
               case 24 -> 17;
               case 25 -> 7;
               case 26 -> 47;
               case 27 -> 34;
               case 28 -> 40;
               case 29 -> 11;
               case 30 -> 35;
               case 31 -> 33;
               case 32 -> 52;
               case 33 -> 55;
               case 34 -> 0;
               case 35 -> 41;
               case 36 -> 14;
               case 37 -> 60;
               case 38 -> 10;
               case 39 -> 36;
               case 40 -> 5;
               case 41 -> 2;
               case 42 -> 56;
               case 43 -> 63;
               case 44 -> 31;
               case 45 -> 27;
               case 46 -> 53;
               case 47 -> 38;
               case 48 -> 13;
               case 49 -> 28;
               case 50 -> 25;
               case 51 -> 19;
               case 52 -> 22;
               case 53 -> 23;
               case 54 -> 46;
               case 55 -> 18;
               case 56 -> 37;
               case 57 -> 29;
               case 58 -> 9;
               case 59 -> 30;
               case 60 -> 45;
               case 61 -> 43;
               case 62 -> 12;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void f() {
      h[0] = "\r4\u0006b`r\u0011.\u0004>zf\u0001-O/~n\u0007(\u0015bsw\u000bh\u0014%<w\u0003(\u0004 <W\u0003(\u0004 [s\u0007+#-ab";
      h[1] = "\f\u0006\u0014U^_\u0010\u001c\u0016\tDK\u0000\u001f]\u0018@C\u0006\u001a\u0007UMZ\nZ\u0006\u0012\u0002Z\u0002\u001a\u0016\u0017\u0002z\u0002\u001a\u0016\u0017nK\u0010\u0011";
      h[2] = "'\u0015e3\"\u0016;\u000fgo8\u0002+\f,~<\n-\tv39\u000e8\u000b,Ÿ";
      h[3] = "O\u000f\u0018\u000f\u0000H:/\u0013\u0000\u0011\u0007G7\u0000\u0007\u0018N/";
      h[4] = "\u0007#Y5Hv\u001b9[iRb\u000b:\u0010xVj\r?J5[s\u0001\u007fL~Tg\r#\u0010}Um\u001c\u007fw]Um\u001c\u0003[u^f\u001a4L";
      h[5] = double.class;
      i[5] = "java/lang/Double";
      h[6] = "n\u001dt\u0003\u0014ue\u0012eLimv\u0015l\u0005";
      h[7] = "\u001a^ OIN\u0011Q1\u0000$J\u0011M\u0005K\u0016W\u0015Q5K";
      h[8] = boolean.class;
      i[8] = "java/lang/Boolean";
      h[9] = "I|I!>UUfK}$AEe\u0000l IC`Z!%MVb\u0000Ȭ";
      h[10] = "xT!h\u0011\u0010xT64\u001d\u001fb\u001f6*\u001d\nendsM";
      h[11] = "UZjcb~I@h?xjYC#.\u007fy_\u0006~(d\u007fSFjcC\u007fHAc*CnN\\d#w";
      h[12] = ")P\u0010$ p5J\u0012x:d%IYi>l#L\u0003$;h6NYӮ";
      h[13] = "\u0015\u0016Po\\T\t\fR3F@\u0019\u000f\u0019\"BH\u001f\nCoGL\n\b\u0019Հ";
      h[14] = "\f\u0011WWx\u001c\u0010\u000bU\u000bb\b\u0000\b\u001e\u001ae\u001b\u0006MC\u001c~\u001d\n\rWWY\f\u0017\u0017Y\u0017m";
      h[15] = "\u001aa\u0000K\u0017c\u0006{\u0002\u0017\rw\u0016xI\u0006\t\u007f\u0010}\u0013K\f{\u0005\u007fIҐ";
      h[16] = "$d%p,t8~',6`(}l=1s.81;*u\"x%p\u0011q?\u007f-0\rd?b+09";
      h[17] = "[;q*8;E3keW<C;~\u0007\u007f=E";
      h[18] = "lryf/7rzc)M+hxjcI#u{\\bu";
      h[19] = "Dl\u001fm+*Zd\u0005\"v+\\h\ba+\fZ\u007f\fmh";
      h[20] = "9\u0013\u001ciJp'\u001b\u0006&\u0002p=\u0011\u001ea\u000bk};\u0004|\"p=\u0011\u001ea\u000bk";
      h[21] = "fY@\u0003N}\u0013yK\f_2rw@\u0007[h\u0006";
      h[22] = ">\u000e FvR\"\u0014\"\u001alF2\u0017i\u000bkU4R4\rpS8\u0012 FAI$\u0011\u0014\rpS8\u0012 ";
      h[23] = "p\u0017\u0018e >\u00057\u0013j1qx/\u0000m88\u0010";
      h[24] = "+\r\u0016\\ee5\u0005\f\u0013-e/\u000f\u0014T$~o<\u0012X/y\"\r\u0014X";
      h[25] = "{\u000eC&T=e\u0006Yi\u001c=\u007f\fA.\u0015&?)@)\u0019<x\u0000[";
      h[26] = "%\"GQR098E\rH$);\u000e\u001cO7/~I\u0011T 86A\u001cE6d\u0019h\u0016D +2L\u001a";
      h[27] = "g\u0007\u000fL#S{\u001d\r\u00109Gk\u001eF\u0001>Tm[\u0001\f%Cz\u0013\t\u00014U&<&\u0003<Cl";
      h[28] = "Jk4LY.Vq6\u0010C:Fr}\u0001G2@w'LB6Uu}Ŀ";
      h[29] = "r>\u0007gbon$\u0005;x{~'N*|sx\"\u0014gqjtb\u0012,~~x>N\u0000B\u007fs(\u0005;qxq)R\r";
      h[30] = "VG5\n|\u001aJ]7Vf\u000eZ^|Gb\u0006\\[&\no\u001fP\u001b A`\u000b\\G|m\\\nWQ7Vk\u001d\u000bq";
      h[31] = "qjB\u0000\"\u000bl\u007f\u001a\"c\u0006ty";
      h[32] = int.class;
      i[32] = "java/lang/Integer";
      h[33] = void.class;
      i[33] = "java/lang/Void";
      h[34] = "Pm\u001c\u0007D1Lw\u001e[^%\\tUJZ-Zq\u000f\u0007_)OsUխ";
      h[35] = ":o.Uxw1`?\u001a\u0019y:k;@";
      h[36] = "\\D\u001fLZg@^\u001d\u0010@sP]V\u0001D{VX\fLIbZ\u0018\r\u000b\u0006W_S\u0015\u0007FfqW\u000b\u0007";
      h[37] = "\u001aysrz\u0004\u0006cq.`\u0010\u0016`:?d\u0018\u0010e`ri\u0001\u001c%a5&\u0005\u001dny9&%\u001dny9J\u0010\u0006n";
      h[38] = "JF&/Yd?f- H+B~>'Ab*";
      h[39] = "gC[x~N4HE;\u0001лY\u0011W-zV%\u0014J{1'";
      h[40] = "V\u001d1\"\u007fnH\u001e+!\u0019ñ4W=fygI\u0010e\"e\u0005";
      h[41] = "6\u0001]\u0001\u0002<>\u0019\u0002\u00008Т_CTS\b}n\u0014UTR\u0000";
      h[42] = "Qu!m\u001a|M$:k$s_2\u0007gBp_40p$x]3,3GuM$l\n";
      h[43] = "G=VY\u001c5NnB\r `H|sS[wAiNtIjH\u0000\u0003Y\u001c?X1TX\u001be%";
      h[44] = "2Ax5\u0014\u000fmMm6p\u001f(ab=\u001c\u00135!>,\u0019\u0005\"];1ONS";
      h[45] = "c%{\u0018J{}&a\u001b,ͯ\u0001ow\\Lr|(/\u0018P\u0010:2lANm}j(],-|=jPP(ak!!";
      h[46] = "`j:ryP<}~/B\u0097Y/mqr\u0010hxlv(m";
      h[47] = "\u0012yH\u001a\u00115\u001bsJ\u0006~e\u0015d4\u000e\u0002k\u001f~\bv\u0015:\u0003fI\u001b\u000fi\u001e!s";
      h[48] = "8)D\u0007L\u001101\u001b\u0006vӥQ>X\u000b\u0018\u0017m6@T\u0019-8j\u001a\u0013\u001cSihDTv";
      h[49] = "!!KIg/-mR\u001c\u000e26*TLkI&:TKo&73@L\u000e";
      h[50] = ".\u001e\u001fb\u0014h4M\u0002%.~9T\tuK\u0005)D\trOj8M\u001du.";
      h[51] = "AU#5]{^Qmu,Յ&\u000b&qTnB\u0014\"?\u0014";
      h[52] = "\u0016fyQu\u001d\n7bWK\u0012\u0018!KQ-\u0001/0cZ&\u0007\u0018'\u0005\f4\u0010\b<bNv\u0014\u000b]";
      h[53] = "\u0010CQG>9I\u0002VJ\u0001Φ \u0003VF1y\u0011TWAk\u0004";
      h[54] = "W?QY\u000fP]bJ[cԱfn\u0005\u001b\u0019\u0002\u0018?\u0007E^h";
      h[55] = "\u0004l.\u001eND\u0001vfZ3\u0011\u0007rY^O\u001f\rhe&\u000e\u0003\u0003uoZ\u000b\u001eU>\u001e_]@\u000fuf@B\u001f\u0016\u000e";
      h[56] = "^NU\u0005^\u0003VV\n\u0004d΄7YI\t\n\u0005\u000bQQV\u000b?^\r\u000b\u0011\u000eA\u000f\u000fUVd";
      h[57] = "\u000f+\u0014;\u001b\nS<Pf X[.hiAXV.(9]^M#T<@\b\u0006R\u0013b]WT/T:\u0019K6";
      h[58] = "D\u0003q<FpG\u0006-a\"\"P\u0016J%C(T\u0010c\u0014E)Z\u0010\u0012;_,W\u0003k#\u001a|Wj";
      h[59] = "j`8?:?(\"<<[4*v*\u0019'\"1y:Bg3l/(s02kuUy=%0}(>ea,\u001fn$&82b)|b$Pz12;#l/-04Xky(\"9%,!l>[";
      h[60] = "\u000f\u0003N\"OU\u001e\nZ%.T\u0002\r_!T:\u0003PAuPX\u0003\u0018M+.V\t\u0004M-AG\u0000\u0010JL";
      h[61] = "%+L\u0000 Uv RC_Ą\u001by@U$Mg|]\u0003o<";
      h[62] = "\u001fx>p.<Coz-\u0015ŵ&=is%|\u0017jht\u007f\u0001_o<*ny@pc3\u0015";
      h[63] = "EE\u0012W\u001awPB\u0018VktP\u00049X\nt]\u0004y\u000e\rf]\u001a\u0004IU\"Ax";
      h[64] = "i\fej(|a\u0014:k\u0012ՙ\u0000\u001byf|z<\u0013a9}@iO;~x>8Me9\u0012";
      h[65] = "O\\v'D$\\\f-X[ Y5#>Y)%\u001c*5^qLP5f4";
      h[66] = "+5+~P$w\"o#kp\u0012s&{\u0002a,/t;\u000b\u0019-}-(\u0013'q/m!k";
      h[67] = "pUt\u0018I\u001ch\u0010$\u0018 \nyTO=jeqLe\u0012[Y$Pg\u001d ";
      h[68] = "\u001aFT#^\f\u0017VCcg\u0003\u0004@V\b\n\u0004\u0002@O=\u0003\u0002~\u0012O/\u0007\r\u0003U\u0017k\u001boEOT2\u0005\u0012\u0002\u0017\u0010.gT\u0018TI0\u001a\u0013@\u0010UR\\\t\u0003IK/\u001bQGU)7\u0003\u001f\u001eR\u0015b\u001f\u001d\u0011)ObW\bF\u0014U3]\n~";
      h[69] = "\\\u0011)Pz\u0019\u000b\u0010.\n\u0007T\u0007>r\u001fjR+\u0013n\r\u0007\u0014\u000bF%\u001d6C\nA\u007f`";
      h[70] = "\u0004wzp=YMt/z\u0007OY5]t|XP `KnDI$\u0011)l\u001c\u00044 ~m\u001b^I";
      h[71] = "X\u0001m\u0017\faI\by\u0010mrS\"z\u0003\u0004\u007f4\u0007p\u0003\u0001lTR}\u0002\u0003\u000eZQ<\u001d]?\u000e\u001b<\u0004m";
      h[72] = "\u001ef\u0006r6nIg\u0001(K2[pS&0_E`E<('\u001er\u0006?Kb_dA37gB2\nB";
      h[73] = "\u0007DS=Ni[S\u0017`uУ>D\u0001<\u0010/F[\u001ec\t";
      h[74] = "NV}IY|FN\"HcՁ'AaE\rz\u001bIy\u001a\f@N\u0015#]\t>\u001f\u0017}\u001ac";
      h[75] = "4\u0012?\\s5e\u0010a\u001b\u001934UxKG\"9Rn&% a\u001f~\u0017r!fE\u0003\u001bd\"&^\u007f\u001eytm/dKf5>W?Y%6]";
      h[76] = "V&?J!,\u000fg8G\u001eѯfg.\u001ee`\u001ab3H.\u0011";
      h[77] = "_4q6Z:J3{7+9JuKT\u00100Zix)Wh\u001eu\u001a";
      h[78] = "N\u0016.E\u0005<\u0019\u0017)\u001fxf\u0015\u001bn\u001c\u0019k\t}/\u001f\u001fg\u0002\fr\u0005F6r@o\u001c\u0003|\u000eErJH\r";
      h[79] = "]`WS#Y\u0011\u007f\u00049p]PN]_cjAfVTe]V\u0000\u0000FrMMgB\u0004vN,";
      h[80] = "ox\u0018K\r@q{\u0002HkD`u-\u0013\u0007Wm\tI\u0014\u0016Kot\u000eLRW\r";
      h[81] = "-\u0003^&\u001b'%\u001b\u0001'!ħDM@$\u001c$y\u0014\u0001#\u0011";
      h[82] = "7\u0017  \u0007/uU$#f'`\u0014\u0003:\u00004M\u0005,2\u00064\rS+ \u0006*p\u0014sd\u001aH";
      h[83] = "\u0011A\u0014\u0000@KMVP]{Г(QV]\u0015L\u0014YN\u0002\u0014";
      h[84] = "\u0003',E\t4J$yO3\"^e\u0000XO,T\u007f< X<Au.FTpX G";
      h[85] = "!\u007f\u0018tUZ0v\fs4P$muzT\u000eqj\u0005\u007fP_0\u0015\u0019pY[,z\byM\\M";
   }

   private static Class r(long var0, long var2) {
      Class var5 = null;
      int var4 = q(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field i(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field j(Class var0, String var1, Class var2) {
      Field var3 = i(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = j(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field s(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = r(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = i(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = j(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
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
               var12 = r(2479510883792046L, 0L);
            }
         }
      }
   }

   private static Method i(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method j(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = i(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = j(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method t(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = r(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = i(var23, var10, var15, var13, var14);
            if (var26 != null) {
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = r(2479510883792046L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = j(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     h[var4] = var19;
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
               var23 = r(2479510883792046L, 0L);
            }
         }
      }
   }

   private static MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'l' && var8 != 222 && var8 != 198 && var8 != 'o') {
            var11 = t(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'k') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 246) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = s(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'l') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 222) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 198) {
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

   private static Object e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = e(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_75DDD5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
