/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package org.rusherhack.client;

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
import net.minecraft.class_155;
import org.rusherhack.client.RusherhackImpl15;
import org.rusherhack.client.Rusherhack$74;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.RenderImpl4;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$125
implements JsonSerializable {
    private boolean field412;
    private String field43;
    private String field548;
    private String field494;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    public JsonElement invoke103() {
        long l = a ^ 0x7AB7FAD0BF69L;
        Rusherhack$125 c_B639B7 = c_B639B72;
        Rusherhack$125 c_B639B72 = new JsonObject();
        long unused0 = 0x35848D20256EF130L ^ l;
        Rusherhack$125 c_B639B73 = c_B639B72;
        long unused1 = 0x637478E5E9B3CF45L ^ l;
        long unused2 = 0x17E8616ADC2918E2L ^ l;
        c_B639B72.addProperty("lastVersion", Rusherhack$74.field61);
        c_B639B73.addProperty(DrawMode.$("ketpJgQauwnki"), class_155.method_16673().comp_4025());
        c_B639B73.addProperty(RenderImpl4.invoke117("moduleProfile"), c_B639B7.field494);
        return c_B639B73;
    }

    public boolean string59(JsonElement object) {
        boolean bl;
        block19: {
            block20: {
                boolean bl2;
                block27: {
                    block28: {
                        int[] nArray;
                        long l;
                        block25: {
                            block26: {
                                block21: {
                                    block22: {
                                        int n;
                                        block23: {
                                            block24: {
                                                l = a ^ 0x1B84CC255F1DL;
                                                nArray = RusherhackImpl15.invoke43();
                                                Rusherhack$125 c_B639B7 = c_B639B72;
                                                Rusherhack$125 c_B639B72 = object;
                                                object = c_B639B7;
                                                try {
                                                    bl = c_B639B72.isJsonObject();
                                                    if (nArray != null) break block19;
                                                    if (bl) {
                                                    }
                                                    break block20;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw Rusherhack$125.a(class_1512);
                                                }
                                                c_B639B72 = c_B639B72.getAsJsonObject();
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                long unused0 = 0x58755B33B9EC0F28L ^ l;
                                                                bl2 = c_B639B72.has("ketpQauwnki");
                                                                if (nArray != null) break block21;
                                                                if (!bl2) break block22;
                                                            }
                                                            catch (class_151 class_1513) {
                                                                throw Rusherhack$125.a(class_1513);
                                                            }
                                                            Object object2 = object;
                                                            Object object3 = object2;
                                                            long unused1 = 0x68BE9BD8C50A6BF1L ^ l;
                                                            object2.field548 = c_B639B72.get("lastVersion").getAsString();
                                                            n = object2.field548.equals(Rusherhack$74.field61);
                                                            if (nArray != null) break block23;
                                                        }
                                                        catch (class_151 class_1514) {
                                                            throw Rusherhack$125.a(class_1514);
                                                        }
                                                        if (n != 0) break block24;
                                                    }
                                                    catch (class_151 class_1515) {
                                                        throw Rusherhack$125.a(class_1515);
                                                    }
                                                    n = 3 & 5;
                                                    break block23;
                                                }
                                                catch (class_151 class_1516) {
                                                    throw Rusherhack$125.a(class_1516);
                                                }
                                            }
                                            n = 0;
                                        }
                                        object3.field412 = n;
                                    }
                                    long unused2 = 0x7EBA707B2A807CC0L ^ l;
                                    bl2 = c_B639B72.has("ketpJgQauwnki");
                                }
                                try {
                                    try {
                                        if (nArray != null) break block25;
                                        if (!bl2) break block26;
                                    }
                                    catch (class_151 class_1517) {
                                        throw Rusherhack$125.a(class_1517);
                                    }
                                    long unused3 = 0x405EAE00950D8287L ^ l;
                                    object.field43 = c_B639B72.get("lastVersion").getAsString();
                                }
                                catch (class_151 class_1518) {
                                    throw Rusherhack$125.a(class_1518);
                                }
                            }
                            long unused4 = 0x7328B5B9A2B9A63L ^ l;
                            bl2 = c_B639B72.has("jkcqkaWvhbnhb");
                        }
                        try {
                            try {
                                if (nArray != null) break block27;
                                if (!bl2) break block28;
                            }
                            catch (class_151 class_1519) {
                                throw Rusherhack$125.a(class_1519);
                            }
                            long unused5 = 0x5AB8520343D7B29L ^ l;
                            object.field494 = c_B639B72.get("lastMcVersion").getAsString();
                        }
                        catch (class_151 class_15110) {
                            throw Rusherhack$125.a(class_15110);
                        }
                    }
                    bl2 = true;
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    public Rusherhack$125() {
        long l = a ^ 0x4D4DF73D2A4L;
        Rusherhack$125 c_B639B7 = this;
        long unused0 = 0x44A2E94E64E7E6B9L ^ l;
        this.field548 = Rusherhack$74.field61;
        this.field43 = class_155.method_16673().comp_4025();
        c_B639B7.field494 = "construct";
        c_B639B7.field412 = (2 & 5) != 0;
    }

    public void field99(String object) {
        long l = a ^ 0x6877BA42917BL;
        Rusherhack$125 c_B639B7 = object2;
        Object object2 = object;
        object = c_B639B7;
        ((Rusherhack$125)object).field494 = object2;
    }

    public String invoke28() {
        long l = a ^ 0x44FBE16E6B4EL;
        return this.field494;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4A35;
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
                throw new RuntimeException("org/rusherhack/client/Rusherhack$125", exception);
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
            Rusherhack$125.c[n2] = Rusherhack$125.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Rusherhack$125.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/Rusherhack$125" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 49;
            case 1 -> 33;
            case 2 -> 16;
            case 3 -> 52;
            case 4 -> 59;
            case 5 -> 8;
            case 6 -> 13;
            case 7 -> 19;
            case 8 -> 42;
            case 9 -> 45;
            case 10 -> 9;
            case 11 -> 58;
            case 12 -> 63;
            case 13 -> 57;
            case 14 -> 11;
            case 15 -> 1;
            case 16 -> 38;
            case 17 -> 2;
            case 18 -> 50;
            case 19 -> 60;
            case 20 -> 55;
            case 21 -> 51;
            case 22 -> 46;
            case 23 -> 15;
            case 24 -> 27;
            case 25 -> 37;
            case 26 -> 7;
            case 27 -> 21;
            case 28 -> 23;
            case 29 -> 62;
            case 30 -> 53;
            case 31 -> 6;
            case 32 -> 14;
            case 33 -> 31;
            case 34 -> 4;
            case 35 -> 24;
            case 36 -> 61;
            case 37 -> 32;
            case 38 -> 43;
            case 39 -> 18;
            case 40 -> 44;
            case 41 -> 30;
            case 42 -> 54;
            case 43 -> 48;
            case 44 -> 28;
            case 45 -> 39;
            case 46 -> 47;
            case 47 -> 3;
            case 48 -> 34;
            case 49 -> 25;
            case 50 -> 40;
            case 51 -> 26;
            case 52 -> 5;
            case 53 -> 56;
            case 54 -> 12;
            case 55 -> 41;
            case 56 -> 35;
            case 57 -> 36;
            case 58 -> 22;
            case 59 -> 17;
            case 60 -> 20;
            case 61 -> 29;
            case 62 -> 0;
            default -> 10;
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
        Rusherhack$125.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "t\u000eNs]Oh\u0014L/G[x\u0017\u0007>CS~\u0012]s\u02cb";
        objectArray[1] = "32\u000f\u0004\\B8=\u001eK!Z+:\u0017\u0002";
        objectArray[2] = "\u0000\bY6+\u0004\u0000\bNj'\u000b\u001aCNt'\u001e\u001d2\u001c-s";
        objectArray[3] = "RPA\u001b*bRPVG&mH\u001bVY&xOj\u0003\u0001\u007f2";
        objectArray[4] = Boolean.TYPE;
        Rusherhack$125.f[4] = "java/lang/Boolean";
        objectArray[5] = "u9u\u0007\u0017(i#w[\r<y <J\t4\u007f%f\u0007\u043c";
        objectArray[6] = "UGv\u0006\f\u001dYOwME\u0015EGu\u0006!\u0001YF^D\u000e\u001fSFo";
        objectArray[7] = "#N7jF\u000b?T56\\\u001f/W~'X\u0017)R$j]\u0013<P~6Q\u0010(Y\"j\u012d";
        objectArray[8] = "=w\rZ-K1\u007f\f\u0011dC-w\u000eZ\u0000W1v/\u0016 A=l";
        objectArray[9] = "N\u0019 H\u0016-R\u0003\"\u0014\f9B\u0000i\u0005\b1D\u00053H\u03a0";
        objectArray[10] = "\\^";
        objectArray[11] = "\r\u00110\u001f)%\u0006\u001e!PH+\r\u0015%\n";
        objectArray[12] = "G\u00111TdDG\u0011&\bhK]Z&\u0016h^Z+tO8";
        objectArray[13] = "\u001cX;&\u0015w\u0000B9z\u000fc\u0010Ark\u000bk\u0016D(&\u0006r\u001a\u0004.m\tf\u0016XrL\u0015c\u0004g3l\u0002";
        objectArray[14] = Void.TYPE;
        Rusherhack$125.f[14] = "java/lang/Void";
        objectArray[15] = "%DE!!#;A\t\u0011\u049bN8\u0004]t:s/\u0013\u0003";
        objectArray[16] = "\u000f8/Tf}\u000fo(PVk^(\f\u0014\rxI5#\u0000VxM0 \u001ekoZnE";
        objectArray[17] = "H\u007f)31O\u0015+~n[\u0496u984>\u0002H./j[\u000f\u000b!#!f\u0018\u001c\u007fF";
        objectArray[18] = "r=\u00139EK\" \u001bkzJ& \u001e=\u0016xrb@eA/q1\f6\u0007\u0010:3\u00071z";
        objectArray[19] = "\u0003a\u0003\u0005&\u001c\u00036\u0004\u0001\u0016\u0004DO\u0012Yp\"Uo\u0004Uje\u00040\u0018F|\u001cB3WN\u0016";
        objectArray[20] = "t~\u0006a\u001b|j{JQ\u04e9\u0011),\u0010jAh){\u0017nq";
        objectArray[21] = "*))]jOy=e\f\u0010M{;\fMw\\z-(F\u0010Xi31F-O~mTKn@r&i\\y\u001e\u0017>?H*\u0018+nmH\u007f$";
        objectArray[22] = "xWpS\u0000\u001efR<c\u0085se\u0017h\u0006\u001bNr\u00006";
        objectArray[23] = "Z)jd%_D,&T\u03a92\u0000*g,%KF)($";
        objectArray[24] = "N.}tYh\u001d:1%#l\u001e,\u0000b]g\u0016!=uJ9sllt\u00183\nl;s\u001c\u0003";
        objectArray[25] = "\u001eoi\u0016\u007fF\u001e8n\u0012OPO\u007fJV\rDEeDG-RI\u007f\u0003\u00101BHyhC%\u000e\u0019\u0003";
        objectArray[26] = "d2\u0006$\u0016dz7J\u0014\u0243\t9`\u0010/Lp97\u0017+|28}\u0002~\u0005t;2\n\u0014";
        objectArray[27] = "Vp\u000b\n\u0014C\fgQ\u000es\u0231h\"\u000bBC\u001cVw\u0006\tK!";
        objectArray[28] = "YA_h0BNV\u0001\r,\u0006XV_vAO\u0019M]k-GWQV\rzBTGQt<A\u001bO;";
        objectArray[29] = "JJ\u0012vorTO^F\u0471\u001fW\n\n#t\"@\u001dT";
        objectArray[30] = "\u0014x7?~,Gl{n\u0004'@}J)z#Lww>m})=w$|-P{tktG";
        objectArray[31] = "X\u00164bU)^]6&?\u00e1c\u001b%;Zf^\f2e";
        objectArray[32] = "8\u001fQ\u0016gH&\u001a\u001d&d%iS\u001dLcJ4DBK\r\u0015+\u0011GHbH<N@&";
        objectArray[33] = "\u0010\u001bxei\u001bKBze\u0013G!\u000e?=v\u001a\u001c\u0019(c\u0013\u0017_\u0016$(.\u0000HHA";
        Object[] objectArray2 = objectArray;
        objectArray[34] = "\u001b\u0014:/%~P\u00161(X*F\u001c0\u0014dy\u001bDH?&%D\bu(1{!";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$125.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$125.e[n] = clazz = Class.forName(f[n]);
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
        Field field = Rusherhack$125.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$125.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$125.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$125.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$125.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$125.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$125.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$125.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$125.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$125.b(826558317317210L, 0L);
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
        Method method = Rusherhack$125.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$125.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$125.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$125.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$125.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$125.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$125.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$125.b(826558317317210L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$125.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$125.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$125.b(826558317317210L, 0L);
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
            if (c == '\u00ed' || c == 'H' || c == 'M' || c == '\u00cc') {
                field = Rusherhack$125.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ed' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'H' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'M' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$125.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'S' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$125.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/Rusherhack$125" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$125.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$125.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T addProperty(Object... args) {
        return null;
    }
    private static <T> T get(Object... args) {
        return null;
    }
    private static <T> T has(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

