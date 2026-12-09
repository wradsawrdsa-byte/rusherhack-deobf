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
import net.minecraft.class_2561;
import net.minecraft.class_310;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.ShortListHudElement$1;
import org.rusherhack.client.api.feature.hud.ShortListHudElement$TextAxis;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.RenderImpl7;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class ShortListHudElement
extends HudElement {
    private double field485;
    private final ColorSetting field230;
    private class_2561[] invoke17;
    public static final double PADDING = 1.0;
    public final EnumSetting<ShortListHudElement$TextAxis> axis;
    private double field114;
    public static final class_2561 COMMA_SEPARATOR_COMPONENT;
    private static final long c;
    private static final String[] f;
    private static final String[] m;
    private static final Map n;
    private static final long[] r;
    private static final Integer[] s;
    private static final Map t;
    private static final Object[] H;
    private static final String[] I;

    @Override
    public void tick() {
        long l = c ^ 0x7133395575B6L;
        this.invoke17 = this.getComponents();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public double getWidth() {
        double d;
        block15: {
            class_310 class_3102;
            block16: {
                long l = c ^ 0x2F35F93101EEL;
                int[] nArray = HudElement.invoke23();
                try {
                    try {
                        try {
                            try {
                                d = this.field114;
                                if (nArray != null) return d;
                                if (d <= 0.0) {
                                }
                                break block15;
                            }
                            catch (MatchException matchException) {
                                throw ShortListHudElement.a(matchException);
                            }
                            class_3102 = Globals.mc;
                            if (nArray == null) {
                            }
                            break block16;
                        }
                        catch (MatchException matchException) {
                            throw ShortListHudElement.a(matchException);
                        }
                        if (class_3102.field_1724 == null) return this.getFontRenderer().getStringWidth(this.getDisplayName());
                    }
                    catch (MatchException matchException) {
                        throw ShortListHudElement.a(matchException);
                    }
                    class_3102 = Globals.mc;
                }
                catch (MatchException matchException) {
                    throw ShortListHudElement.a(matchException);
                }
            }
            try {
                if (class_3102.field_1687 != null) break block15;
                return this.getFontRenderer().getStringWidth(this.getDisplayName());
            }
            catch (MatchException matchException) {
                throw ShortListHudElement.a(matchException);
            }
        }
        d = this.field114;
        return d;
    }

    public abstract class_2561[] getComponents();

    /*
     * Exception decompiling
     */
    @Override
    public void renderContent(RenderContext var1_1, double var2_2, double var4_4) {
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

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public double getHeight() {
        double d;
        block15: {
            class_310 class_3102;
            block16: {
                long l = c ^ 0x317B856DB404L;
                int[] nArray = HudElement.invoke23();
                try {
                    try {
                        try {
                            try {
                                d = this.field485;
                                if (nArray != null) return d;
                                if (d <= 0.0) {
                                }
                                break block15;
                            }
                            catch (MatchException matchException) {
                                throw ShortListHudElement.a(matchException);
                            }
                            class_3102 = Globals.mc;
                            if (nArray == null) {
                            }
                            break block16;
                        }
                        catch (MatchException matchException) {
                            throw ShortListHudElement.a(matchException);
                        }
                        if (class_3102.field_1724 == null) return this.getFontRenderer().getFontHeight() + 2.0;
                    }
                    catch (MatchException matchException) {
                        throw ShortListHudElement.a(matchException);
                    }
                    class_3102 = Globals.mc;
                }
                catch (MatchException matchException) {
                    throw ShortListHudElement.a(matchException);
                }
            }
            try {
                if (class_3102.field_1687 != null) break block15;
                return this.getFontRenderer().getFontHeight() + 2.0;
            }
            catch (MatchException matchException) {
                throw ShortListHudElement.a(matchException);
            }
        }
        d = this.field485;
        return d;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = RusherhackImpl47.a(-1791556797883395178L, -5149477588670829395L, MethodHandles.lookup().lookupClass()).a(208627247575300L);
        long l = c ^ 0x5124BF47F398L;
        H = new Object[77];
        I = new String[77];
        ShortListHudElement.k();
        n = new HashMap(13);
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
        String string = "\u00c9\u009dJ\u00d4\u0000\u0090\u00c5x\u0087(\u00f5-\u00ff\u00ben\u00af\u00102\u00f5\u0091\u00ef\u00acc\u00bc\u00e7\u00bf=\u00bb\u008d\u00c7`\u0092S\u0010\u00c2So\u0007M]\u00de3\u00ce\u001c\u009aSs\u00be\u0019l";
        int n2 = "\u00c9\u009dJ\u00d4\u0000\u0090\u00c5x\u0087(\u00f5-\u00ff\u00ben\u00af\u00102\u00f5\u0091\u00ef\u00acc\u00bc\u00e7\u00bf=\u00bb\u008d\u00c7`\u0092S\u0010\u00c2So\u0007M]\u00de3\u00ce\u001c\u009aSs\u00be\u0019l".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ShortListHudElement.d(byArray3).intern();
            if ((n4 += n3) >= n2) break;
            n3 = string.charAt(n4);
        }
        f = stringArray;
        m = new String[3];
        t = new HashMap(13);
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
        String string2 = "hQ\u0001\u00fc\"\u00ae\u00ce8%\u00f7\u00e8\u00b9\u00eb\u0091K\u00ff";
        int n7 = "hQ\u0001\u00fc\"\u00ae\u00ce8%\u00f7\u00e8\u00b9\u00eb\u0091K\u00ff".length();
        int n8 = 0;
        do {
            byte[] byArray6 = string2.substring(n8, n8 += 8).getBytes("ISO-8859-1");
            int n9 = n6++;
            long l2 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
            byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n9] = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[2] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
        } while (n8 < n7);
        r = lArray;
        s = new Integer[2];
        long unused0 = 0x1D197CDBDBDFC5BCL ^ l;
        COMMA_SEPARATOR_COMPONENT = class_2561.method_43470(RenderImpl7.field245("<?"));
    }

    public ShortListHudElement(String object) {
        long l = c ^ 0x82F7DF19A81L;
        ShortListHudElement shortListHudElement = object2;
        Object object2 = object;
        object = shortListHudElement;
        Object object3 = object;
        long unused0 = 0x711AEC842D61EA2BL ^ l;
        CallSite callSite = 255;
        ((ShortListHudElement)object).field230 = ((ColorSetting)new ShortListHudElement$1((ShortListHudElement)object, "Color", new Color((int)callSite, (int)255, (int)callSite)).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    long l = c ^ 0x1D3C9E8E191AL;
                    int[] nArray = HudElement.invoke23();
                    try {
                        try {
                            bl = RusherHackAPI.getHudManager().isThemeColorSynced();
                            if (nArray != null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (MatchException matchException) {
                            throw ShortListHudElement.a(matchException);
                        }
                        return (2 ^ 3) != 0;
                    }
                    catch (MatchException matchException) {
                        throw ShortListHudElement.a(matchException);
                    }
                }
                bl = false;
            }
            return bl;
        })).setAlphaAllowed(5 >> 3);
        Object object4 = object;
        long unused1 = 0x9EE1DEAA577B433L ^ l;
        ((ShortListHudElement)object).axis = new EnumSetting<ShortListHudElement$TextAxis>("Axis", ShortListHudElement$TextAxis.X);
        Setting[] settingArray = new Setting[2];
        settingArray[3 & 4] = ((ShortListHudElement)object).field230;
        settingArray[3 >> 1] = ((ShortListHudElement)object).axis;
        ShortListHudElement.p("g", (Object)object, (Object)settingArray, (long)-1162450759159337613L, (long)l);
    }

    private static MatchException a(MatchException matchException) {
        return matchException;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7753;
        if (m[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])ShortListHudElement.n.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    ShortListHudElement.n.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/api/feature/hud/ShortListHudElement", exception);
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
            ShortListHudElement.m[n2] = ShortListHudElement.d(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return m[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ShortListHudElement.b(n, l);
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
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/ShortListHudElement" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7A72;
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
                throw new RuntimeException("org/rusherhack/client/api/feature/hud/ShortListHudElement", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ShortListHudElement.s[n2] = n3;
        }
        return s[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ShortListHudElement.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/ShortListHudElement" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int O(long l, long l2) {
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
            case 0 -> 36;
            case 1 -> 17;
            case 2 -> 35;
            case 3 -> 42;
            case 4 -> 14;
            case 5 -> 13;
            case 6 -> 44;
            case 7 -> 60;
            case 8 -> 6;
            case 9 -> 23;
            case 10 -> 43;
            case 11 -> 5;
            case 12 -> 30;
            case 13 -> 53;
            case 14 -> 55;
            case 15 -> 48;
            case 16 -> 16;
            case 17 -> 50;
            case 18 -> 7;
            case 19 -> 63;
            case 20 -> 41;
            case 21 -> 2;
            case 22 -> 12;
            case 23 -> 1;
            case 24 -> 61;
            case 25 -> 18;
            case 26 -> 47;
            case 27 -> 45;
            case 28 -> 10;
            case 29 -> 34;
            case 30 -> 39;
            case 31 -> 38;
            case 32 -> 32;
            case 33 -> 59;
            case 34 -> 11;
            case 35 -> 49;
            case 36 -> 3;
            case 37 -> 27;
            case 38 -> 51;
            case 39 -> 22;
            case 40 -> 29;
            case 41 -> 28;
            case 42 -> 21;
            case 43 -> 37;
            case 44 -> 9;
            case 45 -> 19;
            case 46 -> 0;
            case 47 -> 46;
            case 48 -> 54;
            case 49 -> 4;
            case 50 -> 40;
            case 51 -> 20;
            case 52 -> 52;
            case 53 -> 57;
            case 54 -> 24;
            case 55 -> 58;
            case 56 -> 62;
            case 57 -> 15;
            case 58 -> 56;
            case 59 -> 31;
            case 60 -> 26;
            case 61 -> 25;
            case 62 -> 33;
            default -> 8;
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
        ShortListHudElement.I[n3] = new String(cArray);
        return n3;
    }

    private static void k() {
        Object[] objectArray = H;
        H[0] = "M{-\u000b\u0005\u0016Qa/W\u001f\u0002AbdF\u001b\nGg>\u000b\u0016\u0013K',@\u0016\u0017W{/\u000b\u001f\u0016F'\u0019M\u0018\u0011VE#V\u0003+Wm\u000fI\u0012\u000eGg>";
        objectArray[1] = Double.TYPE;
        ShortListHudElement.I[1] = "java/lang/Double";
        objectArray[2] = "O\u0005n\u0005dHS\u001flY~\\C\u001c'HzTE\u0019}\u0005wMIYoNwIU\u0005l\u0005~HDYA^rxL\u0012dNxI";
        objectArray[3] = "i\u0006\u0000e\rru\u001c\u00029\u0017fe\u001fI(\u0013nc\u001a\u0013e\u001ewoZ\u0015.\u0011cc\u0006I-\u0010irZ.\r\u0010ir&\u0002%\u001bbt\u0011\u0015";
        objectArray[4] = "C#'|\u001ddH,63~i]!9XKkL2%t\\f";
        objectArray[5] = " g\u000eq\u0002\u0010 g\u0019-\u000e\u001f:,\u00193\u000e\n=]In_";
        objectArray[6] = "\u0001\u0017\u0013I4\u0011\u0001\u0017\u0004\u00158\u001e\u001b\\\u0004\u000b8\u000b\u001c-PSo";
        objectArray[7] = "iD";
        objectArray[8] = "\u00135-\u0013iU\u00135:OeZ\t~:QeO\u000e\u000fo\u000e<";
        objectArray[9] = "\u0004\u0000_\tLd\u0018\u001a]UVp\b\u0019\u0016DRx\u000e\u001cL\t_a\u0002\\\u007fKQs\n\u001eK";
        objectArray[10] = "2\u0012Q+D).\bSw^=>\u000b\u0018fZ58\u000eB+W,4NE`B(4\u000eQ+u31\u000fDVS()\tXb";
        objectArray[11] = "uK64>\u0012h^n\u0016\u007f\u001fpX";
        objectArray[12] = "(o}I%?4u\u007f\u0015?+$v4\u0004;#\"snI6:.3h\u00029.\"o4.\u0005/)y\u007f\u00156(+x(#";
        objectArray[13] = "HJ\u0005>^\u0000TP\u0007bD\u0014DSLs@\u001cBV\u0016>M\u0005N\u0016\u0010uB\u0011BJLY~\u0010I\\\u0007bI\u0007\u0015|";
        objectArray[14] = "Z1f\u00055@l\u0014f\u0005\"\u001c`\u001b|N\"\u0002`\u000e{?s[7L3";
        objectArray[15] = "1eM\u001f9\n-\u007fOC#\u001e=|\u0004R$\r;9YT?\u000b7yM\u001f\u0018\u001a*cC_,";
        objectArray[16] = "U;IxyD^4X7\u0018JU?\\m";
        objectArray[17] = "4o\u007fh494oh486.$h*8#)U9soa";
        objectArray[18] = "##@!~s(,Qn\u0003k;+X'";
        objectArray[19] = "BOI\\|>I@X\u0013\u001f3\\F";
        objectArray[20] = "NqIs3fNq^/?iT:^1?|SK\bok?";
        objectArray[21] = "H^\u0017'S}TD\u0015{IiDG^jNzB\u0002\u0003lU|NB\u0017'dfRA#lU|NB\u0017";
        objectArray[22] = "LO>\u0006~\"PU<Zd6@VwK`>FS-\u0006m'J\u0013?Mm#VO<\u0006d\"G\u0013\u0011]h\u0012OX4Mb#\u0007|5Ak9NX7\\";
        objectArray[23] = Integer.TYPE;
        ShortListHudElement.I[23] = "java/lang/Integer";
        objectArray[24] = "x6/'{\u0002d,-{a\u0016t/fje\u001er*<'h\u0007~j.lh\u0003b6-'a\u0002sj\u001baf\u0005c\b!z}?b \rel\u001ar*<-;";
        objectArray[25] = "&|";
        objectArray[26] = "\u001bxD\n\\6\u0007bFVF\"\u0017a\rGB*\u0011dW\nO3\u001d$EAO7\u0001xF\nF6\u0010$pLA1\u0000FJWZ\u000b\u0001nfHK.\u0011dW\u0000z&\f~b\\G0";
        objectArray[27] = "?x$n,2?x32 =%33, (\"Besuc";
        objectArray[28] = "z\u001cX\r\u0006ef\u0006ZQ\u001cqv\u0005\u0011@\u0018yp\u0000K\r\u0015`|@mV\u0007xp\u001cwB\u0017{T>v";
        objectArray[29] = "x5 \u0007N\u0010d/\"[T\u0004t,iJP\fr)3\u0007]\u0015~i4PO\u0011r*i`t\u0010s\n&G]\u0002r5";
        objectArray[30] = Boolean.TYPE;
        ShortListHudElement.I[30] = "java/lang/Boolean";
        objectArray[31] = "\t\"U\u0016Yw\u00158WJCc\u0005;\u001c[Gk\u0003>F\u0016Bo\u0016<\u001cJNl\u00025@\u0016\u0246";
        objectArray[32] = "\u0016\u0019+\u0012@\u0013 <+\u0012WO,31YWQ,&6(\u0006\b{d~";
        objectArray[33] = "-\nD\u00073Z3\u0002^H{Z)\bF\u000frAi)]\tqJ&\u0005a\u0013m_+\u0002W\u0014";
        objectArray[34] = "Ou\u0006\u0015o\u0013So\u0004Iu\u0007ClOXr\u0014E)\u0014Ot\nS)2Oo\u000fN`4Ot\nS";
        objectArray[35] = "x\u000fQ$4\u001bd\u0015Sx.\u000ft\u0016\u0018i)\u001crSPo'\u001ab\u000fS$\u000f(r\u001cB\u007f4\u000bT\u0012Xl/\tb\u000fWh*\u000b";
        objectArray[36] = "j08+uOC\t$1w\u0013Y\u001d42<\u0002^\u000e2wa\u0004E\b>7uOb\u0019#-{\u000fVG";
        objectArray[37] = Void.TYPE;
        ShortListHudElement.I[37] = "java/lang/Void";
        objectArray[38] = "\u0014\u001av@\f\fH\u0013m\u000fe[F_TY\u0001IF#5L\u0000K\u0011AmK\u0002\u000b+";
        objectArray[39] = "yS!%\t?2\u0012z`ml$V\u001au\u000bo$P-bm2-D\"wU~tE\u007f\u0018";
        objectArray[40] = "+\u0001M%;pg\u000e.<\u0003*lB\u001f)8!?\u0000\u0016U8+hMRn3x*D.";
        objectArray[41] = "\u0011Riz\u00029]]\n\u0129:=\u000eHpe\u000bi\r\u0011`";
        objectArray[42] = "&\u0006<p95u\u001b+/[1)\n\u000677\u001b-\u0010/%6$D\u0015+) ?*\u001a9:a^";
        objectArray[43] = "\u0014E\u001946qG\t\u0006>\u0007nI\u0015\u001c P9\u0017BDL;{U\u001dB#n|Q@";
        objectArray[44] = "-e\u0013[\u001f\u0003t}\u001a\u0006s\t)~<\r\u0017\u001b)\u0002\b\u0006\u0001W%`\u0005Z\u001f\u0018D";
        objectArray[45] = "\u0005~1sv[IqRH\t\u007f=J\u0005X\u0003b1Y\u001b_\t`/H\u0015F\u0016}>N\u0014_NQDx.`1_\u001a2*";
        objectArray[46] = "\u0004qY\u0004 XXxBKI\u001bV4l\u00101\u0000R\u0001A\u0010.\u001fV$%\u0010yZ@yA\u0011t_WH\u001aM5\u0010RpFD._;";
        objectArray[47] = "_Sg\u0004\u001e\u0003\u0003Z|Kw@\r\u0016E\u0015\fZ\n\u000b\u007f\u0015\u000bJ`\fv\t\u0019A\u0005\r\u007f\u001dN;_Sg\u0004\u001e\u0003\u0003Z|Kw";
        objectArray[48] = "hs\u0003N Y#'\u0006\u001b\u001d[?4;^gU4'?CqH2H\f\u0019eZ+1]AwVRq\tCg]?r\u001fXy4";
        objectArray[49] = "a\r\u001b\\\u0007%%\n\u001fOv\u0114X\u0015\b\f\u001a3>\u000e\tXGK";
        objectArray[50] = "\u007fV@Kk\u0003}O\u0014\bP\u0016z^/N9\u0012iGBM/\tw.\u0016\u001e1\tzC\u0015\b*\u0017\u0013\u0017F\u0016*\u001a~\u0014P\r4s";
        objectArray[51] = "S8yqk\u000b\u0000tf{Z\u0014\u000eh|e\rCQ5'\tg\u0005Ui&1:\u0002\u0011`";
        objectArray[52] = " |L4\"A.\"\u00060A[&<W/-iq\u007f\tvx>&~H7+\u0005+,Y6A";
        objectArray[53] = "F7TM\u0004\u0003\n87TL\u0003@JY\u0001NS^uNF\\\\";
        objectArray[54] = "IN\u007f3}MG\u001057\u001eWO\u000ed(re\u001eI8p&2NI|!gK\u001f\u0011n-\u001e_\u001c\r{%%RN\u001czO";
        objectArray[55] = "#%wHxoo*\u0014\u0164@779nQ-4!\"p";
        objectArray[56] = "#\u0001\u001909<g\u0006\u001d#H=w\u0005?5)=|\u001c\u001b74RtH\u0012ku/xD\b;H";
        objectArray[57] = "j?Zeg\u001fp.\u001eq[\u0003`0@`'\u0014w\u0004Lg'\u0018k0Z\u001b#E\u007fd_z5A}5!c$\u0005sfJx?\u00061_";
        objectArray[58] = "KERO\u001fXDWA\u000e~WStQY\u001b[cOUS\u0004mYNZY\u00126L\u0018\u000bOORM\u0015\u000eX~";
        objectArray[59] = "JO>\u0000\u00053\u000eH:\u0013t2\u001eK\u001d\u0000\u000f%\u0017^ '\u001d8\u001e7=Z\f3\nNl\u0002\u001e?s";
        objectArray[60] = "\u001bNm4k\u0016\u0017BwdV\f\u000f\u0013hh?\u000fu\u0010`jn\u0007N\u0012ce3k";
        objectArray[61] = "\t+^\u0018\f\u001cE$=\u0007Y\u0001?1X\u0010S\u001b\u00190A\u00134\u0018\u00161G\u0007\u0005L\u0015hWh";
        objectArray[62] = "\u0011]6nwc]RU\u047bO;\u0005A/w\"8\u0013Z1";
        objectArray[63] = "a:8\u0010L\u000b%=<\u0003=\n5>\u0019\u0016[\u0019\u0002/1\u001dP\u001f58WK\u0006\u00064\u007f:\u0000R\u0003aB";
        objectArray[64] = "9\n#\t2ffK M\t\u0228]\u0019`\fgt$H8\u001ek\r1N#\u001apt`\u00161\u0016\t";
        objectArray[65] = "FHX*,\u0001\nG;\u0242\u0014_\u0002IK3,\u0003\u000bR\u0004";
        objectArray[66] = "ZWe\t\u000f\f\u0002PgI5\u0001\bWZ9\u007fn\nBdNYU\bAk\u00135";
        objectArray[67] = "\f/\u0019 6\fR.T2\rbm.\u000b+t\tSp\nff";
        objectArray[68] = "{4,O\u0019|vf=Ns\"{v3W\u001f\u0010/2c\rIG}6(L\u00108shbHs*(u,ZH'zd-0";
        objectArray[69] = "\u001fq\u001d\u000f\u0001&\u0007>\u001a\u00061m$1\u0001\u0015Z!:'\u0018EV;\u0010b\u001a\u0014J!\u00124\u0000\u0000Z\"S%\u0004\b\\'\u0003b\t\u0011Pm\u0011#\t\u0015L;\u0012b\u0000\u0014]m?3\f$U,\u001a#\u0006\u0015\u001d\b\u001b/\u000f\u000fT,\u00192`\tMp\u00136\u0006\u0012L$N";
        objectArray[70] = "\u001fkh (/Sd\u000b?}2=wg,pN[\u007fj*y#Xiq4\u0010";
        objectArray[71] = "/\u0013i\u000f;,#Zl\u0016JgHG8\u0014$21\u0016`\u0006(K$\u0010{\u000232uHi\u000eJ";
        objectArray[72] = "bY\fJU<<XAXneyU\u001fU\u0007f\u0003V\u0017WVn8T\u0014X\u000b\u0002";
        objectArray[73] = "\rq%\u000fe\u0000F% ZX\u0001M#98$\u0017V,)c:RE47_<U\u00073FZ1\fM#+Y'\u0017SJ\u007f\n9\u0017^'|\u001c\"\t7%/\u0007`\u0001\f',\b=m\u000e#'\u00191\u0000\r5<\u0007X";
        objectArray[74] = "J\u007f\"\u001c\u001b\u0014\u0001+'I&\u0016\u001d8\u000f\u0017@\u00050) \u001fF\u0005p}(\u0011\\\u0010\u001d~>\nBy";
        objectArray[75] = "R\u001dsQ+e\u0007\u0017{V\u0013l\u0007q(\u0014rq]\u0000{Xm{";
        Object[] objectArray2 = objectArray;
        objectArray[76] = "|LSE\u0019\u000er\u0012\u0019Az\u001ez\fsE\u0000\u0010q\u001f(UA\ty\tQ\u0004\u0019\u001bup";
    }

    private static Class P(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ShortListHudElement.O(l, l2);
            object = H[n];
            try {
                if (!(object instanceof String)) break block2;
                ShortListHudElement.H[n] = clazz = Class.forName(I[n]);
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
        Field field = ShortListHudElement.u(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ShortListHudElement.v(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field Q(long l, long l2) {
        int n = ShortListHudElement.O(l, l2);
        Object object = H[n];
        if (object instanceof String) {
            String string = I[n];
            int n2 = string.indexOf(8);
            Class clazz = ShortListHudElement.P(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ShortListHudElement.P(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ShortListHudElement.u(clazz3, string2, clazz2)) != null) {
                    ShortListHudElement.H[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ShortListHudElement.v(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ShortListHudElement.H[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ShortListHudElement.P(1173524069810515L, 0L);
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
        Method method = ShortListHudElement.u(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ShortListHudElement.v(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method R(long l, long l2) {
        int n = ShortListHudElement.O(l, l2);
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
                clazz3 = ShortListHudElement.P(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ShortListHudElement.P(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ShortListHudElement.u(clazz, string, clazz2, n2, classArray2)) != null) {
                        ShortListHudElement.H[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ShortListHudElement.P(1173524069810515L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ShortListHudElement.v(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ShortListHudElement.H[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ShortListHudElement.P(1173524069810515L, 0L);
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
            if (c == 'G' || c == 'k' || c == 'L' || c == 'M') {
                field = ShortListHudElement.Q(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'G' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'k' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'L' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ShortListHudElement.R(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'g' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 't' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ShortListHudElement.k(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite p(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/ShortListHudElement" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ShortListHudElement.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ShortListHudElement.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ShortListHudElement.class, "k", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T k(Object... args) { return null; }
    static <T> T p(Object... args) { return null; }
}

