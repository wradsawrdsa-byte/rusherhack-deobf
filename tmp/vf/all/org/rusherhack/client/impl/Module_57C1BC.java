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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.client.chat.EventChatMessage;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_57C1BC extends ToggleableModule {
   private final BooleanSetting Ο;
   private static final long a = C_D10D50.a(9069819705684938450L, 6729639199936104802L, MethodHandles.lookup().lookupClass()).a(35397858909949L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[29];
   private static final String[] g = new String[29];

   @Subscribe(
      priority = -999
   )
   private void п(EventChatMessage param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_57C1BC.a J
      // 03: ldc2_w 30273270727096
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1933989565260015150
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: aload 4
      // 1a: ifnonnull 62
      // 1d: ldc2_w -1933523375356353796
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: invokevirtual org/rusherhack/client/api/events/client/chat/EventChatMessage.getMessage ()Ljava/lang/String;
      // 26: ldc ">"
      // 28: ldc2_w -1934172789525148719
      // 2b: lload 2
      // 2c: pop2
      // 2d: pop2
      // 2e: checkcast java/lang/String
      // 31: pop
      // 32: ldc "#"
      // 34: ldc2_w -1933467880301296990
      // 37: lload 2
      // 38: pop2
      // 39: pop2
      // 3a: checkcast java/lang/String
      // 3d: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 40: ifeq 61
      // 43: goto 53
      // 46: ldc2_w -1933414713620305111
      // 49: lload 2
      // 4a: pop2
      // 4b: pop2
      // 4c: checkcast net/minecraft/class_151
      // 4f: invokestatic org/rusherhack/client/impl/Module_57C1BC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 52: athrow
      // 53: return
      // 54: ldc2_w -1933414713620305111
      // 57: lload 2
      // 58: pop2
      // 59: pop2
      // 5a: checkcast net/minecraft/class_151
      // 5d: invokestatic org/rusherhack/client/impl/Module_57C1BC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 60: athrow
      // 61: aload 0
      // 62: aload 1
      // 63: ldc2_w -1933851415765637649
      // 66: lload 2
      // 67: pop2
      // 68: pop2
      // 69: getfield org/rusherhack/client/impl/Module_57C1BC.Ο Lorg/rusherhack/core/setting/BooleanSetting;
      // 6c: ldc2_w -1934124711314555558
      // 6f: lload 2
      // 70: pop2
      // 71: pop2
      // 72: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 75: checkcast java/lang/Boolean
      // 78: ldc2_w -1933663266332799256
      // 7b: lload 2
      // 7c: pop2
      // 7d: pop2
      // 7e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 81: ifeq a3
      // 84: ldc "Q"
      // 86: ldc2_w -1933916154355794803
      // 89: lload 2
      // 8a: pop2
      // 8b: pop2
      // 8c: checkcast java/lang/String
      // 8f: pop
      // 90: ldc " "
      // 92: aload 0
      // 93: goto a6
      // 96: ldc2_w -1933414713620305111
      // 99: lload 2
      // 9a: pop2
      // 9b: pop2
      // 9c: checkcast net/minecraft/class_151
      // 9f: invokestatic org/rusherhack/client/impl/Module_57C1BC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a2: athrow
      // a3: ldc ""
      // a5: aload 0
      // a6: ldc2_w -1933523375356353796
      // a9: lload 2
      // aa: pop2
      // ab: pop2
      // ac: invokevirtual org/rusherhack/client/api/events/client/chat/EventChatMessage.getMessage ()Ljava/lang/String;
      // af: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ ">\u0001\u0001" ]
      // b4: ldc2_w -1933793105603289643
      // b7: lload 2
      // b8: pop2
      // b9: pop2
      // ba: checkcast java/lang/String
      // bd: invokevirtual org/rusherhack/client/api/events/client/chat/EventChatMessage.setMessage (Ljava/lang/String;)V
      // c0: return
   }

   public Module_57C1BC() {
      long var1 = a ^ 107684143596203L;
      int var10001 = 4 ^ 5;
      short var10004 = 31209;
      long var10005 = 724777967801377825L ^ var1;
      short var6 = 20374;
      long var10006 = 56550409863565916L ^ var1;
      var10006 = 2754924931262094104L;
      super("GreenText", "Puts '>' in front of your messages", ModuleCategory.CHAT);
      short var7 = 2116;
      var10006 = 2619364147812160909L ^ var1;
      var10006 = 2754553677172146078L;
      int var13 = 2 ^ 3;
      int var10008 = 2 ^ 3;
      long var10007 = 2754954839575165916L;
      this.Ο = new BooleanSetting("Space", Boolean.valueOf((boolean)var13));
      int var10003 = 1;
      Setting[] var3 = new Setting[var10001];
      var10003 = (boolean)1;
      var10003 = 5 >> 3;
      boolean var8 = true;
      var10005 = 2754775919713052412L;
      var3[var10003] = this.Ο;
      d<"Ø">(this, var3, 2754237544615573987L, var1);
   }

   static {
      b();
      long var0 = a ^ 138670737328300L;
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
      String var6 = "i2\u0011\u000biÅ<\tß}\u000bäaGJ\u007f*ô\u0011HË\u009dÃ\u000b$ñìY ¾~í\u0010¤\u0089.\\äd\u009b.D\u0083ôbò\u0086\u008d5@þï-ø\u0088ÚnfÈE$\u0083ÿ»\u009cM]f*ÙD¥µÈkt1Æý^G\u007f}Ó´Áa\u0004K@\u0017r\u0085\u0092\u0006\u0090ô\u008c\u001do.X+Û\u009b\u0004y¸ÒÞ¨\u009a\u0098¬";
      int var8 = "i2\u0011\u000biÅ<\tß}\u000bäaGJ\u007f*ô\u0011HË\u009dÃ\u000b$ñìY ¾~í\u0010¤\u0089.\\äd\u009b.D\u0083ôbò\u0086\u008d5@þï-ø\u0088ÚnfÈE$\u0083ÿ»\u009cM]f*ÙD¥µÈkt1Æý^G\u007f}Ó´Áa\u0004K@\u0017r\u0085\u0092\u0006\u0090ô\u008c\u001do.X+Û\u009b\u0004y¸ÒÞ¨\u009a\u0098¬"
         .length();
      char var5 = ' ';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new String[3];
            return;
         }

         var5 = var6.charAt(var4);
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31735;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_57C1BC", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_57C1BC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 40;
               case 1 -> 6;
               case 2 -> 4;
               case 3 -> 25;
               case 4 -> 52;
               case 5 -> 30;
               case 6 -> 60;
               case 7 -> 23;
               case 8 -> 24;
               case 9 -> 35;
               case 10 -> 15;
               case 11 -> 5;
               case 12 -> 39;
               case 13 -> 62;
               case 14 -> 20;
               case 15 -> 17;
               case 16 -> 45;
               case 17 -> 38;
               case 18 -> 54;
               case 19 -> 12;
               case 20 -> 46;
               case 21 -> 19;
               case 22 -> 57;
               case 23 -> 11;
               case 24 -> 43;
               case 25 -> 58;
               case 26 -> 48;
               case 27 -> 61;
               case 28 -> 14;
               case 29 -> 49;
               case 30 -> 16;
               case 31 -> 18;
               case 32 -> 29;
               case 33 -> 1;
               case 34 -> 41;
               case 35 -> 8;
               case 36 -> 47;
               case 37 -> 21;
               case 38 -> 22;
               case 39 -> 3;
               case 40 -> 33;
               case 41 -> 36;
               case 42 -> 55;
               case 43 -> 51;
               case 44 -> 53;
               case 45 -> 56;
               case 46 -> 27;
               case 47 -> 34;
               case 48 -> 44;
               case 49 -> 9;
               case 50 -> 26;
               case 51 -> 2;
               case 52 -> 0;
               case 53 -> 32;
               case 54 -> 59;
               case 55 -> 31;
               case 56 -> 37;
               case 57 -> 50;
               case 58 -> 42;
               case 59 -> 7;
               case 60 -> 63;
               case 61 -> 13;
               case 62 -> 10;
               default -> 28;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      f[0] = "#-{N9F?7y\u0012#R/42\u0003$A)q}\u000e\"^-+u\u000f%\u001d\r1u\r*G%0r";
      f[1] = "Q-\u007f\u0018t4Z\"nW\t,I%g\u001e";
      f[2] = "3\u0017;\u0001]4/\r9]G ?\u000erL@39K/J[55\u000b;\u0001|$(\u00115AH";
      f[3] = "A{rT*~Jtc\u001bKpA\u007fgA";
      f[4] = "@t#z\f_\\n!&\u0016KLmj7\u0012CJh0z\u0017G_jjɽ";
      f[5] = "\u00172c\u0007Cf\u000b(a[Yr\u001b+*J]z\u001d.p\u0007Pc\u0011nq@\u001fd\u0011.`FF=\u001b/j]Tk\fnGF_g\u001d8phRg\u0011/j";
      f[6] = "\u0019%\u0015(g:\u0005?\u0017t}.\u0015<\\ey&\u00139\u0006(|\"\u0006;\\Ł";
      f[7] = "'ea6\u000e\b;\u007fcj\u0014\u001c+|({\u0013\u000f-9u}\b\t!ya6>\u0012'{cy\u0012.-crq\u0012\u001a";
      f[8] = "%\u0014\u00172l^9\u000e\u0015nvJ)\r^\u007frB/\b\u00042\u007f[#H\u0015j{E>\u0015^\u007frB/\b\u00042}C+\u0012^YhN$\u00123t\u007f_\u0007\u0003\u0003o\u007fL/";
      f[9] = void.class;
      g[9] = "java/lang/Void";
      f[10] = "&id\u0015-a-fuZAb#dw\u0015m";
      f[11] = boolean.class;
      g[11] = "java/lang/Boolean";
      f[12] = "\u000e7u7l\u001a\u000e7bk`\u0015\u0014|bu`\u0000\u0013\r0,0";
      f[13] = ": 58GY&:7d]M69|uYE0<&8T\\<|4sTX  78XC1'>s\u001ba:6'zPo4&7qZ^,";
      f[14] = "~X\u00105\u001fLbB\u0012i\u0005XrAYx\u0001PtD\u00035\fIx\u0004\u0011~\fMdX\u00125\u0000Vu_\u001b~Ct~N\u0002w\b";
      f[15] = "XsioKvqJuuI*k^ev\u0002;lMc3_=wKosKvPZriE6d\u0004";
      f[16] = "\u000b\u000e\u0019N\u0016\u0015KYI[}az,.1LAQ\u001a\u0019\u000e\f\u0016\u0001\u000f";
      f[17] = "\u0017z\u001br^\u007fL*\nO\u000bG\u0010v\u0015\"G|X.\u0005&'~\u0015'\u0015/\u001c6M7\u0011O";
      f[18] = "*,,%s6w,)6\u001d<~0H\"y.~L,v%\"}#g2}5\u0013";
      f[19] = "H\"\n\u001dX,K(\u0011J)?\u001ew\u001d@n/w#_\u0017\u0012.\u001e(ZALAH\"\n\u001dX,K(\u0011J)";
      f[20] = "nLq6R59O 53)UO#!^(n\u0007{1ZH";
      f[21] = "_!*k\u0013d\u0006!:0+5dfzlFy_.\"|B\u0019]c+lK\"\u0015;;h+";
      f[22] = "<yL^<|e|\u0019\u0003AΔ\u0000(DV'9joP\\*";
      f[23] = "\u0002L=Cp*U\f<JO<RA\u0007V4<VR/;v{RP\"\u0000>#BTB\u0005+5Q\u0005&B/6R=";
      f[24] = "\u0012v\u0002\\9H\u0011|\u0019\u000bHOJ \f\u0001!Cs.\f\u0011%%\u001dxRW'L\u0016}\u0004\tH";
      f[25] = "c\u001d\u000e\u0013]5t]\u000f\u0015<#gI\u0010W@4p}\u001cP@8lI\n,U7t\u0019K@]ffZq\u0012X+d\u001e\u0015U\\(g&";
      f[26] = "-<Bc;(z|Cj\u0004*}1xv\u007f>y\"P\u001b=y} ] u!m$=";
      f[27] = "[\f:\u001c'=\u0013T*\u0018G}\u001eY-\r<Y\u0003L7q~:\u000f]7J6b\u001fYWAx<Y_>J}j\u00070";
      f[28] = "a\u0007\"U\u0001*8\u0002w\b|<][ HE(3Q6Y\u001dUm\r>\t\u0001;g\u001b/Q|";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field o(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field p(Class var0, String var1, Class var2) {
      Field var3 = o(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = p(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field E(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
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
               var12 = D(217300408960667L, 0L);
            }
         }
      }
   }

   private static Method o(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method p(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = o(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = p(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method F(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = D(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = o(var23, var10, var15, var13, var14);
            if (var26 != null) {
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(217300408960667L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = p(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     f[var4] = var19;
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
               var23 = D(217300408960667L, 0L);
            }
         }
      }
   }

   private static MethodHandle h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 227 && var8 != 197 && var8 != 'Q' && var8 != 'h') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 216) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'J') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 227) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 197) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Q') {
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

   private static Object h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = h(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_57C1BC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
