/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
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
import net.minecraft.class_1303;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_2189;
import net.minecraft.class_2248;
import net.minecraft.class_243;
import net.minecraft.class_2775;
import net.minecraft.class_3545;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Spammer;
import org.rusherhack.client.impl.events.game.Game$4;
import org.rusherhack.client.impl.events.game.Game$5;
import org.rusherhack.client.impl.events.game.EventCancellableImpl19;
import org.rusherhack.client.impl.events.game.EventImpl12;
import org.rusherhack.client.impl.field243;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Announcer
extends ToggleableModule {
    private final NumberSetting<Double> field288;
    private static final int field52;
    private final StringSetting field377;
    private final StringSetting field431;
    private final BooleanSetting field362;
    private final StringSetting field161;
    private final StringSetting field331;
    private final Timer field144;
    private final BooleanSetting invoke12;
    private final BooleanSetting field634;
    private static final int field174;
    private static final int field149;
    private final StringSetting string104;
    private final StringSetting invoke6;
    private final StringSetting field612;
    private long field128;
    private class_3545<class_243, Long> string160;
    private static final int decode2;
    private final StringSetting field51;
    private static final int invoke9;
    private final BooleanSetting field186;
    private final BooleanSetting field352;
    private final Timer field526;
    private final HashMap<class_2248, Integer> field39;
    private final Map<class_1309, Integer> field552;
    private final BooleanSetting invoke72;
    private final StringSetting field316;
    private final HashMap<class_2248, Integer> field453;
    private final StringSetting field541;
    private final BooleanSetting field522;
    private final BooleanSetting string150;
    private final BooleanSetting string109;
    private static final int field603 = 0;
    private final StringSetting field608;
    private final BooleanSetting field498;
    private final Stack<String> field630;
    private final StringSetting field230;
    private final StringSetting decrypt6;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final long j;
    private static final Object[] k;
    private static final String[] l;

    @Subscribe
    private void string25(EventLoadWorld object) {
        long l = a ^ 0x66FDFCF28D13L;
        Announcer module_94718C = object2;
        Object object2 = object;
        Object object3 = object = module_94718C;
        ((Announcer)object3).field144.reset();
        ((Announcer)object3).field630.clear();
        ((Announcer)object3).string160 = null;
    }

    public Announcer() {
        super("Announcer", "Announces what you are doing in chat", ModuleCategory.CHAT);
        long l = a ^ 0x1A6F72660E22L;
        Announcer module_94718C = this;
        long unused0 = 0x7362DD529A8EE8D3L ^ l;
        long unused1 = 0x4B43DA5119377965L ^ l;
        Announcer module_94718C2 = this;
        long unused2 = 0x7966C3BEFD5C7F03L ^ l;
        long unused3 = 0x71B8D49910CA3455L ^ l;
        this.invoke12 = new BooleanSetting("ClientSide", "Only show the messages to you", (3 ^ 3) != 0);
        Announcer module_94718C3 = this;
        long unused4 = 0xA00D74FE2D827C4L ^ l;
        long unused5 = 0x15A6221AAE10619EL ^ l;
        module_94718C2.field352 = new BooleanSetting("Others", "Announce other player's actions", 5 >> 2);
        Announcer module_94718C4 = this;
        long unused6 = 0x6A5E8EE5F1EC785FL ^ l;
        long unused7 = 0x47F9DF8CB9D5AE78L ^ l;
        this.field288 = new NumberSetting<Double>("Delay", "Delay in seconds between messages", 5.0, 1.0, 30.0).incremental(0.5);
        Announcer module_94718C5 = this;
        long unused8 = 0x6EE21D7E9D3DD75EL ^ l;
        this.field634 = new BooleanSetting("Walking", 5 >> 2);
        Announcer module_94718C6 = this;
        long unused9 = 0x5D12B02DD41A3502L ^ l;
        long unused10 = 0x7FFD7935BE0C0D8FL ^ l;
        this.field331 = new StringSetting("String", "I just moved [distance] feet!").setNameVisible(3 >> 2);
        Announcer module_94718C7 = this;
        long unused11 = 0x67D216F201FC8E74L ^ l;
        this.field498 = new BooleanSetting("Break", (4 ^ 5) != 0);
        Announcer module_94718C8 = this;
        long unused12 = 0x2F6EF654C129AE07L ^ l;
        long unused13 = 0x74171EED0AC6CDF5L ^ l;
        this.field316 = new StringSetting("String", "I just broke [number] [block]!").setNameVisible((3 & 4) != 0);
        Announcer module_94718C9 = this;
        long unused14 = 0x559C3B981F188677L ^ l;
        this.field522 = new BooleanSetting("Place", 3 >> 1);
        Announcer module_94718C10 = this;
        long unused15 = 0x6E5AE313399AB7FAL ^ l;
        long unused16 = 0x7C5D8740B568E286L ^ l;
        this.string104 = new StringSetting("String", "I just placed [number] [block]!").setNameVisible(3 >> 2);
        Announcer module_94718C11 = this;
        long unused17 = 0x3BE58BB3F260AE38L ^ l;
        this.string150 = new BooleanSetting("Pickup", (3 & 5) != 0);
        Announcer module_94718C12 = this;
        long unused18 = 0x1289C216372D25E4L ^ l;
        long unused19 = 0x48A372E1CD591F32L ^ l;
        this.field608 = new StringSetting("String", "[player] just picked up [number] [item]!").setNameVisible((3 ^ 3) != 0);
        Announcer module_94718C13 = this;
        long unused20 = 0x4BD8F4C94EE8F4F9L ^ l;
        this.string109 = new BooleanSetting("XP", (4 ^ 5) != 0);
        Announcer module_94718C14 = this;
        long unused21 = 0x6E5AE313399AB7FAL ^ l;
        long unused22 = 0x48F0429B2C195E5FL ^ l;
        this.field51 = new StringSetting("String", "[player] just got [number] XP!").setNameVisible((2 & 5) != 0);
        Announcer module_94718C15 = this;
        long unused23 = 0x52D3D316C63C9F99L ^ l;
        this.invoke72 = new BooleanSetting("Eating", 5 >> 2);
        Announcer module_94718C16 = this;
        long unused24 = 0x1289C216372D25E4L ^ l;
        long unused25 = 0x755E7A567A15AB02L ^ l;
        this.invoke6 = new StringSetting("String", "[player] just ate a [item]!").setNameVisible((3 & 4) != 0);
        Announcer module_94718C17 = this;
        long unused26 = 0x51EF870CA41A010AL ^ l;
        this.field362 = new BooleanSetting("Drinking", 5 >> 2);
        Announcer module_94718C18 = this;
        long unused27 = 0x6E5AE313399AB7FAL ^ l;
        long unused28 = 0x696C829EB5943098L ^ l;
        this.field161 = new StringSetting("String", "[player] just drank a [item]!").setNameVisible(5 >> 3);
        Announcer module_94718C19 = this;
        long unused29 = 0x128F0801ADC35CEFL ^ l;
        long unused30 = 0x6E75FBB832065588L ^ l;
        this.field186 = new BooleanSetting("Time", "Announce changes of the game time", (2 ^ 3) != 0);
        Announcer module_94718C20 = this;
        long unused31 = 0x4AC67E1FB107008L ^ l;
        long unused32 = 0x1895DDD5276D6241L ^ l;
        this.decrypt6 = new StringSetting("Day", "It's a nice day outside!").setNameVisible(5 >> 3);
        Announcer module_94718C21 = this;
        long unused33 = 0x70F0432FE58F5FA8L ^ l;
        long unused34 = 0x41432C49758E8BF7L ^ l;
        this.field541 = new StringSetting("Noon", "It is now noon!").setNameVisible(5 >> 3);
        Announcer module_94718C22 = this;
        long unused35 = 0x138AECE476A25430L ^ l;
        long unused36 = 0x6AA6DF15F7EC5AA4L ^ l;
        this.field230 = new StringSetting("Sunset", "The sun is setting!").setNameVisible(3 >> 2);
        Announcer module_94718C23 = this;
        long unused37 = 0x3AC3C114FB903164L ^ l;
        long unused38 = 0x13293CB527412BF1L ^ l;
        this.field431 = new StringSetting("Night", "It's getting dark outside!").setNameVisible(3 >> 2);
        Announcer module_94718C24 = this;
        long unused39 = 0x1615B12726E8C7F9L ^ l;
        long unused40 = 0x5575914A08388BFBL ^ l;
        this.field612 = new StringSetting("Midnight", "It is now midnight!").setNameVisible((3 & 4) != 0);
        Announcer module_94718C25 = this;
        long unused41 = 0x1E03755C9BE7078DL ^ l;
        long unused42 = 0x77E88EFEB0B3E477L ^ l;
        this.field377 = new StringSetting("Sunrise", "The sun is rising!").setNameVisible((2 & 5) != 0);
        Announcer module_94718C26 = this;
        this.field144 = new Timer();
        Announcer module_94718C27 = this;
        this.field526 = new Timer();
        module_94718C.field128 = 0L;
        Announcer module_94718C28 = this;
        module_94718C.field630 = new Stack();
        module_94718C.string160 = null;
        Announcer module_94718C29 = this;
        this.field552 = Collections.synchronizedMap(new LinkedHashMap());
        Announcer module_94718C30 = this;
        module_94718C29.field39 = new HashMap();
        Announcer module_94718C31 = this;
        this.field453 = new HashMap();
        Setting[] settingArray = new Setting[2 ^ 3];
        settingArray[3 ^ 3] = this.field331;
        Announcer.e("j", (Object)this.field634, (Object)settingArray, (long)7247670416096505953L, (long)l);
        Setting[] settingArray2 = new Setting[4 ^ 5];
        settingArray2[3 & 4] = this.field316;
        Announcer.e("j", (Object)this.field498, (Object)settingArray2, (long)7247670416096505953L, (long)l);
        Setting[] settingArray3 = new Setting[3 & 5];
        settingArray3[3 >> 2] = this.string104;
        Announcer.e("j", (Object)this.field522, (Object)settingArray3, (long)7247670416096505953L, (long)l);
        Setting[] settingArray4 = new Setting[3 & 5];
        settingArray4[3 >> 2] = this.field608;
        Announcer.e("j", (Object)this.string150, (Object)settingArray4, (long)7247670416096505953L, (long)l);
        Setting[] settingArray5 = new Setting[3 & 5];
        settingArray5[3 & 4] = this.field51;
        Announcer.e("j", (Object)this.string109, (Object)settingArray5, (long)7247670416096505953L, (long)l);
        Setting[] settingArray6 = new Setting[3 & 5];
        settingArray6[5 >> 3] = this.invoke6;
        Announcer.e("j", (Object)this.invoke72, (Object)settingArray6, (long)7247670416096505953L, (long)l);
        Setting[] settingArray7 = new Setting[5 >> 2];
        settingArray7[2 & 5] = this.field161;
        Announcer.e("j", (Object)this.field362, (Object)settingArray7, (long)7247670416096505953L, (long)l);
        Setting[] settingArray8 = new Setting[6];
        settingArray8[3 & 4] = this.decrypt6;
        settingArray8[4 ^ 5] = this.field541;
        settingArray8[2] = this.field230;
        settingArray8[3] = this.field431;
        settingArray8[4] = this.field612;
        settingArray8[5] = this.field377;
        Announcer.e("j", (Object)this.field186, (Object)settingArray8, (long)7247670416096505953L, (long)l);
        Setting[] settingArray9 = new Setting[11];
        settingArray9[2 & 5] = this.invoke12;
        settingArray9[3 >> 1] = this.field352;
        settingArray9[2] = this.field288;
        settingArray9[3] = this.field634;
        settingArray9[4] = this.field498;
        settingArray9[5] = this.field522;
        settingArray9[6] = this.string150;
        settingArray9[7] = this.string109;
        settingArray9[8] = this.invoke72;
        settingArray9[9] = this.field362;
        settingArray9[10] = this.field186;
        Announcer.e("j", (Object)this, (Object)settingArray9, (long)7242635994896724346L, (long)l);
    }

    @Subscribe
    private void X(EventPacket$Receive object) {
        block53: {
            Object object2;
            String string;
            long l;
            block64: {
                boolean bl;
                block63: {
                    String string2;
                    block61: {
                        block62: {
                            String string3;
                            Object object3;
                            Object object4;
                            block60: {
                                Object object5;
                                block58: {
                                    block59: {
                                        Object object6;
                                        block56: {
                                            block57: {
                                                block55: {
                                                    block54: {
                                                        Object object7;
                                                        block52: {
                                                            block65: {
                                                                block51: {
                                                                    boolean bl2;
                                                                    block50: {
                                                                        l = a ^ 0x5065A198282AL;
                                                                        string2 = field243.i();
                                                                        Announcer module_94718C = object4;
                                                                        object4 = object;
                                                                        object = module_94718C;
                                                                        try {
                                                                            try {
                                                                                bl2 = (Boolean)((Setting)((Object)Announcer.e("O", (Object)object, (long)4794430268774597079L, (long)l))).getValue();
                                                                                if (string2 != null) break block50;
                                                                                if (bl2) {
                                                                                }
                                                                                break block51;
                                                                            }
                                                                            catch (class_151 class_1512) {
                                                                                throw Announcer.e("\u00ce", (Object)class_1512, (long)4793004755286715402L, (long)l);
                                                                            }
                                                                            bl2 = (Boolean)((Setting)((Object)Announcer.e("O", (Object)object, (long)4806616077900891209L, (long)l))).getValue();
                                                                        }
                                                                        catch (class_151 class_1513) {
                                                                            throw Announcer.e("\u00ce", (Object)class_1513, (long)4793004755286715402L, (long)l);
                                                                        }
                                                                    }
                                                                    if (bl2) break block65;
                                                                }
                                                                return;
                                                            }
                                                            object7 = object3 = ((EventPacket)object4).getPacket();
                                                            try {
                                                                try {
                                                                    if (string2 != null) break block52;
                                                                    if (!(object7 instanceof class_2775)) break block53;
                                                                }
                                                                catch (class_151 class_1514) {
                                                                    throw Announcer.e("\u00ce", (Object)class_1514, (long)4793004755286715402L, (long)l);
                                                                }
                                                                object7 = object3;
                                                            }
                                                            catch (class_151 class_1515) {
                                                                throw Announcer.e("\u00ce", (Object)class_1515, (long)4793004755286715402L, (long)l);
                                                            }
                                                        }
                                                        object4 = (class_2775)object7;
                                                        object3 = Announcer.e("j", (Object)Announcer.e("O", (Object)Globals.mc, (long)4795363925371773230L, (long)l), (int)((class_2775)object4).method_11912(), (long)4805475260678922494L, (long)l);
                                                        try {
                                                            try {
                                                                object6 = object3 instanceof class_1657;
                                                                if (string2 != null) break block54;
                                                                if (object6) {
                                                                }
                                                                break block55;
                                                            }
                                                            catch (class_151 class_1516) {
                                                                throw Announcer.e("\u00ce", (Object)class_1516, (long)4793004755286715402L, (long)l);
                                                            }
                                                            object6 = Announcer.e("j", (Object)object3, (Object)Announcer.e("O", (Object)Globals.mc, (long)4807223612396110072L, (long)l), (long)4793406859984386478L, (long)l);
                                                        }
                                                        catch (class_151 class_1517) {
                                                            throw Announcer.e("\u00ce", (Object)class_1517, (long)4793004755286715402L, (long)l);
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            try {
                                                                if (string2 != null) break block56;
                                                                if (!object6) {
                                                                }
                                                                break block57;
                                                            }
                                                            catch (class_151 class_1518) {
                                                                throw Announcer.e("\u00ce", (Object)class_1518, (long)4793004755286715402L, (long)l);
                                                            }
                                                            object6 = (Boolean)((Setting)((Object)Announcer.e("O", (Object)object, (long)4807935704296320956L, (long)l))).getValue();
                                                            if (string2 != null) break block56;
                                                        }
                                                        catch (class_151 class_1519) {
                                                            throw Announcer.e("\u00ce", (Object)class_1519, (long)4793004755286715402L, (long)l);
                                                        }
                                                        if (object6) break block57;
                                                    }
                                                    catch (class_151 class_15110) {
                                                        throw Announcer.e("\u00ce", (Object)class_15110, (long)4793004755286715402L, (long)l);
                                                    }
                                                }
                                                return;
                                            }
                                            try {
                                                object5 = object3;
                                                if (string2 != null) break block58;
                                                object6 = Announcer.e("j", (Object)object5, (Object)Announcer.e("O", (Object)Globals.mc, (long)4807223612396110072L, (long)l), (long)4793406859984386478L, (long)l);
                                            }
                                            catch (class_151 class_15111) {
                                                throw Announcer.e("\u00ce", (Object)class_15111, (long)4793004755286715402L, (long)l);
                                            }
                                        }
                                        try {
                                            if (!object6) break block59;
                                            string3 = "I";
                                            break block60;
                                        }
                                        catch (class_151 class_15112) {
                                            throw Announcer.e("\u00ce", (Object)class_15112, (long)4793004755286715402L, (long)l);
                                        }
                                    }
                                    object5 = object3;
                                }
                                string3 = Announcer.e("j", (Object)object5, (long)4793735045150435550L, (long)l).getString();
                            }
                            string = string3;
                            object4 = Announcer.e("j", (Object)Announcer.e("O", (Object)Globals.mc, (long)4795363925371773230L, (long)l), (int)((class_2775)object4).method_11915(), (long)4805475260678922494L, (long)l);
                            try {
                                try {
                                    try {
                                        try {
                                            bl = object4 instanceof class_1303;
                                            if (string2 != null) break block61;
                                            if (bl) {
                                            }
                                            break block62;
                                        }
                                        catch (class_151 class_15113) {
                                            throw Announcer.e("\u00ce", (Object)class_15113, (long)4793004755286715402L, (long)l);
                                        }
                                        bl = (Boolean)((Setting)((Object)Announcer.e("O", (Object)object, (long)4794430268774597079L, (long)l))).getValue();
                                        if (string2 != null) break block61;
                                    }
                                    catch (class_151 class_15114) {
                                        throw Announcer.e("\u00ce", (Object)class_15114, (long)4793004755286715402L, (long)l);
                                    }
                                    if (bl) {
                                    }
                                    break block62;
                                }
                                catch (class_151 class_15115) {
                                    throw Announcer.e("\u00ce", (Object)class_15115, (long)4793004755286715402L, (long)l);
                                }
                                Announcer.e("O", (Object)object, (long)4807343100945684967L, (long)l).put((class_1309)object3, Announcer.e("O", (Object)object, (long)4807343100945684967L, (long)l).getOrDefault(object3, 2 & 5) + Announcer.e("j", (Object)((class_1303)object4), (long)4793157514549526632L, (long)l));
                                return;
                            }
                            catch (class_151 class_15116) {
                                throw Announcer.e("\u00ce", (Object)class_15116, (long)4793004755286715402L, (long)l);
                            }
                        }
                        bl = object4 instanceof class_1542;
                    }
                    try {
                        try {
                            try {
                                if (string2 != null) break block63;
                                if (!bl) break block53;
                            }
                            catch (class_151 class_15117) {
                                throw Announcer.e("\u00ce", (Object)class_15117, (long)4793004755286715402L, (long)l);
                            }
                            object2 = object;
                            if (string2 == null) {
                            }
                            break block64;
                        }
                        catch (class_151 class_15118) {
                            throw Announcer.e("\u00ce", (Object)class_15118, (long)4793004755286715402L, (long)l);
                        }
                        bl = (Boolean)((Setting)((Object)Announcer.e("O", (Object)object2, (long)4806616077900891209L, (long)l))).getValue();
                    }
                    catch (class_151 class_15119) {
                        throw Announcer.e("\u00ce", (Object)class_15119, (long)4793004755286715402L, (long)l);
                    }
                }
                if (!bl) break block53;
                object2 = object;
            }
            long unused0 = 0x245E10D2673DEE27L ^ l;
            long unused1 = 0x4605497BE524F075L ^ l;
            long unused2 = 0x2B9114AFB059EB9AL ^ l;
            Announcer.e("j", (Object)object2, (Object)((String)((Setting)((Object)Announcer.e("O", (Object)object2, (long)4792345618466480937L, (long)l))).getValue()).replace("[player]", string).replace("[number]", String.valueOf((int)Announcer.e("j", (Object)Announcer.e("j", (Object)((class_1542)object4), (long)4808554683647055108L, (long)l), (long)4795136928113796646L, (long)l))).replace("[item]", Announcer.e("j", (Object)Announcer.e("j", (Object)((class_1542)object4), (long)4808554683647055108L, (long)l), (long)4792035282707197261L, (long)l).getString()), (boolean)(3 >> 1), (long)4805531395514398036L, (long)l);
        }
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void string61(EventImpl12 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [7[TRYBLOCK]], but top level block is 12[SWITCH]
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

    private void invoke96(String object, boolean bl) {
        block5: {
            boolean bl2;
            block6: {
                long l = a ^ 0x5EA73E5CB7ABL;
                String string = Spammer.i();
                Announcer module_94718C = object2;
                Object object2 = object;
                object = module_94718C;
                try {
                    try {
                        bl2 = bl;
                        if (string != null) break block5;
                        if (bl2) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw Announcer.a(class_1512);
                    }
                    ((Announcer)object).field630.push((String)object2);
                    return;
                }
                catch (class_151 class_1513) {
                    throw Announcer.a(class_1513);
                }
            }
            bl2 = ((Announcer)object).field630.add((String)object2);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe
    private void string138(EventPlayerUpdate var1_1) {

    }
    @Subscribe
    private void field614(Game$5 object) {
        long l = a ^ 0x7A788344A9F1L;
        Announcer module_94718C = object2;
        Object object2 = object;
        object = module_94718C;
        try {
            if (!((Boolean)((Announcer)object).field522.getValue()).booleanValue()) {
                return;
            }
        }
        catch (class_151 class_1512) {
            throw Announcer.a(class_1512);
        }
        object2 = ((Game$5)object2).string160().method_26204();
        if (object2 instanceof class_2189) {
            // empty if block
        }
        Object object3 = object;
        Object object4 = object2;
        ((Announcer)object3).field453.put((class_2248)object4, ((Announcer)object3).field453.getOrDefault(object4, 5 >> 3) + (3 >> 1));
    }

    @Subscribe
    private void string51(Game$4 object) {
        long l = a ^ 0x77F644EE7EE5L;
        Announcer module_94718C = object2;
        Object object2 = object;
        object = module_94718C;
        try {
            if (!((Boolean)((Announcer)object).field498.getValue()).booleanValue()) {
                return;
            }
        }
        catch (class_151 class_1512) {
            throw Announcer.a(class_1512);
        }
        object2 = Globals.mc.field_1687.method_8320(((EventCancellableImpl19)object2).invoke71()).method_26204();
        if (object2 instanceof class_2189) {
            // empty if block
        }
        Object object3 = object;
        Object object4 = object2;
        ((Announcer)object3).field39.put((class_2248)object4, ((Announcer)object3).field39.getOrDefault(object4, 2 & 5) + (2 ^ 3));
    }

    @Subscribe
    private void string29(EventUpdate object) {
        Object object2;
        block19: {
            block20: {
                Object object3;
                Object object4;
                String string;
                block18: {
                    block21: {
                        block17: {
                            boolean bl;
                            block16: {
                                long l = a ^ 0x16B9097344E8L;
                                string = Spammer.i();
                                Announcer module_94718C = object4;
                                object4 = object;
                                object = module_94718C;
                                try {
                                    try {
                                        try {
                                            Object object5 = object;
                                            bl = ((Announcer)object5).field144.passed((Double)((Announcer)object5).field288.getValue() * 1000.0);
                                            if (string != null) break block16;
                                            if (bl) {
                                            }
                                            break block17;
                                        }
                                        catch (class_151 class_1512) {
                                            throw Announcer.a(class_1512);
                                        }
                                        object3 = ((Announcer)object).field630;
                                        if (string == null) {
                                        }
                                        break block18;
                                    }
                                    catch (class_151 class_1513) {
                                        throw Announcer.a(class_1513);
                                    }
                                    bl = ((Stack)object3).empty();
                                }
                                catch (class_151 class_1514) {
                                    throw Announcer.a(class_1514);
                                }
                            }
                            if (!bl) break block21;
                        }
                        return;
                    }
                    object3 = ((Announcer)object).field630.pop();
                }
                object4 = (String)object3;
                try {
                    try {
                        if (string != null) break block19;
                        if (!((Boolean)((Announcer)object).invoke12.getValue()).booleanValue()) break block20;
                    }
                    catch (class_151 class_1515) {
                        throw Announcer.a(class_1515);
                    }
                    object2 = object;
                    ChatUtils.print((String)object4);
                }
                catch (class_151 class_1516) {
                    throw Announcer.a(class_1516);
                }
            }
            Globals.mc.field_1724.field_3944.method_45729((String)object4);
        }
        object2 = object;
        ((Announcer)object2).field144.reset();
        ((Announcer)object).field630.clear();
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 a(class_151 class_1512) {
        return class_1512;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x28A2;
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
                throw new RuntimeException("org/rusherhack/client/impl/Announcer", exception);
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
            Announcer.c[n2] = Announcer.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Announcer.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Announcer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5A58;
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
                throw new RuntimeException("org/rusherhack/client/impl/Announcer", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Announcer.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Announcer.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Announcer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (Announcer.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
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
        Announcer.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] = "\u0014i~\u0014\u0010w\bs|H\nc\u0018p7Y\u000ek\u001eum\u0014\u000bo\u000bw7\u01a7";
        objectArray[1] = "bR\u0012q\u001dP~H\u0010-\u0007DnK[<\u0000Wh\u000e\u0006:\u001bQdN\u0012q<Q\u007fI\u001b8<@yT\u001c1\b";
        objectArray[2] = "\u0006&\u0001\r^\u001e\u001a<\u0003QD\n\n?H@C\u0019\fz\u0015FX\u001f\u0000:\u0001\r\u007f\u000e\u001d \u000fMK";
        objectArray[3] = "7i \u001f\u0001N\u001eP<\u0005\u0003\u0012\u0004D,\u0006H\u0003\u0003W*C\u0015\u0005\u0018Q&\u0003\u0001N?@;\u0019\u000f\u000e\u000b\u001e";
        objectArray[4] = Void.TYPE;
        Announcer.l[4] = "java/lang/Void";
        objectArray[5] = "77qP@d+-s\fZp;.8\u001d]c=ke\u001bFe1+qPp~7)s\u001f\\B=1b\u0017\\v";
        objectArray[6] = "CcQ\fa%Hl@C\u000b&\\`K\b";
        objectArray[7] = Double.TYPE;
        Announcer.l[7] = "java/lang/Double";
        objectArray[8] = "?#g{\\<?#p'P3%hp9P&\"\u0019 `\u0005`";
        objectArray[9] = "]\u000e0\u0005'mA\u00142Y=yQ\u0017yH9qW\u0012#\u00054h[R1N4lG\u000e2\u00058wV\t;N{U]\u0018\"G0";
        objectArray[10] = "Wp\u0018yd1~I\u0004cfmd]\u0014`-|cN\u0012%pzxH\u001eed1_Y\u0003\u007fjqk\u0007";
        objectArray[11] = "!\u000fj\u0012E@=\u0015hN_T-\u0016#_XG+S~YCA'\u0013j\u0012y@#\u001fhNdP:\tdRP";
        objectArray[12] = "WWWqXkKMU-B\u007f[N\u001e<Fw]KDqKnQ\u000bE6\u0004iQKT0]0oL^;Ei{J^+OpLmQ1Nr]Wr>Y{";
        objectArray[13] = "U\u0010\u0002\u0016\"\u0000^\u001f\u0013Y_\u0018M\u0018\u001a\u0010";
        objectArray[14] = "N \u0005\u0010!FR:\u0007L;RB9L]?ZD<\u0016\u00102CH|\u0004[2GT \u0007\u0010>\\E'\u000e[}~N6\u0017R6p@&\u0007Y<AX";
        objectArray[15] = ".:]\u001075%5L_[6+7N\u0010w";
        objectArray[16] = Boolean.TYPE;
        Announcer.l[16] = "java/lang/Boolean";
        objectArray[17] = "KG/i?{UO5&RaMJ<kegNH*";
        objectArray[18] = "r\n~\u0001;#l\u0002dNX7h";
        objectArray[19] = Long.TYPE;
        Announcer.l[19] = "java/lang/Long";
        objectArray[20] = "TI|\u007f|@HS~#fTXP52b\\^Uo\u007foER\u0015}4oANI~\u007fmZVVz?j\u001bZI|\u007fGA^VI4hPI^u2k";
        objectArray[21] = ":$tEq.$,n\n\u0017:#-OE/";
        objectArray[22] = "H\bz\u007f\u0013QC\u0007k0r_H\foj";
        objectArray[23] = "m\u0016\u001d\u00051kf\u0019\fJVis\u0012\f\u0001m";
        objectArray[24] = Integer.TYPE;
        Announcer.l[24] = "java/lang/Integer";
        objectArray[25] = "UwszEVUwd&IYO<d8ILHM5b\u0010\u000f";
        objectArray[26] = "E\u001eia!zE\u001e~=-u_U~#-`X$/}x+";
        objectArray[27] = "\u0014\u0011e\u0000\nx\u0014\u0011r\\\u0006w\u000eZrB\u0006b\t+ \u001bV";
        objectArray[28] = "ksL}cFwiN!yRgj\u00050}Zao_}x^tm\u00056gVjuX}vRid\u0005\u054c";
        objectArray[29] = "$;\r/\u001b{:3\u0017`fz/9\u0010";
        objectArray[30] = "\u001e\f \u001c`\u000f\u0002\u0016\"@z\u001b\u0012\u0015iQ}\b\u0014P2F{\u0016\u0002P\u0013[\u007f\u001f\u0003";
        objectArray[31] = "wjq-\u0016\u001bwjfq\u001a\u0014m!fo\u001a\u0001jP77H";
        objectArray[32] = "dD/\u0000\n*zL5Ow:z";
        objectArray[33] = "h\n*9\u000b\u001fh\n=e\u0007\u0010rA={\u0007\u0005u0m&V";
        objectArray[34] = "8$nfG_8$y:KP\"oy$KE%\u001e,{\u0012";
        objectArray[35] = "\f.\u000fK8J\f.\u0018\u00174E\u0016e\u0018\t4P\u0011\u0014NW`\u0013";
        objectArray[36] = "\"\fGvg'\"\fP*k(8GP4k=?6\u0004l<";
        objectArray[37] = "p-\u000e<~r{\"\u001fs\u001cqt+";
        objectArray[38] = "Wpki\u0002[Kji5\u0018O[i\"$\u001cG]lxi\u0019CHn\"\u026e";
        objectArray[39] = "8w\u00108@\u000e8w\u0007dL\u0001\"<\u0007zL\u0014%MV#\u001bV";
        objectArray[40] = "\u0001R)8L\u0001\u001fZ3w/\u0015\u001b\u0017\u001a7\u0016\u0006\u0012";
        objectArray[41] = "4GC \n\u0000*OYom\u0001;TT5K\u0007";
        objectArray[42] = "\u0012\u00169\u0004\"J\u0019\u0019(KON\u0019\u0005\u001c\u0000}S\u001d\u0019,\u0000";
        objectArray[43] = "z\u0000Y+\"\u0011q\u000fHd_\u0004c\u0015J'";
        objectArray[44] = "|?~T\u000f\u0003|?i\b\u0003\ffti\u0016\u0003\u0019a\u0005;IRS";
        objectArray[45] = "n9QCL\u0003r#S\u001fV\u0017b \u0018\u000eR\u001fd%BC_\u0006heq\u0001Q\u0014`'E";
        objectArray[46] = "\u0016H}ma_\u0016Hj1mP\f\u0003j/mE\u000br?p8";
        objectArray[47] = "9O|\u001c\u000f\r%U~@\u0015\u00195V5Q\u0011\u00113So\u001c\u001c\b?\u0013nF\u0014\u0014%\u0013XZ\u001c\f\u0003Ir^\u000e";
        objectArray[48] = ":\b[r\u0016B&\u0012Y.\fV6\u0011\u0012?\b^0\u0014Hr\rZ%\u0016\u00129\u0012R;\u000eOr\u0003V8\u001f\u0012\u013f";
        objectArray[49] = "1Ss\r\u001ff1SdQ\u0013i+\u0018dO\u0013|,i6\u0014K6";
        objectArray[50] = "ZbTAg\u0016ZbC\u001dk\u0019@)C\u0003k\fGX\u0011W9F";
        objectArray[51] = "d?\u0013Y69x%\u0011\u0005,-h&Z\u0014(%n#\u0000Y-!{!Z\u054a";
        objectArray[52] = "_~";
        objectArray[53] = " D\u0017N\u0000\u007f D\u0000\u0012\fp:\u000f\u0000\f\fe=~RRT!";
        objectArray[54] = "r\f\u0015`\u00065n\u0016\u0017<\u001c!~\u0015\\-\u0018)x\u0010\u0006`\u00150tP\u00178\u0011.i\r\\ \u00114j\u0011\u0000%Z\u0005k\u001b\u001c:$!~\u0015\u0017:";
        objectArray[55] = "K9\u0001\u001atWK9\u0016FxXQr\u0016XxMV\u0003G\u0001 \b";
        objectArray[56] = ">?d*=d>?sv1k$tsh1~#\u0005\"3g8";
        objectArray[57] = "q\u0012Y\u001e~<q\u0012NBr3kYN\\r&l(\u001c\u0003#f";
        objectArray[58] = "N[?q7&N[(-;)T\u0010(3;<Sazjn}";
        objectArray[59] = "\u0010U#\u0019T\f\u0010U4EX\u0003\n\u001e4[X\u0016\roe\u0004\n]";
        objectArray[60] = "!X#S't=B!\u000f=`-Aj\u001e9h+D0S<l>Fj\u0018#d ^7S2`#Oj\u0091";
        objectArray[61] = "}\u001bQB-fa_PEQO\r\u0013\u000e\u001a,e7\u0003N\u001e,\u000b";
        objectArray[62] = "-$whAxun P\u00eb\u0003/x%1_lxwz5";
        objectArray[63] = ">\"QFmY`o\u0017\u000f\u0012\nk>1\u0003x8j.\u0016\u001ft\f|RUG/\tvj\u001a\u0000.X\u0007iW\u0002s\u0003;2\f\f.c";
        objectArray[64] = "qf7K\u00181.e1A`>$<0I'.Md2G\u0000)!i=H\u0018@qf7K\u00181.e1A`";
        objectArray[65] = "[`P\u0019{3\u0006uR\u0006\u001f$Rc\u000e\u0010s\u0016\u0006'TM\u001f%@!\u0000\u0013mxU#\u001fw#>\\\u007f\u0007\u001b.1Sgn";
        objectArray[66] = "}\nf\rI\u0016p\u0011 \u00004\u0001p\f\"\u000eo\u0001jp=\u0015\t\u000bqOe\u0007Y\u0013\u0016";
        objectArray[67] = "KWO\u000b|\u0004E\u0017\u0018\u000e\u0015\u0017ARS\u001eyo\u0014VK\u0013|\u0003\u0019YD\u000b\u0015\u0005HLN\u001ds\nBBIs";
        objectArray[68] = "vm\u0016R\u0017\u0016.+\u0010MTn\u0334S\u0016\u0011X^=8\u0017V\u0005\u0001!S";
        objectArray[69] = "B\f\";-W\u001aFu\u0003\u0525,BZr>iU\u0012Sp}";
        objectArray[70] = "GJO(\u0013\f\u001f\u0000\u0018\u0010\u04d7wG\u001c\u001f-W\u000e\u0017\u0015\u001dn";
        objectArray[71] = "G\nI\u0006'.\u001e\u000f\u0010Y@*I\u0013\u0016R)&p\u001d\u0016B-@D\u0014\u0017Y.&K\u001e\u0019^@";
        objectArray[72] = "q\b\u0006v\u0005k)BQN\u021f\u0010sTT/\u001b\u007f$[\u000b+";
        objectArray[73] = "\u001c|A<KK\u0013|\u0014{.^,)E.O\u0003\u0015sM=\u001er\u001dyM&_KGq^w.";
        objectArray[74] = "dH\u0001!he<\u0002V\u0019\u0558\u001ef\u0014Sxvq1\u001b\f|";
        objectArray[75] = "x?V+I\u0019!:\u000ft.\tx%\u0010\u007fi\u0019\u0011+\rwH\u0019w$\u0007yOwx?V+I\u0019!:\u000ft.";
        objectArray[76] = "\rih8\u001eZLnn$&A]vs3Js\t7/h\u001f$^z,;D[\u000ez-=&";
        objectArray[77] = "\u001c7~o\u0012&G;ryjc\u0006lxe\u0010\u007f\u0011kah\u0006]\u001er\u0013n\u0010&\u0005wic\u000b`\b\nx\u007fTj\npud\u0012gw";
        objectArray[78] = "v?zFne.u-~\u017e\u001e!j.\u0004tb!olE";
        objectArray[79] = "znPjI\u001cj.Tj'Cf+UpKq4f\u000b+'\\f8\fsC\u001fzk\f\u0017";
        objectArray[80] = "\tB&\u0011\u0001F\u0015\u00100\fzF\u0006LT\u001d\n\u0010\u0005B+M\n\u0011\u0003 >\u0013\u001fI\u0004F1\u0019\u0011Nj";
        objectArray[81] = "YU~\u0017o$_L$\u0012_4\u0000Y<\u001f:8\u0000N/\u0016_i\u0019Q&\u001b3d\u0016^>r`2^Wv\u0003f+\u0004RF";
        objectArray[82] = "\b1\ngF8P{]_\u04fcC\nmX>X,]b\u0007:";
        objectArray[83] = "W~@)_\u001e\u0003/P{oM: H|\u000e\u0010\u0003z@o_a\u000bp@t\u001eXQxS%o";
        objectArray[84] = "J\u0006O3\"\u0000\u0012L\u0018\u000b\u03f3{JP\u001f6f\u0002\u001aY\u001du";
        objectArray[85] = "\u000f\u0016sZR%\u001c\u0017vT8:\u001f\u0011\u0016\u000bH}\r\u000fi[H|\u000bmx\u0015\u0007-\u0000\u0012(\u0015\u0006+b\u0003fZW \u001dSf[QB";
        objectArray[86] = "r=I>Cq%4\u001a4S\u0017.i\f.I{\u001c9Lq\u0011\u00171i\u001fwJsruLw.";
        objectArray[87] = "6gz\u0003\u000bDn--;\u017a?61*\u0006OFf8(E";
        objectArray[88] = "ox\u0018U\u001fH%?\u000bZ%Kx{-AAYx\u0007\u001dX\u001aKwxMX\u001bM\u0015";
        objectArray[89] = "fc\u0017!\u001eM'd\u0011=&V6|\f*Jdb=Pq\u001c35pS\"DLepR$&";
        objectArray[90] = "\r7qb|\u000f\u001d*0e\u001f\u0012\u0000),~s Wkv!#w\fi))|\u0019\u000134\"\u001f";
        objectArray[91] = "X\nY=[k\u000f\u0003\n7K\r\fJ\u001d$Rva]\u0010rYo\u001e\r\u0010s_\r\u000bS\u0005+Xk\u0004Y\u000b,6";
        objectArray[92] = "\u000f\u0010dg\u007f\u000fJ\u0001y*G\n\u0019\rjW)\u001cK\u0012t(y\u001cJ\u0014\u0016";
        objectArray[93] = "nu\u0018-%}6?O\u00153\u00067yKkgj-!\u000fiZdi}\r(6~19\u000f\u0015";
        objectArray[94] = "6\u001b4/\u001f\u0000l\u0013'~nCj\u00029'\u0005T\u0007\u0006=1\u0007\t}\u0000c$\n9{\u001a\"'^C}D7*n\bf\u0013<?WRn\u0000mN";
        objectArray[95] = "U\rB8*0\u000eSG84Y\t[]c45;\u000b\u0010:bY\f\n\u0010x93Q\rNiS";
        objectArray[96] = "\u001b\u0016N)ay\u001cATr\u001a:H\u001fOnf-_+Cif!C\u001fU\u0015%y\u0018\u001a_-j>\u0019K..'<D\u0010\u0012u|2\u0019p";
        objectArray[97] = "^n5J\\#\u001b\u007f(\u0007d Lx\u0001\u0017\u0014<%i'\u001f\u0002.Cf-\u0011\u0005@";
        objectArray[98] = "a\u0006WN\u001e\u001a9\u0014\u0007VyDx\u0001\u0010@\u0005B~l\u0011D\u000b\u0015<\u000fTU\u0016X\u0004";
        objectArray[99] = "~\u0012q\bY\u0019nRu\b7FbWt\u0012[t0\u001a(J7C3\u001ao\u001f]\u001e4D~u";
        objectArray[100] = "_Sg=sNQ\u001308\u001a_QVm9\u001a\u001e\u0001Qa%&EZ_<E";
        objectArray[101] = "D`a\u0007#\u001d\u001a6$Y@\u0000O{y[,2\u0012<#\u0004@\\\u001f7)N+]XjvR@\u0005@:b_8\u0015]{e<";
        objectArray[102] = ")\u0015TQ(3q_\u0003i\u024fH+I\u0006\b6'|FY\f";
        objectArray[103] = "[\u001f\u0018O&t\u0003UOw\u0528\u000f\u0003M\u0001\u0015\"f\u001f\u001f\u0017\b";
        objectArray[104] = "C!\bf-\u0007\u001bk_^\u00aa|A}Z?3\u0013\u0016r\u0005;";
        objectArray[105] = "b~[_(n:4\fg\u0469\u0015b(\u000bZll2!\t\u0019";
        objectArray[106] = "A[p\u00106\u001b\u0000\u001e#I4d\u001d\ra\u0011=\b/Y$@cYx\u0000!@!\u000e\u0012]&\u001e0d";
        objectArray[107] = "\u0003_\u0017\u0002WC\u000e\u0005\n\t4H\u000f\u001f\u0012UXzS^K\u00024J\u0007\u001f\u0017\u000eTI_\rK2";
        objectArray[108] = "#FuQOD{\f\"i\u0414?!\u001a'\bQPv\u0015x\f";
        objectArray[109] = "2$E\u0005\fWjn\u0012=\u04cc,jjIE\u001aGd*\u001e@";
        objectArray[110] = "\u0019\u001e\u001cF^p\n\u001f\u0019H4m\u0019\u0000\u001e\u0007Y\u0017\u001a\u0015F\u0016VhJ\u0015G\u00104y\u0004Z\u0016\u001bK)\u0004[\u0010y";
        objectArray[111] = "\n2RRQ9Td\u0017\f2$\u0001)J\u000e^\u0016\\h\u0011S2-\tjP\fN-\f(\u0011i";
        objectArray[112] = "H,\u000e\"(IU=O+\u0016MZ:^|z\u007f\u000b{\u0001!'(\u0006'Wzg\u0011\\/D+\u0016\u0013\n:_{*HQ4\u0002\u001b";
        objectArray[113] = "\u001f)?\u0014&\u0019\\w0\u0018CN\u001b6(\u001c8#\f;~\u0017!\\\\;\u007f\u0011CI\u0002.'\u0016%F\b  x";
        objectArray[114] = "b\nBxRF:@\u0015@\u00fa=4AL\u007fGZ'@Iq";
        objectArray[115] = "Sp\nUF#ZsNA'<C~IR`,*vQ\u0000]'VvTB\u001cBSp\nUF#ZsNA'";
        objectArray[116] = ")\u0014*0>U4\u0011},N\u0549[M~5.XkI=`#O";
        objectArray[117] = "-v$)\u000f\u0010u<s\u0011\u0474k/*vp\u0011\u0004x%)t";
        objectArray[118] = "1\u000eac\\7rPno9h!\u0010\u007fhUZqP 09w!\u0003&k]4=P&\u000f";
        objectArray[119] = "\u0000\u001fJ\u000b4\u0018\u0013\u001eO\u0005^\u0010\u0000\u0018hN\u0012\u0012\u0003\rRP\"\u007f\u0003\u0014\u0010[<\u0000S\u0014\u0011]^\u0011\u001d[@V!A\u001dZF40\u000fR\u000bMK`\u000fS\r/";
        objectArray[120] = "P31r\f\u0010C24|f\u0016F\u000515\u001a\u0006=\"4(\u0000\u0019[->&\u0007w";
        objectArray[121] = "7.{r\"ogq`nEn1+|{\u0002~X/='>z2r:y/\u00107.{r\"ogq`nE";
        objectArray[122] = "q\u001b?\u0001c\"+\u0013,P\u0012e)\u001e+\rUu@\u001ajQiq*Gm\u000fx\u001bq\u001b?\u0001c\"+\u0013,P\u0012";
        objectArray[123] = "r\u0017\\Bkb,Z\u001a\u000b\u00147&\u001b9\u0013p%&g\t\n+7)\u0018Y\n*1K";
        objectArray[124] = "62y\u000eH\u0014&r}\u000e&K*w|\u0014Jyx:#M&\\z3l\tI\u0014vbws";
        objectArray[125] = "\u001e#\n\u0002Zs\u001ef\u0011\n\u001c\u001cHw\u0015jHwDw\u00152\u0018&\u0018zWLOcGcW2";
        objectArray[126] = "R\u0007Etd`\nM\u0012L\u039a\u001bRQ\u0015q b\u0002X\u00172";
        objectArray[127] = "\u00112TTk+\u000f%Y]\u0014t\u0015!OCC#J|\u0014/r}\fwHW,+I)";
        objectArray[128] = "\u000e\u0005\u0019n\tU\u0012A\u0018iu\u03d9~\u0001\u001d-\u0019]DBC\"\u00158";
        objectArray[129] = "\u007ft\u0000WVs|,\u0012\u000bj|um'N\u0010r~~|\u0003\u000bzy`EY\u0003i(\u0011";
        objectArray[130] = "pplFnx/sjL\u0016e+3|M{W%*kD\u001653-v@z8<\"n)";
        objectArray[131] = "\u001aD\t-}Q\u0017_O \u0000D\u001cBp%LF\u001fWJ;|+\u001fN\b0bTON\t6\u0000E\u0001\u0001X=\u007f\u0015\u0001\u0000^_n[NQU >[OW7";
        objectArray[132] = "@h^X\u0002\rV.\u0010^f\nU.\u0001\u0005\n8\u0007iXRWo\\-_\f\u0002\u001d\u00018]\u0013f";
        objectArray[133] = "M\u007f#2r\u007f\u00155t\n\u029b\u0004O#qklk\u0018,.o";
        objectArray[134] = "\u0002^LklVZ\u0014\u001bS\u054b-\u0000\u0002\u001e2rBW\rA6";
        objectArray[135] = "S\u0013yN}L\u000f[b\b\u0005\u05591\u000bfN~JI\u001b{\u000fy)";
        objectArray[136] = "?E\u0019\u001f\u0015y#\u0017\u000f\u0002nh;_k\u0013\u001e/3E\u0014C\u001e.5'";
        objectArray[137] = "&\u001cz6\u0012\u00125\u001d\u007f8x\u0018-\u001bex#\u00187gzcE\u0012,X\"q\u0015\nK";
        objectArray[138] = "DZ;s\f5_\r:*=Em\u007f\u0001MTbK\blvO5JQ";
        objectArray[139] = "\u0017:4;IQ\u001e9p/(T\t6e\u000fAT\u0013=\n=M\u000f\u00145v=HMUP";
        objectArray[140] = "m\u001d\u000eZp43KK\u0004\u0013)f\u0006\u0016\u0006\u007f\u001b;FHP\u0013,7K\r\u000byq0\u0015\u001ca*u2\n\u001b\u0007}|a\u0000\u000ba";
        objectArray[141] = "\u0011q\u0001\u001e5\u000b\r#\u0017\u0003N\u000f\u0017k\u000f\rN\b\u0012v\u0015\u0012(\u0007\u0018x\u0012|";
        objectArray[142] = "\u001f\u0000=\f\u0018\u000f\u0006\u0003.\u001b&\u0007e\t?\u001cG\u0017\\S7\u000f\u0016f";
        objectArray[143] = "s\u000e\f)\u0017K+D[\u0011\u04090y_\u000ep\u0019\t#W\u001d!hZ([\u0001\u007f\u000eU\"U\u0006\u0011S\r4_\u0007-\bV:\u0002g";
        objectArray[144] = "MFp3r`\u0015\f'\u000b\u019c\u001bO\u001a\"jlt\u0018\u0015}n";
        objectArray[145] = "={$u\nHe1sM\u04a13m1q?\bI`*72";
        objectArray[146] = "|Os%\u001db$\u0005$\u001d\u01ba\u0019|\u0019# Y`,\u0010!c";
        objectArray[147] = ";[e}\u0014\bsW4fn\u00003\n<k\u0007\u0003I\u0006a<\u0015\r#[fb\u0004g";
        objectArray[148] = "R\u000fAE2\u0002N]WXI\u0013L\u0016S''\u001b\u000e\u0002QXw\u001b\u000f\u00043I9T^\u000fL\u00199UXm";
        objectArray[149] = "Viv\b`!\u0015u%\b\u0004*AxBM~$Jk\u0019\u0000e,Mu Zm?\u001c\u0004";
        objectArray[150] = "J@u/iQ\u0012\n\"\u0017\u02aa*H\u001c'vwE\u001f\u0013xr";
        objectArray[151] = "&^Fv\u0011t8IK\u007fn+\"M]a9||\u001a\u0005\r\u0016\u007f|\u001a]o\u000092\u001c";
        objectArray[152] = "\u0013_x\fQ\u001dK\u0015/4\u055ef\u0015\fhX\u0016\u0018T\u000bnD";
        objectArray[153] = ".O*v<\u0004k^7;\u0004\u001d8G?8ign\u001f$'d[5D*z\u0004";
        objectArray[154] = "FN/H?;\u001e\u0004xp\u0479@\u0010\u0005!O*'\u0003\u0004$A";
        objectArray[155] = "{\u001d\u000616#:XUh4\\'K\u00170=0\u0015\u001fRacfBFWa!6(\u001bP?0\\";
        objectArray[156] = "\u0011Ze\u0014ZxA\u0005~\b=f\u0018GA\u0019Yz\u0013;\u007fL\f|\u0014Q\"KRm~";
        objectArray[157] = "\u001e'@_+WFm\u0017g\u0233,\u001ap\u0013\u0002d]\u001ciI\u0007";
        objectArray[158] = "\fUtO\u000feF\u0012g@5f\u001bV\\_D\t\u0018Z ]WvHZ![5";
        objectArray[159] = "(=y;}$pw.\u0003\u0548_(k)>9&xb+}";
        objectArray[160] = "RM(\u0010w\u0019\u0001H:\u001db}\u000e\u001c6\u0014b\u0011<O{D>}\u001aH/\tkG\n\b+\t\u0005";
        objectArray[161] = "\u0004\ta\u0012z\\\\C6*\u0480'\u0004_1\u0017>^TV3T";
        objectArray[162] = "^Hh\u000bvfB\u001a~\u0016\rdYGs\u0013\r4\u0000V{\t1o[X&i";
        objectArray[163] = "37.Pm}>,h]\u0010\u007f%1\u0010L`87/o\u001c`91M~R/h:2.R.nX#`\u001d\u007fe's`\u001cy\u0007";
        objectArray[164] = "\u007f?Lnvv~lB:\u001df\u007fuHl{q^nWlXlfkSz\u001dag0Hdaabr\t\u0001";
        objectArray[165] = "vF_\u000f;8.\f\b7\u01ccC.\bSO-( H\u0004J";
        objectArray[166] = "\t\"Hh\u0013`^-\u0017lrt]27`\u0017bn/\nh\u0018k]N\u001bi\u0017i^(\u0014c\u0019n0w\u001d0\u0013n_ \u0012o\u0017\u000f";
        objectArray[167] = "\u001ceS\u0011*%D/\u0004)\u03e7^\u001e9\u0001H41I6^L";
        objectArray[168] = "00|bZV&v2d>Z)g'4i\u000fy6\u007fXA^x3}9\\O9:";
        objectArray[169] = "{mF>I`#'\u0011\u0006\u03a9\u001b{;\u0016;\rb+2\u0014x";
        objectArray[170] = "\u001azI\u001e4B\u000fg@F\u000f\u0007\u001f`BZ\u000fN\u0004hEW6\u0014\f{\u0014&4B\u0019`D\u001ao\u0019\u0017=$";
        Object[] objectArray2 = objectArray;
        objectArray[171] = "ZXZ$88CUG>V#O2]%)=[\u0003C2$4";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Announcer.C(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                Announcer.k[n] = clazz = Class.forName(Announcer.l[n]);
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
        Field field = Announcer.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Announcer.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Announcer.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = Announcer.l[n];
            int n2 = string.indexOf(8);
            Class clazz = Announcer.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Announcer.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Announcer.o(clazz3, string2, clazz2)) != null) {
                    Announcer.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Announcer.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Announcer.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Announcer.D(1617080557566322L, 0L);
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
        Method method = Announcer.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Announcer.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Announcer.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = Announcer.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = Announcer.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Announcer.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Announcer.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Announcer.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Announcer.D(1617080557566322L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Announcer.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Announcer.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Announcer.D(1617080557566322L, 0L);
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
            if (c == 'O' || c == 'H' || c == '\u00fd' || c == 'G') {
                field = Announcer.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'O' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'H' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Announcer.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'j' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ce' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Announcer.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Announcer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Announcer.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Announcer.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Announcer.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

