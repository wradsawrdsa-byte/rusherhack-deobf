/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 *  org.joml.Vector3f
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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_10017;
import net.minecraft.class_11239;
import net.minecraft.class_11659;
import net.minecraft.class_11684;
import net.minecraft.class_12075;
import net.minecraft.class_151;
import net.minecraft.class_308;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_898;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.RusherhackImpl26;
import org.rusherhack.client.impl.Rusherhack$139;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$162
extends class_11239<Rusherhack$139> {
    private final class_898 method58;
    private static final long a = RusherhackImpl47.a(5077461050408771124L, -5322427598100479570L, MethodHandles.lookup().lookupClass()).a(41874148973733L);
    private static final String b;
    private static final Object[] c;
    private static final String[] d;

    @Override
    public String method_70906() {
        long l = a ^ 0x5249C3CCA9DCL;
        return RusherhackImpl26.field571(b);
    }

    @Override
    public Class<Rusherhack$139> method_70903() {
        return Rusherhack$139.class;
    }

    public Rusherhack$162(class_4597.class_4598 class_45982, class_898 class_112392) {
        Rusherhack$162 c_FDBE74 = class_112393;
        class_11239 class_112393 = class_112392;
        class_112392 = c_FDBE74;
        class_112392(class_45982);
        ((Rusherhack$162)class_112392).method58 = class_112393;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void method50(Rusherhack$139 c_C80A42, class_4587 class_45872) {
        long l = a ^ 0x77A1C141E371L;
        Rusherhack$162 c_FDBE74 = autoCloseable;
        Globals.mc.field_1773.method_71114().method_71034(class_308.class_11274.field_60028);
        AutoCloseable autoCloseable = c_C80A42.field65();
        Rusherhack$139 c_C80A422 = c_C80A42;
        Rusherhack$162 c_FDBE742 = autoCloseable;
        class_45872.method_46416(((Vector3f)c_FDBE742).x, ((Vector3f)c_FDBE742).y, ((Vector3f)autoCloseable).z);
        class_45872.method_22907((Quaternionfc)c_C80A422.field538());
        autoCloseable = c_C80A422.field498();
        class_12075 class_120752 = new class_12075();
        try {
            if (autoCloseable != null) {
                class_120752.field_63081 = autoCloseable.conjugate(new Quaternionf()).rotateY((float)Math.PI);
            }
        }
        catch (class_151 class_1512) {
            throw Rusherhack$162.a(class_1512);
        }
        autoCloseable = Globals.mc.field_1773.method_72911();
        c_FDBE74.method58.method_72976(c_C80A42.field195(), class_120752, 0.0, 0.0, 0.0, class_45872, (class_11659)((Object)((class_10017)((Object)((class_12075)((Object)((class_4587)((Object)((class_11684)autoCloseable).method_73003()))))))));
        ((class_11684)autoCloseable).method_73002();
    }

    @Override
    public float method_70907(int n, int n2) {
        int n3 = n;
        Rusherhack$162 c_FDBE74 = this;
        return (float)n3 / 2.0f;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = new Object[49];
        d = new String[49];
        Rusherhack$162.a();
        long l = a ^ 0x1B536A114B42L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00e3\u00d6 $\u001f\u0003\u0004\u0084B\u00cc\u00c7[\u00c3;^;C\u009aQ\n\u00f3L\u00b8\u0097".getBytes("ISO-8859-1"));
                b = Rusherhack$162.a(byArray3).intern();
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

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (d[n3] != null) {
            return n3;
        }
        Object object = c[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 14;
            case 1 -> 39;
            case 2 -> 59;
            case 3 -> 27;
            case 4 -> 55;
            case 5 -> 28;
            case 6 -> 11;
            case 7 -> 0;
            case 8 -> 33;
            case 9 -> 20;
            case 10 -> 58;
            case 11 -> 46;
            case 12 -> 7;
            case 13 -> 44;
            case 14 -> 25;
            case 15 -> 51;
            case 16 -> 8;
            case 17 -> 16;
            case 18 -> 62;
            case 19 -> 63;
            case 20 -> 22;
            case 21 -> 5;
            case 22 -> 19;
            case 23 -> 34;
            case 24 -> 32;
            case 25 -> 24;
            case 26 -> 36;
            case 27 -> 38;
            case 28 -> 4;
            case 29 -> 29;
            case 30 -> 40;
            case 31 -> 41;
            case 32 -> 35;
            case 33 -> 42;
            case 34 -> 60;
            case 35 -> 61;
            case 36 -> 12;
            case 37 -> 13;
            case 38 -> 1;
            case 39 -> 48;
            case 40 -> 9;
            case 41 -> 43;
            case 42 -> 53;
            case 43 -> 50;
            case 44 -> 10;
            case 45 -> 56;
            case 46 -> 23;
            case 47 -> 47;
            case 48 -> 15;
            case 49 -> 18;
            case 50 -> 6;
            case 51 -> 30;
            case 52 -> 17;
            case 53 -> 54;
            case 54 -> 57;
            case 55 -> 49;
            case 56 -> 37;
            case 57 -> 31;
            case 58 -> 21;
            case 59 -> 52;
            case 60 -> 26;
            case 61 -> 3;
            case 62 -> 45;
            default -> 2;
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
        Rusherhack$162.d[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = c;
        c[0] = ";M\u0019\u001c\u0016=9SPd\u00191 P\f\u0001\u001a";
        objectArray[1] = Float.TYPE;
        Rusherhack$162.d[1] = "java/lang/Float";
        objectArray[2] = "2mak\u0017Q2mv7\u001b^(&v)\u001bK/W!pB\u000f";
        objectArray[3] = Void.TYPE;
        Rusherhack$162.d[3] = "java/lang/Void";
        objectArray[4] = "o\u001a*\u000f\u000b_o\u001a=S\u0007PuQ=M\u0007Er i\u0014Q";
        objectArray[5] = "~W\u00004qm~W\u0017h}bd\u001c\u0017v}wcmE+*<$";
        objectArray[6] = "d7FXjZx-D\u0004pNh.\u000f\u0015tFn+UXqB{)\u000f\u0001";
        objectArray[7] = "\fwv=<v\fwaa0y\u0016<a\u007f0l\u0011M3#a.U";
        objectArray[8] = "8QrmM=:O;\u0012R3#Fg-N=9Ev";
        objectArray[9] = "?\t\b#,(?\t\u001f\u007f '%B\u001fa 2\"3M<ww`";
        objectArray[10] = "b\u0000F\u0007i\u0000b\u0000Q[e\u000fxKQEe\u001a\u007f:\u0001\u0019<";
        objectArray[11] = "*Fava\u00176\\c*{\u0003&_(;\u007f\u000b Zrvz\u000f5X(\u01c0";
        objectArray[12] = "\u0017.3Wcx\u0017.$\u000bow\re$\u0015ob\n\u0014vL?";
        objectArray[13] = "H \u001cJL,H \u000b\u0016@#Rk\u000b\b@6U\u001aP]\u0019";
        objectArray[14] = "'^f\u001aZ\u001c'^qFV\u0013=\u0015qXV\u0006:d!\u0004\u000fQ*WsGD*x\n \u0003\u0003";
        objectArray[15] = "\u0000\u000e3I\u001d3\u0002\u0010z6\u0002=\u001b\u0019&\t\u001e3\u0001\u001a";
        objectArray[16] = ":*o|N\\:*x BS ax>BF'\u0010*`\u0013\u0002a";
        objectArray[17] = Double.TYPE;
        Rusherhack$162.d[17] = "java/lang/Double";
        objectArray[18] = "sS/\u0001#'sS8]/(i\u00188C/=nij\u001ex{$";
        objectArray[19] = "\u001b-r\u0011\u000eW\u001b-eM\u0002X\u0001feS\u0002M\u0006\u00175\u000eS";
        objectArray[20] = "t\u0011u$]\u0011h\u000bwxG\u0005x\b<iC\r~\rf$N\u0014rMUf@\u0006z\u000fa";
        objectArray[21] = "\u0012q==3K\u000ek?a)_\u001ehtp-W\u0018m.=(S\rot\u00d2";
        objectArray[22] = "z\fNl'}q\u0003_#Zeb\u0004Vj";
        objectArray[23] = "Gk\f58iLd\u001dzYgGo\u0019 ";
        objectArray[24] = "\u000b(\u0014P-\u0000X9\u000f]C\\_5\nV/n\u000ewV\b}9M-RJ TH(\b1<]\n2\t\\9XPI\u0015U{BQ$\u0010P!9\b \u0012\u000b2\\\b'\u0004QC";
        objectArray[25] = "\t\\^E^B\t\\YHeM_KZN\t\u007f\r\r\u000b\u0010\\(\tN[\u0017\u000eZ^OJ[e";
        objectArray[26] = "\\M\u0017mO[\u0002\u001eL\u0000\\c\u001a\u0016\u001f{M\u000e\u001f\u0013E";
        objectArray[27] = "Q\b\\F<\u001a\u0006\tM\nW\r\u0007\r]\u001f;?UJ\u0005@lhT\u0012AB2\nV\u0000V\u001aW";
        objectArray[28] = "\b\u0017\u000e\u0000dp\b\u0017\t\r_\u007f^\u0000\n\u000b3M\fESUc\u001a\f\u0017V\u001e8tO\u0019\u0011P_";
        objectArray[29] = "\n/mq*/\fox~@\u05cd5`c\u007f&9N7zm|";
        objectArray[30] = "GOS=\u0015H\u0015@\u0006\"v\u0127{\u0016\u0005|\u001bMCHV'v";
        objectArray[31] = "\u0016AfGKgAXt\u001d3yJTlF_K\u0018\u0012=\u001e\r\u001c\u001aJ3B\u000fn_\u00125]3v\u0019Ea\u0011X\u007f\u0018Lg!YaKXc\\S XR\fKNpWGqA\u000fc](f\\_lHUl\u001dLf'\u0011m_Rr\u001eB|D_\u001cLNu\u001fX%\u001dFv\\3&NP6PV&IFl!";
        objectArray[32] = "K\u0011~FusB\u0010w@Ev@BwG\u0012&\u001a\u0017#\u0012Eq@W/A8vBC~";
        objectArray[33] = "{\u0004\u0007\rc\u0002)\u000bR\u0012\u0000\u04e3G\r\u000f\u0004<\f:\n\r\u0010mf";
        objectArray[34] = "\u0002W}+_\u001b\u0011\u0013\u007f b\u0493l\u0005np]T\u0002\u0001,6\u0001e\u0002\u0015*uS\u000b\u0006Wl)b";
        objectArray[35] = "l\u001d\bH\u001bG>\u0012]Wx\u04e2P\u0014\u0000ADI-\u0013\u0002U\u0015#";
        objectArray[36] = "\u001f\u0016 \u000e\u001cVAE{c\fnYM(\u0018\u001e\u0003\\Hr";
        objectArray[37] = "I\u001b^;p\u001d\u0017H\u0005Va%\u000f@V-rH\nE\f";
        objectArray[38] = "\u001b\u000fephRI\u00000o\u000b\u01e2'Rn>h\nU\u001768w6";
        objectArray[39] = "E\u0006&\u0013\u0019l\u0016\u0017=\u001ew0\u0011\u001b8\u0015\u001b\u0002F]iJHUA\u001f=\u0019Ll\u0005\bf\u0016wo\u0015\u001fb\u0003\u0012o\u0012\t8r";
        objectArray[40] = "Sfw{|/U&bt\u0016(l(o&h1\u0007'h|jA\\g)af*S`sc\u0016";
        objectArray[41] = "y\u0010!\u0016\u0017N.\u00110Z|Y/\u0015 O\u0010k}Rx\u0010F<x\u00008\u0012\rYx\u0007.H|";
        objectArray[42] = "n2:Idb<?&\n\u0014tfc8ZC$?6f\u0006\u0014s;h#Fl!6t`";
        objectArray[43] = "qT%-\u0014\u0014vV1|~\u0013\u007fI4m\u00138\u0018J9)\u0005\nuO<s~\u0000yMa{\u0003\u0007{Y0\u0011";
        objectArray[44] = "H%#.Q9O'7\u007f;/F\"9oT-])[{Z<\u001d.&|X(LD2sCxK95qW)!";
        objectArray[45] = "%jk I\\,pw>yH(`s1.\u001fv2,]BM-a,7BM*l";
        objectArray[46] = "gfPd6\"x/QyR&aW\\a.>:-U{2 ";
        objectArray[47] = "3AD{\u0001ZpO\u00035fQaV\u0018n\nc3\u0013@2Z4e\u0016\u001ev\u0016L7\u001b\u00025f\u000eeRBx\u0003\u000ebD\u0018\t";
        Object[] objectArray2 = objectArray;
        objectArray[48] = "\u00028ly\r\u0006\u0004xyvg\u04c1=zkt\u0016\u000bY(d!\th\u0004'u|\tQW6nqgRT>1l\u0002RS(k\u001d";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$162.a(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$162.c[n] = clazz = Class.forName(d[n]);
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
        Field field = Rusherhack$162.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$162.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$162.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$162.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$162.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$162.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$162.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$162.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$162.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$162.b(1664737678611866L, 0L);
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
        Method method = Rusherhack$162.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$162.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$162.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = d[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$162.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$162.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$162.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$162.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$162.b(1664737678611866L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$162.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$162.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$162.b(1664737678611866L, 0L);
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
            if (c == '\u00dd' || c == '\u00ed' || c == '\u00e2' || c == '\u00c6') {
                field = Rusherhack$162.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dd' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ed' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$162.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'O' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '$' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$162.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$162" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$162.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

