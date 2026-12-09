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
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class RusherhackImpl39
extends GlobalsImpl8 {
    public static IGraphic field381;
    public static boolean string31;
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
    public void method_25419() {
        long l = a ^ 0x4CBB40C96BA3L;
        RusherhackImpl39 c_A5A566 = iReferenceable;
        int n = GlobalsImpl8.field418();
        c_A5A566.method_25406(new class_11909(0.0, 0.0, new class_11910(2 & 5, 3 ^ 3)));
        IReferenceable iReferenceable = RusherhackImpl49.field381.invoke130().getClickGuiTheme();
        RusherhackImpl49.field381.invoke69().saveConfig(RusherhackImpl49.field381.invoke130().field620((ITheme)iReferenceable));
        super.method_25419();
        int n2 = n;
        try {
            if (Setting.string140()) {
                GlobalsImpl8.string80(++n2);
            }
        }
        catch (class_151 class_1512) {
            throw RusherhackImpl39.a(class_1512);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(2660353248341708527L, -1257238192596331127L, MethodHandles.lookup().lookupClass()).a(206586234008321L);
        long l = a ^ 0x59AF7A5BE5A7L;
        RusherhackImpl39.l = new Object[70];
        m = new String[70];
        RusherhackImpl39.c();
        f = new HashMap(13);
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
        String string = "8\u0006\u0003\u00f7\u001f\u0092@?H\u00a5\u00c7\u0093-\u00b5\u00fc\u00b5\u00f8\u00b8\u00c5\u0014\u007f\u00a3iq\u00ac\u00d3\u00d3s\u00c6%9kn\u00e6\u00ad\u00ff\u00c1\u009dMo\u00eb\u001c[}\nT=\u008c\u0087\u00d6\"\u00be\u00d5\u00c7K'P\u00c9\u0090\u007f\u00a6a\u00eew\u00a6\u00c8\r\u00e7A\u00ec9\u0017e\u0082\u00f2\u00ef\u00a3#\u0005\u009d\u00b1}`#\u00a1m\u0007\u00bf\u00b6\u00a5\u00e9MiR\u00b8\u008c{X\u00c5p\u009e~\u00e8_Pu\u00b1Mp\u00f9+\u00a7\u001f\u00e6K\u0081O\u00df\u00a6\u00ae\u00f8\u0001\u00e5\u0001\u008b\u00db\u00048\u0094\u00e6\u0091\t\u00ccM\u00ec\u00c6\u00c6 ek\u00a3\u00ea\u00fb\u0087\u001d\u00c2\u00ab\u0012d`\u00d8\u0004I\u00c3\u00f1^-\u00ee\u0091\u00b2\u00a2b\u0091\u00de\u0080\u00e2\u00d9\u00b4t\u0010";
        int n2 = "8\u0006\u0003\u00f7\u001f\u0092@?H\u00a5\u00c7\u0093-\u00b5\u00fc\u00b5\u00f8\u00b8\u00c5\u0014\u007f\u00a3iq\u00ac\u00d3\u00d3s\u00c6%9kn\u00e6\u00ad\u00ff\u00c1\u009dMo\u00eb\u001c[}\nT=\u008c\u0087\u00d6\"\u00be\u00d5\u00c7K'P\u00c9\u0090\u007f\u00a6a\u00eew\u00a6\u00c8\r\u00e7A\u00ec9\u0017e\u0082\u00f2\u00ef\u00a3#\u0005\u009d\u00b1}`#\u00a1m\u0007\u00bf\u00b6\u00a5\u00e9MiR\u00b8\u008c{X\u00c5p\u009e~\u00e8_Pu\u00b1Mp\u00f9+\u00a7\u001f\u00e6K\u0081O\u00df\u00a6\u00ae\u00f8\u0001\u00e5\u0001\u008b\u00db\u00048\u0094\u00e6\u0091\t\u00ccM\u00ec\u00c6\u00c6 ek\u00a3\u00ea\u00fb\u0087\u001d\u00c2\u00ab\u0012d`\u00d8\u0004I\u00c3\u00f1^-\u00ee\u0091\u00b2\u00a2b\u0091\u00de\u0080\u00e2\u00d9\u00b4t\u0010".length();
        int n3 = 56;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = RusherhackImpl39.b(byArray3).intern();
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
        String string2 = "\u00b4}\u0017\u0006\u00fb\u00f8\u00dfhAF\u00c0/\u00d5\u00c7\u008b|";
        int n7 = "\u00b4}\u0017\u0006\u00fb\u00f8\u00dfhAF\u00c0/\u00d5\u00c7\u008b|".length();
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
        string31 = (5 >> 3) != 0;
    }

    @Override
    public boolean method_25404(class_11908 class_119082) {
        boolean bl;
        block5: {
            RusherhackImpl39 c_A5A566;
            block6: {
                long l = a ^ 0x2B2753C288B8L;
                c_A5A566 = this;
                class_11908 class_119083 = class_119082;
                int n = class_119083.comp_4795();
                int n2 = class_119083.comp_4796();
                int n3 = class_119083.comp_4797();
                int n4 = GlobalsImpl8.field418();
                try {
                    try {
                        bl = RusherhackImpl49.field381.invoke130().getClickGuiHandler().keyTyped(n, n2, n3);
                        if (n4 == 0) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl39.a(class_1512);
                    }
                    string31 = (3 >> 1) != 0;
                    return (3 >> 1) != 0;
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl39.a(class_1513);
                }
            }
            string31 = false;
            bl = super.method_25404(class_119082);
        }
        return bl;
    }

    @Override
    public boolean method_25403(class_11909 object, double d, double d2) {
        RusherhackImpl39 c_A5A566 = object2;
        Object object2 = object;
        object = c_A5A566;
        return super.method_25403((class_11909)object2, d, d2);
    }

    public RusherhackImpl39() {
        super("ClickGui");
        long l = a ^ 0x1B338D6CF03CL;
        RusherhackImpl39 c_A5A566 = this;
        long unused0 = 0xBF038B5503F9BE5L ^ l;
        try {
            long unused1 = 0x5EDB52E86E9D66D6L ^ l;
            field381 = new VectorGraphic("rusherhack/graphics/screens/clickgui.svg", (int)64, (int)64);
            c_A5A566.R(field381);
            return;
        }
        catch (IOException iOException) {
            long unused2 = 0x3D9065495030BEEBL ^ l;
            Object[] objectArray = new Object[3 & 5];
            objectArray[3 ^ 3] = iOException;
            RusherhackImpl49.field591.error("Failed to load ClickGUI icon", objectArray);
            return;
        }
    }

    @Override
    public void method_25394(class_332 class_3322, int n, int n2, float f) {
        long l = a ^ 0x7AD5A3E37F5BL;
        RusherhackImpl39 c_A5A566 = callSite;
        CallSite callSite = RusherhackImpl39.d("\u00e1", (Object)RusherhackImpl39.d("$", (long)801536663470898491L, (long)l), (long)794846495669933365L, (long)l).getClickGuiHandler();
        super.method_25394(class_3322, n, n2, f);
        callSite.render(new RenderContext(class_3322, f), n, n2);
    }

    @Override
    public boolean method_25402(class_11909 class_119092, boolean bl) {
        boolean bl2;
        block12: {
            block13: {
                int n;
                block10: {
                    RusherhackImpl39 c_A5A566;
                    block11: {
                        long l = a ^ 0x4566958F861FL;
                        c_A5A566 = this;
                        class_11909 class_119093 = class_119092;
                        double d = class_119093.comp_4798();
                        double d2 = class_119093.comp_4799();
                        int n2 = class_119093.method_74245();
                        n = GlobalsImpl8.field501();
                        try {
                            try {
                                bl2 = RusherhackImpl49.field381.invoke130().getClickGuiHandler().mouseClicked(d, d2, n2);
                                if (n != 0) break block10;
                                if (bl2) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw RusherhackImpl39.a(class_1512);
                            }
                            return (3 >> 1) != 0;
                        }
                        catch (class_151 class_1513) {
                            throw RusherhackImpl39.a(class_1513);
                        }
                    }
                    bl2 = super.method_25402(class_119092, bl);
                }
                try {
                    try {
                        if (n != 0) break block12;
                        if (bl2) {
                        }
                        break block13;
                    }
                    catch (class_151 class_1514) {
                        throw RusherhackImpl39.a(class_1514);
                    }
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1515) {
                    throw RusherhackImpl39.a(class_1515);
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    @Override
    public boolean method_25406(class_11909 class_119092) {
        long l = a ^ 0x12F847341CC5L;
        RusherhackImpl39 c_A5A566 = this;
        class_11909 class_119093 = class_119092;
        double d = class_119093.comp_4798();
        double d2 = class_119093.comp_4799();
        int n = class_119093.method_74245();
        RusherhackImpl49.field381.invoke130().getClickGuiHandler().mouseReleased(d, d2, n);
        super.method_25406(class_119092);
        return (2 ^ 3) != 0;
    }

    @Override
    public boolean method_25400(class_11905 class_119052) {
        boolean bl;
        block5: {
            RusherhackImpl39 c_A5A566;
            block6: {
                long l = a ^ 0x2B5445E7A7F5L;
                c_A5A566 = this;
                int n = GlobalsImpl8.field418();
                class_11905 class_119053 = class_119052;
                int n2 = class_119053.comp_4793();
                class_119053.comp_4794();
                int n3 = n;
                try {
                    try {
                        bl = RusherhackImpl49.field381.invoke130().getClickGuiHandler().charTyped((char)n2);
                        if (n3 == 0) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl39.a(class_1512);
                    }
                    return (2 ^ 3) != 0;
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl39.a(class_1513);
                }
            }
            bl = super.method_25400(class_119052);
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void method_25426() {
        RusherhackImpl39 c_A5A566;
        block8: {
            RusherhackImpl39 c_A5A5662;
            block9: {
                Globals globals;
                block10: {
                    long l = a ^ 0xA03086C9805L;
                    c_A5A5662 = globals2;
                    Globals globals2 = RusherhackImpl49.field381.invoke130().getClickGuiHandler();
                    int n = GlobalsImpl8.field501();
                    try {
                        try {
                            try {
                                try {
                                    c_A5A566 = c_A5A5662;
                                    if (n != 0) break block8;
                                    if (((IMixinScreen)((Object)c_A5A566)).isInitialized()) break block9;
                                }
                                catch (class_151 class_1512) {
                                    throw RusherhackImpl39.a(class_1512);
                                }
                                globals = globals2;
                                if (n != 0) break block10;
                            }
                            catch (class_151 class_1513) {
                                throw RusherhackImpl39.a(class_1513);
                            }
                            if (((ElementHandlerBase)globals).positionsInitialized) break block9;
                        }
                        catch (class_151 class_1514) {
                            throw RusherhackImpl39.a(class_1514);
                        }
                        globals = globals2;
                    }
                    catch (class_151 class_1515) {
                        throw RusherhackImpl39.a(class_1515);
                    }
                }
                ((ElementHandlerBase)globals).setDefaultPositions();
            }
            c_A5A566 = c_A5A5662;
        }
        super.method_25426();
    }

    @Override
    public void method_16014(double d, double d2) {
        long l = a ^ 0x296E2CDBC43DL;
        RusherhackImpl49.field381.invoke130().getClickGuiHandler().mouseMoved(d, d2);
        super.method_16014(d, d2);
    }

    @Override
    public float string48() {
        long l = a ^ 0x713732E84F7DL;
        return RusherhackImpl49.field381.invoke130().getClickGuiHandler().getScale();
    }

    @Override
    public boolean method_25401(double d, double d2, double d3, double d4) {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x69B2623E773BL;
                int n = GlobalsImpl8.field418();
                try {
                    try {
                        bl = RusherhackImpl49.field381.invoke130().getClickGuiHandler().mouseScrolled(d, d2, d4);
                        if (n == 0) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl39.a(class_1512);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl39.a(class_1513);
                }
            }
            bl = super.method_25401(d, d2, d3, d4);
        }
        return bl;
    }

    @Override
    public void method_25393() {
        long l = a ^ 0x379419D028E0L;
        super.method_25393();
        RusherhackImpl49.field381.invoke130().getClickGuiHandler().tick();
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x338E;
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
                throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl39", exception);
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
            RusherhackImpl39.e[n2] = RusherhackImpl39.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RusherhackImpl39.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl39" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x726B;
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
                throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl39", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            RusherhackImpl39.h[n2] = n3;
        }
        return h[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = RusherhackImpl39.b(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl39" + " : " + string + " : " + methodType.toString(), exception);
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
        Object object = RusherhackImpl39.l[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 54;
            case 1 -> 30;
            case 2 -> 46;
            case 3 -> 25;
            case 4 -> 2;
            case 5 -> 56;
            case 6 -> 1;
            case 7 -> 57;
            case 8 -> 52;
            case 9 -> 39;
            case 10 -> 45;
            case 11 -> 13;
            case 12 -> 63;
            case 13 -> 4;
            case 14 -> 14;
            case 15 -> 33;
            case 16 -> 22;
            case 17 -> 9;
            case 18 -> 0;
            case 19 -> 21;
            case 20 -> 35;
            case 21 -> 12;
            case 22 -> 8;
            case 23 -> 37;
            case 24 -> 49;
            case 25 -> 34;
            case 26 -> 28;
            case 27 -> 61;
            case 28 -> 26;
            case 29 -> 6;
            case 30 -> 15;
            case 31 -> 43;
            case 32 -> 23;
            case 33 -> 7;
            case 34 -> 59;
            case 35 -> 29;
            case 36 -> 27;
            case 37 -> 24;
            case 38 -> 40;
            case 39 -> 55;
            case 40 -> 10;
            case 41 -> 20;
            case 42 -> 17;
            case 43 -> 47;
            case 44 -> 11;
            case 45 -> 38;
            case 46 -> 44;
            case 47 -> 58;
            case 48 -> 42;
            case 49 -> 53;
            case 50 -> 60;
            case 51 -> 62;
            case 52 -> 41;
            case 53 -> 31;
            case 54 -> 36;
            case 55 -> 32;
            case 56 -> 16;
            case 57 -> 5;
            case 58 -> 48;
            case 59 -> 3;
            case 60 -> 50;
            case 61 -> 18;
            case 62 -> 19;
            default -> 51;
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
        RusherhackImpl39.m[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = l;
        l[0] = "A\b\u0017i=I]\u0012\u00155']M\u0011^$#UK\u0014\u0004i\u0410";
        objectArray[1] = "*\u0011QNW/6\u000bS\u0012M;&\b\u0018\u0003I3 \rBNL75\u000f\u0018\u04c0";
        objectArray[2] = "\b#v;X\u0006\u00149tgB\u0012\u0004:?vF\u001a\u0002?e;C\u001e\u0017=?\u022b";
        objectArray[3] = "hy)7\u0002Dhy>k\u000eKr2>u\u000e^uCl,^";
        objectArray[4] = "!qS(F}=kQt\\i-h\u001aeXa+m@(Ux'-Ao\u001aM\"fYcZ|\u0006bZbXm<AUuQ";
        objectArray[5] = Double.TYPE;
        RusherhackImpl39.m[5] = "java/lang/Double";
        objectArray[6] = Boolean.TYPE;
        RusherhackImpl39.m[6] = "java/lang/Boolean";
        objectArray[7] = ">A\u0002Rmh\"[\u0000\u000ew|2XK\u001fst4]\u0011Rvp!_K\u016f";
        objectArray[8] = Integer.TYPE;
        RusherhackImpl39.m[8] = "java/lang/Integer";
        objectArray[9] = "Z\t>czaF\u0013<?`uV\u0010w.d}P\u0015-cid\\U,$&dT\u0015<!&DT\u0015<!@u[\u001f5(zVT\b<";
        objectArray[10] = "\u00011\u0019o\u0001\u0011\u00011\u000e3\r\u001e\u001bz\u000e-\r\u000b\u001c\u000b\\pUHW";
        objectArray[11] = Void.TYPE;
        RusherhackImpl39.m[11] = "java/lang/Void";
        objectArray[12] = Float.TYPE;
        RusherhackImpl39.m[12] = "java/lang/Float";
        objectArray[13] = "\u001d!\t\u0005\u0003L\u0001;\u000bY\u0019X\u00118@H\u001eK\u0017}\u0002D\u0016^\u001b=\t\u00058u\u001d4";
        objectArray[14] = "\u000b)z,\u0004W\u0000&kcyO\u0013!b*";
        objectArray[15] = "G\u0000:S>t2 1\\/;S.:W+a'";
        objectArray[16] = "\u0004]%Qs/\u0018G'\ri;\bDl\u001cm3\u000eA6Q`*\u0002\u00010\u001ao>\u000e]l\u0018s;\u001bG+\u001c/\u0013,]#\u000fi3\b";
        objectArray[17] = "lsqbaIpis>{]`j8/|Nf/z#t[joqb_Sdfs>";
        objectArray[18] = "B8\"\u000bzP^\" W`DN!kFgWHd0QaI^d\u0016QzLC-\u0010QaI^";
        objectArray[19] = "4s'\u007fB\u0004(i%#X\u00108jn2_\u0003>/5%Y\u001d(/\u00148]\u0014)";
        objectArray[20] = "\u0010\u0019Etg\u001a\u0010\u0019R(k\u0015\nRR6k\u0000\r#\u0000k3CG";
        objectArray[21] = "CFa2dA_\\cn~UO_(\u007fz]IZr2wDE\u001ag\u007fuQ_Gine\u001aKAo2_yELorEW^Qcr";
        objectArray[22] = " 3\u001a\u0019\ba<)\u0018E\u0012u,*ST\u0015f*o\u000eR\u000e`&/\u001a\u0019)q;5\u0014Y\u001d";
        objectArray[23] = "\u000e`e~o\r\u0012zg\"u\u0019\u0002y,3q\u0011\u0004|v~t\u0015\u0011~,\u00ab";
        objectArray[24] = "\u0010wy\u007fE9\fm{#_-\u001cn02[%\u001akj\u007fV<\u0016+}>Y*\u0016b0\u0012X\"\u0019ly$E-\u000blq?";
        objectArray[25] = "$R^xc\u000b8H\\$y\u001f(K\u00175}\u0017.NMxp\u000e\"\u000eL??\n#ET3?7\u001fH\\;t";
        objectArray[26] = "(\nF~Mu(\nQ\"Az2AQ<Ao50\u0003a\u0019,s";
        objectArray[27] = Character.TYPE;
        RusherhackImpl39.m[27] = "java/lang/Character";
        objectArray[28] = "ijj\u0013?.uphO%:es#^!2cvy\u0013,+o6\u007fX#?cj#o(5b}\u007f~\"5r}uI";
        objectArray[29] = "i%9n\rvb*(!lxi!,{";
        objectArray[30] = "ztfN\u0001\u0013$zs\u0014|\u0014\"sz(@@t)\u0002AAE u\u007f\u0019\u001d\u001c&\u0016";
        objectArray[31] = "F<\u001fq:\u0012\u0004/\u0007sH\u0019\u00111!s&\u000b\u0001)\u0011F/\u0019\u001d1\fy.\u0019|}\u0004%(\u001cG-\u0015!*b";
        objectArray[32] = "U^E\r\u001d,\fFWR\u007ft\u0001_TV\u0013FV\u001e\b\tA\u0011\u0001JFW\u0015l\fS\u000e\u0001\u007f-\u000eE\u000b\u0000\u0013w\u000eYM1";
        objectArray[33] = "Rd0\u001c\u0006s\u000b|\"Cd\u0386ks8E\u0014pZ ,F\u001a";
        objectArray[34] = "zN{?G\u0006-\u0000$\u0001\u05058j\u000f81\u0006BrN~\u0001";
        objectArray[35] = "s*\u0012\u0012\u001eotwNOlhe\b\u0011\u0010\u0010hw-\u0016\u0003\u0001e\u001eu\u0015\u0017S8r/\u0015\u000b\u0015\t";
        objectArray[36] = "Jc-h.#\bp5j\\/\u0011y<\u0007l:Kr!<<+Op_";
        objectArray[37] = "\u0014]\u0011}<hQ\bJ;\u0006@)\u0006\u000fdv$\u0018U\u001bgx\u001a\u0019\u0005Max!I\u0014Ic\u0006";
        objectArray[38] = "NZb +~\u0019\u0014=\u001e\u02f2@J^'}7#\u0018\\=\u007fV";
        objectArray[39] = "&2z\u0000b\u000fq|%>\u05331&2$O}Vp39G";
        objectArray[40] = "ok\u001bPD\n-x\u0003R6\u00198k5NN\u00179\u001aW\u0002\f\u001f6g\u000f^U\u0019U$T\u0005S\u0019(|\b\\Uzk'SZU\u00073{\n\\6F7|V\u000eZ\u001c7`\u0010?";
        objectArray[41] = "<}\u007fR\r\t1d7\u0004g\u001f6quc[K`$\r\u000f\u001aD5zu]\u001bJ;\u0014";
        objectArray[42] = "i.c+T\u0019+={)&\f4\"j)c\u000e-2}D\u001d\u0014c;\u007f<O\u0015m5\u0011\u007f[Y71i-ZW9_!-\u001d\t-dq<\u0019\u000bS";
        objectArray[43] = "z\u0011 1X)8\u000283*!'\u001b3\"K>&\u001b\u00138K%!\t6?X4,`n<Lfq\f4<P ";
        objectArray[44] = "6?u\u0010m\nt,m\u0012\u001f\u0000a(k\u0012ezn0{G'\u00154/hO\u001fAq~c\u0011g\u0013ppm\u007f$\u0007<*i\u0007v\u00062$\u0007OvAl0<\u001fgEnN";
        objectArray[45] = "mCmZK4/PuX9/7[eiH<:^\u001fW\u0003?/^y[T\u007f-2#W_{f^yWC=W";
        objectArray[46] = "v@E{\u0014U3\u0015\u001e=.\u0387KO\u001f=KD6\u0017CdM'{\u0018\u0019gP\u001c+\t\u001de.";
        objectArray[47] = "_\u001fj/&o\u0006\u0007xpD\u01d1f^yu{c\n\u0004yi=";
        objectArray[48] = "\u0019Rx\u0014|\u000e\u0013Yj\u0015\u000e\u0575w\u000ef\u001c1E\u001bTf\u0000wt";
        objectArray[49] = "\u0010\u0002ti?2N\fa3B5H\u0005h\u000f~a\u001e]\u0010f\u007fdJ\u0003m>#=L`";
        objectArray[50] = "\u0019qR>U|\u0013s\b;:tRfW;:(Y{V>VeX$RAS}\u0018dI?_d\u0012y0qS\"Hb\u000b!B&J\u001c";
        objectArray[51] = "~\t%lLk<\u001a=n>t)\u0004\fhW\u007f)xgrEf%\u001712\u0004cD";
        objectArray[52] = "*`mX{a'y%\u000e\u0011w lgi-#v8\u001f\u0005l,#ggWm\"-\t";
        objectArray[53] = "n\u001cv<XI,\u000fn>*\\3\u0010\u007f>a]5\u0006g>F9o\u001047DA=\u0011:9*\u0002)]`=RP(SnS\u0014\u0004n\bg.LX7\u000e\u0004oH_k\\h5HC-m";
        objectArray[54] = "\u0016,$\u0018zbD.>\u001a\u001bz\u0010h30|g\u0017w1{tx\u0013y1\u0014&n\u001b{^GygF'2\u001dy{\u0000\u0016";
        objectArray[55] = "k^\u001f7/Lz\u0004B4\u0010MmY[X,\u0019;\u0000#1-\u001co_^iqEi<";
        objectArray[56] = "O\\\u0019\u0013@\u0003W\u001d_#\u0013\u0014Hh\u0001B\u0017\u001a{^\u0004\u007f\u001c\u0014QNeC\u0018\bVG\u0001\u0018G\u0013]#";
        objectArray[57] = "XBe^%D\u0001Zw\u0001G\u0010a\u0005)^y\u001d\u0005SyR6y[\u0002(\\#\u001d\rR$\u0013G";
        objectArray[58] = "i\u001acw\u001b6+\t{ui#4\u0016ju2-)\fu|\u0004*SPl(\r(+\u0002m&\u0003Fh\u0016!|\u0007>:\u0017/ri}.[uv\u0011//U{\u0018U$5T t\u000f$)\u0012\u0011";
        objectArray[59] = "\t,\u0003\u000fo LyXIU\u04c84#YI01I{\u0005\u00106R";
        objectArray[60] = "dZ\u0017\u0007\u000b\u0010kO\u0014\f`Y\u000f\u000e\u0005\u0006\u0006\ncC\u0004Y\u0002u>N\u0013\u0007\u001f\u0019sOL\u0003`";
        objectArray[61] = "=`\u001ff\u0010h,:Be/i;g[\t\u0013=m9#`\u001289a^8Na?\u0002";
        objectArray[62] = " \u000e{'}O8O=\u0017\u05215;\u0015vu%Q`Jm~AZ\"\u001bhx.\b4\u0013j\u0017";
        objectArray[63] = "7ET.\f}r\u0010\u000fh6\u03f2\nJ\u000ehSlw\u0012R1U\u000f";
        objectArray[64] = "GbWUu\u0013_#\u0011e&\u0004@VO\u0004\"\ns`J% \u000fPyF\u001fIW_|\u0015\u000f-\u0017^d[e";
        objectArray[65] = "\u0018gsD3\"Fif\u001eN%@`o\"rq\u0016;\u0017KstBfj\u0013/-D\u0005";
        objectArray[66] = "ehXm\u001d0'{@oo%8dQo5-;tCy\u0002,_\"W2\u000b.'pV<\u0005@dd\u001af\u000186e\u0014ho~b#Oa\u0012&>zI\u0002_)dyT9\u000f8`{*";
        objectArray[67] = "\u001e\u0013nw9\"I]1I\u038c\u001c\u001e\u0013nw9\"I]1";
        objectArray[68] = "d\u0012@\u001d\u0004/i\u000b\bKn7d\u0007R\u001c\u0002\u00056G\bGSR7F\b\u001e\r/o\u001aQ\u0018n";
        Object[] objectArray2 = objectArray;
        objectArray[69] = "Y\u0006\u000f/Os\u000e\b\u0003*\u007f<5PNq\u0019oY\u001dO.\u001d\u0010\u0004\u0010Xp\u0000|I\u0011\u0007t\u007f";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl39.i(l, l2);
            object = RusherhackImpl39.l[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl39.l[n] = clazz = Class.forName(m[n]);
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
        Field field = RusherhackImpl39.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl39.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = RusherhackImpl39.i(l, l2);
        Object object = RusherhackImpl39.l[n];
        if (object instanceof String) {
            String string = m[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl39.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl39.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl39.e(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl39.l[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl39.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl39.l[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl39.j(2049611172925850L, 0L);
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
        Method method = RusherhackImpl39.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl39.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = RusherhackImpl39.i(l, l2);
        Object object = RusherhackImpl39.l[n];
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
                clazz3 = RusherhackImpl39.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl39.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl39.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl39.l[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl39.j(2049611172925850L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl39.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl39.l[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl39.j(2049611172925850L, 0L);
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
            if (c == '\u00c2' || c == '\u00fd' || c == '$' || c == 'O') {
                field = RusherhackImpl39.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c2' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fd' ? lookup.findSetter(clazz, string2, clazz2) : (c == '$' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl39.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00df' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl39.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl39" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl39.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RusherhackImpl39.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(RusherhackImpl39.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}

