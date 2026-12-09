package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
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
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.bind.IBindManager;
import org.rusherhack.client.api.feature.hud.HudElement$Alignment;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_E62C16 extends ListHudElement {
   private final BooleanSetting Ż;
   private static final long e = C_D10D50.a(-8268448113110257608L, -2780312466763885149L, MethodHandles.lookup().lookupClass()).a(67870277876373L);
   private static final String[] f;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final Object[] q = new Object[51];
   private static final String[] u = new String[51];

   public C_E62C16() {
      long var1 = e ^ 53623911134812L;
      int var10001 = 2 ^ 3;
      short var10003 = 11183;
      long var10004 = 3380356933412499885L ^ var1;
      short var10005 = 17371;
      long var10006 = 6403767878039230939L ^ var1;
      super("MacroList");
      short var10007 = 31527;
      long var10008 = 6281437474775982372L ^ var1;
      var10008 = 5689780841253080890L;
      String var12 = "Commands";
      int var14 = 2 ^ 3;
      int var10010 = 2 ^ 3;
      long var10009 = 5688798000513169536L;
      this.Ż = new BooleanSetting(var12, Boolean.valueOf((boolean)var14));
      var10004 = 5689937046832415671L;
      String var4 = Scrollbar.$("Lists all of your macros and their keybinds");
      var10004 = 5688927526346377852L;
      this.setDescription(var4);
      int var5 = 1;
      Setting[] var3 = new Setting[var10001];
      var5 = (boolean)1;
      var5 = 5 >> 3;
      boolean var10 = true;
      long var11 = 5691803997715866830L;
      var3[var5] = this.Ż;
      e<"Ð">(this, var3, 5688175080267393578L, var1);
   }

   private boolean ƅ(C_17A0D4 var1) {
      long var2 = e ^ 33980620699060L;
      long var10000 = -8278819005045020932L;
      boolean var4 = C_C38417.Ԟ();
      var10000 = -8279284892640321569L;
      IBindManager var9 = RusherHackAPI.getBindManager();
      long var10001 = -8279318264140195233L;
      Object2ObjectMap var10 = var9.getBindRegistry();
      long var10002 = -8279838292941325109L;
      IKey var7;
      IKey var11 = var7 = (IKey)var10.get(var1);

      label26: {
         label25: {
            try {
               if (!var4) {
                  break label25;
               }

               if (var11 == null) {
                  break label26;
               }
            } catch (class_151 var6) {
               var10001 = -8279564341086151990L;
               throw a(var6);
            }

            var11 = var7;
         }

         try {
            var10001 = -8279619324359515351L;
            if (var11 != NullKey.INSTANCE) {
               int var16 = 4 ^ 5;
               return (boolean)(4 ^ 5);
            }
         } catch (class_151 var5) {
            var10001 = -8279564341086151990L;
            throw a(var5);
         }
      }

      boolean var15 = true;
      return false;
   }

   @Override
   public void tick() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_E62C16.e J
      // 003: ldc2_w 41347362060353
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w 67134560932555529
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/C_C38417.Ԟ ()Z
      // 014: aload 5
      // 016: invokespecial org/rusherhack/client/api/feature/hud/ListHudElement.tick ()V
      // 019: istore 3
      // 01a: new java/util/ArrayList
      // 01d: dup
      // 01e: ldc2_w 66632502489176272
      // 021: lload 1
      // 022: pop2
      // 023: pop2
      // 024: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 027: ldc2_w 67356019490711921
      // 02a: lload 1
      // 02b: pop2
      // 02c: pop2
      // 02d: invokevirtual org/rusherhack/client/C_D4316F.ѐ ()Lorg/rusherhack/client/impl/C_A4B63F;
      // 030: ldc2_w 63207149055421023
      // 033: lload 1
      // 034: pop2
      // 035: pop2
      // 036: invokevirtual org/rusherhack/client/impl/C_A4B63F.Ŭ ()Ljava/util/List;
      // 039: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // 03c: dup
      // 03d: astore 4
      // 03f: aload 5
      // 041: invokedynamic test (Lorg/rusherhack/client/impl/C_E62C16;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/C_E62C16.lambda$tick$0 (Lorg/rusherhack/client/impl/C_17A0D4;)Z, (Lorg/rusherhack/client/impl/C_17A0D4;)Z ]
      // 046: ldc2_w 63273827297238528
      // 049: lload 1
      // 04a: pop2
      // 04b: pop2
      // 04c: checkcast java/util/function/Predicate
      // 04f: invokeinterface java/util/Collection.removeIf (Ljava/util/function/Predicate;)Z 2
      // 054: aload 5
      // 056: ldc2_w 66282647667047447
      // 059: lload 1
      // 05a: pop2
      // 05b: pop2
      // 05c: invokevirtual org/rusherhack/client/api/feature/hud/ListHudElement.getMembers ()Ljava/util/List;
      // 05f: ldc2_w 67213788381242217
      // 062: lload 1
      // 063: pop2
      // 064: pop2
      // 065: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 06a: astore 0
      // 06b: pop
      // 06c: aload 0
      // 06d: ldc2_w 66886482573471120
      // 070: lload 1
      // 071: pop2
      // 072: pop2
      // 073: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 078: ifeq 0df
      // 07b: aload 0
      // 07c: ldc2_w 67091553708205156
      // 07f: lload 1
      // 080: pop2
      // 081: pop2
      // 082: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 087: checkcast org/rusherhack/client/api/feature/hud/ListHudElement$ListItem
      // 08a: dup
      // 08b: astore 6
      // 08d: iload 3
      // 08e: ifeq 0bd
      // 091: instanceof org/rusherhack/client/impl/C_DDF1A8
      // 094: iload 3
      // 095: ifeq 0f9
      // 098: goto 0a8
      // 09b: ldc2_w 66480201559775039
      // 09e: lload 1
      // 09f: pop2
      // 0a0: pop2
      // 0a1: checkcast net/minecraft/class_151
      // 0a4: invokestatic org/rusherhack/client/impl/C_E62C16.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a7: athrow
      // 0a8: ifeq 06c
      // 0ab: goto 0bb
      // 0ae: ldc2_w 66480201559775039
      // 0b1: lload 1
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: checkcast net/minecraft/class_151
      // 0b7: invokestatic org/rusherhack/client/impl/C_E62C16.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ba: athrow
      // 0bb: aload 6
      // 0bd: checkcast org/rusherhack/client/impl/C_DDF1A8
      // 0c0: astore 7
      // 0c2: aload 4
      // 0c4: aload 7
      // 0c6: ldc2_w 63077206064816261
      // 0c9: lload 1
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: getfield org/rusherhack/client/impl/C_DDF1A8.Ǻ Lorg/rusherhack/client/impl/C_17A0D4;
      // 0cf: ldc2_w 66517134679452016
      // 0d2: lload 1
      // 0d3: pop2
      // 0d4: pop2
      // 0d5: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 0da: pop
      // 0db: iload 3
      // 0dc: ifne 06c
      // 0df: aload 4
      // 0e1: ldc2_w 67213788381242217
      // 0e4: lload 1
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0ec: dup
      // 0ed: astore 0
      // 0ee: ldc2_w 66886482573471120
      // 0f1: lload 1
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0f9: ifeq 12f
      // 0fc: aload 0
      // 0fd: ldc2_w 67091553708205156
      // 100: lload 1
      // 101: pop2
      // 102: pop2
      // 103: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 108: checkcast org/rusherhack/client/impl/C_17A0D4
      // 10b: astore 6
      // 10d: aload 0
      // 10e: new org/rusherhack/client/impl/C_DDF1A8
      // 111: aload 5
      // 113: dup
      // 114: pop2
      // 115: dup
      // 116: aload 5
      // 118: dup_x2
      // 119: aload 5
      // 11b: aload 6
      // 11d: invokespecial org/rusherhack/client/impl/C_DDF1A8.<init> (Lorg/rusherhack/client/impl/C_E62C16;Lorg/rusherhack/client/api/feature/hud/ListHudElement;Lorg/rusherhack/client/impl/C_17A0D4;)V
      // 120: ldc2_w 63606728977933633
      // 123: lload 1
      // 124: pop2
      // 125: pop2
      // 126: checkcast org/rusherhack/client/api/feature/hud/ListHudElement$ListItem
      // 129: invokevirtual org/rusherhack/client/api/feature/hud/ListHudElement.add (Lorg/rusherhack/client/api/feature/hud/ListHudElement$ListItem;)V
      // 12c: goto 0ee
      // 12f: return
   }

   @Override
   public HudElement$Alignment getAlignment() {
      return super.getAlignment();
   }

   static {
      l();
      long var0 = e ^ 24367726759832L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[3];
      int var7 = 0;
      String var6 = "Ëª\u0016.¡¸mÎ«oNë\u0017\u0014\u008fF\u0015<\u008c\u009c²¼C(\u0090ÛD-r_*7ÓÅ\u000fÀ` ·\u0015\u0001 \u0086uOOÍºt\u0095h\u009aÖÛ\u008b¾·\u009f*ZºÉ\u0093Ã\u008aL\u0099tÝÔH±\u0002\u001cg.ó\u0018,»\u0018^w\u0011!\u001eÊª\u008a¸)\nÜ_aävÍþ|\u009eu»\u0005Á \u00025\u00adÒòß\u0003¸Ò\u0015Å4B\u0091ÛL±cpË\u0085\u0092»fMk\u0007FsþL\u0018";
      int var8 = "Ëª\u0016.¡¸mÎ«oNë\u0017\u0014\u008fF\u0015<\u008c\u009c²¼C(\u0090ÛD-r_*7ÓÅ\u000fÀ` ·\u0015\u0001 \u0086uOOÍºt\u0095h\u009aÖÛ\u008b¾·\u009f*ZºÉ\u0093Ã\u008aL\u0099tÝÔH±\u0002\u001cg.ó\u0018,»\u0018^w\u0011!\u001eÊª\u008a¸)\nÜ_aävÍþ|\u009eu»\u0005Á \u00025\u00adÒòß\u0003¸Ò\u0015Å4B\u0091ÛL±cpË\u0085\u0092»fMk\u0007FsþL\u0018"
         .length();
      char var5 = 'P';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = e(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            f = var9;
            o = new String[3];
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static class_151 a(class_151 var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 21752;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_E62C16", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = f[var5].getBytes("ISO-8859-1");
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
         throw new RuntimeException("org/rusherhack/client/impl/C_E62C16" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int S(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (u[var4] != null) {
         return var4;
      } else {
         Object var5 = q[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 56;
               case 1 -> 12;
               case 2 -> 14;
               case 3 -> 10;
               case 4 -> 61;
               case 5 -> 49;
               case 6 -> 33;
               case 7 -> 39;
               case 8 -> 28;
               case 9 -> 44;
               case 10 -> 3;
               case 11 -> 7;
               case 12 -> 46;
               case 13 -> 27;
               case 14 -> 51;
               case 15 -> 35;
               case 16 -> 34;
               case 17 -> 57;
               case 18 -> 41;
               case 19 -> 16;
               case 20 -> 45;
               case 21 -> 42;
               case 22 -> 9;
               case 23 -> 19;
               case 24 -> 17;
               case 25 -> 31;
               case 26 -> 47;
               case 27 -> 25;
               case 28 -> 6;
               case 29 -> 43;
               case 30 -> 26;
               case 31 -> 8;
               case 32 -> 5;
               case 33 -> 32;
               case 34 -> 4;
               case 35 -> 50;
               case 36 -> 20;
               case 37 -> 2;
               case 38 -> 58;
               case 39 -> 24;
               case 40 -> 1;
               case 41 -> 60;
               case 42 -> 54;
               case 43 -> 63;
               case 44 -> 55;
               case 45 -> 53;
               case 46 -> 37;
               case 47 -> 23;
               case 48 -> 38;
               case 49 -> 18;
               case 50 -> 59;
               case 51 -> 15;
               case 52 -> 36;
               case 53 -> 21;
               case 54 -> 11;
               case 55 -> 48;
               case 56 -> 0;
               case 57 -> 29;
               case 58 -> 30;
               case 59 -> 13;
               case 60 -> 40;
               case 61 -> 52;
               case 62 -> 62;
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

            u[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void l() {
      q[0] = "*\u0018V\u0007lX6\u0002T[vL&\u0001\u001fJrD \u0004E\u0007w@5\u0006\u001fʏ";
      q[1] = "\u0015\u001aD\u0002@?\t\u0000F^Z+\u0019\u0003\rO^#\u001f\u0006W\u0002['\n\u0004\rǗ";
      q[2] = boolean.class;
      u[2] = "java/lang/Boolean";
      q[3] = "$\u001aD e\u00068\u0000F|\u007f\u0012(\u0003\rm{\u001a.\u0006W ~\u001e;\u0004\rĀ";
      q[4] = "|UssRa|Ud/^nf\u001ed1^{ao6h\u000e";
      q[5] = "2i\u0014CS9.s\u0016\u001fI->p]\u000eM%8u\u0007C@<45\u0015\b@8(i\u0016CI995?\u0004R8\u0015n\u0017(M)0~\u001d\u0019";
      q[6] = "%\u0019x\u001f\\\u007f9\u0003zCFk)\u00001RBc/\u0005k\u001fOz#EyTO~?\u0019z\u001fF\u007f.ESX]~\u0002\u001e{tBo'\u000eqE\nF#\u0018kxZo'";
      q[7] = void.class;
      u[7] = "java/lang/Void";
      q[8] = "\u001b\u00166C|[\u0007\f4\u001ffO\u0017\u000f\u007f\u000ebG\u0011\n%CgC\u0004\b\u007fԔ";
      q[9] = ";K)'i\"'Q+{s67R`jw>1W:'r:$U`Π";
      q[10] = "X$ES\u0015xF,_\u001cwdA1";
      q[11] = "\u001d\u0013:5~-\u0003\u001b z6-\u0019\u00118=?6Y\">141\u0014\u001381";
      q[12] = "\u001d:\u00115\u001a$\u0001 \u0013i\u00000\u0011#Xx\u00048\u0017&\u00025з";
      q[13] = "h\u0000.!\u001eIv\b4nyHg\u001394_N";
      q[14] = "Hygg\u0016\u0012Cvv(w\u001cH}rr";
      q[15] = "u%,)*'i?.u03y<ed7 \u007fy8b,&s9,)\u001a=u;.f6\u0001\u007f#?n65";
      q[16] = "} [G9\\v/J\bU_x-HGy";
      q[17] = "&ShZ.D:Ij\u00064P*J!\u00170X,O{Z=A \u000fi\u0011=E<SjZ4D-\u000fG\u00018t%Db\u00112E";
      q[18] = "\u0003ww)>*\bxffC2\u001b\u007fo/";
      q[19] = "^7\u0006DgQB-\u0004\u0018}ER.O\tzVTk\u0007\u000ftPD7\u0004D\\bT$\u0015\u001fgAr*\u000f\f|CD7\u0000\byA";
      q[20] = ":xnvdu\u0013Arlf)\tUbo-8\u000eFd*p>\u0015@hjdu2Qupj5\u0006\u000f";
      q[21] = "#\f8G%\u0002?\u0016:\u001b?\u0016/\u0015q\n;\u001e)\u0010+G6\u0007%P*\u0000y2 \u001b2\f9\u0003\u000e\u001f,\f";
      q[22] = "h\u001a\u001az\u001a\u000bt\u0000\u0018&\u0000\u001fd\u0003S7\u0004\u0017b\u0006\tz\t\u000enF\b \u0001\u0012tF\u00126\u0002\u001bd\u001c\u000ez;\u001du\u0007\u00118\n\u001fu";
      q[23] = "i|@\u001a @ufBF:Tee\tW>\\c`S\u001a3Eo uA!]c|oU1^G^n";
      q[24] = "\u001a/\"q $\u00065 -:0\u00166k<>8\u001031q3!\u001cs'6<5[\u0014\u00076<58<+>54\u0007";
      q[25] = "\u0017dT'zM\u0013yT6gMPv\u001b!`Q\ny\u0016|{F\u0014u\u0019&g\n1r\u00107wPL_\u00188qG\n]\u001b\"";
      q[26] = "\u0019B|\nb1\u0005X~Vx%\u0015[5G\u007f6\u0013\u001eyM~ X[~]>\n\u0003\\wou=";
      q[27] = "9^Fd/\u0014\u007fX\u00005CGi\u000b}g>\u001e:\u0001\u0005!{_}gA*/\\=Y\u0002g,@\u0005";
      q[28] = "3W\u001av0\u001d7C\u0013|\u0000ǐ\u000eI\u0002zoMgS\u001fe";
      q[29] = "8xWGZo7w\u0002yő\u0002`,\u0005\u001fPl`'CG";
      q[30] = "h!+\u000b4R<s{\u000f[ŚVs'E$\u0003(|}O*>";
      q[31] = "\u0007\u000emI,5\bTgG\u00111U\n{H|\nVo,\u000e{{X\u0000zJz,8V{_l*Q\u0006#W\u007fK";
      q[32] = "\u0000\u0000#M\u0014v\u001e\u0006#\u0018\u007fx\u0002\u001d\u000eH\u0019{*\b\"@\u0010z\u0015a$\u0014\u0004)U^.H\u0015uo";
      q[33] = "'z;\u0012W\u0006|'a\t.й\u0017%j\u0005\u0011\u000e{q8U\u0015a";
      q[34] = "SUuBR\bR\u0000(E8HP^7\u0010\u007fX9\u0003-\u0014EWPSu\u001cV6SUuBR\bR\u0000(E8";
      q[35] = "\u0005LaR5\u007f\nC4lǀ\u0012O\u001ck\u0003\"{U\u0001tltu]\u0001o\u0005$-U\u0012\u000e";
      q[36] = "S\u001a/#u\u0011X@x&\n\fUZY0q\u001cBGm!k\u0010^&~#jLQ[|21\u00128\u001ad1xO\u0006Y)2dw";
      q[37] = "\u0004JUp\u0011\u0010J\u0019Pc/\u000fXUF\u001d\u001e\u0014E\u001c@fBP\tJ:";
      q[38] = "\u001a\u0019\"v.\u0002A\u0006?2\u0015Ԫ Z(fh]I\npn{<";
      q[39] = "\u000b\u0001{\u0014\u0016\u001c\u0004[q\u001a+\u0003H\rp\u0002W\u0005N`;\u0004D\u000f\n\u0019uWA\u001c4";
      q[40] = "8<@\\\u0004\u0013 =\\D8A5/.\u0012E^a)UN\u0001\u00127S\u001f^H\u0017\"(C\u001a\u0004AX";
      q[41] = "DN,-[\u0006\u0019O)2'DED-0[SRp!7[_ND7KJTOL+:VP\u0016NLwVRZ\u0013r4\u001bQF+";
      q[42] = "0s\u0017\u001e\u0003#~ \u0012\r=:hg>\u001eM&\u0001%\u001f\u001a@;huG\u0012SZ";
      q[43] = "\u0010`[tPo\u000f#L~>\\7\u0001kTxV<ZV'Rt\u001f(IdE~";
      q[44] = "zAq3dXuN$\ru5pJs4wDu\u001co2\u001c\u000ep\u001c'fm\u000b&\u0000!\r";
      q[45] = "3Q%V\u001f\u0018<\u000b/X\"\u001caU3WOf=M$\u0010X\u001da\thF\"_kY)HK\u000f3Q:)";
      q[46] = "68zd^Yme \u007f'϶\u0006i'\"]Ga2zxF";
      q[47] = "\u0015afx8\u001e\u001f=w$\u0002N\u0018 W'dM/1r'y]\u000f-\u001d&mO\n` >lS\u0012\\";
      q[48] = "\u001b\u0019,#f#K@|p_0uHm\u007fdu\bJ|$:\u001c\u001e]s$6a\u001cL(z_";
      q[49] = "\u0007-b\u001f\fmA+$N`8Vh\u001cM\u0005=Vn\" _6Jkd^Pl@eY";
      q[50] = "#\u0012Xd\u0003\u0018#\u0015C\u007f}\fM\u0018Y|FI0\u001aH'\u0018 &\rG'\u0014]$\u001c\u001cy}";
   }

   private static Class T(long var0, long var2) {
      Class var5 = null;
      int var4 = S(var0, var2);
      Object var6 = q[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(u[var4]);
            q[var4] = var5;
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
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = T(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = w(var12, var10, var11);
            if (var13 != null) {
               q[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = x(var14[var15], var10, var11);
                  if (var13 != null) {
                     q[var4] = var13;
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
               var12 = T(1001262781707568L, 0L);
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
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = u[var4];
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
               q[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = T(1001262781707568L, 0L);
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
                     q[var4] = var19;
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
               var23 = T(1001262781707568L, 0L);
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
         if (var8 != 241 && var8 != 235 && var8 != 210 && var8 != 213) {
            var11 = V(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 208) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 194) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = U(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 241) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 235) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 210) {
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

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("l".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_E62C16" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
