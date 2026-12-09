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
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.impl.RusherhackImpl32;
import org.rusherhack.client.impl.RusherhackImpl35;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class RusherhackImpl17
extends RusherhackImpl35 {
    private final Setting<?> invoke29;
    private final String field132;
    private static final long b = RusherhackImpl47.a(-3295971332647793613L, 8223111901218494691L, MethodHandles.lookup().lookupClass()).a(233641016122268L);
    private static final String[] d;
    private static final String[] e;
    private static final Map f;
    private static final Object[] i;
    private static final String[] j;

    public Setting<?> field200() {
        long l = b ^ 0x43A643200B92L;
        return this.invoke29;
    }

    @Override
    public Runnable invoke66() {
        return () -> {
            block5: {
                Object object;
                RusherhackImpl17 c_56D7F1;
                long l;
                block4: {
                    l = b ^ 0x612A34B1D812L;
                    CallSite callSite = RusherhackImpl17.c("\u00c1", (long)-8991902240705576301L, (long)l);
                    c_56D7F1 = this;
                    object = this = RusherhackImpl17.c("o", (Object)RusherhackImpl17.c("\u00e0", (long)-8991210939967277115L, (long)l), (long)-8992203771527255976L, (long)l).getClickGuiHandler();
                    try {
                        try {
                            if (callSite == null) break block4;
                            if (!(object instanceof RusherhackImpl32)) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw (Throwable)RusherhackImpl17.c("\u00c1", (Object)class_1512, (long)-8991395316180866709L, (long)l);
                        }
                        object = this;
                    }
                    catch (class_151 class_1513) {
                        throw (Throwable)RusherhackImpl17.c("\u00c1", (Object)class_1513, (long)-8991395316180866709L, (long)l);
                    }
                }
                Object object2 = this = (RusherhackImpl32)object;
                RusherhackImpl17.c("o", (Object)object2, (Object)RusherhackImpl17.c("o", (Object)c_56D7F1, (long)-8991813199127738794L, (long)l), null, (long)-8991617760500366876L, (long)l);
                RusherhackImpl17.c("o", (Object)object2, (Object)RusherhackImpl17.c("o", (Object)c_56D7F1, (long)-8991813199127738794L, (long)l), (Object)RusherhackImpl17.c("\u00f1", (Object)c_56D7F1, (long)-8991963656009002491L, (long)l), (long)-8991617760500366876L, (long)l);
            }
        };
    }

    public RusherhackImpl17(IModule iModule, Setting<?> setting, String object) {
        long l = b ^ 0x5D283D5BDD8AL;
        RusherhackImpl17 c_56D7F1 = object2;
        Object object2 = object;
        object = c_56D7F1;
        Object object3 = object;
        ((RusherhackImpl17)object3).invoke29 = setting;
        ((RusherhackImpl17)object3).field132 = object2;
        String string = RusherhackImpl35.field308();
        try {
            if (Setting.string140()) {
                RusherhackImpl35.field494("Th1kAc");
            }
        }
        catch (class_151 class_1512) {
            throw RusherhackImpl17.a(class_1512);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String field476() {
        Object object;
        block14: {
            boolean bl;
            block16: {
                block15: {
                    String string;
                    block13: {
                        StringBuilder stringBuilder;
                        RusherhackImpl17 c_56D7F1;
                        long l;
                        block12: {
                            l = b ^ 0x53A213A60DD9L;
                            c_56D7F1 = setting;
                            stringBuilder = new StringBuilder(c_56D7F1.invoke29.getDisplayName());
                            string = RusherhackImpl35.field308();
                            Setting<?> setting = c_56D7F1.invoke29.getParent();
                            Setting<?> setting2 = setting;
                            while (setting2 != null) {
                                long unused0 = 0x5DAB1F75FF3EEC5BL ^ l;
                                stringBuilder.insert(3 >> 2, setting.getDisplayName() + " -> ");
                                setting = setting.getParent();
                                try {
                                    if (string != null) {
                                        setting2 = setting;
                                        continue;
                                    }
                                    break block12;
                                }
                                catch (class_151 class_1512) {
                                    throw RusherhackImpl17.a(class_1512);
                                }
                            }
                            try {
                                try {
                                    object = c_56D7F1.field132;
                                    if (string == null) break block13;
                                    if (((String)object).isEmpty()) break block12;
                                }
                                catch (class_151 class_1513) {
                                    throw RusherhackImpl17.a(class_1513);
                                }
                                long unused1 = 0x1004C12273EE3A26L ^ l;
                                stringBuilder.append(Animation.$("B0\\=")).append(c_56D7F1.field132);
                            }
                            catch (class_151 class_1514) {
                                throw RusherhackImpl17.a(class_1514);
                            }
                        }
                        long unused2 = 0x14CCB3EAAC64D29L ^ l;
                        object = super.field476() + " -> " + String.valueOf(stringBuilder);
                    }
                    try {
                        try {
                            if (string != null) break block14;
                            if (!Setting.string87()) break block15;
                        }
                        catch (class_151 class_1515) {
                            throw RusherhackImpl17.a(class_1515);
                        }
                        bl = false;
                        break block16;
                    }
                    catch (class_151 class_1516) {
                        throw RusherhackImpl17.a(class_1516);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
        return object;
    }

    public RusherhackImpl17(IModule iModule, Setting<?> object) {
        RusherhackImpl17 c_56D7F1 = object2;
        Object object2 = object;
        object = c_56D7F1;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        i = new Object[37];
        j = new String[37];
        RusherhackImpl17.b();
        f = new HashMap(13);
        long l = b ^ 0x344037A6B0C5L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[3];
        int n = 0;
        String string = "u'\b@4\br\u00ed\u00ca\r\u0011c\u00d3\u00d9\u00bc\u0019\u0010}b<XT\u008a\u00f8\u00a1\u00b1t\u00e4h:\u0004jL\u0010N\u0010_\u00af\u008d\"y\u0019\u008b\u00ee\u00c6\u0095\u000fU\u00e7\u00a2";
        int n2 = "u'\b@4\br\u00ed\u00ca\r\u0011c\u00d3\u00d9\u00bc\u0019\u0010}b<XT\u008a\u00f8\u00a1\u00b1t\u00e4h:\u0004jL\u0010N\u0010_\u00af\u008d\"y\u0019\u008b\u00ee\u00c6\u0095\u000fU\u00e7\u00a2".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = RusherhackImpl17.b(byArray3).intern();
            if ((n4 += n3) >= n2) {
                d = stringArray;
                e = new String[3];
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static String b(byte[] byArray) {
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x517D;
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
                throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl17", exception);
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
            RusherhackImpl17.e[n2] = RusherhackImpl17.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RusherhackImpl17.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl17" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (j[n3] != null) {
            return n3;
        }
        Object object = i[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 56;
            case 1 -> 26;
            case 2 -> 21;
            case 3 -> 23;
            case 4 -> 37;
            case 5 -> 51;
            case 6 -> 4;
            case 7 -> 17;
            case 8 -> 62;
            case 9 -> 12;
            case 10 -> 57;
            case 11 -> 9;
            case 12 -> 8;
            case 13 -> 25;
            case 14 -> 13;
            case 15 -> 30;
            case 16 -> 3;
            case 17 -> 41;
            case 18 -> 32;
            case 19 -> 48;
            case 20 -> 7;
            case 21 -> 35;
            case 22 -> 10;
            case 23 -> 43;
            case 24 -> 36;
            case 25 -> 47;
            case 26 -> 39;
            case 27 -> 29;
            case 28 -> 40;
            case 29 -> 42;
            case 30 -> 27;
            case 31 -> 20;
            case 32 -> 59;
            case 33 -> 2;
            case 34 -> 11;
            case 35 -> 18;
            case 36 -> 1;
            case 37 -> 33;
            case 38 -> 28;
            case 39 -> 55;
            case 40 -> 44;
            case 41 -> 54;
            case 42 -> 49;
            case 43 -> 53;
            case 44 -> 61;
            case 45 -> 31;
            case 46 -> 0;
            case 47 -> 38;
            case 48 -> 58;
            case 49 -> 50;
            case 50 -> 15;
            case 51 -> 45;
            case 52 -> 14;
            case 53 -> 5;
            case 54 -> 46;
            case 55 -> 63;
            case 56 -> 60;
            case 57 -> 24;
            case 58 -> 52;
            case 59 -> 6;
            case 60 -> 22;
            case 61 -> 34;
            case 62 -> 16;
            default -> 19;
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
        RusherhackImpl17.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] = "/`Rb\u0011\\$oC-lD7hJd";
        objectArray[1] = "pd\u001a\u0010\u00032{k\u000b_b<p`\u000f\u0005";
        objectArray[2] = "R#\u001c[_qN9\u001e\u0007Ee^:U\u0016BvX\u007f\b\u0010YpT?\u001c[~aI%\u0012\u001bJ";
        objectArray[3] = "f={W5$z'y\u000b/0j$2\u001a(#la}\u0017.<h;u\u0016)\u007fH!u\u0014&%` r";
        objectArray[4] = Boolean.TYPE;
        RusherhackImpl17.j[4] = "java/lang/Boolean";
        objectArray[5] = "}_\u0006- OaE\u0004q:[qFO`>SwC\u0015-;WbAO\u01ba";
        objectArray[6] = "r5\u001b\u001b$Wn/\u0019G>C~,RV:Kx)\b\u001b?Om+R\u04cc";
        objectArray[7] = "\u00123g\u000eh\u0002\u0019<vA\u0015\u001a\n;\u007f\b\u0004\u001b\u0011>u\n4";
        objectArray[8] = Void.TYPE;
        RusherhackImpl17.j[8] = "java/lang/Void";
        objectArray[9] = "N\u0018\u001cLk4N\u0018\u000b\u0010g;TS\u000b\u000eg.S\"YW7";
        objectArray[10] = Integer.TYPE;
        RusherhackImpl17.j[10] = "java/lang/Integer";
        objectArray[11] = "'VU2\u0006\u0001;LWn\u001c\u0015+O\u001c\u007f\u0018\u001d-JF2\u042b";
        objectArray[12] = "\u000e\u000e\u0013Zy\u007f\u0012\u0014\u0011\u0006ck\u0002\u0017Z\u0017gc\u0004\u0012\u0000Zbg\u0011\u0010Z\u04d4";
        objectArray[13] = "v-lw\u0005{j7n+\u001foz4%:\u001bg|1\u007fw\u0016~pqm<\u0016zl-nw\u001aa}*g<YGT0o,\u001bk";
        objectArray[14] = "h\u0002b\u000f\u0018\u000et\u0018`S\u0002\u001ad\u001b+B\u0006\u0012b\u001eq\u000f\u0003\u0016w\u001c+\u04ab";
        objectArray[15] = "l4\u0000a.ip.\u0002=4}`-I,3nfh\u0001*=hv4\u0002a\u0015Zf'\u0013:.y";
        objectArray[16] = "`k\\qAr|q^-[flr\u0015<_njwOqRwf7N6\u001dwnw^3\u001dWnw^3{fa}W:AEnj^";
        objectArray[17] = "\u0019=_ub\u0005]bZq\u0012\u056d b]1)\u0000\u00181\u001b3/l";
        objectArray[18] = "sD\u001bPF|~\nC+Zg}H\u0013lJ\u000egV\f\u0015J5aX\u0002+N\u007f|N\u001cYC1$5";
        objectArray[19] = "\u0012 x:]tV\u007f}>-rF9]nWpM9\u0005>H`\u00165lz\u0017e\u0012E";
        objectArray[20] = "_\u0000\u0012'\u0003\"\u0002\u001c\u0011b3|e\f\u00068H2\u0017\u0001H`3:\u0014\u0003\f?A7Z[w";
        objectArray[21] = "s[\bzVRt\\\u0013$$\u0509L\u0013S{\u0015K*M\u0019qO6";
        objectArray[22] = "=\u001a!B'\u000eyE$FW\u03bc\u0004E#\u0006l\u000b<\u0016e\u0004jg";
        objectArray[23] = "7i\u0007ZRRs6\u0002^\"Tcp6\u0006YCje\u000b!K^c\f\u0010\u0016G@l~\u001dX\u001f;";
        objectArray[24] = ">,\u0013\u0002D}4 \u0007\u000bu\u0184\u0005z\u0004OHhl>[JL";
        objectArray[25] = ":_\u0003\"o\f}\u000fXdT\u02ed\u0006\u0004C8/\u0016t\t\r`T";
        objectArray[26] = "M\u0012\u0013?]:\nBHyf\u03a3q\u0012N \n|JL\u001cz\u000fB";
        objectArray[27] = "d8\u0001'\u0015N:2\u001e>lX!,\f;\u000013%\u0004&\u000eC>k\\]Q]9.\u0018\"\u000fW&7a";
        objectArray[28] = "!P^N\u0004\\f\u0000\u0005\b?\u0450\u001d\u000b\u001eTDFo\u0006P\f?\u0019mX\f\u0000B]e\u0007\u00051";
        objectArray[29] = "G/g\u0000,U^`7\u001bV\u00f0.{g\u0000$ZR(:\u0003<%\u0017wz]&LS(\u007fYV\u0018^+dQ+\\Vtm`";
        objectArray[30] = "Q\u000b(\b\u0010t\\Eps\u0013}v\u001f5\u000f\u0003\u0006\u0001\u00054H\u001e>RC6Nr";
        objectArray[31] = ";- ]\u0011\r\u007fr%Ya\u0180\u0002r\"\u0019Z\b:!d\u001b\\d?8d\u0003P\u0019{0;\na";
        objectArray[32] = "WtJ]\u0018E]x^T)Il%A\u0001YOS+\bVD RbT\u001dF\u001f\\+\u0003\u0000)";
        objectArray[33] = "8\u001f_<^&fUUf#/d[%iB+jh\u0013lc)oK\n`Y@cE\rhH*6L\fn#";
        objectArray[34] = "\u000e_\u001d^d7\u0004S\tWU\u01375Z\u001e\u000b.0GWPS";
        objectArray[35] = "MK=\u0012,\u000eJL&L^\u03a2r\r'An\u0018\u0016\n Z0";
        Object[] objectArray2 = objectArray;
        objectArray[36] = "ghT#Bd9bK:;z<\u007fY#G\u001be4\u000b=Qg5~\u0005&;q+aO;I|e94dW{ }K:]d9\u0004";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl17.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl17.i[n] = clazz = Class.forName(j[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = RusherhackImpl17.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl17.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = RusherhackImpl17.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl17.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl17.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl17.c(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl17.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl17.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl17.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl17.f(89098265959013L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = RusherhackImpl17.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl17.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = RusherhackImpl17.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = j[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl17.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl17.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl17.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl17.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl17.f(89098265959013L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl17.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl17.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl17.f(89098265959013L, 0L);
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

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f1' || c == 'a' || c == '\u00e0' || c == '\u00c9') {
                field = RusherhackImpl17.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f1' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'a' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl17.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'o' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = RusherhackImpl17.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl17" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl17.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RusherhackImpl17.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

