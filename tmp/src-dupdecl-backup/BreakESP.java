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
import java.util.WeakHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_247;
import net.minecraft.class_259;
import net.minecraft.class_265;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.client.IMixinMultiPlayerGameMode;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$310;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.events.game.Game$6;
import org.rusherhack.client.impl.render.RenderImpl3;
import org.rusherhack.client.impl.render.string145;
import org.rusherhack.client.impl.string33;
import org.rusherhack.client.impl.field184;
import org.rusherhack.client.impl.field337;
import org.rusherhack.client.impl.field501;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Version;
import org.rusherhack.local.LocalAccess;

public final class BreakESP
extends ToggleableModule {
    private final BooleanSetting string131;
    private final ColorSetting method28;
    private float field439;
    private final EnumSetting<Rusherhack$310> field256;
    private final BooleanSetting invoke82;
    private final BooleanSetting f;
    private final BooleanSetting field352;
    private final BooleanSetting field61;
    private final WeakHashMap<class_2338, Float> field510;
    private final NumberSetting<Float> field633;
    private final ColorSetting invoke54;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map j;
    private static final Object[] k;
    private static final String[] l;

    @Subscribe
    private void field52(EventUpdate object) {
        long l = a ^ 0x6B1E2DA29293L;
        BreakESP module_8E1CE6 = object2;
        Object object2 = object;
        object = module_8E1CE6;
        ((BreakESP)object).field510.entrySet().removeIf(entry -> {
            long l = a ^ 0x783F4D86BA64L;
            return Globals.mc.field_1687.method_22347((class_2338)entry.getKey());
        });
    }

    public static void field310(class_2338 class_23382, int n, int n2, double d, boolean bl, boolean n3, boolean bl2, Rusherhack$310 enum_F4E89D, IRenderer3D iRenderer3D) {
        block37: {
            int n4;
            CallSite callSite;
            class_2338 class_23383;
            int n5;
            long l;
            block36: {
                int n6;
                int n7;
                boolean bl3;
                double d8;
                double d9;
                double d10;
                class_265 class_2652;
                IRenderer3D iRenderer3D2;
                String string;
                block35: {
                    block33: {
                        block34: {
                            field501 field502;
                            Rusherhack$310 enum_F4E89D2;
                            block30: {
                                block31: {
                                    block32: {
                                        int n8;
                                        block28: {
                                            block29: {
                                                l = a ^ 0x71A63084DDAAL;
                                                string = field337.field608();
                                                n5 = n;
                                                class_23383 = class_23382;
                                                try {
                                                    try {
                                                        n8 = ((ToggleableModule)((Object)string33.field213)).isToggled();
                                                        if (string == null) break block28;
                                                        if (n8 != 0) {
                                                        }
                                                        break block29;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw BreakESP.e("I", (Object)class_1512, (long)2613296620089074393L, (long)l);
                                                    }
                                                    if (string33.field213.invoke48.getValue() == field184.NORMAL) {
                                                    }
                                                    break block29;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw BreakESP.e("I", (Object)class_1513, (long)2613296620089074393L, (long)l);
                                                }
                                                d = Math.min(1.0, d / (double)(1.0f - ((Float)string33.field213.method54.getValue()).floatValue()));
                                            }
                                            n8 = ColorUtils.interpolateColor(n5, n2, d);
                                        }
                                        n5 = n8;
                                        callSite = BreakESP.e("\u00f0", (Object)BreakESP.e("\u00f0", (Object)BreakESP.e("n", (Object)Globals.mc, (long)2614882416436812387L, (long)l), (Object)class_23383, (long)2613238482779438829L, (long)l), (Object)BreakESP.e("n", (Object)Globals.mc, (long)2614882416436812387L, (long)l), (Object)class_23383, (long)2627860986398971315L, (long)l);
                                        try {
                                            try {
                                                try {
                                                    enum_F4E89D2 = enum_F4E89D;
                                                    field502 = field501.STATIC;
                                                    if (string == null) break block30;
                                                    if (enum_F4E89D2 == field502) {
                                                    }
                                                    break block31;
                                                }
                                                catch (class_151 class_1514) {
                                                    throw BreakESP.e("I", (Object)class_1514, (long)2613296620089074393L, (long)l);
                                                }
                                                if (!((class_265)((Object)callSite)).method_1110()) {
                                                }
                                                break block32;
                                            }
                                            catch (class_151 class_1515) {
                                                throw BreakESP.e("I", (Object)class_1515, (long)2613296620089074393L, (long)l);
                                            }
                                            iRenderer3D.drawShape((class_265)((Object)callSite), class_23383.method_10263(), class_23383.method_10264(), class_23383.method_10260(), bl, n3 != 0, (int)((class_265)n5));
                                            return;
                                        }
                                        catch (class_151 class_1516) {
                                            throw BreakESP.e("I", (Object)class_1516, (long)2613296620089074393L, (long)l);
                                        }
                                    }
                                    iRenderer3D.drawBox(class_23383, bl, n3 != 0, (int)((class_2338)n5));
                                    return;
                                }
                                enum_F4E89D2 = enum_F4E89D;
                                field502 = field501.OUT;
                            }
                            if (enum_F4E89D2 == field502) {
                                d = 1.0 - d;
                            }
                            class_265[] class_265Array = new class_265[1];
                            class_265Array[3 >> 2] = class_259.method_1073();
                            class_265[] class_265Array2 = class_265Array;
                            try {
                                try {
                                    try {
                                        try {
                                            ((class_265)((Object)callSite)).method_1089((d2, d3, d4, d5, d6, d7) -> {
                                                class_265 class_2652;
                                                block9: {
                                                    double d8;
                                                    double d9;
                                                    double d10;
                                                    block7: {
                                                        block8: {
                                                            long l = a ^ 0x79DC3C1A0701L;
                                                            class_265[] class_265Array2 = enum_F4E89D;
                                                            enum_F4E89D = class_265Array2;
                                                            class_265Array2 = class_265Array2;
                                                            double d11 = d2;
                                                            double d12 = d3;
                                                            double d13 = d4;
                                                            String string = Search.field608();
                                                            d2 = d5 - d2;
                                                            d3 = d6 - d3;
                                                            d4 = d7 - d4;
                                                            d5 = d * d2;
                                                            d6 = d * d3;
                                                            double d14 = d * d4;
                                                            if (string != null) {
                                                                d7 = d14;
                                                                if (class_265Array2 != Rusherhack$310.IN_OUT) {
                                                                    d5 /= 2.0;
                                                                    d6 /= 2.0;
                                                                    d7 /= 2.0;
                                                                }
                                                                d14 = d11 + d5;
                                                            }
                                                            d10 = d14;
                                                            d2 = d11 + d2 - d5;
                                                            d5 = d12 + d6;
                                                            d3 = d12 + d3 - d6;
                                                            d6 = d13 + d7;
                                                            d4 = d13 + d4 - d7;
                                                            try {
                                                                try {
                                                                    d9 = d2;
                                                                    d8 = d10;
                                                                    if (string == null) break block7;
                                                                    if (d9 >= d8) {
                                                                    }
                                                                    break block8;
                                                                }
                                                                catch (class_151 class_1512) {
                                                                    throw BreakESP.a(class_1512);
                                                                }
                                                                class_2652 = class_259.method_1081(d10, d5, d6, d2, d3, d4);
                                                                break block9;
                                                            }
                                                            catch (class_151 class_1513) {
                                                                throw BreakESP.a(class_1513);
                                                            }
                                                        }
                                                        d9 = d2;
                                                        d8 = d3;
                                                    }
                                                    class_2652 = class_259.method_1081(d9, d8, d4, d10, d5, d6);
                                                }
                                                class_265Array2 = class_2652;
                                                class_265Array[3 & 4] = class_259.method_1082(enum_F4E89D[3 & 4], (class_265)class_265Array2, (class_247)((Object)((class_265)((Object)class_247.field_1366))));
                                            });
                                            iRenderer3D2 = iRenderer3D;
                                            class_2652 = class_265Array2[2 & 5];
                                            double d8 = class_23383.method_10263();
                                            d8 = class_23383.method_10264();
                                            d8 = class_23383.method_10260();
                                            bl3 = bl;
                                            n7 = n3;
                                            if (string == null) break block33;
                                            if (n7 == 0) break block34;
                                        }
                                        catch (class_151 class_1517) {
                                            throw BreakESP.e("I", (Object)class_1517, (long)2613296620089074393L, (long)l);
                                        }
                                        n7 = bl2 ? 1 : 0;
                                        if (string == null) break block33;
                                    }
                                    catch (class_151 class_1518) {
                                        throw BreakESP.e("I", (Object)class_1518, (long)2613296620089074393L, (long)l);
                                    }
                                    if (n7 != 0) break block34;
                                }
                                catch (class_151 class_1519) {
                                    throw BreakESP.e("I", (Object)class_1519, (long)2613296620089074393L, (long)l);
                                }
                                int n6 = 5 >> 2;
                                n6 = n5;
                                break block35;
                            }
                            catch (class_151 class_15110) {
                                throw BreakESP.e("I", (Object)class_15110, (long)2613296620089074393L, (long)l);
                            }
                        }
                        n7 = 0;
                    }
                    n6 = n5;
                }
                try {
                    iRenderer3D2.drawShape(class_2652, d10, d9, d8, bl3, n7 != 0, (int)((class_265)n6));
                    n4 = n3;
                    if (string == null) break block36;
                    if (n4 == 0) break block37;
                }
                catch (class_151 class_15111) {
                    throw BreakESP.e("I", (Object)class_15111, (long)2613296620089074393L, (long)l);
                }
                n4 = bl2 ? 1 : 0;
            }
            try {
                if (n4 != 0) {
                    iRenderer3D.drawShape((class_265)((Object)callSite), class_23383.method_10263(), class_23383.method_10264(), class_23383.method_10260(), (3 ^ 3) != 0, (3 >> 1) != 0, (int)((class_265)n5));
                }
            }
            catch (class_151 class_15112) {
                throw BreakESP.e("I", (Object)class_15112, (long)2613296620089074393L, (long)l);
            }
        }
    }

    /*
     * Exception decompiling
     */
    @Subscribe(priority=-401)
    public void field453(EventRender3D var1_3) {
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

    @Override
    public String getMetadata() {
        long l = a ^ 0x60C7A56FD999L;
        return this.field256.getDisplayValue();
    }

    public BreakESP() {
        super("BreakESP", "Highlights blocks that are being broken", ModuleCategory.RENDER);
        long l = a ^ 0x3DC468449B46L;
        long unused0 = 0x4A597AD3798BDCEDL ^ l;
        long unused1 = 0x7C9739BD9797718BL ^ l;
        BreakESP module_8E1CE6 = this;
        long unused2 = 0x50B22E1F05BF3C45L ^ l;
        this.invoke82 = new BooleanSetting(Version.$("IgnoreSelf"), 5 >> 2);
        BreakESP module_8E1CE62 = this;
        long unused3 = 0x301E834E64DE90DFL ^ l;
        module_8E1CE6.field256 = new EnumSetting<field501>("BreakESP", field501.IN);
        BreakESP module_8E1CE63 = this;
        long unused4 = 0x3C4834FFBD85804AL ^ l;
        this.invoke54 = new ColorSetting(Version.$("StartColor"), ColorUtils.transparency(Color.CYAN, (int)((Color)((Object)50))));
        BreakESP module_8E1CE64 = this;
        long unused5 = 0xB1EBDD21714CA9FL ^ l;
        this.method28 = new ColorSetting("Highlights blocks that are being broken", ColorUtils.transparency(Color.CYAN, (int)((Color)((Object)50))));
        BreakESP module_8E1CE65 = this;
        long unused6 = 0x5EB4C32766321CA5L ^ l;
        long unused7 = 0x366F140E1346DD6EL ^ l;
        this.f = new BooleanSetting(Version.$("Fill"), string145.field201("<enc:4e7fbd6c>"), 5 >> 2);
        BreakESP module_8E1CE66 = this;
        long unused8 = 0x5F301007F945CDCDL ^ l;
        long unused9 = 0x63D70067068CF9D9L ^ l;
        this.field61 = new BooleanSetting(Version.$("Outline"), string145.field201("z-A4\\6PxA0PxW7M"), 3 >> 1);
        BreakESP module_8E1CE67 = this;
        long unused10 = 0x4F2A0FC8C50CBA78L ^ l;
        long unused11 = 0x135E539695818F0AL ^ l;
        this.field633 = new NumberSetting<Float>(Version.$("Width"), string145.field201("<enc:65653da2>"), Float.valueOf(2.0f), Float.valueOf(0.1f), Float.valueOf(3.0f));
        BreakESP module_8E1CE68 = this;
        long unused12 = 0x961C55439E28C1EL ^ l;
        this.string131 = new BooleanSetting(Version.$("Static"), (3 & 4) != 0).setVisibility(() -> {
            long l = a ^ 0x51D410787657L;
            try {
                if (this.field256.getValue() != Rusherhack$310.STATIC) {
                    return (2 ^ 3) != 0;
                }
            }
            catch (class_151 class_1512) {
                throw BreakESP.a(class_1512);
            }
            return false;
        });
        BreakESP module_8E1CE69 = this;
        long unused13 = 0x3DBA74EDE7EF8335L ^ l;
        long unused14 = 0x69F44510CBCC9779L ^ l;
        module_8E1CE69.field352 = new BooleanSetting(string145.field201("<enc:5985102f>"), Version.$("Hide hidden sides"), 3 >> 2);
        module_8E1CE69.field510 = new WeakHashMap();
        Setting[] settingArray = new Setting[2];
        settingArray[3 ^ 3] = BreakESP.e("n", (Object)this, (long)7111173295172860475L, (long)l);
        settingArray[3 & 5] = BreakESP.e("n", (Object)this, (long)7103553759163821328L, (long)l);
        BreakESP.e("n", (Object)this, (long)7106727186190656353L, (long)l).addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[7];
        settingArray2[5 >> 3] = BreakESP.e("n", (Object)this, (long)7110983791795787333L, (long)l);
        settingArray2[5 >> 2] = BreakESP.e("n", (Object)this, (long)7107308181428424982L, (long)l);
        settingArray2[2] = BreakESP.e("n", (Object)this, (long)7110138755567912448L, (long)l);
        settingArray2[3] = BreakESP.e("n", (Object)this, (long)7107741536932949864L, (long)l);
        settingArray2[4] = BreakESP.e("n", (Object)this, (long)7107857839922608730L, (long)l);
        settingArray2[5] = BreakESP.e("n", (Object)this, (long)7106727186190656353L, (long)l);
        settingArray2[6] = BreakESP.e("n", (Object)this, (long)7103958371622006322L, (long)l);
        this.registerSettings(settingArray2);
    }

    @Subscribe(stage=Stage.PRE)
    private void string73(Game$6 object) {
        long l = a ^ 0x2E56FAAFB904L;
        BreakESP module_8E1CE6 = object2;
        Object object2 = object;
        object = module_8E1CE6;
        ((BreakESP)object).field439 = ((IMixinMultiPlayerGameMode)((Object)Globals.mc.field_1761)).getDestroyProgress();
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x94E;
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
                throw new RuntimeException("org/rusherhack/client/impl/BreakESP", exception);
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
            BreakESP.c[n2] = BreakESP.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BreakESP.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/BreakESP" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5FB4;
        if (i[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = g[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])j.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/BreakESP", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            BreakESP.i[n2] = n3;
        }
        return i[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = BreakESP.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/BreakESP" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (BreakESP.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 25;
            case 1 -> 18;
            case 2 -> 51;
            case 3 -> 39;
            case 4 -> 12;
            case 5 -> 49;
            case 6 -> 23;
            case 7 -> 2;
            case 8 -> 13;
            case 9 -> 59;
            case 10 -> 28;
            case 11 -> 29;
            case 12 -> 9;
            case 13 -> 61;
            case 14 -> 53;
            case 15 -> 45;
            case 16 -> 15;
            case 17 -> 21;
            case 18 -> 17;
            case 19 -> 0;
            case 20 -> 60;
            case 21 -> 34;
            case 22 -> 48;
            case 23 -> 27;
            case 24 -> 5;
            case 25 -> 38;
            case 26 -> 46;
            case 27 -> 36;
            case 28 -> 7;
            case 29 -> 3;
            case 30 -> 35;
            case 31 -> 32;
            case 32 -> 56;
            case 33 -> 57;
            case 34 -> 4;
            case 35 -> 8;
            case 36 -> 11;
            case 37 -> 14;
            case 38 -> 44;
            case 39 -> 42;
            case 40 -> 55;
            case 41 -> 20;
            case 42 -> 31;
            case 43 -> 54;
            case 44 -> 30;
            case 45 -> 50;
            case 46 -> 63;
            case 47 -> 62;
            case 48 -> 16;
            case 49 -> 1;
            case 50 -> 41;
            case 51 -> 58;
            case 52 -> 52;
            case 53 -> 6;
            case 54 -> 26;
            case 55 -> 10;
            case 56 -> 19;
            case 57 -> 33;
            case 58 -> 22;
            case 59 -> 47;
            case 60 -> 37;
            case 61 -> 43;
            case 62 -> 40;
            default -> 24;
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
        BreakESP.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] = "ju62:)vo4n =fl\u007f\u007f$5`i%2!1uk\u007f\u013a";
        objectArray[1] = Float.TYPE;
        BreakESP.l[1] = "java/lang/Float";
        objectArray[2] = "\b+*b``\u00141(>zt\u00042c/~|\u000279bse\u000ew,/qp\u0014*\">a;\u00045$)|aI\u0010\u0000%j|\t\u00148 f|75,5wg 8 )_z\u0003<";
        objectArray[3] = "%g,9+7%g;e'8?,;{'-8]k&v";
        objectArray[4] = "Dn,O,YDn;\u0013 V^%;\r CYTnRw";
        objectArray[5] = "N.M\u0012\u001f}R4ON\u0005iB7\u0004_\u0001aD2^\u0012\fxHrmP\u0002j@0Y";
        objectArray[6] = " #/B\u0019| #8\u001e\u0015s:h8\u0000\u0015f=\u0019jYE";
        objectArray[7] = "~Yz7)8bCxk3,r@3z4?t\u0005n|/9xEz7\u001e#dFN|/9xEz";
        objectArray[8] = "2\u001b5yH@.\u00017%RT>\u0002|4UG8G!2NA4\u00075yiP)\u001d;9]";
        objectArray[9] = "aR\u0011\u0014(|j]\u0000[IraV\u0004\u0001";
        objectArray[10] = "\u001f4i$\n\u0004\u0003.kx\u0010\u0010\u0013- i\u0014\u0018\u0015(z$\u0011\u001c\u0000* \u0498";
        objectArray[11] = "T<n1wxT<ym{wNwys{bI\u0006,,\"";
        objectArray[12] = "Y[1w\u000e(Y[&+\u0002'C\u0010&5\u00022DawjPy";
        objectArray[13] = Boolean.TYPE;
        BreakESP.l[13] = "java/lang/Boolean";
        objectArray[14] = "/`^\u007fVt1hD05`5%mp\fs<";
        objectArray[15] = ".^=\u007f\rG0V'0tW%T\u0003\u007fPZ\t^;";
        objectArray[16] = "L.\u0001ShwL.\u0016\u000fdxVe\u0016\u0011dmQ\u0014BI3";
        objectArray[17] = Integer.TYPE;
        BreakESP.l[17] = "java/lang/Integer";
        objectArray[18] = "\u0002\u0019R \u001bZ\u001e\u0003P|\u0001N\u000e\u0000\u001bm\u0005F\b\u0005A \b_\u0004EPx\fA\u0019\u0018\u001b|\fA\t\u000eG ,Y\b\u0005A\\\fA\t\u000eG";
        objectArray[19] = "+\u0003u\u0000?R7\u0019w\\%F'\u001a<M!N!\u001ff\u0000,W-_`K#C!\u0003<g\u001fB*\u0015w\\(Uw5";
        objectArray[20] = Void.TYPE;
        BreakESP.l[20] = "java/lang/Void";
        objectArray[21] = "\u0016z\u0015-%n\n`\u0017q?z\u001ac\\`8i\u001c&\u0007w>w\n&?b#s,|\u001bo$";
        objectArray[22] = Double.TYPE;
        BreakESP.l[22] = "java/lang/Double";
        objectArray[23] = "OR[#\u001f\u0018D]Jlx\u001aQVJ'C";
        objectArray[24] = "5u\u0014]\u001a~1h\u0014L\u0007~rg[[\u0000b(hV\u0006\u001bu6dY\\\u00079\u0013cPM\u0017c\u000fdN";
        objectArray[25] = "7;X\u000fzV3&X\u001egVp)\u0017\t`J*&\u001aT{]4*\u0015\u000eg\u0011\u0011-\u001c\u001fwK\u0017;\u0013\buK1=";
        objectArray[26] = ".\u000f4\b3Z2\u00156T)N\"\u0016}E-F$\u0013'\b _(S C5[(\u00134\b\u0002@-\u0012!u$[5\u0014=A";
        objectArray[27] = "C&]DQ4C&J\u0018];YmJ\u0006].^\u001c\u001a[\u0005l";
        objectArray[28] = "/5\u007f\u000ez\u00071=eA\u001d\u0006 &h\u001b;\u0000";
        objectArray[29] = "F$F`k<Z>D<q(J=\u000f-u L8U`x9@x@-z,Z%N<jg[3O*|;\u0007\u001fl'a G\u001aD8|%{3O*|;L$";
        objectArray[30] = "}7in\u0011*y*i\u007f\f*:%&h\u000b6`*+5\u0016-`0iR\u00117&\f%q\u001a `\u000e&k";
        objectArray[31] = "0}\u000bT*.,g\t\b0:<dB\u00197):!\u001f\u001f,/6a\u000bT\u001a40c\t\u001b6\b:{\u0018\u00136<";
        objectArray[32] = "\u0018.\u0003t\u001b%\u0013!\u0012;w&\u001d#\u0010t[";
        objectArray[33] = "9CVb\u001e\\%YT>\u0004H5Z\u001f/\u0000@3_Eb\rY?\u001fT:\tG\"B\u001f>\tG2TCb)_3_E\u001e\tG2TC\u007f(";
        objectArray[34] = "@k=xb|Kd,7\n|Ek?";
        objectArray[35] = "7zfg\u001cg7zq;\u0010h-1q%\u0010}*@&|I9";
        objectArray[36] = "\u001b@W#97\u001f]W2$7\\R\u0018%#+\u0006]\u0015x>0\u0006GW\u001f9*@{\u001b<2=\u0006y\u0018&s\u001b\u001c@\u000b/";
        objectArray[37] = "mk48svmk#d\u007fyw #z\u007flpQw /";
        objectArray[38] = "\n*\t\u000f~\u0018\u00160\u000bSd\f\u00063@B`\u0004\u00006\u001a\u000fe\u0000\u00154@\u0351";
        objectArray[39] = "0\u000eIl\t.;\u0001X#t6(\u0006Qj";
        objectArray[40] = "j*aIwFv0c\u0015mRf3(\u0004jA`vu\u0002qGl6aIKFh:c\u0015VVq,o\tb";
        objectArray[41] = ">D[\u001f7y#Q\u0003=vt;W";
        objectArray[42] = "E.5\u0004?\u0018Y47X%\fI7|I!\u0004O2&\u0004,\u001dCr4O,\u0019_.7\u0004 \u0002N)>Oc E8'F(.K(7M\"\u001fS";
        objectArray[43] = "3\u0017,X{i\u001a.0By5\u0000: A2$\u0007)&\u0004o\"\u001c/*D{i;>7^u)\u000f`";
        objectArray[44] = "\u0010\u0007\u000b,zR\f\u001d\tp`F\u001c\u001eBadN\u001a\u001b\u0018,aJ\u000f\u0019BpmI\u001b\u0010\u001e,\u0529";
        objectArray[45] = "<H\u0004W:l R\u0006\u000b x0QM\u001a'k6\u0014\u0016\r!u \u00145\u001c:j:U\r";
        objectArray[46] = "2\u001fw\u0015i_,\u0017mZ!_6\u001du\u001d(Dv<n\u001b+O9\u0010R\u00017Z4\u0017d\u0006";
        objectArray[47] = ",jxC\u0017)0pz\u001f\r= s1\u000e\t5&vkC\u0004,*6y\b\u0004(6jzC\b3'ms\bK\u0011,|j\u0001\u0000";
        objectArray[48] = "<f\u000f.\u0017y\u0015_\u00134\u0015%\u000fK\u00037^4\bX\u0005r\u00032\u0013^\t2\u0017y4O\u0014(\u00199\u0000\u0011";
        objectArray[49] = "\\2i\u001c\u000e/@(k@\u0014;P+ Q\u0013(Vn{F\u00156@nM]\u00105A\u0015z[\u0010)";
        objectArray[50] = "mIY)JssACf7cs";
        objectArray[51] = "\u000f\u001240\u0015;\u0011\u001a.\u007f];\u000b\u001068T K#04_'\u0006\u001264";
        objectArray[52] = "-P9&)V-P.z%Y7\u001b.d%L0j\u007f<s";
        objectArray[53] = ":\u0000\u0013?z;:\u0000\u0004cv4 K\u0004}v!':U$.";
        objectArray[54] = "7!\u0002K\u0003-7!\u0015\u0017\u000f\"-j\u0015\t\u000f7*\u001bDS[";
        objectArray[55] = "q$\u001bfM3z+\n).>o-";
        objectArray[56] = "M9\u0018KkiQ#\u001a\u0017q}A Q\u0006uuG%\u000bKpqR'Q\u01f5";
        objectArray[57] = "7*7Mg,7* \u0011k#-a \u000fk6*\u0010qU2u";
        objectArray[58] = "59N[\u0005959Y\u0007\t6/rY\u0019\t#(\u0003\b@Qt80[\u0006\u001b\u000fij\n";
        objectArray[59] = "\u001e\u0004VrO\u0006\u0002\u001eT.U\u0012\u0012\u001d\u001f?Q\u001a\u0014\u0018ErT\u001e\u0001\u001a\u001f\u0190";
        objectArray[60] = "$\"\u0005\u001a]f$\"\u0012FQi>i\u0012XQ|9\u0018@\r\u0002=";
        objectArray[61] = "+MBTC!7W@\bY5'T\u000b\u0019]=!QQTP$-\u0011C\u001fP 1M@T\\; JI\u001f\u001f\u0000+XB\u0016T5&S@7^01S@";
        objectArray[62] = "JS\u0002(k{HP\u001c(\nhNK|,wyS[\r.xx\u00187BotwOF@`u<#";
        objectArray[63] = "\u0012!r)\u0004BG6z'e\u001a\u0015:s2\t(Ex)ee\u0014C-p:\u0005\u0018\u0016<#U";
        objectArray[64] = "\u0011R\u0011.:T\u0000_\u0000/V`;f=\u0011-V\u0000\u0010\u0017n<[\u0011\u0011";
        objectArray[65] = "R;\"!\u0014>\u000589cu=X/RuNjE?#v\u000b=ZC";
        objectArray[66] = "&po&\u0016}9&v+*l.3c7Rj,&r *c4ug=Fa4v2MDqr&~!Fqqs\u000e#V7!?b!V4tO`1\u0010d8#b1\u00131H";
        objectArray[67] = "BM%!\u0013.\u0002F(5c%\u0013Q\u00149\t\u0017\u0012A3%\u0005#\u0004=?$\u000evE[\u007f/\u00017\u007fPt~\u00180\u000eS1)\u0007L";
        objectArray[68] = "a\u0016ff\u0007:r\u00061a9zg\u0012qh~j\u000e\u001d7nZkn\u0011b\u007f\t\u0004a\u0016ff\u0007:r\u00061a9";
        objectArray[69] = "{(08Q/;#=,!\"+$\u00044E0+Xd _=*)f/^vF";
        objectArray[70] = "K(8X\u0012\u0016\fo;[\u0007q\u0017s:)\u0018\rH{,E\u001a\rK.\\G\nK\u001bb0E\nHN\u00122UL\u0018\u0002~0UOMr";
        objectArray[71] = "\u00009B\u007fTBM4\u001d|2\u01c4}3\u00169I\u0015\u00143\u0013hW(\u0007s\u0017y\u000fA\u0007vFg2";
        objectArray[72] = "\u001cC )\"-\u0002T,'K)\u0010G\u00112/;\u0010a\u0000\u0011K-FP,4+!\u0013A\u007f[";
        objectArray[73] = "\u0011!\f\t\u0007yOwQ\u0003;o\u001faz^@|\bzGR]o8yQXX{ry\rAY~\faTMK\u0000";
        objectArray[74] = "Qh0kO\\\rt49#\t\n|n8t^T/3T\u0018\b[+k5M\\P(";
        objectArray[75] = "O79_\u0016\u001d\u0013+=\rzH\u0014#g\f-\u001fK~<`E_\r%o[\u0015_\u0010t";
        objectArray[76] = "\u0004\u000fZ\u0015VBP\rPL\u001b>\u05134AF\u001e[YE@\u001a\t\u0002";
        objectArray[77] = "\u0013>Hw\u0006V\u0011~X\u0006\u00139M~\u0004<\u000f\tB9D`";
        objectArray[78] = "\u0016]\u0007\u0000b\u0003L\nA\u000b{sA\u0004W\u0001r$\u0016^\u0004[\u001eJ\u0017X_\u0019n\u0010@\u001eT\u0000";
        objectArray[79] = "D\u0017\u001f^Q\u001c\u0017\u0011IFWz\u0018CRC\t\u0016*\u0017\u0016\u001cUzD\u0017\\O_\u0014\u001cH\\J\u0013z";
        objectArray[80] = ";6^>Z\u000e#oR,$\u00119q\u0016\u001bN\u00122fP\u0011B\f%|w1Xp?=K;\u001f\f#4E?$";
        objectArray[81] = "J=^qX\u0017W(W4c\u001dH>K`\n\u0011q0Kp\u000ew\u001e?^0\u000e\u0015C4P`c";
        objectArray[82] = "eOfx/Gg\u000fv\t\u020b(?L{{=C![wu";
        objectArray[83] = "\u0015u@\u00133\u001c\u0017v^\u0013R\u0018\u0001m>\u0017/\u001e\f}O\u0015 \u001fG\u0011\u0000T,\u0010\u0010`\u0002[-[|/CW\"\f\r-LVi`";
        objectArray[84] = "lKrW'U`\u0001<FK@g\u000fVS-Cg\taDKCr\u00035_%\u0014q\u0018w>";
        objectArray[85] = "wtq(!ku4aY\u0212\u0004q6d'1yrv9!";
        objectArray[86] = "w\u0015,c+euU<\u0012\u0444\nu\u0007>qj2}\tdh";
        objectArray[87] = "\u0001yI}#*Z Ez\u00194\\e\u0014~u\u0006\b!N'\"QZ\"\u001fzv1Vw\u000e)\u0019";
        objectArray[88] = "|p\\g|2$/\\b0\\ $Rk*0\u0012p\u0016;|\\|u\u001ei$c+3\u0014j=\\(r\u0014p1-+7CoM";
        objectArray[89] = "\rzM#T\u001f\u00010\u000328\n\u0006>v#D\u001f\n2h6Q\u000e\bBT3QYV:IzUXk";
        objectArray[90] = "De\u0005_=^^e\rACQQ$\"I'CQXB]=NP)@R<\u0005<";
        objectArray[91] = "2\u000bup&\u000f/\u001e|5\u001d\u0011>\u000byaZ\u0001W^b} \u00025\u0003ispo2\u000bup&\u000f/\u001e|5\u001d";
        objectArray[92] = "7+EQ555kU \u04e2Ze4I\u001a/&g7W\u001a";
        objectArray[93] = "{qF7\u0012Sy1VF\u009f<%1\n|\u001b\f*vJ ";
        objectArray[94] = "ap)s[\u0019p`*?cS\u001fdmt\u0018Bvdh%\u0006\u007fe$l4^\u0016e!=*c";
        objectArray[95] = "\u0018_\u0003\u001f(~KYU\u0007.\u0018D\u000bN\u0002ptv_\nR.\u0018O\u001a\b\u000bgtM\u001a\u000b^\u0017v]\\[\u0012{t]_\u000ebyd\u001b\u000fB\u000e{d\u0018Z2\fk\"H\u0016^\u000ek!\u001df\\\u001e-qQ\n^\u001e.$!\bNX~hM\nN[+\u0018\u0018_@\u000e&v@\u0000@\u000bj\u0018";
        objectArray[96] = "qP#~_Rs\u00103\u000f\u03d5=/\u0010o5V\r W/i";
        objectArray[97] = "E\u00055yk;\u001dZ5|'U\u0019Q;u=9+\u0005~,bUMZ6(77\u0010Q8xZ";
        objectArray[98] = "_L\u0004&^o]\f\u0014W\u0553\u0000\u001f[\u000f2Aq\u001e\u0007\u0018k";
        objectArray[99] = "\u0013,|;\b\u0002\u0015n`y7\f\u0010prxi\u000b\u0010jv\u0004\u000e\u000b\u0014t!<\u0006\u0005Nm\u001b";
        objectArray[100] = ";U>I[\b!U6W%\u0007.\u0014\u0004[Th,\b-U\u001bV?\u0018zR%";
        objectArray[101] = "n0V=Wb: N;fmh3wl\u001c~d&KY\u0007if4/<\u000fbfu\u00174\u00018\u007fO";
        objectArray[102] = "*#.T\u0000\u0012} 5\u0016a\u0007+'\u0012\u0000\u0019\u0000&\u00073\u0016\u001d|w=/P\f\u001e*6!\u0000a\u0011}a%\u0011\u0010\u001286:m";
        objectArray[103] = "%\u0014p%xbfSca\u0011tq\u0016Qrjgf\rlGk|s\u0010pdj\u001b%\u0003}|+#-\r'e\u0011";
        objectArray[104] = "^6xM\u0019p\u0005otJ#n\u0003*%NO\\Wn\u007f\u0017\u001b\u000b\u0005m.JLk\t8?\u0019#";
        objectArray[105] = "t[\u001bd=\u0012(G\u001f6QG/OE7\u0006\u0010q\u0018\u001d[;N/^@fnY'P";
        objectArray[106] = "\u0004I\u0005C\u0017p\u0007\tXE|bT\f.\\\u0007u]\u0019\u0013c\u0015iD\u001dbGF6BM\u000bGCg\\p";
        objectArray[107] = "gRaXn\u007f{[o\\Ub{\u000f|V)d}bfPob`\u0002cY/`\u0007";
        objectArray[108] = "cnI=\u007f\u001da.YL\u0257r9mT>m\u0019'zX0";
        objectArray[109] = "9( \u0005x\u000be\"\"\u000e\u0001`Z\u0005\u0010=J;9( \u0005x\u000be\"\"\u000e";
        objectArray[110] = "bG\u0016Q'McE\u001fVFXnG\u0010T*j:\u0000A\u0002\u007f=3[MW|Fh\u0002APF";
        objectArray[111] = "t_(c\u0006\u000bsB.!:\\{^,\u001a\u0004Gh^<k\u0006Hi\u0015P";
        objectArray[112] = "&pH\u0013\u0005dzzJ\u0018|\u0015_Cc7 T&pH\u0013\u0005dzzJ\u0018";
        objectArray[113] = "\u000egQ\u000f\u0019a\u0001 \u0011Sk*\u0006 1T\u00100\u0001=\u000bT\u0017 k#\u0001W\u0019n\u000b0\u0000MWQ\u000egQ\u000f\u0019a\u0001 \u0011Sk";
        objectArray[114] = "_#\u0000> \u0010\f%V&&v\u0003wM#x\u001a1#\ts%v_#C/.\u0018\u0007|C*bv_#C/.\u0018\u0007|C*bv_\"\f&c\u0006\u0005uJ-zv_#C/.\u0018\u0007|C*bv";
        objectArray[115] = "(\u0005|(`]\u007f\u0003;6^[t\u0005\u0000;/4'\u0004=&2E%\u000b<m^";
        objectArray[116] = "2\u0011;op\t5K~u\u000bH \u001b#rw_7//uwS+\u001b9\t{R Nxo;Y/\u000fBd0\b6\b3gu_)t";
        objectArray[117] = "R\u0000YC\u0011vP@I2\u02f1\u0019Y\u001b\u0016VPb\u0002B\u001aQjrR\u0010H]\n~\u0007\u0001\u001b2\u0001\"\u0002\u0018DR\rw\u0013K+\\\u0016#\u0000\u000bG^\u0016 U{\u001aT\u001b$\u0004\u0019G_\u0015tiJMCWt\u000b\u0017FM\u0007\u0019X\u001dZ\u000f\u0007{\u0005\u0016T_j&\r\u0017RKZz\u0007\u0015Y2\u0006a\u0019BJ\\Qb\u0002\u0000+_Q#\u0012\u0007Z\\\u0014t\r{";
        objectArray[118] = "\u001cOJLiv\u001bRL\u000eU'\u0017EtX%;~\u000fTDh*\u001cR_J8G";
        objectArray[119] = ";\u0012b}u*g\u0018`v\f[Bv1``c}Fmjbh";
        objectArray[120] = "-\u0007ZEzn\"\fYN\u0002n1\u001bSAoU2~FN>-1\u0000_^sy\\ORN?y>\u0012Y@o\u0014";
        objectArray[121] = "'\u0013\u0013D**p\u0010\b\u0006K(1\u0002\u001c7,4K[\u0003@/~0\u0000ZL(Dz\r\u0012@&&'\u0006\u001c\u0010Ku-\u001a^\u0010)(&\u0014\u000e} \u007f \b\f\u001d,*1[c\u0010p~0\u0017\u0012\u00135)/k";
        objectArray[122] = "KSw@\u001d0\u001cPl\u0002|2]Bx\"\u001c7_F\u0007@E,K\u001ai\u0018\u001a,NV\u0007\u0017\u0000dN[k\u0015\u0000g\u001b+i\u0005F7WGk\u0005Eb'E{C\u0015.KG{@@^\u0016MvD\u0011<KFx\u0014|oAZ:\u0014\u001e2JTjy\u0017eLHh\u0019\u001b0]\u001b\u0007\u0014Gd\\Wv\u0017\u00023C+";
        objectArray[123] = "\u0005\u0003|kH`\u001dZpy6q\fD\u000eb\ru\u0002WnnXdQ80tHn\rI2{I%a";
        objectArray[124] = "\u0012b\\g\u001eHBbA6r\u0016@gDk\u001e$\u001d \u001e4rCM&@6\t\u0018\u0014*G\fKHSvY7I\f\u0016qI\f";
        objectArray[125] = "\n>h/\u00198\b~x^\u000bW\r&ea\u001b/\u000e,kgbkR:%'\u001ahX4#^";
        objectArray[126] = "j\t9\u0013iY}\f;\u001cPb[/\u001c2\n8j\t9\u0013iY}\f;\u001c";
        objectArray[127] = "N~\u00160r?H<\nrM!@!\fb\n1)|\u0018o.e\u0011t\u001657_N~\u00160r?H<\nrM";
        objectArray[128] = "yk^Y\u001fU-iT\u0000R)\u0266P\u0003_IW+-\u0000\u001f\u0014Q";
        objectArray[129] = "ckgcg[ahyc\u0006Jlsc(]Jv\u000fh h]rug+kV\n";
        objectArray[130] = "%F\u001c7(\u001drE\u0007uI\u0019$Q\rhI\u00140WP31\tySQ\u000e$HsE\u0010\u007f'\r$Zl";
        objectArray[131] = "u\u0012\u0010$,c!\u0010\u001a}a\u001f\u01b1)I } }U\u001d\"wy0";
        objectArray[132] = "\"iql\u000e\u000e )a\u001d\u03eaa|)='\u0007Qsn}{";
        objectArray[133] = "7\r\u001c6V1k\u0011\u0018d:dl\u0019Bem32J\u0017\tC5<K[h\u0003h4\u0019";
        objectArray[134] = "_\u0011`+b\u0002]\u0012~+\u0003\u0015Q\u0013bxb\u0018M6s`\u0003@K\u000bn}rBD\n%\u00112\u0018GHsso\u0013I\u0018\u001e";
        objectArray[135] = "A\u0013\u0005\u0016\u001aO\u0003\u0005\u0012V\u007f\u053e8\u000eX\u0012\u0004LQ\u000e]C\u001aq";
        objectArray[136] = "(\u001e?\t\u0017\u0005:\u0011?\u0000~\u0005?\u000bi\u0002\u0006\u0003=\u001ex\u00155\u0003=\u0010~x\u0015_2\u0014k\u0018\u0019\n#G\u0004\u0013E\u000f:\u0018d\u001f\u0010\u001eiwj\u0004D\r)\u001bh\u0004GXY\u001c?\u0013\u001d\u000b9\u0010j\u0002Nd";
        objectArray[137] = "2C \u0014\u001a>!Sw\u0013$m$^#\u0013_\u0000c^4\u0007HqaQ5L$1;Rw\u001aFl0\\'w";
        objectArray[138] = "4:\u001e%5\u0002d:\u0003tY\\f?\u0006)5n1y]rf9;#[*cB`zW-Y\bm2[#;Uf<\u000bN";
        objectArray[139] = "bG=g(\u0011a\u0003`x1!\u001d=[R\u0000e[C<+9@k@xv&Y";
        objectArray[140] = "a\u00194F[\u0000c]qAK;=O6KAW\u000f\u0018t\u0011\u001f\u000bX\u001bwQYB&\u001b(L\u0018\u0000X\u0012*\u0016B\u0001#Is\u001aE;a\u001b8G\u0017U9D8B[;";
        objectArray[141] = "*m|;PTy.bl\nlr(Qb\u000e\u0003w>a\u0005P\nbn`g\r\u0001l>\r";
        objectArray[142] = "2\fR\u001e\u0000\u001c0LBo\u04b8slL\u001eU\tCc\u000b^\t";
        objectArray[143] = "c:Rxv\u007fq5Rq\u001fbh:\u000frgwh>\u000fbn\u001ei.\u00036sax#\u00127\u001fu)8\nf\u007fy|)Y\tdcxl\u0005vunimi";
        objectArray[144] = "k*;\u0002\b+j(2\u0005i>g*=\u0007\u0005\f3mlPY[am6\u0003\u0006;m8'Pi";
        objectArray[145] = "W&p\u000f\u000eB\u000b,r\u0004w55\u001e\u001cI\u0013\u001e\u0011;,\u0015\u0019\u001c\u001a";
        objectArray[146] = "i\u001b\u00114Tw>\u0018\nv5bh\u001f%lStZ\u0002\rqU\u0019<\n\u0001n\u000f!4\u0004[w5t>Y\u001aqDw{\u000e\u0005\r";
        objectArray[147] = "r0b5fu-pcw\u001e`\"N=w$:%uak h";
        Object[] objectArray2 = objectArray;
        objectArray[148] = " \r\rW[2{T\u0001Pa,}\u0011PT\r\u001e)U\n\r]I{V[P\u000e)w\u0003J\u0003a";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = BreakESP.C(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                BreakESP.k[n] = clazz = Class.forName(BreakESP.l[n]);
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
        Field field = BreakESP.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = BreakESP.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = BreakESP.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = BreakESP.l[n];
            int n2 = string.indexOf(8);
            Class clazz = BreakESP.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BreakESP.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BreakESP.o(clazz3, string2, clazz2)) != null) {
                    BreakESP.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BreakESP.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BreakESP.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BreakESP.D(696495003538611L, 0L);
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
        Method method = BreakESP.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = BreakESP.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = BreakESP.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = BreakESP.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = BreakESP.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BreakESP.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BreakESP.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        BreakESP.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BreakESP.D(696495003538611L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BreakESP.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BreakESP.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BreakESP.D(696495003538611L, 0L);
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
            if (c == 'n' || c == 'O' || c == 'w' || c == '\u00a3') {
                field = BreakESP.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'n' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'O' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'w' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = BreakESP.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'I' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = BreakESP.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/BreakESP" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(BreakESP.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BreakESP.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(BreakESP.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

