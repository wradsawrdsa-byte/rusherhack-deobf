/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.PopupMenu;
import java.awt.SystemTray;
import java.awt.TrayIcon;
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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import javax.imageio.ImageIO;
import net.minecraft.class_151;
import net.minecraft.class_5904;
import net.minecraft.class_7439;
import net.minecraft.class_8143;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventQuit$Reason;
import org.rusherhack.client.api.events.client.internal.EventNotification;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.events.game.EventImpl9;
import org.rusherhack.client.impl.events.game.EventImpl10;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Notifier
extends ToggleableModule {
    private final BooleanSetting invoke66;
    private final BooleanSetting field524;
    private final BooleanSetting string41;
    private final BooleanSetting field532;
    private final BooleanSetting field209;
    private final BooleanSetting field539;
    private final BooleanSetting field221;
    private final BooleanSetting field76;
    private final BooleanSetting string103;
    private final BooleanSetting field242;
    private final BooleanSetting field596;
    private static TrayIcon method45;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    @Subscribe
    private void field123(EventImpl9 object) {
        block5: {
            Object object2;
            long l;
            block4: {
                l = a ^ 0x554A872E509BL;
                int n = RusherhackImpl33.field192();
                Notifier module_8D392C = object3;
                Object object3 = object;
                object = module_8D392C;
                try {
                    try {
                        object2 = object;
                        if (n != 0) break block4;
                        if (!((Boolean)((Notifier)object2).field532.getValue()).booleanValue()) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Notifier.a(class_1512);
                    }
                    object2 = object;
                }
                catch (class_151 class_1513) {
                    throw Notifier.a(class_1513);
                }
            }
            long unused0 = 0x1B6FB3C69A825D06L ^ l;
            ((Notifier)object2).field215("You have died");
        }
    }

// [decompilation] body replaced: obfuscated control flow
    private void field215(String var1_1) {

    }
    @Subscribe
    private void field199(EventPacket$Receive eventPacket$Receive) {
        block80: {
            int n;
            Notifier module_8D392C;
            long l;
            block82: {
                int n2;
                block81: {
                    Object object;
                    block71: {
                        block72: {
                            boolean bl;
                            block79: {
                                block77: {
                                    block78: {
                                        block75: {
                                            block76: {
                                                block73: {
                                                    block74: {
                                                        block69: {
                                                            block70: {
                                                                l = a ^ 0x4C4F2BDE96A0L;
                                                                n2 = RusherhackImpl33.field192();
                                                                module_8D392C = object;
                                                                object = eventPacket$Receive.getPacket();
                                                                try {
                                                                    n = (object instanceof class_5904) ? 1 : 0;
                                                                    if (n2 != 0) break block69;
                                                                    if (n == 0) break block70;
                                                                }
                                                                catch (class_151 class_1512) {
                                                                    throw Notifier.a(class_1512);
                                                                }
                                                                class_5904 class_59042 = (class_5904)object;
                                                                try {
                                                                    try {
                                                                        n = ((Boolean)module_8D392C.field524.getValue()).booleanValue() ? 1 : 0;
                                                                        if (n2 != 0) break block69;
                                                                        if (n != 0) {
                                                                        }
                                                                        break block70;
                                                                    }
                                                                    catch (class_151 class_1513) {
                                                                        throw Notifier.a(class_1513);
                                                                    }
                                                                    long unused0 = 0x549E5AA8F60809A9L ^ l;
                                                                    module_8D392C.field215("New server message: " + class_59042.comp_2281().getString());
                                                                    return;
                                                                }
                                                                catch (class_151 class_1514) {
                                                                    throw Notifier.a(class_1514);
                                                                }
                                                            }
                                                            object = eventPacket$Receive.getPacket();
                                                            n = (object instanceof class_7439) ? 1 : 0;
                                                        }
                                                        try {
                                                            if (n2 != 0) break block71;
                                                            if (n != 0) {
                                                            }
                                                            break block72;
                                                        }
                                                        catch (class_151 class_1515) {
                                                            throw Notifier.a(class_1515);
                                                        }
                                                        object = ((class_7439)object).comp_763().getString();
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                bl = (Boolean)module_8D392C.field596.getValue();
                                                                                if (n2 != 0) break block73;
                                                                                if (bl) {
                                                                                }
                                                                                break block74;
                                                                            }
                                                                            catch (class_151 class_1516) {
                                                                                throw Notifier.a(class_1516);
                                                                            }
                                                                            bl = Dimension.END.isLoaded();
                                                                            if (n2 != 0) break block73;
                                                                        }
                                                                        catch (class_151 class_1517) {
                                                                            throw Notifier.a(class_1517);
                                                                        }
                                                                        if (!bl) break block74;
                                                                    }
                                                                    catch (class_151 class_1518) {
                                                                        throw Notifier.a(class_1518);
                                                                    }
                                                                    long unused1 = 0x45A61E395602A53DL ^ l;
                                                                    bl = ((String)object).contains("Connecting to the server...");
                                                                    if (n2 != 0) break block73;
                                                                }
                                                                catch (class_151 class_1519) {
                                                                    throw Notifier.a(class_1519);
                                                                }
                                                                if (!bl) break block74;
                                                            }
                                                            catch (class_151 class_15110) {
                                                                throw Notifier.a(class_15110);
                                                            }
                                                            long unused2 = 0x299D0B131CB400A3L ^ l;
                                                            module_8D392C.field215("You have finished queueing");
                                                            return;
                                                        }
                                                        catch (class_151 class_15111) {
                                                            throw Notifier.a(class_15111);
                                                        }
                                                    }
                                                    bl = (Boolean)module_8D392C.field242.getValue();
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (n2 != 0) break block75;
                                                                        if (bl) {
                                                                        }
                                                                        break block76;
                                                                    }
                                                                    catch (class_151 class_15112) {
                                                                        throw Notifier.a(class_15112);
                                                                    }
                                                                    bl = ((String)object).toLowerCase().contains(Globals.mc.field_1724.method_5477().getString().toLowerCase());
                                                                    if (n2 != 0) break block75;
                                                                }
                                                                catch (class_151 class_15113) {
                                                                    throw Notifier.a(class_15113);
                                                                }
                                                                if (bl) {
                                                                }
                                                                break block76;
                                                            }
                                                            catch (class_151 class_15114) {
                                                                throw Notifier.a(class_15114);
                                                            }
                                                            bl = ((String)object).contains("<" + Globals.mc.field_1724.method_5477().getString() + ">");
                                                            if (n2 != 0) break block75;
                                                        }
                                                        catch (class_151 class_15115) {
                                                            throw Notifier.a(class_15115);
                                                        }
                                                        if (bl) break block76;
                                                    }
                                                    catch (class_151 class_15116) {
                                                        throw Notifier.a(class_15116);
                                                    }
                                                    long unused3 = 0x8739FFC7BF0BC39L ^ l;
                                                    module_8D392C.field215("You have been mentioned in chat");
                                                    return;
                                                }
                                                catch (class_151 class_15117) {
                                                    throw Notifier.a(class_15117);
                                                }
                                            }
                                            bl = (Boolean)module_8D392C.field209.getValue();
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                if (n2 != 0) break block77;
                                                                if (!bl) break block78;
                                                            }
                                                            catch (class_151 class_15118) {
                                                                throw Notifier.a(class_15118);
                                                            }
                                                            long unused4 = 0x7923BDD96C7A8B95L ^ l;
                                                            bl = ((String)object).contains("whispers:");
                                                            if (n2 != 0) break block77;
                                                        }
                                                        catch (class_151 class_15119) {
                                                            throw Notifier.a(class_15119);
                                                        }
                                                        if (bl) {
                                                        }
                                                        break block78;
                                                    }
                                                    catch (class_151 class_15120) {
                                                        throw Notifier.a(class_15120);
                                                    }
                                                    bl = ((String)object).startsWith("\u0015");
                                                    if (n2 != 0) break block77;
                                                }
                                                catch (class_151 class_15121) {
                                                    throw Notifier.a(class_15121);
                                                }
                                                if (bl) break block78;
                                            }
                                            catch (class_151 class_15122) {
                                                throw Notifier.a(class_15122);
                                            }
                                            long unused5 = 0xF34E1E68DDF63AAL ^ l;
                                            module_8D392C.field215("You have received a message");
                                            return;
                                        }
                                        catch (class_151 class_15123) {
                                            throw Notifier.a(class_15123);
                                        }
                                    }
                                    bl = (Boolean)module_8D392C.field524.getValue();
                                }
                                try {
                                    try {
                                        if (n2 != 0) break block79;
                                        if (bl) {
                                        }
                                        break block80;
                                    }
                                    catch (class_151 class_15124) {
                                        throw Notifier.a(class_15124);
                                    }
                                    long unused6 = 0x5594E57F786B1803L ^ l;
                                    bl = ((String)object).toLowerCase().startsWith("[server]");
                                }
                                catch (class_151 class_15125) {
                                    throw Notifier.a(class_15125);
                                }
                            }
                            try {
                                if (bl) {
                                    long unused7 = 0x30D855C313CA2E52L ^ l;
                                    module_8D392C.field215("New server message: " + (String)object);
                                    return;
                                }
                                break block80;
                            }
                            catch (class_151 class_15126) {
                                throw Notifier.a(class_15126);
                            }
                        }
                        n = ((Boolean)module_8D392C.string103.getValue()).booleanValue() ? 1 : 0;
                    }
                    try {
                        if (n2 != 0) break block81;
                        if (n != 0) {
                        }
                        break block80;
                    }
                    catch (class_151 class_15127) {
                        throw Notifier.a(class_15127);
                    }
                    object = eventPacket$Receive.getPacket();
                    n = (object instanceof class_8143) ? 1 : 0;
                }
                try {
                    try {
                        if (n2 != 0) break block82;
                        if (n != 0) {
                        }
                        break block80;
                    }
                    catch (class_151 class_15128) {
                        throw Notifier.a(class_15128);
                    }
                    n = ((class_8143)object).comp_1267();
                }
                catch (class_151 class_15129) {
                    throw Notifier.a(class_15129);
                }
            }
            try {
                if (n == Globals.mc.field_1724.method_5628()) {
                    long unused8 = 0x7A396C5FB828F9DBL ^ l;
                    module_8D392C.field215("You have taken damage");
                }
            }
            catch (class_151 class_15130) {
                throw Notifier.a(class_15130);
            }
        }
    }

    @Subscribe
    private void string151(EventQuit object) {
        block4: {
            long l = a ^ 0x689D75D460F4L;
            Notifier module_8D392C = object2;
            Object object2 = object;
            object = module_8D392C;
            try {
                try {
                    if (!((Boolean)((Notifier)object).string41.getValue()).booleanValue()) break block4;
                    if (((EventQuit)object2).getReason() != EventQuit$Reason.DISCONNECT) break block4;
                }
                catch (class_151 class_1512) {
                    throw Notifier.a(class_1512);
                }
                long unused0 = 0xF2718156509728L ^ l;
                ((Notifier)object).field215("You have been disconnected from the server");
            }
            catch (class_151 class_1513) {
                throw Notifier.a(class_1513);
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void onDisable() {
        long l = a ^ 0x6514A46ECE9L;
        int n = RusherhackImpl33.field535();
        Notifier module_8D392C = this;
        try {
            if (n == 0) return;
            if (method45 == null) return;
        }
        catch (Throwable throwable) {
            throw Notifier.a(throwable);
        }
        try {
            SystemTray.getSystemTray().remove(method45);
            return;
        }
        catch (Throwable throwable) {
            long unused0 = 0x63E60C15D27B29L ^ l;
            Object[] objectArray = new Object[2 ^ 3];
            objectArray[3 ^ 3] = throwable;
            module_8D392C.getLogger().error("Failed to remove tray icon", objectArray);
        }
    }

    @Subscribe
    private void invoke123(EventImpl10 object) {
        block9: {
            boolean bl;
            long l;
            block8: {
                l = a ^ 0x16BFD95A5102L;
                int n = RusherhackImpl33.field535();
                Notifier module_8D392C = object2;
                Object object2 = object;
                object = module_8D392C;
                try {
                    try {
                        bl = (Boolean)((Notifier)object).field539.getValue();
                        if (n == 0) break block8;
                        if (bl) {
                        }
                        break block9;
                    }
                    catch (class_151 class_1512) {
                        throw Notifier.a(class_1512);
                    }
                    bl = ((EventImpl10)object2).field23().equals(Globals.mc.field_1724);
                }
                catch (class_151 class_1513) {
                    throw Notifier.a(class_1513);
                }
            }
            try {
                if (bl) {
                    long unused0 = 0x3D168063FBF0C519L ^ l;
                    ((Notifier)object).field215("You have popped a totem!");
                }
            }
            catch (class_151 class_1514) {
                throw Notifier.a(class_1514);
            }
        }
    }

    public Notifier() {
        super("Notifier", "Get toast notifications on your computer", ModuleCategory.MISC);
        long l = a ^ 0x437D29852633L;
        long unused0 = 0x51C96C03DF6B5DB7L ^ l;
        long unused1 = 0x3B610E9C4FE2C20DL ^ l;
        Notifier module_8D392C = this;
        long unused2 = 0xA83F38A7447F1EBL ^ l;
        this.invoke66 = new BooleanSetting("InGame", (3 ^ 3) != 0);
        Notifier module_8D392C2 = this;
        long unused3 = 0x14655B886923B39L ^ l;
        module_8D392C.field76 = new BooleanSetting("Info", (3 & 5) != 0);
        Notifier module_8D392C3 = this;
        long unused4 = 0x2E1DAC27BDC2B3FDL ^ l;
        this.field596 = new BooleanSetting("Queue", (4 ^ 5) != 0);
        Notifier module_8D392C4 = this;
        long unused5 = 0x49F613D5BF7E3F8L ^ l;
        this.string103 = new BooleanSetting("Damage", (3 & 5) != 0);
        Notifier module_8D392C5 = this;
        long unused6 = 0x18217C678669CC69L ^ l;
        this.field532 = new BooleanSetting("Death", (2 ^ 3) != 0);
        Notifier module_8D392C6 = this;
        long unused7 = 0x25282A8FC60505C3L ^ l;
        this.string41 = new BooleanSetting("Disconnect", (4 ^ 5) != 0);
        Notifier module_8D392C7 = this;
        long unused8 = 0x25775B434277ED32L ^ l;
        this.field242 = new BooleanSetting("Mention", 3 >> 1);
        Notifier module_8D392C8 = this;
        long unused9 = 0x1855DE768D6308C4L ^ l;
        this.field209 = new BooleanSetting("Whisper", 5 >> 2);
        Notifier module_8D392C9 = this;
        long unused10 = 0x45DBBC1E438D87A0L ^ l;
        this.field539 = new BooleanSetting("TotemPop", 3 >> 1);
        Notifier module_8D392C10 = this;
        long unused11 = 0x1CECD5F8E035A274L ^ l;
        this.field221 = new BooleanSetting("FocusedCheck", (2 ^ 3) != 0);
        Notifier module_8D392C11 = this;
        long unused12 = 0x48F6639433F85191L ^ l;
        this.field524 = new BooleanSetting("ServerMessages", 3 >> 1);
        String[] stringArray = new String[2 ^ 3];
        long unused13 = 0x77AE341F94BA1FDL ^ l;
        stringArray[3 ^ 3] = "Notifications";
        this.addAliases(stringArray);
        Setting[] settingArray = new Setting[2 ^ 3];
        settingArray[3 >> 2] = this.field76;
        this.invoke66.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[10];
        settingArray2[3 ^ 3] = this.invoke66;
        settingArray2[3 & 5] = this.field596;
        settingArray2[2] = this.string103;
        settingArray2[3] = this.field532;
        settingArray2[4] = this.string41;
        settingArray2[5] = this.field242;
        settingArray2[6] = this.field209;
        settingArray2[7] = this.field539;
        settingArray2[8] = this.field221;
        settingArray2[9] = this.field524;
        this.registerSettings(settingArray2);
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public void onEnable() {

    }
    @Subscribe
    private void field597(EventNotification object) {
        block12: {
            Object object2;
            block13: {
                block14: {
                    boolean bl;
                    block11: {
                        long l = a ^ 0x4154E26BF262L;
                        int n = RusherhackImpl33.field535();
                        Notifier module_8D392C = object3;
                        Object object3 = object;
                        object = module_8D392C;
                        try {
                            try {
                                try {
                                    bl = (Boolean)((Notifier)object).invoke66.getValue();
                                    if (n == 0) break block11;
                                    if (!bl) break block12;
                                }
                                catch (class_151 class_1512) {
                                    throw Notifier.a(class_1512);
                                }
                                object2 = object;
                                if (n != 0) {
                                }
                                break block13;
                            }
                            catch (class_151 class_1513) {
                                throw Notifier.a(class_1513);
                            }
                            bl = (Boolean)((Notifier)object2).field76.getValue();
                        }
                        catch (class_151 class_1514) {
                            throw Notifier.a(class_1514);
                        }
                    }
                    try {
                        try {
                            if (bl) break block14;
                            if (!((EventNotification)object3).getType().equals((Object)NotificationType.INFO)) break block14;
                        }
                        catch (class_151 class_1515) {
                            throw Notifier.a(class_1515);
                        }
                        return;
                    }
                    catch (class_151 class_1516) {
                        throw Notifier.a(class_1516);
                    }
                }
                object2 = object;
            }
            ((Notifier)object2).field215(ChatUtils.stripFormatting(((EventNotification)object3).getText().getString()));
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2BB3;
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
                throw new RuntimeException("org/rusherhack/client/impl/Notifier", exception);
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
            Notifier.c[n2] = Notifier.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Notifier.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Notifier" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x24AD;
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
                throw new RuntimeException("org/rusherhack/client/impl/Notifier", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Notifier.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Notifier.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Notifier" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 29;
            case 1 -> 6;
            case 2 -> 13;
            case 3 -> 16;
            case 4 -> 8;
            case 5 -> 33;
            case 6 -> 60;
            case 7 -> 45;
            case 8 -> 15;
            case 9 -> 44;
            case 10 -> 5;
            case 11 -> 17;
            case 12 -> 32;
            case 13 -> 1;
            case 14 -> 47;
            case 15 -> 23;
            case 16 -> 57;
            case 17 -> 3;
            case 18 -> 46;
            case 19 -> 28;
            case 20 -> 39;
            case 21 -> 63;
            case 22 -> 19;
            case 23 -> 30;
            case 24 -> 22;
            case 25 -> 26;
            case 26 -> 51;
            case 27 -> 11;
            case 28 -> 53;
            case 29 -> 41;
            case 30 -> 56;
            case 31 -> 62;
            case 32 -> 27;
            case 33 -> 34;
            case 34 -> 21;
            case 35 -> 4;
            case 36 -> 9;
            case 37 -> 58;
            case 38 -> 61;
            case 39 -> 7;
            case 40 -> 0;
            case 41 -> 43;
            case 42 -> 55;
            case 43 -> 52;
            case 44 -> 36;
            case 45 -> 31;
            case 46 -> 37;
            case 47 -> 10;
            case 48 -> 25;
            case 49 -> 59;
            case 50 -> 49;
            case 51 -> 50;
            case 52 -> 48;
            case 53 -> 38;
            case 54 -> 54;
            case 55 -> 42;
            case 56 -> 18;
            case 57 -> 12;
            case 58 -> 2;
            case 59 -> 40;
            case 60 -> 20;
            case 61 -> 35;
            case 62 -> 14;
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
        Notifier.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "\u001d\u007fMx\u000bz\u0001eO$\u0011n\u0011f\u00045\u0016}\u0017#_\"\u0010c\u0001#z7\u0010}";
        objectArray[1] = "\u001b<>\u001e>\u0015\u00103/QC\r\u00034&\u0018";
        objectArray[2] = "*\n)oxJ*\n>3tE0A>-tP70ju#";
        objectArray[3] = Integer.TYPE;
        Notifier.k[3] = "java/lang/Integer";
        objectArray[4] = "LX\u0004\u0003-\u0000PB\u0006_7\u0014@AMN3\u001cFD\u0017\u0003>\u0005J\u0004\u0016Y6\u0019P\u0004\fO5\u0010@^\u0010\u0003\u001b\u001cNO\r^6\u001aM";
        objectArray[5] = Boolean.TYPE;
        Notifier.k[5] = "java/lang/Boolean";
        objectArray[6] = "F\u0003Juk3F\u0003])g<\\H]7g)[9\to5c";
        objectArray[7] = "u<~9v\u0016u<iez\u0019owi{z\fh\u00068\"-N";
        objectArray[8] = "Oq6nwEOq!2{JU:!,{_RKwy*\u0018";
        objectArray[9] = "vC\u0010)Q\u0013vC\u0007u]\u001cl\b\u0007k]\tkyW6\f";
        objectArray[10] = "@\u0015zT[5@\u0015m\bW:Z^m\u0016W/]/6K\u0002o";
        objectArray[11] = "\u0005\bNi/G\u0019\u0012L55S\t\u0011\u0007$2@\u000fTZ\")F\u0003\u0014Ni\u000eW\u001e\u000e@):";
        objectArray[12] = "xh+5$zsg:zEtxl> ";
        objectArray[13] = "T\u001cJzZiH\u0006H&@}X\u0005\u00037Du^\u0000YzIlR@X ApH@d:XiO,X=Dx^\u001c";
        objectArray[14] = "|E\rR\f&`_\u000f\u000e\u00162p\\D\u001f\u0012:vY\u001eR\u0017>c[D\u054f";
        objectArray[15] = "\b,>\u0015A\u0018\u00146<I[\f\u00045wX\\\u001f\u0002p*^G\u0019\u000e0>\u0015q\u0002\b2<Z]>\u0002*-R]\n";
        objectArray[16] = "\u0004%i\u0015S0\u0018?kII$\b< XM,\u000e9z\u0015H(\u001b; \u0347";
        objectArray[17] = "i&9\f\u0005bu<;P\u001fve?pA\u001b~c:*\f\u0016goz;T\u0012yr'pL\u0012cq;,IYRp10V've?;V";
        objectArray[18] = "MJ\u0019\u0000OoMJ\u000e\\C`W\u0001\u000eBCuPp_\u001b\u001b0";
        objectArray[19] = Void.TYPE;
        Notifier.k[19] = "java/lang/Void";
        objectArray[20] = "\u007f0ezF&t?t5*%z=vz\u0006";
        objectArray[21] = "\br7sa\u001a\u0003}&<\u001b\u001e\u0010|6s-\u001a\u0007";
        objectArray[22] = "\u000fc\u0015G&}\u0004l\u0004\bKy\u0004p0Cyd\u0000l\u0000C";
        objectArray[23] = "\n_V\u001fg=\u0016ETC})\u0006F\u001fRy!\u0000CE\u001ft8\f\u0003v]z*\u0004AB";
        objectArray[24] = "![\u0011CA#=A\u0013\u001f[7-BX\u000e_?+G\u0002CR&'\u0007\u0013\u001bV8:ZX\u000e_?+G\u0002CZ8:L\u0004\u0003R:`l\u0000\b]\"\u0000F\u0002\u0004U?-H\u0002\u0004\\8";
        objectArray[25] = "r\u001b=\" Xn\u0001?~:L~\u0002to=_xG4c&D{\u00009m&Dr\u0007tB=Yt\u000f3o3Yt\u00064X+]x";
        objectArray[26] = "VK+\u00013aJQ)])uZRbL-}\\W8\u0001 dP\u00179[(xJ\u0017\u000fG `lM%C2";
        objectArray[27] = "Bzu\u0007nr_o-22rQR`\t.";
        objectArray[28] = "4F\u0012?}\u0016)SJ\n!\u0016'n\u00071=S\u0013B\u0017-2\u0010;s\u001d.6";
        objectArray[29] = "c\\\u0006ZnQ\u007fF\u0004\u0006tEoEO\u0017pMi@\u0015Z}Te\u0000\u0004\u0002yJx]O\u0017pMi@\u0015ZYRi@\u0015%iMx";
        objectArray[30] = "ID+\u0018u)U^)Do=E]bUk5CX8\u0018f,O\u0018)@b2REbUk5CX8\u0018B*CX8gr5R\u0012\u001eSf/IX";
        objectArray[31] = ",\u001c@&(P1\t\u0018\u0014\u007fB2\u0018[\u0013tP?";
        objectArray[32] = "N/\u001e \nHR5\u001c|\u0010\\B6Wm\u0017ODs\u0015a\u001fZH3\u001e 1qN:";
        objectArray[33] = "e6F.Mt\u0010\u0016M!\\;q\u0018F*Xa\u0005";
        objectArray[34] = "\u001c)*,ma\u00003(pwu\u00100cas}\u001659,~d\u001au+g~`\u0006)(,r{\u0017.!g1Y\u001c?8nz";
        objectArray[35] = "-\r`\u000f\u0015\u001e1\u0017bS\u000f\n!\u0014)B\b\u0019'QkN\u0000\f+\u0011`\u000f.'-\u0018`D\u0015";
        objectArray[36] = "h8)mQ\u001ft\"+1K\u000bd!` O\u0003b$:mB\u001and=:P\u001eb'`\nm\u0005s#(*@\u000bs#!-n\u000bi+)&Q";
        objectArray[37] = "\u007fu\u0002\u000f=\u001cco\u0000S'\bslKB#\u0000ui\u0011\u000f.\u0019y)7T<\u0001uu-@,\u0002QW,";
        objectArray[38] = "I^\u000e\u0011eiUD\fM\u007f}EGG\\{uCB\u001d\u0011vlO\u0002\u000fZvhS^\f\u0011zsBY\u0005Z9HIK\u000eSr}D@\frxxS@\f";
        objectArray[39] = "\u000egf@\r\\\u0005hw\u000f`\\\u0005ucmLQ\u0000cb";
        objectArray[40] = "\u0011\"\\@\u0005u\u0014mcO[i\u000f\u0010^SN}\u0016";
        objectArray[41] = "<\u0007;\u000bN\u0005 \u001d9WT\u00110\u001erFP\u00196\u001b(\u000b\u0463";
        objectArray[42] = "p{\f[\u0003\u001cla\u000e\u0007\u0019\b|bE\u0016\u001e\u001bz'\u0007\u001a\u0016\u000evg\f[=\u0006xn\u000e\u0007";
        objectArray[43] = "s\u001f(lLjx\u00109#!jx\r-";
        objectArray[44] = "\u000f%P\u0018\u001dW\f)G\u001e\u0000\u0010\njo\u0014\u0004\u001e\u0000\ri";
        objectArray[45] = "N%HbP\u000eS0\u0010j\u0013\u000eC!\u0010A\u000b\tB!Lf\u001a&I%Yf";
        objectArray[46] = "2EqTcW2Ef\boX(\u000ef\u0016oM/\u007f4L;\t";
        objectArray[47] = "\n:\u001c\"F\u0001\u0016 \u001e~\\\u0015\u0006#UoX\u001d\u0000&\u000f\"]\u0019\u0015$UiB\u0011\u000b<\b\"S\u0015\b-U\u0132";
        objectArray[48] = "BU&:*Zkl: (\u0006qx*#c\u0017vk,f>\u0011mm &*ZJ|=<$\u001a~\"";
        objectArray[49] = "-s\u0012b}\u00141i\u0010>g\u0000!j[/c\b'o\u0001bn\u0011+/\u0013)n\u00157s\u0010bb\u000e&t\u0019)!,-e\u0000 j\"#u\u0010+`\u0013;";
        objectArray[50] = "\u0011\u001ar{`Sd:ytq\u001c\u0019\"jsxUq";
        objectArray[51] = "B\u000e)3Hgk75)J;q#%*\u0001*v0#o\\,m6//HgJ'25F'~y";
        objectArray[52] = "TAs\u0007,0\n\\y\u0001\u0017i\u0000O\u007fX{[P\r%\u000f\u00176PSyG'rRY!?";
        objectArray[53] = "\u001aw:%Ca\u001c-t$>o\u00174\u00183Fmz(( E|\u0019$|+\u000e\u0000";
        objectArray[54] = "\u000b5mr\u001dqAi`kr,KNwg\u001e \\\n+p\u001c+\\4/g\u0002&0";
        objectArray[55] = "\"H;\u0018{?\u007f\u001cl\u0012\u0007?~\u001c\f_m\r\u007f\f+Ca9ip%M:2b\u00195\u0012b'\u0012\u001c.M|/|\u000f1\u001bvV";
        objectArray[56] = "Ou\re\u0019M\u0001|S8bA\u001cqU?\u000esH0\u000bib\u001f\u000fcS4\\\u001b\u0018}^X";
        objectArray[57] = "zVZ:^\"=\nU1d0\"WC\u000f]a{\r;bY;#J\u000b&[1{2";
        objectArray[58] = "l\u001aSudz1N\u0004\u007f\u0018|1^a&|n1\"\u000f?i)3D\u00005)s\\";
        objectArray[59] = "?>*\u001dn>0%5\u0019R\u0015\u000f\u0001\u0004{#4+<s\u0015,/48";
        objectArray[60] = "d\t(h-Em\u0013i(O\u0012q\u0013\u001223\u001cr\u000e?<3\u001c{\t\u0011<)\u0014s\u0002.U7\u0016y\u0013%'t\r~\u0016T";
        objectArray[61] = "lmnT~\n>u.UB\u021b]|)\t#\b<zy[>";
        objectArray[62] = "\u0005t\u0011U-E\u00004P\u0015\u0010\u0017\u0002xt\u0002{\u001b\u0002x,\u0000k\u0015\u001fuA\u0001p\u0001\u000b\u0004";
        objectArray[63] = "H\nB\u0010\u000ek\u0011\u0012\u001f\u0016voC\u000b>\t\u0019oC\rz\t\u0006aB\u0019E\u0010KiDw";
        objectArray[64] = ",%\u0006\t\u0017(~=F\b+\u01e8\u001dgE\n\u0012gd#ES\u0017\u0017q'\u0015\u0014Ryb8C\u001e+";
        objectArray[65] = "X\u001d!YRzP\u0018.\u0004+aRA.\u000fBmkO.\u001fF\u000b\u000eX$\u0004G5\nO:\t+";
        objectArray[66] = "c\u0018!N\u0003/1\u0000aO?yR\u000e-R\u0003l+\\0DX\u0010?\u0013'\u0014Cim\u000e1O?";
        objectArray[67] = "\u001b]nB\bsIE.C4\u0406*Gc\u0014\u0005sI]mJH";
        objectArray[68] = "a\u00119lJKn\u0015&k)S|T;kgOzK3oUIfAZ*\u0016M9^#n\u0016\u0014<.c,L\u0011pW',\u0015\u0014\u0000";
        objectArray[69] = "\u000b`OG\u001c[Jo\u0014@~\u001b\u001boF \u0005\\\u001dlEGE\u0005\u0012z*^\u001aP\u001c9C]\u0014\u0002G\u0006";
        objectArray[70] = "\\\u001cSC_p\u000e\u0004\u0013Bc\u048dm\r\u0014\u001e\u0002r\f\u000bDL\u001f";
        objectArray[71] = "k\u0005\u0011\t6d9\u001dQ\b\n\u0144Z\u0014VTkf;\u0012\u0006\u0006v";
        objectArray[72] = "1UVmS\ncM\u0016lo\u0417\u0000D\u00110\u000e\baBAb\u0013";
        objectArray[73] = "+/\u0016(Mh#*\u0019u4g/p\u0000~swF/\u0003}Rux+\u0014c_\u0019+/\u0016(Mh#*\u0019u4";
        objectArray[74] = "\u007f11?[\u001atir%5+[\u0019\fFW\fg.%6\\T$4";
        objectArray[75] = "ZCo\u000e+u\u001eC6\u000b[p\u00048mH6v(\u0015qZ[5\\\u00193G\"q\\@67";
        objectArray[76] = "\b\u0007\ri7wZ\u001fMh\u000b\u02da9\u0016J4juX\u0010\u001afw";
        objectArray[77] = "\u001a%|N\u000b\u001dS,vAv\b\u00041w\u001a\u001bt\u000f'w\u0005\u000f\u001a\u001c8!\u000fv";
        objectArray[78] = "\u000e\u0016\u007f\u0013\u001aCJ\u0016&\u0016jAK@`V\u0011eVUz*S\u0005R\u0010jS\u0017\u0005\u000b\u0015\u001a\u0011\u0014TQE$\u0015\u0003J\\)";
        objectArray[79] = "#^HA{\u0002/\nC\n\u0007\f:OC^|asB[\u0000h\u0007|H\u001bZ\u0007Z=\\LV9^*BA:";
        objectArray[80] = "\u0006,u@:\u0005P|b\u0019T\u0013ViT\u0003.\u001d]z\u000fFk\u0019\u0002ev\u0002k@\u0007\u0015";
        objectArray[81] = "kfDDD<h1\u0017?R\u0006n>\u0019\u0006\u000e\u007f*>@\u0003~?hdEO\u0007{h=@?";
        objectArray[82] = "\tE\u0002*|C\u0013K\\gCL\tOJ\u007f*Q-YI`*O\u00054\u000b$&\u0019\u0018MO$\u007f\u001ch\r\r~zP\u0011I\r'\u007f \nRHb-P\u0001\n\u000bxCL\u0011[Ib-_\u000e\rC\u001b";
        objectArray[83] = "d32d\u0000P~9va=Nm&,qP4a2{>\u0002W{<%s=Xy,0vSKfz:\u000f";
        objectArray[84] = "K$\u001eI\u000bH\u0012:\u000e\\d\u0018E:=O\r\fO gF_\rX\"\u0005G\u0007\u001dNF";
        objectArray[85] = "\"\u000f|XY+.\u0005~Y>%y\u0011jd\u0001p%t/\nDqp\ryZS(\u001e";
        objectArray[86] = "l\u00039!x\u0016.Z3q\u0001\u00026\u0000q\u001f;Sa\\\tu8\u0013n\u000bp#h\u00047e";
        objectArray[87] = "7;v\\|7y2(\u0001\u00070h.*\rPg6yra>,e{u]`1o}";
        objectArray[88] = "N_mc\u0007j\u0010Bge<3\u001aQa<P\u0001J\u0011>d<kNW>5E=\u001e@g[";
        objectArray[89] = "\u000fqy\u0011!F\\#u\u000bQQ>+-\u001eh\rGo-Gm}\u0007-wB!\u0004C-.GQ";
        objectArray[90] = "*QYJ-\u0019<J\u001e]\u0016\u01f4@\u000b^Fp\\pO\\L($";
        objectArray[91] = "\u0002CWj9<\u0003\u0013Wo^=\u0004\u0003\u0004i%PM\u000e\u001c716B\u0004\\m^k\u0003\u0010\u000ba`o\u0014\u000e\u0006\r";
        objectArray[92] = "\u0016=nA,b\f7*D\u0011i\u001f1L[jz\u001f(KPxwr)gSz;\u00163m\u0017\u007f\u0006";
        objectArray[93] = "t#:\u0001\u0002\bq9&\u0001\u007f\u051f\u000f/=\u0017\u0007Xdl\"\u001aO";
        objectArray[94] = "bu\tW\u0003}0mIV?\u01feSdN\n^\u007f2b\u001eXC";
        objectArray[95] = "wcVjj\u0007mi\u0012oW\u0002hHRy/\u0004ioBmWXm}Imi\\zcD\u0001";
        objectArray[96] = "#\u0007`]Opz\u001f=[7a(\u00159XKv?!5_Kz#\u0015##Etx\u001e(JU+ \u000bXONt>\u00036\\Q\"4z";
        objectArray[97] = "&%\u0016{H<t=Vzt\u01fb\u00174Q&\u0015>v2\u0001t\b";
        objectArray[98] = "0I'1\"{<\u001d,z^Y\u0016k\u0002J>t2^9)2 9\u0015";
        objectArray[99] = "rG\u0005\u0018SJ8\u001b\b\u0001<;\u000f4x_\u0003\u000b5\u0017D\u0015_\u0006,";
        objectArray[100] = "oQr\u001cxz0\u00032@@npI$\u0006@:5Vz\f9~5\u000f\u007f|%sk\b.\u0018#zc\\C\u00109lqJ-\u0003&:{3";
        objectArray[101] = "8\u0004Um\u001d#.\u001f\u0012z&\u04d3R^Ra@fb\u001aPk\u0018\u001e";
        objectArray[102] = "Ih7LNhO2yM3fD+\u0015FCu)jpQ\fgP< FU\t";
        objectArray[103] = "U\b\u0010\u001e\u0011=\u0016\u0013\u0017\u001b`\"W\u0019\u0012\u0018`v\u0012\u0006L\u0012\u00192\u0012_Ib\f6B\u0018\f\f\u001f)\u0014\u0012u";
        objectArray[104] = "@!qp}X\u001291qA\u055aq06- Z\u00106f\u007f=";
        objectArray[105] = "Hin\"[X\u001aq.#g\u026dyx)\u007f\u0006Z\u0018~y-\u001b";
        objectArray[106] = "b+\u007f]xu;3\"[\u0000wh:\u000eGaw\u007f;<#r.}2vHq'4&GOyq\u007f/)\\f'uV";
        objectArray[107] = "4&z\noj%5?H^t#5\u001fZ%|33.Z\u0017`\u00155?Z7~NpzRgk74z\u000bb\u001b5t.]1|u-!K^";
        objectArray[108] = "(\u000e\u001ciIc%\u0006](6w8\u0018*5_c. \u00068Zu/d\u001b>\t%d\u0015\n-LgU";
        objectArray[109] = "#\u0013\u00016\u0002\u0002&\rI&s\u00bf\\\nE|\u0014\u00140\u000b\u0015|\u0011s";
        objectArray[110] = "x(\u0015\u0004~]<(L\u0001\u000eO&q\fToB:\u0017\u001e@v@;)\u0014V~EA,\u000eShH\u007f(\u0019Me$";
        objectArray[111] = "D\u0014f\u0003=L\u0016\f&\u0002\u0001\u04ceu\u0005!^`N\u0014\u0003q\f}";
        objectArray[112] = "4p`\u000bv=!pb\rJ50J9Orm #wF,0";
        objectArray[113] = "!B'#\u007f, \u001a75\u001b\u0002\u0004\"\u0016\u0014]\b\b2\u0001S\u007fu?\t91~-/\u001f";
        objectArray[114] = "\u0018>jj\u0014j\u00024.o)g\u0010\"\u0013`X>MqpzV`\u0000N\u007fxFu\u0005 lg\u0010\u007f|";
        Object[] objectArray2 = objectArray;
        objectArray[115] = "\u000b\u001d\u0013\r:TY\u0005S\f\u0006\u04a3:\fTPgV[\n\u0004\u0002z";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Notifier.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                Notifier.j[n] = clazz = Class.forName(k[n]);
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
        Field field = Notifier.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Notifier.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Notifier.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = Notifier.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Notifier.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Notifier.o(clazz3, string2, clazz2)) != null) {
                    Notifier.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Notifier.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Notifier.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Notifier.D(908246021889221L, 0L);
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
        Method method = Notifier.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Notifier.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Notifier.C(l, l2);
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
                clazz3 = Notifier.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Notifier.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Notifier.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Notifier.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Notifier.D(908246021889221L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Notifier.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Notifier.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Notifier.D(908246021889221L, 0L);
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
            if (c == 'w' || c == 'Z' || c == '\u00e3' || c == '$') {
                field = Notifier.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'w' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'Z' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Notifier.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'I' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'H' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Notifier.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Notifier" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Notifier.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Notifier.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Notifier.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

