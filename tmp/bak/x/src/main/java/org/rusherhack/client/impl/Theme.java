/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2ObjectMap
 */
package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_3928;
import net.minecraft.class_412;
import net.minecraft.class_418;
import net.minecraft.class_419;
import net.minecraft.class_424;
import net.minecraft.class_429;
import net.minecraft.class_433;
import net.minecraft.class_435;
import net.minecraft.class_442;
import net.minecraft.class_4667;
import net.minecraft.class_500;
import net.minecraft.class_526;
import net.minecraft.class_6599;
import net.minecraft.class_7534;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.internal.EventKeybindPress;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.client.impl.Rusherhack$6;
import org.rusherhack.client.impl.RusherhackImpl26;
import org.rusherhack.client.impl.RusherhackImpl31;
import org.rusherhack.client.impl.ThemeManagerImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ClickGUI;
import org.rusherhack.client.impl.Windows;
import org.rusherhack.client.impl.NullSetting$2;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class Theme
extends Module {
    public final StringSetting field112;
    private final BooleanSetting string45;
    public final StringSetting field634;
    public static Theme field380;
    public final StringSetting field324;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe(stage=Stage.PRE)
    private void string130(EventKeybindPress eventKeybindPress) {
        boolean bl;
        Setting[] settingArray;
        block80: {
            block81: {
                block67: {
                    boolean bl2;
                    block79: {
                        block78: {
                            block77: {
                                block76: {
                                    block75: {
                                        block74: {
                                            block73: {
                                                block72: {
                                                    block71: {
                                                        block69: {
                                                            block68: {
                                                                block66: {
                                                                    block65: {
                                                                        long l = a ^ 0x327AC32457DL;
                                                                        settingArray = Rusherhack$6.invoke63();
                                                                        Object2ObjectMap<IBindable, IKey> object2ObjectMap = object2ObjectMap;
                                                                        try {
                                                                            bl2 = (Boolean)object2ObjectMap.string45.getValue();
                                                                            if (settingArray == null) break block65;
                                                                            if (!bl2) {
                                                                                return;
                                                                            }
                                                                        }
                                                                        catch (class_151 class_1512) {
                                                                            throw Theme.a(class_1512);
                                                                        }
                                                                        bl2 = Globals.mc.field_1755 instanceof class_442;
                                                                    }
                                                                    try {
                                                                        try {
                                                                            if (settingArray == null) break block66;
                                                                            if (bl2) break block67;
                                                                        }
                                                                        catch (class_151 class_1513) {
                                                                            throw Theme.a(class_1513);
                                                                        }
                                                                        bl2 = Globals.mc.field_1755 instanceof class_429;
                                                                    }
                                                                    catch (class_151 class_1514) {
                                                                        throw Theme.a(class_1514);
                                                                    }
                                                                }
                                                                try {
                                                                    try {
                                                                        if (settingArray == null) break block68;
                                                                        if (bl2) break block67;
                                                                    }
                                                                    catch (class_151 class_1515) {
                                                                        throw Theme.a(class_1515);
                                                                    }
                                                                    bl2 = Globals.mc.field_1755 instanceof class_4667;
                                                                }
                                                                catch (class_151 class_1516) {
                                                                    throw Theme.a(class_1516);
                                                                }
                                                            }
                                                            try {
                                                                block70: {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                if (settingArray == null) break block69;
                                                                                if (!bl2) break block70;
                                                                            }
                                                                            catch (class_151 class_1517) {
                                                                                throw Theme.a(class_1517);
                                                                            }
                                                                            bl2 = Globals.mc.field_1755 instanceof class_6599;
                                                                            if (settingArray == null) break block69;
                                                                        }
                                                                        catch (class_151 class_1518) {
                                                                            throw Theme.a(class_1518);
                                                                        }
                                                                        if (!bl2) break block67;
                                                                    }
                                                                    catch (class_151 class_1519) {
                                                                        throw Theme.a(class_1519);
                                                                    }
                                                                }
                                                                bl2 = Globals.mc.field_1755 instanceof class_433;
                                                            }
                                                            catch (class_151 class_15110) {
                                                                throw Theme.a(class_15110);
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                if (settingArray == null) break block71;
                                                                if (bl2) break block67;
                                                            }
                                                            catch (class_151 class_15111) {
                                                                throw Theme.a(class_15111);
                                                            }
                                                            bl2 = Globals.mc.field_1755 instanceof class_435;
                                                        }
                                                        catch (class_151 class_15112) {
                                                            throw Theme.a(class_15112);
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            if (settingArray == null) break block72;
                                                            if (bl2) break block67;
                                                        }
                                                        catch (class_151 class_15113) {
                                                            throw Theme.a(class_15113);
                                                        }
                                                        bl2 = Globals.mc.field_1755 instanceof class_3928;
                                                    }
                                                    catch (class_151 class_15114) {
                                                        throw Theme.a(class_15114);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (settingArray == null) break block73;
                                                        if (bl2) break block67;
                                                    }
                                                    catch (class_151 class_15115) {
                                                        throw Theme.a(class_15115);
                                                    }
                                                    bl2 = Globals.mc.field_1755 instanceof class_7534;
                                                }
                                                catch (class_151 class_15116) {
                                                    throw Theme.a(class_15116);
                                                }
                                            }
                                            try {
                                                try {
                                                    if (settingArray == null) break block74;
                                                    if (bl2) break block67;
                                                }
                                                catch (class_151 class_15117) {
                                                    throw Theme.a(class_15117);
                                                }
                                                bl2 = Globals.mc.field_1755 instanceof class_424;
                                            }
                                            catch (class_151 class_15118) {
                                                throw Theme.a(class_15118);
                                            }
                                        }
                                        try {
                                            try {
                                                if (settingArray == null) break block75;
                                                if (bl2) break block67;
                                            }
                                            catch (class_151 class_15119) {
                                                throw Theme.a(class_15119);
                                            }
                                            bl2 = Globals.mc.field_1755 instanceof class_419;
                                        }
                                        catch (class_151 class_15120) {
                                            throw Theme.a(class_15120);
                                        }
                                    }
                                    try {
                                        try {
                                            if (settingArray == null) break block76;
                                            if (bl2) break block67;
                                        }
                                        catch (class_151 class_15121) {
                                            throw Theme.a(class_15121);
                                        }
                                        bl2 = Globals.mc.field_1755 instanceof class_418;
                                    }
                                    catch (class_151 class_15122) {
                                        throw Theme.a(class_15122);
                                    }
                                }
                                try {
                                    try {
                                        if (settingArray == null) break block77;
                                        if (bl2) break block67;
                                    }
                                    catch (class_151 class_15123) {
                                        throw Theme.a(class_15123);
                                    }
                                    bl2 = Globals.mc.field_1755 instanceof class_412;
                                }
                                catch (class_151 class_15124) {
                                    throw Theme.a(class_15124);
                                }
                            }
                            try {
                                try {
                                    if (settingArray == null) break block78;
                                    if (bl2) break block67;
                                }
                                catch (class_151 class_15125) {
                                    throw Theme.a(class_15125);
                                }
                                bl2 = Globals.mc.field_1755 instanceof class_526;
                            }
                            catch (class_151 class_15126) {
                                throw Theme.a(class_15126);
                            }
                        }
                        try {
                            try {
                                if (settingArray == null) break block79;
                                if (bl2) break block67;
                            }
                            catch (class_151 class_15127) {
                                throw Theme.a(class_15127);
                            }
                            bl2 = Globals.mc.field_1755 instanceof class_500;
                        }
                        catch (class_151 class_15128) {
                            throw Theme.a(class_15128);
                        }
                    }
                    if (!bl2) {
                        return;
                    }
                }
                Object2ObjectMap<IBindable, IKey> object2ObjectMap = RusherhackImpl49.field381.invoke113().getBindRegistry();
                try {
                    try {
                        bl = eventKeybindPress.doesMatch((IKey)object2ObjectMap.get((Object)ClickGUI.method46));
                        if (settingArray == null) break block80;
                        if (!bl) break block81;
                    }
                    catch (class_151 class_15129) {
                        throw Theme.a(class_15129);
                    }
                    ClickGUI.method46.onKeybindEvent();
                    return;
                }
                catch (class_151 class_15130) {
                    throw Theme.a(class_15130);
                }
            }
            bl = eventKeybindPress.doesMatch((IKey)object2ObjectMap.get((Object)Windows.string42));
        }
        try {
            if (bl) {
                Windows.string42.onKeybindEvent();
                return;
            }
        }
        catch (class_151 class_15131) {
            throw Theme.a(class_15131);
        }
        Iterator<Window> iterator = RusherhackImpl49.field381.invoke15().getFeatures().iterator();
        block60: while (true) {
            if (!iterator.hasNext()) return;
            Window window = iterator.next();
            do {
                if (!eventKeybindPress.doesMatch((IKey)object2ObjectMap.get((Object)window))) continue block60;
                Windows.string42.onKeybindEvent();
                window.onKeybindEvent();
            } while (settingArray == null);
            break;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe(priority=10)
    private void string115(EventRusherHack$PostInit iterator) {
        long l = a ^ 0x36DF92655978L;
        Setting[] settingArray = Rusherhack$6.invoke63();
        Theme module_C30314 = this;
        iterator = RusherhackImpl49.field381.invoke130().P().iterator();
        Iterator<JsonSerializable> iterator2 = iterator;
        block12: while (true) {
            JsonSerializable jsonSerializable;
            block18: {
                block19: {
                    block16: {
                        block17: {
                            if (!iterator2.hasNext()) {
                                return;
                            }
                            jsonSerializable = iterator.next();
                            try {
                                try {
                                    if (settingArray == null) break block16;
                                    if (jsonSerializable.getClickGuiHandler() == null) break block17;
                                }
                                catch (class_151 class_1512) {
                                    throw Theme.a(class_1512);
                                }
                                String[] stringArray = new String[3 & 5];
                                stringArray[2 & 5] = this.getName();
                                Theme.c("r", (Object)module_C30314.field324, (Object)stringArray, (long)-1331351038291119626L, (long)l);
                            }
                            catch (class_151 class_1513) {
                                throw Theme.a(class_1513);
                            }
                        }
                        jsonSerializable = this;
                    }
                    try {
                        try {
                            if (settingArray == null) break block18;
                            if (jsonSerializable.getHudHandler() == null) break block19;
                        }
                        catch (class_151 class_1514) {
                            throw Theme.a(class_1514);
                        }
                        String[] stringArray = new String[3 & 5];
                        stringArray[3 ^ 3] = this.getName();
                        Theme.c("r", (Object)module_C30314.field112, (Object)stringArray, (long)-1331351038291119626L, (long)l);
                    }
                    catch (class_151 class_1515) {
                        throw Theme.a(class_1515);
                    }
                }
                jsonSerializable = this;
            }
            try {
                if (jsonSerializable.getWindowHandler() != null) {
                    String[] stringArray = new String[3 & 5];
                    stringArray[3 ^ 3] = this.getName();
                    Theme.c("r", (Object)module_C30314.field634, (Object)stringArray, (long)-1331351038291119626L, (long)l);
                }
            }
            catch (class_151 class_1516) {
                throw Theme.a(class_1516);
            }
            NullSetting$2 setting_CB8719 = new NullSetting$2(module_C30314, this.getName());
            Iterator<Setting<?>> iterator3 = this.getSettings().iterator();
            while (iterator3.hasNext()) {
                Iterator<Setting<?>> iterator4;
                Setting<?> setting = iterator4.next();
                try {
                    Setting[] settingArray2 = new Setting[3 & 5];
                    settingArray2[5 >> 3] = setting;
                    Theme.c("r", (Object)setting_CB8719, (Object)settingArray2, (long)-1331119085133202937L, (long)l);
                    iterator2 = iterator4;
                    if (settingArray == null) continue block12;
                }
                catch (class_151 class_1517) {
                    throw Theme.a(class_1517);
                }
            }
            Setting[] settingArray3 = new Setting[3 >> 1];
            settingArray3[2 & 5] = setting_CB8719;
            Theme.c("r", (Object)module_C30314, (Object)settingArray3, (long)-1324810689316074843L, (long)l);
            iterator2 = iterator;
            this.initialize();
        }
    }

    public Theme() {
        super(RusherhackImpl31.p("Aep`p"), RusherhackImpl26.field571("Control the look and feel of RusherHack"), ModuleCategory.CLIENT);
        long l = a ^ 0xDBD0E3A5B94L;
        long unused0 = 0x6E48BCDBE6598AB6L ^ l;
        long unused1 = 0x5E33A164C1206B08L ^ l;
        Theme module_C30314 = this;
        long unused2 = 0x5AB356F9F8602436L ^ l;
        long unused3 = 0x1C490B9FC6976DA6L ^ l;
        module_C30314.field324 = new StringSetting(RusherhackImpl31.p("<enc:23a9780b>"), RusherhackImpl26.field571("<enc:12223aed>")).onChange(object -> {
            block2: {
                ITheme iTheme;
                Object object2;
                long l = a ^ 0x1A0C39F8F451L;
                String string = object;
                ThemeManagerImpl c_B4FC8B = RusherhackImpl49.field381.invoke130();
                object = c_B4FC8B.P().iterator();
                Setting[] settingArray = Rusherhack$6.invoke63();
                block0: while (true) {
                    if (!object.hasNext()) break block2;
                    object2 = object.next();
                    do {
                        iTheme = (ITheme)object2;
                        if (!iTheme.getName().equalsIgnoreCase(string)) continue block0;
                        object2 = c_B4FC8B;
                    } while (settingArray == null);
                    break;
                }
                ((ThemeManagerImpl)object2).field389(iTheme);
                return;
            }
        });
        Theme module_C303142 = this;
        long unused4 = 0x227A4482ECFE56CL ^ l;
        long unused5 = 0x32499635681C3C1CL ^ l;
        module_C303142.field112 = new StringSetting(RusherhackImpl31.p("<enc:74a8d26c>"), RusherhackImpl26.field571("<enc:7d1647d5>")).onChange(object -> {
            block2: {
                ITheme iTheme;
                Object object2;
                long l = a ^ 0x7FCB2F6024A7L;
                String string = object;
                ThemeManagerImpl c_B4FC8B = RusherhackImpl49.field381.invoke130();
                object = c_B4FC8B.P().iterator();
                Setting[] settingArray = Rusherhack$6.invoke63();
                block0: while (true) {
                    if (!object.hasNext()) break block2;
                    object2 = object.next();
                    do {
                        iTheme = (ITheme)object2;
                        if (!iTheme.getName().equalsIgnoreCase(string)) continue block0;
                        object2 = c_B4FC8B;
                    } while (settingArray == null);
                    break;
                }
                ((ThemeManagerImpl)object2).field192(iTheme);
                return;
            }
        });
        Theme module_C303143 = this;
        long unused6 = 0xB6698B7E0DA23C0L ^ l;
        long unused7 = 0x32499635681C3C1CL ^ l;
        module_C303143.field634 = new StringSetting(RusherhackImpl31.p("<enc:1517015c>"), RusherhackImpl26.field571("<enc:16e1a441>")).onChange(object -> {
            block2: {
                ITheme iTheme;
                Object object2;
                long l = a ^ 0x58EB4256A774L;
                String string = object;
                ThemeManagerImpl c_B4FC8B = RusherhackImpl49.field381.invoke130();
                object = c_B4FC8B.P().iterator();
                Setting[] settingArray = Rusherhack$6.invoke63();
                block0: while (true) {
                    if (!object.hasNext()) break block2;
                    object2 = object.next();
                    do {
                        iTheme = (ITheme)object2;
                        if (!iTheme.getName().equalsIgnoreCase(string)) continue block0;
                        object2 = c_B4FC8B;
                    } while (settingArray == null);
                    break;
                }
                ((ThemeManagerImpl)object2).field83(iTheme);
                return;
            }
        });
        Theme module_C303144 = this;
        Theme module_C303145 = this;
        long unused8 = 0x18047391D0E0A03EL ^ l;
        long unused9 = 0x725032F273667180L ^ l;
        module_C303144.string45 = new BooleanSetting(RusherhackImpl31.p("<enc:24e82f43>"), RusherhackImpl26.field571("<enc:6b0fece4>"), 3 >> 1);
        field380 = module_C303144;
        Setting[] settingArray = new Setting[4];
        settingArray[3 >> 2] = this.field324;
        settingArray[3 & 5] = this.field112;
        settingArray[2] = this.field634;
        settingArray[3] = this.string45;
        Theme.c("r", (Object)module_C303144, (Object)settingArray, (long)-1193057179939911607L, (long)l);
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

    private static String b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1441;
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
                throw new RuntimeException("org/rusherhack/client/impl/Theme", exception);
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
            Theme.c[n2] = Theme.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Theme.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Theme" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (g[n3] != null) {
            return n3;
        }
        Object object = f[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 16;
            case 1 -> 32;
            case 2 -> 1;
            case 3 -> 13;
            case 4 -> 23;
            case 5 -> 43;
            case 6 -> 56;
            case 7 -> 52;
            case 8 -> 51;
            case 9 -> 26;
            case 10 -> 30;
            case 11 -> 49;
            case 12 -> 59;
            case 13 -> 40;
            case 14 -> 29;
            case 15 -> 48;
            case 16 -> 28;
            case 17 -> 10;
            case 18 -> 41;
            case 19 -> 33;
            case 20 -> 53;
            case 21 -> 63;
            case 22 -> 60;
            case 23 -> 35;
            case 24 -> 19;
            case 25 -> 8;
            case 26 -> 22;
            case 27 -> 6;
            case 28 -> 24;
            case 29 -> 45;
            case 30 -> 36;
            case 31 -> 62;
            case 32 -> 57;
            case 33 -> 0;
            case 34 -> 61;
            case 35 -> 21;
            case 36 -> 20;
            case 37 -> 25;
            case 38 -> 18;
            case 39 -> 34;
            case 40 -> 4;
            case 41 -> 44;
            case 42 -> 2;
            case 43 -> 17;
            case 44 -> 5;
            case 45 -> 27;
            case 46 -> 58;
            case 47 -> 3;
            case 48 -> 55;
            case 49 -> 14;
            case 50 -> 11;
            case 51 -> 15;
            case 52 -> 31;
            case 53 -> 39;
            case 54 -> 46;
            case 55 -> 42;
            case 56 -> 7;
            case 57 -> 9;
            case 58 -> 12;
            case 59 -> 37;
            case 60 -> 38;
            case 61 -> 47;
            case 62 -> 54;
            default -> 50;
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
        Theme.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "LDN\u0007\u0011+P^L[\u000b?@]\u0007J\u000f7FX]\u0007\n3SZ\u0007\u0471";
        objectArray[1] = " hq~]|<rs\"Gh,q83@{*4t9AmaX\u007f>KD.tw7J{\r{e5";
        objectArray[2] = "?gD\u000343;zD\u0012)3xu\u000b\u0005./\"z\u0006X58<v\t\u0002)t\u0019q\u0000\u00139.d\\\b\u001c?9\"^\u000b\u0006";
        objectArray[3] = "b!&@\b\u0002~;$\u001c\u0012\u0016n8o\r\u0015\u0005h}2\u000b\u000e\u0003d=&@)\u0012y'(\u0000\u001d";
        objectArray[4] = "\u0015!f\u007fX$\u001e.w09*\u0015%sj";
        objectArray[5] = "y}ZSv6egX\u000fl\"ud\u0013\u001eh*saISm.fc\u0013\u01fd";
        objectArray[6] = "e\u0014\u0000MG1y\u000e\u0002\u0011]%i\rI\u0000Y-o\b\u0013M\\)z\nI\u023a";
        objectArray[7] = "?#n\u000b\"z\u0016\u001ar\u0011 &\f\u000eb\u0012k7\u000b\u001ddW61\u0010\u001bh\u0017\"z7\nu\r,:\u0003T";
        objectArray[8] = "\u000f(u\r_o\u0011 oB8n\u0000;b\u0018\u001eh";
        objectArray[9] = "An\u0005@\b0]t\u0007\u001c\u0012$MwL\r\u0016,Kr\u0016@\u0013(^pL\u019f";
        objectArray[10] = "Z-^\tC8Q\"OF$ U>I\n\u00011";
        objectArray[11] = "5\u0000\"]f\u0000)\u001a \u0001|\u00149\u0019k\u0010x\u001c?\u001c1]\u044b";
        objectArray[12] = "\u0003Z\u001a?F7\u001f@\u0018c\\#\u000fCSrX+\tF\t?]/\u001cDS\u01d7";
        objectArray[13] = "\u0003*$'}=\u0003*3{q2\u0019a3eq'\u001e\u0010a<!";
        objectArray[14] = "\u0004\u0013V\tQ\u0018\u0018\tTUK\f\b\n\u001fDO\u0004\u000e\u000fE\tB\u001d\u0002OTQF\u0003\u001f\u0012\u001fNM\u0019\u000e\u0013_FOC.\u0017TIW&\u000e\u0018SNM\t;\u0013TTP";
        objectArray[15] = "\u001b>Pu&\u0001\u0007$R)<\u0015\u0017'\u00198;\u0006\u0011bU2:\u0010Z'R\"z=?)N";
        objectArray[16] = Boolean.TYPE;
        Theme.g[16] = "java/lang/Boolean";
        objectArray[17] = "<X\u0000AAM B\u0002\u001d[Y0AI\f\\J6\u0004\u0014\nGL:D\u0000AqW<F\u0002\u000e]k6^\u0013\u0006]_";
        objectArray[18] = "52-KV!)(/\u0017L59+d\u0006H=?.>KE$3n,\u0000E /2/KI;>5&\u0000\n\u00005'-\tA58,/(K0/,/";
        objectArray[19] = Void.TYPE;
        Theme.g[19] = "java/lang/Void";
        objectArray[20] = "V\u0011-!+a]\u001e<nGbS\u001c>!k";
        objectArray[21] = "_]\u0019\u0006l\u000fCG\u001bZv\u001bSDPKr\u0013UA\n\u0006w\u0017@CP\u0128";
        objectArray[22] = "*\u0007\u0015/\u001aM*\u0007\u0002s\u0016B0L\u0002m\u0016W7=R0G";
        objectArray[23] = "E\u000f\u0005zADE\u000f\u0012&MK_D\u00128M^X5Eg\u001b";
        objectArray[24] = "@z\u000f\u0000Zq\\`\r\\@eLcFMDmJf\u001c\u0000ItF&\u000eKIpZz\r\u0000_mAl\u0007Y\u0006SFf\fA_";
        objectArray[25] = "K\u0000H\u001cH\u0012W\u001aJ@R\u0006G\u0019\u0001QV\u000eA\u001c[\u001c[\u0017M\\h^U\u0005E\u001e\\";
        objectArray[26] = "\u001fI.\u0016\u0002\u0013\u0003S,J\u0018\u0007\u0013Pg[\u001f\u0014\u0015\u0015:]\u0004\u0012\u0019U.\u0016#\u0012\u0002R'_#\u0003\u0004O V\u0017";
        objectArray[27] = "\\TP\u0005\u0018))t[\n\tfTlH\r\u0000/<";
        objectArray[28] = "$Se\u0005\u0010|\rjy\u001f\u0012 \u0017~i\u001cY1\u0010moY\u00047\u000bkc\u0019\u0010|,z~\u0003\u001e<\u0018$";
        objectArray[29] = "Ix<-\u0012{Ub>q\boEau`\fgCd/-\tcVfu\u04a3";
        objectArray[30] = "S@U\u000ek\u0011OZWRq\u0005_Y\u001cCu\rY\\F\u000ex\u0014U\u001cGI7\u0010TW_E7-hZWM|";
        objectArray[31] = "A\\Ik\u0010\u0014]FK7\n\u0000ME\u0000&\u000e\bK@Zk\u0003\u0011G\u0000[,L\u0011O@K)L1O@K)*\u0000@JB \u0010#O]K";
        objectArray[32] = "]\u0005+z\u0013lA\u001f)&\txQ\u001cb7\u000ekWY%:\u0015|@\u0011-7\u0004j\u001c>\u00025\f|V";
        objectArray[33] = "\u007f/\"\u00162\u0001t 3YO\u0019g':\u0010";
        objectArray[34] = "DI\u001f\u0007+\u0012XS\u001d[1\u0006HPVJ5\u000eNU\f\u00078\u0017B\u0015\r@w\u000f^_Va,\u0003cZ\u0016M5\u0002Yy\u0019Z<";
        objectArray[35] = "\n\u0016Xl\u0016r\u0014\u001eB#tn\u0013\u0003";
        objectArray[36] = "\u001aH\u001dK4N\u0006R\u001f\u0017.Z\u0016QT\u0006*R\u0010T\u000eK'K\u001c\u0014\u000f\fhL\u001cT\u001e\n1\u0015\"S\u0014\u0001)L=[\u0014\u0001*^\u0007x\u001b\u0016#";
        objectArray[37] = "xa@fN\u000fd{B:T\u001btx\t+P\u0013r}Sf]\n~=A-]\u000ebaBfQ\u0015sfK-\u00127xwR$Y";
        objectArray[38] = "?\"\u000f)}Q\u0016\u001b\u00133\u007f\r\f\u000f\u000304\u001c\u000b\u001c\u0005ui\u001a\u0010\u001a\t5}Q7\u000b\u0014/s\u0011\u0003U";
        objectArray[39] = "4\u001d|{N:(\u0007~'T.8\u000456S=>A}0];.\u001d~{u\t>\u000eo N*\u0018\u0000u3U(.\u001dz7P*";
        objectArray[40] = "Gm5oK\"Ye/ 62Y";
        objectArray[41] = "\\)Bp2\\@3@,(HP0\u000b=,@V5Qp!YZuC;!]F)@p-FW.I;nd\\?P2%jR/@9/[J";
        objectArray[42] = ">{5\u0007s\u0018\"a7[i\f2b|Jm\u00044g&\u0007h\u0000!e|\u03a1";
        objectArray[43] = "qd\u000f\u0001B*m~\r]X>}}FL\\6{x\u001c\u0001Y2nzF\u00ee";
        objectArray[44] = "\u0007yx8LZ\u0019qbw\u0004Z\u0003{z0\rAC[a7\u0011Z\u0000}|";
        objectArray[45] = "0\u0012y\u0010z>-\u001cc\u0003\u00073=\u001eF\u0001{;6\u0014zyea)\u001dm\u0001gfkC\u0001\u0015hko\u001b~\u001cn>>r";
        objectArray[46] = "#Y|*e\u001a~\u0011e.\u001c\u000euMGnv<t]`rz\bb!eva\b!Kr\u007fd\u000b\u0019Ms\"\"\u000efDuwsg";
        objectArray[47] = "\u0010o.? UJki;M\u0503 2;6}_F1h(!<";
        objectArray[48] = "MVO%WyK\n\u0018;-;1RI;B1_L\u0018+DCW\f\u00114_-I]\u00012-";
        objectArray[49] = "?&W[=y%0\u0001< }9\b\u0006Z#J(-\u0006G3j4B^C&t\u007f,\u0006B&rE";
        objectArray[50] = "5]`biEh\u0015yf\u0010WbY^2tEb%;1/\u0007tLjf+\u0007\u000f";
        objectArray[51] = "z\u0018'p*\u001bs\u0016r`\u0015\u02d2J\u001d{i|\f.\u0000uso";
        objectArray[52] = ",ia/a\u001ffm: \u001a\u0424\u0017)p;d\u001flct`k";
        objectArray[53] = "9ig`IS'8wf;P&,nk@|07`uVv6*j\u000f]\u0005?>uaCT/8\u0007eTFa><v_L0Q";
        objectArray[54] = "jt\u000b}~Zg$\t:\u0018\u02e9Vd\u0017?wR<s\u001e:tj";
        objectArray[55] = "\u0012pAt\u0004\u0017\u0016.\u0002,~\u0003A8OJE\u000f\u0013wH#\u0014X\u0017w3";
        objectArray[56] = "w\u0015P@\u0004htFXEu|$\nsG\u001co4\fPQu,v\u0012EN\u001cy(\u001bP*";
        objectArray[57] = "\u000b\u001e?t\u000b_Q\u001axpf\u0127;\u001e&r\fG@\u001duz\t6";
        objectArray[58] = "\u001cs\u0017d_-I-\u001eq;%_!\tuG#YLM$IzY>Iz\n\"#";
        objectArray[59] = "DV3H|\u0019\u0010\u0000:\u0014\r\u001dN/9^g\u001bN\u0000\u0019Q`\u001cTl8@<DA\u00131Fi\u0015(";
        objectArray[60] = "\u0019\f\n\u007f\u0000u\u0014JEmn.\u0013P\u001e{\u0007\"*^\u001ek\u0003D\u001eX\u0001(\u0001\u007f\rS\u000byn";
        objectArray[61] = "{OO!(\u0003b[\r;N\u0006`[\u0005-2\u0000f6A|<YfDE\"\u007f\u0001\u001c";
        objectArray[62] = "!\u000e\u0013DW#f\n\u001eC8\u04be\\\u0006EGW:2\u0018\u0014WQH:X\u001dHJ&$\t\rN8";
        objectArray[63] = "\u001b@U|&\n\u0012N\u0000l\u0019\u03d6+\u0014\r!x_A\u001d\u0003th";
        objectArray[64] = "`\u00067`((u\r!2Iiu\u001b)t5~b/%s5r~\u001b3\u000f0ve\u001bpe'\u007f`\u0018Hc&\"&\u001d7j wwt";
        objectArray[65] = "\u007f~[p\\q{ \u0018(&c(=o#V\u007fA,F5\u0018lz?M?I\u0003";
        objectArray[66] = "\u0002CJ\u00000\u0003XG\r\u0004]\u04832\u0010J\u0002<\u0004\u000e\u001b]\u000f'j";
        objectArray[67] = "J.-'m\\I}3{\u000eb);>r>SV$sx4:";
        objectArray[68] = "c!~W!/|lt]H1e=a\u000e47cP%_:nc\"!\u0001y6\u0019";
        objectArray[69] = ";c?\u0002W{li:X9l4n#Pn;j>z<Wp$}~\\\u0004o8q";
        objectArray[70] = "ws\u0016y1\u0016j}\fjL\u0015pX\u000ey*\u001d{\u0013\u0013v+\nsj\u0007l2\u001d\u0016r\u000eh%\u000fro\u0000r6r";
        objectArray[71] = "\u0016\u007f6:_K\u001fqc*`\u0178&zj#\t\\Bgd9\u001a";
        objectArray[72] = ";t$z\u0006\u007f2zqj9\u0562\u000bqxcPholvyC";
        objectArray[73] = "X\u0001@;W^\u001cK@<ii`x1\u001f5\"X\u0001@;W^\u001cK@<";
        objectArray[74] = "\u0016P\u00132\u001c\u000b\u0015\u0003\rn\u007f\u03b5u[NgB\u0010\u001fR\u001b8\u0018m\u0019P@<\u0016\u0012\u0010V\u0015m\u007f";
        objectArray[75] = "d\"x7Z$%(xG\u0199\u001dd\"x7Z$%(x";
        objectArray[76] = "ljM#_co9S\u007f<\u012c\u000fa\u0010v\u0001xehE)[\u0005cj\u001e-UzjlK|<";
        objectArray[77] = "\u0011G\u0018\u0003_\n\u001c\u0001W\u00111E\u0015\u0018\u0015\u0007vU|\u0016\u0007\u0011\u000fTG\u0005\f\u001b^;\u0011G\u0018\u0003_\n\u001c\u0001W\u00111";
        objectArray[78] = "%\u001d91Y^,Hfk$[,^\u0017hE_\"m!md]'N8a^4$\u001a.t\u0019E/\u0013>f$";
        objectArray[79] = "%4Wb\u0010\u0003}6Ta*\u0003-/syO\u0001@5\rpE\u001e.+\\`Cl";
        objectArray[80] = "\u001d+#]q_\u0014%vMN\\-~v\u0000\"V\u0010uvP55\u001c&#P-\b\u0017&sGN";
        objectArray[81] = "uh28\u001civj!c\u007fz{i8E\u0016jwdCjGvd|;y\u0016ry\u0004)o\u0004(s?:d\u000ey\u001c";
        objectArray[82] = "iF\u0001\u00053\u0019`\u0013^_N\u0012k\u0018\u0018Y'\u0017l\u000b\t8\"\u001c<G\rG+\u001ai\u0016d";
        objectArray[83] = "w\u0018'a'p~\u0016rq\u0018\u01dcG\u0016dgu|-\u0005$i)";
        objectArray[84] = "_t\t\u0007\u0000lV!V]}iV7,G\u0011FR-\u0000^\u0010|;-\u0014X\u0005x\u0001{\u0010JM\u0006";
        objectArray[85] = "[$\u0016\be\bRqIR\u0018\rRg,T~\u000eXd3\\~\u000e[v\t5`SR%L\f$\u0012\u0005}s";
        objectArray[86] = "\u0006\n\u0015\f*P^\u000b\u0015\n\u0010QR\t|Sz\u0001\u0000\u000e\u0015\u0002-\u0005\u0000uG\u0002/\u0001D\u001c\u0016U+\u0001?";
        objectArray[87] = ",2\u0004%Hoh~Tix8;say\u0004+7iUox0/?_r\u001c);}E\u0014";
        objectArray[88] = "=d\u0007#Wj>7\u0019\u007f4\u01dc^oZv\tq4f\u000f)S\f2dT-]s;b\u0001|4";
        objectArray[89] = ">eCCq'ha\u0019\u0003\u0018x7^\u0010\rr~7q0\u0002uy-\u001d\u0011\u0013)!8b\u0018\u0015|pQ";
        objectArray[90] = ",3aO9\u0000#;.\u000fB_'Iq^:\u0004\"0&T?^";
        Object[] objectArray2 = objectArray;
        objectArray[91] = "\u0011,\u0017/\u001a\u0004K(P+w\u03a5!\"S>\u001c\u0000HxWy\u0018";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Theme.i(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                Theme.f[n] = clazz = Class.forName(g[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field e(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field f(Class clazz, String string, Class clazz2) {
        Field field = Theme.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Theme.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = Theme.i(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = Theme.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Theme.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Theme.e(clazz3, string2, clazz2)) != null) {
                    Theme.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Theme.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Theme.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Theme.j(336277575981187L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method e(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method f(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Theme.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Theme.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = Theme.i(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = g[n];
                int n3 = string2.indexOf(8);
                clazz3 = Theme.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Theme.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Theme.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        Theme.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Theme.j(336277575981187L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Theme.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Theme.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Theme.j(336277575981187L, 0L);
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

    private static MethodHandle c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00dc' || c == 'I' || c == 'U' || c == '\u00c3') {
                field = Theme.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dc' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'I' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'U' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Theme.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'r' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'C' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Theme.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Theme" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Theme.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Theme.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

