/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.player;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_243;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public class EventMove
extends EventCancellable {
    private double field307;
    private double field121;
    private double B;
    private static String field496;
    private static final long a;
    private static final Object[] e;
    private static final String[] i;

    public double getX() {
        long l = a ^ 0x2A83B514835EL;
        return this.field307;
    }

    public void setY(double d) {
        long l = a ^ 0xCE4E88BD2B9L;
        this.B = d;
    }

    public class_243 getMotion() {
        long l = a ^ 0x57BF6BC3A9C0L;
        return new class_243(this.field307, this.B, this.field121);
    }

    public void setX(double d) {
        long l = a ^ 0x8B70568EB30L;
        this.field307 = d;
    }

    public void setMotion(class_243 object) {
        long l = a ^ 0x76F49D5BFCA0L;
        EventMove eventMove = object2;
        Object object2 = object;
        object = eventMove;
        ((EventMove)object).setMotion(((class_243)object2).field_1352, ((class_243)object2).field_1351, ((class_243)object2).field_1350);
    }

    public EventMove(class_243 object) {
        long l = a ^ 0x735F2DFEE426L;
        EventMove eventMove = object2;
        Object object2 = object;
        Object object3 = object = eventMove;
        ((EventMove)object3).setMotion((class_243)object2);
    }

    public double getZ() {
        long l = a ^ 0x3464F6DF73E3L;
        return this.field121;
    }

    public void setMotion(double d, double d2, double d3) {
        long l = a ^ 0x549CC4684EEL;
        EventMove eventMove = this;
        this.field307 = d;
        eventMove.B = d2;
        eventMove.field121 = d3;
    }

    public void setZ(double d) {
        long l = a ^ 0x5D4CF4CB2D0L;
        this.field121 = d;
    }

    public double getY() {
        long l = a ^ 0x6A68B4CFFC74L;
        return this.B;
    }

    @Override
    public Stage getPreferredStage() {
        long l = a ^ 0x70EEB936E69AL;
        return Stage.PRE;
    }

    public static void x(String string) {
        field496 = string;
    }

    public static String invoke6() {
        return field496;
    }

    static {
        a = RusherhackImpl47.a(-7796426314507117248L, 5397681329688782805L, MethodHandles.lookup().lookupClass()).a(225666044015854L);
        long l = a ^ 0x54D4F746649FL;
        e = new Object[18];
        i = new String[18];
        EventMove.c();
        if (EventMove.invoke6() != null) {
            EventMove.x("LDlXFb");
        }
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 12;
            case 1 -> 38;
            case 2 -> 52;
            case 3 -> 37;
            case 4 -> 42;
            case 5 -> 14;
            case 6 -> 6;
            case 7 -> 40;
            case 8 -> 59;
            case 9 -> 54;
            case 10 -> 44;
            case 11 -> 2;
            case 12 -> 34;
            case 13 -> 60;
            case 14 -> 48;
            case 15 -> 33;
            case 16 -> 63;
            case 17 -> 62;
            case 18 -> 31;
            case 19 -> 0;
            case 20 -> 36;
            case 21 -> 58;
            case 22 -> 46;
            case 23 -> 23;
            case 24 -> 55;
            case 25 -> 29;
            case 26 -> 1;
            case 27 -> 61;
            case 28 -> 4;
            case 29 -> 53;
            case 30 -> 26;
            case 31 -> 43;
            case 32 -> 32;
            case 33 -> 28;
            case 34 -> 27;
            case 35 -> 19;
            case 36 -> 24;
            case 37 -> 5;
            case 38 -> 57;
            case 39 -> 50;
            case 40 -> 11;
            case 41 -> 15;
            case 42 -> 35;
            case 43 -> 17;
            case 44 -> 13;
            case 45 -> 30;
            case 46 -> 16;
            case 47 -> 45;
            case 48 -> 8;
            case 49 -> 49;
            case 50 -> 21;
            case 51 -> 7;
            case 52 -> 10;
            case 53 -> 22;
            case 54 -> 18;
            case 55 -> 41;
            case 56 -> 39;
            case 57 -> 25;
            case 58 -> 47;
            case 59 -> 51;
            case 60 -> 3;
            case 61 -> 56;
            case 62 -> 9;
            default -> 20;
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
        EventMove.i[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = e;
        e[0] = "@+\"fXr\\1 :BfL2k+FnJ71fKwFw >Oi[*k8FfV<7foqJ71\u0005EqJ";
        objectArray[1] = Double.TYPE;
        EventMove.i[1] = "java/lang/Double";
        objectArray[2] = "tG\u0005g+[tG\u0012;'Tn\f\u0012%'Ai}C}u";
        objectArray[3] = Void.TYPE;
        EventMove.i[3] = "java/lang/Void";
        objectArray[4] = "\u0000[]\u0013\u0001#\u000bTL\\|;\u0018SE\u0015";
        objectArray[5] = "b\u00107#M9~\n5\u007fW-n\t~nP>hL5{Z\"yL#y^+hL\u0003y^+h";
        objectArray[6] = "\u001cy'O{'\u0017v6\u0000\u001a)\u001c}2Z";
        objectArray[7] = "\u0015s?PK}\f :\"\u02bfDEp&\u001f\u001c#\u00060=\u0013";
        objectArray[8] = "KHg\u0018`$R\u001bbj\u0159\u001d\u001bK~W7zX\u000be[";
        objectArray[9] = "{Kr\u0007)W8T8BOR#[&V\u0018\u0005y\u000bx:v\u00072\u000by]5G)\u0007";
        objectArray[10] = "|<\u001b\u0018>\u0013:4\r\u0006Q'\u001d\u0000aY \u0005=\"\r\u001f(\u0013#";
        objectArray[11] = "Yw\"/wj@$']\u00ceS\u000b#;1t*V06b\u001b";
        objectArray[12] = "\u000f\u0018o;>XL\u0007%~X]W\b;j\u000f\n\rXf\u0006a\bFXda\"H]T";
        objectArray[13] = "J(L]\u001d`S{I/;Y\u001a+U\u0012J>YkN\u001e";
        objectArray[14] = ",\\|\u001b?'5\u000fyi#\u001e~\be\u0005<g#\u001bhVS$ _~\u0007i/:\nmi";
        objectArray[15] = "B\u0018S\fy{\u0001\u0007\u0019I\u001f~\u001a\b\u0007]H)@X[1&+\u000bXXVek\u0010T";
        objectArray[16] = "B3\u0017\tg\u0005[`\u0012{pQWN\u0019\u0007j[M\u000bG@{\u0001\u0010l\u0004\u0000`\r+2E\u000b6\u0007Lq\u0005\u0010:<\u00120\u000eF0[Qp\u0015J\u000b\u0006N0\u0015\u00151\rTe\u0006{";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "\\S\u0011.KUE\u0000\u0014\\\\\u0001I.\u001f F\u000bSkA!\u0017QS\u0000\u0002>]\u00145Q\u001dgL\u0002\u000fZ\u00072_l";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventMove.i(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                EventMove.e[n] = clazz = Class.forName(i[n]);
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
        Field field = EventMove.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventMove.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = EventMove.i(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = EventMove.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventMove.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventMove.e(clazz3, string2, clazz2)) != null) {
                    EventMove.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventMove.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventMove.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventMove.j(480088994036201L, 0L);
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
        Method method = EventMove.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventMove.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = EventMove.i(l, l2);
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
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = EventMove.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventMove.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventMove.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventMove.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventMove.j(480088994036201L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventMove.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventMove.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventMove.j(480088994036201L, 0L);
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
            if (c == 'H' || c == 'P' || c == '\u00e3' || c == '\u00d6') {
                field = EventMove.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'H' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'P' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventMove.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 's' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventMove.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/events/player/EventMove" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventMove.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}

