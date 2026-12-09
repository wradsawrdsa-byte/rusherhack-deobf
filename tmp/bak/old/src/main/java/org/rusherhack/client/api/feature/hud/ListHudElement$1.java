/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.hud;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class ListHudElement$1
extends ColorSetting {
    private static final long a = RusherhackImpl47.a(3487426851342997419L, -7564100452936322403L, MethodHandles.lookup().lookupClass()).a(236263155557284L);
    private static final Object[] m = new Object[21];
    private static final String[] n = new String[21];

    @Override
    public Color getValue() {
        block5: {
            CallSite callSite;
            long l;
            block4: {
                l = a ^ 0x33656A03F75BL;
                CallSite callSite2 = ListHudElement$1.d("\u00fa", (long)5845574535130016687L, (long)l);
                try {
                    try {
                        callSite = ListHudElement$1.d("\u00fa", (long)5843697718288913594L, (long)l);
                        if (callSite2 != null) break block4;
                        if (ListHudElement$1.d("\u00f8", (Object)callSite, (long)5845616963106618200L, (long)l) == false) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ListHudElement$1.d("\u00fa", (Object)class_1512, (long)5843492768537255548L, (long)l);
                    }
                    callSite = ListHudElement$1.d("\u00fa", (long)5843697718288913594L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw ListHudElement$1.d("\u00fa", (Object)class_1513, (long)5843492768537255548L, (long)l);
                }
            }
            return ListHudElement$1.d("\u00fa", (Object)ListHudElement$1.d("\u00f8", (Object)callSite, (long)5843597531939093178L, (long)l), (int)ListHudElement$1.d("\u00f8", (Object)this, (long)5843436150551470874L, (long)l), (long)5845479970916068967L, (long)l);
        }
        return super.getValue();
    }

    public ListHudElement$1(ListHudElement listHudElement, String string, Color object) {
        ListHudElement$1 listHudElement$1 = object2;
        Object object2 = object;
        object = listHudElement$1;
    }

    @Override
    public boolean isThemeSync() {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x39F2C1A2554AL;
                int[] nArray = HudElement.invoke23();
                try {
                    try {
                        bl = RusherHackAPI.getHudManager().isThemeColorSynced();
                        if (nArray != null) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ListHudElement$1.a(class_1512);
                    }
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw ListHudElement$1.a(class_1513);
                }
            }
            bl = super.isThemeSync();
        }
        return bl;
    }

    static {
        ListHudElement$1.c();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (ListHudElement$1.n[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 38;
            case 1 -> 52;
            case 2 -> 45;
            case 3 -> 43;
            case 4 -> 11;
            case 5 -> 21;
            case 6 -> 39;
            case 7 -> 49;
            case 8 -> 44;
            case 9 -> 47;
            case 10 -> 50;
            case 11 -> 32;
            case 12 -> 25;
            case 13 -> 61;
            case 14 -> 63;
            case 15 -> 13;
            case 16 -> 6;
            case 17 -> 19;
            case 18 -> 34;
            case 19 -> 17;
            case 20 -> 2;
            case 21 -> 26;
            case 22 -> 29;
            case 23 -> 24;
            case 24 -> 28;
            case 25 -> 18;
            case 26 -> 53;
            case 27 -> 62;
            case 28 -> 37;
            case 29 -> 51;
            case 30 -> 4;
            case 31 -> 9;
            case 32 -> 41;
            case 33 -> 27;
            case 34 -> 42;
            case 35 -> 10;
            case 36 -> 35;
            case 37 -> 59;
            case 38 -> 12;
            case 39 -> 54;
            case 40 -> 33;
            case 41 -> 55;
            case 42 -> 36;
            case 43 -> 3;
            case 44 -> 48;
            case 45 -> 16;
            case 46 -> 56;
            case 47 -> 46;
            case 48 -> 1;
            case 49 -> 60;
            case 50 -> 57;
            case 51 -> 23;
            case 52 -> 22;
            case 53 -> 31;
            case 54 -> 7;
            case 55 -> 58;
            case 56 -> 20;
            case 57 -> 14;
            case 58 -> 0;
            case 59 -> 30;
            case 60 -> 5;
            case 61 -> 15;
            case 62 -> 40;
            default -> 8;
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
        ListHudElement$1.n[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = m;
        m[0] = "p\u000fG :}l\u0015E| i|\u0016\u000em$az\u0013T )xvSr{;`z\u000fho+c^-i";
        objectArray[1] = "!\"\u001d;\u001e*=8\u001fg\u0004>-;Tv\u00006+>\u000e;\r/'~\tl\u001f++=T\\$**\u001d\u001b{\r8+\"";
        objectArray[2] = "\t\r2jJ@\u0015\u001706PT\u0005\u0014{'T\\\u0003\u0011!jYE\u000fQ3!YA\u0013\r0jP@\u0002Q\u001d1\\p\n\u001a8!VA";
        objectArray[3] = "\u0017:";
        objectArray[4] = "H9\u001cH7@T#\u001e\u0014-TD U\u0005)\\B%\u000fH$ENe\u001d\u0003$AR9\u001eH-@Ce7\u000f6Ao>\u001f#)PJ.\u0015\u0012a\u0004";
        objectArray[5] = "Qr9'~%Qr.{r*K9.er?LH|<\"";
        objectArray[6] = Boolean.TYPE;
        ListHudElement$1.n[6] = "java/lang/Boolean";
        objectArray[7] = "\u0010G\u001f\u000bX\\\f]\u001dWBH\u001c^VFF@\u001a[\f\u000bKY\u0016\u001b\u000b@^]\u0016[\u001f\u000biF\u0013Z\nvO]\u000b\\\u0016B";
        objectArray[8] = Integer.TYPE;
        ListHudElement$1.n[8] = "java/lang/Integer";
        objectArray[9] = "\u000e\u0006n\u0012M:\u0013\u001360\f7\u000b\u0015";
        objectArray[10] = "\u001e\u0003[\u001am^\u0002\u0019YFwJ\u0012\u001a\u0012WpY\u0014_I@vG\u0002_\u007f[sD\u0003$H]sX";
        objectArray[11] = "O#\n\u0017qvD,\u001bX\u0010xO'\u001f\u0002";
        objectArray[12] = "H\u007f\u0016W\u0006A\u0010zH@bRs.ZD\u0012\u0002\u0016,[\\\r;HhN][^JiVBb";
        objectArray[13] = "\tqbD hPxc\u0011J8YaG\u001027]\u001d0J6fU&g\u0006r%4";
        objectArray[14] = "\bJcm2Z\u001b^ \u001d4\f\u0016g%q\u001e\b\fN7p!aSM\"m%Y\u0005D=w[";
        objectArray[15] = "I3\u0012+?#\u001f:\r1At\u001d%36*|\u00165\u0001!0P\u0017=\u000f!A%\u00174Q`y&Hd\u0013[";
        objectArray[16] = "\u0011\u0011U\u001c\u0003\u0003CA^Xa\u0013TCC^\u0019\u0006TGCN\u0010o\u0010MH\u001cZW\u0013\u0012\u0018^aQ\u0010V\u0014DZ\u0006\\\u0012W%_\bC\u0013\u001e\u001d\\W\u0013Q%";
        objectArray[17] = "b\u0010-CR\u000f4\u00192Y,V &7^IZ\u0010\u001d3TVl*\u001c<^@7g\u001e0\r\u001dS0\u001ejV,";
        objectArray[18] = "3o\u0019=\\)ef\u0006'\"pqJ\u0007*HxnN\u0004)EkQt\u0005&O}\n9\u0007*\u001c nn\u0007pG\u0011";
        objectArray[19] = "V\u007f\u000fZ\u0010F\u000eo\\Yi\u0177o(\t\\\u0011E\u0017xQRT(";
        Object[] objectArray2 = objectArray;
        objectArray[20] = "LUS$h\u0011\u0014P\r3\f\u0004\u001aC<7h\u0016\u001a?\\9aRL\u0007_f1\u0010w";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListHudElement$1.i(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                ListHudElement$1.m[n] = clazz = Class.forName(ListHudElement$1.n[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field e(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field f(Class clazz, String string, Class clazz2) {
        Field field = ListHudElement$1.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListHudElement$1.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = ListHudElement$1.i(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = ListHudElement$1.n[n];
            int n2 = string.indexOf(8);
            Class clazz = ListHudElement$1.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListHudElement$1.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListHudElement$1.e(clazz3, string2, clazz2)) != null) {
                    ListHudElement$1.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListHudElement$1.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListHudElement$1.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListHudElement$1.j(801975897649953L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method e(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method f(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ListHudElement$1.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListHudElement$1.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = ListHudElement$1.i(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = ListHudElement$1.n[n];
                int n3 = string2.indexOf(8);
                clazz3 = ListHudElement$1.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListHudElement$1.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListHudElement$1.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListHudElement$1.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListHudElement$1.j(801975897649953L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListHudElement$1.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListHudElement$1.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListHudElement$1.j(801975897649953L, 0L);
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

    private static MethodHandle c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e2' || c == '\u00eb' || c == '\u00ec' || c == '\u00e7') {
                field = ListHudElement$1.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e2' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00eb' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ec' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListHudElement$1.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fa' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListHudElement$1.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/ListHudElement$1" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListHudElement$1.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

