package org.rusherhack.client.impl.render;

import java.io.File;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.local.LocalAccess;

public final class C_38AFA6 {
   private static final HashMap<String, C_89BE2A> α;
   private static boolean Ώ;
   private static final HashMap<String, C_A72508> ҽ;
   private static final long a = C_D10D50.a(-5809068996334938658L, -1514468010751142823L, MethodHandles.lookup().lookupClass()).a(27527909862013L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[96];
   private static final String[] f = new String[96];

   public static C_A72508 ζ(String var0) {
      long var1 = a ^ 116987241882839L;
      return (C_A72508)b<"æ">(b<"L">(-4392746014615273974L, var1), b<"æ">(var0, -4390077811345948359L, var1), -4391968981766097359L, var1);
   }

   public static Iterable<C_A72508> Ą() {
      long var0 = a ^ 94401604342175L;
      return b<"æ">(b<"L">(-702021150649169086L, var0), -694472597398726392L, var0);
   }

   static {
      long var9 = a ^ 125303120172407L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[35];
      int var5 = 0;
      String var4 = "\u0001Âç\u000bv8C\u0010\u0097UäØU±µ\u008d\u0010\u0089ªÌk¾¬j&õln\u0017L¿)}\u0010<Õcl\u009a\u009d4Ywø!®ç%0Ñ\u0010~çK\b!\u0099¬·°ó\u0011öuÄ¤Å(â§=Kú\u0018\u0006°\\\u0085å`3»È¬*ùøFþR\u000f?O\u0092Å´2m\u0083!:ké\u001b/\u009bëå :VZ).\u008añúÁ¨½[Ç¾\u001bç'Cp*v:\u0089IØQÅ\u0017Qª?Ë\u0010´\u0014|\u0014Ó\u0010·&óTëíB²_Û0\u0093;\u0092·\u0012\u0006¡\u0094£¾2\u007fç\u0000\u008bÅT\u0016\u0007\"\u0003ì1_,\u009fU\u0002öo\u0014³'Ì\u001f\u000fÛ>\u0094\u0082±¯D\t\u008f\"õ[0yÌ\"`p\u0083¾ñj|2P´\u0013\u0001\u008a\nµ|\u001dpM\u0083~\u0083Ä:\u0019I\u009d=I\u0006©\r\n\u009b\u0091õfó\u0092Ö\u008bôeçX(r\\IÄ§\t×\u0088\b)Í\u009f«R)Ú\u0099\u0011\u0095`|`-X¾>\u0082Ì\u0010\u0015ÒhúM\u0013/^ÝÖ \u0010u¥ð\u0093õÝ\u0012½Êk*\u001a«waµ\u0010£q\u009cÙø\u0096g¶\u0016\u0088üC#\u0002Ú§\u0010Ns¼cêäÇ¬i\u009e»\u0085äý0æ \u009c \u0006¡ý§ÊÉçC^¬¼»\u0011~ \u009a÷ëZ+g`QG\u000e\u0010{\u0014H7\u0010\u0098\u001fÕ¥pÑäÛ\u0015#\u0087É°Ï\u000f\u001d\u0018Â\"b<¡\u007f\u000eI\u0085\u0096CÇÊ(¤(\u00adËoÈ\u000fi÷\"\u0010(\u0095S¢\u007f\u0091òýy\u0018Òý\u008f\u0016\u0086Í\u0010\u0091¤]0\u0090\u0089\u0096sþí×ß\u001f²\u001a\u0089\u0010ê\u001ci¢T\u001e2¬Ù¦øV\b³\u0001O\u0010Ujp²y\u0013\u0095\u001cª\\\b\"IÄ\u0083\u0086\u0010½\u001ehAké\u0011ã\u0092ä\n\u001bå\u008eë\u0001\u0010)\u001c\u0006H°u¼\u0003\u0005Gék¶ àÁ\u0018eH\u0098ÍePÝ\u0094²ö¢}¶*sü½DbÀDy¸\u0084\u0010\u0010\u008ch\u009b\u009eøzúÀ³¾¸ÿïV\u0096\u0010Ç\u0002Q³»m\u0080\u0017¯·\u000eÒ\u00adÄ'\t !6¿_½\u008d7B\ruWßÂ¼u\u009c<ÊØ ÇFF¨ Ïo\u0006iê¸§\u0018\u0002\"LÏ\u0006Ã\u0098%ø®}è\u0092¶\u009a\u009d\u0014\u0086\"ö\t\u0091]}\u0018x\u008bX-ÌÔµ%6fÈ\u0018{W|?,t\u008d2-n%s\u0010ú#ê§Øþ\u0019ØÃ\u00986²Q\b\u008c\u0090(yéÇ\u0093é¦\u0083\u007fpî\u0019\u0082Üøí*\u0007*\u009cK\rô²º-Pãm,\u0005oö% ,tx\u001eÒ}\u0010{³g\u0094\u0001Ic\u00adK*\u000büó¬ì\u0085\u0010 \u0011÷\u0004¦ê\u000748\u009e½A8\u0007 Ê(øp\u0007ìþ\u0011\u007fï5\u0095Ïyw\u009eÿ\u001f\tÀL¾\u0006É:Â\u0017Nh\u000e \u0016\u0004CN·´o_\u0093v|";
      int var6 = "\u0001Âç\u000bv8C\u0010\u0097UäØU±µ\u008d\u0010\u0089ªÌk¾¬j&õln\u0017L¿)}\u0010<Õcl\u009a\u009d4Ywø!®ç%0Ñ\u0010~çK\b!\u0099¬·°ó\u0011öuÄ¤Å(â§=Kú\u0018\u0006°\\\u0085å`3»È¬*ùøFþR\u000f?O\u0092Å´2m\u0083!:ké\u001b/\u009bëå :VZ).\u008añúÁ¨½[Ç¾\u001bç'Cp*v:\u0089IØQÅ\u0017Qª?Ë\u0010´\u0014|\u0014Ó\u0010·&óTëíB²_Û0\u0093;\u0092·\u0012\u0006¡\u0094£¾2\u007fç\u0000\u008bÅT\u0016\u0007\"\u0003ì1_,\u009fU\u0002öo\u0014³'Ì\u001f\u000fÛ>\u0094\u0082±¯D\t\u008f\"õ[0yÌ\"`p\u0083¾ñj|2P´\u0013\u0001\u008a\nµ|\u001dpM\u0083~\u0083Ä:\u0019I\u009d=I\u0006©\r\n\u009b\u0091õfó\u0092Ö\u008bôeçX(r\\IÄ§\t×\u0088\b)Í\u009f«R)Ú\u0099\u0011\u0095`|`-X¾>\u0082Ì\u0010\u0015ÒhúM\u0013/^ÝÖ \u0010u¥ð\u0093õÝ\u0012½Êk*\u001a«waµ\u0010£q\u009cÙø\u0096g¶\u0016\u0088üC#\u0002Ú§\u0010Ns¼cêäÇ¬i\u009e»\u0085äý0æ \u009c \u0006¡ý§ÊÉçC^¬¼»\u0011~ \u009a÷ëZ+g`QG\u000e\u0010{\u0014H7\u0010\u0098\u001fÕ¥pÑäÛ\u0015#\u0087É°Ï\u000f\u001d\u0018Â\"b<¡\u007f\u000eI\u0085\u0096CÇÊ(¤(\u00adËoÈ\u000fi÷\"\u0010(\u0095S¢\u007f\u0091òýy\u0018Òý\u008f\u0016\u0086Í\u0010\u0091¤]0\u0090\u0089\u0096sþí×ß\u001f²\u001a\u0089\u0010ê\u001ci¢T\u001e2¬Ù¦øV\b³\u0001O\u0010Ujp²y\u0013\u0095\u001cª\\\b\"IÄ\u0083\u0086\u0010½\u001ehAké\u0011ã\u0092ä\n\u001bå\u008eë\u0001\u0010)\u001c\u0006H°u¼\u0003\u0005Gék¶ àÁ\u0018eH\u0098ÍePÝ\u0094²ö¢}¶*sü½DbÀDy¸\u0084\u0010\u0010\u008ch\u009b\u009eøzúÀ³¾¸ÿïV\u0096\u0010Ç\u0002Q³»m\u0080\u0017¯·\u000eÒ\u00adÄ'\t !6¿_½\u008d7B\ruWßÂ¼u\u009c<ÊØ ÇFF¨ Ïo\u0006iê¸§\u0018\u0002\"LÏ\u0006Ã\u0098%ø®}è\u0092¶\u009a\u009d\u0014\u0086\"ö\t\u0091]}\u0018x\u008bX-ÌÔµ%6fÈ\u0018{W|?,t\u008d2-n%s\u0010ú#ê§Øþ\u0019ØÃ\u00986²Q\b\u008c\u0090(yéÇ\u0093é¦\u0083\u007fpî\u0019\u0082Üøí*\u0007*\u009cK\rô²º-Pãm,\u0005oö% ,tx\u001eÒ}\u0010{³g\u0094\u0001Ic\u00adK*\u000büó¬ì\u0085\u0010 \u0011÷\u0004¦ê\u000748\u009e½A8\u0007 Ê(øp\u0007ìþ\u0011\u007fï5\u0095Ïyw\u009eÿ\u001f\tÀL¾\u0006É:Â\u0017Nh\u000e \u0016\u0004CN·´o_\u0093v|"
         .length();
      char var3 = 16;
      int var22 = -1;

      label67:
      while (true) {
         String var23 = var4.substring(++var22, var22 + var3);
         short var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var23.getBytes("ISO-8859-1"));
            String var38 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var38;
                  if ((var22 += var3) >= var6) {
                     b = var7;
                     c = new String[35];
                     α = new HashMap<>();
                     ҽ = new HashMap<>();
                     int var25 = 3 ^ 3;
                     boolean var41 = true;
                     b<"ì">((boolean)var25, -5573146362857461952L, var9);
                     short var26 = 27846;
                     long var33 = 8721394847299640635L ^ var9;
                     String var27 = b<"Ý">("Verdana", -5570843471705430602L, var9);
                     var10001 = 2738;
                     long var42 = 1534985312500317053L ^ var9;
                     List var11 = b<"Ý">(var27, b<"Ý">("JetBrainsMono-Medium", -5569590531338363482L, var9), -5570581676114787316L, var9);
                     File var43 = b<"L">(-5568862760825837517L, var9);
                     short var47 = 31896;
                     long var10004 = 6521788436686933370L ^ var9;
                     File var12;
                     b<"æ">(var12 = new File(var43, b<"Ý">("fonts", -5570843471705430602L, var9)), -5573099278881281241L, var9);
                     Iterator var13 = b<"æ">(var11, -5571330075759415417L, var9);

                     while (b<"æ">(var13, -5568732544196745794L, var9)) {
                        String var14 = (String)b<"æ">(var13, -5570484547770649125L, var9);
                        short var50 = 2432;
                        long var10005 = 7974860771555244136L ^ var9;
                        File var15 = new File(var12, var14 + ".ttf");

                        try {
                           short var46 = 14162;
                           long var48 = 9216470665393030840L ^ var9;
                           short var49 = 16861;
                           var10004 = 8814509323106562083L ^ var9;
                           InputStream var16 = b<"æ">(C_38AFA6.class, "/rusherhack/fonts/" + var14 + ".ttf", -5571795227003244078L, var9);

                           try {
                              b<"Ý">(var15, var16, -5569474886588887605L, var9);
                           } catch (Throwable var19) {
                              label47: {
                                 label46:
                                 if (var16 != null) {
                                    try {
                                       b<"æ">(var16, -5572009312285731912L, var9);
                                    } catch (Throwable var18) {
                                       b<"æ">(var19, var18, -5569836834558988303L, var9);
                                       break label46;
                                    }

                                    var29 = var19;
                                    break label47;
                                 }

                                 var29 = var19;
                              }

                              throw var29;
                           }

                           if (var16 != null) {
                              b<"æ">(var16, -5572009312285731912L, var9);
                           }
                        } catch (Throwable var20) {
                           Logger var28 = b<"L">(-5570890174746749941L, var9);
                           var10001 = 6595;
                           long var44 = 941228420015908901L ^ var9;
                           String var36 = b<"Ý">("Failed to load bundled font: ", -5569590531338363482L, var9);
                           int var51 = 3 & 5;
                           Object[] var45 = new Object[3 & 5];
                           boolean var52 = true;
                           int var53 = 3 >> 2;
                           boolean var10006 = true;
                           var45[var53] = var14;
                           b<"æ">(var28, var36, var45, -5571670900111764721L, var9);
                        }
                     }

                     return;
                  }

                  var3 = var4.charAt(var22);
                  break;
               default:
                  var7[var5++] = var38;
                  if ((var22 += var3) < var6) {
                     var3 = var4.charAt(var22);
                     continue label67;
                  }

                  var4 = "xâj\u0014TâÄ³í\u001b\u0082ù¡\u0097;Ô\u009c!\u008b2\u009bOh\u008bI·²Nw¼<M\u0010\u0094ÞÒ\u009bÄý\"t\u009d¤x\\ g\u001b\u0011";
                  var6 = "xâj\u0014TâÄ³í\u001b\u0082ù¡\u0097;Ô\u009c!\u008b2\u009bOh\u008bI·²Nw¼<M\u0010\u0094ÞÒ\u009bÄý\"t\u009d¤x\\ g\u001b\u0011".length();
                  var3 = ' ';
                  var22 = -1;
            }

            var23 = var4.substring(++var22, var22 + var3);
            var10001 = 0;
         }
      }
   }

   public static C_89BE2A Ĉ(String var0) {
      long var1 = a ^ 48863895001200L;
      return (C_89BE2A)b<"æ">(b<"L">(-4634088684219093222L, var1), b<"æ">(var0, -4633067764519338594L, var1), -4635381129046111594L, var1);
   }

   public static void ε() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/render/C_38AFA6.a J
      // 003: ldc2_w 108360775542471
      // 006: lxor
      // 007: lstore 0
      // 008: ldc2_w -9150965055590667049
      // 00b: lload 0
      // 00c: invokedynamic Ý (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 2
      // 012: ldc2_w -9144515531147979536
      // 015: lload 0
      // 016: invokedynamic L (JJ)Z bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: ifeq 029
      // 01e: return
      // 01f: ldc2_w -9142877948744679848
      // 022: lload 0
      // 023: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: athrow
      // 029: ldc2_w -9149302232084868691
      // 02c: lload 0
      // 02d: invokedynamic L (JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: ldc2_w -9142807477926747775
      // 035: lload 0
      // 036: invokedynamic æ (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: ldc2_w -9144035480400970726
      // 03e: lload 0
      // 03f: invokedynamic L (JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: ldc2_w -9142807477926747775
      // 047: lload 0
      // 048: invokedynamic æ (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: ldc2_w -9151158395591855463
      // 050: lload 0
      // 051: invokedynamic Ý (JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: ldc2_w -9142663847690642377
      // 059: lload 0
      // 05a: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: astore 3
      // 060: aload 3
      // 061: ldc2_w -9149079983002364402
      // 064: lload 0
      // 065: invokedynamic æ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: ifeq 211
      // 06d: aload 3
      // 06e: ldc2_w -9150827726030190997
      // 071: lload 0
      // 072: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: checkcast java/nio/file/Path
      // 07a: astore 4
      // 07c: aload 4
      // 07e: bipush 5
      // 07f: bipush 3
      // 080: ishr
      // 081: bipush 1
      // 082: dup
      // 083: pop2
      // 084: anewarray 184
      // 087: bipush 1
      // 088: dup
      // 089: pop2
      // 08a: ldc2_w -9149561047831009386
      // 08d: lload 0
      // 08e: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: aload 2
      // 094: ifnull 1b0
      // 097: ifeq 1ac
      // 09a: goto 0a7
      // 09d: ldc2_w -9142877948744679848
      // 0a0: lload 0
      // 0a1: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: athrow
      // 0a7: aload 4
      // 0a9: bipush 5
      // 0aa: bipush 3
      // 0ab: ishr
      // 0ac: bipush 1
      // 0ad: dup
      // 0ae: pop2
      // 0af: anewarray 466
      // 0b2: bipush 1
      // 0b3: dup
      // 0b4: pop2
      // 0b5: ldc2_w -9149168787576062150
      // 0b8: lload 0
      // 0b9: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/stream/Stream; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: dup
      // 0bf: astore 5
      // 0c1: astore 4
      // 0c3: aload 5
      // 0c5: astore 6
      // 0c7: aload 5
      // 0c9: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/render/C_38AFA6.lambda$loadFonts$0 (Ljava/nio/file/Path;)Z, (Ljava/nio/file/Path;)Z ]
      // 0ce: ldc2_w -9149542409847007711
      // 0d1: lload 0
      // 0d2: invokedynamic æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/stream/Stream; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/render/C_38AFA6.lambda$loadFonts$1 (Ljava/nio/file/Path;)Z, (Ljava/nio/file/Path;)Z ]
      // 0dc: ldc2_w -9149542409847007711
      // 0df: lload 0
      // 0e0: invokedynamic æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/stream/Stream; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: invokedynamic accept ()Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/client/impl/render/C_38AFA6.lambda$loadFonts$2 (Ljava/nio/file/Path;)V, (Ljava/nio/file/Path;)V ]
      // 0ea: ldc2_w -9142499254858580600
      // 0ed: lload 0
      // 0ee: invokedynamic æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: aload 6
      // 0f5: aload 2
      // 0f6: ifnull 116
      // 0f9: ifnull 154
      // 0fc: aload 4
      // 0fe: aload 6
      // 100: ldc2_w -9150624915085326073
      // 103: lload 0
      // 104: invokedynamic æ (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: goto 116
      // 10c: ldc2_w -9142877948744679848
      // 10f: lload 0
      // 110: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: athrow
      // 116: goto 156
      // 119: astore 7
      // 11b: aload 6
      // 11d: aload 2
      // 11e: ifnull 133
      // 121: ifnull 151
      // 124: goto 131
      // 127: ldc2_w -9142877948744679848
      // 12a: lload 0
      // 12b: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: athrow
      // 131: aload 6
      // 133: ldc2_w -9150624915085326073
      // 136: lload 0
      // 137: invokedynamic æ (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: aload 7
      // 13e: aload 2
      // 13f: ifnonnull 153
      // 142: astore 8
      // 144: aload 7
      // 146: aload 8
      // 148: ldc2_w -9150217598073922495
      // 14b: lload 0
      // 14c: invokedynamic æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: aload 7
      // 153: athrow
      // 154: aload 4
      // 156: ifnull 1ac
      // 159: aload 4
      // 15b: ldc2_w -9150624915085326073
      // 15e: lload 0
      // 15f: invokedynamic æ (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: goto 1ac
      // 167: ldc2_w -9142877948744679848
      // 16a: lload 0
      // 16b: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: athrow
      // 171: astore 6
      // 173: aload 4
      // 175: aload 2
      // 176: ifnull 18b
      // 179: ifnull 1a9
      // 17c: goto 189
      // 17f: ldc2_w -9142877948744679848
      // 182: lload 0
      // 183: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: athrow
      // 189: aload 4
      // 18b: ldc2_w -9150624915085326073
      // 18e: lload 0
      // 18f: invokedynamic æ (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: aload 6
      // 196: aload 2
      // 197: ifnonnull 1ab
      // 19a: astore 7
      // 19c: aload 6
      // 19e: aload 7
      // 1a0: ldc2_w -9150217598073922495
      // 1a3: lload 0
      // 1a4: invokedynamic æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: aload 6
      // 1ab: athrow
      // 1ac: bipush 1
      // 1ad: dup
      // 1ae: dup
      // 1af: pop2
      // 1b0: ldc2_w -9144515531147979536
      // 1b3: lload 0
      // 1b4: invokedynamic ì (ZJJ)V bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: goto 060
      // 1bc: astore 5
      // 1be: ldc2_w -9151266488668215365
      // 1c1: lload 0
      // 1c2: invokedynamic L (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: sipush 14158
      // 1ca: ldc2_w 591612531327497495
      // 1cd: lload 0
      // 1ce: lxor
      // 1cf: pop2
      // 1d0: pop
      // 1d1: ldc_w "Error while loading fonts: {0}"
      // 1d4: ldc2_w -9149971319011561962
      // 1d7: lload 0
      // 1d8: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: bipush 2
      // 1de: bipush 1
      // 1df: dup
      // 1e0: pop2
      // 1e1: anewarray 4
      // 1e4: bipush 1
      // 1e5: dup
      // 1e6: pop2
      // 1e7: dup
      // 1e8: bipush 3
      // 1e9: bipush 3
      // 1ea: ixor
      // 1eb: bipush 1
      // 1ec: dup
      // 1ed: pop2
      // 1ee: aload 5
      // 1f0: ldc2_w -9150494898223127317
      // 1f3: lload 0
      // 1f4: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: aastore
      // 1fa: dup
      // 1fb: bipush 3
      // 1fc: bipush 1
      // 1fd: ishr
      // 1fe: dup
      // 1ff: dup
      // 200: pop2
      // 201: aload 5
      // 203: aastore
      // 204: ldc2_w -9149367834622473591
      // 207: lload 0
      // 208: invokedynamic æ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20d: aload 2
      // 20e: ifnonnull 060
      // 211: return
   }

   private static List<Path> ƒ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/render/C_38AFA6.a J
      // 003: ldc2_w 11020048651621
      // 006: lxor
      // 007: lstore 0
      // 008: ldc2_w -962832108439724171
      // 00b: lload 0
      // 00c: invokedynamic Ý (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: new java/util/ArrayList
      // 014: dup
      // 015: invokespecial java/util/ArrayList.<init> ()V
      // 018: dup
      // 019: astore 3
      // 01a: ldc2_w -962337513464043487
      // 01d: lload 0
      // 01e: invokedynamic L (JJ)Ljava/io/File; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: ldc2_w -962044935224542393
      // 026: lload 0
      // 027: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: bipush 5
      // 02d: bipush 2
      // 02e: ishr
      // 02f: dup
      // 030: dup
      // 031: pop2
      // 032: anewarray 137
      // 035: bipush 1
      // 036: dup
      // 037: pop2
      // 038: dup
      // 039: bipush 3
      // 03a: bipush 4
      // 03b: iand
      // 03c: bipush 1
      // 03d: dup
      // 03e: pop2
      // 03f: sipush 27837
      // 042: ldc2_w 6445734141656554832
      // 045: lload 0
      // 046: lxor
      // 047: pop2
      // 048: pop
      // 049: ldc_w "fonts"
      // 04c: ldc2_w -963180349048494684
      // 04f: lload 0
      // 050: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: aastore
      // 056: ldc2_w -963407147990673678
      // 059: lload 0
      // 05a: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: ldc2_w -961691283370113632
      // 062: lload 0
      // 063: invokedynamic æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: pop
      // 069: astore 2
      // 06a: aload 3
      // 06b: aload 2
      // 06c: ifnull 4ab
      // 06f: sipush 12582
      // 072: ldc2_w 5468010667518656735
      // 075: lload 0
      // 076: lxor
      // 077: pop2
      // 078: pop
      // 079: ldc_w "java.home"
      // 07c: ldc2_w -961891151356305996
      // 07f: lload 0
      // 080: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: ldc2_w -961638540209361944
      // 088: lload 0
      // 089: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: sipush 27694
      // 091: ldc2_w 2382684675557481924
      // 094: lload 0
      // 095: lxor
      // 096: pop2
      // 097: pop
      // 098: ldc_w "/lib/fonts"
      // 09b: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 0a0: bipush 5
      // 0a1: bipush 3
      // 0a2: ishr
      // 0a3: bipush 1
      // 0a4: dup
      // 0a5: pop2
      // 0a6: anewarray 137
      // 0a9: bipush 1
      // 0aa: dup
      // 0ab: pop2
      // 0ac: ldc2_w -963407147990673678
      // 0af: lload 0
      // 0b0: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: ldc2_w -961691283370113632
      // 0b8: lload 0
      // 0b9: invokedynamic æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: pop
      // 0bf: ldc2_w -955156342924082665
      // 0c2: lload 0
      // 0c3: invokedynamic L (JJ)[I bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: ldc2_w -963026430430097967
      // 0cb: lload 0
      // 0cc: invokedynamic Ý (JJ)Lnet/minecraft/class_156$class_158; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: ldc2_w -955829830347017086
      // 0d4: lload 0
      // 0d5: invokedynamic æ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: iaload
      // 0db: tableswitch 975 1 3 35 306 658
      // 0f4: ldc2_w -954885741718057478
      // 0f7: lload 0
      // 0f8: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: aload 3
      // 0ff: goto 10c
      // 102: ldc2_w -954885741718057478
      // 105: lload 0
      // 106: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: athrow
      // 10c: bipush 0
      // 10d: ifne 10c
      // 110: sipush 30104
      // 113: ldc2_w 8426492972263654527
      // 116: lload 0
      // 117: lxor
      // 118: pop2
      // 119: pop
      // 11a: ldc_w "WINDIR"
      // 11d: ldc2_w -963180349048494684
      // 120: lload 0
      // 121: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: ldc2_w -963244975958819941
      // 129: lload 0
      // 12a: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: bipush 3
      // 130: bipush 5
      // 131: iand
      // 132: dup
      // 133: dup
      // 134: pop2
      // 135: anewarray 137
      // 138: bipush 1
      // 139: dup
      // 13a: pop2
      // 13b: dup
      // 13c: bipush 2
      // 13d: bipush 5
      // 13e: iand
      // 13f: bipush 1
      // 140: dup
      // 141: pop2
      // 142: sipush 21411
      // 145: ldc2_w 8200736692826956373
      // 148: lload 0
      // 149: lxor
      // 14a: pop2
      // 14b: pop
      // 14c: ldc_w "e7M,P"
      // 14f: ldc2_w -961891151356305996
      // 152: lload 0
      // 153: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: aastore
      // 159: ldc2_w -963407147990673678
      // 15c: lload 0
      // 15d: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: ldc2_w -961691283370113632
      // 165: lload 0
      // 166: invokedynamic æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: pop
      // 16c: aload 3
      // 16d: sipush 13583
      // 170: ldc2_w 503786403321513199
      // 173: lload 0
      // 174: lxor
      // 175: pop2
      // 176: pop
      // 177: ldc_w "APPDATA"
      // 17a: ldc2_w -963180349048494684
      // 17d: lload 0
      // 17e: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: ldc2_w -963244975958819941
      // 186: lload 0
      // 187: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: bipush 3
      // 18d: bipush 1
      // 18e: dup
      // 18f: pop2
      // 190: anewarray 137
      // 193: bipush 1
      // 194: dup
      // 195: pop2
      // 196: dup
      // 197: bipush 3
      // 198: bipush 3
      // 199: ixor
      // 19a: bipush 1
      // 19b: dup
      // 19c: pop2
      // 19d: sipush 17796
      // 1a0: ldc2_w 4202752941773976695
      // 1a3: lload 0
      // 1a4: lxor
      // 1a5: pop2
      // 1a6: pop
      // 1a7: ldc_w "n1@*L+L>W"
      // 1aa: ldc2_w -961891151356305996
      // 1ad: lload 0
      // 1ae: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: aastore
      // 1b4: dup
      // 1b5: bipush 3
      // 1b6: bipush 1
      // 1b7: ishr
      // 1b8: dup
      // 1b9: dup
      // 1ba: pop2
      // 1bb: sipush 10741
      // 1be: ldc2_w 1805353759027632151
      // 1c1: lload 0
      // 1c2: lxor
      // 1c3: pop2
      // 1c4: pop
      // 1c5: ldc_w "Windows"
      // 1c8: ldc2_w -963180349048494684
      // 1cb: lload 0
      // 1cc: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: aastore
      // 1d2: dup
      // 1d3: bipush 2
      // 1d4: bipush 1
      // 1d5: dup
      // 1d6: pop2
      // 1d7: sipush 19169
      // 1da: ldc2_w 5471447403483691798
      // 1dd: lload 0
      // 1de: lxor
      // 1df: pop2
      // 1e0: pop
      // 1e1: ldc_w "e7M,P"
      // 1e4: ldc2_w -961891151356305996
      // 1e7: lload 0
      // 1e8: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: aastore
      // 1ee: ldc2_w -963407147990673678
      // 1f1: lload 0
      // 1f2: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: ldc2_w -961691283370113632
      // 1fa: lload 0
      // 1fb: invokedynamic æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: pop
      // 201: aload 3
      // 202: areturn
      // 203: ldc2_w -954885741718057478
      // 206: lload 0
      // 207: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: athrow
      // 20d: aload 3
      // 20e: sipush 28777
      // 211: ldc2_w 8674083344798663055
      // 214: lload 0
      // 215: lxor
      // 216: pop2
      // 217: pop
      // 218: ldc_w "user.home"
      // 21b: ldc2_w -963180349048494684
      // 21e: lload 0
      // 21f: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: ldc2_w -961638540209361944
      // 227: lload 0
      // 228: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: bipush 3
      // 22e: bipush 1
      // 22f: dup
      // 230: pop2
      // 231: anewarray 137
      // 234: bipush 1
      // 235: dup
      // 236: pop2
      // 237: dup
      // 238: bipush 3
      // 239: bipush 4
      // 23a: iand
      // 23b: bipush 1
      // 23c: dup
      // 23d: pop2
      // 23e: sipush 9843
      // 241: ldc2_w 1354891827868538753
      // 244: lload 0
      // 245: lxor
      // 246: pop2
      // 247: pop
      // 248: ldc_w "vO7@9O"
      // 24b: ldc2_w -961891151356305996
      // 24e: lload 0
      // 24f: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: aastore
      // 255: dup
      // 256: bipush 3
      // 257: bipush 1
      // 258: ishr
      // 259: dup
      // 25a: dup
      // 25b: pop2
      // 25c: sipush 6265
      // 25f: ldc2_w 2249244224485665169
      // 262: lload 0
      // 263: lxor
      // 264: pop2
      // 265: pop
      // 266: ldc_w "share"
      // 269: ldc2_w -963180349048494684
      // 26c: lload 0
      // 26d: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 272: aastore
      // 273: dup
      // 274: bipush 2
      // 275: bipush 1
      // 276: dup
      // 277: pop2
      // 278: sipush 32396
      // 27b: ldc2_w 6863674962255761234
      // 27e: lload 0
      // 27f: lxor
      // 280: pop2
      // 281: pop
      // 282: ldc_w "E7M,P"
      // 285: ldc2_w -961891151356305996
      // 288: lload 0
      // 289: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28e: aastore
      // 28f: ldc2_w -963407147990673678
      // 292: lload 0
      // 293: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 298: ldc2_w -961691283370113632
      // 29b: lload 0
      // 29c: invokedynamic æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a1: pop
      // 2a2: aload 3
      // 2a3: sipush 1325
      // 2a6: ldc2_w 3861855721354376412
      // 2a9: lload 0
      // 2aa: lxor
      // 2ab: pop2
      // 2ac: pop
      // 2ad: ldc_w "user.home"
      // 2b0: ldc2_w -963180349048494684
      // 2b3: lload 0
      // 2b4: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b9: ldc2_w -961638540209361944
      // 2bc: lload 0
      // 2bd: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c2: bipush 2
      // 2c3: bipush 3
      // 2c4: ixor
      // 2c5: dup
      // 2c6: dup
      // 2c7: pop2
      // 2c8: anewarray 137
      // 2cb: bipush 1
      // 2cc: dup
      // 2cd: pop2
      // 2ce: dup
      // 2cf: bipush 3
      // 2d0: bipush 3
      // 2d1: ixor
      // 2d2: bipush 1
      // 2d3: dup
      // 2d4: pop2
      // 2d5: sipush 10886
      // 2d8: ldc2_w 8853728831249292130
      // 2db: lload 0
      // 2dc: lxor
      // 2dd: pop2
      // 2de: pop
      // 2df: ldc_w "vE7M,P"
      // 2e2: ldc2_w -961891151356305996
      // 2e5: lload 0
      // 2e6: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2eb: aastore
      // 2ec: ldc2_w -963407147990673678
      // 2ef: lload 0
      // 2f0: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: ldc2_w -961691283370113632
      // 2f8: lload 0
      // 2f9: invokedynamic æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fe: pop
      // 2ff: aload 3
      // 300: sipush 17918
      // 303: ldc2_w 5186059409607226399
      // 306: lload 0
      // 307: lxor
      // 308: pop2
      // 309: pop
      // 30a: ldc_w "/usr/share/fonts"
      // 30d: ldc2_w -963180349048494684
      // 310: lload 0
      // 311: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 316: bipush 5
      // 317: bipush 3
      // 318: ishr
      // 319: bipush 1
      // 31a: dup
      // 31b: pop2
      // 31c: anewarray 137
      // 31f: bipush 1
      // 320: dup
      // 321: pop2
      // 322: ldc2_w -963407147990673678
      // 325: lload 0
      // 326: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32b: ldc2_w -961691283370113632
      // 32e: lload 0
      // 32f: invokedynamic æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 334: pop
      // 335: aload 3
      // 336: sipush 5883
      // 339: ldc2_w 7101212461429565198
      // 33c: lload 0
      // 33d: lxor
      // 33e: pop2
      // 33f: pop
      // 340: ldc_w "wV+QwO7@9OwP0B*FwE7M,P"
      // 343: ldc2_w -961891151356305996
      // 346: lload 0
      // 347: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34c: bipush 3
      // 34d: bipush 4
      // 34e: iand
      // 34f: bipush 1
      // 350: dup
      // 351: pop2
      // 352: anewarray 137
      // 355: bipush 1
      // 356: dup
      // 357: pop2
      // 358: ldc2_w -963407147990673678
      // 35b: lload 0
      // 35c: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 361: ldc2_w -961691283370113632
      // 364: lload 0
      // 365: invokedynamic æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36a: pop
      // 36b: aload 3
      // 36c: areturn
      // 36d: aload 3
      // 36e: sipush 1325
      // 371: ldc2_w 3861855721354376412
      // 374: lload 0
      // 375: lxor
      // 376: pop2
      // 377: pop
      // 378: ldc_w "user.home"
      // 37b: ldc2_w -963180349048494684
      // 37e: lload 0
      // 37f: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 384: ldc2_w -961638540209361944
      // 387: lload 0
      // 388: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38d: bipush 2
      // 38e: bipush 1
      // 38f: dup
      // 390: pop2
      // 391: anewarray 137
      // 394: bipush 1
      // 395: dup
      // 396: pop2
      // 397: dup
      // 398: bipush 3
      // 399: bipush 4
      // 39a: iand
      // 39b: bipush 1
      // 39c: dup
      // 39d: pop2
      // 39e: sipush 8501
      // 3a1: ldc2_w 3289181213740765406
      // 3a4: lload 0
      // 3a5: lxor
      // 3a6: pop2
      // 3a7: pop
      // 3a8: ldc_w "o1A*B*Z"
      // 3ab: ldc2_w -961891151356305996
      // 3ae: lload 0
      // 3af: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b4: aastore
      // 3b5: dup
      // 3b6: bipush 3
      // 3b7: bipush 5
      // 3b8: iand
      // 3b9: dup
      // 3ba: dup
      // 3bb: pop2
      // 3bc: sipush 9416
      // 3bf: ldc2_w 5840804077651236134
      // 3c2: lload 0
      // 3c3: lxor
      // 3c4: pop2
      // 3c5: pop
      // 3c6: ldc_w "Fonts"
      // 3c9: ldc2_w -963180349048494684
      // 3cc: lload 0
      // 3cd: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d2: aastore
      // 3d3: ldc2_w -963407147990673678
      // 3d6: lload 0
      // 3d7: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3dc: ldc2_w -961691283370113632
      // 3df: lload 0
      // 3e0: invokedynamic æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e5: pop
      // 3e6: aload 3
      // 3e7: sipush 7372
      // 3ea: ldc2_w 6160658126326443305
      // 3ed: lload 0
      // 3ee: lxor
      // 3ef: pop2
      // 3f0: pop
      // 3f1: ldc_w "wo1A*B*Z"
      // 3f4: ldc2_w -961891151356305996
      // 3f7: lload 0
      // 3f8: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fd: bipush 2
      // 3fe: bipush 3
      // 3ff: ixor
      // 400: dup
      // 401: dup
      // 402: pop2
      // 403: anewarray 137
      // 406: bipush 1
      // 407: dup
      // 408: pop2
      // 409: dup
      // 40a: bipush 2
      // 40b: bipush 5
      // 40c: iand
      // 40d: bipush 1
      // 40e: dup
      // 40f: pop2
      // 410: sipush 29668
      // 413: ldc2_w 3007788510243013133
      // 416: lload 0
      // 417: lxor
      // 418: pop2
      // 419: pop
      // 41a: ldc_w "Fonts"
      // 41d: ldc2_w -963180349048494684
      // 420: lload 0
      // 421: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 426: aastore
      // 427: ldc2_w -963407147990673678
      // 42a: lload 0
      // 42b: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 430: ldc2_w -961691283370113632
      // 433: lload 0
      // 434: invokedynamic æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 439: pop
      // 43a: aload 3
      // 43b: sipush 30722
      // 43e: ldc2_w 1281767010816477692
      // 441: lload 0
      // 442: lxor
      // 443: pop2
      // 444: pop
      // 445: ldc_w "/System"
      // 448: ldc2_w -961891151356305996
      // 44b: lload 0
      // 44c: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 451: bipush 2
      // 452: bipush 1
      // 453: dup
      // 454: pop2
      // 455: anewarray 137
      // 458: bipush 1
      // 459: dup
      // 45a: pop2
      // 45b: dup
      // 45c: bipush 3
      // 45d: bipush 4
      // 45e: iand
      // 45f: bipush 1
      // 460: dup
      // 461: pop2
      // 462: sipush 14886
      // 465: ldc2_w 2648664973652233179
      // 468: lload 0
      // 469: lxor
      // 46a: pop2
      // 46b: pop
      // 46c: ldc_w "Library"
      // 46f: ldc2_w -963180349048494684
      // 472: lload 0
      // 473: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 478: aastore
      // 479: dup
      // 47a: bipush 2
      // 47b: bipush 3
      // 47c: ixor
      // 47d: dup
      // 47e: dup
      // 47f: pop2
      // 480: sipush 19169
      // 483: ldc2_w 5471447403483691798
      // 486: lload 0
      // 487: lxor
      // 488: pop2
      // 489: pop
      // 48a: ldc_w "e7M,P"
      // 48d: ldc2_w -961891151356305996
      // 490: lload 0
      // 491: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 496: aastore
      // 497: ldc2_w -963407147990673678
      // 49a: lload 0
      // 49b: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a0: ldc2_w -961691283370113632
      // 4a3: lload 0
      // 4a4: invokedynamic æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_38AFA6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a9: pop
      // 4aa: aload 3
      // 4ab: areturn
   }

   public static Iterable<C_89BE2A> Ǫ() {
      long var0 = a ^ 12123212799145L;
      return b<"æ">(b<"L">(-330645603721221181L, var0), -330203102628850626L, var0);
   }

   private static Throwable a(Throwable var0) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17229;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/render/C_38AFA6", var10);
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/render/C_38AFA6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = e[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 25;
               case 1 -> 34;
               case 2 -> 23;
               case 3 -> 37;
               case 4 -> 27;
               case 5 -> 43;
               case 6 -> 16;
               case 7 -> 0;
               case 8 -> 10;
               case 9 -> 30;
               case 10 -> 40;
               case 11 -> 59;
               case 12 -> 13;
               case 13 -> 1;
               case 14 -> 48;
               case 15 -> 44;
               case 16 -> 33;
               case 17 -> 57;
               case 18 -> 58;
               case 19 -> 35;
               case 20 -> 17;
               case 21 -> 41;
               case 22 -> 53;
               case 23 -> 42;
               case 24 -> 38;
               case 25 -> 5;
               case 26 -> 46;
               case 27 -> 31;
               case 28 -> 39;
               case 29 -> 52;
               case 30 -> 62;
               case 31 -> 15;
               case 32 -> 9;
               case 33 -> 20;
               case 34 -> 6;
               case 35 -> 2;
               case 36 -> 54;
               case 37 -> 51;
               case 38 -> 63;
               case 39 -> 24;
               case 40 -> 8;
               case 41 -> 28;
               case 42 -> 26;
               case 43 -> 4;
               case 44 -> 61;
               case 45 -> 50;
               case 46 -> 11;
               case 47 -> 18;
               case 48 -> 55;
               case 49 -> 3;
               case 50 -> 29;
               case 51 -> 21;
               case 52 -> 19;
               case 53 -> 12;
               case 54 -> 32;
               case 55 -> 60;
               case 56 -> 22;
               case 57 -> 49;
               case 58 -> 47;
               case 59 -> 56;
               case 60 -> 7;
               case 61 -> 45;
               case 62 -> 14;
               default -> 36;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      e[0] = "SbH_.4OxJ\u00034 _{\u0001\u00120(Y~[_5,L|\u0001\u00039/Xu]_ǰ";
      e[1] = "v\u001c\\\"8ih\u0014Fm^}o\u0015g\"f";
      e[2] = "1L)\u007fl\u001f:C80\u0016\u001b)B(\u007f \u001f>";
      e[3] = "#jH\u0004c,?pJXy8/s\u0001I~+)6CEv>%vH\u0004X\u0015#\u007f";
      e[4] = "$5AL2\u0006/:P\u0003O\u001e<=YJ";
      e[5] = "a\u0011DPip\u00141O_x?u?DT|e\u0001";
      e[6] = void.class;
      f[6] = "java/lang/Void";
      e[7] = "@$$\u0001Y\u0006\\>&]C\u0012L=mLG\u001aJ87\u0001B\u001e_:m]N\u001dK31\u0001ȱ";
      e[8] = "B\u0015zE?775qJ.xJ-bM'1\"";
      e[9] = boolean.class;
      f[9] = "java/lang/Boolean";
      e[10] = "o:4?\u001aDq2.pGEw>#3\u001abq)'?Y";
      e[11] = "\u0014\u001bW[]j\n\u0013M\u0014\u0015j\u0010\u0019US\u001cqP9NT\u0000j\u0013\u001fS";
      e[12] = "Vdm_9:Hlw\u0010^;YwzJx=";
      e[13] = "~yE\u0017ZbuvTX;l~}P\u0002";
      e[14] = "\u001f\b4\u0007!A\u0003\u00126[;U\u0013\u0011}J?]\u0015\u0014'\u0007Ќ";
      e[15] = "\u0006$L07!\u001a>Nl-5\n=\u0005}*&\fxGq\"3\u00008L0\t;\u000e1Nl";
      e[16] = "w.\u007f\u0005J|i&eJ(`n;";
      e[17] = "L}~d& Pg|8<4@d7);'F!w% <Efz+ <La7>-%F!W% <Efz+ <La";
      e[18] = "&,W>\u001cI%\"\u000f9[K)cg6^B?";
      e[19] = "f\";B~fe,cE9dim\u001dB$`";
      e[20] = "\u007f\u000fp\u001cAO\n-s\u0012\u0019HM/\u007fSqGH&L\u0014DGP\fj\t^AJx";
      e[21] = ",\u000b5CP52\u0003/\f\u00185(\t7K\u0011.h:1G\u001a)%\u000b7G";
      e[22] = "B\t+\u0000\t\u00137+(\u000eQ\u0014p)$O3\u001bw.\u000e\u0011\u000b\u001bv+z";
      e[23] = "\u0013o \u0000+U\rg:OFO\u0015b3\u0002qI\u0016`";
      e[24] = "\u0016v,&\u00046cT/(\\1$V#i>>#Q\t7\u0006>\"T}";
      e[25] = "toHbT\u001chuJ>N\bxv\u0001/J\u0000~s[bO\u0004kq\u0001>C\u0007\u007fx]bԴ";
      e[26] = "4\u0013\u0004y;\u001a(\t\u0006%!\u000e8\nM4%\u0006>\u000f\u0017y \u0002+\rM%,\u0001?\u0004\u0011yŚ";
      e[27] = "-;g\u0017\u0011K0.?0PD3";
      e[28] = ";2\u0004#z\u0002>}4+8\u000e";
      e[29] = int.class;
      f[29] = "java/lang/Integer";
      e[30] = "W\tp0b=K\u0013rlx)[\u00109}\u007f:]Utq}%Y\u0015s0u0[\u001egjy'V\b9Zy;H\u001ac}x\r@\u0018rnd!W\u0015";
      e[31] = "xA1\u001c\u001c$sN Sq sR\u0014\u0018C=wN$\u0018";
      e[32] = "$@\u0004;\u0013%Q`\u000f4\u0002j0n\u0004?\u00060D";
      e[33] = "`yNM'\u0016e6qBy\n~KL^l\u001eg";
      e[34] = "P\u001d\u0014\u0006jvL\u0007\u0016Zpb\\\u0004]KwqZA\u0006\\qoLA:gMwV\u0003\u0000";
      e[35] = "\u0017__P\u00004\u001cPN\u001fm4\u001cMZ";
      e[36] = "XXB'\u0014<DB@{\u000e(TA\u000bj\n RDQ'\u000f$GF\u000b{\u0003'SOW'Ƒ";
      e[37] = ">C";
      e[38] = "\u001fs\u001e+4.\u0014|\u000fdI;\u0006f\r'";
      e[39] = ",?$hgw,?34kx6t3*km1\u0005as<:!615yAsoh";
      e[40] = "\u001c\u001ak{y8\u001c\u001a|'u7\u0006Q|9u\"\u0001 .`\"";
      e[41] = "\"\u0012(qz,W2#~kc**0yb*B";
      e[42] = "$Cv.\u001bq*Ic\u0012Ӊ\u000b:\u001b.,\u0018r;\u0019o";
      e[43] = "\u0000\u0007ii+k\u0001\u0005(W \u007f\u0000|/\u001b\"|\u0015F1+O#@P>/~/APeW~.\u0017P-fr/\u0017\u000bUfsy\u0017CdjryL;";
      e[44] = "S5\\\u0001B\u0010\bn\u0018\u001d+\u0019R8A\u0016P|\u000f4K\u000eDCQ3G\u001c+";
      e[45] = "\u0016w;NkN\u0018}.r\u038b4Js4\u0010c\u000b\u0014t8\u0002";
      e[46] = "S'K\t\u001e3\b|\u000f\u0015w0\\:q\r\u001221|G\u001aL3\u0000{\bZH_";
      e[47] = "4L`V\u001av,L4Y{$,\u00117@\u0016\u00011\u001a\"<\u0018\";\u0005?P\u0007>=\u000e^^\u001a3;\u00152\u0005Aw'|<\fE%7E$\f\u0011*V";
      e[48] = "ove6:\noyq7_\u001f7cY`4\u0011P)+7n\ni\".ioql~.8n\u00176 kn_";
      e[49] = "\u001dCTj\u0005~MG\u001cjnn\u0016nMv\u0003\u0012\u0013AP\u007f\u0007~H\u001a\u0014cn";
      e[50] = "\u0013 \u000f(?\u0005\u0014oO,SYO<\nL2HIPKc-\u000fEaL,m\u000b)n\u0011x1[\u00160\u0016t#4";
      e[51] = "<|-m5\u001b:(7g[\b+\u001c;x&\r9<\u0018v?\u0004P*5o#\u0002<z1'#i0\u007f$r\"\u0004>~&w[W0-4xd\t7!&\u0017";
      e[52] = "\u0011Bg\u0018\u0004l\u0000\u0015<\b}s\u0011A6\u0010\u0014pkN:\u001b\u0004u\u0007Q&\u001d\u000f\u0014";
      e[53] = "%\u0019\u001f!N\u0002$\u001b^\u001fA\u001f4LY\u001f\u0016\u001cc\u0014\u0012yLB&B#";
      e[54] = "\u001d\u001a+aI$\u0005\u001a\u007fn(r\u0012V[lNa9Cpf('\u000fT.g\u0019 @\u0014*\u000b";
      e[55] = "\u000em\t5c\u0001\u0002w\u001bx\n\u0005\u0018z\u001f v\u0003\u001e\u0017U\"f\\\u001bw\u0014 0\\d";
      e[56] = "Q\u0007Hi3I\bQ\thJ\\\u0002B\u001e\u0005pS\u0015\u0003\u00144w\u001cU\u0007x`1G\u000fIA8rA[8Dbp\u0012Z^\u001e<5Dk";
      e[57] = "\"-y\u001c/L*(gRE_(2E@>W84t@\fK\u001e2e@,UEtoS~\\ts \u0013z0#%dN/J8\u007fdPE";
      e[58] = "!(\u000b^\u00155/\"\u001eb\u001bOz1\u0010\u001a\u0002,,4\b\u001erv>3\u0017\u0012\u0011 ;+\u0013b";
      e[59] = "\u0007\u007fp\u0005MP_>/S(@\n\u007fY]MBg9oJ\u0013CV> \n\u0017/";
      e[60] = "tc$M\u000ei,\"{\u001bkǅ\u0014~p\u0013\u0005i\u007fgt\u001fP\u0016";
      e[61] = "O+\u000f^f/Tq\u000f@\f>M'\u000fP\fiNzE\fj3\u0010?\u0013=";
      e[62] = "\u001f+#=*o\u0007t?<Mկgic4*c\u0006!dt1";
      e[63] = "rs/\u0004!dsqn:*prO\"\u0006.vv~.\u0007.-\u000e~/Q.e?r.Qu\u001d";
      e[64] = ":\u001fPy\r&=P\u0010}akg+I=\fmK\u0006U/a-p\u0011\u0015.P*?Q\u0011B";
      e[65] = "1\u00176\u0011wka\u0013~\u0011\u001c`3tt\u0019b<1EsV\"8]\u000f,\u0011saf\r(\u0004,\u00071\u00176\u0011wka\u0013~\u0011\u001c";
      e[66] = "\u0017j\u0011\u000f\u0005~Ao\t\u000butB{5\n\reTz\u0015\f\u0018q..\u0013\b\rmMx\u0016\u0010\t\u001d\u0012pTFD{H.\u0011\u0010u";
      e[67] = "\u0012j\f\u001d\bgZ.\u0010\u0003ts\u0006l\u0004\u0006\n\u001cQ`\u0017[\u0018-V/W_t&\u001bnR\fE!T.V`";
      e[68] = "#fN?\u001f\u0005#iZ>z\u0015xnDmzB{3\u000e1\u001c\u0018%vX\u0000";
      e[69] = "u\u001e\u000b \rt-_Tvhȴ\u0015\u0003_~\u0006t~\u001a[rS\u000b";
      e[70] = "Y\u007f/kA\r\u000fz7o1\u0001\r~\u0015~J\u0015\tm=\u0013\u000b\u001e\u001e9<\"\fQ^=P";
      e[71] = "q\u0016w\\G=p\u00146b[9q*z^H/u\u001bv_Ht\r\u001bw\tH<<\u0017v\t\u0013D<\u0016 \t[u0\u0017 R#";
      e[72] = "\u0004 fZ#i\b:t\u0017Jk\u0000Z;\u001a!g\u0016k7\u001b!<nk6M!t_g7Mz\f\u0004 fZ#i\b:t\u0017J";
      e[73] = "\u000eNy\u0019\u0015xO\u0018t\u0018%ѻ3\f}\u0005Jx\b\u000ey\u0010\u0015\u001e";
      e[74] = "$\rr^\b |L-\bmŀD\u0010&\u0000\u0003 /\t\"\fV_";
      e[75] = "to,m!(5mzm^.)t<Uot/o8dcu/4@";
      e[76] = "X\nnJe\u001fE\u0006k\u0011\u0018S<\f!\b#\u0013\r\u000bnH'\u007f\u0006F/MtN\u0001\toI\u0018";
      e[77] = "*U\"yI\u007fvX!?6Խ\u001bM&=T,dM\"&Q";
      e[78] = "aB\u0019|X@w]F\u007f7LvD\u001bf[~%\u0006K\u0001MF+V\u0002y\\\u0011pF{";
      e[79] = "&h~U(\u0018(bkiǕb.vv\u0015&\u0007\"ldXO";
      e[80] = "E-wZz\u000e\u0019 t\u001c\u0005ʈt=+\u001ah\t\u0018fp^t";
      e[81] = "\u0001-\u00139\u0015e\u000f'\u0006\u0005ϋ\u001f\u001fuK;\u0016f\u001ew\n";
      e[82] = "\u0002I\u001d5eiCKK5\u001ai[Y7`ju2\u001c\u0011fxf\rB\u0016jj\t";
      e[83] = "F^.\u000e9v@\n4\u0004W{C\u00006t;gR\u001c>\u0018kc\u001a\u001cU\u0018&|W\t1\u001en?\u001bdj\u001b&;O\u001fj\u00142:*";
      e[84] = "\u0012sM[CA\u0012|YZ&TLx@\t\\:@yL\u000eEY]%LY&\u0005Bm\u0003\u0001]\u0005My\u0002d";
      e[85] = "\f?\u0017\u0015H\u001c\nk\r\u001f&\u000f\u001bI\r\u0015K\u0005\u001cb\u0016\u001e&\u0002\u0003}\u0014\u0004JR\u00075\u0014oFW\u0012`\u0015\u0002HV\u0010elQF\u0005\u0002jS\u000fA\t\u0010\u0005";
      e[86] = "8Ll5tja\u001a-4\rmx\t;#\r:r\rg5<==McYh{f\u0017-`08`C\\ej:3B:?4\u007fes";
      e[87] = "{$\u0003Wdgc$WX\u00051thsT`?}e=\u0007u \"x\f\u0000:`&\u0014";
      e[88] = "uV%i2)nZo%T1iJ+9\b)]J39T,rW:=8w)\u0013&T2%hH=.)\u007fhVWh3t\"\u001a12m1t+";
      e[89] = "\u0013\u0001\u0006[%\n\u001f\u001b\u0014\u0016L\u0006\u0015\u0017j\u0016p\u0004\u0012\u0003[\u001aq\u0004I{TG'\r\u0016D\n@+\u001fy";
      e[90] = "g\u007f_QZ&/;CO&2sybVA%s\u007fF]&gn{\u0001@\u0017`!;\u0005,\u001c-`>V\u001d\u001bb ::";
      e[91] = "\u0010%Af-\u0019Hd\u001e0Hɒp8\u00158&\u0019\u001b!\u00114sf";
      e[92] = "\r+\u000e^r\u0012VpJB\u001b\u0011\u00026;Y`\u0019\u000b7\u000e^C\u0017\u0013*r\tk\u0000T&C\u000e$@PJ";
      e[93] = "\u0019\u0010\ti\r\u001e\u001e_ImaDD\u0006\u000b;\u0000IX`\u00130[M\\\u000bG#]U#^\u00179\u0003@\u001c\u0000\u00105\u0011/";
      e[94] = "OL\u001a-Z-X_\\3 k%\u0007\u0015,\u001b+\u0014\u0000Zl\u001fG\u001fM\u001biLv\u0018\u0002[m ";
      e[95] = "\u0010Ek\u0010Nv\u0011G*.Tf\b\u0004:U*`PBhG@7\u0016B1.";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     e[var4] = var13;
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
               var12 = b(926292068013896L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(926292068013896L, 0L);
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
                     e[var4] = var19;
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
               var23 = b(926292068013896L, 0L);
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
         if (var8 != 'f' && var8 != 162 && var8 != 'L' && var8 != 236) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 230) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 221) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'f') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 162) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'L') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/render/C_38AFA6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
