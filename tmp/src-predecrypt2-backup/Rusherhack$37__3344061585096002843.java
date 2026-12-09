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
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Spammer;
import org.rusherhack.core.serialize.TextSerializable;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$37
implements TextSerializable {
    private List<String> field112;
    private static final long a = RusherhackImpl47.a(-9169696799022288758L, 3921392784510578169L, MethodHandles.lookup().lookupClass()).a(17754823396614L);
    private static final Object[] b = new Object[36];
    private static final String[] c = new String[36];

    public String field84() {
        String string;
        block3: {
            long l = a ^ 0x69228BB1DF66L;
            Rusherhack$37 c_3EA385 = this;
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = Spammer.i();
            Object object = this = c_3EA385.field112.iterator();
            while (true) {
                try {
                    if (!object.hasNext()) break;
                    string = (String)this.next();
                    if (string2 != null) break block3;
                }
                catch (class_151 class_1512) {
                    throw Rusherhack$37.a(class_1512);
                }
                String string3 = string;
                object = this;
                stringBuilder.append(string3).append("|");
            }
            string = stringBuilder.toString();
        }
        return string;
    }

    public void field162(String ... stringArray) {
        long l = a ^ 0x58F782E12B6BL;
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
        stringArray.field112.addAll((Collection)((Object)Rusherhack$37.a("\u00fe", (Object)stringArray3, (long)-7981330162483788253L, (long)l)));
    }

    public Rusherhack$37() {
        long l = a ^ 0x357DACA10838L;
        Rusherhack$37 c_3EA385 = this;
        c_3EA385.field112 = new ArrayList<String>();
    }

    public List<String> field543() {
        long l = a ^ 0x11187CC94042L;
        Rusherhack$37 c_3EA385 = arrayList;
        ArrayList<String> arrayList = new ArrayList<String>(c_3EA385.field112);
        arrayList.removeIf(String::isBlank);
        return arrayList;
    }

    public boolean string124(String object) {
        long l = a ^ 0x226CAE860A8AL;
        Rusherhack$37 c_3EA385 = stringArray;
        String[] stringArray = object;
        Object object2 = object = c_3EA385;
        ((Rusherhack$37)object2).field112.clear();
        stringArray = stringArray.replace("\u0019", "").split(ItemReference.$("|"));
        ((Rusherhack$37)object2).field112.addAll((Collection)((Object)Rusherhack$37.a("\u00fe", (Object)stringArray, (long)-5702150752283383870L, (long)l)));
        return (5 >> 2) != 0;
    }

    static {
        Rusherhack$37.a();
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
            case 0 -> 57;
            case 1 -> 35;
            case 2 -> 49;
            case 3 -> 30;
            case 4 -> 62;
            case 5 -> 26;
            case 6 -> 14;
            case 7 -> 24;
            case 8 -> 3;
            case 9 -> 27;
            case 10 -> 18;
            case 11 -> 32;
            case 12 -> 51;
            case 13 -> 5;
            case 14 -> 40;
            case 15 -> 17;
            case 16 -> 29;
            case 17 -> 34;
            case 18 -> 12;
            case 19 -> 48;
            case 20 -> 8;
            case 21 -> 44;
            case 22 -> 58;
            case 23 -> 16;
            case 24 -> 20;
            case 25 -> 21;
            case 26 -> 22;
            case 27 -> 54;
            case 28 -> 63;
            case 29 -> 47;
            case 30 -> 43;
            case 31 -> 41;
            case 32 -> 19;
            case 33 -> 7;
            case 34 -> 38;
            case 35 -> 36;
            case 36 -> 45;
            case 37 -> 42;
            case 38 -> 37;
            case 39 -> 0;
            case 40 -> 56;
            case 41 -> 10;
            case 42 -> 55;
            case 43 -> 23;
            case 44 -> 39;
            case 45 -> 50;
            case 46 -> 52;
            case 47 -> 13;
            case 48 -> 6;
            case 49 -> 2;
            case 50 -> 33;
            case 51 -> 11;
            case 52 -> 60;
            case 53 -> 25;
            case 54 -> 1;
            case 55 -> 59;
            case 56 -> 46;
            case 57 -> 9;
            case 58 -> 53;
            case 59 -> 28;
            case 60 -> 4;
            case 61 -> 31;
            case 62 -> 15;
            default -> 61;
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
        Rusherhack$37.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "46/)`9(,-uz-8/fd~%>*<){!+(f\u0500";
        objectArray[1] = "s>/A\u0003fm65\u000eazj+";
        objectArray[2] = "y#ms\f=g+w<c:a#ba";
        objectArray[3] = "!b\b\u0015\u0006\bTB\u0003\u001a\u0017G5L\b\u0011\u0013\u001dA";
        objectArray[4] = "R*\u001a +{L\"\u0000oFaT'\t\"qgW%";
        objectArray[5] = Boolean.TYPE;
        Rusherhack$37.c[5] = "java/lang/Boolean";
        objectArray[6] = "f@Lt\u0000fmO];}~~HTr";
        objectArray[7] = "\u001beM\"\u0002q\u0005mWmJq\u001fgO*Cj_TI&Hm\u0012eO&";
        objectArray[8] = "Fy\u001e\u000b2\u007fMv\u000fDOg^q\u0006\r^fEt\f\u000fn";
        objectArray[9] = "E<\u0012\u0007=\u001bY&\u0010['\u000fI%[J#\u0007O \u0001\u0007&\u0003Z\"[\u0200";
        objectArray[10] = "R\u000f\u0014S\u0010\u0011L\u0007\u000e\u001cw\u0010]\u001c\u0003FQ\u0016";
        objectArray[11] = "pR\u000f]9}{]\u001e\u0012XspV\u001aH";
        objectArray[12] = "\u000e2u\u00064\u0013\u000e2bZ8\u001c\u0014ybD8\t\u0013\b0\u001dh";
        objectArray[13] = "r\u0012\u007fB>sn\b}\u001e$g~\u000b6\u000f ox\u000elB-vtN~\t-rh\u0012}B/ip\ry\u0002((|\u0012\u007fB\u0005rx\rJ\t*co\u0005v\u000f)";
        objectArray[14] = "Iw2\u000bt\r<W9\u0004eBAO*\u0003l\u000b)";
        objectArray[15] = "ZxOLBWQw^\u0003/SQkjH\u001dNUwZH";
        objectArray[16] = Void.TYPE;
        Rusherhack$37.c[16] = "java/lang/Void";
        objectArray[17] = "$6DWE\b8,F\u000b_\u001c(/\r\u001a[\u0014.*WWV\r\"jV\u0010\u00198'!N\u001cY\t\t%P\u001c";
        objectArray[18] = "j\u0011m}\u000e\n(\u0019~qi\u001f.Da1iXgM0*\u0007\u001ao^<MX\u00194Q~.\u0003\u0000-O\u0000";
        objectArray[19] = "|FU'p\fvL\u0013[\u01254{FGkhZ9NTg\u000f";
        objectArray[20] = "<x{\\.96r= \u0108\u0001>pv\u001bh9ep9R";
        objectArray[21] = "\u000eo@\b5\\Uo\u000fA\f\u001eZ3UMa%YV\u000fYs\u0015Ol\u000eLiT7mWLo^\\8\b^}d";
        objectArray[22] = "S\\\u0016\u0010vl\u0002\u0003\u0006T\u0011-\n<\u0004Wp7\u0002gD\u001c|a\n\t\u0006\u0014omm";
        objectArray[23] = "rPyX%.xZ?$\u04c8\u0016uPk\u0014=x7Xx\u0018Z-,\u001ee\u001e1xs\fw$";
        objectArray[24] = ";:Un\u0017\u001b>2_boG\u0005d^h_Ak&V{S&";
        objectArray[25] = "Sx;L\u001f=\u001e7i\u0011!&\u00019~-\u001e?V'~WA)U$\u0002";
        objectArray[26] = "J-+O+\t@'m3=1A|6To\u000b\rle\u000fT\u0001\u0011~3\bnM\u0001-h3";
        objectArray[27] = "2nu.o\u0000rwg$\u0005\u0019pOz2yp14x.5Mww%\"\u0005I2y p=\u001226iI";
        objectArray[28] = "P\u001c81\u0012|\u0001C(uu(\u0016_;j\u0019AR\u0016;<\u0012/\u0010\u001e(0u\u007fUIkkH.\nY/\f";
        objectArray[29] = "R$\u000e>N\u007f\u0010,\u001d2)k\u0003m\u0007gB|n|\u001e|BwSk^\u007fN\u0011\u0007h\u0011eO,\u0010(\u0012i)-_xSiGoWk_\u000e";
        objectArray[30] = "}_.W\u0006$&_a\u001e?}8\u000b&\u0005C{>fc]\u0006}z\u001b.\u0012T D";
        objectArray[31] = "o/6\rKK.)w\u001c&\u0019^vv\u0011\u0016R04~\u0002\u001a5b{*LA[ s9@&";
        objectArray[32] = "ZtM2\u0018\u000e\u0001t\u0002{!_\u000f!vmE6Y0P`\u0011W\u001e2Oe!\r\u00062\\3JXY N\t";
        objectArray[33] = "Mk@\u0003\u0014D\u0000$\u0012^*Y\u001b!?\u000fZEra\u001c\u001dI\u0003\u00194C\u000f[9";
        objectArray[34] = "?sS\rH\rds\u001cDq^b'HLq_`2\u001fD\u001e\u000f;.J6";
        Object[] objectArray2 = objectArray;
        objectArray[35] = "xudk\u0017\u000e\"4%,gL\u0013xj~W\u0007}:bm[`/u6#\u0000\u000em}%/g";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$37.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$37.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$37.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$37.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$37.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$37.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$37.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$37.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$37.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$37.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$37.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$37.b(801386393455634L, 0L);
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
        Method method = Rusherhack$37.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$37.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$37.a(l, l2);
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
                clazz3 = Rusherhack$37.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$37.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$37.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$37.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$37.b(801386393455634L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$37.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$37.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$37.b(801386393455634L, 0L);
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
            if (c == 'q' || c == 'b' || c == '\u00e0' || c == 't') {
                field = Rusherhack$37.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'q' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'b' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$37.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fe' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$37.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$37" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$37.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
    private static <T> T replace(Object... args) {
        return null;
    }
}

