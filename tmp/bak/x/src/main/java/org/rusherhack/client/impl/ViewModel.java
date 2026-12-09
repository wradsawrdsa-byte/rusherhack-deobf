/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Quaternionfc
 */
package org.rusherhack.client.impl;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1268;
import net.minecraft.class_1306;
import net.minecraft.class_151;
import net.minecraft.class_308;
import net.minecraft.class_3532;
import net.minecraft.class_7833;
import org.joml.Quaternionfc;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$301;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.events.game.render.EventCancellableImpl;
import org.rusherhack.client.impl.events.game.render.Event$3;
import org.rusherhack.client.impl.render.GlobalsImpl13;
import org.rusherhack.client.impl.field337;
import org.rusherhack.client.impl.method41;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ViewModel
extends ToggleableModule {
    private final BooleanSetting field316;
    private final BooleanSetting field186;
    private final NumberSetting<Integer> method13;
    public final NumberSetting<Float> field361;
    private final NumberSetting<Float> field116;
    private final NumberSetting<Float> string12;
    private final NumberSetting<Float> field592;
    private final NumberSetting<Float> string31;
    private final BooleanSetting field48;
    private final EnumSetting<Rusherhack$301> invoke57;
    private final BooleanSetting field233;
    private final BooleanSetting field115;
    private final NumberSetting<Integer> field306;
    private final BooleanSetting field97;
    private final NumberSetting<Float> string85;
    private final NumberSetting<Integer> field543;
    private final NumberSetting<Integer> method25;
    private final BooleanSetting field258;
    private final NumberSetting<Float> field541;
    private final BooleanSetting field367;
    private GpuBufferSlice field446;
    private final NumberSetting<Integer> field145;
    private final NumberSetting<Float> field225;
    public static ViewModel invoke22;
    private final BooleanSetting field192;
    private final NumberSetting<Float> method58;
    private final GlobalsImpl13 field540;
    private final NumberSetting<Float> string67;
    private final GpuBuffer G;
    private final NumberSetting<Float> field317;
    private final BooleanSetting field497;
    private final NumberSetting<Float> invoke13;
    private final NumberSetting<Integer> field208;
    private final BooleanSetting field568;
    private final BooleanSetting field273;
    private final NumberSetting<Float> string124;
    private final BooleanSetting field43;
    private final BooleanSetting field126;
    private final NumberSetting<Integer> invoke84;
    private final BooleanSetting string52;
    private final NumberSetting<Integer> field409;
    private final BooleanSetting field621;
    private final BooleanSetting field350;
    private final BooleanSetting string122;
    private final ColorSetting string44;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

// [decompilation] body replaced: obfuscated control flow
    @Subscribe
    private void field123(Event$3 var1_1) {

    }
    public ViewModel() {
        super("ViewModel", "Modify your viewmodel", ModuleCategory.RENDER);
        long l = a ^ 0x3410DE0D269FL;
        ViewModel module_B1E7B6 = this;
        long unused0 = 0x14FA0D5101DAE05DL ^ l;
        long unused1 = 0x6CB22990E9B7398DL ^ l;
        ViewModel module_B1E7B62 = module_B1E7B6;
        long unused2 = 0x4E53A035CA86436FL ^ l;
        long unused3 = 0x68BB4315520AA3F0L ^ l;
        module_B1E7B6.field316 = new BooleanSetting(BlockReference.$("Shader"), Notification.$("Use outline shader from ESP module"), (2 & 5) != 0);
        ViewModel module_B1E7B63 = module_B1E7B6;
        long unused4 = 0x2A21EC36ECD7B621L ^ l;
        long unused5 = 0x275E49EE6710FEE8L ^ l;
        module_B1E7B62.string44 = new ColorSetting(BlockReference.$("Color"), Notification.$("Color of the shader"), Color.RED).setAlphaAllowed((3 ^ 3) != 0).setThemeSync((3 & 4) != 0).setRainbow((4 ^ 5) != 0);
        ViewModel module_B1E7B64 = module_B1E7B6;
        long unused6 = 0x33D053578CC8930FL ^ l;
        BooleanSetting booleanSetting = new BooleanSetting(BlockReference.$("RainbowGradient"), 3 >> 1);
        CallSite callSite = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8284126273905963060L, (long)l);
        Objects.requireNonNull(callSite);
        module_B1E7B6.string122 = booleanSetting.setVisibility(((ColorSetting)((Object)callSite))::isRainbow);
        String string = field337.field608();
        ViewModel module_B1E7B65 = module_B1E7B6;
        ViewModel module_B1E7B66 = module_B1E7B6;
        long unused7 = 0x98D775A82929A93L ^ l;
        long unused8 = 0x4D52571365D1EDB0L ^ l;
        module_B1E7B66.field192 = new BooleanSetting(Notification.$("Fill"), BlockReference.$("Fill the inside of the object"), (4 ^ 5) != 0);
        ViewModel module_B1E7B67 = module_B1E7B6;
        long unused9 = 0x3F1D7A6CF2C9C07AL ^ l;
        long unused10 = 0x4ADD5A52FFD9E977L ^ l;
        module_B1E7B65.invoke57 = new EnumSetting<method41>("Filling", BlockReference.$("How the inside of the object should be filled"), method41.FLAT);
        ViewModel module_B1E7B68 = module_B1E7B6;
        long unused11 = 0x5CCCEF1F7D7691B4L ^ l;
        module_B1E7B67.field306 = new NumberSetting<Integer>("Opacity", (int)80, 3 ^ 3, (int)255);
        ViewModel module_B1E7B69 = module_B1E7B6;
        long unused12 = 0x6220FAFD2B440182L ^ l;
        long unused13 = 0x3A3CCBE19EBBAFAFL ^ l;
        module_B1E7B65.field48 = new BooleanSetting(BlockReference.$("Outline"), Notification.$("Outline the object"), (2 ^ 3) != 0);
        ViewModel module_B1E7B610 = module_B1E7B6;
        long unused14 = 0x44A0C2B61A82EA85L ^ l;
        module_B1E7B65.field543 = new NumberSetting<Integer>(BlockReference.$("Width"), 3, 3 & 5, (int)50);
        ViewModel module_B1E7B611 = module_B1E7B6;
        long unused15 = 0x48A644E13E21B233L ^ l;
        long unused16 = 0x7CE3A063F1AF5432L ^ l;
        module_B1E7B65.field97 = new BooleanSetting(Notification.$("Fade"), BlockReference.$("Fade the outline"), (4 ^ 5) != 0);
        ViewModel module_B1E7B612 = module_B1E7B6;
        long unused17 = 0x2AF29CFEBC04EFBCL ^ l;
        module_B1E7B65.field361 = new NumberSetting<Float>(Notification.$("FOV"), Float.valueOf(75.0f), Float.valueOf(10.0f), Float.valueOf(150.0f)).incremental(1.0);
        ViewModel module_B1E7B613 = module_B1E7B6;
        long unused18 = 0x1E3A54F4B14C3A82L ^ l;
        module_B1E7B65.field43 = new BooleanSetting(BlockReference.$("Hands"), 5 >> 3);
        ViewModel module_B1E7B614 = module_B1E7B6;
        long unused19 = 0x7209E4E1B52E2B93L ^ l;
        long unused20 = 0x239756AEB6A5410CL ^ l;
        module_B1E7B65.field186 = new BooleanSetting(Notification.$("Sway"), BlockReference.$("Toggle vanilla motion sway"), (2 ^ 3) != 0);
        ViewModel module_B1E7B615 = module_B1E7B6;
        long unused21 = 0x2F62180AF15BF240L ^ l;
        long unused22 = 0x56A38E910F7F08C4L ^ l;
        module_B1E7B65.field258 = new BooleanSetting(Notification.$("Shadow"), BlockReference.$("Toggle vanilla shadow"), 5 >> 2);
        ViewModel module_B1E7B616 = module_B1E7B6;
        long unused23 = 0x1F2E9E8E3A8143C6L ^ l;
        module_B1E7B65.field497 = new BooleanSetting(Notification.$("Left"), (2 ^ 3) != 0);
        ViewModel module_B1E7B617 = module_B1E7B6;
        long unused24 = 0x6DD0F1AC2673668DL ^ l;
        module_B1E7B65.field233 = new BooleanSetting(BlockReference.$("Scale"), (4 ^ 5) != 0);
        ViewModel module_B1E7B618 = module_B1E7B6;
        module_B1E7B65.invoke13 = new NumberSetting<Float>(Notification.$("{"), Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(2.0f)).incremental(0.1);
        ViewModel module_B1E7B619 = module_B1E7B6;
        module_B1E7B65.field317 = new NumberSetting<Float>(BlockReference.$("7"), Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(2.0f)).incremental(0.1);
        ViewModel module_B1E7B620 = module_B1E7B6;
        module_B1E7B65.string31 = new NumberSetting<Float>(Notification.$("y"), Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(2.0f)).incremental(0.1);
        ViewModel module_B1E7B621 = module_B1E7B6;
        long unused25 = 0x2FBBA6045AF39618L ^ l;
        module_B1E7B65.string52 = new BooleanSetting(BlockReference.$("Rotate"), (3 & 5) != 0);
        ViewModel module_B1E7B622 = module_B1E7B6;
        module_B1E7B65.field409 = new NumberSetting<Integer>(Notification.$("{"), 5 >> 3, 3 ^ 3, (int)360);
        ViewModel module_B1E7B623 = module_B1E7B6;
        module_B1E7B65.field145 = new NumberSetting<Integer>(BlockReference.$("7"), 3 & 4, 2 & 5, (int)360);
        ViewModel module_B1E7B624 = module_B1E7B6;
        module_B1E7B65.field208 = new NumberSetting<Integer>(Notification.$("y"), 2 & 5, 3 >> 2, (int)360);
        ViewModel module_B1E7B625 = module_B1E7B6;
        long unused26 = 0x32304D461F86B453L ^ l;
        module_B1E7B65.field568 = new BooleanSetting(BlockReference.$("Offset"), (3 & 5) != 0);
        ViewModel module_B1E7B626 = module_B1E7B6;
        long unused27 = 0x7FA7C4A9619999DAL ^ l;
        module_B1E7B65.field115 = new BooleanSetting(Notification.$("WhileEating"), 3 >> 2);
        ViewModel module_B1E7B627 = module_B1E7B6;
        module_B1E7B65.string12 = new NumberSetting<Float>(BlockReference.$("6"), Float.valueOf(0.0f), Float.valueOf(-3.0f), Float.valueOf(3.0f)).incremental(0.1);
        ViewModel module_B1E7B628 = module_B1E7B6;
        module_B1E7B65.method58 = new NumberSetting<Float>(Notification.$("z"), Float.valueOf(0.0f), Float.valueOf(-3.0f), Float.valueOf(3.0f)).incremental(0.1);
        ViewModel module_B1E7B629 = module_B1E7B6;
        module_B1E7B65.string124 = new NumberSetting<Float>(BlockReference.$("4"), Float.valueOf(0.0f), Float.valueOf(-3.0f), Float.valueOf(3.0f)).incremental(0.1);
        ViewModel module_B1E7B630 = module_B1E7B6;
        long unused28 = 0x746B5963F642A694L ^ l;
        module_B1E7B65.field350 = new BooleanSetting("Right", (2 ^ 3) != 0);
        ViewModel module_B1E7B631 = module_B1E7B6;
        long unused29 = 0x645A016A3FECCC7BL ^ l;
        module_B1E7B65.field621 = new BooleanSetting(BlockReference.$("Scale"), 3 >> 1);
        ViewModel module_B1E7B632 = module_B1E7B6;
        module_B1E7B65.field541 = new NumberSetting<Float>(Notification.$("{"), Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(2.0f)).incremental(0.1);
        ViewModel module_B1E7B633 = module_B1E7B6;
        module_B1E7B65.field592 = new NumberSetting<Float>(BlockReference.$("7"), Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(2.0f)).incremental(0.1);
        ViewModel module_B1E7B634 = module_B1E7B6;
        module_B1E7B65.field225 = new NumberSetting<Float>(Notification.$("y"), Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(2.0f)).incremental(0.1);
        ViewModel module_B1E7B635 = module_B1E7B6;
        long unused30 = 0x31E4A66AE0E06A57L ^ l;
        module_B1E7B65.field273 = new BooleanSetting(BlockReference.$("Rotate"), (2 ^ 3) != 0);
        ViewModel module_B1E7B636 = module_B1E7B6;
        module_B1E7B65.method25 = new NumberSetting<Integer>(Notification.$("{"), 3 ^ 3, 3 & 4, (int)360);
        ViewModel module_B1E7B637 = module_B1E7B6;
        module_B1E7B65.method13 = new NumberSetting<Integer>(BlockReference.$("7"), 2 & 5, 2 & 5, (int)360);
        ViewModel module_B1E7B638 = module_B1E7B6;
        module_B1E7B65.invoke84 = new NumberSetting<Integer>(Notification.$("y"), 3 >> 2, 5 >> 3, (int)360);
        ViewModel module_B1E7B639 = module_B1E7B6;
        long unused31 = 0xDCDE0FD5C17D98AL ^ l;
        module_B1E7B65.field367 = new BooleanSetting(BlockReference.$("Offset"), (4 ^ 5) != 0);
        ViewModel module_B1E7B640 = module_B1E7B6;
        long unused32 = 0x6455DFA00C325BFAL ^ l;
        module_B1E7B65.field126 = new BooleanSetting(Notification.$("WhileEating"), (2 & 5) != 0);
        ViewModel module_B1E7B641 = module_B1E7B6;
        module_B1E7B65.string85 = new NumberSetting<Float>(BlockReference.$("6"), Float.valueOf(0.0f), Float.valueOf(-3.0f), Float.valueOf(3.0f)).incremental(0.1);
        ViewModel module_B1E7B642 = module_B1E7B6;
        module_B1E7B65.string67 = new NumberSetting<Float>(Notification.$("z"), Float.valueOf(0.0f), Float.valueOf(-3.0f), Float.valueOf(3.0f)).incremental(0.1);
        ViewModel module_B1E7B643 = module_B1E7B6;
        module_B1E7B65.field116 = new NumberSetting<Float>(BlockReference.$("4"), Float.valueOf(0.0f), Float.valueOf(-3.0f), Float.valueOf(3.0f)).incremental(0.1);
        ViewModel module_B1E7B644 = module_B1E7B6;
        module_B1E7B65.field540 = new GlobalsImpl13(3 >> 1);
        ViewModel.e("J", (ViewModel)module_B1E7B65, (long)8271468840322910660L, (long)l);
        Setting[] settingArray = new Setting[2];
        settingArray[2 & 5] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8271614990803712450L, (long)l);
        settingArray[3 >> 1] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8272951435872234568L, (long)l);
        ViewModel.e("c", (Object)ViewModel.e("\u00cd", (Object)module_B1E7B65, (long)8286523628299646412L, (long)l), (Object)settingArray, (long)8269680605197671592L, (long)l);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 >> 2] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8282443020118230218L, (long)l);
        settingArray2[4 ^ 5] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8272454777582590786L, (long)l);
        ViewModel.e("c", (Object)ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8284404678435292928L, (long)l), (Object)settingArray2, (long)8269680605197671592L, (long)l);
        Setting[] settingArray3 = new Setting[4];
        settingArray3[3 >> 2] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8284126273905963060L, (long)l);
        settingArray3[3 & 5] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8283059047267399971L, (long)l);
        settingArray3[2] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8286523628299646412L, (long)l);
        settingArray3[3] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8284404678435292928L, (long)l);
        ViewModel.e("c", (Object)ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8286419341458559203L, (long)l), (Object)settingArray3, (long)8269680605197671592L, (long)l);
        Setting[] settingArray4 = new Setting[3];
        settingArray4[5 >> 3] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8269737699390084006L, (long)l);
        settingArray4[3 >> 1] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8272060846543429448L, (long)l);
        settingArray4[2] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8269246823836988155L, (long)l);
        ViewModel.e("c", (Object)ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8268928936886434218L, (long)l), (Object)settingArray4, (long)8269680605197671592L, (long)l);
        Setting[] settingArray5 = new Setting[3];
        settingArray5[3 ^ 3] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8282173045658507321L, (long)l);
        settingArray5[4 ^ 5] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8283589389465893195L, (long)l);
        settingArray5[2] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8284032112584298145L, (long)l);
        ViewModel.e("c", (Object)ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8269737699390084006L, (long)l), (Object)settingArray5, (long)8269680605197671592L, (long)l);
        Setting[] settingArray6 = new Setting[3];
        settingArray6[2 & 5] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8282258377150482016L, (long)l);
        settingArray6[2 ^ 3] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8271417198397930651L, (long)l);
        settingArray6[2] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8269830068972249228L, (long)l);
        ViewModel.e("c", (Object)ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8272060846543429448L, (long)l), (Object)settingArray6, (long)8269680605197671592L, (long)l);
        Setting[] settingArray7 = new Setting[4];
        settingArray7[5 >> 3] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8284563663762933241L, (long)l);
        settingArray7[3 >> 1] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8278176309523632979L, (long)l);
        settingArray7[2] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8278039883635461424L, (long)l);
        settingArray7[3] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8286181203462406865L, (long)l);
        ViewModel.e("c", (Object)ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8269246823836988155L, (long)l), (Object)settingArray7, (long)8269680605197671592L, (long)l);
        Setting[] settingArray8 = new Setting[3];
        settingArray8[3 >> 2] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8278674316880288575L, (long)l);
        settingArray8[2 ^ 3] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8269336676804367663L, (long)l);
        settingArray8[2] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8283859572402171440L, (long)l);
        ViewModel.e("c", (Object)ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8278367443269064708L, (long)l), (Object)settingArray8, (long)8269680605197671592L, (long)l);
        Setting[] settingArray9 = new Setting[3];
        settingArray9[5 >> 3] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8269880912417695590L, (long)l);
        settingArray9[3 >> 1] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8278398080000047238L, (long)l);
        settingArray9[2] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8282644868112669273L, (long)l);
        ViewModel.e("c", (Object)ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8278674316880288575L, (long)l), (Object)settingArray9, (long)8269680605197671592L, (long)l);
        Setting[] settingArray10 = new Setting[3];
        settingArray10[3 ^ 3] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8286390182216374965L, (long)l);
        settingArray10[2 ^ 3] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8272348891209884646L, (long)l);
        settingArray10[2] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8278261790823169719L, (long)l);
        ViewModel.e("c", (Object)ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8269336676804367663L, (long)l), (Object)settingArray10, (long)8269680605197671592L, (long)l);
        Setting[] settingArray11 = new Setting[4];
        settingArray11[3 >> 2] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8268764680426521770L, (long)l);
        settingArray11[3 & 5] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8282927199707776970L, (long)l);
        settingArray11[2] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8270351934801895364L, (long)l);
        settingArray11[3] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8282712777382965644L, (long)l);
        ViewModel.e("c", (Object)ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8283859572402171440L, (long)l), (Object)settingArray11, (long)8269680605197671592L, (long)l);
        Setting[] settingArray12 = new Setting[7];
        settingArray12[3 >> 2] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8286419341458559203L, (long)l);
        settingArray12[4 ^ 5] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8284954697939934378L, (long)l);
        settingArray12[2] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8270247916992171786L, (long)l);
        settingArray12[3] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8269238288829900429L, (long)l);
        settingArray12[4] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8277699359927261969L, (long)l);
        settingArray12[5] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8268928936886434218L, (long)l);
        settingArray12[6] = ViewModel.e("\u00cd", (Object)module_B1E7B6, (long)8278367443269064708L, (long)l);
        ViewModel.e("c", (Object)module_B1E7B6, (Object)settingArray12, (long)8270872201356945557L, (long)l);
        int n = class_3532.method_28139(class_308.field_60022, RenderSystem.getDevice().getUniformOffsetAlignment());
        String string2 = string;
        try {
            module_B1E7B6.G = RenderSystem.getDevice().createBuffer(() -> {
                long l = a ^ 0x33F6BD67353EL;
                long unused0 = 0x7BDA041C8F5E7753L ^ l;
                return "RH ViewModel Lighting UBO";
            }, (int)136, (long)((Supplier)((long)n)));
            if (Setting.string140()) {
                field337.field418("kDaj1b");
            }
        }
        catch (class_151 class_1512) {
            throw ViewModel.e("\u00fe", (Object)class_1512, (long)8272291601939227186L, (long)l);
        }
    }

    /*
     * Exception decompiling
     */
    @Subscribe(stage=Stage.ALL)
    private void method43(EventCancellableImpl var1_4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: non catch before exception catch block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2354)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static Throwable a(Throwable throwable) {
        return throwable;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5A95;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ViewModel", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes("ISO-8859-1");
            ViewModel.c[n2] = ViewModel.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ViewModel.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ViewModel" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2DEA;
        if (g[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = f[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ViewModel", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ViewModel.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ViewModel.d(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ViewModel" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (k[n3] != null) {
            return n3;
        }
        Object object = j[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 6;
            case 1 -> 58;
            case 2 -> 19;
            case 3 -> 17;
            case 4 -> 31;
            case 5 -> 34;
            case 6 -> 12;
            case 7 -> 10;
            case 8 -> 52;
            case 9 -> 22;
            case 10 -> 14;
            case 11 -> 55;
            case 12 -> 37;
            case 13 -> 9;
            case 14 -> 53;
            case 15 -> 21;
            case 16 -> 35;
            case 17 -> 16;
            case 18 -> 39;
            case 19 -> 59;
            case 20 -> 48;
            case 21 -> 4;
            case 22 -> 60;
            case 23 -> 2;
            case 24 -> 49;
            case 25 -> 44;
            case 26 -> 25;
            case 27 -> 38;
            case 28 -> 13;
            case 29 -> 26;
            case 30 -> 51;
            case 31 -> 30;
            case 32 -> 57;
            case 33 -> 33;
            case 34 -> 54;
            case 35 -> 7;
            case 36 -> 28;
            case 37 -> 36;
            case 38 -> 18;
            case 39 -> 41;
            case 40 -> 29;
            case 41 -> 23;
            case 42 -> 5;
            case 43 -> 43;
            case 44 -> 24;
            case 45 -> 0;
            case 46 -> 40;
            case 47 -> 20;
            case 48 -> 63;
            case 49 -> 8;
            case 50 -> 3;
            case 51 -> 27;
            case 52 -> 42;
            case 53 -> 15;
            case 54 -> 1;
            case 55 -> 32;
            case 56 -> 47;
            case 57 -> 56;
            case 58 -> 11;
            case 59 -> 45;
            case 60 -> 50;
            case 61 -> 46;
            case 62 -> 61;
            default -> 62;
        };
        int[] nArray = new int[6];
        int n5 = 0;
        while (n5 < 6) {
            n2 = 7 * (5 - n5);
            n = (int)(l >>> n2 & 0x7FL);
            if ((n -= n4) < 0) {
                n += 128;
            }
            nArray[n5] = n;
            ++n5;
        }
        char[] cArray = ((String)object).toCharArray();
        n2 = 0;
        while (n2 < cArray.length) {
            n = nArray[n2 % nArray.length];
            if (n == 0) break;
            cArray[n2] = (char)(cArray[n2] ^ n);
            ++n2;
        }
        ViewModel.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = ":i@rjq&sB.pe6p\t?tm0uSryt<5T9lp<u@r[k9tU\u000f}p!rI;";
        objectArray[1] = "*3\u000646&7&^\u0016w+/ ";
        objectArray[2] = ">7\u007f\u0005l\u001f\"-}Yv\u000b2.6Hr\u00034+l\u0005w\u0007!)6\u0547";
        objectArray[3] = "#S\u001f2\u0013:?I\u001dn\t./JV\u007f\u000e=)\u000f\u000by\u0015;%O\u001f2# #M\u001d}\u000f\u001c)U\fu\u000f(";
        objectArray[4] = "\u000ew80VR\u0012m:lLF\u0002nq}HN\u0004k+0MJ\u0011iq\u041f";
        objectArray[5] = Integer.TYPE;
        ViewModel.k[5] = "java/lang/Integer";
        objectArray[6] = "d\u001d8\u0011}ex\u0007:Mgqh\u0004q\\`bnA,Z{db\u00018\u0011\\u\u007f\u001b6Qh";
        objectArray[7] = "cQ6l1hh^'#PfcU#y";
        objectArray[8] = "\u0001p%Y\tG\u0004e.Y\u0016I\u001dv'\u001aK}\u000bo-\u0005\u001cc\u001ac!\u001c";
        objectArray[9] = Void.TYPE;
        ViewModel.k[9] = "java/lang/Void";
        objectArray[10] = "\tSYe\u007fz\u0015I[9en\u0005J\u0010(af\u0003OJel\u007f\u000f\u000fX.l{\u0013S[e``\u0002TR.#B\tEK'h";
        objectArray[11] = "k(\u001ad'!w2\u00188=5g1S):&at\u0011%23m4\u001ad\u001c\u0018k=\u001a/'";
        objectArray[12] = "YV\u0016\u00023/EL\u0014^);UO_O.(S\n\u0002I5._J\u0016\u0002\u000f/[F\u0014^\u0012?BP\u0018B&";
        objectArray[13] = "d$\u00141lud$\u0003m`z~o\u0003s`oy\u001eS/9";
        objectArray[14] = "e\u001d\u00197x\u0014g\u0003POw\u0018~\u0000\f*t";
        objectArray[15] = Float.TYPE;
        ViewModel.k[15] = "java/lang/Float";
        objectArray[16] = "1]'h\u0013W:R6'\u007fT4P4hS";
        objectArray[17] = Boolean.TYPE;
        ViewModel.k[17] = "java/lang/Boolean";
        objectArray[18] = "\u0019m\u0018r[G\u0005w\u001a.AS\u0015tQ?E[\u0013q\u000br@_\u0006sQ.L\\\u0012z\rr\u0107";
        objectArray[19] = "-z\u001dG\u0011f-z\n\u001b\u001di71\n\u0005\u001d|0@Z\\O=";
        objectArray[20] = Double.TYPE;
        ViewModel.k[20] = "java/lang/Double";
        objectArray[21] = "\u007fgt8oEviwq,Hpics1N2jlpdOn{7EvN-<)TwCpl|d";
        objectArray[22] = "}V2\u0007\u0019\u0010\u007fH{\u007f\u0016\u001cfK'\u001a\u0015\u001c";
        objectArray[23] = "\u001d?U\u001cGn\u0001%W@]z\u0011&\u001cQYr\u0017#F\u001c\\v\u0002!\u001cWC~\u001c9A\u001cRz\u001f(\u001c@Pu\u0016(@\u001c\u00f8";
        objectArray[24] = "PjPe%\u0012LpR9?\u0006\\s\u0019(8\u0015Z6R=2\tK6D?6\u0000Z6d?6\u0000Z";
        objectArray[25] = "b'\u000eG^.b'\u0019\u001bR!xl\u0019\u0005R4\u007f\u001dM]\u0005";
        objectArray[26] = "u8zw\u001c\u0010i\"x+\u0006\u0004y!3:\u0002\f\u007f$iw\u0007\bj&3\u042e";
        objectArray[27] = "Q4";
        objectArray[28] = "\u0016d}U\u0003<\u001fj~\u001c@1\u0019jj\u001e]7[ie\u001d\b6\u0007x><\u001e&7~v\u001d\u000b!&gy\u0018\u000b";
        objectArray[29] = "H, YCtT6\"\u0005Y`D5i\u0014]hB03Y\u046e";
        objectArray[30] = Long.TYPE;
        ViewModel.k[30] = "java/lang/Long";
        objectArray[31] = "=;#dN\u0002642+4\u0006%5\"d\u0002\u00022";
        objectArray[32] = ";\u0013]y\nW2\u001d^0IZ4\u001dJ2T\\v\u000fI$\u0013]5\u000f\u001e\u0005\u0002V<\u0019B\u0004\u001eK,\u0019]";
        objectArray[33] = "$F_e%\u0006-H\\,f\u000b+HH.{\riKG-.\f5Z\u001c\f8\u001c\u0005\\T--\u001b";
        objectArray[34] = "_\u001f8\u000bY\u0018C\u0005:WC\fS\u0006qFG\u0004U\u0003+\u000bB\u0000@\u0001q\u0143";
        objectArray[35] = "Q#U_\u0003.X-V\u0016@#^-B\u0014]%\u001c?A\u0002\u001a$_?\u00166\u001e4v)N\u0018\r$";
        objectArray[36] = "-xU8\u0005|$vVqFq\"vBs[w`dAe\u001cv#d\u0016U\u0007~#vVr-}-x\\s\u001a";
        objectArray[37] = ",!\u0012bJ#,!\u0005>F,6j\u0005 F91\u001bU}\u0017";
        objectArray[38] = "T-rhusH7p4ogX4;%ht^qf#srR1rhBhN2F#srR1r";
        objectArray[39] = "'JO\u0012x^,E^]\u001f\\9N^\u0016$";
        objectArray[40] = "a@t:\u001e(}Zvf\u0004<mY=w\u00004k\\g:\u00050~^=f\t3jWa:\u0406";
        objectArray[41] = "\u000flR\u0006\u0012;\u0013vPZ\b/\u0003u\u001bK\u000f<\u00050YG\u0007)\tpR\u0006)\u0002\u000fy";
        objectArray[42] = "/IKH\ti$FZ\u0007tq7ASN";
        objectArray[43] = "/\u000f$b%\u001bZ//m4T;!$f0\u000eO";
        objectArray[44] = "\u0006\u001a()|T\r\u00159f\u0001A\u001f\u000f;%";
        objectArray[45] = "\u001a\u0013Sj{H\u0011\u001cB%\u0018E\u0004\u001a";
        objectArray[46] = "\u0010z<e\u0001\u0003\f`>9\u001b\u0017\u001ccu(\u001f\u001f\u001af/e\u001a\u001b\u000fdu\u033b";
        objectArray[47] = "I~w#VOI~`\u007fZ@S5`aZUTD2<\r\u0013\u001e";
        objectArray[48] = "\u001fj|g\u0004\b\u001cd$DS\u0012\u0010I\u007f`L\u0003\u0007";
        objectArray[49] = "L\u0019F\n\u0019xP\u0003DV\u0003l@\u0000\u000fG\u0004\u007fFEOK\u001fdE\u0002BE\u001fdL\u0005\u000fP\u0012}FEoK\u001fdE\u0002BE\u001fdL\u0005";
        objectArray[50] = "U\u000e\u000by\r;I\u0014\t%\u0017/Y\u0017B4\u0013'_\u0012\u0018y\u001e>SR+;\u0010,[\u0010\u001f";
        objectArray[51] = "^\u0006D}Z?B\u001cF!@+R\u001f\r0D#T\u001aW}I:XZE6I>D\u0006F}K%\\\u0019B=LdP\u0006D}j&^\u0017H\u0001M,T\u0006F=K/";
        objectArray[52] = "\\\u007f\u0015f\u0016a\\\u007f\u0002:\u001anF4\u0002$\u001a{AEU}C?";
        objectArray[53] = "\foa7(g\fovk$h\u0016$vu$}\u0011U$+s6";
        objectArray[54] = "uE\u00029j]i_\u0000epIy\\KttA\u007fY\u00119qEj[KrnMtC\u00169\u007fIwRKe}F~R\u00179\u0148";
        objectArray[55] = "\u0005\\\rgPl\u0005\\\u001a;\\c\u001f\u0017\u001a%\\v\u0018fHz\r3";
        objectArray[56] = "hX|BzJcWm\r\u0012JmX~";
        objectArray[57] = "\u0006;O\u007fMV\u0006;X#AY\u001cpX=AL\u001b\u0001\nf\u0019\u0006";
        objectArray[58] = "B27'\u0003\u0015B2 {\u000f\u001aXy e\u000f\u000f_\bt1]O";
        objectArray[59] = "#}xi\nY!c1\u0016\u0015W8jm)\tY\"i|";
        objectArray[60] = "S\u0019\u0014\u00152yQ\u0007]j-wH\u000e\u0001U1yR\r";
        objectArray[61] = "0\\@\u000eW\u001e\u0019e\\\u0014UB\u0003qL\u0017\u001eS\u0004bJRCU\u001fdF\u0012W\u001e8u[\bY^\f+";
        objectArray[62] = "?\u0011mK\t.!\u0019w\u0004h9?\u0015x^T";
        objectArray[63] = "\u0019\tg8+`\u0007\u0001}wc`\u001d\u000be0j{]*~6ip\u0012\u0006B,ue\u001f\u0001t+";
        objectArray[64] = "\u000fD\u000fW:,&}\u0013M8p<i\u0003Nsa;z\u0005\u000b.g |\tK:,\u0007m\u0014Q4l33";
        objectArray[65] = "2\u0011\u001d]Ww.\u000b\u001f\u0001Mc>\bT\u0010Ik8\r\u000e]Dr4M\u001c\u0016Dv(\u0011\u001f]Hm9\u0016\u0016\u0016\u000bO2\u0007\u000f\u001f@A<\u0017\u001f\u0014Jp$";
        objectArray[66] = "\u001c;[\u0004\u0006b\u00023AKNb\u00189Y\fGyX\tX\u0015X{\u001f?_";
        objectArray[67] = "X=i\u001fE(\u001f)9]\"(\b*\t\u0010H\u001a\t:.\fD.\u001fFk\\\u001b{X>9\u0017\u0013#\u001eFl\u0004\u001a1\n\"j\u001d@(d";
        objectArray[68] = "\u000eI\f9D=ZG\u0012.*\u01887\u001c\u0016.U6S\u0018\u00114M";
        objectArray[69] = "+Qii+\u0010\u007f_w~E\u048c\u0012\u0004s~:\u001bv\u0000td\"";
        objectArray[70] = "^\u000by/,\u0012\n\u0005g8B\u0221g^c8=\u0019\u0003Zd\"%";
        objectArray[71] = "T<\tDyk\u0006sXy;o\u0019DU\u0001 k,iU\u001e?o\t\r[\u0002#k\u00004]\u0007.|e<\u0000A};\fnO\u0010@";
        objectArray[72] = ".':Gj\nz)$P\u0004\u04e3\u0017r P{\u0001sv'Jc";
        objectArray[73] = "1\u001fRhy.v\u001dO8\u0000#h\u0000X?\u0000ve_S<dp|\u0005JR";
        objectArray[74] = "`(2onK!,#xP\u001a2i\u001dy?\u001a2oY.9\u0016=i |2\n.\u0015";
        objectArray[75] = "\u001b[\r!r\u000fRD\u001e8\u001c\u0018KY\u0000,KH\u0012\f^z\u001cJ\u0010F\u001e<rOC^\u0007";
        objectArray[76] = "&\u0016Z} \u00021DSdGV+\u001dFw.Z\u0012\u0013Fg*<&\u0001As\"\u0005 \u0004LdG";
        objectArray[77] = "X,3X\u0013#\u000b>:Z}*Y<3M\u0011\u0018\r}h\u0014GOX?<G\u0004vT+cK}%\r%lCA1Y-.*";
        objectArray[78] = "T\u00124\u001a2\u0004\u0000\u001c*\r\\\u0104mG.\r#\u000f\tC)\u0017;";
        objectArray[79] = "C\"\u0002t]\u0002\u0014\"F~-\u0003S/%)F@.=\u00016B\u001cO\"\u0005*G{C\"\u0002t]\u0002\u0014\"F~-";
        objectArray[80] = ";\u007f.\u0010\u0011q|k~Rv\u0519\u0007nn\u0001\u001f}>hk\f\b\u0018";
        objectArray[81] = ":'*\t|@9}0\u0003\u0000A)+ \u0016\u0000@j)d\u0004<T>!&mj\u00136s2Q~G>1[\u00079Ol%g\u0013mG.L2\u0006qN/&1\\kDS";
        objectArray[82] = ": 4&\u0001q'>&g?|83\u0011cV|8O%`O*+-//\u0001iU";
        objectArray[83] = "q!+\u001d\u001e\u001du'r\bb\u045c\u0010&j\u001f\u0004NtvxI\u001e";
        objectArray[84] = "~6WH/c*8I_A\u0283GiP\\?az#WJq";
        objectArray[85] = "%[!\u0018\u0007-2\t(\u0001`m&S$\u0012'}O]\"\u001c\tvv['\u0011\u001e\u0013%[!\u0018\u0007-2\t(\u0001`";
        objectArray[86] = "\nuKwk\u0013\u0000:\u00054\u0015\u0016\u001ffZ(|\u0015e6\u0001<o\r\u000b3R$vq";
        objectArray[87] = "\u0005z,|!\u0001\u0005?\u007f*?1R\"}'2f\u0001s(s^\b\u0005\u007f/<n\b@,y\"";
        objectArray[88] = "MsbbNIDtb)\u0015(\u0506J8c\u0013\u0011I b`KZ\u001aJ";
        objectArray[89] = "\u0007sZ\u00198\u0003MtLWW_QbY\n2SQuJ\u0003WRHfN\u001en^\\9BggDNwLZ-CX9#";
        objectArray[90] = "(.\\5i\u0000'8Pu\u0011_)<R$F\nyh\nH{\b-n_to\\%,";
        objectArray[91] = "Aj:3(I\u0015d$$F\u00cbx? $9B\u001c;'>!";
        objectArray[92] = "7%7&K\u0005c+)1%\u0279\u000ep-1Z\u000ejt*+B";
        objectArray[93] = "2D\bRm#fJ\u0016E\u0003\u01a9\u000b\u001b\u000fF}!6Q\bP3";
        objectArray[94] = "\u001aRobehN\\qu\u000b\u04c0#\rhvuj\u001eGo`;";
        objectArray[95] = "xE\u0016QJ\"\"FN\u001a\u0019H$\u0010W\b\u0010$\u0016A\u0015TNvA\u0017\u0012\rH!}\u0003F\u0005\nH+DNW\u001et?\u0010F\u0015w\"x\u0018\u0014\u0001K6,\u0010VhI!y\rE\fO8#\u0014+";
        objectArray[96] = "[Q\u001c\n\u0014PAZ\u0006\u0002s\u0016^W\n\u0000\t)_Q\u0006\u0011?\fDS\r\u0011\u0012\nXEf\u000f\b\t\u000eR\u001a\\\tVR";
        objectArray[97] = "/\\r\u0003Ik-\u001c%\u0013#\u00e6IBd\u0012\\x0@$EL";
        objectArray[98] = "h\u0007\u001eA2E;\u0007\u001cFL\u0511\u0004\u0007DM6\u0001j\u0002\u0017U/}:RFO\"\u0019<K\u001cVL";
        objectArray[99] = "_\u00077\u0017QfZ\u001c(V6=B\u0001%\u0012[\u001d_\t)\u0007P:u\n'\tZ;Bl+\u001cS(\u0006\tu\u0005\fk8";
        objectArray[100] = "yx\u0013I2\u0010-v\r^\\\u0123@.\u0001Y1\u0013-z\u000fG&";
        objectArray[101] = "Z(-\u007f4e\bg|Blw1pt$gk\u0014\u0019\u007f9ne\u000e y<crk";
        objectArray[102] = "]\u000f\r>\u001c\u0010\t\u0001\u0013)r\u021fd\u0019\u001cb\u000f\u0016X\u0006@(\u001c";
        objectArray[103] = "E\t~Q\u000f.AX=\u001e\u001aW\u0012Tj\u0004\u0011\u0000@\r8YMWE\t~Q\u000f.AX=\u001e\u001a";
        objectArray[104] = "|2@/6>+2\u0004%F w\u0018Ev-$\u0011~An|>w9Cs,G-yKe:)(*S|F*`:\to?}`~\u0003\u001f";
        objectArray[105] = "u\u000eUO)~q_\u0016\u0000<\u0007\"SA\u001a7Pp\n\u0013Gg\u0007u\u000eUO)~q_\u0016\u0000<";
        objectArray[106] = "\u00142\u0007~\u0010\rF}VCR\tY__.L\t~rY()\u000e^`V&\u0010\b[mAC\u0018U\u001d>\u0006*J\u001aL\u0003";
        objectArray[107] = "2]hBr%fSvU\u001c\u01c2\u000b\u0002oVb'6Hh@,";
        objectArray[108] = "JLW?\u001d\u000b\u000bHF(#O\u0018\u001e]5_X\u000f*Q2_T\u0013\u001eGN\u001a\u0004LK\u00006HOD\u0013FN\u001d\\M\u0001R*\u001bE\u0017\u0018<";
        objectArray[109] = ":/\u0010{s\u0012}-\r+\n\u000f{>\n\"R\t|7a|r\u0005=.\u0007;p\u0018mW";
        objectArray[110] = "\u0016[gHI=\u0011\u001b`%c\n$gs\u0019S*\u0018\u001dtYT";
        objectArray[111] = "9\u0016XeXv:LBo$w*\u001aRz$r*\u000fFfEm.\u0013C\u0001Mw!\u0019UkN-;\u0013)";
        objectArray[112] = ":9j@\t\u001ad|j\u0014\u000ee}kb\f\\\"m\u0002lHTZj>x\u001c\\\u0018\u0003;=\u001d\u0000]|ex\u001dTZ\u0003";
        objectArray[113] = "\u0006M\u0005;k\u000eRC\u001b,\u0005\u02e4?\u0012\u0002/{\f\u0002X\u000595";
        objectArray[114] = "u3\u007f:;R0v4{\u000bVsqb}\u000bGibw=i\u0000ua;\u0007v\nq{\u007f6tD16\u00059b\u0003yea?{Y`\u000b";
        objectArray[115] = ":\u001fnC\u0003\u0019~If\u0002Epn\\\u007f\u0014\u001d\u000b\u0003\u0018c\u0003D\u0014f\u001bl\u001b\u001cpi^a\u0014\u001cIo[l\u0003y";
        objectArray[116] = "!A[GRWe\u0017S\u0006\u0014>v\u001aZ\u001dDi&B\u0007B(\u0007\"\u0017\t\u0003ACt\u001fHE";
        objectArray[117] = "\u00147!\u0010Mj\u000e<;\u0018*8\u001c$\u0017\u001aT6\u001a5[\u0010A,\b?k\u0015Z3IX";
        objectArray[118] = "\u0019U8-/C\u001b\u0015o=E\u05b6\u007f\u001d,+;UBW+=u";
        objectArray[119] = "DAd\u001a\u0000\u0000\u001aX;Y>\u001aYR}\tb\u0002iNo\nS\u001f#Qz\u0000\u000e\t_\u0002{_ReSMd\u0015B\u0002\u0012Yx_>[J\u000bq\nZ]SQhd";
        objectArray[120] = "g\u0012~%u63\u001c`2\u001b2^\u00188\"|k4\u0018~'q[;Fi/+1;\u0000l\"\u001b";
        objectArray[121] = "|5\u0007Kn~(;\u0019\\\u0000\u017bEj\u0000_~|x \u0007I0";
        objectArray[122] = "|\u0005RxI\b(\u000bLo'\u0156EPHoX\u0003!TOu@";
        objectArray[123] = "\u0016lpm\u0014o\u00021lv.yg-pg\\o\u0005jld\u0010U\u001b1y|\u00147\\-z0.";
        objectArray[124] = "=`[\t5)o/\n4c-p\u000f\nPq-\f/_^a0v(\u001fY\f";
        objectArray[125] = "+\u0013\u001b'[\u0018\u007f\u001d\u000505\u0271\u0012F\u00010J\u0013vB\u0006*R";
        objectArray[126] = "x\u000eAu7z3\u0018\u001c\u007f\ft8\u001e\u0019(ewBNB<vo,K\u0011$o\u0013";
        objectArray[127] = "u4\u0005>\u0019U>\"X4\"r\u000b\u0001`\u0005\u0018@vs\u0007lSV+y";
        objectArray[128] = "E4,\u0001P;So#\u0006 .V`1\u0010g>?8v\u000fZ,Q=%\u0017CPE4,\u0001P;So#\u0006 ";
        objectArray[129] = "XyHz\u00182\fwVmv\u04dca,Rm\t9\u0005(Uw\u0011";
        objectArray[130] = "O1\u0018 KH\b%Hb,N\u001e6};H\\\u001eJ\u001e3R\u001c\u0017/\u001d<JDs";
        objectArray[131] = "\u001e,#\u0013x<M>*\u0011\u00165\u001f<#\u0006z\u0007HpzZ'PNz1\u001bj>K))\u0002\u0016lH29\u001dxi\u001b* a*j\u0000:?\u000f/9\u0018#C";
        objectArray[132] = "?\u001aR2\u0016,k\u0014L%x\u0111\u0006EU&\u0006.;\u000fR0H";
        objectArray[133] = "q2a\\\u0003\f#}0aA\b<Y0\u0000\\\u000f'|Y\u000bA\u0006)f`\rD\u000b>\u0003hP\u0002Xyj:\u001fSe";
        objectArray[134] = "uD)~\u001dX/Gq5N2)\u0011h'G^\u001bF.v\u0018\u000fL\u0016-\"\u001f[p\u0002y*]2&EqxI\u000e2\u0011y: Xu\u0019+.\u001cL!\u0011iG\u001e[t\fz#\u0018B.\u0015\u0014";
        objectArray[135] = "dD'Z]\u000f0J9M3\u03a8]\u001b NM\r`Q'X\u0003";
        objectArray[136] = "Ll4\"\u0006h\u0018b*5h\u04dcu336\u0016jHy4 X";
        objectArray[137] = "hOS_G\u0014k\u0015IU;\u001b|@\"Q\u0002\u001b>M\u001eEV\u0013|$KPJ\u001a}NH\nP\u0010\u0001";
        objectArray[138] = "\u001f*\u0010\u0013\u0007PL*\u0012\u0014y\u0412s(\u0019U\t\u0006\u0017.\u0000\u000f\u0010h";
        objectArray[139] = "}I\u001b\u001cD>)G\u0005\u000b*\u025cD\u0016\u001c\bT<y\\\u001b\u001e\u001a";
        objectArray[140] = "vx+V\"<\"v5AL\u0153O',B2>rm+T|";
        objectArray[141] = "Y.\u0003V u\r \u001dAN\u03f9`q\u0004B0w];\u0003T~";
        objectArray[142] = "6R@-\u0006\u001c6\u0017\u0013{\u0018,a\n\u0011v\u0015{2[E*y\u00156WCmI\u0015s\u0004\u0015s";
        objectArray[143] = "2}0]\u0011F=k<\u001di\u00193o>L>Lc;d \u0003N7=3\u001c\u0017\u001a?\u007f";
        objectArray[144] = "};7\n\u001d8)5)\u001ds\u0190De{_Nl-74\u000e";
        objectArray[145] = "E2GY4}L5G\u0012o\u001c\u015f\u000b\u001dZ8\"\u0006bY\f0c@\u000b";
        objectArray[146] = "p\u000f\u0014M>\u001e4Y\u001c\fxw'T\u0015\u0017( w\fHIDNsYF\t-\n%Q\u0007O";
        objectArray[147] = "\u0019\u0016(r+\u0007J\u0016*uU\u054bu@3o<ZLF6b+?\u001f\u0013-3<\u0003\u000bG%qU\u0003OX2p;\u0006\u001c@+\f?D\u0016C-59A\u001bTH0oM\u000fV&5<U\u0016*\"w6V\u0010\u0013$r;Au@3o<ZLF6b+?\u001f\u0013-3<\u0003\u000bG%qUULOweiA\u0018G5\f7D\u0011\u001a$pdENFH";
        objectArray[148] = "T#\u0019+|!\u0000-\u0007<\u0012\u03e8mv\u0003<m*\tr\u0004&u";
        objectArray[149] = "V66\u001cw:\u00028(\u000b\u0019\u0493o5w\u0011g)Wfw\u0013`";
        objectArray[150] = "\u000e\"~\u0006^v\u0017cn\u0018>\u04f0my|\u0004Yr\u0012%y\rC";
        objectArray[151] = "E\u0019J*,!\u0011\u0017T=B\u01cf|FM><#A\fJ(r";
        objectArray[152] = "\u0012\u001d4r;;F\u0013*eU\u02c1+B3f+9\u0016\b4pe";
        objectArray[153] = "*9]g:K%/Q'B\u0014++Sv\u0015A{}\u000e\u001a(C/y^&<\u0017';";
        objectArray[154] = "uG\u000ew\u001cep\\\u00116{:\u007fP(h\u001a;uV\u0010I\u0015;iA\tG\u001f4}J\u0010c\u001d)\u0012\u0010O|\u0001)|\u0015\u001cd\u0018U";
        objectArray[155] = "Q8\u0010\rT<Q~\u0015\u0000d?Xo!\u0017\u001c.Nn\u0001\u0011\t:4fA\u0000\u0003f^f\u0007\u0005\u000eV\njB\u001a\n2\fs\u0018\u0003d";
        objectArray[156] = "z\u0007VH8z$BV\u001c?\u0005-X]\u0010|[*XG\u0014\u0000ozY\u0005\u0010<{.QGy";
        objectArray[157] = "UOqEB(ODkM%n]\\PBLy]ZOCJuL[\u000b@^q\u0000Lw\u0013_.\\ 5K\u001de^D3RG|0";
        objectArray[158] = " (>*wFt& =\u0019d\u0019!x:a\u0017c|s~(";
        objectArray[159] = "QNi\u0019#\\Q\u000b:O=l\u0005\u000e(O8\u0017hJ4Xa\b\rI;@9l\u0002\f6O9U\u0004\t;X\\";
        objectArray[160] = ")2E\u000f\u0019-&$IOay$1O\u0015\rKwu\u0011Ba%s!\u0011\b\ba%)PNa";
        objectArray[161] = "FRx\u001e}uIDt^\u0005*G@v\u000fR\u007f\u0017\u0016(co}C\u0012{_{)KP";
        objectArray[162] = "3e\u0016G=w<s\u001a\u0007E#>f\u001c])\u0011n+M\nE\u007fj&CEu\u007f/u\u0015[E\u007fh\u007f\u0003\u0007)6c&\u001eWE";
        objectArray[163] = "fZS\u0006{=c\u0014B\u001a$O%\bK\u0019z52#U\u0002]2;\u00012Yz1b\u0001WZu):e\u000f\u0005er;\u0000\f\n}*_";
        objectArray[164] = "|pbvC'(~|a-\u03e7E/ebS%xebt\u001d";
        objectArray[165] = "fQD\u0014\u0014'fE]\fw0\u007fD@\u0011 g!\u0013\u0018}\u0017!tT\\L\u00187x\u0014";
        objectArray[166] = "^+=\b\u0002\u0006\u0006w4O^eK\u0013y\u0016T\u0017]q>\nW[goe\u001fO_\u0005(y\u001c\u0003e";
        objectArray[167] = "]pr(UrRf~h-&Psx2A\u0014\u00037$e-\u007f\u0007}b)CzTe{U";
        objectArray[168] = "}BU\u001dUVm\u0010\u0012\u001bn\u03cc\u0002T\f\f\u001c\u000b`\u0013\u0010\u000fP1<AT\u0015\u0000U:X\u000e\fn";
        objectArray[169] = "\u0014$U$z\u000e\u0002\u007fZ#\n\u0004\bhk1n\u0018\u0003\u0014\tbx\u001f\u0012z\f1`\u0006n";
        objectArray[170] = "qG\r\u001d\r\u0012u@\u0017\u0005k\r&\\)\u0003\u0010\u0017!A\u0013\u0003\u0017\u0007K\u0019G\\\u000f\u0007,\u001d\u000fR\u0006\u0018K\u001a\u0010\u0018\u0014\u0010/\u001e\u0017\u0002\fv";
        objectArray[171] = "HS\u0003UizAT\u0003\u001e2\u001b\u0112j\n\u0017jr\u0014S\f\u0012geq";
        objectArray[172] = "hc5=Qz<m+*?\u00f3Q6/*@q52(0X";
        objectArray[173] = "}6\u00018t\u001cr \rx\fHp5\u000b\"`z#pRx\fGf*\u0002 5Ac'\u0015E";
        objectArray[174] = "E\u0001mo4k\u0011\u000fsxZ\u015b|Twx%`\u0018Ppb=";
        objectArray[175] = "9\u00117\nf\u0019j\u00115\r\u0018\u011fUV>\u001da\u001f%A/\u0019e!";
        objectArray[176] = "%_$@H!qQ:W&\u025f\u001c\u0000#TX#!J$B\u0016";
        objectArray[177] = "e^\u0007\u001cw\u00181P\u0019\u000b\u0019\u02e3\\\u000b\u001d\u000bf\u00138\u000f\u001a\u0011~";
        objectArray[178] = "aHG'\u001ah5FY0t\u01d5X\u001d]0\u000bc<\u0019Z*\u0013";
        objectArray[179] = "\\}kw80\u00146}fr\u000f?\u0001AV\u0007Ueu6v'}Z=}`67";
        objectArray[180] = "y>I\u00118'$5\rX\u0004&{d_\u0004\u0004?da\u0004\u0005xle>Xi";
        objectArray[181] = "uF{-V7!He:8\u04c8L\u0019|9F5qS{/\b";
        objectArray[182] = "G=6{6pHg8)N{G!3*(lf:,*\u000bq^?(<NtV<..1(S54G";
        objectArray[183] = "N#\u0006:nm\u0014 ^q=\u0007\u0012vGc4k !\u00012k8w\"\u000688\u007f\rw\u0004h)dw%R;#i\u0013#Ka:\u0007";
        objectArray[184] = "y7loX\u001cv!`/ Ht4fuLz'p;\" \u0014 t9m\u0010\u0014e'os ";
        objectArray[185] = "-Eh\u0001]xk\u0013e\u0019$v4qf\u000eEc5P\u000f\u000e[e>R6\u0002O:2+c\u001dKg*\u0012o\t\u0014kS";
        objectArray[186] = "&\u000b\u000f7h*r\u0005\u0011 \u0006\u046a\u001f\u0006\t>6+cU\baj";
        objectArray[187] = "S\n\u0002=YdTJ\u0005PFsQl'\u001a)\"\u0017D\u0012,G'D\\\u000bP";
        objectArray[188] = "m=0xFBb+<8>\u0016`>:bR$6|f8\u0003sg{?:WOs/7x>";
        objectArray[189] = "\u0012\u0015:0DY\u0002G}6\u007f\u0571m\u0003c!\r\u0004\u000fD\u007f\"A>";
        objectArray[190] = "';r\u001bB?:%`Z|\u0552H+iB\u001c<**u\u0013\u0015]v=4R\u00129p$nK|";
        objectArray[191] = "Oo%;\u00188K>ft\rA\u001821n\u0006\u0016Jkc3TAOo%;\u00188K>ft\r";
        objectArray[192] = "X\u001d%dZ(W\u000b)$\"|U\u001e/~NN\u0003\\s$\u001e\u0019R[*&K%F\u000f\"d\"";
        objectArray[193] = "K\u00141uf?N\u000f.4\u0001dV\u0012#plEQ\u0011$a{\u000f\u0015\u0016vlh3K\u000e(hh\u000f\u0010E8v}a\u0015\u0016 o\u0001k@\u0018-e~7E\u00117\fg4Q\u0007vv:?\u0015NJ";
        objectArray[194] = "vQAO\r\br\u0000\u0002\u0000\u0018q5\nD\u0017\u0003\u0010(\u000bt\u0013\u0010\u000b\"\u0000C~\u0015H*RQB\u0001\u001c\"\u00108GB\u0015!\t\u0004\u001c\u0005\u000e~\n8";
        objectArray[195] = "vX\u0014DsK\"V\nS\u001d\u0547O\r\u000eSb@+\t\tIz";
        objectArray[196] = "\t\u0017 \u00025|Z\u0005)\u0000[u\b\u0007 \u00177G\\F{Og\u0010\t\u0004/\u001d\")\u0005\u0010p\u0011[z\\\u001e\u007f\u0019gn\b\u0016=p";
        objectArray[197] = "$1_F\u0018/p?AQv\u0448\u001dnXR\b- $_DF";
        objectArray[198] = "OYatWV\u001bW\u007fc9\u03a7v\f{cF]\u0012\b|y^";
        objectArray[199] = "@\u001dR{1}\u0014\u0013Ll_\u053dyBUo!\u007fD\bRyo";
        objectArray[200] = "U<\u001c&av\u00142\u0006q\u0003uO[\u0000ccyG\"\u0000wza";
        objectArray[201] = "\u0018\u001bVTw\u000e\u001bAL^\u000b\u0002\u0016\nBYo\u0005\u0003\u001d'Y`\u0015\u0015\fMZ:\u000f\u001fp";
        objectArray[202] = "`\u0016|\n\r*4\u0018b\u001dc\u05cbYI{\u001e\u001d(d\u0003|\bS";
        objectArray[203] = "\u0019o$\u001eb$Ma:\t\f\u014f 0#\nr&\u001dz$\u001c<";
        objectArray[204] = "N`\u0002ph`\u0019`Fz\u0018vNm{0f|Rm\u001cqr`\u0018\u0011";
        Object[] objectArray2 = objectArray;
        objectArray[205] = "\u0015\u0003)k_MA\r7|1\u026e,V3|NFHR4fV";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ViewModel.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                ViewModel.j[n] = clazz = Class.forName(k[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field o(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field p(Class clazz, String string, Class clazz2) {
        Field field = ViewModel.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ViewModel.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = ViewModel.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = ViewModel.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ViewModel.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ViewModel.o(clazz3, string2, clazz2)) != null) {
                    ViewModel.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ViewModel.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ViewModel.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ViewModel.D(561021241716418L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method o(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        block0: for (Method method : clazz.getDeclaredMethods()) {
            Class<?>[] classArray2;
            if (!method.getName().equals(string) || method.getReturnType() != clazz2 || (classArray2 = method.getParameterTypes()).length != n) continue;
            for (int i = 0; i < n; ++i) {
                if (classArray2[i] != classArray[i]) continue block0;
            }
            return method;
        }
        return null;
    }

    private static Method p(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ViewModel.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ViewModel.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = ViewModel.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = k[n];
                int n3 = string2.indexOf(8);
                clazz3 = ViewModel.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
                int n4 = string2.indexOf(8, ++n3);
                string = string2.substring(n3, n4);
                int n5 = -1;
                int n6 = n4;
                do {
                    ++n5;
                    ++n6;
                } while ((n6 = string2.indexOf(8, n6)) > -1);
                n2 = n5 - 1;
                classArray2 = new Class[n2];
                clazz2 = null;
                n6 = n4 + 1;
                for (int i = 0; i < n5; ++i) {
                    int n7 = string2.indexOf(8, n6);
                    clazz2 = ViewModel.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ViewModel.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        ViewModel.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ViewModel.D(561021241716418L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ViewModel.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ViewModel.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ViewModel.D(561021241716418L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchMethodException in ").append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append(", ");
            }
            stringBuffer.append(')');
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Method)object;
    }

    private static MethodHandle h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cd' || c == 't' || c == '\u00dd' || c == 'J') {
                field = ViewModel.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cd' ? lookup.findGetter(clazz, string2, clazz2) : (c == 't' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00dd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ViewModel.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'c' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fe' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ViewModel.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ViewModel" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ViewModel.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle1() {
        try {
            return MethodHandles.lookup().findStatic(ViewModel.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle2() {
        try {
            return MethodHandles.lookup().findStatic(ViewModel.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

