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
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Spammer;
import org.rusherhack.client.impl.field243;
import org.rusherhack.client.impl.field255;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class LagDetector
extends ToggleableModule {
    private final BooleanSetting field337;
    private boolean decode9;
    private final ColorSetting invoke131;
    private final BooleanSetting invoke42;
    private final NumberSetting<Float> string86;
    private final DecimalFormat field52;
    private final BooleanSetting decode2;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    @Override
    public boolean isListening() {
        boolean bl;
        block10: {
            block11: {
                long l = a ^ 0xB22A7918928L;
                String string = Spammer.i();
                try {
                    try {
                        try {
                            try {
                                bl = super.isListening();
                                if (string != null) break block10;
                                if (bl) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw LagDetector.a(class_1512);
                            }
                            bl = Globals.mc.method_1542();
                            if (string != null) break block10;
                        }
                        catch (class_151 class_1513) {
                            throw LagDetector.a(class_1513);
                        }
                        if (!bl) {
                        }
                        break block11;
                    }
                    catch (class_151 class_1514) {
                        throw LagDetector.a(class_1514);
                    }
                    return (5 >> 2) != 0;
                }
                catch (class_151 class_1515) {
                    throw LagDetector.a(class_1515);
                }
            }
            bl = false;
        }
        return bl;
    }

    @Subscribe
    private void invoke36(EventRender2D eventRender2D) {
        Object object;
        long l;
        LagDetector module_AB1B82;
        long l2;
        block28: {
            block29: {
                String string;
                block24: {
                    block25: {
                        LagDetector module_AB1B822;
                        block26: {
                            block27: {
                                l2 = a ^ 0x6B7CE16A23C4L;
                                string = field243.i();
                                module_AB1B82 = iFontRenderer;
                                l = System.currentTimeMillis() - field255.field482.getLastUpdate();
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        float f = (float)l - ((Float)((Setting)((Object)LagDetector.d("\u00db", (Object)module_AB1B82, (long)1725243444264561600L, (long)l2))).getValue()).floatValue() * 1000.0f;
                                                        object = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
                                                        if (string != null) break block24;
                                                        if (object >= 0) break block25;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw (Throwable)LagDetector.d("\u00ff", (Object)class_1512, (long)1725902481397671000L, (long)l2);
                                                    }
                                                    module_AB1B822 = module_AB1B82;
                                                    if (string == null) {
                                                    }
                                                    break block26;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw (Throwable)LagDetector.d("\u00ff", (Object)class_1513, (long)1725902481397671000L, (long)l2);
                                                }
                                                if (!((Boolean)((Setting)((Object)LagDetector.d("\u00db", (Object)module_AB1B822, (long)1726520665877120246L, (long)l2))).getValue()).booleanValue()) break block27;
                                            }
                                            catch (class_151 class_1514) {
                                                throw (Throwable)LagDetector.d("\u00ff", (Object)class_1514, (long)1725902481397671000L, (long)l2);
                                            }
                                            module_AB1B822 = module_AB1B82;
                                            if (string != null) break block26;
                                        }
                                        catch (class_151 class_1515) {
                                            throw (Throwable)LagDetector.d("\u00ff", (Object)class_1515, (long)1725902481397671000L, (long)l2);
                                        }
                                        if (LagDetector.d("\u00db", (Object)module_AB1B822, (long)1725434112530705800L, (long)l2) != false) {
                                        }
                                        break block27;
                                    }
                                    catch (class_151 class_1516) {
                                        throw (Throwable)LagDetector.d("\u00ff", (Object)class_1516, (long)1725902481397671000L, (long)l2);
                                    }
                                    long unused1 = 0x414263F31A3EB6BDL ^ l2;
                                    LagDetector.d("y", (Object)module_AB1B82, (3 & 4) != 0, (Object)"Taurbv'mt$ik'hhj`au$ke`cnj`", (long)1726713879754062472L, (long)l2);
                                }
                                catch (class_151 class_1517) {
                                    throw (Throwable)LagDetector.d("\u00ff", (Object)class_1517, (long)1725902481397671000L, (long)l2);
                                }
                            }
                            module_AB1B822 = module_AB1B82;
                        }
                        LagDetector.d("\u00f3", (Object)module_AB1B822, (3 ^ 3) != 0, (long)1725434112530705800L, (long)l2);
                        return;
                    }
                    object = (Boolean)((Setting)((Object)LagDetector.d("\u00db", (Object)module_AB1B82, (long)1726520665877120246L, (long)l2))).getValue();
                }
                try {
                    try {
                        try {
                            try {
                                if (string != null) break block28;
                                if (object == false) break block29;
                            }
                            catch (class_151 class_1518) {
                                throw (Throwable)LagDetector.d("\u00ff", (Object)class_1518, (long)1725902481397671000L, (long)l2);
                            }
                            object = LagDetector.d("\u00db", (Object)module_AB1B82, (long)1725434112530705800L, (long)l2);
                            if (string != null) break block28;
                        }
                        catch (class_151 class_1519) {
                            throw (Throwable)LagDetector.d("\u00ff", (Object)class_1519, (long)1725902481397671000L, (long)l2);
                        }
                        if (object == false) {
                        }
                        break block29;
                    }
                    catch (class_151 class_15110) {
                        throw (Throwable)LagDetector.d("\u00ff", (Object)class_15110, (long)1725902481397671000L, (long)l2);
                    }
                    long unused2 = 0x2B6D64FDCFC97E88L ^ l2;
                    LagDetector.d("y", (Object)module_AB1B82, (3 & 5) != 0, (Object)"Server has started lagging", (long)1726713879754062472L, (long)l2);
                }
                catch (class_151 class_15111) {
                    throw (Throwable)LagDetector.d("\u00ff", (Object)class_15111, (long)1725902481397671000L, (long)l2);
                }
            }
            LagDetector module_AB1B823 = module_AB1B82;
            LagDetector.d("\u00f3", (Object)module_AB1B823, (boolean)((3 >> 1)) != 0, (long)1725434112530705800L, (long)l2);
            object = (Boolean)((Setting)((Object)LagDetector.d("\u00db", (Object)module_AB1B823, (long)1725760863217022044L, (long)l2))).getValue();
        }
        if (object == false) {
            return;
        }
        IFontRenderer iFontRenderer = RusherHackAPI.fonts().getHudFontRenderer();
        long unused3 = 0x3B8E7CEA05C2A435L ^ l2;
        long unused4 = 0x57F4C735F52A4EEFL ^ l2;
        String string = "Server has been lagging for " + ((NumberFormat)((Object)LagDetector.d("\u00db", (Object)module_AB1B82, (long)1724260400391258242L, (long)l2))).format((double)l / 1000.0) + " seconds";
        double d = (double)Math.min((float)l - ((Float)((Setting)((Object)LagDetector.d("\u00db", (Object)module_AB1B82, (long)1725243444264561600L, (long)l2))).getValue()).floatValue() * 1000.0f, 500.0f) / 500.0 * 10.0;
        Object object2 = iFontRenderer;
        object2.begin(eventRender2D.getGraphics());
        object2.drawString(string, (double)((float)((double)((float)eventRender2D.getGraphics().method_51421() / 2.0f) - iFontRenderer.getStringWidth(string) / 2.0)), d, (int)((String)((ColorSetting)((Object)LagDetector.d("\u00db", (Object)module_AB1B82, (long)1725000060933944997L, (long)l2))).getValueRGB()));
        iFontRenderer.end();
    }

    private void field53(boolean bl, String object) {
        block7: {
            long l;
            block8: {
                Object object2;
                NotificationType notificationType;
                Object object3;
                block9: {
                    l = a ^ 0x37F025282BCEL;
                    String string = field243.i();
                    LagDetector module_AB1B82 = object4;
                    Object object4 = object;
                    object = module_AB1B82;
                    try {
                        try {
                            try {
                                if (string != null) break block7;
                                if (!((Boolean)((Setting)((Object)LagDetector.d("\u00db", (Object)object, (long)2297468831694424599L, (long)l))).getValue()).booleanValue()) break block8;
                            }
                            catch (class_151 class_1512) {
                                throw (Throwable)LagDetector.d("\u00ff", (Object)class_1512, (long)2304153770204752978L, (long)l);
                            }
                            object3 = object;
                            if (bl) {
                            }
                            break block9;
                        }
                        catch (class_151 class_1513) {
                            throw (Throwable)LagDetector.d("\u00ff", (Object)class_1513, (long)2304153770204752978L, (long)l);
                        }
                        notificationType = NotificationType.WARNING;
                        object2 = object4;
                    }
                    catch (class_151 class_1514) {
                        throw (Throwable)LagDetector.d("\u00ff", (Object)class_1514, (long)2304153770204752978L, (long)l);
                    }
                }
                notificationType = NotificationType.INFO;
                object2 = object4;
                ((Module)object3).sendNotification(notificationType, (String)object2, (int)((NotificationType)((Object)((String)LagDetector.d("\u00db", (Object)object, (long)2305713168841182460L, (long)l).hashCode()))));
                return;
            }
            LagDetector.d("\u00db", (Object)LagDetector.d("\u00db", (Object)Globals.mc, (long)2304901501440172769L, (long)l), (long)2298831621030689097L, (long)l).moveCursorTo(object4);
        }
    }

    public LagDetector() {
        super("LagDetector", "Prints a message in chat/on screen when the server is lagging", ModuleCategory.CHAT);
        long l = a ^ 0x355B723B785CL;
        long unused0 = 0x2A6D4BB939673C3FL ^ l;
        long unused1 = 0x36A1CD4D88B7928DL ^ l;
        LagDetector module_AB1B82 = this;
        long unused2 = 0x2EE57F07F40E554FL ^ l;
        this.string86 = new NumberSetting<Float>("Delay", Float.valueOf(1.5f), Float.valueOf(0.0f), Float.valueOf(5.0f));
        LagDetector module_AB1B822 = this;
        long unused3 = 0x3AF653E33379CB6L ^ l;
        long unused4 = 0x71BB7E44323A656FL ^ l;
        module_AB1B82.field337 = new BooleanSetting("Vbjcau", "Draws text on your screen when the server is lagging", (3 & 5) != 0);
        LagDetector module_AB1B823 = this;
        long unused5 = 0x1D9BE7AB165BFC58L ^ l;
        this.invoke131 = new ColorSetting("Dkkku", Color.WHITE);
        LagDetector module_AB1B824 = this;
        long unused6 = 0x6E72AFD9C2DC799AL ^ l;
        this.invoke42 = new BooleanSetting("Notification", 5 >> 3);
        LagDetector module_AB1B825 = this;
        long unused7 = 0x1685FF2F4C7A1A20L ^ l;
        this.decode2 = new BooleanSetting("Gkmbjswn`b", 5 >> 2);
        LagDetector module_AB1B826 = this;
        long unused8 = 0x6C89C74D90D75580L ^ l;
        this.field52 = new DecimalFormat("#.#");
        this.decode9 = (2 & 5) != 0;
        Setting[] settingArray = new Setting[2 ^ 3];
        settingArray[5 >> 3] = this.invoke131;
        this.field337.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[4];
        settingArray2[5 >> 3] = this.string86;
        settingArray2[4 ^ 5] = this.field337;
        settingArray2[2] = this.invoke42;
        settingArray2[3] = this.decode2;
        this.registerSettings(settingArray2);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 a(class_151 class_1512) {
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

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x237E;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/LagDetector", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes("ISO-8859-1");
            LagDetector.c[n2] = LagDetector.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = LagDetector.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/LagDetector" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (g[n3] != null) {
            return n3;
        }
        Object object = f[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 13;
            case 1 -> 33;
            case 2 -> 44;
            case 3 -> 53;
            case 4 -> 21;
            case 5 -> 18;
            case 6 -> 63;
            case 7 -> 25;
            case 8 -> 36;
            case 9 -> 62;
            case 10 -> 37;
            case 11 -> 5;
            case 12 -> 1;
            case 13 -> 7;
            case 14 -> 32;
            case 15 -> 41;
            case 16 -> 58;
            case 17 -> 16;
            case 18 -> 3;
            case 19 -> 28;
            case 20 -> 22;
            case 21 -> 10;
            case 22 -> 17;
            case 23 -> 46;
            case 24 -> 39;
            case 25 -> 40;
            case 26 -> 31;
            case 27 -> 9;
            case 28 -> 12;
            case 29 -> 29;
            case 30 -> 61;
            case 31 -> 45;
            case 32 -> 0;
            case 33 -> 23;
            case 34 -> 56;
            case 35 -> 47;
            case 36 -> 60;
            case 37 -> 27;
            case 38 -> 19;
            case 39 -> 49;
            case 40 -> 14;
            case 41 -> 11;
            case 42 -> 20;
            case 43 -> 48;
            case 44 -> 34;
            case 45 -> 54;
            case 46 -> 42;
            case 47 -> 43;
            case 48 -> 24;
            case 49 -> 15;
            case 50 -> 57;
            case 51 -> 30;
            case 52 -> 35;
            case 53 -> 51;
            case 54 -> 26;
            case 55 -> 2;
            case 56 -> 55;
            case 57 -> 4;
            case 58 -> 38;
            case 59 -> 8;
            case 60 -> 59;
            case 61 -> 50;
            case 62 -> 6;
            default -> 52;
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
        LagDetector.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "\u00117\u0016\u0018\u007f\u0013\r-\u0014De\u0007\u001d._Ua\u000f\u001b+\u0005\u0018d\u000b\u000e)_\u00dd";
        objectArray[1] = "\u0016\u000b(d\u0013'\n\u0011*8\t3\u001a\u0012a)\u000e \u001cW</\u0015&\u0010\u0017(d#=\u0016\u0015*+\u000f\u0001\u001c\r;#\u000f5";
        objectArray[2] = "hx\u0002M04tb\u0000\u0011* daK\u0000.(bd\u0011M#1n$\u0016\u001a15bgK%-/sy";
        objectArray[3] = "hP IpitJ\"\u0015j}dIi\u0004nubL3Icln\f5\u0002lxbPi\u0001mrs\f\u000e!mrsp\"\tfyuG5";
        objectArray[4] = "\u000b|\u0019}Qh\u0017f\u001b!K|\u0007eP0Lo\u0001 \r6Wi\r`\u0019}px\u0010z\u0017=D";
        objectArray[5] = "~DH\u00078$uKYHY*~@]\u0012";
        objectArray[6] = Boolean.TYPE;
        LagDetector.g[6] = "java/lang/Boolean";
        objectArray[7] = "\u0015=\bf`\u001d\u001e2\u0019)\u001d\u0005\r5\u0010`";
        objectArray[8] = Void.TYPE;
        LagDetector.g[8] = "java/lang/Void";
        objectArray[9] = Double.TYPE;
        LagDetector.g[9] = "java/lang/Double";
        objectArray[10] = "\u001b$qq\u0017M\u0007>s-\rY\u0017=8<\tQ\u00118bq\u0004H\u001dxe:\u0011L\u001d8qq&W\u00189d\f\u0000L\u0000?x8";
        objectArray[11] = Integer.TYPE;
        LagDetector.g[11] = "java/lang/Integer";
        objectArray[12] = "\u001e5N6)F\u0002/Lj3R\u0012,\u0007{7Z\u0014)]62^\u0001+\u0007\u0227";
        objectArray[13] = Long.TYPE;
        LagDetector.g[13] = "java/lang/Long";
        objectArray[14] = "sQ\u0017u\u0013:x^\u0006:p7mX";
        objectArray[15] = Float.TYPE;
        LagDetector.g[15] = "java/lang/Float";
        objectArray[16] = "\u0003\u0012&l4\u000f\b\u001d7#X\f\u0006\u001f5lt";
        objectArray[17] = "N\u001av\u000e2DN\u001aaR>KTQaL>^S 1\u0013m";
        objectArray[18] = "bK<\r#H~Q>Q9\\nRu@>Oh\u0017(F%IdW<\r\u001fH`[>Q\u0002XyM2M6";
        objectArray[19] = "hBNyL\u0006tXL%V\u0012d[\u00074R\u001ab^]y_\u0003n\u001e\\#W\u001ft\u001eF5T\u0016dDZym\u0010u_E;\\\u0012u";
        objectArray[20] = "S\u000e@^\u000fHX\u0001Q\u0011r]J\u001bSR";
        objectArray[21] = "\u001cg%\u0007r\u001d\u001cg2[~\u0012\u0006,2E~\u0007\u0001]`\u001c.";
        objectArray[22] = "\u001db\u0011x\u0013\"\u0001x\u0013$\t6\u0011{X5\r>\u0017~\u0002x\b:\u0002|X\u027f";
        objectArray[23] = "\u0014gR\u000f\u0017\u0014\u001b~P@}\u0005\u001doI\u000fU&\u0011tI\u000fM";
        objectArray[24] = "Xi\u0015b\u001bTSf\u0004-sT]i\u0017";
        objectArray[25] = "%z1(\u0003\u00199`3t\u0019\r)cxe\u001d\u0005/f\"(\u0010\u001c#&3p\u0014\u0002>{xt\u0014\u0002.m$(4\u001a/f\"T\u0014\u0002.m$45";
        objectArray[26] = "&p\u0002\u0016/\u0018:j\u0000J5\f*iK[1\u0004,l\u0011\u0016<\u001d ,7M.\u0005,p-Y>\u0006\bR,";
        objectArray[27] = "8\u0002d\u0007a($\u0018f[{<4\u001b-J\u007f42\u001ew\u0007r->^qL}92\u0002-ma< =lMv";
        objectArray[28] = ">(|9Tr>(keX}$ck{Xh#\u0012;&\t";
        objectArray[29] = "s\nE\u0001\u000fSs\nR]\u0003\\iARC\u0003In0\u0006\u001bT";
        objectArray[30] = "zoZwZqzoM+V~`$M5VkgU\u0018j\u0003";
        objectArray[31] = "scYLWdoy[\u0010Mp\u007fz\u0010\u0001Ixy\u007fJLDau?X\u0007Deic[LH~xdR\u0007\u000b\\suK\u000e@";
        objectArray[32] = "\u000eCH$Y\u001a\u0012YJxC\u000e\u0002Z\u0001iD\u001d\u0004\u001fAe_\u0006\u0007XLk_\u0006\u000e_\u0001DD\u001b\bWFiJ\u001b\b^A^R\u001f\u0004";
        objectArray[33] = ".o5?Ve2u7cLq\"v|rHy$s&?E`(3\u0015}Kr q!";
        objectArray[34] = "{Wy[F?gM{\u0007\\+wN0\u0016X#qKj[U:}\u000bx\u0010U>aW{[Y%pPr\u0010\u001a\u0007{Ak\u0019Q\tuQ{\u0012[8m";
        objectArray[35] = "U`$a4C|Y8{6\u001ffM(x}\u000ea^.= \bzX\"}4C]I?g:\u0003i\u0017";
        objectArray[36] = "#.%y\u0004K>;}[EF&=";
        objectArray[37] = "X\u00132M\u007f5q*.W}ik>>T6xl-8\u0011k~w+4Q\u007f5P:)Kqudd";
        objectArray[38] = "q=\u001ec\u0018+w-\u0006\u001b\u0261Q.)\u001axG +-Le";
        objectArray[39] = "*%q`\u0016^m%w{.L}%A}D~|5faHJjIbz\\O!.&`KK\u0011w z\u0013T!\"#k\u0011%";
        objectArray[40] = ":O\u0006-,6{\u0006\u0002)UinC}29HdYA\u00158`oRG\"/\u00069\u0003[22|8[\u0001%U";
        objectArray[41] = "Ns\tdfU\ts\u000f\u007f^A\u0018c<m:S\u0018\u001fYz>L\u001e`\u0019aaMu";
        objectArray[42] = "\u0013`\u0017Ta\u0018\b2EAP\u0013\u0010oNB\u0007DN8\u0016.3\u0013N:\u001a_:L\r>";
        objectArray[43] = "TrAVQ$RbY.\u00ce^\u000evQ\\\b8\f}A\u00134cXqHGQ<QeK.\ndH1Z\u001e_gY3+";
        objectArray[44] = "\u001c\u0004Ty\u00115\u001d\\\u000env KDix\f.@Wme\u001a3F8\u000fn\u000b,O]Pg\u001f/&\u0006W~\r\"XYK\u007f\nO";
        objectArray[45] = "T@7\u0000H9\u0015@,\u001c-&\u0006\u0002\u0017\u0017I4\u0006$\u00064-v\u0019\u000f,E@5\u0010\u0013w~";
        objectArray[46] = "d0\u0015(Tr$/\u00198%e94!-^v\t0\t-YgTy\u001dzHp3w\u0004{E\n";
        objectArray[47] = "G)j,\u001d9Rqw/b9Ot\r\"\u0019.Dcd*\u001c7\u0016\u0012d0\u00106_{l5\td.{v9\b-Gss Z\\";
        objectArray[48] = "\u001d11hii\u001b!)\u0010\u054e\u0013Dq%nic\u0005q>r";
        objectArray[49] = "V\f\\7=/\u0001\f^.\r7[\u000f\\8d;b\u0001\\(`]\u0000\u0012B'1;\u0002\u0019Rh\r";
        objectArray[50] = "\u0016a~KQ?V~r[ \u042c&)vWL6^ii[\\";
        objectArray[51] = "\u0017\n#L\u0012$\u0016Ry[u4@Y$Wu5\u0016I<\u000b\u00107]P+1KdW\u000b4\u0001\u001egF\tE";
        objectArray[52] = "\u0019\u0018^\u001e\u0006]\u001f\bFf\u03a5'\u0014\u001dR\u0018\u0012C\u0012\u0007_\u001b";
        objectArray[53] = "O]7-:B[\u00168pKBFHg07UQ|k77YMH}K3BYM6,wXNI\u0006uqB\u0016V6 rS\u0014'";
        objectArray[54] = "YF?Q? _V')\u040eZ\u0003B/[f<\u0001I?\u0014";
        objectArray[55] = "wg#S\"\u0018l5qF\u0013\u0018xy~N\u007f*,8\"\u0013\u0013Ao\u007fl\u0015uCdo#)";
        objectArray[56] = "0t\u000fqh.1,Uf\u000f8p!\u0016Ws.k.\u0006\f2>w+\u0000im7c(i2j.q%\u0017mv/vHWiu/g6\but(\nw\u001b}jog4\u0012a1T4-\u0013wb*k1\u0012p\u000f";
        objectArray[57] = "xSdp)K-Th&Ro[w\u001e\u001e7D W\"{bC,\u0001";
        objectArray[58] = "\u0018\u001arLBy\u0004\u00189N-?tHi_Nz\u0011\u0017`KM\u0013I\u001f~ADv\u0016\u0016jB-";
        objectArray[59] = "i$;\u0014ZOvy'\u0017bmNS\u0000+\u0005\u0018i%dB\u001aEu&";
        objectArray[60] = ">m_A\u001878:\r\u001egu7c\u001f\u0013 e^n\u0019\f\rz7f\u001c\u0015_\u000b>m_A\u001878:\r\u001eg";
        objectArray[61] = "v:#6Esp*;N\u0358\t).'-\u001ax,*q0";
        objectArray[62] = "P\u0019b%o RVx'\u0003/A\u001da*e8`\u0006~*F%X\u0003z<\u0003uDYv=d{]X{G";
        objectArray[63] = "\u001dd;\u0007,\f\u001bt#\u007f v\u0015%2\r5G\u0015`3BI\u0018Dy#\u0003x\u0018\u0001xl\u007f";
        objectArray[64] = "*};\u0005\u0014Qvtf\t}a\rN_:}Y?7q\u001e\u0012\u00056j}";
        objectArray[65] = ",8JzU{{8Hcew/8Su\"gF`Tb\u00175 b_rX\t,8JzU{{8Hce";
        objectArray[66] = "\u0005\u0014\u001f~z\u0004UMXy\u0018\u0007k@Hn{\u000f\u000e\u001fAzxf";
        objectArray[67] = "_Iq*u2G\u000b63\u0014(V\u000bi2x\u001a\u0007J6o%M\u0006\u001dt6}(Y\u0014`5\u0014s\u0001\r4$$&\u0002\u001c6U";
        objectArray[68] = "\u0010B=\u0007xK\u0019\u001d~\u0003HT\u0012AfS\u001f\u0001B\u0010>?,\u0004\u000bSc@4FLJ";
        objectArray[69] = "\u000e:\u0019/\u00056\u001aq\u0016rt7\u0007&D\u000f\u00130\u000b.I\"\u001d0\u000b'NI\u0011&W.S,D![x(t\u001e1\t)M+\u0017%\n@\u0017;\u0005)Q-T2\u0019rj~\u00123I=Z+\u0011\"KL";
        objectArray[70] = "]\u000e}Ez\u0015[\u001ee=\u00e6oTIwBb\u0003JN'E";
        objectArray[71] = "\u0017B>a\u0010\u0014BE27k.;rEN->rMi2\u0005\n\u0017\u0018n>S";
        objectArray[72] = "~\u0001T2(DxV\u0006mW\u0016z\f\u0000q\t\u0011z\u0016\u0004\r>\u0003l\u0001\u0018d6\u0006uSi";
        objectArray[73] = "\u001eD$Om\u0004\u0019\u0010+OV\b\u0013t8Sk\u0017I\u0011#\u00019\u0002";
        objectArray[74] = "\u000e\u001eM\u001bK&\u000fF\u0017\f,1RN+X\u0016&\tS\u001b\r\u00157\u000b\"";
        objectArray[75] = ":z~l#\r\"|g8\u001e\u001c7lW'w\u000b:qs&\u001e\u0018aoag{\u001a*vv]";
        objectArray[76] = "\u0016t46>\u0002\bsd1C\u0000\u001e71 ?nG(.2.\u0010\u00184/5CS\u001307 &\f\u001a$4I";
        objectArray[77] = "f7n\u000e5Zd|w\u0019\u000fZ`pq\u0010ch05-M6?2~`\u00124Rqw|I\u000f";
        objectArray[78] = "\u000b!3-\n\u0004\u0014q27xS\r'~<x\u0004\u001az`>HES~dG";
        objectArray[79] = "9\u0016\f\u0007dbj\u0017\u0019\u0007\u0015-[\u0015\u0002\u0010vh>J\u000b\u0004u\u0001fB\u0015\u000e|d9K\u0001\r\u0015";
        Object[] objectArray2 = objectArray;
        objectArray[80] = "\u001bh\u0002\u001dkN\u001dx\u001ae\u01484D|\u0006\u00064EAxP\u001b";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = LagDetector.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                LagDetector.f[n] = clazz = Class.forName(g[n]);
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
        Field field = LagDetector.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = LagDetector.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = LagDetector.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = LagDetector.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = LagDetector.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = LagDetector.o(clazz3, string2, clazz2)) != null) {
                    LagDetector.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = LagDetector.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        LagDetector.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = LagDetector.D(393508607467376L, 0L);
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
        Method method = LagDetector.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = LagDetector.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = LagDetector.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = g[n];
                int n3 = string2.indexOf(8);
                clazz3 = LagDetector.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = LagDetector.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = LagDetector.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        LagDetector.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = LagDetector.D(393508607467376L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = LagDetector.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        LagDetector.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = LagDetector.D(393508607467376L, 0L);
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
            if (c == '\u00db' || c == '\u00f3' || c == 'b' || c == '\u00f4') {
                field = LagDetector.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00db' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f3' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'b' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = LagDetector.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ff' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = LagDetector.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/LagDetector" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(LagDetector.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(LagDetector.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

