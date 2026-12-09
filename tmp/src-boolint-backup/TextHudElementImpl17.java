/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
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
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$171;
import org.rusherhack.client.impl.render.RenderImpl7;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class TextHudElementImpl17
extends TextHudElement {
    private final BooleanSetting invoke23;
    private final BooleanSetting field268;
    private final NumberSetting<Double> invoke2;
    private final ColorSetting invoke111;
    private final BooleanSetting string77;
    private final EnumSetting<Rusherhack$171> f;
    private final BooleanSetting decrypt8;
    private final StringSetting string160;
    private static final long e;
    private static final String[] o;
    private static final String[] p;
    private static final Map q;
    private static final Object[] u;
    private static final String[] v;

    @Override
    public double getScale() {
        long l = e ^ 0x228A68BF9CAAL;
        return super.getScale() * (Double)this.invoke2.getValue();
    }

    public TextHudElementImpl17() {
        super("Test");
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = e ^ 0x4A2838F4997EL;
                    boolean bl2 = Rusherhack$171.string83();
                    TextHudElementImpl17 c_F455D5 = this;
                    long unused0 = 0x39F7CD5230700950L ^ l;
                    TextHudElementImpl17 c_F455D52 = this;
                    long unused1 = 0x9776DFE49CBBAD5L ^ l;
                    c_F455D5.invoke2 = new NumberSetting<Double>(RenderImpl7.field245("Ls~|z"), 1.0, 0.5, 2.0);
                    TextHudElementImpl17 c_F455D53 = this;
                    long unused2 = 0x4506D016D6285AE0L ^ l;
                    c_F455D52.f = new EnumSetting<Rusherhack$171>("TestEnum", Rusherhack$171.ONE);
                    TextHudElementImpl17 c_F455D54 = this;
                    long unused3 = 0x48ABDD69F25F9296L ^ l;
                    c_F455D5.field268 = new BooleanSetting(RenderImpl7.field245("Kuld."), (3 & 5) != 0);
                    TextHudElementImpl17 c_F455D55 = this;
                    long unused4 = 0xEB0CDBF6C60D51AL ^ l;
                    c_F455D5.string77 = new BooleanSetting("Test2 but sub setting", 3 >> 1);
                    TextHudElementImpl17 c_F455D56 = this;
                    long unused5 = 0x4D6F2D357847E61BL ^ l;
                    c_F455D5.decrypt8 = new BooleanSetting(RenderImpl7.field245("^^PDWUM0P^Z0S_S"), 3 >> 1);
                    TextHudElementImpl17 c_F455D57 = this;
                    long unused6 = 0x4762CF8A90865F27L ^ l;
                    c_F455D5.invoke23 = new BooleanSetting("idk anymore", (3 & 5) != 0);
                    TextHudElementImpl17 c_F455D58 = this;
                    long unused7 = 0x7649D2C819D43591L ^ l;
                    c_F455D5.invoke111 = new ColorSetting(RenderImpl7.field245("<enc:40dcd875>"), Color.CYAN);
                    TextHudElementImpl17 c_F455D59 = this;
                    long unused8 = 0x5D053E5BE83146B0L ^ l;
                    long unused9 = 0x17466DD84F7E285AL ^ l;
                    c_F455D5.string160 = new StringSetting("f_aN2IfH{Tu", RenderImpl7.field245("dzck"));
                    Setting[] settingArray = new Setting[5 >> 2];
                    settingArray[3 >> 2] = this.decrypt8;
                    c_F455D5.string77.addSubSettings(settingArray);
                    boolean bl3 = bl2;
                    try {
                        try {
                            Setting[] settingArray2 = new Setting[2];
                            settingArray2[2 & 5] = this.string77;
                            settingArray2[3 & 5] = this.invoke23;
                            this.field268.addSubSettings(settingArray2);
                            Setting[] settingArray3 = new Setting[5];
                            settingArray3[5 >> 3] = this.invoke2;
                            settingArray3[5 >> 2] = this.f;
                            settingArray3[2] = this.field268;
                            settingArray3[3] = this.invoke111;
                            settingArray3[4] = this.string160;
                            TextHudElementImpl17.e("\u00f0", (Object)this, (Object)settingArray3, (long)-4048160468830881329L, (long)l);
                            this.setToggled((2 ^ 3) != 0);
                            if (bl3) break block4;
                            if (!Setting.string140()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw TextHudElementImpl17.b(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw TextHudElementImpl17.b(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    @Override
    public String getText() {
        long l = e ^ 0x154AA5E2E8D0L;
        long unused0 = 0x5944AB4EB600BE18L ^ l;
        return "this is an epic test";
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x144A;
        if (p[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])q.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    q.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl17", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = o[n2].getBytes("ISO-8859-1");
            TextHudElementImpl17.p[n2] = TextHudElementImpl17.e(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return p[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = TextHudElementImpl17.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl17" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int S(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (v[n3] != null) {
            return n3;
        }
        Object object = u[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 34;
            case 1 -> 40;
            case 2 -> 19;
            case 3 -> 25;
            case 4 -> 57;
            case 5 -> 5;
            case 6 -> 7;
            case 7 -> 0;
            case 8 -> 6;
            case 9 -> 13;
            case 10 -> 9;
            case 11 -> 54;
            case 12 -> 14;
            case 13 -> 46;
            case 14 -> 36;
            case 15 -> 17;
            case 16 -> 44;
            case 17 -> 11;
            case 18 -> 10;
            case 19 -> 12;
            case 20 -> 62;
            case 21 -> 1;
            case 22 -> 41;
            case 23 -> 24;
            case 24 -> 28;
            case 25 -> 49;
            case 26 -> 20;
            case 27 -> 23;
            case 28 -> 30;
            case 29 -> 55;
            case 30 -> 8;
            case 31 -> 21;
            case 32 -> 56;
            case 33 -> 39;
            case 34 -> 16;
            case 35 -> 58;
            case 36 -> 22;
            case 37 -> 53;
            case 38 -> 42;
            case 39 -> 3;
            case 40 -> 33;
            case 41 -> 50;
            case 42 -> 27;
            case 43 -> 37;
            case 44 -> 60;
            case 45 -> 4;
            case 46 -> 29;
            case 47 -> 26;
            case 48 -> 61;
            case 49 -> 35;
            case 50 -> 38;
            case 51 -> 15;
            case 52 -> 59;
            case 53 -> 52;
            case 54 -> 63;
            case 55 -> 45;
            case 56 -> 31;
            case 57 -> 51;
            case 58 -> 2;
            case 59 -> 48;
            case 60 -> 47;
            case 61 -> 18;
            case 62 -> 43;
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
        TextHudElementImpl17.v[n3] = new String(cArray);
        return n3;
    }

    private static void l() {
        Object[] objectArray = u;
        u[0] = "\u00059?~yT\u0019#=\"c@\t v3dS\u000fe+5\u007fU\u0003%?~XD\u001e?1>l";
        objectArray[1] = "&%G5\u007fk-*Vz\u001ee&!R ";
        objectArray[2] = "}\tYdk\u0005a\u0013[8q\u0011q\u0010\u0010)u\u0019w\u0015Jdp\u001db\u0017\u0010\u0523";
        objectArray[3] = "\nw<1\u00106\u0016m>m\n\"\u0006nu|\r1\u0000+(z\u00167\fk<1,6\bg>m1&\u0011q2q\u0005";
        objectArray[4] = "\b8PjTM\u00037A%>N\u0017;Jn";
        objectArray[5] = Double.TYPE;
        TextHudElementImpl17.v[5] = "java/lang/Double";
        objectArray[6] = "#/LH\u000e\u001c?5N\u0014\u0014\b/6\u0005\u0005\u0013\u001b)sH\t\u0011\u0004-3OH\u0019\u0011/8[\u0012\u0015\u0006\".\u0005%\u0013\u0004!<E\u00029\u0011/8[\u0012\u0015\u0006\"";
        objectArray[7] = ">\u0016\u0013\u0019\u0003\u00065\u0019\u0002V~\u001e&\u001e\u000b\u001f";
        objectArray[8] = Boolean.TYPE;
        TextHudElementImpl17.v[8] = "java/lang/Boolean";
        objectArray[9] = "g\u0016\"\rNpz\u0003z/\u000f}b\u0005";
        objectArray[10] = "}3`\u000f\u0007qa)bS\u001deq*)B\u0019mw/s\u000f\u001cib-)S\u0010jv$u\u000f\u0218";
        objectArray[11] = "0e;\u001e\u001aM\u0019\\'\u0004\u0018\u0011\u0003H7\u0007S\u0000\u0004[1B\u000e\u0006\u001f]=\u0002\u001aM8L \u0018\u0014\r\f\u0012";
        objectArray[12] = Void.TYPE;
        TextHudElementImpl17.v[12] = "java/lang/Void";
        objectArray[13] = "\u0018tET#\u0010\u0004nG\b9\u0004\u0014m\f\u0019=\f\u0012hVT8\b\u0007j\f\u053d";
        objectArray[14] = "kA\u000fkKUw[\r7QAgXF&VRa\u001d\u001b MTm]\u000fk{Ok_\r$WsaG\u001c,WG";
        objectArray[15] = "\u007fI\"o\u0011tcS 3\u000b`sPk\"\u000fhuU1o\u0002qy\u0015#$\u0002ueI o\u000btt\u0015\r4\u0007D|^($\ru";
        objectArray[16] = "?i\u000f\u001f#q4f\u001ePOr:d\u001c\u001fc";
        objectArray[17] = ">HF\u0011/W\"RDM5C2Q\u000f\\1K4TU\u0011<R8\u0014RZ)V8TF\u0011\u001eM=USl8V%SOX";
        objectArray[18] = "t)gH\u0019\u0016t)p\u0014\u0015\u0019nbp\n\u0015\fi\u0013\"SE";
        objectArray[19] = "\"L-9W\t>V/eM\u001d.UdtJ\u000e(\u0010,rD\b8L/9l:(_>bW\u0019\u000eQ$qL\u001b8L+uI\u0019";
        objectArray[20] = "Y\u0016++khp/71i4j;'2\"%m(!w\u007f#v.-7khQ?0-e(ea";
        objectArray[21] = "Q2*?k\u0014M((cq\u0000]+crv\u0013[n>tm\u0015W.*?\\\u000fK-\u001etm\u0015W.*";
        objectArray[22] = "Z\u0012iwLMF\bk+VYV\u000b :QJPN}<JL\\\u000eiwmLG\t`>m]A\u0014g7Y";
        objectArray[23] = "^\u000e\u001f\u0001wY\u0004U\u0012\u007f\u05100\u0006I\u0010\u000ft@\u0004W]\u001d\u0011";
        objectArray[24] = "<\u0015\f\u0018)8=\n\u0018C\u0019\u0002S&3%'3{RET&,o\t";
        objectArray[25] = "\u00013A\n+\"\u0007y\u0003\u000b\u0010\u027a>6\u0003Wyc\u0007j\u000bH!_\u0003;S^,f_3L\u0006\u0010";
        objectArray[26] = "l!)\u0015MF6z$kBCeBd\u0001pBuex\rDT\tuf\u001bZR5!r\u0001Z/9ciVS@o~}\u001b+";
        objectArray[27] = "Qp\u0010\u0006\nN\u001bv\u0017\u0005xv&T(U\u0011\t\u0002kW\u001f\u0017\u000e\u0001";
        objectArray[28] = "c)w;\u001dxht7rrj1r4n5zX*u=\u0017icj$b\u001f\u0014c)w;\u001dxht7rr";
        objectArray[29] = "M:O5\\PO~Kh!\u03a7tpNn\\\u0001OzPuJ";
        objectArray[30] = "h\niccI2Qd\u001djMql0yxM\r\u000bdeaBjV=\"k ";
        objectArray[31] = "v\\\u001dM+{\"O\\@G|r\\0U(h{M\u00002zx P\tBxfmBl\u0002=w\"X\u0003T co ";
        objectArray[32] = "\u0004l\u0001c\u0010l\u001ee\u0002z`,\u0007d\u001fh'<n=\u001d:\u00107\u001e?\u0003w\u0002R\u0004l\u0001c\u0010l\u001ee\u0002z`";
        objectArray[33] = "d#i\u001e0?fgmCM\u00c4]b#Vr~b*w\u001b ";
        objectArray[34] = "\u001e32\u0019qf\u001cw6D\f\u0483'#r^6 G,qL7";
        objectArray[35] = "\fW4=:\u007f\u000e\u00130`G\u03d05\u001d5f:.\u000e\u0017+},";
        objectArray[36] = "enE{`8/hBx\u0012\u03f4T:\u0002&b\"$8\u001ckpG";
        objectArray[37] = "uq\u000b$V:w5\u000fy+\u015eL;\n\u007fVkw1\u0014d@";
        objectArray[38] = "\u0002\"\"/GU\u0000f&r:\u0004;2%)B\u0001\u0005>&|\u0002nP$foUP\\'3/:";
        objectArray[39] = "h,\u0002$\u0016\ncqBmy\n4nVx\u00148:wAqyZo-YaB\u001a>rQ\u001c";
        objectArray[40] = ":\u0015t\u0010g}`Nyn\u01e5\u0014bR{\u001edd`L6\f\u0001$%]y\u0016nr8I4n";
        objectArray[41] = "xQ!\u001e\t )QwD6+y_+[J<nk'\\J0r_1 Z.dA7\u001c\u000e:~AJ\u0010L!)H%FQ5d0";
        objectArray[42] = "IH\\G(\u0014\u0012@\u001aWHIu\u0012R^!YLNZAyeH\u001f\u0002Wt\\\u0014\u0017\u001d\u000fH";
        objectArray[43] = "!\u007fC`\f #;G=q\u0242\u00185B;\fq#?\\ \u001a";
        objectArray[44] = "\u0005T.{`!\u0007\u0010*&\u001dt<B//`cL\u0016:-x";
        Object[] objectArray2 = objectArray;
        objectArray[45] = "Ku1n\u0013NI153n\u0505r`3=U\u001f\u0003t+nU";
    }

    private static Class T(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = TextHudElementImpl17.S(l, l2);
            object = u[n];
            try {
                if (!(object instanceof String)) break block2;
                TextHudElementImpl17.u[n] = clazz = Class.forName(v[n]);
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
        Field field = TextHudElementImpl17.w(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = TextHudElementImpl17.x(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field U(long l, long l2) {
        int n = TextHudElementImpl17.S(l, l2);
        Object object = u[n];
        if (object instanceof String) {
            String string = v[n];
            int n2 = string.indexOf(8);
            Class clazz = TextHudElementImpl17.T(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextHudElementImpl17.T(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextHudElementImpl17.w(clazz3, string2, clazz2)) != null) {
                    TextHudElementImpl17.u[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextHudElementImpl17.x(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextHudElementImpl17.u[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextHudElementImpl17.T(117671512912539L, 0L);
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
        Method method = TextHudElementImpl17.w(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = TextHudElementImpl17.x(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method V(long l, long l2) {
        int n = TextHudElementImpl17.S(l, l2);
        Object object = u[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = v[n];
                int n3 = string2.indexOf(8);
                clazz3 = TextHudElementImpl17.T(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextHudElementImpl17.T(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextHudElementImpl17.w(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextHudElementImpl17.u[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextHudElementImpl17.T(117671512912539L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextHudElementImpl17.x(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextHudElementImpl17.u[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextHudElementImpl17.T(117671512912539L, 0L);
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
            if (c == 'y' || c == 'o' || c == 'Z' || c == '\u00ca') {
                field = TextHudElementImpl17.U(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'y' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'o' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'Z' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = TextHudElementImpl17.V(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'U' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = TextHudElementImpl17.l(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl17" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(TextHudElementImpl17.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TextHudElementImpl17.class, "l", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

