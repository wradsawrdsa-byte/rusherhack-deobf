/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  it.unimi.dsi.fastutil.objects.Object2IntMap$Entry
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 *  it.unimi.dsi.fastutil.objects.ObjectIterator
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1792;
import net.minecraft.class_1887;
import net.minecraft.class_1914;
import net.minecraft.class_5321;
import org.rusherhack.client.GlobalsImpl14;
import org.rusherhack.client.impl.RusherhackImpl26;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.AutoTrader;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$73
/* [decompilation] original superclass was java.lang.Record */ 
implements JsonSerializable {
    private final int a;
    private final int string94;
    private final Object2IntOpenHashMap<class_5321<class_1887>> field579;
    private final int string30;
    private final class_1792 field205;
    private final class_1792 field21;
    private final class_1792 field164;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long f;
    private static final Object[] g;
    private static final String[] h;

    public Object2IntOpenHashMap<class_5321<class_1887>> field347() {
        long l = b ^ 0x11D0BAB6E379L;
        return this.field579;
    }

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{Rusherhack$73.class, "\u01ea;a;\u00c0;\u0188;\u019e;\u050d;\u0400", "\u01ea", "a", "\u00c0", "\u0188", "\u019e", "\u050d", "\u0400"}, this);
    }

    public class_1792 invoke100() {
        long l = b ^ 0x107E1CC3A78L;
        return this.field205;
    }

    public int string12() {
        long l = b ^ 0x516B65C93E84L;
        return this.string30;
    }

    public JsonElement invoke75() {
        Rusherhack$73 c_6CC4C4;
        block4: {
            CallSite callSite;
            long l = b ^ 0x5F61009BF177L;
            Rusherhack$73 c_6CC4C42 = c_6CC4C43;
            CallSite callSite2 = Rusherhack$73.b("l", (long)-7331614397735852988L, (long)l);
            Rusherhack$73 c_6CC4C43 = new JsonObject();
            long unused0 = 0x509E4A740260C80BL ^ l;
            Rusherhack$73 c_6CC4C44 = c_6CC4C43;
            long unused1 = 0x4BE4B7207EDBA000L ^ l;
            long unused2 = 0x73E1C3273E64B819L ^ l;
            Rusherhack$73 c_6CC4C45 = c_6CC4C43;
            long unused3 = 0x7E6528B3D279DC11L ^ l;
            long unused4 = 0x192A4C00AA9540D2L ^ l;
            Rusherhack$73.b("\u00da", (Object)c_6CC4C43, (Object)Rusherhack$73.b("l", "<enc:1ae2b0d0>", (long)-7329932003095387957L, (long)l), (Object)Rusherhack$73.b("l", (Object)Rusherhack$73.b("\u00da", (Object)Rusherhack$73.b("\u00f3", (long)-7331341594705192005L, (long)l), (Object)Rusherhack$73.b("\u00a2", (Object)c_6CC4C42, (long)-7330602479994802824L, (long)l), (long)-7330336688792560466L, (long)l), (long)-7330436999894092391L, (long)l), (long)-7324277077608646380L, (long)l);
            Rusherhack$73.b("\u00da", (Object)c_6CC4C45, (Object)Rusherhack$73.b("l", "<enc:9b43134>", (long)-7324481190400584492L, (long)l), (Object)Rusherhack$73.b("l", (int)Rusherhack$73.b("\u00a2", (Object)c_6CC4C42, (long)-7331850668915766446L, (long)l), (long)-7323477517123759387L, (long)l), (long)-7324554822231268867L, (long)l);
            Rusherhack$73.b("\u00da", (Object)c_6CC4C45, (Object)Rusherhack$73.b("l", "qHaBlIVBQHnA", (long)-7329932003095387957L, (long)l), (Object)Rusherhack$73.b("l", (Object)Rusherhack$73.b("\u00da", (Object)Rusherhack$73.b("\u00f3", (long)-7331341594705192005L, (long)l), (Object)Rusherhack$73.b("\u00a2", (Object)c_6CC4C42, (long)-7324253814089976435L, (long)l), (long)-7330336688792560466L, (long)l), (long)-7330436999894092391L, (long)l), (long)-7324277077608646380L, (long)l);
            Rusherhack$73.b("\u00da", (Object)c_6CC4C44, (Object)Rusherhack$73.b("l", "{>k4f?\\\\4[>d7E:p\\u000Bz2k>", (long)-7324481190400584492L, (long)l), (Object)Rusherhack$73.b("l", (int)Rusherhack$73.b("\u00a2", (Object)c_6CC4C42, (long)-7322882895951299291L, (long)l), (long)-7323477517123759387L, (long)l), (long)-7324554822231268867L, (long)l);
            Rusherhack$73.b("\u00da", (Object)c_6CC4C44, (Object)Rusherhack$73.b("l", "YmowT", (long)-7329932003095387957L, (long)l), (Object)Rusherhack$73.b("l", (Object)Rusherhack$73.b("\u00da", (Object)Rusherhack$73.b("\u00f3", (long)-7331341594705192005L, (long)l), (Object)Rusherhack$73.b("\u00a2", (Object)c_6CC4C42, (long)-7324780471760736622L, (long)l), (long)-7330336688792560466L, (long)l), (long)-7330436999894092391L, (long)l), (long)-7324277077608646380L, (long)l);
            JsonArray jsonArray = new JsonArray();
            CallSite callSite3 = callSite2;
            CallSite callSite4 = callSite = Rusherhack$73.b("\u00da", (Object)Rusherhack$73.b("\u00da", (Object)Rusherhack$73.b("\u00a2", (Object)c_6CC4C42, (long)-7324656360979704637L, (long)l), (long)-7329719554623386418L, (long)l), (long)-7323190823850495149L, (long)l);
            while (Rusherhack$73.b("\u00da", (Object)callSite4, (long)-7329779053188033704L, (long)l) != false) {
                Object2IntMap.Entry entry = (Object2IntMap.Entry)Rusherhack$73.b("\u00da", (Object)callSite, (long)-7330269111528807851L, (long)l);
                c_6CC4C4 = new JsonObject();
                try {
                    if (callSite3 != false) {
                        JsonObject jsonObject;
                        long unused5 = 0x43A775F8161AB07DL ^ l;
                        Rusherhack$73.b("\u00da", (Object)c_6CC4C4, (Object)Rusherhack$73.b("l", "$E", (long)-7324481190400584492L, (long)l), (Object)Rusherhack$73.b("\u00da", (Object)Rusherhack$73.b("\u00da", (Object)((class_5321)((Object)Rusherhack$73.b("\u00da", (Object)entry, (long)-7324182246304571701L, (long)l))), (long)-7324898783255141451L, (long)l), (long)-7330169060940712695L, (long)l), (long)-7324277077608646380L, (long)l);
                        callSite4 = callSite;
                        JsonObject jsonObject2 = jsonObject;
                        long unused6 = 0x4D0A35E3CD268694L ^ l;
                        Rusherhack$73.b("\u00da", (Object)jsonObject2, (Object)Rusherhack$73.b("l", ";\"!\";", (long)-7329932003095387957L, (long)l), (Object)Rusherhack$73.b("l", (int)Rusherhack$73.b("\u00da", (Object)entry, (long)-7323025271392399104L, (long)l), (long)-7323477517123759387L, (long)l), (long)-7324554822231268867L, (long)l);
                        Rusherhack$73.b("\u00da", (Object)jsonArray, (Object)jsonObject2, (long)-7323505494465142994L, (long)l);
                        continue;
                    }
                    break block4;
                }
                catch (class_151 class_1512) {
                    throw (Throwable)Rusherhack$73.b("l", (Object)class_1512, (long)-7324026314863809793L, (long)l);
                }
            }
            Rusherhack$73 c_6CC4C46 = c_6CC4C43;
            c_6CC4C4 = c_6CC4C46;
            long unused7 = 0x5507CC9042B6AE19L ^ l;
            Rusherhack$73.b("\u00da", (Object)c_6CC4C46, (Object)Rusherhack$73.b("l", "toBuyEnchants", (long)-7324481190400584492L, (long)l), (Object)jsonArray, (long)-7322985574696536165L, (long)l);
        }
        return c_6CC4C4;
    }

    public int field608() {
        long l = b ^ 0x33B1BEDF979CL;
        return this.string94;
    }

    @Override
    public boolean equals(Object object) {
        long l = b ^ 0x1BD5245BC919L;
        Rusherhack$73 c_6CC4C4 = object2;
        Object object2 = object;
        object = c_6CC4C4;
        return ((Rusherhack$73)object).field628(object2, (3 & 4) != 0);
    }

    public int field242() {
        long l = b ^ 0x38AE0B252FDEL;
        return this.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String toString() {
        Object object;
        Object[] objectArray;
        String string;
        long l;
        block8: {
            Object object2;
            block6: {
                StringJoiner stringJoiner;
                block7: {
                    l = b ^ 0x7B76CA087618L;
                    Rusherhack$73 c_6CC4C4 = c_6CC4C42;
                    stringJoiner = new StringJoiner(RusherhackImpl26.field571("{"));
                    Object2IntOpenHashMap<class_5321<class_1887>> object2IntOpenHashMap = c_6CC4C4.field579;
                    ObjectIterator objectIterator = object2IntOpenHashMap.object2IntEntrySet().iterator();
                    int n = RusherhackImpl33.field192();
                    block4: while (true) {
                        int n2 = objectIterator.hasNext();
                        while (n2 != 0) {
                            int n3;
                            Rusherhack$73 c_6CC4C42 = (Object2IntMap.Entry)objectIterator.next();
                            class_5321 class_53212 = (class_5321)c_6CC4C42.getKey();
                            n2 = c_6CC4C42.getIntValue();
                            if (n != 0) continue;
                            if (n2 <= 0) continue block4;
                            stringJoiner.add(Rusherhack$73.b("l", (Object)GlobalsImpl14.string43(class_53212).get(), (int)n3, (long)2102624885630778695L, (long)l).getString());
                            if (n != 0) break block4;
                            continue block4;
                        }
                        break;
                    }
                    try {
                        try {
                            long unused0 = 0x2DFB88FD5F09C0EL ^ l;
                            string = "[%s %s]&[%s %s]->[%s%s]";
                            Object[] objectArray2 = new Object[(int)f];
                            objectArray2[2 & 5] = Rusherhack$73.b("\u00da", (Object)Rusherhack$73.b("\u00a2", (Object)c_6CC4C4, (long)2101865967072864791L, (long)l), (long)2103078560913251551L, (long)l);
                            objectArray2[3 >> 1] = Rusherhack$73.b("\u00a2", (Object)c_6CC4C4, (long)2101865967072864791L, (long)l);
                            objectArray2[2] = Rusherhack$73.b("\u00da", (Object)Rusherhack$73.b("\u00a2", (Object)c_6CC4C4, (long)2104344179978957538L, (long)l), (long)2103078560913251551L, (long)l);
                            objectArray2[3] = Rusherhack$73.b("\u00a2", (Object)c_6CC4C4, (long)2104344179978957538L, (long)l);
                            Object[] objectArray3 = objectArray2;
                            objectArray = objectArray2;
                            int n4 = 4;
                            object2 = Rusherhack$73.b("\u00da", (Object)Rusherhack$73.b("\u00a2", (Object)c_6CC4C4, (long)2104873105261865469L, (long)l), (long)2103078560913251551L, (long)l);
                            if (n != 0) break block6;
                            objectArray3[n4] = object2;
                            objectArray3 = objectArray;
                            objectArray = objectArray;
                            n4 = 5;
                            if (!object2IntOpenHashMap.isEmpty()) break block7;
                        }
                        catch (class_151 class_1512) {
                            throw Rusherhack$73.a(class_1512);
                        }
                        object = "";
                        break block8;
                    }
                    catch (class_151 class_1513) {
                        throw Rusherhack$73.a(class_1513);
                    }
                }
                object2 = String.valueOf(stringJoiner);
            }
            object = " " + (String)object2;
        }
        objectArray3[n4] = object;
        return Rusherhack$73.b("l", string, (Object)objectArray, (long)2104479999743294110L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    public boolean field628(Object var1_1, boolean var2_2) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public class_1792 field494() {
        long l = b ^ 0x60A4F91D0D4EL;
        return this.field21;
    }

    public boolean field204(JsonElement object) {
        Rusherhack$73 c_6CC4C4 = c_6CC4C42;
        Rusherhack$73 c_6CC4C42 = object;
        object = c_6CC4C4;
        return (2 & 5) != 0;
    }

    public class_1792 field536() {
        long l = b ^ 0x311B9960A17L;
        return this.field164;
    }

    public Rusherhack$73(class_1792 class_17922, int n, class_1792 class_17923, int n2, class_1792 class_17924, Object2IntOpenHashMap<class_5321<class_1887>> object2IntOpenHashMap, int n3) {
        Rusherhack$73 c_6CC4C4;
        int n4 = n3;
        Rusherhack$73 c_6CC4C42 = c_6CC4C4 = this;
        Rusherhack$73 c_6CC4C43 = c_6CC4C4;
        Rusherhack$73 c_6CC4C44 = c_6CC4C4;
        c_6CC4C4.field205 = class_17922;
        c_6CC4C44.a = n;
        c_6CC4C44.field21 = class_17923;
        c_6CC4C43.string30 = n2;
        c_6CC4C43.field164 = class_17924;
        c_6CC4C42.field579 = object2IntOpenHashMap;
        c_6CC4C42.string94 = n4;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7249;
        if (d[n2] == null) {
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
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$73", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes("ISO-8859-1");
            Rusherhack$73.d[n2] = Rusherhack$73.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Rusherhack$73.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$73" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (h[n3] != null) {
            return n3;
        }
        Object object = g[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 0;
            case 1 -> 55;
            case 2 -> 58;
            case 3 -> 52;
            case 4 -> 51;
            case 5 -> 31;
            case 6 -> 39;
            case 7 -> 9;
            case 8 -> 14;
            case 9 -> 1;
            case 10 -> 8;
            case 11 -> 40;
            case 12 -> 17;
            case 13 -> 57;
            case 14 -> 6;
            case 15 -> 32;
            case 16 -> 2;
            case 17 -> 4;
            case 18 -> 13;
            case 19 -> 54;
            case 20 -> 29;
            case 21 -> 37;
            case 22 -> 33;
            case 23 -> 62;
            case 24 -> 3;
            case 25 -> 53;
            case 26 -> 30;
            case 27 -> 46;
            case 28 -> 24;
            case 29 -> 44;
            case 30 -> 12;
            case 31 -> 15;
            case 32 -> 22;
            case 33 -> 63;
            case 34 -> 21;
            case 35 -> 48;
            case 36 -> 49;
            case 37 -> 43;
            case 38 -> 5;
            case 39 -> 11;
            case 40 -> 19;
            case 41 -> 41;
            case 42 -> 16;
            case 43 -> 34;
            case 44 -> 38;
            case 45 -> 59;
            case 46 -> 26;
            case 47 -> 7;
            case 48 -> 28;
            case 49 -> 56;
            case 50 -> 27;
            case 51 -> 25;
            case 52 -> 36;
            case 53 -> 10;
            case 54 -> 50;
            case 55 -> 60;
            case 56 -> 42;
            case 57 -> 18;
            case 58 -> 23;
            case 59 -> 47;
            case 60 -> 35;
            case 61 -> 61;
            case 62 -> 45;
            default -> 20;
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
        Rusherhack$73.h[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = g;
        g[0] = "J\u0016\u001e`\u0017tV\f\u001c<\r`F\u000fW-\th@\n\r`\flU\bW\u00af";
        objectArray[1] = "i\u0017s\u0007<'e\u001frLu/y\u0017p\u0007\u0011;e\u0016[E>%o\u0016j";
        objectArray[2] = Boolean.TYPE;
        Rusherhack$73.h[2] = "java/lang/Boolean";
        objectArray[3] = Integer.TYPE;
        Rusherhack$73.h[3] = "java/lang/Integer";
        objectArray[4] = "\u0016\rGq_V\u0016\rP-SY\fFP3SL\u000b7\u0002h\u000b\r";
        objectArray[5] = "H\u001e0\u0016|\u0007H\u001e'Jp\bRU'Tp\u001dU$s\u0001#\\";
        objectArray[6] = "B|HiqaIsY&\u0010oBx]|";
        objectArray[7] = "e)``\u0007He)w<\u000bG\u007fbw\"\u000bRx\u0013&w\\\u0011";
        objectArray[8] = "B<A*00I3PeM(Z4Y,";
        objectArray[9] = "!F\nV\bX*I\u001b\u0019oZ?B\u001bRT";
        objectArray[10] = "\u0006\u0000#[k>\n\b\"\u0010\"6\u0016\u0000 [F\"\n\u0001\u000f\u0007~0\u001c";
        objectArray[11] = Void.TYPE;
        Rusherhack$73.h[11] = "java/lang/Void";
        objectArray[12] = "\rPk$\\d\u0013Xqk;e\u0002C|1\u001dc";
        objectArray[13] = "g\u0015HZI]c\bHKT] \u0007\u0007\\SAz\b\n\u0001HVd\u0004\u0005[T\u001aA\u0003\fJD@<(\b[jU~E NT@K\u000f\u0012]^gk\u0015";
        objectArray[14] = "\u007f!\u0012M_'{<\u0012\\B'83]KE;b<P\u0016^,|0_LB`Y7V]R:_!YJP:y'";
        objectArray[15] = "\u0013@K\rN4\u0017]K\u001cS4TR\u0004\u000bT(\u000e]\tVO?\u0010Q\u0006\fSs5V\u000f\u001dC)H}\u000b\fm<\n\u0010 \u0016T/\u0003";
        objectArray[16] = "O\u000b\u0012\r}/C\u0003\u0013F4'_\u000b\u0011\rP3C\n0Ap%O\u0010";
        objectArray[17] = "xU\u001dE|\u007fdO\u001f\u0019fktLT\bbcrI\u000eEgggKT\u00aa";
        objectArray[18] = "\\\u0019/Y\u0013b\\\u00198\u0005\u001fmFR8\u001b\u001fxA#nDL:";
        objectArray[19] = "'jedG\u001e#weuZ\u001e`x*b]\u0002:w'?F\u0015${(eZY\u0001|!tJ\u0003|W%ef\u0007+p\u0003pZ\u001f\u0003\u007f;";
        objectArray[20] = "t\u0000F%[b\u007f\u000fWj;{s\u0003U6";
        objectArray[21] = "\u0017PB^-7\u000bJ@\u00027#\u001bI\u000b\u00133+\u001dLQ^6/\bN\u000b\u030c";
        objectArray[22] = "*L\u001cMjH6V\u001e\u0011p\\&UU\u0000wO \u0010\u0018\fuP$P\u001fM[R(S\u001a\r|h1W\u0017\u0010";
        objectArray[23] = "\u0011\u0016^\u0016L%\u0011\u0016IJ@*\u000b]IT@?\f,\u001d\u0001\u0013\u007f";
        objectArray[24] = "bZ\u001egltbZ\t;`{x\u0011\t%`n\u007f`[|0";
        objectArray[25] = "8y#\u0015tW8y4IxX\"24WxM%Cf\u0002(\n";
        objectArray[26] = "d\u007f\u001d4Upd\u007f\nhY\u007f~4\nvYjyEX-\u0001 ";
        objectArray[27] = "vb(\u0012>\fvb?N2\u0003l)?P2\u0016kXe\u000fcQ";
        objectArray[28] = "x\u0007\u001dW\u0013\u0014d\u001d\u001f\u000b\t\u0000t\u001eT\u001a\r\br\u001b\u000eW\b\fg\u0019T\u00cc";
        objectArray[29] = "VEe\t\\}HM\u007fF=xHM|\u0006\u0013d";
        objectArray[30] = "`\u001bsa{\u001e|\u0001q=a\nl\u0002:,e\u0002j\u0007`a\u017f";
        objectArray[31] = "Njw)\t~Nj`u\u0005qT!`k\u0005dSP2?\\ ";
        objectArray[32] = "4Le'\u001fK4Lr{\u0013D.\u0007re\u0013Q)v'1J\u0012";
        objectArray[33] = "D\u0015\u000f&tVD\u0015\u0018zxY^^\u0018dxLY/I=/\u000e";
        objectArray[34] = "\u0019\"\u0002Vu/l\u0002\tYd`\r\f\u0002R`:y";
        objectArray[35] = "x\u001a\u0015\u0006\u0001Ef\u0012\u000fI|D`\u0012\r\u0000e_{\u0015\u0006\u0015";
        objectArray[36] = "}1;:&>v>*uK:v\"\u001e>y'r>.>";
        objectArray[37] = "?4=-G\u0018e\"`\u0015\u054c!a20,PE&*?(7\u0018-g (\tC1hg\u0015\u000eQb&c+UMma^";
        objectArray[38] = "\u0006w^e\nqQiQ`iwQwS2.g8)C8\u0000c[jS$X\t\u0006w^e\nqQiQ`i";
        objectArray[39] = "\u000b<GI\u001f_TkLBp\tX=(\u0017@ZY/HG\u0014\u001bKQ\u0018\u0011\u001f^E0A^\u000b\u00004";
        objectArray[40] = "\u0000m\u001e*@aRqE}#w\u0001}<q_\u0018Pk\u0013.D|\u0017s\u001c*#\"\u0001f\u0014}@a\u0011zL\u0017";
        objectArray[41] = "M3wp\t\u001d\u001f/,'j\u000fF9h$\u000b\u0002Z\u001cy<jXK1-*\u000e\u001fS>)MS\u0014\u001e!)s\b\b\u0011f\u0014";
        objectArray[42] = "p)V[k8 /BX\u001b!=yVLg';\u0014\u001d_gz{eS\u001az$A";
        objectArray[43] = "V:t2'{G$ym@c[%kl,Q\u0006c7:@<[>ba#\u007fK\":\u000b";
        objectArray[44] = "\u000f\u000488t'\nY2!\u0006+\b@\u0016&z\u001a\fX*-\u0006~\b[>*e=\u0018Gf@";
        objectArray[45] = "\u001al\u001cB$ \u000br\u0011\u001dC8\u0017s\u0003\u001c/\nJ5_DC<\u0010w\fC;;CuS{";
        objectArray[46] = "\u000e-\u0019+T~T;D\u0013\u01a4GV,\u001dzN$\u0015<\u0001\"";
        objectArray[47] = ";\u0002K\u001f*_:W\u0019UJW=\nzX/\u000f4X\u0003\\tEjfCUpS/\u0006\u0013\u00011AQVE\ntO0\u000f\n\u001e*>";
        objectArray[48] = "D0)4fD\u001e>z;_\u0011J'Bk5\u0010\u001e<&,-\u001f\u001a[";
        objectArray[49] = "/\u0010o9\u0012\u001b(Cmf*\u0006#\u0006w1F4sJ)k\u0015c/\u0005xkU\u000e3\u0016.2*";
        objectArray[50] = "\u0007sJT\b\u0016\u0016mG\u000bo\u000e\nlU\n\u0003<^!\u000fRUk\u0006zM\u0002W\u0013\u0001)O]o";
        objectArray[51] = "5|>\f'\u0007+*i\u001fXS4=d\u00014acp=Yg6e3}\u000f!X33u\\X";
        objectArray[52] = "*\u0005|\"\u0004Ix\u0019'ugK'\u001br\u001f]]!\u0000u|\u001eM=X\u001f";
        objectArray[53] = "xm&vC)\"{{N\u01a5\u0010 }:7\t*ps77";
        objectArray[54] = "pfT\f\u0018Kq3\u0006FxCvn=\f\u001fRwx\u0019\u0007x\u0017\u007f3\u0000H\u0001\u0013$y^v\u0014X i\nM@CtieFGE$s\u0004\u001f\bQz\u0002";
        objectArray[55] = "B\u001b,\u0019\u0019j\u0018\rq!\u056cSL\u001b,\u001c\n*\u001e\u0007wK";
        objectArray[56] = "q^\u000e\u007f<i+HSG\u0444P)_\n.&3jO\u0016v";
        objectArray[57] = "\rk\fNdH]c\u0018\u0012\u0006Uc3\u0003@cG\u001a7X\n=y^kW\u00148\u0000Z0\u001dJ\u0006";
        objectArray[58] = "\u000e87\u0010DO\u000fmeZ$G\b0^\u0010CV\t&z\u001b$\u0013\u0001mcT]\u0017Z'=j\u0019KU98\u0013\u001d\u0010\u001fg\u0006Z\u001bAZ-g\u0003TU\u0004\\";
        objectArray[59] = "^YP\u0011EQ\fE\u000bF&EKHZH](\u000e_]\u0015ALIGR\u0011&\u0011B\nM\u0011\u0018J^\u0005\n,";
        objectArray[60] = "(\u001car/\u0000-Akk]\f/XMg,c~N`3:\u00079Vo7]";
        objectArray[61] = "\u0001E\u0003\u0007Q\u0012[S^?\u00e9+YU\u001fF\u001b\u0011\t[\u0012F";
        objectArray[62] = "\u0013+K\u0012.\u0011I=\u0016*7(\u001e?\u0011\u0015?\u0015\u0014{B\u001a^G\t~\u0017KcMM-\u0018*";
        objectArray[63] = "8IHi\u001as<\u0012\u00027$dbV\u001ceX\n8IHi\u001as<\u0012\u00027$m5@Hw]1hGD\f\u0019o4IGu\u001d4~\u0017y";
        objectArray[64] = ")\u0012U56=s\u0004\b\r\u01a4\u0004q\u0002It|>!\fDt";
        objectArray[65] = "`\t^FJ\u000flE\u000bQ%\u0018h\u00054C_\u0016c\u0016o\u0002@F`G\u0016\u0006\u001b\f>y";
        objectArray[66] = "\u000b\nH\n{\u000bQ\u001c\u00152\u03ba2PV\u0011_uR\u0000\u0002PM\u000b";
        objectArray[67] = "n'\u0001\u007ftC<;Z(\u0017[y\u0006\u0007:kK\u0002r\u0012}i\u0007<)\u000er.:";
        objectArray[68] = "-6\r8\u0012\u001ex?H:w\u0001{;\u0012a\u001b3/\u007fH<Nd*-\u001c?\u0010\u0000m5\u0013;wXd>\u001b\u007f\u0019\u000ed6H\u0006";
        objectArray[69] = "zl>qm8~7t/S?.mry\u0014/G5ezj&#r}unAzl>qm8~7t/S";
        objectArray[70] = "jr\fG1\u001b{l\u0001\u0018V\u0003gm\u0013\u0019:1:+NFV\u0007`i\u001cF.\u00003kC~";
        objectArray[71] = "v>>\u00008 |!i\u0015I<+5syu0(|h\u001d2('x\u000f";
        objectArray[72] = "F<r/8iL\"3-^\u0182+vd&78H5t:oR";
        objectArray[73] = "d\u000f\u00161 62\u000f\u001ebY$?&\u0013\"8>7}R=h=f\u0004Vf\"cX";
        objectArray[74] = "\u001a\u000bZ<,VMB\u0010)L\u0490q\rM\u007f)X\b\t\u00165wfLU\u0019+r\u001fH\u000eSuL";
        objectArray[75] = "Fx)k1`A++4\t}Jn1ceO\u001c+l;5\u0018\u001dn.}3\"M`#}\t!W-/97zK\"h\u0004";
        objectArray[76] = "f\r\u0018\u0000\u0013\u0016l\u0012O\u0015b\f?\ro\u0014\u0012\u0010VOYF\u001cQh\u0014EI[l";
        objectArray[77] = "8g0fPz?429hg4q(n\u0004Uf<t6h84j!c\u000b{$vy\t";
        objectArray[78] = "{]a\u0004F\u001b\"\u0004pR'\u0545\u0019X}Z\u001a\u0004tDn\fC{uUa\bD\u0002'I:_'";
        objectArray[79] = "{Ix\u0002b\u0007)U#U\u0001\u0019}GvT}DVCgrg\u0002mT@R}~&\u0018aAq\u0006v\u001euB\u0001";
        objectArray[80] = "6\u0011WW\u0013il\u0007\no\u0182PmM\u000e\u0002\u001d0=\u0019O\u0010ci$BJR]28M\ro";
        objectArray[81] = "bN)gX58Xt_A\f:O-6Boy_1n";
        objectArray[82] = "&6LK?V,(\rIY\u04a0K|ZB0\u0007(?J^hm";
        objectArray[83] = "\u0019yIiXyIwDib&NyVw\u000e\u0014\u001c5\t.b~F4S.\u001bz\u001d~\r\u0010";
        objectArray[84] = "O'o\u0001%uS1{PG\u01fa,;(\u0004-0\u001d%~S>OO<~]~u\u00152-RG";
        objectArray[85] = "Q*>kUf\r!8m*3X4!5F\u0001\u0005q~c*3Kr'/N/V7{R\u0010;R!+1S+NyA7ZgL'9;\u00162[H";
        objectArray[86] = "8BxYLP.RgUp\u00026AqG'Pn\u0015*\u001bpW&S+N\n\u0002/\u0016)";
        Object[] objectArray2 = objectArray;
        objectArray[87] = "b\u001a)\\\u000b|t\u0018fAsji\tWF\u0010>b\u001a<A\u0001mne0A\ra}\u001a&CB|\u0005";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$73.a(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$73.g[n] = clazz = Class.forName(h[n]);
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
        Field field = Rusherhack$73.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$73.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$73.a(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = h[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$73.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$73.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$73.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$73.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$73.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$73.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$73.b(438451162711997L, 0L);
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
        Method method = Rusherhack$73.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$73.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$73.a(l, l2);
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
                String string2 = h[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$73.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$73.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$73.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$73.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$73.b(438451162711997L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$73.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$73.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$73.b(438451162711997L, 0L);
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
            if (c == '\u00a2' || c == '\u00a3' || c == '\u00f3' || c == '\u00ee') {
                field = Rusherhack$73.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a2' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a3' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$73.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00da' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'l' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$73.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$73" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$73.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$73.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

