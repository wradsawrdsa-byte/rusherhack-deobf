/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.IdentifierException
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.inventory.ClickType
 *  net.minecraft.world.inventory.InventoryMenu
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.client.multiplayer.MultiPlayerGameMode
 *  net.minecraft.client.player.LocalPlayer
 */
package org.rusherhack.client.api.utils;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;
import java.util.function.Predicate;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.utils.InventoryUtils$1;
import org.rusherhack.client.api.utils.ItemUtils;

/*
 * Exception performing whole class InventoryUtils ignored.
 */
public final class InventoryUtils
implements Globals {
    private static final Map d = new HashMap(13);

    /*
     * Exception decompiling
     */
    private static /* synthetic */ Boolean lambda$findItemHotbar$3(Predicate var0, Comparator var1, AtomicInteger var2, AtomicReference var3, Integer var4, ItemStack var5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl89 : ICONST_0 - null : trying to set 4 previously set to 7
         *     at org.benf.cfr.reader.bytecode.InventoryUtils.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.InventoryUtils.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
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
    public static int findItem(Predicate<ItemStack> var0, Comparator<ItemStack> var1, boolean var2, boolean var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl62 : NEW - null : trying to set 2 previously set to 4
         *     at org.benf.cfr.reader.bytecode.InventoryUtils.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.InventoryUtils.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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
    private static /* synthetic */ Boolean lambda$getStackCount$6(Predicate var0, AtomicInteger var1, Integer var2, ItemStack var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl24 : ICONST_0 - null : trying to set 1 previously set to 2
         *     at org.benf.cfr.reader.bytecode.InventoryUtils.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.InventoryUtils.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private static /* synthetic */ boolean lambda$findItem$0(Item class_17922, ItemStack class_17992) {
        Item class_17923 = class_17922;
        class_17922 = class_17992;
        class_17992 = class_17923;
        Item class_17924 = class_17922;
        return ItemStack.a((Item)((Item)class_17992));
    }

    /*
     * Exception decompiling
     */
    public static void swapSlots(int var0, int var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl56 : INVOKESTATIC - null : trying to set 1 previously set to 2
         *     at org.benf.cfr.reader.bytecode.InventoryUtils.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.InventoryUtils.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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
     */
    public static EquipmentSlot getEquipmentSlot(int n) {
        switch (n) {
            case 45: {
                return EquipmentSlot.OFFHAND;
            }
            case 5: {
                return EquipmentSlot.HEAD;
            }
            case 6: {
                return EquipmentSlot.CHEST;
            }
            case 7: {
                return EquipmentSlot.LEGS;
            }
            case 8: {
                return EquipmentSlot.FEET;
            }
        }
        return EquipmentSlot.MAINHAND;
    }

    public static boolean isInventoryFull() {
        String string = ItemUtils.member_04AF();
        boolean bl = 3 ^ 3;
        boolean bl2 = 5 >> 3;
        if (InventoryUtils.findItem(ItemStack::isEmpty, bl2, bl) == -1) {
            return (4 ^ 5) != 0;
        }
        return false;
    }

    public static int findItemHotbar(Item class_17922) {
        return InventoryUtils.findItemHotbar((ItemStack object) -> InventoryUtils.lambda$findItemHotbar$2(class_17922, (ItemStack)object));
    }

    /*
     * Exception decompiling
     */
    public static void loopInventory(BiFunction<Integer, ItemStack, Boolean> var0, boolean var1, boolean var2, boolean var3, boolean var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl154 : ILOAD - null : trying to set 5 previously set to 1
         *     at org.benf.cfr.reader.bytecode.InventoryUtils.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.InventoryUtils.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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

    public static int findItemHotbar(Predicate<ItemStack> object, Comparator<ItemStack> comparator) {
        Object predicate;
        String string = ItemUtils.member_04AF();
        Object object2 = predicate = object;
        LocalPlayer class_7462 = Globals.mc.player;
        if (Predicate.test(LocalPlayer.getMainHandItem())) {
            return InventoryUtils.getSelectedHotbarSlot();
        }
        AtomicReference atomicReference = new AtomicReference();
        object = new AtomicInteger(-1);
        AtomicReference atomicReference2 = atomicReference;
        Object object22 = object;
        Comparator<ItemStack> comparator2 = comparator;
        Object predicate3 = predicate;
        boolean bl = 3 ^ 3;
        boolean bl2 = 3 & 5;
        boolean bl3 = bl;
        boolean bl4 = bl;
        InventoryUtils.loopInventory((arg_0, arg_1) -> InventoryUtils.lambda$wrap$2((Predicate)predicate3, comparator2, (AtomicInteger)object22, atomicReference2, arg_0, arg_1), bl4, bl3, bl2, bl);
        Object object3 = object;
        return AtomicInteger.get();
    }

    private static /* synthetic */ boolean lambda$findItemHotbar$2(Item class_17922, ItemStack class_17992) {
        Item class_17923 = class_17922;
        class_17922 = class_17992;
        class_17992 = class_17923;
        Item class_17924 = class_17922;
        return ItemStack.getItem().equals(class_17992);
    }

    public static int getItemCount(Item class_17922, boolean bl, boolean bl2) {
        Item class_17923;
        boolean bl3 = bl2;
        Item class_17924 = class_17923 = class_17922;
        boolean bl4 = bl3;
        boolean bl5 = bl;
        return InventoryUtils.getItemCount((ItemStack object) -> InventoryUtils.lambda$getItemCount$4(class_17924, (ItemStack)object), bl5, bl4);
    }

    public static void clickSlot(int n, boolean bl) {
        String string = ItemUtils.member_04AF();
        int n2 = n;
        n = bl ? 1 : 0;
        int n3 = n2;
        if (Globals.mc.player == null || Globals.mc.gameMode == null) {
            return;
        }
        MultiPlayerGameMode class_6362 = Globals.mc.gameMode;
        LocalPlayer class_7462 = Globals.mc.player;
        MultiPlayerGameMode.handleInventoryMouseClick((int)Globals.mc.player.containerMenu.containerId, (int)n3, (int)(5 >> 3), (ClickType)(n != 0 ? ClickType.QUICK_MOVE : ClickType.PICKUP), (Player)((Player)class_7462));
        MultiPlayerGameMode class_6363 = Globals.mc.gameMode;
        MultiPlayerGameMode.tick();
    }

    public static boolean isInventoryEmpty() {
        AtomicBoolean atomicBoolean;
        AtomicBoolean atomicBoolean2 = atomicBoolean = new AtomicBoolean((4 ^ 5) != 0);
        boolean bl = 3 & 4;
        boolean bl2 = 3 >> 1;
        boolean bl3 = 2 & 5;
        boolean bl4 = bl2;
        InventoryUtils.loopInventory((object, object2) -> InventoryUtils.lambda$isInventoryEmpty$7(atomicBoolean2, (Integer)object, (ItemStack)object2), bl4, bl3, bl2, bl);
        AtomicBoolean atomicBoolean3 = atomicBoolean;
        return AtomicBoolean.get();
    }

    private static /* synthetic */ Boolean lambda$isInventoryEmpty$7(AtomicBoolean atomicBoolean, Integer n, ItemStack object) {
        String string = ItemUtils.member_04AF();
        AtomicBoolean atomicBoolean2 = atomicBoolean;
        atomicBoolean = object;
        object = atomicBoolean2;
        AtomicBoolean atomicBoolean3 = atomicBoolean;
        if (!ItemStack.isEmpty()) {
            int n2 = 5 >> 2;
            AtomicBoolean.set(3 >> 2);
            return (boolean)object;
        }
        return false;
    }

    public static int findItemHotbar(Predicate<ItemStack> predicate) {
        Object var7_1 = null;
        return InventoryUtils.findItemHotbar(predicate, var7_1);
    }

    public static int findItem(Item class_17922, boolean bl, boolean bl2) {
        Item class_17923;
        boolean bl3 = bl2;
        Item class_17924 = class_17923 = class_17922;
        boolean bl4 = bl3;
        boolean bl5 = bl;
        return InventoryUtils.findItem((ItemStack object) -> InventoryUtils.lambda$findItem$0(class_17924, (ItemStack)object), bl5, bl4);
    }

    public static int getItemCount(Predicate<ItemStack> object, boolean bl, boolean bl2) {
        boolean bl3;
        boolean bl4;
        Object predicate = object;
        object = new AtomicInteger(5 >> 3);
        String string = ItemUtils.member_04AF();
        Object object2 = object;
        Object predicate2 = predicate;
        BiFunction<Object, Object, Boolean> biFunction = (arg_0, arg_1) -> InventoryUtils.lambda$wrap$6((Predicate)predicate2, (AtomicInteger)object2, arg_0, arg_1);
        if (!bl) {
            boolean bl3_2 = 4 ^ 5;
            bl3 = bl2;
        } else {
            boolean bl3_3 = false;
            bl3 = bl2;
        }
        boolean bl5 = 3 >> 2;
        boolean bl6 = true;
        boolean bl7 = bl3;
        boolean bl8 = bl4;
        InventoryUtils.loopInventory(biFunction, bl8, bl7, bl6, bl5);
        Object object3 = object;
        return AtomicInteger.get();
    }

    public static int getSelectedHotbarSlot() {
        LocalPlayer class_7462 = Globals.mc.player;
        Inventory class_16612 = LocalPlayer.getInventory();
        return Inventory.getSelectedSlot();
    }

    private static /* synthetic */ boolean lambda$getItemCount$4(Item class_17922, ItemStack class_17992) {
        Item class_17923 = class_17922;
        class_17922 = class_17992;
        class_17992 = class_17923;
        Item class_17924 = class_17922;
        return ItemStack.getItem().equals(class_17992);
    }

    public static int getStackCount(Predicate<ItemStack> object, boolean bl, boolean bl2) {
        boolean bl3;
        boolean bl4;
        Object predicate = object;
        object = new AtomicInteger(3 & 4);
        String string = ItemUtils.member_04AF();
        Object object2 = object;
        Object predicate2 = predicate;
        BiFunction<Object, Object, Boolean> biFunction = (arg_0, arg_1) -> InventoryUtils.lambda$wrap$7((Predicate)predicate2, (AtomicInteger)object2, arg_0, arg_1);
        if (!bl) {
            boolean bl3_2 = 3 >> 1;
            bl3 = bl2;
        } else {
            boolean bl3_3 = false;
            bl3 = bl2;
        }
        boolean bl5 = 3 & 4;
        boolean bl6 = true;
        boolean bl7 = bl3;
        boolean bl8 = bl4;
        InventoryUtils.loopInventory(biFunction, bl8, bl7, bl6, bl5);
        Object object3 = object;
        return AtomicInteger.get();
    }

    public static void setHotbarSlot(int n) {
        LocalPlayer class_7462 = Globals.mc.player;
        Inventory class_16612 = LocalPlayer.getInventory();
        Inventory.setSelectedSlot((int)n);
    }

    /*
     * Exception decompiling
     */
    private static /* synthetic */ Boolean lambda$getItemCount$5(Predicate var0, AtomicInteger var1, Integer var2, ItemStack var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl26 : ICONST_0 - null : trying to set 1 previously set to 3
         *     at org.benf.cfr.reader.bytecode.InventoryUtils.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.InventoryUtils.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static int findItem(Predicate<ItemStack> predicate, boolean bl, boolean bl2) {
        boolean bl3 = bl2;
        Predicate<ItemStack> predicate2 = predicate;
        boolean bl4 = bl3;
        boolean bl5 = bl;
        Object var11_7 = null;
        return InventoryUtils.findItem(predicate2, var11_7, bl5, bl4);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static int hotbarToInvSlot(int n) {
        String string = ItemUtils.member_04AF();
        if (n == 40) {
            return 45;
        }
        if (Inventory.isHotbarSlot((int)n)) {
            return n + 36;
        }
        switch (n) {
            case 36: {
                return 8;
            }
            case 37: {
                return 7;
            }
            case 38: {
                return 6;
            }
            case 39: {
                return 5;
            }
        }
        return n;
    }

    public static int getInventorySlot(EquipmentSlot class_13042) {
        String string = ItemUtils.member_04AF();
        int[] nArray = InventoryUtils$1.$SwitchMap$net$minecraft$world$entity$EquipmentSlot;
        switch (class_13042[EquipmentSlot.ordinal()]) {
            case 1: {
                int n = InventoryUtils.getSelectedHotbarSlot();
                while (false) {
                }
                return n + 36;
            }
            case 2: {
                return 45;
            }
            case 3: {
                return 5;
            }
            case 4: {
                return 6;
            }
            case 5: {
                return 7;
            }
            case 6: {
                return 8;
            }
        }
        return -1;
    }

    /*
     * Exception decompiling
     */
    private static /* synthetic */ Boolean lambda$findItem$1(Predicate var0, Comparator var1, AtomicInteger var2, AtomicReference var3, Integer var4, ItemStack var5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl79 : ICONST_0 - null : trying to set 4 previously set to 7
         *     at org.benf.cfr.reader.bytecode.InventoryUtils.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.InventoryUtils.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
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
     */
    public static int invToHotbarSlot(int n) {
        String string = ItemUtils.member_04AF();
        if (n == 45) {
            return 40;
        }
        if (InventoryMenu.isHotbarSlot((int)n)) {
            return n % 9;
        }
        switch (n) {
            case 8: {
                return 36;
            }
            case 7: {
                return 37;
            }
            case 6: {
                return 38;
            }
            case 5: {
                return 39;
            }
        }
        return n;
    }

    private static IdentifierException keyCodec(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static /* synthetic */ Boolean lambda$wrap$0(Predicate predicate, Comparator comparator, AtomicInteger atomicInteger, AtomicReference atomicReference, Object object, Object object2) {
        return InventoryUtils.lambda$findItem$1(predicate, comparator, atomicInteger, atomicReference, (Integer)object, (ItemStack)object2);
    }

    private static /* synthetic */ Boolean lambda$wrap$2(Predicate predicate, Comparator comparator, AtomicInteger atomicInteger, AtomicReference atomicReference, Object object, Object object2) {
        return InventoryUtils.lambda$findItemHotbar$3(predicate, comparator, atomicInteger, atomicReference, (Integer)object, (ItemStack)object2);
    }

    private static /* synthetic */ Boolean lambda$wrap$6(Predicate predicate, AtomicInteger atomicInteger, Object object, Object object2) {
        return InventoryUtils.lambda$getItemCount$5(predicate, atomicInteger, (Integer)object, (ItemStack)object2);
    }

    private static /* synthetic */ Boolean lambda$wrap$7(Predicate predicate, AtomicInteger atomicInteger, Object object, Object object2) {
        return InventoryUtils.lambda$getStackCount$6(predicate, atomicInteger, (Integer)object, (ItemStack)object2);
    }
}

