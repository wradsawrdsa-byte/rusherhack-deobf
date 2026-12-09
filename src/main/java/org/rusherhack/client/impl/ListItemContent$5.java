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
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.impl.ResizeableWindow$2;
import org.rusherhack.client.impl.ListView$4;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.RenderImpl4;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.local.LocalAccess;

public final class ListItemContent$5
extends ListItemContent {
    public final /* synthetic */ ResizeableWindow$2 string36;
    private final ListView$4 field565;
    private final T field262;
    private static final long c = RusherhackImpl47.a(-2383579758279165932L, 8217145495487829819L, MethodHandles.lookup().lookupClass()).a(49991414180795L);
    private static final String d;
    private static final Object[] e;
    private static final String[] f;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public ListItemContent$5(ResizeableWindow$2 c_1842E9, Object object, ListView$4 windowContent) {
        super(c_1842E9, (ListView<?>)windowContent);
        ListItemContent$5 c_8FCD42 = windowContent2;
        WindowContent windowContent2 = windowContent;
        WindowContent windowContent3 = windowContent = c_8FCD42;
        ((ListItemContent$5)windowContent).string36 = c_1842E9;
        ((ListItemContent$5)windowContent3).field262 = object;
        ((ListItemContent$5)windowContent3).field565 = windowContent2;
    }

    @Override
    public void onDoubleClick() {
        long l = c ^ 0x1345B78DD02AL;
        ((ListSetting)this.string36.field204.field613()).remove(this.field262);
        this.string36.invoke128 = (2 ^ 3) != 0;
    }

    @Override
    public String getAsString(ListView$Column listView$Column) {
        String string;
        block10: {
            int n;
            long l = c ^ 0x484E109B84C6L;
            boolean bl = ResizeableWindow$2.invoke19();
            ListItemContent$5 c_8FCD42 = this;
            int n2 = n = 3 ^ 3;
            while (true) {
                block11: {
                    if (n2 >= c_8FCD42.field565.field273.length) break;
                    String[] stringArray = c_8FCD42.field565.field273[n];
                    try {
                        try {
                            string = listView$Column.getName();
                            if (bl) break block10;
                            n2 = string.equalsIgnoreCase((String)stringArray) ? 1 : 0;
                            if (bl) continue;
                        }
                        catch (class_151 class_1512) {
                            throw ListItemContent$5.b(class_1512);
                        }
                        if (n2 != 0) {
                        }
                        break block11;
                    }
                    catch (class_151 class_1513) {
                        throw ListItemContent$5.b(class_1513);
                    }
                    stringArray = ((ListSetting)c_8FCD42.string36.field204.field613()).getElementAttributes(c_8FCD42.field262);
                    try {
                        try {
                            n2 = stringArray.length;
                            if (bl) continue;
                            if (n2 <= n) break block11;
                        }
                        catch (class_151 class_1514) {
                            throw ListItemContent$5.b(class_1514);
                        }
                        return stringArray[n];
                    }
                    catch (class_151 class_1515) {
                        throw ListItemContent$5.b(class_1515);
                    }
                }
                n2 = ++n;
            }
            string = RenderImpl4.invoke117(d);
        }
        return string;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        e = new Object[29];
        f = new String[29];
        ListItemContent$5.c();
        long l = c ^ 0x5C3EE5D8C287L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00cbn\u001c\u00aaD\u00e5\u009e|".getBytes("ISO-8859-1"));
                d = ListItemContent$5.a(byArray3).intern();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static class_151 b(class_151 class_1512) {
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

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 57;
            case 1 -> 24;
            case 2 -> 41;
            case 3 -> 4;
            case 4 -> 11;
            case 5 -> 58;
            case 6 -> 17;
            case 7 -> 10;
            case 8 -> 14;
            case 9 -> 61;
            case 10 -> 63;
            case 11 -> 36;
            case 12 -> 48;
            case 13 -> 16;
            case 14 -> 7;
            case 15 -> 27;
            case 16 -> 49;
            case 17 -> 34;
            case 18 -> 5;
            case 19 -> 42;
            case 20 -> 8;
            case 21 -> 60;
            case 22 -> 3;
            case 23 -> 1;
            case 24 -> 20;
            case 25 -> 59;
            case 26 -> 47;
            case 27 -> 23;
            case 28 -> 0;
            case 29 -> 43;
            case 30 -> 29;
            case 31 -> 25;
            case 32 -> 28;
            case 33 -> 40;
            case 34 -> 35;
            case 35 -> 44;
            case 36 -> 51;
            case 37 -> 38;
            case 38 -> 37;
            case 39 -> 26;
            case 40 -> 9;
            case 41 -> 2;
            case 42 -> 50;
            case 43 -> 52;
            case 44 -> 62;
            case 45 -> 39;
            case 46 -> 13;
            case 47 -> 31;
            case 48 -> 32;
            case 49 -> 30;
            case 50 -> 46;
            case 51 -> 53;
            case 52 -> 45;
            case 53 -> 19;
            case 54 -> 22;
            case 55 -> 12;
            case 56 -> 33;
            case 57 -> 18;
            case 58 -> 15;
            case 59 -> 54;
            case 60 -> 6;
            case 61 -> 21;
            case 62 -> 55;
            default -> 56;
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
        ListItemContent$5.f[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = e;
        e[0] = "f%\u0018%7Kz?\u001ay-_j<Qh)Wl9\u000b%,Sy;Q\u02be";
        objectArray[1] = "\u000e\\P#?2\u0005SAl^<\u000eXE6";
        objectArray[2] = "5}'ylw)g%%vc9dn4rk?a4ywo*cn\u0274";
        objectArray[3] = Boolean.TYPE;
        ListItemContent$5.f[3] = "java/lang/Boolean";
        objectArray[4] = "S\u001a@HiiO\u0000B\u0014s}_\u0003\t\u0005wuY\u0006SHrqL\u0004\t\u0567";
        objectArray[5] = "\":\u001fE\"#> \u001d\u001987.#V\b?$(f\u000b\u000e$\"$&\u001fE\u000339<\u0011\u00057";
        objectArray[6] = "hk\t_F{tq\u000b\u0003\\odr@\u0012[|b7\u001d\u0014@znw\t_xgtm=\u0014@znw\t";
        objectArray[7] = "_h\u0010|<(Cr\u0012 &<SqY1\"4Ut\u0003|'0@vY\u043d";
        objectArray[8] = "5F\u007f6W\n)\\}jM\u001e9_6{I\u0016?Zl6L\u0012*X6j@\u0011>Qj6\u013c";
        objectArray[9] = "e\r}zj\u007fn\u0002l5\u0017g}\u0005e|";
        objectArray[10] = "%~M=l\u001d9dOav\t)g\u0004pr\u0001/b^=w\u0005:`\u0004i";
        objectArray[11] = "\u0018\u0007oi9\u000em'df(A\u0010?wa!\bx";
        objectArray[12] = "\u0005xM/\u001ckpXF \r$\r@U'\u0004me";
        objectArray[13] = "!92XOM!9%\u0004CB;r%\u001aCW<\u0003wC\u0013";
        objectArray[14] = "\r\u0007\u001b<1J\u0011\u001d\u0019`+^\u0001\u001eRq/V\u0007\u001b\b<\"O\u000b[\t{mH\u000b\u001b\u0018}4\u0011\u0014\u001c\u0019ems\u000b\u0006\bD*Z\u0015Q?}/J\u000f\u001b";
        objectArray[15] = "1N\u001e%,N`JA;\u0011\u04c7\f\n\u0006(lD0X\u001a|+\"2H\u0015:w\u001e`TA}\u0011";
        objectArray[16] = "x@L/[g>B\u0014\u0012\u049dY|[I+Q3=K\rl";
        objectArray[17] = "/7\u0010\t\u0000\"c:CQa2~%>W\f8~?\u000fz\u001d!i8\u0019N\u001d0hYJ_\u001c-#aNO\u0006b\u0013i\u0011]_ax?\u0015^\u001a]";
        objectArray[18] = "=x8\u001f/N{z`\"\u0257p?m{R%H;}a\u001d";
        objectArray[19] = "\u0007c2\u001c\u0004XFsv[4\u026c81kK\n\u000eSgoHO";
        objectArray[20] = "%lr/E\u0019cn*\u0012\u01d1''t.,CKny4r";
        objectArray[21] = "Jx\u0006\u0010\u000bZ\u0018dRWm\u000b\ry\u0000\t\u0016'\u001bb\u000e\u0017\u0000-\u001d\u007f\u0004mS\u001a\u001by\u000fQ\u0001\u0006O>iW\t\u0018\t<\u000fV\u001f\u000f\u001d\u0004";
        objectArray[22] = "$y\u007f!: mte\u007f\u0006\u0550\u001d\"ya{t{#ovo";
        objectArray[23] = "G\u0017\\~\u00074MTZqm\u051f|\u0013H,\n>\u0003TV:\u0010F";
        objectArray[24] = "DQZH\u0010`\b\\\t\u0010qe\u0015Z^\f\u001c\u001fASD\u0002A'EC^Mq%\u001cADJ\u0017$\nVPr";
        objectArray[25] = "?o\u0012!q\u0019ymJ\u001c!'5\u007fIzvMesUbK\u0016msJ!!FaoR\u001c";
        objectArray[26] = "-\ru P?d\u0000o~l\u016b\u0014Vs`\u0011krWew\u0005S";
        objectArray[27] = "~'Jbu 7*P<I\u01adG{\u0011.#r )B0w";
        Object[] objectArray2 = objectArray;
        objectArray[28] = "~(6KSu *5\u0016bq\"-\u000f\u001d\u0007sOo5\u001b\u001fxs=)OX\u001e";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListItemContent$5.i(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                ListItemContent$5.e[n] = clazz = Class.forName(f[n]);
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
        Field field = ListItemContent$5.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListItemContent$5.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = ListItemContent$5.i(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = ListItemContent$5.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListItemContent$5.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListItemContent$5.e(clazz3, string2, clazz2)) != null) {
                    ListItemContent$5.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListItemContent$5.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListItemContent$5.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListItemContent$5.j(140657628206455L, 0L);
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
        Method method = ListItemContent$5.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListItemContent$5.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = ListItemContent$5.i(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = ListItemContent$5.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListItemContent$5.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListItemContent$5.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListItemContent$5.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListItemContent$5.j(140657628206455L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListItemContent$5.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListItemContent$5.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListItemContent$5.j(140657628206455L, 0L);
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
            if (c == '\u00cc' || c == '\u00fa' || c == 'i' || c == '\u00da') {
                field = ListItemContent$5.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cc' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fa' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'i' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListItemContent$5.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'I' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ListItemContent$5.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ListItemContent$5" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListItemContent$5.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
}

