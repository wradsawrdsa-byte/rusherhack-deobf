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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.impl.ListHudElementImpl;
import org.rusherhack.client.impl.ServerStateImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$202;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class TextHudElementImpl13
extends TextHudElement {
    private final EnumSetting<Rusherhack$202> P;
    private final BooleanSetting field373;
    private static final long e;
    private static final String[] f;
    private static final String[] o;
    private static final Map p;
    private static final Object[] q;
    private static final String[] u;

    @Override
    public String getLabel() {
        long l = e ^ 0x57DBE23733D5L;
        try {
            if (((Rusherhack$202)((Object)this.P.getValue())).equals((Object)Rusherhack$202.TICKS)) {
                long unused0 = 0x353D527C84947F6AL ^ l;
                return "TPS";
            }
        }
        catch (class_151 class_1512) {
            throw TextHudElementImpl13.b(class_1512);
        }
        long unused1 = 0x3E71563672463B81L ^ l;
        return PlayerInput.$("Tick-Length");
    }

    @Override
    public String getText() {
        int n;
        float f;
        long l;
        block7: {
            block8: {
                l = e ^ 0x1521E8871C40L;
                TextHudElementImpl13 c_9512CE = this;
                f = ServerStateImpl.field482.getTPS((Boolean)c_9512CE.field373.getValue());
                String[] stringArray = ListHudElementImpl.field419();
                try {
                    try {
                        n = ((Rusherhack$202)((Object)c_9512CE.P.getValue())).equals((Object)Rusherhack$202.TICKS);
                        if (stringArray != null) break block7;
                        if (n == 0) break block8;
                    }
                    catch (class_151 class_1512) {
                        throw TextHudElementImpl13.b(class_1512);
                    }
                    long unused1 = 0x587B6A90B443CC1L ^ l;
                    Object[] objectArray = new Object[5 >> 2];
                    objectArray[3 >> 2] = Float.valueOf(f);
                    return TextHudElementImpl13.e("e", "%.2f", (Object)objectArray, (long)-5296340538432485739L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw TextHudElementImpl13.b(class_1513);
                }
            }
            float f2 = f - 0.0f;
            n = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
        }
        try {
            if (n > 0) {
                long unused2 = 0x3599812685C938BCL ^ l;
                Object[] objectArray = new Object[2 ^ 3];
                objectArray[3 >> 2] = Float.valueOf(1000.0f / f);
                return TextHudElementImpl13.e("e", "%.2fms", (Object)objectArray, (long)-5296340538432485739L, (long)l);
            }
        }
        catch (class_151 class_1514) {
            throw TextHudElementImpl13.b(class_1514);
        }
        long unused3 = 0x5232C92607B45AC6L ^ l;
        return "null";
    }

    public TextHudElementImpl13() {
        super("TPS");
        long l = e ^ 0x1597E499673EL;
        TextHudElementImpl13 c_9512CE = this;
        long unused0 = 0x75C849F3DFD991FL ^ l;
        long unused1 = 0x7DD533035D70598CL ^ l;
        TextHudElementImpl13 c_9512CE2 = this;
        long unused2 = 0x64A8792F8FBAD6C4L ^ l;
        this.P = new EnumSetting<Rusherhack$202>("Mode", Rusherhack$202.TICKS);
        TextHudElementImpl13 c_9512CE3 = this;
        long unused3 = 0x7121DE0013FF6C85L ^ l;
        c_9512CE2.field373 = new BooleanSetting(PlayerInput.$("Clamped"), (2 & 5) != 0);
        c_9512CE.setDescription(PlayerMessage.$("The number of ticks the server is processing per second"));
        Setting[] settingArray = new Setting[2];
        settingArray[2 & 5] = this.P;
        settingArray[5 >> 2] = this.field373;
        TextHudElementImpl13.e("\u00e7", (Object)c_9512CE, (Object)settingArray, (long)-3674646774949281825L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static String e(byte[] byArray) {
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

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7D0D;
        if (o[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])p.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    p.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl13", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = f[n2].getBytes("ISO-8859-1");
            TextHudElementImpl13.o[n2] = TextHudElementImpl13.e(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = TextHudElementImpl13.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl13" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int S(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (u[n3] != null) {
            return n3;
        }
        Object object = q[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 17;
            case 1 -> 42;
            case 2 -> 49;
            case 3 -> 34;
            case 4 -> 52;
            case 5 -> 46;
            case 6 -> 60;
            case 7 -> 53;
            case 8 -> 25;
            case 9 -> 12;
            case 10 -> 13;
            case 11 -> 48;
            case 12 -> 3;
            case 13 -> 16;
            case 14 -> 19;
            case 15 -> 33;
            case 16 -> 31;
            case 17 -> 36;
            case 18 -> 54;
            case 19 -> 20;
            case 20 -> 7;
            case 21 -> 27;
            case 22 -> 30;
            case 23 -> 15;
            case 24 -> 9;
            case 25 -> 56;
            case 26 -> 23;
            case 27 -> 29;
            case 28 -> 2;
            case 29 -> 37;
            case 30 -> 14;
            case 31 -> 47;
            case 32 -> 43;
            case 33 -> 63;
            case 34 -> 21;
            case 35 -> 8;
            case 36 -> 51;
            case 37 -> 57;
            case 38 -> 59;
            case 39 -> 45;
            case 40 -> 11;
            case 41 -> 55;
            case 42 -> 10;
            case 43 -> 62;
            case 44 -> 18;
            case 45 -> 0;
            case 46 -> 50;
            case 47 -> 44;
            case 48 -> 6;
            case 49 -> 22;
            case 50 -> 38;
            case 51 -> 40;
            case 52 -> 28;
            case 53 -> 39;
            case 54 -> 61;
            case 55 -> 1;
            case 56 -> 41;
            case 57 -> 58;
            case 58 -> 26;
            case 59 -> 24;
            case 60 -> 4;
            case 61 -> 5;
            case 62 -> 35;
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
        TextHudElementImpl13.u[n3] = new String(cArray);
        return n3;
    }

    private static void l() {
        Object[] objectArray = q;
        q[0] = "O\u0018\u0006\u0014VRS\u0002\u0004HLFC\u0001OYHNE\u0004\u0015\u0014MJP\u0006O\u03a5";
        objectArray[1] = "dn\ry3Sxt\u000f%)GhwD4-Onr\u001ey(K{pD\u04e6";
        objectArray[2] = "jZ\u0012,:EjZ\u0005p6Jp\u0011\u0005n6_w`W7f";
        objectArray[3] = "]ftp\f\u0014A|v,\u0016\u0000Q\u007f==\u0011\u0013W:`;\n\u0015[ztp-\u0004F`z0\u0019";
        objectArray[4] = "9H\u0019\\z\u000f2G\b\u0013\u001b\u00019L\fI";
        objectArray[5] = "<\u0006Y/u\u0017 \u001c[so\u00030\u001f\u0010bk\u000b6\u001aJ/f\u0012:ZKun\u000e ZQcm\u00070\u0000M/W\u000e2\r[sN\f#\u0001J";
        objectArray[6] = "]>\u0016\fpcV1\u0007C\r{E6\u000e\n";
        objectArray[7] = "\u0019S\u0013;0\u0007\u0005I\u0011g*\u0013\u0015JZv.\u001b\u0013O\u0000;#\u0002\u001f\u000f\u0001a+\u001e\u0005\u000f\u001bw(\u0017\u0015U\u0007;\u0012\u001e\u0017X\u0011g\u000f\u0017\u0005R\u0015r'";
        objectArray[8] = Boolean.TYPE;
        TextHudElementImpl13.u[8] = "java/lang/Boolean";
        objectArray[9] = "ku8T{\rwo:\ba\u0019glq\u0019f\na),\u001f}\fmi8TL\u0016qj\f\u001f}\fmi8";
        objectArray[10] = "\u007fX2w_vtW#83uzU!w\u001f";
        objectArray[11] = "@\\f\u0016lf\\FdJvrLE/[rzJ@u\u0016\u007fcF\u0000g]\u007fgZ\\d\u0016vfK\u0000IMzVCKl]pg";
        objectArray[12] = Void.TYPE;
        TextHudElementImpl13.u[12] = "java/lang/Void";
        objectArray[13] = "\u0016\u0005x?<Z\n\u001fzc&N\u001a\u001c1r!]\u001cYyt/[\f\u0005z?\u0007i\u001c\u0016kd<J:\u0018qw'H\f\u0005~s\"J";
        objectArray[14] = "2;]m\u001e\u0010\u001b\u0002Aw\u001cL\u0001\u0016QtW]\u0006\u0005W1\n[\u001d\u0003[q\u001e\u0010:\u0012Fk\u0010P\u000eL";
        objectArray[15] = "<\bxCUt \u0012z\u001fO`0\u00111\u000eHs6Tl\bSu:\u0014xCen<\u0016z\fIR6\u000ek\u0004If";
        objectArray[16] = "\u000f\u0014(.\u001eZ\u0004\u001b9avZ\n\u0014*";
        objectArray[17] = Float.TYPE;
        TextHudElementImpl13.u[17] = "java/lang/Float";
        objectArray[18] = "JX=JVxVB?\u0016LlFAt\u0007Hd@D.JM`UFt\u025b";
        objectArray[19] = "yzb?B\u0014e``cX\u0000uc+r\\\bsfq?Y\ffd+\u04cf";
        objectArray[20] = "O\rfYG-:-mVVbG5~Q_+/";
        objectArray[21] = ",\u001dqjMfY=ze\\)83qnXsL";
        objectArray[22] = "R\u000f\u0005\u001aC\u000e\u0005\u001a\u0017_>\u001fQ\u0000\u0005\by\u000f8\u000f\u0014\u0017A\u001aY\u001eE\u0017TaR\u000f\u0005\u001aC\u000e\u0005\u001a\u0017_>";
        objectArray[23] = "\t~}m}wR\u007f|\u001f\u001c\nxRC\u001fz$Vc%#!%W";
        objectArray[24] = "Wc=k!\u0018\u0007h%\u007f]\fna&x3\u0018\u0003??s%fW8,|#\u000b\t!'j]";
        objectArray[25] = "\u0016:`\u0002\u0019\u0006B=aP%\u0016\u0017\u007fD5~yD;)\u0010\u001c\u0006\u0004xz]%\u0012\u0016qg\u0016D\u0003Gqrm";
        objectArray[26] = "\u001d1\u0010Dp\u0001\u001cx\r\u0004\u0010_J56\u0016tMJISAaLW$Q\u0019iV'";
        objectArray[27] = "d\u001cx\u0016`*f\u001dlK\u0005y_B1@~55\u0000pJ|UcNg]e?!\u000fm_\u0005";
        objectArray[28] = "\u0006@J\u0017l\u0012R\u001a\u000fRV\u0007P\u0015\n\u0004\u0011\u00179OOX+@F\u000f\f\u000bfy\u0006@J\u0017l\u0012R\u001a\u000fRV";
        objectArray[29] = ")m5l8\u001d|,)pW\u001e{h\u001ba,\u000elu/p6\u0002p\u0014k<1\u001ev~)};\u001c\u0016$,e%\u0006{-<s<e";
        objectArray[30] = "p'%mW\bs7$8(BLd)bS\u000e&&hhQnph\u007f\u007fH\u00042)u}(";
        objectArray[31] = "4^\u001c'?_o_\u001dUo\u001asX\u001d.\u0002X0@\u0005%oZhH\u001fU<[?L@*|\u0018l\u0001y";
        objectArray[32] = "KM*'8n\u001f\u0017ob\u0002o\u0013\u001bs4kc*\u0015s$o\u0005JD&$;z\n\u0007ui\u0002";
        objectArray[33] = ">_?D|NjX>\u0016@\u045aR\n~S/\r-^yR}";
        objectArray[34] = "We0T$-\u0007n(@X\u000bn`$Jb>\u0000$0R:";
        objectArray[35] = "$k\u0001cb-+-Aw\u001f\u03b0H8[dm\u007fu+\u0000rtO";
        objectArray[36] = "\f\u0010-\u00059TE\u0002%\u0019KGP\u001f+\u00197PG+'\u001e7\\[\u001f1bzACL,\fr\u0002\\\nJR0TO\u0013'[ BVp";
        objectArray[37] = "c:{\"b331c6\u001e\u03f6Zh~ax5!ai\"|";
        Object[] objectArray2 = objectArray;
        objectArray[38] = "eL\\\\NJ'\rV^.N>\u0006_NR eL\\\\NJ'\rV^.Nf\u001aEHL\u0019c\u0010\u0000'\u0012\u0010?\u0007ZMPQ5\u0005:";
    }

    private static Class T(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = TextHudElementImpl13.S(l, l2);
            object = q[n];
            try {
                if (!(object instanceof String)) break block2;
                TextHudElementImpl13.q[n] = clazz = Class.forName(u[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field w(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field x(Class clazz, String string, Class clazz2) {
        Field field = TextHudElementImpl13.w(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = TextHudElementImpl13.x(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field U(long l, long l2) {
        int n = TextHudElementImpl13.S(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            String string = u[n];
            int n2 = string.indexOf(8);
            Class clazz = TextHudElementImpl13.T(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextHudElementImpl13.T(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextHudElementImpl13.w(clazz3, string2, clazz2)) != null) {
                    TextHudElementImpl13.q[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextHudElementImpl13.x(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextHudElementImpl13.q[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextHudElementImpl13.T(324336056692847L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method w(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method x(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = TextHudElementImpl13.w(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = TextHudElementImpl13.x(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method V(long l, long l2) {
        int n = TextHudElementImpl13.S(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = u[n];
                int n3 = string2.indexOf(8);
                clazz3 = TextHudElementImpl13.T(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextHudElementImpl13.T(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextHudElementImpl13.w(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextHudElementImpl13.q[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextHudElementImpl13.T(324336056692847L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextHudElementImpl13.x(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextHudElementImpl13.q[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextHudElementImpl13.T(324336056692847L, 0L);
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

    private static MethodHandle l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e6' || c == 'q' || c == '\u00c0' || c == '\u00cf') {
                field = TextHudElementImpl13.U(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e6' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'q' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = TextHudElementImpl13.V(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'e' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = TextHudElementImpl13.l(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl13" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(TextHudElementImpl13.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle1() {
        try {
            return MethodHandles.lookup().findStatic(TextHudElementImpl13.class, "l", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T e(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T l(Object... args) { return null; }
}

