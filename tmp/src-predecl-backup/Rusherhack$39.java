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
import net.minecraft.class_151;
import org.rusherhack.client.impl.Rusherhack$6;
import org.rusherhack.client.impl.Rusherhack$32;
import org.rusherhack.client.impl.Rusherhack$103;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$208;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$39 {
    public final /* synthetic */ Rusherhack$32 field61;
    public Rusherhack$103 field313;
    public Rusherhack$103 invoke68;
    public double field338;
    public double invoke97;
    private static final long a = RusherhackImpl47.a(4030606452639918104L, 3755243937229489426L, MethodHandles.lookup().lookupClass()).a(10576539130632L);
    private static final Object[] b = new Object[43];
    private static final String[] c = new String[43];

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void string21(long l, float f) {
        Rusherhack$39 c_418E7C;
        Rusherhack$39 c_418E7C2;
        float f2;
        block23: {
            double d;
            block21: {
                Setting[] settingArray;
                block22: {
                    block19: {
                        double d2;
                        block20: {
                            block17: {
                                double d3;
                                block18: {
                                    long l2 = a ^ 0x701453840B4L;
                                    settingArray = Rusherhack$6.invoke63();
                                    f2 = f;
                                    c_418E7C2 = this;
                                    try {
                                        try {
                                            double d4 = c_418E7C2.field313.field508 - 0.0;
                                            d = d4 == 0.0 ? 0 : (d4 < 0.0 ? -1 : 1);
                                            if (settingArray == null) break block17;
                                            if (d >= 0) break block18;
                                        }
                                        catch (class_151 class_1512) {
                                            throw Rusherhack$39.a(class_1512);
                                        }
                                        c_418E7C2.field313.field508 = 1000.0;
                                    }
                                    catch (class_151 class_1513) {
                                        throw Rusherhack$39.a(class_1513);
                                    }
                                }
                                d = (d3 = c_418E7C2.field313.field293 - 0.0) == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1);
                            }
                            try {
                                try {
                                    if (settingArray == null) break block19;
                                    if (d >= 0) break block20;
                                }
                                catch (class_151 class_1514) {
                                    throw Rusherhack$39.a(class_1514);
                                }
                                c_418E7C2.field313.field293 = 1000.0;
                            }
                            catch (class_151 class_1515) {
                                throw Rusherhack$39.a(class_1515);
                            }
                        }
                        d = (d2 = c_418E7C2.field313.field508 - 1000.0) == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                    }
                    try {
                        try {
                            if (settingArray == null) break block21;
                            if (d <= 0) break block22;
                        }
                        catch (class_151 class_1516) {
                            throw Rusherhack$39.a(class_1516);
                        }
                        c_418E7C2.field313.field508 = 0.0;
                    }
                    catch (class_151 class_1517) {
                        throw Rusherhack$39.a(class_1517);
                    }
                }
                try {
                    c_418E7C = c_418E7C2;
                    if (settingArray == null) break block23;
                    double d5 = c_418E7C.field313.field293 - 1000.0;
                    d = d5 == 0.0 ? 0 : (d5 > 0.0 ? 1 : -1);
                }
                catch (class_151 class_1518) {
                    throw Rusherhack$39.a(class_1518);
                }
            }
            try {
                if (d > 0) {
                    c_418E7C2.field313.field293 = 0.0;
                }
            }
            catch (class_151 class_1519) {
                throw Rusherhack$39.a(class_1519);
            }
            l = System.currentTimeMillis() - l;
            c_418E7C = c_418E7C2;
        }
        double d = c_418E7C.field338 / 50.0 * (double)l;
        c_418E7C.field313 = new Rusherhack$103(c_418E7C2.field313.field508 % 1001.0, c_418E7C2.field313.field293 % 1001.0);
        c_418E7C.field313 = c_418E7C2.field313.N(c_418E7C2.invoke68.invoke63(d));
        c_418E7C.field338 = MathUtils.interpolate(c_418E7C.invoke97, c_418E7C2.field338, f2);
    }

    public void invoke130(int n, int n2, float f) {
        Rusherhack$39 c_418E7C;
        block6: {
            Rusherhack$39 c_418E7C2;
            block7: {
                long l = a ^ 0x35F2B4201B19L;
                Setting[] settingArray = Rusherhack$6.invoke63();
                int n3 = n;
                c_418E7C2 = this;
                try {
                    c_418E7C = c_418E7C2;
                    if (settingArray == null) break block6;
                    if (((Rusherhack$208)((Object)c_418E7C.field61.field395.getValue())).equals((Object)Rusherhack$208.REPEL)) {
                    }
                    break block7;
                }
                catch (class_151 class_1512) {
                    throw Rusherhack$39.a(class_1512);
                }
                Rusherhack$39 c_418E7C3 = c_418E7C2;
                Rusherhack$103 c_942C49 = c_418E7C2.field61.field119(c_418E7C3.field313);
                double d = c_942C49.field508;
                double d2 = c_942C49.field293;
                d = (double)n3 - d;
                d2 = (double)n2 - d2;
                double d3 = c_418E7C3.field61.field119(c_418E7C2.field313).string153(new Rusherhack$103(n3, n2));
                try {
                    double d4;
                    if (d4 > (double)((Float)c_418E7C2.field61.field128.getValue()).floatValue()) {
                        Rusherhack$39 c_418E7C4 = c_418E7C2;
                        c_418E7C4.string21(c_418E7C4.field61.field597, f);
                        return;
                    }
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$39.a(class_1513);
                }
                Rusherhack$103 c_942C492 = new Rusherhack$103(d / d3, d2 / d3).invoke63(-1.0);
                c_418E7C2.field338 *= (double)((Float)c_418E7C2.field61.field634.getValue()).floatValue();
                c_418E7C2.invoke68 = c_942C492;
            }
            c_418E7C = c_418E7C2;
        }
        c_418E7C.string21(c_418E7C.field61.field597, f);
    }

    public Rusherhack$39 method51(double d) {
        long l = a ^ 0x236EC94966B0L;
        this.invoke97 = d;
        return this;
    }

    public Rusherhack$39 field325(Rusherhack$103 object) {
        long l = a ^ 0x266E2756196AL;
        Rusherhack$39 c_418E7C = object2;
        Object object2 = object;
        object = c_418E7C;
        ((Rusherhack$39)object).invoke68 = object2;
        return object;
    }

    public Rusherhack$39(Rusherhack$32 c_374F11, Rusherhack$103 object) {
        long l = a ^ 0x41D6C02E2AD3L;
        Rusherhack$39 c_418E7C = object2;
        Object object2 = object;
        object = c_418E7C;
        ((Rusherhack$39)object).field61 = c_374F11;
        object();
        ((Rusherhack$39)object).field313 = object2;
    }

    static {
        Rusherhack$39.a();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int a(long l, long l2) {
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
            case 0 -> 39;
            case 1 -> 25;
            case 2 -> 29;
            case 3 -> 37;
            case 4 -> 58;
            case 5 -> 43;
            case 6 -> 48;
            case 7 -> 13;
            case 8 -> 1;
            case 9 -> 46;
            case 10 -> 6;
            case 11 -> 12;
            case 12 -> 56;
            case 13 -> 63;
            case 14 -> 20;
            case 15 -> 42;
            case 16 -> 38;
            case 17 -> 36;
            case 18 -> 23;
            case 19 -> 2;
            case 20 -> 59;
            case 21 -> 45;
            case 22 -> 5;
            case 23 -> 16;
            case 24 -> 62;
            case 25 -> 21;
            case 26 -> 17;
            case 27 -> 35;
            case 28 -> 0;
            case 29 -> 8;
            case 30 -> 54;
            case 31 -> 49;
            case 32 -> 55;
            case 33 -> 14;
            case 34 -> 7;
            case 35 -> 31;
            case 36 -> 9;
            case 37 -> 52;
            case 38 -> 27;
            case 39 -> 19;
            case 40 -> 44;
            case 41 -> 3;
            case 42 -> 15;
            case 43 -> 40;
            case 44 -> 50;
            case 45 -> 28;
            case 46 -> 4;
            case 47 -> 41;
            case 48 -> 53;
            case 49 -> 33;
            case 50 -> 47;
            case 51 -> 30;
            case 52 -> 51;
            case 53 -> 18;
            case 54 -> 57;
            case 55 -> 11;
            case 56 -> 24;
            case 57 -> 26;
            case 58 -> 32;
            case 59 -> 10;
            case 60 -> 22;
            case 61 -> 60;
            case 62 -> 61;
            default -> 34;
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
        Rusherhack$39.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "K\u001b\u001c#eVW\u0001\u001e\u007f\u007fBG\u0002Un{JA\u0007\u000f#~NT\u0005U\u039a";
        objectArray[1] = "a\u0007\u0011\nG|}\u001d\u0013V]hm\u001eXGY`k\u001b\u0002\n\\d~\u0019X\u0540";
        objectArray[2] = Double.TYPE;
        Rusherhack$39.c[2] = "java/lang/Double";
        objectArray[3] = "nh\u0019k\b^rr\u001b7\u0012JbqP&\u0015Yd4\u000b1\u0013Gr43$\u000eCTn\u0017)\t";
        objectArray[4] = "?'9\u0017c\b4((X\u001e\u001d&2*\u001b";
        objectArray[5] = Long.TYPE;
        Rusherhack$39.c[5] = "java/lang/Long";
        objectArray[6] = "\u0002\u0000\\!W\u0004\u0002\u0000K}[\u000b\u0018KKc[\u001e\u001f:\u0019:\u000b";
        objectArray[7] = "5\u0004UH>-)\u001eW\u0014$99\u001d\u001c\u0005 1?\u0018FH%5*\u001a\u001c\u023f";
        objectArray[8] = "j!;yCdC\u0018'cA8Y\f7`\n)^\u001f1%W/E\u0019=eCdb\b \u007fM$VV";
        objectArray[9] = ";\tdu\t.'\u0013f)\u0013:7\u0010-8\u001721\u0015wu\u00126$\u0017-\u0091";
        objectArray[10] = "@_\u001d,\u0012A\\E\u001fp\bULFTa\u000fFJ\u0003\tg\u0014@FC\u001d,%ZZ@)g\u0014@FC\u001d";
        objectArray[11] = "rC\u0007\u0006=}nY\u0005Z'i~ZNK zx\u001f\u0013M;|t_\u0007\u0006\u001cmiE\tF(";
        objectArray[12] = "Z\u000bq\u000eieQ\u0004`A\bkZ\u000fd\u001b";
        objectArray[13] = "Nxm)\u0006*Rbou\u001c>Ba$d\u001b-D$yb\u0000+Hdm):*Lhou':U~ci\u0013";
        objectArray[14] = Float.TYPE;
        Rusherhack$39.c[14] = "java/lang/Float";
        objectArray[15] = Void.TYPE;
        Rusherhack$39.c[15] = "java/lang/Void";
        objectArray[16] = "\u007fWhCM\u0000cMj\u001fW\u0014sN!\u000eS\u001cuK{CV\u0018`I!\u044c";
        objectArray[17] = "v_A\u0016rk}PPY\u001aks_C";
        objectArray[18] = Boolean.TYPE;
        Rusherhack$39.c[18] = "java/lang/Boolean";
        objectArray[19] = "l:-\u001a5\u0017| )b\u0370i>;1\t;\u0015a1\u007f^";
        objectArray[20] = "n=\u0019s\u0004M.-_t{\u00132-\u000b4\u0003\u001508\u001a#{K%.\r\u007f\u0007\u0014/`ZNB\u0003+:W2\u001d\temfw\n\r?`\u001a(\u0000ChQ_?\u0004\u0019e-\u00005JNT";
        objectArray[21] = "hy\u00046Uv8\u007f\u001f-4\u03c6V8MyH&gh\u00146\u000b";
        objectArray[22] = "\"w\nv3\u00182m\u000e\u000e\u046efpv\u0016e=\u001a/|X2";
        objectArray[23] = "^\u0004(A\u0015:\u000eZ8\u0011x\u0220g\u00072Q\u0013o\u001bX8\u001fD";
        objectArray[24] = "ctx\u0016\u00073ilx\u0001hh$qk\u0014\u000e\u007f\u0005jt\u0014-b=op\u0002h8$prB\u001a{<f-y";
        objectArray[25] = "l\u0003]on\u0018<\u0005Ft\u000f\u0549RFPdlL \u0005Hr3";
        objectArray[26] = "\u0003\\^!\u0018\u0003X\u0019V#tWQ\\d,\u0010EQ \n:\u0005\u0002V[DuKS<";
        objectArray[27] = "\u001efl\u0007C}N8|W.\u048f'ev\u0017E([:|Y\u0012";
        objectArray[28] = "y\u0012en\u0015Ii\ba\u0016C7.\f=sU\tm\u0005bu*\u000b|Yci\u0014Hu\u0006e\u0016";
        objectArray[29] = "s~A\u0014L&#xZ\u000f-\u0126M1^\u000bS\"-pX[N";
        objectArray[30] = "\u0002\u0010\\jWi\\\u0001\\g*\u0291>S\u001edC{F\\Vo\u0010\u0012";
        objectArray[31] = "T\rBd\u0003hD\u0017F\u001c\u0103\u0016\u0004\u0000Z\u007f\u0007dG\u0018L <'O\r\u0019|\u0004/\u000fBP\u001cUkVD^$].\u0005\u001a!";
        objectArray[32] = "@\rV#\u0019s\u0010SFst\u0294y\u000eL3\u001f&\u0005QF}H\u0017@\rV#\u0019s\u0010SFst";
        objectArray[33] = "SQ\rU\t-CK\t-\u02a9S\u0001\u001b\u0005B[7QE\u0015\u0012";
        objectArray[34] = "wOCP\\\u001cgUG(\u02c9b%\u0005KG\u000e\u0006u[[\u0017";
        objectArray[35] = "\u007fM;gl\u0003/K |\r\u051bA\u0002$xs\u0007!C\"(n";
        objectArray[36] = "u4Y\rsL%jI]\u001e\u0568L7\b\tqE(gV\u0019!(u\u007fM\t/T*u\u0003^\u001e";
        objectArray[37] = "m=\n\u0018\u0011\u0017=c\u001aH|5T>[\u001c\u0013\u001e0n\u0005\fCsm=\n\u0018\u0011\u0017=c\u001aH|";
        objectArray[38] = "W>\f\u0013`\u0013OkM\u001a\u0006vp\nq2\u0006FQbY\u00109^\u0004#P";
        objectArray[39] = "RNM+#\u0017VH[(QE]\u0011]7\u000fB]\u000bYK`[INTsh\u001b\u0006\u00074";
        objectArray[40] = "\u0006<S\u000bZ\u0012V:H\u0010;\u012e8{\u0019\u0010T\u0010\\+G\u0000\u0004}\u0001xH\u0014V\u0019Q&XD;";
        objectArray[41] = "\u0002\u0000\bhe\"\u0012\u001a\f\u0010\u00ac\\W\u000e\u001b`;3\u0007\b\u0000{";
        Object[] objectArray2 = objectArray;
        objectArray[42] = "N;\n9d\u000eVnK0\u0002\\]*S8y1\u0014(KfhJZg\u00057\u0002ZC3_,a[\u0014i]\\";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$39.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$39.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$39.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$39.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$39.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$39.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$39.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$39.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$39.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$39.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$39.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$39.b(905424619144008L, 0L);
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
        Method method = Rusherhack$39.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$39.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$39.a(l, l2);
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
                clazz3 = Rusherhack$39.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$39.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$39.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$39.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$39.b(905424619144008L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$39.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$39.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$39.b(905424619144008L, 0L);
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
            if (c == '\u00c4' || c == 'W' || c == '\u00e6' || c == '\u00ca') {
                field = Rusherhack$39.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c4' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'W' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e6' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$39.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '$' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'u' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$39.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$39" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$39.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

