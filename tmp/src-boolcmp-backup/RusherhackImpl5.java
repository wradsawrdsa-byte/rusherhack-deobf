/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1792;
import net.minecraft.class_6880;
import org.rusherhack.client.impl.JsonConfigurationImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$160;
import org.rusherhack.local.LocalAccess;

/*
 * Signature claims super is org.rusherhack.client.impl.\u0280<org.rusherhack.client.impl.Rusherhack$160>, not org.rusherhack.client.impl.JsonConfigurationImpl - discarding signature.
 */
public final class RusherhackImpl5
extends JsonConfigurationImpl {
    private static final long c = RusherhackImpl47.a(-4202252272910306053L, 8688159954465054929L, MethodHandles.lookup().lookupClass()).a(38499225044283L);
    private static final String n;
    private static final Object[] o;
    private static final String[] p;

    public boolean field67(class_1792 class_17922) {
        long l = c ^ 0x11755FF54968L;
        RusherhackImpl5 c_238D57 = callSite;
        CallSite callSite = RusherhackImpl5.d("J", (Object)RusherhackImpl5.d("J", (Object)c_238D57, (long)4607347761746292411L, (long)l), (long)4611130140258892806L, (long)l);
        CallSite callSite2 = RusherhackImpl5.d("\u00c9", (long)4611432097376191418L, (long)l);
        while (RusherhackImpl5.d("J", (Object)callSite, (long)4610956544181016092L, (long)l) != false) {
            Rusherhack$160 c_F7B658;
            CallSite callSite3 = RusherhackImpl5.d("J", (Object)callSite, (long)4607270775569950673L, (long)l);
            while (RusherhackImpl5.d("\u00d3", (Object)(c_F7B658 = (Rusherhack$160)((Object)callSite3)), (long)4607684575587394947L, (long)l) == class_17922) {
                callSite3 = RusherhackImpl5.d("J", (Object)c_238D57, (long)4607347761746292411L, (long)l);
                if (callSite2 == null) continue;
                return (boolean)RusherhackImpl5.d("J", (Object)callSite3, (Object)c_F7B658, (long)4611080771178736255L, (long)l);
            }
        }
        return false;
    }

    public boolean field615(class_1792 class_17922) {
        long l = c ^ 0x4DABF7D837EL;
        RusherhackImpl5 c_238D57 = callSite;
        CallSite callSite = RusherhackImpl5.d("J", (Object)RusherhackImpl5.d("J", (Object)c_238D57, (long)-727749364572953427L, (long)l), (long)-727309618430953968L, (long)l);
        while (RusherhackImpl5.d("J", (Object)callSite, (long)-726349321684591606L, (long)l) != false) {
            if (RusherhackImpl5.d("\u00d3", (Object)((Rusherhack$160)((Object)RusherhackImpl5.d("J", (Object)callSite, (long)-727817376415191609L, (long)l))), (long)-727369708434215019L, (long)l) != class_17922) continue;
            return (3 >> 1) != 0;
        }
        return false;
    }

    public void field574(class_1792 object) {
        long l = c ^ 0x4B4D26EAE1E6L;
        RusherhackImpl5 c_238D57 = object2;
        Object object2 = object;
        object = c_238D57;
        RusherhackImpl5.d("J", (Object)object, (Object)object2, (long)-7530404663313155497L, (long)l);
        RusherhackImpl5.d("J", (Object)RusherhackImpl5.d("J", (Object)object, (long)-7530356845927758283L, (long)l), (Object)new Rusherhack$160((class_1792)object2), (long)-7530159394071565103L, (long)l);
    }

    public Rusherhack$160 field606(JsonElement object) {
        Rusherhack$160 c_F7B658;
        block4: {
            boolean bl;
            long l;
            block6: {
                block5: {
                    l = c ^ 0x4F346F4AE6DBL;
                    RusherhackImpl5 c_238D57 = object2;
                    Object object2 = object;
                    object = c_238D57;
                    object2 = RusherhackImpl5.d("J", (Object)RusherhackImpl5.d("J", (Object)RusherhackImpl5.d("J", (Object)object2, (long)-8048787248067252036L, (long)l), (Object)RusherhackImpl5.d("\u00c9", n, (long)-8051466649987083882L, (long)l), (long)-8049016067937829812L, (long)l), (long)-8051979275971020792L, (long)l);
                    CallSite callSite = RusherhackImpl5.d("\u00c9", (long)-8048980032253662199L, (long)l);
                    object2 = RusherhackImpl5.d("J", (Object)RusherhackImpl5.d("T", (long)-8048240647154569385L, (long)l), (Object)RusherhackImpl5.d("\u00c9", (Object)object2, (long)-8051618064931237828L, (long)l), (long)-8051822158455994633L, (long)l);
                    try {
                        try {
                            c_F7B658 = new Rusherhack$160((class_1792)((Object)RusherhackImpl5.d("J", (Object)((class_6880.class_6883)((Object)RusherhackImpl5.d("J", (Object)object2, (long)-8048711609183923648L, (long)l))), (long)-8048902197888636035L, (long)l)));
                            if (callSite != null) break block4;
                            if (RusherhackImpl5.d("\u00c9", (long)-8051881363404618320L, (long)l) == false) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw (Throwable)RusherhackImpl5.d("\u00c9", (Object)class_1512, (long)-8048583701704988355L, (long)l);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw (Throwable)RusherhackImpl5.d("\u00c9", (Object)class_1513, (long)-8048583701704988355L, (long)l);
                    }
                }
                bl = true;
            }
            RusherhackImpl5.d("\u00c9", (boolean)bl, (long)-8048377710776803873L, (long)l);
        }
        return c_F7B658;
    }

    public RusherhackImpl5(String string, File c_3FC5E3) {
        RusherhackImpl5 c_238D57 = c_3FC5E32;
        JsonConfigurationImpl c_3FC5E32 = c_3FC5E3;
        c_3FC5E3 = c_238D57;
        c_3FC5E3(string, (File)((Object)c_3FC5E32));
    }

    public RusherhackImpl5(String string, String c_3FC5E3) {
        RusherhackImpl5 c_238D57 = c_3FC5E32;
        JsonConfigurationImpl c_3FC5E32 = c_3FC5E3;
        c_3FC5E3 = c_238D57;
        c_3FC5E3(string, (String)((Object)c_3FC5E32));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        o = new Object[44];
        p = new String[44];
        RusherhackImpl5.d();
        long l = c ^ 0x400B58FD0B54L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal(">\b\u00c3\u0089\u0088;\u00dc\u00d2".getBytes("ISO-8859-1"));
                RusherhackImpl5.n = RusherhackImpl5.d(byArray3).intern();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static class_151 a(class_151 class_1512) {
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

    private static int m(long l, long l2) {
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
            case 0 -> 7;
            case 1 -> 5;
            case 2 -> 24;
            case 3 -> 3;
            case 4 -> 14;
            case 5 -> 2;
            case 6 -> 42;
            case 7 -> 30;
            case 8 -> 57;
            case 9 -> 37;
            case 10 -> 1;
            case 11 -> 8;
            case 12 -> 61;
            case 13 -> 9;
            case 14 -> 12;
            case 15 -> 25;
            case 16 -> 40;
            case 17 -> 15;
            case 18 -> 21;
            case 19 -> 60;
            case 20 -> 54;
            case 21 -> 47;
            case 22 -> 10;
            case 23 -> 49;
            case 24 -> 27;
            case 25 -> 35;
            case 26 -> 13;
            case 27 -> 44;
            case 28 -> 29;
            case 29 -> 53;
            case 30 -> 46;
            case 31 -> 31;
            case 32 -> 17;
            case 33 -> 18;
            case 34 -> 51;
            case 35 -> 19;
            case 36 -> 32;
            case 37 -> 16;
            case 38 -> 34;
            case 39 -> 50;
            case 40 -> 43;
            case 41 -> 6;
            case 42 -> 33;
            case 43 -> 62;
            case 44 -> 22;
            case 45 -> 38;
            case 46 -> 20;
            case 47 -> 36;
            case 48 -> 63;
            case 49 -> 39;
            case 50 -> 28;
            case 51 -> 48;
            case 52 -> 41;
            case 53 -> 56;
            case 54 -> 45;
            case 55 -> 11;
            case 56 -> 55;
            case 57 -> 58;
            case 58 -> 26;
            case 59 -> 23;
            case 60 -> 52;
            case 61 -> 4;
            case 62 -> 59;
            default -> 0;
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
        RusherhackImpl5.p[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = o;
        o[0] = "CQa\u0011P-_KcMJ9OH(\\N1IMr\u0011K5\\O(\u01a1";
        objectArray[1] = "\u0014S\\VL9\u0014SK\n@6\u000e\u0018K\u0014@#\ti\u0019O\u0018b";
        objectArray[2] = "\u001bPKuKK\u0005XQ:,J\u0014C\\`\nL";
        objectArray[3] = "(Im3}[#F||\u001cU(Mx&";
        objectArray[4] = "(\u0014\u0019<GL4\u000e\u001b`]X$\rPqYP\"\b\n<\\T7\nP\u0292";
        objectArray[5] = "!L\u0006rm%?D\u001c=\u000f98Y";
        objectArray[6] = Boolean.TYPE;
        RusherhackImpl5.p[6] = "java/lang/Boolean";
        objectArray[7] = "MCck\\\\QYa7FHAZ*&B@G_pkGDR]*\u0431";
        objectArray[8] = "\u0015\r2\u0001A|\u0019\u00053J\bt\u0005\r1\u0001l`\u0019\f\u001aCC~\u0013\f+";
        objectArray[9] = "\u0007>5\u001c(d\u001b$7@2p\u000b'|Q5c\rb!W.e\u0001\"5\u001c\tt\u001c8;\\=";
        objectArray[10] = "yjcc\u0018irer,eqab{e";
        objectArray[11] = ",Dd*CA,DsvON6\u000fshO[1~'=\u001c\u001a";
        objectArray[12] = "?&\u0000C\u001en?&\u0017\u001f\u0012a%m\u0017\u0001\u0012t\"\u001cFTE7";
        objectArray[13] = "\u0011S7\u0002@E\u000f[-M!@\u000f[.\r\u000f\\";
        objectArray[14] = ";LUV\u0017#'VW\n\r77U\u001c\u001b\t?1PFV\u0004&=\u0010T\u001d\u0004\"!LWV\u000699SS\u0016\u0001x5LUV':;]Y*\u000001LW\u0016\u00063";
        objectArray[15] = "Dj@#b6XpB\u007fx\"Hs\tn|*NvS#y.[t\t\u03c7";
        objectArray[16] = "v\u0001gh\u0005B\u0003!lg\u0014\r~9\u007f`\u001dD\u0016";
        objectArray[17] = "8\u001f\u001e**64\u0017\u001fac>(\u001f\u001d*\u0007*4\u001e<f'<8\u0004";
        objectArray[18] = "J3xUb\u001eJ3o\tn\u0011Pxo\u0017n\u0004W\t:C7G\u00005`\u001a|\u0004{`4C<";
        objectArray[19] = "[%.\f\b\u0004[%9P\u0004\u000bAn9N\u0004\u001eF\u001fk\u0017T";
        objectArray[20] = Void.TYPE;
        RusherhackImpl5.p[20] = "java/lang/Void";
        objectArray[21] = "1&K?I-1&\\cE\"+m\\}E7,\u001c\b(\u0016w";
        objectArray[22] = "+>S\u001fo\u0012q:\u0005I\u001f\u0569\u0015gUDd\u0018e2ZZeh";
        objectArray[23] = "s\u0018\u0002\\<,r\u001bP\u001eM& Y&^\u001657D\tJMv,H\u000f\u001d0t|C\u0011%";
        objectArray[24] = "r`.|\u001a\u007fq:m\"c}\"4Vx\u0005e%'?)_t(Xj#\u0001o>(?,\u001fnN";
        objectArray[25] = "v\u001e;?n}v\u000b-;\tj$\u001b=3eXp_gn2\u000fy\u001abeqax\u0003?d\t>y\u0004/0{`0^'T";
        objectArray[26] = "G2x}/1F+%|W:\u001a3'+;\bNuwvf_H.*,o\"J~!2Wo\npv49n\u0013-wL";
        objectArray[27] = ".P^p\u0018F0\u0017H\u000f\u05044w\u0014Gs\u0015L*\u0016[>";
        objectArray[28] = ";<\\($,>l]|N1R=\r*.%/?]!0\u001dmc\u0001'v`o3\n9N";
        objectArray[29] = "\u0016dN3\u0010\u0001\u001e$M%|\u0004BjWZF\u0004^qT3\u0017^O|+";
        objectArray[30] = "B\u007f\u001eW\\q\u001a(L\u0016g\u024fy{IQYh\u0012x\u0013\u0012\u0007\u0011";
        objectArray[31] = "O5!OC\u0015\u001e\u007f+X(\u0171r4wPT\u001d\niuL\u0019|Nl*[X\f\u001bc4Z(";
        objectArray[32] = "%\u001aV\b\u0018 /\u001f\u000f_{\u050aL\u0017T\u000f\u001a1<\u001cSM\u001c@";
        objectArray[33] = ",\b{3^\u000e\"\u0011%0=\u0002+\u000fAs\\\u0000&K<q\f\u000b8s\u007fqP\u00147\u0016~r\u0002VF";
        objectArray[34] = "x\u0006d&b?y\u00056d\u00135+G@$Q!!]N5q7-G\t5h`9Xj;q>:;";
        objectArray[35] = "WWW*\u007fnJR\u0007aNj\\\nB\u0007u=\no\u00006?jD\u0006Ql.g;";
        objectArray[36] = "O\n\u000fu,$LPL+U.\u000f_\r\")(\t2N50&\u001fQFu30s";
        objectArray[37] = "&\u00024L:,xKnD^1zNW\u00048/|M>Ub>q2";
        objectArray[38] = "YA\u001e\u0004[\u0000\b\u000b\u0014\u00130\u0522dGJ\u0006I\u0018\u0001FIT\u000bi\u0004\u0002\u001e\u0014\\\u001b\u001aE\bk";
        objectArray[39] = "tuJ\u00048\u0003%?@\u0013S\u0003I!C\u000e6\u00136<^\u0017oj%-F\u000e*\u001580_WS";
        objectArray[40] = "t&. bh.\"xv\u0012\u01f6J\u007f({ib:*'eh\u0012'~2)`w3x7 \u0012";
        objectArray[41] = "ua}\u001ez]}!~\b\u0016^%d^\u001afBL#y\u0015mN<vv\u000bl>";
        objectArray[42] = "4\t\\0\u001cf;LO~pk;YDc'9c\r\u001f?p:#RKh\u0002:6DO";
        Object[] objectArray2 = objectArray;
        objectArray[43] = "\u0005{~cu\u0002\u0006!==\f\u0013T&a#ai\u0003%w6s\u0000R\u007ff;\fUX!}-|\u0000W?|]";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl5.m(l, l2);
            object = o[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl5.o[n] = clazz = Class.forName(p[n]);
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
        Field field = RusherhackImpl5.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl5.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = RusherhackImpl5.m(l, l2);
        Object object = o[n];
        if (object instanceof String) {
            String string = p[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl5.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl5.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl5.g(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl5.o[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl5.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl5.o[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl5.n(270697896455099L, 0L);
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
        Method method = RusherhackImpl5.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl5.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = RusherhackImpl5.m(l, l2);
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
                clazz3 = RusherhackImpl5.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl5.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl5.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl5.o[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl5.n(270697896455099L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl5.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl5.o[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl5.n(270697896455099L, 0L);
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
            if (c == '\u00d3' || c == 'O' || c == 'T' || c == 'C') {
                field = RusherhackImpl5.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d3' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'O' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'T' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl5.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'J' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl5.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl5" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl5.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T d(Object... args) {
        return null;
    }
}

