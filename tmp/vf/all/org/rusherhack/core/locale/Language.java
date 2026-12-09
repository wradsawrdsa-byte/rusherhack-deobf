package org.rusherhack.core.locale;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.local.LocalAccess;

public final class Language implements INamed {
   private final Locale Ź;
   private final HashMap<String, String> ѹ;
   private final String ʲ;
   private String ҥ;
   private static String Ѣ;
   private static final long a = C_D10D50.a(-4176225930053034308L, 7659273182305997274L, MethodHandles.lookup().lookupClass()).a(119220217197076L);
   private static final Object[] b = new Object[27];
   private static final String[] c = new String[27];

   @Override
   public String getName() {
      long var1 = a ^ 88806784747315L;
      long var10001 = -7121806836958921382L;
      return this.ʲ;
   }

   public Language(String param1, String param2, Locale param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/locale/Language.a J
      // 03: ldc2_w 43435485118273
      // 06: lxor
      // 07: lstore 4
      // 09: aload 0
      // 0a: aload 3
      // 0b: astore 0
      // 0c: astore 3
      // 0d: ldc2_w 7304813564364994121
      // 10: lload 4
      // 12: pop2
      // 13: pop2
      // 14: invokestatic org/rusherhack/core/locale/Language.ǰ ()Ljava/lang/String;
      // 17: aload 0
      // 18: aload 3
      // 19: dup_x1
      // 1a: aload 2
      // 1b: aload 1
      // 1c: aload 3
      // 1d: dup
      // 1e: dup_x2
      // 1f: invokespecial java/lang/Object.<init> ()V
      // 22: new java/util/HashMap
      // 25: aload 3
      // 26: dup
      // 27: pop2
      // 28: dup
      // 29: invokespecial java/util/HashMap.<init> ()V
      // 2c: putfield org/rusherhack/core/locale/Language.ѹ Ljava/util/HashMap;
      // 2f: putfield org/rusherhack/core/locale/Language.ʲ Ljava/lang/String;
      // 32: ldc2_w 7304466919998127854
      // 35: lload 4
      // 37: pop2
      // 38: pop2
      // 39: putfield org/rusherhack/core/locale/Language.ҥ Ljava/lang/String;
      // 3c: putfield org/rusherhack/core/locale/Language.Ź Ljava/util/Locale;
      // 3f: astore 6
      // 41: aload 6
      // 43: ifnonnull 81
      // 46: ldc2_w 7303088425076765230
      // 49: lload 4
      // 4b: pop2
      // 4c: pop2
      // 4d: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 50: ifeq 76
      // 53: goto 64
      // 56: ldc2_w 7304691113757259683
      // 59: lload 4
      // 5b: pop2
      // 5c: pop2
      // 5d: checkcast net/minecraft/class_151
      // 60: invokestatic org/rusherhack/core/locale/Language.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 63: athrow
      // 64: bipush 0
      // 65: goto 77
      // 68: ldc2_w 7304691113757259683
      // 6b: lload 4
      // 6d: pop2
      // 6e: pop2
      // 6f: checkcast net/minecraft/class_151
      // 72: invokestatic org/rusherhack/core/locale/Language.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 75: athrow
      // 76: bipush 1
      // 77: ldc2_w 7304503242160098795
      // 7a: lload 4
      // 7c: pop2
      // 7d: pop2
      // 7e: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 81: return
   }

   public String translate(String var1) {
      long var2 = a ^ 34750787396778L;
      long var10001 = -93588499873006874L;
      long var10002 = -93406788984425170L;
      return this.ѹ.get(var1);
   }

   public Map<String, String> getMap() {
      long var1 = a ^ 106025759403779L;
      long var10001 = -5396721702783766193L;
      return this.ѹ;
   }

   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/locale/Language.a J
      // 03: ldc2_w 2008272751572
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 1282065095910048476
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/locale/Language.ǰ ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: instanceof org/rusherhack/core/locale/Language
      // 1b: aload 4
      // 1d: ifnull ca
      // 20: ifeq c6
      // 23: goto 33
      // 26: ldc2_w 1281942112794788662
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/core/locale/Language.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: checkcast org/rusherhack/core/locale/Language
      // 37: astore 0
      // 38: aload 1
      // 39: ldc2_w 1282702897714622909
      // 3c: lload 2
      // 3d: pop2
      // 3e: pop2
      // 3f: getfield org/rusherhack/core/locale/Language.ʲ Ljava/lang/String;
      // 42: aload 0
      // 43: ldc2_w 1282702897714622909
      // 46: lload 2
      // 47: pop2
      // 48: pop2
      // 49: getfield org/rusherhack/core/locale/Language.ʲ Ljava/lang/String;
      // 4c: ldc2_w 1282201830321804374
      // 4f: lload 2
      // 50: pop2
      // 51: pop2
      // 52: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 55: aload 4
      // 57: ifnull ca
      // 5a: ifeq c6
      // 5d: goto 6d
      // 60: ldc2_w 1281942112794788662
      // 63: lload 2
      // 64: pop2
      // 65: pop2
      // 66: checkcast net/minecraft/class_151
      // 69: invokestatic org/rusherhack/core/locale/Language.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6c: athrow
      // 6d: aload 1
      // 6e: ldc2_w 1281296421089815864
      // 71: lload 2
      // 72: pop2
      // 73: pop2
      // 74: getfield org/rusherhack/core/locale/Language.Ź Ljava/util/Locale;
      // 77: aload 0
      // 78: ldc2_w 1281296421089815864
      // 7b: lload 2
      // 7c: pop2
      // 7d: pop2
      // 7e: getfield org/rusherhack/core/locale/Language.Ź Ljava/util/Locale;
      // 81: ldc2_w 1282120992130200559
      // 84: lload 2
      // 85: pop2
      // 86: pop2
      // 87: invokevirtual java/util/Locale.equals (Ljava/lang/Object;)Z
      // 8a: aload 4
      // 8c: ifnull ca
      // 8f: goto 9f
      // 92: ldc2_w 1281942112794788662
      // 95: lload 2
      // 96: pop2
      // 97: pop2
      // 98: checkcast net/minecraft/class_151
      // 9b: invokestatic org/rusherhack/core/locale/Language.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9e: athrow
      // 9f: ifeq c6
      // a2: goto b2
      // a5: ldc2_w 1281942112794788662
      // a8: lload 2
      // a9: pop2
      // aa: pop2
      // ab: checkcast net/minecraft/class_151
      // ae: invokestatic org/rusherhack/core/locale/Language.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b1: athrow
      // b2: bipush 5
      // b3: bipush 2
      // b4: ishr
      // b5: dup
      // b6: dup
      // b7: pop2
      // b8: ireturn
      // b9: ldc2_w 1281942112794788662
      // bc: lload 2
      // bd: pop2
      // be: pop2
      // bf: checkcast net/minecraft/class_151
      // c2: invokestatic org/rusherhack/core/locale/Language.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c5: athrow
      // c6: bipush 0
      // c7: bipush 1
      // c8: dup
      // c9: pop2
      // ca: ldc2_w 1282662124895389371
      // cd: lload 2
      // ce: pop2
      // cf: pop2
      // d0: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // d3: ifeq f4
      // d6: ldc "WtDWBb"
      // d8: ldc2_w 1282816825340697454
      // db: lload 2
      // dc: pop2
      // dd: pop2
      // de: checkcast java/lang/String
      // e1: invokestatic org/rusherhack/core/locale/Language.Ҩ (Ljava/lang/String;)V
      // e4: goto f4
      // e7: ldc2_w 1281942112794788662
      // ea: lload 2
      // eb: pop2
      // ec: pop2
      // ed: checkcast net/minecraft/class_151
      // f0: invokestatic org/rusherhack/core/locale/Language.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // f3: athrow
      // f4: ireturn
   }

   public Language(String var1, String var2) {
      this(var1, var2, Locale.forLanguageTag(var1));
   }

   public void add(String var1, String var2) {
      long var3 = a ^ 27560532804466L;
      long var10001 = -2779979590027453122L;
      long var10003 = -2779052516460749229L;
      this.ѹ.put(var1, var2);
   }

   public static Language getDefaultLanguage() {
      long var0 = a ^ 71169456761082L;
      long var10002 = 3666982591017422580L;
      return new Language(Locale.getDefault());
   }

   @Override
   public String getDisplayName() {
      long var1 = a ^ 48700177097075L;
      long var10001 = -329705889894440740L;
      return this.ҥ;
   }

   @Override
   public int hashCode() {
      long var1 = a ^ 113969729271976L;
      long var10001 = 2499907951729099457L;
      var10001 = 2500635998115398060L;
      int var10000 = this.ʲ.hashCode();
      long var10002 = 2500749288079990340L;
      var10002 = 2501466375874350346L;
      return var10000 ^ this.Ź.hashCode();
   }

   public Language(String var1, Locale var2) {
      this(var1, var2.getDisplayLanguage(), var2);
   }

   public void setDisplayName(String var1) {
      long var2 = a ^ 69193898145094L;
      long var10002 = 8023642784135476457L;
      this.ҥ = var1;
   }

   public Language(Locale var1) {
      this(var1.toLanguageTag(), var1.getDisplayLanguage(), var1);
   }

   public String translate(String var1, String var2) {
      long var3 = a ^ 76067501143553L;
      long var10001 = 3177530830557096013L;
      long var10003 = 3177807443864161064L;
      return this.ѹ.getOrDefault(var1, var2);
   }

   public Locale getLocale() {
      long var1 = a ^ 101831684897754L;
      long var10001 = -2177973103558369994L;
      return this.Ź;
   }

   public static void Ҩ(String var0) {
      Ѣ = var0;
   }

   public static String ǰ() {
      return Ѣ;
   }

   static {
      long var0 = a ^ 83024282980823L;
      a();
      long var10000 = 5461042500642937055L;
      if (ǰ() == null) {
         long var10001 = 5462357592696471917L;
         Ҩ("oCDAbc");
      }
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
               case 0 -> 13;
               case 1 -> 54;
               case 2 -> 49;
               case 3 -> 26;
               case 4 -> 45;
               case 5 -> 19;
               case 6 -> 15;
               case 7 -> 1;
               case 8 -> 25;
               case 9 -> 7;
               case 10 -> 5;
               case 11 -> 12;
               case 12 -> 2;
               case 13 -> 31;
               case 14 -> 42;
               case 15 -> 48;
               case 16 -> 6;
               case 17 -> 52;
               case 18 -> 21;
               case 19 -> 28;
               case 20 -> 41;
               case 21 -> 27;
               case 22 -> 46;
               case 23 -> 10;
               case 24 -> 36;
               case 25 -> 8;
               case 26 -> 11;
               case 27 -> 53;
               case 28 -> 17;
               case 29 -> 35;
               case 30 -> 32;
               case 31 -> 44;
               case 32 -> 24;
               case 33 -> 9;
               case 34 -> 61;
               case 35 -> 60;
               case 36 -> 3;
               case 37 -> 0;
               case 38 -> 20;
               case 39 -> 50;
               case 40 -> 16;
               case 41 -> 4;
               case 42 -> 62;
               case 43 -> 18;
               case 44 -> 57;
               case 45 -> 51;
               case 46 -> 47;
               case 47 -> 23;
               case 48 -> 38;
               case 49 -> 63;
               case 50 -> 59;
               case 51 -> 43;
               case 52 -> 30;
               case 53 -> 55;
               case 54 -> 56;
               case 55 -> 34;
               case 56 -> 29;
               case 57 -> 33;
               case 58 -> 14;
               case 59 -> 58;
               case 60 -> 40;
               case 61 -> 37;
               case 62 -> 39;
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
      b[0] = "0`\b|vw,z\n lc<yA1kp:<\u0003=gc3wA\u001eel8g\u000e5a";
      b[1] = "5&\u001e.P\b>)\u000fa-\u0010-.\u0006(";
      b[2] = void.class;
      c[2] = "java/lang/Void";
      b[3] = "\u0016w?\u0007?C\nm=[%W\u001anvJ\"D\u001c++L9B\u0010k?\u0007\u001eS\rq1G*";
      b[4] = boolean.class;
      c[4] = "java/lang/Boolean";
      b[5] = "b,/wg[b,8+kTxg85kA\u007f\u0016jl;";
      b[6] = "\u001el<\u0007r\n\u0000d&H\u0010\u0010\u0017l&\u0003";
      b[7] = int.class;
      c[7] = "java/lang/Integer";
      b[8] = "c\u0018b~MJ}\u0010x1+^z\u0011Y~\u0013";
      b[9] = ":{7V\\N1t&\u0019=@:\u007f\"C";
      b[10] = "k\"\"\u001a\u001bM<>#K&ռQxx\b\u001f\u0013o~8IK}";
      b[11] = "ilP\u0016/\u0012,h\u0010\u0013HB9rk\u0002\u0004@:gQ\u001c4-jvT\u001buNo~A\u0016H\u0013,vOE+\u0016$cBxvU,m\u0011\u001bs]9`,";
      b[12] = "\u0000\u0019qN`a\u0004\u0017 1Ҡ\u001b[X Pyj[\f!M\u0000\"\u0019\u001d+Nr'\u0004\nz1";
      b[13] = "\u001ae>g]\u001a\u001eko\u0018ʇ`A$oyD\u0011Apnd";
      b[14] = "!6\u00145Ym'>\u0004.glp{4$\tj`c\u0004I[2q{F']:a`x";
      b[15] = ".C0L\u000fG*Ma3О=q^v]\b\u00024Z6X";
      b[16] = "4D\n\u0019v\u00030J[f\u007fymIK\rgE&\u0003W\u0014\u0016B$@[\u0017*\tn\\Bf";
      b[17] = "\u0002g\n_~/GcJZ\u0019\u007fRyv\u000fah\\8\u0015\ni}Q\u0005HIas\u0002fMAt~?";
      b[18] = ",\\F\u001d\u001b-(R\u0017bƃWw\u001d\u0017\u0003\u0002&wI\u0016\u001e{";
      b[19] = "N+cst}H#shJs\u001baoD-\u007f\u001f\u001a25$x\u0000!~3*jr";
      b[20] = "[*6\\xo[~7A\u0001s\u001bi4Yz\u001e\\l%^<}Yd0S\u0001%YodS?#\u0019.0=";
      b[21] = "\u0007-1+\u0012g\u0001%!0,dBa43W\t\u0005d%4\u0011j\u0000l09,2\u0000gd9\u00124@&0W";
      b[22] = "Lz\u007fP{\u0015\u001bf~\u0001Fǁv %B\u007fKH&e\u0003+%O`eY9WJ}r\bF";
      b[23] = "R\u0016\u001e;g\u007fV\u0018ODҪ\u0005\tWO%~t\t\u0003N8";
      b[24] = "\u0018DE\u0010Br\u0018\u0010D\r;cH\u0001N:\\oLz\u0013KUhSA_M[z!";
      b[25] = "\u0002\r7\u000e,3\u0006\u0003fqĽI\\Ca\rr'ZKq\u0016";
      b[26] = "<\u0000aB:5y\u0004!G]r|\u001e\u001d\u0012%rb_~\u0017-gob#T%i<\u0001&\\0d\u0001\\eT>7bYmA3\n";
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
               var12 = b(681890463552471L, 0L);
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
               var23 = b(681890463552471L, 0L);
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
               var23 = b(681890463552471L, 0L);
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
         if (var8 != 212 && var8 != 'A' && var8 != 243 && var8 != 249) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'm') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 241) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 212) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'A') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 243) {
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
         throw new RuntimeException("org/rusherhack/core/locale/Language" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
