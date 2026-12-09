package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Stack;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_2189;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3545;
import net.minecraft.class_638;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.events.game.C_65EBA6;
import org.rusherhack.client.impl.events.game.C_661859;
import org.rusherhack.client.impl.events.game.C_F85F1A;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_94718C extends ToggleableModule {
   private final NumberSetting<Double> ɯ;
   private static final int ñ;
   private final StringSetting κ;
   private final StringSetting Ќ;
   private final BooleanSetting Φ;
   private final StringSetting ƙ;
   private final StringSetting ʴ;
   private final Timer ƀ;
   private final BooleanSetting Ć;
   private final BooleanSetting տ;
   private static final int Ƶ;
   private static final int Ƈ;
   private final StringSetting Ь;
   private final StringSetting Ý;
   private final StringSetting Ր;
   private long ŧ;
   private class_3545<class_243, Long> ո;
   private static final int Ŏ;
   private final StringSetting ð;
   private static final int î;
   private final BooleanSetting ǐ;
   private final BooleanSetting Η;
   private final Timer ҷ;
   private final HashMap<class_2248, Integer> ß;
   private final Map<class_1309, Integer> Ӝ;
   private final BooleanSetting Ή;
   private final StringSetting ʞ;
   private final HashMap<class_2248, Integer> б;
   private final StringSetting Ӎ;
   private final BooleanSetting ҳ;
   private final BooleanSetting Ղ;
   private final BooleanSetting ж;
   private static final int Ծ = 0;
   private final StringSetting Շ;
   private final BooleanSetting ҍ;
   private final Stack<String> չ;
   private final StringSetting Ȑ;
   private final StringSetting ɭ;
   private static final long a = C_D10D50.a(4987692012068956089L, -9049072776647068353L, MethodHandles.lookup().lookupClass()).a(110739568980307L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final long j;
   private static final Object[] k = new Object[172];
   private static final String[] l = new String[172];

   @Subscribe
   private void Œ(EventLoadWorld var1) {
      long var2 = a ^ 113241056513299L;
      long var10004 = -1764528898948569560L;
      var10004 = -1750945496533669348L;
      this.ƀ.reset();
      long var10003 = -1750852219458725480L;
      var10003 = -1764575937591825357L;
      this.չ.clear();
      long var10002 = -1761901846065610183L;
      this.ո = null;
   }

   public Module_94718C() {
      long var1 = a ^ 29065962982946L;
      int var10034 = 9411;
      long var10035 = 8314451208929470675L ^ var1;
      short var269 = 13648;
      long var10036 = 5423418418134481253L ^ var1;
      var10036 = 7257993072234700127L;
      super("Announcer", "Announces what you are doing in chat", ModuleCategory.CHAT);
      short var276 = 13111;
      long var10037 = 8747894551275667203L ^ var1;
      var10037 = 7246264501100634083L;
      short var285 = 30793;
      long var10038 = 8194533275877389397L ^ var1;
      var10038 = 7244391914198216935L;
      int var292 = 3 ^ 3;
      boolean var10040 = true;
      long var10039 = 7244589133469437876L;
      this.Ć = new BooleanSetting("ClientSide", "Only show the messages to you", Boolean.valueOf((boolean)var292));
      short var270 = 27614;
      var10036 = 720812678487484356L ^ var1;
      var10036 = 7246264501100634083L;
      short var279 = 11704;
      var10037 = 1559971818915258782L ^ var1;
      var10037 = 7244391914198216935L;
      int var288 = 5 >> 2;
      int var295 = 5 >> 2;
      var10038 = 7244589133469437876L;
      this.Η = new BooleanSetting("Others", "Announce other player's actions", Boolean.valueOf((boolean)var288));
      var10034 = (short)13376;
      var10035 = 7664720734088624223L ^ var1;
      var10035 = 7246264501100634083L;
      short var273 = 25166;
      var10036 = 5186422241400041080L ^ var1;
      var10036 = 7244391914198216935L;
      var10037 = 7244936718594627779L;
      Double var282 = 5.0;
      var10038 = 7244936718594627779L;
      Double var290 = 1.0;
      var10039 = 7244936718594627779L;
      NumberSetting var10032 = new NumberSetting<>("Delay", "Delay in seconds between messages", var282, var290, 30.0);
      long var262 = 7246108546187517798L;
      this.ɯ = var10032.incremental(0.5);
      short var10033 = 7010;
      long var263 = 7989981118549841758L ^ var1;
      long var264 = 7246264501100634083L;
      var10034 = 5 >> 2;
      int var283 = 5 >> 2;
      var10035 = 7244589133469437876L;
      this.տ = new BooleanSetting("Walking", Boolean.valueOf((boolean)var10034));
      short var248 = 30997;
      long var256 = 6706616505986594050L ^ var1;
      long var257 = 7244391914198216935L;
      var10033 = 16794;
      long var266 = 9222660883653332367L ^ var1;
      long var267 = 7246264501100634083L;
      StringSetting var10030 = new StringSetting("String", "I just moved [distance] feet!");
      int var10031 = 3 >> 2;
      boolean var259 = true;
      long var249 = 7256015283868902018L;
      this.ʴ = var10030.setNameVisible((boolean)var10031);
      short var242 = 16970;
      long var250 = 7481067159687040628L ^ var1;
      long var251 = 7244391914198216935L;
      int var252 = 4 ^ 5;
      var10034 = 4 ^ 5;
      long var260 = 7244589133469437876L;
      this.ҍ = new BooleanSetting("Break", Boolean.valueOf((boolean)var252));
      short var234 = 25119;
      long var243 = 3417940011099205127L ^ var1;
      long var244 = 7246264501100634083L;
      var242 = 491;
      long var253 = 8365188836300869109L ^ var1;
      long var254 = 7244391914198216935L;
      StringSetting var10028 = new StringSetting("String", "I just broke [number] [block]!");
      int var10029 = 3 & 4;
      boolean var246 = true;
      long var235 = 7256015283868902018L;
      this.ʞ = var10028.setNameVisible((boolean)var10029);
      short var228 = 19050;
      long var236 = 6168871114133505655L ^ var1;
      long var237 = 7246264501100634083L;
      int var238 = 3 >> 1;
      int var255 = 3 >> 1;
      long var247 = 7244589133469437876L;
      this.ҳ = new BooleanSetting("Place", Boolean.valueOf((boolean)var238));
      short var220 = 31691;
      long var229 = 7951917763786356730L ^ var1;
      long var230 = 7244391914198216935L;
      var228 = 11916;
      long var239 = 8961467545528361606L ^ var1;
      long var240 = 7246264501100634083L;
      StringSetting var10026 = new StringSetting("String", "I just placed [number] [block]!");
      int var10027 = 3 >> 2;
      boolean var232 = true;
      long var221 = 7256015283868902018L;
      this.Ь = var10026.setNameVisible((boolean)var10027);
      short var214 = 25130;
      long var222 = 4316009422886317624L ^ var1;
      long var223 = 7244391914198216935L;
      int var224 = 3 & 5;
      int var241 = 3 & 5;
      long var233 = 7244589133469437876L;
      this.Ղ = new BooleanSetting("Pickup", Boolean.valueOf((boolean)var224));
      short var206 = 27097;
      long var215 = 1335812165162837476L ^ var1;
      long var216 = 7246264501100634083L;
      var214 = 21276;
      long var225 = 5234153506073026354L ^ var1;
      long var226 = 7244391914198216935L;
      StringSetting var10024 = new StringSetting("String", "[player] just picked up [number] [item]!");
      int var10025 = 3 ^ 3;
      boolean var218 = true;
      long var207 = 7256015283868902018L;
      this.Շ = var10024.setNameVisible((boolean)var10025);
      short var200 = 14528;
      long var208 = 5465387293263590649L ^ var1;
      long var209 = 7246264501100634083L;
      int var210 = 4 ^ 5;
      int var227 = 4 ^ 5;
      long var219 = 7244589133469437876L;
      this.ж = new BooleanSetting("XP", Boolean.valueOf((boolean)var210));
      short var192 = 31691;
      long var201 = 7951917763786356730L ^ var1;
      long var202 = 7244391914198216935L;
      var200 = 4711;
      long var211 = 5255773999368592991L ^ var1;
      long var212 = 7246264501100634083L;
      StringSetting var10022 = new StringSetting("String", "[player] just got [number] XP!");
      int var10023 = 2 & 5;
      boolean var204 = true;
      long var193 = 7256015283868902018L;
      this.ð = var10022.setNameVisible((boolean)var10023);
      short var185 = 21391;
      long var194 = 5968346025964642201L ^ var1;
      long var195 = 7244391914198216935L;
      int var196 = 5 >> 2;
      int var213 = 5 >> 2;
      long var205 = 7244589133469437876L;
      this.Ή = new BooleanSetting("Eating", Boolean.valueOf((boolean)var196));
      short var177 = 27097;
      long var186 = 1335812165162837476L ^ var1;
      long var187 = 7246264501100634083L;
      var185 = 26403;
      long var197 = 8457331662082386690L ^ var1;
      long var198 = 7244391914198216935L;
      StringSetting var10020 = new StringSetting("String", "[player] just ate a [item]!");
      int var10021 = 3 & 4;
      int var189 = 1;
      long var178 = 7256015283868902018L;
      this.Ý = var10020.setNameVisible((boolean)var10021);
      short var169 = 19744;
      long var179 = 5904086124868534538L ^ var1;
      long var180 = 7246264501100634083L;
      int var181 = 5 >> 2;
      int var199 = 5 >> 2;
      long var190 = 7244589133469437876L;
      this.Φ = new BooleanSetting("Drinking", Boolean.valueOf((boolean)var181));
      short var162 = 31691;
      long var170 = 7951917763786356730L ^ var1;
      long var171 = 7244391914198216935L;
      var169 = 31889;
      long var182 = 7596590289630015640L ^ var1;
      long var183 = 7246264501100634083L;
      StringSetting var10018 = new StringSetting("String", "[player] just drank a [item]!");
      int var10019 = 5 >> 3;
      int var173 = 1;
      long var163 = 7256015283868902018L;
      this.ƙ = var10018.setNameVisible((boolean)var10019);
      short var155 = 4342;
      long var164 = 1337296417655577839L ^ var1;
      long var165 = 7244391914198216935L;
      short var166 = 6560;
      long var174 = 7959544684979049864L ^ var1;
      long var175 = 7246264501100634083L;
      var173 = 2 ^ 3;
      var189 = 2 ^ 3;
      long var184 = 7244589133469437876L;
      this.ǐ = new BooleanSetting("Time", "Announce changes of the game time", Boolean.valueOf((boolean)var173));
      short var147 = 15404;
      long var156 = 336758292423405576L ^ var1;
      long var157 = 7244391914198216935L;
      var155 = 11874;
      long var167 = 1771565935999410753L ^ var1;
      long var168 = 7246264501100634083L;
      StringSetting var10016 = new StringSetting("Day", "It's a nice day outside!");
      int var10017 = 5 >> 3;
      boolean var159 = true;
      long var148 = 7256015283868902018L;
      this.ɭ = var10016.setNameVisible((boolean)var10017);
      short var139 = 5027;
      long var149 = 8138078399652388776L ^ var1;
      long var150 = 7244391914198216935L;
      short var151 = 18398;
      long var160 = 4702651129921440759L ^ var1;
      long var161 = 7246264501100634083L;
      StringSetting var10015 = new StringSetting("Noon", "It is now noon!");
      int var130 = 5 >> 3;
      boolean var152 = true;
      long var140 = 7256015283868902018L;
      this.Ӎ = var10015.setNameVisible((boolean)var130);
      short var131 = 6144;
      long var141 = 1408198299493749808L ^ var1;
      long var142 = 7244391914198216935L;
      var139 = 5813;
      long var153 = 7685075099601099428L ^ var1;
      long var154 = 7246264501100634083L;
      StringSetting var10014 = new StringSetting("Sunset", "The sun is setting!");
      int var121 = 3 >> 2;
      boolean var144 = true;
      long var132 = 7256015283868902018L;
      this.Ȑ = var10014.setNameVisible((boolean)var121);
      short var122 = 32083;
      long var133 = 4234440370522435940L ^ var1;
      long var134 = 7244391914198216935L;
      short var135 = 26571;
      long var145 = 1380701509511097329L ^ var1;
      long var146 = 7246264501100634083L;
      StringSetting var10013 = new StringSetting("Night", "It's getting dark outside!");
      int var114 = 3 >> 2;
      boolean var136 = true;
      long var123 = 7256015283868902018L;
      this.Ќ = var10013.setNameVisible((boolean)var114);
      short var115 = 3053;
      long var124 = 1591372825059969017L ^ var1;
      long var125 = 7244391914198216935L;
      short var126 = 18396;
      long var137 = 6157987812650552315L ^ var1;
      long var138 = 7246264501100634083L;
      StringSetting var10012 = new StringSetting("Midnight", "It is now midnight!");
      int var111 = 3 & 4;
      boolean var127 = true;
      long var116 = 7256015283868902018L;
      this.Ր = var10012.setNameVisible((boolean)var111);
      short var112 = 19360;
      long var117 = 2162701286681020301L ^ var1;
      long var118 = 7244391914198216935L;
      short var119 = 10367;
      long var128 = 8640313109647713399L ^ var1;
      long var129 = 7246264501100634083L;
      StringSetting var10011 = new StringSetting("Sunrise", "The sun is rising!");
      int var110 = 2 & 5;
      boolean var120 = true;
      long var113 = 7256015283868902018L;
      this.κ = var10011.setNameVisible((boolean)var110);
      this.ƀ = new Timer();
      this.ҷ = new Timer();
      long var10008 = 7244211458461512624L;
      this.ŧ = 0L;
      this.չ = new Stack<>();
      long var10005 = 7258970310604685576L;
      this.ո = null;
      LinkedHashMap var10004 = new LinkedHashMap();
      var10005 = 7244138798861264299L;
      this.Ӝ = Collections.synchronizedMap(var10004);
      this.ß = new HashMap<>();
      this.б = new HashMap<>();
      long var10001 = 7244704551683222592L;
      BooleanSetting var10000 = this.տ;
      int var10003 = 2 ^ 3;
      Setting[] var10 = new Setting[2 ^ 3];
      int var28 = 1;
      var28 = 3 ^ 3;
      boolean var62 = true;
      var10005 = 7259420940409031290L;
      var10[var28] = this.ʴ;
      e<"j">(var10000, var10, 7247670416096505953L, var1);
      var10001 = 7256223664115477544L;
      var10000 = this.ҍ;
      var28 = 4 ^ 5;
      Setting[] var12 = new Setting[4 ^ 5];
      int var31 = 1;
      var31 = 3 & 4;
      boolean var64 = true;
      var10005 = 7258239056695063603L;
      var12[var31] = this.ʞ;
      e<"j">(var10000, var12, 7247670416096505953L, var1);
      var10001 = 7244784071427929381L;
      var10000 = this.ҳ;
      var31 = 3 & 5;
      Setting[] var14 = new Setting[3 & 5];
      int var34 = 1;
      var34 = 3 >> 2;
      boolean var66 = true;
      var10005 = 7241835557912744950L;
      var14[var34] = this.Ь;
      e<"j">(var10000, var14, 7247670416096505953L, var1);
      var10001 = 7258903000788820545L;
      var10000 = this.Ղ;
      var34 = 3 & 5;
      Setting[] var16 = new Setting[3 & 5];
      int var37 = 1;
      var37 = 3 >> 2;
      boolean var68 = true;
      var10005 = 7244496264235451681L;
      var16[var37] = this.Շ;
      e<"j">(var10000, var16, 7247670416096505953L, var1);
      var10001 = 7242200413474056159L;
      var10000 = this.ж;
      var37 = 3 & 5;
      Setting[] var18 = new Setting[3 & 5];
      int var40 = 1;
      var40 = 3 & 4;
      boolean var70 = true;
      var10005 = 7242113748906306737L;
      var18[var40] = this.ð;
      e<"j">(var10000, var18, 7247670416096505953L, var1);
      var10001 = 7243078711452763871L;
      var10000 = this.Ή;
      var40 = 3 & 5;
      Setting[] var20 = new Setting[3 & 5];
      int var43 = 1;
      var43 = 5 >> 3;
      boolean var72 = true;
      var10005 = 7247597011492096936L;
      var20[var43] = this.Ý;
      e<"j">(var10000, var20, 7247670416096505953L, var1);
      var10001 = 7245752267967467548L;
      var10000 = this.Φ;
      var43 = 5 >> 2;
      Setting[] var22 = new Setting[5 >> 2];
      int var46 = 1;
      var46 = 2 & 5;
      boolean var74 = true;
      var10005 = 7259574017154118567L;
      var22[var46] = this.ƙ;
      e<"j">(var10000, var22, 7247670416096505953L, var1);
      var10001 = 7259723051771547913L;
      var10000 = this.ǐ;
      int var24 = d<"l">(3174, 3574048470255940268L ^ var1);
      int var48 = 1;
      Setting[] var25 = new Setting[var24];
      var48 = (boolean)1;
      var48 = 3 & 4;
      boolean var76 = true;
      var10005 = 7244328688290182736L;
      var25[var48] = this.ɭ;
      var48 = 4 ^ 5;
      int var78 = 4 ^ 5;
      var10005 = 7246163470470677830L;
      var25[var48] = this.Ӎ;
      boolean var80 = true;
      var10005 = 7242523587222578559L;
      var25[2] = this.Ȑ;
      boolean var82 = true;
      var10005 = 7243573365695314951L;
      var25[3] = this.Ќ;
      boolean var84 = true;
      var10005 = 7258316711633581233L;
      var25[4] = this.Ր;
      boolean var86 = true;
      var10005 = 7256113564422198014L;
      var25[5] = this.κ;
      e<"j">(var10000, var25, 7247670416096505953L, var1);
      int var26 = d<"l">(24294, 6687906142047428641L ^ var1);
      int var52 = 1;
      Setting[] var27 = new Setting[var26];
      var52 = (boolean)1;
      var52 = 2 & 5;
      boolean var88 = true;
      var10005 = 7245954693911206689L;
      var27[var52] = this.Ć;
      var52 = 3 >> 1;
      int var90 = 3 >> 1;
      var10005 = 7255705846888384948L;
      var27[var52] = this.Η;
      boolean var92 = true;
      var10005 = 7258809238143014583L;
      var27[2] = this.ɯ;
      boolean var94 = true;
      var10005 = 7244704551683222592L;
      var27[3] = this.տ;
      boolean var96 = true;
      var10005 = 7256223664115477544L;
      var27[4] = this.ҍ;
      boolean var98 = true;
      var10005 = 7244784071427929381L;
      var27[5] = this.ҳ;
      var52 = d<"l">(983, 78023910243712279L ^ var1);
      boolean var100 = true;
      var10005 = 7258903000788820545L;
      var27[var52] = this.Ղ;
      var52 = d<"l">(30089, 2916147411997084488L ^ var1);
      boolean var102 = true;
      var10005 = 7242200413474056159L;
      var27[var52] = this.ж;
      var52 = d<"l">(2571, 5712401322978882765L ^ var1);
      boolean var104 = true;
      var10005 = 7243078711452763871L;
      var27[var52] = this.Ή;
      var52 = d<"l">(14556, 6620464668968715796L ^ var1);
      boolean var106 = true;
      var10005 = 7245752267967467548L;
      var27[var52] = this.Φ;
      var52 = d<"l">(4211, 2593150817398894263L ^ var1);
      boolean var108 = true;
      var10005 = 7259723051771547913L;
      var27[var52] = this.ǐ;
      e<"j">(this, var27, 7242635994896724346L, var1);
   }

   @Subscribe
   private void X(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_94718C.a J
      // 003: ldc2_w 88397433022506
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 4805552834610635411
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/ȩ.i ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w 4794430268774597079
      // 01b: lload 2
      // 01c: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w 4795657342324566171
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w 4792552804757796728
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: aload 4
      // 038: ifnonnull 077
      // 03b: ifeq 07a
      // 03e: goto 04b
      // 041: ldc2_w 4793004755286715402
      // 044: lload 2
      // 045: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: aload 1
      // 04c: ldc2_w 4806616077900891209
      // 04f: lload 2
      // 050: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: ldc2_w 4795657342324566171
      // 058: lload 2
      // 059: pop2
      // 05a: pop2
      // 05b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 05e: checkcast java/lang/Boolean
      // 061: ldc2_w 4792552804757796728
      // 064: lload 2
      // 065: pop2
      // 066: pop2
      // 067: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 06a: goto 077
      // 06d: ldc2_w 4793004755286715402
      // 070: lload 2
      // 071: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: ifne 07b
      // 07a: return
      // 07b: aload 0
      // 07c: ldc2_w 4795235571763193504
      // 07f: lload 2
      // 080: pop2
      // 081: pop2
      // 082: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 085: dup
      // 086: astore 5
      // 088: aload 4
      // 08a: ifnonnull 0af
      // 08d: instanceof net/minecraft/class_2775
      // 090: ifeq 407
      // 093: goto 0a0
      // 096: ldc2_w 4793004755286715402
      // 099: lload 2
      // 09a: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: athrow
      // 0a0: aload 5
      // 0a2: goto 0af
      // 0a5: ldc2_w 4793004755286715402
      // 0a8: lload 2
      // 0a9: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: checkcast net/minecraft/class_2775
      // 0b2: astore 0
      // 0b3: ldc2_w 4808021757013324354
      // 0b6: lload 2
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0bc: ldc2_w 4795363925371773230
      // 0bf: lload 2
      // 0c0: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: aload 0
      // 0c6: ldc2_w 4806890705375112776
      // 0c9: lload 2
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: invokevirtual net/minecraft/class_2775.method_11912 ()I
      // 0cf: ldc2_w 4805475260678922494
      // 0d2: lload 2
      // 0d3: invokedynamic j (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: dup
      // 0d9: astore 5
      // 0db: instanceof net/minecraft/class_1657
      // 0de: aload 4
      // 0e0: ifnonnull 11d
      // 0e3: ifeq 173
      // 0e6: goto 0f3
      // 0e9: ldc2_w 4793004755286715402
      // 0ec: lload 2
      // 0ed: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: aload 5
      // 0f5: ldc2_w 4808021757013324354
      // 0f8: lload 2
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0fe: ldc2_w 4807223612396110072
      // 101: lload 2
      // 102: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: ldc2_w 4793406859984386478
      // 10a: lload 2
      // 10b: invokedynamic j (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: goto 11d
      // 113: ldc2_w 4793004755286715402
      // 116: lload 2
      // 117: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: athrow
      // 11d: aload 4
      // 11f: ifnonnull 1a3
      // 122: ifne 174
      // 125: goto 132
      // 128: ldc2_w 4793004755286715402
      // 12b: lload 2
      // 12c: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: athrow
      // 132: aload 1
      // 133: ldc2_w 4807935704296320956
      // 136: lload 2
      // 137: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: ldc2_w 4795657342324566171
      // 13f: lload 2
      // 140: pop2
      // 141: pop2
      // 142: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 145: checkcast java/lang/Boolean
      // 148: ldc2_w 4792552804757796728
      // 14b: lload 2
      // 14c: pop2
      // 14d: pop2
      // 14e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 151: aload 4
      // 153: ifnonnull 1a3
      // 156: goto 163
      // 159: ldc2_w 4793004755286715402
      // 15c: lload 2
      // 15d: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: athrow
      // 163: ifne 174
      // 166: goto 173
      // 169: ldc2_w 4793004755286715402
      // 16c: lload 2
      // 16d: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: athrow
      // 173: return
      // 174: aload 5
      // 176: aload 4
      // 178: ifnonnull 1c5
      // 17b: ldc2_w 4808021757013324354
      // 17e: lload 2
      // 17f: pop2
      // 180: pop2
      // 181: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 184: ldc2_w 4807223612396110072
      // 187: lload 2
      // 188: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: ldc2_w 4793406859984386478
      // 190: lload 2
      // 191: invokedynamic j (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: goto 1a3
      // 199: ldc2_w 4793004755286715402
      // 19c: lload 2
      // 19d: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: athrow
      // 1a3: ifeq 1c3
      // 1a6: ldc_w "3"
      // 1a9: ldc2_w 4792122587708724975
      // 1ac: lload 2
      // 1ad: pop2
      // 1ae: pop2
      // 1af: checkcast java/lang/String
      // 1b2: pop
      // 1b3: ldc_w "I"
      // 1b6: goto 1d9
      // 1b9: ldc2_w 4793004755286715402
      // 1bc: lload 2
      // 1bd: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: athrow
      // 1c3: aload 5
      // 1c5: ldc2_w 4793735045150435550
      // 1c8: lload 2
      // 1c9: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: ldc2_w 4807032309640989378
      // 1d1: lload 2
      // 1d2: pop2
      // 1d3: pop2
      // 1d4: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 1d9: astore 6
      // 1db: ldc2_w 4808021757013324354
      // 1de: lload 2
      // 1df: pop2
      // 1e0: pop2
      // 1e1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1e4: ldc2_w 4795363925371773230
      // 1e7: lload 2
      // 1e8: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: aload 0
      // 1ee: ldc2_w 4794577941075308781
      // 1f1: lload 2
      // 1f2: pop2
      // 1f3: pop2
      // 1f4: invokevirtual net/minecraft/class_2775.method_11915 ()I
      // 1f7: ldc2_w 4805475260678922494
      // 1fa: lload 2
      // 1fb: invokedynamic j (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: dup
      // 201: astore 0
      // 202: instanceof net/minecraft/class_1303
      // 205: aload 4
      // 207: ifnonnull 2ce
      // 20a: ifeq 2ca
      // 20d: goto 21a
      // 210: ldc2_w 4793004755286715402
      // 213: lload 2
      // 214: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219: athrow
      // 21a: aload 1
      // 21b: ldc2_w 4794430268774597079
      // 21e: lload 2
      // 21f: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: ldc2_w 4795657342324566171
      // 227: lload 2
      // 228: pop2
      // 229: pop2
      // 22a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 22d: checkcast java/lang/Boolean
      // 230: ldc2_w 4792552804757796728
      // 233: lload 2
      // 234: pop2
      // 235: pop2
      // 236: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 239: aload 4
      // 23b: ifnonnull 2ce
      // 23e: goto 24b
      // 241: ldc2_w 4793004755286715402
      // 244: lload 2
      // 245: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: athrow
      // 24b: ifeq 2ca
      // 24e: goto 25b
      // 251: ldc2_w 4793004755286715402
      // 254: lload 2
      // 255: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: athrow
      // 25b: aload 1
      // 25c: ldc2_w 4807343100945684967
      // 25f: lload 2
      // 260: invokedynamic O (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: aload 5
      // 267: checkcast net/minecraft/class_1309
      // 26a: aload 1
      // 26b: ldc2_w 4807343100945684967
      // 26e: lload 2
      // 26f: invokedynamic O (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 274: aload 5
      // 276: bipush 2
      // 277: bipush 5
      // 278: iand
      // 279: bipush 1
      // 27a: dup
      // 27b: pop2
      // 27c: ldc2_w 4795507516664116267
      // 27f: lload 2
      // 280: pop2
      // 281: pop2
      // 282: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 285: ldc2_w 4806341416640174941
      // 288: lload 2
      // 289: pop2
      // 28a: pop2
      // 28b: invokeinterface java/util/Map.getOrDefault (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 290: checkcast java/lang/Integer
      // 293: ldc2_w 4806606786160731825
      // 296: lload 2
      // 297: pop2
      // 298: pop2
      // 299: invokevirtual java/lang/Integer.intValue ()I
      // 29c: aload 0
      // 29d: checkcast net/minecraft/class_1303
      // 2a0: ldc2_w 4793157514549526632
      // 2a3: lload 2
      // 2a4: invokedynamic j (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a9: iadd
      // 2aa: ldc2_w 4795507516664116267
      // 2ad: lload 2
      // 2ae: pop2
      // 2af: pop2
      // 2b0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2b3: ldc2_w 4808590149710293087
      // 2b6: lload 2
      // 2b7: pop2
      // 2b8: pop2
      // 2b9: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 2be: pop
      // 2bf: return
      // 2c0: ldc2_w 4793004755286715402
      // 2c3: lload 2
      // 2c4: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c9: athrow
      // 2ca: aload 0
      // 2cb: instanceof net/minecraft/class_1542
      // 2ce: aload 4
      // 2d0: ifnonnull 321
      // 2d3: ifeq 407
      // 2d6: goto 2e3
      // 2d9: ldc2_w 4793004755286715402
      // 2dc: lload 2
      // 2dd: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e2: athrow
      // 2e3: aload 1
      // 2e4: aload 4
      // 2e6: ifnonnull 325
      // 2e9: goto 2f6
      // 2ec: ldc2_w 4793004755286715402
      // 2ef: lload 2
      // 2f0: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: athrow
      // 2f6: ldc2_w 4806616077900891209
      // 2f9: lload 2
      // 2fa: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ff: ldc2_w 4795657342324566171
      // 302: lload 2
      // 303: pop2
      // 304: pop2
      // 305: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 308: checkcast java/lang/Boolean
      // 30b: ldc2_w 4792552804757796728
      // 30e: lload 2
      // 30f: pop2
      // 310: pop2
      // 311: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 314: goto 321
      // 317: ldc2_w 4793004755286715402
      // 31a: lload 2
      // 31b: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 320: athrow
      // 321: ifeq 407
      // 324: aload 1
      // 325: dup
      // 326: ldc2_w 4792345618466480937
      // 329: lload 2
      // 32a: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/StringSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32f: ldc2_w 4795657342324566171
      // 332: lload 2
      // 333: pop2
      // 334: pop2
      // 335: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 338: checkcast java/lang/String
      // 33b: sipush 1052
      // 33e: ldc2_w 2620550529037495847
      // 341: lload 2
      // 342: lxor
      // 343: pop2
      // 344: pop
      // 345: ldc_w "[player]"
      // 348: ldc2_w 4793990686466537963
      // 34b: lload 2
      // 34c: pop2
      // 34d: pop2
      // 34e: checkcast java/lang/String
      // 351: pop
      // 352: ldc_w "[player]"
      // 355: aload 6
      // 357: ldc2_w 4793223689506633509
      // 35a: lload 2
      // 35b: pop2
      // 35c: pop2
      // 35d: checkcast java/lang/CharSequence
      // 360: checkcast java/lang/CharSequence
      // 363: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 366: sipush 6749
      // 369: ldc2_w 5045519754012717173
      // 36c: lload 2
      // 36d: lxor
      // 36e: pop2
      // 36f: pop
      // 370: ldc_w "[number]"
      // 373: ldc2_w 4792122587708724975
      // 376: lload 2
      // 377: pop2
      // 378: pop2
      // 379: checkcast java/lang/String
      // 37c: pop
      // 37d: ldc_w "[number]"
      // 380: aload 0
      // 381: checkcast net/minecraft/class_1542
      // 384: ldc2_w 4808554683647055108
      // 387: lload 2
      // 388: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38d: ldc2_w 4795136928113796646
      // 390: lload 2
      // 391: invokedynamic j (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 396: ldc2_w 4795754455954754827
      // 399: lload 2
      // 39a: pop2
      // 39b: pop2
      // 39c: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 39f: ldc2_w 4793223689506633509
      // 3a2: lload 2
      // 3a3: pop2
      // 3a4: pop2
      // 3a5: checkcast java/lang/CharSequence
      // 3a8: checkcast java/lang/CharSequence
      // 3ab: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 3ae: sipush 429
      // 3b1: ldc2_w 3139313160064461722
      // 3b4: lload 2
      // 3b5: lxor
      // 3b6: pop2
      // 3b7: pop
      // 3b8: ldc_w "[item]"
      // 3bb: ldc2_w 4793990686466537963
      // 3be: lload 2
      // 3bf: pop2
      // 3c0: pop2
      // 3c1: checkcast java/lang/String
      // 3c4: pop
      // 3c5: ldc_w "[item]"
      // 3c8: aload 0
      // 3c9: checkcast net/minecraft/class_1542
      // 3cc: ldc2_w 4808554683647055108
      // 3cf: lload 2
      // 3d0: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d5: ldc2_w 4792035282707197261
      // 3d8: lload 2
      // 3d9: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3de: ldc2_w 4807032309640989378
      // 3e1: lload 2
      // 3e2: pop2
      // 3e3: pop2
      // 3e4: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 3e9: ldc2_w 4793223689506633509
      // 3ec: lload 2
      // 3ed: pop2
      // 3ee: pop2
      // 3ef: checkcast java/lang/CharSequence
      // 3f2: checkcast java/lang/CharSequence
      // 3f5: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 3f8: bipush 3
      // 3f9: bipush 1
      // 3fa: ishr
      // 3fb: dup
      // 3fc: dup
      // 3fd: pop2
      // 3fe: ldc2_w 4805531395514398036
      // 401: lload 2
      // 402: invokedynamic j (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 407: return
   }

   @Subscribe
   private void ɂ(C_F85F1A param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_94718C.a J
      // 003: ldc2_w 47175650494119
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6035463047778317282
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/ȩ.i ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w -6052374734445490598
      // 01b: lload 2
      // 01c: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w -6052588913224841706
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w -6048356427085899275
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: aload 4
      // 038: ifnonnull 077
      // 03b: ifne 07b
      // 03e: goto 04b
      // 041: ldc2_w -6050209050704706937
      // 044: lload 2
      // 045: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: aload 1
      // 04c: ldc2_w -6049700147155478375
      // 04f: lload 2
      // 050: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: ldc2_w -6052588913224841706
      // 058: lload 2
      // 059: pop2
      // 05a: pop2
      // 05b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 05e: checkcast java/lang/Boolean
      // 061: ldc2_w -6048356427085899275
      // 064: lload 2
      // 065: pop2
      // 066: pop2
      // 067: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 06a: goto 077
      // 06d: ldc2_w -6050209050704706937
      // 070: lload 2
      // 071: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: ifne 07b
      // 07a: return
      // 07b: aload 0
      // 07c: ldc2_w -6035377503987879819
      // 07f: lload 2
      // 080: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_1309; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: dup
      // 086: astore 5
      // 088: ldc2_w -6037923220762714929
      // 08b: lload 2
      // 08c: pop2
      // 08d: pop2
      // 08e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 091: ldc2_w -6036007788201218443
      // 094: lload 2
      // 095: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: ldc2_w -6052186309504159751
      // 09d: lload 2
      // 09e: invokedynamic j (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: aload 4
      // 0a5: ifnonnull 129
      // 0a8: ifne 0fa
      // 0ab: goto 0b8
      // 0ae: ldc2_w -6050209050704706937
      // 0b1: lload 2
      // 0b2: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: athrow
      // 0b8: aload 1
      // 0b9: ldc2_w -6038128018935512783
      // 0bc: lload 2
      // 0bd: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ldc2_w -6052588913224841706
      // 0c5: lload 2
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0cb: checkcast java/lang/Boolean
      // 0ce: ldc2_w -6048356427085899275
      // 0d1: lload 2
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0d7: aload 4
      // 0d9: ifnonnull 129
      // 0dc: goto 0e9
      // 0df: ldc2_w -6050209050704706937
      // 0e2: lload 2
      // 0e3: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: athrow
      // 0e9: ifne 0fa
      // 0ec: goto 0f9
      // 0ef: ldc2_w -6050209050704706937
      // 0f2: lload 2
      // 0f3: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: athrow
      // 0f9: return
      // 0fa: aload 5
      // 0fc: aload 4
      // 0fe: ifnonnull 14b
      // 101: ldc2_w -6037923220762714929
      // 104: lload 2
      // 105: pop2
      // 106: pop2
      // 107: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 10a: ldc2_w -6036007788201218443
      // 10d: lload 2
      // 10e: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: ldc2_w -6052186309504159751
      // 116: lload 2
      // 117: invokedynamic j (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: goto 129
      // 11f: ldc2_w -6050209050704706937
      // 122: lload 2
      // 123: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: athrow
      // 129: ifeq 149
      // 12c: ldc_w "3"
      // 12f: ldc2_w -6049336397587089310
      // 132: lload 2
      // 133: pop2
      // 134: pop2
      // 135: checkcast java/lang/String
      // 138: pop
      // 139: ldc_w "I"
      // 13c: goto 15f
      // 13f: ldc2_w -6050209050704706937
      // 142: lload 2
      // 143: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: athrow
      // 149: aload 5
      // 14b: ldc2_w -6051805017824194812
      // 14e: lload 2
      // 14f: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: ldc2_w -6036097933546232753
      // 157: lload 2
      // 158: pop2
      // 159: pop2
      // 15a: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 15f: astore 6
      // 161: aload 0
      // 162: ldc2_w -6047977194906899404
      // 165: lload 2
      // 166: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: astore 0
      // 16c: ldc2_w -6051945879007835231
      // 16f: lload 2
      // 170: invokedynamic ý (JJ)[I bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: aload 0
      // 176: ldc2_w -6052541363870409404
      // 179: lload 2
      // 17a: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_1839; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: ldc2_w -6036292489268341657
      // 182: lload 2
      // 183: pop2
      // 184: pop2
      // 185: invokevirtual java/lang/Enum.ordinal ()I
      // 188: iaload
      // 189: lookupswitch 456 2 1 27 2 248
      // 1a4: aload 1
      // 1a5: goto 1b2
      // 1a8: ldc2_w -6050209050704706937
      // 1ab: lload 2
      // 1ac: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: athrow
      // 1b2: bipush 0
      // 1b3: ifne 27e
      // 1b6: ldc2_w -6052374734445490598
      // 1b9: lload 2
      // 1ba: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: ldc2_w -6052588913224841706
      // 1c2: lload 2
      // 1c3: pop2
      // 1c4: pop2
      // 1c5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1c8: checkcast java/lang/Boolean
      // 1cb: ldc2_w -6048356427085899275
      // 1ce: lload 2
      // 1cf: pop2
      // 1d0: pop2
      // 1d1: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1d4: ifeq 351
      // 1d7: goto 1e4
      // 1da: ldc2_w -6050209050704706937
      // 1dd: lload 2
      // 1de: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: athrow
      // 1e4: aload 1
      // 1e5: dup
      // 1e6: ldc2_w -6047890518897163475
      // 1e9: lload 2
      // 1ea: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/StringSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: ldc2_w -6052588913224841706
      // 1f2: lload 2
      // 1f3: pop2
      // 1f4: pop2
      // 1f5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1f8: checkcast java/lang/String
      // 1fb: sipush 25012
      // 1fe: ldc2_w 1408170146617943322
      // 201: lload 2
      // 202: lxor
      // 203: pop2
      // 204: pop
      // 205: ldc_w "[player]"
      // 208: ldc2_w -6049786052239583386
      // 20b: lload 2
      // 20c: pop2
      // 20d: pop2
      // 20e: checkcast java/lang/String
      // 211: pop
      // 212: ldc_w "[player]"
      // 215: aload 6
      // 217: ldc2_w -6050153929017370200
      // 21a: lload 2
      // 21b: pop2
      // 21c: pop2
      // 21d: checkcast java/lang/CharSequence
      // 220: checkcast java/lang/CharSequence
      // 223: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 226: sipush 13126
      // 229: ldc2_w 572172925139204076
      // 22c: lload 2
      // 22d: lxor
      // 22e: pop2
      // 22f: pop
      // 230: ldc_w "[item]"
      // 233: ldc2_w -6049336397587089310
      // 236: lload 2
      // 237: pop2
      // 238: pop2
      // 239: checkcast java/lang/String
      // 23c: pop
      // 23d: ldc_w "[item]"
      // 240: aload 0
      // 241: ldc2_w -6048967407691807808
      // 244: lload 2
      // 245: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: ldc2_w -6036097933546232753
      // 24d: lload 2
      // 24e: pop2
      // 24f: pop2
      // 250: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 255: ldc2_w -6050153929017370200
      // 258: lload 2
      // 259: pop2
      // 25a: pop2
      // 25b: checkcast java/lang/CharSequence
      // 25e: checkcast java/lang/CharSequence
      // 261: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 264: bipush 3
      // 265: bipush 5
      // 266: iand
      // 267: dup
      // 268: dup
      // 269: pop2
      // 26a: ldc2_w -6035430613012145191
      // 26d: lload 2
      // 26e: invokedynamic j (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 273: return
      // 274: ldc2_w -6050209050704706937
      // 277: lload 2
      // 278: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27d: athrow
      // 27e: goto 1b2
      // 281: aload 1
      // 282: aload 4
      // 284: ifnonnull 2c3
      // 287: ldc2_w -6049700147155478375
      // 28a: lload 2
      // 28b: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: ldc2_w -6052588913224841706
      // 293: lload 2
      // 294: pop2
      // 295: pop2
      // 296: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 299: checkcast java/lang/Boolean
      // 29c: ldc2_w -6048356427085899275
      // 29f: lload 2
      // 2a0: pop2
      // 2a1: pop2
      // 2a2: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 2a5: ifeq 351
      // 2a8: goto 2b5
      // 2ab: ldc2_w -6050209050704706937
      // 2ae: lload 2
      // 2af: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: athrow
      // 2b5: aload 1
      // 2b6: goto 2c3
      // 2b9: ldc2_w -6050209050704706937
      // 2bc: lload 2
      // 2bd: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c2: athrow
      // 2c3: dup
      // 2c4: ldc2_w -6036511716816864478
      // 2c7: lload 2
      // 2c8: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/StringSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cd: ldc2_w -6052588913224841706
      // 2d0: lload 2
      // 2d1: pop2
      // 2d2: pop2
      // 2d3: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2d6: checkcast java/lang/String
      // 2d9: sipush 25012
      // 2dc: ldc2_w 1408170146617943322
      // 2df: lload 2
      // 2e0: lxor
      // 2e1: pop2
      // 2e2: pop
      // 2e3: ldc_w "[player]"
      // 2e6: ldc2_w -6049786052239583386
      // 2e9: lload 2
      // 2ea: pop2
      // 2eb: pop2
      // 2ec: checkcast java/lang/String
      // 2ef: pop
      // 2f0: ldc_w "[player]"
      // 2f3: aload 6
      // 2f5: ldc2_w -6050153929017370200
      // 2f8: lload 2
      // 2f9: pop2
      // 2fa: pop2
      // 2fb: checkcast java/lang/CharSequence
      // 2fe: checkcast java/lang/CharSequence
      // 301: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 304: sipush 30841
      // 307: ldc2_w 2466054348306971879
      // 30a: lload 2
      // 30b: lxor
      // 30c: pop2
      // 30d: pop
      // 30e: ldc_w "[item]"
      // 311: ldc2_w -6049336397587089310
      // 314: lload 2
      // 315: pop2
      // 316: pop2
      // 317: checkcast java/lang/String
      // 31a: pop
      // 31b: ldc_w "[item]"
      // 31e: aload 0
      // 31f: ldc2_w -6048967407691807808
      // 322: lload 2
      // 323: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 328: ldc2_w -6036097933546232753
      // 32b: lload 2
      // 32c: pop2
      // 32d: pop2
      // 32e: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 333: ldc2_w -6050153929017370200
      // 336: lload 2
      // 337: pop2
      // 338: pop2
      // 339: checkcast java/lang/CharSequence
      // 33c: checkcast java/lang/CharSequence
      // 33f: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 342: bipush 2
      // 343: bipush 3
      // 344: ixor
      // 345: dup
      // 346: dup
      // 347: pop2
      // 348: ldc2_w -6035430613012145191
      // 34b: lload 2
      // 34c: invokedynamic j (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 351: return
   }

   private void ѩ(String param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_94718C.a J
      // 03: ldc2_w 104072398813099
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -2507996927751996142
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 11: astore 5
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: iload 2
      // 18: aload 5
      // 1a: ifnonnull 67
      // 1d: ifeq 53
      // 20: goto 30
      // 23: ldc2_w -2520570291456052341
      // 26: lload 3
      // 27: pop2
      // 28: pop2
      // 29: checkcast net/minecraft/class_151
      // 2c: invokestatic org/rusherhack/client/impl/Module_94718C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f: athrow
      // 30: aload 1
      // 31: ldc2_w -2518777231126600928
      // 34: lload 3
      // 35: pop2
      // 36: pop2
      // 37: getfield org/rusherhack/client/impl/Module_94718C.չ Ljava/util/Stack;
      // 3a: aload 0
      // 3b: ldc2_w -2506407611146864796
      // 3e: lload 3
      // 3f: pop2
      // 40: pop2
      // 41: invokevirtual java/util/Stack.push (Ljava/lang/Object;)Ljava/lang/Object;
      // 44: pop
      // 45: return
      // 46: ldc2_w -2520570291456052341
      // 49: lload 3
      // 4a: pop2
      // 4b: pop2
      // 4c: checkcast net/minecraft/class_151
      // 4f: invokestatic org/rusherhack/client/impl/Module_94718C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 52: athrow
      // 53: aload 1
      // 54: ldc2_w -2518777231126600928
      // 57: lload 3
      // 58: pop2
      // 59: pop2
      // 5a: getfield org/rusherhack/client/impl/Module_94718C.չ Ljava/util/Stack;
      // 5d: aload 0
      // 5e: ldc2_w -2520206902351263409
      // 61: lload 3
      // 62: pop2
      // 63: pop2
      // 64: invokevirtual java/util/Vector.add (Ljava/lang/Object;)Z
      // 67: pop
      // 68: return
   }

   @Subscribe
   private void ӽ(EventPlayerUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_94718C.a J
      // 003: ldc2_w 47058544173125
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 5395235931391372028
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/ȩ.i ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: aload 4
      // 01a: ifnonnull 059
      // 01d: ldc2_w 5399091117357711911
      // 020: lload 2
      // 021: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: ldc2_w 5396124174549311732
      // 029: lload 2
      // 02a: pop2
      // 02b: pop2
      // 02c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02f: checkcast java/lang/Boolean
      // 032: ldc2_w 5399230786684911383
      // 035: lload 2
      // 036: pop2
      // 037: pop2
      // 038: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 03b: ifeq 22c
      // 03e: goto 04b
      // 041: ldc2_w 5398503992102249573
      // 044: lload 2
      // 045: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: aload 1
      // 04c: goto 059
      // 04f: ldc2_w 5398503992102249573
      // 052: lload 2
      // 053: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: athrow
      // 059: aload 4
      // 05b: ifnonnull 0c6
      // 05e: ldc2_w 5393689107058274159
      // 061: lload 2
      // 062: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_3545; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: ifnonnull 0c9
      // 06a: goto 077
      // 06d: ldc2_w 5398503992102249573
      // 070: lload 2
      // 071: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: new net/minecraft/class_3545
      // 07a: aload 1
      // 07b: dup_x1
      // 07c: dup_x2
      // 07d: dup
      // 07e: pop2
      // 07f: dup
      // 080: ldc2_w 5392775751969274413
      // 083: lload 2
      // 084: pop2
      // 085: pop2
      // 086: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 089: ldc2_w 5393565018470647959
      // 08c: lload 2
      // 08d: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: ldc2_w 5394497287930665185
      // 095: lload 2
      // 096: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: ldc2_w 5392238120740165463
      // 09e: lload 2
      // 09f: pop2
      // 0a0: pop2
      // 0a1: invokestatic java/lang/System.currentTimeMillis ()J
      // 0a4: ldc2_w 5395545487207290277
      // 0a7: lload 2
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ad: invokespecial net/minecraft/class_3545.<init> (Ljava/lang/Object;Ljava/lang/Object;)V
      // 0b0: ldc2_w 5393689107058274159
      // 0b3: lload 2
      // 0b4: invokedynamic H (Ljava/lang/Object;Lnet/minecraft/class_3545;JJ)V bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: goto 0c6
      // 0bc: ldc2_w 5398503992102249573
      // 0bf: lload 2
      // 0c0: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: goto 22d
      // 0c9: ldc2_w 5392238120740165463
      // 0cc: lload 2
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: invokestatic java/lang/System.currentTimeMillis ()J
      // 0d2: aload 1
      // 0d3: ldc2_w 5393689107058274159
      // 0d6: lload 2
      // 0d7: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_3545; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: ldc2_w 5399604792110540990
      // 0df: lload 2
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: invokevirtual net/minecraft/class_3545.method_15441 ()Ljava/lang/Object;
      // 0e5: checkcast java/lang/Long
      // 0e8: ldc2_w 5395029568911661895
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: invokevirtual java/lang/Long.longValue ()J
      // 0f1: lsub
      // 0f2: l2d
      // 0f3: aload 1
      // 0f4: ldc2_w 5393984318739560656
      // 0f7: lload 2
      // 0f8: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: ldc2_w 5396124174549311732
      // 100: lload 2
      // 101: pop2
      // 102: pop2
      // 103: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 106: checkcast java/lang/Double
      // 109: ldc2_w 5394356109277913930
      // 10c: lload 2
      // 10d: pop2
      // 10e: pop2
      // 10f: invokevirtual java/lang/Double.doubleValue ()D
      // 112: ldc2_w 1000.0
      // 115: dmul
      // 116: dcmpl
      // 117: iflt 22c
      // 11a: ldc2_w 5392775751969274413
      // 11d: lload 2
      // 11e: pop2
      // 11f: pop2
      // 120: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 123: ldc2_w 5393565018470647959
      // 126: lload 2
      // 127: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: ldc2_w 5394497287930665185
      // 12f: lload 2
      // 130: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: dup
      // 136: astore 0
      // 137: aload 1
      // 138: ldc2_w 5393689107058274159
      // 13b: lload 2
      // 13c: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_3545; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: ldc2_w 5398247849055844366
      // 144: lload 2
      // 145: pop2
      // 146: pop2
      // 147: invokevirtual net/minecraft/class_3545.method_15442 ()Ljava/lang/Object;
      // 14a: checkcast net/minecraft/class_243
      // 14d: ldc2_w 5398780348744901497
      // 150: lload 2
      // 151: pop2
      // 152: pop2
      // 153: checkcast net/minecraft/class_243
      // 156: invokevirtual net/minecraft/class_243.method_1022 (Lnet/minecraft/class_243;)D
      // 159: d2i
      // 15a: dup
      // 15b: istore 5
      // 15d: bipush 2
      // 15e: bipush 1
      // 15f: dup
      // 160: pop2
      // 161: if_icmple 1f3
      // 164: aload 1
      // 165: dup
      // 166: ldc2_w 5393505038963696669
      // 169: lload 2
      // 16a: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/StringSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: ldc2_w 5396124174549311732
      // 172: lload 2
      // 173: pop2
      // 174: pop2
      // 175: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 178: checkcast java/lang/String
      // 17b: sipush 3424
      // 17e: ldc2_w 8194455280601526076
      // 181: lload 2
      // 182: lxor
      // 183: pop2
      // 184: pop
      // 185: ldc_w "[distance]"
      // 188: ldc2_w 5399376919962984064
      // 18b: lload 2
      // 18c: pop2
      // 18d: pop2
      // 18e: checkcast java/lang/String
      // 191: pop
      // 192: ldc_w "[distance]"
      // 195: iload 5
      // 197: ldc2_w 5396029156846273892
      // 19a: lload 2
      // 19b: pop2
      // 19c: pop2
      // 19d: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 1a0: ldc2_w 5398559373634092874
      // 1a3: lload 2
      // 1a4: pop2
      // 1a5: pop2
      // 1a6: checkcast java/lang/CharSequence
      // 1a9: checkcast java/lang/CharSequence
      // 1ac: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1af: bipush 3
      // 1b0: bipush 2
      // 1b1: ishr
      // 1b2: bipush 1
      // 1b3: dup
      // 1b4: pop2
      // 1b5: ldc2_w 5395268368306044219
      // 1b8: lload 2
      // 1b9: invokedynamic j (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: new net/minecraft/class_3545
      // 1c1: aload 1
      // 1c2: dup_x1
      // 1c3: dup_x2
      // 1c4: dup
      // 1c5: pop2
      // 1c6: dup
      // 1c7: aload 0
      // 1c8: ldc2_w 5392238120740165463
      // 1cb: lload 2
      // 1cc: pop2
      // 1cd: pop2
      // 1ce: invokestatic java/lang/System.currentTimeMillis ()J
      // 1d1: ldc2_w 5395545487207290277
      // 1d4: lload 2
      // 1d5: pop2
      // 1d6: pop2
      // 1d7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1da: invokespecial net/minecraft/class_3545.<init> (Ljava/lang/Object;Ljava/lang/Object;)V
      // 1dd: ldc2_w 5393689107058274159
      // 1e0: lload 2
      // 1e1: invokedynamic H (Ljava/lang/Object;Lnet/minecraft/class_3545;JJ)V bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: goto 22d
      // 1e9: ldc2_w 5398503992102249573
      // 1ec: lload 2
      // 1ed: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: athrow
      // 1f3: aload 1
      // 1f4: new net/minecraft/class_3545
      // 1f7: dup
      // 1f8: aload 1
      // 1f9: ldc2_w 5393689107058274159
      // 1fc: lload 2
      // 1fd: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_3545; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: ldc2_w 5398247849055844366
      // 205: lload 2
      // 206: pop2
      // 207: pop2
      // 208: invokevirtual net/minecraft/class_3545.method_15442 ()Ljava/lang/Object;
      // 20b: checkcast net/minecraft/class_243
      // 20e: ldc2_w 5392238120740165463
      // 211: lload 2
      // 212: pop2
      // 213: pop2
      // 214: invokestatic java/lang/System.currentTimeMillis ()J
      // 217: ldc2_w 5395545487207290277
      // 21a: lload 2
      // 21b: pop2
      // 21c: pop2
      // 21d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 220: invokespecial net/minecraft/class_3545.<init> (Ljava/lang/Object;Ljava/lang/Object;)V
      // 223: ldc2_w 5393689107058274159
      // 226: lload 2
      // 227: invokedynamic H (Ljava/lang/Object;Lnet/minecraft/class_3545;JJ)V bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: aload 1
      // 22d: ldc2_w 5393209010346786670
      // 230: lload 2
      // 231: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: ldc2_w 5396124174549311732
      // 239: lload 2
      // 23a: pop2
      // 23b: pop2
      // 23c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 23f: checkcast java/lang/Boolean
      // 242: ldc2_w 5399230786684911383
      // 245: lload 2
      // 246: pop2
      // 247: pop2
      // 248: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 24b: aload 4
      // 24d: ifnonnull 28d
      // 250: ifeq 3dd
      // 253: goto 260
      // 256: ldc2_w 5398503992102249573
      // 259: lload 2
      // 25a: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25f: athrow
      // 260: ldc2_w 5392775751969274413
      // 263: lload 2
      // 264: pop2
      // 265: pop2
      // 266: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 269: ldc2_w 5396425867999504705
      // 26c: lload 2
      // 26d: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 272: ldc2_w 5397522809651733405
      // 275: lload 2
      // 276: invokedynamic j (Ljava/lang/Object;JJ)J bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27b: getstatic org/rusherhack/client/impl/Module_94718C.j J
      // 27e: lrem
      // 27f: l2i
      // 280: goto 28d
      // 283: ldc2_w 5398503992102249573
      // 286: lload 2
      // 287: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28c: athrow
      // 28d: lookupswitch 336 6 0 59 6000 115 12000 157 14000 199 18000 241 23000 298
      // 2c8: aload 1
      // 2c9: bipush 0
      // 2ca: ifne 3aa
      // 2cd: dup
      // 2ce: ldc2_w 5399312568220915767
      // 2d1: lload 2
      // 2d2: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/StringSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d7: ldc2_w 5396124174549311732
      // 2da: lload 2
      // 2db: pop2
      // 2dc: pop2
      // 2dd: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2e0: checkcast java/lang/String
      // 2e3: bipush 3
      // 2e4: bipush 4
      // 2e5: iand
      // 2e6: bipush 1
      // 2e7: dup
      // 2e8: pop2
      // 2e9: ldc2_w 5395268368306044219
      // 2ec: lload 2
      // 2ed: invokedynamic j (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f2: aload 1
      // 2f3: goto 3de
      // 2f6: ldc2_w 5398503992102249573
      // 2f9: lload 2
      // 2fa: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ff: athrow
      // 300: aload 1
      // 301: dup
      // 302: ldc2_w 5397770771403123489
      // 305: lload 2
      // 306: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/StringSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30b: ldc2_w 5396124174549311732
      // 30e: lload 2
      // 30f: pop2
      // 310: pop2
      // 311: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 314: checkcast java/lang/String
      // 317: bipush 3
      // 318: bipush 3
      // 319: ixor
      // 31a: bipush 1
      // 31b: dup
      // 31c: pop2
      // 31d: ldc2_w 5395268368306044219
      // 320: lload 2
      // 321: invokedynamic j (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 326: aload 1
      // 327: goto 3de
      // 32a: aload 1
      // 32b: dup
      // 32c: ldc2_w 5396909358332447512
      // 32f: lload 2
      // 330: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/StringSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 335: ldc2_w 5396124174549311732
      // 338: lload 2
      // 339: pop2
      // 33a: pop2
      // 33b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 33e: checkcast java/lang/String
      // 341: bipush 3
      // 342: bipush 2
      // 343: ishr
      // 344: bipush 1
      // 345: dup
      // 346: pop2
      // 347: ldc2_w 5395268368306044219
      // 34a: lload 2
      // 34b: invokedynamic j (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 350: aload 1
      // 351: goto 3de
      // 354: aload 1
      // 355: dup
      // 356: ldc2_w 5395707330846708320
      // 359: lload 2
      // 35a: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/StringSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35f: ldc2_w 5396124174549311732
      // 362: lload 2
      // 363: pop2
      // 364: pop2
      // 365: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 368: checkcast java/lang/String
      // 36b: bipush 2
      // 36c: bipush 5
      // 36d: iand
      // 36e: bipush 1
      // 36f: dup
      // 370: pop2
      // 371: ldc2_w 5395268368306044219
      // 374: lload 2
      // 375: invokedynamic j (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37a: aload 1
      // 37b: goto 3de
      // 37e: aload 1
      // 37f: dup
      // 380: ldc2_w 5394617685740509910
      // 383: lload 2
      // 384: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/StringSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 389: ldc2_w 5396124174549311732
      // 38c: lload 2
      // 38d: pop2
      // 38e: pop2
      // 38f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 392: checkcast java/lang/String
      // 395: bipush 3
      // 396: bipush 4
      // 397: iand
      // 398: bipush 1
      // 399: dup
      // 39a: pop2
      // 39b: ldc2_w 5395268368306044219
      // 39e: lload 2
      // 39f: invokedynamic j (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a4: aload 1
      // 3a5: aload 4
      // 3a7: ifnull 3de
      // 3aa: goto 2c9
      // 3ad: ldc2_w 5398503992102249573
      // 3b0: lload 2
      // 3b1: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b6: athrow
      // 3b7: aload 1
      // 3b8: dup
      // 3b9: ldc2_w 5392449725556227225
      // 3bc: lload 2
      // 3bd: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/StringSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c2: ldc2_w 5396124174549311732
      // 3c5: lload 2
      // 3c6: pop2
      // 3c7: pop2
      // 3c8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3cb: checkcast java/lang/String
      // 3ce: bipush 3
      // 3cf: bipush 3
      // 3d0: ixor
      // 3d1: bipush 1
      // 3d2: dup
      // 3d3: pop2
      // 3d4: ldc2_w 5395268368306044219
      // 3d7: lload 2
      // 3d8: invokedynamic j (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3dd: aload 1
      // 3de: ldc2_w 5397078463014750648
      // 3e1: lload 2
      // 3e2: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e7: ldc2_w 5396124174549311732
      // 3ea: lload 2
      // 3eb: pop2
      // 3ec: pop2
      // 3ed: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3f0: checkcast java/lang/Boolean
      // 3f3: ldc2_w 5399230786684911383
      // 3f6: lload 2
      // 3f7: pop2
      // 3f8: pop2
      // 3f9: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3fc: aload 4
      // 3fe: ifnonnull 618
      // 401: ifeq 5df
      // 404: goto 411
      // 407: ldc2_w 5398503992102249573
      // 40a: lload 2
      // 40b: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 410: athrow
      // 411: aload 1
      // 412: ldc2_w 5397397618057217848
      // 415: lload 2
      // 416: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41b: ldc2_w 3000.0
      // 41e: ldc2_w 5398967787294939798
      // 421: lload 2
      // 422: pop2
      // 423: pop2
      // 424: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // 427: aload 4
      // 429: ifnonnull 618
      // 42c: goto 439
      // 42f: ldc2_w 5398503992102249573
      // 432: lload 2
      // 433: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 438: athrow
      // 439: ifeq 5df
      // 43c: goto 449
      // 43f: ldc2_w 5398503992102249573
      // 442: lload 2
      // 443: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 448: athrow
      // 449: aload 1
      // 44a: ldc2_w 5393174617355309448
      // 44d: lload 2
      // 44e: invokedynamic O (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 453: ldc2_w 5398862517263101453
      // 456: lload 2
      // 457: pop2
      // 458: pop2
      // 459: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 45e: ldc2_w 5396592963865055035
      // 461: lload 2
      // 462: pop2
      // 463: pop2
      // 464: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 469: dup
      // 46a: astore 0
      // 46b: aload 4
      // 46d: ifnonnull 4a4
      // 470: ldc2_w 5396538657761232393
      // 473: lload 2
      // 474: pop2
      // 475: pop2
      // 476: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 47b: ifeq 5cc
      // 47e: goto 48b
      // 481: ldc2_w 5398503992102249573
      // 484: lload 2
      // 485: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48a: athrow
      // 48b: aload 0
      // 48c: ldc2_w 5398444694556505583
      // 48f: lload 2
      // 490: pop2
      // 491: pop2
      // 492: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 497: goto 4a4
      // 49a: ldc2_w 5398503992102249573
      // 49d: lload 2
      // 49e: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a3: athrow
      // 4a4: checkcast java/util/Map$Entry
      // 4a7: dup
      // 4a8: astore 5
      // 4aa: ldc2_w 5394090906944119786
      // 4ad: lload 2
      // 4ae: pop2
      // 4af: pop2
      // 4b0: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 4b5: checkcast net/minecraft/class_1309
      // 4b8: dup
      // 4b9: astore 6
      // 4bb: aload 4
      // 4bd: ifnonnull 50a
      // 4c0: ldc2_w 5392775751969274413
      // 4c3: lload 2
      // 4c4: pop2
      // 4c5: pop2
      // 4c6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4c9: ldc2_w 5393565018470647959
      // 4cc: lload 2
      // 4cd: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d2: ldc2_w 5395401093245651227
      // 4d5: lload 2
      // 4d6: invokedynamic j (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4db: ifeq 508
      // 4de: goto 4eb
      // 4e1: ldc2_w 5398503992102249573
      // 4e4: lload 2
      // 4e5: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ea: athrow
      // 4eb: ldc_w "?"
      // 4ee: ldc2_w 5397801133475983748
      // 4f1: lload 2
      // 4f2: pop2
      // 4f3: pop2
      // 4f4: checkcast java/lang/String
      // 4f7: pop
      // 4f8: ldc_w "I"
      // 4fb: goto 51e
      // 4fe: ldc2_w 5398503992102249573
      // 501: lload 2
      // 502: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 507: athrow
      // 508: aload 6
      // 50a: ldc2_w 5395782176480782822
      // 50d: lload 2
      // 50e: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 513: ldc2_w 5393474810849067693
      // 516: lload 2
      // 517: pop2
      // 518: pop2
      // 519: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 51e: astore 7
      // 520: aload 5
      // 522: ldc2_w 5398153053200442158
      // 525: lload 2
      // 526: pop2
      // 527: pop2
      // 528: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 52d: checkcast java/lang/Integer
      // 530: ldc2_w 5393911364689374942
      // 533: lload 2
      // 534: pop2
      // 535: pop2
      // 536: invokevirtual java/lang/Integer.intValue ()I
      // 539: istore 8
      // 53b: aload 1
      // 53c: dup
      // 53d: ldc2_w 5397028374673703638
      // 540: lload 2
      // 541: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/StringSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 546: ldc2_w 5396124174549311732
      // 549: lload 2
      // 54a: pop2
      // 54b: pop2
      // 54c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 54f: checkcast java/lang/String
      // 552: sipush 27274
      // 555: ldc2_w 266745478779766984
      // 558: lload 2
      // 559: lxor
      // 55a: pop2
      // 55b: pop
      // 55c: ldc_w "[player]"
      // 55f: ldc2_w 5399376919962984064
      // 562: lload 2
      // 563: pop2
      // 564: pop2
      // 565: checkcast java/lang/String
      // 568: pop
      // 569: ldc_w "[player]"
      // 56c: aload 7
      // 56e: ldc2_w 5398559373634092874
      // 571: lload 2
      // 572: pop2
      // 573: pop2
      // 574: checkcast java/lang/CharSequence
      // 577: checkcast java/lang/CharSequence
      // 57a: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 57d: sipush 17110
      // 580: ldc2_w 8316212147655221405
      // 583: lload 2
      // 584: lxor
      // 585: pop2
      // 586: pop
      // 587: ldc_w "[number]"
      // 58a: ldc2_w 5397801133475983748
      // 58d: lload 2
      // 58e: pop2
      // 58f: pop2
      // 590: checkcast java/lang/String
      // 593: pop
      // 594: ldc_w "[number]"
      // 597: iload 8
      // 599: ldc2_w 5396029156846273892
      // 59c: lload 2
      // 59d: pop2
      // 59e: pop2
      // 59f: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 5a2: ldc2_w 5398559373634092874
      // 5a5: lload 2
      // 5a6: pop2
      // 5a7: pop2
      // 5a8: checkcast java/lang/CharSequence
      // 5ab: checkcast java/lang/CharSequence
      // 5ae: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 5b1: bipush 3
      // 5b2: bipush 1
      // 5b3: ishr
      // 5b4: dup
      // 5b5: dup
      // 5b6: pop2
      // 5b7: ldc2_w 5395268368306044219
      // 5ba: lload 2
      // 5bb: invokedynamic j (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c0: aload 0
      // 5c1: ldc2_w 5393727230456667760
      // 5c4: lload 2
      // 5c5: pop2
      // 5c6: pop2
      // 5c7: invokeinterface java/util/Iterator.remove ()V 1
      // 5cc: aload 1
      // 5cd: ldc2_w 5397397618057217848
      // 5d0: lload 2
      // 5d1: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d6: ldc2_w 5396764157179053898
      // 5d9: lload 2
      // 5da: pop2
      // 5db: pop2
      // 5dc: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 5df: ldc2_w 5392238120740165463
      // 5e2: lload 2
      // 5e3: pop2
      // 5e4: pop2
      // 5e5: invokestatic java/lang/System.currentTimeMillis ()J
      // 5e8: aload 1
      // 5e9: ldc2_w 5399722853270592983
      // 5ec: lload 2
      // 5ed: invokedynamic O (Ljava/lang/Object;JJ)J bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f2: lsub
      // 5f3: l2d
      // 5f4: aload 1
      // 5f5: ldc2_w 5393984318739560656
      // 5f8: lload 2
      // 5f9: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fe: ldc2_w 5396124174549311732
      // 601: lload 2
      // 602: pop2
      // 603: pop2
      // 604: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 607: checkcast java/lang/Double
      // 60a: ldc2_w 5394356109277913930
      // 60d: lload 2
      // 60e: pop2
      // 60f: pop2
      // 610: invokevirtual java/lang/Double.doubleValue ()D
      // 613: ldc2_w 1000.0
      // 616: dmul
      // 617: dcmpg
      // 618: aload 4
      // 61a: ifnonnull 64d
      // 61d: ifge 62e
      // 620: goto 62d
      // 623: ldc2_w 5398503992102249573
      // 626: lload 2
      // 627: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62c: athrow
      // 62d: return
      // 62e: aload 1
      // 62f: ldc2_w 5399134366107933506
      // 632: lload 2
      // 633: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 638: ldc2_w 5396124174549311732
      // 63b: lload 2
      // 63c: pop2
      // 63d: pop2
      // 63e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 641: checkcast java/lang/Boolean
      // 644: ldc2_w 5399230786684911383
      // 647: lload 2
      // 648: pop2
      // 649: pop2
      // 64a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 64d: aload 4
      // 64f: ifnonnull 823
      // 652: ifeq 7f2
      // 655: goto 662
      // 658: ldc2_w 5398503992102249573
      // 65b: lload 2
      // 65c: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 661: athrow
      // 662: aload 1
      // 663: ldc2_w 5393771069255200309
      // 666: lload 2
      // 667: invokedynamic O (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66c: ldc2_w 5395904843747203273
      // 66f: lload 2
      // 670: pop2
      // 671: pop2
      // 672: invokevirtual java/util/HashMap.isEmpty ()Z
      // 675: aload 4
      // 677: ifnonnull 823
      // 67a: goto 687
      // 67d: ldc2_w 5398503992102249573
      // 680: lload 2
      // 681: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 686: athrow
      // 687: ifne 7f2
      // 68a: goto 697
      // 68d: ldc2_w 5398503992102249573
      // 690: lload 2
      // 691: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 696: athrow
      // 697: aconst_null
      // 698: astore 0
      // 699: bipush 3
      // 69a: bipush 3
      // 69b: ixor
      // 69c: bipush 1
      // 69d: dup
      // 69e: pop2
      // 69f: istore 5
      // 6a1: aload 1
      // 6a2: ldc2_w 5393771069255200309
      // 6a5: lload 2
      // 6a6: invokedynamic O (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ab: ldc2_w 5394889190763055730
      // 6ae: lload 2
      // 6af: pop2
      // 6b0: pop2
      // 6b1: invokevirtual java/util/HashMap.entrySet ()Ljava/util/Set;
      // 6b4: ldc2_w 5396592963865055035
      // 6b7: lload 2
      // 6b8: pop2
      // 6b9: pop2
      // 6ba: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 6bf: astore 6
      // 6c1: aload 6
      // 6c3: ldc2_w 5396538657761232393
      // 6c6: lload 2
      // 6c7: pop2
      // 6c8: pop2
      // 6c9: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 6ce: ifeq 745
      // 6d1: aload 6
      // 6d3: ldc2_w 5398444694556505583
      // 6d6: lload 2
      // 6d7: pop2
      // 6d8: pop2
      // 6d9: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 6de: checkcast java/util/Map$Entry
      // 6e1: dup
      // 6e2: astore 7
      // 6e4: ldc2_w 5394090906944119786
      // 6e7: lload 2
      // 6e8: pop2
      // 6e9: pop2
      // 6ea: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 6ef: checkcast net/minecraft/class_2248
      // 6f2: astore 8
      // 6f4: aload 7
      // 6f6: ldc2_w 5398153053200442158
      // 6f9: lload 2
      // 6fa: pop2
      // 6fb: pop2
      // 6fc: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 701: checkcast java/lang/Integer
      // 704: ldc2_w 5393911364689374942
      // 707: lload 2
      // 708: pop2
      // 709: pop2
      // 70a: invokevirtual java/lang/Integer.intValue ()I
      // 70d: dup
      // 70e: istore 9
      // 710: aload 4
      // 712: ifnonnull 73e
      // 715: iload 5
      // 717: aload 4
      // 719: ifnonnull 8ed
      // 71c: goto 729
      // 71f: ldc2_w 5398503992102249573
      // 722: lload 2
      // 723: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 728: athrow
      // 729: if_icmple 6c1
      // 72c: goto 739
      // 72f: ldc2_w 5398503992102249573
      // 732: lload 2
      // 733: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 738: athrow
      // 739: aload 8
      // 73b: astore 0
      // 73c: iload 9
      // 73e: istore 5
      // 740: aload 4
      // 742: ifnull 6c1
      // 745: aload 1
      // 746: dup
      // 747: ldc2_w 5397313129586081169
      // 74a: lload 2
      // 74b: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/StringSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 750: ldc2_w 5396124174549311732
      // 753: lload 2
      // 754: pop2
      // 755: pop2
      // 756: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 759: checkcast java/lang/String
      // 75c: sipush 20358
      // 75f: ldc2_w 1544255986319896050
      // 762: lload 2
      // 763: lxor
      // 764: pop2
      // 765: pop
      // 766: ldc_w "[block]"
      // 769: ldc2_w 5399376919962984064
      // 76c: lload 2
      // 76d: pop2
      // 76e: pop2
      // 76f: checkcast java/lang/String
      // 772: pop
      // 773: ldc_w "[block]"
      // 776: aload 0
      // 777: ldc2_w 5397219069685623251
      // 77a: lload 2
      // 77b: pop2
      // 77c: pop2
      // 77d: invokevirtual net/minecraft/class_2248.method_9518 ()Lnet/minecraft/class_5250;
      // 780: ldc2_w 5394323377772082000
      // 783: lload 2
      // 784: pop2
      // 785: pop2
      // 786: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 78b: ldc2_w 5398559373634092874
      // 78e: lload 2
      // 78f: pop2
      // 790: pop2
      // 791: checkcast java/lang/CharSequence
      // 794: checkcast java/lang/CharSequence
      // 797: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 79a: sipush 15092
      // 79d: ldc2_w 5697955572375771313
      // 7a0: lload 2
      // 7a1: lxor
      // 7a2: pop2
      // 7a3: pop
      // 7a4: ldc_w "[number]"
      // 7a7: ldc2_w 5397801133475983748
      // 7aa: lload 2
      // 7ab: pop2
      // 7ac: pop2
      // 7ad: checkcast java/lang/String
      // 7b0: pop
      // 7b1: ldc_w "[number]"
      // 7b4: iload 5
      // 7b6: ldc2_w 5396029156846273892
      // 7b9: lload 2
      // 7ba: pop2
      // 7bb: pop2
      // 7bc: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 7bf: ldc2_w 5398559373634092874
      // 7c2: lload 2
      // 7c3: pop2
      // 7c4: pop2
      // 7c5: checkcast java/lang/CharSequence
      // 7c8: checkcast java/lang/CharSequence
      // 7cb: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 7ce: bipush 3
      // 7cf: bipush 1
      // 7d0: ishr
      // 7d1: dup
      // 7d2: dup
      // 7d3: pop2
      // 7d4: ldc2_w 5395268368306044219
      // 7d7: lload 2
      // 7d8: invokedynamic j (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7dd: aload 1
      // 7de: ldc2_w 5393771069255200309
      // 7e1: lload 2
      // 7e2: invokedynamic O (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e7: aload 0
      // 7e8: ldc2_w 5397458944067745697
      // 7eb: lload 2
      // 7ec: pop2
      // 7ed: pop2
      // 7ee: invokevirtual java/util/HashMap.remove (Ljava/lang/Object;)Ljava/lang/Object;
      // 7f1: pop
      // 7f2: aload 1
      // 7f3: aload 4
      // 7f5: ifnonnull 9aa
      // 7f8: ldc2_w 5392066981539856975
      // 7fb: lload 2
      // 7fc: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 801: ldc2_w 5396124174549311732
      // 804: lload 2
      // 805: pop2
      // 806: pop2
      // 807: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 80a: checkcast java/lang/Boolean
      // 80d: ldc2_w 5399230786684911383
      // 810: lload 2
      // 811: pop2
      // 812: pop2
      // 813: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 816: goto 823
      // 819: ldc2_w 5398503992102249573
      // 81c: lload 2
      // 81d: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 822: athrow
      // 823: ifeq 9a9
      // 826: aload 1
      // 827: aload 4
      // 829: ifnonnull 9aa
      // 82c: goto 839
      // 82f: ldc2_w 5398503992102249573
      // 832: lload 2
      // 833: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 838: athrow
      // 839: ldc2_w 5395487662525584318
      // 83c: lload 2
      // 83d: invokedynamic O (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 842: ldc2_w 5395904843747203273
      // 845: lload 2
      // 846: pop2
      // 847: pop2
      // 848: invokevirtual java/util/HashMap.isEmpty ()Z
      // 84b: ifne 9a9
      // 84e: goto 85b
      // 851: ldc2_w 5398503992102249573
      // 854: lload 2
      // 855: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85a: athrow
      // 85b: aconst_null
      // 85c: astore 0
      // 85d: bipush 3
      // 85e: bipush 4
      // 85f: iand
      // 860: bipush 1
      // 861: dup
      // 862: pop2
      // 863: istore 5
      // 865: aload 1
      // 866: ldc2_w 5395487662525584318
      // 869: lload 2
      // 86a: invokedynamic O (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86f: ldc2_w 5394889190763055730
      // 872: lload 2
      // 873: pop2
      // 874: pop2
      // 875: invokevirtual java/util/HashMap.entrySet ()Ljava/util/Set;
      // 878: ldc2_w 5396592963865055035
      // 87b: lload 2
      // 87c: pop2
      // 87d: pop2
      // 87e: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 883: astore 6
      // 885: aload 6
      // 887: ldc2_w 5396538657761232393
      // 88a: lload 2
      // 88b: pop2
      // 88c: pop2
      // 88d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 892: ifeq 8fc
      // 895: aload 6
      // 897: ldc2_w 5398444694556505583
      // 89a: lload 2
      // 89b: pop2
      // 89c: pop2
      // 89d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 8a2: checkcast java/util/Map$Entry
      // 8a5: dup
      // 8a6: astore 7
      // 8a8: ldc2_w 5394090906944119786
      // 8ab: lload 2
      // 8ac: pop2
      // 8ad: pop2
      // 8ae: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 8b3: checkcast net/minecraft/class_2248
      // 8b6: astore 8
      // 8b8: aload 7
      // 8ba: ldc2_w 5398153053200442158
      // 8bd: lload 2
      // 8be: pop2
      // 8bf: pop2
      // 8c0: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 8c5: checkcast java/lang/Integer
      // 8c8: aload 4
      // 8ca: ifnonnull 9a8
      // 8cd: ldc2_w 5393911364689374942
      // 8d0: lload 2
      // 8d1: pop2
      // 8d2: pop2
      // 8d3: invokevirtual java/lang/Integer.intValue ()I
      // 8d6: dup
      // 8d7: istore 9
      // 8d9: aload 4
      // 8db: ifnonnull 8f5
      // 8de: iload 5
      // 8e0: goto 8ed
      // 8e3: ldc2_w 5398503992102249573
      // 8e6: lload 2
      // 8e7: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8ec: athrow
      // 8ed: if_icmple 885
      // 8f0: aload 8
      // 8f2: astore 0
      // 8f3: iload 9
      // 8f5: istore 5
      // 8f7: aload 4
      // 8f9: ifnull 885
      // 8fc: aload 1
      // 8fd: dup
      // 8fe: ldc2_w 5394539759916145236
      // 901: lload 2
      // 902: invokedynamic O (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/StringSetting; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 907: ldc2_w 5396124174549311732
      // 90a: lload 2
      // 90b: pop2
      // 90c: pop2
      // 90d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 910: checkcast java/lang/String
      // 913: sipush 13042
      // 916: ldc2_w 872200028463452327
      // 919: lload 2
      // 91a: lxor
      // 91b: pop2
      // 91c: pop
      // 91d: ldc_w "[block]"
      // 920: ldc2_w 5399376919962984064
      // 923: lload 2
      // 924: pop2
      // 925: pop2
      // 926: checkcast java/lang/String
      // 929: pop
      // 92a: ldc_w "[block]"
      // 92d: aload 0
      // 92e: ldc2_w 5397219069685623251
      // 931: lload 2
      // 932: pop2
      // 933: pop2
      // 934: invokevirtual net/minecraft/class_2248.method_9518 ()Lnet/minecraft/class_5250;
      // 937: ldc2_w 5394323377772082000
      // 93a: lload 2
      // 93b: pop2
      // 93c: pop2
      // 93d: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 942: ldc2_w 5398559373634092874
      // 945: lload 2
      // 946: pop2
      // 947: pop2
      // 948: checkcast java/lang/CharSequence
      // 94b: checkcast java/lang/CharSequence
      // 94e: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 951: sipush 15092
      // 954: ldc2_w 5697955572375771313
      // 957: lload 2
      // 958: lxor
      // 959: pop2
      // 95a: pop
      // 95b: ldc_w "[number]"
      // 95e: ldc2_w 5397801133475983748
      // 961: lload 2
      // 962: pop2
      // 963: pop2
      // 964: checkcast java/lang/String
      // 967: pop
      // 968: ldc_w "[number]"
      // 96b: iload 5
      // 96d: ldc2_w 5396029156846273892
      // 970: lload 2
      // 971: pop2
      // 972: pop2
      // 973: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 976: ldc2_w 5398559373634092874
      // 979: lload 2
      // 97a: pop2
      // 97b: pop2
      // 97c: checkcast java/lang/CharSequence
      // 97f: checkcast java/lang/CharSequence
      // 982: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 985: bipush 3
      // 986: bipush 5
      // 987: iand
      // 988: dup
      // 989: dup
      // 98a: pop2
      // 98b: ldc2_w 5395268368306044219
      // 98e: lload 2
      // 98f: invokedynamic j (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 994: aload 1
      // 995: ldc2_w 5395487662525584318
      // 998: lload 2
      // 999: invokedynamic O (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99e: aload 0
      // 99f: ldc2_w 5397458944067745697
      // 9a2: lload 2
      // 9a3: pop2
      // 9a4: pop2
      // 9a5: invokevirtual java/util/HashMap.remove (Ljava/lang/Object;)Ljava/lang/Object;
      // 9a8: pop
      // 9a9: aload 1
      // 9aa: ldc2_w 5392238120740165463
      // 9ad: lload 2
      // 9ae: pop2
      // 9af: pop2
      // 9b0: invokestatic java/lang/System.currentTimeMillis ()J
      // 9b3: ldc2_w 5399722853270592983
      // 9b6: lload 2
      // 9b7: invokedynamic H (Ljava/lang/Object;JJJ)V bsm=org/rusherhack/client/impl/Module_94718C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9bc: return
   }

   @Subscribe
   private void Ւ(C_661859 var1) {
      long var2 = a ^ 134658016979441L;
      Module_94718C var7 = this;

      try {
         long var11 = -4370245713746193674L;
         var11 = -4371109657819518656L;
         Boolean var8 = (Boolean)var7.ҳ.getValue();
         var11 = -4370255807569234269L;
         if (!var8) {
            return;
         }
      } catch (class_151 var4) {
         long var10001 = -4368766022144758319L;
         throw a(var4);
      }

      long var14 = -4365779673277798890L;
      class_2680 var9 = var1.ո();
      var14 = -4368778741063592612L;
      class_2248 var6;
      if ((var6 = var9.method_26204()) instanceof class_2189) {
      }

      long var10002 = -4364315135339681919L;
      HashMap var10 = this.б;
      var10002 = -4364315135339681919L;
      HashMap var17 = this.б;
      int var10004 = 5 >> 3;
      boolean var10006 = true;
      long var10005 = -4371241856925272592L;
      Integer var24 = var10004;
      var10005 = -4371435173707975609L;
      Integer var18 = var17.getOrDefault(var6, var24);
      long var10003 = -4364175527350950038L;
      int var19 = var18;
      int var26 = 3 >> 1;
      int var20 = var19 + (3 >> 1);
      var10003 = -4371241856925272592L;
      Integer var21 = var20;
      var10003 = -4369269820636466999L;
      var10.put(var6, var21);
   }

   @Subscribe
   private void ǻ(C_65EBA6 var1) {
      long var2 = a ^ 131899602140901L;
      Module_94718C var7 = this;

      try {
         long var13 = 1473844085204360431L;
         var13 = 1459939657466363476L;
         Boolean var8 = (Boolean)var7.ҍ.getValue();
         var13 = 1463026602913145271L;
         if (!var8) {
            return;
         }
      } catch (class_151 var4) {
         long var10001 = 1462275688771435205L;
         throw a(var4);
      }

      long var9 = 1474543789154935949L;
      long var16 = 1460197100040468449L;
      class_638 var10 = Globals.mc.field_1687;
      long var10002 = 1462898051374787626L;
      class_2338 var17 = var1.ͳ();
      var10002 = 1460642866311718864L;
      class_2680 var11 = var10.method_8320(var17);
      var16 = 1462253087212864072L;
      class_2248 var6;
      if ((var6 = var11.method_26204()) instanceof class_2189) {
      }

      var10002 = 1459379909430758686L;
      HashMap var12 = this.ß;
      var10002 = 1459379909430758686L;
      HashMap var22 = this.ß;
      int var10004 = 2 & 5;
      boolean var10006 = true;
      long var10005 = 1459789969270547172L;
      Integer var29 = var10004;
      var10005 = 1459596532311794515L;
      Integer var23 = var22.getOrDefault(var6, var29);
      long var10003 = 1475871108784844926L;
      int var24 = var23;
      int var31 = 2 ^ 3;
      int var25 = var24 + (2 ^ 3);
      var10003 = 1459789969270547172L;
      Integer var26 = var25;
      var10003 = 1461754192930154461L;
      var12.put(var6, var26);
   }

   @Subscribe
   private void Ɓ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_94718C.a J
      // 003: ldc2_w 24983983310056
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 3346884855710207569
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: dup
      // 019: ldc2_w 3348516569939685331
      // 01c: lload 2
      // 01d: pop2
      // 01e: pop2
      // 01f: getfield org/rusherhack/client/impl/Module_94718C.ƀ Lorg/rusherhack/core/utils/Timer;
      // 022: swap
      // 023: ldc2_w 3347991317534989437
      // 026: lload 2
      // 027: pop2
      // 028: pop2
      // 029: getfield org/rusherhack/client/impl/Module_94718C.ɯ Lorg/rusherhack/core/setting/NumberSetting;
      // 02c: ldc2_w 3337130135526868057
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 035: checkcast java/lang/Double
      // 038: ldc2_w 3346638760376502247
      // 03b: lload 2
      // 03c: pop2
      // 03d: pop2
      // 03e: invokevirtual java/lang/Double.doubleValue ()D
      // 041: ldc2_w 1000.0
      // 044: dmul
      // 045: ldc2_w 3333157324876529211
      // 048: lload 2
      // 049: pop2
      // 04a: pop2
      // 04b: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // 04e: aload 4
      // 050: ifnonnull 09e
      // 053: ifeq 0a1
      // 056: goto 066
      // 059: ldc2_w 3334469889492779208
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: checkcast net/minecraft/class_151
      // 062: invokestatic org/rusherhack/client/impl/Module_94718C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 065: athrow
      // 066: aload 1
      // 067: ldc2_w 3335136982135509091
      // 06a: lload 2
      // 06b: pop2
      // 06c: pop2
      // 06d: getfield org/rusherhack/client/impl/Module_94718C.չ Ljava/util/Stack;
      // 070: aload 4
      // 072: ifnonnull 0b5
      // 075: goto 085
      // 078: ldc2_w 3334469889492779208
      // 07b: lload 2
      // 07c: pop2
      // 07d: pop2
      // 07e: checkcast net/minecraft/class_151
      // 081: invokestatic org/rusherhack/client/impl/Module_94718C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 084: athrow
      // 085: ldc2_w 3346867100265285923
      // 088: lload 2
      // 089: pop2
      // 08a: pop2
      // 08b: invokevirtual java/util/Stack.empty ()Z
      // 08e: goto 09e
      // 091: ldc2_w 3334469889492779208
      // 094: lload 2
      // 095: pop2
      // 096: pop2
      // 097: checkcast net/minecraft/class_151
      // 09a: invokestatic org/rusherhack/client/impl/Module_94718C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09d: athrow
      // 09e: ifeq 0a2
      // 0a1: return
      // 0a2: aload 1
      // 0a3: ldc2_w 3335136982135509091
      // 0a6: lload 2
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: getfield org/rusherhack/client/impl/Module_94718C.չ Ljava/util/Stack;
      // 0ac: ldc2_w 3347057245817886073
      // 0af: lload 2
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: invokevirtual java/util/Stack.pop ()Ljava/lang/Object;
      // 0b5: checkcast java/lang/String
      // 0b8: astore 0
      // 0b9: aload 4
      // 0bb: ifnonnull 136
      // 0be: aload 1
      // 0bf: ldc2_w 3334002591157948907
      // 0c2: lload 2
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: getfield org/rusherhack/client/impl/Module_94718C.Ć Lorg/rusherhack/core/setting/BooleanSetting;
      // 0c8: ldc2_w 3337130135526868057
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0d1: checkcast java/lang/Boolean
      // 0d4: ldc2_w 3332900939291466682
      // 0d7: lload 2
      // 0d8: pop2
      // 0d9: pop2
      // 0da: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0dd: ifeq 10e
      // 0e0: goto 0f0
      // 0e3: ldc2_w 3334469889492779208
      // 0e6: lload 2
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: checkcast net/minecraft/class_151
      // 0ec: invokestatic org/rusherhack/client/impl/Module_94718C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ef: athrow
      // 0f0: aload 1
      // 0f1: aload 0
      // 0f2: ldc2_w 3349443007759060196
      // 0f5: lload 2
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: checkcast java/lang/String
      // 0fb: invokestatic org/rusherhack/client/api/utils/ChatUtils.print (Ljava/lang/String;)V
      // 0fe: goto 137
      // 101: ldc2_w 3334469889492779208
      // 104: lload 2
      // 105: pop2
      // 106: pop2
      // 107: checkcast net/minecraft/class_151
      // 10a: invokestatic org/rusherhack/client/impl/Module_94718C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10d: athrow
      // 10e: ldc2_w 3349482458827169408
      // 111: lload 2
      // 112: pop2
      // 113: pop2
      // 114: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 117: ldc2_w 3347571708014292026
      // 11a: lload 2
      // 11b: pop2
      // 11c: pop2
      // 11d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 120: ldc2_w 3349339732086636980
      // 123: lload 2
      // 124: pop2
      // 125: pop2
      // 126: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 129: aload 0
      // 12a: ldc2_w 3336356437295007902
      // 12d: lload 2
      // 12e: pop2
      // 12f: pop2
      // 130: checkcast java/lang/String
      // 133: invokevirtual net/minecraft/class_634.method_45729 (Ljava/lang/String;)V
      // 136: aload 1
      // 137: ldc2_w 3348516569939685331
      // 13a: lload 2
      // 13b: pop2
      // 13c: pop2
      // 13d: getfield org/rusherhack/client/impl/Module_94718C.ƀ Lorg/rusherhack/core/utils/Timer;
      // 140: ldc2_w 3334937643141800935
      // 143: lload 2
      // 144: pop2
      // 145: pop2
      // 146: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 149: aload 1
      // 14a: ldc2_w 3335136982135509091
      // 14d: lload 2
      // 14e: pop2
      // 14f: pop2
      // 150: getfield org/rusherhack/client/impl/Module_94718C.չ Ljava/util/Stack;
      // 153: ldc2_w 3348857109665211848
      // 156: lload 2
      // 157: pop2
      // 158: pop2
      // 159: invokevirtual java/util/Vector.clear ()V
      // 15c: return
   }

   static {
      b();
      long var16 = a ^ 63095716707719L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)((int)(var16 << var19 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[52];
      int var23 = 0;
      String var22 = "ÞHþÍôn?RªPPç»\u0087\u0088\u00930Á£-6!#×ë\u001dã@%{ÙJ\u0012ìkAJHõ\u0002\u0007ð\u0089õö\u0000\b\u0080øï\u001dV \u0084.EDÑJ·ÄWÃñ#\u0018©¶i¹dÅ\u001c\u0004\u0015\u0006\u009e\u0088³©)\u007fú\u009b[\u0017#$ä\u009d0u\u0000\u001fW\u001dË\u00155Åpi»wß\u0095ö\u0004%u½Þ\u009eÅrÖ¹4[j?×\u0012\u00ad\\~\u0011®ÌJd\u001e$j90¥\u0080÷\u0010Y»Go\u0096\u0087_¥\"<gÿð}x\u0095\u0010Wý÷p\u0007õ[Á\u0012;#Nî\u0016)\u0002\u0010Ï\u008a!¥Lð\u0007Ù\tì²µ-\u00ad\u009cW\u0010î8\u0089v(i\u0090<\u0005>Æ!'©ò¾\u0010\u0010\u001d$Î¢0?úßø\u0088W¨ê a\u0010\u0004\u0082r\u0005e\u0012=Ì>t\u0083ÅÅ£\u0087I øoç\u0019Lè\u0099±\u001e¨?íÛúµÂ!/R²«Ëy |ù_»\u0095\u007fæò\u0010]oªtàí Í\u009c+À`0Ä\u0095\t@3-MÉ\u001d~ê\u007fh?r\u0091\u000e\u009b\u0081\u00926Ù\u0093ô·\u008cjY\u0083\u0014ÀEa\u0012[\u009f\u0016c\u0099\u0018±««ìü\u009aÄí»pÀ\u0007x\u0013\u008f<\u000bÿý)§\t»\u009d7\u0093E\u0018\u0018~îvLN;\u0093%@Õå÷¨\u0017H\u0096É=\u0015\u007fþ1P+\u0010I¬ÛHí+u#V#\u0096»Ë\u0091+X@ýx/K\u0006\u0017.\u0094\fxÊ\u0019\u008fï\u0093°*t\r|\u001cøè\"\u008d±9\u0015R/cÙ\u0088;#öCnÒ©º¡«ç&!°ZdÄ0X\u000e¥\u0007ÆÐ×\u008eÝju\u0006¤\u0018\u0014ªïx\u009bf¤ï0ÈG\f\u009fn\u001cOP8\b'«1\u008d»HÉÐï\u001c1ß\u007f0\u0007\u008eihÿ¡\u0085\tö\u0094è\u0086°3ÕÅùðÆj \u009c\u0003O\u008e}Ù\u0089\u009e\u0010x\u000fu\u0012RJG_®\u0005@}\u0001ÇM\u0014ð`Ùð\u0088x2e\u0097¬ÁÌ5\u0088õô\u0088\u0012\u0018yu\u001c\u0016@k\u0001uz`jôç\"F*ÌÞ\u0012òË¾æB §\rùå¾\u0002\u0084\tcNÛML~RÙ»â\u007f\u0099¼M.\u0090\u0007´ \u0003ì\u0007Ö@\u0010¯ÖI\u0001C9\u0011È\u009d\u0007§m·,\u008d\u0099 D\u0092%pgÈP\u0014\u009d[5\u0095ï\u0019Ð«Il\rÉ\u0011\u000bÊÅ\u0099Oÿ\u0096\u0017Ô\u001aC\u0010N\bøÊ»økóh\u0002\u001f\u0098¢y\u00ad\u0096Pp{xk8\u0084\u00ad\"Í\u0005G¦ø\u008dJ]\\S¤\u0092*Ã\u0004Å?R¤3D\u0085Wñ\u0012\u001bD\u008aP\u000fKÙ«ÖC?%\u0084bF\u0019L{\u0012is\u009fd¢rp\u001aß\u0016\u0019wRæ\n3\u000bþ\u009b\u001aq\u0001p\u0089\u0086 7Ä0\u000bcû\u008a\u0091Ð\u0098\u00976\u000fã\u008dê|6øÜVÀÝ/\u008cÊM}Ê-ÄÎìàª\u009eA\tÕ{|+\u00191>Wòg½Ak \u000f\u0085\u009dêÜSøF.Ë#\u0086\u0085êv'æ\u0081\u0081ÑÓSÈc)\r\u0087G!D~R0Ý$N²}\u0081\u009c/]J\u0018ã Côw\u0003ëiÏS)\u0017EÛk\u0098äjgâ\u0093ÝÅ\u0080Ä¸\u0012\u0085ìÞywÁ\u0012\u000eÜ+\u0018Ãz\u001b\u0017l\u0099ö\u0083\u0084 îL£\u009cmØI°~\rÍã\u0015\u008b \u008c\u008cåS\u009e?\u0003Ïnð$\u0015))\u0010>9\u0007Õ:Ã¸Õó~k\u008bEÓ§,>\u00102â\u0004<1µ¦\u009asï^$L\u0087\u0083\u008d(\"NEA\u0080õãç\f$ÈÚÅ¡s\u008fC¥\u009c!ý³cD\u0014oÿv+#±\u008e\u0003T5\fWØä\u009a8ÐN\u009fw\u001aS£\u007f@MØä\u0097¤\u0003\u001e\u0007KG@äËàª}ö,x\\Û¹\u008ab \u0002ÿ.Z\u001bÞ\"Ç:«*\u0095$\u0001r#WR#%½¤\u0010ÈÝ¡QÜÜdâ\u001aÐ\u0095\u009e\u008c\u0088\u009bô\u0010ät\u009cWU\u0003eÔ\u000fÔÑâæÿ §\u0010º ?\u001a\u001fÏä\u0087\u0010äÅ\u0098àØÖ\u008c\u0010È\u0095{C\u008bêPfÊ0äy¤å@\u000e\u0010+\u0083ð½7âK\u009aÏÊ\u0085\u0002\u000bºÜú0~TVÏ¯V¼%ÍÅ<7ª\u0005\u001eª\u0018qhb¿)Ïï:\u0019¨ òÃ[~\u008dí|Gh\u00974íbß¾æõè·p\u0010ït±DCè\u0092Lé\\ÕkDÍ¥R8bj\f¦Óq\u000eò\u008e\u0013T\u001e\u0007\u001f\u0082\u0006l\u0014ÄÌr&]Q\næ&*y=\u008e)OBL¨º'Ãm\u0094?«\u009c¹´ÎmW×!¹eN\u0093¦0\u0084\u0081\bûôC×Ï<f\u001a\u0080Û*v\u007f®w4Ðó\u0080ïU$\u000b\u0018\u001adî \u0081ªm5ô\u0082î\u0006êË¤\u0086\u0095\u008a\u0010bK Ï³]\u001f\u0096å¬\\Æ9;_6é¦g:ý\\ì\u001d\u008e\u0091\u0096ðp#§\u0087\u0007\fc\u0010_éOpÁÇ^\u0018\u008b\u0001ìîC\u008bfî\u0010^áÃ\u0085A\u00ad\u001ej\u0081 85j\u008b.Ë8j\u001b4ùFZ\u001e$Öcè\u0000(\u001a;:{R?{Ä~\f²\u0095û\u008aæäØ\u0095\u008c\u0015ãsì\u0001öQå\u0003èÆÝÁXx\u000bZÍÊ\u009b\u0086\u009b\u001dI\u0018\u008fxr\\cØ\u0002\u0006#Â\u009aj\u0001\u0087)\u009e\u0085+ð\u008c\u009f#}P\u0010\f\t6dªã\u001aXìW®+\u009e\u008aºq\u0010Ñ\u0087\u0000\u0097í ³¿úäH\u0004òú\u0094#8¬:¬Y±LBç\u0003üV'5£¬F\u009d\u0019ê\u00adCiÞù+$\u0095ýMôåïmÒ£óú\u0004o\u0015õ\u0006\u001eµ\u0011\u0005_\u0012\u0013Ç&w\u0019m»F(óF[\u009c;\u008dÐW§ÿ2~ì.êáº7õ\u008d»P°\u001aolõ¨úyHÃå±Gáu-ëN";
      int var24 = "ÞHþÍôn?RªPPç»\u0087\u0088\u00930Á£-6!#×ë\u001dã@%{ÙJ\u0012ìkAJHõ\u0002\u0007ð\u0089õö\u0000\b\u0080øï\u001dV \u0084.EDÑJ·ÄWÃñ#\u0018©¶i¹dÅ\u001c\u0004\u0015\u0006\u009e\u0088³©)\u007fú\u009b[\u0017#$ä\u009d0u\u0000\u001fW\u001dË\u00155Åpi»wß\u0095ö\u0004%u½Þ\u009eÅrÖ¹4[j?×\u0012\u00ad\\~\u0011®ÌJd\u001e$j90¥\u0080÷\u0010Y»Go\u0096\u0087_¥\"<gÿð}x\u0095\u0010Wý÷p\u0007õ[Á\u0012;#Nî\u0016)\u0002\u0010Ï\u008a!¥Lð\u0007Ù\tì²µ-\u00ad\u009cW\u0010î8\u0089v(i\u0090<\u0005>Æ!'©ò¾\u0010\u0010\u001d$Î¢0?úßø\u0088W¨ê a\u0010\u0004\u0082r\u0005e\u0012=Ì>t\u0083ÅÅ£\u0087I øoç\u0019Lè\u0099±\u001e¨?íÛúµÂ!/R²«Ëy |ù_»\u0095\u007fæò\u0010]oªtàí Í\u009c+À`0Ä\u0095\t@3-MÉ\u001d~ê\u007fh?r\u0091\u000e\u009b\u0081\u00926Ù\u0093ô·\u008cjY\u0083\u0014ÀEa\u0012[\u009f\u0016c\u0099\u0018±««ìü\u009aÄí»pÀ\u0007x\u0013\u008f<\u000bÿý)§\t»\u009d7\u0093E\u0018\u0018~îvLN;\u0093%@Õå÷¨\u0017H\u0096É=\u0015\u007fþ1P+\u0010I¬ÛHí+u#V#\u0096»Ë\u0091+X@ýx/K\u0006\u0017.\u0094\fxÊ\u0019\u008fï\u0093°*t\r|\u001cøè\"\u008d±9\u0015R/cÙ\u0088;#öCnÒ©º¡«ç&!°ZdÄ0X\u000e¥\u0007ÆÐ×\u008eÝju\u0006¤\u0018\u0014ªïx\u009bf¤ï0ÈG\f\u009fn\u001cOP8\b'«1\u008d»HÉÐï\u001c1ß\u007f0\u0007\u008eihÿ¡\u0085\tö\u0094è\u0086°3ÕÅùðÆj \u009c\u0003O\u008e}Ù\u0089\u009e\u0010x\u000fu\u0012RJG_®\u0005@}\u0001ÇM\u0014ð`Ùð\u0088x2e\u0097¬ÁÌ5\u0088õô\u0088\u0012\u0018yu\u001c\u0016@k\u0001uz`jôç\"F*ÌÞ\u0012òË¾æB §\rùå¾\u0002\u0084\tcNÛML~RÙ»â\u007f\u0099¼M.\u0090\u0007´ \u0003ì\u0007Ö@\u0010¯ÖI\u0001C9\u0011È\u009d\u0007§m·,\u008d\u0099 D\u0092%pgÈP\u0014\u009d[5\u0095ï\u0019Ð«Il\rÉ\u0011\u000bÊÅ\u0099Oÿ\u0096\u0017Ô\u001aC\u0010N\bøÊ»økóh\u0002\u001f\u0098¢y\u00ad\u0096Pp{xk8\u0084\u00ad\"Í\u0005G¦ø\u008dJ]\\S¤\u0092*Ã\u0004Å?R¤3D\u0085Wñ\u0012\u001bD\u008aP\u000fKÙ«ÖC?%\u0084bF\u0019L{\u0012is\u009fd¢rp\u001aß\u0016\u0019wRæ\n3\u000bþ\u009b\u001aq\u0001p\u0089\u0086 7Ä0\u000bcû\u008a\u0091Ð\u0098\u00976\u000fã\u008dê|6øÜVÀÝ/\u008cÊM}Ê-ÄÎìàª\u009eA\tÕ{|+\u00191>Wòg½Ak \u000f\u0085\u009dêÜSøF.Ë#\u0086\u0085êv'æ\u0081\u0081ÑÓSÈc)\r\u0087G!D~R0Ý$N²}\u0081\u009c/]J\u0018ã Côw\u0003ëiÏS)\u0017EÛk\u0098äjgâ\u0093ÝÅ\u0080Ä¸\u0012\u0085ìÞywÁ\u0012\u000eÜ+\u0018Ãz\u001b\u0017l\u0099ö\u0083\u0084 îL£\u009cmØI°~\rÍã\u0015\u008b \u008c\u008cåS\u009e?\u0003Ïnð$\u0015))\u0010>9\u0007Õ:Ã¸Õó~k\u008bEÓ§,>\u00102â\u0004<1µ¦\u009asï^$L\u0087\u0083\u008d(\"NEA\u0080õãç\f$ÈÚÅ¡s\u008fC¥\u009c!ý³cD\u0014oÿv+#±\u008e\u0003T5\fWØä\u009a8ÐN\u009fw\u001aS£\u007f@MØä\u0097¤\u0003\u001e\u0007KG@äËàª}ö,x\\Û¹\u008ab \u0002ÿ.Z\u001bÞ\"Ç:«*\u0095$\u0001r#WR#%½¤\u0010ÈÝ¡QÜÜdâ\u001aÐ\u0095\u009e\u008c\u0088\u009bô\u0010ät\u009cWU\u0003eÔ\u000fÔÑâæÿ §\u0010º ?\u001a\u001fÏä\u0087\u0010äÅ\u0098àØÖ\u008c\u0010È\u0095{C\u008bêPfÊ0äy¤å@\u000e\u0010+\u0083ð½7âK\u009aÏÊ\u0085\u0002\u000bºÜú0~TVÏ¯V¼%ÍÅ<7ª\u0005\u001eª\u0018qhb¿)Ïï:\u0019¨ òÃ[~\u008dí|Gh\u00974íbß¾æõè·p\u0010ït±DCè\u0092Lé\\ÕkDÍ¥R8bj\f¦Óq\u000eò\u008e\u0013T\u001e\u0007\u001f\u0082\u0006l\u0014ÄÌr&]Q\næ&*y=\u008e)OBL¨º'Ãm\u0094?«\u009c¹´ÎmW×!¹eN\u0093¦0\u0084\u0081\bûôC×Ï<f\u001a\u0080Û*v\u007f®w4Ðó\u0080ïU$\u000b\u0018\u001adî \u0081ªm5ô\u0082î\u0006êË¤\u0086\u0095\u008a\u0010bK Ï³]\u001f\u0096å¬\\Æ9;_6é¦g:ý\\ì\u001d\u008e\u0091\u0096ðp#§\u0087\u0007\fc\u0010_éOpÁÇ^\u0018\u008b\u0001ìîC\u008bfî\u0010^áÃ\u0085A\u00ad\u001ej\u0081 85j\u008b.Ë8j\u001b4ùFZ\u001e$Öcè\u0000(\u001a;:{R?{Ä~\f²\u0095û\u008aæäØ\u0095\u008c\u0015ãsì\u0001öQå\u0003èÆÝÁXx\u000bZÍÊ\u009b\u0086\u009b\u001dI\u0018\u008fxr\\cØ\u0002\u0006#Â\u009aj\u0001\u0087)\u009e\u0085+ð\u008c\u009f#}P\u0010\f\t6dªã\u001aXìW®+\u009e\u008aºq\u0010Ñ\u0087\u0000\u0097í ³¿úäH\u0004òú\u0094#8¬:¬Y±LBç\u0003üV'5£¬F\u009d\u0019ê\u00adCiÞù+$\u0095ýMôåïmÒ£óú\u0004o\u0015õ\u0006\u001eµ\u0011\u0005_\u0012\u0013Ç&w\u0019m»F(óF[\u009c;\u008dÐW§ÿ2~ì.êáº7õ\u008d»P°\u001aolõ¨úyHÃå±Gáu-ëN"
         .length();
      char var21 = 16;
      int var29 = -1;

      label64:
      while (true) {
         String var30 = var22.substring(++var29, var29 + var21);
         int var10001 = -1;

         while (true) {
            byte[] var26 = var18.doFinal(var30.getBytes("ISO-8859-1"));
            String var43 = a(var26).intern();
            switch (var10001) {
               case 0:
                  var25[var23++] = var43;
                  if ((var29 += var21) >= var24) {
                     b = var25;
                     c = new String[52];
                     i = new HashMap(13);
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)((int)(var16 << var6 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var11 = new long[12];
                     int var8 = 0;
                     String var9 = "@'¾*\u0089Üpõ¯\u0088&\u0091\u0083±[\u0091vh/^t¥@N\u007fÎ\fteh\t\u009cÉ~×\t¶\u000bÀ%\u0010ÏØv\u00846ZK\u0083\u009b\u0086á\u0015ß\u0086\r\u0010Í<a\u001f4zD·r\u0007:aQ&¦Ò_Ï\u0002\bµ×\u001c";
                     int var10 = "@'¾*\u0089Üpõ¯\u0088&\u0091\u0083±[\u0091vh/^t¥@N\u007fÎ\fteh\t\u009cÉ~×\t¶\u000bÀ%\u0010ÏØv\u00846ZK\u0083\u009b\u0086á\u0015ß\u0086\r\u0010Í<a\u001f4zD·r\u0007:aQ&¦Ò_Ï\u0002\bµ×\u001c"
                        .length();
                     byte var7 = 0;

                     label46:
                     while (true) {
                        var10001 = var7;
                        var7 += 8;
                        byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
                        long[] var33 = var11;
                        var10001 = var8++;
                        long var47 = ((long)var12[0] & 255L) << 56
                           | ((long)var12[1] & 255L) << 48
                           | ((long)var12[2] & 255L) << 40
                           | ((long)var12[3] & 255L) << 32
                           | ((long)var12[4] & 255L) << 24
                           | ((long)var12[5] & 255L) << 16
                           | ((long)var12[6] & 255L) << 8
                           | (long)var12[7] & 255L;
                        byte var52 = -1;

                        while (true) {
                           long var13 = var47;
                           byte[] var15 = var5.doFinal(
                              new byte[]{
                                 (byte)((int)(var13 >>> 56)),
                                 (byte)((int)(var13 >>> 48)),
                                 (byte)((int)(var13 >>> 40)),
                                 (byte)((int)(var13 >>> 32)),
                                 (byte)((int)(var13 >>> 24)),
                                 (byte)((int)(var13 >>> 16)),
                                 (byte)((int)(var13 >>> 8)),
                                 (byte)((int)var13)
                              }
                           );
                           long var55 = ((long)var15[0] & 255L) << 56
                              | ((long)var15[1] & 255L) << 48
                              | ((long)var15[2] & 255L) << 40
                              | ((long)var15[3] & 255L) << 32
                              | ((long)var15[4] & 255L) << 24
                              | ((long)var15[5] & 255L) << 16
                              | ((long)var15[6] & 255L) << 8
                              | (long)var15[7] & 255L;
                           switch (var52) {
                              case 0:
                                 var33[var10001] = var55;
                                 if (var7 >= var10) {
                                    f = var11;
                                    g = new Integer[12];
                                    Ŏ = d<"l">(18059, var16 ^ 7851167298464058347L);
                                    Ƈ = d<"l">(9790, var16 ^ 1317669453513943897L);
                                    ñ = d<"l">(27466, var16 ^ 6841156278963938854L);
                                    Ƶ = d<"l">(19575, var16 ^ 2189993596684960017L);
                                    î = d<"l">(13547, var16 ^ 1298303315188644229L);
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)((int)(var16 << var1 * 8 >>> 56));
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long var2 = -9169481577174605688L;
                                    byte[] var4 = var0.doFinal(
                                       new byte[]{
                                          (byte)((int)(var2 >>> 56)),
                                          (byte)((int)(var2 >>> 48)),
                                          (byte)((int)(var2 >>> 40)),
                                          (byte)((int)(var2 >>> 32)),
                                          (byte)((int)(var2 >>> 24)),
                                          (byte)((int)(var2 >>> 16)),
                                          (byte)((int)(var2 >>> 8)),
                                          (byte)((int)var2)
                                       }
                                    );
                                    long var50 = ((long)var4[0] & 255L) << 56
                                       | ((long)var4[1] & 255L) << 48
                                       | ((long)var4[2] & 255L) << 40
                                       | ((long)var4[3] & 255L) << 32
                                       | ((long)var4[4] & 255L) << 24
                                       | ((long)var4[5] & 255L) << 16
                                       | ((long)var4[6] & 255L) << 8
                                       | (long)var4[7] & 255L;
                                    byte var41 = -1;
                                    j = var50;
                                    return;
                                 }
                                 break;
                              default:
                                 var33[var10001] = var55;
                                 if (var7 < var10) {
                                    continue label46;
                                 }

                                 var9 = "Ü4\u001e.ãÜ\u0086A-?bfáö~í";
                                 var10 = "Ü4\u001e.ãÜ\u0086A-?bfáö~í".length();
                                 var7 = 0;
                           }

                           byte var40 = var7;
                           var7 += 8;
                           var12 = var9.substring(var40, var7).getBytes("ISO-8859-1");
                           var33 = var11;
                           var10001 = var8++;
                           var47 = ((long)var12[0] & 255L) << 56
                              | ((long)var12[1] & 255L) << 48
                              | ((long)var12[2] & 255L) << 40
                              | ((long)var12[3] & 255L) << 32
                              | ((long)var12[4] & 255L) << 24
                              | ((long)var12[5] & 255L) << 16
                              | ((long)var12[6] & 255L) << 8
                              | (long)var12[7] & 255L;
                           var52 = 0;
                        }
                     }
                  }

                  var21 = var22.charAt(var29);
                  break;
               default:
                  var25[var23++] = var43;
                  if ((var29 += var21) < var24) {
                     var21 = var22.charAt(var29);
                     continue label64;
                  }

                  var22 = "ÐT$fe9¤Ý\u0093¦Ò\\Â\u001af\u00818qÉèÃª\u0016Yò2ã\u0099ù>ØÆ!\u008cá\u008cüË[Ý\u008c\brÜ2X«\u0091\"ý\u0019wÎh#\u0099ï5\u0093½Ð\u0013\u001c5j{¼\u009f_Q&\u0099\u0094";
                  var24 = "ÐT$fe9¤Ý\u0093¦Ò\\Â\u001af\u00818qÉèÃª\u0016Yò2ã\u0099ù>ØÆ!\u008cá\u008cüË[Ý\u008c\brÜ2X«\u0091\"ý\u0019wÎh#\u0099ï5\u0093½Ð\u0013\u001c5j{¼\u009f_Q&\u0099\u0094"
                     .length();
                  var21 = 16;
                  var29 = -1;
            }

            var30 = var22.substring(++var29, var29 + var21);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 10402;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_94718C", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_94718C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23128;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_94718C", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         g[var3] = var15;
      }

      return g[var3];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_94718C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      } else {
         Object var5 = k[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 20;
               case 1 -> 47;
               case 2 -> 14;
               case 3 -> 9;
               case 4 -> 51;
               case 5 -> 25;
               case 6 -> 22;
               case 7 -> 37;
               case 8 -> 19;
               case 9 -> 41;
               case 10 -> 52;
               case 11 -> 59;
               case 12 -> 38;
               case 13 -> 34;
               case 14 -> 16;
               case 15 -> 54;
               case 16 -> 57;
               case 17 -> 31;
               case 18 -> 55;
               case 19 -> 32;
               case 20 -> 50;
               case 21 -> 2;
               case 22 -> 17;
               case 23 -> 4;
               case 24 -> 39;
               case 25 -> 28;
               case 26 -> 6;
               case 27 -> 8;
               case 28 -> 11;
               case 29 -> 60;
               case 30 -> 29;
               case 31 -> 45;
               case 32 -> 49;
               case 33 -> 62;
               case 34 -> 36;
               case 35 -> 21;
               case 36 -> 23;
               case 37 -> 12;
               case 38 -> 46;
               case 39 -> 18;
               case 40 -> 1;
               case 41 -> 27;
               case 42 -> 26;
               case 43 -> 5;
               case 44 -> 63;
               case 45 -> 40;
               case 46 -> 13;
               case 47 -> 53;
               case 48 -> 44;
               case 49 -> 56;
               case 50 -> 0;
               case 51 -> 35;
               case 52 -> 43;
               case 53 -> 61;
               case 54 -> 3;
               case 55 -> 7;
               case 56 -> 10;
               case 57 -> 48;
               case 58 -> 42;
               case 59 -> 30;
               case 60 -> 15;
               case 61 -> 58;
               case 62 -> 33;
               default -> 24;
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

            l[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      k[0] = "\u0014i~\u0014\u0010w\bs|H\nc\u0018p7Y\u000ek\u001eum\u0014\u000bo\u000bw7Ƨ";
      k[1] = "bR\u0012q\u001dP~H\u0010-\u0007DnK[<\u0000Wh\u000e\u0006:\u001bQdN\u0012q<Q\u007fI\u001b8<@yT\u001c1\b";
      k[2] = "\u0006&\u0001\r^\u001e\u001a<\u0003QD\n\n?H@C\u0019\fz\u0015FX\u001f\u0000:\u0001\r\u007f\u000e\u001d \u000fMK";
      k[3] = "7i \u001f\u0001N\u001eP<\u0005\u0003\u0012\u0004D,\u0006H\u0003\u0003W*C\u0015\u0005\u0018Q&\u0003\u0001N?@;\u0019\u000f\u000e\u000b\u001e";
      k[4] = void.class;
      l[4] = "java/lang/Void";
      k[5] = "77qP@d+-s\fZp;.8\u001d]c=ke\u001bFe1+qPp~7)s\u001f\\B=1b\u0017\\v";
      k[6] = "CcQ\fa%Hl@C\u000b&\\`K\b";
      k[7] = double.class;
      l[7] = "java/lang/Double";
      k[8] = "?#g{\\<?#p'P3%hp9P&\"\u0019 `\u0005`";
      k[9] = "]\u000e0\u0005'mA\u00142Y=yQ\u0017yH9qW\u0012#\u00054h[R1N4lG\u000e2\u00058wV\t;N{U]\u0018\"G0";
      k[10] = "Wp\u0018yd1~I\u0004cfmd]\u0014`-|cN\u0012%pzxH\u001eed1_Y\u0003\u007fjqk\u0007";
      k[11] = "!\u000fj\u0012E@=\u0015hN_T-\u0016#_XG+S~YCA'\u0013j\u0012y@#\u001fhNdP:\tdRP";
      k[12] = "WWWqXkKMU-B\u007f[N\u001e<Fw]KDqKnQ\u000bE6\u0004iQKT0]0oL^;Ei{J^+OpLmQ1Nr]Wr>Y{";
      k[13] = "U\u0010\u0002\u0016\"\u0000^\u001f\u0013Y_\u0018M\u0018\u001a\u0010";
      k[14] = "N \u0005\u0010!FR:\u0007L;RB9L]?ZD<\u0016\u00102CH|\u0004[2GT \u0007\u0010>\\E'\u000e[}~N6\u0017R6p@&\u0007Y<AX";
      k[15] = ".:]\u001075%5L_[6+7N\u0010w";
      k[16] = boolean.class;
      l[16] = "java/lang/Boolean";
      k[17] = "KG/i?{UO5&RaMJ<kegNH*";
      k[18] = "r\n~\u0001;#l\u0002dNX7h";
      k[19] = long.class;
      l[19] = "java/lang/Long";
      k[20] = "TI|\u007f|@HS~#fTXP52b\\^Uo\u007foER\u0015}4oANI~\u007fmZVVz?j\u001bZI|\u007fGA^VI4hPI^u2k";
      k[21] = ":$tEq.$,n\n\u0017:#-OE/";
      k[22] = "H\bz\u007f\u0013QC\u0007k0r_H\foj";
      k[23] = "m\u0016\u001d\u00051kf\u0019\fJVis\u0012\f\u0001m";
      k[24] = int.class;
      l[24] = "java/lang/Integer";
      k[25] = "UwszEVUwd&IYO<d8ILHM5b\u0010\u000f";
      k[26] = "E\u001eia!zE\u001e~=-u_U~#-`X$/}x+";
      k[27] = "\u0014\u0011e\u0000\nx\u0014\u0011r\\\u0006w\u000eZrB\u0006b\t+ \u001bV";
      k[28] = "ksL}cFwiN!yRgj\u00050}Zao_}x^tm\u00056gVjuX}vRid\u0005Ռ";
      k[29] = "$;\r/\u001b{:3\u0017`fz/9\u0010";
      k[30] = "\u001e\f \u001c`\u000f\u0002\u0016\"@z\u001b\u0012\u0015iQ}\b\u0014P2F{\u0016\u0002P\u0013[\u007f\u001f\u0003";
      k[31] = "wjq-\u0016\u001bwjfq\u001a\u0014m!fo\u001a\u0001jP77H";
      k[32] = "dD/\u0000\n*zL5Ow:z";
      k[33] = "h\n*9\u000b\u001fh\n=e\u0007\u0010rA={\u0007\u0005u0m&V";
      k[34] = "8$nfG_8$y:KP\"oy$KE%\u001e,{\u0012";
      k[35] = "\f.\u000fK8J\f.\u0018\u00174E\u0016e\u0018\t4P\u0011\u0014NW`\u0013";
      k[36] = "\"\fGvg'\"\fP*k(8GP4k=?6\u0004l<";
      k[37] = "p-\u000e<~r{\"\u001fs\u001cqt+";
      k[38] = "Wpki\u0002[Kji5\u0018O[i\"$\u001cG]lxi\u0019CHn\"ɮ";
      k[39] = "8w\u00108@\u000e8w\u0007dL\u0001\"<\u0007zL\u0014%MV#\u001bV";
      k[40] = "\u0001R)8L\u0001\u001fZ3w/\u0015\u001b\u0017\u001a7\u0016\u0006\u0012";
      k[41] = "4GC \n\u0000*OYom\u0001;TT5K\u0007";
      k[42] = "\u0012\u00169\u0004\"J\u0019\u0019(KON\u0019\u0005\u001c\u0000}S\u001d\u0019,\u0000";
      k[43] = "z\u0000Y+\"\u0011q\u000fHd_\u0004c\u0015J'";
      k[44] = "|?~T\u000f\u0003|?i\b\u0003\ffti\u0016\u0003\u0019a\u0005;IRS";
      k[45] = "n9QCL\u0003r#S\u001fV\u0017b \u0018\u000eR\u001fd%BC_\u0006heq\u0001Q\u0014`'E";
      k[46] = "\u0016H}ma_\u0016Hj1mP\f\u0003j/mE\u000br?p8";
      k[47] = "9O|\u001c\u000f\r%U~@\u0015\u00195V5Q\u0011\u00113So\u001c\u001c\b?\u0013nF\u0014\u0014%\u0013XZ\u001c\f\u0003Ir^\u000e";
      k[48] = ":\b[r\u0016B&\u0012Y.\fV6\u0011\u0012?\b^0\u0014Hr\rZ%\u0016\u00129\u0012R;\u000eOr\u0003V8\u001f\u0012Ŀ";
      k[49] = "1Ss\r\u001ff1SdQ\u0013i+\u0018dO\u0013|,i6\u0014K6";
      k[50] = "ZbTAg\u0016ZbC\u001dk\u0019@)C\u0003k\fGX\u0011W9F";
      k[51] = "d?\u0013Y69x%\u0011\u0005,-h&Z\u0014(%n#\u0000Y-!{!ZՊ";
      k[52] = "_~";
      k[53] = " D\u0017N\u0000\u007f D\u0000\u0012\fp:\u000f\u0000\f\fe=~RRT!";
      k[54] = "r\f\u0015`\u00065n\u0016\u0017<\u001c!~\u0015\\-\u0018)x\u0010\u0006`\u00150tP\u00178\u0011.i\r\\ \u00114j\u0011\u0000%Z\u0005k\u001b\u001c:$!~\u0015\u0017:";
      k[55] = "K9\u0001\u001atWK9\u0016FxXQr\u0016XxMV\u0003G\u0001 \b";
      k[56] = ">?d*=d>?sv1k$tsh1~#\u0005\"3g8";
      k[57] = "q\u0012Y\u001e~<q\u0012NBr3kYN\\r&l(\u001c\u0003#f";
      k[58] = "N[?q7&N[(-;)T\u0010(3;<Sazjn}";
      k[59] = "\u0010U#\u0019T\f\u0010U4EX\u0003\n\u001e4[X\u0016\roe\u0004\n]";
      k[60] = "!X#S't=B!\u000f=`-Aj\u001e9h+D0S<l>Fj\u0018#d ^7S2`#Oj\u0091";
      k[61] = "}\u001bQB-fa_PEQO\r\u0013\u000e\u001a,e7\u0003N\u001e,\u000b";
      k[62] = "-$whAxun Pë\u0003/x%1_lxwz5";
      k[63] = ">\"QFmY`o\u0017\u000f\u0012\nk>1\u0003x8j.\u0016\u001ft\f|RUG/\tvj\u001a\u0000.X\u0007iW\u0002s\u0003;2\f\f.c";
      k[64] = "qf7K\u00181.e1A`>$<0I'.Md2G\u0000)!i=H\u0018@qf7K\u00181.e1A`";
      k[65] = "[`P\u0019{3\u0006uR\u0006\u001f$Rc\u000e\u0010s\u0016\u0006'TM\u001f%@!\u0000\u0013mxU#\u001fw#>\\\u007f\u0007\u001b.1Sgn";
      k[66] = "}\nf\rI\u0016p\u0011 \u00004\u0001p\f\"\u000eo\u0001jp=\u0015\t\u000bqOe\u0007Y\u0013\u0016";
      k[67] = "KWO\u000b|\u0004E\u0017\u0018\u000e\u0015\u0017ARS\u001eyo\u0014VK\u0013|\u0003\u0019YD\u000b\u0015\u0005HLN\u001ds\nBBIs";
      k[68] = "vm\u0016R\u0017\u0016.+\u0010MTn̴S\u0016\u0011X^=8\u0017V\u0005\u0001!S";
      k[69] = "B\f\";-W\u001aFu\u0003ԥ,BZr>iU\u0012Sp}";
      k[70] = "GJO(\u0013\f\u001f\u0000\u0018\u0010ӗwG\u001c\u001f-W\u000e\u0017\u0015\u001dn";
      k[71] = "G\nI\u0006'.\u001e\u000f\u0010Y@*I\u0013\u0016R)&p\u001d\u0016B-@D\u0014\u0017Y.&K\u001e\u0019^@";
      k[72] = "q\b\u0006v\u0005k)BQNȟ\u0010sTT/\u001b\u007f$[\u000b+";
      k[73] = "\u001c|A<KK\u0013|\u0014{.^,)E.O\u0003\u0015sM=\u001er\u001dyM&_KGq^w.";
      k[74] = "dH\u0001!he<\u0002V\u0019\u0558\u001ef\u0014Sxvq1\u001b\f|";
      k[75] = "x?V+I\u0019!:\u000ft.\tx%\u0010\u007fi\u0019\u0011+\rwH\u0019w$\u0007yOwx?V+I\u0019!:\u000ft.";
      k[76] = "\rih8\u001eZLnn$&A]vs3Js\t7/h\u001f$^z,;D[\u000ez-=&";
      k[77] = "\u001c7~o\u0012&G;ryjc\u0006lxe\u0010\u007f\u0011kah\u0006]\u001er\u0013n\u0010&\u0005wic\u000b`\b\nx\u007fTj\npud\u0012gw";
      k[78] = "v?zFne.u-~ž\u001e!j.\u0004tb!olE";
      k[79] = "znPjI\u001cj.Tj'Cf+UpKq4f\u000b+'\\f8\fsC\u001fzk\f\u0017";
      k[80] = "\tB&\u0011\u0001F\u0015\u00100\fzF\u0006LT\u001d\n\u0010\u0005B+M\n\u0011\u0003 >\u0013\u001fI\u0004F1\u0019\u0011Nj";
      k[81] = "YU~\u0017o$_L$\u0012_4\u0000Y<\u001f:8\u0000N/\u0016_i\u0019Q&\u001b3d\u0016^>r`2^Wv\u0003f+\u0004RF";
      k[82] = "\b1\ngF8P{]_ӼC\nmX>X,]b\u0007:";
      k[83] = "W~@)_\u001e\u0003/P{oM: H|\u000e\u0010\u0003z@o_a\u000bp@t\u001eXQxS%o";
      k[84] = "J\u0006O3\"\u0000\u0012L\u0018\u000bϳ{JP\u001f6f\u0002\u001aY\u001du";
      k[85] = "\u000f\u0016sZR%\u001c\u0017vT8:\u001f\u0011\u0016\u000bH}\r\u000fi[H|\u000bmx\u0015\u0007-\u0000\u0012(\u0015\u0006+b\u0003fZW \u001dSf[QB";
      k[86] = "r=I>Cq%4\u001a4S\u0017.i\f.I{\u001c9Lq\u0011\u00171i\u001fwJsruLw.";
      k[87] = "6gz\u0003\u000bDn--;ź?61*\u0006OFf8(E";
      k[88] = "ox\u0018U\u001fH%?\u000bZ%Kx{-AAYx\u0007\u001dX\u001aKwxMX\u001bM\u0015";
      k[89] = "fc\u0017!\u001eM'd\u0011=&V6|\f*Jdb=Pq\u001c35pS\"DLepR$&";
      k[90] = "\r7qb|\u000f\u001d*0e\u001f\u0012\u0000),~s Wkv!#w\fi))|\u0019\u000134\"\u001f";
      k[91] = "X\nY=[k\u000f\u0003\n7K\r\fJ\u001d$Rva]\u0010rYo\u001e\r\u0010s_\r\u000bS\u0005+Xk\u0004Y\u000b,6";
      k[92] = "\u000f\u0010dg\u007f\u000fJ\u0001y*G\n\u0019\rjW)\u001cK\u0012t(y\u001cJ\u0014\u0016";
      k[93] = "nu\u0018-%}6?O\u00153\u00067yKkgj-!\u000fiZdi}\r(6~19\u000f\u0015";
      k[94] = "6\u001b4/\u001f\u0000l\u0013'~nCj\u00029'\u0005T\u0007\u0006=1\u0007\t}\u0000c$\n9{\u001a\"'^C}D7*n\bf\u0013<?WRn\u0000mN";
      k[95] = "U\rB8*0\u000eSG84Y\t[]c45;\u000b\u0010:bY\f\n\u0010x93Q\rNiS";
      k[96] = "\u001b\u0016N)ay\u001cATr\u001a:H\u001fOnf-_+Cif!C\u001fU\u0015%y\u0018\u001a_-j>\u0019K..'<D\u0010\u0012u|2\u0019p";
      k[97] = "^n5J\\#\u001b\u007f(\u0007d Lx\u0001\u0017\u0014<%i'\u001f\u0002.Cf-\u0011\u0005@";
      k[98] = "a\u0006WN\u001e\u001a9\u0014\u0007VyDx\u0001\u0010@\u0005B~l\u0011D\u000b\u0015<\u000fTU\u0016X\u0004";
      k[99] = "~\u0012q\bY\u0019nRu\b7FbWt\u0012[t0\u001a(J7C3\u001ao\u001f]\u001e4D~u";
      k[100] = "_Sg=sNQ\u001308\u001a_QVm9\u001a\u001e\u0001Qa%&EZ_<E";
      k[101] = "D`a\u0007#\u001d\u001a6$Y@\u0000O{y[,2\u0012<#\u0004@\\\u001f7)N+]XjvR@\u0005@:b_8\u0015]{e<";
      k[102] = ")\u0015TQ(3q_\u0003iɏH+I\u0006\b6'|FY\f";
      k[103] = "[\u001f\u0018O&t\u0003UOwԨ\u000f\u0003M\u0001\u0015\"f\u001f\u001f\u0017\b";
      k[104] = "C!\bf-\u0007\u001bk_^ª|A}Z?3\u0013\u0016r\u0005;";
      k[105] = "b~[_(n:4\fgѩ\u0015b(\u000bZll2!\t\u0019";
      k[106] = "A[p\u00106\u001b\u0000\u001e#I4d\u001d\ra\u0011=\b/Y$@cYx\u0000!@!\u000e\u0012]&\u001e0d";
      k[107] = "\u0003_\u0017\u0002WC\u000e\u0005\n\t4H\u000f\u001f\u0012UXzS^K\u00024J\u0007\u001f\u0017\u000eTI_\rK2";
      k[108] = "#FuQOD{\f\"iД?!\u001a'\bQPv\u0015x\f";
      k[109] = "2$E\u0005\fWjn\u0012=ӌ,jjIE\u001aGd*\u001e@";
      k[110] = "\u0019\u001e\u001cF^p\n\u001f\u0019H4m\u0019\u0000\u001e\u0007Y\u0017\u001a\u0015F\u0016VhJ\u0015G\u00104y\u0004Z\u0016\u001bK)\u0004[\u0010y";
      k[111] = "\n2RRQ9Td\u0017\f2$\u0001)J\u000e^\u0016\\h\u0011S2-\tjP\fN-\f(\u0011i";
      k[112] = "H,\u000e\"(IU=O+\u0016MZ:^|z\u007f\u000b{\u0001!'(\u0006'Wzg\u0011\\/D+\u0016\u0013\n:_{*HQ4\u0002\u001b";
      k[113] = "\u001f)?\u0014&\u0019\\w0\u0018CN\u001b6(\u001c8#\f;~\u0017!\\\\;\u007f\u0011CI\u0002.'\u0016%F\b  x";
      k[114] = "b\nBxRF:@\u0015@ú=4AL\u007fGZ'@Iq";
      k[115] = "Sp\nUF#ZsNA'<C~IR`,*vQ\u0000]'VvTB\u001cBSp\nUF#ZsNA'";
      k[116] = ")\u0014*0>U4\u0011},NՉ[M~5.XkI=`#O";
      k[117] = "-v$)\u000f\u0010u<s\u0011Ѵk/*vp\u0011\u0004x%)t";
      k[118] = "1\u000eac\\7rPno9h!\u0010\u007fhUZqP 09w!\u0003&k]4=P&\u000f";
      k[119] = "\u0000\u001fJ\u000b4\u0018\u0013\u001eO\u0005^\u0010\u0000\u0018hN\u0012\u0012\u0003\rRP\"\u007f\u0003\u0014\u0010[<\u0000S\u0014\u0011]^\u0011\u001d[@V!A\u001dZF40\u000fR\u000bMK`\u000fS\r/";
      k[120] = "P31r\f\u0010C24|f\u0016F\u000515\u001a\u0006=\"4(\u0000\u0019[->&\u0007w";
      k[121] = "7.{r\"ogq`nEn1+|{\u0002~X/='>z2r:y/\u00107.{r\"ogq`nE";
      k[122] = "q\u001b?\u0001c\"+\u0013,P\u0012e)\u001e+\rUu@\u001ajQiq*Gm\u000fx\u001bq\u001b?\u0001c\"+\u0013,P\u0012";
      k[123] = "r\u0017\\Bkb,Z\u001a\u000b\u00147&\u001b9\u0013p%&g\t\n+7)\u0018Y\n*1K";
      k[124] = "62y\u000eH\u0014&r}\u000e&K*w|\u0014Jyx:#M&\\z3l\tI\u0014vbws";
      k[125] = "\u001e#\n\u0002Zs\u001ef\u0011\n\u001c\u001cHw\u0015jHwDw\u00152\u0018&\u0018zWLOcGcW2";
      k[126] = "R\u0007Etd`\nM\u0012LΚ\u001bRQ\u0015q b\u0002X\u00172";
      k[127] = "\u00112TTk+\u000f%Y]\u0014t\u0015!OCC#J|\u0014/r}\fwHW,+I)";
      k[128] = "\u000e\u0005\u0019n\tU\u0012A\u0018iuϙ~\u0001\u001d-\u0019]DBC\"\u00158";
      k[129] = "\u007ft\u0000WVs|,\u0012\u000bj|um'N\u0010r~~|\u0003\u000bzy`EY\u0003i(\u0011";
      k[130] = "pplFnx/sjL\u0016e+3|M{W%*kD\u001653-v@z8<\"n)";
      k[131] = "\u001aD\t-}Q\u0017_O \u0000D\u001cBp%LF\u001fWJ;|+\u001fN\b0bTON\t6\u0000E\u0001\u0001X=\u007f\u0015\u0001\u0000^_n[NQU >[OW7";
      k[132] = "@h^X\u0002\rV.\u0010^f\nU.\u0001\u0005\n8\u0007iXRWo\\-_\f\u0002\u001d\u00018]\u0013f";
      k[133] = "M\u007f#2r\u007f\u00155t\nʛ\u0004O#qklk\u0018,.o";
      k[134] = "\u0002^LklVZ\u0014\u001bSՋ-\u0000\u0002\u001e2rBW\rA6";
      k[135] = "S\u0013yN}L\u000f[b\b\u0005ՙ1\u000bfN~JI\u001b{\u000fy)";
      k[136] = "?E\u0019\u001f\u0015y#\u0017\u000f\u0002nh;_k\u0013\u001e/3E\u0014C\u001e.5'";
      k[137] = "&\u001cz6\u0012\u00125\u001d\u007f8x\u0018-\u001bex#\u00187gzcE\u0012,X\"q\u0015\nK";
      k[138] = "DZ;s\f5_\r:*=Em\u007f\u0001MTbK\blvO5JQ";
      k[139] = "\u0017:4;IQ\u001e9p/(T\t6e\u000fAT\u0013=\n=M\u000f\u00145v=HMUP";
      k[140] = "m\u001d\u000eZp43KK\u0004\u0013)f\u0006\u0016\u0006\u007f\u001b;FHP\u0013,7K\r\u000byq0\u0015\u001ca*u2\n\u001b\u0007}|a\u0000\u000ba";
      k[141] = "\u0011q\u0001\u001e5\u000b\r#\u0017\u0003N\u000f\u0017k\u000f\rN\b\u0012v\u0015\u0012(\u0007\u0018x\u0012|";
      k[142] = "\u001f\u0000=\f\u0018\u000f\u0006\u0003.\u001b&\u0007e\t?\u001cG\u0017\\S7\u000f\u0016f";
      k[143] = "s\u000e\f)\u0017K+D[\u0011Љ0y_\u000ep\u0019\t#W\u001d!hZ([\u0001\u007f\u000eU\"U\u0006\u0011S\r4_\u0007-\bV:\u0002g";
      k[144] = "MFp3r`\u0015\f'\u000bƜ\u001bO\u001a\"jlt\u0018\u0015}n";
      k[145] = "={$u\nHe1sMҡ3m1q?\bI`*72";
      k[146] = "|Os%\u001db$\u0005$\u001dƺ\u0019|\u0019# Y`,\u0010!c";
      k[147] = ";[e}\u0014\bsW4fn\u00003\n<k\u0007\u0003I\u0006a<\u0015\r#[fb\u0004g";
      k[148] = "R\u000fAE2\u0002N]WXI\u0013L\u0016S''\u001b\u000e\u0002QXw\u001b\u000f\u00043I9T^\u000fL\u00199UXm";
      k[149] = "Viv\b`!\u0015u%\b\u0004*AxBM~$Jk\u0019\u0000e,Mu Zm?\u001c\u0004";
      k[150] = "J@u/iQ\u0012\n\"\u0017ʪ*H\u001c'vwE\u001f\u0013xr";
      k[151] = "&^Fv\u0011t8IK\u007fn+\"M]a9||\u001a\u0005\r\u0016\u007f|\u001a]o\u000092\u001c";
      k[152] = "\u0013_x\fQ\u001dK\u0015/4՞f\u0015\fhX\u0016\u0018T\u000bnD";
      k[153] = ".O*v<\u0004k^7;\u0004\u001d8G?8ign\u001f$'d[5D*z\u0004";
      k[154] = "FN/H?;\u001e\u0004xpѹ@\u0010\u0005!O*'\u0003\u0004$A";
      k[155] = "{\u001d\u000616#:XUh4\\'K\u00170=0\u0015\u001fRacfBFWa!6(\u001bP?0\\";
      k[156] = "\u0011Ze\u0014ZxA\u0005~\b=f\u0018GA\u0019Yz\u0013;\u007fL\f|\u0014Q\"KRm~";
      k[157] = "\u001e'@_+WFm\u0017gȳ,\u001ap\u0013\u0002d]\u001ciI\u0007";
      k[158] = "\fUtO\u000feF\u0012g@5f\u001bV\\_D\t\u0018Z ]WvHZ![5";
      k[159] = "(=y;}$pw.\u0003Ո_(k)>9&xb+}";
      k[160] = "RM(\u0010w\u0019\u0001H:\u001db}\u000e\u001c6\u0014b\u0011<O{D>}\u001aH/\tkG\n\b+\t\u0005";
      k[161] = "\u0004\ta\u0012z\\\\C6*Ҁ'\u0004_1\u0017>^TV3T";
      k[162] = "^Hh\u000bvfB\u001a~\u0016\rdYGs\u0013\r4\u0000V{\t1o[X&i";
      k[163] = "37.Pm}>,h]\u0010\u007f%1\u0010L`87/o\u001c`91M~R/h:2.R.nX#`\u001d\u007fe's`\u001cy\u0007";
      k[164] = "\u007f?Lnvv~lB:\u001df\u007fuHl{q^nWlXlfkSz\u001dag0Hdaabr\t\u0001";
      k[165] = "vF_\u000f;8.\f\b7ǌC.\bSO-( H\u0004J";
      k[166] = "\t\"Hh\u0013`^-\u0017lrt]27`\u0017bn/\nh\u0018k]N\u001bi\u0017i^(\u0014c\u0019n0w\u001d0\u0013n_ \u0012o\u0017\u000f";
      k[167] = "\u001ceS\u0011*%D/\u0004)ϧ^\u001e9\u0001H41I6^L";
      k[168] = "00|bZV&v2d>Z)g'4i\u000fy6\u007fXA^x3}9\\O9:";
      k[169] = "{mF>I`#'\u0011\u0006Ω\u001b{;\u0016;\rb+2\u0014x";
      k[170] = "\u001azI\u001e4B\u000fg@F\u000f\u0007\u001f`BZ\u000fN\u0004hEW6\u0014\f{\u0014&4B\u0019`D\u001ao\u0019\u0017=$";
      k[171] = "ZXZ$88CUG>V#O2]%)=[\u0003C2$4";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4]);
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     k[var4] = var13;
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
               var12 = D(1617080557566322L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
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
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(1617080557566322L, 0L);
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
                     k[var4] = var19;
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
               var23 = D(1617080557566322L, 0L);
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
         if (var8 != 'O' && var8 != 'H' && var8 != 253 && var8 != 'G') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'j') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 206) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'O') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'H') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 253) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_94718C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
