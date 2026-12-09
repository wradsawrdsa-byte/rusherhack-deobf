/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_265;
import org.rusherhack.client.GlobalsImpl11;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class GlobalsImpl6
implements Globals {
    private static final long a = RusherhackImpl47.a(6329772787633122744L, -8497827281099175287L, MethodHandles.lookup().lookupClass()).a(144776894277873L);
    private static final Object[] b = new Object[53];
    private static final String[] c = new String[53];

    @Deprecated
    public static boolean field501(class_2338 object) {
        Object object2;
        block5: {
            class_2338 class_23382;
            long l;
            block6: {
                l = a ^ 0x3C33C7C322A9L;
                int n = GlobalsImpl11.invoke132();
                class_23382 = object;
                object = GlobalsImpl6.a("M", (Object)GlobalsImpl6.a("M", (Object)GlobalsImpl6.a("m", (long)-2350065239848358850L, (long)l), (long)-2350209764256859418L, (long)l), (Object)GlobalsImpl6.a("\u00da", (Object)Globals.mc, (long)-2347054562200981426L, (long)l), (Object)class_23382, (long)-2350347154934810660L, (long)l);
                try {
                    try {
                        object2 = ((class_265)object).method_1110();
                        if (n != 0) break block5;
                        if (object2) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw GlobalsImpl6.a(class_1512);
                    }
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw GlobalsImpl6.a(class_1513);
                }
            }
            object2 = GlobalsImpl6.a("\u00da", (Object)Globals.mc, (long)-2347054562200981426L, (long)l).isHovered(null, ((class_265)object).method_1096(class_23382.method_10263(), class_23382.method_10264(), class_23382.method_10260()));
        }
        return object2;
    }

    @Deprecated
    public static boolean string64(class_2338 object) {
        int n;
        block25: {
            int n2;
            Object class_23382;
            int n3;
            block24: {
                int n4;
                block23: {
                    long l = a ^ 0x368921C30008L;
                    n3 = GlobalsImpl11.invoke132();
                    class_23382 = object;
                    try {
                        try {
                            n4 = GlobalsImpl6.string11((class_2338)class_23382);
                            if (n3 != 0) break block23;
                            if (n4 == 0) break block24;
                        }
                        catch (class_151 class_1512) {
                            throw GlobalsImpl6.a(class_1512);
                        }
                        n4 = 3 & 4;
                    }
                    catch (class_151 class_1513) {
                        throw GlobalsImpl6.a(class_1513);
                    }
                }
                return n4 != 0;
            }
            class_2350[] class_2350Array = class_2350.values();
            int n5 = class_2350Array.length;
            n = n2 = 3 & 4;
            while (n < n5) {
                block26: {
                    boolean bl;
                    block27: {
                        object = class_2350Array[n2];
                        object = ((class_2338)class_23382).method_10081(((class_2350)object).method_62675());
                        try {
                            block28: {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            n = Globals.mc.field_1687.method_22347((class_2338)object);
                                                            if (n3 != 0) break block25;
                                                            if (n3 != 0) continue;
                                                        }
                                                        catch (class_151 class_1514) {
                                                            throw GlobalsImpl6.a(class_1514);
                                                        }
                                                        if (n == 0) {
                                                        }
                                                        break block26;
                                                    }
                                                    catch (class_151 class_1515) {
                                                        throw GlobalsImpl6.a(class_1515);
                                                    }
                                                    n = GlobalsImpl6.field501((class_2338)object) ? 1 : 0;
                                                    if (n3 != 0) continue;
                                                }
                                                catch (class_151 class_1516) {
                                                    throw GlobalsImpl6.a(class_1516);
                                                }
                                                if (n != 0) {
                                                }
                                                break block26;
                                            }
                                            catch (class_151 class_1517) {
                                                throw GlobalsImpl6.a(class_1517);
                                            }
                                            bl = Globals.mc.field_1687.method_8320((class_2338)class_23382).method_45474();
                                            if (n3 != 0) break block27;
                                        }
                                        catch (class_151 class_1518) {
                                            throw GlobalsImpl6.a(class_1518);
                                        }
                                        if (bl) break block28;
                                    }
                                    catch (class_151 class_1519) {
                                        throw GlobalsImpl6.a(class_1519);
                                    }
                                    if (n3 == 0) break block26;
                                }
                                catch (class_151 class_15110) {
                                    throw GlobalsImpl6.a(class_15110);
                                }
                            }
                            bl = true;
                        }
                        catch (class_151 class_15111) {
                            throw GlobalsImpl6.a(class_15111);
                        }
                    }
                    return bl;
                }
                n = ++n2;
            }
            n = 0;
        }
        return n != 0;
    }

    @Deprecated
    public static class_1657 string146(class_1297 class_12972) {
        long l = a ^ 0x3E58D9346A74L;
        return GlobalsImpl6.a("\u00d5", (Object)class_12972, (float)-1.0f, (long)-7512928407478585319L, (long)l);
    }

    @Deprecated
    public static boolean string11(class_2338 class_23382) {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x16C3B78FC256L;
                int n = GlobalsImpl11.invoke132();
                try {
                    try {
                        bl = Globals.mc.field_1687.method_8320(class_23382).method_45474();
                        if (n != 0) break block5;
                        if (!bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw GlobalsImpl6.a(class_1512);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw GlobalsImpl6.a(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

    @Deprecated
    public static class_1657 method21(class_1297 class_12972, float f) {
        long l = a ^ 0x2C46A9567905L;
        float f2 = f;
        class_1297 class_12974 = class_12972;
        return Globals.mc.field_1687.method_8604(class_12974.method_23317(), class_12974.method_23318(), class_12974.method_23321(), f2, class_12973 -> {
            boolean bl;
            block5: {
                block6: {
                    long l = a ^ 0x5E93F6E3B984L;
                    int n = GlobalsImpl11.string19();
                    class_1297 class_12974 = class_12974;
                    class_12974 = class_12973;
                    class_12973 = class_12974;
                    try {
                        try {
                            bl = class_12974.equals(class_12973);
                            if (n == 0) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw GlobalsImpl6.a(class_1512);
                        }
                        return (4 ^ 5) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw GlobalsImpl6.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        });
    }

    @Deprecated
    public static List<class_2338> A(class_2338 class_23382, float f) {
        int n;
        long l = a ^ 0x59A798E719A4L;
        class_2338 class_23383 = class_23382;
        ArrayList<class_2338> arrayList = new ArrayList<class_2338>();
        class_2338 class_23384 = class_23383;
        int n2 = class_23384.method_10263();
        int n3 = class_23384.method_10260();
        int n4 = GlobalsImpl11.invoke132();
        int n5 = n = n2 - (int)f;
        block6: while ((float)n5 <= (float)n2 + f) {
            int n6 = n3 - (int)f;
            while (true) {
                int n7;
                block9: {
                    try {
                        try {
                            try {
                                if (!((float)n6 <= (float)n3 + f)) break;
                                float f2 = f;
                                double d = (double)((n2 - n) * (n2 - n) + (n3 - n7) * (n3 - n7)) - (double)(f2 * f2);
                                n5 = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
                                if (n4 != 0) continue block6;
                            }
                            catch (class_151 class_1512) {
                                throw GlobalsImpl6.a(class_1512);
                            }
                            if (n4 != 0) continue;
                        }
                        catch (class_151 class_1513) {
                            throw GlobalsImpl6.a(class_1513);
                        }
                        if (n5 < 0) {
                        }
                        break block9;
                    }
                    catch (class_151 class_1514) {
                        throw GlobalsImpl6.a(class_1514);
                    }
                    class_2338 class_23385 = new class_2338(n, class_23383.method_10264(), n7);
                    arrayList.add(class_23385);
                }
                n6 = ++n7;
            }
            n5 = ++n;
        }
        return arrayList;
    }

    static {
        GlobalsImpl6.b();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (c[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 52;
            case 1 -> 55;
            case 2 -> 62;
            case 3 -> 51;
            case 4 -> 53;
            case 5 -> 58;
            case 6 -> 11;
            case 7 -> 41;
            case 8 -> 40;
            case 9 -> 59;
            case 10 -> 42;
            case 11 -> 16;
            case 12 -> 45;
            case 13 -> 1;
            case 14 -> 12;
            case 15 -> 38;
            case 16 -> 48;
            case 17 -> 13;
            case 18 -> 47;
            case 19 -> 30;
            case 20 -> 7;
            case 21 -> 20;
            case 22 -> 25;
            case 23 -> 54;
            case 24 -> 34;
            case 25 -> 0;
            case 26 -> 9;
            case 27 -> 39;
            case 28 -> 61;
            case 29 -> 57;
            case 30 -> 18;
            case 31 -> 28;
            case 32 -> 23;
            case 33 -> 31;
            case 34 -> 22;
            case 35 -> 46;
            case 36 -> 5;
            case 37 -> 4;
            case 38 -> 50;
            case 39 -> 29;
            case 40 -> 21;
            case 41 -> 35;
            case 42 -> 15;
            case 43 -> 49;
            case 44 -> 32;
            case 45 -> 33;
            case 46 -> 43;
            case 47 -> 6;
            case 48 -> 19;
            case 49 -> 56;
            case 50 -> 60;
            case 51 -> 37;
            case 52 -> 63;
            case 53 -> 24;
            case 54 -> 26;
            case 55 -> 36;
            case 56 -> 8;
            case 57 -> 27;
            case 58 -> 10;
            case 59 -> 2;
            case 60 -> 44;
            case 61 -> 17;
            case 62 -> 3;
            default -> 14;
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
        GlobalsImpl6.c[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = b;
        b[0] = "KLy%h\u0006KLnyd\tQ\u0007ngd\u001cVv;8=";
        objectArray[1] = "S>\bvq\u0005S>\u001f*}\nIu\u001f4}\u001fN\u0004Nk/T";
        objectArray[2] = "\u0017X_3\u0006\f\u0017XHo\n\u0003\r\u0013Hq\n\u0016\nb\u0019+SU";
        objectArray[3] = "7+0\u001a\u001d\u0004+12F\u0007\u0010;2yW\u0003\u0018=7#\u001a\u03dc";
        objectArray[4] = Boolean.TYPE;
        GlobalsImpl6.c[4] = "java/lang/Boolean";
        objectArray[5] = "<4\\\u00162u<4KJ>z&\u007fKT>o!\u000e\u001a\u000bj,";
        objectArray[6] = "ov%\u0000F9YS%\u0000QeU\\?KQ{UI8:\u0000$\u0001\np";
        objectArray[7] = "@}]|bJ\\g_ x^Ld\u00141|VJaN|\u0456";
        objectArray[8] = Integer.TYPE;
        GlobalsImpl6.c[8] = "java/lang/Integer";
        objectArray[9] = "\u0006gDUFe\u0006gS\tJj\u001c,S\u0017J\u007f\u001b]\u0002H\u0013>";
        objectArray[10] = "}7Q\u00153\\}7FI?Sg|FW?F`\r\u0014\u000eo";
        objectArray[11] = "(\u0004Vd30(\u0004A8??2OA&?*5>\u0011{n";
        objectArray[12] = "d_Ze\u0003\u0001xEX9\u0019\u0015hF\u0013(\u001d\u001dnCIe\u0010\u0004b\u0003z'\u001e\u0016jAN";
        objectArray[13] = "xP,\u001cW\u000ffX6S5\u0013aE";
        objectArray[14] = "Ao2O4>J`#\u0000U0Ak'Z";
        objectArray[15] = "8ME8\u0000}8MRd\fr\"\u0006Rz\fg%w\u0000$T#";
        objectArray[16] = Float.TYPE;
        GlobalsImpl6.c[16] = "java/lang/Float";
        objectArray[17] = "eW\"]k1eW5\u0001g>\u007f\u001c5\u001fg+xmgE3o";
        objectArray[18] = "\u0017\u0002,kCY\u0017\u0002;7OV\rI;)OC\n8jw\u001a\u0006";
        objectArray[19] = ":Y\u0007?(@:Y\u0010c$O \u0012\u0010}$Z'cA#q\u0011";
        objectArray[20] = "\u001c*77\u0014N\u001c* k\u0018A\u0006a u\u0018T\u0001\u0010q/L";
        objectArray[21] = Double.TYPE;
        GlobalsImpl6.c[21] = "java/lang/Double";
        objectArray[22] = "S#,\u000f\u001d~S#;S\u0011qIh;M\u0011dN\u0019i\u0018B%";
        objectArray[23] = "M\u001bu(kzS\u0013og#zI\u0019w *a\t*q,!fD\u001bw,";
        objectArray[24] = "\u0012Id\bjPAOl\u0012\u0011\u04fb(\bt\fi\u0001E\u000fe\u001b`a\u0013\t!\u0007 \\V\u0000yJ\u0011";
        objectArray[25] = "\t\u001cZ4\u000eKW\u0016\u00032a\u010f4\u001b\u00036\r\u0005W@\u0016t\f5";
        objectArray[26] = "dVgB5Z&ZgWYI6@qH\"7cC5XcQ.Z=FY";
        objectArray[27] = "Q1%~lmV 2w\fe\u0005'<a`WQcf84\u0000U<%j<c\u000e)gk\f";
        objectArray[28] = "vD\u007f\u001d\u0012WfS9\u000e|NvQc\u0011\u0010|\"\u00152H|FaM>\u000b\u0003JeUav\u0011Q{\u0010~\t\u001dUcO\u0003\u001b\u0006K&P|\u0017\u0002Sy-n\u001f\u0000@uQ~\bFS\u001b";
        objectArray[29] = "^\u0014l5:\u0006\f\bej\u0005\u0016N\u0014uk~{\u0006\u0013{ed\u0016\f\u0000v2\u0005@\u000fVn>8\u0005\u0006\u000e#\u000f";
        objectArray[30] = "#\u0015s\u0010@uuKr\u0014p+w\u000f,\u0013\u001c\u0019&NpKLN!Ks\u0006AsdB+Kp";
        objectArray[31] = "S]\u0006w{%\u0012C\u00117Eu\rB\u001e+\u0012\"R\u001fEG'c\u0015\u0010\u0004*)jP";
        objectArray[32] = "\u0011q$ir(\u0006~u%\u001f5\u0010<u2s\u0007L}+i\u001fi\u001b\u007fqe$?E~uU";
        objectArray[33] = "T\u0001O[.+Z\b\nd5+J\u0019Q\b\u0007v\rC\u000edi,O\u0001V\tn=X\b6]6yRI\r\u000bhxVy";
        objectArray[34] = "C\u0012cb$]DO`bOSI\u001cnw\u0018\u0004\u0010L6#OQ\u0019@6v7F\u0016\u0011z";
        objectArray[35] = ")</\u0001VZ{ &^iB-=?\\\u0005pzzd\u0002V'-;?\u0006\u0014X!?'Yi";
        objectArray[36] = "(Ru}ltvX,{\u0003\u054c\u0015U,\u007fo:v\u000e9=n\n";
        objectArray[37] = "JRkJ{IMC|C\u001bA\u001eDrUwsJ\u0000*\u0002\"$MZhC%K\rDnO\u001b\u001d\u0019AjRv\u001a\bVc2";
        objectArray[38] = "p\u000eWv#]$\u0004\rtFJ-\u0005h8<D+\b\u00052/I|iS1yQpT\u00168!\u001cA";
        objectArray[39] = "uK{,q\u001drZl%\u0011\u0015!]b3}'u\u00198j*pqF{8!\u0013*S99\u0011";
        objectArray[40] = "kyV\rT\u001a8\u007f^\u0017/BQ>GLPA,bL\tP+nj\u0010\u000fEV2aU\u000f/";
        objectArray[41] = "(\u0004cBliz\u0018j\u001dSq,\u0005s\u001f?C{B(Ac\u0014,\u0003sE.k \u0007k\u001aS";
        objectArray[42] = ">\u0012_\u000e\u0015{0\u001b\u001a1\u000e{ \nA]<,fQ\u001a\u000ek/6\u0013^Q\u0006('\u0004W1P.c\u0018\u0017\f\u0015';U&";
        objectArray[43] = "2rZbyx<{\u001f]bx,jD1P%n3\u001a]nh 0\u001c <t)o#0ni;d_ y/(\n\u0018e8ga7]l`*P";
        objectArray[44] = "4\u00104\u0012#Pg\u0016<\bX\u0160\u000eQ$\u0016 \u0001cV5\u0001)a5Pq\u001di\\pY)PX";
        objectArray[45] = "V\u0019i\\FsF\u000e/O(jV\fuPDX\u0002I,\u000f(4\u0003Og\u0006\u0015q\n\u0017*7";
        objectArray[46] = "\u0002wy.\u0002,T)x*2rVm&-^@\u0001/|p\n\u0017Uw7:X(\u0003(,72.Qh>*_)@\u007f7J_~Gz(6Oi\u0001iF";
        objectArray[47] = "6Z\u0018S4/e\\\u0010IO\u01c8\fK\u001f^u!q\u0019\u0003W*\u001efM\u0003U%o`^\u000fJOu4\u001d\u0013A(~kH\u001d.";
        objectArray[48] = "\rW~z\u0000\u0011Z\\|xd\u000bV6*j\u0018^\u0003\bkt\u000f\u001e";
        objectArray[49] = "\tdBU\fe[xK\n3}\reR\b_OZ\"\tU\n\u0018\rcRRNg\u0001gJ\r3";
        objectArray[50] = "5t&\u0004\u0017\u000ewx&\u0011{\u0006cz-\u0004\u001740<s\\Fc0d7\u0012E\fpz1\u001e{";
        objectArray[51] = "O~ \u0018r,Awe'i,Qf>K[q\u0013>e'a;M;$Xm?UdYJv!\u0010{&Fr9O\u00064]l|Py8Yt#-k#G1<Rg'_nABh5\u001c3 Pk<_\f*\u00159(Hk!Jl&'";
        Object[] objectArray2 = objectArray;
        objectArray[52] = "|)&XuG{81Q\u0015O(??Gy}|{e\u001e)*x$&L%I#1dM\u0015";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = GlobalsImpl6.e(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                GlobalsImpl6.b[n] = clazz = Class.forName(c[n]);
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
        Field field = GlobalsImpl6.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = GlobalsImpl6.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = GlobalsImpl6.e(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = GlobalsImpl6.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = GlobalsImpl6.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = GlobalsImpl6.c(clazz3, string2, clazz2)) != null) {
                    GlobalsImpl6.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = GlobalsImpl6.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        GlobalsImpl6.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = GlobalsImpl6.f(992115374120177L, 0L);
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
        Method method = GlobalsImpl6.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = GlobalsImpl6.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = GlobalsImpl6.e(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = c[n];
                int n3 = string2.indexOf(8);
                clazz3 = GlobalsImpl6.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = GlobalsImpl6.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = GlobalsImpl6.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        GlobalsImpl6.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = GlobalsImpl6.f(992115374120177L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = GlobalsImpl6.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        GlobalsImpl6.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = GlobalsImpl6.f(992115374120177L, 0L);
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
            if (c == '\u00da' || c == 'T' || c == 'm' || c == '\u00e8') {
                field = GlobalsImpl6.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00da' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'T' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'm' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = GlobalsImpl6.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'M' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = GlobalsImpl6.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/GlobalsImpl6" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(GlobalsImpl6.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
}

