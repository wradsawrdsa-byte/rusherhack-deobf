package org.rusherhack.core.notification;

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
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public enum NotificationType {
   WARNING,
   DEBUG,
   INFO,
   HINT,
   ERROR;

   // $VF: synthetic field
   private static final NotificationType[] W;
   private final int Œ;
   private final long Ǿ;
   private static String[] Ǳ;
   private static final long a = C_D10D50.a(107217840482376837L, 2413503203197422508L, MethodHandles.lookup().lookupClass()).a(194565931136902L);
   private static final Object[] b = new Object[37];
   private static final String[] c = new String[37];

   public long getLifeSpan() {
      long var1 = a ^ 100550814554966L;
      long var10001 = -7552993192426454018L;
      return this.Ǿ;
   }

   private NotificationType(int var3, long var4) {
      this.Œ = var3;
      this.Ǿ = var4;
   }

   public static NotificationType fromTypeID(int param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/notification/NotificationType.a J
      // 03: ldc2_w 8822999258959
      // 06: lxor
      // 07: lstore 1
      // 08: iload 0
      // 09: istore 6
      // 0b: ldc2_w 6572448749440836800
      // 0e: lload 1
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/core/notification/NotificationType.Ɓ ()[Ljava/lang/String;
      // 14: ldc2_w 6573101038312598823
      // 17: lload 1
      // 18: pop2
      // 19: pop2
      // 1a: invokestatic org/rusherhack/core/notification/NotificationType.values ()[Lorg/rusherhack/core/notification/NotificationType;
      // 1d: dup
      // 1e: astore 4
      // 20: arraylength
      // 21: istore 5
      // 23: astore 3
      // 24: bipush 3
      // 25: bipush 4
      // 26: iand
      // 27: bipush 1
      // 28: dup
      // 29: pop2
      // 2a: dup
      // 2b: istore 0
      // 2c: iload 5
      // 2e: if_icmpge 71
      // 31: aload 4
      // 33: iload 0
      // 34: aaload
      // 35: dup
      // 36: astore 7
      // 38: ldc2_w 6572540812326922172
      // 3b: lload 1
      // 3c: pop2
      // 3d: pop2
      // 3e: invokevirtual org/rusherhack/core/notification/NotificationType.getTypeID ()I
      // 41: aload 3
      // 42: ifnull 6e
      // 45: iload 6
      // 47: if_icmpne 6a
      // 4a: goto 5a
      // 4d: ldc2_w 6573001201707954517
      // 50: lload 1
      // 51: pop2
      // 52: pop2
      // 53: checkcast net/minecraft/class_151
      // 56: invokestatic org/rusherhack/core/notification/NotificationType.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 59: athrow
      // 5a: aload 7
      // 5c: areturn
      // 5d: ldc2_w 6573001201707954517
      // 60: lload 1
      // 61: pop2
      // 62: pop2
      // 63: checkcast net/minecraft/class_151
      // 66: invokestatic org/rusherhack/core/notification/NotificationType.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 69: athrow
      // 6a: iinc 0 1
      // 6d: iload 0
      // 6e: goto 2c
      // 71: aconst_null
      // 72: aload 3
      // 73: ifnonnull ad
      // 76: ldc2_w 6572428781548130754
      // 79: lload 1
      // 7a: pop2
      // 7b: pop2
      // 7c: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 7f: ifeq a3
      // 82: goto 92
      // 85: ldc2_w 6573001201707954517
      // 88: lload 1
      // 89: pop2
      // 8a: pop2
      // 8b: checkcast net/minecraft/class_151
      // 8e: invokestatic org/rusherhack/core/notification/NotificationType.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 91: athrow
      // 92: bipush 0
      // 93: goto a4
      // 96: ldc2_w 6573001201707954517
      // 99: lload 1
      // 9a: pop2
      // 9b: pop2
      // 9c: checkcast net/minecraft/class_151
      // 9f: invokestatic org/rusherhack/core/notification/NotificationType.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a2: athrow
      // a3: bipush 1
      // a4: ldc2_w 6572622565243902618
      // a7: lload 1
      // a8: pop2
      // a9: pop2
      // aa: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // ad: areturn
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var27 = a ^ 137743946473540L;
      a();
      long var10000 = 3187829532742833099L;
      if (Ɓ() == null) {
         a<"C">(new String[5], 3188499128491635100L, var27);
      }

      Cipher var19;
      Cipher var32 = var19 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var27 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var20 = 1; var20 < 8; var20++) {
         var10003[var20] = (byte)((int)(var27 << var20 * 8 >>> 56));
      }

      var32.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[5];
      int var24 = 0;
      String var23 = "áZÑã\u0092\u009dJç\b+¢\u009c¡ö,Rí\bÂ\u0015\u009e\t²YÑ=";
      int var25 = "áZÑã\u0092\u009dJç\b+¢\u009c¡ö,Rí\bÂ\u0015\u009e\t²YÑ=".length();
      char var22 = '\b';
      int var31 = -1;

      label71:
      while (true) {
         String var33 = var23.substring(++var31, var31 + var22);
         int var10001 = -1;

         while (true) {
            byte[] var26 = var19.doFinal(var33.getBytes("ISO-8859-1"));
            String var47 = a(var26).intern();
            switch (var10001) {
               case 0:
                  var18[var24++] = var47;
                  if ((var31 += var22) >= var25) {
                     Cipher var13;
                     Cipher var35 = var13 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var27 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var14 = 1; var14 < 8; var14++) {
                        var10003[var14] = (byte)((int)(var27 << var14 * 8 >>> 56));
                     }

                     var35.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var15 = 5206615329504714869L;
                     byte[] var17 = var13.doFinal(
                        new byte[]{
                           (byte)((int)(var15 >>> 56)),
                           (byte)((int)(var15 >>> 48)),
                           (byte)((int)(var15 >>> 40)),
                           (byte)((int)(var15 >>> 32)),
                           (byte)((int)(var15 >>> 24)),
                           (byte)((int)(var15 >>> 16)),
                           (byte)((int)(var15 >>> 8)),
                           (byte)((int)var15)
                        }
                     );
                     long var51 = ((long)var17[0] & 255L) << 56
                        | ((long)var17[1] & 255L) << 48
                        | ((long)var17[2] & 255L) << 40
                        | ((long)var17[3] & 255L) << 32
                        | ((long)var17[4] & 255L) << 24
                        | ((long)var17[5] & 255L) << 16
                        | ((long)var17[6] & 255L) << 8
                        | (long)var17[7] & 255L;
                     var10001 = (byte)-1;
                     long var11 = var51;
                     Cipher var1;
                     Cipher var36 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var27 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var2 = 1; var2 < 8; var2++) {
                        var10003[var2] = (byte)((int)(var27 << var2 * 8 >>> 56));
                     }

                     var36.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var0 = new long[4];
                     int var4 = 0;
                     String var5 = "y*}Ù\u007f>,Ùy*}Ù\u007f>,Ù";
                     int var6 = "y*}Ù\u007f>,Ùy*}Ù\u007f>,Ù".length();
                     byte var3 = 0;

                     label47:
                     while (true) {
                        var10001 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
                        long[] var37 = var0;
                        var10001 = var4++;
                        long var53 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var67 = -1;

                        while (true) {
                           long var8 = var53;
                           byte[] var10 = var1.doFinal(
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
                           long var75 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var67) {
                              case 0:
                                 var37[var10001] = var75;
                                 if (var3 >= var6) {
                                    String var55 = var18[3];
                                    long var69 = 3188050390712819629L;
                                    String var56 = ItemUtils.$(var55);
                                    int var70 = 3 & 4;
                                    boolean var10005 = true;
                                    int var10006 = 4 ^ 5;
                                    INFO = new NotificationType(4 ^ 5, var0[0]);
                                    String var57 = var18[0];
                                    long var71 = 3188239353708744797L;
                                    String var58 = PlayerInput.$(var57);
                                    boolean var76 = true;
                                    WARNING = new NotificationType(2, var0[2]);
                                    String var59 = var18[1];
                                    long var72 = 3188050390712819629L;
                                    String var60 = ItemUtils.$(var59);
                                    var10005 = true;
                                    boolean var81 = true;
                                    ERROR = new NotificationType(3, var0[3]);
                                    String var61 = var18[2];
                                    long var73 = 3188239353708744797L;
                                    String var62 = PlayerInput.$(var61);
                                    var10005 = true;
                                    var81 = true;
                                    HINT = new NotificationType(4, var0[1]);
                                    String var63 = var18[4];
                                    long var74 = 3188050390712819629L;
                                    String var64 = ItemUtils.$(var63);
                                    var10005 = true;
                                    int var77 = (int)var11;
                                    var81 = true;
                                    DEBUG = new NotificationType(var77, var0[1]);
                                    var10000 = 3188096025122453622L;
                                    return;
                                 }
                                 break;
                              default:
                                 var37[var10001] = var75;
                                 if (var3 < var6) {
                                    continue label47;
                                 }

                                 var5 = "Û¢\u0089\u000b\u000b5n\u001d\u0010ÉÚ»L³\u009b3";
                                 var6 = "Û¢\u0089\u000b\u000b5n\u001d\u0010ÉÚ»L³\u009b3".length();
                                 var3 = 0;
                           }

                           byte var45 = var3;
                           var3 += 8;
                           var7 = var5.substring(var45, var3).getBytes("ISO-8859-1");
                           var37 = var0;
                           var10001 = var4++;
                           var53 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var67 = 0;
                        }
                     }
                  }

                  var22 = var23.charAt(var31);
                  break;
               default:
                  var18[var24++] = var47;
                  if ((var31 += var22) < var25) {
                     var22 = var23.charAt(var31);
                     continue label71;
                  }

                  var23 = " \u0084jÞÚ\u001a² \b(%¯ìõÿgQ";
                  var25 = " \u0084jÞÚ\u001a² \b(%¯ìõÿgQ".length();
                  var22 = '\b';
                  var31 = -1;
            }

            var33 = var23.substring(++var31, var31 + var22);
            var10001 = 0;
         }
      }
   }

   public int getTypeID() {
      long var1 = a ^ 37671171493357L;
      long var10001 = 4727476903973122957L;
      return this.Œ;
   }

   public static void Լ(String[] var0) {
      Ǳ = var0;
   }

   public static String[] Ɓ() {
      return Ǳ;
   }

   private static class_151 a(class_151 var0) {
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
               case 0 -> 29;
               case 1 -> 16;
               case 2 -> 23;
               case 3 -> 34;
               case 4 -> 46;
               case 5 -> 45;
               case 6 -> 18;
               case 7 -> 8;
               case 8 -> 49;
               case 9 -> 17;
               case 10 -> 4;
               case 11 -> 47;
               case 12 -> 24;
               case 13 -> 28;
               case 14 -> 26;
               case 15 -> 38;
               case 16 -> 5;
               case 17 -> 30;
               case 18 -> 2;
               case 19 -> 42;
               case 20 -> 61;
               case 21 -> 39;
               case 22 -> 25;
               case 23 -> 22;
               case 24 -> 43;
               case 25 -> 32;
               case 26 -> 9;
               case 27 -> 19;
               case 28 -> 20;
               case 29 -> 56;
               case 30 -> 21;
               case 31 -> 51;
               case 32 -> 55;
               case 33 -> 41;
               case 34 -> 27;
               case 35 -> 12;
               case 36 -> 50;
               case 37 -> 31;
               case 38 -> 54;
               case 39 -> 60;
               case 40 -> 40;
               case 41 -> 10;
               case 42 -> 48;
               case 43 -> 35;
               case 44 -> 11;
               case 45 -> 0;
               case 46 -> 58;
               case 47 -> 57;
               case 48 -> 63;
               case 49 -> 1;
               case 50 -> 37;
               case 51 -> 6;
               case 52 -> 36;
               case 53 -> 7;
               case 54 -> 53;
               case 55 -> 62;
               case 56 -> 13;
               case 57 -> 15;
               case 58 -> 3;
               case 59 -> 59;
               case 60 -> 14;
               case 61 -> 33;
               case 62 -> 52;
               default -> 44;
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
      b[0] = "\u0000=qL\u000b\u0003\u001c's\u0010\u0011\u0017\f$8\u0001\u0016\u0004\nax\r\r\u001f\t&u\u0003\r\u001f\u0000!8,\u0016\u0002\u0006)\u007f\u0001\u0018\u0002\u0006 x6\u0000\u0006\n";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "&ol\rxP\u000fVp\u0017z\f\u0015B`\u00141\u001d\u0012QfQq\u0011\tJe\u0016|\u001f\tJl\u001110\u0012Wj\u0019v\u001d\u001cWj\u0010q*\u0004SfD";
      b[3] = "!5C\u0001BK=/A]X_-,\nL_L+iWJDJ')C\u0001c[:3MAW";
      b[4] = boolean.class;
      c[4] = "java/lang/Boolean";
      b[5] = "(wg\u0010\u001eU]Wl\u001f\u000f\u001a O\u007f\u0018\u0006SH";
      b[6] = void.class;
      c[6] = "java/lang/Void";
      b[7] = "\u00139\u0019X\u001d\"\u00139\u000e\u0004\u0011-\tr\u000e\u001a\u00118\u000e\u0003\\CA";
      b[8] = "\u0001M\r\u001d<\u0007(t\u0011\u0007>[2`\u0001\u0004uJ5s\u0007A5F.h\u0004\u00068H.h\r\u0001ug5u\u000b\t2J;u\u000b\u00005}#q\u0007T";
      b[9] = "3F.D\\\u00038I?\u000b7\u0001,J";
      b[10] = "nWsy}%eXb6\u0010%eEv";
      b[11] = ",PY*7\u0019'_HeJ\u00014XA,";
      b[12] = long.class;
      c[12] = "java/lang/Long";
      b[13] = "XW6s\u0003;-w=|\u0012tPo.{\u001b=8";
      b[14] = "Y<m\u0013y:E&oOc.U%$^g&S ~\u0013j?_`\u007fIb#E`CIn\"c:cQx";
      b[15] = "T^\u0005\u0016\u00122}g\u0019\f\u0010ngs\t\u000f[\u007f``\u000fJ\u001bs{{\f\r\u0016}{{\u0005\n[R`f\u0003\u0002\u001c\u007fnf\u0003\u000b\u001bHvb\u000f_";
      b[16] = "RhW&h~NrUzrj^q\u001ekvbXtD&{{T4E|sgN4_jpn^nC&Jg\\cUzSeMoD";
      b[17] = "3:rr%t85c=Dz3>gg";
      b[18] = "^\u001c\\(h^CUQUOdk)vUmLA\u0013F5p\u0005L";
      b[19] = "p\u0006\u0014}\u001e\u0000mO\u0019\u0000Հ`.\u0010Ul\u0011YgLUmt\\u\u0014\u0015\u007fI\t~K\r\u0000";
      b[20] = "_G\r{\b|\u0000D\u0017wk6n\u0001\u001dhZfSX\u001fs\u0012\u001aQL\u0011'\u0017'\bN\nok";
      b[21] = "e\u0017by\u0012}x^o\u0004ҍ\u001dc\u001cct\u0000};\u0019-xx";
      b[22] = "4u>@R/bpx\u0010kΓ\u000e,t\u000bW/pwx\u0013\u0006H";
      b[23] = ".z \u00143'5y!\u0005_aDx6\tn1y!4\u0012&M{5:F#p\"7!\u000e_";
      b[24] = "0\u0015\bi1\u000e-\\\u0005\u00144\u0003#;\tl6/\u0013gA~8\n&\u001d\u001b+#\u0001_";
      b[25] = ",\r\u0012i6-1D\u001f\u0014ǕMr\u001bSx9t;GSy\\";
      b[26] = "\u0019|c\u001e\\x\u00045nczU<S\\cYj\u0006sy\u0003D#\u000b";
      b[27] = "Cf0iu\u0004\u0015cv9LƇy?z\"p\u0004\u0007dv:!cEok(3^\u0010d40L";
      b[28] = "7,r\u0003\t\u0016g.pDi\u0013`6i\u0011.\u0003\tm%AQ\u001df6j\u001a\u0011m6 jM\u0015Po\"q\u0005iSw4k\u001c\u0012\u0003u6,|";
      b[29] = "Z}q\u001d`XG4|`Ǽ8\u0005ix\u00001VRe0\u000f";
      b[30] = "\tQTh|G\u0014\u0018Y\u0015\u007f'[\u001a\u0014o|V\u0006L\u0014{\u0016\u001a_\u0013^\u007fgG\t\u0013J\u0015";
      b[31] = "\u0004GY\u000bRq\u0019\u000eTvgX1sh0w\u0011\u0004GY\u000bRq\u0019\u000eT";
      b[32] = "\u000fqZl$\u0019\u00128W\u00110\u0010\u0004~GjN\u0010\u0019rZi.H\u001c<V\u0011";
      b[33] = "`\u0016<\u001bg#}_1fL\u0005A#L\t\u007f3r\u000e,\u00146>";
      b[34] = "I'rm=dTn\u007f\u0010\b\u0004O,s`/d\u0017)=l";
      b[35] = "N%HqOpSlE\feQg\u000b8cW`\\=X~\u001em";
      b[36] = "cW:\u0003T\u0019~\u001e7~Ťy5O)\u001aG\u0003o\u001a2\u0011";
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
               var12 = b(1231592172264259L, 0L);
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
               var23 = b(1231592172264259L, 0L);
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
               var23 = b(1231592172264259L, 0L);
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
         if (var8 != 'H' && var8 != 'x' && var8 != 201 && var8 != 214) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 218) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'C') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'H') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'x') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 201) {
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
         throw new RuntimeException("org/rusherhack/core/notification/NotificationType" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
