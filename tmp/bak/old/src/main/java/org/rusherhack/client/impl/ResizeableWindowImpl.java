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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_419;
import net.minecraft.class_437;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.gui.IMixinDisconnectedScreen;
import org.rusherhack.client.api.events.client.screen.EventScreen$Change;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.JsonSerializableImpl;
import org.rusherhack.client.impl.Rusherhack$23;
import org.rusherhack.client.impl.ResizeableWindowImpl3;
import org.rusherhack.client.impl.ListView$3;
import org.rusherhack.client.impl.PopupWindow$3;
import org.rusherhack.client.impl.PopupWindow$4;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ListItemContent$6;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ResizeableWindowImpl
extends ResizeableWindow {
    private final TabbedView string114;
    private final ListView<ListItemContent$6> field53;
    private final TextComponent field485;
    private final List<ListItemContent$6> field30;
    private final List<ListItemContent$6> invoke28;
    private final BooleanSetting string69;
    public static ResizeableWindowImpl string30;
    private boolean method14;
    private final ListView<ListItemContent$6> field34;
    private static final long c;
    private static final String[] e;
    private static final String[] p;
    private static final Map q;
    private static final long[] r;
    private static final Integer[] s;
    private static final Map t;
    private static final Object[] u;
    private static final String[] D;

    public void field319(String object) {
        long l = c ^ 0x2DAEBE9363CBL;
        ResizeableWindowImpl c_34358E = object2;
        Object object2 = object;
        object = c_34358E;
        ((ResizeableWindowImpl)object).field485.setText((String)object2);
    }

    @Override
    public WindowView getRootView() {
        long l = c ^ 0x641D5C8E6F0BL;
        return this.string114;
    }

    public ResizeableWindowImpl() {
        super("Alt Manager", 460.0, 100.0, 250.0, 200.0);
        block6: {
            boolean bl;
            long l;
            block8: {
                block7: {
                    ResizeableWindowImpl c_34358E;
                    l = c ^ 0x24793F5B422BL;
                    ResizeableWindowImpl c_34358E2 = iScrollable2;
                    CallSite callSite = ResizeableWindowImpl.o("X", (long)2037887262562177278L, (long)l);
                    ResizeableWindowImpl c_34358E3 = c_34358E2;
                    long unused0 = 0x6188AB956A55FE22L ^ l;
                    ResizeableWindowImpl c_34358E4 = c_34358E2;
                    c_34358E2.invoke28 = ResizeableWindowImpl.o("X", new ArrayList(), (long)2041239980174488154L, (long)l);
                    ResizeableWindowImpl c_34358E5 = c_34358E2;
                    c_34358E2.field30 = ResizeableWindowImpl.o("X", new ArrayList(), (long)2041239980174488154L, (long)l);
                    ResizeableWindowImpl.o("\u00e9", (Object)c_34358E2, (3 & 5) != 0, (long)2041686292627194041L, (long)l);
                    ResizeableWindowImpl c_34358E6 = c_34358E2;
                    long unused1 = 0x49B650D814B83D1EL ^ l;
                    c_34358E3.string69 = new BooleanSetting((String)((Object)ResizeableWindowImpl.o("X", "AutoReauth", (long)2040912423511565336L, (long)l)), (Boolean)((Object)ResizeableWindowImpl.o("X", (2 & 5) != 0, (long)2042153484374463150L, (long)l)));
                    ResizeableWindowImpl.o("a", (ResizeableWindowImpl)c_34358E3, (long)2042353573376564543L, (long)l);
                    Setting[] settingArray = new Setting[2 ^ 3];
                    settingArray[2 & 5] = ResizeableWindowImpl.o("\u00c3", (Object)c_34358E2, (long)2042078797462934034L, (long)l);
                    ResizeableWindowImpl.o("l", (Object)c_34358E3, (Object)settingArray, (long)2038361269931531255L, (long)l);
                    CallSite callSite2 = callSite;
                    try {
                        long unused2 = 0x1B756D6A5983FABBL ^ l;
                        ResizeableWindowImpl.o("l", (Object)c_34358E2, (Object)new VectorGraphic((String)((Object)ResizeableWindowImpl.o("X", "rusherhack/graphics/windows/altmanager_window.svg", (long)2043953317274555668L, (long)l)), (int)64, (int)64), (long)2041640158934185970L, (long)l);
                        c_34358E = c_34358E2;
                    }
                    catch (Exception exception) {
                        long unused3 = 0x62012D64DD949C06L ^ l;
                        Object[] objectArray = new Object[2 ^ 3];
                        objectArray[3 & 4] = exception;
                        ResizeableWindowImpl.o("l", (Object)ResizeableWindowImpl.o("\u00f3", (long)2040554654509357606L, (long)l), (Object)ResizeableWindowImpl.o("X", "Failed to load icon for AltManager window", (long)2040912423511565336L, (long)l), (Object)objectArray, (long)2043619924480395572L, (long)l);
                        c_34358E = c_34358E2;
                    }
                    ResizeableWindowImpl.o("l", (Object)c_34358E, (double)200.0, (long)2038100236477504423L, (long)l);
                    ResizeableWindowImpl.o("l", (Object)c_34358E2, (double)100.0, (long)2041302325974761225L, (long)l);
                    ResizeableWindowImpl c_34358E7 = c_34358E2;
                    long unused4 = 0x5CE430FDE568D473L ^ l;
                    ResizeableWindowImpl c_34358E8 = c_34358E2;
                    c_34358E2.field53 = new ListView$3(c_34358E8, (String)((Object)ResizeableWindowImpl.o("X", "Accounts", (long)2043953317274555668L, (long)l)), (List)((Object)ResizeableWindowImpl.o("\u00c3", (Object)c_34358E8, (long)2042975828361161873L, (long)l)));
                    ResizeableWindowImpl c_34358E9 = c_34358E2;
                    long unused5 = 0xCE02DB0E3C3E749L ^ l;
                    ResizeableWindowImpl c_34358E10 = c_34358E2;
                    c_34358E7.field34 = new ListView$3(c_34358E10, (String)((Object)ResizeableWindowImpl.o("X", "Favorites", (long)2040912423511565336L, (long)l)), (List)((Object)ResizeableWindowImpl.o("\u00c3", (Object)c_34358E10, (long)2043074795987877811L, (long)l)));
                    ResizeableWindowImpl c_34358E11 = c_34358E2;
                    long unused6 = 0x4490E6CAD1316292L ^ l;
                    Object[] objectArray = new Object[5 >> 2];
                    objectArray[3 ^ 3] = ResizeableWindowImpl.o("l", (Object)ResizeableWindowImpl.o("l", (Object)ResizeableWindowImpl.o("\u00f3", (long)2043235066206923546L, (long)l), (long)2040995445255515842L, (long)l), (long)2043102264690002551L, (long)l);
                    c_34358E2.field485 = new TextComponent(c_34358E2, (String)((Object)ResizeableWindowImpl.o("X", (Object)ResizeableWindowImpl.o("X", "Logged in as %s", (long)2043953317274555668L, (long)l), (Object)objectArray, (long)2040751887792841603L, (long)l)));
                    long unused7 = 0x5210848B9A3C35FBL ^ l;
                    ResizeableWindowImpl c_34358E12 = c_34358E2;
                    IScrollable iScrollable2 = new ButtonComponent(c_34358E12, (String)((Object)ResizeableWindowImpl.o("X", "Login", (long)2040912423511565336L, (long)l)), () -> {
                        long l = c ^ 0x1F115D360040L;
                        ResizeableWindowImpl c_34358E = iScrollable;
                        IScrollable iScrollable = (ListItemContent$6)((ListView$3)((TabbedView)c_34358E.getRootView()).getActiveTabView()).getSelectedItem();
                        try {
                            if (iScrollable != null) {
                                RusherhackImpl49.field381.invoke44().string16(((ListItemContent$6)iScrollable).A);
                            }
                        }
                        catch (class_151 class_1512) {
                            throw ResizeableWindowImpl.a(class_1512);
                        }
                    });
                    ResizeableWindowImpl.o("l", (Object)iScrollable2, iScrollable -> {
                        long l = c ^ 0x24BA33DBBBCEL;
                        ResizeableWindowImpl c_34358E = iScrollable2;
                        IScrollable iScrollable2 = iScrollable;
                        iScrollable = c_34358E;
                        try {
                            if (((ListView$3)((TabbedView)((ResizeableWindowImpl)iScrollable).getRootView()).getActiveTabView()).getSelectedItem() != null) {
                                return 3 >> 1;
                            }
                        }
                        catch (class_151 class_1512) {
                            throw ResizeableWindowImpl.a(class_1512);
                        }
                        return false;
                    }, (long)2038430074384536222L, (long)l);
                    long unused8 = 0xA9A63CD8B44AF59L ^ l;
                    ResizeableWindowImpl c_34358E13 = c_34358E2;
                    ButtonComponent buttonComponent = new ButtonComponent(c_34358E13, (String)((Object)ResizeableWindowImpl.o("X", "gxB", (long)2043953317274555668L, (long)l)), () -> {
                        long l = c ^ 0x230546EA63A2L;
                        RusherHackAPI.getWindowManager().popupWindow(new PopupWindow$3(this, (2 & 5) != 0));
                    });
                    long unused9 = 0xBA99822A3C13DC7L ^ l;
                    ResizeableWindowImpl c_34358E14 = c_34358E2;
                    ButtonComponent buttonComponent2 = new ButtonComponent(c_34358E14, (String)((Object)ResizeableWindowImpl.o("X", "Offline Login", (long)2040912423511565336L, (long)l)), () -> {
                        long l = c ^ 0x5A0534AC88E9L;
                        RusherHackAPI.getWindowManager().popupWindow(new PopupWindow$4(this));
                    });
                    ComboContent comboContent = new ComboContent(c_34358E2);
                    try {
                        try {
                            ComboContent comboContent2 = comboContent;
                            ResizeableWindowImpl.o("l", (Object)comboContent2, (Object)iScrollable2, (Object)ResizeableWindowImpl.o("\u00f3", (long)2040654240109616973L, (long)l), (long)2040240610480420902L, (long)l);
                            ResizeableWindowImpl.o("l", (Object)comboContent2, (Object)buttonComponent, (Object)ResizeableWindowImpl.o("\u00f3", (long)2040654240109616973L, (long)l), (long)2040240610480420902L, (long)l);
                            ResizeableWindowImpl.o("l", (Object)comboContent2, (Object)buttonComponent2, (Object)ResizeableWindowImpl.o("\u00f3", (long)2040654240109616973L, (long)l), (long)2040240610480420902L, (long)l);
                            ResizeableWindowImpl c_34358E15 = c_34358E2;
                            ResizeableWindowImpl c_34358E16 = c_34358E2;
                            c_34358E2.string114 = new TabbedView((Window)c_34358E2, (List<WindowContent>)((Object)ResizeableWindowImpl.o("X", (Object)ResizeableWindowImpl.o("\u00c3", (Object)c_34358E16, (long)2043570643629024628L, (long)l), (Object)ResizeableWindowImpl.o("\u00c3", (Object)c_34358E16, (long)2043790521809919640L, (long)l), (Object)ResizeableWindowImpl.o("\u00c3", (Object)c_34358E2, (long)2040279145097763378L, (long)l), (Object)comboContent, (long)2044596088335113904L, (long)l)));
                            ResizeableWindowImpl.o("l", (Object)ResizeableWindowImpl.o("\u00f3", (long)2041918916664716462L, (long)l), (Object)c_34358E2, (long)2038879028639691483L, (long)l);
                            if (ResizeableWindowImpl.o("X", (long)2041978616701655372L, (long)l) == false) break block6;
                            if (callSite2 == false) break block7;
                        }
                        catch (Exception exception) {
                            throw ResizeableWindowImpl.o("X", (Object)exception, (long)2044402410913534858L, (long)l);
                        }
                        bl = false;
                        break block8;
                    }
                    catch (Exception exception) {
                        throw ResizeableWindowImpl.o("X", (Object)exception, (long)2044402410913534858L, (long)l);
                    }
                }
                bl = true;
            }
            ResizeableWindowImpl.o("X", (boolean)bl, (long)2044549782025691089L, (long)l);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void string158(EventScreen$Change eventScreen$Change) {
        Object object;
        Object object2;
        String string;
        Iterator<JsonSerializableImpl> iterator;
        Object object3;
        boolean bl;
        block25: {
            Iterator<JsonSerializableImpl> iterator2;
            block24: {
                Iterator<JsonSerializableImpl> iterator3;
                long l;
                block23: {
                    class_437 class_4372;
                    block22: {
                        boolean bl2;
                        block21: {
                            l = c ^ 0x1ADAA4F86D9CL;
                            bl = ResizeableWindowImpl3.field359();
                            ResizeableWindowImpl c_34358E = iterator;
                            try {
                                try {
                                    try {
                                        bl2 = (Boolean)c_34358E.string69.getValue();
                                        if (!bl) break block21;
                                        if (!bl2) return;
                                    }
                                    catch (class_151 class_1512) {
                                        throw ResizeableWindowImpl.a(class_1512);
                                    }
                                    class_4372 = eventScreen$Change.getTo();
                                    if (!bl) break block22;
                                }
                                catch (class_151 class_1513) {
                                    throw ResizeableWindowImpl.a(class_1513);
                                }
                                bl2 = class_4372 instanceof Rusherhack$23;
                            }
                            catch (class_151 class_1514) {
                                throw ResizeableWindowImpl.a(class_1514);
                            }
                        }
                        try {
                            if (bl2) return;
                            class_4372 = eventScreen$Change.getTo();
                        }
                        catch (class_151 class_1515) {
                            throw ResizeableWindowImpl.a(class_1515);
                        }
                    }
                    iterator3 = iterator = class_4372;
                    try {
                        try {
                            if (!bl) break block23;
                            if (!(iterator3 instanceof class_419)) return;
                        }
                        catch (class_151 class_1516) {
                            throw ResizeableWindowImpl.a(class_1516);
                        }
                        iterator3 = iterator;
                    }
                    catch (class_151 class_1517) {
                        throw ResizeableWindowImpl.a(class_1517);
                    }
                }
                object3 = (class_419)((Object)iterator3);
                iterator = ((IMixinDisconnectedScreen)object3).getDetails().comp_2853();
                long unused0 = 0x2B58E4D5978D2B42L ^ l;
                Object[] objectArray = new Object[3 >> 1];
                long unused1 = 0x413AF4C891717F62L ^ l;
                objectArray[2 & 5] = class_2561.method_43471(PlayerReference.$("disconnect.loginFailedInfo.invalidSession"));
                object3 = ResizeableWindowImpl.o("X", "<enc:3a2227e8>", (Object)objectArray, (long)3746437035051045492L, (long)l);
                try {
                    iterator2 = iterator;
                    if (!bl) break block24;
                    if (iterator2 == null) return;
                }
                catch (class_151 class_1518) {
                    throw ResizeableWindowImpl.a(class_1518);
                }
                iterator2 = iterator;
            }
            try {
                try {
                    string = iterator2.getString();
                    if (!bl) break block25;
                    if (!string.equals(object3.getString())) {
                        return;
                    }
                }
                catch (class_151 class_1519) {
                    throw ResizeableWindowImpl.a(class_1519);
                }
            }
            catch (class_151 class_15110) {
                throw ResizeableWindowImpl.a(class_15110);
            }
            string = Globals.mc.method_1548().method_1676();
        }
        object3 = string;
        iterator = RusherhackImpl49.field381.invoke44().method51().iterator();
        block18: while (true) {
            if (!iterator.hasNext()) return;
            object2 = iterator.next();
            do {
                object = object2;
                if (!((JsonSerializableImpl)object2).field442.equalsIgnoreCase((String)object3)) continue block18;
                object = new Rusherhack$23(eventScreen$Change.getFrom(), RusherhackImpl49.field381.invoke44().string16((JsonSerializableImpl)object));
                object2 = eventScreen$Change;
            } while (!bl);
            break;
        }
        ((EventScreen$Change)object2).setScreen((class_437)object);
    }

    public void decrypt7() {
        long l = c ^ 0x6611BD5B9ED0L;
        this.method14 = 4 ^ 5;
    }

    @Override
    public void tick() {
        ResizeableWindowImpl c_34358E;
        block6: {
            ResizeableWindowImpl c_34358E2;
            block7: {
                long l = c ^ 0x41119F15E8AL;
                boolean bl = ResizeableWindowImpl3.field359();
                c_34358E2 = jsonSerializable;
                try {
                    c_34358E = c_34358E2;
                    if (!bl) break block6;
                    if (!c_34358E.method14) break block7;
                }
                catch (class_151 class_1512) {
                    throw ResizeableWindowImpl.a(class_1512);
                }
                ResizeableWindowImpl c_34358E3 = c_34358E2;
                c_34358E3.invoke28.clear();
                c_34358E3.field30.clear();
                Iterator<JsonSerializableImpl> iterator = RusherhackImpl49.field381.invoke44().method51().iterator();
                while (true) {
                    block8: {
                        boolean bl2;
                        if (!iterator.hasNext()) break;
                        JsonSerializable jsonSerializable = iterator.next();
                        try {
                            c_34358E2.invoke28.add(new ListItemContent$6((JsonSerializableImpl)jsonSerializable, c_34358E2.field53));
                            bl2 = ((JsonSerializableImpl)jsonSerializable).field93;
                            if (bl) {
                                if (!bl2) continue;
                            }
                            break block8;
                        }
                        catch (class_151 class_1513) {
                            throw ResizeableWindowImpl.a(class_1513);
                        }
                        bl2 = c_34358E2.field30.add(new ListItemContent$6((JsonSerializableImpl)jsonSerializable, c_34358E2.field34));
                    }
                    if (!bl) break;
                }
                ResizeableWindowImpl c_34358E4 = c_34358E2;
                c_34358E4.field53.resort();
                c_34358E4.field34.resort();
                c_34358E2.method14 = 3 & 4;
            }
            c_34358E = c_34358E2;
        }
        super.tick();
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static Exception a(Exception exception) {
        return exception;
    }

    private static String f(byte[] byArray) {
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

    private static String d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x34E9;
        if (p[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])q.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    q.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = e[n2].getBytes("ISO-8859-1");
            ResizeableWindowImpl.p[n2] = ResizeableWindowImpl.f(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return p[n2];
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ResizeableWindowImpl.d(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x13F5;
        if (s[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = r[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])t.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    t.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ResizeableWindowImpl.s[n2] = n3;
        }
        return s[n2];
    }

    private static int e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ResizeableWindowImpl.e(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int K(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (D[n3] != null) {
            return n3;
        }
        Object object = u[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 28;
            case 1 -> 46;
            case 2 -> 19;
            case 3 -> 9;
            case 4 -> 18;
            case 5 -> 8;
            case 6 -> 22;
            case 7 -> 43;
            case 8 -> 26;
            case 9 -> 62;
            case 10 -> 44;
            case 11 -> 38;
            case 12 -> 63;
            case 13 -> 20;
            case 14 -> 52;
            case 15 -> 45;
            case 16 -> 4;
            case 17 -> 17;
            case 18 -> 0;
            case 19 -> 1;
            case 20 -> 41;
            case 21 -> 23;
            case 22 -> 34;
            case 23 -> 13;
            case 24 -> 33;
            case 25 -> 7;
            case 26 -> 2;
            case 27 -> 15;
            case 28 -> 12;
            case 29 -> 29;
            case 30 -> 54;
            case 31 -> 53;
            case 32 -> 51;
            case 33 -> 59;
            case 34 -> 50;
            case 35 -> 47;
            case 36 -> 5;
            case 37 -> 58;
            case 38 -> 10;
            case 39 -> 37;
            case 40 -> 6;
            case 41 -> 55;
            case 42 -> 30;
            case 43 -> 60;
            case 44 -> 35;
            case 45 -> 25;
            case 46 -> 36;
            case 47 -> 42;
            case 48 -> 48;
            case 49 -> 16;
            case 50 -> 32;
            case 51 -> 21;
            case 52 -> 11;
            case 53 -> 14;
            case 54 -> 61;
            case 55 -> 39;
            case 56 -> 31;
            case 57 -> 49;
            case 58 -> 57;
            case 59 -> 3;
            case 60 -> 27;
            case 61 -> 56;
            case 62 -> 24;
            default -> 40;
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
        ResizeableWindowImpl.D[n3] = new String(cArray);
        return n3;
    }

    private static void j() {
        Object[] objectArray = u;
        u[0] = "%2P\tuC9(RUoW)+\u0019Dk_/.C\tn[:,\u0019\u017d";
        objectArray[1] = Boolean.TYPE;
        ResizeableWindowImpl.D[1] = "java/lang/Boolean";
        objectArray[2] = "'\u001b\u001a\u001ed.'\u001b\rBh!=P\r\\h4:!]\u00019";
        objectArray[3] = "\u001e+I*$%\u001e+^v(*\u0004`^h(?\u0003\u0011\u000e6y";
        objectArray[4] = "eW\u0013\fT\ryM\u0011PN\u0019iNZAJ\u0011oK\u0000\f\u0479";
        objectArray[5] = "m$`]QLq>b\u0001KXa=)\u0010OPg8s]JTr:)\u01ab";
        objectArray[6] = "\u0014x$v\u001cW\bb&*\u0006C\u0018am;\u0002K\u001ed7v\u0007O\u000bfm\u0424";
        objectArray[7] = "]\\\u0017E5\u0005VS\u0006\nH\u001dET\u000fC";
        objectArray[8] = "\u0011\u0006BF\\G\r\u001c@\u001aFS\u001d\u001f\u000b\u000bB[\u001b\u001aQFOB\u0017Z@\u001eK\\\n\u0007\u000b\u000bB[\u001b\u001aQF]Q\f\u0011@\u0006\u0000w\b\u0011K\u001c}Q\f\u0011@\u0006\nq\u0016\u0015K\u000fK";
        objectArray[9] = "\u0015\u0006jE^y\u0015\u0006}\u0019Rv\u000fM}\u0007Rc\b<*X\u0004";
        objectArray[10] = "IX+T\u0001BUB)\b\u001bVEAb\u0019\u001cEC\u0004?\u001f\u0007COD+T RR^%\u0014\u0014";
        objectArray[11] = "@9\u000f%x~K6\u001ej\u0019p@=\u001a0";
        objectArray[12] = "_\\@J/8ATZ\u0005H9POW_n?";
        objectArray[13] = "zq\u001b:D\u0013fk\u0019f^\u0007vhRwZ\u000fpm\b:_\u000beoR\u03c7";
        objectArray[14] = "\u001b=k_q~\u00102z\u0010\u001d}\u001e0x_1";
        objectArray[15] = "9EGta('M];\u00034 P";
        objectArray[16] = "L8j4u\u0018L8}hy\u0017Vs}vy\u0002Q\u0002,/.@";
        objectArray[17] = "Oet}(\u0015:E\u007fr9Z[Kty=\u0000/";
        objectArray[18] = "w\u001cb1GYw\u001cumKVmWusKCj&#-\u001f\u0000";
        objectArray[19] = Void.TYPE;
        ResizeableWindowImpl.D[19] = "java/lang/Void";
        objectArray[20] = "yc&\u0012\u001bwrl7]pcpg \u0007\\t}";
        objectArray[21] = "^+\bB}vB1\n\u001egbR2A\u000f`qTw\u001c\t{wX7\bBMl^5\n\raPT-\u001b\u0005ad";
        objectArray[22] = "\tm\u0001\u000e!w\u0015w\u0003R;c\u0005tHC?k\u0003q\u0012\u000e2r\u000f1\u0007C0g\u0015l\tR ,\u0001j\u000f\u000e\u001aO\u000fg\u000fN\u0017k\u0015|\tN=g\u0005k\u0003D\u0000a\u0014z\u0003N";
        objectArray[23] = "\f`\u0011_Zs\f`\u0006\u0003V|\u0016+\u0006\u001dVi\u0011Z\\I\u0006(";
        objectArray[24] = "3G+I|v/])\u0015fb?^b\u0004aq9\u001b9\u0013go/\u001b\u0001\u0006zk\tA%\u000b}";
        objectArray[25] = "gf\f8xmyn\u0016w5wcd\u000f+$}csT\u001f#lxu\u001f";
        objectArray[26] = "\u001be<1*\u0007\u0007\u007f>m0\u0013\u0017|u|4\u001b\u0011y/19\u0002\u001d9\u001cs7\u0010\u0015{(";
        objectArray[27] = "\\^\u001c\u00010L@D\u001e]*XPGUL.PVB\u000f\u0001#IZ\u0002\u001dJ#MF^\u001e\u0001!V^A\u001aA&\u0017R^\u001c\u0001\u0012URU\u001e]\u0010\\UI\tJ,ZV";
        objectArray[28] = "/\u0016&PA#3\f$\f[7#\u000fo\u001d_?%\n5PZ;0\bo\u02c6";
        objectArray[29] = "\n9&1\u0007D\u0016#$m\u001dP\u0006 o|\u0019X\u0000%51\u0014A\fe4v[F\f%%p\u0002\u001f\u0013\"$h[e\u0004)#z\u0011g\f.6";
        objectArray[30] = "\u0018,wg\u001a\u0004\u00046u;\u0000\u0010\u00145>*\u0004\u0018\u00120dg\t\u0001\u001epe F\u0006\u001e0t&\u001f_\u00017u>F&\u001e0t&\u001f'\u001e;g";
        objectArray[31] = "\u0006\u000f\u0006q\u0000\u000e\u001a\u0015\u0004-\u001a\u001a\n\u0016O<\u001e\u0012\f\u0013\u0015q\u0013\u000b\u0000S\u00146\\\f\u0000\u0013\u00050\u0005U\u001f\u0014\u0004(\\7\u0000\u000e\u0015\t\u001b\u001e\u001e";
        objectArray[32] = "x`&AV7dz$\u001dL#tyo\fH+r|5AE2~<4\u0006\n5~|%\u0000Slt}/\u001bA,c<\r\u0006W6^f$\u0002g-yf$\u0001P";
        objectArray[33] = "+ X'DX7:Z{^L'9\u0011jZD!<K'W]-|LpEY!?\u0011@aD*6P~{L*3XlD";
        objectArray[34] = "2\tA\u0004.\u0014.\u0013CX4\u0000>\u0010\bI0\b8\u0015R\u0004=\u00114U@O=\u0015(\tC\u0004+\b3\u001fI]r64\u0015BE+";
        objectArray[35] = "c$\u00126uB\u007f>\u0010joVo=[{k^i8\u00016fGex'mt_i$=yd\\M\u0006<";
        objectArray[36] = "\u0003Bs]5 \u001fXq\u0001/4\u000f[:\u0010+<\t^`]&%\u0005\u001ea\u001ai\"\u0005^p\u001c0{\u000f_z\u0007\";\u0018\u001ew\u001c*%\u0003^q\u001d3{8Ul\u0007\u0004:\u0001@{\u001d\";\u0018";
        objectArray[37] = "/\b\u000fz\u000171\u0000\u00155l-)\u0005\u001cx[+*\u0007\n";
        objectArray[38] = "\te/'Q3\u0015\u007f-{K'\u0005|fjO/\u0003y<'B6\u000f9=`\r1\u000fy,fTh\u0005x&}F(\u00129\u000bfN$\tT'gW#\bc";
        objectArray[39] = "\u000bO+\u00078i\u0017U)[\"}\u0007VbJ&u\u0001S8\u0007+l\r\u00139@dk\rS(F=2\u0007R\"]/r\u0010\u0013\u001b@$x\u000bJ\u000fF$h\u0001S8";
        objectArray[40] = "\u0010Q*aP.\fK(=J:\u001cHc,N2\u001aM9aC+\u0016\r8&\f,\u0016M) Uu\u001cL#;G5\u000b\r\u000e O9\u0010`\"!V>\u0011Wi\u000eL8\u0017L?\u001cK?\u001a";
        objectArray[41] = "}xSexrabQ9bfqa\u001a(euw$Q=oif$q=oifHA8";
        objectArray[42] = "*\u0014C\u0006>56\u000eAZ$!&\r\nK#2 HHG+',\bC\u0006\u0000/\"\u0001AZ";
        objectArray[43] = "\u007f9\u0012\u0005^yc#\u0010YDms [H@eu%\u0001\u0005M|ye\u0013NMxe9\u0010\u0005[e~/\u001a\\\u0002^u8\u001cQImr'\u0010|Ebt$\u0002";
        objectArray[44] = Double.TYPE;
        ResizeableWindowImpl.D[44] = "java/lang/Double";
        objectArray[45] = "\u0011>Vw/=\r$T+5)\u001d'\u001f:2:\u001bbW<<<\u000b>Tw\u0014\u000e\u001b-E,/-=#_?4/\u000b>P;1-";
        objectArray[46] = "F,=c\two\u0015!y\u000b+u\u00011z@:r\u00127?\u001d<i\u0014;\u007f\twN\u0005&e\u00077z[";
        objectArray[47] = "\u0019KYV\u0013'\u0005Q[\n\t3\u0015R\u0010\u001b\r;\u0013WJV\u0000\"\u001f\u0017K\u0011O%\u001fWZ\u0017\u0016|\u0015VP\f\u0004<\u0002\u0017]\u0017\f\"\u0019W[\u0016\u0015|4LJ\f\u000e<5VS\b\u000e<\u0013WJ";
        objectArray[48] = "~\u0019X>S$`\u0011Bq\u001b$z\u001bZ6\u0012?:(\\:\u00198w\u0019Z:";
        objectArray[49] = "U\u0005K}1\u0010I\u001fI!+\u0004Y\u001c\u00020,\u0017_Y@<$\u0002S\u0019K}\n)U\u0010";
        objectArray[50] = "'Fs\u00115iRfx\u001e$&3hs\u0015 |G";
        objectArray[51] = "{-9\u001f2Kg7;C(_w4pR,Wq1*\u001f!N}q,T.Zq-pV2_d77RnwS-?A(Ww";
        objectArray[52] = "\u001232d&\u0018g\u00139k7W\u0006\u001d2`3\rr";
        objectArray[53] = "H8zJ`\u000b\u0017>pZ\u0007\nA tZ{p@6~\u0010g\u001eSfv\u0010\u0007";
        objectArray[54] = "\u0002h=3)w\u0012h!#Lw\u0004g496m\u0013`Om=e\u0019v*j<f\u0005\r#?!<\u0019c0o)<y";
        objectArray[55] = "\u0012\u0007f/sR@\u0014~oCV@\u0017F~'D@k'f*YV\u000e g)E-";
        objectArray[56] = "$\r4!UnuJu4d\u03a8\u0015\u000bo~\u001cnz_z)\u0007\u0003";
        objectArray[57] = "AF\u001c\u000b\f\u001aL\t\u001bTk\f\u0017^\u0007[\u0002\u0000.P\u0007K\u0006fISSN\u0006\t\u001dF\u0004Uk";
        objectArray[58] = "C[-R}8NDc[\fgVMgCpaP -Xs{\u0013Od\u00122w*";
        objectArray[59] = "\f\t:E\u0005s\t\u0004aH|5\u001c\u001a\u0019F\u001a\u0011\u0010\n G|0L\u0006,H\u00063\u000f\u001d '\u0010#\u001cV<I\u0003s\u0014V\\";
        objectArray[60] = "\u0001^\u000fJ\u0017\u0004\u0019\u001aMN/\u0004\u0006Z\u001d\u0014C6W\u001dAM\u001eaVM\u0012\b^\u0006\u000fL\u0003\f/XS\u001aG\u0002\u0017\u000eP\u0016\u0007\t/\rV\u0018\u0001\u0015JPUM\u0014s";
        objectArray[61] = "\u0015ovi-`Hl#|Kj\u0014.\u0013i1d\u001f=H( j\u0002#/q!{\u0006R";
        objectArray[62] = "N7\u001a=\u0007c\u000eq\u0018/hp]f\u001b;\u0014gJR\u0017<\u0014kVf\u0001@\u0017hVn\u001b|\u0013qV6z,\u0005g\u0000i\u0014?Uo\u0000\t";
        objectArray[63] = "\u0007kb%gq\u000b/6#\u00000\u001a*\u0004$m'\u0016=5\"mK\u0007.;fpvO,:>\u0000'\u001a;l>n4J3l^";
        objectArray[64] = "ROde*L\rInuMX[PVb)Z]P`c\fK[I\rj)\u0006O\u0011fm P\u000e,";
        objectArray[65] = "b5G\n*#hv_VH\u0509Y\u007fC\u001a)*\"oC\u00069";
        objectArray[66] = "=+[VT\u000fo8C\u0016d\u0565\u0002~O^\u001c\tm*Z\t\u0007d";
        objectArray[67] = "\\eGN(%Z4\u00013\u02b8A\\&\u001eHw<R$\u0003\u0003";
        objectArray[68] = "\u0006[8<z\u0014\u000b\u0014?c\u001d\u0016^@:lZ\u00067\u001d-1e\u0005XI8f~h\u0006[8<z\u0014\u000b\u0014?c\u001d";
        objectArray[69] = "y'>\u0012\u001fr$%4Q`G\u001a\"\"\u0011\tqay>\f^";
        objectArray[70] = "_\u001b\u0006u1\"H\u0002\u000eq\t(\\\u0000'{u.P\u0018\u0010\u0016f&X\u001e\b'1)R\u001dk";
        objectArray[71] = "\u0005\u0015n`b>\u0003D(\u001d\u01d3Z\u0005\u0015n`b>\u0003D(";
        objectArray[72] = "\fy;UE\b\tt`X<N\u001cj\u0018VZu\u001cw2W@5\u000f+=GSO\fh&K<Y\u001c{mWRJLsm7";
        objectArray[73] = "\u0003<uhl,[j4wPj\u0002x1`\u000fs\u0003l+gPt\u001fa,$\"c\u0018i1\u0018<\u007f\b0,v//\u00000L";
        objectArray[74] = "\u0018\u0002\u001a`\rOO\r\u0010cn\u0015\u0010\u0006\u000bUTNJXsh\u0016\fN[\u0016pRNJc";
        objectArray[75] = "\u0016`6X]?M#i\u00186\u0121*g|\u0018_~Q<`\u0005\b\u0001J6xVF<S:x\u001d6";
        objectArray[76] = "dK)\u001e\\5%R;\u0013%44H\u001f\u0013%e#]$M\u0019<'Dst";
        objectArray[77] = "u9\u0005kdWb>\rvX^~?%`?C\u00131\u0018h1]\"&Ti<%\u007f.\t;8Kl~\u0001;X";
        objectArray[78] = "_V-\u000769Y\u0007kz\u0161]\u000b\u0001$\u0002j2_\u0014s\u0019";
        objectArray[79] = "\u001aMSV\u0012>\u000b@E\u0014+*\u000fUh\u0000[-b\u0014_\u0002P \u0005M^\u0013TQ\u000eDY]K?\u001d\u0014Q]+";
        objectArray[80] = "#F<R\u000fSzG-V~ZyW6@\u00024#F<R\u000fSzG-V~\r&\u0011iXF[%\u001d)S~\tuB(X\u0019PtS,)";
        objectArray[81] = "\"\f\u001f\u0004I\u0017(O\u0007X+\u03b3\u0019\u0006O\u0007I\u0019u\f\f\u001f\u0015";
        objectArray[82] = "\u0017a5}\u0018\u0017\u000f%wy \u001d\u0010e\u001c8Z\u0013\u001bvGyK\u001d\u0006h  J\f\u0002\u0019";
        objectArray[83] = "\\xJW{PFsG\u0016@\u0012>)S\t;OYpR\u0018?>\u0003\u007fW\u001d1YZ~F\u0019@";
        objectArray[84] = "sMhJS>3\t D15'LqC]\u0007s\r-\u00141j.Wr]M?)Ls$";
        objectArray[85] = "I\t\u0010\"w/CJ\b~\u0015\u0254r\u0004Jp+(L_\t/kC";
        objectArray[86] = "HYM)O\u007f\u0013EP~0\u0413t\u001eX/Ku\u0013GY>O";
        objectArray[87] = "p0UCO\u0016t+\u0003O4\u000fx?\u000eDN\u0013o8\u0017IX0h\"\u0019$]\u000f9!\u0014\u001aP\u0010w(eMODq([@P\nxY";
        objectArray[88] = "\u0007j\ro?\u0001Fs\u001fbF\u0000Wi)\u007f!\n:+\u001dl!V\u0006r\u0019uvo";
        objectArray[89] = "CJlYW4TK0P32VV@UU'W\\w2I<\u0007\u000b4\tMjYY\u000bI\t:HElS_'Z:g_^kZTt\u000fVk:";
        objectArray[90] = "Va&\u0011[&P0`l\u040fBC8xWS-R5n\u0015";
        objectArray[91] = "#'\u000b6>^z&\u001a2OTg1\r)4xq*\u00037\"rw7\tMrRq7\u0015*+S`3dt%\tf!\u000b 0^}L";
        objectArray[92] = "15,gB\u0013x\u007fmk{\u001al7/\u001aD\rh'(\u007fC\fk;S";
        objectArray[93] = "S\u0013<x=pBN6-\u0001`]Q\u0019x}nN@\fzkQQ@/\u0013e6WK.cqkJSP";
        objectArray[94] = "TS\u000b1\u0002X^\u0010\u0013m`\u0518o\u001e\t(\u0007E\u0005\u001eZ*\u0003";
        objectArray[95] = "t\u0011Qd\"5nGLv]\bNdpJ])5JBi:3cWP";
        objectArray[96] = "2A\u001a\f#\t4\u0010\\q\u0442m<BO\u001a.\u0012-\u001fEO";
        objectArray[97] = "\u001aPUS2\u0000[IG^K\u0015JSdR1\u0003JI?\u00071\u0007@\u0016\u0003^5\u001e\u0017/ST&^GA@\u0004.^'";
        objectArray[98] = ";\u001bJ{ex`X\u0015;\u000e\u04f1\u0007I\u0001uv79D\u001e;\u007fF";
        objectArray[99] = "-Spa\u00076d\u00191m>9tZIqN%\u001d\u0018e,F4rLp{]Y";
        objectArray[100] = "w\t\u001aa.(qX\\\u001cvLvJL dt+Z\\#\u001f d[\u001fg'}tK\u001c\u001c";
        objectArray[101] = "Mh\u0012K~|@w\\B\u000f)@~KI\u000f.I~\u0012Sa=\u0019v\u00123";
        objectArray[102] = "\u001e-Ndl\u0000Oj\u000fq]\u018a/+\u0015;%\u0000@\u007f\u0000l>mC\u007f\u0012;=\u0003P/\u001a;]";
        objectArray[103] = "\u0004\u0001\ts-s\t\u001eGz\\*\u0003z\u0006z5-\u0016\u001f\u0001{61mEHb<6\bBIa MR\u000bPk'(U\nSw\\r\u001c\u0013Yp9u\u001d\u0010E\u000b56]\u0002H58)\u0013\u000b9";
        objectArray[104] = "kBZ\u0017ozm\u0013\u001cj\u00a4\u001eb\u001c\n\u00009e=\u001a\u0000\u0010";
        objectArray[105] = "z\u001cGpl\b`V\u0002{\u0015\u0000qVXs\u0015P`CDxr\taR@\t,U7\u0016N1zV;VE\ty\u0000f\u001c_gjPn\u001c?";
        objectArray[106] = "Vim\u0012\u0016y\rupEi\u013cj*yK\u0011o\u0005~l\u001c\n";
        objectArray[107] = "\u0012S!t\u0011K\u001fLo}`\u001c\u0017D\u00113\u0011\u001c\u001bSt4\u0010\u001f\u0007((fP\r\u0016G|s\u0007\u0016{";
        objectArray[108] = "\u0012<kDhF\u0014m-9\u0087\"\u001bb;S>YDd1C";
        objectArray[109] = "X\u0004Q\u00027Z^U\u0017\u007fiSIc\u000f\u0018z`TT\u0017\u007fb\u0007R_\u0016\u000fvZOGh";
        objectArray[110] = "\n\u0002Otcx\u001c\r@=^2eABi%o\u0002\u0018Cx!\u001eX\u0017F}/y\u0001\u0016Wy^";
        objectArray[111] = "\" \u00040$b{!\u00154Uhf6\u0002/.\u0005 :\u0002+.`';\u00017U<u{\u0013&:h`,\bK";
        objectArray[112] = "J\u0019\u0016+~QLHPV\u01385N_\u001f.>\u000bC@Q'";
        objectArray[113] = "m_\u0003\u0012\u007f\u0018k\u000eEo\u0088|i\u0019\n\u0017?Bd\u0006D\u001e";
        objectArray[114] = "ceC-bl6bX,\u001bu4}D)wG`?\u001bp\u001b-2n_?|t3\u007f[N";
        objectArray[115] = "\nV}\nvS\u0010EcGL\u0001\u0000SN[*\u0002\nPTS*\u0007\u0002Bk:*RT_-\u0004r\u0004\u0015@\u0011";
        objectArray[116] = "M9*npZ@m+cIBG\t#l0INgc(xG";
        Object[] objectArray2 = objectArray;
        objectArray[117] = "G'(c;q_cjg\u0003q@#:=oC\u0011dfe:\u0014\u001045!rsI5$%\u0003x\u0010a&<f%\u001343Z";
    }

    private static Class L(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ResizeableWindowImpl.K(l, l2);
            object = u[n];
            try {
                if (!(object instanceof String)) break block2;
                ResizeableWindowImpl.u[n] = clazz = Class.forName(D[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field s(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field t(Class clazz, String string, Class clazz2) {
        Field field = ResizeableWindowImpl.s(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ResizeableWindowImpl.t(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field M(long l, long l2) {
        int n = ResizeableWindowImpl.K(l, l2);
        Object object = u[n];
        if (object instanceof String) {
            String string = D[n];
            int n2 = string.indexOf(8);
            Class clazz = ResizeableWindowImpl.L(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ResizeableWindowImpl.L(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ResizeableWindowImpl.s(clazz3, string2, clazz2)) != null) {
                    ResizeableWindowImpl.u[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ResizeableWindowImpl.t(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ResizeableWindowImpl.u[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ResizeableWindowImpl.L(807659810520761L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method s(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method t(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ResizeableWindowImpl.s(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ResizeableWindowImpl.t(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method N(long l, long l2) {
        int n = ResizeableWindowImpl.K(l, l2);
        Object object = u[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = D[n];
                int n3 = string2.indexOf(8);
                clazz3 = ResizeableWindowImpl.L(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ResizeableWindowImpl.L(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ResizeableWindowImpl.s(clazz, string, clazz2, n2, classArray2)) != null) {
                        ResizeableWindowImpl.u[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ResizeableWindowImpl.L(807659810520761L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ResizeableWindowImpl.t(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ResizeableWindowImpl.u[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ResizeableWindowImpl.L(807659810520761L, 0L);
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

    private static MethodHandle j(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c3' || c == '\u00e9' || c == '\u00f3' || c == 'a') {
                field = ResizeableWindowImpl.M(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c3' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e9' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ResizeableWindowImpl.N(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'l' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'X' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object j(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ResizeableWindowImpl.j(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite o(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ResizeableWindowImpl.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ResizeableWindowImpl.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ResizeableWindowImpl.class, "j", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

