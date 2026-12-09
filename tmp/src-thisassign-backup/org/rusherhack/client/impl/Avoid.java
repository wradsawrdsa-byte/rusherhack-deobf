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
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_1560;
import net.minecraft.class_1657;
import net.minecraft.class_2246;
import net.minecraft.class_2334;
import net.minecraft.class_2338;
import net.minecraft.class_2423;
import net.minecraft.class_243;
import net.minecraft.class_259;
import net.minecraft.class_310;
import net.minecraft.class_4770;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventMove$Mount;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$265;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.events.game.EventCancellableImpl9;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Avoid
extends ToggleableModule {
    private final BooleanSetting decode2;
    private final BooleanSetting H;
    private final EnumSetting<Rusherhack$265> field298;
    public boolean field138;
    private final BooleanSetting field478;
    public static Avoid field367;
    private final BooleanSetting y;
    private final BooleanSetting string36;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long f;
    private static final Object[] g;
    private static final String[] i;

    /*
     * Exception decompiling
     */
    @Subscribe
    private void method58(EventPlayerUpdate var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: CONTINUE without a while class org.benf.cfr.reader.bytecode.analysis.parse.statement.AssignmentSimple
         *     at org.benf.cfr.reader.bytecode.analysis.parse.statement.GotoStatement.getTargetStartBlock(GotoStatement.java:102)
         *     at org.benf.cfr.reader.bytecode.analysis.parse.statement.GotoStatement.getStructuredStatement(GotoStatement.java:116)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.getStructuredStatementPlaceHolder(Op03SimpleStatement.java:550)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:727)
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

// [decompilation] body replaced: obfuscated control flow
    @Subscribe
    private void field332(EventCancellableImpl9 var1_1) {

    }
    private boolean string135(class_1657 object, class_1560 class_15602) {
        double d;
        block17: {
            block18: {
                Object object2;
                String[] stringArray;
                block15: {
                    block16: {
                        long l = a ^ 0x3B788B5B2DDAL;
                        stringArray = FastBreak.field328();
                        Avoid module_7BB173 = object3;
                        Object object3 = object;
                        object = module_7BB173;
                        try {
                            try {
                                object2 = Globals.mc.field_1724;
                                if (stringArray == null) break block15;
                                if (((class_1309)object2).method_6118(class_1304.field_6169).method_7909().equals(class_2246.field_10147.method_8389())) {
                                }
                                break block16;
                            }
                            catch (class_151 class_1512) {
                                throw Avoid.a(class_1512);
                            }
                            return (3 ^ 3) != 0;
                        }
                        catch (class_151 class_1513) {
                            throw Avoid.a(class_1513);
                        }
                    }
                    object2 = object3;
                }
                class_243 class_2432 = ((class_1297)object2).method_5720().method_1029();
                class_243 class_2433 = new class_243(class_15602.method_23317() - ((class_1297)object3).method_23317(), class_15602.method_5829().field_1322 + (double)class_15602.method_5751() - (((class_1297)object3).method_23318() + (double)((class_1297)object3).method_5751()), class_15602.method_23321() - ((class_1297)object3).method_23321());
                double d2 = class_2433.method_1033();
                class_2433 = class_2433.method_1029();
                try {
                    try {
                        try {
                            try {
                                double d3 = class_2432.method_1026(class_2433) - (1.0 - 0.025 / d2);
                                d = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                                if (stringArray == null) break block17;
                                if (d > 0) {
                                }
                                break block18;
                            }
                            catch (class_151 class_1514) {
                                throw Avoid.a(class_1514);
                            }
                            d = (double)((class_1309)object3).method_6057(class_15602);
                            if (stringArray == null) break block17;
                        }
                        catch (class_151 class_1515) {
                            throw Avoid.a(class_1515);
                        }
                        if (d != false) {
                        }
                        break block18;
                    }
                    catch (class_151 class_1516) {
                        throw Avoid.a(class_1516);
                    }
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1517) {
                    throw Avoid.a(class_1517);
                }
            }
            d = 0.0;
        }
        return (boolean)d;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe(priority=-999)
    private void field434(EventMove eventMove) {
        block8: {
            class_310 class_3102;
            block7: {
                long l = a ^ 0x6DEFAE617276L;
                String[] stringArray = FastBreak.field328();
                Avoid module_7BB173 = class_23382;
                try {
                    module_7BB173.field138 = (3 >> 2) != 0;
                    if (!((Boolean)module_7BB173.string36.getValue()).booleanValue()) {
                        return;
                    }
                }
                catch (class_151 class_1512) {
                    throw Avoid.a(class_1512);
                }
                class_2338 class_23382 = class_2338.method_49638(Globals.mc.field_1724.method_73189().method_1019(eventMove.getMotion()));
                try {
                    try {
                        class_3102 = Globals.mc;
                        if (stringArray == null) break block7;
                        if (!class_3102.field_1687.method_8500(class_23382).method_12223()) break block8;
                    }
                    catch (class_151 class_1513) {
                        throw Avoid.a(class_1513);
                    }
                    class_3102 = Globals.mc;
                }
                catch (class_151 class_1514) {
                    throw Avoid.a(class_1514);
                }
            }
            class_3102.field_1724.method_18799(class_243.field_1353);
            eventMove.setMotion(class_243.field_1353);
            module_7BB173.field138 = 5 >> 2;
        }
    }

    public Avoid() {
        super("Avoid", "Avoid dangerous stuff", ModuleCategory.WORLD);
        long l = a ^ 0x5433CEA75441L;
        Avoid module_7BB173 = this;
        long unused0 = 0x619B9ACF3EAD9C8EL ^ l;
        long unused1 = 0x125FE92E35C28AB5L ^ l;
        Avoid module_7BB1732 = this;
        long unused2 = 0x6E4482A9D50C0C7FL ^ l;
        this.H = new BooleanSetting("Fire", (4 ^ 5) != 0);
        Avoid module_7BB1733 = this;
        long unused3 = 0x5A8306401534343BL ^ l;
        module_7BB1732.y = new BooleanSetting("Cactus", (3 & 5) != 0);
        Avoid module_7BB1734 = this;
        long unused4 = 0x3BF42DE22F875BDCL ^ l;
        this.field478 = new BooleanSetting("Web", (4 ^ 5) != 0);
        Avoid module_7BB1735 = this;
        long unused5 = 0x5A58EF7D1DA60DFAL ^ l;
        this.decode2 = new BooleanSetting("Portal", (2 & 5) != 0);
        Avoid module_7BB1736 = this;
        long unused6 = 0x2BA23EE5B230C815L ^ l;
        long unused7 = 0x4524C23BFF312291L ^ l;
        this.field298 = new EnumSetting<Rusherhack$265>("Endermen", "Avoid looking into the eyes of endermen", Rusherhack$265.OFF);
        Avoid module_7BB1737 = this;
        long unused8 = 0x25FB960E6A7B5DA4L ^ l;
        this.string36 = new BooleanSetting("Unloaded", 5 >> 2);
        module_7BB173.field138 = (3 ^ 3) != 0;
        field367 = module_7BB173;
        Setting[] settingArray = new Setting[(int)f];
        settingArray[3 & 4] = this.H;
        settingArray[5 >> 2] = this.y;
        settingArray[2] = this.field478;
        settingArray[3] = this.decode2;
        settingArray[4] = this.field298;
        settingArray[5] = this.string36;
        module_7BB173.registerSettings(settingArray);
    }

    @Subscribe(priority=-900)
    private void field366(EventMove$Mount eventMove$Mount) {
        Object object;
        block8: {
            block9: {
                long l = a ^ 0x77AF64B58E76L;
                String[] stringArray = FastBreak.field328();
                Avoid module_7BB173 = this;
                try {
                    if (!((Boolean)module_7BB173.string36.getValue()).booleanValue()) {
                        return;
                    }
                }
                catch (class_151 class_1512) {
                    throw Avoid.a(class_1512);
                }
                object = this = eventMove$Mount.getEntity();
                try {
                    if (stringArray == null) break block8;
                    if (object != null) break block9;
                }
                catch (class_151 class_1513) {
                    throw Avoid.a(class_1513);
                }
                return;
            }
            object = this;
        }
        class_2338 class_23382 = class_2338.method_49638(((class_1297)object).method_73189().method_1019(eventMove$Mount.getMotion()));
        try {
            if (Globals.mc.field_1687.method_8500(class_23382).method_12223()) {
                ((class_1297)this).method_18799(class_243.field_1353);
                eventMove$Mount.setMotion(class_243.field_1353);
                module_7BB173.field138 = 3 >> 1;
            }
        }
        catch (class_151 class_1514) {
            throw Avoid.a(class_1514);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7DFF;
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
                throw new RuntimeException("org/rusherhack/client/impl/Avoid", exception);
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
            Avoid.c[n2] = Avoid.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Avoid.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Avoid" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 18;
            case 1 -> 39;
            case 2 -> 37;
            case 3 -> 63;
            case 4 -> 9;
            case 5 -> 54;
            case 6 -> 15;
            case 7 -> 23;
            case 8 -> 32;
            case 9 -> 14;
            case 10 -> 42;
            case 11 -> 38;
            case 12 -> 12;
            case 13 -> 22;
            case 14 -> 8;
            case 15 -> 43;
            case 16 -> 21;
            case 17 -> 44;
            case 18 -> 4;
            case 19 -> 51;
            case 20 -> 34;
            case 21 -> 55;
            case 22 -> 3;
            case 23 -> 33;
            case 24 -> 46;
            case 25 -> 52;
            case 26 -> 31;
            case 27 -> 35;
            case 28 -> 0;
            case 29 -> 41;
            case 30 -> 47;
            case 31 -> 11;
            case 32 -> 26;
            case 33 -> 20;
            case 34 -> 40;
            case 35 -> 45;
            case 36 -> 7;
            case 37 -> 5;
            case 38 -> 19;
            case 39 -> 60;
            case 40 -> 57;
            case 41 -> 59;
            case 42 -> 58;
            case 43 -> 27;
            case 44 -> 48;
            case 45 -> 62;
            case 46 -> 28;
            case 47 -> 1;
            case 48 -> 6;
            case 49 -> 49;
            case 50 -> 56;
            case 51 -> 2;
            case 52 -> 16;
            case 53 -> 13;
            case 54 -> 61;
            case 55 -> 17;
            case 56 -> 24;
            case 57 -> 25;
            case 58 -> 29;
            case 59 -> 50;
            case 60 -> 53;
            case 61 -> 30;
            case 62 -> 36;
            default -> 10;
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
        Avoid.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = g;
        g[0] = "^\\7,[\u0016^\\ pW\u0019D\u0017 nW\fCft6\u0000";
        objectArray[1] = "ut9\u0015bXut.InWo?.WnBhN|\b?\u0005";
        objectArray[2] = "&bc{wS&bt'{\\<)t9{I;X&b#\u0003";
        objectArray[3] = "-q\u0001p#E-q\u0016,/J7:\u00162/_0KDh{\u001b";
        objectArray[4] = Double.TYPE;
        Avoid.i[4] = "java/lang/Double";
        objectArray[5] = "<\u000eI\u0014PC<\u000e^H\\L&E^V\\Y!4\u000f\b\t\u001c";
        objectArray[6] = "\u001eP%\u001f\u0018#\u001eP2C\u0014,\u0004\u001b2]\u00149\u0003jc\u0003Ar";
        objectArray[7] = "lgoB\u001bWp}m\u001e\u0001C`~&\u000f\u0005Kf{|B\u0000Osy&\u01fc";
        objectArray[8] = "<a8M\fTIA3B\u001d\u001b4Y E\u0014R\\";
        objectArray[9] = "(8qB(E(8f\u001e$J2sf\u0000$_5\u00027_}";
        objectArray[10] = "_a\u0016\fZrC{\u0014P@fSx_ADnU}\u0005\fAj@\u007f_\u0507";
        objectArray[11] = "l\n-\u000ba\u0005l\n:Wm\nvA:Im\u001fq0h\u0010=";
        objectArray[12] = "\u0010T!7Fb\u0010T6kJm\n\u001f6uJx\rnd,\u001d;";
        objectArray[13] = "7\u0004i\u0000\"X7\u0004~\\.W-O~B.B*>/\u001a|";
        objectArray[14] = "e\u0016s# He\u0016d\u007f,G\u007f]da,Rx,4<}";
        objectArray[15] = Float.TYPE;
        Avoid.i[15] = "java/lang/Float";
        objectArray[16] = "0\u0014\u0014I\\#,\u000e\u0016\u0015F7<\r]\u0004B?:\b\u0007IO&6H4\u000bA4>\n\u0000";
        objectArray[17] = "Q\u001a.\tZ\nQ\u001a9UV\u0005KQ9KV\u0010L k\u0010\u000eQ";
        objectArray[18] = "vBMcENvBZ?IAl\tZ!ITkx\b\u007f\u0011\u0010";
        objectArray[19] = Boolean.TYPE;
        Avoid.i[19] = "java/lang/Boolean";
        objectArray[20] = "isHq^8uiJ-D,ej\u0001<@$co[qM=o/J)I#rr\u0001/@,\u007fd]qi;co[\u000f@,\u007fd]\n\\)guJ";
        objectArray[21] = Void.TYPE;
        Avoid.i[21] = "java/lang/Void";
        objectArray[22] = "\fd(\u001f+)\u0010~*C1=\u0000}aR6.\u00068<T-(\nx(\u001f\n9\u0017b&_>";
        objectArray[23] = "`r[p\u0006Hk}J?gF`vNe";
        objectArray[24] = "3k\u0018oR\u0000-c\u0002 5\u0001<x\u000fz\u0013\u0007";
        objectArray[25] = "\u0015\nC\u001a0\u001a\t\u0010AF*\u000e\u0019\u0013\nW.\u0006\u001f\u0016P\u001a+\u0002\n\u0014\n\u0145";
        objectArray[26] = Integer.TYPE;
        Avoid.i[26] = "java/lang/Integer";
        objectArray[27] = "\u007fm&sMitb7<*qp~1p\u000f`";
        objectArray[28] = "iM\bVjGiM\u001f\nfHs\u0006\u001f\u0014f]twJK?";
        objectArray[29] = "\u001eGf\\~/\u0002]d\u0000d;\u0012^/\u0011c(\u0014\u001br\u0017x.\u0018[f\\I4\u0004XR\u0017x.\u0018[f";
        objectArray[30] = "|]\u007f\u0017m?`G}Kw+pD6Zs#vAl\u0017~:z\u0001mMv&`\u0001JVk+gFwWJ>zCk";
        objectArray[31] = "yh";
        objectArray[32] = "\u0014 ee*\u0017\b:g90\u0003\u00189,(4\u000b\u001e<ve9\u0012\u0012|g==\f\u000f!,;4\u0003\u00027pe\u001d\u0014\u001e<v\u00067\u0014\u001e";
        objectArray[33] = "6\u0004cs\u0011\u001c6\u0004t/\u001d\u0013,Ot1\u001d\u0006+>%nOM";
        objectArray[34] = "`\u001bnC@w`\u001by\u001fLxzPy\u0001Lm}!(U\u001c&";
        objectArray[35] = "fk\u00193\b\u0018fk\u000eo\u0004\u0017| \u000eq\u0004\u0002{Q_.RE";
        objectArray[36] = "Yvsgm}Elq;wiUo:*saSj`g~x_*q?zfBw:9siOafgZ~Sj`\u0004p~S Y&jfB";
        objectArray[37] = "]m\fZ\u0002WAw\u000e\u0006\u0018CQtE\u0017\u001fPW1\u0018\u0011\u0004V[q\fZ2M]s\u000e\u0015\u001eqWk\u001f\u001d\u001eE";
        objectArray[38] = "<\u0004i;\n=7\u000bxtf>9\tz;J";
        objectArray[39] = "$\n\u000eH>k8\u0010\f\u0014$\u007f(\u0013G\u0005 w.\u0016\u001dH%s;\u0014G\u0003:{%\f\u001aH+\u007f&\u001dG\u03da";
        objectArray[40] = "\u001c\u001d\u0007\u0012'T\u001c\u001d\u0010N+[\u0006V\u0010P+N\u0001'A\nr\r";
        objectArray[41] = "Wi%}\u001d3Wi2!\u0011<M\"2?\u0011)JScfI";
        objectArray[42] = "U<|L\u0013%U<k\u0010\u001f*Owk\u000e\u001f?H\u0006:TK";
        objectArray[43] = "\u0005t3\r\f\u007f\u0019n1Q\u0016k\tmz@\u0011x\u000f(7L\u0013g\u000bh0\r\u001br\tc$W\u0017e\u0004uzg\u0017y\u001ag @\u0016O\u0012e1S\nc\u0005h";
        objectArray[44] = "&\u0012\u0006<G}-\u001d\u0017s:e>\u001a\u001e:";
        objectArray[45] = "9\u0012vaL6%\bt=V\"5\u000b?,R*3\u000eea_3?Nw*_7#\u0012taS,2\u0015}*\u0010\u000e9\u0004d#[\u00007\u0014t(Q1/";
        objectArray[46] = "'d 1<\u001a;~\"m&\u000e+}i|\"\u0006-x31/\u001f!8!z/\u001b=d\"1#\u0000,c+z`\"'r2s+";
        objectArray[47] = "\u0016rwnb\u0016?Kkt`J%_{w+[\"L}2v]9Jqrb\u0016\u001e[lhlV*\u0005";
        objectArray[48] = "c5lRX\u0015\u007f/n\u000eB\u0001o,%\u001fE\u0012iih\u0013G\rm)oRK\u0012k2f\u0019D\u0014\"\u0014\u007f\u000eC\u000ek\u0004j\f^\u0015~\"";
        objectArray[49] = "I1\u0002:t\u0000\u0012=\u0000\u000b!\u000f\tl\u0018g\u0013\\M1@\u000b/\u0004\u0011t\re{\u0007\u001f6\u007fg>S\u0016cNl6\u0000J\f";
        objectArray[50] = "G\bXR\u001e\u0007\u001c\u0004ZcK\b\u0007UB\u000fy\\K\n\u0014S.T\u001b_J\u0011\u0015\u0001\u001d\tJc";
        objectArray[51] = "K+N\u001bu\u0002\u0002+AL\u000b\u0003\u0011%UI\\THp\u000b\u0014\u000bQ\n.\nOl\u0004L&X";
        objectArray[52] = "\u001b\u001b\u0013\u000f1;TF\u001e\u0001A<F\u0007\u0015\u0005-\u000e\u0016KOSAgLC\u0018\u000e=dA\tIb";
        objectArray[53] = "M0K`\u000ea\u00193E\"|jK*O\u007f\u0010X\u0019m\u0016(M\u000f\u00176Ew\u000e4B0\u0013w|";
        objectArray[54] = "BjTC\u0006\\\u001c~VI6MAzoXR_A\u0006_CDA\u0011wMTXZ,";
        objectArray[55] = "}j\u0012cK\u0006$hD2{\u0007vx\u001c8\u00175'5BdKb|gL/C\u0018}j\u0001&{\u0004uj@o\u001f]w<\u0011_";
        objectArray[56] = "KN%\u000bbR\u0010B':7]\u000b\u0013?V\u0005\nKCb\nR\\\rB;UcW\u0005\u0011g:";
        objectArray[57] = "X<,\u000f5b\u0011<#XKc\u000227]\u001c4[do\nK1\u00199h[,d_1:";
        objectArray[58] = "\u0010I\u0012qq[\u0003\u001f\u0017p\u0001K\u0018\u0018M\u007fV\u001cGE\u0016\u0013cW@\rRld\u001c@\u001a";
        objectArray[59] = ";[F9_5i_[?e\u02c1\u0004SF0\u0001%~RQ;\t";
        objectArray[60] = "l\u0003\u0010o\u0016,m^\u001fa|/r\u0003\u0015a\u0015#K\r\u0015q\u0011Ey\u001e@o\u0013tr\u0016\u00133|";
        objectArray[61] = "\u0005yuuF^P\u007f#u4\u000bUt{vc\\\u000f$&\u001a\u000f[]#%j\fT\u000fr";
        objectArray[62] = "\u0001\u0005\r+|CNP\\&\u0003_q\u0011W6i\u0014@W\u0014 as\u000fU\u001f.dBI\u0016\t&\u0003";
        objectArray[63] = "\u0006xy lB]t{\u00119MF%c}\u000b\u001f\u0001|4 \\\u0011Z/kcgD\\yk\u0011";
        objectArray[64] = "\u0011M|F|aD\u000bt\u0014\u0016c@Kz\u001azQ\u001d\f*L\u0016lSE'AmjO\fp}";
        objectArray[65] = "D#?]uR\u001cz>\u001f\u0012XL?\u0011\u0004nBF%TRrIN1o\u0007t\u001fNC9\u001fp\u0019\u0010z=S)G!";
        objectArray[66] = "\nYHi%aO\u0001K<L?]C\u0010? \r\u000e\u0007MgL1V[\b*\"eUUJX  \u0001\\\u001fi+(R\u0000p";
        objectArray[67] = "\u001cHPi aGDRXun\\\u0015J4G=\u0019L\u001dX)j\u0019\u0011\u001dg`zG\f-aioDH\u0017(/l\u001bu";
        objectArray[68] = "\u0004:QmL0AbR8%nS \t;I\\\u0004gRe\u001a\u000b\u0005b\u0000f\u001f{\u0006mR7%";
        objectArray[69] = "[U~\u0019l\u000e\tQc\u001fV\u0426dFt\\;\u001e\t\u0001:Y8";
        objectArray[70] = "T\u0018:6!\u0018\u0001\u001el6SF\b\u00040>?t\\@jhS\u0012\u0005\u0012?+hG\u0003D?Y";
        objectArray[71] = "\u0010Ra3\u001a~BV|5 \u0145/AkvMnB\u0006%sN";
        objectArray[72] = "\u001b0B$X\u0017CiCf?\t\u0013,l}C\u0007\u00196)+_\f\u0011\"\u0012~YZ\u0011P";
        objectArray[73] = "QKp0E \u0011I{(>\u03c1+Qdv\u0007q\u0014Ig)E\u001e";
        objectArray[74] = "nrkn\u0015Ho/d`\u007f_~qw`8O\u0017yp<\u001cN&rxo@!nrkn\u0015Ho/d`\u007f";
        objectArray[75] = "[M1^DWE\u00178\u001c8YN[\u001cBDW_VQO^R[U?\u001b]\\\u0019'";
        objectArray[76] = "458\u0007VU0;+\r,^>w6P@lj1l\r\u0017;?qgTC\n4y4\b,";
        objectArray[77] = "BsMW(\u0011\u001e,\u0010\u001aR\u0014XzL\u0001;\u0017\"wJ\u001d9\bN,\u0016\u001a<s";
        objectArray[78] = "\u0004=#jN%V9>lt\u01f6;.)/\u00195Vig*\u001a";
        objectArray[79] = "j#\\}zs8'A{@\u04eaUrA}qgn7\u0019~$\u000ee(A(0l*uL&@b/yD*qi'*\u0018E";
        objectArray[80] = "jpz]o'8tg[U\u0124Uw{T65d|s\u0007j";
        objectArray[81] = "Gv:\u001d\n9\u0002.9Hcg\u0010lbK\u000fUG+9\u0016Z\u0002F.k\u0016YrE!9Gc";
        objectArray[82] = "$g\u00077-dqaQ7_:x{\r?3\b,?Ti_num\u0002*d;s;\u0002Xn?\u007fh\u001fc;9)hm";
        objectArray[83] = "bO.pJ\u000b-\u0012#~:\f?S(zV>o\u0010u$:\u0000)L/pE\u0007m\u00115\u001d";
        objectArray[84] = "\f\u0004[2\u0011<Y\u0002\r2ci\\\tU14>\u0006Y\n]RgW\u000bCf\u0007a\u0001\u000b";
        objectArray[85] = "o]\u0016\u0014Yv=Y\u000b\u0012czPN\u001cQ\u000ef=\tRT\r";
        objectArray[86] = "1oU5|\u0018\"9P4\f\b9>\n;[_giRW0[%b^5kW'";
        objectArray[87] = "\u0019d|[\u0003uMgr\u0019q~\u001f~xD\u001dLK2'\u0012@\u001bCbrL\u0003 \u0016d$Lqv\u000e`\"\u0012HrB9|#";
        objectArray[88] = "P=\u000fO`[H>P\r\u000f\u0001G3S\u0011c3\u0010q\tN3d\u00165UMe\u0003Cs]\u001f\u000f";
        objectArray[89] = "*(\"mD\u000beu/c4\fw4$gX> s\u007f9\u000bi!v-:\u000e\u0019\"y\u007fk4";
        objectArray[90] = "\u0019\u001d\u001c\u0001\u0005>P\rB\u001c5oA\u0019A\tb?\u0019J\u0014e\fh\u0019\u0010\u0015ZExG\r";
        objectArray[91] = " Ew<6\u0000v\u00004$\u000eW\"H1A`C=[p0rT!@M";
        objectArray[92] = "~}qxu`xzusOahd(s#S< w+Oxc~wz4j}}+\u0014";
        objectArray[93] = "\u0000\u0007\ri.q\u0013\u0006Y/Q;}D\rc;pL\u0002Nu3\u0017\u0003\u0000E{6&ECSsQ";
        objectArray[94] = ")\u001a\r\u0018\u0015I:\r\u0015LlR4\u0005\nL\u0010T2h\u001fXVNpYI\u001d\u0015VH";
        objectArray[95] = "d\u0000I\b\u0005\u0015!XJ]lK3\u001a\u0011^\u0000ycYL\u0000lG%\u0005\u0016T\u0013@aX\f9";
        objectArray[96] = "\u0013-\u0003M\"(Or^\u0000X\r=\u0006c\u001d=*C2\u0001Abw\u000e";
        objectArray[97] = "_Pf\u0019\u0015V\\EtW{\u001cLMxR\u0007\u000b[ytU\u0007\u0007GMb)\u000bYB\u0012cN\t\n\\A\u0019D\u0007\u0004\u001b\u0013 @K]E\"";
        objectArray[98] = "_\u0001\fH>7\u0010\\\u0001FN0\u0002\u001d\nB\"\u0002UZQ\u001fwUT_\u0003\u001ft%WPQNN";
        objectArray[99] = "e\u0019\u0015Omg>\u0015\u0017~8h%D\u000f\u0012\n<i\u001bYO]49N\u0007\ffa?\u0018\u0007~0y;\u001eYG45b@h";
        objectArray[100] = "\u0016ox>Nj@*;&v;\u0010i\u0004.\u0006'y~8r\u00154Hu0!I[";
        objectArray[101] = " O~aw\"i\t}>J}tJrb&O&\u0007*4JrgD/91t{\rx\u0005";
        objectArray[102] = "Sd\u0011\u000e\fIT/\u0011\u0019wS\\jH\u0011\u001ba\b&\u0011OM6PdUK\u000eLCsM\u001fw";
        objectArray[103] = "cX\u001eW\u0010A*X\u0011\u0000n@9V\u0005\u00059\u0017`\u0002]Vn\u0012\"]Z\u0003\tGdU\b";
        objectArray[104] = "0\t CW\u0011|\u00177L3\u02d4\fK?\u000b\n\u00036\u00195OMl";
        objectArray[105] = ";1Mqy\u001f8<\u0007 \u0015\rd;\u0011pBZ>lO\u001c.]llOl-R>=";
        objectArray[106] = "\n^,\u0016~]XZ1\u0010D`5M&S)MX\nhV*";
        objectArray[107] = " %D\b\u0006'r!Y\u000e<3\u001fqZPX3d6\\K\u0006Z +_TU!g-D\n<";
        objectArray[108] = "H}$+FFK*c<&FHkL?Y=Ll~1KBK(#+&PYu'g\u001fT\u0015,yV";
        objectArray[109] = "\u001fML\n\u0011[\u0018\u0006L\u001djA\u0010C\u0015\u0015\u0006sM\u0002MJjB\u0013QIB\u000e\u001b\u0011\u0007\u0018r\r\u001a\u0013\u000f\u000f\u001c\t\u0014\u0000\u0005u";
        objectArray[110] = "GR\u0019#I2\u0012TO#;l\u001bN\u0013+W^O\nIr;8\u0016X\u001c>\u0000m\u0010\u000e\u001cL\u00007\u001f\bI<\u00038MYs";
        objectArray[111] = "y\u000e6\u0017>PzYq\u0000^Py\u0018W\u000b\"@tdf\u0011=Ly\u001baU`V\u0014\ts\bd\u001a-\r?Q:+";
        objectArray[112] = "V\u000f6zQ\u000b\u0019R;t!\f\u000b\u00130pM>XRi/!\u0005\u001c^3x\u0010\u000e\u0014\ro\u0017";
        objectArray[113] = "I+L(\u001f,\u001b/Q.%\u03f5v\u007f\\k\u001dk\u000b-Xv\u001b";
        objectArray[114] = "\rH\u001ebp3VD\u001cS%<M\u0015\u0004?\u0017l\u0001ORS~6\t\u0018\u000f/};CIc";
        objectArray[115] = "!\u00146+sKdL5~\u001a\u0015v\u000en}v'!I5#*p Lg  \u0000#C5q\u001a";
        objectArray[116] = "\u0018$C\"!\u0006\r?\u0011&X?!\u00146TX\u001e\f\u007fHa>\u000b\u0017-L";
        objectArray[117] = "fQ)>+z=]+\u000f~u&\f3cL%eWe\u000fp~>\u0014&a$}0VTf`{=\u0001+a$&'l";
        objectArray[118] = "$f\u0012\\U\u001d'|I[1\u0010*euYM\u0016;xHXJ\u007fvyEQCD#\u007f\u0013Q1\u001b \"VW\r\u0019,h\u0011>";
        objectArray[119] = "\"\u000frP\\+gWq\u00055uu\u0015*\u0006YG%VpY5!x\u0003%\u0013\u000et~U%a";
        objectArray[120] = "0A\u00130-P\u007f\u001c\u001e>]Wm]\u0015:1e;\u001aHbd21A\u001f2/\tdGI2]";
        objectArray[121] = ")\u0000{d$\u0003y\u0000h;D\u0006(cxd\u007f\u00013\u001dk2z\u0000";
        objectArray[122] = "Y\u0001.s;R\f\u0007xsI\f\u0005\u001d${%>QY\u007f'IRV\b~&9QYZ/\u001c";
        Object[] objectArray2 = objectArray;
        objectArray[123] = "\u0016U\nb0vVW\u0001zK\u00a0lI\n~t&\u0017[\u0014}(H\u0001I\u000e\"zq\u0005\u0005W|K";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Avoid.C(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                Avoid.g[n] = clazz = Class.forName(i[n]);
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
        Field field = Avoid.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Avoid.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Avoid.C(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = Avoid.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Avoid.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Avoid.o(clazz3, string2, clazz2)) != null) {
                    Avoid.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Avoid.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Avoid.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Avoid.D(1624924838997205L, 0L);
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
        Method method = Avoid.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Avoid.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Avoid.C(l, l2);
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
                clazz3 = Avoid.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Avoid.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Avoid.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Avoid.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Avoid.D(1624924838997205L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Avoid.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Avoid.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Avoid.D(1624924838997205L, 0L);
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
            if (c == '\u00f9' || c == '\u00e8' || c == 'X' || c == 'C') {
                field = Avoid.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f9' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e8' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'X' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Avoid.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'z' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c7' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Avoid.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Avoid" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Avoid.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Avoid.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

