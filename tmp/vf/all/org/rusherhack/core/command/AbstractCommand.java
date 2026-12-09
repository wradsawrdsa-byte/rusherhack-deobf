package org.rusherhack.core.command;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.local.LocalAccess;

public abstract class AbstractCommand implements IFeature, IHideable {
   private final List<AbstractCommand> ր;
   private final List<String> Y;
   private final AbstractCommand ϖ;
   private final String ɐ;
   private final String ȶ;
   private static String[] ɶ;
   private static final long e = C_D10D50.a(7495566670075150454L, -7716620350465209286L, MethodHandles.lookup().lookupClass()).a(216301121983887L);
   private static final String f;
   private static final Object[] s = new Object[33];
   private static final String[] t = new String[33];

   public AbstractCommand getParent() {
      long var1 = e ^ 56522085088208L;
      long var10001 = 7610538528382843999L;
      return this.ϖ;
   }

   public List<AbstractCommand> getSubCommands() {
      long var1 = e ^ 3549645985452L;
      long var10001 = -8871317247591487415L;
      return this.ր;
   }

   @Override
   public String getReferenceKey() {
      long var1 = e ^ 60184981888652L;
      return f + IFeature.super.getReferenceKey();
   }

   @Override
   public String getDescription() {
      long var1 = e ^ 112848185525342L;
      long var10001 = -3021594359762534603L;
      return this.ɐ;
   }

   @Override
   public boolean isHidden() {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public void addAliases(String... var1) {
      long var2 = e ^ 107257647970491L;
      long var10001 = 7707885174887444877L;
      List var6 = this.Y;
      List var7 = e<"r">(var1, 7706869652000465865L, var2);
      long var10002 = 7707008598839879441L;
      var6.addAll(var7);
   }

   @Override
   public String getDisplayName() {
      long var1 = e ^ 63769321154848L;
      long var10001 = -329656291972383961L;
      var10001 = -328811010720721274L;
      return StringUtils.toTitleCase(this.ȶ);
   }

   @Override
   public String getName() {
      long var1 = e ^ 76353372573536L;
      long var10001 = -7121123571499721369L;
      return this.ȶ;
   }

   public AbstractCommand(AbstractCommand param1, String param2, String param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/command/AbstractCommand.e J
      // 03: ldc2_w 34275228752
      // 06: lxor
      // 07: lstore 4
      // 09: aload 0
      // 0a: aload 2
      // 0b: astore 0
      // 0c: astore 2
      // 0d: ldc2_w -5900812946201221098
      // 10: lload 4
      // 12: pop2
      // 13: pop2
      // 14: invokestatic org/rusherhack/core/command/AbstractCommand.Ƶ ()[Ljava/lang/String;
      // 17: bipush 2
      // 18: bipush 3
      // 19: ixor
      // 1a: aload 2
      // 1b: dup_x1
      // 1c: aload 3
      // 1d: aload 0
      // 1e: aload 2
      // 1f: dup_x1
      // 20: aload 1
      // 21: aload 2
      // 22: dup
      // 23: invokespecial java/lang/Object.<init> ()V
      // 26: new java/util/ArrayList
      // 29: aload 2
      // 2a: dup_x2
      // 2b: dup
      // 2c: pop2
      // 2d: dup
      // 2e: invokespecial java/util/ArrayList.<init> ()V
      // 31: putfield org/rusherhack/core/command/AbstractCommand.Y Ljava/util/List;
      // 34: new java/util/ArrayList
      // 37: aload 2
      // 38: dup
      // 39: pop2
      // 3a: dup
      // 3b: invokespecial java/util/ArrayList.<init> ()V
      // 3e: putfield org/rusherhack/core/command/AbstractCommand.ր Ljava/util/List;
      // 41: putfield org/rusherhack/core/command/AbstractCommand.ϖ Lorg/rusherhack/core/command/AbstractCommand;
      // 44: putfield org/rusherhack/core/command/AbstractCommand.ȶ Ljava/lang/String;
      // 47: putfield org/rusherhack/core/command/AbstractCommand.ɐ Ljava/lang/String;
      // 4a: bipush 1
      // 4b: dup
      // 4c: pop2
      // 4d: anewarray 114
      // 50: bipush 1
      // 51: dup
      // 52: pop2
      // 53: dup
      // 54: bipush 2
      // 55: bipush 5
      // 56: iand
      // 57: bipush 1
      // 58: dup
      // 59: pop2
      // 5a: aload 0
      // 5b: aastore
      // 5c: ldc2_w -5900757936596880982
      // 5f: lload 4
      // 61: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/core/command/AbstractCommand.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: astore 6
      // 68: aload 6
      // 6a: ifnull a8
      // 6d: ldc2_w -5900535387405883742
      // 70: lload 4
      // 72: pop2
      // 73: pop2
      // 74: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 77: ifeq 9d
      // 7a: goto 8b
      // 7d: ldc2_w -5900036978697246725
      // 80: lload 4
      // 82: pop2
      // 83: pop2
      // 84: checkcast net/minecraft/class_151
      // 87: invokestatic org/rusherhack/core/command/AbstractCommand.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8a: athrow
      // 8b: bipush 0
      // 8c: goto 9e
      // 8f: ldc2_w -5900036978697246725
      // 92: lload 4
      // 94: pop2
      // 95: pop2
      // 96: checkcast net/minecraft/class_151
      // 99: invokestatic org/rusherhack/core/command/AbstractCommand.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9c: athrow
      // 9d: bipush 1
      // 9e: ldc2_w -5900162338029501635
      // a1: lload 4
      // a3: pop2
      // a4: pop2
      // a5: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // a8: return
   }

   public void registerSubCommand(AbstractCommand var1) {
      long var2 = e ^ 24394401018936L;
      long var10001 = -6451781525913777443L;
      long var10002 = -6452072608829611472L;
      this.ր.add(var1);
   }

   @Override
   public String[] getAliases() {
      long var1 = e ^ 119798418139841L;
      long var10001 = -5148206177183357961L;
      List var10000 = this.Y;
      int var3 = 5 >> 3;
      boolean var10003 = true;
      String[] var4 = new String[var3];
      var10003 = true;
      return (String[])e<"£">(var10000, var4, -5152098574053907588L, var1);
   }

   public AbstractCommand(String var1, String var2) {
      this(null, var1, var2);
   }

   public static void Ȥ(String[] var0) {
      ɶ = var0;
   }

   public static String[] Ƶ() {
      return ɶ;
   }

   static {
      long var3 = e ^ 4522044490994L;
      b();
      long var10000 = -2972905750821924684L;
      if (Ƶ() != null) {
         e<"r">(new String[3], -2972409075487897698L, var3);
      }

      Cipher var0;
      Cipher var5 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var3 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var3 << var1 * 8 >>> 56));
      }

      var5.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var2 = var0.doFinal("\u0089Å\u009a\u0082#³^Þ§P;;UÄÒ\u0081²_\u0000nÈ£Â\u0092".getBytes("ISO-8859-1"));
      String var6 = a(var2).intern();
      byte var10001 = -1;
      f = var6;
   }

   private static class_151 b(class_151 var0) {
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

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (t[var4] != null) {
         return var4;
      } else {
         Object var5 = s[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 5;
               case 1 -> 11;
               case 2 -> 3;
               case 3 -> 9;
               case 4 -> 51;
               case 5 -> 36;
               case 6 -> 19;
               case 7 -> 55;
               case 8 -> 46;
               case 9 -> 23;
               case 10 -> 25;
               case 11 -> 29;
               case 12 -> 1;
               case 13 -> 22;
               case 14 -> 7;
               case 15 -> 14;
               case 16 -> 21;
               case 17 -> 40;
               case 18 -> 58;
               case 19 -> 60;
               case 20 -> 53;
               case 21 -> 20;
               case 22 -> 37;
               case 23 -> 35;
               case 24 -> 0;
               case 25 -> 24;
               case 26 -> 16;
               case 27 -> 28;
               case 28 -> 38;
               case 29 -> 17;
               case 30 -> 6;
               case 31 -> 50;
               case 32 -> 62;
               case 33 -> 44;
               case 34 -> 39;
               case 35 -> 61;
               case 36 -> 41;
               case 37 -> 8;
               case 38 -> 30;
               case 39 -> 33;
               case 40 -> 12;
               case 41 -> 42;
               case 42 -> 52;
               case 43 -> 48;
               case 44 -> 31;
               case 45 -> 10;
               case 46 -> 4;
               case 47 -> 27;
               case 48 -> 13;
               case 49 -> 54;
               case 50 -> 2;
               case 51 -> 32;
               case 52 -> 26;
               case 53 -> 57;
               case 54 -> 47;
               case 55 -> 45;
               case 56 -> 43;
               case 57 -> 63;
               case 58 -> 15;
               case 59 -> 56;
               case 60 -> 49;
               case 61 -> 59;
               case 62 -> 18;
               default -> 34;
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

            t[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      s[0] = "\u0010 !)4s\f:#u.g\u001c9hd)t\u001a|5b2r\u0016<!)\u0015c\u000b&/i!";
      s[1] = boolean.class;
      t[1] = "java/lang/Boolean";
      s[2] = "3|y\t^X/f{UDL?e0DC_9 }HA@=`z\tmO/zlFOY\u001fasJMC8";
      s[3] = "9N}6?fLnv9.)1ve>'`Y";
      s[4] = void.class;
      t[4] = "java/lang/Void";
      s[5] = "STfgr%&tmhcj[l~oj#3";
      s[6] = "y\u0003\u0010\fW}y\u0003\u0007P[rcH\u0007N[gd9U\u0017\u000b";
      s[7] = "k\u0006b\f\u000b\u0018\u001e&i\u0003\u001aWc>z\u0004\u0013\u001e\u000b";
      s[8] = "&\u0004_%3L-\u000bNjNT>\fG#";
      s[9] = "`Gp\u0006KC~OjI)_yR";
      s[10] = "C\u001a;nR-H\u0015*!3#C\u001e.{";
      s[11] = "LC~!2p9cu.#?Xm~%'e,";
      s[12] = "1\u001e'A'&D>,N6i%0'E23Q";
      s[13] = "}\u0018\u0016HZic\u0010\f\u00075ne\u0018\u0019Z";
      s[14] = "_,;X\u001a2*\f0W\u000b}K\u0002;\\\u000f'?";
      s[15] = "<%D\u0012\"E\"-^]O_:(W\u0010xY9*";
      s[16] = "Xc(~9kDy*\"#\u007fTza3$lR?:$\"rD?\u001c$9wYv\u001a$\"rD";
      s[17] = "$\f\u007f}2BxW=\u001fԂ=}Q*c8[tV5b\u0003";
      s[18] = "7:.\u0012\u001dF13wPsɚ\u000een\u0005\u000e\u001fi=!\u0012\u0002v52{\u0000\u000bFv h\u000bs";
      s[19] = "\\>+F)d\u0006(/\u0005Qs\u000e9DE3f\u00062&\u0007)\u007f\u001eU}F<fY3tA#gb";
      s[20] = "\u007f3\\8N$y:\u0005z }*<+ A}==\u0019D\u001cj--\u000b#D%:!b\u007fK\u007f((R<Yl#P";
      s[21] = "\"09R\u001dF$9`\u0010sǋ\u001boyE\u000e\u001f|76R\u0002v";
      s[22] = "\u0011tU*2\u001a\u0017}\fh\\Ȕ(*\b4:@\u0017|U&,";
      s[23] = "No\u0006m\u0011xHf_/\u007f\u0019w2S~C0\thEz\u0000";
      s[24] = "(\u0000/8_1.\tvz1ə\u0011^r&Wk.\b/4A";
      s[25] = "LDEhMACXQhuG\u0006eKr\t.L[AuOB\u0017H\u0012wu\u0010\u0016N\u0016q\u000bJ\u0000JU\t";
      s[26] = "\u0007{r3lD\nos'\u0015E\nC\"1qT&v8 \u0015\u0004\u000e}%'*RSo3M(Z\u000fy)r~\u0007\u001doC";
      s[27] = "&\u001a>R\u0015[|\f:\u0011mLt\u001d\u0018\n\t%q\tmR\u0014Ye\f/\u001em\u001c$\u001c-U\u000b\u0015#\u0003,n";
      s[28] = "H\u0010^%vn\u0014K\u001cGƣ\u0011\u0011M\u000b;|w\u0018J\u0014:G*C\u001a\b?wiQ\t\u0003G";
      s[29] = "\u000f\u0006CJ\t2\t\u000f\u001a\bgϜ6\\\u001e\b\u001bl\u0006Z\u0017QY";
      s[30] = "S9\r\u0007o`U0TE\u0001:jfVE8m\b>\t\u0018fPV?\rB<2\u000e`P\u001c\u0001";
      s[31] = "V\tE)Y*P\u0000\u001ck7֒oT\u0010:\u000bb\u0011\u000e\u0006>H";
      s[32] = "I\u001f\u00040t7\u0013\t\u0000s\f5\u0010=\u0011ve8wE\u0011gps\u001b\u001e\u00024rIF\u000e\u0000p6%\u001d\u001dSr\f";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = s[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(t[var4]);
            s[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = s[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = t[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               s[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     s[var4] = var13;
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
               var12 = f(766840542642245L, 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = s[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = t[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               s[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(766840542642245L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     s[var4] = var19;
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
               var23 = f(766840542642245L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 192 && var8 != 218 && var8 != 'H' && var8 != 165) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 163) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'r') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 192) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 218) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'H') {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/command/AbstractCommand" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
