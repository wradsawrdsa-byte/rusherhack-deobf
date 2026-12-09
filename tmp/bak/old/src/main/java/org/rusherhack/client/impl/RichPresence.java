/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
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
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_310;
import net.minecraft.class_5903;
import net.minecraft.class_7439;
import org.rusherhack.client.RusherhackImpl43;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.internal.EventRusherHack$Unload;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.impl.Rusherhack$6;
import org.rusherhack.client.impl.Rusherhack$12;
import org.rusherhack.client.impl.Rusherhack$18;
import org.rusherhack.client.impl.Rusherhack$24;
import org.rusherhack.client.impl.Rusherhack$67;
import org.rusherhack.client.impl.Rusherhack$90;
import org.rusherhack.client.impl.Rusherhack$107;
import org.rusherhack.client.impl.Rusherhack$109;
import org.rusherhack.client.impl.Rusherhack$116;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$153;
import org.rusherhack.client.impl.Rusherhack$206;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class RichPresence
extends ToggleableModule {
    private final Timer invoke66;
    private int field483;
    private final StringSetting field314;
    private final StringSetting method30;
    private final Rusherhack$6 field452;
    private final List<Rusherhack$6> A;
    private final BooleanSetting D;
    private final NullSetting field421;
    private final NullSetting field133;
    private final StringSetting string53;
    private final Rusherhack$6 field327;
    private final EnumSetting<Rusherhack$206> field465;
    private final NumberSetting<Long> decode5;
    private int method32;
    private final NullSetting field259;
    private final NullSetting decode3;
    private int field409;
    private static final IPCClient field554;
    private final StringSetting field613;
    private final NullSetting v;
    private final Rusherhack$6 invoke25;
    private int field519;
    private final Rusherhack$6 field500;
    private final StringSetting invoke131;
    private static final String field94;
    private final StringSetting field240;
    private final Rusherhack$6 field485;
    private static final RichPresence.Builder invoke92;
    private long B;
    private final Timer field210;
    private final BooleanSetting invoke46;
    private final Rusherhack$6 field597;
    private final StringSetting field514;
    private final Rusherhack$6 field434;
    private final BooleanSetting field214;
    private final StringSetting field231;
    private final BooleanSetting field303;
    private final StringSetting invoke90;
    private final Rusherhack$6 invoke79;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Long[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    public RichPresence() {
        super(PlayerMessage.$("<enc:76577a33>"), PlayerMessage.$("<enc:50f572e8>"), ModuleCategory.CLIENT);
        long l = a ^ 0x3F7271E73E80L;
        long unused0 = 0x3718D6BBAF174251L ^ l;
        long unused1 = 0x1D04B594B049A548L ^ l;
        RichPresence module_17DEAA = this;
        long unused2 = 0x144DA509DD4249CAL ^ l;
        this.field465 = new EnumSetting<Rusherhack$206>(PlayerMessage.$("<enc:41d101d4>"), Rusherhack$206.BASIC);
        RichPresence module_17DEAA2 = this;
        long unused3 = 0x79A044B9C672BD17L ^ l;
        module_17DEAA.decode5 = new NumberSetting<Long>(PlayerMessage.$("<enc:6d8948b2>"), (long)RichPresence.d("z", (int)31997, (long)(0x261FCED7F8991E1AL ^ l)), (long)RichPresence.d("z", (int)13114, (long)(0x6BD0B9453E751DCL ^ l)), (long)RichPresence.d("z", (int)19034, (long)(0x59F21507D42D28BFL ^ l)));
        RichPresence module_17DEAA3 = this;
        long unused4 = 0x16720189D2D3F80AL ^ l;
        this.D = new BooleanSetting(PlayerMessage.$("<enc:17c158ca>"), 5 >> 2);
        RichPresence module_17DEAA4 = this;
        long unused5 = 0x24BFE5CA6F761E4FL ^ l;
        this.field214 = new BooleanSetting(PlayerMessage.$("<enc:7b601e55>"), (3 ^ 3) != 0);
        RichPresence module_17DEAA5 = this;
        long unused6 = 0x460BBA2B8B8600FAL ^ l;
        this.field259 = new NullSetting(PlayerMessage.$("<enc:26309e6f>")).setVisibility(() -> {
            long l = a ^ 0x1734CE2F30AEL;
            return ((Rusherhack$206)((Object)((Object)this.field465.getValue()))).equals((Object)Rusherhack$206.BASIC);
        });
        RichPresence module_17DEAA6 = this;
        long unused7 = 0x30B0F9B2B4A6137EL ^ l;
        module_17DEAA6.invoke46 = new BooleanSetting(PlayerMessage.$("<enc:1db8ec3>"), 3 >> 2);
        RichPresence module_17DEAA7 = this;
        long unused8 = 0x1A4400B7F059FFC7L ^ l;
        module_17DEAA6.decode3 = new NullSetting(PlayerMessage.$("<enc:1cc1813a>")).setVisibility(() -> {
            long l = a ^ 0x50E94F363FF7L;
            return ((Rusherhack$206)((Object)((Object)this.field465.getValue()))).equals((Object)Rusherhack$206.ADVANCED);
        });
        RichPresence module_17DEAA8 = this;
        RichPresence module_17DEAA9 = this;
        long unused9 = 0x30155B1B9AAD932CL ^ l;
        module_17DEAA9.field303 = new BooleanSetting(PlayerMessage.$("<enc:67a8a641>"), 3 >> 2);
        RichPresence module_17DEAA10 = this;
        long unused10 = 0x212913B541753797L ^ l;
        module_17DEAA8.field613 = new StringSetting(PlayerMessage.$("<enc:45c99f3d>"), "");
        RichPresence module_17DEAA11 = this;
        long unused11 = 0x66280A4D507CE5F0L ^ l;
        module_17DEAA10.method30 = new StringSetting(PlayerMessage.$("<enc:18b9acd1>"), "");
        RichPresence module_17DEAA12 = this;
        long unused12 = 0x3397ECD008675235L ^ l;
        module_17DEAA8.invoke131 = new StringSetting(PlayerMessage.$("<enc:86126ad>"), "");
        RichPresence module_17DEAA13 = this;
        long unused13 = 0x4CA8C9E5C4FF79D8L ^ l;
        module_17DEAA8.field421 = new NullSetting(PlayerMessage.$("<enc:2a59034e>"));
        RichPresence module_17DEAA14 = this;
        long unused14 = 0x5DB6DB34D9D31C1AL ^ l;
        long unused15 = 0x4CA8C9E5C4FF79D8L ^ l;
        module_17DEAA8.string53 = new StringSetting(PlayerMessage.$("<enc:2360414f>"), PlayerMessage.$("<enc:76eabed6>")).setNameVisible(5 >> 3);
        RichPresence module_17DEAA15 = this;
        long unused16 = 0x75C68A2896261474L ^ l;
        long unused17 = 0x34C4BDB8CAE2ACEAL ^ l;
        module_17DEAA8.field514 = new StringSetting(PlayerMessage.$("<enc:773faae8>"), PlayerMessage.$("<enc:159e8432>")).setNameVisible((3 & 4) != 0);
        RichPresence module_17DEAA16 = this;
        long unused18 = 0x105773DB5380E33CL ^ l;
        NullSetting nullSetting = new NullSetting(PlayerMessage.$("<enc:34d5d5f7>"));
        BooleanSetting booleanSetting = this.D;
        Objects.requireNonNull(booleanSetting);
        module_17DEAA8.v = nullSetting.setVisibility(booleanSetting::getValue);
        RichPresence module_17DEAA17 = this;
        RichPresence module_17DEAA18 = this;
        RichPresence module_17DEAA19 = this;
        RichPresence module_17DEAA20 = this;
        long unused19 = 0x4AF39CCEED95ECFBL ^ l;
        long unused20 = 0x515FFCE1E70DA83L ^ l;
        module_17DEAA20.field240 = new StringSetting(PlayerMessage.$("<enc:17eac1b5>"), PlayerMessage.$("<enc:1d88414a>")).setNameVisible(3 >> 2);
        RichPresence module_17DEAA21 = this;
        long unused21 = 0x5424EB4E9647485BL ^ l;
        long unused22 = 0x64D00DC46740B51FL ^ l;
        module_17DEAA19.field231 = new StringSetting(PlayerMessage.$("<enc:7cd6e9dd>"), PlayerMessage.$("<enc:6636e1dd>")).setNameVisible(3 >> 2);
        RichPresence module_17DEAA22 = this;
        long unused23 = 0x16F9D95FB077F747L ^ l;
        module_17DEAA21.field133 = new NullSetting(PlayerMessage.$("<enc:279063c7>"));
        RichPresence module_17DEAA23 = this;
        long unused24 = 0x4AF39CCEED95ECFBL ^ l;
        long unused25 = 0x5DF1D8450A67B53EL ^ l;
        module_17DEAA19.invoke90 = new StringSetting(PlayerMessage.$("<enc:784df46e>"), PlayerMessage.$("<enc:339e62bb>")).setNameVisible((2 & 5) != 0);
        RichPresence module_17DEAA24 = this;
        long unused26 = 0x5424EB4E9647485BL ^ l;
        long unused27 = 0x34C4BDB8CAE2ACEAL ^ l;
        module_17DEAA19.field314 = new StringSetting(PlayerMessage.$("<enc:6277551c>"), PlayerMessage.$("<enc:465d9cce>")).setNameVisible(5 >> 3);
        RichPresence module_17DEAA25 = this;
        module_17DEAA19.field210 = new Timer();
        RichPresence module_17DEAA26 = this;
        module_17DEAA19.invoke66 = new Timer();
        module_17DEAA18.method32 = -1;
        module_17DEAA18.field409 = -1;
        module_17DEAA17.field483 = 3 >> 1;
        module_17DEAA17.field519 = 3 >> 1;
        this.B = System.currentTimeMillis();
        RichPresence module_17DEAA27 = this;
        module_17DEAA27.A = new ArrayList<Rusherhack$6>();
        RichPresence module_17DEAA28 = this;
        long unused28 = 0x7E68FDB2DABDBCCDL ^ l;
        this.field434 = new Rusherhack$107(this, PlayerMessage.$("<enc:51a4feef>"));
        RichPresence module_17DEAA29 = this;
        long unused29 = 0x979DF25BEA7B5ECL ^ l;
        this.field452 = new Rusherhack$90(this, PlayerMessage.$("<enc:11efc5da>"));
        RichPresence module_17DEAA30 = this;
        long unused30 = 0x60FD694710B901FDL ^ l;
        this.invoke79 = new Rusherhack$116(this, PlayerMessage.$("<enc:4968bd4e>"));
        RichPresence module_17DEAA31 = this;
        long unused31 = 0x25A1E7C91B49262FL ^ l;
        this.field485 = new Rusherhack$18(this, PlayerMessage.$("<enc:6379f341>"));
        RichPresence module_17DEAA32 = this;
        long unused32 = 0x6C7C260545FF2B85L ^ l;
        this.field500 = new Rusherhack$12(this, PlayerMessage.$("<enc:155c2a47>"));
        RichPresence module_17DEAA33 = this;
        long unused33 = 0x5E402C2C5CF29082L ^ l;
        this.field327 = new Rusherhack$153(this, PlayerMessage.$("<enc:7a72fc23>"));
        RichPresence module_17DEAA34 = this;
        long unused34 = 0x709F344D91259BF5L ^ l;
        this.field597 = new Rusherhack$24(this, PlayerMessage.$("<enc:767cacee>"));
        RichPresence module_17DEAA35 = this;
        long unused35 = 0x484FD792042BE259L ^ l;
        this.invoke25 = new Rusherhack$67(this, PlayerMessage.$("<enc:5a33ba9b>"));
        Setting[] settingArray = new Setting[3 >> 1];
        settingArray[2 & 5] = this.field214;
        RichPresence.e("Z", (Object)this.D, (Object)settingArray, (long)1824394635765658265L, (long)l);
        Setting[] settingArray2 = new Setting[3 >> 1];
        settingArray2[3 >> 2] = this.invoke46;
        RichPresence.e("Z", (Object)this.field259, (Object)settingArray2, (long)1824394635765658265L, (long)l);
        Setting[] settingArray3 = new Setting[4];
        settingArray3[3 ^ 3] = this.field303;
        settingArray3[2 ^ 3] = this.field421;
        settingArray3[2] = this.v;
        settingArray3[3] = this.field133;
        RichPresence.e("Z", (Object)this.decode3, (Object)settingArray3, (long)1824394635765658265L, (long)l);
        Setting[] settingArray4 = new Setting[3];
        settingArray4[5 >> 3] = this.field613;
        settingArray4[5 >> 2] = this.method30;
        settingArray4[2] = this.invoke131;
        RichPresence.e("Z", (Object)this.field303, (Object)settingArray4, (long)1824394635765658265L, (long)l);
        Setting[] settingArray5 = new Setting[2];
        settingArray5[3 & 4] = this.string53;
        settingArray5[5 >> 2] = this.field514;
        RichPresence.e("Z", (Object)this.field421, (Object)settingArray5, (long)1824394635765658265L, (long)l);
        Setting[] settingArray6 = new Setting[2];
        settingArray6[5 >> 3] = this.field240;
        settingArray6[3 & 5] = this.field231;
        RichPresence.e("Z", (Object)this.v, (Object)settingArray6, (long)1824394635765658265L, (long)l);
        Setting[] settingArray7 = new Setting[2];
        settingArray7[2 & 5] = this.invoke90;
        settingArray7[4 ^ 5] = this.field314;
        RichPresence.e("Z", (Object)this.field133, (Object)settingArray7, (long)1824394635765658265L, (long)l);
        Setting[] settingArray8 = new Setting[5];
        settingArray8[3 >> 2] = this.field465;
        settingArray8[5 >> 2] = this.decode5;
        settingArray8[2] = this.D;
        settingArray8[3] = this.field259;
        settingArray8[4] = this.decode3;
        RichPresence.e("Z", (Object)this, (Object)settingArray8, (long)1827222383378327752L, (long)l);
        this.field68();
    }

    private String field459(String string) {
        String string2;
        block2: {
            Iterator<Rusherhack$6> iterator;
            long l = a ^ 0x473EC5CA4FDDL;
            Setting[] settingArray = Rusherhack$6.invoke63();
            RichPresence module_17DEAA = c_0737C0;
            Iterator<Rusherhack$6> iterator2 = iterator = module_17DEAA.A.iterator();
            while (true) {
                if (!iterator2.hasNext()) break;
                Rusherhack$6 c_0737C0 = iterator.next();
                string2 = string.replace(c_0737C0.field222(), c_0737C0.field275());
                if (settingArray != null) {
                    string = string2;
                    iterator2 = iterator;
                    continue;
                }
                break block2;
                break;
            }
            string2 = string;
        }
        return string2;
    }

    @Override
    public void onEnable() {
        long l = a ^ 0x3036C04EE4BBL;
        RichPresence module_17DEAA = this;
        try {
            module_17DEAA.B = System.currentTimeMillis();
            RichPresence.e("Z", (Object)field554, (Object)new DiscordBuild[3 >> 2], (long)-4366441554253190032L, (long)l);
            return;
        }
        catch (Throwable throwable) {
            RichPresence module_17DEAA2 = module_17DEAA;
            module_17DEAA2.toggle();
            long unused0 = 0x4D90477431D6EF92L ^ l;
            Object[] objectArray = new Object[4 ^ 5];
            objectArray[3 ^ 3] = throwable;
            RichPresence.e("Z", (Object)module_17DEAA2.getLogger(), (Object)PlayerMessage.$("<enc:4337cf96>"), (Object)objectArray, (long)-4366636040334137548L, (long)l);
            long unused1 = 0x3D1DA5FC287E2359L ^ l;
            RichPresence.e("Z", (Object)RichPresence.e("\u00ee", (long)-4367532052175263692L, (long)l), (long)-4367771919858038644L, (long)l).send(NotificationType.ERROR, (String)((Object)((NotificationType)((Object)PlayerMessage.$("<enc:50bf00c2>")))));
            return;
        }
    }

    @Subscribe
    private void string31(EventRusherHack$Unload object) {
        long l = a ^ 0x77B3FFB26BF0L;
        RichPresence module_17DEAA = object2;
        Object object2 = object;
        object = module_17DEAA;
        try {
            field554.close();
            return;
        }
        catch (Throwable throwable) {
            long unused0 = 0x1B24EB7B85987CC2L ^ l;
            Object[] objectArray = new Object[4 ^ 5];
            objectArray[3 >> 2] = throwable;
            RichPresence.e("Z", (Object)((Module)object).getLogger(), (Object)PlayerMessage.$("<enc:4d31ff3>"), (Object)objectArray, (long)5489272413055854719L, (long)l);
            return;
        }
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    @Override
    public void onDisable() {
        RichPresence module_17DEAA;
        long l = a ^ 0x1F9A3E6DE19AL;
        RichPresence module_17DEAA2 = this;
        try {
            field554.close();
            module_17DEAA = module_17DEAA2;
        }
        catch (Throwable throwable) {
            long unused0 = 0x582AEBB6F11AD462L ^ l;
            Object[] objectArray = new Object[3 >> 1];
            objectArray[5 >> 3] = throwable;
            RichPresence.e("Z", (Object)module_17DEAA2.getLogger(), (Object)PlayerMessage.$("<enc:12882698>"), (Object)objectArray, (long)-4159153399803928043L, (long)l);
            module_17DEAA = module_17DEAA2;
        }
        module_17DEAA.method32 = -1;
    }

    private void field68() {
        long l = a ^ 0xB8DB888DAC4L;
        RichPresence module_17DEAA = this;
        module_17DEAA.A.add(module_17DEAA.field434);
        RichPresence module_17DEAA2 = this;
        module_17DEAA2.A.add(module_17DEAA2.field452);
        RichPresence module_17DEAA3 = this;
        module_17DEAA3.A.add(module_17DEAA3.invoke79);
        RichPresence module_17DEAA4 = this;
        module_17DEAA4.A.add(module_17DEAA4.field485);
        RichPresence module_17DEAA5 = this;
        module_17DEAA5.A.add(module_17DEAA5.field500);
        RichPresence module_17DEAA6 = this;
        module_17DEAA6.A.add(module_17DEAA6.field327);
        RichPresence module_17DEAA7 = this;
        module_17DEAA7.A.add(module_17DEAA7.field597);
        RichPresence module_17DEAA8 = this;
        module_17DEAA8.A.add(module_17DEAA8.invoke25);
    }

    private String field467() {
        long l;
        block26: {
            RichPresence module_17DEAA;
            block27: {
                block28: {
                    class_310 class_3102;
                    Setting[] settingArray;
                    block24: {
                        block25: {
                            block22: {
                                String string;
                                block23: {
                                    boolean bl;
                                    block21: {
                                        l = a ^ 0x58C17E6BAECDL;
                                        settingArray = Rusherhack$6.invoke63();
                                        try {
                                            try {
                                                try {
                                                    bl = (Boolean)this.field303.getValue();
                                                    if (settingArray == null) break block21;
                                                    if (bl) {
                                                    }
                                                    break block22;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw RichPresence.a(class_1512);
                                                }
                                                string = (String)this.invoke131.getValue();
                                                if (settingArray != null) {
                                                }
                                                break block23;
                                            }
                                            catch (class_151 class_1513) {
                                                throw RichPresence.a(class_1513);
                                            }
                                            bl = string.isEmpty();
                                        }
                                        catch (class_151 class_1514) {
                                            throw RichPresence.a(class_1514);
                                        }
                                    }
                                    try {
                                        if (bl) break block22;
                                        RichPresence module_17DEAA2 = this;
                                        string = module_17DEAA2.field459((String)module_17DEAA2.invoke131.getValue());
                                    }
                                    catch (class_151 class_1515) {
                                        throw RichPresence.a(class_1515);
                                    }
                                }
                                return string;
                            }
                            try {
                                try {
                                    class_3102 = Globals.mc;
                                    if (settingArray == null) break block24;
                                    if (class_3102.field_1687 != null) break block25;
                                }
                                catch (class_151 class_1516) {
                                    throw RichPresence.a(class_1516);
                                }
                                RichPresence module_17DEAA3 = this;
                                return module_17DEAA3.field459((String)module_17DEAA3.field514.getValue());
                            }
                            catch (class_151 class_1517) {
                                throw RichPresence.a(class_1517);
                            }
                        }
                        class_3102 = Globals.mc;
                    }
                    try {
                        try {
                            try {
                                if (class_3102.field_1724 == null) break block26;
                                module_17DEAA = this;
                                if (settingArray != null) {
                                }
                                break block27;
                            }
                            catch (class_151 class_1518) {
                                throw RichPresence.a(class_1518);
                            }
                            if (module_17DEAA.method32 == -1) break block28;
                        }
                        catch (class_151 class_1519) {
                            throw RichPresence.a(class_1519);
                        }
                        RichPresence module_17DEAA4 = this;
                        return module_17DEAA4.field459((String)module_17DEAA4.field231.getValue());
                    }
                    catch (class_151 class_15110) {
                        throw RichPresence.a(class_15110);
                    }
                }
                module_17DEAA = this;
            }
            return module_17DEAA.field459((String)module_17DEAA.field314.getValue());
        }
        long unused0 = 0x6A263F5D4D65E2E9L ^ l;
        return PlayerMessage.$("<enc:5814fe43>");
    }

    private String string39() {
        long l;
        block26: {
            RichPresence module_17DEAA;
            block27: {
                block28: {
                    class_310 class_3102;
                    Setting[] settingArray;
                    block24: {
                        block25: {
                            block22: {
                                String string;
                                block23: {
                                    boolean bl;
                                    block21: {
                                        l = a ^ 0x271B8524448FL;
                                        settingArray = Rusherhack$6.invoke63();
                                        try {
                                            try {
                                                try {
                                                    bl = (Boolean)this.field303.getValue();
                                                    if (settingArray == null) break block21;
                                                    if (bl) {
                                                    }
                                                    break block22;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw RichPresence.a(class_1512);
                                                }
                                                string = (String)this.method30.getValue();
                                                if (settingArray != null) {
                                                }
                                                break block23;
                                            }
                                            catch (class_151 class_1513) {
                                                throw RichPresence.a(class_1513);
                                            }
                                            bl = string.isEmpty();
                                        }
                                        catch (class_151 class_1514) {
                                            throw RichPresence.a(class_1514);
                                        }
                                    }
                                    try {
                                        if (bl) break block22;
                                        RichPresence module_17DEAA2 = this;
                                        string = module_17DEAA2.field459((String)module_17DEAA2.method30.getValue());
                                    }
                                    catch (class_151 class_1515) {
                                        throw RichPresence.a(class_1515);
                                    }
                                }
                                return string;
                            }
                            try {
                                try {
                                    class_3102 = Globals.mc;
                                    if (settingArray == null) break block24;
                                    if (class_3102.field_1687 != null) break block25;
                                }
                                catch (class_151 class_1516) {
                                    throw RichPresence.a(class_1516);
                                }
                                RichPresence module_17DEAA3 = this;
                                return module_17DEAA3.field459((String)module_17DEAA3.string53.getValue());
                            }
                            catch (class_151 class_1517) {
                                throw RichPresence.a(class_1517);
                            }
                        }
                        class_3102 = Globals.mc;
                    }
                    try {
                        try {
                            try {
                                if (class_3102.field_1724 == null) break block26;
                                module_17DEAA = this;
                                if (settingArray != null) {
                                }
                                break block27;
                            }
                            catch (class_151 class_1518) {
                                throw RichPresence.a(class_1518);
                            }
                            if (module_17DEAA.method32 == -1) break block28;
                        }
                        catch (class_151 class_1519) {
                            throw RichPresence.a(class_1519);
                        }
                        RichPresence module_17DEAA4 = this;
                        return module_17DEAA4.field459((String)module_17DEAA4.field240.getValue());
                    }
                    catch (class_151 class_15110) {
                        throw RichPresence.a(class_15110);
                    }
                }
                module_17DEAA = this;
            }
            return module_17DEAA.field459((String)module_17DEAA.invoke90.getValue());
        }
        long unused0 = 0x2B17C566799F47BCL ^ l;
        return PlayerMessage.$("<enc:2c29aa59>");
    }

    @Subscribe
    private void method11(EventPacket$Receive object) {
        block20: {
            Object object2;
            Object object3;
            long l;
            block19: {
                boolean bl;
                block17: {
                    Setting[] settingArray;
                    block18: {
                        l = a ^ 0x779A6F9CBA90L;
                        settingArray = Rusherhack$6.invoke63();
                        RichPresence module_17DEAA = object3;
                        try {
                            if (!((Boolean)module_17DEAA.D.getValue()).booleanValue()) {
                                return;
                            }
                        }
                        catch (Throwable throwable) {
                            throw RichPresence.a(throwable);
                        }
                        object3 = ((EventPacket)object).getPacket();
                        try {
                            bl = object3 instanceof class_5903;
                            if (settingArray == null) break block17;
                            if (bl) {
                            }
                            break block18;
                        }
                        catch (Throwable throwable) {
                            throw RichPresence.a(throwable);
                        }
                        object3 = ChatUtils.stripFormatting(((class_5903)object3).comp_2280().getString());
                        long unused0 = 0x117C3C733B6DC015L ^ l;
                        if (((String)object3).startsWith(PlayerMessage.$("<enc:1b4f245>"))) {
                            try {
                                long unused1 = 0x2D4E0DB32E4518B4L ^ l;
                                module_17DEAA.method32 = Integer.parseInt(((String)object3).replaceAll(PlayerMessage.$("<enc:286e2387>"), ""));
                                return;
                            }
                            catch (Throwable throwable) {
                                module_17DEAA.method32 = -1;
                                return;
                            }
                        }
                        break block20;
                    }
                    object2 = object3 = ((EventPacket)object).getPacket();
                    try {
                        if (settingArray == null) break block19;
                        bl = object2 instanceof class_7439;
                    }
                    catch (Throwable throwable) {
                        throw RichPresence.a(throwable);
                    }
                }
                if (!bl) break block20;
                object2 = object3;
            }
            object = (class_7439)object2;
            if (Dimension.END.isLoaded()) {
                object3 = ChatUtils.stripFormatting(((class_7439)object).comp_763().getString().toLowerCase());
                try {
                    long unused2 = 0x747F6E279180B716L ^ l;
                    if (!((String)object3).contains(PlayerMessage.$("<enc:242b48ef>"))) {
                        module_17DEAA.method32 = -1;
                        return;
                    }
                    break block20;
                }
                catch (Throwable throwable) {
                    throw RichPresence.a(throwable);
                }
            }
            module_17DEAA.method32 = -1;
        }
    }

    @Subscribe(stage=Stage.PRE)
    private void invoke30(EventUpdate object) {
        Object object2;
        block4: {
            block5: {
                long l = a ^ 0x46983789E816L;
                Setting[] settingArray = Rusherhack$6.invoke63();
                RichPresence module_17DEAA = object3;
                Object object3 = object;
                object = module_17DEAA;
                try {
                    try {
                        object2 = object;
                        if (settingArray == null) break block4;
                        if (((RichPresence)object2).field210.passed(((Long)((RichPresence)object2).decode5.getValue()).longValue())) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw RichPresence.a(class_1512);
                    }
                    return;
                }
                catch (class_151 class_1513) {
                    throw RichPresence.a(class_1513);
                }
            }
            RusherhackImpl43.field33.execute(() -> {
                block58: {
                    CallSite callSite;
                    long l;
                    block57: {
                        Object object;
                        CallSite callSite2;
                        RichPresence module_17DEAA;
                        CallSite callSite3;
                        block56: {
                            RichPresence module_17DEAA2;
                            block54: {
                                CallSite callSite4;
                                block52: {
                                    block53: {
                                        RichPresence module_17DEAA3;
                                        Object object2;
                                        block62: {
                                            RichPresence module_17DEAA4;
                                            block48: {
                                                block49: {
                                                    CallSite callSite5;
                                                    block50: {
                                                        block51: {
                                                            block44: {
                                                                RichPresence module_17DEAA5;
                                                                CallSite callSite6;
                                                                block45: {
                                                                    block43: {
                                                                        l = a ^ 0x5B6F18251C5FL;
                                                                        callSite3 = RichPresence.e("$", (long)4289076692276381747L, (long)l);
                                                                        module_17DEAA = object2;
                                                                        try {
                                                                            if (RichPresence.e("n", (Object)RichPresence.e("\u00ee", (long)4301386610241729893L, (long)l), (long)4305085324633072720L, (long)l) == null) {
                                                                                RichPresence module_17DEAA6 = module_17DEAA;
                                                                                RichPresence.e("\u00c1", (Object)module_17DEAA6, (int)-1, (long)4304309106571986062L, (long)l);
                                                                                RichPresence.e("\u00c1", (Object)module_17DEAA6, (int)-1, (long)4291115843581538143L, (long)l);
                                                                            }
                                                                        }
                                                                        catch (Throwable throwable) {
                                                                            throw RichPresence.e("$", (Object)throwable, (long)4288755823029439076L, (long)l);
                                                                        }
                                                                        callSite6 = RichPresence.e("n", (Object)module_17DEAA, (long)4291115843581538143L, (long)l);
                                                                        if (callSite3 == null) break block43;
                                                                        try {
                                                                            block59: {
                                                                                if (callSite6 == -1) break block44;
                                                                                break block59;
                                                                                try {} catch (Throwable throwable) {
                                                                                    throw RichPresence.e("$", (Object)throwable, (long)4288755823029439076L, (long)l);
                                                                                }
                                                                            }
                                                                            callSite6 = RichPresence.e("Z", (Object)((Boolean)((Object)RichPresence.e("Z", (Object)RichPresence.e("n", (Object)module_17DEAA, (long)4303892845995851534L, (long)l), (long)4305311399003952425L, (long)l))), (long)4290892880854207153L, (long)l);
                                                                        }
                                                                        catch (Throwable throwable) {
                                                                            throw RichPresence.e("$", (Object)throwable, (long)4288755823029439076L, (long)l);
                                                                        }
                                                                    }
                                                                    if (callSite3 == null) break block45;
                                                                    try {
                                                                        block60: {
                                                                            if (callSite6 == false) break block44;
                                                                            break block60;
                                                                            try {} catch (Throwable throwable) {
                                                                                throw RichPresence.e("$", (Object)throwable, (long)4288755823029439076L, (long)l);
                                                                            }
                                                                        }
                                                                        callSite6 = RichPresence.e("Z", (Object)RichPresence.e("n", (Object)module_17DEAA, (long)4302395985206729512L, (long)l), (double)((double)RichPresence.e("Z", (Object)RichPresence.e("\u00ee", (long)4287858597548258242L, (long)l), (long)1L, (long)4304599236372222455L, (long)l)), (long)4291311197984017521L, (long)l);
                                                                    }
                                                                    catch (Throwable throwable) {
                                                                        throw RichPresence.e("$", (Object)throwable, (long)4288755823029439076L, (long)l);
                                                                    }
                                                                }
                                                                if (callSite6 == false) break block44;
                                                                try {
                                                                    Object object3;
                                                                    RichPresence module_17DEAA7;
                                                                    block46: {
                                                                        block47: {
                                                                            object2 = RichPresence.e("$", (long)4287493982987630464L, (long)l);
                                                                            RichPresence module_17DEAA8 = module_17DEAA;
                                                                            module_17DEAA7 = module_17DEAA8;
                                                                            object3 = RichPresence.e("Z", (Object)((Boolean)((Object)RichPresence.e("Z", (Object)RichPresence.e("n", (Object)module_17DEAA8, (long)4290860591471277376L, (long)l), (long)4305311399003952425L, (long)l))), (long)4290892880854207153L, (long)l);
                                                                            if (callSite3 == null) break block46;
                                                                            try {
                                                                                block61: {
                                                                                    if (object3 == false) break block47;
                                                                                    break block61;
                                                                                    try {} catch (Throwable throwable) {
                                                                                        throw RichPresence.e("$", (Object)throwable, (long)4288755823029439076L, (long)l);
                                                                                    }
                                                                                }
                                                                                object3 = object2[3 & 5];
                                                                                break block46;
                                                                            }
                                                                            catch (Throwable throwable) {
                                                                                throw RichPresence.e("$", (Object)throwable, (long)4288755823029439076L, (long)l);
                                                                            }
                                                                        }
                                                                        object3 = object2[3 >> 2];
                                                                    }
                                                                    RichPresence.e("\u00c1", (Object)module_17DEAA7, (int)object3, (long)4304309106571986062L, (long)l);
                                                                    module_17DEAA5 = module_17DEAA;
                                                                }
                                                                catch (Throwable throwable) {
                                                                    Object[] objectArray = new Object[5 >> 2];
                                                                    objectArray[5 >> 3] = throwable;
                                                                    RichPresence.e("Z", (Object)RichPresence.e("Z", (Object)module_17DEAA, (long)4291193190515203268L, (long)l), (Object)RichPresence.e("$", (Object)RichPresence.c("s", (int)15646, (long)(0x3CA5AE2CFDC719EL ^ l)), (long)4304985190399688905L, (long)l), (Object)objectArray, (long)4290971653108935497L, (long)l);
                                                                    module_17DEAA5 = module_17DEAA;
                                                                }
                                                                RichPresence.e("Z", (Object)RichPresence.e("n", (Object)module_17DEAA5, (long)4302395985206729512L, (long)l), (long)4288027337589599053L, (long)l);
                                                            }
                                                            object2 = RichPresence.e("$", (Object)RichPresence.c("s", (int)9206, (long)(0x10AE7FE7B022EF68L ^ l)), (long)4304985190399688905L, (long)l);
                                                            try {
                                                                try {
                                                                    try {
                                                                        module_17DEAA4 = module_17DEAA;
                                                                        if (callSite3 == null) break block48;
                                                                        if (RichPresence.e("Z", (Object)((Object)((Rusherhack$206)((Object)((Object)RichPresence.e("Z", (Object)RichPresence.e("n", (Object)module_17DEAA4, (long)4301446866491751364L, (long)l), (long)4305311399003952425L, (long)l))))), (Object)RichPresence.e("\u00ee", (long)4302996588306011050L, (long)l), (long)4302601572492053744L, (long)l) == false) break block49;
                                                                    }
                                                                    catch (Throwable throwable) {
                                                                        throw RichPresence.e("$", (Object)throwable, (long)4288755823029439076L, (long)l);
                                                                    }
                                                                    callSite5 = RichPresence.e("\u00ee", (long)4301386610241729893L, (long)l);
                                                                    if (callSite3 == null) break block50;
                                                                }
                                                                catch (Throwable throwable) {
                                                                    throw RichPresence.e("$", (Object)throwable, (long)4288755823029439076L, (long)l);
                                                                }
                                                                if (RichPresence.e("n", (Object)callSite5, (long)4305085324633072720L, (long)l) != null) break block51;
                                                            }
                                                            catch (Throwable throwable) {
                                                                throw RichPresence.e("$", (Object)throwable, (long)4288755823029439076L, (long)l);
                                                            }
                                                            callSite2 = RichPresence.e("$", (Object)RichPresence.c("s", (int)22812, (long)(0x62F8CDDB3C7315B2L ^ l)), (long)4304985190399688905L, (long)l);
                                                            object = RichPresence.e("$", (Object)RichPresence.c("s", (int)23809, (long)(0x206232BA096D11B7L ^ l)), (long)4304985190399688905L, (long)l);
                                                            module_17DEAA3 = module_17DEAA;
                                                            break block62;
                                                        }
                                                        callSite5 = RichPresence.e("\u00ee", (long)4301386610241729893L, (long)l);
                                                    }
                                                    if (RichPresence.e("Z", (Object)callSite5, (long)4289293862224879297L, (long)l) != null) {
                                                        Object object4;
                                                        callSite2 = RichPresence.e("$", (Object)RichPresence.c("s", (int)12381, (long)(0x16E694F02CD87CC5L ^ l)), (long)4304985190399688905L, (long)l);
                                                        try {
                                                            object4 = RichPresence.e("Z", (Object)((Boolean)((Object)RichPresence.e("Z", (Object)RichPresence.e("n", (Object)module_17DEAA, (long)4304565861282743602L, (long)l), (long)4305311399003952425L, (long)l))), (long)4290892880854207153L, (long)l) != false ? (String)((Object)"On ") + (String)((Object)RichPresence.e("n", (Object)RichPresence.e("Z", (Object)RichPresence.e("\u00ee", (long)4301386610241729893L, (long)l), (long)4289293862224879297L, (long)l), (long)4290379214756282914L, (long)l)) : "";
                                                        }
                                                        catch (Throwable throwable) {
                                                            throw RichPresence.e("$", (Object)throwable, (long)4288755823029439076L, (long)l);
                                                        }
                                                        object = object4;
                                                        module_17DEAA3 = module_17DEAA;
                                                    } else {
                                                        callSite2 = RichPresence.e("$", (Object)RichPresence.c("s", (int)31474, (long)(0x218F14462CDE3640L ^ l)), (long)4304985190399688905L, (long)l);
                                                        object = RichPresence.e("$", (Object)RichPresence.c("s", (int)17040, (long)(0x34C4D9A5A3208E35L ^ l)), (long)4304985190399688905L, (long)l);
                                                        module_17DEAA3 = module_17DEAA;
                                                    }
                                                    break block62;
                                                }
                                                module_17DEAA4 = module_17DEAA;
                                            }
                                            module_17DEAA3 = module_17DEAA4;
                                            callSite2 = RichPresence.e("Z", (Object)module_17DEAA4, (long)4304133044703306628L, (long)l);
                                            object = RichPresence.e("Z", (Object)module_17DEAA4, (long)4305101610733162319L, (long)l);
                                        }
                                        try {
                                            try {
                                                try {
                                                    callSite4 = RichPresence.e("Z", (Object)((Boolean)((Object)RichPresence.e("Z", (Object)RichPresence.e("n", (Object)module_17DEAA3, (long)4290517304950601712L, (long)l), (long)4305311399003952425L, (long)l))), (long)4290892880854207153L, (long)l);
                                                    if (callSite3 == null) break block52;
                                                    if (callSite4 == false) break block53;
                                                }
                                                catch (Throwable throwable) {
                                                    throw RichPresence.e("$", (Object)throwable, (long)4288755823029439076L, (long)l);
                                                }
                                                callSite4 = RichPresence.e("Z", (String)((Object)RichPresence.e("Z", (Object)RichPresence.e("n", (Object)module_17DEAA, (long)4288644997651174862L, (long)l), (long)4305311399003952425L, (long)l)), (long)4289641210022548766L, (long)l);
                                                if (callSite3 == null) break block52;
                                            }
                                            catch (Throwable throwable) {
                                                throw RichPresence.e("$", (Object)throwable, (long)4288755823029439076L, (long)l);
                                            }
                                            if (callSite4 != false) break block53;
                                        }
                                        catch (Throwable throwable) {
                                            throw RichPresence.e("$", (Object)throwable, (long)4288755823029439076L, (long)l);
                                        }
                                        object2 = (String)((Object)RichPresence.e("Z", (Object)RichPresence.e("n", (Object)module_17DEAA, (long)4288644997651174862L, (long)l), (long)4305311399003952425L, (long)l));
                                    }
                                    try {
                                        module_17DEAA2 = module_17DEAA;
                                        if (callSite3 == null) break block54;
                                        callSite4 = RichPresence.e("n", (Object)module_17DEAA2, (long)4291115843581538143L, (long)l);
                                    }
                                    catch (Throwable throwable) {
                                        throw RichPresence.e("$", (Object)throwable, (long)4288755823029439076L, (long)l);
                                    }
                                }
                                try {
                                    block55: {
                                        try {
                                            if (callSite4 == -1) break block55;
                                            RichPresence module_17DEAA9 = module_17DEAA;
                                            RichPresence.e("\u00c1", (Object)module_17DEAA9, (int)RichPresence.e("n", (Object)module_17DEAA9, (long)4304309106571986062L, (long)l), (long)4301764565271671483L, (long)l);
                                            RichPresence.e("\u00c1", (Object)module_17DEAA9, (int)RichPresence.e("n", (Object)module_17DEAA9, (long)4291115843581538143L, (long)l), (long)4304512864558153626L, (long)l);
                                            if (callSite3 != null) break block56;
                                        }
                                        catch (Throwable throwable) {
                                            throw RichPresence.e("$", (Object)throwable, (long)4288755823029439076L, (long)l);
                                        }
                                    }
                                    module_17DEAA2 = module_17DEAA;
                                }
                                catch (Throwable throwable) {
                                    throw RichPresence.e("$", (Object)throwable, (long)4288755823029439076L, (long)l);
                                }
                            }
                            int n = 3 >> 1;
                            RichPresence.e("\u00c1", (Object)module_17DEAA2, (int)n, (long)4304512864558153626L, (long)l);
                            RichPresence.e("\u00c1", (Object)module_17DEAA2, (int)n, (long)4301764565271671483L, (long)l);
                        }
                        try {
                            try {
                                RichPresence module_17DEAA10 = module_17DEAA;
                                RichPresence.e("Z", (Object)RichPresence.e("Z", (Object)RichPresence.e("Z", (Object)RichPresence.e("Z", (Object)RichPresence.e("Z", (Object)RichPresence.e("\u00ee", (long)4303590756350738704L, (long)l), (Object)callSite2, (long)4287933103392826857L, (long)l), (Object)object, (long)4301952366861920190L, (long)l), (Object)object2, (Object)RichPresence.e("\u00ee", (long)4302775518013383869L, (long)l), (long)4303776575199636761L, (long)l), (Object)RichPresence.e("$", (Object)RichPresence.c("s", (int)27784, (long)(0x65D297EA6DEC2018L ^ l)), (long)4304985190399688905L, (long)l), (int)RichPresence.e("n", (Object)module_17DEAA10, (long)4304512864558153626L, (long)l), (int)RichPresence.e("n", (Object)module_17DEAA10, (long)4301764565271671483L, (long)l), (int)(3 & 4), (long)4289831483698756454L, (long)l), (long)RichPresence.e("n", (Object)module_17DEAA, (long)4289139643896039898L, (long)l), (long)4301865997828035678L, (long)l);
                                callSite = RichPresence.e("\u00ee", (long)4288112530827700783L, (long)l);
                                if (callSite3 == null) break block57;
                                if (RichPresence.e("Z", (Object)RichPresence.e("Z", (Object)callSite, (long)4287788534210088757L, (long)l), (Object)RichPresence.e("\u00ee", (long)4288391770070784628L, (long)l), (long)4290292372574754623L, (long)l) == false) break block58;
                            }
                            catch (Throwable throwable) {
                                throw RichPresence.e("$", (Object)throwable, (long)4288755823029439076L, (long)l);
                            }
                            callSite = RichPresence.e("\u00ee", (long)4288112530827700783L, (long)l);
                        }
                        catch (Throwable throwable) {
                            throw RichPresence.e("$", (Object)throwable, (long)4288755823029439076L, (long)l);
                        }
                    }
                    RichPresence.e("Z", (Object)callSite, (Object)RichPresence.e("Z", (Object)RichPresence.e("\u00ee", (long)4303590756350738704L, (long)l), (long)4290136813683470908L, (long)l), (long)4291546507102746838L, (long)l);
                }
            });
            object2 = object;
        }
        ((RichPresence)object2).field210.reset();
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7719;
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
                throw new RuntimeException("org/rusherhack/client/impl/RichPresence", exception);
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
            RichPresence.c[n2] = RichPresence.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RichPresence.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/RichPresence" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7BA7;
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
                throw new RuntimeException("org/rusherhack/client/impl/RichPresence", exception);
            }
            long l4 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[2] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            RichPresence.g[n2] = l4;
        }
        return g[n2];
    }

    private static long d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = RichPresence.d(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RichPresence" + " : " + string + " : " + methodType.toString(), exception);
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
        RichPresence.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "B\u007f1<7A\\w+sU][j";
        objectArray[1] = "!TR_H'*[C\u0010))!PGJ";
        objectArray[2] = Boolean.TYPE;
        RichPresence.k[2] = "java/lang/Boolean";
        objectArray[3] = "U\u0013QxeZI\tS$\u007fNY\n\u00185{F_\u000fBx~BJ\r\u0018\u032b";
        objectArray[4] = "8F\u001fJ7\f$\\\u001d\u0016-\u00184_V\u0007)\u00102Z\fJ,\u0014'XV\u023d";
        objectArray[5] = "r\u0019\u000emZ\u0012n\u0003\f1@\u0006~\u0000G D\u000ex\u0005\u001dmI\u0017tE\u001c7A\u000bnE\u0006!B\u0002~\u001f\u001aml\u000ep\u000e\u00070A\bs";
        objectArray[6] = "&op#\u001aL&og\u007f\u0016C<$ga\u0016V;U39D\u001c";
        objectArray[7] = "X#0\u0003W<X#'_[3Bh'A[&E\u0019v\u0018\fd";
        objectArray[8] = "D\u001fVm>\bX\u0005T1$\u001cH\u0006\u001f #\u000fNCB&8\tB\u0003Vm\u000e\u0012D\u0001T\"\".N\u0019E*\"\u001a";
        objectArray[9] = "\u0001Ij!\u0010x\u001dSh}\nl\rP#l\r\u007f\u000b\u0015~j\u0016y\u0007Uj!1h\u001aOda\u0005";
        objectArray[10] = "\u001fq4\u001b4b\u0014~%TIz\u0007y,\u001d";
        objectArray[11] = "'\u0007\u0014)|\u001e\u000e>\b3~B\u0014*\u001805S\u00139\u001euhU\b?\u00125|\u001e/.\u000f/r^\u001bp";
        objectArray[12] = "P#f>6wL9db,c\\:/s(kZ?u>%rV\u007ftd-nL\u007fnr.g\\%r>\u0014n^(db\tgL\"`w!";
        objectArray[13] = "\tOV)*\u0018\u0015UTu0\f\u0005V\u001fd4\u0004\u0003SE)9\u001d\u000f\u0013Tq=\u0003\u0012N\u001fi=\u0019\u0011RClv(\u0010X_s\b\f\u0005VTs";
        objectArray[14] = "\u000b0?H\u0011\u000f\u000b0(\u0014\u001d\u0000\u0011{(\n\u001d\u0015\u0016\nySEP";
        objectArray[15] = Integer.TYPE;
        RichPresence.k[15] = "java/lang/Integer";
        objectArray[16] = "Z8/0\u0000QQ7>\u007flR_5<0@";
        objectArray[17] = "\u001fjZR\u0012\\\u0014eK\u001d\u007fX\u0014y\u007fVME\u0010eOV";
        objectArray[18] = "A.\r\u0014]pJ!\u001c['tY \f\u0014\u0011pN";
        objectArray[19] = "\u001f\f04w|\u0014\u0003!{\u0010~\u0001\b!0+";
        objectArray[20] = "{p-\u0001UCgj/]OWwidLK_ql>\u0001FF},?[NZg,\tGFBAv#CT";
        objectArray[21] = "Y^\u0015[4<Y^\u0002\u000783C\u0015\u0002\u00198&DdTLif";
        objectArray[22] = Long.TYPE;
        RichPresence.k[22] = "java/lang/Long";
        objectArray[23] = ";\u0016 m-?;\u001671!0!]7/!%&,grp";
        objectArray[24] = "@\u000456<B@\u0004\"j0MZO\"t0X]>w,c";
        objectArray[25] = ">\t9 0&:\u0014;}2i9\u000f'm559\u000f$mt\u000e\r%\u0017b3\"3\u0012";
        objectArray[26] = "apg\u0012r8emeOpwfvy_w+fvz_6<lkcHq<q1XU{1RmoO}7az";
        objectArray[27] = Void.TYPE;
        RichPresence.k[27] = "java/lang/Void";
        objectArray[28] = "\u001f[\u000e\u0001$\u0007\u0003A\f]>\u0013\u0013BGL:\u001b\u0015G\u001d\u00017\u0002\u0019\u0007\u000fJ7\u0006\u0005[\f\u0001;\u001d\u0014\\\u0005Jx?\u001fM\u001cC3";
        objectArray[29] = "bJkQV&~Pi\rL2nS\"\u001cK!h\u0016`\u0010C4dVkQm\u001fb_k\u001aV";
        objectArray[30] = "ae:OL]}\u007f8\u0013VIm|s\u0002QZk9(\u0015WD}9\t\bSM|";
        objectArray[31] = Double.TYPE;
        RichPresence.k[31] = "java/lang/Double";
        objectArray[32] = "Xzj $lXz}|(cB1}b(vE@(=q";
        objectArray[33] = "L\r>7RfP\u0017<kHr@\u0014wzOaFQ*|TgJ\u0011>7sgQ\u00167~svW\u000b0wG";
        objectArray[34] = "\u0017\u001e8_w*\t\u0016\"\u0010:0\u0013\u001c;L+:\u0013\u000b`j02\u0018* W-";
        objectArray[35] = "qtWV#\u000emnU\n9\u001a}m\u001e\u001b=\u0012{hDV\u0408";
        objectArray[36] = "S[/v%sWF-+'<T]1; `T]2;aw^@+,&wC\u001a21?w\u001ed+(*ADU6-<";
        objectArray[37] = "\u0004UC,`n\u0018OApzz\bL\na}i\u000e\tHmu|\u0002IC,[W\u0004@";
        objectArray[38] = "\u0001S;1\t5ts0>\u0018z\u0015};5\u001c a";
        objectArray[39] = "\u0003]&|\u000b|\u001fG$ \u0011h\u000fDo1\u0015`\tA5|\u0010d\u001cCo\u038a";
        objectArray[40] = "\u001f\u0005|\u001aa8\u001b\u0018~Gcw\u0018\u0003bWd+\u0018\u0003aW%<\u0012\u001ex@b<\u000fDC]h1,\u0018tGn7\u001f\u000f5v~0\u0010\u000etF";
        objectArray[41] = "*\u00181\n:\u00006\u00023V \u0014&\u0001xG'\u0007 D%A<\u0001,\u00041\n\r\u001b0\u0007\u0005A<\u0001,\u00041";
        objectArray[42] = "@\u0006\t[Gx\\\u001c\u000b\u0007]lL\u001f@\u0016YdJ\u001a\u001a[\\`_\u0018@\u03a7";
        objectArray[43] = "fP";
        objectArray[44] = "\u001d(X=\u0019Z\u00012Za\u0003N\u00111\u0011p\u0007F\u00174K=\n_\u001btx\u007f\u0004M\u00136L";
        objectArray[45] = "\u0001dlW\u0006\u0015(]pM\u0004I2I`NOX5Zf\u000b\u0012^.\\jK\u0006\u0015\tMwQ\bU=\u0013";
        objectArray[46] = "H1}Y~`V9g\u0016\u001fwH5hL#";
        objectArray[47] = "/6P\u001cNa\u0006\u000fL\u0006L=\u001c\u001b\\\u0005\u0007,\u001b\bZ@Z*\u0000\u000eV\u0000Na'\u001fK\u001a@!\u0013A";
        objectArray[48] = "{\u0017\u0001&]'g\r\u0003zG3w\u000eHk@ qK\u0015m[&}\u000b\u0001&a'x\t5m[&}\u000b\u0001";
        objectArray[49] = "V^jHI\u0018JDh\u0014S\fZG#\u0005W\u0004\\ByHZ\u001dP\u0002k\u0003Z\u0019L^hHV\u0002]Ya\u0003\u0015 VHx\n^.XXh\u0001T\u001f@";
        objectArray[50] = "RS\u0003daRY\\\u0012+\u001cGKF\u0010h";
        objectArray[51] = "R\u0002x\u0018v^L\nbW>^V\u0000z\u00107E\u0016!a\u00164NY\r]\f([T\nk\u000b";
        objectArray[52] = "Z3%4\u0017CF)'h\rWV*ly\nDPo1\u007f\u0011B\\/%4+CX#'h6SA5+t\u0002";
        objectArray[53] = "6B\u0014=_2=M\u0005r=12D";
        objectArray[54] = "0(>]2s,2<\u0001(g<1w\u0010/t:t7\u001c4o93:\u00124o04w=/r6<0\u0010!r657'9v:";
        objectArray[55] = "Me9r>68E2}/yYK9v+#-";
        objectArray[56] = "P\tN \\xL\u0013L|Fl\\\u0010\u0007mBdZ\u0015] \u0471";
        objectArray[57] = "4\n\u0010y\u000f\u000b(\u0010\u0012%\u0015\u001f8\u0013Y4\u0011\u0017>\u0016\u0003y\u0014\u0013+\u0014Y\u02fc";
        objectArray[58] = "H\rN\u0016z\u001fT\u0017LJ`\u000bD\u0014\u0007[d\u0003B\u0011]\u0016i\u001aNQO]i\u001eR\rL\u0016e\u0005C\nE]&>H\u0018NTm\u000bE\u0013Lug\u000eR\u0013L";
        objectArray[59] = "\u001e>E\u0015\"G\u0002$GI8S\u0012'\fX<[\u0014\"V\u00151B\u0018bQB#F\u0014!\fr\u001e]\u0005%DR3S\u0005%MU\u001dS\u001f-E^\"";
        objectArray[60] = "QrMNDO`_ISF\u0012b\u0010JHZ\u0002eLJHY\u0002$[@U@\u0015c[]\u000fm\by]ASM#\u007fWBE\u0012";
        objectArray[61] = "\u001b\u0010\u0010\t`f\u0005\u0018\nF\u0007g\u0014\u0003\u0007\u001c!a";
        objectArray[62] = "\u000fI^\\S\u0012\u0003A_\u0017\u001a\u001a\u001fI]\\~\u000e\u0003Hr\u0000F\u001c\u0015";
        objectArray[63] = "\b58nE9\u0004=9%\f1\u00185;nh%\u00044\u0010,G;\u000e4!";
        objectArray[64] = "\u000f3\\,=\u001a\u0003;]gt\u0012\u001f3_,\u0010\u0006\u00032~`0\u0010\u000f(";
        objectArray[65] = "YOC\u0005:v]RAX89^I]H?e^I^H~^jcbB#c_NKY";
        objectArray[66] = "3(~?}f3(icqi)ci}q|.\u0012=%&";
        objectArray[67] = ")e^mhi7mD\"%s-g]~4y-p\u0006I>y q\\c4O&v^e%y";
        objectArray[68] = "|yO\fv\u0019wv^C\n\u0000xvX\u000f4\u0010";
        objectArray[69] = "|\u007f ~m*`e\"\"w>pfi3s6vc3~\u014b";
        objectArray[70] = "b'Lb?>bt\u001beD/0)xz.\u001d19_f\")'E\\y9?75Mb:(\\$_c<y1z_==F";
        objectArray[71] = "\u0013F&\u0004>%M\u0007zJ\\d\u001e_ra=t\u0013adV'r\u0015Rs;=#HIaBex\u000e\u0005\u001eZ {\u000b\u0006s\u0004 %\n9";
        objectArray[72] = "(\u001cOT\u0002%,\u0012\rS=%'\rqIR%'\u000b5MZ&$OX\u0014^!+q";
        objectArray[73] = "nY\u0014\u0017\u000fjo\u001cN\u0019f\u027dTIML\u0014i4Q\u0016\u000fV";
        objectArray[74] = "5\u007f(o3358)dS*89kp?R5</{=1n=owSk,y/t2n(&u\u001d";
        objectArray[75] = "\u0003Q`ht\u001f\u0002\u0014:f\u001d\u02549M8t-\u0016[U{wp";
        objectArray[76] = "=6Z\u001f1fj']OKm0?\u0000\u0013\"a\t1\u0000\u0003&\u0007n%_A\"fk!\u0000\u001bK";
        objectArray[77] = "\u0011t&It8\u00101|G\u001d\u01a1+34V|n\u001br,D-";
        objectArray[78] = "m\u0000>\u001b\b\u001f8Lh\u001bl\nhDx\u001a-\u0014}><\u001d\u0001\nk^f\n\u0007N\u0001T9M\u001e\u0016aLb\u000e\\r";
        objectArray[79] = "\"\u001d$/Xu;]$)`j3\u001e~O_\u007f7\u001cr/\u0005h1X\u0018vZ('\ry=\tt'T\u0018.\u001cq\"[up\u001c/#d";
        objectArray[80] = "dp\r>\u0017\u001fe5W0~\u0181^nSg\f\u0018?n\u0014f\u0007";
        objectArray[81] = "\u0007fq\t\u0016nP4,T\u001b\u0005\u00e4\ry\u0002G}\\j<\u0011\u0019}\u0007";
        objectArray[82] = "8QR{`Ly\u000bO #(L2y\u0004\u000b(8QR{`Ly\u000bO #";
        objectArray[83] = "\u0005\u0004\f--|\u0000\u0011QtD\u0252>R^x<i^\bI~x\u0003";
        objectArray[84] = "(A#&\t\u000f<Z5&y]&]?$.\bx\u000ebHFY*H1(\u001cN,\f";
        objectArray[85] = "v%V\u0007^\u001adt@\u0003&\u0010w2T\\]}7tMX\u001e\u0012|\u007fW\u0002&Dst\u0002QGAw+X8";
        objectArray[86] = "0$ok\u000f*1a5ef\u02cc\nc}t\u0007|:\"efV";
        objectArray[87] = "\u001d3b\u000b\n'J\"e[p8\u001e9!\u00077(wd!QO/\u0016a%\u000e\u0015F\u001d3b\u000b\n'J\"e[p";
        objectArray[88] = "\u0005#;\u0011vx_4=U\u001cbW12\u0000wus-2i#rW1<\tyeQuVVvuB#6\fas\u0006Ii\u0003q`P)3\u0014w$:";
        objectArray[89] = "\u000f=\u001dYCGU*\u001b\u001d)[W\u0013\u0017^D]{>\u000bL)\u0018Z:\bKIBM<L!";
        objectArray[90] = "\u007f\u0019?P\u0014SwD>_\u0010k/E4x\u0017\f>D\"\\\u001ckyC5X\u0007\u000b#T3\u001cmT,D J\r\u000e;Bd \f\u0017\"QgMR\u0017|PX";
        objectArray[91] = "B\u001cU[U\u0010^\u0004A\fi\u0013E\u0007^Qi\u0018\u0004]JB\u0010@_\u001b\u0006=";
        objectArray[92] = "B!0D9\u0002\u0001f8Uo~\u0007z=Qd\u0013{|.ZxA\u0016\".\u0004y~";
        objectArray[93] = "y\u000e\u0007QB.#\u0019\u0001\u0015(/=)\u000fQT?F]\u0017\u0012\u0017''X\u0013MMN";
        objectArray[94] = "sI!\fs<r\f{\u0002\u001a\u0442I\b+U\"26\r>\b{";
        objectArray[95] = "$7wbwZ8/c5KH31@m1O/M'n&K4-}y \u000f^'\">9W>?y}{34w\"v/S,,a4KYdwj`+A?4(\u00041I1+$m-Q%|\u0018";
        objectArray[96] = "vdS\r\u001e*(%\u000fC|k{g/S\u0007l{}\u0006H|)'z[P\u0013*l'\u0000U|qj\u007f\u0013\r\u0011/j!\u00122";
        objectArray[97] = "Fu\t'=]\u0007sI{16\u03b7N\u000b$v\u000e\u000f%J\"6R\u0003";
        objectArray[98] = "'\b\u000e{A/}\u001f\b?+.c(\u0007jM,\u0018[\u001e8\u0014&y^\u001agNO";
        objectArray[99] = "kw`\u0005hpj2:\u000b\u0001\u02b0Q6j\\9~.3\u007f\u0001`";
        objectArray[100] = "\u007f`\u000fpl\u0014hb\u0015(W2IY\"T\u001c6I\u0007\u0011u3\u0019>h\u0006w)A";
        objectArray[101] = "\u0014\u0006>`\\q\u0015Cdn5\\.\u00123zZ*\u0014\u00134|V";
        objectArray[102] = "\u0014\u00140)\u0017,U\u0012pu\u001bG\u0573/2-]yBUou\u00195M/";
        objectArray[103] = "e\u007fwWp]e\u007f!Q\u0010Afq,\\|s20q\u000b\u0010Kzu\"K,_ac\";";
        objectArray[104] = "gczL\u000ekbv'\u0015g\u0218\\5(\u0019\u001f~<o?\u001f[\u0014";
        objectArray[105] = "?t\u007f\u0000HU>1%\u000e!\u0457\u00055uY\u0019[z0`\u0004@";
        objectArray[106] = "\u0019[\u0019pL\u0005\u001cND)%\u02f9\"M_5\\\u0011R\\D6Kz";
        objectArray[107] = "<j7MP;b;=\u001d\u0002\u0006c9\"P??>$2\u0014Pt5>h,";
        objectArray[108] = "[;A\\\\]Z~\u001bR5\u0563a'\u0019@\u0005T\u0003?ZCX";
        objectArray[109] = "~}G\u0003\t7$jAGc-,oN\u0012\b:A|\u001a@\u0007)=e\u0014\u000b\u001fW*'\u0011\u001f\u001d+3)Z\u0007ch+zR\u0011\u00032<|\u0016{";
        objectArray[110] = ")\u00076\u0015f\u0011-\tt\u0012Y\u0004&\u0005-\u0014%\u001311!\u0013%\u001f-\u00057o&\u00006\u0013'\u001f7\u001b5\u0004L\u000e%\u001a3U!P%D2j";
        objectArray[111] = "f[\n44\u0002g\u001eP:]\f\\J\u0014om\u00012N\u001b+8e7\\Se9\u000b3S\u00170]";
        objectArray[112] = "6{\u000b|2\u0005$*\u001dxJ)\tW&\u000e\u0001>\u0003]`; \tqi\u0007)q\u001fu";
        objectArray[113] = "0\u001c7mBgn]k# 67\u0005i?K!PZ2 B&\"\u0011fmE:P\u0002s6Xb=\\shY]";
        objectArray[114] = "KO\u0001\rBN\u0015\u001e\u000b]\u0010s\u0012\u0018\u001f*@\u0003\u000eq]\u0011\u0016L\u001b\u0010X\u0015I\u0016r";
        objectArray[115] = "-\n\u0012\\x\u000f,OHR\u0011\u04ef\u0017K\u0018\u0005)\u0001hN\rXp";
        objectArray[116] = "Mcl3C@L&6=*\u04f0wypj\u0015EM'16[";
        objectArray[117] = "\u0016 ($\u0003u\u0016g)/cn\u001ff}*cu\u000eyhi\u000e+\u000e'iV";
        objectArray[118] = "(\u0003)y\u0006U1C)\u007f>X*\u0000rc>\n:\u0017ms^P-\u0011)\u0019\u0007\u000fm\u0007|xL\\1\u0007%\u0019_I4\u0002*t\u0001Ij\u0003\u0015";
        objectArray[119] = "\u0007\u0007``Pq\u0005\u0003\"ZXbT<$aAn\u0000Soj[48\u0005`a\u000egY\u0000d>T\u000e";
        objectArray[120] = "\r-\u000e5\u000e\u0017SlR{lB\u0000.mv\u0005Q\u0010)6r\u0006FR*Q`WPVR";
        objectArray[121] = "?\u0002d;?t>G>5V\u0551\u0005\u001e<'f}g\u0006\u007f$;";
        objectArray[122] = "\u0014{~z\u001c\u0003\bcj- \u0011\u0003}]q\\\u0003\u000fej\u001c\u001f\u0000\u0003y{|E\u0017\u0005=\u0011fZ\u0005\b=xzB\u0011_\u0001";
        objectArray[123] = "MxP!;*[i\r(ZRjE7\u0005\u0017L+e\u0011c\"v\u0016s\u0000>+";
        objectArray[124] = "vq\u0011\u007f]qw4Kq4\u0259L{\npW&/0\u001c.M";
        objectArray[125] = ":nV\u0003$`*mG\u0001\u0019\u02beF-^K\"w77OYa\u0010";
        objectArray[126] = "/dH\u0017wDw\"]\u001fp|h4E\u0004$;x]O\u00172\u0013*gN\u00104\u001f\u0016d\u0018\u0010'B.<^\u0005/E\u0016";
        objectArray[127] = "]@h\u001f\u0006_\\\u00052\u0011o\u0404g\\0\u0003_V\u0005Ds\u0000\u0002";
        objectArray[128] = "_\u001c\u007f\u0017/u\u001e\rv\u0017T*\u001f)a\u00038&\bm?\u0017ot\r\f:\u00130.d";
        objectArray[129] = "n\\\u0016X;to\u0019LVR\u03c6T\u001d\u001c\u0001jz+\u0018\t\\3";
        objectArray[130] = "8\u001a>f\u0004\u0005<\u001a4*\u0001whI3\u0016TG9\u0014 h\u0001\r>T0\u0016\f\u000be]`{R\u000b;\\_";
        objectArray[131] = "=1\u000e7l\b=bY0\u0017\u001fn/?;s\rnSXig\u0010;<\u0013b}J\u0003";
        objectArray[132] = "\u0002\u001a\u001b\u0005(KQJ\r\rU\u00192I\f\u0011-_R\u0013\u001b\u0017i5\r\u001c\u000b\u0004?UW\u000b\r@U";
        objectArray[133] = "h@HP{23\u0018\u0019\u0005\u000434\u0007~\u0000o?4\u0007&\u0000ie+BX\u00148,:{";
        objectArray[134] = "Fzt\u000f'BG?.\u0001N\u0460|?}\u00036O\u001cej\u0005r%";
        objectArray[135] = ".\u000fUxbk.\u000f\u0003~\u0002|!\u0010\nxU+~MQ\u0014g{y\u0017Pia*;\u0004";
        objectArray[136] = "1gK(\u0005C0\"\u0011&l\u0403\u000b&AqTMt#T,\r";
        objectArray[137] = "OWi8*bYF41K#Ni2$/>R,=.00\u0015\u0016<)6<)B=;$c\u0013C:=(_";
        objectArray[138] = "A\bP|vuC\f\u0012Fvv\u0013ID:pp~\n\u0013#veCTB)&7~";
        objectArray[139] = "4\u0018M%\u001cA=IE?\"Y%YC%lE#FK!^C?L\"bHO!IB8_Ie#\u001d7OZ3CG I\u001eY";
        objectArray[140] = "o=\u0011 z\u007f0}\u001fv#\u0012-l\u0005 D+op[} j5m\u0000>D-<l\u001b&$w+j_L%n2y\\!{nlxc";
        objectArray[141] = "ue3/0r+$oaR#q}p}R)i~s/?wi r\u0010";
        objectArray[142] = ";a\u0012\u0003\u0016H:$H\r\u007f\u020d\u0001&\u0000\u001c\u001e\u001e1g\u0018\u000eO";
        objectArray[143] = "mG\u001d\u0001\u0006\u000bl\u0002G\u000fo\u04caWWDZ\u001d\b7O\u001f\u0019_";
        objectArray[144] = "\u001cWD\u0003Mx\u001d\u0012\u001e\r$\u01bd&\u0012M\u000f\\uFHZ\t\u0018\u001f";
        objectArray[145] = "{RkA\u0006u#\u0014~I\u0001M&\fd@f$&\u0016o/V#9\u0004>\u0015W$?\b\u0002";
        objectArray[146] = "&\u000fK\u001c5\b'J\u0011\u0012\\\u038e\u001c\u001f\u0012G.\u000b|\u0007I\u0004l";
        objectArray[147] = "ut1\u0013*>>bo\t\u001a&hp\u0001\u0011a<om;\u0011f,\u0005~2\u0010{2wac\u001ce]ut1\u0013*>>bo\t\u001a";
        objectArray[148] = "33m\nf`2v7\u0004\u000fK\tt\u007f\u0015n695g\u0007?";
        objectArray[149] = "V z62>J8na\u000e,A&Q9t8A\u001bp9a:,e\u007f=v=L?h;2W\u00130x(d7I'~l\u000e-V5slg1N!$P";
        objectArray[150] = "X{gQ|\u0018Y>=_\u0015\u011fb:m\b-\u0016\u001d?xUt";
        objectArray[151] = "\u0010=<E-Y\u0011xfKDw*xdY~_Uz`\u001b";
        objectArray[152] = "X7\u001c{\u0015aYrFu|\u0441b7\u0005u\u001a:\u000b+\u001daM";
        objectArray[153] = "W\t\u0001]-\nVL[SD\u01dcmJZQ$\u001f\f\u0010\u0003Cy\u0017";
        objectArray[154] = "*6=\u0002)/+sg\f@\u0228\u0010*e\u001ep&r2&\u001d-";
        objectArray[155] = "\"?\u0017{v\u0016zy\u0002sq.co\u0004n%j|`\u0011\u0015wDv~\u0014u-Sp:~{&Ut:Dz!Sx\u0006";
        objectArray[156] = "J#SB{4Kf\tL\u0012\u02c0p?\u000b^\"=\u0012'H]\u007f";
        objectArray[157] = "\u0004k$8_\u001dAxz8\u0004zPr)+@\u0006P\u0002}*_JEn !\u0003\u0000\r\u0002%<Y\u0002\u0002o{<\u0007\u0003=";
        objectArray[158] = "6Y\u007fZe\\lNy\u001e\u000fGuZh^tchOr\"0VdKxBjAb\u000f\u0012\u001br\u00076Zs\u001evXl3";
        objectArray[159] = ")0IR\u0016%(u\u0013\\\u007f\u011a\u0013:R]\u001crpqD\u0003\u0006";
        objectArray[160] = ":\u001f\u007f\u0011\u0002q-\u001deI9T\t#Z89d'\u001cyHVs%\u0006!";
        objectArray[161] = "Y\u0018r3Y\u007fX](=0\u017fc\u0012i<S(\u0000Y\u007fbI";
        objectArray[162] = "PI6\u001f\u0006vQ\fl\u0011o\u052fj\b<FWx\u0015\r)\u001b\u000e";
        objectArray[163] = ";SfVd[v\u0019f\u001d^Zj]\u0001Z$TaNZ\u00194X\u007fK:C#^;!";
        objectArray[164] = "t\u0010@`:*x\u0019\u001cuH{/\u001a\u0006]w.s\u007fBxt`r\u0011\u000f2t+H";
        objectArray[165] = "MY_\u0007\u0005]\r\u0012K\u0001hB_\u0010N\u0006\u0012Ut\u000eU!\u0015\\Vi\n\\\u0018X\n\u0006AW\u0002\u00022P\b\u0017\b\u0000]\u001b\u0003\rR8";
        objectArray[166] = ",\u0010W\u000fej,\u0010\u0001\t\u0005}#\u000f\b\u000fR*}XPc<\"0\rP\u0013|y:X\u0005";
        objectArray[167] = "\u0013vBSLz\r\u007fJP=\u00e7t2I\u0001E{\u0014h^\u0007\u0001";
        objectArray[168] = "<\u000eG\u0001,:=K\u001d\u000fE\u03ae\u0006\u0004\\\u000e&meOJP<";
        objectArray[169] = "&c1\u000fwc'&k\u0001\u001e\u0296\u001c}oVld}}(Wg";
        objectArray[170] = "!W\u001d3P\u00036U\u0007kk\u0001\"M\u00105\u0010lb\u000b\t1S\u0003)\u0000\u0013kkU&\u000bF8\nP\"T\u001cQ";
        objectArray[171] = "\bo\u0010\u000eSc\t*J\u0000:\u021e2sH\u0012\njPk\u000b\u0011W";
        objectArray[172] = "Ut@\f[{T1\u001a\u00022\u0201oh\u0018\u0010\u0002r\rp[\u0013_";
        objectArray[173] = "\u0003PGk}b\u001fHS<Ap\u0014Vbp=w\u001eLS\rx4\u0018ZA\u007f|4\u0012\u0016D\r;q\u0016L\u0014d'i\u0002\u001b(";
        objectArray[174] = "a\u0012\u0013\u007f!\\6\u0006\u0017sHQk\u000f\u000eVr\u0000<Rv=:\u0006|P\u0018pp\u00067j";
        objectArray[175] = "\u000097|\u0011uA(>|j\u0006}\u0004N:\u001b2F3p{\n;F";
        objectArray[176] = "\u0003NcqfU\u001fVw&ZG\u0014HWk3F\u0005hmr7G\u0005]ioZR\u0017Oc+`S\u0010Io\u0017 F\u0016R0~<^\u0002\u0005\f";
        objectArray[177] = "\rp\f\r{\tCh\u000e\n\u0011\"8S:pMi\rp\f\r{\tCh\u000e\n";
        objectArray[178] = "bwIDn.k|\u0016E\n*n\u007fSSl=OdLSO waHE\n/}~F\u00020.zxJ>";
        objectArray[179] = "nUO\u0018\u0018trM[O$fyS{\u0002May/\u001f\u0014Ie~OE\u0003O!\u0014UZ\u0011B!}IB\u0005\u0015\u001d";
        objectArray[180] = "\u000eNH%W!\u0016\rKx98\u0005\ts|\\.6\u0014NtS'\u0005u\fh\u0002|\u0001\u0014\tl]&h\u0013\u000eh\t-\n\u000bMkTC";
        objectArray[181] = "XM)V\u0012_Y\bsX{\u0498bQqJKV\u0000I2I\u0016";
        objectArray[182] = "\u000bgdq4\b\n\">\u007f]\u040f1w=*/\u000bQofim";
        objectArray[183] = "hf2\u0010D\u0012i#h\u001e-\u0442R#;\u001cU\u001f2y,\u001a\u0011umv<\tG\u00157a:M-";
        objectArray[184] = "\u001e:g>8FD-azRMF6v/3@ZPaviB_,xx\"Z!iw}mO@ls\"7&";
        objectArray[185] = "\u0002Jr;\rN\u0003\u000f(5dW8@i4\u0007\u0019[\u000b\u007fj\u001d";
        objectArray[186] = "Nl;\u0019\r(O)a\u0017d\u040etm)\u0013\n?\u001bo \u001f\b";
        objectArray[187] = "\u0007Fc\u0004r\u0006DQ8\u001b\u0019\u0003\u00116=\u000f\"\n\u001aO=\u000ft\f";
        Object[] objectArray2 = objectArray;
        objectArray[188] = "Lm\u0018*nrM(B$\u0007\u0116vv\u0007/\u007f*\u001b(\u0007q~\u0015";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RichPresence.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                RichPresence.j[n] = clazz = Class.forName(k[n]);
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
        Field field = RichPresence.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RichPresence.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = RichPresence.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = RichPresence.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RichPresence.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RichPresence.o(clazz3, string2, clazz2)) != null) {
                    RichPresence.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RichPresence.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RichPresence.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RichPresence.D(112646337623246L, 0L);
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
        Method method = RichPresence.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RichPresence.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = RichPresence.C(l, l2);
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
                clazz3 = RichPresence.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RichPresence.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RichPresence.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        RichPresence.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RichPresence.D(112646337623246L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RichPresence.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RichPresence.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RichPresence.D(112646337623246L, 0L);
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
            if (c == 'n' || c == '\u00c1' || c == '\u00ee' || c == '\u00e0') {
                field = RichPresence.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'n' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c1' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ee' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RichPresence.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Z' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '$' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RichPresence.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RichPresence" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RichPresence.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RichPresence.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(RichPresence.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

