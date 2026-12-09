/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_7923;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.client.impl.INamed$2;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.ESP;
import org.rusherhack.client.impl.Colors;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$129
implements INamed$2 {
    public final /* synthetic */ ESP field425;
    private final class_2586 field632;
    private static final long a = RusherhackImpl47.a(-1787934314313120136L, -9097416862835969925L, MethodHandles.lookup().lookupClass()).a(123563145545037L);
    private static final Object[] b = new Object[55];
    private static final String[] c = new String[55];

    @Override
    public int field620() {
        long l = a ^ 0x1FF8DA69CD8BL;
        Rusherhack$129 c_B986D1 = this;
        return ((Color)((Object)Rusherhack$129.a("\u00f3", (Object)Colors.invoke11, (Object)Rusherhack$129.a("\u00dd", (Object)c_B986D1, (long)846832505459892652L, (long)l), (Object)((Object)((Colors$ColorMode)((Object)c_B986D1.field425.field460.getValue()))), (long)847643685177003699L, (long)l))).getRGB();
    }

    public class_2586 field442() {
        long l = a ^ 0x4C2B7CDFC339L;
        return this.field632;
    }

    @Override
    public class_238 b() {
        Object object;
        Rusherhack$129 c_B986D1;
        long l;
        block5: {
            block6: {
                l = a ^ 0x4BA7469F7D9L;
                String string = Search.field608();
                c_B986D1 = this;
                object = this = Rusherhack$129.a("\u00f3", (Object)Rusherhack$129.a("\u00f3", (Object)Rusherhack$129.a("\u00dd", (Object)c_B986D1, (long)3572083411964189694L, (long)l), (long)3571461843990603352L, (long)l), (Object)Rusherhack$129.a("\u00dd", (Object)Globals.mc, (long)3571616655448738553L, (long)l), (Object)Rusherhack$129.a("\u00f3", (Object)Rusherhack$129.a("\u00dd", (Object)c_B986D1, (long)3572083411964189694L, (long)l), (long)3572432334622249837L, (long)l), (long)3572604841667802674L, (long)l);
                try {
                    try {
                        if (string == null) break block5;
                        if (((class_265)object).method_1110()) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$129.a(class_1512);
                    }
                    return class_259.method_1077().method_1107().method_996((class_2338)((Object)Rusherhack$129.a("\u00f3", (Object)Rusherhack$129.a("\u00dd", (Object)c_B986D1, (long)3572083411964189694L, (long)l), (long)3572432334622249837L, (long)l)));
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$129.a(class_1513);
                }
            }
            object = this;
        }
        return ((class_265)object).method_1107().method_996((class_2338)((Object)Rusherhack$129.a("\u00f3", (Object)Rusherhack$129.a("\u00dd", (Object)c_B986D1, (long)3572083411964189694L, (long)l), (long)3572432334622249837L, (long)l)));
    }

    @Override
    public String getName() {
        long l = a ^ 0x2369FB85B68L;
        return class_2561.method_43471(class_7923.field_41181.method_10221(this.field632.method_11017()).method_42094()).getString();
    }

    @Override
    public class_243 invoke2() {
        long l = a ^ 0x239D5CF4EBA4L;
        return this.field632.method_11016().method_46558();
    }

    public Rusherhack$129(ESP module_4CD29A, class_2586 object) {
        Rusherhack$129 c_B986D1 = object2;
        Object object2 = object;
        object = c_B986D1;
        ((Rusherhack$129)object).field425 = module_4CD29A;
        object();
        ((Rusherhack$129)object).field632 = object2;
    }

    static {
        Rusherhack$129.a();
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
            case 0 -> 37;
            case 1 -> 16;
            case 2 -> 24;
            case 3 -> 15;
            case 4 -> 62;
            case 5 -> 41;
            case 6 -> 14;
            case 7 -> 48;
            case 8 -> 52;
            case 9 -> 1;
            case 10 -> 7;
            case 11 -> 13;
            case 12 -> 23;
            case 13 -> 33;
            case 14 -> 36;
            case 15 -> 54;
            case 16 -> 21;
            case 17 -> 63;
            case 18 -> 2;
            case 19 -> 22;
            case 20 -> 17;
            case 21 -> 9;
            case 22 -> 38;
            case 23 -> 53;
            case 24 -> 6;
            case 25 -> 49;
            case 26 -> 59;
            case 27 -> 60;
            case 28 -> 57;
            case 29 -> 56;
            case 30 -> 12;
            case 31 -> 30;
            case 32 -> 27;
            case 33 -> 0;
            case 34 -> 34;
            case 35 -> 45;
            case 36 -> 42;
            case 37 -> 19;
            case 38 -> 55;
            case 39 -> 43;
            case 40 -> 28;
            case 41 -> 31;
            case 42 -> 32;
            case 43 -> 61;
            case 44 -> 40;
            case 45 -> 35;
            case 46 -> 26;
            case 47 -> 11;
            case 48 -> 51;
            case 49 -> 18;
            case 50 -> 29;
            case 51 -> 8;
            case 52 -> 5;
            case 53 -> 10;
            case 54 -> 44;
            case 55 -> 47;
            case 56 -> 20;
            case 57 -> 39;
            case 58 -> 3;
            case 59 -> 46;
            case 60 -> 58;
            case 61 -> 25;
            case 62 -> 4;
            default -> 50;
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
        Rusherhack$129.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u001f\u001b7F7S\u0003\u00015\u001a-G\u0013\u0002~\u000b)O\u0015\u0007$F,K\u0000\u0005~\u0081";
        objectArray[1] = "xg\tc3Kxg\u001e??Db,\u001e!?Qe]Oxf\u0014";
        objectArray[2] = "\u00135U\u0018&\"\u00135BD*-\t~BZ*8\u000e\u000f\u0010\u0003z";
        objectArray[3] = "D\f\u0012>:BD\f\u0005b6M^G\u0005|6XY6T&o\u001b";
        objectArray[4] = "QII\t[\fQI^UW\u0003K\u0002^KW\u0016Ls\u000f\u0012\u000f";
        objectArray[5] = "WzMk bWzZ7,mM1Z),xJ@\u000bsx";
        objectArray[6] = "d\n~\u0007\"\u0003x\u0010|[8\u0017h\u00137J<\u001fn\u0016m\u00079\u001b{\u00147\u0359";
        objectArray[7] = "+.\u0015\u0010\u001d{ !\u0004_`c3&\r\u0016";
        objectArray[8] = "Y-6O_FY-!\u0013SICf!\rS\\D\u0017pR\u0001\u0017";
        objectArray[9] = "d;S\u007f\u0004`d;D#\bo~pD=\bzy\u0001\u0014`Y";
        objectArray[10] = "E\u0004\u0018\u001az>E\u0004\u000fFv1_O\u000fXv$X>Z\u0007/";
        objectArray[11] = "\u0017(S,^\u001b\u0017(DpR\u0014\rcDnR\u0001\n\u0012\u00151\u000b";
        objectArray[12] = "\u0005\u000b\u000f]G\b\u0005\u000b\u0018\u0001K\u0007\u001f@\u0018\u001fK\u0012\u00181JJ\u0018S";
        objectArray[13] = Boolean.TYPE;
        Rusherhack$129.c[13] = "java/lang/Boolean";
        objectArray[14] = "\u0012$r\u000b\u001d\u0016\u000e>pW\u0007\u0002\u001e=;F\u0003\n\u00188a\u000b\u000e\u0013\u0014xRI\u0000\u0001\u001c:f";
        objectArray[15] = "J\u0005+<\u0003\u001cV\u001f)`\u0019\bF\u001cbq\u001d\u0000@\u00198<\u0018\u0004U\u001bb\u0174";
        objectArray[16] = "|:\u0014IdH` \u0016\u0015~\\p#]\u0004yOvf\u0000\u0002bIz&\u0014IEXg<\u001a\tq";
        objectArray[17] = ">Z\u001b-({5U\nbIu>^\u000e8";
        objectArray[18] = "\u0012Gb\u0016\u000f\u001e\u000fR:4N\u0013\u0017T";
        objectArray[19] = Integer.TYPE;
        Rusherhack$129.c[19] = "java/lang/Integer";
        objectArray[20] = "EE'TKhY_%\bQ|I\\n\u0019UtOY4TPpZ[n\u01ab";
        objectArray[21] = "NG\u0018f\u000fhR]\u001a:\u0015|B^Q+\u0011tD[\u000bf\u001cmH\u001b\f1\u000eiDXQ\u000b\u0012qNG\fl>rMZ\r\u0005\u0012yD";
        objectArray[22] = "}:U0W6a WlM\"q#\u001c}J1wfA{Q7{&U0`-g%a{Q7{&U";
        objectArray[23] = ",,\u0013N\u007fC,,\u0004\u0012sL6g\u0004\fsY1\u0016PY \u0019";
        objectArray[24] = "ukE`(\"ukR<$-o R\"$8hQ\u0003}rs";
        objectArray[25] = "\u0011\t\u0012|\u0013o\u0011\t\u0005 \u001f`\u000bB\u0005>\u001fu\f3TkH6";
        objectArray[26] = "9{3m \u00159{$1,\u001a#0$/,\u000f$ArqxL";
        objectArray[27] = "FNr\u0011.\u0019FNeM\"\u0016\\\u0005eS\"\u0003[t4\nzA";
        objectArray[28] = "{&1\"2d{&&~>kam&`>~f\u001cw9i<";
        objectArray[29] = "oD{jB?oDl6N0u\u000fl(N%r~=p\u001c";
        objectArray[30] = "\u0014\u0003g\u000f9b\u0017\u00048\u0003^s\u001a\u000bb\f\t!B_6Y^r\u0004\u0007:_>}E\u001b?";
        objectArray[31] = "9K25F\u00059Dv5z\u0094PS{s\u0004\\5St7\u0004";
        objectArray[32] = "`6 J\u001b\u0012g0=\u0012i\u0003g*\u0012E\r\u0011gV'\u0012TRg&0M\tP\n";
        objectArray[33] = "\u000fL\t\t\u007fGML\tD\u0011G[\r\b\u001e}u\u000fHP@)\"\f\u0017\u0017\u0006~OPKR\u0002\u0011";
        objectArray[34] = "-L8f\u0014~.U glbzM1|\u0000P.\tn$l<gH`p\bc*S8\u001b";
        objectArray[35] = "A2%tv@\u0002b:3KH\u001eo?a\u001c\u001fA2d\rt\u001b\r} urT\ro";
        objectArray[36] = "Q(CsU.\u000eeX+>/\u0007$Z%R\u001dSa\u0002}>u\rbK)\u0001s\u0018$\u0002B";
        objectArray[37] = "ZHK$P>ZG\u000f$l4^E9>\u000b0Pt\u0015&\r'Br\u0014>\u000b!3\u0000N;\u001c5VBN;Q[^G\b0\u0014bVY\u0003'l0MP\f\"\u0006#QI\u001aZ";
        objectArray[38] = "v\u0011\u001f1/\u001auN\u001e!B\u001ezT4#8\u0010qGoc=IqY\u001f '\u0012n(";
        objectArray[39] = "\\ViYCL\n\fu[;\u046c1XlQW\u001bUUt\u0003F";
        objectArray[40] = "]\u007fC/\u001e`\u0000uP!q?\rq\\'\u001d\r\\3\u0001}AZ\u0003w\u0000<\u001a5\u001e4\u0005xq";
        objectArray[41] = " G\u0001rt\u0018bG\u0001?\u001a\u0018t\u0006\u0000ev* CX;%}{F\u00002gDg@Y`\u001a";
        objectArray[42] = "K\u001c\r3C\u007fM\u0019XY\u0541D\u0011AW)\\!SAWd";
        objectArray[43] = "\b%}@]\u0014\u0007daEb\u0011\n&|\u001b\u000e#^b&F[t\fd!B\u000f\u0004\u001b;|@b\u0014\u001a(r\u0019\u000bN\u00064'|";
        objectArray[44] = "^3=4yJM/$\"\u0001OX1\u000e\u0004K Y+/';G^&9*\u0001";
        objectArray[45] = "gSwv\u001b\u001aaV\"\u001c\u0003!=W2c\u0015\u0010}\u000b6}j\u0018`M3c[X<I-\u001c";
        objectArray[46] = "hB\u001dct5?F\u0013e\u0006\u0505T\u0010\u001e=`;$S\u0004f\u007fJ";
        objectArray[47] = "Z>vI'\u001c\u0018>v\u0004I\u001c\u000e\u007fw^%.Z:/\u0000wy^qhV&C\u0003{{XI";
        objectArray[48] = "TDLg\tIRA\u0019\r\u0474rZD\u0011k\u0000\u001b\f\u001e\ri";
        objectArray[49] = "?fRX=\u0010c:\u0017\\R\u0018h|M@>*?>\u0017\u001eb}5r\u0011\u001c9\u0003zmC]R@w\u007fBHh\u001d}lL'i\r|1FC6@gi-";
        objectArray[50] = "\fU0\u0017\u001f\u007fS\u0018+Ot~ZY)A\u0018L\u000e\u001cp\u001et*\b\u0014,W\u000bkZXr&";
        objectArray[51] = ",/\nOY\b:~\\\u0005c\u000e.\u0012\t\u000e\u001d\u0012xtJ^\u0002U";
        objectArray[52] = "\u001b<\u001c.\"=\u001d)ZgIgI'F8%U\u0015j\u0018_tp[4Ie)zH:&`.8U0\u0019f;~\u001c[";
        objectArray[53] = "\u0015\u001b2}|\u0002O\u0007.(\u0019\u000e\u0018\u001a tu<I\\x\"%kI\u0019xuh\u001b\n\u0003#j\u0019";
        Object[] objectArray2 = objectArray;
        objectArray[54] = "\u0011S\u001a`\u0014H\u0001\rJo*\u0010\u001eAFuF\"O\u0006\u001a-\u0013uOB\u001et[\u0005\fXEk*\u0014JMH\u007fA\u0017\u0015LX\u0012";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$129.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$129.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$129.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$129.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$129.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$129.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$129.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$129.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$129.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$129.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$129.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$129.b(1236051924310984L, 0L);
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
        Method method = Rusherhack$129.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$129.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$129.a(l, l2);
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
                clazz3 = Rusherhack$129.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$129.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$129.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$129.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$129.b(1236051924310984L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$129.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$129.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$129.b(1236051924310984L, 0L);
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
            if (c == '\u00dd' || c == '\u00d4' || c == '\u00ca' || c == '\u00ee') {
                field = Rusherhack$129.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dd' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d4' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ca' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$129.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'g' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$129.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$129" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$129.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

