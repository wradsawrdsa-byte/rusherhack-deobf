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
import net.minecraft.class_151;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$263;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.events.game.EventCancellableImpl17;
import org.rusherhack.client.field479;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class Zoom
extends ToggleableModule {
    private final EnumSetting<Rusherhack$263> method12;
    private final BooleanSetting field403;
    private final BooleanSetting field329;
    private final BooleanSetting field532;
    private final Animation field126;
    public static Zoom string73;
    private final BooleanSetting field145;
    private final NumberSetting<Float> D;
    private float method44;
    private boolean field424;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long f;
    private static final long g;
    private static final Object[] i;
    private static final String[] j;

    public float field514() {
        int n;
        float f;
        block15: {
            Zoom module_9B45A9;
            block16: {
                long l = a ^ 0x7E6B4A0BC4D2L;
                module_9B45A9 = this;
                f = ((Float)module_9B45A9.D.getValue()).floatValue();
                String string = Search.field608();
                try {
                    try {
                        try {
                            try {
                                try {
                                    n = (((Boolean)module_9B45A9.field532.getValue()).booleanValue()) ? 1 : 0;
                                    if (string == null) break block15;
                                    if (n != 0) {
                                    }
                                    break block16;
                                }
                                catch (class_151 class_1512) {
                                    throw Zoom.a(class_1512);
                                }
                                n = (module_9B45A9.isToggled()) ? 1 : 0;
                                if (string == null) break block15;
                            }
                            catch (class_151 class_1513) {
                                throw Zoom.a(class_1513);
                            }
                            if (n == 0) break block16;
                        }
                        catch (class_151 class_1514) {
                            throw Zoom.a(class_1514);
                        }
                        float f2 = f - 1.0f;
                        n = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
                        if (string == null) break block15;
                    }
                    catch (class_151 class_1515) {
                        throw Zoom.a(class_1515);
                    }
                    if (n > 0) {
                    }
                    break block16;
                }
                catch (class_151 class_1516) {
                    throw Zoom.a(class_1516);
                }
                return Math.max(f *= (float)module_9B45A9.field126.get(), 1.0f);
            }
            n = (module_9B45A9.isToggled()) ? 1 : 0;
        }
        try {
            if (n != 0) {
                return f;
            }
        }
        catch (class_151 class_1517) {
            throw Zoom.a(class_1517);
        }
        return 1.0f;
    }

    @Override
    public void onEnable() {
        long l = a ^ 0x34029C22AC31L;
        Zoom module_9B45A9 = this;
        module_9B45A9.field126.restart().play();
        module_9B45A9.method44 = ((Float)module_9B45A9.D.getValue()).floatValue();
        this.field424 = Globals.mc.field_1690.field_1914;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field82(EventCancellableImpl17 object) {
        block5: {
            Object object2;
            block4: {
                long l = a ^ 0x2E1EB3129D5L;
                String string = Search.field608();
                Zoom module_9B45A9 = object3;
                Object object3 = object;
                object = module_9B45A9;
                try {
                    try {
                        object2 = object;
                        if (string == null) break block4;
                        if (!((Boolean)((Zoom)object2).field145.getValue()).booleanValue()) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Zoom.a(class_1512);
                    }
                    object2 = object;
                }
                catch (class_151 class_1513) {
                    throw Zoom.a(class_1513);
                }
            }
            ((Zoom)object2).D.setValue(MathUtils.clamp((double)((Float)((Zoom)object2).D.getValue()).floatValue() + ((EventCancellableImpl17)object3).string124() / 2.0, (double)((Zoom)object).D.getMinimum().floatValue(), (double)((Zoom)object).D.getMaximum().floatValue()));
            ((EventCancellable)object3).setCancelled((2 ^ 3) != 0);
        }
    }

    @Subscribe
    private void field140(EventUpdate object) {
        boolean bl;
        block13: {
            block14: {
                long l = a ^ 0x3A8A1FE76CD3L;
                Zoom module_9B45A9 = object2;
                Object object2 = object;
                object = module_9B45A9;
                object2 = (IKey)((BindManagerBase)((Object)Zoom.d("\u00ff", (Object)field479.field381, (long)258676020901762503L, (long)l))).getBindRegistry().get(object);
                String string = Search.field608();
                try {
                    try {
                        try {
                            try {
                                bl = ((Rusherhack$263)((Object)((Zoom)object).method12.getValue())).equals((Object)Rusherhack$263.HOLD);
                                if (string == null) break block13;
                                if (bl) {
                                }
                                break block14;
                            }
                            catch (class_151 class_1512) {
                                throw Zoom.a(class_1512);
                            }
                            bl = object2.isKeyDown();
                            if (string == null) break block13;
                        }
                        catch (class_151 class_1513) {
                            throw Zoom.a(class_1513);
                        }
                        if (!bl) {
                        }
                        break block14;
                    }
                    catch (class_151 class_1514) {
                        throw Zoom.a(class_1514);
                    }
                    ((ToggleableModule)object).toggle();
                    return;
                }
                catch (class_151 class_1515) {
                    throw Zoom.a(class_1515);
                }
            }
            bl = (Boolean)((Zoom)object).field329.getValue();
        }
        try {
            if (bl) {
                Globals.mc.field_1690.field_1914 = (4 ^ 5) != 0;
            }
        }
        catch (class_151 class_1516) {
            throw Zoom.a(class_1516);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void onDisable() {
        boolean bl;
        block6: {
            block7: {
                long l = a ^ 0x1BAE6201A910L;
                String string = Search.field608();
                try {
                    try {
                        bl = (Boolean)this.field403.getValue();
                        if (string == null) break block6;
                        if (!bl) break block7;
                    }
                    catch (class_151 class_1512) {
                        throw Zoom.a(class_1512);
                    }
                    Zoom module_9B45A9 = this;
                    module_9B45A9.D.setValue((double)module_9B45A9.method44);
                }
                catch (class_151 class_1513) {
                    throw Zoom.a(class_1513);
                }
            }
            bl = (Boolean)this.field329.getValue();
        }
        try {
            if (!bl) return;
            Globals.mc.field_1690.field_1914 = this.field424;
            return;
        }
        catch (class_151 class_1514) {
            throw Zoom.a(class_1514);
        }
    }

    public Zoom() {
        super("Zoom", "Zooms in", ModuleCategory.RENDER);
        long l = a ^ 0x1FBF6D779AABL;
        long unused1 = 0xC0DAFBEA8831604L ^ l;
        unused1 = 0x3DBCEC786A0AEC4AL ^ l;
        Zoom module_9B45A9 = this;
        long unused2 = 0x1130D42019A12894L ^ l;
        this.method12 = new EnumSetting<Rusherhack$263>("Usage", Rusherhack$263.HOLD);
        Zoom module_9B45A92 = this;
        long unused3 = 0x246B4DE23271753CL ^ l;
        module_9B45A9.D = new NumberSetting<Float>("Zoom", Float.valueOf(2.0f), Float.valueOf(1.0f), Float.valueOf(10.0f)).incremental(0.5);
        Zoom module_9B45A93 = this;
        long unused4 = 0x23D3F40682F03F3EL ^ l;
        this.field532 = new BooleanSetting("Smooth", (2 ^ 3) != 0);
        Zoom module_9B45A94 = this;
        long unused5 = 0x3CF95B7DEB2FADC4L ^ l;
        this.field403 = new BooleanSetting("Reset", 5 >> 3);
        Zoom module_9B45A95 = this;
        long unused6 = 0x58C886B6338E5E20L ^ l;
        this.field145 = new BooleanSetting("Scroll", 3 >> 1);
        Zoom module_9B45A96 = this;
        long unused7 = 0x30E1AFC6AC14C272L ^ l;
        this.field329 = new BooleanSetting("Cinematic", 5 >> 2).onChange(object -> {
            l = a ^ 0x4EF942A7A2D1L;            module_9B45A9 = object2;            Object object2 = object;
            object = module_9B45A9;
            try {
                if (((ToggleableModule)object).isToggled()) {
                    Globals.mc.field_1690.field_1914 = (Boolean)object2;
                }
            }
            catch (class_151 class_1512) {
                throw Zoom.a(class_1512);
            }
        });
        Zoom module_9B45A97 = this;
        boolean bl = (2 & 5) != 0;
        Zoom module_9B45A98 = this;
        module_9B45A98.field126 = new Animation(Easing.LINEAR, g);
        this.method44 = 2.0f;
        this.setNotify(bl);
        module_9B45A97.setDrawn(bl);
        Setting[] settingArray = new Setting[(int)f];
        settingArray[5 >> 3] = this.method12;
        settingArray[3 & 5] = this.D;
        settingArray[2] = this.field532;
        settingArray[3] = this.field403;
        settingArray[4] = this.field145;
        settingArray[5] = this.field329;
        module_9B45A97.registerSettings(settingArray);
        string73 = this;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x98E;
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
                throw new RuntimeException("org/rusherhack/client/impl/Zoom", exception);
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
            Zoom.c[n2] = Zoom.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Zoom.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Zoom" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (j[n3] != null) {
            return n3;
        }
        Object object = i[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 43;
            case 1 -> 12;
            case 2 -> 1;
            case 3 -> 36;
            case 4 -> 10;
            case 5 -> 34;
            case 6 -> 11;
            case 7 -> 2;
            case 8 -> 18;
            case 9 -> 52;
            case 10 -> 46;
            case 11 -> 56;
            case 12 -> 31;
            case 13 -> 48;
            case 14 -> 4;
            case 15 -> 63;
            case 16 -> 37;
            case 17 -> 24;
            case 18 -> 54;
            case 19 -> 6;
            case 20 -> 57;
            case 21 -> 59;
            case 22 -> 58;
            case 23 -> 49;
            case 24 -> 47;
            case 25 -> 14;
            case 26 -> 60;
            case 27 -> 44;
            case 28 -> 15;
            case 29 -> 51;
            case 30 -> 13;
            case 31 -> 26;
            case 32 -> 35;
            case 33 -> 39;
            case 34 -> 38;
            case 35 -> 41;
            case 36 -> 20;
            case 37 -> 45;
            case 38 -> 32;
            case 39 -> 53;
            case 40 -> 62;
            case 41 -> 50;
            case 42 -> 28;
            case 43 -> 55;
            case 44 -> 17;
            case 45 -> 29;
            case 46 -> 21;
            case 47 -> 5;
            case 48 -> 7;
            case 49 -> 25;
            case 50 -> 0;
            case 51 -> 3;
            case 52 -> 40;
            case 53 -> 22;
            case 54 -> 23;
            case 55 -> 61;
            case 56 -> 42;
            case 57 -> 16;
            case 58 -> 9;
            case 59 -> 30;
            case 60 -> 33;
            case 61 -> 19;
            case 62 -> 8;
            default -> 27;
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
        Zoom.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] = "p(\u0006\u0014\u0000Ql2\u0004H\u001aE|1OY\u001dVzt\u0012_\u0006Pv4\u0006\u0014!Ak.\bT\u0015";
        objectArray[1] = "n\u000b\u001cfb\u0007e\u0004\r)\u0003\tn\u000f\ts";
        objectArray[2] = "\u0013}jZ~O\u000fgh\u0006d[\u001fd#\u0017`S\u0019ayZeW\fc#\u0262";
        objectArray[3] = "\u007f\u0005k\u001c:V\u007f\u0005|@6YeN|^6Lb?.\u0007f";
        objectArray[4] = "$\u0013l\u0004\u0019:8\tnX\u0003.(\n%I\u0004=.OjD\u0002\"*\u0015bE\u0005a\n\u000fbG\n;\"\u000ee";
        objectArray[5] = Double.TYPE;
        Zoom.j[5] = "java/lang/Double";
        objectArray[6] = "s(\u001a\u001f\u001d9o2\u0018C\u0007-\u007f1SR\u0003%y4\t\u001f\u0006!l6S\u0341";
        objectArray[7] = "x\u001b{#}Zs\u0014jl\u0000B`\u0013c%";
        objectArray[8] = "\u001ax\u001e\t&d\u0011w\u000fFEi\u0004q";
        objectArray[9] = Float.TYPE;
        Zoom.j[9] = "java/lang/Float";
        objectArray[10] = "ZY$w\u001e\u007fQV58r|_T7w^";
        objectArray[11] = Boolean.TYPE;
        Zoom.j[11] = "java/lang/Boolean";
        objectArray[12] = "h\u0006U\u0017\u0007lt\u001cWK\u001dxd\u001f\u001cZ\u0019pb\u001aF\u0017\u0014inZT\\\u0014mr\u0006W\u0017\u0018vc\u0001^\\[Mh\u0013UU\u0010xe\u0018Wt\u001a}r\u0018W";
        objectArray[13] = "hTUgZ9tNW;@-dM\u001c*G>b\bA,\\8nHUgj#hJW(F\u001fbRF F+";
        objectArray[14] = "o[/]>5dT>\u0012V5j[-";
        objectArray[15] = "8a\r3wA${\u000fomU4xD~jF2=\u0019xq@>}\r3KA:q\u000foVQ#g\u0003sb";
        objectArray[16] = "I\rXI~\u001fB\u0002I\u0006\u001e\u0006N\u000eKZ";
        objectArray[17] = "]\u0015r\u0018\u000eKA\u000fpD\u0014_Q\f;U\u0013LWI`B\u0015RAIXW\bVg\u0013|Z\u000f";
        objectArray[18] = "i\u0011j\u0018\u0003\u007fu\u000bhD\u0019ke\b#U\u001excMh@\u0014drMyO\u0001o(&{S\u001f~E\u0002cU\u0014fj\u0002oZ\u0014";
        objectArray[19] = Void.TYPE;
        Zoom.j[19] = "java/lang/Void";
        objectArray[20] = "6cEu2\u0019*yG)(\r:z\f8,\u0005<\u007fVu)\u0001)}\f>6\t7eQu'\r4t\f\u02ce";
        objectArray[21] = "_\\ER\u0004rCFG\u000e\u001efSE\f\u001f\u001anU@VR\u0017wY\u0000D\u0019\u0017sE\\GR\u001bhT[N\u0019XJ_JW\u0010\u0013DQZG\u001b\u0019uI";
        objectArray[22] = "Y\u0014c~e/E\u000ea\"\u007f;U\r*3{3S\bp~v*_Hb5v.C\u0014a~z5R\u0013h59\u0017Y\u0002q<r";
        objectArray[23] = "cLlg\u0011\u0012\u007fVn;\u000b\u0006oU%*\f\u0015i\u0010j'\n\nmJb&\rII_x \r\u0000";
        objectArray[24] = "\u000b{psC\u0017\u0017ar/Y\u0003\u0007b9>]\u000b\u0001gcsP\u0012\r'q8P\u0016\u0011{rsR\r\tdv3UL\u0005{pss\u000e\u000bj|\u000fT\u0004\u0001{r3R\u0007";
        objectArray[25] = "\u0015\u0001I|iw<8Ufk+&,Ee :!?C }<:9O`iw\u001d(Rzg7)v";
        objectArray[26] = "\u0012\u0001\u001e-az\f\t\u0004b)z\u0016\u0003\u001c% aV#\u0007\"<z\u0015\u0005\u001a";
        objectArray[27] = "\u0007\u001dNhZi\u001b\u0007L4@}\u000b\u0004\u0007%Gn\rAZ#\\h\u0001\u0001Nhmr\u001d\u0002z#\\h\u0001\u0001N";
        objectArray[28] = "'\u001e\"%\fi;\u0004 y\u0016}+\u0007kh\u0012u-\u00021%\u0017q8\u0000k\u0471";
        objectArray[29] = "\u001cuZQ\u00140\u0000oX\r\u000e$\u0010l\u0013\u001c\t7\u0016)H\u000b\u000f)\u0000)i\u0016\u000b \u0001";
        objectArray[30] = "\u0006T\b;!?\u001aN\ng;+\nMAv<8\f\b\r|=.GM\nl}\u0003\"C\u0016";
        objectArray[31] = "lu\u001fj_5po\u001d6E!`lV'B2f)\u001a-C$-E\u0011*I\rbi\u0019#H2Af\u000b!";
        objectArray[32] = "hi\u000bX-\u0010lt\u000bI0\u0010/{D^7\futI\u0003,\u001bkxFY0WN\u007fOH \r3RGG&\u001auPD]";
        objectArray[33] = "\u0001r\u0003PuC\u0001r\u0014\fyL\u001b9\u0014\u0012yY\u001cHDO-";
        objectArray[34] = "\r)v,h\n\r)apd\u0005\u0017band\u0010\u0010\u0013135";
        objectArray[35] = "rC\u0015\f~\u0001nY\u0017Pd\u0015~Z\\A`\u001dx_\u0006\f\u0453";
        objectArray[36] = ";\rQ\"i1'\u0017S~s%7\u0014\u0018ow-1\u0011B\"r)$\u0013\u0018\u010c";
        objectArray[37] = "\u001d?\u001d\u0010\u0013(\u0001%\u001fL\t<\u0011&T]\r4\u0017#\u000e\u0010\u0000-\u001bc=R\u000e?\u0013!\t";
        objectArray[38] = ":\u001f9\u0017\u000ev2\u00142\u001b\u007ff=Y\f\u0014\u0019h5X,u\u0015d?W8\u0013\u00019iEI";
        objectArray[39] = "\u0017\u0000:U\u0001cB\u00011Rpf\bz,\u001d<`\f_A\\M|\u000eE.\u0002K|\r9";
        objectArray[40] = ";I6z\u0012~jK=F\u0013-vi>\"\u0001-\n\u000ely\u0010?i\r6*A@";
        objectArray[41] = "\u0011\u0007=:!4\u001dJ2nS-\u0012J\u00060/7\u0011G@gn-\u0002J/9h-\u00016,.3*\u0000T%(i,\u007f";
        objectArray[42] = "I\u001eNwAQ\u0012\u001cL,*\u0005@\u001dvpL\u0006w\fSpQ\u0016W\u0010<tW\u0006D\u0018Q}I\u001aNa";
        objectArray[43] = "\u0015\u001fSSWw\u001f\u0014FE)tB\u0014TJSr/UXXYpV_SMO\u000e";
        objectArray[44] = "\u0017\u0005\f\u0003uv\u001dQ\u0014E\u001c-\u0018\\\u001b@\u001c}\u0001\u000f\f[%}E\r\u00108';FG\u001d\u0001'\u007fD[~\u0003a|\u000eVG\u0003%~\u00125EE&4\u001f\fE\u0001$(|";
        objectArray[45] = "M\t\u0005A4\u0003@LR\u0005W\u0016JZ\u000e\u0013\u0000A\u001a\u000eV\u007fgEPJ\u0016\u00109CPI";
        objectArray[46] = "wK3{X\u0005b@7icN\u0018\r o\u0019\fh@mvZb$L\"j\r\u0012i\u0001;)c";
        objectArray[47] = "I0d{\u0018SDoq+vAR)j&\r,\u0012o<.\tO\u00115o\u007fv\u001c\u0016/~>\u0019B\u0010/}B";
        objectArray[48] = "Nb%\u0017h|\u001cv`I\u0001\u0449w#$\u001d`yNf/H~";
        objectArray[49] = "\nun^U+\u00041$@*xR-pOCtk#p_G\u0012\u0005wo_V}[qo\\*";
        objectArray[50] = "s+%0\u0004\u001e!?`nm\u028aJm z]\n7?4?\u0003";
        objectArray[51] = "%/mt7&)bb E>&qqb9)1E}e9%-qk\u0019%#q/.\u007f=6.$\u0010u<$7ar|:~1\u001e";
        objectArray[52] = "_\u0003\u0011_\u0012_\r\u0017T\u0001{\u0429fLV\u0014\u0006^\t\u0012P\u0014\u0005";
        objectArray[53] = "\fM\"P74\u0000\u0000-\u0004E-\u000f\u0000\u0013G,)\u0004|o\u0000>+\u001e\u00131\u0006>(b\u0010&]9)\u0000\u0019 \u0007?V";
        objectArray[54] = ".UXWHm(L\u000fGwn(K(R\u0011~(S\u0007V\u001b\u0015u\n\u0018F\u000bz+\f\u0018Ewy<W\u001fD\u0015p:\r\u0019;";
        objectArray[55] = "\f-h\u001f[kAv4B6s[\u00071\u0013P{PL0@YfR)6\u0004Y*=}0CSyB0k\u001f\u000e\u0014";
        objectArray[56] = "b6a\u001bO\u001a:3b@p\u04cb\u0005%j@\t\u001b~$iLN\"";
        objectArray[57] = "9}E\u000bb\f4\"P[\f3\u001c]n2n\u0017< LMcH)p";
        objectArray[58] = ":=K\\Bf26@P3b={eWWd=\u0007\u0000C\tk3>\u0000\u0007\u000bwPkB^Of2bD\u0004I\u0019";
        objectArray[59] = "{\u001eJ\u0015:\bhBI\u0004\u000b5Xco Qo{\u001eJ\u0015:\bhBI\u0004";
        objectArray[60] = "\u0005,4GU\u007f\u0000w0O7l\u0005y6Gp|l#0\u0010VjUf;EH\u0012\u0005,4GU\u007f\u0000w0O7";
        objectArray[61] = ";\u001dv]O%1\u0016cK1$e\u0004|-\u000b,z\u001dsT\u0001'o\u000b\r";
        objectArray[62] = "B\u0018J\"\"E\u0010\f\u000f|KQ{]\u000fh&\u0003\u0003\n\u0001w28AXJ\u007fp@\u0016VUkK";
        objectArray[63] = "j\u0003\u000b|\u0014s`\b\u001ejje=\u000fp7\u00170\"\u0010I7S2>s";
        objectArray[64] = "\u0016,\u0005L6K\u0018hORI\f@w\u0002]\u000e\u001c)#BK4\u000eF}DK7r\u0016,\u0005L6K\u0018hORI";
        objectArray[65] = "jm&\u0016*qbf-\u001a[am+\u0013\u001d+oe*3t1co%'\u0012%>97V";
        objectArray[66] = ",\u007fT\u0018L@>p\u000b_/9\u0002Uziu},\u007fT\u0018L@>p\u000b_";
        objectArray[67] = "x\u0010u3B7'\u0005s=\"\u051cDBr%X=4\u000f?<\u001bS";
        objectArray[68] = "\u00078a~)\u0018U,$ @\u038e>vzw%\bA;!+x";
        objectArray[69] = "\u0001v\u001c`v0XlLzM)Uy%%6v]q\u001c`=#C\t\u001b`w-D0^k\"3<7^!,4\u0005rUt2L";
        objectArray[70] = " #\u007f\u00078nr7:YQ\u017e\u0019fuL!m`l~Y7";
        objectArray[71] = "K46}5\u0017Lwm8\u000f\u001bM`0jXL\u0012<l\u0006iKC37}d\u000e\u0014w";
        objectArray[72] = "\u001b@GM'\u0000\u0013KLAV\u001e\u0017\u0011MB3\u0012\u0017\u0006^KVD\f@ELoDHBY/<E\u0001\u0018FP4N\n\u00147";
        objectArray[73] = "\u0004\u001eb\u0015\u0014sV\n'K}\u0184=Py\u001c\u0018cB\u001d\"@E";
        objectArray[74] = "\\d\f@\u0012_\u0012q\u000b\u0012uH\u000bq\u0000\u0014\u00184\u0000g\u000f\f\nV\taU\nu";
        objectArray[75] = "De`\u0003b&\npgQ\u0005,\u000fCd\\j)\u0019s\u0003\u000386\tcl]>6\n\u001f";
        objectArray[76] = "y1#Vwhp/?\\\u000ejq0O\u00065:p3,\u0005oi!Lv\u00041ic/u^b8\u001c";
        objectArray[77] = "ZZR4??\bN\u0017jV\u048ac\u0014I=3/\u001cY\u0012an";
        objectArray[78] = "\u001224\u0017cC@&qI\n\u0168+/%@eQV!$\u0017i";
        objectArray[79] = "$\u0013]\r3@!HY\u0005QC)EK\u001c\u000fD)_O`oVwCZY*]\"]\"";
        objectArray[80] = "\u0002Lg&w \u001c\u0005{$\u00057\u00115agg)@Wf$<l";
        objectArray[81] = "\u000e\u0001,`\r'V\u0004/;2\u03d7i\r&=\u000e QU#>U";
        objectArray[82] = "Y\u000bm1\u0013=\u000b\u001f(oz\f`\u001e-q\u00181\u001f\u0016&z\u0014";
        objectArray[83] = "\u0014\u0018VUr5F\f\u0013\u000b\u001b\u02f2-VM\\~%R\u001b\u0016\u0000#";
        objectArray[84] = "W8\n(F]@>S3/\u04bd:hGr]L\u0003h\u0003pA/";
        Object[] objectArray2 = objectArray;
        objectArray[85] = "\u007f @Zt6p-@\u000e\u001dy\u001c~_\u0015g;l3\u0012\f$U ?]\u0010s%mrDS\u001d";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Zoom.C(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                Zoom.i[n] = clazz = Class.forName(j[n]);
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
        Field field = Zoom.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Zoom.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Zoom.C(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = Zoom.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Zoom.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Zoom.o(clazz3, string2, clazz2)) != null) {
                    Zoom.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Zoom.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Zoom.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Zoom.D(110602102336889L, 0L);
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
        Method method = Zoom.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Zoom.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Zoom.C(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = j[n];
                int n3 = string2.indexOf(8);
                clazz3 = Zoom.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Zoom.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Zoom.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Zoom.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Zoom.D(110602102336889L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Zoom.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Zoom.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Zoom.D(110602102336889L, 0L);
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
            if (c == 'Z' || c == 'f' || c == '\u00e5' || c == 'b') {
                field = Zoom.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Z' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'f' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Zoom.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ff' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'A' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Zoom.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Zoom" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Zoom.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Zoom.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

