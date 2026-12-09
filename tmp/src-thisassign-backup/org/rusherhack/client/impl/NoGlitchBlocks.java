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
import net.minecraft.class_4970;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl25;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.Scaffold;
import org.rusherhack.client.impl.events.game.Game$3;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class NoGlitchBlocks
extends ToggleableModule {
    private final BooleanSetting field602;
    private final BooleanSetting field112;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long f;
    private static final Object[] g;
    private static final String[] i;

    @Subscribe
    private void invoke122(Game$3 c_5D8593) {
        block30: {
            Game$3 c_5D85932;
            block29: {
                int n;
                block27: {
                    String[] stringArray;
                    block28: {
                        NoGlitchBlocks module_7B8EFD;
                        block25: {
                            int n2;
                            block26: {
                                Object object;
                                block23: {
                                    block24: {
                                        long l = a ^ 0x19BB12699F29L;
                                        stringArray = FastBreak.field328();
                                        module_7B8EFD = this;
                                        object = this = c_5D8593.decrypt3();
                                        try {
                                            try {
                                                if (stringArray == null) break block23;
                                                if (((class_4970.class_4971)object).method_26204() != Globals.mc.field_1687.method_8320(c_5D8593.invoke71()).method_26204()) break block24;
                                            }
                                            catch (class_151 class_1512) {
                                                throw NoGlitchBlocks.a(class_1512);
                                            }
                                            return;
                                        }
                                        catch (class_151 class_1513) {
                                            throw NoGlitchBlocks.a(class_1513);
                                        }
                                    }
                                    object = this;
                                }
                                n = n2 = ((class_4970.class_4971)object).method_26215();
                                try {
                                    try {
                                        try {
                                            if (stringArray == null) break block25;
                                            if (n != 0) {
                                            }
                                            break block26;
                                        }
                                        catch (class_151 class_1514) {
                                            throw NoGlitchBlocks.a(class_1514);
                                        }
                                        n = ((Boolean)module_7B8EFD.field602.getValue()).booleanValue() ? 1 : 0;
                                        if (stringArray == null) break block25;
                                    }
                                    catch (class_151 class_1515) {
                                        throw NoGlitchBlocks.a(class_1515);
                                    }
                                    if (n != 0) break block26;
                                }
                                catch (class_151 class_1516) {
                                    throw NoGlitchBlocks.a(class_1516);
                                }
                                return;
                            }
                            n = n2;
                        }
                        try {
                            try {
                                try {
                                    if (stringArray == null) break block27;
                                    if (n == 0) {
                                    }
                                    break block28;
                                }
                                catch (class_151 class_1517) {
                                    throw NoGlitchBlocks.a(class_1517);
                                }
                                n = ((Boolean)module_7B8EFD.field112.getValue()).booleanValue() ? 1 : 0;
                                if (stringArray == null) break block27;
                            }
                            catch (class_151 class_1518) {
                                throw NoGlitchBlocks.a(class_1518);
                            }
                            if (n != 0) break block28;
                        }
                        catch (class_151 class_1519) {
                            throw NoGlitchBlocks.a(class_1519);
                        }
                        return;
                    }
                    try {
                        c_5D85932 = c_5D8593;
                        if (stringArray == null) break block29;
                        n = c_5D85932.field320();
                    }
                    catch (class_151 class_15110) {
                        throw NoGlitchBlocks.a(class_15110);
                    }
                }
                try {
                    if (n == (int)f) {
                        c_5D85932 = c_5D8593;
                    }
                    break block30;
                }
                catch (class_151 class_15111) {
                    throw NoGlitchBlocks.a(class_15111);
                }
            }
            c_5D85932.setCancelled((5 >> 2) != 0);
        }
    }

    public NoGlitchBlocks() {
        super("NoGlitchBlocks", RusherhackImpl25.field83("W'b#b;s&'6k<b;sxt<c0'2o:t!'7k:d>t"), ModuleCategory.WORLD);
        long l = a ^ 0x44ED6075461EL;
        long unused0 = 0x4AB3714D440974FAL ^ l;
        long unused1 = 0x14C5EE31CA8E324AL ^ l;
        NoGlitchBlocks module_7B8EFD = this;
        long unused2 = 0x2E5DE3E249E3C90L ^ l;
        this.field112 = new BooleanSetting("NoGlitchBlocks", (3 & 5) != 0);
        NoGlitchBlocks module_7B8EFD2 = this;
        long unused3 = 0x50676B48D891B644L ^ l;
        this.field602 = new BooleanSetting(RusherhackImpl25.field83("E'b4l"), (4 ^ 5) != 0);
        Setting[] settingArray = new Setting[2];
        settingArray[2 & 5] = this.field112;
        settingArray[3 >> 1] = this.field602;
        this.registerSettings(settingArray);
    }

    @Override
    public boolean isListening() {
        boolean bl;
        block15: {
            block16: {
                long l = a ^ 0x7E48286774EDL;
                String[] stringArray = FastBreak.field328();
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        bl = super.isListening();
                                        if (stringArray == null) break block15;
                                        if (bl) {
                                        }
                                        break block16;
                                    }
                                    catch (class_151 class_1512) {
                                        throw NoGlitchBlocks.a(class_1512);
                                    }
                                    bl = Globals.mc.method_1542();
                                    if (stringArray == null) break block15;
                                }
                                catch (class_151 class_1513) {
                                    throw NoGlitchBlocks.a(class_1513);
                                }
                                if (!bl) {
                                }
                                break block16;
                            }
                            catch (class_151 class_1514) {
                                throw NoGlitchBlocks.a(class_1514);
                            }
                            bl = Scaffold.field537.isToggled();
                            if (stringArray == null) break block15;
                        }
                        catch (class_151 class_1515) {
                            throw NoGlitchBlocks.a(class_1515);
                        }
                        if (!bl) {
                        }
                        break block16;
                    }
                    catch (class_151 class_1516) {
                        throw NoGlitchBlocks.a(class_1516);
                    }
                    return (2 ^ 3) != 0;
                }
                catch (class_151 class_1517) {
                    throw NoGlitchBlocks.a(class_1517);
                }
            }
            bl = false;
        }
        return bl;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6EEE;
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
                throw new RuntimeException("org/rusherhack/client/impl/NoGlitchBlocks", exception);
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
            NoGlitchBlocks.c[n2] = NoGlitchBlocks.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = NoGlitchBlocks.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/NoGlitchBlocks" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = g[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 19;
            case 1 -> 5;
            case 2 -> 52;
            case 3 -> 45;
            case 4 -> 17;
            case 5 -> 0;
            case 6 -> 44;
            case 7 -> 3;
            case 8 -> 32;
            case 9 -> 48;
            case 10 -> 34;
            case 11 -> 30;
            case 12 -> 33;
            case 13 -> 36;
            case 14 -> 11;
            case 15 -> 38;
            case 16 -> 2;
            case 17 -> 6;
            case 18 -> 28;
            case 19 -> 56;
            case 20 -> 63;
            case 21 -> 25;
            case 22 -> 27;
            case 23 -> 57;
            case 24 -> 8;
            case 25 -> 23;
            case 26 -> 53;
            case 27 -> 10;
            case 28 -> 50;
            case 29 -> 9;
            case 30 -> 31;
            case 31 -> 51;
            case 32 -> 20;
            case 33 -> 61;
            case 34 -> 18;
            case 35 -> 47;
            case 36 -> 60;
            case 37 -> 41;
            case 38 -> 21;
            case 39 -> 26;
            case 40 -> 46;
            case 41 -> 40;
            case 42 -> 12;
            case 43 -> 16;
            case 44 -> 54;
            case 45 -> 4;
            case 46 -> 22;
            case 47 -> 29;
            case 48 -> 62;
            case 49 -> 15;
            case 50 -> 39;
            case 51 -> 13;
            case 52 -> 58;
            case 53 -> 1;
            case 54 -> 35;
            case 55 -> 7;
            case 56 -> 14;
            case 57 -> 43;
            case 58 -> 55;
            case 59 -> 59;
            case 60 -> 37;
            case 61 -> 24;
            case 62 -> 42;
            default -> 49;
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
        NoGlitchBlocks.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = g;
        g[0] = "s:\u0001_[_o \u0003\u0003AK\u007f#H\u0012ECy&\u0012_@Gl$H\u01e1";
        objectArray[1] = "~\r\u001a\u0000@\u0011\u000b-\u0011\u000fQ^v5\u0002\bX\u0017\u001e";
        objectArray[2] = ")\b\\?8&5\u0012^c\"2%\u0011\u0015r&:#\u0014O?#>6\u0016\u0015\u04e2";
        objectArray[3] = "M\b'\u001cWAQ\u0012%@MUA\u0011nQI]G\u00144\u001cLYR\u0016n\u043c";
        objectArray[4] = "#\bh=o\u0019#\b\u007fac\u00169C\u007f\u007fc\u0003>2-&3";
        objectArray[5] = "S\"\bJ+>O8\n\u00161*_;A\u00075\"Y>\u001bJ8;U~\t\u00018?I\"\nJ4$X%\u0003\u0001w\u001fS7\b\b<*^<\n)6/I<\n";
        objectArray[6] = Boolean.TYPE;
        NoGlitchBlocks.i[6] = "java/lang/Boolean";
        objectArray[7] = "l\rcy\b-l\rt%\u0004\"vFt;\u00047q7$fU";
        objectArray[8] = "\u0003GPX\u000bt\u001f]R\u0004\u0011`\u000f^\u0019\u0015\u0015h\t[CX\u0018q\u0005\u001bp\u001a\u0016c\rYD";
        objectArray[9] = "SI\u001fU\\SSI\b\tP\\I\u0002\b\u0017PINs]H\t";
        objectArray[10] = "ur:73\u0012ur-k?\u001do9-u?\bhH|*mC";
        objectArray[11] = "\u0005I^\u0019gY\u0005IIEkV\u001f\u0002I[kC\u0018s\u0018\u00012\u0000";
        objectArray[12] = "yO^?}1eU\\cg%uV\u0017r`6s\u0013Jt{0\u007fS^?M+yQ\\pa\u0017sIMxa#";
        objectArray[13] = "CU\u0011|.\u0011_O\u0013 4\u0005OLX10\rII\u0002|5\t\\KX7*\u0001BS\u0005|;\u0005ABX\u0526";
        objectArray[14] = Integer.TYPE;
        NoGlitchBlocks.i[14] = "java/lang/Integer";
        objectArray[15] = "-\u000bn`@O1\u0011l<Z[!\u0012'-]H'Wz+FN+\u0017n`a_6\r` U";
        objectArray[16] = "\u0007\u0016,9G(\f\u0019=v&&\u0007\u00129,";
        objectArray[17] = "T\u001a_5e{T\u001aHiitNQHwiaI \u0019)<*";
        objectArray[18] = "\u0000A\b_\u000e4\u001c[\n\u0003\u0014 \fXA\u0012\u0010(\n]\u001b_\u0015,\u001f_A\u0014\n$\u0001G\u001c_\u001b \u0002VA\u009d";
        objectArray[19] = ">Y4zf%5V%5\n&;T'z&";
        objectArray[20] = "<5@/OY /BsUM0,\tbR^6iBwXB'iSxMI}\u0002QdSX\u0010&IbX@?&EmX";
        objectArray[21] = Void.TYPE;
        NoGlitchBlocks.i[21] = "java/lang/Void";
        objectArray[22] = "M\u0001}R[tQ\u001b\u007f\u000eA`A\u00184\u001fEhG\u001dnRHqK]o\u0015\u0007vK\u001d~\u0013^/u\u001at\u0018Fvt\u001a\u007f\u000ba`L\u0017v\u0019[CC\u0000\u007f";
        objectArray[23] = "@J:\u0014\u001a>KE+[g&XB\"\u0012";
        objectArray[24] = "\u000f\u001c6@1B\u0013\u00064\u001c+V\u0003\u0005\u007f\r/^\u0005\u0000%@\"G\t@7\u000b\"C\u0015\u001c4@.X\u0004\u001b=\u000bmz\u000f\n$\u0002&t\u0001\u001a4\t,E\u0019";
        objectArray[25] = "0:\"V4s,  \n.g<#k\u001b*o:&1V'v6f#\u001d'r*: V+i;=)\u001dhK0,0\u0014#";
        objectArray[26] = "_\u0015\u0018.wuv,\u00044u)l8\u00147>8k+\u0012rc>p-\u001e2wuW<\u0003(y5cb";
        objectArray[27] = "]\u00036M\n=A\u00194\u0011\u0010)Q\u001a\u007f\u0000\u0014!W\u001f%M\u0011%B\u001d\u007f\u011f";
        objectArray[28] = "\u0017\u0017\u0007b3iH\u0016YmRsD\u0010\u0004:>A\u0019W^eR)GP],-zBS\n]mj\u0013\u0015\u0015`.gR\u0015d";
        objectArray[29] = "\u0000V\u0014rV=\u001b\u001bJ\f\u0295B^\u0005DwS{\u001d\u0002G3-";
        objectArray[30] = "`~=\u0012.\u001f;\u007f-\u0003S\u0558Z.4\u0002n\u0006'p(\b\"";
        objectArray[31] = "V\u0003lW\u0006#\r\u0002|F{\u0108lSeGF:\u0011\ryM\n";
        objectArray[32] = "@YO\u0010&L\t\u0004[\u0014B\u0297q\u0004S\u000f+\u0003\u0011^E\n}<";
        objectArray[33] = "w,$\u001bL3\"2xF}es,\u001b\u0016\u0019wsP/\u0006\u0005vwm8\u0004\u0017w\u001e";
        objectArray[34] = "2M\u0010,`Zq@Q,\u0011\u0002`MJ2}07\u000f\u0010m-gf\\[>aYn\u0001V)\u0011";
        objectArray[35] = "7[[ix\u007f*S\twAc2TMd\u0006s[\f\u0000j>}?@[t-\u001d7[[ix\u007f*S\twA";
        objectArray[36] = "\u001d\niBt\rTW}F\u0010\u01c4,Yy\u001bi\f\u0011\u001atZi}";
        objectArray[37] = "UqDW\r'@d\u001b\u00023`;bE\u0002JpJtE\u000e\bLTmI\u0017\u000f=BmEU3";
        objectArray[38] = ",L-5mUoAl5\u001c\r~Lw+p?)\u000e-u!h/\u0000t3|\fc[j \u001c";
        objectArray[39] = "\u0003e\u0016$$\u000f\u0014\"G.I\u034ch$\u0011jpF\u0017w\u0014i'7";
        objectArray[40] = "]ri\u0004F}\u0003ky\u0011x(\u0000`a\u0013/\u007f_=:\u007fF=\u00022d\u0000\u0019<\\=";
        objectArray[41] = "Q-\u0016\u000fFvU%\u0014\u000f|XvO,!|g\tk\nW\rc\u0001i\n";
        objectArray[42] = "\u0019\u001e>[c\u001c\u0004\u0016lEZ\u0014\u0012\u00121V3\u0018+\u001c1F7~IE6D:\u001a\u0005\u001e(WZ";
        objectArray[43] = "\u000b\u001f\tm$>P\u0011\u0002a@\u049e2H\u0007n#:R\u0013\te/";
        objectArray[44] = "\u001e/[?D=E.K.9&$t\u0018!\\1Bp[2\u0005O\u001fwA%G)\u001b4R|9";
        objectArray[45] = "}wP~ozxpBoT{p`[}(lgTWz(`{`A\u00065:mn\u0007}>{fc:k1=rtWih>,\u000f";
        objectArray[46] = ")u;u^?\u007f/,r= n\u0011&yR%x!A*\r\"j-%fV<yM";
        objectArray[47] = "\u0016P\u001a^\u001czHI\nK\"$GS\u0016BN\u0016\u0013\u0012J\u001f\"}\u001aL\tEF1AR\u001a%";
        objectArray[48] = "oUT\u0016|bz\u0005QIBco\u0012x\u0018$so\nW\u001c.\u0018>^P\u000e\"|r\u0005N\u001dBugR\\\n/w>Q\u0002q";
        objectArray[49] = "\u000f\u001c{Ra\u0019\u0017\b:W\u000e\u0140n\nf^wU\u001f\u001cfR5i\u0001\u0005jK2\u0018\u0017\u0005f\t\u000e";
        Object[] objectArray2 = objectArray;
        objectArray[50] = "YyqN\n8\u00008a@s!\fC#\u0001\u001f?Yx}\u0018\u000f*";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = NoGlitchBlocks.C(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                NoGlitchBlocks.g[n] = clazz = Class.forName(i[n]);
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
        Field field = NoGlitchBlocks.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = NoGlitchBlocks.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = NoGlitchBlocks.C(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = NoGlitchBlocks.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = NoGlitchBlocks.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = NoGlitchBlocks.o(clazz3, string2, clazz2)) != null) {
                    NoGlitchBlocks.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = NoGlitchBlocks.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        NoGlitchBlocks.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = NoGlitchBlocks.D(1192531226232810L, 0L);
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
        Method method = NoGlitchBlocks.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = NoGlitchBlocks.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = NoGlitchBlocks.C(l, l2);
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
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = NoGlitchBlocks.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = NoGlitchBlocks.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = NoGlitchBlocks.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        NoGlitchBlocks.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = NoGlitchBlocks.D(1192531226232810L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = NoGlitchBlocks.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        NoGlitchBlocks.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = NoGlitchBlocks.D(1192531226232810L, 0L);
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
            if (c == 'O' || c == '\u00ba' || c == '\u00ed' || c == 'g') {
                field = NoGlitchBlocks.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'O' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ba' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ed' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = NoGlitchBlocks.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'D' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = NoGlitchBlocks.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/NoGlitchBlocks" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(NoGlitchBlocks.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(NoGlitchBlocks.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

