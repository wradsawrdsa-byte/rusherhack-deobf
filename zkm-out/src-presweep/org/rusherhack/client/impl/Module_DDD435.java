package org.rusherhack.client.impl;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.awt.Color;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Queue;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import net.minecraft.class_1041;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_2596;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_312;
import net.minecraft.class_315;
import net.minecraft.class_320;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_3417;
import net.minecraft.class_408;
import net.minecraft.class_437;
import net.minecraft.class_5250;
import net.minecraft.class_5481;
import net.minecraft.class_634;
import net.minecraft.class_640;
import net.minecraft.class_7172;
import net.minecraft.class_7439;
import net.minecraft.class_746;
import net.minecraft.class_7532;
import net.minecraft.class_8685;
import net.minecraft.class_303.class_7590;
import net.minecraft.class_338.class_12233;
import net.minecraft.class_5348.class_5246;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.packet.IMixinClientboundSystemChatPacket;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.chat.EventAddChat;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.render.EventRenderScreen;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.api.utils.objects.PlayerRelation;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;

public final class Module_DDD435 extends ToggleableModule {
   private final BindSetting Ќ;
   private final BooleanSetting Λ;
   private final BooleanSetting C_01D4;
   private final BooleanSetting t;
   private final HashSet<String> Module_C74C76;
   private final BooleanSetting ArgImpl2;
   private final BooleanSetting C_0199;
   private final EnumSetting<C_0449> C_03B8;
   private final BooleanSetting Ä;
   public final BooleanSetting Ȁ;
   private final BooleanSetting Ձ;
   public static final int BindManagerBaseImpl;
   private final ColorSetting А;
   private final NumberSetting<Integer> C_0455;
   private final BooleanSetting ListItemContent$8;
   private final BooleanSetting H;
   private final NumberSetting<Float> Ǒ;
   private class_7590 Ӫ;
   private final BooleanSetting ArgImpl7;
   private final Queue<Runnable> Rusherhack$98;
   private final BooleanSetting Ջ;
   private final BooleanSetting oeaCommand;
   private final BooleanSetting ȥ;
   private final AtomicBoolean Ք;
   private final HashMap<class_7590, Rusherhack$25> NamedImpl2;
   private final Animation Module_45F40C;
   private final BooleanSetting Ѥ;
   private boolean C;
   public final NumberSetting<Integer> C_01EA;
   private final BooleanSetting AbstractCommand$4;
   public static Module_DDD435 ā;
   private final BooleanSetting Ǚ;
   private final BooleanSetting Ћ;
   public final BooleanSetting Module_82CD12;
   private final BooleanSetting Rusherhack$134;
   private static final Map e = new HashMap(13);

   public Module_DDD435() {
      super(
         CommandException.$("WBfHsyz[f"),
         org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("8w\u0011q\u0013aUl\u001d}U\u007f\u0014u\u00108\u0016p\u0014l"),
         ModuleCategory.CHAT
      );
      String var10009 = CommandException.$("wsB^S|_a");
      String var10010 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56(
         "[\u001dy\u001b\u007f\u00108\u0001p\u00108\u0018y\rq\u0018m\u00188\u0014u\u001am\u001blUw\u00138\u0019q\u001b}\u00068\u0001p\u0014lUl\u001d}U\u007f\u0014u\u00108\u0016p\u0014lU{\u0014vUp\u0014n\u00108\u0017}\u0013w\u0007}U|\u0010t\u0010l\u001cv\u00128\u0001p\u0010u"
      );
      int var10013 = 1;
      Integer var10011 = 1000;
      int var10014 = 3 & 5;
      Integer var10012 = 3 & 5;
      int var10015 = 1;
      this.C_01EA = new NumberSetting<>(var10009, var10010, var10011, var10012, 5000);
      String var10008 = CommandException.$("BVsCwHZ_s^a");
      var10009 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("'}\u001b|\u0010jUp\u0010y\u00118\u001a~Ul\u001d}Uk\u0010v\u0011}\u0007?\u00068\u0006s\u001cv");
      int var63 = 3 & 5;
      this.Module_82CD12 = new BooleanSetting(var10008, var10009, true & true);
      String var10007 = CommandException.$("j`_a_`Lw");
      var10008 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56(
         "1w\u001b?\u00018\u0011}\u0019}\u0001}U\u007f\u0014u\u00108\u0016p\u0014lUo\u001d}\u001b8\fw\u00008\u0019}\u0014n\u00108\u00148\u0006}\u0007n\u0010j"
      );
      int var53 = 3 >> 1;
      this.Ȁ = new BooleanSetting(var10007, var10008, Boolean.valueOf((3 >> 1 != 0)));
      String var10006 = CommandException.$("xsYy]`UgTv");
      var10007 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("!w\u0012\u007f\u0019}Ul\u001d}U{\u001dy\u00018\u0017y\u0016s\u0012j\u001am\u001b|");
      int var40 = 4 ^ 5;
      this.Ä = new BooleanSetting(var10006, var10007, true ^ true);
      String var10005 = CommandException.$("ygIfU\u007f|}Tf");
      int var11 = 5 >> 3;
      boolean var22 = true;
      this.Λ = new BooleanSetting(var10005, Boolean.valueOf((var11 != 0)));
      this.C_03B8 = new EnumSetting<>(
         org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("4v\u001cu\u0014l\u001cw\u001bk"),
         CommandException.$("{|S\u007f[f_2Nz_2_|N`C2Ut\u001a|_e\u001aqRsN2WwIa[u_a"),
         C_0449.OFF
      );
      String var10003 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("9}\u001b\u007f\u0001p");
      String var10004 = CommandException.$("r}M2V}Tu\u001afRw\u001asT{WsN{U|\u001aaR}O~^2J~[k\u001atU`");
      boolean var17 = true;
      Integer var10 = 150;
      int var12 = 3 >> 2;
      boolean var23 = true;
      Integer var13 = var12;
      boolean var32 = true;
      (new NumberSetting<Integer>(var10003, var10004, var10, var13, 500)).C_0455 = NumberSetting.setVisibility(() -> {
         if (Setting.getValue() != C_0449.OFF) {
            int var1 = 4 ^ 5;
            return true ^ true;
         } else {
            boolean var10003x = true;
            return false;
         }
      });
      Module_A8CD24.i();
      String var10019 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("8}\u001bl\u001cw\u001bk");
      int var10020 = 3 & 4;
      int var10022 = 1;
      this.Ձ = new BooleanSetting(var10019, Boolean.valueOf((var10020 != 0)));
      var10019 = CommandException.$("iwVt");
      var10022 = 3 >> 1;
      this.ListItemContent$8 = new BooleanSetting(var10019, Boolean.valueOf((3 >> 1 != 0)));
      String var10018 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("^\u0007q\u0010v\u0011k");
      int var10021 = 5 >> 2;
      this.AbstractCommand$4 = new BooleanSetting(var10018, Boolean.valueOf((5 >> 2 != 0)));
      String var10017 = CommandException.$("ZSuR~SuRf");
      int var106 = 3 & 4;
      int var114 = 1;
      this.ȥ = new BooleanSetting(var10017, Boolean.valueOf((var106 != 0)));
      String var10016 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("!}\rl");
      int var111 = 3 >> 1;
      this.Ǚ = new BooleanSetting(var10016, Boolean.valueOf((3 >> 1 != 0)));
      String var98 = CommandException.$("x}Vv");
      int var101 = 3 & 4;
      boolean var107 = true;
      this.t = new BooleanSetting(var98, Boolean.valueOf((var101 != 0)));
      String var83 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("<l\u0014t\u001c{");
      int var105 = 5 >> 2;
      this.ArgImpl2 = new BooleanSetting(var83, Boolean.valueOf((5 >> 2 != 0)));
      String var77 = CommandException.$("GTv_`V{Tw");
      var10014 = 3 >> 2;
      boolean var102 = true;
      this.Ѥ = new BooleanSetting(var77, Boolean.valueOf((var10014 != 0)));
      String var64 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("7y\u0016s\u0012j\u001am\u001b|");
      var10013 = 2 & 5;
      var10015 = true;
      this.H = new BooleanSetting(var64, Boolean.valueOf((var10013 != 0)));
      ColorSetting var33 = new ColorSetting(CommandException.$("QU~U`"), Color.RED);
      int var41 = 2 & 5;
      int var65 = 1;
      var33.А = ColorSetting.setAlphaAllowed((var41 != 0));
      String var54 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("^\u0007q\u0010v\u0011[\u001at\u001aj");
      String var66 = CommandException.$("GIw\u001afRw\u001auV}XsV2|`SwTv\u001aqU~U`");
      var10015 = 2 ^ 3;
      this.oeaCommand = new BooleanSetting(var54, var66, true ^ true);
      var10010 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("K\u001am\u001b|");
      var10013 = 3 & 5;
      this.C_01D4 = new BooleanSetting(var10010, true & true);
      var10009 = CommandException.$("suT}HwiwVtwa]a");
      var65 = 4 ^ 5;
      this.Rusherhack$134 = new BooleanSetting(var10009, true ^ true);
      var10008 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("V\u0014u\u0010H\u0007w\u0001}\u0016l");
      var10009 = CommandException.$("@_v[qN2C}O`\u001a|[\u007f_2\\`U\u007f\u001au[\u007f_?Yz[f");
      int var43 = 3 >> 2;
      int var68 = 1;
      this.C_0199 = new BooleanSetting(var10008, var10009, Boolean.valueOf((var43 != 0)));
      var10007 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("K\u0001j\u001ch7t\u0014v\u001eT\u001cv\u0010k");
      int var25 = 3 & 4;
      boolean var44 = true;
      this.Ћ = new BooleanSetting(var10007, Boolean.valueOf((var25 != 0)));
      var10006 = CommandException.$("s\u007f[u_BHwL{_e");
      var10007 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("H\u0007}\u0003q\u0010oUq\u0018y\u0012}\u00068\u0005w\u0006l\u0010|Uq\u001b8\u0016p\u0014l");
      int var26 = 5 >> 3;
      boolean var45 = true;
      (new BooleanSetting(var10006, var10007, Boolean.valueOf((var26 != 0)))).Ջ = BooleanSetting.onChange(
         var0 -> {
            if (Boolean.booleanValue() && Globals.mc.field_1687 != null) {
               ChatUtils.print(
                  CommandException.$("E{@t[tU\u001b2\u007fjN`[QRsN2s\u007f[u_BHwL{_e\u001aeS~V2_jJ}Iw\u001akUgH2sB\u001as^vHwIa\u001afU2S\u007f[u_2R}IfI<")
               );
               org.rusherhack.client.RusherhackImpl49.ü();
               ChatUtils.print("Please run the command to confirm: " + Ӹ.getPrefix() + "extrachat imagepreview.confirm true");
            }
         }
      );
      Object var55 = 3 & 4;
      var10018 = CommandException.$("QU|\\{H\u007f");
      var10019 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56(
         "6w\u001b~\u001cj\u00188\u0001p\u0014lUl\u001dq\u00068\u0006}\u0001l\u001cv\u00128\u0016y\u001b8\u0010`\u0005w\u0006}Ua\u001am\u00078<HUy\u0011|\u0007}\u0006k"
      );
      var114 = 3 >> 2;
      boolean var117 = true;
      BooleanSetting var103 = new BooleanSetting(var10018, var10019, Boolean.valueOf((var114 != 0)));
      int var113 = 2 ^ 3;
      var103.ArgImpl7 = BooleanSetting.setHidden(true ^ true);
      this.Ǒ = new NumberSetting<>(CommandException.$("i{@w"), 1.0F, 0.1F, 3.0F);
      var10018 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("]\u001bt\u0014j\u0012}");
      boolean var10023 = true;
      this.Ќ = new BindSetting(var10018, new KeyboardKey(340));
      this.Module_45F40C = new Animation(Easing.LINEAR, 500L);
      this.Module_C74C76 = new HashSet<>();
      int var85 = 1;
      Module_DDD435 var8 = this;
      ((Module_DDD435)var55).C = (boolean)var8;
      var85 = 5 >> 3;
      boolean var104 = true;
      this.Ք = new AtomicBoolean((var85 != 0));
      this.Rusherhack$98 = new LinkedList<>();
      this.NamedImpl2 = new HashMap<>();
      Module_DDD435 var9 = this;
      ((Module_DDD435)null).Ӫ = var9;
      ā = this;
      NumberSetting.onChange(this.Module_45F40C::setDuration);
      boolean var27 = true;
      Setting[] var15 = new Setting[3];
      boolean var28 = true;
      int var29 = 3 & 4;
      boolean var46 = true;
      var15[var29] = this.t;
      int var47 = 5 >> 2;
      var15[5 >> 2] = this.ArgImpl2;
      boolean var48 = true;
      var15[2] = this.Ѥ;
      Setting.addSubSettings(var15);
      boolean var36 = true;
      Setting[] var20 = new Setting[4];
      boolean var37 = true;
      int var38 = 3 ^ 3;
      int var56 = 1;
      var20[var38] = this.Ǚ;
      var56 = 2 ^ 3;
      var20[2 ^ 3] = this.H;
      int var58 = 1;
      var20[2] = this.А;
      var58 = true;
      var20[3] = this.oeaCommand;
      Setting.addSubSettings(var20);
      boolean var49 = true;
      Setting[] var30 = new Setting[5];
      boolean var50 = true;
      int var51 = 3 & 4;
      var68 = true;
      var30[var51] = this.ListItemContent$8;
      var68 = 3 & 5;
      var30[3 & 5] = this.AbstractCommand$4;
      int var71 = 1;
      var30[2] = this.ȥ;
      var71 = true;
      var30[3] = this.C_01D4;
      var71 = true;
      var30[4] = this.Rusherhack$134;
      Setting.addSubSettings(var30);
      var58 = true;
      Setting[] var39 = new Setting[3];
      var58 = true;
      var58 = 5 >> 3;
      int var80 = 1;
      var39[var58] = this.ArgImpl7;
      var80 = 5 >> 2;
      var39[5 >> 2] = this.Ǒ;
      boolean var82 = true;
      var39[2] = this.Ќ;
      Setting.addSubSettings(var39);
      var71 = true;
      Setting[] var52 = new Setting[11];
      var71 = true;
      var71 = 3 ^ 3;
      int var87 = 1;
      var52[var71] = this.C_01EA;
      var87 = 3 & 5;
      var52[3 & 5] = this.Module_82CD12;
      boolean var89 = true;
      var52[2] = this.Ȁ;
      var89 = true;
      var52[3] = this.Ä;
      var89 = true;
      var52[4] = this.Λ;
      var89 = true;
      var52[5] = this.C_03B8;
      var89 = true;
      var52[6] = this.C_0455;
      var89 = true;
      var52[7] = this.Ձ;
      var89 = true;
      var52[8] = this.C_0199;
      var89 = true;
      var52[9] = this.Ћ;
      var89 = true;
      var52[10] = this.Ջ;
      Module.registerSettings(var52);
   }

   private void C_0401(class_7590 var1, String var2) {
      String var6 = var2;
      Module_DDD435 var7 = this;
      class_7590 var5 = var1;
      String var4 = var6;
      Module_DDD435 var3 = var7;
      ExecutorService.execute(() -> var3.lambda$tryToDownloadAndCacheImage$9(var4, var5));
   }

   @Subscribe(stage = Stage.ALL)
   private void Module_EA4702(org.rusherhack.client.impl.events.game.render.EventCancellableImpl3 var1) {
      String var4 = Module_A8CD24.i();
      org.rusherhack.client.impl.events.game.render.EventCancellableImpl3 var10 = var1;
      Module_DDD435 var11 = this;
      Object var12 = var11;
      if (var4 == null) {
         var12 = var10;
         Event.getStage();
         AtomicBoolean.set(Stage.equals(Stage.PRE));
         Event.getStage();
         if (!Stage.equals(Stage.PRE)) {
            return;
         }
      }

      Object var9 = null;
      ((Module_DDD435)var12).Ӫ = (class_7590)var9;
   }

   @Subscribe
   private void Rusherhack$114(org.rusherhack.client.impl.events.game.render.EventCancellable$3 var1) {
      String var4;
      label164: {
         label163: {
            var4 = Module_A8CD24.i();
            var28 = var1;
            var29 = this;
            if (var4 == null) {
               C_0449 var10001 = (C_0449)Setting.getValue();
               if (C_0449.equals(C_0449.OFF)) {
                  break label163;
               }

               org.rusherhack.client.impl.events.game.render.EventCancellable$3.Rusherhack$9();
               org.rusherhack.client.impl.events.game.render.EventCancellable$3 var27 = var28;
               Module_DDD435 var26 = var29;
               class_12233.method_75811(var2 -> var26.lambda$onRenderChatString$3(var27, var2));
            }

            if (var4 == null) {
               break label164;
            }
         }

         org.rusherhack.client.impl.events.game.render.EventCancellable$3.Rusherhack$9();
         class_12233.method_75811(var0 -> Matrix3x2f.translate(0.0F, 0.0F));
      }

      boolean var10004 = true;
      org.rusherhack.client.RusherhackImpl20 var5 = new org.rusherhack.client.RusherhackImpl20(-1);
      org.rusherhack.client.impl.events.game.render.EventCancellable$3.ClickableImpl();
      class_7590.comp_896();
      class_5481.accept(var5);
      String var30;
      String var10005 = var30 = org.rusherhack.client.RusherhackImpl20.C_0573();
      int var19 = 3 >> 1;
      PlayerMessage.parse(var10005, (var19 != 0));
      String var6 = PlayerMessage.getSender();
      Boolean var10006 = (Boolean)Setting.getValue();
      Object var10007 = Boolean.booleanValue();
      if (var4 == null) {
         label153: {
            if (var10007 != 0) {
               var10007 = var28;
               org.rusherhack.client.impl.events.game.render.EventCancellable$3.Rusherhack$9();
               class_12233.method_75811(var0 -> Matrix3x2f.translate(14.0F, 0.0F));
               if (var4 != null) {
                  break label153;
               }

               if (var6 != null) {
                  class_640 var7;
                  class_640 var10010 = var7 = class_634.method_2874(var6);
                  if (var4 != null) {
                     break label153;
                  }

                  if (var10010 != null) {
                     org.rusherhack.client.impl.events.game.render.EventCancellable$3.Module_20654F();
                     class_640.method_52810();
                     int var10015 = org.rusherhack.client.impl.events.game.render.EventCancellable$3.ɳ();
                     boolean var10018 = true;
                     var10015 -= 14;
                     int var10017 = org.rusherhack.client.impl.events.game.render.EventCancellable$3.Module_F870FC();
                     boolean var10020 = true;
                     int var20 = 8;
                     int var21 = var10017;
                     org.rusherhack.client.impl.events.game.render.EventCancellable$3 var22 = var28;
                     Object var23 = var10015;
                     class_7532.method_52722((class_332)var28, (class_8685)var23, (int)var22, var21, var20);
                  }
               }
            }

            var10007 = var29.Ձ;
            Setting.getValue();
         }

         Boolean.booleanValue();
      }

      if (var4 == null) {
         if (var10007 == 0) {
            return;
         }

         var10007 = var29.ȥ;
         Boolean var10008 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var4 == null) {
         if (var10007 == 0) {
            return;
         }

         var10007 = var29.H;
         Boolean var35 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var4 == null) {
         if (var10007 == 0) {
            return;
         }

         var10007 = var29.Λ;
         Boolean var36 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      String var8;
      org.rusherhack.client.impl.render.FontRendererImpl2 var33;
      String var10012;
      label169: {
         var33 = var10007 != 0 ? org.rusherhack.client.impl.render.FontRendererImpl2.C_0478 : org.rusherhack.client.impl.render.FontRendererImpl2.Module_F69270;
         class_746.method_5477();
         var8 = class_2561.getString();
         Boolean var37 = (Boolean)Setting.getValue();
         if (Boolean.booleanValue() && var4 == null && var6 != null) {
            var10012 = var8;
            if (var4 != null) {
               break label169;
            }

            if (String.equalsIgnoreCase(var8)) {
               return;
            }
         }

         var10012 = CommandException.$("2");
      }

      String.split(var10012);
      double var31 = (double)org.rusherhack.client.impl.events.game.render.EventCancellable$3.ɳ();
      org.rusherhack.client.impl.events.game.render.EventCancellable$3 var32 = var28;
      int var9 = ((Object[])var28).length;
      org.rusherhack.client.impl.events.game.render.EventCancellable$3 var10013 = 3 & 4;
      boolean var39 = true;
      org.rusherhack.client.impl.events.game.render.EventCancellable$3 var10 = var10013;

      while (var10013 < var9) {
         org.rusherhack.client.impl.events.game.render.EventCancellable$3 var11 = ((Object[])var32)[var10];
         var10013 = var11;
         double var12 = IFontRenderer.getStringWidth((String)var11);
         String var40 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("$");
         String var24 = "";
         String.replace(var40, var24);
         String var10016 = CommandException.$(",");
         String var25 = "";
         String var34 = String.replace(var10016, var25);
         boolean var41 = HashSet.contains(String.toLowerCase());
         if (var4 == null) {
            if (var41) {
               Boolean var10019;
               label108: {
                  if (var4 == null) {
                     var10019 = (Boolean)Setting.getValue();
                     if (Boolean.booleanValue()) {
                        boolean var10021 = String.equalsIgnoreCase(var8);
                        if (var4 != null) {
                           break label108;
                        }

                        if (!var10021) {
                           ColorSetting.getValueRGB();
                           break label108;
                        }
                     }
                  }

                  var10019 = ColorSetting.getValueRGB();
               }

               Boolean var14 = var10019;
               org.rusherhack.client.impl.events.game.render.EventCancellable$3.Rusherhack$9();
               int var10024 = 3 >> 1;
               double var43 = var31 - (3 >> 1);
               int var10023 = org.rusherhack.client.impl.events.game.render.EventCancellable$3.Module_F870FC();
               int var10026 = 3 >> 1;
               var10023 -= 3 >> 1;
               double var45 = var31 + (int)var12;
               int var10027 = 4 ^ 5;
               double var46 = var45 + (4 ^ 5);
               var10026 = org.rusherhack.client.impl.events.game.render.EventCancellable$3.Module_F870FC();
               var10027 = var33 + (int)IFontRenderer.getFontHeight();
               float[] var10030 = ColorUtils.getRGBA(org.rusherhack.client.impl.events.game.render.EventCancellable$3.Ũ());
               boolean var10033 = true;
               class_12233.method_75809((int)var28, var10026, var10027, (int)var14, ColorUtils.transparency((int)var28, var10030[3]));
            }

            double var42 = var33 + IFontRenderer.getStringWidth(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("8"));
            var10++;
            var31 = var12 + (int)var42;
         }
      }
   }

   @Subscribe(priority = 700)
   private void Module_DC0F83(EventPacket$Receive var1) {
      String var4 = Module_A8CD24.i();
      class_2596 var13;
      class_2596 var10001 = var13 = EventPacket.getPacket();
      if (var4 == null) {
         if (!(var10001 instanceof class_7439)) {
            return;
         }

         var10001 = var13;
      }

      class_7439 var5 = (class_7439)var10001;
      class_2561 var14 = class_7439.comp_763();
      IMixinClientboundSystemChatPacket var15 = (IMixinClientboundSystemChatPacket)EventPacket.getPacket();
      Boolean var10004 = (Boolean)Setting.getValue();
      class_2561 var10005 = Boolean.booleanValue();
      if (var4 == null) {
         if (var10005 == false) {
            return;
         }

         var10005 = var14;
         class_2561.getString();
         String.contains(CommandException.$("\u0018"));
      }

      if (var10005 != false) {
         class_5250 var16 = class_2561.method_43473();
         class_5250 var12 = var16;
         class_5246 var10006 = (var1x, var2) -> lambda$onPacketReceive$6(var12, var1x, var2);
         class_2583 var11 = class_2583.field_24360;
         class_2561.method_27658(var10006, var11);
         IMixinClientboundSystemChatPacket.setContent(var16);
      }
   }

   @Subscribe
   private void BooleanSetting$4(EventAddChat var1) {
      String var4 = Module_A8CD24.i();
      Module_DDD435 var6 = this;
      if (var4 == null && Globals.mc.field_1724 == null) {
         org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("%t\u0014a\u0010j");
      } else {
         class_746.method_5477();
      }

      String var5;
      PlayerMessage var8;
      Boolean var10007;
      label25: {
         var5 = class_2561.getString();
         var21 = class_2561.method_43473();
         EventAddChat.getChatComponent();
         class_5250 var7 = class_2561.method_27661();
         String var10005 = ChatUtils.stripFormatting(class_5250.getString());
         int var10006 = 3 >> 2;
         int var10008 = 1;
         int var14 = var10006;
         var8 = PlayerMessage.parse(var10005, (var14 != 0));
         if (var4 == null) {
            var10007 = (Boolean)Setting.getValue();
            if (Boolean.booleanValue()) {
               var10008 = -1;
               boolean var10010 = true;
               break label25;
            }
         }

         var10007 = ColorSetting.getValueRGB();
      }

      class_2583.method_36139((int)var10007);
      class_2583.method_10982((Boolean)Setting.getValue());
      class_2583.method_10978((Boolean)Setting.getValue());
      class_2583 var9 = class_2583.method_30938((Boolean)Setting.getValue());
      class_2583 var20 = var9;
      class_5250 var19 = var21;
      PlayerMessage var18 = var8;
      String var17 = var5;
      Module_DDD435 var16 = var6;
      class_5246 var10014 = (var5x, var6x) -> var16.lambda$onAddChatComponent$7(var17, var18, var19, var20, var5x, var6x);
      class_2583 var15 = class_2583.field_24360;
      class_5250.method_27658(var10014, var15);
      EventAddChat.setChatComponent(var21);
      Animation.restart();
      Animation.play();
   }

   @Subscribe(stage = Stage.POST)
   private void Չ(EventRenderScreen var1) {
      Module_DDD435 var5 = this;
      Module_A8CD24.i();
      class_437 var37 = EventRenderScreen.getScreen();
      EventRenderScreen var4 = var1;
      Boolean var10002 = (Boolean)Setting.getValue();
      BooleanSetting var10003 = Boolean.booleanValue();
      if (var4 == null) {
         if (var10003 == false) {
            return;
         }

         var10003 = var5.ArgImpl7;
         Boolean var10004 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      label137: {
         if (var4 == null) {
            if (var10003 == false) {
               return;
            }

            if (var4 != null) {
               break label137;
            }

            var10003 = var37 instanceof class_408;
         }

         if (var10003 == false) {
            return;
         }
      }

      double var7 = EventRenderScreen.getMouseX();
      double var9 = EventRenderScreen.getMouseY();
      class_7590 var38 = ((Module_DDD435)var1).Ӫ;
      if (((Module_DDD435)var1).Ӫ != null) {
         Object var10006 = var38;
         if (var4 == null) {
            if (!HashMap.containsKey(var38)) {
               boolean var48 = true;
               org.rusherhack.client.RusherhackImpl20 var41 = new org.rusherhack.client.RusherhackImpl20(-1);
               class_7590.comp_896();
               class_5481.accept(var41);
               String var43 = org.rusherhack.client.RusherhackImpl20.C_0573();
               Pattern.matcher(var43);
               Matcher.results();
               Optional var12 = Stream.findFirst();
               if (var4 == null) {
                  if (Optional.isEmpty()) {
                     return;
                  }

                  Optional.get();
               }

               String var45 = MatchResult.group();
               String.toLowerCase();
               String var53 = String.startsWith(CommandException.$("RfNb"));
               if (var4 == null) {
                  if (var53 == false) {
                     return;
                  }

                  var53 = var45;
                  String.toLowerCase();
                  if (var4 != null) {
                     return;
                  }

                  String.endsWith(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("[r\u0005\u007f"));
               }

               if (var53 == false) {
                  String.toLowerCase();
                  if (var4 != null) {
                     return;
                  }

                  if (!String.endsWith(CommandException.$("<Pb_u"))) {
                     String.toLowerCase();
                     if (var4 != null) {
                        return;
                     }

                     if (!String.endsWith(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("[h\u001b\u007f"))) {
                        return;
                     }
                  }
               }

               HashMap.put(var38, new Rusherhack$25());
               String var19 = var45;
               C_0401(var38, var19);
               return;
            }

            var10006 = var5.NamedImpl2;
         }

         Rusherhack$25 var6;
         if (var4 == null && (var6 = (Rusherhack$25)HashMap.get(var10006)).Ǘ) {
            EventRenderScreen.getGraphics();
            String var10009 = CommandException.$("|sS~_v\u001afU2V}[v\u001a{Ws]w");
            Object var47 = (int)(var7 + 10.0);
            int var49 = (int)(var9 + 10.0);
            Color var51 = Color.RED;
            int var20 = Color.getRGB();
            Color var21 = var51;
            int var22 = var49;
            Object var23 = var47;
            class_332.method_25303((class_327)var10009, (String)var23, var22, (int)var21, var20);
         } else if (org.rusherhack.client.AutoCloseableImpl.и() == null) {
            EventRenderScreen.getGraphics();
            String var46 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("9w\u0014|\u001cv\u00128\u001cu\u0014\u007f\u00106[6");
            Object var10011 = (int)(var7 + 10.0);
            int var50 = (int)(var9 + 10.0);
            Color var10013 = Color.WHITE;
            int var24 = Color.getRGB();
            Color var25 = var10013;
            int var26 = var50;
            Object var27 = var10011;
            class_332.method_25303((class_327)var46, (String)var27, var26, (int)var25, var24);
         } else {
            double var10007 = 2.0;
            class_315.method_42474();
            double var10010 = (Integer)class_7172.method_41753() / Integer.intValue();
            double var11 = class_310.method_22683() * (class_1041.method_4489() / 1080.0);
            double var10012 = 20000.0 * var11;
            IKey var10014 = (IKey)Setting.getValue();
            int var10015 = IKey.isKeyDown();
            if (var4 == null) {
               if (var10015 != 0) {
                  var10015 = 4;
                  boolean var10017 = true;
               } else {
                  var10015 = 1;
               }
            }

            double var52 = var10014 * var10015;
            double var13 = (Float)Setting.getValue() * Float.floatValue();
            float var10018 = org.rusherhack.client.AutoCloseableImpl.Ԁ();
            var11 = (int)Math.sqrt(var6 / org.rusherhack.client.AutoCloseableImpl.ӝ() * var13);
            var13 /= var11;
            int var40 = (int)var11;
            int var39 = (int)(var13 - (var40 - var11));
            EventRenderScreen.getGraphics();
            class_2960 var10022 = org.rusherhack.client.AutoCloseableImpl.и();
            int var10023 = (int)(var7 + 10.0);
            int var10024 = (int)(var9 + 10.0) - var39;
            int var28 = var39;
            int var29 = var40;
            int var30 = var39;
            int var31 = var40;
            float var32 = 0.0F;
            float var33 = 0.0F;
            int var34 = var10024;
            int var35 = var10023;
            class_2960 var36 = var10022;
            class_332.method_25290((RenderPipeline)var6, var36, var35, var34, var33, var32, var31, var30, var29, var28);
         }
      }
   }

   private int Module_0285D3() {
      double var10000 = 9.0;
      class_315.method_42546();
      return (int)((Double)class_7172.method_41753() * (Double.doubleValue() + 1.0));
   }

   private void C_01D2(class_7590 param1, Matrix3x2f param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 0
      // 001: astore 6
      // 003: aload 6
      // 005: invokestatic org/rusherhack/client/impl/Module_DDD435.Module_0285D3 ()I
      // 008: istore 5
      // 00a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 00d: checkcast net/minecraft/class_310
      // 010: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 013: invokestatic net/minecraft/class_315.method_42556 ()Lnet/minecraft/class_7172;
      // 016: invokestatic net/minecraft/class_7172.method_41753 ()Ljava/lang/Object;
      // 019: checkcast java/lang/Double
      // 01c: invokestatic java/lang/Double.doubleValue ()D
      // 01f: invokestatic net/minecraft/class_338.method_1806 (D)I
      // 022: i2f
      // 023: f2d
      // 024: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 027: checkcast net/minecraft/class_310
      // 02a: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 02d: invokestatic net/minecraft/class_315.method_42554 ()Lnet/minecraft/class_7172;
      // 030: invokestatic net/minecraft/class_7172.method_41753 ()Ljava/lang/Object;
      // 033: checkcast java/lang/Double
      // 036: invokestatic java/lang/Double.doubleValue ()D
      // 039: ddiv
      // 03a: invokestatic net/minecraft/class_3532.method_15384 (D)I
      // 03d: istore 0
      // 03e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 041: checkcast net/minecraft/class_310
      // 044: getfield net/minecraft/class_310.field_1705 Lnet/minecraft/class_329;
      // 047: invokestatic net/minecraft/class_329.method_1738 ()I
      // 04a: aload 1
      // 04b: invokestatic net/minecraft/class_303$class_7590.comp_895 ()I
      // 04e: isub
      // 04f: istore 1
      // 050: aload 6
      // 052: checkcast org/rusherhack/client/impl/Module_DDD435
      // 055: getfield org/rusherhack/client/impl/Module_DDD435.C_03B8 Lorg/rusherhack/core/setting/EnumSetting;
      // 058: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 05b: checkcast org/rusherhack/client/impl/C_0449
      // 05e: invokestatic org/rusherhack/client/impl/C_0449.ordinal ()I
      // 061: lookupswitch 167 2 1 27 2 106
      // 07c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 07f: goto 089
      // 082: checkcast java/lang/Throwable
      // 085: invokestatic org/rusherhack/client/impl/Module_DDD435.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 088: athrow
      // 089: bipush 0
      // 08a: ifne 089
      // 08d: checkcast net/minecraft/class_310
      // 090: getfield net/minecraft/class_310.field_1705 Lnet/minecraft/class_329;
      // 093: invokestatic net/minecraft/class_329.method_1743 ()Lnet/minecraft/class_338;
      // 096: checkcast org/rusherhack/client/api/accessors/gui/IMixinChatComponent
      // 099: invokestatic org/rusherhack/client/api/accessors/gui/IMixinChatComponent.getChatScrollbarPos ()I
      // 09c: ifne 108
      // 09f: goto 0a9
      // 0a2: checkcast java/lang/Throwable
      // 0a5: invokestatic org/rusherhack/client/impl/Module_DDD435.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a8: athrow
      // 0a9: aload 2
      // 0aa: fconst_0
      // 0ab: iload 5
      // 0ad: i2d
      // 0ae: iload 5
      // 0b0: i2d
      // 0b1: aload 6
      // 0b3: checkcast org/rusherhack/client/impl/Module_DDD435
      // 0b6: getfield org/rusherhack/client/impl/Module_DDD435.Module_45F40C Lorg/rusherhack/core/animation/Animation;
      // 0b9: invokestatic org/rusherhack/core/animation/Animation.get ()D
      // 0bc: dmul
      // 0bd: dsub
      // 0be: d2f
      // 0bf: invokestatic org/joml/Matrix3x2f.translate (FF)Lorg/joml/Matrix3x2f;
      // 0c2: pop
      // 0c3: return
      // 0c4: checkcast java/lang/Throwable
      // 0c7: invokestatic org/rusherhack/client/impl/Module_DDD435.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ca: athrow
      // 0cb: aload 2
      // 0cc: iload 0
      // 0cd: ineg
      // 0ce: i2f
      // 0cf: iload 0
      // 0d0: i2f
      // 0d1: iload 1
      // 0d2: i2f
      // 0d3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0d6: checkcast org/rusherhack/client/api/accessors/client/IMixinMinecraft
      // 0d9: invokestatic org/rusherhack/client/api/accessors/client/IMixinMinecraft.getTimer ()Lnet/minecraft/class_9779$class_9781;
      // 0dc: bipush 3
      // 0dd: bipush 4
      // 0de: iand
      // 0df: bipush 1
      // 0e0: dup
      // 0e1: pop2
      // 0e2: invokestatic net/minecraft/class_9779$class_9781.method_60637 (Z)F
      // 0e5: fadd
      // 0e6: ldc_w 50.0
      // 0e9: fmul
      // 0ea: aload 6
      // 0ec: checkcast org/rusherhack/client/impl/Module_DDD435
      // 0ef: getfield org/rusherhack/client/impl/Module_DDD435.C_0455 Lorg/rusherhack/core/setting/NumberSetting;
      // 0f2: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0f5: checkcast java/lang/Integer
      // 0f8: invokestatic java/lang/Integer.intValue ()I
      // 0fb: i2f
      // 0fc: fdiv
      // 0fd: fconst_1
      // 0fe: invokestatic java/lang/Math.min (FF)F
      // 101: fmul
      // 102: fadd
      // 103: fconst_0
      // 104: invokestatic org/joml/Matrix3x2f.translate (FF)Lorg/joml/Matrix3x2f;
      // 107: pop
      // 108: return
   }

   @Subscribe(stage = Stage.PRE)
   private void RusherhackImpl16(EventUpdate var1) {
      Module_A8CD24.i();
      Set var10002 = HashMap.entrySet();
      Set.removeIf(var0 -> {
         String var3 = Module_A8CD24.i();
         System.currentTimeMillis();
         long var10001 = var0 - ((Rusherhack$25)Entry.getValue()).Rusherhack$45;
         if (TimeUnit.MINUTES > TimeUnit.toMillis(5L)) {
            Rusherhack$25 var10003 = (Rusherhack$25)Entry.getValue();
            org.rusherhack.client.AutoCloseableImpl.close();
            int var10006 = 3 >> 1;
            return (3 >> 1 != 0);
         } else {
            boolean var10004 = true;
            return false;
         }
      });
      Set var4 = var10002;
      if (var4 == null) {
         if (Queue.isEmpty()) {
            return;
         }

         Queue.poll();
      }

      Runnable.run();
   }

   @Subscribe
   private void EventCancellableImpl2(EventUpdate var1) {
      String var4 = Module_A8CD24.i();
      Module_DDD435 var14 = this;
      IFeature var10000 = var14.C;
      if (var4 == null) {
         if (var14.C) {
            float var10 = 1.0F;
            float var11 = 1.0F;
            class_746.method_5783(class_3417.field_14627, var11, var10);
            int var10002 = 3 >> 2;
            boolean var10004 = true;
            int var12 = var10002;
            var14.C = (var12 != 0);
         }

         var10000 = var14.Ձ;
         Boolean var10001 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var4 == null) {
         if (var10000 == false) {
            return;
         }

         var10000 = var14;
         HashSet.clear();
         Boolean var16 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var4 == null) {
         if (var10000 != false) {
            class_310.method_1548();
            class_320.method_1676();
            HashSet.add(String.toLowerCase());
         }

         var10000 = var14.AbstractCommand$4;
         Boolean var15 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var10000 != false) {
         org.rusherhack.client.RusherhackImpl49.Ӗ();
         Ƽ.getFriends();
         Iterator var13 = List.iterator();

         while (Iterator.hasNext()) {
            PlayerRelation var5 = (PlayerRelation)Iterator.next();
            PlayerRelation.username();
            HashSet.add(String.toLowerCase());
         }
      }
   }

   public class_327 Rusherhack$141(class_327 var1) {
      String var4 = Module_A8CD24.i();
      class_327 var5 = var1;
      Module_DDD435 var6 = this;
      Object var10001 = ToggleableModule.isToggled();
      if (var4 == null) {
         if (var10001 == 0) {
            return var5;
         }

         var10001 = var6.Λ;
         Boolean var10002 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var4 == null) {
         if (var10001 == 0) {
            return var5;
         }

         var10001 = var6.Ք;
         AtomicBoolean.get();
      }

      return var10001 != 0 ? org.rusherhack.client.impl.render.FontRendererImpl2.Module_425F2B() : var5;
   }

   @Subscribe
   private void Û(org.rusherhack.client.impl.events.game.render.EventCancellable$2 var1) {
      org.rusherhack.client.impl.events.game.render.EventCancellable$2 var14 = var1;
      Module_DDD435 var15 = this;
      Module_A8CD24.i();
      class_332 var10002 = org.rusherhack.client.impl.events.game.render.EventCancellable$2.Rusherhack$129();
      Matrix3x2fStack var7 = class_332.method_51448();
      class_332 var4 = var10002;
      Boolean var10003 = (Boolean)Setting.getValue();
      Setting var10004 = Boolean.booleanValue();
      if (var4 == null) {
         if (var10004 != false) {
            int var10006 = org.rusherhack.client.impl.events.game.render.EventCancellable$2.C_03D8();
            boolean var10009 = true;
            org.rusherhack.client.impl.events.game.render.EventCancellable$2.Α(var10006 + 14);
         }

         var10004 = var15.Ջ;
         Boolean var10005 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      label101:
      if (var4 == null) {
         if (var10004 != false) {
            var10004 = var15.ArgImpl7;
            Boolean var16 = (Boolean)Setting.getValue();
            boolean var19 = Boolean.booleanValue();
            if (var4 != null) {
               break label101;
            }

            if (var19) {
               var19 = Globals.mc.field_1755 instanceof class_408;
               if (var4 != null) {
                  break label101;
               }

               if (var19) {
                  class_312.method_1603();
                  double var22 = class_310.method_22683() * class_1041.method_4486();
                  int var6 = (int)(class_310.method_22683() / class_1041.method_4480());
                  class_312.method_1604();
                  double var10014 = class_310.method_22683() * class_1041.method_4502();
                  int var5 = (int)(class_310.method_22683() / class_1041.method_4507());
                  if (var4 != null) {
                     break label101;
                  }

                  if (var14 >= org.rusherhack.client.impl.events.game.render.EventCancellable$2.ƥ()) {
                     if (var4 != null) {
                        break label101;
                     }

                     if (var14 <= org.rusherhack.client.impl.events.game.render.EventCancellable$2.C_03D8()) {
                        if (var4 != null) {
                           break label101;
                        }

                        if (var14 >= org.rusherhack.client.impl.events.game.render.EventCancellable$2.Ћ()) {
                           if (var4 != null) {
                              break label101;
                           }

                           if (org.rusherhack.client.impl.events.game.render.EventCancellable$2.Rusherhack$10() <= var15 + Module_0285D3()) {
                              class_7590 var12 = org.rusherhack.client.impl.events.game.render.EventCancellable$2.Rusherhack();
                              ((Module_DDD435)var14).Ӫ = var12;
                           }
                        }
                     }
                  }
               }
            }
         }

         var10004 = var15.Ä;
         Boolean var17 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      label105: {
         if (var4 == null) {
            if (var10004 == false) {
               int var10007 = 3 >> 1;
               EventCancellable.setCancelled((3 >> 1 != 0));
               return;
            }

            if (var4 != null) {
               break label105;
            }

            var10004 = var15.C_03B8;
            C_0449 var18 = (C_0449)Setting.getValue();
            C_0449.equals(C_0449.OFF);
         }

         if (var10004 != false) {
            return;
         }
      }

      class_7590 var21 = org.rusherhack.client.impl.events.game.render.EventCancellable$2.Rusherhack();
      Matrix3x2fStack var13 = var7;
      C_01D2(var21, (Matrix3x2f)var13);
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
