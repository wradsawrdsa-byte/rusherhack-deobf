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
import java.util.HashMap;
import java.util.Optional;
import java.util.function.BiFunction;
import net.minecraft.class_12247;
import net.minecraft.class_151;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_4588;
import net.minecraft.class_4618;
import org.rusherhack.client.api.accessors.render.IMixinRenderType;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.Render$21;
import org.rusherhack.client.impl.render.GlobalsImpl13;
import org.rusherhack.local.LocalAccess;

public final class Render$23
extends class_4618 {
    private final HashMap<class_1921, class_1921> field105;
    private final BiFunction<class_2960, Boolean, class_1921> string39;
    private static final long a = RusherhackImpl47.a(-6070674003805648777L, 3631882766201725573L, MethodHandles.lookup().lookupClass()).a(199333762514535L);
    private static final Object[] b = new Object[51];
    private static final String[] c = new String[51];

    public Render$23() {
        long l = a ^ 0x8CC4750B6C8L;
        this(GlobalsImpl13.field268);
    }

    private /* synthetic */ class_1921 lambda$getOutlineRenderType$0(class_1921 class_19212, class_12247.class_12338 object) {
        long l = a ^ 0x76A1FFD81E98L;
        Render$23 c_BB9D1D = object2;
        Object object2 = object;
        object = c_BB9D1D;
        return ((Render$23)object).string39.apply(((class_12247.class_12338)object2).comp_5228(), class_19212.method_73243().isCull());
    }

    private class_1921 invoke101(class_1921 object) {
        block18: {
            Object object2;
            class_1921 class_19212;
            block17: {
                Object object3;
                Object object4;
                String string;
                block15: {
                    block16: {
                        block13: {
                            block14: {
                                long l = a ^ 0x7C6C1FDE3E51L;
                                string = Render$21.field582();
                                Render$23 c_BB9D1D = object5;
                                Object object5 = object;
                                object = c_BB9D1D;
                                class_19212 = ((Render$23)object).field105.get(object5);
                                object4 = class_19212;
                                try {
                                    try {
                                        if (string == null) break block13;
                                        if (object4 == null) break block14;
                                    }
                                    catch (class_151 class_1512) {
                                        throw Render$23.a(class_1512);
                                    }
                                    return class_19212;
                                }
                                catch (class_151 class_1513) {
                                    throw Render$23.a(class_1513);
                                }
                            }
                            object4 = object5;
                        }
                        try {
                            try {
                                if (string == null) break block15;
                                if (!((class_1921)object4).method_24295()) break block16;
                            }
                            catch (class_151 class_1514) {
                                throw Render$23.a(class_1514);
                            }
                            object3 = object5;
                        }
                        catch (class_151 class_1515) {
                            throw Render$23.a(class_1515);
                        }
                    }
                    object4 = ((class_1921)object5).method_23289().orElse((class_1921)object5);
                }
                object3 = (class_1921)object4;
                Object object6 = object3;
                object2 = object6 = ((IMixinRenderType)object6).getRenderSetup().field_63987.values().stream().findFirst().map(arg_0 -> ((Render$23)object).lambda$getOutlineRenderType$0((class_1921)object6, arg_0));
                try {
                    try {
                        if (string == null) break block17;
                        if (((Optional)object2).isPresent()) {
                        }
                        break block18;
                    }
                    catch (class_151 class_1516) {
                        throw Render$23.a(class_1516);
                    }
                    object2 = ((Optional)object6).get();
                }
                catch (class_151 class_1517) {
                    throw Render$23.a(class_1517);
                }
            }
            class_19212 = (class_1921)object2;
            class_1921 class_19213 = class_19212;
            ((Render$23)object).field105.put((class_1921)object5, class_19213);
            return class_19213;
        }
        return null;
    }

    @Override
    public class_4588 method_73477(class_1921 object) {
        block3: {
            Object object2;
            Object object3;
            block2: {
                long l = a ^ 0x43624DB3DEE3L;
                String string = Render$21.field582();
                Render$23 c_BB9D1D = object3;
                object3 = object;
                object2 = object = c_BB9D1D;
                if (string == null) break block2;
                if ((object3 = ((Render$23)object2).invoke101((class_1921)object3)) == null) break block3;
                object2 = object;
            }
            object3 = ((class_4618)object2).field_21059.method_73477((class_1921)object3);
            return new Render$21((class_4588)object3, ((class_4618)object).field_61740);
        }
        return new Render$21(null, ((class_4618)object).field_61740);
    }

    public Render$23(BiFunction<class_2960, Boolean, class_1921> object) {
        Render$23 c_BB9D1D = object2;
        Object object2 = object;
        object = c_BB9D1D;
        Object object3 = object;
        ((Render$23)object).field105 = new HashMap();
        ((Render$23)object).string39 = object2;
    }

    static {
        Render$23.a();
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
            case 0 -> 22;
            case 1 -> 13;
            case 2 -> 3;
            case 3 -> 57;
            case 4 -> 26;
            case 5 -> 18;
            case 6 -> 23;
            case 7 -> 43;
            case 8 -> 60;
            case 9 -> 6;
            case 10 -> 39;
            case 11 -> 25;
            case 12 -> 51;
            case 13 -> 50;
            case 14 -> 34;
            case 15 -> 62;
            case 16 -> 7;
            case 17 -> 20;
            case 18 -> 31;
            case 19 -> 46;
            case 20 -> 56;
            case 21 -> 0;
            case 22 -> 59;
            case 23 -> 32;
            case 24 -> 30;
            case 25 -> 12;
            case 26 -> 58;
            case 27 -> 2;
            case 28 -> 48;
            case 29 -> 5;
            case 30 -> 38;
            case 31 -> 11;
            case 32 -> 33;
            case 33 -> 14;
            case 34 -> 41;
            case 35 -> 36;
            case 36 -> 53;
            case 37 -> 8;
            case 38 -> 42;
            case 39 -> 9;
            case 40 -> 28;
            case 41 -> 1;
            case 42 -> 52;
            case 43 -> 35;
            case 44 -> 19;
            case 45 -> 37;
            case 46 -> 44;
            case 47 -> 61;
            case 48 -> 27;
            case 49 -> 29;
            case 50 -> 63;
            case 51 -> 24;
            case 52 -> 16;
            case 53 -> 55;
            case 54 -> 17;
            case 55 -> 40;
            case 56 -> 10;
            case 57 -> 54;
            case 58 -> 21;
            case 59 -> 47;
            case 60 -> 49;
            case 61 -> 45;
            case 62 -> 4;
            default -> 15;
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
        Render$23.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "!J\u0004N[\\=P\u0006\u0012AH-SM\u0003E@+V\u0017N@D>TM\u0012LG*]\u0011N\u04f9";
        objectArray[1] = "\u0014_8(){\u0014_/t%t\u000e\u0014/j%a\te}?v#";
        objectArray[2] = "\n?:W!=\n?-\u000b-2\u0010t-\u0015-'\u0017\u0005zLuc@9\"\u0018?';n{@t";
        objectArray[3] = "d<7wH~d< +Dq~w 5Ddy\u0006wl\u001d/";
        objectArray[4] = "\u0007\tc\u0015\n5\u001b\u0013aI\u0010!\u000b\u0010*X\u0014)\r\u0015p\u0015\u0011-\u0018\u0017*I\u001d.\f\u001ev\u0015\u0151";
        objectArray[5] = "fo5oU,m`$ (4~g-i";
        objectArray[6] = Integer.TYPE;
        Render$23.c[6] = "java/lang/Integer";
        objectArray[7] = "\u0003\u0010\u0006;3*\n\u001e\u0005rp'\f\u001e\u0011pm!N\u000f\u0002e;)\t\u0011\u000e;\f \u000e\u001b\u000eg\u000e,\u0010\u001a\u0007|0 ";
        objectArray[8] = Boolean.TYPE;
        Render$23.c[8] = "java/lang/Boolean";
        objectArray[9] = ">c=\u000b\u0004_ k'DL_:a?\u0003EDz@\",_D7v\"\u0005D";
        objectArray[10] = "Kp\u0015}pm@\u007f\u00042\u0011cKt\u0000h";
        objectArray[11] = "\u001dz\n>61\u0016u\u001bqZ2\u0018w\u0019>v";
        objectArray[12] = ":v'\nbk:v0Vnd =0Hnq'Lb\u0016=6c70Hnq'Lb\u0016<1l";
        objectArray[13] = ">7x\f\"u>7oP.z$|oN.o#\r>\u001by,";
        objectArray[14] = "V-1L,\u007fJ73\u00106kZ4x\u00012c\\1\"L7gI3x\u0010;d]:$L\u0170";
        objectArray[15] = "\u0006\u0012T/gA\u0006\u0012CskN\u001cYCmk[\u001b(\u001138\u001c_";
        objectArray[16] = "e\u0002`T\rm{\nz\u001bny\u007f";
        objectArray[17] = "K5\u0003 !EU=\u0019o|DS1\u0014,!cU&\u0010 b";
        objectArray[18] = "\u0004\u000b-R1L\u001a\u00037\u001dPI\u001a\u00034]~U";
        objectArray[19] = "/u\"2%\u00141}8}H\u000e)x10\u007f\b*z";
        objectArray[20] = "\u0016'_Q;o\b/E\u001e]{\u000f.dQe";
        objectArray[21] = "\u001da2\u000f\u0012\u007f\u001da%S\u001ep\u0007*%M\u001ee\u0000[w\u0014N";
        objectArray[22] = "\u0004(YX<p\u001a C\u0017tp\u0000*[P}k@\u000fZWqq\u0007&A";
        objectArray[23] = "*y6UPZ6c4\tJN&`\u007f\u0018NF e%UC_,%0\u0018AJ6x>\tQ\u00017n?\u001fG]kB\u001c\u0012ZF+Y4\u0015FJ7_(\u000bG";
        objectArray[24] = "fm:w{\u0015bkb-\u000bJl17\\j^v+[yzOfnfyqT=W";
        objectArray[25] = "3>\u001b6ivc;\u001d)\u0007 u?\u0018;\u0007v=9F7{6m|\u0011J8ys}\u00016x)6*|u777:\u00005gr`G";
        objectArray[26] = "\u001d*9OW!\u001fln,\u04beGJ(:NR!L-j\u00126~K.fHPxN~:,";
        objectArray[27] = "*n-4qY*e6oH\u0003;R\"$%d~/8e5\u0018>\u007f}2H[qa|\"4\u001b!$+_";
        objectArray[28] = "l%(\u0007oY%9:\u0017S\u00048?%\u001d?6jxyElal{{\u00187\u0007j~+DS[>\"8\u0006l\f8(\"z";
        objectArray[29] = "?\u000499\b.?\u000f\"b1r/-(?J~2\tRl\u0001}>\u00155+\f.%u";
        objectArray[30] = "\f\u001cuHR0\n\u0019%\u001463XX+MZ\u0001\n\u001fq\u0016\rV\b\u001c2WD9\u000eC.\u00176";
        objectArray[31] = "~*U}*\u0013~!N&\u0013Ax'>)#P/&Bis\u0015x[";
        objectArray[32] = "\u000eaT+ZE\f'\u0003HR#\r)\u0004x]R]&R-;N\u00126Y.J\u001e\u001d`\fH";
        objectArray[33] = "\u0010Y%S\u0005*\u0018\u0003 \u0017i:\u0000\u001csB\fA\u0017\\\u007fN\u0019p\u0013Z'\u0014i";
        objectArray[34] = "\b))K>5\no~(12\u000bwx\u007fajY/,(cl\u0001ol\u0014`n\u001f\u007f";
        objectArray[35] = "pL\u0014!,=vID}H>$\bJ$$\fsO\u0010sy[\"\u0005A(qf\"\u000eZsH";
        objectArray[36] = "\u000e\u0013\u001awly\fUM\u0014c~\rMKC7&X\u0014\u0016\u00144y\rT\u001b,}e\u001fD";
        objectArray[37] = "_;>wo8\t,=k\u00103W1(wGc\rm|$\u00107\u0006:/\u007fkbI`u";
        objectArray[38] = "M(\u001f\u0002\u001f\u0018\u001b%\u0018Mn\u027a${_T\u0012M\u001b+ZR\r";
        objectArray[39] = "+\u0004Fjho~K\u001c0\fj(P]dw\u0014-\u000b\u001bq`\u007f%Q\u001e5\f";
        objectArray[40] = "VPU/b\u001fPU\u0005s\u0006\u001c\u0002\u0014\u000b*j.UTQ|;yQX\u0005'f\u001e\u0016UV<\u0006";
        objectArray[41] = "GPG\u0001\bZA\u000f[AzT\u0001#C\u0018\u001e5DXP\u0016\u001aR\u0003U\u0003\rz";
        objectArray[42] = "|\u0011m2S\u000es\u0012rv)\u001d%Ma$n\rL\u0017,'C\u0003+P!tXc|\u0011m2S\u000es\u0012rv)";
        objectArray[43] = "*\u0006\u000fq\u0016~$]T`oh*B0!_y}CLa\u000f<*>\u000f.\u0011=:BO~TjG";
        objectArray[44] = "+\u000fgNk_\"\u0013fSVI|\u000b`{k\u0018!^\u0018\u001d2A`\u000f$F;Bgn";
        objectArray[45] = "\u0015\u0012cx\"=\u0017T4\u001b\u01e1[EQ9g-d\u0015T?x";
        objectArray[46] = ";G\u0015aPH;L\u000e:i\u00109N~dY\u00049F\u0017`\u0000\b=6\u0015{\u0002\u001ei\u000b\u0015p\u0019EP";
        objectArray[47] = "g<K\bJ[11S_6\u057a]{D\rHY2\u007fEU[b";
        objectArray[48] = "\u0018fe3N8\u001f| -t-\u001bkA=\u0012.\u001bm@=\b?\u000e\u0017r7\u0006.\tr$ \u00052v";
        objectArray[49] = "\u0016\u0018X\f_$\u0014^\u000fo\u0173B\u0015\u001aZ\u0000G;\u001bA\u0001\u0011";
        Object[] objectArray2 = objectArray;
        objectArray[50] = "mY\u0018c|Zc\u0002Cr\u0005[}\u001d'35]:\u001c[se\u0018ma\u0018<{\u0019}\u001dXl>N\u0000^\u0017r?^|\u001eG7h#";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Render$23.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Render$23.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Render$23.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Render$23.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Render$23.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Render$23.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Render$23.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Render$23.a(clazz3, string2, clazz2)) != null) {
                    Render$23.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Render$23.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Render$23.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Render$23.b(735924082799498L, 0L);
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
        Method method = Render$23.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Render$23.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Render$23.a(l, l2);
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
                clazz3 = Render$23.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Render$23.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Render$23.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Render$23.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Render$23.b(735924082799498L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Render$23.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Render$23.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Render$23.b(735924082799498L, 0L);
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
            if (c == '\u00db' || c == 's' || c == '\u00df' || c == '\u00da') {
                field = Render$23.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00db' ? lookup.findGetter(clazz, string2, clazz2) : (c == 's' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00df' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Render$23.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Render$23.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/Render$23" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Render$23.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

