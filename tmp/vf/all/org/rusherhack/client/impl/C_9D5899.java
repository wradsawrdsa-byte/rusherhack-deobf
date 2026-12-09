package org.rusherhack.client.impl;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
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
import org.rusherhack.client.api.feature.hud.ResizeableHudElement;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.TextureGraphic;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_9D5899 extends ResizeableHudElement {
   public static final File ª;
   public int ʑ;
   private TextureGraphic Ĺ;
   public static C_9D5899 ʳ;
   public int Ͼ;
   private final EnumSetting<Enum_6A8984> ѭ;
   private static final long e = C_D10D50.a(-8650722640589023761L, 6312740537840565362L, MethodHandles.lookup().lookupClass()).a(14645278280699L);
   private static final String[] n;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final long[] q;
   private static final Integer[] r;
   private static final Map s;
   private static final Object[] v = new Object[91];
   private static final String[] w = new String[91];

   @Override
   public double getWidth() {
      long var1 = e ^ 45591649291534L;
      return (double)((float)p<"ö">(this, 8409471504652599169L, var1) / 2.0F);
   }

   static {
      long var20 = e ^ 63127672126427L;
      l();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[11];
      int var16 = 0;
      String var15 = "\u0083%#\u008e\fÆéü\u001cöh¢417u\u009cìÙñ!ò\u0082D[6 è}ý{\fªºA\u0081s\u0000äª®:Àë©¼{ëo¡\u0004£\u0007\u0003b¬0£\u0011>d7bàÉgt\u0088\u008eÌ%\u0087\u008d\u00157h\u0011\u0000k\u009e\u0084¶@é\u001en\u0096F?d\u009f\u0007¨ù@'äb\u009eèèNåIï(ìï®n}]P.l_ª¥\u0015[f\u008fø9Ëfý\u001dÎ\u0095Hú\u0088ð× /.ÔD¸6\n\u0006Á(8\u0000\u0095i\u0001ºpÆRØ\u008dra'ó©+\u0090v\u0017ß:\u008fuwt\u0015u±ÂØÔf×ë\u0091 ³\u0088_Ë-RÜ>\u0090\tÔ\u009d\u0080\u0002ô¯ô\u0003öi ä]3ª\u0093ü±².Çñá\u0094\u001aiK\u0003\u0096?ºÏaß\u0096PEAÊk.\u008f\u009dHÒ\u001fÏ\u0085ÒI<\u00adÈ.R\u0093\u009aèu¤\u0083\u009b÷Éõ\u008eOÚªÇ3D\u000bã\u008eÅ\u0090ê\u00931I-ãÃÔ_g\u0082Â-Ø\u0018Ë6\u008e?\u0014\u0006 p5&¥\u0002GÊM'Ñ<b®äM>n@\u0007Â\u0089ø\u0087\u0081èÄjß\u0005ìr¾\u0083A\u0018w*ÒÙªÎ\u0007\u0006§ÁW,\u0085Íy\u0084Tq}#\u0085,6®\"\u00adR\u0090¯\u0011j6Îí\r\\üØj©\u008b>É_\u0093\u0084h\u0010N,Ë\u00adíx{?h\u0094F¢¥´\u0082d\u0010\u0018}\u007f\u0093[\u0084Å5\u0085ÎïúÊôVp";
      int var17 = "\u0083%#\u008e\fÆéü\u001cöh¢417u\u009cìÙñ!ò\u0082D[6 è}ý{\fªºA\u0081s\u0000äª®:Àë©¼{ëo¡\u0004£\u0007\u0003b¬0£\u0011>d7bàÉgt\u0088\u008eÌ%\u0087\u008d\u00157h\u0011\u0000k\u009e\u0084¶@é\u001en\u0096F?d\u009f\u0007¨ù@'äb\u009eèèNåIï(ìï®n}]P.l_ª¥\u0015[f\u008fø9Ëfý\u001dÎ\u0095Hú\u0088ð× /.ÔD¸6\n\u0006Á(8\u0000\u0095i\u0001ºpÆRØ\u008dra'ó©+\u0090v\u0017ß:\u008fuwt\u0015u±ÂØÔf×ë\u0091 ³\u0088_Ë-RÜ>\u0090\tÔ\u009d\u0080\u0002ô¯ô\u0003öi ä]3ª\u0093ü±².Çñá\u0094\u001aiK\u0003\u0096?ºÏaß\u0096PEAÊk.\u008f\u009dHÒ\u001fÏ\u0085ÒI<\u00adÈ.R\u0093\u009aèu¤\u0083\u009b÷Éõ\u008eOÚªÇ3D\u000bã\u008eÅ\u0090ê\u00931I-ãÃÔ_g\u0082Â-Ø\u0018Ë6\u008e?\u0014\u0006 p5&¥\u0002GÊM'Ñ<b®äM>n@\u0007Â\u0089ø\u0087\u0081èÄjß\u0005ìr¾\u0083A\u0018w*ÒÙªÎ\u0007\u0006§ÁW,\u0085Íy\u0084Tq}#\u0085,6®\"\u00adR\u0090¯\u0011j6Îí\r\\üØj©\u008b>É_\u0093\u0084h\u0010N,Ë\u00adíx{?h\u0094F¢¥´\u0082d\u0010\u0018}\u007f\u0093[\u0084Å5\u0085ÎïúÊôVp"
         .length();
      char var14 = '8';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = e(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var36;
                  if ((var24 += var14) >= var17) {
                     n = var18;
                     o = new String[11];
                     s = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "N^\u008d\u0082FÉÂÓO\u0001b<Û\u0085;¤";
                     int var5 = "N^\u008d\u0082FÉÂÓO\u0001b<Û\u0085;¤".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
                           byte[] var10 = var0.doFinal(
                              new byte[]{
                                 (byte)((int)(var8 >>> 56)),
                                 (byte)((int)(var8 >>> 48)),
                                 (byte)((int)(var8 >>> 40)),
                                 (byte)((int)(var8 >>> 32)),
                                 (byte)((int)(var8 >>> 24)),
                                 (byte)((int)(var8 >>> 16)),
                                 (byte)((int)(var8 >>> 8)),
                                 (byte)((int)var8)
                              }
                           );
                           long var45 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    q = var6;
                                    r = new Integer[4];
                                    ª = p<"á">(
                                       p<"á">(
                                          p<"á">(
                                             p<"º">(172647364036430413L, var20),
                                             p<"º">(c<"f">(6865, 4849590428946559410L ^ var20), 178963469009050694L, var20),
                                             172685539877270914L,
                                             var20
                                          ),
                                          p<"º">(c<"f">(12266, 6545911082696688772L ^ var20), 179076795796339037L, var20),
                                          172685539877270914L,
                                          var20
                                       ),
                                       171603065906727404L,
                                       var20
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "t\u0085 Ç·¼\u000e¸\u008b\u008f\u0098\u0006¥\u0019)O";
                                 var5 = "t\u0085 Ç·¼\u000e¸\u008b\u008f\u0098\u0006¥\u0019)O".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var36;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label54;
                  }

                  var15 = "úÌ\u0080Ãi4\u0089+x^s\u0086Z·c HLTpæc\u00102\u0013TZA\u0005Ä\\\u0095Ò ¯¸}\u0007º\u00ad\u009bb\u0085\u001cËê%åû¸#\tÎ ]Ñqål5À\u008eÐ\u0087/\u0000ÕñOi\u0098¾\u0083\u001aG\u0019×½0\u0094ÜDz5ïz¨\u009bÀ";
                  var17 = "úÌ\u0080Ãi4\u0089+x^s\u0086Z·c HLTpæc\u00102\u0013TZA\u0005Ä\\\u0095Ò ¯¸}\u0007º\u00ad\u009bb\u0085\u001cËê%åû¸#\tÎ ]Ñqål5À\u008eÐ\u0087/\u0000ÕñOi\u0098¾\u0083\u001aG\u0019×½0\u0094ÜDz5ïz¨\u009bÀ"
                     .length();
                  var14 = 16;
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
      }
   }

   @Override
   public void renderContent(RenderContext param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_9D5899.e J
      // 03: ldc2_w 97898382712353
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -6376199286152319871
      // 0c: lload 6
      // 0e: invokedynamic º (JJ)Z bsm=org/rusherhack/client/impl/C_9D5899.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: istore 8
      // 15: aload 0
      // 16: aload 1
      // 17: astore 0
      // 18: astore 1
      // 19: aload 1
      // 1a: iload 8
      // 1c: ifeq a6
      // 1f: ldc2_w -6376372518186649103
      // 22: lload 6
      // 24: invokedynamic ö (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/graphic/TextureGraphic; bsm=org/rusherhack/client/impl/C_9D5899.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: ifnonnull a5
      // 2c: goto 3a
      // 2f: ldc2_w -6376574686611609417
      // 32: lload 6
      // 34: invokedynamic º (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_9D5899.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: ldc2_w -6369209110907316819
      // 3d: lload 6
      // 3f: invokedynamic º (JJ)Lorg/rusherhack/client/api/system/INotificationManager; bsm=org/rusherhack/client/impl/C_9D5899.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: ldc2_w -6376765476441394849
      // 47: lload 6
      // 49: invokedynamic Ï (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/impl/C_9D5899.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: ldc2_w -6369319777245544501
      // 51: lload 6
      // 53: invokedynamic á (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_6C712C; bsm=org/rusherhack/client/impl/C_9D5899.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: ldc2_w -6375887244710787851
      // 5b: lload 6
      // 5d: invokedynamic ö (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_9D5899.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: sipush 30293
      // 65: ldc2_w 5643203314856310981
      // 68: lload 6
      // 6a: lxor
      // 6b: invokedynamic f (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_9D5899.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: swap
      // 71: sipush 23403
      // 74: ldc2_w 4133033881591027193
      // 77: lload 6
      // 79: lxor
      // 7a: invokedynamic f (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_9D5899.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 84: ldc2_w -6375682968618509868
      // 87: lload 6
      // 89: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_9D5899.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: aload 1
      // 8f: ldc2_w -6376013030912053089
      // 92: lload 6
      // 94: invokedynamic á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_9D5899.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: return
      // 9a: ldc2_w -6376574686611609417
      // 9d: lload 6
      // 9f: invokedynamic º (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_9D5899.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: aload 1
      // a6: ldc2_w -6369577356390044218
      // a9: lload 6
      // ab: invokedynamic á (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/impl/C_9D5899.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: aload 1
      // b1: ldc2_w -6376372518186649103
      // b4: lload 6
      // b6: invokedynamic ö (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/graphic/TextureGraphic; bsm=org/rusherhack/client/impl/C_9D5899.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: dconst_0
      // bc: dup2
      // bd: aload 1
      // be: ldc2_w -6377041775782887085
      // c1: lload 6
      // c3: invokedynamic á (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_9D5899.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8: aload 1
      // c9: ldc2_w -6368932065456412178
      // cc: lload 6
      // ce: invokedynamic á (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_9D5899.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d3: ldc2_w -6376678550968234097
      // d6: lload 6
      // d8: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;DDDDJJ)V bsm=org/rusherhack/client/impl/C_9D5899.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dd: return
   }

   public C_9D5899() {
      long var1 = e ^ 77658452194568L;
      C_9D5899 var4 = this;
      boolean var10000 = p<"º">(915758599138497130L, var1);
      super(Notification.$(c<"f">(27616, 6981052758072561246L ^ var1)));
      boolean var3 = var10000;

      label49: {
         try {
            var4.ѭ = p<"á">(
               new EnumSetting<>(p<"º">(c<"f">(4126, 7077226526461130159L ^ var1), 912174194761028245L, var1), p<"Ï">(915850799503256595L, var1)),
               var4::Ү,
               915572281659559343L,
               var1
            );
            p<"Ç">(var4, 916076611382920496L, var1);
            if (var3) {
               return;
            }

            if (p<"á">(p<"Ï">(913176931799340365L, var1), 916014241901120884L, var1)) {
               break label49;
            }
         } catch (Throwable var10) {
            throw p<"º">(var10, 912195200085115806L, var1);
         }

         p<"á">(p<"á">(p<"Ï">(913176931799340365L, var1), 916355956950622412L, var1), 915327010187927473L, var1);

         try {
            FileOutputStream var11 = new FileOutputStream(p<"Ï">(913176931799340365L, var1));

            try {
               InputStream var5 = p<"á">(C_9D5899.class, p<"º">(c<"f">(36, 6066182847115388315L ^ var1), 914031364506433422L, var1), 916464553882670955L, var1);
               p<"á">(var11, p<"á">(var5, 915427869943628065L, var1), 914010025670900932L, var1);
            } catch (Throwable var8) {
               try {
                  p<"á">(var11, 916225177824056856L, var1);
               } catch (Throwable var7) {
                  p<"á">(var8, var7, 912475145030045123L, var1);
                  throw var8;
               }

               throw var8;
            }

            p<"á">(var11, 916225177824056856L, var1);
         } catch (IOException var9) {
            ILogger var12 = p<"á">(this, 912641548509297775L, var1);
            String var10001 = p<"º">(c<"f">(5904, 8044441784466272940L ^ var1), 912174194761028245L, var1);
            int var10004 = 3 & 5;
            Object[] var10002 = new Object[3 & 5];
            int var17 = 1;
            var17 = 3 & 4;
            boolean var10006 = true;
            var10002[var17] = var9;
            p<"á">(var12, var10001, var10002, 916311483975849844L, var1);
         }
      }

      int var10003 = 4 ^ 5;
      Setting[] var14 = new Setting[4 ^ 5];
      int var15 = 1;
      var15 = 3 >> 2;
      boolean var10005 = true;
      var14[var15] = p<"ö">(this, 912851371374916400L, var1);
      p<"á">(this, var14, 915546662286678367L, var1);
      p<"á">(this, 913291516803175676L, var1);
   }

   @Override
   public double getHeight() {
      long var1 = e ^ 60719535175908L;
      return (double)((float)p<"ö">(this, -4519952239212178660L, var1) / 2.0F);
   }

   public TextureGraphic ε() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_9D5899.e J
      // 03: ldc2_w 107839052691245
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5660755993923175821
      // 0b: lload 1
      // 0c: invokedynamic º (JJ)Z bsm=org/rusherhack/client/impl/C_9D5899.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: ldc2_w 5660648595210440957
      // 16: lload 1
      // 17: invokedynamic ö (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/graphic/TextureGraphic; bsm=org/rusherhack/client/impl/C_9D5899.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c: iload 3
      // 1d: ifeq 51
      // 20: ifnonnull 47
      // 23: goto 30
      // 26: ldc2_w 5660426626991292859
      // 29: lload 1
      // 2a: invokedynamic º (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_9D5899.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: aload 0
      // 31: ldc2_w 5659209982486714073
      // 34: lload 1
      // 35: invokedynamic á (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_9D5899.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: goto 47
      // 3d: ldc2_w 5660426626991292859
      // 40: lload 1
      // 41: invokedynamic º (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_9D5899.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: aload 0
      // 48: ldc2_w 5660648595210440957
      // 4b: lload 1
      // 4c: invokedynamic ö (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/graphic/TextureGraphic; bsm=org/rusherhack/client/impl/C_9D5899.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: areturn
   }

   public void Ү() {
      long var1 = e ^ 33296071873139L;
      boolean var3 = p<"º">(-6065935514613014317L, var1);
      C_9D5899 var5 = this;

      try {
         C_9D5899 var16 = var5;

         TextureGraphic var20;
         label59: {
            label58: {
               label65: {
                  try {
                     switch (p<"á">((Enum_6A8984)p<"á">(p<"ö">(var16, -6066276588662942645L, var1), -6068265973058311695L, var1), -6065816706272834567L, var1)) {
                        case 0:
                           break label58;
                        case 1:
                           break label65;
                        case 2:
                           break;
                        default:
                           throw new MatchException(null, null);
                     }
                  } catch (Throwable var10) {
                     throw p<"º">(var10, -6065332360392579867L, var1);
                  }

                  while (false) {
                  }

                  BufferedImage var6 = p<"º">(p<"Ï">(-6064350345079377354L, var1), -6064411906015561136L, var1);
                  FileInputStream var7 = new FileInputStream(p<"Ï">(-6064350345079377354L, var1));

                  try {
                     var12 = new TextureGraphic(
                        new ByteArrayInputStream(p<"á">(var7, -6065001643574899706L, var1)),
                        p<"á">(var6, -6066164277710732731L, var1),
                        p<"á">(var6, -6065726073419487042L, var1)
                     );
                  } catch (Throwable var9) {
                     label35: {
                        try {
                           p<"á">(var7, -6064525916524360026L, var1);
                        } catch (Throwable var8) {
                           var17 = var8;
                           break label35;
                        }

                        var17 = var9;
                        if (var3) {
                           throw var9;
                        }
                     }

                     Throwable var15 = var17;
                     p<"á">(var9, var15, -6065614609621046600L, var1);
                     throw var9;
                  }

                  var16 = var5;
                  var20 = var12;
                  p<"á">(var7, -6064525916524360026L, var1);
                  break label59;
               }

               String var21 = p<"º">(c<"f">(21659, 1827648445637760595L ^ var1), -6065247597419825682L, var1);
               int var23 = d<"f">(2522, 3585762881966114955L ^ var1);
               boolean var10005 = true;
               int var27 = d<"f">(24677, 8842859478399181111L ^ var1);
               boolean var30 = true;
               TextureGraphic var13 = new TextureGraphic(var21, var23, var27);
               var16 = var5;
               var20 = var13;
               break label59;
            }

            String var22 = p<"º">(c<"f">(23229, 1500104210515925116L ^ var1), -6065202697881710347L, var1);
            int var24 = d<"f">(22627, 8016521982938569008L ^ var1);
            boolean var29 = true;
            int var28 = d<"f">(32590, 31715939992469022L ^ var1);
            boolean var31 = true;
            TextureGraphic var14 = new TextureGraphic(var22, var24, var28);
            var16 = var5;
            var20 = var14;
         }

         p<"¥">(var16, var20, -6066113696530041437L, var1);
         p<"¥">(var5, p<"á">(p<"ö">(var5, -6066113696530041437L, var1), -6066653459663804244L, var1), -6068240990646263556L, var1);
         p<"¥">(var5, p<"á">(p<"ö">(var5, -6066113696530041437L, var1), -6066293642608414837L, var1), -6065559163443037813L, var1);
      } catch (IOException | NullPointerException var11) {
         ILogger var10000 = p<"á">(this, -6066064688140707052L, var1);
         String var10001 = p<"º">(c<"f">(16125, 6056393289401793598L ^ var1), -6065202697881710347L, var1);
         int var10004 = 3 & 5;
         Object[] var10002 = new Object[3 & 5];
         int var25 = 1;
         var25 = 3 ^ 3;
         boolean var10006 = true;
         var10002[var25] = var11;
         p<"á">(var10000, var10001, var10002, -6064493785624614770L, var1);
         int var19 = 2 & 5;
         p<"¥">(this, null, -6066113696530041437L, var1);
         boolean var10003 = true;
         p<"á">(this, (boolean)var19, -6064224290137335738L, var1);
      }
   }

   private static Throwable b(Throwable var0) {
      return var0;
   }

   private static String e(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26880;
      if (o[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])p.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_9D5899", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = n[var5].getBytes("ISO-8859-1");
         o[var5] = e(((Cipher)var4[0]).doFinal(var9));
      }

      return o[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_9D5899" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10897;
      if (r[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)((int)(var1 >>> 56)),
            (byte)((int)(var1 >>> 48)),
            (byte)((int)(var1 >>> 40)),
            (byte)((int)(var1 >>> 32)),
            (byte)((int)(var1 >>> 24)),
            (byte)((int)(var1 >>> 16)),
            (byte)((int)(var1 >>> 8)),
            (byte)((int)var1)
         };
         long var5 = q[var3];
         byte[] var7 = new byte[]{
            (byte)((int)(var5 >>> 56)),
            (byte)((int)(var5 >>> 48)),
            (byte)((int)(var5 >>> 40)),
            (byte)((int)(var5 >>> 32)),
            (byte)((int)(var5 >>> 24)),
            (byte)((int)(var5 >>> 16)),
            (byte)((int)(var5 >>> 8)),
            (byte)((int)var5)
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])s.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               s.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_9D5899", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         r[var3] = var15;
      }

      return r[var3];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_9D5899" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int S(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (w[var4] != null) {
         return var4;
      } else {
         Object var5 = v[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 14;
               case 1 -> 46;
               case 2 -> 18;
               case 3 -> 59;
               case 4 -> 17;
               case 5 -> 61;
               case 6 -> 9;
               case 7 -> 38;
               case 8 -> 10;
               case 9 -> 13;
               case 10 -> 15;
               case 11 -> 11;
               case 12 -> 16;
               case 13 -> 26;
               case 14 -> 54;
               case 15 -> 34;
               case 16 -> 32;
               case 17 -> 35;
               case 18 -> 48;
               case 19 -> 37;
               case 20 -> 39;
               case 21 -> 3;
               case 22 -> 2;
               case 23 -> 28;
               case 24 -> 0;
               case 25 -> 12;
               case 26 -> 44;
               case 27 -> 62;
               case 28 -> 60;
               case 29 -> 1;
               case 30 -> 29;
               case 31 -> 7;
               case 32 -> 63;
               case 33 -> 27;
               case 34 -> 24;
               case 35 -> 23;
               case 36 -> 55;
               case 37 -> 43;
               case 38 -> 51;
               case 39 -> 4;
               case 40 -> 52;
               case 41 -> 47;
               case 42 -> 53;
               case 43 -> 45;
               case 44 -> 8;
               case 45 -> 40;
               case 46 -> 6;
               case 47 -> 57;
               case 48 -> 31;
               case 49 -> 20;
               case 50 -> 5;
               case 51 -> 56;
               case 52 -> 50;
               case 53 -> 19;
               case 54 -> 30;
               case 55 -> 33;
               case 56 -> 22;
               case 57 -> 49;
               case 58 -> 41;
               case 59 -> 42;
               case 60 -> 36;
               case 61 -> 25;
               case 62 -> 58;
               default -> 21;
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

            w[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void l() {
      v[0] = "\u0000\bk\u000ffW\u001c\u0012iS|C\f\u0011\"BxK\n\u0014x\u000f}O\u001f\u0016\"ǔ";
      v[1] = "H\u0001TtQ`T\u001bV(KtD\u0018\u001d9LgB]@?WaN\u001dTtf{R\u001e`?WaN\u001dT";
      v[2] = "GSA%TbB\u001cq-\u0016n";
      v[3] = boolean.class;
      w[3] = "java/lang/Boolean";
      v[4] = void.class;
      w[4] = "java/lang/Void";
      v[5] = "\u0002\u0005Il\fr\u001e\u001fK0\u0016f\u000e\u001c\u0000!\u0012n\b\u0019Zl\u0017j\u001d\u001b\u0000Ō";
      v[6] = "\u0019N\u001aEds\u0005T\u0018\u0019~g\u0015WS\bzo\u0013R\tE\u007fk\u0006PSɟ";
      v[7] = "n ]~Imkomv\u000baK4_o\u0012pW5Yz\u0006i";
      v[8] = "\")";
      v[9] = "7-\u001c\u0016u 2b#\u0019+<)\u001f\u001e\u0005>(0";
      v[10] = ":a";
      v[11] = "A#<LY^]9>\u0010CJM:u\u0001DYK\u007f5\r_BH88\u0003_BA?u\u0016R[K\u007f\u0015\r_BH88\u0003_BA?";
      v[12] = "7V:u\u0000W<Y+:}O/^\"s";
      v[13] = "~+{,8\u000eb1yp\"\u001ar22a%\ttwzg+\u000fd+y,\u0003=t8hw8\u001eR6rd#\u001cd+}`&\u001e";
      v[14] = "\u00183]&2*1\nA<0v+\u001eQ?{g,\rWz&a7\u000b[:2*\u0010\u001aF <j$D";
      v[15] = "L\u001dL>}4P\u0007Nbg @\u0004\u0005sc(F\u0001_>n1JAMun5V\u001dN>g4GAcek\u0004O\nFua5";
      v[16] = "IK=1@pUQ?mZdERt|]wC\u00176pUbOW=1{II^=z@";
      v[17] = "}/\u0015}>hv \u00042Bqy \u0002~|a";
      v[18] = "c\u0010\u001e\b{E\u007f\n\u001cTaQo\tWEfBiL\u0015InWe\f\u001e\b@|c\u0005";
      v[19] = "@[bp/L5{i\u007f>\u0003Tubt:Y ";
      v[20] = "$\u0018$U\u000b{/\u00175\u001aq\u007f<\u0016%UG{+";
      v[21] = "J%ph\u001erA*a'srA7u";
      v[22] = "+\\H$7\u00127FJx-\u0006'E\u0001i*\u0015!\u0000J| \t0\u0000\\\u007f'\u0014'\\Fh I\u0017[My&\u0015-LJx\u0007\u00067K";
      v[23] = "\u0010V\u0016J2\u0005\fL\u0014\u0016(\u0011\u001cO_\u0007,\u0019\u001aJ\u0005J!\u0000\u0016\n#\u00113\u0018\u001aV9\u0005#\u001b>t8";
      v[24] = " U:b'e#[be`g/\u001a\u001cb}c";
      v[25] = int.class;
      w[25] = "java/lang/Integer";
      v[26] = "|{}2N_\u007fwj4S\u0018y4B>W\u0016sSD";
      v[27] = "C\u001265\u00041^\u0007n=G1N\u0016n\u0016_6O\u001621N\u0019D\u0012'1";
      v[28] = "\u0000\u000e n41u.+a%~\u0014  j!$`";
      v[29] = "0CS\u0016i!,YQJs5<Z\u001a[t&:\u001fG]o 6_S\u0016H1+E]V|";
      v[30] = "\u0000As+Rp\u000bNbd3~\u0000Ef>";
      v[31] = "p%>y<yl?<%&m|<w4\"ez9-y/|vy+2 hz%w0<mo?04`M}$-%/ok\u0010+6>dv4";
      v[32] = "~\u001fhi*ob\u0005j50{r\u0006!$4st\u0003{i9jxC}\"6~t\u001f! *{a\u0005f$vNt\u0015{2*\u007fV\u001fn70sr";
      v[33] = "$\u0015rJ\u0007G!ZBBEK\u0007\u001at^]}:\u0006aJD";
      v[34] = "Tz";
      v[35] = "\"Mopy\u0012>Wm,c\u0006.T&=g\u000e(Q|pj\u0017$\u0011z;e\u0003(M&\u0017Y\u0002#[m,j\u0005!Z:\u001a";
      v[36] = "1Z\u0005\u0012@\u0013-@\u0007NZ\u0007=CL_^\u000f;F\u0016\u0012S\u00167\u0006\u0010Y\\\u0002;ZLu`\u00030L\u0007NW\u0014ll";
      v[37] = "Oax\u0006dVS{zZ~BCx1KzJE}k\u0006wSI=lQeWE~1aXLTzyAuBTzpF[BNrxMd";
      v[38] = "\u00043}cmQ\u0018)\u007f?wE\b*4.sM\u000e/ncр";
      v[39] = "i.\bpDCu4\n,^We7A=Z_c2\u001bp_[v0AҦ";
      v[40] = double.class;
      w[40] = "java/lang/Double";
      v[41] = "<Yq>u\t Csbo\u001d0@8sk\u00156Eb>f\f:\u0005dui\u00186Y8wu\u001d#C\u007fs)5\u0014Yw`o\u00150";
      v[42] = "51!\\emhm'\n]p?!F_;s?'qH]g61&\n!z0;g2";
      v[43] = "Ct#~\u001ea\u001a~9pf=\u0019}8k\u001dX@{(p\r;\u001cm4+f";
      v[44] = "^\\\u0005q\tB@\u0006\u0013\u001a˭,XH\u0012p\u0010PCSSs";
      v[45] = "\u0019 \u0000i\u0001b\u001fcKelt\u0017`.<\bf\u0017\u001c\u0013%T'\u0018~\u001c%\u0003iz";
      v[46] = "TIL\u000bo\u0002N\u001fIA\rÌ-]\u0013\u0010}FWK\u001fLk8";
      v[47] = "6\"fws\tlx%7\n\u00051\\:+gyow! r@6};.\n";
      v[48] = "K'\u0004\u0007eA\\h\u0019@\\JIf;Y DJ{\u0016W DC|8W:LKw\u0007>$]M\u007fG\u0007=IMw}";
      v[49] = "+\\#ulGbJ-b\u0012Ȩ\u0010\t7asSsU!}(8";
      v[50] = "pIJkeRyJ\u001c)[\\yMr27Ot1M#!YpMV8`Z\u0014";
      v[51] = "I-\r2}5\u0016>T6\u0010M2\u0003p_,hO!Zcs{\u0016%";
      v[52] = "M~$\u000fw\u0002S$2de\u0001WZ$\u0005e\fW\u001a2TqVD%7_`\u0001+";
      v[53] = "S\u0010@r\u001eT\u000f\u0000\b=g\u001e\u0000\u0010\u0016\u000b\u0003\u0000'\b\u0006/\u001cd\u000b\u0007J/\u001a\u001cP\u0007\u0016;g";
      v[54] = "N*\u0001\u0007e|\r\u007f\u0001\u0018\u00189\u0012}\u001e\u001dd.\u0005I\u0012\u001ad\"\u0019}\u0004fq*\u0004\"\u0001\u000b'\u007f\u000f\"\u007f]q \u001e~\u000f\u0003e.\u0006\u0012";
      v[55] = "S\u000e}\u001a;\r\r^!SP\u0003\fx\u007f\u000b6\u000b\u00073t\u000b`ZUCu\u000b3\u0005j\n\"\u0000(\u000f\u0003Tr\\ad";
      v[56] = "!-+*q\u0012&f,3\u001b\u001cxp7<\u001bLut-=k\u0012az5Q";
      v[57] = "\u0002Kly$\u001aT\bq!\u001a_\u0000C{B*N\u0012E|!+NQE\u001d xL\fAm=aY\u001b9&+yA\u0005Ix?wYi";
      v[58] = "TQ^#Yw\r[D-!!\u0000H|%[#\u000bHj-E#m\rA6N6TTK,@N";
      v[59] = "\rxV\u0012Y\u000b\u001eg\u0002\u001b+Y\rxhNPQ\u001d~YNbM;xHNBS`4\\XWW\u00035\\\u001bW6^m\b\u0013R\u0006\u0002}@\\+";
      v[60] = "_&\u00009OyHi\u001d~vr]g2g\u0010sQt!i\n}0{I=Nd@!\u0013~\u000e\u001d";
      v[61] = "u-CZ\fw,'YTt#<)BI\u000fNv\"HT\u001f-*4T\u000ft";
      v[62] = "MS'\u0003\u0011<S\t1h˗RMS'\u0003\u0011<S\t1";
      v[63] = "8\u00124\u0001--bHwAT'5Yn]*0X\u0012gB(<;\u0013g\u0001(]8\u00124\u0001--bHwAT";
      v[64] = "h!v=jsv{`Vxpr\u001az:k}\u000e>+--r1; <z\u001d";
      v[65] = "P5\u0003/\u00001QdXqk>_x\u007f \n>Rx?-\u001b+X`C6\u0000j[\u0004";
      v[66] = "pVn\u0000\u001evn\fxkΕ\u0018vBy\u0001\u0007dmY8\u0002";
      v[67] = "]c]\n1%M4D\u0018Q0\\eb\u0018)!JdB\u001e<50dS\u0001>9Lt\u0004\u0018,Y\u000b`Z\u0004=)UtT\u001cQ";
      v[68] = "7d(\u001cNt-2-V,ΆNs~^V,ti([\u001c";
      v[69] = "I\u0005%:\u0010\u001bT\u0003/{(\u000bK\b6OR\u000eI\u0001(kr\nZ\u001d fG\u0003\\a59V\u0018\b\u000e4xS\u001f1\u001ay{\u0012\b\u000e\u001frjEgJQ2:GXOZ#m(\u001c\u0001\u001aso\u0017\u0019\n\u000b$\u0000SWJ[&?V\\[\fI;A\u0004P\r9eU\nHa";
      v[70] = "nmG=b\u001c|)\u0013,\u0001]\u0000&D-}\u0010c'Dn}q0xQ*`\u00121x\u0012*\u0001";
      v[71] = "\u001aP]\u000e\u0001\u001b\u0004\nKe\u0016u\u0011^T\n\u001c\t\u0001\tM\u0018|\u0018\u0016P_\u0005\u0000\bAIMe";
      v[72] = "yf|\u0015\u001a\u001fg<j~Ђq&?s\u0006\f\u0018xo/O";
      v[73] = "[7UK^@R4\u0003\t`NR3r\u001e\u0001N_32\u0013\u0010[U+N\b\u000b\u001aVO";
      v[74] = "\u001d+Y\u0019xT\u0003qOrĴ:\u001e\"EK;X\u001d!H\u0010";
      v[75] = "%k\u001e:#\u001c$:EdH\u0013*&}9$\u0000'ZB(2\u0016#&Y3s\u0015G";
      v[76] = "\rCz\u0013\u001e\u0014DUt\u0004`ս6\u0016n\u0007\u0001\u0000UJx\u001bZk";
      v[77] = "A\u0001\u001f\u001fWwD\u0016\u001c\u001b-}E\u0005$\u0011B}E\u0003`\u001cF)Y\u0001\u000b\b_cAy";
      v[78] = "\f\u0013t5l0S\u0000-1\u0001kJ\u001e/>hh0\u0012>\"khL\t%ch\f";
      v[79] = "wwtWv\br`wS\f\u0011y`dZam%fh_`\u001d{rfG\f";
      v[80] = "tG6X\t+\u007fE<P01vI|P0a{MfQ@?oC~=";
      v[81] = "(mv\\_:>a*J!ĻR:yW]!1;y\u0014]";
      v[82] = "\u0007eet\u001f2\u000bngzd)\u000bnm\u0006]6\u001chy?\u0004<\u0006f\u0001dUo\u0004lae\u00044Z\u0007";
      v[83] = " b~sc)v!c+]~1jh2]#%ks)>\"%(sH?q'uw8\"h2b\u000fs4p*|\u007f- ~2\u0010";
      v[84] = "^Z\"\n^\u0005GN\"\u0002dQ\\X,\u0015d\fHY7\u000e\u0007\rH\u001a7o_UEC'\u001f\u0001AK[K";
      v[85] = "`\u000b\u0003+r.~Q\u0015@\u00ad@?\n\u0014/wyf\u0000\u000e!";
      v[86] = "\u001cIJ\u0001\u0004`\u0002\u0013\\jӟ\u000eADD\u000b\u0015~\u001fPJ\u0013y";
      v[87] = "\u001d\u0015jr \u0002\u0018\u0002ivZ\u001c\u0019\u0011I|5\b\u0010\u0000y\u001b`\r\u0005\f~x<\u001b\u0019W\u0015 3\u0004\u0015\u0001e~'\n\rm";
      v[88] = "\u000f\"V\u0018X:\biQ\u00012 HyM\u000e29L(\\\u001eJbLtHc\t6Qy]\u0013W\"_a1";
      v[89] = "j@\u0016\u0016E\u00026SJ\t~\u0013U\tD\t\u0002^6\bDJ\u0002?eWQ\u000e\u001f\\dW\u0012\u000e~";
      v[90] = "E\u0010)\"xGN\u0012#*ALN\u0010t\u000e%Ri\bd*:6E\u0007(*<N\u001e\u0007t>A";
   }

   private static Class T(long var0, long var2) {
      Class var5 = null;
      int var4 = S(var0, var2);
      Object var6 = v[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(w[var4]);
            v[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field w(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field x(Class var0, String var1, Class var2) {
      Field var3 = w(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = x(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field U(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = v[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = w[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = T(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = w(var12, var10, var11);
            if (var13 != null) {
               v[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = x(var14[var15], var10, var11);
                  if (var13 != null) {
                     v[var4] = var13;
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
               var12 = T(2124305648863667L, 0L);
            }
         }
      }
   }

   private static Method w(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method x(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = w(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = x(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method V(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = v[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = w[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = T(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = w(var23, var10, var15, var13, var14);
            if (var26 != null) {
               v[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = T(2124305648863667L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = x(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     v[var4] = var19;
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
               var23 = T(2124305648863667L, 0L);
            }
         }
      }
   }

   private static MethodHandle l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 246 && var8 != 165 && var8 != 207 && var8 != 199) {
            var11 = V(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 225) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 186) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = U(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 246) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 165) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 207) {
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

   private static Object l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = l(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite p(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("l".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_9D5899" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
