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
import net.minecraft.class_304;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.ResizeableHudElement;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.ResizeableHudElementImpl3;
import org.rusherhack.client.impl.ColorSetting$7;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ResizeableHudElementImpl6
extends ResizeableHudElement {
    private final BooleanSetting field556;
    private final BooleanSetting field539;
    private final ColorSetting field124;
    private static final long e;
    private static final String[] n;
    private static final String[] o;
    private static final Map p;
    private static final long[] q;
    private static final Integer[] r;
    private static final Map s;
    private static final Object[] v;
    private static final String[] w;

    @Override
    public double getHeight() {
        return 129.0;
    }

    private int string130(class_304 object) {
        Object object2;
        block4: {
            long l;
            block5: {
                l = e ^ 0x4BF9C2B31D8EL;
                Setting[] settingArray = ResizeableHudElementImpl3.invoke62();
                ResizeableHudElementImpl6 c_DAE861 = object3;
                Object object3 = object;
                object = c_DAE861;
                try {
                    try {
                        object2 = ((class_304)object3).method_1434();
                        if (settingArray != null) break block4;
                        if (object2 == 0) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ResizeableHudElementImpl6.b(class_1512);
                    }
                    return (int)2097152000;
                }
                catch (class_151 class_1513) {
                    throw ResizeableHudElementImpl6.b(class_1513);
                }
            }
            object2 = 838860800;
        }
        return object2;
    }

    public ResizeableHudElementImpl6() {
        super("Keystrokes");
        long l = e ^ 0x175B273CA6CEL;
        long unused0 = 0x19941CAABEA4CB93L ^ l;
        ResizeableHudElementImpl6 c_DAE861 = this;
        long unused1 = 0x3F6DA6F9C14C58DEL ^ l;
        this.field124 = ((ColorSetting)new ColorSetting$7(this, "esJsT", new Color(3 >> 2, (int)100, (int)255)).setVisibility(() -> {
            boolean bl;
            block5: {
                block6: {
                    long l = e ^ 0x2490867EA260L;
                    Setting[] settingArray = ResizeableHudElementImpl3.invoke62();
                    try {
                        try {
                            bl = RusherHackAPI.getHudManager().isThemeColorSynced();
                            if (settingArray != null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw ResizeableHudElementImpl6.b(class_1512);
                        }
                        return 3 >> 1;
                    }
                    catch (class_151 class_1513) {
                        throw ResizeableHudElementImpl6.b(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        })).setAlphaAllowed(3 >> 2);
        ResizeableHudElementImpl6 c_DAE8612 = this;
        long unused2 = 0x7A472D0A93384D7FL ^ l;
        ResizeableHudElementImpl6 c_DAE8613 = this;
        long unused3 = 0x69BE751CA57C0330L ^ l;
        c_DAE8613.field539 = new BooleanSetting("MouseButtons", 3 >> 1);
        ResizeableHudElementImpl6 c_DAE8614 = this;
        long unused4 = 0x7BF943F9D15B1ACCL ^ l;
        c_DAE8613.field556 = new BooleanSetting("SpaceButton", (3 & 5) != 0);
        c_DAE8612.setDescription(CommandProcessingSink.$("Shows what movement keys are being pressed"));
        Setting[] settingArray = new Setting[3];
        settingArray[3 >> 2] = this.field124;
        settingArray[3 >> 1] = this.field539;
        settingArray[2] = this.field556;
        ResizeableHudElementImpl6.p("Y", (Object)c_DAE8612, (Object)settingArray, (long)7743772215477984649L, (long)l);
    }

    @Override
    public void renderContent(RenderContext object, double d, double d2) {
        long l;
        block13: {
            CallSite callSite;
            CallSite callSite2;
            reference var9_9;
            Object object2;
            block12: {
                CallSite callSite3;
                block10: {
                    CallSite callSite4;
                    CallSite callSite5;
                    block11: {
                        l = e ^ 0x5D4A73336A22L;
                        ResizeableHudElementImpl6 c_DAE861 = object2;
                        object2 = object;
                        object = c_DAE861;
                        callSite5 = ResizeableHudElementImpl6.p("\u00ca", (long)-6376740830823737252L, (long)l);
                        Object object3 = object;
                        var9_9 = (ResizeableHudElementImpl6.p("Y", (Object)object3, (long)-6368615713781283033L, (long)l) - 12.0) / 3.0;
                        object2 = ResizeableHudElementImpl6.p("Y", (Object)object3, (long)-6370397602639468370L, (long)l);
                        callSite2 = ResizeableHudElementImpl6.p("Y", (Object)object3, (long)-6368938084558428523L, (long)l);
                        callSite = ResizeableHudElementImpl6.p("Y", (Object)ResizeableHudElementImpl6.p("J", (Object)object3, (long)-6368825239715758046L, (long)l), (long)-6369804931841350939L, (long)l);
                        if (ResizeableHudElementImpl6.p("Y", (Object)((Boolean)((Object)ResizeableHudElementImpl6.p("Y", (Object)ResizeableHudElementImpl6.p("J", (Object)object3, (long)-6369406308857578757L, (long)l), (long)-6370233683237026667L, (long)l))), (long)-6369735713971059469L, (long)l) != false) {
                            long unused0 = 0x2CC4DB4C7F5197D1L ^ l;
                            CallSite callSite6 = ResizeableHudElementImpl6.p("\u00ca", "jQd", (long)-6368237721926417479L, (long)l);
                            long unused1 = 0x36976D176EBC21B4L ^ l;
                            reference v2 = var9_9;
                            ResizeableHudElementImpl6.p("Y", (Object)object2, (double)3.0, (double)3.0, (double)v2, (double)v2, (int)ResizeableHudElementImpl6.p("Y", (Object)object, (Object)ResizeableHudElementImpl6.p("J", (Object)ResizeableHudElementImpl6.p("J", (Object)ResizeableHudElementImpl6.p("R", (long)-6376851854919798896L, (long)l), (long)-6368168450001205954L, (long)l), (long)-6376961323092327181L, (long)l), (long)-6370015635010294098L, (long)l), (long)-6368413828003297554L, (long)l);
                            long unused2 = 0x4942A69D200F8462L ^ l;
                            ResizeableHudElementImpl6.p("Y", (Object)callSite2, (Object)ResizeableHudElementImpl6.p("\u00ca", "tuz", (long)-6369078096636944916L, (long)l), (double)(3.0 + var9_9 / 2.0 - ResizeableHudElementImpl6.p("Y", (Object)callSite2, (Object)ResizeableHudElementImpl6.p("\u00ca", "jQd", (long)-6368237721926417479L, (long)l), (long)-6369881041499656996L, (long)l) / 2.0), (double)(3.0 + var9_9 / 2.0 - ResizeableHudElementImpl6.p("Y", (Object)callSite2, (long)-6376930762553592967L, (long)l) / 2.0), (int)callSite, (long)-6369216576852369666L, (long)l);
                        }
                        callSite4 = ResizeableHudElementImpl6.p("Y", (Object)ResizeableHudElementImpl6.p("Y", (Object)ResizeableHudElementImpl6.p("J", (Object)ResizeableHudElementImpl6.p("J", (Object)ResizeableHudElementImpl6.p("R", (long)-6376851854919798896L, (long)l), (long)-6368168450001205954L, (long)l), (long)-6368907776484374842L, (long)l), (long)-6369516911707302108L, (long)l), (long)-6376758756492162677L, (long)l);
                        try {
                            reference v3 = var9_9;
                            ResizeableHudElementImpl6.p("Y", (Object)object2, (double)(6.0 + var9_9), (double)3.0, (double)v3, (double)v3, (int)ResizeableHudElementImpl6.p("Y", (Object)object, (Object)ResizeableHudElementImpl6.p("J", (Object)ResizeableHudElementImpl6.p("J", (Object)ResizeableHudElementImpl6.p("R", (long)-6376851854919798896L, (long)l), (long)-6368168450001205954L, (long)l), (long)-6368907776484374842L, (long)l), (long)-6370015635010294098L, (long)l), (long)-6368413828003297554L, (long)l);
                            ResizeableHudElementImpl6.p("Y", (Object)callSite2, (Object)callSite4, (double)(6.0 + var9_9 + var9_9 / 2.0 - ResizeableHudElementImpl6.p("Y", (Object)callSite2, (Object)callSite4, (long)-6369881041499656996L, (long)l) / 2.0), (double)(3.0 + var9_9 / 2.0 - ResizeableHudElementImpl6.p("Y", (Object)callSite2, (long)-6376930762553592967L, (long)l) / 2.0), (int)callSite, (long)-6369216576852369666L, (long)l);
                            callSite3 = ResizeableHudElementImpl6.p("Y", (Object)((Boolean)((Object)ResizeableHudElementImpl6.p("Y", (Object)ResizeableHudElementImpl6.p("J", (Object)object, (long)-6369406308857578757L, (long)l), (long)-6370233683237026667L, (long)l))), (long)-6369735713971059469L, (long)l);
                            if (callSite5 != null) break block10;
                            if (callSite3 == false) break block11;
                        }
                        catch (class_151 class_1512) {
                            throw ResizeableHudElementImpl6.p("\u00ca", (Object)class_1512, (long)-6377031635680080672L, (long)l);
                        }
                        long unused3 = 0x2740F76733BD4E4AL ^ l;
                        callSite4 = ResizeableHudElementImpl6.p("\u00ca", "RMB", (long)-6369078096636944916L, (long)l);
                        long unused4 = 0x4852D6C567C1FE47L ^ l;
                        reference v6 = var9_9;
                        ResizeableHudElementImpl6.p("Y", (Object)object2, (double)(9.0 + var9_9 * 2.0), (double)3.0, (double)v6, (double)v6, (int)ResizeableHudElementImpl6.p("Y", (Object)object, (Object)ResizeableHudElementImpl6.p("J", (Object)ResizeableHudElementImpl6.p("J", (Object)ResizeableHudElementImpl6.p("R", (long)-6376851854919798896L, (long)l), (long)-6368168450001205954L, (long)l), (long)-6368140951214461152L, (long)l), (long)-6370015635010294098L, (long)l), (long)-6368413828003297554L, (long)l);
                        long unused5 = 0x48494AAF21485481L ^ l;
                        ResizeableHudElementImpl6.p("Y", (Object)callSite2, (Object)ResizeableHudElementImpl6.p("\u00ca", "tQd", (long)-6368237721926417479L, (long)l), (double)(9.0 + var9_9 * 2.0 + var9_9 / 2.0 - ResizeableHudElementImpl6.p("Y", (Object)callSite2, (Object)ResizeableHudElementImpl6.p("\u00ca", "RMB", (long)-6369078096636944916L, (long)l), (long)-6369881041499656996L, (long)l) / 2.0), (double)(3.0 + var9_9 / 2.0 - ResizeableHudElementImpl6.p("Y", (Object)callSite2, (long)-6376930762553592967L, (long)l) / 2.0), (int)callSite, (long)-6369216576852369666L, (long)l);
                    }
                    callSite4 = ResizeableHudElementImpl6.p("Y", (Object)ResizeableHudElementImpl6.p("Y", (Object)ResizeableHudElementImpl6.p("J", (Object)ResizeableHudElementImpl6.p("J", (Object)ResizeableHudElementImpl6.p("R", (long)-6376851854919798896L, (long)l), (long)-6368168450001205954L, (long)l), (long)-6368655055609075443L, (long)l), (long)-6369516911707302108L, (long)l), (long)-6376758756492162677L, (long)l);
                    reference v7 = var9_9;
                    ResizeableHudElementImpl6.p("Y", (Object)object2, (double)3.0, (double)(6.0 + var9_9), (double)v7, (double)v7, (int)ResizeableHudElementImpl6.p("Y", (Object)object, (Object)ResizeableHudElementImpl6.p("J", (Object)ResizeableHudElementImpl6.p("J", (Object)ResizeableHudElementImpl6.p("R", (long)-6376851854919798896L, (long)l), (long)-6368168450001205954L, (long)l), (long)-6368655055609075443L, (long)l), (long)-6370015635010294098L, (long)l), (long)-6368413828003297554L, (long)l);
                    ResizeableHudElementImpl6.p("Y", (Object)callSite2, (Object)callSite4, (double)(3.0 + var9_9 / 2.0 - ResizeableHudElementImpl6.p("Y", (Object)callSite2, (Object)callSite4, (long)-6369881041499656996L, (long)l) / 2.0), (double)(6.0 + var9_9 + var9_9 / 2.0 - ResizeableHudElementImpl6.p("Y", (Object)callSite2, (long)-6376930762553592967L, (long)l) / 2.0), (int)callSite, (long)-6369216576852369666L, (long)l);
                    callSite4 = ResizeableHudElementImpl6.p("Y", (Object)ResizeableHudElementImpl6.p("Y", (Object)ResizeableHudElementImpl6.p("J", (Object)ResizeableHudElementImpl6.p("J", (Object)ResizeableHudElementImpl6.p("R", (long)-6376851854919798896L, (long)l), (long)-6368168450001205954L, (long)l), (long)-6369167821572479843L, (long)l), (long)-6369516911707302108L, (long)l), (long)-6376758756492162677L, (long)l);
                    reference v8 = var9_9;
                    ResizeableHudElementImpl6.p("Y", (Object)object2, (double)(6.0 + var9_9), (double)(6.0 + var9_9), (double)v8, (double)v8, (int)ResizeableHudElementImpl6.p("Y", (Object)object, (Object)ResizeableHudElementImpl6.p("J", (Object)ResizeableHudElementImpl6.p("J", (Object)ResizeableHudElementImpl6.p("R", (long)-6376851854919798896L, (long)l), (long)-6368168450001205954L, (long)l), (long)-6369167821572479843L, (long)l), (long)-6370015635010294098L, (long)l), (long)-6368413828003297554L, (long)l);
                    ResizeableHudElementImpl6.p("Y", (Object)callSite2, (Object)callSite4, (double)(6.0 + var9_9 + var9_9 / 2.0 - ResizeableHudElementImpl6.p("Y", (Object)callSite2, (Object)callSite4, (long)-6369881041499656996L, (long)l) / 2.0), (double)(6.0 + var9_9 + var9_9 / 2.0 - ResizeableHudElementImpl6.p("Y", (Object)callSite2, (long)-6376930762553592967L, (long)l) / 2.0), (int)callSite, (long)-6369216576852369666L, (long)l);
                    callSite4 = ResizeableHudElementImpl6.p("Y", (Object)ResizeableHudElementImpl6.p("Y", (Object)ResizeableHudElementImpl6.p("J", (Object)ResizeableHudElementImpl6.p("J", (Object)ResizeableHudElementImpl6.p("R", (long)-6376851854919798896L, (long)l), (long)-6368168450001205954L, (long)l), (long)-6369578853109053943L, (long)l), (long)-6369516911707302108L, (long)l), (long)-6376758756492162677L, (long)l);
                    try {
                        reference v9 = var9_9;
                        ResizeableHudElementImpl6.p("Y", (Object)object2, (double)(9.0 + var9_9 * 2.0), (double)(6.0 + var9_9), (double)v9, (double)v9, (int)ResizeableHudElementImpl6.p("Y", (Object)object, (Object)ResizeableHudElementImpl6.p("J", (Object)ResizeableHudElementImpl6.p("J", (Object)ResizeableHudElementImpl6.p("R", (long)-6376851854919798896L, (long)l), (long)-6368168450001205954L, (long)l), (long)-6369578853109053943L, (long)l), (long)-6370015635010294098L, (long)l), (long)-6368413828003297554L, (long)l);
                        ResizeableHudElementImpl6.p("Y", (Object)callSite2, (Object)callSite4, (double)(9.0 + var9_9 * 2.0 + var9_9 / 2.0 - ResizeableHudElementImpl6.p("Y", (Object)callSite2, (Object)callSite4, (long)-6369881041499656996L, (long)l) / 2.0), (double)(6.0 + var9_9 + var9_9 / 2.0 - ResizeableHudElementImpl6.p("Y", (Object)callSite2, (long)-6376930762553592967L, (long)l) / 2.0), (int)callSite, (long)-6369216576852369666L, (long)l);
                        if (callSite5 != null) break block12;
                        callSite3 = ResizeableHudElementImpl6.p("Y", (Object)((Boolean)((Object)ResizeableHudElementImpl6.p("Y", (Object)ResizeableHudElementImpl6.p("J", (Object)object, (long)-6369966370788210085L, (long)l), (long)-6370233683237026667L, (long)l))), (long)-6369735713971059469L, (long)l);
                    }
                    catch (class_151 class_1513) {
                        throw ResizeableHudElementImpl6.p("\u00ca", (Object)class_1513, (long)-6377031635680080672L, (long)l);
                    }
                }
                try {
                    if (callSite3 == false) break block13;
                    long unused6 = 0x524042F1F55EB833L ^ l;
                    ResizeableHudElementImpl6.p("\u00ca", "uLg_c", (long)-6368237721926417479L, (long)l);
                }
                catch (class_151 class_1514) {
                    throw ResizeableHudElementImpl6.p("\u00ca", (Object)class_1514, (long)-6377031635680080672L, (long)l);
                }
            }
            long unused7 = 0x2CB79C8A3FAB71F0L ^ l;
            ResizeableHudElementImpl6.p("Y", (Object)object2, (double)3.0, (double)(9.0 + var9_9 * 2.0), (double)(var9_9 * 3.0 + 6.0), (double)var9_9, (int)ResizeableHudElementImpl6.p("Y", (Object)object, (Object)ResizeableHudElementImpl6.p("J", (Object)ResizeableHudElementImpl6.p("J", (Object)ResizeableHudElementImpl6.p("R", (long)-6376851854919798896L, (long)l), (long)-6368168450001205954L, (long)l), (long)-6368729301332500955L, (long)l), (long)-6370015635010294098L, (long)l), (long)-6368413828003297554L, (long)l);
            long unused8 = 0x2FD15FEEA5DBB65BL ^ l;
            ResizeableHudElementImpl6.p("Y", (Object)callSite2, (Object)ResizeableHudElementImpl6.p("\u00ca", "X\\\\JON", (long)-6369078096636944916L, (long)l), (double)(3.0 + (var9_9 * 3.0 + 6.0) / 2.0 - ResizeableHudElementImpl6.p("Y", (Object)callSite2, (Object)ResizeableHudElementImpl6.p("\u00ca", "uLg_c", (long)-6368237721926417479L, (long)l), (long)-6369881041499656996L, (long)l) / 2.0), (double)(9.0 + var9_9 * 2.0 + var9_9 / 2.0 - ResizeableHudElementImpl6.p("Y", (Object)callSite2, (long)-6376930762553592967L, (long)l) / 2.0), (int)callSite, (long)-6369216576852369666L, (long)l);
        }
        try {
            if (ResizeableHudElementImpl6.p("\u00ca", (long)-6369039796327483762L, (long)l) != false) {
                ResizeableHudElementImpl6.p("\u00ca", (Object)new Setting[2], (long)-6369650737472226773L, (long)l);
            }
        }
        catch (class_151 class_1515) {
            throw ResizeableHudElementImpl6.p("\u00ca", (Object)class_1515, (long)-6377031635680080672L, (long)l);
        }
    }

    @Override
    public double getWidth() {
        return 129.0;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static String e(byte[] byArray) {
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

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x761;
        if (o[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])p.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    p.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ResizeableHudElementImpl6", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = ResizeableHudElementImpl6.n[n2].getBytes("ISO-8859-1");
            ResizeableHudElementImpl6.o[n2] = ResizeableHudElementImpl6.e(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ResizeableHudElementImpl6.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableHudElementImpl6" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7130;
        if (r[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = q[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])s.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    s.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ResizeableHudElementImpl6", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ResizeableHudElementImpl6.r[n2] = n3;
        }
        return r[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ResizeableHudElementImpl6.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableHudElementImpl6" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int S(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (w[n3] != null) {
            return n3;
        }
        Object object = v[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 19;
            case 1 -> 60;
            case 2 -> 29;
            case 3 -> 47;
            case 4 -> 9;
            case 5 -> 62;
            case 6 -> 21;
            case 7 -> 23;
            case 8 -> 4;
            case 9 -> 38;
            case 10 -> 28;
            case 11 -> 6;
            case 12 -> 61;
            case 13 -> 59;
            case 14 -> 8;
            case 15 -> 36;
            case 16 -> 50;
            case 17 -> 18;
            case 18 -> 63;
            case 19 -> 34;
            case 20 -> 37;
            case 21 -> 39;
            case 22 -> 42;
            case 23 -> 51;
            case 24 -> 22;
            case 25 -> 13;
            case 26 -> 52;
            case 27 -> 24;
            case 28 -> 25;
            case 29 -> 12;
            case 30 -> 33;
            case 31 -> 49;
            case 32 -> 43;
            case 33 -> 20;
            case 34 -> 46;
            case 35 -> 44;
            case 36 -> 1;
            case 37 -> 0;
            case 38 -> 31;
            case 39 -> 35;
            case 40 -> 27;
            case 41 -> 2;
            case 42 -> 10;
            case 43 -> 53;
            case 44 -> 3;
            case 45 -> 30;
            case 46 -> 5;
            case 47 -> 11;
            case 48 -> 41;
            case 49 -> 7;
            case 50 -> 45;
            case 51 -> 14;
            case 52 -> 57;
            case 53 -> 26;
            case 54 -> 32;
            case 55 -> 58;
            case 56 -> 56;
            case 57 -> 54;
            case 58 -> 40;
            case 59 -> 55;
            case 60 -> 48;
            case 61 -> 15;
            case 62 -> 17;
            default -> 16;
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
        ResizeableHudElementImpl6.w[n3] = new String(cArray);
        return n3;
    }

    private static void l() {
        Object[] objectArray = v;
        v[0] = "\u00132?\u0010\n]\u000f(=L\u0010I\u001f+v]\u0014A\u0019.,\u0010\u0011E\f,vV";
        objectArray[1] = "ASz\u000fx\u001f]IxSb\u000bMJ3Bf\u0003KOi\u000fk\u001aG\u000fnD~\u001eGOz\u000fI\u0005BNoro\u001eZHsF";
        objectArray[2] = Boolean.TYPE;
        ResizeableHudElementImpl6.w[2] = "java/lang/Boolean";
        objectArray[3] = "x0\fK\u0013/s?\u001d\u0004\u007f,}=\u001fKS";
        objectArray[4] = ")d7\u0004Ir7l-K\u0001r-f5\f\bimG.\n\u000bb\"k\u0012\u0010\u0017w/l$\u0017";
        objectArray[5] = "u\u000f3\u0011\u0007:i\u00151M\u001d.y\u0016z\\\u0019&\u007f\u0013 \u0011\u0014?sS2Z\u0014;o\u000f1\u0011\u001d:~S\u001cJ\u0011\nv\u00189Z\u001b;";
        objectArray[6] = "\u001c'\u0003ABZ\u0017(\u0012\u000e?B\u0004/\u001bG";
        objectArray[7] = Void.TYPE;
        ResizeableHudElementImpl6.w[7] = "java/lang/Void";
        objectArray[8] = "\u000bLU\u0011\u0006@\u0017VWM\u001cT\u0007U\u001c\\\u001bG\u0001\u0010AZ\u0000A\rPU\u00116Z\u000bRW^\u001af\u0001JFV\u001aR";
        objectArray[9] = "7[7\u000eI\u001a+A5RS\u000e;B~CT\u001d=\u0007%TR\u0003+\u0007\u001dAO\u0007\r]9LH";
        objectArray[10] = "z7b\u0018\ndf-`D\u0010pv.+U\u0017cpkcS\u0019e`7`\u00181Wp$qC\ntV*kP\u0011v`7dT\u0014t";
        objectArray[11] = "xB~\u0003d;Q{b\u0019fgKor\u001a-vL|t_ppWzx\u001fd;pke\u0005j{D5";
        objectArray[12] = "\u0011)\u0000XW\\\r3\u0002\u0004MH\u001d0I\u0015J[\u001bu\u0004\u0019HD\u001f5\u0003XU[\u00118\u0002\u0005V@\u0010<I5JD\u0013:\t\u0012u[\u00118\u0002\u0005V@\u0010<4\u001fKB";
        objectArray[13] = "VX+pMLJB),WXZAb=SP\\D8p^IP\u0004>;Q]\\Xb\u0017m\\WN),^[UO~\u001a";
        objectArray[14] = "ax+bd\t}b)>~\u001dmab/z\u0015kd8bw\fg$>)x\u0018kxb\u0005D\u0019`n)>s\u000e<N";
        objectArray[15] = " xnD[c<bl\u0018Aw,a'\tFd*$z\u000f]b&dnDzs;~`\u0004N";
        objectArray[16] = "\tA.Gjw\u0002N?\b\u000by\tE;R";
        objectArray[17] = "14\u007fuZ{14h)Vt+\u007fh7Va,\u000e8k\u0003";
        objectArray[18] = Integer.TYPE;
        ResizeableHudElementImpl6.w[18] = "java/lang/Integer";
        objectArray[19] = "w\u0017\u0007\u0006[5k\r\u0005ZA!{\u000eNKE)}\u000b\u0014\u0006H0qK\u0012MG$}\u0017NNF.lK)nF.l7\u0005FM%j\u0000\u0012";
        objectArray[20] = Double.TYPE;
        ResizeableHudElementImpl6.w[20] = "java/lang/Double";
        objectArray[21] = "8o.p\u001c\\$u,,\u0006H4vg=\u0002@2s=p\u0007D'qg\u047b";
        objectArray[22] = "sJc\rEdZs\u007f\u0017G8@go\u0014\f)GtiQQ/\\re\u0011Ed{cx\u000bK$O=";
        objectArray[23] = "B0LcG2B0[?K=X{[!K(_\n\u000b|\u001f";
        objectArray[24] = "y\u007f\u0005}_cy\u007f\u0012!Slc4\u0012?SydECf\u0004;";
        objectArray[25] = "5H8iv\u00145H/5z\u001b/\u0003/+z\u000e(r\u007fv+";
        objectArray[26] = "Fk7b0'Fk ><(\\   <=[Qryl";
        objectArray[27] = "rl\u0016Chanv\u0014\u001fru~u_\u000ev}xp\u0005C{dt06\u0001uv|r\u0002";
        objectArray[28] = "%KT\u0013\u0012S\frH\t\u0010\u000f\u0016fX\n[\u001e\u0011u^O\u0006\u0018\nsR\u000f\u0012S-bO\u0015\u001c\u0013\u0019<";
        objectArray[29] = "7F})RU+\\\u007fuHA;_4dLI=Zn)AP1\u001aHrSH=FRfCK\u0019dS";
        objectArray[30] = "[I~VbpGS|\nxdWP7\u001b|lQUmVqu]\u0015j\u0001cqQV71XpPvx\u0016qbQI";
        objectArray[31] = "qX D{\u0019q\n$Q\u0005J-H\u0002FcI-N5Q\u0005\u0014<\u000e3@:W\"\r=+";
        objectArray[32] = "d\u0001y9\u0000^7Ha4{Kj\u0004G-\u0017an\u001en?\u0016^\u0007\u001cn)\u0004\\8\u0017</\u0012$";
        objectArray[33] = "u\u000b\u0007?&h#NB8\u00179q\tfks+quRngl{\u0011Hde5\u001c";
        objectArray[34] = "\u0006r\"atB\u001ey7\u0011pB\u0000R,ikF5\u007f,vtB\u0010\u001bqj`_Fq:`t^|a!{{P\u0011y*n\u000b";
        objectArray[35] = "\u001aq\u000eE\u000fy\u0002z\u001b5\u000by\u001cF\u0005N\u0011~\u0001|\u0005I\u0001\u0014[w\n\f\u001a+\u000b~\u0001Gpn\tr\u0014J\u001dv\u0002gd";
        objectArray[36] = "n{Y>\nP3zH\u000e\u04b9/5q\u0006\u007f\u000bIn'U1sD #\bt\b\u0010bpI\u000e";
        objectArray[37] = "y\u001e\u001dX4B$\u001f\fh\u04a7=t\u001bEXwP6@\u0012\u000f";
        objectArray[38] = "G)\u000eIr*Y;\u0017@\u001e+F5(Yd%M&,Dr8KIOA//\u0011 \u001dBst+%\r\u001e|#V(L\u0019nD";
        objectArray[39] = "Ls0r'^Tx%\u00027^JD3f%^lU\u0010\u00023M\u000f+ yg\u000f\\jZ";
        objectArray[40] = "'`#}S#!v`758zl<a\\4Cb<qXR$p3|\u000f8oz'}5";
        objectArray[41] = "Y>\u0000[~nV>\u0004\u0017\u0001\u05187g\u001a\u0017jd\u000en\u0010\u0016g\u0001\n9\u0019\u0002=\u007fR<\u001dX\u0001";
        objectArray[42] = "|{\u007f\ry\rj6wS\u0010\bsgaXG_\"644{\r-{}R [~5";
        objectArray[43] = "}\t\u0005@1z&_V\u000eIy{\u001eZV%K/\\\u0002\tv\u001cv[T]-`}\u001c\\\rI";
        objectArray[44] = "\u0007xo\b5\u0007X0#RP\u0012Tf>N,\u0005CR2I,\t_f$52\rHb:\f;\u0007Io_\bl\u000e]5!Pi\n\u0007\t";
        objectArray[45] = "&\u0010\u0002.\\){\u0011\u0013\u001e\u04e7V+\u0015Z.\u001f;iN\ry";
        objectArray[46] = "+dP+\u001cA 6V=d\u001f4QI9\u0001\u0013\u0004jM3\u001e%>kB9\b~vvB$^\u0014=|V%d";
        objectArray[47] = "\f\u0018\u0005j!'\u0012\n\u001ccM%\u001a\u0011\u0007]13\u0001\u001e\u0017\u0006q-Q\u0013Bo#.\rHxj3r\u0002\u001f\u0005gru\u0010x\u0014xv+\u0007\u0005\u00199q9`\u0013\u0006?|3\u001bGDl=I\f\u0006Cd*4\u0001GDvM";
        objectArray[48] = "\u0011{}\u0007\u000e\u0015\u00076uYg\u0010\u001egcR0GO:>>\f\u0015@{\u007fXWC\u00135";
        objectArray[49] = "$\u00074B]\u0005j\u0016k\u0012=\u0019\u0014Q2\u0013V\u000f}\u00031O\r5(\tgI\u0007\\z\n;\u0012=";
        objectArray[50] = "\u001dj\u000fx\u001b(K/J\u007f*\u0517t-K.Z,\u001efA:[\u0016";
        objectArray[51] = "\fxus:kO:ca]?Z}Dv;,mll}0*Z{\n}=-[mdc/4R\u0001";
        objectArray[52] = "\u001eck\u001d]3\b.cC46\u0011\u007fuHca@#-$_3OciB\u0004e\u001c-";
        objectArray[53] = "LCF\u001cY|\u0011BW,\u014a\u0003\u0006KL\\_n\u001e@Y";
        objectArray[54] = "aea\u001a&jw(iDOony\u007fO\u00188>, #$j0ecE\u007f<c+";
        objectArray[55] = "s_p9\u0011\u0013e\u0012xgx\u0016|Cnl/A,\u00171\u0000\u0013\u0013\"_rfHEq\u0011";
        objectArray[56] = "?}f\u001er\u000eb|w.d\u001csCgBw\u0011\u000fpx\u0015i\u0016r}9\u0012{q";
        objectArray[57] = "PN\u000fpq\u0015\u000b\u0018\\>\t\u0016VYPfe$\u0002\u0019\u000b=\tJ@N@;c\u0001JZA\u0001";
        objectArray[58] = "\u0010AEOh\u0011\u0016W\u0006\u0005\u000e\u001eCNCSI\u000e*\u0013EU~Z@XOA\u007f`\u0010AEOh\u0011\u0016W\u0006\u0005\u000e";
        objectArray[59] = "&:\u0014\u001ahpe$\u0017\u0014\u0003#m/Q+n$k/H\u001eg\"\u0017*PJa(j'\u0011MsO{8\u0015\u0013d2vy\u0012\u0001\u0003#i}L\u0016~.(z^qo1,$I\fbp+6.\u001a}v&<UN?%gF\u0013Me++8KHaq\u0017";
        objectArray[60] = "9e\t\u0006W\rz'\u001f\u00140Mo`:\tK]x}\u000e\u0018QQd\u001cJ\u0000\u0001]8u\u0018\u0003]\u0006\u0002!J\u0002T\n|yO\u0006\u000e6";
        objectArray[61] = "\u001cDoCSt]\u0004m\t.#\"\u0006p\bE5KTsT\u001e\u000f\u001e^%R\u0014fL]y\t.";
        objectArray[62] = "(G;KqrsPh\u0013\u0011d)WbNF3v\u000b>\"\u007f{2\u0003oIi6:]";
        objectArray[63] = "pHux:\u0019f\u0005}&S\u001c\u007fTk-\u0004K/\u00013A8\u0019!Hw'cOr\u0006";
        objectArray[64] = "fRSpV6;SB@EI7\r\u0003&F3*IH9/(h\u0003U)U5,HJ@";
        objectArray[65] = "\u0017n\u001d E\"\u0001#\u0015~,'\u0018r\u0003u{pI/Y\u0019G\"Fn\u001f\u007f\u001ct\u0015 ";
        objectArray[66] = "\u001e=\u00134j(\u0000/\n=\u0006)\u001f! ?`:20\u000f7f:r1\u0010cd!\u000f<QdvF";
        objectArray[67] = "\u001crt\u0000X/C}g\u0007`5\u0016\u0002e@]9\u001dz>W\u000ea";
        objectArray[68] = "'\ta\u001fL+,NiO(8*LT\u000fR6!_\u000fOLf,\nf\u001dO:w0";
        Object[] objectArray2 = objectArray;
        objectArray[69] = "\u0010\u0010_1\u0004'\u001f\u0010[}{\u02ca~IE}\u0010-G@O|\u001dH";
    }

    private static Class T(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ResizeableHudElementImpl6.S(l, l2);
            object = v[n];
            try {
                if (!(object instanceof String)) break block2;
                ResizeableHudElementImpl6.v[n] = clazz = Class.forName(w[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field w(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field x(Class clazz, String string, Class clazz2) {
        Field field = ResizeableHudElementImpl6.w(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ResizeableHudElementImpl6.x(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field U(long l, long l2) {
        int n = ResizeableHudElementImpl6.S(l, l2);
        Object object = v[n];
        if (object instanceof String) {
            String string = w[n];
            int n2 = string.indexOf(8);
            Class clazz = ResizeableHudElementImpl6.T(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ResizeableHudElementImpl6.T(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ResizeableHudElementImpl6.w(clazz3, string2, clazz2)) != null) {
                    ResizeableHudElementImpl6.v[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ResizeableHudElementImpl6.x(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ResizeableHudElementImpl6.v[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ResizeableHudElementImpl6.T(1156425811160240L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method w(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method x(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ResizeableHudElementImpl6.w(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ResizeableHudElementImpl6.x(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method V(long l, long l2) {
        int n = ResizeableHudElementImpl6.S(l, l2);
        Object object = v[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = w[n];
                int n3 = string2.indexOf(8);
                clazz3 = ResizeableHudElementImpl6.T(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ResizeableHudElementImpl6.T(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ResizeableHudElementImpl6.w(clazz, string, clazz2, n2, classArray2)) != null) {
                        ResizeableHudElementImpl6.v[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ResizeableHudElementImpl6.T(1156425811160240L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ResizeableHudElementImpl6.x(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ResizeableHudElementImpl6.v[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ResizeableHudElementImpl6.T(1156425811160240L, 0L);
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

    private static MethodHandle l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'J' || c == '\u00f1' || c == 'R' || c == 'A') {
                field = ResizeableHudElementImpl6.U(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'J' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f1' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'R' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ResizeableHudElementImpl6.V(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ca' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ResizeableHudElementImpl6.l(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite p(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableHudElementImpl6" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ResizeableHudElementImpl6.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ResizeableHudElementImpl6.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ResizeableHudElementImpl6.class, "l", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

