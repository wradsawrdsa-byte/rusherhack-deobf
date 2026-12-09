/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.HashMultimap
 *  com.google.common.collect.Multimap
 */
package org.rusherhack.client.api.utils;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import net.minecraft.class_1304;
import net.minecraft.class_1320;
import net.minecraft.class_1322;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2371;
import net.minecraft.class_2680;
import net.minecraft.class_3489;
import net.minecraft.class_6880;
import net.minecraft.class_9285;
import net.minecraft.class_9288;
import net.minecraft.class_9331;
import net.minecraft.class_9334;
import net.minecraft.class_9424;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class ItemUtils {
    private static String field60;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Collection<class_1322> getAttributeModifiers(class_1799 object, class_6880<class_1320> class_68802, class_1304 class_13042) {
        long l = a ^ 0x45ACDB3A8F88L;
        class_1799 class_17992 = object;
        ArrayList<class_1322> arrayList = new ArrayList<class_1322>();
        String string = ItemUtils.invoke107();
        Object object2 = object = ((class_9285)((Object)class_17992.method_58695(class_9334.field_49636, (class_9331)((Object)class_9285.field_49326)))).comp_2393().iterator();
        while (true) {
            block11: {
                boolean bl;
                class_9285.class_9287 class_92872;
                block12: {
                    block9: {
                        block10: {
                            if (!object2.hasNext()) break;
                            class_92872 = (class_9285.class_9287)object.next();
                            try {
                                try {
                                    bl = class_92872.comp_2397().method_57286(class_13042);
                                    if (string != null) break block9;
                                    if (bl) break block10;
                                }
                                catch (class_151 class_1512) {
                                    throw ItemUtils.a(class_1512);
                                }
                                object2 = object;
                            }
                            catch (class_151 class_1513) {
                                throw ItemUtils.a(class_1513);
                            }
                        }
                        bl = class_92872.comp_2395().equals(class_68802);
                    }
                    try {
                        try {
                            if (string != null) break block11;
                            if (bl) break block12;
                        }
                        catch (class_151 class_1514) {
                            throw ItemUtils.a(class_1514);
                        }
                        object2 = object;
                    }
                    catch (class_151 class_1515) {
                        throw ItemUtils.a(class_1515);
                    }
                }
                bl = arrayList.add(class_92872.comp_2396());
            }
            object2 = object;
        }
        return arrayList;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static List<class_1799> getContainerItemsFromStack(class_1799 class_23712) {
        block5: {
            class_9331<class_9288> class_93312;
            class_2371<class_1799> class_23713;
            block4: {
                long l = a ^ 0x76AE3CA9E960L;
                String string = ItemUtils.invoke107();
                class_2371<class_1799> class_23714 = class_23712;
                try {
                    try {
                        class_23713 = class_23714;
                        class_93312 = class_9334.field_49622;
                        if (string != null) break block4;
                        if (!class_23713.method_57826(class_93312)) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ItemUtils.a(class_1512);
                    }
                    class_23713 = class_23714;
                    class_93312 = class_9334.field_49622;
                }
                catch (class_151 class_1513) {
                    throw ItemUtils.a(class_1513);
                }
            }
            class_9288 class_92882 = class_23713.method_58694(class_93312);
            class_23712 = class_2371.method_10213(class_92882.field_49338.size(), class_1799.field_8037);
            class_92882.method_57492(class_23712);
            return class_23712;
        }
        return Collections.emptyList();
    }

    public static boolean isArmor(class_1799 class_17992) {
        boolean bl;
        block21: {
            block22: {
                boolean bl2;
                block19: {
                    long l = a ^ 0x4AA969A82F3BL;
                    String string = ItemUtils.invoke107();
                    try {
                        block20: {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        bl2 = class_17992.method_31573(class_3489.field_48297);
                                                        if (string != null) break block19;
                                                        if (!bl2) {
                                                        }
                                                        break block20;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw ItemUtils.a(class_1512);
                                                    }
                                                    bl2 = class_17992.method_31573(class_3489.field_48296);
                                                    if (string != null) break block19;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw ItemUtils.a(class_1513);
                                                }
                                                if (!bl2) {
                                                }
                                                break block20;
                                            }
                                            catch (class_151 class_1514) {
                                                throw ItemUtils.a(class_1514);
                                            }
                                            bl2 = class_17992.method_31573(class_3489.field_48295);
                                            if (string != null) break block19;
                                        }
                                        catch (class_151 class_1515) {
                                            throw ItemUtils.a(class_1515);
                                        }
                                        if (!bl2) {
                                        }
                                        break block20;
                                    }
                                    catch (class_151 class_1516) {
                                        throw ItemUtils.a(class_1516);
                                    }
                                    bl = class_17992.method_31573(class_3489.field_48294);
                                    if (string != null) break block21;
                                }
                                catch (class_151 class_1517) {
                                    throw ItemUtils.a(class_1517);
                                }
                                if (!bl) break block22;
                            }
                            catch (class_151 class_1518) {
                                throw ItemUtils.a(class_1518);
                            }
                        }
                        bl2 = true;
                    }
                    catch (class_151 class_1519) {
                        throw ItemUtils.a(class_1519);
                    }
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    public static String $(String string) {
        long l = a ^ 0x937D0B836FEL;
        String string2 = string;
        int n = 2 ^ 3;
        int n2 = string2.length();
        int n3 = n2 - (5 >> 2);
        char[] cArray = new char[n2];
        int n4 = (3 ^ 5) << 3 ^ (3 ^ 5);
        int unused0 = (3 ^ 5) << 4;
        int n5 = n3;
        int n6 = (2 ^ 5) << 4 ^ n << n;
        try {
            while (true) {
                try {
                    if (n5 < 0) break;
                    int n7 = n3--;
                    cArray[n7] = (char)(string2.charAt(n7) ^ n6);
                    if (n3 < 0) break;
                }
                catch (class_151 class_1512) {
                    throw ItemUtils.a(class_1512);
                }
                int n8 = n3--;
                cArray[n8] = (char)(string2.charAt(n8) ^ n4);
                n5 = n3;
            }
        }
        catch (class_151 class_1513) {
            throw ItemUtils.a(class_1513);
        }
        return new String(cArray);
    }

    public static boolean isSword(class_1799 class_17992) {
        long l = a ^ 0x4F054E0BB284L;
        return class_17992.method_31573(class_3489.field_42611);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean isRangedWeapon(class_1799 class_17992, boolean bl, boolean bl2, boolean bl3) {
        boolean bl4;
        class_1799 class_17993;
        String string;
        block24: {
            boolean bl5;
            block25: {
                boolean bl6;
                block22: {
                    block23: {
                        long l = a ^ 0x53268B46673AL;
                        string = ItemUtils.invoke107();
                        bl5 = bl3;
                        class_17993 = class_17992;
                        try {
                            try {
                                try {
                                    bl4 = bl;
                                    if (string != null) break block22;
                                    if (bl4) {
                                    }
                                    break block23;
                                }
                                catch (class_151 class_1512) {
                                    throw ItemUtils.a(class_1512);
                                }
                                bl6 = class_17993.method_31574(class_1802.field_8102);
                                if (string != null) return bl6;
                            }
                            catch (class_151 class_1513) {
                                throw ItemUtils.a(class_1513);
                            }
                            if (bl6) return true;
                        }
                        catch (class_151 class_1514) {
                            throw ItemUtils.a(class_1514);
                        }
                    }
                    bl4 = bl2;
                }
                try {
                    try {
                        try {
                            if (string != null) break block24;
                            if (bl4) {
                            }
                            break block25;
                        }
                        catch (class_151 class_1515) {
                            throw ItemUtils.a(class_1515);
                        }
                        bl6 = class_17993.method_31574(class_1802.field_8399);
                        if (string != null) return bl6;
                    }
                    catch (class_151 class_1516) {
                        throw ItemUtils.a(class_1516);
                    }
                    if (bl6) return true;
                }
                catch (class_151 class_1517) {
                    throw ItemUtils.a(class_1517);
                }
            }
            bl4 = bl5;
        }
        try {
            try {
                try {
                    try {
                        if (string != null) return bl4;
                        if (!bl4) return false;
                    }
                    catch (class_151 class_1518) {
                        throw ItemUtils.a(class_1518);
                    }
                    bl4 = ItemUtils.isTrident(class_17993);
                    if (string != null) return bl4;
                }
                catch (class_151 class_1519) {
                    throw ItemUtils.a(class_1519);
                }
                if (!bl4) return false;
                return true;
            }
            catch (class_151 class_15110) {
                throw ItemUtils.a(class_15110);
            }
        }
        catch (class_151 class_15111) {
            throw ItemUtils.a(class_15111);
        }
    }

    public static Multimap<class_6880<class_1320>, class_1322> getAttributeModifiers(class_1799 object, class_1304 class_13042) {
        long l = a ^ 0x60EEDB3DF01L;
        class_1799 class_17992 = object;
        HashMultimap hashMultimap = HashMultimap.create();
        String string = ItemUtils.invoke107();
        Object object2 = object = ((class_9285)((Object)class_17992.method_58695(class_9334.field_49636, (class_9331)((Object)class_9285.field_49326)))).comp_2393().iterator();
        while (true) {
            block5: {
                boolean bl;
                class_9285.class_9287 class_92872;
                block6: {
                    if (!object2.hasNext()) break;
                    class_92872 = (class_9285.class_9287)object.next();
                    try {
                        try {
                            bl = class_92872.comp_2397().method_57286(class_13042);
                            if (string != null) break block5;
                            if (bl) break block6;
                        }
                        catch (class_151 class_1512) {
                            throw ItemUtils.a(class_1512);
                        }
                        object2 = object;
                    }
                    catch (class_151 class_1513) {
                        throw ItemUtils.a(class_1513);
                    }
                }
                bl = hashMultimap.put(class_92872.comp_2395(), (Object)class_92872.comp_2396());
            }
            object2 = object;
        }
        return hashMultimap;
    }

    public static boolean isAxe(class_1799 class_17992) {
        long l = a ^ 0x1C7DD104E56DL;
        return class_17992.method_31573(class_3489.field_42612);
    }

    public static boolean isPickaxe(class_1799 class_17992) {
        long l = a ^ 0x11D98A1E2953L;
        return class_17992.method_31573(class_3489.field_42614);
    }

    public static boolean isGlideable(class_1799 class_17992) {
        Object object;
        block10: {
            block11: {
                long l = a ^ 0x1997F62837ACL;
                String string = ItemUtils.invoke107();
                try {
                    try {
                        try {
                            try {
                                object = class_17992.R;
                                if (string != null) break block10;
                                if (object != false) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw ItemUtils.a(class_1512);
                            }
                            object = ItemUtils.a("p", (Object)class_17992, (Object)class_1304.field_6174, (long)-8833196486445538551L, (long)l);
                            if (string != null) break block10;
                        }
                        catch (class_151 class_1513) {
                            throw ItemUtils.a(class_1513);
                        }
                        if (object != false) {
                        }
                        break block11;
                    }
                    catch (class_151 class_1514) {
                        throw ItemUtils.a(class_1514);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1515) {
                    throw ItemUtils.a(class_1515);
                }
            }
            object = false;
        }
        return (boolean)object;
    }

    public static boolean isTool(class_1799 class_17992) {
        long l = a ^ 0x463A8610B2BDL;
        return class_17992.method_57826(class_9334.field_50077);
    }

    public static boolean isItemEquipableInSlot(class_1799 object, class_1304 object2) {
        boolean bl;
        block10: {
            block11: {
                long l = a ^ 0x3768A92A0316L;
                String string = ItemUtils.invoke107();
                class_1799 class_17992 = object;
                object = object2;
                object2 = class_17992;
                try {
                    try {
                        try {
                            try {
                                bl = object2.method_57826(class_9334.field_54196);
                                if (string != null) break block10;
                                if (bl) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw ItemUtils.a(class_1512);
                            }
                            bl = object2.method_58694(class_9334.field_54196).comp_3174().equals(object);
                            if (string != null) break block10;
                        }
                        catch (class_151 class_1513) {
                            throw ItemUtils.a(class_1513);
                        }
                        if (bl) {
                        }
                        break block11;
                    }
                    catch (class_151 class_1514) {
                        throw ItemUtils.a(class_1514);
                    }
                    return (3 >> 1) != 0;
                }
                catch (class_151 class_1515) {
                    throw ItemUtils.a(class_1515);
                }
            }
            bl = false;
        }
        return bl;
    }

    public static boolean isMace(class_1799 class_17992) {
        long l = a ^ 0x128D2025DC4FL;
        return class_17992.method_31574(class_1802.field_49814);
    }

    public static boolean isCorrectToolForDrops(class_1799 object, class_2680 class_26802) {
        boolean bl;
        block9: {
            block8: {
                Object object2;
                String string;
                block7: {
                    long l = a ^ 0x4AA5DD96449AL;
                    string = ItemUtils.invoke107();
                    class_1799 class_17992 = object;
                    object2 = object = class_17992.method_58694(class_9334.field_50077);
                    try {
                        if (string != null) break block7;
                        if (object2 == null) break block8;
                    }
                    catch (class_151 class_1512) {
                        throw ItemUtils.a(class_1512);
                    }
                    object2 = object;
                }
                try {
                    try {
                        bl = ((class_9424)object2).method_58426(class_26802);
                        if (string != null) break block9;
                        if (bl) {
                        }
                        break block8;
                    }
                    catch (class_151 class_1513) {
                        throw ItemUtils.a(class_1513);
                    }
                    return (2 ^ 3) != 0;
                }
                catch (class_151 class_1514) {
                    throw ItemUtils.a(class_1514);
                }
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean isMeleeWeapon(class_1799 class_17992, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        boolean bl5;
        class_1799 class_17993;
        String string;
        block33: {
            boolean bl6;
            block34: {
                boolean bl7;
                block31: {
                    block32: {
                        block29: {
                            block30: {
                                long l = a ^ 0x4F7CDFC12C93L;
                                string = ItemUtils.invoke107();
                                bl6 = bl4;
                                class_17993 = class_17992;
                                try {
                                    try {
                                        try {
                                            bl5 = bl;
                                            if (string != null) break block29;
                                            if (bl5) {
                                            }
                                            break block30;
                                        }
                                        catch (class_151 class_1512) {
                                            throw ItemUtils.a(class_1512);
                                        }
                                        bl7 = ItemUtils.isSword(class_17993);
                                        if (string != null) return bl7;
                                    }
                                    catch (class_151 class_1513) {
                                        throw ItemUtils.a(class_1513);
                                    }
                                    if (bl7) return true;
                                }
                                catch (class_151 class_1514) {
                                    throw ItemUtils.a(class_1514);
                                }
                            }
                            bl5 = bl2;
                        }
                        try {
                            try {
                                try {
                                    if (string != null) break block31;
                                    if (bl5) {
                                    }
                                    break block32;
                                }
                                catch (class_151 class_1515) {
                                    throw ItemUtils.a(class_1515);
                                }
                                bl7 = ItemUtils.isAxe(class_17993);
                                if (string != null) return bl7;
                            }
                            catch (class_151 class_1516) {
                                throw ItemUtils.a(class_1516);
                            }
                            if (bl7) return true;
                        }
                        catch (class_151 class_1517) {
                            throw ItemUtils.a(class_1517);
                        }
                    }
                    bl5 = bl3;
                }
                try {
                    try {
                        try {
                            if (string != null) break block33;
                            if (bl5) {
                            }
                            break block34;
                        }
                        catch (class_151 class_1518) {
                            throw ItemUtils.a(class_1518);
                        }
                        bl7 = ItemUtils.isTrident(class_17993);
                        if (string != null) return bl7;
                    }
                    catch (class_151 class_1519) {
                        throw ItemUtils.a(class_1519);
                    }
                    if (bl7) return true;
                }
                catch (class_151 class_15110) {
                    throw ItemUtils.a(class_15110);
                }
            }
            bl5 = bl6;
        }
        try {
            try {
                try {
                    try {
                        if (string != null) return bl5;
                        if (!bl5) return false;
                    }
                    catch (class_151 class_15111) {
                        throw ItemUtils.a(class_15111);
                    }
                    bl5 = ItemUtils.isMace(class_17993);
                    if (string != null) return bl5;
                }
                catch (class_151 class_15112) {
                    throw ItemUtils.a(class_15112);
                }
                if (!bl5) return false;
                return true;
            }
            catch (class_151 class_15113) {
                throw ItemUtils.a(class_15113);
            }
        }
        catch (class_151 class_15114) {
            throw ItemUtils.a(class_15114);
        }
    }

    public static boolean isRangedWeapon(class_1799 class_17992) {
        long l = a ^ 0xFDBB92C3E45L;
        boolean bl = (3 >> 1) != 0;
        return (boolean)ItemUtils.a("p", (Object)class_17992, (boolean)bl, (boolean)bl, (boolean)bl, (long)-8315351301225195092L, (long)l);
    }

    public static float getDurability(class_1799 class_17992) {
        long l = a ^ 0x238CD469D502L;
        return (float)(class_17992.method_7936() - class_17992.method_7919()) / (float)class_17992.method_7936();
    }

    public static boolean isMeleeWeapon(class_1799 class_17992) {
        long l = a ^ 0x37A20B9EBADDL;
        boolean bl = (4 ^ 5) != 0;
        return (boolean)ItemUtils.a("p", (Object)class_17992, (boolean)bl, (boolean)bl, (boolean)bl, (boolean)((3 >> 1)) != 0, (long)577067474996069160L, (long)l);
    }

    public static boolean isTrident(class_1799 class_17992) {
        long l = a ^ 0xC22B20F2D5EL;
        return class_17992.method_31574(class_1802.field_8547);
    }

    public static boolean isElytra(class_1799 class_17992) {
        boolean bl;
        block10: {
            block11: {
                long l = a ^ 0x6C7AEB66C654L;
                String string = ItemUtils.invoke107();
                try {
                    try {
                        try {
                            try {
                                bl = class_17992.method_57826(class_9334.field_54196);
                                if (string != null) break block10;
                                if (bl) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw ItemUtils.a(class_1512);
                            }
                            bl = class_17992.method_57826(class_9334.field_54197);
                            if (string != null) break block10;
                        }
                        catch (class_151 class_1513) {
                            throw ItemUtils.a(class_1513);
                        }
                        if (bl) {
                        }
                        break block11;
                    }
                    catch (class_151 class_1514) {
                        throw ItemUtils.a(class_1514);
                    }
                    return (3 >> 1) != 0;
                }
                catch (class_151 class_1515) {
                    throw ItemUtils.a(class_1515);
                }
            }
            bl = false;
        }
        return bl;
    }

    public static void field436(String string) {
        field60 = string;
    }

    public static String invoke107() {
        return field60;
    }

    static {
        a = RusherhackImpl47.a(-1367277839759003908L, 5448275615541907398L, MethodHandles.lookup().lookupClass()).a(33735911009613L);
        long l = a ^ 0x2C2EDC0A9A77L;
        b = new Object[89];
        c = new String[89];
        ItemUtils.a();
        if (ItemUtils.invoke107() != null) {
            ItemUtils.field436("LZKMdb");
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (c[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 30;
            case 1 -> 47;
            case 2 -> 34;
            case 3 -> 48;
            case 4 -> 13;
            case 5 -> 3;
            case 6 -> 55;
            case 7 -> 10;
            case 8 -> 29;
            case 9 -> 8;
            case 10 -> 51;
            case 11 -> 9;
            case 12 -> 4;
            case 13 -> 57;
            case 14 -> 19;
            case 15 -> 50;
            case 16 -> 42;
            case 17 -> 23;
            case 18 -> 60;
            case 19 -> 52;
            case 20 -> 15;
            case 21 -> 37;
            case 22 -> 33;
            case 23 -> 1;
            case 24 -> 40;
            case 25 -> 54;
            case 26 -> 2;
            case 27 -> 32;
            case 28 -> 14;
            case 29 -> 44;
            case 30 -> 5;
            case 31 -> 27;
            case 32 -> 43;
            case 33 -> 62;
            case 34 -> 12;
            case 35 -> 45;
            case 36 -> 36;
            case 37 -> 31;
            case 38 -> 20;
            case 39 -> 38;
            case 40 -> 61;
            case 41 -> 53;
            case 42 -> 24;
            case 43 -> 26;
            case 44 -> 56;
            case 45 -> 59;
            case 46 -> 18;
            case 47 -> 46;
            case 48 -> 39;
            case 49 -> 21;
            case 50 -> 63;
            case 51 -> 16;
            case 52 -> 17;
            case 53 -> 28;
            case 54 -> 11;
            case 55 -> 58;
            case 56 -> 0;
            case 57 -> 35;
            case 58 -> 25;
            case 59 -> 7;
            case 60 -> 6;
            case 61 -> 41;
            case 62 -> 22;
            default -> 49;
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
        ItemUtils.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "LfML^\u0018P|O\u0010D\f@\u007f\u0004\u0001@\u0004Fz^LM\u001dJ:_\u0016E\u0001P:c\u0016I\u0000v`C\u000e_";
        objectArray[1] = "*Jq2b\"!E`}\u001f:2Bi4";
        objectArray[2] = "3L7P\u001f13L \f\u0013>)\u0007 \u0012\u0013+.vpJJa";
        objectArray[3] = "[@76k\t[@ jg\u0006A\u000b tg\u0013Fzu 0R";
        objectArray[4] = "E\\\u000ej1:E\\\u00196=5_\u0017\u0019(= XfKsej";
        objectArray[5] = Boolean.TYPE;
        ItemUtils.c[5] = "java/lang/Boolean";
        objectArray[6] = "B\u0007\u0010F\u0005VB\u0007\u0007\u001a\tYXL\u0007\u0004\tL_=U]Y";
        objectArray[7] = Integer.TYPE;
        ItemUtils.c[7] = "java/lang/Integer";
        objectArray[8] = Void.TYPE;
        ItemUtils.c[8] = "java/lang/Void";
        objectArray[9] = "9*\u001bcE\n9*\f?I\u0005#a\f!I\u0010$\u0010]~\u001fR";
        objectArray[10] = "|\u0010UFJPw\u001fD\t+^|\u0014@S";
        objectArray[11] = "^EZ5S\u001f^EMi_\u0010D\u000eMw_\u0005C\u007f\u0017(\rG";
        objectArray[12] = "b\r[\u001flob\rLC``xFL]`u\u007f7\u0016\u000222";
        objectArray[13] = "\u0011\u001cc\u0003,R\u0011\u001ct_ ]\u000bWtA H\f&.\u001fy\u0003";
        objectArray[14] = "\u0017=p\u001aG\"\t5jU*8\u00110c\u0018\u001d>\u00122u";
        objectArray[15] = "LYyeY\u0006RQc*;\u001aUL";
        objectArray[16] = "]Cer\u0010d]Cr.\u001ckG\br0\u001c~@y dM?";
        objectArray[17] = "\u0004!yrV:\u0004!n.Z5\u001ejn0Z \u0019\u001b<k\u0002a";
        objectArray[18] = "\u0014\f\u0015@)l\u0014\f\u0002\u001c%c\u000eG\u0002\u0002%v\t6X\\|0";
        objectArray[19] = "H&\u0012>paH&\u0005b|nRm\u0005||{U\u001c_\"%=\u0002 \nqn{yzT(*";
        objectArray[20] = "l3Mrj9l3Z.f6vxZ0f#q\t\bo5b";
        objectArray[21] = "q\fa\u001b\u001d'}\u0004`PT+}\u000eaZ\u0014fq\f`Y\u001f+fMDT\t _\u0016`A\u0013%s\u0013";
        objectArray[22] = "?ej\u0017Vs!mpX1r0v}\u0002\u0017t";
        objectArray[23] = "Rwe'b<Rwr{n3H<ren&OM'17e";
        objectArray[24] = "\b'3x`&\b'$$l)\u0012l$:l<\u0015\u001d~d:{";
        objectArray[25] = "r&s\u0014QUr&dH]ZhmdV]Oo\u001c6\t\f\b";
        objectArray[26] = "z\u001d5{:hz\u001d\"'6g`V\"96rg'pef8&";
        objectArray[27] = "tRN\u0019\bvtRYE\u0004yn\u0019Y[\u0004lih\u0003\u0003W+";
        objectArray[28] = "}f\u0015;\"X}f\u0002g.Wg-\u0002y.B`\\S#w\u0001";
        objectArray[29] = "R\u001ci-#rR\u001c~q/}HW~o/hO&,0~\"";
        objectArray[30] = Character.TYPE;
        ItemUtils.c[30] = "java/lang/Character";
        objectArray[31] = "u\bG\u00124-uIA\u001a^/&DF\u00112\u001dr\u0000\u001cOeJvZM\u0011# &\bG\u0019^utQX\rb'uXMv`z*\\L\u0011`;,T&";
        objectArray[32] = "lpvD\u0011P4q(B,Z`pq\\@h0<-\u0001\u0012?ona\u0000SNt|lC,\u000305zIL\u0002n}|;";
        objectArray[33] = "i\"{R#\fw}b,8U|;BPS\bw*lQ9X% d,7\bx\"a]:\\\u007f=\u000b";
        objectArray[34] = "u(83\t2~1x5b+\"*%k\u000e\u0019rf{=^N\u007f?4g]63k97bqp?;w^#q6.\f";
        objectArray[35] = "\u001fHb\u000f'NFE`\u001a\\MGBc\r\u000b\u001f\u0016\u00156]\\\u0019EW~^.X@Q}";
        objectArray[36] = "5\u000bdq\u0014\tl\u0006fdo\nm\u0001es8X<V0\"o^o\u0014x \u001d\u001fj\u0012{";
        objectArray[37] = "\t>}\u0001P\u0006\t\u007f{\t:\u001aV|qe\u0007\u0003\\ia\u000fWQVa\u001c";
        objectArray[38] = "\u001b\u001cXv\u0019\u000bB\u0011Zcb\bC\u0016Yt5Z\u0018E\u0004!b\\A\u0003D'\u0010\u001dD\u0005G";
        objectArray[39] = "?SiGO02X*8NpOPjDUb\u0002\u000eeE\u0010`~\u0005|\u0005\u0016\u000b>\t\"S]k?WjU/";
        objectArray[40] = "v[,'\u000b\u001e/V.2p\u001d.Q-%'O\u007f\u0006xwpI,D0v\u0002\b)B3";
        objectArray[41] = "\u00117\u000f\u0013/\u0002@{\t\u0010\u0013\u0005\u0004'\u0014\u0002o\u0003\u0002J\u0000\u0011\"\u0004\u001d7T\u000b/\\x";
        objectArray[42] = "T]MJ\u0002!C\u001aU\u001dbt@\tGQ\u000f\u001fT]MJ\u0002!C\u001aU\u001db";
        objectArray[43] = "x\u0015A<d{&H\tv\u0019|$\u000fP+uNtL\f}#\u0019wCQ(s~w\u0002W \u0019'u\rO '~vOPL";
        objectArray[44] = "'\u0003G1g_z\n^:\u001cWv\tJ8K\u0004+]\u001fk\u001c\t~\u0015EkdE*\u0018\u0015";
        objectArray[45] = "2md\u007fV*28q./.<zouC\u001co=1(\u0013Kkxr-D7`a2+/++dp#Qtoh5\u0012\u0013vhm}r\u0012( k\u000f";
        objectArray[46] = "S\u0018k\u0011yw^\u0013(npLR\u001dt\u001fvq\u0015\u001ec\u0001\u0019p\f\u0012h\u0001$7\u000f\u0005vn";
        objectArray[47] = "O(\bFr\u000eB#K9sN7&\u0011T\u0012\u000f\f2ERn\u0004\u0015rC9.\bK$\bY/V\u0003\"z";
        objectArray[48] = "\u0018p\f\u007fk\fA}\u000ej\u0010\u000f@z\r}G]\u001b)P-\u0010[Bo\u0010.b\u001aGi\u0013";
        objectArray[49] = "\u0016dEJ\u0019S\u001d}\u0005LrJAfX\u0012\u001ex\u0011%\bOL/\u001csI\u001eMWP'DNr\u0013\u0011#S\u0007\u0012\u0012OkUu";
        objectArray[50] = "\u0015k\u0001\u00178\u0016\u0018`Bh\u0445-To\u0003\u0016(\u0014J0\u001ahf\u0011Vs\u001fV?\u0012\u0014ls";
        objectArray[51] = "F6\u00166B\u001fK=UIC_ .\u00033N$A/\u0019vIXJ6Yp\"\u0018Fh\u000f;B\u0019\u0018 \tI";
        objectArray[52] = "S9\u00010yqD`\u0001r\u0016rX3\u0002 A \bn_p\u0016w\u0007>\\ .g\u0005o[";
        objectArray[53] = "LxntS5\u0015ula(6\u0014rov\u007fdE%:%(b\u0016gr%Z#\u0013aq";
        objectArray[54] = ">\\gw<\r`\u0001/=A\u0001nWrk\u0016S>\u0001-7AQ?[rm&Q~]z";
        objectArray[55] = ";=\u001ecP'0$^e;>l?\u0003;W\f>rXb;fc(\u0004!Q61\"\f\\";
        objectArray[56] = "\u0017k<&\u001c\u001e\u001a`\u007fY\u001d^c|#YF[W3%%MB\u00175NeA\u001cA~.d\u001fTG\f";
        objectArray[57] = "\u001d\u001dj/$\u0011K\u0013fkTF\u0016\u001bo\u0007n\u0016@A\u0017?+AO\u0014u*.G\u0018~";
        objectArray[58] = "n\u007f5~.Mp ,\u0000:\u0019ts9`^Ipw\"}4\u0019\"}*\u0000";
        objectArray[59] = "WO\u0017\u000f2\u001bSN\u0018EJJ[J\u0001\"p\u001a\r\u0014y\u001c7@D\u0013\u001fM{FG/";
        objectArray[60] = "\u0012\u001c\u0019R\u0011\"\u0016\u001d\u0016\u0018iv\u0018\u0011\u0013D>$HGM\u0016is\u0019\u0012\rPSw\u0018\u001dG";
        objectArray[61] = "q\u0019[K3:|\u0012\u001842z\u0010\u0004HX>g0~\u0013J.>'\u0002\u0018Sn8LB\u0014\r8s,CJE>\u0001";
        objectArray[62] = "YAm]t?\u0004HtV\u000f7\bK`TXeX\u0018>\u0002\u000fi\u0000Wo\u0007w%TZ?";
        objectArray[63] = "l\u0002\rk}?:\f\u0001/\rhg\u0004\bC781_py7zbQM}\u007f?ba";
        objectArray[64] = "c\b\u0007eg*h\u0011Gc\f88\u001b\u001e6[faMEZ6($I\u0011&=1dO";
        objectArray[65] = "en\u000f<\u0019Bb5\u00135 Fcn\u000b\f\u001b\u0014;7s;ZO{:\rd\u001eC>\u000b";
        objectArray[66] = "+\u001f.@\u00072\u007f\u0005#\u0018b)(\u0015c ]p,\u001bd\u001c\u000fq%\u000e\u001f";
        objectArray[67] = "D6CG`K\u001brO\u0002Q[E!ET\u0006\u000b\u001ds\u001d81OF3\u0010Fn\u000bJv";
        objectArray[68] = "\u0019\u0001&?\\#@\f$*' A\u000b'=pr\u001aXzk'tC\u001e:nU5F\u00189";
        objectArray[69] = "-\u000b^o;i&\u0012\u001eiPpz\tC7<B,L\u001eol\u0015|KCj<-lI\u0012mP)*LH\"0(t\u0004NP";
        objectArray[70] = "\n{\u000e\u0000lM\u0007pM\u007fm\rmu\u001a\u0010a\u001ahq\u0015\u0007k\u00107&\u0002\u00023\u001dK-\u001bB5v\u000b!E\u0014~\u0016\n\u007f\r\u0012\fJ\n%\u0017\rlKTm\u0011\u007f0K\u000ew\u000e\u001f1\u0015Fq|C1O\\n\u001cBo\u0007Z\u001c";
        objectArray[71] = "mN|`t\u00059Tq8\u0011\u0018jO\u000bma\u0004\u0003\bp9z\nc\t.q|x";
        objectArray[72] = "?~Lj\r\u00134g\flf\nh|Q2\n880\u000fd[o5i@>Y\u0017y=MnfP:iO.Z\u0002;`ZUYPl~Ji\u000bQek1";
        objectArray[73] = "1\u007f\fs`\u0019<tO\faYIu\u001aam}aq\u0006kf\"6f\u00033k^=\u007fC5\u0000\u001e1!\u0015~`\u001foi\u0013\f<\u001f5s\fl=A}u~0=\u001bgj\u001e1cSa\u0018B19I~xCoqO\f$C5kPl%\u001d}m\"";
        objectArray[74] = "\n\u007f\".N\u0015\u001d&\"l!\u0016\u0001u!>vH[)tRJF\u0000\")jZDQ%";
        objectArray[75] = "a8?,\u001a!<1&'a)022%6zigivaw8.=v\u0019;l#m";
        objectArray[76] = "\u00163 c1cG\u007f&`\rl\u0013\"A$2l\u00015}v3e\u0014N}&4n\r.|x|h\u007f";
        objectArray[77] = "S-\u0014\u0014gvDj\fC\u00070@hwL8!CoK\u001e9(V\u0014HLn6F(\u001aMg#=(JJl:])\u0014\u0002jH";
        objectArray[78] = "I_\n\"TFDTI]\u0493}\b[\b#DD\u0016\u0004\u0011]";
        objectArray[79] = "\u0002ax&JU]%tc{F\u001bfs=\u0000+]$s'\u0000\u0017\u000f%z2{\u0017_\"q+\u001b\u0016\u0001jwY";
        objectArray[80] = "{|\\R`\u001fpe\u001cT\u000b\u0006,~A\ng4z;\u001cR0c{aY\u00144\u0011:d_\u0017\u000b_|;J\u001fk^\"sLm";
        objectArray[81] = "x^e\u00135%%W|\u0018N-)Th\u001a\u0019~t\u0000=HNs!HgI6?uE7";
        objectArray[82] = "\u0003[#KX.\u0014\u0002#\t7-\bQ [`sP\u0004~7\\}\t\u0006(\u000fL\u007fX\u0001";
        objectArray[83] = "[\u007f:uG2Pfzs,+\f}'-@\u0019^0~{,s\u0003j 7F#Q`(J";
        objectArray[84] = "\\gqI\u0017|\u0001nhBlt\rm|@;&]>#\u0012l*\u0005qs\u0013\u0014fQ|#";
        objectArray[85] = "`\r\u00152NI6\u0003\u0019v>\u001ek\u000b\u0010\u001a\u0004N=Sh#O\n|\u0017Q3O\nwn";
        objectArray[86] = "$\rFTv(0^\u0015\\\u0017:(H\u0000KS66L|Sj65\f\u001a\u0002&060";
        objectArray[87] = "\u001be3n\u0007>\u000e`59m9\u0019f?7\u0001\u000bI%e`S\\\u0014`=/\\\"K$1jm`I#4\"\ra\u0017k2P";
        Object[] objectArray2 = objectArray;
        objectArray[88] = "\u0019ZW\u001a~\u0007\u000e\u0003WX\u0011\u0004\u0012PT\nFZN\u0001\u000ffzT\u0013\u0007\\^jVB\u0000";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ItemUtils.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                ItemUtils.b[n] = clazz = Class.forName(c[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = ItemUtils.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ItemUtils.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = ItemUtils.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = ItemUtils.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ItemUtils.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ItemUtils.a(clazz3, string2, clazz2)) != null) {
                    ItemUtils.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ItemUtils.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ItemUtils.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ItemUtils.b(731520288357456L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method a(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ItemUtils.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ItemUtils.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = ItemUtils.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = c[n];
                int n3 = string2.indexOf(8);
                clazz3 = ItemUtils.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ItemUtils.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ItemUtils.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        ItemUtils.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ItemUtils.b(731520288357456L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ItemUtils.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ItemUtils.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ItemUtils.b(731520288357456L, 0L);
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

    private static MethodHandle a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'C' || c == '\u00e1' || c == 'M' || c == '\u00d6') {
                field = ItemUtils.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'C' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e1' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'M' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ItemUtils.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'p' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ItemUtils.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/utils/ItemUtils" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ItemUtils.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

