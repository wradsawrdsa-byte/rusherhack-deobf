/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.hud;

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
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.HudElement$Alignment;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.RenderImpl3;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class ResizeableHudElement
extends HudElement {
    private double field476;
    private boolean field30;
    private double field65;
    public final NumberSetting<Double> scale;
    private double field631;
    private static final long c = RusherhackImpl47.a(-7240178898483248459L, 1807576047986650758L, MethodHandles.lookup().lookupClass()).a(239451225441706L);
    private static final String[] f;
    private static final String[] g;
    private static final Map m;
    private static final Object[] t;
    private static final String[] u;

    public ResizeableHudElement(String object) {
        long l = c ^ 0x41F014B1A371L;
        ResizeableHudElement resizeableHudElement = object2;
        Object object2 = object;
        Object object3 = object = resizeableHudElement;
        ((ResizeableHudElement)object).field30 = 5 >> 3;
        ((ResizeableHudElement)object3).field65 = 1.0;
        ((ResizeableHudElement)object3).field631 = 0.0;
        ((ResizeableHudElement)object).field476 = 0.0;
        Object object4 = object;
        long unused0 = 0x6896AE3908A66C3L ^ l;
        long unused1 = 0x6039B45707921CBBL ^ l;
        ((ResizeableHudElement)object).scale = new NumberSetting<Double>("Scale", RenderImpl3.field201("Scale"), 1.0, 0.25, 4.0).clampMin().incremental(0.01);
        Setting[] settingArray = new Setting[5 >> 2];
        settingArray[3 ^ 3] = ((ResizeableHudElement)object).scale;
        ResizeableHudElement.e("M", (Object)object, (Object)settingArray, (long)6773071691660528415L, (long)l);
    }

    @Override
    public double getScale() {
        long l = c ^ 0x5EA41153C8BL;
        return super.getScale() * (Double)this.scale.getValue();
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        int n2;
        block10: {
            ResizeableHudElement resizeableHudElement;
            int n3;
            block11: {
                long l = c ^ 0x74CD648C27E6L;
                int[] nArray = HudElement.invoke23();
                n3 = n;
                resizeableHudElement = this;
                try {
                    try {
                        try {
                            try {
                                n2 = n3;
                                if (nArray != null) break block10;
                                if (n2 == 0) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw ResizeableHudElement.a(class_1512);
                            }
                            n2 = resizeableHudElement.isHoveredOverIndicator(d, d2) ? 1 : 0;
                            if (nArray != null) break block10;
                        }
                        catch (class_151 class_1513) {
                            throw ResizeableHudElement.a(class_1513);
                        }
                        if (n2 != 0) {
                        }
                        break block11;
                    }
                    catch (class_151 class_1514) {
                        throw ResizeableHudElement.a(class_1514);
                    }
                    resizeableHudElement.field65 = (Double)resizeableHudElement.scale.getValue();
                    resizeableHudElement.field631 = d - resizeableHudElement.getStartX();
                    resizeableHudElement.field476 = d2 - resizeableHudElement.getStartY();
                    resizeableHudElement.field30 = (3 & 5) != 0;
                    return resizeableHudElement.field30;
                }
                catch (class_151 class_1515) {
                    throw ResizeableHudElement.a(class_1515);
                }
            }
            n2 = super.mouseClicked(d, d2, n3) ? 1 : 0;
        }
        return n2 != 0;
    }

    @Override
    public void render(RenderContext object, double d, double d2) {
        Object object2;
        block9: {
            block10: {
                long l = c ^ 0x4DA9D21E57D4L;
                int[] nArray = HudElement.invoke23();
                ResizeableHudElement resizeableHudElement = object3;
                Object object3 = object;
                object = resizeableHudElement;
                try {
                    try {
                        try {
                            try {
                                object2 = object;
                                if (nArray != null) break block9;
                                if (!((ResizeableHudElement)object2).isResizing()) break block10;
                            }
                            catch (class_151 class_1512) {
                                throw ResizeableHudElement.a(class_1512);
                            }
                            object2 = object;
                            if (nArray == null) {
                            }
                            break block9;
                        }
                        catch (class_151 class_1513) {
                            throw ResizeableHudElement.a(class_1513);
                        }
                        if (((HudElement)object2).getAlignment().equals((Object)HudElement$Alignment.TOP_LEFT)) break block10;
                    }
                    catch (class_151 class_1514) {
                        throw ResizeableHudElement.a(class_1514);
                    }
                    Object object4 = object;
                    ((HudElement)object4).correctPosition(((HudElement)object4).getAlignment(), HudElement$Alignment.TOP_LEFT);
                    ((HudElement)object4).alignment = HudElement$Alignment.TOP_LEFT;
                }
                catch (class_151 class_1515) {
                    throw ResizeableHudElement.a(class_1515);
                }
            }
            object2 = object;
        }
        super.render((RenderContext)object3, d, d2);
    }

    @Override
    public void mouseMoved(double d, double d2) {
        ResizeableHudElement resizeableHudElement;
        block3: {
            block4: {
                long l = c ^ 0x7FB3DA9EC03L;
                int[] nArray = HudElement.invoke23();
                try {
                    resizeableHudElement = this;
                    if (nArray != null) break block3;
                    if (resizeableHudElement.field30) {
                    }
                    break block4;
                }
                catch (class_151 class_1512) {
                    throw ResizeableHudElement.a(class_1512);
                }
                double d3 = d - this.getStartX() - this.field631;
                double d4 = d2 - this.getStartY() - this.field476;
                d3 = Math.min(d3 / this.getWidth(), d4 / this.getHeight());
                ResizeableHudElement resizeableHudElement2 = this;
                d3 = Math.max(resizeableHudElement2.field65 + d3, 0.25);
                boolean bl = (2 ^ 3) != 0;
                resizeableHudElement2.scale.setValue(d3, bl, bl);
            }
            resizeableHudElement = this;
        }
        super.mouseMoved(d, d2);
    }

    public boolean isHoveredOverIndicator(double d, double d2) {
        double d3;
        block17: {
            block18: {
                long l = c ^ 0x5DBE6DC633ACL;
                ResizeableHudElement resizeableHudElement = this;
                double d4 = this.getStartX() + resizeableHudElement.getScaledWidth() - 6.0;
                double d5 = resizeableHudElement.getStartY() + this.getScaledHeight() - 6.0;
                int[] nArray = HudElement.invoke23();
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                d3 = d == d4 ? 0 : (d > d4 ? 1 : -1);
                                                if (nArray != null) break block17;
                                                if (d3 < 0) break block18;
                                            }
                                            catch (class_151 class_1512) {
                                                throw ResizeableHudElement.a(class_1512);
                                            }
                                            double d6 = d - (d4 + 6.0);
                                            d3 = d6 == 0.0 ? 0 : (d6 < 0.0 ? -1 : 1);
                                            if (nArray != null) break block17;
                                        }
                                        catch (class_151 class_1513) {
                                            throw ResizeableHudElement.a(class_1513);
                                        }
                                        if (d3 > 0) break block18;
                                    }
                                    catch (class_151 class_1514) {
                                        throw ResizeableHudElement.a(class_1514);
                                    }
                                    d3 = d2 == d5 ? 0 : (d2 > d5 ? 1 : -1);
                                    if (nArray != null) break block17;
                                }
                                catch (class_151 class_1515) {
                                    throw ResizeableHudElement.a(class_1515);
                                }
                                if (d3 < 0) break block18;
                            }
                            catch (class_151 class_1516) {
                                throw ResizeableHudElement.a(class_1516);
                            }
                            double d7 = d2 - (d5 + 6.0);
                            d3 = d7 == 0.0 ? 0 : (d7 < 0.0 ? -1 : 1);
                            if (nArray != null) break block17;
                        }
                        catch (class_151 class_1517) {
                            throw ResizeableHudElement.a(class_1517);
                        }
                        if (d3 <= 0) {
                        }
                        break block18;
                    }
                    catch (class_151 class_1518) {
                        throw ResizeableHudElement.a(class_1518);
                    }
                    return (3 >> 1) != 0;
                }
                catch (class_151 class_1519) {
                    throw ResizeableHudElement.a(class_1519);
                }
            }
            d3 = 0.0;
        }
        return (boolean)d3;
    }

    @Override
    public boolean shouldUpdateAlignment() {
        boolean bl;
        block10: {
            block11: {
                long l = c ^ 0x44561AD84D8FL;
                int[] nArray = HudElement.invoke23();
                try {
                    try {
                        try {
                            try {
                                bl = super.shouldUpdateAlignment();
                                if (nArray != null) break block10;
                                if (bl) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw ResizeableHudElement.a(class_1512);
                            }
                            bl = this.isResizing();
                            if (nArray != null) break block10;
                        }
                        catch (class_151 class_1513) {
                            throw ResizeableHudElement.a(class_1513);
                        }
                        if (!bl) {
                        }
                        break block11;
                    }
                    catch (class_151 class_1514) {
                        throw ResizeableHudElement.a(class_1514);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1515) {
                    throw ResizeableHudElement.a(class_1515);
                }
            }
            bl = false;
        }
        return bl;
    }

    public boolean isResizing() {
        long l = c ^ 0x61571C1624A9L;
        return this.field30;
    }

    @Override
    public void mouseReleased(double d, double d2, int n) {
        ResizeableHudElement resizeableHudElement;
        int n2;
        block7: {
            ResizeableHudElement resizeableHudElement2;
            block8: {
                long l = c ^ 0x7CB0DE0ACF92L;
                int[] nArray = HudElement.invoke23();
                n2 = n;
                resizeableHudElement2 = this;
                try {
                    try {
                        try {
                            resizeableHudElement = resizeableHudElement2;
                            if (nArray != null) break block7;
                            if (!resizeableHudElement.field30) break block8;
                        }
                        catch (class_151 class_1512) {
                            throw ResizeableHudElement.a(class_1512);
                        }
                        if (n2 == 0) {
                        }
                        break block8;
                    }
                    catch (class_151 class_1513) {
                        throw ResizeableHudElement.a(class_1513);
                    }
                    resizeableHudElement2.field30 = (2 & 5) != 0;
                }
                catch (class_151 class_1514) {
                    throw ResizeableHudElement.a(class_1514);
                }
            }
            resizeableHudElement = resizeableHudElement2;
        }
        super.mouseReleased(d, d2, n2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        t = new Object[51];
        u = new String[51];
        ResizeableHudElement.k();
        m = new HashMap(13);
        long l = c ^ 0x65E9F16DEFECL;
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
        String[] stringArray = new String[2];
        int n = 0;
        String string = ":\u008a\u00b5\u0084s\u00f2\u00ecQ\u00a2\u0092#j\u00f2\u00e0\u00d8\u00a58\u0081\u0083\u001e\u00a5\u00b6~Mx\u00a1\u00dc\u009ad<Y\u0085\u00c3\u0094\u00c0\u00e1+\u00a4\u0087\u008d\u0093\u0090\\\u00ba\u00ca\u00cc\u0091f\u00a8\u000fU?\u00b1}P\u00f0E\u000b\u0098>s0\u008f\u00da4\u00eb\u0015\u0017\u00d7#\f:\u00dc";
        int n2 = ":\u008a\u00b5\u0084s\u00f2\u00ecQ\u00a2\u0092#j\u00f2\u00e0\u00d8\u00a58\u0081\u0083\u001e\u00a5\u00b6~Mx\u00a1\u00dc\u009ad<Y\u0085\u00c3\u0094\u00c0\u00e1+\u00a4\u0087\u008d\u0093\u0090\\\u00ba\u00ca\u00cc\u0091f\u00a8\u000fU?\u00b1}P\u00f0E\u000b\u0098>s0\u008f\u00da4\u00eb\u0015\u0017\u00d7#\f:\u00dc".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ResizeableHudElement.d(byArray3).intern();
            if ((n4 += n3) >= n2) {
                f = stringArray;
                g = new String[2];
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static String d(byte[] byArray) {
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x554B;
        if (g[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])m.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    m.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/api/feature/hud/ResizeableHudElement", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = f[n2].getBytes("ISO-8859-1");
            ResizeableHudElement.g[n2] = ResizeableHudElement.d(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return g[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ResizeableHudElement.b(n, l);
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
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/ResizeableHudElement" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int O(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (u[n3] != null) {
            return n3;
        }
        Object object = t[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 36;
            case 1 -> 7;
            case 2 -> 45;
            case 3 -> 16;
            case 4 -> 47;
            case 5 -> 46;
            case 6 -> 2;
            case 7 -> 49;
            case 8 -> 42;
            case 9 -> 54;
            case 10 -> 48;
            case 11 -> 63;
            case 12 -> 40;
            case 13 -> 60;
            case 14 -> 52;
            case 15 -> 14;
            case 16 -> 43;
            case 17 -> 53;
            case 18 -> 28;
            case 19 -> 17;
            case 20 -> 4;
            case 21 -> 12;
            case 22 -> 29;
            case 23 -> 51;
            case 24 -> 22;
            case 25 -> 38;
            case 26 -> 18;
            case 27 -> 44;
            case 28 -> 39;
            case 29 -> 32;
            case 30 -> 13;
            case 31 -> 19;
            case 32 -> 27;
            case 33 -> 31;
            case 34 -> 0;
            case 35 -> 33;
            case 36 -> 10;
            case 37 -> 1;
            case 38 -> 55;
            case 39 -> 34;
            case 40 -> 6;
            case 41 -> 37;
            case 42 -> 58;
            case 43 -> 25;
            case 44 -> 35;
            case 45 -> 56;
            case 46 -> 50;
            case 47 -> 41;
            case 48 -> 20;
            case 49 -> 15;
            case 50 -> 11;
            case 51 -> 23;
            case 52 -> 61;
            case 53 -> 62;
            case 54 -> 59;
            case 55 -> 30;
            case 56 -> 57;
            case 57 -> 5;
            case 58 -> 8;
            case 59 -> 9;
            case 60 -> 3;
            case 61 -> 26;
            case 62 -> 21;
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
        ResizeableHudElement.u[n3] = new String(cArray);
        return n3;
    }

    private static void k() {
        Object[] objectArray = t;
        t[0] = "\u001e-x/u\u0005\u00027zso\u0011\u001241bk\u0019\u00141k/f\u0000\u0018qjh)#\u0012>sdc5\u001d:rdi\u00043>ld";
        objectArray[1] = Double.TYPE;
        ResizeableHudElement.u[1] = "java/lang/Double";
        objectArray[2] = "e.JJM[y4H\u0016WOi7\u0003\u0007SGo2YJ^^crK\u0001^Z\u007f.HJW[nre\u0011[kf9@\u0001QZ";
        objectArray[3] = "^\t";
        objectArray[4] = "\fp$dS$\u0010j&8I0\u0000im)M8\u0006l7d@!\n,%/@%\u0016p&dI$\u0007,\u0011/R8\u0019g\"(M4+w'\u000fM4\u000eg->";
        objectArray[5] = ",\u0000Bw\u0014E,\u0000U+\u0018J6KU5\u0018_1:\u0007lH";
        objectArray[6] = Boolean.TYPE;
        ResizeableHudElement.u[6] = "java/lang/Boolean";
        objectArray[7] = "+Av\u0017\f\u00017[tK\u0016\u0015'X?Z\u0012\u001d!]e\u0017\u001f\u0004-\u001dw\\\u001f\u00001At\u0017\u0016\u0001 \u001dYL\u001a1(V|\\\u0010\u0000`r}P\u0019\u001a)V\u007fM";
        objectArray[8] = "`J\u0006XU[kE\u0017\u00174U`N\u0013M";
        objectArray[9] = Void.TYPE;
        ResizeableHudElement.u[9] = "java/lang/Void";
        objectArray[10] = "\u007f\u001al\u0014K\u0013c\u0000nHQ\u0007s\u0003%YV\u0014uFx_M\u0012y\u0006l\u0014j\u0003d\u001cbT^";
        objectArray[11] = ":AUOP]1ND\u0000:^%BOK";
        objectArray[12] = "lId7\u0012\u000epSfk\b\u001a`P-z\u000f\tf\u0015p|\u0014\u000fjUd7.\u000enYfk3\u001ewOjw\u0007";
        objectArray[13] = "\u0006\u0010%.ZG\r\u001f4a9J\u0018\u0019";
        objectArray[14] = "US\u0003\u0001N-II\u0001]T9YJJLP1_O\u0010\u0001](S\u000f\u0011F\u0012\u001dVD\tJR,x@\u0017J";
        objectArray[15] = "\bq[5Il\u0014kYiSx\u0004h\u0012xWp\u0002mH5Rt\u0017o\u0012i^w\u0003fN5\u051a";
        objectArray[16] = "0\u0017O[\rM;\u0018^\u0014pU(\u001fW]";
        objectArray[17] = "& 9;\nN::;g\u0010Z*9pv\u0017I,|8p\u0019O< ;;1},3*`\n^\n=0s\u0011\\< ?w\u0014^";
        objectArray[18] = "_\\\"1b-ve>+`qlq.(+`kb(mvfpd$-b-Wu97lmc+";
        objectArray[19] = "qR\u001a5^]mH\u0018iDI}KSx@A{N\t5MXw\u000e\u001b~M\\kR\u00185OGsM\u001cuH\u0006\u007fR\u001a5|D\u007fY\u0018i~MxE\u000f~BK{";
        objectArray[20] = "&DN0;Fy\f\u0004\r&I4m_d-I$vYl&D46\raxV1\u000eRgpYH";
        objectArray[21] = "\u0018\u0016#M\u0014I\u0011E`E+\u000bALeGl\u001b(\u0011t\u001bY\f\u0010Nr\u0013Vu\u0018\u0016#M\u0014I\u0011E`E+";
        objectArray[22] = "[d\u0017\u0012!\u0012\u000f&\u0007\nC\r\u001f!\u0013\u001c8`[%\u001a\u001bs\n\u0004d\u0002\tC\\\u000f#\b\u00032\f\u0006g\u001cx";
        objectArray[23] = "Mo-/W\u0011\u0010di;i\u001d\u001f|\t\"\r\u000f\u001f\u0000j2\t\u0011Bj5s\u0011\u0003r";
        objectArray[24] = "+n@0)\u0013srC2PM{h8m<\u0019hw\u00002:\u0011g\u000e\u00018aZc6^>iU\u001a7Te\"Q\"hRm-(";
        objectArray[25] = "I\u0018>]!XN\u001e?\u0016K\u01da \u0011}\u000e9\u000fP\u0003z\nu6JE*\u0015rFXB.YK";
        objectArray[26] = "\u0016>\u001d}\u0005dO \u001c%z\u0140/u\u0003m\u001c\"M~\u000ft\u0016\u001f";
        objectArray[27] = "\u001b#k+yLOa{3\u001bbaCQ\u0005Vpz\u001b;yvTDio;fL";
        objectArray[28] = "1\u0002Q\u00076\u0010i\u001eR\u0005ONi\u0012)Z#\u001ar\u001b\u0011\u0005%\u0012}b\u0010\u000f~YyZO\tvV\u0000[ER=R8\u0004CZ2+";
        objectArray[29] = "\t\t-\u0005zMH\u0011%\u001f\u000b\u0012I /\u0011f\t_\f\u000f\u0011f\ts\u0006$\u000e`\u001aN\u00072o2\u001f\u0003\u00121Wm\u0019\u000b\u001dHVgB@\u0019p\taJO`t\u0006t\u0001I\u0011$\u000f0\u00152";
        objectArray[30] = "WQp%\n~\u000eOq}uj\u0003\\Z;\u001c\u007f\u0012p\u0001~\u00194\u001cY9!\u001f<\u0013 ";
        objectArray[31] = "wQ\u0016T\u0000@.O\u0017\f\u007fT#\\.R\u001eT(E\nP\u0003;s\u0018\n\\\u001dI'Z\u001aD\u007f";
        objectArray[32] = "OmE\t\\)F>\u0006\u0001cy\u0018.\u0014\n\u000eK\u00167\u0003\u0003c,\u0013b\f\u0017[s\u0015j\u0003n";
        objectArray[33] = "'\u001e0-jmf\u000687\u001b\u0521\u001cN9vi*$\u0011?~f";
        objectArray[34] = "\u001cI\u0010V5v\u000eI\u0010F\f2\u001bY\u001cCp%\fm\u0010Dp)\u0010Y\u00068g/\u000b]\u0012Tk#\u0010\u0006}\u0006ex\u0014\\\u0004Sv(L6";
        objectArray[35] = "~\u001b(G&\u0017!Sbz;\u0018l29\u00130\u0018|63\u0016(\u0015\u0010P>K&\f(\u000f8C)u";
        objectArray[36] = "v12F\n)//3\u001eu9(:9I\u001e.\u0017'8E\t3(&C\u0019M?%\"1M\u000f/=@~\u001c\u00188-2*^\b O~*\u0014\u001786+9DOR";
        objectArray[37] = "'*\u000f3J\u0007f2\u0007);Bw*\u000e4;\tp{\u0006'J\ty?\u0007";
        objectArray[38] = "DBO\nax\u0005ZG\u0010\u0010/\u007f\u0010PP!wF\u0016\u0013\r)FDQ\u001aQ!\u007fB\u0012GY\u0010";
        objectArray[39] = "$&L3\u001cke>D)m4d\u0015D\"\f'~)FYQ<`=R(\u00015$))";
        objectArray[40] = "\u00108\ro\u001fR\u00101InaHD=P{$BFT\u0005oYO^%\u0005f\u001dN ";
        objectArray[41] = "\u0005\u000b<WxD\b\u001e;\u0014DJY\u0007\u0005\u0005%JT\u0007EQ(\u0014F\u0002}\u000e.\u001cI{";
        objectArray[42] = "\u0014\u001ac]De\u0014\u0013'\\:oI\n\u0005X^iIvb]\u000bf]N=[\u0003i$J2NHoU\u001a;\n\\\u0014\u0018\u001f$CAeH\u0016`W:*MF9[C\u007f^\u0016a1";
        objectArray[43] = "=\u007f\u001a#7Y|g\u00129F\u00a1\u0006*\u001664\u001cwz\u001fr ";
        objectArray[44] = "\u0016\u0011{\u0001$tW\ts\u001bU\u041b-ArZ'3\u0015\u001etR(";
        objectArray[45] = "<^QO&\b<W\u0015NX\u0018jY\u0013N=\u0014jN\u0000GX@`\u0003\u001bZ`\u001ff\u000b\u0014#h\u00154^\u0017Rh\u001cp_i";
        objectArray[46] = "\u0007S|qd4\nF{2X:[_Z/4)V#<\"i'O\u001bc$a(6";
        objectArray[47] = "[.OQ\u0014c\u00020N\tkw\u000f#eO\u0002b\u001e\u000e>\n\u0007)\u0010&\u0006U\u0001!\u001f_";
        objectArray[48] = "*D[X\u0015xsZZ\u0000jjwTE\\\u000fnuI*\u0007RnyWXS\u0010~a";
        objectArray[49] = "d^N (N%FF:Y\u017b_\u000eG{+\tgQAs$";
        Object[] objectArray2 = objectArray;
        objectArray[50] = "\u0015%C>G#\u0017+\u001c|7iy/\u001e+E|\t=\u0019/\tE\u0013{I0\u000e5\u0001|M|7";
    }

    private static Class P(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ResizeableHudElement.O(l, l2);
            object = t[n];
            try {
                if (!(object instanceof String)) break block2;
                ResizeableHudElement.t[n] = clazz = Class.forName(u[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field u(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field v(Class clazz, String string, Class clazz2) {
        Field field = ResizeableHudElement.u(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ResizeableHudElement.v(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field Q(long l, long l2) {
        int n = ResizeableHudElement.O(l, l2);
        Object object = t[n];
        if (object instanceof String) {
            String string = u[n];
            int n2 = string.indexOf(8);
            Class clazz = ResizeableHudElement.P(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ResizeableHudElement.P(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ResizeableHudElement.u(clazz3, string2, clazz2)) != null) {
                    ResizeableHudElement.t[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ResizeableHudElement.v(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ResizeableHudElement.t[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ResizeableHudElement.P(582524870464870L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method u(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method v(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ResizeableHudElement.u(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ResizeableHudElement.v(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method R(long l, long l2) {
        int n = ResizeableHudElement.O(l, l2);
        Object object = t[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = u[n];
                int n3 = string2.indexOf(8);
                clazz3 = ResizeableHudElement.P(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ResizeableHudElement.P(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ResizeableHudElement.u(clazz, string, clazz2, n2, classArray2)) != null) {
                        ResizeableHudElement.t[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ResizeableHudElement.P(582524870464870L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ResizeableHudElement.v(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ResizeableHudElement.t[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ResizeableHudElement.P(582524870464870L, 0L);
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

    private static MethodHandle k(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c5' || c == '\u00de' || c == 's' || c == '\u00ea') {
                field = ResizeableHudElement.Q(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c5' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00de' ? lookup.findSetter(clazz, string2, clazz2) : (c == 's' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ResizeableHudElement.R(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'M' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'K' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object k(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ResizeableHudElement.k(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/ResizeableHudElement" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ResizeableHudElement.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ResizeableHudElement.class, "k", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T k(Object... args) { return null; }
}

