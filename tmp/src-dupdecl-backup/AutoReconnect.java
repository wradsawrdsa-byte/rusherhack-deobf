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
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1041;
import net.minecraft.class_124;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_339;
import net.minecraft.class_357;
import net.minecraft.class_364;
import net.minecraft.class_4068;
import net.minecraft.class_412;
import net.minecraft.class_4185;
import net.minecraft.class_419;
import net.minecraft.class_437;
import net.minecraft.class_442;
import net.minecraft.class_500;
import net.minecraft.class_526;
import net.minecraft.class_639;
import net.minecraft.class_642;
import net.minecraft.class_9112;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.gui.IMixinScreen;
import org.rusherhack.client.api.events.client.screen.EventScreen;
import org.rusherhack.client.api.events.client.screen.EventScreen$BuildButtons;
import org.rusherhack.client.api.events.client.screen.EventScreen$Initialize;
import org.rusherhack.client.api.events.render.EventRenderScreen;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.impl.Rusherhack$23;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$155;
import org.rusherhack.client.impl.events.game.EventImpl7;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class AutoReconnect
extends ToggleableModule {
    private final NumberSetting<Double> field72;
    private long invoke14;
    private static class_642 field63;
    private class_4185 string146;
    public static AutoReconnect field99;
    private final DecimalFormat field188;
    private class_4185 y;
    private class_357 field356;
    private final BooleanSetting field234;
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
    static {

    }
    @Subscribe(stage=Stage.ON)
    private void field525(EventRenderScreen var1_1) {
        block23: {
            block24: {
                block22: {
                    var2_2 = AutoReconnect.a ^ 113615633243808L;
                    var4_3 = RusherhackImpl33.field192();
                    v0 = this;
                    var1_1 = v0;
                    v1 = var5_4 = this.getScreen();
                    try {
                        try {
                            if (var4_3 != 0) {}
                            if (!(v1 instanceof class_419)) break block22;
                        }
                        catch (class_151 v2) {
                            throw AutoReconnect.a(v2);
                        }
                        v1 = var5_4;
                    }
                    catch (class_151 v3) {
                        throw AutoReconnect.a(v3);
                    }
                }
                return;
lbl28:
                // 2 sources

                try {
                    v4 = this instanceof Rusherhack$23;
                    if (var4_3 != 0) break block23;
                    if (v4 != 0) {
                    }
;
                }
                catch (class_151 v5) {
                    throw AutoReconnect.a(v5);
                }
                var6_6 = (Rusherhack$23)this;
                try {
                    try {
                        v4 = var6_6.field527();
                        if (var4_3 != 0) break block23;
                        if (v4 == 0) break block24;
                    }
                    catch (class_151 v6) {
                        throw AutoReconnect.a(v6);
                    }
lbl52:
                    // 2 sources

                    v4 = 1;
                    break block23;
                }
                catch (class_151 v7) {
                    throw AutoReconnect.a(v7);
                }
            }
            v4 = 0;
        }
        var5_5 = v4;
        var6_7 = (long)((Double)var1_1.field72.getValue() * 1000.0 - (double)(System.currentTimeMillis() - var1_1.invoke14));
        if (var1_1.string146 != null) {
            block28: {
                block26: {
                    block27: {
                        block25: {
                            try {
                                try {
                                    v8 = var1_1.isToggled();
                                    if (var4_3 != 0) break block25;
                                    if (v8 != 0) {
                                    }
                                    break block26;
                                }
                                catch (class_151 v9) {
                                    throw AutoReconnect.a(v9);
                                }
                                this.method_10852(class_2561.method_43470(" " + var6_7 + "ms").method_27692(class_124.field_1060));
                                tmp0 = var6_7 - 0L;
                                v8 = tmp0 == 0L ? 0 : (tmp0 < 0L ? -1 : 1);
                            }
                            catch (class_151 v10) {
                                throw AutoReconnect.a(v10);
                            }
                        }
                        try {
                            if (var4_3 != 0) break block27;
                            if (v8 > 0) break block28;
                        }
                        catch (class_151 v11) {
                            throw AutoReconnect.a(v11);
                        }
                        v8 = var5_5;
                    }
                    try {
                        if (v8 != 0) {
                            var1_1.field316();
                            return;
                        }
                        break block28;
                    }
                    catch (class_151 v12) {
                        throw AutoReconnect.a(v12);
                    }
                }
                this.method_10852(class_2561.method_43470(PlayerMessage.$(" OFF")).method_27692(class_124.field_1061));
            }
            var1_1.string146.method_25355((class_2561)this);
        }
    }

    private void field316() {
        long l = a ^ 0x4856C3995F8FL;
        RusherHackAPI.schedule(() -> {
            long l = a ^ 0x171915CA5018L;
            try {
                if (field63 == null) {
                    Globals.mc.method_1507(new class_526(new class_442()));
                    return;
                }
            }
            catch (class_151 class_1512) {
                throw AutoReconnect.a(class_1512);
            }
            class_412.method_36877(new class_500(new class_442()), Globals.mc, class_639.method_2950(AutoReconnect.field63.field_3761), field63, (5 >> 3) != 0, (class_9112)((Object)((class_437)((Object)((class_310)((Object)((class_639)((Object)((class_642)((Object)((class_9112)null)))))))))));
        });
    }

    @Override
    public void onEnable() {
        long l = a ^ 0x404AD8EE7F13L;
        this.invoke14 = System.currentTimeMillis();
    }

    public AutoReconnect() {
        super("AutoReconnect", "Automatically reconnect to servers", ModuleCategory.MISC);
        long l = a ^ 0x542C3E8CCD0BL;
        AutoReconnect module_7A6F06 = this;
        AutoReconnect module_7A6F062 = this;
        AutoReconnect module_7A6F063 = this;
        long unused0 = 0x7D8E7AABF580375L ^ l;
        long unused1 = 0x618B06FCECAB11E6L ^ l;
        AutoReconnect module_7A6F064 = this;
        long unused2 = 0x14B6D27CEB7E224BL ^ l;
        module_7A6F063.field72 = new NumberSetting<Double>("Delay", 5.0, 1.0, 60.0).incremental(0.1);
        AutoReconnect module_7A6F065 = this;
        long unused3 = 0x7D322212D3BAA293L ^ l;
        module_7A6F063.field234 = new BooleanSetting("Hide", 3 >> 2);
        module_7A6F063.y = null;
        module_7A6F062.string146 = null;
        module_7A6F062.field356 = null;
        AutoReconnect module_7A6F066 = this;
        long unused4 = 0x35469598D184FAB1L ^ l;
        module_7A6F06.field188 = new DecimalFormat("qFb");
        field99 = module_7A6F06;
        Setting[] settingArray = new Setting[2];
        settingArray[3 & 4] = this.field72;
        settingArray[5 >> 2] = this.field234;
        module_7A6F06.registerSettings(settingArray);
    }

    @Override
    public boolean isListening() {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x430ED4C10178L;
                int n = RusherhackImpl33.field535();
                try {
                    try {
                        bl = (Boolean)this.field234.getValue();
                        if (n == 0) break block5;
                        if (!bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw AutoReconnect.a(class_1512);
                    }
                    return (3 >> 1) != 0;
                }
                catch (class_151 class_1513) {
                    throw AutoReconnect.a(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

    @Subscribe
    private void string151(EventImpl7 object) {
        long l = a ^ 0x36CC567B80E6L;
        AutoReconnect module_7A6F06 = object2;
        Object object2 = object;
        object = module_7A6F06;
        field63 = ((EventImpl7)object2).field265();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    @Subscribe
    private void field114(EventScreen$BuildButtons object2) {
        Object object3;
        Object object4;
        Iterator<class_4068> iterator;
        int n;
        long l;
        block23: {
            l = a ^ 0x7EECF8A903D1L;
            n = RusherhackImpl33.field535();
            AutoReconnect module_7A6F06 = iterator;
            iterator = object2;
            object2 = module_7A6F06;
            object3 = object4 = ((EventScreen)((Object)iterator)).getScreen();
            try {
                try {
                    if (n == 0) break block23;
                    if (!(object3 instanceof class_419)) return;
                }
                catch (class_151 class_1512) {
                    throw AutoReconnect.a(class_1512);
                }
                object3 = object4;
            }
            catch (class_151 class_1513) {
                throw AutoReconnect.a(class_1513);
            }
        }
        class_419 class_4192 = (class_419)object3;
        ((EventScreen$BuildButtons)((Object)iterator)).getElements().remove(((AutoReconnect)object2).y);
        ((EventScreen$BuildButtons)((Object)iterator)).getElements().remove(((AutoReconnect)object2).string146);
        ((EventScreen$BuildButtons)((Object)iterator)).getElements().remove(((AutoReconnect)object2).field356);
        object4 = Globals.mc.method_22683();
        int n2 = ((class_1041)object4).method_4486();
        class_4068 class_40682 = null;
        iterator = ((EventScreen$BuildButtons)((Object)iterator)).getElements().iterator();
        block20: while (true) {
            Iterator<class_4068> iterator2 = iterator;
            while (iterator2.hasNext()) {
                Object object5;
                class_4068 class_40683;
                block30: {
                    Object object6;
                    block29: {
                        class_4068 class_40684;
                        block27: {
                            block28: {
                                block26: {
                                    int n3;
                                    int n4;
                                    block25: {
                                        class_4068 class_40685;
                                        block24: {
                                            class_40685 = iterator.next();
                                            try {
                                                if (n == 0) break block24;
                                                if (!(class_40685 instanceof class_4185)) continue block20;
                                            }
                                            catch (class_151 class_1514) {
                                                throw AutoReconnect.a(class_1514);
                                            }
                                            class_40685 = class_40683;
                                        }
                                        class_40683 = (class_4185)class_40685;
                                        try {
                                            int n3 = ((class_339)class_40683).method_46426();
                                            n3 = n2 / 2 - 101;
                                            if (n == 0) break block25;
                                            if (n4 < n3) continue block20;
                                        }
                                        catch (class_151 class_1515) {
                                            throw AutoReconnect.a(class_1515);
                                        }
                                        try {
                                            class_40684 = class_40683;
                                            if (n == 0) break block26;
                                            int n3 = ((class_339)class_40684).method_46426();
                                            n3 = n2 / 2 + 101;
                                        }
                                        catch (class_151 class_1516) {
                                            throw AutoReconnect.a(class_1516);
                                        }
                                    }
                                    try {
                                        if (n4 > n3) {
                                            iterator2 = iterator;
                                            continue;
                                        }
                                    }
                                    catch (class_151 class_1517) {
                                        throw AutoReconnect.a(class_1517);
                                    }
                                    class_40684 = class_40682;
                                }
                                try {
                                    try {
                                        try {
                                            if (n == 0) break block27;
                                            if (class_40684 == null) break block28;
                                        }
                                        catch (class_151 class_1518) {
                                            throw AutoReconnect.a(class_1518);
                                        }
                                        Object object6 = ((class_339)class_40683).method_46427();
                                        object6 = ((class_339)class_40682).method_46427();
                                        if (n == 0) break block29;
                                    }
                                    catch (class_151 class_1519) {
                                        throw AutoReconnect.a(class_1519);
                                    }
                                    if (object5 <= object6) continue block20;
                                }
                                catch (class_151 class_15110) {
                                    throw AutoReconnect.a(class_15110);
                                }
                            }
                            class_40684 = class_40683;
                        }
                        try {
                            object5 = ((class_339)class_40684).method_25368();
                            if (n == 0) break block30;
                            object6 = 150;
                        }
                        catch (class_151 class_15111) {
                            throw AutoReconnect.a(class_15111);
                        }
                    }
                    if (object5 != object6) continue block20;
                    object5 = 200;
                }
                class_4068 class_40686 = class_40683;
                ((class_339)class_40686).method_46421(((class_339)class_40686).method_46426() - 25);
                ((class_339)class_40686).method_25358((int)object5);
                if (n == 0) break block20;
                continue block20;
            }
            break;
        }
        long unused0 = 0x648516C1CEE5A21AL ^ l;
        ((AutoReconnect)object2).y = class_4185.method_46430(class_2561.method_43470("Reconnect"), (class_4185.class_4241)((Object)((class_2561)((Object)((class_4185.class_4241)object -> {
            long l = a ^ 0x562C646AD8B3L;
            AutoReconnect module_7A6F06 = object2;
            Object object2 = object;
            object = module_7A6F06;
            ((AutoReconnect)((Object)object)).field316();
        }))))).method_46437(((class_339)class_40682).method_25368(), ((class_339)class_40682).method_25364()).method_46433(((class_339)class_40682).method_46426(), ((class_339)class_40682).method_46427() + ((class_339)class_40682).method_25364() + 2).method_46431();
        long unused1 = 0x4561D2C7D8257F14L ^ l;
        ((AutoReconnect)object2).string146 = class_4185.method_46430(class_2561.method_43470(PlayerMessage.$("<enc:30760c5>")), (class_4185.class_4241)((Object)((class_2561)((Object)((class_4185.class_4241)object -> {
            long l = a ^ 0x601D373C5602L;
            AutoReconnect module_7A6F06 = object2;
            Object object2 = object;
            object = module_7A6F06;
            ((ToggleableModule)((Object)object)).toggle();
        }))))).method_46437(((AutoReconnect)object2).y.method_25368(), ((AutoReconnect)object2).y.method_25364()).method_46433(((AutoReconnect)object2).y.method_46426(), ((AutoReconnect)object2).y.method_46427() + ((AutoReconnect)object2).y.method_25364() + 2).method_46431();
        Object object8 = object2;
        object8 = object2;
        long unused2 = 0x39C15EACD3670D2DL ^ l;
        ((AutoReconnect)object2).field356 = new Rusherhack$155((AutoReconnect)object2, ((AutoReconnect)object2).string146.method_46426(), ((AutoReconnect)object2).string146.method_46427() + ((AutoReconnect)object2).string146.method_25364() + 2, ((AutoReconnect)object2).string146.method_25368(), ((AutoReconnect)object2).string146.method_25364(), class_2561.method_43470("Delay: " + ((AutoReconnect)object8).field188.format(((AutoReconnect)object8).field72.getValue()) + "s"), (Double)((AutoReconnect)object2).field72.getValue() / ((AutoReconnect)object2).field72.getMaximum());
        ((IMixinScreen)((Object)class_4192)).invokeAddRenderableWidget((class_364)((AutoReconnect)object2).y);
        ((IMixinScreen)((Object)class_4192)).invokeAddRenderableWidget((class_364)((AutoReconnect)object2).string146);
        ((IMixinScreen)((Object)class_4192)).invokeAddRenderableWidget((class_364)((AutoReconnect)object2).field356);
    }

    @Subscribe
    private void decode2(EventScreen$Initialize object) {
        block4: {
            block5: {
                long l = a ^ 0x745EBDBA9CF7L;
                int n = RusherhackImpl33.field192();
                AutoReconnect module_7A6F06 = object2;
                Object object2 = object;
                object = module_7A6F06;
                try {
                    try {
                        if (n != 0) break block4;
                        if (((EventScreen)object2).getScreen() instanceof class_419) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw AutoReconnect.a(class_1512);
                    }
                    return;
                }
                catch (class_151 class_1513) {
                    throw AutoReconnect.a(class_1513);
                }
            }
            ((AutoReconnect)object).invoke14 = System.currentTimeMillis();
        }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3C07;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoReconnect", exception);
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
            AutoReconnect.c[n2] = AutoReconnect.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoReconnect.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoReconnect" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x25FD;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoReconnect", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoReconnect.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoReconnect.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoReconnect" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 17;
            case 1 -> 57;
            case 2 -> 60;
            case 3 -> 22;
            case 4 -> 52;
            case 5 -> 0;
            case 6 -> 43;
            case 7 -> 23;
            case 8 -> 24;
            case 9 -> 63;
            case 10 -> 21;
            case 11 -> 27;
            case 12 -> 18;
            case 13 -> 38;
            case 14 -> 16;
            case 15 -> 4;
            case 16 -> 20;
            case 17 -> 5;
            case 18 -> 47;
            case 19 -> 3;
            case 20 -> 53;
            case 21 -> 41;
            case 22 -> 54;
            case 23 -> 15;
            case 24 -> 59;
            case 25 -> 36;
            case 26 -> 31;
            case 27 -> 14;
            case 28 -> 1;
            case 29 -> 55;
            case 30 -> 61;
            case 31 -> 28;
            case 32 -> 8;
            case 33 -> 51;
            case 34 -> 9;
            case 35 -> 37;
            case 36 -> 11;
            case 37 -> 35;
            case 38 -> 40;
            case 39 -> 32;
            case 40 -> 42;
            case 41 -> 19;
            case 42 -> 25;
            case 43 -> 48;
            case 44 -> 7;
            case 45 -> 2;
            case 46 -> 33;
            case 47 -> 50;
            case 48 -> 34;
            case 49 -> 13;
            case 50 -> 56;
            case 51 -> 12;
            case 52 -> 10;
            case 53 -> 44;
            case 54 -> 62;
            case 55 -> 49;
            case 56 -> 29;
            case 57 -> 26;
            case 58 -> 39;
            case 59 -> 30;
            case 60 -> 45;
            case 61 -> 46;
            case 62 -> 6;
            default -> 58;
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
        AutoReconnect.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "\u0016\u0001LH\u0001*\u001d\u000e]\u0007|?\u000f\u0014_D";
        objectArray[1] = Long.TYPE;
        AutoReconnect.k[1] = "java/lang/Long";
        objectArray[2] = "i#+\u0000dku9)\\~\u007fe:bMzwc?8\u0000\u007fsv=b\u0352";
        objectArray[3] = Integer.TYPE;
        AutoReconnect.k[3] = "java/lang/Integer";
        objectArray[4] = "dpZI-\u0018xjX\u00157\fhi\u0013\u00043\u0004nlII>\u001db,X\u0011:\u0003\u007fq\u0013\u00043\u0004nlII,\u000eygX\tq(}gS\u0013\f\u000eygX\t";
        objectArray[5] = "f.s?\u0007Uf.dc\u000bZ|ed}\u000bO{\u00143\"]";
        objectArray[6] = "C(&qRe_2$-HqO1o<LyI45qI}\\6o\u016a";
        objectArray[7] = "\u0014@k\b<X\u0014@|T0W\u000e\u000b|J0B\tz.\u0013`";
        objectArray[8] = "61C]X-61T\u0001T\",zT\u001fT7+\u000b\u0001G\u0007";
        objectArray[9] = "m\u0000\u0007Wj\fq\u001a\u0005\u000bp\u0018a\u0019N\u001at\u0010g\u001c\u0014Wq\u0014r\u001eN\u001cn\u001cl\u0006\u0013W\u007f\u0018o\u0017N\u039b";
        objectArray[10] = "Z[\u007f6.6Z[hj\"9@\u0010ht\",Ga?){j";
        objectArray[11] = "aW`2N\u001faWwnB\u0010{\u001cwpB\u0005|m&)\u0015G";
        objectArray[12] = "`=\u0010Jj<`=\u0007\u0016f3zv\u0007\bf&}\u0007PU?`*;\b\u0005t&QlVP6";
        objectArray[13] = "1KAU\u000fo1KV\t\u0003`+\u0000V\u0017\u0003u,q\u0001JZ3{MY\u001a\u0011u\u0000\u0019\rOR";
        objectArray[14] = Void.TYPE;
        AutoReconnect.k[14] = "java/lang/Void";
        objectArray[15] = "p\ro\u0018\u0012Wl\u0017mD\bC|\u0014&U\u000fPzQ{S\u0014Vv\u0011o\u00183Gk\u000baX\u0007";
        objectArray[16] = ")\u001b)s|\u0002\"\u00148<\u001d\f)\u001f<f";
        objectArray[17] = "*\u0017O\b.\u001b6\rMT4\u000f&\u000e\u0006E0\u0007 \u000b\\\b=\u001e,K]R5\u00026KGD6\u000b&\u0011[\b\f\u0002$\u001cMT\u0015\u00005\u0010\\";
        objectArray[18] = "L1Ej\\kG>T%!sT9]l";
        objectArray[19] = "l\u0010\u007fX\u0014\u001fl\u0010h\u0004\u0018\u0010v[h\u001a\u0018\u0005q*:FMG";
        objectArray[20] = "u=n\u001e\u001emi'lB\u0004yy$'S\u0000q\u007f!}\u001e\rhsa|D\u0005tiafR\u0006}y;z\u001e<t{6lB!}i<hW\t";
        objectArray[21] = "\u0010D\n\u001abf\u000eL\u0010U\u0005g\u001fW\u001d\u000f#a";
        objectArray[22] = "qhe9K\rqhreG\u0002k#r{G\u0017lR$%\u0013T";
        objectArray[23] = "N7|cd#P?f,\u0006?W\"";
        objectArray[24] = "\u0013J\u001c*]\u0017\u0018E\re7\u0014\fI\u0006.";
        objectArray[25] = Double.TYPE;
        AutoReconnect.k[25] = "java/lang/Double";
        objectArray[26] = Boolean.TYPE;
        AutoReconnect.k[26] = "java/lang/Boolean";
        objectArray[27] = "\t(]1\n-\u00061_~`<\u0000 F1H\u001f\f;F1P";
        objectArray[28] = "59+\\k^)#)\u0000qJ9 b\u0011uB?%8\\x[3e)\u0004|E.8b\u0011uB?%8\\jH(.)\u001c7n,.\"\u0006JH(.)\u001c=i/\" \u0016[^.?#\u001cj";
        objectArray[29] = "]\u0003w\\FlA\u0019u\u0000\\xQ\u001a>\u0011[kW_c\u0017@m[\u001fw\\zl_\u0013u\u0000g|F\u0005y\u001cS";
        objectArray[30] = "\u0012\u001cQJ)t\u0019\u0013@\u0005Im\u0015\u001fBY";
        objectArray[31] = "p\u00016\bQ\u001dl\u001b4TK\t|\u0018\u007fEO\u0001z\u001d%\bB\u0018v]0E@\rl\u0000>TPFx\u00068\bj%v\u000b8Hp\u000bm\u00164H";
        objectArray[32] = "L4,E,?L4;\u0019 0V\u007f;\u0007 %Q\u000ek]u";
        objectArray[33] = "\u001b|\u0012\f.V\u001b|\u0005P\"Y\u00017\u0005N\"L\u0006FU\u0013s";
        objectArray[34] = "\u0012yaG\u000f5\u0012yv\u001b\u0003:\b2v\u0005\u0003/\u000fC&\\U";
        objectArray[35] = " ^?t\"'<D=(83,Gv9<;*B,t1\"&\u0002\u001f6?0.@+";
        objectArray[36] = "k\boZ\u000b\u0015w\u0012m\u0006\u0011\u0001g\u0011&\u0017\u0016\u0012aT{\u0011\r\u0014m\u0014oZ;\u000fk\u0016m\u0015\u00173a\u000e|\u001d\u0017\u0007";
        objectArray[37] = "\u0005D\u001e.\u0002\u000f\u000eK\u000fan\f\u0000I\r.B";
        objectArray[38] = "\u0015>,s\fz\t$./\u0016n\u0019'e>\u0012f\u001f\"?s\u001f\u007f\u0013b-8\u001f{\u000f>.s\u0013`\u001e9'8PB\u0015(>1\u001bL\u001b8.:\u0011}\u0003";
        objectArray[39] = "\u0004O-OM@\u0018U/\u0013WT\bVd\u0002S\\\u000eS>O^E\u0002\u0013,\u0004^A\u001eO/ORZ\u000fH&\u0004\u0011x\u0004Y?\rZ";
        objectArray[40] = "\u0015D\u007f^\u001e\\<}cD\u001c\u0000&isGW\u0011!zu\u0002\n\u0017:|yB\u001e\\\u001dmdX\u0010\u001c)3";
        objectArray[41] = "\u001a\u007fl\u0001`\u0004\u0006en]z\u0010\u0016f%L~\u0018\u0010c\u007f\u0001{\u001c\u0005a%\u03b5";
        objectArray[42] = "\u001f#[\u001er5\u001f#LB~:\u0005hL\\~/\u0002\u0019\u001e\u0002+";
        objectArray[43] = "Yuha1\u000fEoj=+\u001bUl!,/\u0013Si{a\"\n_)j9&\u0014Bt!=&\u0014Rb}a\u0006\fSi{\u001d&\u0014Rb}\u001c \bSba";
        objectArray[44] = "UMbk[*IW`7A>YT+&E6_QqkH/S\u0011c H+OM`kD0^Ji \u0007\u000bUXb)L>XS`\bF;OS`";
        objectArray[45] = "_;O\u001fK^_;XCGQEpX]GDB\u0001\u000f\u0000\u0014";
        objectArray[46] = "\\'u=\u0004\u0001\\'ba\b\u000eFlb\u007f\b\u001bA\u001d7 P";
        objectArray[47] = "\u0010S)xa}\u0010S>$mr\n\u0018>:mg\ridg=&";
        objectArray[48] = "\u000f\n[b\u0001\u007f\u0013\u0010Y>\u001bk\u0003\u0013\u0012/\u001fc\u0005\u0016Hb\u0012z\tVn9\u0000b\u0005\nt-\u0010a!(u";
        objectArray[49] = "\u0014\u00119WR\u0003\u001f\u001e(\u0018.\u001a\u0010\u001e.T\u0010\n";
        objectArray[50] = "Uv\rX\u0004J\u0015.\r\u0011c\u0105itZ@\u0012U\u00114\u0002@[";
        objectArray[51] = "L6\u001a:Yl\u001c4\u001a{gs\u001e!\u0011m\u000bAI`J4[\u0016I:\nw\u0006'\u0018c\u0015ig";
        objectArray[52] = "Y\u0010j\u0010?|_N{\u000f\\\u04ac\"\u0014v\t?fNKp\u00016\u001c";
        objectArray[53] = "7)][m0,zE\u0010\u0012q>rILUaWvQYxv&&[\u001bt\u000f7)][m0,zE\u0010\u0012";
        objectArray[54] = "fK\u0007/C\u0015$EX$:\u0015uVZ:V'#\u0014\nb\u0005p$\u0011V#\u0003\u000f'UT!:\u0016#@\u00031[H`F\u0006]E\u0011)\u0016V3@\n$\u001b:`D\f\u007f\u0013]\"X\u001ev*[<Y\u0013bF\u0004:Q\u001a\u0018UG2\u0000\u000f%L\u0002a\u0000p)Q\u0004>\u0005@(KT::";
        objectArray[55] = "3\u0002\u0013[x!c\u0000\u0013\u001aF>a\u0015\u0018\f*\f0WDP~[3\u0010\u0014\u0005vep\f\u001c\u0012Fkq\u0007\u0019\u001a8k~\u000b\u0012kw`5\u0013\u001e\r|$a\u000bx";
        objectArray[56] = "!By;*O>\u00031~KD0O\u0018l1F0UC;pG#\n<84E!3";
        objectArray[57] = ":kKk\u0016\n)=\\ql\u0002=-pg\b\u0010=QD>\u0011\u001f1iAsUUP";
        objectArray[58] = "H\"\r(\n3O8\tvxx#$Sw\u0000&St\rm\u0017TOs\u000fh\n$\u001f-\u0015\u007fx";
        objectArray[59] = "\u0003\u0014=\u001dBt\n@8Osw\u0002V1\u0010\u001fES\u0016aIs(\bQ,\u0016ByQN2w";
        objectArray[60] = "kzk}Ny,a36<RSEE\rEswn|c\u0002h/%";
        objectArray[61] = "DohhF\n\u0014mh)x\u0015\u0016xc?\u0014'A98eEpD}o6HN\u0007ag!xA\u0000:`gH@\u001ajdX";
        objectArray[62] = "y]vT(~k\u0006i\u0014Fo\u0014\u000b?K>1d[aQ)Cx\\cT43(\u0002yCF";
        objectArray[63] = "Ik7q6jB/ciPi\u0015,nl<[Dn20k\fB7uv1=\u0013njhP6\u001f+sjagF4m\u000ba7A*hmjs\u00152\u000e";
        objectArray[64] = "+*\u0018{\u000316t\u0010k\u007f$4(\rx\u0016(\r&\rh\u0012N2.\nv\u0005\"m(\u0002\u007f\u007f";
        objectArray[65] = "\u007fC8i%!u\u0010niIxlM{{5~j lo4us\\fx*h\u0010";
        objectArray[66] = "\u001a\u0002\u0002aR\u001fKYI=*\u0236$\u000f\u0006pMICM\u001abDp";
        objectArray[67] = "ai{o\"1j-/wD2=.\"r(\u0000ll~.}Wo9)%z-?;)dD";
        objectArray[68] = "\r\"2\u0015i\u0007\u0016q*^\u0016T\n`1\u000b{f\u0004y&\u0002\u0016X\be1\u0016g\b\u0002'=o";
        objectArray[69] = "^xWLy\u0019\u001e W\u0005\u001e\u054ebyUV._\u0018)WVo";
        objectArray[70] = "\u0005\rFmH\u001eEUF$/\u017f9\nC|\u0012\u0005_NK{R";
        objectArray[71] = "OMH# DJVE.LO]P\u0019x }\n\u001dD'LF\u000bK\u0001m<\u0016UQ\u0016\u001f3K\u0001\u0010\u0015q6P\f\u001dy";
        objectArray[72] = "?L9%\u001b1oN9d%.m[2rI\u001c<\u0019n/\u001bK:@)hDzk\u00196v%";
        objectArray[73] = "r\u0006\u0000\u0002,!0\u001a\u0012\u000b\u0015(.\u0015\u0018\tB}pFEey}(\u0000\u000e\u0015)#2\u0017";
        objectArray[74] = "@jTE6~_0NDT+E!@K(EHkXP5}M&\u001c\u001aT)\u0019<]P$yG&J\"";
        objectArray[75] = "qgU.\u0015E-#\u001btiZ\u007f!i+\u0004P\u007f;X4iZqd_#QP\"2_O";
        objectArray[76] = "Gf6\f\u0005XZ8>\u001cyYVg:\u000f>I?b&\u0001\u001a]S= \t\u0013'Gf6\f\u0005XZ8>\u001cy";
        objectArray[77] = "E\u001d& d\u0018\u0005E&i\u0003\u02f6y\u00124o`_I\u0013.?d`";
        objectArray[78] = "\u0011\n^\u0017y\u0018\u0012QR\u0015\u0006\r\u0012\u0017L\u001dj?FS\u001cG<h@\u0012@\u00146V\u0003\u000eH\u0003\u0006\u0006\u001e\u0019A\u0005v\u0005E\u0015Cz";
        objectArray[79] = "\\h3yxGO=3l\nWYj4do[Y}'m\nVZy$p{\u0006P;(\ti_Bq<xz\nBdN";
        objectArray[80] = "{+!K!\rs-*J\u0018\by1(Nu s#\u0015@~\u0005r5&G|\u0004@.#Bu\u0015\u001f*/QqX$0.Btiz/3D)R`. A\u0018";
        objectArray[81] = "g4\u001bPbIa`\u0017\u0019\u0019\\zd\u0019\u0007N\u000b#7Eke\u000f}2\u0006\u0010c[q{";
        objectArray[82] = "&\u000f\u001a=7\u0006-KN%Q\u0005zHC =7+\n\u001f|n`-SX:0Q|\nG$QZpO^&`\u000b)P@G`[.NE!k\u001fzV#";
        objectArray[83] = ">j\t\u0005*N9q\u0015\u0018SL$d\b\u001f>0rpY\u0018l\u0000sj\t\u001cS";
        objectArray[84] = "\u0015\n k\f>KI&n`:\u001eM*5\f\bI\u000btb[_\u001f\u000f&8Q9\u0016[#j`";
        objectArray[85] = "<K\u000b\u0014kA|\u0013\u000b]\f\u03aa\u0000\u0013\u0007U4]=\u000f\bZ~";
        objectArray[86] = "I0T\fR\u0013\u0017sR\t>\u0017Bw^RR%\u00166\u0006\n>N\u0014g@\fAMPeB5\u000f\t\u0011h\u0001\u0005\u000e\u0013Al>";
        objectArray[87] = "\u007fU?\u0006|4/W?GB+-B4Q.\u0019z\u0003o\brNzY/K#\u007f+\u00000UB";
        objectArray[88] = "\u0016g&~L\u0017\u001c4p~ U\u0014ax{M/\u00134bwA\u0017\u0016y&= N\u0018g|\u007fL\u0011\u001eou\u0005";
        objectArray[89] = "%\u001b\u0011\u0017\u000evu\u0019\u0011V0iw\f\u001a@\\[&NF\u001d\t\f \u0017\u0001ZQ=qN\u001eD0=aN\u0019\u0018\u0000<{\u001e\u001d'";
        objectArray[90] = "=\fQ^aJ?[\u0005\r\u001b\u01f6\u0007\u000e\t\u0018fG6_P\u0007x&";
        objectArray[91] = "^\u0011%f){T\u0006;{Ja^\u001c$\n 7N\u001e92%z\nTX";
        objectArray[92] = "55P|fgv)XkV<g0\\u:\u000e6w\u0000-nYfw[j$)6)A}V7k>Qm&402S\u0012";
        objectArray[93] = "iB_|b#bSYl_3~B[l#$ivWk#(uBA\u0017$pl\u0016Qz$yr\u0014:&$wp\u0012\n'>'t-";
        objectArray[94] = "\u0005zM^Er\u000fmSC&n\u0001|v_VrhfQQEt\u00049WYL\u000e";
        objectArray[95] = "W,=rj|\u0017t=;\r\u01dekperjfPo?hk";
        objectArray[96] = "\u000fNLGHN_LL\u0006vQ]YG\u0010\u001ac\n\u0018\u001cJF4\nB\\\n\u0017\u0005[\u001bC\u0014v\u0005K\u001bDHF\u0004QK@w";
        objectArray[97] = "7Ala@\u0019w\u0019l('\u0273\u000b\u0007in\u0018^l\u001ffk\u001a";
        objectArray[98] = "<>\u0011t*\u0019?e\u001dvU\f?#\u0003~9>h`](oi.b\u0005\".\u0012(6\tkU\u00073-\u000ef%\u0004h!\f\u0019";
        objectArray[99] = "\u0018\u00195\t\u0014r\u001aNaZn\u04d3\"\u001bmO\u0013\u007f\u0013J4P\r\u001e";
        objectArray[100] = "L'\u0015#[bJs\u0019j wQw\u0017tw \b$J\u0018\\$V!\bcZpZh";
        objectArray[101] = "\u0013J\u0014\u0013\u0005L\u001dX\raU\u0000WL\u001d\u0007B!LS\u001d$_\u0019IW\u000ba\u0007\u0011M\u000b\u0013\u0007C\u0019JKp";
        objectArray[102] = "y;C1\u0007,)9Cp93+,HfU\u0001zn\u0014;\u0006V|7S|Xg-nLb9";
        objectArray[103] = "T9G\u000b[\u000eGlG\u001e)\u0010Z,\u007f\u0012Y\u001eR-_{J\u0001Y-\u0001BGOF(:";
        objectArray[104] = "\u000bloiW\u0001K4o 0\u01707oxdW@P-dv^";
        objectArray[105] = "o\u0010|8$@.\u0012e:_]t\u001ejl\"Br~vc$LfCnk!I\u001fO|><\u0019/Nfn8&";
        objectArray[106] = "N\u007fI\u0000r+D&P\u0014\u001dx\u0018:i\u0004gz\u0018 2S&{\u000b\u007fMPby\tF";
        objectArray[107] = "\u0019lR\u000fNQY4RF)\u0133%1R\u0003Y[T\"\u0007\u0003L";
        objectArray[108] = "|l/\tzV{w3\u0014\u0003IzQ&\u0018lLlaA\u0016bKbw-IdCk\r";
        objectArray[109] = "nW\u001aN)R.\u000f\u001a\u0007NCRT\u001cQ)\u0011,\b\u0002Cu*o\u0006\u001dXuT3\u0018\u000f\u0004N";
        objectArray[110] = "\u001aw0xn;Z/01\t2&v2b9}\\&0bx";
        Object[] objectArray2 = objectArray;
        objectArray[111] = "v<gsQna1p3`7zA}0\nk} #s\fn";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AutoReconnect.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                AutoReconnect.j[n] = clazz = Class.forName(k[n]);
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
        Field field = AutoReconnect.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AutoReconnect.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AutoReconnect.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoReconnect.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoReconnect.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoReconnect.o(clazz3, string2, clazz2)) != null) {
                    AutoReconnect.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoReconnect.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoReconnect.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoReconnect.D(1142156604093444L, 0L);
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
        Method method = AutoReconnect.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AutoReconnect.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AutoReconnect.C(l, l2);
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
                clazz3 = AutoReconnect.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoReconnect.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoReconnect.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoReconnect.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoReconnect.D(1142156604093444L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoReconnect.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoReconnect.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoReconnect.D(1142156604093444L, 0L);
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
            if (c == '\u00fa' || c == 'u' || c == 'y' || c == '\u00e5') {
                field = AutoReconnect.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fa' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'u' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'y' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AutoReconnect.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AutoReconnect.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AutoReconnect" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AutoReconnect.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoReconnect.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoReconnect.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

