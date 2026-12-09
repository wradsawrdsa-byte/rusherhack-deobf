/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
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
import java.util.Comparator;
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
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.client.impl.PanelItemBaseImpl;
import org.rusherhack.client.impl.ThemeBaseImpl;
import org.rusherhack.client.impl.RusherhackImpl23;
import org.rusherhack.client.impl.RusherhackImpl27;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.RusherhackImpl48;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IDraggable;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public class PanelBaseImpl
extends PanelBase<PanelItemBaseImpl>
implements IDraggable {
    private int field562;
    private double string50;
    private PanelItemBaseImpl string99;
    private final Scrollbar string102;
    private int field408;
    private boolean field325;
    private boolean field354;
    private PanelItemBaseImpl method49;
    private PanelItemBaseImpl field82;
    private final Timer field525;
    public static final int invoke22;
    public static final Color field473;
    public static final int field56;
    private double string59;
    private final Animation field603;
    private boolean field552;
    private static String[] field291;
    private static final long c;
    private static final String[] j;
    private static final String[] k;
    private static final Map l;
    private static final long[] n;
    private static final Long[] o;
    private static final Map p;
    private static final Object[] s;
    private static final String[] t;

    public boolean field447() {
        long l = c ^ 0xFC0821C9C93L;
        return this.field552;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        boolean bl;
        long l = c ^ 0x261EC5A2C911L;
        PanelBaseImpl c_C07718 = iterator;
        Iterator<PanelItemBaseImpl> iterator = c_C07718.string149().iterator();
        String[] stringArray = PanelBaseImpl.invoke55();
        block6: while (true) {
            Iterator<PanelItemBaseImpl> iterator2 = iterator;
            block7: while (true) {
                bl = iterator2.hasNext();
                do {
                    boolean bl2;
                    block9: {
                        PanelItemBaseImpl c_007646;
                        block10: {
                            if (!bl) return false;
                            c_007646 = (PanelItemBaseImpl)iterator.next();
                            try {
                                try {
                                    try {
                                        bl2 = c_007646.field97();
                                        if (stringArray == null) return bl2;
                                        if (stringArray == null) break block9;
                                    }
                                    catch (class_151 class_1512) {
                                        throw PanelBaseImpl.a(class_1512);
                                    }
                                    if (!bl2) break block10;
                                }
                                catch (class_151 class_1513) {
                                    throw PanelBaseImpl.a(class_1513);
                                }
                                iterator2 = iterator;
                                continue block7;
                            }
                            catch (class_151 class_1514) {
                                throw PanelBaseImpl.a(class_1514);
                            }
                        }
                        bl2 = c_007646.keyTyped(n, n2, n3);
                    }
                    if (!bl2) continue block6;
                    bl = (3 & 5) != 0;
                } while (stringArray == null);
                break;
            }
            break;
        }
        return bl;
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public void render(RenderContext var1_1, double var2_2, double var4_3) {

    }
    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        boolean bl;
        int n2;
        PanelBaseImpl c_C07718;
        String[] stringArray;
        block29: {
            PanelBaseImpl c_C077182;
            block30: {
                boolean bl2;
                Animation animation;
                block35: {
                    block36: {
                        boolean bl3;
                        PanelBaseImpl c_C077183;
                        block33: {
                            block34: {
                                block31: {
                                    block32: {
                                        long l = c ^ 0x7BE8FF053B44L;
                                        stringArray = PanelBaseImpl.invoke55();
                                        c_C077182 = iterator;
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        c_C07718 = c_C077182;
                                                        if (stringArray == null) break block29;
                                                        if (!c_C07718.field76(d, d2)) break block30;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw PanelBaseImpl.a(class_1512);
                                                    }
                                                    n2 = n;
                                                    if (stringArray == null) break block31;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw PanelBaseImpl.a(class_1513);
                                                }
                                                if (n2 != 0) break block32;
                                            }
                                            catch (class_151 class_1514) {
                                                throw PanelBaseImpl.a(class_1514);
                                            }
                                            PanelBaseImpl c_C077184 = c_C077182;
                                            c_C077182.field325 = (2 ^ 3) != 0;
                                            c_C077184.string59 = d - c_C077182.getX();
                                            c_C077184.string50 = d2 - c_C077182.getY();
                                            return (3 & 5) != 0;
                                        }
                                        catch (class_151 class_1515) {
                                            throw PanelBaseImpl.a(class_1515);
                                        }
                                    }
                                    n2 = n;
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                int n3 = 5 >> 2;
                                                if (stringArray == null) return n2 != 0;
                                                if (n2 != n3) return 0 != 0;
                                            }
                                            catch (class_151 class_1516) {
                                                throw PanelBaseImpl.a(class_1516);
                                            }
                                            PanelBaseImpl c_C077185 = c_C077182;
                                            c_C077183 = c_C077185;
                                            bl3 = c_C077185.field447();
                                            if (stringArray == null) break block33;
                                        }
                                        catch (class_151 class_1517) {
                                            throw PanelBaseImpl.a(class_1517);
                                        }
                                        if (bl3) break block34;
                                    }
                                    catch (class_151 class_1518) {
                                        throw PanelBaseImpl.a(class_1518);
                                    }
                                    bl3 = (4 ^ 5) != 0;
                                    break block33;
                                }
                                catch (class_151 class_1519) {
                                    throw PanelBaseImpl.a(class_1519);
                                }
                            }
                            bl3 = false;
                        }
                        try {
                            try {
                                c_C077183.method18(bl3);
                                animation = c_C077182.field603;
                                bl2 = c_C077182.field447();
                                if (stringArray == null) break block35;
                                if (bl2) break block36;
                            }
                            catch (class_151 class_15110) {
                                throw PanelBaseImpl.a(class_15110);
                            }
                            bl2 = (4 ^ 5) != 0;
                            break block35;
                        }
                        catch (class_151 class_15111) {
                            throw PanelBaseImpl.a(class_15111);
                        }
                    }
                    bl2 = false;
                }
                animation.setDirection(bl2).play();
                return (5 >> 2) != 0;
            }
            c_C07718 = c_C077182;
        }
        Iterator<PanelItemBaseImpl> iterator = c_C07718.string149().iterator();
        block26: while (true) {
            Iterator<PanelItemBaseImpl> iterator2 = iterator;
            block27: while (true) {
                bl = iterator2.hasNext();
                do {
                    boolean bl4;
                    block37: {
                        PanelItemBaseImpl c_007646;
                        block38: {
                            if (!bl) return 0 != 0;
                            c_007646 = (PanelItemBaseImpl)iterator.next();
                            try {
                                try {
                                    try {
                                        n2 = c_007646.field97() ? 1 : 0;
                                        if (stringArray == null) return n2 != 0;
                                        if (stringArray == null) break block37;
                                    }
                                    catch (class_151 class_15112) {
                                        throw PanelBaseImpl.a(class_15112);
                                    }
                                    if (n2 == 0) break block38;
                                }
                                catch (class_151 class_15113) {
                                    throw PanelBaseImpl.a(class_15113);
                                }
                                iterator2 = iterator;
                                continue block27;
                            }
                            catch (class_151 class_15114) {
                                throw PanelBaseImpl.a(class_15114);
                            }
                        }
                        bl4 = c_007646.mouseClicked(d, d2, n);
                    }
                    if (!bl4) continue block26;
                    bl = (4 ^ 5) != 0;
                } while (stringArray == null);
                break;
            }
            break;
        }
        return bl;
    }

    @Override
    public double getWidth() {
        return 94.0;
    }

    public int field118() {
        long l = c ^ 0x625E17F32097L;
        return this.field408;
    }

    @Override
    public double getHeight() {
        long l = c ^ 0x62E763C12370L;
        return Math.min((double)((Integer)ThemeBaseImpl.invoke27.getValue()).intValue(), this.string102());
    }

    @Override
    public boolean deserialize(JsonElement object) {
        boolean bl;
        block10: {
            boolean bl2;
            block11: {
                long l = c ^ 0x4DCABFE6E752L;
                String[] stringArray = PanelBaseImpl.invoke55();
                PanelBaseImpl c_C07718 = c_C077182;
                PanelBaseImpl c_C077182 = object;
                object = c_C07718;
                bl = bl2 = super.deserialize((JsonElement)c_C077182);
                try {
                    try {
                        try {
                            if (stringArray == null) break block10;
                            if (!bl) break block11;
                        }
                        catch (class_151 class_1512) {
                            throw PanelBaseImpl.a(class_1512);
                        }
                        bl = c_C077182 instanceof JsonObject;
                        if (stringArray == null) break block10;
                    }
                    catch (class_151 class_1513) {
                        throw PanelBaseImpl.a(class_1513);
                    }
                    if (!bl) break block11;
                }
                catch (class_151 class_1514) {
                    throw PanelBaseImpl.a(class_1514);
                }
                c_C077182 = (JsonObject)c_C077182;
                try {
                    try {
                        long unused0 = 0x317ECAC409BE0507L ^ l;
                        bl = c_C077182.has("opened");
                        if (stringArray == null) break block10;
                        if (!bl) break block11;
                    }
                    catch (class_151 class_1515) {
                        throw PanelBaseImpl.a(class_1515);
                    }
                    long unused1 = 0x3E10C7B2FCD204BL ^ l;
                    ((PanelBaseImpl)object).method18(c_C077182.get("opened").getAsBoolean());
                }
                catch (class_151 class_1516) {
                    throw PanelBaseImpl.a(class_1516);
                }
            }
            bl = bl2;
        }
        return bl;
    }

    @Override
    public boolean isHovered(double d, double d2) {
        long l = c ^ 0x5000A904BD81L;
        return (boolean)this.handler.isElementHovered(this, d, d2);
    }

    @Override
    public void sort() {
        long l = c ^ 0x1A2BC0571E6CL;
        this.items.sort(Comparator.comparing(c_007646 -> {
            l = c ^ 0x1262905846EDL;            String[] stringArray = PanelBaseImpl.invoke55();
            try {
                PanelItemBaseImpl c_0076462;
                try {
                    c_0076462 = c_007646;
                    if (stringArray == null) return ((RusherhackImpl48)c_0076462).Y().getDisplayName();
                    if (!(c_0076462 instanceof RusherhackImpl48)) return null;
                }
                catch (class_151 class_1512) {
                    throw PanelBaseImpl.a(class_1512);
                }
                c_0076462 = c_007646;
                return ((RusherhackImpl48)c_0076462).Y().getDisplayName();
            }
            catch (class_151 class_1513) {
                throw PanelBaseImpl.a(class_1513);
            }
        }));
    }

    @Override
    public boolean isDragging() {
        long l = c ^ 0x6C6AA971969FL;
        return this.field325;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = RusherhackImpl47.a(-4752357356464315393L, 4911682433097628102L, MethodHandles.lookup().lookupClass()).a(256941187103397L);
        long l = c ^ 0x30D90F2574F8L;
        s = new Object[166];
        t = new String[166];
        PanelBaseImpl.b();
        PanelBaseImpl.l = new HashMap(13);
        PanelBaseImpl.e("\u00c6", (Object)new String[4], (long)-7578967393973033775L, (long)l);
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[3];
        int n = 0;
        String string = "4\u0010\u00e9;\u00b2.\u00f2\u00ec\u00efW]y\u0011j\u00ed\u00f8\u0010\u00dc\u0097\u00b4^\u00a0\u0014\u0097\bRX\u00de\u00ee\u0089#\u0006\u00df\u0010\u001c&\u0002\u0011\u00d7\u00ac\u008by\u008ee\u00ea?jV\u0089\u0099";
        int n2 = "4\u0010\u00e9;\u00b2.\u00f2\u00ec\u00efW]y\u0011j\u00ed\u00f8\u0010\u00dc\u0097\u00b4^\u00a0\u0014\u0097\bRX\u00de\u00ee\u0089#\u0006\u00df\u0010\u001c&\u0002\u0011\u00d7\u00ac\u008by\u008ee\u00ea?jV\u0089\u0099".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = PanelBaseImpl.b(byArray3).intern();
            if ((n4 += n3) >= n2) break;
            n3 = string.charAt(n4);
        }
        j = stringArray;
        k = new String[3];
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray5 = byArray5;
            byArray5[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[2];
        int n6 = 0;
        String string2 = "\u00b3\u0017z\r+IR\u00d6i\u00ba\u00c0\u00ed\r+\u0006\u008a";
        int n7 = "\u00b3\u0017z\r+IR\u00d6i\u00ba\u00c0\u00ed\r+\u0006\u008a".length();
        int n8 = 0;
        do {
            byte[] byArray6 = string2.substring(n8, n8 += 8).getBytes("ISO-8859-1");
            int n9 = n6++;
            long l2 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
            byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n9] = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[2] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
        } while (n8 < n7);
        invoke22 = (int)lArray[0];
        field56 = (int)lArray[1];
        p = new HashMap(13);
        Cipher cipher3 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory3 = SecretKeyFactory.getInstance("DES");
        byte[] byArray8 = new byte[8];
        byte[] byArray9 = byArray8;
        byArray8[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray9 = byArray9;
            byArray9[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher3.init(2, (Key)secretKeyFactory3.generateSecret(new DESKeySpec(byArray9)), new IvParameterSpec(new byte[8]));
        long[] lArray2 = new long[2];
        int n10 = 0;
        String string3 = "=#\u0097\u00ae\u0082>Oj\u0017\u0005\u00a1!/\u0094~\u00d5";
        int n11 = "=#\u0097\u00ae\u0082>Oj\u0017\u0005\u00a1!/\u0094~\u00d5".length();
        int n12 = 0;
        do {
            byte[] byArray10 = string3.substring(n12, n12 += 8).getBytes("ISO-8859-1");
            int n13 = n10++;
            long l3 = ((long)byArray10[0] & 0xFFL) << 56 | ((long)byArray10[1] & 0xFFL) << 48 | ((long)byArray10[2] & 0xFFL) << 40 | ((long)byArray10[3] & 0xFFL) << 32 | ((long)byArray10[4] & 0xFFL) << 24 | ((long)byArray10[5] & 0xFFL) << 16 | ((long)byArray10[6] & 0xFFL) << 8 | (long)byArray10[7] & 0xFFL;
            byte[] byArray11 = cipher3.doFinal(new byte[]{(byte)(l3 >>> 56), (byte)(l3 >>> 48), (byte)(l3 >>> 40), (byte)(l3 >>> 32), (byte)(l3 >>> 24), (byte)(l3 >>> 16), (byte)(l3 >>> 8), (byte)l3});
            lArray2[n13] = ((long)byArray11[0] & 0xFFL) << 56 | ((long)byArray11[1] & 0xFFL) << 48 | ((long)byArray11[2] & 0xFFL) << 40 | ((long)byArray11[3] & 0xFFL) << 32 | ((long)byArray11[4] & 0xFFL) << 24 | ((long)byArray11[5] & 0xFFL) << 16 | ((long)byArray11[6] & 0xFFL) << 8 | (long)byArray11[7] & 0xFFL;
        } while (n12 < n11);
        PanelBaseImpl.n = lArray2;
        o = new Long[2];
        field473 = new Color(0.0f, 0.0f, 0.0f, 0.5f);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void mouseReleased(double d, double d2, int n) {
        long l = c ^ 0x73954583D330L;
        PanelBaseImpl c_C07718 = this;
        try {
            if (n == 0) {
                c_C07718.field325 = (5 >> 3) != 0;
            }
        }
        catch (class_151 class_1512) {
            throw PanelBaseImpl.a(class_1512);
        }
        Object object = this = c_C07718.string149().iterator();
        try {
            while (object.hasNext()) {
                ((PanelItemBaseImpl)this.next()).mouseReleased(d, d2, n);
                object = this;
            }
            return;
        }
        catch (class_151 class_1513) {
            throw PanelBaseImpl.a(class_1513);
        }
    }

    public PanelBaseImpl(PanelHandlerBase<PanelBaseImpl> panelHandlerBase, String panelBase) {
        long l = c ^ 0x795951955975L;
        PanelBaseImpl c_C07718 = panelBase2;
        PanelBase panelBase2 = panelBase;
        panelBase = c_C07718;
        PanelBase panelBase3 = panelBase;
        PanelBase panelBase4 = panelBase;
        PanelBase panelBase5 = panelBase;
        PanelBase panelBase6 = panelBase;
        PanelBase panelBase7 = panelBase;
        panelBase(panelHandlerBase, (String)((Object)panelBase2));
        PanelBase panelBase8 = panelBase;
        ((PanelBaseImpl)panelBase).field603 = new Animation(Easing.BEZIER_CURVE, (long)PanelBaseImpl.c("h", (int)22615, (long)(0x36F31B9D9C8D87B5L ^ l))).play();
        PanelBase panelBase9 = panelBase;
        ((PanelBaseImpl)panelBase8).string102 = new Scrollbar(new Animation(Easing.LINEAR, (long)PanelBaseImpl.c("h", (int)27197, (long)(0x89585114F3C35DEL ^ l))).play());
        ((PanelBaseImpl)panelBase7).field552 = (2 ^ 3) != 0;
        ((PanelBaseImpl)panelBase7).field325 = (3 & 4) != 0;
        ((PanelBaseImpl)panelBase6).string59 = 0.0;
        ((PanelBaseImpl)panelBase6).string50 = 0.0;
        ((PanelBaseImpl)panelBase5).field562 = 3 ^ 3;
        ((PanelBaseImpl)panelBase5).field408 = 5 >> 3;
        ((PanelBaseImpl)panelBase4).field82 = null;
        ((PanelBaseImpl)panelBase4).method49 = null;
        ((PanelBaseImpl)panelBase3).string99 = null;
        ((PanelBaseImpl)panelBase3).field354 = (2 & 5) != 0;
        PanelBase panelBase10 = panelBase;
        ((PanelBaseImpl)panelBase3).field525 = new Timer();
        String[] stringArray = PanelBaseImpl.invoke55();
        try {
            if (Setting.string140()) {
                PanelBaseImpl.e("\u00c6", (Object)new String[2], (long)-4945145014980703908L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw PanelBaseImpl.a(class_1512);
        }
    }

    public List<PanelItemBaseImpl> string149() {
        long l = c ^ 0x37B37A98CA07L;
        PanelBaseImpl c_C07718 = arrayList;
        ArrayList arrayList = new ArrayList(c_C07718.items);
        arrayList.removeIf(c_007646 -> {
            boolean bl;
            block5: {
                block6: {
                    l = c ^ 0x30C65A43F59FL;                    String[] stringArray = PanelBaseImpl.invoke55();
                    try {
                        try {
                            bl = c_007646.isVisible();
                            if (stringArray == null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw PanelBaseImpl.a(class_1512);
                        }
                        return (5 >> 2) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw PanelBaseImpl.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        });
        return arrayList;
    }

    private double string102() {
        double d;
        block14: {
            PanelBaseImpl c_C07718;
            String[] stringArray;
            PanelBaseImpl c_C077182;
            block12: {
                block13: {
                    long l = c ^ 0x6B48FD34727EL;
                    c_C077182 = this;
                    d = 0.0;
                    stringArray = PanelBaseImpl.invoke55();
                    try {
                        try {
                            try {
                                c_C07718 = c_C077182;
                                if (stringArray == null) break block12;
                                if (c_C07718.field447()) break block13;
                            }
                            catch (class_151 class_1512) {
                                throw PanelBaseImpl.a(class_1512);
                            }
                            c_C07718 = c_C077182;
                            if (stringArray != null) {
                            }
                            break block12;
                        }
                        catch (class_151 class_1513) {
                            throw PanelBaseImpl.a(class_1513);
                        }
                        if (!c_C07718.field603.isPlaying()) break block14;
                    }
                    catch (class_151 class_1514) {
                        throw PanelBaseImpl.a(class_1514);
                    }
                }
                d += 3.0;
                c_C07718 = c_C077182;
            }
            Object object = this = c_C07718.string149().iterator();
            while (true) {
                if (!object.hasNext()) break;
                PanelItemBaseImpl c_007646 = (PanelItemBaseImpl)this.next();
                d += c_007646.getHeight((3 >> 1) != 0) + 1.0;
                try {
                    if (stringArray != null) {
                        object = this;
                        continue;
                    }
                    break block14;
                }
                catch (class_151 class_1515) {
                    throw PanelBaseImpl.a(class_1515);
                }
            }
            if (c_C077182.field603.isPlaying()) {
                d *= c_C077182.field603.get();
            }
        }
        return 12.0 + d;
    }

    @Override
    public boolean mouseScrolled(double d, double d2, double d3) {
        boolean bl;
        block5: {
            block6: {
                long l = c ^ 0x687095052B5BL;
                String[] stringArray = PanelBaseImpl.invoke55();
                try {
                    try {
                        bl = this.isHovered(d, d2);
                        if (stringArray == null) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw PanelBaseImpl.a(class_1512);
                    }
                    this.string102.scroll(-d3 * 20.0);
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw PanelBaseImpl.a(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public void mouseMoved(double d, double d2) {
        long l = c ^ 0x8DEA620F0A1L;
        try {
            if (this.isDragging()) {
                PanelBaseImpl c_C07718 = this;
                PanelBaseImpl c_C077182 = this;
                c_C07718.setX(c_C077182.field599(d - c_C077182.string59));
                c_C07718.setY(c_C07718.field599(d2 - this.string50));
            }
        }
        catch (class_151 class_1512) {
            throw PanelBaseImpl.a(class_1512);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean charTyped(char c) {
        boolean bl;
        long l = PanelBaseImpl.c ^ 0x7E238DEBE153L;
        PanelBaseImpl c_C07718 = iterator;
        Iterator<PanelItemBaseImpl> iterator = c_C07718.string149().iterator();
        String[] stringArray = PanelBaseImpl.invoke55();
        block6: while (true) {
            Iterator<PanelItemBaseImpl> iterator2 = iterator;
            block7: while (true) {
                bl = iterator2.hasNext();
                do {
                    boolean bl2;
                    block9: {
                        PanelItemBaseImpl c_007646;
                        block10: {
                            if (!bl) return false;
                            c_007646 = (PanelItemBaseImpl)iterator.next();
                            try {
                                try {
                                    try {
                                        bl2 = c_007646.field97();
                                        if (stringArray == null) return bl2;
                                        if (stringArray == null) break block9;
                                    }
                                    catch (class_151 class_1512) {
                                        throw PanelBaseImpl.a(class_1512);
                                    }
                                    if (!bl2) break block10;
                                }
                                catch (class_151 class_1513) {
                                    throw PanelBaseImpl.a(class_1513);
                                }
                                iterator2 = iterator;
                                continue block7;
                            }
                            catch (class_151 class_1514) {
                                throw PanelBaseImpl.a(class_1514);
                            }
                        }
                        bl2 = c_007646.charTyped(c);
                    }
                    if (!bl2) continue block6;
                    bl = (2 ^ 3) != 0;
                } while (stringArray == null);
                break;
            }
            break;
        }
        return bl;
    }

    public PanelItemBaseImpl method17() {
        long l = c ^ 0x5217A5AD89EL;
        return this.string99;
    }

    public PanelItemBaseImpl V() {
        long l = c ^ 0x1835EEF6EDB6L;
        return this.field82;
    }

    public Scrollbar invoke46() {
        long l = c ^ 0x2A866D8514FAL;
        return this.string102;
    }

    public void method18(boolean bl) {
        boolean bl2;
        Animation animation;
        block10: {
            block11: {
                PanelBaseImpl c_C07718;
                PanelBaseImpl c_C077182;
                String[] stringArray;
                block8: {
                    boolean bl3;
                    block9: {
                        long l = c ^ 0x4E9B43A47282L;
                        stringArray = PanelBaseImpl.invoke55();
                        bl3 = bl;
                        c_C077182 = this;
                        try {
                            try {
                                c_C07718 = c_C077182;
                                if (stringArray == null) break block8;
                                if (c_C07718.field552 != bl3) break block9;
                            }
                            catch (class_151 class_1512) {
                                throw PanelBaseImpl.a(class_1512);
                            }
                            return;
                        }
                        catch (class_151 class_1513) {
                            throw PanelBaseImpl.a(class_1513);
                        }
                    }
                    c_C07718 = c_C077182;
                    c_C077182.field552 = bl3;
                }
                try {
                    try {
                        animation = c_C07718.field603;
                        bl2 = c_C077182.field552;
                        if (stringArray == null) break block10;
                        if (bl2) break block11;
                    }
                    catch (class_151 class_1514) {
                        throw PanelBaseImpl.a(class_1514);
                    }
                    bl2 = (3 & 5) != 0;
                    break block10;
                }
                catch (class_151 class_1515) {
                    throw PanelBaseImpl.a(class_1515);
                }
            }
            bl2 = false;
        }
        animation.setDirection(bl2).play();
    }

    public PanelItemBaseImpl field282(IFeature iReferenceable) {
        block9: {
            IReferenceable iReferenceable2;
            IReferenceable iReferenceable3;
            block8: {
                boolean bl;
                block6: {
                    String[] stringArray;
                    block7: {
                        long l = c ^ 0x42E67B2EB8EBL;
                        stringArray = PanelBaseImpl.invoke55();
                        PanelBaseImpl c_C07718 = iReferenceable3;
                        iReferenceable3 = iReferenceable;
                        iReferenceable = c_C07718;
                        try {
                            bl = iReferenceable3 instanceof Module;
                            if (stringArray == null) break block6;
                            if (!bl) break block7;
                        }
                        catch (class_151 class_1512) {
                            throw PanelBaseImpl.a(class_1512);
                        }
                        Module module = (Module)iReferenceable3;
                        return new RusherhackImpl23((PanelBase<?>)iReferenceable, module);
                    }
                    try {
                        iReferenceable2 = iReferenceable3;
                        if (stringArray == null) break block8;
                        bl = iReferenceable2 instanceof HudElement;
                    }
                    catch (class_151 class_1513) {
                        throw PanelBaseImpl.a(class_1513);
                    }
                }
                if (!bl) break block9;
                iReferenceable2 = iReferenceable3;
            }
            iReferenceable3 = (HudElement)iReferenceable2;
            return new RusherhackImpl27((PanelBase<?>)iReferenceable, (HudElement)iReferenceable3);
        }
        return null;
    }

    private double field599(double d) {
        float f;
        float f2;
        block4: {
            float f3;
            block5: {
                long l = c ^ 0x795B52B2774CL;
                String[] stringArray = PanelBaseImpl.invoke55();
                PanelBaseImpl c_C07718 = this;
                f2 = f3 = c_C07718.handler.getScale();
                try {
                    try {
                        f = 0.0f;
                        if (stringArray == null) break block4;
                        if (!(f2 <= f)) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw PanelBaseImpl.a(class_1512);
                    }
                    return d;
                }
                catch (class_151 class_1513) {
                    throw PanelBaseImpl.a(class_1513);
                }
            }
            f2 = Math.round(d * (double)f3);
            f = f3;
        }
        return f2 / f;
    }

    public boolean invoke108() {
        long l = c ^ 0x395C1E7CA1EFL;
        return this.field354;
    }

    @Override
    public JsonElement serialize() {
        Object object;
        block4: {
            block5: {
                long l = c ^ 0xF4DFBDBE4EAL;
                CallSite callSite = PanelBaseImpl.e("\u00c6", (long)491526107027229970L, (long)l);
                PanelBaseImpl c_C07718 = c_C077182;
                PanelBaseImpl c_C077182 = super.serialize();
                object = c_C077182;
                try {
                    try {
                        if (callSite == null) break block4;
                        if (!(object instanceof JsonObject)) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)PanelBaseImpl.e("\u00c6", (Object)class_1512, (long)494253501862228964L, (long)l);
                    }
                    long unused0 = 0x75560BE854B51AA8L ^ l;
                    PanelBaseImpl.e("\u00d4", (Object)((JsonObject)c_C077182), (Object)PanelBaseImpl.e("\u00c6", "opened", (long)498846351077553991L, (long)l), (Object)PanelBaseImpl.e("\u00c6", (boolean)PanelBaseImpl.e("\u00d4", (Object)c_C07718, (long)494342681089433642L, (long)l), (long)494836921670301256L, (long)l), (long)497132988197866059L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)PanelBaseImpl.e("\u00c6", (Object)class_1513, (long)494253501862228964L, (long)l);
                }
            }
            object = c_C077182;
        }
        return object;
    }

    private boolean field76(double d, double d2) {
        double d3;
        block41: {
            block42: {
                double d4;
                double d5;
                double d6;
                double d7;
                String[] stringArray;
                block39: {
                    block40: {
                        double d8;
                        PanelBaseImpl c_C07718;
                        block37: {
                            block38: {
                                double d9;
                                block35: {
                                    block36: {
                                        double d10;
                                        block33: {
                                            block34: {
                                                long l = c ^ 0x362E84B3AFF2L;
                                                stringArray = PanelBaseImpl.invoke55();
                                                c_C07718 = this;
                                                try {
                                                    try {
                                                        double d11 = d - c_C07718.getX();
                                                        d10 = d11 == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
                                                        if (stringArray == null) break block33;
                                                        if (d10 < 0) break block34;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw PanelBaseImpl.a(class_1512);
                                                    }
                                                    d10 = 3 >> 1;
                                                    break block33;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw PanelBaseImpl.a(class_1513);
                                                }
                                            }
                                            d10 = 0.0;
                                        }
                                        d7 = d10;
                                        try {
                                            try {
                                                double d12 = d - (c_C07718.getX() + c_C07718.getWidth());
                                                d9 = d12 == 0.0 ? 0 : (d12 < 0.0 ? -1 : 1);
                                                if (stringArray == null) break block35;
                                                if (d9 > 0) break block36;
                                            }
                                            catch (class_151 class_1514) {
                                                throw PanelBaseImpl.a(class_1514);
                                            }
                                            d9 = 2 ^ 3;
                                            break block35;
                                        }
                                        catch (class_151 class_1515) {
                                            throw PanelBaseImpl.a(class_1515);
                                        }
                                    }
                                    d9 = 0.0;
                                }
                                d6 = d9;
                                try {
                                    try {
                                        double d13 = d2 - c_C07718.getY();
                                        d8 = d13 == 0.0 ? 0 : (d13 > 0.0 ? 1 : -1);
                                        if (stringArray == null) break block37;
                                        if (d8 < 0) break block38;
                                    }
                                    catch (class_151 class_1516) {
                                        throw PanelBaseImpl.a(class_1516);
                                    }
                                    d8 = 3 & 5;
                                    break block37;
                                }
                                catch (class_151 class_1517) {
                                    throw PanelBaseImpl.a(class_1517);
                                }
                            }
                            d8 = 0.0;
                        }
                        d5 = d8;
                        try {
                            try {
                                double d14 = d2 - (c_C07718.getY() + 12.0);
                                d4 = d14 == 0.0 ? 0 : (d14 < 0.0 ? -1 : 1);
                                if (stringArray == null) break block39;
                                if (d4 > 0) break block40;
                            }
                            catch (class_151 class_1518) {
                                throw PanelBaseImpl.a(class_1518);
                            }
                            d4 = 4 ^ 5;
                            break block39;
                        }
                        catch (class_151 class_1519) {
                            throw PanelBaseImpl.a(class_1519);
                        }
                    }
                    d4 = 0.0;
                }
                double d15 = d4;
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                d3 = d7;
                                                if (stringArray == null) break block41;
                                                if (d3 == false) break block42;
                                            }
                                            catch (class_151 class_15110) {
                                                throw PanelBaseImpl.a(class_15110);
                                            }
                                            d3 = d6;
                                            if (stringArray == null) break block41;
                                        }
                                        catch (class_151 class_15111) {
                                            throw PanelBaseImpl.a(class_15111);
                                        }
                                        if (d3 == false) break block42;
                                    }
                                    catch (class_151 class_15112) {
                                        throw PanelBaseImpl.a(class_15112);
                                    }
                                    d3 = d5;
                                    if (stringArray == null) break block41;
                                }
                                catch (class_151 class_15113) {
                                    throw PanelBaseImpl.a(class_15113);
                                }
                                if (d3 == false) break block42;
                            }
                            catch (class_151 class_15114) {
                                throw PanelBaseImpl.a(class_15114);
                            }
                            d3 = d15;
                            if (stringArray == null) break block41;
                        }
                        catch (class_151 class_15115) {
                            throw PanelBaseImpl.a(class_15115);
                        }
                        if (d3 != false) {
                        }
                        break block42;
                    }
                    catch (class_151 class_15116) {
                        throw PanelBaseImpl.a(class_15116);
                    }
                    return (5 >> 2) != 0;
                }
                catch (class_151 class_15117) {
                    throw PanelBaseImpl.a(class_15117);
                }
            }
            d3 = 0.0;
        }
        return (boolean)d3;
    }

    public static void invoke85(String[] stringArray) {
        field291 = stringArray;
    }

    public static String[] invoke55() {
        return field291;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static String b(byte[] byArray) {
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

    private static String b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3735;
        if (k[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])PanelBaseImpl.l.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    PanelBaseImpl.l.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/PanelBaseImpl", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = j[n2].getBytes("ISO-8859-1");
            PanelBaseImpl.k[n2] = PanelBaseImpl.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return k[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = PanelBaseImpl.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/PanelBaseImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x64B3;
        if (o[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = PanelBaseImpl.n[n2];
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
                throw new RuntimeException("org/rusherhack/client/impl/PanelBaseImpl", exception);
            }
            long l4 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[2] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            PanelBaseImpl.o[n2] = l4;
        }
        return o[n2];
    }

    private static long c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = PanelBaseImpl.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/PanelBaseImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (t[n3] != null) {
            return n3;
        }
        Object object = s[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 61;
            case 1 -> 39;
            case 2 -> 11;
            case 3 -> 12;
            case 4 -> 28;
            case 5 -> 20;
            case 6 -> 31;
            case 7 -> 10;
            case 8 -> 49;
            case 9 -> 58;
            case 10 -> 55;
            case 11 -> 9;
            case 12 -> 40;
            case 13 -> 60;
            case 14 -> 43;
            case 15 -> 21;
            case 16 -> 15;
            case 17 -> 33;
            case 18 -> 26;
            case 19 -> 50;
            case 20 -> 62;
            case 21 -> 17;
            case 22 -> 8;
            case 23 -> 63;
            case 24 -> 4;
            case 25 -> 27;
            case 26 -> 25;
            case 27 -> 36;
            case 28 -> 0;
            case 29 -> 32;
            case 30 -> 2;
            case 31 -> 53;
            case 32 -> 59;
            case 33 -> 54;
            case 34 -> 6;
            case 35 -> 29;
            case 36 -> 45;
            case 37 -> 52;
            case 38 -> 1;
            case 39 -> 19;
            case 40 -> 51;
            case 41 -> 3;
            case 42 -> 44;
            case 43 -> 47;
            case 44 -> 16;
            case 45 -> 5;
            case 46 -> 24;
            case 47 -> 42;
            case 48 -> 46;
            case 49 -> 30;
            case 50 -> 14;
            case 51 -> 57;
            case 52 -> 41;
            case 53 -> 38;
            case 54 -> 23;
            case 55 -> 34;
            case 56 -> 7;
            case 57 -> 37;
            case 58 -> 22;
            case 59 -> 13;
            case 60 -> 48;
            case 61 -> 35;
            case 62 -> 18;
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
        PanelBaseImpl.t[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = s;
        s[0] = "NokLhwRui\u0010rcBv\"\u0001upD3\u007f\u0007nvHskLIgUie\f}";
        objectArray[1] = "\u001dJPul\u0017\u0016EA:\r\u0019\u001dNE`";
        objectArray[2] = "\n_\u0007\u0010\u0003i\u0001P\u0016_`d\u0014V";
        objectArray[3] = Double.TYPE;
        PanelBaseImpl.t[3] = "java/lang/Double";
        objectArray[4] = "~_;WhhbE9\u000br|rFr\u001avttC(WspaAr\u053d";
        objectArray[5] = "\n5/@y\u001b\u0016/-\u001cc\u000f\u0006,f\rd\u001c\u0000i;\u000b\u007f\u001a\f)/@E\u001b\b%-\u001cX\u000b\u00113!\u0000l";
        objectArray[6] = "D\bGY7\tX\u0012E\u0005-\u001dH\u0011\u000e\u0014)\u0015N\u0014TY,\u0011[\u0016\u000e\u0087";
        objectArray[7] = "\u0007Y\u0003F4r\fV\u0012\tSp\u0019]\u0012Bh";
        objectArray[8] = Integer.TYPE;
        PanelBaseImpl.t[8] = "java/lang/Integer";
        objectArray[9] = "2\t\b8\u001be.\u0013\nd\u0001q>\u0010Au\u0005y8\u0015\u001b8\u0000}-\u0017A\u014b";
        objectArray[10] = "\u00153G\u0015x\u0017\t)EIb\u0003\u0019*\u000eXe\u0010\u001foF^k\u0016\u000f3E\u0015C$\u001f TNx\u0007";
        objectArray[11] = "\u0016MFN(U\nWD\u00122A\u001aT\u000f\u00036I\u001cQUN;P\u0010\u0011T\tte\u0015ZL\u00054T1^O\u00046E\u000b}@\u0013?";
        objectArray[12] = "cf\u001e\rkt\u007f|\u001cQq`o\u007fW@uhiz\r\rxqe:\fJ7D`q\u0014FwuNu\nF";
        objectArray[13] = Boolean.TYPE;
        PanelBaseImpl.t[13] = "java/lang/Boolean";
        objectArray[14] = "H]+;\u001a}TG)g\u0000iDDbv\u0004aBA8;\txN\u00019|FxFA)yFXFA)y*iTJ";
        objectArray[15] = ">w6|Ab\"m4 [v2n\u007f1_~4k%|Rg8+$;\u001dg0k4>\u001dG0k4>{v?a=7AU0v4";
        objectArray[16] = "G\u000fGj!<2/Le0sO7_b9:'";
        objectArray[17] = "%7suLt%7d)@{?|d7@n8\r6n\u0010";
        objectArray[18] = "I^\u0019<{\u0019EV\u0018w2\u0011Y^\u001a<V\u0005E_1~y\u001bO_\u0000";
        objectArray[19] = "\u0019\u000foG\u0003kl/dH\u0012$\u00117wO\u001bmy";
        objectArray[20] = Void.TYPE;
        PanelBaseImpl.t[20] = "java/lang/Void";
        objectArray[21] = "A'\u0014;(^_/\u000etJBX2";
        objectArray[22] = "ys`\u0006\u0011\u0013g{zIY\u0013}qb\u000eP\b=Bd\u0002[\u000fpsb\u0002";
        objectArray[23] = "\u0019MO8\u000b\u0014\u0005WMd\u0011\u0000\u0015T\u0006u\u0016\u0013\u0013\u0011Ix\u0010\f\u0017KAy\u0017O7QA{\u0018\u0015\u001fPF";
        objectArray[24] = "=\u001d/\rqb#\u00155B\u0016c2\u000e8\u00180e";
        objectArray[25] = "~qC>\u0003\u0006bkAb\u0019\u0012rh\ns\u001e\u0001t-M~\u0005\u0016ceEs\u0014\u0000?Jjq\u001c\u0016u";
        objectArray[26] = "\r5=\u0002)v\u0006:,MTn\u0015=%\u0004";
        objectArray[27] = "S.i:\n\u007fO4kf\u0010k_7 w\u0014cY2z:\u0011gL0 \u0501";
        objectArray[28] = "#Ed\u001cN)(JuS\"*&Hw\u001c\u000e";
        objectArray[29] = "\"\u000f\u001eO%\r>\u0015\u001c\u0013?\u0019.\u0016W\u00028\n(S\u001b\b9\u001cc?\u0010\u000f35,\u0013\u0018\u00062\n\u000f\u001c\n\u0004";
        objectArray[30] = "YB\u000fmP=UJ\u000e&\u00195IB\fm}!UC-!]7YY";
        objectArray[31] = Character.TYPE;
        PanelBaseImpl.t[31] = "java/lang/Character";
        objectArray[32] = "3X&SR\u000e/B$\u000fH\u001a?Ao\u001eL\u00129D5SA\u000b5\u00044\tI\u0017/\u0004.\u001fJ\u001e?^2Sp\u0017=S$\u000fm\u001e/Y \u001aE";
        objectArray[33] = "`=)*Kv|'+vQbl$`gUjj!:*Xsfa;m\u0017sn!+h\u0017J_. aUJ{*#";
        objectArray[34] = ")V#\u0017\u0006.5L!K\u001c:%OjZ\u001b)#\n%W\u001d6'P-V\u001au\u0003E7P\u001a<";
        objectArray[35] = "G\u000e3v ;[\u00141*:/K\u0017z;>'M\u0012 v3>AR!,;\"[R;:8+K\b'v\u0001-Z\u0013840/Z";
        objectArray[36] = "\u0000fuuG6\u001c|w)]\"\f\u007f<8Y*\nzfuT3\u0006:`>['\nf<=Z-\u001b:[\u001dZ-\u001bFw5Q&\u001dq`";
        objectArray[37] = "HwW4?>TmUh%*Dn\u001ey\"9B+En$'T+ds .U";
        objectArray[38] = "\u0004\tV\u001d2]\u0018\u0013TA(I\b\u0010\u001fP/Z\u000eUBV4\\\u0002\u0015V\u001d\u0002G\u0004\u0017TR.{\u000e\u000fEZ.O";
        objectArray[39] = "K\u007f\u0019\rtIWe\u001bQn]GfP@iNA#\u000bWoPW#=LjSVX\nJjO";
        objectArray[40] = "f^kk\u0000&{K3IA+cM";
        objectArray[41] = Float.TYPE;
        PanelBaseImpl.t[41] = "java/lang/Float";
        objectArray[42] = "\n\u0010\tby7\u0016\n\u000b>c#\u0006\t@/g+\u0000\f\u001abj2\fL\u001c)e&\u0000\u0010@\u0005Y'\u000b\u0006\u000b>n0W&";
        objectArray[43] = "nJ\u007fM3MrP}\u0011)YbS6\u0000-QdVlM Hh\u0016j\u0006/\\dJ61$Ve]j .Vu]`\u0017";
        objectArray[44] = "Z3\u000biBCX-B\nIXG(\u0014tP\u001eS\u0012\u0018&KG";
        objectArray[45] = "Q^|\u00057ZS@5f<ALEc\u0018%\u0007X";
        objectArray[46] = "dA?E\"KoN.\nJKaA=";
        objectArray[47] = "f6zD\u0002\u0001z,x\u0018\u0018\u0015j/3\t\u001c\u001dl*iD\u0011\u0004`jo\u000f\u001e\u0010l63##\u0017`7n\u0005\u0002\u0015k(x";
        objectArray[48] = Long.TYPE;
        PanelBaseImpl.t[48] = "java/lang/Long";
        objectArray[49] = "\u0005aO\\#\u0018\u0019{M\u00009\f\tx\u0006\u0011=\u0004\u000f}\\\\0\u001d\u0003=]\u001b\u007f\u0019\u0002vE\u0017\u007f9\u0002vE\u0017\u0013\f\u0019v";
        objectArray[50] = "/x_;k\u00151pEt\u0006\u000f(iH($\u0014*k";
        objectArray[51] = "E\u0000{Q\u0018G[\ba\u001ePGA\u0002yYY\\\u0001'x^UFF\u000ec";
        objectArray[52] = "Qm:Z<`Ad>R\u0005m\\}\fT~zUh1slg\\\u0001!V}2L9<\u0004;81";
        objectArray[53] = "-4e>x'z*ojBvj\u0016|>-xp<iWs-t*?l#)*;\u0006";
        objectArray[54] = "\u0010y~=\u0016\u0013Ggti,LAk]9MLLk\u001dnIC\u0011x\"i]ZL\u0017";
        objectArray[55] = "\u0012Au\u0015\u001f)T\u0003~\u0011g)\u0007\u0001E\u0007\u001d'\f\u0012A\u001a\u000b:\n}\u007f\u0018\u001fv\u0017EbJY|jG{\u001bZ)U@o\u0002\u0007F";
        objectArray[56] = "$&6Dz2-&3CA!5$1R-Yf:*\u0002.fa.3_Ahf::\u0006z8bd+?";
        objectArray[57] = "6v\u0018:5\u0005b;\u001d\"P\u001e5x59*\b3x\u0018?6ei>\u001c(i^9:B9P\u000b*e\u001b=0_g`\u0003X";
        objectArray[58] = "JFqROQ\u0015D~\u0000)BOEj\u0001@NvKj\u0011D(\u0019\u0018k\u001c\u0010\u0013I\u001c5\r)";
        objectArray[59] = "/nqd8pj8tfGe/>k'?p/:k76\u0019.<<e$~e/sbGb6ldc's:'`\\<rdnn;wa+i\r";
        objectArray[60] = "\rT{;zHZJqo@\u047b1Vqky\u0003_Sq;/x\\U\u007f+8\u0004WS{/@";
        objectArray[61] = "\u001e]w\bc\u0002X\u001f|\f\u001b\u0001\u001c\bc=g\u0017\u0007\u0007sfz\u000e\u001eQa^g\\X[\u001c\\~\r[\u000e#[j\u0014\u0006a&\u0003{P\t^!\u0017b\rf\\f\u0016\u007f\u0015\u0019\u0000-\u0000rm\\\u0004|[tR[\u0010e\u0006\u001b";
        objectArray[62] = "s3\u000b,R\r$-\u0001xh\u0574O0\u0010 \u0019\u0000q/\u00144U=";
        objectArray[63] = "v\n\"4j\u00003\u0000g<\u001b\u000f/\u0012d>P\u000e)\u0004|>wjr\n\u007fntUu\u001ef3\u001bP-\u000f\"<$W9\u0016\u007fS&\u00108\u000bg,z[.\u0006\u001fb!\u000f8V$2%Q)o";
        objectArray[64] = "bp\u000f\u001d&y\"n\u001bq\u051c\u0001i$\u001a\u0001$:9 D\u0010\u001d";
        objectArray[65] = "pB\u0016\u0014\r9;QY\u0013n2bSD@\u0014^pB\u0016\u0014\r9;QY\u0013n";
        objectArray[66] = "#:\u000e~\u001b\u007f<>\u001a2&;#'\fqK\u0000 B\u0005pY|3&\u0004`GqNsQjVxu#U4GA";
        objectArray[67] = "\u0018PrUOp\u0012\u000brX$hS%mQAdN\u0014I[ZdR\u0005e<\u0014m\u0017\u00065\r\u001amN\u000b\t\u0006Ai\u0015\u00076\u0001UpHh3YD4GW4M]i(Y3YT0\u0013\t7\u0007E\t";
        objectArray[68] = ")0\u0018\u0001K:v2\u0017S-=\"0\u001aRj-Ke]Z]zp5Y\u0004LC)0\u0018\u0001K:v2\u0017S-";
        objectArray[69] = "\u000f\bns.@\u0013]<g\u0017\u0012\t\u000e|Ez\u0015\u000f\u000eeps\u0013s]f\u007f*\u0011LZrfw~I\u0002c\"xAN\u0016z\u007f\u0017D\u0016\u0007>p(C\u0002\u001ec\u001f-\u001b\u0013Zl *\u000f\n\u0007\u0003\"m\u000e\u0017\u001f|~&\u0018\u001agnpp\u0007\u000b\u001bevt\u0003s";
        objectArray[70] = "^\u001awn Q\u001b\u00102fQ\u01cc`E/ilT_B;p1;Z\u001a*4>\u0004]\u000e3iQ\u0005\u0005B-x;@\u000f\u0007%\t";
        objectArray[71] = "\u0014@U\u0012D\u0003\u001a@\f\u001fxIIX;|BWD\u0019\u0005CEC]Dj\u0011\u0017U]\\\u0016\u001a\u0011QY$";
        objectArray[72] = "{0`^ctge2JZ&}6rh7!{6k]>'\u0007ehRg%8b|K:J=:m\u000f5u:.tRZpb?0]ewv&m2`/gbb\rg;~?\rI9qn`mX5:j_0H*.\u007f l\u0003<#\u0007bwB>2x><T3Jj0jK\"6a6nOZ";
        objectArray[73] = "\u001b\u0013\u001cl<\u0017\rB[g\u0005I\u001b\u001cHohSr\u0010\u001dmfG\u0014\u0000Gz:";
        objectArray[74] = ".X;%\"kyF1q\u0018\u02fe\u0012\u0007b)hb)Wfwy";
        objectArray[75] = "%03{[Dr.9/a\u001bt\"\u000fs\r\by^jw\u0001Ivamc\u0018\u0014\u0019";
        objectArray[76] = "\u000b86(aw\u0018w21\u0006`\u00112\u001d zb\u0017:X4tv\u0017-7';r\u000eJ";
        objectArray[77] = "\u001bx\u00124\u001f}Lf\u0018`%\u0463''K8Ut\u001cwOfDM";
        objectArray[78] = "FQ~K\f\u0019Z\u0014r\u0001u\u0011K\u001ds1LL\u0019RhV\u0012FB\f\u000f";
        objectArray[79] = "B\ndXvw\u0002\twT\u0019wZ\nB_xtF\u0015c~~\u007f=\u001fvS`wA\u0014pWd\u000f";
        objectArray[80] = "\u000bG\tH\u0012CXG\u000eDwAS]5T\u0014\u001f[\u0004UE\u0018T_;NLLM\r[_@\u0007I2@V\u0014\u001e\u001bRQZ_\u001a$";
        objectArray[81] = "{UE6%E>_\u0000>TU(V\u0014<./9N\u0006-8\u0012}Q\u0000 T\u0015 PE>k\u00124I\u0018QnJ%\r\u0017ni^<Px<;H<H\u00047=L80";
        objectArray[82] = "\u00104e\u0014H#G*o@r\u0486,dc@\u0015bF!i\u0005\u001d";
        objectArray[83] = "F<*\u001d~5\u0011\" IDlz9q\u0005?y\u001d.0\t!\u0005\u0011j8\u000f8b\u0006+4\u0011D";
        objectArray[84] = "$Bh\u001d$e-Bm\u001a\u001fa1GH\u0007zc\\K~\tq4!Ev\u0001r\u000e";
        objectArray[85] = "}I\u0019\n\u007f\u001ea\f\u0015@\u0006\u0010t\u000e.\u001dv\f\u001dDR\u0015vI&\u0014VKgp";
        objectArray[86] = "\u000b5-\"/i\\+'v\u0015\u02357dt&u;L*71wY\t>s,d3L46$\u0015";
        objectArray[87] = "'P|\u00184~gSo\u0014[}3Iz\u000f<|\u0012Oqtac8\u0015nKfw!H\u0001N>feG>I*\u007f8(;\u0011;;7\u0017<\u0005\"fX\u0012d\u0014fig\u0015p\r;\u00065Gf\r#z>Ab\t[";
        objectArray[88] = "\u0001$e\u001a\u000eh\b$`\u001d5y\u0014&t\u001d5n\u0016:`\u0019Ie\u0010>da";
        objectArray[89] = "\u007feD)ED+(A1 K|k%qED,x\u001avQ]q\u0017";
        objectArray[90] = "\u0011/\u0019uK>F1\u0013!q\u041f-\u007f\u001f!\u0016\u007fG:\u0015d\u001e";
        objectArray[91] = "lsv}#\b;m|)\u0019Y+]rjtB=q\u0015.|Xmr*)hA0\u001d/qy\u0005?\"(e`XP,/qi\u0001k|+/x8";
        objectArray[92] = "+\ro#jU|\u0013ewP\u044a\u0017\u0004ep-_jZ`*`";
        objectArray[93] = "t\u0007;w^*#\u00191#d\u0105HS=~YuwT)g\u0004\u001ar\f8#\u000b%u\u0018!~d+r\f('_{vR9\u001e";
        objectArray[94] = "(_*-\u0018/rK&e&?&]\u001a4E({\\\")\u0017nq!vlZ.+Fa'WkK";
        objectArray[95] = "\f/\u0019\b2WIy\u001c\nM_\u0010j\bJ5Y\u0012\u007f\u0019]\u0006Y\u0012q\u001f0pD\u0006r\u001dO,\u000f\u0010\u007fe\r7N\u0012n\u001aQ|X\u001f\u0016_U-\u0003\u0019)XA4^v+\u001f@)F\twTV$>";
        objectArray[96] = "JLT\u0007\u001c3\u0019LS\u000by.\u0014M\u000e\fyn\u0016PU\u000fFi\u0002I\b`\t>\u001c^R\u001d\u00076\u0014]h";
        objectArray[97] = "Up|d6a\u0002nv0\f*\u0004d~dh0\u001bs\u001fa5-\u0017~xv~ R\u001e";
        objectArray[98] = "h\u001fGC\u001ds?\u0001M\u0017'\u041eT\nO\u001b\u001e 3A\\T\u0019";
        objectArray[99] = "\u00013,f^\u007fV-&2d\u0181=luj\u0014v\u0006<q4\u0005OP2(v\u001c3[4,rd";
        objectArray[100] = "\u0015stAF\\Kv.\f|\\\nv'@\u0011!\u001fu)E\u0004]\u0014s-A|";
        objectArray[101] = "l:p$\u001aQ)05,k\u05b1Re(#VTmb<:\u000b;h:-~\u0004\u0004o.4#kV=84;\u0017];<0C";
        objectArray[102] = "zVj=]u:H~Q\t`<fs5\u001b`@\u0001!nYj'_+5\u0007\r";
        objectArray[103] = "'1Kw\rmt1L{ho\u007f+w*\rj#\"H-\u0019s~MMu\b7qrJa\u0011j\u001ew\u0012pUe!p\u0006i\b\n";
        objectArray[104] = "\u0006Ct{J\u000fXF.6p\t\nP)b\u0014r[O.;\u001fM\\[7fp\u001f\u000eM7~\f\u0014\bI3\u0006";
        objectArray[105] = "j\u0010+\u00152-eN*[C9\u000f\u0016+\u0013sh7\u000byUy\u0015n\u00140[>-sFvQC";
        objectArray[106] = "Y_\u0018\u001f:LX\u0011\u0018Y\u0002\u057bbT\u0019\u0017;\u0019\u000fUW\u0017}";
        objectArray[107] = "z\u000fc?)_{Acy\u0011\u04dcAF=mv@;S8`+";
        objectArray[108] = "beRMSEt4\u0015Fj\u0014fp&K\u0011\u0003oe\u001bl\u0003\u001ef\f\u000bI\u0012Kv4\u0016\u001bTA\u000b";
        objectArray[109] = "8A3X\u001a\u0006l\f6@\u007f\u0007-k6S\u000e\u00070\\R\u000bE\u0003&\ni[A]73";
        objectArray[110] = "LU}RZJSQi\u001eg\u0015]@bJ\u001b\u0013[-x\u001f\u0016\u000eXCdZ\u001aD!";
        objectArray[111] = "W\u001a@#\u000b1\u0000\u0004Jw1\u04e7kIY:Uy\u0014\u0015\u0012,X";
        objectArray[112] = "#]//P/cC;C\u018fW(\t:3Rlx\rd\"k:vT&;\u00171pP\"C";
        objectArray[113] = "\u0003\u0010<8\u001bGYP1`k*bT;j\u000b\u0019\u0019\u001ax}\t{";
        objectArray[114] = "\u0015\u001d@\rItAPE\u0015,l\u001f\u0006PoBf\u001a\rD\u000f\u0016+\u001f\u0015!";
        objectArray[115] = ",g=i\u000eJ&<=de\\q#\u001dk\fWq_=c^Z#?,o\u0015^\u001c";
        objectArray[116] = "5Y1%b[uG%I\u0382#>\r$9`\u0018n\tz(Y";
        objectArray[117] = "VL\u0016lE\u0005\u0001R\u001c8\u007f\u0260jN\u001c<FN\u0004K\u001cl\u00105";
        objectArray[118] = "f-Hk.#gcH-\u0016\u01c0]!A4ht6wI\"\u007f";
        objectArray[119] = "\u0012Rz\u0004Z\u0017VM|\t6R\tWixKX\u0000Mc\u0017X\u0017\u0004T\u0004";
        objectArray[120] = "'!\u0014\\+ul2[[HX\u0018\u0003n&Hi7{\u001c\u0006/\"$4\u001b";
        objectArray[121] = "o4+G\u0010Mn<?\u000fnTr\b!D\u000f_m;@\u000eTPyo{^P\u000ehV";
        objectArray[122] = "cOZQ\u001cj4QP\u0005&\u0475_\u001b\\X\u001b5`\u001cHAFZ";
        objectArray[123] = " \u000fzLW`~\n \u0001mr*\u001a\u001a\\\u000bq*\u001c\u0000\\\fr'\u001a@\u000b\b}z\t\u007f\f\u001cd'fzT\r (Y}@\u0014}G\\%QPrx[1H\r\u001d";
        objectArray[124] = "\u000fve\u00165SJ| \u001eDXJS?\u000f)C\\\u007fXK!Y\f|gL5@Q\u0013b\u0014$\u0004^,e\u0000=Y1\"b\u00144\u0000\nrfJ%9\u0000)=\u0001}\u0002P-c\u0010D";
        objectArray[125] = "\fC\u0000yZ\u001d[]\n-`\u03bc0\u001cYu\u0010\u0014\u000bL]+\u0001";
        objectArray[126] = "\u0017B\u007fV\u0015LRH:^dCNZ9\\>KMJ+J\tJ)\u001d'QYI\u0016\u001a3H\u0004&\u0013B\"\f\u000b\u0019\u0014V;Qd\u001bSW&I\u001bG\u0018A+1\tIN^:M\u0002OJZB";
        objectArray[127] = "L\u0017\u0019<\u000b%ZF^72tH\u0002o<Tg\u007f\u0013G7_aH\u0004!#\u000epK\u0006NeL{O~";
        objectArray[128] = "<Y?H\u001bb/\u0016;Q|q;B7R\u0018d=FQR\u001f6(\u00141C\u0013},+*JGd~K;F\f`AU`\u0017\u0005m<E N\u0019\r";
        objectArray[129] = "%Rf\u000bA\"+R?\u0006}|xJ\teGvu\u000b6Z@blVY";
        objectArray[130] = "+2\u000e\u0010]z=cI\u001bd+/'l\u001a\u0002(/![\rd8-6ZNZ$xdNw";
        objectArray[131] = "\b/Ok!\"\u001b`KrF5\b&AO/1\u000f<Q\n;?\u001b<Fe(p\u001f%!";
        objectArray[132] = "i\u000f\u000e>7ui\b\rbS!rP\u0002y\r&rJ\u0006\u0005(,-^Te9 fZk";
        objectArray[133] = "\u000bqmDiTN{(L\u0018UU}*\u007fiFXxPF#CJk0]#@\u0005\u0014a\u0019}N\f/1\u001d#_5";
        objectArray[134] = "\rrR\u0016\u0000\u0001ZlXB:\u020e1&T\u001f\u0007^\u000e!@\u0006Z";
        objectArray[135] = ".^v\b\u0013Y8\u000f1\u0003*\u0006;Z+\u0014*\n?R?R\u0014\u0015;Fs";
        objectArray[136] = "gbDpGy\"h\u0001x6\u0120Y6CrF*bfG,W\u0013";
        objectArray[137] = "\u007f\u000e1zy*(\u0010;.Cv.\u001b?i\"s'\u0001 ~Cvz\u001c,s$a1\u0011i\u0013r &\u0010k(\"$x\u0001R";
        objectArray[138] = "\f\u0011v6r+\bS/(H*W]H!,6\\!+28/I^wy.\"1";
        objectArray[139] = "\u007f\u0015#>'~:\u001ff6Vw,\u0001B(.y-p##&p9\u000f\u007fh0}AMd)2l>\u0011/??\u0014|\nn=.k Ax0V%{\u0015n`mu\u007fK\u007fY";
        objectArray[140] = "YnB\u001c`\u0014\u001cd\u0007\u0014\u0011\u010ag:E\u001eaG\\jA@p~";
        objectArray[141] = "Fi\u007f\u00106\u001aWh7\u000fKL%n$\u0014{\u001d\u001dsvRq`Dl?\\6XY>yVK";
        objectArray[142] = "\u0001\u0013J%yTV\r@qC\u0555=GL,~\u000b\u0002@X5#d\u0007\u0018Iq,[\u0000\fP,C";
        objectArray[143] = "\r{ojn\bZee>T\u01c91/iciW\u000e(}z4";
        objectArray[144] = ":ROP\u001a\u00054R\u0016]&OgJ >\u001cQj\u000b\u001f\u0001\u001bEsVpSISsN\fXOWw6";
        objectArray[145] = "J\r/L3F\u0005\\,\u0003\\CV\u001aNH=IR\u001cgy;H\\\u001c\u0016I7\u001d\u0002\u0005q\u0002$R\u0005f";
        objectArray[146] = "%'|\n\u001f\u0010`-9\u0002n\u0015v>\u0001\u0000\u000f\u0015{>A\\T\u001fk{z\fPAzB{\b\u000eGt}|\u001c\u0017\u001a\u001b";
        objectArray[147] = "\u0015\u001cgu\u001f\\B\u0002m!%\u04b8)C>yUU\u0012\u0013:'D";
        objectArray[148] = "%<J-T%{9\u0010`n7/)+;\u0014?&17>\u0000#/)pj\u000b8\u007f:Om\u001f!\"U";
        objectArray[149] = "jek/>\u0007!v$(]?QO\u0006[]\u001bz?cu:Pipd";
        objectArray[150] = "la>L]:'rqK>2zvU:t]*p\u007f\u0011F\"v;i\u001c>";
        objectArray[151] = ")IYLLH3F\u001e\u001d5?\u0002j!jo\"\u0004e:yxu)IYLLH3F\u001e\u001d";
        objectArray[152] = "7M:\u000bgg-B}Z\u001e\u001e\u0010zN)DZ7M:\u000bgg-B}Z";
        objectArray[153] = "F!(#\tOGo(e1\u015f}-!|O\u0018\u0016{)jX";
        objectArray[154] = "|\u0003Q\u001b\u0014(+\u001d[O.\u052e@\u0003@\u0013L} W\r\u0016T";
        objectArray[155] = "\u0013K&\u0005\u000bYDU,Q1\u04d7/]<\u0010JRDT<\u0015M";
        objectArray[156] = "\ts\u0011k+vWvK&\u0011d\u0003fq{wg\u0003`lx\u007fp\u0003f+,tkSu\u0014+`r\u000e\u001a\u0011sq6\u0001%\u0016ghkn Nv,dQ'Zoq\u000b";
        objectArray[157] = "3=\u0005\u007f-g==\\r\u00119n%k\u0011+3cdU.,'z9:";
        objectArray[158] = "p{2\u0016^T*o>^`Kz~\u0002\u000f\u0003S#x:\u0012Q\u0015)\u00053T\u0005[*>cP[J\u0013";
        objectArray[159] = ":DH@I\"-\u000fE\u0005)*;\u0001}Ec\"1\u0019YWOEgGQN\u0010~7C\u000f_)";
        objectArray[160] = "\u0017iD!\u001d\u001b@wNu'\u03cb+:]8CSTf\u0016.N";
        objectArray[161] = "]\u0003j4QY\n\u001d``k\u0141aSl`\f\u0018\u000b\u0016f%\u0004";
        objectArray[162] = "Ep\u0005v\u0013O\u001bu_;)YFpZs)\u0003\u0018|O2\u0012S\u001c\"^\u000b\u0013WB$P4\u0014C[y?1LR\u001fv\u00006XKB\u0019RdNKZeYbJO\"";
        objectArray[163] = "\\#1=m}U!<e\u0012wI/tkh}H%\fps&M4nz/zPJ~k/#Q+wi\"{.";
        objectArray[164] = "\u0001\u0012709\r[\u0006;x\u0007\u001b\u000e\u0000_2`\n\u000f\u0016{9\u0007\u0013\u0001\u001475?\u000eSR=He\u0016\u001dRa1:\u0014\u0012\u0000\u0007%h\u0015\u001b\u0014{.n\u0011\u001fl";
        Object[] objectArray2 = objectArray;
        objectArray[165] = "(N\u001cq\r-7J\b=0h\"L\u0005\u0000Bzx\t\u0006aKxuQym_t<N\u0005fYp86";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = PanelBaseImpl.e(l, l2);
            object = s[n];
            try {
                if (!(object instanceof String)) break block2;
                PanelBaseImpl.s[n] = clazz = Class.forName(t[n]);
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
        Field field = PanelBaseImpl.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = PanelBaseImpl.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = PanelBaseImpl.e(l, l2);
        Object object = s[n];
        if (object instanceof String) {
            String string = t[n];
            int n2 = string.indexOf(8);
            Class clazz = PanelBaseImpl.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PanelBaseImpl.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PanelBaseImpl.c(clazz3, string2, clazz2)) != null) {
                    PanelBaseImpl.s[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PanelBaseImpl.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PanelBaseImpl.s[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PanelBaseImpl.f(110588565646998L, 0L);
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
        Method method = PanelBaseImpl.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = PanelBaseImpl.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = PanelBaseImpl.e(l, l2);
        Object object = s[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = t[n];
                int n3 = string2.indexOf(8);
                clazz3 = PanelBaseImpl.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PanelBaseImpl.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PanelBaseImpl.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        PanelBaseImpl.s[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PanelBaseImpl.f(110588565646998L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PanelBaseImpl.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PanelBaseImpl.s[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PanelBaseImpl.f(110588565646998L, 0L);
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
            if (c == '\u00f6' || c == '\u00aa' || c == 'v' || c == 'Y') {
                field = PanelBaseImpl.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f6' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00aa' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'v' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = PanelBaseImpl.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = PanelBaseImpl.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/PanelBaseImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(PanelBaseImpl.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PanelBaseImpl.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(PanelBaseImpl.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
    private static <T> T e(Object... args) {
        return null;
    }
    private static <T> T get(Object... args) {
        return null;
    }
    private static <T> T has(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
}

