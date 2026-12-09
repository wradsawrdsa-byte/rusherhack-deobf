/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.utils.objects;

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
import net.minecraft.class_2874;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import net.minecraft.class_7134;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Dimension
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Dimension NETHER;
    public static final /* enum */ Dimension OVERWORLD;
    private final String string136;
    public static final /* enum */ Dimension END;
    private static final /* synthetic */ Dimension[] field94;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private Dimension(String object) {
        Dimension dimension = object2;
        Object object2 = object;
        object = dimension;
        ((Dimension)((Object)object)).string136 = object2;
    }

    public boolean isEnd() {
        long l = a ^ 0x33A586CDB2A9L;
        try {
            if (this == END) {
                return (4 ^ 5) != 0;
            }
        }
        catch (class_151 class_1512) {
            throw Dimension.a(class_1512);
        }
        return false;
    }

    public boolean isOverworld() {
        long l = a ^ 0x5C1C03BEF7F0L;
        try {
            if (this == OVERWORLD) {
                return (5 >> 2) != 0;
            }
        }
        catch (class_151 class_1512) {
            throw Dimension.a(class_1512);
        }
        return false;
    }

    public static Dimension valueOf(String string) {
        long l = a ^ 0x469A3CE639CFL;
        return (Dimension)((Object)Dimension.a("w", Dimension.class, (Object)string, (long)7713893715862988345L, (long)l));
    }

    public boolean isLoaded() {
        long l = a ^ 0x5C791F485D31L;
        return this.equals((Object)Dimension.getLoaded());
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static Dimension[] values() {
        long l = a ^ 0x3C6280EEEBC0L;
        return (Dimension[])field94.clone();
    }

    public String getDisplayName() {
        long l = a ^ 0x6AC71A790C7L;
        return this.string136;
    }

    public static Dimension getLoaded() {
        boolean bl;
        block14: {
            class_6880<class_2874> class_68802;
            block15: {
                class_638 class_6383;
                String string;
                block12: {
                    block13: {
                        long l = a ^ 0x4631A34AB4BEL;
                        string = PlayerInput.invoke134();
                        try {
                            try {
                                class_6383 = Globals.mc.field_1687;
                                if (string != null) break block12;
                                if (class_6383 != null) break block13;
                            }
                            catch (class_151 class_1512) {
                                throw Dimension.a(class_1512);
                            }
                            return null;
                        }
                        catch (class_151 class_1513) {
                            throw Dimension.a(class_1513);
                        }
                    }
                    class_6383 = Globals.mc.field_1687;
                }
                class_68802 = class_6383.method_40134();
                try {
                    try {
                        bl = class_68802.method_40225(class_7134.field_37667);
                        if (string != null) break block14;
                        if (bl) {
                        }
                        break block15;
                    }
                    catch (class_151 class_1514) {
                        throw Dimension.a(class_1514);
                    }
                    return NETHER;
                }
                catch (class_151 class_1515) {
                    throw Dimension.a(class_1515);
                }
            }
            bl = class_68802.method_40225(class_7134.field_37668);
        }
        try {
            if (bl) {
                return END;
            }
        }
        catch (class_151 class_1516) {
            throw Dimension.a(class_1516);
        }
        return OVERWORLD;
    }

    private static /* synthetic */ Dimension[] invoke38() {
        long l = a ^ 0x69A0E36E0C19L;
        Dimension[] dimensionArray = new Dimension[3];
        dimensionArray[3 >> 2] = OVERWORLD;
        dimensionArray[3 >> 1] = NETHER;
        dimensionArray[2] = END;
        return dimensionArray;
    }

    public boolean isNether() {
        long l = a ^ 0x190E2F196E42L;
        try {
            if (this == NETHER) {
                return (3 >> 1) != 0;
            }
        }
        catch (class_151 class_1512) {
            throw Dimension.a(class_1512);
        }
        return false;
    }

    private static class_151 a(class_151 class_1512) {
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
            case 0 -> 5;
            case 1 -> 41;
            case 2 -> 44;
            case 3 -> 29;
            case 4 -> 43;
            case 5 -> 8;
            case 6 -> 21;
            case 7 -> 13;
            case 8 -> 54;
            case 9 -> 53;
            case 10 -> 52;
            case 11 -> 58;
            case 12 -> 36;
            case 13 -> 61;
            case 14 -> 17;
            case 15 -> 50;
            case 16 -> 31;
            case 17 -> 10;
            case 18 -> 7;
            case 19 -> 57;
            case 20 -> 38;
            case 21 -> 45;
            case 22 -> 12;
            case 23 -> 34;
            case 24 -> 32;
            case 25 -> 18;
            case 26 -> 0;
            case 27 -> 37;
            case 28 -> 11;
            case 29 -> 22;
            case 30 -> 40;
            case 31 -> 63;
            case 32 -> 14;
            case 33 -> 42;
            case 34 -> 24;
            case 35 -> 23;
            case 36 -> 55;
            case 37 -> 46;
            case 38 -> 26;
            case 39 -> 20;
            case 40 -> 47;
            case 41 -> 56;
            case 42 -> 39;
            case 43 -> 16;
            case 44 -> 27;
            case 45 -> 9;
            case 46 -> 49;
            case 47 -> 33;
            case 48 -> 35;
            case 49 -> 30;
            case 50 -> 25;
            case 51 -> 48;
            case 52 -> 60;
            case 53 -> 15;
            case 54 -> 3;
            case 55 -> 2;
            case 56 -> 19;
            case 57 -> 6;
            case 58 -> 4;
            case 59 -> 28;
            case 60 -> 1;
            case 61 -> 51;
            case 62 -> 59;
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
        Dimension.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "d&j\u000b:\u0006x<hW \u0012h?#F$\u001an:y\u000b)\u0003bzxQ!\u001fxzbG\"\u0016h ~\u000b\f\u001af1cV!\u001ce";
        objectArray[1] = "@A&,M{ix:6O'sl*5\u00046wd,0^{z} p_!ra:pE7qh**Y{_d$;D&rb'e";
        objectArray[2] = ">\u0013\u0015\u007fEZ\"\t\u0017#_N2\n\\2X]4O\u001c>CF7\b\u00110CF>\u000f\\%N_4O<>CF7\b\u00110CF>\u000f";
        objectArray[3] = "g>(hn\fl19'\u0013\u0014\u007f60n";
        objectArray[4] = "N3'`\u001a#R)%<\u00007B*n-\u0004?D/4`\t&Ho&+\t\"T3%`\u000b9L,! \fx@3'`8:@8%<:3G$2+\u00065D";
        objectArray[5] = "\u0010:3.1\u000e\u001b5\"aP\u0000\u0010>&;";
        objectArray[6] = Boolean.TYPE;
        Dimension.c[6] = "java/lang/Boolean";
        objectArray[7] = "H\u0017\u0003\u00103|H\u0017\u0014L?sR\\\u0014R?fU-F\u000bo";
        objectArray[8] = "jzC{{,jzT'w#p1T9w6w@\u0000d%q";
        objectArray[9] = "\n\u0000%vte\n\u00002*xj\u0010K24x\u007f\u0017:dk+=";
        objectArray[10] = "7(\u0013*1\u00107(\u0004v=\u001f-c\u0004h=\n*\u0012Q7d";
        objectArray[11] = "\td\u0018s]d\td\u000f/Qk\u0013/\u000f1Q~\u0014^Ze\b=";
        objectArray[12] = "'1~v!I;+|*;]+(7;?U--mv2L!ml,:P;mv:9Y+7jv\u0003P):|*\u001aR86m";
        objectArray[13] = "=\u0012^d\u007fx=\u0012I8sw'YI&sb (\u0019{\"";
        objectArray[14] = "wZ0^xSk@2\u0002bG{Cy\u0013fO}F#^kVq\u0006\u0010\u001ceDyD$";
        objectArray[15] = "\f\u0018E\rU7\u0007\u0017TB>5\u0013\u0014";
        objectArray[16] = "\u001b8rF\u00151\u00107c\tx1\u0010*w";
        objectArray[17] = "607.y\u0013\u001f\t+4{O\u0005\u001d;70^\u0001\u0015=2j\u0013\f\f1rkI\u0004\u0010+rq_\u0007\u0019;(m\u0013)\u001559pN\u0004\u00136g";
        objectArray[18] = "S\u0015h7I4\u000e\brOx\u0003\u007fgn=S=O\u00163 I";
        objectArray[19] = "Ag1\u0000A\u0013\u001cz+xTb\u001c*-\u0003\\\rM+h\u0013=_\u001eo,\u0019R\u000e\u001f*<x";
        objectArray[20] = "\u001bq8lz\u001fD;*(\u0003\u0012Gm5=TG\u0019>on\u0003BK}77n\fV:(";
        objectArray[21] = "xD$svk%Y>\u000b\u013a\u001arF|suy'X{z";
        objectArray[22] = "\u0004$4[omY9.#\u04e8\u001c^j\"Ipy\u00162,B";
        objectArray[23] = "\"\\Z0As\u007fA@H\u023d\u0002(^\u00020Ba}@\u00059=";
        objectArray[24] = "\u007f\\lZA\n\"Av\"R\u0016cjmKQ\u0016s.jP[\u0003c_7MA{";
        objectArray[25] = "\u0002\u0006'r\u001a:F\ri8!4PJx%M\u0006\u0001\u000e!y\u001dQ\u0002J!;\u00103[N&2!";
        objectArray[26] = "|=/.\u001d\u001b6:)zt\u0539L|r4\u001e\u0007)4*:\u0015d";
        objectArray[27] = "Z\u0005.Qp]\u0003\u0001)XAZ\b\u0005wO-hYA-\u0012|?[\u0014jN'R\u0015\t-QA\u0003\n\u0010.T!\u000e\u0000G-(";
        objectArray[28] = "F\u0011R}~N\u0019[@9\u0007C\u001a\r_,P\u0016D^\u0005p\u0007\u0013\u0016\u001d]&j]\u000bZB";
        objectArray[29] = "BUh\u001c2Q\u0015Ci\u001eKG\u0012VnI\u001c\u0010M\u000b5%t\u0019L\u000b1N0\u0012\u0002A";
        objectArray[30] = ")8\u001fK\u0019{t%\u00053\bs4#\u001dHe145\u001dV\u0001w+s\u00063Ye s\u0005STowpy";
        objectArray[31] = "M\u0018^f^rHA\u0007.8:tE\u0001.Ru\u0011\rY Y\u0016NCM4[s\u0006\u001bC?8";
        objectArray[32] = "Zp\u001aKq\u0012\u0002d\u0004N\rQZz\u001dGJA3t\u0006ZaTKy\u0004Hp/\t\"\u0010@nJAz\u001eK\rF]d\u0001V0\u001eIz\u0004*";
        objectArray[33] = "\b|p\b>\u0005Uajp\u0005*%TI7\u00180$\u000ev\u0002$\f\u0014\u007f+\u001f>";
        objectArray[34] = "j\u0001k@{m7\u001cq8AQV3@b\u0007|x\u0015uDv!e\u000f";
        objectArray[35] = "-\u0006I6E@b\u0005K7:Nw}\bcX\u0012e\u0005_uY\u0010";
        Object[] objectArray2 = objectArray;
        objectArray[36] = "\u001fR=,_8\u001eA/l9u%\u0016|mS:@^$cXY\u001f\u00100wZ<WH>|9";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Dimension.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Dimension.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Dimension.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Dimension.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Dimension.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Dimension.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Dimension.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Dimension.a(clazz3, string2, clazz2)) != null) {
                    Dimension.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Dimension.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Dimension.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Dimension.b(391867899861236L, 0L);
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
        Method method = Dimension.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Dimension.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Dimension.a(l, l2);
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
                clazz3 = Dimension.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Dimension.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Dimension.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Dimension.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Dimension.b(391867899861236L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Dimension.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Dimension.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Dimension.b(391867899861236L, 0L);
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
            if (c == '\u00ff' || c == '\u00e5' || c == '\u00c6' || c == '\u00ef') {
                field = Dimension.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ff' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e5' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c6' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Dimension.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'w' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Dimension.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/utils/objects/Dimension" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Dimension.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

