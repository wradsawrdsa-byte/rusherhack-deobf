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
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Spammer;
import org.rusherhack.core.serialize.TextSerializable;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$49
implements TextSerializable {
    public final List<String> field629;
    private static final long a = RusherhackImpl47.a(5327378581845033133L, 1184765846339689198L, MethodHandles.lookup().lookupClass()).a(32846354232704L);
    private static final Object[] b = new Object[36];
    private static final String[] c = new String[36];

    public Rusherhack$49() {
        Rusherhack$49 c_4D076D = this;
        c_4D076D.field629 = new ArrayList<String>();
    }

    public String invoke2() {
        String string;
        block3: {
            long l = a ^ 0x7FA3C7C99A6FL;
            Rusherhack$49 c_4D076D = this;
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = Spammer.i();
            Object object = this = c_4D076D.field629.iterator();
            while (true) {
                try {
                    if (!object.hasNext()) break;
                    string = (String)this.next();
                    if (string2 != null) break block3;
                }
                catch (class_151 class_1512) {
                    throw Rusherhack$49.a(class_1512);
                }
                String string3 = string;
                object = this;
                stringBuilder.append(string3).append("\r");
            }
            string = stringBuilder.toString();
        }
        return string;
    }

    public boolean invoke28(String object) {
        long l = a ^ 0x2FE45671621DL;
        Rusherhack$49 c_4D076D = stringArray;
        String[] stringArray = object;
        Object object2 = object = c_4D076D;
        ((Rusherhack$49)object2).field629.clear();
        stringArray = stringArray.replace("O", "").split(DrawMode.$("\r"));
        ((Rusherhack$49)object2).field629.addAll((Collection)((Object)Rusherhack$49.a("\u00d4", (Object)stringArray, (long)-3730709163013482325L, (long)l)));
        return (2 ^ 3) != 0;
    }

    public List<String> field283() {
        long l = a ^ 0x1C156A0FC45DL;
        Rusherhack$49 c_4D076D = arrayList;
        ArrayList<String> arrayList = new ArrayList<String>(c_4D076D.field629);
        arrayList.removeIf(String::isBlank);
        return arrayList;
    }

    @Override
    public boolean shouldSerialize(boolean bl) {
        boolean bl2;
        block5: {
            block6: {
                long l = a ^ 0x772379725E8DL;
                String string = Spammer.i();
                boolean bl3 = bl;
                Rusherhack$49 c_4D076D = this;
                try {
                    try {
                        bl2 = bl3;
                        if (string != null) break block5;
                        if (!bl2) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$49.a(class_1512);
                    }
                    return (2 ^ 3) != 0;
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$49.a(class_1513);
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    static {
        Rusherhack$49.a();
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
            case 0 -> 25;
            case 1 -> 33;
            case 2 -> 56;
            case 3 -> 61;
            case 4 -> 36;
            case 5 -> 40;
            case 6 -> 15;
            case 7 -> 5;
            case 8 -> 24;
            case 9 -> 35;
            case 10 -> 45;
            case 11 -> 20;
            case 12 -> 28;
            case 13 -> 58;
            case 14 -> 48;
            case 15 -> 52;
            case 16 -> 51;
            case 17 -> 27;
            case 18 -> 18;
            case 19 -> 13;
            case 20 -> 26;
            case 21 -> 31;
            case 22 -> 3;
            case 23 -> 30;
            case 24 -> 19;
            case 25 -> 55;
            case 26 -> 6;
            case 27 -> 54;
            case 28 -> 14;
            case 29 -> 2;
            case 30 -> 11;
            case 31 -> 32;
            case 32 -> 37;
            case 33 -> 9;
            case 34 -> 12;
            case 35 -> 47;
            case 36 -> 46;
            case 37 -> 57;
            case 38 -> 21;
            case 39 -> 41;
            case 40 -> 39;
            case 41 -> 29;
            case 42 -> 8;
            case 43 -> 53;
            case 44 -> 63;
            case 45 -> 10;
            case 46 -> 43;
            case 47 -> 1;
            case 48 -> 49;
            case 49 -> 17;
            case 50 -> 38;
            case 51 -> 23;
            case 52 -> 16;
            case 53 -> 60;
            case 54 -> 4;
            case 55 -> 22;
            case 56 -> 7;
            case 57 -> 50;
            case 58 -> 44;
            case 59 -> 0;
            case 60 -> 59;
            case 61 -> 42;
            case 62 -> 34;
            default -> 62;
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
        Rusherhack$49.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "9@72'3%Z5n='5Y~\u007f9/3\\$2<+&^~\u02be";
        objectArray[1] = "\u0018@\u001d\u001f1\u000f\u0006H\u0007PS\u0013\u0001U";
        objectArray[2] = "sLI\u0017EpxCXX8hkDQ\u0011";
        objectArray[3] = "\u0019\u0003?\u0011@\u007fl#4\u001eQ0\u0011;'\u0019Xyy";
        objectArray[4] = "\u0005\"#?-X\u001b*9pB_\u001d\",-";
        objectArray[5] = "E\u0019f\u0002,_09m\r=\u0010Q7f\u00069J%";
        objectArray[6] = "cq9\n\u0016\u001bh~(E{\u001fhb\u001c\u000eI\u0002l~,\u000e";
        objectArray[7] = "\rU\u001a5?\u0003\u0013]\u0000zR\u0019\u000bX\t7e\u001f\bZ";
        objectArray[8] = Boolean.TYPE;
        Rusherhack$49.c[8] = "java/lang/Boolean";
        objectArray[9] = Void.TYPE;
        Rusherhack$49.c[9] = "java/lang/Void";
        objectArray[10] = ";V\u0015p}2'L\u0017,g&7O\\=c.1J\u0006pn7=\n\u0000;a#1V\\\u001a}&#i\u001d:j";
        objectArray[11] = ">Mn\u007f\u00197\"Wl#\u0003#2T'2\u0007+4Q}\u007f\n28\u0011o4\n6$Ml\u007f\b-<Rh?\u000fl0Mn\u007f.,2Wh?\u001f\u00104Yl#\u000e,2Z";
        objectArray[12] = "%\u0006Q\u001b6H;\u000eKT~H!\u0004S\u0013wSa7U\u001f|T,\u0006S\u001f";
        objectArray[13] = "^\u0019$\u0004\u0017jU\u00165KjrF\u0011<\u0002{s]\u00146\u0000K";
        objectArray[14] = "!\u0019\u000b\b\u0018;!\u0019\u001cT\u00144;R\u001cJ\u0014!<#N\u0013D";
        objectArray[15] = "\u0014\u0011B@U>\b\u000b@\u001cO*\u0018\b\u000b\rK\"\u001e\rQ@N&\u000b\u000f\u000b\u0247";
        objectArray[16] = "le\u000b]H\u0005rm\u0011\u0012/\u0004cv\u001cH\t\u0002";
        objectArray[17] = "q+l)dpz$}f\u0005~q/y<";
        objectArray[18] = "\u0019-]sw?\u001dsB\u0019\u0537@K|Izs&Nt@)";
        objectArray[19] = "J\u0012\u00123hA\u0014\u0017@aR\u0005\u000b\fN&RG\tUF`m\u0019\f\u0007\u0014Zh\u001fB\u0016_0*\u000e\u001eX/";
        objectArray[20] = "=\u0016\u000f3\u0010%8\u001e\u0006`)9i\u001a\r.D\u0002j\u007fZ;Mr8\u0012\u0016i\u0012:\u0004AS*\u0011;9\u0011\f LC";
        objectArray[21] = "wz52:3\"k$k\u0003(!@1-b2)\u001bt->=|$*(loF";
        objectArray[22] = "\u0013d\u001a3%h\u0017:\u0005Yq\u0017\u0011a\u0016+x'CdS \u0018~E!\u00199(,@d\u0012Y";
        objectArray[23] = "Fe1xqgB;.\u0012\u008c\u0018\u0014'}{v'J\"/)L";
        objectArray[24] = "\u0013\u0004sF\u0018CF\u000f\u007fBz\u0019zSw\u0010\u0013BE\rrBAx";
        objectArray[25] = ",q\u0010@\u0013o(/\u000f*\u0159\u0010~3\\C\u0014/ 6\u000e\u0011..~3YR\u0013~!9\u0004*";
        objectArray[26] = "L+%C+uK,6^QvK5)9:)\\#*XonH'U";
        objectArray[27] = "?7pa\u000fac$;?f8~\u0002  \u001aQ9z?2\u000b,{4?:fhl#\"b\u0000md*q[";
        objectArray[28] = "\u007f\u0012Ew'~*\u0003T.\u001ep6\u000bPtr\u0019w\t\u0000{$&)\fR)\u001e(/\u000bX+y}>\u001a\u0001\u0012";
        objectArray[29] = "J\u001d\u000f\u0018}W\u0014\u0018]JG\u0012\u001e\u001fV\u0018,\u0005s[RO;U\u0018\u0000\bJ$hO\u0007\f\rz\u0003\u0014]\t\u0012GQ\tZ[Kx\u000f\f\b\tq";
        objectArray[30] = "\u0014(\u0007\u007fXV\u0011 \u000e,aQQ,\u0018u\u001dWWA\br\u0011JW$\u000fu\u0002W-";
        objectArray[31] = "\u0015^{Osj\u0010Vr\u001cJe@[WH.\f\u0011\b'T:k\u0017UaWJ2\u0015M&TwbJG{,";
        objectArray[32] = "|*Us i{-FnZl\u007f?cd*p\u0016z\u001csbt+*Cy?\f";
        objectArray[33] = "UA.J\u0002CPI'\u0019;N\bE\"S;\u001b\nP*KZU\u000fY-)";
        objectArray[34] = "&9T\\0\u0007 nL\u0019K\u001a\u00199W^\"\f&gR\fp6 z\u0010\nq\t~\u007fBXK";
        Object[] objectArray2 = objectArray;
        objectArray[35] = "\u000f@\u0010Y-8X\u0003\u001e\u001f\u0013x?B\u000b_zn\u0000\u001c\u000e\r(T\u0006\u0001L\u000b)kX\u0004\u001eY\u0013";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$49.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$49.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$49.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$49.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$49.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$49.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$49.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$49.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$49.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$49.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$49.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$49.b(1223708453824159L, 0L);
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
        Method method = Rusherhack$49.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$49.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$49.a(l, l2);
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
                clazz3 = Rusherhack$49.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$49.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$49.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$49.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$49.b(1223708453824159L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$49.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$49.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$49.b(1223708453824159L, 0L);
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
            if (c == '\u00e3' || c == 'T' || c == 'l' || c == 'N') {
                field = Rusherhack$49.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e3' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'T' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'l' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$49.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'W' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$49.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$49" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$49.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

