/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.window;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public abstract class WindowViewHandlerBase {
    public final WindowHandlerBase windowHandler;
    private static String field37;
    private static final long a;
    private static final Object[] c;
    private static final String[] d;

    public static String $(String string) {
        long l = a ^ 0x49163583E9ABL;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (5 >> 2);
        char[] cArray = new char[n];
        int n3 = 3 << 3 ^ 3 >> 1;
        int unused0 = 5 << 4 ^ 3 << (3 & 5);
        int n4 = n2;
        int n5 = (3 ^ 5) << 4 ^ (2 << 2 ^ (4 ^ 5));
        try {
            while (true) {
                try {
                    if (n4 < 0) break;
                    int n6 = n2--;
                    cArray[n6] = (char)(string2.charAt(n6) ^ n5);
                    if (n2 < 0) break;
                }
                catch (class_151 class_1512) {
                    throw WindowViewHandlerBase.a(class_1512);
                }
                int n7 = n2--;
                cArray[n7] = (char)(string2.charAt(n7) ^ n3);
                n4 = n2;
            }
        }
        catch (class_151 class_1513) {
            throw WindowViewHandlerBase.a(class_1513);
        }
        return new String(cArray);
    }

    /*
     * WARNING - void declaration
     */
    public boolean handleViewMouseClicked(WindowView windowView, double d, double d2, int n) {
        CallSite callSite;
        block5: {
            CallSite callSite2;
            long l = a ^ 0x6DFAFA4D4A92L;
            WindowViewHandlerBase windowViewHandlerBase = callSite2;
            int bl = 2 & 5;
            CallSite callSite3 = WindowViewHandlerBase.a("H", (long)4143601643180572983L, (long)l);
            callSite2 = WindowViewHandlerBase.a("\u00fc", (Object)WindowViewHandlerBase.a("\u00fc", (Object)windowView, (long)4144126959776891657L, (long)l), (long)4143727829547003006L, (long)l);
            while (WindowViewHandlerBase.a("\u00fc", (Object)callSite2, (long)4143735756365198863L, (long)l) != false) {
                int n2;
                block6: {
                    WindowContent windowContent = (WindowContent)((Object)WindowViewHandlerBase.a("\u00fc", (Object)callSite2, (long)4144434086626851481L, (long)l));
                    try {
                        try {
                            callSite = WindowViewHandlerBase.a("\u00fc", (Object)WindowViewHandlerBase.a("\u00fc", (Object)WindowViewHandlerBase.a("G", (Object)windowViewHandlerBase, (long)4143900956023068195L, (long)l), (long)4144354521711099964L, (long)l), (Object)windowContent, (double)d, (double)d2, (int)n, (Object)windowView, (long)4143972341799141666L, (long)l);
                            if (callSite3 == null) break block5;
                            if (callSite3 == null) break block6;
                        }
                        catch (class_151 class_1512) {
                            throw WindowViewHandlerBase.a("H", (Object)class_1512, (long)4144217038138014626L, (long)l);
                        }
                        if (callSite == false) continue;
                    }
                    catch (class_151 class_1513) {
                        throw WindowViewHandlerBase.a("H", (Object)class_1513, (long)4144217038138014626L, (long)l);
                    }
                    n2 = 5 >> 2;
                }
                var10_8 = n2;
                if (callSite3 != null) continue;
            }
            callSite = var10_8;
        }
        return (boolean)callSite;
    }

    public void handleRenderViewContent(WindowView object, double d, double d2) {
        long l = a ^ 0x3E9ACFE220F6L;
        WindowViewHandlerBase windowViewHandlerBase = object2;
        Object object2 = object;
        object = windowViewHandlerBase;
        ((WindowView)object2).renderViewContent(d, d2);
    }

    public WindowViewHandlerBase(WindowHandlerBase object) {
        WindowViewHandlerBase windowViewHandlerBase = object2;
        Object object2 = object;
        object = windowViewHandlerBase;
        object();
        ((WindowViewHandlerBase)object).windowHandler = object2;
    }

    public static void string103(String string) {
        field37 = string;
    }

    public static String y() {
        return field37;
    }

    static {
        a = RusherhackImpl47.a(789767324730938969L, 8482910890576355434L, MethodHandles.lookup().lookupClass()).a(19632952558693L);
        long l = a ^ 0x7539D6DFFD2L;
        c = new Object[28];
        d = new String[28];
        WindowViewHandlerBase.a();
        if (WindowViewHandlerBase.y() == null) {
            WindowViewHandlerBase.string103("bcEZpc");
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (d[n3] != null) {
            return n3;
        }
        Object object = c[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 6;
            case 1 -> 55;
            case 2 -> 53;
            case 3 -> 42;
            case 4 -> 14;
            case 5 -> 5;
            case 6 -> 27;
            case 7 -> 21;
            case 8 -> 17;
            case 9 -> 35;
            case 10 -> 40;
            case 11 -> 62;
            case 12 -> 22;
            case 13 -> 9;
            case 14 -> 19;
            case 15 -> 38;
            case 16 -> 47;
            case 17 -> 33;
            case 18 -> 11;
            case 19 -> 10;
            case 20 -> 24;
            case 21 -> 3;
            case 22 -> 43;
            case 23 -> 25;
            case 24 -> 59;
            case 25 -> 32;
            case 26 -> 15;
            case 27 -> 39;
            case 28 -> 51;
            case 29 -> 31;
            case 30 -> 34;
            case 31 -> 30;
            case 32 -> 4;
            case 33 -> 48;
            case 34 -> 0;
            case 35 -> 61;
            case 36 -> 13;
            case 37 -> 56;
            case 38 -> 16;
            case 39 -> 7;
            case 40 -> 41;
            case 41 -> 12;
            case 42 -> 1;
            case 43 -> 54;
            case 44 -> 44;
            case 45 -> 37;
            case 46 -> 8;
            case 47 -> 60;
            case 48 -> 50;
            case 49 -> 36;
            case 50 -> 2;
            case 51 -> 28;
            case 52 -> 29;
            case 53 -> 52;
            case 54 -> 46;
            case 55 -> 18;
            case 56 -> 23;
            case 57 -> 45;
            case 58 -> 58;
            case 59 -> 26;
            case 60 -> 49;
            case 61 -> 63;
            case 62 -> 20;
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
        WindowViewHandlerBase.d[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = c;
        c[0] = "T\"\fpN\u001a_-\u001d?3\u0002L*\u0014v";
        objectArray[1] = Integer.TYPE;
        WindowViewHandlerBase.d[1] = "java/lang/Integer";
        objectArray[2] = Character.TYPE;
        WindowViewHandlerBase.d[2] = "java/lang/Character";
        objectArray[3] = "n'\t\"\u001ezr=\u000b~\u0004nb>@o\u0000fd;\u001a\"\r\u007fh{\u001beBxh;\nc\u001b!V<\u0000h\u0003xW<\u000b{$no1\u0002i\u001eM`&\u000b";
        objectArray[4] = "py;%\u000espy,y\u0002|j2,g\u0002imC~>R";
        objectArray[5] = ";>1\u0002IQ%6+M.P4-&\u0017\bV";
        objectArray[6] = "\tkw9&>\u0002dfvG0\tob,";
        objectArray[7] = "\u0002M}I\u0015\b\u001eW\u007f\u0015\u000f\u001c\u000eT4\u0004\u000b\u0014\bQnI\u0006\r\u0004\u0011o\u000eI\n\u0004Q~\b\u0010S:Vt\u0003\b\n%^t\u0003\u000b\u0018\u001f}{\u0014\u0002";
        objectArray[8] = "[@\u0012\u0017T\u0012GZ\u0010KN\u0006WY[ZJ\u000eQ\\\u0001\u0017G\u0017]\u001c\u0000P\b\u0010]\\\u0011VQIc[\u001b]I\u0010w]\u001bMC\t@z\u0014WB\u000bQ@7XU\u0002";
        objectArray[9] = "$@W=o,8ZUau8(Y\u001epq0.\\D=|)\"\u001cEz3.\"\\T|jw(]^gx7?\u001cgzs=$Es|s-.\\D";
        objectArray[10] = Double.TYPE;
        WindowViewHandlerBase.d[10] = "java/lang/Double";
        objectArray[11] = "=##T3i!9!\b)}1:j\u0019-u7?0T l;\u007f1\u0013ok;? \u001562$8!\roK;? \u00156J;43";
        objectArray[12] = Boolean.TYPE;
        WindowViewHandlerBase.d[12] = "java/lang/Boolean";
        objectArray[13] = "\u0018\u0004$D\u007fI\u0006\f>\u000b\u001dU\u0001\u0011";
        objectArray[14] = Void.TYPE;
        WindowViewHandlerBase.d[14] = "java/lang/Void";
        objectArray[15] = ">N;\u0019/T\"\u0017P\r%L9=,f|\u001a)\u0014:\u001a7\u001c-OP_4\u001e9\u0019?])E t";
        objectArray[16] = "!Yeb(\ft\u001b;$Q\f|\u000550+(p\u000e&\u00166\u0010m\u000e?!QIx\u001b)/ \u0004!\u0007?]n\u001fi\u0013+,#Fu\u0005Yl+\u0019x\u0000(e:\u0011{c";
        objectArray[17] = "e\u0002\u0014[sZ>\u0002\u001a\u0003\tC_\u0002\u0012\u000bwU3K\u0001\bv*dPBLvF-CAM\t";
        objectArray[18] = "\u0014)xO\u0010&B#rWwyB>44K{\u0016)'R\f`@3H";
        objectArray[19] = "2\\b\u0013Fe3\u0001=\f7`b\u001f\u0015\bQsb\u0005\"/^ic\u00073\u001572s\u001d3\u0016K`f\u0012'o";
        objectArray[20] = " \f\u001e\u0013/fr\u0019\u0011\u0007Vzt\u0016\f\u001a;_z\r\u001b\u0013\u001d~|\u001b\u0003\u0013:\u001a#\u0014Y\u0007<|~J\f\u0001V%t\b\u0010\f'h-\u0014\u0006~ise\u0000\u0012\u000f$*y\u0016`Gip}\u001a\u001c\fot&pPDj%d\n\u0005\u00064c\u001d@\u001aD,w'\u000e\u001e\u001e-\u001a";
        objectArray[21] = "\u0019saD2}Bso\u001cHrB.bJ7MJ.bI%w#u1\u00114|ItlN+";
        objectArray[22] = "lf\f_4,9$R\u0019M91 {\u0007+*1:L`|421U\u0001)od\"0";
        objectArray[23] = "\u0015U!\u0012X\r\t\fJ\t_\u001a\u0007\u0013*m\u000bC\u0002\u000f \u0011@E\u0006TJ";
        objectArray[24] = "pg?^}7%<iM\u00187=h+Zd1;\u0005jT(-&<<^\"5A";
        objectArray[25] = "\u0011{\u0007&#hJ{\t~Yi+=R$&rZ!\u000bO";
        objectArray[26] = "(\u001a_w4+s\u001aQ/N\u0479\u0012\\\nu11c@S\u001e\u007f!}HSov0uK0";
        Object[] objectArray2 = objectArray;
        objectArray[27] = "X@\u000e\u0001g@\u000eJ\u0004\u0019\u0000\u0019\n\\x\u0017p\u0005c\u0017D@z\u0014YY@\u001a{y";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = WindowViewHandlerBase.a(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                WindowViewHandlerBase.c[n] = clazz = Class.forName(d[n]);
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
        Field field = WindowViewHandlerBase.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = WindowViewHandlerBase.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = WindowViewHandlerBase.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = WindowViewHandlerBase.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = WindowViewHandlerBase.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = WindowViewHandlerBase.a(clazz3, string2, clazz2)) != null) {
                    WindowViewHandlerBase.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = WindowViewHandlerBase.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        WindowViewHandlerBase.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = WindowViewHandlerBase.b(465614749108830L, 0L);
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
        Method method = WindowViewHandlerBase.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = WindowViewHandlerBase.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = WindowViewHandlerBase.a(l, l2);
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
                String string2 = d[n];
                int n3 = string2.indexOf(8);
                clazz3 = WindowViewHandlerBase.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = WindowViewHandlerBase.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = WindowViewHandlerBase.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        WindowViewHandlerBase.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = WindowViewHandlerBase.b(465614749108830L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = WindowViewHandlerBase.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        WindowViewHandlerBase.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = WindowViewHandlerBase.b(465614749108830L, 0L);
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
            if (c == 'G' || c == '\u00d9' || c == 'a' || c == 'R') {
                field = WindowViewHandlerBase.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'G' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d9' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'a' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = WindowViewHandlerBase.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'H' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = WindowViewHandlerBase.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/window/WindowViewHandlerBase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(WindowViewHandlerBase.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

