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
import java.util.Map;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.C_50E836;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class C_DAF589 extends Command {
   private static final long b = C_D10D50.a(8573102036396746548L, 8120688543626570289L, MethodHandles.lookup().lookupClass()).a(233880825678203L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[43];
   private static final String[] i = new String[43];

   @CommandExecutor
   @CommandExecutor$Argument({"subfolder"})
   private String ц(Optional<String> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_DAF589.b J
      // 003: ldc2_w 93709348234193
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 1209113866384006046
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_BA455E.ɖ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 4
      // 019: ifnull 067
      // 01c: aload 0
      // 01d: ldc2_w 1210154350932817548
      // 020: lload 2
      // 021: pop2
      // 022: pop2
      // 023: invokevirtual java/util/Optional.isEmpty ()Z
      // 026: ifeq 07d
      // 029: goto 039
      // 02c: ldc2_w 1209943917177299028
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/C_DAF589.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: ldc2_w 1208632925739495531
      // 03c: lload 2
      // 03d: pop2
      // 03e: pop2
      // 03f: invokestatic net/minecraft/class_156.method_668 ()Lnet/minecraft/class_156$class_158;
      // 042: ldc2_w 1209805725115663821
      // 045: lload 2
      // 046: pop2
      // 047: pop2
      // 048: getstatic org/rusherhack/client/C_D4316F.ˠ Ljava/io/File;
      // 04b: ldc2_w 1210011276575783644
      // 04e: lload 2
      // 04f: pop2
      // 050: pop2
      // 051: checkcast java/io/File
      // 054: invokevirtual net/minecraft/class_156$class_158.method_672 (Ljava/io/File;)V
      // 057: goto 067
      // 05a: ldc2_w 1209943917177299028
      // 05d: lload 2
      // 05e: pop2
      // 05f: pop2
      // 060: checkcast net/minecraft/class_151
      // 063: invokestatic org/rusherhack/client/impl/C_DAF589.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 066: athrow
      // 067: sipush 23932
      // 06a: ldc2_w 8913666284778784879
      // 06d: lload 2
      // 06e: lxor
      // 06f: pop2
      // 070: pop
      // 071: ldc "Opened folder"
      // 073: ldc2_w 1208382067972272492
      // 076: lload 2
      // 077: pop2
      // 078: pop2
      // 079: checkcast java/lang/String
      // 07c: areturn
      // 07d: new java/io/File
      // 080: dup
      // 081: ldc2_w 1209805725115663821
      // 084: lload 2
      // 085: pop2
      // 086: pop2
      // 087: getstatic org/rusherhack/client/C_D4316F.ˠ Ljava/io/File;
      // 08a: aload 0
      // 08b: ldc2_w 1210073020505824199
      // 08e: lload 2
      // 08f: pop2
      // 090: pop2
      // 091: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 094: checkcast java/lang/String
      // 097: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 09a: ldc2_w 1208242040769402757
      // 09d: lload 2
      // 09e: pop2
      // 09f: pop2
      // 0a0: getstatic org/rusherhack/client/api/config/Configuration.CONFIG_DIRECTORY Ljava/nio/file/Path;
      // 0a3: aload 0
      // 0a4: ldc2_w 1210073020505824199
      // 0a7: lload 2
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 0ad: checkcast java/lang/String
      // 0b0: ldc2_w 1208468284192580871
      // 0b3: lload 2
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: checkcast java/lang/String
      // 0b9: invokeinterface java/nio/file/Path.resolve (Ljava/lang/String;)Ljava/nio/file/Path; 2
      // 0be: ldc2_w 1208342036178441208
      // 0c1: lload 2
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: invokeinterface java/nio/file/Path.toFile ()Ljava/io/File; 1
      // 0c9: new java/io/File
      // 0cc: dup
      // 0cd: ldc2_w 1209246841865258228
      // 0d0: lload 2
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0d6: ldc2_w 1209367582916985415
      // 0d9: lload 2
      // 0da: pop2
      // 0db: pop2
      // 0dc: getfield net/minecraft/class_310.field_1697 Ljava/io/File;
      // 0df: aload 0
      // 0e0: ldc2_w 1210073020505824199
      // 0e3: lload 2
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 0e9: checkcast java/lang/String
      // 0ec: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 0ef: ldc2_w 1208161066877049692
      // 0f2: lload 2
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: invokestatic java/util/Set.of (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Set;
      // 0f8: ldc2_w 1210290307631707649
      // 0fb: lload 2
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 103: astore 0
      // 104: aload 0
      // 105: ldc2_w 1210261601711550126
      // 108: lload 2
      // 109: pop2
      // 10a: pop2
      // 10b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 110: ifeq 179
      // 113: aload 0
      // 114: ldc2_w 1208573777896019308
      // 117: lload 2
      // 118: pop2
      // 119: pop2
      // 11a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 11f: checkcast java/io/File
      // 122: dup
      // 123: astore 5
      // 125: ldc2_w 1208121272112841013
      // 128: lload 2
      // 129: pop2
      // 12a: pop2
      // 12b: invokevirtual java/io/File.exists ()Z
      // 12e: aload 4
      // 130: ifnull 141
      // 133: ifeq 104
      // 136: aload 5
      // 138: ldc2_w 1209889951171052396
      // 13b: lload 2
      // 13c: pop2
      // 13d: pop2
      // 13e: invokevirtual java/io/File.isDirectory ()Z
      // 141: ifeq 104
      // 144: ldc2_w 1208632925739495531
      // 147: lload 2
      // 148: pop2
      // 149: pop2
      // 14a: invokestatic net/minecraft/class_156.method_668 ()Lnet/minecraft/class_156$class_158;
      // 14d: aload 5
      // 14f: ldc2_w 1210011276575783644
      // 152: lload 2
      // 153: pop2
      // 154: pop2
      // 155: checkcast java/io/File
      // 158: invokevirtual net/minecraft/class_156$class_158.method_672 (Ljava/io/File;)V
      // 15b: sipush 8469
      // 15e: ldc2_w 5475814581757670407
      // 161: lload 2
      // 162: lxor
      // 163: pop2
      // 164: pop
      // 165: ldc "<enc:5163ba42>"
      // 167: ldc2_w 1209331749755523395
      // 16a: lload 2
      // 16b: pop2
      // 16c: pop2
      // 16d: checkcast java/lang/String
      // 170: invokestatic org/rusherhack/client/C_50E836.ˤ (Ljava/lang/String;)Ljava/lang/String;
      // 173: aload 4
      // 175: ifnull 11f
      // 178: areturn
      // 179: sipush 20142
      // 17c: ldc2_w 2519005978646944699
      // 17f: lload 2
      // 180: lxor
      // 181: pop2
      // 182: pop
      // 183: ldc "Folder does not exist"
      // 185: ldc2_w 1208382067972272492
      // 188: lload 2
      // 189: pop2
      // 18a: pop2
      // 18b: checkcast java/lang/String
      // 18e: areturn
   }

   public C_DAF589() {
      long var1 = b ^ 110152443234035L;
      int var10001 = 3 >> 1;
      short var10003 = 26665;
      long var10004 = 5554331149716117532L ^ var1;
      String var4 = C_50E836.ˤ("ZmPsSrYyPo");
      short var8 = 24433;
      long var10005 = 7481214501051985733L ^ var1;
      super(var4, "Opens a folder to the rusherhack directory");
      int var5 = 1;
      String[] var3 = new String[var10001];
      var5 = (boolean)1;
      var5 = 2 & 5;
      boolean var10 = true;
      short var9 = 6792;
      var10005 = 1140322973216942782L ^ var1;
      var10005 = -726669686771649439L;
      var3[var5] = C_50E836.ˤ("SrYyPo");
      b<"ñ">(this, var3, -727936063892911786L, var1);
   }

   static {
      d();
      long var0 = b ^ 73656858676848L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[6];
      int var7 = 0;
      String var6 = "8T-\u0081\u0001\u0019\u0094\u000b3Æ¸ÙpÑ÷ôè\u0092\u0005Þ¼)Ü/7C\u0089¢wo\u0002\u0019P\n½NÅm\u0017³FÁC[ÃUmÅ»=\u0019uSÓ\u008eÔTp\u0081\u0093GóÓx\u0093$©v·onÎ]¢feJØÊ\n\n\u0099«\u0013\u001d\u0017\u0087âò\u009bX×P·Þ\u0086\u001e\u0002m¦ \\Ëh\u0084JÖý³þTsÎ(\u001c±\u0092y2Ùò-\u0086âÝF]<8\u009f\u0094\u008eº`Ñ\u0016Fñ\u0018VçÎ`ãîQþ\u008b\u0003±!ð¤I\u0010>\u0091m\u001e² \u0081z«\u0004ÝÊd\u008f{\r";
      int var8 = "8T-\u0081\u0001\u0019\u0094\u000b3Æ¸ÙpÑ÷ôè\u0092\u0005Þ¼)Ü/7C\u0089¢wo\u0002\u0019P\n½NÅm\u0017³FÁC[ÃUmÅ»=\u0019uSÓ\u008eÔTp\u0081\u0093GóÓx\u0093$©v·onÎ]¢feJØÊ\n\n\u0099«\u0013\u001d\u0017\u0087âò\u009bX×P·Þ\u0086\u001e\u0002m¦ \\Ëh\u0084JÖý³þTsÎ(\u001c±\u0092y2Ùò-\u0086âÝF]<8\u009f\u0094\u008eº`Ñ\u0016Fñ\u0018VçÎ`ãîQþ\u008b\u0003±!ð¤I\u0010>\u0091m\u001e² \u0081z«\u0004ÝÊd\u008f{\r"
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
                     d = new String[6];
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

                  var6 = "©\u001fÌ\u0016¥QX¢\u0092o¢\u009d\u001a%©ÀUR»)^\u0018\u008cJ\u0018$MØw[oÙ\u0084ø\t\u0081cbgðYkÇ~\u0081ñöe]";
                  var8 = "©\u001fÌ\u0016¥QX¢\u0092o¢\u009d\u001a%©ÀUR»)^\u0018\u008cJ\u0018$MØw[oÙ\u0084ø\t\u0081cbgðYkÇ~\u0081ñöe]".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17877;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_DAF589", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_DAF589" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 45;
               case 1 -> 35;
               case 2 -> 31;
               case 3 -> 9;
               case 4 -> 47;
               case 5 -> 57;
               case 6 -> 7;
               case 7 -> 30;
               case 8 -> 15;
               case 9 -> 17;
               case 10 -> 16;
               case 11 -> 32;
               case 12 -> 28;
               case 13 -> 39;
               case 14 -> 21;
               case 15 -> 63;
               case 16 -> 11;
               case 17 -> 26;
               case 18 -> 38;
               case 19 -> 18;
               case 20 -> 46;
               case 21 -> 60;
               case 22 -> 59;
               case 23 -> 33;
               case 24 -> 49;
               case 25 -> 51;
               case 26 -> 61;
               case 27 -> 20;
               case 28 -> 24;
               case 29 -> 43;
               case 30 -> 27;
               case 31 -> 53;
               case 32 -> 40;
               case 33 -> 52;
               case 34 -> 8;
               case 35 -> 10;
               case 36 -> 50;
               case 37 -> 54;
               case 38 -> 19;
               case 39 -> 4;
               case 40 -> 2;
               case 41 -> 44;
               case 42 -> 5;
               case 43 -> 58;
               case 44 -> 62;
               case 45 -> 6;
               case 46 -> 3;
               case 47 -> 56;
               case 48 -> 37;
               case 49 -> 0;
               case 50 -> 34;
               case 51 -> 14;
               case 52 -> 25;
               case 53 -> 36;
               case 54 -> 48;
               case 55 -> 13;
               case 56 -> 12;
               case 57 -> 1;
               case 58 -> 22;
               case 59 -> 23;
               case 60 -> 42;
               case 61 -> 55;
               case 62 -> 41;
               default -> 29;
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
      h[0] = "cn\bLvg\u007ft\n\u0010lsowA\u0001k`i2\f\ri\u007fmr\u000bLEp\u007fh\u001d\u0003gfOs\u0002\u000fe|h";
      h[1] = "Znz>:\u0003/Nq1+LRVb6\"\u0005:";
      h[2] = void.class;
      i[2] = "java/lang/Void";
      h[3] = "\u001e\u0002K\r\u001em\u0002\u0018IQ\u0004y\u0012\u001b\u0002@\u0000q\u0014\u001eX\rΨ";
      h[4] = "FSN2\u00102M\\_}m*^[V4";
      h[5] = "\u0000y-]0\u0018\u001cc/\u0001*\f\f`d\u0010.\u0004\ne>]+\u0000\u001fgdÉ";
      h[6] = "\u0014\u00004`\rv\u0011O\u0004hOz";
      h[7] = boolean.class;
      i[7] = "java/lang/Boolean";
      h[8] = "P\u0006t\u0006\"iN\u000enI_yN";
      h[9] = "=P^^H?6_O\u0011)1=TKK";
      h[10] = "P\f$){;L\u0016&ua/\\\u0015mde'Z\u00107)h>VP hg(V\u0019mDf Y\u0017$r{/K\u0017,i";
      h[11] = "z-R\u001f\u0013?y#\n\u0018T=ubt\u001fI9";
      h[12] = " @n\u0000qI<Zl\\k],Y'MoU*\\}\u0000bL&\u001c|ZjP<\u001cfLiY,Fz\u0000SP.Kl\\NY<AhIf";
      h[13] = "\ts08F\u0015\u0017{*w!\u0014\u0006`'-\u0007\u0012";
      h[14] = "\u0003\u0006h/uG\u0003\u0006\u007fsyH\u0019M\u007fmy]\u001e<-4.";
      h[15] = "qT{\u0000q\u0010qTl\\}\u001fk\u001flB}\nln>\u001b*]|]n]o&.\u00047";
      h[16] = "]vZ2N\u0017AlXnT\u0003Qo\u0013\u007fP\u000bWjI2ѣ";
      h[17] = "aH&\u0004\u0006o}R$X\u001c{mQoI\u0018skT5\u0004\u001dw~Vo͝";
      h[18] = "\u0002>\u0019h\u0010c\u0002>\u000e4\u001cl\u0018u\u000e*\u001cy\u001f\u0004\\sL";
      h[19] = "\u001e\n:{\u0019[\u0000\u0002 4x^\u0000\u0002#tVB";
      h[20] = "^e\fSJeB\u007f\u000e\u000fPqR|E\u001eTyTy\u001fSY`X9,\u0011WrP{\u0018";
      h[21] = "$j2;O\u001b$j%gC\u0014>!%yC\u00019Pu$\u0012";
      h[22] = "\u0014L<\u0007e=V\u0007'\u0004\u001aȎ/\f=\u0010j,\u0010S'\u0019fP";
      h[23] = "\u0012=\u001a\\mf\t.@-4v\u001d\u000b@L4a\u001c9$V?y\u001a>]\u0014#aqx\u001dR6#\u001bs^Jf\u001a";
      h[24] = "F'\u001eIs\u0003\u0004\"\u001eS\u001a\u0003\n>\u0017WanG4\u0007\u0011h\f\u001an\u0010J\u001a";
      h[25] = "}mK\u001aS\u001b=k\t[j\u0006.\u0016\f\u0006WZ+wK\u0005T\u0011@(^WQ\n!o]T\u001aa~z\u000fQ\u0001\u00009y\f\u001aj\\;oBS\u0010\u001c=-\u0003j";
      h[26] = "uA3T`w#\u000e?X\u0000\u0002\r6@dO\u001e\u00061ThK\u0015\r*_%?46\u0010eU=+q\b";
      h[27] = "\r[\u0012R5r\u000fDUJ^~Uh\u000fV3\u0002\u000e^\u001cP7oL[\u001cJ^";
      h[28] = "\u000eT\u0015zer\u000fJ\u0004<\u0014#>\u001f\u0017+ds\u0001@\r\"h\u000f\u0004X\u00032h0[B\n>\u0014";
      h[29] = "e\tmzMpg\u0016*b&z7\u000fv~XmZNlsV|e\u0011vzZ\u0000e\tmzMpg\u0016*b&";
      h[30] = "0h\t}n\u0014j:E$\u000bHlwD@5B<<S!rA?w8";
      h[31] = "^!DqJfK L1 }Z1\u001dlLO\tsM\u000bI|\r3@zKuUs}";
      h[32] = "\u00119^AkI\u0004%GF\u0012ʟ{`\\Yp\u001e\u0016\"YYj";
      h[33] = "\u0000t;a\r\u0016Bq;{d\u001aG@(y\t\u0010@k3rdFWgsq\u0006\u001b\rp(\u0003";
      h[34] = "+[\r&3!$]^,Tp@\n\u0018q.i%\u000eU25\u0019+\u001dU:$|/P\u0016!T";
      h[35] = "lHE\u007f\b~nA\u001d?5jhP\u001ffYX;\u0013E\u0001\twwN\u0016lKrwT\u007f;\fpn\u0015\u00150Oh>,";
      h[36] = "\u001c g\f\u001afAr*\tg9\u001dbW]\u000bkKu6\u001a\bh\u0000\u001e";
      h[37] = "GJ*kz)\u001a\u0018gn\u0007xP9\u007f|{h+Iqo=kI\u0014+xf\u0019";
      h[38] = "\u001e\u001aa2\u0019VDH-k|\fF\u000e\u0016b\f\u0010/H;dF\u001eM\u0015as\u001dl";
      h[39] = "`G+R\u0007^ Ai\u0013>E!Q(KBC'<cM\u000f\u00198\u00069\u001fC@]";
      h[40] = "\u001e\u0011%dpG\bD>#\u001fH\u0018-7bxRMI>|`P";
      h[41] = "\u001b\u0004\u001e\u0010,u\u001b\u001e\u000b\u000bOʡ!Z\u001d\u0013?1\u001e\u0005\u0007\u001a3M\u001b\u001d\t\n3rD\u0007\u0000\u0006O";
      h[42] = ")]FN)\u0013 C^L\u0017\u0019%JE]@Nz\u0016\u001e1+\u000f6EH\\i\n6_";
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
               var12 = n(646433277036153L, 0L);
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
               var23 = n(646433277036153L, 0L);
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
               var23 = n(646433277036153L, 0L);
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
         if (var8 != 234 && var8 != 'y' && var8 != 'a' && var8 != 211) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 241) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'L') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 234) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'a') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_DAF589" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
