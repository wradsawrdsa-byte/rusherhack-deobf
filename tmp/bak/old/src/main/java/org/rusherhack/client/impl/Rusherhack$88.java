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
import net.minecraft.class_437;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.impl.RusherhackImpl24;
import org.rusherhack.client.impl.ElementBaseImpl;
import org.rusherhack.client.impl.GlobalsImpl8;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$88
extends ElementBaseImpl {
    private final GlobalsImpl8 field417;
    private static final long a = RusherhackImpl47.a(-2141236420928009683L, 670431375187960869L, MethodHandles.lookup().lookupClass()).a(26798742914307L);
    private static final Object[] c = new Object[44];
    private static final String[] e = new String[44];

    @Override
    public boolean field393() {
        long l = a ^ 0x76381F977D83L;
        try {
            if (Globals.mc.field_1755 == this.field417) {
                return (3 & 5) != 0;
            }
        }
        catch (class_151 class_1512) {
            throw Rusherhack$88.a(class_1512);
        }
        return false;
    }

    public Rusherhack$88(RusherhackImpl24 c_75C3F6, GlobalsImpl8 object) {
        Rusherhack$88 c_7FFF53 = object2;
        Object object2 = object;
        object = c_7FFF53;
        ((Rusherhack$88)object).field417 = object2;
    }

    @Override
    public double getWidth() {
        long l = a ^ 0x6977876FAF24L;
        return this.getHeight();
    }

    @Override
    public double getHeight() {
        Rusherhack$88 c_7FFF53;
        block5: {
            block6: {
                long l = a ^ 0x7739FB331ACEL;
                int[] nArray = RusherhackImpl24.l();
                try {
                    try {
                        c_7FFF53 = this;
                        if (nArray == null) break block5;
                        if (c_7FFF53.field417.field254() != null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$88.a(class_1512);
                    }
                    return 30.0 + this.getFontRenderer().getFontHeight() / 2.0;
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$88.a(class_1513);
                }
            }
            c_7FFF53 = this;
        }
        return c_7FFF53.getFontRenderer().getFontHeight() + 2.0;
    }

    @Override
    public void field463() {
        long l = a ^ 0x371555E2EB14L;
        Rusherhack$88 c_7FFF53 = c_93551E;
        class_437 class_4372 = Globals.mc.field_1755;
        if (class_4372 != c_7FFF53.field417) {
            GlobalsImpl8 c_93551E = c_7FFF53.field417;
            c_93551E.field328(class_4372);
            Globals.mc.method_1507(c_93551E);
        }
    }

    @Override
    public void render(RenderContext object, double d, double d2) {
        block3: {
            CallSite callSite;
            CallSite callSite2;
            long l;
            block4: {
                Object object2;
                l = a ^ 0x5752D16572C8L;
                Rusherhack$88 c_7FFF53 = object3;
                Object object3 = object;
                Object object4 = object = c_7FFF53;
                CallSite callSite3 = Rusherhack$88.a("s", (Object)object4, (long)-6245056744975250276L, (long)l);
                callSite2 = Rusherhack$88.a("s", (Object)object4, (long)-6244621311439074364L, (long)l);
                object3 = Rusherhack$88.a("s", (Object)object3, (long)-6244838186418145661L, (long)l);
                CallSite callSite4 = Rusherhack$88.a("s", (Object)Rusherhack$88.a("\u00c1", (Object)object4, (long)-6243389537970897409L, (long)l), (long)-6243422865020692891L, (long)l);
                callSite = Rusherhack$88.a("s", (Object)Rusherhack$88.a("\u00c1", (Object)object4, (long)-6243389537970897409L, (long)l), (long)-6245094595505076599L, (long)l);
                CallSite callSite5 = Rusherhack$88.a("\u00c0", (long)-6243492713879014880L, (long)l);
                try {
                    if (callSite5 == null) break block3;
                    if (callSite4 != null) {
                    }
                    break block4;
                }
                catch (class_151 class_1512) {
                    throw Rusherhack$88.a("\u00c0", (Object)class_1512, (long)-6245359148691896525L, (long)l);
                }
                Object object5 = object2 = Rusherhack$88.a("s", (Object)object, (long)-6244969963403520885L, (long)l) / 2.0 - 12.0;
                Rusherhack$88.a("s", (Object)callSite3, (Object)callSite4, (double)object5, (double)(object5 - 3.0), (double)24.0, (double)24.0, (long)-6243745963016250842L, (long)l);
                object2 = Rusherhack$88.a("s", (Object)callSite2, (Object)callSite, (long)-6244942410252461107L, (long)l) * 0.6;
                object2 = 0.5 + Rusherhack$88.a("s", (Object)object, (long)-6243758529458418803L, (long)l) / 2.0 - object2 / 2.0;
                Rusherhack$88.a("s", (Object)object3, (long)-6243635279116788706L, (long)l);
                Rusherhack$88.a("s", (Object)object3, (float)((float)object2), (float)28.0f, (long)-6243288351065861671L, (long)l);
                Rusherhack$88.a("s", (Object)object3, (float)0.6f, (float)0.6f, (long)-6245260906692949440L, (long)l);
                Rusherhack$88.a("s", (Object)callSite2, (Object)callSite, (double)0.0, (double)0.0, (int)-1, (3 & 5) != 0, (long)-6243187564349806923L, (long)l);
                Rusherhack$88.a("s", (Object)object3, (long)-6244570843142499764L, (long)l);
                return;
            }
            Rusherhack$88.a("s", (Object)callSite2, (Object)callSite, (double)1.0, (double)1.0, (int)-1, (boolean)(3 >> 1), (long)-6243187564349806923L, (long)l);
        }
    }

    static {
        Rusherhack$88.b();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (e[n3] != null) {
            return n3;
        }
        Object object = c[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 34;
            case 1 -> 42;
            case 2 -> 55;
            case 3 -> 52;
            case 4 -> 18;
            case 5 -> 59;
            case 6 -> 41;
            case 7 -> 13;
            case 8 -> 2;
            case 9 -> 57;
            case 10 -> 43;
            case 11 -> 61;
            case 12 -> 3;
            case 13 -> 37;
            case 14 -> 15;
            case 15 -> 25;
            case 16 -> 53;
            case 17 -> 31;
            case 18 -> 46;
            case 19 -> 16;
            case 20 -> 6;
            case 21 -> 54;
            case 22 -> 4;
            case 23 -> 48;
            case 24 -> 39;
            case 25 -> 8;
            case 26 -> 10;
            case 27 -> 32;
            case 28 -> 24;
            case 29 -> 30;
            case 30 -> 23;
            case 31 -> 11;
            case 32 -> 22;
            case 33 -> 35;
            case 34 -> 1;
            case 35 -> 50;
            case 36 -> 29;
            case 37 -> 38;
            case 38 -> 47;
            case 39 -> 20;
            case 40 -> 27;
            case 41 -> 40;
            case 42 -> 63;
            case 43 -> 60;
            case 44 -> 14;
            case 45 -> 21;
            case 46 -> 0;
            case 47 -> 12;
            case 48 -> 56;
            case 49 -> 19;
            case 50 -> 26;
            case 51 -> 36;
            case 52 -> 5;
            case 53 -> 33;
            case 54 -> 51;
            case 55 -> 44;
            case 56 -> 17;
            case 57 -> 49;
            case 58 -> 28;
            case 59 -> 62;
            case 60 -> 58;
            case 61 -> 7;
            case 62 -> 45;
            default -> 9;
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
        Rusherhack$88.e[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = c;
        c[0] = "8<?\u0018\u0010u:\"v{\u001bn%' \u0005\u0002(1\u001d,W\u0019q";
        objectArray[1] = "xopfb\u0012dur:x\u0006tv9+|\u000erscfy\ngq9\u00bb";
        objectArray[2] = "*=@5cq6'Biye&$\tx}m !S5pt,aU~\u007f` =\t}~j1an]~j1\u001dBuua7*U";
        objectArray[3] = "A51;\u001ck]/3g\u0006\u007fM,xv\u0002wK)\";\u0007s^+x\u00e7";
        objectArray[4] = Double.TYPE;
        Rusherhack$88.e[4] = "java/lang/Double";
        objectArray[5] = "\t\u0018U\baG\u0015\u0002WT{S\u0005\u0001\u001cE\u007f[\u0003\u0004F\brB\u000fD@C}V\u0003\u0018\u001coAW\b\u000eWTv@T.";
        objectArray[6] = "7g\r|Z\\+}\u000f @H;~D1D@={\u001e|IY1;\u00187FM=gD\u0000MG<p\u0018\u0011GG,p\u0012&";
        objectArray[7] = "W\u00186c\u00154\\\u0017',h,O\u0010.e";
        objectArray[8] = Float.TYPE;
        Rusherhack$88.e[8] = "java/lang/Float";
        objectArray[9] = "{\u0012\u000ei`'y\fG\nk<f\t\u0011trzr";
        objectArray[10] = "b_ZIYHb_M\u0015UGx\u0014M\u000bUR\u007fe\u001fR\u0005";
        objectArray[11] = "(\u0016N2t\u001d4\fLnn\t$\u000f\u0007\u007fj\u0001\"\n]2o\u00057\b\u0007\u010f";
        objectArray[12] = Integer.TYPE;
        Rusherhack$88.e[12] = "java/lang/Integer";
        objectArray[13] = Boolean.TYPE;
        Rusherhack$88.e[13] = "java/lang/Boolean";
        objectArray[14] = "VU\u0018-}XJO\u001aqgLZLQ`cD\\I\u000b-n]P\t\rfaI\\UQd}LIO\u0016`!d~U\u001esgDZ";
        objectArray[15] = "IP_;\u001f\u0018UJ]g\u0005\fEI\u0016v\u0001\u0004CLL;\u0004\u0000VN\u0016\u047d";
        objectArray[16] = "#h";
        objectArray[17] = Void.TYPE;
        Rusherhack$88.e[17] = "java/lang/Void";
        objectArray[18] = "\u001bY-^\u0002\u001c\u001bY:\u0002\u000e\u0013\u0001\u0012:\u001c\u000e\u0006\u0006cmCX";
        objectArray[19] = "F|}_^`F|j\u0003Ro\\7j\u001dRz[F:@\u0003";
        objectArray[20] = "t\u001a\u000b\u0007<*h\u0000\t[&>x\u0003BJ\"6~\u0006\u0018\u0007//rF+E!=z\u0004\u001f";
        objectArray[21] = "L\u0004_$$2G\u000bNkE<L\u0000J1";
        objectArray[22] = "d\u0012.AZY}\b:~G\u000f{--\u0002E\tsh#\u0004UWfY:\u001eAh";
        objectArray[23] = "?\t81-[(B.^~\u000e>|;8m9/T03k\u000e82e:{\u00192_31)\u0013B";
        objectArray[24] = "*F\"\u0018[0iI1Ca!}\u000b\u001aL\u0000!p\u000bZ\u001a\u000eujH%H\u001d6iw";
        objectArray[25] = "\u0017\u0010\u007f=\u0010\u0018\u0000[iRCM\u0016qv4@M\u0010FaR\u0017@SPe(FJTU\u001b";
        objectArray[26] = "K \u000bG\"\u0014G \u0010\u0007\u0018Q\u00106\u00148\u007fS\u001dr\u001c\tfI\tM";
        objectArray[27] = "j\u0003\u0018\\@\u0014<\bJV0\u0016>\u001b)ZJ\u00185\b-G\\\u00053gO\u0017B\u0010l^IF\t\u001dS\\\u001d\u001dJF,\u000e\u000e^Iy";
        objectArray[28] = "y]:\u000bpS`G.4n\twC=4(\u0013\"\u0017=_i\u000e!YP\td^.J;Hy]`'nSz\u0002xZ=D~\u0003\u001e";
        objectArray[29] = "oPr\u0017c#,_aLY4U^:W'1/\u001ekC%]jQsP5'*\u0000gRY";
        objectArray[30] = "-=x;^Jcg%5%OppQ0^Xyel\u0017LEp\f `WI\"5&1\u001cD\u001d";
        objectArray[31] = "|$!\u0004{82~|\n\u0000\u02eaL~$Rdk&$.\u0016fR&e6P0lwg*\n\u0000";
        objectArray[32] = "<lN\u001c%X%vZ#<\u00132p_G)\u00156\u0016\u0019R|Y6}XO\u007f\u0017[+U\u001fp\u00040jH\u001c>ieqKC&\u00146fOB@";
        objectArray[33] = "Fte\u0018,W\u0005{vC\u0016\u03d5|u,D|R\u0016;v\u0019r";
        objectArray[34] = "L&%?$\u0007\u00193`yA\u0019M#?\"-+\u0019bgzA\u0017@c;|+MJ'9E+\fRao{z\u000eN;_";
        objectArray[35] = "G|?-t6\u0011wm'\u00047\u0004q*\fx!\u001f~:W9j\fqjn?;G|Ulk`\u0004'*>x#\u0007\u0018n8?!Ag<+|\"~(>iae\u0004);n\u007f[O}?%h9\u0002ei%\u0004`\u0011#/h{2\u0002`,W";
        objectArray[36] = "Y6G8yH\f#\u0002~\u001c]T\"Y.K\n\nr\u0000BwS\t+\u0004(-YM)";
        objectArray[37] = "P]m/W$IGy\u0010JhLGByNoVW\u0007wH\u007f\bB6nRk7";
        objectArray[38] = "\rzx_\u0019@C %Qb\u021f=zgJ\b\u0017W)q^\r*";
        objectArray[39] = "Rb?kT\rBq4)9\u0002;y'3E\u0019Yo2kCf";
        objectArray[40] = ";GO\u007fQJ2\u0013I!oC=z\u0019?\u0015\\3\u0001L*P\u001a";
        objectArray[41] = "N\u001e`zA\u0013\u0018\u00152p1\u0011\u001a\u0006DgW\u00027\u0017koQ\u0002wAe;KA\b\u0013vxH~";
        objectArray[42] = "A\r2!\u0010\u0007\u0010\u00075$n\u0011\u0000\u0004t\u0015\u0014\u0014\u0002\rj14\u0010\u0011\u0011b<\u0001\u0019\u0017m: \u0011\u0017G\u0007i6\u0005\u0012zVda\u0014B\u0005\u0004w\"\u0017}A\u00020 Q\u0002\u0013\u0011s#nF\u0015Vqe\u0011\u0014\u0006\u0015rZU\u0012A\u00174%\u0007\u0001\u0002\u0014\u000b0\u001e\u000fD]5a\u001c\u0013\u001em";
        Object[] objectArray2 = objectArray;
        objectArray[43] = "\u000e%@H\u0013LM*S\u0013)]Yhg\u0010ENT\u0014\u0003\u001e\u0012H\u000bkQ\rQK4";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$88.e(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$88.c[n] = clazz = Class.forName(e[n]);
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
        Field field = Rusherhack$88.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$88.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Rusherhack$88.e(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$88.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$88.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$88.c(clazz3, string2, clazz2)) != null) {
                    Rusherhack$88.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$88.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$88.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$88.f(1541445644652789L, 0L);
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
        Method method = Rusherhack$88.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$88.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Rusherhack$88.e(l, l2);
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
                String string2 = e[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$88.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$88.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$88.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$88.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$88.f(1541445644652789L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$88.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$88.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$88.f(1541445644652789L, 0L);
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
            if (c == '\u00c1' || c == '$' || c == '\u00d2' || c == '\u00d5') {
                field = Rusherhack$88.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c1' ? lookup.findGetter(clazz, string2, clazz2) : (c == '$' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$88.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 's' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$88.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$88" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$88.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

