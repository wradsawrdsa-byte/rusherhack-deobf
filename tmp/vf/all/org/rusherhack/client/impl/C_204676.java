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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_124;
import net.minecraft.class_151;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.CommandData;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.local.LocalAccess;

public final class C_204676 extends Command {
   private static final long b = C_D10D50.a(5612876309842890706L, -7969356843907248637L, MethodHandles.lookup().lookupClass()).a(207558898766367L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[46];
   private static final String[] i = new String[46];

   public C_204676() {
      long var1 = b ^ 12690897745872L;
      short var10001 = 13156;
      long var10002 = 7288001538185197371L ^ var1;
      short var3 = 5856;
      long var10003 = 4804217501685404347L ^ var1;
      super("help", "Shows a list of all commands");
   }

   @Override
   public boolean isHidden() {
      int var10002 = 2 ^ 3;
      return (boolean)(2 ^ 3);
   }

   @CommandExecutor
   @CommandExecutor$Argument({"feature"})
   private String Ŕ(IFeature var1) {
      long var2 = b ^ 6903136255552L;
      String var10000 = b<"µ">(4583012115496397425L, var2);
      String var9 = "";
      String var4 = var10000;

      label64: {
         label68: {
            label62: {
               try {
                  var12 = var1 instanceof AbstractCommand;
                  if (var4 == null) {
                     break label62;
                  }

                  if (var12) {
                     break label68;
                  }
               } catch (class_151 var8) {
                  throw b<"µ">(var8, 4581400681044249218L, var2);
               }

               var12 = var1 instanceof IModule;
            }

            label69: {
               label52: {
                  try {
                     if (var4 == null) {
                        break label52;
                     }

                     if (var12) {
                        break label69;
                     }
                  } catch (class_151 var7) {
                     throw b<"µ">(var7, 4581400681044249218L, var2);
                  }

                  var12 = var1 instanceof HudElement;
               }

               if (var12) {
                  short var16 = 6378;
                  long var22 = 7412072578559874336L ^ var2;
                  var9 = b<"µ">("Hud Element: ", 4581869689208380319L, var2);
               }

               var10000 = var9;
               break label64;
            }

            short var15 = 20690;
            long var21 = 3639996696774204702L ^ var2;
            var10000 = b<"µ">("Module: ", 4581536571970255251L, var2);
            break label64;
         }

         short var13 = 389;
         long var10001 = 7103110801017375816L ^ var2;
         var10000 = b<"µ">("Command: ", 4581869689208380319L, var2);
      }

      var10000 = var10000 + b<"Ù">(var1, 4581574879137580518L, var2);
      String var23 = b<"Ù">(var1, 4582304640603890647L, var2);
      short var10002 = 24008;
      long var10003 = 554654000140996609L ^ var2;
      var10000 = var10000 + "\\nDescription: " + var23;
      if (var4 != null) {
         String var10 = var10000;
         if (var1 instanceof AbstractCommand) {
            short var24 = 11213;
            long var25 = 8674471162376136197L ^ var2;
            var10 = var10 + "\\nUsage: ";
            CommandData var19 = b<"Ù">(
               b<"Ù">(b<"t">(4582349128053328874L, var2), 4583217446992584281L, var2), (AbstractCommand)var1, 4583339937666508484L, var2
            );
            boolean var26 = true;

            for (Iterator var20 = var11 = b<"Ù">(b<"µ">(var19, (boolean)(5 >> 2), (boolean)(5 >> 2), 4583178967771271764L, var2), 4581720588328704517L, var2);
               b<"Ù">(var20, 4581429204764247100L, var2);
               var20 = var11
            ) {
               String var6 = (String)b<"Ù">(var11, 4581687835106675917L, var2);
               var10000 = var10 + "\n" + var6;
               if (var4 == null) {
                  return var10000;
               }

               var10 = var10000;
            }
         }

         var10000 = var10;
      }

      return var10000;
   }

   @CommandExecutor
   private String J() {
      long var1 = b ^ 102513199389610L;
      long var10000 = 6520540714820890112L;
      long var10001 = 6516849979262499763L;
      C_6C712C var8 = C_D4316F.π.ü();
      short var10002 = 8704;
      long var10003 = 8152869737090927144L ^ var1;
      var10003 = 6520166966664855157L;
      StringJoiner var4 = new StringJoiner(", ");
      int var10 = 3 ^ 3;
      boolean var28 = true;
      int var5 = var10;
      var10001 = 6521104034079696687L;
      List var11 = var8.getFeatures();
      var10001 = 6521161557995651055L;
      Iterator var9;
      Iterator var12 = var9 = var11.iterator();

      while (true) {
         var10001 = 6520890025909723606L;
         if (!var12.hasNext()) {
            short var14 = 19672;
            var10001 = 6761564907627259132L ^ var1;
            var10001 = 6520851927936343161L;
            String var15 = "Commands {%s}: %s";
            boolean var35 = true;
            Object[] var27 = new Object[2];
            boolean var36 = true;
            int var37 = 3 >> 2;
            int var10005 = 1;
            long var38 = 6517201098862794035L;
            var27[var37] = var5;
            var10005 = 4 ^ 5;
            var27[4 ^ 5] = var4;
            return b<"µ">(var15, var27, 6520492628588625929L, var1);
         }

         var10001 = 6520992035437898023L;
         AbstractCommand var6;
         AbstractCommand var13 = var6 = (AbstractCommand)var9.next();

         try {
            var10001 = 6516756662222723525L;
            if (var13.isHidden()) {
               var12 = var9;
               continue;
            }
         } catch (class_151 var7) {
            var10001 = 6520716234983370600L;
            throw a(var7);
         }

         var10001 = 6520725660411752295L;
         long var29 = 6517116133384495809L;
         String var23 = String.valueOf(class_124.field_1060);
         var10003 = 6517220962763653265L;
         String var30 = var6.getName();
         var10003 = 6520404032821947593L;
         var5++;
         long var10004 = 6517116133384495809L;
         String var24 = var23 + var30 + class_124.field_1070;
         long var31 = 6520094681864046471L;
         var4.add(var24);
         var12 = var9;
      }
   }

   static {
      d();
      long var0 = b ^ 24822575968196L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[9];
      int var7 = 0;
      String var6 = "[\u0013\u009bÑà¹êÞâàø\u0098\u0081\u000eµ.¦¦¼·p\u008a)@MXÿ+ÊÅ\u000b+8\u0018ø¯ý¤\u0002|ÿÞbxö¿zô\u0000pÒ\u0015\u0017`#¸¨\u0097\u0089WR{ë¶¦\u0014Y\u0095G\u000eÞî|\u008cW\nrÂGcw\u000fG\u000e\u0096É\u0016j, \u001b{\u00017{#\u0081%«\u0088\u0019b\u0004\u001a¾Aq¯ªÚ\u001a\u0095Z»ÿÉ±\rÿO\u0002È \u0018AÇUt;_\u008fÜv\u00142\u000bÁ\nØí\u0015e)áMìØNaf~å§_ö(\u00025\u0091O¡¹\u0002PºêW#mÒ\u00123-\u009cS@}\t\u009dN3o\u0011\u0007\u0012{\u00027\u009e5öÏù\u0080Ï\b\u0010¬ç\n\u0000ëãSÅKr-T,\u0017G\\\u0018Å\nE3&¡\u0098Oníä3j\u0085j´\u000e®\u0096cþåm\u009e";
      int var8 = "[\u0013\u009bÑà¹êÞâàø\u0098\u0081\u000eµ.¦¦¼·p\u008a)@MXÿ+ÊÅ\u000b+8\u0018ø¯ý¤\u0002|ÿÞbxö¿zô\u0000pÒ\u0015\u0017`#¸¨\u0097\u0089WR{ë¶¦\u0014Y\u0095G\u000eÞî|\u008cW\nrÂGcw\u000fG\u000e\u0096É\u0016j, \u001b{\u00017{#\u0081%«\u0088\u0019b\u0004\u001a¾Aq¯ªÚ\u001a\u0095Z»ÿÉ±\rÿO\u0002È \u0018AÇUt;_\u008fÜv\u00142\u000bÁ\nØí\u0015e)áMìØNaf~å§_ö(\u00025\u0091O¡¹\u0002PºêW#mÒ\u00123-\u009cS@}\t\u009dN3o\u0011\u0007\u0012{\u00027\u009e5öÏù\u0080Ï\b\u0010¬ç\n\u0000ëãSÅKr-T,\u0017G\\\u0018Å\nE3&¡\u0098Oníä3j\u0085j´\u000e®\u0096cþåm\u009e"
         .length();
      char var5 = ' ';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = b(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     c = var9;
                     d = new String[9];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "\u009dö\u0011\u00adD\u009e@vWþ\u001e\u00adC1D\u00ad\u001avB %ÁË@\u00104+Ê\u0094Á2)QÒ\u0087¸\u0013\"ý\u0097Þ";
                  var8 = "\u009dö\u0011\u00adD\u009e@vWþ\u001e\u00adC1D\u00ad\u001avB %ÁË@\u00104+Ê\u0094Á2)QÒ\u0087¸\u0013\"ý\u0097Þ".length();
                  var5 = 24;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 12887;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])g.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_204676", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         d[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_204676" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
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
               case 0 -> 61;
               case 1 -> 24;
               case 2 -> 28;
               case 3 -> 12;
               case 4 -> 55;
               case 5 -> 31;
               case 6 -> 3;
               case 7 -> 35;
               case 8 -> 41;
               case 9 -> 34;
               case 10 -> 8;
               case 11 -> 57;
               case 12 -> 10;
               case 13 -> 46;
               case 14 -> 36;
               case 15 -> 26;
               case 16 -> 40;
               case 17 -> 6;
               case 18 -> 18;
               case 19 -> 16;
               case 20 -> 29;
               case 21 -> 48;
               case 22 -> 43;
               case 23 -> 22;
               case 24 -> 1;
               case 25 -> 49;
               case 26 -> 52;
               case 27 -> 9;
               case 28 -> 11;
               case 29 -> 0;
               case 30 -> 25;
               case 31 -> 23;
               case 32 -> 4;
               case 33 -> 39;
               case 34 -> 47;
               case 35 -> 44;
               case 36 -> 54;
               case 37 -> 53;
               case 38 -> 2;
               case 39 -> 38;
               case 40 -> 19;
               case 41 -> 63;
               case 42 -> 30;
               case 43 -> 21;
               case 44 -> 59;
               case 45 -> 20;
               case 46 -> 15;
               case 47 -> 13;
               case 48 -> 32;
               case 49 -> 42;
               case 50 -> 50;
               case 51 -> 37;
               case 52 -> 5;
               case 53 -> 58;
               case 54 -> 7;
               case 55 -> 27;
               case 56 -> 33;
               case 57 -> 14;
               case 58 -> 51;
               case 59 -> 17;
               case 60 -> 56;
               case 61 -> 60;
               case 62 -> 45;
               default -> 62;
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

   private static void d() {
      h[0] = "K%rIoF@*c\u0006\u0012^S-jO";
      h[1] = "lvn`:1gy\u007f/[?lr{u";
      h[2] = "eK_{\u001eXnDN4yZ{ON\u007fB";
      h[3] = int.class;
      i[3] = "java/lang/Integer";
      h[4] = "LdZ\u001fvdP~XClp@}\u0013RkcF8^^i|BxY\u001fEsPbOPge`yP\\e\u007fG";
      h[5] = boolean.class;
      i[5] = "java/lang/Boolean";
      h[6] = "\\\u001b\u0006VUE@\u0001\u0004\nOQP\u0002O\u001bKYV\u0007\u0015VѸ";
      h[7] = "m)\u0011|T~q3\u0013 Nja0X1Jbg5\u0002|Ofr7XҪ";
      h[8] = "\u000be\u0010R@n\u0015m\n\u001d'o\u0004v\u0007G\u0001i";
      h[9] = "Lg\u0005k\u0019\u0000P}\u00077\u0003\u0014@~L&\u0004\u0007F;\u0001*\u0006\u0018B{\u0006k(\u001aNx\u0003+\u000f8B{\u0003\"\u000e\u0007";
      h[10] = "T+n]>\u0015J#t\u0012\\\tM>";
      h[11] = "tW\u0001*\u0002RhM\u0003v\u0018FxNHg\u001cN~K\u0012*\u0019JkIHș";
      h[12] = "o\t=~^:o\t*\"R5uB*<R r3xe\u0002";
      h[13] = "\bgz\u000f1|\bgmS=s\u0012,mM=f\u0015]?\u0013h";
      h[14] = "yG\rAwLe]\u000f\u001dmXu^D\fjKs\u001b\u001f\u001blUe\u001b9\u001bwPxR?\u001blUe";
      h[15] = "h\u001c\u0013du\u0016\u001d<\u0018kdY|2\u0013``\u0003\b";
      h[16] = "\u0014c@pbP\nkZ?\u001fQ\fkXv\u0006J\u0017lSc";
      h[17] = "\u0010J]\u0006\u00108\u001bELI}<\u001bYx\u0002O!\u001fEH\u0002";
      h[18] = "\u001b4?wO\u001f\u0007.=+U\u000b\u0017-v:Q\u0003\u0011(,w\\\u001a\u001dh><\\\u001e\u00014=w^\u0005\u0019+97YD\u00154?wx\u0004\u0017.97I8\u0011 =+X\u0004\u0017#";
      h[19] = "]*BhEVA0@4_BQ3\u000b%XQWvF)ZNS6AhtL_5D(SgS,D";
      h[20] = "da_\u001eG\tx{]B]\u001dhx\u0016SY\u0015n}L\u001e\\\u0011{\u007f\u0016\u008a";
      h[21] = ",U\u0014Y\u000750O\u0016\u0005\u001d! L]\u0014\u001a2&\t\u0010\u0018\u0018-\"I\u0017Y6/.J\u0012\u0019\u0011\u00157N\u001f\u0004";
      h[22] = "I\u0005\u0001>{GU\u001f\u0003baSE\u001cHsf@CY\u000f~}WT\u0011\u0007slA\b>(qdWB";
      h[23] = "4/}\u0010x\u0007(5\u007fLb\u0013864]e\u0000>s|[k\u0006./\u007f\u0010C4><nKx\u0017";
      h[24] = "\u000f\u001cuAaGLJy\u0011\u0010X\\\u000b\u000fMuRX\u0011(fyKXw\u007f\u0017.ZJ\u000f=\u0010/J1\u001b<Z\u007fSZ\u0006(Cb7";
      h[25] = "^\u000bJ\u001d4X\u0017\u0013Yy-A\u0001\bM>=(\u0019\n\u001c\u0015:B\u001b\u0017@yhV\u000f\u0011G\t!N\u001cu";
      h[26] = "D7K\u0018\u0001i\u000fvHL`x\u0014.\u000fH'h}pNC\u0003?\u0002r\u0002\u0019\\\u0006D7K\u0018\u0001i\u000fvHL`";
      h[27] = "\u001c\u0018FM\u0004X^\u001fG]\u007fOJY>I\u001aM'\u001e\u0006J\u001bGWW\u001eY\u007f";
      h[28] = ">Lit\u001cj|Khdgs~16u\u000b\u007fcqlxXxd\r2r\u001bj\u0005";
      h[29] = "\rW&cBE\u0019X;hsɪ`\r o\u0017S\u0010D8|s";
      h[30] = "\u001f\"[nG\u0017R%Hc&Ó#d\rpDWY<V/\u001a'";
      h[31] = "\u001e=1+PNJ>|v>C\u001e>m6WP\u001e\u0003q*BE\u0003\u001ca7B,\u001f p#ZG\u00024i>>\u0017\u0012gj-BI\u0018$xL\u0005ML2a0[G\u000f \u0000s\u0003\u0017I4y.E\u0010MX";
      h[32] = "\u0016-&+\n*T,a0k#F$`Y\u0017:\u00178u3\u0015'KT";
      h[33] = "\u0014cQ\u0005Q\u0012\u0011*VSa\u0017\u0017.~S\u0004\u0015ziFP\u0005\u001f\n ^Ca";
      h[34] = "\u00113'@FeRe+\u00107zB$XF^iR\"{P7*\u0012c,GNwTd(+";
      h[35] = "\u0019KK\u001ci+D\rL\u0018\u00053Z\u001b\nOy5\\vM_? G\u0019\u000f^x;&";
      h[36] = "#MY[Y\u0001rR\u0007\u0018;\t\u001c\u0004UHP_'T\u0006HB`,VVB\u0004[|\u0005VP;";
      h[37] = "sQn\bR>|\u0002=\u0007>:#\u0002h\u0006imzQ4j\u000fj \r`\u0000\u00009s\u0002";
      h[38] = "\u001a@;H1/I[!I_}+\u0006=\u0012;6[O%\u0001_jUW'\u001f/#MDC";
      h[39] = "daw-R\u0002&`063\r0c\u000b2C\u0011Y#,`Y\f%}&#Km";
      h[40] = "x\u0015I>\u0005PwF\u001a1iT(FO0>\u0003q\u0014\u0013\\X\u0004+IG6WWxF";
      h[41] = "Z$Xwq\u0010\u0013<K\u0013x\u0007\u001b?[o\u0016[\u001f0Vtf\u0012\u0007#2zd\u001a\u001f>Vy'\u001e^Z\tm|\u0004\u0006*@uo`";
      h[42] = "\b\u0003b(D\u0004E\u0004q%%ϼ4Dp>ZU\u0004\tw-W";
      h[43] = "4mRSo%`?\u0013[\rp6,d\u000evt!1P\u001flx=P\u0013\u001dg{< Z\u0005t\u001f";
      h[44] = "x\u001e06P\t(K=4;\t~\u0019_%@\u000fjEd.@\u000emu5$T\u0019y\u001ceqY\u001b\u0012";
      h[45] = "+Nwn/9{Nyk\u001fu@\tky{>0@sj\u001fb>Xqto+&K\u0015";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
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

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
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
               var12 = n(84329351107181L, 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(84329351107181L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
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
               var23 = n(84329351107181L, 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'U' && var8 != 220 && var8 != 't' && var8 != 248) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 217) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 181) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'U') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 220) {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_204676" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
