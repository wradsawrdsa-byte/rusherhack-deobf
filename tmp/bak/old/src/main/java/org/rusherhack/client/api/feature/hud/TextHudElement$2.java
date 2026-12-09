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
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class TextHudElement$2
extends ColorSetting {
    private static final long a = RusherhackImpl47.a(7476287198529417933L, -4067234857325650824L, MethodHandles.lookup().lookupClass()).a(1451617284681L);
    private static final Object[] m = new Object[21];
    private static final String[] n = new String[21];

    public TextHudElement$2(TextHudElement textHudElement, String string, Color object) {
        TextHudElement$2 textHudElement$2 = object2;
        Object object2 = object;
        object = textHudElement$2;
    }

    @Override
    public Color getValue() {
        block5: {
            CallSite callSite;
            long l;
            block4: {
                l = a ^ 0x15C0F4560B82L;
                CallSite callSite2 = TextHudElement$2.d("\u00f1", (long)5845572653380406610L, (long)l);
                try {
                    try {
                        callSite = TextHudElement$2.d("\u00f1", (long)5843680352169624284L, (long)l);
                        if (callSite2 != null) break block4;
                        if (TextHudElement$2.d("\u00c4", (Object)callSite, (long)5845648890406951061L, (long)l) == false) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw TextHudElement$2.d("\u00f1", (Object)class_1512, (long)5845212116245665431L, (long)l);
                    }
                    callSite = TextHudElement$2.d("\u00f1", (long)5843680352169624284L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw TextHudElement$2.d("\u00f1", (Object)class_1513, (long)5845212116245665431L, (long)l);
                }
            }
            return TextHudElement$2.d("\u00f1", (Object)TextHudElement$2.d("\u00c4", (Object)callSite, (long)5843598890220996870L, (long)l), (int)TextHudElement$2.d("\u00c4", (Object)this, (long)5843422001026898761L, (long)l), (long)5845530183389330103L, (long)l);
        }
        return super.getValue();
    }

    @Override
    public boolean isThemeSync() {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x1F575FF7A993L;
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
                        throw TextHudElement$2.a(class_1512);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw TextHudElement$2.a(class_1513);
                }
            }
            bl = super.isThemeSync();
        }
        return bl;
    }

    static {
        TextHudElement$2.c();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (TextHudElement$2.n[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 45;
            case 1 -> 22;
            case 2 -> 13;
            case 3 -> 48;
            case 4 -> 8;
            case 5 -> 43;
            case 6 -> 33;
            case 7 -> 38;
            case 8 -> 36;
            case 9 -> 32;
            case 10 -> 55;
            case 11 -> 59;
            case 12 -> 10;
            case 13 -> 58;
            case 14 -> 50;
            case 15 -> 3;
            case 16 -> 20;
            case 17 -> 25;
            case 18 -> 61;
            case 19 -> 6;
            case 20 -> 24;
            case 21 -> 26;
            case 22 -> 16;
            case 23 -> 56;
            case 24 -> 11;
            case 25 -> 44;
            case 26 -> 0;
            case 27 -> 1;
            case 28 -> 15;
            case 29 -> 5;
            case 30 -> 23;
            case 31 -> 60;
            case 32 -> 27;
            case 33 -> 39;
            case 34 -> 9;
            case 35 -> 28;
            case 36 -> 46;
            case 37 -> 51;
            case 38 -> 49;
            case 39 -> 2;
            case 40 -> 17;
            case 41 -> 4;
            case 42 -> 40;
            case 43 -> 52;
            case 44 -> 34;
            case 45 -> 35;
            case 46 -> 42;
            case 47 -> 7;
            case 48 -> 63;
            case 49 -> 54;
            case 50 -> 12;
            case 51 -> 47;
            case 52 -> 14;
            case 53 -> 29;
            case 54 -> 21;
            case 55 -> 57;
            case 56 -> 31;
            case 57 -> 41;
            case 58 -> 30;
            case 59 -> 18;
            case 60 -> 37;
            case 61 -> 53;
            case 62 -> 62;
            default -> 19;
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
        TextHudElement$2.n[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = m;
        m[0] = "\u0005&`m]7\u0019<b1G#\t?) C+\u000f:smN2\u0003za&N6\u001f&bmG7\u000ezS&W6\"!c\u0006C'\u00071i7\u000bp";
        objectArray[1] = "\u0019<U(\nJ\u0004)\r\nKG\u001c/";
        objectArray[2] = "0\u000bGG$r,\u0011E\u001b>f<\u0012\u000e\n:n:\u0017TG7w6Wr\u001c%o:\u000bh\b5l\u001e)i";
        objectArray[3] = "x\u0019{:5\u0006d\u0003yf/\u0012t\u00002w+\u001ar\u0005h:&\u0003~Eom4\u0007r\u00062]\u000f\u0006s&}z&\u0014r\u0019";
        objectArray[4] = "]wrDRTAmp\u0018H@Qn;\tLHWkaDAQ[+s\u000fAUGwpDHTV+]\u001fDd^`x\u000fNU";
        objectArray[5] = "\u001d$";
        objectArray[6] = Boolean.TYPE;
        TextHudElement$2.n[6] = "java/lang/Boolean";
        objectArray[7] = "\r\u0015DTZ\u0013\r\u0015S\bV\u001c\u0017^S\u0016V\t\u0010/\u0001O\u0006";
        objectArray[8] = "\u0000\u0000YN1_\u001c\u001a[\u0012+K\f\u0019\u0010\u0003/C\n\u001cJN\"Z\u0006\\M\u00057^\u0006\u001cYN\u0000E\u0003\u001dL3&^\u001b\u001bP\u0007";
        objectArray[9] = Integer.TYPE;
        TextHudElement$2.n[9] = "java/lang/Integer";
        objectArray[10] = "Le$/\"|P\u007f&s8h@|mb?{F96u9eP9\u0000n<fQB7h<z";
        objectArray[11] = "P]JIt\f[R[\u0006\u0015\u0002PY_\\";
        objectArray[12] = "\u0007+\u0005cqV\u0005g\u0003Xx@\u0016H\u0013<j@j/E?o\u0016\u0014,\bgz-";
        objectArray[13] = ",kv\u0015\u0016I)cb\ts^|gE\u0010\u000bQx\u001b2\u000fM[{kkL\u0013\n\u0011";
        objectArray[14] = "Zi\re\u000fq\u001bi\u0017`wx\u000eq2|\u001bR\nk\u001bn\u001amc7I\u007f\rr[i\u001f>\u0012\u0017";
        objectArray[15] = "\u0007A6ijDY\u0017wv\u000f\u0013P\u0006\u0013~d\u001b[\u0016!i~7Z\u001e/i\u000fE\u0002\u001d0(qFOE%\u0013";
        objectArray[16] = "+ctxC\u000figs)-\u000en4{jU\u001bn0{z\\r-bzi\u0016\f./\"|-Locw{]\u0015,=&\u0011\u0014Ms%&o\u0017\u0000+0\u001d";
        objectArray[17] = "\u001f\u000f[*o7AY\u001a5\nn^hE=obnSA7pTTRN=f\u000f\u0019TZook\u0018L\u00152\n";
        objectArray[18] = ")Jj|2jw\u001c+cW3h>pa=;w:sb0(H\u0000rm:>\u0013Mtyh7wLl65R";
        objectArray[19] = " W^\bvZ$YF^\u0011\u017d\u001bR@Lr\u001d`\fS\\z\"";
        Object[] objectArray2 = objectArray;
        objectArray[20] = "sW\u0019&\u0000\u0018q\u001b\u001f\u001d\u000fc#\u0003Y|\u0003\\w\u001bXbf^wU\u0007xY\noT\u0019\u001d";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = TextHudElement$2.i(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                TextHudElement$2.m[n] = clazz = Class.forName(TextHudElement$2.n[n]);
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
        Field field = TextHudElement$2.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = TextHudElement$2.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = TextHudElement$2.i(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = TextHudElement$2.n[n];
            int n2 = string.indexOf(8);
            Class clazz = TextHudElement$2.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextHudElement$2.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextHudElement$2.e(clazz3, string2, clazz2)) != null) {
                    TextHudElement$2.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextHudElement$2.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextHudElement$2.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextHudElement$2.j(821084657138814L, 0L);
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
        Method method = TextHudElement$2.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = TextHudElement$2.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = TextHudElement$2.i(l, l2);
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
                String string2 = TextHudElement$2.n[n];
                int n3 = string2.indexOf(8);
                clazz3 = TextHudElement$2.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextHudElement$2.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextHudElement$2.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextHudElement$2.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextHudElement$2.j(821084657138814L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextHudElement$2.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextHudElement$2.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextHudElement$2.j(821084657138814L, 0L);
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
            if (c == 'F' || c == '\u00cc' || c == 't' || c == '\u00db') {
                field = TextHudElement$2.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'F' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00cc' ? lookup.findSetter(clazz, string2, clazz2) : (c == 't' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = TextHudElement$2.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = TextHudElement$2.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/TextHudElement$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(TextHudElement$2.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

