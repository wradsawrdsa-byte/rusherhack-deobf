/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_10017
 *  net.minecraft.class_10042
 *  net.minecraft.class_11239
 *  net.minecraft.class_11246
 *  net.minecraft.class_11256
 *  net.minecraft.class_1297
 *  net.minecraft.class_1309
 *  net.minecraft.class_151
 *  net.minecraft.class_310
 *  net.minecraft.class_332
 *  net.minecraft.class_332$class_8214
 *  net.minecraft.class_4050
 *  net.minecraft.class_4597$class_4598
 *  net.minecraft.class_897
 *  net.minecraft.class_898
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 *  org.joml.Vector3f
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_10017;
import net.minecraft.class_10042;
import net.minecraft.class_11239;
import net.minecraft.class_11246;
import net.minecraft.class_11256;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4050;
import net.minecraft.class_4597;
import net.minecraft.class_897;
import net.minecraft.class_898;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.render.IMixinGameRenderer;
import org.rusherhack.client.api.accessors.render.IMixinGuiGraphics;
import org.rusherhack.client.api.accessors.render.IMixinGuiRenderer;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.ResizeableHudElement;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.impl.events.game.ϗ;
import org.rusherhack.client.impl.render.ԡ;
import org.rusherhack.client.impl.w_0;
import org.rusherhack.client.impl.Ƙ;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;

public final class Х
extends ResizeableHudElement {
    private final BooleanSetting Ϗ;
    private double Ƕ;
    private double Ɨ;
    public static boolean Ǵ;
    private static Setting[] ŏ;
    private static final Map p;

    static {
        p = new HashMap(13);
        Х.ԑ(null);
        Ǵ = 5 >> 3;
    }

    public static void χ(class_332 class_3322, int n, int n2, int n3, int n4, int n5, float f, float f2, float f3, class_1309 class_13092) {
        int n6;
        class_332 class_3323 = class_3322;
        float f4 = (float)(n + n3) / 2.0f;
        float f5 = (float)(n2 + n4) / 2.0f;
        f2 = (float)Math.atan((f4 - f2) / 40.0f);
        Setting[] settingArray = Х.ʊ();
        f3 = (float)Math.atan((f5 - f3) / 40.0f);
        Quaternionf quaternionf = new Quaternionf();
        Quaternionf quaternionf2 = Quaternionf.rotateZ((float)((float)Math.PI));
        Quaternionf quaternionf3 = new Quaternionf();
        Quaternionf quaternionf4 = Quaternionf.rotateX((float)(f3 * 20.0f * ((float)Math.PI / 180)));
        Quaternionf quaternionf5 = quaternionf2;
        Quaternionf quaternionf6 = Quaternionf.mul((Quaternionfc)((Quaternionfc)quaternionf4));
        class_310 class_3102 = Globals.mc;
        class_898 class_8982 = class_310.method_1561();
        class_897 class_8972 = class_898.method_3953((class_1297)((class_1297)class_13092));
        float f6 = 1.0f;
        ((class_10017)(class_13092 = class_897.method_62425((class_1297)((class_1297)class_13092), (float)f6))).field_61820 = n6 = 0xF000F0;
        List list = ((class_10017)(class_13092 = class_897.method_62425((class_1297)((class_1297)class_13092), (float)f6))).field_61823;
        List.clear();
        List list2 = list;
        ((class_10017)(5 >> 3)).field_61821 = (int)list2;
        if (class_13092 instanceof class_10042) {
            float f7;
            float f8;
            float f9;
            float f10;
            float f11;
            class_3322 = (class_10042)class_13092;
            ((class_10042)class_3322).field_53446 = f11 = 180.0f + f2 * 20.0f;
            ((class_10042)class_3322).field_53447 = f10 = f2 * 20.0f;
            if (((class_10042)class_3322).field_53465 != class_4050.field_18077) {
                float f12;
                v8 = class_3322;
                ((class_10042)class_3322).field_53448 = f12 = -f3 * 20.0f;
            } else {
                float f13;
                v8 = class_3322;
                ((class_10042)class_3322).field_53448 = f13 = 0.0f;
            }
            class_332 class_3324 = class_3322;
            ((class_10042)v8).field_53329 = f9 = ((class_10042)class_3324).field_53329 / ((class_10042)class_3324).field_53453;
            ((class_10042)class_3322).field_53330 = f8 = ((class_10042)class_3322).field_53330 / ((class_10042)class_3322).field_53453;
            ((class_10042)class_3322).field_53453 = f7 = 1.0f;
        }
        class_3322 = new Vector3f(0.0f, ((class_10017)class_13092).field_53330 / 2.0f + f, 0.0f);
        int n7 = n4 + 50;
        int n8 = n3 + 50;
        int n9 = n2 - 50;
        int n10 = n - 50;
        Quaternionf quaternionf7 = quaternionf4;
        Quaternionf quaternionf8 = quaternionf2;
        class_332 class_3325 = class_3322;
        float f14 = n5;
        class_1309 class_13093 = class_13092;
        Х.Ԛ(class_3323, (class_10017)class_13093, f14, (Vector3f)class_3325, quaternionf8, quaternionf7, n10, n9, n8, n7);
    }

    @Subscribe
    private void ȱ(ϗ object) {
        double d2;
        double d3;
        Х х = object2;
        Object object2 = object;
        object = х;
        Object object3 = object2;
        Object object4 = object3;
        Object object5 = object3;
        double d4 = ϗ.Ȭ() / 360.0;
        double d5 = ϗ.Ԡ() / 360.0;
        Object object6 = object;
        ((Х)object6).Ƕ = d3 = MathUtils.clamp(((Х)object6).Ƕ + d5, -2.0, 2.0);
        ((Х)object6).Ɨ = d2 = MathUtils.clamp(((Х)object6).Ɨ + d4, -2.0, 2.0);
    }

    @Override
    public double getHeight() {
        return 70.0;
    }

    private static void Ԛ(class_332 object, class_10017 class_100172, float f, Vector3f vector3f, Quaternionf quaternionf, Quaternionf quaternionf2, int n, int n2, int n3, int n4) {
        w_0 w_02;
        class_332 class_3322 = object;
        Х.Ӑ();
        object = (IMixinGuiGraphics)class_3322;
        IMixinGuiGraphics iMixinGuiGraphics = object;
        class_11246 class_112462 = IMixinGuiGraphics.getGuiRenderState();
        w_0 w_03 = w_02;
        w_0 w_04 = w_02;
        vector3f((class_10017)quaternionf, (Vector3f)quaternionf2, (Quaternionf)n, (Quaternionf)n2, n3, n4, (int)f, (int)object, (float)IMixinGuiGraphics.getScissorStack(), class_332.class_8214.method_70863());
        class_11246.method_70922((class_11256)((class_11256)class_100172));
    }

    @Override
    public double getWidth() {
        return 50.0;
    }

    public Х() {
        double d2;
        double d3;
        Х х = this;
        int n = 3 >> 1;
        Х х2 = х;
        Х х3 = this;
        super(BindManagerBase.$("#'\t'\f"));
        Х х4 = this;
        х4.Ϗ = new BooleanSetting(ԡ.Ǥ("s7G/T*Q"), (3 ^ 3) != 0);
        х3.Ɨ = d3 = 0.0;
        х3.Ƕ = d2 = 0.0;
        HudElement.setDescription(BindManagerBase.$(":b\b/.'\tb\r'\t1-b$[6'[2#'\t"));
        Setting[] settingArray = new Setting[х];
        settingArray[3 ^ 3] = this.Ϗ;
        IFeatureConfigurable.registerSettings(settingArray);
    }

    private static void Ӑ() {
        Ƙ ƙ2;
        Map<Class<class_11256>, class_11239<?>> map;
        IMixinGuiRenderer iMixinGuiRenderer;
        IMixinGameRenderer iMixinGameRenderer = (IMixinGameRenderer)Globals.mc.field_1773;
        IMixinGuiRenderer iMixinGuiRenderer2 = iMixinGuiRenderer = (IMixinGuiRenderer)IMixinGameRenderer.getGuiRenderer();
        Map<Class<class_11256>, class_11239<?>> map2 = map = IMixinGuiRenderer.getPictureInPictureRenderers();
        if (Map.containsKey(w_0.class)) {
            return;
        }
        map = new HashMap(map);
        Map<Class<class_11256>, class_11239<?>> map3 = map;
        Class<w_0> clazz = w_0.class;
        Ƙ ƙ3 = ƙ2;
        IMixinGuiRenderer.getBufferSource()((class_4597.class_4598)Globals.mc, class_310.method_1561());
        IMixinGuiRenderer iMixinGuiRenderer3 = Map.put(ƙ2, iMixinGuiRenderer);
        IMixinGuiRenderer.setPictureInPictureRenderers(map);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void renderContent(RenderContext var1, double var2, double var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl75 : ALOAD_1 - null : trying to set 2 previously set to 6
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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

    public static void ԑ(Setting[] settingArray) {
        ŏ = settingArray;
    }

    public static Setting[] ʊ() {
        return ŏ;
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static String e(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c2;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c2 = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c2 = (char)(c2 | (char)(n3 & 0x3F));
                cArray[n++] = c2;
                continue;
            }
            if (i >= n2 - 2) continue;
            c2 = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F));
            cArray[n++] = c2;
        }
        return new String(cArray, 0, n);
    }
}

