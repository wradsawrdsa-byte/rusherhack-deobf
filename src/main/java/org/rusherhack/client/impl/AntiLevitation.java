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
import net.minecraft.class_1294;
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl15;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$226;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class AntiLevitation
extends ToggleableModule {
    private final EnumSetting<Rusherhack$226> invoke2;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    public AntiLevitation() {
        super("AntiLevitation", RusherhackImpl15.string74("Removes the levitation effect"), ModuleCategory.PLAYER);
        long l = a ^ 0x78832675F303L;
        AntiLevitation module_406737 = this;
        long unused0 = 0x4B8CEDBA5D8CFEF8L ^ l;
        long unused1 = 0x6DE258AAB07292E4L ^ l;
        AntiLevitation module_4067372 = this;
        long unused2 = 0x2659658D71F24743L ^ l;
        long unused3 = 0x5FEBED14ED04EF15L ^ l;
        module_406737.invoke2 = new EnumSetting<Rusherhack$226>("AntiLevitation", RusherhackImpl15.string74("AntiLevitation"), Rusherhack$226.REMOVE);
        Setting[] settingArray = new Setting[2 ^ 3];
        settingArray[5 >> 3] = this.invoke2;
        module_406737.registerSettings(settingArray);
    }

    @Override
    public String getMetadata() {
        long l = a ^ 0x4F1D01D45510L;
        return this.invoke2.getDisplayValue();
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe
    private void string45(EventUpdate var1_1) {

    }
    static {
        block11: {
            block10: {
                AntiLevitation.a = RusherhackImpl47.a(-6077820169151797863L, -6603630737808122585L, MethodHandles.lookup().lookupClass()).a(265902354848787L);
                AntiLevitation.f = new Object[52];
                AntiLevitation.g = new String[52];
                AntiLevitation.b();
                AntiLevitation.e = new HashMap<K, V>(13);
                var0 = AntiLevitation.a ^ 129527978097761L;
                var2_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[4];
                var7_4 = 0;
                var6_5 = "\u00e6\u00e7\u0080r0\u00f77k\u00c2\u00eb\u0004i\u00fbh\u00db\u00da\u0018\u00f8\u00f9T\u0005\u00a9Qk\u0004\b\u00bfl\u00dfK\u00bc~.Z\u0098\u00a4\u00a2\u00d4\u0012\u00ca\u0097";
                var8_6 = "\u00e6\u00e7\u0080r0\u00f77k\u00c2\u00eb\u0004i\u00fbh\u00db\u00da\u0018\u00f8\u00f9T\u0005\u00a9Qk\u0004\b\u00bfl\u00dfK\u00bc~.Z\u0098\u00a4\u00a2\u00d4\u0012\u00ca\u0097".length();
                var5_7 = 16;
                var4_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var4_8;
                    v4 = var6_5.substring(v3, v3 + var5_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = AntiLevitation.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        continue;
                    }
                    var6_5 = "^\u00df\u001a\u0084\u0001 d-\u00a1\u00f1i^\u0007,\u00db\u009e\u00e1^\u0093\u00db\u0007N\u0005H\u00f7\u0094\u0017\u00dfy\u00bbC\rj\u00c4!E1\u00a8\u008e\u001d\u00de\u00ae\u0087m\u00ac,\u00c4\u009a@if\u00fdg\u00e3\u00e2\u00cdj\bc\u0085\u00e4gIOm\u00fb3\u0002~\u00c0\u00ad\u00d7\u00bd\u001b\u00d7\u00c4lZ\u00b6[\u001d\u0097+\u00ecmTE\u008c2\u0011\u00cbH\u00f1\u00e1a\u000f\u009f\u001f\u00cc>\u0007)t\u00a60\u00ba\u0018\u00a4\u00c1\u001c\u0003\u00c2G";
                    var8_6 = "^\u00df\u001a\u0084\u0001 d-\u00a1\u00f1i^\u0007,\u00db\u009e\u00e1^\u0093\u00db\u0007N\u0005H\u00f7\u0094\u0017\u00dfy\u00bbC\rj\u00c4!E1\u00a8\u008e\u001d\u00de\u00ae\u0087m\u00ac,\u00c4\u009a@if\u00fdg\u00e3\u00e2\u00cdj\bc\u0085\u00e4gIOm\u00fb3\u0002~\u00c0\u00ad\u00d7\u00bd\u001b\u00d7\u00c4lZ\u00b6[\u001d\u0097+\u00ecmTE\u008c2\u0011\u00cbH\u00f1\u00e1a\u000f\u009f\u001f\u00cc>\u0007)t\u00a60\u00ba\u0018\u00a4\u00c1\u001c\u0003\u00c2G".length();
                    var5_7 = 48;
                    var4_8 = -1;
lbl37:
                    // 2 sources

                    while (true) {
                        v6 = ++var4_8;
                        v4 = var6_5.substring(v6, v6 + var5_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = AntiLevitation.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2_1.doFinal(v4.getBytes("ISO-8859-1"));
            switch (v5) {
                default: {
                    break;                }
                case 0:
lbl54:
                // 1 sources

                break;            }
        }
        AntiLevitation.b = var9_3;
        AntiLevitation.c = new String[4];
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2B73;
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
                throw new RuntimeException("org/rusherhack/client/impl/AntiLevitation", exception);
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
            AntiLevitation.c[n2] = AntiLevitation.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AntiLevitation.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AntiLevitation" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 7;
            case 1 -> 44;
            case 2 -> 29;
            case 3 -> 41;
            case 4 -> 33;
            case 5 -> 17;
            case 6 -> 42;
            case 7 -> 50;
            case 8 -> 15;
            case 9 -> 24;
            case 10 -> 46;
            case 11 -> 37;
            case 12 -> 61;
            case 13 -> 5;
            case 14 -> 56;
            case 15 -> 43;
            case 16 -> 19;
            case 17 -> 62;
            case 18 -> 0;
            case 19 -> 30;
            case 20 -> 32;
            case 21 -> 28;
            case 22 -> 39;
            case 23 -> 54;
            case 24 -> 47;
            case 25 -> 9;
            case 26 -> 21;
            case 27 -> 22;
            case 28 -> 6;
            case 29 -> 51;
            case 30 -> 16;
            case 31 -> 52;
            case 32 -> 55;
            case 33 -> 2;
            case 34 -> 1;
            case 35 -> 59;
            case 36 -> 25;
            case 37 -> 11;
            case 38 -> 26;
            case 39 -> 8;
            case 40 -> 13;
            case 41 -> 53;
            case 42 -> 27;
            case 43 -> 23;
            case 44 -> 45;
            case 45 -> 18;
            case 46 -> 49;
            case 47 -> 38;
            case 48 -> 57;
            case 49 -> 14;
            case 50 -> 63;
            case 51 -> 58;
            case 52 -> 12;
            case 53 -> 31;
            case 54 -> 34;
            case 55 -> 40;
            case 56 -> 3;
            case 57 -> 4;
            case 58 -> 35;
            case 59 -> 20;
            case 60 -> 48;
            case 61 -> 36;
            case 62 -> 10;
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
        AntiLevitation.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "\\$\b?oS@>\ncuGP=ArrTVx\u001ctiRZ8\b?XHF;<tiRZ8\b";
        objectArray[1] = "\u001e\tmX[)\u0015\u0006|\u0017&1\u0006\u0001u^";
        objectArray[2] = "\\\"\u0007$`\u001a@8\u0005xz\u000eP;Ni~\u0006V>\u0014${\u0002C<N\u03bb";
        objectArray[3] = "$\u0015\u001b=\\\u001d8\u000f\u0019aF\t(\fRpB\u0001.\t\b=G\u0005;\u000bR\u01bc";
        objectArray[4] = "q\u0015Ie6qm\u000fK9,e}\f\u0000((m{\tZe%twIH.%pk\u0015Ke)kz\u0012B.jIq\u0003['!";
        objectArray[5] = ")~E<]2\u0000GY&_n\u001aSI%\u0014\u007f\u001d@O`Iy\u0006FC ]2!W^:Sr\u0015\t";
        objectArray[6] = Void.TYPE;
        AntiLevitation.g[6] = "java/lang/Void";
        objectArray[7] = "g\u001c$\u000fx:{\u0006&Sb.k\u0005mBf&m\u00007\u000f\u03ce";
        objectArray[8] = "=A\u0005+\u0016\r![\u0007w\f\u00191XLf\b\u00117]\u0016+\u0005\b;\u001d\u0017q\r\u0014!\u001d\rg\u000e\u001d1G\u0011+7\u001b \\\u000ei\u0006\u0019 ";
        objectArray[9] = "w\u0001\rr6+k\u001b\u000f.,?{\u0018D?(7}\u001d\u001er%.q]\f9%*m\u0001\u000fr)1|\u0006\u00069j\u0013w\u0017\u001f0!\u001dy\u0007\u000f;+,a";
        objectArray[10] = "7\u0001\u0019\u0005jg7\u0001\u000eYfh-J\u000eGf}*;Z\u001f1";
        objectArray[11] = "#I-\b0\u001c#I:T<\u00139\u0002:J<\u0006>sk\u0012n";
        objectArray[12] = "\rFT%OS\rFCyC\\\u0017\rCgCI\u0010|\u00163\u001a\n";
        objectArray[13] = Boolean.TYPE;
        AntiLevitation.g[13] = "java/lang/Boolean";
        objectArray[14] = "`uhqs\u0018`u\u007f-\u007f\u0017z>\u007f3\u007f\u0002}O-m'E";
        objectArray[15] = "a:q\u0006h\u0000a:fZd\u000f{qfDd\u001a|\u00006\u00190";
        objectArray[16] = "z\u0006^;J7z\u0006IgF8`MIyF-g<\u0019%\u0013";
        objectArray[17] = Double.TYPE;
        AntiLevitation.g[17] = "java/lang/Double";
        objectArray[18] = "[2Kue\u0003[2\\)i\fAy\\7i\u0019F\b\fj8";
        objectArray[19] = "\u0010\u001ciY\u001d%\f\u0006k\u0005\u00071\u001c\u0005 \u0014\u0000\"\u001a@}\u0012\u001b$\u0016\u0000iY<5\u000b\u001ag\u0019\b";
        objectArray[20] = "K{V/(\u001f@tG`I\u0011K\u007fC:";
        objectArray[21] = "iekA!3u\u007fi\u001d;'e|\"\f?/cyxA:+v{\"\u0277";
        objectArray[22] = Integer.TYPE;
        AntiLevitation.g[22] = "java/lang/Integer";
        objectArray[23] = "\u001f_f1\u001bz\u001f_qm\u0017u\u0005\u0014qs\u0017`\u0002e#*G";
        objectArray[24] = "g_c2#ng_tn/a}\u0014tp/tze&*{1";
        objectArray[25] = "\u001d-j/\u0012l\u00017hs\bx\u00114#b\fp\u00171y/\u0001i\u001bqJm\u000f{\u00133~";
        objectArray[26] = "gzCtJ8d#\u0001,p>5>\u001f(\u001c\far@~@[hrFt\u000b)e9C~p";
        objectArray[27] = "O\u0002v]NB\u0012\u0015v \u0010K_'&[\u0007BJ\u001a\u0019I\u001b[Nk?\u0019\u0010@Y\u0013,]\u0000&";
        objectArray[28] = "U<^\u001f\u001cBGj\r_dL_7\u0003K3\u001b\u0001`['[\u001a\u0002a]DXC@9";
        objectArray[29] = "_0\u00004@\u0013T Q>!D^!elEV^]W{M\u0011WbK\u007fSV3";
        objectArray[30] = "[t\u0012:G\t\rq\u001aqv\u013f5 \u0011e\f\u0004\u0005-\u000b6\u001c{";
        objectArray[31] = "#d9\u0010/8vh/\u0012P6\u001ai*N!4qa+\u000f\"_uj{\u0002;4}k:\u0001P";
        objectArray[32] = "',\u0001MvQ\u007fc\u0006H\u001cmPW|tQ7',\u0001MvQ\u007fc\u0006H";
        objectArray[33] = "\u001e\u0001%yciH\u0000<3\u0000y\u0010\u000b?-W(MYjA1)L\n\"9e.\u001d\u001e";
        objectArray[34] = "\u0018\u001aq~@!A\u001dv>{\"NO(4\u00075Y{$3\u00079EO2O@>\u001dA5-\u0011*\u0019\u001cIs\u0003i\u001a\\r!F:\u001b ";
        objectArray[35] = "mU)Wwh`\u001e,]\ft<\bt\u0000[#fX(lg&2\u001d~\u0007u&2\u0017";
        objectArray[36] = "lpSw\u001a^-{WlzHQxUy\u001c\u001e)k\u0011iz\u001cho\nl\u0002\u000f,\u007fl";
        objectArray[37] = "hg\u00194?Qk>\u0002+Oc\u0012M#\t\u0015;hg\u00194?Qk>\u0002+";
        objectArray[38] = "-!\u001a@7T.xX\u0018\rR\u007feF\u001ca`,!\u001fE\r\u0007iz\\\u0014hT,y\\{<\t/u_\u0003h\u000e~a&";
        objectArray[39] = "^_\u0011K,8HM\u0000\u000f^mVX\t\u001a\t>\u0006\rWvnxTO\u0002\u0013==WO";
        objectArray[40] = "\u001duMlGF\u0016zZ3=S\u0015fPfj\u0004E3\u000f\nW\u0003\b:RwXFDq";
        objectArray[41] = "ql\u001c\"Eg|'\u0019(>{ 1Aui,za\u001f\u0019U).$KrG)..";
        objectArray[42] = "P}?\r\u001c[_8sFzCW?#[\u0016q\u0003\u007fx\u0000z\u0017\u0004~/E\u0002C\u0003/;<";
        objectArray[43] = "&Z\u0004\u001e}\r~\u0015\u0003\u001b\u0017\ff\b_\u001f~\u000f\u001c\nZ\u0016m\u0014,\u0007@E}k";
        objectArray[44] = "C.\u0017\u0017e\nQxDW\u001d\u0004I%JCJS\u0016y\u0016/t\u0014Q.TT\u007f\u001bFq";
        objectArray[45] = "mW$-b&8[2/\u001d\u0081TY2\u007f`p0\u0004%\u007f";
        objectArray[46] = "3\u0019\\\u007f\u0006m0@\u001e'<ka]\u0000#PY5\u0011P|\u0004\u000eg\u001d\u000f<Reu\u001d\u000f6<e0N\u0018*Ww0N\u0012DW2cY\u000e/E2cS`xD?5][*\u0001l4!";
        objectArray[47] = "A$\u0001q\r\u000fJ+\u0016.w\u001aI7\u001c{ M\u0018aB\u0017\u001dJTk\u001ej\u0012\u000f\u0018 ";
        objectArray[48] = "]QK\u00164|]K\u001c\fJcV;F\rs>E[T[ ~";
        objectArray[49] = ":\b\u0014_Tjj\u0000ZQ2\u02e8\u0007\u001c_@T~\u007f\u000f\u001bP2|>\u000b\u0000UJoz\u001bf";
        objectArray[50] = "\u0019\u0012\u0002{\bD\u001aK@#2BKV^'^p\u0018\u0012\u0003q2\u0017]ID/WD\u0018JD@\u0003\u0019\u001bFG8W\u001eJR>";
        Object[] objectArray2 = objectArray;
        objectArray[51] = "U.\u0016As8VwT\u0019I>\u0007jJ\u001d%\fQ/\u0017Fx[\u0005qTB*%SpM\bI";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AntiLevitation.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                AntiLevitation.f[n] = clazz = Class.forName(g[n]);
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
        Field field = AntiLevitation.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AntiLevitation.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AntiLevitation.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = AntiLevitation.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AntiLevitation.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AntiLevitation.o(clazz3, string2, clazz2)) != null) {
                    AntiLevitation.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AntiLevitation.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AntiLevitation.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AntiLevitation.D(1408758214641402L, 0L);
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
        Method method = AntiLevitation.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AntiLevitation.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AntiLevitation.C(l, l2);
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
                clazz3 = AntiLevitation.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AntiLevitation.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AntiLevitation.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AntiLevitation.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AntiLevitation.D(1408758214641402L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AntiLevitation.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AntiLevitation.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AntiLevitation.D(1408758214641402L, 0L);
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
            if (c == 'D' || c == 'h' || c == '\u00dc' || c == 'P') {
                field = AntiLevitation.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'D' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'h' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00dc' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AntiLevitation.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'b' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AntiLevitation.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AntiLevitation" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AntiLevitation.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AntiLevitation.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

