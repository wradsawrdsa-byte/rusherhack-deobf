package org.rusherhack.client.impl;

import java.awt.Color;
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
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class Module_A27211 extends ToggleableModule {
   private final BooleanSetting ч;
   private final BooleanSetting ӌ;
   private final BooleanSetting Ρ;
   private final BooleanSetting ɺ;
   private final EnumSetting<Enum_342ACA> ȉ;
   private final BooleanSetting Ƴ;
   private final BooleanSetting ƿ;
   private final BooleanSetting т;
   private final BooleanSetting ʍ;
   private final BooleanSetting ʮ;
   private final BooleanSetting ʳ;
   private final ColorSetting Ɖ;
   private final BooleanSetting ԙ;
   private final ColorSetting Ӊ;
   private final ColorSetting ո;
   private final BooleanSetting Ζ;
   private final BooleanSetting ơ;
   private final ColorSetting Ʒ;
   private final ColorSetting ͱ;
   private final BooleanSetting ρ;
   private final BooleanSetting Ը;
   private final ColorSetting Û;
   private final BooleanSetting Ҭ;
   private static final long a = C_D10D50.a(-6802132888842420463L, 2217378992884110632L, MethodHandles.lookup().lookupClass()).a(105048249913368L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[128];
   private static final String[] k = new String[128];

   @Override
   public String getMetadata() {
      long var1 = a ^ 50341510833734L;
      long var10001 = 2341228154189019860L;
      var10001 = 2341425410335237252L;
      return this.ȉ.getDisplayValue();
   }

   public Module_A27211() {
      long var1 = a ^ 113671219091268L;
      int var10024 = 29258;
      long var10025 = 9116283842762581014L ^ var1;
      short var262 = 16983;
      long var10026 = 3668708842718073885L ^ var1;
      var10026 = 5868336637551182648L;
      super("Borders", "Shows chunk and region borders", ModuleCategory.RENDER);
      short var276 = 27286;
      long var10027 = 1226874451331136708L ^ var1;
      var10027 = 5865616843983491419L;
      String var277 = ItemUtils.$("YLevel");
      short var289 = 30730;
      long var10028 = 3605625606928313934L ^ var1;
      var10028 = 5871814745052277300L;
      String var290 = InputBuilder.$("Render position");
      var10028 = 5865056561079912706L;
      this.ȉ = new EnumSetting<>(var277, var290, Ϛ.VOID);
      short var263 = 30639;
      var10026 = 7296808444787565055L ^ var1;
      var10026 = 5865616843983491419L;
      String var264 = ItemUtils.$("Chunk");
      short var280 = 6657;
      var10027 = 4266808193080282176L ^ var1;
      var10027 = 5871814745052277300L;
      String var281 = InputBuilder.$("Current chunk border");
      int var293 = 4 ^ 5;
      int var10029 = 4 ^ 5;
      var10028 = 5871483279301492689L;
      this.ԙ = new BooleanSetting(var264, var281, Boolean.valueOf((boolean)var293));
      var10024 = (short)31630;
      var10025 = 7553997049880554960L ^ var1;
      var10025 = 5865616843983491419L;
      String var252 = ItemUtils.$("Color");
      short var267 = 17949;
      var10026 = 2958074841871257666L ^ var1;
      var10026 = 5871814745052277300L;
      String var268 = InputBuilder.$("Color of the border");
      var10026 = 5868228935925328485L;
      Color var285 = Color.RED;
      int var294 = d<"y">(29411, 2912585626513643039L ^ var1);
      boolean var300 = true;
      var10028 = 5870206665025297147L;
      this.ո = new ColorSetting(var252, var268, ColorUtils.transparency(var285, (int)((Color)var294)));
      int var10023 = 23160;
      long var253 = 3458759286056782909L ^ var1;
      long var254 = 5865616843983491419L;
      String var241 = ItemUtils.$("Fill");
      var10024 = (short)12257;
      var10025 = 4900773139569670588L ^ var1;
      var10025 = 5871814745052277300L;
      String var256 = InputBuilder.$("Fill the border");
      int var271 = 2 & 5;
      boolean var295 = true;
      var10026 = 5871483279301492689L;
      this.ơ = new BooleanSetting(var241, var256, Boolean.valueOf((boolean)var271));
      int var10022 = 8989;
      long var242 = 6154409018761344340L ^ var1;
      long var243 = 5865616843983491419L;
      String var230 = ItemUtils.$("Outline");
      var10023 = (short)12503;
      long var257 = 1983806282943817361L ^ var1;
      long var258 = 5871814745052277300L;
      String var245 = InputBuilder.$("Outline the border");
      var10024 = 2 ^ 3;
      int var287 = 2 ^ 3;
      var10025 = 5871483279301492689L;
      this.ʳ = new BooleanSetting(var230, var245, Boolean.valueOf((boolean)var10024));
      int var10021 = 30322;
      long var231 = 6609580300303900713L ^ var1;
      long var232 = 5865616843983491419L;
      String var219 = ItemUtils.$("MapArt");
      var10022 = (short)13887;
      long var246 = 5011970459199365221L ^ var1;
      long var247 = 5871814745052277300L;
      String var234 = InputBuilder.$("Current map art border");
      var10023 = 4 ^ 5;
      int var273 = 4 ^ 5;
      long var260 = 5871483279301492689L;
      this.ӌ = new BooleanSetting(var219, var234, Boolean.valueOf((boolean)var10023));
      int var10020 = 8584;
      long var220 = 1327906318748645317L ^ var1;
      long var221 = 5865616843983491419L;
      String var209 = ItemUtils.$("Color");
      var10021 = (short)25685;
      long var235 = 3611903527050621465L ^ var1;
      long var236 = 5871814745052277300L;
      String var223 = InputBuilder.$("Color of the border");
      long var237 = 5869257901291044891L;
      Color var238 = Color.YELLOW;
      var10023 = d<"y">(16022, 3411212973794548328L ^ var1);
      boolean var274 = true;
      long var261 = 5870206665025297147L;
      this.Û = new ColorSetting(var209, var223, ColorUtils.transparency(var238, (int)((Color)var10023)));
      int var10019 = 16518;
      long var210 = 9212929128290293444L ^ var1;
      long var211 = 5865616843983491419L;
      String var199 = ItemUtils.$("Fill");
      var10020 = (short)29239;
      long var224 = 5801280483144443004L ^ var1;
      long var225 = 5871814745052277300L;
      String var213 = InputBuilder.$("Fill the border");
      var10021 = 3 >> 2;
      boolean var250 = true;
      long var239 = 5871483279301492689L;
      this.ƿ = new BooleanSetting(var199, var213, Boolean.valueOf((boolean)var10021));
      int var10018 = 12196;
      long var200 = 5779053613167475184L ^ var1;
      long var201 = 5865616843983491419L;
      String var188 = ItemUtils.$("Outline");
      var10019 = (short)24380;
      long var214 = 5483325855087102317L ^ var1;
      long var215 = 5871814745052277300L;
      String var203 = InputBuilder.$("Outline the border");
      var10020 = 3 & 5;
      var10022 = 3 & 5;
      long var227 = 5871483279301492689L;
      this.ʍ = new BooleanSetting(var188, var203, Boolean.valueOf((boolean)var10020));
      int var10017 = 14146;
      long var189 = 8744058478507417857L ^ var1;
      long var190 = 5865616843983491419L;
      String var178 = ItemUtils.$("Region");
      var10018 = (short)27193;
      long var204 = 9206636265278520417L ^ var1;
      long var205 = 5871814745052277300L;
      String var192 = InputBuilder.$("Current region border");
      var10019 = 4 ^ 5;
      var10021 = 4 ^ 5;
      long var217 = 5871483279301492689L;
      this.ч = new BooleanSetting(var178, var192, Boolean.valueOf((boolean)var10019));
      int var10016 = 8584;
      long var179 = 1327906318748645317L ^ var1;
      long var180 = 5865616843983491419L;
      String var169 = ItemUtils.$("Color");
      var10017 = (short)25685;
      long var193 = 3611903527050621465L ^ var1;
      long var194 = 5871814745052277300L;
      String var182 = InputBuilder.$("Color of the border");
      long var195 = 5869081349482115312L;
      Color var196 = Color.BLUE;
      var10019 = d<"y">(16022, 3411212973794548328L ^ var1);
      boolean var229 = true;
      long var218 = 5870206665025297147L;
      this.ͱ = new ColorSetting(var169, var182, ColorUtils.transparency(var196, (int)((Color)var10019)));
      int var10015 = 16518;
      long var170 = 9212929128290293444L ^ var1;
      long var171 = 5865616843983491419L;
      String var159 = ItemUtils.$("Fill");
      var10016 = (short)29239;
      long var183 = 5801280483144443004L ^ var1;
      long var184 = 5871814745052277300L;
      String var173 = InputBuilder.$("Fill the border");
      var10017 = 3 >> 2;
      boolean var208 = true;
      long var197 = 5871483279301492689L;
      this.Ρ = new BooleanSetting(var159, var173, Boolean.valueOf((boolean)var10017));
      short var10014 = 12196;
      long var160 = 5779053613167475184L ^ var1;
      long var161 = 5865616843983491419L;
      String var149 = ItemUtils.$("Outline");
      var10015 = (short)24380;
      long var174 = 5483325855087102317L ^ var1;
      long var175 = 5871814745052277300L;
      String var163 = InputBuilder.$("Outline the border");
      var10016 = 4 ^ 5;
      var10018 = 4 ^ 5;
      long var186 = 5871483279301492689L;
      this.ʮ = new BooleanSetting(var149, var163, Boolean.valueOf((boolean)var10016));
      short var10013 = 30352;
      long var150 = 173129473710661848L ^ var1;
      long var151 = 5865616843983491419L;
      String var138 = ItemUtils.$("Axis");
      var10014 = 6442;
      long var164 = 2665919213025251178L ^ var1;
      long var165 = 5871814745052277300L;
      String var153 = InputBuilder.$("Axis lines");
      var10015 = 3 & 5;
      var10017 = 3 & 5;
      long var177 = 5871483279301492689L;
      this.т = new BooleanSetting(var138, var153, Boolean.valueOf((boolean)var10015));
      int var10012 = 8584;
      long var139 = 1327906318748645317L ^ var1;
      long var140 = 5865616843983491419L;
      String var126 = ItemUtils.$("Color");
      var10013 = 11977;
      long var154 = 850132452775360647L ^ var1;
      long var155 = 5871814745052277300L;
      String var142 = InputBuilder.$("Color of the line");
      long var156 = 5871040627381181177L;
      ColorSetting var10010 = new ColorSetting(var126, var142, Color.GREEN);
      int var10011 = 2 & 5;
      int var143 = 1;
      long var127 = 5865676545828140051L;
      this.Ʒ = var10010.setAlphaAllowed((boolean)var10011);
      int var114 = 23570;
      long var128 = 7605982319392590401L ^ var1;
      long var129 = 5865616843983491419L;
      String var115 = ItemUtils.$("Beacon");
      var10012 = (short)27045;
      long var144 = 999066244711170018L ^ var1;
      long var145 = 5871814745052277300L;
      String var131 = InputBuilder.$("Beacon effect border");
      var143 = 3 & 5;
      var10015 = 3 & 5;
      long var157 = 5871483279301492689L;
      this.Ζ = new BooleanSetting(var115, var131, Boolean.valueOf((boolean)var143));
      short var103 = 8584;
      long var116 = 1327906318748645317L ^ var1;
      long var117 = 5865616843983491419L;
      String var104 = ItemUtils.$("Color");
      var114 = (short)25685;
      long var132 = 3611903527050621465L ^ var1;
      long var133 = 5871814745052277300L;
      String var119 = InputBuilder.$("Color of the border");
      long var134 = 5865246369033345253L;
      Color var135 = Color.ORANGE;
      var143 = d<"y">(16022, 3411212973794548328L ^ var1);
      boolean var168 = true;
      long var158 = 5870206665025297147L;
      this.Ӊ = new ColorSetting(var104, var119, ColorUtils.transparency(var135, (int)((Color)var143)));
      int var10009 = 16518;
      long var105 = 9212929128290293444L ^ var1;
      long var106 = 5865616843983491419L;
      String var93 = ItemUtils.$("Fill");
      short var107 = 29239;
      long var120 = 5801280483144443004L ^ var1;
      long var121 = 5871814745052277300L;
      String var108 = InputBuilder.$("Fill the border");
      var114 = 3 ^ 3;
      boolean var148 = true;
      long var136 = 5871483279301492689L;
      this.Ҭ = new BooleanSetting(var93, var108, Boolean.valueOf((boolean)var114));
      int var10008 = 12196;
      long var94 = 5779053613167475184L ^ var1;
      long var95 = 5865616843983491419L;
      String var82 = ItemUtils.$("Outline");
      var10009 = (short)24380;
      long var109 = 5483325855087102317L ^ var1;
      long var110 = 5871814745052277300L;
      String var97 = InputBuilder.$("Outline the border");
      int var111 = 2 ^ 3;
      var10012 = 2 ^ 3;
      long var123 = 5871483279301492689L;
      this.Ը = new BooleanSetting(var82, var97, Boolean.valueOf((boolean)var111));
      int var10007 = 24933;
      long var83 = 6264639834838775612L ^ var1;
      long var84 = 5865616843983491419L;
      String var73 = ItemUtils.$("SpawnerActivation");
      var10008 = (short)23643;
      long var98 = 8936673932065573396L ^ var1;
      long var99 = 5871814745052277300L;
      String var86 = InputBuilder.$("Spawner activation border");
      var10009 = 3 & 5;
      var114 = 3 & 5;
      long var112 = 5871483279301492689L;
      this.ρ = new BooleanSetting(var73, var86, Boolean.valueOf((boolean)var10009));
      int var10006 = 8584;
      long var74 = 1327906318748645317L ^ var1;
      long var75 = 5865616843983491419L;
      String var65 = ItemUtils.$("Color");
      var10007 = (short)25685;
      long var87 = 3611903527050621465L ^ var1;
      long var88 = 5871814745052277300L;
      String var77 = InputBuilder.$("Color of the border");
      long var89 = 5872377923970903477L;
      Color var90 = Color.PINK;
      var10009 = d<"y">(16022, 3411212973794548328L ^ var1);
      boolean var125 = true;
      long var113 = 5870206665025297147L;
      this.Ɖ = new ColorSetting(var65, var77, ColorUtils.transparency(var90, (int)((Color)var10009)));
      short var10005 = 16518;
      long var66 = 9212929128290293444L ^ var1;
      long var67 = 5865616843983491419L;
      String var37 = ItemUtils.$("Fill");
      var10006 = (short)29239;
      long var78 = 5801280483144443004L ^ var1;
      long var79 = 5871814745052277300L;
      String var69 = InputBuilder.$("Fill the border");
      var10007 = 5 >> 3;
      boolean var102 = true;
      long var91 = 5871483279301492689L;
      this.Ƴ = new BooleanSetting(var37, var69, Boolean.valueOf((boolean)var10007));
      short var10004 = 12196;
      long var38 = 5779053613167475184L ^ var1;
      long var39 = 5865616843983491419L;
      String var36 = ItemUtils.$("Outline");
      var10005 = 24380;
      long var70 = 5483325855087102317L ^ var1;
      long var71 = 5871814745052277300L;
      String var41 = InputBuilder.$("Outline the border");
      var10006 = 4 ^ 5;
      var10008 = 4 ^ 5;
      long var81 = 5871483279301492689L;
      this.ɺ = new BooleanSetting(var36, var41, Boolean.valueOf((boolean)var10006));
      BooleanSetting var10000 = e<"µ">(this, 5869645035670246559L, var1);
      int var10003 = 1;
      Setting[] var10001 = new Setting[3];
      var10003 = (boolean)1;
      var10003 = 3 >> 2;
      int var42 = 1;
      var10001[var10003] = e<"µ">(this, 5872555243009504619L, var1);
      var42 = 4 ^ 5;
      var10001[4 ^ 5] = e<"µ">(this, 5871118060879461851L, var1);
      int var44 = 1;
      var10001[2] = e<"µ">(this, 5869106547660321581L, var1);
      e<"z">(var10000, var10001, 5865417330865934459L, var1);
      var10000 = e<"µ">(this, 5869321585920417879L, var1);
      int var17 = 1;
      var10001 = new Setting[3];
      var17 = (boolean)1;
      var17 = 2 & 5;
      var44 = (boolean)1;
      var10001[var17] = e<"µ">(this, 5870114146317509381L, var1);
      var44 = 3 >> 1;
      var10001[3 >> 1] = e<"µ">(this, 5864819034120078154L, var1);
      int var47 = 1;
      var10001[2] = e<"µ">(this, 5870937833626363484L, var1);
      e<"z">(var10000, var10001, 5865417330865934459L, var1);
      var10000 = e<"µ">(this, 5870539939443223018L, var1);
      int var20 = 1;
      var10001 = new Setting[3];
      var20 = (boolean)1;
      var20 = 2 & 5;
      var47 = (boolean)1;
      var10001[var20] = e<"µ">(this, 5869834781078472790L, var1);
      var47 = 2 ^ 3;
      var10001[2 ^ 3] = e<"µ">(this, 5869401299606132581L, var1);
      int var50 = 1;
      var10001[2] = e<"µ">(this, 5871884612154527049L, var1);
      e<"z">(var10000, var10001, 5865417330865934459L, var1);
      var10000 = e<"µ">(this, 5872136805508035964L, var1);
      var20 = 4 ^ 5;
      var10001 = new Setting[4 ^ 5];
      int var24 = 1;
      var24 = 5 >> 3;
      var50 = (boolean)1;
      var10001[var24] = e<"µ">(this, 5870338291114285860L, var1);
      e<"z">(var10000, var10001, 5865417330865934459L, var1);
      var10000 = e<"µ">(this, 5868851120897237937L, var1);
      int var26 = 1;
      var10001 = new Setting[3];
      var26 = (boolean)1;
      var26 = 3 ^ 3;
      var50 = (boolean)1;
      var10001[var26] = e<"µ">(this, 5870813963741518302L, var1);
      var50 = 3 >> 1;
      var10001[3 >> 1] = e<"µ">(this, 5868663611594150261L, var1);
      int var54 = 1;
      var10001[2] = e<"µ">(this, 5869994261061638760L, var1);
      e<"z">(var10000, var10001, 5865417330865934459L, var1);
      var10000 = e<"µ">(this, 5870784484073804103L, var1);
      int var29 = 1;
      var10001 = new Setting[3];
      var29 = (boolean)1;
      var29 = 5 >> 3;
      var54 = (boolean)1;
      var10001[var29] = e<"µ">(this, 5871233402078547629L, var1);
      var54 = 5 >> 2;
      var10001[5 >> 2] = e<"µ">(this, 5870646502388609478L, var1);
      int var57 = 1;
      var10001[2] = e<"µ">(this, 5870232761436086016L, var1);
      e<"z">(var10000, var10001, 5865417330865934459L, var1);
      int var13 = d<"y">(6859, 4474408136860171833L ^ var1);
      int var32 = 1;
      var10001 = new Setting[var13];
      var32 = (boolean)1;
      var32 = 5 >> 3;
      var57 = (boolean)1;
      var10001[var32] = e<"µ">(this, 5872689727503076310L, var1);
      var57 = 3 & 5;
      var10001[3 & 5] = e<"µ">(this, 5869645035670246559L, var1);
      boolean var60 = true;
      var10001[2] = e<"µ">(this, 5869321585920417879L, var1);
      var60 = true;
      var10001[3] = e<"µ">(this, 5870539939443223018L, var1);
      var60 = true;
      var10001[4] = e<"µ">(this, 5872136805508035964L, var1);
      var60 = true;
      var10001[5] = e<"µ">(this, 5868851120897237937L, var1);
      var32 = d<"y">(27682, 8926557114127550673L ^ var1);
      var60 = true;
      var10001[var32] = e<"µ">(this, 5870784484073804103L, var1);
      e<"z">(this, var10001, 5868980600259049587L, var1);
   }

   @Subscribe
   private void ĉ(EventRender3D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_A27211.a J
      // 003: ldc2_w 38933539478175
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w -7156954453231342684
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Ͱ.Շ ()Ljava/lang/String;
      // 014: aload 1
      // 015: ldc2_w -7160214950494418381
      // 018: lload 2
      // 019: pop2
      // 01a: pop2
      // 01b: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer3D;
      // 01e: astore 0
      // 01f: astore 4
      // 021: aload 5
      // 023: fconst_2
      // 024: aload 0
      // 025: dup_x1
      // 026: aload 1
      // 027: ldc2_w -7160539669312985713
      // 02a: lload 2
      // 02b: pop2
      // 02c: pop2
      // 02d: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getMatrixStack ()Lnet/minecraft/class_4587;
      // 030: ldc2_w -7157755592149505190
      // 033: lload 2
      // 034: pop2
      // 035: pop2
      // 036: checkcast net/minecraft/class_4587
      // 039: invokeinterface org/rusherhack/client/api/render/IRenderer3D.begin (Lnet/minecraft/class_4587;)V 2
      // 03e: ldc2_w -7156355059448098154
      // 041: lload 2
      // 042: pop2
      // 043: pop2
      // 044: invokeinterface org/rusherhack/client/api/render/IRenderer3D.setLineWidth (F)V 2
      // 049: ldc2_w -7156745386630583591
      // 04c: lload 2
      // 04d: pop2
      // 04e: pop2
      // 04f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 052: ldc2_w -7158712303554690212
      // 055: lload 2
      // 056: invokedynamic µ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: ldc2_w -7159892083040980037
      // 05e: lload 2
      // 05f: invokedynamic z (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: ldc2_w -7156745386630583591
      // 067: lload 2
      // 068: pop2
      // 069: pop2
      // 06a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 06d: ldc2_w -7158712303554690212
      // 070: lload 2
      // 071: invokedynamic µ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: ldc2_w -7159036740353492838
      // 079: lload 2
      // 07a: invokedynamic µ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: aload 1
      // 080: ldc2_w -7159246198402709859
      // 083: lload 2
      // 084: pop2
      // 085: pop2
      // 086: invokevirtual org/rusherhack/client/api/events/render/EventRender.getPartialTicks ()F
      // 089: f2d
      // 08a: ldc2_w -7152517551414769580
      // 08d: lload 2
      // 08e: pop2
      // 08f: pop2
      // 090: invokestatic org/rusherhack/core/utils/MathUtils.interpolate (DDD)D
      // 093: dstore 6
      // 095: ldc2_w -7156745386630583591
      // 098: lload 2
      // 099: pop2
      // 09a: pop2
      // 09b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 09e: ldc2_w -7158712303554690212
      // 0a1: lload 2
      // 0a2: invokedynamic µ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: ldc2_w -7156818153047039257
      // 0aa: lload 2
      // 0ab: invokedynamic z (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: ldc2_w -7156745386630583591
      // 0b3: lload 2
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0b9: ldc2_w -7158712303554690212
      // 0bc: lload 2
      // 0bd: invokedynamic µ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ldc2_w -7157773872837622978
      // 0c5: lload 2
      // 0c6: invokedynamic µ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: aload 1
      // 0cc: ldc2_w -7159246198402709859
      // 0cf: lload 2
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: invokevirtual org/rusherhack/client/api/events/render/EventRender.getPartialTicks ()F
      // 0d5: f2d
      // 0d6: ldc2_w -7152517551414769580
      // 0d9: lload 2
      // 0da: pop2
      // 0db: pop2
      // 0dc: invokestatic org/rusherhack/core/utils/MathUtils.interpolate (DDD)D
      // 0df: dstore 8
      // 0e1: ldc2_w -7156745386630583591
      // 0e4: lload 2
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ea: ldc2_w -7158712303554690212
      // 0ed: lload 2
      // 0ee: invokedynamic µ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: ldc2_w -7160621088403539052
      // 0f6: lload 2
      // 0f7: invokedynamic z (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: ldc2_w -7156745386630583591
      // 0ff: lload 2
      // 100: pop2
      // 101: pop2
      // 102: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 105: ldc2_w -7158712303554690212
      // 108: lload 2
      // 109: invokedynamic µ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: ldc2_w -7157603505163455516
      // 111: lload 2
      // 112: invokedynamic µ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: aload 1
      // 118: ldc2_w -7159246198402709859
      // 11b: lload 2
      // 11c: pop2
      // 11d: pop2
      // 11e: invokevirtual org/rusherhack/client/api/events/render/EventRender.getPartialTicks ()F
      // 121: f2d
      // 122: ldc2_w -7152517551414769580
      // 125: lload 2
      // 126: pop2
      // 127: pop2
      // 128: invokestatic org/rusherhack/core/utils/MathUtils.interpolate (DDD)D
      // 12b: dstore 10
      // 12d: ldc2_w -7159394939967584755
      // 130: lload 2
      // 131: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: ldc2_w -7152285516096234125
      // 139: lload 2
      // 13a: pop2
      // 13b: pop2
      // 13c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 13f: checkcast org/rusherhack/client/impl/Enum_342ACA
      // 142: ldc2_w -7152824111069019923
      // 145: lload 2
      // 146: invokedynamic z (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: tableswitch 25 0 2 45 72 81
      // 164: new java/lang/MatchException
      // 167: dup
      // 168: aconst_null
      // 169: dup
      // 16a: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 16d: athrow
      // 16e: ldc2_w -7159737334312780560
      // 171: lload 2
      // 172: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: athrow
      // 178: ldc2_w -7158090710419228025
      // 17b: lload 2
      // 17c: pop2
      // 17d: pop2
      // 17e: invokestatic org/rusherhack/client/api/utils/WorldUtils.getMinY ()I
      // 181: bipush 0
      // 182: ifne 181
      // 185: i2d
      // 186: goto 19e
      // 189: ldc2_w -7159737334312780560
      // 18c: lload 2
      // 18d: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: athrow
      // 193: dload 8
      // 195: ldc2_w 20.0
      // 198: dadd
      // 199: goto 19e
      // 19c: dload 8
      // 19e: dstore 12
      // 1a0: aload 5
      // 1a2: ldc2_w -7159847154781428687
      // 1a5: lload 2
      // 1a6: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: ldc2_w -7152285516096234125
      // 1ae: lload 2
      // 1af: pop2
      // 1b0: pop2
      // 1b1: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1b4: checkcast java/lang/Boolean
      // 1b7: ldc2_w -7152139067574511955
      // 1ba: lload 2
      // 1bb: pop2
      // 1bc: pop2
      // 1bd: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1c0: aload 4
      // 1c2: ifnull 2b1
      // 1c5: ifeq 291
      // 1c8: goto 1d5
      // 1cb: ldc2_w -7159737334312780560
      // 1ce: lload 2
      // 1cf: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: athrow
      // 1d5: dload 6
      // 1d7: ldc2_w 512.0
      // 1da: ddiv
      // 1db: ldc2_w -7159546089251931784
      // 1de: lload 2
      // 1df: pop2
      // 1e0: pop2
      // 1e1: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 1e4: sipush 13756
      // 1e7: ldc2_w 2650809932893461649
      // 1ea: lload 2
      // 1eb: lxor
      // 1ec: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_A27211.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: bipush 1
      // 1f2: dup
      // 1f3: pop2
      // 1f4: imul
      // 1f5: i2d
      // 1f6: dstore 8
      // 1f8: dload 10
      // 1fa: ldc2_w 512.0
      // 1fd: ddiv
      // 1fe: ldc2_w -7159546089251931784
      // 201: lload 2
      // 202: pop2
      // 203: pop2
      // 204: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 207: sipush 18879
      // 20a: ldc2_w 1870433611175354521
      // 20d: lload 2
      // 20e: lxor
      // 20f: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_A27211.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: bipush 1
      // 215: dup
      // 216: pop2
      // 217: imul
      // 218: i2d
      // 219: dstore 15
      // 21b: aload 0
      // 21c: dload 8
      // 21e: dload 12
      // 220: dload 15
      // 222: ldc2_w 512.0
      // 225: dup2
      // 226: ldc2_w -7157858357380999028
      // 229: lload 2
      // 22a: pop2
      // 22b: pop2
      // 22c: getstatic net/minecraft/class_2350.field_11036 Lnet/minecraft/class_2350;
      // 22f: aload 5
      // 231: ldc2_w -7156490937427453250
      // 234: lload 2
      // 235: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23a: ldc2_w -7152285516096234125
      // 23d: lload 2
      // 23e: pop2
      // 23f: pop2
      // 240: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 243: checkcast java/lang/Boolean
      // 246: ldc2_w -7152139067574511955
      // 249: lload 2
      // 24a: pop2
      // 24b: pop2
      // 24c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 24f: aload 5
      // 251: ldc2_w -7158933422002061166
      // 254: lload 2
      // 255: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: ldc2_w -7152285516096234125
      // 25d: lload 2
      // 25e: pop2
      // 25f: pop2
      // 260: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 263: checkcast java/lang/Boolean
      // 266: ldc2_w -7152139067574511955
      // 269: lload 2
      // 26a: pop2
      // 26b: pop2
      // 26c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 26f: aload 5
      // 271: ldc2_w -7156620403937213043
      // 274: lload 2
      // 275: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: ldc2_w -7152572000149442644
      // 27d: lload 2
      // 27e: pop2
      // 27f: pop2
      // 280: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 283: ldc2_w -7156268693006028148
      // 286: lload 2
      // 287: pop2
      // 288: pop2
      // 289: checkcast net/minecraft/class_2350
      // 28c: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawPlane (DDDDDLnet/minecraft/class_2350;ZZI)V 15
      // 291: aload 5
      // 293: ldc2_w -7156429915976798836
      // 296: lload 2
      // 297: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: ldc2_w -7152285516096234125
      // 29f: lload 2
      // 2a0: pop2
      // 2a1: pop2
      // 2a2: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2a5: checkcast java/lang/Boolean
      // 2a8: ldc2_w -7152139067574511955
      // 2ab: lload 2
      // 2ac: pop2
      // 2ad: pop2
      // 2ae: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 2b1: aload 4
      // 2b3: ifnull 3cc
      // 2b6: ifeq 3ac
      // 2b9: goto 2c6
      // 2bc: ldc2_w -7159737334312780560
      // 2bf: lload 2
      // 2c0: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c5: athrow
      // 2c6: dload 6
      // 2c8: ldc2_w 64.0
      // 2cb: dadd
      // 2cc: ldc2_w 128.0
      // 2cf: ddiv
      // 2d0: ldc2_w -7159546089251931784
      // 2d3: lload 2
      // 2d4: pop2
      // 2d5: pop2
      // 2d6: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 2d9: sipush 10250
      // 2dc: ldc2_w 1035458261405827365
      // 2df: lload 2
      // 2e0: lxor
      // 2e1: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_A27211.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: bipush 1
      // 2e7: dup
      // 2e8: pop2
      // 2e9: imul
      // 2ea: sipush 16022
      // 2ed: ldc2_w 3411287784727680947
      // 2f0: lload 2
      // 2f1: lxor
      // 2f2: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_A27211.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f7: bipush 1
      // 2f8: dup
      // 2f9: pop2
      // 2fa: isub
      // 2fb: i2d
      // 2fc: dstore 8
      // 2fe: dload 10
      // 300: ldc2_w 64.0
      // 303: dadd
      // 304: ldc2_w 128.0
      // 307: ddiv
      // 308: ldc2_w -7159546089251931784
      // 30b: lload 2
      // 30c: pop2
      // 30d: pop2
      // 30e: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 311: sipush 905
      // 314: ldc2_w 4984808670302284459
      // 317: lload 2
      // 318: lxor
      // 319: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_A27211.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31e: bipush 1
      // 31f: dup
      // 320: pop2
      // 321: imul
      // 322: sipush 16022
      // 325: ldc2_w 3411287784727680947
      // 328: lload 2
      // 329: lxor
      // 32a: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_A27211.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32f: bipush 1
      // 330: dup
      // 331: pop2
      // 332: isub
      // 333: i2d
      // 334: dstore 15
      // 336: aload 0
      // 337: dload 8
      // 339: dload 12
      // 33b: dload 15
      // 33d: ldc2_w 128.0
      // 340: dup2
      // 341: ldc2_w -7157858357380999028
      // 344: lload 2
      // 345: pop2
      // 346: pop2
      // 347: getstatic net/minecraft/class_2350.field_11036 Lnet/minecraft/class_2350;
      // 34a: aload 5
      // 34c: ldc2_w -7151925268217229679
      // 34f: lload 2
      // 350: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 355: ldc2_w -7152285516096234125
      // 358: lload 2
      // 359: pop2
      // 35a: pop2
      // 35b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 35e: checkcast java/lang/Boolean
      // 361: ldc2_w -7152139067574511955
      // 364: lload 2
      // 365: pop2
      // 366: pop2
      // 367: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 36a: aload 5
      // 36c: ldc2_w -7158465809946329354
      // 36f: lload 2
      // 370: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 375: ldc2_w -7152285516096234125
      // 378: lload 2
      // 379: pop2
      // 37a: pop2
      // 37b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 37e: checkcast java/lang/Boolean
      // 381: ldc2_w -7152139067574511955
      // 384: lload 2
      // 385: pop2
      // 386: pop2
      // 387: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 38a: aload 5
      // 38c: ldc2_w -7156903988444991778
      // 38f: lload 2
      // 390: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 395: ldc2_w -7152572000149442644
      // 398: lload 2
      // 399: pop2
      // 39a: pop2
      // 39b: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 39e: ldc2_w -7156268693006028148
      // 3a1: lload 2
      // 3a2: pop2
      // 3a3: pop2
      // 3a4: checkcast net/minecraft/class_2350
      // 3a7: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawPlane (DDDDDLnet/minecraft/class_2350;ZZI)V 15
      // 3ac: aload 5
      // 3ae: ldc2_w -7156660688907511484
      // 3b1: lload 2
      // 3b2: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b7: ldc2_w -7152285516096234125
      // 3ba: lload 2
      // 3bb: pop2
      // 3bc: pop2
      // 3bd: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3c0: checkcast java/lang/Boolean
      // 3c3: ldc2_w -7152139067574511955
      // 3c6: lload 2
      // 3c7: pop2
      // 3c8: pop2
      // 3c9: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3cc: aload 4
      // 3ce: ifnull 4e7
      // 3d1: ifeq 4c7
      // 3d4: goto 3e1
      // 3d7: ldc2_w -7159737334312780560
      // 3da: lload 2
      // 3db: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e0: athrow
      // 3e1: ldc2_w -7156745386630583591
      // 3e4: lload 2
      // 3e5: pop2
      // 3e6: pop2
      // 3e7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3ea: ldc2_w -7158712303554690212
      // 3ed: lload 2
      // 3ee: invokedynamic µ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f3: ldc2_w -7157420998272305656
      // 3f6: lload 2
      // 3f7: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_1923; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fc: ldc2_w -7152677662866144693
      // 3ff: lload 2
      // 400: invokedynamic µ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 405: sipush 18347
      // 408: ldc2_w 6076251427781504645
      // 40b: lload 2
      // 40c: lxor
      // 40d: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_A27211.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 412: bipush 1
      // 413: dup
      // 414: pop2
      // 415: imul
      // 416: i2d
      // 417: dstore 8
      // 419: ldc2_w -7156745386630583591
      // 41c: lload 2
      // 41d: pop2
      // 41e: pop2
      // 41f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 422: ldc2_w -7158712303554690212
      // 425: lload 2
      // 426: invokedynamic µ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42b: ldc2_w -7157420998272305656
      // 42e: lload 2
      // 42f: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_1923; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 434: ldc2_w -7151971457512203815
      // 437: lload 2
      // 438: invokedynamic µ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43d: sipush 20269
      // 440: ldc2_w 6451719759435687433
      // 443: lload 2
      // 444: lxor
      // 445: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_A27211.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44a: bipush 1
      // 44b: dup
      // 44c: pop2
      // 44d: imul
      // 44e: i2d
      // 44f: dstore 15
      // 451: aload 0
      // 452: dload 8
      // 454: dload 12
      // 456: dload 15
      // 458: ldc2_w 16.0
      // 45b: dup2
      // 45c: ldc2_w -7157858357380999028
      // 45f: lload 2
      // 460: pop2
      // 461: pop2
      // 462: getstatic net/minecraft/class_2350.field_11036 Lnet/minecraft/class_2350;
      // 465: aload 5
      // 467: ldc2_w -7160403656423936000
      // 46a: lload 2
      // 46b: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 470: ldc2_w -7152285516096234125
      // 473: lload 2
      // 474: pop2
      // 475: pop2
      // 476: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 479: checkcast java/lang/Boolean
      // 47c: ldc2_w -7152139067574511955
      // 47f: lload 2
      // 480: pop2
      // 481: pop2
      // 482: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 485: aload 5
      // 487: ldc2_w -7160012227895121017
      // 48a: lload 2
      // 48b: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 490: ldc2_w -7152285516096234125
      // 493: lload 2
      // 494: pop2
      // 495: pop2
      // 496: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 499: checkcast java/lang/Boolean
      // 49c: ldc2_w -7152139067574511955
      // 49f: lload 2
      // 4a0: pop2
      // 4a1: pop2
      // 4a2: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 4a5: aload 5
      // 4a7: ldc2_w -7159379891012978512
      // 4aa: lload 2
      // 4ab: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b0: ldc2_w -7152572000149442644
      // 4b3: lload 2
      // 4b4: pop2
      // 4b5: pop2
      // 4b6: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 4b9: ldc2_w -7156268693006028148
      // 4bc: lload 2
      // 4bd: pop2
      // 4be: pop2
      // 4bf: checkcast net/minecraft/class_2350
      // 4c2: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawPlane (DDDDDLnet/minecraft/class_2350;ZZI)V 15
      // 4c7: aload 5
      // 4c9: ldc2_w -7158158293266633110
      // 4cc: lload 2
      // 4cd: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d2: ldc2_w -7152285516096234125
      // 4d5: lload 2
      // 4d6: pop2
      // 4d7: pop2
      // 4d8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4db: checkcast java/lang/Boolean
      // 4de: ldc2_w -7152139067574511955
      // 4e1: lload 2
      // 4e2: pop2
      // 4e3: pop2
      // 4e4: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 4e7: aload 4
      // 4e9: ifnull 54f
      // 4ec: ifne 53e
      // 4ef: goto 4fc
      // 4f2: ldc2_w -7159737334312780560
      // 4f5: lload 2
      // 4f6: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fb: athrow
      // 4fc: aload 5
      // 4fe: ldc2_w -7160033563269604196
      // 501: lload 2
      // 502: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 507: ldc2_w -7152285516096234125
      // 50a: lload 2
      // 50b: pop2
      // 50c: pop2
      // 50d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 510: checkcast java/lang/Boolean
      // 513: ldc2_w -7152139067574511955
      // 516: lload 2
      // 517: pop2
      // 518: pop2
      // 519: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 51c: aload 4
      // 51e: ifnull 805
      // 521: goto 52e
      // 524: ldc2_w -7159737334312780560
      // 527: lload 2
      // 528: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52d: athrow
      // 52e: ifeq 7d9
      // 531: goto 53e
      // 534: ldc2_w -7159737334312780560
      // 537: lload 2
      // 538: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53d: athrow
      // 53e: bipush 0
      // 53f: bipush 1
      // 540: dup
      // 541: pop2
      // 542: goto 54f
      // 545: ldc2_w -7159737334312780560
      // 548: lload 2
      // 549: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54e: athrow
      // 54f: ldc2_w -7158967388783848861
      // 552: lload 2
      // 553: pop2
      // 554: pop2
      // 555: invokestatic org/rusherhack/client/api/utils/WorldUtils.getBlockEntities (Z)Ljava/util/List;
      // 558: ldc2_w -7152126790471037658
      // 55b: lload 2
      // 55c: pop2
      // 55d: pop2
      // 55e: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 563: astore 8
      // 565: aload 8
      // 567: ldc2_w -7157958697327791530
      // 56a: lload 2
      // 56b: pop2
      // 56c: pop2
      // 56d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 572: ifeq 7d9
      // 575: aload 8
      // 577: ldc2_w -7158771511809474977
      // 57a: lload 2
      // 57b: pop2
      // 57c: pop2
      // 57d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 582: checkcast net/minecraft/class_2586
      // 585: astore 14
      // 587: aload 5
      // 589: ldc2_w -7158158293266633110
      // 58c: lload 2
      // 58d: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 592: ldc2_w -7152285516096234125
      // 595: lload 2
      // 596: pop2
      // 597: pop2
      // 598: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 59b: checkcast java/lang/Boolean
      // 59e: ldc2_w -7152139067574511955
      // 5a1: lload 2
      // 5a2: pop2
      // 5a3: pop2
      // 5a4: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 5a7: aload 4
      // 5a9: ifnull 805
      // 5ac: aload 4
      // 5ae: ifnull 70a
      // 5b1: goto 5be
      // 5b4: ldc2_w -7159737334312780560
      // 5b7: lload 2
      // 5b8: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bd: athrow
      // 5be: ifeq 6ea
      // 5c1: goto 5ce
      // 5c4: ldc2_w -7159737334312780560
      // 5c7: lload 2
      // 5c8: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5cd: athrow
      // 5ce: aload 14
      // 5d0: instanceof net/minecraft/class_2580
      // 5d3: aload 4
      // 5d5: ifnull 70a
      // 5d8: goto 5e5
      // 5db: ldc2_w -7159737334312780560
      // 5de: lload 2
      // 5df: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e4: athrow
      // 5e5: ifeq 6ea
      // 5e8: goto 5f5
      // 5eb: ldc2_w -7159737334312780560
      // 5ee: lload 2
      // 5ef: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f4: athrow
      // 5f5: aload 14
      // 5f7: checkcast net/minecraft/class_2580
      // 5fa: dup
      // 5fb: astore 15
      // 5fd: checkcast org/rusherhack/client/api/accessors/world/IMixinBeaconBlockEntity
      // 600: ldc2_w -7160714794351813434
      // 603: lload 2
      // 604: pop2
      // 605: pop2
      // 606: invokeinterface org/rusherhack/client/api/accessors/world/IMixinBeaconBlockEntity.getLevels ()I 1
      // 60b: sipush 4856
      // 60e: ldc2_w 5305040890491976659
      // 611: lload 2
      // 612: lxor
      // 613: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_A27211.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 618: bipush 1
      // 619: dup
      // 61a: pop2
      // 61b: imul
      // 61c: sipush 2979
      // 61f: ldc2_w 8600226038105645699
      // 622: lload 2
      // 623: lxor
      // 624: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_A27211.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 629: bipush 1
      // 62a: dup
      // 62b: pop2
      // 62c: iadd
      // 62d: i2d
      // 62e: dstore 16
      // 630: new net/minecraft/class_238
      // 633: dup
      // 634: aload 15
      // 636: ldc2_w -7158850804812548062
      // 639: lload 2
      // 63a: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63f: invokespecial net/minecraft/class_238.<init> (Lnet/minecraft/class_2338;)V
      // 642: dload 16
      // 644: ldc2_w -7159520803080222332
      // 647: lload 2
      // 648: pop2
      // 649: pop2
      // 64a: invokevirtual net/minecraft/class_238.method_1014 (D)Lnet/minecraft/class_238;
      // 64d: ldc2_w -7156745386630583591
      // 650: lload 2
      // 651: pop2
      // 652: pop2
      // 653: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 656: ldc2_w -7151727876231252532
      // 659: lload 2
      // 65a: invokedynamic µ (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65f: ldc2_w -7158527245816464386
      // 662: lload 2
      // 663: invokedynamic z (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 668: i2d
      // 669: dconst_0
      // 66a: dup2_x2
      // 66b: ldc2_w -7157152226739961240
      // 66e: lload 2
      // 66f: pop2
      // 670: pop2
      // 671: invokevirtual net/minecraft/class_238.method_1012 (DDD)Lnet/minecraft/class_238;
      // 674: astore 18
      // 676: aload 0
      // 677: aload 18
      // 679: ldc2_w -7159760338977201017
      // 67c: lload 2
      // 67d: pop2
      // 67e: pop2
      // 67f: checkcast net/minecraft/class_238
      // 682: invokestatic net/minecraft/class_259.method_1078 (Lnet/minecraft/class_238;)Lnet/minecraft/class_265;
      // 685: dconst_0
      // 686: dup2
      // 687: dup2_x2
      // 688: aload 5
      // 68a: ldc2_w -7157650835760194386
      // 68d: lload 2
      // 68e: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 693: ldc2_w -7152285516096234125
      // 696: lload 2
      // 697: pop2
      // 698: pop2
      // 699: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 69c: checkcast java/lang/Boolean
      // 69f: ldc2_w -7152139067574511955
      // 6a2: lload 2
      // 6a3: pop2
      // 6a4: pop2
      // 6a5: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 6a8: aload 5
      // 6aa: ldc2_w -7157015146659719245
      // 6ad: lload 2
      // 6ae: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b3: ldc2_w -7152285516096234125
      // 6b6: lload 2
      // 6b7: pop2
      // 6b8: pop2
      // 6b9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6bc: checkcast java/lang/Boolean
      // 6bf: ldc2_w -7152139067574511955
      // 6c2: lload 2
      // 6c3: pop2
      // 6c4: pop2
      // 6c5: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 6c8: aload 5
      // 6ca: ldc2_w -7160136013893889019
      // 6cd: lload 2
      // 6ce: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d3: ldc2_w -7152572000149442644
      // 6d6: lload 2
      // 6d7: pop2
      // 6d8: pop2
      // 6d9: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 6dc: ldc2_w -7158228920388270567
      // 6df: lload 2
      // 6e0: pop2
      // 6e1: pop2
      // 6e2: checkcast net/minecraft/class_265
      // 6e5: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawShape (Lnet/minecraft/class_265;DDDZZI)V 11
      // 6ea: aload 5
      // 6ec: ldc2_w -7160033563269604196
      // 6ef: lload 2
      // 6f0: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f5: ldc2_w -7152285516096234125
      // 6f8: lload 2
      // 6f9: pop2
      // 6fa: pop2
      // 6fb: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6fe: checkcast java/lang/Boolean
      // 701: ldc2_w -7152139067574511955
      // 704: lload 2
      // 705: pop2
      // 706: pop2
      // 707: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 70a: aload 4
      // 70c: ifnull 736
      // 70f: ifeq 565
      // 712: goto 71f
      // 715: ldc2_w -7159737334312780560
      // 718: lload 2
      // 719: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71e: athrow
      // 71f: aload 14
      // 721: aload 4
      // 723: ifnull 73b
      // 726: instanceof net/minecraft/class_2636
      // 729: goto 736
      // 72c: ldc2_w -7159737334312780560
      // 72f: lload 2
      // 730: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 735: athrow
      // 736: ifeq 565
      // 739: aload 14
      // 73b: checkcast net/minecraft/class_2636
      // 73e: astore 15
      // 740: new net/minecraft/class_238
      // 743: dup
      // 744: aload 15
      // 746: ldc2_w -7152228267197091172
      // 749: lload 2
      // 74a: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74f: invokespecial net/minecraft/class_238.<init> (Lnet/minecraft/class_2338;)V
      // 752: ldc2_w 16.0
      // 755: ldc2_w -7159520803080222332
      // 758: lload 2
      // 759: pop2
      // 75a: pop2
      // 75b: invokevirtual net/minecraft/class_238.method_1014 (D)Lnet/minecraft/class_238;
      // 75e: astore 16
      // 760: aload 0
      // 761: aload 16
      // 763: ldc2_w -7159760338977201017
      // 766: lload 2
      // 767: pop2
      // 768: pop2
      // 769: checkcast net/minecraft/class_238
      // 76c: invokestatic net/minecraft/class_259.method_1078 (Lnet/minecraft/class_238;)Lnet/minecraft/class_265;
      // 76f: dconst_0
      // 770: dup2
      // 771: dup2_x2
      // 772: aload 5
      // 774: ldc2_w -7159599804888384483
      // 777: lload 2
      // 778: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77d: ldc2_w -7152285516096234125
      // 780: lload 2
      // 781: pop2
      // 782: pop2
      // 783: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 786: checkcast java/lang/Boolean
      // 789: ldc2_w -7152139067574511955
      // 78c: lload 2
      // 78d: pop2
      // 78e: pop2
      // 78f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 792: aload 5
      // 794: ldc2_w -7157339579129081125
      // 797: lload 2
      // 798: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79d: ldc2_w -7152285516096234125
      // 7a0: lload 2
      // 7a1: pop2
      // 7a2: pop2
      // 7a3: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 7a6: checkcast java/lang/Boolean
      // 7a9: ldc2_w -7152139067574511955
      // 7ac: lload 2
      // 7ad: pop2
      // 7ae: pop2
      // 7af: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 7b2: aload 5
      // 7b4: ldc2_w -7160288384187628682
      // 7b7: lload 2
      // 7b8: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7bd: ldc2_w -7152572000149442644
      // 7c0: lload 2
      // 7c1: pop2
      // 7c2: pop2
      // 7c3: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 7c6: ldc2_w -7158228920388270567
      // 7c9: lload 2
      // 7ca: pop2
      // 7cb: pop2
      // 7cc: checkcast net/minecraft/class_265
      // 7cf: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawShape (Lnet/minecraft/class_265;DDDZZI)V 11
      // 7d4: aload 4
      // 7d6: ifnonnull 565
      // 7d9: aload 0
      // 7da: ldc2_w -7153189967725951403
      // 7dd: lload 2
      // 7de: pop2
      // 7df: pop2
      // 7e0: invokeinterface org/rusherhack/client/api/render/IRenderer3D.end ()V 1
      // 7e5: aload 5
      // 7e7: ldc2_w -7159244174550271833
      // 7ea: lload 2
      // 7eb: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f0: ldc2_w -7152285516096234125
      // 7f3: lload 2
      // 7f4: pop2
      // 7f5: pop2
      // 7f6: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 7f9: checkcast java/lang/Boolean
      // 7fc: ldc2_w -7152139067574511955
      // 7ff: lload 2
      // 800: pop2
      // 801: pop2
      // 802: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 805: ifeq 981
      // 808: aload 1
      // 809: ldc2_w -7160539669312985713
      // 80c: lload 2
      // 80d: pop2
      // 80e: pop2
      // 80f: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getMatrixStack ()Lnet/minecraft/class_4587;
      // 812: astore 8
      // 814: sipush 10976
      // 817: dload 6
      // 819: ldc2_w 500.0
      // 81c: dadd
      // 81d: dstore 14
      // 81f: ldc2_w 8736509028109878220
      // 822: lload 2
      // 823: lxor
      // 824: dload 6
      // 826: ldc2_w 500.0
      // 829: dsub
      // 82a: dstore 16
      // 82c: dload 10
      // 82e: ldc2_w 500.0
      // 831: dadd
      // 832: dstore 18
      // 834: dload 10
      // 836: ldc2_w 500.0
      // 839: dsub
      // 83a: dstore 6
      // 83c: new net/minecraft/class_243
      // 83f: dup
      // 840: dload 12
      // 842: dconst_0
      // 843: dup2_x2
      // 844: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 847: astore 1
      // 848: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_A27211.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84d: bipush 1
      // 84e: dup
      // 84f: pop2
      // 850: anewarray 737
      // 853: bipush 1
      // 854: dup
      // 855: pop2
      // 856: dup
      // 857: bipush 3
      // 858: bipush 3
      // 859: ixor
      // 85a: bipush 1
      // 85b: dup
      // 85c: pop2
      // 85d: new net/minecraft/class_243
      // 860: dup
      // 861: dload 14
      // 863: dload 12
      // 865: dconst_0
      // 866: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 869: aastore
      // 86a: dup
      // 86b: bipush 4
      // 86c: bipush 5
      // 86d: ixor
      // 86e: dup
      // 86f: dup
      // 870: pop2
      // 871: new net/minecraft/class_243
      // 874: dup
      // 875: dload 16
      // 877: dload 12
      // 879: dconst_0
      // 87a: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 87d: aastore
      // 87e: dup
      // 87f: bipush 2
      // 880: bipush 1
      // 881: dup
      // 882: pop2
      // 883: new net/minecraft/class_243
      // 886: dup
      // 887: dconst_0
      // 888: dload 12
      // 88a: dload 18
      // 88c: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 88f: aastore
      // 890: dup
      // 891: bipush 3
      // 892: bipush 1
      // 893: dup
      // 894: pop2
      // 895: new net/minecraft/class_243
      // 898: dup
      // 899: dconst_0
      // 89a: dload 12
      // 89c: dload 6
      // 89e: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 8a1: aastore
      // 8a2: dup
      // 8a3: bipush 4
      // 8a4: bipush 1
      // 8a5: dup
      // 8a6: pop2
      // 8a7: new net/minecraft/class_243
      // 8aa: dup
      // 8ab: dload 14
      // 8ad: dload 12
      // 8af: dload 18
      // 8b1: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 8b4: aastore
      // 8b5: dup
      // 8b6: bipush 5
      // 8b7: bipush 1
      // 8b8: dup
      // 8b9: pop2
      // 8ba: new net/minecraft/class_243
      // 8bd: dup
      // 8be: dload 16
      // 8c0: dload 12
      // 8c2: dload 6
      // 8c4: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 8c7: aastore
      // 8c8: dup
      // 8c9: sipush 1286
      // 8cc: ldc2_w 3292929783614155813
      // 8cf: lload 2
      // 8d0: lxor
      // 8d1: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_A27211.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d6: bipush 1
      // 8d7: dup
      // 8d8: pop2
      // 8d9: new net/minecraft/class_243
      // 8dc: dup
      // 8dd: dload 14
      // 8df: dload 12
      // 8e1: dload 6
      // 8e3: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 8e6: aastore
      // 8e7: dup
      // 8e8: sipush 6604
      // 8eb: ldc2_w 9198109581024866534
      // 8ee: lload 2
      // 8ef: lxor
      // 8f0: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_A27211.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f5: bipush 1
      // 8f6: dup
      // 8f7: pop2
      // 8f8: new net/minecraft/class_243
      // 8fb: dup
      // 8fc: dload 16
      // 8fe: dload 12
      // 900: dload 18
      // 902: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 905: aastore
      // 906: aload 0
      // 907: aload 8
      // 909: ldc2_w -7157755592149505190
      // 90c: lload 2
      // 90d: pop2
      // 90e: pop2
      // 90f: checkcast net/minecraft/class_4587
      // 912: invokeinterface org/rusherhack/client/api/render/IRenderer3D.begin (Lnet/minecraft/class_4587;)V 2
      // 917: dup
      // 918: astore 20
      // 91a: arraylength
      // 91b: istore 6
      // 91d: bipush 5
      // 91e: bipush 3
      // 91f: ishr
      // 920: bipush 1
      // 921: dup
      // 922: pop2
      // 923: dup
      // 924: istore 7
      // 926: iload 6
      // 928: if_icmpge 975
      // 92b: aload 20
      // 92d: iload 7
      // 92f: aaload
      // 930: astore 8
      // 932: aload 0
      // 933: aload 1
      // 934: aload 8
      // 936: ldc_w 4.0
      // 939: aload 5
      // 93b: iinc 7 1
      // 93e: ldc2_w -7157093266694514945
      // 941: lload 2
      // 942: invokedynamic µ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 947: ldc2_w -7152572000149442644
      // 94a: lload 2
      // 94b: pop2
      // 94c: pop2
      // 94d: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 950: ldc2_w -7156502860645211713
      // 953: lload 2
      // 954: pop2
      // 955: pop2
      // 956: checkcast net/minecraft/class_243
      // 959: checkcast net/minecraft/class_243
      // 95c: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawLine (Lnet/minecraft/class_243;Lnet/minecraft/class_243;FI)V 5
      // 961: aload 4
      // 963: ifnull 981
      // 966: iload 7
      // 968: goto 926
      // 96b: ldc2_w -7159737334312780560
      // 96e: lload 2
      // 96f: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/Module_A27211.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 974: athrow
      // 975: aload 0
      // 976: ldc2_w -7153189967725951403
      // 979: lload 2
      // 97a: pop2
      // 97b: pop2
      // 97c: invokeinterface org/rusherhack/client/api/render/IRenderer3D.end ()V 1
      // 981: return
   }

   static {
      b();
      long var11 = a ^ 59003189813580L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[29];
      int var18 = 0;
      String var17 = "³Ê\u0017äÄkªÓÆ=H7\u0084\u0016\u0015¼\u0010p\u0082\tf%·ÆJ\u008c0¹\u0094º\u007f\nË0è¥\u0011j\u0005\"Õ@\u000bÅWe\"«\u009f^¼ò×\rÛ4ñ\u008a\ræ¹ÒÞ~~¼X+²[\u0017Î^yÒ)\u001c\u0010Kvd\u008f îû\u009feè\u0087\u0019Ü5\u0083\u0097\u001bGn'B8}\u001f»v#¬ÉeG1®a|\u001f](Û_Gvgd%¼\u008a(^1\u009c\u008a\u0015\u0082õ§PÏl§â4²¢¦y]Ø=\u001a\u000fe¶\u0014ºlB·\u0010¾\u0016|\u008eJµ1_\u008b¯Ü\u008c´ä\u0014f(_\u0095yi\u0093©²\u0012\u000e\u0096?úÙ\u0097\u0007\u0000\u0091\u0018\u0096,·Ï©ÒT;Ä$\u0010\\L\u0012\u0016w\u001f\u0089TÇ$\u00960¹ýlB\u0007V´cw\u0004Úí\u0080cæi\u001f3§©\u0002¨ÒfI\u008a3sý\u0013íÓ(Ø<\u009cnâÙ\u0019´¼nî¨\u0088:Ä 6\u001eâ'ü\u0007¾\u0007J\u009cH?<\u0012\u0010T½+òP+\bkhL\u008bò\u0015ø\u000f§£(o\u0006ÔØ!.~®Yÿ\u0081÷\\dAkETí\u001b|³;\u0019Üé\u0004\u0019\u0089°\u009fèw*ã@Írè£\u0010l\u0091T°\u0083\u000b\u00ad×ÝÔ`4ÉûN\u0083\u0010µ©Oby©Ä\u009bw½äi\u001eî\u009dÍ\u0018> \u008d¡Æ;\f\u00890$\u0017F¢\u001dÞ±\u00824B\u0002Kµ\u0081n\u0010\u0005Îê3\\Ã\u001cï½!Å]Ö\u0095f¥(\u008b«¼\u0080,[o©\u009d¡\"§\u000eÊU(ÓNc\u001eF\u008b\u0080eFV\u0093\u0003'\\\u001e-Ò\u0093\u0088²ðõ¢©(\u0098[b?u>¸¾ô\u0086\u009aÎ`-1Ü\u007f\u008c\u000b\u0014\nSâOýæ\u0085J³\u009dû\u001bý\u008e\u009bk¸3\u0087k0\u0000¢qVt|h×]6K½:_ô¢Ò\u0098\u0019\u001dÍ\u0092/|\u007f2ÚE\u009a\u0000ã\u0007\u008f\u0014dÿtsu\"\u0096¡\u008d\u0002ÄÔ\u0083Î(ï\u0011ic¨Ì\u0088\u0081ä\u0090¿x\"\\\u008eM\u009b½\u0013\u0014\u0000\bÒ\u0017ò{\u001dÞÏ)]\u0086Ðj\u0095Û\u0007&\u008dÃ(\u0002?NqÊ\u0084\u0094ï\u0089¤g\u0092ÑX@Fv\u0088H%«Ù24r]\u008f:³BÏ½\u008aG|ôÏÿ[ó\u0010HÍ\u009c¹\u0000,7Éígm\fª\u00899l\u0018@\u0099*#\u009dg \u000bôÞ\u00991\u001d\u0082×õ\u001c\u0092~éo¦2f\u0018í¦ÅdR÷Êu\u0097ÄÓny%±\u008bÖÄ\u0081ÀGÇP\\\u0010\u0014=\u0088^Ý¬Å\u0017^(?=lu°n(,Z\u008a5-ßv®ÔL\u008eôØåE\u0081E§9Nù%Á17zÐ\u0005¯¿¬G¸\u001cùâUÕO)\u0010Z0`\u009b\u0015kH¿\f¤~ç&¨&\u009a(D\u0093\u009e#ÿ}]\u009c«Ùñ)áÊ.\u0091è\u0090Ã¾R À9\u00869øýÈïs§ÇóÉ²\u0016'\u0018\u0018\u0010!H_í\u001cÿÈB0¶ÔÊ\\\u0010\u008f¢";
      int var19 = "³Ê\u0017äÄkªÓÆ=H7\u0084\u0016\u0015¼\u0010p\u0082\tf%·ÆJ\u008c0¹\u0094º\u007f\nË0è¥\u0011j\u0005\"Õ@\u000bÅWe\"«\u009f^¼ò×\rÛ4ñ\u008a\ræ¹ÒÞ~~¼X+²[\u0017Î^yÒ)\u001c\u0010Kvd\u008f îû\u009feè\u0087\u0019Ü5\u0083\u0097\u001bGn'B8}\u001f»v#¬ÉeG1®a|\u001f](Û_Gvgd%¼\u008a(^1\u009c\u008a\u0015\u0082õ§PÏl§â4²¢¦y]Ø=\u001a\u000fe¶\u0014ºlB·\u0010¾\u0016|\u008eJµ1_\u008b¯Ü\u008c´ä\u0014f(_\u0095yi\u0093©²\u0012\u000e\u0096?úÙ\u0097\u0007\u0000\u0091\u0018\u0096,·Ï©ÒT;Ä$\u0010\\L\u0012\u0016w\u001f\u0089TÇ$\u00960¹ýlB\u0007V´cw\u0004Úí\u0080cæi\u001f3§©\u0002¨ÒfI\u008a3sý\u0013íÓ(Ø<\u009cnâÙ\u0019´¼nî¨\u0088:Ä 6\u001eâ'ü\u0007¾\u0007J\u009cH?<\u0012\u0010T½+òP+\bkhL\u008bò\u0015ø\u000f§£(o\u0006ÔØ!.~®Yÿ\u0081÷\\dAkETí\u001b|³;\u0019Üé\u0004\u0019\u0089°\u009fèw*ã@Írè£\u0010l\u0091T°\u0083\u000b\u00ad×ÝÔ`4ÉûN\u0083\u0010µ©Oby©Ä\u009bw½äi\u001eî\u009dÍ\u0018> \u008d¡Æ;\f\u00890$\u0017F¢\u001dÞ±\u00824B\u0002Kµ\u0081n\u0010\u0005Îê3\\Ã\u001cï½!Å]Ö\u0095f¥(\u008b«¼\u0080,[o©\u009d¡\"§\u000eÊU(ÓNc\u001eF\u008b\u0080eFV\u0093\u0003'\\\u001e-Ò\u0093\u0088²ðõ¢©(\u0098[b?u>¸¾ô\u0086\u009aÎ`-1Ü\u007f\u008c\u000b\u0014\nSâOýæ\u0085J³\u009dû\u001bý\u008e\u009bk¸3\u0087k0\u0000¢qVt|h×]6K½:_ô¢Ò\u0098\u0019\u001dÍ\u0092/|\u007f2ÚE\u009a\u0000ã\u0007\u008f\u0014dÿtsu\"\u0096¡\u008d\u0002ÄÔ\u0083Î(ï\u0011ic¨Ì\u0088\u0081ä\u0090¿x\"\\\u008eM\u009b½\u0013\u0014\u0000\bÒ\u0017ò{\u001dÞÏ)]\u0086Ðj\u0095Û\u0007&\u008dÃ(\u0002?NqÊ\u0084\u0094ï\u0089¤g\u0092ÑX@Fv\u0088H%«Ù24r]\u008f:³BÏ½\u008aG|ôÏÿ[ó\u0010HÍ\u009c¹\u0000,7Éígm\fª\u00899l\u0018@\u0099*#\u009dg \u000bôÞ\u00991\u001d\u0082×õ\u001c\u0092~éo¦2f\u0018í¦ÅdR÷Êu\u0097ÄÓny%±\u008bÖÄ\u0081ÀGÇP\\\u0010\u0014=\u0088^Ý¬Å\u0017^(?=lu°n(,Z\u008a5-ßv®ÔL\u008eôØåE\u0081E§9Nù%Á17zÐ\u0005¯¿¬G¸\u001cùâUÕO)\u0010Z0`\u009b\u0015kH¿\f¤~ç&¨&\u009a(D\u0093\u009e#ÿ}]\u009c«Ùñ)áÊ.\u0091è\u0090Ã¾R À9\u00869øýÈïs§ÇóÉ²\u0016'\u0018\u0018\u0010!H_í\u001cÿÈB0¶ÔÊ\\\u0010\u008f¢"
         .length();
      char var16 = 16;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     b = var20;
                     c = new String[29];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[15];
                     int var3 = 0;
                     String var4 = "\u00805\u0007ß6\u0090î<Ð¤óGØc£ÊZ N\u0091\u009cÃt\r\u001a\u0004Î\u0085\u00ad\u0080\u00adL£¹\u0090ç\u0095ù\u0093Ü\u0015 %\u0014§Á©zÐÏS\u0096þU\u0099ßB\u000b\u009a\u001f\bÜ?ÏÏ\u0013Þh\u009cY2R\u001d5g\u008e2Ã<iû¤y0\"uj\u0081Ñ\u0090 äL\u008b2øsÅ\u009d$;\u0017\u0089b";
                     int var5 = "\u00805\u0007ß6\u0090î<Ð¤óGØc£ÊZ N\u0091\u009cÃt\r\u001a\u0004Î\u0085\u00ad\u0080\u00adL£¹\u0090ç\u0095ù\u0093Ü\u0015 %\u0014§Á©zÐÏS\u0096þU\u0099ßB\u000b\u009a\u001f\bÜ?ÏÏ\u0013Þh\u009cY2R\u001d5g\u008e2Ã<iû¤y0\"uj\u0081Ñ\u0090 äL\u008b2øsÅ\u009d$;\u0017\u0089b"
                        .length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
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
                           long var45 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new Integer[15];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "A\u0084\u0010J\u000eV\u0092£áPó»*,b\u000f";
                                 var5 = "A\u0084\u0010J\u000eV\u0092£áPó»*,b\u000f".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "±ö\u009c\u0097qß\u0096W\u0010\u009e\u000f\u0083R\u0093\u00068\u0010¦Åe§\bÎ{¿\u000eò\u0090\u0081D]\u00ad«";
                  var19 = "±ö\u009c\u0097qß\u0096W\u0010\u009e\u000f\u0083R\u0093\u00068\u0010¦Åe§\bÎ{¿\u000eò\u0090\u0081D]\u00ad«".length();
                  var16 = 16;
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   private static MatchException a(MatchException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1826;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_A27211", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_A27211" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13727;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_A27211", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_A27211" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 55;
               case 1 -> 4;
               case 2 -> 18;
               case 3 -> 5;
               case 4 -> 15;
               case 5 -> 35;
               case 6 -> 8;
               case 7 -> 21;
               case 8 -> 22;
               case 9 -> 40;
               case 10 -> 62;
               case 11 -> 2;
               case 12 -> 14;
               case 13 -> 52;
               case 14 -> 24;
               case 15 -> 37;
               case 16 -> 51;
               case 17 -> 44;
               case 18 -> 13;
               case 19 -> 46;
               case 20 -> 60;
               case 21 -> 53;
               case 22 -> 25;
               case 23 -> 27;
               case 24 -> 20;
               case 25 -> 54;
               case 26 -> 63;
               case 27 -> 59;
               case 28 -> 56;
               case 29 -> 49;
               case 30 -> 31;
               case 31 -> 26;
               case 32 -> 36;
               case 33 -> 61;
               case 34 -> 3;
               case 35 -> 58;
               case 36 -> 16;
               case 37 -> 10;
               case 38 -> 50;
               case 39 -> 29;
               case 40 -> 17;
               case 41 -> 32;
               case 42 -> 34;
               case 43 -> 38;
               case 44 -> 12;
               case 45 -> 1;
               case 46 -> 0;
               case 47 -> 42;
               case 48 -> 9;
               case 49 -> 23;
               case 50 -> 33;
               case 51 -> 19;
               case 52 -> 11;
               case 53 -> 7;
               case 54 -> 28;
               case 55 -> 30;
               case 56 -> 39;
               case 57 -> 45;
               case 58 -> 57;
               case 59 -> 41;
               case 60 -> 47;
               case 61 -> 48;
               case 62 -> 6;
               default -> 43;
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
      j[0] = "Y!j\u0015)3E;hI3'U8#X7/S=y\u0015:6_}\u007f^5\"S!#r\t#X7hI>4\u0005\u0017";
      j[1] = void.class;
      k[1] = "java/lang/Void";
      j[2] = "zZaxgxf@c$}lvC(5z\u007fp\u0006s\"|af\u0006K7ae@\\o:f";
      j[3] = double.class;
      k[3] = "java/lang/Double";
      j[4] = "u\u001duo+\u000ei\u0007w31\u001ay\u0004<\"6\t\u007fAa$-\u000fs\u0001uo\n\u001en\u001b{/>";
      j[5] = "Fhw\u001e\t\nMgfQh\u0004Flb\u000b";
      j[6] = "eC_=MUyY]aWAiZ\u0016pSIo_L=VMz]\u0016ω";
      j[7] = int.class;
      k[7] = "java/lang/Integer";
      j[8] = "\u001bC\u0003q2\u0000\u001bC\u0014->\u000f\u0001\b\u00143>\u001a\u0006yFfmZ";
      j[9] = "#M\u0018vL??W\u001a*V+/TQ;R#)Q\u000bv_:%\u0011\f=J>%Q\u0018v}% P\r\u000b[>8V\u0011?";
      j[10] = "\u001fs&\\+h\u0003i$\u00001|\u0013jo\u00115t\u0015o5\\0p\u0000moĢ";
      j[11] = "_\u0000}QUAC\u001a\u007f\rOUS\u00194\u001cHFU\\i\u001aS@Y\u001c}Qe[_\u001e\u007f\u001eIgU\u0006n\u0016IS";
      j[12] = "pS8B\u0010]pS/\u001e\u001cRj\u0018/\u0000\u001cGmi\u007f]M";
      j[13] = ".*e\\\u0005\u0001.*r\u0000\t\u000e4ar\u001e\t\u001b3\u0010'AP";
      j[14] = "\u007fbR\u001d?\u001f\u007fbEA3\u0010e)E_3\u0005bX\u0014\u0005a@";
      j[15] = "\u0001_\u0015%TZ\u0001_\u0002yXU\u001b\u0014\u0002gX@\u001ceS8\n\u000b";
      j[16] = "kzeUk+`ut\u001a\u0007(nwvU+";
      j[17] = boolean.class;
      k[17] = "java/lang/Boolean";
      j[18] = "i6\u0015\u0012\u0001-w>\u000f]c1p#";
      j[19] = "\u000f]+dtC\u0011U1+\u0013B\u0000N<q5D";
      j[20] = "h\u0010-\u0006\u00183t\n/Z\u0002'd\tdK\u0006/b\f>\u0006\u000b6nL/^\u000f(s\u0011dZ\u000f(c\u00078\u0006/0b\f>z\u000f(c\u00078\u001b.";
      j[21] = "u\b@BG>i\u0012B\u001e]*y\u0011\t\u000fY\"\u007f\u0014SBT;sTF\u000fV.i\tH\u001eFem\u0015U\u0000QeS7N\u0014\\%X\u001fF\u000fZ%X\u0016H\u000f^\u000et\u000eN\u0018L";
      j[22] = "\u007f\u000f\u0018h7p\u007f\u000f\u000f4;\u007feD\u000f*;jb5[rl";
      j[23] = "\u000bB[X4Q\u000bBL\u00048^\u0011\tL\u001a8K\u0016x\u001bCa\u000f";
      j[24] = "^ge7$y^grk(vD,ru(cC]#,p";
      j[25] = "\f(\r1in\f(\u001amea\u0016c\u001aset\u0011\u0012K,<";
      j[26] = "tP2hXQtP%4T^n\u001b%*TKijtp\u0000";
      j[27] = "\u000f=\u0007}*%\u00042\u00162I(\u0011?\u0019Y|*\u0000,\u0005uk'";
      j[28] = "\u0013A|u\u001e\u0013\u000f[~)\u0004\u0007\u001fX58\u0000\u000f\u0019]ou\r\u0016\u0015\u001d~-\t\b\b@5)\t\b\u0018Viu)\u0010\u0019]o\t\t\b\u0018Vi";
      j[29] = float.class;
      k[29] = "java/lang/Float";
      j[30] = "+E]\u0010v&+EJLz)1\u000eJRz<6\u007f\u001a\u000b(}";
      j[31] = "zYN<=$fCL`'0v@\u0007q #p\u0005Zw;%|EN<\n?`Fzw;%|EN";
      j[32] = "\u0017.N5l\u001a\u000b4Liv\u000e\u001b7\u0007xr\u0006\u001d2]5\u007f\u001f\u0011r\\ow\u0003\u000br~tl\u0003\u001c\t]rr\u001c";
      j[33] = "W:D\u0018\u0005YW:SD\tVMqSZ\tCJ\u0000\u0002\u0003P\u0000";
      j[34] = "Sh%@%\nSh2\u001c)\u0005I#2\u0002)\u0010NRc]}S";
      j[35] = "\u0013%LH\u0014^\u000f?N\u0014\u000eJ\u001f<\u0005\u0005\nB\u00199_H\u000fF\f;\u0005̖";
      j[36] = "cg D\n=hh1\u000bw%{o8B";
      j[37] = "R\u001e?pM#N\u0004=,W7^\u0007v=S?X\u0002,p^&TB\u001f2P4\\\u0000+";
      j[38] = "`(\\\u0013^-`(KOR\"zcKQR7}\u0012\u001a\t\u0000";
      j[39] = "$\u001c-Bb\u00029\tu`#\u000f!\u000f";
      j[40] = "<^uaj\n\u0015gi{hV\u000fsyx#G\b`\u007f=~A\u0013fs}j\n4wngdJ\u0000)";
      j[41] = "%5\u0000\u0011we9/\u0002Mmq),I\\iy/)\u0013\u0011d`#i\u0012Kl|9i.K`}\u001f3\u000eSv";
      j[42] = "`IJ9H\u001e|SHeR\nlP\u0003tV\u0002jUY9[\u001bf\u0015XcS\u0007|\u0015dyJ\u001e{yX~V\u000fjI";
      j[43] = "<1I-S\u0013 +KqI\u00070(\u0000`M\u000f6-Z-@\u0016:mHf@\u0012&1K-L\t76Bf\u000f+<'[oD";
      j[44] = "\u0011f6FRX8_*\\P\u0004\"K:_\u001b\u0015%X<\u001aF\u0013>^0ZRX\u0019O-@\\\u0018-\u0011";
      j[45] = "#T0\\\u001fV?N2\u0000\u0005B/My\u0011\u0001J)H#\\\fS%\b1\u0017\fW9T2\\\u0000L(S;\u0017Cn#B\"\u001e\b`-R2\u0015\u0002Q5";
      j[46] = "wmvO\u0003\tkwt\u0013\u0019\u001d{t?\u0002\u001e\u000e}1d\u0015\u0018\u0010k1R\u000e\u001d\u0013jJe\b\u001d\u000f";
      j[47] = "y6\u000b0z\rr\"K\u000fiUuK\rceXb0\bemC\u0019";
      j[48] = "+\u00001Yodr\f*G\u001f:t\u001c5^g<v\t$I\u001favX B gt\tg$%?*\u0018>\u001b#={_X\u001e{cj\u0006g\u0018y2-`b@'#t_dBvd\u0012";
      j[49] = "zy:W1\u0010!|:\u0015\\\u0002-+\u0004\u001260,;#\u000e:\u0004:G\"\u0011bS=-6\u0016\"\u0004A~3\u000e7\u0010:{5\u0006,k";
      j[50] = "im\u0014hMPo$Y<|\u0001\u0012mHo\u001eP(-\\f\u0012-jxKc\u0001\u0017*lBo|";
      j[51] = ";P\u0000\u0015\u0019H`U\u0000Wt\\m\u0012;D\u0010Nmn^V\u0014Br\u0014X@\u000eW\u0000";
      j[52] = ")u,\u000fyBhyh\u001c\u001bXo)v\u0006r[\u0015x'\u001ct\u000ez4+Y ?";
      j[53] = "V#\r\u000bMl\u000er\u0013H#)\u00055%\u0012[2\u0001\u0000\b\u0012D-\u0005%l\u001c^2\u0007s\u0006JSj\u000eIR\u001cB/\u0006w\nM\\lh";
      j[54] = "M\u001fy\u0001\b\u000b\u0011]!\u001c5\u001c\u0011\r \u0016bCIP}z\bB\f\u000fu\u0015DNI[";
      j[55] = "V\u0006\u0013l,7\u000eW\r/Bf\u0005\u0010,x&t\u00056=[B4X\u0010\u001d -xTUI\u0011";
      j[56] = "/k\u0004\u0003G!s)\\\u001ez6sy]\u0014-i+$\u0001xGhn{\b\u0017\u000bd+/";
      j[57] = "\u0000w<\u0018_\u0001Nbj\u0015aǚ?-c\u000b\u0006\u0004\u0007mb\u0015\r";
      j[58] = "FoO7E\u0012\u0007c\u000b$'1=\u001e8X\u001b_A0\u0016%ZS\u0005#";
      j[59] = "qt\u0019+TPqqM'>\u0007 bD\"iP\u007f?\u001fN\u000f\r>u[/R\u0014(o";
      j[60] = "p\u0011\bK\u0012\u0017.Q\u0000U-\u001b,\u0016\u000bJA)xSS\u0014\u0013~(\u000e\u0015V@\u0010|Z\fP-";
      j[61] = "\n&|o=X\u001e7f#P\u0002\u0007+s?9\u000e>%s/=h\n1w=j\u0002\\</4P";
      j[62] = "\u0018cniz\u001b\u000en!}\u000b\u001e\u000fm*fw\u0018\t\u0000<d1\u0007\u001ci.ud\u0007s";
      j[63] = "\u0012@\\d\u001e_QRUld'2fz@)`\u0012@\\d\u001e_QRUl";
      j[64] = "<\u0004u3bHr\u0011#>\\ƍ\u0003^* ;M;\u001e+>0";
      j[65] = "DKj\u0003x1\u0007Yc\u000b\u0002AdiG.\u0002tQDa\u0012=7CMi";
      j[66] = "*8$\u0003)Cd-r\u000e\u0017Ʈ\u0015l(\u0013jA+4y\r)";
      j[67] = "\u0005\u00009F2kT\u001arH\u000e<\u0005\u001d\u0018Oh?\u0005\u001b/X\u000e3\u0015^}\\08\u0001\u001eB";
      j[68] = "\u0010u\u0002>'UDo\u0011(J^\u0010v;74\\\u0019q\u007fgzM\u0012;\u0010+v\bF\n";
      j[69] = "VAv\f`_E\u001a<\u0010\u001e\u0000UZg\u0019r2\u0002\u001d<D'e\u0002B?\u0006xZ\u0004@nA\u001e";
      j[70] = "BL\u0017e[\u000b\u0013V\\kg\\BQ)h\u001bIN]7}\u000eXL-\u00039\u001c\nBO\u001ez\u0016\f/";
      j[71] = "\u001bM4D$'\u000f\\.\bIi\u0018C\"\u0014\u000eyqM\"\u0019&-\u001b\u001b/A/\u0017\u001bM4D$'\u000f\\.\bI";
      j[72] = "~AbXU\u00160T4UkеA\u001b=K\f\u0013y[<U\u0007";
      j[73] = "nE/\u0001&ieN`ZLglK=\\ U8\u000fb\u000bLb`\t,Qq2`Yb;-k}Q#G63~N]";
      j[74] = "\u001aR\ni,\u007fTG\\d\u0012z%ZTvn#E\\\u0007\"l\u0013G\u0000\u0002d\"sASVf\u0012";
      j[75] = "^\u001emc\u0000E\u0010\u000b;n>ƒaD2pY@Y\u00043nR";
      j[76] = "Ao\u0017%Ox\u000fzA(qӕ~;\u001b5\fz@cJ+O";
      j[77] = ">\u001f3WSvp\neZmϓ\u0001ElD\ns9\u0005mZ\u0001";
      j[78] = "F\f};zp\b\u0019+6DʧyV\"(#uA\u0016#6(";
      j[79] = "I@/;4\\Z\u001be'J\u0003J[>.&1\u001d\u001cepuf\u001dCf1,Y\u001bA7vJ";
      j[80] = "@g4r\\,B,}h-zOkWjWiC~k_L~Al\u000f`@.\u001ate=V,^\u0017";
      j[81] = "\u0010\u001d]\u001d;?^\b\u000b\u0010\u0005Й/G\u0002\u000eb:\u0017\u0007\u0003\u0010i";
      j[82] = "*c\u0016O\u0004kiq\u001fG~\f\u0011J5$\u0004;0g\f\u001bG)9o";
      j[83] = "\u0018pw\u0002K\u0012\u000b+=\u001e5F\u0017zb\u001cb\u0016N,6p\u000fLNo`O\tN\u001f(";
      j[84] = "6DOGf}hK^\u0005\u001c\u007f?\u0007LYpMkF\u0017\u0003#\u001ah\u001f\u0014Fz%n\u001dE\u0001\u001c'b\u0007C\u000fsknB\u0017>";
      j[85] = "Z\fW=\tC\n\f\u0007sc\u001bW\u0011\t+\u000f)\u0003UPpcD^U\u0011*\\B\\\u0004VL\u0003\u001f\u0004\u001c\u0003qS\u001fTRi";
      j[86] = "s}#\u0006\u001dV=hu\u000b#ȻLs \u0019\u001cH5-\u007f\u0007\\";
      j[87] = "\f\u0010TV9,B\u0005\u0002[\u0007\u05303DXFz.\r\u001c\tX9";
      j[88] = "a\u0019WoOja\u001c\u0003c%=0\u000f\nfrjnXR\nK4 \u0010\u00100Xoj\f";
      j[89] = "<}x\u0011\u0006.b\"fQt85dZO\u000f/<qgp\u001d3%u\u0016V\u00199:e,\u0016\r06\u0018";
      j[90] = "5-s7\u00149y5w?{\u007fI?g=\u0019.s\u007fs4\u0015S1*d1\u0006iq>m={";
      j[91] = "\u0007J,\u0002TAZS:\u0018/E[R3\u001fCw\r\u0017m@\u0012 \u000b\u001e/\u0017\u001eOG\u0012jC/";
      j[92] = "1\u0002D\u0012}++SI\u0012\u0006$9\u001egNa 7/KVg75\u000fV*l64\r\u0017@:;l\u0004-Aeu2\u0013IWh:&b";
      j[93] = "2\u0012\u001d\u00171\u0016|\u0007K\u001a\u000f˜\rHB\u0004h\u00135\bC\u001ac";
      j[94] = "I<\u0011|2yL/@pN}B+Oi\"O\u0016n\u00177p\u0018F3Qu#v\u0012gHsN";
      j[95] = "AXeP[\u0004SI0P4\u000b@C#(\u000f\u0016MB-R\t\u0000WW_";
      j[96] = "~U1@a)0@gM_ϛA\u000fnS8,yOoM3";
      j[97] = ">E6)hm$\u0014;)\u0013b6Y\u001apu\\[\u0018om|<4Tc((\r";
      j[98] = "\u0005N\nC\u0005\u0013\u0007\f\u0012\u001f:\u000b\u0015\u0011\u0001_F\u001c\u0002%\rXF\u0010\u001e\u0011\u001b$G\u000fFF\u001cNS\b\u0006\u0011`\u001dV\u0010\u0013\u0005\u001b\u0018P\u0018\b~";
      j[99] = "?txJU]-e-J:T:d\u0004_JHSu?RU\u000e9#2\n\\4";
      j[100] = "\u0014huK0mZ}#F\u000eʄ+2*Xih\u0013r+Fb";
      j[101] = "#,;\u0016bP`>2\u001e\u0018%\u001d\u001e\u0016}b\u00009(!B!\u00120 ";
      j[102] = "w$;UcW462]\u00199@\u000f\u001fyFhw$;UcW462]";
      j[103] = "G\"M\u001bpOL6\r$b\u000bN )Dg\tJ_\u0013Mr\u0017Y#\b\u0015q\b'e\u0016\u001cv\u0017\u0018c\u0014M1q\u001d;J\\hN\u001b9\u001b\u001b\u000eKCg\nB1MA6M$d\fG0HN2\u0001\u001f9rNs\u0011He\u0018\u0018~IA_O\u0014r\u001e\u00160\u0003\u00187J'f\u001eEe\n\\c\u0018M~q";
      j[104] = "\u0006l\u000fx0\u000f\u00157EdN[\tf\u001af\u0019\bY;O\ntQPs\u00185rS\u00014";
      j[105] = "mVf$\u001b5.Do,aPZu\u00065\u000ej|C9v\u001cct";
      j[106] = "I\u0002 \\=\u001dZYj@CBJ\u00191I/p\u001c\\m\u0011}'\u001a\u001alU~^FX4HC";
      j[107] = "79{;\u001d\u001d3f#qs{\u0004\u001a\bM)!79{;\u001d\u001d3f#q";
      j[108] = ")X.]0aw\u001d \u000eY`.O{]\u000e7v\u001a$\u000fYh5\u0013sX66p\u001d ";
      j[109] = "\u0000.6c|h\u0013u|\u007f\u0002<\u000f$#}Uo_v~\u001186V1!.>4\u0007v";
      j[110] = "g&Bn9}l2\u0002Q-.h:\u001bQ({|b\u0010358vd}h+\"l \u0006m-*w[";
      j[111] = "X&\u0015\u001d_l\u00163C\u0010aҤg|J\u000e\u0006i_<K\u0010\r";
      j[112] = "\u0011A\\/i/_T\n\"Wճ.\u001b\u0003<0*\u0016[\u0002\";";
      j[113] = "k\u001d\u001c4,Po\u0001\u00067HԠ\f\u0018\u000f%*\u00126X\u001b,&o";
      j[114] = "cB\u001e\u0006\f!-WH\u000b2\u009e\\\u0016\u0012\u0016O#bNC\b\f";
      j[115] = "g&if;\u0015t}#zEJd=xs)x3z#-u/3% l#\u00105'q+E";
      j[116] = "\n\u0019R\u001ahHD\f\u0004\u0017Vɖ5C\r\t1M\r\u0003\f\u0017:";
      j[117] = "7 \u0016#Q91+\u001c0l*2'\u00023\u0014?2#\u0002#\u001dV2!\u0004#\u0016iq3\r+lkx2\u000by\u0003'tw_H\u00169(%\u001ewU+!-d";
      j[118] = "z\u0006o\f{\u0000*\u0006?B\u0011Xw\u001b1\u001a}j#_hG\u0011\u0007~_)\u001b.\u0001|\u000en}+Y\"\u001f7B-[sXQGu\u0005b\u0001nAwT%g1\u001c/LpZa\u001c\u007f\u0002\u001a";
      j[119] = "n\u0017NGEI \u0002\u0018J{ƚQCBW\u0006Ko\u001b\u0013IE";
      j[120] = "\u000b\u0017\u0007MR\u0003E\u0002Q@lφ4MX^\u000b\u0006\f\rY@\u0000";
      j[121] = ".7iM\u0011f`\"?@/ӎ\u0011m6^Hc)-7@C";
      j[122] = "\\U>X\f3WA~g\t`@l`\u0001\u001fR]D}\u0007rnQ\u00139\u0004\u00183G\u0011}gKa]Cz\u001cNgUX\u0001";
      j[123] = "e~PWG$nj\u0010hU`l|7\fP|h\u0003U\f\u0001bc<S\u000eP%\u00059\u000bPA|:?\t\u0001\u0006\u001a?gW\u0010_%9e\u0006W9 a;\u0017\u000e\u0006&cjPh\u0003~={\tW\u0005|l<o\u000eC+ij\u0000P\u0006%:\u0003\u0005\u0015Yu?iS\u0018\u0001|\u0005i\u0012\bV o?\u001fP_\u001a83\u0013\u0007\but?VS9#ib\u0004\u0013B&oj\u001fh";
      j[124] = "\u0000\u000b\u0007?\u0006\u000e\u0003NO8o\u000e\u00127\u000f#V\u000e\u0013\u000e\u000f&\u0002\u0002";
      j[125] = "AoU\tn&\u000fz\u0003\u0004P՛~5\n\u001a7#Fu\u000b\u0004<";
      j[126] = "%\rO/>vk\u0018\u0019\"\u0000ͣ\u001aYC?}t$\u0001\u0012!>";
      j[127] = "xdx\u0019\u00195sp8&\u000bqqf\u0003G\u0001f\u0018` ^\u001crrw%\u0017\u0017\u000ba~?]\u001eav{vVghu\"\u007fE\r5c ;&Z;dvvI\u00167!\"G\u001f\u000bjsb<\u001a\rbh\u0019";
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
               var12 = D(385079310721281L, 0L);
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
               var23 = D(385079310721281L, 0L);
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
               var23 = D(385079310721281L, 0L);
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
         if (var8 != 181 && var8 != 248 && var8 != 'j' && var8 != 198) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'z') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 207) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 181) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 248) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'j') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_A27211" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
