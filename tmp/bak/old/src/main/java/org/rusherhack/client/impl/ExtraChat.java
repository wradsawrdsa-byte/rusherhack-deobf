/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix3x2f
 *  org.joml.Matrix3x2fStack
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.security.Key;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.regex.MatchResult;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import javax.imageio.ImageIO;
import net.minecraft.class_1011;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_303;
import net.minecraft.class_327;
import net.minecraft.class_408;
import net.minecraft.class_5250;
import net.minecraft.class_5348;
import net.minecraft.class_7439;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.RusherhackImpl20;
import org.rusherhack.client.RusherhackImpl43;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.packet.IMixinClientboundSystemChatPacket;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.chat.EventAddChat;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.render.EventRenderScreen;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.WebUtils;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.api.utils.objects.PlayerRelation;
import org.rusherhack.client.impl.RelationManagerImpl;
import org.rusherhack.client.impl.Rusherhack$25;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$169;
import org.rusherhack.client.impl.Colors;
import org.rusherhack.client.impl.Spammer;
import org.rusherhack.client.impl.events.game.render.EventCancellable$2;
import org.rusherhack.client.impl.events.game.render.EventCancellableImpl3;
import org.rusherhack.client.impl.events.game.render.EventCancellable$3;
import org.rusherhack.client.impl.render.RenderImpl4;
import org.rusherhack.client.impl.render.FontRendererImpl2;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;
import org.rusherhack.mixin.MixinHelper;

public final class ExtraChat
extends ToggleableModule {
    private final BindSetting field431;
    private final BooleanSetting field356;
    private final BooleanSetting method19;
    private final BooleanSetting t;
    private final HashSet<String> field388;
    private final BooleanSetting string65;
    private final BooleanSetting field161;
    private final EnumSetting<Rusherhack$169> field376;
    private final BooleanSetting field23;
    public final BooleanSetting field219;
    private final BooleanSetting string149;
    public static final int field62;
    private final ColorSetting field433;
    private final NumberSetting<Integer> field473;
    private final BooleanSetting string138;
    private final BooleanSetting H;
    private final NumberSetting<Float> field187;
    private class_303.class_7590 field560;
    private final BooleanSetting string39;
    private final Queue<Runnable> field98;
    private final BooleanSetting field610;
    private final BooleanSetting field94;
    private final BooleanSetting field241;
    private final AtomicBoolean field615;
    private final HashMap<class_303.class_7590, Rusherhack$25> invoke127;
    private final Animation invoke6;
    private final BooleanSetting invoke94;
    private boolean C;
    public final NumberSetting<Integer> field205;
    private final BooleanSetting string67;
    public static ExtraChat field63;
    private final BooleanSetting field193;
    private final BooleanSetting invoke85;
    public final BooleanSetting field288;
    private final BooleanSetting field208;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final long[] j;
    private static final Long[] k;
    private static final Map l;
    private static final Object[] m;
    private static final String[] n;

    public ExtraChat() {
        super("ExtraChat", RenderImpl4.invoke117("8w\\u0011q\\u0013aUl\\u001D}U\\u007F\\u0014u\\u00108\\u0016p\\u0014l"), ModuleCategory.CHAT);
        long l = a ^ 0x71A0D23892D4L;
        long unused0 = 0x299BFDECE2B76B9EL ^ l;
        long unused1 = 0x5FD2F1E4F6036D49L ^ l;
        ExtraChat module_DDD435 = this;
        long unused2 = 0x7E66FD0AA9959ED0L ^ l;
        long unused3 = 0x6198C112868B7692L ^ l;
        this.field205 = new NumberSetting<Integer>("wsB^S|_a", RenderImpl4.invoke117("<enc:2685c3a2>"), (int)1000, 3 & 5, (int)5000);
        ExtraChat module_DDD4352 = this;
        long unused4 = 0x783C234A9030A6F2L ^ l;
        long unused5 = 0x13865D4E13233AEL ^ l;
        module_DDD435.field288 = new BooleanSetting("PlayerHeads", RenderImpl4.invoke117("<enc:7a1f008>"), (3 & 5) != 0);
        ExtraChat module_DDD4353 = this;
        long unused6 = 0x5A6B6EAC34D0E42L ^ l;
        long unused7 = 0x5A728E36186210C7L ^ l;
        this.field219 = new BooleanSetting("j`_a_`Lw", RenderImpl4.invoke117("<enc:68bffb06>"), 3 >> 1);
        ExtraChat module_DDD4354 = this;
        long unused8 = 0x69104D8858C24F70L ^ l;
        long unused9 = 0x41D41FDB18256197L ^ l;
        this.field23 = new BooleanSetting("xsYy]`UgTv", RenderImpl4.invoke117("<enc:736b145b>"), (4 ^ 5) != 0);
        ExtraChat module_DDD4355 = this;
        long unused10 = 0x97EE25CC0C09763L ^ l;
        this.field356 = new BooleanSetting("CustomFont", 5 >> 3);
        ExtraChat module_DDD4356 = this;
        long unused11 = 0xC30DF69C4E59768L ^ l;
        long unused12 = 0x75FE24751BE449A8L ^ l;
        this.field376 = new EnumSetting<Rusherhack$169>(RenderImpl4.invoke117("<enc:7352cf80>"), "Animate the entry of new chat messages", Rusherhack$169.OFF);
        ExtraChat module_DDD4357 = this;
        long unused13 = 0x3996BACD33ABFF56L ^ l;
        long unused14 = 0x71C31D356E1B7180L ^ l;
        this.field473 = new NumberSetting<Integer>(RenderImpl4.invoke117("<enc:7ce78666>"), "How long the animation should play for", (int)150, 3 >> 2, (int)500).setVisibility(() -> {
            long l = a ^ 0x780A94D196B1L;
            try {
                if (this.field376.getValue() != Rusherhack$169.OFF) {
                    return (4 ^ 5) != 0;
                }
            }
            catch (class_151 class_1512) {
                throw ExtraChat.a(class_1512);
            }
            return false;
        });
        String string = Spammer.i();
        ExtraChat module_DDD4358 = this;
        ExtraChat module_DDD4359 = this;
        long unused15 = 0x5057889DD8B6E807L ^ l;
        module_DDD4359.string149 = new BooleanSetting(RenderImpl4.invoke117("<enc:5d98f014>"), (3 & 4) != 0);
        ExtraChat module_DDD43510 = this;
        long unused16 = 0x213A0680844E0FD5L ^ l;
        module_DDD4358.string138 = new BooleanSetting("iwVt", 3 >> 1);
        ExtraChat module_DDD43511 = this;
        long unused17 = 0x242A0EF3AEFFF104L ^ l;
        module_DDD43510.string67 = new BooleanSetting(RenderImpl4.invoke117("<enc:adf9ab9>"), 5 >> 2);
        ExtraChat module_DDD43512 = this;
        long unused18 = 0x4304ECCBA1B58291L ^ l;
        module_DDD4358.field241 = new BooleanSetting("Highlight", (3 & 4) != 0);
        ExtraChat module_DDD43513 = this;
        long unused19 = 0x6CE9AD8DE1D474F4L ^ l;
        module_DDD4358.field193 = new BooleanSetting(RenderImpl4.invoke117("<enc:4acbe932>"), 3 >> 1);
        ExtraChat module_DDD43514 = this;
        long unused20 = 0x2EFB1E580E726A34L ^ l;
        module_DDD4358.t = new BooleanSetting("x}Vv", (3 & 4) != 0);
        ExtraChat module_DDD43515 = this;
        long unused21 = 0x7FBF5B7BAD50598FL ^ l;
        module_DDD4358.string65 = new BooleanSetting(RenderImpl4.invoke117("<enc:2b04b29d>"), 5 >> 2);
        ExtraChat module_DDD43516 = this;
        long unused22 = 0x3ED90AAF5D237C3DL ^ l;
        module_DDD4358.invoke94 = new BooleanSetting("Underline", 3 >> 2);
        ExtraChat module_DDD43517 = this;
        long unused23 = 0x375AEB5F2EBBC281L ^ l;
        module_DDD4358.H = new BooleanSetting(RenderImpl4.invoke117("<enc:3106efb9>"), (2 & 5) != 0);
        ExtraChat module_DDD43518 = this;
        long unused24 = 0x68065DC58F4D0608L ^ l;
        module_DDD4358.field433 = new ColorSetting("Color", Color.RED).setAlphaAllowed((2 & 5) != 0);
        ExtraChat module_DDD43519 = this;
        long unused25 = 0x1E42EE2063C9CF32L ^ l;
        long unused26 = 0x4294FBDFC5CA66B8L ^ l;
        module_DDD4358.field94 = new BooleanSetting(RenderImpl4.invoke117("<enc:477aa172>"), "Use the global Friend color", (2 ^ 3) != 0);
        ExtraChat module_DDD43520 = this;
        long unused27 = 0x5929F3C54CD958AL ^ l;
        module_DDD4358.method19 = new BooleanSetting(RenderImpl4.invoke117("<enc:5cf3924c>"), (3 & 5) != 0);
        ExtraChat module_DDD43521 = this;
        long unused28 = 0x5B7ACB7B445FA3A9L ^ l;
        module_DDD4358.field208 = new BooleanSetting("suT}HwiwVtwa]a", (4 ^ 5) != 0);
        ExtraChat module_DDD43522 = this;
        long unused29 = 0x5D2498FA6660C9E3L ^ l;
        long unused30 = 0x79956CE8C66A67B8L ^ l;
        module_DDD4358.field161 = new BooleanSetting(RenderImpl4.invoke117("<enc:5a0ec54c>"), "Redact your name from game-chat", 3 >> 2);
        ExtraChat module_DDD43523 = this;
        long unused31 = 0x5A59052EB33F094AL ^ l;
        module_DDD4358.invoke85 = new BooleanSetting(RenderImpl4.invoke117("<enc:702e8e67>"), (3 & 4) != 0);
        ExtraChat module_DDD43524 = this;
        long unused32 = 0x4376D351BC916268L ^ l;
        long unused33 = 0x45C71FF0AA7D8736L ^ l;
        module_DDD4358.field610 = new BooleanSetting("ImagePreview", RenderImpl4.invoke117("<enc:1c078424>"), 5 >> 3).onChange(bl -> {
            block4: {
                long l = a ^ 0x2BFF3ADE0DE2L;
                try {
                    try {
                        if (!bl.booleanValue()) break block4;
                        if (Globals.mc.field_1687 == null) break block4;
                    }
                    catch (class_151 class_1512) {
                        throw ExtraChat.a(class_1512);
                    }
                    long unused0 = 0x6B0EAE99E7732B18L ^ l;
                    ChatUtils.print("WARNING! ExtraChat ImagePreview will expose your IP address to image hosts.");
                    long unused1 = 0x21F33B34EF060EC1L ^ l;
                    long unused2 = 0x5EDF597F4622AAD9L ^ l;
                    ChatUtils.print("Please run the command to confirm: " + RusherhackImpl49.field381.invoke11().getPrefix() + "extrachat imagepreview.confirm true");
                }
                catch (class_151 class_1513) {
                    throw ExtraChat.a(class_1513);
                }
            }
        });
        ExtraChat module_DDD43525 = this;
        ExtraChat module_DDD43526 = this;
        long unused34 = 0x6D10D598D44960FDL ^ l;
        long unused35 = 0x784669B863AE7672L ^ l;
        module_DDD43526.string39 = new BooleanSetting("Confirm", RenderImpl4.invoke117("<enc:3c650ad2>"), 3 >> 2).setHidden((2 ^ 3) != 0);
        ExtraChat module_DDD43527 = this;
        long unused36 = 0x2F94618AF4E74C84L ^ l;
        module_DDD43526.field187 = new NumberSetting<Float>("i{@w", Float.valueOf(1.0f), Float.valueOf(0.1f), Float.valueOf(3.0f));
        ExtraChat module_DDD43528 = this;
        long unused37 = 0x58F4BFB20B67CF9EL ^ l;
        module_DDD43527.field431 = new BindSetting(RenderImpl4.invoke117("<enc:74bcff71>"), new KeyboardKey((int)340));
        ExtraChat module_DDD43529 = this;
        module_DDD43525.invoke6 = new Animation(Easing.LINEAR, (long)ExtraChat.e("p", (int)3702, (long)(0x3D11D4967C9D5678L ^ l)));
        ExtraChat module_DDD43530 = this;
        module_DDD43525.field388 = new HashSet();
        module_DDD43525.C = 3 & 4;
        ExtraChat module_DDD43531 = this;
        module_DDD43525.field615 = new AtomicBoolean(5 >> 3);
        ExtraChat module_DDD43532 = this;
        module_DDD43531.field98 = new LinkedList<Runnable>();
        ExtraChat module_DDD43533 = this;
        this.invoke127 = new HashMap();
        this.field560 = null;
        field63 = this;
        Animation animation = this.invoke6;
        Objects.requireNonNull(animation);
        this.field473.onChange(animation::setDuration);
        String string2 = string;
        try {
            Setting[] settingArray = new Setting[3];
            settingArray[3 & 4] = this.t;
            settingArray[5 >> 2] = this.string65;
            settingArray[2] = this.invoke94;
            ExtraChat.m("l", (Object)this.field193, (Object)settingArray, (long)-3606720533198688071L, (long)l);
            Setting[] settingArray2 = new Setting[4];
            settingArray2[3 ^ 3] = this.field193;
            settingArray2[2 ^ 3] = this.H;
            settingArray2[2] = this.field433;
            settingArray2[3] = this.field94;
            ExtraChat.m("l", (Object)this.field241, (Object)settingArray2, (long)-3606720533198688071L, (long)l);
            Setting[] settingArray3 = new Setting[5];
            settingArray3[3 & 4] = this.string138;
            settingArray3[3 & 5] = this.string67;
            settingArray3[2] = this.field241;
            settingArray3[3] = this.method19;
            settingArray3[4] = this.field208;
            ExtraChat.m("l", (Object)this.string149, (Object)settingArray3, (long)-3606720533198688071L, (long)l);
            Setting[] settingArray4 = new Setting[3];
            settingArray4[5 >> 3] = this.string39;
            settingArray4[5 >> 2] = this.field187;
            settingArray4[2] = this.field431;
            ExtraChat.m("l", (Object)this.field610, (Object)settingArray4, (long)-3606720533198688071L, (long)l);
            Setting[] settingArray5 = new Setting[11];
            settingArray5[3 ^ 3] = this.field205;
            settingArray5[3 & 5] = this.field288;
            settingArray5[2] = this.field219;
            settingArray5[3] = this.field23;
            settingArray5[4] = this.field356;
            settingArray5[5] = this.field376;
            settingArray5[6] = this.field473;
            settingArray5[7] = this.string149;
            settingArray5[8] = this.field161;
            settingArray5[9] = this.invoke85;
            settingArray5[10] = this.field610;
            ExtraChat.m("l", (Object)this, (Object)settingArray5, (long)-3605111216440371653L, (long)l);
            if (!Setting.string87()) {
                Spammer.string97("ydGHf");
            }
        }
        catch (class_151 class_1512) {
            throw ExtraChat.a(class_1512);
        }
    }

    private void method41(class_303.class_7590 class_75902, String object) {
        long l = a ^ 0x135BCD2054EDL;
        ExtraChat module_DDD435 = object2;
        Object object2 = object;
        object = module_DDD435;
        RusherhackImpl43.field33.execute(() -> ((ExtraChat)object).lambda$tryToDownloadAndCacheImage$9((String)object2, class_75902));
    }

    private /* synthetic */ void lambda$tryToDownloadAndCacheImage$9(String string, class_303.class_7590 class_75902) {
        long l = a ^ 0x554090697057L;
        String string2 = Spammer.i();
        ExtraChat module_DDD435 = bufferedImage;
        try {
            block11: {
                int n;
                int n2;
                long unused0 = 0x754F62568E134D3DL ^ l;
                long unused1 = 0x56E676BF1B20CAFDL ^ l;
                BufferedImage bufferedImage = ImageIO.read((InputStream)WebUtils.sendRequest(WebUtils.newRequestBuilder(URI.create(string)).header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/98.0.4758.102 Safari/537.36").build(), (HttpRequest)((Object)HttpResponse.BodyHandlers.ofInputStream())).body());
                try {
                    if (bufferedImage == null) {
                        long unused2 = 0x524132A777C00AF1L ^ l;
                        throw new Exception(RenderImpl4.invoke117("<enc:19801b8d>"));
                    }
                }
                catch (Throwable throwable) {
                    throw ExtraChat.a(throwable);
                }
                class_1011 class_10112 = new class_1011(class_1011.class_1012.field_4997, bufferedImage.getWidth(), bufferedImage.getHeight(), 5 >> 3);
                int n3 = n2 = 3 ^ 3;
                block8: while (true) {
                    int n4;
                    try {
                        if (n3 >= bufferedImage.getWidth()) break;
                        n = 3 & 4;
                        if (string2 != null) break block11;
                    }
                    catch (Throwable throwable) {
                        throw ExtraChat.a(throwable);
                    }
                    int n5 = n4 = n;
                    while (true) {
                        if (n5 >= bufferedImage.getHeight()) break;
                        int n6 = bufferedImage.getRGB(n2, n4);
                        try {
                            int n7 = n4++;
                            class_10112.method_61941(n2, n7, n6);
                            n3 = n4;
                            if (string2 != null) continue block8;
                        }
                        catch (Throwable throwable) {
                            throw ExtraChat.a(throwable);
                        }
                    }
                    n3 = ++n2;
                }
                n = module_DDD435.field98.add(() -> {
                    class_303.class_7590 class_75903;
                    HashMap<class_303.class_7590, Rusherhack$25> hashMap;
                    block4: {
                        block5: {
                            long l = a ^ 0x559D0605871CL;
                            String string = Spammer.i();
                            ExtraChat module_DDD435 = object2;
                            Object object2 = class_10112;
                            class_10112 = module_DDD435;
                            try {
                                try {
                                    hashMap = ((ExtraChat)object).invoke127;
                                    class_75903 = class_75902;
                                    if (string != null) break block4;
                                    if (hashMap.containsKey(class_75903)) break block5;
                                }
                                catch (class_151 class_1512) {
                                    throw ExtraChat.a(class_1512);
                                }
                                return;
                            }
                            catch (class_151 class_1513) {
                                throw ExtraChat.a(class_1513);
                            }
                        }
                        hashMap = ((ExtraChat)object).invoke127;
                        class_75903 = class_75902;
                    }
                    hashMap.get(class_75903).string39((class_1011)object2);
                    ((class_1011)object2).close();
                }) ? 1 : 0;
            }
            return;
        }
        catch (Throwable throwable) {
            module_DDD435.invoke127.get(class_75902).string39(null);
            long unused3 = 0x6E3C1DB7007F8594L ^ l;
            module_DDD435.getLogger().warn("Unable to load image: " + string);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe(stage=Stage.ALL)
    private void field65(EventCancellableImpl3 object) {
        block5: {
            block4: {
                long l = a ^ 0x16E14B5C3481L;
                String string = Spammer.i();
                ExtraChat module_DDD435 = object2;
                Object object2 = object;
                object = module_DDD435;
                try {
                    Object object3;
                    try {
                        object3 = object;
                        if (string != null) break block4;
                        Object object4 = object2;
                        ((ExtraChat)object3).field615.set(((Event)object4).getStage().equals((Object)Stage.PRE));
                        if (!((Event)object4).getStage().equals((Object)Stage.PRE)) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ExtraChat.a(class_1512);
                    }
                    object3 = object;
                }
                catch (class_151 class_1513) {
                    throw ExtraChat.a(class_1513);
                }
            }
            ((ExtraChat)object3).field560 = null;
        }
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe
    private void field50(EventCancellable$3 var1_1) {

    }
    @Subscribe(priority=700)
    private void invoke139(EventPacket$Receive object) {
        boolean bl;
        Object object2;
        block9: {
            Object object3;
            ExtraChat module_DDD435;
            String string;
            block8: {
                long l = a ^ 0x75444AC9F8B2L;
                string = Spammer.i();
                module_DDD435 = object4;
                object3 = object4 = ((EventPacket)object).getPacket();
                try {
                    try {
                        if (string != null) break block8;
                        if (!(object3 instanceof class_7439)) return;
                    }
                    catch (class_151 class_1512) {
                        throw ExtraChat.a(class_1512);
                    }
                    object3 = object4;
                }
                catch (class_151 class_1513) {
                    throw ExtraChat.a(class_1513);
                }
            }
            object2 = (class_7439)object3;
            Object object4 = ((class_7439)object2).comp_763();
            object = (IMixinClientboundSystemChatPacket)((Object)((EventPacket)object).getPacket());
            try {
                try {
                    bl = (Boolean)module_DDD435.invoke85.getValue();
                    if (string != null) break block9;
                    if (!bl) return;
                }
                catch (class_151 class_1514) {
                    throw ExtraChat.a(class_1514);
                }
                bl = object4.getString().contains("\u0018");
            }
            catch (class_151 class_1515) {
                throw ExtraChat.a(class_1515);
            }
        }
        if (!bl) return;
        object2 = class_2561.method_43473();
        object4.method_27658((arg_0, arg_1) -> ExtraChat.lambda$onPacketReceive$6((class_5250)object2, arg_0, arg_1), (class_2583)((Object)((class_5348.class_5246)((Object)class_2583.field_24360))));
        object.setContent((class_2561)object2);
    }

    @Subscribe
    private void field179(EventAddChat eventAddChat) {
        Object object;
        CallSite callSite;
        CallSite callSite2;
        CallSite callSite3;
        CallSite callSite4;
        ExtraChat module_DDD435;
        long l;
        block12: {
            ExtraChat module_DDD4352;
            block10: {
                block11: {
                    CallSite callSite5;
                    CallSite callSite6;
                    block13: {
                        block9: {
                            CallSite callSite7;
                            block8: {
                                l = a ^ 0x4C377523BF16L;
                                callSite6 = ExtraChat.m("q", (long)-2285991089746095040L, (long)l);
                                module_DDD435 = callSite8;
                                try {
                                    try {
                                        callSite7 = ExtraChat.m("\u00fa", (Object)ExtraChat.m("\u00cd", (long)-2292447935466898869L, (long)l), (long)-2285403549787290143L, (long)l);
                                        if (callSite6 != null) break block8;
                                        if (callSite7 == null) break block9;
                                    }
                                    catch (class_151 class_1512) {
                                        throw ExtraChat.m("q", (Object)class_1512, (long)-2295512505629072470L, (long)l);
                                    }
                                    callSite7 = ExtraChat.m("\u00fa", (Object)ExtraChat.m("\u00cd", (long)-2292447935466898869L, (long)l), (long)-2285403549787290143L, (long)l);
                                }
                                catch (class_151 class_1513) {
                                    throw ExtraChat.m("q", (Object)class_1513, (long)-2295512505629072470L, (long)l);
                                }
                            }
                            callSite5 = ExtraChat.m("l", (Object)ExtraChat.m("l", (Object)callSite7, (long)-2289832621657621320L, (long)l), (long)-2294356374864937587L, (long)l);
                            break block13;
                        }
                        callSite5 = ExtraChat.m("q", (Object)ExtraChat.c("c", (int)20739, (long)(0x34483FA917A03FA1L ^ l)), (long)-2282795310955150556L, (long)l);
                    }
                    callSite4 = callSite5;
                    CallSite callSite8 = ExtraChat.m("q", (long)-2278967708642592156L, (long)l);
                    callSite3 = ExtraChat.m("l", (Object)ExtraChat.m("l", (Object)eventAddChat, (long)-2281761795458154588L, (long)l), (long)-2291724943722959175L, (long)l);
                    callSite2 = ExtraChat.m("q", (Object)ExtraChat.m("q", (Object)ExtraChat.m("l", (Object)callSite3, (long)-2296010173924465147L, (long)l), (long)-2286697367094224647L, (long)l), (boolean)(3 >> 2), (long)-2293635018562029962L, (long)l);
                    try {
                        try {
                            callSite = ExtraChat.m("\u00cd", (long)-2290345755625644218L, (long)l);
                            module_DDD4352 = module_DDD435;
                            if (callSite6 != null) break block10;
                            if (ExtraChat.m("l", (Object)((Boolean)((Object)ExtraChat.m("l", (Object)ExtraChat.m("\u00fa", (Object)module_DDD4352, (long)-2292596341046836033L, (long)l), (long)-2287400268197998464L, (long)l))), (long)-2282436405517252580L, (long)l) == false) break block11;
                        }
                        catch (class_151 class_1514) {
                            throw ExtraChat.m("q", (Object)class_1514, (long)-2295512505629072470L, (long)l);
                        }
                        object = -1;
                        break block12;
                    }
                    catch (class_151 class_1515) {
                        throw ExtraChat.m("q", (Object)class_1515, (long)-2295512505629072470L, (long)l);
                    }
                }
                module_DDD4352 = module_DDD435;
            }
            object = ExtraChat.m("l", (Object)ExtraChat.m("\u00fa", (Object)module_DDD4352, (long)-2283766281360289610L, (long)l), (long)-2291865914862735479L, (long)l);
        }
        CallSite callSite9 = ExtraChat.m("l", (Object)ExtraChat.m("l", (Object)ExtraChat.m("l", (Object)ExtraChat.m("l", (Object)callSite, (int)object, (long)-2288960627994736800L, (long)l), (Object)((Boolean)((Object)ExtraChat.m("l", (Object)ExtraChat.m("\u00fa", (Object)module_DDD435, (long)-2285276029727827170L, (long)l), (long)-2287400268197998464L, (long)l))), (long)-2279746785085211998L, (long)l), (Object)((Boolean)((Object)ExtraChat.m("l", (Object)ExtraChat.m("\u00fa", (Object)module_DDD435, (long)-2295147055976849458L, (long)l), (long)-2287400268197998464L, (long)l))), (long)-2281621095770783778L, (long)l), (Object)((Boolean)((Object)ExtraChat.m("l", (Object)ExtraChat.m("\u00fa", (Object)module_DDD435, (long)-2286348287186478209L, (long)l), (long)-2287400268197998464L, (long)l))), (long)-2286882629491661259L, (long)l);
        ExtraChat.m("l", (Object)callSite3, (arg_0, arg_1) -> module_DDD435.lambda$onAddChatComponent$7((String)((Object)callSite4), (PlayerMessage)((Object)callSite2), (class_5250)((Object)callSite8), (class_2583)((Object)callSite9), arg_0, arg_1), (Object)ExtraChat.m("\u00cd", (long)-2290345755625644218L, (long)l), (long)-2287264400820334150L, (long)l);
        ExtraChat.m("l", (Object)eventAddChat, (Object)callSite8, (long)-2289749927762981571L, (long)l);
        ExtraChat.m("l", (Object)ExtraChat.m("l", (Object)ExtraChat.m("\u00fa", (Object)module_DDD435, (long)-2292328158426000222L, (long)l), (long)-2280755184680185979L, (long)l), (long)-2286228240440754666L, (long)l);
    }

    @Subscribe(stage=Stage.POST)
    private void field609(EventRenderScreen eventRenderScreen) {
        block45: {
            Object object;
            double d;
            double d2;
            Rusherhack$25 c_2F2127;
            double d3;
            double d4;
            ExtraChat module_DDD435;
            long l;
            block60: {
                Object object2;
                block58: {
                    block59: {
                        Rusherhack$25 c_2F21272;
                        CallSite callSite;
                        block56: {
                            block57: {
                                Object object3;
                                CallSite callSite2;
                                block48: {
                                    block49: {
                                        block54: {
                                            CallSite callSite3;
                                            CallSite callSite4;
                                            block55: {
                                                CallSite callSite5;
                                                block52: {
                                                    block53: {
                                                        CallSite callSite6;
                                                        block50: {
                                                            CallSite callSite7;
                                                            block51: {
                                                                Object object4;
                                                                Object object5;
                                                                block47: {
                                                                    Object object6;
                                                                    block46: {
                                                                        block44: {
                                                                            l = a ^ 0x74F4F69A2C94L;
                                                                            module_DDD435 = object5;
                                                                            object5 = ExtraChat.m("l", (Object)eventRenderScreen, (long)8332274051463554894L, (long)l);
                                                                            callSite = ExtraChat.m("q", (long)8342003467379820482L, (long)l);
                                                                            try {
                                                                                try {
                                                                                    object6 = ExtraChat.m("l", (Object)((Boolean)((Object)ExtraChat.m("l", (Object)ExtraChat.m("\u00fa", (Object)module_DDD435, (long)8336466480588797655L, (long)l), (long)8341719089358914306L, (long)l))), (long)8345470195006970782L, (long)l);
                                                                                    if (callSite != null) break block44;
                                                                                    if (object6 == false) break block45;
                                                                                }
                                                                                catch (class_151 class_1512) {
                                                                                    throw ExtraChat.m("q", (Object)class_1512, (long)8333501311768768552L, (long)l);
                                                                                }
                                                                                object6 = ExtraChat.m("l", (Object)((Boolean)((Object)ExtraChat.m("l", (Object)ExtraChat.m("\u00fa", (Object)module_DDD435, (long)8344714707417612115L, (long)l), (long)8341719089358914306L, (long)l))), (long)8345470195006970782L, (long)l);
                                                                            }
                                                                            catch (class_151 class_1513) {
                                                                                throw ExtraChat.m("q", (Object)class_1513, (long)8333501311768768552L, (long)l);
                                                                            }
                                                                        }
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    if (callSite != null) break block46;
                                                                                    if (object6 == false) break block45;
                                                                                }
                                                                                catch (class_151 class_1514) {
                                                                                    throw ExtraChat.m("q", (Object)class_1514, (long)8333501311768768552L, (long)l);
                                                                                }
                                                                                object4 = object5;
                                                                                if (callSite != null) break block47;
                                                                            }
                                                                            catch (class_151 class_1515) {
                                                                                throw ExtraChat.m("q", (Object)class_1515, (long)8333501311768768552L, (long)l);
                                                                            }
                                                                            object6 = object4 instanceof class_408;
                                                                        }
                                                                        catch (class_151 class_1516) {
                                                                            throw ExtraChat.m("q", (Object)class_1516, (long)8333501311768768552L, (long)l);
                                                                        }
                                                                    }
                                                                    if (object6 == false) break block45;
                                                                    object4 = object5;
                                                                }
                                                                class_408 unused0 = (class_408)object4;
                                                                EventRenderScreen eventRenderScreen2 = eventRenderScreen;
                                                                d4 = (double)ExtraChat.m("l", (Object)eventRenderScreen2, (long)8340623813207155862L, (long)l);
                                                                d3 = (double)ExtraChat.m("l", (Object)eventRenderScreen2, (long)8343221034882277726L, (long)l);
                                                                object5 = ExtraChat.m("\u00fa", (Object)module_DDD435, (long)8334015806265676938L, (long)l);
                                                                if (object5 == null) {
                                                                    return;
                                                                }
                                                                try {
                                                                    callSite2 = ExtraChat.m("\u00fa", (Object)module_DDD435, (long)8345251120897340617L, (long)l);
                                                                    object3 = object5;
                                                                    if (callSite != null) break block48;
                                                                    if (ExtraChat.m("l", (Object)callSite2, (Object)object3, (long)8333007461186752019L, (long)l) == false) {
                                                                    }
                                                                    break block49;
                                                                }
                                                                catch (class_151 class_1517) {
                                                                    throw ExtraChat.m("q", (Object)class_1517, (long)8333501311768768552L, (long)l);
                                                                }
                                                                RusherhackImpl20 c_5CF5D0 = new RusherhackImpl20(-1);
                                                                ExtraChat.m("l", (Object)ExtraChat.m("l", (Object)object5, (long)8332752375785119213L, (long)l), (Object)c_5CF5D0, (long)8332468314503221947L, (long)l);
                                                                CallSite callSite8 = ExtraChat.m("l", (Object)c_5CF5D0, (long)8343726148112769126L, (long)l);
                                                                callSite7 = ExtraChat.m("l", (Object)ExtraChat.m("l", (Object)ExtraChat.m("l", (Object)ExtraChat.m("\u00cd", (long)8340322821010410000L, (long)l), (Object)callSite8, (long)8340211685044330543L, (long)l), (long)8344672473279336156L, (long)l), (long)8339172970383863396L, (long)l);
                                                                try {
                                                                    try {
                                                                        callSite6 = callSite7;
                                                                        if (callSite != null) break block50;
                                                                        if (ExtraChat.m("l", (Object)callSite6, (long)8338358923744904466L, (long)l) == false) break block51;
                                                                    }
                                                                    catch (class_151 class_1518) {
                                                                        throw ExtraChat.m("q", (Object)class_1518, (long)8333501311768768552L, (long)l);
                                                                    }
                                                                    return;
                                                                }
                                                                catch (class_151 class_1519) {
                                                                    throw ExtraChat.m("q", (Object)class_1519, (long)8333501311768768552L, (long)l);
                                                                }
                                                            }
                                                            callSite6 = ExtraChat.m("l", (Object)callSite7, (long)8336281810634001320L, (long)l);
                                                        }
                                                        callSite4 = ExtraChat.m("l", (Object)((MatchResult)((Object)callSite6)), (long)8340413945325993215L, (long)l);
                                                        try {
                                                            callSite5 = ExtraChat.m("l", (Object)ExtraChat.m("l", (Object)callSite4, (long)8338107957496154085L, (long)l), (Object)ExtraChat.m("q", (Object)ExtraChat.c("c", (int)18119, (long)(0x270D434FBB25BBCEL ^ l)), (long)8344274938452100973L, (long)l), (long)8333334239092116263L, (long)l);
                                                            if (callSite != null) break block52;
                                                            if (callSite5 != false) break block53;
                                                        }
                                                        catch (class_151 class_15110) {
                                                            throw ExtraChat.m("q", (Object)class_15110, (long)8333501311768768552L, (long)l);
                                                        }
                                                        return;
                                                    }
                                                    try {
                                                        callSite3 = ExtraChat.m("l", (Object)callSite4, (long)8338107957496154085L, (long)l);
                                                        if (callSite != null) break block54;
                                                        callSite5 = ExtraChat.m("l", (Object)callSite3, (Object)ExtraChat.m("q", (Object)ExtraChat.c("c", (int)23301, (long)(0x5569C7731464A61AL ^ l)), (long)8346253136661237926L, (long)l), (long)8345435366497641886L, (long)l);
                                                    }
                                                    catch (class_151 class_15111) {
                                                        throw ExtraChat.m("q", (Object)class_15111, (long)8333501311768768552L, (long)l);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    if (callSite5 != false) break block55;
                                                                    callSite3 = ExtraChat.m("l", (Object)callSite4, (long)8338107957496154085L, (long)l);
                                                                    if (callSite != null) break block54;
                                                                }
                                                                catch (class_151 class_15112) {
                                                                    throw ExtraChat.m("q", (Object)class_15112, (long)8333501311768768552L, (long)l);
                                                                }
                                                                if (ExtraChat.m("l", (Object)callSite3, (Object)ExtraChat.m("q", (Object)ExtraChat.c("c", (int)17231, (long)(0x696E9E3B1A6ABE59L ^ l)), (long)8344274938452100973L, (long)l), (long)8345435366497641886L, (long)l) != false) break block55;
                                                            }
                                                            catch (class_151 class_15113) {
                                                                throw ExtraChat.m("q", (Object)class_15113, (long)8333501311768768552L, (long)l);
                                                            }
                                                            callSite3 = ExtraChat.m("l", (Object)callSite4, (long)8338107957496154085L, (long)l);
                                                            if (callSite != null) break block54;
                                                        }
                                                        catch (class_151 class_15114) {
                                                            throw ExtraChat.m("q", (Object)class_15114, (long)8333501311768768552L, (long)l);
                                                        }
                                                        if (ExtraChat.m("l", (Object)callSite3, (Object)ExtraChat.m("q", (Object)ExtraChat.c("c", (int)5506, (long)(0x732C6D04EF9F6893L ^ l)), (long)8346253136661237926L, (long)l), (long)8345435366497641886L, (long)l) != false) break block55;
                                                    }
                                                    catch (class_151 class_15115) {
                                                        throw ExtraChat.m("q", (Object)class_15115, (long)8333501311768768552L, (long)l);
                                                    }
                                                    return;
                                                }
                                                catch (class_151 class_15116) {
                                                    throw ExtraChat.m("q", (Object)class_15116, (long)8333501311768768552L, (long)l);
                                                }
                                            }
                                            callSite3 = ExtraChat.m("l", (Object)ExtraChat.m("\u00fa", (Object)module_DDD435, (long)8345251120897340617L, (long)l), (Object)object5, (Object)new Rusherhack$25(), (long)8348256537725401912L, (long)l);
                                            ExtraChat.m("l", (Object)module_DDD435, (Object)object5, (Object)callSite4, (long)8339370362712988041L, (long)l);
                                        }
                                        return;
                                    }
                                    callSite2 = ExtraChat.m("\u00fa", (Object)module_DDD435, (long)8345251120897340617L, (long)l);
                                    object3 = object5;
                                }
                                c_2F21272 = c_2F2127 = (Rusherhack$25)((Object)ExtraChat.m("l", (Object)callSite2, (Object)object3, (long)8333739245431153054L, (long)l));
                                try {
                                    try {
                                        if (callSite != null) break block56;
                                        if (ExtraChat.m("\u00fa", (Object)c_2F21272, (long)8340304656329355462L, (long)l) == false) break block57;
                                    }
                                    catch (class_151 class_15117) {
                                        throw ExtraChat.m("q", (Object)class_15117, (long)8333501311768768552L, (long)l);
                                    }
                                    ExtraChat.m("l", (Object)ExtraChat.m("l", (Object)eventRenderScreen, (long)8348783887548471334L, (long)l), (Object)ExtraChat.m("\u00fa", (Object)ExtraChat.m("\u00cd", (long)8335510333600000457L, (long)l), (long)8338634691764332758L, (long)l), (Object)ExtraChat.m("q", (Object)ExtraChat.c("c", (int)13430, (long)(0x51E0A45455EC968L ^ l)), (long)8344274938452100973L, (long)l), (int)((int)(d4 + 10.0)), (int)((int)(d3 + 10.0)), (int)ExtraChat.m("l", (Object)ExtraChat.m("\u00cd", (long)8338709135631444753L, (long)l), (long)8335916870472621433L, (long)l), (long)8348642723051595845L, (long)l);
                                    return;
                                }
                                catch (class_151 class_15118) {
                                    throw ExtraChat.m("q", (Object)class_15118, (long)8333501311768768552L, (long)l);
                                }
                            }
                            c_2F21272 = c_2F2127;
                        }
                        try {
                            if (ExtraChat.m("l", (Object)c_2F21272, (long)8340867683838663316L, (long)l) == null) {
                                ExtraChat.m("l", (Object)ExtraChat.m("l", (Object)eventRenderScreen, (long)8348783887548471334L, (long)l), (Object)ExtraChat.m("\u00fa", (Object)ExtraChat.m("\u00cd", (long)8335510333600000457L, (long)l), (long)8338634691764332758L, (long)l), (Object)ExtraChat.m("q", (Object)ExtraChat.c("c", (int)5919, (long)(0x5ECB27E0EB5CEA23L ^ l)), (long)8346253136661237926L, (long)l), (int)((int)(d4 + 10.0)), (int)((int)(d3 + 10.0)), (int)ExtraChat.m("l", (Object)ExtraChat.m("\u00cd", (long)8343474567739957541L, (long)l), (long)8335916870472621433L, (long)l), (long)8348642723051595845L, (long)l);
                                return;
                            }
                        }
                        catch (class_151 class_15119) {
                            throw ExtraChat.m("q", (Object)class_15119, (long)8333501311768768552L, (long)l);
                        }
                        d2 = 2.0 / (double)ExtraChat.m("l", (Object)((Integer)((Object)ExtraChat.m("l", (Object)ExtraChat.m("l", (Object)ExtraChat.m("\u00fa", (Object)ExtraChat.m("\u00cd", (long)8335510333600000457L, (long)l), (long)8348583767453089885L, (long)l), (long)8348059315885574465L, (long)l), (long)8349617290068267881L, (long)l))), (long)8343022569877301412L, (long)l) * ((double)ExtraChat.m("l", (Object)ExtraChat.m("l", (Object)ExtraChat.m("\u00cd", (long)8335510333600000457L, (long)l), (long)8333200955371328222L, (long)l), (long)8339988309835154586L, (long)l) / 1080.0);
                        try {
                            try {
                                d = 20000.0 * d2;
                                object2 = ExtraChat.m("l", (Object)((IKey)((Object)ExtraChat.m("l", (Object)ExtraChat.m("\u00fa", (Object)module_DDD435, (long)8344243099510334722L, (long)l), (long)8341719089358914306L, (long)l))), (long)8341336498427916449L, (long)l);
                                if (callSite != null) break block58;
                                if (object2 == false) break block59;
                            }
                            catch (class_151 class_15120) {
                                throw ExtraChat.m("q", (Object)class_15120, (long)8333501311768768552L, (long)l);
                            }
                            object = 4;
                            break block60;
                        }
                        catch (class_151 class_15121) {
                            throw ExtraChat.m("q", (Object)class_15121, (long)8333501311768768552L, (long)l);
                        }
                    }
                    object2 = true;
                }
                object = object2;
            }
            double d5 = d * (double)object * (double)ExtraChat.m("l", (Object)((Float)((Object)ExtraChat.m("l", (Object)ExtraChat.m("\u00fa", (Object)module_DDD435, (long)8343405223441187973L, (long)l), (long)8341719089358914306L, (long)l))), (long)8342355112750182419L, (long)l);
            d2 = (int)ExtraChat.m("q", (double)((double)((float)ExtraChat.m("l", (Object)c_2F2127, (long)8344601704480839859L, (long)l) / (float)ExtraChat.m("l", (Object)c_2F2127, (long)8339577929280363952L, (long)l)) * d5), (long)8342181453409218949L, (long)l);
            int n = (int)d2;
            int n2 = (int)((d5 /= d2) - ((double)n - d2));
            int n3 = n;
            ExtraChat.m("l", (Object)ExtraChat.m("l", (Object)eventRenderScreen, (long)8348783887548471334L, (long)l), (Object)ExtraChat.m("\u00cd", (long)8349483627944175024L, (long)l), (Object)ExtraChat.m("l", (Object)c_2F2127, (long)8340867683838663316L, (long)l), (int)((int)(d4 + 10.0)), (int)((int)(d3 + 10.0) - n2), (float)0.0f, (float)0.0f, (int)n3, (int)n2, (int)n3, (int)n2, (long)8338524994896213188L, (long)l);
        }
    }

    private int field414() {
        long l = a ^ 0x5E0C87C72F34L;
        return (int)((double)MixinHelper.getChatFont((class_327)Globals.mc.field_1772).field_2000 * (Globals.mc.field_1690.method_42546().method_41753() + 1.0));
    }

    /*
     * Exception decompiling
     */
    private void field188(class_303.class_7590 var1_2, Matrix3x2f var2_4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 3[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    private /* synthetic */ void lambda$onRenderChatString$3(EventCancellable$3 c_4A7B47, Matrix3x2f object) {
        long l = a ^ 0x2D9183D34C4L;
        ExtraChat module_DDD435 = module_DDD4352;
        ExtraChat module_DDD4352 = object;
        object = module_DDD435;
        ((ExtraChat)object).field188(c_4A7B47.string16(), (Matrix3x2f)((class_303.class_7590)((Matrix3x2f)module_DDD4352)));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ Optional lambda$onAddChatComponent$7(String string, PlayerMessage object, class_5250 class_52502, class_2583 class_25832, class_2583 class_25833, String string2) {
        block62: {
            block58: {
                int n;
                String string3;
                String string4;
                ExtraChat module_DDD435;
                String string5;
                block61: {
                    String string6;
                    block60: {
                        boolean bl;
                        block57: {
                            block55: {
                                block56: {
                                    long l = a ^ 0x2875223B0B15L;
                                    string5 = Spammer.i();
                                    module_DDD435 = this;
                                    try {
                                        try {
                                            try {
                                                bl = (Boolean)module_DDD435.field161.getValue();
                                                if (string5 != null) break block55;
                                                if (!bl) break block56;
                                            }
                                            catch (class_151 class_1512) {
                                                throw ExtraChat.a(class_1512);
                                            }
                                            bl = string2.toLowerCase().contains(string.toLowerCase());
                                            if (string5 != null) break block55;
                                        }
                                        catch (class_151 class_1513) {
                                            throw ExtraChat.a(class_1513);
                                        }
                                        if (!bl) break block56;
                                    }
                                    catch (class_151 class_1514) {
                                        throw ExtraChat.a(class_1514);
                                    }
                                    long unused1 = 0xE8A3DA19205ED9DL ^ l;
                                    unused1 = 0x215A46F5A1E8FE15L ^ l;
                                    string2 = string2.replaceAll("(?i)" + string, "REDACTED");
                                }
                                bl = (Boolean)module_DDD435.string149.getValue();
                            }
                            try {
                                try {
                                    if (string5 != null) break block57;
                                    if (!bl) break block58;
                                }
                                catch (class_151 class_1515) {
                                    throw ExtraChat.a(class_1515);
                                }
                                bl = (Boolean)module_DDD435.field208.getValue();
                            }
                            catch (class_151 class_1516) {
                                throw ExtraChat.a(class_1516);
                            }
                        }
                        try {
                            block59: {
                                try {
                                    try {
                                        try {
                                            try {
                                                if (!bl) break block59;
                                                string6 = ((PlayerMessage)object).getSender();
                                                if (string5 != null) break block60;
                                            }
                                            catch (class_151 class_1517) {
                                                throw ExtraChat.a(class_1517);
                                            }
                                            if (string6 == null) break block59;
                                        }
                                        catch (class_151 class_1518) {
                                            throw ExtraChat.a(class_1518);
                                        }
                                        String string3 = ((PlayerMessage)object).getSender();
                                        string3 = string;
                                        if (string5 != null) break block61;
                                    }
                                    catch (class_151 class_1519) {
                                        throw ExtraChat.a(class_1519);
                                    }
                                    if (string4.equalsIgnoreCase(string3)) break block58;
                                }
                                catch (class_151 class_15110) {
                                    throw ExtraChat.a(class_15110);
                                }
                            }
                            string6 = string2;
                        }
                        catch (class_151 class_15111) {
                            throw ExtraChat.a(class_15111);
                        }
                    }
                    String string4 = string6;
                    string4 = string6;
                }
                object = string3;
                int n2 = 5 >> 3;
                int n3 = 2 & 5;
                String[] stringArray = string4.split(RenderImpl4.invoke117("8"));
                int n4 = n = 3 >> 2;
                while (n4 < stringArray.length) {
                    block65: {
                        String string7;
                        String string8;
                        class_5250 class_52503;
                        class_2583 class_25834;
                        block75: {
                            block74: {
                                class_2583 class_25835;
                                String string9;
                                block73: {
                                    block71: {
                                        int n5;
                                        block72: {
                                            int n6;
                                            block70: {
                                                int n7;
                                                block68: {
                                                    block69: {
                                                        int n8;
                                                        block66: {
                                                            block67: {
                                                                block63: {
                                                                    string9 = stringArray[n];
                                                                    n7 = n3;
                                                                    n3 += string9.length() + (3 & 5);
                                                                    try {
                                                                        block64: {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        if (string5 != null) break block62;
                                                                                        n8 = module_DDD435.field388.contains(string9.toLowerCase());
                                                                                        if (string5 != null) break block63;
                                                                                    }
                                                                                    catch (class_151 class_15112) {
                                                                                        throw ExtraChat.a(class_15112);
                                                                                    }
                                                                                    if (n8 != 0) break block64;
                                                                                }
                                                                                catch (class_151 class_15113) {
                                                                                    throw ExtraChat.a(class_15113);
                                                                                }
                                                                                if (string5 == null) break block65;
                                                                            }
                                                                            catch (class_151 class_15114) {
                                                                                throw ExtraChat.a(class_15114);
                                                                            }
                                                                        }
                                                                        n8 = string9.equalsIgnoreCase(string);
                                                                    }
                                                                    catch (class_151 class_15115) {
                                                                        throw ExtraChat.a(class_15115);
                                                                    }
                                                                }
                                                                try {
                                                                    try {
                                                                        if (string5 != null) break block66;
                                                                        if (n8 != 0) break block67;
                                                                    }
                                                                    catch (class_151 class_15116) {
                                                                        throw ExtraChat.a(class_15116);
                                                                    }
                                                                    n8 = 2 ^ 3;
                                                                    break block66;
                                                                }
                                                                catch (class_151 class_15117) {
                                                                    throw ExtraChat.a(class_15117);
                                                                }
                                                            }
                                                            n8 = 0;
                                                        }
                                                        n6 = n8;
                                                        try {
                                                            try {
                                                                n4 = ((Boolean)module_DDD435.method19.getValue()).booleanValue() ? 1 : 0;
                                                                if (string5 != null) break block68;
                                                                if (n4 == 0) break block69;
                                                            }
                                                            catch (class_151 class_15118) {
                                                                throw ExtraChat.a(class_15118);
                                                            }
                                                            int unused2 = 3 & 5;
                                                            boolean unused3 = module_DDD435.C;
                                                            module_DDD435.C = module_DDD435.C;
                                                        }
                                                        catch (class_151 class_15119) {
                                                            throw ExtraChat.a(class_15119);
                                                        }
                                                    }
                                                    n4 = ((Boolean)module_DDD435.field241.getValue()).booleanValue() ? 1 : 0;
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (string5 != null) continue;
                                                                        if (n4 == 0) break block65;
                                                                    }
                                                                    catch (class_151 class_15120) {
                                                                        throw ExtraChat.a(class_15120);
                                                                    }
                                                                    n4 = ((Boolean)module_DDD435.field193.getValue()).booleanValue() ? 1 : 0;
                                                                    if (string5 != null) continue;
                                                                }
                                                                catch (class_151 class_15121) {
                                                                    throw ExtraChat.a(class_15121);
                                                                }
                                                                if (n4 == 0) break block65;
                                                            }
                                                            catch (class_151 class_15122) {
                                                                throw ExtraChat.a(class_15122);
                                                            }
                                                            class_52502.method_10852(class_2561.method_43470(((String)object).substring(n2, n7)).method_27696(class_25833));
                                                            n5 = ((Boolean)module_DDD435.field94.getValue()).booleanValue();
                                                            if (string5 != null) break block70;
                                                        }
                                                        catch (class_151 class_15123) {
                                                            throw ExtraChat.a(class_15123);
                                                        }
                                                        if (n5 == 0) break block71;
                                                    }
                                                    catch (class_151 class_15124) {
                                                        throw ExtraChat.a(class_15124);
                                                    }
                                                    n5 = ((Boolean)module_DDD435.H.getValue()).booleanValue() ? 1 : 0;
                                                }
                                                catch (class_151 class_15125) {
                                                    throw ExtraChat.a(class_15125);
                                                }
                                            }
                                            try {
                                                if (string5 != null) break block72;
                                                if (n5 != 0) break block71;
                                            }
                                            catch (class_151 class_15126) {
                                                throw ExtraChat.a(class_15126);
                                            }
                                            n5 = n6;
                                        }
                                        try {
                                            if (n5 == 0) break block71;
                                            class_25835 = class_25832.method_36139(Colors.invoke11.field249.getValueRGB());
                                            break block73;
                                        }
                                        catch (class_151 class_15127) {
                                            throw ExtraChat.a(class_15127);
                                        }
                                    }
                                    class_25835 = class_25832;
                                }
                                class_25834 = class_25835;
                                try {
                                    class_52503 = class_52502;
                                    string8 = string9;
                                    if (n != stringArray.length - (4 ^ 5)) break block74;
                                    string7 = "";
                                    break block75;
                                }
                                catch (class_151 class_15128) {
                                    throw ExtraChat.a(class_15128);
                                }
                            }
                            string7 = CommandException.$("2");
                        }
                        class_52503.method_10852(class_2561.method_43470(string8 + string7).method_27696(class_25833).method_27696(class_25834));
                        Object object2 = object;
                        string2 = ((String)object2).substring(Math.min(((String)object2).length(), n3));
                        n2 = n3;
                    }
                    n4 = ++n;
                }
            }
            class_52502.method_10852(class_2561.method_43470(string2).method_27696(class_25833));
        }
        return Optional.empty();
    }

    private static /* synthetic */ void lambda$onRenderChatString$5(Matrix3x2f matrix3x2f) {
        long l = a ^ 0x5F9F76177AF1L;
        matrix3x2f.translate(14.0f, 0.0f);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe(stage=Stage.PRE)
    private void string4(EventUpdate object) {
        block5: {
            Object object2;
            block4: {
                long l = a ^ 0x18826C6FE205L;
                ExtraChat module_DDD435 = object3;
                Object object3 = object;
                object = module_DDD435;
                String string = Spammer.i();
                ((ExtraChat)object).invoke127.entrySet().removeIf(entry -> {
                    long l;
                    block5: {
                        block6: {
                            long l2 = a ^ 0x2AC5D0B00675L;
                            String string = Spammer.i();
                            try {
                                try {
                                    long l3 = System.currentTimeMillis() - ((Rusherhack$25)entry.getValue()).field464 - TimeUnit.MINUTES.toMillis((long)ExtraChat.e("p", (int)12927, (long)(0x7D46F988F67B7ED1L ^ l2)));
                                    l = l3 == 0L ? 0 : (l3 < 0L ? -1 : 1);
                                    if (string != null) break block5;
                                    if (l > 0) {
                                    }
                                    break block6;
                                }
                                catch (class_151 class_1512) {
                                    throw ExtraChat.a(class_1512);
                                }
                                ((Rusherhack$25)entry.getValue()).close();
                                return 3 >> 1;
                            }
                            catch (class_151 class_1513) {
                                throw ExtraChat.a(class_1513);
                            }
                        }
                        l = 0;
                    }
                    return (boolean)l;
                });
                String string2 = string;
                try {
                    try {
                        object2 = ((ExtraChat)object).field98;
                        if (string2 != null) break block4;
                        if (object2.isEmpty()) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ExtraChat.a(class_1512);
                    }
                    object2 = ((ExtraChat)object).field98.poll();
                }
                catch (class_151 class_1513) {
                    throw ExtraChat.a(class_1513);
                }
            }
            ((Runnable)object2).run();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field582(EventUpdate object) {
        block17: {
            boolean bl;
            long l;
            block18: {
                block19: {
                    String string;
                    block16: {
                        block14: {
                            block15: {
                                l = a ^ 0x17C666B15A5EL;
                                string = Spammer.i();
                                ExtraChat module_DDD435 = iterator;
                                Iterator<PlayerRelation> iterator = object;
                                object = module_DDD435;
                                try {
                                    try {
                                        bl = ((ExtraChat)object).C;
                                        if (string != null) break block14;
                                        if (!bl) break block15;
                                    }
                                    catch (class_151 class_1512) {
                                        throw ExtraChat.a(class_1512);
                                    }
                                    ExtraChat.m("l", (Object)ExtraChat.m("\u00fa", (Object)Globals.mc, (long)360506109113524393L, (long)l), (Object)ExtraChat.m("\u00cd", (long)388553365355353974L, (long)l), (float)1.0f, (float)1.0f, (long)368130906531108456L, (long)l);
                                    ((ExtraChat)object).C = 3 >> 2;
                                }
                                catch (class_151 class_1513) {
                                    throw ExtraChat.a(class_1513);
                                }
                            }
                            bl = (Boolean)((ExtraChat)object).string149.getValue();
                        }
                        try {
                            try {
                                if (string != null) break block16;
                                if (!bl) break block17;
                            }
                            catch (class_151 class_1514) {
                                throw ExtraChat.a(class_1514);
                            }
                            Object object2 = object;
                            ((ExtraChat)object2).field388.clear();
                            bl = (Boolean)((ExtraChat)object2).string138.getValue();
                        }
                        catch (class_151 class_1515) {
                            throw ExtraChat.a(class_1515);
                        }
                    }
                    try {
                        try {
                            if (string != null) break block18;
                            if (!bl) break block19;
                        }
                        catch (class_151 class_1516) {
                            throw ExtraChat.a(class_1516);
                        }
                        ((ExtraChat)object).field388.add(Globals.mc.method_1548().method_1676().toLowerCase());
                    }
                    catch (class_151 class_1517) {
                        throw ExtraChat.a(class_1517);
                    }
                }
                bl = (Boolean)((ExtraChat)object).string67.getValue();
            }
            if (bl) {
                Iterator<PlayerRelation> iterator = iterator = ((RelationManagerImpl)((Object)ExtraChat.m("l", (Object)ExtraChat.m("\u00cd", (long)395958451005178825L, (long)l), (long)393534388128259710L, (long)l))).getFriends().iterator();
                while (iterator.hasNext()) {
                    PlayerRelation playerRelation = iterator.next();
                    iterator = iterator;
                    ((ExtraChat)object).field388.add(playerRelation.username().toLowerCase());
                }
            }
        }
    }

    public class_327 decrypt4(class_327 object) {
        block14: {
            boolean bl;
            block15: {
                String string;
                block13: {
                    long l = a ^ 0x1166C81349D0L;
                    string = Spammer.i();
                    ExtraChat module_DDD435 = object2;
                    Object object2 = object;
                    object = module_DDD435;
                    try {
                        try {
                            bl = ((ToggleableModule)object).isToggled();
                            if (string != null) break block13;
                            if (bl) {
                            }
                            break block14;
                        }
                        catch (class_151 class_1512) {
                            throw ExtraChat.a(class_1512);
                        }
                        bl = (Boolean)((ExtraChat)object).field356.getValue();
                    }
                    catch (class_151 class_1513) {
                        throw ExtraChat.a(class_1513);
                    }
                }
                try {
                    try {
                        if (string != null) break block15;
                        if (bl) {
                        }
                        break block14;
                    }
                    catch (class_151 class_1514) {
                        throw ExtraChat.a(class_1514);
                    }
                    bl = ((ExtraChat)object).field615.get();
                }
                catch (class_151 class_1515) {
                    throw ExtraChat.a(class_1515);
                }
            }
            try {
                if (bl) {
                    return FontRendererImpl2.invoke99.field408();
                }
            }
            catch (class_151 class_1516) {
                throw ExtraChat.a(class_1516);
            }
        }
        return object2;
    }

    private static /* synthetic */ void lambda$onRenderChatString$4(Matrix3x2f matrix3x2f) {
        long l = a ^ 0x58C9763D160AL;
        matrix3x2f.translate(0.0f, 0.0f);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field37(EventCancellable$2 object) {
        block45: {
            Object object2;
            Matrix3x2fStack matrix3x2fStack;
            block44: {
                int n;
                block42: {
                    String string;
                    block43: {
                        block40: {
                            block41: {
                                block38: {
                                    block39: {
                                        long l = a ^ 0x607D31C0B798L;
                                        ExtraChat module_DDD435 = object3;
                                        Object object3 = object;
                                        object = module_DDD435;
                                        matrix3x2fStack = ((EventCancellable$2)object3).field45().method_51448();
                                        string = Spammer.i();
                                        try {
                                            try {
                                                n = ((Boolean)((ExtraChat)object).field288.getValue()).booleanValue();
                                                if (string != null) break block38;
                                                if (n == 0) break block39;
                                            }
                                            catch (class_151 class_1512) {
                                                throw ExtraChat.a(class_1512);
                                            }
                                            Object object4 = object3;
                                            ((EventCancellable$2)object4).field347(((EventCancellable$2)object4).field396() + 14);
                                        }
                                        catch (class_151 class_1513) {
                                            throw ExtraChat.a(class_1513);
                                        }
                                    }
                                    n = ((Boolean)((ExtraChat)object).field610.getValue()).booleanValue();
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (string != null) break block40;
                                                    if (n == 0) break block41;
                                                }
                                                catch (class_151 class_1514) {
                                                    throw ExtraChat.a(class_1514);
                                                }
                                                n = ((Boolean)((ExtraChat)object).string39.getValue()).booleanValue();
                                                if (string != null) break block40;
                                            }
                                            catch (class_151 class_1515) {
                                                throw ExtraChat.a(class_1515);
                                            }
                                            if (n == 0) break block41;
                                        }
                                        catch (class_151 class_1516) {
                                            throw ExtraChat.a(class_1516);
                                        }
                                        n = Globals.mc.field_1755 instanceof class_408;
                                        if (string != null) break block40;
                                    }
                                    catch (class_151 class_1517) {
                                        throw ExtraChat.a(class_1517);
                                    }
                                    if (n == 0) break block41;
                                }
                                catch (class_151 class_1518) {
                                    throw ExtraChat.a(class_1518);
                                }
                                int n2 = (int)(Globals.mc.field_1729.method_1603() * (double)Globals.mc.method_22683().method_4486() / (double)Globals.mc.method_22683().method_4480());
                                int n3 = (int)(Globals.mc.field_1729.method_1604() * (double)Globals.mc.method_22683().method_4502() / (double)Globals.mc.method_22683().method_4507());
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                n = n2;
                                                                if (string != null) break block40;
                                                                if (n < ((EventCancellable$2)object3).field167()) break block41;
                                                            }
                                                            catch (class_151 class_1519) {
                                                                throw ExtraChat.a(class_1519);
                                                            }
                                                            n = n2;
                                                            if (string != null) break block40;
                                                        }
                                                        catch (class_151 class_15110) {
                                                            throw ExtraChat.a(class_15110);
                                                        }
                                                        if (n > ((EventCancellable$2)object3).field396()) break block41;
                                                    }
                                                    catch (class_151 class_15111) {
                                                        throw ExtraChat.a(class_15111);
                                                    }
                                                    n = n3;
                                                    if (string != null) break block40;
                                                }
                                                catch (class_151 class_15112) {
                                                    throw ExtraChat.a(class_15112);
                                                }
                                                if (n < ((EventCancellable$2)object3).invoke85()) break block41;
                                            }
                                            catch (class_151 class_15113) {
                                                throw ExtraChat.a(class_15113);
                                            }
                                            n = n3;
                                            if (string != null) break block40;
                                        }
                                        catch (class_151 class_15114) {
                                            throw ExtraChat.a(class_15114);
                                        }
                                        if (n > ((EventCancellable$2)object3).invoke87() + ((ExtraChat)object).field414()) break block41;
                                    }
                                    catch (class_151 class_15115) {
                                        throw ExtraChat.a(class_15115);
                                    }
                                    ((ExtraChat)object).field560 = ((EventCancellable$2)object3).field393();
                                }
                                catch (class_151 class_15116) {
                                    throw ExtraChat.a(class_15116);
                                }
                            }
                            n = ((Boolean)((ExtraChat)object).field23.getValue()).booleanValue();
                        }
                        try {
                            try {
                                if (string != null) break block42;
                                if (n != 0) break block43;
                            }
                            catch (class_151 class_15117) {
                                throw ExtraChat.a(class_15117);
                            }
                            ((EventCancellable)object3).setCancelled(3 >> 1);
                            return;
                        }
                        catch (class_151 class_15118) {
                            throw ExtraChat.a(class_15118);
                        }
                    }
                    try {
                        object2 = object;
                        if (string != null) break block44;
                        n = ((Rusherhack$169)((Object)((ExtraChat)object2).field376.getValue())).equals((Object)Rusherhack$169.OFF);
                    }
                    catch (class_151 class_15119) {
                        throw ExtraChat.a(class_15119);
                    }
                }
                if (n != 0) break block45;
                object2 = object;
            }
            ((ExtraChat)object2).field188(((EventCancellable$2)object3).field393(), (Matrix3x2f)((class_303.class_7590)((Matrix3x2f)matrix3x2fStack)));
        }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xEE7;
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
                throw new RuntimeException("org/rusherhack/client/impl/ExtraChat", exception);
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
            ExtraChat.c[n2] = ExtraChat.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ExtraChat.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ExtraChat" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4A66;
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
                throw new RuntimeException("org/rusherhack/client/impl/ExtraChat", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ExtraChat.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ExtraChat.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ExtraChat" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long e(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x15BD;
        if (k[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = j[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])ExtraChat.l.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    ExtraChat.l.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ExtraChat", exception);
            }
            long l4 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[2] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            ExtraChat.k[n2] = l4;
        }
        return k[n2];
    }

    private static long e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = ExtraChat.e(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ExtraChat" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (ExtraChat.n[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 54;
            case 1 -> 44;
            case 2 -> 13;
            case 3 -> 20;
            case 4 -> 36;
            case 5 -> 17;
            case 6 -> 32;
            case 7 -> 3;
            case 8 -> 56;
            case 9 -> 61;
            case 10 -> 12;
            case 11 -> 40;
            case 12 -> 11;
            case 13 -> 22;
            case 14 -> 38;
            case 15 -> 34;
            case 16 -> 49;
            case 17 -> 52;
            case 18 -> 53;
            case 19 -> 18;
            case 20 -> 2;
            case 21 -> 15;
            case 22 -> 25;
            case 23 -> 58;
            case 24 -> 51;
            case 25 -> 41;
            case 26 -> 21;
            case 27 -> 8;
            case 28 -> 48;
            case 29 -> 16;
            case 30 -> 60;
            case 31 -> 37;
            case 32 -> 46;
            case 33 -> 19;
            case 34 -> 42;
            case 35 -> 62;
            case 36 -> 31;
            case 37 -> 0;
            case 38 -> 43;
            case 39 -> 30;
            case 40 -> 1;
            case 41 -> 14;
            case 42 -> 4;
            case 43 -> 45;
            case 44 -> 55;
            case 45 -> 7;
            case 46 -> 27;
            case 47 -> 33;
            case 48 -> 50;
            case 49 -> 26;
            case 50 -> 28;
            case 51 -> 63;
            case 52 -> 35;
            case 53 -> 29;
            case 54 -> 59;
            case 55 -> 10;
            case 56 -> 39;
            case 57 -> 24;
            case 58 -> 23;
            case 59 -> 57;
            case 60 -> 6;
            case 61 -> 9;
            case 62 -> 5;
            default -> 47;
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
        ExtraChat.n[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = m;
        m[0] = "\u0018_D\t\u001fq\u0004EFU\u0005e\u0014F\rD\u0001m\u0012CW\t\u0004i\u0007A\r\u0183";
        objectArray[1] = Integer.TYPE;
        ExtraChat.n[1] = "java/lang/Integer";
        objectArray[2] = "\u0000V[\u0011\u0001(\u001cLYM\u001b<\fO\u0012\\\u001c/\n\n]Q\u001a0\u000ePUP\u001ds.JUR\u0012)\u0006KR";
        objectArray[3] = "jmv\u0003\u001a\u001cvwt_\u0000\bft?N\u0007\u001b`1bH\u001c\u001dlqv\u0003-\u0007prBH\u001c\u001dlqv";
        objectArray[4] = "v^ q\u0010xjD\"-\nlzGi<\r\u007f|\u00024:\u0016ypB q1hmX.1\u0005";
        objectArray[5] = "\u0017\\!\b]]\u001cS0G<S\u0017X4\u001d";
        objectArray[6] = "2L\u0007>i\u00022L\u0010be\r(\u0007\u0010|e\u0018/v@%7Y";
        objectArray[7] = Double.TYPE;
        ExtraChat.n[7] = "java/lang/Double";
        objectArray[8] = "pLmCGklVo\u001f]\u007f|U$\u000eYwzP~C\\soR$\u0424";
        objectArray[9] = "]31h\u0005?]3&4\t0Gx&*\t%@\tvw]";
        objectArray[10] = "?hkR,3?h|\u000e <%#|\u0010 )\"R(Mvh";
        objectArray[11] = "AKVN|HJDG\u0001\u001fE_B";
        objectArray[12] = Float.TYPE;
        ExtraChat.n[12] = "java/lang/Float";
        objectArray[13] = "\u0019/|\u0013N\"\u0012 m\\) \u0007+m\u0017\u0012";
        objectArray[14] = "\u0010c\u007fn:r\u001bln!Pq\u000f`ej";
        objectArray[15] = "r\u0016\u000fd@\\y\u0019\u001e+:Xj\u0018\u000ed\f\\}";
        objectArray[16] = "\f275w1\f2 i{>\u0016y w{+\u0011\bp**";
        objectArray[17] = "\\{IEzZ\\{^\u0019vUF0^\u0007v@AA\u000eY.";
        objectArray[18] = "Z\u0002v\r\u007f(F\u0018tQe<V\u001b?@b/P^bFy)\\\u001ev\rC(X\u0012tQ^8A\u0004xMj";
        objectArray[19] = "c|dbq\u0001c|s>}\u000ey7s }\u001b~F#|/Lnuq?o7:,)|";
        objectArray[20] = ">~\u0012i\u00183\"d\u00105\u0002'2g[$\u0006/4b\u0001i\u000b68\"\u0014$\t#\"\u007f\u001a5\u0019h2`\u001c\"\u00042\u007fE8.\u0012/?A\u001c)\u000f%#m\u00133";
        objectArray[21] = "\u0004)70{9\u0004) lw6\u001eb rw#\u0019\u0013z)!iN//\u007fe#5ut&'";
        objectArray[22] = "n,\u0013\f*\u0019l2Zo!\u0002s7\f\u00118Dg";
        objectArray[23] = "I.mT*<U4o\b0(E7$\u00194 C2~T99Ork\u0019;,U/e\b+gA)cT\u0011\u0004O$c\u0014\u001b!G(I\u001559I2o\u0014,";
        objectArray[24] = "\rFjmK:\rF}1G5\u0017\r}/G \u0010|-p\u001e";
        objectArray[25] = "q#4@\u0011Im96\u001c\u000b]}:}\r\u000fU{?'@\u0002Lw\u007f\u0014\u0002\f^\u007f= ";
        objectArray[26] = Boolean.TYPE;
        ExtraChat.n[26] = "java/lang/Boolean";
        objectArray[27] = "#A]\u0016j\u000f#AJJf\u00009\nJTf\u0015>{\u001a\n7";
        objectArray[28] = "\u001d\u0017dEYw\u0001\rf\u0019Cc\u0011\u000e-\bGk\u0017\u000bwEJr\u001bKv\u001fBn\u0001Kl\tAg\u0011\u0011pE{n\u0013\u001cf\u0019yg\u001e\u0004w\u0002Dl";
        objectArray[29] = "*u,\u000b\u0010:!z=Dm\"2}4\r";
        objectArray[30] = "By>3L$By)o@+X2)q@>_C})\u0017";
        objectArray[31] = "\\\u001c[MlgB\u0014A\u0002\u000bfS\u000fLX-`";
        objectArray[32] = ":N\u001d\u0000O\u00121A\fO#\u0011?C\u000e\u0000\u000f";
        objectArray[33] = "-\r\fXb?3\u0005\u0016\u0017\u0000#4\u0018";
        objectArray[34] = "v?\u0007\u0000P\u001cj%\u0005\\J\bz&NMM\u001b|c\u0013KV\u001dp#\u0007\u0000`\u0006v!\u0005OL:|9\u0014GL\u000e";
        objectArray[35] = "$K`f<\b$Kw:0\u0007>\u0000w$0\u00129q'|`U";
        objectArray[36] = Void.TYPE;
        ExtraChat.n[36] = "java/lang/Void";
        objectArray[37] = "?&\u0000Ba%#<\u0002\u001e{13?I\u000f\u007f95:\u0013Bz= 8I\u01d0";
        objectArray[38] = "\u0013\u0003\u0018\\%_\r\u000b\u0002\u0013CK\n\n=X\u007f";
        objectArray[39] = "x\u0001l\u0004w{x\u0001{X{tbJ{F{ae;+\u001e+%";
        objectArray[40] = "|\u001d=uQ3`\u0007?)K'p\u0004t8O/v\u0001.uJ+c\u0003t\u0272";
        objectArray[41] = "\u007f^p\u000f-QcDrS7EsG9B3MuBc\u000f\u0400";
        objectArray[42] = "\u00100n\u0018dA\u000e8tW\u0002U\t9U\u0018:";
        objectArray[43] = "f{h\u001d_\u0013xsrR\"\u0003x";
        objectArray[44] = "OI\n\u0006\fwQA\u0010Isw@]\u0019";
        objectArray[45] = "\u001b=\u0006{\u0006\u0012\u00102\u00174z\u000b\u001f2\u0011xD\u001b";
        objectArray[46] = ")<EvHm74_9\u0000m->G~\tvm\rAr\u0002q <Gr";
        objectArray[47] = "\u0019\u0010\u0018\u0017\u000b!l0\u0013\u0018\u001an\u0011(\u0000\u001f\u0013'y";
        objectArray[48] = "l=`s\u000e>p'b/\u0014*`$)>\u0010\"f!ss\u001d;jar)\u0015'pah?\u0016.`;ts,'b6b/1.p<f:\u0019";
        objectArray[49] = "x/u\u007fAld5w#[xt6<2_pr3f\u007fZtg1<\u0137";
        objectArray[50] = "P\tBv>\u0006L\u0013@*$\u0012\\\u0010\u000b; \u001aZ\u0015Qv%\u001eO\u0017\u000b*)\u001d[\u001eWv\u0155";
        objectArray[51] = "d\b\b\u0016F;x\u0012\nJ\\/h\u0011A[X'n\u0014\u001b\u0016U>bT\u001c]@:b\u0014\b\u0016w!g\u0015\u001dkQ:\u007f\u0013\u0001_";
        objectArray[52] = "3\u001c6\u0001033\u001c!]<<)W!C<).&w\u001dhj";
        objectArray[53] = "k\u001b\u0001\u001c\u001c]k\u001b\u0016@\u0010RqP\u0016^\u0010Gv!G\u0007I\u0007";
        objectArray[54] = "u#K{*Mu#\\'&Boh\\9&Wh\u0019\r`q\u0015";
        objectArray[55] = "\u0015_j\u0004z$\u000bWpK\u001b!\u000bWs\u000b5=";
        objectArray[56] = "\u001dZIM]3\u0016UX\u000207\u0016IlI\u0002*\u0012U\\I";
        objectArray[57] = "\u001cB\u0017+\u0005 \u0000X\u0015w\u001f4\u0010[^f\u0018'\u0016\u001e\u0013j\u001a8\u0012^\u0014+\u0012-\u0010U\u0000q\u001e:\u001dC^F\u00188\u001eQ\u001ea2-\u0010U\u0000q\u001e:\u001d";
        objectArray[58] = "\u0019\u0013'\u0012\u0006Z\u0004\u0006\u007f\u001aEZ\u0014\u0017\u007f1]]\u0015\u0017#\u0016Lr\u001e\u00136\u0016";
        objectArray[59] = "v\u0012{\u000e.`v\u0012lR\"olYlL\"zk(>\u0010r8";
        objectArray[60] = "\u0015S6*\n\u0007\u001aFn\u001ev ";
        objectArray[61] = "K]}\u0004(DDH%\rr^Q\u0012C\u0011rZsYz\u0010cYU\u0018I\u0010oFEYy";
        objectArray[62] = "e\u0018[/-dj\r\u0003&w~\u007fWe:wz]\u001c\\;fy{";
        objectArray[63] = "{`\u0017ADh{`\u0000\u001dHga+\u0000\u0003HrfZR_\u001801f\u000f\u000eZrJ4S^\u001b";
        objectArray[64] = "Lo)O@\u0007Pu+\u0013Z\u0013@v`\u0002^\u001bFs:OS\u0002J3;\u0015[\u001eP3\u0019\u0004P'Wt\"\u0012";
        objectArray[65] = "no~=\u000f:ru|a\u0015.bv7p\u0011&dsm=\u001c?h3\u007fv\u001c;to|=\u0010 ehuvS\u0002nyl\u007f\u0018";
        objectArray[66] = "\u001c(\bfn@\u00002\n:tT\u00101A+sG\u0016t\u0003'{R\u001a4\bfUy\u001c=\b-n";
        objectArray[67] = "[\f{\"+tT\u0019#+qnACE7qjc\b~3jtB\b)\u0001j~H%l-avT\u001f~";
        objectArray[68] = ")$\u00165JS&1N<\u0010I3k( \u0010M\u0011 \u0013$\u000bS0 D\u0016\u000bY:\r\u0001:\u0000Q&7";
        objectArray[69] = "w\u0019D>%:x\f\u001c7\u007f mVz+\u007f$O\u001dA/d:n\u001d";
        objectArray[70] = "(\nU|b64\u0010W x\"$\u0013\u001c1\u007f1\"V^=w$.\u0016U|Y\u000f(\u001f";
        objectArray[71] = "\u0001\b\u001d\u001f.\u0004\u001d\u0012\u001fC4\u0010\r\u0011TR0\u0018\u000b\u0014\u000e\u001f5\u001c\u001e\u0016T\u027b";
        objectArray[72] = "\fop\fT&\u000fcg\nIa\t O\u0000Mo\u0003GI";
        objectArray[73] = "\u0018zrSK[\u001d5M\\\u0015G\u0006Hp@\u0000S\u001f";
        objectArray[74] = "t$\ngzyt$\u001d;vvno\u001d%vci\u001eI}$)";
        objectArray[75] = "\u001e]\t\u000fv2\u0002G\u000bSl&\u0012D@Bh.\u0014A\u001a\u000fe7\u0018\u0001\u000fBg\"\u0002\\\u0001Swi\u0001N\rJa3_f#H|.\u001fl\u0002Ha)\u0005M\u0001Tj#\"V\u001dUa*2G\u000fUT&\u0012D\u000bU";
        objectArray[76] = "wS_BT\u0017wSH\u001eX\u0018m\u0018H\u0000X\rji\u001e_\rF=UG\rJ\rF\u0003\u0019X\u000f";
        objectArray[77] = "a\u0010\u0015&;S}\n\u0017z!Gm\t\\k%Ok\f\u0006&(VgL\u0017~,Hz\u0011\\f,Ry\r\u0000cgcx\u0007\u001c|\u0019Gm\t\u0017|";
        objectArray[78] = "o;@M\u0003Lo;W\u0011\u000fCupW\u000f\u000fVr\u0001\u0006VW\u0013";
        objectArray[79] = "\u0013RuW?4\u000fHw\u000b% \u001fK<\u001a!(\u0019NfW$,\fL<\u000b(/\u0018E`W\u013c";
        objectArray[80] = "j/{A\u0000\rj/l\u001d\f\u0002pdl\u0003\f\u0017w\u0015<]Z";
        objectArray[81] = "gA\u0001j\u0012!yI\u001b%_;cC\u0002yN1cTYjH;`I\u0014%} bM\u001eh~;bL\u0012jR";
        objectArray[82] = "\u0007\u001bci%V\u001b\u0001a5?B\u000b\u0002*$;J\r\u0007pi6S\u0001Gb\"6W\u001d\u001bai:L\f\u001ch\"yw\u0007\u000ec+2B\n\u0005a\n8G\u001d\u0005a";
        objectArray[83] = "Ognqp\u0005Ogy-|\nU,y3|\u001fR]/k%]";
        objectArray[84] = "R\u0011\u0002o6kR\u0011\u00153:dHZ\u0015-:qO+Csi6";
        objectArray[85] = "1H&&\u0004\u00131H1z\b\u001c+\u00031d\b\t,rd<Y";
        objectArray[86] = "uJ1EkwuJ&\u0019gxo\u0001&\u0007gmhp}]>+";
        objectArray[87] = ")fFX,\r5|D\u00046\u0019%\u007f\u000f\u00152\u0011#zUX?\b/:S\u00130\u001c#f\u000f\u00101\u00162:h01\u00162FD\u0018:\u001d4qS";
        objectArray[88] = "c\u000f|\u000b\u0005z\u007f\u0015~W\u001fno\u00165F\u001bfi\u0013o\u000b\u001eb|\u00115@\u0001jb\th\u000b\u0010na\u00185W\u0012ah\u0018i\u000b\u0306";
        objectArray[89] = "NS\u0000QIoRI\u0002\rS{BJI\u001cThD\u000f\u0012\u000bRvR\u000f$\u0010WuSt\u0013\u0016Wi";
        objectArray[90] = "F^";
        objectArray[91] = "z,q,Hfz,fpDi`gfnD|g\u001627\u0016=";
        objectArray[92] = "\u0006\\6\u001f\u001d;\u0006\\!C\u00114\u001c\u0017!]\u0011!\u001bfq\u0002B";
        objectArray[93] = "?D\u0015\u0001Tt?D\u0002]X{%\u000f\u0002CXn\"~R\u001c\u000192M\u0000\\JB`\u0013S\u001c\n";
        objectArray[94] = "d\u001a\u0013Lznx\u0000\u0011\u0010`zh\u0003Z\u0001drn\u0006\u0000L\u021f";
        objectArray[95] = "c%\u001a{\u0015\"}-\u00004]\"g'\u0018sT9'\u0007\u0003tH\"d!\u001e";
        objectArray[96] = "Ig4\u0007u\u000bIg#[y\u0004S,#Ey\u0011T]v\u001a,";
        objectArray[97] = "\u000bJ(&\u0018A\"s4<\u001a\u001d8g$?Q\f?t\"z\f\n$r.:\u0018A\u0003c3 \u0016\u00017=";
        objectArray[98] = "x\u0003|\u000eTnd\u0019~RNzt\u001a5CJrr\u001fo\u000eGk~_}EGob\u0003~\u000eKts\u0004wE\bVx\u0015nLCXv\u0005~GIin";
        objectArray[99] = ">5\"\u0000`Q =8O(Q:7 \b!Jz\u0016;\u000e\"A5:\u0007\u0014>T8=1\u0013";
        objectArray[100] = "\t\u0010K]dF\u0017\u0018Q\u0012\u0005Q\t\u0014^H9";
        objectArray[101] = "Ude*j0|]y0hlfIi3#}aZov~{z\\c6j0]M~,dpi\u0013";
        objectArray[102] = "\u00137D_{\u0018\u000e\"\u001c}:\u0015\u0016$";
        objectArray[103] = "A\u0013j@#OJ\u001c{\u000fKOD\u0013h";
        objectArray[104] = "%g8]\"B9}:\u00018V)~q\u0010?E/;>\u001d9Z+a6\u001c>\u0019\u000ft,\u001a>P";
        objectArray[105] = "q*7\u007f_Lm05#EX}3~2AP{6$\u007fLIwv#4YMw67\u007foPp<\u00034YMw67";
        objectArray[106] = "\u0006$\u000b~tN\u001a>\t\"nZ\n=B3jR\f8\u0018~oV\u0019:B\u04a8";
        objectArray[107] = "S\u0018Q=\u0003 S\u0018Fa\u000f/ISF\u007f\u000f:N\"\u0013 V";
        objectArray[108] = "}jxzy\u000eapz&c\u001aqs17g\u0012wvkzj\u000b{6j b\u0017a6\\<j\u000fGlv8x";
        objectArray[109] = "j\u0004\t;\u001eqv\u001e\u000bg\u0004ef\u001d@v\u0000m`\u0018\u001a;\u0005iu\u001a@p\u001aak\u0002\u001d;\u000beh\u0013@g\tja\u0013\u001c;\u056b";
        objectArray[110] = "OD\u0002#\tVOD\u0015\u007f\u0005YU\u000f\u0015a\u0005LR~G=P\u000e";
        objectArray[111] = "f\u0014G\u0003;2f\u0014P_7=|_PA7({.\u0000\u001cd";
        objectArray[112] = "1\u000fO\u0018,x-\u0015MD6l=\u0016\u0006U1\u007f;SM@;c*S\\O.hp8^S0y\u001d\u001cFU;a2\u001cJZ;";
        objectArray[113] = "S,~\u0013k\u0006S,iOg\tIgiQg\u001cN\u0016>\u000e1";
        objectArray[114] = "\u000e(OZ6\f\f6\u00069=\u0017\u00133PG$Q\u0007\t\\\u0015?\b";
        objectArray[115] = "NR2I3{PZ(\u0006PoT\u0017\u0001Fi|]";
        objectArray[116] = ")\u001d{3Az\"\u0012j|<o0\bh?";
        objectArray[117] = Long.TYPE;
        ExtraChat.n[117] = "java/lang/Long";
        objectArray[118] = "-\u000fd4&\"1\u0015fh<6!\u0016-y8>'\u0013w4\u024f";
        objectArray[119] = "Z\u0011K3;LD\u0019Q|vV^\u0013H g\\^\u0004\u0013\u0006|TU%S;a";
        objectArray[120] = "?\u0016\u000b:Z}#\f\tf@i3\u000fByAp9\nBYAp9\n$qDx5\u0016";
        objectArray[121] = "cL;rAU\u007fV9.[AoUr?\\Ri\u00109*VNx\u0010(%CE\"{*9]T";
        objectArray[122] = "\u0000j81IB\u001cp:mSV\fsq|TE\n6:i^Y\u001b6,kZP\n6\fkZP\n";
        objectArray[123] = "-\u0001cp?q3\ty?rk)\u0003`cca)\u0014;Tia$\u0015a~cW\"\u0012cxra";
        objectArray[124] = "\u0018I\u0001L\n~\u0004S\u0003\u0010\u0010j\u0014PH\u0001\u0014b\u0012U\u0012L\u012c";
        objectArray[125] = "\u001e\u0017\u00194f.\u0002\r\u001bh|:\u0012\u000ePyx2\u0014\u000b\n4u+\u0018K\u001blq5\u0005\u0016Pyx2\u0014\u000b\n4w3\u0010\u0011P_b>\u001f\u0011?~p\u0018\u0019\u0004\n";
        objectArray[126] = ":o\tWbE&u\u000b\u000bxQ6v@\u001a\u007fB03\f\u0010~T{v\u000b\u0000>y\u001ex\u0017";
        objectArray[127] = "A\rhl2C]\u0017j0(WM\u0014!!,_K\u0011{l!FGQj4%XZ\f!0%XJ\u001a}l\u0005@K\u0011{\u0010%XJ\u001a}\u0011#DK\u001aa";
        objectArray[128] = "8U@\u00055Y8UWY9V\"\u001eWG9C%o\u0006\u0012n\u0000";
        objectArray[129] = "\u0017tq\u001aaa\t|kU<`\u000fpf\u0016aG\tgb\u001a\"";
        objectArray[130] = "0%gA\u0019'9+d\bZ*?+p\nG,}:c\u001f\u0011$:$oA&-=.o\u001d$!#/f\u0006\u001a-";
        objectArray[131] = "\u00150{>c\u000e\u000b8aq?\u001e\u00184uq\u001d\u001a\u000b%h-#";
        objectArray[132] = "\u0017pb\u001f\u001eF\txxPBV\u001atlP}R\tr|\u001bB";
        objectArray[133] = "{A>nU\u0001eI$!\t\u0011vE0!6\u0015eC ]\u001e\u0007dL<";
        objectArray[134] = "iEv2\u00027iEan\u000e8s\u000eap\u000e-t\u007f3,Xg>";
        objectArray[135] = "?\u0014#'LE4P#x'\u04d0ML!-U\u000b,M{.J5.I)1\u0019T/\u0013*.'";
        objectArray[136] = "Cq3\u0011@\"\u001751\u0013QZ\u03a4MgEH5A}b\u0016G$y";
        objectArray[137] = "96q=g\u0018<+'\u0005\u0540wyzm\u007f3N;s!l";
        objectArray[138] = "r%;\u0015TPn&?F4Vm!M\u0013LMi\u0014`\u0013SRm1\u0004\u0016\u000fN`%:JS\u0017>]v\u000f\u000bO` j\f\u000f\u001c\u0000";
        objectArray[139] = "BC3\u001aLSC\u00190\u0005r_GI&7\u0013NA%>\u000e\u001c@\u001fD?T\u001f_!Df\u000b\u0012J\u001f\u0018:RL2";
        objectArray[140] = "D_\u0001GmX]XCS\u0010VFV[DyZ\u007fX[T}<@\n\\Ih\u0002\u001cV\u0005\u0017\u0010";
        objectArray[141] = "!\u0006\u0012._\u0016zS\u0011sUkuYV3\u001fk!\u0006\u0012._\u0016zS\u0011sUk";
        objectArray[142] = "\u0017\u001d\u0002\u0005\u0018tK\u0014QE`\u007f\u001e\r]]\fMNN\r\u0001`}\u001f\u001c\u0002Z\u001ab\u000e\u000b]:P\u007fH\b\u0004W\\eK@=\n\u0005!\nHP\u0006\u001f\"BqES\u001b~\u0018\u001fAE\u001dgs";
        objectArray[143] = "\",\u0012\u001fIV,j\u001fF3O|3~O\r@m7\u0000\u001aO\u0012}UGHYZ\u007f+\u0012\n\u000bJ\u001dl@\u001cCHc9\u0002NS*";
        objectArray[144] = "?\u0002\t\b3\">X\n\u0017\r8!\u000e\u001c\u0006w\":\u000bgC3),\u0006\u0019\u0016q{<d\u0004\u001cc1b\u0005\u0005F`.\\";
        objectArray[145] = "v-ES)\u0012}/]Kz*\u0096@\u001cG4Uv/^E+Mw";
        objectArray[146] = "zau\u0004;d\u007f|#<\u0405\u000b!#yCoow`*C";
        objectArray[147] = "J\u0013-LNn\u000e\twZ$\u00169!J\u001eX6\u0018\u0005uZBl\u000e";
        objectArray[148] = "ogO\u00143}:`PY#\u0016:`A\u007f&\u007f:`=\u001e1s7r\u0001Mc((<=";
        objectArray[149] = ",+h\fP_hz,ZS;szi\u0000\u000eWA+(XV;/)\u007f\u0010\u000bEzk-\u0000i";
        objectArray[150] = "r)Zs_8t)\u0002lFI')@ID 4\u000f[g\\..)Z~$pq*A\u007f\u00149'+Mk$";
        objectArray[151] = "\u0005`ZzP{\u0000}\fB\u015d\u0014^\"V=\u0004p\ba\u0005=";
        objectArray[152] = "\u0017F5\u0004ye\u0015EaUt\nK\u0012v\u000e|fyF2_$:.\u001adPuwJ\u0003c\u0012a\n\u0017F5\u0004ye\u0015EaUt\n";
        objectArray[153] = "\u0013\u007f\u000f5^c\nxM!#y\u001fuL6divp\n8C\u007fH,Va\u001d\u0007\u0013\u007f\u000f5^c\nxM!#";
        objectArray[154] = "GGUm1;\u000eD\n58T\u001b\u0012\u0010d$8)FT4~n~FUj>)N\u000f\u0003k2=~FT=*&\u0011\u000fWbr/~";
        objectArray[155] = "\u0010Ie\u0001\r\u0007\u001cTqPv\u0015\u0012Z_\u000f\u001f\u0006$Mn\b\u0012\u001e\u0015On7\u0011\u0001\u007f\u001f*\u0005\u0006\u0018\u0001JhW\u0016z";
        objectArray[156] = "Lo>\u001fu\u001aM5=\u0000K\u001fBo?\u0011+{\u00167:\u001d)\u0005Cuh\rK";
        objectArray[157] = "b\u001e @zD6Z\"Bk<\u03c1\"!@zL:\\t\u0002(\\XZq\u0005tW6^g\u0003m<";
        objectArray[158] = "y\\\u0010C\u0017\u0001|AF{\u0576n|C\u0005\u0015L\u000b&\\\u000f\u0003N";
        objectArray[159] = "\n.<>\"RR<l`RW\u0007;g:>eSw?cR\u000fP\u007fxc>M\u0007=d]k\f\u00007e#>NR'\u0007";
        objectArray[160] = "\u0003At)gy\u0011\u0015s&\u00019\u0000JO!h8\u0019G!%~>\u0000,";
        objectArray[161] = "l\u0015\u001dDtbi\u0019\u0005CMn?X\u0005F!\\n\u001eY\u001eq\u000bmI_\u00105t(V\u0017\u001bM";
        objectArray[162] = "\u000ed\u0012q\u0013c\u000eqBy\f\u0003KgG'\t{^gC'\u0019r7$\u0010+\u0002aIqRy\u0012\u0003\u0007x\u00158Kn\u000bb\u0016pr:\tw^#\foK%NA";
        objectArray[163] = "p\u000f|\u001c\u0016\u00012\u00060\u000f\u007f@qC\u000e]\u0004R<Yq]\u0002\u00027?5\u001d\u0015\bj@5\u001bE\u0003\f\u0004u\fO^s\u0004s\\D8";
        objectArray[164] = "\u0006\u001ak_)\u000f\u000e@2O[\u001bR\u0002~M!\u001d?@aM \u0013QH;\u00140a";
        objectArray[165] = "(\u0016'\u001eG\u0016}X2\u001ew\u001e!\u0014!tL\u0003&T;\u000bL\u0005v_]";
        objectArray[166] = "B[x@|\n\u000bX'\u0018ue\u001e\u000e=Ii\t,Y~\u0017?[{Zx\u0016d\u0007\u0014X{B5\n{Zy\u0010g\u0017\u0014\u0013zO?\u001e{";
        objectArray[167] = "ue\u0015;>\u00011\u007fO-TY2u\u00132=ZH L>$\\6u\u000el4>";
        objectArray[168] = "G1Jk\n7\u0003+NhCT\u001b \u000fqT8)rN!\nm~t\u000fa\u0003m\u0011'\t{\b2~5\u001ajW?\u00101\flNT";
        objectArray[169] = "\u00059Ld\u0003-\u000b\u007fA=y4[& =\u001cjCyM1\u0006i\u000b@\u0010hB(\u0003-\u001crA`:pE6\u0000hW|_5HQ";
        objectArray[170] = "NpoM\\q\u000fv7N\u000e\u001c\u0010wLB\u001fa\u000bBq^\nu\u0012\u00194N\r{NwuC\u001d \u0007\u0019";
        objectArray[171] = "$Q\u0011Mw\u001eq\u001f\u0004MG\u0010)X-J7\f@BPD'\b~\u001e\f\u001dyp";
        objectArray[172] = "D,\\Ss9\u0014u\u000bE+I\u0304NTX| C>\u0004\u0001+6\u001b";
        objectArray[173] = "4M:s\t\u0019p_:e\u0013psV9t\u00067c?mlP\t4RavSA\r\u0006/n\u0011\u0012dB=n\u0007\b\r";
        objectArray[174] = ";T\u000b\u000e4ji\t\rW6\u000fg\u0004M\u000b*cUW\bZq6\u0002P\u000f\u0001=m|\u0005MS-\u000f;W[\u001b/qn\u0015\t\u000bM6<\u0003A\t3c~QQk5fy\rZ\u00051p\u007f\u00141";
        objectArray[175] = "Z<p+H=_!&\u0013\u0480R\u0001~|l\u001c6W=/l";
        objectArray[176] = "O\u001f\u0001\\`8HJQZ}\\\u001c\\\fAo\\O\u001f\u001f\u00149-\u0017B\u000fL|\\";
        objectArray[177] = "aKlhwR5\u000fnjf*\u0458wmhwZ9\t8*%J[";
        objectArray[178] = "6@e\u001c~V4C1Ms9j\u0014&\u0016{UX@bG,\u0003\u000f\u001c4HrDk\u00053\nf96@e\u001c~V4C1Ms9";
        objectArray[179] = "e\u0019_9\u0000emC\u0006)rd1\u00066\u007fH3#DZ=\u001fq?z";
        objectArray[180] = "*<c!;\u0004u*89ee\u0465D?m2\u0015q:j/`\u0005\u0013";
        objectArray[181] = "^M=O\u0003j\rB;[\t\u0007\nH=U\u001dPY\u0017`\u0001J\u0007^H2[\u000fkTG<\fA";
        objectArray[182] = "K\u0010\\$b5\n\u0017\n=\u0010\"V\u0002\t#\u00101[\u0014\u00042~5M\u0012\u001dY";
        objectArray[183] = "\rJ\u0003=b\u001bHUK6\u001a\u0001_[Ykv3\u000e\u001e\u00061!d\t\\S<|\u001b\tZ\u00037\u001a";
        objectArray[184] = "$OtF:oqQk\u001eKm/[rH\u001c:p\u0007.$u26S/Mp>.T";
        objectArray[185] = "<\u0017\r\u001e7;x\u001cK\\l\u0006`\u0001IEajRV\b\u001e>=\u0005UV\u001c{9l\u0007\fTcg\u0005\u000fSKt8d\u000e\tHk\u0006<R_Udxi\u0010\rE\u0006?;\u0006EGxjyTU%?8o\u001cW[jz=\f5]o}a\u0007[Yy{xl";
        objectArray[186] = "\u001dSCf\u0011:Y\u0002\u00070\u0012^B\u0002BjO2pS\u00032\u0012^\u001eQTzJ K\u0013\u0006j(";
        objectArray[187] = " K\u0019\u0018HNkUG@M4uIU5M]bDH\u0011L4#_\u0011A\u0006\tgTW\u0003]4";
        objectArray[188] = "28yl\u0014\u001a;=j-\u0016+j'K;\u001cDo1{\\\u0012\u0010h<obNL1b\u0017";
        objectArray[189] = ";a2\fq\\r73\u0000elg5 \u0011k\u0000UdgM3W\u0002adHe\u001em(g\u0017=\u0017\u0002";
        objectArray[190] = "5WT\u0006\u000bq>\rR\n:d3\u001aK\u000fVVgY\u0017S:a7]H\u0018Z9%\r\u0016h";
        objectArray[191] = "LzA{+*Ig\u0017C\u00daE\u00178M<\u007f!A{\u001e<";
        objectArray[192] = "\u0017\u00173mtJ\u0016M0rJP\f\u0015<cJH\u0012\u001f/!+IH\u001c0\u001f5Q\b\f?z*\u0010\u0006N]";
        objectArray[193] = "g]TMf%1\t\u000fFnY<Ht\u0011}\u0015:LQ|mb>SOB1>g\r7";
        objectArray[194] = "N#-8\u007fcD;'y\u001c6S!\u0013-z5S'H#z7Lc)\" 4S]";
        objectArray[195] = "am^j\u001c\u0014dp\bR\u0391{gq\u000f\"J\u00021.\u0001>";
        objectArray[196] = "\tB\bw2hO\u0016\u0016xfV[\u0005\u001fw#;0\u001c\u0014p-hQ\u001dNs2V\tB\bw2hO\u0016\u0016xfV";
        objectArray[197] = "Dp\u000b98b\u00056\u0002{Tx\u001c,\u000e)\u0013huqM.$d\u000b$\u000f|4\u0006Dp\u000b98b\u00056\u0002{T";
        objectArray[198] = "*\u0018\f4N\u0004 \u0000\u0002'+U}\u001a9/OG}f\\=A\nv\u0019\\;\u0011\u0001\u0010";
        objectArray[199] = "{\u001bQ\t `!\u0004[\u001f\"\u0005-\u0015Vg'>!\u0018RY{bxF*";
        objectArray[200] = "\u0002p[?,ZKs\u0004g%5^%\u001e69Ylr]hc\u0005;q\r,7EX&\u00016`G;q[i4WTsX=eZ;qXj?\u0004F*\rib\u000e;";
        objectArray[201] = "^\u007f\u0013r\u001e?[s\u000bu'3\r2\u000bpK\u0001\\tV*\u0019V_#Q&_)\u001a<\u0019-'";
        objectArray[202] = "=%\u0015p^2du\u0016.J[\u0437LE}H:dp\u0010(\u0006&lL";
        objectArray[203] = "\u0003p9\tp4\u0002*:\u0016N.\u001d|,\u000744\u0006yWBp?\u0010t)\u00172m\u0000\u0016nE$%\u0002h;\u0007v5`u1\u0015<k\u0001tk\u0016#U";
        objectArray[204] = "\\#z\u000btX\t=eS\u0005ZW7|\u0005R\r\bj'i?\u000e\u0007d)QkUP3t";
        objectArray[205] = "Q\u000ekA\u0017QS\r?\u0010\u001a>\rZ(K\u0012R?\fl\u001aN\u000ehR:\u0015\u001bC\fK=W\u000f>Q\u000ekA\u0017QS\r?\u0010\u001a>";
        objectArray[206] = ")pu{w\u001fx<\u007f9\u0016\u000f\u007f|\u007fg{=qehn\u0016^\"9j=z\u001cu{v\u0003";
        objectArray[207] = "U[[\u001d\u0012f\u0010\u0015\u0002\u0019\u000b\u0004\u0014\b\u00185\u0010b\u0004\b\u0000\u001a\u0014ho\u0004_\u001d\u0019|QX\u0003DG\u0004\u0017\f\u001f\u001a\u0012j\u0013\u001a\u0019\u0003y";
        objectArray[208] = "Yuw<lEZ)!~0}\u001820f-3\u00044/n)\u0001\u0002(%\u00076\u001b\r<tf7A\u000e#Jd3\u0013\u0011p+ei\u0010\u000eN";
        objectArray[209] = "\u007f7Y|&6+s[~7N\u045b\u000bX|&>'u\r>t.E";
        objectArray[210] = "jU[\u001c\u0012Qj@\u000b\u0014\r1<A\u001bv<{\u001a,^\u0012\u0019A1R\u000bPKQS\u0015\u001eS\u0015@,VVO\u0001\\S";
        objectArray[211] = "EeUc`_ApB\u007f'>\u0006dLv\\\u0007\u0011{\u0014 l\u0000\u001feD!\\\u0007@iX}!\u000e\u0004i\u001av\\";
        objectArray[212] = "_<zE\u001e?]&i[\u001cU-\u0003P{{l\u0019 {B\u0011n\u00033e@";
        objectArray[213] = "N)zet=K4,]\u0425R\u0015kv\" 6C(%\"";
        objectArray[214] = "76%\u0001T>?l|\u0011&(j<=z\u001f3g.>\u0014\u0017i>>L";
        objectArray[215] = "\u001d\u0012>\u0015\fOTD?\u0019\u0018\u007fAF,\b\u0016\u0013s\u0011oVLO$\u0012?\u0012\u0018\u000fGE3\bO\r$\u0012iW\u001b\u001dK\u0010j\u0003J\u0010$\u0012jT\u0010NYI?WMD$";
        objectArray[216] = "\u0014pr#F\b\u001eh|0#\u03ed.o\"2CN\u00103~k\u001d6";
        objectArray[217] = "\u0012m\u0014\t#t\u0017pB1\u0557\u001bI/\u0018Nw\u007f\u001flKN";
        objectArray[218] = "7Mn|[\u001euDw\"\"\u001bLGi|PD-F3\u007fOz";
        objectArray[219] = "RmM\u0013\u0012G\u00000KJ\u0010\"\u00004\u0010\r\u0006\"\u00139\f\u0012\u0000L\u0017/\n\u000bk";
        objectArray[220] = "]\u001f^K\u0007P\fK\u0006\u0000\fi\b\u0018Fq\u0007\u0000\u001b;]\\\u001bi^\u0016\u0003GX\u0000\fLK_\u0006i^\u0016\u0003GX\u0000\fLK_\u0006i";
        objectArray[221] = "s\u0003w\u0001p\u0001}EzX\n\u00065\u0000gh7Gt\u0005%\u0004u\u00106\u0019\u001bU0E3Dw\u0017g\u0007/z";
        objectArray[222] = "?z\u0007\r\u001bQ:gQ5\u03e1>zyUHTB;~\u0003Q";
        objectArray[223] = "trdg\"C0`dq8*#ddt<t$d~p@\u001a(;z$-\u0016282\u001d";
        objectArray[224] = "\u0007yus?CAcg>p(Dd|raRSObiFUZm\u00054{B\u000eoz4}\u0012\u0005\t>tj\u0018Xv>r:\u0013>";
        objectArray[225] = "\u000e,F>C\u001e\u000b1\u0010\u0006\u01a4q^:JiFA[iEx~\u001fM3Jx\u0000\f\u000b\"R\u0006\u0006\u0018I4Ch\u0002\u000eO-(";
        objectArray[226] = "4.$Y2ua0;\u0001Cw?:\"W\u0014 amz;'uah>U{|2(";
        objectArray[227] = "C\u000b\u0005j\u0017,\u0014I]\u007f\u001fS\u0501wXi\b!D\u0016Y3\u000b>z";
        objectArray[228] = "\u0001=n\u0001c)\u0004 89\"FZ\u007fbF7\"\f<1F";
        objectArray[229] = "\u001d\\s(\u0011mDSoroiLL~/\u0003[\u0018\r%xS\f\u001c\n&7Q`^]d+o5\u001fZn*\u0011`]\b~H";
        objectArray[230] = "WJL-,`V\u0010O2\u0012lMQK;i@[JE%\u007fJ]WO_qgZ^\u001c>p=YA\">)bTT\u001cbu;\n,";
        objectArray[231] = "$s\u001a\u001e{F!nL&\u0221)\u007f1\u0016Y/M)rEY";
        objectArray[232] = "\u0000Oj6%\n\u0005R<\u000e\u038be[\rfqq\u0001\rN5q";
        objectArray[233] = "'7{]J\"fqr\u001f&'ps]IB;{\u000f:\u001eL6tqo\\\u001e&\u0016";
        objectArray[234] = ":@4,.8?]b\u0014\u029eWa\u00028kz37Akk";
        objectArray[235] = ".9\u0004RKd2z\u0018V{{>d\u001dN\u0016@=\u0001\u0005Q\u001696~\u0006\u000fC:S`AS\u001bym<\u001d\nE\u0001";
        objectArray[236] = "l\u0004Bm\u001a\u0006'\u001a\u001c5\u001f|9\u0006\u000eJ\u0002\u0001-\u0006#\u000f\\B<\u001b\u0010q\t\u0000n\u000br";
        objectArray[237] = "\u0003R\u001d\u0000\t^BUK\u0019{I\u001dK]\u0014\u001aD\u0001-\u001a\u0006\u0011\u0012\u001cR\u001a\u0000A\u0019zL\u001a\u001e\u001bZD\u0010FGE\"";
        objectArray[238] = "I\t\u001d$q*L\u0014K\u001c\u0195E\u0019H\u001d'&5N\u001fKq";
        objectArray[239] = "\u0014[&Iz\u0002\u0013Of\u0003~3rj\u001fdL3\u0014[&Iz\u0002\u0013Of\u0003~";
        objectArray[240] = "1)>\u0019\u001aIb)l\u000b\u0002)q&'\u001f\u0001UpKf\u0002\u001a[szc\u0013\u000bTpK";
        objectArray[241] = "pP?\u0001\"xuMi9\u01bd\u0017+\u00123Fvs}Q`F";
        objectArray[242] = "J^\u007fk\u0011\u001cOC)S\u0125sJ^\u007fk\u0011\u001cOC)";
        objectArray[243] = "YimrWR\\t;J\u0437=\t(mq\u0000M^\u007f;'";
        objectArray[244] = "v\tlX-`sZcI\u0015;}\u0006v`%a'c7\t\u007f x\u001dbK-0\u001a";
        objectArray[245] = "}\u0012\u001a\u000en_9C^Xm;\"C\u001b\u00020W\u0010\u0012[Ro;~\u0010\r\u00125E+R_\u0002W";
        objectArray[246] = "@\u001e/\bPk\u0004\u0015iJ\u000bV\u001c\bkS\u0006:.X.\u000f]fy_)A\u001b?\u001e\u001d'S\u001a6y";
        objectArray[247] = "ZU\u0011.\u0019\u0007_Y\t) \u000b\t\u0018\t,L9X^Tw\u001en[\tSzX\u0011\u001e\u0016\u001bq ";
        objectArray[248] = "s# xWu79${\u001e\u0016/2eb\tz\u001d`$2V'Jf'h\u001et43e:\u000e\u0016sasr\fh&#!bn/t5i`\u0010z6gy\u0002W( /{|\u0002jr?\u0019;P|:=gn\u0012.*_ak\u0015r!1e}\u0013kJ";
        objectArray[249] = "<\u007fk!\rz9b=\u0019\u0428\u0015r{:{Phnx>(";
        objectArray[250] = "ys09/:|nf\u0001\u0416U\u007f7%8w>#m<hs";
        objectArray[251] = "\u00110\u001bQ6\tK1\u001c\u000f&p\u0004\f@Y$\u0002\u0016mA\u0003'\u001d(oEQ8NIn\u001fR'p";
        objectArray[252] = "@ZM`M\t\u000bZ\u001ad\\d\u0016PWQE\u0002\u0005}F~M\u0004\u0005=\u0016%\u001a\u001bGQTrX\u0007y";
        objectArray[253] = "\u0016k\u0005eB\u001f\u001f/\u0005'Ib@:\u0019Bj(/n[rU\u0000Q;\u0019 Eb\u0016i\u000fhG\u001cC+]x%[\u0011=\u0015z[\u000eSo\u0005\u0018";
        objectArray[254] = "\u001cH\u0013N\u0011^FW\u0019X\u0013;^F\u0014 \u0016\u0000FK\u0010\u001eJ\\\u001f\u0015hX\u001e@A@\u0006\\\bFX+";
        objectArray[255] = "3C|\u0013[Dj\u0013\u007fMO-\u0501*/OX]kTz\r\nM\t";
        objectArray[256] = "0\u0015\n\u0010i\"5\b\\(\u0081M5\n\rS&#=PTC";
        objectArray[257] = "5\u0010M\u0007\u001f5?\bC\u0014zbc\u0002}\b\u0010Pb\u0012Z\u0014\u001cdtn\u001f\u0004\u001bp6QH\u0011Kofn^\u001c\u0001od\u0000Z\n\u0007v\u000f";
        objectArray[258] = "\t*X/=ZKx\u001ato*K(\u001e^bLL(\u0004i\u0005\u0013\t+\u001fh5Z_*\u0013|\u0005RY>\u0006~kVO8\u001f\u0015";
        objectArray[259] = "In!+Y!\u001a<z4\u0017\u001d+_\tI\u001cv\u0016g;uO$Mxu";
        objectArray[260] = "\u001b_,;*\u0015PZ7x/tD\u000e!#0\u0018vZc{kt\u001cYe<i\u0018^\u000e' W";
        objectArray[261] = "?rZI\f{tr\rM\u001d\u0016ix@m\u001flgsSi\u0002zzu<U\u0005xt+]T_{k\u0015\u0001\f[i8yC[\u0019u\u0006";
        objectArray[262] = "\u001f\u0014tuv\r\u0003\u0017p&\u0016\u001f\u0000\u0010\u0015~r\r\u00006\u0004]\u0016IS\u0006;uh\u001c\u0011T+\u0017";
        objectArray[263] = "p3}HO\u0011(h,\u0007\rt&oorV\u001b&oi6\bE3r,RI\u0004.fp6";
        objectArray[264] = "\u0004u7d\u0010)M#6h\u0004\u0019X!%y\nujvf'S =ua \u0004kR<b\u007f\\b=";
        objectArray[265] = "\u000fRnu\u000fUT\u0007m(\u0005(Y\u0005.\u0014\u0005S\\X4k\u0005U\fSR";
        objectArray[266] = "\u001604i\u0006\u0010I&oqXq\u010fH=q\u0007\u001e\u0017x8\"\b\u000f/";
        objectArray[267] = "&z(\u0002+{p9{\u0002Bx'\u000f*\u0014$p,Ds\u00012/x+ \u0007($'D-C `( {\u0000s`A";
        objectArray[268] = "v\u001eIdx\u000fs\u0003\u001f\\\u0506`-\\E#,\u0004{\u001f\u0016#";
        objectArray[269] = "\b!q6\u001aEJ>tiLzT6jn\u0017\u0016ff,1J@1bm6KK\f&fp\t\u00101bpkI\u0006@*sh\u001f\u00011b(d\u0000\u0018O7j6\u0010z\be|~\u0012\u0004]'.npC\u000f1fl\u000e\u0016Mcv\u000e\b\u0013J?}`\f\u0005L&\u0016";
        objectArray[270] = "[Rw\u0017^\u0017S_'OA)\f\u0003*I@~^Sv\u0012,\u0010RR}_\u0012\u0018_\u0002%@";
        objectArray[271] = "\u001c]\r;8:N\u001f\u0019-<UC\u0000\b\u00053,X\u0000\f#\u0014(D\t\u001b2$U\u001cP\r63kZ\u0004\u00139gU\u001cS\u001b&=1\u001b\u0006K  U";
        objectArray[272] = "\u0010cHV;,\u0015~\u001en\u020eCK!D\u0011o'\u001db\u0017\u0011";
        objectArray[273] = "4.}\u007f)\u0018m~~!=qe#pf-qv.ly+\u001fr8j`@";
        objectArray[274] = "\u001d1L\u001e%>\u001ckO\u0001\u001b%\u0013/F\u0005p273Flx9\u0010%\u001c\ryc\u0013:\"\u000f}1\fiC\u000e'2\u0013WA\nu-@6@Pv2~";
        objectArray[275] = "J WB\u001b5KzT]%(N\u0002^OH.b/B]%7O(K\u000eD6\u0015+T0";
        objectArray[276] = "K\u000b#fV3\u001fO!dGK\u03a17\"fV;\u0013Iw$\u0004+q";
        objectArray[277] = "I<xa\u001d\n\\fy\"y\u001fIx_>\u001c\u001d^\u0004n#B\u001cKx}6\u0010\u0016$";
        objectArray[278] = "0\u0000\u001e\\L\u000e5\u001dHd:amG\u0013\u0004\t_1\u001bJZ";
        objectArray[279] = "\u0014Vx{\u0007DO\u0003{&\r9L\u0017\t\u007fNE\\l%!UYURy}\f\u0007-";
        objectArray[280] = "~?|bI\u000e!)'z\u0017o\u0127G .@\u001f%9ul\u0012\u000fG";
        objectArray[281] = "5/\u00156/Hj9N.q)\u0277WIz&Yn)\u001c8tI\f";
        objectArray[282] = "d\ng#\u0004,d\u0017({b\"u\u0002V\"\u0019!)\b)\"\u001fq\"n7\"\u0001+aPk~Xu\u0019";
        objectArray[283] = "18qh\u00159,.pi~\u039aJ1he\u00189!,~d\u0019";
        objectArray[284] = "4EaA8m6F5\u00105\u0002c\u001d3O6U7@e\u0015b\u00024EaA8m6F5\u00105";
        objectArray[285] = "x_%(a]/\bs~\u000bVy\u001e\u0015rpL~\u0003/rw\\\u0014[4taPd\u0012'\"0\u0017\u0014\u000ev}0GdY!+f-";
        objectArray[286] = "\\\u001272h\u0013\t\f(j\u0019\u001a[\u001757u(\u000fVi`\u0019\u001d]\u0001l: \u001fG\u000f3P";
        objectArray[287] = "|\u007fUbR=#i\u000ez\f\\\u0234\u0007\tk\tgt:M`O%/\u0007";
        objectArray[288] = "'V!S&ynZ+OA\u00ebVB/A8x0\u000b#K$";
        objectArray[289] = "w,yc_\u0006s|h\"^`\"qnM\u0006\u00040q\u0012(\u0014\n}zm(\u0012Zv\u001c";
        objectArray[290] = "(=`f}Q-,qi~`|<yxK\u0001h&c\u0014<Z.<.ig\u000f-a$\u0014";
        objectArray[291] = "TZA\u001aRW\bS\u0012Z*\\]J\u001eBFn\r\nA\u001a*\u0000\tX\u0003X\u001aI_Y\u000fL*";
        objectArray[292] = "\u000b\u0016\bSni\r\u0016PLw\u0018J\u0016\u0012iuqM0\tGm\u007fW\u0016\b^\u0015!\b\u0015\u0013_%h^\u0014\u001fK\u0015`X\u0000\nI{dN\u0006\u0013\"";
        objectArray[293] = "~PoPp\u000b{M9h\u0444d.Fc\u0007uT+\u0015l\u0016M\u0007$BsV,\u0006~Alh5\r9Hj\u00061\u001b?Q\u0001";
        objectArray[294] = "O\u001f}\u0003?@\u0006I|\u000f+p\u0013Ko\u001e%\u001c!\u001a(B}HvEu\u00100N\u0017D/\u0013/pO\u001e*\u00170\u001f\u0006\u001duO9p";
        objectArray[295] = "R]A\b\u001cOS\u0007B\u0017\"T\\CK\u0013IC1\u0002\u0014@BO_A\u0017AX\u00151\u0002\u0014@BO_A\u0017AX\u00151XI\u0014P\u0010PY\u0013\u0017O.";
        objectArray[296] = "j,e6\f!2w4yND)pd)\t8>gP%\u000e82{d3r}\"|pqM*7,o!r<:fo#\u001c8,`vH";
        objectArray[297] = "W\u0018|}F\u0012\u0013\u0013:?\u001d/\u000b\u000e8&\u0010C9Yy|F\u0017nY%$\u001dQ\u0002S**J\u001fnY+9\u0016LR\f~w\nDnZz,\u0007M\u0010\u000f8~\u0017/W].6\u0015Q\u0002\u001f|&w\u001f\u000bX=\u007f\u001a\u0013\u0011[uFGJU\u001a}+KPVRD\u007fIE\u001e\u0001:*\u000b\u0017\u000ec}x\u001d_\f\u001d(:OOnZz,\u0007M\u0010\u000f8~\u0017/W].6\u0015Q\u0002\u001f|&wW\u0007\u0018 -\u0019S\u0011\u001e9F";
        objectArray[298] = "P\n\u0004V\u0018\u001aU\u0017Rn\u01f9u\u000bH\b\u0011L\u0011]\u000b[\u0011";
        objectArray[299] = "\u001bs\u001aLH{Nm\u0005\u00149y\u0010g\u001cBn.N5B.\u0000tHwGGR.\u0000o\u0019";
        objectArray[300] = "oW=qx\u0004hC};|5\fk\t\u0000:D.W>1=Pn\u001d:";
        objectArray[301] = "*^n\u001a\u0016\u000b/Rv\u001d/\u0007y\u0013v\u0018C5(U+B\u0013b+\u0002,NW\u001dn\u001ddE/";
        objectArray[302] = "-\u0004B^\n\u0011o\r[\u0000s\u0472V\u000eE^\u0001K7\u000f\u001f]\u001eu.\u0004XT\u0018\u001b*\u0012^Ms";
        objectArray[303] = "\u0012mwD\"m\u0010n#\u0015/\u0002N94N'n|ov\u0017{3+mvD0`U84\u0016 \u0002\u0012mwD\"m\u0010n#\u0015/\u0002";
        objectArray[304] = "a[`XV\u00064E\u007f\u0000'\u0004jOfVpS4\u00183:\u001dVzZ\u007f[VSa\u0019z";
        objectArray[305] = "\u0006\"d3K?\u00052e=USY*d8M>FC!h\u00173]-bk\u0016)\u0007C\"1O(C#q1\u001d:[C";
        objectArray[306] = "<\u0007i.\u0014Fn\u000bx9\u0006)\u01dakee\u0018I}U99A\u0017";
        objectArray[307] = "9:Y\u001d\u0004>kxM\u000b\u0000Q]Pg.:\u0018\\Vn#$Q:k_\u0019\u0004=9{^\u0017\u001a";
        objectArray[308] = "\u001bl\fc*7KkS\u007fh\tNu\nbb\tBi\u0003m$hC3\u0000r\u001a";
        objectArray[309] = "\u001a\u001a.G\u0002C\u001f\u0007x\u007f\u0212,AX\"\u0000VH\u0017\u001bq\u0000";
        objectArray[310] = "L\u0017k42\u001a\u0011\u001e%52f3?_\u000eU+-~#:{\u0001M\u0002~35\u0000M";
        objectArray[311] = "p\u0010=+`?;\u000ecseE%\u0012q\fx81\u0012]I&{ \u000fo7s9r\u001f\r";
        objectArray[312] = ",lz\u0011Y\u007fu<yOM\u0016\u04c3\u0005)MZft{|\u000f\bv\u0016";
        objectArray[313] = "Q\u000fIPGWL\u0019HQ,\u04e2*\u0005PX\u001d\u0005R\u0017@\tJ<";
        objectArray[314] = "\u007fAh?}wt\u001bn3Lby\fw6 P-O,aL>*\u001ag32khHwQ";
        objectArray[315] = "bMnUV\r0A\u007fBDb\u01f9!:\u0018\u0003\u0007\"DhE\u0005^ !{LB\u00060O\u007fZD\u001f[";
        objectArray[316] = "f?\n\u0011%\u001fajZ\u00178{?l\u000f\u0004+\u0001_b\u0000\u00064E>cZ\u0005+{<g\b\u001ax\u001a==\u000b\u0005FBam\u001f\u000b\"E4=\u0019\u0016F";
        objectArray[317] = "Mk\"Kn)\u00066>\u00145Y\u0018? rv4\u00193,*o?\u0019 bKne\u001a?\\";
        objectArray[318] = "9\u00011!Q6}PuwRRfP0-\u000f>T\u0001p}YR:\u0003&=\n,oAt-h";
        objectArray[319] = "Sg4uM\u000eArnv1\u0001Jo\u007frX\u0019\\\u0002fr_\u000e\u000fcg(\\\u00111";
        objectArray[320] = ".b'rQKe|y*T1{`kKEKy`q\u0010\u0014\u000f{d.~MSmgs\u0010";
        objectArray[321] = "rL'yL:oZ&x'\u00a5\t\u0004uaF3yO(}\u0019h\t";
        objectArray[322] = "}\u0013Oho\u001e9B\u000b>lz\"BNd1\u0016\u0010\u0013\u000e4hz~\u0011Xt4\u0004+S\ndV";
        objectArray[323] = "}\u0019&*fx.F5,h\u0018-\u0016.#ydDD .x`$\u001c=*>}D\u001c~-a`z@\"t?\u0018";
        objectArray[324] = "AT>Fo2\u0002_2\u00022S\u001d_\"[0?/\u000fd\u000bnkx\u000b8^n/\tC;]8(x";
        objectArray[325] = "\u0013\tcMt:X\fx\u000eq[LXnUn7~\f,\r2[\u0014\u000f*J77VXhV\t";
        objectArray[326] = "7\u0013j\u000f\"Se\u001f{\u00180<\u0441\u007f=N,@rO=\u001c\"\u00020";
        objectArray[327] = "q\u000f_8\tDt\\P)1\u001fz\u0000E\u0000\u0001E#e\u00043R\u0010z\u0005WlA\u0016te";
        objectArray[328] = "\\\u001d[Lig\u0002FWW3\u0018\n\u0010Bu8s\u0006\u0010B-hy\u0001\u000f\u0000R!{X\u001bA-";
        objectArray[329] = "dH\u000e@}B9A@A}>\"F9F\"Z?Z|\u001dw_\"]L\u001d%Q`\u001f|\u001dw_\"]L\u001d%Q`\u001f|";
        objectArray[330] = "\u0011\\;zgB\u0010Y.y\f\u001d\u000b\n3hp\u001b\rg-sv\u0016G\tx=c\u0016w";
        objectArray[331] = "\u0010E\u0007\u0014\u000e:YFXL\u0007UF\u0010B&\u0000/H\u001bQ}\u001f3G\u000f\u0000\u001c\u001eiD\u0010>";
        objectArray[332] = "\r\u0003\u0002\u000fdaYG\u0000\ru\u0019\u00d6?\u0003J6\"\u0006\u0002GAp`]?";
        objectArray[333] = "D\u0017=\u0000$\u0012\u0019\u000bw\u0017v\u007f\u0002\u0012|\u000f\u001b\u001c\u001b\u0015tWz\u001dA\u0016kic\u0016\u0006\u001fm\u0007g\u0000\u0000\u0006\u0006";
        objectArray[334] = "~j1\u0015\nH7f;\tm\u0210\u000f}\"S\u000fNra!W\\";
        objectArray[335] = "o\u0019{'4n}\t*p\ryz\u0017[ll{q\u0007n\u0016k-e\u0010~(j(p\u0013\u0015";
        objectArray[336] = "%W\u001dOJ\u0011u\u000eJY\u0012a\u046c5\u0015DE\b\"EE\u001d\u0012\u001ez";
        objectArray[337] = "k6\u0015LAV)?Y_(\u0002qz\u001dGs\u0002k\u0006\u001a\u000eV\r'c\u0006MJ\t\u0017";
        objectArray[338] = "N\u001d%(YXK\u0000s\u0010\r7\u001b\u0005w(\u0000\t\u001c_)/d^\u0016]stZYL\u0003t\u0010";
        objectArray[339] = "X]\u0010e)\u0017\u0019ZF|[\u0002MN,# \u0001\u0011DS#&Q\u001a\"M#8\u000bY\u001c\u0011\u007faU!";
        objectArray[340] = "l&!M~1l;n\u0015\u00187j\u000fu\u000fd'\u0011#+\u0014x./\u007fwM&V";
        objectArray[341] = "|\u001e*6C[>\u0017f%*\rmRXwQ\b0H'wWX;.c7@RfQc1\u0010Y\u0000";
        objectArray[342] = "\u007fon>FPzr8\u0006\u019c?$-by\u0012[rn1y";
        objectArray[343] = "$\r,iCR!\u0010zQ\u0209=\u007fO .\u0017Y)\fs.";
        objectArray[344] = "\u0018\u0006#H8jJD7^<\u0005Z[?@\u0004hXK4W\"\u0005\u0018\b+\u001ddt@U;E!\u0005\u0018\\3KgkYQ#\u0010.\u0005\u0018\\(@fi\u001b_9Q#\u0005";
        objectArray[345] = "V]xeK>V@7=-!L]-_\u0016\"A\t/ \u0016$\u0011\u0002I";
        objectArray[346] = "t|0H\u0001\\}80\n\n!\"-,u\u000b@\" ,5_\u001f'02K\n]u P";
        objectArray[347] = "G?W\r\u0017m\u00056\u001b\u001e~?\\iY\u001e\u001f2@LH\u0006~o@e\u0015\u0011\u0001oF5\u001ew\u001foXo]IC3\u00011%";
        objectArray[348] = "-GB\u001f3#~\u0015\u0019\u0000}\u001fzUZ\u0014(d\u0017\u0017\\\u0017|yh\u0017ZGw\u001fv\u0017D\u001d4!*K\u001dCL";
        objectArray[349] = "h|\u0016\u0014t\u0013=b\tL\u0005\u001aoy\u0014\u0011i(8?JF>\u007f89\t\u001a<\u001b|hML?\u007f";
        objectArray[350] = ":tF=\u007f0xvY%~_mhT)8#m\u0018G/~/f\"U{y \u0000`P9!4ndF?8_";
        objectArray[351] = "\u000fv.O\tJ\u000e,-P7P\u0010y:ALt\rl =TM\u0002b~\\U\u0017\u0001}@\\\fH\fh~\u0000P\u0011R\u0010";
        objectArray[352] = "\u0000P\u0013\u001aL\n_FH\u0002\u0012k\u0102(O\u0014\u0016\u0011\u0000K\u000b\u000e\u0012\u0012I(";
        objectArray[353] = "h\\\r\u007fgS>\u001f^\u007f\u000eLb\u001e/ab[b\u0004oa5To\u001aQ=i\r1b\b>lHf\u0006^}?H\u000f";
        objectArray[354] = "\u0004EN\u0007\u0014GP\u0001L\u0005\u0005?\u0193yO\u0007\u0014O\\\u0007\u001aEF_>";
        objectArray[355] = "Z4\u0006zT[\u0013b\u0007v@k\f`\u0014\\U\u0011\u0002k\u0007\u0007J\r\r\u007fVfKW\u000e`h";
        objectArray[356] = "HG\u0012[\u001c^MZDc\u03d81M\u0005\u0016\u0013CO\u0018GD\u0003!";
        objectArray[357] = "~\t\u0019df4)\u001a\u001a-fN,\u0000\u001f%\u000eqy\\zd` :\u001aJ-6!6\u000ez";
        objectArray[358] = "hiU\u0017\u0013%?>\u0003Ay2b\u001f[E\u001f:iT\u0002P\te=;QV\u0013nbTW\u0011\u0017nn$\u0000FA8\u0004";
        objectArray[359] = "\u001bnJt93\u0012*J62NM?VV?\"^2*0`$R0Te\"vBR";
        objectArray[360] = "+wj67\\om0 ]\u000eovd=&c-pgi;\u001c-v7b]\u0002-hm!c^q13Y";
        objectArray[361] = "'j\u001e2s\u0017\"wH\n\u04acxw|\u0012evHr/\u001dt";
        objectArray[362] = "\u001f\u0015\u001d\u007f9h\u001c\u0016\fn|\u0004L\u0018\u0000b\u0001?]\u0015\\u~?[EW\u0013";
        objectArray[363] = "A\u000fM2B$\u0014\u0011Rj3&J\u001bK<dq\u0014K\u0012P\tvD\u001f\u0016>P*R\u001cK";
        objectArray[364] = "\b753D\u001e\r*c\u000b\u01e8qSu9t\u0010\u0015\u00056jt";
        objectArray[365] = "\u0000Xq&vE\n@{g\u0015\u0007\u0019\\o3\u0015\u001c\u0016Hf`t\u001dLKy^tD\u0013Fl`(\u0018J\u0018\u0014.k\u001a\bE.$s\u0010I&";
        objectArray[366] = "\u0010\u0002k\u0013`4@[<\u00058D\u03c9`c\u0019g9\u0016\t1C/!H`";
        objectArray[367] = "F8D.\\#\u0013&[v-!M,B zv\u0013y\u001bLF~S/\u0017<M$U#";
        objectArray[368] = "%b\u0017\u0014M]6l\u0014YvN>`\u0002I!\u0019c3\\\u001avG3`YE\fX\"w\u0006";
        objectArray[369] = "BvyQP\u001e@ma\u0018L'\u001ef}HNK,11\u0017\u0015'\u0018moZ\u0017F\u00197lE)\u001e\u001dk|\u0010H]\u0016g8M)";
        objectArray[370] = " \u0012%\u0000\\+!\u001a,\u0015TAq_<\u000b\\'f~'\u0014\\\u0004{F\"\u0010JA \u0013'\rMq A)O\u000fA";
        objectArray[371] = "\u001c\u00119\u001fhC\u0019\fo'\u01b7,LP9\u001c?\\\u001b\u0007oJ";
        objectArray[372] = "f\u001b\u0016\u001fJ^a\u000fVUNo0\u0007\u00124~%_SP\u0004A\r!\u0006\u0012VQo";
        objectArray[373] = "XT7Wey\b\\1\u001ao\u0005&-\u001dhK_bVcIpb\u001e\u0006kO=h";
        objectArray[374] = "z~\"EIs&wq\u00051s\u007f\u007fy\u0016f&/.!z\b`fkdC\n{~\"x";
        objectArray[375] = "ZopR\u001e\u0015I)aJ`\u0017NyuK\u0004\u0002H}\u0013\u0000\u0005PM)~\f\u001fS\u0005\u0010#U[\u0012\r}/OXZ4~lS\u0002\u0015Jm*B\u001ak";
        objectArray[376] = "c\u0005T\u0000>\u000ff\u0018\u00028\u01d2`8GXGj\u0004n\u0004\u000bG";
        objectArray[377] = "\u0019#&qD#\u0018y%nz)\u001d#4j\u001b$\u0001Eq8@\"\u001b+2;A8AE)8\u0019\"\u0002{ud@|z";
        objectArray[378] = "C\u0013t]B\u0016A\tz\u0002(JL\u0004~\u0003Dx\u0018F!Z(LG\u0016lZIM\u001d\u0015sd";
        objectArray[379] = "\u0017T\n\u001d\u000e\u0011\u0012I\\%\u0107~VLU\u001fU\u0019VQ\u001aG";
        objectArray[380] = "D$\u0004W(DA9RoU+\u001ff\b\u0010|OI%[\u0010";
        objectArray[381] = "\u001b\u007f\u0016=D\u0002\u0018#@\u007f\u0018:Y>J`\u0001:B\"EtC[CxFk}BH?Om\u0013F^9V\u0006";
        objectArray[382] = "}4J\u0005st\"uO\u0010\u001epvL\u0019\u0007|wl L\u0019c/";
        Object[] objectArray2 = objectArray;
        objectArray[383] = "!jj+o$2\u007f8!\u0000=!j1 l\u000fr.o|?X--2'xfqqky\u0000h)-(~md3.`G";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ExtraChat.C(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                ExtraChat.m[n] = clazz = Class.forName(ExtraChat.n[n]);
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
        Field field = ExtraChat.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ExtraChat.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = ExtraChat.C(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = ExtraChat.n[n];
            int n2 = string.indexOf(8);
            Class clazz = ExtraChat.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ExtraChat.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ExtraChat.o(clazz3, string2, clazz2)) != null) {
                    ExtraChat.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ExtraChat.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ExtraChat.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ExtraChat.D(384551812126443L, 0L);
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
        Method method = ExtraChat.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ExtraChat.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = ExtraChat.C(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = ExtraChat.n[n];
                int n3 = string2.indexOf(8);
                clazz3 = ExtraChat.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ExtraChat.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ExtraChat.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        ExtraChat.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ExtraChat.D(384551812126443L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ExtraChat.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ExtraChat.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ExtraChat.D(384551812126443L, 0L);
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
            if (c == '\u00fa' || c == 'K' || c == '\u00cd' || c == 'B') {
                field = ExtraChat.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fa' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'K' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ExtraChat.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'l' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'q' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ExtraChat.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite m(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle3().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ExtraChat" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ExtraChat.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ExtraChat.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ExtraChat.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle3() {
        try {
            return MethodHandles.lookup().findStatic(ExtraChat.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

