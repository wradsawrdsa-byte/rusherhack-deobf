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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.events.client.screen.EventScreen$Initialize;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.impl.ScaledElementBaseImpl;
import org.rusherhack.client.impl.RusherhackImpl11;
import org.rusherhack.client.impl.Rusherhack$64;
import org.rusherhack.client.impl.RusherhackImpl24;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

/*
 * Signature claims super is org.rusherhack.client.impl.\u04bf<org.rusherhack.client.impl.Rusherhack$64>, not org.rusherhack.client.impl.RusherhackImpl11 - discarding signature.
 */
public final class RusherhackImpl12
extends RusherhackImpl11 {
    private final List<Rusherhack$64> invoke13;
    private static final long b = RusherhackImpl47.a(155867260159610878L, -2899512548909487705L, MethodHandles.lookup().lookupClass()).a(174575365667124L);
    private static final Object[] f = new Object[51];
    private static final String[] n = new String[51];

    @Subscribe
    private void invoke109(EventScreen$Initialize object) {
        long l = b ^ 0x7F935488D1B0L;
        RusherhackImpl12 c_426697 = object2;
        Object object2 = object;
        object = c_426697;
        ((ScaledElementBaseImpl)object).field181.restart();
        Object object3 = object;
        ((ScaledElementBaseImpl)object3).field557((3 >> 2) != 0);
        ((ScaledElementBaseImpl)object3).field557((5 >> 2) != 0);
    }

    public static /* synthetic */ int string105(RusherhackImpl12 c_426697) {
        long l = b ^ 0x61D33593BA02L;
        return c_426697.e;
    }

    @Subscribe
    private void field426(EventRusherHack$PostInit object) {
        long l = b ^ 0x3AA46B791328L;
        RusherhackImpl12 c_426697 = iterator;
        Iterator<Window> iterator = object;
        object = c_426697;
        Iterator<Window> iterator2 = iterator = RusherhackImpl49.field381.invoke15().getFeatures().iterator();
        while (true) {
            if (!iterator2.hasNext()) break;
            Window window = iterator.next();
            iterator2 = iterator;
            Object object2 = object;
            ((RusherhackImpl12)object).invoke13.add(new Rusherhack$64((RusherhackImpl12)object2, (RusherhackImpl12)object2, window));
        }
    }

    public List<Rusherhack$64> field418() {
        long l = b ^ 0x6A9FC68798DDL;
        return this.invoke13;
    }

    public RusherhackImpl12(int n) {
        super(n);
        long l = b ^ 0x342E70769BF5L;
        int n2 = n;
        RusherhackImpl12 c_426697 = this;
        RusherhackImpl12 c_4266972 = c_426697;
        c_4266972.invoke13 = new ArrayList<Rusherhack$64>();
        RusherhackImpl49.invoke132.subscribe(c_426697);
    }

    public static /* synthetic */ int string89(RusherhackImpl12 c_426697) {
        long l = b ^ 0x46375F9CD52AL;
        return c_426697.e;
    }

    private double field616() {
        double d;
        double d2;
        double d3;
        block6: {
            long l = b ^ 0xACC859E548BL;
            RusherhackImpl12 c_426697 = iterator;
            RusherhackImpl12 c_4266972 = c_426697;
            d3 = c_426697.invoke20() + 4.0 + (double)(c_4266972.e * 2);
            double d4 = 0.0;
            Iterator<Rusherhack$64> iterator = c_4266972.invoke13.iterator();
            int[] nArray = RusherhackImpl24.l();
            while (true) {
                block5: {
                    double d5;
                    if (!iterator.hasNext()) break;
                    Rusherhack$64 c_5AFF98 = (Rusherhack$64)iterator.next();
                    double d6 = c_426697.getFontRenderer().getStringWidth(c_5AFF98.field427.getDisplayName()) * 0.8;
                    try {
                        try {
                            if (nArray == null) break block5;
                            d2 = d4;
                            if (nArray == null) break block6;
                        }
                        catch (class_151 class_1512) {
                            throw RusherhackImpl12.a(class_1512);
                        }
                        if (!(d6 > d2)) continue;
                    }
                    catch (class_151 class_1513) {
                        throw RusherhackImpl12.a(class_1513);
                    }
                    d6 = d4 = d5;
                }
                if (nArray == null) break;
            }
            double d7 = d3 + d4;
            d2 = d7;
            d = d7;
        }
        d3 = d2;
        return d;
    }

    @Override
    public Color field61() {
        long l = b ^ 0x6A87C291420CL;
        return RusherhackImpl49.field381.invoke130().getWindowsTheme().getPrimaryColor();
    }

    public static /* synthetic */ int field121(RusherhackImpl12 c_426697) {
        long l = b ^ 0x1404B3435822L;
        return c_426697.e;
    }

    private double invoke20() {
        return 18.0;
    }

    static {
        RusherhackImpl12.c();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (RusherhackImpl12.n[n3] != null) {
            return n3;
        }
        Object object = f[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 48;
            case 1 -> 60;
            case 2 -> 1;
            case 3 -> 6;
            case 4 -> 10;
            case 5 -> 16;
            case 6 -> 25;
            case 7 -> 53;
            case 8 -> 40;
            case 9 -> 2;
            case 10 -> 21;
            case 11 -> 44;
            case 12 -> 28;
            case 13 -> 47;
            case 14 -> 9;
            case 15 -> 56;
            case 16 -> 4;
            case 17 -> 34;
            case 18 -> 14;
            case 19 -> 24;
            case 20 -> 58;
            case 21 -> 13;
            case 22 -> 30;
            case 23 -> 35;
            case 24 -> 52;
            case 25 -> 8;
            case 26 -> 49;
            case 27 -> 42;
            case 28 -> 12;
            case 29 -> 15;
            case 30 -> 32;
            case 31 -> 50;
            case 32 -> 38;
            case 33 -> 7;
            case 34 -> 27;
            case 35 -> 23;
            case 36 -> 39;
            case 37 -> 63;
            case 38 -> 33;
            case 39 -> 36;
            case 40 -> 46;
            case 41 -> 51;
            case 42 -> 55;
            case 43 -> 61;
            case 44 -> 41;
            case 45 -> 3;
            case 46 -> 19;
            case 47 -> 31;
            case 48 -> 18;
            case 49 -> 22;
            case 50 -> 59;
            case 51 -> 29;
            case 52 -> 0;
            case 53 -> 26;
            case 54 -> 54;
            case 55 -> 20;
            case 56 -> 11;
            case 57 -> 43;
            case 58 -> 37;
            case 59 -> 62;
            case 60 -> 17;
            case 61 -> 5;
            case 62 -> 45;
            default -> 57;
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
        RusherhackImpl12.n[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = f;
        f[0] = ">\f s\u001b.\"\u0016\"/\u0001:2\u0015i>\u000524\u00103s\u00006!\u0012i\u04af";
        objectArray[1] = "1GXJCN-]Z\u0016YZ=^\u0011\u0007^I;\u001b^\nXV?AV\u000b_\u0015\u001f[V\tPO7ZQ";
        objectArray[2] = Boolean.TYPE;
        RusherhackImpl12.n[2] = "java/lang/Boolean";
        objectArray[3] = Void.TYPE;
        RusherhackImpl12.n[3] = "java/lang/Void";
        objectArray[4] = "B qb7N^:s>-ZN98/)RH<bb,V]>8\u04f3";
        objectArray[5] = Integer.TYPE;
        RusherhackImpl12.n[5] = "java/lang/Integer";
        objectArray[6] = "vV~RPejL|\u000eJqzO7\u001fNy|JmRK}iH7\u00a3";
        objectArray[7] = Double.TYPE;
        RusherhackImpl12.n[7] = "java/lang/Double";
        objectArray[8] = "7d;r\u0019\u001b+~9.\u0003\u000f;}r?\u0007\u0007=x(r\u0002\u0003(zr\u0472";
        objectArray[9] = "\u001b8\u0000S\u00104\u0007\"\u0002\u000f\n \u0017!I\u001e\u000e(\u0011$\u0013S\u00031\u001dd\u0001\u0018\u00035\u00018\u0002S\u0015(\u001a.\b\nL\u0016\u001d$\u0003\u0012\u0015";
        objectArray[10] = ".s4X[j2i6\u0004A~\"j}\u0015Ev$o'XHo(/!\u0013G{$s}\u0010Fq5/\u001a0Fq5S6\u0018Mz3d!";
        objectArray[11] = "6'LK\u0005k=(]\u0004xs./TM";
        objectArray[12] = "x\u000eX&\u000b{f\u0006Biiga\u001b";
        objectArray[13] = "\ts.v\u0004y\u0017{49cx\u0006`9cE~";
        objectArray[14] = "v@=\u001b~.}O,T\u001f vD(\u000e";
        objectArray[15] = "\n:\u0012w%}\u0016 \u0010+?i\u0006#[:;a\u0000&\u0001w6x\ff\u0007<9l\u0000:[\u0010\u0005m\u000b,\u0010+6j\t-G\u001d";
        objectArray[16] = "G@2\u0000\u0005\u001cG@%\\\t\u0013]\u000b%B\t\u0006Zzw\u001bY";
        objectArray[17] = "\u0002\u0012\u0003U]n\u001e\b\u0001\tGz\u000e\u000bJ\u0018Cr\b\u000e\u0010UFv\u001d\fJ\u0413";
        objectArray[18] = "H~";
        objectArray[19] = "J\u0014(\"R/V\u000e*~H;F\raoL3@\b;\"\u047f";
        objectArray[20] = "C,P[EP_6R\u0007_DO5\u0019\u0016[LI0C[^H\\2\u0019\u04d5";
        objectArray[21] = "`v@0d\u0011|lBl~\u0005lo\t}z\rjjS0w\u0014f*Rw8\u0010gaJ{8-[lBss";
        objectArray[22] = "q:7Z\u001c3l/ox]>t)";
        objectArray[23] = "T\u0006IP\u000b7H\u001cK\f\u0011#X\u001f\u0000\u001d\u00160^ZK\b\u001c,OZk\b\u001c,O6[\r";
        objectArray[24] = "z1 \u0004I\u0004f+\"XS\u0010v(iIW\u0018p-3\u0004R\u001ce/i\u01db";
        objectArray[25] = "FCmj}RML|%\u001aJIPzi?[";
        objectArray[26] = "\u007f\u001f}D\u000bCqCmy\u01a4,'\u0013uG\u0016\u001c{\b&\u0001";
        objectArray[27] = ")=Y^\t5~#\u0003\u001di,;7I\b\u00136,02\nQ(<mH\tTf']\b\u0002X&=%\u000e[U5F";
        objectArray[28] = "P\u001b'\u0016mYGMu\u0014\t\u0517<\u0019(H7WR\u0017:Y4(";
        objectArray[29] = "5\"^;\u0007-i9\r}zga2@l\u0000a\fpWgD`<,L4\u0002\u001d";
        objectArray[30] = "X8\u0012?M*\u0002`\u0002.=8\nx93G6\u0001k=.Q+\u0007\u0004Rw\u0001l\u001a~_,E:g9\u000btV,\u001bzZ>AW";
        objectArray[31] = "h]s/\u0007\u0010dQ~.?\u0174T\u0004y,M\u0007,_}<A";
        objectArray[32] = "T\u0015lN\u0007X\u0002Kg_~\u0007\b\n+3\u0017Y\u001a\u0000gI\u0014\\T\u001bW";
        objectArray[33] = ",Ccu\u0015O9IkeuJ.EKb\u001cY>ChtuE%Y=`\u000bI$Sa\u000f";
        objectArray[34] = "P&}m\u0012rGp/ov\u0112<&j5\fcV3`=\u001c\u0003";
        objectArray[35] = ";oVkz\u001f<$Xc\u001e\u001e\u0000mC<\"\u000ezn\u00156}";
        objectArray[36] = "7l~lw\u0003;mt0\u0018\u001c+gd=d\u001a-\n/;#\u0000.3ye(\u0011W";
        objectArray[37] = "<lj,\u007f\u0016>ge+\u0007\u00028pB6a\u0011\u000faj=j\u00178v\fn;\u001d%|q4c\r4\f";
        objectArray[38] = "<$HHDKg XD5Rp3^SITv^\u0015U\u000eNugC\u000b\u0005_\f";
        objectArray[39] = "|(5mZk*v>|#2$<H}S.M~u I#6$er\u0012R";
        objectArray[40] = "uPd\u0017b :Xw\u0013\u0007p&EB\b|g/P\u007f/nz&9>Q;$6C3\n\u007frK";
        objectArray[41] = "Sq(*NoD'z(*\u0558?q%\u007f\u0017~]&;%T";
        objectArray[42] = "Pl6\u0013t@\\`;\u0012L\u011bl8/G']\u0010{~\r0&";
        objectArray[43] = "0}*XVPb{\"\u0013&\u046f\u000e{,BX\u000414$Q\\";
        objectArray[44] = "/Ay*59tEi&D(sW\u00151|>e\u000bo2yp~;,#t+n@v3&p\u001f";
        objectArray[45] = "@\"\u0016Q~\nK&\u0010\u0004\u001b\u001aCb!\u0014z\u0010Gd\b%|\u0011Idy\u0000eHKb\tS%L^\u001e";
        objectArray[46] = "AU9\u0006o\u000bO\t);\u04e4d\u0019IcQ~\u001fCY1\n\u000f^A\u0003\"@wX\u0018\u000e1;";
        objectArray[47] = ":\u0000-8\\^4\u0012<;#_:\u001e\u0012gE\\0\u001d6ZC]2\u000fMh\u001f_h\u00072c\u001bY=b";
        objectArray[48] = "6&|AR\u0018:*q@j\u0017\n%fJ\u0000\u0005nr0VS~`%hD\u0011\u001a7st\u0017j";
        objectArray[49] = "\\CG4_2H\bF7#o6^\u0004kSa\nVXpZ\u000b";
        Object[] objectArray2 = objectArray;
        objectArray[50] = "[\u0007\u000bG\u00169LQYEr\u03807\u0004\t\u0014L,F\u0013_FN";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl12.m(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl12.f[n] = clazz = Class.forName(RusherhackImpl12.n[n]);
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
        Field field = RusherhackImpl12.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl12.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = RusherhackImpl12.m(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = RusherhackImpl12.n[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl12.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl12.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl12.g(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl12.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl12.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl12.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl12.n(1018166522657382L, 0L);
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
        Method method = RusherhackImpl12.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl12.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = RusherhackImpl12.m(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = RusherhackImpl12.n[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl12.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl12.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl12.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl12.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl12.n(1018166522657382L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl12.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl12.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl12.n(1018166522657382L, 0L);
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
            if (c == '\u00c3' || c == '\u00f4' || c == 't' || c == '\u00ff') {
                field = RusherhackImpl12.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c3' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f4' ? lookup.findSetter(clazz, string2, clazz2) : (c == 't' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl12.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'V' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl12.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl12" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl12.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}

