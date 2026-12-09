/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1747;
import net.minecraft.class_1755;
import net.minecraft.class_1792;
import net.minecraft.class_2248;
import net.minecraft.class_3611;
import net.minecraft.class_3612;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.client.IMixinMinecraft;
import org.rusherhack.client.api.accessors.world.IMixinBucketItem;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BlockListSetting;
import org.rusherhack.client.impl.RusherhackImpl2;
import org.rusherhack.client.impl.RusherhackImpl26;
import org.rusherhack.client.impl.Rusherhack$131;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$225;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.field479;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class FastPlace
extends ToggleableModule {
    private final EnumSetting<Rusherhack$225> method55;
    private final ListSetting<class_2248> method44;
    private final ListSetting<class_2248> string92;
    private final NumberSetting<Integer> field482;
    public static FastPlace field632;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public class_2248 field316(class_1792 ... class_1792Array) {
        int n;
        long l = a ^ 0x6CE4CB62B381L;
        FastPlace module_8C7096 = object;
        int n2 = class_1792Array.length;
        String[] stringArray = FastBreak.field328();
        int n3 = n = 3 & 4;
        while (n3 < n2) {
            block17: {
                block15: {
                    Object object = class_1792Array[n];
                    try {
                        try {
                            n3 = object instanceof class_1747;
                            if (stringArray == null) break block15;
                            if (n3 != 0) {
                                return ((class_1747)object).method_7711();
                            }
                        }
                        catch (MatchException matchException) {
                            throw FastPlace.a(matchException);
                        }
                    }
                    catch (MatchException matchException) {
                        throw FastPlace.a(matchException);
                    }
                    n3 = object instanceof class_1755;
                }
                try {
                    if (stringArray == null) continue;
                    if (n3 != 0) {
                    }
                    break block17;
                }
                catch (MatchException matchException) {
                    throw FastPlace.a(matchException);
                }
                Object object = object = ((IMixinBucketItem)((Object)((class_1755)object))).getContent();
                try {
                    block18: {
                        try {
                            try {
                                if (stringArray == null) return ((class_3611)object).method_15785().method_15759().method_26204();
                                if (object != class_3612.field_15906) break block18;
                            }
                            catch (MatchException matchException) {
                                throw FastPlace.a(matchException);
                            }
                            if (stringArray != null) break block17;
                        }
                        catch (MatchException matchException) {
                            throw FastPlace.a(matchException);
                        }
                    }
                    object = object;
                    return ((class_3611)object).method_15785().method_15759().method_26204();
                }
                catch (MatchException matchException) {
                    throw FastPlace.a(matchException);
                }
            }
            n3 = ++n;
        }
        return null;
    }

    /*
     * Exception decompiling
     */
    private boolean field236() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [6[TRYBLOCK]], but top level block is 11[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public FastPlace() {
        super(RusherhackImpl26.field571("FastPlace"), "Place blocks faster", ModuleCategory.WORLD);
        block19: {
            Rusherhack$131 c_BA9177;
            Iterator iterator;
            Iterator iterator2;
            String[] stringArray;
            FastPlace module_8C7096;
            long l;
            block17: {
                RusherhackImpl2 c_063B22;
                block18: {
                    boolean bl;
                    RusherhackImpl2 c_063B222;
                    block15: {
                        block16: {
                            l = a ^ 0x16E1BE4365B3L;
                            module_8C7096 = iterator2;
                            long unused0 = 0x24BCD2E3699463B9L ^ l;
                            long unused1 = 0x4D5177F776EAD8ACL ^ l;
                            FastPlace module_8C70962 = module_8C7096;
                            long unused2 = 0x671684EBA5D2C3DCL ^ l;
                            module_8C7096.method55 = new EnumSetting<Rusherhack$225>(RusherhackImpl26.field571("<enc:4155e85d>"), Rusherhack$225.BLACKLIST);
                            FastPlace module_8C70963 = module_8C7096;
                            long unused3 = 0x7F71F56D21A38DF0L ^ l;
                            long unused4 = 0x7BDE2353B5D77FD6L ^ l;
                            module_8C70962.string92 = new BlockListSetting("Whitelist", RusherhackImpl26.field571("<enc:16e2a7be>"), new class_2248[2 & 5]).setVisibility(() -> {
                                long l = a ^ 0x7F342FAB20BDL;
                                return ((Rusherhack$225)((Object)((Object)this.method55.getValue()))).equals((Object)Rusherhack$225.WHITELIST);
                            });
                            FastPlace module_8C70964 = module_8C7096;
                            long unused5 = 0x2B59DC619E1F6FE3L ^ l;
                            long unused6 = 0x727C0D96FD5AFEE0L ^ l;
                            module_8C70964.method44 = new BlockListSetting("Blacklist", RusherhackImpl26.field571("<enc:10e85525>"), new class_2248[2 & 5]).setVisibility(() -> {
                                long l = a ^ 0x3568632920AAL;
                                return ((Rusherhack$225)((Object)((Object)this.method55.getValue()))).equals((Object)Rusherhack$225.BLACKLIST);
                            });
                            FastPlace module_8C70965 = module_8C7096;
                            FastPlace module_8C70966 = module_8C7096;
                            long unused7 = 0x71F47BF43E0901E4L ^ l;
                            long unused8 = 0x35FBD802E65EDAB4L ^ l;
                            module_8C70965.field482 = new NumberSetting<Integer>("Delay", RusherhackImpl26.field571("<enc:6a670dcc>"), 3 ^ 3, 3 ^ 3, 3);
                            field632 = module_8C70965;
                            Setting[] settingArray = new Setting[4];
                            settingArray[3 ^ 3] = module_8C7096.method55;
                            settingArray[5 >> 2] = module_8C7096.string92;
                            settingArray[2] = module_8C7096.method44;
                            settingArray[3] = module_8C7096.field482;
                            FastPlace.d("I", (Object)module_8C70965, (Object)settingArray, (long)-1052345600967426574L, (long)l);
                            long unused9 = 0x1D3FB84C54BD2293L ^ l;
                            long unused10 = 0x716185DF7D4AD90CL ^ l;
                            RusherhackImpl2 c_063B223 = new RusherhackImpl2("fastplace", RusherhackImpl26.field571(" />32+>4#"));
                            long unused11 = 0x304886F8E8AF8E9FL ^ l;
                            long unused12 = 0xA871F60714CA5F5L ^ l;
                            c_063B222 = new RusherhackImpl2("fastplace", RusherhackImpl26.field571("5+6$<+>4#"));
                            stringArray = FastBreak.field328();
                            try {
                                bl = ((File)((Object)FastPlace.d("I", (Object)c_063B223, (long)-1052983324785488767L, (long)l))).exists();
                                if (stringArray == null) break block15;
                                if (!bl) break block16;
                            }
                            catch (MatchException matchException) {
                                throw FastPlace.a(matchException);
                            }
                            RusherhackImpl2 c_063B224 = c_063B223;
                            FastPlace.d("I", (Object)c_063B224, (Object)c_063B224, (long)-1047009073511738974L, (long)l);
                            iterator2 = FastPlace.d("I", (Object)c_063B224, (long)-1053754843135716564L, (long)l).iterator();
                            iterator = iterator2;
                            while (true) {
                                if (!iterator.hasNext()) break;
                                c_BA9177 = (Rusherhack$131)iterator2.next();
                                try {
                                    iterator = iterator2;
                                    module_8C7096.string92.add(c_BA9177.field508());
                                    if (stringArray != null) {
                                        continue;
                                    }
                                    break block17;
                                }
                                catch (MatchException matchException) {
                                    throw FastPlace.a(matchException);
                                }
                            }
                            FastPlace.d("I", (Object)FastPlace.d("I", (Object)FastPlace.d("I", (Object)field479.field381, (long)-1052505709714246220L, (long)l), (long)-1046186603739265245L, (long)l), module_8C7096.string92, (long)-1053032648606453135L, (long)l);
                        }
                        try {
                            c_063B22 = c_063B222;
                            if (stringArray == null) break block18;
                            bl = ((File)((Object)FastPlace.d("I", (Object)c_063B22, (long)-1052983324785488767L, (long)l))).exists();
                        }
                        catch (MatchException matchException) {
                            throw FastPlace.a(matchException);
                        }
                    }
                    try {
                        if (bl) {
                            RusherhackImpl2 c_063B225 = c_063B222;
                            c_063B22 = c_063B225;
                            FastPlace.d("I", (Object)c_063B225, (Object)c_063B225, (long)-1047009073511738974L, (long)l);
                        }
                        break block19;
                    }
                    catch (MatchException matchException) {
                        throw FastPlace.a(matchException);
                    }
                }
                iterator = FastPlace.d("I", (Object)c_063B22, (long)-1053754843135716564L, (long)l).iterator();
            }
            iterator2 = iterator;
            Iterator iterator3 = iterator2;
            while (true) {
                if (!iterator3.hasNext()) break;
                c_BA9177 = (Rusherhack$131)iterator2.next();
                try {
                    if (stringArray != null) {
                        iterator3 = iterator2;
                        module_8C7096.method44.add(c_BA9177.field508());
                        continue;
                    }
                    break block19;
                }
                catch (MatchException matchException) {
                    throw FastPlace.a(matchException);
                }
            }
            FastPlace.d("I", (Object)FastPlace.d("I", (Object)FastPlace.d("I", (Object)field479.field381, (long)-1052505709714246220L, (long)l), (long)-1046186603739265245L, (long)l), module_8C7096.method44, (long)-1053032648606453135L, (long)l);
        }
    }

    @Subscribe(stage=Stage.PRE)
    private void field557(EventUpdate object) {
        block15: {
            IMixinMinecraft iMixinMinecraft;
            block16: {
                int n;
                block14: {
                    Object object2;
                    long l = a ^ 0x25351648096EL;
                    String[] stringArray = FastBreak.field328();
                    FastPlace module_8C7096 = object2;
                    object2 = object;
                    object = module_8C7096;
                    try {
                        if (Globals.mc.field_1724 == null) {
                            return;
                        }
                    }
                    catch (MatchException matchException) {
                        throw FastPlace.a(matchException);
                    }
                    try {
                        try {
                            try {
                                n = ((FastPlace)object).field236();
                                if (stringArray == null) break block14;
                                if (n != 0) {
                                }
                                break block15;
                            }
                            catch (MatchException matchException) {
                                throw FastPlace.a(matchException);
                            }
                            iMixinMinecraft = (IMixinMinecraft)((Object)Globals.mc);
                            if (stringArray != null) {
                            }
                            break block16;
                        }
                        catch (MatchException matchException) {
                            throw FastPlace.a(matchException);
                        }
                        n = iMixinMinecraft.getRightClickDelay();
                    }
                    catch (MatchException matchException) {
                        throw FastPlace.a(matchException);
                    }
                }
                try {
                    if (n > (Integer)((FastPlace)object).field482.getValue()) {
                        iMixinMinecraft = (IMixinMinecraft)((Object)Globals.mc);
                    }
                    break block15;
                }
                catch (MatchException matchException) {
                    throw FastPlace.a(matchException);
                }
            }
            iMixinMinecraft.setRightClickDelay((Integer)((FastPlace)object).field482.getValue());
        }
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static MatchException a(MatchException matchException) {
        return matchException;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x16AB;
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
                throw new RuntimeException("org/rusherhack/client/impl/FastPlace", exception);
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
            FastPlace.c[n2] = FastPlace.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = FastPlace.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/FastPlace" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 8;
            case 1 -> 28;
            case 2 -> 29;
            case 3 -> 39;
            case 4 -> 9;
            case 5 -> 6;
            case 6 -> 21;
            case 7 -> 43;
            case 8 -> 44;
            case 9 -> 7;
            case 10 -> 63;
            case 11 -> 45;
            case 12 -> 12;
            case 13 -> 56;
            case 14 -> 55;
            case 15 -> 47;
            case 16 -> 40;
            case 17 -> 10;
            case 18 -> 62;
            case 19 -> 27;
            case 20 -> 58;
            case 21 -> 38;
            case 22 -> 11;
            case 23 -> 51;
            case 24 -> 0;
            case 25 -> 46;
            case 26 -> 53;
            case 27 -> 18;
            case 28 -> 42;
            case 29 -> 22;
            case 30 -> 5;
            case 31 -> 1;
            case 32 -> 30;
            case 33 -> 2;
            case 34 -> 48;
            case 35 -> 41;
            case 36 -> 33;
            case 37 -> 19;
            case 38 -> 50;
            case 39 -> 35;
            case 40 -> 16;
            case 41 -> 20;
            case 42 -> 61;
            case 43 -> 17;
            case 44 -> 26;
            case 45 -> 37;
            case 46 -> 31;
            case 47 -> 3;
            case 48 -> 49;
            case 49 -> 57;
            case 50 -> 32;
            case 51 -> 52;
            case 52 -> 34;
            case 53 -> 15;
            case 54 -> 60;
            case 55 -> 14;
            case 56 -> 36;
            case 57 -> 23;
            case 58 -> 13;
            case 59 -> 24;
            case 60 -> 25;
            case 61 -> 54;
            case 62 -> 4;
            default -> 59;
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
        FastPlace.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "\u0011\u0013I#LA\r\tK\u007fVU\u001d\n\u0000nR]\u001b\u000fZ#WY\u000e\r\u0000\u03b6";
        objectArray[1] = "Jo|D BVu~\u0018:VFv5\t>^@soD;ZUq5\u0549";
        objectArray[2] = "s\u0006\u0012$%7x\t\u0003kF:m\u0004\f\u0000s8|\u0017\u0010,d5";
        objectArray[3] = "T*w\u001dw__%fR\u0010]J.f\u0019+";
        objectArray[4] = Integer.TYPE;
        FastPlace.g[4] = "java/lang/Integer";
        objectArray[5] = "b\u0011B\r\u0007\b~\u000b@Q\u001d\u001cn\b\u000b@\u0019\u0014h\rQ\r\u001c\u0010}\u000f\u000b\u00d8";
        objectArray[6] = "E\\\rq8)YF\u000f-\"=IED<&5O@\u001eq#1ZBD\u0203";
        objectArray[7] = "W_}kn}KE\u007f7ti[F4&pa]Cnk}xQ\u0003o1udK\u0003S1yemYs)o";
        objectArray[8] = "\u0002H`{}\\\tGq4\u0000D\u001a@x}";
        objectArray[9] = "+\u0018\byHm5\u0010\u00126/l$\u000b\u001fl\tj";
        objectArray[10] = "\u0012 8{\u0012\u001e\u0019/)4s\u0010\u0012$-n";
        objectArray[11] = "7Ns=Ye+TqaCq;W:pGy=R`=\u0474";
        objectArray[12] = "J\b!m\tgV\u0012#1\u0013sF\u0011h \u0017{@\u00142m\u001abLT%,\u0015tL\u001dh\t\b}K9)-\u001d{B\u000f4\"\u000f{J\u0014";
        objectArray[13] = "'i\u007fi\u0018|;s}5\u0002h+p6$\u0005{-5k\"\u0018`)wq=\u000f'\u0001H}5\u0003h$rb&\be-";
        objectArray[14] = Void.TYPE;
        FastPlace.g[14] = "java/lang/Void";
        objectArray[15] = "\u0003j\"\u0011>\u0001\u001fp M$\u0015\u000fsk\\ \u001d\tv1\u0011%\u0019\u001ctk\u03f5";
        objectArray[16] = "Y%8N\u0006wY%/\u0012\nxCn/\f\nmD\u001f~R_&";
        objectArray[17] = "FLQZ\u0018ZXDK\u0015zF_Y";
        objectArray[18] = "+4\fDeC7.\u000e\u0018\u007fW'-E\t{_!(\u001fD~[4*E\u00ab";
        objectArray[19] = "Gm%s\\\u001d[w'/F\tKtl>B\u0001Mq6sO\u0018A1$8O\u001c]m'sC\u0007Lj.8\u0000%G{71K";
        objectArray[20] = "tS\u0015/Nq]j\t5L-G~\u00196\u0007<@m\u001fsZ:[k\u00133Nq|z\u000e)@1H$";
        objectArray[21] = Boolean.TYPE;
        FastPlace.g[21] = "java/lang/Boolean";
        objectArray[22] = "F.2\tceZ40UyqJ7{D~bLr&Bed@22\tT~\\1\u0006Bed@22";
        objectArray[23] = "hG'}\u001e\u001ft]%!\u0004\u000bd^n0\u0003\u0018b\u001b36\u0018\u001en['} \u0003tA\u00136\u0018\u001en['";
        objectArray[24] = "09ut?\u0015,#w(%\u0001< <9\"\u0012:e{49\u0005--s9(\u0013q\u0002@?+\u0005-.|9(\u0001='w";
        objectArray[25] = "\u0005n_ux+\u0019t])b?\tw\u00168f7\u000frLuk.\u00032[4d8\u0003{\u0016\u0018e0\fu_.x?\u001euW5";
        objectArray[26] = "*KT\u0002\u001f\f/\u0004d\n]\u0000";
        objectArray[27] = "`\f\u0001#B#|\u0016\u0003\u007fX7l\u0015Hn\\?j\u0010\u0012#Y;\u007f\u0012H\u019d";
        objectArray[28] = "\u0007VVy|\u000erv]vmA\u000fnNqd\bg";
        objectArray[29] = "\u0015M\u00179\u0014:\tW\u0015e\u000e.\u0019T^t\t=\u001f\u0011\u0003r\u0012;\u0013Q\u00179(:\u0017]\u0015e5*\u000eK\u0019y\u0001";
        objectArray[30] = "\\/4\\x\f@56\u0000b\u0018P6}\u0011f\u0010V3'\\c\u0014C1}\u02f2";
        objectArray[31] = "a%QDT\u001f}?S\u0018N\u000bm<\u0018\tJ\u0003k9BDG\u001agyP\u000fG\u001e{%SDK\u0005j\"Z\u000f\b'a3C\u0006C)o#S\rI\u0018w";
        objectArray[32] = "\" Y \u001fd<(CoWd&\"[(^\u007ff\u0003@.]t)/|4Aa$(J3";
        objectArray[33] = "\u0017R1\n\b\u0019\u000bH3V\u0012\r\u001bKxG\u0015\u001e\u001d\u000e%A\u000e\u0018\u0011N1\n)\t\fT?J\u001d";
        objectArray[34] = "\u0007\u0018H\u0003}~\u0007\u0018__qq\u001dS_Aqd\u001a\"\r\u001a$ ";
        objectArray[35] = "\r\u00185JC\r\u0011\u00027\u0016Y\u0019\u0001\u0001|\u0007]\u0011\u0007\u0004&JP\b\u000bD3\u0007R\u001d\u0011\u0019=\u0016BV\u0015\u0005 \bUV+';\u001cX\u0016 \u001f1\u000fT\f+\u001e7\t";
        objectArray[36] = "\u0014\u0019x;-G\u0014\u0019og!H\u000eRoy!]\t#?#q\u001f";
        objectArray[37] = "%D\u0018dg+%D\u000f8k$?\u000f\u000f&k18~_|;r";
        objectArray[38] = "\u001fu(y8\n\u001fu?%4\u0005\u0005>?;4\u0010\u0002OnamS";
        objectArray[39] = "\u0013j2P\nB\u0013j%\f\u0006M\t!%\u0012\u0006X\u000ePuHV\u0019";
        objectArray[40] = "evS-{uevDqwz\u007f=DowoxL\u00142&";
        objectArray[41] = "\u000e\u0010/\tT+\u000e\u00108UX$\u0014[8KX1\u0013*l\u0013\u000f";
        objectArray[42] = "F-y54 Z7{i.4J40x*<L1j5'%@q\u007fx%0Z,qi5{J3w~(!\u0007\u0016Sr><G\u0012wu#6[>xo";
        objectArray[43] = "r\u0000OM\u001fen\u001aM\u0011\u0005q~\u0019\u0006\u0000\u0001yx\u001c\\M\f`t\\o\u000f\u0002r|\u001e[";
        objectArray[44] = "1\u001b0\u0007d:1\u001b'[h5+P'Eh ,!u\u001e0j";
        objectArray[45] = "3G@:Cl\u0005b@:T0\tmZqT.\tx]\u0000\u0006uQ9\u0015";
        objectArray[46] = "\nI\u0018u\b{\nI\u000f)\u0004t\u0010\u0002\u000f7\u0004a\u0017s]l\\ ";
        objectArray[47] = "G@3c\u0017\u0002\u0013Kl_3{ey\u001f\u001b8dp27-\u0016\u0003B\u000fc&I";
        objectArray[48] = "E9h236\u001127\u000e0rS\"cu]4Gsgb';R%b\u000e0n@6xv:;T\"\u0007";
        objectArray[49] = "g\u001dYYK\u00069\u001cO]1\u001fm[AA]-?\u0018\u0018\u001f1\u0010`X\u001bA\u0001\u0017g\u001e\u0018&";
        objectArray[50] = "e\u001b7IO:6M\"_=1\\\u001a9M\u0001;fDxJ\rXe]$\u0012^b;\u001c#\u001e=";
        objectArray[51] = "Uiqpyo\t~-uE}\u0006ak#\u0002mo?f6<;\fors4\u0003Uiqpyo\t~-uE";
        objectArray[52] = "#BGL\u00118|^D\u0019h\u0261\u0018\u001f]]\u0003$&]]^\u0004A";
        objectArray[53] = "\fSc/\u001e\u001bZ\fl)s]1^;/\u0001\u0014AS0y\tq\f\u000410\u0016\u0001\u0001\u000fg8s";
        objectArray[54] = "\u0016)>Z'w\u0001p\"\u0019E)\u001dk\u0004\n!;\u001d\u0017e\n}&\u001cmj\u001f+#p";
        objectArray[55] = "6 ${6}+c%}X!'gux4\u0013t#*.X95`vyi$'uh\u001f";
        objectArray[56] = "`\"*\u0004fIs\"x\u001e\u001aWtf#\u001cve '|F+2`b2\u0011|Cc~9\u0001\u001a";
        objectArray[57] = "-^0KO<t\u001d,K?8pJ9.\u000espD'\u0016N2!MUG\u0001\u007fc\u001b$\u0015@s\"#";
        objectArray[58] = "R\u000b Q>\u000eKJ:SR\u04ea;\u0010=Eh\u001b\u000b\u0017:\u0003k|";
        objectArray[59] = "\u0005`q9w?V6d/\u0005\u052e<a9.b/^2o;t";
        objectArray[60] = "0\u0004ffN\u0006b\u0012; 5\u001b&\u001b~5I\u001d v:3\u0005\u0011d\u000fk6T\u0003Z";
        objectArray[61] = "Ge'\u0000@\u001f\u0015o8\r\u007f\fOo9\n\u001e\u0001S\tz\nG\u0007Dsu\u001f\u0011\u0002(d \r\u0002\u0018Pnu\u0019\u0016g";
        objectArray[62] = "UIQ`\b\u007f\u0001B\u000e\\\u00018RZX5\u0002B\u0004KF%^!T_\u0003-f";
        objectArray[63] = "9\u001e\u0018c+:=J\u0019gSk(N\bp(\u00065J\u001dq,~?\u001f\teS";
        objectArray[64] = "\u007f476\u0018^,b\" j\u02aaFr*?\u000f\f60;<\u0015<,l8k\r\f+k~hj";
        objectArray[65] = "j+I9|\u000bgiU*B\u03f8Z#\u001d9.\u000ea._%=";
        objectArray[66] = "i8%6wd;2:;Hgk(\u001943}l5#44m\u00061&41,ge.d/\u001ci8%6wd;2:;H";
        objectArray[67] = "\u0018{:W\u000fD\u00199.\u000f>M\u0012x\u000bWX^\u0012b<0FIGe/PS\u001f\u0013d@";
        objectArray[68] = "9V`\u0019\nl,\u00004\u0018ei,A8\u001f\t[x\u0000gHX\f8\u00051\u0007\u0019w+\u0005c\u001de";
        objectArray[69] = "\u0001ndiS\u0004R8q\u007f!\u02708;q`\\\u0019@1$tHf";
        objectArray[70] = "diO,\u000evguD<hbpm^!\u0004P'/\u0004~T\u0007wqA|\u000f7pv\u0007\u007fh";
        objectArray[71] = "\u0015KJ\\6\u000eU\u0019PZL^\u000fOS\n\u001b\tQ\u0018\u000bf0\u000b_FY_-H^@";
        objectArray[72] = "j8\u001b%66o-\u00044\re{*.6bjj\u001d\u00106fiZ;\u0010>|\n,&\f.5i|2I&\r";
        objectArray[73] = "-\u0005\u0018*u\u0018|\u0000I8K\u0007~\u001aTAt\b+\nD;{\u001d}\u000f(";
        objectArray[74] = "\u0017\u001cz\u00170\f\u001a^f\u0004\u000e\u0293'\u001fw\u0018`N^@k\u001b57";
        objectArray[75] = "rM|\\IW.Z YuZ.]E\u000b\u0011F%!!\u0012\rBpBq\u0006HJH";
        objectArray[76] = "\u000bu+T$.X08V\u001c\u04e3gp1Xnp\u0017}:\u000ef\u0015Z*;GyeW!mO\u001c";
        objectArray[77] = "P6Fj4x\u0003f\\=W8Q6Fz+/F\u0002J}+#Z6\\\u0001:-Q9Lk7r_f'hi\u007fBaV:(s\u0003Y";
        objectArray[78] = "LW$P\u0013*\u001dRuB-3\u001bCRV]/rUqUP,\n_$ADS";
        objectArray[79] = "FPp|w*VF}#\u0006#]RusQt\u0001\u000e)!\u00065W\u0007ppf \u0001Sq";
        objectArray[80] = "DK\u0018/nn\u0017\u001d\r9\u001c\u0549}\u001d\u0010,ql\u001f\u001e\u0002wl";
        objectArray[81] = "\tP9\u0001m~[Z&\fRo\nP[];>\u0006P!R.h\u0003<6\u0007<{\u0019D<R(of";
        objectArray[82] = "o\"fp\u0016\u0018r0snpL\u007f!}t\u001c~-l%\"pWc'on\u000bC##x\u0013";
        objectArray[83] = "\u0012r&]\u000fUPr%Zj\u0462.kgP\u0018\u0016N;gNZkCn7K\u0015\u0013I;#_j";
        objectArray[84] = "RJ,\u001e;(\nI&@\\7_KSB852V,H3 \u000eRxI7X";
        objectArray[85] = "\"\u001f\u0002x[G8\r\u0007?k\u0293C\u0001B!\u0012E%\fP$\u0014+";
        objectArray[86] = "M)\u0004}\u0007#\u001e\u007f\u0011ku\u042atr\u0016x\u0018pJm\u001fs\u000e";
        objectArray[87] = "l@\u007f\u0014xX?\u0016j\u0002\n\u03c8U\u0017c\u0011i\u0005-Ei\u000ed";
        objectArray[88] = "9&Kw`yjp^a\u0012\u0453\u0000qWrq$x#]m|";
        objectArray[89] = "pX\u001a(OGuO\u0016u!\u0269\u0014[\u0001-\u001bLh\t\u0017p]7";
        objectArray[90] = "f)5|\u0018x{j4zv$wnd\u007f\u001a\u0016$*8'v<eig~G!w|y\u0018";
        objectArray[91] = "\u007f[:\u001bu7p\\g\u0018I\u0013\\z\u001f3I(`A?C2'g\u001c<";
        objectArray[92] = "_\u00035^\n:B\u0011 @lnO\u0000.Z\u0000\\\u001dMp\u0005lfG\u00123B\u0014l\u0012\u0006'=";
        objectArray[93] = "\u0003=}3\u001c]\u00021'>fZ\u0014Oe*\u001b\u0005\u0005q%x\u0001\u0003";
        objectArray[94] = "o|I\u0001*@jiV\u0010\u0011\u0007~n|\u0012~\u001coYB\u0012z\u001f_\u007fB\u001a`|)b^\n)\u001fyv\u001b\u0002\u0011\u0015-/XK`Gl#\u0019s";
        Object[] objectArray2 = objectArray;
        objectArray[95] = "\u0010H\u0010r_FDCONn;:f2\np ':\u0014<^G\u0015\u0007@7\u0001";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = FastPlace.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                FastPlace.f[n] = clazz = Class.forName(g[n]);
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
        Field field = FastPlace.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = FastPlace.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = FastPlace.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = FastPlace.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = FastPlace.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = FastPlace.o(clazz3, string2, clazz2)) != null) {
                    FastPlace.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = FastPlace.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        FastPlace.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = FastPlace.D(739168632874498L, 0L);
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
        Method method = FastPlace.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = FastPlace.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = FastPlace.C(l, l2);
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
                clazz3 = FastPlace.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = FastPlace.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = FastPlace.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        FastPlace.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = FastPlace.D(739168632874498L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = FastPlace.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        FastPlace.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = FastPlace.D(739168632874498L, 0L);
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
            if (c == 'L' || c == '\u00fa' || c == '\u00ca' || c == 'p') {
                field = FastPlace.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'L' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fa' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ca' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = FastPlace.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'I' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'n' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = FastPlace.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/FastPlace" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(FastPlace.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(FastPlace.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

