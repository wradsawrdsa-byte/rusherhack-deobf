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
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_1701;
import net.minecraft.class_7260;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.AutoDisconnect;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.NullSettingImpl;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$51
extends NullSettingImpl {
    public final /* synthetic */ AutoDisconnect field39;
    private static final long a = RusherhackImpl47.a(-540732429412055673L, -5205403370898446383L, MethodHandles.lookup().lookupClass()).a(39443371511002L);
    private static final Object[] p = new Object[35];
    private static final String[] q = new String[35];

    public Rusherhack$51(AutoDisconnect module_20654F, String string, String object) {
        Rusherhack$51 c_4FB4CF = object2;
        Object object2 = object;
        object = c_4FB4CF;
        ((Rusherhack$51)object).field39 = module_20654F;
    }

    @Override
    public boolean f(class_1297 object) {
        boolean bl;
        block55: {
            boolean bl2;
            block56: {
                boolean bl3;
                int[] nArray;
                block53: {
                    block54: {
                        block51: {
                            block52: {
                                block49: {
                                    block50: {
                                        long l = a ^ 0x4B49895EB953L;
                                        nArray = AutoTotem.field156();
                                        Rusherhack$51 c_4FB4CF = object2;
                                        Object object2 = object;
                                        object = c_4FB4CF;
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        bl3 = object2 instanceof class_1701;
                                                        if (nArray != null) break block49;
                                                        if (bl3) {
                                                        }
                                                        break block50;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw Rusherhack$51.a(class_1512);
                                                    }
                                                    bl3 = (Boolean)((Rusherhack$51)object).field39.field507.getValue();
                                                    if (nArray != null) break block49;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw Rusherhack$51.a(class_1513);
                                                }
                                                if (bl3) {
                                                }
                                                break block50;
                                            }
                                            catch (class_151 class_1514) {
                                                throw Rusherhack$51.a(class_1514);
                                            }
                                            return (5 >> 2) != 0;
                                        }
                                        catch (class_151 class_1515) {
                                            throw Rusherhack$51.a(class_1515);
                                        }
                                    }
                                    bl3 = object2 instanceof class_7260;
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                if (nArray != null) break block51;
                                                if (bl3) {
                                                }
                                                break block52;
                                            }
                                            catch (class_151 class_1516) {
                                                throw Rusherhack$51.a(class_1516);
                                            }
                                            bl3 = (Boolean)((Rusherhack$51)object).field39.field484.getValue();
                                            if (nArray != null) break block51;
                                        }
                                        catch (class_151 class_1517) {
                                            throw Rusherhack$51.a(class_1517);
                                        }
                                        if (bl3) {
                                        }
                                        break block52;
                                    }
                                    catch (class_151 class_1518) {
                                        throw Rusherhack$51.a(class_1518);
                                    }
                                    return (3 & 5) != 0;
                                }
                                catch (class_151 class_1519) {
                                    throw Rusherhack$51.a(class_1519);
                                }
                            }
                            bl3 = object2 instanceof class_1657;
                        }
                        try {
                            if (nArray != null) break block53;
                            if (!bl3) break block54;
                        }
                        catch (class_151 class_15110) {
                            throw Rusherhack$51.a(class_15110);
                        }
                        class_1657 class_16572 = (class_1657)object2;
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                bl3 = Globals.mc.field_1724.equals(class_16572);
                                                if (nArray != null) break block53;
                                                if (!bl3) {
                                                }
                                                break block54;
                                            }
                                            catch (class_151 class_15111) {
                                                throw Rusherhack$51.a(class_15111);
                                            }
                                            bl3 = (Boolean)((Rusherhack$51)object).field39.field569.getValue();
                                            if (nArray != null) break block53;
                                        }
                                        catch (class_151 class_15112) {
                                            throw Rusherhack$51.a(class_15112);
                                        }
                                        if (bl3) {
                                        }
                                        break block54;
                                    }
                                    catch (class_151 class_15113) {
                                        throw Rusherhack$51.a(class_15113);
                                    }
                                    bl3 = RusherHackAPI.getRelationManager().isEnemy(class_16572.method_5477().getString());
                                    if (nArray != null) break block53;
                                }
                                catch (class_151 class_15114) {
                                    throw Rusherhack$51.a(class_15114);
                                }
                                if (bl3) {
                                }
                                break block54;
                            }
                            catch (class_151 class_15115) {
                                throw Rusherhack$51.a(class_15115);
                            }
                            return (2 ^ 3) != 0;
                        }
                        catch (class_151 class_15116) {
                            throw Rusherhack$51.a(class_15116);
                        }
                    }
                    bl3 = super.f((class_1297)object2);
                }
                bl = bl2 = bl3;
                try {
                    try {
                        try {
                            try {
                                try {
                                    if (nArray != null) break block55;
                                    if (!bl) break block56;
                                }
                                catch (class_151 class_15117) {
                                    throw Rusherhack$51.a(class_15117);
                                }
                                bl = object2 instanceof class_1657;
                                if (nArray != null) break block55;
                            }
                            catch (class_151 class_15118) {
                                throw Rusherhack$51.a(class_15118);
                            }
                            if (!bl) {
                            }
                            break block56;
                        }
                        catch (class_151 class_15119) {
                            throw Rusherhack$51.a(class_15119);
                        }
                        if (((class_1297)object2).method_5854() != null) {
                        }
                        break block56;
                    }
                    catch (class_151 class_15120) {
                        throw Rusherhack$51.a(class_15120);
                    }
                    return (5 >> 3) != 0;
                }
                catch (class_151 class_15121) {
                    throw Rusherhack$51.a(class_15121);
                }
            }
            bl = bl2;
        }
        return bl;
    }

    static {
        Rusherhack$51.f();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int u(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (q[n3] != null) {
            return n3;
        }
        Object object = p[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 25;
            case 1 -> 36;
            case 2 -> 14;
            case 3 -> 49;
            case 4 -> 18;
            case 5 -> 17;
            case 6 -> 2;
            case 7 -> 39;
            case 8 -> 61;
            case 9 -> 23;
            case 10 -> 29;
            case 11 -> 63;
            case 12 -> 24;
            case 13 -> 62;
            case 14 -> 27;
            case 15 -> 1;
            case 16 -> 46;
            case 17 -> 31;
            case 18 -> 12;
            case 19 -> 41;
            case 20 -> 3;
            case 21 -> 55;
            case 22 -> 43;
            case 23 -> 13;
            case 24 -> 21;
            case 25 -> 42;
            case 26 -> 10;
            case 27 -> 35;
            case 28 -> 47;
            case 29 -> 38;
            case 30 -> 51;
            case 31 -> 8;
            case 32 -> 54;
            case 33 -> 22;
            case 34 -> 59;
            case 35 -> 48;
            case 36 -> 20;
            case 37 -> 0;
            case 38 -> 60;
            case 39 -> 40;
            case 40 -> 58;
            case 41 -> 34;
            case 42 -> 4;
            case 43 -> 28;
            case 44 -> 16;
            case 45 -> 15;
            case 46 -> 11;
            case 47 -> 19;
            case 48 -> 53;
            case 49 -> 32;
            case 50 -> 5;
            case 51 -> 7;
            case 52 -> 9;
            case 53 -> 37;
            case 54 -> 30;
            case 55 -> 6;
            case 56 -> 44;
            case 57 -> 50;
            case 58 -> 45;
            case 59 -> 52;
            case 60 -> 33;
            case 61 -> 57;
            case 62 -> 26;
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
        Rusherhack$51.q[n3] = new String(cArray);
        return n3;
    }

    private static void f() {
        Object[] objectArray = p;
        p[0] = "J[%iW\u0002VA'5M\u0016FBl$I\u001e@G6iL\u001aUEl\u023e";
        objectArray[1] = "Y.R3*&E4Po02U7\u001b~7!SrFx,'_2R3\u001a<Y0P|6\u0000S(At64";
        objectArray[2] = "t\u0001\u0004[:0t\u0001\u0013\u00076?nJ\u0013\u00196*i;CDg";
        objectArray[3] = ".N,/F\u0013.N;sJ\u001c4\u0005;mJ\t3to5\u001d";
        objectArray[4] = "3ax4{\u000e/{zha\u001a?x1yf\t9=l\u007f}\u000f5}x4Z\u001e(gvtn";
        objectArray[5] = "ELU\u0006B5NCDI#;EH@\u0013";
        objectArray[6] = "uQL\u001dX\u0013iKNAB\u0007yH\u0005PF\u000f\u007fM_\u001dK\u0016s\ryFY\u000e\u007fQcRI\r[sb";
        objectArray[7] = "ZaL\u0000~_F{N\\dKVx\u0005M`CP}_\u0000mZ\\=XW\u007f^P~\u0005g^OYr_GcDxrEOkOG";
        objectArray[8] = "\u0006?\u001bD!n\r0\n\u000b\\v\u001e7\u0003B";
        objectArray[9] = Boolean.TYPE;
        Rusherhack$51.q[9] = "java/lang/Boolean";
        objectArray[10] = "\u001dgG\u000f<B\u0001}ES&V\u0011~\u000eB\"^\u0017{T\u000f'Z\u0002y\u000e\u0552";
        objectArray[11] = "`B<m\u0019HkM-\"uKeO/mY";
        objectArray[12] = "@Zgd/5@Zp8#:Z\u0011p&#/]`\"\u007fs";
        objectArray[13] = "7&N4D07&YhH?-mYvH**\u001c\u000b,\u001cn";
        objectArray[14] = "\u0014}\u001f-%3\u0014}\bq)<\u000e6\bo))\tGY6~k";
        objectArray[15] = "6\u0001tA\u0007\t*\u001bv\u001d\u001d\u001d:\u0018=\f\u0019\u0015<\u001dgA\u001c\u0011)\u001f=\u01c2";
        objectArray[16] = "?4";
        objectArray[17] = "^2\u0013+*z^2\u0004w&uDy\u0004i&`C\bV7~$";
        objectArray[18] = "\u0012hiz$M\u000erk&>Y\u001eq 7:Q\u0018tzz7H\u00144I89Z\u001cv}";
        objectArray[19] = "1R\r+\u0005>4\u0011\\M\u045cZ%Q\u0019sBjk\u0015\u000f";
        objectArray[20] = "(Uw4t$)[s,NqpW*:\u0019&.\u0000rVtru_?,'\u007f/]";
        objectArray[21] = "\u0001Uu vfPQ4+\u0018qW\u0013Rx|cWo7jt.\u0001\u00010|us:";
        objectArray[22] = "dd?4\u0015<?7!2ei5'\u0019g\u0001o$:$l o>2,g\u001f\u0006d*-i_i)1=xe";
        objectArray[23] = "lA=N\u0019Q!Z-_#_+}5@FOP\r(S@F9PlS\u001c>nW*\u0012\\\u0003)R!W#";
        objectArray[24] = "`\u0007+LS\u0005c\u0004:O<\u00ac_\r.]ZF;\bm\f";
        objectArray[25] = "\u0017]L<]\u001cGZS<lGO]G>\u0005KvSG.\u0001-\u0016]Zl\u0013\u0010QXQ)l";
        objectArray[26] = "d9Fa\u0014+74\u001cce<')K`\u001eQe/N4^?b9Oieo9-\u001d{X(<&X\u0004";
        objectArray[27] = "D\u0016<fL-G\u0015-e#:{F*&L#\u001f\t=aRSK\u0018zwS7\u0004\u000f=i#";
        objectArray[28] = "HZ;)}@\tXy~GN\u0014D`v+|D\u0004?.GBGS>,\u007fGBTy\u0011";
        objectArray[29] = "n\u001bdZk$`GrMZ\u01c1\u0007\u00150\fk\"}\u0012nKe[";
        objectArray[30] = ";eN\u001f\b\u00115~\u000b\u0006m\u0015<e\u0010\u0001\u0001'l)MZm\u001a-'\t\u0003\f\u00146b\u0010f";
        objectArray[31] = "q\u001a~\u001cxIx\u0004z^\u0011\u001cqk)\u0001(\u001b P(\u000f,\u0003";
        objectArray[32] = "%Q\u0003?B4 \u0012RY\u04ebP1R\u0017g\u0005`\u007f\u0016\u0001";
        objectArray[33] = "jD\u0003\t\u001dqoA\u0004N &n\u00063KZ(e\u0015h\n[7`\u0002\u0001W\u001f7<z";
        Object[] objectArray2 = objectArray;
        objectArray[34] = "6Y\u0002BO93\u001aS$\u0480]\"Z\u0016\u001a\bml\u001e\u0000";
    }

    private static Class v(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$51.u(l, l2);
            object = p[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$51.p[n] = clazz = Class.forName(q[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field k(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field l(Class clazz, String string, Class clazz2) {
        Field field = Rusherhack$51.k(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$51.l(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field w(long l, long l2) {
        int n = Rusherhack$51.u(l, l2);
        Object object = p[n];
        if (object instanceof String) {
            String string = q[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$51.v(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$51.v(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$51.k(clazz3, string2, clazz2)) != null) {
                    Rusherhack$51.p[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$51.l(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$51.p[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$51.v(384707302604006L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method k(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method l(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Rusherhack$51.k(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$51.l(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method x(long l, long l2) {
        int n = Rusherhack$51.u(l, l2);
        Object object = p[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = q[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$51.v(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$51.v(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$51.k(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$51.p[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$51.v(384707302604006L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$51.l(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$51.p[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$51.v(384707302604006L, 0L);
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

    private static MethodHandle f(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cb' || c == 'P' || c == 'N' || c == '\u00d3') {
                field = Rusherhack$51.w(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cb' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'P' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'N' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$51.x(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'z' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object f(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Rusherhack$51.f(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite g(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$51" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$51.class, "f", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T f(Object... args) { return null; }
    static <T> T g(Object... args) { return null; }
}

