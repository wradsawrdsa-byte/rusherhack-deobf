/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2ObjectMap$Entry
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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.bind.IBindManager;
import org.rusherhack.client.api.bind.key.GLFWConstants;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.bind.key.MouseKey;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.events.client.input.EventKeyboard;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.internal.EventKeybindPress;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.Rusherhack$11;
import org.rusherhack.client.impl.Rusherhack$43;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$146;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class BindManagerBaseImpl
extends BindManagerBase
implements IBindManager {
    private final JsonConfiguration method47;
    private final Rusherhack$146 k;
    private final JsonConfiguration field375;
    private final JsonConfiguration string131;
    private final Rusherhack$43 field116;
    private final Rusherhack$11 field600;
    private static Setting[] field96;
    private static final long b;
    private static final String[] d;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] h;
    private static final Map i;
    private static final Object[] o;
    private static final String[] p;

    @Override
    public IKey createKeyboardKey(int n) {
        int n2 = n;
        BindManagerBaseImpl c_2EDE41 = this;
        return new KeyboardKey(n2);
    }

    private static /* synthetic */ boolean lambda$onKeybindPress$0(EventKeybindPress eventKeybindPress, Object2ObjectMap.Entry object) {
        long l = b ^ 0x79F0DB2D91CL;
        EventKeybindPress eventKeybindPress2 = eventKeybindPress;
        eventKeybindPress = object;
        object = eventKeybindPress2;
        return ((EventKeybindPress)object).doesMatch((IKey)eventKeybindPress.getValue());
    }

    @Subscribe
    private void field105(EventKeybindPress object) {
        long l = b ^ 0x1CDF89BC74ECL;
        BindManagerBaseImpl c_2EDE41 = object2;
        Object object2 = object;
        object = c_2EDE41;
        ((BindManagerBase)object).getBindRegistry().object2ObjectEntrySet().stream().filter(arg_0 -> BindManagerBaseImpl.lambda$onKeybindPress$0((EventKeybindPress)object2, arg_0)).forEach(entry -> {
            l = b ^ 0x2C95D19D7197L;            ((IBindable)entry.getKey()).onKeybindEvent();
        });
    }

    @Subscribe(stage=Stage.ALL)
    private void invoke54(EventKeyboard object) {
        long l;
        block17: {
            CallSite callSite;
            block16: {
                CallSite callSite2;
                block14: {
                    block15: {
                        block13: {
                            block12: {
                                l = b ^ 0x1C7E47D51C77L;
                                callSite2 = BindManagerBaseImpl.e("\u00dc", (long)-4664486056252481869L, (long)l);
                                BindManagerBaseImpl c_2EDE41 = object2;
                                Object object2 = object;
                                object = c_2EDE41;
                                try {
                                    try {
                                        callSite = BindManagerBaseImpl.e("\u00e4", (Object)object2, (long)-4658852007282012361L, (long)l);
                                        if (callSite2 == null) break block12;
                                        if (callSite != 3 >> 1) break block13;
                                    }
                                    catch (class_151 class_1512) {
                                        throw (Throwable)BindManagerBaseImpl.e("\u00dc", (Object)class_1512, (long)-4658595500477514663L, (long)l);
                                    }
                                    callSite = BindManagerBaseImpl.e("\u00e4", (Object)BindManagerBaseImpl.e("\u00e4", (Object)object2, (long)-4663890305098439612L, (long)l), (Object)BindManagerBaseImpl.e("\u00c9", (long)-4658097967525279237L, (long)l), (long)-4658419280625657733L, (long)l);
                                }
                                catch (class_151 class_1513) {
                                    throw (Throwable)BindManagerBaseImpl.e("\u00dc", (Object)class_1513, (long)-4658595500477514663L, (long)l);
                                }
                            }
                            try {
                                if (callSite2 == null) break block14;
                                if (callSite == false) break block15;
                            }
                            catch (class_151 class_1514) {
                                throw (Throwable)BindManagerBaseImpl.e("\u00dc", (Object)class_1514, (long)-4658595500477514663L, (long)l);
                            }
                        }
                        return;
                    }
                    callSite = BindManagerBaseImpl.e("\u00e4", (Object)object2, (long)-4664138612543419149L, (long)l);
                }
                try {
                    try {
                        if (callSite2 == null) break block16;
                        if (callSite != 292) {
                        }
                        break block17;
                    }
                    catch (class_151 class_1515) {
                        throw (Throwable)BindManagerBaseImpl.e("\u00dc", (Object)class_1515, (long)-4658595500477514663L, (long)l);
                    }
                    callSite = BindManagerBaseImpl.e("\u00dc", (Object)BindManagerBaseImpl.e("\u00e4", (Object)BindManagerBaseImpl.e("\u00dc", (long)-4664196692642733961L, (long)l), (long)-4658158748244569939L, (long)l), (int)292, (long)-4658367529087970490L, (long)l);
                }
                catch (class_151 class_1516) {
                    throw (Throwable)BindManagerBaseImpl.e("\u00dc", (Object)class_1516, (long)-4658595500477514663L, (long)l);
                }
            }
            if (callSite != false) {
                return;
            }
        }
        BindManagerBaseImpl.e("\u00c9", (long)-4663944759367158245L, (long)l).post(new EventKeybindPress((EventKeyboard)object2), BindManagerBaseImpl.e("\u00e4", (Object)object2, (long)-4663890305098439612L, (long)l));
    }

    @Override
    public IKey parseKey(String object) {
        long l = b ^ 0x76B2A1053769L;
        BindManagerBaseImpl c_2EDE41 = object2;
        Object object2 = object;
        object = c_2EDE41;
        return GLFWConstants.fromLabel((String)object2);
    }

    @Override
    public IKey createMouseKey(int n) {
        int n2 = n;
        BindManagerBaseImpl c_2EDE41 = this;
        return new MouseKey(n2);
    }

    public BindManagerBaseImpl() {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = b ^ 0x345D294BED03L;
                    Setting[] settingArray = BindManagerBaseImpl.field474();
                    BindManagerBaseImpl c_2EDE41 = this;
                    long unused0 = 0x3F30A3BB0EAE993DL ^ l;
                    BindManagerBaseImpl c_2EDE412 = this;
                    long unused1 = 0x18D4A39A303441D5L ^ l;
                    long unused2 = 0x2CFBACDB5920BB74L ^ l;
                    this.string131 = JsonConfiguration.createConfiguration("binds", "modules");
                    long unused3 = 0x8724D6F58155913L ^ l;
                    c_2EDE412.field375 = JsonConfiguration.createConfiguration("binds", WindowViewHandlerBase.$("macros"));
                    long unused4 = 0x781D7F21C8CE16C7L ^ l;
                    c_2EDE412.method47 = JsonConfiguration.createConfiguration(ItemUtils.$("ehiet"), WindowViewHandlerBase.$("other"));
                    BindManagerBaseImpl c_2EDE413 = this;
                    c_2EDE41.field600 = new Rusherhack$11(this);
                    BindManagerBaseImpl c_2EDE414 = this;
                    c_2EDE413.field116 = new Rusherhack$43(this);
                    BindManagerBaseImpl c_2EDE415 = this;
                    c_2EDE41.k = new Rusherhack$146(this);
                    RusherhackImpl49.invoke132.subscribe(this);
                    Setting[] settingArray2 = settingArray;
                    try {
                        try {
                            BindManagerBaseImpl c_2EDE416 = this;
                            RusherhackImpl49.field381.invoke69().registerConfig(c_2EDE416.string131, (ISerializable<?>)((Object)((Configuration)((Object)c_2EDE416.field600))));
                            BindManagerBaseImpl c_2EDE417 = this;
                            RusherhackImpl49.field381.invoke69().registerConfig(c_2EDE417.field375, (ISerializable<?>)((Object)((Configuration)((Object)c_2EDE417.field116))));
                            BindManagerBaseImpl c_2EDE418 = this;
                            RusherhackImpl49.field381.invoke69().registerConfig(c_2EDE418.method47, (ISerializable<?>)((Object)((Configuration)((Object)c_2EDE418.k))));
                            if (settingArray2 != null) break block4;
                            if (!Setting.string140()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw BindManagerBaseImpl.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw BindManagerBaseImpl.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    @Subscribe
    private void field368(EventMouse$Key object) {
        long l;
        block8: {
            block7: {
                CallSite callSite;
                block6: {
                    l = b ^ 0x59C9C7B9D441L;
                    CallSite callSite2 = BindManagerBaseImpl.e("\u00dc", (long)8606993595253266053L, (long)l);
                    BindManagerBaseImpl c_2EDE41 = object2;
                    Object object2 = object;
                    object = c_2EDE41;
                    try {
                        try {
                            callSite = object2.getAction();
                            if (callSite2 == null) break block6;
                            if (callSite != (3 & 5)) break block7;
                        }
                        catch (class_151 class_1512) {
                            throw (Throwable)BindManagerBaseImpl.e("\u00dc", (Object)class_1512, (long)8606130005717628015L, (long)l);
                        }
                        callSite = BindManagerBaseImpl.e("\u00e4", (Object)BindManagerBaseImpl.e("\u00e4", (Object)object2, (long)8605932908028107128L, (long)l), (Object)BindManagerBaseImpl.e("\u00c9", (long)8605632472060985805L, (long)l), (long)8606306251335716941L, (long)l);
                    }
                    catch (class_151 class_1513) {
                        throw (Throwable)BindManagerBaseImpl.e("\u00dc", (Object)class_1513, (long)8606130005717628015L, (long)l);
                    }
                }
                if (callSite == false) break block8;
            }
            return;
        }
        BindManagerBaseImpl.e("\u00c9", (long)8606400071582154285L, (long)l).post(new EventKeybindPress((EventMouse$Key)object2), object2.getStage());
    }

    public static void invoke39(Setting[] settingArray) {
        field96 = settingArray;
    }

    public static Setting[] field474() {
        return field96;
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4C29;
        if (e[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/BindManagerBaseImpl", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = d[n2].getBytes("ISO-8859-1");
            BindManagerBaseImpl.e[n2] = BindManagerBaseImpl.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BindManagerBaseImpl.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/BindManagerBaseImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x36BD;
        if (h[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = g[n2];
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
                throw new RuntimeException("org/rusherhack/client/impl/BindManagerBaseImpl", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            BindManagerBaseImpl.h[n2] = n3;
        }
        return h[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = BindManagerBaseImpl.b(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/BindManagerBaseImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (p[n3] != null) {
            return n3;
        }
        Object object = o[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 59;
            case 1 -> 23;
            case 2 -> 29;
            case 3 -> 49;
            case 4 -> 62;
            case 5 -> 54;
            case 6 -> 47;
            case 7 -> 25;
            case 8 -> 60;
            case 9 -> 21;
            case 10 -> 32;
            case 11 -> 5;
            case 12 -> 45;
            case 13 -> 37;
            case 14 -> 28;
            case 15 -> 13;
            case 16 -> 34;
            case 17 -> 26;
            case 18 -> 50;
            case 19 -> 3;
            case 20 -> 56;
            case 21 -> 11;
            case 22 -> 63;
            case 23 -> 40;
            case 24 -> 8;
            case 25 -> 48;
            case 26 -> 10;
            case 27 -> 16;
            case 28 -> 46;
            case 29 -> 6;
            case 30 -> 61;
            case 31 -> 15;
            case 32 -> 53;
            case 33 -> 27;
            case 34 -> 42;
            case 35 -> 35;
            case 36 -> 51;
            case 37 -> 44;
            case 38 -> 2;
            case 39 -> 57;
            case 40 -> 20;
            case 41 -> 7;
            case 42 -> 9;
            case 43 -> 43;
            case 44 -> 39;
            case 45 -> 14;
            case 46 -> 18;
            case 47 -> 33;
            case 48 -> 0;
            case 49 -> 12;
            case 50 -> 36;
            case 51 -> 4;
            case 52 -> 24;
            case 53 -> 30;
            case 54 -> 1;
            case 55 -> 31;
            case 56 -> 41;
            case 57 -> 52;
            case 58 -> 19;
            case 59 -> 22;
            case 60 -> 58;
            case 61 -> 17;
            case 62 -> 38;
            default -> 55;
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
        BindManagerBaseImpl.p[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = o;
        o[0] = "\u007f_Z;i\u0002cEXgs\u0016sF\u0013vt\u0005u\u0003Npo\u0003yCZ;H\u0012dYT{|";
        objectArray[1] = Boolean.TYPE;
        BindManagerBaseImpl.p[1] = "java/lang/Boolean";
        objectArray[2] = "\u0019\u00121\u000eD}\u0005\b3R^i\u0015\u000bxCZa\u0013\u000e\"\u000e_e\u0006\fx\u0120";
        objectArray[3] = "`[nU\u00024|Al\t\u0018 lB'\u0018\u001c(jG}U\u00111f\u0007j\u0014\u001e'fN'1\u0003.ajf\u0015\u0016(h\\{\u001a\u0004(`G";
        objectArray[4] = "\u007f\u0007}\u0019\u0005_c\u001d\u007fE\u001fKs\u001e4T\u0018Xu[\u007fA\u0012Dd[_A\u0012Dd7oD";
        objectArray[5] = "Y\f\n\b\u0017fR\u0003\u001bGvhY\b\u001f\u001d";
        objectArray[6] = Void.TYPE;
        BindManagerBaseImpl.p[6] = "java/lang/Void";
        objectArray[7] = "C6U\"k\u0003_,W~q\u0017O/\u001cou\u001fI*F\"x\u0006EjGxp\u001a_j{x|\u001by0[`j";
        objectArray[8] = "WQ\"\"f5\\^3m\u001b-OY:$";
        objectArray[9] = "\u0018R\u0004`M\u001a\u0004H\u0006<W\u000e\u0014KM-S\u0006\u0012N\u0017`^\u001f\u001e\u000e\u0016'\u0011\u0018\u001eN\u0007!HA I\r*P\u0018!I\u00069w\u000e\u0019D\u000f+M-\u0016S\u0006";
        objectArray[10] = "U6+_I\\|\u000f7EK\u0000f\u001b'F\u0000\u0011a\b!\u0003]\u0017z\u000e-CI\\]\u001f0YG\u001ciA";
        objectArray[11] = "\u0006Dt/3\u0019\u001a^vs)\r\n]=b-\u0005\fXg/\u041e";
        objectArray[12] = "v\u0017\u000f\u0013\u0000&j\r\rO\u001a2z\u000eF^\u001e:|\u000b\u001c\u0013\u001b>i\tF\u00c6";
        objectArray[13] = "C\u0013rA\u000f\f_\tp\u001d\u0015\u0018O\n;\f\u0011\u0010I\u000faA\u0014\u0014\\\r;\u0464";
        objectArray[14] = "RITvQdRIC*]kH\u0002C4]~Os\u0011m\r";
        objectArray[15] = "\u001b\u0014\u0003EX\u0017\u0007\u000e\u0001\u0019B\u0003\u0017\rJ\bF\u000b\u0011\b\u0010EC\u000f\u0004\nJ\u0517";
        objectArray[16] = "f#pB(\u007fz9r\u001e2kj:9\u000f6cl?cB3gy=9\u01eb";
        objectArray[17] = "\u00050\u0014<\u0015n\u0019*\u0016`\u000fz\t)]q\u000br\u000f,\u0007<\u0006k\u0003l\u0010}\t}\u0003%]Q\bu\f+\u0014g\u0015z\u001e+\u001c|";
        objectArray[18] = "@j%b3z\\p'>)nLsl/.}J61)3fNt+6$!fK'>(nCq8-#cJ";
        objectArray[19] = "#X#\nl+'E#\u001bq+dJl\fv7>EaQm  In\u000bql\u0005Ng\u001aa6\u0019Iy";
        objectArray[20] = "Z\u0002\u0006y' D\n\u001c6z!B\u0006\u0011u'\u0006D\u0011\u0015yd";
        objectArray[21] = "y9\u0011a!\u0014e#\u0013=;\u0000u X,<\u0013se\u0014&=\u00058\t\u001f!7,w%\u0017(6\u0013T*\u0005*";
        objectArray[22] = "\"w4,md&j4=pdee{*wx?jvwlo!fy-p#\u0004ap<`yyLx3fn?N{)";
        objectArray[23] = ")\u0014@\u0002u87\u001cZM=8-\u0016B\n4#m6Y\r(8.\u0010D";
        objectArray[24] = "\rl\u001de\u0003`\u0013d\u0007*K`\tn\u001fmB{I]\u0019aI|\u0004l\u001fa";
        objectArray[25] = "Z:\u001277\u001a^'\u0012&*\u001a\u001d(]1-\u0006G'Pl6\u0011Y+_6*]|,V':\u0007\u0001\u0001^(<\u0010G\u0003]2}6]:N;";
        objectArray[26] = "\u00063(chl\u001a)*?rx\n*a.uk\fo-$t}G\b\r$t}\b##(";
        objectArray[27] = "&u%\rD\u0007:o'Q^\u0013*ll@Z\u001b,i6\rW\u0002 )'US\u001c=tlJX\u0006,u,BZ\\\fq'MB9,~ JX\u0016\u0019u'PE";
        objectArray[28] = "\u001du5N\f\t\u0001o7\u0012\u0016\u001d\u0011l|\u0003\u0011\u000e\u0017)0\t\u0010\u0018\\l7\u0019P59b+";
        objectArray[29] = "f=iI\u0011\tO\u0004uS\u0013UU\u0010ePXDR\u0003c\u0015\u0005BI\u0005oU\u0011\tn\u0014rO\u001fIZJ";
        objectArray[30] = "\u001b\u0005\u0012k*C\u0007\u001f\u001070W\u0017\u001c[&7D\u0011Y\u00103=X\u0000Y\u0001<(SZ2\u0003 6B";
        objectArray[31] = "]w1UL~Am3\tVjQnx\u0018QyW+3\r[eF+%\u000f_lW+\u0005\u000f_lW";
        objectArray[32] = "I.vs3\rU4t/)\u0019E7?>-\u0011C2es \bOrt+$\u0016R/?>-\u0011C2es(\u0016V)es\u0004\u000eC2e\u0010.\rU95\u0016$\u0001";
        objectArray[33] = Integer.TYPE;
        BindManagerBaseImpl.p[33] = "java/lang/Integer";
        objectArray[34] = "9\u001486b\t%\u000e:jx\u001d5\rq{|\u00153\b+6q\f?H:nu\u0012\"\u0015q{|\u00153\b+6y\u0012&\u0013+6U\n3\b+Su\u00054\t>jt";
        objectArray[35] = "\u0014ri\u0003d\u000b\u0014r~_h\u0004\u000e9~Ah\u0011\tH.\u001b>W";
        objectArray[36] = "V7e)\u0005)V7ru\t&L|rk\t3K\r 7\\q";
        objectArray[37] = "y$d`j\u0015y$s<f\u001acos\"f\u000fd\u001e#\u007f7";
        objectArray[38] = "d4(2FGx.*n\\Sh-a\u007fX[n(;2UBbh-uZV%-*e\u001auG\u0000\u0018_[\\x2.r@A";
        objectArray[39] = "}L \u0015F)tP'Hv\u0490D\u0013~\u001a\u000f6?Dv\u0011M";
        objectArray[40] = "f{a\u000ek5;(>\u0012\u0004'klG\u0013uH=hmDi&x)y\u0012\u0004";
        objectArray[41] = "~<\u0011\u000e\u007f\u0015c5\u0005]\u0006\u0011v#)\u000bz\u001f|9`\u0006o\u0005zo\u0010\t8@*_";
        objectArray[42] = "(=w\t\nb88r\u000esh+:)6\u001al<9LO\rg5l+J\n7<].\u001dHjh`=\u0019IlQ";
        objectArray[43] = "\rTWvf\fMWO7\u0006LK\u0001]-|V\\\u0006&}~^\f\u0006H8?JZk\u001a$`JU\u001a]*x\t6";
        objectArray[44] = "BKkF\u00180\u0018\u0002)Ztb\u007fF)I\u0010\u007f\u0018C.\u0019\u0019NB\u00056LE)G\u0002fEt";
        objectArray[45] = "\u000e\u001etBO-\u001e\u0018}^>+\u000e\u001c^_X(9\r{_E8\u0019\u0011\u0014P[)Y\u001fpBQ~\u001b`";
        objectArray[46] = "@d5eLi\u0011cs(>\"~?s;Z?\u0019:tkS\u000eC|l>\u000fiF{<7>";
        objectArray[47] = "}ey\u0013/\u001a,i$\u001cO\u0017w\u007fQ\u0005$\u0019\u0010j\"\u000b-\u001e*8!\u00035y,gz\u0011,\bkibRO";
        objectArray[48] = "4\u0010\"m\u000e\u001c=\f%0>\u0438\r\u0016~c\\\u0002l\u0007g7^f";
        objectArray[49] = "%B\rv)er\u000e\u00137\u0013\u02af\u0015O\u00022pz*D\u0005qx\u000b";
        objectArray[50] = "7\u0016V&bYjE\t:\rK:\u0001m?iY:}\b.d\u001e:\u0013MopHW";
        objectArray[51] = "xO`p<4x\u00107\u001e\u01e2\u0004q\u0017<ph|\"@\u007f&\u00068*O{}w\u007f$W8\u001e";
        objectArray[52] = "\u0017J JAE\u0017\u0000t\u001d!G\u0002F*AMuV\u0007w\u001f!Z\u001fP&FFZU\u0004q&";
        objectArray[53] = "\u0010=\b\u001c\u001f\u001f\u0019!\u000fA/\u0006)2ZB\u0010\u0003O$JGP";
        objectArray[54] = "@+\u0019Ca\u0006\u0011'DL\u0001\u000bL/\u0000Q{eMq\u0016Fk\u000fK*\rP\u0001\bM.\u0003\\bYAs\f<";
        objectArray[55] = "7k\u000e'\u0018099B.%f=/0#T\t6:\b/\u0015y9mM\u007f%";
        objectArray[56] = "e\u0012\t\u0018e~2^\u0017Y_\u0556U\u0014W\u0016opnTT\u000e.";
        objectArray[57] = "N\rU\u0004\u0019#G\u0011RY)\u040awR\u000b\u000bP<\f\u0005\u0003\u0000\u0012";
        objectArray[58] = "<\u0017_\u001fU\n<H\bq\u056e:5O\u0003\u001f\u0001Bf\u0018@Io";
        objectArray[59] = "Em\u000bJ\"\\K?GC\u001f\nO)-_v\nOU\u0012Z'\u001aS'\u0019H\u007fX\"";
        objectArray[60] = "\u0011?Ji\u0018~Q<R(x=M{GY\u001cyTfA8\u001a{Oa;=\u0001}UqI6\u0013%\u0017\u0000\u0007;\u001e8Iq@5\u0006{*";
        objectArray[61] = "F\u0017D#`3\u001a@\u0019a\f*A3\u0010.f,A\u001c0!a+[pA=j0D\u0001\u00063rs'";
        objectArray[62] = "\u000e-<z\b\u0004\u00071;'8\u027f7+`tZ\u001aV:y X~\u000b*af[\u000fL$y%8";
        objectArray[63] = "^O\u0014\u001fy7LXKAD6NZFF!M_@NP$.\u000eL\u0013_D";
        objectArray[64] = "lr\u0003;qRb O2L\u0004f6790\nl,~4%\u0010jz\u000e;rU:J";
        objectArray[65] = "\u0012.5Jn*\u000f'!\u0019\u0017.\u001a1\u001fX~.\u001aM ]/>\u0006?+Ow|w";
        objectArray[66] = "S\u0018\u0015=I\u0007Z\u0004\u0012`y\u054fjLEc\u0012\u001fZMJ3\u0019";
        objectArray[67] = "}\u007f\u000fG\u0011ke8\u001f\u001dkgx-\u000fh\u0002wt tO\u00040syI\\\u00001u@M\u0013Qeq8\u001eD\u00123\u001f";
        objectArray[68] = "\"Zz\u0005m\u0012+F}X]\u0001\u001bV-\u001d=\u0006!\u0002$\t8hrS8\u00043R&Z,\u0001]";
        objectArray[69] = "%>TM[*74\u0003\u000f$)!9T\u001cXt\f1[\u001aO2\u0006=E\rU\u0015&'9\u001bKq{fC\t\\.%[";
        objectArray[70] = "NBt`ZrEP,\"+mSF%{P\u0000\u0011C%%FnT\u00021s+9\u0014\u0001\"qSjCBt\u001f";
        objectArray[71] = "s``tCDz|g)s\u016eJl r\u001aC)ucd\u001e";
        objectArray[72] = "/\u001fnm\u0012\u007f&\u0003i0\"\u03ba\u0016@0b[`m\u00178i\u0019";
        objectArray[73] = "\u0012eeCC\u0002\u0014/2^\"\r\u0018biFN?L#8\u0011\u001dh\r%yMB\u0019L&5Q\"\u000e\u001ceh\u0011R\u0001K 8!\u001bVOpgYH\u0001\f&\t";
        objectArray[74] = "8\u0000\u0003cPQ8JW40S-\f\th\\azJW?\u000b68K\u0019cPGyHU\u007f0";
        objectArray[75] = "rhvZ|P%`}\u0018\u0019@2`q_t`/kvBvV2ddB~MH0fB}\u001a/5a\u0012t+usyG(Lpt)N\u0019\u0011-caFbF%h##";
        objectArray[76] = "`\u001f\"(>O7S<i\u0004\u03e9P\u0012~6{\u001b>E2(:";
        objectArray[77] = "N\u0016o\u0014B{E\u00047V3Qm4\u000bkWp\u0012\u0010&\u0019\\bJR";
        Object[] objectArray2 = objectArray;
        objectArray[78] = "~#\u0017J\u0006\u007fu$TBw:#\"MR\u000b-4\u0006KO\u0019!!MFRH{<?OJ\u0010<N!\u0015[\u0006/67PM\u000f@r/JT\u001415!R\u0017w";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = BindManagerBaseImpl.i(l, l2);
            object = o[n];
            try {
                if (!(object instanceof String)) break block2;
                BindManagerBaseImpl.o[n] = clazz = Class.forName(p[n]);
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
        Field field = BindManagerBaseImpl.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = BindManagerBaseImpl.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = BindManagerBaseImpl.i(l, l2);
        Object object = o[n];
        if (object instanceof String) {
            String string = p[n];
            int n2 = string.indexOf(8);
            Class clazz = BindManagerBaseImpl.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BindManagerBaseImpl.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BindManagerBaseImpl.e(clazz3, string2, clazz2)) != null) {
                    BindManagerBaseImpl.o[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BindManagerBaseImpl.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BindManagerBaseImpl.o[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BindManagerBaseImpl.j(375996486066709L, 0L);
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
        Method method = BindManagerBaseImpl.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = BindManagerBaseImpl.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = BindManagerBaseImpl.i(l, l2);
        Object object = o[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = p[n];
                int n3 = string2.indexOf(8);
                clazz3 = BindManagerBaseImpl.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BindManagerBaseImpl.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BindManagerBaseImpl.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        BindManagerBaseImpl.o[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BindManagerBaseImpl.j(375996486066709L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BindManagerBaseImpl.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BindManagerBaseImpl.o[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BindManagerBaseImpl.j(375996486066709L, 0L);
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
            if (c == 'c' || c == '\u00c6' || c == '\u00c9' || c == '\u00e0') {
                field = BindManagerBaseImpl.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'c' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c6' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = BindManagerBaseImpl.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = BindManagerBaseImpl.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/BindManagerBaseImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(BindManagerBaseImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BindManagerBaseImpl.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(BindManagerBaseImpl.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T e(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
}

