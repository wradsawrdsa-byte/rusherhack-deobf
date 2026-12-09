package org.rusherhack.client.impl.events.game.render;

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
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.local.LocalAccess;

public enum Enum_9629E1 {
   BOSS_HEALTH,
   PORTAL,
   POTION_EFFECTS_INVENTORY,
   SCREEN_EFFECT,
   TEXTURE,
   CROSSHAIR,
   SCOREBOARD,
   TOAST_NOTIFICATION,
   POTION_EFFECTS;

   // $VF: synthetic field
   private static final Enum_9629E1[] N;
   private final int ȅ;
   private static final long a = C_D10D50.a(6050162033673990663L, -3181030839821672737L, MethodHandles.lookup().lookupClass()).a(85976812085921L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d;
   private static final Object[] e = new Object[32];
   private static final String[] f = new String[32];

   public static Enum_9629E1 ύ(int param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/events/game/render/Enum_9629E1.a J
      // 03: ldc2_w 50288683899597
      // 06: lxor
      // 07: lstore 1
      // 08: iload 0
      // 09: istore 6
      // 0b: ldc2_w -8809620517665470334
      // 0e: lload 1
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/impl/events/game/render/C_A63281.Ü ()[Ljava/lang/String;
      // 14: ldc2_w -8809870962308876647
      // 17: lload 1
      // 18: pop2
      // 19: pop2
      // 1a: invokestatic org/rusherhack/client/impl/events/game/render/Enum_9629E1.values ()[Lorg/rusherhack/client/impl/events/game/render/Enum_9629E1;
      // 1d: dup
      // 1e: astore 4
      // 20: arraylength
      // 21: istore 5
      // 23: astore 3
      // 24: bipush 3
      // 25: bipush 2
      // 26: ishr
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
      // 38: ldc2_w -8809495792362187036
      // 3b: lload 1
      // 3c: pop2
      // 3d: pop2
      // 3e: getfield org/rusherhack/client/impl/events/game/render/Enum_9629E1.ȅ I
      // 41: aload 3
      // 42: ifnull 6e
      // 45: iload 6
      // 47: if_icmpne 6a
      // 4a: goto 5a
      // 4d: ldc2_w -8809187113080592837
      // 50: lload 1
      // 51: pop2
      // 52: pop2
      // 53: checkcast net/minecraft/class_151
      // 56: invokestatic org/rusherhack/client/impl/events/game/render/Enum_9629E1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 59: athrow
      // 5a: aload 7
      // 5c: areturn
      // 5d: ldc2_w -8809187113080592837
      // 60: lload 1
      // 61: pop2
      // 62: pop2
      // 63: checkcast net/minecraft/class_151
      // 66: invokestatic org/rusherhack/client/impl/events/game/render/Enum_9629E1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 69: athrow
      // 6a: iinc 0 1
      // 6d: iload 0
      // 6e: goto 2c
      // 71: aconst_null
      // 72: areturn
   }

   private Enum_9629E1(int var3) {
      this.ȅ = var3;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var20 = a ^ 54953533818149L;
      a();
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)((int)(var20 << var13 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[9];
      int var17 = 0;
      String var16 = "6&\u0080Eéa\u000e=R\u009b&F\u0000ZÀà\b%Üóà)`-\u001f\u0010óð\u001bC·\u0007\u0014Æ\"\";\u0096¢,\u0096\u000e\u0018Pß%¸/nìi\u00195\u009fÅ\u0002E$\u0017\u0006îyÒÙ«\u001fO\u0010Áç\u0089\u008f#\u0014ç0ÿ\u009eÌ(\u0083¸\tå\b\u0098´R)4^\u009c_\u0010ÆXë¿À\u0087b\u0005ð3C\u0016d\r4ã";
      int var18 = "6&\u0080Eéa\u000e=R\u009b&F\u0000ZÀà\b%Üóà)`-\u001f\u0010óð\u001bC·\u0007\u0014Æ\"\";\u0096¢,\u0096\u000e\u0018Pß%¸/nìi\u00195\u009fÅ\u0002E$\u0017\u0006îyÒÙ«\u001fO\u0010Áç\u0089\u008f#\u0014ç0ÿ\u009eÌ(\u0083¸\tå\b\u0098´R)4^\u009c_\u0010ÆXë¿À\u0087b\u0005ð3C\u0016d\r4ã"
         .length();
      char var15 = 16;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var16.substring(++var24, var24 + var15);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var12.doFinal(var25.getBytes("ISO-8859-1"));
            String var37 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var11[var17++] = var37;
                  if ((var24 += var15) >= var18) {
                     d = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[7];
                     int var3 = 0;
                     String var4 = "[î1%\u0099°Ë\u008aA&3xv2Ø§õþìª\u001f\u0015n\u009c¸LâJ5\u00012Ê»1\u0011£3\"ô`";
                     int var5 = "[î1%\u0099°Ë\u008aA&3xv2Ø§õþìª\u001f\u0015n\u009c¸LâJ5\u00012Ê»1\u0011£3\"ô`".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var41 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var62 = -1;

                        while (true) {
                           long var8 = var41;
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
                           long var77 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var62) {
                              case 0:
                                 var28[var10001] = var77;
                                 if (var2 >= var5) {
                                    b = var6;
                                    c = new Integer[7];
                                    String var43 = var11[5];
                                    long var64 = -7326089851122992540L;
                                    String var44 = CommandException.$(var43);
                                    int var65 = 5 >> 3;
                                    boolean var10005 = true;
                                    int var78 = 3 & 4;
                                    boolean var10006 = true;
                                    TEXTURE = new Enum_9629E1(var78);
                                    String var45 = var11[1];
                                    long var66 = -7326182428099298144L;
                                    String var46 = ItemReference.$(var45);
                                    boolean var79 = true;
                                    PORTAL = new Enum_9629E1(2 ^ 3);
                                    String var47 = var11[7];
                                    long var67 = -7326089851122992540L;
                                    String var48 = CommandException.$(var47);
                                    var10005 = true;
                                    var10006 = true;
                                    SCREEN_EFFECT = new Enum_9629E1(2);
                                    String var49 = var11[2];
                                    long var68 = -7326182428099298144L;
                                    String var50 = ItemReference.$(var49);
                                    var10005 = true;
                                    var10006 = true;
                                    POTION_EFFECTS = new Enum_9629E1(3);
                                    String var51 = var11[6];
                                    long var69 = -7326089851122992540L;
                                    String var52 = CommandException.$(var51);
                                    var10005 = true;
                                    var10006 = true;
                                    SCOREBOARD = new Enum_9629E1(4);
                                    String var53 = var11[0];
                                    long var70 = -7326182428099298144L;
                                    String var54 = ItemReference.$(var53);
                                    var10005 = true;
                                    var10006 = true;
                                    CROSSHAIR = new Enum_9629E1(5);
                                    String var55 = var11[4];
                                    long var71 = -7326089851122992540L;
                                    String var56 = CommandException.$(var55);
                                    int var72 = a<"v">(222, 5692356573033930470L ^ var20);
                                    var10005 = true;
                                    int var80 = a<"v">(1787, 8765261474207078596L ^ var20);
                                    var10006 = true;
                                    BOSS_HEALTH = new Enum_9629E1(var80);
                                    String var57 = var11[3];
                                    long var73 = -7326182428099298144L;
                                    String var58 = ItemReference.$(var57);
                                    int var74 = a<"v">(28453, 6292649125205176601L ^ var20);
                                    var10005 = true;
                                    int var81 = a<"v">(17307, 8134225340041911713L ^ var20);
                                    var10006 = true;
                                    TOAST_NOTIFICATION = new Enum_9629E1(var81);
                                    String var59 = var11[8];
                                    long var75 = -7326089851122992540L;
                                    String var60 = CommandException.$(var59);
                                    int var76 = a<"v">(1415, 6712454732187442110L ^ var20);
                                    var10005 = true;
                                    int var82 = a<"v">(10034, 2852439651625416969L ^ var20);
                                    var10006 = true;
                                    POTION_EFFECTS_INVENTORY = new Enum_9629E1(var82);
                                    long var29 = -7325235761673985890L;
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var77;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "¹#Õ¶<ÏÞhè2\u0092:\u008eâ\u0006¯";
                                 var5 = "¹#Õ¶<ÏÞhè2\u0092:\u008eâ\u0006¯".length();
                                 var2 = 0;
                           }

                           byte var35 = var2;
                           var2 += 8;
                           var7 = var4.substring(var35, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var41 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var62 = 0;
                        }
                     }
                  }

                  var15 = var16.charAt(var24);
                  break;
               default:
                  var11[var17++] = var37;
                  if ((var24 += var15) < var18) {
                     var15 = var16.charAt(var24);
                     continue label54;
                  }

                  var16 = "\u000ba\u0090·\u0084®\u000b1 9V\u001eW'2¿ Fi-J\u001b%ÂÜÇI\u008cû)\u009c\u0006\u0011ât\u0014³¢ìòð7Ïlðï2Òh";
                  var18 = "\u000ba\u0090·\u0084®\u000b1 9V\u001eW'2¿ Fi-J\u001b%ÂÜÇI\u008cû)\u009c\u0006\u0011ât\u0014³¢ìòð7Ïlðï2Òh".length();
                  var15 = 16;
                  var24 = -1;
            }

            var25 = var16.substring(++var24, var24 + var15);
            var10001 = 0;
         }
      }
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1128;
      if (c[var3] == null) {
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
         long var5 = b[var3];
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
         Object[] var9 = (Object[])d.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/events/game/render/Enum_9629E1", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         c[var3] = var15;
      }

      return c[var3];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/impl/events/game/render/Enum_9629E1" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 26;
               case 1 -> 11;
               case 2 -> 49;
               case 3 -> 63;
               case 4 -> 20;
               case 5 -> 42;
               case 6 -> 59;
               case 7 -> 37;
               case 8 -> 60;
               case 9 -> 19;
               case 10 -> 21;
               case 11 -> 39;
               case 12 -> 1;
               case 13 -> 46;
               case 14 -> 18;
               case 15 -> 13;
               case 16 -> 36;
               case 17 -> 15;
               case 18 -> 54;
               case 19 -> 38;
               case 20 -> 53;
               case 21 -> 62;
               case 22 -> 35;
               case 23 -> 23;
               case 24 -> 3;
               case 25 -> 32;
               case 26 -> 6;
               case 27 -> 33;
               case 28 -> 48;
               case 29 -> 24;
               case 30 -> 30;
               case 31 -> 17;
               case 32 -> 25;
               case 33 -> 12;
               case 34 -> 43;
               case 35 -> 45;
               case 36 -> 2;
               case 37 -> 4;
               case 38 -> 9;
               case 39 -> 34;
               case 40 -> 5;
               case 41 -> 10;
               case 42 -> 7;
               case 43 -> 22;
               case 44 -> 57;
               case 45 -> 55;
               case 46 -> 47;
               case 47 -> 41;
               case 48 -> 27;
               case 49 -> 0;
               case 50 -> 44;
               case 51 -> 50;
               case 52 -> 51;
               case 53 -> 40;
               case 54 -> 56;
               case 55 -> 58;
               case 56 -> 8;
               case 57 -> 16;
               case 58 -> 52;
               case 59 -> 28;
               case 60 -> 61;
               case 61 -> 29;
               case 62 -> 31;
               default -> 14;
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
      e[0] = ":Wn5+Q&Mli1E6N'x5M0K}50I%I'~/A;Qz5>E8@'i<J1@{5Ԛ";
      e[1] = "{\u0011\u0006\tCQR(\u001a\u0013A\rH<\n\u0010\n\u001cL4\f\u0015PQI0\u0019\u0017\n\u001aV8\u0007\u000fWQG<\u0004\u001e\n\rE3\r\u001eVQգf";
      e[2] = "*g!L\\n6}#\u0010Fz&~h\u0001Br {2LOk,; \u0007Oo0g#LMt(x'\fJ5$g!Lgo x\u0014\u0007H~7p(\u0001K";
      e[3] = "&r~#\u0019:-}old\">zf%";
      e[4] = "+8hH:\b7\"j\u0014 \u001c'!!\u0005'\u000f!dl\t%\u0010%$kH-\u0005'/\u007f\u0012!\u0012*9!%'\u0010)+a\u0002\r\u0005'/\u007f\u0012!\u0012*";
      e[5] = ",\u0005QF+m'\n@\t@o3\t";
      e[6] = "\u0006Ug7KJ\rZvx&J\rGb";
      e[7] = "M\u000eq\t&'d7m\u0013${~#}\u0010ojz+{\u00155'\u007f/n\u0017ol`'p\u000f2'q#s\u001eo{s,z\u001e3'Օy";
      e[8] = int.class;
      f[8] = "java/lang/Integer";
      e[9] = "Xc}3\u000b:Xcjo\u00075B(jq\u0007 EY8(W";
      e[10] = "=-}Tob\u0014\u0014aNm>\u000e\u0000qM&/\n\bwH|b\u000f\fbJ&)\u0010\u0004|R{b\u0001\u0000\u007fC&>\u0003\u000fvCzbԥZ";
      e[11] = "\r{ \u001f\u001d,\u0011a\"C\u00078\u0001biR\u00030\u0007g3\u001f\u00064\u0012eiT\u0019<\f}4\u001f\b8\u000fliC\n7\u0006l5\u001fș";
      e[12] = "d9\u0012\u0012Sr\u0011\u0019\u0019\u001dB=l\u0001\n\u001aKt\u0004";
      e[13] = "r\"-h{\ry-<'\u001a\u0003r&8}";
      e[14] = "\u00074Ixy\u0017\u0006r\u001bHV4{P,\bT/f\u000bLw#^XrM1q";
      e[15] = "zP\u001f\u0011;o{\u0016M!\u0003[\u00113|{\u0012\u0016zP\u001f\u0011;o{\u0016M";
      e[16] = "SC/L\u001c\u000bR\u0005}|#921\\:/?&2\\7$rSC/L\u001c\u000bR\u0005}";
      e[17] = "o(+\u000bO*nny;ȦSj-v\\Kc,hl[";
      e[18] = " (|\u000ev\u0005!n.>J;AK\u000bz\u0012G$)rZkFb{";
      e[19] = "E\u0004Sl\u0007]DB\u0001\\8o9a \u0016$m$wmg\\\u001aN_\u0014f\u001aH";
      e[20] = "\u0010|\u0010\u0018|J\u0011:B(^3\u0014(SA{\u0002\u001azJI";
      e[21] = "\u0019\u0013<{E\u0012\u0018UnKHk\u001cHd2QSBP{6!UFJ{;\u0019\u000b^U\u007fK";
      e[22] = "LR9\u001a\u001d9M\u0014k*˭@H\u0006zC\u001aqFTcKy";
      e[23] = "\ng'2G/\u000b!u\u0002\u007f\u0011x\u0003EUe\u0011m\u0019WCh\u001fm\u0019^D#m\u000ef)fZlH4";
      e[24] = "\u0004\u0002!\u001bq7\u0006\u00180\u0017\u0017`=Yr\u0017e4Y\u0004?KzL\u0007\\ \bo(Z\u0011|\u0017\u0017";
      e[25] = "\u001f5\u001a\u0018Y\u001cEn\t\u001be\u0006M4\u001f\u0010\"\u0016$lSG\u0005\u0016\u001d7\u0001E\u0005x\u001eo\u000f\u000f\u001d\u001cC\"S\u0010eCA(\u0007A\u0001\u0019\u001a;\u0004}";
      e[26] = "HV^ om\u001c\u0015P`\u00160r\u0011\b=dd\u0016LEa{\u001cH\u0014Z\"nx\u0015Y\u0006=\u0016";
      e[27] = "\u000fjc9Lt\u000e,1\tpJh\u0014\u001aO\u007f@z\u001b\u0010BtVc\u0014\u001bWeKh\u0012\u0007X(6\u000bkmmQ7M9";
      e[28] = "DEJ.K\u0015E\u0003\u0018\u001eQ\u0005\u001b\u0007\u0019e/S\u0014\u0007\u001d}\u001e]F\u001e\u0015\u001e";
      e[29] = "4\u0005C 0G5C\u0011\u0010\u001eyTa*P\u0019wKf=\u0010o\u00011\n\u0019inGc";
      e[30] = "!\u0018\nX6O ^Xh\nqFfs.\u0005{Tiy#\u000em\u001a\u001c\u000bVbRc\u001dM\u0004";
      e[31] = "hZLz)H9\u0019\u001fkU§XW\no)\tg\u0005\u0017&0s";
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
               var12 = b(956327072004737L, 0L);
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
               var23 = b(956327072004737L, 0L);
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
               var23 = b(956327072004737L, 0L);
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
         if (var8 != 240 && var8 != 'i' && var8 != 222 && var8 != 241) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'E') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 186) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 240) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'i') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 222) {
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
         throw new RuntimeException("org/rusherhack/client/impl/events/game/render/Enum_9629E1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
