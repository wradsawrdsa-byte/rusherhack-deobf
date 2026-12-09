package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.class_151;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.system.IRelationManager;
import org.rusherhack.client.api.utils.objects.PlayerRelation;
import org.rusherhack.client.api.utils.objects.PlayerRelation$State;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_188B1C implements IRelationManager {
   private final C_14A130 Ւ;
   private static String ŋ;
   private static final long b = C_D10D50.a(-3011900504692020353L, -8430792489829501398L, MethodHandles.lookup().lookupClass()).a(165045677110137L);
   private static final Object[] e = new Object[44];
   private static final String[] f = new String[44];

   @Override
   public List<PlayerRelation> getFriends() {
      long var1 = b ^ 128605298503913L;
      ArrayList var4 = new ArrayList();
      long var10000 = -2948299070006156649L;
      String var8 = Β();
      long var10002 = -2947507039446773378L;
      var10002 = -2946707499845848920L;
      List var10001 = this.Ւ.ɖ();
      var10002 = -2948583058731419129L;
      Iterator var7 = var10001.iterator();
      String var3 = var8;

      while (true) {
         Iterator var9 = var7;

         do {
            long var12 = -2948322001046100571L;
            if (!var9.hasNext()) {
               return var4;
            }

            var9 = var7;
         } while (var3 != null);

         long var13 = -2947608965582809319L;
         PlayerRelation var6;
         PlayerRelation var10 = var6 = (PlayerRelation)var7.next();
         long var14 = -2948499841219817718L;
         PlayerRelation$State var11 = var10.state();
         long var15 = -2947836084522393046L;
         if (var11 == PlayerRelation$State.FRIEND) {
            var10002 = -2946941158515542225L;
            var4.add(var6);
            if (var3 != null) {
               return var4;
            }
         }
      }
   }

   @Override
   public void removeFriend(String var1) {
      long var2 = b ^ 24287403309055L;
      long var10001 = 1156927125591561832L;
      var10001 = 1156672788058912702L;
      List var6 = this.Ւ.ɖ();
      Predicate var8 = var1x -> {
         long var2x = b ^ 46232610210458L;
         long var10001x = -1916972202995651215L;
         String var6x = var1x.username();
         long var10002x = -1917153400832704842L;
         return var6x.equalsIgnoreCase(var1);
      };
      long var10002 = 1156422290586042183L;
      var6.removeIf(var8);
      var10001 = 1156818582009702133L;
      var10002 = 1153906984706586585L;
      C_E7E43C.Ҡ.յ();
   }

   @Override
   public void removeEnemy(String var1) {
      long var2 = b ^ 35803792448251L;
      long var10001 = 9010028923844131692L;
      var10001 = 9009843869575273146L;
      List var6 = this.Ւ.ɖ();
      Predicate var8 = var1x -> {
         long var2x = b ^ 137978364684339L;
         long var10001x = 1138527256000563160L;
         String var6x = var1x.username();
         long var10002x = 1138760149080069151L;
         return var6x.equalsIgnoreCase(var1);
      };
      long var10002 = 9009549412038742595L;
      var6.removeIf(var8);
      var10001 = 9009995149200919537L;
      var10002 = 9009370580106369757L;
      C_E7E43C.Ҡ.յ();
   }

   public void Ў(String var1, String var2) {
      long var3 = b ^ 21686565448295L;
      long var10003 = 5590422859107585924L;
      this.removeFriend(var1);
      long var10001 = 5590724951077964784L;
      var10001 = 5590469526447778342L;
      List var7 = this.Ւ.ɖ();
      long var10005 = 5591567749027620431L;
      PlayerRelation var9 = new PlayerRelation(var1, var2, PlayerRelation$State.ENEMY);
      long var10002 = 5590158936458554785L;
      var7.add(var9);
      var10001 = 5590618537934601069L;
      var10002 = 5592210586831907393L;
      C_E7E43C.Ҡ.յ();
   }

   @Override
   public List<PlayerRelation> getEnemies() {
      long var1 = b ^ 135263952794703L;
      long var10000 = -7803745917763164623L;
      String var8 = Β();
      ArrayList var4 = new ArrayList();
      long var10002 = -7800702929342130728L;
      var10002 = -7801009886660381682L;
      List var10001 = this.Ւ.ɖ();
      var10002 = -7804024956535341407L;
      Iterator var7 = var10001.iterator();
      String var3 = var8;

      while (true) {
         Iterator var9 = var7;

         do {
            long var12 = -7803758282764132093L;
            if (!var9.hasNext()) {
               return var4;
            }

            var9 = var7;
         } while (var3 != null);

         long var13 = -7804189834627034177L;
         PlayerRelation var6;
         PlayerRelation var10 = var6 = (PlayerRelation)var7.next();
         long var14 = -7803932251112780884L;
         PlayerRelation$State var11 = var10.state();
         long var15 = -7804362658906458009L;
         if (var11 == PlayerRelation$State.ENEMY) {
            var10002 = -7801268836043672695L;
            var4.add(var6);
            if (var3 != null) {
               return var4;
            }
         }
      }
   }

   @Override
   public boolean isEnemy(String var1) {
      long var2 = b ^ 128193141391712L;
      long var10000 = 2782250393070916382L;
      String var9 = Β();
      long var10002 = 2779100949590450423L;
      var10002 = 2779338088926708001L;
      List var10001 = this.Ւ.ɖ();
      var10002 = 2782528804777741198L;
      Iterator var8 = var10001.iterator();
      String var4 = var9;

      label30:
      while (true) {
         long var13 = 2782226912291345452L;
         if (!var8.hasNext()) {
            boolean var24 = true;
            return false;
         }

         long var14 = 2782939947704510096L;
         Object var10 = var8.next();

         do {
            PlayerRelation var6;
            PlayerRelation var11 = var6 = (PlayerRelation)var10;
            long var15 = 2783177750424170123L;
            String var12 = var11.username();
            var10002 = 2782865822497373516L;
            if (!var12.equalsIgnoreCase(var1)) {
               continue label30;
            }

            long var16 = 2782612571978071683L;
            var10 = var6.state();
         } while (var4 != null);

         try {
            long var18 = 2782760644744711496L;
            if (var10 == PlayerRelation$State.ENEMY) {
               int var23 = 5 >> 2;
               return (boolean)(5 >> 2);
            }
         } catch (class_151 var7) {
            long var17 = 2782110975578293156L;
            throw a(var7);
         }

         boolean var22 = true;
         return false;
      }
   }

   public void Ϲ(String var1, String var2) {
      long var3 = b ^ 135322710872285L;
      long var9 = 8584290222745158307L;
      Β();
      long var10004 = 8587276605037888371L;
      this.removeEnemy(var1);
      long var10002 = 8587333228353909066L;
      var10002 = 8588152009336279196L;
      List var10001 = this.Ւ.ɖ();
      long var10006 = 8584741972425064990L;
      PlayerRelation var14 = new PlayerRelation(var1, var2, PlayerRelation$State.FRIEND);
      long var10003 = 8587893096460408603L;
      var10001.add(var14);
      var10002 = 8588282415092662743L;
      var10003 = 8584403277218599163L;
      C_E7E43C.Ҡ.յ();

      try {
         var9 = 8587952962992407327L;
         if (!Setting.ϓ()) {
            long var12 = 8583950098971537305L;
            Ӂ("maRbl");
         }
      } catch (class_151 var6) {
         long var11 = 8584147540813025817L;
         throw a(var6);
      }
   }

   public void w(PlayerRelation$State var1) {
      long var2 = b ^ 138274125648242L;
      long var10001 = -683613916193230619L;
      var10001 = -684485497364197069L;
      List var6 = this.Ւ.ɖ();
      Predicate var8 = var1x -> {
         long var2x = b ^ 3407090632547L;
         PlayerRelation var5 = var1x;
         PlayerRelation$State var6x = var1;

         try {
            long var7x = -6872874655846008704L;
            if (var5.state() == var6x) {
               int var8x = 3 >> 1;
               return (boolean)(3 >> 1);
            }
         } catch (class_151 var4) {
            long var10001x = -6872637345929771609L;
            throw a(var4);
         }

         boolean var10002x = true;
         return false;
      };
      long var10002 = -684261103125489206L;
      var6.removeIf(var8);
      var10001 = -684349731019849608L;
      var10002 = -680347432643931820L;
      C_E7E43C.Ҡ.յ();
   }

   @Override
   public void addFriend(String var1) {
      long var2 = b ^ 125381846877014L;
      long var10003 = 2640734534073369976L;
      this.Ϲ(var1, var1);
   }

   @Override
   public void addEnemy(String var1) {
      long var2 = b ^ 78683172638429L;
      long var10003 = -1643850158859246714L;
      this.Ў(var1, var1);
   }

   public C_188B1C() {
      long var1 = b ^ 82699497585460L;
      super();
      this.Ւ = new C_14A130();
      long var10000 = -2538476971047289386L;
      long var10001 = -2537467619964679298L;
      C_75C6FC var3 = C_D4316F.π.ʬ();
      long var10003 = -2538510426669262173L;
      var10003 = -2538510426669262173L;
      var10003 = -2538352676623189146L;
      var3.registerConfig(this.Ւ, this.Ւ);
   }

   @Override
   public boolean isFriend(String var1) {
      long var2 = b ^ 115494601665536L;
      long var10000 = 5475414387940245118L;
      String var9 = Β();
      long var10002 = 5472229837262900631L;
      var10002 = 5472485811102673985L;
      List var10001 = this.Ւ.ɖ();
      var10002 = 5475702774706644718L;
      Iterator var8 = var10001.iterator();
      String var4 = var9;

      label30:
      while (true) {
         long var13 = 5475366966879009100L;
         if (!var8.hasNext()) {
            boolean var24 = true;
            return false;
         }

         long var14 = 5476061306299124720L;
         Object var10 = var8.next();

         do {
            PlayerRelation var6;
            PlayerRelation var11 = var6 = (PlayerRelation)var10;
            long var15 = 5476316634767344619L;
            String var12 = var11.username();
            var10002 = 5475994676883656748L;
            if (!var12.equalsIgnoreCase(var1)) {
               continue label30;
            }

            long var16 = 5475760294155949027L;
            var10 = var6.state();
         } while (var4 != null);

         try {
            long var18 = 5475870610827542211L;
            if (var10 == PlayerRelation$State.FRIEND) {
               int var23 = 4 ^ 5;
               return (boolean)(4 ^ 5);
            }
         } catch (class_151 var7) {
            long var17 = 5475276178407042756L;
            throw a(var7);
         }

         boolean var22 = true;
         return false;
      }
   }

   public static void Ӂ(String var0) {
      ŋ = var0;
   }

   public static String Β() {
      return ŋ;
   }

   static {
      long var0 = b ^ 88407186444819L;
      b();
      long var10000 = 8498201295356199021L;
      if (Β() != null) {
         long var10001 = 8497864056714931543L;
         Ӂ("oSBGxc");
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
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
               case 0 -> 51;
               case 1 -> 42;
               case 2 -> 21;
               case 3 -> 3;
               case 4 -> 59;
               case 5 -> 35;
               case 6 -> 19;
               case 7 -> 16;
               case 8 -> 61;
               case 9 -> 14;
               case 10 -> 50;
               case 11 -> 9;
               case 12 -> 52;
               case 13 -> 29;
               case 14 -> 54;
               case 15 -> 7;
               case 16 -> 6;
               case 17 -> 22;
               case 18 -> 17;
               case 19 -> 12;
               case 20 -> 39;
               case 21 -> 25;
               case 22 -> 41;
               case 23 -> 28;
               case 24 -> 48;
               case 25 -> 23;
               case 26 -> 45;
               case 27 -> 5;
               case 28 -> 60;
               case 29 -> 62;
               case 30 -> 10;
               case 31 -> 8;
               case 32 -> 13;
               case 33 -> 1;
               case 34 -> 46;
               case 35 -> 34;
               case 36 -> 55;
               case 37 -> 26;
               case 38 -> 24;
               case 39 -> 0;
               case 40 -> 63;
               case 41 -> 27;
               case 42 -> 47;
               case 43 -> 11;
               case 44 -> 15;
               case 45 -> 30;
               case 46 -> 58;
               case 47 -> 20;
               case 48 -> 57;
               case 49 -> 2;
               case 50 -> 44;
               case 51 -> 37;
               case 52 -> 53;
               case 53 -> 33;
               case 54 -> 4;
               case 55 -> 56;
               case 56 -> 32;
               case 57 -> 18;
               case 58 -> 31;
               case 59 -> 43;
               case 60 -> 49;
               case 61 -> 40;
               case 62 -> 38;
               default -> 36;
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

   private static void b() {
      e[0] = "\u001d>\u007f2b&\u0001$}nx2\u0011'6\u007f|:\u0017\"l2y>\u0002 6˿";
      e[1] = void.class;
      f[1] = "java/lang/Void";
      e[2] = "V\u0005\u0002q+\tH\r\u0018>I\u0015O\u0010";
      e[3] = "y\u0006%\u00005}r\t4OTsy\u00020\u0015";
      e[4] = boolean.class;
      f[4] = "java/lang/Boolean";
      e[5] = "z8\u0019c\u0012hf\"\u001b?\b|v!P.\ftp$\nc\u0001m|d\u000b9\tqfd\u0011/\nxv>\rc0qt3\u001b?2xy+\n$\u000fs1\u0019\n,\u0014x";
      e[6] = "y!1zf$e;3&|0u8x7x8s=\"z}<f?x˔";
      e[7] = "K.uy>\u0002W4w%$\u0016G7<4 \u001eA2fy%\u001aT0<ǫ";
      e[8] = "w\u0019nJ;\u001c|\u0016\u007f\u0005F\u0004o\u0011vL";
      e[9] = "a5J7H\u0017}/HkR\u0003m,\u0003zV\u000bk)Y7S\u000f~+\u0003Φ";
      e[10] = "*^6\fP\u000f6D4PJ\u001b&G\u007fAN\u0013 B%\fѽ";
      e[11] = "\u0014$\u0006L\"\\\b>\u0004\u00108H\u0018=O\u0001<@\u001e8\u0015L9D\u000b:O\u0099";
      e[12] = "]\bW09\u001eA\u0012Ul#\nQ\u0011\u001e}'\u0002W\u0014D0*\u001b[TSq%\r[\u001d\u001e]$\u0005T\u0013Wk9\nF\u0013_p";
      e[13] = "_\u0018,8q\tC\u0002.dk\u001dS\u0001eul\u000eUD8sq\u0015Q\u0006\"lfRy9.dj\u001d\\\u00031wa\u0010U";
      e[14] = "nV\u0014Cd\u0004p^\u000e\f,\u0004jT\u0016K%\u001f*g\u0010G.\u0018gV\u0016G";
      e[15] = ".(_\u0004.\u000b22]X4\u001f\"1\u0016I0\u0017$4L\u0004=\u000e(tM^5\u00122tWH6\u001b\".K\u0004\f\u0012 #]X\u000e\u001b-;LC3\u0010";
      e[16] = "o[4\u000e0NqS.AWO`H#\u001bqI";
      e[17] = "\u0011|<'\u0013k\u0011|+{\u001fd\u000b7+e\u001fq\fFy<O";
      e[18] = "*\u000bv<dN6\u0011t`~Z&\u0012?qyI WbwbO,\u0017v<E^1\rx|q";
      e[19] = "2@\u00161\r\u001cf\u0019B1`\u001d NWl\t\u00056#\u00133]\u001b6\u0018Qq\t\u0000[";
      e[20] = ":!@{^\u0005;=L8os[\u0019p\u0003#=:!@{^\u0005;=L8";
      e[21] = "9(\u0017|ty84\u001b?E\fD\u001c/\u0013Ez{,Ts}{g \u0017";
      e[22] = "\u007f`*\u0018z\f=\"~\u0003\u0017Z8$~\u0007lv.?p\u0019z|(\"zc)\u000e|\"zXkL(9\u0017X/\b{>h\u001bs\u0007,Y";
      e[23] = "X(t\u0016/g\u000f*v\n@=_gvsz0R,q\t*e[{\n";
      e[24] = "{?\u0018&vttsGh\rʫD=V&|eu\u007fI:m\u000f";
      e[25] = "OcA\u001f]Q\u000ebE]!Ӷr7@^ZRIu\u0002\nA?\tb\u0003[@B\rkIc";
      e[26] = "$|:-M\u001c|8xw7\u0013aj2!K\u0015g\u0007\"wI\u0017r;uuK\u000b\u001d";
      e[27] = "h\u001b\u000b9\u001a\u0013<B_9w\u0014}\u0011LowTx\u0005\u000e3OUd\tM\u0002";
      e[28] = "K]!\u001blk\n\\%Y\u0010lv]g\fouJFi\u001cr\u0005\u001cIr\u0018`9\u0007Gb\u0005\u0010";
      e[29] = "K\u0001kI+*\u001c\u0003iUDvHESA4j!\u0005-\u0013~q^Fq\u001c)\u0016";
      e[30] = "\u000fmS\fH0NlWN4τ29RMO3\t{\u0010\u0019T^";
      e[31] = "<\u001aNDb^5M\r\u007fգ,%O\tG\u007fQ!FC\u007f";
      e[32] = "^&x-'\\\u0006b:w]H\n8m60s\t];56B\b!m4dLgf2wgU\u0018%nx02";
      e[33] = "w\u001c0QJS/Xr\u000b0T\"\u000bB\u000e[]u\u001c8^\u000eT\"gy\f\u000f\u0007)\u0018:P\u0000PN";
      e[34] = "\u0015zv\u001b:v\u00008i@Eύ~;.\u001d\u007fq\u0001xr\u0012(\u0016";
      e[35] = "\u0012\na#WSS\u000bea+ό/^`bPP\u0014\u001c\"6K=\u0011Yd$F\u0006S\u001b0?+FD\u001aa>VBMPY";
      e[36] = "w\u000b\u0014As\u000b9W_@\u001cȩKWTYy\r%\u000f\u0010\u001b#w";
      e[37] = "rg?=\u000bu3f;\u007fwa\"h`?\u001aU5lj'\u001b\u001bq4::\u001a 3vn!w`$w? \nd-=\u0007";
      e[38] = "\u001fDq>!#\u0016\u00132\u0005ӵQ\u001fDq>!#\u0016\u00132";
      e[39] = "pznL\u0004\u001d1{j\u000exѵM.o\r\u0003\u001evl-Y\u0018ss)kK\u0015H1k?Px\b&jnQ\u0005\f/ V";
      e[40] = "Dl!1\u00114\u0005m%sm \u0014c~3\u0000\u0017\u001fk|<md@;b V&\u0002oyM\u00161\u0003>x0\u00128I\u0006";
      e[41] = "ofW^v\u0004.gS\u001c\n\u0530R2\u0001Nw\t8m\u0016K3";
      e[42] = ")+P%Yr&g\u000fk\"ρ\u0016)Sd]rm&\u001f;\u0013";
      e[43] = "B\u0018@6R3\u0000\u0007\\'8x\u0010\u0007^<Do\u0007#X!Vc\u0012h\u000f,[9\u0016\u000fV$^s}YX,V:\u0010\u0001O+G\u0002\u0006\u0003E\u007fY\u007f\u0002\n\u000fG";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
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
               var12 = f(238313692286869L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(238313692286869L, 0L);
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
               var23 = f(238313692286869L, 0L);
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
         if (var8 != 234 && var8 != 'w' && var8 != 237 && var8 != 'H') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'u') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 236) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 234) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'w') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 237) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_188B1C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
