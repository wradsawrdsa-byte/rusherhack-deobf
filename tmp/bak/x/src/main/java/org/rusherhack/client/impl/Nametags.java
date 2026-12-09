/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.LinkedListMultimap
 *  com.google.common.collect.Lists
 *  it.unimi.dsi.fastutil.objects.Object2IntMap$Entry
 *  org.joml.Matrix3x2fStack
 */
package org.rusherhack.client.impl;

import com.google.common.collect.LinkedListMultimap;
import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_124;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_1887;
import net.minecraft.class_1893;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_332;
import net.minecraft.class_6880;
import net.minecraft.class_9304;
import net.minecraft.class_9334;
import net.minecraft.class_9636;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.render.EventRenderEntity$Nametag;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.Rusherhack$60;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$174;
import org.rusherhack.client.impl.Rusherhack$249;
import org.rusherhack.client.impl.Rusherhack$280;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.Zoom;
import org.rusherhack.client.impl.NullSettingImpl;
import org.rusherhack.client.impl.render.FontRendererImpl2;
import org.rusherhack.client.impl.field337;
import org.rusherhack.client.impl.field403;
import org.rusherhack.client.impl.string118;
import org.rusherhack.client.impl.field543;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class Nametags
extends ToggleableModule {
    private final BooleanSetting field92;
    private final EnumSetting<Rusherhack$174> string131;
    private final NumberSetting<Float> field448;
    private final NumberSetting<Float> field443;
    private final BooleanSetting invoke78;
    private final BooleanSetting field589;
    private final BooleanSetting invoke132;
    private final BooleanSetting field74;
    private final BooleanSetting string135;
    private final BooleanSetting invoke84;
    private final EnumSetting<Rusherhack$280> decrypt9;
    private final BooleanSetting invoke38;
    private final ColorSetting invoke77;
    private final EnumSetting<Rusherhack$280> string91;
    private final class_124[] field215;
    private final NumberSetting<Float> field46;
    private final BooleanSetting field216;
    private final BooleanSetting A;
    private final BooleanSetting field135;
    private final ColorSetting field534;
    private final BooleanSetting string10;
    private final NumberSetting<Float> invoke86;
    private final BooleanSetting field429;
    private final EnumSetting<Rusherhack$249> invoke28;
    private final ColorSetting field198;
    private final EnumSetting<Rusherhack$280> field394;
    private final ColorSetting string144;
    private final NumberSetting<Float> string150;
    private final BooleanSetting invoke33;
    private final NumberSetting<Float> field170;
    private final BooleanSetting field130;
    private final BooleanSetting field172;
    private final BooleanSetting field97;
    private final NullSettingImpl field523;
    private final BooleanSetting field506;
    private final NumberSetting<Integer> string58;
    private final BooleanSetting field70;
    private final BooleanSetting invoke72;
    private final BooleanSetting field42;
    private final BooleanSetting field383;
    private final NumberSetting<Double> method28;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    private void r(class_1297 object, IRenderer2D iRenderer2D, IFontRenderer iFontRenderer, class_332 class_3322) {
        block18: {
            Object object2;
            double d;
            Object object3;
            long l;
            block17: {
                String string;
                block15: {
                    block16: {
                        Object object4;
                        block14: {
                            boolean bl;
                            block12: {
                                block13: {
                                    l = a ^ 0x4026C0DF782AL;
                                    Nametags module_2AAF25 = object3;
                                    object3 = object;
                                    object = module_2AAF25;
                                    d = 0.0;
                                    string = field337.field608();
                                    try {
                                        bl = (Boolean)((Setting)((Object)Nametags.e("\u00c6", (Object)object, (long)6594494246472254942L, (long)l))).getValue();
                                        if (string == null) break block12;
                                        if (!bl) break block13;
                                    }
                                    catch (MatchException matchException) {
                                        throw Nametags.e("\u00ec", (Object)matchException, (long)6624230534206974568L, (long)l);
                                    }
                                    d += Nametags.e("\u00d0", (Object)object, (Object)object3, (Object)iRenderer2D, (Object)iFontRenderer, (double)d, (long)6628484530213708158L, (long)l);
                                }
                                try {
                                    object4 = object3;
                                    if (string == null) break block14;
                                    bl = object4 instanceof class_1309;
                                }
                                catch (MatchException matchException) {
                                    throw Nametags.e("\u00ec", (Object)matchException, (long)6624230534206974568L, (long)l);
                                }
                            }
                            if (!bl) break block18;
                            object4 = object3;
                        }
                        object3 = (class_1309)object4;
                        try {
                            object2 = (Boolean)((Setting)((Object)Nametags.e("\u00c6", (Object)object, (long)6620693549744496084L, (long)l))).getValue();
                            if (string == null) break block15;
                            if (!object2) break block16;
                        }
                        catch (MatchException matchException) {
                            throw Nametags.e("\u00ec", (Object)matchException, (long)6624230534206974568L, (long)l);
                        }
                        d += Nametags.e("\u00d0", (Object)object, (Object)object3, (Object)iRenderer2D, (Object)iFontRenderer, (Object)class_3322, (double)d, (long)6626189719829386821L, (long)l);
                    }
                    object2 = (Boolean)((Setting)((Object)Nametags.e("\u00c6", (Object)object, (long)6629036052539862449L, (long)l))).getValue();
                }
                try {
                    try {
                        if (string == null) break block17;
                        if (!object2) break block18;
                    }
                    catch (MatchException matchException) {
                        throw Nametags.e("\u00ec", (Object)matchException, (long)6624230534206974568L, (long)l);
                    }
                    object2 = Nametags.e("\u00d0", (Object)Nametags.e("\u00d0", (Object)object3, (long)6627803465247269308L, (long)l), (long)6598295547210308284L, (long)l);
                }
                catch (MatchException matchException) {
                    throw Nametags.e("\u00ec", (Object)matchException, (long)6624230534206974568L, (long)l);
                }
            }
            if (!object2) {
                iRenderer2D = class_3322.method_51448();
                float f = ((Float)((Setting)((Object)Nametags.e("\u00c6", (Object)object, (long)6625074614265524134L, (long)l))).getValue()).floatValue();
                IFontRenderer iFontRenderer2 = iFontRenderer;
                double d2 = iFontRenderer2.getFontHeight();
                object3 = Nametags.e("\u00d0", (Object)Nametags.e("\u00d0", (Object)object3, (long)6627803465247269308L, (long)l), (long)6622932140260742090L, (long)l).getString();
                double d3 = iFontRenderer2.getStringWidth((String)object3);
                iRenderer2D.pushMatrix();
                iRenderer2D.translate(0.0f, (float)(-d));
                float f2 = f;
                iRenderer2D.scale(f2, f2);
                iFontRenderer.drawString((String)object3, -(d3 / 2.0), -d2, (int)((String)-1));
                iRenderer2D.popMatrix();
                d += d2 * (double)f + 1.0;
            }
        }
    }

    /*
     * Exception decompiling
     */
    private String[] field414(class_1297 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Nonsensical loop would be emitted - failure
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:438)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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

    private double field429(class_1309 object, IRenderer2D object2, IFontRenderer iFontRenderer, class_332 class_3322, double d) {
        Object object3;
        block89: {
            reference var14_23;
            block90: {
                reference var14_22;
                String string;
                double d2;
                long l;
                block75: {
                    int n;
                    int n2;
                    Object object4;
                    boolean bl;
                    Matrix3x2fStack matrix3x2fStack;
                    block73: {
                        Object object5;
                        block91: {
                            int n3;
                            block72: {
                                Object object6;
                                boolean bl2;
                                block70: {
                                    block71: {
                                        block66: {
                                            Object object7;
                                            block69: {
                                                block67: {
                                                    Object object8;
                                                    block68: {
                                                        block64: {
                                                            block65: {
                                                                l = a ^ 0x40BC30B1BBC3L;
                                                                Nametags module_2AAF25 = matrix3x2fStack;
                                                                matrix3x2fStack = object;
                                                                object = module_2AAF25;
                                                                object2 = (Rusherhack$249)((Object)((Setting)((Object)Nametags.e("\u00c6", (Object)object, (long)-7488976289749089773L, (long)l))).getValue());
                                                                bl = (Boolean)((Setting)((Object)Nametags.e("\u00c6", (Object)object, (long)-7493549993281521202L, (long)l))).getValue();
                                                                d2 = iFontRenderer.getFontHeight() * (double)((Float)((Setting)((Object)Nametags.e("\u00c6", (Object)object, (long)-7484365797278883245L, (long)l))).getValue()).floatValue() + 1.0;
                                                                object4 = LinkedListMultimap.create();
                                                                string = field337.field608();
                                                                try {
                                                                    bl2 = (Boolean)((Setting)((Object)Nametags.e("\u00c6", (Object)object, (long)-7488064435964213950L, (long)l))).getValue();
                                                                    if (string == null) break block64;
                                                                    if (!bl2) break block65;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw Nametags.e("\u00ec", (Object)matchException, (long)-7492584569491871359L, (long)l);
                                                                }
                                                                CallSite object62 = Nametags.e("\u00d0", (Object)matrix3x2fStack, (long)-7488447450474847659L, (long)l);
                                                                Nametags.e("\u00d0", (Object)object, (Object)object4, (Object)object62, (long)-7485449384075945799L, (long)l);
                                                            }
                                                            bl2 = (Boolean)((Setting)((Object)Nametags.e("\u00c6", (Object)object, (long)-7482741121267769060L, (long)l))).getValue();
                                                        }
                                                        try {
                                                            try {
                                                                try {
                                                                    if (string == null) break block66;
                                                                    if (bl2) {
                                                                    }
                                                                    break block67;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw Nametags.e("\u00ec", (Object)matchException, (long)-7492584569491871359L, (long)l);
                                                                }
                                                                if (((Boolean)((Setting)((Object)Nametags.e("\u00c6", (Object)object, (long)-7491300055491057941L, (long)l))).getValue()).booleanValue()) break block68;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw Nametags.e("\u00ec", (Object)matchException, (long)-7492584569491871359L, (long)l);
                                                            }
                                                            object8 = Nametags.e("\u00ec", (Object)matrix3x2fStack, (long)-7461404050132484881L, (long)l);
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw Nametags.e("\u00ec", (Object)matchException, (long)-7492584569491871359L, (long)l);
                                                        }
                                                    }
                                                    object8 = Lists.reverse((List)((List)((Object)Nametags.e("\u00ec", (Object)matrix3x2fStack, (long)-7461404050132484881L, (long)l))));
                                                    Iterator n4 = object8.iterator();
                                                    object7 = n4;
                                                    while (true) {
                                                        if (!object7.hasNext()) break;
                                                        object6 = (class_1799)n4.next();
                                                        try {
                                                            object7 = n4;
                                                            Nametags.e("\u00d0", (Object)object, (Object)object4, (Object)object6, (long)-7485449384075945799L, (long)l);
                                                            if (string != null) {
                                                                continue;
                                                            }
                                                            break block69;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw Nametags.e("\u00ec", (Object)matchException, (long)-7492584569491871359L, (long)l);
                                                        }
                                                    }
                                                }
                                                object7 = ((Setting)((Object)Nametags.e("\u00c6", (Object)object, (long)-7492220840011039495L, (long)l))).getValue();
                                            }
                                            bl2 = (Boolean)object7;
                                        }
                                        try {
                                            if (string == null) break block70;
                                            if (!bl2) break block71;
                                        }
                                        catch (MatchException matchException) {
                                            throw Nametags.e("\u00ec", (Object)matchException, (long)-7492584569491871359L, (long)l);
                                        }
                                        CallSite callSite = Nametags.e("\u00d0", (Object)matrix3x2fStack, (long)-7491902450069730760L, (long)l);
                                        Nametags.e("\u00d0", (Object)object, (Object)object4, (Object)callSite, (long)-7485449384075945799L, (long)l);
                                    }
                                    bl2 = true;
                                }
                                boolean bl3 = bl2;
                                object6 = object4.keySet().iterator();
                                block49: while (true) {
                                    if (!object6.hasNext()) break block72;
                                    matrix3x2fStack = (class_1799)object6.next();
                                    object5 = Nametags.e("\u00d0", (Object)matrix3x2fStack, (long)-7459972755422848683L, (long)l);
                                    do {
                                        if (object5 != false) continue block49;
                                        object5 = 3 & 4;
                                    } while (string == null);
                                    break;
                                }
                                break block91;
                            }
                            object5 = n3;
                        }
                        try {
                            if (object5 != false) {
                                return 0.0;
                            }
                        }
                        catch (MatchException matchException) {
                            throw Nametags.e("\u00ec", (Object)matchException, (long)-7492584569491871359L, (long)l);
                        }
                        n2 = 0;
                        matrix3x2fStack = object4.values().iterator();
                        while (true) {
                            block74: {
                                int n4;
                                if (!matrix3x2fStack.hasNext()) break;
                                String[] stringArray = (String[])matrix3x2fStack.next();
                                n = (int)((double)stringArray.length * (iFontRenderer.getFontHeight() * (double)((Float)((Setting)((Object)Nametags.e("\u00c6", (Object)object, (long)-7487588308472322867L, (long)l))).getValue()).floatValue()));
                                try {
                                    try {
                                        if (string == null) break block73;
                                        if (string == null) break block74;
                                    }
                                    catch (MatchException matchException) {
                                        throw Nametags.e("\u00ec", (Object)matchException, (long)-7492584569491871359L, (long)l);
                                    }
                                    if (n <= n2) continue;
                                }
                                catch (MatchException matchException) {
                                    throw Nametags.e("\u00ec", (Object)matchException, (long)-7492584569491871359L, (long)l);
                                }
                                int n5 = n2 = n4;
                            }
                            if (string == null) break;
                        }
                        n = object2.equals(string118.ON);
                    }
                    if (n != 0) {
                        n2 -= 16;
                    }
                    matrix3x2fStack = class_3322.method_51448();
                    var14_22 = Nametags.d("x", (int)24797, (long)(0x6C5D748747CDFBC4L ^ l)) + Math.max(n2, 3 & 4);
                    matrix3x2fStack.pushMatrix();
                    matrix3x2fStack.translate(-((float)(object4.size() * 16) / 2.0f), (float)(-d - (double)var14_22));
                    Iterator iterator = object4.entries().iterator();
                    Iterator iterator2 = iterator;
                    block52: while (true) {
                        block85: {
                            CallSite callSite;
                            double d3;
                            double d4;
                            IFontRenderer iFontRenderer2;
                            String string2;
                            block87: {
                                block88: {
                                    Object object9;
                                    block86: {
                                        Object object10;
                                        block84: {
                                            block78: {
                                                block79: {
                                                    Object object11;
                                                    try {
                                                        if (!iterator2.hasNext()) break;
                                                        object11 = iterator.next();
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw Nametags.e("\u00ec", (Object)matchException, (long)-7492584569491871359L, (long)l);
                                                    }
                                                    block53: while (true) {
                                                        float f;
                                                        Matrix3x2fStack matrix3x2fStack2;
                                                        float f2;
                                                        Object object12;
                                                        Object object13;
                                                        class_332 class_3323;
                                                        block92: {
                                                            block77: {
                                                                IFontRenderer iFontRenderer3;
                                                                block76: {
                                                                    object2 = (Map.Entry)object11;
                                                                    object4 = (class_1799)object2.getKey();
                                                                    object3 = Nametags.e("\u00d0", (Object)object4, (long)-7459972755422848683L, (long)l);
                                                                    if (string == null) break block75;
                                                                    try {
                                                                        if (object3) {
                                                                            iterator2 = iterator;
                                                                            matrix3x2fStack.translate(16.0f, 0.0f);
                                                                            continue block52;
                                                                        }
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw Nametags.e("\u00ec", (Object)matchException, (long)-7492584569491871359L, (long)l);
                                                                    }
                                                                    try {
                                                                        try {
                                                                            class_3323 = class_3322;
                                                                            iFontRenderer3 = iFontRenderer;
                                                                            Nametags.e("\u00d0", (Object)class_3322, (Object)object4, (int)(5 >> 3), (int)(3 & 4), (long)-7487139856965216902L, (long)l);
                                                                            if (string == null) break block76;
                                                                            if (!(iFontRenderer3 instanceof FontRendererImpl2)) break block77;
                                                                        }
                                                                        catch (MatchException matchException) {
                                                                            throw Nametags.e("\u00ec", (Object)matchException, (long)-7492584569491871359L, (long)l);
                                                                        }
                                                                        iFontRenderer3 = iFontRenderer;
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw Nametags.e("\u00ec", (Object)matchException, (long)-7492584569491871359L, (long)l);
                                                                    }
                                                                }
                                                                FontRendererImpl2 c_C65B59 = (FontRendererImpl2)iFontRenderer3;
                                                                Object object12 = Nametags.e("\u00d0", (Object)c_C65B59, (long)-7461564706809157469L, (long)l);
                                                                object12 = object4;
                                                                break block92;
                                                            }
                                                            Object object12 = Globals.mc.field_1772;
                                                            object12 = object4;
                                                        }
                                                        try {
                                                            Nametags.e("\u00d0", (Object)class_3323, (Object)object13, (Object)object12, (int)0, (int)(3 ^ 3), (long)-7486239491079745319L, (long)l);
                                                            object10 = (Boolean)((Setting)((Object)Nametags.e("\u00c6", (Object)object, (long)-7485918978949301669L, (long)l))).getValue();
                                                            if (string == null) break block78;
                                                            if (!object10) break block79;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw Nametags.e("\u00ec", (Object)matchException, (long)-7492584569491871359L, (long)l);
                                                        }
                                                        long unused0 = 0x7CC3EC901042AD02L ^ l;
                                                        double d5 = iFontRenderer.getStringWidth("max");
                                                        double d6 = 0.0;
                                                        try {
                                                            Matrix3x2fStack matrix3x2fStack3 = matrix3x2fStack;
                                                            f2 = 0.0f;
                                                            matrix3x2fStack2 = matrix3x2fStack3;
                                                            matrix3x2fStack3.pushMatrix();
                                                            f = ((Object)((Object)((Rusherhack$249)((Object)((Setting)((Object)Nametags.e("\u00c6", (Object)object, (long)-7488976289749089773L, (long)l))).getValue())))).equals(string118.BELOW) ? 16.0f : 0.0f;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw Nametags.e("\u00ec", (Object)matchException, (long)-7492584569491871359L, (long)l);
                                                        }
                                                        matrix3x2fStack2.translate(f2, f);
                                                        matrix3x2fStack.scale(((Float)((Setting)((Object)Nametags.e("\u00c6", (Object)object, (long)-7487588308472322867L, (long)l))).getValue()).floatValue(), ((Float)((Setting)((Object)Nametags.e("\u00c6", (Object)object, (long)-7487588308472322867L, (long)l))).getValue()).floatValue());
                                                        object2 = (String[])object2.getValue();
                                                        n2 = ((String[])object2).length;
                                                        int n6 = 3 >> 2;
                                                        while (n6 < n2) {
                                                            int n7;
                                                            double d7;
                                                            double d8;
                                                            Object object14;
                                                            int n8;
                                                            block82: {
                                                                block83: {
                                                                    int n9;
                                                                    block81: {
                                                                        block80: {
                                                                            Object object15 = object2[n8];
                                                                            object11 = iFontRenderer;
                                                                            long unused1 = 0x531E6588D1F2FB5DL ^ l;
                                                                            n9 = ((String)object15).equals("max");
                                                                            if (string == null) continue block53;
                                                                            try {
                                                                                object14 = object15;
                                                                                if (n9 == 0) break block80;
                                                                                double d7 = d5 / 2.0;
                                                                                d7 = d6;
                                                                                break block81;
                                                                            }
                                                                            catch (MatchException matchException) {
                                                                                throw Nametags.e("\u00ec", (Object)matchException, (long)-7492584569491871359L, (long)l);
                                                                            }
                                                                        }
                                                                        double d7 = 0.0;
                                                                        d7 = d6;
                                                                    }
                                                                    try {
                                                                        try {
                                                                            n7 = n9;
                                                                            if (string == null) break block82;
                                                                            if (n7 != 0) {
                                                                            }
                                                                            break block83;
                                                                        }
                                                                        catch (MatchException matchException) {
                                                                            throw Nametags.e("\u00ec", (Object)matchException, (long)-7492584569491871359L, (long)l);
                                                                        }
                                                                        n7 = ((ColorSetting)((Object)Nametags.e("\u00c6", (Object)object, (long)-7483240591732495115L, (long)l))).getValueRGB();
                                                                        break block82;
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw Nametags.e("\u00ec", (Object)matchException, (long)-7492584569491871359L, (long)l);
                                                                    }
                                                                }
                                                                n7 = -1;
                                                            }
                                                            object11.drawString((String)object14, d8, d7, n7, (boolean)((String)true));
                                                            d6 += iFontRenderer.getFontHeight();
                                                            n6 = ++n8;
                                                        }
                                                        break;
                                                    }
                                                    matrix3x2fStack.popMatrix();
                                                }
                                                object10 = Nametags.e("\u00d0", (Object)object4, (long)-7492886208631805807L, (long)l);
                                            }
                                            try {
                                                try {
                                                    try {
                                                        if (string == null) break block84;
                                                        if (!object10) break block85;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw Nametags.e("\u00ec", (Object)matchException, (long)-7492584569491871359L, (long)l);
                                                    }
                                                    object9 = object;
                                                    if (string != null) {
                                                    }
                                                    break block86;
                                                }
                                                catch (MatchException matchException) {
                                                    throw Nametags.e("\u00ec", (Object)matchException, (long)-7492584569491871359L, (long)l);
                                                }
                                                object10 = (Boolean)((Setting)((Object)Nametags.e("\u00c6", (Object)object9, (long)-7493549993281521202L, (long)l))).getValue();
                                            }
                                            catch (MatchException matchException) {
                                                throw Nametags.e("\u00ec", (Object)matchException, (long)-7492584569491871359L, (long)l);
                                            }
                                        }
                                        if (!object10) break block85;
                                        object9 = object;
                                    }
                                    Matrix3x2fStack matrix3x2fStack4 = matrix3x2fStack;
                                    matrix3x2fStack.pushMatrix();
                                    matrix3x2fStack4.translate(8.0f, 0.0f);
                                    matrix3x2fStack4.scale(((Float)((Setting)((Object)Nametags.e("\u00c6", (Object)object9, (long)-7484365797278883245L, (long)l))).getValue()).floatValue(), ((Float)((Setting)((Object)Nametags.e("\u00c6", (Object)object, (long)-7484365797278883245L, (long)l))).getValue()).floatValue());
                                    int n12 = (int)(Nametags.e("\u00ec", (Object)object4, (long)-7493660529406219325L, (long)l) * 100.0f);
                                    String string3 = n12 + "%";
                                    try {
                                        try {
                                            IFontRenderer iFontRenderer4 = iFontRenderer;
                                            string2 = string3;
                                            iFontRenderer2 = iFontRenderer4;
                                            double d3 = -(iFontRenderer4.getStringWidth(string3) / 2.0);
                                            d3 = -d2;
                                            callSite = Nametags.e("\u00d0", (Object)object4, (long)-7489982010341649737L, (long)l);
                                            if (string == null) break block87;
                                            if (callSite == false) break block88;
                                        }
                                        catch (MatchException matchException) {
                                            throw Nametags.e("\u00ec", (Object)matchException, (long)-7492584569491871359L, (long)l);
                                        }
                                        callSite = Nametags.e("\u00d0", (Object)object4, (long)-7459156703316730238L, (long)l);
                                        break block87;
                                    }
                                    catch (MatchException matchException) {
                                        throw Nametags.e("\u00ec", (Object)matchException, (long)-7492584569491871359L, (long)l);
                                    }
                                }
                                callSite = 65280;
                            }
                            iFontRenderer2.drawString(string2, d4, d3, (int)callSite, (boolean)((String)true));
                            matrix3x2fStack.popMatrix();
                        }
                        matrix3x2fStack.translate(16.0f, 0.0f);
                        iterator2 = iterator;
                    }
                    matrix3x2fStack.popMatrix();
                    object3 = bl;
                }
                try {
                    if (string == null) break block89;
                    if (object3) {
                    }
                    break block90;
                }
                catch (MatchException matchException) {
                    throw Nametags.e("\u00ec", (Object)matchException, (long)-7492584569491871359L, (long)l);
                }
                var14_23 = var14_22 + (int)(d2 * (double)((Float)((Setting)((Object)Nametags.e("\u00c6", (Object)object, (long)-7484365797278883245L, (long)l))).getValue()).floatValue() + 1.0);
            }
            object3 = var14_23;
        }
        return (double)object3;
    }

    /*
     * Exception decompiling
     */
    private double string75(class_1297 var1_1, IRenderer2D var2_2, IFontRenderer var3_3, double var4_4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [9[TRYBLOCK]], but top level block is 26[SWITCH]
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

    @Subscribe
    private void string160(EventRenderEntity$Nametag eventRenderEntity$Nametag) {
        long l = a ^ 0x26F45268EAF3L;
        Nametags module_2AAF25 = class_12972;
        try {
            if (!((Boolean)module_2AAF25.field383.getValue()).booleanValue()) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw Nametags.a(matchException);
        }
        class_1297 class_12972 = eventRenderEntity$Nametag.getEntity();
        try {
            if (module_2AAF25.field523.f(class_12972)) {
                eventRenderEntity$Nametag.setCancelled((3 & 5) != 0);
            }
        }
        catch (MatchException matchException) {
            throw Nametags.a(matchException);
        }
    }

    private class_124 field314(class_1309 object) {
        class_124 class_1242;
        block7: {
            int n;
            long l = a ^ 0x38750873E7D4L;
            Nametags module_2AAF25 = class_124Array;
            class_124[] class_124Array = object;
            object = module_2AAF25;
            double d = class_124Array.method_6032() + class_124Array.method_6067();
            double d2 = class_124Array.method_6063() / (float)((Nametags)object).field215.length;
            String string = Search.field608();
            double d3 = class_124Array.method_6063();
            class_124Array = ((Nametags)object).field215;
            int n2 = ((Nametags)object).field215.length;
            int n3 = n = 3 & 4;
            while (true) {
                block8: {
                    try {
                        if (n3 >= n2) break;
                        class_1242 = class_124Array[n];
                        if (string == null) break block7;
                    }
                    catch (MatchException matchException) {
                        throw Nametags.a(matchException);
                    }
                    class_124 class_1243 = class_1242;
                    try {
                        try {
                            n3 = d == d3 ? 0 : (d > d3 ? 1 : -1);
                            if (string == null) continue;
                            if (n3 < 0) break block8;
                        }
                        catch (MatchException matchException) {
                            throw Nametags.a(matchException);
                        }
                        return class_1243;
                    }
                    catch (MatchException matchException) {
                        throw Nametags.a(matchException);
                    }
                }
                d3 -= d2;
                n3 = ++n;
            }
            class_1242 = class_124.field_1079;
        }
        return class_1242;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field271(EventRender2D eventRender2D) {
        IFontRenderer iFontRenderer;
        IRenderer2D iRenderer2D;
        IRenderer3D iRenderer3D;
        String string;
        Matrix3x2fStack matrix3x2fStack;
        class_332 class_3322;
        Nametags module_2AAF25;
        long l;
        block15: {
            block14: {
                l = a ^ 0x2815E37C473CL;
                module_2AAF25 = this;
                class_3322 = eventRender2D.getGraphics();
                matrix3x2fStack = class_3322.method_51448();
                string = Search.field608();
                iRenderer3D = RusherHackAPI.getRenderer3D();
                iRenderer2D = RusherHackAPI.getRenderer2D();
                try {
                    if (!((Boolean)module_2AAF25.field589.getValue()).booleanValue()) break block14;
                    iFontRenderer = RusherHackAPI.fonts().getCustomFontRenderer();
                    break block15;
                }
                catch (MatchException matchException) {
                    throw Nametags.a(matchException);
                }
            }
            iFontRenderer = RusherHackAPI.fonts().getVanillaFontRenderer();
        }
        IFontRenderer iFontRenderer2 = iFontRenderer;
        Object object = this = Lists.reverse(WorldUtils.getEntitiesSorted()).iterator();
        while (true) {
            double d;
            double d2;
            double d3;
            class_241 class_2412;
            class_1297 class_12972;
            block18: {
                block17: {
                    Boolean bl;
                    block16: {
                        if (!object.hasNext()) {
                            return;
                        }
                        class_12972 = (class_1297)this.next();
                        try {
                            if (Nametags.e("\u00d0", (Object)module_2AAF25.field523, (Object)class_12972, (long)7276729527072817702L, (long)l) == false) {
                                object = this;
                                continue;
                            }
                        }
                        catch (MatchException matchException) {
                            throw Nametags.a(matchException);
                        }
                        class_243 class_2432 = ((class_243)((Object)Nametags.e("\u00ec", (Object)class_12972, (float)eventRender2D.getPartialTicks(), (long)7245935326529538741L, (long)l))).method_1031(0.0, (double)Nametags.e("\u00d0", (Object)class_12972, (long)7276392805571015309L, (long)l) + 0.5, 0.0);
                        class_2412 = iRenderer3D.projectToScreen(class_2432);
                        try {
                            if (class_2412 == null) {
                                object = this;
                                continue;
                            }
                        }
                        catch (MatchException matchException) {
                            throw Nametags.a(matchException);
                        }
                        d3 = Globals.mc.field_1773.method_19418().method_71156().method_1022(class_2432);
                        try {
                            try {
                                d2 = (Double)module_2AAF25.method28.getValue() / 1.5;
                                bl = (Boolean)module_2AAF25.invoke38.getValue();
                                if (string == null) break block16;
                                if (!bl.booleanValue()) break block17;
                            }
                            catch (MatchException matchException) {
                                throw Nametags.a(matchException);
                            }
                            bl = module_2AAF25.method28.getValue();
                        }
                        catch (MatchException matchException) {
                            throw Nametags.a(matchException);
                        }
                    }
                    d = (Double)((Object)bl) / 1.5 * (8.0 / d3);
                    break block18;
                }
                d = 0.0;
            }
            d3 = Math.max(d2, d) * (double)Zoom.string73.field514();
            object = this;
            iRenderer2D.begin(class_3322, (IFontRenderer)((Object)((class_332)((Object)iFontRenderer2))));
            matrix3x2fStack.pushMatrix();
            class_241 class_2413 = class_2412;
            matrix3x2fStack.translate(class_2413.field_1343, class_2413.field_1342);
            matrix3x2fStack.scale((float)d3, (float)d3);
            Nametags.e("\u00d0", (Object)module_2AAF25, (Object)class_12972, (Object)iRenderer2D, (Object)iFontRenderer2, (Object)class_3322, (long)7247179309340287334L, (long)l);
            matrix3x2fStack.popMatrix();
            iRenderer2D.end();
        }
    }

    public static int invoke24(class_1799 class_17992) {
        Object object;
        block5: {
            long l;
            block6: {
                l = a ^ 0x487EAECBCDB4L;
                String string = Search.field608();
                try {
                    try {
                        object = class_17992.method_31578();
                        if (string == null) break block5;
                        if (object != 0) {
                        }
                        break block6;
                    }
                    catch (MatchException matchException) {
                        throw Nametags.a(matchException);
                    }
                    return class_17992.method_31580() | -16777216;
                }
                catch (MatchException matchException) {
                    throw Nametags.a(matchException);
                }
            }
            object = -16711936;
        }
        return object;
    }

    private void field367(LinkedListMultimap<class_1799, String[]> linkedListMultimap, class_1799 class_17992) {
        block134: {
            LinkedListMultimap<class_1799, String[]> linkedListMultimap2;
            int n;
            ArrayList<Object2IntMap.Entry> arrayList;
            long l;
            block135: {
                int n2;
                String string;
                block131: {
                    int n3;
                    block133: {
                        block129: {
                            int n4;
                            block130: {
                                int n5;
                                block132: {
                                    block112: {
                                        Nametags module_2AAF25;
                                        block111: {
                                            block110: {
                                                l = a ^ 0x2F1E1E8AFB7DL;
                                                string = Search.field608();
                                                module_2AAF25 = class_18873;
                                                try {
                                                    boolean bl;
                                                    try {
                                                        bl = (Boolean)module_2AAF25.field216.getValue();
                                                        if (string == null) break block110;
                                                        if (!bl) {
                                                        }
                                                        break block111;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw Nametags.a(matchException);
                                                    }
                                                    bl = linkedListMultimap.put((Object)class_17992, (Object)new String[3 ^ 3]);
                                                }
                                                catch (MatchException matchException) {
                                                    throw Nametags.a(matchException);
                                                }
                                            }
                                            return;
                                        }
                                        Object object = class_17992.method_58657();
                                        arrayList = new ArrayList<Object2IntMap.Entry>();
                                        n4 = 3 >> 2;
                                        Object object2 = object = ((class_9304)object).method_57539().iterator();
                                        while (true) {
                                            Object object3;
                                            ArrayList<Object2IntMap.Entry> arrayList2;
                                            block128: {
                                                Object object4;
                                                block127: {
                                                    class_1887 class_18872;
                                                    int n6;
                                                    class_6880 class_68802;
                                                    block114: {
                                                        int n7;
                                                        block125: {
                                                            block126: {
                                                                block123: {
                                                                    block124: {
                                                                        block121: {
                                                                            block122: {
                                                                                block119: {
                                                                                    block120: {
                                                                                        block117: {
                                                                                            block118: {
                                                                                                block115: {
                                                                                                    block116: {
                                                                                                        block113: {
                                                                                                            if (!object2.hasNext()) break;
                                                                                                            object4 = (Object2IntMap.Entry)object.next();
                                                                                                            class_68802 = (class_6880)object4.getKey();
                                                                                                            class_1887 class_18873 = (class_1887)class_68802.comp_349();
                                                                                                            n6 = object4.getIntValue();
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        n2 = ((Boolean)module_2AAF25.field74.getValue()).booleanValue() ? 1 : 0;
                                                                                                                        if (string == null) break block112;
                                                                                                                        if (string == null) break block113;
                                                                                                                    }
                                                                                                                    catch (MatchException matchException) {
                                                                                                                        throw Nametags.a(matchException);
                                                                                                                    }
                                                                                                                    if (n2 != 0) {
                                                                                                                    }
                                                                                                                    break block114;
                                                                                                                }
                                                                                                                catch (MatchException matchException) {
                                                                                                                    throw Nametags.a(matchException);
                                                                                                                }
                                                                                                                n7 = class_68802.method_40225(class_1893.field_9111) ? 1 : 0;
                                                                                                            }
                                                                                                            catch (MatchException matchException) {
                                                                                                                throw Nametags.a(matchException);
                                                                                                            }
                                                                                                        }
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                if (string == null) break block115;
                                                                                                                                if (n7 == false) break block116;
                                                                                                                            }
                                                                                                                            catch (MatchException matchException) {
                                                                                                                                throw Nametags.a(matchException);
                                                                                                                            }
                                                                                                                            n7 = n6;
                                                                                                                            if (string != null) {
                                                                                                                            }
                                                                                                                            break block115;
                                                                                                                        }
                                                                                                                        catch (MatchException matchException) {
                                                                                                                            throw Nametags.a(matchException);
                                                                                                                        }
                                                                                                                        if (n7 == class_18873.method_8183()) {
                                                                                                                        }
                                                                                                                        break block116;
                                                                                                                    }
                                                                                                                    catch (MatchException matchException) {
                                                                                                                        throw Nametags.a(matchException);
                                                                                                                    }
                                                                                                                    n7 = ItemUtils.isArmor(class_17992) ? 1 : 0;
                                                                                                                    if (string == null) break block115;
                                                                                                                }
                                                                                                                catch (MatchException matchException) {
                                                                                                                    throw Nametags.a(matchException);
                                                                                                                }
                                                                                                                if (n7 == 0) break block116;
                                                                                                            }
                                                                                                            catch (MatchException matchException) {
                                                                                                                throw Nametags.a(matchException);
                                                                                                            }
                                                                                                            class_18872 = class_18873;
                                                                                                            ++n4;
                                                                                                        }
                                                                                                        catch (MatchException matchException) {
                                                                                                            throw Nametags.a(matchException);
                                                                                                        }
                                                                                                    }
                                                                                                    n7 = class_68802.method_40225(class_1893.field_9107) ? 1 : 0;
                                                                                                }
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    if (string == null) break block117;
                                                                                                                                    if (n7 == 0) break block118;
                                                                                                                                }
                                                                                                                                catch (MatchException matchException) {
                                                                                                                                    throw Nametags.a(matchException);
                                                                                                                                }
                                                                                                                                n7 = n6;
                                                                                                                                if (string != null) {
                                                                                                                                }
                                                                                                                                break block117;
                                                                                                                            }
                                                                                                                            catch (MatchException matchException) {
                                                                                                                                throw Nametags.a(matchException);
                                                                                                                            }
                                                                                                                            if (n7 == class_18873.method_8183()) {
                                                                                                                            }
                                                                                                                            break block118;
                                                                                                                        }
                                                                                                                        catch (MatchException matchException) {
                                                                                                                            throw Nametags.a(matchException);
                                                                                                                        }
                                                                                                                        n7 = ItemUtils.isArmor(class_17992) ? 1 : 0;
                                                                                                                        if (string == null) break block117;
                                                                                                                    }
                                                                                                                    catch (MatchException matchException) {
                                                                                                                        throw Nametags.a(matchException);
                                                                                                                    }
                                                                                                                    if (n7 != 0) {
                                                                                                                    }
                                                                                                                    break block118;
                                                                                                                }
                                                                                                                catch (MatchException matchException) {
                                                                                                                    throw Nametags.a(matchException);
                                                                                                                }
                                                                                                                n7 = class_17992.method_57826(class_9334.field_54196) ? 1 : 0;
                                                                                                                if (string == null) break block117;
                                                                                                            }
                                                                                                            catch (MatchException matchException) {
                                                                                                                throw Nametags.a(matchException);
                                                                                                            }
                                                                                                            if (n7 != 0) {
                                                                                                            }
                                                                                                            break block118;
                                                                                                        }
                                                                                                        catch (MatchException matchException) {
                                                                                                            throw Nametags.a(matchException);
                                                                                                        }
                                                                                                        if (class_17992.method_58694(class_9334.field_54196).comp_3174() != class_1304.field_6172) break block118;
                                                                                                    }
                                                                                                    catch (MatchException matchException) {
                                                                                                        throw Nametags.a(matchException);
                                                                                                    }
                                                                                                    class_18872 = class_18873;
                                                                                                    ++n4;
                                                                                                }
                                                                                                catch (MatchException matchException) {
                                                                                                    throw Nametags.a(matchException);
                                                                                                }
                                                                                            }
                                                                                            n7 = class_68802.method_40225(class_1893.field_9118) ? 1 : 0;
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        if (string == null) break block119;
                                                                                                        if (n7 == 0) break block120;
                                                                                                    }
                                                                                                    catch (MatchException matchException) {
                                                                                                        throw Nametags.a(matchException);
                                                                                                    }
                                                                                                    n7 = n6;
                                                                                                    if (string != null) {
                                                                                                    }
                                                                                                    break block119;
                                                                                                }
                                                                                                catch (MatchException matchException) {
                                                                                                    throw Nametags.a(matchException);
                                                                                                }
                                                                                                if (n7 != class_18873.method_8183()) break block120;
                                                                                            }
                                                                                            catch (MatchException matchException) {
                                                                                                throw Nametags.a(matchException);
                                                                                            }
                                                                                            class_18872 = class_18873;
                                                                                            ++n4;
                                                                                        }
                                                                                        catch (MatchException matchException) {
                                                                                            throw Nametags.a(matchException);
                                                                                        }
                                                                                    }
                                                                                    n7 = class_68802.method_40225(class_1893.field_9131) ? 1 : 0;
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                if (string == null) break block121;
                                                                                                if (n7 == 0) break block122;
                                                                                            }
                                                                                            catch (MatchException matchException) {
                                                                                                throw Nametags.a(matchException);
                                                                                            }
                                                                                            n7 = n6;
                                                                                            if (string != null) {
                                                                                            }
                                                                                            break block121;
                                                                                        }
                                                                                        catch (MatchException matchException) {
                                                                                            throw Nametags.a(matchException);
                                                                                        }
                                                                                        if (n7 != class_18873.method_8183()) break block122;
                                                                                    }
                                                                                    catch (MatchException matchException) {
                                                                                        throw Nametags.a(matchException);
                                                                                    }
                                                                                    class_18872 = class_18873;
                                                                                    ++n4;
                                                                                }
                                                                                catch (MatchException matchException) {
                                                                                    throw Nametags.a(matchException);
                                                                                }
                                                                            }
                                                                            n7 = class_68802.method_40225(class_1893.field_9119) ? 1 : 0;
                                                                        }
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        if (string == null) break block123;
                                                                                        if (n7 == 0) break block124;
                                                                                    }
                                                                                    catch (MatchException matchException) {
                                                                                        throw Nametags.a(matchException);
                                                                                    }
                                                                                    n7 = n6;
                                                                                    if (string != null) {
                                                                                    }
                                                                                    break block123;
                                                                                }
                                                                                catch (MatchException matchException) {
                                                                                    throw Nametags.a(matchException);
                                                                                }
                                                                                if (n7 != class_18873.method_8183()) break block124;
                                                                            }
                                                                            catch (MatchException matchException) {
                                                                                throw Nametags.a(matchException);
                                                                            }
                                                                            class_18872 = class_18873;
                                                                            ++n4;
                                                                        }
                                                                        catch (MatchException matchException) {
                                                                            throw Nametags.a(matchException);
                                                                        }
                                                                    }
                                                                    n7 = class_68802.method_40225(class_1893.field_9116) ? 1 : 0;
                                                                }
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                if (string == null) break block125;
                                                                                if (n7 == 0) break block126;
                                                                            }
                                                                            catch (MatchException matchException) {
                                                                                throw Nametags.a(matchException);
                                                                            }
                                                                            n7 = n6;
                                                                            if (string != null) {
                                                                            }
                                                                            break block125;
                                                                        }
                                                                        catch (MatchException matchException) {
                                                                            throw Nametags.a(matchException);
                                                                        }
                                                                        if (n7 != class_18873.method_8183()) break block126;
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw Nametags.a(matchException);
                                                                    }
                                                                    class_18872 = class_18873;
                                                                    ++n4;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw Nametags.a(matchException);
                                                                }
                                                            }
                                                            n7 = class_68802.method_40225(class_1893.field_9101) ? 1 : 0;
                                                        }
                                                        if (n7 != 0) {
                                                            ++n4;
                                                        }
                                                    }
                                                    class_18872 = class_18873;
                                                    object4 = class_18872.comp_2686().method_10858(2).toLowerCase() + n6;
                                                    try {
                                                        arrayList2 = arrayList;
                                                        if (!class_68802.method_40220(class_9636.field_51551)) break block127;
                                                        object3 = String.valueOf(class_124.field_1079) + (String)object4;
                                                        break block128;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw Nametags.a(matchException);
                                                    }
                                                }
                                                object3 = object4;
                                            }
                                            arrayList2.add((Object2IntMap.Entry)object3);
                                            object2 = object;
                                        }
                                        n2 = ((Boolean)module_2AAF25.field74.getValue()).booleanValue();
                                    }
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (string == null) break block129;
                                                            if (n2 != 0) {
                                                            }
                                                            break block130;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw Nametags.a(matchException);
                                                        }
                                                        n2 = ItemUtils.isElytra(class_17992) ? 1 : 0;
                                                        if (string == null) break block129;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw Nametags.a(matchException);
                                                    }
                                                    if (n2 == 0) break block130;
                                                }
                                                catch (MatchException matchException) {
                                                    throw Nametags.a(matchException);
                                                }
                                                n2 = n4;
                                                n5 = 2;
                                                if (string == null) break block131;
                                            }
                                            catch (MatchException matchException) {
                                                throw Nametags.a(matchException);
                                            }
                                            if (n2 < n5) break block132;
                                        }
                                        catch (MatchException matchException) {
                                            throw Nametags.a(matchException);
                                        }
                                        n2 = 2 ^ 3;
                                        break block131;
                                    }
                                    catch (MatchException matchException) {
                                        throw Nametags.a(matchException);
                                    }
                                }
                                n2 = 0;
                                n5 = 1;
                                break block131;
                            }
                            n2 = n4;
                        }
                        try {
                            try {
                                n3 = 3;
                                if (string == null) break block131;
                                if (n2 < n3) break block133;
                            }
                            catch (MatchException matchException) {
                                throw Nametags.a(matchException);
                            }
                            n2 = 3 & 5;
                            break block131;
                        }
                        catch (MatchException matchException) {
                            throw Nametags.a(matchException);
                        }
                    }
                    n2 = 0;
                    n3 = 1;
                }
                int n8 = n2;
                try {
                    try {
                        n = n8;
                        if (string == null) break block134;
                        linkedListMultimap2 = linkedListMultimap;
                        if (n != 0) {
                        }
                        break block135;
                    }
                    catch (MatchException matchException) {
                        throw Nametags.a(matchException);
                    }
                    String[] stringArray = new String[2 ^ 3];
                    long unused0 = 0x6A53514881E961DL ^ l;
                    stringArray[3 >> 2] = "max";
                    linkedListMultimap2.put((Object)class_17992, (Object)stringArray);
                    return;
                }
                catch (MatchException matchException) {
                    throw Nametags.a(matchException);
                }
            }
            n = linkedListMultimap2.put((Object)class_17992, (Object)((String[])Nametags.e("\u00d0", arrayList, (Object)new String[3 >> 2], (long)-2833569804212600889L, (long)l))) ? 1 : 0;
        }
    }

    public Nametags() {
        super("Nametags", "Renders nametags above entities", ModuleCategory.RENDER);
        long l = a ^ 0x21409DE77F84L;
        long unused1 = 0xE43AAB8A052EE27L ^ l;
        unused1 = 0x43CD893042F8B0D3L ^ l;
        Nametags module_2AAF25 = this;
        long unused2 = 0x292CE4327F69E271L ^ l;
        this.method28 = new NumberSetting<Double>(MathUtils.$("Scale"), 1.5, 0.5, 10.0).incremental(0.1);
        Nametags module_2AAF252 = this;
        long unused4 = 0x5287320F39E2C22AL ^ l;
        unused4 = 0x4F500B1E8031C041L ^ l;
        module_2AAF25.invoke38 = new BooleanSetting("DistanceScaling", MathUtils.$("Scale larger when you move closer to the entity"), 5 >> 2);
        Nametags module_2AAF253 = this;
        long unused5 = 0x7DD6230E18ABA64DL ^ l;
        this.field589 = new BooleanSetting(Notification.$("CustomFont"), 3 >> 1);
        Nametags module_2AAF254 = this;
        long unused6 = 0xD08DCD753E031DEL ^ l;
        this.field130 = new BooleanSetting("MultiLine", (3 & 4) != 0);
        Nametags module_2AAF255 = this;
        long unused7 = 0x7B9B0BDEB68B2358L ^ l;
        this.field383 = new BooleanSetting("Nameplate", 3 >> 1);
        Nametags module_2AAF256 = this;
        long unused8 = 0x1DE99520CF56E83DL ^ l;
        this.string135 = new BooleanSetting(MathUtils.$("Background"), (4 ^ 5) != 0);
        Nametags module_2AAF257 = this;
        long unused9 = 0x62ED278A2A2360EFL ^ l;
        this.field92 = new BooleanSetting("Rounded", (2 & 5) != 0);
        Nametags module_2AAF258 = this;
        long unused10 = 0x25F4DDE78C92051FL ^ l;
        this.string58 = new NumberSetting<Integer>("Radius", 3, 3 ^ 3, (int)10);
        Nametags module_2AAF259 = this;
        long unused11 = 0x6BE5E533304FE81DL ^ l;
        this.decrypt9 = new EnumSetting<field403>(Notification.$("ColorMode"), field403.STATIC);
        Nametags module_2AAF2510 = this;
        long unused12 = 0x5A5CFED28931418BL ^ l;
        this.string144 = new ColorSetting(MathUtils.$("esJsT"), ColorUtils.transparency(Color.BLACK, (int)((Color)((Object)100)))).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    long l = a ^ 0x3BB843664F21L;
                    String string = Search.field608();
                    try {
                        try {
                            bl = ((Rusherhack$280)((Object)((Object)((Object)this.decrypt9.getValue())))).equals((Object)Rusherhack$280.DYNAMIC);
                            if (string == null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (MatchException matchException) {
                            throw Nametags.a(matchException);
                        }
                        return 3 >> 1;
                    }
                    catch (MatchException matchException) {
                        throw Nametags.a(matchException);
                    }
                }
                bl = false;
            }
            return bl;
        });
        Nametags module_2AAF2512 = this;
        module_2AAF2512 = this;
        long unused13 = 0x77436E58ADED0AF7L ^ l;
        module_2AAF2512.field170 = new NumberSetting<Float>("Alpha", Float.valueOf(0.4f), Float.valueOf(0.0f), Float.valueOf(1.0f)).incremental(0.01f);
        Nametags module_2AAF2513 = this;
        long unused14 = 0x209360CE58A24A51L ^ l;
        module_2AAF2511.field429 = new BooleanSetting(MathUtils.$("iiRpOrC"), (3 & 5) != 0);
        Nametags module_2AAF2514 = this;
        long unused15 = 0x28EC9A9F4B612987L ^ l;
        module_2AAF2513.string91 = new EnumSetting<field403>(Notification.$("ColorMode"), field403.DYNAMIC);
        Nametags module_2AAF2515 = this;
        long unused16 = 0x367931910FF47C1CL ^ l;
        module_2AAF2511.field534 = new ColorSetting(MathUtils.$("esJsT"), Color.BLACK).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    long l = a ^ 0x48CDA9E1AC30L;
                    String string = Search.field608();
                    try {
                        try {
                            bl = ((Rusherhack$280)((Object)((Object)((Object)this.string91.getValue())))).equals((Object)Rusherhack$280.DYNAMIC);
                            if (string == null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (MatchException matchException) {
                            throw Nametags.a(matchException);
                        }
                        return (2 ^ 3) != 0;
                    }
                    catch (MatchException matchException) {
                        throw Nametags.a(matchException);
                    }
                }
                bl = false;
            }
            return bl;
        });
        Nametags module_2AAF2517 = this;
        module_2AAF2517 = this;
        long unused17 = 0x69C286FB76CC8D18L ^ l;
        module_2AAF2517.field443 = new NumberSetting<Float>("Alpha", Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(1.0f)).incremental(0.01f);
        Nametags module_2AAF2518 = this;
        long unused18 = 0x780CB9FF511D15D4L ^ l;
        module_2AAF2516.string150 = new NumberSetting<Float>(MathUtils.$("quBhN"), Float.valueOf(2.0f), Float.valueOf(1.0f), Float.valueOf(5.0f)).incremental(0.5);
        Nametags module_2AAF2519 = this;
        long unused19 = 0x646BCFA62BF68AF4L ^ l;
        module_2AAF2518.string131 = new EnumSetting<field543>(Notification.$("Health"), field543.HP);
        Nametags module_2AAF2520 = this;
        long unused20 = 0x6B9185408159E94BL ^ l;
        module_2AAF2516.invoke78 = new BooleanSetting("Gamemode", (3 & 5) != 0);
        Nametags module_2AAF2521 = this;
        long unused21 = 0x35905D76F7F628CL ^ l;
        module_2AAF2516.invoke132 = new BooleanSetting(Notification.$("Ping"), 5 >> 2);
        Nametags module_2AAF2522 = this;
        long unused22 = 0x4FF1902C6FCE5996L ^ l;
        module_2AAF2516.field172 = new BooleanSetting("TotemPops", (3 & 4) != 0);
        Nametags module_2AAF2523 = this;
        long unused23 = 0x46C6425B75B91002L ^ l;
        module_2AAF2516.field135 = new BooleanSetting(Notification.$("EntityID"), 5 >> 3);
        Nametags module_2AAF2524 = this;
        long unused24 = 0x7BAB57FE0169975DL ^ l;
        module_2AAF2516.field70 = new BooleanSetting("HorseInfo", (3 & 5) != 0);
        Nametags module_2AAF2525 = this;
        long unused25 = 0x5C3E24FF2822DE84L ^ l;
        module_2AAF2516.field394 = new EnumSetting<field403>(Notification.$("TextColorMode"), field403.STATIC);
        Nametags module_2AAF2526 = this;
        long unused26 = 0x367931910FF47C1CL ^ l;
        module_2AAF2516.invoke77 = ((ColorSetting)new ColorSetting(MathUtils.$("esJsT"), Color.WHITE).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    long l = a ^ 0x55969FE82B62L;
                    String string = Search.field608();
                    try {
                        try {
                            bl = ((Rusherhack$280)((Object)((Object)((Object)this.field394.getValue())))).equals((Object)Rusherhack$280.DYNAMIC);
                            if (string == null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (MatchException matchException) {
                            throw Nametags.a(matchException);
                        }
                        return 5 >> 2;
                    }
                    catch (MatchException matchException) {
                        throw Nametags.a(matchException);
                    }
                }
                bl = false;
            }
            return bl;
        })).setAlphaAllowed(3 >> 2);
        Nametags module_2AAF2529 = this;
        module_2AAF2529 = this;
        module_2AAF2529 = this;
        long unused27 = 0x462421605D5FA54AL ^ l;
        module_2AAF2529.field42 = new BooleanSetting("Items", 5 >> 2);
        Nametags module_2AAF2530 = this;
        long unused28 = 0x1EFBEEB67E48100CL ^ l;
        module_2AAF2528.field97 = new BooleanSetting(MathUtils.$("gnKsT"), (4 ^ 5) != 0);
        Nametags module_2AAF2531 = this;
        long unused29 = 0x634E4F42E46B232BL ^ l;
        module_2AAF2530.string10 = new BooleanSetting(Notification.$("Reversed"), (3 ^ 3) != 0);
        Nametags module_2AAF2532 = this;
        long unused30 = 0x3AC9F2ADA9EF2387L ^ l;
        module_2AAF2528.field506 = new BooleanSetting("MainHand", 5 >> 2);
        Nametags module_2AAF2533 = this;
        long unused31 = 0x138E274C229523AFL ^ l;
        module_2AAF2528.invoke72 = new BooleanSetting(Notification.$("OffHand"), (4 ^ 5) != 0);
        Nametags module_2AAF2534 = this;
        long unused32 = 0x6AA53B66F94F30AL ^ l;
        module_2AAF2528.invoke84 = new BooleanSetting("Durability", (2 ^ 3) != 0);
        Nametags module_2AAF2535 = this;
        long unused33 = 0x3FC5A755762C969FL ^ l;
        module_2AAF2528.field448 = new NumberSetting<Float>("Scale", Float.valueOf(0.5f), Float.valueOf(0.25f), Float.valueOf(1.0f)).incremental(0.05f);
        Nametags module_2AAF2536 = this;
        long unused34 = 0x5FD075A6E747CCB7L ^ l;
        module_2AAF2528.field216 = new BooleanSetting(MathUtils.$("Enchants"), (3 & 5) != 0);
        Nametags module_2AAF2537 = this;
        long unused35 = 0x379A2590FC9CCF4AL ^ l;
        module_2AAF2528.invoke28 = new EnumSetting<string118>(Notification.$("Mode"), string118.BELOW);
        Nametags module_2AAF2538 = this;
        long unused36 = 0x66D0FD93BB823664L ^ l;
        module_2AAF2528.field74 = new BooleanSetting("Simple", (2 ^ 3) != 0);
        Nametags module_2AAF2539 = this;
        long unused37 = 0x3A63DB8DE7C2B74DL ^ l;
        module_2AAF2528.field198 = new ColorSetting("Color", Color.RED);
        Nametags module_2AAF2540 = this;
        long unused38 = 0x5E58EE519E4FD1BFL ^ l;
        module_2AAF2528.field46 = new NumberSetting<Float>(MathUtils.$("Scale"), Float.valueOf(0.5f), Float.valueOf(0.25f), Float.valueOf(1.0f)).incremental(0.05f);
        Nametags module_2AAF2541 = this;
        long unused39 = 0x20DE61F4D8011B14L ^ l;
        module_2AAF2528.A = new BooleanSetting(Notification.$("ItemName"), 5 >> 2);
        Nametags module_2AAF2542 = this;
        long unused40 = 0x5E58EE519E4FD1BFL ^ l;
        module_2AAF2528.invoke86 = new NumberSetting<Float>(MathUtils.$("Scale"), Float.valueOf(0.5f), Float.valueOf(0.25f), Float.valueOf(1.0f)).incremental(0.05f);
        Nametags module_2AAF2543 = this;
        long unused41 = 0x79883CC4F9F4952L ^ l;
        module_2AAF2527.invoke33 = new BooleanSetting(Notification.$("ArmorStands"), 3 >> 2);
        Nametags module_2AAF2544 = this;
        boolean bl = 4 ^ 5;
        module_2AAF2527.field523 = Nametags.e("\u00d0", (Object)Nametags.e("\u00d0", (Object)Nametags.e("\u00d0", (Object)Nametags.e("\u00d0", (Object)Nametags.e("\u00d0", (Object)new Rusherhack$60(this), (boolean)bl, (boolean)bl, (2 & 5) != 0, (boolean)(3 >> 2), (boolean)(3 >> 2), (long)6651384919271428339L, (long)l), (3 ^ 3) != 0, (long)6650398548245958625L, (long)l), (3 ^ 3) != 0, (3 & 4) != 0, (long)6646623397499114965L, (long)l), (3 & 4) != 0, (long)6655293145977288896L, (long)l), (3 ^ 3) != 0, (long)6646158640364013666L, (long)l);
        class_124[] class_124Array = new class_124[6];
        class_124Array[2 & 5] = class_124.field_1060;
        class_124Array[2 ^ 3] = class_124.field_1077;
        class_124Array[2] = class_124.field_1054;
        class_124Array[3] = class_124.field_1065;
        class_124Array[4] = class_124.field_1061;
        class_124Array[5] = class_124.field_1079;
        module_2AAF2527.field215 = class_124Array;
        Setting[] settingArray = new Setting[9];
        settingArray[3 ^ 3] = Nametags.e("\u00c6", (Object)this, (long)6647511874983653076L, (long)l);
        settingArray[2 ^ 3] = Nametags.e("\u00c6", (Object)this, (long)6650583528316133824L, (long)l);
        settingArray[2] = Nametags.e("\u00c6", (Object)this, (long)6644451788565004509L, (long)l);
        settingArray[3] = Nametags.e("\u00c6", (Object)this, (long)6647895567226687652L, (long)l);
        settingArray[4] = Nametags.e("\u00c6", (Object)this, (long)6645783569249240065L, (long)l);
        settingArray[5] = Nametags.e("\u00c6", (Object)this, (long)6644764884318665497L, (long)l);
        settingArray[6] = Nametags.e("\u00c6", (Object)this, (long)6646256217260152821L, (long)l);
        settingArray[7] = Nametags.e("\u00c6", (Object)this, (long)6648256269493866661L, (long)l);
        settingArray[8] = Nametags.e("\u00c6", (Object)this, (long)6644500142640231709L, (long)l);
        Nametags.e("\u00d0", (Object)Nametags.e("\u00c6", (Object)this, (long)6641183228238365296L, (long)l), (Object)settingArray, (long)6651180359004011786L, (long)l);
        Setting[] settingArray2 = new Setting[5];
        settingArray2[5 >> 3] = Nametags.e("\u00c6", (Object)this, (long)6651691128746350330L, (long)l);
        settingArray2[4 ^ 5] = Nametags.e("\u00c6", (Object)this, (long)6643860087537256688L, (long)l);
        settingArray2[2] = Nametags.e("\u00c6", (Object)this, (long)6644981096009821070L, (long)l);
        settingArray2[3] = Nametags.e("\u00c6", (Object)this, (long)6643601745232786108L, (long)l);
        settingArray2[4] = Nametags.e("\u00c6", (Object)this, (long)6649026325184074473L, (long)l);
        Nametags.e("\u00d0", (Object)Nametags.e("\u00c6", (Object)this, (long)6647511874983653076L, (long)l), (Object)settingArray2, (long)6651180359004011786L, (long)l);
        Setting[] settingArray3 = new Setting[4 ^ 5];
        settingArray3[3 ^ 3] = Nametags.e("\u00c6", (Object)this, (long)6647276264180403677L, (long)l);
        Nametags.e("\u00d0", (Object)Nametags.e("\u00c6", (Object)this, (long)6651691128746350330L, (long)l), (Object)settingArray3, (long)6651180359004011786L, (long)l);
        Setting[] settingArray4 = new Setting[4];
        settingArray4[3 ^ 3] = Nametags.e("\u00c6", (Object)this, (long)6651450023851628596L, (long)l);
        settingArray4[5 >> 2] = Nametags.e("\u00c6", (Object)this, (long)6655545570552786958L, (long)l);
        settingArray4[2] = Nametags.e("\u00c6", (Object)this, (long)6652303257523613672L, (long)l);
        settingArray4[3] = Nametags.e("\u00c6", (Object)this, (long)6653152097426148256L, (long)l);
        Nametags.e("\u00d0", (Object)Nametags.e("\u00c6", (Object)this, (long)6649026325184074473L, (long)l), (Object)settingArray4, (long)6651180359004011786L, (long)l);
        Setting[] settingArray5 = new Setting[5];
        settingArray5[3 >> 2] = Nametags.e("\u00c6", (Object)this, (long)6656486708730045787L, (long)l);
        settingArray5[3 >> 1] = Nametags.e("\u00c6", (Object)this, (long)6652499364915233029L, (long)l);
        settingArray5[2] = Nametags.e("\u00c6", (Object)this, (long)6647639792874567870L, (long)l);
        settingArray5[3] = Nametags.e("\u00c6", (Object)this, (long)6649263615344131465L, (long)l);
        settingArray5[4] = Nametags.e("\u00c6", (Object)this, (long)6655138984652045852L, (long)l);
        Nametags.e("\u00d0", (Object)Nametags.e("\u00c6", (Object)this, (long)6651549273987324538L, (long)l), (Object)settingArray5, (long)6651180359004011786L, (long)l);
        Setting[] settingArray6 = new Setting[5 >> 2];
        settingArray6[3 >> 2] = Nametags.e("\u00c6", (Object)this, (long)6651517268591223468L, (long)l);
        Nametags.e("\u00d0", (Object)Nametags.e("\u00c6", (Object)this, (long)6656486708730045787L, (long)l), (Object)settingArray6, (long)6651180359004011786L, (long)l);
        Setting[] settingArray7 = new Setting[3 & 5];
        settingArray7[5 >> 3] = Nametags.e("\u00c6", (Object)this, (long)6657816730637510164L, (long)l);
        Nametags.e("\u00d0", (Object)Nametags.e("\u00c6", (Object)this, (long)6649263615344131465L, (long)l), (Object)settingArray7, (long)6651180359004011786L, (long)l);
        Setting[] settingArray8 = new Setting[3];
        settingArray8[2 & 5] = Nametags.e("\u00c6", (Object)this, (long)6653697100317460052L, (long)l);
        settingArray8[4 ^ 5] = Nametags.e("\u00c6", (Object)this, (long)6646107651451517835L, (long)l);
        settingArray8[2] = Nametags.e("\u00c6", (Object)this, (long)6652344303881642122L, (long)l);
        Nametags.e("\u00d0", (Object)Nametags.e("\u00c6", (Object)this, (long)6655138984652045852L, (long)l), (Object)settingArray8, (long)6651180359004011786L, (long)l);
        Setting[] settingArray9 = new Setting[5 >> 2];
        settingArray9[3 ^ 3] = Nametags.e("\u00c6", (Object)this, (long)6656691509520689330L, (long)l);
        Nametags.e("\u00d0", (Object)Nametags.e("\u00c6", (Object)this, (long)6646107651451517835L, (long)l), (Object)settingArray9, (long)6651180359004011786L, (long)l);
        Setting[] settingArray10 = new Setting[3 >> 1];
        settingArray10[3 & 4] = Nametags.e("\u00c6", (Object)this, (long)6655932280243562504L, (long)l);
        Nametags.e("\u00d0", (Object)Nametags.e("\u00c6", (Object)this, (long)6652221599407499807L, (long)l), (Object)settingArray10, (long)6651180359004011786L, (long)l);
        Setting[] settingArray11 = new Setting[5 >> 2];
        settingArray11[2 & 5] = Nametags.e("\u00c6", (Object)this, (long)6642823507393033804L, (long)l);
        Nametags.e("\u00d0", (Object)Nametags.e("\u00c6", (Object)this, (long)6656448848092849549L, (long)l), (Object)settingArray11, (long)6651180359004011786L, (long)l);
        Setting[] settingArray12 = new Setting[8];
        settingArray12[2 & 5] = Nametags.e("\u00c6", (Object)this, (long)6641183228238365296L, (long)l);
        settingArray12[4 ^ 5] = Nametags.e("\u00c6", (Object)this, (long)6651549273987324538L, (long)l);
        settingArray12[2] = Nametags.e("\u00c6", (Object)this, (long)6652221599407499807L, (long)l);
        settingArray12[3] = Nametags.e("\u00c6", (Object)this, (long)6643320885497142656L, (long)l);
        settingArray12[4] = Nametags.e("\u00c6", (Object)this, (long)6643239827711599734L, (long)l);
        settingArray12[5] = Nametags.e("\u00c6", (Object)this, (long)6648960442398492398L, (long)l);
        settingArray12[6] = Nametags.e("\u00c6", (Object)this, (long)6646028159582471651L, (long)l);
        settingArray12[7] = Nametags.e("\u00c6", (Object)this, (long)6656448848092849549L, (long)l);
        Nametags.e("\u00d0", (Object)this, (Object)settingArray12, (long)6645756381213044691L, (long)l);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x215B;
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
                throw new RuntimeException("org/rusherhack/client/impl/Nametags", exception);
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
            Nametags.c[n2] = Nametags.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Nametags.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Nametags" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x320;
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
                throw new RuntimeException("org/rusherhack/client/impl/Nametags", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Nametags.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Nametags.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Nametags" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 11;
            case 1 -> 17;
            case 2 -> 29;
            case 3 -> 16;
            case 4 -> 49;
            case 5 -> 40;
            case 6 -> 30;
            case 7 -> 32;
            case 8 -> 3;
            case 9 -> 33;
            case 10 -> 55;
            case 11 -> 25;
            case 12 -> 1;
            case 13 -> 4;
            case 14 -> 61;
            case 15 -> 31;
            case 16 -> 18;
            case 17 -> 50;
            case 18 -> 34;
            case 19 -> 57;
            case 20 -> 54;
            case 21 -> 52;
            case 22 -> 7;
            case 23 -> 44;
            case 24 -> 42;
            case 25 -> 20;
            case 26 -> 58;
            case 27 -> 5;
            case 28 -> 37;
            case 29 -> 0;
            case 30 -> 41;
            case 31 -> 51;
            case 32 -> 45;
            case 33 -> 9;
            case 34 -> 23;
            case 35 -> 22;
            case 36 -> 27;
            case 37 -> 2;
            case 38 -> 26;
            case 39 -> 62;
            case 40 -> 12;
            case 41 -> 19;
            case 42 -> 38;
            case 43 -> 48;
            case 44 -> 21;
            case 45 -> 6;
            case 46 -> 43;
            case 47 -> 14;
            case 48 -> 39;
            case 49 -> 8;
            case 50 -> 47;
            case 51 -> 28;
            case 52 -> 15;
            case 53 -> 53;
            case 54 -> 10;
            case 55 -> 13;
            case 56 -> 60;
            case 57 -> 36;
            case 58 -> 63;
            case 59 -> 59;
            case 60 -> 35;
            case 61 -> 46;
            case 62 -> 24;
            default -> 56;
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
        Nametags.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "t-\u001f#Cvt-\b\u007fOynf\baOli\u0017Z>\u001e&";
        objectArray[1] = Float.TYPE;
        Nametags.k[1] = "java/lang/Float";
        objectArray[2] = "Iz\u001e\u0019\u0010\u0019Bu\u000fVw\u001bW~\u000f\u001dL";
        objectArray[3] = Integer.TYPE;
        Nametags.k[3] = "java/lang/Integer";
        objectArray[4] = "\u0005lRX\u0017\u001a\u0019vP\u0004\r\u000e\tu\u001b\u0015\t\u0006\u000fpAX\f\u0002\u001ar\u001b\u056c";
        objectArray[5] = "+TX\u001aT}7NZFNi'M\u0011WIz!\bLQR|-HX\u001adg+JZUH[!RK]Ho";
        objectArray[6] = "_\u0013jM\u00190C\th\u0011\u0003$S\n#\u0000\u00047UO~\u0006\u001f1Y\u000fjM8 D\u0015d\r\f";
        objectArray[7] = "&b\u001c);\u0019-m\rfZ\u0017&f\t<";
        objectArray[8] = "3&\r6KI8)\u001cy(D-$\u0013\u0012\u001dF<7\u000f>\nK";
        objectArray[9] = "K\u0018'`nV@\u00176/\u0002UN\u00154`.";
        objectArray[10] = Boolean.TYPE;
        Nametags.k[10] = "java/lang/Boolean";
        objectArray[11] = "@!Sk,4\\;Q76 L8\u001a&13J}A17-\\}y$*)z'])-";
        objectArray[12] = Double.TYPE;
        Nametags.k[12] = "java/lang/Double";
        objectArray[13] = "\u0000K2@7s\u0000K%\u001c;|\u001a\u0000%\u0002;i\u001dqw\\c-";
        objectArray[14] = "`$Q@#-|>S\u001c99l=\u0018\r=1j8B@\u0243";
        objectArray[15] = "Kc;E8(Kc,\u00194'Q(,\u000742VYy_e";
        objectArray[16] = "F\u0019`Z\u00186F\u0019w\u0006\u00149\\Rw\u0018\u0014,[#%MFk";
        objectArray[17] = "%-)\u0016`V.\"8Y\u001dN=%1\u0010";
        objectArray[18] = "\u000e{\u001e9+e\u000e{\te'j\u00140\t{'\u007f\u0013A_&u8";
        objectArray[19] = "T+\u0007pYfT+\u0010,UiN`\u00102U|I\u0011Ef\f?";
        objectArray[20] = "\f_BXg:\u0007PS\u0017\u001a\"\u0014WZ^\u000b#\u000fRP\\;";
        objectArray[21] = "\u001fg\u0004*`I\u0001o\u001ee\u0002U\u0006r";
        objectArray[22] = "{\u007f\t\u000fd\u0004\u000e_\u0002\u0000uKoQ\t\u000bq\u0011\u001b";
        objectArray[23] = "W\\)W\u007fy\"|\"Xn6Cr)Sjl7";
        objectArray[24] = "\u001e\u0012wjtF\u001e\u0012`6xI\u0004Y`(x\\\u0003(0u)";
        objectArray[25] = "\u0003V\u0003\u0010bV\u0003V\u0014LnY\u0019\u001d\u0014RnL\u001el@\n9";
        objectArray[26] = "ek5;Z&{c/t!\u0006FN";
        objectArray[27] = "`\u000f\u0011@\t`|\u0015\u0013\u001c\u0013tl\u0016X\r\u0017|j\u0013\u0002@\u0012x\u007f\u0011X\u0168";
        objectArray[28] = "7b";
        objectArray[29] = "R7 \u0011X`N-\"MBt^.i\\F|X+3\u0011CxM)i\u04ee";
        objectArray[30] = "'Xqc^\u000b,W`,3\u000f,KTg\u0001\u0012(Wdg";
        objectArray[31] = "\r4Sl\\q\u0006;B#;i\u0002'Do\u001ex";
        objectArray[32] = "\u0013LXb*-\u000fVZ>09\u001fU\u0011/7*\u0019\u0010L),,\u0015PXb\u001d6\tSl),,\u0015PX";
        objectArray[33] = "6N\u001a A/6N\r|M ,\u0005\rbM5+t_<\u0018";
        objectArray[34] = "e\u00018I\u00100e\u0001/\u0015\u001c?\u007fJ/\u000b\u001c*x;zTI";
        objectArray[35] = "@.!\b8|\\4#T\"hL7hE&`J22\b#d_0h\u0356";
        objectArray[36] = "\u0016Uf\u0007eo\nOd[\u007f{\u001aL/J{s\u001cIu\u0007vj\u0010\tt]~v\n\tDGcs\r^T]~v\n";
        objectArray[37] = "pq;t`[lk9(zO|hr9}\\z-25fGyj?;fGpmr.k^z-\u00125fGyj?;fGpm";
        objectArray[38] = "\u0001i4\u0001\u0019r\u0001i#]\u0015}\u001b\"#C\u0015h\u001cSq\u001bM-";
        objectArray[39] = "\u00103X#V\u000b\f)Z\u007fL\u001f\u001c*\u0011nH\u0017\u001a/K#E\u000e\u0016oxaK\u001c\u001e-L";
        objectArray[40] = "\u001b=v\u0007}Q\u0007't[gE\u0017$?JcM\u0011!e\u0007nT\u001dat_jJ\u0000<?[jJ\u0010*c\u0007JR\u0011!e{jJ\u0010*claP\u001d;h\rAE\u0019*eHh";
        objectArray[41] = "=u&\u007f\nA!o$#\u0010U1lo2\u0014]7i5\u007f\u0011Y\"ko\u0256";
        objectArray[42] = "kXG9\u0005\fwBEe\u001f\u0018gA\u000et\u0018\u000ba\u0004Ea\u0012\u0017p\u0004Tn\u0007\u001c*oVr\u0019\rGKNt\u0012\u0015hKB{\u0012";
        objectArray[43] = Void.TYPE;
        Nametags.k[43] = "java/lang/Void";
        objectArray[44] = ".R\u0015a\u0011).R\u0002=\u001d&4\u0019\u0002#\u001d33hPxEy";
        objectArray[45] = "\u0012\u0006\u0014zA\u0010\u000e\u001c\u0016&[\u0004\u001e\u001f]7_\f\u0018\u001a\u0007zZ\b\r\u0018]\u03b7";
        objectArray[46] = "\u000339:LD\u001f);fVP\u000f*pwRX\t/*:_A\u0005o-qJE\u0005/9:}^\u0000.,G[E\u0018(0s";
        objectArray[47] = "A7\u0011GBG4\u0017\u001aHS\bI\u000f\tOZA!";
        objectArray[48] = "Lx\u0001\u0013[SPb\u0003OAG@aH^EOFd\u0012\u0013HVJ$\u0014XGBFxH[FHW$/{FHWX\u0003SMCQo\u0014";
        objectArray[49] = "Q\"M s\u0000M8O|i\u0014];\u0004mm\u001c[>^ `\u0005W~x{r\u001d[\"bob\u001e\u007f\u0000c";
        objectArray[50] = "\n fk|\u0018\u0016:d7f\f\u00069/&b\u0004\u0000<uko\u001d\f|r<}\u0019\u0000?/\u0006a\u0001\n r";
        objectArray[51] = "X39$D\u0013S<(k'\u001eF:";
        objectArray[52] = "\t\u001b^=\u001c\u001a\u0015\u0001\\a\u0006\u000e\u0005\u0002\u0017p\u0001\u001d\u0003GJv\u001a\u001b\u000f\u0007^= \u001a\u000b\u000b\\a=\n\u0012\u001dP}\t";
        objectArray[53] = "6\u0018GHj\f*\u0002E\u0014p\u0018:\u0001\u000e\u0005t\u0010<\u0004THy\t0DS\u001fk\r<\u0007\u000e/J\u001c5\u000bT\u000fw\u0017\u0014\u000bN\u0007\u007f\u001c+";
        objectArray[54] = "/i\u001c&g\u00043s\u001ez}\u0010#pUky\u0018%u\u000f&t\u0001)5\tm{\u0015%iUAG\u0014.\u007f\u001ezp\u0003r_";
        objectArray[55] = "+\u0003^UMP6\u0016\u0006w\f].\u0010";
        objectArray[56] = "E#}~49Y9\u007f\".-I:43*%O?n~'<C\u007fi)58O<4\u0013) E#it\u0005#F>h\u001d)(O";
        objectArray[57] = "o\u007f \u001a\u0001\ndp1Ui\nj\u007f\"";
        objectArray[58] = "\u0019(~\u0012/+\u00052|N5?\u001517_2,\u0013tlH42\u0005tZS11\u0004\u000fmU1-";
        objectArray[59] = "g\u0003%/tJy\u000b?`\u001bM\u007f\u0003*\u00023Ly";
        objectArray[60] = "JLFXomJLQ\u0004cbP\u0007Q\u001acwWv\u000bE15";
        objectArray[61] = "I2\u001c\u001c`1U(\u001e@z%E+UQ~-C.\u000f\u001cs4On\u000eF{(Un2Fw)s4\u0012^a";
        objectArray[62] = "m\u0002VlJ\u0000m\u0002A0F\u000fwIA.F\u001ap8\u0013z\u001eZ";
        objectArray[63] = "2W\u0011\r\u0011B2W\u0006Q\u001dM(\u001c\u0006O\u001dX/mP\u0010N\u001a";
        objectArray[64] = "uM\u0001\u001bU6uM\u0016GY9o\u0006\u0016YY,hwD\u0005\tf)";
        objectArray[65] = "\u0001^\u001b8AA\u0001^\fdMN\u001b\u0015\fzM[\u001cd^%\u001c\u001c";
        objectArray[66] = "\u0013:\u0000\u0002m6\r2\u001aM\n7\u001c)\u0017\u0017,1";
        objectArray[67] = "#d\u0018+2\u0019VD\u0013$#V7J\u0018/'\fC";
        objectArray[68] = "N\u001a\u001e25[;:\u0015=$\u0014Z4\u001e6 N.";
        objectArray[69] = "~Q\u0010f\u0014CzL\u0010w\tC9C_`\u000e_cLR=\u0015H}@]g\t\u0004XGTv\u0019^%lPg7Kg\u0001{}\u000eXn";
        objectArray[70] = "w=7\u000f.\u001c{56Dg\u0010{?7N']w=6M,\u0010`|\u0016H'\u0018q6\u0016H:\u0007Y'6U \u001eu\"";
        objectArray[71] = "(\u000b\u0001p>A6\u0003\u001b?CQ6";
        objectArray[72] = "\u001f!OmW\u001c\u001f!X1[\u0013\u0005jX/[\u0006\u0002\u001b\u0002p\nA";
        objectArray[73] = "j8\u0015,=Vj8\u0002p1Yps\u0002n1Lw\u0002P:h\b";
        objectArray[74] = "1m4QIH1m#\rEG+&#\u0013ER,WrJ\u0012\u0010";
        objectArray[75] = ")k=-&2)k*q*=3 *o*(4Q\u007f;}i";
        objectArray[76] = "4]]\\=a4]J\u00001n.\u0016J\u001e1{)g\u0010Dc>";
        objectArray[77] = " ~>+\u0005J ~)w\tE:5)i\tP=Ds6[\u0017";
        objectArray[78] = "?\u001e:fhk?\u001e-:dd%U-$dq\"$}{7";
        objectArray[79] = "I~]2a\u0016I~Jnm\u0019S5Jpm\fTD\u001a.;";
        objectArray[80] = "p\u0017yS_\u0005l\r{\u000fE\u0011|\u000e0\u001eA\u0019z\u000bjSD\u001do\t0\u040d";
        objectArray[81] = "O:+\u0019\u0010\u0010M$bz\u001b\u000bR!4\u0004\u0002MF\u001b8V\u0019\u0014";
        objectArray[82] = "#h\\hEm!v\u0015\u000bNv>sCuW0*";
        objectArray[83] = "2\u0014-A\u0017\u0010,\u001c7\u000et\u0004(Q\u001eNM\u0017!";
        objectArray[84] = "\u0010|!d\u00145\u001ct /]9\u001c~!%\u001dt\u0010| &\u00169\u0007=\u0000#\u0000.\u0000";
        objectArray[85] = "\u0019tQ\u007f,%\u0005nS#61\u0015m\u0018229\u0013hB\u007f7=\u0006j\u0018#;>\u0012cD\u007f\u012f";
        objectArray[86] = "\u001fb8\u0018?\t\u0003x:D%\u001d\u0013{qU!\u0015\u0015~+\u0018,\f\u0019>*B$\u0010\u0003>\u000fZ,\u0005\u0015b\nB$\u0010\u0003";
        objectArray[87] = "\u0004#&\\0_2\u0006&\\'\u0003>\t<\u0017'\u001d>\u001c;fuCkT";
        objectArray[88] = "\u007fQ\"c\u0011\u0004Vh>y\u0013XL|.zXIKo(?\u0005OPi$\u007f\u0011\u0004wx9e\u001fDC&";
        objectArray[89] = "kZrj\u0005Y`Uc%oZtYhn";
        objectArray[90] = "VK%@TUHC?\u000f\u001cURI'H\u0015N\u0012h<N\u0016E]D\u0000T\nPPC6S";
        objectArray[91] = "W.\u0002\u001dS\u000eK4\u0000AI\u001a[7KPM\u0012]2\u0011\u001d@\u000bQr\u0003V@\u000fM.\u0000\u001dL\u0014\\)\tV\u000f6W8\u0010_D";
        objectArray[92] = "C\u000f\u0013\u0000\u0002\u0019j6\u000f\u001a\u0000Ep\"\u001f\u0019KTw1\u0019\\\u0016Rl7\u0015\u001c\u0002\u0019K&\b\u0006\fY\u007fx";
        objectArray[93] = "B\u001d6[@,^\u00074\u0007Z8N\u0004\u007f\u0016^0H\u0001%[S)DA7\u0010S-X\u001d4[_6I\u001a=\u0010\u001c\u0014B\u000b$\u0019W\u001aL\u001b4\u0012]+T";
        objectArray[94] = "\u0005pxn]\u0001\u0019jz2G\u0015\ti1#C\u001d\u000flknN\u0004\u0003,z6J\u001a\u001eq12J\u001a\u000egmnj\u0002\u000flk\u0012J\u001a\u000egm";
        objectArray[95] = "iD(@21u^*\u001c(%e]a\r,-cX;@!4o\u0018<\u001730c[a(/*rE";
        objectArray[96] = "j10_./j1'\u0003\" pz'\u001d\"5w\u000bvEp";
        objectArray[97] = "&|/)H\u001a:f-uR\u000e*efdV\u0006,`<)S\u00029bf\u0211";
        objectArray[98] = "1'~\u0005/\u0018-=|Y5\f=>7H1\u0004;;m\u0005<\u001d7{kN3\t;'7b\u000f\b01|Y8\u001fm\u0011";
        objectArray[99] = "YmM>\u0014kYmZb\u0018dC&Z|\u0018qDW\r!A6";
        objectArray[100] = "\u0004|nPO|\u0004|y\fCs\u001e7y\u0012Cf\u0019F(J\u0013";
        objectArray[101] = "eb\u0016i8\u0006yx\u00145\"\u0012i{_$&\u001ao~\u0005i+\u0003c>\u00043#\u001fy>&(8\u001fnE\u0005.&\u0000";
        objectArray[102] = "$;e\u0013y\u0010$;rOu\u001f>prQu\n9\u0001&\b#";
        objectArray[103] = "!g\u001f\n^\u0006=}\u001dVD\u0012-~VG@\u001a+{\f\nM\u0003';\u001dRI\u001d:fVVI\u001d*p\n\ni\u0005+{\fvI\u001d*p\n\u0016h";
        objectArray[104] = "hm\u001e}z\u0019=9BbC\u01caS~J<|F.`\u0017~)";
        objectArray[105] = "i\b x[ChK9eZs5\u0018=c\u0000\u001f\u0007Ly9]si\b x[ChK9eZs`\u0004!x\u0015\u0014 N#}g";
        objectArray[106] = "3q<w\nve..z\u0017\u001b`%0q\u000b\u001b3):`\r\u007ff1ds]\u001bzy\"m\bud14`mgt)#n\u0000iq0#\u0010";
        objectArray[107] = ";iyoX=%4;:=;)-\f4E -\u0018!4Z?)=EnLz-0|*Q (Q:h\u0001\u007f!,$5C*D";
        objectArray[108] = "\u0000<x.eeUh$1\\\u04e3;+q0m2I6pb?";
        objectArray[109] = "N\t%\u001e3dOJ<\u00032T\u0012\u00198\u0005h8 M|^6TG\u0005$\u001e}3\u0007O&\u001b\u000fd\u0006\u0014?\u0017h$L\u0016:e?%\u0017\u000f6\u0002\u007fo\u0015\nD\\r5\fHt]1,\u0011ID";
        objectArray[110] = "\u001cp\u0014x\u001e7As\u0014+\u0015SD5?$\t/_'r=\u0007*C0\u0000 G=ANL1B:Dw\b,\u0018?%";
        objectArray[111] = " =,oT!uippm\u0128\u001bj\"kUar \"{\u001c";
        objectArray[112] = "\\7\\/XP\\/\b,:C\u0005+\u0002zSO<%\u0002jW)\\=\\~[\u0010\u0018 \u0006{:";
        objectArray[113] = "S\u0015qr\u0004j\u0003\b0jK\u0000\u0007\u000eqr\u001e{jJep@}Z\u0014b*B\u0000T\u00066r\u001b9\u0010\u001blwz";
        objectArray[114] = "\u0002{XOW\u0010\u001c3NB2\u0012\b#ZiN\u0004\u0013,J2Y\u0012\u001brN\nK\u0017\u001f;%\u0002C\u001e\t8BB\t\u001c\fJ\u0015CR\u0005\u0000-U\tP\u0000rp\u0018NN\u0015\br]\u000eM~B;EI@\u0019\u0002qGL2";
        objectArray[115] = "(\u0013y;T?!J'$\u000b[\u007fMt>]\f \u0015\"c1b.Qk!Cgu\u0012ed";
        objectArray[116] = "\u001e\"Z\u00120\u000f\u0003bM\u0010N\u0018\u000e!C\u0013\"*^m\u001dIq}Z0OK?\rS%LNp}";
        objectArray[117] = "\u000fU&)E\u001cY\n4$Xq[\n)N^\u000fW\u0010;#P\nN\u0010E";
        objectArray[118] = "2n\u000bO\u0014\u0000?8\u001c\rk\u0517[6CN\u0013\u00137;\u0015YQ";
        objectArray[119] = "BO]\u000f\u0015XK\u0016\u0003\u0010J<\u0015\u0011P\n\u001ckJI\u0005Wp\u0005D\rO\u0015\u0002\u0000\u001fNAP";
        objectArray[120] = "|\u00066^gc)RjA^\u0479GSb\u001fef$\u000f+J1&";
        objectArray[121] = "u\u0012MHf,u\n\u0019K\u0004+\"\r\n\u001dC;KW\u0006Jm4r\u0013\u001b\u0010hUu\u0012MHf,u\n\u0019K\u0004";
        objectArray[122] = "\u0003m\u0017G\u001f\r\\m\u0017H\u0014gUj\u0014t\u0012\u0016::\u0001\\E\u001a\nd\u0006\u0006Gg";
        objectArray[123] = "@1\u001b\u0003\u0001;B1w\u001e\u001c\"O7\u001b,Of\u0011owBOeE,\u001c\u0015\r`SP";
        objectArray[124] = "!@\\\u001b*<w\u001fN\u00167Qt\u0003V\u0003\u0017<s\u0005V\u001a\"5uy\u000f\r-*j\u001eOG//\u0018IN\u001c6#\u007f\t\u0004\u001e3Q(\b_\u0007?6hB]\u0002Mai\u0019D\u000e*!#\u001bA|to#\u0013C\u0017#-&\u0005?Fp-d\u0012ED5mgy\u0005A1-s\u0003\u0007\u0004q.\u0018\u0005A\u001d1/u\u000bD\u00041Q";
        objectArray[125] = "d(g)I,z`q$,.npe\u000fP8u\u007fuTG.}!qlU+yh\u001ad]\"ok}$\u0017 j\u0019*%L9f~joN<\u0014#'(P)n!bhSB*h =M{nuz8,reya&K2/{dT";
        objectArray[126] = "\nZ\u000e\u000e9\bOY\u000e\u0005llXP\u0012\u001cTV\r\u0007Id:\u0002PQ\r\u0004l\u0007V\tLd";
        objectArray[127] = ".A}2w <Dy{\u001cy>gpcz{E\u0013e0uy|Wxjp\u0018";
        objectArray[128] = "'QV\u0016-\u001f.\b\b\tr{p\u000f[\u0013$,/W\u000fFHB!\u0013D\f:GzPJI";
        objectArray[129] = "\u001b5\bSxL]n\u001eGev^s\u000fG}\u000eKs\u000bGm\u0007\"3[]z\u001dX1\u001e\u001dyv\u001b7]Kz\u001dLuX]\u0006L\u001fu\u001aJ|NZ5\u0019!";
        objectArray[130] = "\\\u0010\u001d$\nl\tDA;3\u01a6gG\u0013 \u000b,\u000e\r\u00130B";
        objectArray[131] = "Ux\u0018LbW\n)\rOwl\u0007/\u0010TOWUwI,!]P/IV'U\u000b7\u001c,";
        objectArray[132] = "u\u0003\u0011V{^rJ\u001bE},*_\u0013T\u0019\u0011%YYU)O\"\u0003[(";
        objectArray[133] = "p\u0012QWU)v\u001a\nO\u0000S'B\u0000T\u0005\u0004w\u001aR\nijx\u001f\n\f\u0013lpD\u0012Y";
        objectArray[134] = "\u001c l\b{_\u0015y2\u0017$;K~a\rrl\u0014&5W\u001e\u0002\u001ab~\u0012l\u0007A!pW";
        objectArray[135] = "R(,\u000f?1\u0007|p\u0010\u0006\u040ai+!\u001e~{\f)!r?2\n#'\u001fim\u0018.:rv:\u00149%\u001chr\u00024@Kgn\u0019$$\u001e\u007f0\nt@Bwk\u00126'\u0002=i\u0017Dp\u0003fp\u001b#0Idui";
        objectArray[136] = "\u00158H\u0006#\"\u0019>T\u0013@\n8\u001d*\u001c+/\u000f0E\u0010-3\u001a";
        objectArray[137] = "Y-hT\u007f`\fy4KF\u03febxoM>4\u0003z5\u0019;;b<{P $\u0010!;G\"Z\u001e?eU87\u0010:|UF";
        objectArray[138] = "\u001c\r\u000f34H\u001bD\u0005 2:EU\u0006\u000b;JY<C<lSD\u0005\u0007!6V%";
        objectArray[139] = "%5Vb@#/oZl.+9p1sH(9v\u0006d\u0015\bT5\u0014qJ*h|\u0005$\u00165T";
        objectArray[140] = "N)\nG\u001cz\u000b*\nLI\u001e\u0012)\u000fMAr tJ\u001d\u001d\u001eMy\u000fQMdO<OR&";
        objectArray[141] = "\u001c!]H\u0018\nIu\u0001W!\u02a3'\"PYY@B P5DB]tT\b^_Nu1";
        objectArray[142] = "\u001bKs.xW]\u000b5~yh\\\u0019hoq/Lp5,'\u0002^\u001bbn\"\u0014\"I7m \f\u001d\u000fw+p\r\"";
        objectArray[143] = "\u0019t\bHeM\u0000$\f[^\u001c\u000f58_\"\u0012\u001e8u\bdCY6\u000fT<\u000b\u0005I";
        objectArray[144] = "ar~iGlk(rg)d}7\u0019xMbl*$slbv\",xS\u000b)r{gM`mr-yY\u000b";
        objectArray[145] = "+\u0002\u0001 \u000f\u007f~\u001a_3_\u001bw\u000e\u00180\bwE^]lU$\u0012\u001e\u001b)\te`\u0003[>\u000b\u001b(^\u0018,\u0004a*\u001bX/o!/\u001f\u0018;\u0015#j_\u001bP\u0013es\u001f\u001a=\u001d`j\u001fd";
        objectArray[146] = "]\u001e\u00034G;P\u000b\u001d4?4I\u0016\u0010 S]Z\u0002\u0014~TeH\u0007\u00107?1A\u0010\u000f>Y<T\u000e\u000fF";
        objectArray[147] = "n\r~L\"3|\bz\u0005If|\u001c~\u00102\u000b8\b|N4;f\u000f&LI5t[~\u0015pqi\u0001{t";
        objectArray[148] = "s#\\m \\7#\ns47+a*e%Z,vd.~\u0007qe\u001er&O-\u001aZn~^+#\u001es$[J";
        objectArray[149] = "\u0018!\u0001\u0018nt\b5\u0012\t\u0002}\f'\u0019\u001enO]fBC?\u0018\r>\u000b\u00028h\u0019dF\b\u0002(\u0010;\u0002\u000behZ9\u0007y";
        objectArray[150] = "8\f^\u0017|B1U\u0000\b#&oRS\u0012uq0\n\u0007O\u0019\u001f>NL\rk\u001ae\rBH";
        objectArray[151] = "@TL\u0011\u0002\f\u0015\u0000\u0010\u000e;\u042a{\u0001\u0018P\u0000\t\u0018]Q\u0005TI";
        objectArray[152] = "eM?D$:\u007fP,EAiaR!\u0011\u0016>8\u0000t}$uz\u0006 @>hi\u0007";
        objectArray[153] = "\u0012?'liGGk{sP\u04b1),s-o\u0018T2.o:";
        objectArray[154] = "O\u0018X\u0012XKO\u0011]\u001eaM\u001cE[\u0011&]u\u001b\u001b\u0000\u001dX\u000f\u0019^@\u001e3O\u0018X\u0012XKO\u0011]\u001ea";
        objectArray[155] = "bX\u0002\u000e\u001c\\eXY\u0019~I3G=\u001f\u001a[3;^\u001f\u0015\u001c#\u000b\u0000\u0018O\u001e^";
        objectArray[156] = "59\u0012>}p(8@l\u0010\u0161Nb\u00005ycw&\u001do|\u000259\u0012>}p(8@l\u0010";
        objectArray[157] = "HDb8y\u001cJD\u000e%d\u0005GBb\u00177A\u0019\u001e\u000ey7BMYe.uG[%";
        objectArray[158] = "m7t!m58/*2=Q1;m1j=\u0003k(m6hTos;p-*n+i}`T+n(k/&6.?iQnkm-f+l.-.\rki*m:wi,jnQq/5*o<\u007f*,*\u0011";
        objectArray[159] = "LC:j\u0018\u0012\u001f[=atT\u0014A2\u007ft\u001e\u0002\\/a\u0013^H^*\u0013N\u0013\u000f@?iLVOCT#\u0005N\bN3cOL\r<";
        objectArray[160] = "#RBjE\u0018v\u0006\u001eu|\u035b\u0018\u000f\u0014'G]bSLo\u001b\"!\u0007Mp\u001bOwX_}\u0006\"h\u000fSj\u0019LvGEg|\u0012i^Ue\u001bR#\\P\u0017LSxE\\p\f\u0019z@.";
        objectArray[161] = "&w(7C\u001e\u007f7=x\u001dssh2m\u001f\u001eAf+z\u0016s/~/|\t\u0014o4-y{";
        objectArray[162] = "}hHV%h0u\u000bHN/lvzG(?lnUC\"T?{\u000bG/m{fQBN(\u007fkMP#&zrM.";
        objectArray[163] = "\u0006q\u0001}cFVl@e,,xU|-\u007fQVm\u0016}b\u0010N\"";
        objectArray[164] = "\u0003>#H(oVj\u007fW\u0011\u04c68i-L)/Q#-\\`";
        objectArray[165] = "<7\u000evH^x+S.9O;2\u0003/B\"\u007f&\u0001qD\u0012!![s9\u001c3u\u0003*\u0000X./\u0006K";
        objectArray[166] = "u+\u000bx\u00045<:^$\u001b\t4.\u0003~\u0007b0\b\u0003G\u0001s!9\u0002\u001cSt-/X,R742Y\u001cSy<*_$\u0016434\u000b\u001c";
        objectArray[167] = "\u007f`|Iqq}},F\u000fw{s-AcE,>p\u0016\u000fxzew\u001ceut25&";
        objectArray[168] = ";G#>\u001e\u0015n\u0013\u007f!'f\u0000\u0010-:\u001fUiZ-*V";
        objectArray[169] = "\u0011d;<\n*\u000by(=oy\u0015{%i8.L(y\u0005\ne\u000e/$8\u0010x\u001d.";
        objectArray[170] = "\u001d,sSF]Hx/L\u007f\u0085&y'\u0012DXE%nG\u0010\u0018";
        objectArray[171] = "Hq-\u0014uB\u001d%q\u000bL\u0450s$yUwG\u0010x0\u0000#\u0007";
        objectArray[172] = "!!j\u0000\rB!,iQ_!d8gZ\u001dEq>c<_\u001f#(rW\b]&>\u000e\u0005X\u001ar>eR\u001a\u001fdB7X]S),nF\bBcB";
        objectArray[173] = "j@\n]\nX=^\u001e\beG`J\u0017\n2\u0013:\u0018IVeEdU\b\\\u0015Q>\u0018\u0002";
        objectArray[174] = "L?<j\u001a\u001fA*\"jb\u0010X7/~\u000ey\u001d&)\"\u001fIC!s b\u0015P10`\u0004\u0018E/0\u0018";
        objectArray[175] = "5bu]\u0016w|+}S\u0001\u0007W\u0005U}8L\f`'H\u0005h|)n@\u000b\u007f";
        objectArray[176] = "b_8\"&:'\u00127<r\u00025N%8qUb\u0014tg\u001d;e\u0014\" vl'\u00114";
        objectArray[177] = "a\b\u001d\u00036/'H[S7\u00106W\u0005V.N1W\u001fRR)f\b\bC9~$\r\u001e?";
        objectArray[178] = "{-a&kn{ bw9\r:3~zEd>4dj\u00004!*9qc4,)h#\u0000";
        objectArray[179] = "\u0002\u001dAwtk_\u0010Hvs[^\u0001O&r7lU\u0002z,k;UL>n2QSX/m7;";
        objectArray[180] = "nh\u001e;D\u0019z2S1~\u0002eh\u0014\u0017EU3\rQ)\u0015S\u007f=\u000f.OQ\u0002";
        objectArray[181] = "<LlxiF?\ni!/\"j]qE9XyQdy\fCnSv\u001di\u001c>Zqv>^;L\r";
        objectArray[182] = "\"wX\n^ ) \u0000\nct,}\u0003\u00194#r*[u\u0003v/{[\u001a\u001a}?-";
        objectArray[183] = "S;Y\f!9\u0006o\u0005\u0013\u0018\u0174h2S\u0015hf\u000bkJ\u001dd";
        objectArray[184] = ",sJV?.6nYWZ}(lT\u0003\r*q<\fo?a38UR%| 9";
        objectArray[185] = "1spU\u0004@/.2\u0000aF#7\u0012\u000b\u001a\\$*(\u000b\u001dLNr5\u0016\u0019Cs.,\r\u0001LN4tV^X3*)\u0014\u000b=";
        objectArray[186] = "\u001e\u0000\u001cW\u0015q\u0014Z\u0010Y{}\b]FQ\u0000\u0016\u001d\b\u001eS\u0006+\u0000\u0003HD{";
        objectArray[187] = "P'I4Oc\u0000:\b,\u0000\t#\bp\u001an\tP'I4Oc\u0000:\b,\u0000";
        objectArray[188] = " #[6)Q *^:\u0010H|f{1tTw\u001a\u001felUq`\u001d ,V\u001a";
        objectArray[189] = "j!\u000fL\u000eUi,\u001c\u001bC9/z9\\HP\"\u001dILX\bc}\u0014^NV)\u001dILX\bc}\u0014^NV)\u001d";
        objectArray[190] = "- Tm\"\"/ 8p?;\"&TBl\u007f~~8h->$?Jum)&A";
        objectArray[191] = "C/]\u00160\u001f\u0016{\u0001\t\t\u056fxz\tW2\u001a\u001b&@\u0002fZ";
        objectArray[192] = "\u0019\u0007A+\u001bH\u001aY_ \u0010uZ\u000fD4\u000f\u000eMbTd\u0014\u001fK\u0019YhI\u000e \f\u00078\u001f\u001e[\u0001\u000be\u000eu";
        objectArray[193] = "tk\u001fT-e(3W\bRz(-O\b>Hxo\u0011PR~'6JPhx>4@o";
        objectArray[194] = "`\u0003@Naz7^ADb\n6\u000b\u0001lc{Y[\u0014D4wi\u0005\u0013\u001e6\n";
        objectArray[195] = "}9\u0017\u001cw4(mK\u0003N\u04cdF0\u001d\u0005>k%i\u0004\r2";
        objectArray[196] = "\u0010K\u0001?}\u0014\u0012\u0011U:ruBZ\b.o\u0018)\u0019\u000e#k\u001bH\u001bTwn\u0014)";
        objectArray[197] = "\u00137^+#\"\u0017pK*(\u001dp\u0001h\u0006\u001cG*uU:0o\u0015q\u0012/1d";
        objectArray[198] = "\u000eX43|v\u0013Yfa\u0011\u047au\u0003&8xeLG;b}\u0004\u000eX43|v\u0013Yfa\u0011";
        objectArray[199] = "#\u001br\\\u007fm%\u000fc_z\u0007\u007f\tvGqkM[3\u001e+9\u001a]wFm;*\\4_p:\u001a";
        objectArray[200] = "_GUd\u001b\u0019B\u0007Bfe\u000eODLe\t<\u0019\u0001\u0011=Uk\u001cI\u0016k\u0004RXTLne";
        objectArray[201] = "\u001eC\u0013t[^HF\u0015,\u001a>B@\frFRp\u0014H\"\u001c\u000e'\u0017Mn]U]\u0015\b.^>LA\u0019*J\u0006^D\u001dc!";
        objectArray[202] = "w\u00112yf\f{\u0017.l\u0005#Lz3kg\u001aw\u0015?m{\u000f";
        objectArray[203] = "+ V2]81=E38k/?Hgo<vl\u0015\u000b]w4kI6Gj'j";
        objectArray[204] = "czxnk(nofn\u00132hQzfr(`\nmpzvd2\u007fu~?\u000f";
        objectArray[205] = "q7XWinem\u0015]S{p.JK?I!j\u0010\u0016k\u001e$=KV\"#-lE^2\u001e##\u0010E2'g>J@S";
        objectArray[206] = "\r:Cct\u007f\u0005\u007fWbx@k@n\u0003D@\r:Cct\u007f\u0005\u007fWbx";
        objectArray[207] = "\u0017\u0005E<!:N\u0019^gB\u051ap\rN4z>H\u001fK03U";
        objectArray[208] = "l\u000fg?\u0000]?\u0017`4lMS\u001be/T\nk\t`+\u001da8\u001c`~\u0007Y*\u0019d7l";
        objectArray[209] = "\u00171\u001cLk}Be@SR\u00aa,f\u0012Hj=E,\u0012X#";
        objectArray[210] = "O\u000fI4p8\u001a\u0017\u0017' \\\u0013\u0003P$w0!S\u0015x,lvWO ,7\u0015WB#}ev";
        objectArray[211] = "]Yr<<K\b\r.#\u0005\u014af\u000e|8=\u000b\u000fD|(t";
        objectArray[212] = "tX|$\u001f\u0013iY.vr\u03a5\u000f\u0003n/\u001b\u00006Gsu\u001ea1L%|\u0013XuQ\u007fyr_~\u0007vtK\u001bc]s\u0015L\u00105T~,\b\roQ\u001f+\u0003[f\\&o\u001e\u0001c=dp\u0011PbOyqC\u0002\u000f";
        objectArray[213] = "{VjWGee\u001e|Z\"df\u001bYMDwK\nvEBw\u000bWfJYyl\u0017,H\\\u000b";
        objectArray[214] = "\u0014V5\u001d[vA\u0002i\u0002b\u00bd/\u0001;\u0019Z6FK;\t\u0013";
        objectArray[215] = "6S\u0001RA\u0005c\u0007]Mx\u03c7\rZ\u000bK\bZn\u0003\u0012C\u0004";
        objectArray[216] = "\u0002u\u007f\ff6Khg\u001a7_Tjx2,6Cge\u0016-_\u0002fa\r6;W~?\u001ef_";
        objectArray[217] = "v\tDmp\u0012!\u0017P8\u001f\r|\u0003Y:HY&Q\u0004g\u001f\u000fx\u001cFlo\u001b\"QL";
        objectArray[218] = "6\r\u0010J`\u0015r\u0011M\u0012\u0011\u000e2\u0019\u0015\u0011x\rHOI\u000bm\u00022M\fKni";
        objectArray[219] = "\u0003VZ+~1\u0004V\u0001<\u001c\"SY`.v\u0010RIG2z$D5\u0002)b9^N\u0003?l+]5G-}7AXI(d7?";
        objectArray[220] = "S\u001fD{sLQ\u001f(fnU\\\u0019DT=\u0011\u0007D(:=\u0012V\u0002Cm\u007f\u0017@~";
        objectArray[221] = "U*\f1\u00067\fj\u0019~XZ\u0012;\u000f|S\u001d\u0002R[p^!\u001e5\u001b:\\$lk\u0013f\u000eb\u00012SsA<l";
        objectArray[222] = "s\b;\u0013b#zQe\f=G$V6\u0016k\u0010{\u000ebB\u0007~uJ)\tu{.\t'L";
        objectArray[223] = "&R\u0000_/\u0004s\u0006\\@\u0016\u03c7\u001d\u000fV\u0012-AgS\u000eZq>m\u000e\u0015G,Fm^SC\u0016";
        objectArray[224] = "u88qY\u001f ldn`\u03fbN12h\u0010@-h+`\u001c";
        objectArray[225] = "=.\bK^|#f\u001eF;} c.JAs+p*WWn-\u001f\u001eZR*&'\f_VcM/\u0004V@`*oNTE\u0012";
        objectArray[226] = "\u000b\u0003MAMs\u0015^\u000f\u0014(a\u0019G/\u0017Ls\u0019a>4(4IG\r\u0015R6\f\u0007\u000e~";
        objectArray[227] = "NHmh\u001f:\u001b\u001c1w&iu\u0019q(Mb\t_`*M\u0000HT<~D|\u000eE>~&";
        objectArray[228] = "yVh:;W&Vh50=/Qk\u000b=A\u001eUs76=z\u0001k60GxD+5[";
        objectArray[229] = "]k6B#j\b?j]\u001a\u0516f<8F\"*\u000fv8Vk";
        objectArray[230] = "b\u0017_]`K>O\u0017\u0001\u001fT>Q\u000f\u0001sfj\u0012QV%1j\u0013T\fcZ=QQ\u001a\u001f";
        objectArray[231] = "\u0018m@)8u\\m\u00167,\u001e@/5=1{PTIal%^.\u00159$y!j\ta5\u007f\u0018.\u0014;0\u001e";
        objectArray[232] = "+y:u\u001bvqxi)M\u0015\u04b2\u0007j/O\u007fnl=mJi\u0012";
        objectArray[233] = "\f\tl^.)Y]0A\u0017\u03927^bZ/i^\u0014bJf";
        objectArray[234] = "!o/6\u0002]</84|J1l67\u0010xa/fjB/e.f,\u0005Dgj)3\u001e/bal9\u001d\u0016&|6<|";
        objectArray[235] = "\u0019D\"Foo\u0010\u001d|Y0\u000bN\u001a/Cf\\\u0011Bz\u0018\n2\u001f\u00060\\x7DE>\u0019";
        objectArray[236] = "ry\n\nHHf#G\u0000r]s`\u0018\u0016\u001eo\"$BKO8'#\u0005\u0003\tJ\"xF\rL8 mB\u0018\u0013\u0001dp\u0018\u001dr";
        objectArray[237] = "K[\u001f\u0018j\u001fI[s\u0005w\u0006D]\u001f7$B\u001b\u000bs\u001de\u0003BD\u0001\u0000%\u0014@:";
        objectArray[238] = "9\u0001#zk.+\u0004'3\u0000j(\f/Bkz;U!zy\u007f?\u001cJ";
        objectArray[239] = "-OB\u001d\u001cEx\u001b\u001e\u0002%\u049b\u0016\u0018L\u0019\u001d\u0005\u007fRL\tT";
        objectArray[240] = "/\u001cuQuj=\u0019q\u0018\u001e.#4{\u0016s(\u000f\u0019g\u0004\u001e9(\u0019$\u0002&+-\u001dmi";
        objectArray[241] = "AJ:\u001c\u0018\u0007\\\n-\u001ef\u0010QI#\u001d\n\"\u0003\u0004}FfLRV%\u0000\u0006\u001aWP}Af";
        objectArray[242] = "HRlC\u0005'\u0014\u001b9\u0017ED\u0010\f;\u0002W!\u001c\f,\u0011^DA\u001b0\u0003H#\u0001Q2\u0006:}IVkGY!\u0000\u0003?\u0007:";
        objectArray[243] = "\u0015\u00109C\u007fK\u001c\u0005:F0;I\u0010)\u001ciW{@jA5\n,D9\u0004i\u000b\u001d\u001c8\u00015I,";
        objectArray[244] = "#{^,2\u0018~x^\u007f9|u(DX)\u0006s/Yp5\u0000kEEk-\u001ad7X+:\u0018\u001a|\u0006/>\u0000q+D*(|";
        objectArray[245] = "m|\u0004y@T8(Xfy\u046fV+\n}A\u0014?a\nm\b";
        objectArray[246] = "J.\u007f/\u0001m\u001fz#08\u045dqyq+\u0000-\u00183q;I";
        objectArray[247] = "X\u001d\f\u0001UlJ\u0018\bH>*Z\u0015\u0018Ty:3L\fR\u0004)\u0003\u0012\u000b\b\u0006TX\u001d\f\u0001UlJ\u0018\bH>";
        objectArray[248] = "\u000362@\u0003\fTk3J\u0000|U>s\u007f\u0005\u0018G>\u000f\u001c\u0005\u0017\u0000.?B\u0002M\u0002S";
        objectArray[249] = "\u000be-z-W\u000bh.+\u007f4Ja1\u0003/HHg9F\u007fWV:\"%\u007fZUkpF";
        objectArray[250] = "YfUH+H\f2\tW\u0012\u0558b1[L*\b\u000b{[\\c";
        objectArray[251] = "NMJf'P\u0012[\u0011e)>\u0018]\\I:E\u000bWEL X\u000bjMd+S\r]Z\u00027\u000f\nMEl)G\u001c@ ";
        objectArray[252] = "B\f\u001ez\u0006q\u001f\u000f\u001e)\r\u0015\u001aI18\u0005r\u00012\u0005=\u0019s\u0005@\u0018}\u000eq{\f\tx\ttBH\u0014\"\f\u0015";
        objectArray[253] = "}L\rdFA`M_6+]\u0006\u0018Te\u0010L|D\f-L38XT<J\n|E\u000e9+";
        objectArray[254] = "\u007f1#\u00055\u0011rwr\u000fI\u0018d=\u0018Tt\u0001q&bV1ArM\"S5\u0001f7 \u0016u\u0002\rw%\u00125\u0016wu`R6}";
        objectArray[255] = "+<\u0018,L|6|\u000f.2k;?\u0001-^Yir_q20'y\b+\u000bt:#\rJ";
        objectArray[256] = "LLfI#E\u0019\u0018:V\u001a\u011cw\u001bhM\"\u0005\u001eQh]k";
        objectArray[257] = "bbeno|o4r,\u0010\u013b\u000bb&&+oq>~nw\u00101n`j{j3+ i\u0010";
        objectArray[258] = "-6\u007f\u001d\u001d\u001307-Op\u02dcVmm\u0016\u0019\u0000o)pL\u001ca-6\u007f\u001d\u001d\u001307-Op";
        objectArray[259] = "13(G&\ndgtX\u001f\u012c\nd&C'Jc.&Sn";
        objectArray[260] = "x$8xP\u0011(#%?T/;33a\u0015S,$\u0007m\u0012S 83{n\u0016; .a\u0015\u0017-.<bnS?? ~\u0003]:& \u0000";
        objectArray[261] = "EUAe\u001bzG\u000f\u0015`\u0014\u001b\u0004CY\u001dHr\u0017\u0004X-\u0016uM\u0006% \u001cpFC\u0015~\u001b*D>\u001blOr\u001d\u0007_q\u0015w|";
        objectArray[262] = ")\t\u001c\u0012$_3\u0014\u000f\u0013A\f-\u0016\u0002G\u0016[tDY+$\u00106B\u0003\u0016>\r%C";
        objectArray[263] = "{e}x\u0017B.1!g.\u01c2@2s|\u0016\u0002)xsl_";
        objectArray[264] = "\u0012(rVH-J)w\n\n\u001cJ8gK\u0011`L>\n\bInU&x\u000f\u0000dF \n";
        objectArray[265] = "4shJ\u0005e?$0J81:y3Yofd+m5\u0001=1i+K\u0000ecdf";
        objectArray[266] = "L)]sn\u0017DlIrb(/^}O*\u0012\u0019/Lp\"W\r.@";
        objectArray[267] = "6nn,\u0018744:)\u0017Vqln)\u001b-\u000fk75\u001c=tf;h\rV";
        objectArray[268] = "\u0019aRF\u001dZEw\tE\u00134OqD|\u0014RAx\\K3SF`bO\u001bXMfUX}D\u0011aEG\u0013ZYwH\"";
        objectArray[269] = "5uCKSP8y\u001eZ8B7$\"\u001cQ@a5\u0012BV\u001acH\u001cP\u0002B:qXMXG[";
        objectArray[270] = "AvKd_!C,\u001faP@\u001bp^G\\<x$CdVpI|Ba\n2x";
        objectArray[271] = "zn\u001bTf,?{Q[\u007fG-`\rYk\u0010~8]\u0000>Gzn\u0001Gvzs?\u000fOf";
        objectArray[272] = "M\f\u001eK\u0011!\u0013\u000e\u0006RC\u001e\u001a\r\tPEIIP]\u0005\u0017\u001eMRTHPuO\u0016\u001bWK";
        objectArray[273] = "0Ho9Q&y_sk;7%^X?^5\u0006Ed\u001b]$)^oV\nbx\u0019a,V:0E\u001e=W1pI&/R59\"";
        objectArray[274] = "(sBe\u0010\u0016}'\u001ez)\u0217\u0013&\u0016$\u0012\u0013pz_qFS";
        objectArray[275] = "b`5\u0000)<\u007f \"\u0002W+rc,\u0001;\u0019 .r^Wpn%%\u0007n4s\u007f f";
        objectArray[276] = "0rd:?\\:(h4QT,7\u0003+7W,14<kwAr`%6\\,$?7;AA";
        objectArray[277] = "Ip@\u000e9\u000bDe^\u000eA\u0004]xS\u001a-m\u001f=B\u0000*\u0017\u001dx\u0002\u0003A\u0001U~L\u0004'\f@`L|";
        objectArray[278] = "H[M\u0001<YO\u0017\u0016W&e\u001eGW\"%\u0019\u0010VJ\u00028>\u0016PW\u0002/e\u001f\u0017J\u0005(\u001e\u0012\u001b\u0017\u0014C";
        objectArray[279] = "o\u001bD(\u0017yy\bA$-%\u0017\u000fQ-\u0015b/\u001dT)\\\t|\bT|F1n\rP5-";
        objectArray[280] = "<U&)c/z\u000e0=~\u0015y\u0013!=fml\u0013%=vd\u0005Pr7!h:X7# d\u0005Su'a~\u007fQ0gb\u0015<S$g`*4\u00160fl\u0015";
        objectArray[281] = "\u0004)|YX\u0013\t'+\u001bb\u001e\u0014)w\u0005\u000b\u001dn\u007f+\u001f\u001e\u0012\u0014}n_\u001dy";
        objectArray[282] = "\u0010A8W\u001cU\u001a\u001b4Yr\\\u0006\u001eyPr\u000b\u001c\u0012aK\u001cW\nIbEr";
        objectArray[283] = "?bt<n\\\"c&n\u0003\u03caD9f7jO}}{mo.zv-db\u0017>kwa\u0003U!d&`qH 6t\r";
        objectArray[284] = "WJM%\u00145TG^rYY\u0007\u001a^O\u00150\u0005LO\u007fK7_N2qYc\u0007\u0017\u000b5D9\u0002v";
        objectArray[285] = "%@~\u001f&<p\u0014\"\u0000\u001f\u0103\u001e\u0017p\u001b'|w]p\u000bn";
        objectArray[286] = "Q\u0004Iy\\\u007fLD^{\"hA\u0007PxNZ\u0011K\u000e.\u001e\r\u0015E\u0000c[f\u0017\u0001O|@\r\u0011\u0012[%_=O\u0015\u0001'\"";
        objectArray[287] = "H+V]8\u0005UkA_F\u0012X(O\\* \u000em\u0012\u000b~w\u000fiSG-\r\r,\u0013DF";
        objectArray[288] = ".`]\roej|\u0000U\u001eB\fQeqU\u0019.`]\roej|\u0000U";
        objectArray[289] = "#Z6e\u0001c.Vktjy1\n-f\u0016\u007f7gn>\u0018f/\u0015iw\u0012u)g";
        objectArray[290] = ".\nciR=t\u000b05\u0004^\u02fet3sT:x\u0017ir\u0007f.";
        objectArray[291] = ")$;R7Z|pgM\u000e\u040d\u0012-1K~\u0005qt(Cr";
        objectArray[292] = "\u0001uU;\u0010%Ei\bca\u0015.KxC \u0012\u007fsIb\\(\u00037U?\u0004";
        objectArray[293] = "\u000e\u001eWX\u0017$RF\u001f\u0004h;RX\u0007\u0004\u0004\t\u0002\u001a]Shd\u0002X\u001b\b\u0012fG\u0018\u0018c";
        objectArray[294] = "wM\u001e-r\u001f\"\u0019B2K\u0181L\u0018Jlp\u001a/D\u00039$Z";
        objectArray[295] = "\u001e>jbV\u0001\u001c#:m(\u0007\u001a-;jD5M`f<(XJ-'fRZ\u000fm$\r";
        objectArray[296] = "\bD:q\u0007C\u0000\u0001.p\u000b|{:\u001f\u00069|\bD:q\u0007C\u0000\u0001.p\u000b";
        objectArray[297] = "\u0016405gY\u001693d5:T<=ma:\u0016iocpQA+ju\f\u0003\u0011l>ugTSi(\t5^\u0014%egl@A4/\t";
        objectArray[298] = "}9g\u0004XS(m;\u001ba\u0236Fl3EZV%0z\u0010\u000e\u0016";
        objectArray[299] = "6;9\feCcoe\u0013\\\u0279\rl7\bd\u0003d&7\u0018-";
        objectArray[300] = "\u001cv?a\u000fX\u0001}ivr\n\u0003;M\u007f\u000e\u0004\u00126K~\u0016\u0002\u0014G1#B^\u0011=m{\n\u0002n~;p\u000e\n\u001e7rx\u0000\u001dn~:uN\u0018Qv\u007faO\u0014n";
        objectArray[301] = "\u0010\u00176@\u00137ECj_*\u01a6+@8D\u0012wB\n8T[";
        objectArray[302] = "\u000f%5GL\u0004\u0004rmGqP\u0001/nT&\u0007_}18HO\u0012sk\b\u0015B\u001brl";
        objectArray[303] = "aVI\u0002A=7SOZ\u0000]7UV?G'9^EdP11\u0000A\\B45I*";
        objectArray[304] = "[d_i\"'\u001e)Pwv\u001f\fuBsuH[/\u0013-\u0019&\\/Ekrq\u001e*S";
        objectArray[305] = "L\u001eI\u007fFXA\u0012\u0014n-_EjRoDR\"\u001aB\u007f\u001c\u0013BGPiBY\"\u001aB\u007f\u001c\u0013BGPiBY\"";
        objectArray[306] = "cT\u0001{\u001e|6\u0000]d'\u01b9X\u0001\na\u001a7#\u0004\u0004~C&";
        objectArray[307] = "D\u001d0\u0017\u0006\u000f\u0011Il\b?\u051d\u007f\u000edV\u0000P\u0002\u00109\u0014U";
        objectArray[308] = "Z\f\u0001ZMAWJPP1HA\u0000:\u0001@MS\u0002]A\nOVp\n@QVZ\u0017J\nSS(@KQJ_O\u0000\u0001SO-";
        objectArray[309] = "d&<\u0007\u0001v1r`\u00188\u038d_5hF\u0007)\"+5\u0004R";
        objectArray[310] = "d]mU\u0012\u00051\t1J+\u0145_\ncQ\u0013E6@cAZ";
        objectArray[311] = "w)F3&(>>ZaL7i?Z&41k*K1\u00010s\"K-\u0012;dC\u0006f|mp9Z>41\u000fz\tg&*d-Kb0V6>V'pf7}O:qV";
        objectArray[312] = "\u0016M5\u001a\u007f\u0000HGe\u001f\u001e\u0395w^j^f\u0007\u000e\fr\t!";
        objectArray[313] = "b^NJ\u001d\u001ep[J\u0003vDnSAr\u0012\u0019hVNK\u0004AyW'\u0016\bHf\u000e[\u0014\u0017A02L\u001e\u001f\u001eb\n^\u001b\u001bW\t";
        objectArray[314] = "\u000f'%KJZZsyTs\u03a34p+OK\u001a]:+_\u0002";
        objectArray[315] = "w,\u0004\u000fSsm1\u0017\u000e6 s3\u001aZaw*`C6S<hg\u001b\u000bI!{f";
        objectArray[316] = "\u0011\u0003+\u001fsfE\t,Kr\t\u03c8es\u0013!tT\u001brKsy\u0019e";
        objectArray[317] = "Wc6d&\u0005\u000bkql\u001a]\\{)jvo\u000b7v4\u001aYS`,2 _Jb&\rsW\u0000h7nqJPgI";
        objectArray[318] = "\t\u0019f]\\'_FtPAJ\\ZlEa-MFiWW\u0010]KyS]%TM\u0005\nJ*KRbJ\u0000(N 5K[1BGu\u0001Y40\u0010tZ@8WP>XEJ\u0000QeAI-@\u001bgD;zA@~H\\:\u000bB{:\u0002t\u000bJyQU6\u000e\\\u0005\u0000\u00066LK\u007f\u0002CvO ?\u0007G6[Z=B\u000750\\{[G4]R~BGJ";
        objectArray[319] = "\u0016\u0005sJ|n\u0014_j\u001e<\u0010@\u000erf|uH\u0019USo{L\u0018\u000e@g|W\u0013kBg\u0010A^oEmkLR2T\u0006";
        objectArray[320] = "wV]~;\u0002u\f\t{4c#[E|4\u000e5=W;4\t%FZ7i\u0018N";
        objectArray[321] = "\\\u00100WF#\tDlH\u007fcgMf\u001aDf\u001d\u0011>R\u0018\u0019^E?M\u0018t\b\u001a-@\u0005\u0019\u0017M!W\u001aw\t\u00057Z\u007f \u0006\u0019,J\u001bu\u001eG?\u001a\u007fe\u0019\u001d T\u0012k\u001c\u0004 *";
        objectArray[322] = "-o\u0011_ /!i\rJC-7y\u001aB8@sm\u0018\u001c>p-jB\u001eC~?>\u001aGz:\"d\u001f&";
        objectArray[323] = "e6\u0017#.!ms\u0003\"\"\u001e3a\u0007E\u001cT\\6Fc/u&4\u0003#,\u001e";
        objectArray[324] = "'4G{af>?W-]g&5A|\n2vd\u0019\u0010;m81\u0019-ge\u007f9";
        objectArray[325] = "\u001e(8U&TK|dJ\u001f\u03a5%\u007f6Q'\u0014L56An";
        objectArray[326] = "UJ:kj\u0006OW)j\u000fUQU$>X\u0002\b\u0007xRjIJ\u0001%opTY\u0000";
        objectArray[327] = ")\u0000>Rq\u0015+ZjW~tk\n(G\u001fN-\u0017&AeLhW%*";
        Object[] objectArray2 = objectArray;
        objectArray[328] = "\rIbC\u001bvHY2@+.\u001c <X\u00144J\u001a7\u000fL4";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Nametags.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                Nametags.j[n] = clazz = Class.forName(k[n]);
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
        Field field = Nametags.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Nametags.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Nametags.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = Nametags.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Nametags.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Nametags.o(clazz3, string2, clazz2)) != null) {
                    Nametags.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Nametags.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Nametags.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Nametags.D(536957434325556L, 0L);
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
        Method method = Nametags.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Nametags.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Nametags.C(l, l2);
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
                clazz3 = Nametags.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Nametags.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Nametags.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Nametags.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Nametags.D(536957434325556L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Nametags.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Nametags.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Nametags.D(536957434325556L, 0L);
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
            if (c == '\u00c6' || c == '\u00dd' || c == 'i' || c == 'a') {
                field = Nametags.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c6' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00dd' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'i' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Nametags.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ec' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Nametags.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Nametags" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Nametags.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Nametags.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Nametags.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

