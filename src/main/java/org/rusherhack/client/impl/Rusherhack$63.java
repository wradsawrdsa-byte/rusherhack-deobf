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
import java.lang.runtime.ObjectMethods;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1299;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

@Deprecated
public final class Rusherhack$63
/* [decompilation] original superclass was java.lang.Record */ 
implements JsonSerializable {
    private final int invoke113;
    private final class_1299<?> field587;
    private static final long a = RusherhackImpl47.a(2644120570583453252L, 103681004024113241L, MethodHandles.lookup().lookupClass()).a(11843287481927L);
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    public boolean field134(JsonElement object) {
        Rusherhack$63 c_5AF704 = c_5AF7042;
        Rusherhack$63 c_5AF7042 = object;
        object = c_5AF704;
        return (3 ^ 3) != 0;
    }

    public JsonElement string21() {
        long l = a ^ 0x8F186711B0DL;
        Rusherhack$63 c_5AF704 = c_5AF7042;
        Rusherhack$63 c_5AF7042 = new JsonObject();
        long unused0 = 0x784F455B9044A9A9L ^ l;
        Rusherhack$63 c_5AF7043 = c_5AF7042;
        long unused1 = 0x63B8DFCE62F1EF80L ^ l;
        Rusherhack$63.b("\u00ba", (Object)c_5AF7043, (Object)Rusherhack$63.b("\u00ee", "entityType", (long)7996390783161567784L, (long)l), (Object)Rusherhack$63.b("\u00ba", (Object)Rusherhack$63.b("\u00ba", (Object)Rusherhack$63.b("\u00e9", (long)7997146158616063288L, (long)l), (Object)Rusherhack$63.b("\u00c9", (Object)c_5AF704, (long)7997249025109758999L, (long)l), (long)7996712758722477590L, (long)l), (long)7996291494761175606L, (long)l), (long)7996164259070676575L, (long)l);
        Rusherhack$63.b("\u00ba", (Object)c_5AF7043, (Object)Rusherhack$63.b("\u00ee", "i*f*x", (long)7997001224259656681L, (long)l), (Object)Rusherhack$63.b("\u00ee", (int)Rusherhack$63.b("\u00c9", (Object)c_5AF704, (long)7996898319709352488L, (long)l), (long)7997066739915010160L, (long)l), (long)7996936402727104609L, (long)l);
        return c_5AF7043;
    }

    public class_1299<?> field50() {
        long l = a ^ 0x3CD1F7F5AF8L;
        return this.field587;
    }

    public int field120() {
        long l = a ^ 0x781F540F7089L;
        return this.invoke113;
    }

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{Rusherhack$63.class, "\u051c;\u04e1", "\u051c", "\u04e1"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        Rusherhack$63 c_5AF704 = object2;
        Object object2 = object;
        object = c_5AF704;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{Rusherhack$63.class, "\u051c;\u04e1", "\u051c", "\u04e1"}, object, object2);
    }

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{Rusherhack$63.class, "\u051c;\u04e1", "\u051c", "\u04e1"}, this);
    }

    public Rusherhack$63(class_1299<?> class_12992, int n) {
        Rusherhack$63 c_5AF704;
        int n2 = n;
        Rusherhack$63 c_5AF7042 = c_5AF704 = this;
        c_5AF7042.field587 = class_12992;
        c_5AF7042.invoke113 = n2;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        e = new Object[28];
        f = new String[28];
        Rusherhack$63.a();
        d = new HashMap(13);
        long l = a ^ 0x6CB81BE407D4L;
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
        String[] stringArray = new String[2];
        int n = 0;
        String string = "\u008c\u00b6e6\u00c8\u00cb\u0099\u00c6FDDNT\u009d\u00fc\u00ff \u00ad\u00b2r\u00e3\u0019Yx\u00f6\"\u00be\u00c4\u00d9d\u00cbe\u0016b\u00a7\u0001u\u00d0{\u00d9yG\u00feT\u0000\u00e1)>0";
        int n2 = "\u008c\u00b6e6\u00c8\u00cb\u0099\u00c6FDDNT\u009d\u00fc\u00ff \u00ad\u00b2r\u00e3\u0019Yx\u00f6\"\u00be\u00c4\u00d9d\u00cbe\u0016b\u00a7\u0001u\u00d0{\u00d9yG\u00feT\u0000\u00e1)>0".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$63.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                b = stringArray;
                c = new String[2];
                break;
            }
            n3 = string.charAt(n4);
        }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4F46;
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
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$63", exception);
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
            Rusherhack$63.c[n2] = Rusherhack$63.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Rusherhack$63.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$63" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 11;
            case 1 -> 27;
            case 2 -> 16;
            case 3 -> 57;
            case 4 -> 22;
            case 5 -> 17;
            case 6 -> 24;
            case 7 -> 4;
            case 8 -> 10;
            case 9 -> 48;
            case 10 -> 31;
            case 11 -> 19;
            case 12 -> 43;
            case 13 -> 63;
            case 14 -> 6;
            case 15 -> 23;
            case 16 -> 38;
            case 17 -> 7;
            case 18 -> 53;
            case 19 -> 54;
            case 20 -> 13;
            case 21 -> 37;
            case 22 -> 25;
            case 23 -> 46;
            case 24 -> 8;
            case 25 -> 39;
            case 26 -> 51;
            case 27 -> 5;
            case 28 -> 0;
            case 29 -> 29;
            case 30 -> 1;
            case 31 -> 21;
            case 32 -> 45;
            case 33 -> 3;
            case 34 -> 12;
            case 35 -> 62;
            case 36 -> 26;
            case 37 -> 15;
            case 38 -> 56;
            case 39 -> 18;
            case 40 -> 33;
            case 41 -> 9;
            case 42 -> 47;
            case 43 -> 55;
            case 44 -> 58;
            case 45 -> 28;
            case 46 -> 60;
            case 47 -> 40;
            case 48 -> 61;
            case 49 -> 34;
            case 50 -> 49;
            case 51 -> 32;
            case 52 -> 2;
            case 53 -> 35;
            case 54 -> 30;
            case 55 -> 52;
            case 56 -> 41;
            case 57 -> 59;
            case 58 -> 36;
            case 59 -> 50;
            case 60 -> 44;
            case 61 -> 20;
            case 62 -> 14;
            default -> 42;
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
        Rusherhack$63.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "[X4=\btGB6a\u0012`WA}p\u0016hQD'=\u0013lDF}\u047f";
        objectArray[1] = "#\u0010U\u001dSs/\u0018TV\u001a{3\u0010V\u001d~o/\u0011}_Qq%\u0011L";
        objectArray[2] = Boolean.TYPE;
        Rusherhack$63.f[2] = "java/lang/Boolean";
        objectArray[3] = Integer.TYPE;
        Rusherhack$63.f[3] = "java/lang/Integer";
        objectArray[4] = "8WA\u0010{\u00108WVLw\u001f\"\u001cVRw\n%m\u0004\f/@";
        objectArray[5] = "?v]ee\u0011?vJ9i\u001e%=J'i\u000b\"L\u001er:J";
        objectArray[6] = "HA6G\u0018\\CN'\byRHE#R";
        objectArray[7] = "\bEY\u001aSl\bENF_c\u0012\u000eNX_v\u0015\u007f\u001f\r\b5";
        objectArray[8] = "0\u0016A)zh<\u001e@b3` \u0016B)Wt<\u0017cewb0\r";
        objectArray[9] = "\u0006Sr\u0019\u0001}\r\\cV|e\u001e[j\u001f";
        objectArray[10] = "R\u00167cQtY\u0019&,1mU\u0015$p";
        objectArray[11] = Void.TYPE;
        Rusherhack$63.f[11] = "java/lang/Void";
        objectArray[12] = "QJ}lOWMP\u007f0UC]S4!QK[Vnl\\RW\u0016h'SF[J4\u0010XLZ]h\u0001RLJ]b6";
        objectArray[13] = "0\r;E\t@;\u0002*\nnB.\t*AU";
        objectArray[14] = "M^p0 5M^gl,:W\u0015gr,/Pd3'\u007fo";
        objectArray[15] = ">l>Vh\u0000\"v<\nr\u00142uw\u001bv\u001c4p-V{\u000580,\fs\u0019\"06\u001ap\u00102j*VI\u0016#q5\u0014x\u0014#";
        objectArray[16] = " \"s@/na%.\r\u001e0v?-\u0017r\u0002\"{wJ'U'?<\u001cw4e?p\u0013\u001eh!\")At9* }p";
        objectArray[17] = ".!CS*|14L.\u0134\u0017s/DAp-*,^\u0017L.%9\u0016Pp*:yC.";
        objectArray[18] = "6\u001e\u001ansY)\u000b\u0015\u0013\u04fc2hI\nz+])\u0000\u001fz";
        objectArray[19] = "^ps?}\b\\+r`\u0012\u001d\f$I\u007fu\f\r2mt\u0012J\u001apmyb\b\u001b%l\u0005-M\f3.yo\u0011\u000b+\u00115+\u001f\u0002(mz#\u001f\u0019H";
        objectArray[20] = "-k\u0006\u0007k>xqSAR#\u001d>C@.sm|B\u0015/\u000f#z\u0001\u0004.\u007fa{T\u0005R";
        objectArray[21] = "\u001b2\n\u000e}oNb\u0014T\u000f.Ci\r\u0004H>*7@\u0015fnEv\t\u0000fP\u001b2\n\u000e}oNb\u0014T\u000f";
        objectArray[22] = "-\u0000IS\nZd\u0002\fEpQ}\u0013\u0017@'\u0003%GL\u0013p\u0004}@C\u001dKEz\u001d\u000e";
        objectArray[23] = "\u0001\u0011K&?&\u001e\u0004D[\u054dM_\rV>8,\u0002\u000eK$";
        objectArray[24] = "\u001aHc=L\u007f\u0018\u0013bb#jH\u001cY}D{I\n}v#=^H}{S\u007f_\u001d|\u0007\u001dy\u001c\f}w_xI\r\u00017\u001ahF\u0010}x\u0012h]p";
        objectArray[25] = "|FzF\u0016rcSu;\u014f\u0019!H}TL#xKg\u0002p";
        objectArray[26] = "\u0002t9\u001d\u0012hS\u007f;I#~X\u0015$\u0003BdPNf\u0003\u001b~C>$\u0002N\u007f?";
        Object[] objectArray2 = objectArray;
        objectArray[27] = ")\u0012\u0007<do.\u0010\u0017>\u0006?@A\u0016<zo0\u0003\u0017i{\u0013~\u0005Txzc<\u0004\u0001y\u0006";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$63.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$63.e[n] = clazz = Class.forName(f[n]);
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
        Field field = Rusherhack$63.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$63.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$63.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$63.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$63.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$63.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$63.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$63.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$63.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$63.b(490745330118488L, 0L);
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
        Method method = Rusherhack$63.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$63.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$63.a(l, l2);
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
                clazz3 = Rusherhack$63.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$63.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$63.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$63.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$63.b(490745330118488L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$63.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$63.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$63.b(490745330118488L, 0L);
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
            if (c == '\u00c9' || c == 'o' || c == '\u00e9' || c == 'V') {
                field = Rusherhack$63.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c9' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'o' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$63.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ba' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ee' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$63.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$63" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$63.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$63.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

