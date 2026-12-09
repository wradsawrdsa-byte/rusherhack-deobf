package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.local.LocalAccess;

public abstract class C_8509E6 extends ElementBase implements IRenderable2D {
   private int а;
   private final C_399573 Ӫ;
   private static final long b = C_D10D50.a(5830927753699226504L, 963546273283164130L, MethodHandles.lookup().lookupClass()).a(190718772663656L);
   private static final Object[] i = new Object[24];
   private static final String[] j = new String[24];

   public void Ɠ(IRenderer2D param1, boolean param2, double param3, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_8509E6.b J
      // 03: ldc2_w 23013691313420
      // 06: lxor
      // 07: lstore 6
      // 09: aload 0
      // 0a: iload 5
      // 0c: istore 0
      // 0d: astore 5
      // 0f: ldc2_w -8467286240189455351
      // 12: lload 6
      // 14: pop2
      // 15: pop2
      // 16: invokestatic org/rusherhack/client/impl/C_399573.ɩ ()Z
      // 19: aload 5
      // 1b: dup
      // 1c: ldc2_w -8468870781419683500
      // 1f: lload 6
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/impl/C_8509E6.а I
      // 26: iload 0
      // 27: ldc2_w 0.30000001192092896
      // 2a: ldc2_w -8467049798443618804
      // 2d: lload 6
      // 2f: pop2
      // 30: pop2
      // 31: invokestatic org/rusherhack/core/utils/ColorUtils.interpolateColor (IID)I
      // 34: dup_x1
      // 35: ldc2_w -8468870781419683500
      // 38: lload 6
      // 3a: pop2
      // 3b: pop2
      // 3c: putfield org/rusherhack/client/impl/C_8509E6.а I
      // 3f: istore 0
      // 40: istore 8
      // 42: iload 8
      // 44: ifne bc
      // 47: iload 2
      // 48: ifeq 94
      // 4b: goto 5c
      // 4e: ldc2_w -8466980689538449921
      // 51: lload 6
      // 53: pop2
      // 54: pop2
      // 55: checkcast net/minecraft/class_151
      // 58: invokestatic org/rusherhack/client/impl/C_8509E6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5b: athrow
      // 5c: aload 1
      // 5d: dconst_0
      // 5e: dup2
      // 5f: aload 5
      // 61: ldc2_w -8466907943533700642
      // 64: lload 6
      // 66: pop2
      // 67: pop2
      // 68: invokevirtual org/rusherhack/client/api/ui/ElementBase.getWidth ()D
      // 6b: aload 5
      // 6d: ldc2_w -8467188760330113997
      // 70: lload 6
      // 72: pop2
      // 73: pop2
      // 74: invokevirtual org/rusherhack/client/api/ui/ElementBase.getHeight ()D
      // 77: dload 3
      // 78: iload 0
      // 79: ldc2_w -8466978101339922469
      // 7c: lload 6
      // 7e: pop2
      // 7f: pop2
      // 80: invokeinterface org/rusherhack/client/api/render/IRenderer2D.drawRoundedRectangle (DDDDDI)V 12
      // 85: return
      // 86: ldc2_w -8466980689538449921
      // 89: lload 6
      // 8b: pop2
      // 8c: pop2
      // 8d: checkcast net/minecraft/class_151
      // 90: invokestatic org/rusherhack/client/impl/C_8509E6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 93: athrow
      // 94: aload 1
      // 95: dconst_0
      // 96: dup2
      // 97: aload 5
      // 99: ldc2_w -8466907943533700642
      // 9c: lload 6
      // 9e: pop2
      // 9f: pop2
      // a0: invokevirtual org/rusherhack/client/api/ui/ElementBase.getWidth ()D
      // a3: aload 5
      // a5: ldc2_w -8467188760330113997
      // a8: lload 6
      // aa: pop2
      // ab: pop2
      // ac: invokevirtual org/rusherhack/client/api/ui/ElementBase.getHeight ()D
      // af: iload 0
      // b0: ldc2_w -8466786551269073466
      // b3: lload 6
      // b5: pop2
      // b6: pop2
      // b7: invokeinterface org/rusherhack/client/api/render/IRenderer2D.drawRectangle (DDDDI)V 10
      // bc: return
   }

   public abstract void ц();

   @Override
   public IFontRenderer getFontRenderer() {
      long var1 = b ^ 13228018199269L;
      long var10001 = -5938193818139659097L;
      var10001 = -5939688964934712234L;
      return this.Ӫ.getFontRenderer();
   }

   @Override
   public IRenderer2D getRenderer() {
      long var1 = b ^ 59164371285243L;
      long var10001 = -5509743031791949127L;
      var10001 = -5508116477311386142L;
      return this.Ӫ.getRenderer();
   }

   public C_8509E6(C_399573 var1) {
      long var2 = b ^ 69804180514729L;
      int var10003 = 3 >> 1;
      super();
      boolean var10005 = true;
      long var10004 = -2243446316115104783L;
      this.а = var10003;
      this.Ӫ = var1;
   }

   public boolean ϕ() {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   static {
      a();
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      } else {
         Object var5 = i[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 21;
               case 1 -> 63;
               case 2 -> 32;
               case 3 -> 61;
               case 4 -> 62;
               case 5 -> 14;
               case 6 -> 37;
               case 7 -> 11;
               case 8 -> 33;
               case 9 -> 7;
               case 10 -> 38;
               case 11 -> 0;
               case 12 -> 60;
               case 13 -> 28;
               case 14 -> 16;
               case 15 -> 46;
               case 16 -> 50;
               case 17 -> 39;
               case 18 -> 4;
               case 19 -> 22;
               case 20 -> 53;
               case 21 -> 27;
               case 22 -> 40;
               case 23 -> 36;
               case 24 -> 10;
               case 25 -> 49;
               case 26 -> 1;
               case 27 -> 30;
               case 28 -> 52;
               case 29 -> 29;
               case 30 -> 45;
               case 31 -> 12;
               case 32 -> 44;
               case 33 -> 2;
               case 34 -> 59;
               case 35 -> 42;
               case 36 -> 26;
               case 37 -> 41;
               case 38 -> 43;
               case 39 -> 35;
               case 40 -> 54;
               case 41 -> 19;
               case 42 -> 31;
               case 43 -> 47;
               case 44 -> 34;
               case 45 -> 15;
               case 46 -> 57;
               case 47 -> 13;
               case 48 -> 6;
               case 49 -> 20;
               case 50 -> 23;
               case 51 -> 51;
               case 52 -> 5;
               case 53 -> 3;
               case 54 -> 48;
               case 55 -> 17;
               case 56 -> 25;
               case 57 -> 18;
               case 58 -> 24;
               case 59 -> 56;
               case 60 -> 9;
               case 61 -> 8;
               case 62 -> 55;
               default -> 58;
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

            j[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      i[0] = "MIXT0TQSZ\b*@AP\u0011\u0019.HGUKT#QK\u0015M\u001f,EGI\u00113\u0010DL_Z\b#CN^\r>";
      i[1] = "Rf<)i$N|>us0^\u007fudw8Xz/)z!T:)bu5XfuNI4Sp>u~#\u000fP";
      i[2] = ".\u000f%\u0001Z\"2\u0015']@6\"\u0016lLD>$\u00136\u0001A:1\u0011lÜ";
      i[3] = "\u000eX!\t]H\u0012B#UG\\\u0002AhDCT\u0004D2\tFP\u0011FhҘ";
      i[4] = "\u0005g\u0016\u000b\n\u001a\u0019}\u0014W\u0010\u000e\t~_F\u0014\u0006\u000f{\u0005\u000b\u0019\u001f\u0003;\u0003@\u0016\u000b\u000fg_C\u0017\u0001\u001e;8c\u0017\u0001\u001eG\u0014K\u001c\n\u0018p\u0003";
      i[5] = int.class;
      j[5] = "java/lang/Integer";
      i[6] = double.class;
      j[6] = "java/lang/Double";
      i[7] = void.class;
      j[7] = "java/lang/Void";
      i[8] = "\u0005.\u0018O\u0015e\u00194\u001a\u0013\u000fq\t7Q\u0002\bb\u000fr\n\u0015\u000e|\u0019r<\u000e\u000b\u007f\u0018\t\u000b\b\u000bc";
      i[9] = "\u001c?S\u0015@;\u001c?DIL4\u0006tDWL!\u0001\u0005\u0016\u000e\u001c";
      i[10] = ",!\u001816B0;\u001am,V 8Q|(^&=\u000b1%G*}\nvjr/6\u0012z*C\u00012\fz";
      i[11] = boolean.class;
      j[11] = "java/lang/Boolean";
      i[12] = "ppkGwc{\u007fz\b\u0016mpt~R";
      i[13] = "#*\u0004^M%2xRo\u001956@V\t\u001a50wAoOb#$K\u0014\u0007?;x;";
      i[14] = "-l\u001cW\u0019n<>JfM~8\u0012D\u0000^I):O\u000bX~>\\\u0018_H~(7S\u001dCxD";
      i[15] = "\u0006zx\u0012=H\u000e'&\r\u0006З?'\"\u0018lWBp~Rd";
      i[16] = "\u001eO^I\u0017\u0017V\u0012F\u0015g\u0000]\u001cH-\u0000\u0011A\u0019Z\u001b=\u0001L\t^\u0011\b\bJu\u000b\u0013\u0006\u0002B\u0017QL\u0006\u0005'IS\u0016\t\tE\u0013\f\u0016\u000el\u001b\u0011V\u0019\u0002\u000eANV\u001egPC\u0014Y\u0012\u0005\n\u001c\u0014^w[\bF\u001bR\u0015\u0001WF\u001c7K\\\u001cM\rJ\u001c\u0000VEu\nM\u0016\u000fH\u000e\u0006\u0005[\u0010'";
      i[17] = "yh#qj\u0001q5}nQ\f@7-d>\t\"`-g)f~f-d>\u0004)f.sQ";
      i[18] = "8Xiftip\u0005q:\u0004~{\u000b\u007f\u0002iy}\u000bf7`\u007f\u0001^d9jwc\u0004;9m\u0012=\u0006a6apgYa1\u0004.e\u0003n=ft:\u0003iX8v`\fe:b)`\u000b\u0000d?bk\u001a}3c(cb=buqn\u00191*8n\u0001";
      i[19] = "od=T*r9n=\u001e\u0016{=r\u000eNzh0\u000emKwz5l7\u0014w}P";
      i[20] = "E\\p\u0016\u0018AM\u0001.\t#ӄ|\u0007z\u0001M\u001e\u0002_vP_";
      i[21] = "\tt\r\t\u0004<Qx\\\u001b<ȣ3/]VY{Z'\u000b\bBB";
      i[22] = "a\u0011d\fq?n\u0015%N\u0016$9Wq\u0004n\";B`\u0013]\";Lf~*~/Ad\u0003}\"eI\u001cB-55Sa\u0015q\u007f=+ \u001aw+:IzEw,_\u0017'\u000e|=\"@{DtE";
      i[23] = "ZP\u0000cwQ\fZ\u0000)KX\bF,u*X\u0005Fl$/V\u000b_\u000e~pV\f:";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4]);
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = j[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               i[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     i[var4] = var13;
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
               var12 = b(876490166923802L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = j[var4];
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
               i[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(876490166923802L, 0L);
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
                     i[var4] = var19;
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
               var23 = b(876490166923802L, 0L);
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
         if (var8 != 249 && var8 != 181 && var8 != 'p' && var8 != 231) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'M') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 220) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 249) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 181) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'p') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_8509E6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
