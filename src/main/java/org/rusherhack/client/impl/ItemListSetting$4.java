/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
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
import net.minecraft.class_1792;
import org.rusherhack.client.api.setting.ItemListSetting;
import org.rusherhack.client.api.utils.registry.ItemRegistry;
import org.rusherhack.client.impl.AbstractCommand$4;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Search;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.local.LocalAccess;

public final class ItemListSetting$4
extends ItemListSetting {
    private final HashMap<class_1792, Integer> field101;
    public final /* synthetic */ Search k;
    private static final long b;
    private static final String[] o;
    private static final String[] p;
    private static final Map q;
    private static final Object[] x;
    private static final String[] y;

    @Override
    public JsonElement serializeElement(class_1792 class_17922) {
        long l = b ^ 0x6308D6B1776FL;
        ItemListSetting$4 c_FBA8B8 = c_FBA8B82;
        JsonElement jsonElement = super.serializeElement(class_17922);
        ItemListSetting$4 c_FBA8B82 = new JsonObject();
        long unused0 = 0x436D9A9BF61F2E1BL ^ l;
        ItemListSetting$4 c_FBA8B83 = c_FBA8B82;
        long unused1 = 0x40257238FC0D5F36L ^ l;
        ItemListSetting$4.h("t", (Object)c_FBA8B83, (Object)ItemListSetting$4.h("\u00f4", "uRyK", (long)-4765171613352094187L, (long)l), (Object)jsonElement, (long)-4769079996727334494L, (long)l);
        ItemListSetting$4.h("t", (Object)c_FBA8B83, (Object)ItemListSetting$4.h("\u00f4", ", # =", (long)-4769013314877773379L, (long)l), (Object)ItemListSetting$4.h("\u00f4", (int)ItemListSetting$4.h("t", (Object)c_FBA8B8, (Object)class_17922, (long)-4765041248818876639L, (long)l), (long)-4768394796358551788L, (long)l), (long)-4768798553347013985L, (long)l);
        return c_FBA8B83;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public class_1792 deserializeElement(JsonElement object) {
        Object object2;
        Object object3;
        String string;
        long l;
        block14: {
            l = b ^ 0x7315091AC9DFL;
            string = Search.field608();
            ItemListSetting$4 c_FBA8B8 = object3;
            object3 = object;
            object = c_FBA8B8;
            try {
                try {
                    object2 = object3;
                    if (string == null) break block14;
                    if (!(object2 instanceof JsonObject)) return null;
                }
                catch (class_151 class_1512) {
                    throw ItemListSetting$4.d(class_1512);
                }
                object2 = object3;
            }
            catch (class_151 class_1513) {
                throw ItemListSetting$4.d(class_1513);
            }
        }
        JsonObject jsonObject = (JsonObject)object2;
        try {
            long unused0 = 0x389A6681474DB432L ^ l;
            if (!jsonObject.has("uRyK")) {
                return null;
            }
        }
        catch (class_151 class_1514) {
            throw ItemListSetting$4.d(class_1514);
        }
        long unused1 = 0x61FEFFF41DEF578CL ^ l;
        object3 = super.deserializeElement(jsonObject.get("&;*\""));
        try {
            if (object3 == null) {
                return null;
            }
        }
        catch (class_151 class_1515) {
            throw ItemListSetting$4.d(class_1515);
        }
        try {
            Object object4;
            try {
                object4 = jsonObject;
                if (string == null) return object3;
                long unused2 = 0x466AA40ECE1F4E8EL ^ l;
                if (!object4.has("EsJsT")) return object3;
            }
            catch (class_151 class_1516) {
                throw ItemListSetting$4.d(class_1516);
            }
            long unused3 = 0x6A734416B9C8DD42L ^ l;
            object4 = ((ItemListSetting$4)object).field101.put((class_1792)object3, jsonObject.get(StringCapture.$(", # =")).getAsInt());
            return object3;
        }
        catch (class_151 class_1517) {
            throw ItemListSetting$4.d(class_1517);
        }
    }

    public boolean invoke43(class_1792 object) {
        ItemListSetting$4 c_FBA8B8 = object2;
        Object object2 = object;
        object = c_FBA8B8;
        return super.add(object2);
    }

    @Override
    public AbstractCommand createAddCommand(AbstractCommand iHideable) {
        long l = b ^ 0x586922287E54L;
        ItemListSetting$4 c_FBA8B8 = iFeature;
        IFeature iFeature = iHideable;
        iHideable = c_FBA8B8;
        long unused0 = 0x2C9ABE1BE88E610AL ^ l;
        long unused1 = 0x2271240BE9F0B82EL ^ l;
        return new AbstractCommand$4((ItemListSetting$4)iHideable, (AbstractCommand)iFeature, "GxB", StringCapture.$("Adds an item to the list"));
    }

    @Override
    public String[] getElementAttributes(class_1792 object) {
        long l = b ^ 0x1443B0C40BD7L;
        ItemListSetting$4 c_FBA8B8 = object2;
        Object object2 = object;
        object = c_FBA8B8;
        try {
            if (object2 == null) {
                String[] stringArray = new String[2];
                long unused0 = 0x2447A982C7B7ADFCL ^ l;
                stringArray[3 ^ 3] = "URyK";
                long unused1 = 0x277BF66DB57DBA74L ^ l;
                stringArray[2 ^ 3] = "Color";
                return stringArray;
            }
        }
        catch (class_151 class_1512) {
            throw ItemListSetting$4.d(class_1512);
        }
        int n = ((ItemListSetting$4)object).field98((class_1792)object2);
        String[] stringArray = new String[2];
        stringArray[3 >> 2] = ((ItemListSetting)object).getElementDisplayName((class_1792)object2);
        stringArray[3 >> 1] = Integer.toHexString(n);
        return stringArray;
    }

    public ItemListSetting$4(Search module_1796C2, String string, String object) {
        long l = b ^ 0x7CA2EEF610BDL;
        ItemListSetting$4 c_FBA8B8 = object2;
        Object object2 = object;
        object = c_FBA8B8;
        ((ItemListSetting$4)object).k = module_1796C2;
        long unused0 = 0x7581F17796E9AB4FL ^ l;
        Object object3 = object;
        ((ItemListSetting$4)object3).field101 = new HashMap();
    }

    @Override
    public void reset(boolean bl) {
        ItemListSetting$4 c_FBA8B8;
        long l = b ^ 0xCE7B738E270L;
        boolean bl2 = bl;
        ItemListSetting$4 c_FBA8B82 = c_FBA8B8 = this;
        super.reset(bl2);
        c_FBA8B82.field101.clear();
    }

    public int field98(class_1792 object) {
        long l = b ^ 0x2C64F2A998B8L;
        ItemListSetting$4 c_FBA8B8 = object2;
        Object object2 = object;
        object = c_FBA8B8;
        return ((ItemListSetting$4)object).field101.getOrDefault(object2, ((ItemListSetting$4)object).k.field569.getValueRGB());
    }

    @Override
    public void clear() {
        long l = b ^ 0x6943FE58FBBEL;
        ItemListSetting$4 c_FBA8B8 = this;
        c_FBA8B8.field101.clear();
        super.clear();
    }

    public void field287(class_1792 object, int n) {
        block6: {
            long l = b ^ 0x41386076600DL;
            String string = Search.field608();
            ItemListSetting$4 c_FBA8B8 = object2;
            Object object2 = object;
            object = c_FBA8B8;
            try {
                Object object3;
                try {
                    object3 = object;
                    if (string != null) {
                        if (((ItemListSetting$4)object3).invoke43((class_1792)object2)) {
                        }
                    }
                    break block6;
                }
                catch (class_151 class_1512) {
                    throw ItemListSetting$4.d(class_1512);
                }
                object3 = ((ItemListSetting$4)object).field101.put((class_1792)object2, n);
            }
            catch (class_151 class_1513) {
                throw ItemListSetting$4.d(class_1513);
            }
        }
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 d(class_151 class_1512) {
        return class_1512;
    }

    private static String d(byte[] byArray) {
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x71D1;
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
                throw new RuntimeException("org/rusherhack/client/impl/ItemListSetting$4", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = o[n2].getBytes("ISO-8859-1");
            ItemListSetting$4.p[n2] = ItemListSetting$4.d(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return p[n2];
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ItemListSetting$4.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ItemListSetting$4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (y[n3] != null) {
            return n3;
        }
        Object object = x[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 9;
            case 1 -> 11;
            case 2 -> 21;
            case 3 -> 44;
            case 4 -> 60;
            case 5 -> 48;
            case 6 -> 16;
            case 7 -> 10;
            case 8 -> 12;
            case 9 -> 35;
            case 10 -> 54;
            case 11 -> 58;
            case 12 -> 22;
            case 13 -> 37;
            case 14 -> 13;
            case 15 -> 41;
            case 16 -> 26;
            case 17 -> 18;
            case 18 -> 32;
            case 19 -> 31;
            case 20 -> 62;
            case 21 -> 20;
            case 22 -> 39;
            case 23 -> 14;
            case 24 -> 38;
            case 25 -> 34;
            case 26 -> 43;
            case 27 -> 52;
            case 28 -> 3;
            case 29 -> 1;
            case 30 -> 36;
            case 31 -> 40;
            case 32 -> 55;
            case 33 -> 28;
            case 34 -> 33;
            case 35 -> 23;
            case 36 -> 59;
            case 37 -> 42;
            case 38 -> 27;
            case 39 -> 51;
            case 40 -> 17;
            case 41 -> 30;
            case 42 -> 56;
            case 43 -> 49;
            case 44 -> 2;
            case 45 -> 8;
            case 46 -> 4;
            case 47 -> 57;
            case 48 -> 0;
            case 49 -> 47;
            case 50 -> 50;
            case 51 -> 46;
            case 52 -> 6;
            case 53 -> 19;
            case 54 -> 29;
            case 55 -> 45;
            case 56 -> 15;
            case 57 -> 25;
            case 58 -> 5;
            case 59 -> 53;
            case 60 -> 63;
            case 61 -> 61;
            case 62 -> 24;
            default -> 7;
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
        ItemListSetting$4.y[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = x;
        x[0] = ";^i[xT%Vs\u0014\u001e@\"WR[&";
        objectArray[1] = "uw\u0019\u0000?\u0016~x\bO^\u0018us\f\u0015";
        objectArray[2] = "@&s2B\u0017K)b}%\u0015^\"b6\u001e";
        objectArray[3] = Integer.TYPE;
        ItemListSetting$4.y[3] = "java/lang/Integer";
        objectArray[4] = "\bZh[:\b\u0014@j\u0007 \u001c\u0004C!\u0016$\u0014\u0002F{[)\r\u000e\u0006|\u0010<\t\u000eFh[\u000b\u0012\u000bG}&-\t\u0013Aa\u0012";
        objectArray[5] = "$8!4g^8\"#h}J(!hyyB.$24|F;&h\u036a";
        objectArray[6] = "\u0012'Oo\u0001\u001c\u000e=M3\u001b\b\u001e>\u0006\"\u001f\u0000\u0018;\\o\u001a\u0004\r9\u0006\u02e6";
        objectArray[7] = "\u0006v?1|c\n~>z5k\u0016v<1Q\u007f\nw\u0017s~a\u0000w&";
        objectArray[8] = "\u0001{Wg*-\u0001{@;&\"\u001b0@%&7\u001cA\u0012~~v";
        objectArray[9] = "G4/*V7G48vZ8]\u007f8hZ-Z\u000ej1\n";
        objectArray[10] = Boolean.TYPE;
        ItemListSetting$4.y[10] = "java/lang/Boolean";
        objectArray[11] = "v\nPiO\u0013}\u0005A&2\u000bn\u0002Ho";
        objectArray[12] = "(}A*VG4gCvLS$d\bgK@\"!SpM^4!kePZ\u0012{OhW";
        objectArray[13] = "\u0004W\u0005~F\u0005\u0018M\u0007\"\\\u0011\bNL3[\u0002\u000e\u000b\u0001?Y\u001d\nK\u0006~U\u0002\fP\u000f5Z\u0004Ev\u0016\"]\u001e\ff\u0003 @\u0005\u0019@";
        objectArray[14] = Void.TYPE;
        ItemListSetting$4.y[14] = "java/lang/Void";
        objectArray[15] = "}\r9<\u0005xq\u00058wLpm\r:<(dq\f\u001bp\br}\u0016";
        objectArray[16] = "w\bw\u0018%\"|\u0007fWE;p\u000bd\u000b";
        objectArray[17] = "t\u0015}v(;h\u000f\u007f*2/x\f4;6'~\tnv;>rIi=.:r\t}v\u0013:~\nV1):H\u0002n,3 |";
        objectArray[18] = "L\u0002n\b\u0019)9\"e\u0007\bfD:v\u0000\u0001/,";
        objectArray[19] = "Wh\u007fX*o\u0003;,>%p\u0015\u0010gr's\u0000*yBJf\u0014om^7mV:\u001dE7%\u00197`Nupi,`\u0006:}\u0014'\"SJ";
        objectArray[20] = "\\J&\u0010x\t\u000e\bb\r\u0004O\fU \fC_e\u000bm\u0005aK\u001fH-\u001db1\\J&\u0010x\t\u000e\bb\r\u0004";
        objectArray[21] = "J+Z\u0000\u0000`\u001a6YS|\u0208vwTQ\u001d~\u001dwA\u001bE\u0018I/\\Q\u0000}\u0019&Q\u0012|";
        objectArray[22] = "\u0001 \u0002(\u0019\u0010\u000eh\fsdN\u0006,!&\tD\u00066\u0010\u000e\u0005Z\u00134\u00053\"H\u000e=l\u007f\u0000\u0019\n6\u0007\u007f\u0015SRP\\{^\u0018\t\"\n#\u0001^k";
        objectArray[23] = "e\u0015Z\t)\u0013>\u001f^\u0017R\u00043\u0002<\f6\u00163$-/RQn\u001a\u0007\u001f(\u0012.\u0002\u0004e";
        objectArray[24] = "\u0006\u0010\u0004\u0005t\fRCWc\u007f\u001aUF\u001cc}O^Q\f^-\u001cHRf";
        objectArray[25] = "j-3\u007fv.8owb\nw5*\u0016gnk>Vr>ns),1~vpS";
        objectArray[26] = "tzRcZNceWmeXqu/l\\\u000b${]:\u0004Tb\u0019\u0012>\u000f\no&\u0016`\u001d_\u001dp\u001e:\u001b[  M,\u00181";
        objectArray[27] = "\u0017\r\u007fjDLG\u0010|98OF\u0016tj\\UY\u0001XgUQF\ni\u0003\u0005P\u0013\rsh\u0005EYU\u0015>Z^\u0010\u001e*:\u0004LEl";
        objectArray[28] = ";W&aJdo\u001a'4z\u04e8\u0000\u001c7i\u0016axG=m\b";
        objectArray[29] = "\u001fq\u0016?p{Oq\u00111\u0001h.|\u0015a8&\\*M>~D\u001eu\u0016bc6H-I$\u0001";
        objectArray[30] = "U|W\u0001tyBcR\u000fKoPsrD,~QeVOK6\u0005%\u0013\\9`]zU>!8A#ZDzkS$*Wz`Bu\u0017\u0007)vA\u001f";
        objectArray[31] = "^SS\u000eO\u001a\u000eNP]3\u000eb\fZ\\\n\u0006\u001cNS\u0015\\b\\Q\u0002^W\u001c\u001eXK\b3";
        objectArray[32] = "+Z[L\u001b\u0014{GX\u001fg\u0003zG|A\n\tz]Ml\u001b\u0010mZ[X\u001b\u0001l;\fA_\rqP\fT\u0015U\u0017W\b@\u0016\u0017.V^J\bl";
        objectArray[33] = "?C;\u0019{8;\u001d)L\tho]\u0018YHa~!k\u0012mbx[(Rua\u0002";
        objectArray[34] = "|]_#4-(\u0010^v\u0004\u051cG\u001d\u001c)=15KDv{S";
        objectArray[35] = "pqfFcc\u007f\u007f*M\u0012\"@0a\u0015+l2f9Jm\u000ep9b\u0016p|&a=P\u0012";
        objectArray[36] = "\u0005\u0003d 9\u007f\u0012\u001ca.\u0006o\u0001\u001c\u0019/?:U\u0002kyge\u0013`$}l;\u001e_ #~nl";
        objectArray[37] = "7J\u0019K\u00053gW\u001a\u0018y\u017f\u000b\u0016\u0017\u001a\u0018-`\u0016\u0002P@K1\u001b\u0017G\u00031r[\u000fDy";
        objectArray[38] = "`-V\u007fk\u00072o\u0012b\u0017C>\u0016@~LC#7Ka\u0017\u0005i2HtmF)*K\u000e'\u0006coO|q^<)-";
        objectArray[39] = "t[\u0018L{`$F\u001b\u001f\u0007t%A\u001f_fq,[\u0000HJ|%_\u001fC{\u0018uX\u0018\u001eu'q\u0006\nK\u0007%,\u0002\u0013Cl%9HK%";
        objectArray[40] = "\u0017 2\u0017;(\u0000?7\u0019\u00047\u00178O\u0018=mG!=Ne2\u0001CpMho\u0002& De,~";
        objectArray[41] = "^\u001fQfaH\u000e\u0002R5\u001d\u0179b@\u0004m{P\u0010\u0014W>";
        objectArray[42] = "s`.5$'#}-fX<O:4&ho1ny'=";
        Object[] objectArray2 = objectArray;
        objectArray[43] = ",I}\u001c?\nx\u001a.z'\u0005nvd\u0007g\br\u000boE2xi\u000b'\n?\u0005bIrz$\u0005*\u0006\u007f\u0007/G\u007fv";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ItemListSetting$4.m(l, l2);
            object = x[n];
            try {
                if (!(object instanceof String)) break block2;
                ItemListSetting$4.x[n] = clazz = Class.forName(y[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field g(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field h(Class clazz, String string, Class clazz2) {
        Field field = ItemListSetting$4.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ItemListSetting$4.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = ItemListSetting$4.m(l, l2);
        Object object = x[n];
        if (object instanceof String) {
            String string = y[n];
            int n2 = string.indexOf(8);
            Class clazz = ItemListSetting$4.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ItemListSetting$4.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ItemListSetting$4.g(clazz3, string2, clazz2)) != null) {
                    ItemListSetting$4.x[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ItemListSetting$4.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ItemListSetting$4.x[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ItemListSetting$4.n(81344027711642L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method g(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method h(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ItemListSetting$4.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ItemListSetting$4.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = ItemListSetting$4.m(l, l2);
        Object object = x[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = y[n];
                int n3 = string2.indexOf(8);
                clazz3 = ItemListSetting$4.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ItemListSetting$4.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ItemListSetting$4.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        ItemListSetting$4.x[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ItemListSetting$4.n(81344027711642L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ItemListSetting$4.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ItemListSetting$4.x[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ItemListSetting$4.n(81344027711642L, 0L);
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

    private static MethodHandle d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a3' || c == '\u00c9' || c == 'H' || c == '\u00ea') {
                field = ItemListSetting$4.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a3' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c9' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'H' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ItemListSetting$4.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 't' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ItemListSetting$4.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite h(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ItemListSetting$4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ItemListSetting$4.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ItemListSetting$4.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T h(Object... args) {
        return null;
    }
    private static <T> T has(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T d(Object... args) { return null; }
}

