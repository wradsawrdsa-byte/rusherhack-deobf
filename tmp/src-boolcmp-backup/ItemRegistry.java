/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.utils.registry;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.function.BiConsumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1792;
import net.minecraft.class_2248;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class ItemRegistry {
    public static final HashMap<String[], class_1792[]> WILD_CARDS;
    public static final Map<String, class_1792> ITEMS;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

// [decompilation] body replaced: obfuscated control flow
    public static class_1792[] findItems(String var0) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public static class_1792[] getItems(String string) {
        Object object;
        CallSite callSite;
        long l;
        block17: {
            Object object2;
            block16: {
                block14: {
                    block15: {
                        l = a ^ 0x1844F9447283L;
                        callSite = ItemRegistry.b("\u00eb", (long)5630916475340916520L, (long)l);
                        object = string;
                        object = ItemRegistry.b("\u00c8", (Object)object, (long)5629626608382420375L, (long)l);
                        try {
                            object2 = ItemRegistry.b("\u00c8", (Object)object, (Object)ItemRegistry.b("\u00eb", (Object)ItemRegistry.a("k", (int)15048, (long)(0x7DC5094BD32245CL ^ l)), (long)5638021562750201718L, (long)l), (long)5629920340676683032L, (long)l);
                            if (callSite == null) break block14;
                            if (object2 == false) break block15;
                        }
                        catch (class_151 class_1512) {
                            throw (Throwable)ItemRegistry.b("\u00eb", (Object)class_1512, (long)5631047573723280198L, (long)l);
                        }
                        object = ItemRegistry.b("\u00c8", (Object)object, (int)ItemRegistry.b("\u00c8", (Object)ItemRegistry.b("\u00eb", (Object)ItemRegistry.a("k", (int)21836, (long)(0x6AA5FE0D0C9F4BDAL ^ l)), (long)5630095810704904012L, (long)l), (long)5629772563243119227L, (long)l), (long)5631110560134804367L, (long)l);
                    }
                    object2 = ItemRegistry.b("\u00c8", (Object)ItemRegistry.b("Q", (long)5630006786295694272L, (long)l), (Object)object, (long)5631458056673049181L, (long)l);
                }
                try {
                    try {
                        if (callSite == null) break block16;
                        if (object2 == false) break block17;
                    }
                    catch (class_151 class_1513) {
                        throw (Throwable)ItemRegistry.b("\u00eb", (Object)class_1513, (long)5631047573723280198L, (long)l);
                    }
                    object2 = 4 ^ 5;
                }
                catch (class_151 class_1514) {
                    throw (Throwable)ItemRegistry.b("\u00eb", (Object)class_1514, (long)5631047573723280198L, (long)l);
                }
            }
            class_1792[] class_1792Array = new class_1792[object2];
            class_1792Array[3 >> 2] = (class_1792)((Object)ItemRegistry.b("\u00c8", (Object)ItemRegistry.b("Q", (long)5630006786295694272L, (long)l), (Object)object, (long)5631383777066340743L, (long)l));
            return class_1792Array;
        }
        CallSite callSite2 = ItemRegistry.b("\u00c8", (Object)ItemRegistry.b("\u00c8", (Object)ItemRegistry.b("Q", (long)5629939911238184495L, (long)l), (long)5630318494853585459L, (long)l), (long)5630855282103337365L, (long)l);
        block10: while (true) {
            CallSite callSite3 = ItemRegistry.b("\u00c8", (Object)callSite2, (long)5630681309285113399L, (long)l);
            block11: while (callSite3 != false) {
                Map.Entry entry = (Map.Entry)((Object)ItemRegistry.b("\u00c8", (Object)callSite2, (long)5631725011622799171L, (long)l));
                String[] stringArray = (String[])ItemRegistry.b("\u00c8", (Object)entry, (long)5630697373238899947L, (long)l);
                int n = stringArray.length;
                Object object3 = 2 & 5;
                block12: while (true) {
                    int n2;
                    int n3 = n2 = object3;
                    while (true) {
                        block18: {
                            if (n3 >= n) continue block10;
                            String string2 = stringArray[n2];
                            object3 = ItemRegistry.b("\u00c8", (Object)object, (Object)string2, (long)5631508043365137761L, (long)l);
                            if (callSite == null) continue block12;
                            if (callSite == null) continue block11;
                            try {
                                try {
                                    if (callSite == null) continue;
                                    if (object3 == 0) break block18;
                                }
                                catch (class_151 class_1515) {
                                    throw (Throwable)ItemRegistry.b("\u00eb", (Object)class_1515, (long)5631047573723280198L, (long)l);
                                }
                                return (class_1792[])ItemRegistry.b("\u00c8", (Object)entry, (long)5631210265126741141L, (long)l);
                            }
                            catch (class_151 class_1516) {
                                throw (Throwable)ItemRegistry.b("\u00eb", (Object)class_1516, (long)5631047573723280198L, (long)l);
                            }
                        }
                        n3 = ++n2;
                    }
                    break;
                }
            }
            break;
        }
        return new class_1792[0];
    }

    private static /* synthetic */ void lambda$static$0(String[] stringArray, class_2248[] class_2248Array) {
        block4: {
            int n;
            long l = a ^ 0x6FAFB3BEE413L;
            String[] stringArray2 = stringArray;
            ArrayList arrayList = new ArrayList();
            CallSite callSite = ItemRegistry.b("\u00eb", (long)-2831216774355250760L, (long)l);
            int n2 = class_2248Array.length;
            int n3 = n = 2 & 5;
            while (n3 < n2) {
                class_2248 class_22482 = class_2248Array[n];
                try {
                    ++n;
                    ItemRegistry.b("\u00c8", arrayList, (Object)ItemRegistry.b("\u00c8", (Object)class_22482, (long)-2832188631879261757L, (long)l), (long)-2831778101880983361L, (long)l);
                    if (callSite != null) {
                        n3 = n;
                        continue;
                    }
                    break block4;
                }
                catch (class_151 class_1512) {
                    throw (Throwable)ItemRegistry.b("\u00eb", (Object)class_1512, (long)-2831347976320621098L, (long)l);
                }
            }
            ItemRegistry.b("\u00c8", (Object)ItemRegistry.b("Q", (long)-2832228230757353281L, (long)l), (Object)stringArray2, (Object)((class_1792[])ItemRegistry.b("\u00c8", arrayList, (Object)new class_1792[3 & 4], (long)-2833256630894122644L, (long)l)), (long)-2833150857986053002L, (long)l);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static String getID(class_1792 class_17922) {
        long l = a ^ 0x579BF1EA22DFL;
        return ItemRegistry.b("\u00c8", (Object)ItemRegistry.b("\u00c8", (Object)ItemRegistry.b("Q", (long)2197036669765570715L, (long)l), (Object)class_17922, (long)2196071909431312428L, (long)l), (long)2195983655641881143L, (long)l);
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x50B8;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/api/utils/registry/ItemRegistry", exception);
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
            ItemRegistry.c[n2] = ItemRegistry.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ItemRegistry.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/utils/registry/ItemRegistry" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 24;
            case 1 -> 28;
            case 2 -> 17;
            case 3 -> 35;
            case 4 -> 3;
            case 5 -> 20;
            case 6 -> 23;
            case 7 -> 39;
            case 8 -> 36;
            case 9 -> 30;
            case 10 -> 55;
            case 11 -> 33;
            case 12 -> 25;
            case 13 -> 53;
            case 14 -> 9;
            case 15 -> 46;
            case 16 -> 29;
            case 17 -> 56;
            case 18 -> 42;
            case 19 -> 54;
            case 20 -> 15;
            case 21 -> 43;
            case 22 -> 13;
            case 23 -> 19;
            case 24 -> 31;
            case 25 -> 26;
            case 26 -> 40;
            case 27 -> 21;
            case 28 -> 44;
            case 29 -> 47;
            case 30 -> 34;
            case 31 -> 4;
            case 32 -> 38;
            case 33 -> 7;
            case 34 -> 6;
            case 35 -> 61;
            case 36 -> 41;
            case 37 -> 10;
            case 38 -> 5;
            case 39 -> 2;
            case 40 -> 51;
            case 41 -> 52;
            case 42 -> 18;
            case 43 -> 62;
            case 44 -> 16;
            case 45 -> 0;
            case 46 -> 32;
            case 47 -> 49;
            case 48 -> 14;
            case 49 -> 48;
            case 50 -> 1;
            case 51 -> 27;
            case 52 -> 63;
            case 53 -> 12;
            case 54 -> 57;
            case 55 -> 50;
            case 56 -> 58;
            case 57 -> 11;
            case 58 -> 8;
            case 59 -> 22;
            case 60 -> 59;
            case 61 -> 60;
            case 62 -> 45;
            default -> 37;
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
        ItemRegistry.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "@\n\u007fX17^\u0002e\u0017W#Y\u0003Z\\k";
        objectArray[1] = "-MyD{\u001fXmrKjP9cy@n\nM";
        objectArray[2] = "\u001ag%=g'oG.2vh\u000eI%9r2z";
        objectArray[3] = "\u0004\u000fb9bR\u001a\u0007xv\u0004F\u001d\u0006Y9<";
        objectArray[4] = "k/\u0013\u0017\u000b\u0014u'\tXv\u0004u";
        objectArray[5] = "~n\u0017C'\u0016ua\u0006\fF\u0018~j\u0002V";
        objectArray[6] = Boolean.TYPE;
        ItemRegistry.f[6] = "java/lang/Boolean";
        objectArray[7] = "J\u00102\u00070tT\u0018(HS`PU\u0001\bjsY";
        objectArray[8] = "'g\u001f})\u001a9o\u00052J\u000e=";
        objectArray[9] = "ErO\f%-[zUCH7C\u007f\\\u000e\u007f1@}";
        objectArray[10] = "\u001c[u$F\u0013\u0002Sok!\u0012\u0013Hb1\u0007\u0014";
        objectArray[11] = "\rw,A>Z\u0006x=\u000eCB\u0015\u007f4G";
        objectArray[12] = "-I\u0012'-[3A\bhB\\5I\u001d5";
        objectArray[13] = "K&|4\u001c!>\u0006w;\rn_\b|0\t4+";
        objectArray[14] = "\bYtM\u007fk\u0016Qn\u0002\u001dw\u0011L";
        objectArray[15] = Integer.TYPE;
        ItemRegistry.f[15] = "java/lang/Integer";
        objectArray[16] = "q\u0002\u007fjV\u001bz\rn%;\u001fz\u0011Zn\t\u0002~\rjn";
        objectArray[17] = "=_kIR'!Ei\u0015H31F\"\u0004L;7CxIA\";\u0003y\u0013I>!\u0003~\u0002G;!Y~\u001e\u000e\u001b&Ha5E5;^x\u0015Y";
        objectArray[18] = "]^\"<\u000e~]^5`\u0002qG\u00155~\u0002d@dg'R";
        objectArray[19] = "L\u0005\u0016;\u0018sP\u001f\u0014g\u0002g@\u001c_v\u0006oF\u0019\u0005;\u000bvJY\u0004a\u0003jPY\u0003p\roP\u0003\u0003lDDO\u0018\u0012~8cD\u001e\u0002a\u0018\u007f";
        objectArray[20] = "\u0003@\u001bD%\t\u001fZ\u0019\u0018?\u001d\u000fYR\t;\u0015\t\\\bD6\f\u0005\u001c\t\u001e>\u0010\u001f\u001c\u0013\b=\u0019\u000fF\u000fD\u0004\u001f\u001e]\u0010\u00065\u001d\u001e";
        objectArray[21] = "\u0006}\u0014r2\u0001\u001ag\u0016.(\u0015\nd]?,\u001d\fa\u0007r!\u0004\u0000!\u00159!\u0000\u001c}\u0016r#\u001b\u0004b\u00122$Z\b}\u0014r\u0010\u0018\bv\u0016.\u0012\u0011\u000fj\u00019.\u0017\f";
        objectArray[22] = "1\u0006GZ7j1\u0006P\u0006;e+MP\u0018;p,<\u0004Mh1";
        objectArray[23] = "RYO?<aRYXc0nH\u0012X}0{Oc\t(g8";
        objectArray[24] = "X]MkL&X]Z7@)B\u0016Z)@<Eg\u000e|\u0013|";
        objectArray[25] = "t\u001cuCszt\u001cb\u001f\u007funWb\u0001\u007f`i&3_*+";
        objectArray[26] = "\rs\u001dn\u000b \rs\n2\u0007/\u00178\n,\u0007:\u0010IXw_{";
        objectArray[27] = "8o\u0003j(BMO\be9\r,A\u0003n=WX";
        objectArray[28] = "\u007f*^{#t\n\nUt2;k\u0004^\u007f6a\u001f";
        objectArray[29] = "\u0016V1:\tE\b^+uAE\u0012T32H^Ru.\u0018H^\u000fB*>U";
        objectArray[30] = Void.TYPE;
        ItemRegistry.f[30] = "java/lang/Void";
        objectArray[31] = "\u0011\u001d\\Hr\rJ\u001f\u0005(g\fc\u001aDAjkH\u0019\u000eZq\u0006K\u001fUC\u001b\tSPLBv\nU\u000bU(";
        objectArray[32] = "\u0016+?ZP:\u001d#d\\(/\u0015.n_D\u001dAj4\u0002\u0011JC7gGOz\u000774\b(%\u0018,cS\u0016%\u0002*`8";
        objectArray[33] = "SIQd}^\u0003RSo@I\u0003Ts\u007f$[\u0003(\u0016s)Y\t\u0018Rsz\u0016n";
        objectArray[34] = "C+y2MsCbi6?!\u0019=h5^,\u0005\u0018y-?q\u001b2k;\u000f5\u001ba$\\\u0003(N *6Uv\u0000;\u0014";
        objectArray[35] = "9\u001eTchM9WDg\u001a\u001bi\u001296\u007f\u001d{\t\tr\u007fN4n\u0002hs\u000bc^Fh D\u0004";
        objectArray[36] = "\u000eBY\u0019\u0015\u0015\u000e\u000bI\u001dgAUNN\u0006<AO2\u000fN\tLN\n\r\t\u0001G3";
        objectArray[37] = "\b\u000etd[JBMz66BAN|kMnWUru[dQHx\u000f\u0006\u0012YXxjLQW\n\u00153T\u001fC\r\u007fe\nQX3";
        objectArray[38] = "l\u001f\t\u0019pO*\u0011\u001fD\u0017T>\u0006\u001b ,W:\t\u0000\u0010hWiFg";
        objectArray[39] = "Ic\nA7bLcJFSu\u0014%=A8{s<\u001aNl}\u000b:\u0010Yh\u001b\u0017o\r\u0011,vM:\u000f\u0013S";
        objectArray[40] = "$d\u007f\u0002QDt\u007f}\tlSty@\u001d\u001d<\"`j\u000f\u000b\ff`9@l";
        objectArray[41] = "\u0004P\u000fe\u0011\u0002B^\u00198v\u001fRB'1\u0006\u0003;\u0005\u0003l\rAQS]\"\u0016\u007f";
        objectArray[42] = "\u001aHCyo\u0006\u0018\u000fKr\u0012_]\u001cWpnY[q\u0012p|\u0007F\fT~jZ!";
        objectArray[43] = "\u0003+^eg \u0011\u007fQ7\u0005\u001d._s\tN\u000b5Wd^?~\u0015r[':~Uu";
        objectArray[44] = "^\u001eC\fu\u0007\tF\u0016SMR5\u001b\u0015C+\u0004S\rCL#;YNR[r]O\u0018]SM";
        objectArray[45] = "\u0018l\u0011\u0007\u001f\u0003\n8\u001eU}?tlM]\u0016\f\u0011&\u000eSDa";
        objectArray[46] = "|#Z5ks|9\\6\u0000(~?D?l\u001a*y\u0014c:M#~E3m(i=Ka\u0000";
        objectArray[47] = "U9=\r%\u000b\u001fz3_H\u0015\u0018n'\u001a2\u000f\u0003k\\\u000f7\u0012Yh1]y\u0016\u000b\u0004l[)\u0005\ba&\u0018'We";
        objectArray[48] = "\u000fPFQN}\u0000\u0000\u0014J5%\u0002MLLY\u0017_\n\u001c\u001a5!T]]\u0017\u000b2\u000f\t\u0014+";
        objectArray[49] = "~:\b\u000f/\u0006wd\u000bU_\u0013\u00130R_4Rvz\u0011Qf?#=\u000eU2Zi~\u0000\u0007_";
        objectArray[50] = "P7<\u001c\u0019\u001bU7|\u001b}\u000f\fw<\u0004&\u000f\u0016\u000b}L\u0013\u0002\u00173\u007f\u000b\u001b\tj";
        objectArray[51] = "7\u000eo\u0003\u0019O<\u00064\u0005a^%\u001a$\b\u001dX#wa\b\u000f\u0006>\n'\u0006\u0019[Y";
        objectArray[52] = "B\u007f\u0003\u001a\u0015;\u0019}Zz\u00151\u0015\u0002Z\u001f\u0015\"\u001e2\u001e\u001fFmy>\u0003J\u0007c\u0013h]\u0004\u001c]";
        objectArray[53] = "\b\u001d=H\u0018F\bT-Lj\u0007H\u0011P\u001d\u000f\u0016J\n`Y\u000fE\u0005mkC\u0003\u0000R]/CPO5V5O\u0015\u0018\u0005\u00125\u001cZ\u007f";
        objectArray[54] = "\u000eL\u0000/&'CL\u0011}\u00171SXjzr1@SZ>rb\u000f4V#'#\u0001^\u0000}i8?";
        objectArray[55] = "j[eKHK1Y<+HA=ocO!\u00131K>\u0017BBiBi+\u001dOa]9AK\u0011/F\u0007";
        objectArray[56] = "Lj\u0012\u0005+]\u0006)\u001cWFD\u001b\u0013\u0014\u0011+B7>\b\u0003F\bA6\u0018\u0003#B\u00028Jn";
        objectArray[57] = "\u0005\u007f7\u001bDrPw5_)xO\u0003k[U\u0011V>:RC|U8aK) L-d\u0011VmL<6 ";
        objectArray[58] = "Myz<\r(\u0007:tn`)\u0010\"t+\u0000M\u0014;gk\f Fuc9`";
        objectArray[59] = ">\u000f:[KStL4\t&]iT'YGPu21RAJ>^ JB_\u000e\u000e9\u0000]\bdXgNF6";
        objectArray[60] = "\u001b,3=DlQo=o)rWx(*RVJm2V\u00194Jz?3SwD(RjK9P/8<\u0015wK\u0011";
        objectArray[61] = "K\u000fw~\u0002\bN^ekf\\JYpj1\u000e\u0012\r+6f\\R\u0005v~\u0016WZ^p";
        objectArray[62] = "}SN}$S*\u000b\u001b\"\u001c.Jwd\u0017\u001cRfWO>%R/GK";
        objectArray[63] = "\u00056\u0010f7|RnE9\u000f\u001f/\u001b3\u0000D\t4\u0013$W5|\u00146\u001b.0|T1";
        objectArray[64] = "P\u001d\u0000CqQV\u0018\b]\u0017\u0011=W\\F|PX\u001d\u001fH.=\rZ\u0000LzXG\u0019\u000e\u001e\u0017";
        objectArray[65] = "T+PYf9\u0019+A\u000bW:\u0002\u001a@M>7e1C\u0007%,\b2E\\<F\u0007*\nE=+\u0004,Q\\W";
        Object[] objectArray2 = objectArray;
        objectArray[66] = "K$c\u000f\u000b7N$#\bo6\fd\u0019]\n'\u000e\u007f)\u0019\ntA\u0018\"\u0003\u00061\u0016(f\u0003U~q#|\u000f\u0010)Ag|\\_N";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ItemRegistry.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                ItemRegistry.e[n] = clazz = Class.forName(f[n]);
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
        Field field = ItemRegistry.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ItemRegistry.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = ItemRegistry.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = ItemRegistry.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ItemRegistry.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ItemRegistry.a(clazz3, string2, clazz2)) != null) {
                    ItemRegistry.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ItemRegistry.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ItemRegistry.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ItemRegistry.b(367599052791728L, 0L);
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
        Method method = ItemRegistry.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ItemRegistry.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = ItemRegistry.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = ItemRegistry.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ItemRegistry.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ItemRegistry.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        ItemRegistry.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ItemRegistry.b(367599052791728L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ItemRegistry.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ItemRegistry.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ItemRegistry.b(367599052791728L, 0L);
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
            if (c == 'J' || c == 'f' || c == 'Q' || c == 'a') {
                field = ItemRegistry.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'J' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'f' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'Q' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ItemRegistry.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00eb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ItemRegistry.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/utils/registry/ItemRegistry" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ItemRegistry.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ItemRegistry.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
    private static <T> T b(Object... args) {
        return null;
    }
}

