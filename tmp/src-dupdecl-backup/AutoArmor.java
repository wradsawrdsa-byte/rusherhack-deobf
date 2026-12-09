/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.AtomicDouble
 */
package org.rusherhack.client.impl;

import com.google.common.util.concurrent.AtomicDouble;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1893;
import net.minecraft.class_2653;
import net.minecraft.class_465;
import net.minecraft.class_4836;
import net.minecraft.class_490;
import org.rusherhack.client.GlobalsImpl14;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.AutoEXP;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.invoke34;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class AutoArmor
extends ToggleableModule {
    private final BooleanSetting field533;
    private final BooleanSetting field584;
    public static AutoArmor field96;
    private final BooleanSetting method16;
    private final NumberSetting<Integer> E;
    private boolean field144;
    private final BooleanSetting field499;
    private class_1304 field460;
    private final BooleanSetting string37;
    private final Queue<Integer> string35;
    private final WeakHashMap<Integer, Long> decode4;
    private final BooleanSetting field469;
    private final BooleanSetting field520;
    private final Timer invoke77;
    private final NumberSetting<Integer> invoke79;
    private final NumberSetting<Double> field399;
    private final BooleanSetting field385;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final long j;
    private static final Object[] k;
    private static final String[] l;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean method35(int n, class_1799 object, class_1304 class_13042, double d, AtomicInteger atomicInteger, AtomicReference<class_1799> atomicReference, AtomicDouble atomicDouble) {
        Object object2;
        double d2;
        int[] nArray;
        block87: {
            long l;
            block88: {
                block89: {
                    block90: {
                        Object object3;
                        block93: {
                            block91: {
                                block85: {
                                    block86: {
                                        block83: {
                                            block84: {
                                                Object object4;
                                                block82: {
                                                    block81: {
                                                        Object object5;
                                                        block80: {
                                                            block78: {
                                                                block76: {
                                                                    Object object6;
                                                                    block75: {
                                                                        l = a ^ 0x5737583785DDL;
                                                                        nArray = AutoTotem.field156();
                                                                        AutoArmor module_4E234A = object7;
                                                                        Object object7 = object;
                                                                        object = module_4E234A;
                                                                        try {
                                                                            object6 = object7;
                                                                            if (nArray != null) break block75;
                                                                            if (object6 == null) return false;
                                                                        }
                                                                        catch (MatchException matchException) {
                                                                            throw AutoArmor.a(matchException);
                                                                        }
                                                                        object6 = object7;
                                                                    }
                                                                    try {
                                                                        try {
                                                                            object5 = object6.color;
                                                                            if (nArray != null) break block76;
                                                                            if (object5 != false) {
                                                                                return false;
                                                                            }
                                                                        }
                                                                        catch (MatchException matchException) {
                                                                            throw AutoArmor.a(matchException);
                                                                        }
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw AutoArmor.a(matchException);
                                                                    }
                                                                    object5 = AutoArmor.e("B", (Object)object7, (Object)class_13042, (long)7184117702124316376L, (long)l);
                                                                }
                                                                try {
                                                                    try {
                                                                        if (nArray != null) break block78;
                                                                        if (object5 == false) {
                                                                            return (2 & 5) != 0;
                                                                        }
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw AutoArmor.a(matchException);
                                                                    }
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw AutoArmor.a(matchException);
                                                                }
                                                                object5 = (Boolean)((AutoArmor)object).string37.getValue();
                                                            }
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (nArray != null) break block80;
                                                                        if (object5 != false) break block81;
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw AutoArmor.a(matchException);
                                                                    }
                                                                    object4 = object7;
                                                                    if (nArray != null) break block82;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw AutoArmor.a(matchException);
                                                                }
                                                                object5 = AutoArmor.e("B", (Object)object4, (long)7172651733742997699L, (long)l);
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw AutoArmor.a(matchException);
                                                            }
                                                        }
                                                        try {
                                                            if (object5 != false) {
                                                                return (3 ^ 3) != 0;
                                                            }
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw AutoArmor.a(matchException);
                                                        }
                                                    }
                                                    object4 = object7;
                                                }
                                                d2 = (double)AutoArmor.e("B", (Object)object4, (long)7169976530294437432L, (long)l);
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                object2 = (Boolean)((AutoArmor)object).field469.getValue();
                                                                if (nArray != null) break block83;
                                                                if (object2 == false) break block84;
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw AutoArmor.a(matchException);
                                                            }
                                                            double d3 = d2 - (double)((Integer)((AutoArmor)object).E.getValue()).intValue() / 100.0;
                                                            object2 = d3 == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1);
                                                            if (nArray != null) break block83;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw AutoArmor.a(matchException);
                                                        }
                                                        if (object2 < 0) {
                                                            return 5 >> 3 != 0;
                                                        }
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw AutoArmor.a(matchException);
                                                    }
                                                }
                                                catch (MatchException matchException) {
                                                    throw AutoArmor.a(matchException);
                                                }
                                            }
                                            object2 = (Boolean)((AutoArmor)object).method16.getValue();
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (nArray != null) break block85;
                                                        if (object2 != false) break block86;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw AutoArmor.a(matchException);
                                                    }
                                                    object2 = AutoArmor.e("B", (Object)object7, (long)7170937326524194170L, (long)l);
                                                    if (nArray != null) break block85;
                                                }
                                                catch (MatchException matchException) {
                                                    throw AutoArmor.a(matchException);
                                                }
                                                if (object2 != 0) {
                                                    return (2 & 5) != 0;
                                                }
                                            }
                                            catch (MatchException matchException) {
                                                throw AutoArmor.a(matchException);
                                            }
                                        }
                                        catch (MatchException matchException) {
                                            throw AutoArmor.a(matchException);
                                        }
                                    }
                                    object2 = (Boolean)((AutoArmor)object).field584.getValue();
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (nArray != null) break block87;
                                                    if (object2 == false) break block88;
                                                }
                                                catch (MatchException matchException) {
                                                    throw AutoArmor.a(matchException);
                                                }
                                                object2 = class_13042.equals(class_1304.field_6174);
                                                if (nArray != null) break block87;
                                            }
                                            catch (MatchException matchException) {
                                                throw AutoArmor.a(matchException);
                                            }
                                            if (object2 == 0) break block88;
                                        }
                                        catch (MatchException matchException) {
                                            throw AutoArmor.a(matchException);
                                        }
                                        object2 = AutoArmor.e("B", (Object)object7, (long)7184043596824903292L, (long)l);
                                        if (nArray != null) break block89;
                                    }
                                    catch (MatchException matchException) {
                                        throw AutoArmor.a(matchException);
                                    }
                                    if (object2 == 0) break block90;
                                }
                                catch (MatchException matchException) {
                                    throw AutoArmor.a(matchException);
                                }
                                d2 = (5 >> 2) + AutoArmor.e("B", class_1893.field_9119, (Object)object7, (long)7183580299130911661L, (long)l);
                                try {
                                    double d4;
                                    block92: {
                                        try {
                                            try {
                                                object3 = AutoArmor.e("B", (Object)atomicReference.get(), (long)7184043596824903292L, (long)l);
                                                if (nArray != null) break block91;
                                                if (object3 != false) break block92;
                                            }
                                            catch (MatchException matchException) {
                                                throw AutoArmor.a(matchException);
                                            }
                                            atomicInteger.set(n);
                                            atomicReference.set((class_1799)object7);
                                            atomicDouble.set(d2);
                                            if (nArray == null) break block93;
                                        }
                                        catch (MatchException matchException) {
                                            throw AutoArmor.a(matchException);
                                        }
                                    }
                                    object3 = (d4 = d2 - atomicDouble.get()) == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                                }
                                catch (MatchException matchException) {
                                    throw AutoArmor.a(matchException);
                                }
                            }
                            try {
                                try {
                                    if (nArray != null) return (boolean)object3;
                                    if (object3 <= 0) break block93;
                                }
                                catch (MatchException matchException) {
                                    throw AutoArmor.a(matchException);
                                }
                                atomicInteger.set(n);
                                atomicReference.set((class_1799)object7);
                                atomicDouble.set(d2);
                            }
                            catch (MatchException matchException) {
                                throw AutoArmor.a(matchException);
                            }
                        }
                        object3 = false;
                        return (boolean)object3;
                    }
                    object2 = AutoArmor.e("B", (Object)atomicReference.get(), (long)7184043596824903292L, (long)l);
                }
                try {
                    try {
                        try {
                            try {
                                boolean bl;
                                try {
                                    try {
                                        if (nArray != null) break block87;
                                        if (object2 == 0) break block88;
                                    }
                                    catch (MatchException matchException) {
                                        throw AutoArmor.a(matchException);
                                    }
                                    bl = (Boolean)((AutoArmor)object).field469.getValue();
                                    if (nArray != null) return bl;
                                }
                                catch (MatchException matchException) {
                                    throw AutoArmor.a(matchException);
                                }
                                if (!bl) return false;
                            }
                            catch (MatchException matchException) {
                                throw AutoArmor.a(matchException);
                            }
                            double d5 = d - (double)((Integer)((AutoArmor)object).E.getValue()).intValue() / 100.0;
                            object2 = d5 == 0.0 ? 0 : (d5 > 0.0 ? 1 : -1);
                            if (nArray != null) break block87;
                        }
                        catch (MatchException matchException) {
                            throw AutoArmor.a(matchException);
                        }
                        if (object2 <= 0) break block88;
                        return false;
                    }
                    catch (MatchException matchException) {
                        throw AutoArmor.a(matchException);
                    }
                }
                catch (MatchException matchException) {
                    throw AutoArmor.a(matchException);
                }
            }
            reference v40 = AutoArmor.e("\u00ff", (Object)object, (Object)object7, (Object)class_13042, (long)7173156124053544123L, (long)l);
            d2 = (double)v40;
            reference tmp3 = v40 - atomicDouble.get();
            object2 = tmp3 == 0 ? 0 : (tmp3 > 0 ? 1 : -1);
        }
        try {
            try {
                if (nArray != null) return (boolean)object2;
                if (object2 <= 0) return 0 != 0;
            }
            catch (MatchException matchException) {
                throw AutoArmor.a(matchException);
            }
            atomicInteger.set(n);
            atomicReference.set((class_1799)object7);
            atomicDouble.set(d2);
            return 0 != 0;
        }
        catch (MatchException matchException) {
            throw AutoArmor.a(matchException);
        }
    }

    private /* synthetic */ Boolean lambda$findArmorSlot$1(class_1304 class_13042, double d, AtomicInteger atomicInteger, AtomicReference atomicReference, AtomicDouble atomicDouble, Integer n, class_1799 object) {
        long l = a ^ 0x74DC88F0B3C2L;
        AutoArmor module_4E234A = object2;
        Object object2 = object;
        object = module_4E234A;
        return ((AutoArmor)object).method35(n, (class_1799)object2, class_13042, d, atomicInteger, atomicReference, (AtomicDouble)((class_1799)((Object)((class_1304)((Object)((AtomicInteger)((Object)((AtomicReference)atomicDouble))))))));
    }

    /*
     * Exception decompiling
     */
    private double method54(class_1799 var1_1, class_1304 var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: CONTINUE without a while class org.benf.cfr.reader.bytecode.analysis.parse.statement.AssignmentSimple
         *     at org.benf.cfr.reader.bytecode.analysis.parse.statement.GotoStatement.getTargetStartBlock(GotoStatement.java:102)
         *     at org.benf.cfr.reader.bytecode.analysis.parse.statement.GotoStatement.getStructuredStatement(GotoStatement.java:116)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.getStructuredStatementPlaceHolder(Op03SimpleStatement.java:550)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:727)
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
    @Subscribe
    private void field439(EventUpdate object2) {
        int n;
        class_1799 class_17992;
        long l;
        block132: {
            int[] nArray;
            block130: {
                block128: {
                    int n2;
                    block129: {
                        class_1799 class_17993;
                        block126: {
                            block124: {
                                block125: {
                                    block122: {
                                        class_1799 class_17994;
                                        block120: {
                                            block121: {
                                                int n3;
                                                block118: {
                                                    int n4;
                                                    block116: {
                                                        block117: {
                                                            block115: {
                                                                block113: {
                                                                    int n5;
                                                                    block114: {
                                                                        block112: {
                                                                            int n6;
                                                                            block110: {
                                                                                block111: {
                                                                                    block108: {
                                                                                        block109: {
                                                                                            int n7;
                                                                                            block106: {
                                                                                                block107: {
                                                                                                    boolean bl;
                                                                                                    block105: {
                                                                                                        l = a ^ 0x24AB56AB7939L;
                                                                                                        nArray = AutoTotem.field156();
                                                                                                        AutoArmor module_4E234A = object3;
                                                                                                        Object object3 = object2;
                                                                                                        object2 = module_4E234A;
                                                                                                        try {
                                                                                                            try {
                                                                                                                bl = AutoTotem.field318.field305();
                                                                                                                if (nArray != null) break block105;
                                                                                                                if (bl) return;
                                                                                                            }
                                                                                                            catch (MatchException matchException) {
                                                                                                                throw AutoArmor.a(matchException);
                                                                                                            }
                                                                                                            bl = AutoEXP.field219.field330;
                                                                                                        }
                                                                                                        catch (MatchException matchException) {
                                                                                                            throw AutoArmor.a(matchException);
                                                                                                        }
                                                                                                    }
                                                                                                    if (bl) {
                                                                                                        return;
                                                                                                    }
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    Object object5 = object2;
                                                                                                                    object5 = object5;
                                                                                                                    n7 = ((Boolean)((AutoArmor)object4).field520.getValue()).booleanValue();
                                                                                                                    if (nArray != null) break block106;
                                                                                                                    if (n7 == 0) break block107;
                                                                                                                }
                                                                                                                catch (MatchException matchException) {
                                                                                                                    throw AutoArmor.a(matchException);
                                                                                                                }
                                                                                                                n7 = WorldUtils.getEntities(object -> {
                                                                                                                    int n;
                                                                                                                    block15: {
                                                                                                                        block16: {
                                                                                                                            Object object2;
                                                                                                                            long l = a ^ 0x168296E32E8BL;
                                                                                                                            int[] nArray = AutoTotem.field156();
                                                                                                                            AutoArmor module_4E234A = object2;
                                                                                                                            object2 = object;
                                                                                                                            object = module_4E234A;
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    n = object2 instanceof class_4836;
                                                                                                                                                    if (nArray != null) break block15;
                                                                                                                                                    if (n != 0) {
                                                                                                                                                    }
                                                                                                                                                    break block16;
                                                                                                                                                }
                                                                                                                                                catch (MatchException matchException) {
                                                                                                                                                    throw AutoArmor.a(matchException);
                                                                                                                                                }
                                                                                                                                                n = ((class_4836)object2).method_6109();
                                                                                                                                                if (nArray != null) break block15;
                                                                                                                                            }
                                                                                                                                            catch (MatchException matchException) {
                                                                                                                                                throw AutoArmor.a(matchException);
                                                                                                                                            }
                                                                                                                                            if (n == 0) {
                                                                                                                                            }
                                                                                                                                            break block16;
                                                                                                                                        }
                                                                                                                                        catch (MatchException matchException) {
                                                                                                                                            throw AutoArmor.a(matchException);
                                                                                                                                        }
                                                                                                                                        double d = (double)Globals.mc.field_1724.method_5739((class_1297)object2) - (Double)((AutoArmor)object).field399.getValue();
                                                                                                                                        n = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
                                                                                                                                        if (nArray != null) break block15;
                                                                                                                                    }
                                                                                                                                    catch (MatchException matchException) {
                                                                                                                                        throw AutoArmor.a(matchException);
                                                                                                                                    }
                                                                                                                                    if (n <= 0) {
                                                                                                                                    }
                                                                                                                                    break block16;
                                                                                                                                }
                                                                                                                                catch (MatchException matchException) {
                                                                                                                                    throw AutoArmor.a(matchException);
                                                                                                                                }
                                                                                                                                return (2 ^ 3) != 0;
                                                                                                                            }
                                                                                                                            catch (MatchException matchException) {
                                                                                                                                throw AutoArmor.a(matchException);
                                                                                                                            }
                                                                                                                        }
                                                                                                                        n = 0;
                                                                                                                    }
                                                                                                                    return n != 0;
                                                                                                                }).isEmpty();
                                                                                                                if (nArray != null) break block106;
                                                                                                            }
                                                                                                            catch (MatchException matchException) {
                                                                                                                throw AutoArmor.a(matchException);
                                                                                                            }
                                                                                                            if (n7 != 0) break block107;
                                                                                                        }
                                                                                                        catch (MatchException matchException) {
                                                                                                            throw AutoArmor.a(matchException);
                                                                                                        }
                                                                                                        n7 = 3 & 5;
                                                                                                        break block106;
                                                                                                    }
                                                                                                    catch (MatchException matchException) {
                                                                                                        throw AutoArmor.a(matchException);
                                                                                                    }
                                                                                                }
                                                                                                n7 = 0;
                                                                                            }
                                                                                            try {
                                                                                                try {
                                                                                                    ((AutoArmor)object5).field144 = (n7) != 0;
                                                                                                    n6 = ((AutoArmor)object2).field144;
                                                                                                    if (nArray != null) break block108;
                                                                                                    if (n6 != 0) break block109;
                                                                                                }
                                                                                                catch (MatchException matchException) {
                                                                                                    throw AutoArmor.a(matchException);
                                                                                                }
                                                                                                ((AutoArmor)object2).field460 = null;
                                                                                            }
                                                                                            catch (MatchException matchException) {
                                                                                                throw AutoArmor.a(matchException);
                                                                                            }
                                                                                        }
                                                                                        n6 = ((AutoArmor)object2).string35.isEmpty() ? 1 : 0;
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            if (nArray != null) break block110;
                                                                                            if (n6 != 0) break block111;
                                                                                        }
                                                                                        catch (MatchException matchException) {
                                                                                            throw AutoArmor.a(matchException);
                                                                                        }
                                                                                        n6 = 3 & 5;
                                                                                        break block110;
                                                                                    }
                                                                                    catch (MatchException matchException) {
                                                                                        throw AutoArmor.a(matchException);
                                                                                    }
                                                                                }
                                                                                n6 = 0;
                                                                            }
                                                                            int n8 = n5 = n6;
                                                                            while (true) {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            if (n8 == 0) break;
                                                                                            Object object6 = object2;
                                                                                            n4 = ((AutoArmor)object6).invoke77.ticksPassed((Integer)((AutoArmor)object6).invoke79.getValue()) ? 1 : 0;
                                                                                            if (nArray != null) break block112;
                                                                                        }
                                                                                        catch (MatchException matchException) {
                                                                                            throw AutoArmor.a(matchException);
                                                                                        }
                                                                                        if (nArray != null) break block112;
                                                                                    }
                                                                                    catch (MatchException matchException) {
                                                                                        throw AutoArmor.a(matchException);
                                                                                    }
                                                                                    if (n4 == 0) break;
                                                                                }
                                                                                catch (MatchException matchException) {
                                                                                    throw AutoArmor.a(matchException);
                                                                                }
                                                                                Integer n9 = ((AutoArmor)object2).string35.poll();
                                                                                try {
                                                                                    if (n9 == null) break;
                                                                                    n8 = n5;
                                                                                    InventoryUtils.clickSlot(n9, (3 ^ 3) != 0);
                                                                                    ((AutoArmor)object2).decode4.put(n9, System.currentTimeMillis());
                                                                                    ((AutoArmor)object2).invoke77.reset();
                                                                                }
                                                                                catch (MatchException matchException) {
                                                                                    throw AutoArmor.a(matchException);
                                                                                }
                                                                            }
                                                                            n4 = Globals.mc.field_1755 instanceof class_490;
                                                                        }
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    if (nArray != null) break block113;
                                                                                    if (n4 == 0) break block114;
                                                                                }
                                                                                catch (MatchException matchException) {
                                                                                    throw AutoArmor.a(matchException);
                                                                                }
                                                                                n4 = ((Boolean)((AutoArmor)object2).field533.getValue()).booleanValue() ? 1 : 0;
                                                                                if (nArray != null) break block113;
                                                                            }
                                                                            catch (MatchException matchException) {
                                                                                throw AutoArmor.a(matchException);
                                                                            }
                                                                            if (n4 == 0) return;
                                                                        }
                                                                        catch (MatchException matchException) {
                                                                            throw AutoArmor.a(matchException);
                                                                        }
                                                                    }
                                                                    n4 = n5;
                                                                }
                                                                try {
                                                                    try {
                                                                        if (nArray != null) break block115;
                                                                        if (n4 != 0) return;
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw AutoArmor.a(matchException);
                                                                    }
                                                                    n4 = Globals.mc.field_1755 instanceof class_465;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw AutoArmor.a(matchException);
                                                                }
                                                            }
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (nArray != null) break block116;
                                                                        if (n4 == 0) break block117;
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw AutoArmor.a(matchException);
                                                                    }
                                                                    n4 = Globals.mc.field_1755 instanceof class_490;
                                                                    if (nArray != null) break block116;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw AutoArmor.a(matchException);
                                                                }
                                                                if (n4 == 0) {
                                                                    return;
                                                                }
                                                            }
                                                            catch (MatchException matchException) {
                                                                throw AutoArmor.a(matchException);
                                                            }
                                                        }
                                                        n4 = ((Boolean)((AutoArmor)object2).field385.getValue()).booleanValue() ? 1 : 0;
                                                    }
                                                    n2 = n4;
                                                    class_17993 = Globals.mc.field_1724.method_6118(class_1304.field_6169);
                                                    try {
                                                        try {
                                                            block119: {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            n3 = n2;
                                                                            if (nArray != null) break block118;
                                                                            if (n3 == 0) break block119;
                                                                        }
                                                                        catch (MatchException matchException) {
                                                                            throw AutoArmor.a(matchException);
                                                                        }
                                                                        class_17994 = class_17993;
                                                                        if (nArray != null) break block120;
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw AutoArmor.a(matchException);
                                                                    }
                                                                    if (!class_17994.method_7960()) break block121;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw AutoArmor.a(matchException);
                                                                }
                                                            }
                                                            class_17994 = class_17993;
                                                            if (nArray != null) break block120;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw AutoArmor.a(matchException);
                                                        }
                                                        n3 = GlobalsImpl14.string84(class_17994) ? 1 : 0;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw AutoArmor.a(matchException);
                                                    }
                                                }
                                                if (n3 == 0) {
                                                    int n10 = ((AutoArmor)object2).string4(class_1304.field_6169);
                                                    try {
                                                        if (n10 != -1) {
                                                            ((AutoArmor)object2).decode4(n10, 5, class_17993.method_7960());
                                                        }
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw AutoArmor.a(matchException);
                                                    }
                                                }
                                            }
                                            class_17994 = Globals.mc.field_1724.method_6118(class_1304.field_6174);
                                        }
                                        class_17992 = class_17994;
                                        try {
                                            block123: {
                                                try {
                                                    try {
                                                        try {
                                                            n = n2;
                                                            if (nArray != null) break block122;
                                                            if (n == 0) break block123;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw AutoArmor.a(matchException);
                                                        }
                                                        n = class_17992.method_7960() ? 1 : 0;
                                                        if (nArray != null) break block124;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw AutoArmor.a(matchException);
                                                    }
                                                    if (n == 0) break block125;
                                                }
                                                catch (MatchException matchException) {
                                                    throw AutoArmor.a(matchException);
                                                }
                                            }
                                            n = GlobalsImpl14.string84(class_17992) ? 1 : 0;
                                        }
                                        catch (MatchException matchException) {
                                            throw AutoArmor.a(matchException);
                                        }
                                    }
                                    try {
                                        try {
                                            if (nArray != null) break block124;
                                            if (n != 0) break block125;
                                        }
                                        catch (MatchException matchException) {
                                            throw AutoArmor.a(matchException);
                                        }
                                        n = ((AutoArmor)object2).string4(class_1304.field_6174);
                                        if (nArray != null) break block124;
                                    }
                                    catch (MatchException matchException) {
                                        throw AutoArmor.a(matchException);
                                    }
                                    int n11 = n;
                                    try {
                                        if (n != -1) {
                                            ((AutoArmor)object2).decode4(n11, (int)6, class_17992.method_7960());
                                        }
                                    }
                                    catch (MatchException matchException) {
                                        throw AutoArmor.a(matchException);
                                    }
                                }
                                class_17993 = Globals.mc.field_1724.method_6118(class_1304.field_6172);
                                n = n2;
                            }
                            try {
                                block127: {
                                    try {
                                        try {
                                            try {
                                                if (nArray != null) break block126;
                                                if (n == 0) break block127;
                                            }
                                            catch (MatchException matchException) {
                                                throw AutoArmor.a(matchException);
                                            }
                                            n = class_17993.method_7960() ? 1 : 0;
                                            if (nArray != null) break block128;
                                        }
                                        catch (MatchException matchException) {
                                            throw AutoArmor.a(matchException);
                                        }
                                        if (n == 0) break block129;
                                    }
                                    catch (MatchException matchException) {
                                        throw AutoArmor.a(matchException);
                                    }
                                }
                                n = GlobalsImpl14.string84(class_17993) ? 1 : 0;
                            }
                            catch (MatchException matchException) {
                                throw AutoArmor.a(matchException);
                            }
                        }
                        try {
                            try {
                                if (nArray != null) break block128;
                                if (n != 0) break block129;
                            }
                            catch (MatchException matchException) {
                                throw AutoArmor.a(matchException);
                            }
                            n = ((AutoArmor)object2).string4(class_1304.field_6172);
                            if (nArray != null) break block128;
                        }
                        catch (MatchException matchException) {
                            throw AutoArmor.a(matchException);
                        }
                        int n12 = n;
                        try {
                            if (n != -1) {
                                ((AutoArmor)object2).decode4(n12, (int)7, class_17993.method_7960());
                            }
                        }
                        catch (MatchException matchException) {
                            throw AutoArmor.a(matchException);
                        }
                    }
                    class_17992 = Globals.mc.field_1724.method_6118(class_1304.field_6166);
                    n = n2;
                }
                try {
                    block131: {
                        try {
                            try {
                                try {
                                    if (nArray != null) break block130;
                                    if (n == 0) break block131;
                                }
                                catch (MatchException matchException) {
                                    throw AutoArmor.a(matchException);
                                }
                                n = class_17992.method_7960() ? 1 : 0;
                                if (nArray != null) break block130;
                            }
                            catch (MatchException matchException) {
                                throw AutoArmor.a(matchException);
                            }
                            if (n == 0) return;
                        }
                        catch (MatchException matchException) {
                            throw AutoArmor.a(matchException);
                        }
                    }
                    n = GlobalsImpl14.string84(class_17992) ? 1 : 0;
                }
                catch (MatchException matchException) {
                    throw AutoArmor.a(matchException);
                }
            }
            try {
                try {
                    if (nArray != null) break block132;
                    if (n != 0) return;
                }
                catch (MatchException matchException) {
                    throw AutoArmor.a(matchException);
                }
                n = ((AutoArmor)object2).string4(class_1304.field_6166);
            }
            catch (MatchException matchException) {
                throw AutoArmor.a(matchException);
            }
        }
        int n13 = n;
        try {
            if (n == -1) return;
            ((AutoArmor)object2).decode4(n13, (int)8, class_17992.method_7960());
            return;
        }
        catch (MatchException matchException) {
            throw AutoArmor.a(matchException);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    private int string4(class_1304 var1_1) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    @Subscribe
    private void field625(EventQuit object) {
        long l = a ^ 0x43D180A25970L;
        AutoArmor module_4E234A = object2;
        Object object2 = object;
        Object object3 = object = module_4E234A;
        ((AutoArmor)object3).field144 = (3 >> 2) != 0;
        ((AutoArmor)object3).field460 = null;
    }

    @Override
    public void onEnable() {
        long l = a ^ 0x612CC4B12531L;
        AutoArmor module_4E234A = this;
        module_4E234A.field144 = (5 >> 3) != 0;
        module_4E234A.field460 = null;
    }

    private boolean field123(class_1799 object) {
        boolean bl;
        block21: {
            block22: {
                boolean bl2;
                block19: {
                    long l = a ^ 0x41263A921519L;
                    int[] nArray = AutoTotem.field156();
                    AutoArmor module_4E234A = object2;
                    Object object2 = object;
                    object = module_4E234A;
                    try {
                        block20: {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        bl2 = ((class_1799)object2).method_31574(class_1802.field_8862);
                                                        if (nArray != null) break block19;
                                                        if (!bl2) {
                                                        }
                                                        break block20;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw AutoArmor.a(matchException);
                                                    }
                                                    bl2 = ((class_1799)object2).method_31574(class_1802.field_8678);
                                                    if (nArray != null) break block19;
                                                }
                                                catch (MatchException matchException) {
                                                    throw AutoArmor.a(matchException);
                                                }
                                                if (!bl2) {
                                                }
                                                break block20;
                                            }
                                            catch (MatchException matchException) {
                                                throw AutoArmor.a(matchException);
                                            }
                                            bl2 = ((class_1799)object2).method_31574(class_1802.field_8416);
                                            if (nArray != null) break block19;
                                        }
                                        catch (MatchException matchException) {
                                            throw AutoArmor.a(matchException);
                                        }
                                        if (!bl2) {
                                        }
                                        break block20;
                                    }
                                    catch (MatchException matchException) {
                                        throw AutoArmor.a(matchException);
                                    }
                                    bl = ((class_1799)object2).method_31574(class_1802.field_8753);
                                    if (nArray != null) break block21;
                                }
                                catch (MatchException matchException) {
                                    throw AutoArmor.a(matchException);
                                }
                                if (!bl) break block22;
                            }
                            catch (MatchException matchException) {
                                throw AutoArmor.a(matchException);
                            }
                        }
                        bl2 = true;
                    }
                    catch (MatchException matchException) {
                        throw AutoArmor.a(matchException);
                    }
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void method44(EventPacket$Receive eventPacket$Receive) {
        int n;
        AutoArmor module_4E234A;
        block14: {
            Integer n2;
            WeakHashMap<Integer, Long> weakHashMap;
            int[] nArray;
            block13: {
                Object object;
                block12: {
                    long l = a ^ 0x37E73E2A06AFL;
                    nArray = AutoTotem.field156();
                    module_4E234A = this;
                    object = this = eventPacket$Receive.getPacket();
                    try {
                        try {
                            if (nArray != null) break block12;
                            if (!(object instanceof class_2653)) return;
                        }
                        catch (MatchException matchException) {
                            throw AutoArmor.a(matchException);
                        }
                        object = this;
                    }
                    catch (MatchException matchException) {
                        throw AutoArmor.a(matchException);
                    }
                }
                class_2653 class_26532 = (class_2653)object;
                n = class_26532.method_11450();
                try {
                    try {
                        weakHashMap = module_4E234A.decode4;
                        n2 = n;
                        if (nArray != null) break block13;
                        if (!weakHashMap.containsKey(n2)) return;
                    }
                    catch (MatchException matchException) {
                        throw AutoArmor.a(matchException);
                    }
                    weakHashMap = module_4E234A.decode4;
                    n2 = n;
                }
                catch (MatchException matchException) {
                    throw AutoArmor.a(matchException);
                }
            }
            long l = weakHashMap.get(n2);
            try {
                try {
                    if (nArray != null) return;
                    if (System.currentTimeMillis() - l > j) break block14;
                }
                catch (MatchException matchException) {
                    throw AutoArmor.a(matchException);
                }
                eventPacket$Receive.setCancelled((4 ^ 5) != 0);
                return;
            }
            catch (MatchException matchException) {
                throw AutoArmor.a(matchException);
            }
        }
        module_4E234A.decode4.remove(n);
    }

    private void decode4(int n, int n2, boolean bl) {
        block12: {
            AutoArmor module_4E234A;
            int n3;
            int[] nArray;
            block10: {
                Object object;
                int n4;
                block11: {
                    long l = a ^ 0x188577AE85B3L;
                    nArray = AutoTotem.field156();
                    n3 = n;
                    module_4E234A = this;
                    try {
                        try {
                            n4 = n3;
                            object = -420;
                            if (nArray != null) break block10;
                            if (n4 == object) {
                            }
                            break block11;
                        }
                        catch (MatchException matchException) {
                            throw AutoArmor.a(matchException);
                        }
                        module_4E234A.string35.add(n2);
                        return;
                    }
                    catch (MatchException matchException) {
                        throw AutoArmor.a(matchException);
                    }
                }
                n4 = module_4E234A.string35.add(n3) ? 1 : 0;
                object = module_4E234A.string35.add(n2);
            }
            try {
                boolean bl2;
                try {
                    bl2 = bl;
                    if (nArray == null && !bl2) {
                    }
                    break block12;
                }
                catch (MatchException matchException) {
                    throw AutoArmor.a(matchException);
                }
                bl2 = module_4E234A.string35.add(n3);
            }
            catch (MatchException matchException) {
                throw AutoArmor.a(matchException);
            }
        }
    }

    public AutoArmor() {
        super("AutoArmor", "Automatically equips your best armor", ModuleCategory.COMBAT);
        long l = a ^ 0x31D4D3CF12DCL;
        long unused0 = 0x2B74C5584347B508L ^ l;
        long unused1 = 0x2310C516B9699136L ^ l;
        AutoArmor module_4E234A = this;
        long unused2 = 0x3F28E2FEB0EA8843L ^ l;
        this.invoke79 = new NumberSetting<Integer>("Delay", 2, 3 & 4, (int)20);
        AutoArmor module_4E234A2 = this;
        long unused3 = 0x2E309E507A9DE55CL ^ l;
        long unused4 = 0x1D6D5EBF5CFB5650L ^ l;
        module_4E234A.field385 = new BooleanSetting("Soft", "Never replace armor already in the slot", 5 >> 3);
        AutoArmor module_4E234A3 = this;
        long unused5 = 0x2C6FF6E6ADD7BE91L ^ l;
        long unused6 = 0x2CA4103C8F384A4CL ^ l;
        this.field533 = new BooleanSetting("C+| d1e7s", "Allow AutoArmor while inside of inventory", (4 ^ 5) != 0);
        AutoArmor module_4E234A4 = this;
        long unused7 = 0x4034210DE1E5E4ADL ^ l;
        this.string37 = new BooleanSetting("BindingCurse", (2 & 5) != 0);
        AutoArmor module_4E234A5 = this;
        long unused8 = 0x369D237DE69144D9L ^ l;
        this.method16 = new BooleanSetting("Elytras", (4 ^ 5) != 0);
        AutoArmor module_4E234A6 = this;
        long unused9 = 0x1E4BCB78311ECD07L ^ l;
        BooleanSetting booleanSetting = new BooleanSetting("ElytraPriority", (3 ^ 3) != 0);
        BooleanSetting booleanSetting2 = this.method16;
        Objects.requireNonNull(booleanSetting2);
        this.field584 = booleanSetting.setVisibility(booleanSetting2::getValue);
        AutoArmor module_4E234A7 = this;
        AutoArmor module_4E234A8 = this;
        long unused10 = 0x4383930AA0ED1FD0L ^ l;
        module_4E234A8.field499 = new BooleanSetting("BlastPriority", (3 & 5) != 0);
        AutoArmor module_4E234A9 = this;
        long unused11 = 0x3C507F5BA18FE6C9L ^ l;
        module_4E234A7.field469 = new BooleanSetting("Durability", (3 ^ 3) != 0);
        AutoArmor module_4E234A10 = this;
        long unused12 = 0x6E5BCFB57913A618L ^ l;
        module_4E234A9.E = new NumberSetting<Integer>("Threshold", 5, 3 >> 1, (int)100);
        AutoArmor module_4E234A11 = this;
        long unused13 = 0x7C2282D0A30E90BL ^ l;
        long unused14 = 0x71DB6EC17843350AL ^ l;
        module_4E234A7.field520 = new BooleanSetting("PiglinGold", "<enc:a184485>", 5 >> 3);
        AutoArmor module_4E234A12 = this;
        long unused15 = 0x624B4BB1CC1D1579L ^ l;
        module_4E234A7.field399 = new NumberSetting<Double>(RenderContext.$("X$d\"o"), 20.0, 0.0, 100.0).incremental(0.1);
        AutoArmor module_4E234A13 = this;
        module_4E234A7.invoke77 = new Timer();
        AutoArmor module_4E234A14 = this;
        module_4E234A7.decode4 = new WeakHashMap();
        AutoArmor module_4E234A15 = this;
        module_4E234A7.string35 = new ConcurrentLinkedQueue<Integer>();
        this.field144 = (2 & 5) != 0;
        this.field460 = null;
        field96 = this;
        Setting[] settingArray = new Setting[3 >> 1];
        settingArray[2 & 5] = this.E;
        this.field469.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[3 & 5];
        settingArray2[3 >> 2] = this.field399;
        this.field520.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[9];
        settingArray3[3 ^ 3] = this.invoke79;
        settingArray3[3 >> 1] = this.field385;
        settingArray3[2] = this.field533;
        settingArray3[3] = this.string37;
        settingArray3[4] = this.method16;
        settingArray3[5] = this.field584;
        settingArray3[6] = this.field499;
        settingArray3[7] = this.field469;
        settingArray3[8] = this.field520;
        this.registerSettings(settingArray3);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static MatchException a(MatchException matchException) {
        return matchException;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1FF3;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoArmor", exception);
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
            AutoArmor.c[n2] = AutoArmor.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoArmor.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoArmor" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3E25;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoArmor", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoArmor.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoArmor.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoArmor" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (AutoArmor.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 12;
            case 1 -> 27;
            case 2 -> 5;
            case 3 -> 51;
            case 4 -> 2;
            case 5 -> 30;
            case 6 -> 45;
            case 7 -> 62;
            case 8 -> 8;
            case 9 -> 13;
            case 10 -> 31;
            case 11 -> 49;
            case 12 -> 24;
            case 13 -> 37;
            case 14 -> 38;
            case 15 -> 39;
            case 16 -> 48;
            case 17 -> 33;
            case 18 -> 42;
            case 19 -> 1;
            case 20 -> 15;
            case 21 -> 40;
            case 22 -> 11;
            case 23 -> 61;
            case 24 -> 56;
            case 25 -> 9;
            case 26 -> 46;
            case 27 -> 26;
            case 28 -> 34;
            case 29 -> 28;
            case 30 -> 14;
            case 31 -> 53;
            case 32 -> 63;
            case 33 -> 0;
            case 34 -> 54;
            case 35 -> 55;
            case 36 -> 44;
            case 37 -> 35;
            case 38 -> 52;
            case 39 -> 20;
            case 40 -> 3;
            case 41 -> 41;
            case 42 -> 7;
            case 43 -> 50;
            case 44 -> 17;
            case 45 -> 19;
            case 46 -> 18;
            case 47 -> 6;
            case 48 -> 58;
            case 49 -> 23;
            case 50 -> 25;
            case 51 -> 4;
            case 52 -> 16;
            case 53 -> 21;
            case 54 -> 43;
            case 55 -> 10;
            case 56 -> 60;
            case 57 -> 22;
            case 58 -> 29;
            case 59 -> 32;
            case 60 -> 36;
            case 61 -> 47;
            case 62 -> 59;
            default -> 57;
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
        AutoArmor.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] = "eZW*}]eZ@vqR\u007f\u0011@hqGx`\u00105 ";
        objectArray[1] = "GrsceAGrd?iN]9d!i[ZH0y>";
        objectArray[2] = "D&*3MBX<(oWVH?c~PENz>xKCB:*3lR_ $sX";
        objectArray[3] = "\u0015\u001f^v`t\u001e\u0010O9\u0001z\u0015\u001bKc";
        objectArray[4] = "DB>-LSXX<qVGH[w`RON^--WK[\\w\u021c";
        objectArray[5] = Boolean.TYPE;
        AutoArmor.l[5] = "java/lang/Boolean";
        objectArray[6] = "FQ^a(jFQI=$e\\\u001aI#$p[k\u001b|u7";
        objectArray[7] = "\u001a%1\t\u0012#\u0006?3U\b7\u0016<xD\u000f$\u0010y%B\u0014\"\u001c91\t\"9\u001a;3F\u000e\u0005\u0010#\"N\u000e1";
        objectArray[8] = "l\u0015 :J\u0019g\u001a1u-\u001br\u00111>\u0016";
        objectArray[9] = Integer.TYPE;
        AutoArmor.l[9] = "java/lang/Integer";
        objectArray[10] = "nh<43Ep`&{QYw}";
        objectArray[11] = "\u001a&_n>J\u0011)N!RI\u001f+Ln~";
        objectArray[12] = "U(($I0I2*xS$Y1aiW,_4;$Z5St:~R)It\u0006dM T. xB\u0010N3#y";
        objectArray[13] = Void.TYPE;
        AutoArmor.l[13] = "java/lang/Void";
        objectArray[14] = "O\u0010\u000fk@\u0007S\n\r7Z\u0013C\tF&^\u001bE\f\u001ck[\u001fP\u000eF\u01e8";
        objectArray[15] = "JR";
        objectArray[16] = "\r6\u0007/fJ\r6\u0010sjE\u0017}\u0010mjP\u0010\fG2<";
        objectArray[17] = "\u0018RAjF\u0012\u0004HC6\\\u0006\u0014K\b'[\u0015\u0012\u000eS0]\u000b\u0004\u000er-Y\u0002\u0005";
        objectArray[18] = "%\u0017V(\"E9\rTt8Q)\u000e\u001fe?B/KBc$D#\u000bV(\u001eE'\u0007Tt\u0003U>\u0011Xh7";
        objectArray[19] = "Sp\u001a)z\u007fMx\u0000f\u0003oXz$)'btp\u001c";
        objectArray[20] = "u\u0003~\u0019\nei\u0019|E\u0010qy\u001a7T\u0014y\u007f\u001fm\u0019\u0011}j\u001d7\u015d";
        objectArray[21] = "BE\u001cf\u0002uBE\u000b:\u000ezX\u000e\u000b$\u000eo_\u007fY\u007fV%";
        objectArray[22] = "{r:\u0012TWp}+]7Zep$6\u0002Xtc8\u001a\u0015U";
        objectArray[23] = " H\n\"&0>@\u0010mY0/\\\u0019";
        objectArray[24] = "2Iuo@U.Sw3ZA>P<\"^I8Ufo\u0144";
        objectArray[25] = "W,M9)\u007f\\#\\vTjN9^5";
        objectArray[26] = Long.TYPE;
        AutoArmor.l[26] = "java/lang/Long";
        objectArray[27] = "i\")\\,ru8+\u00006fe;`\u00112nc>:\\?wo~;\u00067ku~\u0019\u001d,kb\u0005:\u001b2t";
        objectArray[28] = ">ya@x} q{\u000f0}:{cH9fzHeD2a7ycD";
        objectArray[29] = "d\u001d,\u0004\u0007=o\u0012=Ke>`\u001b";
        objectArray[30] = "R\tFTdPN\u0013D\b~D^\u0010\u000f\u0019zLX\u0015UTwUTUf\u0016yG\\\u0017R";
        objectArray[31] = "+Oc',H'GbleD'Mcf%\t=TgeeD'Nm|9U-Nz'\nS'Mgj\u000fH=Bbl";
        objectArray[32] = Double.TYPE;
        AutoArmor.l[32] = "java/lang/Double";
        objectArray[33] = "P$\fo\u0005%L>\u000e3\u001f1\\=E\"\u001b9Z8\u001fo\u0016 Vx\u001e5\u001e<Lx\"5\u0012=j\"\u0002-\u0004";
        objectArray[34] = "^ZiCV\u0000@Rs\f\u001b\u001aZXjP\n\u0010ZO1C\f\u001aYR|\f9\u0001[VvA1\u001b@^xG\n";
        objectArray[35] = "~\u00182>km`\u0010(q&wz\u001a1-7}z\rj>1wy\u0010'q\u0004l{\u0014-<\u0017}r\u001c6:+{q";
        objectArray[36] = Float.TYPE;
        AutoArmor.l[36] = "java/lang/Float";
        objectArray[37] = "\u0016i1,Gp\u0016i&pK\u007f\f\"&nKj\u000bSt:\u0013*";
        objectArray[38] = "\u0002u\u001fbAz\u0002u\b>Mu\u0018>\b M`\u001fO^\u007f\u001e\"";
        objectArray[39] = "VYLi(yVY[5$vL\u0012[+$cKc\t\u007fu\"";
        objectArray[40] = "\u001e\u0002\u001c#d-\u001e\u0002\u000b\u007fh\"\u0004I\u000bah7\u00038Y:0v";
        objectArray[41] = "g+o\u000b$yy#uDGm}n\\\u0004~~t";
        objectArray[42] = "d\u0010V\u0005o8h\u0018WN&4h\u0012VDfyd\u0010WGm4sQv^d#n\u0012Z[";
        objectArray[43] = " Vb&(o>^xiEu&[q$rs%Y";
        objectArray[44] = "q]lCY\u000bq]{\u001fU\u0004k\u0016{\u0001U\u0011lg.U\fR";
        objectArray[45] = "Sz\nJ}WMr\u0010\u0005\u001aV\\i\u001d_<P";
        objectArray[46] = "\u0016[\u0003z\u0018@\u0016[\u0014&\u0014O\f\u0010\u00148\u0014Z\u000baFgG\u001b";
        objectArray[47] = "J\u001cK\u007f:\u001eJ\u001c\\#6\u0011PW\\=6\u0004W&\u000ebeE\u0000\u001aS0$\u0004{H\fcd";
        objectArray[48] = ")\\,C\u007fW)\\;\u001fsX3\u0017;\u0001sM4fm\\!\n";
        objectArray[49] = "<\u001fMoz\u0000 \u0005O3`\u00140\u0006\u0004\"d\u001c6\u0003^oa\u0018#\u0001\u0004\u02c2";
        objectArray[50] = ":w";
        objectArray[51] = "\u00136.+S8:\u000f21Qd \u001b\"2\u001au'\b$wGs<\u000e(7S8\u001b\u001f5-]x/A";
        objectArray[52] = "\u001cL`6\u001aa\u0002Dzy{v\u001cHu#G";
        objectArray[53] = "@\u001a9vsRK\u0015(9\u0019Q_\u0019#r";
        objectArray[54] = "h\u0019(ue\u0019t\u0003*)\u007f\rd\u0000a8{\u0005b\u0005;uv\u001cnE=>y\bb\u0019a\tr\u0002c\u000e=\u0018x\u0002s\u000e7/";
        objectArray[55] = "gJ\fY\u001a\u0018lE\u001d\u0016g\u0000\u007fB\u0014_";
        objectArray[56] = "\",\u0001\u0000@.>6\u0003\\Z:.5HM^2(0\u0012\u0000S+$p\u0000KS/8,\u0003\u0000_4)+\nK\u001c\u0016\":\u0013BW\u0018,*\u0003I])4";
        objectArray[57] = "K\\AD\u0010]UT[\u000bX]O^CLQF\u000f\u007fXJRM@SdPNXMTRW";
        objectArray[58] = "\u0004\u0004n\u007fD2\u0018\u001el#^&\b\u001d'2Z.\u000e\u0018}\u007fW7\u0002Xo4W3\u001e\u0004l\u007f[(\u000f\u0003e4\u0018\n\u0004\u0012|=S";
        objectArray[59] = "!m K]\u001e\bT<Q_B\u0012@,R\u0014S\u0015S*\u0017IU\u000eU&W]\u001e)D;MS^\u001d\u001a";
        objectArray[60] = "\u0001I)Ah\u0004\u001dS+\u001dr\u0010\rP`\fu\u0003\u000b\u0015+\u0019\u007f\u001f\u001a\u0015=\u001ax\u0002\rI'\r\u007f_=N,\u001cy\u0003\u0007Y+\u001dX\u0010\u001d^";
        objectArray[61] = "@lGw&\t@lP+*\u0006Z'P5*\u0013]V\u0002nyS";
        objectArray[62] = "\n\u0007z}\u0010\u0006\u0014\u000f`2X\u0006\u000e\u0005xuQ\u001dN$eZK\u001d\u0003\u0012esP";
        objectArray[63] = "\u001c`Q?p?\u001c`Fc|0\u0006+F}|%\u0001Z\u0014#$a";
        objectArray[64] = "\u0002A`\u0016z\u0000\u0002AwJv\u000f\u0018\nwTv\u001a\u001f{ \u0000$_";
        objectArray[65] = "b_rCc1b_e\u001fo>x\u0014e\u0001o+\u007fe4[;k";
        objectArray[66] = "up\u000eo0\u0003ij\f3*\u0017yiG\".\u001f\u007fl\u001do#\u0006s,\f7'\u0018nqG/'\u0002mm\u001b*l3lg\u00075\u0012\u0017yi\f5";
        objectArray[67] = "\u0011\u001de?n\u001d\u0011\u001drcb\u0012\u000bVr}b\u0007\f'#$:B";
        objectArray[68] = "aZ_I&~}@]\u0015<jmC\u0016\u0004;yk\u0006]\u00111ez\u0006L\u001e$n mN\u0002:\u007fMIV\u00041gbIZ\u000b1";
        objectArray[69] = "H!~`i:E=om\u00142I>\u000e0+?@>1v~mOB45v9X}r`$6$";
        objectArray[70] = "\u00125\r:;P\rb\u0006<Q[\t2\u0005:\u0006\u0005WbZV+H\u00159_(,R\b=";
        objectArray[71] = "Ap\nq\u001d&\u0014l\fw$u\u0014xohNG\u0015hHtBs\u0003\u0014\r(\u0019|\u0019{StTz\u0016\u0014\u0005z\u001cy\u0014eE$[lx";
        objectArray[72] = "F(\u0014@>\"Bz\u0016MbM\u0001y\u000b]0\n\u0011\u0010\nKf<\u000fk\u000e@/u\u007f)W[=.\u0010-\u0005Y0r\u007f";
        objectArray[73] = " \u0014\rIN4h\u0015\u0011J\fQRh(e<\r\u0019\u0016VO\u0013j|^WS\u0010(";
        objectArray[74] = "\u007f~\u000b*\\E&-\u000f=!\u018dD/\u000f<BM/}N=E";
        objectArray[75] = "Mhz:MA\u0014;~-0\u0477v9~,SI\u001dk?-T";
        objectArray[76] = "HQ_\u007fJ\u0001\u0011\u0002[h7\u04d7s\u0000[iT\t\u0018R\u001ahS";
        objectArray[77] = "*03Oe1};c\u0006],7G<\u0005!7%\n5\b  |5*D>+L6a\na(=s9\u0012=M";
        objectArray[78] = "TOnJF\u0002\u0016\f9J!\t\u0003\u0015aNH\u0005:\u001ba^LcXK{\u001fD\u0012\u001d\u0013cC!";
        objectArray[79] = "0s]^)Ow(\u0013[U_m I^\u0002\u000f5s\u00132i\u000f|!QL.T2$";
        objectArray[80] = "j7lH=`>m(\tC\u01c4\u0003|(\t.,>|4G!^";
        objectArray[81] = "8\u0004ZBYu>\u0015X\u0014`b2\u0015b\u0012_{;\u0015]T\n)4iSGX|3\u0018\u0013\u0019\u001fi_";
        objectArray[82] = "\u000eF\u0001@>(\u0003Z\u0010MC7\u001fYq\u0010|-\u0006YNV)\u007f\t%K\u0015!+\u001e\u001a\r@s$b\u001fNH'3]Y\u001b\u001a(O";
        objectArray[83] = ":R\u000es\u0014g<C\f%-d0C6#\u0012i9C\teG;6?";
        objectArray[84] = "_D\u000f\u00076c\u0006\u0017\u000b\u0010K\u02a3d\u0016Y\u00063j\u0004H\f\u0019'\r\tTJ\u0017{2\u0016\u0018T\u001cK1ZX[\u00065v\u0001\u0016^z.f_YG\u0001*m\u0016\u00107\u001c0|_K\u000e\u00115}X(P\u0017sg]DV\u0006q1dM\u000e\u0013v\u007f\u0002VE\u0016t\rX\u0011IF.|\u001dIQ\u001aK";
        objectArray[85] = ".hN\u001b\u0011dflC{\u0006j\"qC\u001749g(\u0014{_9.}X\u0005\u0018b`x$\u0016\u001fz3!\u001b\tSd8\u0011";
        objectArray[86] = "1\u0006q\u001dk\u0012hUu\n\u0016\u0015\n\u00047XuCeT \u000ev|d\u0014q\u0003)\u00134\u0003'\u0000\u0016";
        objectArray[87] = "@;\tv\u001fGM2A4.GJ:P3vRP*^$.\u0005E-K/N[\u00102_H\u0012\u0002UmV9WZM13";
        objectArray[88] = "\u0012\u000fI/X!ST\u0019- s\n]C-w,R\b\u0018AYdV]_0Ew\u0013\u0000";
        objectArray[89] = "_U5P\u0000:\u001d\u0016bPg%\u0006\f#T 5oTgG[>\u001e\u0011?_\u0007[_U5P\u0000:\u001d\u0016bPg";
        objectArray[90] = "}\f\u0006\n&Q$_\u0002\u001d[\u00f0F\\\u0000\u00077C8\u001b[I2?x\u000eB\u000f<_&[]\u001b[";
        objectArray[91] = "<je<aHe9a+\u001c\u01aa\u0007j>1v[`g\" {";
        objectArray[92] = "f\u001f^\u000e\u0011&1\u0014\u000eG)5mY|IU aOHID\u001fgIT[H7z^5XU'm\u0015\nG\u00199f%\t\u000bY6|[NP\u00173\u0000YWX\u0017jbLSYPZ";
        objectArray[93] = "fZl4O p\u001bb%>/kL{:[#k[h3>+f\u001cp'E/mU9WU3`Dp9CrnU\u0001";
        objectArray[94] = "'Bu\u001aJZs\u00181[4\u02e2NDpU\b\u0001?\u0001(MTd";
        objectArray[95] = "\u0001o-1A\u0001Vd}xy\u0012\n)\nw\u0003\u0014\r4\"k\u0005\fg8:w\u0014MX'vi\u001f}\u001f>\u007f3\bB\u001e+xly";
        objectArray[96] = "P.c:\tl\t}g-t\u03cck\u007fg,\u0017d\u0000-&-\u0010";
        objectArray[97] = "\fY]}\u0019\\\u0006S\u0003-\u007fQ\u000f\\l.@Z\u0007LSh\u0015\b\b0P-\u0001\u0004\u0006A\u0015u\u0019Xc";
        objectArray[98] = "RK\u001bMF~\u0013\u0010KO>,J\u0019\u0011Ois\u0012MD#G;\u0016\u0019\rR[(SD";
        objectArray[99] = "fQj4\u0018g!\u000b3a\u001a\u001asl65\u0013\u007ff\u00155b\u0013{`l65\u0013\u007ff\u00155b\u0013{`l";
        objectArray[100] = "X{n;(A\u0000+vd58\u0004'w`-T6s2<w\u0000ate|2_\u0001*0c&8";
        objectArray[101] = "`\u0002\u0015#!\u0007f\u001eD8G\nv\u0000s #\u0018v|\u0017v%\u0001gCQ#w\u000e\u001b";
        objectArray[102] = "l^.b6D;U~+\u000eYq-?<iB\n\t9$c\b5\u0016u:h86];ekIs\u0005#9\u000e";
        objectArray[103] = "af\b{\u001a3z-\ryh:i#a#\u0003nu/\u001a'\b'<_";
        objectArray[104] = "c^\u0012\\\\arN\u0011^7\u007fpD\u00138\r&\u007fP\u0013\u0007Ks-_o";
        objectArray[105] = "E2I3\u001d\u0006\u0002i\u00076a\u0016\u0018a]36F@3\u0003_]F\t`E!\u001a\u001dGe";
        objectArray[106] = "_;Ul\u0004>\u0006hQ{y\u04d6djQz\u001a6\u000f8\u0010{\u001d";
        objectArray[107] = "\u0003Os&0gDK|5d\u0001@\u001eq?v}W\tE3q}[\u0015q%\r8\u0007N~?bf[\u0003x0\r0UK{2|p\u000b\fn^";
        objectArray[108] = "= xI,ads|^Q\u0521\u0006!<I<?9>pW7\u000f:r0X-q})~]Qjmw1D*nf>x4";
        objectArray[109] = "l\u0013d\t\fBr\u0019m\u001e7B}\u001fj\u0019`\u0016'M4H7Qn\u0014o\u0016EI|J5";
        objectArray[110] = "\u0006i\u0005^nW\u0017y\u0006\\\u0005O\u0011x>WuSx?AD9J\tz\u0019\\e/";
        objectArray[111] = "b1\u00141G ;b\u0010&:\u038fY6Fv\u0004\u007f%;O>F";
        objectArray[112] = "!PehDV!\u0001eb@l}\r`a\u001e\u0000O^%9Hl$Yb=\u001c\u001da\u0001zay";
        objectArray[113] = "\bq(B\u0005w\u0005x`\u00004q\u000e`\u007f\u00004:\f#w\u0010EzRdb|";
        objectArray[114] = "#!h\u001cNGzrl\u000b3\u0186\u0018pl\nPOs\"-\u000bW";
        objectArray[115] = "R\u0007\u001dogx\u001a\b\u0012d\u001e\u0440#\u0017\trs:\u001e\u0017\u0015<|";
        objectArray[116] = "@&Ve\"n\u0019uRr_\u0132{q\u0002 \"}\u0015(Q$5";
        objectArray[117] = "qzIp\b'&:Oo9\u03a0\u001eh\tvT'!wEh_\u0017\"<\u000b7\\fgd\u0013k9";
        objectArray[118] = "\u000f+ |*a\u001e*9l\u0012w\u0005\u007f8u{t\u007f-7ojw\u001fsbp~\u0010";
        objectArray[119] = "g`#w\u001bG>3'`f\u04e0\\1'a\u0005O7cf`\u0002";
        objectArray[120] = "\u00104\u0010A*\u001c\u001d(\u0001LW\u0010\u001b1\u001cB6\u001d\u0007\u0014\rZWAC5\u0004Wh\u0007\u0016g\u000b+kB\u0002k\u0005Z.\u001a\u001a7`";
        objectArray[121] = "\u0013\u0010\u0006^-l\f\\\u0018U\u001d6\u0013\u0010\u001bTq\u0004A]E\u000b\u001doG\u0012GVl*\u001f\n\u001b3";
        objectArray[122] = "^\u0010\u0010\u0002$`\u001fK@\u0000\\2FB\u001a\u0000\u000bm\u001e\u0016Gl%%\u001aB\u0006\u001d96_\u001f";
        objectArray[123] = "x wr(\u001c(!fvA\u02c0\u0015|.e}\u001ed9v}!";
        objectArray[124] = "|,%62pc{.0X{g+-6\u000f%8yyZ\"h{ w$%rf$";
        objectArray[125] = "\u001f^n\u000flX\u0004[<\u000b\u0016Z\u0015\u0006/\u0002QJ|\u0003nSw\u0015\u0018\t9\u000b+$\u001f^n\u000flX\u0004[<\u000b\u0016";
        objectArray[126] = "O>Ow\u0002\bZ:N02\u0007U X(_\u00113!\u0013'\\\u000fVgL;Hj";
        objectArray[127] = "&\u007f\u0006\u0016HIj0\u001b@/Zrk\u0007DhJ\u001b1\u0014UWC{oAJC$&\u007f\u0006\u0016HIj0\u001b@/";
        objectArray[128] = "\u0012L-+Kj\t\u0007()9w\u001a\tDsR7\u0006\u0005?wY~Ouuy\u0001i\u001b\u00045'F|w";
        objectArray[129] = "X\u001e7\u0000\"\u0016\r\u00021\u0006\u001bC\f\u0006W\r\u007fQ\fz3[yH\u001dEu\u000e+Ga";
        objectArray[130] = "d\u0005<o G,\u00011\u000f7Ih\u001c1c\u0005\u0018)Gl1RYf\u001a7l AtDm\u000f7O/\r&t3DfDV";
        objectArray[131] = "Q)\u0014\u0007p\u001b\r&C\u001a)$\u0007-\u00039'O\u000b-\u0003awM\by\u0001\u0002wC\u00072\u0001a";
        objectArray[132] = "\u001a94\u001c:z\u00148)\u0019Yi\u0002d+rc>X9SUa{\n9\"D`b\u001a\u0001";
        objectArray[133] = "^/\u000fU=m\u0017>J]_y\n2\u001eG\u0004v\t/u\u001a1n\u00164\u0015Ddq\u0002SI\u001d!.\u000b\"\fE9rnb\u001a\u001c:~\u001f\"D[/\u0012";
        objectArray[134] = "[@O2[\t_\u0012M?\u0007f\u000e\u001fI8\\\u000b<\u0011P/Uf\u0007\u0013\u000f#H\u001d\u0003\u0018Fj8";
        objectArray[135] = "\u0014\u0011\u0004,\u0004b\u0013G\f*Q\fV\u0016\u001b\r]jF\u0016\u0003\"Y`-G^8\bi\\\u0002\u0006 T\f\u001c\u0014_#X}\\J\u001864";
        objectArray[136] = "\u0016`Y\u001fEJ\u001beX\u0018&\b\u001dg(\u001aH\u000f\b|HD\u001d\u0010\u001c\u001b\u0019K\u001e\u0016\u001cjY\u0015Y\u0003p";
        objectArray[137] = "\u0017]\u001d\u0004G\u0011^LX\f%\n@F\u001f4C\u0010JG\u001b\u0012_\u001f'\u0018XE\u001e\u0015]E\u0019JAU'\u001d^\u000b\u0019\u000bVX\u0006\u0013En\u001b\u0018\u0019I@\u001f^@\u0001\u0015%R\u001e_[\u0010T\u0017FG\u0007u\u0019WY\u001d\u0002\u0004\\\u000fAAgDJVBM\u0016\u0004\u0014\u0011W!";
        objectArray[138] = "`Pi\u0017\u001ed0Qx\u0013w\u020b\r]i\u001e\u001ejj\rh\u000f\u001a";
        objectArray[139] = "%W\ttGb>R[p=z!\rZJTz;\u00065u\u0001\"'ZQ\u007fVz{k";
        objectArray[140] = "aHM\u000e\u0006ZkB\u0013^`_ul\u0019\u001f\u001cO\u000e\u001dE\u0019\\[\u007fX\u001d\u0001\u0000>";
        objectArray[141] = "\u0000\tU WDYZQ7*g;\u000e\u00100I[U\u0018Q>X";
        objectArray[142] = "z\u001bA /kfGH|L:u_h+04dBH6L7iL\u001b+*0r@ZMs6hQX'&6hB%";
        objectArray[143] = "\u00108\u0007\u000bR\u0018Ik\u0003\u001c/\u011f+9C\u000bBF\u0014&\u000f\u0015Iv\u0017mAJJ\u0007R5Y\u0016/";
        objectArray[144] = "Y[j\u001eN7\u000eP:Wv*D }H\u0013\u0006F\u001c`]\u001f![\f@C-/X\u001d\u0001H\n6RQ>WF(Ya=\u001b\u0006'C\u001fz@H\"?]8[J.N\u0018`C\u0016K";
        objectArray[145] = "H\u001dYEy.WQGNItH\u001dDO%F\u001aP\u001f\u0016I/K\u001d\\O)q\u001e\u0002H(";
        objectArray[146] = "Gqzbv\u0003Jt{e\u0015ULv\u000bg{FYmk9.YM\n";
        objectArray[147] = "\u0002JUAeQ[\u0019QV\u0018\u01b39\u0018\u0003@`XYFV_t?\u0007H\u0011D\u007f_Y\u001d\u000eP\u0018\u0003\u0000XQYiFX@\r<)P\u0001C\u0001Mi\u000eFVm";
        objectArray[148] = "c!h\u0013\u0010ji+6Cvvk,=zL1n,%E\nd<#Y";
        objectArray[149] = "]Bkk`e\t\u0018/*\u001e\u02f34\u0011mf/%\nE7\"n";
        objectArray[150] = "\f\fZ[}IU_^L\u0000\u03f37\u000b\u001fKcVY\u001d^Er";
        objectArray[151] = "9\f}\u0004\u0014 n\u0007-M,=$yr^@16\\rR,1#K{\u000f\u0013.oUp?\u0010e!\nsNU=9V\u0016";
        objectArray[152] = "[cVq(#\f#Pn\u0019\u010b4e\u00137tkEy\u0000r)\u0013Y`\u0017g),F,\tl\u0019-Z`\u0012mys\u000f\u007f\u0006\n";
        objectArray[153] = "\n\u0018\u0003\u0006\u001b!\u000bYC\u000f\u001a\u0011IMG\u001c\u0007k^fY\u0007 lWD>[YsW\\\u0001\u001d\f!X \u0004^\u0004uO\u001fB\u000bVz3";
        objectArray[154] = "c>\u001aO\u00179d7\u001fGR\u0000v\u0007^\fQec~][Qae\u0007^\fQec~][Qae\u0007";
        objectArray[155] = "\u001aXIS9,\u001f\u0010\u001e#%!\u001e\u0005Ctr\u007fI]/S2*\u0013\u0013L\u001b6'";
        objectArray[156] = "\u0003Jm`8iZ\u0019iwE\u051a8\u001biv&aSI(w!";
        objectArray[157] = "F\u0001 \br0\u001fR$\u001f\u000f\u01d6}Q!\u000b3;\f\u0014y\u0013o";
        objectArray[158] = "\u007f1-m](8jch!8\"b9mvhz1l\u0001\u001dh3c!\u007fZ3}f";
        objectArray[159] = "\u0011\u000bG:\u0004SVP\t?xCLXS:/\u0013\u0014\n\u000bVD\u0013]YK(\u0003H\u0013\\";
        objectArray[160] = "\u001e\u001dz}Lt\u0000\u0017sjwt\u000f\u0011tm  UC*=wg\u001c\u001aqb\u0005\u007f\u000eD+";
        objectArray[161] = "RHY/\n-\u001e\u0007Dym!\tD{y\t=\u00028\u001b~\u00118\bXE+\u000e,o";
        objectArray[162] = "\u001dqXI{\u001fHqXZ\u0006\u0014Y_MCz\u0004\".\u0011E:\u0010SkI]fu";
        objectArray[163] = "\u000eM\u000bI!\u001fH\u0012\u0017]D\u001b\u000f\u0011\u001fN8\u001d\t|\u001bM9\u001e\u0018\u0004\n]:\u001cs";
        objectArray[164] = "Dy\u001ef\u0011\u001c\u00168\u001faw\f\u00149+d\f\u0016\u0013$\u0011d\u000b\u0006y|N\u007f\u0010\u0012\u00194\u001cgOLyxIn\u0014\u0011\u0012*\bo\u0013w";
        objectArray[165] = "\nV_\n.c\u0015\u001aA\u0001\u001e9\nVB\u0000r\u000b\\\u0013\u001fX\"\\\u001dW_\u0001 \"\u001aMB\u0005\u001e`^T\u001e\u0002o%\u0006LBg";
        objectArray[166] = "\u0005$a\u001f\u001f-\u000380\u0004y \u0013&\u001a\u0018\bODe;\u0011\u0005p\u00020i\u001ey";
        objectArray[167] = "on;D\rfj&l4\u0011kk31cF5;j]^\u0014lo8-U\u001b1e";
        objectArray[168] = "FqoY0/Y&d_Z$]vgY\rz\u0000\"=5 7A}=K'-\\y";
        objectArray[169] = "\u0014\u001axg`VMI|p\u001d\u03ed/\u001d=w~IA\u000b|yo";
        objectArray[170] = "){x<\u007fXp(|+\u0002\u047f\u0012+~1nJll%\u007fk";
        objectArray[171] = "_L\u0016\u0006*UQM\u000b\u0003IFG\u0011\ths\u0011\u001cEqZ\"\u0016Q\u0004\n^)_\u0018t";
        objectArray[172] = "P^$VN~BA,\u0002.dMDg\u0000Hsl_x\u0000knTZ|\u0016.n\f\u0002|\\Jd[Z m";
        objectArray[173] = "rz\u001b\u0013W\u001525]N\u0003j.)\u001d\u0017\u0001\u0006\u001c\u007f]M[WK)\u001d\n\u000bZt6Q\u0014\u0000j";
        objectArray[174] = "W&\u0006[\u000b.\u001f\"\u000b;\u0017,J;\u0000lFq\u0016ol\u0002G7Cn\u0013B\bq\u001e:";
        objectArray[175] = "\u0019dS}\u0003\u0005^?\u001dx\u007f\u0016\\'Ju\u0004{\u001feAu\u0003DY0\u0013z\u007fG\u001c$\u001ft\u000e\u0002D<C\u0011";
        objectArray[176] = "\u001c\u0004\"=)\u007f\u0003H<6\u0019%\u001c\u0004?7u\u0017NIfa\u0019~\u001f\u0004'7y J\u001b3P";
        objectArray[177] = "P|\u000bnq\u0003\u0018x\u0006\u000ef\r\\e\u0006bT]\u001f>P\u000e:_Fw\u0006lh\u001d]<\n\u000e{\u000b\u0019<\u00101z\u001e\u001eca";
        objectArray[178] = "P/6H\"\u0001Ox=NH\nK(>H\u001fT\u001a{`$2\u0019W#dZ5\u0003J'";
        objectArray[179] = "F,b\t\u0004\u001cK0s\u0004y\u0001G*u\u001d\u0014{\u0010pp\u0007\u0005DV%\"\byA\u0015-v\u001fF\u0007@\u007fyc";
        objectArray[180] = "\u0017]M!a-\u001a\u0018D.\u001e5\u0018`G|x \u0001\fB4/";
        Object[] objectArray2 = objectArray;
        objectArray[181] = "6S\u0001 %>o\u0000\u00057X\u01f9\rPPl16iZZ2a";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AutoArmor.C(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                AutoArmor.k[n] = clazz = Class.forName(AutoArmor.l[n]);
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
        Field field = AutoArmor.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AutoArmor.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AutoArmor.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = AutoArmor.l[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoArmor.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoArmor.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoArmor.o(clazz3, string2, clazz2)) != null) {
                    AutoArmor.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoArmor.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoArmor.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoArmor.D(224404080879900L, 0L);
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
        Method method = AutoArmor.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AutoArmor.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AutoArmor.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = AutoArmor.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = AutoArmor.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoArmor.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoArmor.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoArmor.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoArmor.D(224404080879900L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoArmor.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoArmor.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoArmor.D(224404080879900L, 0L);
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
            if (c == '\u00c3' || c == 'l' || c == '\u00c4' || c == 'w') {
                field = AutoArmor.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c3' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'l' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AutoArmor.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ff' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'B' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AutoArmor.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AutoArmor" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AutoArmor.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoArmor.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoArmor.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

