/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix3x2f
 *  org.joml.Matrix3x2fc
 */
package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.awt.Font;
import java.awt.font.FontRenderContext;
import java.awt.image.BufferedImage;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_11231;
import net.minecraft.class_2583;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_5225;
import net.minecraft.class_5251;
import net.minecraft.class_5348;
import net.minecraft.class_5481;
import net.minecraft.class_8030;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;
import org.rusherhack.client.AutoCloseableImpl;
import org.rusherhack.client.api.accessors.render.IMixinGuiGraphics;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.CustomFont;
import org.rusherhack.client.impl.render.Render$3;
import org.rusherhack.client.impl.render.Render$4;
import org.rusherhack.client.impl.render.Render$5;
import org.rusherhack.client.impl.render.Render$6;
import org.rusherhack.client.impl.render.Render$9;
import org.rusherhack.client.impl.render.Render$10;
import org.rusherhack.client.impl.render.NamedImpl;
import org.rusherhack.client.impl.render.Render$18;
import org.rusherhack.client.impl.render.Render$24;
import org.rusherhack.client.impl.render.Render$29;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class FontRendererImpl
implements IFontRenderer {
    private final AutoCloseableImpl field54;
    private int field441;
    private class_332 K;
    private boolean invoke96;
    private final Map<Integer, Font> field397;
    private final class_5225 string52;
    private Font string87;
    private static final int field51;
    private double field540;
    private int method7;
    private static final int field170;
    private double field217;
    private static final int field108;
    private int decode11;
    private static final int q = 1;
    private static final float string128 = 0.5f;
    private final Map<Render$5, Double> field142;
    private int field506;
    private boolean field214;
    private static final double D = 0.7777777777777778;
    private static final int field45;
    private static final int field234;
    private NamedImpl string110;
    private static final int field515;
    private static final int u = 0;
    private int field601;
    private int field470;
    public static final FontRendererImpl field339;
    private final Map<Render$5, Render$29> invoke111;
    private final Map<Render$5, Render$6> field617;
    private static String[] string158;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;
    private static final Object[] k;
    private static final String[] l;

    @Override
    public void setDefaultShadowState(boolean bl) {
        long l = b ^ 0x33C1337A9AA0L;
        boolean bl2 = bl;
        FontRendererImpl c_416E32 = this;
        c_416E32.invoke96 = bl2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private class_1011 string30() {
        long l = b ^ 0x1B07CB96B0BL;
        String[] stringArray = FontRendererImpl.field485();
        try {
            class_1043 class_10432;
            try {
                class_10432 = this.field54.invoke126();
                if (stringArray == null) return class_10432.method_4525();
                if (class_10432 == null) return null;
            }
            catch (IllegalStateException illegalStateException) {
                throw FontRendererImpl.a(illegalStateException);
            }
            class_10432 = this.field54.invoke126();
            return class_10432.method_4525();
        }
        catch (IllegalStateException illegalStateException) {
            throw FontRendererImpl.a(illegalStateException);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    private void field120() {

    }
    @Override
    public double getFontHeight() {
        long l = b ^ 0x5E2BD1F3E9F5L;
        return this.field540;
    }

    private double string51(int n, class_2583 object) {
        Object object2;
        block11: {
            Render$5 c_1F811C;
            FontRendererImpl c_416E32;
            block12: {
                FontRendererImpl c_416E322;
                int n2;
                String[] stringArray;
                block9: {
                    block10: {
                        long l = b ^ 0x7F6E62714C68L;
                        stringArray = FontRendererImpl.field485();
                        n2 = n;
                        c_416E32 = this;
                        try {
                            try {
                                c_416E322 = c_416E32;
                                if (stringArray == null) break block9;
                                if (c_416E322.string87 != null) break block10;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw FontRendererImpl.a(illegalStateException);
                            }
                            return 0.0;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw FontRendererImpl.a(illegalStateException);
                        }
                    }
                    c_416E322 = c_416E32;
                }
                FontRendererImpl c_416E323 = c_416E32;
                c_1F811C = c_416E323.field395(n2, c_416E323.string124((class_2583)object));
                object2 = object = c_416E322.invoke111.get(c_1F811C);
                try {
                    try {
                        if (stringArray == null) break block11;
                        if (object2 != null) {
                        }
                        break block12;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw FontRendererImpl.a(illegalStateException);
                    }
                    return ((Render$29)object).invoke90();
                }
                catch (IllegalStateException illegalStateException) {
                    throw FontRendererImpl.a(illegalStateException);
                }
            }
            object2 = c_416E32.field142.computeIfAbsent(c_1F811C, c_416E32::invoke6);
        }
        return (Double)object2;
    }

    private int string124(class_2583 class_25832) {
        int n;
        block8: {
            int n2;
            block9: {
                String[] stringArray;
                block6: {
                    block7: {
                        long l = b ^ 0x5F5F04C7B512L;
                        FontRendererImpl c_416E32 = this;
                        n2 = 2 & 5;
                        stringArray = FontRendererImpl.field485();
                        try {
                            n = class_25832.method_10984();
                            if (stringArray == null) break block6;
                            if (n != 0) {
                            }
                            break block7;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw FontRendererImpl.a(illegalStateException);
                        }
                        n2 |= 2 ^ 3;
                    }
                    n = class_25832.method_10966() ? 1 : 0;
                }
                try {
                    if (stringArray == null) break block8;
                    if (n != 0) {
                    }
                    break block9;
                }
                catch (IllegalStateException illegalStateException) {
                    throw FontRendererImpl.a(illegalStateException);
                }
                n2 |= 2;
            }
            n = n2;
        }
        return n;
    }

    private boolean invoke11() {
        Object object;
        long l = b ^ 0xCEC6E671B85L;
        FontRendererImpl c_416E32 = this;
        Object object2 = c_416E32.field601;
        String[] stringArray = FontRendererImpl.field485();
        block4: while (true) {
            object = object2 <= 0 ? 512 : (Object)(object2 * 2);
            do {
                Object object3;
                block7: {
                    block8: {
                        object2 = object;
                        try {
                            try {
                                object3 = object2;
                                if (stringArray == null) break block7;
                                if (object3 > 4096) {
                                }
                                break block8;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw FontRendererImpl.a(illegalStateException);
                            }
                            return (3 >> 2) != 0;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw FontRendererImpl.a(illegalStateException);
                        }
                    }
                    object3 = c_416E32.field402((int)object2);
                }
                if (object3 == 0) continue block4;
                object = 3 >> 1;
            } while (stringArray == null);
            break;
        }
        return (boolean)object;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private Font field428(int n2) {
        long l = b ^ 0x3B70D4ADF5BCL;
        int n3 = n2;
        FontRendererImpl c_416E32 = this;
        return c_416E32.field397.computeIfAbsent(n3, n -> {
            block11: {
                block10: {
                    String[] stringArray;
                    block8: {
                        block9: {
                            l = b ^ 0x221447097348L;                            c_416E32 = this;
                            n2 = 3 >> 2;
                            stringArray = FontRendererImpl.field485();
                            try {
                                n3 = n & 5 >> 2;
                                if (stringArray == null) break block8;
                                if (n3 != 0) {
                                }
                                break block9;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw FontRendererImpl.a(illegalStateException);
                            }
                            n2 |= 3 & 5;
                        }
                        n3 = n & 2;
                    }
                    try {
                        try {
                            if (stringArray == null) break block10;
                            if (n3 != 0) {
                            }
                            break block11;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw FontRendererImpl.a(illegalStateException);
                        }
                        n3 = n2 | 2;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw FontRendererImpl.a(illegalStateException);
                    }
                }
                n2 = n3;
            }
            return c_416E32.string87.deriveFont(n2, (float)((double)c_416E32.field441 / 2.0 * 4.0));
        });
    }

    private double invoke6(Render$5 object) {
        Object object2;
        long l = b ^ 0x3677387CAAE1L;
        FontRendererImpl c_416E32 = object2;
        object2 = object;
        object = c_416E32;
        String string = new String((char[])FontRendererImpl.d("\u00e5", (int)FontRendererImpl.d("R", (Object)object2, (long)-8099018389735641630L, (long)l), (long)-8090114053541344026L, (long)l));
        object2 = FontRendererImpl.d("R", (Object)object, (int)FontRendererImpl.d("R", (Object)object2, (long)-8101985373569889127L, (long)l), (long)-8091462520148373613L, (long)l);
        boolean bl = (3 >> 1) != 0;
        FontRenderContext fontRenderContext = new FontRenderContext(null, bl, bl);
        return (double)(FontRendererImpl.d("R", (Object)FontRendererImpl.d("R", (Object)FontRendererImpl.d("R", (Object)object2, (Object)fontRenderContext, (Object)string, (long)-8102489410467929351L, (long)l), (int)(3 ^ 3), (long)-8098834707415701645L, (long)l), (long)-8097688386154280071L, (long)l) / 4.0f);
    }

    private List<Render$3> method22(List<Render$3> object) {
        long l = b ^ 0x12664BB290C6L;
        FontRendererImpl c_416E32 = iterator;
        Iterator iterator = object;
        object = c_416E32;
        ArrayList<Render$3> arrayList = new ArrayList<Render$3>(iterator.size());
        double d = Math.toRadians(((Integer)CustomFont.field543.getValue()).intValue());
        double d2 = ((Float)CustomFont.method40.getValue()).floatValue();
        double d3 = Math.cos(d) * d2;
        d = Math.sin(d) * d2;
        int n = (Integer)CustomFont.string118.getValue();
        Iterator iterator2 = iterator = iterator.iterator();
        while (true) {
            if (!iterator2.hasNext()) break;
            Render$3 c_06B19D = (Render$3)iterator.next();
            iterator2 = iterator;
            int n2 = c_06B19D.field148() >>> 24;
            n2 = n * n2 / 255;
            arrayList.add(new Render$3(c_06B19D.string122(), c_06B19D.string89() + d3, c_06B19D.field224() + d, n2 << 24));
        }
        return arrayList;
    }

    @Override
    public boolean isBuilding() {
        long l = b ^ 0x33F865278F89L;
        return this.field214;
    }

    private int string24(int n, class_2583 object) {
        long l = b ^ 0x153A9C1C6195L;
        FontRendererImpl c_416E32 = object2;
        Object object2 = object;
        object = c_416E32;
        object2 = ((class_2583)object2).method_10973();
        try {
            if (object2 == null) {
                return n;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw FontRendererImpl.a(illegalStateException);
        }
        return n & -16777216 | ((class_5251)object2).method_27716();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private /* synthetic */ boolean lambda$collectGlyphRuns$3(double[] dArray, double d, List list, double d2, int n, int n2, class_2583 class_25832, int n3) {
        int n4;
        Render$29 c_FA591D;
        block10: {
            FontRendererImpl c_416E32;
            String[] stringArray;
            block9: {
                long l = b ^ 0x36E25CA2C206L;
                stringArray = FontRendererImpl.field485();
                int n5 = n2;
                c_416E32 = this;
                try {
                    Object object;
                    int n6;
                    try {
                        n6 = n3;
                        object = 10;
                        if (stringArray == null) return n6 != 0;
                        if (n6 != object) break block9;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw FontRendererImpl.a(illegalStateException);
                    }
                    n6 = 3 >> 1;
                    dArray[3 >> 2] = d;
                    object = true;
                    return n6 != 0;
                }
                catch (IllegalStateException illegalStateException) {
                    throw FontRendererImpl.a(illegalStateException);
                }
            }
            c_FA591D = c_416E32.e(n3, class_25832);
            try {
                try {
                    n4 = c_FA591D.method38();
                    if (stringArray == null) return n4 != 0;
                    if (n4 != 0) {
                    }
                    break block10;
                }
                catch (IllegalStateException illegalStateException) {
                    throw FontRendererImpl.a(illegalStateException);
                }
                list.add(new Render$3(c_FA591D, dArray[2 & 5], d2 + c_416E32.field217, c_416E32.string24(n, class_25832)));
            }
            catch (IllegalStateException illegalStateException) {
                throw FontRendererImpl.a(illegalStateException);
            }
        }
        int n7 = 2 & 5;
        dArray[n7] = dArray[n7] + c_FA591D.invoke90();
        n4 = 5 >> 2;
        return n4 != 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void invoke32() {
        block5: {
            class_1043 class_10432;
            block4: {
                long l = b ^ 0x4C40EE332DADL;
                String[] stringArray = FontRendererImpl.field485();
                try {
                    try {
                        class_10432 = this.field54.invoke126();
                        if (stringArray == null) break block4;
                        if (class_10432 == null) break block5;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw FontRendererImpl.a(illegalStateException);
                    }
                    class_10432 = this.field54.invoke126();
                }
                catch (IllegalStateException illegalStateException) {
                    throw FontRendererImpl.a(illegalStateException);
                }
            }
            class_10432.method_4524();
        }
    }

    /*
     * WARNING - void declaration
     */
    private void string87() {
        CallSite callSite;
        long l = b ^ 0x7C262904A824L;
        FontRendererImpl c_416E32 = this;
        CallSite callSite2 = callSite = 32;
        try {
            while (true) {
                if (callSite2 < 127) {
                    int n = 3 >> 1;
                    FontRendererImpl.d("R", (Object)c_416E32, (Object)new Render$5((int)(++var0_2), 5 >> 3), (3 & 4) != 0, (long)-8251988194146530273L, (long)l);
                    callSite2 = var0_2;
                    continue;
                }
                break;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-8266560123683205383L, (long)l);
        }
    }

    @Override
    public void end() {
        block4: {
            FontRendererImpl c_416E32;
            block5: {
                long l = b ^ 0x742C5F010569L;
                String[] stringArray = FontRendererImpl.field485();
                try {
                    try {
                        c_416E32 = this;
                        if (stringArray == null) break block4;
                        if (c_416E32.isBuilding()) break block5;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw FontRendererImpl.a(illegalStateException);
                    }
                    long unused0 = 0x64A990691362EE23L ^ l;
                    throw new IllegalStateException(ElementBase.$("<enc:7a08da83>"));
                }
                catch (IllegalStateException illegalStateException) {
                    throw FontRendererImpl.a(illegalStateException);
                }
            }
            c_416E32 = this;
        }
        this.field214 = (3 ^ 3) != 0;
        c_416E32.K = null;
    }

    private void field405() {
        long l = b ^ 0x2CE664DE8AC1L;
        FontRendererImpl c_416E32 = this;
        FontRendererImpl c_416E322 = this;
        FontRendererImpl c_416E323 = this;
        FontRendererImpl c_416E324 = this;
        c_416E324.invoke111.clear();
        c_416E324.field142.clear();
        c_416E324.field617.clear();
        c_416E323.field397.clear();
        c_416E323.field54.string39(null);
        c_416E323.string110 = null;
        c_416E322.string87 = null;
        c_416E322.field540 = Math.max(1.0, (double)this.field441 / 2.0);
        this.field217 = this.field540 * 0.7777777777777778;
        this.field601 = 2 & 5;
        this.field506 = this.field601;
        this.field470 = 2 & 5;
        c_416E32.method7 = this.field470;
        c_416E32.decode11 = 5 >> 3;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private /* synthetic */ boolean lambda$prepareGlyphs$2(Set set, List list, int n, class_2583 class_25832, int n2) {
        FontRendererImpl c_416E32;
        String[] stringArray;
        block12: {
            long l = b ^ 0x5A29095EB358L;
            stringArray = FontRendererImpl.field485();
            int n3 = n;
            c_416E32 = this;
            try {
                Object object;
                int n4;
                try {
                    n4 = n2;
                    object = 10;
                    if (stringArray == null) return n4 != 0;
                    if (n4 != object) break block12;
                }
                catch (IllegalStateException illegalStateException) {
                    throw FontRendererImpl.a(illegalStateException);
                }
                int n5 = 3 & 5;
                object = n5;
                n4 = n5;
                return n4 != 0;
            }
            catch (IllegalStateException illegalStateException) {
                throw FontRendererImpl.a(illegalStateException);
            }
        }
        FontRendererImpl c_416E322 = c_416E32;
        Render$5 c_1F811C = c_416E322.field395(n2, c_416E322.string124(class_25832));
        try {
            try {
                boolean bl;
                try {
                    try {
                        bl = c_416E32.invoke111.containsKey(c_1F811C);
                        if (stringArray == null) return bl;
                        if (bl) return true;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw FontRendererImpl.a(illegalStateException);
                    }
                    bl = set.add(c_1F811C);
                    if (stringArray == null) return bl;
                }
                catch (IllegalStateException illegalStateException) {
                    throw FontRendererImpl.a(illegalStateException);
                }
                if (!bl) return true;
            }
            catch (IllegalStateException illegalStateException) {
                throw FontRendererImpl.a(illegalStateException);
            }
            list.add(c_1F811C);
            return true;
        }
        catch (IllegalStateException illegalStateException) {
            throw FontRendererImpl.a(illegalStateException);
        }
    }

    private Render$29 e(int n, class_2583 object) {
        long l = b ^ 0x6D5865C6DA4CL;
        FontRendererImpl c_416E32 = object2;
        Object object2 = object;
        Object object3 = object = c_416E32;
        return ((FontRendererImpl)object3).field443(n, ((FontRendererImpl)object3).string124((class_2583)object2));
    }

    @Override
    public void scissorBox(double d, double d2, double d3, double d4) {
        long l = b ^ 0x1427969D5308L;
        FontRendererImpl c_416E32 = this;
        c_416E32.field120();
        c_416E32.K.method_44379(class_3532.method_15357(d), class_3532.method_15357(d2), class_3532.method_15384(d + d3), class_3532.method_15384(d2 + d4));
    }

    @Override
    public boolean getDefaultShadowState() {
        long l = b ^ 0x1D35425EBAB8L;
        return this.invoke96;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private Render$6 invoke17(Render$5 c_1F811C) {
        reference v3;
        double d;
        CallSite callSite;
        CallSite callSite2;
        Object object;
        long l;
        block10: {
            reference var9_10;
            block11: {
                CallSite callSite3;
                block9: {
                    l = b ^ 0x8511924CCA5L;
                    FontRendererImpl c_416E32 = object2;
                    CallSite callSite4 = FontRendererImpl.d("\u00e5", (long)-1596890597013537090L, (long)l);
                    object = new String((char[])FontRendererImpl.d("\u00e5", (int)FontRendererImpl.d("R", (Object)c_1F811C, (long)-1594626620844733530L, (long)l), (long)-1585801399019656542L, (long)l));
                    FontRendererImpl c_416E322 = c_416E32;
                    callSite2 = FontRendererImpl.d("R", (Object)c_416E322, (int)FontRendererImpl.d("R", (Object)c_1F811C, (long)-1599964117388711203L, (long)l), (long)-1589375310473516585L, (long)l);
                    boolean bl = (2 ^ 3) != 0;
                    Object object2 = new FontRenderContext(null, bl, bl);
                    object = FontRendererImpl.d("R", (Object)callSite2, (Object)object2, (Object)object, (long)-1600445923527654211L, (long)l);
                    CallSite callSite5 = FontRendererImpl.d("R", (Object)object, (int)(5 >> 3), (long)-1594530900560215753L, (long)l);
                    object2 = FontRendererImpl.d("R", (Object)object, (Object)object2, (float)0.0f, (float)0.0f, (long)-1611125159663986430L, (long)l);
                    var9_10 = FontRendererImpl.d("\u00e5", (int)(5 >> 3), (int)FontRendererImpl.d("\u00e5", (double)FontRendererImpl.d("R", (Object)object2, (long)-1585964888079004601L, (long)l), (long)-1602197618311861270L, (long)l), (long)-1597345082189794775L, (long)l);
                    callSite = FontRendererImpl.d("\u00e5", (int)(3 & 4), (int)FontRendererImpl.d("\u00e5", (double)FontRendererImpl.d("R", (Object)object2, (long)-1602250481243044009L, (long)l), (long)-1602197618311861270L, (long)l), (long)-1597345082189794775L, (long)l);
                    d = (double)(FontRendererImpl.d("R", (Object)callSite5, (long)-1595675635115643587L, (long)l) / 4.0f);
                    FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00fc", (Object)c_416E322, (long)-1595737125047252606L, (long)l), (Object)c_1F811C, (Object)FontRendererImpl.d("\u00e5", (double)d, (long)-1599842723414964524L, (long)l), (long)-1610440921202652726L, (long)l);
                    callSite3 = callSite4;
                    try {
                        v3 = var9_10;
                        if (callSite3 == null) break block9;
                        if (v3 <= 0) return new Render$6(3 & 4, 2 & 5, 0.0, 0.0, d, null);
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-1601536359161107848L, (long)l);
                    }
                    v3 = callSite;
                }
                if (callSite3 == null) break block10;
                try {
                    if (v3 > 0) break block11;
                    return new Render$6(3 & 4, 2 & 5, 0.0, 0.0, d, null);
                    try {} catch (IllegalStateException illegalStateException) {
                        throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-1601536359161107848L, (long)l);
                    }
                }
                catch (IllegalStateException illegalStateException) {
                    throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-1601536359161107848L, (long)l);
                }
            }
            v3 = var9_10 + 16;
        }
        reference var1_2 = v3;
        reference var8_9 = callSite + 16;
        BufferedImage bufferedImage = new BufferedImage((int)var1_2, (int)var8_9, 2);
        CallSite callSite6 = FontRendererImpl.d("R", (Object)bufferedImage, (long)-1601251622249540464L, (long)l);
        try {
            CallSite callSite8 = callSite6;
            callSite8 = callSite6;
            FontRendererImpl.d("R", (Object)callSite8, (Object)FontRendererImpl.d("T", (long)-1600703552624646231L, (long)l), (Object)FontRendererImpl.d("T", (long)-1600033884127427637L, (long)l), (long)-1597136573105195841L, (long)l);
            FontRendererImpl.d("R", (Object)callSite8, (Object)FontRendererImpl.d("T", (long)-1598606329784490440L, (long)l), (Object)FontRendererImpl.d("T", (long)-1602046685329370961L, (long)l), (long)-1597136573105195841L, (long)l);
            FontRendererImpl.d("R", (Object)callSite8, (Object)FontRendererImpl.d("T", (long)-1588999371071527944L, (long)l), (Object)FontRendererImpl.d("T", (long)-1597584917140151842L, (long)l), (long)-1597136573105195841L, (long)l);
            FontRendererImpl.d("R", (Object)callSite7, (Object)FontRendererImpl.d("T", (long)-1589660138832217111L, (long)l), (Object)FontRendererImpl.d("T", (long)-1602424303067644886L, (long)l), (long)-1597136573105195841L, (long)l);
            FontRendererImpl.d("R", (Object)callSite7, (Object)callSite2, (long)-1598128024019798696L, (long)l);
            FontRendererImpl.d("R", (Object)callSite7, (Object)FontRendererImpl.d("T", (long)-1603218847326499384L, (long)l), (long)-1598229972268955411L, (long)l);
            FontRendererImpl.d("R", (Object)callSite6, (Object)object, (float)((float)(8.0 - FontRendererImpl.d("R", (Object)object2, (long)-1597795425178692503L, (long)l))), (float)((float)(8.0 - FontRendererImpl.d("R", (Object)object2, (long)-1595401099883069293L, (long)l))), (long)-1596325677542575387L, (long)l);
            return new Render$6((int)var1_2, (int)var8_9, (double)((FontRendererImpl.d("R", (Object)object2, (long)-1597795425178692503L, (long)l) - 8.0) / 4.0), (double)((FontRendererImpl.d("R", (Object)object2, (long)-1595401099883069293L, (long)l) - 8.0) / 4.0), d, bufferedImage);
        }
        finally {
            FontRendererImpl.d("R", (Object)callSite6, (long)-1601680689335362098L, (long)l);
        }
    }

    private Render$29 field443(int n, int n2) {
        Object object;
        block16: {
            long l;
            block17: {
                Render$29 c_FA591D;
                CallSite callSite;
                block14: {
                    CallSite callSite2;
                    FontRendererImpl c_416E32;
                    block15: {
                        FontRendererImpl c_416E322;
                        int n3;
                        block12: {
                            block13: {
                                l = b ^ 0x13F9BDDB5234L;
                                callSite = FontRendererImpl.d("\u00e5", (long)8595031785487147055L, (long)l);
                                n3 = n2;
                                c_416E32 = this;
                                try {
                                    try {
                                        c_416E322 = c_416E32;
                                        if (callSite == null) break block12;
                                        if (FontRendererImpl.d("\u00fc", (Object)c_416E322, (long)8590406422843122132L, (long)l) != null) break block13;
                                    }
                                    catch (IllegalStateException illegalStateException) {
                                        throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)8599386552527484137L, (long)l);
                                    }
                                    return FontRendererImpl.d("T", (long)8599613464022388617L, (long)l);
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)8599386552527484137L, (long)l);
                                }
                            }
                            c_416E322 = c_416E32;
                        }
                        callSite2 = FontRendererImpl.d("R", (Object)c_416E322, (int)n, (int)n3, (long)8606351062294228839L, (long)l);
                        c_FA591D = (Render$29)((Object)FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00fc", (Object)c_416E322, (long)8601295570655225858L, (long)l), (Object)callSite2, (long)8595350085419872642L, (long)l));
                        object = c_FA591D;
                        try {
                            try {
                                if (callSite == null) break block14;
                                if (object == null) break block15;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)8599386552527484137L, (long)l);
                            }
                            return c_FA591D;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)8599386552527484137L, (long)l);
                        }
                    }
                    FontRendererImpl c_416E323 = c_416E32;
                    FontRendererImpl.d("R", (Object)c_416E323, (Object)callSite2, (boolean)((5 >> 2)) != 0, (long)8605081098070930959L, (long)l);
                    c_FA591D = (Render$29)((Object)FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00fc", (Object)c_416E323, (long)8601295570655225858L, (long)l), (Object)callSite2, (long)8595350085419872642L, (long)l));
                    object = c_FA591D;
                }
                try {
                    try {
                        if (callSite == null) break block16;
                        if (object == null) break block17;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)8599386552527484137L, (long)l);
                    }
                    return c_FA591D;
                }
                catch (IllegalStateException illegalStateException) {
                    throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)8599386552527484137L, (long)l);
                }
            }
            object = FontRendererImpl.d("T", (long)8599613464022388617L, (long)l);
        }
        return object;
    }

    private Render$4 field231(String string) {
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        ArrayList<Render$18> arrayList;
        block15: {
            double d6;
            block14: {
                int n;
                block12: {
                    int n2;
                    long l = b ^ 0x11ABDB66154BL;
                    FontRendererImpl c_416E32 = c_FA591D;
                    arrayList = new ArrayList<Render$18>(string.length());
                    d5 = 0.0;
                    String[] stringArray = FontRendererImpl.field485();
                    d4 = Double.POSITIVE_INFINITY;
                    d3 = Double.POSITIVE_INFINITY;
                    d2 = Double.NEGATIVE_INFINITY;
                    d = Double.NEGATIVE_INFINITY;
                    n = n2 = 2 & 5;
                    while (true) {
                        block13: {
                            if (n >= string.length()) break;
                            int n3 = string.codePointAt(n2);
                            n2 += Character.charCount(n3);
                            Render$29 c_FA591D = c_416E32.field443(n3, 5 >> 3);
                            try {
                                try {
                                    n = c_FA591D.method38() ? 1 : 0;
                                    if (stringArray == null) break block12;
                                    if (stringArray == null) continue;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw FontRendererImpl.a(illegalStateException);
                                }
                                if (n != 0) {
                                }
                                break block13;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw FontRendererImpl.a(illegalStateException);
                            }
                            arrayList.add(new Render$18(c_FA591D, d5));
                            d4 = Math.min(d4, d5 + c_FA591D.method9());
                            d3 = Math.min(d3, c_416E32.field217 + c_FA591D.field398());
                            d2 = Math.max(d2, d5 + c_FA591D.method9() + c_FA591D.field193());
                            d = Math.max(d, c_416E32.field217 + c_FA591D.field398() + c_FA591D.field24());
                        }
                        d5 += c_FA591D.invoke90();
                        n = n2;
                    }
                    try {
                        d6 = d4;
                        if (stringArray == null) break block14;
                        n = Double.isFinite(d6) ? 1 : 0;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw FontRendererImpl.a(illegalStateException);
                    }
                }
                if (n != 0) break block15;
                d = 0.0;
                d2 = 0.0;
                d6 = d3 = 0.0;
            }
            d4 = d6;
        }
        return new Render$4(List.copyOf((Collection)arrayList), d5, d4, d3, d2, d);
    }

    private boolean field402(int n) {
        long l = b ^ 0x4610A49B3CAEL;
        int n2 = n;
        FontRendererImpl c_416E32 = this;
        CallSite callSite = FontRendererImpl.d("\u00e5", (long)1863920938394275509L, (long)l);
        int n3 = n2;
        class_1011 class_10112 = new class_1011((class_1011.class_1012)((Object)FontRendererImpl.d("T", (long)1856454828212465109L, (long)l)), n3, n3, (3 & 4) != 0);
        int n4 = n2;
        int n5 = 3 ^ 3;
        FontRendererImpl.d("R", (Object)class_10112, (int)n5, (int)n5, (int)n4, (int)n4, (int)n5, (long)1857388013213690299L, (long)l);
        FontRendererImpl c_416E322 = c_416E32;
        FontRendererImpl c_416E323 = c_416E32;
        CallSite callSite2 = FontRendererImpl.d("\u00fc", (Object)c_416E323, (long)1857125397832966925L, (long)l);
        CallSite callSite3 = FontRendererImpl.d("\u00fc", (Object)c_416E323, (long)1857467839635240974L, (long)l);
        CallSite callSite4 = FontRendererImpl.d("\u00fc", (Object)c_416E323, (long)1849887997060895652L, (long)l);
        CallSite callSite5 = FontRendererImpl.d("\u00fc", (Object)c_416E323, (long)1850631906823570238L, (long)l);
        CallSite callSite6 = FontRendererImpl.d("\u00fc", (Object)c_416E323, (long)1862193258977987535L, (long)l);
        HashMap hashMap = new HashMap(FontRendererImpl.d("\u00fc", (Object)c_416E32, (long)1857635163862451864L, (long)l));
        FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00fc", (Object)c_416E323, (long)1857635163862451864L, (long)l), (long)1861586271037845891L, (long)l);
        FontRendererImpl.d("v", (Object)c_416E323, (int)n2, (long)1857125397832966925L, (long)l);
        FontRendererImpl.d("v", (Object)c_416E323, (int)n2, (long)1857467839635240974L, (long)l);
        FontRendererImpl.d("v", (Object)c_416E322, (int)(3 >> 2), (long)1849887997060895652L, (long)l);
        FontRendererImpl.d("v", (Object)c_416E322, (int)(3 >> 2), (long)1850631906823570238L, (long)l);
        FontRendererImpl.d("v", (Object)c_416E32, (int)(3 & 4), (long)1862193258977987535L, (long)l);
        CallSite callSite7 = FontRendererImpl.d("R", (Object)FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00fc", (Object)c_416E322, (long)1869678477741464479L, (long)l), (long)1873356209059161112L, (long)l), (long)1864189059454788616L, (long)l);
        CallSite callSite8 = callSite;
        while (FontRendererImpl.d("R", (Object)callSite7, (long)1871186244210382884L, (long)l) != false) {
            Map.Entry entry = (Map.Entry)((Object)FontRendererImpl.d("R", (Object)callSite7, (long)1870786910797650643L, (long)l));
            Object object = FontRendererImpl.d("R", (Object)c_416E32, (Object)((Render$5)((Object)FontRendererImpl.d("R", (Object)entry, (long)1858220829742336337L, (long)l))), (Object)((Render$6)((Object)FontRendererImpl.d("R", (Object)entry, (long)1863664742757274536L, (long)l))), (Object)class_10112, (long)1850125497252670642L, (long)l);
            while (object == false) {
                object = 3 & 4;
                FontRendererImpl.d("R", (Object)class_10112, (long)1859579350592627809L, (long)l);
                FontRendererImpl c_416E324 = c_416E32;
                FontRendererImpl c_416E325 = c_416E32;
                FontRendererImpl c_416E326 = c_416E32;
                FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00fc", (Object)c_416E326, (long)1857635163862451864L, (long)l), (long)1861586271037845891L, (long)l);
                FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00fc", (Object)c_416E326, (long)1857635163862451864L, (long)l), hashMap, (long)1858860689996336111L, (long)l);
                FontRendererImpl.d("v", (Object)c_416E325, (int)callSite2, (long)1857125397832966925L, (long)l);
                FontRendererImpl.d("v", (Object)c_416E325, (int)callSite3, (long)1857467839635240974L, (long)l);
                FontRendererImpl.d("v", (Object)c_416E324, (int)callSite4, (long)1849887997060895652L, (long)l);
                FontRendererImpl.d("v", (Object)c_416E324, (int)callSite5, (long)1850631906823570238L, (long)l);
                FontRendererImpl.d("v", (Object)c_416E324, (int)callSite6, (long)1862193258977987535L, (long)l);
                if (callSite8 == null) continue;
                return (boolean)object;
            }
        }
        FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00fc", (Object)c_416E32, (long)1856622230586575366L, (long)l), (Object)class_10112, (long)1863408324192023256L, (long)l);
        return (4 ^ 5) != 0;
    }

    private Render$10 invoke70(class_5481 class_54812, double d, double d2, int n) {
        long l = b ^ 0x86DEA89EA93L;
        FontRendererImpl c_416E32 = object;
        ArrayList<Render$3> arrayList = new ArrayList<Render$3>();
        double[] dArray = new double[2 ^ 3];
        dArray[3 & 4] = d;
        Object object = dArray;
        class_54812.accept((arg_0, arg_1, arg_2) -> c_416E32.lambda$collectGlyphRuns$3((double[])object, d, arrayList, d2, n, arg_0, arg_1, arg_2));
        return new Render$10(arrayList, (double)object[3 ^ 3]);
    }

    private class_8030 string104(Render$4 object, double d, double d2, boolean bl) {
        double d3;
        double d4;
        block3: {
            long l = b ^ 0x73D70298585L;
            FontRendererImpl c_416E32 = object2;
            Object object2 = object;
            object = c_416E32;
            d4 = d + ((Render$4)object2).field633();
            d3 = d2 + ((Render$4)object2).invoke16();
            String[] stringArray = FontRendererImpl.field485();
            d += ((Render$4)object2).invoke13();
            double d5 = d2 + ((Render$4)object2).field289();
            if (stringArray != null) {
                d2 = d5;
                try {
                    if (!bl) break block3;
                    d5 = Math.max(1.0, (double)((Float)CustomFont.method40.getValue()).floatValue());
                }
                catch (IllegalStateException illegalStateException) {
                    throw FontRendererImpl.a(illegalStateException);
                }
            }
            double d6 = d5;
            d4 -= d6;
            d3 -= d6;
            d += d6;
            d2 += d6;
        }
        return new class_8030(class_3532.method_15357(d4), class_3532.method_15357(d3), class_3532.method_15384(d - d4), class_3532.method_15384(d2 - d3)).method_71523((Matrix3x2fc)((FontRendererImpl)object).K.method_51448());
    }

    @Override
    public void begin(class_332 object) {
        block10: {
            boolean bl;
            block12: {
                block11: {
                    String[] stringArray;
                    block8: {
                        Object object2;
                        block9: {
                            long l = b ^ 0x7748B5ECB350L;
                            stringArray = FontRendererImpl.field485();
                            FontRendererImpl c_416E32 = object3;
                            Object object3 = object;
                            object = c_416E32;
                            try {
                                try {
                                    object2 = object;
                                    if (stringArray == null) break block8;
                                    if (!((FontRendererImpl)object2).isBuilding()) break block9;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw FontRendererImpl.a(illegalStateException);
                                }
                                long unused0 = 0x652EB7A03DEF4343L ^ l;
                                throw new IllegalStateException("Highlights blocks that are being broken");
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw FontRendererImpl.a(illegalStateException);
                            }
                        }
                        object2 = object;
                    }
                    try {
                        try {
                            ((FontRendererImpl)object).K = object3;
                            ((FontRendererImpl)object).field214 = 2 ^ 3;
                            ((FontRendererImpl)object2).invoke96 = ((FontRendererImpl)object).field214;
                            if (stringArray != null) break block10;
                            if (!Setting.string87()) break block11;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw FontRendererImpl.a(illegalStateException);
                        }
                        bl = false;
                        break block12;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw FontRendererImpl.a(illegalStateException);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean decrypt5(Render$5 c_1F811C, Render$6 object, class_1011 class_10112) {
        int n;
        reference var8_9;
        int n2;
        Object object2;
        Object object3;
        CallSite callSite;
        long l;
        block24: {
            block25: {
                block23: {
                    block22: {
                        l = b ^ 0x72433F268AC1L;
                        callSite = FontRendererImpl.d("\u00e5", (long)-5786335640885200678L, (long)l);
                        FontRendererImpl c_416E32 = object4;
                        Object object4 = object;
                        object = c_416E32;
                        try {
                            Object object5;
                            try {
                                object5 = FontRendererImpl.d("R", (Object)object4, (long)-5786957717566479938L, (long)l);
                                if (callSite == null) return (boolean)object5;
                                if (object5 != false) break block22;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-5790985663573251044L, (long)l);
                            }
                            object5 = 4 ^ 5;
                            int n3 = 3 & 4;
                            FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00fc", (Object)object, (long)-5789217868244160265L, (long)l), (Object)c_1F811C, (Object)new Render$29(n3, n3, 5 >> 3, n3, 0.0, 0.0, 0.0, 0.0, (double)FontRendererImpl.d("R", (Object)object4, (long)-5781602047529720614L, (long)l)), (long)-5781801060516180050L, (long)l);
                            return (boolean)object5;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-5790985663573251044L, (long)l);
                        }
                    }
                    try {
                        try {
                            Object object6;
                            Object object7;
                            try {
                                try {
                                    try {
                                        if (class_10112 == null) return false;
                                        object6 = FontRendererImpl.d("R", (Object)object4, (long)-5782315174163473227L, (long)l);                                        object6 = FontRendererImpl.d("\u00fc", (Object)object, (long)-5788565992492952222L, (long)l);
                                        if (callSite == null) return object7;
                                    }
                                    catch (IllegalStateException illegalStateException) {
                                        throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-5790985663573251044L, (long)l);
                                    }
                                    if (object7 > object6) return false;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-5790985663573251044L, (long)l);
                                }
                                object6 = FontRendererImpl.d("R", (Object)object4, (long)-5788697845134744322L, (long)l);                                object6 = FontRendererImpl.d("\u00fc", (Object)object, (long)-5789314119725871519L, (long)l);
                                if (callSite == null) return object7;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-5790985663573251044L, (long)l);
                            }
                            if (object7 <= object6) break block23;
                            return false;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-5790985663573251044L, (long)l);
                        }
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-5790985663573251044L, (long)l);
                    }
                }
                Object object8 = object;
                CallSite callSite2 = FontRendererImpl.d("\u00fc", (Object)object8, (long)-5781730189416372789L, (long)l);
                CallSite callSite3 = FontRendererImpl.d("\u00fc", (Object)object8, (long)-5782068070151047855L, (long)l);
                CallSite callSite4 = FontRendererImpl.d("\u00fc", (Object)object8, (long)-5784624456433451616L, (long)l);
                try {
                    object2 = callSite2 + FontRendererImpl.d("R", (Object)object4, (long)-5782315174163473227L, (long)l);                    object2 = FontRendererImpl.d("\u00fc", (Object)object, (long)-5788565992492952222L, (long)l);
                    if (callSite == null) break block24;
                    if (object3 > object2) {
                    }
                    break block25;
                }
                catch (IllegalStateException illegalStateException) {
                    throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-5790985663573251044L, (long)l);
                }
                n2 = 2 & 5;
                var8_9 = callSite3 + callSite4;
                n = 3 >> 2;
            }
            object2 = var8_9 + FontRendererImpl.d("R", (Object)object4, (long)-5788697845134744322L, (long)l);            object2 = FontRendererImpl.d("\u00fc", (Object)object, (long)-5789314119725871519L, (long)l);
        }
        try {
            try {
                if (callSite == null) return (boolean)object3;
                if (object3 > object2) {
                    return 5 >> 3 != 0;
                }
            }
            catch (IllegalStateException illegalStateException) {
                throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-5790985663573251044L, (long)l);
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-5790985663573251044L, (long)l);
        }
        Object object9 = object;
        FontRendererImpl.d("R", (Object)object9, (Object)object4, (Object)class_10112, (int)n2, (int)var8_9, (long)-5794144897280147410L, (long)l);
        FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00fc", (Object)object9, (long)-5789217868244160265L, (long)l), (Object)c_1F811C, (Object)new Render$29(n2, (int)var8_9, (int)FontRendererImpl.d("R", (Object)object4, (long)-5782315174163473227L, (long)l), (int)FontRendererImpl.d("R", (Object)object4, (long)-5788697845134744322L, (long)l), (double)FontRendererImpl.d("R", (Object)object4, (long)-5785960483638241783L, (long)l), (double)FontRendererImpl.d("R", (Object)object4, (long)-5790601502853866851L, (long)l), (double)FontRendererImpl.d("R", (Object)object4, (long)-5782315174163473227L, (long)l) / 4.0, (double)FontRendererImpl.d("R", (Object)object4, (long)-5788697845134744322L, (long)l) / 4.0, (double)FontRendererImpl.d("R", (Object)object4, (long)-5781602047529720614L, (long)l)), (long)-5781801060516180050L, (long)l);
        Object object10 = object;
        FontRendererImpl.d("v", (Object)object, (int)(n2 + FontRendererImpl.d("R", (Object)object4, (long)-5782315174163473227L, (long)l)), (long)-5781730189416372789L, (long)l);
        FontRendererImpl.d("v", (Object)object10, (int)var8_9, (long)-5782068070151047855L, (long)l);
        FontRendererImpl.d("v", (Object)object10, (int)FontRendererImpl.d("\u00e5", (int)n, (int)FontRendererImpl.d("R", (Object)object4, (long)-5788697845134744322L, (long)l), (long)-5786724138116811699L, (long)l), (long)-5784624456433451616L, (long)l);
        int n4 = 4 ^ 5;
        object3 = n4;        object3 = n4;
        return (boolean)object3;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void x(Render$6 c_258B41, class_1011 class_10112, int n, int n2) {
        int n3;
        long l = b ^ 0x50830CB44DF1L;
        FontRendererImpl c_416E32 = this;
        BufferedImage bufferedImage = c_258B41.invoke124();
        String[] stringArray = FontRendererImpl.field485();
        int n4 = n3 = 3 & 4;
        block4: while (n4 < c_258B41.field419()) {
            int n5 = 5 >> 3;
            try {
                try {
                    while (true) {
                        if (n5 < c_258B41.H()) {
                            int n6;
                            int n7 = n + n6;
                            int n8 = n6++;
                            class_10112.method_61941(n7, n2 + n3, bufferedImage.getRGB(n8, n3));
                            n4 = n6;
                            if (stringArray == null) continue block4;
                            continue;
                        }
                        break;
                    }
                }
                catch (IllegalStateException illegalStateException) {
                    throw FontRendererImpl.a(illegalStateException);
                }
            }
            catch (IllegalStateException illegalStateException) {
                throw FontRendererImpl.a(illegalStateException);
            }
            n4 = ++n3;
        }
        return;
    }

    /*
     * WARNING - void declaration
     */
    private void field639(Render$4 c_0946A5, double d, double d2, int n, boolean bl) {
        CallSite callSite;
        CallSite callSite2;
        CallSite callSite3;
        CallSite callSite4;
        Matrix3x2f matrix3x2f;
        FontRendererImpl c_416E32;
        long l;
        block14: {
            block15: {
                CallSite callSite5;
                CallSite callSite6;
                block12: {
                    CallSite callSite7;
                    block13: {
                        FontRendererImpl c_416E322;
                        block10: {
                            block11: {
                                FontRendererImpl callSite42;
                                l = b ^ 0x7DB1AF9B4D48L;
                                callSite6 = FontRendererImpl.d("\u00e5", (long)7510809656871567187L, (long)l);
                                c_416E32 = callSite42;
                                try {
                                    try {
                                        c_416E322 = c_416E32;
                                        if (callSite6 == null) break block10;
                                        if (FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00fc", (Object)c_416E322, (long)7503621183761595360L, (long)l), (long)7500379357623157810L, (long)l) != null) break block11;
                                    }
                                    catch (IllegalStateException illegalStateException) {
                                        throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)7506171037875956629L, (long)l);
                                    }
                                    return;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)7506171037875956629L, (long)l);
                                }
                            }
                            c_416E322 = c_416E32;
                        }
                        callSite7 = FontRendererImpl.d("R", (Object)c_416E322, (Object)var1_3, (double)var2_4, (double)var4_5, (boolean)var7_7, (long)7509803789199419090L, (long)l);
                        FontRendererImpl c_416E323 = c_416E32;
                        matrix3x2f = new Matrix3x2f((Matrix3x2fc)FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00fc", (Object)c_416E323, (long)7506575207713864665L, (long)l), (long)7503776759482121943L, (long)l));
                        callSite4 = FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00e5", (long)7514797748734458453L, (long)l), (Object)FontRendererImpl.d("T", (long)7506103619638578532L, (long)l), (long)7508231005721979024L, (long)l);
                        callSite4 = FontRendererImpl.d("\u00e5", (Object)FontRendererImpl.d("R", (Object)FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00fc", (Object)c_416E323, (long)7503621183761595360L, (long)l), (long)7500379357623157810L, (long)l), (long)7507002598592021638L, (long)l), (Object)callSite4, (long)7504800695939375199L, (long)l);
                        callSite5 = callSite3 = FontRendererImpl.d("R", (Object)FontRendererImpl.d("R", (Object)((IMixinGuiGraphics)((Object)FontRendererImpl.d("\u00fc", (Object)c_416E322, (long)7506575207713864665L, (long)l))), (long)7511799144357510938L, (long)l), (long)7508983551369717602L, (long)l);
                        try {
                            try {
                                if (callSite6 == null) break block12;
                                if (callSite5 == null) break block13;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)7506171037875956629L, (long)l);
                            }
                            callSite5 = FontRendererImpl.d("R", (Object)callSite3, (Object)callSite7, (long)7503684376757641374L, (long)l);
                            break block12;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)7506171037875956629L, (long)l);
                        }
                    }
                    callSite5 = callSite7;
                }
                callSite2 = callSite5;
                try {
                    callSite = callSite2;
                    if (callSite6 == null) break block14;
                    if (callSite != null) break block15;
                }
                catch (IllegalStateException illegalStateException) {
                    throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)7506171037875956629L, (long)l);
                }
                return;
            }
            callSite = FontRendererImpl.d("T", (long)7507824852551192063L, (long)l).getValue();
        }
        reference var16_15 = FontRendererImpl.d("\u00e5", (double)((double)FontRendererImpl.d("R", (Object)((Integer)((Object)callSite)), (long)7507286066676660818L, (long)l)), (long)7515300859765391550L, (long)l);
        double d3 = (double)FontRendererImpl.d("R", (Object)((Float)((Object)FontRendererImpl.d("R", (Object)FontRendererImpl.d("T", (long)7510431328793324465L, (long)l), (long)7500118708509005661L, (long)l))), (long)7505783110883371662L, (long)l);
        reference var20_17 = FontRendererImpl.d("\u00e5", (double)var16_15, (long)7507297166941618718L, (long)l) * d3;
        var16_15 = FontRendererImpl.d("\u00e5", (double)var16_15, (long)7506363899719471374L, (long)l) * d3;
        reference var0_2 = FontRendererImpl.d("R", (Object)((Integer)((Object)FontRendererImpl.d("R", (Object)FontRendererImpl.d("T", (long)7502686811310019845L, (long)l), (long)7500118708509005661L, (long)l))), (long)7507286066676660818L, (long)l) * (var6_6 >>> 24) / 255;
        FontRendererImpl c_416E324 = c_416E32;
        FontRendererImpl.d("R", (Object)FontRendererImpl.d("R", (Object)((IMixinGuiGraphics)((Object)FontRendererImpl.d("\u00fc", (Object)c_416E32, (long)7506575207713864665L, (long)l))), (long)7503006442774645278L, (long)l), (Object)new Render$9((RenderPipeline)((Object)FontRendererImpl.d("T", (long)7500402878427420490L, (long)l)), (class_11231)((Object)callSite4), (class_8030)((Object)callSite3), (class_8030)((Object)callSite2), matrix3x2f, (Render$4)var1_3, (float)var2_4, (float)(var4_5 + FontRendererImpl.d("\u00fc", (Object)c_416E32, (long)7508462428595246185L, (long)l)), (int)var6_6, (boolean)var7_7, (float)var20_17, (float)var16_15, (int)(var0_2 << 24), (int)FontRendererImpl.d("\u00fc", (Object)c_416E324, (long)7504103176785679083L, (long)l), (int)FontRendererImpl.d("\u00fc", (Object)c_416E324, (long)7503338418901600744L, (long)l)), (long)7504641330613680487L, (long)l);
    }

    private void field283() {
        long l = b ^ 0x19875AEBC0BFL;
        this.field540 = Math.max(1.0, (double)this.field441 / 2.0);
        this.field217 = this.field540 * 0.7777777777777778;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public double drawString(class_4587 object, String object2, double d, double d2, int n, boolean bl) {
        CallSite callSite;
        long l;
        block26: {
            CallSite callSite2;
            block25: {
                block23: {
                    block24: {
                        Object object3;
                        block22: {
                            l = b ^ 0x22B74A93DCD9L;
                            callSite2 = FontRendererImpl.d("\u00e5", (long)-456378070368014654L, (long)l);
                            FontRendererImpl c_416E32 = object4;
                            Object object4 = object2;
                            object2 = c_416E32;
                            try {
                                object3 = object4;
                                if (callSite2 == null) break block22;
                                if (object3 == null) return d;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-452020444424078844L, (long)l);
                            }
                            object3 = object4;
                        }
                        try {
                            try {
                                callSite = FontRendererImpl.d("R", (Object)object3, (long)-464455713755912607L, (long)l);
                                if (callSite2 == null) break block23;
                                if (callSite == false) break block24;
                                return d;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-452020444424078844L, (long)l);
                            }
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-452020444424078844L, (long)l);
                        }
                    }
                    callSite = FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00e5", (long)-467036006380125953L, (long)l), (long)-459049074265251801L, (long)l);
                }
                try {
                    try {
                        if (callSite2 != null) {
                            if (callSite != false) return (double)FontRendererImpl.d("R", (Object)object2, (Object)object, (Object)FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00e5", (long)-467036006380125953L, (long)l), (Object)FontRendererImpl.d("\u00e5", (Object)object4, (long)-457751064787228964L, (long)l), (long)-453345796505365791L, (long)l), (double)d, (double)d2, (int)n, (boolean)bl, (long)-464184842508078806L, (long)l);
                        }
                        break block25;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-452020444424078844L, (long)l);
                    }
                    callSite = FontRendererImpl.d("R", (Object)object4, (int)10, (long)-454982113569040418L, (long)l);
                }
                catch (IllegalStateException illegalStateException) {
                    throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-452020444424078844L, (long)l);
                }
            }
            try {
                try {
                    if (callSite2 != null) {
                        if (callSite >= 0) return (double)FontRendererImpl.d("R", (Object)object2, (Object)object, (Object)FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00e5", (long)-467036006380125953L, (long)l), (Object)FontRendererImpl.d("\u00e5", (Object)object4, (long)-457751064787228964L, (long)l), (long)-453345796505365791L, (long)l), (double)d, (double)d2, (int)n, (boolean)bl, (long)-464184842508078806L, (long)l);
                    }
                    break block26;
                }
                catch (IllegalStateException illegalStateException) {
                    throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-452020444424078844L, (long)l);
                }
                callSite = FontRendererImpl.d("R", (Object)object4, (int)167, (long)-454982113569040418L, (long)l);
            }
            catch (IllegalStateException illegalStateException) {
                throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-452020444424078844L, (long)l);
            }
        }
        try {
            if (callSite >= 0) {
                return (double)FontRendererImpl.d("R", (Object)object2, (Object)object, (Object)FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00e5", (long)-467036006380125953L, (long)l), (Object)FontRendererImpl.d("\u00e5", (Object)object4, (long)-457751064787228964L, (long)l), (long)-453345796505365791L, (long)l), (double)d, (double)d2, (int)n, (boolean)bl, (long)-464184842508078806L, (long)l);
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-452020444424078844L, (long)l);
        }
        Object object5 = object2;
        Object object6 = object4;
        FontRendererImpl.d("R", (Object)object2, (long)-451180568103658374L, (long)l);
        FontRendererImpl.d("R", (Object)object5, (Object)object6, (long)-442733292563663123L, (long)l);
        object = FontRendererImpl.d("R", (Object)object5, (Object)object6, (long)-466883341661182226L, (long)l);
        try {
            if (FontRendererImpl.d("R", (Object)FontRendererImpl.d("R", (Object)object, (long)-453769998928992033L, (long)l), (long)-458012281375890818L, (long)l) != false) {
                return d + FontRendererImpl.d("R", (Object)object, (long)-455191455474027620L, (long)l);
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-452020444424078844L, (long)l);
        }
        FontRendererImpl.d("R", (Object)object2, (Object)object, (double)d, (double)d2, (int)FontRendererImpl.d("R", (Object)object2, (int)n, (long)-457584873813280394L, (long)l), (boolean)bl, (long)-467369730260418091L, (long)l);
        return d + FontRendererImpl.d("R", (Object)object, (long)-455191455474027620L, (long)l);
    }

    private class_8030 field627(List<Render$3> object, boolean bl) {
        boolean bl2;
        double d;
        double d2;
        double d3;
        double d4;
        block11: {
            block10: {
                Iterator iterator;
                long l = b ^ 0x76EF7AD7A703L;
                FontRendererImpl c_416E32 = object2;
                Object object2 = object;
                object = c_416E32;
                d4 = Double.POSITIVE_INFINITY;
                d3 = Double.POSITIVE_INFINITY;
                d2 = Double.NEGATIVE_INFINITY;
                String[] stringArray = FontRendererImpl.field485();
                d = Double.NEGATIVE_INFINITY;
                Iterator iterator2 = iterator = object2.iterator();
                while (true) {
                    if (!iterator2.hasNext()) break;
                    Render$3 c_06B19D = (Render$3)iterator.next();
                    object2 = c_06B19D.string122();
                    double d5 = c_06B19D.string89() + ((Render$29)object2).method9();
                    double d6 = c_06B19D.field224() + ((Render$29)object2).field398();
                    double d7 = d5 + ((Render$29)object2).field193();
                    double d8 = d6 + ((Render$29)object2).field24();
                    d4 = Math.min(d4, d5);
                    d3 = Math.min(d3, d6);
                    d2 = Math.max(d2, d7);
                    d = Math.max(d, d8);
                    try {
                        if (stringArray != null) {
                            iterator2 = iterator;
                            continue;
                        }
                        break block10;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw FontRendererImpl.a(illegalStateException);
                    }
                }
                try {
                    try {
                        bl2 = Double.isFinite(d4);
                        if (stringArray == null) break block11;
                        if (!bl2) {
                        }
                        break block10;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw FontRendererImpl.a(illegalStateException);
                    }
                    return class_8030.method_48248();
                }
                catch (IllegalStateException illegalStateException) {
                    throw FontRendererImpl.a(illegalStateException);
                }
            }
            bl2 = bl;
        }
        if (bl2) {
            double d9 = Math.max(1.0, (double)((Float)CustomFont.method40.getValue()).floatValue());
            d4 -= d9;
            d3 -= d9;
            d2 += d9;
            d += d9;
        }
        return new class_8030(class_3532.method_15357(d4), class_3532.method_15357(d3), class_3532.method_15384(d2 - d4), class_3532.method_15384(d - d3)).method_71523((Matrix3x2fc)((FontRendererImpl)object).K.method_51448());
    }

    private Render$5 field395(int n, int n2) {
        int n3;
        block5: {
            Object object;
            block4: {
                long l = b ^ 0x629FC8E42E34L;
                FontRendererImpl c_416E32 = this;
                n3 = n;
                String[] stringArray = FontRendererImpl.field485();
                try {
                    try {
                        object = c_416E32.string87.canDisplay(n);
                        if (stringArray == null) break block4;
                        if (object) break block5;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw FontRendererImpl.a(illegalStateException);
                    }
                    object = 63;
                }
                catch (IllegalStateException illegalStateException) {
                    throw FontRendererImpl.a(illegalStateException);
                }
            }
            n3 = (int)object;
        }
        return new Render$5(n3, n2);
    }

    private void field188(class_5481 object) {
        block10: {
            Object object2;
            CallSite callSite;
            Object object3;
            FontRendererImpl c_416E32;
            long l;
            block8: {
                block9: {
                    l = b ^ 0x4E4B06D6EC5BL;
                    c_416E32 = object3;
                    object3 = new ArrayList();
                    callSite = FontRendererImpl.d("\u00e5", (long)-3951642125532488128L, (long)l);
                    HashSet hashSet = new HashSet();
                    try {
                        try {
                            FontRendererImpl.d("R", (Object)object, (arg_0, arg_1, arg_2) -> c_416E32.lambda$prepareGlyphs$2(hashSet, (List)object3, arg_0, arg_1, arg_2), (long)-3953855902981685688L, (long)l);
                            object2 = object3;
                            if (callSite == null) break block8;
                            if (FontRendererImpl.d("R", (Object)object2, (long)-3952264098915822852L, (long)l) == false) break block9;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-3947276221307008378L, (long)l);
                        }
                        return;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-3947276221307008378L, (long)l);
                    }
                }
                object2 = object3;
            }
            Object object4 = object = FontRendererImpl.d("R", (Object)object2, (long)-3953273097129598427L, (long)l);
            while (FontRendererImpl.d("R", (Object)object4, (long)-3962391820594575151L, (long)l) != false) {
                object3 = (Render$5)((Object)FontRendererImpl.d("R", (Object)object, (long)-3962228056876742106L, (long)l));
                try {
                    if (callSite != null) {
                        object4 = object;
                        FontRendererImpl.d("R", (Object)c_416E32, (Object)object3, (boolean)((3 >> 2)) != 0, (long)-3961973497315489696L, (long)l);
                        continue;
                    }
                    break block10;
                }
                catch (IllegalStateException illegalStateException) {
                    throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-3947276221307008378L, (long)l);
                }
            }
            FontRendererImpl.d("R", (Object)c_416E32, (long)-3959669990241536688L, (long)l);
        }
    }

    @Override
    public double drawWrappedText(class_4587 class_45872, class_5348 object, double d, double d2, int n, boolean bl, double d3, double d4) {
        long l = b ^ 0x3646884385L;
        FontRendererImpl c_416E32 = object2;
        Object object2 = object;
        object = c_416E32;
        double d5 = 0.0;
        Object object3 = object2 = FontRendererImpl.d("R", (Object)FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00fc", (Object)object, (long)7416116866151665331L, (long)l), (Object)object2, (int)FontRendererImpl.d("\u00e5", (double)d3, (long)7413999922932344010L, (long)l), (Object)FontRendererImpl.d("T", (long)7419120760350717402L, (long)l), (long)7413673255638780607L, (long)l), (long)7421203677868051963L, (long)l);
        while (FontRendererImpl.d("R", (Object)object3, (long)7411957275773019919L, (long)l) != false) {
            class_5348 class_53482 = (class_5348)((Object)FontRendererImpl.d("R", (Object)object2, (long)7412107974192670200L, (long)l));
            object3 = object2;
            FontRendererImpl.d("R", (Object)object, (Object)class_45872, (Object)FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00e5", (long)7410923579312627619L, (long)l), (Object)class_53482, (long)7415536221188394429L, (long)l), (double)d, (double)(d2 + d5), (int)n, (boolean)bl, (long)7409196376631078518L, (long)l);
            d5 += FontRendererImpl.d("R", (Object)object, (long)7411617956141696989L, (long)l) + d4;
        }
        return d5;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public double getStringWidth(String object) {
        Object object2;
        block10: {
            Object object3;
            String[] stringArray;
            block9: {
                long l = b ^ 0x750BB224E31DL;
                stringArray = FontRendererImpl.field485();
                FontRendererImpl c_416E32 = object4;
                Object object4 = object;
                object = c_416E32;
                try {
                    object3 = object4;
                    if (stringArray == null) break block9;
                    if (object3 == null) return 0.0;
                }
                catch (IllegalStateException illegalStateException) {
                    throw FontRendererImpl.a(illegalStateException);
                }
                object3 = object4;
            }
            try {
                try {
                    try {
                        if (((String)object3).isEmpty()) return 0.0;
                        object2 = object;
                        if (stringArray == null) return ((FontRendererImpl)object2).string52.method_27482((String)object4);
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw FontRendererImpl.a(illegalStateException);
                    }
                    if (((FontRendererImpl)object2).string87 != null) break block10;
                    return 0.0;
                }
                catch (IllegalStateException illegalStateException) {
                    throw FontRendererImpl.a(illegalStateException);
                }
            }
            catch (IllegalStateException illegalStateException) {
                throw FontRendererImpl.a(illegalStateException);
            }
        }
        object2 = object;
        return ((FontRendererImpl)object2).string52.method_27482((String)object4);
    }

    public FontRendererImpl() {
        long l = b ^ 0xEE5E3BC87A9L;
        FontRendererImpl c_416E32 = this;
        this.invoke111 = new HashMap<Render$5, Render$29>();
        FontRendererImpl c_416E322 = this;
        c_416E32.field142 = new HashMap<Render$5, Double>();
        FontRendererImpl c_416E323 = this;
        this.field617 = new LinkedHashMap<Render$5, Render$6>();
        FontRendererImpl c_416E324 = this;
        this.field397 = new HashMap<Integer, Font>();
        FontRendererImpl c_416E325 = this;
        this.field54 = new AutoCloseableImpl();
        FontRendererImpl c_416E326 = this;
        this.string52 = new class_5225((n, object) -> {
            l = b ^ 0x33B1810D47BCL;            c_416E32 = object2;            Object object2 = object;
            object = c_416E32;
            return (float)((FontRendererImpl)((Object)object)).string51(n, (class_2583)object2);
        });
        FontRendererImpl c_416E327 = this;
        FontRendererImpl c_416E328 = this;
        FontRendererImpl c_416E329 = this;
        c_416E329.field214 = (3 >> 2) != 0;
        c_416E329.invoke96 = (4 ^ 5) != 0;
        c_416E328.field441 = (int)18;
        c_416E328.field540 = 9.0;
        this.field217 = 7.0;
        this.field601 = 3 >> 2;
        this.field506 = this.field601;
        this.field470 = 3 ^ 3;
        c_416E327.method7 = this.field470;
        c_416E327.decode11 = 5 >> 3;
    }

    @Override
    public double drawString(class_4587 object, class_5481 object2, double d, double d2, int n, boolean bl) {
        Object object3;
        long l;
        block8: {
            block9: {
                l = b ^ 0x31921EC841DEL;
                CallSite callSite = FontRendererImpl.d("\u00e5", (long)7254610385241912261L, (long)l);
                FontRendererImpl c_416E32 = object4;
                Object object4 = object;
                object = c_416E32;
                try {
                    FontRendererImpl.d("R", (Object)object, (long)7258120950926066045L, (long)l);
                    if (object2 == null) {
                        return d;
                    }
                }
                catch (IllegalStateException illegalStateException) {
                    throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)7258970173166118659L, (long)l);
                }
                FontRendererImpl.d("R", (Object)object, (Object)object2, (long)7250942336400462567L, (long)l);
                object4 = FontRendererImpl.d("R", (Object)object, (Object)object2, (double)d, (double)d2, (int)FontRendererImpl.d("R", (Object)object, (int)n, (long)7251155894281430129L, (long)l), (long)7256370833929675530L, (long)l);
                try {
                    try {
                        object3 = FontRendererImpl.d("R", (Object)FontRendererImpl.d("R", (Object)object4, (long)7243700311479015968L, (long)l), (long)7251854663245987705L, (long)l);
                        if (callSite == null) break block8;
                        if (object3 == false) break block9;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)7258970173166118659L, (long)l);
                    }
                    return (double)FontRendererImpl.d("R", (Object)object4, (long)7245089203305463532L, (long)l);
                }
                catch (IllegalStateException illegalStateException) {
                    throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)7258970173166118659L, (long)l);
                }
            }
            object3 = bl;
        }
        if (object3 != false) {
            object2 = FontRendererImpl.d("R", (Object)object, (Object)FontRendererImpl.d("R", (Object)object4, (long)7243700311479015968L, (long)l), (long)7242517547283978735L, (long)l);
            ArrayList arrayList = new ArrayList((int)(FontRendererImpl.d("R", (Object)object2, (long)7252285867162781059L, (long)l) + FontRendererImpl.d("R", (Object)FontRendererImpl.d("R", (Object)object4, (long)7243700311479015968L, (long)l), (long)7252285867162781059L, (long)l)));
            Object object5 = object4;
            FontRendererImpl.d("R", arrayList, (Object)object2, (long)7252662862832733751L, (long)l);
            FontRendererImpl.d("R", arrayList, (Object)FontRendererImpl.d("R", (Object)object5, (long)7243700311479015968L, (long)l), (long)7252662862832733751L, (long)l);
            Object object6 = object;
            FontRendererImpl.d("R", (Object)object6, arrayList, (Object)FontRendererImpl.d("R", (Object)object6, arrayList, (boolean)((3 >> 1)) != 0, (long)7255839276426745651L, (long)l), (long)7258528046956811827L, (long)l);
            return (double)FontRendererImpl.d("R", (Object)object5, (long)7245089203305463532L, (long)l);
        }
        FontRendererImpl.d("R", (Object)object, (Object)FontRendererImpl.d("R", (Object)object4, (long)7243700311479015968L, (long)l), (Object)FontRendererImpl.d("R", (Object)object, (Object)FontRendererImpl.d("R", (Object)object4, (long)7243700311479015968L, (long)l), (boolean)((3 >> 2)) != 0, (long)7255839276426745651L, (long)l), (long)7258528046956811827L, (long)l);
        return (double)FontRendererImpl.d("R", (Object)object4, (long)7245089203305463532L, (long)l);
    }

    @Override
    public double drawWrappedText(class_4587 class_45872, String string, double d, double d2, int n, boolean bl, double d3, double d4) {
        long l = b ^ 0x6F0EDBC70A3BL;
        boolean bl2 = bl;
        FontRendererImpl c_416E32 = this;
        return (double)FontRendererImpl.d("R", (Object)c_416E32, (Object)class_45872, (Object)FontRendererImpl.d("\u00e5", string, (long)3406955995725312062L, (long)l), (double)d, (double)d2, (int)n, (boolean)bl2, (double)d3, (double)d4, (long)3409076030404806875L, (long)l);
    }

    public void method27(NamedImpl object, int n) {
        block17: {
            Object object2;
            long l;
            block15: {
                String[] stringArray;
                block16: {
                    l = b ^ 0x1814A4251AA2L;
                    stringArray = FontRendererImpl.field485();
                    FontRendererImpl c_416E32 = object3;
                    Object object3 = object;
                    object = c_416E32;
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        object2 = object3;
                                        if (stringArray == null) break block15;
                                        if (object2 == null) break block16;
                                    }
                                    catch (IllegalStateException illegalStateException) {
                                        throw FontRendererImpl.a(illegalStateException);
                                    }
                                    object2 = object3;
                                    if (stringArray != null) {
                                    }
                                    break block15;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw FontRendererImpl.a(illegalStateException);
                                }
                                if (((NamedImpl)object2).equals(((FontRendererImpl)object).string110)) {
                                }
                                break block16;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw FontRendererImpl.a(illegalStateException);
                            }
                            if (n != ((FontRendererImpl)object).field441) break block16;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw FontRendererImpl.a(illegalStateException);
                        }
                        return;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw FontRendererImpl.a(illegalStateException);
                    }
                }
                try {
                    ((FontRendererImpl)object).field405();
                    ((FontRendererImpl)object).string110 = object3;
                    ((FontRendererImpl)object).field441 = n;
                    if (stringArray == null) break block17;
                    object2 = object3;
                }
                catch (IllegalStateException illegalStateException) {
                    throw FontRendererImpl.a(illegalStateException);
                }
            }
            if (object2 == null) {
                return;
            }
            Object object4 = object;
            Object object5 = object;
            ((FontRendererImpl)object).string87 = ((NamedImpl)object3).field95();
            ((FontRendererImpl)object5).field283();
            ((FontRendererImpl)object4).field158((int)512);
            ((FontRendererImpl)object5).string87();
            ((FontRendererImpl)object4).invoke32();
        }
    }

    private void invoke102(String string) {
        block18: {
            CallSite callSite;
            ArrayList arrayList;
            CallSite callSite2;
            FontRendererImpl c_416E32;
            long l;
            block17: {
                CallSite callSite3;
                ArrayList arrayList2;
                block14: {
                    l = b ^ 0x1993A44C29E8L;
                    c_416E32 = this;
                    arrayList2 = new ArrayList();
                    HashSet hashSet = new HashSet();
                    int n = 3 ^ 3;
                    callSite2 = FontRendererImpl.d("\u00e5", (long)908501945825647603L, (long)l);
                    while (n < FontRendererImpl.d("R", string, (long)917767649950255186L, (long)l)) {
                        block16: {
                            CallSite callSite4;
                            CallSite callSite5;
                            block15: {
                                CallSite callSite6 = FontRendererImpl.d("R", string, (int)n, (long)908221280253684088L, (long)l);
                                n += FontRendererImpl.d("\u00e5", (int)callSite6, (long)907384330773186945L, (long)l);
                                callSite5 = FontRendererImpl.d("R", (Object)c_416E32, (int)callSite6, (int)(3 >> 2), (long)915335575732294843L, (long)l);
                                try {
                                    try {
                                        callSite3 = FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00fc", (Object)c_416E32, (long)901277196954162142L, (long)l), (Object)callSite5, (long)900983473543227872L, (long)l);
                                        if (callSite2 == null) break block14;
                                        if (callSite2 == null) break block15;
                                    }
                                    catch (IllegalStateException illegalStateException) {
                                        throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)903854530385186613L, (long)l);
                                    }
                                    if (callSite3 != false) continue;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)903854530385186613L, (long)l);
                                }
                                callSite4 = FontRendererImpl.d("R", hashSet, (Object)callSite5, (long)929997428678435115L, (long)l);
                            }
                            try {
                                if (callSite2 == null) break block16;
                                if (callSite4 == false) continue;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)903854530385186613L, (long)l);
                            }
                            callSite4 = FontRendererImpl.d("R", arrayList2, (Object)callSite5, (long)907952128679626268L, (long)l);
                        }
                        if (callSite2 != null) continue;
                    }
                    try {
                        arrayList = arrayList2;
                        if (callSite2 == null) break block17;
                        callSite3 = FontRendererImpl.d("R", arrayList, (long)906889720469722959L, (long)l);
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)903854530385186613L, (long)l);
                    }
                }
                if (callSite3 != false) {
                    return;
                }
                arrayList = arrayList2;
            }
            CallSite callSite7 = callSite = FontRendererImpl.d("R", arrayList, (long)905347533220456342L, (long)l);
            while (FontRendererImpl.d("R", (Object)callSite7, (long)914677652782501218L, (long)l) != false) {
                Render$5 c_1F811C = (Render$5)((Object)FontRendererImpl.d("R", (Object)callSite, (long)914232148479463317L, (long)l));
                try {
                    if (callSite2 != null) {
                        callSite7 = callSite;
                        FontRendererImpl.d("R", (Object)c_416E32, (Object)c_1F811C, (2 & 5) != 0, (long)916317326178340307L, (long)l);
                        continue;
                    }
                    break block18;
                }
                catch (IllegalStateException illegalStateException) {
                    throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)903854530385186613L, (long)l);
                }
            }
            FontRendererImpl.d("R", (Object)c_416E32, (long)918517475941429475L, (long)l);
        }
    }

    private void field494(List<Render$3> list, class_8030 class_80302) {
        block15: {
            Object object;
            CallSite callSite;
            Matrix3x2f matrix3x2f;
            FontRendererImpl c_416E32;
            long l;
            block16: {
                Object object2;
                CallSite callSite2;
                block13: {
                    block14: {
                        block12: {
                            l = b ^ 0x2492B8E6B714L;
                            callSite2 = FontRendererImpl.d("\u00e5", (long)-7897175514889403121L, (long)l);
                            c_416E32 = object3;
                            try {
                                try {
                                    if (FontRendererImpl.d("R", list, (long)-7896544745363109453L, (long)l) == false && FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00fc", (Object)c_416E32, (long)-7890747902752374340L, (long)l), (long)-7905248453084512658L, (long)l) != null) break block12;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-7892804736211611191L, (long)l);
                                }
                                return;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-7892804736211611191L, (long)l);
                            }
                        }
                        matrix3x2f = new Matrix3x2f((Matrix3x2fc)FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00fc", (Object)c_416E32, (long)-7894547079346519675L, (long)l), (long)-7890697871660514165L, (long)l));
                        Object object3 = FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00e5", (long)-7920224671612207095L, (long)l), (Object)FontRendererImpl.d("T", (long)-7892751474455136456L, (long)l), (long)-7895160397792275764L, (long)l);
                        FontRendererImpl c_416E322 = c_416E32;
                        object3 = FontRendererImpl.d("\u00e5", (Object)FontRendererImpl.d("R", (Object)FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00fc", (Object)c_416E322, (long)-7890747902752374340L, (long)l), (long)-7905248453084512658L, (long)l), (long)-7894139213187186982L, (long)l), (Object)object3, (long)-7891941127669949949L, (long)l);
                        callSite = FontRendererImpl.d("R", (Object)FontRendererImpl.d("R", (Object)((IMixinGuiGraphics)((Object)FontRendererImpl.d("\u00fc", (Object)c_416E322, (long)-7894547079346519675L, (long)l))), (long)-7898437818681211578L, (long)l), (long)-7896747613425672898L, (long)l);
                        object2 = callSite;
                        try {
                            try {
                                if (callSite2 == null) break block13;
                                if (object2 == null) break block14;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-7892804736211611191L, (long)l);
                            }
                            object2 = FontRendererImpl.d("R", (Object)callSite, (Object)class_80302, (long)-7890825464561509694L, (long)l);
                            break block13;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-7892804736211611191L, (long)l);
                        }
                    }
                    object2 = class_80302;
                }
                object = object2;
                try {
                    try {
                        if (callSite2 == null) break block15;
                        if (object != null) break block16;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-7892804736211611191L, (long)l);
                    }
                    return;
                }
                catch (IllegalStateException illegalStateException) {
                    throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-7892804736211611191L, (long)l);
                }
            }
            FontRendererImpl c_416E323 = c_416E32;
            FontRendererImpl.d("R", (Object)FontRendererImpl.d("R", (Object)((IMixinGuiGraphics)((Object)FontRendererImpl.d("\u00fc", (Object)c_416E32, (long)-7894547079346519675L, (long)l))), (long)-7891342594222772158L, (long)l), (Object)new Render$24((RenderPipeline)((Object)FontRendererImpl.d("T", (long)-7905346153342423786L, (long)l)), (class_11231)object3, (class_8030)((Object)callSite), (class_8030)object, matrix3x2f, (int)FontRendererImpl.d("\u00fc", (Object)c_416E323, (long)-7890386572505438025L, (long)l), (int)FontRendererImpl.d("\u00fc", (Object)c_416E323, (long)-7891028193072237644L, (long)l), (List<Render$3>)((Object)FontRendererImpl.d("\u00e5", list, (long)-7897016939021321396L, (long)l))), (long)-7892120035042491589L, (long)l);
        }
    }

    private void field158(int n) {
        long l = b ^ 0x190A25C92A3CL;
        int n2 = n;
        FontRendererImpl c_416E32 = this;
        int n3 = n2;
        class_1011 class_10112 = new class_1011(class_1011.class_1012.field_4997, n3, n3, (5 >> 3) != 0);
        int n4 = n2;
        int n5 = 2 & 5;
        class_10112.method_4326(n5, n5, n4, n4, n5);
        c_416E32.field601 = n2;
        c_416E32.field506 = c_416E32.field601;
        c_416E32.field470 = 3 >> 2;
        c_416E32.method7 = c_416E32.field470;
        c_416E32.decode11 = 2 & 5;
        c_416E32.field54.string39(class_10112);
    }

    @Override
    public void popScissorBox() {
        long l = b ^ 0x2E93B66047A6L;
        FontRendererImpl c_416E32 = this;
        c_416E32.field120();
        c_416E32.K.method_44380();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void field628(Render$5 object, boolean bl) {
        Object object2;
        long l;
        block27: {
            CallSite callSite;
            CallSite callSite2;
            block23: {
                block24: {
                    Object object3;
                    block25: {
                        block26: {
                            Object object4;
                            block21: {
                                block22: {
                                    block20: {
                                        l = b ^ 0x158C2D47CAE5L;
                                        callSite2 = FontRendererImpl.d("\u00e5", (long)-1182571299030189826L, (long)l);
                                        FontRendererImpl c_416E32 = object5;
                                        Object object5 = object;
                                        object = c_416E32;
                                        try {
                                            try {
                                                object4 = object;
                                                if (callSite2 == null) break block20;
                                                if (FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00fc", (Object)object4, (long)-1172838917558899244L, (long)l), (Object)object5, (long)-1185040792209503507L, (long)l) != false) return;
                                            }
                                            catch (IllegalStateException illegalStateException) {
                                                throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-1187209810736092104L, (long)l);
                                            }
                                            object4 = object;
                                        }
                                        catch (IllegalStateException illegalStateException) {
                                            throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-1187209810736092104L, (long)l);
                                        }
                                    }
                                    try {
                                        try {
                                            if (callSite2 == null) break block21;
                                            if (FontRendererImpl.d("\u00fc", (Object)object4, (long)-1160161422574814971L, (long)l) != null) break block22;
                                            return;
                                        }
                                        catch (IllegalStateException illegalStateException) {
                                            throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-1187209810736092104L, (long)l);
                                        }
                                    }
                                    catch (IllegalStateException illegalStateException) {
                                        throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-1187209810736092104L, (long)l);
                                    }
                                }
                                object4 = object;
                            }
                            CallSite callSite3 = FontRendererImpl.d("R", (Object)object4, (Object)object5, (long)-1186046956980307511L, (long)l);
                            FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00fc", (Object)object4, (long)-1172838917558899244L, (long)l), (Object)object5, (Object)callSite3, (long)-1160084416793047158L, (long)l);
                            int n = 3 >> 2;
                            try {
                                try {
                                    try {
                                        try {
                                            object2 = FontRendererImpl.d("R", (Object)object4, (Object)object5, (Object)callSite3, (Object)FontRendererImpl.d("R", (Object)object, (long)-1188549339557289265L, (long)l), (long)-1159777187969131783L, (long)l);
                                            if (callSite2 == null) break block23;
                                            if (object2 != false) break block24;
                                        }
                                        catch (IllegalStateException illegalStateException) {
                                            throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-1187209810736092104L, (long)l);
                                        }
                                        object3 = FontRendererImpl.d("R", (Object)object, (long)-1183236221567583114L, (long)l);
                                        if (callSite2 == null) break block25;
                                    }
                                    catch (IllegalStateException illegalStateException) {
                                        throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-1187209810736092104L, (long)l);
                                    }
                                    if (object3 != false) break block26;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-1187209810736092104L, (long)l);
                                }
                                FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00fc", (Object)object, (long)-1172838917558899244L, (long)l), (Object)object5, (long)-1180072026353648363L, (long)l);
                                FontRendererImpl.d("R", (Object)FontRendererImpl.d("\u00fc", (Object)object, (long)-1185301252689940269L, (long)l), (Object)object5, (Object)FontRendererImpl.d("T", (long)-1186996918016534696L, (long)l), (long)-1160084416793047158L, (long)l);
                                return;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-1187209810736092104L, (long)l);
                            }
                        }
                        object3 = true;
                    }
                    callSite = object3;
                }
                object2 = bl;
            }
            try {
                if (callSite2 == null) break block27;
                if (object2 == false) return;
            }
            catch (IllegalStateException illegalStateException) {
                throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-1187209810736092104L, (long)l);
            }
            object2 = callSite;
        }
        try {
            if (object2 != false) return;
            FontRendererImpl.d("R", (Object)object, (long)-1174816248623410194L, (long)l);
            return;
        }
        catch (IllegalStateException illegalStateException) {
            throw (Throwable)FontRendererImpl.d("\u00e5", (Object)illegalStateException, (long)-1187209810736092104L, (long)l);
        }
    }

    private int field377(int n) {
        int n2;
        block4: {
            int n3;
            block5: {
                long l = b ^ 0x32BC9AB9F522L;
                String[] stringArray = FontRendererImpl.field485();
                n3 = n;
                FontRendererImpl c_416E32 = this;
                try {
                    try {
                        n2 = n3 & -67108864;
                        if (stringArray == null) break block4;
                        if (n2 != 0) break block5;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw FontRendererImpl.a(illegalStateException);
                    }
                    return n3 | -16777216;
                }
                catch (IllegalStateException illegalStateException) {
                    throw FontRendererImpl.a(illegalStateException);
                }
            }
            n2 = n3;
        }
        return n2;
    }

    public static void invoke47(String[] stringArray) {
        string158 = stringArray;
    }

    public static String[] field485() {
        return string158;
    }

    private static IllegalStateException a(IllegalStateException illegalStateException) {
        return illegalStateException;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4E4D;
        if (d[n2] == null) {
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
                throw new RuntimeException("org/rusherhack/client/impl/render/FontRendererImpl", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes("ISO-8859-1");
            FontRendererImpl.d[n2] = FontRendererImpl.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = FontRendererImpl.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/render/FontRendererImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7396;
        if (g[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = f[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])h.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/render/FontRendererImpl", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            FontRendererImpl.g[n2] = n3;
        }
        return g[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = FontRendererImpl.b(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/render/FontRendererImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (FontRendererImpl.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 0;
            case 1 -> 30;
            case 2 -> 4;
            case 3 -> 27;
            case 4 -> 59;
            case 5 -> 38;
            case 6 -> 11;
            case 7 -> 46;
            case 8 -> 42;
            case 9 -> 52;
            case 10 -> 25;
            case 11 -> 45;
            case 12 -> 62;
            case 13 -> 34;
            case 14 -> 48;
            case 15 -> 16;
            case 16 -> 21;
            case 17 -> 47;
            case 18 -> 14;
            case 19 -> 53;
            case 20 -> 55;
            case 21 -> 37;
            case 22 -> 57;
            case 23 -> 54;
            case 24 -> 8;
            case 25 -> 60;
            case 26 -> 49;
            case 27 -> 3;
            case 28 -> 31;
            case 29 -> 22;
            case 30 -> 29;
            case 31 -> 43;
            case 32 -> 50;
            case 33 -> 1;
            case 34 -> 40;
            case 35 -> 20;
            case 36 -> 19;
            case 37 -> 13;
            case 38 -> 23;
            case 39 -> 36;
            case 40 -> 44;
            case 41 -> 35;
            case 42 -> 6;
            case 43 -> 15;
            case 44 -> 33;
            case 45 -> 2;
            case 46 -> 5;
            case 47 -> 18;
            case 48 -> 39;
            case 49 -> 58;
            case 50 -> 61;
            case 51 -> 17;
            case 52 -> 10;
            case 53 -> 32;
            case 54 -> 56;
            case 55 -> 41;
            case 56 -> 24;
            case 57 -> 28;
            case 58 -> 63;
            case 59 -> 26;
            case 60 -> 12;
            case 61 -> 51;
            case 62 -> 7;
            default -> 9;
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
        FontRendererImpl.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] = "[A\u001a \\\u0015G[\u0018|F\u0001WXSmB\tQ]\t G\rD_S|K\u000ePV\u000f \u0234";
        objectArray[1] = ";}\u001a\u0006\u0016}%u\u0000Iui!";
        objectArray[2] = Void.TYPE;
        FontRendererImpl.l[2] = "java/lang/Void";
        objectArray[3] = "b}\u0002Y\u000bCir\u0013\u0016jMby\u0017L";
        objectArray[4] = Boolean.TYPE;
        FontRendererImpl.l[4] = "java/lang/Boolean";
        objectArray[5] = "hX\u001dI$7uMEne8v";
        objectArray[6] = " puu>9<jw)$-,i<8 %*lfu%!?n<))\"+g`u\u0273";
        objectArray[7] = "ogwoO.\u001aG|`^ag_ogW(\u000f";
        objectArray[8] = "a1\u00040YQ}+\u0006lCEm(M}GMk-\u00170BI~/MlNJj&\u00110\u01b2";
        objectArray[9] = "\\p3\t\u0011\u001a@j1U\u000b\u000ePizD\u000f\u0006Vl \t\n\u0002CnzU\u0006\u0001Wg&\t\u0471";
        objectArray[10] = "gC\u000e{y\u001dgC\u0019'u\u0012}\b\u00199u\u0007zyKe%E";
        objectArray[11] = "[wykc\u001cPxh$\u0004\u001c]shk!#Ew{o\b\bRs\u007f~$\u001f_";
        objectArray[12] = "\nv@\u0012S<\u0016lBNI(\u0006o\t_M \u0000jS\u0012H$\u0015h\t\u00c6";
        objectArray[13] = "\tQ<9E\u0014\u0015K>e_\u0000\u0005HutX\u0013\u0003\r(rC\u0015\u000fM<9y\u0014\u000bA>ed\u0004\u0012W2yP";
        objectArray[14] = "s~\u001eOD&xq\u000f\u0000'+mw";
        objectArray[15] = Double.TYPE;
        FontRendererImpl.l[15] = "java/lang/Double";
        objectArray[16] = "\u001f\u000b\u0002 {\"\u0003\u0011\u0000|a6\u0013\u0012Kme>\u0015\u0017\u0011 `:\u0000\u0015K|l9\u0014\u001c\u0017 \u0401";
        objectArray[17] = "\u001c\u0003 ^\"8\u0002\u000b:\u0011@$\u0005\u0016";
        objectArray[18] = "\u000bE\u001bt;I\u0017_\u0019(!]\u0007\\R9&N\u0001\u0019\u000f?=H\rY\u001bt\u001aY\u0010C\u00154.";
        objectArray[19] = Integer.TYPE;
        FontRendererImpl.l[19] = "java/lang/Integer";
        objectArray[20] = "\u001fTJd\u001eX\u0001\\P+yY\u0010G]q__";
        objectArray[21] = "a>\u0017k?\u000ej1\u0006$X\f\u007f:\u0006oc";
        objectArray[22] = "A\u001aWFtFJ\u0015F\t\u001cFD\u001aU";
        objectArray[23] = Float.TYPE;
        FontRendererImpl.l[23] = "java/lang/Float";
        objectArray[24] = "6\u0013M\u000f$C=\u001c\\@Y[.\u001bU\t";
        objectArray[25] = ".\nA\u001e\n=2\u0010CB\u0010)\"\u0013\bS\u0014!$\u0016R\u001e\u0011%1\u0014\bB\u001d&%\u001dT\u001e\u0187";
        objectArray[26] = "-\r4?q\u0007-\r#c}\b7F#}}\u001d07u\"(V";
        objectArray[27] = "\u000e$>\u0011:[\u000e$)M6T\u0014o)S6A\u0013\u001e~\no\u0005";
        objectArray[28] = "\u001a\u0014\u0004&\"\u007f\u001a\u0014\u0013z.p\u0000_\u0013d.e\u0007.E<w'";
        objectArray[29] = "h'PO\u00032h'G\u0013\u000f=rlG\r\u000f(u\u001d\u0016UYl";
        objectArray[30] = "PZVO\u0004\u0012PZA\u0013\b\u001dJ\u0011A\r\b\bM`\u0011TZI";
        objectArray[31] = "J= [MXJ=7\u0007AWPv7\u0019ABW\u0007lE\u0013\u0001";
        objectArray[32] = "\r, z\u001bp\u000f2i\u0019\u0010k\u00107?g\t-\u0004=";
        objectArray[33] = "V\"\tl1\u000e]-\u0018#[\rI!\u0013h";
        objectArray[34] = "pY\tjg\u0013pY\u001e6k\u001cj\u0012\u001e(k\tmcNw8";
        objectArray[35] = "\u0016}\u00151%B\u0014c\\R.Y\u000bf\n,7\u001f\u001f\\\u0006~,F";
        objectArray[36] = ",O\nYoC,O\u001d\u0005cL6\u0004\u001d\u001bcY1uLB:\u0019";
        objectArray[37] = "\u001bEsOT]\u0005Mi\u00007I\u0001\u0000@@\u000eZ\b";
        objectArray[38] = "9=b9_w9=ueSx#vu{Sm$\u0007''\u0003/s;zvAm\bi&&\u0000";
        objectArray[39] = "t(lz3\nj v5N\u001aj";
        objectArray[40] = "\\G`a'd@]b==pP^),9xV[sa\u024e";
        objectArray[41] = "'\u0004|W\u0002o;\u001e~\u000b\u0018{+\u001d5\u001a\u001cs-\u0018oW\u0019w8\u001a5\u000b\u0015t,\u0013iW\u0163";
        objectArray[42] = "\t)\u000e\tA9|\t\u0005\u0006Pv\u0001\u0011\u0016\u0001Y?i";
        objectArray[43] = "J\"6>Z\u000bT*,q\u0012\u000bN 46\u001b\u0010\u000e\u000551\u0017\nI,.";
        objectArray[44] = "DIl\r\u0001PXSnQ\u001bDHP%@\u001fLNU\u007f\r\u0012UB\u0015~J]RBUoL\u0004\u000bHTeW\u0016]_\u0015HL\u001dQNC\u007fb\u0010QBTe";
        objectArray[45] = "J\u0001\u0000`y?V\u001b\u0002<c+F\u0018I-g#@\u001d\u0013`j:L]\u0012'%\u000fI\u0016\n+e>g\u0012\u0014+";
        objectArray[46] = "\u0018&)qo[\u00053qy,[\u0015\"qR4\\\u0014\"-u%s\u001f&8u";
        objectArray[47] = "g'\u0011(--g'\u0006t!\"}l\u0006j!7z\u001dT6tw";
        objectArray[48] = "\u0006>zxH1\u000f0y1\u000b<\t0m3\u0016:K%r.Q+\u00174dxb.\u0010\u0005r.Q+\u00174A?@)";
        objectArray[49] = "\u000f\u0010\u0016E@\\\u0013\n\u0014\u0019ZH\u0003\t_\b^@\u0005\f\u0005ESY\tL\u0010\bQL\u0013\u0011\u001e\u0019A\u0007\u0012\u0007\u001f\u000fW[N+<\u0002J@\u000e%\u0004\u0002u[\u0001\u0012\u0019\u0002QZ";
        objectArray[50] = "HSZ\u001e!\u0015HSMB-\u001aR\u0018M\\-\u000fUi\u001f\u0001~H\u0010";
        objectArray[51] = "4eo>,[=klwoV;kxurPy~gh5A%oq>\u0007];~gb\f[3o";
        objectArray[52] = "p\bQ'*Np\bF{&AjCFe&Tm2\u0016:u\u0003}\u0001Dz4x&_\u0014=";
        objectArray[53] = "l\u0010;\f\u007f^l\u0010,PsQv[,NsDq*~\u0010#\u00044";
        objectArray[54] = "V.<\u001dJpV.+AF\u007fLe+_FjK\u0014y\u0001\u0016*\u000f";
        objectArray[55] = "2\u007fjh\u001a!2\u007f}4\u0016.(4}*\u0016;/E/wE{m";
        objectArray[56] = "\u000f|\b\u000b!\u001e\u000f|\u001fW-\u0011\u00157\u001fI-\u0004\u0012FM\u0015{NX";
        objectArray[57] = "vYJp\u001f\u0013\u007fWI9\\\u001eyW];A\u0018;FN.\u0017\u0010|XBp \u0019{RB,\"\u0015eSK7\u001c\u0019";
        objectArray[58] = "e\u0002qk=Se\u0002f71\\\u007fIf)1Ix84tb\u000e?";
        objectArray[59] = "U\u0017\u001f8\u007f9K\u001f\u0005w\u0012#S\u001a\f:%%P\u0018";
        objectArray[60] = "8&d#\u0005\t1(gjF\u00047(sh[\u0002u:p~\u001c\u00036:'_\r\b?,{^\u0011\u0015/,d";
        objectArray[61] = "P8^2\u001a\u007f[7O}w{[+I0@vH";
        objectArray[62] = "9\"\u0001\u0003\u001dG%8\u0003_\u0007S5;HN\u0003[3>\u0012\u0003\u0006_&<H_\n\\25\u0014\u0003\u04fd";
        objectArray[63] = "[&hrRqF30T\u000eqA/wp\u000f\"u";
        objectArray[64] = "5\u0014a|o9(\u00019^.40\u0007";
        objectArray[65] = "sp";
        objectArray[66] = "S\u007f\u0015\u0011_;NjM\u0017\u00145T01\u0015\u0012.Xp\u0004\u001c\u0014h}";
        objectArray[67] = "?pe\u0012ip\"e=!\"\u007f1ta\u001a)v\u001dx}\u00074";
        objectArray[68] = "6\u000f\u0011,\u0014Z+\u001aI\u001f_U8\u000b\u0015$T\\\u0014\u0007\t9I\u001f\u0017\u000b\u001e";
        objectArray[69] = "-;\u0015':\u00060.M {\t3t$*m\u0017/\f\u0006%`\b5";
        objectArray[70] = "\u0016U\f\u0005\u0015=\u000b@T\u0002T2\b\u001a=\bB,\u0014y\u001f\u0010I5\u001fG";
        objectArray[71] = "/\u0000\u0016\"Qf2\u0015N%\u0010i1O&,\u0011s\u0017\u0004\u000e'\u001au\u0006\u000e\u000e7\u001a\u007f1";
        objectArray[72] = "0+1#,0->i\u0010g2.+)%n4";
        objectArray[73] = "\u0001K<U\u0016o\u0001K+\t\u001a`\u001b\u0000+\u0017\u001au\u001cq}II2";
        objectArray[74] = "s^\u000bH#=s^\u001c\u0014/2i\u0015\u001c\n/'ndJT{e";
        objectArray[75] = "F$\u007f\u007ftHF$h#xG\\oh=xR[\u001e>c+\u0014";
        objectArray[76] = "'\u001f\u0017h\u0007k/\u000e@ij>x\bQ%1>btQo\u00047 K\u00127Z+\u001e";
        objectArray[77] = "'\tE0~o0\u0002M\rxk\u0002\u0016\u0015iuq.\u0004t7hp'\u0001Idt,2k";
        objectArray[78] = "y<ZG\u0012[po]JW$%?ZN\tH\u0017h\u0019\u0011W\u001a@>I\u0015\n\u001cp4IH\b$";
        objectArray[79] = ")\t\u0016C1Lm\u0012\u0013@H\u001e+\u000b\u0005H3sh\u000f\u0002G%\u00155\u0019\\KHI#\u0016\u0003Fu\u001a?J\u0016,";
        objectArray[80] = "(7aS\f\u001a60w\u001dk\u025fH9uS\u0006\\3muR\u000f'";
        objectArray[81] = "ADm,3]VOe\u0011$\"\u0010Llc%]\u0012[ehT\u001dCX&i:\u001fPI>\u00118M\u0015Bd!2MH@\\};\u0019J\u001elw;DH&f(,CL\\#!.[.";
        objectArray[82] = "VR\u007f\u00131\u0011\u0019\\b\u0012Z\u0417f\u001d$\u0007%\u0000^\u001c}\u0016a";
        objectArray[83] = "2kA=\bI5f\u0002xi\u0014dp^?\u00046nlCA\u0005\u00172n\u0007q\u000f\u0017ol?.\u0005\u00176f],QAs\n\u0004 \u0017\u0004h;\u0003-TA\t";
        objectArray[84] = "_@_OU|HKWr\u0198\u0003\n\u001b\u0016\u0013PyO\u0012\u0014\u000b2";
        objectArray[85] = "9Cun,h!V\"7Rt2Gyj>Fc\u0007\"=j\u0011e\u0002al0k \u000bctR";
        objectArray[86] = "')\u00047\u000bN{\u007f\u0007u\u0005t]\r)X7.W\u000b$N>2W\u0004=B%._\u000b#\u000f@\u001eg}D2\u0014\u0018l~\n";
        objectArray[87] = "\u0010-7=hP\u0007&?\u0000cU\u00160]|uN\u0019 \u0006auCB4mr`\u001f\u0014Oe8hSAvjrrR\u007f&c1bT\u0004rc0k/\u0016*7mtTB*6d\u000fC\u0010tb8?I\u0010)`\u00005^\u001f l=fBC5\u0006ij\u001e\u00124}=j\u001f\u001bO";
        objectArray[88] = "-\u001emdSg/]k.,qP\rwoS4h\trvE]?\u0019vjEe;\u001co|,";
        objectArray[89] = "^1\u0005!:rI:\r\u001c\u045d\r]<\u000fxe=W<Rz]6P-H}l1]n\r\u001c";
        objectArray[90] = "z\n9I\u0013Q~\u000f _z\rx\u0017,J\u001aiy\u001exRBYs\u001e%Pz";
        objectArray[91] = "\u001a<^\u0016fr\u001e9G\u0000\u000f+\u000e\nA\u0011s;u}U\t` H.IUuJ";
        objectArray[92] = "T\u000e\u0004\u000fc=C\u0005\f2\u03e9B\u0001UMSf8D\\OK\u0004";
        objectArray[93] = "jQg.\u0003Q6\u0007dl\rk\u0010uJA+&\u0015tVL0-\u001c8\"|\bVo\u0005vz\u0003U!";
        objectArray[94] = "ce~bu3*3%++Q\u01ecZ}?$<!!)?%5Z";
        objectArray[95] = "1J\"TY\u0000$\u0019vR:]O\u001ag\u0013E\u0018w\u001eb\nSq \u000ef\u0016SI$\u000b\u007f\u0000:";
        objectArray[96] = "\u0011{!w99\u0013%)+Fc\u001878}*QLvc'y\u0006\u001c.iw=}H.h~Fj\u001ap<\"v`\u001a->\u001a";
        objectArray[97] = "F\u0016?5\u0002\rJ\u00166qm\fL\u001b$k\u0001>\u0018_u2Si\u001b\u0016$c\u0007TH\nxvm";
        objectArray[98] = "7\u0004\u001c]+U \u000f\u0014`\u05c1*8\u0001\\Q+\u0017&\u0006J\u001fLC=W@\u001b7\u0017=VI`%Oi\u000bV\u001bqOh\u0002-\f#\u0011<^\u001d\u0006#L>f\u0017\u0011,E2[D\rpPX\\\u0014\u0018-H\"\u0019\u001d\u001a5*";
        objectArray[99] = "\u0012!Ls\u0002\b\bc\u0018qpP\u000fPB|\u0011M\u0019\u001eJ\u007fA\\\u000fe\u001e\u007f@Ut$Rz\u001f[IwN&\n1";
        objectArray[100] = "g\u007fXnc&,8Y}rM\"&\u007fmg7%AXb5)fqRbh+^x\u0005n~uc/Xwaw^";
        objectArray[101] = "\u000b!<\u001fj7\u00030k\u001e\u0007dU/x^{bs$II|bT6\u0000\u0019~aY'fDh?UJ}\u001fk}I2yF~q2pyMlbT-o\u0013`\u000f";
        objectArray[102] = "Xx\u0004+f\u0010Os\f\u0016\u0225oKa\u0005h\u007f\u000eN\"K{\u0001U\u000ebTt{\u0010\u0007`L\u0016";
        objectArray[103] = "~x<}{\u0002is4@\u03c3}}u6$$Mwuk&\u001c\u0011~!ix,\u001b~|k@!\u0019w{n~z\u0013ug\r";
        objectArray[104] = "f,9+pIsqyk\nUfg}\u00150Je|lsm\\;p\u0001";
        objectArray[105] = "dXLd?B5\u001f\u00178A\u030eX\u001f\r5.\u0010eL\u0011i;z";
        objectArray[106] = ")\b\u000eL\u0015\u0016tE\u0003^Kt\u007fT\u0002|N\u0018lY~JJE}B\u0005\u001eJDt9";
        objectArray[107] = "!(voV\u0017h~-&\bu\u03c9\u0017v)\t\n%}f>RJ\u0018";
        objectArray[108] = "\u000eR+89/\u0002R\"|V.\u0004_0f:\u001cP\u001ba>mKPM,h*4Y\u001e+eoK";
        objectArray[109] = "q\u0007T\u0015^Io\u0000B[9\u0158\u0011\t@\u0015T\u000fj]@\u0014]t";
        objectArray[110] = "X?+Q-VMbk\u0011WL\\\u007fU\u0002'P5>b\u000f8F\bm~S-,";
        objectArray[111] = "\u001c8KdT?\u001e+Z|,4N)Uy@\u0006\u001dl\u0004\"\u0015QO:\u000ez\u0014aE:Sx,=LnQ&\u001c7L3S\u001e@>\u00181\r.J>E35$\u0015)B7Oa\u001c+ZU";
        objectArray[112] = "v@3\u0004\u0010laK;9\u03ac\u0013#\u001bzX\u0015if\u0012x@w";
        objectArray[113] = "\u0003\u0003\u0007\u0014[{\u0014\b\u000f)Si\u0010/QO@D\u0001\u0000YI@\u0004\u0005\u0004\u0007DG\u007fQ\u0004\u0006M<";
        objectArray[114] = "-viY=q$'u\n>\u0015z-vS?B)r+\u0007h\u0015-w|F1\u007fo#f\n-";
        objectArray[115] = "i`\u007fq[l{p?t'\u051e\u0012su~Dm/0qf\u0017\u0007";
        objectArray[116] = "9\u000b\u0001|\tFj@O|6\u0390SS\u001aw[\u0003(\u0007\u001avRx";
        objectArray[117] = "ie]\b\u0015\u0006~nU5\u0509y;c\nT\u0011G`i\bHrCwg\u0003_O\u0010k;\u00165H@~f\u000eO\rI|~l";
        objectArray[118] = "B)H-\u0017s\\.^cp\u014c\"'\\-\u001d5Ys\\,\u0014N";
        objectArray[119] = "8\u001aJUpp&\u001d\\\u001b\u0017\u053bX\u0014^Uz6#@^TsM";
        objectArray[120] = "<\u0006o\r;4+\rg0\u0537Kj\u000fb\f1sb\u001e5\r";
        objectArray[121] = "zS(\u0004|=mX 9\u0206BzJcFrz~OzP\u001b\"r@(^&<uVf9";
        objectArray[122] = "%\nwf\u0017\u00062\u0001\u007f[\u0182y \u0016y$M\u00130\u0001\"dp\u00134W9f\u001a\u0003#\fy[";
        objectArray[123] = "\u0011_o\u0007cm\u0006Tg:\u0141\u0012\u0012Re^<\"\u0018R8\\\u0004u\u000fFgU`y\u000fO#:h}EYf\nb}\u0018[^";
        objectArray[124] = "7u\n>]^%iB?g\u001d3iF, \rZaTz\u0003[jkT'\u0001c7u\n>]^%iB?g";
        objectArray[125] = "nk\u0018D\u0016&= VD)\u0216\u00043\u0003ODc\u007fg\u0003NM\u0018";
        objectArray[126] = "\u0004eH}\n2\u0012wM+p6\u0002b.)\u0014$\u0002\u001eJ9\u001e2\u0002x\u0017/@>o";
        objectArray[127] = "\n\t=Z\u0007,\u0004\u001f-Wn5\u0004\u001c6A\u0002\u0007PXk\u001fQP\n\t=Z\u0007,\u0004\u001f-Wn";
        objectArray[128] = "R\u0005Jf}$\u0016\u0003@-E)W\u0003La(\rW\u0007]}$)Vn\u001c-{=J\u000fL%  Bn";
        objectArray[129] = " ,]=\u0015B:n\t?g\u0017!nX0\n%/wO9g\u0012#\"_/\u001cF##VT";
        objectArray[130] = "3^Uf\u001dK%LP0g\u01c4X\u001f\u001c;\bJeL\u0000g\u001d b\u001c\u0015:\u0005Z'\u0015\u0017\"g";
        objectArray[131] = "{@\u001eoI\u0013yW\u0017d8'ECK,U\u0017>\u0017K-\\l";
        objectArray[132] = "=hL<\u0001q*cD\u0001\u000f\u000emt@s\u0016w74A~f1,7\u000fq\u001fkl6\u0002\u0001";
        objectArray[133] = "3\u001dx\u0014e\u00021\u001fv\u001a\u0006~\u0000!Vc\\:3\u001dx\u0014e\u00021\u001fv\u001a";
        objectArray[134] = "42p?+\n7q/:S\u001e<iN46T0t5`6U9\u000f'8b\b&ts8c\u0001]";
        objectArray[135] = "8\u001d\u000b\u0005H|iZPY6\u04a0\u0004\\F\u0004\u0007:<\r\u0001_[";
        objectArray[136] = "lJj?%XzXoi_\u03e8\u0007\u000b#b0Y:X?>%3";
        objectArray[137] = "+6ie\u001fL<=aX\u00153(;c<@\u0003\";>>xT5/a7\u001cX5&%XDNte&`\u0015\t/9X";
        objectArray[138] = "Yi(F\tN\tas[\u0001/\f8mA\tT\rY,\u0000\u0016N\u0002#i\t\u0014V`";
        objectArray[139] = "\u0003fj@33\u0001u{XK6XloWKg\u0005suX1\"\fqm:";
        objectArray[140] = "m-\u0000\u0015r+)6\u0005\u0016\u000b\u0125\u0016i\u001b\u0004wu'n\u0016G2\u0014";
        objectArray[141] = "hB\u0015G/\u00194\u0014\u0016\u0005!#\u000fb-\"\u0010t\u0018m5>\u0014g\u0010b2(\u001aeQ\u0011\u0010\u00116N7L\u0006O:";
        objectArray[142] = "\u000bbRY0-[7]EU:\u0001`R@\u000b=\u0001zV<:8\n8W^8l\\};";
        objectArray[143] = "\u0012SN\u0004C(\u0005XF9\u024aWG\b\u0007XF-\u0002\u0001\u0005@$";
        objectArray[144] = "\u0018t\u001e4\n D\"\u001dv\u0004\u001a\u007fT&Q5M{P$@5@vD?E<[}Lb6\u0001tJp\u0004k\u0017*F";
        objectArray[145] = "TC:7VR\u0017G\"d<\nFD<3P8\u0014\u0001bi\ro[Q>j\u0007^[Y\"%<";
        objectArray[146] = "3{\u001dJ\u000een6\u0010XP\u0007e'\u0011eYfe*\u0011%]b;'\u0016^\tb:.m";
        objectArray[147] = "kFHR*Qi\u0018@\u000eU\u000bb\nQX996K\n\u000finf\u0013\u0000R.\u00152\u0013\u0001[U\u0002`MU\u0007e\b`\u0010W?";
        objectArray[148] = "=\u00018&K\u001c>Bg#3\u00183G\u0006-VB9G}yVC0<o!\u0002\u001e/G;!\u0003\u0017T";
        objectArray[149] = "\u001ano\"_\u0014\br'#eH\u0011j\u00004\u0001T\u001a\u001622^MO&82\u0003Ow";
        objectArray[150] = "7\u0011.\f;\u0006kAyP={k\u0013o\t<\u0017YD,UjF\u000e\u001fuY$\u0004pC+\u000bd{b\u0011(\rcKh\u0011u\u000f[\u001c\u007f\u0005*\u0006?\u0010\u007f\fni1\u00051\u0001.\u0003!\u0012jA\u0013";
        objectArray[151] = "6\b\u0003\u0014b\u001b/M\u0004M\u000fD\"I<\u001f~+uL\u0011\u0019bM(ZO\u0015\u000f";
        objectArray[152] = ",|0+xZ;w8\u0016\u014b%y'yw}_<.{o\u001f";
        objectArray[153] = "`\u001f\u0000\u001d\u0006@w\u0014\b \u01e1?0\u0010OZ\u0019Q2\u0003^Ba";
        objectArray[154] = "\u00071\u0010!tW\u000b1\u0019e\u001bV\r<\u000b\u007fwdYxZ('3Z1\u000bwq\u000e\t-Wb\u001b";
        objectArray[155] = "I\u001blG\u0000l^\u0010dz$\u0013@\u00011\u0019\u0019jX\u0014f@";
        objectArray[156] = "oZ\u0018N)=+R\u0017Cx\r\t*8c[\roZ\u0018N)=+R\u0017Cx";
        objectArray[157] = "\u0019p3eC\u0001\u000e{;X\u0450~\u001cl='\u0019\u0014\f{fg$\u001a\u000elsaHO\u001b+nX\u001eG\u000es`\"[N\fk\u0002";
        objectArray[158] = "+\u001dF/{M#\f\u0011.\u0016\ro\n3wru+\u001dF/{M#\f\u0011.\u0016O+\u000e\u001bql\n\"\f\u0003\u0013";
        objectArray[159] = "\u001b\u0003\u0011{~2\f\b\u0019F\u04ddM\u001d\u0004\u0011+b6I\u0004\u0010\"";
        objectArray[160] = "\rkk\u0004R\u0002X~,\u0019k\u000b\u0004ou\u0012\u00079U\"*MRn\rkk\u0004R\u0002X~,\u0019k\n\u0011mdL\u0007_\u0004*yu";
        objectArray[161] = "DF\u0016\u0013\u0001FSM\u001e.\u009d9PHVG\u001aRBX\u0016B";
        objectArray[162] = "h\u001be\u0011Q&p\u000e2H/:c\u001fi\u0015C\b3Z5N\u001f_i\u001ad\u000e\u00115m\\8\u0010/";
        objectArray[163] = "ft\u0016\u000ew\u000fxs\u0000@\u0010\u00d3\u0006y\u0019\u0000o\u000fli\u000e[/2";
        objectArray[164] = "QY5>k\u000eSN<5\u001a\u038eo_jw~I_Uj*|q";
        objectArray[165] = "p9=}\f{!~f!r\u0192L-h}\u001f87yh|\u0016C";
        objectArray[166] = "QU\u0017),XF^\u001f\u0014\u0578'RX\u001dps\u0017XX@r";
        objectArray[167] = "\u0012#!$\u001ejV%+o&c\u00004\u0014\u0010l\f\u0001'u;\u001e<\u000b'(9&`\u0002s*g\u0016j\u0002.(_JcV,vo@c\u000b.N";
        objectArray[168] = "F|]*\u0000JQwU\u0017\u01945EqWs_\u0005Oq\nqgRXeUx\u0003^Xl\u0011\u0017\u000eP\u0018s\u0017lZP\u0019zl";
        objectArray[169] = "\u0004g\nfl6\u000b\"N4\u0000?\u0018$:wa\n\u0018>\u0019gz\u000b\t1\tg\u0000!\u0007`K2~,\u0007:I\n";
        objectArray[170] = "\u000bHg}=\"\t[veE)YYy`)\u001b\b\u001e#9E [\u001e}?u*[C\u007f\u0007)#\u000fA!7##RC\u0019k*wP\u001d)a**R%uh~(\f\u0015\u007fh#*4Iv<!t\u0004Cva#L\u000e\u001caf'6K\u0015c~E";
        objectArray[171] = "\r|?jK\u001e\u0005mhk&MSq\u007f?G@OTn'&\u001cMyh;@A['dV\u001cWTxikOK\bm\u0003";
        objectArray[172] = "Wf.\u0011K7M$z\u00139pX=<\u0015~`10$ITuJd$H]\u000eWf.\u0011K7M$z\u00139";
        objectArray[173] = "%\r\u000e\\e^2\u0006\u0006a\u0491!&\u0000\u0004\u0005:\u0011,\u0000Y\u0007";
        objectArray[174] = "\u0018p\u0010\u0013\u0013Y\u000f{\u0018.\u018a&McAA\u001e\u001b\u001e\u007f\u001dT";
        objectArray[175] = "\u000fR&\"]\u001f\u0018Y.\u001f\u04e4`Y[+#WXQJ|\"";
        objectArray[176] = "6&\u0016P\u0002X\u007fcJQ\u0006?jq[O\u001dSX#\u001f\u001eB\u0007\u000flNMD\u0004>lFQ\u000b?6%E\u001eD\u0006kz\u001d^\u0002?6&\u0016P\u0002X\u007fcJQ\u0006?";
        objectArray[177] = "qh\u0001&N2fc\t\u001b\u022dM'e\r~I0{5Z\"O";
        objectArray[178] = "!M<L;+}\u001b?\u000e5\u0011Fm\u0004)\u0004FDi\u0010(\u001eX^x\u0001=\rPQ\u007f\u00173\u000f\u0011\"].\u001f$w\u007fKp\u0013";
        objectArray[179] = "\u001e\u001c\u0011^\u0017\u0006E\u0016\u0013Bt\u02b5#\u0014\u0018\u0004\u0010\u0000\u0013\u001e\u0018Y\u00128";
        objectArray[180] = "tKQ%?osF\u0012`^55GF%3\u0011+[W9\u00003$VH#^g#IJeo,>\u0011\u0011?^14PP0f51IFYg4=CT2$.(F\u001fY";
        objectArray[181] = "}\\)`h>jW!]\u012cA/Z~<l\u007ftP| \u000f\u007fx\u000ej,p}o\u0007a]";
        objectArray[182] = "MV\u0017Muk\u0018CPPLbDR\t[ P\u0015\u001eS\u0000|\u0007MV\u0017Muk\u0018CPPL";
        objectArray[183] = "b;HNE\u0005u0@s\u0558zg'F\f\u001f\u0010w0\u001dL\"@|9\u0016\u0019\u001f\u0013`e\u0003sF\u0002s(@\u001f\u0013\u001745y";
        objectArray[184] = "v\n*m$\"*\\)/*\u0018\f.\u0007\u0002\nU\u001f?\u0001\u001c\u0010D\u000e*\u0012\u0014\u001fC\u000e%\u0019Uor6^jh;t=]$";
        objectArray[185] = "Jl*pP!Dz:}98Dy!kU\n\u0012=p7\u0005]HcqsF#\u0014=#39>\u0011b=2\u00001[x<\f";
        objectArray[186] = "\u0014(GM\u001ceEo\u001c\u0011b\u0090(<\u0012M\u000f&Sh\u0012L\u0006]";
        objectArray[187] = "z~'[|u/k`FE|sz9M)N!?d\u0010~\u0019{{+C{&`h\"DE}fx(\u0013)(s?5*";
        objectArray[188] = "\u0001@\bA[0\u001b@\u001d\u000f<c\u0019J\u0000\u0012k1I\u0016[~Ej\u0014\u0018\u0003C_j\u0001V";
        objectArray[189] = "?\u0006\u0015pn\nnAN,\u0010\u03e1\u0003\u0012@p}IxF@qt2";
        objectArray[190] = ",=iu-\u001e!=3w\u0015\u0005031,y7bw`r$`ds35u\r=~/rt`gv)*w\u001a\"\u007f+2\u0015";
        objectArray[191] = "=H+\u001a\u001a\u000b*C#'\u02c2t1\u0012}[CM>XgZ}\u001d7\u001bw\\\u0006I7\u001a~'\u0014\u0011cGa\\@\u0011bN\u001aK\u0012O6\u0012*A\u0012\u00124*#\u0018\u0017L2HjNL\u0005l*";
        objectArray[192] = "DhIW\nk\u000bfTVa\u03d1t'\u0012C\u001ezL&KRZ";
        objectArray[193] = "qWf.CvcG&+?\u01bf\n\u0004z9Eed\u0006i(]\u001d0\u0002o&]gu\u000bm>?";
        objectArray[194] = "6\f[T]s2\tBB4 >\u001bLsS*?\u000bhW4'6LE\u0013\u0004-6\u0011G+X$b\u0013\u0019\u001bR$?\u0011!";
        objectArray[195] = "/]p<W>8Vx\u0001\u03daA,Pze\bq&P'g0{1_.k\r(-\u0003;\u0001";
        objectArray[196] = "P\u0019\\\u000f\f\u000e\\\u0019UKc\u0004V\u0005CZ4P\u000bS\u0019\u000ec\rF\u0013\u001eY\u0007\u0001F\u001aZ";
        objectArray[197] = "8qoM\u0000-!4h\u0014mr,0MB\t`,L)R\u0003v,*tD]zA";
        objectArray[198] = "n-r7p=y&z\n\u0472B}4sti#xw=g\u0017";
        objectArray[199] = "\u0005(^]Bi\u0012#V`\u01b8\u0016\u0006%T\u0004\u001d&\f%\t\u0006%,S2\u000e\u0002_iZ0\u0016`";
        objectArray[200] = ";i\u001d\u0002lT8*B\u0007\u0014^;$#\f{\u00006l\u0013\u0006{]4TO\u000f/_jdE\u000fr]R8L[p\u0003b2L\u0006r;";
        objectArray[201] = ":z\u0005Qg4-q\rl\u0424K5\u007fE]gv+xS\u0013\u0000\"0)Y\u0017{v0(Pli.duO\u0017=.e|4Vq+:r\t\u0005mw/\u0018P\u0014~:lt\u0005\u00019'U";
        objectArray[202] = "eM\u001f\u0006@h&\u0015A\u001a~6c\u001b\u000b\u000b\u00020ev\u001cYFie\f\t\u0004\u0006)\u001f";
        objectArray[203] = "A\u0002\u0013+F.\u0011\nH6NO\u0003_Q\u000eL)\u0014_W5G 8SK(!v\u0012K\u0010h\u001c\"\u0014@\u0013&!u\u0001\\F9G(\u0017\u0002JT\u001bv\u0000SO.^\u007f\u0002K-";
        objectArray[204] = "d3^D&78e]\u0006(\r\u0003\u0013f!\u0019Z\u0013\u0000k7\bL\u001a\u001ck8\u0011@\u0001\u0000c7\u000fZ\u001a\u001c\"F-c67D\u001b;=:";
        objectArray[205] = "Eu`\"v4R~h\u001f\u00e5K\u0010f1p{vCzme\u0011";
        objectArray[206] = "w\u001b%#%Sg\f~c\u0018Pq\t\u001afaWv\b|;w\tze -xVwXs1$C\u001d";
        objectArray[207] = "v%f\u0003lAt2o\b\u001d\u0444Hu'\u0011rTu&;Mg>";
        objectArray[208] = "4*\t\u0016y\u000bgaG\u0016F\u01bb^w\u0018\u0017\"\rn}\u0018J 5";
        objectArray[209] = "['#;\r8\u0006j.)SZ\r{/\u000473\u0007'>/Lg\u0007&7T";
        objectArray[210] = "K\u0018 \u0019X\u0012O\u001d9\u000f1KB\u000f7\u0016vD$\u000f5]U\u0012\u0014\u00055\u0000W*H\fa\u0002\t\u001aB\f<\u00001";
        objectArray[211] = "71\\/0Kfv\u0007sN\u044f\u000b%\t/#\bpq\t.*s";
        objectArray[212] = "xzC\fq\u0019w?\u0007^\u001d\u0010d9g\u000b|\u0004r\"F;a\u0016b&<Y%Ag;E]`\u001fk{<";
        objectArray[213] = "`\u001cz`{s0\u0014!}s\u0012\"A8Q{t%,\u007f~bn8\u001dxs!+Y\u0016}g}p#Stee\u0012";
        objectArray[214] = ";\u0004n}dE<\t-8\u0005\u001fi\u0003\\`~\fd\fa\u0001i\u001b;\u0001(1c\u001bf\u0003\u0010;t\u0014o\u000f-hhHze";
        objectArray[215] = "?YqG\u0017^!^g\tp\u03ba_WeG\u001d\u0018$\u0003eF\u0014c";
        objectArray[216] = "6g  ^s!l(\u001dUv0zNgPt!h}AT|%\u0005pgU1\"ncr\tgYdw-Fs'8)\u007f\u0006\f0` pBwd`!y9e<4|fB1<5u\u001dUcba)-_c?c\u0011'Hl6o,tT0#\u0005xx\ba\"~,x\thYlt,Tw\"8t-]\f0` pBwd`!y9";
        objectArray[217] = "/\u000eV\u0016{\u0014~I\rJ\u0005\u0134\u0013\u001a\u0003\u0016hWhN\u0003\u0017a,";
        objectArray[218] = "w\u001a{w3xo\u000f,.Md|\u001ews!V-^,+|\u0001}\r,pu1w\rqrMm~Ys,}g~\u0004q\u0014!n*\u0006/$+nw\u0004\u0017x\":uZ'r\"gwb--5`s\u0018h$7x\u0011";
        objectArray[219] = "\u0011%\u007f^l\"A-$CdCSx=jl'OoA\u0018;\"Y*q\\3-T{A\u001b2;Iw;^;9Q\u0015";
        objectArray[220] = "q\u0006\u001d\u001cBP2\u0002\u0005O(\bc\u0001\u001b\u0018D:2@AC(W7\u0005\u001a\u001dR\u0012>\u0007\u0002\u007f";
        objectArray[221] = "$\u001dYE'\u0002&\nPNV\u0460\u001a\u001e\f\u0006;\u0006aJ\f\u00072}";
        objectArray[222] = "$esFdlx3p\u0004jV^A^)_\u0010AMF:W\u001fFMI1\u0016owu2B+;q~1\f";
        objectArray[223] = "J[5KA\u0011I\u0018jN9\u001bB\u0000\u000b@\\ON\u001dp\u0014\\NGfbL\b\u0013X\u001d6L\t\u001a#\u000fn\u0018T\u0005X[n\u0019]~";
        objectArray[224] = "\u001bw\u001c\u001bEVXm\t\u001e\u000e=Mp\u0012=ZLZ}+\u001fBGCv\u0015rRR\u0019yVBXRD{nKUXRy\nO\u000eS\u001d!n";
        objectArray[225] = "\fEG\u001aVr\u0003\u000f]\u001bh\"\u0004\u0016M\u001e\u0014KV\u0013\u0018\u0018\u00079\r\u000f\u001a\t\u000eKU\f@\t\u0002v\u0006\u0010\u001c\u001ch";
        objectArray[226] = "W\u0015\u0011\u001dt._\u0004F\u001c\u0019l\u0003\u001bJ_t\u0016T\u0007CJtp\t\u0011\u001dF\u0019,\u0017\u0010FL\u007fq\u0001NJ!";
        objectArray[227] = "\\B\tdvQ\u001c\u0006\r#=o\u0000\u0016M?!\u00032D\fewSe\tK<x\f]\u000bI2vo\\BSnxV\u0001\u001d\u000b.>o";
        objectArray[228] = "27\u0018?52%<\u0010\u0002\u01a6M40\u0018o)6`0\u0019f";
        objectArray[229] = "I\u00003.$\fY\u0017hn\u0019\u001dB\faQu\t\u0018\u001a4a\u007f\tE\u0018\f";
        objectArray[230] = "qo\u0014UJ(*e\u0016I)\u0519Lg\u001d\u000fM.|m\u001dRO\u0016";
        objectArray[231] = "OI\u001bb,XGXLcA\u000b\u0012ON$AZOZF<;\u001fFX^^";
        objectArray[232] = "C\u0003x^\u0019uM\u0015hSplM\u0016sE\u001c^\u001a[/\u0018@\t\u001a\u001bsM\u001a4I\u0007/Xp";
        objectArray[233] = "x\u0001$N\f}h\u0016\u007f\u000e1vn\u0012aXMph\u007fv\n\t)h\u0005cWIi\u0012";
        objectArray[234] = "L\u0001l8\u0016\u001b\\\u00167x+\u0018J\u0013\u001a#Oq\u001fC\"?N\u0017XB2~\u0011q\u001c\u000e3(ALO\u0012o=+";
        objectArray[235] = "<\u000fnxM=+\u0004fE\u044bBi\u001c?*@\u007f:\u0000c?";
        objectArray[236] = "Gi\u001db!xE~\u0014iP\u0509y|F\u007f+?\u001f8@u`\u0007";
        objectArray[237] = "Q\u001fm{^\u0011\u001e\u0011pz5\u04b6aP6oJ\u0000YQo~\u000e";
        objectArray[238] = "7C\u0002a\u001d\u0006 H\n\\\u048ay4N\b8BI>NU:";
        objectArray[239] = "\\%K^l\u0017\u001f!S\r\u0006ON\"MZj}\u001fc\u0017\u0000\u0006\u0015N WEh\u0017]1O=";
        objectArray[240] = ";Mzg7@?\u0016q(o$mKc^?Zk@tz\u0003$mJp(?Fo\u001e&mS";
        objectArray[241] = "k&\u000b%I\u001a|-\u0003\u0018\u0465e\u007f;@wWZ; Et";
        objectArray[242] = "\u0010x\u0018!&/\u0007s\u0010\u001c\u019bP\u001c\"N`\u007fi\u0013hTaAjFbH~;/O`P\u001c";
        objectArray[243] = "g\u001c\u0019G\u00042:Q\u0014UZP1@\u0015y>9;\u001c\u0004SEm;\u001d\r(";
        objectArray[244] = "'\f`91WtG.9\u000e\u04eaM\u0001c3?\u0017uP$hci";
        objectArray[245] = "~NB7*FiEJ\n\u03ff9}CHnu\twC\u0015lMU~\u0017\u00172}_~J\u0015\n";
        objectArray[246] = "W\u0015\u001do\u0002k\u001cR\u001c|\u0013\u0000\u0005K\u0018v$g\u0013M\r\f\u0003oUOI<\to\bMq`\u0000;\n\u0013Aj\u0000f\b+";
        objectArray[247] = "`\u001a\byO2w\u0011\u0000D\u015cM6\u0013\u0005xEu>\u0002Ry";
        objectArray[248] = "\u0007=\fK\u0011\u000e\u0017*W\u000b,\u000f\n;BsBdT\u007fBLI\u0002\u0013~R\r\u0016d\u0007=\fK\u0011\u000e\u0017*W\u000b,";
        objectArray[249] = "jI\u0002\u0000*E}B\n=\u04df:bZH\u0004\"^nZA@MVj\u0010W\u0005}\\jMU=";
        objectArray[250] = "5i\u000b\u007f]Ei7Y?\"^9s[gNln>\u0007;\u001a;;tA\u007fK\u0003?qXi\"Z2?D\u007f\\\u0006lm\u0004\u0000";
        objectArray[251] = "\u000f\u000fQ\u0003fZ\u0007\u001e\u0006\u0002\u000b\r[\u0018m\u0005r\f]\t\u000bXdRQdWFe\t[\u0002\nP;\u00056";
        objectArray[252] = "($e`s>,a;l3Gtq'nj+F#c>3|\u0011x#p|~}-67aG";
        objectArray[253] = "=hnA\\a>+1D$k=%PJA?9.+\u001eA>0U9F\u0015c/.mF\u0014jT<5\u0012Iu/h5\u0013@\u000e";
        objectArray[254] = "~*`\u0000H\u001a.\";\u001d@{+`7\u0000`\u001f6b>!B\u0010;}$\u007f\u0016\u00115s%\u0014U\u000b vn\u007f@\u0017(%2\u001dBC~`^\u0010C\u0014xv<\u0012\u0017B=\u001adFW\u001a%`!OU\u0002G";
        objectArray[255] = "HAH;*/XV\u0013{\u0017$Yr\u0012<k4\"\u0005\u0006$x/\u001fV\u001axmE";
        objectArray[256] = "I\tm&j*^\u0002e\u001b\u048fUI\u0010&ddmM\u0015?r\ro\u001f\u0013=yw*\u0016\u0011%\u001b";
        objectArray[257] = "A\u0006Z\fiMV\rR1\u04572B\u000bPU6\u0002H\u000b\rW";
        objectArray[258] = "oI!`QExB)]\u027f:=Ov<U\u0004fEt 6\u0004j\u001bb,I\u0006}\u0012i]\tW~Qh3\u000bDoI\u0010gGZoA-4[\u0006z+";
        objectArray[259] = "+f5Nt')q<E\u0005\u04c9\u0015e`\rh#n1`\faX";
        objectArray[260] = "*\fZk#\u0004=\u0007RV\u0452{)\u0001P2|K#\u0001\r0";
        objectArray[261] = "UvA\u0012wzB}I/\u03cb\u0005\u0001u\u000eSq4\u0006xM\u0016";
        objectArray[262] = "o\u0001'5}5g\u0010p4\u0010u+\u0016\u001b3ic=\u0007}n\u007f=1j!p~f;\f|f jVPbg{`0\rt9w\r";
        objectArray[263] = "I1{;i\u001bJr$>\u0011\bGV,5p\u001dFwE0tEMw>dtDD\f,< \u0019[wx<!\u0010 ";
        objectArray[264] = "'\u0013\u001e&aJdK@:_\u001c1Dpx&\u001b6E\u0016%0E:(J3?\u001a7\u0015\u0019/c\u000f]";
        objectArray[265] = "CXc )WAOj+Xh}^<i<\u0010MT<4>(";
        objectArray[266] = "q\u0017bnG2f\u001cjS\u012fMr\u001ah7\u0018}x\u001a55";
        objectArray[267] = "^4x\u000e\u000b;I?p3\u03beD\b=u\u000f\u0001|\u0000,\"\u000e";
        objectArray[268] = "\u0011\"b@BVR8wE\t=G%lqXME,ZND[D3\u0010\u0010U^Mt![H\u0006\u0016.\u0010FUR\u0017$rD\u0001\u0004RH\u007fEV\u0002D*}\u0011\u0000G(q}I@\f\u0014qh\u0010\u0001O(";
        objectArray[269] = "\u0010;e4\u0016#Lk2h\u0010^L9$1\u00112~ngmFd);#+\t7\u0011?&2\u001f^F87n\u001a<Dla+v";
        objectArray[270] = ":qpR\u0001Ha2zJ\u001d%l!jo\u0013@{({N1Lh,{4C\u001c;w&\n\u0003X?0m4";
        Object[] objectArray2 = objectArray;
        objectArray[271] = "\n\u007fT2VQ\u001dt\\\u000f\u0419.\tr^k\t\u001e\u0003r\u0003i1B\n&\u00017\u0001H\n{\u0003\u000f\rSU,\u001b7\\\u0014\u000epe";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = FontRendererImpl.e(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                FontRendererImpl.k[n] = clazz = Class.forName(FontRendererImpl.l[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = FontRendererImpl.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = FontRendererImpl.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = FontRendererImpl.e(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = FontRendererImpl.l[n];
            int n2 = string.indexOf(8);
            Class clazz = FontRendererImpl.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = FontRendererImpl.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = FontRendererImpl.c(clazz3, string2, clazz2)) != null) {
                    FontRendererImpl.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = FontRendererImpl.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        FontRendererImpl.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = FontRendererImpl.f(277671241078584L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = FontRendererImpl.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = FontRendererImpl.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = FontRendererImpl.e(l, l2);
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
                String string2 = FontRendererImpl.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = FontRendererImpl.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = FontRendererImpl.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = FontRendererImpl.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        FontRendererImpl.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = FontRendererImpl.f(277671241078584L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = FontRendererImpl.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        FontRendererImpl.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = FontRendererImpl.f(277671241078584L, 0L);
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

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fc' || c == 'v' || c == 'T' || c == '\u00da') {
                field = FontRendererImpl.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fc' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'v' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'T' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = FontRendererImpl.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'R' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = FontRendererImpl.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/FontRendererImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(FontRendererImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(FontRendererImpl.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(FontRendererImpl.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T d(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

