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
import net.minecraft.class_151;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.impl.RusherhackImpl18;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.ITypeable;
import org.rusherhack.local.LocalAccess;

public abstract class ClickableImpl
implements IClickable,
ITypeable,
IRenderable2D {
    public final /* synthetic */ RusherhackImpl18 invoke51;
    public final RusherhackImpl18 invoke32;
    public final double invoke29;
    private static boolean field354;
    private static final long b;
    private static final Object[] g;
    private static final String[] h;

    @Override
    public boolean charTyped(char c) {
        char c2 = c;
        ClickableImpl c_204AD9 = this;
        return (3 ^ 3) != 0;
    }

    @Override
    public boolean isHovered(double d, double d2) {
        double d3;
        block20: {
            block21: {
                long l = b ^ 0x7BCEB3B87884L;
                boolean bl = ClickableImpl.invoke88();
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                double d4 = d - this.invoke32.method16();
                                                d3 = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                                                if (!bl) break block20;
                                                if (d3 >= 0) {
                                                }
                                                break block21;
                                            }
                                            catch (class_151 class_1512) {
                                                throw ClickableImpl.b(class_1512);
                                            }
                                            double d5 = d - (this.invoke32.method16() + this.invoke116());
                                            d3 = d5 == 0.0 ? 0 : (d5 < 0.0 ? -1 : 1);
                                            if (!bl) break block20;
                                        }
                                        catch (class_151 class_1513) {
                                            throw ClickableImpl.b(class_1513);
                                        }
                                        if (d3 <= 0) {
                                        }
                                        break block21;
                                    }
                                    catch (class_151 class_1514) {
                                        throw ClickableImpl.b(class_1514);
                                    }
                                    double d6 = d2 - (this.invoke32.invoke11() + this.invoke29);
                                    d3 = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
                                    if (!bl) break block20;
                                }
                                catch (class_151 class_1515) {
                                    throw ClickableImpl.b(class_1515);
                                }
                                if (d3 >= 0) {
                                }
                                break block21;
                            }
                            catch (class_151 class_1516) {
                                throw ClickableImpl.b(class_1516);
                            }
                            double d7 = d2 - (this.invoke32.invoke11() + this.invoke29 + this.invoke33());
                            d3 = d7 == 0.0 ? 0 : (d7 < 0.0 ? -1 : 1);
                            if (!bl) break block20;
                        }
                        catch (class_151 class_1517) {
                            throw ClickableImpl.b(class_1517);
                        }
                        if (d3 <= 0) {
                        }
                        break block21;
                    }
                    catch (class_151 class_1518) {
                        throw ClickableImpl.b(class_1518);
                    }
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1519) {
                    throw ClickableImpl.b(class_1519);
                }
            }
            d3 = 0.0;
        }
        return (boolean)d3;
    }

    public double field91() {
        long l = b ^ 0x7EE2161ED39DL;
        return this.invoke29 + this.invoke33() + 1.0;
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        int n4 = n3;
        ClickableImpl c_204AD9 = this;
        return (2 & 5) != 0;
    }

    @Override
    public IRenderer2D getRenderer() {
        long l = b ^ 0x42C8D3BD94ACL;
        return this.invoke32.getPanel().getRenderer();
    }

    @Override
    public IFontRenderer getFontRenderer() {
        long l = b ^ 0x7B0077BB8AB2L;
        return this.invoke32.getPanel().getFontRenderer();
    }

    public double invoke116() {
        long l = b ^ 0x1CE810CA33E3L;
        return this.invoke32.getWidth() - 2.0;
    }

    public abstract double invoke33();

    public ClickableImpl(RusherhackImpl18 c_5A063F, double d, RusherhackImpl18 iClickable) {
        ClickableImpl c_204AD9 = iClickable2;
        IClickable iClickable2 = iClickable;
        IClickable iClickable3 = iClickable = c_204AD9;
        ((ClickableImpl)iClickable).invoke51 = c_5A063F;
        ((ClickableImpl)iClickable3).invoke29 = d;
        ((ClickableImpl)iClickable3).invoke32 = iClickable2;
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        long l = b ^ 0x5026E5B9FE41L;
        int n2 = n;
        ClickableImpl c_204AD9 = this;
        boolean bl = (3 >> 2) != 0;
        c_204AD9.invoke51.field228.setThemeSync(bl);
        return bl;
    }

    public static void string52(boolean bl) {
        field354 = bl;
    }

    public static boolean invoke88() {
        return field354;
    }

    public static boolean string13() {
        boolean bl = ClickableImpl.invoke88();
        try {
            if (!bl) {
                return true;
            }
        }
        catch (class_151 class_1512) {
            throw ClickableImpl.b(class_1512);
        }
        return false;
    }

    static {
        b = RusherhackImpl47.a(-119342211784971808L, -3192690790157634655L, MethodHandles.lookup().lookupClass()).a(5673235225457L);
        long l = b ^ 0x7E7270DF2D15L;
        g = new Object[30];
        h = new String[30];
        ClickableImpl.a();
        if (ClickableImpl.string13()) {
            ClickableImpl.string52(true);
        }
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (h[n3] != null) {
            return n3;
        }
        Object object = g[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 27;
            case 1 -> 63;
            case 2 -> 14;
            case 3 -> 40;
            case 4 -> 3;
            case 5 -> 26;
            case 6 -> 16;
            case 7 -> 35;
            case 8 -> 56;
            case 9 -> 57;
            case 10 -> 5;
            case 11 -> 22;
            case 12 -> 15;
            case 13 -> 48;
            case 14 -> 25;
            case 15 -> 29;
            case 16 -> 38;
            case 17 -> 41;
            case 18 -> 62;
            case 19 -> 6;
            case 20 -> 46;
            case 21 -> 33;
            case 22 -> 7;
            case 23 -> 34;
            case 24 -> 23;
            case 25 -> 12;
            case 26 -> 39;
            case 27 -> 32;
            case 28 -> 59;
            case 29 -> 21;
            case 30 -> 52;
            case 31 -> 17;
            case 32 -> 18;
            case 33 -> 1;
            case 34 -> 4;
            case 35 -> 53;
            case 36 -> 2;
            case 37 -> 50;
            case 38 -> 47;
            case 39 -> 42;
            case 40 -> 9;
            case 41 -> 37;
            case 42 -> 58;
            case 43 -> 49;
            case 44 -> 44;
            case 45 -> 36;
            case 46 -> 28;
            case 47 -> 11;
            case 48 -> 43;
            case 49 -> 8;
            case 50 -> 24;
            case 51 -> 13;
            case 52 -> 54;
            case 53 -> 45;
            case 54 -> 0;
            case 55 -> 19;
            case 56 -> 30;
            case 57 -> 20;
            case 58 -> 61;
            case 59 -> 10;
            case 60 -> 55;
            case 61 -> 31;
            case 62 -> 51;
            default -> 60;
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
        ClickableImpl.h[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = g;
        g[0] = "0c~gjB,y|;pV<z7*t^:\u007fmgqZ/}7\u0161";
        objectArray[1] = Double.TYPE;
        ClickableImpl.h[1] = "java/lang/Double";
        objectArray[2] = "\nRor\"d\u0016Hm.8p\u0006K&?<x\u0000N|r9|\u0015L&\u0515";
        objectArray[3] = "1Lyo>]-V{3$I=U0\" A;Pjo-X7\u0010m$8\\7Pyo\u000fG2Ql\u0012)\\*Wp&";
        objectArray[4] = Boolean.TYPE;
        ClickableImpl.h[4] = "java/lang/Boolean";
        objectArray[5] = "\n,2S\u001fP\u001660\u000f\u0005D\u00065{\u001e\u0001L\u00000!S\fU\fp \u0014CU\u000400\u0011Cu\u000400\u0011$Q\u00003\u0017\u001c\u001e@";
        objectArray[6] = "\u000e\u007fW\u0011ih\u0012eUMs|\u0002f\u001e\\wt\u0004cD\u0011zm\b#EV5m\u0000cUS5M\u0000cUSY|\u0012h";
        objectArray[7] = "\u0017\nR@>=\u000b\u0010P\u001c$)\u001b\u0013\u001b\r !\u001d\u0016A@-8\u0011VG\u000b\",\u001d\n\u001b'\u001e-\u0016\u001cP\u001c):J<";
        objectArray[8] = "M'\u00057\u0016\u001dQ=\u0007k\f\tA>Lz\b\u0001G;\u00167\r\u0005R9L\u0144";
        objectArray[9] = "I}\u000btALI}\u001c(MCS6\u001c6MVTGNo\u001d";
        objectArray[10] = "nwjD8\u001crmh\u0018\"\bbn#\t&\u0000dkyD+\u0019h+\u007f\u000f$\rdw#\f%\u0007u+D,%\u0007uWh\u0004.\fs`\u007f";
        objectArray[11] = Void.TYPE;
        ClickableImpl.h[11] = "java/lang/Void";
        objectArray[12] = "@8o(/OK7~gNA@<z=";
        objectArray[13] = "/qMJ\u0017h+d\u0011\u0000{\u00a6\u00128\u001b\u0012Fh}yL\u0010\u0016R";
        objectArray[14] = "6:6S\"l7>9o\u015b\u00162:(\n{'h37\u0003F";
        objectArray[15] = "y\u001bZL\u0002\u0002xN@\u0007k\u027d@E\u0016ZSC{F\u0010W\u0004";
        objectArray[16] = "\u0015v\u0005I-\u001f\u0014r\nu\u024de\u0011v\u001b\u0010tTK\u007f\u0004\u0019IU\u001b\u007f\u001fMv\u001cIiYu";
        objectArray[17] = "\u0000\u0015=N\u0005]\u0001\u00112r\u01ca'\u0006\u00116O[HGF4\u001fa";
        objectArray[18] = "aDXw\bK*JWn4B7HpcR@>4\u0014l\rD6[GmE\u0013Z";
        objectArray[19] = "+>\u001f^.%*:\u0010b\u01e0_-4\f\u0012#&,a\u0016Y";
        objectArray[20] = "4U\fjAZ0@P -\u01c6\t\u001cZ2\u0010Zf]\r0@`";
        objectArray[21] = "\"Qn@,l#Ua|\u0457\u0016&Qp\u0019u'|Xo\u0010H";
        objectArray[22] = "\u0010\u0013\rn\u0010W\u0011\u0017\u0002R\u0494-\u0016\u0017\u0006oNBW@\u0004?t";
        objectArray[23] = "JH]!W\u001dINPvo]\u001d\tgy\u0002C\u001d.J\u007f\u0004&K\u001bG|R\u0017\u0011\u0012Xuo\u001cM\u0013\u0003!T\u001fK\u001eT\u0019";
        objectArray[24] = "\t\u0011\\F;>\b\u0015Sz5D\b\u0000]\u0013c%I\u0003R\u001b_zI\u001cWF>;J\u0013_z";
        objectArray[25] = "k\u0011@i\u0011R8\u0010\b>}R:\u000b7g\u001bA\r\u001a\u001fl\u0010G:\ry?BQ0\u001e\u00170\u0014\u0003(w";
        objectArray[26] = "Z \u0015:ge^5Ip\u000b0\n,vjg#\u0007P\u0010abb]?Q6`2g";
        objectArray[27] = ";<\u0002\u0014H\u0014:8\r(\u021an=6\u0011XE\u0017<c\u000b\u0013";
        objectArray[28] = "\u0010f8>G%Cgpi+%A|[:M&Azl-+w\u0011f`,\u0014vMpgW";
        Object[] objectArray2 = objectArray;
        objectArray[29] = "?RyZv:>Vvf\u018e@9Vr[(/x\u0001p\u000b";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ClickableImpl.a(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                ClickableImpl.g[n] = clazz = Class.forName(h[n]);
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
        Field field = ClickableImpl.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ClickableImpl.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = ClickableImpl.a(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = h[n];
            int n2 = string.indexOf(8);
            Class clazz = ClickableImpl.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ClickableImpl.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ClickableImpl.a(clazz3, string2, clazz2)) != null) {
                    ClickableImpl.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ClickableImpl.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ClickableImpl.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ClickableImpl.b(904694482229459L, 0L);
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
        Method method = ClickableImpl.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ClickableImpl.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = ClickableImpl.a(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = h[n];
                int n3 = string2.indexOf(8);
                clazz3 = ClickableImpl.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ClickableImpl.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ClickableImpl.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        ClickableImpl.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ClickableImpl.b(904694482229459L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ClickableImpl.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ClickableImpl.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ClickableImpl.b(904694482229459L, 0L);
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
            if (c == 'h' || c == '\u00cf' || c == '\u00da' || c == 'x') {
                field = ClickableImpl.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'h' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00cf' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00da' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ClickableImpl.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'O' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ClickableImpl.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ClickableImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ClickableImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

