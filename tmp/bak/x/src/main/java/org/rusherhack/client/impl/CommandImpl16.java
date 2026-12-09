/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_1429;
import net.minecraft.class_1496;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.oeaCommand;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class CommandImpl16
extends Command
implements EventListener {
    private int invoke86;
    private double field133;
    private class_1429 field89;
    private final List<class_1297> string102;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    @Override
    public boolean isListening() {
        boolean bl;
        block5: {
            block6: {
                long l = b ^ 0x76A74BD12A2DL;
                String string = oeaCommand.field301();
                try {
                    try {
                        bl = this.string102.isEmpty();
                        if (string == null) break block5;
                        if (!bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw CommandImpl16.a(class_1512);
                    }
                    return 5 >> 2;
                }
                catch (class_151 class_1513) {
                    throw CommandImpl16.a(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

// [decompilation] body replaced: obfuscated control flow
    private class_1429 field191() {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    private boolean invoke72(class_1297 class_12972) {
        boolean bl;
        block15: {
            block16: {
                boolean bl2;
                String string;
                block13: {
                    long l = b ^ 0x53782DDBD05EL;
                    string = oeaCommand.field301();
                    CommandImpl16 c_E86424 = class_14292;
                    try {
                        bl2 = class_12972 instanceof class_1429;
                        if (string == null) break block13;
                        if (bl2) {
                        }
                    }
                    catch (class_151 class_1512) {
                        throw CommandImpl16.a(class_1512);
                    }
                    bl2 = false;
                }
                return bl2;
                class_1429 class_14292 = (class_1429)class_12972;
                try {
                    try {
                        try {
                            try {
                                bl = class_14292.method_6482();
                                if (string == null) break block15;
                                if (bl) {
                                }
                                break block16;
                            }
                            catch (class_151 class_1513) {
                                throw CommandImpl16.a(class_1513);
                            }
                            bl = class_14292.method_6109();
                            if (string == null) break block15;
                        }
                        catch (class_151 class_1514) {
                            throw CommandImpl16.a(class_1514);
                        }
                        if (!bl) {
                        }
                        break block16;
                    }
                    catch (class_151 class_1515) {
                        throw CommandImpl16.a(class_1515);
                    }
                    return (2 ^ 3) != 0;
                }
                catch (class_151 class_1516) {
                    throw CommandImpl16.a(class_1516);
                }
            }
            bl = false;
        }
        return bl;
    }

    private boolean field623(class_1429 class_14292, class_1799 object) {
        boolean bl;
        block19: {
            block20: {
                boolean bl2;
                block21: {
                    block22: {
                        boolean bl3;
                        block23: {
                            long l = b ^ 0x7B690D397F60L;
                            String string = oeaCommand.field301();
                            CommandImpl16 c_E86424 = object2;
                            Object object2 = object;
                            object = c_E86424;
                            try {
                                block24: {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                bl = class_14292 instanceof class_1496;
                                                                if (string == null) break block19;
                                                                if (bl) {
                                                                }
                                                                break block20;
                                                            }
                                                            catch (class_151 class_1512) {
                                                                throw CommandImpl16.a(class_1512);
                                                            }
                                                            bl2 = ((class_1496)class_14292).method_6727();
                                                            if (string == null) break block21;
                                                        }
                                                        catch (class_151 class_1513) {
                                                            throw CommandImpl16.a(class_1513);
                                                        }
                                                        if (bl2) {
                                                        }
                                                        break block22;
                                                    }
                                                    catch (class_151 class_1514) {
                                                        throw CommandImpl16.a(class_1514);
                                                    }
                                                    bl3 = ((class_1799)object2).method_31574(class_1802.field_8463);
                                                    if (string == null) break block23;
                                                }
                                                catch (class_151 class_1515) {
                                                    throw CommandImpl16.a(class_1515);
                                                }
                                                if (!bl3) {
                                                }
                                                break block24;
                                            }
                                            catch (class_151 class_1516) {
                                                throw CommandImpl16.a(class_1516);
                                            }
                                            bl2 = ((class_1799)object2).method_31574(class_1802.field_8071);
                                            if (string == null) break block21;
                                        }
                                        catch (class_151 class_1517) {
                                            throw CommandImpl16.a(class_1517);
                                        }
                                        if (!bl2) break block22;
                                    }
                                    catch (class_151 class_1518) {
                                        throw CommandImpl16.a(class_1518);
                                    }
                                }
                                bl3 = true;
                            }
                            catch (class_151 class_1519) {
                                throw CommandImpl16.a(class_1519);
                            }
                        }
                        return bl3;
                    }
                    bl2 = false;
                }
                return bl2;
            }
            bl = class_14292.method_6481((class_1799)object2);
        }
        return bl;
    }

// [decompilation] body replaced: obfuscated control flow
    @CommandExecutor
    @CommandExecutor$Argument(value={"range"})
    private String field323(Optional<Double> var1_1) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public CommandImpl16() {
        super("breed", "Breeds animals around you");
        long l = b ^ 0x4BB728E59986L;
        CommandImpl16 c_E86424 = this;
        long unused0 = 0x6C7A069B3A34AF32L ^ l;
        long unused1 = 0x1C950BD939C12A08L ^ l;
        CommandImpl16 c_E864242 = this;
        this.string102 = new CopyOnWriteArrayList<class_1297>();
        this.invoke86 = -1;
        c_E86424.field89 = null;
        c_E86424.field133 = 3.0;
        RusherhackImpl49.invoke132.subscribe(this);
    }

    private boolean field41(class_1429 object) {
        Object object2;
        block12: {
            int n;
            block13: {
                CallSite callSite;
                long l;
                block10: {
                    Object object3;
                    block11: {
                        l = b ^ 0x3E8060EC1AF0L;
                        callSite = CommandImpl16.b("\u00e9", (long)-8231501068493561577L, (long)l);
                        CommandImpl16 c_E86424 = object3;
                        object3 = object;
                        object = c_E86424;
                        try {
                            try {
                                object2 = CommandImpl16.b("\u00ea", (Object)object, (Object)object3, (long)-8226654656955792536L, (long)l);
                                if (callSite == null) break block10;
                                if (object2 == false) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw CommandImpl16.b("\u00e9", (Object)class_1512, (long)-8224500507209245206L, (long)l);
                            }
                            return (3 & 4) != 0;
                        }
                        catch (class_151 class_1513) {
                            throw CommandImpl16.b("\u00e9", (Object)class_1513, (long)-8224500507209245206L, (long)l);
                        }
                    }
                    boolean bl = 3 >> 1;
                    object2 = CommandImpl16.b("\u00e9", arg_0 -> ((CommandImpl16)object).lambda$canBreedAnimal$2((class_1429)object3, arg_0), (boolean)bl, (boolean)bl, (long)-8223662771186044589L, (long)l);
                }
                try {
                    try {
                        n = -1;
                        if (callSite == null) break block12;
                        if (object2 != n) {
                        }
                        break block13;
                    }
                    catch (class_151 class_1514) {
                        throw CommandImpl16.b("\u00e9", (Object)class_1514, (long)-8224500507209245206L, (long)l);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1515) {
                    throw CommandImpl16.b("\u00e9", (Object)class_1515, (long)-8224500507209245206L, (long)l);
                }
            }
            object2 = false;
            n = 1;
        }
        return (boolean)object2;
    }

    @Subscribe
    private void string4(EventRender3D eventRender3D) {
        CallSite callSite;
        long l;
        block8: {
            CallSite callSite2;
            CallSite callSite4;
            l = b ^ 0x7E6DD51C8560L;
            CallSite callSite3 = CommandImpl16.b("\u00e9", (long)1320563554105032327L, (long)l);
            CommandImpl16 c_E86424 = callSite4;
            try {
                if (CommandImpl16.b("\u00ea", (Object)CommandImpl16.b("\u00c3", (Object)c_E86424, (long)1318900987444432600L, (long)l), (long)1317521860643789176L, (long)l) != false) {
                    return;
                }
            }
            catch (class_151 class_1512) {
                throw CommandImpl16.b("\u00e9", (Object)class_1512, (long)1318697830234538618L, (long)l);
            }
            callSite4 = CommandImpl16.b("\u00ea", (Object)eventRender3D, (long)1320244908103670519L, (long)l);
            CommandImpl16.b("\u00ea", (Object)callSite4, (Object)CommandImpl16.b("\u00ea", (Object)eventRender3D, (long)1320390145708563167L, (long)l), (long)1318043099863088448L, (long)l);
            CallSite callSite5 = callSite2 = CommandImpl16.b("\u00ea", (Object)CommandImpl16.b("\u00c3", (Object)c_E86424, (long)1318900987444432600L, (long)l), (long)1319753721845322275L, (long)l);
            while (CommandImpl16.b("\u00ea", (Object)callSite5, (long)1318416319590559669L, (long)l) != false) {
                boolean bl;
                class_1297 class_12972;
                CallSite callSite6;
                class_1297 class_12973;
                block10: {
                    block9: {
                        class_12973 = (class_1297)((Object)CommandImpl16.b("\u00ea", (Object)callSite2, (long)1317334624078558961L, (long)l));
                        try {
                            try {
                                callSite = callSite4;
                                if (callSite3 == null) break block8;
                                class_1297 class_12974 = class_12973;
                                callSite6 = CommandImpl16.b("\u00ea", (Object)eventRender3D, (long)1319080397322603555L, (long)l);
                                class_12972 = class_12974;
                                if (CommandImpl16.b("\u00c3", (Object)c_E86424, (long)1317682773559951355L, (long)l) != class_12974) break block9;
                            }
                            catch (class_151 class_1513) {
                                throw CommandImpl16.b("\u00e9", (Object)class_1513, (long)1318697830234538618L, (long)l);
                            }
                            bl = 3 >> 1;
                            break block10;
                        }
                        catch (class_151 class_1514) {
                            throw CommandImpl16.b("\u00e9", (Object)class_1514, (long)1318697830234538618L, (long)l);
                        }
                    }
                    bl = false;
                }
                CommandImpl16.b("\u00ea", (Object)callSite, (Object)class_12972, (float)callSite6, (boolean)bl, (boolean)true, (int)CommandImpl16.b("\u00ea", (Object)CommandImpl16.b("\u00e9", (Object)CommandImpl16.b("\u00ea", (Object)CommandImpl16.b("c", (long)1319189508792043978L, (long)l), (Object)class_12973, (Object)CommandImpl16.b("c", (long)1319283866694265202L, (long)l), (long)1319459997403465192L, (long)l), (float)0.2f, (long)1320513555035723548L, (long)l), (long)1318135851072605592L, (long)l), (long)1318332030741724444L, (long)l);
                callSite5 = callSite2;
            }
            callSite = callSite4;
        }
        CommandImpl16.b("\u00ea", (Object)callSite, (long)1321402673363016497L, (long)l);
    }

    private /* synthetic */ boolean lambda$onUpdate$1(class_1429 class_14292, class_1799 object) {
        CallSite callSite;
        block5: {
            long l;
            block6: {
                l = b ^ 0x6F22C57CE1CEL;
                String string = oeaCommand.field301();
                CommandImpl16 c_E86424 = object2;
                Object object2 = object;
                object = c_E86424;
                try {
                    try {
                        callSite = CommandImpl16.b("\u00ea", (Object)object2, (long)8568772565234825330L, (long)l);
                        if (string == null) break block5;
                        if (callSite != false) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw CommandImpl16.a(class_1512);
                    }
                    return 5 >> 3;
                }
                catch (class_151 class_1513) {
                    throw CommandImpl16.a(class_1513);
                }
            }
            callSite = CommandImpl16.b("\u00ea", (Object)object, (Object)class_14292, (Object)object2, (long)8566934128278288906L, (long)l);
        }
        return (boolean)callSite;
    }

    @Subscribe
    private void field29(EventUpdate object) {
        block38: {
            Object object2;
            CallSite callSite;
            long l;
            block39: {
                CallSite callSite2;
                block37: {
                    CallSite callSite3;
                    Object object3;
                    int n;
                    Object object7;
                    block36: {
                        CallSite callSite4;
                        block35: {
                            CallSite callSite5;
                            block33: {
                                Object object4;
                                block34: {
                                    Object object5;
                                    block31: {
                                        block32: {
                                            Object object6;
                                            block29: {
                                                block30: {
                                                    l = b ^ 0x3E0155FB8804L;
                                                    callSite2 = CommandImpl16.b("\u00e9", (long)2249501708908950499L, (long)l);
                                                    CommandImpl16 c_E86424 = object7;
                                                    object7 = object;
                                                    Object object8 = object = c_E86424;
                                                    CallSite callSite6 = CommandImpl16.b("\u00ea", (Object)object8, (long)2245740983017561018L, (long)l);
                                                    CommandImpl16.b("\u00d4", (Object)object8, (class_1429)((Object)callSite6), (long)2246480293958922911L, (long)l);
                                                    object7 = callSite6;
                                                    if (callSite6 == null) {
                                                        return;
                                                    }
                                                    boolean bl = 4 ^ 5;
                                                    object5 = callSite5 = CommandImpl16.b("\u00e9", arg_0 -> ((CommandImpl16)object).lambda$onUpdate$1((class_1429)object7, arg_0), (boolean)bl, (boolean)bl, (long)2246081008892797863L, (long)l);
                                                    try {
                                                        try {
                                                            object6 = -1;
                                                            if (callSite2 == null) break block29;
                                                            if (object5 != object6) break block30;
                                                        }
                                                        catch (class_151 class_1512) {
                                                            throw CommandImpl16.b("\u00e9", (Object)class_1512, (long)2245243271663210270L, (long)l);
                                                        }
                                                        CommandImpl16.b("\u00ea", (Object)CommandImpl16.b("\u00c3", (Object)object, (long)2245586582233842620L, (long)l), (Object)object7, (long)2245931381191631683L, (long)l);
                                                        return;
                                                    }
                                                    catch (class_151 class_1513) {
                                                        throw CommandImpl16.b("\u00e9", (Object)class_1513, (long)2245243271663210270L, (long)l);
                                                    }
                                                }
                                                CommandImpl16.b("\u00ea", (Object)CommandImpl16.b("\u00e9", (long)2247076895365991341L, (long)l), (Object)object7, (long)2246230967393180681L, (long)l);
                                                CallSite callSite7 = CommandImpl16.b("\u00ea", (Object)object, (Object)object7, (Object)CommandImpl16.b("\u00ea", (Object)CommandImpl16.b("\u00c3", (Object)CommandImpl16.b("c", (long)2242984523833593311L, (long)l), (long)2246695755990034376L, (long)l), (long)2248941767223333158L, (long)l), (long)2245479892432311232L, (long)l);
                                                Object object5 = callSite7;
                                                object5 = callSite7;
                                            }
                                            n = object6;
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (callSite2 == null) break block31;
                                                            if (object5 != false) break block32;
                                                        }
                                                        catch (class_151 class_1514) {
                                                            throw CommandImpl16.b("\u00e9", (Object)class_1514, (long)2245243271663210270L, (long)l);
                                                        }
                                                        object5 = CommandImpl16.b("\u00ea", (Object)object, (Object)object7, (Object)CommandImpl16.b("\u00ea", (Object)CommandImpl16.b("\u00c3", (Object)CommandImpl16.b("c", (long)2242984523833593311L, (long)l), (long)2246695755990034376L, (long)l), (long)2242910878468196522L, (long)l), (long)2245479892432311232L, (long)l);
                                                        if (callSite2 == null) break block31;
                                                    }
                                                    catch (class_151 class_1515) {
                                                        throw CommandImpl16.b("\u00e9", (Object)class_1515, (long)2245243271663210270L, (long)l);
                                                    }
                                                    if (object5 != false) break block32;
                                                }
                                                catch (class_151 class_1516) {
                                                    throw CommandImpl16.b("\u00e9", (Object)class_1516, (long)2245243271663210270L, (long)l);
                                                }
                                                object5 = 4 ^ 5;
                                                break block31;
                                            }
                                            catch (class_151 class_1517) {
                                                throw CommandImpl16.b("\u00e9", (Object)class_1517, (long)2245243271663210270L, (long)l);
                                            }
                                        }
                                        object5 = false;
                                    }
                                    object4 = object5;
                                    try {
                                        callSite4 = CommandImpl16.b("\u00ea", (Object)CommandImpl16.b("\u00e9", (long)2247076895365991341L, (long)l), (Object)object7, (long)2245299612608170596L, (long)l);
                                        if (callSite2 == null) break block33;
                                        if (callSite4 != false) break block34;
                                    }
                                    catch (class_151 class_1518) {
                                        throw CommandImpl16.b("\u00e9", (Object)class_1518, (long)2245243271663210270L, (long)l);
                                    }
                                    return;
                                }
                                callSite4 = object4;
                            }
                            try {
                                try {
                                    if (callSite2 == null) break block35;
                                    if (callSite4 == false) break block36;
                                }
                                catch (class_151 class_1519) {
                                    throw CommandImpl16.b("\u00e9", (Object)class_1519, (long)2245243271663210270L, (long)l);
                                }
                                CallSite callSite4 = callSite5;
                                callSite4 = callSite4;
                                CommandImpl16.b("\u00d4", (Object)object, (int)callSite8, (long)2246443699082105676L, (long)l);
                            }
                            catch (class_151 class_15110) {
                                throw CommandImpl16.b("\u00e9", (Object)class_15110, (long)2245243271663210270L, (long)l);
                            }
                        }
                        CommandImpl16.b("\u00e9", (int)callSite4, (int)CommandImpl16.b("\u00e9", (long)2243187820035068403L, (long)l), (long)2247921075746928283L, (long)l);
                    }
                    try {
                        object3 = object7;
                        callSite3 = n != 0 ? CommandImpl16.b("c", (long)2249243044003399998L, (long)l) : CommandImpl16.b("c", (long)2245060184512122700L, (long)l);
                    }
                    catch (class_151 class_15111) {
                        throw CommandImpl16.b("\u00e9", (Object)class_15111, (long)2245243271663210270L, (long)l);
                    }
                    try {
                        try {
                            CommandImpl16.b("\u00e9", (Object)object3, (Object)callSite3, (long)2245414669764700397L, (long)l);
                            CommandImpl16.b("\u00ea", (Object)CommandImpl16.b("\u00c3", (Object)object, (long)2245586582233842620L, (long)l), (Object)object7, (long)2245931381191631683L, (long)l);
                            CommandImpl16.b("\u00d4", (Object)object, null, (long)2246480293958922911L, (long)l);
                            callSite = CommandImpl16.b("\u00ea", (Object)CommandImpl16.b("\u00c3", (Object)object, (long)2245586582233842620L, (long)l), (long)2246319067518145564L, (long)l);
                            if (callSite2 == null) break block37;
                            if (callSite == false) break block38;
                        }
                        catch (class_151 class_15112) {
                            throw CommandImpl16.b("\u00e9", (Object)class_15112, (long)2245243271663210270L, (long)l);
                        }
                        callSite = CommandImpl16.b("\u00c3", (Object)object, (long)2246443699082105676L, (long)l);
                    }
                    catch (class_151 class_15113) {
                        throw CommandImpl16.b("\u00e9", (Object)class_15113, (long)2245243271663210270L, (long)l);
                    }
                }
                try {
                    try {
                        object2 = -1;
                        if (callSite2 == null) break block39;
                        if (callSite == object2) break block38;
                    }
                    catch (class_151 class_15114) {
                        throw CommandImpl16.b("\u00e9", (Object)class_15114, (long)2245243271663210270L, (long)l);
                    }
                    callSite = CommandImpl16.b("\u00c3", (Object)object, (long)2246443699082105676L, (long)l);
                    object2 = CommandImpl16.b("\u00e9", (long)2243187820035068403L, (long)l);
                }
                catch (class_151 class_15115) {
                    throw CommandImpl16.b("\u00e9", (Object)class_15115, (long)2245243271663210270L, (long)l);
                }
            }
            CommandImpl16.b("\u00e9", (int)callSite, (int)object2, (long)2247921075746928283L, (long)l);
        }
    }

    private /* synthetic */ boolean lambda$execute$0(double d, class_1297 object) {
        double d2;
        block11: {
            block12: {
                long l = b ^ 0x51A521612DAAL;
                String string = oeaCommand.field301();
                CommandImpl16 c_E86424 = object2;
                Object object2 = object;
                object = c_E86424;
                try {
                    try {
                        try {
                            double d3 = (double)Globals.mc.field_1724.method_5739((class_1297)object2) - d;
                            d2 = d3 == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1);
                            if (string == null) break block11;
                            if (d2 > 0) break block12;
                        }
                        catch (class_151 class_1512) {
                            throw CommandImpl16.a(class_1512);
                        }
                        d2 = (double)(object2 instanceof class_1429);
                        if (string == null) break block11;
                    }
                    catch (class_151 class_1513) {
                        throw CommandImpl16.a(class_1513);
                    }
                    if (d2 == false) break block12;
                }
                catch (class_151 class_1514) {
                    throw CommandImpl16.a(class_1514);
                }
                object2 = (class_1429)object2;
                try {
                    try {
                        d2 = (double)((CommandImpl16)object).field41((class_1429)object2);
                        if (string == null) break block11;
                        if (d2 != false) {
                        }
                        break block12;
                    }
                    catch (class_151 class_1515) {
                        throw CommandImpl16.a(class_1515);
                    }
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1516) {
                    throw CommandImpl16.a(class_1516);
                }
            }
            d2 = 0.0;
        }
        return (boolean)d2;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static String b(byte[] byArray) {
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4948;
        if (d[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])g.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/CommandImpl16", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes("ISO-8859-1");
            CommandImpl16.d[n2] = CommandImpl16.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CommandImpl16.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl16" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = h[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 45;
            case 1 -> 16;
            case 2 -> 31;
            case 3 -> 25;
            case 4 -> 48;
            case 5 -> 40;
            case 6 -> 18;
            case 7 -> 21;
            case 8 -> 1;
            case 9 -> 58;
            case 10 -> 52;
            case 11 -> 26;
            case 12 -> 35;
            case 13 -> 8;
            case 14 -> 14;
            case 15 -> 51;
            case 16 -> 32;
            case 17 -> 46;
            case 18 -> 61;
            case 19 -> 23;
            case 20 -> 41;
            case 21 -> 47;
            case 22 -> 49;
            case 23 -> 12;
            case 24 -> 63;
            case 25 -> 11;
            case 26 -> 39;
            case 27 -> 27;
            case 28 -> 7;
            case 29 -> 10;
            case 30 -> 29;
            case 31 -> 33;
            case 32 -> 55;
            case 33 -> 62;
            case 34 -> 34;
            case 35 -> 19;
            case 36 -> 57;
            case 37 -> 56;
            case 38 -> 22;
            case 39 -> 20;
            case 40 -> 36;
            case 41 -> 44;
            case 42 -> 0;
            case 43 -> 3;
            case 44 -> 15;
            case 45 -> 37;
            case 46 -> 30;
            case 47 -> 50;
            case 48 -> 24;
            case 49 -> 4;
            case 50 -> 42;
            case 51 -> 43;
            case 52 -> 5;
            case 53 -> 9;
            case 54 -> 60;
            case 55 -> 28;
            case 56 -> 54;
            case 57 -> 38;
            case 58 -> 59;
            case 59 -> 2;
            case 60 -> 6;
            case 61 -> 17;
            case 62 -> 53;
            default -> 13;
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
        CommandImpl16.i[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = h;
        h[0] = "\"^\u0011r\u000f.\"^\u0006.\u0003!8\u0015\u00060\u00034?dThP~";
        objectArray[1] = "G'I;\u0018\u0014G'^g\u0014\u001b]l^y\u0014\u000eZ\u001d\f\"LD";
        objectArray[2] = Boolean.TYPE;
        CommandImpl16.i[2] = "java/lang/Boolean";
        objectArray[3] = "\u001aB\\\u0015q?\u001aBKI}0\u0000\tKW}%\u0007x\u0019\u0003,d";
        objectArray[4] = "2-(\u0007\u0014\u00052-?[\u0018\n(f?E\u0018\u001f/\u0017m\u001e@^";
        objectArray[5] = "iX:\u001fL\u0015iX-C@\u001as\u0013-]@\u000ftb\u007f\u0005\u0018J";
        objectArray[6] = "Q0pAH2M*r\u001dR&])9\fV.[,cAS*N.9\u0087";
        objectArray[7] = "a\"Wb\u0000-a\"@>\f\"{i@ \f7|\u0018\u0012y\\";
        objectArray[8] = "*H\u0012I\r'6R\u0010\u0015\u00173&Q[\u0004\u0013; T\u0001I\u0016?5V[\u015f";
        objectArray[9] = "qOwr\u0017\u001bz@f=j\u0003iGot";
        objectArray[10] = "i\r\u001b|iLu\u0017\u0019 sXe\u0014R1tKcQ\u0019$~WrQ9$~Wr=\t!";
        objectArray[11] = "D\ntS,vO\u0005e\u001cMxD\u000eaF";
        objectArray[12] = Void.TYPE;
        CommandImpl16.i[12] = "java/lang/Void";
        objectArray[13] = Double.TYPE;
        CommandImpl16.i[13] = "java/lang/Double";
        objectArray[14] = Integer.TYPE;
        CommandImpl16.i[14] = "java/lang/Integer";
        objectArray[15] = ">?Q\u0015CU\"%SIYA2&\u0018X]I4#B\u0015\u046e";
        objectArray[16] = "\u000by8{8\u0012\u0000v)4R\u0011\u0014z\"\u007f";
        objectArray[17] = "7\"HX\u00190+8J\u0004\u0003$;;\u0001\u0015\u0007,=>[X\n51~]\u0013\u0005!=\"\u0001$\u000e+<5]5\u0004+,5W\u0002";
        objectArray[18] = "\u00113\b+5\u0003\u00113\u001fw9\f\u000bx\u001fi9\u0019\f\tK1n";
        objectArray[19] = "uWz7X\u0017uWmkT\u0018o\u001cmuT\rhm=(\u0005";
        objectArray[20] = "C\u0016\u000be\u0002t]\u001e\u0011*cq]\u001e\u0012jMm";
        objectArray[21] = "}?2\u001b\u0019\u0001a%0G\u0003\u0015q&{V\u0007\u001dw#!\u001b\n\u0004{c A\u0002\u0018ac\u0002Z\u0019\u0018v\u0018!\\\u0007\u0007";
        objectArray[22] = "\u0011&T4\u0003V\u000f.N{KV\u0015$V<BMU\u0017P0IJ\u0018&V0";
        objectArray[23] = "9M\u0012\u0006?&'E\bI]: X";
        objectArray[24] = "zV\u0007,stfL\u0005pi`vONansp\n\u0015vhmf\n6gsr|K\u000e";
        objectArray[25] = "\f^hgB\u0019\f^\u007f;N\u0016\u0016\u0015\u007f%N\u0003\u0011d*z\u0017";
        objectArray[26] = "c;u9f\u000e}3ov\u000b\u0014e6f;<\u0012f4";
        objectArray[27] = "TC8;\u0000vHY:g\u001abXZqv\u001ej^_+;\u0013sR\u001f\u0018y\u001daZ],";
        objectArray[28] = "]ml\u0016+\\AwnJ1HQt%[5@Wq\u007f\u00168Y[1nN<GFl%J<GVzy\u0016\u001c_Wq\u007fj<GVzy";
        objectArray[29] = Float.TYPE;
        CommandImpl16.i[29] = "java/lang/Float";
        objectArray[30] = "~\u0017\t\t,`b\r\u000bU6tr\u000e@D2|t\u000b\u001a\t?exK\u001cB0qt\u0017@n\fp\u007f\u0001\u000bU;g\"!";
        objectArray[31] = "i(\u0015\\\u000b*u2\u0017\u0000\u0011>e1\\\u0011\u00156c4\u0006\\\u00102v6\\\u0114";
        objectArray[32] = "\u001a\u001bC[Xg\u001a\u001bT\u0007Th\u0000PT\u0019T}\u0007!\u0003@\r9";
        objectArray[33] = "kL\u0002\u0005\u0000\u0005wV\u0000Y\u001a\u0011gUKH\u001e\u0019aP\u0011\u0005\u0013\u0000m\u0010\u0000]\u0017\u001epMKY\u0017\u001e`[\u0017\u00057\u0006aP\u0011y\u0017\u001e`[\u0017\u00186";
        objectArray[34] = "~O\u0016:)~cZN\u0018hs{\\";
        objectArray[35] = "]\u0019EYA@C\u0011_\u0016&AR\nRL\u0000G";
        objectArray[36] = "\f!m53~\f!zi?q\u0016jzw?d\u0011\u001b()g ";
        objectArray[37] = "q@\u0002`},mZ\u0000<g8}YK-`+{\u001c\u0010:f5m\u001c&!c6lg\u0011'c*";
        objectArray[38] = "S'/4\u0005\u0015O=-h\u001f\u0001_>fy\u001b\tY;<4\u0016\u0010U{;c\u0004\u0014Y8fY\u0018\fS';>4\u000fP::W\u0018\u0004Y";
        objectArray[39] = "t\nft~?h\u0010d(d+x\u0013/9`#~\u0016utm:rVt.e&hVH4z/u\fn(u\u001fo\u0011m)";
        objectArray[40] = "'=\u0006X\u007f\u0004'=\u0011\u0004s\u000b=v\u0011\u001as\u001e:\u0007CD$U";
        objectArray[41] = "\u0004\u00192]\u00130\u0018\u00030\u0001\t$\b\u0000{\u0010\r,\u000e\u0005!]\u00ab";
        objectArray[42] = "=\tH='\u0014!\u0013Ja=\u00001\u0010\u0001p9\b7\u0015[=4\u0011;U\\j&\u00157\u0016\u0001Z\u0007\u000e&\u001a[z:\u000f\u001f\u001aAr2\u0004 ";
        objectArray[43] = "N!y\u0003<\u0016R;{_&\u0002B80N\"\nD=j\u0003/\u0013H}LX=\u000bD!VL-\b`\u0003W";
        objectArray[44] = "yTZC\u000b9yJWZe\u00a4ERXV\u0019&,TB\ter}GM^\u001994HZ8";
        objectArray[45] = "K}\u000b\bUB@mGW*\u0002Nv\u0003cN\u001eMd{QA\u0000Q{\u001f\u0002M\u0012\b\u001f\u0012SS\u0019U{A_A@1/\u001bB\u0012\u0010]&\u001fT\u0015y";
        objectArray[46] = "\u0006\u0003AQ3%X\t\u0000Z\u000b8\u0004U|\fk/ZP\u0010\u0005o9]9";
        objectArray[47] = "E\u000f:_ic\u0015^:]P-FUx@\u0017=/\u0000oB(*HIzC SE\u000f:_ic\u0015^:]P";
        objectArray[48] = "\u0014-]1V'DlS`17V{IbK-A|29X,W-UhZ,\u0010\u0011\u0002iKtB}\u000bm]s+";
        objectArray[49] = "G]@\u007fjQRW_a\u0017LAS^v{~\u0012\u001f\u000e.')\u0016\u0017NtqU]^Ac\u0017";
        objectArray[50] = "1Ls#\u000bq$Fl=vl7Bm*\u001a^d\u00062|vu0Rh<IufG\r";
        objectArray[51] = "E\t\rD\u001cIA\u000b\u001a\u0019b\\K@\u0010t\u000bLSR\u0019\u0010X@A\u000b}";
        objectArray[52] = "V>8\u0018_?P$gdT;O.1\bfh\nvgd\u000bnC+0\u0018@'L<V";
        objectArray[53] = "wKRvD=zQU{~?zD[p)h%\u0019\u0000\u001c\u001e j[^s\u0000?!M";
        objectArray[54] = "q\\'H> u^0\u0015@/b\n-\u0011<)dg0\u0017xqf\f&\u0014:3\u001e";
        objectArray[55] = "C\u0011\u0017wxzG\u0013\u0000*\u0006}@F.#b\u0014M\u0013\r+8f^Z\u0004&\u0006.\u0014Z\u0002!ze]U\u0015G";
        objectArray[56] = "\u00033r'a\u001aSbr%XF\u000ep'15t\u0000i08X\u001b\u0003b5,?R\u0016c=U";
        objectArray[57] = "^SU}<rC\u000fV\u007fEp]\u0002Q<=e]\u0006Q,4\f@RV\"+lN\u0001[:Eo^\u0013\u0006996\\PRG\"5F\u000eY',fK\u00167";
        objectArray[58] = "\u000f\b'{MA\tR?&<\u02b22P:8CPR\u0004'$Z=";
        objectArray[59] = "s*\u001av}|~)\u0001-\u001d\u0544\u001az\\)%eq*\u001d't";
        objectArray[60] = "$\u000fZ\u0004b<\"\u0015\u0005xi8=\u001fS\u0014[k}O\u000ex6m1\u001aR\u0004}$>\r4";
        objectArray[61] = "\u001eXYL]s\u001b\u000fXS`f\u0015\u001f`L\u0006e\u0015\u0019W[`mB^W\u0019\u00103H\u001f\\!";
        objectArray[62] = "f\"7 iSto*'\u0002\u0003|~(wUP-*t\u001by\\f('%k\u0011{/";
        objectArray[63] = "e<P\u0010=\u000b`kQ\u000f\u0000\u001en{v\u0014|\u000bbwh\u0001i\u001a`\u0007V\u0000:O\u007ff\\G8\u0001\u0003";
        objectArray[64] = "\"N\u0016>/^8ODyD\u046aYH\u000ez4\u0004i\u0010\u00188x9\"\u001e\u0004|/\u00070S\u0019{D\u0003a_\u001a!8H(P\rG";
        objectArray[65] = "A\f\u000f#\u0004b@\u0018A!`4A\u0000s5\u001c:P\u001dS(`5S\u0004U.\\$H\u0015BS\u000f`\\L@=\u000bbK\u0011>";
        objectArray[66] = "\u0019tfL@\u000b\u0019jkU.\u0455%x/G\u001e\u0004K|-PC";
        objectArray[67] = "k@\u001dNq\u000ek^\u0010W\u001f\u051bWF\u001f[c\u0011>@\u0005\u0004\u001f\u0003=O\nD \u0003kZo\u000f'\u000f2E\u0013Dn\u0000%#";
        objectArray[68] = "\u0000\u001e\fu\u000fc\r\u0013\u0013}w%oF\u0001j\bd\u000f\u0012\u001cv\u0011\tQ\u001a\u001dk\u001ai\u0005\u0007\u0001rw";
        objectArray[69] = "}yI/flo4T(\r<g%VxZo6p\u0002\u0014vc}sY*d.`t";
        objectArray[70] = "Jd\u0012pmRJaGp\u0000RMZOucRPqan\u0000TG#X/0\fQa\u0014\u0012:\u000bF{NnqBIl(";
        objectArray[71] = "[6\u0013kqg[(\u001er\u001f\u007fgh\u000babk\r,\u0013/f\u0016Z?\u0010mb|\u001e'^i\u001f";
        objectArray[72] = "V-p\u0005{\u0018\u0014fr\u0013J(s\u001f\u0012=\u0001sV-p\u0005{\u0018\u0014fr\u0013";
        objectArray[73] = "`;\u001c3<*d9\u000bnB>be\u000b}/D?i\f\u007f~#nk\f8B~7p\te>5~\u007f\u001e\u0003";
        objectArray[74] = "\\3:|;#\u0004-ds\u0005tU2\u0018uyzD?\u001eta|BN2b8k\u0005~jtz'87.-|*Sue/j\u001b_w4vk{Q$9n\u0005";
        objectArray[75] = "bwo\u001e9@ig#AF\u0015ysso:\u0016}\u0015qQ>\u0010e)`J/\u0007\u0018/'^#\u001dddnQ4{\"-oK \u0007id`\\F\u0012sl\u007fJ\"A\u007f~&.";
        objectArray[76] = "uVF4\u0011\buHK-\u007f\u01a6IPD!\u0003\u0017 V^~\u007f";
        objectArray[77] = "\u0019\u0013]mDG\u001e\u001f_?=\u0010\u0016\u001dhoG\u0003\u001a\bTZ\\\u0014\u0018\u001a0eD\u0007J\u001fL<FD\u001ea";
        objectArray[78] = "0%t9Hnh;*6v\u00a2T<f9\u0019hldxg\u0016";
        objectArray[79] = "P}\t\u0016=]VgVj6YIm\u0000\u0006\u0004\n\t=^j/^Yh\u0016U/\bL\r]R#QSq\u0016\u001b,F5";
        objectArray[80] = "$=qO;\u001e)-'\u0016R[N}}\t-\u001a.)`\u00154wp!a\b?\u0017$<}\u0011R";
        objectArray[81] = "u%;`Xpu;6y6\u0127I#9uJo %#*";
        objectArray[82] = "I<>\u007f\r[D&9r7YD37y`\u000e\u001ado\u0015\\E[0.mIOD.";
        objectArray[83] = "}\u0006T\u0018\u0018%q\f_\u0015&!j&Q\tKF \u0002U\u000e\u001a!q\u0000UI&vy\u000bINA'{\u000b\u000er";
        objectArray[84] = "-\u0011,\rf\u001a;\u0012nO\u001e\u0017'\u000eh2.\u0018*\u0002(U\u007f\u001a*E\u0014";
        objectArray[85] = "#x.\u00122h#}{\u0012_t'n}\f2S8~}\f>n9\u0002s\u0001byb2+\u0017 5_2t\ng`3;p\u001c`\t";
        objectArray[86] = "U qQd&U>|H\n\u044bi*hSj3\rydA3";
        objectArray[87] = "\u0003o\"f\u0006\u0019\u0007m5;x\u0016\u0017\u00197.\u0004\u0006lnj&\u001d\u0011\u0010%#)\nw";
        objectArray[88] = "vFr\"awv\u0010gGu%vLy+Gs3\u0011!{\u0010rxI{6+*aAeG*pzIx;a9u^\u001e";
        objectArray[89] = "6]\u0019&\u0019[6I\u00145p\u0004'\\',\f\u00026A\u001a-5\u0002,I\u0012&\nk6ZG)\u001d\n6_\u0012)p";
        objectArray[90] = "?ooW\u0010{ae.\\(g!<-pO{[2#\u0007X6kj5E\u0014\u000b8,*\u000bVwa.i_(1c%7\\Tz** :\u00123+04FYz$'RSCr;16\u0000O`bUbZR329k^D4[";
        objectArray[91] = "\u001d\u0005hm\u0002<\u000b\u0006*/z7\u0013\u0011\u0016?\n+zPh\"\u001f1\u0006\u001b!-\bW";
        objectArray[92] = "f`^%q/,x_(\u001b>=iTtL``:\u000b\u0018!\"9aA#y;1\u007f";
        objectArray[93] = "FK[;\u0001+FUV\"o\u013dz\u0019C/\u0017#\u001dPV.\u001f";
        objectArray[94] = "}V(3\u0017\u001e#\\i8/\u0004t\u0003t8/\u000bdV+\"N\u0001#Te^\u001f\u000ecT|2\u0016\nuS\u0015";
        objectArray[95] = "<\rZ\u001fPT2^W\u0007>[6Ha5t42_B\u001aZPaSPC>";
        objectArray[96] = "\f\"\u0019qz\t\u00072U.\u0005]\u001b<2,a_\u001d<\u0004-EU\n*\u0000;^V\u0011<i(nK\u0016$\r{bYO@";
        objectArray[97] = "\u000f!Q'ds\u000f?\\>\n\u03833%Raz?\u0003}D#6\u0002\tzS9l~B3\\.\n";
        objectArray[98] = "\b\u0005>e4\u0010B\u001d?h^\u0001S\f44\t_\n^iXd\u001dW\u0004!c<\u0004_\u001a";
        objectArray[99] = "\u0019\u001d9*\u001eRN\u000e>{b]O\u001b'$\u000eo\u001cX}|b\u0002\u001a\u0017\"%\u001eIS\u00185C";
        objectArray[100] = "\u0010KBze\u0004\u0005A]d\u0018\u0019\u0016E\\st+E\u0001\u0000+\u0018\u0000\u0011UYe'\u0000G@<";
        objectArray[101] = "EW|w\u0017eE\u0001i\u0012\u00037E]w~1e\b\u0003(\u0012\\bIXvn\u0017+FO\u0010";
        objectArray[102] = ")$hx9&<.wfD;/*vq(\t\u007fi-'D93kf+ta%)*\u0016'':ghj~%y3\u0016";
        Object[] objectArray2 = objectArray;
        objectArray[103] = "n!\u001fI\u0012Tj,\u000eWrVd^\u0013Z\u001fY52\u001e@\u0018T";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = CommandImpl16.m(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                CommandImpl16.h[n] = clazz = Class.forName(i[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field g(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field h(Class clazz, String string, Class clazz2) {
        Field field = CommandImpl16.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = CommandImpl16.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = CommandImpl16.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandImpl16.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandImpl16.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandImpl16.g(clazz3, string2, clazz2)) != null) {
                    CommandImpl16.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandImpl16.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandImpl16.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandImpl16.n(842086352930727L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method g(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method h(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = CommandImpl16.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = CommandImpl16.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = CommandImpl16.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = CommandImpl16.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandImpl16.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandImpl16.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandImpl16.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandImpl16.n(842086352930727L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandImpl16.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandImpl16.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandImpl16.n(842086352930727L, 0L);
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

    private static MethodHandle d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c3' || c == '\u00d4' || c == 'c' || c == 'Y') {
                field = CommandImpl16.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c3' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d4' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'c' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = CommandImpl16.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ea' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CommandImpl16.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl16" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(CommandImpl16.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CommandImpl16.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

