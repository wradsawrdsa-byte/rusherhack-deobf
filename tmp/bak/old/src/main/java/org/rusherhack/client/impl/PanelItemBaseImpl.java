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
import net.minecraft.class_151;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.panel.IPanelItem;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.client.impl.PanelBaseImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$168;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.local.LocalAccess;

public abstract class PanelItemBaseImpl
extends PanelItemBase<PanelItemBaseImpl> {
    private final Animation field439;
    public static final Color field598;
    public static final int B;
    private double field72;
    private double string62;
    private boolean field613;
    public static final Color field66;
    private static int field629;
    private static final long e;
    private static final String k;
    private static final long[] n;
    private static final Integer[] o;
    private static final Map p;
    private static final long s;
    private static final Object[] H;
    private static final String[] I;

    @Override
    public void render(RenderContext object, double d, double d2) {
        block13: {
            Object object2;
            long l;
            block14: {
                CallSite callSite;
                CallSite callSite2;
                block12: {
                    l = e ^ 0x50767BFCCD5BL;
                    callSite2 = PanelItemBaseImpl.f("\u00f5", (long)-6242296037403243971L, (long)l);
                    PanelItemBaseImpl c_007646 = object3;
                    Object object3 = object;
                    object = c_007646;
                    try {
                        try {
                            try {
                                callSite = PanelItemBaseImpl.f("U", (Object)object, (long)-6243472575414620849L, (long)l);
                                if (callSite2 == null) break block12;
                                if (callSite == false) break block13;
                            }
                            catch (class_151 class_1512) {
                                throw PanelItemBaseImpl.f("\u00f5", (Object)class_1512, (long)-6249075967839489089L, (long)l);
                            }
                            Object object4 = object;
                            object2 = object4;
                            PanelItemBaseImpl.f("U", (Object)object4, (Object)PanelItemBaseImpl.f("U", (Object)PanelItemBaseImpl.f("U", (Object)object4, (long)-6249126104759001794L, (long)l), (long)-6242937181764221367L, (long)l), (long)-6243648410710453544L, (long)l);
                            if (callSite2 == null) break block14;
                        }
                        catch (class_151 class_1513) {
                            throw PanelItemBaseImpl.f("\u00f5", (Object)class_1513, (long)-6249075967839489089L, (long)l);
                        }
                        callSite = PanelItemBaseImpl.f("\u00d1", (Object)object2, (long)-6249397228920542933L, (long)l);
                    }
                    catch (class_151 class_1514) {
                        throw PanelItemBaseImpl.f("\u00f5", (Object)class_1514, (long)-6249075967839489089L, (long)l);
                    }
                }
                try {
                    block15: {
                        try {
                            try {
                                if (callSite != false) break block15;
                                object2 = object;
                                if (callSite2 == null) break block14;
                            }
                            catch (class_151 class_1515) {
                                throw PanelItemBaseImpl.f("\u00f5", (Object)class_1515, (long)-6249075967839489089L, (long)l);
                            }
                            if (PanelItemBaseImpl.f("U", (Object)PanelItemBaseImpl.f("\u00d1", (Object)object2, (long)-6250150278643965535L, (long)l), (long)-6244131714485435195L, (long)l) == false) break block13;
                        }
                        catch (class_151 class_1516) {
                            throw PanelItemBaseImpl.f("\u00f5", (Object)class_1516, (long)-6249075967839489089L, (long)l);
                        }
                    }
                    object2 = object;
                }
                catch (class_151 class_1517) {
                    throw PanelItemBaseImpl.f("\u00f5", (Object)class_1517, (long)-6249075967839489089L, (long)l);
                }
            }
            PanelItemBaseImpl.f("U", (Object)object2, (Object)object3, (double)d, (double)d2, (long)-6242184724581046060L, (long)l);
        }
    }

    @Override
    public double getHeight(boolean bl) {
        double d;
        block26: {
            Iterator<PanelItemBaseImpl> iterator;
            PanelItemBaseImpl c_007646;
            String[] stringArray;
            PanelItemBaseImpl c_0076462;
            block29: {
                boolean bl2;
                block27: {
                    block25: {
                        long l = e ^ 0x391500551F58L;
                        boolean bl3 = bl;
                        c_0076462 = this;
                        d = 0.0;
                        stringArray = PanelBaseImpl.invoke55();
                        try {
                            try {
                                bl2 = bl3;
                                if (stringArray == null) break block25;
                                if (bl2) {
                                }
                                break block26;
                            }
                            catch (class_151 class_1512) {
                                throw PanelItemBaseImpl.g(class_1512);
                            }
                            bl2 = c_0076462.field613;
                        }
                        catch (class_151 class_1513) {
                            throw PanelItemBaseImpl.g(class_1513);
                        }
                    }
                    try {
                        try {
                            block28: {
                                try {
                                    try {
                                        try {
                                            if (stringArray == null) break block27;
                                            if (!bl2) {
                                            }
                                            break block28;
                                        }
                                        catch (class_151 class_1514) {
                                            throw PanelItemBaseImpl.g(class_1514);
                                        }
                                        bl2 = c_0076462.field439.isPlaying();
                                        if (stringArray == null) break block27;
                                    }
                                    catch (class_151 class_1515) {
                                        throw PanelItemBaseImpl.g(class_1515);
                                    }
                                    if (!bl2) break block26;
                                }
                                catch (class_151 class_1516) {
                                    throw PanelItemBaseImpl.g(class_1516);
                                }
                            }
                            c_007646 = c_0076462;
                            if (stringArray != null) {
                            }
                            break block29;
                        }
                        catch (class_151 class_1517) {
                            throw PanelItemBaseImpl.g(class_1517);
                        }
                        bl2 = c_007646.method18();
                    }
                    catch (class_151 class_1518) {
                        throw PanelItemBaseImpl.g(class_1518);
                    }
                }
                if (!bl2) break block26;
                d += 1.0;
                c_007646 = c_0076462;
            }
            Iterator<PanelItemBaseImpl> iterator2 = iterator = c_007646.c().iterator();
            while (true) {
                if (!iterator2.hasNext()) break;
                IPanelItem iPanelItem = iterator.next();
                d += iPanelItem.getHeight((2 ^ 3) != 0) + 1.0;
                try {
                    if (stringArray != null) {
                        iterator2 = iterator;
                        continue;
                    }
                    break block26;
                }
                catch (class_151 class_1519) {
                    throw PanelItemBaseImpl.g(class_1519);
                }
            }
            if (c_0076462.field439.isPlaying()) {
                d *= c_0076462.field439.get();
            }
        }
        return 12.0 + d;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public double invoke11() {
        long l = e ^ 0x35244AD805CFL;
        return this.string62;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void field516(RenderContext renderContext, double d, double d2) {
        block12: {
            long l = e ^ 0x61752FE0F6CCL;
            PanelItemBaseImpl c_007646 = this;
            CallSite callSite = PanelItemBaseImpl.f("U", (Object)renderContext, (long)-7869569155370617257L, (long)l);
            CallSite callSite2 = PanelItemBaseImpl.f("\u00f5", (long)-7869519382452604502L, (long)l);
            PanelItemBaseImpl c_0076462 = c_007646;
            CallSite callSite3 = PanelItemBaseImpl.f("U", (Object)PanelItemBaseImpl.f("U", (Object)c_0076462, (long)-7867342243577452887L, (long)l), (long)-7866538771620601128L, (long)l);
            float f = 13.0f;
            reference var12_9 = PanelItemBaseImpl.f("\u00d1", (Object)c_0076462, (long)-7869822113015012622L, (long)l) + 2.0;
            reference var14_10 = PanelItemBaseImpl.f("\u00d1", (Object)c_0076462, (long)-7865803460600587005L, (long)l) + (double)f;
            reference var16_11 = PanelItemBaseImpl.f("U", (Object)c_0076462, (3 & 5) != 0, (long)-7867635756327747813L, (long)l) - (double)f + 1.0;
            CallSite callSite4 = callSite3;
            PanelItemBaseImpl.f("U", (Object)callSite4, (double)0.0, (double)(f - 1.0f), (double)PanelItemBaseImpl.f("U", (Object)c_007646, (long)-7866729352638657713L, (long)l), (double)var16_11, (long)-7867399491235028806L, (long)l);
            PanelItemBaseImpl.f("U", (Object)callSite4, (double)0.0, (double)(f - 1.0f), (double)PanelItemBaseImpl.f("U", (Object)c_007646, (long)-7866729352638657713L, (long)l), (double)var16_11, (int)855638016, (long)-7869699203888291775L, (long)l);
            PanelItemBaseImpl.f("U", (Object)callSite, (long)-7866424499533110835L, (long)l);
            PanelItemBaseImpl.f("U", (Object)callSite, (float)2.0f, (float)f, (long)-7868929999763679980L, (long)l);
            CallSite callSite5 = PanelItemBaseImpl.f("U", (Object)PanelItemBaseImpl.f("U", (Object)c_007646, (long)-7868292371098284310L, (long)l), (long)-7868043227467140102L, (long)l);
            CallSite callSite6 = callSite2;
            CallSite callSite7 = callSite5;
            while (PanelItemBaseImpl.f("U", (Object)callSite7, (long)-7867733902551653834L, (long)l) != false) {
                block17: {
                    reference v4;
                    PanelItemBaseImpl c_0076463;
                    block15: {
                        int n;
                        block16: {
                            block13: {
                                reference tmp1;
                                block14: {
                                    c_0076463 = (PanelItemBaseImpl)((Object)PanelItemBaseImpl.f("U", (Object)callSite5, (long)-7865886600852206645L, (long)l));
                                    n = 2 & 5;
                                    try {
                                        try {
                                            if (callSite6 == null) break block12;
                                            reference v4 = var14_10 + PanelItemBaseImpl.f("U", (Object)c_0076463, (3 & 5) != 0, (long)-7867635756327747813L, (long)l) - (PanelItemBaseImpl.f("U", (Object)PanelItemBaseImpl.f("U", (Object)c_007646, (long)-7867342243577452887L, (long)l), (long)-7866916058312341477L, (long)l) + (double)f);
                                            v4 = v4 == 0 ? 0 : (v4 < 0 ? -1 : 1);
                                            if (callSite6 == null) break block13;
                                        }
                                        catch (class_151 class_1512) {
                                            throw PanelItemBaseImpl.f("\u00f5", (Object)class_1512, (long)-7867256902959036376L, (long)l);
                                        }
                                        if (v4 >= 0) break block14;
                                    }
                                    catch (class_151 class_1513) {
                                        throw PanelItemBaseImpl.f("\u00f5", (Object)class_1513, (long)-7867256902959036376L, (long)l);
                                    }
                                    n = 4 ^ 5;
                                }
                                v4 = (tmp1 = var14_10 - (PanelItemBaseImpl.f("U", (Object)PanelItemBaseImpl.f("U", (Object)c_007646, (long)-7867342243577452887L, (long)l), (long)-7866916058312341477L, (long)l) + PanelItemBaseImpl.f("U", (Object)PanelItemBaseImpl.f("U", (Object)c_007646, (long)-7867342243577452887L, (long)l), (long)-7867496825055987965L, (long)l) + (double)f)) == 0 ? 0 : (tmp1 > 0 ? 1 : -1);
                            }
                            try {
                                if (callSite6 == null) break block15;
                                if (v4 <= 0) break block16;
                            }
                            catch (class_151 class_1514) {
                                throw PanelItemBaseImpl.f("\u00f5", (Object)class_1514, (long)-7867256902959036376L, (long)l);
                            }
                            n = 5 >> 2;
                        }
                        try {
                            PanelItemBaseImpl.f("U", (Object)c_0076463, (double)var12_9, (double)var14_10, (long)-7864351785842767677L, (long)l);
                            if (callSite6 == null) break block17;
                            v4 = (reference)n;
                        }
                        catch (class_151 class_1515) {
                            throw PanelItemBaseImpl.f("\u00f5", (Object)class_1515, (long)-7867256902959036376L, (long)l);
                        }
                    }
                    try {
                        if (v4 == false) {
                            PanelItemBaseImpl.f("U", (Object)c_0076463, (Object)renderContext, (double)d, (double)d2, (long)-7865564986283375293L, (long)l);
                        }
                    }
                    catch (class_151 class_1516) {
                        throw PanelItemBaseImpl.f("\u00f5", (Object)class_1516, (long)-7867256902959036376L, (long)l);
                    }
                    PanelItemBaseImpl.f("U", (Object)callSite, (float)0.0f, (float)((float)(PanelItemBaseImpl.f("U", (Object)c_0076463, (boolean)(3 >> 1), (long)-7867635756327747813L, (long)l) + 1.0)), (long)-7868929999763679980L, (long)l);
                    var14_10 += PanelItemBaseImpl.f("U", (Object)c_0076463, (2 ^ 3) != 0, (long)-7867635756327747813L, (long)l) + 1.0;
                }
                callSite7 = callSite5;
            }
            PanelItemBaseImpl.f("U", (Object)callSite, (long)-7866196291911268284L, (long)l);
            PanelItemBaseImpl.f("U", (Object)callSite3, (long)-7865701443539691782L, (long)l);
        }
    }

    public List<PanelItemBaseImpl> c() {
        long l = e ^ 0x58CDC2E2543L;
        PanelItemBaseImpl c_0076462 = arrayList;
        ArrayList arrayList = new ArrayList(c_0076462.getSubItemList());
        arrayList.removeIf(c_007646 -> {
            boolean bl;
            block5: {
                block6: {
                    long l = e ^ 0x2E459520115DL;
                    String[] stringArray = PanelBaseImpl.invoke55();
                    try {
                        try {
                            bl = c_007646.isVisible();
                            if (stringArray == null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw PanelItemBaseImpl.g(class_1512);
                        }
                        return (3 & 5) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw PanelItemBaseImpl.g(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        });
        return arrayList;
    }

    @Override
    public double getWidth() {
        PanelItemBaseImpl c_007646;
        block10: {
            PanelItemBaseImpl c_0076462;
            block11: {
                PanelItemBaseImpl c_0076463;
                block12: {
                    block13: {
                        long l = e ^ 0x65C19B7B80FCL;
                        String[] stringArray = PanelBaseImpl.invoke55();
                        c_0076462 = this;
                        c_007646 = this = (PanelItemBaseImpl)c_0076462.getParent();
                        try {
                            try {
                                try {
                                    try {
                                        if (stringArray == null) break block10;
                                        if (c_007646 == null) break block11;
                                    }
                                    catch (class_151 class_1512) {
                                        throw PanelItemBaseImpl.g(class_1512);
                                    }
                                    c_0076463 = this;
                                    if (stringArray != null) {
                                    }
                                    break block12;
                                }
                                catch (class_151 class_1513) {
                                    throw PanelItemBaseImpl.g(class_1513);
                                }
                                if (c_0076463.getParent() != null) {
                                }
                                break block13;
                            }
                            catch (class_151 class_1514) {
                                throw PanelItemBaseImpl.g(class_1514);
                            }
                            return this.getWidth() - 2.0;
                        }
                        catch (class_151 class_1515) {
                            throw PanelItemBaseImpl.g(class_1515);
                        }
                    }
                    c_0076463 = this;
                }
                return c_0076463.getWidth() - 3.0;
            }
            c_007646 = c_0076462;
        }
        return c_007646.getPanel().getWidth() - 4.0;
    }

    @Override
    public void mouseReleased(double d, double d2, int n) {
        block6: {
            long l = e ^ 0x616F77E8551DL;
            String[] stringArray = PanelBaseImpl.invoke55();
            PanelItemBaseImpl c_007646 = this;
            Object object = this = c_007646.c().iterator();
            try {
                while (true) {
                    try {
                        if (!object.hasNext()) break;
                        ((PanelItemBaseImpl)this.next()).mouseReleased(d, d2, n);
                        if (stringArray == null) break block6;
                    }
                    catch (class_151 class_1512) {
                        throw PanelItemBaseImpl.g(class_1512);
                    }
                    object = this;
                }
            }
            catch (class_151 class_1513) {
                throw PanelItemBaseImpl.g(class_1513);
            }
            super.mouseReleased(d, d2, n);
        }
    }

    public boolean field97() {
        double d;
        block11: {
            block12: {
                double d2;
                block9: {
                    long l = e ^ 0xF26D4F3E4EEL;
                    String[] stringArray = PanelBaseImpl.invoke55();
                    try {
                        block10: {
                            try {
                                try {
                                    try {
                                        double d3 = this.invoke11() + this.getHeight((3 & 5) != 0) - this.getPanel().getY();
                                        d2 = d3 == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1);
                                        if (stringArray == null) break block9;
                                        if (d2 >= 0) {
                                        }
                                        break block10;
                                    }
                                    catch (class_151 class_1512) {
                                        throw PanelItemBaseImpl.g(class_1512);
                                    }
                                    double d4 = this.invoke11() - (this.getPanel().getY() + this.getPanel().getHeight());
                                    d = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                                    if (stringArray == null) break block11;
                                }
                                catch (class_151 class_1513) {
                                    throw PanelItemBaseImpl.g(class_1513);
                                }
                                if (d <= 0) break block12;
                            }
                            catch (class_151 class_1514) {
                                throw PanelItemBaseImpl.g(class_1514);
                            }
                        }
                        d2 = 1.0;
                    }
                    catch (class_151 class_1515) {
                        throw PanelItemBaseImpl.g(class_1515);
                    }
                }
                return (boolean)d2;
            }
            d = 0.0;
        }
        return (boolean)d;
    }

    public void field127(boolean bl) {
        boolean bl2;
        Animation animation;
        block10: {
            block11: {
                PanelItemBaseImpl c_007646;
                boolean bl3;
                String[] stringArray;
                block8: {
                    PanelItemBaseImpl c_0076462;
                    block9: {
                        long l = e ^ 0x5CDDDC7BF597L;
                        stringArray = PanelBaseImpl.invoke55();
                        bl3 = bl;
                        c_0076462 = this;
                        try {
                            try {
                                c_007646 = c_0076462;
                                if (stringArray == null) break block8;
                                if (c_007646.field613 != bl3) break block9;
                            }
                            catch (class_151 class_1512) {
                                throw PanelItemBaseImpl.g(class_1512);
                            }
                            return;
                        }
                        catch (class_151 class_1513) {
                            throw PanelItemBaseImpl.g(class_1513);
                        }
                    }
                    c_007646 = c_0076462;
                    c_0076462.field613 = bl3;
                }
                try {
                    try {
                        animation = c_007646.field439;
                        bl2 = bl3;
                        if (stringArray == null) break block10;
                        if (bl2) break block11;
                    }
                    catch (class_151 class_1514) {
                        throw PanelItemBaseImpl.g(class_1514);
                    }
                    bl2 = 5 >> 2;
                    break block10;
                }
                catch (class_151 class_1515) {
                    throw PanelItemBaseImpl.g(class_1515);
                }
            }
            bl2 = false;
        }
        animation.setDirection(bl2).play();
    }

    public boolean field339(double d, double d2) {
        long l = e ^ 0x2B659D0C5C62L;
        return this.isHovered(d, d2, (3 & 4) != 0);
    }

    public boolean method18() {
        boolean bl;
        block5: {
            block6: {
                long l = e ^ 0x68FC0F20D5FAL;
                String[] stringArray = PanelBaseImpl.invoke55();
                try {
                    try {
                        bl = this.c().isEmpty();
                        if (stringArray == null) break block5;
                        if (!bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw PanelItemBaseImpl.g(class_1512);
                    }
                    return (2 ^ 3) != 0;
                }
                catch (class_151 class_1513) {
                    throw PanelItemBaseImpl.g(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

    public boolean field142() {
        long l = e ^ 0x50DCF9A55221L;
        return this.field613;
    }

    public void field637(double d, double d2) {
        long l = e ^ 0xD823B6B99C6L;
        PanelItemBaseImpl c_007646 = this;
        c_007646.field72 = d;
        c_007646.string62 = d2;
    }

    public PanelItemBaseImpl(PanelBase<?> panelBase, PanelItemBaseImpl c_007646) {
        super(panelBase, c_0076463);
        long l = e ^ 0x5182A669650DL;
        PanelItemBaseImpl c_0076462 = c_0076463;
        PanelItemBaseImpl c_0076463 = c_007646;
        c_007646 = c_0076462;
        PanelItemBaseImpl c_0076464 = c_007646;
        c_007646.field439 = new Animation(Easing.BEZIER_CURVE, s);
        c_007646.field613 = 3 ^ 3;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        boolean bl;
        int n2;
        PanelItemBaseImpl c_007646;
        String[] stringArray;
        block26: {
            block27: {
                boolean bl2;
                PanelItemBaseImpl c_0076462;
                block28: {
                    block29: {
                        block24: {
                            long l = e ^ 0x6912CD6EBD69L;
                            stringArray = PanelBaseImpl.invoke55();
                            c_007646 = iterator;
                            try {
                                block25: {
                                    try {
                                        try {
                                            try {
                                                n2 = n;
                                                if (stringArray == null) break block24;
                                                if (n2 == (2 ^ 3)) break block25;
                                            }
                                            catch (class_151 class_1512) {
                                                throw PanelItemBaseImpl.g(class_1512);
                                            }
                                            n2 = n;
                                            if (stringArray == null) break block26;
                                        }
                                        catch (class_151 class_1513) {
                                            throw PanelItemBaseImpl.g(class_1513);
                                        }
                                        if (n2 != 2) break block27;
                                    }
                                    catch (class_151 class_1514) {
                                        throw PanelItemBaseImpl.g(class_1514);
                                    }
                                }
                                n2 = c_007646.method18();
                            }
                            catch (class_151 class_1515) {
                                throw PanelItemBaseImpl.g(class_1515);
                            }
                        }
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                if (stringArray == null) break block26;
                                                if (n2 == 0) break block27;
                                            }
                                            catch (class_151 class_1516) {
                                                throw PanelItemBaseImpl.g(class_1516);
                                            }
                                            n2 = c_007646.field339(d, d2) ? 1 : 0;
                                            if (stringArray == null) break block26;
                                        }
                                        catch (class_151 class_1517) {
                                            throw PanelItemBaseImpl.g(class_1517);
                                        }
                                        if (n2 == 0) break block27;
                                    }
                                    catch (class_151 class_1518) {
                                        throw PanelItemBaseImpl.g(class_1518);
                                    }
                                    PanelItemBaseImpl c_0076462 = c_007646;
                                    c_0076462 = c_0076462;
                                    bl2 = c_0076463.field613;
                                    if (stringArray == null) break block28;
                                }
                                catch (class_151 class_1519) {
                                    throw PanelItemBaseImpl.g(class_1519);
                                }
                                if (bl2) break block29;
                            }
                            catch (class_151 class_15110) {
                                throw PanelItemBaseImpl.g(class_15110);
                            }
                            bl2 = 3 >> 1;
                            break block28;
                        }
                        catch (class_151 class_15111) {
                            throw PanelItemBaseImpl.g(class_15111);
                        }
                    }
                    bl2 = false;
                }
                c_0076462.field127(bl2);
                return (4 ^ 5) != 0;
            }
            n2 = c_007646.field613;
        }
        try {
            if (stringArray == null) return n2 != 0;
            if (n2 == 0) return 0 != 0;
        }
        catch (class_151 class_15112) {
            throw PanelItemBaseImpl.g(class_15112);
        }
        Iterator<PanelItemBaseImpl> iterator = c_007646.c().iterator();
        block22: while (true) {
            if (!iterator.hasNext()) return 0 != 0;
            bl = ((PanelItemBaseImpl)iterator.next()).mouseClicked(d, d2, n);
            do {
                if (!bl) continue block22;
                bl = 3 & 5;
            } while (stringArray == null);
            break;
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public PanelItemBaseImpl field218(double d, double d2) {
        PanelItemBaseImpl c_007646;
        PanelItemBaseImpl c_0076462;
        String[] stringArray;
        block10: {
            long l = e ^ 0x3DCE147B1C74L;
            stringArray = PanelBaseImpl.invoke55();
            c_0076462 = iterator;
            try {
                try {
                    c_007646 = c_0076462;
                    if (stringArray == null) break block10;
                    if (!c_007646.isHovered(d, d2, 5 >> 2)) return null;
                }
                catch (class_151 class_1512) {
                    throw PanelItemBaseImpl.g(class_1512);
                }
                c_007646 = c_0076462;
            }
            catch (class_151 class_1513) {
                throw PanelItemBaseImpl.g(class_1513);
            }
        }
        Iterator<PanelItemBaseImpl> iterator = c_007646.c().iterator();
        while (iterator.hasNext()) {
            PanelItemBaseImpl c_0076463 = ((PanelItemBaseImpl)iterator.next()).field218(d, d2);
            while (c_0076463 != null) {
                PanelItemBaseImpl c_0076464;
                c_0076463 = c_0076464;
                if (stringArray == null) continue;
                return c_0076463;
            }
        }
        try {
            PanelItemBaseImpl c_0076465;
            try {
                c_0076465 = c_0076462;
                if (stringArray == null) return c_0076465;
                if (!c_0076465.field339(d, d2)) return null;
            }
            catch (class_151 class_1514) {
                throw PanelItemBaseImpl.g(class_1514);
            }
            c_0076465 = c_0076462;
            return c_0076465;
        }
        catch (class_151 class_1515) {
            throw PanelItemBaseImpl.g(class_1515);
        }
    }

    @Override
    public boolean charTyped(char c) {
        block2: {
            boolean bl;
            Iterator<PanelItemBaseImpl> iterator;
            long l = e ^ 0x6CD9BF80677EL;
            PanelItemBaseImpl c_007646 = iterator;
            iterator = c_007646.c().iterator();
            String[] stringArray = PanelBaseImpl.invoke55();
            block0: while (true) {
                if (!iterator.hasNext()) break block2;
                bl = ((PanelItemBaseImpl)iterator.next()).charTyped(c);
                do {
                    if (!bl) continue block0;
                    bl = 5 >> 2;
                } while (stringArray == null);
                break;
            }
            return bl;
        }
        return false;
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        block2: {
            boolean bl;
            Iterator<PanelItemBaseImpl> iterator;
            long l = e ^ 0x34E4F7C94F3CL;
            PanelItemBaseImpl c_007646 = iterator;
            iterator = c_007646.c().iterator();
            String[] stringArray = PanelBaseImpl.invoke55();
            block0: while (true) {
                if (!iterator.hasNext()) break block2;
                bl = ((PanelItemBaseImpl)iterator.next()).keyTyped(n, n2, n3);
                do {
                    if (!bl) continue block0;
                    bl = 3 >> 1;
                } while (stringArray == null);
                break;
            }
            return bl;
        }
        return false;
    }

    public double method16() {
        long l = e ^ 0x65A44E36C222L;
        return this.field72;
    }

    public void field210(IFontRenderer iFontRenderer) {
        block18: {
            CallSite callSite;
            CallSite callSite2;
            PanelItemBaseImpl c_007646;
            long l;
            block14: {
                block15: {
                    int n;
                    l = e ^ 0x196C686C96F0L;
                    CallSite callSite3 = PanelItemBaseImpl.f("\u00f5", (long)-939667059752562282L, (long)l);
                    c_007646 = callSite4;
                    try {
                        callSite2 = PanelItemBaseImpl.f("U", (Object)((Object)((Rusherhack$168)((Object)PanelItemBaseImpl.f("U", (Object)PanelItemBaseImpl.f("l", (long)-940919618210670081L, (long)l), (long)-940798398695034481L, (long)l)))), (Object)PanelItemBaseImpl.f("l", (long)-942685477857484624L, (long)l), (long)-940246250821219751L, (long)l);
                        if (callSite3 == null) break block14;
                        if (callSite2 != false) {
                        }
                        break block15;
                    }
                    catch (class_151 class_1512) {
                        throw PanelItemBaseImpl.f("\u00f5", (Object)class_1512, (long)-941925643171436524L, (long)l);
                    }
                    int n2 = n = 3 >> 2;
                    while (true) {
                        int n3;
                        block17: {
                            block16: {
                                try {
                                    try {
                                        if (PanelItemBaseImpl.f("\u00d1", (Object)c_007646, (long)-941560946953735552L, (long)l) == false) break block16;
                                        n3 = 2 ^ 3;
                                        if (callSite3 != null) {
                                            // empty if block
                                        }
                                        break block17;
                                    }
                                    catch (class_151 class_1513) {
                                        throw PanelItemBaseImpl.f("\u00f5", (Object)class_1513, (long)-941925643171436524L, (long)l);
                                    }
                                }
                                catch (class_151 class_1514) {
                                    throw PanelItemBaseImpl.f("\u00f5", (Object)class_1514, (long)-941925643171436524L, (long)l);
                                }
                            }
                            n3 = 3;
                        }
                        try {
                            if (n2 < n3) {
                                double d = 3 - 3 * n;
                                int n4 = 5 >> 2;
                                PanelItemBaseImpl.f("U", (Object)iFontRenderer, (Object)PanelItemBaseImpl.f("\u00f5", "C", (long)-939455604975771345L, (long)l), (double)(PanelItemBaseImpl.f("U", (Object)c_007646, (long)-941327861596689549L, (long)l) - 5.0), (double)d, (int)-1, (long)-940177622771377800L, (long)l);
                                n2 = ++n;
                                continue;
                            }
                            break block18;
                        }
                        catch (class_151 class_1515) {
                            throw PanelItemBaseImpl.f("\u00f5", (Object)class_1515, (long)-941925643171436524L, (long)l);
                        }
                    }
                }
                callSite2 = PanelItemBaseImpl.f("\u00d1", (Object)c_007646, (long)-941560946953735552L, (long)l);
            }
            try {
                callSite = callSite2 != false ? PanelItemBaseImpl.f("\u00f5", ")", (long)-945717747583445940L, (long)l) : PanelItemBaseImpl.f("\u00f5", k, (long)-939455604975771345L, (long)l);
            }
            catch (class_151 class_1516) {
                throw PanelItemBaseImpl.f("\u00f5", (Object)class_1516, (long)-941925643171436524L, (long)l);
            }
            CallSite callSite4 = callSite;
            IFontRenderer iFontRenderer2 = iFontRenderer;
            CallSite callSite5 = PanelItemBaseImpl.f("U", (Object)iFontRenderer2, (Object)callSite4, (long)-940633013592292347L, (long)l);
            PanelItemBaseImpl.f("U", (Object)iFontRenderer2, (Object)callSite4, (double)(PanelItemBaseImpl.f("U", (Object)c_007646, (long)-941327861596689549L, (long)l) - callSite5 - 1.0), (double)2.0, (int)-1, (long)-940177622771377800L, (long)l);
        }
    }

    @Override
    public boolean isHovered(double d, double d2, boolean bl) {
        int n;
        block25: {
            block26: {
                long l = e ^ 0x5007C036BF22L;
                String[] stringArray = PanelBaseImpl.invoke55();
                boolean bl2 = bl;
                PanelItemBaseImpl c_007646 = this;
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        n = c_007646.getPanel().isHovered(d, d2);
                                                        if (stringArray == null) break block25;
                                                        if (n != 0) {
                                                        }
                                                        break block26;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw PanelItemBaseImpl.g(class_1512);
                                                    }
                                                    double d3 = d - c_007646.field72;
                                                    n = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                                                    if (stringArray == null) break block25;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw PanelItemBaseImpl.g(class_1513);
                                                }
                                                if (n >= 0) {
                                                }
                                                break block26;
                                            }
                                            catch (class_151 class_1514) {
                                                throw PanelItemBaseImpl.g(class_1514);
                                            }
                                            double d4 = d - (c_007646.field72 + c_007646.getWidth());
                                            n = d4 == 0.0 ? 0 : (d4 < 0.0 ? -1 : 1);
                                            if (stringArray == null) break block25;
                                        }
                                        catch (class_151 class_1515) {
                                            throw PanelItemBaseImpl.g(class_1515);
                                        }
                                        if (n <= 0) {
                                        }
                                        break block26;
                                    }
                                    catch (class_151 class_1516) {
                                        throw PanelItemBaseImpl.g(class_1516);
                                    }
                                    double d5 = d2 - c_007646.string62;
                                    n = d5 == 0.0 ? 0 : (d5 > 0.0 ? 1 : -1);
                                    if (stringArray == null) break block25;
                                }
                                catch (class_151 class_1517) {
                                    throw PanelItemBaseImpl.g(class_1517);
                                }
                                if (n >= 0) {
                                }
                                break block26;
                            }
                            catch (class_151 class_1518) {
                                throw PanelItemBaseImpl.g(class_1518);
                            }
                            double d6 = d2 - (c_007646.string62 + c_007646.getHeight(bl2) + 0.5);
                            n = d6 == 0.0 ? 0 : (d6 < 0.0 ? -1 : 1);
                            if (stringArray == null) break block25;
                        }
                        catch (class_151 class_1519) {
                            throw PanelItemBaseImpl.g(class_1519);
                        }
                        if (n <= 0) {
                        }
                        break block26;
                    }
                    catch (class_151 class_15110) {
                        throw PanelItemBaseImpl.g(class_15110);
                    }
                    return 3 >> 1;
                }
                catch (class_151 class_15111) {
                    throw PanelItemBaseImpl.g(class_15111);
                }
            }
            n = 0;
        }
        return n != 0;
    }

    public static void field329(int n) {
        field629 = n;
    }

    public static int field34() {
        return field629;
    }

    public static int field633() {
        int n = PanelItemBaseImpl.field34();
        try {
            if (n == 0) {
                return 24;
            }
        }
        catch (class_151 class_1512) {
            throw PanelItemBaseImpl.g(class_1512);
        }
        return 0;
    }

    private static class_151 g(class_151 class_1512) {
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

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x71C9;
        if (o[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = PanelItemBaseImpl.n[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])p.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    p.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/PanelItemBaseImpl", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            PanelItemBaseImpl.o[n2] = n3;
        }
        return o[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = PanelItemBaseImpl.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/PanelItemBaseImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (I[n3] != null) {
            return n3;
        }
        Object object = H[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 17;
            case 1 -> 28;
            case 2 -> 26;
            case 3 -> 35;
            case 4 -> 0;
            case 5 -> 52;
            case 6 -> 56;
            case 7 -> 18;
            case 8 -> 13;
            case 9 -> 33;
            case 10 -> 20;
            case 11 -> 53;
            case 12 -> 46;
            case 13 -> 63;
            case 14 -> 48;
            case 15 -> 40;
            case 16 -> 42;
            case 17 -> 50;
            case 18 -> 9;
            case 19 -> 31;
            case 20 -> 58;
            case 21 -> 6;
            case 22 -> 38;
            case 23 -> 30;
            case 24 -> 60;
            case 25 -> 3;
            case 26 -> 7;
            case 27 -> 16;
            case 28 -> 51;
            case 29 -> 29;
            case 30 -> 24;
            case 31 -> 1;
            case 32 -> 8;
            case 33 -> 39;
            case 34 -> 23;
            case 35 -> 22;
            case 36 -> 15;
            case 37 -> 59;
            case 38 -> 47;
            case 39 -> 54;
            case 40 -> 37;
            case 41 -> 44;
            case 42 -> 62;
            case 43 -> 36;
            case 44 -> 25;
            case 45 -> 57;
            case 46 -> 34;
            case 47 -> 27;
            case 48 -> 43;
            case 49 -> 45;
            case 50 -> 61;
            case 51 -> 41;
            case 52 -> 49;
            case 53 -> 14;
            case 54 -> 12;
            case 55 -> 2;
            case 56 -> 4;
            case 57 -> 55;
            case 58 -> 11;
            case 59 -> 10;
            case 60 -> 19;
            case 61 -> 21;
            case 62 -> 32;
            default -> 5;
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
        PanelItemBaseImpl.I[n3] = new String(cArray);
        return n3;
    }

    private static void e() {
        Object[] objectArray = H;
        H[0] = "dTw\u0000nzxNu\\tnhM>MpfnHd\u0000ub{J>\u0173";
        objectArray[1] = Double.TYPE;
        PanelItemBaseImpl.I[1] = "java/lang/Double";
        objectArray[2] = "`12\u0018wp|+0Dmdl({Uilj-!\u0018dufm _+un-0Z+Un-0ZLqj.\u0017Wv`";
        objectArray[3] = "{pSB\nJgjQ\u001e\u0010^wi\u001a\u000f\u0014Vql@B\u0019O},A\u0005VOulQ\u0000VoulQ\u0000:^gg";
        objectArray[4] = "\u007f\\\u0017'KDcF\u0015{QPsE^jUXu@\u0004'P\\`B^\u00f9";
        objectArray[5] = "\u0014\u0016m~\u001f2a6fq\u000e}\u001c.uv\u00074t";
        objectArray[6] = "*n\t\u0015:?6t\u000bI +&w@X$# r\u001a\u0015):,2\u001bRf\u000f)y\u0003^&>\u0007}\u001d^";
        objectArray[7] = Boolean.TYPE;
        PanelItemBaseImpl.I[7] = "java/lang/Boolean";
        objectArray[8] = "THU{)cTHB'%lN\u0003B9%yIr\u0010`u";
        objectArray[9] = "\u0019\u001cM)\u0010]\u001b\u0002\u0004J\u001bF\u0004\u0007R4\u0002\u0000\u0010=^f\u0019Y";
        objectArray[10] = "zM`K]ifWb\u0017G}vT)\u0006CupQsKNl|\u0011u\u0000AxpM),}y{[b\u0017Jn'{";
        objectArray[11] = Integer.TYPE;
        PanelItemBaseImpl.I[11] = "java/lang/Integer";
        objectArray[12] = Void.TYPE;
        PanelItemBaseImpl.I[12] = "java/lang/Void";
        objectArray[13] = "sSR\u0017mwoIPKwc\u007fJ\u001bZskyOA\u0017~ru\u000fG\\qfyS\u001bkzlxDGzplhDMM";
        objectArray[14] = "!7Ss8(??I<_).$Dfy/";
        objectArray[15] = "I\u0000ywL'B\u000fh8-)I\u0004lb";
        objectArray[16] = "?\u0019++\u0018v#\u0003)w\u0002b3\u0000bf\u0006j5\u00058+\u000bs9E>`\u0004g5\u0019bL9`9\u0018?j\u0018b2\u0007)";
        objectArray[17] = "I\u0003W\u0011\u0006/W\u000bM^d3P\u0016";
        objectArray[18] = Float.TYPE;
        PanelItemBaseImpl.I[18] = "java/lang/Float";
        objectArray[19] = ";\u0005\u0006S@P9\u001bO0KK&\u001e\u0019NR\r2";
        objectArray[20] = "Gn[LM3[tY\u0010W'Kw\u0012\u0001P4M2U\fK#Zz]\u0001Z5\u0006Ut\rI#Z}^\u000eZ";
        objectArray[21] = "`$o\u0011*\f}173k\u0001e7";
        objectArray[22] = "\u001c\u0012\u00195Z\u0016\u0000\b\u001bi@\u0002\u0010\u000bPxG\u0011\u0016N\u000boA\u000f\u0000N=tD\f\u00015\nrD\u0010";
        objectArray[23] = "-\u0019p\u0017K}1\u0003rKQi!\u00009ZVz'EvWPe#\u001f~VW&\u0003\u0005~TX|+\u0004y";
        objectArray[24] = ")vhR\u0003\u007f5lj\u000e\u0019k%o!\u001f\u001dc#j{R\u0010z/*}\u0019\u001fn#v!\u001a\u001ed2*F:\u001ed2Vj\u0012\u0015o4a}";
        objectArray[25] = "\u000e-?$\\B\u00127=xFV\u00024viB^\u00041,$OG\bq-c\u0000G\u00001=f\u0000~1>6oB~\u0015:5";
        objectArray[26] = "\u000ft\u0010;\u0016L\u0013n\u0012g\fX\u0003mYv\bP\u0005h\u0003;\rT\u0010jY\u0551";
        objectArray[27] = "\u0014Ex\u000e&\u0004\b_zR<\u0010\u0018\\1C;\u0003\u001e\u0019lE \u0005\u0012Yx\u000e\u0011\u001f\u000eZLE \u0005\u0012Yx";
        objectArray[28] = "J4Z{\u0004]V.X'\u001eIF-\u00136\u0019Z@hN0\u0002\\L(Z{%MQ2T;\u0011";
        objectArray[29] = "-r>8\u0018<&}/we$5z&>";
        objectArray[30] = "?a3&\rL#{1z\u0017X3xzk\u0013P5} &\u0016T \u007fz\u03c6";
        objectArray[31] = "\b\u0007\u000fl\u001by\u0014\u001d\r0\u0001m\u0004\u001eF!\u0006~\u0002[\u001d6\u0000`\u0014[>'\u001b\u007f\u000e\u001a\u0006";
        objectArray[32] = "dF]\b;\nx\\_T!\u001eh_\u0014E%\u0016nZN\b \u0012{X\u0014\u015a";
        objectArray[33] = "\u0018z\u0012i9d\u0004`\u00105#p\u0014c[$$c\u0012&\u0014)\"|\u0016|\u001c(%?2i\u0006.%v";
        objectArray[34] = Character.TYPE;
        PanelItemBaseImpl.I[34] = "java/lang/Character";
        objectArray[35] = "\u000bS[\u001f[`\u0015[AP\u0013`\u000fQY\u0017\u001a{Ob_\u001b\u0011|\u0002SY\u001b";
        objectArray[36] = "\\D\u0014\u00116\u0002B_^\u000bL\u0516=L^\u0005t\u001eS\u001dE\u0011*";
        objectArray[37] = "\u0007Pd\u0007P:\u0005Se=\u01caGYVg_\u0003{\bGi\u00033wY[tYV%TWw=";
        objectArray[38] = "\u0001o}\u000f\u000e`\nt`\u0013j4\u000ea\\\u0000\u000e&\u000e\u001dk\u0011\u000b)\u0006qaQPfc";
        objectArray[39] = "uo(\u00136\u0004wl))\u019byvl-M0\u001c/;|VU";
        objectArray[40] = "\u0004>?*dXU/1vT\u000b\t(\b4.\u0005\u0002;\f)8\u0018\u0004T0/)\u001e\u00180m,k\u0014d.6#9\\\u0001=m8T";
        objectArray[41] = "\u001bP\u0000\b\\X\u0019S\u00012T%ON\u0002L_H\u001a@TU?";
        objectArray[42] = "bS;YC\u0012c\u0013l\u0003,\u0007`\u0012\u001cSV\u0011f\u00121UJ|0\u0001:VI\u0019iVkM,\u00130\u0005;]B\u0012pRa2";
        objectArray[43] = "/\u0014\u0011k\u000e(-\u0017\u0010Q\u02d7U.\u0004@`\u001c,r\u0003\u001e1meq\u001f\u00015\b7|\u0013\u0002Q";
        objectArray[44] = "@\f\u0017dD8AL@>+7Ti\u0018fZ7I^|2D<KT\u0019k\u0013mP1";
        objectArray[45] = "\u0001\u0015f\u000e`aT\u001b0\u0017\u0000m\u0017\nq\u0019|k\u0011g:\u000b>0\u0012\u0002pA{0k";
        objectArray[46] = "<Q&j6\u0018a_-rD\u0019!\u001cut?t1\u0019}b!\u0018;Y&-DI7\u000bxu!\u0010`Zc\u0010";
        objectArray[47] = "\\|\r2kH\rm\u0003n[\u0018F\u007f\u001e\u000b'\u000e]p\u000eP8\u0013Al\u001d4e\u0010\u0003fa*>\u001fQ.\u00049e\u0004<l\u0004;6LY\u007f_ [K@(P!\"\u0017Gv\u0001P!\u0011W{Y52JL\u0016";
        objectArray[48] = "\u0003EuE/=\u0001Ft\u007f\u04ee@\fEf\u001e-$CBt\u000eL:XBwG))\u0003Y\u001a\u0005)+P\u0011\u007f\u0016r0=\u0019z\u00183$XKw\u00140@";
        objectArray[49] = "o3\u0019_8Hm0\u0018e>R,$\u001b.?T:<\u001b\t[O44\u001b]>\\o/v\u001f>^<g\u0013\feEQ`\n[jD(<\r\u0005;5l0\u001c\u0001>P5gM\u001a[";
        objectArray[50] = "u4F\u0001!Uw7G;\u0158(1=BVzM\"fY";
        objectArray[51] = "d4\u0012\u0004-)etE^B?o`\bo-z`b\u0016\u0001,:78y";
        objectArray[52] = "}~S\u0013wc(p\u0005\n\u0017tziY\u0013zOy\fY\u000b||(bYR{>\u00171Q\u0007skrh\u0006Vh\u000e";
        objectArray[53] = "j$\u001e\u0004\u000fv3$B]l`/tZ<\u0001g)tC\t\baUg@\r\u000140t\u001b\u0016lv0vH^\tekm%\u001c\tg8%@\u000fR|Ug@\r\u000140t\u001b\u0016l3)#\u0014\u0017\u0015o.}Ef\\l2bA\u0003\u000ea>a%";
        objectArray[54] = ".\u007fmd\\okxc ?\u0202\u0015{o\"\u000f6*z,1BW";
        objectArray[55] = "i\u0002]\u0005{0&\u0005O\u0015\u001a,?\u0015Ld$$3S\u001e\u001ea-#\u001c!";
        objectArray[56] = "\u000f^B\u0015d\u000f\u001b\u001d\u0000@\u001b>&o1l\u001b\u0019\u001a\u001e@P`\rY\\\u0015";
        objectArray[57] = "pMkK\u0015hzKaAe9\u0014L6\r\u001fip\u00115O\u0015\u0015wH,\n\u0019q*Kn\u0000e";
        objectArray[58] = "LN~\u0004&\\NM\u007f>\u01b2!\bGzS}D\u001b\u001ca>?D\u0019O)[,\u001f\u0002\"/R*\u001b\u0011_-Q+!";
        objectArray[59] = "6}Vj\u0012To>\u000bw)N-^\u000brHE2mj4FE2e\u000fm\u0011\u0014)\u0000";
        objectArray[60] = "K6ZQX,I5[kZ*5=K\u0006A<\u0019ZO\u000eP<M?\\UKQ\u000f?^\u0006\u00034\u001cdEk\u0006>\u001f>P\u000e_iN%5VT;\u0011?P\u000f\u0003j\nZ";
        objectArray[61] = "+gW\\\u001c])dVf\u001aGhpU<\u0012DxbC\u000b\u0013 onS\u000bGE|5Hf\u0005E~f\u0000\u0003\u0016\u001ee\u000b\u0007\u001aA\u0011dr[\u001d\u001f@\u0015;X\u0001\u0000DpiU\r\u0003 ";
        objectArray[62] = "=3\u001ajZ\\x:\n%eZy*\u0017,\u0001O\u007f.q<\u0018\u001eb#\u00124\u001c\u0018>C\u001a*]Gc \u0012.[\u001b\u0003/\u0012l\u0007J{z\u0016+\u0014&";
        objectArray[63] = "FC\u007foe9EAbyZi\u0011^Js<z&Obx7|\u0011X\u0004t0j\u001e\u00128%!dB\"";
        objectArray[64] = "a'\u00180\u0007[b%\u0005&8\u000b6:9&^\b6<\u000e18[b}\u0001(B\u0002b!XK";
        objectArray[65] = "5\u001b=<\u0012/7\u0018<\u0006\u0465RdJ9m\u001e<e\nn7";
        objectArray[66] = "@:\u0001\u0012`\b\u00053\u0011]_\n\u00031\nj6\u000e\u0004+\u001a/a\u0002\u0015wUU$\u000b\u00058j";
        objectArray[67] = "\u0007\r\u001fr\u001a(\u0005\u000e\u001eH\u00a7U\u0006\u001dNy\b,Z\u001a\u0010(y";
        objectArray[68] = "U\t5XhC\u0011VkS\u0014\u0017\u0004\u0012QWx\u0004\tntS\u007f\u0015Q\u000bg\bdx";
        objectArray[69] = "z)(\u000e@Dx*)4\u00d79> ,Y\u001b\\-{74";
        objectArray[70] = "\u007f\u001e\u0013ox-}\u001d\u0012Up0(\b $c=-r\u001bjc)3\u001e\u001f;'1AO\u0013?\u007f5$\u0016DndP";
        objectArray[71] = "8NH\u0016\u0006\u000e}GXY9\faFfBE\u000egN#\u0015I\u001f;\u0001YP@\u000ft>";
        objectArray[72] = "2\u0012$`/1=M|<V;$k'|; 2G@x312\u0013%kh*_Q%i;b:B~rVg0A$g3>g\u0010?\u0002";
        objectArray[73] = "#'CNe]!$Bt\u0379 g.G\u0019>Etu\\t|Ev&\u0014\u0011o\u001emK\u0011\u001blDx.HL=_\u001d";
        objectArray[74] = "!~\n\u007fj\u0015k4O\u007f\u0013\u0016}uHCz\bqwQ/pH*84";
        objectArray[75] = "\u00147G{bXI9Lc\u0010j=]!@[}4\u0007\u00191*N\u0002kD?!V";
        objectArray[76] = "!\u001cL\u0018J\u0006/\\A@sA,[v\u001a\u0012B0DW;\u0014IK\u0013M\u0016\f].A@\u001a\u000f9";
        objectArray[77] = "?9\u0001\u001a\u0006`=:\u0000 \u0208\u001d{0\u0005M]xhk\u001e";
        objectArray[78] = "\u000ey;i`\u0016\fz:Sy\u0006Vy9)\u0003Z\\i52g\u0015[{%Sy\u000e[xl6jU@\u0015.6h\u0006\bp=msk\u0000u3,g\u000eRx?/\u0003";
        objectArray[79] = "\"D\u001cI/SwJJPO_3{\u0014O3OH\u000b\u001e]+[-RI\f0>";
        objectArray[80] = "%2IM4r'1Hw4bj\u0002W\u000f:c\u001baZIf~b=]\u00177\u000f$\"\u0018F&vx%F\u0017W0g`\u0017\u0006.l`>Fwj`q:C\u001237 !&";
        objectArray[81] = "1' s87{mesA2i'X\"1.\u0000aq%%7e8&t>R";
        objectArray[82] = "\u0016\\!f\u007foF\u001a!l\u0003mB]\u0014\u007fyoI]Lv~>L\u001a7/=cQ!";
        objectArray[83] = "+mIA[A)nH{WQiAK\u001aW\\i\u0001\u001b\u0014RXpdBC\u0003C\u0015{C\u0010U\u0004ph\u0018\u000b8";
        objectArray[84] = "{\u000bEXa]uKH\u0000X\u0019zU_J?\u0018[ST1\"\u0007zY\u001cT1\\a4^T3\u000f)QM\u000f(bkQO\\`\u0007x\nT1\"\u0007zY\u001cT1\\a4\u0014Q?\u001duQF\\3\u001e\u0011";
        objectArray[85] = "&<wjU.bc)a)zw'\fiHzz'L~L~wc)m\u0017e\u001a";
        objectArray[86] = "\u001e\u0014\u0000V\u001c[\u001c\u0017\u0001l\u0010&\u001eBUP\u0018B^\u0017\u001d\u000e\u007f\u0018\u001aBS\u000b\u001bXO\n\rl";
        objectArray[87] = "\u0018K\u0018D\u0012\u000eH\r\u0018Nn\fLJ-]\b\u000eE6OU\u0015\u0018\u001e\tLW\b\u000e!";
        objectArray[88] = "}|\u001a\ro>\u007f\u007f\u001b7\u0162C~\u007f\u001fSi&'(NH\fs#w\nSi!.{\t7";
        objectArray[89] = "agp\u0018P$`''B?%c&\u001b\tZ!cb~\u001a\u0001:\u000e";
        objectArray[90] = "\u0017N,?\u000b\u0005\u001dU-(a*<|P\u001d;7:sK\u000e,`\u0017N,?\u000b\u0005\u001dU-(";
        objectArray[91] = "X}l\u007f\u0019\u001fZ~mE\u0523b[~i!\u001f\u0007\u0002)8:";
        objectArray[92] = "_.\u000f+dx\u000fh\u000f!\u0018z\u000b/9&rT\u001a>\u0007\u001fyn\u001aS\b)uk\u0006>]'#rf";
        objectArray[93] = "X\u00198j\u000f\u0016\u001cFfasB\t\u0002R\u0004\tH\u000f\u0013;a\u001a\u0013\u0014~";
        objectArray[94] = "S\u0011vSw\u0001Q\u0012wi{\u0011\u0011\"x\u0005h\u001cm\u0007|\u0002yD\b\u0014'\u0019\u0014";
        objectArray[95] = "k\u0005'\u0011[M5]hP)]\u007f\u000f\u007f[QH\u007f\u000b\u007fKX!h\u001e!\u001aVZ|]cO)\u001eyX(QPB~\u0006y DY=\\f[P\u001a\u007f\t\u0019";
        objectArray[96] = "/!0,{R.;asE\u0115J'il?@.zj.5<)#sk9Xt 1aE";
        objectArray[97] = ")@q\u0017Xs+Cp-\u05b1\u000emIu@\u0003k~\u0012n-Ak|A&HR0g,.M\\qsI|@Pr\u0017";
        Object[] objectArray2 = objectArray;
        objectArray[98] = "sVl\u007fB\u001b*\u00151by\u000f~W\u0010q\u0018\u000fsWP!\u0016\nwN5xA[l+*y\u0012\r+N9\"\t`";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = PanelItemBaseImpl.m(l, l2);
            object = H[n];
            try {
                if (!(object instanceof String)) break block2;
                PanelItemBaseImpl.H[n] = clazz = Class.forName(I[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field g(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field h(Class clazz, String string, Class clazz2) {
        Field field = PanelItemBaseImpl.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = PanelItemBaseImpl.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = PanelItemBaseImpl.m(l, l2);
        Object object = H[n];
        if (object instanceof String) {
            String string = I[n];
            int n2 = string.indexOf(8);
            Class clazz = PanelItemBaseImpl.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PanelItemBaseImpl.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PanelItemBaseImpl.g(clazz3, string2, clazz2)) != null) {
                    PanelItemBaseImpl.H[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PanelItemBaseImpl.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PanelItemBaseImpl.H[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PanelItemBaseImpl.n(1087615409730125L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method g(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method h(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = PanelItemBaseImpl.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = PanelItemBaseImpl.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = PanelItemBaseImpl.m(l, l2);
        Object object = H[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = I[n];
                int n3 = string2.indexOf(8);
                clazz3 = PanelItemBaseImpl.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PanelItemBaseImpl.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PanelItemBaseImpl.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        PanelItemBaseImpl.H[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PanelItemBaseImpl.n(1087615409730125L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PanelItemBaseImpl.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PanelItemBaseImpl.H[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PanelItemBaseImpl.n(1087615409730125L, 0L);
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

    private static MethodHandle d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d1' || c == '\u00e8' || c == 'l' || c == 'p') {
                field = PanelItemBaseImpl.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d1' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e8' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'l' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = PanelItemBaseImpl.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'U' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = PanelItemBaseImpl.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite f(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/PanelItemBaseImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(PanelItemBaseImpl.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(PanelItemBaseImpl.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

