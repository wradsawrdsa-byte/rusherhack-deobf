/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.File;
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
import org.rusherhack.client.api.events.player.EventInteract;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.graphic.TextureGraphic;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.NullSettingImpl;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Hitmarkers
extends ToggleableModule {
    private final NumberSetting<Float> string32;
    private final NumberSetting<Float> field469;
    private final NumberSetting<Integer> field497;
    private int field599;
    private final NullSettingImpl field189;
    private final BooleanSetting invoke131;
    private static final File method54;
    private TextureGraphic invoke9;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    public Hitmarkers() {
        super("Hitmarkers", "Hitmarkers from Call of Duty", (ModuleCategory)((Object)Hitmarkers.e("i", (long)-6901186168043573797L, (long)l)));
        long l = a ^ 0x61DB823B6358L;
        Hitmarkers module_7B21D8 = this;
        Hitmarkers.c("u", (int)23565, (long)(0x4204483456286F00L ^ l));
        Hitmarkers.c("u", (int)20551, (long)(0x4503E441DD1634BL ^ l));
        Hitmarkers module_7B21D82 = this;
        this.field497 = new NumberSetting<CallSite>((String)((Object)Hitmarkers.e("\u00cd", (Object)Hitmarkers.c("u", (int)19075, (long)(0x9D1E27BA4DF798DL ^ l)), (long)-6907053375139064213L, (long)l)), Hitmarkers.e("\u00cd", (int)15, (long)-6899825753430163899L, (long)l), Hitmarkers.e("\u00cd", (int)(3 >> 1), (long)-6899825753430163899L, (long)l), Hitmarkers.e("\u00cd", (int)20, (long)-6899825753430163899L, (long)l));
        Hitmarkers module_7B21D83 = this;
        module_7B21D82.field469 = new NumberSetting<CallSite>((String)((Object)Hitmarkers.e("\u00cd", (Object)Hitmarkers.c("u", (int)21593, (long)(0x14D7FDAC2E076756L ^ l)), (long)-6901713659308920068L, (long)l)), Hitmarkers.e("\u00cd", (float)1.0f, (long)-6901049563917871130L, (long)l), Hitmarkers.e("\u00cd", (float)0.5f, (long)-6901049563917871130L, (long)l), Hitmarkers.e("\u00cd", (float)5.0f, (long)-6901049563917871130L, (long)l));
        Hitmarkers module_7B21D84 = this;
        this.invoke131 = new BooleanSetting((String)((Object)Hitmarkers.e("\u00cd", (Object)Hitmarkers.c("u", (int)24458, (long)(0xE24F29B3FF6C8AL ^ l)), (long)-6907053375139064213L, (long)l)), (Boolean)((Object)Hitmarkers.e("\u00cd", (4 ^ 5) != 0, (long)-6900739216023907128L, (long)l)));
        Hitmarkers module_7B21D85 = this;
        this.string32 = new NumberSetting<CallSite>((String)((Object)Hitmarkers.e("\u00cd", (Object)Hitmarkers.c("u", (int)4919, (long)(0x41C3299E4C99A03CL ^ l)), (long)-6901713659308920068L, (long)l)), Hitmarkers.e("\u00cd", (float)1.0f, (long)-6901049563917871130L, (long)l), Hitmarkers.e("\u00cd", (float)0.0f, (long)-6901049563917871130L, (long)l), Hitmarkers.e("\u00cd", (float)1.0f, (long)-6901049563917871130L, (long)l));
        Hitmarkers module_7B21D86 = this;
        module_7B21D8.field189 = Hitmarkers.e("w", (Object)new NullSettingImpl(), (boolean)(3 >> 2), (3 & 5) != 0, (long)-6900836488063728016L, (long)l);
        Hitmarkers.e("\u00ee", (Object)module_7B21D8, null, (long)-6899584855635756975L, (long)l);
        Setting[] settingArray = new Setting[4 ^ 5];
        settingArray[3 >> 2] = Hitmarkers.e("\u00dc", (Object)this, (long)-6900088344394397303L, (long)l);
        Hitmarkers.e("w", (Object)Hitmarkers.e("\u00dc", (Object)module_7B21D8, (long)-6901422259902832373L, (long)l), (Object)settingArray, (long)-6899964436325850555L, (long)l);
        Setting[] settingArray2 = new Setting[3];
        settingArray2[3 ^ 3] = Hitmarkers.e("\u00dc", (Object)this, (long)-6906516973544293656L, (long)l);
        settingArray2[2 ^ 3] = Hitmarkers.e("\u00dc", (Object)this, (long)-6906294066516423121L, (long)l);
        settingArray2[2] = Hitmarkers.e("\u00dc", (Object)this, (long)-6899931982061926809L, (long)l);
        Hitmarkers.e("w", (Object)this, (Object)settingArray2, (long)-6901277692070438895L, (long)l);
        try {
            Hitmarkers.e("\u00ee", (Object)this, (TextureGraphic)new TextureGraphic((String)((Object)Hitmarkers.e("\u00cd", (Object)Hitmarkers.c("u", (int)21244, (long)(0x282E9E1D792361F5L ^ l)), (long)-6907053375139064213L, (long)l)), (int)32, (int)32), (long)-6899584855635756975L, (long)l);
            return;
        }
        catch (Throwable throwable) {
            Hitmarkers.e("w", (Object)Hitmarkers.e("w", (Object)this, (long)-6901496385302509350L, (long)l), (Object)Hitmarkers.e("\u00cd", (Object)Hitmarkers.c("u", (int)6536, (long)(0x775ED1C49F0A2A80L ^ l)), (long)-6901713659308920068L, (long)l), (long)-6900905965200548270L, (long)l);
            return;
        }
    }

    @Override
    public void onEnable() {
        long l = a ^ 0x20C12E8D0017L;
        Hitmarkers.e("\u00ee", (Object)this, (int)(5 >> 3), (long)-4366213661107694259L, (long)l);
    }

    @Subscribe(priority=-420)
    private void string56(EventRender2D object) {
        CallSite callSite;
        long l;
        block8: {
            block9: {
                block7: {
                    Object object2;
                    CallSite callSite2;
                    block6: {
                        l = a ^ 0x151C4122D34CL;
                        callSite2 = Hitmarkers.e("\u00cd", (long)1166592488735461666L, (long)l);
                        Hitmarkers module_7B21D8 = object3;
                        Object object3 = object;
                        object = module_7B21D8;
                        try {
                            try {
                                object2 = object;
                                if (callSite2 == null) break block6;
                                if (Hitmarkers.e("\u00dc", (Object)object2, (long)1165223832252041285L, (long)l) == null) break block7;
                            }
                            catch (class_151 class_1512) {
                                throw Hitmarkers.e("\u00cd", (Object)class_1512, (long)1165038378746721428L, (long)l);
                            }
                            object2 = object;
                        }
                        catch (class_151 class_1513) {
                            throw Hitmarkers.e("\u00cd", (Object)class_1513, (long)1165038378746721428L, (long)l);
                        }
                    }
                    try {
                        callSite = Hitmarkers.e("\u00dc", (Object)object2, (long)1167314196029244950L, (long)l);
                        if (callSite2 == null) break block8;
                        if (callSite > 0) break block9;
                    }
                    catch (class_151 class_1514) {
                        throw Hitmarkers.e("\u00cd", (Object)class_1514, (long)1165038378746721428L, (long)l);
                    }
                }
                return;
            }
            Object object4 = object;
            Hitmarkers.e("\u00ee", (Object)object4, (int)(Hitmarkers.e("\u00dc", (Object)object4, (long)1167314196029244950L, (long)l) - (4 ^ 5)), (long)1167314196029244950L, (long)l);
            Object object5 = object3;
            Hitmarkers.e("w", (Object)Hitmarkers.e("w", (Object)object3, (long)1166891108713054378L, (long)l), (long)1166966496157418318L, (long)l);
            Hitmarkers.e("w", (Object)Hitmarkers.e("\u00cd", (long)1166663863220144664L, (long)l), (Object)Hitmarkers.e("w", (Object)object5, (long)1167141048786819741L, (long)l), (long)1165349402820769413L, (long)l);
            Hitmarkers.e("w", (Object)Hitmarkers.e("w", (Object)object5, (long)1166891108713054378L, (long)l), (float)Hitmarkers.e("w", (Object)((Float)((Object)Hitmarkers.e("w", (Object)Hitmarkers.e("\u00dc", (Object)object, (long)1167451434703076923L, (long)l), (long)1165122282127356352L, (long)l))), (long)1167043842420421960L, (long)l), (float)Hitmarkers.e("w", (Object)((Float)((Object)Hitmarkers.e("w", (Object)Hitmarkers.e("\u00dc", (Object)object, (long)1167451434703076923L, (long)l), (long)1165122282127356352L, (long)l))), (long)1167043842420421960L, (long)l), (long)1166778764795747837L, (long)l);
            callSite = Hitmarkers.e("w", (Object)Hitmarkers.e("w", (Object)object3, (long)1167141048786819741L, (long)l), (long)1167216237713307119L, (long)l);
        }
        double d = (double)(((float)callSite / 2.0f - 8.0f * Hitmarkers.e("w", (Object)((Float)((Object)Hitmarkers.e("w", (Object)Hitmarkers.e("\u00dc", (Object)object, (long)1167451434703076923L, (long)l), (long)1165122282127356352L, (long)l))), (long)1167043842420421960L, (long)l)) * (1.0f / Hitmarkers.e("w", (Object)((Float)((Object)Hitmarkers.e("w", (Object)Hitmarkers.e("\u00dc", (Object)object, (long)1167451434703076923L, (long)l), (long)1165122282127356352L, (long)l))), (long)1167043842420421960L, (long)l))) - 0.5;
        double d2 = (double)(((float)Hitmarkers.e("w", (Object)Hitmarkers.e("w", (Object)object3, (long)1167141048786819741L, (long)l), (long)1166565448438743041L, (long)l) / 2.0f - 8.0f * Hitmarkers.e("w", (Object)((Float)((Object)Hitmarkers.e("w", (Object)Hitmarkers.e("\u00dc", (Object)object, (long)1167451434703076923L, (long)l), (long)1165122282127356352L, (long)l))), (long)1167043842420421960L, (long)l)) * (1.0f / Hitmarkers.e("w", (Object)((Float)((Object)Hitmarkers.e("w", (Object)Hitmarkers.e("\u00dc", (Object)object, (long)1167451434703076923L, (long)l), (long)1165122282127356352L, (long)l))), (long)1167043842420421960L, (long)l))) - 0.5;
        Hitmarkers.e("w", (Object)Hitmarkers.e("\u00cd", (long)1166663863220144664L, (long)l), (Object)Hitmarkers.e("\u00dc", (Object)object, (long)1165223832252041285L, (long)l), (double)d, (double)d2, (double)16.0, (double)16.0, (long)1167076809010824804L, (long)l);
        Hitmarkers.e("w", (Object)Hitmarkers.e("\u00cd", (long)1166663863220144664L, (long)l), (long)1165915772085361064L, (long)l);
        Hitmarkers.e("w", (Object)Hitmarkers.e("w", (Object)object3, (long)1166891108713054378L, (long)l), (long)1164813853318313646L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    @Subscribe
    public void invoke73(EventInteract object) {
        block7: {
            CallSite callSite;
            long l;
            block8: {
                l = a ^ 0x64FD146FC977L;
                CallSite callSite2 = Hitmarkers.e("\u00cd", (long)723918805196753689L, (long)l);
                Hitmarkers module_7B21D8 = object2;
                Object object2 = object;
                object = module_7B21D8;
                try {
                    try {
                        try {
                            if (Hitmarkers.e("w", (Object)object2, (long)723811654316677079L, (long)l) != Hitmarkers.e("i", (long)726763178426701803L, (long)l)) break block7;
                            callSite = Hitmarkers.e("w", (Object)Hitmarkers.e("\u00dc", (Object)object, (long)725503186529627208L, (long)l), (Object)Hitmarkers.e("w", (Object)object2, (long)725798219995322002L, (long)l), (long)727259916326530328L, (long)l);
                            if (callSite2 == null) break block8;
                        }
                        catch (class_151 class_1512) {
                            throw Hitmarkers.e("\u00cd", (Object)class_1512, (long)725217918746898095L, (long)l);
                        }
                        if (callSite == false) break block7;
                    }
                    catch (class_151 class_1513) {
                        throw Hitmarkers.e("\u00cd", (Object)class_1513, (long)725217918746898095L, (long)l);
                    }
                    callSite = Hitmarkers.e("w", (Object)((Boolean)((Object)Hitmarkers.e("w", (Object)Hitmarkers.e("\u00dc", (Object)object, (long)726834513301211940L, (long)l), (long)725125082621078523L, (long)l))), (long)727028392226303640L, (long)l);
                }
                catch (class_151 class_1514) {
                    throw Hitmarkers.e("\u00cd", (Object)class_1514, (long)725217918746898095L, (long)l);
                }
            }
            if (callSite != false) {
                // empty if block
            }
            Object object3 = object;
            Hitmarkers.e("\u00ee", (Object)object3, (int)Hitmarkers.e("w", (Object)((Integer)((Object)Hitmarkers.e("w", (Object)Hitmarkers.e("\u00dc", (Object)object3, (long)722856607523475655L, (long)l), (long)725125082621078523L, (long)l))), (long)726871255927720672L, (long)l), (long)722920042510228525L, (long)l);
        }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x133C;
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
                throw new RuntimeException("org/rusherhack/client/impl/Hitmarkers", exception);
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
            Hitmarkers.c[n2] = Hitmarkers.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Hitmarkers.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Hitmarkers" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x9F8;
        if (g[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = f[n2];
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
                throw new RuntimeException("org/rusherhack/client/impl/Hitmarkers", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Hitmarkers.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Hitmarkers.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Hitmarkers" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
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
            case 0 -> 23;
            case 1 -> 6;
            case 2 -> 9;
            case 3 -> 39;
            case 4 -> 48;
            case 5 -> 21;
            case 6 -> 14;
            case 7 -> 53;
            case 8 -> 3;
            case 9 -> 11;
            case 10 -> 8;
            case 11 -> 52;
            case 12 -> 2;
            case 13 -> 56;
            case 14 -> 5;
            case 15 -> 30;
            case 16 -> 33;
            case 17 -> 59;
            case 18 -> 22;
            case 19 -> 27;
            case 20 -> 60;
            case 21 -> 37;
            case 22 -> 57;
            case 23 -> 15;
            case 24 -> 24;
            case 25 -> 45;
            case 26 -> 25;
            case 27 -> 29;
            case 28 -> 31;
            case 29 -> 50;
            case 30 -> 10;
            case 31 -> 36;
            case 32 -> 13;
            case 33 -> 54;
            case 34 -> 62;
            case 35 -> 17;
            case 36 -> 51;
            case 37 -> 35;
            case 38 -> 41;
            case 39 -> 1;
            case 40 -> 4;
            case 41 -> 34;
            case 42 -> 32;
            case 43 -> 38;
            case 44 -> 18;
            case 45 -> 28;
            case 46 -> 46;
            case 47 -> 40;
            case 48 -> 44;
            case 49 -> 58;
            case 50 -> 55;
            case 51 -> 26;
            case 52 -> 0;
            case 53 -> 12;
            case 54 -> 19;
            case 55 -> 7;
            case 56 -> 47;
            case 57 -> 20;
            case 58 -> 49;
            case 59 -> 16;
            case 60 -> 43;
            case 61 -> 61;
            case 62 -> 42;
            default -> 63;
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
        Hitmarkers.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "#R^Jl\u001c?H\\\u0016v\b/K\u0017\u0007r\u0000)NMJw\u0004<L\u0017\u04a5";
        objectArray[1] = Integer.TYPE;
        Hitmarkers.k[1] = "java/lang/Integer";
        objectArray[2] = "p\u0013+2D\u0014l\t)n^\u0000|\nb\u007fZ\bz\u000f82W\u0011vO*yW\u0015j\u0013)2[\u000e{\u0014 y\u0018,p\u00059pS\"~\u0015){Y\u0013f";
        objectArray[3] = "`duGT\u0000kkd\b<\u0000edw";
        objectArray[4] = Float.TYPE;
        Hitmarkers.k[4] = "java/lang/Float";
        objectArray[5] = "\u0010T\u000e`*\u0011\fN\f<0\u0005\u001cMG-7\u0016\u001a\b\u001a+,\u0010\u0016H\u000e`\u0016\u0011\u0012D\f<\u000b\u0001\u000bR\u0000 ?";
        objectArray[6] = "\u001d0;\u000fv#\u0001*9Sl7\u0011)rBh?\u0017,(\u000fm;\u0002.r\u0226";
        objectArray[7] = Boolean.TYPE;
        Hitmarkers.k[7] = "java/lang/Boolean";
        objectArray[8] = "uQ\u0000\u0007-tiK\u0002[7`yHIJ0s\u007f\r\u0014L+usM\u0000\u0007\fdnW\u000eG8";
        objectArray[9] = "@,\u0006S\u001e^i\u0015\u001aI\u001c\u0002s\u0001\nJW\u0013t\u0012\f\u000f\n\u0015o\u0014\u0000O\u001e^H\u0005\u001dU\u0010\u001e|[";
        objectArray[10] = Void.TYPE;
        Hitmarkers.k[10] = "java/lang/Void";
        objectArray[11] = "\u0017$hG}b\u001c+y\b\u001a`\t yC!";
        objectArray[12] = "\u001dx;\np\u000b\u0001b9Vj\u001f\u0011arGm\f\u0017$0Ke\u0019\u001bd;\nK2\u001dm";
        objectArray[13] = "\u0015Du\u0011\u000b\u0018\u001eKd^v\u0000\rLm\u0017";
        objectArray[14] = "\t2Kw_9\u0002=Z83:\f?Xw\u001f";
        objectArray[15] = "a\u001f#6^/}\u0005!jD;m\u0006j{@3k\u000306M*gC6}B>k\u001fj\u007f^;~\u0005-{\u0002\u000ek\u00150m^?I\u001f%hD3m";
        objectArray[16] = "4\\\rU\u0018%(F\u000f\t\u000218ED\u0018\u00069>@\u001eU\u000b 2\u0000\u001f\u000f\u0003<(\u0000\u0005\u0019\u000058Z\u0019U:<:W\u000f\t'5(]\u000b\u001c\u000f";
        objectArray[17] = "jC>&\u0018&vY<z\u00022fZwk\u0006:`_-&\u000b#l\u001f?m\u000b'pC<&\u0007<aD5mD\u001ejU,d\u000f";
        objectArray[18] = "~\u0014ot>1b\u000em($%r\r&9#6tHd5+#x\bot\u0005\b~\u0001o?>";
        objectArray[19] = "H\u0007\u00152\u000f\u000fT\u001d\u0017n\u0015\u001bD\u001e\\\u007f\u0012\bB[\u0001y\t\u000eN\u001b\u00152?\u0015H\u0019\u0017}\u0013)B\u0001\u0006u\u0013\u001d";
        objectArray[20] = "\u007f%}\u000eVkV\u001ca\u0014T7L\bq\u0017\u001f&K\u001bwRB P\u001d{\u0012Vkw\ff\bX+CR";
        objectArray[21] = "29v\u0013(T.#tO2@> ?^6H8%e\u0013;Q4ewX;U(9t\u00139N0&pS>\u000f<9v\u0013\u0013U8&CX<D/.\u007f^?";
        objectArray[22] = "a_\u0014\u0015v{}E\u0016IlomF]XhgkC\u0007\u0015e~g\u0003\u0016Ma`z^]KhowH\u0001\u0015AxkC\u0007rjzk_\u0012Xp*ON\u0007Rk`";
        objectArray[23] = "F\u0018{\u0004\u0011ZZ\u0002yX\u000bNJ\u00012I\u000fFL\u0004h\u0004\u0002_@Dy\\\u0006A]\u00192Z\u000fNP\u000fn\u0004&YL\u0004hc\r[L\u0018}I\u0017";
        objectArray[24] = "\u001bi!(&m\u001bi6t*b\u0001\"6j*w\u0006Sd4r3";
        objectArray[25] = "\u00052\u0007A\\?\u00052\u0010\u001dP0\u001fy\u0010\u0003P%\u0018\bBZ\u0000";
        objectArray[26] = "!S_4U<*\\N{42!WJ!";
        objectArray[27] = "tb\\\\TFhx^\u0000NRx{\u0015\u0011JZ~~O\\O^k|\u0015\u0302";
        objectArray[28] = ")S;w\u001c_5I9+\u0006K%Jr:\u0002C#O(w\u000fZ/\u000f\u000e,\u001dB#S\u00148\rA\u0007q\u0015";
        objectArray[29] = "q;\u0018Jf&r5@M!$~t>J< ";
        objectArray[30] = "\u0014:#\t\t|\u0011u\u0013\u0001Kp";
        objectArray[31] = "\u0014.TNiK\u00160\u001d-bP\t5KS{\u0016\u001d\u000fG\u0001`O";
        objectArray[32] = "E\u001f@7\n\u007fE\u001fWk\u0006p_TWu\u0006eX%\u0007*U";
        objectArray[33] = "m-\u0018\u000f!zq7\u001aS;na4QB?fg1\u000b\u000f2\u007fkq\rD=kg-Qh\u0001jl;\u001aS6}0\u001b";
        objectArray[34] = "%\u0014$Bc\u000b'\nm!h\u00108\u000f;_qV,";
        objectArray[35] = "cd-I{=\u007f~/\u0015a)o}d\u0004e!ix>Ih8e8/\u0011l&xed\u0015l&hs8IL>ix>5l&hs8UM";
        objectArray[36] = "LqD,\fGPkFp\u0016S@h\ra\u0012[FmW,\u001fBJ-Qg\u0010VFq\re\fSSkJaP{dqBr\u0016[@";
        objectArray[37] = Double.TYPE;
        Hitmarkers.k[37] = "java/lang/Double";
        objectArray[38] = "\u0014\u0007  8T\u0014J%\u0011\u01de4J\u0005%s5I\u001e\u0000/(";
        objectArray[39] = "\u001a\\irh0\u0018\bbe\u0002=\u0018KU~x=\u0018KDq~3\tF\tx}k\u001a\tgjo7\f7";
        objectArray[40] = "\fD')-8IP4rU+]R\fj?\u0019\\B+v3-J>:()<P_j|(-1\u0001op-)O\u000f<h0B";
        objectArray[41] = "y\u007f\u0019K\u000bGf-\u001a\u001b6\u000fzd.IJ\r|lkDU\u0005v![[\u0007\u0006&\u001c";
        objectArray[42] = ";`s)@\u0002{%=(#\u0016mz~=d\u0006\u0004ei;I\u0016myc;#Wznz3I\u0017? {P";
        objectArray[43] = "L\u007f+QV+L2.`\u01efK\u0015m,\u001aMsHg;\u001a";
        objectArray[44] = "\u001eM2\u001dsl\u001e\u00007,x\f\u001bNaI\u007f1\u0006X>\u0010\u0011l\u0004\u000e;B,q\u0012Qb,";
        objectArray[45] = "O1~RxW\n%m\t\u0000B\u001f7P\u0005dP\u001fKoUe\u0014\nr2\nlUr";
        objectArray[46] = "ui|Vz-u$yg\u00feMywz\u0007i7oxzW";
        objectArray[47] = "(\u0002K9F\f%\u001bNhyL,6Hg\u00140(\b\u0017lENq\u001a\u0012jy";
        objectArray[48] = ",\n\u0004wpY5Z\nz@B'\u0004\u0017r@Mz\u0000\u0011t8J%\u0007F\u0014\u007f\u0010-\u0013\u001djqC5\u000ev";
        objectArray[49] = "j}n\u0013^limbUb)\u00006xPXkf~n\u000f^\u00051`$Q\fcyv{Wb";
        objectArray[50] = "mk\u0006\r?\u000emfGQX\nk}}S7\nk{9_$\u001c?1\u0002K6Te\u0001";
        objectArray[51] = "M\u0005x\u0011?3\u0010\u000fo\u0011Feq\u0004lR)5\u001f\u0016~\u000e?\u000bM\u0019+\u00154nARq\u0013F";
        objectArray[52] = "\u0010hy\t\u0014\u001bP-7\bw\u0010IjW\u0019\u0013\fB\u0016r\u001a\u001c\u001bQ\u007fn\u0010\u001cq";
        objectArray[53] = "\r5-A,k\rx(p\u050c\u000b\u0004w1\u0001\"6\u0017,<\u001d";
        objectArray[54] = "ky/%DD>!}/4\u0014e/ 0]\u0018\\!  Y~>:|#F\u001b2q&%4";
        objectArray[55] = "Ct<j\u000bzCy}6lkEqb(\u0010|REn/\u0010pNqxS\u0001.T`b2QzUq\u0003lTvPu}b\u0007nM\u001e";
        objectArray[56] = "D\u001b\u001aRc)]K\u0014_S5D\u0016h\u000ek?Z\u0011\u0016\u00008'Gz";
        objectArray[57] = "/a7\u0001\u001d8y\u007fw\u001cf\u0010[Y\u0005/<J/a7\u0001\u001d8y\u007fw\u001c";
        objectArray[58] = "+-\u0005\u0017yz#%\u0013N\u0010\f\u0019\u001d0>SE+-\u0005\u0017yz#%\u0013N";
        objectArray[59] = "&TU\u0018.Hb\u000fE\u0002HUuSA\f\u000fE\u001c\f\u0000\u0003qAp\\\u0001\u00015+&TU\u0018.Hb\u000fE\u0002H";
        objectArray[60] = "MZh\u000e0\t\u0010P\u007f\u000eI\u043dq\bqL7C\u0014\u0004:\u001611MF;\n;TA\ra\fI\r\u001f_y\rqP\u0015Hyt";
        objectArray[61] = "yl\u001db)U2/DtG\\3nEjG\u0000./\u0018~!H8p\u001e\u0010x\t.lInvZ6q\"";
        objectArray[62] = "geqz\u0015Ac:n/z\u0014hzTy\u001c\u0015diGw\u0006\u001b\u0005ee|@D9h|y\u0011{";
        objectArray[63] = "\u0000\u0015*\u00167PUMx\u001cG\u0014\u0000@<\u0003\u0000\u0004i\u00183V9\u0018\f\u0014x\f?j\u0000\u0015*\u00167PUMx\u001cG";
        objectArray[64] = "t\u0003\u001d\u001civvW\u0016\u000b\u0003{v\u00144\u0012\u007fu|\u000e}\u0017ohy\u0001B\u001fg~ h";
        objectArray[65] = "7\u001e\u000e>\u001b\u00040A\ti{\u0019?R\u0005>\u0017+o\u0017Ye@|)D\u000e3\u0005\u00155N\u000eY";
        objectArray[66] = "k\\6iHF3Rb`y\u0536\t\u0006l?C\u0017oNz`Ey";
        objectArray[67] = "72UP},3mJ\u0005\u0012y8-aYtz8+VN(ZU7ZFq&$.\nH|\u0016";
        objectArray[68] = "P\u001adL%jOHg\u001c\u0018!_\u0010rJ\u0018a\b\u001b/Mt1\t\u0019k'#fV@|KsgT\u0004\u0016Ah;W\u0010)]s:\by";
        objectArray[69] = "[<jmh;\u000f&l~Ut6jf;o6P\"pdiX\u0007<::;>O*e<U";
        objectArray[70] = "\u000bp3Y\u000f\u000f\u0002>9\u0007q\u0005\u0001r\u0017T\r\u0010\r~\tA\u0018\u0001\u000f\u000e6^\u0003\u0001Q>)\f\u0000Ql";
        objectArray[71] = "\u0019G|rI|\u0006\u0015\u007f\"t4\u0000_n\\\u001d0\u0007E~\u0019\u0010/\u000fO3)\u000f}\f\u001f\u000e";
        objectArray[72] = "\u0012U4)&\rV\u000e$3@\u0000LQ4,\u001e\u0007LK0P{RJ\u000f7<+SHK]";
        objectArray[73] = "R\u001ce1?fKLk<\u000f{N\u0014h\u001du~L\u001dv9Uz_\u0001~4`sY}oimhF\u001ah>}k4\u0004+7f)U\u0018zb?\u0017MAr;1vQ\u0010'b\u000fn\b\u0018~lnrYM'Rv+Q\u0014)3jz\u0004M\u0017m7pL\u0016icdhQ}";
        objectArray[74] = "aVj\u001f\u001ayh\u0018`AdskTD\u0001\rdfI`\u0000dy6Cl\u001b\u001c~iD;{";
        objectArray[75] = "BZi{W3E\u0005n,7.J\u0016b{[\u001c\u001aS>&\u000eK\\\u0000ivI\"@\ni\u001c";
        objectArray[76] = "%?\u000b;dp%r\u000e\n\u0537\u0010;)\f`xy'#\f";
        objectArray[77] = "sP^_iBs\u001d[n\u048f\"-R[\fd_yWQW";
        Object[] objectArray2 = objectArray;
        objectArray[78] = "\u0006fu\u0016%f\u0006+p'\u041f\u0006XdpE({\faz\u001e";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Hitmarkers.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                Hitmarkers.j[n] = clazz = Class.forName(k[n]);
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
        Field field = Hitmarkers.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Hitmarkers.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Hitmarkers.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = Hitmarkers.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Hitmarkers.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Hitmarkers.o(clazz3, string2, clazz2)) != null) {
                    Hitmarkers.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Hitmarkers.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Hitmarkers.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Hitmarkers.D(1832628031882333L, 0L);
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
        Method method = Hitmarkers.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Hitmarkers.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Hitmarkers.C(l, l2);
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
                clazz3 = Hitmarkers.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Hitmarkers.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Hitmarkers.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Hitmarkers.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Hitmarkers.D(1832628031882333L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Hitmarkers.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Hitmarkers.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Hitmarkers.D(1832628031882333L, 0L);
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
            if (c == '\u00dc' || c == '\u00ee' || c == 'i' || c == '\u00c3') {
                field = Hitmarkers.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dc' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ee' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'i' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Hitmarkers.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'w' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Hitmarkers.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Hitmarkers" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Hitmarkers.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Hitmarkers.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Hitmarkers.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

