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
import java.util.Iterator;
import java.util.Map;
import java.util.function.BiFunction;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_1714;
import net.minecraft.class_1723;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_465;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ItemListSetting;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.impl.RusherhackImpl5;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$160;
import org.rusherhack.client.impl.Rusherhack$251;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.invoke43;
import org.rusherhack.client.field479;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class InventoryCleaner
extends ToggleableModule {
    private final ListSetting<class_1792> field314;
    private final BooleanSetting field249;
    private final BooleanSetting field518;
    private final Timer method51;
    private final BooleanSetting field576;
    private final NullSetting field520;
    private final BooleanSetting invoke105;
    private final NumberSetting<Integer> string47;
    private final ListSetting<class_1792> O;
    private final EnumSetting<Rusherhack$251> string75;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    private boolean field351(class_1799 object) {
        boolean bl;
        block12: {
            block13: {
                int n;
                block10: {
                    block11: {
                        long l = a ^ 0x7F9BAB5AF9E7L;
                        n = AutoEat.string85();
                        InventoryCleaner module_F523E6 = object2;
                        Object object2 = object;
                        object = module_F523E6;
                        try {
                            try {
                                bl = ((Rusherhack$251)((Object)((InventoryCleaner)object).string75.getValue())).equals((Object)Rusherhack$251.BLACKLIST);
                                if (n == 0) break block10;
                                if (bl) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw InventoryCleaner.a(class_1512);
                            }
                            return ((InventoryCleaner)object).field314.contains(((class_1799)object2).method_7909());
                        }
                        catch (class_151 class_1513) {
                            throw InventoryCleaner.a(class_1513);
                        }
                    }
                    bl = ((InventoryCleaner)object).O.contains(((class_1799)object2).method_7909());
                }
                try {
                    try {
                        if (n == 0) break block12;
                        if (!bl) {
                        }
                        break block13;
                    }
                    catch (class_151 class_1514) {
                        throw InventoryCleaner.a(class_1514);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1515) {
                    throw InventoryCleaner.a(class_1515);
                }
            }
            bl = false;
        }
        return bl;
    }

    private /* synthetic */ Boolean lambda$onUpdate$2(class_1703 class_17032, Integer object, class_1799 class_17992) {
        Object object2;
        block16: {
            block17: {
                class_310 class_3102;
                long l;
                block18: {
                    block19: {
                        l = a ^ 0x3891924CF5EDL;
                        int n = AutoEat.invoke21();
                        InventoryCleaner module_F523E6 = object3;
                        Object object3 = object;
                        object = module_F523E6;
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    object2 = InventoryCleaner.e("A", (Object)class_17992, (long)2939226298958634830L, (long)l);
                                                    if (n != 0) break block16;
                                                    if (object2 != false) break block17;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw InventoryCleaner.a(class_1512);
                                                }
                                                object2 = InventoryCleaner.e("A", (Object)object, (Object)class_17992, (long)2937864566594508358L, (long)l);
                                                if (n != 0) break block16;
                                            }
                                            catch (class_151 class_1513) {
                                                throw InventoryCleaner.a(class_1513);
                                            }
                                            if (object2 == false) break block17;
                                        }
                                        catch (class_151 class_1514) {
                                            throw InventoryCleaner.a(class_1514);
                                        }
                                        Object object4 = object;
                                        object2 = ((InventoryCleaner)object4).method51.ticksPassed((Integer)((InventoryCleaner)object4).string47.getValue());
                                        if (n != 0) break block16;
                                    }
                                    catch (class_151 class_1515) {
                                        throw InventoryCleaner.a(class_1515);
                                    }
                                    if (object2 != false) {
                                    }
                                    break block17;
                                }
                                catch (class_151 class_1516) {
                                    throw InventoryCleaner.a(class_1516);
                                }
                                class_3102 = Globals.mc;
                                if (n != 0) break block18;
                            }
                            catch (class_151 class_1517) {
                                throw InventoryCleaner.a(class_1517);
                            }
                            if (InventoryCleaner.e("A", (Object)InventoryCleaner.e("k", (Object)class_3102, (long)2937750919991615779L, (long)l), (long)2938304871415251661L, (long)l) != false) {
                            }
                            break block19;
                        }
                        catch (class_151 class_1518) {
                            throw InventoryCleaner.a(class_1518);
                        }
                        object3 = (Integer)object3 - 9;
                        object3 = (Integer)object3 + (class_17032.field_7761.size() - 36);
                    }
                    class_3102 = Globals.mc;
                }
                InventoryCleaner.e("A", (Object)class_3102.field_1761, (int)class_17032.field_7763, (int)((Integer)object3), (int)(5 >> 2), (Object)((Object)class_1713.field_7795), (Object)InventoryCleaner.e("k", (Object)Globals.mc, (long)2937750919991615779L, (long)l), (long)2939345003900487119L, (long)l);
                ((InventoryCleaner)object).method51.reset();
            }
            object2 = false;
        }
        return (boolean)object2;
    }

    @Subscribe
    private void field317(EventUpdate object) {
        Object object2;
        Object object3;
        long l;
        block4: {
            block5: {
                l = a ^ 0x7086F23ABD64L;
                InventoryCleaner module_F523E6 = object4;
                Object object4 = object;
                object = module_F523E6;
                object4 = InventoryCleaner.e("k", (Object)InventoryCleaner.e("k", (Object)Globals.mc, (long)6939401556498000298L, (long)l), (long)6941601149211288703L, (long)l);
                int n = invoke43.invoke21();
                try {
                    try {
                        object3 = object;
                        object2 = object4;
                        if (n != 0) break block4;
                        if (InventoryCleaner.e("A", (Object)object3, (Object)object2, (long)6936430907067537765L, (long)l) != false) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw InventoryCleaner.e("q", (Object)class_1512, (long)6939446888704005001L, (long)l);
                    }
                    return;
                }
                catch (class_151 class_1513) {
                    throw InventoryCleaner.e("q", (Object)class_1513, (long)6939446888704005001L, (long)l);
                }
            }
            object3 = object;
            object2 = object4;
        }
        InventoryUtils.loopInventory((arg_0, arg_1) -> ((InventoryCleaner)object3).lambda$onUpdate$2((class_1703)object2, arg_0, arg_1), (2 ^ 3) != 0, (3 & 4) != 0, (Boolean)((Setting)((Object)InventoryCleaner.e("k", (Object)object, (long)6939721568260305165L, (long)l))).getValue(), (boolean)((BiFunction)(3 & 4)));
    }

    public InventoryCleaner() {
        super("InventoryCleaner", "Cleans your inventory of items you specify", ModuleCategory.PLAYER);
        block19: {
            Rusherhack$160 c_F7B658;
            Iterator iterator;
            Iterator iterator2;
            int n;
            InventoryCleaner module_F523E6;
            long l;
            block17: {
                RusherhackImpl5 c_238D57;
                block18: {
                    boolean bl;
                    RusherhackImpl5 c_238D572;
                    block15: {
                        block16: {
                            l = a ^ 0x46F47FD28194L;
                            module_F523E6 = iterator2;
                            long unused0 = 0x342234979F6825D9L ^ l;
                            long unused1 = 0x30F44AA4D4CC88BAL ^ l;
                            InventoryCleaner module_F523E62 = module_F523E6;
                            long unused2 = 0x4462A1C60F33F024L ^ l;
                            module_F523E6.string75 = new EnumSetting<Rusherhack$251>("Mode", Rusherhack$251.BLACKLIST);
                            InventoryCleaner module_F523E63 = module_F523E6;
                            long unused3 = 0x4F491A1D955F4E2AL ^ l;
                            module_F523E62.O = new ItemListSetting("Whitelist", new class_1792[2 & 5]).setVisibility(() -> {
                                long l = a ^ 0x22F5E62F1B04L;
                                return ((Rusherhack$251)((Object)((Object)this.string75.getValue()))).equals((Object)Rusherhack$251.WHITELIST);
                            });
                            InventoryCleaner module_F523E64 = module_F523E6;
                            long unused4 = 0x465DB6FD4CA358BFL ^ l;
                            module_F523E64.field314 = new ItemListSetting("Blacklist", new class_1792[2 & 5]).setVisibility(() -> {
                                long l = a ^ 0x7A52AAF86DB3L;
                                return ((Rusherhack$251)((Object)((Object)this.string75.getValue()))).equals((Object)Rusherhack$251.BLACKLIST);
                            });
                            int n2 = AutoEat.invoke21();
                            InventoryCleaner module_F523E65 = module_F523E6;
                            long unused5 = 0x40919461C61C4DFFL ^ l;
                            module_F523E65.string47 = new NumberSetting<Integer>("Delay", 2 ^ 3, 3 & 4, (int)20);
                            InventoryCleaner module_F523E66 = module_F523E6;
                            long unused6 = 0x38726A9CDDA011ECL ^ l;
                            long unused7 = 0x1F6FFD3B97E81446L ^ l;
                            module_F523E6.field249 = new BooleanSetting("Hotbar", "Clean items from hotbar slots", (3 & 5) != 0);
                            InventoryCleaner module_F523E67 = module_F523E6;
                            long unused8 = 0x2757ECDA44CC7DAL ^ l;
                            long unused9 = 0x5BB3539808828C83L ^ l;
                            module_F523E66.field520 = new NullSetting("Screens", "Choose what screens the inventory cleaner will run in");
                            InventoryCleaner module_F523E68 = module_F523E6;
                            long unused10 = 0x960438E7CD647E4L ^ l;
                            long unused11 = 0x4E538C5F9F3F4160L ^ l;
                            module_F523E6.field518 = new BooleanSetting("Inventory", "Run while the inventory is open", (4 ^ 5) != 0);
                            InventoryCleaner module_F523E69 = module_F523E6;
                            long unused12 = 0x78A16C5C2CD718F5L ^ l;
                            long unused13 = 0x5E1EDC48BAB572F9L ^ l;
                            module_F523E6.field576 = new BooleanSetting("CraftingTable", "Run while in a crafting table", (3 & 5) != 0);
                            InventoryCleaner module_F523E610 = module_F523E6;
                            long unused14 = 0x37B5F7409A6BBF56L ^ l;
                            long unused15 = 0x33A0B162C04FBA0FL ^ l;
                            module_F523E6.invoke105 = new BooleanSetting("Containers", "Run while inside containers", (3 & 4) != 0);
                            InventoryCleaner module_F523E611 = module_F523E6;
                            module_F523E6.method51 = new Timer();
                            Setting[] settingArray = new Setting[3];
                            settingArray[5 >> 3] = module_F523E6.field518;
                            settingArray[4 ^ 5] = module_F523E6.field576;
                            settingArray[2] = module_F523E6.invoke105;
                            InventoryCleaner.e("A", (Object)module_F523E6.field520, (Object)settingArray, (long)6676022450816305140L, (long)l);
                            Setting[] settingArray2 = new Setting[6];
                            settingArray2[3 >> 2] = module_F523E6.string75;
                            settingArray2[4 ^ 5] = module_F523E6.O;
                            settingArray2[2] = module_F523E6.field314;
                            settingArray2[3] = module_F523E6.string47;
                            settingArray2[4] = module_F523E6.field249;
                            settingArray2[5] = module_F523E6.field520;
                            InventoryCleaner.e("A", (Object)module_F523E6, (Object)settingArray2, (long)6683308806740925702L, (long)l);
                            long unused16 = 0x153A223B55A637A2L ^ l;
                            long unused17 = 0x5D404CF9A8C2900AL ^ l;
                            RusherhackImpl5 c_238D573 = new RusherhackImpl5("inventorycleaner", "whitelist");
                            long unused18 = 0x5B670C82C4840CEDL ^ l;
                            long unused19 = 0x25D1C803E9BE1E41L ^ l;
                            c_238D572 = new RusherhackImpl5("inventorycleaner", "blacklist");
                            n = n2;
                            try {
                                bl = ((File)((Object)InventoryCleaner.e("A", (Object)c_238D573, (long)6678946566628229734L, (long)l))).exists();
                                if (n != 0) break block15;
                                if (!bl) break block16;
                            }
                            catch (class_151 class_1512) {
                                throw InventoryCleaner.a(class_1512);
                            }
                            RusherhackImpl5 c_238D574 = c_238D573;
                            InventoryCleaner.e("A", (Object)c_238D574, (Object)c_238D574, (long)6676198796118652154L, (long)l);
                            iterator2 = InventoryCleaner.e("A", (Object)c_238D574, (long)6679105449798074756L, (long)l).iterator();
                            iterator = iterator2;
                            while (true) {
                                if (!iterator.hasNext()) break;
                                c_F7B658 = (Rusherhack$160)iterator2.next();
                                try {
                                    iterator = iterator2;
                                    module_F523E6.O.add((class_1792)((Object)InventoryCleaner.e("A", (Object)c_F7B658, (long)6683138801340579096L, (long)l)));
                                    if (n == 0) {
                                        continue;
                                    }
                                    break block17;
                                }
                                catch (class_151 class_1513) {
                                    throw InventoryCleaner.a(class_1513);
                                }
                            }
                            InventoryCleaner.e("A", (Object)InventoryCleaner.e("A", (Object)InventoryCleaner.e("A", (Object)field479.field381, (long)6682432368886414888L, (long)l), (long)6676356886551524060L, (long)l), module_F523E6.O, (long)6678852894090004787L, (long)l);
                        }
                        try {
                            c_238D57 = c_238D572;
                            if (n != 0) break block18;
                            bl = ((File)((Object)InventoryCleaner.e("A", (Object)c_238D57, (long)6678946566628229734L, (long)l))).exists();
                        }
                        catch (class_151 class_1514) {
                            throw InventoryCleaner.a(class_1514);
                        }
                    }
                    try {
                        if (bl) {
                            RusherhackImpl5 c_238D575 = c_238D572;
                            c_238D57 = c_238D575;
                            InventoryCleaner.e("A", (Object)c_238D575, (Object)c_238D575, (long)6676198796118652154L, (long)l);
                        }
                        break block19;
                    }
                    catch (class_151 class_1515) {
                        throw InventoryCleaner.a(class_1515);
                    }
                }
                iterator = InventoryCleaner.e("A", (Object)c_238D57, (long)6679105449798074756L, (long)l).iterator();
            }
            iterator2 = iterator;
            Iterator iterator3 = iterator2;
            while (true) {
                if (!iterator3.hasNext()) break;
                c_F7B658 = (Rusherhack$160)iterator2.next();
                try {
                    if (n == 0) {
                        iterator3 = iterator2;
                        module_F523E6.field314.add((class_1792)((Object)InventoryCleaner.e("A", (Object)c_F7B658, (long)6683138801340579096L, (long)l)));
                        continue;
                    }
                    break block19;
                }
                catch (class_151 class_1516) {
                    throw InventoryCleaner.a(class_1516);
                }
            }
            InventoryCleaner.e("A", (Object)InventoryCleaner.e("A", (Object)InventoryCleaner.e("A", (Object)field479.field381, (long)6682432368886414888L, (long)l), (long)6676356886551524060L, (long)l), module_F523E6.field314, (long)6678852894090004787L, (long)l);
        }
    }

    private boolean field56(class_1703 object) {
        boolean bl;
        block19: {
            block20: {
                int n;
                block17: {
                    block18: {
                        block15: {
                            block16: {
                                long l = a ^ 0x4EDB256DF433L;
                                n = AutoEat.string85();
                                InventoryCleaner module_F523E6 = object2;
                                Object object2 = object;
                                object = module_F523E6;
                                try {
                                    try {
                                        bl = Globals.mc.field_1755 instanceof class_465;
                                        if (n == 0) break block15;
                                        if (!bl) {
                                        }
                                        break block16;
                                    }
                                    catch (class_151 class_1512) {
                                        throw InventoryCleaner.a(class_1512);
                                    }
                                    return 5 >> 2;
                                }
                                catch (class_151 class_1513) {
                                    throw InventoryCleaner.a(class_1513);
                                }
                            }
                            bl = object2 instanceof class_1723;
                        }
                        try {
                            try {
                                if (n == 0) break block17;
                                if (bl) {
                                }
                                break block18;
                            }
                            catch (class_151 class_1514) {
                                throw InventoryCleaner.a(class_1514);
                            }
                            return (Boolean)((InventoryCleaner)object).field518.getValue();
                        }
                        catch (class_151 class_1515) {
                            throw InventoryCleaner.a(class_1515);
                        }
                    }
                    bl = object2 instanceof class_1714;
                }
                try {
                    try {
                        if (n == 0) break block19;
                        if (bl) {
                        }
                        break block20;
                    }
                    catch (class_151 class_1516) {
                        throw InventoryCleaner.a(class_1516);
                    }
                    return (Boolean)((InventoryCleaner)object).field576.getValue();
                }
                catch (class_151 class_1517) {
                    throw InventoryCleaner.a(class_1517);
                }
            }
            bl = (Boolean)((InventoryCleaner)object).invoke105.getValue();
        }
        return bl;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1ABB;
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
                throw new RuntimeException("org/rusherhack/client/impl/InventoryCleaner", exception);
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
            InventoryCleaner.c[n2] = InventoryCleaner.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = InventoryCleaner.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/InventoryCleaner" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x58A1;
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
                throw new RuntimeException("org/rusherhack/client/impl/InventoryCleaner", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            InventoryCleaner.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = InventoryCleaner.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/InventoryCleaner" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 18;
            case 1 -> 16;
            case 2 -> 37;
            case 3 -> 7;
            case 4 -> 15;
            case 5 -> 63;
            case 6 -> 3;
            case 7 -> 0;
            case 8 -> 43;
            case 9 -> 42;
            case 10 -> 61;
            case 11 -> 29;
            case 12 -> 1;
            case 13 -> 8;
            case 14 -> 26;
            case 15 -> 49;
            case 16 -> 44;
            case 17 -> 36;
            case 18 -> 25;
            case 19 -> 14;
            case 20 -> 62;
            case 21 -> 60;
            case 22 -> 4;
            case 23 -> 6;
            case 24 -> 45;
            case 25 -> 22;
            case 26 -> 51;
            case 27 -> 53;
            case 28 -> 40;
            case 29 -> 19;
            case 30 -> 59;
            case 31 -> 56;
            case 32 -> 17;
            case 33 -> 12;
            case 34 -> 28;
            case 35 -> 11;
            case 36 -> 34;
            case 37 -> 33;
            case 38 -> 57;
            case 39 -> 31;
            case 40 -> 47;
            case 41 -> 24;
            case 42 -> 39;
            case 43 -> 27;
            case 44 -> 58;
            case 45 -> 13;
            case 46 -> 52;
            case 47 -> 32;
            case 48 -> 41;
            case 49 -> 9;
            case 50 -> 23;
            case 51 -> 20;
            case 52 -> 50;
            case 53 -> 10;
            case 54 -> 21;
            case 55 -> 55;
            case 56 -> 30;
            case 57 -> 46;
            case 58 -> 54;
            case 59 -> 35;
            case 60 -> 2;
            case 61 -> 48;
            case 62 -> 5;
            default -> 38;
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
        InventoryCleaner.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "aPmFVi}Jo\u001aL}mI$\u000bKnk\fy\rPhgLmFwyzVc\u0006C";
        objectArray[1] = "\u0011#\u0004\u0012`c\u001a,\u0015]\u0001m\u0011'\u0011\u0007";
        objectArray[2] = "6FuG@E*\\w\u001bZQ:_<\n^Y<ZfG[])X<#";
        objectArray[3] = ",TGR\t\u0012,TP\u000e\u0005\u001d6\u001fP\u0010\u0005\b1n\u0002IU";
        objectArray[4] = "p8~h\u001enl\"|4\u0004z|!7%\u0003izdj#\u0018ov$~h.tp&|'\u0002Hz>m/\u0002|";
        objectArray[5] = "Xr~gHFS}o($E]\u007fmg\b";
        objectArray[6] = Boolean.TYPE;
        InventoryCleaner.k[6] = "java/lang/Boolean";
        objectArray[7] = "}JJZ8\u001c}J]\u00064\u0013g\u0001]\u00184\u0006`p\rEe";
        objectArray[8] = "\u00076_|(4\u00076H $;\u001d}H>$.\u001a\f\u001far";
        objectArray[9] = "\u0005*qz\u001dV\u00190s&\u0007B\t387\u0003J\u000f6bz\u000eS\u0003vQ8\u0000A\u000b4e";
        objectArray[10] = "FuyF\u0015HZo{\u001a\u000f\\Jl0\u000b\u000bTLijF\u000ePYk0\u0270";
        objectArray[11] = Integer.TYPE;
        InventoryCleaner.k[11] = "java/lang/Integer";
        objectArray[12] = "jy#F\u001cqvc!\u001a\u0006ef`j\u000b\u0001v`%7\r\u001aple#F\"mv\u007f\u0017\r\u001aple#";
        objectArray[13] = "\r.\u0014W&n\u00114\u0016\u000b<z\u00017]\u001a8r\u00072\u0007W=v\u00120]\u0432";
        objectArray[14] = "0.\"\"6},4 ~,i<7ko+z:r6i0|62\"\"\u0001f*1\u0016i0|62\"";
        objectArray[15] = "\u0016u\u0003*=M\u0016u\u0014v1B\f>\u0014h1W\u000bOF3i\u001d";
        objectArray[16] = "1\u0004E\u000b,L1\u0004RW C+ORI V,>\u0000\u0012x\u0017";
        objectArray[17] = "\u0001\u0012,^\u001a\u001b(+0D\u0018G2? GSV5,&\u0002\u000eP.**B\u001a\u001b\t;7X\u0014[=e";
        objectArray[18] = Void.TYPE;
        InventoryCleaner.k[18] = "java/lang/Void";
        objectArray[19] = "i*%\b1\u0007b%4GV\u0005w.4\fm";
        objectArray[20] = "\u0011\b\u0006KB\\\r\u0012\u0004\u0017XH\u001d\u0011O\u0006_[\u001bT\u0012\u0000D]\u0017\u0014\u0006K~\\\u0012\u00162\u0000D]\u0017\u0014\u0006";
        objectArray[21] = "\b2MzB\u0000\u0014(O&X\u0014\u0004+\u00047\\\u001c\u0002.^zY\u0018\u0017,\u0004\u00af";
        objectArray[22] = "{B\u0000(F\u0011gX\u0002t\\\u0005w[IeX\rq^\u0013(]\td\\I\u025a";
        objectArray[23] = "@mU\u0012K\u0014^eO],\u0015O~B\u0007\n\u0013";
        objectArray[24] = "a(0\u001b}+}22Gg?m1yV`,kt$P{*g40\u001bA+c82G\\;z.>[h";
        objectArray[25] = "}\u0006\u001d6;Ia\u001c\u001fj!]q\u001fT{%Uw\u001a\u000e6\u0416";
        objectArray[26] = "]\u0003\u001c\u0016i|A\u0019\u001eJshQ\u001aU[w`W\u001f\u000f\u0016zy[_\u0018Wuo[\u0016Urhf\\2\u0014V}`U\u0004\tYo`]\u001f";
        objectArray[27] = "\buBu\u00114\u0014o@)\u000b \u0004l\u000b8\f3\u0002)V>\u0011(\u0006kL!\u0006o.T@)\n \u000bn_:\u0001-\u0002";
        objectArray[28] = "$!Dm\u0000%8;F1\u001a1(8\r \u001e9.=Wm\u001b=;?\r\u01dd";
        objectArray[29] = "3\b\b\u0013EO-\u0000\u0012\\'S*\u001d";
        objectArray[30] = "\u0004uIqZX\u0018oK-@L\bl\u0000<DD\u000eiZqI]\u0002)H:IY\u001euKqEB\u000frB:\u0006`\u0004c[3M";
        objectArray[31] = "'^=sS\u0010\u000eg!iQL\u0014s1j\u001a]\u0013`7/G[\bf;oS\u0010/w&u]P\u001b)";
        objectArray[32] = " S\u001b[Lt<I\u0019\u0007V`,JR\u0016Qs*\u000f\u001f\u001aSl.O\u0018[Ns B\u0019\u0006Mh!FR6Ql\"@\u0012\u0011ns B\u0019\u0006Mh!F/\u001cPj";
        objectArray[33] = "c_JW+ChP[\u0018V[{WRQ";
        objectArray[34] = "h2fm;Bt(d1!Vd+/ %^b.um(Gnnt7 [tnn!#Rd4rm\u001aTu/m/+Vu";
        objectArray[35] = "\u001f(\u0003\u0006/K\u00032\u0001Z5_\u00131JK1W\u00154\u0010\u0006<N\u0019t\u0002M<J\u0005(\u0001\u00060Q\u0014/\bMss\u001f>\u0011D8}\u0011.\u0001O2L\t";
        objectArray[36] = "x\u0010\u0002W\u000b>d\n\u0000\u000b\u0011*t\tK\u001a\u00169rL\f\u0017\r.e\u0004\u0004\u001a\u001c89+7\u001c\u001f.e\u0007\u000b\u001a\u001c*u\u000e\u0000";
        objectArray[37] = "-\u0000\u0002\u0003c31\u001a\u0000_y'!\u0019KN}/'\u001c\u0011\u0003p6+\\\u0006B\u007f +\u0015Kn~($\u001b\u0002Xc'6\u001b\nC";
        objectArray[38] = "\u001dD;=1c\u0018\u000b\u000b5so";
        objectArray[39] = "&9m4u.:#oho:* $yk2,%~4n69'$\u029a";
        objectArray[40] = "O0Y\u000fD\u0002Q8C@\f\u0002K2[\u0007\u0005\u0019\u000b\u0013@\u0001\u0006\u0012D?|\u001b\u001a\u0007I8J\u001c";
        objectArray[41] = "S\n:}P=S\n-!\\2IA-?\\'N0yg\u000b";
        objectArray[42] = "01i~{r01~\"w}*z~<wh-\u000b,g&(";
        objectArray[43] = "wj;%\nskp9y\u0010g{srh\u0014o}v(%\u0019vq6)\u007f\u0011jk6\u0015e\u000ecvl3y\u0001Slq0x";
        objectArray[44] = "'isbv^9ai->^#kqj7EcJlE-E.|ll6";
        objectArray[45] = "\u00189o\u0001mw\u0004#m]wc\u0014 &Lpp\u0012e}[vn\u0004e\\Frg\u0005";
        objectArray[46] = "fw3P@\u000efw$\fL\u0001|<$\u0012L\u0014{MvI\u001cT";
        objectArray[47] = "QbHhT,Qb_4X#K)_*X6LX\u000eu\u000et";
        objectArray[48] = ".1\u0016G\u007f\u0003.1\u0001\u001bs\f4z\u0001\u0005s\u00193\u000bTZ$";
        objectArray[49] = "^02/\u0000\u001e^0%s\f\u0011D{%m\f\u0004C\nw7X@";
        objectArray[50] = "SA`\u0004.\u0005B\nh\u0006Q\u0011I^t\b\u0006@\u0015\n*d-\u0010\u0019S ]0G\u0019\r";
        objectArray[51] = "Ihc%qYD2<\u0015r^O\b\"\u007f@__/>stI#7!nfY\\+9(+2H- svUGl;{\u001b";
        objectArray[52] = "NO\u001a^O\r\u001aPFI$\u001dKNXTc\r\"\u001a\u001a\u0004Y\u001bB\u0014W\u0005JcNO\u001a^O\r\u001aPFI$";
        objectArray[53] = "\"/&<\u0015\u0013i+qvu\u04d3\u001b#&{M[ <,z\u001c";
        objectArray[54] = ".\u001b\u001fUyP>R\u0014J\u001eZ0F\u0019KI\u000bn\u001a@'a\u00043Y\u001aCqM8F";
        objectArray[55] = "$+E7\u001a\u00199|Ei*N9)\u0010;}\u001fgzOW\u001a\u001fe9\f7\u0014Rd*";
        objectArray[56] = "}`\t0Z2\u007f'\u0013,#\u026c\u0010q\u0014*Js.e\u00108XL";
        objectArray[57] = "#$fR]\u0019.~9bX\u001f5A3\u0006J\u001fIa$\rX\u000b+|`_7";
        objectArray[58] = "\u001dY!O\u000b\u000b\u0012\u000e}\u0001{\u012b\"\u0007s\u0000\u0006\u0017B\t>\u0001\u0015o";
        objectArray[59] = "=I88W\\vMor7\u01f1\u0004G$>^]eL88[";
        objectArray[60] = "8PObR+k\u0012Qf\"%eOQnur;\u001c\f\u0002R2iZY\u007f\u001a(>\\";
        objectArray[61] = ":$D\u0001n\u000b #GC\u0013\u0001+i\u0011>#Ewf\u0004^-\bvu|";
        objectArray[62] = "^xFn,;Mt\\&M:R-N\u0017/+Z/\u001es,!G5\"|3?Y)Esr$QD";
        objectArray[63] = "^\u0014F\u001f;{\u0013NB@IJ+?6<\rA4*}N+;\u000f\u0004\u0006\u0003q?P";
        objectArray[64] = "\u0007qk16Y\u0002py}\f^[nr.eRb`r>a4\u0000c,&`\bXkrr\f";
        objectArray[65] = "sa[\u0018\\c8e\fR<\u0362JiX_^k!a^\u0013C";
        objectArray[66] = "n+n'\u000bZ7r4'4Wq%s4HQwHfc\bJj8j0PP\r";
        objectArray[67] = "\u0016p83#z[*<lQl^oj7*\u0001Yll<(cD(>Smk\u001dwoo5cC#\u0003";
        objectArray[68] = "/<Im\u00076/!N<z/x(Yh\u001b\"dN[\u007f\u0015+f,F;GD#$\u001fd\u0016x{,A0z";
        objectArray[69] = "'r$\u0006_-=)d\u0005%}Bu/\u0002\u001co!ty\u000e\u0018Q$\"}X\u001b2%tq\\%";
        objectArray[70] = "\u0019&A? b\u00032B(Rv\u00023A\u000e4l\b2E((ce)E#>}\u0003+X\"0\u0012Y>\u0003*>.\u00016]~R.\u000fn\\#nv\u00070\bOnx_1Us6p\u0001e9s8(\u00008\u0005+0vTTR1-t\b3]p6|e";
        objectArray[71] = "ZJc\u0018KhD\\~\u0015 \u000bymU;zSZJc\u0018KhD\\~\u0015";
        objectArray[72] = "\u001cg<\n\u000f\u0011Wck@o.%6 \u001c\u0003\u0014W6=\u001bR";
        objectArray[73] = "\u001123|[E\n0rvf[\u000eg/h>N\u0014w!\u007ff\u0017P11k\u0006\u0019\u001d0\"\u0013ZMUi /\u0002E\u000b=L";
        objectArray[74] = "\t&&y=[\f'45\u0007H[:&f@X2b11bZ\u000e:9o66\t&&y=[\f'45\u0007";
        objectArray[75] = "4$\fas,(`L$\u0017x=<Mfl\u0015q7\f\u007f{))?R+\u0017";
        objectArray[76] = "?\u000b]<lut\u000f\nv\f\u04a9\u0006Q\u000b>u}t\u0006\t!u";
        objectArray[77] = "~\u001638s\\5\u0012dr\u0013\u0524GLe:jT5\u001bg%j";
        objectArray[78] = "!%y\u0019p0p'o@\u0012\u0393A*p\u0018u9*{r\u000e,";
        objectArray[79] = "YR\u000fu#]\u0012VX?C\u04bb`\bYw:U\u0012_[h:";
        objectArray[80] = "3LR\u0015:\u00043QUDG\rnB`\u0018<\u0017i_Z\u0018;\u0007\u0003DO\u0003,\tzU[C*v3LR\u0015:\u00043QUDG";
        objectArray[81] = "ntZn\"\u007f#.^1P[\u001fW=C\u0014E\u0004Ja?2??d\u001arh;`";
        objectArray[82] = "ia$C\t9:#:Gy74~:O.`j)b#\u0002+%s!Y\u0013`-q";
        objectArray[83] = ".-BY\n;e)\u0015\u0013j*\u0017vVC\f8i7JAWC-6LE\u0011=l*N\u001ej";
        objectArray[84] = "wvn\u007f0\u0001<r95P\u03e4N~aw:\u00196u~l/yr}:`<E*ud4P";
        objectArray[85] = "B'\u0004XF)Nt\\B!?@iD$_'BvAFBc\u0010\u0019";
        objectArray[86] = "|p9_\rs7tn\u0015m\u04bcEoiZ\u00026'tk\u001b\b";
        objectArray[87] = "C>qKQ\u0014\u0012<g\u00123\u02db#<hNR\u0006]>/TN\u007f";
        objectArray[88] = "\u00163Y\u0007\u001a\u0017B,\u0005\u0010q\u0018\u001c*8\t\u0015\u0004\u0017VV_L\u0004\u00026X\u0012M\u0017z";
        objectArray[89] = "cL[_}Cg@X\u0002\u000f\u0222\u0001W\r\bk@|\f\u001cV?}";
        objectArray[90] = "O0(-l\u0016^{ /\u0013\tY>8*\u007f;\b\u007f`t.l\b(b(\u007fPP <|\u0013";
        objectArray[91] = "ce7,1L6n,p\t_j`6muH}T:juDa`,\u0016m[|r<iqC:?W}wZab0r6Ai\u000f";
        objectArray[92] = "\u0019\u001bxC,\f\u0015H YK\u001c\u001f^\u0002R;\u0000v\u0019.\u0005.\u0010JA&[z|";
        objectArray[93] = "Z\u001dP>N \t_N:>.\u0007\u0002N2iyYR\u0017^\u00038\u0002\r[.T=[\u0000";
        objectArray[94] = "yTK\u0016\u000fhv\u0003\u0017X\u007f\u03c6F\n\u0019Y\u0002t&\u0004TX\u0011\f";
        objectArray[95] = "-\u0001|GH\"f\u0005+\r(\u0264\u0014[*EQ*f\f(ZQ";
        objectArray[96] = "S\u0000TxO\"H\u0002\u0015rr:@EFkr+SAMz\u0015$\u0012ZE\u0017";
        objectArray[97] = "F\u0012+\u0002\b)M\r0\u0017h4B\u000f9\u000f\u0004\u0006\u0010BaYh;C\u0015=U\u0015`RKih";
        objectArray[98] = "[\u001ev57GA\u0005a3\u000f\u000e=\u0003+76\u001c^\u0002};2\"[Tym1AZ\u0002ui\u000f";
        objectArray[99] = ";\u001d4uG\u0006;\u00003$:\u001dg\u0003XgD\u001bd\u0016:z\u0000I\u000bS2#_\u00187\u000b:}\u000bt";
        objectArray[100] = "cn8,\u001c,wj*>#\u041b\riz9A,\u007f!85H\u00121{y O.is't#";
        objectArray[101] = "&3Mw'H:=\u0018~\u001d@2&2syB_#\u0005(fKf?Ah#/";
        objectArray[102] = "_\u0002u\u0016?rBUuH\u000f%B\u0000 \u001aXt\u001cS}v\u007ft\u001bR9\u0007es\u0018\u0010";
        objectArray[103] = "C4\u0007Np7\u0006g\u0010\r\u0014\u02599=\u001cPn8UdE\nn\u0007";
        objectArray[104] = "Ce@q\bZ\ba\u0017;h\u00dfzxA:\b\u0012Ce\u0016:V\"Fn\u0014n\u0004\u001e\u001efJ:h";
        objectArray[105] = "\u00191<w[\u0012\u0012.'b;\u000f\u001d,.zW=Oap%;V\u001aj+q\u0007\u000e\u00124\u007f\u001d";
        objectArray[106] = "\"Py7H,iT.}(\u02c7\u001b\u0001e!D)i\u0001x&\u0015";
        objectArray[107] = "fnY\\'}.t\u000eZKe{kTC'W,&\f\u001aK0)*I\\+>d+Z${?+jLDur*y4\u0014t=koT\u001a9<x\u0017K\u0014)rqs[]\"m\u0016fVN4p/oEE:\u0000}iKB&gr(PJK";
        Object[] objectArray2 = objectArray;
        objectArray[108] = "g6F\u0014i+>wC\u0004\ns2K\u0013\u0007pv)+@Enr";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = InventoryCleaner.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                InventoryCleaner.j[n] = clazz = Class.forName(k[n]);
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
        Field field = InventoryCleaner.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = InventoryCleaner.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = InventoryCleaner.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = InventoryCleaner.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = InventoryCleaner.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = InventoryCleaner.o(clazz3, string2, clazz2)) != null) {
                    InventoryCleaner.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = InventoryCleaner.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        InventoryCleaner.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = InventoryCleaner.D(89919536776781L, 0L);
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
        Method method = InventoryCleaner.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = InventoryCleaner.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = InventoryCleaner.C(l, l2);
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
                clazz3 = InventoryCleaner.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = InventoryCleaner.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = InventoryCleaner.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        InventoryCleaner.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = InventoryCleaner.D(89919536776781L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = InventoryCleaner.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        InventoryCleaner.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = InventoryCleaner.D(89919536776781L, 0L);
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
            if (c == 'k' || c == '\u00c8' || c == 'r' || c == 'y') {
                field = InventoryCleaner.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'k' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c8' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'r' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = InventoryCleaner.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'A' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'q' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = InventoryCleaner.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/InventoryCleaner" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(InventoryCleaner.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(InventoryCleaner.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(InventoryCleaner.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

