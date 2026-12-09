package org.rusherhack.client.impl;

import com.google.gson.JsonObject;
import com.jagrosh.discordipc.IPCClient;
import com.jagrosh.discordipc.IPCListener;
import com.jagrosh.discordipc.entities.Packet;
import com.jagrosh.discordipc.entities.User;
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
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.local.LocalAccess;

public final class C_A1E5D1 implements IPCListener {
   private static final long a = C_D10D50.a(6632420149269764358L, -2949282158423427161L, MethodHandles.lookup().lookupClass()).a(93481116388880L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[24];
   private static final String[] f = new String[24];

   @Override
   public void onPacketReceived(IPCClient var1, Packet var2) {
   }

   @Override
   public void onActivityJoin(IPCClient var1, String var2) {
   }

   @Override
   public void onPacketSent(IPCClient var1, Packet var2) {
   }

   @Override
   public void onDisconnect(IPCClient var1, Throwable var2) {
      long var3 = a ^ 111617780763706L;
      C_0954A2 var10000 = b<"Ý">(b<"T">(-1929673868305893680L, var3), -1929368554355414260L, var3);
      NotificationType var10001 = b<"T">(-1928023469439643468L, var3);
      short var10002 = 4869;
      long var10003 = 5626261874384286204L ^ var3;
      b<"Ý">(var10000, var10001, b<"ê">("<enc:62ca9413>", -1929619490417588068L, var3), -1929242793237079786L, var3);
   }

   @Override
   public void onReady(IPCClient var1) {
      long var2 = a ^ 85141284333780L;
      b<"Ý">(var1, b<"Ý">(b<"T">(-9092513324248041622L, var2), -9092556997161966889L, var2), -9090809643899538879L, var2);
      C_0954A2 var10000 = b<"Ý">(b<"T">(-9091004869712833986L, var2), -9090611032124534814L, var2);
      NotificationType var10001 = b<"T">(-9091076469507658334L, var2);
      String var10002 = b<"Ý">(b<"Ý">(var1, -9090790823005052141L, var2), -9090686124868832057L, var2);
      short var10003 = 4504;
      long var10004 = 2704244071905515406L ^ var2;
      b<"Ý">(var10000, var10001, "Discord Rich Presence established: " + var10002, -9090556473310609928L, var2);
   }

   @Override
   public void onClose(IPCClient var1, JsonObject var2) {
   }

   @Override
   public void onActivityJoinRequest(IPCClient var1, String var2, User var3) {
   }

   @Override
   public void onActivitySpectate(IPCClient var1, String var2) {
   }

   static {
      a();
      long var0 = a ^ 102894121640659L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "o\u0082FJµ\u008aoôÄT\u0090²¼#;Ò\u0015±õ\u009a¸\u0088¦`§ý\u008cñe4\u007fÄ\u009e\u0098\u009e\u001eßÎÑUªd;Ä\u0017w\u000b´(¾*ú\u0089Ä+\u0014)È\u0083¤Ñûm¹8\u001a\u0015@Á^\u0007'ð\u0014p\u0012\u0089½*-Pë7þé+\u0007\u00963\t\u000bÁ\tB±lõ\u000615K\u0095úù±âo\u001fxS}\u001fæÅ\u001a}ßjW\u001dK";
      int var8 = "o\u0082FJµ\u008aoôÄT\u0090²¼#;Ò\u0015±õ\u009a¸\u0088¦`§ý\u008cñe4\u007fÄ\u009e\u0098\u009e\u001eßÎÑUªd;Ä\u0017w\u000b´(¾*ú\u0089Ä+\u0014)È\u0083¤Ñûm¹8\u001a\u0015@Á^\u0007'ð\u0014p\u0012\u0089½*-Pë7þé+\u0007\u00963\t\u000bÁ\tB±lõ\u000615K\u0095úù±âo\u001fxS}\u001fæÅ\u001a}ßjW\u001dK"
         .length();
      char var5 = '@';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new String[2];
            return;
         }

         var5 = var6.charAt(var4);
      }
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18372;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_A1E5D1", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_A1E5D1" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 28;
               case 1 -> 54;
               case 2 -> 29;
               case 3 -> 42;
               case 4 -> 21;
               case 5 -> 36;
               case 6 -> 46;
               case 7 -> 16;
               case 8 -> 22;
               case 9 -> 48;
               case 10 -> 10;
               case 11 -> 53;
               case 12 -> 18;
               case 13 -> 5;
               case 14 -> 27;
               case 15 -> 52;
               case 16 -> 1;
               case 17 -> 32;
               case 18 -> 15;
               case 19 -> 0;
               case 20 -> 63;
               case 21 -> 7;
               case 22 -> 24;
               case 23 -> 61;
               case 24 -> 50;
               case 25 -> 39;
               case 26 -> 49;
               case 27 -> 43;
               case 28 -> 3;
               case 29 -> 9;
               case 30 -> 8;
               case 31 -> 2;
               case 32 -> 55;
               case 33 -> 13;
               case 34 -> 41;
               case 35 -> 47;
               case 36 -> 30;
               case 37 -> 45;
               case 38 -> 33;
               case 39 -> 12;
               case 40 -> 23;
               case 41 -> 4;
               case 42 -> 38;
               case 43 -> 31;
               case 44 -> 56;
               case 45 -> 11;
               case 46 -> 34;
               case 47 -> 19;
               case 48 -> 26;
               case 49 -> 25;
               case 50 -> 14;
               case 51 -> 6;
               case 52 -> 62;
               case 53 -> 17;
               case 54 -> 59;
               case 55 -> 44;
               case 56 -> 37;
               case 57 -> 20;
               case 58 -> 40;
               case 59 -> 57;
               case 60 -> 60;
               case 61 -> 35;
               case 62 -> 58;
               default -> 51;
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
      e[0] = "\u0010. \u001fG1\u00143\"BE~\u0017(>RB\"\u0017(=R\u00035\u001d5$ED5\u0000o\u0018BH\"";
      e[1] = "\u0004\u0016#\u0017\u001d]\u000f\u00192X`E\u001c\u001e;\u0011";
      e[2] = "g\u000ed%[7{\u0014fyA#k\u0017-hE+m\u0012w%Ѷ";
      e[3] = "\b\r0]x(\u0014\u00172\u0001b<\u0004\u0014y\u0010f4\u0002\u0011#]c0\u0017\u0013y˘";
      e[4] = "k\u00003\u0004w\fo\u001d1YuCl\u0006-Ir\u001fl\u0006.I3$X,\u001dFt\bf\u001b";
      e[5] = "\u000f$\u0012Pf0\u000b9\u0010\rd\u007f\b\"\f\u001dc#\b\"\u000f\u001d\"4\u0002?\u0016\ne4\u001fe-\u0017o9<9\u001a\ri?\u000f.";
      e[6] = void.class;
      f[6] = "java/lang/Void";
      e[7] = "\u00060`3E\u0003\u0002-bnGL\u00016~~@\u0010\u00016}~\u0001\u0007\u000b+diF\u0007\u0016q_tL\n5-hnJ\f\u0006:)_Z\u000b\t;ho";
      e[8] = "~gZ\"v\u001fb}X~l\u000br~\u0013oh\u0003t{I\"m\u0007ay\u0013ͱ";
      e[9] = "MSLDR4QIN\u0018H AJ\u0005\tL(GO_DA1K\u000fX\u0013S5GL\u0005#n.VHM\u0003C VHD\u0004m L@L\u000fR";
      e[10] = "\u001dQ\tJ/<\u0001K\u000b\u00165(\u0011H@\u00072;\u0017\r\u0000\u000b) \u0014J\r\u0005) \u001dM@*2=\u001bE\u0007\u0007<=\u001bL\u00000$9\u0017";
      e[11] = "X]V=30DGTa)$TD\u001fp-,RAE=΅";
      e[12] = "\u0010\u0003ep\rW\u001b\ft?lY\u0010\u0007pe";
      e[13] = "J\ba%ZoO\u0004=#`C/0\u0016\u0016`1\u0017Z8v\u00014\u001b\u0006>";
      e[14] = "`zd)AWc;y8/\u0007 #d+/V!!nv\u0014\u001dd2nG";
      e[15] = "yGIPyz(HQXBљD\u0005\u0010\f,p~\u0006Q\u0011=";
      e[16] = "$\u001b\t@Qh`HA\u000e){r\nzOSnr\u0010MoRyev\u000fMB${\u001c\\\u000e)";
      e[17] = "/}*\b\ri|>AW\u0004\u007fWk$Ui:z=?T\u000es)e98";
      e[18] = "8[#r\u000evoB*krՙ\u0001\u0001>k\u0018ve_,cN\u0007";
      e[19] = "o#|\u001a]m=a,Obn<9yq]wa6/\u0010X{=0\u0015H\t*/3r\u0001Zr)_)\u0016\u0018g/%|A\u0003pQ";
      e[20] = "\u0007+\u0001cq5\u0002']eK\u0015~\u0007v\nt6\b \u000bkq:T&";
      e[21] = "\u0013Ub^\u001cWDLkG`Ϯ*\ffA\u001bZ[[\u007fH\u0002";
      e[22] = "\u0019>%\u007f;x\u001c2mx_˹&zw=!yA3$e'\u0015\u001f(#|3rV{{z_";
      e[23] = "8\n/$#\n|Ygj[\rn\u0001{\f:\u001dc?m; \u001be\fzV`\n`\t&m+Os\t\u0017j<\fq\u0019m?k\u0017fg";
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
               var12 = b(845214766555095L, 0L);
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
               var23 = b(845214766555095L, 0L);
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
               var23 = b(845214766555095L, 0L);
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
         if (var8 != 206 && var8 != 239 && var8 != 'T' && var8 != 246) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 221) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 234) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 206) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 239) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'T') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_A1E5D1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
