/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.hud;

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
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.TextHudElement$1;
import org.rusherhack.client.api.feature.hud.TextHudElement$2;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.RusherhackImpl31;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class TextHudElement
extends HudElement {
    private final ColorSetting field432;
    private final BooleanSetting field338;
    private final BooleanSetting field496;
    private final ColorSetting invoke108;
    public static final double PADDING = 1.0;
    private double field524;
    private final boolean field517;
    private static boolean field519;
    private static final long c;
    private static final String[] g;
    private static final String[] m;
    private static final Map n;
    private static final long[] r;
    private static final Integer[] s;
    private static final Map t;
    private static final Object[] w;
    private static final String[] H;

    @Override
    public double getHeight() {
        long l = c ^ 0x71893A606AFAL;
        return this.getFontRenderer().getFontHeight() + 2.0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public TextHudElement(String string, boolean bl) {
        super(string);
        long l;
        block7: {
            TextHudElement textHudElement;
            TextHudElement textHudElement2;
            block6: {
                l = c ^ 0x7A91990325E1L;
                boolean bl2 = bl;
                textHudElement2 = this;
                textHudElement2.field524 = 0.0;
                TextHudElement textHudElement3 = textHudElement2;
                long unused0 = 0x1F345E76841EC9CCL ^ l;
                CallSite callSite = 255;
                textHudElement2.field432 = ((ColorSetting)new TextHudElement$1(textHudElement2, "Color", new Color((int)callSite, (int)255, (int)callSite)).setVisibility(() -> {
                    boolean bl;
                    block5: {
                        block6: {
                            long l = c ^ 0x6964D4A9B64FL;
                            int[] nArray = HudElement.invoke23();
                            try {
                                try {
                                    bl = RusherHackAPI.getHudManager().isThemeColorSynced();
                                    if (nArray != null) break block5;
                                    if (!bl) {
                                    }
                                    break block6;
                                }
                                catch (class_151 class_1512) {
                                    throw TextHudElement.a(class_1512);
                                }
                                return (3 & 5) != 0;
                            }
                            catch (class_151 class_1513) {
                                throw TextHudElement.a(class_1513);
                            }
                        }
                        bl = false;
                    }
                    return bl;
                })).setAlphaAllowed((3 & 4) != 0);
                TextHudElement textHudElement4 = textHudElement2;
                long unused1 = 0x305465CA031EEE8FL ^ l;
                textHudElement4.field496 = new BooleanSetting(RusherhackImpl31.p("<enc:283a5c2b>"), (3 & 5) != 0);
                TextHudElement textHudElement5 = textHudElement2;
                long unused2 = 0x2B61AF75EE18B63DL ^ l;
                textHudElement4.invoke108 = ((ColorSetting)new TextHudElement$2(textHudElement2, "Color", new Color(5 >> 3, (int)100, (int)255)).setVisibility(() -> {
                    boolean bl;
                    block5: {
                        block6: {
                            long l = c ^ 0x1611B9DEDAD7L;
                            int[] nArray = HudElement.invoke23();
                            try {
                                try {
                                    bl = RusherHackAPI.getHudManager().isThemeColorSynced();
                                    if (nArray != null) break block5;
                                    if (!bl) {
                                    }
                                    break block6;
                                }
                                catch (class_151 class_1512) {
                                    throw TextHudElement.a(class_1512);
                                }
                                return 5 >> 2;
                            }
                            catch (class_151 class_1513) {
                                throw TextHudElement.a(class_1513);
                            }
                        }
                        bl = false;
                    }
                    return bl;
                })).setAlphaAllowed((3 & 4) != 0);
                int[] nArray = HudElement.invoke23();
                try {
                    try {
                        TextHudElement textHudElement6 = textHudElement2;
                        long unused3 = 0x4FDF4C8EE4F79039L ^ l;
                        textHudElement6.field338 = new BooleanSetting(RusherhackImpl31.p("<enc:6701fe26>"), 3 >> 1);
                        textHudElement2.field517 = bl2;
                        Setting[] settingArray = new Setting[5 >> 2];
                        settingArray[2 & 5] = textHudElement2.field432;
                        TextHudElement.p("v", (Object)textHudElement2, (Object)settingArray, (long)-8195970095961427816L, (long)l);
                        textHudElement = textHudElement2;
                        if (nArray != null) break block6;
                        if (!textHudElement.field517) break block7;
                    }
                    catch (class_151 class_1512) {
                        throw TextHudElement.a(class_1512);
                    }
                    Setting[] settingArray = new Setting[2];
                    settingArray[3 & 4] = textHudElement2.invoke108;
                    settingArray[2 ^ 3] = textHudElement2.field338;
                    TextHudElement.p("v", (Object)textHudElement2.field496, (Object)settingArray, (long)-8194015240291033106L, (long)l);
                    textHudElement = textHudElement2;
                }
                catch (class_151 class_1513) {
                    throw TextHudElement.a(class_1513);
                }
            }
            Setting[] settingArray = new Setting[5 >> 2];
            settingArray[2 & 5] = textHudElement2.field496;
            TextHudElement.p("v", (Object)textHudElement, (Object)settingArray, (long)-8195970095961427816L, (long)l);
        }
        try {
            if (!Setting.string140()) return;
            TextHudElement.p("T", (Object)new int[3], (long)-8194486459653787846L, (long)l);
            return;
        }
        catch (class_151 class_1514) {
            throw TextHudElement.a(class_1514);
        }
    }

    public abstract String getText();

    public String getLabel() {
        long l = c ^ 0x6C9B44D0324CL;
        return this.getName();
    }

    public TextHudElement(String object) {
        TextHudElement textHudElement = object2;
        Object object2 = object;
        object = textHudElement;
    }

    @Override
    public boolean shouldUpdateAlignment() {
        return (4 ^ 5) != 0;
    }

    @Override
    public void renderContent(RenderContext object, double d, double d2) {
        double d3;
        Object object2;
        CallSite callSite;
        Object object3;
        long l;
        block20: {
            Object object4;
            block18: {
                block19: {
                    CallSite callSite2;
                    Object object5;
                    block14: {
                        block15: {
                            CallSite callSite3;
                            CallSite callSite4;
                            CallSite callSite5;
                            block17: {
                                block16: {
                                    l = c ^ 0x1FB9DA600C3FL;
                                    TextHudElement textHudElement = object5;
                                    object5 = object;
                                    object = textHudElement;
                                    object4 = 1.0;
                                    callSite2 = TextHudElement.p("T", (long)-6369832916439449091L, (long)l);
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        object3 = object;
                                                        if (callSite2 != null) break block14;
                                                        if (TextHudElement.p("\u00dc", (Object)object3, (long)-6368434637119936821L, (long)l) == false) break block15;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw TextHudElement.p("T", (Object)class_1512, (long)-6370616256642599473L, (long)l);
                                                    }
                                                    object3 = object;
                                                    if (callSite2 != null) break block14;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw TextHudElement.p("T", (Object)class_1513, (long)-6370616256642599473L, (long)l);
                                                }
                                                if (TextHudElement.p("v", (Object)((Boolean)((Object)TextHudElement.p("v", (Object)TextHudElement.p("\u00dc", (Object)object3, (long)-6368558813703211018L, (long)l), (long)-6370248452066135381L, (long)l))), (long)-6369426343197542044L, (long)l) == false) break block15;
                                            }
                                            catch (class_151 class_1514) {
                                                throw TextHudElement.p("T", (Object)class_1514, (long)-6370616256642599473L, (long)l);
                                            }
                                            callSite5 = TextHudElement.p("v", (Object)object, (long)-6368755237916122370L, (long)l);
                                            callSite4 = TextHudElement.p("v", (Object)object, (long)-6368488951608761083L, (long)l);
                                            if (TextHudElement.p("v", (Object)((Boolean)((Object)TextHudElement.p("v", (Object)TextHudElement.p("\u00dc", (Object)object, (long)-6370392253493037755L, (long)l), (long)-6370248452066135381L, (long)l))), (long)-6369426343197542044L, (long)l) == false) break block16;
                                        }
                                        catch (class_151 class_1515) {
                                            throw TextHudElement.p("T", (Object)class_1515, (long)-6370616256642599473L, (long)l);
                                        }
                                        long unused0 = 0x6EC935AEAE1D0FE4L ^ l;
                                        callSite3 = TextHudElement.p("T", "|J", (long)-6369763509274746840L, (long)l);
                                        break block17;
                                    }
                                    catch (class_151 class_1516) {
                                        throw TextHudElement.p("T", (Object)class_1516, (long)-6370616256642599473L, (long)l);
                                    }
                                }
                                callSite3 = TextHudElement.p("T", "b", (long)-6370412740593224359L, (long)l);
                            }
                            object4 = TextHudElement.p("v", (Object)callSite5, (Object)((String)((Object)callSite4) + (String)((Object)callSite3)), (double)object4, (double)1.0, (int)TextHudElement.p("v", (Object)TextHudElement.p("\u00dc", (Object)object, (long)-6369261155904772013L, (long)l), (long)-6369678288108713688L, (long)l), (long)-6368872504864612273L, (long)l);
                        }
                        object3 = object;
                    }
                    object5 = TextHudElement.p("v", (Object)object3, (long)-6369194718851045239L, (long)l);
                    try {
                        try {
                            callSite = TextHudElement.p("v", (Object)object3, (long)-6368755237916122370L, (long)l);
                            object2 = object5;
                            if (callSite2 != null) break block18;
                            if (object2 == null) break block19;
                        }
                        catch (class_151 class_1517) {
                            throw TextHudElement.p("T", (Object)class_1517, (long)-6370616256642599473L, (long)l);
                        }
                        object2 = object5;
                        d3 = object4;
                        break block20;
                    }
                    catch (class_151 class_1518) {
                        throw TextHudElement.p("T", (Object)class_1518, (long)-6370616256642599473L, (long)l);
                    }
                }
                long unused1 = 0x4C4E2DCD58EBC096L ^ l;
                object2 = TextHudElement.p("T", "null", (long)-6369763509274746840L, (long)l);
            }
            d3 = object4;
        }
        TextHudElement.p("\u00d2", (Object)object3, (double)(TextHudElement.p("v", (Object)callSite, (Object)object2, (double)d3, (double)1.0, (int)TextHudElement.p("v", (Object)TextHudElement.p("\u00dc", (Object)object, (long)-6369340090318511047L, (long)l), (long)-6369678288108713688L, (long)l), (long)-6368872504864612273L, (long)l) + 1.0), (long)-6368639622950018979L, (long)l);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public double getWidth() {
        class_310 class_3102;
        block7: {
            long l = c ^ 0x6FC7463CDF10L;
            int[] nArray = HudElement.invoke23();
            try {
                try {
                    class_3102 = Globals.mc;
                    if (nArray != null) break block7;
                    if (class_3102.field_1724 == null) return this.getFontRenderer().getStringWidth(this.getDisplayName());
                }
                catch (class_151 class_1512) {
                    throw TextHudElement.a(class_1512);
                }
                class_3102 = Globals.mc;
            }
            catch (class_151 class_1513) {
                throw TextHudElement.a(class_1513);
            }
        }
        try {
            if (class_3102.field_1687 != null) return this.field524;
            return this.getFontRenderer().getStringWidth(this.getDisplayName());
        }
        catch (class_151 class_1514) {
            throw TextHudElement.a(class_1514);
        }
    }

    public static void string155(boolean bl) {
        field519 = bl;
    }

    public static boolean invoke77() {
        return field519;
    }

    public static boolean field373() {
        boolean bl = TextHudElement.invoke77();
        try {
            if (!bl) {
                return true;
            }
        }
        catch (class_151 class_1512) {
            throw TextHudElement.a(class_1512);
        }
        return false;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x777F;
        if (m[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])TextHudElement.n.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    TextHudElement.n.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/api/feature/hud/TextHudElement", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = g[n2].getBytes("ISO-8859-1");
            TextHudElement.m[n2] = TextHudElement.d(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return m[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = TextHudElement.b(n, l);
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
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/TextHudElement" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6032;
        if (s[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = r[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])t.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    t.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/api/feature/hud/TextHudElement", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            TextHudElement.s[n2] = n3;
        }
        return s[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = TextHudElement.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/TextHudElement" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int O(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (H[n3] != null) {
            return n3;
        }
        Object object = w[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 15;
            case 1 -> 17;
            case 2 -> 7;
            case 3 -> 13;
            case 4 -> 63;
            case 5 -> 38;
            case 6 -> 11;
            case 7 -> 9;
            case 8 -> 0;
            case 9 -> 23;
            case 10 -> 37;
            case 11 -> 56;
            case 12 -> 39;
            case 13 -> 55;
            case 14 -> 45;
            case 15 -> 21;
            case 16 -> 62;
            case 17 -> 27;
            case 18 -> 36;
            case 19 -> 60;
            case 20 -> 8;
            case 21 -> 34;
            case 22 -> 61;
            case 23 -> 10;
            case 24 -> 2;
            case 25 -> 12;
            case 26 -> 49;
            case 27 -> 32;
            case 28 -> 4;
            case 29 -> 14;
            case 30 -> 44;
            case 31 -> 28;
            case 32 -> 30;
            case 33 -> 48;
            case 34 -> 16;
            case 35 -> 33;
            case 36 -> 26;
            case 37 -> 47;
            case 38 -> 42;
            case 39 -> 3;
            case 40 -> 50;
            case 41 -> 41;
            case 42 -> 57;
            case 43 -> 59;
            case 44 -> 54;
            case 45 -> 20;
            case 46 -> 29;
            case 47 -> 43;
            case 48 -> 22;
            case 49 -> 51;
            case 50 -> 58;
            case 51 -> 31;
            case 52 -> 24;
            case 53 -> 18;
            case 54 -> 40;
            case 55 -> 6;
            case 56 -> 1;
            case 57 -> 52;
            case 58 -> 19;
            case 59 -> 25;
            case 60 -> 46;
            case 61 -> 35;
            case 62 -> 53;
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
        TextHudElement.H[n3] = new String(cArray);
        return n3;
    }

    private static void k() {
        Object[] objectArray = w;
        w[0] = "kxj_\"]wbh\u00038Iga#\u0012?Za$~\u0014$\\mdj_\u0003Mp~d\u001f7";
        objectArray[1] = Boolean.TYPE;
        TextHudElement.H[1] = "java/lang/Boolean";
        objectArray[2] = "\u001c7D\u001cNV\u0000-F@TB\u0010.\rQPJ\u0016+W\u001c]S\u001akEW]W\u00067F\u001cTV\u0017kwWDW;0GwPF\u001e MF";
        objectArray[3] = "!\u0015:Hu\u0002!\u0015-\u0014y\r;^-\ny\u0018</\u007fS)";
        objectArray[4] = "cUH o\u0015JlT:mIPxD9&XWkB|{^LmN<o\u0015k|S&aU_\"";
        objectArray[5] = Void.TYPE;
        TextHudElement.H[5] = "java/lang/Void";
        objectArray[6] = "4\nR0)\u000e(\u0010Pl3\u001a8\u0013\u001b}7\u0012>\u0016A02\u0016+\u0014\u001b\u0396";
        objectArray[7] = "0Iyy#|;Fh6^d(Aa\u007f";
        objectArray[8] = "X{[\u0000E1DaY\\_%Tb\u0012MX6R'OKC0^g[\u0000u+XeYOY\u0017R}HGY#";
        objectArray[9] = "\bf=E?(\u0014|?\u0019%<\u0004\u007ft\b!4\u0002z.E,-\u000e:)\u000e9)\u000ez=E\u000e2\u000b{(8()\u0013}4\f";
        objectArray[10] = "\u0014\u0004tb49\u001f\u000be-X:\u0011\tgbt";
        objectArray[11] = Double.TYPE;
        TextHudElement.H[11] = "java/lang/Double";
        objectArray[12] = "WY\u0010\u00101LKC\u0012L+X[@Y]/P]E\u0003\u0010\"IQ\u0005\u0011[\"MMY\u0012\u0010+L\\\u0005?K'|TN\u001a[-M";
        objectArray[13] = "qF";
        objectArray[14] = "e\bP\u00170Z{\u0000JXxZa\nR\u001fqA!+I\u0019rJn\u0007u\u0003n_c\u0000C\u0004";
        objectArray[15] = "un";
        objectArray[16] = "wk? KKkq=|Q_{rvmVL}7;aTSyw< \\F{|(zPQvjvJPMhx,mQ{`z=~MWww";
        objectArray[17] = "!\u0004(v4L=\u001e**.X-\u001da;)K+X)='M;\u0004*v\u000f\u007f+\u0017;-4\\\r\u0019!>/^;\u0004.:*\\";
        objectArray[18] = "=~\u0013)Y\u000b\u0014G\u000f3[W\u000eS\u001f0\u0010F\t@\u0019uM@\u0012F\u00155Y\u000b5W\b/WK\u0001\t";
        objectArray[19] = "{sc\u001e\u0013\u0018giaB\t\fwj*S\r\u0004qop\u001e\u0000\u001d}/vU\u000f\tqs*V\u000e\u0003`/Mv\u000e\u0003`Sa^\u0005\bfdv";
        objectArray[20] = "\u0000\u001dSH@\f\u000b\u0012B\u0007!\u0002\u0000\u0019F]";
        objectArray[21] = Integer.TYPE;
        TextHudElement.H[21] = "java/lang/Integer";
        objectArray[22] = "\r\u000b2Ne\r\u0011\u00110\u0012\u007f\u0019\u0001\u0012{\u0003{\u0011\u0007\u0017!Nv\b\u000bW\u0007\u0015d\u0010\u0007\u000b\u001d\u0001t\u0013#)\u001c";
        objectArray[23] = "'U,\u0014x\u001e;O.Hb\n+LeYf\u0002-I?\u0014k\u001b!\t8Cy\u001f-JesB\u001e,j*Tk\f-U";
        objectArray[24] = "\u0016;\u0017D/\u001d\u0016;\u0000\u0018#\u0012\fp\u0000\u0006#\u0007\u000b\u0001P[r";
        objectArray[25] = "G+\u001b\u001a\u0003TG+\fF\u000f[]`\fX\u000fNZ\u0011X\u0000X";
        objectArray[26] = "DX\"(`\u0015DX5tl\u001a^\u00135jl\u000fYb`55";
        objectArray[27] = "!H5\u0013--=R7O79-Q|^31+T&\u0013>('\u0014\u0015Q0:/V!";
        objectArray[28] = "?\u001d\u0003=H\u0000e\u0016\u0006*uY\u0006B\u0004-L\u000ea\u001b[%\u00040<DVzKWe\u001b^2u";
        objectArray[29] = "2Bq,,w5\u0013'Iz|e(0#H}u\u000f,/|k\t\u0018,5w(dK0 \u007f\u00102\u0014*9#sd\u001cwp\u0013";
        objectArray[30] = "2\u001b\u001dK'\f|\u0002\u0005[\u001dI\u000eA\u0014Y%O3\u0005\u0004@&13\u0016\u001c\u0003c\fw\u0006\u0005\u0000\u001d";
        objectArray[31] = "?\u001d\u000e*D\u0019e\u0016\u000b=y\u0353\u0006F\u000fnAO8FPk\u0006";
        objectArray[32] = "e_[\u001cy\u0011hES\u0018\u0001\u0002fD|\u0005m(b^U\u0017l\u0017\u000bW\u0004\u0005z\u00015HQ\u001cam";
        objectArray[33] = "QaB\u0003\u001fVV0\u0014fO\\\u0016\u000e\u0017\u0002]\\j<\u0001\rA^R-\u0006\u0017F1";
        objectArray[34] = "9;y\u0006chi\"k\u000f\f<7,pZ[ki{(6l>$\"q_f)l.";
        objectArray[35] = "\u0016[:\u0018uoN\u000f*\u0013\u000fxE\u0017\u0002LwcA\"/Lh|E\u0007K\u0011d3M\u0002)Swz\u0010ku\u0018~3R\u0007-Ln8(";
        objectArray[36] = "n$P/X\u0000;&W-9\u022c^4G(Y\u0014\"2F3Wke:]:\t\b32\u0000s9";
        objectArray[37] = "\t\u001b\\YN^QOLR4IZWs\bOS]JI\bHC7B\u001c\u0016EC\u0007R\u0012\u000fR2\t\u001b\\YN^QOLR4";
        objectArray[38] = "2l!:)cde(<Hn3{\u0002,2`8h\u00061$}>\u0007d:*9 : *3:^8&*-j>u`?6\u0001";
        objectArray[39] = "N\rU\u0003~[\u001b\u000fR\u0001\u001f\u016f~\u001dB\u0004\u007fO\u0002\u001bC\u001fq0";
        objectArray[40] = "x`\u001c$\u0010?r|Sqj/\u00123\bzR}/w\u0018cQ\u0003/d\u0000 \u0014>kt\u0019#j";
        objectArray[41] = "@\fCRO|\u0018XSY5\u007f\u0013@l\u000bQm\u0013f}(5~FYW\u001eR}\u0014W[b";
        objectArray[42] = "\f'\\p'$\\>NyHp\u00020U,\u001f']m\u000e@)}\rbR~w\u007f\u00124";
        objectArray[43] = "'8\u001a \u001bIr:\u001d\"zMz=6,\u001fO\u0017|\u001a'B\\*8\n>A\"";
        objectArray[44] = "5u\u0006\u001a\u001dOo~\u0003\r \u0515\f)VTE\u0016nkE\u001d\u0018\u007f7wZ\u0014\u0010\u001ca\u007f\u0007] ";
        objectArray[45] = "Si0\u0001VP\u000by&Y'\u0004\u000ba/VN\b2o/FJnUm{^N\f\u0017~2\u0003'";
        objectArray[46] = "2i\u0005s_4hb\u0000db\u0401\u000b2\u000e|R~gjZlY";
        objectArray[47] = "\u0018+l\u001b+zB i\f\u0016\u0481!pg\u0014&0M(3\u0004-";
        objectArray[48] = "3t\u000202:i\u007f\u0007'\u000fegme#\u007fv\n,S,7t7hC54\n";
        objectArray[49] = "n\b\u0014\u0004\n/}\u0011\u0004F7jh\u000e\u0017AK}\u007f:\u001bFKqc\u000e\r:\\qy\u0005NW\u000fml\rv\u0001PwuQ\u0015WX*<a";
        objectArray[50] = "Qy]-7dN,D6[;E\u001d@;>7u&D1!\u0001O'K;7Z\u0007*\u0010328E9Yn[";
        objectArray[51] = "\u001egUFYlKeRD8hCbsBC\u007fJwNeQbC\u001e\u0002IZ?P#FYC<.";
        objectArray[52] = "\n;}Bk8\\2tD\n6\u001c9zsv \u00076j(70\u0004h{\u0015s \u001dk\u0005\u0017u \u0003;eZ35\u0018P:Wp?\r0w\u0011e$f>=Mo&\u0001=oCcZY/\u007fMa:\u0014ijV\n";
        objectArray[53] = "^(30;(YyeU\u0505O\\r?0m-\u001eavm\u0004";
        objectArray[54] = "O:C_2\\\u001a8D]SX\u0012?g]5K%.OV>M\u00129)V8O\u0015\"K\u00001F\u0013C";
        objectArray[55] = "w\u0005y}C\u001b/\u0015o%2[!\u000e\u007f*uKHSiwWL*\u0011z>\n%w\u0005y}C\u001b/\u0015o%2";
        objectArray[56] = "at8GW\u0018;\u007f=Pj\u0495X.|C\u000fC8c:V\u0014";
        objectArray[57] = "z?\u0001W+\\ 4\u0004@\u0016\u041bCd\u0000\u0013.\n}d_\u0016i";
        objectArray[58] = "\u001b/\u007f2f[A$z%[\u0004O6\u0000%1\u0006FJy&9S\\w=6 P\"";
        objectArray[59] = "4J\u001c~a\u0015nA\u0019i\\\u0486\r\u0016L09LoT_yd";
        objectArray[60] = "\u001fYD\u0013&X\u0001\u0018J\u0004\\Y\u0015&Z\u00111\f\u0011\u001c\n\b#\u0005";
        Object[] objectArray2 = objectArray;
        objectArray[61] = "J:n\u0004;.\u001c3g\u0002Z#K-X\t<0f<w\u0001:0&ni\u0014?'F#/\u0001$L";
    }

    private static Class P(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = TextHudElement.O(l, l2);
            object = w[n];
            try {
                if (!(object instanceof String)) break block2;
                TextHudElement.w[n] = clazz = Class.forName(H[n]);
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
        Field field = TextHudElement.u(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = TextHudElement.v(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field Q(long l, long l2) {
        int n = TextHudElement.O(l, l2);
        Object object = w[n];
        if (object instanceof String) {
            String string = H[n];
            int n2 = string.indexOf(8);
            Class clazz = TextHudElement.P(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextHudElement.P(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextHudElement.u(clazz3, string2, clazz2)) != null) {
                    TextHudElement.w[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextHudElement.v(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextHudElement.w[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextHudElement.P(1411535474671343L, 0L);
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
        Method method = TextHudElement.u(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = TextHudElement.v(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method R(long l, long l2) {
        int n = TextHudElement.O(l, l2);
        Object object = w[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = H[n];
                int n3 = string2.indexOf(8);
                clazz3 = TextHudElement.P(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextHudElement.P(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextHudElement.u(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextHudElement.w[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextHudElement.P(1411535474671343L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextHudElement.v(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextHudElement.w[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextHudElement.P(1411535474671343L, 0L);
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
            if (c == '\u00dc' || c == '\u00d2' || c == 'C' || c == '\u00c1') {
                field = TextHudElement.Q(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dc' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d2' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'C' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = TextHudElement.R(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'v' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'T' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = TextHudElement.k(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite p(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/TextHudElement" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(TextHudElement.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TextHudElement.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(TextHudElement.class, "k", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

