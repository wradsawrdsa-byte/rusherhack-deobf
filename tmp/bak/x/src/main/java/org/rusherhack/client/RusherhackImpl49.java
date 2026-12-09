/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  oshi.SystemInfo
 */
package org.rusherhack.client;

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1157;
import net.minecraft.class_151;
import org.rusherhack.client.GlobalsImpl5;
import org.rusherhack.client.RusherHackImpl;
import org.rusherhack.client.Rusherhack$125;
import org.rusherhack.client.LoggerImpl;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.bind.key.GLFWKey;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventQuit$Reason;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.events.internal.EventRusherHack$Unload;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.impl.WindowManagerImpl;
import org.rusherhack.client.impl.NotificationManagerImpl;
import org.rusherhack.client.impl.RelationManagerImpl;
import org.rusherhack.client.impl.BindManagerBaseImpl;
import org.rusherhack.client.impl.RusherhackImpl10;
import org.rusherhack.client.impl.IRusherhack2;
import org.rusherhack.client.impl.RusherhackImpl13;
import org.rusherhack.client.impl.RusherhackImpl19;
import org.rusherhack.client.impl.CommandManagerImpl;
import org.rusherhack.client.impl.WaypointManagerImpl;
import org.rusherhack.client.impl.ConfigManagerImpl;
import org.rusherhack.client.impl.RusherhackImpl26;
import org.rusherhack.client.impl.RusherhackImpl29;
import org.rusherhack.client.impl.RotationManagerImpl;
import org.rusherhack.client.impl.FieldRegistryImpl;
import org.rusherhack.client.impl.RusherHackRegistryImpl;
import org.rusherhack.client.impl.RusherhackImpl38;
import org.rusherhack.client.impl.ThemeManagerImpl;
import org.rusherhack.client.impl.FeatureManagerImpl;
import org.rusherhack.client.impl.HudManagerImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ClickGUI;
import org.rusherhack.client.impl.render.RenderImpl7;
import org.rusherhack.client.impl.render.GlobalsImpl13;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.local.LocalAccess;
import org.rusherhack.local.LocalResources;
import oshi.SystemInfo;

public final class RusherhackImpl49 {
    public static final long field557;
    private final RusherhackImpl26 field66;
    private static final File field35;
    private final NotificationManagerImpl field411;
    private final RusherhackImpl19 field358;
    public static final boolean field615;
    private final RusherHackRegistryImpl field273;
    private final RelationManagerImpl field493;
    private final Rusherhack$125 field78;
    private final JsonConfiguration field445;
    public static final SystemInfo field67;
    private final ThemeManagerImpl field443;
    private final BindManagerBaseImpl field60;
    private final CommandManagerImpl string160;
    public static RusherhackImpl49 field381;
    private final GlobalsImpl5 field232;
    private final ConfigManagerImpl field218;
    private final WindowManagerImpl field422;
    public static final boolean field625;
    private final HudManagerImpl string125;
    public static final EventBus invoke132;
    public static final boolean field173;
    private final FeatureManagerImpl field88;
    public static final File field334;
    private final RotationManagerImpl field373;
    private final RusherhackImpl38 field586;
    private final RusherhackImpl10 method58;
    private final WaypointManagerImpl w;
    private final FieldRegistryImpl field31;
    public static final Path field69;
    public static final Logger field591;
    private static final RusherHackImpl field70;
    private static String[] field491;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    public static void invoke97() {
        CallSite callSite;
        long l;
        block4: {
            block5: {
                l = a ^ 0x45AF782F7C6CL;
                CallSite callSite2 = RusherhackImpl49.c("\u00aa", (long)8545140061873046718L, (long)l);
                try {
                    try {
                        callSite = RusherhackImpl49.c("\u00a2", (long)8550885410034542873L, (long)l);
                        if (callSite2 != null) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl49.c("\u00aa", (Object)class_1512, (long)8551858537246197852L, (long)l);
                    }
                    RusherhackImpl49.c("t", (Object)RusherhackImpl49.c("\u00a2", (long)8550885410034542873L, (long)l), (long)8547968831188354824L, (long)l);
                    RusherhackImpl49.c("\u00c6", null, (long)8550885410034542873L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl49.c("\u00aa", (Object)class_1513, (long)8551858537246197852L, (long)l);
                }
            }
            RusherhackImpl49.c("\u00c6", (RusherhackImpl49)new RusherhackImpl49(), (long)8550885410034542873L, (long)l);
            callSite = RusherhackImpl49.c("\u00a2", (long)8550885410034542873L, (long)l);
        }
        RusherhackImpl49.c("t", (Object)callSite, (long)8550270024058116751L, (long)l);
    }

    public WaypointManagerImpl invoke37() {
        long l = a ^ 0xA57C82861E3L;
        return RusherhackImpl49.c("\u00e9", (Object)this, (long)7719433056278022304L, (long)l);
    }

    public RusherhackImpl19 string121() {
        long l = a ^ 0xC3551F3A6CCL;
        return RusherhackImpl49.c("\u00e9", (Object)this, (long)-6050032972363892778L, (long)l);
    }

    public RusherHackRegistryImpl invoke16() {
        long l = a ^ 0x695ED7BC821CL;
        return RusherhackImpl49.c("\u00e9", (Object)this, (long)-8585453751240958903L, (long)l);
    }

    public FeatureManagerImpl invoke26() {
        long l = a ^ 0x1C6AFA3C13ACL;
        return RusherhackImpl49.c("\u00e9", (Object)this, (long)1829492604126966791L, (long)l);
    }

    public Rusherhack$125 invoke19() {
        long l = a ^ 0xF67DA483374L;
        return RusherhackImpl49.c("\u00e9", (Object)this, (long)4160432107760402568L, (long)l);
    }

    public BindManagerBaseImpl invoke113() {
        long l = a ^ 0x66358F23E439L;
        return RusherhackImpl49.c("\u00e9", (Object)this, (long)-1242473374639956232L, (long)l);
    }

    public NotificationManagerImpl invoke135() {
        long l = a ^ 0x3CE63F150BE6L;
        return RusherhackImpl49.c("\u00e9", (Object)this, (long)82442659819063618L, (long)l);
    }

    public CommandManagerImpl invoke11() {
        long l = a ^ 0x6689FE88B736L;
        return RusherhackImpl49.c("\u00e9", (Object)this, (long)-4770047307026323191L, (long)l);
    }

    public RusherhackImpl38 field469() {
        long l = a ^ 0x79C3526576F4L;
        return RusherhackImpl49.c("\u00e9", (Object)this, (long)8951362391464006402L, (long)l);
    }

    public RotationManagerImpl field433() {
        long l = a ^ 0x70D9E05AC2C4L;
        return RusherhackImpl49.c("\u00e9", (Object)this, (long)-4019862881123166677L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    private RusherhackImpl49() {

        throw new UnsupportedOperationException("decompiled constructor body unavailable");
    }
    public HudManagerImpl invoke5() {
        long l = a ^ 0x7F58DC79FED2L;
        return RusherhackImpl49.c("\u00e9", (Object)this, (long)-858409240994482912L, (long)l);
    }

    public WindowManagerImpl invoke15() {
        long l = a ^ 0x457C20C61422L;
        return RusherhackImpl49.c("\u00e9", (Object)this, (long)2227925531046936776L, (long)l);
    }

    public GlobalsImpl5 invoke50() {
        long l = a ^ 0xA7CF51EA3CAL;
        return RusherhackImpl49.c("\u00e9", (Object)this, (long)-6253260109120294917L, (long)l);
    }

    public RelationManagerImpl invoke111() {
        long l = a ^ 0x2960F7B74C5FL;
        return RusherhackImpl49.c("\u00e9", (Object)this, (long)5091305817801089097L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public void a() {
        long l = a ^ 0x32E22B306B48L;
        RusherhackImpl49.c("t", (Object)RusherhackImpl49.c("\u00a2", (long)7028577736194607338L, (long)l), (Object)new EventQuit((EventQuit$Reason)((Object)RusherhackImpl49.c("\u00a2", (long)7027021670350176723L, (long)l))), (Object)RusherhackImpl49.c("\u00a2", (long)7030088291290418137L, (long)l), (long)7039552676571796054L, (long)l);
        CallSite callSite = RusherhackImpl49.c("\u00aa", (long)7039716457302201242L, (long)l);
        RusherhackImpl49.c("t", (Object)RusherhackImpl49.c("\u00a2", (long)7028577736194607338L, (long)l), (Object)new EventRusherHack$Unload(), (Object)RusherhackImpl49.c("\u00a2", (long)7028168625234672962L, (long)l), (long)7039552676571796054L, (long)l);
        CallSite callSite2 = callSite;
        try {
            RusherhackImpl49.c("t", (Object)RusherhackImpl49.c("\u00e9", (Object)this, (long)7040943703108256166L, (long)l), (long)7041967415075130797L, (long)l);
            RusherhackImpl49.c("t", (Object)RusherhackImpl49.c("\u00a2", (long)7028577736194607338L, (long)l), (Object)new EventRusherHack$Unload(), (Object)RusherhackImpl49.c("\u00a2", (long)7030088291290418137L, (long)l), (long)7039552676571796054L, (long)l);
            RusherhackImpl49.c("t", (Object)RusherhackImpl49.c("\u00a2", (long)7028577736194607338L, (long)l), (long)7042125523517832219L, (long)l);
            RusherhackImpl49.c("t", (Object)RusherhackImpl49.c("\u00a2", (long)7039939726004223173L, (long)l), (Object)RusherhackImpl49.c("\u00aa", (Object)RusherhackImpl49.a("g", (int)15720, (long)(0x65004EDFCAC69881L ^ l)), (long)7029905549371688893L, (long)l), (long)7029430214657579432L, (long)l);
            if (RusherhackImpl49.c("\u00aa", (long)7027950470780631489L, (long)l) == false) {
                RusherhackImpl49.c("\u00aa", (Object)new int[3], (long)7027834260448879622L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw RusherhackImpl49.c("\u00aa", (Object)class_1512, (long)7028493162665254776L, (long)l);
        }
    }

    public FieldRegistryImpl invoke29() {
        long l = a ^ 0x38D30C24CB68L;
        return RusherhackImpl49.c("\u00e9", (Object)this, (long)-4490534141395931887L, (long)l);
    }

    public RusherhackImpl10 invoke44() {
        long l = a ^ 0x1B92AB1AD86EL;
        return RusherhackImpl49.c("\u00e9", (Object)this, (long)-3272884778898541428L, (long)l);
    }

    public ThemeManagerImpl invoke130() {
        long l = a ^ 0x5C5D3B213FB9L;
        return RusherhackImpl49.c("\u00e9", (Object)this, (long)3838932759540632674L, (long)l);
    }

    public ConfigManagerImpl invoke69() {
        long l = a ^ 0x603CC689DEDFL;
        return RusherhackImpl49.c("\u00e9", (Object)this, (long)-3161203541352958927L, (long)l);
    }

    public void invoke12() {
        block25: {
            boolean bl;
            long l;
            block27: {
                block26: {
                    CallSite callSite;
                    block21: {
                        CallSite callSite2;
                        block24: {
                            Object object;
                            CallSite callSite3;
                            block23: {
                                block22: {
                                    CallSite callSite4;
                                    Object object2;
                                    block20: {
                                        CallSite callSite5;
                                        l = a ^ 0x3311F884C57EL;
                                        RusherhackImpl49 c_D4316F = object2;
                                        RusherhackImpl49.c("t", (Object)RusherhackImpl49.c("\u00a2", (long)-3493418842333326605L, (long)l), (Object)((String)((Object)"rusherhack ") + (String)((Object)RusherhackImpl49.c("\u00a2", (long)-3493074667522931387L, (long)l)) + (String)((Object)" finished loading.")), (long)-3478031828552206434L, (long)l);
                                        RusherhackImpl49.c("t", (Object)RusherhackImpl49.c("\u00a2", (long)-3477755529480247588L, (long)l), (Object)new EventRusherHack$PostInit(), (long)-3479255773575077144L, (long)l);
                                        callSite3 = RusherhackImpl49.c("\u00e9", (Object)RusherhackImpl49.c("\u00e9", (Object)RusherhackImpl49.c("\u00a2", (long)-3491060599220181697L, (long)l), (long)-3494162180827908138L, (long)l), (long)-3477162106660180741L, (long)l);
                                        callSite = RusherhackImpl49.c("\u00aa", (long)-3493639776185303636L, (long)l);
                                        object2 = (ToggleableModule)((Object)RusherhackImpl49.c("t", (Object)RusherhackImpl49.c("t", (Object)c_D4316F, (long)-3478802606402899954L, (long)l), ClickGUI.class, (long)-3478632124732999619L, (long)l));
                                        callSite4 = callSite5 = RusherhackImpl49.c("t", (Object)RusherhackImpl49.c("t", (Object)RusherhackImpl49.c("t", (Object)c_D4316F, (long)-3480269445201598229L, (long)l), (long)-3481076814980806228L, (long)l), (Object)object2, (long)-3491294652428138018L, (long)l);
                                        try {
                                            try {
                                                if (callSite != null) break block20;
                                                if (!(callSite4 instanceof GLFWKey)) break block21;
                                            }
                                            catch (class_151 class_1512) {
                                                throw RusherhackImpl49.c("\u00aa", (Object)class_1512, (long)-3477842444323114674L, (long)l);
                                            }
                                            callSite4 = callSite5;
                                        }
                                        catch (class_151 class_1513) {
                                            throw RusherhackImpl49.c("\u00aa", (Object)class_1513, (long)-3477842444323114674L, (long)l);
                                        }
                                    }
                                    object2 = (GLFWKey)((Object)callSite4);
                                    try {
                                        try {
                                            object = object2 instanceof KeyboardKey;
                                            if (callSite != null) break block22;
                                            if (!object) break block21;
                                        }
                                        catch (class_151 class_1514) {
                                            throw RusherhackImpl49.c("\u00aa", (Object)class_1514, (long)-3477842444323114674L, (long)l);
                                        }
                                        object = RusherhackImpl49.c("t", (Object)object2, (long)-3492766575614424195L, (long)l);
                                    }
                                    catch (class_151 class_1515) {
                                        throw RusherhackImpl49.c("\u00aa", (Object)class_1515, (long)-3477842444323114674L, (long)l);
                                    }
                                }
                                try {
                                    try {
                                        try {
                                            if (callSite != null) break block23;
                                            if (object != 80) break block21;
                                        }
                                        catch (class_151 class_1516) {
                                            throw RusherhackImpl49.c("\u00aa", (Object)class_1516, (long)-3477842444323114674L, (long)l);
                                        }
                                        callSite2 = callSite3;
                                        if (callSite != null) break block24;
                                    }
                                    catch (class_151 class_1517) {
                                        throw RusherhackImpl49.c("\u00aa", (Object)class_1517, (long)-3477842444323114674L, (long)l);
                                    }
                                    object = RusherhackImpl49.c("t", (Object)callSite2, (Object)RusherhackImpl49.c("t", (Object)object2, (long)-3494110002981145326L, (long)l), (long)-3478567774516503427L, (long)l);
                                }
                                catch (class_151 class_1518) {
                                    throw RusherhackImpl49.c("\u00aa", (Object)class_1518, (long)-3477842444323114674L, (long)l);
                                }
                            }
                            if (!object) break block21;
                            callSite2 = callSite3;
                        }
                        RusherhackImpl49.c("t", (Object)callSite2, (Object)RusherhackImpl49.c("\u00a2", (long)-3476827733634787610L, (long)l), (long)-3477541971846452909L, (long)l);
                    }
                    try {
                        try {
                            RusherhackImpl49.c("e", (Object)RusherhackImpl49.c("\u00e9", (Object)RusherhackImpl49.c("\u00a2", (long)-3491060599220181697L, (long)l), (long)-3494162180827908138L, (long)l), (class_1157)((Object)RusherhackImpl49.c("\u00a2", (long)-3494555613579913259L, (long)l)), (long)-3490906364272082619L, (long)l);
                            if (callSite == null) break block25;
                            if (RusherhackImpl49.c("\u00aa", (long)-3477260204245018633L, (long)l) == false) break block26;
                        }
                        catch (class_151 class_1519) {
                            throw RusherhackImpl49.c("\u00aa", (Object)class_1519, (long)-3477842444323114674L, (long)l);
                        }
                        bl = false;
                        break block27;
                    }
                    catch (class_151 class_15110) {
                        throw RusherhackImpl49.c("\u00aa", (Object)class_15110, (long)-3477842444323114674L, (long)l);
                    }
                }
                bl = true;
            }
            RusherhackImpl49.c("\u00aa", (boolean)bl, (long)-3480402773249683523L, (long)l);
        }
    }

    public static void string60(String[] stringArray) {
        field491 = stringArray;
    }

    public static String[] invoke76() {
        return field491;
    }

    private static Exception a(Exception exception) {
        return exception;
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x447E;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/RusherhackImpl49", exception);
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
            RusherhackImpl49.c[n2] = RusherhackImpl49.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RusherhackImpl49.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/RusherhackImpl49" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xEC5;
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/RusherhackImpl49", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            RusherhackImpl49.f[n2] = n3;
        }
        return f[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = RusherhackImpl49.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/RusherhackImpl49" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = h[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 43;
            case 1 -> 40;
            case 2 -> 37;
            case 3 -> 6;
            case 4 -> 47;
            case 5 -> 42;
            case 6 -> 26;
            case 7 -> 9;
            case 8 -> 12;
            case 9 -> 22;
            case 10 -> 20;
            case 11 -> 8;
            case 12 -> 57;
            case 13 -> 61;
            case 14 -> 38;
            case 15 -> 44;
            case 16 -> 63;
            case 17 -> 36;
            case 18 -> 48;
            case 19 -> 14;
            case 20 -> 23;
            case 21 -> 1;
            case 22 -> 45;
            case 23 -> 2;
            case 24 -> 25;
            case 25 -> 59;
            case 26 -> 35;
            case 27 -> 10;
            case 28 -> 56;
            case 29 -> 27;
            case 30 -> 16;
            case 31 -> 34;
            case 32 -> 32;
            case 33 -> 24;
            case 34 -> 53;
            case 35 -> 7;
            case 36 -> 50;
            case 37 -> 54;
            case 38 -> 3;
            case 39 -> 13;
            case 40 -> 19;
            case 41 -> 58;
            case 42 -> 4;
            case 43 -> 33;
            case 44 -> 60;
            case 45 -> 62;
            case 46 -> 0;
            case 47 -> 39;
            case 48 -> 46;
            case 49 -> 41;
            case 50 -> 49;
            case 51 -> 55;
            case 52 -> 29;
            case 53 -> 15;
            case 54 -> 11;
            case 55 -> 5;
            case 56 -> 28;
            case 57 -> 52;
            case 58 -> 21;
            case 59 -> 17;
            case 60 -> 31;
            case 61 -> 51;
            case 62 -> 30;
            default -> 18;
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
        RusherhackImpl49.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = h;
        h[0] = "\u0010^ZN#\u0011\fDX\u00129\u0005\u001cG\u0013\u0003=\r\u001aBIN\u040e";
        objectArray[1] = Void.TYPE;
        RusherhackImpl49.i[1] = "java/lang/Void";
        objectArray[2] = "\u000eS\tv`|\u0012I\u000b*zh\u0002J@;~`\u0004O\u001av\u03d6";
        objectArray[3] = "\u007fy";
        objectArray[4] = "\u0000\u000e&w\u000e\u0015\u000b\u000178e\u0001\t\n bI\u0016\u0004";
        objectArray[5] = "L0B)x\nP*@ub\u001e@)\u000bdf\u0016F,Q)c\u0012S.\u000b\u021b";
        objectArray[6] = "Uv>/$\u0002Il<s>\u0016Yowb:\u001e_j-/?\u001aJhw\u01f0";
        objectArray[7] = "\u007f1l|z\u0010c+n `\u0004s(%1d\fu-\u007f|\u0131";
        objectArray[8] = "l\u0006I\u001b\\#p\u001cKGF7`\u001f\u0000VB?f\u001aZ\u001bG;s\u0018\u0000\u0161";
        objectArray[9] = "@A^Q\u001ew\\[\\\r\u0004cLX\u0017\u001c\u0000kJ]MQ\u0005o__\u0017\u02d4";
        objectArray[10] = "!2x8dB=(zd~V-+1uyE+nz`sY:nZ`sY:\u0002je";
        objectArray[11] = "+\u0017F`\u0000\u00157\rD<\u001a\u0001'\u000e\u000f-\u001d\u0012!KD8\u0017\u000e0KU7\u0002\u0005j W+\u001c\u0014";
        objectArray[12] = "Bi\"<[@^s `ATNpkqFGH5 dL[Y56fHRH5\u0016fHRH";
        objectArray[13] = "\f%YKfU\u0010?[\u0017|A\u0000<\u0010\u0006xI\u00069JK}M\u0013;\u0010\u009e";
        objectArray[14] = "YW\u001d@uDEM\u001f\u001coPUNT\rhCS\u000b\t\u000bsE_K\u001d@TTBQ\u0013\u0000`";
        objectArray[15] = Boolean.TYPE;
        RusherhackImpl49.i[15] = "java/lang/Boolean";
        objectArray[16] = "R\u0016:\u0005_\u0012N\f8YE\u0006^\u000fsHB\u0015XJ1DJ\u0000T\n:\u0005a\bZ\u00038Y";
        objectArray[17] = "C\u001fB\u0011\u001euH\u0010S^cm[\u0017Z\u0017";
        objectArray[18] = "pR";
        objectArray[19] = "X\u0007M0\u001a]D\u001dOl\u0000IT\u001e\u0004}\u0004AR\u001b^0\tX^[Oh\rFC\u0006\u0004}\u0004AR\u001b^0-^R\u001b^O\u001dACQx{\t[X\u001b";
        objectArray[20] = "m[NOa\u0006qAL\u0013{\u0012aB\u0007\u0002\u007f\u001agG]Oz\u001erE\u0007\u0201";
        objectArray[21] = "_T-8\u000e\u0016CN/d\u0014\u0002SMdu\u0010\nUH>8\u0015\u000e@Jd\u0116";
        objectArray[22] = "'\u0010\u001clZ\u001f$\u001eDk\u001d\u001d(_:l\u0000\u0019";
        objectArray[23] = "EhQSirNg@\u001c\u0014g\\}B_";
        objectArray[24] = Long.TYPE;
        RusherhackImpl49.i[24] = "java/lang/Long";
        objectArray[25] = "L:Vj5QG5G%iX@7Eho\u0013`2Eg\u007f";
        objectArray[26] = "]T\u0013W\"IAN\u0011\u000b8]QMZ\u001a<UWH\u0000W1L[\b\u0001\r9PA\b\u001b\u001b:YQR\u0007W\u0000PS_\u0011\u000b\u0019RBS\u0000";
        objectArray[27] = "Do\u0018~\u001dTA (v_X";
        objectArray[28] = "\u000fz$\u00019o\u0004u5NXa\u000f~1\u0014";
        objectArray[29] = "0FJD;j,\\H\u0018!~<_\u0003\t%v:ZYD\u000e";
        objectArray[30] = "'k8BT\f,d)\r9\f,y=";
        objectArray[31] = ")bto.S\\B\u007f`?\u001c!Zlg6UI";
        objectArray[32] = "\u001emEl(<\u0015bT#E8\u0015~`hw%\u0011bPh";
        objectArray[33] = "Y0\u0002;\u0006TE*\u0000g\u001c@U)Kv\u001bSSl\tz\u0013F_,\u0002;=mY%";
        objectArray[34] = "&kODC\nSKDKRE2EO@V\u001fF";
        objectArray[35] = "EJ]M\u001aUYP_\u0011\u0000AIS\u0014\u0000\u0004IOVNM\u0001MZT\u0014\u03a6";
        objectArray[36] = "Xc\u001dy\u001f\u0012Dy\u001f%\u0005\u0006TzT4\u0001\u000eR\u007f\u000ey\u0004\nG}T\u01a4";
        objectArray[37] = "G\\\u007f%S\u0005G\\hy_\n]\u0017hg_\u001fZf8;\n";
        objectArray[38] = "\u0011qIyZ\u0019\u0011q^%V\u0016\u000b:^;V\u0003\fK\u000ea\u0000E[wQ6D\u0003 '\ra";
        objectArray[39] = "RW\u0011WX\u0002RW\u0006\u000bT\rH\u001c\u0006\u0015T\u0018OmTH\u0000\\";
        objectArray[40] = "RN,\u0000^\u0017NT.\\D\u0003^WeMC\u0010X\u0012)GB\u0006\u0013~\"@H/\\R*II\u0010\u007f]8K";
        objectArray[41] = "\u001e\u000eS5\u001a\u0004\u001a\u0013S$\u0007\u0004Y\u001c\u001c3\u0000\u0018\u0003\u0013\u0011n\u001b\u000f\u001d\u001f\u001e4\u0007C8\u0018\u0017%\u0017\u0019E5\u001f*\u0011\u000e\u00037\u001c0";
        objectArray[42] = "b5Z\u0012|\u0010b5MNp\u001fx~MPp\n\u007f\u000f\u001d\r$";
        objectArray[43] = "+z-y\u001aQ7`/%\u0000E'cd4\u0004M!f>y\tT-&(>\u0006@jc/.Fc\bN\u001d\u001c\r]";
        objectArray[44] = "zso\u00130nzsxO<a`8xQ<tgI*\fd7,";
        objectArray[45] = "8o\u0007\\\"%8o\u0010\u0000.*\"$\u0010\u001e.?%U@C\u007f";
        objectArray[46] = "/$;wH\u0018/$,+D\u00175o,5D\u00022\u001e|o\u0012D";
        objectArray[47] = "e\u001c\u0007\u001ao\u007fy\u0006\u0005Fuki\u0005NWqco\u0000\u0014\u001a\u0444";
        objectArray[48] = "vtcN\u0011$jna\u0012\u000b0zm*\u0003\u000f8|hpN\n<ij*\u02e1";
        objectArray[49] = "WUA\u001d0CKOCA*W[L\bP-D]\t@V#BMUC\u001d\u000bp]FRF0S";
        objectArray[50] = "'_>r\u0003q;E<.\u0019e+Fw?\u001dm-C-r\u0010t!\u0003\u001e0\u001ef)A*";
        objectArray[51] = Integer.TYPE;
        RusherhackImpl49.i[51] = "java/lang/Integer";
        objectArray[52] = "V\u001d\u0007ylWJ\u0007\u0005%vCZ\u0004N4rK\\\u0001\u0014ywOI\u0003N\u01eb";
        objectArray[53] = "V\t\u001bT\u0002iJ\u0013\u0019\b\u0018}Z\u0010R\u0019\u001cu\\\u0015\bT\u0019qI\u0017R\u04da";
        objectArray[54] = "&je\u0010\u007f+:pgLe?*s,]a7,vv\u0010d39t,\u04c6";
        objectArray[55] = "|\u001e\u0000C$,`\u0004\u0002\u001f>8p\u0007I\u000e:0v\u0002\u0013C?4c\u0000I\u01c5";
        objectArray[56] = "=\u000b\u0012\u0011vm!\u0011\u0010Mly1\u0012[\\hq7\u0017\u0001\u0011mu\"\u0015[\u01e7";
        objectArray[57] = "}S#@0maI!\u001c*yqJj\r.qwO0@\u02a6";
        objectArray[58] = "\t6Zv\u0005\u0010\u0015,X*\u001f\u0004\u0005/\u0013;\u001b\f\u0003*Iv\u001e\b\u0016(\u0013\u03f1";
        objectArray[59] = "|3ZPI\n`)X\fS\u001ep*\u0013\u001dW\u0016v/IPZ\u000fzo^\u0011U\u0019z&\u0013=T\u0011u(Z\u000bI\u001eg(R\u0010";
        objectArray[60] = "NW`\u001cT-RMb@N9BN)QJ1DKs\u001cO5QI)@C6E@u\u001c\u024b";
        objectArray[61] = "A\u0013r\u001cSr]\tp@IfM\n;QMnK\u000fa\u001cHj^\r;@DiJ\u0004g\u001c\u018d";
        objectArray[62] = ",wT\u001ce\f0mV@\u007f\u0018 n\u001dQ{\u0010&kG\u001cv\t*+P]y\u001f*b\u001dxd\u0016-F\\\\q\u0010$pASc\u0010,k";
        objectArray[63] = "%%S\u0004F\u0017)-RO\u000f\u001b)'SEOV/%\u0010lH\u0014#9";
        objectArray[64] = "\u0013\f@\u0010wR\u000f\u0016BLmF\u001f\u0015\t]jU\u0019PT[wN\u001d\u0012ND`\t5-BLlF\u0010\u0017]_gK\u0019";
        objectArray[65] = "\u0001\u001bJ\u000e5\t\u001d\u0001HR/\u001d\r\u0002\u0003C+\u0015\u000b\u0007Y\u000e.\u0011\u001e\u0005\u0003\u021f";
        objectArray[66] = "e\"vX\u0018\u0010y8t\u0004\u0002\u0004i;?\u0015\u0006\fo>eX\u000b\u0015c~w\u0013\u000b\u0011\u007f\"tX\u0007\nn%}\u0013D(e4d\u001a\u000f&k$t\u0011\u0005\u0017s";
        objectArray[67] = "6)]\u0006!\u001fC\fXI\u0011\u0017\u0001\u0000\f";
        objectArray[68] = "R/\u0000)\u0016\u0011N5\u0002u\f\u0005^6Id\b\rX3\u0013)\u0276";
        objectArray[69] = "\u0013H\tc%\u0001fh\u0002l4N\u0007f\tg0\u0014s";
        objectArray[70] = "MSd['FQIf\u0007=RAJ-\u00169ZGOw[\u017d";
        objectArray[71] = "\u0018c\u0018e\u0006\u0004\u0004y\u001a9\u001c\u0010\u0014zQ(\u0018\u0018\u0012\u007f\u000be\u001d\u001c\u0007}Q\u056c";
        objectArray[72] = "Sz\u0015ZtWO`\u0017\u0006nC_c\\\u0017jKYf\u0006ZoOLd\\\u0543";
        objectArray[73] = ">/\r\u001e\u0012\u001f5q\u0000n\u0168ea9\u001eS\r\u001f29\u0000\u0001";
        objectArray[74] = "Y\u001fDE\u0004TRAI5\u0168.QE\rX\u0019U\u0011\u001c\rE\u0001";
        objectArray[75] = "z\u0011PJev~XS\u001c\u000f#x\u000fS\ttFr\u0019P\u00116*f_NN\u000f";
        objectArray[76] = "\u00144s|@X\u001fj~\f\u03ca\"\u00197;=EYE;|v";
        objectArray[77] = ")\u0001\u0007Uq\",\u001b\u0007\u0013\u0017aq\u001fJj(g)_\u000b\u000bfen\u001e6\u0014f$d\u0001\u000e\u000ept\u0016";
        objectArray[78] = "-\u0014\u001d.tU(\u000e\u001dh\u0012\u0015o\u001bWzh\u000fx\u001c,si_o\u000b^rqT-qR`/\u001cwIHv\u007fn";
        objectArray[79] = "m<V#c!.>\u001996\u0011/l\u001a\u001e;x8Y\u001c;;k5}\u0017Z.n5{\\&fc1{f$-,&d^>;|T";
        objectArray[80] = "\u0014C\u001c\u0010.n\u0010\n\u001fFD1\u0018M8@!3u[\u000eD}n\u0015\r\u001c[.^";
        objectArray[81] = "\u0018@\u007fM\b\u001a\u0013\u001er=\u045d`\u0010\u0019k\u0000\u001c\u0001P\u0018i\u0005G";
        objectArray[82] = "1\n Y\u000f\baL8\u001d\u007f\u001cP_\"JF\u00000\t0U\u00150:E?\u001eOPlW M\u007f";
        objectArray[83] = "3\u0004ah\u001aO3\u0004({s\u0010$\u0006\u001bu\u0015\u0013\u0013\u0017>u\b\u00033\u000bQo\u0003\rs\u00150o\u0001\u0004tz";
        objectArray[84] = "%IouN\u000e#Xk+\"O(G\u0011+Y\u00058Ac*A\u000ez;s2\u0013I?Ir*\u0018\u000bEE`tPQ}_v$\"";
        objectArray[85] = "G7s;WwLi~K\u012c\r\u0015:hrSuH+o0";
        objectArray[86] = "!?jn;ds!*<E\u04d7\u00186hfx q=x)z^f,*% f|:zW";
        objectArray[87] = "q{r3K&z%\u007fC\u0117\\0a:r\n%1om:";
        objectArray[88] = ";\u001b|8|\u001a{\u001a~='{xIqi\u0016B2G~f-\u0004cN`y\u0016\u0005s\u0019j`.\u001feI\u0018";
        objectArray[89] = "S\u0005\\D\u0017NX[Q4\u00004\u001c\u0012\u0011F\f\f\u0006\u0004A4";
        objectArray[90] = ")*hbP\t79/04z\f\u0000\u001e\tmh\u0004\u0019S2[\u000ey!o,HI+";
        objectArray[91] = "\u0002\u000eOw\u001d7AX\u001ct\u0013VZ\u0001\u0011z\u001b?_\u0006\u0002k1?G\n\u001fa\u00007V\u001cpx\u000bkI\u0002Hb\u001d;;";
        objectArray[92] = "\u0001-4%~R\u0005d7s\u0014\u0006\u0001$*Ru\u0006\r$V%}\u0006\u0003/(`h\u0006\t-V";
        objectArray[93] = "!{\u0012=\u001c\u0010!m\u0012?m\u0192\u0010o\r\"\u000fO|{K<PvnwJ2\bNta\u001a@";
        objectArray[94] = "aBm[Awj\u001c`+\u052c\ri\u0018q\u001aFi-EfVA";
        objectArray[95] = "\\cD}ajW=I\r\u04f6\u0010\u0000~\u000bh}`\u0003i[n\u001f";
        objectArray[96] = "PCX$z\"\f\u0014J&\u001bf_\u0004FGqi[G\u0010''{D\u0014 ~p\"IAK\"abNO 9j$D\u001b\u0018#|t6";
        objectArray[97] = "$!7]\u0005\u0012/\u007f:-\u0012h..8P\u0015\u0015/x%H{S|8:C\u0006R*%\"-";
        objectArray[98] = "}fZC\u001f%v8W3\u0385_rfVK\n%29FK";
        objectArray[99] = "\u0012\u001b9#C)\u0019E4S\u057bS\u001c\u0018xl[h\u0019\u0002x*";
        objectArray[100] = "\u0016v\bg4]\fw\u0006vL\u0003\u00021\u0006{ 1Vq\\&L\u001f\u0013 \tg7\r\u0013\"_\u001c2\u0017R?\u0003$(\u0001\u0002M";
        objectArray[101] = "dWqQ_acVqU\u000b\u0010\u0526=x[_pmL\u007fZ_t9";
        objectArray[102] = "oT\u0018\u0015Q\u000bd\n\u0015ePqg_S\u0005N@a^R\u001bK";
        objectArray[103] = "Zf.S\u0016,Pol\fh<\u0006d0\u0000\u0004\r\ff9\b\u0007FR=g\u0010Wv\u0011?(\n\u0002F\u0002z5\u000bQ*\u0016<+Th";
        objectArray[104] = "Vv5]^$V`5_/\u0399gb*BM{\u000bvl\\\u0012B";
        objectArray[105] = " Go'$\u0017$\u000elqN[&mdb.'/En#/]|EpqN";
        objectArray[106] = "C\u001a/\u001f\u001f,@CiG$\u03e1._aGV9\u0016Ew\u0017$";
        objectArray[107] = "X*E,rMVyB%\u001bJE*\\0L\u001e\u001aw\u0004a\u001b]\u001f)C$ G\u001e'R";
        objectArray[108] = "Z\u000f2{\u0016\"^F1-|\u007fK\u001c+>\u0007\u0012R\u00072 E~FA,\u007f|";
        objectArray[109] = "\u001e5MhpEN5I+\u001dchQ\u001ft\u007f\\C0Ot{\u001f";
        objectArray[110] = "\\D! )G\u0013Db!\u0012LBH|pE\u001b\u001d\u001f##\u0012[_HwgiI_J!";
        objectArray[111] = ",z&S#fzh9\u0000\u0013g=G.\u0012owFc1\bq?*ww\u0016.\u0006";
        objectArray[112] = "c\u0011\u001f'j\u0014hO\u0012W\u00d3nkM\thi\u00045\u0011S3(";
        objectArray[113] = "ZR\u0002H\n\u0010Q\f\u000f8\u022ajPW\u000fF\u000b\u0013\r]OB";
        objectArray[114] = "bFc)\nUi\u0018nY\u0116/#\\+hKV\"R| t";
        objectArray[115] = "cNa@Wch\u0010l0\u03e1\u0019cNa@Wch\u0010l";
        objectArray[116] = "L&\u007f\u0011t\u001cM((YK\u0223<99O$\u0018Ge*\u001e7eMk9\u0018%\u0006\u00074?\u001cK";
        objectArray[117] = "#/\u0000j_>q1@8!\u02e8\u001a'\r>\u00184zq\u001f!K\u0004p=\u0010j\u0011d&/\u000f9!";
        objectArray[118] = "k\u0002OW}f;\u0002K\u0014\u0010_\u001c=q/ c9\u001e@Npc=]";
        objectArray[119] = "\u0003x\u0010\u0015x\t\u0019y\u001e\u0004\u0000W\u0017?\u001e\tleC\u007fGQ\u0000O\u00018\u0013\brLB,\u0011niH\u0018!G\u0002}\u000e\u0006~~";
        objectArray[120] = ";\"*4xkp3)z.\u0001\u0296I*{)sgq0my\u0001";
        objectArray[121] = "Z\u0019(b$\nQG%\u0012\u04cdpR\u00137~<\u001e\n\u0018b~j";
        objectArray[122] = " \u0013>2Uv+M3B\u0125\fo\u0004s0N4u\u0012#B";
        objectArray[123] = "xp\u0007\u0011\u000b\u001a12_\u001e\u0015a\u0416N\u0004\u001eHP85M\\\u0010_&";
        objectArray[124] = "5p\u001b\u0013X\u0000h~\u0016\u0012W9\u03b1N\u0006Z\u0015Kiv\u001cLE9";
        objectArray[125] = " :\u0012nU+'e\boX\u0016|m\u0006|%wkhA{\u0015s\"k\u0017\u0011Dd{3\u0012!@-xexoT+ko@uB{\u0019";
        objectArray[126] = "\u0010ly\u0012\\A\u001b2tb\u03b4;L16\u0007\u0019KOhp_";
        objectArray[127] = "V2T%\u001c\u001d_!^0mFZ3\\Z\u0007WQd\u000b:QEN7;$\u001c\u001aN8\u0003>\nJ<";
        objectArray[128] = "\u0012<w65]\u0019bzF\u05c7'\u001aag</H\u001d:wx0";
        objectArray[129] = "70n^ He..\f^\u0262\u000e9lVc\fg2|\u0019ar";
        objectArray[130] = "\rA56\nk\u0006\u001f8F\u0558\u0011VH*9\u0005+_[ ,";
        objectArray[131] = "B;0_a\n\u001e(aL\u001c\u001eL9\u0013]w\u0015H?2\\R\u0010L!30v\u0001L|oP \u0013S/_Pn\u000f\u001d)eV\u007f\u000bCE";
        objectArray[132] = ":Uoc'71\u000bb\u0013\u02b1MjA}*3}n\b~|";
        objectArray[133] = "rqC!f>y/NQ\u0568Dz-\b)|>$~^m|";
        objectArray[134] = "-\u0016Y}aW(\u001d\t!wg\u047f'\f)b\u0002{\u0017\t\"2^m";
        objectArray[135] = "$\rM<\u0015q-\u001eG)d'#\b_,d!>\u000f\u001bs\u0004w,\u0010HC\u001a:s\u0010G{\u0000,#b";
        objectArray[136] = "L\\xTrM\f\u0005xIj6\u0401`+I|\u000fE\u0000}[c\\";
        objectArray[137] = "2L[F};2[EP\u000f\u00adMZZY6k-\fHFe";
        objectArray[138] = "]%~\u0007PWV{sw\u045c-U{4\u001e@G\u0013?l\u0011^";
        objectArray[139] = "\u0013.\u0000\u000f#b\u0018p\r\u007f\u00a8\u0018O3O\u001a?hL$\u001f\u001c";
        objectArray[140] = "yp:\u0007\u001d`\u007f+;Cm\u02d6\u001eji\b\u0003'#{y\u0004\u0003";
        objectArray[141] = "j\u0015%W%yn\u001b.\u0019Fy{\u001b\u0014E7]q\u000b:(4iw\u001dmT|ds\u001dW";
        objectArray[142] = ",r\u0017z\u0016v%a\u001dog!<g\u001f\u007fg&6pA5\u0007p$o\u0012\u0005\u0019={o\u001d=\u0003++\u001d";
        objectArray[143] = "QC\u0005\u00026\u0006TY\u0005DPE\t]H=oCQ\u001d\t\\!A\u0016\\4\r4_\u0016KU]4[U&JLmO\u000b\u001ePZ==";
        objectArray[144] = "<ipSBZ77}#\u01cb <iy\u0019BJ6`;F";
        objectArray[145] = "elZK2L9;HIS\u001ay+ERS\u001ds<\u001b\u00183Ka#H(j\u001c8.\u001dC6\rx)\u0013(-\u0006>#G\u00107\u0010nQ";
        objectArray[146] = "\\\\IMN\u0007ZILP!\fGTCAv_\u0018\u0004\u001c-[\u0007HYHH]\u0012MD";
        objectArray[147] = "Wrl;\u0001\u000eI7kff\u001cE0}i\u0000\u000bd+bi#\u0016\\.f\u007ff\u0017\u0000.e:\u0003H\\1`\u0004";
        objectArray[148] = "Bu~b\b\u0012\\0y?o\u0004@1M'\b\u0013@7i,o\u0001] ,m\u000fWO?\u007f]\u0005\u001b@t%=S\t_'\u00157\u001f\u0006\u0014}ua\r\u0019GM";
        objectArray[149] = "\u001f_duT\u0007\u0019N`+8F\u0012QS\"SP\u0004V{#\\P\u007fD`+Z\u0004\u0013P&5\u0005=\u0001\\';]\u0005\u001bJwI";
        objectArray[150] = "Oa;;\u0019\fD?6K\u044fvG>\"p\u0001\n\u0006:25\u0000";
        objectArray[151] = "^~1qPh@;6,7~\\:\u00024Pi\\<&?7{A+c~W-S40N]a\\\u007fj.\u000bsC,Z";
        objectArray[152] = "\fo&K$w\ba-\u0005Gd\u0017^9E\nf\u001d{(4:c\u000bp2F9 \u001frT";
        objectArray[153] = ";|^\u0000%<)0XGE)$/CQ\u0012~{s\u001f=9*82NT7y?;";
        objectArray[154] = "\u0003Z\u001b.X\u0014\b\u0004\u0016^\u00f7nSN\tgL^W\u0007\n1";
        objectArray[155] = "zS0G5\u001eq\r=7\u027ad/I?W{\u001d3W:VK\u001a:\b2Rs\u0000,X@";
        objectArray[156] = "1eWC\u0014\u001c:;Z3\u01d1fiyEQS\n}?[\u000e";
        objectArray[157] = "x5UO\"\u0017||V\u0019HHt;~\u001c3@}:K\u001b\u0010Ne'7\u001c8J wWJ*UsG";
        objectArray[158] = "\u0000\rf]|\u001a\u000bSk-\u021c`\f\u000b.\u0015|\\O\u0015kW";
        objectArray[159] = "0\"\u001d\u00104\u0010f0\u0002C\u0004\u001b=4\f@e\u0016!R\u0015DhIb0\u0001K9\u0015Z;\nKfI6/LU9p";
        objectArray[160] = "9G\u001dd\u0001=9E\u0014cn3/Ko<\u0015m?M\u001d=\rf}7\r%_!8E\f=TcB";
        objectArray[161] = "8sV.<S2z\u0014qBB`kB\u0014<H4gJ,&^d\u0015";
        objectArray[162] = "\u0010[jojg\u001b\u0005g\u001f\u03af\u001d\u001cY\u007fb\u007f~G^zf";
        objectArray[163] = "aY3|rYdC3:\u0014\t:Qk9\u0014\u001c/\u0001p&,\u00069Q\u0002";
        objectArray[164] = ";P\u0010~\u001bCp]\n}#\u001c!/\u000f:ZD*T\u001dv\\\u0003";
        objectArray[165] = "\u0015v\u000ev\u0000oHg\t4z\u0197v,\u0003?\ni\f']2zi\u0007 \u0017*Bs\u0011pe";
        objectArray[166] = "&)@\u001e{?(zG\u0017\u00128;)Y\u0002Eoj{\u0000nh34$R\u000bn&19";
        objectArray[167] = "d7l\u000e`r8$=\u001d\u001dg`3E\bxd\u0007#s\f$9gua\u0013w\td7l\u000e`r8$=\u001d\u001d";
        Object[] objectArray2 = objectArray;
        objectArray[168] = "8IGP\u001542@\u0005\u000fk$d@_\u0011\u00173sdY\f\u0005?f/\u0007W['6\u001fDU\u0014=c/\u0007Z\b8j\u0014A\u000b\u0001&u/@\u001bV,l\u0017Z\r\u0006^";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl49.a(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl49.h[n] = clazz = Class.forName(i[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = RusherhackImpl49.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl49.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RusherhackImpl49.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl49.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl49.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl49.a(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl49.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl49.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl49.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl49.b(2009402527388047L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method a(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = RusherhackImpl49.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl49.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RusherhackImpl49.a(l, l2);
        Object object = h[n];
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
                clazz3 = RusherhackImpl49.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl49.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl49.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl49.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl49.b(2009402527388047L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl49.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl49.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl49.b(2009402527388047L, 0L);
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

    private static MethodHandle a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e9' || c == 'e' || c == '\u00a2' || c == '\u00c6') {
                field = RusherhackImpl49.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e9' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'e' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl49.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 't' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00aa' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = RusherhackImpl49.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/RusherhackImpl49" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl49.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RusherhackImpl49.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(RusherhackImpl49.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

