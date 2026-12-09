package org.rusherhack.client.impl;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.exceptions.AuthenticationException;
import java.net.URI;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandler;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.utils.WebUtils;
import org.rusherhack.client.api.utils.WebUtils$FormBuilder;
import org.rusherhack.core.logging.ILog;

public final class k {
   private static final URI Rusherhack$132;
   private JsonSerializableImpl y;
   private static final URI ResizeableWindowImpl8;
   private static final URI member_0587;
   private String ModuleCommand$4;
   private String member_054C;
   private static final URI Rusherhack$57;
   public static final String RenderImpl6;
   private String l;
   private static final URI C_0492;
   private GameProfile Game$5;
   private static final URI field_051C;
   private static final URI member_04BB;
   private static final URI Rusherhack$36;
   private static boolean member_00C3;
   private static final long keyCodec = 94504727302398L;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final long[] f;
   private static final Long[] g;
   private static final Map h;

   private void ListHudElement$ListItem$2() {
      k var3 = this;
      WebUtils.newRequestBuilder(Rusherhack$57);
      String var10001 = RusherhackImpl25.C_0121("F s=h'n/f!n:i");
      String var8 = "Bearer " + var3.l;
      Builder.header(var10001, var8);
      HttpRequest var10002 = Builder.build();
      BodyHandler var9 = WebUtils.ofJson(Rusherhack$9.class);
      WebUtils.sendRequest(var10002, var9);
      Rusherhack$9 var11;
      Rusherhack$9 var10004 = var11 = (Rusherhack$9)HttpResponse.body();
      GameProfile var10 = new GameProfile(var11.member_03A4, var11.RusherhackImpl35);
      var3.Game$5 = var10;
      member_01E4(var10004.RusherhackImpl35);
   }

   public void Module_3DA9FF(V var1) {
      boolean var4 = Module_ADEFEA();
      V var13 = var1;
      k var14 = this;
      String var9 = var13.Rusherhack$43;
      var14.l = var9;
      ListHudElement$ListItem$2();
      JsonSerializableImpl var10001 = var14.y;
      if (!var4) {
         if (var14.y == null) {
            return;
         }

         var10001 = var14.y;
         JsonSerializableImpl var10002 = var14.y;
         String var10;
         String var10003 = var10 = member_041C();
         ((JsonSerializableImpl)var14).member_041F = var10;
         String var11 = var10003;
         var10002.member_01C7 = var11;
      }

      String var12 = "refresh_token:" + var13.J;
      var10001.C_0455 = var12;
   }

   public k() {
      String var7 = "";
      this.l = var7;
      Object var8 = null;
      this.y = (JsonSerializableImpl)var8;
   }

   public void member_048A() {
      boolean var3;
      k var4;
      k var10002;
      label154: {
         label153: {
            label157: {
               var3 = member_0400();
               var4 = this;
               member_041C();
               var10002 = String.isEmpty();
               if (var3) {
                  label149: {
                     if (var10002 == false) {
                        var10002 = var4;
                        String var10003 = member_041C();
                        if (!var3) {
                           break label149;
                        }

                        if (var10003 != null) {
                           break label157;
                        }
                     }

                     var10002 = var4;
                     EventImpl11();
                  }

                  String.isEmpty();
               }

               if (!var3) {
                  break label154;
               }

               if (var10002 != false) {
                  break label153;
               }

               var10002 = var4;
               if (EventImpl11() == null) {
                  break label153;
               }
            }

            boolean var23 = false;
            boolean var10005 = true;
            break label154;
         }

         var10002 = true;
         boolean var10004 = true;
      }

      label134: {
         this = var10002;
         var10002 = this;
         label133:
         if (var3) {
            if (this == false) {
               var10002 = var4.l;
               boolean var24 = String.isEmpty();
               if (!var3) {
                  break label133;
               }

               if (!var24) {
                  int var33 = 5 >> 2;
                  break label134;
               }
            }

            var10002 = false;
         }

         boolean var26 = true;
      }

      Object var5;
      label124: {
         var5 = var10002;
         var10002 = this;
         label123:
         if (var3) {
            label121:
            if (this == false) {
               var10002 = var4;
               String var25 = EventImpl11();
               if (var3) {
                  if (var25 == null) {
                     break label121;
                  }

                  EventImpl11();
               }

               boolean var27 = String.isEmpty();
               if (!var3) {
                  break label123;
               }

               if (!var27) {
                  int var10006 = 3 & 5;
                  break label124;
               }
            }

            var10002 = false;
         }

         boolean var28 = true;
      }

      label159: {
         k var6 = var10002;
         var10002 = var5;
         if (var3) {
            if (var5 != 0) {
               break label159;
            }

            var10002 = var6;
         }

         if (var3 && var10002 == 0) {
            int var20 = 5 >> 2;
            int var29 = 5 >> 2;
         }
      }

      label98: {
         var15 = null;
         if (var5 != 0) {
            var5 = var4.l;

            try {
               var10002 = var4;
               var15 = member_040C(var5);
               break label98;
            } catch (AuthenticationException var13) {
               RusherhackImpl25.C_0121("A4n9b1'!huk:`<iup<s=''b3u0t='!h>b;=u|ez");
               int var30 = 1;
               Object[] var21 = new Object[2];
               var30 = true;
               var30 = 2 & 5;
               boolean var34 = true;
               ((Object[])var30)[var13] = (int)AuthenticationException.getMessage();
               int var10007 = 3 >> 1;
               var21[3 >> 1] = var13;
               Object[] var11 = var21;
               ILog.error((String)var21, var11);
            }
         }

         var10002 = var15;
      }

      if (var10002 == null) {
         throw new AuthenticationException(
            org.rusherhack.client.impl.render.RenderImpl3.member_01E4("\u001eT1Y=QxA7\u00154Z?\u00151[v\u0015\bY=T+PxA*LxG=\u00189Q<\\6RxA0\\+\u00159V;Z-[,\u0014")
         );
      }

      try {
         Module_3DA9FF(var15);
      } catch (Throwable var12) {
         AuthenticationException var10001 = new AuthenticationException();
         this("Failed to log in: " + Throwable.getMessage());
         throw var10001;
      }
   }

   private V member_040C(String var1) {
      try {
         WebUtils$FormBuilder.create();
         String var10002 = RusherhackImpl25.C_0121("d9n0i!X<c");
         String var9 = "29868cb5-1806-403e-b176-d3dcd76f3abb";
         WebUtils$FormBuilder.add(var10002, var9);
         String var10003 = org.rusherhack.client.impl.render.RenderImpl3.member_01E4("G=S*P+]\u0007A7^=[");
         String var10 = var1;
         WebUtils$FormBuilder var18 = WebUtils$FormBuilder.add(var10003, var10);
         String var10004 = RusherhackImpl25.C_0121("2u4i!X!~%b");
         String var11 = org.rusherhack.client.impl.render.RenderImpl3.member_01E4("G=S*P+]\u0007A7^=[");
         WebUtils$FormBuilder var12 = WebUtils$FormBuilder.add(var10004, var11);
         WebUtils.newFormPostRequest((URI)var18, var12);
         HttpRequest var19 = Builder.build();
         BodyHandler var13 = WebUtils.ofJson(Rusherhack.class);
         WebUtils.sendRequest(var19, var13);
         Rusherhack var17 = (Rusherhack)HttpResponse.body();
         if (Rusherhack$163.Module_CDEB30()) {
            String var10008 = RusherhackImpl25.C_0121("\u0010u'h''pto'pt");
            int var10011 = 1;
            Object[] var10009 = new Object[2];
            var10011 = true;
            var10011 = 3 & 4;
            int var10013 = 1;
            var10009[var10011] = var17.member_00E2;
            var10013 = 4 ^ 5;
            var10009[4 ^ 5] = var17.RusherhackImpl5;
            Object[] var14 = var10009;
            throw new Exception(String.format(var10008, var14));
         } else {
            String var10007 = "d=" + var17.member_0542;
            String var15 = var17.Game$6;
            return Module_E56D34(var10007, var15);
         }
      } catch (Throwable var16) {
         throw new AuthenticationException(org.rusherhack.client.impl.render.RenderImpl3.member_01E4("\u001eT1Y=QxA7\u00154Z?\u00151[xB1A0\u0015,Z3P6\u001b"), var16);
      }
   }

   public String member_041C() {
      return this.ModuleCommand$4;
   }

   public void Module_E23B24(String var1) {
      String var9 = var1;
      k var10 = this;
      String var8 = var9;
      var10.member_054C = var8;
   }

   public void Render$19(JsonSerializableImpl var1) {
      boolean var4 = member_0400();
      JsonSerializableImpl var11 = var1;
      k var12 = this;
      Object var10001 = var11;
      if (var4) {
         var10001 = var12;
         JsonSerializableImpl var9 = var11;
         var12.y = var9;
         member_01E4(var11.member_01C7);
         Module_E23B24(((JsonSerializableImpl)var12).C_0455);
         if (!JsonSerializableImpl.C_0230()) {
            return;
         }
      }

      String var10 = JsonSerializableImpl.w();
      ((k)var10001).l = var10;
   }

   public String member_01AF() {
      return this.l;
   }

   public String EventImpl11() {
      return this.member_054C;
   }

   static {
      _clinit_done: {
      long var25 = keyCodec ^ 139139875349644L;
      Render$21(true);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var25 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var13 = -305235519655835383L;
      int var15 = (int)var11.doFinal(new byte[]{(byte)(var13 >>> 56), (byte)(var13 >>> 48), (byte)(var13 >>> 40), (byte)(var13 >>> 32), (byte)(var13 >>> 24), (byte)(var13 >>> 16), (byte)(var13 >>> 8), (byte)var13});
      long var33 = (((Object[])var15)[0] & 255L) << 56 | (((Object[])var15)[1] & 255L) << 48 | (((Object[])var15)[2] & 255L) << 40 | (((Object[])var15)[3] & 255L) << 32 | (((Object[])var15)[4] & 255L) << 24 | (((Object[])var15)[5] & 255L) << 16 | (((Object[])var15)[6] & 255L) << 8 | ((Object[])var15)[7] & 255L;
      int var10001 = -1;
      e = var33;
      h = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var25 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[7];
      int var3 = 0;
      String var4 = "tBö\u008d¶ºG\\7H\u0018:\u009eâ¦\u001d%L®á4yüä)%\u0090©'Render$19\u0087tp½µâ\u001eò¡=";
      int var5 = "tBö\u008d¶ºG\\7H\u0018:\u009eâ¦\u001d%L®á4yüä)%\u0090©'Render$19\u0087tp½µâ\u001eò¡=".length();
      int var2 = 0;

      label29:
      while (true) {
         var10001 = var2;
         var2 += 8;
         int var7 = (int)var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var29 = var6;
         var10001 = var3++;
         long var35 = (((Object[])var7)[0] & 255L) << 56 | (((Object[])var7)[1] & 255L) << 48 | (((Object[])var7)[2] & 255L) << 40 | (((Object[])var7)[3] & 255L) << 32 | (((Object[])var7)[4] & 255L) << 24 | (((Object[])var7)[5] & 255L) << 16 | (((Object[])var7)[6] & 255L) << 8 | ((Object[])var7)[7] & 255L;
         int var38 = -1;

         while (true) {
            long var8 = var35;
            int var10 = (int)var0.doFinal(new byte[]{(byte)(var8 >>> 56), (byte)(var8 >>> 48), (byte)(var8 >>> 40), (byte)(var8 >>> 32), (byte)(var8 >>> 24), (byte)(var8 >>> 16), (byte)(var8 >>> 8), (byte)var8});
            long var40 = (((Object[])var10)[0] & 255L) << 56 | (((Object[])var10)[1] & 255L) << 48 | (((Object[])var10)[2] & 255L) << 40 | (((Object[])var10)[3] & 255L) << 32 | (((Object[])var10)[4] & 255L) << 24 | (((Object[])var10)[5] & 255L) << 16 | (((Object[])var10)[6] & 255L) << 8 | ((Object[])var10)[7] & 255L;
            switch (var38) {
               case 0:
                  var29[var10001] = var40;
                  if (var2 >= var5) {
                     f = var6;
                     g = new Long[7];
                     C_0492 = URI.create(org.rusherhack.client.impl.render.RenderImpl3.member_01E4("0A,E+\u000fw\u001a4Z?\\6\u001b5\\;G7F7S,Z6Y1[=\u001b;Z5\u001a;Z6F-X=G+\u001a7T-A0\u0007wCj\u001bh\u001a<P.\\;P;Z<P"));
                     Rusherhack$36 = URI.create(RusherhackImpl25.C_0121("o!s%to(zk:`<i{j<d'h&h3s:i9n;b{d:jzd:i&r8b'tzh4r!og(#5{7zs:l0i"));
                     member_0587 = URI.create(org.rusherhack.client.impl.render.RenderImpl3.member_01E4("0A,E+\u000fw\u001a4Z?\\6\u001b4\\.PvV7XwZ9@,]j\u0005\u0007A7^=[vF*S"));
                     ResizeableWindowImpl8 = URI.create(RusherhackImpl25.C_0121("=s!w&=z( t0u{f s=)-e:\u007f9n#b{d:jzr&b'(4r!o0i!n6f!b"));
                     field_051C = URI.create(org.rusherhack.client.impl.render.RenderImpl3.member_01E4("],A(Fb\u001awM+A+\u001b9@,]vM:Z Y1C=\u001b;Z5\u001a F,FwT-A0Z*\\\"P"));
                     Rusherhack$132 = URI.create(RusherhackImpl25.C_0121("=s!w&=z(4w<)8n;b6u4a!t0u#n6b&)6h8(4r!o0i!n6f!n:izk:`<i\np<s=X-e:\u007f"));
                     Rusherhack$57 = URI.create(org.rusherhack.client.impl.render.RenderImpl3.member_01E4("],A(Fb\u001awT(\\vX1[=V*T>A+P*C1V=FvV7XwX1[=V*T>AwE*Z>\\4P"));
                     member_04BB = URI.create(RusherhackImpl25.C_0121("=s!w&=z(4w<)8n;b6u4a!t0u#n6b&)6h8(0i!n!k0j0i!tzj6t!h'b"));
                     break _clinit_done;
                  }
                  break;
               default:
                  var29[var10001] = var40;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "¼.øËÍ²\t8\u007f\u0089\u0087ùScQ]";
                  var5 = "¼.øËÍ²\t8\u007f\u0089\u0087ùScQ]".length();
                  var2 = 0;
            }

            var10001 = var2;
            var2 += 8;
            var7 = (int)var4.substring(var10001, var2).getBytes("ISO-8859-1");
            var29 = var6;
            var10001 = var3++;
            var35 = (((Object[])var7)[0] & 255L) << 56 | (((Object[])var7)[1] & 255L) << 48 | (((Object[])var7)[2] & 255L) << 40 | (((Object[])var7)[3] & 255L) << 32 | (((Object[])var7)[4] & 255L) << 24 | (((Object[])var7)[5] & 255L) << 16 | (((Object[])var7)[6] & 255L) << 8 | ((Object[])var7)[7] & 255L;
            var38 = 0;
         }
      }
      }
   }

   public Rusherhack$76 member_0152() {
      boolean var3 = member_0400();
      WebUtils$FormBuilder.create();
      String var10002 = RusherhackImpl25.C_0121("d9n0i!X<c");
      String var9 = "29868cb5-1806-403e-b176-d3dcd76f3abb";
      WebUtils$FormBuilder var14 = WebUtils$FormBuilder.add(var10002, var9);
      String var10003 = org.rusherhack.client.impl.render.RenderImpl3.member_01E4("F;Z(P");
      String var10 = RusherhackImpl25.C_0121("\re:\u007f\u0019n#b{t<`;n;':a3k<i0X4d6b&t");
      WebUtils$FormBuilder var11 = WebUtils$FormBuilder.add(var10003, var10);
      WebUtils.newFormPostRequest((URI)var14, var11);
      HttpRequest var15 = Builder.build();
      BodyHandler var12 = WebUtils.ofJson(Rusherhack$76.class);
      HttpResponse var13;
      HttpResponse var16 = var13 = WebUtils.sendRequest(var15, var12);
      if (var3) {
         int var10004 = HttpResponse.statusCode();
         int var10005 = (int)e;
         boolean var10007 = true;
         if (var10004 != var10005) {
            throw new Exception("Unexpected response from " + C_0492);
         }

         HttpResponse.body();
      }

      return (Rusherhack$76)var16;
   }

   public V member_03AF(String var1) {
      boolean var4 = member_0400();
      String var16 = var1;
      WebUtils$FormBuilder.create();
      String var10002 = org.rusherhack.client.impl.render.RenderImpl3.member_01E4("V4\\=[,j1Q");
      String var9 = "29868cb5-1806-403e-b176-d3dcd76f3abb";
      WebUtils$FormBuilder.add(var10002, var9);
      String var10003 = RusherhackImpl25.C_0121("2u4i!X!~%b");
      String var10 = org.rusherhack.client.impl.render.RenderImpl3.member_01E4("-G6\u000f1P,SbE9G9X+\u000f7T-A0\u000f?G9[,\u0018,L(PbQ=C1V=j;Z<P");
      WebUtils$FormBuilder var18 = WebUtils$FormBuilder.add(var10003, var10);
      String var10004 = RusherhackImpl25.C_0121("c0q<d0X6h1b");
      String var11 = var16;
      WebUtils$FormBuilder var12 = WebUtils$FormBuilder.add(var10004, var11);
      WebUtils.newFormPostRequest((URI)var18, var12);
      HttpRequest var19 = Builder.build();
      BodyHandler var13 = WebUtils.ofJson(Rusherhack.class);
      WebUtils.sendRequest(var19, var13);
      Rusherhack var17;
      Rusherhack var10005 = var17 = (Rusherhack)HttpResponse.body();
      if (!var4 || !Rusherhack$163.Module_CDEB30()) {
         String var20 = var10005.member_0542;
         if (var4) {
            if (var10005.member_0542 == null) {
               throw new AuthenticationException(org.rusherhack.client.impl.render.RenderImpl3.member_01E4("\r[=M(P;A=QxG=F(Z6F=\u0015=G*Z*\u001b"));
            }

            var20 = var17.Game$6;
         }

         if (var20 != null) {
            String var10006 = "d=" + var17.member_0542;
            String var15 = var17.Game$6;
            return Module_E56D34(var10006, var15);
         } else {
            throw new AuthenticationException(org.rusherhack.client.impl.render.RenderImpl3.member_01E4("\r[=M(P;A=QxG=F(Z6F=\u0015=G*Z*\u001b"));
         }
      } else {
         if (String.equalsIgnoreCase(org.rusherhack.client.impl.render.RenderImpl3.member_01E4("T-A0Z*\\\"T,\\7[\u0007E=[<\\6R"))) {
            return null;
         }

         String var10009 = RusherhackImpl25.C_0121("\u0010u'h''pto'pt");
         int var10012 = 1;
         Object[] var10010 = new Object[2];
         var10012 = true;
         var10012 = 3 & 4;
         int var10014 = 1;
         var10010[var10012] = var17.member_00E2;
         var10014 = 3 >> 1;
         var10010[3 >> 1] = var17.RusherhackImpl5;
         Object[] var14 = var10010;
         throw new AuthenticationException(String.format(var10009, var14));
      }
   }

   private V Module_E56D34(String var1, String var2) {
      member_0400();
      Gson var10002 = WebUtils.GSON;
      String var11 = Gson.toJson(new C_0239(var1));
      WebUtils.newJsonPostRequest((URI)var10002, var11);
      String var10003 = RusherhackImpl25.C_0121("\u0014d6b%s");
      String var12 = org.rusherhack.client.impl.render.RenderImpl3.member_01E4("9E(Y1V9A1Z6\u001a2F7[");
      Builder.header(var10003, var12);
      HttpRequest var10004 = Builder.build();
      BodyHandler var13 = WebUtils.ofJson(q.class);
      HttpResponse var27 = WebUtils.sendRequest(var10004, var13);
      q var25 = (q)HttpResponse.body();
      HttpResponse var5 = var27;
      Gson var10005 = WebUtils.GSON;
      String var14 = Gson.toJson(new Rusherhack$152(var25.Module_ADEFEA));
      WebUtils.newJsonPostRequest((URI)var10005, var14);
      String var10006 = RusherhackImpl25.C_0121("\u0014d6b%s");
      String var15 = org.rusherhack.client.impl.render.RenderImpl3.member_01E4("9E(Y1V9A1Z6\u001a2F7[");
      Builder.header(var10006, var15);
      HttpRequest var10007 = Builder.build();
      BodyHandler var16 = WebUtils.ofJson(q.class);
      WebUtils.sendRequest(var10007, var16);
      q var23;
      Object var10008 = var23 = (q)HttpResponse.body();
      if (var5 != false) {
         if (((q)var10008).C_01B2 != -1L) {
            long var32;
            int var28 = (var32 = var23.C_01B2 - 2148916227L) == 0L ? 0 : (var32 < 0L ? -1 : 1);
            if (var5 != false) {
               if (!var28) {
                  throw new AuthenticationException(RusherhackImpl25.C_0121("\u0001o0'4d6h i!'<tue4i;b1'3u:ju_7h-)"));
               }

               long var33;
               var28 = (var33 = var23.C_01B2 - 2148916233L) == 0L ? 0 : (var33 < 0L ? -1 : 1);
            }

            if (var5 != false) {
               if (!var28) {
                  throw new AuthenticationException(
                     org.rusherhack.client.impl.render.RenderImpl3.member_01E4(
                        "\u0016Zxm:Z \u00159V;Z-[,\u0015>Z-[<\u0019xE4P9F=\u00154Z?\\6\u0015,]*Z-R0\u00155\\6P;G9S,\u001b6P,\u0015,ZxV*P9A=\u00157[=\u001b"
                     )
                  );
               }

               long var34;
               var28 = (var34 = var23.C_01B2 - 2148916235L) == 0L ? 0 : (var34 < 0L ? -1 : 1);
            }

            if (var5 != false) {
               if (!var28) {
                  throw new AuthenticationException(RusherhackImpl25.C_0121("S=buf6d:r;sun&'3u:jufud:r;s'~up=b'bu_7h-'\u0019n#bun&';h!'4q4n9f7k0)"));
               }

               long var35;
               var28 = (var35 = var23.C_01B2 - 2148916236L) == 0L ? 0 : (var35 < 0L ? -1 : 1);
            }

            if (var5 != false) {
               if (!var28) {
                  throw new AuthenticationException(org.rusherhack.client.impl.render.RenderImpl3.member_01E4("a0PxT;V7@6Ax[=P<FxT<@4AxC=G1S1V9A1Z6\u001b"));
               }

               long var36;
               var28 = (var36 = var23.C_01B2 - 2148916237L) == 0L ? 0 : (var36 < 0L ? -1 : 1);
            }

            if (var5 != false) {
               if (!var28) {
                  throw new AuthenticationException(org.rusherhack.client.impl.render.RenderImpl3.member_01E4("a0PxT;V7@6Ax[=P<FxT<@4AxC=G1S1V9A1Z6\u001b"));
               }

               long var37;
               var28 = (var37 = var23.C_01B2 - 2148916238L) == 0L ? 0 : (var37 < 0L ? -1 : 1);
            }

            if (!var28) {
               throw new AuthenticationException(
                  RusherhackImpl25.C_0121("S=buf6d:r;sun&'4'6o<k1'}r;c0uu6m.uf;cud4i;h!'%u:d0b1' i9b&tus=buf6d:r;sun&'4c1b1'!hufuA4j<k,'7~uf;'4c k!)")
               );
            }

            throw new AuthenticationException("XSTS Error: " + var23.C_01B2);
         }

         var10008 = Rusherhack$132;
         Gson var10009 = WebUtils.GSON;
         int var10013 = 3 ^ 3;
         boolean var10015 = true;
         String var17 = Gson.toJson(new Rusherhack$42(var25.ArgImpl11.Module_C74C76[var10013].member_0402, var23.Module_ADEFEA));
         WebUtils.newJsonPostRequest((URI)var10009, var17);
         String var10010 = org.rusherhack.client.impl.render.RenderImpl3.member_01E4("\u0019V;P(A");
         String var18 = RusherhackImpl25.C_0121("4w%k<d4s<h;(?t:i");
         Builder.header(var10010, var18);
         HttpRequest var10011 = Builder.build();
         BodyHandler var19 = WebUtils.ofJson(V.class);
         WebUtils.sendRequest(var10011, var19);
         HttpResponse.body();
      }

      V var26 = (V)var10008;
      WebUtils.newRequestBuilder(member_04BB);
      String var29 = org.rusherhack.client.impl.render.RenderImpl3.member_01E4("t-A0Z*\\\"T,\\7[");
      String var20 = "Bearer " + var26.Rusherhack$43;
      Builder.header(var29, var20);
      HttpRequest var30 = Builder.build();
      BodyHandler var21 = WebUtils.ofJson(JsonObject.class);
      WebUtils.sendRequest(var30, var21);
      JsonObject var31 = (JsonObject)HttpResponse.body();
      JsonArray var24;
      if ((var5 == false || (var24 = JsonObject.getAsJsonArray(RusherhackImpl25.C_0121("n!b8t"))) != null) && !JsonArray.isEmpty()) {
         String var22 = var2;
         var26.J = var22;
         return var26;
      } else {
         throw new AuthenticationException(org.rusherhack.client.impl.render.RenderImpl3.member_01E4("a0PxT;V7@6AxQ7P+\u00156Z,\u00157B6\u0015\u0015\\6P;G9S,\u0014"));
      }
   }

   public void member_01E4(String var1) {
      String var9 = var1;
      k var10 = this;
      String var8 = var9;
      var10.ModuleCommand$4 = var8;
   }

   public GameProfile member_01EC() {
      return this.Game$5;
   }

   public static void Render$21(boolean var0) {
      member_00C3 = var0;
   }

   public static boolean member_0400() {
      return member_00C3;
   }

   public static boolean Module_ADEFEA() {
      boolean var0 = member_0400();
      return !var0;
   }

   private static Throwable keyCodec(Throwable var0) {
      return var0;
   }

   private static String keyCodec(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
