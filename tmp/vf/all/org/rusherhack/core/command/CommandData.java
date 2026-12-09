package org.rusherhack.core.command;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.ToIntFunction;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.local.LocalAccess;

public final class CommandData implements INamed {
   private final String[] կ;
   private final List<CommandData$MethodData> ʁ;
   private CommandData ϖ;
   private final List<CommandData> ĵ;
   private final AbstractCommand ձ;
   private final String ȩ;
   private static final long a = C_D10D50.a(-5705427408335788907L, -4936691029814348226L, MethodHandles.lookup().lookupClass()).a(95484114465443L);
   private static final Object[] b = new Object[35];
   private static final String[] c = new String[35];

   public List<CommandData> getSubCommands() {
      long var1 = a ^ 81012018969888L;
      long var10001 = -6045146005754111690L;
      return this.ĵ;
   }

   @Override
   public String getName() {
      long var1 = a ^ 84566944369686L;
      long var10001 = -7120636025661592397L;
      return this.ȩ;
   }

   public CommandData(AbstractCommand var1) {
      this(var1, var1.getName().toLowerCase(), var1.getAliases());
   }

   public List<CommandData$MethodData> getMethods() {
      long var1 = a ^ 9688596878225L;
      long var10001 = 4802635116902321636L;
      return this.ʁ;
   }

   public void addMethod(Method var1, List<CommandData$ArgumentData> var2) {
      long var3 = a ^ 123442296543499L;
      long var10002 = 593379742684268414L;
      List var10001 = this.ʁ;
      CommandData$MethodData var11 = new CommandData$MethodData(var1, var2);
      long var10003 = 590173086716549286L;
      var10001.add(var11);
      long var8 = 593379742684268414L;
      List var7 = this.ʁ;
      ToIntFunction var9 = var0 -> {
         long var1x = a ^ 62306810320248L;
         long var10001x = -8916488130120085517L;
         var10001x = -8916738618392376887L;
         return var0.Ͽ.size();
      };
      var10002 = 593461221589919210L;
      Comparator var10 = Comparator.comparingInt(var9);
      var10002 = 593504180068671129L;
      var7.sort(var10);
   }

   @Override
   public String[] getAliases() {
      long var1 = a ^ 111515053320631L;
      long var10001 = -5148683635480878451L;
      return this.կ;
   }

   public CommandData findSubCommand(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/command/CommandData.a J
      // 03: ldc2_w 106428745093925
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: astore 6
      // 0b: ldc2_w -4458647837173308803
      // 0e: lload 2
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/core/command/AbstractCommand.Ƶ ()[Ljava/lang/String;
      // 14: aload 6
      // 16: ldc2_w -4458991505592223949
      // 19: lload 2
      // 1a: pop2
      // 1b: pop2
      // 1c: getfield org/rusherhack/core/command/CommandData.ĵ Ljava/util/List;
      // 1f: ldc2_w -4459382423152715923
      // 22: lload 2
      // 23: pop2
      // 24: pop2
      // 25: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 2a: astore 5
      // 2c: astore 4
      // 2e: aload 5
      // 30: ldc2_w -4459209140873218181
      // 33: lload 2
      // 34: pop2
      // 35: pop2
      // 36: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 3b: ifeq f4
      // 3e: aload 5
      // 40: ldc2_w -4459505204311304947
      // 43: lload 2
      // 44: pop2
      // 45: pop2
      // 46: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 4b: checkcast org/rusherhack/core/command/CommandData
      // 4e: dup
      // 4f: astore 0
      // 50: ldc2_w -4459473872680235892
      // 53: lload 2
      // 54: pop2
      // 55: pop2
      // 56: invokevirtual org/rusherhack/core/command/CommandData.getAliases ()[Ljava/lang/String;
      // 59: dup
      // 5a: astore 7
      // 5c: arraylength
      // 5d: istore 8
      // 5f: bipush 3
      // 60: bipush 2
      // 61: ishr
      // 62: bipush 1
      // 63: dup
      // 64: pop2
      // 65: dup
      // 66: istore 9
      // 68: iload 8
      // 6a: if_icmpge d3
      // 6d: aload 7
      // 6f: iload 9
      // 71: aaload
      // 72: aload 1
      // 73: ldc2_w -4459566893459013409
      // 76: lload 2
      // 77: pop2
      // 78: pop2
      // 79: checkcast java/lang/String
      // 7c: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 7f: aload 4
      // 81: ifnonnull ea
      // 84: goto 94
      // 87: ldc2_w -4458626923547527976
      // 8a: lload 2
      // 8b: pop2
      // 8c: pop2
      // 8d: checkcast net/minecraft/class_151
      // 90: invokestatic org/rusherhack/core/command/CommandData.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 93: athrow
      // 94: aload 4
      // 96: ifnonnull d0
      // 99: goto a9
      // 9c: ldc2_w -4458626923547527976
      // 9f: lload 2
      // a0: pop2
      // a1: pop2
      // a2: checkcast net/minecraft/class_151
      // a5: invokestatic org/rusherhack/core/command/CommandData.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a8: athrow
      // a9: ifeq cb
      // ac: goto bc
      // af: ldc2_w -4458626923547527976
      // b2: lload 2
      // b3: pop2
      // b4: pop2
      // b5: checkcast net/minecraft/class_151
      // b8: invokestatic org/rusherhack/core/command/CommandData.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // bb: athrow
      // bc: aload 0
      // bd: areturn
      // be: ldc2_w -4458626923547527976
      // c1: lload 2
      // c2: pop2
      // c3: pop2
      // c4: checkcast net/minecraft/class_151
      // c7: invokestatic org/rusherhack/core/command/CommandData.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ca: athrow
      // cb: iinc 9 1
      // ce: iload 9
      // d0: goto 68
      // d3: aload 0
      // d4: ldc2_w -4459172288833854641
      // d7: lload 2
      // d8: pop2
      // d9: pop2
      // da: invokevirtual org/rusherhack/core/command/CommandData.getName ()Ljava/lang/String;
      // dd: aload 1
      // de: ldc2_w -4459566893459013409
      // e1: lload 2
      // e2: pop2
      // e3: pop2
      // e4: checkcast java/lang/String
      // e7: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // ea: ifeq 2e
      // ed: aload 0
      // ee: aload 4
      // f0: ifnonnull 50
      // f3: areturn
      // f4: aconst_null
      // f5: areturn
   }

   public void setParent(CommandData var1) {
      long var2 = a ^ 10349945423825L;
      long var10002 = 6262970745407210011L;
      this.ϖ = var1;
   }

   public AbstractCommand getCommand() {
      long var1 = a ^ 100880812869941L;
      long var10001 = 6345423274128326315L;
      return this.ձ;
   }

   public CommandData(AbstractCommand var1, String var2, String... var3) {
      long var4 = a ^ 115847621690556L;
      super();
      this.ʁ = new ArrayList<>();
      long var10009 = -7671905600461225610L;
      this.ϖ = null;
      this.ĵ = new ArrayList<>();
      this.ձ = var1;
      this.ȩ = var2;
      this.կ = var3;
   }

   public CommandData getParent() {
      long var1 = a ^ 131247959265045L;
      long var10001 = 2174944511758060255L;
      return this.ϖ;
   }

   static {
      a();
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
               case 0 -> 23;
               case 1 -> 56;
               case 2 -> 25;
               case 3 -> 19;
               case 4 -> 20;
               case 5 -> 31;
               case 6 -> 30;
               case 7 -> 5;
               case 8 -> 40;
               case 9 -> 27;
               case 10 -> 15;
               case 11 -> 14;
               case 12 -> 62;
               case 13 -> 16;
               case 14 -> 26;
               case 15 -> 1;
               case 16 -> 61;
               case 17 -> 0;
               case 18 -> 33;
               case 19 -> 45;
               case 20 -> 58;
               case 21 -> 2;
               case 22 -> 36;
               case 23 -> 21;
               case 24 -> 8;
               case 25 -> 28;
               case 26 -> 11;
               case 27 -> 46;
               case 28 -> 57;
               case 29 -> 48;
               case 30 -> 35;
               case 31 -> 39;
               case 32 -> 60;
               case 33 -> 59;
               case 34 -> 6;
               case 35 -> 63;
               case 36 -> 49;
               case 37 -> 3;
               case 38 -> 37;
               case 39 -> 44;
               case 40 -> 22;
               case 41 -> 29;
               case 42 -> 34;
               case 43 -> 13;
               case 44 -> 53;
               case 45 -> 41;
               case 46 -> 9;
               case 47 -> 54;
               case 48 -> 32;
               case 49 -> 17;
               case 50 -> 43;
               case 51 -> 50;
               case 52 -> 10;
               case 53 -> 12;
               case 54 -> 55;
               case 55 -> 47;
               case 56 -> 7;
               case 57 -> 24;
               case 58 -> 42;
               case 59 -> 18;
               case 60 -> 4;
               case 61 -> 52;
               case 62 -> 51;
               default -> 38;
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
      b[0] = "n-\u0004\u001f>wr7\u0006C$cb4MR#pdq\u0000^!o`1\u0007\u001f\u000fml2\u0002_(F`+\u0002";
      b[1] = "l]\u0019=,(gR\brQ0tU\u0001;";
      b[2] = "g\u001cVcPty\u0014L,2h~\t";
      b[3] = "b$4\u0001R8i+%N36b !\u0014";
      b[4] = boolean.class;
      c[4] = "java/lang/Boolean";
      b[5] = "X\u0010H;=oF\u0018RtPu_\u0001_(rn]\u0003";
      b[6] = "\u0004=0sE}\u001a5*<\r}\u0000?2{\u0004f@\b)[\u0005|()(q\u001fa\u00012";
      b[7] = void.class;
      c[7] = "java/lang/Void";
      b[8] = "VxX)mRJbZuwFZa\u0011dpU\\$\\hrJXd[)\\HTg^i{cX~^#RBMbPc[FMk";
      b[9] = int.class;
      c[9] = "java/lang/Integer";
      b[10] = "\u0010WQy\u0016\u0010\fMS%\f\u0004\u001cN\u00184\u000b\u0017\u001a\u000bU8\t\b\u001eKRy%\u0007\fQD6\u0007\u0011<J[:\u0005\u000b\u001b";
      b[11] = "PdNC\u0012v%DEL\u00039X\\VK\np0";
      b[12] = "L\u0011*_6\u001eL\u0011=\u0003:\u0011VZ=\u001d:\u0004Q+oDj";
      b[13] = "x\u0012\rj#df\u001a\u0017%Dew\u0001\u001a\u007fbc";
      b[14] = "\u0002}Y\b\u001a%w]R\u0007\u000bj\nEA\u0000\u0002#b";
      b[15] = "\u0019\u001d~iRJl=ufC\u0005\u0011%faJLy";
      b[16] = "Yh~\f\u001as\u000efa2ԙOY~iU\u000fwY\u007f2R";
      b[17] = "#$\u0001;/6t*\u001e\u0005Ŷ\ns0\u0001|sa 8\u000el";
      b[18] = "\u0005[=2;\u001fVS2\"\u0003\u001dPQ@q3D\u0000R9qm\u000bY={\"s\u0019B\\%r9D<";
      b[19] = "Y0l+}i\u000e>s\u0015χUY0l+}i\u000e>s";
      b[20] = "OGkh\u0014o\u0016\u0003-gqϩqF5s\b&\u001a\u0015=|\u0018";
      b[21] = ")I@W!\u0015~G_iԼ)\u007fTF\u0000?L#\u0001Z\u0010";
      b[22] = "\u0001sQ\reS]&M\u001d\u001fƋ>uN\u000exG\u0006uOU\u007f6";
      b[23] = ">=t2!\u0016i3k\f,*g+fm G9\"e|E\u001a3 hi(D:#y\f";
      b[24] = "!`1X*nrh>H\u0012~yt!!,~|g>[(z%7L";
      b[25] = "\tD\u001c+\u001fJ\f\u001cI=r_I\u0002\u0018&\ts_\u0019\u00168\u001fyY\u0004\u001cBK\t]\u0016\u001c:NQ\b\u0000qy\u001bB]\u0001\u0010'K\b\u0000\u007f";
      b[26] = "\t_\u00057yfQLH:\u0010oUB\u0004F*9\b\u000e\u0017?*gGWx";
      b[27] = "wyEh\u0011B wZV\u001a\u0013bB\\7\u001c\u0005sp8?\u0011\u0014yz\u0000?\u0010O~\u000b";
      b[28] = "ueM\u0000&\u0000&mB\u0010\u001e\n0nJ\u0010b\f6\u0003\u0001\u0014c\u001a%lY\u0007.\u0017L";
      b[29] = "@.\u001b@Ji\u0017 \u0004~ȏU\u0010g\u000b\u0017C-\u0015?^\u0001";
      b[30] = "C4D}TK\u001b'\tp=D\u001b\"\u007faMXrbP|PZ\u0013<\u00006\r$";
      b[31] = "\u0014CcdT\u007fCM|Z_.\u0001ww?]CD\ns3];AR&%0";
      b[32] = " Ni\u0002g\u0003w@v<ʊ?pZiE;T#RfU";
      b[33] = "S*tAALR8pE*F\u000f4lVPL\u000e>UYV-T?$@E_\f*hG*\u0016\u00131jTK\u0017\u00015n?";
      b[34] = "(>,38k{6##\u0000{v\"-J;{q&:+:iu\"Qw>\u007f(em3lm+X";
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
               var12 = b(226325424281350L, 0L);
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
               var23 = b(226325424281350L, 0L);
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
               var23 = b(226325424281350L, 0L);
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
         if (var8 != 227 && var8 != 253 && var8 != 238 && var8 != 202) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 207) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 250) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 227) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 253) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 238) {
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
         throw new RuntimeException("org/rusherhack/core/command/CommandData" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
