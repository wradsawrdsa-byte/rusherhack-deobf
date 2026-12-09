/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Language;
import org.rusherhack.client.impl.render.FontRendererImpl;
import org.rusherhack.client.impl.render.NamedImpl;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.locale.Language;
import org.rusherhack.local.LocalAccess;

public final class NamedImpl2
/* [decompilation] original superclass was java.lang.Record */ 
implements INamed,
IHideable {
    private final NamedImpl field268;
    private final String field519;
    private final NamedImpl r;
    private final NamedImpl field220;
    private final NamedImpl invoke46;
    private static final long a = RusherhackImpl47.a(1994736041188723192L, 3988960368206014789L, MethodHandles.lookup().lookupClass()).a(118924261025730L);
    private static final Object[] b = new Object[36];
    private static final String[] c = new String[36];

    public NamedImpl field49() {
        block27: {
            NamedImpl c_89BE2A;
            block26: {
                String[] stringArray;
                block24: {
                    block25: {
                        block22: {
                            block23: {
                                block20: {
                                    block21: {
                                        long l = a ^ 0x7E0E3F79F303L;
                                        stringArray = FontRendererImpl.field485();
                                        try {
                                            try {
                                                c_89BE2A = this.method20();
                                                if (stringArray == null) break block20;
                                                if (c_89BE2A != null) {
                                                }
                                                break block21;
                                            }
                                            catch (class_151 class_1512) {
                                                throw NamedImpl2.a(class_1512);
                                            }
                                            return this.method20();
                                        }
                                        catch (class_151 class_1513) {
                                            throw NamedImpl2.a(class_1513);
                                        }
                                    }
                                    c_89BE2A = this.string59();
                                }
                                try {
                                    try {
                                        if (stringArray == null) break block22;
                                        if (c_89BE2A != null) {
                                        }
                                        break block23;
                                    }
                                    catch (class_151 class_1514) {
                                        throw NamedImpl2.a(class_1514);
                                    }
                                    return this.string59();
                                }
                                catch (class_151 class_1515) {
                                    throw NamedImpl2.a(class_1515);
                                }
                            }
                            c_89BE2A = this.field76();
                        }
                        try {
                            try {
                                if (stringArray == null) break block24;
                                if (c_89BE2A != null) {
                                }
                                break block25;
                            }
                            catch (class_151 class_1516) {
                                throw NamedImpl2.a(class_1516);
                            }
                            return this.field76();
                        }
                        catch (class_151 class_1517) {
                            throw NamedImpl2.a(class_1517);
                        }
                    }
                    c_89BE2A = this.field253();
                }
                try {
                    try {
                        if (stringArray == null) break block26;
                        if (c_89BE2A != null) {
                        }
                        break block27;
                    }
                    catch (class_151 class_1518) {
                        throw NamedImpl2.a(class_1518);
                    }
                    c_89BE2A = this.field253();
                }
                catch (class_151 class_1519) {
                    throw NamedImpl2.a(class_1519);
                }
            }
            return c_89BE2A;
        }
        return null;
    }

    @Override
    public final boolean equals(Object object) {
        NamedImpl2 c_A72508 = object2;
        Object object2 = object;
        object = c_A72508;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{NamedImpl2.class, "\u04ae;r;\u0251;\u0201;\u022a", "\u04ae", "r", "\u0251", "\u0201", "\u022a"}, object, object2);
    }

    public NamedImpl string59() {
        long l = a ^ 0x435CD86D8AE9L;
        return this.field268;
    }

    @Override
    public boolean isHidden() {
        int n;
        block9: {
            long l = a ^ 0x72F7DBF60555L;
            NamedImpl2 c_A72508 = object;
            Object object = (Language)Language.invoke15.invoke92.getValue();
            String[] stringArray = FontRendererImpl.field485();
            NamedImpl c_89BE2A = c_A72508.field49();
            if (c_89BE2A != null) {
                int n2;
                char[] cArray = ((Language)object).getLocale().getDisplayLanguage(((Language)object).getLocale()).toCharArray();
                object = cArray;
                int n3 = cArray.length;
                n = n2 = 3 >> 2;
                while (n < n3) {
                    block10: {
                        Object object2 = object[n2];
                        try {
                            try {
                                try {
                                    n = c_89BE2A.field239.canDisplay((char)object2) ? 1 : 0;
                                    if (stringArray == null) break block9;
                                    if (stringArray == null) continue;
                                }
                                catch (class_151 class_1512) {
                                    throw NamedImpl2.a(class_1512);
                                }
                                if (n == 0) {
                                }
                                break block10;
                            }
                            catch (class_151 class_1513) {
                                throw NamedImpl2.a(class_1513);
                            }
                            return (2 ^ 3) != 0;
                        }
                        catch (class_151 class_1514) {
                            throw NamedImpl2.a(class_1514);
                        }
                    }
                    n = ++n2;
                }
            }
            n = 0;
        }
        return n != 0;
    }

    public String field593() {
        long l = a ^ 0x1C48473E0174L;
        return this.field519;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{NamedImpl2.class, "\u04ae;r;\u0251;\u0201;\u022a", "\u04ae", "r", "\u0251", "\u0201", "\u022a"}, this);
    }

    public NamedImpl field76() {
        long l = a ^ 0x4D04474499CAL;
        return this.field220;
    }

    public NamedImpl2(String string, NamedImpl c_89BE2A, NamedImpl c_89BE2A2, NamedImpl c_89BE2A3, NamedImpl record) {
        NamedImpl2 c_A72508 = record2;
        Record record2 = record;
        Record record3 = record = c_A72508;
        Record record4 = record;
        ((NamedImpl2)record).field519 = string;
        ((NamedImpl2)record4).r = c_89BE2A;
        ((NamedImpl2)record4).field268 = c_89BE2A2;
        ((NamedImpl2)record3).field220 = c_89BE2A3;
        ((NamedImpl2)record3).invoke46 = record2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{NamedImpl2.class, "\u04ae;r;\u0251;\u0201;\u022a", "\u04ae", "r", "\u0251", "\u0201", "\u022a"}, this);
    }

    public NamedImpl method20() {
        long l = a ^ 0x10077A79F746L;
        return this.r;
    }

    public NamedImpl field253() {
        long l = a ^ 0x12A4DD0190A2L;
        return this.invoke46;
    }

    @Override
    public String getName() {
        long l = a ^ 0x78D4DC7FA152L;
        return this.field519;
    }

    static {
        NamedImpl2.a();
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
            case 0 -> 34;
            case 1 -> 11;
            case 2 -> 18;
            case 3 -> 48;
            case 4 -> 32;
            case 5 -> 17;
            case 6 -> 45;
            case 7 -> 49;
            case 8 -> 36;
            case 9 -> 26;
            case 10 -> 47;
            case 11 -> 59;
            case 12 -> 10;
            case 13 -> 41;
            case 14 -> 56;
            case 15 -> 58;
            case 16 -> 6;
            case 17 -> 35;
            case 18 -> 16;
            case 19 -> 29;
            case 20 -> 19;
            case 21 -> 44;
            case 22 -> 14;
            case 23 -> 12;
            case 24 -> 15;
            case 25 -> 9;
            case 26 -> 21;
            case 27 -> 7;
            case 28 -> 3;
            case 29 -> 57;
            case 30 -> 25;
            case 31 -> 46;
            case 32 -> 33;
            case 33 -> 8;
            case 34 -> 55;
            case 35 -> 28;
            case 36 -> 50;
            case 37 -> 53;
            case 38 -> 0;
            case 39 -> 13;
            case 40 -> 40;
            case 41 -> 22;
            case 42 -> 23;
            case 43 -> 5;
            case 44 -> 24;
            case 45 -> 42;
            case 46 -> 52;
            case 47 -> 62;
            case 48 -> 1;
            case 49 -> 2;
            case 50 -> 51;
            case 51 -> 20;
            case 52 -> 27;
            case 53 -> 43;
            case 54 -> 38;
            case 55 -> 30;
            case 56 -> 37;
            case 57 -> 63;
            case 58 -> 54;
            case 59 -> 31;
            case 60 -> 60;
            case 61 -> 61;
            case 62 -> 4;
            default -> 39;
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
        NamedImpl2.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "B-\u0002=V\u000e^7\u0000aL\u001aN4KpH\u0012H1\u0011=M\u0016]3KaA\u0015I:\u0017=\u0536";
        objectArray[1] = "l\u001a<|~\"l\u001a+ r-vQ+>r8q yg\"";
        objectArray[2] = "P<SZ\u0004TL&Q\u0006\u001e@\\%\u001a\u0017\u001aHZ @Z\u001fLO\"\u001a\u0006\u0013O[+FZ\u026c";
        objectArray[3] = "F\u0016\n\u001bIs36\u0001\u0014X<N.\u0012\u0013Qu&";
        objectArray[4] = "'.G~\u0010\f;4E\"\n\u0018+7\u000e3\u000e\u0010-2T~\u000b\u001480\u000e\"\u0007\u0017,9R~\u0171";
        objectArray[5] = "\u001f\bw6ub\u0002\u001d/\u00114m\u0001";
        objectArray[6] = "H\u000e\u0011X3\u0010T\u0014\u0013\u0004)\u0004D\u0017X\u0015.\u0017BR\u0005\u00135\u0011N\u0012\u0011X\u0012\u0000S\b\u001f\u0018&";
        objectArray[7] = "B\u0017mr\u0016CI\u0018|=wMB\u0013xg";
        objectArray[8] = "3o!=IN/u#aSZ?vhpTI93*|XZ0xh_ZU;h't^";
        objectArray[9] = "%r_&\u0018K;zEizQ,rE\"";
        objectArray[10] = "\u0013nl\"]n\u000ftn~Gz\u001fw%oCr\u0019r\u007f\"Fv\fp%\u03b0";
        objectArray[11] = "{\bb$\u0018<g\u0012`x\u0002(w\u0011+i\u0006 q\u0014q$\u000b9}Tvo\u001e=}\u0014b$'&p\u001fVo\u001e=}\u0014b";
        objectArray[12] = "\t.\"\u001e\u0014/\u0002!3Qi7\u0011&:\u0018";
        objectArray[13] = "c9";
        objectArray[14] = Character.TYPE;
        NamedImpl2.c[14] = "java/lang/Character";
        objectArray[15] = Boolean.TYPE;
        NamedImpl2.c[15] = "java/lang/Boolean";
        objectArray[16] = "MA\u001c@0\u0002\u0017]Y9\u019c;GPKT.Y\u0016_GIO";
        objectArray[17] = "J=\u0007x\u0003c\u0010!B\u0001\u0015Z\u00040@aMc\u000b%T\u0001\u00024\u0003>\b8\r!\u0017^";
        objectArray[18] = "q+%#\u0014_2+(rl\u0447H~5z\u000f\\#$*)\u0000\"";
        objectArray[19] = "\u0003Kf{B#RDjf#\u026b9\u00056tZ;\\Ub.X";
        objectArray[20] = "Xh3\u007f\rc\u0002tv\u0006\u04d4ZXmr=\u000ba\u0006rid";
        objectArray[21] = "*14b'Dp-q\u001b\u0147}  cv9\u001fq/okX";
        objectArray[22] = "='\u001eF\tCmu\fYpLl8.V\u0014^lDM\u0001\u001cM?t\u001d]\b[\u0001";
        objectArray[23] = "(D\tb;vk@I.Wwx\\v5<qqM2l1|w\u001a\nb%gs ";
        objectArray[24] = "\u0019*A\u001eZ\u001bWz\u001e\u0000!\u0460&\u007f\\\u0002DWW%C[A";
        objectArray[25] = "3v}i\u0006\u0005ij8\u0010\u0270<9g*}\u0018^hh&`";
        objectArray[26] = "\u0003j\u001c\u001a\u001d2YvYc\u0256\u000b\t{K\u000e\u0003iXtG\u0013b";
        objectArray[27] = "N~p\u001d\u0012L\u0010akDk\u000b\u0019SoO\u0011>\u0004bfWkFG s\u001c\u001b\u000b\u000e{c&";
        objectArray[28] = "7x&\u0011~;mdch{\u0002=iq\u0005``lf}\u0018";
        objectArray[29] = "\u0005wUk^hU#\u000fi$fP({s_u]'F\u0012\u0015pZvK*EbU#7{Bd\u00054\r.\u001d0\u0003N";
        objectArray[30] = "|\u000b\b\u001ee/&\u0017Mg\u0243\u0016v\u001a_\n{t'\u0015S\u0017";
        objectArray[31] = "E\u001bO]c\\K\u000fTYY\u000b\u0016\u0001g^\"\u001c\u001f\u0014Z{0\u0002\u0014\u0000BP4dE\u001bO]c\\K\u000fTYYT\u001d\u0002\u0010Fb\n\u0002\u0019I?";
        objectArray[32] = "\u0013 !Mr\u0002]p~S\t\u012f,u,TwE\u0010;|\u000bi";
        objectArray[33] = "_'_~\u000b\u0006\u0005;\u001a\u0007\u0091?U6\bj\u0015]\u00049\u0004wt";
        objectArray[34] = "p3&\u001e\u001d\u0016*/cg\u0240/z\"q\n\u0003M+-}\u0017";
        Object[] objectArray2 = objectArray;
        objectArray[35] = "6'tg$Kl;1\u001e\u0264r<6#s:\u0010m9/n[";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = NamedImpl2.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                NamedImpl2.b[n] = clazz = Class.forName(c[n]);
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
        Field field = NamedImpl2.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = NamedImpl2.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = NamedImpl2.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = NamedImpl2.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = NamedImpl2.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = NamedImpl2.a(clazz3, string2, clazz2)) != null) {
                    NamedImpl2.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = NamedImpl2.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        NamedImpl2.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = NamedImpl2.b(525778205567821L, 0L);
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
        Method method = NamedImpl2.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = NamedImpl2.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = NamedImpl2.a(l, l2);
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
                clazz3 = NamedImpl2.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = NamedImpl2.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = NamedImpl2.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        NamedImpl2.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = NamedImpl2.b(525778205567821L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = NamedImpl2.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        NamedImpl2.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = NamedImpl2.b(525778205567821L, 0L);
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
            if (c == 'X' || c == '\u00f9' || c == '\u00d3' || c == '\u00e5') {
                field = NamedImpl2.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'X' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f9' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = NamedImpl2.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00df' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'n' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = NamedImpl2.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/NamedImpl2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(NamedImpl2.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

