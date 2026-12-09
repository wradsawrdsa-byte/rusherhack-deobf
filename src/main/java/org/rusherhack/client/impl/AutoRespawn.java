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
import net.minecraft.class_418;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.events.game.EventImpl9;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class AutoRespawn
extends ToggleableModule {
    private final Timer field365;
    private final NumberSetting<Float> string86;
    private final BooleanSetting string26;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    public AutoRespawn() {
        super("AutoRespawn", "Automatically respawn when you die", ModuleCategory.MISC);
        long l = a ^ 0x5619E8F507CFL;
        long unused0 = 0x4A913DF911D40AABL ^ l;
        long unused1 = 0x677D51ECAD61CFC4L ^ l;
        AutoRespawn module_812704 = this;
        long unused2 = 0x588CD8D93A9B0DL ^ l;
        module_812704.string26 = new BooleanSetting("AutoRespawn", (2 & 5) != 0);
        AutoRespawn module_8127042 = this;
        long unused3 = 0x7C02246CF833C61FL ^ l;
        this.string86 = new NumberSetting<Float>("Automatically respawn when you die", Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(10.0f));
        AutoRespawn module_8127043 = this;
        this.field365 = new Timer();
        Setting[] settingArray = new Setting[2];
        settingArray[2 & 5] = this.string26;
        settingArray[3 & 5] = this.string86;
        this.registerSettings(settingArray);
    }

    @Subscribe(stage=Stage.PRE)
    private void field89(EventUpdate object) {
        block13: {
            block11: {
                Object object2;
                block12: {
                    boolean bl;
                    block10: {
                        long l = a ^ 0x4486FE2896F3L;
                        int n = RusherhackImpl33.field535();
                        AutoRespawn module_812704 = object3;
                        Object object3 = object;
                        object = module_812704;
                        try {
                            try {
                                try {
                                    bl = Globals.mc.field_1755 instanceof class_418;
                                    if (n == 0) break block10;
                                    if (!bl) break block11;
                                }
                                catch (class_151 class_1512) {
                                    throw AutoRespawn.a(class_1512);
                                }
                                object2 = object;
                                if (n != 0) {
                                }
                                break block12;
                            }
                            catch (class_151 class_1513) {
                                throw AutoRespawn.a(class_1513);
                            }
                            bl = ((AutoRespawn)object2).field365.passed(((Float)((AutoRespawn)object2).string86.getValue()).floatValue() * 1000.0f);
                        }
                        catch (class_151 class_1514) {
                            throw AutoRespawn.a(class_1514);
                        }
                    }
                    try {
                        if (bl) {
                            Globals.mc.field_1724.method_7331();
                            Globals.mc.method_1507(null);
                            object2 = object;
                        }
                        break block13;
                    }
                    catch (class_151 class_1515) {
                        throw AutoRespawn.a(class_1515);
                    }
                }
                ((AutoRespawn)object2).field365.reset();
                return;
            }
            ((AutoRespawn)object).field365.reset();
        }
    }

    @Subscribe
    private void field123(EventImpl9 object) {
        long l = a ^ 0x68FD35B34262L;
        AutoRespawn module_812704 = object2;
        Object object2 = object;
        object = module_812704;
        try {
            if (((Boolean)((AutoRespawn)object).string26.getValue()).booleanValue()) {
                long unused0 = 0x52B7F7854641FE97L ^ l;
                Object[] objectArray = new Object[3];
                objectArray[3 >> 2] = (int)Globals.mc.field_1724.method_23317();
                objectArray[2 ^ 3] = (int)Globals.mc.field_1724.method_23318();
                objectArray[2] = (int)Globals.mc.field_1724.method_23321();
                ChatUtils.print((String)((Object)AutoRespawn.d("\u00c2", "You died at X:%d, Y:%d, Z:%d", (Object)objectArray, (long)-1862400896788842649L, (long)l)));
            }
        }
        catch (class_151 class_1512) {
            throw AutoRespawn.a(class_1512);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    static {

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

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x19DE;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/AutoRespawn", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes("ISO-8859-1");
            AutoRespawn.c[n2] = AutoRespawn.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoRespawn.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoRespawn" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (g[n3] != null) {
            return n3;
        }
        Object object = f[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 30;
            case 1 -> 41;
            case 2 -> 57;
            case 3 -> 43;
            case 4 -> 0;
            case 5 -> 55;
            case 6 -> 21;
            case 7 -> 50;
            case 8 -> 18;
            case 9 -> 32;
            case 10 -> 14;
            case 11 -> 8;
            case 12 -> 39;
            case 13 -> 49;
            case 14 -> 23;
            case 15 -> 2;
            case 16 -> 31;
            case 17 -> 48;
            case 18 -> 29;
            case 19 -> 19;
            case 20 -> 1;
            case 21 -> 28;
            case 22 -> 56;
            case 23 -> 17;
            case 24 -> 13;
            case 25 -> 22;
            case 26 -> 9;
            case 27 -> 53;
            case 28 -> 6;
            case 29 -> 34;
            case 30 -> 63;
            case 31 -> 4;
            case 32 -> 40;
            case 33 -> 7;
            case 34 -> 20;
            case 35 -> 44;
            case 36 -> 25;
            case 37 -> 54;
            case 38 -> 58;
            case 39 -> 59;
            case 40 -> 5;
            case 41 -> 16;
            case 42 -> 62;
            case 43 -> 38;
            case 44 -> 37;
            case 45 -> 26;
            case 46 -> 51;
            case 47 -> 24;
            case 48 -> 42;
            case 49 -> 33;
            case 50 -> 10;
            case 51 -> 45;
            case 52 -> 11;
            case 53 -> 36;
            case 54 -> 46;
            case 55 -> 12;
            case 56 -> 47;
            case 57 -> 27;
            case 58 -> 15;
            case 59 -> 3;
            case 60 -> 61;
            case 61 -> 60;
            case 62 -> 52;
            default -> 35;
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
        AutoRespawn.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "3kJ\"j18d[m\u000216kH";
        objectArray[1] = Float.TYPE;
        AutoRespawn.g[1] = "java/lang/Float";
        objectArray[2] = "9\u001cV\r\u001a2%\u0006TQ\u0000&5\u0005\u001f@\u0004.3\u0000E\r\u0001*&\u0002\u001f\u046f";
        objectArray[3] = "%\u0006m\tB\f9\u001coUX\u0018)\u001f$D_\u000b/ZyBD\r#\u001am\tr\u0016%\u0018oF^*/\u0000~N^\u001e";
        objectArray[4] = "\u001eO>]8Y\u0015@/\u0012TZ\u001bB-]x";
        objectArray[5] = Boolean.TYPE;
        AutoRespawn.g[5] = "java/lang/Boolean";
        objectArray[6] = "YGK/H\fE]IsR\u0018U^\u0002bV\u0010S[X/[\t_\u001bJd[\rCGI/W\u0016R@@d\u00144YQYm_:WAIfU\u000bO";
        objectArray[7] = "HSe\u0019\f1TIgE\u0016%DJ,T\u00116B\u000fwC\u0017(T\u000fTR\f7NNl";
        objectArray[8] = "29Z^\u0003\t96K\u0011~\u0011*1BX";
        objectArray[9] = "|B(y\u000fe`X*%\u0015qp[a4\u0011yv^;y\u001c`z\u001e)2\u001cdfB*y\u0010\u007fwE#2S]|T:;\u0018";
        objectArray[10] = "i\t&,xv@0:6z*Z$*51;]7,pl=F1 0xva =*v6U~";
        objectArray[11] = Void.TYPE;
        AutoRespawn.g[11] = "java/lang/Void";
        objectArray[12] = "`?\u0019^bv|%\u001b\u0002xbl&P\u0013\u007fqjc\r\u0015dwf#\u0019^^vb/\u001b\u0002Cf{9\u0017\u001ew";
        objectArray[13] = "\u0001\u000f\u007f-nw\u001d\u0015}qtc\r\u00166`sp\u000bSmwun\u001dSLjqg\u001c";
        objectArray[14] = "\u000f>xFEQ\u000f>o\u001aI^\u0015uo\u0004IK\u0012\u0004;\\\u001e";
        objectArray[15] = Double.TYPE;
        AutoRespawn.g[15] = "java/lang/Double";
        objectArray[16] = ",+F\u0015F&'$WZ!$2/W\u0011\u001a";
        objectArray[17] = Integer.TYPE;
        AutoRespawn.g[17] = "java/lang/Integer";
        objectArray[18] = "\f/,(qn\f/;t}a\u0016d;j}t\u0011\u0015k7,";
        objectArray[19] = "3\u0004!\b-|/\u001e#T7h?\u001dhE0{9X5C+}5\u0018!\b\fl(\u0002/H8";
        objectArray[20] = "!G$\u0016Ak*H5Y e!C1\u0003";
        objectArray[21] = ")B-\u0016\tU)B:J\u0005Z3\t:T\u0005O4xh\rU";
        objectArray[22] = "!CV{sbTc]tb-5mV\u007ffwA";
        objectArray[23] = "#6\n\u0019'=?,\bE=)//CT9!)*\u0019\u001948%j\u0018C<$?j._4<\u00190\u0004[&";
        objectArray[24] = "~\u0017\u0007\u00162\bb\r\u0005J(\u001cr\u000eN[,\u0014t\u000b\u0014\u0016!\rxK'T/\u001fp\t\u0013";
        objectArray[25] = "  #d\u001bl<:!8\u0001x,9j)\u0005p*<0d\u0000t?>j\u0336";
        objectArray[26] = "\u0006\u001b\u0013pi;\u0006\u001b\u0004,e4\u001cP\u00042e!\u001b!Sm3";
        objectArray[27] = "'g@vJ\n.6\u0011t,O$?Wbk_M1X6\u0017\t6aKwN1'g@vJ\n.6\u0011t,";
        objectArray[28] = "sD1\u0011\u001d\u000b2CiTr\u011cJ\u0002bU\u0012\b2\u0002~PC";
        objectArray[29] = "##i\u0002\t\u001c$>1I2\u001b).1_eLwyi3[J:;>\rV\u0004!'";
        objectArray[30] = "s@X62p~MR\u007f\u000e%r]=/j7r!\u000f93-m\u001f\u001b?~:\u001f";
        objectArray[31] = "9op^4nxh(\u001b[\u03a2\u0000\"t^a8?)'Y:";
        objectArray[32] = "R\rf&r.\u0001\u001a{e\u0000\u001a/0]Z<9\u001e\u0017d+o.\u0003T";
        objectArray[33] = "C\f\fCzBH_\u000b\u0018B\u0005\u001bMH\u0014.}\u001bP\u000eF(\u0003\u001dGLEBF\u0016\fY\u0005(\u001f\b_\u000fy";
        objectArray[34] = "+\u0002\u0006K&\u0014{F\u0001LC\u0000w^__*\fNP_O.j+]\u0001X?\u0000rCR\u000eC";
        objectArray[35] = "Crm)6\r\u0006ev%\n\u001c\u0010rrbv\u000b\u0007F~ev\u0007\u001brh\u00195Z\u0019po}l\u001aC,\u0013)0\u001b\u0006rzct\u001b\r\u001d";
        objectArray[36] = "\u000f4mTRdN35\u0011=c6%+\u000fS:\u0007:o\u0011\u0006\n[07\u0005\r;Dt)P=";
        objectArray[37] = "\u0010\u001a\u000fgLA\u0017\u0007W,wF\u001a\u0017W: \u0011DG\u000eV\u0016G\u001f\u0011]fLH\u0006J";
        objectArray[38] = "B\u0012to\u0004Y\u0003\u0015,*k\u03f1{^5<\u0012H\u0002\u0005w0S";
        objectArray[39] = "c>\u0006n\u001adhm\u00015\"!?\u007fT(\"khyB;K!,yIT";
        objectArray[40] = "6u_Q\\wreZk^gnqX,N\u000e33X\u0015E|e0EW 2sf\u000f\u0017Yvcc5";
        objectArray[41] = "RKlV\\K_\u0005wJ7\u0010V\b~I[\"\u0001O%\u0014\u000euR\u0012#\u0011]\u000bT\u0005a\u00127";
        objectArray[42] = "$\u0003\u000eza\u0006>\u000f\u001b'\u0006\u04a8D\b\u0000\u007f=]?X\u0013>de";
        objectArray[43] = "j9\u0013<\u0006h:}\u0014;ch8fS($xQ9J\u007f\tj;`T,_\u0016j9\u0013<\u0006h:}\u0014;c";
        objectArray[44] = "Hb0.\u0007{E,+2l L!\"1\u0000\u0012\u001efyolu\u001b 99\u0005?_ 2V";
        objectArray[45] = "/H{jew-M{~\u000ef\u0012\u001c|v6+`EcjqJ/[d,o8vDxk\u000e";
        objectArray[46] = "[\u001eJ7RGVPQ+9\u001c_]X(U.\b\u001a\u0003v\ty[G\u0005pS\u0007]PGs9";
        objectArray[47] = "$!\u0014\u001fGw#<LT|{\"=HI\u0010Iv|\u0010\u0011|\u007f %C@L%/<\u0018.L$2:GG\u0006`21(";
        objectArray[48] = "i34T\u0012_0,(\u0013sC333\u0005\u000f-i34T\u0012_0,(\u0013sC12m\n\u000e\u00100 9lNW6q7\u001e\u0017H*6V";
        objectArray[49] = "R#p\u0018l2B!d\u001eU(G{h\u0007UmGx6\u001a'4Xdq{ej@aa\u0012/.@j\u000e";
        objectArray[50] = "ggu>W`#wp\u0004E}<wcZB}&s\u001f=\u0014t%{mk\u0017ig\u001e";
        objectArray[51] = "6b\u000b\tn?h5J\u001b\n42\u0005\u001f\u00166`bl\u0018\u000bn+";
        objectArray[52] = "5<HCUs>oO\u0018m`\u0004;\r\u001bU-vb\u0012\u0007\u0012L9|\u0015A\f>`c\t\u0006m";
        Object[] objectArray2 = objectArray;
        objectArray[53] = "FbS\u0011\r0K,H\rfkB!A\u000e\nY\u0015f\u001aPY\u000eF;\u001cV\fp@,^Uf";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AutoRespawn.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                AutoRespawn.f[n] = clazz = Class.forName(g[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field o(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field p(Class clazz, String string, Class clazz2) {
        Field field = AutoRespawn.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AutoRespawn.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AutoRespawn.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoRespawn.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoRespawn.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoRespawn.o(clazz3, string2, clazz2)) != null) {
                    AutoRespawn.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoRespawn.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoRespawn.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoRespawn.D(1411001144919717L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method o(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method p(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = AutoRespawn.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AutoRespawn.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AutoRespawn.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = g[n];
                int n3 = string2.indexOf(8);
                clazz3 = AutoRespawn.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoRespawn.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoRespawn.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoRespawn.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoRespawn.D(1411001144919717L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoRespawn.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoRespawn.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoRespawn.D(1411001144919717L, 0L);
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

    private static MethodHandle h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ec' || c == 'y' || c == 'a' || c == '\u00ee') {
                field = AutoRespawn.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ec' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'y' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'a' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AutoRespawn.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fe' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AutoRespawn.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AutoRespawn" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AutoRespawn.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoRespawn.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

