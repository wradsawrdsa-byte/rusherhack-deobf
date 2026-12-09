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
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.ui.panel.IPanelItem;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.client.impl.PanelItemBaseImpl;
import org.rusherhack.client.impl.ResizeableWindow$2;
import org.rusherhack.client.impl.RusherhackImpl41;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$149;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

/*
 * Signature claims super is org.rusherhack.client.impl.\u0501<org.rusherhack.core.setting.ListSetting<T>>, not org.rusherhack.client.impl.RusherhackImpl41 - discarding signature.
 */
public final class RusherhackImpl14
extends RusherhackImpl41 {
    private static final long j = RusherhackImpl47.a(8204822213201100467L, 6312542574017153306L, MethodHandles.lookup().lookupClass()).a(142859939105453L);
    private static final Object[] l = new Object[23];
    private static final String[] m = new String[23];

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        int n2;
        block18: {
            RusherhackImpl14 c_4E4229;
            int n3;
            block19: {
                boolean bl;
                ListSetting listSetting;
                block20: {
                    block21: {
                        long l = j ^ 0x59F5624CAB81L;
                        boolean bl2 = ResizeableWindow$2.invoke19();
                        n3 = n;
                        c_4E4229 = this;
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        n2 = ((ListSetting)c_4E4229.field144).isToggleable();
                                                        if (bl2) break block18;
                                                        if (n2 != 0) {
                                                        }
                                                        break block19;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw RusherhackImpl14.a(class_1512);
                                                    }
                                                    n2 = c_4E4229.field339(d, d2);
                                                    if (bl2) break block18;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw RusherhackImpl14.a(class_1513);
                                                }
                                                if (n2 == 0) break block19;
                                            }
                                            catch (class_151 class_1514) {
                                                throw RusherhackImpl14.a(class_1514);
                                            }
                                            n2 = n3;
                                            if (bl2) break block18;
                                        }
                                        catch (class_151 class_1515) {
                                            throw RusherhackImpl14.a(class_1515);
                                        }
                                        if (n2 == 0) {
                                        }
                                        break block19;
                                    }
                                    catch (class_151 class_1516) {
                                        throw RusherhackImpl14.a(class_1516);
                                    }
                                    listSetting = (ListSetting)c_4E4229.field144;
                                    bl = ((ListSetting)c_4E4229.field144).isToggled();
                                    if (bl2) break block20;
                                }
                                catch (class_151 class_1517) {
                                    throw RusherhackImpl14.a(class_1517);
                                }
                                if (bl) break block21;
                            }
                            catch (class_151 class_1518) {
                                throw RusherhackImpl14.a(class_1518);
                            }
                            bl = (3 >> 1) != 0;
                            break block20;
                        }
                        catch (class_151 class_1519) {
                            throw RusherhackImpl14.a(class_1519);
                        }
                    }
                    bl = false;
                }
                listSetting.setToggled(bl);
                return (5 >> 2) != 0;
            }
            n2 = super.mouseClicked(d, d2, n3);
        }
        return n2 != 0;
    }

    public static /* synthetic */ Setting field577(RusherhackImpl14 c_4E4229) {
        long l = j ^ 0x28EA660F5BD9L;
        return c_4E4229.field144;
    }

    public RusherhackImpl14(PanelBase<?> panelBase, PanelItemBaseImpl c_007646, ListSetting<T> c_A80DA6) {
        RusherhackImpl14 c_4E4229 = c_A80DA62;
        RusherhackImpl41<Object> c_A80DA62 = c_A80DA6;
        c_A80DA6 = c_4E4229;
        c_A80DA6(panelBase, c_007646, c_A80DA62);
    }

    @Override
    public void string111(List<Setting<?>> object) {
        long l = j ^ 0x7D9A5E6D9957L;
        RusherhackImpl14 c_4E4229 = object2;
        Object object2 = object;
        Object object3 = object = c_4E4229;
        Object object4 = object;
        Object object5 = object;
        ((PanelItemBase)object3).addSubItem((IPanelItem)new Rusherhack$149((RusherhackImpl14)object5, ((PanelItemBase)object).panel, (PanelItemBaseImpl)object5));
        super.string111((List<Setting<?>>)object2);
    }

    @Override
    public boolean field461() {
        long l = j ^ 0x1EB4ACB48615L;
        return ((ListSetting)this.field144).isToggled();
    }

    public static /* synthetic */ Setting field116(RusherhackImpl14 c_4E4229) {
        long l = j ^ 0xED7EF4422AL;
        return c_4E4229.field144;
    }

    static {
        RusherhackImpl14.j();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int G(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (m[n3] != null) {
            return n3;
        }
        Object object = RusherhackImpl14.l[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 38;
            case 1 -> 37;
            case 2 -> 53;
            case 3 -> 49;
            case 4 -> 56;
            case 5 -> 26;
            case 6 -> 22;
            case 7 -> 30;
            case 8 -> 10;
            case 9 -> 6;
            case 10 -> 15;
            case 11 -> 58;
            case 12 -> 36;
            case 13 -> 31;
            case 14 -> 25;
            case 15 -> 24;
            case 16 -> 41;
            case 17 -> 17;
            case 18 -> 0;
            case 19 -> 52;
            case 20 -> 44;
            case 21 -> 2;
            case 22 -> 63;
            case 23 -> 60;
            case 24 -> 48;
            case 25 -> 4;
            case 26 -> 3;
            case 27 -> 40;
            case 28 -> 1;
            case 29 -> 55;
            case 30 -> 20;
            case 31 -> 42;
            case 32 -> 28;
            case 33 -> 29;
            case 34 -> 61;
            case 35 -> 18;
            case 36 -> 33;
            case 37 -> 50;
            case 38 -> 9;
            case 39 -> 21;
            case 40 -> 43;
            case 41 -> 54;
            case 42 -> 8;
            case 43 -> 39;
            case 44 -> 35;
            case 45 -> 7;
            case 46 -> 62;
            case 47 -> 5;
            case 48 -> 59;
            case 49 -> 47;
            case 50 -> 27;
            case 51 -> 23;
            case 52 -> 57;
            case 53 -> 13;
            case 54 -> 45;
            case 55 -> 19;
            case 56 -> 51;
            case 57 -> 34;
            case 58 -> 46;
            case 59 -> 11;
            case 60 -> 12;
            case 61 -> 16;
            case 62 -> 14;
            default -> 32;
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
        RusherhackImpl14.m[n3] = new String(cArray);
        return n3;
    }

    private static void j() {
        Object[] objectArray = l;
        l[0] = "N7yh-\u0002R-{47\u0016B.0%3\u001eD+jh6\u001aQ)0\u0547";
        objectArray[1] = "R8Pp,yN\"R,6m^!\u0019=1~XdD;*xT$Pp\riI>^09";
        objectArray[2] = "X(P\u0015\u001f\u001bD2RI\u0005\u000fT1\u0019X\u0002\u001cRtD^\u0019\u001a^4P\u0015!\u0007D.d^\u0019\u001a^4P";
        objectArray[3] = Boolean.TYPE;
        RusherhackImpl14.m[3] = "java/lang/Boolean";
        objectArray[4] = "\u0000H?cGz\u001cR=?]n\fQv.Yf\nT,c\\b\u001fVv\u0110";
        objectArray[5] = Double.TYPE;
        RusherhackImpl14.m[5] = "java/lang/Double";
        objectArray[6] = Void.TYPE;
        RusherhackImpl14.m[6] = "java/lang/Void";
        objectArray[7] = "0Lm\u00064w,VoZ.c<U$K*k:P~\u0006/o/R$\u0447";
        objectArray[8] = "dK[\u0006$(dKLZ('~\u0000LD(2yq\u001e\u001dx";
        objectArray[9] = "-\u0003;\u0006~{1\u00199Zdo!\u001arK`g'\u001f(\u0006ec2\u001dr\u020b";
        objectArray[10] = "+\u001fhZz'7\u0005j\u0006`3'\u0006!\u0017d;!\u0003{Zi\"-Cz\u001d&\"%\u0003j\u0018&\u0002%\u0003j\u0018A&!\u0000M\u0015{7";
        objectArray[11] = "Om|\u007fURSw~#OFCt52KNEqo\u007fFWI1n8\tWAq~=\twAq~=eFSz";
        objectArray[12] = "e6Pdf%y,R8|1i/\u0019)x9o*Cdu cjB#: k*R&:\u0019Z%Y/x\u0019~!Z";
        objectArray[13] = "X\u0003S5qDS\fBz\u0010JX\u0007F ";
        objectArray[14] = "m.\t%wAm)\u0005-\t@90:%fT0!\nB3A;|\u0014-gF:wf~d\u000703\\ vB.L";
        objectArray[15] = ">`qG^ 9'4v\u01bd\u001ecg#\u0014\u000f|+a%\u001c";
        objectArray[16] = "2=-khQ2:!c\u0016Jp\u0003%cyOf3B6lD;--bkE0_";
        objectArray[17] = "WE0W(\u000e\u0014\u001d?\u000bL\u000f\u0001C0^LH\u0018Ug@1\u001e\u000e\u001fg";
        objectArray[18] = "|\u000b\u000fC\f0?S\u0000\u001fh /\u00079S\u0002\b?\u0006\u0007.X(/\n\u000eWRy'\bb\u0012\u0005u'\u0014XL\u001709k";
        objectArray[19] = ">G%Be\u0007n\u0018f\u000f\u001d\u0307\u0005Ff\u0003 Hg\u000b<\u000f'x9@ B-\u001at\u001a,E\u001dB\u007f\u0015l\rr\u0016x\u0014g\u007f";
        objectArray[20] = "\u001b8\u0003I;3M(^\rR:'w_\ti*^ Y_4S\u001a)\u0001\u000f+*M/WRR";
        objectArray[21] = "3a\u007fSq\f3fs[\u000f\u0017q_w[`\u0012gjzPbv0y\u007f\u0004}\u0019d~~\u000f\u000f";
        Object[] objectArray2 = objectArray;
        objectArray[22] = "Esu\u001fKZJ0iC.\u011f{0\u007f\u0016\u001eU\u0014dx\u0017\u0015'";
    }

    private static Class H(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl14.G(l, l2);
            object = RusherhackImpl14.l[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl14.l[n] = clazz = Class.forName(m[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field q(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field r(Class clazz, String string, Class clazz2) {
        Field field = RusherhackImpl14.q(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl14.r(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field I(long l, long l2) {
        int n = RusherhackImpl14.G(l, l2);
        Object object = RusherhackImpl14.l[n];
        if (object instanceof String) {
            String string = m[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl14.H(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl14.H(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl14.q(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl14.l[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl14.r(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl14.l[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl14.H(960622402859307L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method q(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method r(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = RusherhackImpl14.q(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl14.r(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method J(long l, long l2) {
        int n = RusherhackImpl14.G(l, l2);
        Object object = RusherhackImpl14.l[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = m[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl14.H(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl14.H(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl14.q(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl14.l[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl14.H(960622402859307L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl14.r(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl14.l[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl14.H(960622402859307L, 0L);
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

    private static MethodHandle i(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ee' || c == '\u00e5' || c == '\u00d4' || c == '\u00f8') {
                field = RusherhackImpl14.I(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ee' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e5' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl14.J(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object i(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = RusherhackImpl14.i(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl14" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl14.class, "i", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T i(Object... args) { return null; }
}

