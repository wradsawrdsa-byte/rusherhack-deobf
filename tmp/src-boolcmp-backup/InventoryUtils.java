/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.utils;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1304;
import net.minecraft.class_151;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_636;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class InventoryUtils
implements Globals {
    private static Setting[] field52;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ Boolean lambda$findItemHotbar$3(Predicate object, Comparator comparator, AtomicInteger atomicInteger, AtomicReference atomicReference, Integer n, class_1799 object2) {
        int n2;
        block14: {
            block15: {
                AtomicInteger atomicInteger2;
                long l;
                block17: {
                    String string;
                    block16: {
                        l = a ^ 0x1D4EF4B72D68L;
                        string = ItemUtils.invoke107();
                        Object object3 = object;
                        object = object2;
                        object2 = object3;
                        try {
                            try {
                                try {
                                    n2 = object2.test(object);
                                    if (string != null) break block14;
                                    if (n2 == 0) break block15;
                                }
                                catch (class_151 class_1512) {
                                    throw InventoryUtils.a(class_1512);
                                }
                                if (comparator != null) break block16;
                            }
                            catch (class_151 class_1513) {
                                throw InventoryUtils.a(class_1513);
                            }
                            atomicInteger.set(n - 36);
                            return (4 ^ 5) != 0;
                        }
                        catch (class_151 class_1514) {
                            throw InventoryUtils.a(class_1514);
                        }
                    }
                    try {
                        block18: {
                            try {
                                try {
                                    try {
                                        atomicInteger2 = atomicInteger;
                                        if (string != null) break block17;
                                        if (atomicInteger2.get() == -1) break block18;
                                    }
                                    catch (class_151 class_1515) {
                                        throw InventoryUtils.a(class_1515);
                                    }
                                    n2 = comparator.compare(object, (class_1799)atomicReference.get());
                                    if (string != null) break block14;
                                }
                                catch (class_151 class_1516) {
                                    throw InventoryUtils.a(class_1516);
                                }
                                if (n2 <= 0) break block15;
                            }
                            catch (class_151 class_1517) {
                                throw InventoryUtils.a(class_1517);
                            }
                        }
                        atomicReference.set(object);
                        atomicInteger2 = atomicInteger;
                    }
                    catch (class_151 class_1518) {
                        throw InventoryUtils.a(class_1518);
                    }
                }
                atomicInteger2.set(n - 36);
            }
            n2 = 0;
        }
        return n2 != 0;
    }

    public static int findItem(Predicate<class_1799> object, Comparator<class_1799> comparator, boolean bl, boolean bl2) {
        Object predicate;
        long l;
        block16: {
            Object object2;
            block17: {
                CallSite callSite;
                block15: {
                    block13: {
                        block14: {
                            l = a ^ 0x778602381ADL;
                            callSite = InventoryUtils.b("\u00cc", (long)-1590912476673790985L, (long)l);
                            predicate = object;
                            try {
                                try {
                                    object2 = InventoryUtils.b("\u00f4", (Object)predicate, (Object)InventoryUtils.b("\u00f4", (Object)InventoryUtils.b("\u00a4", (Object)InventoryUtils.b("\u00f9", (long)-1590278013753973693L, (long)l), (long)-1591834984713512750L, (long)l), (long)-1590709336096124102L, (long)l), (long)-1587661377190117434L, (long)l);
                                    if (callSite != null) break block13;
                                    if (object2 != false) {
                                    }
                                    break block14;
                                }
                                catch (class_151 class_1512) {
                                    throw (Throwable)InventoryUtils.b("\u00cc", (Object)class_1512, (long)-1590444684404771072L, (long)l);
                                }
                                return (int)(InventoryUtils.b("\u00cc", (long)-1590784048301510042L, (long)l) + 36);
                            }
                            catch (class_151 class_1513) {
                                throw (Throwable)InventoryUtils.b("\u00cc", (Object)class_1513, (long)-1590444684404771072L, (long)l);
                            }
                        }
                        object2 = bl2;
                    }
                    try {
                        try {
                            if (callSite != null) break block15;
                            if (object2 == false) break block16;
                        }
                        catch (class_151 class_1514) {
                            throw (Throwable)InventoryUtils.b("\u00cc", (Object)class_1514, (long)-1590444684404771072L, (long)l);
                        }
                        object2 = InventoryUtils.b("\u00f4", (Object)predicate, (Object)InventoryUtils.b("\u00f4", (Object)InventoryUtils.b("\u00a4", (Object)InventoryUtils.b("\u00f9", (long)-1590278013753973693L, (long)l), (long)-1591834984713512750L, (long)l), (long)-1589373610941407162L, (long)l), (long)-1587661377190117434L, (long)l);
                    }
                    catch (class_151 class_1515) {
                        throw (Throwable)InventoryUtils.b("\u00cc", (Object)class_1515, (long)-1590444684404771072L, (long)l);
                    }
                }
                try {
                    try {
                        if (callSite != null) break block17;
                        if (object2 == false) break block16;
                    }
                    catch (class_151 class_1516) {
                        throw (Throwable)InventoryUtils.b("\u00cc", (Object)class_1516, (long)-1590444684404771072L, (long)l);
                    }
                    object2 = 45;
                }
                catch (class_151 class_1517) {
                    throw (Throwable)InventoryUtils.b("\u00cc", (Object)class_1517, (long)-1590444684404771072L, (long)l);
                }
            }
            return (int)object2;
        }
        AtomicReference atomicReference = new AtomicReference();
        object = new AtomicInteger(-1);
        boolean bl3 = (4 ^ 5) != 0;
        InventoryUtils.b("\u00cc", (arg_0, arg_1) -> InventoryUtils.lambda$findItem$1((Predicate)predicate, comparator, (AtomicInteger)object, atomicReference, arg_0, arg_1), (boolean)bl3, (2 & 5) != 0, (boolean)bl3, (boolean)bl, (long)-1588511414740908875L, (long)l);
        return (int)InventoryUtils.b("\u00f4", (Object)object, (long)-1587984375432166027L, (long)l);
    }

    private static /* synthetic */ Boolean lambda$getStackCount$6(Predicate object, AtomicInteger atomicInteger, Integer n, class_1799 object2) {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x26D39A0CEF6DL;
                String string = ItemUtils.invoke107();
                Predicate predicate = object;
                object = object2;
                object2 = predicate;
                try {
                    try {
                        bl = object2.test(object);
                        if (string != null) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw InventoryUtils.a(class_1512);
                    }
                    atomicInteger.incrementAndGet();
                }
                catch (class_151 class_1513) {
                    throw InventoryUtils.a(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

    public static void swapSlots(int n, int n2) {
        class_636 class_6363;
        block9: {
            long l;
            block10: {
                block8: {
                    class_310 class_3102;
                    String string;
                    block7: {
                        l = a ^ 0x2A807C9DB3A3L;
                        string = ItemUtils.invoke107();
                        int n3 = n;
                        n = n2;
                        n2 = n3;
                        try {
                            try {
                                class_3102 = Globals.mc;
                                if (string != null) break block7;
                                if (InventoryUtils.b("\u00a4", (Object)class_3102, (long)-2601242768254522660L, (long)l) != null) {
                                }
                                break block8;
                            }
                            catch (class_151 class_1512) {
                                throw InventoryUtils.a(class_1512);
                            }
                            class_3102 = Globals.mc;
                        }
                        catch (class_151 class_1513) {
                            throw InventoryUtils.a(class_1513);
                        }
                    }
                    try {
                        class_6363 = class_3102.field_1761;
                        if (string != null) break block9;
                        if (class_6363 != null) break block10;
                    }
                    catch (class_151 class_1514) {
                        throw InventoryUtils.a(class_1514);
                    }
                }
                return;
            }
            InventoryUtils.b("\u00f4", (Object)Globals.mc.field_1761, (int)((class_1703)((Object)InventoryUtils.b("\u00a4", (Object)InventoryUtils.b("\u00a4", (Object)Globals.mc, (long)-2601242768254522660L, (long)l), (long)-2594450495047400802L, (long)l))).field_7763, (int)n2, (int)n, (Object)((Object)class_1713.field_7791), (Object)InventoryUtils.b("\u00a4", (Object)Globals.mc, (long)-2601242768254522660L, (long)l), (long)-2602122287844361233L, (long)l);
            class_6363 = Globals.mc.field_1761;
        }
        class_6363.method_2927();
    }

    /*
     * Exception decompiling
     */
    public static class_1304 getEquipmentSlot(int var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 2[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    public static boolean isInventoryFull() {
        Object object;
        block5: {
            int n;
            block6: {
                long l = a ^ 0x2B789B9E4A7L;
                CallSite callSite = InventoryUtils.b("\u00cc", (long)-8295080448992391427L, (long)l);
                try {
                    try {
                        object = InventoryUtils.b("\u00cc", class_1799::method_7960, (boolean)((5 >> 3)) != 0, (3 ^ 3) != 0, (long)-8295021866953585066L, (long)l);
                        n = -1;
                        if (callSite != null) break block5;
                        if (object == n) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)InventoryUtils.b("\u00cc", (Object)class_1512, (long)-8293485145126645238L, (long)l);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw (Throwable)InventoryUtils.b("\u00cc", (Object)class_1513, (long)-8293485145126645238L, (long)l);
                }
            }
            object = false;
            n = 1;
        }
        return (boolean)object;
    }

    public static int findItemHotbar(class_1792 class_17922) {
        long l = a ^ 0x475A442A727AL;
        return InventoryUtils.findItemHotbar((class_1799 object2) -> {
            l = a ^ 0xC9F7E133C17L;            class_17922 = class_17922;            class_17922 = object2;
            object2 = class_17922;
            return ((class_1799)((Object)class_17922)).method_7909().equals(object2);
        });
    }

// [decompilation] body replaced: obfuscated control flow
    public static void loopInventory(BiFunction<Integer, class_1799, Boolean> var0, boolean var1_2, boolean var2_3, boolean var3_4, boolean var4_5) {

    }
    public static int findItemHotbar(Predicate<class_1799> object, Comparator<class_1799> comparator) {
        Object predicate;
        long l;
        block3: {
            CallSite callSite;
            block2: {
                l = a ^ 0x3B37B90B9705L;
                CallSite callSite2 = InventoryUtils.b("\u00cc", (long)-52972512422183585L, (long)l);
                predicate = object;
                try {
                    callSite = InventoryUtils.b("\u00f4", (Object)predicate, (Object)InventoryUtils.b("\u00f4", (Object)InventoryUtils.b("\u00a4", (Object)InventoryUtils.b("\u00f9", (long)-52338000612510997L, (long)l), (long)-53877391768646022L, (long)l), (long)-52752340150663790L, (long)l), (long)-45244712393528978L, (long)l);
                    if (callSite2 != null) break block2;
                    if (callSite == false) break block3;
                }
                catch (class_151 class_1512) {
                    throw (Throwable)InventoryUtils.b("\u00cc", (Object)class_1512, (long)-52452529861221976L, (long)l);
                }
                callSite = InventoryUtils.b("\u00cc", (long)-52818228853250866L, (long)l);
            }
            return (int)callSite;
        }
        AtomicReference atomicReference = new AtomicReference();
        object = new AtomicInteger(-1);
        boolean bl = (3 ^ 3) != 0;
        InventoryUtils.b("\u00cc", (arg_0, arg_1) -> InventoryUtils.lambda$findItemHotbar$3((Predicate)predicate, comparator, (AtomicInteger)object, atomicReference, arg_0, arg_1), (boolean)bl, (boolean)bl, (3 & 5) != 0, (boolean)bl, (long)-46085999752703459L, (long)l);
        return (int)InventoryUtils.b("\u00f4", (Object)object, (long)-45488101302807587L, (long)l);
    }

    public static int getItemCount(class_1792 class_17922, boolean bl, boolean bl2) {
        long l = a ^ 0x3422CC30FB4FL;
        boolean bl3 = bl2;
        class_1792 class_17923 = class_17922;
        return (int)InventoryUtils.b("\u00cc", object2 -> {
            l = a ^ 0x8D10975F8E4L;            class_17922 = class_17923;            class_17923 = object2;
            object2 = class_17922;
            return ((class_1799)((Object)class_17923)).method_7909().equals(object2);
        }, (boolean)bl, (boolean)bl3, (long)-7847831493465134876L, (long)l);
    }

    public static void clickSlot(int n, boolean bl) {
        class_1713 class_17132;
        int n2;
        int n3;
        int n4;
        class_636 class_6363;
        int n5;
        long l;
        block12: {
            block13: {
                block11: {
                    class_310 class_3102;
                    String string;
                    block10: {
                        l = a ^ 0x6BD0BFC8DA08L;
                        string = ItemUtils.invoke107();
                        int n6 = n;
                        n = bl ? 1 : 0;
                        n5 = n6;
                        try {
                            try {
                                class_3102 = Globals.mc;
                                if (string != null) break block10;
                                if (InventoryUtils.b("\u00a4", (Object)class_3102, (long)-5598600872877112457L, (long)l) != null) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw InventoryUtils.a(class_1512);
                            }
                            class_3102 = Globals.mc;
                        }
                        catch (class_151 class_1513) {
                            throw InventoryUtils.a(class_1513);
                        }
                    }
                    try {
                        class_6363 = class_3102.field_1761;
                        if (string != null) break block12;
                        if (class_6363 != null) break block13;
                    }
                    catch (class_151 class_1514) {
                        throw InventoryUtils.a(class_1514);
                    }
                }
                return;
            }
            class_6363 = Globals.mc.field_1761;
        }
        try {
            n2 = ((class_1703)((Object)InventoryUtils.b("\u00a4", (Object)InventoryUtils.b("\u00a4", (Object)Globals.mc, (long)-5598600872877112457L, (long)l), (long)-5596311507818747083L, (long)l))).field_7763;            n2 = n5;
            n2 = 5 >> 3;
            if (n != 0) {
                class_17132 = class_1713.field_7794;
            }
        }
        catch (class_151 class_1515) {
            throw InventoryUtils.a(class_1515);
        }
        class_17132 = class_1713.field_7790;
        InventoryUtils.b("\u00f4", (Object)class_6363, (int)n4, (int)n3, (int)n2, (Object)((Object)class_17132), (Object)InventoryUtils.b("\u00a4", (Object)Globals.mc, (long)-5598600872877112457L, (long)l), (long)-5600183530127781308L, (long)l);
        Globals.mc.field_1761.method_2927();
    }

    public static boolean isInventoryEmpty() {
        long l = a ^ 0xCF6E495CD4EL;
        AtomicBoolean atomicBoolean = new AtomicBoolean((4 ^ 5) != 0);
        boolean bl = (3 >> 1) != 0;
        InventoryUtils.b("\u00cc", (n, object2) -> {
            block5: {
                block6: {
                    l = a ^ 0x4A11F9F60B55L;                    String string = ItemUtils.invoke107();
                    atomicBoolean = atomicBoolean;                    atomicBoolean = object2;
                    object2 = atomicBoolean;
                    try {
                        try {
                            bl = ((class_1799)((Object)atomicBoolean)).method_7960();
                            if (string != null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw InventoryUtils.a(class_1512);
                        }
                        ((AtomicBoolean)object2).set((3 >> 2) != 0);
                        return 5 >> 2;
                    }
                    catch (class_151 class_1513) {
                        throw InventoryUtils.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        }, (boolean)bl, (2 & 5) != 0, (boolean)bl, (3 & 4) != 0, (long)-6550640936680863658L, (long)l);
        return (boolean)InventoryUtils.b("\u00f4", (Object)atomicBoolean, (long)-6552013112533652215L, (long)l);
    }

    public static int findItemHotbar(Predicate<class_1799> predicate) {
        long l = a ^ 0x38B40F9A4754L;
        return InventoryUtils.findItemHotbar(predicate, (Comparator<class_1799>)((Object)((Predicate)((Object)((Comparator)null)))));
    }

    public static int findItem(class_1792 class_17922, boolean bl, boolean bl2) {
        long l = a ^ 0x70D235A73BECL;
        boolean bl3 = bl2;
        class_1792 class_17923 = class_17922;
        return (int)InventoryUtils.b("\u00cc", object2 -> {
            l = a ^ 0x5B274ABA7C25L;            class_17922 = class_17923;            class_17923 = object2;
            object2 = class_17922;
            return ((class_1799)((Object)class_17923)).method_31574((class_1792)object2);
        }, (boolean)bl, (boolean)bl3, (long)6028450637400543517L, (long)l);
    }

    public static int getItemCount(Predicate<class_1799> object, boolean bl, boolean bl2) {
        boolean bl3;
        boolean bl4;
        BiFunction<Integer, class_1799, Boolean> biFunction;
        long l;
        block6: {
            block4: {
                block5: {
                    l = a ^ 0x3FD74DDA437AL;
                    Object predicate = object;
                    object = new AtomicInteger(5 >> 3);
                    CallSite callSite = InventoryUtils.b("\u00cc", (long)3115586212160006432L, (long)l);
                    try {
                        try {
                            biFunction = (arg_0, arg_1) -> InventoryUtils.lambda$getItemCount$5((Predicate)predicate, (AtomicInteger)object, arg_0, arg_1);
                            bl4 = bl;
                            if (callSite != null) break block4;
                            if (bl4) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw (Throwable)InventoryUtils.b("\u00cc", (Object)class_1512, (long)3114980570767881687L, (long)l);
                        }
                        bl3 = (4 ^ 5) != 0;                        bl3 = bl2;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw (Throwable)InventoryUtils.b("\u00cc", (Object)class_1513, (long)3114980570767881687L, (long)l);
                    }
                }
                bl4 = false;
            }
            bl3 = bl2;
        }
        InventoryUtils.b("\u00cc", biFunction, (boolean)bl4, (boolean)bl3, (boolean)true, (boolean)((3 >> 2)) != 0, (long)3108400632358159970L, (long)l);
        return (int)InventoryUtils.b("\u00f4", (Object)object, (long)3107870981105321890L, (long)l);
    }

    public static int getSelectedHotbarSlot() {
        long l = a ^ 0x3D1BFA67F988L;
        return Globals.mc.field_1724.method_31548().method_67532();
    }

    public static int getStackCount(Predicate<class_1799> object, boolean bl, boolean bl2) {
        boolean bl3;
        boolean bl4;
        BiFunction<Integer, class_1799, Boolean> biFunction;
        long l;
        block6: {
            block4: {
                block5: {
                    l = a ^ 0x3947BF0E566BL;
                    Object predicate = object;
                    object = new AtomicInteger(3 & 4);
                    CallSite callSite = InventoryUtils.b("\u00cc", (long)4480465592682478641L, (long)l);
                    try {
                        try {
                            biFunction = (arg_0, arg_1) -> InventoryUtils.lambda$getStackCount$6((Predicate)predicate, (AtomicInteger)object, arg_0, arg_1);
                            bl4 = bl;
                            if (callSite != null) break block4;
                            if (bl4) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw (Throwable)InventoryUtils.b("\u00cc", (Object)class_1512, (long)4479855414729040070L, (long)l);
                        }
                        bl3 = (3 >> 1) != 0;                        bl3 = bl2;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw (Throwable)InventoryUtils.b("\u00cc", (Object)class_1513, (long)4479855414729040070L, (long)l);
                    }
                }
                bl4 = false;
            }
            bl3 = bl2;
        }
        InventoryUtils.b("\u00cc", biFunction, (boolean)bl4, (boolean)bl3, (boolean)true, (3 & 4) != 0, (long)4481723155707777907L, (long)l);
        return (int)InventoryUtils.b("\u00f4", (Object)object, (long)4481194467123204787L, (long)l);
    }

    public static void setHotbarSlot(int n) {
        long l = a ^ 0x35500F293F9EL;
        Globals.mc.field_1724.method_31548().method_61496(n);
    }

    private static /* synthetic */ Boolean lambda$getItemCount$5(Predicate object, AtomicInteger atomicInteger, Integer n, class_1799 object2) {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x795575F49AA7L;
                String string = ItemUtils.invoke107();
                Predicate predicate = object;
                object = object2;
                object2 = predicate;
                try {
                    try {
                        bl = object2.test(object);
                        if (string != null) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw InventoryUtils.a(class_1512);
                    }
                    atomicInteger.addAndGet(((class_1799)object).method_7947());
                }
                catch (class_151 class_1513) {
                    throw InventoryUtils.a(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

    public static int findItem(Predicate<class_1799> predicate, boolean bl, boolean bl2) {
        long l = a ^ 0x185DA37D9B80L;
        boolean bl3 = bl2;
        Predicate<class_1799> predicate2 = predicate;
        return (int)InventoryUtils.b("\u00cc", predicate2, null, (boolean)bl, (boolean)bl3, (long)-874157711591611017L, (long)l);
    }

    /*
     * Exception decompiling
     */
    public static int hotbarToInvSlot(int var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [18[DOLOOP]], but top level block is 5[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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
     * Exception decompiling
     */
    public static int getInventorySlot(class_1304 var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [12[DOLOOP]], but top level block is 1[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ Boolean lambda$findItem$1(Predicate object, Comparator comparator, AtomicInteger atomicInteger, AtomicReference atomicReference, Integer n, class_1799 object2) {
        int n2;
        block14: {
            block15: {
                AtomicInteger atomicInteger2;
                block17: {
                    String string;
                    block16: {
                        long l = a ^ 0x49E50347D26L;
                        string = ItemUtils.invoke107();
                        Object object3 = object;
                        object = object2;
                        object2 = object3;
                        try {
                            try {
                                try {
                                    n2 = object2.test(object);
                                    if (string != null) break block14;
                                    if (n2 == 0) break block15;
                                }
                                catch (class_151 class_1512) {
                                    throw InventoryUtils.a(class_1512);
                                }
                                if (comparator != null) break block16;
                            }
                            catch (class_151 class_1513) {
                                throw InventoryUtils.a(class_1513);
                            }
                            atomicInteger.set(n);
                            return 5 >> 2;
                        }
                        catch (class_151 class_1514) {
                            throw InventoryUtils.a(class_1514);
                        }
                    }
                    try {
                        block18: {
                            try {
                                try {
                                    try {
                                        atomicInteger2 = atomicInteger;
                                        if (string != null) break block17;
                                        if (atomicInteger2.get() == -1) break block18;
                                    }
                                    catch (class_151 class_1515) {
                                        throw InventoryUtils.a(class_1515);
                                    }
                                    n2 = comparator.compare(object, (class_1799)atomicReference.get());
                                    if (string != null) break block14;
                                }
                                catch (class_151 class_1516) {
                                    throw InventoryUtils.a(class_1516);
                                }
                                if (n2 <= 0) break block15;
                            }
                            catch (class_151 class_1517) {
                                throw InventoryUtils.a(class_1517);
                            }
                        }
                        atomicReference.set(object);
                        atomicInteger2 = atomicInteger;
                    }
                    catch (class_151 class_1518) {
                        throw InventoryUtils.a(class_1518);
                    }
                }
                atomicInteger2.set(n);
            }
            n2 = 0;
        }
        return n2 != 0;
    }

    /*
     * Exception decompiling
     */
    public static int invToHotbarSlot(int var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [4[TRYBLOCK]], but top level block is 7[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    public static void string129(Setting[] settingArray) {
        field52 = settingArray;
    }

    public static Setting[] field502() {
        return field52;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2FA;
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/api/utils/InventoryUtils", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            InventoryUtils.c[n2] = n3;
        }
        return c[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = InventoryUtils.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/api/utils/InventoryUtils" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 0;
            case 1 -> 52;
            case 2 -> 43;
            case 3 -> 53;
            case 4 -> 23;
            case 5 -> 17;
            case 6 -> 4;
            case 7 -> 2;
            case 8 -> 13;
            case 9 -> 14;
            case 10 -> 26;
            case 11 -> 55;
            case 12 -> 36;
            case 13 -> 8;
            case 14 -> 16;
            case 15 -> 40;
            case 16 -> 49;
            case 17 -> 21;
            case 18 -> 48;
            case 19 -> 50;
            case 20 -> 24;
            case 21 -> 35;
            case 22 -> 15;
            case 23 -> 39;
            case 24 -> 28;
            case 25 -> 47;
            case 26 -> 31;
            case 27 -> 56;
            case 28 -> 7;
            case 29 -> 37;
            case 30 -> 29;
            case 31 -> 42;
            case 32 -> 46;
            case 33 -> 11;
            case 34 -> 45;
            case 35 -> 57;
            case 36 -> 10;
            case 37 -> 5;
            case 38 -> 18;
            case 39 -> 54;
            case 40 -> 32;
            case 41 -> 25;
            case 42 -> 62;
            case 43 -> 59;
            case 44 -> 38;
            case 45 -> 34;
            case 46 -> 51;
            case 47 -> 6;
            case 48 -> 63;
            case 49 -> 41;
            case 50 -> 61;
            case 51 -> 33;
            case 52 -> 12;
            case 53 -> 1;
            case 54 -> 3;
            case 55 -> 44;
            case 56 -> 30;
            case 57 -> 22;
            case 58 -> 27;
            case 59 -> 20;
            case 60 -> 60;
            case 61 -> 19;
            case 62 -> 9;
            default -> 58;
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
        InventoryUtils.f[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = e;
        e[0] = "({/\u0001@\u000e4a-]Z\u001a$bfL^\u0012\"g<\u0001S\u000b.'=[[\u00174'\u0001AD\u001e)}']K.3`$\\";
        objectArray[1] = "l?$\u0007R[r7>H\u001a[h=&\u000f\u0013@(\u000e \u0003\u0018Ge?&\u0003";
        objectArray[2] = Boolean.TYPE;
        InventoryUtils.f[2] = "java/lang/Boolean";
        objectArray[3] = Integer.TYPE;
        InventoryUtils.f[3] = "java/lang/Integer";
        objectArray[4] = "\u0004\u007f[|\u0006K\u0004\u007fL \nD\u001e4L>\nQ\u0019E\u001eeR\u001b";
        objectArray[5] = "$>?b#C$>(>/L>u( /Y9\u0004z{w\u0018";
        objectArray[6] = "k(*t8`k(=(4oqc=64zv\u0012mke";
        objectArray[7] = "4\u0001jl_$4\u0001}0S+.J}.S>);)v\u0004";
        objectArray[8] = "</b\u001daI 5`A{]06+P\u007fU63q\u001drL:spGzP sLGvQ\u0006)l_`";
        objectArray[9] = "Oe\u0000*=DDj\u0011e@\\Wm\u0018,";
        objectArray[10] = "iK{\u0015\u0001\u0000wCaZL\u001amIx\u0006]\u0010m^#\u0015[\u001anCnZn\u0001lGd\u0017f\u001bwOj\u0011]";
        objectArray[11] = "+TT'Cy+TC{Ov1\u001fCeOc6n\u0011<\u001f";
        objectArray[12] = "w\u000f\u0005im\u000f|\u0000\u0014&\f\u0001w\u000b\u0010|";
        objectArray[13] = "r{\u0005\u0017\n\u000bna\u0007K\u0010\u001f~bLZ\u0014\u0017xg\u0016\u0017\u0019\u000et'%U\u0017\u001c|e\u0011";
        objectArray[14] = "\u000e\u0010\u0006F\u0017\u0018\u0010\u0018\u001c\t_\u0018\n\u0012\u0004NV\u0003J3\u0019aL\u0003\u0007\u0005\u0019HW";
        objectArray[15] = Void.TYPE;
        InventoryUtils.f[15] = "java/lang/Void";
        objectArray[16] = "4m\u0013Pf\b4m\u0004\fj\u0007.&\u0004\u0012j\u0012)WVH=P";
        objectArray[17] = "IVB9\u0014&IVUe\u0018)S\u001dU{\u0018<Tl\u0007$I{";
        objectArray[18] = "vor!\\Xhghn1Bq~e2\u0013Ys|";
        objectArray[19] = "q\n]NZ\u001eo\u0002G\u0001\u0017\u0004u\b^]\u0006\u000eu\u001f\u0005N\u0000\u0004v\u0002H\u00015\u001ft\u0006BL6\u0004t\u0007NN\u001a";
        objectArray[20] = "o_}!M\u0006o_j}A\tu\u0014jcA\u001cre88\u0012\\";
        objectArray[21] = "n\u0014& \u001bhe\u001b7owkk\u00195 [";
        objectArray[22] = "n\u0013\u0007{U\u001de\u001c\u001642\u001fp\u0017\u0016\u007f\t";
        objectArray[23] = "77]\u000b?p)?GDrj35^\u0018c`3\"\u0005\u000bej0?HDPq2;B\tC`;3Y\u000f\u007ff8";
        objectArray[24] = "\u0019@VJ@\u001f0yJPBC*mZS\tR-~\\\u0016TT6xPV@\u001f\u0011iMLN_%7";
        objectArray[25] = "Hn%r#{Tt'.9oDwl?=gBr6r0~N27(8bT2\u000b2'kIh-.([Su./u?";
        objectArray[26] = "M\b";
        objectArray[27] = "!2L\rk%!2[Qg*;y[Og?<\b\t\u00145y";
        objectArray[28] = "\u0016j\u000e\u0002!\\\u0016j\u0019^-S\f!\u0019@-F\u000bPK\u001b|\u0006";
        objectArray[29] = "\u0013/Vy^\u001b\u0013/A%R\u0014\tdA;R\u0001\u000e\u0015\u0014d\u0005";
        objectArray[30] = "!b\u001f3*C!b\bo&L;)\bq&Y<XZ*v\u0019";
        objectArray[31] = "(t!zG@(t6&KO2?68KZ5Ndb\u001f\u001e";
        objectArray[32] = "`!4q\u0018m~?2#~da8\n$\u0006vs\"6pC!aDcx\u0018zk%qgBe\f";
        objectArray[33] = "\u0014d2iF[\u001bq?f!\u0002\u0014w-sM0B5w-\u0018gCd2z\u0018]\u0019frw!^\u0001b2r\u001d\nD5 \u0014";
        objectArray[34] = "(]%t\fLpV<x|LtP'q+\u001d(\u0004y\u001d\u001e@s\\8$\u001f^-D";
        objectArray[35] = "5cVCJ\u0012&0@\\u\u001426GC2\u0004[hUQ\u001bSa2W\u0011\u0016j5cVCJ\u0012&0@\\u";
        objectArray[36] = "p$\"\u000eCBq:|\u00168\u0015s+ \u0003oD-x\u007fo\u0002\u0014m(}UX\u0016-%";
        objectArray[37] = "gW.\u0017\u0006O?\\7\u001bvD7K(\u0019\u001avd\u000fwOv\u001b%Jt\u0017\u001fH1S:~";
        objectArray[38] = ".]Z/\u0000\n0C\\}f\u0017/Ddz\u001e\u0011=^X.[F/8";
        objectArray[39] = "B9\u0014YI%M,\u0019V.|B*\u000bCBN\u0010hR\u001d.#@)\u0005\u001d\u0014yBi\b$OgMm\u0016FD&\u0012gk";
        objectArray[40] = "?l}t\u0012K:h>`(\u0013l?\rlD5m/D0G\u0005nj~jEEcS~eW\u00149i$g\u0017\u0019\u0000";
        objectArray[41] = "\u0003\u000f\u0005sfK\\Q\u0005o\u0018O^\u0005\u001e}O\u0018\u0000VC\u0011{LFV\b~fJ^\b";
        objectArray[42] = "8e|\u001bI~6|-\ttt2~u\u0016\u001dx\u000bpu\u0006\u0019\u001elax\u0004\u0012\"8$/\u0016t";
        objectArray[43] = "\nm\u001e\u00193\u0007\u0003/K\\KS\u0001}\u0011K\u001c\u0003Y.K'!@\u000b.\r\u001d(\u0002^k";
        objectArray[44] = "NVk{b9E\u00174q\u001f>BTi's\f\u0010\u00166\u007f\u001faPU5)v2DL{@";
        objectArray[45] = "\u001d\u0005\u001a$C\u0013@\u0006Q@\u0013\u0003@Sj<\u0010\u0007&\u0006\u0012=\u0014SK\u0003\u0013qCbJ\u0005\u0013.\u0013\u001dG\u0005R\u007f}[^VT&A\u000f\u001b\u0001F@D\u001aO@M|\u0010_\u0018R+z\u0012\u001dH\u0006\u0011 \u0010]E?";
        objectArray[46] = "EN\u0018Z12@J[N\u000bx\u0017\r!\u001ed|\u0014H\u001bDf<\u0019qHAmf\u001d\u0010Z^7yz";
        objectArray[47] = "kfM>b\u0003b>X8\u001c\u001ci!=ed\u0018=0R+d[d]T0z\u0002c<F/ \u001d\u0004";
        objectArray[48] = "=\u0007tLMr4_aJ3y?@\u0004\u0017KikQkYK*2<";
        objectArray[49] = "y:\u0019\f\u0001S$9Rh[E%xi\u000eAO$|O\u0012N\"+9Q\u0005\u0004L;qK\u0014?\u001b:iW\u000e\u0003O\u007f>Eh\u0006Z+\u007fNTR\u001f|m(QGK=f\u0014\u0005\u0002\u001c/\u0000\u0011\u0010V]$<EU\u0001OBiM\u000eZE#{RTE\"";
        objectArray[50] = "u\u0005\u0000\rh>gJ\\_U0w\u0018_Q\u0002a)D\u0002=6.-E\u0006]$aq\u0017";
        objectArray[51] = "_V\u0001yX\f\u0002UJ\u001d\t\u0010\u0018-Lp\u00036\u0003\u0011VafD]\u0011Y,\u000bA\\]\u000e\u001d_\u0005\r\u0013V!\u000b@Z\u00010$\u001e\u0014\u001b\n\fp[C\tl\nr\u0019\u0013]VPpY\u001ed";
        objectArray[52] = "_{$y\u0019<\u0002xo\u001dI,\u0002-TaJ($&iwN7dx,`N|\t}-,\u0019M\b{-sI2\u0005{l\"'w\u000b>{$\u001d-\t~v\u001d";
        objectArray[53] = "\u000bF2N\r\u0001\u0002\u0004g\u000buU\u0000V=\u001c\"\u0005X\u0004bp\u001fF\n\u0005!J\u0016\u0004_@";
        objectArray[54] = "C$b\f{p^\"zR\tzM5{UeH\u001ax!\r\tvE/~UhdZua2";
        objectArray[55] = "\u000f_8k\u000bK\u0001Fiy6U\u000bG(fqEb\u001a-bIM^Nh5[+\u000f_8k\u000bK\u0001Fiy6";
        objectArray[56] = "\u0016hYK3Y\u0010\u007fNFHY\u0011rRA$kB1\u000f\u001dr<FaMHq\u0006\u001cc\rEH";
        objectArray[57] = "\u0005\u0002I\t\u0006Q\u0000\u0006\n\u001d<\u000fWApMS\u001fT\u0004J\u0017Q_Y=";
        objectArray[58] = "Dz+#\u0001}V5wq<sFgt\u007fk\"\u0018;(\u0013_m\u001c:-sM\"@h";
        objectArray[59] = "hp2re6ng%\u007f\u001e6oj9xr\u0004=-i'\u001eimi7&$3o):\u001f'+ki?#sn<{Y";
        objectArray[60] = "fL~<BLt\u0003\"n\u007fBdQ!`(\u0013:\ry\f\u001c\\>\fxl\u000e\u0013b^";
        objectArray[61] = "A5l@-CD4 \u0017\u001cR\u0015wm),V\u00075|FbVDl\u0011\u0010dG\u0007j-D!\u0010\u0015\f";
        objectArray[62] = "RQ]!\\D\nZD-,O\u0002M[/@}T\b\u0006t\u001c*\u0005WP%WO\u0003@G(,";
        objectArray[63] = "agP\f(klg\u0011]F\u007fj8\u0010\u000b<y\rm\u0010\u001d\u007fyb#\u0010^&\u0014=%\u0017[+{s%T\u0002F.b\"\u0006[|t`b\u000bb";
        objectArray[64] = "\u007f\u0013\"S3]\"\u0010i7cM\"ERK`ID\u0010*Jd\u001d)\u0015+\u00063,}QzHk\u0010)\u0014-Z\r\u0015<@lQ1Ay\u0017~77C;G*\rmA{J\u0013";
        objectArray[65] = "\u0018_m\u0001!0\b\u0017w\u0010\u001a7\t\u001ep\u001d\u001an\t\u0019-\u0001u \tZtl*&\u000e_y\u0003d&M\u0006\u0014\\b!H\u000b{\u0012bb\u0011f";
        objectArray[66] = "=b4H!}b<4T_y`h/F\b.>?w*bwgl;D:|~`";
        objectArray[67] = "Y.L\n\u0002G\u0004-\u0007n\u048d6\rh\f\u001eBN\u001cd\u0014\u0001<_\u0007r\u0018\t]M\u0018(\u0007n";
        objectArray[68] = "BC\f\u0018^\u0005K\u0001Y]&QIS\u0003Jq\u0001\u0011\u0001^&LBC\u0000\u001f\u001cE\u0000\u0016E";
        objectArray[69] = "\\5oE%bY1,Q\u001f2\u0005a,Vz>\u0005v\u001f]s\u001c\u000evV\u0001p,\r3l[rl\u0000\n";
        objectArray[70] = "()4\u0007+\u000e!kaBSZ#9;U\u0004\n{jn99I)j'\u00030\u000b|/";
        objectArray[71] = "&M^'\u0019u/\u000f\u000bba!-]Qu6qu\u000f\u000f\u0019\u000b2'\u000eM#\u0002prK";
        objectArray[72] = "]n`3tYT,5v\f\rV~oa[]\u000e,7\rf\u001e\\-s7o\\\th";
        objectArray[73] = "\"\u0011xO=m1BnP\u0002t*\\JKfh! .M}{u\u001atO=vL";
        objectArray[74] = "5e(u\u0017mfq1;~abf5.\u0012S4#hvB\u00044j1+\u0018a`a1-~=ws*/Bi2$8I";
        objectArray[75] = "qUg%WE,V,A\u0007U,\u0003\u0017=\u0004Q\n\b*+\u0000NJVo<\u0000\u0005'SnpW4p\u0000)/P\u000e*\u0002i\"i";
        objectArray[76] = ">H2}L\u0015m\\+3%\u0019iK/&I+;\u0006s~%FkH!x\u001f\u001ci\b,A";
        objectArray[77] = "8T\f\u001e|Lk@\u0015P\u0015@oW\u0011Eyr=\u001aI\u0013\u0015\u001erO\u0013DpJyO\u0015\"";
        objectArray[78] = "dIF\n\u007f\u0019:UC\u0002NR_I\\\u0018%\u001eA_EH(\u0013x\u001aX\u0005(\u0013oLT\n2R{QG\u0000\"RiPA\u00052\u000f({D\u0019/\u0006a[[\u0018\u0015\u001acJ=\u0005.C}LQ\u001ctBd";
        objectArray[79] = "\u007fB$\u001c:\u0014/J6\u0010P\u04ccAL{\u001d5\r(\u0016s\u0004(k";
        objectArray[80] = ")fS\u001dG!qmJ\u00117!ukQ\u0018`p(7\u0005tZ k{RHU5ft";
        objectArray[81] = "m%\nF1\u00170&A\"`\u000b*DVFb\r*rWbh\u001a<vAyk\u0001*\u001f\u0001Mp\bo%[O0\u0005V";
        objectArray[82] = "7M=\u0014\u0012QoF$\u0018bZgQ;\u001a\u000eh4\u0015gBb\u0005uPg\u0014\u000bVaI)}";
        objectArray[83] = "vb0$}\u0007%v)j\u0014\u000b!a-\u007fx9s,s \u0014W4t2~(\u0003q# \u0018";
        objectArray[84] = "3K\u00141i$:\tAt\u0011y#Z\u001eixzY\f\u0010p\u007f'cV\u00120r\u001e";
        objectArray[85] = "1\u001e\u0004ck\r,\u0018\u001c=\u0019\u0007?\u000f\u001d:u5hBEc\u0019X=\f\u0013d#\u0002?L\u001e]#\r-\u001dDgy\u000fm\u0010}gv\u001d<JG=t]1s\u001e-\"Ro\u0013\fb~\u0000R\u0017\u000f< \u0004,MG\"eb;\u0016\u001b8~\u0003)\tA'\u0019";
        objectArray[86] = "J\ftE-/\u0017\u000f?!z^NM/\u001b+=\u0018\n{Y\u0013a\n\\\u007f\u0019p7M\b=!";
        objectArray[87] = "\nGQO5e\fPFBNe\r]ZE\"W^\u0018\u0006\u0013p\u0000ZNELw:\u0000L\u0005ANi\u0005G_E/{\u001a\u001d@\"";
        Object[] objectArray2 = objectArray;
        objectArray[88] = "-HalaX{\u000egj\u0011Tww`dnSb\u001d?:nO";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = InventoryUtils.e(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                InventoryUtils.e[n] = clazz = Class.forName(f[n]);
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
        Field field = InventoryUtils.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = InventoryUtils.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = InventoryUtils.e(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = InventoryUtils.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = InventoryUtils.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = InventoryUtils.c(clazz3, string2, clazz2)) != null) {
                    InventoryUtils.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = InventoryUtils.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        InventoryUtils.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = InventoryUtils.f(885518105946353L, 0L);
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
        Method method = InventoryUtils.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = InventoryUtils.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = InventoryUtils.e(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = InventoryUtils.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = InventoryUtils.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = InventoryUtils.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        InventoryUtils.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = InventoryUtils.f(885518105946353L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = InventoryUtils.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        InventoryUtils.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = InventoryUtils.f(885518105946353L, 0L);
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
            if (c == '\u00a4' || c == '\u00ca' || c == '\u00f9' || c == '\u00aa') {
                field = InventoryUtils.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ca' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = InventoryUtils.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = InventoryUtils.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/utils/InventoryUtils" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(InventoryUtils.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(InventoryUtils.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

