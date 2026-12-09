/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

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
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5244;
import net.minecraft.class_5250;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_8921;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$ColorMode;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.impl.ResizeableHudElementImpl3;
import org.rusherhack.client.impl.RusherhackImpl31;
import org.rusherhack.client.impl.ListHudElementImpl2;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ListHudElement$ListItem$3
extends ListHudElement$ListItem {
    public final /* synthetic */ ListHudElementImpl2 field335;
    private class_1293 field205;
    private final class_6880<class_1291> field280;
    private static final long b = RusherhackImpl47.a(-2772473424184931685L, -4639111555945776803L, MethodHandles.lookup().lookupClass()).a(276679864313548L);
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] j;
    private static final String[] k;

    public ListHudElement$ListItem$3(ListHudElementImpl2 c_87C01E, ListHudElement listHudElement, class_1293 object) {
        long l = b ^ 0x5509FBFCB72AL;
        ListHudElement$ListItem$3 c_7C1310 = object2;
        Object object2 = object;
        Object object3 = object = c_7C1310;
        ((ListHudElement$ListItem$3)object).field335 = c_87C01E;
        ((ListHudElement$ListItem$3)object3).field280 = ((class_1293)object2).method_5579();
        ((ListHudElement$ListItem$3)object3).field205 = object2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean shouldRemove() {
        class_746 class_7462;
        Setting[] settingArray;
        block9: {
            long l = b ^ 0x202D1D8DD3E5L;
            settingArray = ResizeableHudElementImpl3.invoke62();
            try {
                try {
                    class_7462 = Globals.mc.field_1724;
                    if (settingArray == null) {
                        if (class_7462 == null) return true;
                    }
                    break block9;
                }
                catch (class_151 class_1512) {
                    throw ListHudElement$ListItem$3.a(class_1512);
                }
                class_7462 = Globals.mc.field_1724;
            }
            catch (class_151 class_1513) {
                throw ListHudElement$ListItem$3.a(class_1513);
            }
        }
        try {
            try {
                boolean bl = class_7462.method_6059(this.field280);
                if (settingArray != null) return bl;
                if (bl) return false;
                return true;
            }
            catch (class_151 class_1514) {
                throw ListHudElement$ListItem$3.a(class_1514);
            }
        }
        catch (class_151 class_1515) {
            throw ListHudElement$ListItem$3.a(class_1515);
        }
    }

    @Override
    public void render(RenderContext object, int n) {
        double d;
        CallSite callSite;
        CallSite callSite2;
        Object object2;
        Object object3;
        Object object4;
        ListHudElement$ListItem$3 c_7C1310;
        long l;
        block31: {
            block32: {
                Object object5;
                CallSite callSite3;
                block29: {
                    block30: {
                        l = b ^ 0x7322ECA0C170L;
                        callSite3 = ListHudElement$ListItem$3.c("D", (long)17934092662971003L, (long)l);
                        ListHudElement$ListItem$3 c_7C13102 = c_7C1310 = object4;
                        object4 = ListHudElement$ListItem$3.c("E", (Object)ListHudElement$ListItem$3.c("E", (Object)c_7C13102, (long)16288844731977881L, (long)l), (long)16604805069688790L, (long)l);
                        try {
                            try {
                                try {
                                    try {
                                        object5 = ListHudElement$ListItem$3.c("E", (Object)((Boolean)((Object)ListHudElement$ListItem$3.c("E", (Object)ListHudElement$ListItem$3.c("x", (Object)ListHudElement$ListItem$3.c("x", (Object)c_7C13102, (long)17963803621948089L, (long)l), (long)16140475807606690L, (long)l), (long)9412853239767412L, (long)l))), (long)9967620849640296L, (long)l);
                                        if (callSite3 != null) break block29;
                                        if (object5 == false) break block30;
                                    }
                                    catch (class_151 class_1512) {
                                        throw ListHudElement$ListItem$3.c("D", (Object)class_1512, (long)16676971173019632L, (long)l);
                                    }
                                    object5 = ListHudElement$ListItem$3.c("E", (Object)ListHudElement$ListItem$3.c("x", (Object)c_7C1310, (long)9057306855487958L, (long)l), (long)14907434428283030L, (long)l);
                                    if (callSite3 != null) break block29;
                                }
                                catch (class_151 class_1513) {
                                    throw ListHudElement$ListItem$3.c("D", (Object)class_1513, (long)16676971173019632L, (long)l);
                                }
                                if (object5 == false) break block30;
                            }
                            catch (class_151 class_1514) {
                                throw ListHudElement$ListItem$3.c("D", (Object)class_1514, (long)16676971173019632L, (long)l);
                            }
                            object5 = 2 ^ 3;
                            break block29;
                        }
                        catch (class_151 class_1515) {
                            throw ListHudElement$ListItem$3.c("D", (Object)class_1515, (long)16676971173019632L, (long)l);
                        }
                    }
                    object5 = false;
                }
                object3 = object5;
                try {
                    block33: {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    object2 = object3;
                                                    if (callSite3 != null) break block31;
                                                    if (object2 == false) break block32;
                                                }
                                                catch (class_151 class_1516) {
                                                    throw ListHudElement$ListItem$3.c("D", (Object)class_1516, (long)16676971173019632L, (long)l);
                                                }
                                                object2 = ListHudElement$ListItem$3.c("E", (Object)object4, (Object)ListHudElement$ListItem$3.c("\u00e7", (long)16761175378662347L, (long)l), (long)16068195039065141L, (long)l);
                                                if (callSite3 != null) break block31;
                                            }
                                            catch (class_151 class_1517) {
                                                throw ListHudElement$ListItem$3.c("D", (Object)class_1517, (long)16676971173019632L, (long)l);
                                            }
                                            if (object2 != false) break block33;
                                        }
                                        catch (class_151 class_1518) {
                                            throw ListHudElement$ListItem$3.c("D", (Object)class_1518, (long)16676971173019632L, (long)l);
                                        }
                                        object2 = ListHudElement$ListItem$3.c("E", (Object)object4, (Object)ListHudElement$ListItem$3.c("\u00e7", (long)9776944647550325L, (long)l), (long)16068195039065141L, (long)l);
                                        if (callSite3 != null) break block31;
                                    }
                                    catch (class_151 class_1519) {
                                        throw ListHudElement$ListItem$3.c("D", (Object)class_1519, (long)16676971173019632L, (long)l);
                                    }
                                    if (object2 != false) break block33;
                                }
                                catch (class_151 class_15110) {
                                    throw ListHudElement$ListItem$3.c("D", (Object)class_15110, (long)16676971173019632L, (long)l);
                                }
                                object2 = ListHudElement$ListItem$3.c("E", (Object)object4, (Object)ListHudElement$ListItem$3.c("\u00e7", (long)15813491108930174L, (long)l), (long)16068195039065141L, (long)l);
                                if (callSite3 != null) break block31;
                            }
                            catch (class_151 class_15111) {
                                throw ListHudElement$ListItem$3.c("D", (Object)class_15111, (long)16676971173019632L, (long)l);
                            }
                            if (object2 == false) break block32;
                        }
                        catch (class_151 class_15112) {
                            throw ListHudElement$ListItem$3.c("D", (Object)class_15112, (long)16676971173019632L, (long)l);
                        }
                    }
                    object2 = true;
                    break block31;
                }
                catch (class_151 class_15113) {
                    throw ListHudElement$ListItem$3.c("D", (Object)class_15113, (long)16676971173019632L, (long)l);
                }
            }
            object2 = false;
        }
        Object object6 = object2;
        try {
            callSite2 = ListHudElement$ListItem$3.c("E", (Object)c_7C1310, (long)15923776870231565L, (long)l);
            callSite = ListHudElement$ListItem$3.c("E", (Object)c_7C1310, (long)16452737762732384L, (long)l);
            d = object6 != false ? 10.0 : 0.0;
        }
        catch (class_151 class_15114) {
            throw ListHudElement$ListItem$3.c("D", (Object)class_15114, (long)16676971173019632L, (long)l);
        }
        ListHudElement$ListItem$3.c("E", (Object)callSite2, (Object)callSite, (double)d, (double)0.0, (int)ListHudElement$ListItem$3.c("E", (Object)c_7C1310, (int)n, (long)17396894134796864L, (long)l), (long)17548292849109770L, (long)l);
        if (object3 != false) {
            float f;
            CallSite callSite4;
            RenderContext renderContext = object;
            object = ListHudElement$ListItem$3.c("E", (Object)renderContext, (long)9444672148586995L, (long)l);
            CallSite callSite5 = ListHudElement$ListItem$3.c("E", (Object)renderContext, (long)17101209261468516L, (long)l);
            object4 = ListHudElement$ListItem$3.c("D", (Object)ListHudElement$ListItem$3.c("E", (Object)ListHudElement$ListItem$3.c("x", (Object)c_7C1310, (long)9057306855487958L, (long)l), (long)16743016378303471L, (long)l), (long)14664192762595489L, (long)l);
            try {
                CallSite callSite6 = callSite5;
                callSite4 = callSite6;
                ListHudElement$ListItem$3.c("E", (Object)callSite6, (long)17615780657474910L, (long)l);
                f = object6 != false ? 0.0f : (float)(ListHudElement$ListItem$3.c("E", (Object)c_7C1310, (long)14810423947870092L, (long)l) - 10.0);
            }
            catch (class_151 class_15115) {
                throw ListHudElement$ListItem$3.c("D", (Object)class_15115, (long)16676971173019632L, (long)l);
            }
            ListHudElement$ListItem$3.c("E", (Object)callSite4, (float)f, (float)0.0f, (long)17502277461312321L, (long)l);
            ListHudElement$ListItem$3.c("E", (Object)callSite5, (float)0.5f, (float)0.5f, (long)17378844134704334L, (long)l);
            ListHudElement$ListItem$3.c("E", (Object)object, (Object)ListHudElement$ListItem$3.c("\u00e7", (long)14955760196891393L, (long)l), (Object)object4, (int)(3 >> 2), (int)(2 & 5), (int)18, (int)18, (long)16922213075574921L, (long)l);
            ListHudElement$ListItem$3.c("E", (Object)callSite5, (long)16025278317485501L, (long)l);
        }
    }

    @Override
    public double getWidth() {
        Object object;
        double d;
        block9: {
            block10: {
                long l = b ^ 0x2430082ED485L;
                Setting[] settingArray = ResizeableHudElementImpl3.invoke62();
                try {
                    try {
                        try {
                            try {
                                d = this.getFontRenderer().getStringWidth(this.toString());
                                object = (Boolean)this.field335.string49.getValue();
                                if (settingArray != null) break block9;
                                if (object) {
                                }
                                break block10;
                            }
                            catch (class_151 class_1512) {
                                throw ListHudElement$ListItem$3.a(class_1512);
                            }
                            object = this.field205.method_5592();
                            if (settingArray != null) break block9;
                        }
                        catch (class_151 class_1513) {
                            throw ListHudElement$ListItem$3.a(class_1513);
                        }
                        if (!object) break block10;
                    }
                    catch (class_151 class_1514) {
                        throw ListHudElement$ListItem$3.a(class_1514);
                    }
                    object = 10;
                    break block9;
                }
                catch (class_151 class_1515) {
                    throw ListHudElement$ListItem$3.a(class_1515);
                }
            }
            object = false;
        }
        return d + (double)object;
    }

    @Override
    public class_2561 getText() {
        class_5250 class_52502;
        block19: {
            String string;
            class_5250 class_52503;
            Object object;
            ListHudElement$ListItem$3 c_7C1310;
            block18: {
                block17: {
                    String string2;
                    class_5250 class_52504;
                    block16: {
                        block15: {
                            ListHudElement$ListItem$3 c_7C13102;
                            long l;
                            block14: {
                                boolean bl;
                                block12: {
                                    Setting[] settingArray;
                                    block13: {
                                        l = b ^ 0x4DCBC48C7403L;
                                        c_7C1310 = object;
                                        class_52502 = class_2561.method_43473().method_10852((class_2561)((Object)ListHudElement$ListItem$3.c("D", (Object)ListHudElement$ListItem$3.c("x", (Object)c_7C1310, (long)-5380935707595207515L, (long)l), (long)-5384456059955095547L, (long)l)));
                                        settingArray = ResizeableHudElementImpl3.invoke62();
                                        try {
                                            try {
                                                bl = ((ListHudElement$ColorMode)((Object)ListHudElementImpl2.field181(c_7C1310.field335).getValue())).equals((Object)ListHudElement$ColorMode.DYNAMIC);
                                                if (settingArray != null) break block12;
                                                if (bl) {
                                                }
                                                break block13;
                                            }
                                            catch (class_151 class_1512) {
                                                throw ListHudElement$ListItem$3.a(class_1512);
                                            }
                                            class_52502.method_27696(class_2583.field_24360.method_36139((int)ListHudElement$ListItem$3.c("E", (Object)((class_1291)ListHudElement$ListItem$3.c("E", (Object)ListHudElement$ListItem$3.c("x", (Object)c_7C1310, (long)-5380935707595207515L, (long)l), (long)-5383977185698761060L, (long)l).comp_349()), (long)-5381561678175730992L, (long)l)));
                                        }
                                        catch (class_151 class_1513) {
                                            throw ListHudElement$ListItem$3.a(class_1513);
                                        }
                                    }
                                    try {
                                        c_7C13102 = c_7C1310;
                                        if (settingArray != null) break block14;
                                        bl = (Boolean)c_7C13102.field335.invoke43.getValue();
                                    }
                                    catch (class_151 class_1514) {
                                        throw ListHudElement$ListItem$3.a(class_1514);
                                    }
                                }
                                if (!bl) break block19;
                                c_7C13102 = c_7C1310;
                            }
                            object = ListHudElement$ListItem$3.c("D", (Object)ListHudElement$ListItem$3.c("x", (Object)c_7C13102, (long)-5380935707595207515L, (long)l), (float)1.0f, (float)((class_8921)((Object)ListHudElement$ListItem$3.c("E", (Object)ListHudElement$ListItem$3.c("x", (Object)Globals.mc, (long)-5381258846025090060L, (long)l), (long)-5381201414355876235L, (long)l))).method_54748(), (long)-5384226951306326506L, (long)l);
                            try {
                                class_52504 = class_2561.method_43473();
                                if (!((Boolean)c_7C1310.field335.invoke41.getValue()).booleanValue()) break block15;
                                string2 = RusherhackImpl31.p("j");
                                break block16;
                            }
                            catch (class_151 class_1515) {
                                throw ListHudElement$ListItem$3.a(class_1515);
                            }
                        }
                        string2 = "";
                    }
                    try {
                        class_52503 = class_52504.method_27693(string2).method_10852((class_2561)object);
                        if (!((Boolean)c_7C1310.field335.invoke41.getValue()).booleanValue()) break block17;
                        string = "4";
                        break block18;
                    }
                    catch (class_151 class_1516) {
                        throw ListHudElement$ListItem$3.a(class_1516);
                    }
                }
                string = "";
            }
            object = class_52503.method_27693(string).method_27696(class_2583.field_24360.method_36139(c_7C1310.field335.field396.getValueRGB()));
            class_52502.method_10852(class_5244.field_41874).method_10852((class_2561)object);
        }
        return class_52502;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        j = new Object[105];
        k = new String[105];
        ListHudElement$ListItem$3.b();
        e = new HashMap(13);
        long l = b ^ 0x5D98ED693B1L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[3];
        int n = 0;
        String string = "\u009c\u00ee\u00eb\u00bc-x@\u00bc\u0081\u00b9`T\f\u00e3\u00a2\u00d0\u00f6\u00e7\u00a75\u00abu\u00854";
        int n2 = "\u009c\u00ee\u00eb\u00bc-x@\u00bc\u0081\u00b9`T\f\u00e3\u00a2\u00d0\u00f6\u00e7\u00a75\u00abu\u00854".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        c = lArray;
        d = new Integer[3];
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3F38;
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ListHudElement$ListItem$3", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ListHudElement$ListItem$3.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ListHudElement$ListItem$3.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ListHudElement$ListItem$3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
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
            case 0 -> 22;
            case 1 -> 26;
            case 2 -> 8;
            case 3 -> 33;
            case 4 -> 47;
            case 5 -> 7;
            case 6 -> 61;
            case 7 -> 9;
            case 8 -> 59;
            case 9 -> 2;
            case 10 -> 46;
            case 11 -> 56;
            case 12 -> 5;
            case 13 -> 3;
            case 14 -> 52;
            case 15 -> 30;
            case 16 -> 48;
            case 17 -> 40;
            case 18 -> 19;
            case 19 -> 41;
            case 20 -> 13;
            case 21 -> 54;
            case 22 -> 37;
            case 23 -> 27;
            case 24 -> 63;
            case 25 -> 62;
            case 26 -> 14;
            case 27 -> 24;
            case 28 -> 58;
            case 29 -> 36;
            case 30 -> 29;
            case 31 -> 16;
            case 32 -> 50;
            case 33 -> 49;
            case 34 -> 0;
            case 35 -> 60;
            case 36 -> 12;
            case 37 -> 11;
            case 38 -> 53;
            case 39 -> 42;
            case 40 -> 57;
            case 41 -> 38;
            case 42 -> 17;
            case 43 -> 34;
            case 44 -> 10;
            case 45 -> 32;
            case 46 -> 6;
            case 47 -> 35;
            case 48 -> 39;
            case 49 -> 18;
            case 50 -> 28;
            case 51 -> 1;
            case 52 -> 25;
            case 53 -> 43;
            case 54 -> 45;
            case 55 -> 15;
            case 56 -> 4;
            case 57 -> 21;
            case 58 -> 51;
            case 59 -> 31;
            case 60 -> 44;
            case 61 -> 55;
            case 62 -> 20;
            default -> 23;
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
        ListHudElement$ListItem$3.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "Z~\n\r+tFd\bQ1`VgC@5hPb\u0019\r0lE`C\u01b2";
        objectArray[1] = "\u0011[\u0005r/C\rA\u0007.5W\u001dBL?1_\u001bG\u0016r4[\u000eEL\u0447";
        objectArray[2] = "<P\\U\u001cC J^\t\u0006W0I\u0015\u0018\u0002_6LOU\u000fF:\f]\u001e\u000fB&P^U\u0006C7\fw\u0012\u001dB\u001bW_>\u0002S>GU\u000fJz:QO2\u001aS>";
        objectArray[3] = "!\u0014\u00128\u0012k*\u001b\u0003wos9\u001c\n>";
        objectArray[4] = ",Te|b\\0Ng xH M,1|@&Hv|qY*\bp7~M&T,4\u007fG7\bK\u0014\u007fG7tg<tL1Cp";
        objectArray[5] = "g,yk \u001bg,n7,\u0014}gn),\u0001z\u0016<wtA";
        objectArray[6] = "Nc\u0004sc{Ry\u0006/yoBzM>~|D?\u00108ezH\u007f\u0004sSaN}\u0006<\u007f]De\u00174\u007fi";
        objectArray[7] = "\u0013e I\u0006z\u000f\u007f\"\u0015\u001cn\u001f|i\u0004\u001b}\u001994\u0002\u0000{\u0015y I'j\bc.\t\u0013";
        objectArray[8] = "e\u0019C^M6n\u0016R\u0011,8e\u001dVK";
        objectArray[9] = Boolean.TYPE;
        ListHudElement$ListItem$3.k[9] = "java/lang/Boolean";
        objectArray[10] = Double.TYPE;
        ListHudElement$ListItem$3.k[10] = "java/lang/Double";
        objectArray[11] = "\\(\u001fY?6W'\u000e\u0016S5Y%\fY\u007f";
        objectArray[12] = "!\u000el9XY!\u000e{eTV;E{{TC<4)\"\u0004";
        objectArray[13] = "yDkkC\u001de^i7Y\tu]\"&]\u0001sXxkX\u0005fZ\"\u0460";
        objectArray[14] = "@.\u0016G/\"i\u0017\n]-~s\u0003\u001a^fot\u0010\u001c\u001b;io\u0016\u0010[/\"H\u0007\rA!b|Y";
        objectArray[15] = "DcT\u000f/6XyVS5\"Hz\u001dB1*N\u007fG\u000f<3B?UD<7^cV\u000f56O?{T9\u0006Gt^D37\u000fP_H:-Ft]U";
        objectArray[16] = "\rq_\u0018A<\u000fo\u0016{J'\u0010j@\u0005Sa\u0004PLWH8";
        objectArray[17] = "pzBT6sl`@\b,g|c\u000b\u0019(ozfQT%vv&C\u001f%rjz@T,s{&i\u00137rW}A?(crmK\u000e";
        objectArray[18] = "3\bp,C\u000e/\u0012rpY\u001a?\u00119a]\u00129\u0014c,P\u000b5Teg_\u001f9\b9PT\u00158\u001feA^\u0015(\u001fov";
        objectArray[19] = "\r\u001dISib\r\u001d^\u000fem\u0017V^\u0011ex\u0010'\u000eN6";
        objectArray[20] = "\u001b\"\r\u001f_f\u001b\"\u001aCSi\u0001i\u001a]S|\u0006\u0018K\u0004\u0004>";
        objectArray[21] = "\u0013\tA\"Ji\u001a\u0007Bk\td\u001c\u0007Vi\u0014b^\u0016E|Bj\u0019\bI\"uc\u001e\u0002I~wo\u0000\u0003@eIc";
        objectArray[22] = "\u0011+E\u001e\u0001-\u0011+RB\r\"\u000b`R\\\r7\f\u0011\u0003\tZt";
        objectArray[23] = Integer.TYPE;
        ListHudElement$ListItem$3.k[23] = "java/lang/Integer";
        objectArray[24] = Void.TYPE;
        ListHudElement$ListItem$3.k[24] = "java/lang/Void";
        objectArray[25] = "vdP^>4j~R\u0002$ z}\u0019\u0013 (|xC^-1p8Q\u0015-5ldR^$4}8\u007f\u0005(\u0004usZ\u0015\"5";
        objectArray[26] = "_rA2\u007fI_rVnsFE9VpsSBH\u0003$*\u0010";
        objectArray[27] = "\r*2\u001an&\r*%Fb)\u0017a%Xb<\u0010\u0010u\u0006:";
        objectArray[28] = "[^nM4\u0014[^y\u00118\u001bA\u0015y\u000f8\u000eFd+SnD\f";
        objectArray[29] = Float.TYPE;
        ListHudElement$ListItem$3.k[29] = "java/lang/Float";
        objectArray[30] = "-\u001bb5&\r/\u0005+V-\u00160\u0000}(4P$";
        objectArray[31] = "e\\\u000e>Ube\\\u0019bYm\u007f\u0017\u0019|YxxfO#\f3";
        objectArray[32] = "6gS\u0012\u000f\u0012*}QN\u0015\u0006:~\u001a_\u0011\u000e<{@\u0012\u0014\n)y\u001a\u03b4";
        objectArray[33] = "\u0006\u001eDdiV\u001a\u0004F8sB\n\u0007\r)wJ\f\u0002WdzS\u0000BP/oW\u0000\u0002DdXL\u0005\u0003Q\u0019~W\u001d\u0005M-";
        objectArray[34] = "\u0010A\u0012{B\u0017\u0010A\u0005'N\u0018\n\n\u00059N\r\r{Sg\u001aN";
        objectArray[35] = "\u000e\u0000/W?\u0003\u000e\u00008\u000b3\f\u0014K8\u00153\u0019\u0013:mJj";
        objectArray[36] = "z\u0012V\u000fK\u000fz\u0012ASG\u0000`YAMG\u0015g(\u001a\u0018\u0014W";
        objectArray[37] = "q\u001dVoZ7m\u0007T3@#}\u0004\u001f\"D+{\u0001EoI2wAW$I6k\u001dTo@7zA}([6V\u001aU\u0004D's\n_5\f\u0001q\u0003^3e-z\n";
        objectArray[38] = ",\u001f\u001f:PI,\u001f\bf\\F6T\bx\\S1%Y!\u0005\u0013";
        objectArray[39] = "_%j\u001b\u000bh_%}G\u0007gEn}Y\u0007rB\u001f-\u0004V";
        objectArray[40] = "TLYHbPTLN\u0014n_N\u0007N\nnJIv\u001cT6\b";
        objectArray[41] = "`D\u0014\u001b\u0016@`D\u0003G\u001aOz\u000f\u0003Y\u001aZ}~Q\u0007B\u001b";
        objectArray[42] = "9R3U\u0000\u007f%H1\t\u001ak5Kz\u0018\u001dx3\u000e5\u0015\u001bg7T=\u0014\u001c$\u0017N=\u0016\u0013~?O:";
        objectArray[43] = "\u0005>Rtm\u000e\u0019$P(w\u001a\t'\u001b9p\t\u000fbF?k\u000f\u0003\"RtZ\u0015\u001f!f?k\u000f\u0003\"R";
        objectArray[44] = "\u001d*ZJ\u00079\u001d*M\u0016\u000b6\u0007aM\b\u000b#\u0000\u0010\u001bV^d";
        objectArray[45] = "&\u0006/\u0017o\u0012:\u001c-Ku\u0006*\u001ffZq\u000e,\u001a<\u0017|\u0017 Z\u000fUr\u0005(\u0018;";
        objectArray[46] = "9_\u0006\u0012U\u00069_\u0011NY\t#\u0014\u0011PY\u001c$eE\b\u000e";
        objectArray[47] = "V0;~V/\u001e:&n2c\b\u001b>oSy\u0000@x)\rm\u00152$i\nbo";
        objectArray[48] = "\fmo\u0002]\u001b\u001apy\u007f\u0184}P`mN\u0006L\u001b>q\u001a";
        objectArray[49] = "x\u001b2\u0004g\u0013\"[s\u001e\u001c\u0007\u001dX7Fn\u0005o\u0004wAa\u007f'^4\u000bf\r{\u001e3\u0004\u001c";
        objectArray[50] = "\u0004\u000feh\r1\r^n,i\u0385=\u0001{*\u000e)^\u0006a,R";
        objectArray[51] = "{P+.udmX<.\u000f<pO,\"c\u000e'\frt4Y'\u000fs7u+{Ot8\u000f?~T'?2)vC'E";
        objectArray[52] = "H\u0013\u0013EbmCF\u001b\u001cXyB\u0005\u0001C4K\u0012E^\u001di\u001cH\b\u0001I*s^C\u001bKX";
        objectArray[53] = "\u0019\u007f\u0000/\\*If\f-\"'IbnzF5I\u001e\rwF8FpNkZ7$";
        objectArray[54] = "9X\u0018ZG`)Y\u001b@\u007f4(H\u0002G\u001e0)!\u0016K\u001879Z\u001bXFcR";
        objectArray[55] = "ct\u0002!\u000f\u000e'8\u0017~uXc7\u0013y\u000e5'.\u001em\u0017[d2\u0002bu\u000bu7\u0019g\u001fOeu\u0010\u001d";
        objectArray[56] = "ly(w31'z?eMa:j\u0018k7o1y\u001cv!r7\u0016y+r|-d%kusW)ze=s.($tt\u000e";
        objectArray[57] = "'\u001ef\u0006?B \u0004`ZCN/\u001dG\b'\\/;V+CN'\u000b\"Q9\u001c(\u000eya";
        objectArray[58] = "~P\u0007xW\u0010-\u001d\u0012*9tPx QtfK \u001eeIEy\u0018M(\\\u0017";
        objectArray[59] = "F/\"$hIMst8\u0014L]! (C\u001b\u0002|{DsHN-~5x\u001dFt";
        objectArray[60] = "\bq77\u001d\u0014\u001e:-5o\u001e\u0002|7=\u0003,R<hf_{\fkh;\u0000\u001c\u0005c5eo";
        objectArray[61] = "iX\u000e;C\u00129TK\"*B>V\u00123CN\u0007X\u0012#G(g^\u000b=PB#NI4*";
        objectArray[62] = "\b>:W\u0018=\u001e#,*\u0249[\u000eog\u0010\u001ab\u001eb;M";
        objectArray[63] = "]ja%m\u001c\u001f3{)S\u0016K\u007f{)?$\u001b>&pS\u001cCi ~)NLl{N";
        objectArray[64] = "\u001dFaMH|\u0010U?\u0019#b\u001cVfFOPL\u00109\u0019\u001d\u0007\u001f\u0017}]YuNG=G#i\rGvDLdJDa!Lb\u001b\u00116[\u001em\u001eJ\u0006NFmJ\u001a|\u001cIh\u0011*iDI<AP;KLgqEcK\u00187\u000b\u0017lNC\u0007\u001eRt@\u001e:KXb\u0011#";
        objectArray[65] = "4:u4\u0007$-pkex1H0+`\ng:lkg\u0005\u001dr6(-\u0002o.v/\"x";
        objectArray[66] = "?+kC\u000f\u00176z`\u0007k\u01bc\u0006ya\u001fV\u0017bp0\u0014\u0012s{p7\u0000\r\u0013m24Nk";
        objectArray[67] = "\u0006\u001cR\u000bw\n\u0016\u001dQ\u0011OI\n\u001e]v%P\u0006\u0004Z\u000f1IV\u001d0";
        objectArray[68] = "\u0007\u001fh;QK\u0011\u0017\u007f;+\u0013\f\u0000o7G!XD?m\u0011v\f\u001do!\u0013L\u001a\u001c0 +\u0010\u0002\u001bd*\u0016\u0006\n\fdP";
        objectArray[69] = "\r\u000b_\u001dh\\\u0004ZTY\f\u02284\\RRpJU]\u000fF`";
        objectArray[70] = "Is- 2X]j}9XZH{\",XBH-'.?K@pyA;J\u001cs)&2BA-F%dCNn(z*]\u0013\u0012";
        objectArray[71] = "L\u0013]*\u0007k\u0004\u0019@:c4\u0018\u001fo&\u0007<\u000fcK$\t`E\u0019\u0019+\f;u\fA+Xk\u000f^N.\u0003[";
        objectArray[72] = "zne<c\u0019nw5%\t\u001cjfh&m\tlb\u000e>b_q`i7j\u0002/\u000fm66\u0001\u007fhd>k_\u0010k2?d\u001c~4|!9`";
        objectArray[73] = "\u0003^kz\u0018IH]|hf\u001aBX\u007fA\u001a\fYWo\u001a\u0002\u0006\\Oqw\u0007\u0017DX\u0000%_\u0004HLy$\u0001\u0015\u00011?#\u0014\u0006EH>}\u0005O8^ep]FB\fju\u0006v\u0007\brj\u001b\u000f\u0006Vc#f";
        objectArray[74] = "\u0016\u0015:s8\u0003\u0002\fjjR\u0002\u0001\u000f1W;\u0006\u0006\u0015!\u00128\u001b\u0017\u0015;k,\u0002G\fQ";
        objectArray[75] = "\u001c\tu1Ag\bKi9p6\u0000\u0018`l'dXE;<p5\u0000\u0015u8J#\u0001Jt";
        objectArray[76] = "X\u0000Y\u0003\u001d4\u001a\u0011\u000e\u0018 6@\f\u0007\u0017wb\u001dZ]C !@[\u001bFLcQ\f\u0000";
        objectArray[77] = "\"\n\u0014sX=;\u0019A(251\u0004\u0010%^\u0007b@Ms21`IJ{\u000b!m\u0015\u0017B\f?!\u001b\n(H/c\u0012p";
        objectArray[78] = "J\u0002\u0014 \u0017?\u001dU\u000b)+\u02cc{\t\u0000q\u001b5\u0004@\na\u0010N";
        objectArray[79] = "\u000b\u007fk=Gz\u001db}@\u0296\u001cUyf}\u0018x\\(m9";
        objectArray[80] = "oTO7Y}<\u0019Ze7\u0019A|h\u0011z\u0003ZieZ^5vIQb\rxc\u001b";
        objectArray[81] = "f66a\u0012+v;j<+y`o\u007f\f\u0010.6\n:?Obedy#Sm\u0007";
        objectArray[82] = "}c6wL]5i+g(\u0002)o\u0001{N\u0011\u001e~)pE\u0017)iO'G\u0006$mplD\u00116\u0013";
        objectArray[83] = "8DFhm\u0014,]\u0016q\u0007\u00155]h`{\u00173U-cf\u00063OTw\u007fV*%";
        objectArray[84] = "=gV\t\u0006!n*C[ht-jO\u0000\u0013\u0019isB\u0014\nw*o^\u001bh';jE\u001e\u0002c+(Ld";
        objectArray[85] = "-=[6P\u0017$lPr4\u0190\u0014jVyH\u0001uk\u000bmX";
        objectArray[86] = "*%.<W+!yx +.1+,0|yo|t\\U24w\"1L!a,";
        objectArray[87] = "SX\u0007j\u00166\u001bR\u001azri\u0007T&h\bk\fT~jM9\u000fU\u0012nN}\t(";
        objectArray[88] = "P\bR36%YYYwR\u025ai__|.3\b^\u0002h>";
        objectArray[89] = "x\u0001\u001eQ\tZn\u001c\b,]Qc0\u001f\\N<r\r\u0012]\n\u0006d\fM\\2";
        objectArray[90] = "p+\r\u0012%\bf#\u001a\u0012_P{4\n\u001e3b,wTHa5o)P\u0001bY-8\u0007\u001a_Su/\u0001\u0003bE}8\u0001y";
        objectArray[91] = "\ta)JnE\u0000js\n\u0013\u0011\u0004{]\u0015r\u0011\u000fby\u0017o~\u0000wd\u001c}FS:qN\u0013";
        objectArray[92] = "\u0001ZigwO\u0017G\u007f\u001a%)W\u000f<p*[\u0003\fk L\u0018^\u000eo|>L]Y?\u001a";
        objectArray[93] = "Bz$)!<\t$8}Ah\u0014f*\u007f-ZD'u)AlE+p!x|Hw-\u0018";
        objectArray[94] = "1|J7}kb1_e\u0013\u0019\u001fPf\u001dV\u0004\u001cAt\u0006\u0013:(|W4+iei\u0005";
        objectArray[95] = "F?#>\tf\u0004.t%4oR\"y!X]\u0004` }\u0005\nP;s}\u0004p\u00024v&4s^da{X1O3zF";
        objectArray[96] = "\n,|8\u0005@Vxmf\u007f\u001e\u0005mwd\u0013,W()?C{\t-&9FB\u0019 zd\u007f\u0015\u0014|gf\u0010\u0018S\u007fp\u0003";
        objectArray[97] = "g@5%1j{Qw4NtqGn<\"F!\u00061dN*|U?;\u007fa\"Ik[-z#Za<$r~\u0004\u000e8%.}Ti1-s#;c:.`$\u0001u;qa\u001c";
        objectArray[98] = "\u0007\u001fX)~\u0000\u0011\u0002NT*\u000b\u001c-U89\u0006`M\r&5\u001b\u0019LS7|f";
        objectArray[99] = "Y\u0001xxV>\u0012_d,6j\u000f\u001dv.ZX_\\'s61\r\u001cu3\\u\u001d^|I";
        objectArray[100] = "k_\r\u0007}`pD\u0003\u000f@ihW\u0018\u0000\u0017:7\nLW@i4A\u0000\u001628d\u0001\u001a";
        objectArray[101] = "-\t`h-RiEu7W%\u0005qQ\u0011\u0016\"TN&,k\u0013o\nj94";
        objectArray[102] = "\u0017\u0002.L<<\u001eS%\bX\u016f.R/\u001fi8\u001f\u0019q\u0003=XH\n(\u001a\"e^\u0002?\u001aX";
        objectArray[103] = "\u001a-.p#9\u000f22{M=\u000fJ/v+8\u0018!$*}$";
        Object[] objectArray2 = objectArray;
        objectArray[104] = "|\f\f\bmSj\rS\tU\f|\u0011\f\u001e9>-VPFniw\u000e\u000b\u0012/Ta\u0006\u001c\u0012U";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListHudElement$ListItem$3.e(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                ListHudElement$ListItem$3.j[n] = clazz = Class.forName(k[n]);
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
        Field field = ListHudElement$ListItem$3.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListHudElement$ListItem$3.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = ListHudElement$ListItem$3.e(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = ListHudElement$ListItem$3.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListHudElement$ListItem$3.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListHudElement$ListItem$3.c(clazz3, string2, clazz2)) != null) {
                    ListHudElement$ListItem$3.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListHudElement$ListItem$3.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListHudElement$ListItem$3.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListHudElement$ListItem$3.f(568761748193012L, 0L);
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
        Method method = ListHudElement$ListItem$3.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListHudElement$ListItem$3.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = ListHudElement$ListItem$3.e(l, l2);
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
                clazz3 = ListHudElement$ListItem$3.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListHudElement$ListItem$3.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListHudElement$ListItem$3.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListHudElement$ListItem$3.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListHudElement$ListItem$3.f(568761748193012L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListHudElement$ListItem$3.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListHudElement$ListItem$3.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListHudElement$ListItem$3.f(568761748193012L, 0L);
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
            if (c == 'x' || c == 'L' || c == '\u00e7' || c == '\u00d8') {
                field = ListHudElement$ListItem$3.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'x' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'L' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e7' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListHudElement$ListItem$3.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'E' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'D' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ListHudElement$ListItem$3.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ListHudElement$ListItem$3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListHudElement$ListItem$3.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ListHudElement$ListItem$3.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

