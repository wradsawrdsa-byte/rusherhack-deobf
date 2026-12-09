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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.render.RenderImpl3;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class BlockTweaks
extends ToggleableModule {
    private final BooleanSetting field40;
    private int field540;
    private boolean string99;
    private final List<class_1792> field402;
    public static BlockTweaks field498;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    @Subscribe
    private void string130(EventPacket$Send object) {
        BlockTweaks module_8756DD = object2;
        Object object2 = object;
        object = module_8756DD;
    }

    public BlockTweaks() {
        super("BlockTweaks", RenderImpl3.field201("Tweaks for block related actions"), ModuleCategory.WORLD);
        long l = a ^ 0x25B9C9A2ABD3L;
        long unused0 = 0x209EDEABA17173E5L ^ l;
        long unused1 = 0x41970C04E4456D81L ^ l;
        BlockTweaks module_8756DD = this;
        long unused2 = 0x28B5D23D80382154L ^ l;
        long unused3 = 0x369E825D6CAAF8B4L ^ l;
        this.field40 = new BooleanSetting("BlockTweaks", RenderImpl3.field201("BlockTweaks"), (2 ^ 3) != 0);
        class_1792[] class_1792Array = new class_1792[12];
        class_1792Array[3 >> 2] = class_1802.field_8884;
        class_1792Array[4 ^ 5] = class_1802.field_8301;
        class_1792Array[2] = class_1802.field_8691;
        class_1792Array[3] = class_1802.field_8517;
        class_1792Array[4] = class_1802.field_8758;
        class_1792Array[5] = class_1802.field_8594;
        class_1792Array[6] = class_1802.field_8438;
        class_1792Array[7] = class_1802.field_8199;
        class_1792Array[8] = class_1802.field_8165;
        class_1792Array[BlockTweaks.d("l", (int)Short.MAX_VALUE, (long)(0x25A63DFA4C43F02BL ^ l))] = class_1802.field_8725;
        class_1792Array[10] = class_1802.field_8619;
        class_1792Array[11] = class_1802.field_8857;
        this.field402 = BlockTweaks.e("\u00ee", (Object)class_1792Array, (long)5419404728521384066L, (long)l);
        BlockTweaks module_8756DD2 = this;
        this.string99 = (3 ^ 3) != 0;
        module_8756DD2.field540 = -1;
        field498 = module_8756DD2;
        Setting[] settingArray = new Setting[4 ^ 5];
        settingArray[5 >> 3] = this.field40;
        module_8756DD2.registerSettings(settingArray);
    }

    public boolean field98() {
        boolean bl;
        block15: {
            block16: {
                long l = a ^ 0x1AF3422CCFF3L;
                String[] stringArray = FastBreak.field328();
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        bl = this.isToggled();
                                        if (stringArray == null) break block15;
                                        if (bl) {
                                        }
                                        break block16;
                                    }
                                    catch (class_151 class_1512) {
                                        throw BlockTweaks.a(class_1512);
                                    }
                                    bl = (Boolean)this.field40.getValue();
                                    if (stringArray == null) break block15;
                                }
                                catch (class_151 class_1513) {
                                    throw BlockTweaks.a(class_1513);
                                }
                                if (bl) {
                                }
                                break block16;
                            }
                            catch (class_151 class_1514) {
                                throw BlockTweaks.a(class_1514);
                            }
                            bl = this.string99;
                            if (stringArray == null) break block15;
                        }
                        catch (class_151 class_1515) {
                            throw BlockTweaks.a(class_1515);
                        }
                        if (!bl) {
                        }
                        break block16;
                    }
                    catch (class_151 class_1516) {
                        throw BlockTweaks.a(class_1516);
                    }
                    return (3 >> 1) != 0;
                }
                catch (class_151 class_1517) {
                    throw BlockTweaks.a(class_1517);
                }
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe(stage=Stage.PRE)
    private void S(EventUpdate object) {
        block18: {
            Object object2;
            int n;
            int n2;
            block17: {
                String[] stringArray;
                block16: {
                    long l = a ^ 0x2594149F443EL;
                    stringArray = FastBreak.field328();
                    BlockTweaks module_8756DD = object3;
                    Object object3 = object;
                    object = module_8756DD;
                    try {
                        block15: {
                            try {
                                try {
                                    if (stringArray == null) return;
                                    if (Globals.mc.field_1687 == null) break block15;
                                }
                                catch (class_151 class_1512) {
                                    throw BlockTweaks.a(class_1512);
                                }
                                if (Globals.mc.field_1724 != null) break block16;
                            }
                            catch (class_151 class_1513) {
                                throw BlockTweaks.a(class_1513);
                            }
                        }
                        ((BlockTweaks)object).string99 = 3 >> 2;
                        ((BlockTweaks)object).field540 = -1;
                        return;
                    }
                    catch (class_151 class_1514) {
                        throw BlockTweaks.a(class_1514);
                    }
                }
                try {
                    try {
                        try {
                            n2 = ((BlockTweaks)object).field540;
                            n = InventoryUtils.getSelectedHotbarSlot();
                            if (stringArray == null) break block17;
                            if (n2 == n) return;
                        }
                        catch (class_151 class_1515) {
                            throw BlockTweaks.a(class_1515);
                        }
                        object2 = object;
                        if (stringArray == null) break block18;
                    }
                    catch (class_151 class_1516) {
                        throw BlockTweaks.a(class_1516);
                    }
                    n2 = ((BlockTweaks)object2).field540;
                    n = -1;
                }
                catch (class_151 class_1517) {
                    throw BlockTweaks.a(class_1517);
                }
            }
            try {
                if (n2 != n) {
                    Object object4 = object;
                    ((BlockTweaks)object4).string99 = (3 >> 1) != 0;
                    Globals.mc.field_1761.method_2925();
                    ((BlockTweaks)object4).string99 = (3 & 4) != 0;
                }
            }
            catch (class_151 class_1518) {
                throw BlockTweaks.a(class_1518);
            }
            object2 = object;
        }
        ((BlockTweaks)object2).field540 = InventoryUtils.getSelectedHotbarSlot();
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xFE2;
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
                throw new RuntimeException("org/rusherhack/client/impl/BlockTweaks", exception);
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
            BlockTweaks.c[n2] = BlockTweaks.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BlockTweaks.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/BlockTweaks" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x44E3;
        if (g[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = f[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/BlockTweaks", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            BlockTweaks.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = BlockTweaks.d(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/BlockTweaks" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (k[n3] != null) {
            return n3;
        }
        Object object = j[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 44;
            case 1 -> 13;
            case 2 -> 21;
            case 3 -> 9;
            case 4 -> 53;
            case 5 -> 18;
            case 6 -> 50;
            case 7 -> 51;
            case 8 -> 17;
            case 9 -> 12;
            case 10 -> 11;
            case 11 -> 39;
            case 12 -> 52;
            case 13 -> 38;
            case 14 -> 35;
            case 15 -> 59;
            case 16 -> 10;
            case 17 -> 33;
            case 18 -> 4;
            case 19 -> 45;
            case 20 -> 3;
            case 21 -> 49;
            case 22 -> 47;
            case 23 -> 1;
            case 24 -> 42;
            case 25 -> 41;
            case 26 -> 30;
            case 27 -> 15;
            case 28 -> 16;
            case 29 -> 25;
            case 30 -> 28;
            case 31 -> 55;
            case 32 -> 60;
            case 33 -> 19;
            case 34 -> 43;
            case 35 -> 20;
            case 36 -> 6;
            case 37 -> 37;
            case 38 -> 14;
            case 39 -> 63;
            case 40 -> 2;
            case 41 -> 22;
            case 42 -> 36;
            case 43 -> 0;
            case 44 -> 27;
            case 45 -> 29;
            case 46 -> 56;
            case 47 -> 24;
            case 48 -> 31;
            case 49 -> 57;
            case 50 -> 40;
            case 51 -> 62;
            case 52 -> 5;
            case 53 -> 7;
            case 54 -> 34;
            case 55 -> 23;
            case 56 -> 8;
            case 57 -> 48;
            case 58 -> 58;
            case 59 -> 54;
            case 60 -> 46;
            case 61 -> 32;
            case 62 -> 61;
            default -> 26;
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
        BlockTweaks.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = ")R?\f%P5H=P?D%KvA;L#N,\f>H6Lv\u01b2";
        objectArray[1] = "hfdFEd\u001dFoIT+`^|N]b\b";
        objectArray[2] = "\u001c$5XxX\u0000>7\u0004bL\u0010=|\u0015e_\u0016x!\u0013~Y\u001a85XYH\u0007\";\u0018m";
        objectArray[3] = "k\n\u001d~*p`\u0005\f1K~k\u000e\bk";
        objectArray[4] = "\u0004\u001b\u0015;\u0006\u0015\u000f\u0014\u0004tj\u0016\u0001\u0016\u0006;F";
        objectArray[5] = Boolean.TYPE;
        BlockTweaks.k[5] = "java/lang/Boolean";
        objectArray[6] = "h\"\rKb\"t8\u000f\u0017x6d;D\u0006|>b>\u001eKq'n~\f\u0000q#r\"\u000fK}8c%\u0006\u0000>\u0003h7\r\tu6e<\u000f(\u007f3r<\u000f";
        objectArray[7] = "\u00044H\u000fW.\u0018.JSM:\b-\u0001BI2\u000e([\u000fL6\u001b*\u0001\u03b4";
        objectArray[8] = "\u001bT,]'m\u0007N.\u0001=y\u0017Me\u0010:j\u0011\b8\u0016!l\u001dH,]\u0017w\u001bJ.\u0012;K\u0011R?\u001a;\u007f";
        objectArray[9] = "GU26qtGU%j}{]\u001e%t}nZow--";
        objectArray[10] = "M\u001e]Sw\u001fM\u001eJ\u000f{\u0010WUJ\u0011{\u0005P$\u001aL*";
        objectArray[11] = "KXM,:eKXZp6jQ\u0013Zn6\u007fVb\u000e6a";
        objectArray[12] = "rI9d-MnS;87Y~Pp)3QxU*d>Ht\u0015+>6Tn\u0015\u0017$)]sO18&miR29";
        objectArray[13] = Integer.TYPE;
        BlockTweaks.k[13] = "java/lang/Integer";
        objectArray[14] = "kuX\u001d&kkuOA*dq>O_*qvO\u001a\u0000}";
        objectArray[15] = "\u001cjE\u0000Z\u0015\u001cjR\\V\u001a\u0006!RBV\u000f\u0001P\u0007\u001d\u000f";
        objectArray[16] = Void.TYPE;
        BlockTweaks.k[16] = "java/lang/Void";
        objectArray[17] = "j0\u007f\u0001\u0000?v*}]\u001a+f)6L\u001e#`,l\u0001\u0013:ll_C\u001d(d.k";
        objectArray[18] = "\\\u0017\t~\u0005_\\\u0017\u001e\"\tPF\\\u001e<\tEA-LhX\u0004";
        objectArray[19] = "\u0018\"2t*8\u0018\"%(&7\u0002i%6&\"\u0005\u0018wm~c";
        objectArray[20] = "\u0004mQ@\"Q\beP\u000bk]\boQ\u0001+\u0010\u0004mP\u0002 ]\u0013,p\u00076J\u0014";
        objectArray[21] = "Zl\u0019\u001f\tM/L\u0012\u0010\u0018\u0002NB\u0019\u001b\u001cX:";
        objectArray[22] = "<~N\u0011Ge\"vT^(b$~A<\u0000c\"";
        objectArray[23] = "\n\u0019dZz#\u0016\u0003f\u0006`7\u0006\u0000-\u0017d?\u0000\u0005wZa;\u0015\u0007-\u0006m8\u0001\u000eqZ\u0529";
        objectArray[24] = "\u0007K`[\u0001X\fDq\u0014|@\u001fCx]";
        objectArray[25] = "Su]Z&*Oo_\u0006<>_l\u0014\u001786YiNZ5/U)\\\u00115+Iu_Z90XrV\u0011z\u0012ScO\u00181\u001c]s_\u0013;-E";
        objectArray[26] = "\r5Y7mm\u0011/[kwy\u0001,\u0010zpj\u0007i\\pq|L\u0005Ww{U\u0003)_~zj &M|";
        objectArray[27] = "\u0005+<\u0004\u001ea\u00191>X\u0004u\t2uI\u0000}\u000f7/\u0004\rd\u0003w=O\r`\u001f+>\u0004\u0001{\u000e,7OBY\u0005=.F\t";
        objectArray[28] = "U'XWXz|\u001eDMZ&f\nTN\u00117a\u0019R\u000bL1z\u001f^KXz]\u000eCQV:iP";
        objectArray[29] = "Dot!HI\b908,\u04aayhqxJK\u001f$'<S";
        objectArray[30] = "2]Ika?=XOxQj8QGy\u00064i\u0001\u001c\u0015=niY]%jy#N";
        objectArray[31] = "pW%\u0018Qh%V%E!lpI\u000b\u000e[clr#\u000f]\npNxJS1zM:\u0010!d\u007f]y\f\u0018vvI?t";
        objectArray[32] = "hr.X^\u0013)'-\u001ff\u0006<j\u0014M\u0002\u0014<\u0016pB\u0007Q+f0\u001e\t\u0012Q";
        objectArray[33] = "C.W\u0015P\u0004\u0017=\r\u0010;\u0000\u001d(\u000e\u0007lWC\u007fVk\u0004\u001fExPVI\u0015\u0016#";
        objectArray[34] = "s\u0004<;:\u0000qWk6]\u0193\u001cY3a<\u0012vIo!,\u007f|\u00061=0\u0015lZq-]";
        objectArray[35] = "v\b\u001cX\u0001!\"\u001bF]j%(\u000eEJ=rv]\u0018&[2q\b\\L\u000f\"6\u001e";
        objectArray[36] = "3\u001e\u0011Ng%g\rKK\f!m\u0018H\\[v2E\u00130e/h\u0018CTaq|\n";
        objectArray[37] = "y8W3P9v=Q `ls4Y!72,`\fM\fh\"<C}[\u007fh+";
        objectArray[38] = "\u0015\b?zfvU\u00049z\\{I\u0001=h5wp\u000f=x1\u0011\u0015\u001f:t'+\u0016W%=\\";
        objectArray[39] = "D$ApDWCs\u0013w8\u0004%)N'YEO9\u0012gI(EvL{UBU*\fk8";
        objectArray[40] = "H\u0010_K0:Q\b\u001cL\u000b*D\u000eLVw=S:@Qw1O\u000eV-i+RZVGp4C]-Gh7Q\u000eIJzn\u0014a";
        objectArray[41] = "r\u000e\u0015tX(>XQm<\u048aO\u0005FwEw=VAtX";
        objectArray[42] = "\u0002\u0019iC%U\r\u001coP\u0015\u0000\b\u0015gQB^PI2=y\u0004Y\u001d}\r.\u0013\u0013\n";
        objectArray[43] = "Rez\n\u0019G\u001e3>\u0013}\u00cbob:WA^\u0015=t\u0016\u0011";
        objectArray[44] = "0`\n\u0004bT|6N\u001d\u0006[\rdO\u001dhSf7\bS~23 J\fgY`g\u0004\u001a\u0006";
        objectArray[45] = "9Y%\u0005\u0015=6\\#\u0016%h3U+\u0017r6l\tv{Ilb]1K\u001e{(J";
        objectArray[46] = "\f\u001b\u001au($\u0003\u001e\u001cf\u0018q\u0006\u0017\u0014gO/ZKL\u000btuW\u001f\u000e;#b\u001d\b";
        objectArray[47] = "X&eFtb\u0014p!_\u0010\u0415e'#Ca\u007f_$k\\(";
        objectArray[48] = "F7\u001b\u000b.$I2\u001d\u0018\u001eqL;\u0015\u0019I/\u0016nHuru\u001d3\u000fE%bW$";
        objectArray[49] = "\u000eC\"=eh\u0001F$.U=\u0004O,/\u0002cZ\u0018uC99UG6sn.\u001fP";
        objectArray[50] = "\u0014F\u001e\u001a\u0004B^KG%\u02d3!VB\u0006\u0014VN\u0015J\u0007%";
        objectArray[51] = "-t\u0000\u001e%dmx\u0006\u001e\u001f}\u007f~\u001b\fXm\u0016!\u001f\u0002nx,\"W\u001d'\u0003-t\u0000\u001e%dmx\u0006\u001e\u001f";
        objectArray[52] = "9@\u0002vQ\u0016q@B-!\u0001dB`#E\u0003bBV\"a\tuTR4z\nnB;\u007fM\u000bp\u0007I,J\bm>";
        objectArray[53] = "zH\u0017eX\fuM\u0011vhYpD\u0019w?\u0007!\u0019A\u001b\u0004]!L\u0003+SJk[";
        objectArray[54] = "1D>1Ol>A8\"\u007f9;H0#(gg\u001ckO\u0013=j@*\u007fD* W";
        objectArray[55] = "6\u001fC\tvU9\u001aE\u001aF\u0000<\u0013M\u001b\u0011^aE\u0019w*\u0004m\u001bWG}\u0013'\f";
        objectArray[56] = "\nS~\u0016\r \u0005Vx\u0005=u\u0000_p\u0004j+X\f)hQqQWjX\u0006f\u001b@";
        objectArray[57] = "a\u000eBx;(n\u000bDk\u000b}k\u0002Lj\\#5R\u0018\u0006gy:\nV60np\u001d";
        objectArray[58] = "\u0017\u000b#`\u001a\u0004\u001aH2**#0.\u0018\u001d*\u001c\b\u000bmaR\u0011K\u001a'";
        objectArray[59] = "?VOp_Do[\u0011x?Jxk\u0019&POn[~rFHrLDq\u000eW;7";
        objectArray[60] = "D\u001fe>~<\u0010\u000f\"(\u00033\u0018\u001a=2o\u0001OWgh\u0003<\u0016\u0001%:g1\u0004X`U";
        Object[] objectArray2 = objectArray;
        objectArray[61] = "rftJ|4g\"5Z\u00114s\u001d{J,/sw/Yv*";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = BlockTweaks.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                BlockTweaks.j[n] = clazz = Class.forName(k[n]);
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
        Field field = BlockTweaks.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = BlockTweaks.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = BlockTweaks.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = BlockTweaks.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BlockTweaks.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BlockTweaks.o(clazz3, string2, clazz2)) != null) {
                    BlockTweaks.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BlockTweaks.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BlockTweaks.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BlockTweaks.D(269417685439036L, 0L);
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
        Method method = BlockTweaks.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = BlockTweaks.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = BlockTweaks.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = k[n];
                int n3 = string2.indexOf(8);
                clazz3 = BlockTweaks.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BlockTweaks.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BlockTweaks.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        BlockTweaks.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BlockTweaks.D(269417685439036L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BlockTweaks.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BlockTweaks.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BlockTweaks.D(269417685439036L, 0L);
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
            if (c == '\u00cc' || c == '\u00a5' || c == '\u00c3' || c == 'B') {
                field = BlockTweaks.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cc' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a5' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = BlockTweaks.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ee' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = BlockTweaks.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/BlockTweaks" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(BlockTweaks.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BlockTweaks.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle2() {
        try {
            return MethodHandles.lookup().findStatic(BlockTweaks.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

