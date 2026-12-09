/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.IOException;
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
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_11910;
import net.minecraft.class_151;
import net.minecraft.class_332;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.gui.IMixinScreen;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.client.impl.GlobalsImpl8;
import org.rusherhack.client.impl.RusherhackImpl38;
import org.rusherhack.client.impl.HudManagerImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class RusherhackImpl54
extends GlobalsImpl8 {
    private final HudManagerImpl method12;
    public static IGraphic field298;
    private static final long a;
    private static final String[] d;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] h;
    private static final Map i;
    private static final Object[] l;
    private static final String[] m;

    @Override
    public boolean method_25404(class_11908 class_119082) {
        boolean bl;
        block5: {
            RusherhackImpl54 c_ECFE96;
            block6: {
                long l = a ^ 0x6F4BE25CDDAFL;
                c_ECFE96 = this;
                class_11908 class_119083 = class_119082;
                int n = class_119083.comp_4795();
                int n2 = class_119083.comp_4796();
                int n3 = class_119083.comp_4797();
                int n4 = GlobalsImpl8.field501();
                try {
                    try {
                        bl = RusherhackImpl49.field381.invoke130().getHudHandler().keyTyped(n, n2, n3);
                        if (n4 != 0) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl54.a(class_1512);
                    }
                    return (2 ^ 3) != 0;
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl54.a(class_1513);
                }
            }
            bl = super.method_25404(class_119082);
        }
        return bl;
    }

    @Override
    public void method_25419() {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0x5861ABA81F48L;
                    RusherhackImpl54 c_ECFE96 = iReferenceable;
                    int n = GlobalsImpl8.field418();
                    c_ECFE96.method_25406(new class_11909(0.0, 0.0, new class_11910(3 ^ 3, 2 & 5)));
                    IReferenceable iReferenceable = RusherhackImpl49.field381.invoke130().getHudTheme();
                    RusherhackImpl49.field381.invoke69().saveConfig(RusherhackImpl49.field381.invoke130().field620((ITheme)iReferenceable));
                    RusherhackImpl49.field381.invoke69().saveConfig(RusherhackImpl49.field381.invoke5().invoke46());
                    super.method_25419();
                    int n2 = n;
                    try {
                        try {
                            if (n2 != 0) break block4;
                            if (!Setting.string140()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw RusherhackImpl54.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw RusherhackImpl54.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    @Override
    public boolean method_25400(class_11905 class_119052) {
        boolean bl;
        block5: {
            RusherhackImpl54 c_ECFE96;
            block6: {
                long l = a ^ 0x76FC3F91944EL;
                c_ECFE96 = this;
                int n = GlobalsImpl8.field501();
                class_11905 class_119053 = class_119052;
                int n2 = class_119053.comp_4793();
                class_119053.comp_4794();
                int n3 = n;
                try {
                    try {
                        bl = RusherhackImpl49.field381.invoke130().getHudHandler().charTyped((char)n2);
                        if (n3 != 0) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl54.a(class_1512);
                    }
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl54.a(class_1513);
                }
            }
            bl = super.method_25400(class_119052);
        }
        return bl;
    }

    @Override
    public void method_25394(class_332 object, int n, int n2, float f) {
        long l = a ^ 0x74F17792164L;
        RusherhackImpl54 c_ECFE96 = object2;
        Object object2 = object;
        object = c_ECFE96;
        super.method_25394((class_332)object2, n, n2, f);
        object2 = new RenderContext((class_332)object2, f);
        RusherhackImpl54.d("\u00ea", (Object)RusherhackImpl54.d("\u00ea", (Object)RusherhackImpl54.d("\u00ea", (Object)RusherhackImpl54.d("O", (long)6343282037335600956L, (long)l), (long)6349010267351648613L, (long)l), (long)6348706117394176128L, (long)l), (Object)object2, (double)n, (double)n2, (long)6348011816569657398L, (long)l);
        RusherhackImpl54.d("\u00ea", (Object)RusherhackImpl54.d("\u00ea", (Object)RusherhackImpl54.d("\u00ea", (Object)RusherhackImpl54.d("O", (long)6343282037335600956L, (long)l), (long)6349010267351648613L, (long)l), (long)6349143145602058616L, (long)l), (Object)object2, (double)n, (double)n2, (long)6342210203524192016L, (long)l);
    }

    public RusherhackImpl54() {
        super("Hud Editor");
        RusherhackImpl54 c_ECFE96;
        long l = a ^ 0x7682FB511B45L;
        RusherhackImpl54 c_ECFE962 = this;
        long unused0 = 0x4DD38AB1FDF55D3EL ^ l;
        try {
            long unused1 = 0x540D98C5CE04468CL ^ l;
            field298 = new VectorGraphic(RusherhackImpl38.U("<enc:18fb5226>"), (int)64, (int)64);
            c_ECFE962.R(field298);
            c_ECFE96 = c_ECFE962;
        }
        catch (IOException iOException) {
            long unused2 = 0x1E9294E8EC9568F3L ^ l;
            Object[] objectArray = new Object[2 ^ 3];
            objectArray[3 >> 2] = iOException;
            RusherhackImpl54.d("\u00ea", (Object)RusherhackImpl49.field591, (Object)"Failed to load HudEditor icon", (Object)objectArray, (long)7078348395727790528L, (long)l);
            c_ECFE96 = c_ECFE962;
        }
        c_ECFE96.method12 = RusherhackImpl49.field381.invoke5();
    }

    @Override
    public void invoke41(class_332 class_3322, int n, int n2, float f) {
        float f2 = f;
        RusherhackImpl54 c_ECFE96 = this;
    }

    @Override
    public float string48() {
        long l = a ^ 0x2E6CA7AF4258L;
        return RusherhackImpl49.field381.invoke130().getHudHandler().getHudManagerPanel().getScale();
    }

    @Override
    public boolean method_25406(class_11909 class_119092) {
        long l = a ^ 0x3D27211C8A60L;
        RusherhackImpl54 c_ECFE96 = this;
        class_11909 class_119093 = class_119092;
        double d = class_119093.comp_4798();
        double d2 = class_119093.comp_4799();
        int n = class_119093.method_74245();
        RusherhackImpl49.field381.invoke130().getHudHandler().mouseReleased(d, d2, n);
        super.method_25406(class_119092);
        return 5 >> 2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void method_25426() {
        RusherhackImpl54 c_ECFE96;
        block10: {
            RusherhackImpl54 c_ECFE962;
            block11: {
                Globals globals;
                block13: {
                    int n;
                    block12: {
                        long l = a ^ 0x5DE0E0EBC1F2L;
                        c_ECFE962 = globals2;
                        Globals globals2 = RusherhackImpl49.field381.invoke130().getHudHandler().getHudManagerPanel();
                        n = GlobalsImpl8.field418();
                        try {
                            try {
                                try {
                                    c_ECFE96 = c_ECFE962;
                                    if (n == 0) break block10;
                                    if (((IMixinScreen)((Object)c_ECFE96)).isInitialized()) break block11;
                                }
                                catch (class_151 class_1512) {
                                    throw RusherhackImpl54.a(class_1512);
                                }
                                globals = globals2;
                                if (n == 0) break block12;
                            }
                            catch (class_151 class_1513) {
                                throw RusherhackImpl54.a(class_1513);
                            }
                            if (globals == null) break block11;
                        }
                        catch (class_151 class_1514) {
                            throw RusherhackImpl54.a(class_1514);
                        }
                        globals = globals2;
                    }
                    try {
                        try {
                            if (n == 0) break block13;
                            if (((ElementHandlerBase)globals).positionsInitialized) break block11;
                        }
                        catch (class_151 class_1515) {
                            throw RusherhackImpl54.a(class_1515);
                        }
                        globals = globals2;
                    }
                    catch (class_151 class_1516) {
                        throw RusherhackImpl54.a(class_1516);
                    }
                }
                ((ElementHandlerBase)globals).setDefaultPositions();
            }
            c_ECFE96 = c_ECFE962;
        }
        super.method_25426();
    }

    @Override
    public boolean method_16803(class_11908 object) {
        RusherhackImpl54 c_ECFE96 = object2;
        Object object2 = object;
        object = c_ECFE96;
        return super.method_16803((class_11908)object2);
    }

    @Override
    public boolean method_25401(double d, double d2, double d3, double d4) {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x4D09643C6239L;
                int n = GlobalsImpl8.field418();
                try {
                    try {
                        bl = RusherhackImpl49.field381.invoke130().getHudHandler().mouseScrolled(d, d2, d4);
                        if (n == 0) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl54.a(class_1512);
                    }
                    return 5 >> 2;
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl54.a(class_1513);
                }
            }
            bl = super.method_25401(d, d2, d3, d4);
        }
        return bl;
    }

    @Override
    public boolean method_25402(class_11909 class_119092, boolean bl) {
        boolean bl2;
        block12: {
            block13: {
                int n;
                block10: {
                    int n2;
                    double d;
                    double d2;
                    block11: {
                        long l = a ^ 0x671F290CB453L;
                        n = GlobalsImpl8.field418();
                        RusherhackImpl54 c_ECFE96 = this;
                        class_11909 class_119093 = class_119092;
                        d2 = class_119093.comp_4798();
                        d = class_119093.comp_4799();
                        n2 = class_119093.method_74245();
                        try {
                            try {
                                bl2 = super.method_25402(class_119092, bl);
                                if (n == 0) break block10;
                                if (bl2) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw RusherhackImpl54.a(class_1512);
                            }
                            return (2 ^ 3) != 0;
                        }
                        catch (class_151 class_1513) {
                            throw RusherhackImpl54.a(class_1513);
                        }
                    }
                    bl2 = RusherhackImpl49.field381.invoke130().getHudHandler().mouseClicked(d2, d, n2);
                }
                try {
                    try {
                        if (n == 0) break block12;
                        if (bl2) {
                        }
                        break block13;
                    }
                    catch (class_151 class_1514) {
                        throw RusherhackImpl54.a(class_1514);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1515) {
                    throw RusherhackImpl54.a(class_1515);
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    @Override
    public void method_16014(double d, double d2) {
        long l = a ^ 0x640344B06D44L;
        RusherhackImpl49.field381.invoke130().getHudHandler().mouseMoved(d, d2);
    }

    @Override
    public void method_25393() {
        super.method_25393();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(5573262385595585651L, -5268720922685536179L, MethodHandles.lookup().lookupClass()).a(241375713120337L);
        l = new Object[77];
        m = new String[77];
        RusherhackImpl54.c();
        f = new HashMap(13);
        long l = a ^ 0x185C422DD54L;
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
        String string = "S\u0080\n\u00cf\u0007\u00b2\u0007\u00ed+*|x\u00b3\u0007F$\\\u0088\u00fci\u0081]\u0003\"\u00bdI\u00e7\"\u008a\u00b1\u0006h\u00b9X\u00caQ\u0082\u0019\u00b61\u0013\u00fd\t\u00e7=\u008f\ts(\u00ed\u00d8\u00a2\u00ca\u00f88\u00dc\u0007\u0012\u00ad\u0095\u0002\u00fa\u0018\u0005\u0093\u0014 \u0082\u0089\u0084E)\u0087;\u00ef\u00b7\u00c2\u00dbd\u00f6 \u00ca\u008c\u0005=\u001e\u00e8M\u00f9'\u0082JK\u0091\u00f6\u00b8\u000b=\u00b0V\u00bc4\u0007\u0097(\u001f%\u00cd\u00a8\u00af\u00feG\u00d10\u00f8\u00b6%\u0080\u0016\u0091\t\u00d0%&\u00c3\u00a9\u00a2\u009c\u00c4R%\u0098\u00f1\u00d2pD\u00cd\u00ce\u00b6l<J\u0011+\u00ca \u0005n\u00a8x\u008ak1oe\u00a3\u00d1\u0090\u0089\u001b\u00d3\u00ca";
        int n2 = "S\u0080\n\u00cf\u0007\u00b2\u0007\u00ed+*|x\u00b3\u0007F$\\\u0088\u00fci\u0081]\u0003\"\u00bdI\u00e7\"\u008a\u00b1\u0006h\u00b9X\u00caQ\u0082\u0019\u00b61\u0013\u00fd\t\u00e7=\u008f\ts(\u00ed\u00d8\u00a2\u00ca\u00f88\u00dc\u0007\u0012\u00ad\u0095\u0002\u00fa\u0018\u0005\u0093\u0014 \u0082\u0089\u0084E)\u0087;\u00ef\u00b7\u00c2\u00dbd\u00f6 \u00ca\u008c\u0005=\u001e\u00e8M\u00f9'\u0082JK\u0091\u00f6\u00b8\u000b=\u00b0V\u00bc4\u0007\u0097(\u001f%\u00cd\u00a8\u00af\u00feG\u00d10\u00f8\u00b6%\u0080\u0016\u0091\t\u00d0%&\u00c3\u00a9\u00a2\u009c\u00c4R%\u0098\u00f1\u00d2pD\u00cd\u00ce\u00b6l<J\u0011+\u00ca \u0005n\u00a8x\u008ak1oe\u00a3\u00d1\u0090\u0089\u001b\u00d3\u00ca".length();
        int n3 = 80;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = RusherhackImpl54.b(byArray3).intern();
            if ((n4 += n3) >= n2) break;
            n3 = string.charAt(n4);
        }
        d = stringArray;
        e = new String[3];
        i = new HashMap(13);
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
        String string2 = "\u00a5\u00cb\u0084\u000f\u00a0\u00de\ra\u00aa\u00e6S\u0095\fn\u00ef\u00a1";
        int n7 = "\u00a5\u00cb\u0084\u000f\u00a0\u00de\ra\u00aa\u00e6S\u0095\fn\u00ef\u00a1".length();
        int n8 = 0;
        do {
            byte[] byArray6 = string2.substring(n8, n8 += 8).getBytes("ISO-8859-1");
            int n9 = n6++;
            long l2 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
            byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n9] = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[2] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
        } while (n8 < n7);
        g = lArray;
        h = new Integer[2];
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x77B0;
        if (e[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl54", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = d[n2].getBytes("ISO-8859-1");
            RusherhackImpl54.e[n2] = RusherhackImpl54.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RusherhackImpl54.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl54" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4C8D;
        if (h[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = g[n2];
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
                throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl54", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            RusherhackImpl54.h[n2] = n3;
        }
        return h[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = RusherhackImpl54.b(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl54" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (m[n3] != null) {
            return n3;
        }
        Object object = RusherhackImpl54.l[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 40;
            case 1 -> 13;
            case 2 -> 35;
            case 3 -> 45;
            case 4 -> 58;
            case 5 -> 38;
            case 6 -> 9;
            case 7 -> 0;
            case 8 -> 42;
            case 9 -> 23;
            case 10 -> 43;
            case 11 -> 16;
            case 12 -> 26;
            case 13 -> 15;
            case 14 -> 62;
            case 15 -> 44;
            case 16 -> 6;
            case 17 -> 27;
            case 18 -> 33;
            case 19 -> 30;
            case 20 -> 52;
            case 21 -> 20;
            case 22 -> 55;
            case 23 -> 32;
            case 24 -> 2;
            case 25 -> 10;
            case 26 -> 47;
            case 27 -> 37;
            case 28 -> 61;
            case 29 -> 63;
            case 30 -> 31;
            case 31 -> 54;
            case 32 -> 49;
            case 33 -> 41;
            case 34 -> 19;
            case 35 -> 60;
            case 36 -> 12;
            case 37 -> 21;
            case 38 -> 28;
            case 39 -> 14;
            case 40 -> 36;
            case 41 -> 50;
            case 42 -> 11;
            case 43 -> 29;
            case 44 -> 22;
            case 45 -> 59;
            case 46 -> 8;
            case 47 -> 25;
            case 48 -> 17;
            case 49 -> 46;
            case 50 -> 51;
            case 51 -> 7;
            case 52 -> 4;
            case 53 -> 24;
            case 54 -> 3;
            case 55 -> 56;
            case 56 -> 48;
            case 57 -> 39;
            case 58 -> 57;
            case 59 -> 53;
            case 60 -> 18;
            case 61 -> 5;
            case 62 -> 34;
            default -> 1;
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
        RusherhackImpl54.m[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = l;
        l[0] = "\u0006>$\u001f},\u001a$&Cg8\n'mRc0\f\"7\u001fn)\u0000b6X!1\u001c(myz=!--Uc<\u001b\u000e\"Bj";
        objectArray[1] = Double.TYPE;
        RusherhackImpl54.m[1] = "java/lang/Double";
        objectArray[2] = Boolean.TYPE;
        RusherhackImpl54.m[2] = "java/lang/Boolean";
        objectArray[3] = "\u007fE\bV0[c_\n\n*Os\\A\u001b.GuY\u001bV\u041d";
        objectArray[4] = "\u001c,\u001ae=\\\u00006\u00189'H\u00105S(#@\u00160\te&D\u00032S\u04eb";
        objectArray[5] = "\b{q\u0002\n\u001d\u0014as^\u0010\t\u0004b8O\u0014\u0001\u0002gb\u0002\u0011\u0005\u0017e8\u0168";
        objectArray[6] = "\u001aHh\bGy\u001aH\u007fTKv\u0000\u0003\u007fJKc\u0007r-\u0013\u001b";
        objectArray[7] = "#\rp%\tD?\u0017ry\u0013P/\u00149h\u0017X)\u0011c%\u0012\\<\u00139\u0118";
        objectArray[8] = Integer.TYPE;
        RusherhackImpl54.m[8] = "java/lang/Integer";
        objectArray[9] = "ldd\u001bM\u0019ldsGA\u0016v/sYA\u0003q^!\u0004\u0019@;";
        objectArray[10] = "v\u0002\u000f\u001f\u0013bj\u0018\rC\tvz\u001bFR\r~|\u001e\u001c\u001f\bzi\u001cF\u0459";
        objectArray[11] = "\u0000\u0000D\u007f?j\u001c\u001aF#%~\f\u0019\r2!v\n\u001cW\u007f$r\u001f\u001e\r\u04a3";
        objectArray[12] = "sk\to\\\toq\u000b3F\u001d\u007fr@\"B\u0015yw\u001aoO\fu7\u001c$@\u0018yk@\u0013K\u0012x|\u001c\u0002A\u0012h|\u00165";
        objectArray[13] = Void.TYPE;
        RusherhackImpl54.m[13] = "java/lang/Void";
        objectArray[14] = " x\rqV1 x\u001a-Z>:3\u001a3Z+=BHn\u0002hv";
        objectArray[15] = "`wH\u001aYf|mJFCrln\u0001WGzjk[\u001aJcf+Z]\u0005Vc`BQEgGdAPGv}GNGN";
        objectArray[16] = "fx\u0013\\\u001d\u0006zb\u0011\u0000\u0007\u0012jaZ\u0011\u0003\u001ald\u0000\\\u000e\u0003`$\u0015\u0011\f\u0016zy\u001b\u0000\u001c]n\u007f\u001d\\&>`r\u001d\u001c<\u0010{o\u0011\u001c";
        objectArray[17] = "\u0015\u001dQNW\u001b\t\u0007S\u0012M\u000f\u0019\u0004\u0018\u0003I\u0007\u001f\u0001BND\u001e\u0013AC\t\u000b\u001e\u001b\u0001S\f\u000b>\u001b\u0001S\fm\u000f\u0014\u000bZ\u0005W,\u001b\u001cS";
        objectArray[18] = Float.TYPE;
        RusherhackImpl54.m[18] = "java/lang/Float";
        objectArray[19] = "73LL\u001cF+)N\u0010\u0006R;*\u0005\u0001\u0001A=oX\u0007\u001aG1/LL=V,5B\f\t";
        objectArray[20] = "OUtRL\nSOv\u000eV\u001eCL=\u001fR\u0016EIgRW\u0012PK=\u0087";
        objectArray[21] = "0a!XN\u0013,{#\u0004T\u0007<xh\u0015P\u000f:}2X]\u00166=%\u0019R\u00006th5S\b9z!\u0003N\u0007+z)\u0018";
        objectArray[22] = "+Yt\fL#7CvPV7'@=AR?!Eg\fW;4G=\u0505";
        objectArray[23] = "\u0007\u0005\u001ek\u001d\u0014\u001b\u001f\u001c7\u0007\u0000\u000b\u001cW&\u0003\b\r\u0019\rk\u000e\u0011\u0001Y\f,A\u0015\u0000\u0012\u0014 A(<\u001f\u001c(\n";
        objectArray[24] = "<@kb!\f Zi>;\u00180Y\"/<\u000b6\u001c`#4\u001e:\\kb\u001a5<U";
        objectArray[25] = ">\u0016\u001dHLJ5\u0019\f\u00071R&\u001e\u0005N";
        objectArray[26] = "C\\Z*\tg6|Q%\u0018(WrZ.\u001cr#";
        objectArray[27] = " .$\u0019d\u0004<4&E~\u0010,7mTz\u0018*27\u0019\u007f\u001c?0m\u039e";
        objectArray[28] = "18qdX?-\"s8B+=!8)F#;$bdK:7dd/D.;88-X+.\"\u007f)\u0004\u0003\u00198w:B#=";
        objectArray[29] = "Kc\u000b:\u0018\u0001Wy\tf\u0002\u0015GzBw\u0005\u0006A?\u0000{\r\u0013M\u007f\u000b:&\u001bCv\tf";
        objectArray[30] = "}\u0012o\u001d\u001a>a\bmA\u0000*q\u000b&P\u0004\"w\u000e|\u001d\t;{N}ZF<{\u000el\\\u001feE\tfW\u0007<Q\u000ffG\r%f(i]\f'w\u0012JR\u001b.";
        objectArray[31] = Character.TYPE;
        RusherhackImpl54.m[31] = "java/lang/Character";
        objectArray[32] = "lskJ\b\fls|\u0016\u0004\u0003v8|\b\u0004\u0016qI.U\\U7";
        objectArray[33] = "cga`\t\u0005hhp/h\u000bcctu";
        objectArray[34] = "\u0016E6V\r)\u0016@4*\u000bp\u0005C6q\u0005m\u001f\\?G\u0002\u0017A\u00065E\u0011rDQ6\u0012n.FV4U\u000b+\u0011Uc*W)\u0016W$OR~\u0015\u0000[\u0013\u000bs\u0005\u0006=\u0011\u0002n\u00138";
        objectArray[35] = "\"o|a4\u001dxqxq]OtveTa\u001b\",\u001d=f\\n.{n \u001ck\u0013";
        objectArray[36] = "S\u0005tG0\u0014C\u00147[Z\u0010W\t\tN4\u0002G\u00119{=\u0010[\t$D<\u0010:D\"F'\b\\\u0016zG!k";
        objectArray[37] = "k2c\u0019\u0002*2&f\n{\u0576Qq|\u0017E77:l\u001b@I";
        objectArray[38] = "\u0016tF\u001b\u0006\u001f\u0016jFXt\u0019\u0007WJ\u0003\b\u0019\u0015rM\u0010\u0019\u0014|/I\u0006\tF\u001a-@\u001b\u001fx";
        objectArray[39] = "\b\"a8\u001bVC2m=eZ2lk`\u0004\\\u0002jly\u000f0";
        objectArray[40] = "\u0016 Q~4-\u0016%S\u00028~\u0004\u001dAn\u0012z\u001e4So-K\u0011;QfWxCl@f)q\u0005cY\u0002";
        objectArray[41] = "5ek\u0005o\u0000%cd\u0013W\u0250[px\u00028\u00118 m\u000f2r";
        objectArray[42] = "5FW.\u0015>~V[+k7bKtm\u0007\u0004oZQ}k7eG\b|\u0005!cN[\u0010";
        objectArray[43] = "tc)\u0004mmtf+xk4ge)\"c7ww?\u0015bS# *\u0017q6&w)@\u000ej$p+\u0007koss|x0hbcy\u001ec.\"fDIi6g}\"\u001b17a\u001e";
        objectArray[44] = "^$>Z\u0005~\u00070;I|\u02b9d0aT\u0001`\u000011\u0007\u0019\u001d";
        objectArray[45] = "\u0003LN#\u000fH\u000f\f@pqh>\u0016Z|\u000bWC\u001fM/L2\u000f\u0013B=\u0012T]KC;q";
        objectArray[46] = "rrhv\u000eR+fmew\u051dHh=e\u0011Uyg6p\u001e";
        objectArray[47] = "hS[X\u0019N+\\\u0012K$T1]\u001a`\u0018\u0000g\bb\u000e\u001aQ9G\u0007\u000bMRn8";
        objectArray[48] = "<Z\u0004m7\u0014<_\u0006\u00111M/\\\u0004Z0K9D\u0004}T\u0013lI\u0006n1\u0016;JQ\u0011m\u0014<H\u0016thC?\u001fi/oR/\u001a\u000f|)\u0012*'Pt0WlAR}-AR";
        objectArray[49] = "\u0015B \u0002o.LV%\u0011\u0016\u0099/U6\u0005xu]E0\nnM";
        objectArray[50] = "^-Q>>UN<\u0012\"TRP&\u0001&5MQ&!<5VV4\u0004;&G[]Y?0W\t;[6-A";
        objectArray[51] = "64`&\u0001{4)c;?\u029f\r7$bEsp>31\u0002";
        objectArray[52] = "VC\u001bZbDC\u001d\u0019]\u0018\u019e:\u001aGGeD\\\u0018NZsz\u000bDG^{\u001cY\u001cFX\u0018";
        objectArray[53] = "1Z0CQ\"3G3^o&\n\u0007hU\nt4Fn\u0002\u0000O6Zg^Tqw\\0To";
        objectArray[54] = "\u001e|B(wG\u001ey@Tq\u001e\rzB\u0011s\u0007\u001dm/m*\u0017\u001f~Jh}\u0014H\u0001\u0016jz\u0016\u000fd\u0013=yAp0H1i\u001a\u0016b\u00100oy";
        objectArray[55] = "nyT\u0011\u0010(n|Vm\t{fhT\u0017s&aa\u0005\u001cC.b\u007f\\mJ(nkF\bO\u007fm<9TMxo{\\Q\u001a{8\u0004\b\n\u0016kcbZR\u0017m\u0000";
        objectArray[56] = "ZI\u001e\u0005\u0012/P\u001bM\to}>FQ\u000e\u0002mX@\u0014\rRQ^Y\u0015XS7X\u001c\u0016\bo";
        objectArray[57] = "4:\u001aU=1\u007f*\u0016PC8c79\u0016/\u0017g-\u0015\u000f.-\u000e%\u0004\u0006?40%\u0001\u0004C";
        objectArray[58] = ",\u001bb=CN9E`:9\u0571@B> DN&@7=Rp";
        objectArray[59] = "dV>H\u001f}dS<4\u0017#cQ\u000fE\u0004.f+7W\u0017>oE9E\f.\n\u00126P\u0001}l\u0010?M\u0017C";
        objectArray[60] = ")]Y7WWsC]'>\u0005\u007fD@\u0002\u0002Q)\u001c8k\u0005\u0016e\u001c^8CV`!";
        objectArray[61] = "zjE5qPhfY4@PoaA6@]j Kp&[/#\u001bL!_i#X><Dwt&}'Xhx@/\u007fYn\u001b";
        objectArray[62] = "M]G\u0016Eu\u000eR\u000e\u0005xo\u0014S\u0006.D;B\u0007~@Fj\u001cI\u001bE\u0011iK6";
        objectArray[63] = "_%g5.{O4$)Dk[)\r:-`[U=/)oF?il):6";
        objectArray[64] = "X\u007fC\u001a\u0012BZb@\u0007,J\u000eb\u001a\u0005@xY#FZ\u0012/]uC\r\u0011^\u001ez\n\u001e,\u0016\u0006z\u0007\\J\u0014\u000fg\u0011b";
        objectArray[65] = "U\u0004_W;\u000eTT\fOF\u0011QKQa!\fVTS*+\u0013QZ_I{\u0006\\P<\u0013#\u000eE\u000bZ\u0011*\u0013S5";
        objectArray[66] = "\u000e\u0012\u0003R\u0016y\u0006\u000bZSwt\f\u0015DfK ZL<\u000fLg\u0016MZ\\\n'\u0013p";
        objectArray[67] = "v~[1md~(X>\u0001T\u0014w^xl5rq\u001b{<\tth\u001a.=or-\u0019~\u0001";
        objectArray[68] = "Z=h\u0002t<V}fQ\n\u04dcg;:\u0019w{\u0001h|YrF";
        objectArray[69] = "?2MvZ)`%\u00160b#m$\u001dg\u0018Y0#\u00146\u0013i8 \nob`>,\u001eu\u0007ei/I\n[gn-\u000eo^0mzq;\u0005<}!\u0017i]={B";
        objectArray[70] = ".3Iv;A&*\u0010wZL,4\u000eBf\u0018zjv+a_6l\u0010x'\u001f3Q";
        objectArray[71] = "\u0004|a\u0013\nCOlm\u0016t\u0545>bh]HIPtnT\u001b%StkB\u0017F\u0003afHt";
        objectArray[72] = "p~xYO\u0011|>v\n1\u0396Mx*BLV++l\u0002Ik";
        objectArray[73] = "eL5\u001e.>?R1\u000eGl3U,+{8e\u000eTB|\u007f)\r2\u0011:?,0";
        objectArray[74] = "#yK\rL\u0013zmN\u001e5\u03b8\u0019:\\\u000eX\tzcH\u000bK";
        objectArray[75] = "=|dL2*~s-_\u000f>nk=Dc\f<+g\u001f2[=,%^2=nje[\u000f";
        Object[] objectArray2 = objectArray;
        objectArray[76] = " \u001asCx\u0018 \u001fq?xK?;oGvJNY%Gf\u001b(\nc\u0007c&p\\fB&@#\u001a&G\u001b\u0018u\u001fc\u0002}K3_f?\"C*\u001a Y J7\f\u001e";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl54.i(l, l2);
            object = RusherhackImpl54.l[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl54.l[n] = clazz = Class.forName(m[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field e(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field f(Class clazz, String string, Class clazz2) {
        Field field = RusherhackImpl54.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl54.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = RusherhackImpl54.i(l, l2);
        Object object = RusherhackImpl54.l[n];
        if (object instanceof String) {
            String string = m[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl54.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl54.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl54.e(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl54.l[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl54.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl54.l[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl54.j(2350772399255328L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method e(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method f(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = RusherhackImpl54.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl54.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = RusherhackImpl54.i(l, l2);
        Object object = RusherhackImpl54.l[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = m[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl54.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl54.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl54.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl54.l[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl54.j(2350772399255328L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl54.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl54.l[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl54.j(2350772399255328L, 0L);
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

    private static MethodHandle c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c6' || c == '\u00e3' || c == 'O' || c == '\u00e4') {
                field = RusherhackImpl54.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c6' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e3' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'O' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl54.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ea' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = RusherhackImpl54.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl54" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl54.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RusherhackImpl54.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(RusherhackImpl54.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

