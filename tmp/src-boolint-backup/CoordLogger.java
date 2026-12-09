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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_10583;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_2767;
import net.minecraft.class_2777;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_6025;
import org.rusherhack.client.GlobalsImpl12;
import org.rusherhack.client.RusherhackImpl56;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Version;
import org.rusherhack.local.LocalAccess;

public final class CoordLogger
extends ToggleableModule {
    private final BooleanSetting field554;
    private final Map<class_1297, class_243> string116;
    private final BooleanSetting string65;
    private final BooleanSetting invoke23;
    private final BooleanSetting invoke44;
    private final BooleanSetting string27;
    private final BooleanSetting string80;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long f;
    private static final Object[] g;
    private static final String[] i;

    @Subscribe
    private void field472(EventUpdate object) {
        long l = a ^ 0x75E444028CCAL;
        String[] stringArray = FastBreak.field328();
        CoordLogger module_2C3908 = class_12973;
        try {
            if (!((Boolean)module_2C3908.field554.getValue()).booleanValue()) {
                return;
            }
        }
        catch (class_151 class_1512) {
            throw CoordLogger.a(class_1512);
        }
        object = WorldUtils.getEntities().iterator();
        block14: while (true) {
            class_1297 class_12972;
            Map<class_1297, class_243> map;
            block21: {
                boolean bl;
                block20: {
                    Object object2 = object;
                    while (true) {
                        block19: {
                            if (!object2.hasNext()) break block14;
                            class_1297 class_12973 = (class_1297)object.next();
                            try {
                                bl = class_12973 instanceof class_1309;
                                if (stringArray == null) break block19;
                                if (!bl) continue block14;
                            }
                            catch (class_151 class_1513) {
                                throw CoordLogger.a(class_1513);
                            }
                            bl = class_12973 instanceof class_1657;
                        }
                        try {
                            try {
                                if (stringArray == null) break block20;
                                if (!bl) break;
                            }
                            catch (class_151 class_1514) {
                                throw CoordLogger.a(class_1514);
                            }
                            object2 = object;
                        }
                        catch (class_151 class_1515) {
                            throw CoordLogger.a(class_1515);
                        }
                    }
                    try {
                        map = module_2C3908.string116;
                        class_12972 = class_12973;
                        if (stringArray == null) break block21;
                        bl = map.containsKey(class_12972);
                    }
                    catch (class_151 class_1516) {
                        throw CoordLogger.a(class_1516);
                    }
                }
                if (bl) {
                    block22: {
                        CoordLogger module_2C39082;
                        class_1297 class_12974;
                        block23: {
                            class_243 class_2432 = module_2C3908.string116.get(class_12973);
                            try {
                                try {
                                    class_12974 = class_12973;
                                    if (stringArray == null) break block22;
                                    module_2C39082 = module_2C3908;
                                    if (Math.sqrt((double)class_12974.getStringWidth(class_2432)) > 255.0) {
                                    }
                                    break block23;
                                }
                                catch (class_151 class_1517) {
                                    throw CoordLogger.a(class_1517);
                                }
                                long unused0 = 0x6ACC36F3FADD8E55L ^ l;
                                Object[] objectArray = new Object[4];
                                objectArray[2 & 5] = CoordLogger.d("$", (Object)class_12973, (long)8245393304253069350L, (long)l).getString();
                                objectArray[4 ^ 5] = (double)CoordLogger.d("$", (Object)class_12973, (long)8244028132520557557L, (long)l);
                                objectArray[2] = (double)CoordLogger.d("$", (Object)class_12973, (long)8242368555507172716L, (long)l);
                                objectArray[3] = (double)CoordLogger.d("$", (Object)class_12973, (long)8245356861676794135L, (long)l);
                                module_2C39082.sendNotification(NotificationType.INFO, (String)((Object)((NotificationType)((Object)((String)((Object)CoordLogger.d("\u00d0", "%s has teleported to X: %s, Y: %s, Z: %s", (Object)objectArray, (long)8245201023367933437L, (long)l)))))));
                                module_2C3908.string116.remove(class_12973);
                            }
                            catch (class_151 class_1518) {
                                throw CoordLogger.a(class_1518);
                            }
                        }
                        Object object3 = class_12973;
                        class_12974 = module_2C39082.string116.replace((class_1297)object3, (class_243)((Object)CoordLogger.d("$", (Object)object3, (long)8247592984501520227L, (long)l)));
                    }
                    if (stringArray != null) continue;
                }
                map = module_2C3908.string116;
                class_12972 = class_12973;
            }
            map.put(class_12972, (class_243)((Object)CoordLogger.d("$", (Object)class_12972, (long)8247592984501520227L, (long)l)));
            if (stringArray == null) break;
        }
    }

    public CoordLogger() {
        super("CoordLogger", "Prints coords of sounds that play", ModuleCategory.WORLD);
        long l = a ^ 0x162C4F809B1FL;
        long unused0 = 0x2114EF0A1CBDF984L ^ l;
        long unused1 = 0x41E4A2B9D140B1EDL ^ l;
        CoordLogger module_2C3908 = this;
        long unused2 = 0x76B268F196CAA484L ^ l;
        this.field554 = new BooleanSetting("Teleportation", (4 ^ 5) != 0);
        CoordLogger module_2C39082 = this;
        long unused3 = 0x25AB3702D89460C4L ^ l;
        module_2C3908.invoke23 = new BooleanSetting("EntityTeleportation", (2 ^ 3) != 0);
        CoordLogger module_2C39083 = this;
        long unused4 = 0x5E045594CEB7EC09L ^ l;
        this.string27 = new BooleanSetting("EndPortals", 3 >> 1);
        CoordLogger module_2C39084 = this;
        long unused5 = 0x35125425D8AFF95FL ^ l;
        this.invoke44 = new BooleanSetting("EnderDragon", 3 >> 1);
        CoordLogger module_2C39085 = this;
        long unused6 = 0x7D9D49BC6F2F27AL ^ l;
        this.string80 = new BooleanSetting("Withers", 3 >> 1);
        CoordLogger module_2C39086 = this;
        long unused7 = 0x3035F60D755C3EC6L ^ l;
        this.string65 = new BooleanSetting("OtherSounds", 5 >> 2);
        CoordLogger module_2C39087 = this;
        this.string116 = new HashMap<class_1297, class_243>();
        Setting[] settingArray = new Setting[(int)f];
        settingArray[3 & 4] = this.field554;
        settingArray[4 ^ 5] = this.invoke23;
        settingArray[2] = this.string27;
        settingArray[3] = this.invoke44;
        settingArray[4] = this.string80;
        settingArray[5] = this.string65;
        this.registerSettings(settingArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field343(EventPacket$Receive object) {
        class_10583<class_1309> class_105832;
        Object object2;
        Object object3;
        CoordLogger module_2C3908;
        long l;
        block57: {
            boolean bl;
            String[] stringArray;
            block55: {
                Object object4;
                block56: {
                    Object object5;
                    block53: {
                        boolean bl2;
                        block40: {
                            block41: {
                                Object object6;
                                block58: {
                                    block52: {
                                        int n;
                                        block51: {
                                            block50: {
                                                float f;
                                                block49: {
                                                    Object object7;
                                                    block48: {
                                                        class_3414 class_34142;
                                                        block45: {
                                                            block47: {
                                                                block46: {
                                                                    block42: {
                                                                        block44: {
                                                                            block43: {
                                                                                l = a ^ 0x17499B2C94C1L;
                                                                                stringArray = FastBreak.field328();
                                                                                module_2C3908 = object2;
                                                                                object3 = ((EventPacket)object).getPacket();
                                                                                try {
                                                                                    bl2 = object3 instanceof class_2767;
                                                                                    if (stringArray == null) break block40;
                                                                                    if (!bl2) break block41;
                                                                                }
                                                                                catch (class_151 class_1512) {
                                                                                    throw CoordLogger.a(class_1512);
                                                                                }
                                                                                object2 = (class_2767)object3;
                                                                                object3 = null;
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            object7 = ((class_2767)object2).method_11894().comp_349();
                                                                                            class_34142 = class_3417.field_14981;
                                                                                            if (stringArray == null) break block42;
                                                                                            if (object7 != class_34142) break block43;
                                                                                        }
                                                                                        catch (class_151 class_1513) {
                                                                                            throw CoordLogger.a(class_1513);
                                                                                        }
                                                                                        object7 = (Boolean)module_2C3908.string27.getValue();
                                                                                        if (stringArray == null) break block44;
                                                                                    }
                                                                                    catch (class_151 class_1514) {
                                                                                        throw CoordLogger.a(class_1514);
                                                                                    }
                                                                                    if (!((Boolean)object7).booleanValue()) break block43;
                                                                                }
                                                                                catch (class_151 class_1515) {
                                                                                    throw CoordLogger.a(class_1515);
                                                                                }
                                                                                long unused1 = 0x25D50AA10A16F2CFL ^ l;
                                                                                Object[] objectArray = new Object[3];
                                                                                objectArray[3 ^ 3] = ((class_2767)object2).method_11890();
                                                                                objectArray[3 & 5] = ((class_2767)object2).method_11889();
                                                                                objectArray[2] = ((class_2767)object2).method_11893();
                                                                                object6 = object3 = CoordLogger.d("\u00d0", Version.$("End portal was activated at X: %s, Y: %s, Z: %s"), (Object)objectArray, (long)7667294839434016246L, (long)l);
                                                                                break block58;
                                                                            }
                                                                            object7 = ((class_2767)object2).method_11894().comp_349();
                                                                        }
                                                                        class_34142 = class_3417.field_14773;
                                                                    }
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                if (stringArray == null) break block45;
                                                                                if (object7 != class_34142) break block46;
                                                                            }
                                                                            catch (class_151 class_1516) {
                                                                                throw CoordLogger.a(class_1516);
                                                                            }
                                                                            object7 = (Boolean)module_2C3908.invoke44.getValue();
                                                                            if (stringArray == null) break block47;
                                                                        }
                                                                        catch (class_151 class_1517) {
                                                                            throw CoordLogger.a(class_1517);
                                                                        }
                                                                        if (!((Boolean)object7).booleanValue()) break block46;
                                                                    }
                                                                    catch (class_151 class_1518) {
                                                                        throw CoordLogger.a(class_1518);
                                                                    }
                                                                    long unused2 = 0x26C2956FBFF96E72L ^ l;
                                                                    Object[] objectArray = new Object[3];
                                                                    objectArray[3 ^ 3] = ((class_2767)object2).method_11890();
                                                                    objectArray[4 ^ 5] = ((class_2767)object2).method_11889();
                                                                    objectArray[2] = ((class_2767)object2).method_11893();
                                                                    object6 = object3 = CoordLogger.d("\u00d0", CommandUtils.$("Ender dragon was killed at X: %s, Y: %s, Z: %s"), (Object)objectArray, (long)7667294839434016246L, (long)l);
                                                                    break block58;
                                                                }
                                                                object7 = ((class_2767)object2).method_11894().comp_349();
                                                            }
                                                            try {
                                                                if (stringArray == null) break block48;
                                                                class_34142 = class_3417.field_14792;
                                                            }
                                                            catch (class_151 class_1519) {
                                                                throw CoordLogger.a(class_1519);
                                                            }
                                                        }
                                                        try {
                                                            if (object7 != class_34142) break block49;
                                                            object7 = module_2C3908.string80.getValue();
                                                        }
                                                        catch (class_151 class_15110) {
                                                            throw CoordLogger.a(class_15110);
                                                        }
                                                    }
                                                    try {
                                                        n = (((Boolean)object7).booleanValue()) ? 1 : 0;
                                                        if (stringArray == null) break block50;
                                                        if (n == 0) break block49;
                                                    }
                                                    catch (class_151 class_15111) {
                                                        throw CoordLogger.a(class_15111);
                                                    }
                                                    long unused3 = 0xF10A5C8264F233CL ^ l;
                                                    Object[] objectArray = new Object[3];
                                                    objectArray[3 & 4] = ((class_2767)object2).method_11890();
                                                    objectArray[5 >> 2] = ((class_2767)object2).method_11889();
                                                    objectArray[2] = ((class_2767)object2).method_11893();
                                                    object6 = object3 = CoordLogger.d("\u00d0", Version.$("Wither has been spawned at X: %s, Y: %s, Z: %s"), (Object)objectArray, (long)7667294839434016246L, (long)l);
                                                    break block58;
                                                }
                                                n = (f = GlobalsImpl12.string78(new class_243(((class_2767)object2).method_11890(), ((class_2767)object2).method_11889(), ((class_2767)object2).method_11893())) - 255.0f) == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
                                            }
                                            try {
                                                try {
                                                    if (stringArray == null) break block51;
                                                    if (n <= 0) break block52;
                                                }
                                                catch (class_151 class_15112) {
                                                    throw CoordLogger.a(class_15112);
                                                }
                                                n = ((Boolean)module_2C3908.string65.getValue()).booleanValue() ? 1 : 0;
                                            }
                                            catch (class_151 class_15113) {
                                                throw CoordLogger.a(class_15113);
                                            }
                                        }
                                        if (n != 0) {
                                            long unused4 = 0x2CC657BB7C64DA90L ^ l;
                                            Object[] objectArray = new Object[3];
                                            objectArray[5 >> 3] = ((class_2767)object2).method_11890();
                                            objectArray[2 ^ 3] = ((class_2767)object2).method_11889();
                                            objectArray[2] = ((class_2767)object2).method_11893();
                                            object3 = CoordLogger.d("\u00d0", CommandUtils.$("Unknown sound at X: %s, Y: %s, Z: %s"), (Object)objectArray, (long)7667294839434016246L, (long)l);
                                        }
                                    }
                                    object6 = object3;
                                }
                                try {
                                    if (object6 == null) return;
                                    module_2C3908.sendNotification(NotificationType.INFO, (String)((Object)((NotificationType)((Object)((String)object3)))));
                                    return;
                                }
                                catch (class_151 class_15114) {
                                    throw CoordLogger.a(class_15114);
                                }
                            }
                            object5 = object3 = ((EventPacket)object).getPacket();
                            try {
                                if (stringArray == null) break block53;
                                bl2 = object5 instanceof class_2777;
                            }
                            catch (class_151 class_15115) {
                                throw CoordLogger.a(class_15115);
                            }
                        }
                        if (!bl2) return;
                        object5 = object3;
                    }
                    object = (class_2777)object5;
                    if ((Boolean)module_2C3908.invoke23.getValue() == false) return;
                    object3 = Globals.mc.field_1687.method_8469(((class_2777)object).comp_3237());
                    try {
                        try {
                            if (object3 == null) return;
                            if (Globals.mc.field_1724.method_5739((class_1297)object3) < 255.0f) {
                                return;
                            }
                        }
                        catch (class_151 class_15116) {
                            throw CoordLogger.a(class_15116);
                        }
                    }
                    catch (class_151 class_15117) {
                        throw CoordLogger.a(class_15117);
                    }
                    object = ((class_2777)object).comp_3238().comp_3148();
                    try {
                        bl = object3 instanceof class_1657;
                        if (stringArray == null) break block55;
                        object4 = object3;
                        if (!bl) break block56;
                    }
                    catch (class_151 class_15118) {
                        throw CoordLogger.a(class_15118);
                    }
                    String string = ((class_1657)object4).method_5477().getString();
                    long unused5 = 0x4E8F5F2C99E922F4L ^ l;
                    Object[] objectArray = new Object[4];
                    objectArray[3 ^ 3] = string;
                    objectArray[5 >> 2] = ((class_243)object).field_1352;
                    objectArray[2] = ((class_243)object).field_1351;
                    objectArray[3] = ((class_243)object).field_1350;
                    module_2C3908.sendNotification(NotificationType.INFO, (String)((Object)((NotificationType)((Object)((String)((Object)CoordLogger.d("\u00d0", Version.$("%s teleported in the direction of X: %s, Y: %s, Z: %s"), (Object)objectArray, (long)7667294839434016246L, (long)l)))))));
                    return;
                }
                bl = object4 instanceof class_6025;
            }
            if (!bl) return;
            object2 = (class_6025)object3;
            try {
                try {
                    class_105832 = object2.method_66287();
                    if (stringArray == null) break block57;
                    if (class_105832 == null) return;
                }
                catch (class_151 class_15119) {
                    throw CoordLogger.a(class_15119);
                }
                class_105832 = object2.method_66287();
            }
            catch (class_151 class_15120) {
                throw CoordLogger.a(class_15120);
            }
        }
        String string = RusherhackImpl56.string157(class_105832.method_66263().toString());
        object2 = ((class_1297)object3).method_5477().getString();
        long unused6 = 0x214993A383DD81EDL ^ l;
        Object[] objectArray = new Object[5];
        objectArray[3 & 4] = string;
        objectArray[5 >> 2] = object2;
        objectArray[2] = ((class_243)object).field_1352;
        objectArray[3] = ((class_243)object).field_1351;
        objectArray[4] = ((class_243)object).field_1350;
        module_2C3908.sendNotification(NotificationType.INFO, (String)((Object)((NotificationType)((Object)((String)((Object)CoordLogger.d("\u00d0", CommandUtils.$("%s's %s teleported in the direction of X: %s, Y: %s, Z: %s"), (Object)objectArray, (long)7667294839434016246L, (long)l)))))));
    }

    @Subscribe
    private void invoke138(EventQuit object) {
        long l = a ^ 0x70F520E44745L;
        CoordLogger module_2C3908 = object2;
        Object object2 = object;
        object = module_2C3908;
        ((CoordLogger)object).string116.clear();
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3737;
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
                throw new RuntimeException("org/rusherhack/client/impl/CoordLogger", exception);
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
            CoordLogger.c[n2] = CoordLogger.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CoordLogger.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/CoordLogger" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = g[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 11;
            case 1 -> 54;
            case 2 -> 38;
            case 3 -> 58;
            case 4 -> 57;
            case 5 -> 23;
            case 6 -> 30;
            case 7 -> 27;
            case 8 -> 37;
            case 9 -> 49;
            case 10 -> 55;
            case 11 -> 47;
            case 12 -> 4;
            case 13 -> 18;
            case 14 -> 0;
            case 15 -> 3;
            case 16 -> 32;
            case 17 -> 25;
            case 18 -> 24;
            case 19 -> 17;
            case 20 -> 21;
            case 21 -> 43;
            case 22 -> 52;
            case 23 -> 44;
            case 24 -> 8;
            case 25 -> 13;
            case 26 -> 62;
            case 27 -> 31;
            case 28 -> 36;
            case 29 -> 5;
            case 30 -> 16;
            case 31 -> 40;
            case 32 -> 61;
            case 33 -> 50;
            case 34 -> 33;
            case 35 -> 60;
            case 36 -> 41;
            case 37 -> 10;
            case 38 -> 6;
            case 39 -> 34;
            case 40 -> 19;
            case 41 -> 22;
            case 42 -> 46;
            case 43 -> 53;
            case 44 -> 1;
            case 45 -> 7;
            case 46 -> 48;
            case 47 -> 9;
            case 48 -> 29;
            case 49 -> 26;
            case 50 -> 14;
            case 51 -> 20;
            case 52 -> 2;
            case 53 -> 59;
            case 54 -> 51;
            case 55 -> 12;
            case 56 -> 45;
            case 57 -> 39;
            case 58 -> 35;
            case 59 -> 42;
            case 60 -> 28;
            case 61 -> 63;
            case 62 -> 15;
            default -> 56;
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
        CoordLogger.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = g;
        g[0] = "\b\t]*\t)\b\tJv\u0005&\u0012BJh\u00053\u00153\u001f<\\p";
        objectArray[1] = "\u001eA|Y1K\u0015Nm\u0016PE\u001eEiL";
        objectArray[2] = ":I\u001b+tr:I\fwx} \u0002\fixh's^7 ,";
        objectArray[3] = "'3\u001fkFj'3\b7Je=x\b)Jp:\tYp\u001d2";
        objectArray[4] = "iW#\u0001c}iW4]ors\u001c4Cogtme\u00189#";
        objectArray[5] = Integer.TYPE;
        CoordLogger.i[5] = "java/lang/Integer";
        objectArray[6] = "H\u001b>;`\u007fH\u001b)glpRP)yleU!y!<!";
        objectArray[7] = "?<O\u0000ne?<X\\bj%wXBb\u007f\"\u0006\b\u001a28";
        objectArray[8] = "W7?N}:W7(\u0012q5M|(\fq J\rzP!k\u000b";
        objectArray[9] = "0\u001fc8s7;\u0010rw\u00194/\u001cy<";
        objectArray[10] = Double.TYPE;
        CoordLogger.i[10] = "java/lang/Double";
        objectArray[11] = "\u0015OvV!\u0016\u0015Oa\n-\u0019\u000f\u0004a\u0014-\f\bu1I|";
        objectArray[12] = " \u000b}\u0006-= \u000bjZ!2:@jD!'=1>\u001cv";
        objectArray[13] = "FR$\u0016\u000e\u0007ZH&J\u0014\u0013JKm[\u0013\u0000L\u000e0]\b\u0006@N$\u0016/\u0017]T*V\u001b";
        objectArray[14] = "X\\l\u0011ZnDFnM@zTE%\\DrR@\u007f\u0011AvGB%\u03f7";
        objectArray[15] = "+P'\u0002CV7J%^YB'InO^Q!\f3IEW-L'\u0002sL+N%M_p!V4E_D";
        objectArray[16] = "\u0004+\u001bI>\u0016\u0004+\f\u00152\u0019\u001e`\f\u000b2\f\u0019\u0011]PeH";
        objectArray[17] = "\fV,sc\u000f\u0010L./y\u001b\u0000Oe>}\u0013\u0006J?sp\n\n\n.+t\u0014\u0017We3t\u000e\u0014K96??\u0015A%)A\u001b\u0000O.)";
        objectArray[18] = "N\u001f@<L5N\u001fW`@:TTW~@/S%\u0006'\u0018j";
        objectArray[19] = "C5'rbAC50.nNY~00n[^\u000feo7";
        objectArray[20] = "r\u0004\u001aIYZn\u001e\u0018\u0015CN~\u001dS\u0004GFx\u0018\tIi";
        objectArray[21] = "Z\u0000~C\ttZ\u0000i\u001f\u0005{@Ki\u0001\u0005nG:8YW";
        objectArray[22] = Float.TYPE;
        CoordLogger.i[22] = "java/lang/Float";
        objectArray[23] = "4kZ+UR?dKd9Q1fI+\u0015";
        objectArray[24] = Boolean.TYPE;
        CoordLogger.i[24] = "java/lang/Boolean";
        objectArray[25] = " OJ/[( O]sW':\u0004]mW2=u\u000f7\u0003v";
        objectArray[26] = "\u0002\r/j/r\u001e\u0017-65f\u000e\u0014f'2u\bQ&+)n\u000b\u0016+%)n\u0002\u0011f\n2s\u0004\u0019!'<s\u0004\u0010&\u0010$w\b";
        objectArray[27] = "\u001e\u0016(\u001c0@\u001e\u0016?@<O\u0004]?^<Z\u0003,m\u0002h\u0011C";
        objectArray[28] = "\u0001C-b\u001b%\u001fK7-`\u0005\"f";
        objectArray[29] = "}3O{ORa)M'UFq*\u00066QNw/\\{\u0346";
        objectArray[30] = "Wgci\u00100\\hr&m(Oo{o";
        objectArray[31] = "(9\u000fVb\u00074#\r\nx\u0013$ F\u001b|\u001b\"%\u001cVy\u001f7'F\u01e8";
        objectArray[32] = "\u0000-\u0007D\u007fJu\r\fKn\u0005\b\u0015\u001fLgL`";
        objectArray[33] = "\b*T1i\u0012\b*Cme\u001d\u0012aCse\b\u0015\u0010\u0016/6N";
        objectArray[34] = "\u001aI`jWT\u0006Sb6M@\u0016P)'IH\u0010UsjDQ\u001c\u0015a!DU\u0000IbjHN\u0011Nk!\u000bl\u001a_r(@";
        objectArray[35] = Void.TYPE;
        CoordLogger.i[35] = "java/lang/Void";
        objectArray[36] = "\u001a\\eDT\u0011\u0006Fg\u0018N\u0005\u0016E,\tI\u0016\u0010\u0000a\u0005K\t\u0014@fDe\u000b\u0018Cc\u0004B1\u0001Gn\u0019";
        objectArray[37] = "\u000b=t\u0000\"Q\u0017'v\\8E\u0007$=M?V\u0001afZ9H\u0017aEK\"W\r }";
        objectArray[38] = "L*\u001c{kWL*\u000b'gXVa\u000b9gMQ\u0010Y`7";
        objectArray[39] = "@\u000fG\u0018Ec5/L\u0017T,T!G\u001cPv ";
        objectArray[40] = "D\u000e^\u0016\u0013wX\u0014\\J\tcH\u0017\u0017[\rkN\u0012M\u0016\u0000rBR~T\u000e`J\u0010J";
        objectArray[41] = "Mtec\u0012|Qng?\bhAm,.\f`Ghvc\u0001yK(d(\u0001}Wtgc\rfFsn(NDMbw!\u0005JCrg*\u000f{[";
        objectArray[42] = "k\u0003t\u0005OOB:h\u001fM\u0013X.x\u001c\u0006\u0002_=~Y[\u0004D;r\u0019OOc*o\u0003A\u000fWt";
        objectArray[43] = "W*Y.]\u001dI\"Ca>\tM";
        objectArray[44] = "0x~\u007fb\u0007,b|#x\u0013<a72|\u001b:dm\u007fq\u00026$l%y\u001e,$N>b\u001e;_m8|\u0001";
        objectArray[45] = "9zY2DD'rC}&X o";
        objectArray[46] = "+\u0014L+\u0018.5\u001cVd\u007f/$\u0007[>Y)";
        objectArray[47] = "\"Ww-t!)Xfb\u0017,<^";
        objectArray[48] = "-\u000e\u0010\u0015\u000bixL\r@exqR\f~^)-\bt\u0015_v-^\u0006P\u0000tx7";
        objectArray[49] = "d+s[gqw|iV\u000bu~|d]jxbYuE\u000be&}&[2u$p\u0018Tb&cgv\u00044{)\u001a";
        objectArray[50] = "\n%\\c\u000e|_gA6`mVy@\b[<\n,8b\u001blMy[8\u0018`L\u001c";
        objectArray[51] = "'L>\u0007,\u0011&[aFP_pGy\u001b\u0017O\u0019\u001ch\u001b\"SdSz\u001b9!'L>\u0007,\u0011&[aFP";
        objectArray[52] = "\u0012SK\u001b-A\u001aD\u0014\u0005M\u001bF_N\u0001!)\u0014\u0018\u0017V|~F@SV(O\u0010BH\u0016M";
        objectArray[53] = "#T\nj?u\"\u000eE?Z}\u007fCd;>o\u007f?Am=,}\u0006Qo0\u0012";
        objectArray[54] = "_0 lf?\rg$f[\u02496`d.74\u0006iz}c";
        objectArray[55] = "LM9=,?_\u001a#0@*\\\u00195,-PJC5l/iZA8R;oVB=k+m[|";
        objectArray[56] = "?LH\u0016yTm\u001bL\u001cD\u0147V\u001c\fT(_f\u0015\u0012\u0007|";
        objectArray[57] = "\t?\u0011\"lc\t;\u0014\"Vt\u000e8rq=x\u000e8*s(|\t%K#2j\u001aD";
        objectArray[58] = "g\u001bl@:8tLvMV<~GnUV0}\u0013`\u001eo+\"Fv/";
        objectArray[59] = "Y7\u001eE?F\u00157I\u001b\u0001I\b3\u0017\u0019V\u001eWnLum@T2\u0018\u0012<N\n/";
        objectArray[60] = ",5K\u000bJN~j\u000e\n3\u03e1Ah\u0015\u0018\u0003\u0013p>\u0017\u0003Cv/a\b\u0015BJ+y\u0012\u000b3";
        objectArray[61] = "\u0017>\f\u001db2\b7\u0018MXe\u001fa\u0011O1i&o\u0011_5\u000f\u0018oMX%aH9\u0010\u0012X";
        objectArray[62] = "\f\u001d-K7y\u0016A'\u0012V#\u000e\u0011'B*%\b|\"@=%\tGlM9:r";
        objectArray[63] = "}\u0015\u001df|>+\u0017\u0006&\u0019aq\u001b\u0004:N6+KYV&c}\u0004\u0012+iq}\u001f";
        objectArray[64] = "*SDd\u007fo9\u0004^i\u0013z:\u001aKbxmW\u0019\u0010l-on\t\u0012a\u0013{h\u0005\u0011d*kj\b/p,gi\r\u0016`.jW";
        objectArray[65] = "J<`R68\u0018kdX\u000b\u0106#l$\u0010g3\u0013e:C3";
        objectArray[66] = "`\u00137NS\u00138U.R4\u0002=@-LcU`\u0012x\u001a4Q=\u0016/@\r\t7M6";
        objectArray[67] = "[`\u0012\u007fo6SwMa\u000fl\u000fl\u0017ec^X+L;0\t]|\u001ap}t\u0012n\u001ak\u000f";
        objectArray[68] = "B\u0006.L\u0006v\u0018\u0005\"Mc~\u0018\u0018<gX,CMD]\u0000hO\u0018u\u000b\u0002s\u000f}";
        objectArray[69] = "\u0018J|\u0014k}J\u001dx\u001eV\u04cbq\u001a8V:vA\u0013&\u0005n";
        objectArray[70] = "AqO\u000f\u0015\u0015\u0019;O\u0006/\u001aJ=^\u000bC(\u0019\u007f\u0004\\\u0010\u007fF9[\u001e\u0015\u001eW(^V/";
        objectArray[71] = "\u0007h[\u0015\b\u0010Vf\u0005\bc\u0012\u0006s\u0006\u001e\u000f [3XHcKQj]\u0010\u0011\u000e\u000eh\byZ\u0007\u000er\u0006FR\u0010Qlf";
        objectArray[72] = "m\u001boY\u000bg;\u0019t\u0019n8a\u0015v\u00059o;E(iQ:m\n`\u0014\u001e(m\u0011";
        objectArray[73] = "d\u001dZ8^y<[C$9h9N@:n?d\u0012\u0014o9;9\u0018B6\u0000c3C[";
        objectArray[74] = "Rj\u0011\u0010 \u0011Mc\u0005@\u001aRT6\u0015B]B=2\u0001\u0017`QSbWJ*,Rj\u0011\u0010 \u0011Mc\u0005@\u001a";
        objectArray[75] = "\u0006r\u0012Jxn\u000fwBUIi\f,E}.n\u0000$HP n\u0000-O;(#\u001apJ\u0005xn\u00016)X8}\u001aqWU+n\u0002JN\\puPsU\u0003%ca";
        objectArray[76] = "k\u0006>f\u0013\u0015h\u000e8ac\u0001\u0013\u000b,d\u0018\u0016m\u0006?w\u0000-p\u00192pXS}\n!hc";
        objectArray[77] = "!\u0005aXc[gR3G\nKX\\zHq\\&Qi[ig;Nd\\1\u00196]wD\n";
        objectArray[78] = "-\t\u000ejbP\u007f^\n`_\u0391DYJ(3[tPT{g";
        objectArray[79] = "{t\u0014>\u000f%?+Npbg}j\f\u0001]pib\u0002|\u0012biyp>\u000eqvb\rq\u001cqm\u0010";
        objectArray[80] = " >\"\tDp()}\u0017$*t2'\u0013H\u0018$q\u007fK$\"z3w\u0011\u0015tx(7t\u001b#t<5\tT1t'G";
        objectArray[81] = "\u0010h\u0000;YsB?\u00041d{y(R/\u0019h\tnV~\u0007\u0012\u0000<Q<\u001ebF8\u0000\"d";
        objectArray[82] = "'\u001dL*\u001f\u0004*\u000e_2$\u0014#\u0016F8Xz'\u001dL*\u001f\u0004*\u000e_2$\u0000%\u0017^6B\u0014>\\XQG\u000b+\u0017\u0018/J\u00188\u000f#";
        objectArray[83] = "km`]6)fi2]\u000e>lw=Xb\f82m\u000e2[8g,R75n37?";
        objectArray[84] = "\u007f\u0005\u0010=%\u0001w\u0012O#E[+\t\u0015')i|NNz|>y\u0019\u001827C6\u000b\u0018)E";
        objectArray[85] = "zEcc%x~B uJ,-\u0006\u0000y0\"&\u0015[f;,;A%k(?#z";
        objectArray[86] = "I=_{\u000f\u0002\u001fiD\u0016]\u000b\u0015)y-\n]p*\u0011q\b\u0003I:\u0013|6";
        objectArray[87] = ".]\u0000Q\u0010u&J_Op/zQ\u0005K\u001c\u001d*\u0011Z\u0013pp(\u0015\u0003CKt/V\u0015,";
        objectArray[88] = "T7jgt/\fqs{\u0013>\tdpeDiT6+2\u0013m\t2ri*5\u0003ik";
        objectArray[89] = "Qk+E\u000bjB<1HgjA&@QXb\u00125yAZo,!\u007fMYj\u00151}@g";
        objectArray[90] = "D\rUh\rrS\u0019[j`tT\u0014yg\u001czE\tYz`eX\u0018T`[\u007f\u0004\u0012\r\u0001";
        objectArray[91] = "[3=xH(\u00173j&v'\n74$!pT`lHF5\u0019%!w\t\"\u0012 ";
        objectArray[92] = "XRiX~7UV;XF _H4]*\u0012\u000b\rd\nwE\rX9H48BJ9SF";
        objectArray[93] = "d4\u0002`\r#*9\u0006\u007fv~v/\u0015\u0007\r'|a\u0006>\u001d%q_";
        objectArray[94] = "&\u00069]7!+\u0002k]\u000f6!\u001cdXc\u0004uY4\u000e7Ss\fiM}.<\u001eiV\u000f";
        objectArray[95] = "b9\\^\u0002\u001c0nXT?\u020a\u000bi\u0018\u001cS\u0017;`\u0006O\u0007";
        objectArray[96] = "Tg,.1\t]b|1\u0000\u000f^0v$|\u0018I\u0004z#|\u0014U0l_|\u000fK/'3r\u000eT6\u00178gLTn.#8\u0019B_";
        objectArray[97] = "3t,,l\ra#(&Q\u0402Z0\"=>\u00005#u'3";
        objectArray[98] = "+M_\u0006;q6\nNVZ$&NA\u000f6\u0016v\u000e\u001eWZ{t\nG\u0007a\u007fsIQh";
        objectArray[99] = "\u0004\u001bN|6OJ\u0016JcM\u0014\u0012\u000bcv=\b{\u0010L#7\t\u0015@\u001a~}t";
        objectArray[100] = "PO'fbO\u0000\u0002< \u00010w0\u001b\\`@JD?b0\rQ\u0002";
        objectArray[101] = "=zD:OBkx_z*\u001d1t]f}Jk$\u0001\n\u0015\u001f=kKwZ\r=p";
        objectArray[102] = "y4Q\u001f$\th%TW\u001e\ru0T\nr?&r\u000eS%hz(\u000f\u0017o\r|%Q\r\u001e";
        objectArray[103] = "U`SyY\u0019TePp&\u05006m\u001bu]BH`\bfEyU\u007f\u0005a\u001d\u0007Xl\u0016y&";
        objectArray[104] = "]^\u001c\"nCZ\u001aN;\u0002\u02988\u0007Egk\u0018_\r\u0018!< ";
        objectArray[105] = "<*\f)n\u0013/}\u0016$\u0002\u0004<gg==\u001b\u007ft^-?\u0016A`X!<\u0013xpZ,\u0002\u0007~|Y);\u0017|qg";
        objectArray[106] = "hY^P\u0005$`N\u0001Ne~<U[J\tLk\u0012\u0000\u0014U\u001bnEV_\u0017f!WVDe";
        objectArray[107] = "(<\tlbA9,\u0006l\u0006f\u0014\u001f.\u0019\u0006B*&S1~S:)S";
        objectArray[108] = "2P[\f\u0019\u000b}GP\thQoPI\u0014\u0004c?\u0013\u0012Bh\rrIT\u0013W\u0005e\u0016Js\u0006P|\\XO\u0002HfB)";
        objectArray[109] = ";qf[;'6u4[\u00030<k;^o\u0002h.k\b8Un{6Kq(!i6P\u0003";
        objectArray[110] = "e\u0016rV\u001b\u0002c\u001b,Lj\u001b`)5V\u000b\u0001hr*]\u0005\u001c<\f'N\u0016\u0004\u0007";
        Object[] objectArray2 = objectArray;
        objectArray[111] = "I\u000fA]R\u0010\n\u0000IJ1\u0010X~\u001a[\\E\r\u001fV[\u000b\u001b";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = CoordLogger.C(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                CoordLogger.g[n] = clazz = Class.forName(i[n]);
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
        Field field = CoordLogger.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = CoordLogger.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = CoordLogger.C(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = CoordLogger.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CoordLogger.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CoordLogger.o(clazz3, string2, clazz2)) != null) {
                    CoordLogger.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CoordLogger.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CoordLogger.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CoordLogger.D(79592259066815L, 0L);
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
        Method method = CoordLogger.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = CoordLogger.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = CoordLogger.C(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = CoordLogger.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CoordLogger.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CoordLogger.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        CoordLogger.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CoordLogger.D(79592259066815L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CoordLogger.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CoordLogger.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CoordLogger.D(79592259066815L, 0L);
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
            if (c == '\u00e1' || c == '\u00f9' || c == '\u00fd' || c == '\u00ef') {
                field = CoordLogger.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e1' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f9' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = CoordLogger.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '$' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = CoordLogger.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/CoordLogger" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(CoordLogger.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CoordLogger.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

