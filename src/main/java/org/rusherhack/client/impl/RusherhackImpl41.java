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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_310;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.impl.PanelItemBaseImpl;
import org.rusherhack.client.impl.BindSetting$2;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.RusherhackImpl48;
import org.rusherhack.client.impl.field434;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class RusherhackImpl41<T extends Setting<?>>
extends RusherhackImpl48 {
    private double invoke73;
    private long method42;
    private int invoke40;
    public final T field144;
    private boolean y;
    private static final long i;
    private static final long[] u;
    private static final Long[] v;
    private static final Map w;
    private static final Object[] P;
    private static final String[] Q;

    public T field613() {
        long l = i ^ 0x1CCA3598C279L;
        return this.field144;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void string79(double d, double d2) {
        block69: {
            boolean bl;
            block71: {
                block70: {
                    int n;
                    long l;
                    block60: {
                        RusherhackImpl41 c_A80DA6;
                        RusherhackImpl41 c_A80DA62;
                        block58: {
                            block57: {
                                double d3;
                                block68: {
                                    double d4;
                                    block66: {
                                        long l2;
                                        block67: {
                                            block61: {
                                                block62: {
                                                    double d5;
                                                    block65: {
                                                        block63: {
                                                            long l3;
                                                            block64: {
                                                                block59: {
                                                                    double d6;
                                                                    block56: {
                                                                        IFontRenderer iFontRenderer;
                                                                        l = i ^ 0x1ED885DC895EL;
                                                                        n = field434.field219();
                                                                        RusherhackImpl41 c_A80DA63 = c_A80DA62 = iFontRenderer2;
                                                                        IFontRenderer iFontRenderer2 = c_A80DA63.getPanel().getFontRenderer();
                                                                        CallSite callSite = RusherhackImpl41.k("\u00d1", (Object)c_A80DA63, (long)2878325602408513912L, (long)l);
                                                                        if (!((String)((Object)callSite)).isBlank()) {
                                                                            Object object;
                                                                            Object object2;
                                                                            reference var14_8;
                                                                            block54: {
                                                                                block55: {
                                                                                    double d7 = 2.0 + iFontRenderer2.getStringWidth((String)((Object)RusherhackImpl41.k("\u00d1", (Object)c_A80DA62, (long)2880722108150179091L, (long)l)));
                                                                                    var14_8 = c_A80DA62.getWidth() - iFontRenderer2.getStringWidth((String)((Object)callSite)) - 2.0;
                                                                                    try {
                                                                                        object = d7;                                                                                        object = var14_8 - 2.0;
                                                                                        if (n == 0) break block54;
                                                                                        if (!(object2 > object)) break block55;
                                                                                    }
                                                                                    catch (class_151 class_1512) {
                                                                                        throw (Throwable)RusherhackImpl41.k("\u00ce", (Object)class_1512, (long)2877881966435695235L, (long)l);
                                                                                    }
                                                                                    reference v4 = var14_8;
                                                                                    var14_8 = v4 + (d7 - v4);
                                                                                    var14_8 += 2.0;
                                                                                }
                                                                                object = var14_8;                                                                                object = iFontRenderer2.getStringWidth((String)((Object)callSite));
                                                                            }
                                                                            d4 = object2 + object;
                                                                            Object object3 = iFontRenderer2;
                                                                            iFontRenderer = object3;
                                                                            object3.drawString((String)((Object)callSite), (double)(var14_8 - RusherhackImpl41.k("\u00cb", (Object)c_A80DA62, (long)2878893849715830447L, (long)l)), 2.0, (int)((String)Color.LIGHT_GRAY.getRGB()));
                                                                        } else {
                                                                            d4 = 2.0 + iFontRenderer2.getStringWidth((String)((Object)RusherhackImpl41.k("\u00d1", (Object)c_A80DA62, (long)2880722108150179091L, (long)l)));
                                                                            iFontRenderer = iFontRenderer2;
                                                                        }
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    iFontRenderer.drawString((String)((Object)RusherhackImpl41.k("\u00d1", (Object)c_A80DA62, (long)2880722108150179091L, (long)l)), 2.0 - RusherhackImpl41.k("\u00cb", (Object)c_A80DA62, (long)2878893849715830447L, (long)l), 2.0, (int)((String)-1));
                                                                                    d6 = d4 - c_A80DA62.getWidth();                                                                                    d6 = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
                                                                                    if (n == 0) break block56;
                                                                                    if (d6 <= 0) break block57;
                                                                                }
                                                                                catch (class_151 class_1513) {
                                                                                    throw (Throwable)RusherhackImpl41.k("\u00ce", (Object)class_1513, (long)2877881966435695235L, (long)l);
                                                                                }
                                                                                c_A80DA6 = c_A80DA62;
                                                                                if (n == 0) break block58;
                                                                            }
                                                                            catch (class_151 class_1514) {
                                                                                throw (Throwable)RusherhackImpl41.k("\u00ce", (Object)class_1514, (long)2877881966435695235L, (long)l);
                                                                            }
                                                                            d6 = (double)c_A80DA6.isHovered(d, d2);
                                                                        }
                                                                        catch (class_151 class_1515) {
                                                                            throw (Throwable)RusherhackImpl41.k("\u00ce", (Object)class_1515, (long)2877881966435695235L, (long)l);
                                                                        }
                                                                    }
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                if (d6 == false) break block57;
                                                                                RusherhackImpl41 c_A80DA64 = c_A80DA62;
                                                                                RusherhackImpl41.k("\u00aa", (Object)c_A80DA64, (int)(RusherhackImpl41.k("\u00cb", (Object)c_A80DA64, (long)2881582299515441633L, (long)l) + (4 ^ 5)), (long)2881582299515441633L, (long)l);
                                                                                d3 = (double)RusherhackImpl41.k("\u00cb", (Object)c_A80DA64, (long)2881582299515441633L, (long)l) - (double)class_310.method_1551().method_47599() / 1.5;                                                                                d3 = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                                                                                if (n == 0) break block59;
                                                                            }
                                                                            catch (class_151 class_1516) {
                                                                                throw (Throwable)RusherhackImpl41.k("\u00ce", (Object)class_1516, (long)2877881966435695235L, (long)l);
                                                                            }
                                                                            if (d3 <= 0) break block60;
                                                                        }
                                                                        catch (class_151 class_1517) {
                                                                            throw (Throwable)RusherhackImpl41.k("\u00ce", (Object)class_1517, (long)2877881966435695235L, (long)l);
                                                                        }
                                                                        d3 = (double)RusherhackImpl41.k("\u00cb", (Object)c_A80DA62, (long)2881680960174480281L, (long)l);
                                                                    }
                                                                    catch (class_151 class_1518) {
                                                                        throw (Throwable)RusherhackImpl41.k("\u00ce", (Object)class_1518, (long)2877881966435695235L, (long)l);
                                                                    }
                                                                }
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        if (n == 0) break block61;
                                                                                        if (d3 == false) break block62;
                                                                                    }
                                                                                    catch (class_151 class_1519) {
                                                                                        throw (Throwable)RusherhackImpl41.k("\u00ce", (Object)class_1519, (long)2877881966435695235L, (long)l);
                                                                                    }
                                                                                    d5 = d4 - RusherhackImpl41.k("\u00cb", (Object)c_A80DA62, (long)2878893849715830447L, (long)l) - d4;                                                                                    d5 = d5 == 0.0 ? 0 : (d5 > 0.0 ? 1 : -1);
                                                                                    if (n == 0) break block63;
                                                                                }
                                                                                catch (class_151 class_15110) {
                                                                                    throw (Throwable)RusherhackImpl41.k("\u00ce", (Object)class_15110, (long)2877881966435695235L, (long)l);
                                                                                }
                                                                                if (d5 < 0) break block64;
                                                                            }
                                                                            catch (class_151 class_15111) {
                                                                                throw (Throwable)RusherhackImpl41.k("\u00ce", (Object)class_15111, (long)2877881966435695235L, (long)l);
                                                                            }
                                                                            long l4 = System.currentTimeMillis() - RusherhackImpl41.k("\u00cb", (Object)c_A80DA62, (long)2881235397550796882L, (long)l) - RusherhackImpl41.c("h", (int)23381, (long)(0x5485AC1FF504F597L ^ l));
                                                                            d5 = l4 == 0L ? 0 : (l4 < 0L ? -1 : 1);
                                                                            if (n == 0) break block63;
                                                                        }
                                                                        catch (class_151 class_15112) {
                                                                            throw (Throwable)RusherhackImpl41.k("\u00ce", (Object)class_15112, (long)2877881966435695235L, (long)l);
                                                                        }
                                                                        if (d5 <= 0) break block64;
                                                                    }
                                                                    catch (class_151 class_15113) {
                                                                        throw (Throwable)RusherhackImpl41.k("\u00ce", (Object)class_15113, (long)2877881966435695235L, (long)l);
                                                                    }
                                                                    RusherhackImpl41.k("\u00aa", (Object)c_A80DA62, (boolean)((3 >> 2)) != 0, (long)2881680960174480281L, (long)l);
                                                                }
                                                                catch (class_151 class_15114) {
                                                                    throw (Throwable)RusherhackImpl41.k("\u00ce", (Object)class_15114, (long)2877881966435695235L, (long)l);
                                                                }
                                                            }
                                                            d5 = (l3 = System.currentTimeMillis() - RusherhackImpl41.k("\u00cb", (Object)c_A80DA62, (long)2881235397550796882L, (long)l) - RusherhackImpl41.c("h", (int)12775, (long)(0x6670371C409D9F26L ^ l))) == 0L ? 0 : (l3 < 0L ? -1 : 1);
                                                        }
                                                        try {
                                                            try {
                                                                if (n == 0) break block65;
                                                                if (d5 <= 0) break block60;
                                                            }
                                                            catch (class_151 class_15115) {
                                                                throw (Throwable)RusherhackImpl41.k("\u00ce", (Object)class_15115, (long)2877881966435695235L, (long)l);
                                                            }
                                                            d5 = d4 - RusherhackImpl41.k("\u00cb", (Object)c_A80DA62, (long)2878893849715830447L, (long)l) - d4;                                                            d5 = d5 == 0.0 ? 0 : (d5 < 0.0 ? -1 : 1);
                                                        }
                                                        catch (class_151 class_15116) {
                                                            throw (Throwable)RusherhackImpl41.k("\u00ce", (Object)class_15116, (long)2877881966435695235L, (long)l);
                                                        }
                                                    }
                                                    try {
                                                        if (d5 < 0) {
                                                            RusherhackImpl41 c_A80DA65 = c_A80DA62;
                                                            RusherhackImpl41.k("\u00aa", (Object)c_A80DA65, (long)System.currentTimeMillis(), (long)2881235397550796882L, (long)l);
                                                            RusherhackImpl41.k("\u00aa", (Object)c_A80DA65, (double)(RusherhackImpl41.k("\u00cb", (Object)c_A80DA65, (long)2878893849715830447L, (long)l) - 1.0), (long)2878893849715830447L, (long)l);
                                                            return;
                                                        }
                                                        break block60;
                                                    }
                                                    catch (class_151 class_15117) {
                                                        throw (Throwable)RusherhackImpl41.k("\u00ce", (Object)class_15117, (long)2877881966435695235L, (long)l);
                                                    }
                                                }
                                                d3 = d4 + 4.0 - RusherhackImpl41.k("\u00cb", (Object)c_A80DA62, (long)2878893849715830447L, (long)l) - c_A80DA62.getWidth();                                                d3 = d3 == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1);
                                            }
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (n == 0) break block66;
                                                            if (d3 > 0) break block67;
                                                        }
                                                        catch (class_151 class_15118) {
                                                            throw (Throwable)RusherhackImpl41.k("\u00ce", (Object)class_15118, (long)2877881966435695235L, (long)l);
                                                        }
                                                        long l5 = System.currentTimeMillis() - RusherhackImpl41.k("\u00cb", (Object)c_A80DA62, (long)2881235397550796882L, (long)l) - RusherhackImpl41.c("h", (int)23949, (long)(0x39914D6DE543F34DL ^ l));
                                                        d3 = l5 == 0L ? 0 : (l5 < 0L ? -1 : 1);
                                                        if (n == 0) break block66;
                                                    }
                                                    catch (class_151 class_15119) {
                                                        throw (Throwable)RusherhackImpl41.k("\u00ce", (Object)class_15119, (long)2877881966435695235L, (long)l);
                                                    }
                                                    if (d3 <= 0) break block67;
                                                }
                                                catch (class_151 class_15120) {
                                                    throw (Throwable)RusherhackImpl41.k("\u00ce", (Object)class_15120, (long)2877881966435695235L, (long)l);
                                                }
                                                RusherhackImpl41.k("\u00aa", (Object)c_A80DA62, (3 & 5) != 0, (long)2881680960174480281L, (long)l);
                                            }
                                            catch (class_151 class_15121) {
                                                throw (Throwable)RusherhackImpl41.k("\u00ce", (Object)class_15121, (long)2877881966435695235L, (long)l);
                                            }
                                        }
                                        d3 = (l2 = System.currentTimeMillis() - RusherhackImpl41.k("\u00cb", (Object)c_A80DA62, (long)2881235397550796882L, (long)l) - RusherhackImpl41.c("h", (int)1035, (long)(0x380F6D7276BC2AC8L ^ l))) == 0L ? 0 : (l2 < 0L ? -1 : 1);
                                    }
                                    try {
                                        try {
                                            if (n == 0) break block68;
                                            if (d3 <= 0) break block60;
                                        }
                                        catch (class_151 class_15122) {
                                            throw (Throwable)RusherhackImpl41.k("\u00ce", (Object)class_15122, (long)2877881966435695235L, (long)l);
                                        }
                                        d3 = d4 - RusherhackImpl41.k("\u00cb", (Object)c_A80DA62, (long)2878893849715830447L, (long)l) + 4.0 - c_A80DA62.getWidth();                                        d3 = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                                    }
                                    catch (class_151 class_15123) {
                                        throw (Throwable)RusherhackImpl41.k("\u00ce", (Object)class_15123, (long)2877881966435695235L, (long)l);
                                    }
                                }
                                try {
                                    if (d3 > 0) {
                                        RusherhackImpl41 c_A80DA66 = c_A80DA62;
                                        RusherhackImpl41.k("\u00aa", (Object)c_A80DA66, (long)System.currentTimeMillis(), (long)2881235397550796882L, (long)l);
                                        RusherhackImpl41.k("\u00aa", (Object)c_A80DA66, (double)(RusherhackImpl41.k("\u00cb", (Object)c_A80DA66, (long)2878893849715830447L, (long)l) + 1.0), (long)2878893849715830447L, (long)l);
                                        return;
                                    }
                                    break block60;
                                }
                                catch (class_151 class_15124) {
                                    throw (Throwable)RusherhackImpl41.k("\u00ce", (Object)class_15124, (long)2877881966435695235L, (long)l);
                                }
                            }
                            c_A80DA6 = c_A80DA62;
                        }
                        RusherhackImpl41 c_A80DA67 = c_A80DA62;
                        RusherhackImpl41.k("\u00aa", (Object)c_A80DA67, (int)(3 >> 2), (long)2881582299515441633L, (long)l);
                        RusherhackImpl41.k("\u00aa", (Object)c_A80DA67, (double)0.0, (long)2878893849715830447L, (long)l);
                        RusherhackImpl41.k("\u00aa", (Object)c_A80DA6, (3 ^ 3) != 0, (long)2881680960174480281L, (long)l);
                    }
                    try {
                        try {
                            if (n != 0) break block69;
                            if (!Setting.string87()) break block70;
                        }
                        catch (class_151 class_15125) {
                            throw (Throwable)RusherhackImpl41.k("\u00ce", (Object)class_15125, (long)2877881966435695235L, (long)l);
                        }
                        bl = false;
                        break block71;
                    }
                    catch (class_151 class_15126) {
                        throw (Throwable)RusherhackImpl41.k("\u00ce", (Object)class_15126, (long)2877881966435695235L, (long)l);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    public String string103() {
        return "";
    }

    public RusherhackImpl41(PanelBase<?> panelBase, PanelItemBaseImpl c_007646, T object) {
        super(panelBase, c_007646, (IFeature)((Object)c_A80DA62));
        long l = i ^ 0x2ED72D6FE8A7L;
        RusherhackImpl41 c_A80DA6 = c_A80DA62;
        RusherhackImpl41<T> c_A80DA62 = object;
        object = c_A80DA6;
        int n = BindSetting$2.field219();
        Object object2 = object;
        ((RusherhackImpl41)object2).invoke40 = 2 & 5;
        ((RusherhackImpl41)object2).invoke73 = 0.0;
        ((RusherhackImpl41)object2).method42 = System.currentTimeMillis();
        ((RusherhackImpl41)object).field144 = c_A80DA62;
        ((RusherhackImpl48)object).string111(((Setting)((Object)c_A80DA62)).getSubSettings());
        int n2 = n;
        try {
            if (Setting.string140()) {
                BindSetting$2.invoke53(++n2);
            }
        }
        catch (class_151 class_1512) {
            throw RusherhackImpl41.f(class_1512);
        }
    }

    @Override
    public boolean field461() {
        return (3 >> 1) != 0;
    }

    @Override
    public String string124() {
        long l = i ^ 0x90D2779319BL;
        return ((Setting)this.field144).getDisplayName();
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 f(class_151 class_1512) {
        return class_1512;
    }

    private static long c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x934;
        if (v[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = u[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])w.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    w.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl41", exception);
            }
            long l4 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[2] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            RusherhackImpl41.v[n2] = l4;
        }
        return v[n2];
    }

    private static long c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = RusherhackImpl41.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl41" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (Q[n3] != null) {
            return n3;
        }
        Object object = P[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 6;
            case 1 -> 5;
            case 2 -> 49;
            case 3 -> 41;
            case 4 -> 11;
            case 5 -> 53;
            case 6 -> 48;
            case 7 -> 28;
            case 8 -> 23;
            case 9 -> 61;
            case 10 -> 42;
            case 11 -> 45;
            case 12 -> 2;
            case 13 -> 29;
            case 14 -> 0;
            case 15 -> 7;
            case 16 -> 52;
            case 17 -> 17;
            case 18 -> 55;
            case 19 -> 34;
            case 20 -> 51;
            case 21 -> 18;
            case 22 -> 12;
            case 23 -> 38;
            case 24 -> 20;
            case 25 -> 44;
            case 26 -> 25;
            case 27 -> 24;
            case 28 -> 62;
            case 29 -> 43;
            case 30 -> 8;
            case 31 -> 32;
            case 32 -> 37;
            case 33 -> 40;
            case 34 -> 19;
            case 35 -> 57;
            case 36 -> 4;
            case 37 -> 58;
            case 38 -> 36;
            case 39 -> 26;
            case 40 -> 21;
            case 41 -> 59;
            case 42 -> 27;
            case 43 -> 22;
            case 44 -> 63;
            case 45 -> 31;
            case 46 -> 14;
            case 47 -> 3;
            case 48 -> 54;
            case 49 -> 16;
            case 50 -> 9;
            case 51 -> 33;
            case 52 -> 35;
            case 53 -> 50;
            case 54 -> 15;
            case 55 -> 1;
            case 56 -> 30;
            case 57 -> 39;
            case 58 -> 10;
            case 59 -> 47;
            case 60 -> 46;
            case 61 -> 60;
            case 62 -> 56;
            default -> 13;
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
        RusherhackImpl41.Q[n3] = new String(cArray);
        return n3;
    }

    private static void i() {
        Object[] objectArray = P;
        P[0] = "$t7s\u0004X8n5/\u001eL(m~>\u0019_.(#8\u0002Y\"h7s%H?r93\u0011";
        objectArray[1] = Boolean.TYPE;
        RusherhackImpl41.Q[1] = "java/lang/Boolean";
        objectArray[2] = "p%G\u0018\u0016J{*VWk_i0T\u0014";
        objectArray[3] = Long.TYPE;
        RusherhackImpl41.Q[3] = "java/lang/Long";
        objectArray[4] = "[VH\u001b\u0010RE^RTrNBC";
        objectArray[5] = "q<PoRrm&R3Hf}%\u0019\"Ln{ CoIjn\"\u0019\u0450";
        objectArray[6] = Integer.TYPE;
        RusherhackImpl41.Q[6] = "java/lang/Integer";
        objectArray[7] = "7/xj|,+5z6f8;61'b0=3kjg4(11\u0551";
        objectArray[8] = Void.TYPE;
        RusherhackImpl41.Q[8] = "java/lang/Void";
        objectArray[9] = "z\"\u001a;\tdf8\u0018g\u0013pv;Sv\u0017xp>\t;\u0012|e<S\u0514";
        objectArray[10] = Double.TYPE;
        RusherhackImpl41.Q[10] = "java/lang/Double";
        objectArray[11] = "I\b^a\u0004uI\bI=\bzSCI#\boT2\u001bzX";
        objectArray[12] = "hq@T=\u0019c~Q\u001b@\u0001pyXR";
        objectArray[13] = "])2f',A30:=8Q0{+90W5!f4)[u !{)S50${\tS50$\u001c-W6\u0017)&<";
        objectArray[14] = "S\u0012\u0010z7\u0011O\b\u0012&-\u0005_\u000bY7)\rY\u000e\u0003z$\u0014UN\u0002=k\u0014]\u000e\u00128k4]\u000e\u00128\u0007\u0005O\u0005";
        objectArray[15] = ",/k\u00199k1:3;xf)<";
        objectArray[16] = "\f2\u000355q\u0010(\u0001i/e\u0000+Jx+m\u0006.\u00105&t\nn\u0016~)`\u00062J}(j\u0017n-](j\u0017\u0012\u0001u#a\u0011%\u0016";
        objectArray[17] = "\u0003\u001dW,%o\u0003\u001d@p)`\u0019V@n)u\u001e'\u00103x";
        objectArray[18] = "9i\u0019JK!%s\u001b\u0016Q55pP\u0007U=3u\nJP9&wP\u0139";
        objectArray[19] = "n7\u0005!@}r-\u0007}Zib.Ll^ad+\u0016!Sxhk\u0017f\u001cx`+\u0007c\u001cAQ$\fj^Au \u000f";
        objectArray[20] = "=z]6\u0003Y6uLybW=~H#";
        objectArray[21] = "\u0001a\u000byMt\u001b%]y6\u007f\u0006#?uLq\r0;hZl\u000b_Tt\faPd\u001adPjk`\u0005m\u000e}Q<\u0016r_\u0010";
        objectArray[22] = "zl9;\u001b\u00038a*%f\u03a5D52%^P~i!:\u000f";
        objectArray[23] = "\t99\u0001B7\u001a>wJ3;\u000f~g\u001d_\t^=:K\u0002^^l\u007f\u0014\\&R}n\u00153";
        objectArray[24] = "^c\u001a\u007fME\u001cn\ta0\u0015`:\u0016dS\u0005\u001bw@zQ{_c\u0011fN\u0000\u00125\u000fd0";
        objectArray[25] = "\u0012]14%\u0010\u000b\u001ev\n\u01b8rK^*p>\t\u0013\n26\\LIYxl0O\u0000Z-\n";
        objectArray[26] = "^\u001eHKvOM\u0019\u0006\u0000\u0007CXY\u0016Wkq\f\u0018K\t\u0007M\u000e\u001b\rAn^\tUF0";
        objectArray[27] = "V\u001c[FF\u007fLX\rF=wFKKmAa]D[6\rf\u0006S\u000f\rCvZX4\t\\\u007f\u0004O\u000eUO`U\"\u000bWY#Q\u0018WDFr<\u001eZNStD\u0012K_R\u001b\u0003CP\u000eP!_PO_=";
        objectArray[28] = ",\u0010h\u000f'\u0018+\u000bv\u0003F\u0265\u0017Ub\u001d(NoYs\f)!)R0T M*\u001b3\u0001F";
        objectArray[29] = "wh.W*\u000fn+ii\u0552m.k5\u00131\u0016v?-US";
        objectArray[30] = "i\u007f9Nge+r*P\u001a\u0479W).\u000ek`lg>R`[";
        objectArray[31] = "\u001b,\u001c\u0012\u0013'Y!\u000f\fn\u0191%*N\u0010P`G3\rW";
        objectArray[32] = "d\\\u0011m%\u001e;\u001a\u0011>\u0019\u000f8\u001f0k\u007f\r1cYsvY9\u0019\bnf\rU";
        objectArray[33] = "_\u0012iD#i\u0016\u000bd[M;\u001b\u0010}Y+,:\u000bbY\b1\u0002\u000efOMj\u0005P=Q)!\u0017\th4";
        objectArray[34] = "<5\bfQZ%vOXGU V\r2sU q\u0011>GC\\6\u001dgA\u0007e=\u0015eJ8";
        objectArray[35] = "9bWXtr !\u0010f\u03d6\u0010`aL\u001cok85TZ\r";
        objectArray[36] = "t\u0019\u0018\fg\tmZ_2q\u0006hm\u0001If\u000f}P&[{\u0006\u0014\u0011\u001d\boP/_\rTdk";
        objectArray[37] = "HQfC0COJxOQ\u0272s\u0014lQ?\u0015\u000b\u0018}@>z";
        objectArray[38] = "B\f!\u007fr\u0019YM,8\u000f\u0019F\b\u000bLEv\u0017\u001a)m`\u000e\u001b\u000b8l\u000f";
        objectArray[39] = "M\u0005\u001aU\u001e<LV\u0005B|\u0444p\u0006\r\f\u00158I\r\u0005\u000e\u001e\u0007N\u0006\\\u0002\u001akMO_W|";
        objectArray[40] = "iO\u0004\u001dy\tr\u000e\tZ\u0004\"Ax4=S)Z~%am\u001epK\t\u000ev_}\f";
        objectArray[41] = "<lgkx4~atu\u0005\u0435\u00020n+?of{|rj";
        objectArray[42] = "\u0002{\u001cOybSf\f\u001b\u0015w^v=\u0011sdig\u0015\u001axb^ps\u001c+wCq\u0017\u0006o!C\n";
        objectArray[43] = "1\u000b\t\u001d>)dWOBE40KoB)'=7\u000fB!c0\rSQ>2]";
        objectArray[44] = "\u0011gItBTSjZj?\u0273/=MvQ\u0005W1\\gP";
        objectArray[45] = "\f-+\u001a~1\f'#D\u0006<\u001b\u0007u^k'\r+\u0012\u001fg9X*(Ct&\tG-Abe\r}qR}4`~)C|?\u001b&}[:]";
        objectArray[46] = "cE\u0017zL\u0006!H\u0004d1I]\u001aFcKZ&B\u0012{\r";
        objectArray[47] = "g\f\u0004\u0015)-)\u001cX\u001e\u0012w,;Z\rtuWH\u0005\u0007ht,\u0010Q\u001f.\u0016";
        Object[] objectArray2 = objectArray;
        objectArray[48] = "o2\u0018) \u0003-?\u000b7]\u04afQd\u000fi,\u0006j*\u001f5'=";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl41.C(l, l2);
            object = P[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl41.P[n] = clazz = Class.forName(Q[n]);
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
        Field field = RusherhackImpl41.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl41.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = RusherhackImpl41.C(l, l2);
        Object object = P[n];
        if (object instanceof String) {
            String string = Q[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl41.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl41.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl41.o(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl41.P[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl41.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl41.P[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl41.D(1447668337685874L, 0L);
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
        Method method = RusherhackImpl41.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl41.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = RusherhackImpl41.C(l, l2);
        Object object = P[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = Q[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl41.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl41.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl41.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl41.P[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl41.D(1447668337685874L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl41.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl41.P[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl41.D(1447668337685874L, 0L);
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
            if (c == '\u00cb' || c == '\u00aa' || c == '\u00f4' || c == '\u00cf') {
                field = RusherhackImpl41.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cb' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00aa' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl41.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ce' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl41.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite k(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl41" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl41.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(RusherhackImpl41.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
    static <T> T k(Object... args) { return null; }
}

