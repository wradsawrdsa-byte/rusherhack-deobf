package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.jagrosh.discordipc.IPCClient;
import com.jagrosh.discordipc.entities.DiscordBuild;
import com.jagrosh.discordipc.entities.RichPresence;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_5903;
import net.minecraft.class_7439;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.internal.EventRusherHack$Unload;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_17DEAA extends ToggleableModule {
   private final Timer ʚ;
   private int Ѩ;
   private final StringSetting ʛ;
   private final StringSetting ɨ;
   private final C_0737C0 Я;
   private final List<C_0737C0> A;
   private final BooleanSetting D;
   private final NullSetting ϻ;
   private final NullSetting ů;
   private final StringSetting Ȓ;
   private final C_0737C0 ʯ;
   private final EnumSetting<Enum_5C15C2> щ;
   private final NumberSetting<Long> ƹ;
   private int ɸ;
   private final NullSetting ɇ;
   private final NullSetting Ő;
   private int ϩ;
   private static final IPCClient ӟ;
   private final StringSetting Ց;
   private final NullSetting v;
   private final C_0737C0 Ũ;
   private int Ү;
   private final C_0737C0 ҏ;
   private final StringSetting Պ;
   private static final String ĸ;
   private final StringSetting Ȥ;
   private final C_0737C0 ѭ;
   private static final RichPresence.Builder я;
   private long B;
   private final Timer Ǳ;
   private final BooleanSetting Ȫ;
   private final C_0737C0 Զ;
   private final StringSetting Ҩ;
   private final C_0737C0 Б;
   private final BooleanSetting Ƕ;
   private final StringSetting ȕ;
   private final BooleanSetting ʉ;
   private final StringSetting д;
   private final C_0737C0 ϝ;
   private static final long a = C_D10D50.a(3116943694345461735L, -208582969730229429L, MethodHandles.lookup().lookupClass()).a(247318258394296L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Long[] g;
   private static final Map i;
   private static final Object[] j = new Object[189];
   private static final String[] k = new String[189];

   public Module_17DEAA() {
      long var1 = a ^ 69760769801856L;
      int var10005 = 11279;
      long var10006 = 3970159173111857745L ^ var1;
      String var82 = PlayerMessage.$("<enc:76577a33>");
      short var139 = 19211;
      long var10007 = 2090995777224156488L ^ var1;
      String var140 = PlayerMessage.$("<enc:50f572e8>");
      var10007 = 1831975418459262647L;
      super(var82, var140, ModuleCategory.CLIENT);
      short var159 = 10170;
      long var10008 = 1463006915750676938L ^ var1;
      var10008 = 1828748582926508566L;
      String var160 = PlayerMessage.$("<enc:41d101d4>");
      var10008 = 1830770990644244853L;
      this.щ = new EnumSetting<>(var160, Enum_5C15C2.BASIC);
      short var141 = 21327;
      var10007 = 8764080439552032023L ^ var1;
      var10007 = 1828748582926508566L;
      String var142 = PlayerMessage.$("<enc:6d8948b2>");
      var10007 = d<"z">(31997, 2747141724703366682L ^ var1);
      var10008 = 1828383916639970542L;
      Long var164 = var10007;
      var10008 = d<"z">(13114, 485557066516615644L ^ var1);
      long var10009 = 1828383916639970542L;
      Long var180 = var10008;
      var10009 = d<"z">(19034, 6481265937108248767L ^ var1);
      long var10010 = 1828383916639970542L;
      this.ƹ = new NumberSetting<>(var142, var164, var180, var10009);
      var10005 = (short)5727;
      var10006 = 1617356907638683658L ^ var1;
      var10006 = 1828748582926508566L;
      String var84 = PlayerMessage.$("<enc:17c158ca>");
      int var145 = 5 >> 2;
      int var181 = 5 >> 2;
      long var165 = 1825615883621161367L;
      this.D = new BooleanSetting(var84, Boolean.valueOf((boolean)var145));
      int var10004 = 28730;
      long var85 = 2648087763533307471L ^ var1;
      long var86 = 1828748582926508566L;
      String var68 = PlayerMessage.$("<enc:7b601e55>");
      var10005 = 3 ^ 3;
      boolean var166 = true;
      var10006 = 1825615883621161367L;
      this.Ƕ = new BooleanSetting(var68, Boolean.valueOf((boolean)var10005));
      int var10003 = 28320;
      long var69 = 5047332503585947898L ^ var1;
      long var70 = 1828748582926508566L;
      NullSetting var10001 = new NullSetting(PlayerMessage.$("<enc:26309e6f>"));
      BooleanSupplier var10002 = () -> {
         long var1x = a ^ 25515564937390L;
         long var10001x = 1675483618295617333L;
         var10001x = 1679497087925369304L;
         Enum_5C15C2 var10000x = this.щ.getValue();
         var10001x = 1677059533437452123L;
         long var10002x = 1676646442252836865L;
         return var10000x.equals(Enum_5C15C2.BASIC);
      };
      long var30 = 1829820258769702933L;
      this.ɇ = var10001.setVisibility(var10002);
      var10004 = (short)32007;
      long var88 = 3508578655651894142L ^ var1;
      long var89 = 1828748582926508566L;
      String var72 = PlayerMessage.$("<enc:1db8ec3>");
      var10005 = 3 >> 2;
      boolean var167 = true;
      var10006 = 1825615883621161367L;
      this.Ȫ = new BooleanSetting(var72, Boolean.valueOf((boolean)var10005));
      var10003 = (short)4496;
      long var73 = 1892638533413896135L ^ var1;
      long var74 = 1828748582926508566L;
      var10001 = new NullSetting(PlayerMessage.$("<enc:1cc1813a>"));
      var10002 = () -> {
         long var1x = a ^ 88962986557431L;
         long var10001x = 1736635343310297196L;
         var10001x = 1735999592446637697L;
         Enum_5C15C2 var10000x = this.щ.getValue();
         var10001x = 1742440430234101827L;
         long var10002x = 1737794430682672984L;
         return var10000x.equals(Enum_5C15C2.ADVANCED);
      };
      long var32 = 1829820258769702933L;
      this.Ő = var10001.setVisibility(var10002);
      short var189 = 32095;
      var10010 = 3464775662448775980L ^ var1;
      var10010 = 1828748582926508566L;
      String var190 = PlayerMessage.$("<enc:67a8a641>");
      int var199 = 3 >> 2;
      short var10012 = 1;
      long var10011 = 1825615883621161367L;
      this.ʉ = new BooleanSetting(var190, Boolean.valueOf((boolean)var199));
      short var191 = 23023;
      var10010 = 2389462746504968087L ^ var1;
      var10010 = 1828748582926508566L;
      this.Ց = new StringSetting(PlayerMessage.$("<enc:45c99f3d>"), "");
      short var182 = 2989;
      var10009 = 7361144918116197872L ^ var1;
      var10009 = 1828748582926508566L;
      this.ɨ = new StringSetting(PlayerMessage.$("<enc:18b9acd1>"), "");
      short var168 = 15480;
      long var183 = 3717700395655975477L ^ var1;
      var183 = 1828748582926508566L;
      this.Պ = new StringSetting(PlayerMessage.$("<enc:86126ad>"), "");
      short var148 = 6052;
      var165 = 5523886931659684312L ^ var1;
      var165 = 1828748582926508566L;
      this.ϻ = new NullSetting(PlayerMessage.$("<enc:2a59034e>"));
      short var91 = 29274;
      var10006 = 6752825711327910938L ^ var1;
      var10006 = 1828748582926508566L;
      String var92 = PlayerMessage.$("<enc:2360414f>");
      short var151 = 6052;
      var165 = 5523886931659684312L ^ var1;
      var165 = 1828748582926508566L;
      StringSetting var33 = new StringSetting(var92, PlayerMessage.$("<enc:76eabed6>"));
      var10004 = 5 >> 3;
      boolean var152 = true;
      long var93 = 1832169641812591120L;
      this.Ȓ = var33.setNameVisible((boolean)var10004);
      short var76 = 31235;
      long var94 = 8486622454748681332L ^ var1;
      long var95 = 1828748582926508566L;
      String var77 = PlayerMessage.$("<enc:773faae8>");
      var91 = 17040;
      var10006 = 3802372586783026410L ^ var1;
      var10006 = 1828748582926508566L;
      StringSetting var28 = new StringSetting(var77, PlayerMessage.$("<enc:159e8432>"));
      var10003 = 3 & 4;
      short var97 = 1;
      long var78 = 1832169641812591120L;
      this.Ҩ = var28.setNameVisible((boolean)var10003);
      int var35 = 3444;
      long var79 = 1177537213416661820L ^ var1;
      long var80 = 1828748582926508566L;
      var10001 = new NullSetting(PlayerMessage.$("<enc:34d5d5f7>"));
      long var36 = 1829899201449778641L;
      long var81 = 1831074524413598875L;
      var10002 = this.D::getValue;
      long var37 = 1829820258769702933L;
      this.v = var10001.setVisibility(var10002);
      int var207 = 3 >> 1;
      int var10013 = 3 >> 1;
      short var10026 = 657;
      long var10027 = 5400832790710578427L ^ var1;
      var10027 = 1828748582926508566L;
      String var239 = PlayerMessage.$("<enc:17eac1b5>");
      short var249 = 13521;
      long var10028 = 366480205439621763L ^ var1;
      var10028 = 1828748582926508566L;
      StringSetting var10024 = new StringSetting(var239, PlayerMessage.$("<enc:1d88414a>"));
      int var10025 = 3 >> 2;
      boolean var250 = true;
      long var240 = 1832169641812591120L;
      this.Ȥ = var10024.setNameVisible((boolean)var10025);
      var10026 = 9744;
      var10027 = 6063229721108760667L ^ var1;
      var10027 = 1828748582926508566L;
      String var242 = PlayerMessage.$("<enc:7cd6e9dd>");
      short var253 = 23364;
      var10028 = 7264321336145655071L ^ var1;
      var10028 = 1828748582926508566L;
      var10024 = new StringSetting(var242, PlayerMessage.$("<enc:6636e1dd>"));
      var10025 = 3 >> 2;
      boolean var254 = true;
      long var243 = 1832169641812591120L;
      this.ȕ = var10024.setNameVisible((boolean)var10025);
      short var232 = 6405;
      long var244 = 1655593343041140551L ^ var1;
      long var245 = 1828748582926508566L;
      this.ů = new NullSetting(PlayerMessage.$("<enc:279063c7>"));
      short var224 = 657;
      long var233 = 5400832790710578427L ^ var1;
      long var234 = 1828748582926508566L;
      String var225 = PlayerMessage.$("<enc:784df46e>");
      var232 = 23394;
      long var246 = 6769429505953477950L ^ var1;
      long var247 = 1828748582926508566L;
      StringSetting var10022 = new StringSetting(var225, PlayerMessage.$("<enc:339e62bb>"));
      int var10023 = 2 & 5;
      boolean var236 = true;
      long var226 = 1832169641812591120L;
      this.д = var10022.setNameVisible((boolean)var10023);
      short var220 = 9744;
      long var227 = 6063229721108760667L ^ var1;
      long var228 = 1828748582926508566L;
      String var221 = PlayerMessage.$("<enc:6277551c>");
      short var229 = 17040;
      long var237 = 3802372586783026410L ^ var1;
      long var238 = 1828748582926508566L;
      StringSetting var10021 = new StringSetting(var221, PlayerMessage.$("<enc:465d9cce>"));
      int var219 = 5 >> 3;
      boolean var230 = true;
      long var222 = 1832169641812591120L;
      this.ʛ = var10021.setNameVisible((boolean)var219);
      this.Ǳ = new Timer();
      this.ʚ = new Timer();
      boolean var10019 = true;
      long var10018 = 1824660448616140160L;
      this.ɸ = -1;
      boolean var10017 = true;
      long var10016 = 1829761409373824593L;
      this.ϩ = -1;
      boolean var10015 = true;
      long var10014 = 1832283394040615012L;
      this.Ѩ = var10013;
      boolean var216 = true;
      long var212 = 1829543066278845765L;
      this.Ү = var207;
      var10010 = 1831991523693436691L;
      var10010 = System.currentTimeMillis();
      var10011 = 1826616285324782341L;
      this.B = var10010;
      this.A = new ArrayList<>();
      var10012 = 21158;
      long var217 = 9108809190972701901L ^ var1;
      long var218 = 1828748582926508566L;
      this.Б = new C_A12A17(this, PlayerMessage.$("<enc:51a4feef>"));
      short var209 = 23428;
      long var214 = 682822171728786924L ^ var1;
      long var215 = 1828748582926508566L;
      this.Я = new C_814FD0(this, PlayerMessage.$("<enc:11efc5da>"));
      short var204 = 28561;
      var10011 = 6988857950693032445L ^ var1;
      var10011 = 1828748582926508566L;
      this.ϝ = new C_A6CA3E(this, PlayerMessage.$("<enc:4968bd4e>"));
      short var194 = 18525;
      var10010 = 2711703301585970735L ^ var1;
      var10010 = 1828748582926508566L;
      this.ѭ = new C_1950E7(this, PlayerMessage.$("<enc:6379f341>"));
      short var185 = 17905;
      var10009 = 7817164857299381125L ^ var1;
      var10009 = 1828748582926508566L;
      this.ҏ = new C_1027B9(this, PlayerMessage.$("<enc:155c2a47>"));
      short var173 = 32470;
      var183 = 6791476807124291714L ^ var1;
      var183 = 1828748582926508566L;
      this.ʯ = new C_E16623(this, PlayerMessage.$("<enc:7a72fc23>"));
      short var155 = 30094;
      var165 = 8115262561297210357L ^ var1;
      var165 = 1828748582926508566L;
      this.Զ = new C_2E933F(this, PlayerMessage.$("<enc:767cacee>"));
      var97 = 3119;
      var10006 = 5210620316026135129L ^ var1;
      var10006 = 1828748582926508566L;
      this.Ũ = new C_5F1AD5(this, PlayerMessage.$("<enc:5a33ba9b>"));
      long var11 = 1829899201449778641L;
      BooleanSetting var10000 = this.D;
      var35 = 3 >> 1;
      Setting[] var12 = new Setting[3 >> 1];
      int var39 = 1;
      var39 = 2 & 5;
      int var99 = 1;
      long var100 = 1824897812318132127L;
      var12[var39] = this.Ƕ;
      e<"Z">(var10000, var12, 1824394635765658265L, var1);
      long var13 = 1828185836741325815L;
      NullSetting var3 = this.ɇ;
      var39 = 3 >> 1;
      Setting[] var14 = new Setting[3 >> 1];
      int var42 = 1;
      var42 = 3 >> 2;
      var99 = (boolean)1;
      long var102 = 1829455155092400109L;
      var14[var42] = this.Ȫ;
      e<"Z">(var3, var14, 1824394635765658265L, var1);
      long var15 = 1830676903743478680L;
      NullSetting var4 = this.Ő;
      int var44 = 1;
      Setting[] var16 = new Setting[4];
      var44 = (boolean)1;
      var44 = 3 ^ 3;
      var99 = (boolean)1;
      long var104 = 1825539895221622063L;
      var16[var44] = this.ʉ;
      var44 = 2 ^ 3;
      var99 = 2 ^ 3;
      long var106 = 1831292199861889965L;
      var16[var44] = this.ϻ;
      int var107 = 1;
      long var108 = 1832482787612512908L;
      var16[2] = this.v;
      var107 = (boolean)1;
      long var110 = 1830831127457576566L;
      var16[3] = this.ů;
      e<"Z">(var4, var16, 1824394635765658265L, var1);
      long var17 = 1825539895221622063L;
      var10000 = this.ʉ;
      int var48 = 1;
      Setting[] var18 = new Setting[3];
      var48 = (boolean)1;
      var48 = 5 >> 3;
      var107 = (boolean)1;
      long var112 = 1827115622270711569L;
      var18[var48] = this.Ց;
      var48 = 5 >> 2;
      var107 = 5 >> 2;
      long var114 = 1830314215032495037L;
      var18[var48] = this.ɨ;
      int var115 = 1;
      long var116 = 1828002421684381045L;
      var18[2] = this.Պ;
      e<"Z">(var10000, var18, 1824394635765658265L, var1);
      long var19 = 1831292199861889965L;
      NullSetting var6 = this.ϻ;
      int var52 = 1;
      Setting[] var20 = new Setting[2];
      var52 = (boolean)1;
      var52 = 3 & 4;
      var115 = (boolean)1;
      long var118 = 1831520283166210394L;
      var20[var52] = this.Ȓ;
      var52 = 5 >> 2;
      var115 = 5 >> 2;
      long var120 = 1832229147486424103L;
      var20[var52] = this.Ҩ;
      e<"Z">(var6, var20, 1824394635765658265L, var1);
      long var21 = 1832482787612512908L;
      NullSetting var7 = this.v;
      int var56 = 1;
      Setting[] var22 = new Setting[2];
      var56 = (boolean)1;
      var56 = 5 >> 3;
      int var121 = 1;
      long var122 = 1824769761493685817L;
      var22[var56] = this.Ȥ;
      var56 = 3 & 5;
      var121 = 3 & 5;
      long var124 = 1831566182535770349L;
      var22[var56] = this.ȕ;
      e<"Z">(var7, var22, 1824394635765658265L, var1);
      long var23 = 1830831127457576566L;
      NullSetting var8 = this.ů;
      int var60 = 1;
      Setting[] var24 = new Setting[2];
      var60 = (boolean)1;
      var60 = 2 & 5;
      int var125 = 1;
      long var126 = 1828422213483045886L;
      var24[var60] = this.д;
      var60 = 4 ^ 5;
      var125 = 4 ^ 5;
      long var128 = 1830465356584484169L;
      var24[var60] = this.ʛ;
      e<"Z">(var8, var24, 1824394635765658265L, var1);
      int var64 = 1;
      Setting[] var25 = new Setting[5];
      var64 = (boolean)1;
      var64 = 3 >> 2;
      int var129 = 1;
      long var130 = 1832590389630408987L;
      var25[var64] = this.щ;
      var64 = 5 >> 2;
      var129 = 5 >> 2;
      long var132 = 1830259562273102044L;
      var25[var64] = this.ƹ;
      boolean var133 = true;
      long var134 = 1829899201449778641L;
      var25[2] = this.D;
      var133 = true;
      long var136 = 1828185836741325815L;
      var25[3] = this.ɇ;
      var133 = true;
      long var138 = 1830676903743478680L;
      var25[4] = this.Ő;
      e<"Z">(this, var25, 1827222383378327752L, var1);
      long var26 = 1832686121125330460L;
      this.ċ();
   }

   private String п(String var1) {
      long var2 = a ^ 78334931914717L;
      long var10000 = 7496172135176854449L;
      Setting[] var4 = C_0737C0.ʋ();
      long var10001 = 7509922450421187234L;
      var10001 = 7511976648684948657L;
      Iterator var5;
      Iterator var8 = var5 = this.A.iterator();

      while (true) {
         var10001 = 7494521466290369424L;
         if (!var8.hasNext()) {
            var9 = var1;
            break;
         }

         var10001 = 7496111567649116250L;
         C_0737C0 var7 = (C_0737C0)var5.next();
         long var10002 = 7496065600164292053L;
         String var13 = var7.Ȅ();
         long var10003 = 7496682659145044141L;
         String var14 = var7.ə();
         var10003 = 7495687924269048091L;
         var9 = var1.replace(var13, var14);
         if (var4 == null) {
            break;
         }

         var1 = var9;
         var8 = var5;
      }

      return var9;
   }

   @Override
   public void onEnable() {
      long var1 = a ^ 53011712763067L;
      Module_17DEAA var3 = this;

      try {
         long var12 = -4370877780360968920L;
         var12 = System.currentTimeMillis();
         long var21 = -4367789523701862082L;
         var3.B = var12;
         long var6 = -4366797320045915445L;
         IPCClient var7 = ӟ;
         int var14 = 3 >> 2;
         boolean var24 = true;
         DiscordBuild[] var15 = new DiscordBuild[var14];
         var24 = true;
         e<"Z">(var7, var15, -4366441554253190032L, var1);
      } catch (Throwable var4) {
         long var10002 = -4365087055109500817L;
         this.toggle();
         long var10001 = -4365947225578134496L;
         ILogger var10000 = this.getLogger();
         short var8 = 23508;
         var10002 = 5589045701944733586L ^ var1;
         var10002 = -4370169076321044435L;
         String var9 = PlayerMessage.$("<enc:4337cf96>");
         int var10004 = 4 ^ 5;
         Object[] var18 = new Object[4 ^ 5];
         int var26 = 1;
         var26 = 3 ^ 3;
         boolean var10006 = true;
         var18[var26] = var4;
         e<"Z">(var10000, var9, var18, -4366636040334137548L, var1);
         C_0954A2 var5 = e<"Z">(e<"î">(-4367532052175263692L, var1), -4367771919858038644L, var1);
         var10001 = -4364068433038505311L;
         NotificationType var11 = NotificationType.ERROR;
         short var19 = 5934;
         long var10003 = 4403858513067909977L ^ var1;
         var10003 = -4370169076321044435L;
         String var20 = PlayerMessage.$("<enc:50bf00c2>");
         var10003 = -4370730154551474526L;
         var5.send(var11, (NotificationType)var20);
      }
   }

   @Subscribe
   private void Ƌ(EventRusherHack$Unload var1) {
      long var2 = a ^ 131614972734448L;

      try {
         long var5 = 5489117722760813952L;
         long var8 = 5481784242502862539L;
         ӟ.close();
      } catch (Throwable var4) {
         long var10001 = 5486032664751025003L;
         ILogger var10000 = this.getLogger();
         short var6 = 18420;
         long var10002 = 1955947053940505794L ^ var2;
         var10002 = 5481247863847532390L;
         String var7 = PlayerMessage.$("<enc:4d31ff3>");
         int var10004 = 4 ^ 5;
         Object[] var10 = new Object[4 ^ 5];
         int var11 = 1;
         var11 = 3 >> 2;
         boolean var10006 = true;
         var10[var11] = var4;
         e<"Z">(var10000, var7, var10, 5489272413055854719L, var2);
      }
   }

   static {
      long var20 = a ^ 132509738612329L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[54];
      int var16 = 0;
      String var15 = "p'\u008d¯\u00adz°¥÷ïJIþ§¡6\u0010üäª³0±¦\u001eíÍ\n\u000e\u0099b\u0094\u001e  ô\u0001ÏÖb¬:bm²A\u0007\u009fïÞ\u009bNb¥2\u0099:\u0086fWÝnéiÐè(\u0000FËb\u009c¨Y1ÿqÙ$¥\u008dÖô×ènÀ\u001d¬UæÞ\u001b¬ÿ\u009eÇ{ÝÒ\u001bë-\u0018E\u0088² aNBPlð}Â©\u001aç\u0083\u001bMâã\u0083\u0002h¶_(ã¯þ\bf\u0090¶\u0082^|(çÑâòp¨Cãµ\u001e¶)GBT\u0091\u009dw\u00904W°sÝ,K\u008f¼hÙ6îÜÿÅâº\u009a8d0RþFuíÅ\u0095ËÓ:ô\u000f\u008dx#\u009f6ã)½\r67±ÏÈõÖ#¥\u0003\u008cÜ\u0017\u009e 1ð 4·Aö\u009e¾Ñw\u0012\u0018µW\u0089Ú78\u000e\u0097»^+\u0086Õ\u0085I\u0011µÜ*>t\u0011Î©\u0010Dýåid\u009b\u0019p\u0085È\u00952\u008eÁ\u0001ª(9ÏE&_BfÆóðB\r@È\u001a\u0085&ÚCQÂ\u0016C¾ÒÙõ\u008fe\u0002\u001d\f\u00ad\u0095\u0094Ü¤\u0085îïH\u0085\fÖï©tÀ5\u0017w-\r+\u0096Æ£·\u001d\u00951\u0003\u008d\u008e5°\u0083ª\"\u0082\u0084jÀrö\u0014÷\u001a¤°Éº\u009dÎí\u001f£Xè\u0014\u001c+õÑsd¥e06\u000b**C\u0005¸©*6Å_ß}(\u0095#à2<\u0089©\u009c\\pO\u0097ÇÂFMà\u008aG0\u00981?¨fNNî\u0092g\\|±cÿj\u0098°1q\u0010è\u009f\u00905ñÍw\u0016rf*lE©Z+\u0010VÁ\u009d!¤\u008b,¶|ÏM\u0015µÍg¼\u0018Ûà\u0086?û¿öN\u001a\u001f8\n\u0084\u009fQ\u001aù6¼HW>,)\u0010\u009e\fu\u0089«6-\u0012<¬cB\u0095\u0017½¤ \u0085L¡\u0012=\u001a,\u0092eôîñØU\u0086\u0000·\u0011Ã\u0006©*¨\u009e\u008c\u0019øW²c¢\u0000\u0018ÖC\f\u0088;Í\u0087\u0081rt¾ù®ëÔ[`kÑ0ìC5!\u0010ÝÖ\u0018áïªÕ={öÍi i0f ÏÈ»Þ\u001f\u0014W8\u0088ñ\u0092-ßø\u0093K®ø\u001c\u0081Hò\u0010!é\u0013ì7J!\u0006¼ îÎ0\u007fRò\r\u009e\r½³åg\\Ä¬9Æ\u0017ÏÅ û|Æ²r@\u0017æûÖP\u0090¦À\u00965\u0005\u000b\u000fé:ßÙª\u0010Xm\n\u00129¡\nR\u008eÓ\u000bî\u0091\u0096X?\u0017bW 7\u0006z\u000bÑ24\u000eÐ\u0086[¾\u0001\u0010\u00151±B;\u00012\u0084È[\u00ad\u008d6\u0095Ýâ</U\u008c¦*mÿ\u009a\u0005Î>Ü\u008cÆð\u0010h\u00adÂ\u0085Æ\u001e\u001e\f¾9\f14¶yÕ(¼q_\u0011 ª\u0013\u000bò\u0004þxS(Üè \u00ad¹\u0000\u0019ýË{:\u0098r\u0012\u00123¸#J£\u0006}\u0017²èk\u0010XRì¦\u008aÞæ\u0018Eó*pÃ\u0017\u0087°\u0010\u009b\"úíni\u0017\u009b`I\u0088\u0005¤½ï\u00180,Iñ½\u008d\u001dÿIÞ^oÞFï¡&\u001b\u008bT\u0093ö\u0014×\u009eU½öÊ¤é\u000b\u000ev\u0089½Úz9Ü°\u0085:Æ\u0096±\u0095þ!\u0010\u0017ÉM·å×ræ\u009dYL[PBW\u0012\u0010Eùj~\u0019\u0088÷÷¬\u0014\u0082$\u0011°)M(°\u009a`÷Ä\u000b\tð×VVâ\u0084\u0093LàuÅM§æÂz\u0093\u0011²\u000bd\b\u0012ýüòî8\u0007H÷¤n(Ä7\u0017\u0010è`5XåöA\f¼uÝ\u0013\u0016°ä\u00938Ð\u0003(4X±\u0084ëê1¹\u0094a}*vpË\u0080P\u009a·Î\u008bVMÉ)\u0099\u001ckëèuF?~ë\u0018{\u0094\u0018Ç\u0015.D&PGbôT¹\u00031ßL\u008fÊ;³\u007fZiÚcÎÈ\u000fíÊ0AëádM]\u008f\u0085jr\u0085]\u000fº¯5-k\u0089\u0019þ¢'\u0004r\u0007Qî OQXaf1\u0082¼ Ak\u0088ètà\u009dyç\f?õ8P\u0001oX'A=\u0089«\u008f YuáÜÖó\u0094%·¢09Q\u001f\u008dü\u0016÷Ú8\rêL\"¬ðÃìå¯\u0087\u0018\u00104»ÁñÝÆ-®²\u009fg%8\f\u001eó0Ê\n¤ryè\u0095\u0092ü4¸ÞÚàSúÓðLÛx¯ôe°fE\u0011ù\u0084\nqéÃû}·>\u0006\u0002\u008aÓtØ<\u0083û!H<f\u001a»°\u001cGlzH\u0004\u0081m\u0091A\u0002É-°\u008b\u0085ø\u0096:gÿp~ñ*\u0091\u0011áé¿:\u0011¶\u00adY\u0098¼ð´§bm*EAMc\f\u0003ñ\u009b¨Fâî4D®©'\u0092\u00830½Ùn[ \u008c-+Ô<ú\u0013ã,\u008ar¡Q¤\u009dû¢ìT!¸ÅO·`ÜÜ+\u0000+ \u000b(®\u001f\u001bþ4RÿÅ(#3}Ü¦Q.·\u0092e\u0081u¦\u009a\u0096L®ÝqI\u009f\u0086àÝ\u008c\u0094y\"ÆA, ä\u0001\u0004éª¹\rÙNÜ=8f\u00813\u0088êB\u0010zù_©eEJ=©\u0010\u001c\u0090¥\u0018Bnµ&¤H=\u0011¤Ì¤³iþ6í\u0006û\u001d¸\u0002Ì®ß\u0010h\u0098¦\u009a³©øIf>_xõäÅ¹\u0010jN¥\u009e<Þ66öE=6¬\u001cî¸ nÏ1\u0093Õì\u008e2#s\u0089\u000eÎ!XV\u0002\t¿\u0092¿\u009aª%N\u00adTßéE_& ¦±ÜçÏJ\u0003\u0090\u0006Ë\u0089\u0082\u0095ð\u0094\u0092\u00137!ÐßÚ'sÅôre\u0099\u008dg\u0004 Ã[©ÞÓ¤Kw\b |\u009d\u0096ôüß`\u0006\u0005Ã©ü\u0092 û½\u001f¢¨¾\u0085Æ\u0010ÇÓ\u0013áÜòë¢t?G%E6õ\u0017 Ê\u0083g÷3â¨\u0091d\u0099&.£T=ëJ,@\u0082@g#SJ\u0012kÑ¦\u0080³\t0áaÝØ\u001d\u0017í\u0012câ\u008215\u0013\u0001ãÒ\u0012Ó Yå2])q%?¸§\u007fEp\u0093üÇ89øxÞ\u0014\u0091¯4þ\u0092\u0006 tÂ2{îøT Ô\u009fM\u0018fDö\u009båå2Ä)®\u000fÐ\u00166Êíµ°µë\u00181â÷~bV\u0096ÿ4Ç¥\u00859:ëY4\u001d\u0018\u001ft.)¾\u0010·Räo\u001d\u0001\u0093¡\u0007ñ®ý÷Ü 1";
      int var17 = "p'\u008d¯\u00adz°¥÷ïJIþ§¡6\u0010üäª³0±¦\u001eíÍ\n\u000e\u0099b\u0094\u001e  ô\u0001ÏÖb¬:bm²A\u0007\u009fïÞ\u009bNb¥2\u0099:\u0086fWÝnéiÐè(\u0000FËb\u009c¨Y1ÿqÙ$¥\u008dÖô×ènÀ\u001d¬UæÞ\u001b¬ÿ\u009eÇ{ÝÒ\u001bë-\u0018E\u0088² aNBPlð}Â©\u001aç\u0083\u001bMâã\u0083\u0002h¶_(ã¯þ\bf\u0090¶\u0082^|(çÑâòp¨Cãµ\u001e¶)GBT\u0091\u009dw\u00904W°sÝ,K\u008f¼hÙ6îÜÿÅâº\u009a8d0RþFuíÅ\u0095ËÓ:ô\u000f\u008dx#\u009f6ã)½\r67±ÏÈõÖ#¥\u0003\u008cÜ\u0017\u009e 1ð 4·Aö\u009e¾Ñw\u0012\u0018µW\u0089Ú78\u000e\u0097»^+\u0086Õ\u0085I\u0011µÜ*>t\u0011Î©\u0010Dýåid\u009b\u0019p\u0085È\u00952\u008eÁ\u0001ª(9ÏE&_BfÆóðB\r@È\u001a\u0085&ÚCQÂ\u0016C¾ÒÙõ\u008fe\u0002\u001d\f\u00ad\u0095\u0094Ü¤\u0085îïH\u0085\fÖï©tÀ5\u0017w-\r+\u0096Æ£·\u001d\u00951\u0003\u008d\u008e5°\u0083ª\"\u0082\u0084jÀrö\u0014÷\u001a¤°Éº\u009dÎí\u001f£Xè\u0014\u001c+õÑsd¥e06\u000b**C\u0005¸©*6Å_ß}(\u0095#à2<\u0089©\u009c\\pO\u0097ÇÂFMà\u008aG0\u00981?¨fNNî\u0092g\\|±cÿj\u0098°1q\u0010è\u009f\u00905ñÍw\u0016rf*lE©Z+\u0010VÁ\u009d!¤\u008b,¶|ÏM\u0015µÍg¼\u0018Ûà\u0086?û¿öN\u001a\u001f8\n\u0084\u009fQ\u001aù6¼HW>,)\u0010\u009e\fu\u0089«6-\u0012<¬cB\u0095\u0017½¤ \u0085L¡\u0012=\u001a,\u0092eôîñØU\u0086\u0000·\u0011Ã\u0006©*¨\u009e\u008c\u0019øW²c¢\u0000\u0018ÖC\f\u0088;Í\u0087\u0081rt¾ù®ëÔ[`kÑ0ìC5!\u0010ÝÖ\u0018áïªÕ={öÍi i0f ÏÈ»Þ\u001f\u0014W8\u0088ñ\u0092-ßø\u0093K®ø\u001c\u0081Hò\u0010!é\u0013ì7J!\u0006¼ îÎ0\u007fRò\r\u009e\r½³åg\\Ä¬9Æ\u0017ÏÅ û|Æ²r@\u0017æûÖP\u0090¦À\u00965\u0005\u000b\u000fé:ßÙª\u0010Xm\n\u00129¡\nR\u008eÓ\u000bî\u0091\u0096X?\u0017bW 7\u0006z\u000bÑ24\u000eÐ\u0086[¾\u0001\u0010\u00151±B;\u00012\u0084È[\u00ad\u008d6\u0095Ýâ</U\u008c¦*mÿ\u009a\u0005Î>Ü\u008cÆð\u0010h\u00adÂ\u0085Æ\u001e\u001e\f¾9\f14¶yÕ(¼q_\u0011 ª\u0013\u000bò\u0004þxS(Üè \u00ad¹\u0000\u0019ýË{:\u0098r\u0012\u00123¸#J£\u0006}\u0017²èk\u0010XRì¦\u008aÞæ\u0018Eó*pÃ\u0017\u0087°\u0010\u009b\"úíni\u0017\u009b`I\u0088\u0005¤½ï\u00180,Iñ½\u008d\u001dÿIÞ^oÞFï¡&\u001b\u008bT\u0093ö\u0014×\u009eU½öÊ¤é\u000b\u000ev\u0089½Úz9Ü°\u0085:Æ\u0096±\u0095þ!\u0010\u0017ÉM·å×ræ\u009dYL[PBW\u0012\u0010Eùj~\u0019\u0088÷÷¬\u0014\u0082$\u0011°)M(°\u009a`÷Ä\u000b\tð×VVâ\u0084\u0093LàuÅM§æÂz\u0093\u0011²\u000bd\b\u0012ýüòî8\u0007H÷¤n(Ä7\u0017\u0010è`5XåöA\f¼uÝ\u0013\u0016°ä\u00938Ð\u0003(4X±\u0084ëê1¹\u0094a}*vpË\u0080P\u009a·Î\u008bVMÉ)\u0099\u001ckëèuF?~ë\u0018{\u0094\u0018Ç\u0015.D&PGbôT¹\u00031ßL\u008fÊ;³\u007fZiÚcÎÈ\u000fíÊ0AëádM]\u008f\u0085jr\u0085]\u000fº¯5-k\u0089\u0019þ¢'\u0004r\u0007Qî OQXaf1\u0082¼ Ak\u0088ètà\u009dyç\f?õ8P\u0001oX'A=\u0089«\u008f YuáÜÖó\u0094%·¢09Q\u001f\u008dü\u0016÷Ú8\rêL\"¬ðÃìå¯\u0087\u0018\u00104»ÁñÝÆ-®²\u009fg%8\f\u001eó0Ê\n¤ryè\u0095\u0092ü4¸ÞÚàSúÓðLÛx¯ôe°fE\u0011ù\u0084\nqéÃû}·>\u0006\u0002\u008aÓtØ<\u0083û!H<f\u001a»°\u001cGlzH\u0004\u0081m\u0091A\u0002É-°\u008b\u0085ø\u0096:gÿp~ñ*\u0091\u0011áé¿:\u0011¶\u00adY\u0098¼ð´§bm*EAMc\f\u0003ñ\u009b¨Fâî4D®©'\u0092\u00830½Ùn[ \u008c-+Ô<ú\u0013ã,\u008ar¡Q¤\u009dû¢ìT!¸ÅO·`ÜÜ+\u0000+ \u000b(®\u001f\u001bþ4RÿÅ(#3}Ü¦Q.·\u0092e\u0081u¦\u009a\u0096L®ÝqI\u009f\u0086àÝ\u008c\u0094y\"ÆA, ä\u0001\u0004éª¹\rÙNÜ=8f\u00813\u0088êB\u0010zù_©eEJ=©\u0010\u001c\u0090¥\u0018Bnµ&¤H=\u0011¤Ì¤³iþ6í\u0006û\u001d¸\u0002Ì®ß\u0010h\u0098¦\u009a³©øIf>_xõäÅ¹\u0010jN¥\u009e<Þ66öE=6¬\u001cî¸ nÏ1\u0093Õì\u008e2#s\u0089\u000eÎ!XV\u0002\t¿\u0092¿\u009aª%N\u00adTßéE_& ¦±ÜçÏJ\u0003\u0090\u0006Ë\u0089\u0082\u0095ð\u0094\u0092\u00137!ÐßÚ'sÅôre\u0099\u008dg\u0004 Ã[©ÞÓ¤Kw\b |\u009d\u0096ôüß`\u0006\u0005Ã©ü\u0092 û½\u001f¢¨¾\u0085Æ\u0010ÇÓ\u0013áÜòë¢t?G%E6õ\u0017 Ê\u0083g÷3â¨\u0091d\u0099&.£T=ëJ,@\u0082@g#SJ\u0012kÑ¦\u0080³\t0áaÝØ\u001d\u0017í\u0012câ\u008215\u0013\u0001ãÒ\u0012Ó Yå2])q%?¸§\u007fEp\u0093üÇ89øxÞ\u0014\u0091¯4þ\u0092\u0006 tÂ2{îøT Ô\u009fM\u0018fDö\u009båå2Ä)®\u000fÐ\u00166Êíµ°µë\u00181â÷~bV\u0096ÿ4Ç¥\u00859:ëY4\u001d\u0018\u001ft.)¾\u0010·Räo\u001d\u0001\u0093¡\u0007ñ®ý÷Ü 1"
         .length();
      char var14 = 16;
      int var25 = -1;

      label45:
      while (true) {
         String var26 = var15.substring(++var25, var25 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var26.getBytes("ISO-8859-1"));
            String var41 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var41;
                  if ((var25 += var14) >= var17) {
                     b = var18;
                     c = new String[54];
                     short var28 = 24917;
                     long var34 = 3881866362212976620L ^ var20;
                     ĸ = "640331600118153232";
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "#jî£_\u0080ôÓ\u0018p|\u0099ª;ÕL\"å*Îz\u000f\u0081C";
                     int var5 = "#jî£_\u0080ôÓ\u0018p|\u0099ª;ÕL\"å*Îz\u000f\u0081C".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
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
                        long var10004 = ((long)var10[0] & 255L) << 56
                           | ((long)var10[1] & 255L) << 48
                           | ((long)var10[2] & 255L) << 40
                           | ((long)var10[3] & 255L) << 32
                           | ((long)var10[4] & 255L) << 24
                           | ((long)var10[5] & 255L) << 16
                           | ((long)var10[6] & 255L) << 8
                           | (long)var10[7] & 255L;
                        byte var51 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     f = var6;
                     g = new Long[3];
                     short var45 = 30727;
                     long var52 = 8964665064396299921L ^ var20;
                     long var53 = 1265411076973835526L;
                     ӟ = new IPCClient(Long.parseLong("640331600118153232"));
                     я = new RichPresence.Builder();
                     JsonArray var22 = new JsonArray();
                     JsonObject var23 = new JsonObject();
                     short var37 = 17562;
                     long var46 = 525049573502460450L ^ var20;
                     short var10005 = 19692;
                     long var10006 = 1659156667529833024L ^ var20;
                     var10006 = 1263333171745024767L;
                     String var59 = PlayerMessage.$("<enc:7b362c16>");
                     short var64 = 21896;
                     long var10007 = 3292673008966349608L ^ var20;
                     var10007 = 1263333171745024767L;
                     String var65 = PlayerMessage.$("<enc:3f79660e>");
                     var10007 = 1278967904007333444L;
                     var23.addProperty(var59, var65);
                     long var56 = 1263333171745024767L;
                     String var54 = PlayerMessage.$("<enc:2eb3e87c>");
                     short var57 = 17040;
                     long var60 = 3802439202229167107L ^ var20;
                     long var61 = 1263333171745024767L;
                     String var58 = PlayerMessage.$("<enc:23c9da95>");
                     long var62 = 1278967904007333444L;
                     var23.addProperty(var54, var58);
                     long var47 = 1263775392885936950L;
                     var22.add((JsonElement)var23);
                     long var30 = 1265316978792590118L;
                     long var48 = 1261594278687813019L;
                     я.setButtons(var22);
                     long var38 = 1275728483068264473L;
                     IPCClient var39 = ӟ;
                     C_A1E5D1 var49 = new C_A1E5D1();
                     long var55 = 1274884504338164528L;
                     var39.setListener(var49);
                     return;
                  }

                  var14 = var15.charAt(var25);
                  break;
               default:
                  var18[var16++] = var41;
                  if ((var25 += var14) < var17) {
                     var14 = var15.charAt(var25);
                     continue label45;
                  }

                  var15 = "\u0087Åµß\u009a¡Ý\t_^b\u008b\u009e\u0092tl}\u0011Ãh¢½ïÖÀ}\u0084\bwÑ\b^ñ~\u00adI?õoj wò²å\u0002nÃ\u008fêßz§Æ\u0001ÎÛ\u001c~\u008fi<[ñ3Pu*ì\u00ad\u008bßz";
                  var17 = "\u0087Åµß\u009a¡Ý\t_^b\u008b\u009e\u0092tl}\u0011Ãh¢½ïÖÀ}\u0084\bwÑ\b^ñ~\u00adI?õoj wò²å\u0002nÃ\u008fêßz§Æ\u0001ÎÛ\u001c~\u008fi<[ñ3Pu*ì\u00ad\u008bßz"
                     .length();
                  var14 = '(';
                  var25 = -1;
            }

            var26 = var15.substring(++var25, var25 + var14);
            var10001 = 0;
         }
      }
   }

   @Override
   public void onDisable() {
      long var1 = a ^ 34747332813210L;

      Module_17DEAA var5;
      label13: {
         try {
            long var6 = -4159308083649439766L;
            long var9 = -4145179107679269727L;
            ӟ.close();
         } catch (Throwable var4) {
            long var10001 = -4159032965378924287L;
            ILogger var10000 = this.getLogger();
            short var7 = 25899;
            long var10002 = 6353149395321148514L ^ var1;
            var10002 = -4144677465716966132L;
            String var8 = PlayerMessage.$("<enc:12882698>");
            int var10004 = 3 >> 1;
            Object[] var11 = new Object[3 >> 1];
            int var13 = 1;
            var13 = 5 >> 3;
            boolean var10006 = true;
            var11[var13] = var4;
            e<"Z">(var10000, var8, var11, -4159153399803928043L, var1);
            var5 = this;
            break label13;
         }

         var5 = this;
      }

      boolean var10003 = true;
      long var12 = -4158968793005911398L;
      var5.ɸ = -1;
   }

   private void ċ() {
      long var1 = a ^ 12703314270916L;
      long var10002 = -206648681106729029L;
      var10002 = -210644099955907465L;
      var10002 = -208862792529720386L;
      this.A.add(this.Б);
      long var10003 = -206648681106729029L;
      var10003 = -205439039651824562L;
      var10003 = -208862792529720386L;
      this.A.add(this.Я);
      long var10004 = -206648681106729029L;
      var10004 = -205899501522714686L;
      var10004 = -208862792529720386L;
      this.A.add(this.ϝ);
      long var10005 = -206648681106729029L;
      var10005 = -207636507066408881L;
      var10005 = -208862792529720386L;
      this.A.add(this.ѭ);
      long var10006 = -206648681106729029L;
      var10006 = -209155828685252079L;
      var10006 = -208862792529720386L;
      this.A.add(this.ҏ);
      long var10007 = -206648681106729029L;
      var10007 = -208015331221707817L;
      var10007 = -208862792529720386L;
      this.A.add(this.ʯ);
      long var10008 = -206648681106729029L;
      var10008 = -203637738801823180L;
      var10008 = -208862792529720386L;
      this.A.add(this.Զ);
      long var10009 = -206648681106729029L;
      var10009 = -206695128591409499L;
      var10009 = -208862792529720386L;
      this.A.add(this.Ũ);
   }

   private String э() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_17DEAA.a J
      // 003: ldc2_w 97588072918733
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -8568134400611173727
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 3
      // 012: aload 0
      // 013: ldc2_w -8567824032203700894
      // 016: lload 1
      // 017: pop2
      // 018: pop2
      // 019: getfield org/rusherhack/client/impl/Module_17DEAA.ʉ Lorg/rusherhack/core/setting/BooleanSetting;
      // 01c: ldc2_w -8562035281977628741
      // 01f: lload 1
      // 020: pop2
      // 021: pop2
      // 022: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 025: checkcast java/lang/Boolean
      // 028: ldc2_w -8566317111580821469
      // 02b: lload 1
      // 02c: pop2
      // 02d: pop2
      // 02e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 031: aload 3
      // 032: ifnull 08b
      // 035: ifeq 0c2
      // 038: goto 048
      // 03b: ldc2_w -8568455509303068426
      // 03e: lload 1
      // 03f: pop2
      // 040: pop2
      // 041: checkcast java/lang/Throwable
      // 044: invokestatic org/rusherhack/client/impl/Module_17DEAA.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 047: athrow
      // 048: aload 0
      // 049: ldc2_w -8569442755447507656
      // 04c: lload 1
      // 04d: pop2
      // 04e: pop2
      // 04f: getfield org/rusherhack/client/impl/Module_17DEAA.Պ Lorg/rusherhack/core/setting/StringSetting;
      // 052: ldc2_w -8562035281977628741
      // 055: lload 1
      // 056: pop2
      // 057: pop2
      // 058: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 05b: checkcast java/lang/String
      // 05e: aload 3
      // 05f: ifnull 0c1
      // 062: goto 072
      // 065: ldc2_w -8568455509303068426
      // 068: lload 1
      // 069: pop2
      // 06a: pop2
      // 06b: checkcast java/lang/Throwable
      // 06e: invokestatic org/rusherhack/client/impl/Module_17DEAA.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 071: athrow
      // 072: ldc2_w -8567470127607163795
      // 075: lload 1
      // 076: pop2
      // 077: pop2
      // 078: invokevirtual java/lang/String.isEmpty ()Z
      // 07b: goto 08b
      // 07e: ldc2_w -8568455509303068426
      // 081: lload 1
      // 082: pop2
      // 083: pop2
      // 084: checkcast java/lang/Throwable
      // 087: invokestatic org/rusherhack/client/impl/Module_17DEAA.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 08a: athrow
      // 08b: ifne 0c2
      // 08e: aload 0
      // 08f: dup
      // 090: ldc2_w -8569442755447507656
      // 093: lload 1
      // 094: pop2
      // 095: pop2
      // 096: getfield org/rusherhack/client/impl/Module_17DEAA.Պ Lorg/rusherhack/core/setting/StringSetting;
      // 099: ldc2_w -8562035281977628741
      // 09c: lload 1
      // 09d: pop2
      // 09e: pop2
      // 09f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0a2: checkcast java/lang/String
      // 0a5: ldc2_w -8565640547721850746
      // 0a8: lload 1
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: checkcast java/lang/String
      // 0ae: invokevirtual org/rusherhack/client/impl/Module_17DEAA.п (Ljava/lang/String;)Ljava/lang/String;
      // 0b1: goto 0c1
      // 0b4: ldc2_w -8568455509303068426
      // 0b7: lload 1
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: checkcast java/lang/Throwable
      // 0bd: invokestatic org/rusherhack/client/impl/Module_17DEAA.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0c0: athrow
      // 0c1: areturn
      // 0c2: ldc2_w -8564830561987016713
      // 0c5: lload 1
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0cb: aload 3
      // 0cc: ifnull 125
      // 0cf: ldc2_w -8562257799242918206
      // 0d2: lload 1
      // 0d3: pop2
      // 0d4: pop2
      // 0d5: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 0d8: ifnonnull 11c
      // 0db: goto 0eb
      // 0de: ldc2_w -8568455509303068426
      // 0e1: lload 1
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: checkcast java/lang/Throwable
      // 0e7: invokestatic org/rusherhack/client/impl/Module_17DEAA.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ea: athrow
      // 0eb: aload 0
      // 0ec: dup
      // 0ed: ldc2_w -8565840990671790998
      // 0f0: lload 1
      // 0f1: pop2
      // 0f2: pop2
      // 0f3: getfield org/rusherhack/client/impl/Module_17DEAA.Ҩ Lorg/rusherhack/core/setting/StringSetting;
      // 0f6: ldc2_w -8562035281977628741
      // 0f9: lload 1
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0ff: checkcast java/lang/String
      // 102: ldc2_w -8565640547721850746
      // 105: lload 1
      // 106: pop2
      // 107: pop2
      // 108: checkcast java/lang/String
      // 10b: invokevirtual org/rusherhack/client/impl/Module_17DEAA.п (Ljava/lang/String;)Ljava/lang/String;
      // 10e: areturn
      // 10f: ldc2_w -8568455509303068426
      // 112: lload 1
      // 113: pop2
      // 114: pop2
      // 115: checkcast java/lang/Throwable
      // 118: invokestatic org/rusherhack/client/impl/Module_17DEAA.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 11b: athrow
      // 11c: ldc2_w -8564830561987016713
      // 11f: lload 1
      // 120: pop2
      // 121: pop2
      // 122: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 125: ldc2_w -8564443864016891192
      // 128: lload 1
      // 129: pop2
      // 12a: pop2
      // 12b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 12e: ifnull 1bb
      // 131: aload 0
      // 132: aload 3
      // 133: ifnull 198
      // 136: goto 146
      // 139: ldc2_w -8568455509303068426
      // 13c: lload 1
      // 13d: pop2
      // 13e: pop2
      // 13f: checkcast java/lang/Throwable
      // 142: invokestatic org/rusherhack/client/impl/Module_17DEAA.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 145: athrow
      // 146: ldc2_w -8566100814576951859
      // 149: lload 1
      // 14a: pop2
      // 14b: pop2
      // 14c: getfield org/rusherhack/client/impl/Module_17DEAA.ɸ I
      // 14f: bipush -1
      // 150: bipush 1
      // 151: dup
      // 152: pop2
      // 153: if_icmpeq 197
      // 156: goto 166
      // 159: ldc2_w -8568455509303068426
      // 15c: lload 1
      // 15d: pop2
      // 15e: pop2
      // 15f: checkcast java/lang/Throwable
      // 162: invokestatic org/rusherhack/client/impl/Module_17DEAA.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 165: athrow
      // 166: aload 0
      // 167: dup
      // 168: ldc2_w -8564052027562975072
      // 16b: lload 1
      // 16c: pop2
      // 16d: pop2
      // 16e: getfield org/rusherhack/client/impl/Module_17DEAA.ȕ Lorg/rusherhack/core/setting/StringSetting;
      // 171: ldc2_w -8562035281977628741
      // 174: lload 1
      // 175: pop2
      // 176: pop2
      // 177: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 17a: checkcast java/lang/String
      // 17d: ldc2_w -8565640547721850746
      // 180: lload 1
      // 181: pop2
      // 182: pop2
      // 183: checkcast java/lang/String
      // 186: invokevirtual org/rusherhack/client/impl/Module_17DEAA.п (Ljava/lang/String;)Ljava/lang/String;
      // 189: areturn
      // 18a: ldc2_w -8568455509303068426
      // 18d: lload 1
      // 18e: pop2
      // 18f: pop2
      // 190: checkcast java/lang/Throwable
      // 193: invokestatic org/rusherhack/client/impl/Module_17DEAA.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 196: athrow
      // 197: aload 0
      // 198: dup
      // 199: ldc2_w -8562898459404997372
      // 19c: lload 1
      // 19d: pop2
      // 19e: pop2
      // 19f: getfield org/rusherhack/client/impl/Module_17DEAA.ʛ Lorg/rusherhack/core/setting/StringSetting;
      // 1a2: ldc2_w -8562035281977628741
      // 1a5: lload 1
      // 1a6: pop2
      // 1a7: pop2
      // 1a8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1ab: checkcast java/lang/String
      // 1ae: ldc2_w -8565640547721850746
      // 1b1: lload 1
      // 1b2: pop2
      // 1b3: pop2
      // 1b4: checkcast java/lang/String
      // 1b7: invokevirtual org/rusherhack/client/impl/Module_17DEAA.п (Ljava/lang/String;)Ljava/lang/String;
      // 1ba: areturn
      // 1bb: sipush 7406
      // 1be: ldc2_w 7648870687098397417
      // 1c1: lload 1
      // 1c2: lxor
      // 1c3: pop2
      // 1c4: pop
      // 1c5: ldc_w "<enc:5814fe43>"
      // 1c8: ldc2_w -8562360392278740389
      // 1cb: lload 1
      // 1cc: pop2
      // 1cd: pop2
      // 1ce: checkcast java/lang/String
      // 1d1: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1d4: areturn
   }

   private String ƪ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_17DEAA.a J
      // 003: ldc2_w 42999151346831
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 7157804145838903523
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 3
      // 012: aload 0
      // 013: ldc2_w 7159182670230875936
      // 016: lload 1
      // 017: pop2
      // 018: pop2
      // 019: getfield org/rusherhack/client/impl/Module_17DEAA.ʉ Lorg/rusherhack/core/setting/BooleanSetting;
      // 01c: ldc2_w 7165215585554615801
      // 01f: lload 1
      // 020: pop2
      // 021: pop2
      // 022: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 025: checkcast java/lang/Boolean
      // 028: ldc2_w 7159646039963603553
      // 02b: lload 1
      // 02c: pop2
      // 02d: pop2
      // 02e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 031: aload 3
      // 032: ifnull 08b
      // 035: ifeq 0c2
      // 038: goto 048
      // 03b: ldc2_w 7157562064042431156
      // 03e: lload 1
      // 03f: pop2
      // 040: pop2
      // 041: checkcast java/lang/Throwable
      // 044: invokestatic org/rusherhack/client/impl/Module_17DEAA.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 047: athrow
      // 048: aload 0
      // 049: ldc2_w 7163412251169218994
      // 04c: lload 1
      // 04d: pop2
      // 04e: pop2
      // 04f: getfield org/rusherhack/client/impl/Module_17DEAA.ɨ Lorg/rusherhack/core/setting/StringSetting;
      // 052: ldc2_w 7165215585554615801
      // 055: lload 1
      // 056: pop2
      // 057: pop2
      // 058: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 05b: checkcast java/lang/String
      // 05e: aload 3
      // 05f: ifnull 0c1
      // 062: goto 072
      // 065: ldc2_w 7157562064042431156
      // 068: lload 1
      // 069: pop2
      // 06a: pop2
      // 06b: checkcast java/lang/Throwable
      // 06e: invokestatic org/rusherhack/client/impl/Module_17DEAA.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 071: athrow
      // 072: ldc2_w 7158547015779728943
      // 075: lload 1
      // 076: pop2
      // 077: pop2
      // 078: invokevirtual java/lang/String.isEmpty ()Z
      // 07b: goto 08b
      // 07e: ldc2_w 7157562064042431156
      // 081: lload 1
      // 082: pop2
      // 083: pop2
      // 084: checkcast java/lang/Throwable
      // 087: invokestatic org/rusherhack/client/impl/Module_17DEAA.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 08a: athrow
      // 08b: ifne 0c2
      // 08e: aload 0
      // 08f: dup
      // 090: ldc2_w 7163412251169218994
      // 093: lload 1
      // 094: pop2
      // 095: pop2
      // 096: getfield org/rusherhack/client/impl/Module_17DEAA.ɨ Lorg/rusherhack/core/setting/StringSetting;
      // 099: ldc2_w 7165215585554615801
      // 09c: lload 1
      // 09d: pop2
      // 09e: pop2
      // 09f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0a2: checkcast java/lang/String
      // 0a5: ldc2_w 7161502510494300868
      // 0a8: lload 1
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: checkcast java/lang/String
      // 0ae: invokevirtual org/rusherhack/client/impl/Module_17DEAA.п (Ljava/lang/String;)Ljava/lang/String;
      // 0b1: goto 0c1
      // 0b4: ldc2_w 7157562064042431156
      // 0b7: lload 1
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: checkcast java/lang/Throwable
      // 0bd: invokestatic org/rusherhack/client/impl/Module_17DEAA.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0c0: athrow
      // 0c1: areturn
      // 0c2: ldc2_w 7161255715231051189
      // 0c5: lload 1
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0cb: aload 3
      // 0cc: ifnull 125
      // 0cf: ldc2_w 7164875436214795392
      // 0d2: lload 1
      // 0d3: pop2
      // 0d4: pop2
      // 0d5: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 0d8: ifnonnull 11c
      // 0db: goto 0eb
      // 0de: ldc2_w 7157562064042431156
      // 0e1: lload 1
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: checkcast java/lang/Throwable
      // 0e7: invokestatic org/rusherhack/client/impl/Module_17DEAA.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ea: athrow
      // 0eb: aload 0
      // 0ec: dup
      // 0ed: ldc2_w 7162348037179179861
      // 0f0: lload 1
      // 0f1: pop2
      // 0f2: pop2
      // 0f3: getfield org/rusherhack/client/impl/Module_17DEAA.Ȓ Lorg/rusherhack/core/setting/StringSetting;
      // 0f6: ldc2_w 7165215585554615801
      // 0f9: lload 1
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0ff: checkcast java/lang/String
      // 102: ldc2_w 7161502510494300868
      // 105: lload 1
      // 106: pop2
      // 107: pop2
      // 108: checkcast java/lang/String
      // 10b: invokevirtual org/rusherhack/client/impl/Module_17DEAA.п (Ljava/lang/String;)Ljava/lang/String;
      // 10e: areturn
      // 10f: ldc2_w 7157562064042431156
      // 112: lload 1
      // 113: pop2
      // 114: pop2
      // 115: checkcast java/lang/Throwable
      // 118: invokestatic org/rusherhack/client/impl/Module_17DEAA.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 11b: athrow
      // 11c: ldc2_w 7161255715231051189
      // 11f: lload 1
      // 120: pop2
      // 121: pop2
      // 122: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 125: ldc2_w 7162557892760975498
      // 128: lload 1
      // 129: pop2
      // 12a: pop2
      // 12b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 12e: ifnull 1bb
      // 131: aload 0
      // 132: aload 3
      // 133: ifnull 198
      // 136: goto 146
      // 139: ldc2_w 7157562064042431156
      // 13c: lload 1
      // 13d: pop2
      // 13e: pop2
      // 13f: checkcast java/lang/Throwable
      // 142: invokestatic org/rusherhack/client/impl/Module_17DEAA.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 145: athrow
      // 146: ldc2_w 7159992693051570063
      // 149: lload 1
      // 14a: pop2
      // 14b: pop2
      // 14c: getfield org/rusherhack/client/impl/Module_17DEAA.ɸ I
      // 14f: bipush -1
      // 150: bipush 1
      // 151: dup
      // 152: pop2
      // 153: if_icmpeq 197
      // 156: goto 166
      // 159: ldc2_w 7157562064042431156
      // 15c: lload 1
      // 15d: pop2
      // 15e: pop2
      // 15f: checkcast java/lang/Throwable
      // 162: invokestatic org/rusherhack/client/impl/Module_17DEAA.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 165: athrow
      // 166: aload 0
      // 167: dup
      // 168: ldc2_w 7160153894360181814
      // 16b: lload 1
      // 16c: pop2
      // 16d: pop2
      // 16e: getfield org/rusherhack/client/impl/Module_17DEAA.Ȥ Lorg/rusherhack/core/setting/StringSetting;
      // 171: ldc2_w 7165215585554615801
      // 174: lload 1
      // 175: pop2
      // 176: pop2
      // 177: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 17a: checkcast java/lang/String
      // 17d: ldc2_w 7161502510494300868
      // 180: lload 1
      // 181: pop2
      // 182: pop2
      // 183: checkcast java/lang/String
      // 186: invokevirtual org/rusherhack/client/impl/Module_17DEAA.п (Ljava/lang/String;)Ljava/lang/String;
      // 189: areturn
      // 18a: ldc2_w 7157562064042431156
      // 18d: lload 1
      // 18e: pop2
      // 18f: pop2
      // 190: checkcast java/lang/Throwable
      // 193: invokestatic org/rusherhack/client/impl/Module_17DEAA.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 196: athrow
      // 197: aload 0
      // 198: dup
      // 199: ldc2_w 7156435557568240113
      // 19c: lload 1
      // 19d: pop2
      // 19e: pop2
      // 19f: getfield org/rusherhack/client/impl/Module_17DEAA.д Lorg/rusherhack/core/setting/StringSetting;
      // 1a2: ldc2_w 7165215585554615801
      // 1a5: lload 1
      // 1a6: pop2
      // 1a7: pop2
      // 1a8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1ab: checkcast java/lang/String
      // 1ae: ldc2_w 7161502510494300868
      // 1b1: lload 1
      // 1b2: pop2
      // 1b3: pop2
      // 1b4: checkcast java/lang/String
      // 1b7: invokevirtual org/rusherhack/client/impl/Module_17DEAA.п (Ljava/lang/String;)Ljava/lang/String;
      // 1ba: areturn
      // 1bb: sipush 21453
      // 1be: ldc2_w 3105167512013064124
      // 1c1: lload 1
      // 1c2: lxor
      // 1c3: pop2
      // 1c4: pop
      // 1c5: ldc_w "<enc:2c29aa59>"
      // 1c8: ldc2_w 7164696270791383065
      // 1cb: lload 1
      // 1cc: pop2
      // 1cd: pop2
      // 1ce: checkcast java/lang/String
      // 1d1: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1d4: areturn
   }

   @Subscribe
   private void ŋ(EventPacket$Receive var1) {
      long var2 = a ^ 131505181211280L;
      long var10000 = -7112608282514870532L;
      Setting[] var4 = C_0737C0.ʋ();
      Module_17DEAA var5 = this;

      try {
         long var27 = -7100677664560326207L;
         var27 = -7101995066802326554L;
         Boolean var14 = (Boolean)var5.D.getValue();
         var27 = -7114705950096167810L;
         if (!var14) {
            return;
         }
      } catch (Throwable var10) {
         long var10001 = -7112428150755726165L;
         throw a(var10);
      }

      long var30 = -7101855296413054688L;
      class_2596 var11;
      class_2596 var15 = var11 = var1.getPacket();

      label77: {
         label71: {
            label72: {
               try {
                  var16 = var15 instanceof class_5903;
                  if (var4 == null) {
                     break label72;
                  }

                  if (var16) {
                     break label71;
                  }
               } catch (Throwable var9) {
                  var30 = -7112428150755726165L;
                  throw a(var9);
               }

               var30 = -7101855296413054688L;
               var17 = var11 = var1.getPacket();

               try {
                  if (var4 == null) {
                     break label77;
                  }

                  var16 = var17 instanceof class_7439;
               } catch (Throwable var8) {
                  var30 = -7112428150755726165L;
                  throw a(var8);
               }
            }

            if (!var16) {
               return;
            }

            var17 = var11;
            break label77;
         }

         class_5903 var18 = (class_5903)var11;
         var30 = -7098858061078337270L;
         class_2561 var19 = var18.comp_2280();
         var30 = -7099730153431428055L;
         String var20 = var19.getString();
         var30 = -7101413827302537626L;
         String var12;
         String var21 = var12 = ChatUtils.stripFormatting(var20);
         short var37 = 10817;
         long var10002 = 1259948461372850197L ^ var2;
         var10002 = -7101809591390902778L;
         String var38 = PlayerMessage.$("<enc:1b4f245>");
         var10002 = -7099942741135799265L;
         if (var21.startsWith(var38)) {
            try {
               short var52 = 29437;
               long var61 = 3264561843116775604L ^ var2;
               var61 = -7101809591390902778L;
               String var53 = PlayerMessage.$("<enc:286e2387>");
               long var10004 = -7113907366506703294L;
               String var39 = var12.replaceAll(var53, "");
               var10002 = -7114589886584906035L;
               int var40 = Integer.parseInt(var39);
               var10002 = -7115062980227380848L;
               var5.ɸ = var40;
               return;
            } catch (Throwable var6) {
               boolean var10003 = true;
               var10002 = -7115062980227380848L;
               this.ɸ = -1;
               return;
            }
         }

         return;
      }

      class_7439 var13 = (class_7439)var17;
      var10000 = -7098902736646299976L;
      var30 = -7102053922913773249L;
      if (Dimension.END.isLoaded()) {
         var30 = -7099519269951429352L;
         class_2561 var23 = var13.comp_763();
         var30 = -7099730153431428055L;
         String var24 = var23.getString();
         var30 = -7113986969718845598L;
         String var25 = var24.toLowerCase();
         var30 = -7101413827302537626L;
         String var26 = ChatUtils.stripFormatting(var25);

         try {
            short var47 = 23880;
            long var56 = 8394549346665805590L ^ var2;
            var56 = -7101809591390902778L;
            String var48 = PlayerMessage.$("<enc:242b48ef>");
            var56 = -7098098438936010339L;
            if (!var26.contains(var48)) {
               boolean var63 = true;
               var56 = -7115062980227380848L;
               var5.ɸ = -1;
               return;
            }
         } catch (Throwable var7) {
            var30 = -7112428150755726165L;
            throw a(var7);
         }
      } else {
         boolean var64 = true;
         long var60 = -7115062980227380848L;
         this.ɸ = -1;
      }
   }

   @Subscribe(
      stage = Stage.PRE
   )
   private void ƛ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_17DEAA.a J
      // 03: ldc2_w 77619580758038
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -3473188517806965638
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 4
      // 1a: ifnull 8f
      // 1d: dup
      // 1e: ldc2_w -3476100445252629933
      // 21: lload 2
      // 22: pop2
      // 23: pop2
      // 24: getfield org/rusherhack/client/impl/Module_17DEAA.Ǳ Lorg/rusherhack/core/utils/Timer;
      // 27: swap
      // 28: ldc2_w -3463238745696629174
      // 2b: lload 2
      // 2c: pop2
      // 2d: pop2
      // 2e: getfield org/rusherhack/client/impl/Module_17DEAA.ƹ Lorg/rusherhack/core/setting/NumberSetting;
      // 31: ldc2_w -3461416402609577632
      // 34: lload 2
      // 35: pop2
      // 36: pop2
      // 37: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3a: checkcast java/lang/Long
      // 3d: ldc2_w -3462698018902345130
      // 40: lload 2
      // 41: pop2
      // 42: pop2
      // 43: invokevirtual java/lang/Long.longValue ()J
      // 46: l2d
      // 47: ldc2_w -3475422959079606216
      // 4a: lload 2
      // 4b: pop2
      // 4c: pop2
      // 4d: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // 50: ifne 71
      // 53: goto 63
      // 56: ldc2_w -3472938017841070547
      // 59: lload 2
      // 5a: pop2
      // 5b: pop2
      // 5c: checkcast java/lang/Throwable
      // 5f: invokestatic org/rusherhack/client/impl/Module_17DEAA.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 62: athrow
      // 63: return
      // 64: ldc2_w -3472938017841070547
      // 67: lload 2
      // 68: pop2
      // 69: pop2
      // 6a: checkcast java/lang/Throwable
      // 6d: invokestatic org/rusherhack/client/impl/Module_17DEAA.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 70: athrow
      // 71: ldc2_w -3476161684253744402
      // 74: lload 2
      // 75: pop2
      // 76: pop2
      // 77: getstatic org/rusherhack/client/C_C4ACF3.Ò Ljava/util/concurrent/ExecutorService;
      // 7a: aload 1
      // 7b: invokedynamic run (Lorg/rusherhack/client/impl/Module_17DEAA;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/Module_17DEAA.lambda$onUpdate$2 ()V, ()V ]
      // 80: ldc2_w -3462927929793135371
      // 83: lload 2
      // 84: pop2
      // 85: pop2
      // 86: checkcast java/lang/Runnable
      // 89: invokeinterface java/util/concurrent/Executor.execute (Ljava/lang/Runnable;)V 2
      // 8e: aload 1
      // 8f: ldc2_w -3476100445252629933
      // 92: lload 2
      // 93: pop2
      // 94: pop2
      // 95: getfield org/rusherhack/client/impl/Module_17DEAA.Ǳ Lorg/rusherhack/core/utils/Timer;
      // 98: ldc2_w -3473612515678757116
      // 9b: lload 2
      // 9c: pop2
      // 9d: pop2
      // 9e: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // a1: return
   }

   private static Throwable a(Throwable var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 30489;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_17DEAA", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_17DEAA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31655;
      if (g[var3] == null) {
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
         long var5 = f[var3];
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
         Object[] var9 = (Object[])i.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_17DEAA", var14);
         }

         long var15 = ((long)var10[0] & 255L) << 56
            | ((long)var10[1] & 255L) << 48
            | ((long)var10[2] & 255L) << 40
            | ((long)var10[3] & 255L) << 32
            | ((long)var10[4] & 255L) << 24
            | ((long)var10[5] & 255L) << 16
            | ((long)var10[6] & 255L) << 8
            | (long)var10[7] & 255L;
         g[var3] = var15;
      }

      return g[var3];
   }

   private static long d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = d(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_17DEAA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      } else {
         Object var5 = j[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 44;
               case 1 -> 16;
               case 2 -> 5;
               case 3 -> 13;
               case 4 -> 31;
               case 5 -> 45;
               case 6 -> 4;
               case 7 -> 48;
               case 8 -> 25;
               case 9 -> 63;
               case 10 -> 24;
               case 11 -> 1;
               case 12 -> 30;
               case 13 -> 21;
               case 14 -> 46;
               case 15 -> 2;
               case 16 -> 17;
               case 17 -> 55;
               case 18 -> 28;
               case 19 -> 38;
               case 20 -> 56;
               case 21 -> 39;
               case 22 -> 59;
               case 23 -> 22;
               case 24 -> 54;
               case 25 -> 3;
               case 26 -> 49;
               case 27 -> 43;
               case 28 -> 8;
               case 29 -> 47;
               case 30 -> 26;
               case 31 -> 7;
               case 32 -> 27;
               case 33 -> 36;
               case 34 -> 35;
               case 35 -> 20;
               case 36 -> 41;
               case 37 -> 19;
               case 38 -> 23;
               case 39 -> 58;
               case 40 -> 6;
               case 41 -> 40;
               case 42 -> 11;
               case 43 -> 10;
               case 44 -> 61;
               case 45 -> 32;
               case 46 -> 42;
               case 47 -> 18;
               case 48 -> 29;
               case 49 -> 9;
               case 50 -> 62;
               case 51 -> 37;
               case 52 -> 34;
               case 53 -> 57;
               case 54 -> 12;
               case 55 -> 60;
               case 56 -> 50;
               case 57 -> 15;
               case 58 -> 52;
               case 59 -> 51;
               case 60 -> 33;
               case 61 -> 0;
               case 62 -> 14;
               default -> 53;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      j[0] = "B\u007f1<7A\\w+sU][j";
      j[1] = "!TR_H'*[C\u0010))!PGJ";
      j[2] = boolean.class;
      k[2] = "java/lang/Boolean";
      j[3] = "U\u0013QxeZI\tS$\u007fNY\n\u00185{F_\u000fBx~BJ\r\u0018̫";
      j[4] = "8F\u001fJ7\f$\\\u001d\u0016-\u00184_V\u0007)\u00102Z\fJ,\u0014'XVȽ";
      j[5] = "r\u0019\u000emZ\u0012n\u0003\f1@\u0006~\u0000G D\u000ex\u0005\u001dmI\u0017tE\u001c7A\u000bnE\u0006!B\u0002~\u001f\u001aml\u000ep\u000e\u00070A\bs";
      j[6] = "&op#\u001aL&og\u007f\u0016C<$ga\u0016V;U39D\u001c";
      j[7] = "X#0\u0003W<X#'_[3Bh'A[&E\u0019v\u0018\fd";
      j[8] = "D\u001fVm>\bX\u0005T1$\u001cH\u0006\u001f #\u000fNCB&8\tB\u0003Vm\u000e\u0012D\u0001T\"\".N\u0019E*\"\u001a";
      j[9] = "\u0001Ij!\u0010x\u001dSh}\nl\rP#l\r\u007f\u000b\u0015~j\u0016y\u0007Uj!1h\u001aOda\u0005";
      j[10] = "\u001fq4\u001b4b\u0014~%TIz\u0007y,\u001d";
      j[11] = "'\u0007\u0014)|\u001e\u000e>\b3~B\u0014*\u001805S\u00139\u001euhU\b?\u00125|\u001e/.\u000f/r^\u001bp";
      j[12] = "P#f>6wL9db,c\\:/s(kZ?u>%rV\u007ftd-nL\u007fnr.g\\%r>\u0014n^(db\tgL\"`w!";
      j[13] = "\tOV)*\u0018\u0015UTu0\f\u0005V\u001fd4\u0004\u0003SE)9\u001d\u000f\u0013Tq=\u0003\u0012N\u001fi=\u0019\u0011RClv(\u0010X_s\b\f\u0005VTs";
      j[14] = "\u000b0?H\u0011\u000f\u000b0(\u0014\u001d\u0000\u0011{(\n\u001d\u0015\u0016\nySEP";
      j[15] = int.class;
      k[15] = "java/lang/Integer";
      j[16] = "Z8/0\u0000QQ7>\u007flR_5<0@";
      j[17] = "\u001fjZR\u0012\\\u0014eK\u001d\u007fX\u0014y\u007fVME\u0010eOV";
      j[18] = "A.\r\u0014]pJ!\u001c['tY \f\u0014\u0011pN";
      j[19] = "\u001f\f04w|\u0014\u0003!{\u0010~\u0001\b!0+";
      j[20] = "{p-\u0001UCgj/]OWwidLK_ql>\u0001FF},?[NZg,\tGFBAv#CT";
      j[21] = "Y^\u0015[4<Y^\u0002\u000783C\u0015\u0002\u00198&DdTLif";
      j[22] = long.class;
      k[22] = "java/lang/Long";
      j[23] = ";\u0016 m-?;\u001671!0!]7/!%&,grp";
      j[24] = "@\u000456<B@\u0004\"j0MZO\"t0X]>w,c";
      j[25] = ">\t9 0&:\u0014;}2i9\u000f'm559\u000f$mt\u000e\r%\u0017b3\"3\u0012";
      j[26] = "apg\u0012r8emeOpwfvy_w+fvz_6<lkcHq<q1XU{1RmoO}7az";
      j[27] = void.class;
      k[27] = "java/lang/Void";
      j[28] = "\u001f[\u000e\u0001$\u0007\u0003A\f]>\u0013\u0013BGL:\u001b\u0015G\u001d\u00017\u0002\u0019\u0007\u000fJ7\u0006\u0005[\f\u0001;\u001d\u0014\\\u0005Jx?\u001fM\u001cC3";
      j[29] = "bJkQV&~Pi\rL2nS\"\u001cK!h\u0016`\u0010C4dVkQm\u001fb_k\u001aV";
      j[30] = "ae:OL]}\u007f8\u0013VIm|s\u0002QZk9(\u0015WD}9\t\bSM|";
      j[31] = double.class;
      k[31] = "java/lang/Double";
      j[32] = "Xzj $lXz}|(cB1}b(vE@(=q";
      j[33] = "L\r>7RfP\u0017<kHr@\u0014wzOaFQ*|TgJ\u0011>7sgQ\u00167~svW\u000b0wG";
      j[34] = "\u0017\u001e8_w*\t\u0016\"\u0010:0\u0013\u001c;L+:\u0013\u000b`j02\u0018* W-";
      j[35] = "qtWV#\u000emnU\n9\u001a}m\u001e\u001b=\u0012{hDVЈ";
      j[36] = "S[/v%sWF-+'<T]1; `T]2;aw^@+,&wC\u001a21?w\u001ed+(*ADU6-<";
      j[37] = "\u0004UC,`n\u0018OApzz\bL\na}i\u000e\tHmu|\u0002IC,[W\u0004@";
      j[38] = "\u0001S;1\t5ts0>\u0018z\u0015};5\u001c a";
      j[39] = "\u0003]&|\u000b|\u001fG$ \u0011h\u000fDo1\u0015`\tA5|\u0010d\u001cCoΊ";
      j[40] = "\u001f\u0005|\u001aa8\u001b\u0018~Gcw\u0018\u0003bWd+\u0018\u0003aW%<\u0012\u001ex@b<\u000fDC]h1,\u0018tGn7\u001f\u000f5v~0\u0010\u000etF";
      j[41] = "*\u00181\n:\u00006\u00023V \u0014&\u0001xG'\u0007 D%A<\u0001,\u00041\n\r\u001b0\u0007\u0005A<\u0001,\u00041";
      j[42] = "@\u0006\t[Gx\\\u001c\u000b\u0007]lL\u001f@\u0016YdJ\u001a\u001a[\\`_\u0018@Χ";
      j[43] = "fP";
      j[44] = "\u001d(X=\u0019Z\u00012Za\u0003N\u00111\u0011p\u0007F\u00174K=\n_\u001btx\u007f\u0004M\u00136L";
      j[45] = "\u0001dlW\u0006\u0015(]pM\u0004I2I`NOX5Zf\u000b\u0012^.\\jK\u0006\u0015\tMwQ\bU=\u0013";
      j[46] = "H1}Y~`V9g\u0016\u001fwH5hL#";
      j[47] = "/6P\u001cNa\u0006\u000fL\u0006L=\u001c\u001b\\\u0005\u0007,\u001b\bZ@Z*\u0000\u000eV\u0000Na'\u001fK\u001a@!\u0013A";
      j[48] = "{\u0017\u0001&]'g\r\u0003zG3w\u000eHk@ qK\u0015m[&}\u000b\u0001&a'x\t5m[&}\u000b\u0001";
      j[49] = "V^jHI\u0018JDh\u0014S\fZG#\u0005W\u0004\\ByHZ\u001dP\u0002k\u0003Z\u0019L^hHV\u0002]Ya\u0003\u0015 VHx\n^.XXh\u0001T\u001f@";
      j[50] = "RS\u0003daRY\\\u0012+\u001cGKF\u0010h";
      j[51] = "R\u0002x\u0018v^L\nbW>^V\u0000z\u00107E\u0016!a\u00164NY\r]\f([T\nk\u000b";
      j[52] = "Z3%4\u0017CF)'h\rWV*ly\nDPo1\u007f\u0011B\\/%4+CX#'h6SA5+t\u0002";
      j[53] = "6B\u0014=_2=M\u0005r=12D";
      j[54] = "0(>]2s,2<\u0001(g<1w\u0010/t:t7\u001c4o93:\u00124o04w=/r6<0\u0010!r657'9v:";
      j[55] = "Me9r>68E2}/yYK9v+#-";
      j[56] = "P\tN \\xL\u0013L|Fl\\\u0010\u0007mBdZ\u0015] ѱ";
      j[57] = "4\n\u0010y\u000f\u000b(\u0010\u0012%\u0015\u001f8\u0013Y4\u0011\u0017>\u0016\u0003y\u0014\u0013+\u0014Y˼";
      j[58] = "H\rN\u0016z\u001fT\u0017LJ`\u000bD\u0014\u0007[d\u0003B\u0011]\u0016i\u001aNQO]i\u001eR\rL\u0016e\u0005C\nE]&>H\u0018NTm\u000bE\u0013Lug\u000eR\u0013L";
      j[59] = "\u001e>E\u0015\"G\u0002$GI8S\u0012'\fX<[\u0014\"V\u00151B\u0018bQB#F\u0014!\fr\u001e]\u0005%DR3S\u0005%MU\u001dS\u001f-E^\"";
      j[60] = "QrMNDO`_ISF\u0012b\u0010JHZ\u0002eLJHY\u0002$[@U@\u0015c[]\u000fm\by]ASM#\u007fWBE\u0012";
      j[61] = "\u001b\u0010\u0010\t`f\u0005\u0018\nF\u0007g\u0014\u0003\u0007\u001c!a";
      j[62] = "\u000fI^\\S\u0012\u0003A_\u0017\u001a\u001a\u001fI]\\~\u000e\u0003Hr\u0000F\u001c\u0015";
      j[63] = "\b58nE9\u0004=9%\f1\u00185;nh%\u00044\u0010,G;\u000e4!";
      j[64] = "\u000f3\\,=\u001a\u0003;]gt\u0012\u001f3_,\u0010\u0006\u00032~`0\u0010\u000f(";
      j[65] = "YOC\u0005:v]RAX89^I]H?e^I^H~^jcbB#c_NKY";
      j[66] = "3(~?}f3(icqi)ci}q|.\u0012=%&";
      j[67] = ")e^mhi7mD\"%s-g]~4y-p\u0006I>y q\\c4O&v^e%y";
      j[68] = "|yO\fv\u0019wv^C\n\u0000xvX\u000f4\u0010";
      j[69] = "|\u007f ~m*`e\"\"w>pfi3s6vc3~ŋ";
      j[70] = "b'Lb?>bt\u001beD/0)xz.\u001d19_f\")'E\\y9?75Mb:(\\$_c<y1z_==F";
      j[71] = "\u0013F&\u0004>%M\u0007zJ\\d\u001e_ra=t\u0013adV'r\u0015Rs;=#HIaBex\u000e\u0005\u001eZ {\u000b\u0006s\u0004 %\n9";
      j[72] = "(\u001cOT\u0002%,\u0012\rS=%'\rqIR%'\u000b5MZ&$OX\u0014^!+q";
      j[73] = "nY\u0014\u0017\u000fjo\u001cN\u0019fɽTIML\u0014i4Q\u0016\u000fV";
      j[74] = "5\u007f(o3358)dS*89kp?R5</{=1n=owSk,y/t2n(&u\u001d";
      j[75] = "\u0003Q`ht\u001f\u0002\u0014:f\u001dɔ9M8t-\u0016[U{wp";
      j[76] = "=6Z\u001f1fj']OKm0?\u0000\u0013\"a\t1\u0000\u0003&\u0007n%_A\"fk!\u0000\u001bK";
      j[77] = "\u0011t&It8\u00101|G\u001dơ+34V|n\u001br,D-";
      j[78] = "m\u0000>\u001b\b\u001f8Lh\u001bl\nhDx\u001a-\u0014}><\u001d\u0001\nk^f\n\u0007N\u0001T9M\u001e\u0016aLb\u000e\\r";
      j[79] = "\"\u001d$/Xu;]$)`j3\u001e~O_\u007f7\u001cr/\u0005h1X\u0018vZ('\ry=\tt'T\u0018.\u001cq\"[up\u001c/#d";
      j[80] = "dp\r>\u0017\u001fe5W0~Ɓ^nSg\f\u0018?n\u0014f\u0007";
      j[81] = "\u0007fq\t\u0016nP4,T\u001b\u0005ä\ry\u0002G}\\j<\u0011\u0019}\u0007";
      j[82] = "8QR{`Ly\u000bO #(L2y\u0004\u000b(8QR{`Ly\u000bO #";
      j[83] = "\u0005\u0004\f--|\u0000\u0011QtDɒ>R^x<i^\bI~x\u0003";
      j[84] = "(A#&\t\u000f<Z5&y]&]?$.\bx\u000ebHFY*H1(\u001cN,\f";
      j[85] = "v%V\u0007^\u001adt@\u0003&\u0010w2T\\]}7tMX\u001e\u0012|\u007fW\u0002&Dst\u0002QGAw+X8";
      j[86] = "0$ok\u000f*1a5efˌ\nc}t\u0007|:\"efV";
      j[87] = "\u001d3b\u000b\n'J\"e[p8\u001e9!\u00077(wd!QO/\u0016a%\u000e\u0015F\u001d3b\u000b\n'J\"e[p";
      j[88] = "\u0005#;\u0011vx_4=U\u001cbW12\u0000wus-2i#rW1<\tyeQuVVvuB#6\fas\u0006Ii\u0003q`P)3\u0014w$:";
      j[89] = "\u000f=\u001dYCGU*\u001b\u001d)[W\u0013\u0017^D]{>\u000bL)\u0018Z:\bKIBM<L!";
      j[90] = "\u007f\u0019?P\u0014SwD>_\u0010k/E4x\u0017\f>D\"\\\u001ckyC5X\u0007\u000b#T3\u001cmT,D J\r\u000e;Bd \f\u0017\"QgMR\u0017|PX";
      j[91] = "B\u001cU[U\u0010^\u0004A\fi\u0013E\u0007^Qi\u0018\u0004]JB\u0010@_\u001b\u0006=";
      j[92] = "B!0D9\u0002\u0001f8Uo~\u0007z=Qd\u0013{|.ZxA\u0016\".\u0004y~";
      j[93] = "y\u000e\u0007QB.#\u0019\u0001\u0015(/=)\u000fQT?F]\u0017\u0012\u0017''X\u0013MMN";
      j[94] = "sI!\fs<r\f{\u0002\u001aтI\b+U\"26\r>\b{";
      j[95] = "$7wbwZ8/c5KH31@m1O/M'n&K4-}y \u000f^'\">9W>?y}{34w\"v/S,,a4KYdwj`+A?4(\u00041I1+$m-Q%|\u0018";
      j[96] = "vdS\r\u001e*(%\u000fC|k{g/S\u0007l{}\u0006H|)'z[P\u0013*l'\u0000U|qj\u007f\u0013\r\u0011/j!\u00122";
      j[97] = "Fu\t'=]\u0007sI{16ηN\u000b$v\u000e\u000f%J\"6R\u0003";
      j[98] = "'\b\u000e{A/}\u001f\b?+.c(\u0007jM,\u0018[\u001e8\u0014&y^\u001agNO";
      j[99] = "kw`\u0005hpj2:\u000b\u0001ʰQ6j\\9~.3\u007f\u0001`";
      j[100] = "\u007f`\u000fpl\u0014hb\u0015(W2IY\"T\u001c6I\u0007\u0011u3\u0019>h\u0006w)A";
      j[101] = "\u0014\u0006>`\\q\u0015Cdn5\\.\u00123zZ*\u0014\u00134|V";
      j[102] = "\u0014\u00140)\u0017,U\u0012pu\u001bGճ/2-]yBUou\u00195M/";
      j[103] = "e\u007fwWp]e\u007f!Q\u0010Afq,\\|s20q\u000b\u0010Kzu\"K,_ac\";";
      j[104] = "gczL\u000ekbv'\u0015gȘ\\5(\u0019\u001f~<o?\u001f[\u0014";
      j[105] = "?t\u007f\u0000HU>1%\u000e!ї\u00055uY\u0019[z0`\u0004@";
      j[106] = "\u0019[\u0019pL\u0005\u001cND)%˹\"M_5\\\u0011R\\D6Kz";
      j[107] = "<j7MP;b;=\u001d\u0002\u0006c9\"P??>$2\u0014Pt5>h,";
      j[108] = "[;A\\\\]Z~\u001bR5գa'\u0019@\u0005T\u0003?ZCX";
      j[109] = "~}G\u0003\t7$jAGc-,oN\u0012\b:A|\u001a@\u0007)=e\u0014\u000b\u001fW*'\u0011\u001f\u001d+3)Z\u0007ch+zR\u0011\u00032<|\u0016{";
      j[110] = ")\u00076\u0015f\u0011-\tt\u0012Y\u0004&\u0005-\u0014%\u001311!\u0013%\u001f-\u00057o&\u00006\u0013'\u001f7\u001b5\u0004L\u000e%\u001a3U!P%D2j";
      j[111] = "f[\n44\u0002g\u001eP:]\f\\J\u0014om\u00012N\u001b+8e7\\Se9\u000b3S\u00170]";
      j[112] = "6{\u000b|2\u0005$*\u001dxJ)\tW&\u000e\u0001>\u0003]`; \tqi\u0007)q\u001fu";
      j[113] = "0\u001c7mBgn]k# 67\u0005i?K!PZ2 B&\"\u0011fmE:P\u0002s6Xb=\\shY]";
      j[114] = "KO\u0001\rBN\u0015\u001e\u000b]\u0010s\u0012\u0018\u001f*@\u0003\u000eq]\u0011\u0016L\u001b\u0010X\u0015I\u0016r";
      j[115] = "-\n\u0012\\x\u000f,OHR\u0011ӯ\u0017K\u0018\u0005)\u0001hN\rXp";
      j[116] = "Mcl3C@L&6=*Ӱwypj\u0015EM'16[";
      j[117] = "\u0016 ($\u0003u\u0016g)/cn\u001ff}*cu\u000eyhi\u000e+\u000e'iV";
      j[118] = "(\u0003)y\u0006U1C)\u007f>X*\u0000rc>\n:\u0017ms^P-\u0011)\u0019\u0007\u000fm\u0007|xL\\1\u0007%\u0019_I4\u0002*t\u0001Ij\u0003\u0015";
      j[119] = "\u0007\u0007``Pq\u0005\u0003\"ZXbT<$aAn\u0000Soj[48\u0005`a\u000egY\u0000d>T\u000e";
      j[120] = "\r-\u000e5\u000e\u0017SlR{lB\u0000.mv\u0005Q\u0010)6r\u0006FR*Q`WPVR";
      j[121] = "?\u0002d;?t>G>5VՑ\u0005\u001e<'f}g\u0006\u007f$;";
      j[122] = "\u0014{~z\u001c\u0003\bcj- \u0011\u0003}]q\\\u0003\u000fej\u001c\u001f\u0000\u0003y{|E\u0017\u0005=\u0011fZ\u0005\b=xzB\u0011_\u0001";
      j[123] = "MxP!;*[i\r(ZRjE7\u0005\u0017L+e\u0011c\"v\u0016s\u0000>+";
      j[124] = "vq\u0011\u007f]qw4Kq4əL{\npW&/0\u001c.M";
      j[125] = ":nV\u0003$`*mG\u0001\u0019ʾF-^K\"w77OYa\u0010";
      j[126] = "/dH\u0017wDw\"]\u001fp|h4E\u0004$;x]O\u00172\u0013*gN\u00104\u001f\u0016d\u0018\u0010'B.<^\u0005/E\u0016";
      j[127] = "]@h\u001f\u0006_\\\u00052\u0011oЄg\\0\u0003_V\u0005Ds\u0000\u0002";
      j[128] = "_\u001c\u007f\u0017/u\u001e\rv\u0017T*\u001f)a\u00038&\bm?\u0017ot\r\f:\u00130.d";
      j[129] = "n\\\u0016X;to\u0019LVRφT\u001d\u001c\u0001jz+\u0018\t\\3";
      j[130] = "8\u001a>f\u0004\u0005<\u001a4*\u0001whI3\u0016TG9\u0014 h\u0001\r>T0\u0016\f\u000be]`{R\u000b;\\_";
      j[131] = "=1\u000e7l\b=bY0\u0017\u001fn/?;s\rnSXig\u0010;<\u0013b}J\u0003";
      j[132] = "\u0002\u001a\u001b\u0005(KQJ\r\rU\u00192I\f\u0011-_R\u0013\u001b\u0017i5\r\u001c\u000b\u0004?UW\u000b\r@U";
      j[133] = "h@HP{23\u0018\u0019\u0005\u000434\u0007~\u0000o?4\u0007&\u0000ie+BX\u00148,:{";
      j[134] = "Fzt\u000f'BG?.\u0001NѠ|?}\u00036O\u001cej\u0005r%";
      j[135] = ".\u000fUxbk.\u000f\u0003~\u0002|!\u0010\nxU+~MQ\u0014g{y\u0017Pia*;\u0004";
      j[136] = "1gK(\u0005C0\"\u0011&lЃ\u000b&AqTMt#T,\r";
      j[137] = "OWi8*bYF41K#Ni2$/>R,=.00\u0015\u0016<)6<)B=;$c\u0013C:=(_";
      j[138] = "A\bP|vuC\f\u0012Fvv\u0013ID:pp~\n\u0013#veCTB)&7~";
      j[139] = "4\u0018M%\u001cA=IE?\"Y%YC%lE#FK!^C?L\"bHO!IB8_Ie#\u001d7OZ3CG I\u001eY";
      j[140] = "o=\u0011 z\u007f0}\u001fv#\u0012-l\u0005 D+op[} j5m\u0000>D-<l\u001b&$w+j_L%n2y\\!{nlxc";
      j[141] = "ue3/0r+$oaR#q}p}R)i~s/?wi r\u0010";
      j[142] = ";a\u0012\u0003\u0016H:$H\r\u007fȍ\u0001&\u0000\u001c\u001e\u001e1g\u0018\u000eO";
      j[143] = "mG\u001d\u0001\u0006\u000bl\u0002G\u000foӊWWDZ\u001d\b7O\u001f\u0019_";
      j[144] = "\u001cWD\u0003Mx\u001d\u0012\u001e\r$ƽ&\u0012M\u000f\\uFHZ\t\u0018\u001f";
      j[145] = "{RkA\u0006u#\u0014~I\u0001M&\fd@f$&\u0016o/V#9\u0004>\u0015W$?\b\u0002";
      j[146] = "&\u000fK\u001c5\b'J\u0011\u0012\\Ύ\u001c\u001f\u0012G.\u000b|\u0007I\u0004l";
      j[147] = "ut1\u0013*>>bo\t\u001a&hp\u0001\u0011a<om;\u0011f,\u0005~2\u0010{2wac\u001ce]ut1\u0013*>>bo\t\u001a";
      j[148] = "33m\nf`2v7\u0004\u000fK\tt\u007f\u0015n695g\u0007?";
      j[149] = "V z62>J8na\u000e,A&Q9t8A\u001bp9a:,e\u007f=v=L?h;2W\u00130x(d7I'~l\u000e-V5slg1N!$P";
      j[150] = "X{gQ|\u0018Y>=_\u0015ğb:m\b-\u0016\u001d?xUt";
      j[151] = "\u0010=<E-Y\u0011xfKDw*xdY~_Uz`\u001b";
      j[152] = "X7\u001c{\u0015aYrFu|сb7\u0005u\u001a:\u000b+\u001daM";
      j[153] = "W\t\u0001]-\nVL[SDǜmJZQ$\u001f\f\u0010\u0003Cy\u0017";
      j[154] = "*6=\u0002)/+sg\f@Ȩ\u0010*e\u001ep&r2&\u001d-";
      j[155] = "\"?\u0017{v\u0016zy\u0002sq.co\u0004n%j|`\u0011\u0015wDv~\u0014u-Sp:~{&Ut:Dz!Sx\u0006";
      j[156] = "J#SB{4Kf\tL\u0012ˀp?\u000b^\"=\u0012'H]\u007f";
      j[157] = "\u0004k$8_\u001dAxz8\u0004zPr)+@\u0006P\u0002}*_JEn !\u0003\u0000\r\u0002%<Y\u0002\u0002o{<\u0007\u0003=";
      j[158] = "6Y\u007fZe\\lNy\u001e\u000fGuZh^tchOr\"0VdKxBjAb\u000f\u0012\u001br\u00076Zs\u001evXl3";
      j[159] = ")0IR\u0016%(u\u0013\\\u007fĚ\u0013:R]\u001crpqD\u0003\u0006";
      j[160] = ":\u001f\u007f\u0011\u0002q-\u001deI9T\t#Z89d'\u001cyHVs%\u0006!";
      j[161] = "Y\u0018r3Y\u007fX](=0ſc\u0012i<S(\u0000Y\u007fbI";
      j[162] = "PI6\u001f\u0006vQ\fl\u0011oԯj\b<FWx\u0015\r)\u001b\u000e";
      j[163] = ";SfVd[v\u0019f\u001d^Zj]\u0001Z$TaNZ\u00194X\u007fK:C#^;!";
      j[164] = "t\u0010@`:*x\u0019\u001cuH{/\u001a\u0006]w.s\u007fBxt`r\u0011\u000f2t+H";
      j[165] = "MY_\u0007\u0005]\r\u0012K\u0001hB_\u0010N\u0006\u0012Ut\u000eU!\u0015\\Vi\n\\\u0018X\n\u0006AW\u0002\u00022P\b\u0017\b\u0000]\u001b\u0003\rR8";
      j[166] = ",\u0010W\u000fej,\u0010\u0001\t\u0005}#\u000f\b\u000fR*}XPc<\"0\rP\u0013|y:X\u0005";
      j[167] = "\u0013vBSLz\r\u007fJP=çt2I\u0001E{\u0014h^\u0007\u0001";
      j[168] = "<\u000eG\u0001,:=K\u001d\u000fEή\u0006\u0004\\\u000e&meOJP<";
      j[169] = "&c1\u000fwc'&k\u0001\u001eʖ\u001c}oVld}}(Wg";
      j[170] = "!W\u001d3P\u00036U\u0007kk\u0001\"M\u00105\u0010lb\u000b\t1S\u0003)\u0000\u0013kkU&\u000bF8\nP\"T\u001cQ";
      j[171] = "\bo\u0010\u000eSc\t*J\u0000:Ȟ2sH\u0012\njPk\u000b\u0011W";
      j[172] = "Ut@\f[{T1\u001a\u00022ȁoh\u0018\u0010\u0002r\rp[\u0013_";
      j[173] = "\u0003PGk}b\u001fHS<Ap\u0014Vbp=w\u001eLS\rx4\u0018ZA\u007f|4\u0012\u0016D\r;q\u0016L\u0014d'i\u0002\u001b(";
      j[174] = "a\u0012\u0013\u007f!\\6\u0006\u0017sHQk\u000f\u000eVr\u0000<Rv=:\u0006|P\u0018pp\u00067j";
      j[175] = "\u000097|\u0011uA(>|j\u0006}\u0004N:\u001b2F3p{\n;F";
      j[176] = "\u0003NcqfU\u001fVw&ZG\u0014HWk3F\u0005hmr7G\u0005]ioZR\u0017Oc+`S\u0010Io\u0017 F\u0016R0~<^\u0002\u0005\f";
      j[177] = "\rp\f\r{\tCh\u000e\n\u0011\"8S:pMi\rp\f\r{\tCh\u000e\n";
      j[178] = "bwIDn.k|\u0016E\n*n\u007fSSl=OdLSO waHE\n/}~F\u00020.zxJ>";
      j[179] = "nUO\u0018\u0018trM[O$fyS{\u0002May/\u001f\u0014Ie~OE\u0003O!\u0014UZ\u0011B!}IB\u0005\u0015\u001d";
      j[180] = "\u000eNH%W!\u0016\rKx98\u0005\ts|\\.6\u0014NtS'\u0005u\fh\u0002|\u0001\u0014\tl]&h\u0013\u000eh\t-\n\u000bMkTC";
      j[181] = "XM)V\u0012_Y\bsX{ҘbQqJKV\u0000I2I\u0016";
      j[182] = "\u000bgdq4\b\n\">\u007f]Џ1w=*/\u000bQofim";
      j[183] = "hf2\u0010D\u0012i#h\u001e-тR#;\u001cU\u001f2y,\u001a\u0011umv<\tG\u00157a:M-";
      j[184] = "\u001e:g>8FD-azRMF6v/3@ZPaviB_,xx\"Z!iw}mO@ls\"7&";
      j[185] = "\u0002Jr;\rN\u0003\u000f(5dW8@i4\u0007\u0019[\u000b\u007fj\u001d";
      j[186] = "Nl;\u0019\r(O)a\u0017dЎtm)\u0013\n?\u001bo \u001f\b";
      j[187] = "\u0007Fc\u0004r\u0006DQ8\u001b\u0019\u0003\u00116=\u000f\"\n\u001aO=\u000ft\f";
      j[188] = "Lm\u0018*nrM(B$\u0007Ėvv\u0007/\u007f*\u001b(\u0007q~\u0015";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4]);
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     j[var4] = var13;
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
               var12 = D(112646337623246L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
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
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(112646337623246L, 0L);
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
                     j[var4] = var19;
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
               var23 = D(112646337623246L, 0L);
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
         if (var8 != 'n' && var8 != 193 && var8 != 238 && var8 != 224) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Z') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == '$') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'n') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 193) {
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

   private static Object h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = h(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_17DEAA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
