/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import java.io.File;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1011;
import net.minecraft.class_1041;
import net.minecraft.class_11280;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_6367;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.screen.EventResizeDisplay;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.BaseFinder;
import org.rusherhack.client.impl.render.Render$2;
import org.rusherhack.client.impl.render.RenderImpl4;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class RenderImpl7 {
    public static RenderImpl7 field479;
    private int field171;
    private static final int string141;
    private final class_12137 field102;
    private ByteBuffer field173;
    private ByteBuffer string126;
    private final class_11280<Render$2> field401;
    private final class_6367 field397;
    private boolean T;
    private int field444;
    private final class_6367 field82;
    private static boolean F;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    public void field255(class_276 object, class_276 class_2762) {
        long l = a ^ 0x2D7D2C28A112L;
        RenderImpl7 c_B3684F = object2;
        Object object2 = object;
        object = c_B3684F;
        int n = 2 & 5;
        Object object3 = object2;
        RenderImpl7.c("\u00a3", (Object)RenderImpl7.c("\u00a3", (Object)RenderImpl7.c("C", (long)-3341799417079155065L, (long)l), (long)-3340022927851042211L, (long)l), (Object)RenderImpl7.c("\u00a3", (Object)object2, (long)-3339428121121332999L, (long)l), (Object)RenderImpl7.c("\u00a3", (Object)class_2762, (long)-3339428121121332999L, (long)l), (int)n, (int)n, (int)(3 >> 2), (int)n, (int)(2 & 5), (int)RenderImpl7.c("\u00e7", (Object)object3, (long)-3340919815939104880L, (long)l), (int)RenderImpl7.c("\u00e7", (Object)object3, (long)-3340444479182116300L, (long)l), (long)-3339789148072483079L, (long)l);
    }

    /*
     * Exception decompiling
     */
    public void field308(class_276 var1_3, class_276 var2_5, float var3_6, float var4_8) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: non catch before exception catch block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2354)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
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

    private int string7(float f, float f2) {
        RenderImpl7 c_B3684F;
        long l = a ^ 0x405AD355E09FL;
        float f3 = f2;
        RenderImpl7 c_B3684F2 = c_B3684F = this;
        c_B3684F2.field540((int)20);
        class_1041 class_10412 = Globals.mc.method_22683();
        f /= (float)class_10412.method_4486();
        f3 = 1.0f - f3 / (float)class_10412.method_4502();
        ByteBuffer byteBuffer = c_B3684F2.string126.putFloat(f * 2.0f - 1.0f);
        RenderImpl7 c_B3684F3 = c_B3684F;
        c_B3684F.string126.putFloat(f3 * 2.0f - 1.0f);
        c_B3684F3.string126.putFloat(0.0f);
        c_B3684F.string126.putFloat(f);
        c_B3684F.string126.putFloat(f3);
        int n = c_B3684F3.field171;
        c_B3684F3.field171 = n + (3 & 5);
        return n;
    }

    public void field543() {
        RenderImpl7 c_B3684F;
        block4: {
            block5: {
                long l = a ^ 0xE28956B5A7AL;
                boolean bl = RenderImpl7.invoke113();
                try {
                    try {
                        c_B3684F = this;
                        if (bl) break block4;
                        if (!c_B3684F.T) break block5;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw RenderImpl7.a(illegalStateException);
                    }
                    long unused0 = 0x53857B0ED0B38C0AL ^ l;
                    throw new IllegalStateException(RenderImpl4.invoke117("<enc:26420ed1>"));
                }
                catch (IllegalStateException illegalStateException) {
                    throw RenderImpl7.a(illegalStateException);
                }
            }
            c_B3684F = this;
            RenderImpl7 c_B3684F2 = this;
            this.T = 3 >> 1;
            c_B3684F2.field171 = 3 & 4;
            c_B3684F2.field444 = 2 & 5;
        }
        c_B3684F.string126.clear();
        this.field173.clear();
    }

    public RenderImpl7() {
        block4: {
            boolean bl;
            long l;
            block6: {
                block5: {
                    l = a ^ 0x189BAA4F50FBL;
                    CallSite callSite = RenderImpl7.c("C", (long)2326625730735740498L, (long)l);
                    RenderImpl7 c_B3684F = this;
                    RenderImpl7 c_B3684F2 = this;
                    int n = 3 & 4;
                    RenderImpl7 c_B3684F3 = this;
                    CallSite callSite2 = 8192;
                    RenderImpl7 c_B3684F4 = this;
                    RenderImpl7.c("\u00fb", (Object)c_B3684F4, (ByteBuffer)((Object)RenderImpl7.c("C", (int)20480, (long)2326051178208772166L, (long)l)), (long)2326292585320206784L, (long)l);
                    RenderImpl7.c("\u00fb", (Object)c_B3684F3, (ByteBuffer)((Object)RenderImpl7.c("C", (int)callSite2, (long)2326051178208772166L, (long)l)), (long)2324479534569306197L, (long)l);
                    RenderImpl7.c("\u00fb", (Object)c_B3684F3, n != 0, (long)2325736762235195111L, (long)l);
                    RenderImpl7.c("\u00fb", (Object)c_B3684F2, (int)n, (long)2338887581189130168L, (long)l);
                    RenderImpl7.c("\u00fb", (Object)c_B3684F2, (int)(3 & 4), (long)2326934494808449370L, (long)l);
                    RenderImpl7 c_B3684F5 = this;
                    long unused0 = 0xFAE45E1EAD9FE06L ^ l;
                    c_B3684F.field82 = new class_6367((String)((Object)RenderImpl7.c("C", "RusherHack Blur 1", (long)2325006269573618519L, (long)l)), (int)RenderImpl7.c("\u00a3", (Object)RenderImpl7.c("\u00a3", (Object)RenderImpl7.c("N", (long)2338829754226547117L, (long)l), (long)2324255246676823203L, (long)l), (long)2331698181023104470L, (long)l), (int)RenderImpl7.c("\u00a3", (Object)RenderImpl7.c("\u00a3", (Object)RenderImpl7.c("N", (long)2338829754226547117L, (long)l), (long)2324255246676823203L, (long)l), (long)2327789301663337648L, (long)l), 5 >> 3);
                    RenderImpl7 c_B3684F6 = this;
                    long unused1 = 0x58C3DA891FD49B8CL ^ l;
                    c_B3684F5.field397 = new class_6367((String)((Object)RenderImpl7.c("C", "<enc:6dbf203c>", (long)2330722778201157846L, (long)l)), (int)RenderImpl7.c("\u00a3", (Object)RenderImpl7.c("\u00a3", (Object)RenderImpl7.c("N", (long)2338829754226547117L, (long)l), (long)2324255246676823203L, (long)l), (long)2331698181023104470L, (long)l), (int)RenderImpl7.c("\u00a3", (Object)RenderImpl7.c("\u00a3", (Object)RenderImpl7.c("N", (long)2338829754226547117L, (long)l), (long)2324255246676823203L, (long)l), (long)2327789301663337648L, (long)l), (2 & 5) != 0);
                    c_B3684F.field102 = RenderImpl7.c("\u00a3", (Object)RenderImpl7.c("C", (long)2339266806629549934L, (long)l), (Object)RenderImpl7.c("N", (long)2325667603323754264L, (long)l), (Object)RenderImpl7.c("N", (long)2325667603323754264L, (long)l), (Object)RenderImpl7.c("N", (long)2325476134153369388L, (long)l), (Object)RenderImpl7.c("N", (long)2325476134153369388L, (long)l), (int)(2 ^ 3), (Object)RenderImpl7.c("C", (long)2324669576190772995L, (long)l), (long)2328006558190190967L, (long)l);
                    RenderImpl7 c_B3684F7 = this;
                    long unused2 = 0x21ADF26A1F63D31FL ^ l;
                    c_B3684F.field401 = new class_11280((String)((Object)RenderImpl7.c("C", "RusherHack Blur UBO", (long)2325006269573618519L, (long)l)), (int)RenderImpl7.c("\u00a3", (Object)RenderImpl7.c("\u00a3", (Object)RenderImpl7.c("\u00a3", (Object)new Std140SizeCalculator(), (long)2326708744925192196L, (long)l), (long)2326708744925192196L, (long)l), (long)2325798697687723367L, (long)l), 3 & 5);
                    CallSite callSite3 = callSite;
                    try {
                        try {
                            RenderImpl7.c("\u00a3", (Object)RenderImpl7.c("N", (long)2326024088379535059L, (long)l), (Object)this, (long)2330888582791220251L, (long)l);
                            if (callSite3 != false) break block4;
                            if (RenderImpl7.c("C", (long)2325329040637987599L, (long)l) == false) break block5;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw RenderImpl7.c("C", (Object)illegalStateException, (long)2323990958689830361L, (long)l);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw RenderImpl7.c("C", (Object)illegalStateException, (long)2323990958689830361L, (long)l);
                    }
                }
                bl = true;
            }
            RenderImpl7.c("C", (boolean)bl, (long)2325961945904535934L, (long)l);
        }
    }

    private void e(int n) {
        block2: {
            CallSite callSite;
            long l = a ^ 0x4C490AF1617CL;
            CallSite callSite2 = RenderImpl7.c("C", (long)1283104870193670101L, (long)l);
            Object object = n;
            RenderImpl7 c_B3684F = this;
            try {
                callSite = RenderImpl7.c("\u00e7", (Object)c_B3684F, (long)1280536324118743506L, (long)l);
                if (callSite2 == false || RenderImpl7.c("\u00a3", (Object)callSite, (long)1282532409933725923L, (long)l) >= object) break block2;
            }
            catch (IllegalStateException illegalStateException) {
                throw RenderImpl7.c("C", (Object)illegalStateException, (long)1281042803040941150L, (long)l);
            }
            RenderImpl7 c_B3684F2 = c_B3684F;
            object = RenderImpl7.c("\u00a3", (Object)RenderImpl7.c("\u00e7", (Object)c_B3684F2, (long)1280536324118743506L, (long)l), (long)1279417871678591556L, (long)l);
            RenderImpl7 c_B3684F3 = c_B3684F;
            RenderImpl7.c("\u00fb", (Object)c_B3684F3, (ByteBuffer)((Object)RenderImpl7.c("C", (Object)RenderImpl7.c("\u00e7", (Object)c_B3684F2, (long)1280536324118743506L, (long)l), (int)((int)((double)RenderImpl7.c("\u00a3", (Object)RenderImpl7.c("\u00e7", (Object)c_B3684F3, (long)1280536324118743506L, (long)l), (long)1287551643203332732L, (long)l) * 1.5)), (long)1287707549400970372L, (long)l)), (long)1280536324118743506L, (long)l);
            callSite = RenderImpl7.c("\u00a3", (Object)RenderImpl7.c("\u00e7", (Object)c_B3684F2, (long)1280536324118743506L, (long)l), (int)object, (long)1282933726760779496L, (long)l);
        }
    }

    public void string147(int n) {
        long l = a ^ 0x3CEAC800188AL;
        int n2 = n;
        RenderImpl7 c_B3684F = this;
        RenderImpl7.c("\u00a3", (Object)c_B3684F, (Object)RenderImpl7.c("\u00a3", (Object)RenderImpl7.c("N", (long)7495138994821714396L, (long)l), (long)7495972978337735177L, (long)l), (int)n2, (long)7508070261345184170L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void field463(class_276 class_2762, int n) {
        block14: {
            BaseFinder module_14C56F;
            long l;
            block15: {
                BaseFinder module_14C56F2;
                RenderImpl7 c_B3684F;
                CallSite callSite;
                block13: {
                    block12: {
                        int n2;
                        l = a ^ 0x8277429E882L;
                        callSite = RenderImpl7.c("C", (long)-7480261850271109589L, (long)l);
                        c_B3684F = this;
                        RenderImpl7 c_B3684F2 = c_B3684F;
                        RenderImpl7.c("\u00a3", (Object)c_B3684F2, (Object)class_2762, (Object)RenderImpl7.c("\u00e7", (Object)c_B3684F2, (long)-7489496394736751947L, (long)l), (long)-7478679273539582920L, (long)l);
                        int n3 = n2 = 2 & 5;
                        try {
                            while (true) {
                                try {
                                    if (n3 >= n) break;
                                    RenderImpl7 c_B3684F3 = c_B3684F;
                                    RenderImpl7 c_B3684F4 = c_B3684F;
                                    RenderImpl7.c("\u00a3", (Object)c_B3684F3, (Object)RenderImpl7.c("\u00e7", (Object)c_B3684F3, (long)-7489496394736751947L, (long)l), (Object)RenderImpl7.c("\u00e7", (Object)c_B3684F4, (long)-7489496394736751947L, (long)l), (float)1.0f, (float)0.0f, (long)-7480336183279893206L, (long)l);
                                    ++n2;
                                    RenderImpl7.c("\u00a3", (Object)c_B3684F3, (Object)RenderImpl7.c("\u00e7", (Object)c_B3684F4, (long)-7489496394736751947L, (long)l), (Object)RenderImpl7.c("\u00e7", (Object)c_B3684F, (long)-7489496394736751947L, (long)l), (float)0.0f, (float)1.0f, (long)-7480336183279893206L, (long)l);
                                    if (callSite == false) break block12;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw RenderImpl7.c("C", (Object)illegalStateException, (long)-7477829389438419552L, (long)l);
                                }
                                n3 = n2;
                            }
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw RenderImpl7.c("C", (Object)illegalStateException, (long)-7477829389438419552L, (long)l);
                        }
                        RenderImpl7 c_B3684F5 = c_B3684F;
                        RenderImpl7.c("\u00a3", (Object)c_B3684F5, (Object)RenderImpl7.c("\u00e7", (Object)c_B3684F5, (long)-7489496394736751947L, (long)l), (Object)class_2762, (long)-7478679273539582920L, (long)l);
                    }
                    module_14C56F = module_14C56F2 = (BaseFinder)((Object)RenderImpl7.c("\u00a3", (Object)RenderImpl7.c("\u00a3", (Object)RenderImpl7.c("N", (long)-7478484311518174559L, (long)l), (long)-7478199810384611019L, (long)l), BaseFinder.class, (long)-7478398602860181710L, (long)l));
                    try {
                        if (callSite == false) break block13;
                        if (module_14C56F == null) break block14;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw RenderImpl7.c("C", (Object)illegalStateException, (long)-7477829389438419552L, (long)l);
                    }
                    module_14C56F = module_14C56F2;
                }
                try {
                    try {
                        if (callSite == false) break block15;
                        if (RenderImpl7.c("\u00a3", (Object)module_14C56F, (long)-7490140626525225658L, (long)l) == false) break block14;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw RenderImpl7.c("C", (Object)illegalStateException, (long)-7477829389438419552L, (long)l);
                    }
                    RenderImpl7.c("C", (Object)RenderImpl7.c("\u00e7", (Object)c_B3684F, (long)-7489496394736751947L, (long)l), class_10112 -> {
                        long l = a ^ 0x578D81073BF4L;
                        class_1011 class_10113 = class_10112;
                        try {
                            long unused0 = 0x5C4DD27097592408L ^ l;
                            class_10113.method_4325(new File(RenderImpl4.invoke117("<enc:7ee96c1c>")));
                            return;
                        }
                        catch (IOException iOException) {
                            long unused1 = 0x36B980540C25109EL ^ l;
                            Object[] objectArray = new Object[5 >> 2];
                            objectArray[5 >> 3] = iOException;
                            RenderImpl7.c("\u00a3", (Object)RusherhackImpl49.field591, (Object)"Failed to save screenshot!", (Object)objectArray, (long)5438430987641032984L, (long)l);
                            return;
                        }
                    }, (long)-7477268508441018663L, (long)l);
                    module_14C56F = module_14C56F2;
                }
                catch (IllegalStateException illegalStateException) {
                    throw RenderImpl7.c("C", (Object)illegalStateException, (long)-7477829389438419552L, (long)l);
                }
            }
            RenderImpl7.c("\u00a3", (Object)module_14C56F, (boolean)(5 >> 3), (long)-7478741402862441266L, (long)l);
        }
    }

    private void field540(int n) {
        block2: {
            CallSite callSite;
            long l = a ^ 0x681498A6CE9L;
            CallSite callSite2 = RenderImpl7.c("C", (long)2042971125749042456L, (long)l);
            Object object = n;
            RenderImpl7 c_B3684F = this;
            try {
                callSite = RenderImpl7.c("\u00e7", (Object)c_B3684F, (long)2043148640635579858L, (long)l);
                if (callSite2 != false || RenderImpl7.c("\u00a3", (Object)callSite, (long)2042719597764644214L, (long)l) >= object) break block2;
            }
            catch (IllegalStateException illegalStateException) {
                throw RenderImpl7.c("C", (Object)illegalStateException, (long)2040807295279462859L, (long)l);
            }
            RenderImpl7 c_B3684F2 = c_B3684F;
            object = RenderImpl7.c("\u00a3", (Object)RenderImpl7.c("\u00e7", (Object)c_B3684F2, (long)2043148640635579858L, (long)l), (long)2041306072811790289L, (long)l);
            RenderImpl7 c_B3684F3 = c_B3684F;
            RenderImpl7.c("\u00fb", (Object)c_B3684F3, (ByteBuffer)((Object)RenderImpl7.c("C", (Object)RenderImpl7.c("\u00e7", (Object)c_B3684F2, (long)2043148640635579858L, (long)l), (int)((int)((double)RenderImpl7.c("\u00a3", (Object)RenderImpl7.c("\u00e7", (Object)c_B3684F3, (long)2043148640635579858L, (long)l), (long)2038731698348353513L, (long)l) * 1.5)), (long)2038883758502394129L, (long)l)), (long)2043148640635579858L, (long)l);
            callSite = RenderImpl7.c("\u00a3", (Object)RenderImpl7.c("\u00e7", (Object)c_B3684F2, (long)2043148640635579858L, (long)l), (int)object, (long)2042575554729390973L, (long)l);
        }
    }

    @Subscribe
    private void field213(EventResizeDisplay object) {
        long l = a ^ 0x2DA55E6AF678L;
        RenderImpl7 c_B3684F = object2;
        Object object2 = object;
        object = c_B3684F;
        object2 = Globals.mc.method_22683();
        Object object3 = object;
        ((RenderImpl7)object3).field82.method_1234(((class_1041)object2).method_4489(), ((class_1041)object2).method_4506());
        ((RenderImpl7)object3).field397.method_1234(((class_1041)object2).method_4489(), ((class_1041)object2).method_4506());
    }

    private void field267(int ... object) {
        int n;
        long l = a ^ 0x1FAB374D54C2L;
        RenderImpl7 c_B3684F = object2;
        Object object2 = object;
        object = c_B3684F;
        ((RenderImpl7)object).e(4 * ((Object)object2).length);
        int n2 = ((Object)object2).length;
        int n3 = n = 3 ^ 3;
        while (n3 < n2) {
            Object object3 = object2[n];
            ((RenderImpl7)object).field173.putInt((int)object3);
            ((RenderImpl7)object).field444 += 3 >> 1;
            n3 = ++n;
        }
    }

    public void decrypt2() {
        long l = a ^ 0xD8A3AAABC7BL;
        this.T = 3 & 4;
        this.string126.flip();
        this.field173.flip();
    }

    public void field325(float f, float f2, float f3, float f4) {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0x4AD4DDD28127L;
                    float f5 = f2;
                    RenderImpl7 c_B3684F = this;
                    boolean bl2 = RenderImpl7.field602();
                    RenderImpl7 c_B3684F2 = c_B3684F;
                    int n = c_B3684F2.string7(f, f5);
                    int n2 = c_B3684F2.string7(f, f4);
                    int n3 = c_B3684F2.string7(f3, f5);
                    int n4 = c_B3684F2.string7(f3, f4);
                    int[] nArray = new int[6];
                    nArray[5 >> 3] = n;
                    nArray[3 & 5] = n2;
                    nArray[2] = n3;
                    nArray[3] = n2;
                    nArray[4] = n3;
                    nArray[5] = n4;
                    RenderImpl7.c("\u00a3", (Object)c_B3684F2, (Object)nArray, (long)-1039205142122787775L, (long)l);
                    boolean bl3 = bl2;
                    try {
                        try {
                            if (!Setting.string140()) break block4;
                            if (!bl3) break block5;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw RenderImpl7.a(illegalStateException);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw RenderImpl7.a(illegalStateException);
                    }
                }
                bl = true;
            }
            RenderImpl7.decrypt7(bl);
        }
    }

    public static String field245(String string) {
        long l = a ^ 0x54A9874E84EFL;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (5 >> 2);
        char[] cArray = new char[n];
        int n3 = 2 << 3;
        int unused0 = (3 ^ 5) << 3 ^ (3 ^ 5);
        int n4 = n2;
        int n5 = 3 << 3 ^ (2 ^ 5);
        try {
            while (true) {
                try {
                    if (n4 < 0) break;
                    int n6 = n2--;
                    cArray[n6] = (char)(string2.charAt(n6) ^ n5);
                    if (n2 < 0) break;
                }
                catch (IllegalStateException illegalStateException) {
                    throw RenderImpl7.a(illegalStateException);
                }
                int n7 = n2--;
                cArray[n7] = (char)(string2.charAt(n7) ^ n3);
                n4 = n2;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw RenderImpl7.a(illegalStateException);
        }
        return new String(cArray);
    }

    private static /* synthetic */ String lambda$blur$1() {
        long l = a ^ 0x5BC81119FBFL;
        long unused0 = 0x339ECCA25C67EE6L ^ l;
        return "RusherHack Blur";
    }

    public static void decrypt7(boolean bl) {
        F = bl;
    }

    public static boolean invoke113() {
        return F;
    }

    public static boolean field602() {
        boolean bl = RenderImpl7.invoke113();
        try {
            if (!bl) {
                return true;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw RenderImpl7.a(illegalStateException);
        }
        return false;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static Throwable a(Throwable throwable) {
        return throwable;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6B03;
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
                throw new RuntimeException("org/rusherhack/client/impl/render/RenderImpl7", exception);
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
            RenderImpl7.c[n2] = RenderImpl7.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RenderImpl7.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/render/RenderImpl7" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2B8F;
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/render/RenderImpl7", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            RenderImpl7.f[n2] = n3;
        }
        return f[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = RenderImpl7.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/RenderImpl7" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = h[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 53;
            case 1 -> 15;
            case 2 -> 37;
            case 3 -> 3;
            case 4 -> 8;
            case 5 -> 42;
            case 6 -> 45;
            case 7 -> 18;
            case 8 -> 35;
            case 9 -> 46;
            case 10 -> 13;
            case 11 -> 51;
            case 12 -> 41;
            case 13 -> 55;
            case 14 -> 30;
            case 15 -> 19;
            case 16 -> 17;
            case 17 -> 62;
            case 18 -> 34;
            case 19 -> 56;
            case 20 -> 9;
            case 21 -> 63;
            case 22 -> 36;
            case 23 -> 24;
            case 24 -> 22;
            case 25 -> 2;
            case 26 -> 44;
            case 27 -> 6;
            case 28 -> 59;
            case 29 -> 29;
            case 30 -> 11;
            case 31 -> 21;
            case 32 -> 26;
            case 33 -> 32;
            case 34 -> 12;
            case 35 -> 33;
            case 36 -> 1;
            case 37 -> 14;
            case 38 -> 60;
            case 39 -> 28;
            case 40 -> 48;
            case 41 -> 0;
            case 42 -> 5;
            case 43 -> 10;
            case 44 -> 38;
            case 45 -> 40;
            case 46 -> 31;
            case 47 -> 25;
            case 48 -> 58;
            case 49 -> 47;
            case 50 -> 16;
            case 51 -> 52;
            case 52 -> 54;
            case 53 -> 49;
            case 54 -> 27;
            case 55 -> 43;
            case 56 -> 4;
            case 57 -> 57;
            case 58 -> 50;
            case 59 -> 7;
            case 60 -> 23;
            case 61 -> 39;
            case 62 -> 20;
            default -> 61;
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
        RenderImpl7.i[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = h;
        h[0] = "a\u001cBuZ }\u0006@)@4m\u0005\u000b8G'k@I4O2g\u0000Bua\u0019a\t";
        objectArray[1] = "\\j(E%WWe9\nXODb0C";
        objectArray[2] = ")\u001b^Bib\\;UMx-=5^F|wI";
        objectArray[3] = Void.TYPE;
        RenderImpl7.i[3] = "java/lang/Void";
        objectArray[4] = "{\u0017\u007fO?\u0010g\r}\u0013%\u0004w\u000e6\u0002!\fq\u000blO$\bd\t6\u0013(\u000bp\u0000jO\u0154";
        objectArray[5] = "\u0017\u0003G]\u001f\u0018\u0017\u0003P\u0001\u0013\u0017\rHP\u001f\u0013\u0002\n9\u0002CC@";
        objectArray[6] = "UR9A\u0006\nP\u001d\tID\u0006";
        objectArray[7] = "#Y%d\u007f\u0015?C'8e\u0001/@l)a\t)E6d\u0452";
        objectArray[8] = "[K\u0006E8WGQ\u0004\u0019\"CWRO\b%PQ\u0017\r\u0004-E]W\u0006E\u0006MS^\u0004\u0019";
        objectArray[9] = "\u0000nF\u0000s1\u001ctD\\i%\fw\u000fMn6\n2BAl)\u000erE\u0000q6\u0000\u007fD]r-\u0001{\u000fmn)\u0002}OJQ6\u0000\u007fD]r-\u0001{rGo/";
        objectArray[10] = "?.t\u0014\r7#4vH\u0017#37=Y\u001005r`_\u000b692t\u0014,'$(zT\u0018";
        objectArray[11] = Boolean.TYPE;
        RenderImpl7.i[11] = "java/lang/Boolean";
        objectArray[12] = "\u001d%\u00130*Z\u0001?\u0011l0N\u0011<Z}4F\u00179\u000001B\u0002;Zl=A\u00162\u00060\u0235";
        objectArray[13] = Float.TYPE;
        RenderImpl7.i[13] = "java/lang/Float";
        objectArray[14] = Integer.TYPE;
        RenderImpl7.i[14] = "java/lang/Integer";
        objectArray[15] = ")[;X!\u0003\"T*\u0017[\u00071U:Xm\u0003&";
        objectArray[16] = "~]";
        objectArray[17] = "^\u0018u! m]\u0016-\u0002wwQ;v&hfF";
        objectArray[18] = ">\u0019$!(`\"\u0003&}2t2\u0000ml6|4\u00057!;e8E6{3y\"E\u0001z<s4\u0019\u0016{3y\"";
        objectArray[19] = "H 9\"]\u0004H .~Q\u000bRk.`Q\u001eU\u001a|<\u0004\\";
        objectArray[20] = "\u0010h[q>\u0005\frY-$\u0011\u001cq\u0012<#\u0002\u001a4Y))\u001e\u000b4y))\u001e\u000bXI,";
        objectArray[21] = "p~D.\u0011j{qUapdpzQ;";
        objectArray[22] = "VC\u000bxlA_M\b1/LYM\u001c32J\u001bX\u0003.u[GI\u0015x@JQ^\u0003%rcZH\u0003";
        objectArray[23] = "2\u0015\u0002IM\u000b;\u001b\u0001\u0000\u000e\u0006=\u001b\u0015\u0002\u0013\u0000\u007f\u0018\u001a\u0001F\u0001#\tA4T\u0000`N_4I\u001e49\u000e\u000bC\u0011=\u001b\u001b\bR";
        objectArray[24] = "0qI9\"!9\u007fJpa,?\u007f^r|*}jAo;;!{W9\t'?jAe\u0002!7{";
        objectArray[25] = "\u0011CX\u0006\u0005A\u000fKBIdD\u000fKA\tJX?M[\u0005GQ";
        objectArray[26] = "I\u0004`\u000eB\u0013@\ncG\u0001\u001eF\nwE\u001c\u0018\u0004\u0018tS[\u0019G\u0018#rJ\u0012N\u000e\u007fsV\u000f^\u000e`";
        objectArray[27] = "y9\u0014r%\u0016p7\u0017;f\u001bv7\u00039{\u001d4%\u0000/<\u001cw%W\u001b8\f^3\u000f5+\u001c";
        objectArray[28] = "P[L\u0017brP[[Kn}J\u0010[UnhMa\u000b\b?";
        objectArray[29] = "\u001e:\u00121mz\u0002 \u0010mwn\u0012#[|sf\u0014&\u00011~\u007f\u0018f2spm\u0010$\u0006";
        objectArray[30] = ".)0\u0005a\u0002.)'Ym\r4b'Gm\u00183\u0013u\u0019=Xw";
        objectArray[31] = "RG\u000eBvlRG\u0019\u001ezcH\f\u0019\u0000zvO}H[-";
        objectArray[32] = "'Co&m!;Ymzw5+Z&ks=-_|&v98]&zz:,Tz&O=8Tdaq1\u0005Pfix1:";
        objectArray[33] = "DFH\u0001\u001fjMHKH\\gKH_JAa\tYL_\u0017iNG@\u0001 `IM@]\"lWLIF\u001c`";
        objectArray[34] = "\t6+\r(6\t6<Q$9\u0013}<O$,\u0014\fi\u0010sh";
        objectArray[35] = "A\u0002;C$\u0004H\f8\ng\tN\f,\bz\u000f\f\u001e/\u001e=\u000eO\u001ex.&\u0006O\f8\t\f\u0005A\u00022\b;";
        objectArray[36] = "wkM78|wkZk4sm Zu4fjQ\b(g-)";
        objectArray[37] = "\\)/l@qB!5#\bqX+-d\u0001j\u0018\u001b,}\u001eh_-+";
        objectArray[38] = "[8u@`aR6v\t#lT6b\u000b>j\u0016#}\u0016y{J2k@J~M\u0003}\u0016y{J2N\u0007hy";
        objectArray[39] = "$W\u0011\u0015\u0015\u0013:_\u000bZt\u0016:_\b\u001aZ\n\u0007X\u0013";
        objectArray[40] = "}t6!6{tz5huvrz!jhp0h\"|/qshu]>zz~)_:gm";
        objectArray[41] = "Lefy\u001f&Eke0\\+Ckq2A-\u0001h~1\u0014,]y%\u0010\u0002<m\u007fm1\u0017;";
        objectArray[42] = "\u0017]J=~:\u001eSIt=7\u0018S]v 1ZPRuu0\u0006A\tTc 6GAuv''^Npv";
        objectArray[43] = "$\u0004\r~7x-\n\u000e7tu+\n\u001a5isi\u001d\u0005\".r?E65(c\"\u0013&?(z&\u001fD36v4\u0018?eo.r";
        objectArray[44] = "Yjh9E&Yj\u007feI)C!\u007f{I<DP-&\u001aw\u0007+\u007f{I<DP-&\u001aw\u0006";
        objectArray[45] = "[\u0000W[L0R\u000eT\u0012\u000f=T\u000e@\u0010\u0012;\u0016\u0019_\u0007U:@Al\u0010S+]\u0017|\u001aS2Y\u001b";
        objectArray[46] = "wH\u001f/?lkR\u001ds%x{QVb!p}T\f/,iq\u0014\u001ed,mmH\u001d/ v|O\u0014dcMw]\u001fm(xzV\u001dL\"}mV\u001d";
        objectArray[47] = "o|\u0005bOho|\u0012>Cgu7\u0012 CrrFB}\u001a";
        objectArray[48] = "3\u001aL)4X-\u0012Vf|X7\u0018N!uCw8U&iX4\u001eH";
        objectArray[49] = "\b\u001c\u0017\\K]\u0014\u0006\u0015\u0000QI\u0004\u0005^\u0011UA\u0002\u0000\u0004\\PE\u0017\u0002^\u02f3";
        objectArray[50] = "\u0018$\u0013Z\tQ\u0013+\u0002\u0015dQ\u00136\u0016";
        objectArray[51] = "*':^fn6=8\u0002|z&>s\u0013{i {;\u0015uo0'8^]] 4)\u0005f~";
        objectArray[52] = Character.TYPE;
        RenderImpl7.i[52] = "java/lang/Character";
        objectArray[53] = "F\u000b\u0016v 2O\u0005\u0015?c?I\u0005\u0001=~9\u000b\u0010\u001e 9(W\u0001\bv\n-P0\u001e 9(W\u0001";
        objectArray[54] = "#\f\f!p\u0011!\tZf\u0017\t\"\u001fW~{;s_\u0007(\u0017]0YSy,\u001d-\u001e\\\u0019";
        objectArray[55] = "Tut/\u0019mB\"!]C<ObW!(mY\"z=\u0013-Deu]\u0011dL%u!IgOic]";
        objectArray[56] = "W_\u0011A\u001d?\u0012\u0001\u0005Iv\u04b0l\u001c\u0007D\u0004d]\nP\u0011v'\u0001\u0004\u0018\u001fG1VQj";
        objectArray[57] = "eiG\u0007:\u00077cFM[\u001fs%}\u0010'g?&\u0006\u0012;\\\u007f;A\u001d[\f>\"M\u0017;^4#\u0007v";
        objectArray[58] = "!\rxwI\u0001&\nid7G1Xy}M]&_\u0002{RS\"\tpuU]'28v[\u0006*\nhj\rGL";
        objectArray[59] = " |bg\"\u007fzq+g\u001b\u00db\u00102dr `)~64w\u0007!>%5|>mlcb\u001b6o9=n vr~2\u000e";
        objectArray[60] = "\u00023^ \u0015P\u00006\bgrH\u0003 \u0005\u007f\u001ezR`U&r\u001c\u0011f\u0001xI\\\f!\u000e\u0018";
        objectArray[61] = "z$w\u00166}(.v\\Wvxle\f6a`\u0014=\u0018myq/}\u0005*v\u0011";
        objectArray[62] = "]\u0007z\u000bl\f\u0007\n3\u000bU\u039dm\u0000!\u00026EV\u001c>\u0006<";
        objectArray[63] = "\u000fU\u001f ])\u0006\u0012\u0019%27\u000e\u0013\u0018._M\bX\u0002-S-ZR\u0003g2|\u001cR\u001d<\t<\u0001\u0015\u0012\\Y}\u0018\u0019\u0018<\u000bw\u0019Sy";
        objectArray[64] = "Yu\u0013k\u00108R0\u001b,i\u0002sG2\u000b>\u0015pY:\u001f&\u00047`\f7Q0FkI?\u0016";
        objectArray[65] = "+[\u0017i\u0003\u0010yQ\u0016#b\b'\u0010\rd\u0003\u0017&k]gX\u0014 P\u001dz\u001f\u001b@";
        objectArray[66] = "cwQ_[jhj\\Mbf`{,\u0005\u001d3ig\u0017E\u0000tf\u0007";
        objectArray[67] = "E3l%\u001a\u000f\u001f>%%#+us)t\u0018\u0015\t,>!L";
        objectArray[68] = "\u0005\u000f%A4lQ\b9EW\u01f9:\u000e7\u0006l\u007fFQ S8\u001d\u0000Q%\u00041%PMsEW";
        objectArray[69] = "\u0006hu1)G\u001fv&iES\u0011eEm?T\u0011iQ}+F\u0011c\u001b1:\u0012\u0018y q'U\u0017\u0019`n*Y\u0004hf>(\u0012|#{l\u007fNDsg:>(";
        objectArray[70] = "[\u001e:\fx\u0003RY<\t\u0017\fMN5\fzg\u0006\\f\u0014w\\FA!\u001b\u0017\f\u0007X-\u0011w^\rYgp";
        objectArray[71] = "\u001a\bqQ\u00028M\u0002cR~\u0510&\u0017'K\u001f(\u001b\u0010 Z\f";
        objectArray[72] = "\b.\u000b$/\u0012\u00110X|C\u0006\u001f#=t;\u0010\u0016>\u0003xC\u001bC8Te!@\u001e3\u0017\u0015y\u001d\u001ee\u0003-)\u0001H$e";
        objectArray[73] = "$!\u001diTAd?\b4e\\\u001a-\f8\u0017A+;[me\u0002w5\u0013cT\u0014 `a";
        objectArray[74] = "Z\u000bM\u007f!d\u0000\u0006\u0004\u007f\u0018\u02a5jK\b.#~\u0016\u0014\u001f{w\u001cP\u0014\u001a,~$\u0000\bLm\u0018";
        objectArray[75] = "\u001e!P7b2\u0007?\u0003o\u000e&\t,c`o3\u0003*[\u0006|0\u000e\"\u000f7jg[PBkw-\b*T931dj^j4;\\:B<u]";
        objectArray[76] = "N\rO,snC\u0010Gm\u0012:E\rEz~\b\u0011K\u001e!\u0012nWKA}).J\fN\u001d# \u0012\u0015E&c=U\u001a%'r3\u0012\u0017\u001dwneSq";
        objectArray[77] = "\u0003\r7v*=W\n+rI\u054d<\f%1r.@S2d&L";
        objectArray[78] = "\b\u0005~/t>\u0007\u0003y0\u0006\u0016)|\n\u0005\\R\b\u0005~/t>\u0007\u0003y0";
        objectArray[79] = "^z\u000f\u001ceA\u0004wF\u001c\\Tn4KO8YUtV\b79TeXO:\u0001\u0004y\u000e\u000e\\";
        objectArray[80] = "<oanM9&o91, !+bi@\u0012ui<5,!>hp6F7vgi\u000e\\:/3maFz0h\u00024L)v1:dP\u007f7W";
        objectArray[81] = ":Rb\u001cD8`_+\u001c}\u01fb\nFi\u000e\f!j\u0014c\u000fF";
        objectArray[82] = ":-Po~,!aPsF0?(]dF='![-7&k!G\u0015";
        objectArray[83] = "W\u0007q=7:\r\n8=\u000e\u0131gB*84$_\u00126nuB";
        objectArray[84] = "<0\u0012'O=%.A\u007f#9\"&\u0007{#h&-Fp\u001b8:{\u0007\u0016";
        objectArray[85] = "p\\CS0{*Q\nS\t\u044d@G\n\u0005{;*QB\nb\u0003q\\B^i81A\u0005Q\t9 OB\\1i<\u0019\u0003:";
        objectArray[86] = "Z\rFQE#\u001aHZU?%\f\u000b[RS\u0017]L\u0001\b?|\u001a\u0011\u0002NQ{\u001a\fZ5\u0005 \rM]\rU<[\f;";
        objectArray[87] = "A\u001a\b/(8X\u0004[wD,V\u0017'x(:K!\u001bp*:Ak\u001dp+&C\u001a\u001b )m;\u0016\u000fy<h\u0007\u0010\u0003p5W\u0001\u000b\n$\"oQ\u0017\\eD";
        objectArray[88] = ".kHo\t\ftf\u0001o0\u001d\u001e}\u0003wKDfz\u001d<]twd\u0002}\u0000\fpzIk0";
        objectArray[89] = "+[,9,\u0014=\u0013# \u0014\u001b\"Us,x)p\u0010-p%~6Xiu$\u001f Ha;\u0014";
        objectArray[90] = "*zUa60xpT+W>%+V\u0010<`:;Opnj;q.";
        objectArray[91] = "M\u0014\u00115sy[CDG&%Y\u0016\u0007'By@C\u001f'y9]\u0004\u0010G";
        objectArray[92] = "`,)ZB'y=)\u0012./o+r\u0004B\u001d8m,S\u0015Jn8)[I7l=\u007f\u001c.";
        objectArray[93] = "`pn8~\u00047z|;\u0002\u0108\\s:%fUfbmhrj";
        objectArray[94] = "3\u000f}=[54\u00116+k$6\u0013W;\u00135 \u0012w=\u0006!Z\u0016|7\u0010}\"\u0011b|\u0006M`\u001f`|\ru0\u00036=k";
        objectArray[95] = "\u0007pCvqZ\u0004{\u000fyN\u001f\u0001{Tb\"#\u001cz^g/\u000b\u0005rrm\"\u000f\tUNe \u000f\u0003\u001fX;5\u0013\u0018\u007f\n14Yyd]d?\u001a\bb\rftb";
        objectArray[96] = "\u0010|s<\"F\u0001+>(\u001d\u023aa30fb\u000e\u001b?j\"\"|\u0013;i(\"\f\\;b7\u001d";
        objectArray[97] = "wF\u000f\u0013\u0010\u001b L\u001d\u0010l\u03bdK\b\u0014\u001a\f\t%_\u001e\b\u000f";
        objectArray[98] = "M`\u0019\"rD[(\u0016;JKDnF7&y\u0012*\u001cou.\u0010*X,2BSt_i*.";
        objectArray[99] = "up\n\\\u001efmw[\u0002&nm'\tGK^~/\u0018_K\u007f\u0017$\u001b_\u001e|f/^WY\u0005y1\u0004\u0003_trt\fD&e(s\u0003IJj.t\u001c;F:.)\u0012WI<)6`\nY?s*[JDx|J\u0000FW\u007f/;\u001b\nWc\u0017)\u0012PJt,q\u0003AY\u0005";
        objectArray[100] = "YbV%>\u001e\u0003o\u001f%\u0007\u0251iy\u001fsu^\u0003oW|lf\roR>?\f\u001b']'\u0007\\\tqW*?\f\u0015'\u0016L";
        objectArray[101] = "xd;`kgywl`V%jz\nn91ck:\ti ?=4u67jiV362=`nc*d|\u0006";
        objectArray[102] = "\u0010\u0000N2\u00014B\nOx`,\u0006L{'\u0007=\u00070\u0004~\u001co\u001c\tH,Z8{[\u00058\u00115\u001b\t\u000f9[T";
        objectArray[103] = "Ej@l:|OoVnKxEi__&c^lTn\u0017t~|^\u007f6iO\u0011\u0017;5oZ}Te2*B\u0011\u0017;5oZ}Te2*B\u0011\u001f|qwB*_a6x\" Q9/s\u0019`L~ \u0013\u0013n\u0014g+(SsShK\"]+Jcpb@lE\u0003zl\u0018uN8:q_z.24)Fq\u0015r)nI\u0011\u001f|qwB*_a6x\"+Noqu\u001a{R90\u0013";
        objectArray[104] = ";_$B3U3QfL_l^[g\u0014nW<\u0000:\u001f-";
        objectArray[105] = "G{p&I\u0011\u001dv9&p\u03bbwb7%A\bFo*-\u0000";
        objectArray[106] = "6bE~\u00026.e\u0014 :>.5FeW\u001e3=Jp\\9\u0019>D~V8.XHbT:%7BgB8T";
        objectArray[107] = "@}3RGI\u0012w2\u0018&@P\u0017%JJnM)9i[GE 2#M\u0019P<)C\u001f\u0013QvH";
        objectArray[108] = "$S#SZ\u001c2\u001b,Jb\u0018!LxM5O|\u0011%!S\tzE|\u001a\u0013\u0014=J";
        objectArray[109] = "i@{\u0010v\u0011cEm\u0012\u0007\u0015tV|\u0003j$c]y\u0012}&g@n\u007f~@|Jq\u001di@dY\u0015\u0006v\u00040\u000bt\u0010f\f~;o\u0018m\u000ejAj\u0019;\f\u000eBd\u00059NoTt\rw~nFd\u0005?\u000fu\nd\u0019\u0007\u0004\u007fU$\u0013h\u001da\u0006|\u007f";
        objectArray[110] = "\t['g/8\u000b^q H \bH|8$\u0012Y\t$aHt\u001a\u000ex?s4\u0007Iw_";
        objectArray[111] = "^\u00121\u000f\u00069\t\u0018#\fz\u057bb^g\u0013B<\u001a\u0019 \u001fC";
        objectArray[112] = "5\u0002t\u0005\n\u0004,\u001c']f\u0001.\u0015vh\u000b\u001b3\u000e`Yf\u0019\"\u0019h\u0005W\u000fuL\u001aM\u0017\u0011qC{[\u0007\u0019?syF\r\u0007>H!W\u001c\u0014OIzX\\\rw\u0019f\u000e\u001dk";
        objectArray[113] = "K_\u0012KO;@B\u001fYv XS1M\u001db%A\u001f]\u001daFJ\u0002P\u000fX";
        objectArray[114] = "wK|JLw-F5Ju\u0426G\u00058\u0019\u0011o|E%^\u001e";
        objectArray[115] = "j-7z^z8'60?bff-w^}g\u001d}t\u0005~a&=iBq\u0001v|pN{a$vq\u0004\u001a";
        objectArray[116] = "vV\u0001mA\u000b,[Hmx\u04b7F\u0018E>\u001c\u0013}XXy\u0013s|IV>\u001eK,U\u0000\u007fx";
        objectArray[117] = "\u0007m\u00033\u001fnUg\u0002y~t\u00018\u0011#\u0018o\n2xs\u00014\b=C3\u001cs\u0007]";
        objectArray[118] = "Lf\u0017 \"kUxDxNhL~\u0006P(h[g\u0014}N5I-\u001dquuTj\u0012\u0011\u007f{\fs\u0019*?fK|y 1>RwB`,y]\u0017Hnt`V,\bs3o6-\u0019}tb\u000e}\u0005+5\u0004";
        objectArray[119] = "(qe\u001f1v>9j\u0006\tr-n>\u0001^%p3`m8cvg:Vx~1h";
        objectArray[120] = "!H($`Q{Ea$Y\u0271\u0011]v77\u0018*Nh2>)+W\u007fw?\u0011{K)6Y";
        objectArray[121] = "I`q\u0002[T\u0013m8\u0002b\u04c5y 4SYN\u0005\u007f#\u0006\r,";
        objectArray[122] = "\u001c\u0018\u000e|Q1\u001a\u0014\u0007unc\u0000\u001c\rh97^JV?np\b\u0016\u0011;Rv\u0004\u001f\u0018";
        objectArray[123] = "cO\u000bznb9BBzW\u04b0S[\u0000h&{3\t\nil";
        objectArray[124] = "\u0006u\u0015f\u001f!\u000bh\u001d'~u\ru\u001f0\u0012G_0AlO\u0010\u0019x\u0005iNq\u000fh\r'~";
        objectArray[125] = "ej\u0017T,6yu\u0013^\u001dhpv\u0017PqZ\"3N\u000f%\r'j\u001b\r{5wvML\u001d";
        objectArray[126] = "\u0006S]PZs\\^\u0014Pc\u053e6\u0013\u0018\u0001XiJL\u000fT\f\u000b";
        objectArray[127] = "B3\nY8$\u0018>CY\u0001\u02c5r(C\u000fsd\u0018>\u000b\u0000j\\\u0016>\u000eB96\u0000v\u0001[\u0001mO0\nW8!\u001dv]00a\u000ewV\t|3H 1\na0H*\tZ}f\tL";
        objectArray[128] = "*\u000eN'd@5\u0017@WsQ0\u0019EWlF \f\u000efz\u0011u~\u00069yGzDP:|MJD_;$Mr\u0014Cme+";
        objectArray[129] = "9'\u0011\u0019\fg 6\u0011Q`o6 JG\f]ba\u0010\u001a`n)cX\u0018\nxalA ";
        objectArray[130] = ".U\u0018\t\u0004\u001atXQ\t=\u014a\u001eL_\n\f\u0003/AB\u0002M";
        objectArray[131] = "\"\u001ao\u0002OS-Ge\b2C.\u0007I\u0014LM(\u0016\u0005\u001b\bF$Cf\u0003\u000f\u0017z{";
        objectArray[132] = "}\u001bS#0^/\u0011RiQUrFA(QU&PY31\u0007,Q\u0013R";
        objectArray[133] = "%\u0013jB\u0013\u00139\fnH\"M0\u000fjFN\u007fbJ3\u0019\u0018(#Nv\u001d_\u0010dBgX\"T0\nzMXBbNf!";
        objectArray[134] = "\nk\r;$2PfD;\u001d\u0100:wD9q;\u0001/U(b";
        objectArray[135] = "\u001bm\u001b\u0003m\u0018\u001elM\u0001\t\u000f\u0004r\r\u0002\t\u0018\u0006`\u0001\u0017s\u001d\u00076\u0003s";
        objectArray[136] = "\u000e@\"\u00065&\u0006N`\bY\u050ak\\?G$kS_4\u000b+";
        objectArray[137] = "<\u000b\u000fU`\u001d>\u000eY\u0012\u0007\u0005=\u0018T\nk7lY\fW\u0007Q/^P\r<\u00112\u0019_m";
        objectArray[138] = "R\b/\u0001TVQ\u0003c\u000ek\u0013T\u00038\u0015\u0007/I\u00022\u0010\n\u0007P\n\u0001\u0011\u0011\u0012A\u0017\u0015\u0001\u0005\u0000A\u001d_\u0017[\u0015]\u0006?EQ\u0014\u0017g$\u0012\u0004\u001fT\u0016\"B\u0006T,";
        objectArray[139] = "\u0002\u0005\n\u0004\u0003d\u0003\u0016]\u0004><\u0006;\u0000\u0002Q9\u0010\u000bgR@eF\u0005\u001b\rW0\u0012g";
        objectArray[140] = "!\u001e#1\u001d;{\u0013j1$\u01fb\u0011Pgb@#*\u0010z%O";
        Object[] objectArray2 = objectArray;
        objectArray[141] = "y\u0017Iso4u\u0010\u001cf^3q}\u0010feov\u0010\twe'";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RenderImpl7.a(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                RenderImpl7.h[n] = clazz = Class.forName(i[n]);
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
        Field field = RenderImpl7.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RenderImpl7.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RenderImpl7.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = RenderImpl7.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RenderImpl7.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RenderImpl7.a(clazz3, string2, clazz2)) != null) {
                    RenderImpl7.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RenderImpl7.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RenderImpl7.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RenderImpl7.b(1485190530825924L, 0L);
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
        Method method = RenderImpl7.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RenderImpl7.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RenderImpl7.a(l, l2);
        Object object = h[n];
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
                clazz3 = RenderImpl7.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RenderImpl7.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RenderImpl7.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RenderImpl7.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RenderImpl7.b(1485190530825924L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RenderImpl7.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RenderImpl7.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RenderImpl7.b(1485190530825924L, 0L);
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
            if (c == '\u00e7' || c == '\u00fb' || c == 'N' || c == 'n') {
                field = RenderImpl7.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e7' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fb' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'N' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RenderImpl7.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'C' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RenderImpl7.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/RenderImpl7" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RenderImpl7.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RenderImpl7.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(RenderImpl7.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

