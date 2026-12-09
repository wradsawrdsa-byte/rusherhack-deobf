/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.IntOpenHashSet
 *  it.unimi.dsi.fastutil.ints.IntSet
 */
package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import java.awt.Color;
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
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2382;
import net.minecraft.class_2626;
import net.minecraft.class_2637;
import net.minecraft.class_2680;
import net.minecraft.class_2814;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_2834;
import net.minecraft.class_2841;
import net.minecraft.class_5321;
import net.minecraft.class_6564;
import net.minecraft.class_6880;
import org.rusherhack.client.api.accessors.world.IMixinPalettedContainer;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.events.world.EventChunk$Load;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.ModuleCommand$5;
import org.rusherhack.client.impl.Rusherhack$100;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$242;
import org.rusherhack.client.impl.Rusherhack$304;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class NewChunks
extends ToggleableModule {
    private static final File field276;
    private final BooleanSetting field402;
    private final ColorSetting invoke3;
    private final HashSet<class_1923> field227;
    private boolean field337;
    private final EnumSetting<Rusherhack$304> field251;
    private static final File field274;
    private final HashSet<class_1923> string98;
    private final NullSetting string126;
    private final BooleanSetting string144;
    private final BooleanSetting field98;
    private final BooleanSetting field67;
    private final BooleanSetting decrypt7;
    private final ColorSetting field287;
    private final BooleanSetting string141;
    private final NumberSetting<Integer> method25;
    private final NullSetting s;
    private final IntSet field473;
    private final EnumSetting<Rusherhack$242> decrypt4;
    public static NewChunks field50;
    private final HashMap<class_5321<class_1937>, HashSet<class_1923>> string49;
    private final BooleanSetting field519;
    private final BooleanSetting decrypt;
    private final ColorSetting field616;
    private final BooleanSetting field264;
    private final NumberSetting<Float> field169;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    @Subscribe
    private void field338(EventQuit object) {
        long l = a ^ 0x365ECFF9FDE8L;
        NewChunks module_F6F54C = object2;
        Object object2 = object;
        Object object3 = object = module_F6F54C;
        NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)object3, (long)-16937193382996416L, (long)l), (long)-6511915195350351L, (long)l);
        NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)object3, (long)-6589581095014539L, (long)l), (long)-10560767938971240L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public ModuleCommand field581() {
        NewChunks module_F6F54C = this;
        return new ModuleCommand$5(module_F6F54C, module_F6F54C);
    }

    @Override
    public void onEnable() {
        block4: {
            long l;
            block5: {
                l = a ^ 0x701CD557C165L;
                CallSite callSite = NewChunks.e("\u00f5", (long)-4372663782624578380L, (long)l);
                try {
                    try {
                        if (callSite == null) break block4;
                        if (NewChunks.e("d", (Object)NewChunks.e("r", (long)-4379337131217167667L, (long)l), (long)-4376828731782941166L, (long)l) != null) break block5;
                    }
                    catch (MatchException matchException) {
                        throw NewChunks.e("\u00f5", (Object)matchException, (long)-4372726470811172566L, (long)l);
                    }
                    NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)this, (long)-4373393311746741555L, (long)l), (long)-4366913630833770948L, (long)l);
                }
                catch (MatchException matchException) {
                    throw NewChunks.e("\u00f5", (Object)matchException, (long)-4372726470811172566L, (long)l);
                }
            }
            NewChunks module_F6F54C = this;
            NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)module_F6F54C, (long)-4366854957287943176L, (long)l), (long)-4370957518845836011L, (long)l);
            NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)module_F6F54C, (long)-4373736215095721174L, (long)l), (long)-4370957518845836011L, (long)l);
        }
    }

    private static /* synthetic */ void lambda$onChunkLoad$4(AtomicBoolean object, class_2382 class_23822, class_2680 object2) {
        long l = a ^ 0x8008B9CC311L;
        AtomicBoolean atomicBoolean = object;
        object = object2;
        object2 = atomicBoolean;
        NewChunks.e("\u00fc", (Object)object2, (3 & 5) != 0, (long)-4533456490854913982L, (long)l);
    }

    /*
     * Loose catch block
     * Could not resolve type clashes
     */
    private void field367(class_1923 object) {
        block20: {
            CallSite callSite;
            Object object2;
            Object object3;
            long l;
            block26: {
                block27: {
                    String string;
                    CallSite callSite2;
                    block25: {
                        reference v3;
                        block23: {
                            block24: {
                                block21: {
                                    block22: {
                                        block19: {
                                            l = a ^ 0x7322A65BD0A3L;
                                            NewChunks module_F6F54C = object3;
                                            object3 = object;
                                            object = module_F6F54C;
                                            CallSite callSite3 = NewChunks.e("\u00f5", (long)-3272095702699858574L, (long)l);
                                            Object object4 = object;
                                            NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)object4, (long)-3276202933690549493L, (long)l), (Object)NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)NewChunks.e("r", (long)-3242737784131990773L, (long)l), (long)-3275133401035907424L, (long)l), (long)-3275455550516112374L, (long)l), new HashSet(), (long)-3274140669279733715L, (long)l);
                                            NewChunks.e("\u00fc", (Object)((HashSet)((Object)NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)object4, (long)-3276202933690549493L, (long)l), (Object)NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)NewChunks.e("r", (long)-3242737784131990773L, (long)l), (long)-3275133401035907424L, (long)l), (long)-3275455550516112374L, (long)l), (long)-3276288284935712241L, (long)l))), (Object)object3, (long)-3274452501436793052L, (long)l);
                                            callSite2 = callSite3;
                                            v3 = NewChunks.e("\u00fc", (Object)((Boolean)((Object)NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)object, (long)-3268629719396511919L, (long)l), (long)-3274956619578676702L, (long)l))), (long)-3268942078164820242L, (long)l);
                                            if (callSite2 == null) break block19;
                                            try {
                                                block28: {
                                                    if (v3 == false) break block20;
                                                    break block28;
                                                    try {} catch (Throwable throwable) {
                                                        throw NewChunks.e("\u00f5", (Object)throwable, (long)-3272156159685537556L, (long)l);
                                                    }
                                                }
                                                v3 = NewChunks.e("\u00fc", (Object)((Boolean)((Object)NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)object, (long)-3269007340282202441L, (long)l), (long)-3274956619578676702L, (long)l))), (long)-3268942078164820242L, (long)l);
                                            }
                                            catch (Throwable throwable) {
                                                throw NewChunks.e("\u00f5", (Object)throwable, (long)-3272156159685537556L, (long)l);
                                            }
                                        }
                                        if (callSite2 == null) break block21;
                                        try {
                                            block29: {
                                                if (v3 == false) break block22;
                                                break block29;
                                                try {} catch (Throwable throwable) {
                                                    throw NewChunks.e("\u00f5", (Object)throwable, (long)-3272156159685537556L, (long)l);
                                                }
                                            }
                                            NewChunks.e("\u00f0", (Object)object, (3 & 5) != 0, (long)-3268835423883696896L, (long)l);
                                        }
                                        catch (Throwable throwable) {
                                            throw NewChunks.e("\u00f5", (Object)throwable, (long)-3272156159685537556L, (long)l);
                                        }
                                    }
                                    v3 = NewChunks.e("\u00fc", (Object)((Boolean)((Object)NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)object, (long)-3277319988746390081L, (long)l), (long)-3274956619578676702L, (long)l))), (long)-3268942078164820242L, (long)l);
                                }
                                if (callSite2 == null) break block23;
                                try {
                                    block30: {
                                        if (v3 == false) break block24;
                                        break block30;
                                        try {} catch (Throwable throwable) {
                                            throw NewChunks.e("\u00f5", (Object)throwable, (long)-3272156159685537556L, (long)l);
                                        }
                                    }
                                    Object object5 = object3;
                                    string = (int)NewChunks.e("d", (Object)object5, (long)-3274724850478891562L, (long)l) + (String)((Object)", ") + (int)NewChunks.e("d", (Object)object5, (long)-3269116479297422266L, (long)l);
                                    break block25;
                                }
                                catch (Throwable throwable) {
                                    throw NewChunks.e("\u00f5", (Object)throwable, (long)-3272156159685537556L, (long)l);
                                }
                            }
                            v3 = NewChunks.e("d", (Object)object3, (long)-3274724850478891562L, (long)l) * 16;
                        }
                        string = (int)v3 + (String)((Object)", ") + (int)(NewChunks.e("d", (Object)object3, (long)-3269116479297422266L, (long)l) * 16);
                    }
                    object2 = string;
                    object3 = (String)((Object)"New chunk found at ") + (String)object2;
                    callSite = NewChunks.e("\u00fc", (Object)((Boolean)((Object)NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)object, (long)-3274385578036597341L, (long)l), (long)-3274956619578676702L, (long)l))), (long)-3268942078164820242L, (long)l);
                    if (callSite2 == null) break block26;
                    try {
                        block31: {
                            if (callSite == false) break block27;
                            break block31;
                            try {} catch (Throwable throwable) {
                                throw NewChunks.e("\u00f5", (Object)throwable, (long)-3272156159685537556L, (long)l);
                            }
                        }
                        NewChunks.e("\u00f5", (Object)object3, (long)-3243495669528135793L, (long)l);
                    }
                    catch (Throwable throwable) {
                        throw NewChunks.e("\u00f5", (Object)throwable, (long)-3272156159685537556L, (long)l);
                    }
                }
                callSite = NewChunks.e("\u00fc", (Object)((Boolean)((Object)NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)object, (long)-3270738628696191225L, (long)l), (long)-3274956619578676702L, (long)l))), (long)-3268942078164820242L, (long)l);
            }
            if (callSite != false) {
                object2 = new File((File)((Object)NewChunks.e("r", (long)-3272002420176973807L, (long)l)), (String)((Object)NewChunks.e("\u00fc", (Object)NewChunks.e("r", (long)-3276674928040248733L, (long)l), (long)-3274023299762639283L, (long)l)) + (String)((Object)".txt"));
                Object[] objectArray = new Object[3];
                objectArray[3 & 4] = NewChunks.e("\u00fc", (Object)NewChunks.e("r", (long)-3276674928040248733L, (long)l), (long)-3274023299762639283L, (long)l);
                objectArray[3 & 5] = NewChunks.e("\u00fc", (Object)NewChunks.e("r", (long)-3271665939815863218L, (long)l), (Object)NewChunks.e("\u00f5", (Object)NewChunks.e("\u00f5", (long)-3276561550937770871L, (long)l), (long)-3271643764854584296L, (long)l), (long)-3271029352662882247L, (long)l);
                objectArray[2] = object3;
                object3 = NewChunks.e("\u00f5", (Object)NewChunks.e("\u00f5", (Object)NewChunks.c("o", (int)7765, (long)(0x1588E5B40302FF1EL ^ l)), (long)-3269204475249101179L, (long)l), (Object)objectArray, (long)-3271481563715163537L, (long)l);
                try {
                    NewChunks.e("\u00f5", (Object)object2, (Object)object3, (boolean)(3 >> 1), (boolean)(5 >> 3), (long)-3276093788431143872L, (long)l);
                    return;
                }
                catch (Throwable throwable) {
                    Object[] objectArray2 = new Object[5 >> 2];
                    objectArray2[3 & 4] = throwable;
                    NewChunks.e("\u00fc", (Object)NewChunks.e("\u00fc", (Object)object, (long)-3269555254857340725L, (long)l), (Object)NewChunks.e("\u00f5", (Object)NewChunks.c("o", (int)7694, (long)(0x2AD467F46702FF48L ^ l)), (long)-3277856374662333273L, (long)l), (Object)objectArray2, (long)-3271905225302256875L, (long)l);
                }
            }
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void invoke102(EventUpdate object2) {
        reference v9;
        reference var0_3;
        CallSite callSite;
        CallSite callSite2;
        NewChunks module_F6F54C;
        CallSite callSite3;
        long l;
        block20: {
            block21: {
                l = a ^ 0x7EA7D5C4E203L;
                callSite3 = NewChunks.e("\u00f5", (long)-2290322517776066606L, (long)l);
                module_F6F54C = this;
                try {
                    try {
                        try {
                            try {
                                callSite2 = NewChunks.e("d", (Object)module_F6F54C, (long)-2305053537556637792L, (long)l);
                                if (callSite3 == null) break block20;
                                if (callSite2 == false) break block21;
                            }
                            catch (MatchException matchException) {
                                throw NewChunks.e("\u00f5", (Object)matchException, (long)-2290367613776600500L, (long)l);
                            }
                            callSite2 = NewChunks.e("d", (Object)NewChunks.e("d", (Object)NewChunks.e("r", (long)-2278972388298425941L, (long)l), (long)-2295586978562206348L, (long)l), (long)-2293942091997408262L, (long)l) % 20;
                            if (callSite3 == null) break block20;
                        }
                        catch (MatchException matchException) {
                            throw NewChunks.e("\u00f5", (Object)matchException, (long)-2290367613776600500L, (long)l);
                        }
                        if (callSite2 != false) break block21;
                    }
                    catch (MatchException matchException) {
                        throw NewChunks.e("\u00f5", (Object)matchException, (long)-2290367613776600500L, (long)l);
                    }
                    NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)NewChunks.e("r", (long)-2278972388298425941L, (long)l), (long)-2295586978562206348L, (long)l), (Object)NewChunks.e("r", (long)-2295803986898316582L, (long)l), (float)1.0f, (float)1.0f, (long)-2288465463800226511L, (long)l);
                    NewChunks.e("\u00f0", (Object)module_F6F54C, (boolean)(3 >> 2), (long)-2305053537556637792L, (long)l);
                }
                catch (MatchException matchException) {
                    throw NewChunks.e("\u00f5", (Object)matchException, (long)-2290367613776600500L, (long)l);
                }
            }
            NewChunks module_F6F54C2 = module_F6F54C;
            NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)module_F6F54C2, (long)-2294413245352048213L, (long)l), (Object)NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)NewChunks.e("r", (long)-2278972388298425941L, (long)l), (long)-2293337149520221184L, (long)l), (long)-2293683498940569942L, (long)l), new HashSet(), (long)-2292358675962738035L, (long)l);
            NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)module_F6F54C, (long)-2304754258397761378L, (long)l), (long)-2291993627317229965L, (long)l);
            callSite2 = NewChunks.e("\u00fc", (Object)((Boolean)((Object)NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)module_F6F54C2, (long)-2288054740413843346L, (long)l), (long)-2293165867230439294L, (long)l))), (long)-2305156936838435762L, (long)l);
        }
        if (callSite2 != false) {
            callSite = NewChunks.e("\u00fc", (Object)NewChunks.e("\u00f5", (long)-2291909123348865672L, (long)l), (long)-2293199170314435597L, (long)l);
            while (NewChunks.e("\u00fc", (Object)callSite, (long)-2290671327970517325L, (long)l) != false) {
                CallSite callSite4;
                class_2818 class_28182 = (class_2818)((Object)NewChunks.e("\u00fc", (Object)callSite, (long)-2289376449453194927L, (long)l));
                CallSite callSite5 = NewChunks.e("\u00fc", (Object)class_28182, (long)-2293560790389539049L, (long)l);
                try {
                    callSite4 = NewChunks.e("\u00fc", (Object)((HashSet)((Object)NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)module_F6F54C, (long)-2294413245352048213L, (long)l), (Object)NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)NewChunks.e("r", (long)-2278972388298425941L, (long)l), (long)-2293337149520221184L, (long)l), (long)-2293683498940569942L, (long)l), (long)-2294508501915066193L, (long)l))), (Object)callSite5, (long)-2296718744816930814L, (long)l);
                    if (callSite3 == null || callSite4 != false) continue;
                }
                catch (MatchException matchException) {
                    throw NewChunks.e("\u00f5", (Object)matchException, (long)-2290367613776600500L, (long)l);
                }
                callSite4 = NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)module_F6F54C, (long)-2304754258397761378L, (long)l), (Object)callSite5, (long)-2292680441810432636L, (long)l);
            }
            return;
        }
        callSite = NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)NewChunks.e("r", (long)-2278972388298425941L, (long)l), (long)-2295586978562206348L, (long)l), (long)-2296606233275049427L, (long)l);
        reference var5_10 = NewChunks.e("\u00fc", (Object)((Integer)((Object)NewChunks.e("\u00fc", (Object)NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)NewChunks.e("r", (long)-2278972388298425941L, (long)l), (long)-2291792866975239289L, (long)l), (long)-2291468154322580437L, (long)l), (long)-2291977947909089325L, (long)l))), (long)-2294951270095437870L, (long)l);
        reference v8 = var0_3 = -var5_10;
        block17: while (true) {
            reference var7_11;
            try {
                if (v8 >= var5_10) break;
                v9 = -var5_10;
                if (callSite3 == null) return;
            }
            catch (MatchException matchException) {
                throw NewChunks.e("\u00f5", (Object)matchException, (long)-2290367613776600500L, (long)l);
            }
            reference v11 = var7_11 = v9;
            try {
                try {
                    while (v11 < var5_10) {
                        NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)module_F6F54C, (long)-2304754258397761378L, (long)l), (Object)new class_1923((int)(NewChunks.e("d", (Object)callSite, (long)-2292936270813294730L, (long)l) + var0_4), (int)(NewChunks.e("d", (Object)callSite, (long)-2305334603171836186L, (long)l) + var7_11++)), (long)-2292680441810432636L, (long)l);
                        v8 = var7_11;
                        if (callSite3 == null) continue block17;
                    }
                }
                catch (MatchException matchException) {
                    throw NewChunks.e("\u00f5", (Object)matchException, (long)-2290367613776600500L, (long)l);
                }
            }
            catch (MatchException matchException) {
                throw NewChunks.e("\u00f5", (Object)matchException, (long)-2290367613776600500L, (long)l);
            }
            v8 = ++var0_4;
        }
        v9 = NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)module_F6F54C, (long)-2304754258397761378L, (long)l), object -> {
            Object object2;
            block5: {
                block6: {
                    long l = a ^ 0x2C7D61AD2E05L;
                    CallSite callSite = NewChunks.e("\u00f5", (long)3184450745303358420L, (long)l);
                    NewChunks module_F6F54C = object3;
                    Object object3 = object;
                    object = module_F6F54C;
                    try {
                        try {
                            object2 = NewChunks.e("\u00fc", (Object)((HashSet)((Object)NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)object, (long)3183703632457418157L, (long)l), (Object)NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)NewChunks.e("r", (long)3195625496648201645L, (long)l), (long)3182422993301807110L, (long)l), (long)3183308092734515884L, (long)l), (long)3183506683017358505L, (long)l))), (Object)object3, (long)3181292459218795524L, (long)l);
                            if (callSite == null) break block5;
                            if (object2 == false) {
                            }
                            break block6;
                        }
                        catch (MatchException matchException) {
                            throw NewChunks.e("\u00f5", (Object)matchException, (long)3184229727311277642L, (long)l);
                        }
                        return 5 >> 2;
                    }
                    catch (MatchException matchException) {
                        throw NewChunks.e("\u00f5", (Object)matchException, (long)3184229727311277642L, (long)l);
                    }
                }
                object2 = false;
            }
            return (boolean)object2;
        }, (long)-2288541598188144597L, (long)l);
    }

    @Subscribe
    private void string87(EventPacket$Receive eventPacket$Receive) {
        block14: {
            Object object;
            NewChunks module_F6F54C;
            long l;
            block13: {
                boolean bl;
                block11: {
                    CallSite callSite;
                    block12: {
                        l = a ^ 0x1F21CB7624B1L;
                        callSite = NewChunks.e("\u00f5", (long)2775697622824112480L, (long)l);
                        module_F6F54C = object2;
                        try {
                            if (NewChunks.e("\u00fc", (Object)((Object)((Rusherhack$242)((Object)NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)module_F6F54C, (long)2805184804209245304L, (long)l), (long)2783057775702253104L, (long)l)))), (Object)NewChunks.e("r", (long)2805124514086928159L, (long)l), (long)2774926254859895268L, (long)l) == false) {
                                return;
                            }
                        }
                        catch (MatchException matchException) {
                            throw NewChunks.e("\u00f5", (Object)matchException, (long)2775514022588163326L, (long)l);
                        }
                        Object object2 = NewChunks.e("\u00fc", (Object)eventPacket$Receive, (long)2782743455597597536L, (long)l);
                        try {
                            bl = object2 instanceof class_2626;
                            if (callSite == null) break block11;
                            if (!bl) break block12;
                        }
                        catch (MatchException matchException) {
                            throw NewChunks.e("\u00f5", (Object)matchException, (long)2775514022588163326L, (long)l);
                        }
                        class_2626 class_26262 = (class_2626)object2;
                        NewChunks.e("\u00fc", (Object)module_F6F54C, (Object)NewChunks.e("\u00fc", (Object)class_26262, (long)2775587069850187318L, (long)l), (Object)NewChunks.e("\u00fc", (Object)class_26262, (long)2781215882137645537L, (long)l), (long)2777661225641626394L, (long)l);
                        return;
                    }
                    object = object2 = NewChunks.e("\u00fc", (Object)eventPacket$Receive, (long)2782743455597597536L, (long)l);
                    try {
                        if (callSite == null) break block13;
                        bl = object instanceof class_2637;
                    }
                    catch (MatchException matchException) {
                        throw NewChunks.e("\u00f5", (Object)matchException, (long)2775514022588163326L, (long)l);
                    }
                }
                if (!bl) break block14;
                object = object2;
            }
            NewChunks.e("\u00fc", (Object)((class_2637)object), module_F6F54C::method25, (long)2777764001403789857L, (long)l);
        }
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void field80(EventRender3D var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 7[SWITCH]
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

    private void method25(class_2338 class_23382, class_2680 object) {
        block26: {
            CallSite callSite;
            class_1923 class_19232;
            Object object2;
            CallSite callSite2;
            long l;
            block25: {
                block23: {
                    block24: {
                        block22: {
                            CallSite callSite3;
                            block21: {
                                l = a ^ 0x344E87C2F4CBL;
                                callSite2 = NewChunks.e("\u00f5", (long)-648684203736104678L, (long)l);
                                NewChunks module_F6F54C = object2;
                                object2 = object;
                                object = module_F6F54C;
                                try {
                                    try {
                                        callSite3 = NewChunks.e("\u00fc", (Object)((Boolean)((Object)NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)object, (long)-662365859115986649L, (long)l), (long)-656044355480727990L, (long)l))), (long)-663677227284448634L, (long)l);
                                        if (callSite2 == null) break block21;
                                        if (callSite3 == false) break block22;
                                    }
                                    catch (MatchException matchException) {
                                        throw NewChunks.e("\u00f5", (Object)matchException, (long)-648887631558511484L, (long)l);
                                    }
                                    callSite3 = NewChunks.e("\u00fc", (Object)class_23382, (long)-649720230133179135L, (long)l);
                                }
                                catch (MatchException matchException) {
                                    throw NewChunks.e("\u00f5", (Object)matchException, (long)-648887631558511484L, (long)l);
                                }
                            }
                            if (callSite3 < 0) {
                                return;
                            }
                        }
                        class_19232 = new class_1923(class_23382);
                        try {
                            callSite = NewChunks.e("\u00fc", (Object)((HashSet)((Object)NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)object, (long)-657295034352066717L, (long)l), (Object)NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)NewChunks.e("r", (long)-678006944790057117L, (long)l), (long)-656359058002543928L, (long)l), (long)-656547067077922718L, (long)l), (long)-657509851999816089L, (long)l))), (Object)class_19232, (long)-655237938502523190L, (long)l);
                            if (callSite2 == null) break block23;
                            if (callSite == false) break block24;
                        }
                        catch (MatchException matchException) {
                            throw NewChunks.e("\u00f5", (Object)matchException, (long)-648887631558511484L, (long)l);
                        }
                        return;
                    }
                    callSite = NewChunks.e("\u00fc", (Object)NewChunks.e("\u00fc", (Object)object2, (long)-653941246662527782L, (long)l), (long)-650790549169756101L, (long)l);
                }
                try {
                    try {
                        if (callSite2 == null) break block25;
                        if (callSite != false) break block26;
                    }
                    catch (MatchException matchException) {
                        throw NewChunks.e("\u00f5", (Object)matchException, (long)-648887631558511484L, (long)l);
                    }
                    callSite = NewChunks.e("\u00fc", (Object)NewChunks.e("\u00fc", (Object)object2, (long)-653941246662527782L, (long)l), (long)-651095343974416312L, (long)l);
                }
                catch (MatchException matchException) {
                    throw NewChunks.e("\u00f5", (Object)matchException, (long)-648887631558511484L, (long)l);
                }
            }
            if (callSite == false) {
                int n;
                object2 = NewChunks.e("\u00f5", (long)-652053615785787077L, (long)l);
                int n2 = ((CallSite)object2).length;
                Object object3 = n = 3 ^ 3;
                while (object3 < n2) {
                    block27: {
                        Object object4 = object2[n];
                        try {
                            try {
                                try {
                                    try {
                                        if (object4 == NewChunks.e("r", (long)-657241670946928332L, (long)l) && callSite2 != null) break block27;
                                    }
                                    catch (MatchException matchException) {
                                        throw NewChunks.e("\u00f5", (Object)matchException, (long)-648887631558511484L, (long)l);
                                    }
                                    object3 = NewChunks.e("\u00fc", (Object)NewChunks.e("\u00fc", (Object)NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)NewChunks.e("r", (long)-678006944790057117L, (long)l), (long)-656359058002543928L, (long)l), (Object)NewChunks.e("\u00fc", (Object)class_23382, (Object)object4, (long)-649496678520333038L, (long)l), (long)-649390768910937236L, (long)l), (long)-653941246662527782L, (long)l), (long)-651095343974416312L, (long)l);
                                    if (callSite2 == null) continue;
                                }
                                catch (MatchException matchException) {
                                    throw NewChunks.e("\u00f5", (Object)matchException, (long)-648887631558511484L, (long)l);
                                }
                                if (object3 == 0) break block27;
                            }
                            catch (MatchException matchException) {
                                throw NewChunks.e("\u00f5", (Object)matchException, (long)-648887631558511484L, (long)l);
                            }
                            NewChunks.e("\u00fc", (Object)object, (Object)class_19232, (long)-653175616143093228L, (long)l);
                        }
                        catch (MatchException matchException) {
                            throw NewChunks.e("\u00f5", (Object)matchException, (long)-648887631558511484L, (long)l);
                        }
                    }
                    object3 = ++n;
                }
            }
        }
    }

    private boolean i(class_2826 object, boolean n) {
        int n2;
        block22: {
            int bl2;
            block23: {
                Object object2;
                CallSite callSite;
                Object object3;
                CallSite callSite2;
                long l;
                block20: {
                    block21: {
                        Object object4;
                        block18: {
                            block19: {
                                l = a ^ 0x7A9AC164336AL;
                                callSite2 = NewChunks.e("\u00f5", (long)3557324680673216187L, (long)l);
                                NewChunks module_F6F54C = object3;
                                object3 = object;
                                object = module_F6F54C;
                                object4 = object3 = NewChunks.e("\u00fc", (Object)object3, (long)3553346661288609207L, (long)l);
                                try {
                                    try {
                                        if (callSite2 == null) break block18;
                                        if (!(object4 instanceof class_2841)) {
                                        }
                                        break block19;
                                    }
                                    catch (MatchException matchException) {
                                        throw NewChunks.e("\u00f5", (Object)matchException, (long)3557842568855794469L, (long)l);
                                    }
                                    return (3 ^ 3) != 0;
                                }
                                catch (MatchException matchException) {
                                    throw NewChunks.e("\u00f5", (Object)matchException, (long)3557842568855794469L, (long)l);
                                }
                            }
                            object4 = object3;
                        }
                        object3 = (IMixinPalettedContainer)object4;
                        callSite = NewChunks.e("\u00fc", (Object)NewChunks.e("\u00fc", (Object)object3, (long)3554223095778341723L, (long)l), (long)3551265099824824233L, (long)l);
                        try {
                            try {
                                object2 = callSite instanceof class_6564;
                                if (callSite2 == null) break block20;
                                if (object2 != 0) {
                                }
                                break block21;
                            }
                            catch (MatchException matchException) {
                                throw NewChunks.e("\u00f5", (Object)matchException, (long)3557842568855794469L, (long)l);
                            }
                            return (2 & 5) != 0;
                        }
                        catch (MatchException matchException) {
                            throw NewChunks.e("\u00f5", (Object)matchException, (long)3557842568855794469L, (long)l);
                        }
                    }
                    object2 = NewChunks.e("\u00fc", (Object)callSite, class_68802 -> {
                        long l = a ^ 0x1CABD4B8529AL;
                        return (boolean)NewChunks.e("\u00fc", (Object)class_68802, (Object)NewChunks.e("r", (long)5807857851783377465L, (long)l), (long)5811099366828595198L, (long)l);
                    }, (long)3554510536094050169L, (long)l);
                }
                n2 = bl2 = object2;
                try {
                    try {
                        try {
                            if (callSite2 == null) break block22;
                            if (n2 == 0) break block23;
                        }
                        catch (MatchException matchException) {
                            throw NewChunks.e("\u00f5", (Object)matchException, (long)3557842568855794469L, (long)l);
                        }
                        n2 = n;
                        if (callSite2 == null) break block22;
                    }
                    catch (MatchException matchException) {
                        throw NewChunks.e("\u00f5", (Object)matchException, (long)3557842568855794469L, (long)l);
                    }
                    if (n2 == 0) break block23;
                }
                catch (MatchException matchException) {
                    throw NewChunks.e("\u00f5", (Object)matchException, (long)3557842568855794469L, (long)l);
                }
                NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)object, (long)3553079031687708319L, (long)l), (long)3560125091378885285L, (long)l);
                CallSite callSite4 = NewChunks.e("\u00fc", (Object)NewChunks.e("\u00fc", (Object)object3, (long)3554223095778341723L, (long)l), (long)3561145928021255415L, (long)l);
                callSite4 = NewChunks.e("d", (Object)object, (long)3553079031687708319L, (long)l);
                NewChunks.e("\u00f5", (Object)callSite4, (long)3552506853083032036L, (long)l);
                NewChunks.e("\u00fc", (Object)callSite3, arg_0 -> ((IntSet)callSite4).add(arg_0), (long)3551305364493014732L, (long)l);
                object3 = NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)object, (long)3553079031687708319L, (long)l), (long)3545806039348584574L, (long)l);
                while (NewChunks.e("\u00fc", (Object)object3, (long)3556967039908564954L, (long)l) != false) {
                    n = NewChunks.e("\u00fc", (Object)((Integer)((Object)NewChunks.e("\u00fc", (Object)object3, (long)3554329677760974904L, (long)l))), (long)3553258500366921403L, (long)l);
                    Object object5 = NewChunks.e("\u00fc", (Object)((class_6880)((Object)NewChunks.e("\u00fc", (Object)callSite, (int)n, (long)3560561914215454694L, (long)l))), (Object)NewChunks.e("r", (long)3560590014890808265L, (long)l), (long)3554829003645564430L, (long)l);
                    while (object5 != false) {
                        object5 = 3 & 4;
                        if (callSite2 == null) continue;
                        return (boolean)object5;
                    }
                }
            }
            n2 = bl2;
        }
        return n2 != 0;
    }

    /*
     * WARNING - void declaration
     */
    @Subscribe(stage=Stage.ON)
    private void field94(EventChunk$Load object) {
        Object object2;
        CallSite callSite;
        CallSite callSite2;
        CallSite callSite3;
        CallSite callSite4;
        CallSite callSite5;
        NewChunks module_F6F54C;
        long l;
        block81: {
            CallSite callSite6;
            block82: {
                block79: {
                    block80: {
                        Object object3;
                        block77: {
                            CallSite callSite7;
                            block78: {
                                CallSite callSite8;
                                CallSite callSite9;
                                block76: {
                                    CallSite callSite10;
                                    block74: {
                                        block75: {
                                            block71: {
                                                block72: {
                                                    block86: {
                                                        NewChunks module_F6F54C2;
                                                        block73: {
                                                            CallSite callSite11;
                                                            block69: {
                                                                CallSite callSite12;
                                                                block67: {
                                                                    block68: {
                                                                        l = a ^ 0x383353E6E1AL;
                                                                        module_F6F54C = this;
                                                                        callSite4 = NewChunks.e("\u00fc", (Object)NewChunks.e("\u00fc", (Object)NewChunks.e("\u00fc", (Object)callSite5, (long)7793093748687870628L, (long)l), (long)7799221956867159993L, (long)l), (long)7791493201006980603L, (long)l);
                                                                        callSite3 = NewChunks.e("\u00f5", (long)7795272367933725643L, (long)l);
                                                                        try {
                                                                            NewChunks module_F6F54C3 = module_F6F54C;
                                                                            NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)module_F6F54C3, (long)7796265779978929586L, (long)l), (Object)callSite4, new HashSet(), (long)7797589993413559956L, (long)l);
                                                                            if (NewChunks.e("\u00fc", (Object)((Object)((Rusherhack$242)((Object)NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)module_F6F54C3, (long)7801668409950697171L, (long)l), (long)7796985427958125723L, (long)l)))), (Object)NewChunks.e("r", (long)7799257770145011090L, (long)l), (long)7793927863226075983L, (long)l) == false) {
                                                                                return;
                                                                            }
                                                                        }
                                                                        catch (MatchException matchException) {
                                                                            throw NewChunks.e("\u00f5", (Object)matchException, (long)7795598939078782549L, (long)l);
                                                                        }
                                                                        Object v2 = callSite5;

                                                                        callSite5 = NewChunks.e("\u00fc", (Object)v2, (long)7798538826452022962L, (long)l);
                                                                        callSite10 = NewChunks.e("\u00fc", (Object)v2, (long)7793093748687870628L, (long)l);
                                                                        try {
                                                                            if (NewChunks.e("\u00fc", (Object)((HashSet)((Object)NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)module_F6F54C, (long)7796265779978929586L, (long)l), (Object)callSite4, (long)7796075687336979638L, (long)l))), (Object)callSite5, (long)7798289916807232539L, (long)l) != false) {
                                                                                return;
                                                                            }
                                                                        }
                                                                        catch (MatchException matchException) {
                                                                            throw NewChunks.e("\u00f5", (Object)matchException, (long)7795598939078782549L, (long)l);
                                                                        }
                                                                        callSite12 = callSite4 = NewChunks.e("\u00fc", (Object)callSite10, (long)7799858540664039776L, (long)l);
                                                                        try {
                                                                            try {
                                                                                if (callSite3 == null) break block67;
                                                                                if (((CallSite)callSite12).length != 0) break block68;
                                                                            }
                                                                            catch (MatchException matchException) {
                                                                                throw NewChunks.e("\u00f5", (Object)matchException, (long)7795598939078782549L, (long)l);
                                                                            }
                                                                            return;
                                                                        }
                                                                        catch (MatchException matchException) {
                                                                            throw NewChunks.e("\u00f5", (Object)matchException, (long)7795598939078782549L, (long)l);
                                                                        }
                                                                    }
                                                                    callSite12 = callSite4;
                                                                }
                                                                callSite2 = callSite12[3 ^ 3];
                                                                try {
                                                                    try {
                                                                        block70: {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        callSite11 = NewChunks.e("\u00fc", (Object)NewChunks.e("\u00f5", (long)7795521001657324134L, (long)l), (Object)NewChunks.e("r", (long)7798629218581077084L, (long)l), (long)7799965501052786009L, (long)l);
                                                                                        if (callSite3 == null) break block69;
                                                                                        if (callSite11 != false) break block70;
                                                                                    }
                                                                                    catch (MatchException matchException) {
                                                                                        throw NewChunks.e("\u00f5", (Object)matchException, (long)7795598939078782549L, (long)l);
                                                                                    }
                                                                                    callSite9 = NewChunks.e("\u00fc", (Object)NewChunks.e("\u00f5", (long)7795521001657324134L, (long)l), (Object)NewChunks.e("r", (long)7798380628015862814L, (long)l), (long)7799965501052786009L, (long)l);
                                                                                    if (callSite3 == null) break block71;
                                                                                }
                                                                                catch (MatchException matchException) {
                                                                                    throw NewChunks.e("\u00f5", (Object)matchException, (long)7795598939078782549L, (long)l);
                                                                                }
                                                                                if (callSite9 == false) break block72;
                                                                            }
                                                                            catch (MatchException matchException) {
                                                                                throw NewChunks.e("\u00f5", (Object)matchException, (long)7795598939078782549L, (long)l);
                                                                            }
                                                                        }
                                                                        module_F6F54C2 = module_F6F54C;
                                                                        if (callSite3 != null) {
                                                                        }
                                                                        break block73;
                                                                    }
                                                                    catch (MatchException matchException) {
                                                                        throw NewChunks.e("\u00f5", (Object)matchException, (long)7795598939078782549L, (long)l);
                                                                    }
                                                                    callSite11 = NewChunks.e("\u00fc", (Object)module_F6F54C2, (Object)callSite2, (3 & 4) != 0, (long)7798735466552200785L, (long)l);
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw NewChunks.e("\u00f5", (Object)matchException, (long)7795598939078782549L, (long)l);
                                                                }
                                                            }
                                                            if (callSite11 == false) break block86;
                                                            module_F6F54C2 = module_F6F54C;
                                                        }
                                                        NewChunks.e("\u00fc", (Object)module_F6F54C2, (Object)callSite5, (long)7799746308849567941L, (long)l);
                                                    }
                                                    return;
                                                }
                                                callSite9 = NewChunks.e("\u00fc", (Object)module_F6F54C, (Object)callSite2, (2 ^ 3) != 0, (long)7798735466552200785L, (long)l);
                                            }
                                            try {
                                                try {
                                                    if (callSite3 == null) break block74;
                                                    if (callSite9 == false) break block75;
                                                }
                                                catch (MatchException matchException) {
                                                    throw NewChunks.e("\u00f5", (Object)matchException, (long)7795598939078782549L, (long)l);
                                                }
                                                NewChunks.e("\u00fc", (Object)module_F6F54C, (Object)callSite5, (long)7799746308849567941L, (long)l);
                                                return;
                                            }
                                            catch (MatchException matchException) {
                                                throw NewChunks.e("\u00f5", (Object)matchException, (long)7795598939078782549L, (long)l);
                                            }
                                        }
                                        callSite9 = NewChunks.e("\u00fc", (Object)((Boolean)((Object)NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)module_F6F54C, (long)7791220822755445750L, (long)l), (long)7796985427958125723L, (long)l))), (long)7789840726447956055L, (long)l);
                                    }
                                    try {
                                        try {
                                            if (callSite3 == null) break block76;
                                            if (callSite9 != false) {
                                            }
                                            break block77;
                                        }
                                        catch (MatchException matchException) {
                                            throw NewChunks.e("\u00f5", (Object)matchException, (long)7795598939078782549L, (long)l);
                                        }
                                        callSite9 = NewChunks.e("\u00fc", (Object)callSite10, (int)(3 ^ 3), (long)7796463404617720581L, (long)l);
                                    }
                                    catch (MatchException matchException) {
                                        throw NewChunks.e("\u00f5", (Object)matchException, (long)7795598939078782549L, (long)l);
                                    }
                                }
                                CallSite callSite13 = callSite9;
                                object3 = new AtomicBoolean((3 ^ 3) != 0);
                                callSite7 = callSite8 = callSite13;
                                while (callSite7 < ((CallSite)callSite4).length) {
                                    callSite = callSite4[callSite14];
                                    try {
                                        NewChunks.e("\u00f5", (Object)callSite, class_26802 -> {
                                            long l = a ^ 0x1884F268A5C8L;
                                            return NewChunks.e("\u00fc", (Object)class_26802, (long)-6345402481560509609L, (long)l).equals(NewChunks.e("r", (long)-6370686975927034275L, (long)l));
                                        }, (arg_0, arg_1) -> NewChunks.lambda$onChunkLoad$4((AtomicBoolean)object3, arg_0, arg_1), (long)7796086267393264331L, (long)l);
                                        callSite7 = ++callSite14;
                                        if (callSite3 != null) {
                                            continue;
                                        }
                                        break block78;
                                    }
                                    catch (MatchException matchException) {
                                        throw NewChunks.e("\u00f5", (Object)matchException, (long)7795598939078782549L, (long)l);
                                    }
                                }
                                callSite7 = NewChunks.e("\u00fc", (Object)object3, (long)7796917961748768846L, (long)l);
                            }
                            if (callSite7 == false) {
                                return;
                            }
                        }
                        CallSite callSite15 = NewChunks.e("\u00fc", (Object)callSite2, (long)7801882196261619732L, (long)l);
                        object3 = (IMixinPalettedContainer)((Object)callSite15);
                        callSite6 = NewChunks.e("\u00fc", (Object)NewChunks.e("\u00fc", (Object)object3, (long)7792170783035436587L, (long)l), (long)7798222255289705177L, (long)l);
                        try {
                            object2 = NewChunks.e("\u00fc", (Object)callSite6, (long)7792031090908091784L, (long)l);
                            if (callSite3 == null) break block79;
                            if (object2 != false) break block80;
                        }
                        catch (MatchException matchException) {
                            throw NewChunks.e("\u00f5", (Object)matchException, (long)7795598939078782549L, (long)l);
                        }
                        return;
                    }
                    object2 = callSite6 instanceof class_2834;
                }
                try {
                    try {
                        try {
                            try {
                                if (callSite3 == null) break block81;
                                if (object2 != false) {
                                }
                                break block82;
                            }
                            catch (MatchException matchException) {
                                throw NewChunks.e("\u00f5", (Object)matchException, (long)7795598939078782549L, (long)l);
                            }
                            object2 = NewChunks.e("\u00fc", (Object)((class_2680)((Object)NewChunks.e("\u00fc", (Object)callSite6, (int)(3 ^ 3), (long)7789487016177207958L, (long)l))), (long)7791932177719158917L, (long)l).equals(NewChunks.e("r", (long)7795818757161660897L, (long)l));
                            if (callSite3 == null) break block81;
                        }
                        catch (MatchException matchException) {
                            throw NewChunks.e("\u00f5", (Object)matchException, (long)7795598939078782549L, (long)l);
                        }
                        if (object2 == false) break block82;
                    }
                    catch (MatchException matchException) {
                        throw NewChunks.e("\u00f5", (Object)matchException, (long)7795598939078782549L, (long)l);
                    }
                    NewChunks.e("\u00fc", (Object)module_F6F54C, (Object)callSite5, (long)7799746308849567941L, (long)l);
                    return;
                }
                catch (MatchException matchException) {
                    throw NewChunks.e("\u00f5", (Object)matchException, (long)7795598939078782549L, (long)l);
                }
            }
            object2 = callSite6 instanceof class_2814;
        }
        if (object2 != false) {
            int n;
            callSite = callSite4;
            int n2 = ((CallSite)callSite).length;
            Object object4 = n = 5 >> 3;
            while (object4 < n2) {
                block85: {
                    block83: {
                        callSite2 = NewChunks.e("\u00fc", (Object)((IMixinPalettedContainer)((Object)NewChunks.e("\u00fc", (Object)callSite[n], (long)7801882196261619732L, (long)l))), (long)7792170783035436587L, (long)l);
                        CallSite callSite16 = NewChunks.e("\u00fc", (Object)callSite2, (long)7798222255289705177L, (long)l);
                        try {
                            block84: {
                                try {
                                    try {
                                        try {
                                            try {
                                                object4 = callSite16 instanceof class_2834;
                                                if (callSite3 == null) break block83;
                                                if (object4 != 0) break block84;
                                            }
                                            catch (MatchException matchException) {
                                                throw NewChunks.e("\u00f5", (Object)matchException, (long)7795598939078782549L, (long)l);
                                            }
                                            object4 = callSite16 instanceof class_2814;
                                            if (callSite3 == null) break block83;
                                        }
                                        catch (MatchException matchException) {
                                            throw NewChunks.e("\u00f5", (Object)matchException, (long)7795598939078782549L, (long)l);
                                        }
                                        if (object4 != 0) break block84;
                                    }
                                    catch (MatchException matchException) {
                                        throw NewChunks.e("\u00f5", (Object)matchException, (long)7795598939078782549L, (long)l);
                                    }
                                    if (callSite3 != null) break block85;
                                }
                                catch (MatchException matchException) {
                                    throw NewChunks.e("\u00f5", (Object)matchException, (long)7795598939078782549L, (long)l);
                                }
                            }
                            NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)module_F6F54C, (long)7800071363346572271L, (long)l), (long)7789085444285509589L, (long)l);
                            CallSite callSite18 = NewChunks.e("\u00fc", (Object)callSite2, (long)7790033575185971591L, (long)l);
                            callSite18 = NewChunks.e("d", (Object)module_F6F54C, (long)7800071363346572271L, (long)l);
                            NewChunks.e("\u00f5", (Object)callSite18, (long)7799516782967780500L, (long)l);
                            NewChunks.e("\u00fc", (Object)callSite17, arg_0 -> ((IntSet)callSite18).add(arg_0), (long)7798189944682433468L, (long)l);
                            object4 = NewChunks.e("\u00fc", (Object)callSite16, (long)7792031090908091784L, (long)l);
                        }
                        catch (MatchException matchException) {
                            throw NewChunks.e("\u00f5", (Object)matchException, (long)7795598939078782549L, (long)l);
                        }
                    }
                    try {
                        try {
                            if (callSite3 == null) continue;
                            if (object4 <= NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)module_F6F54C, (long)7800071363346572271L, (long)l), (long)7794878764853101143L, (long)l)) break block85;
                        }
                        catch (MatchException matchException) {
                            throw NewChunks.e("\u00f5", (Object)matchException, (long)7795598939078782549L, (long)l);
                        }
                        NewChunks.e("\u00fc", (Object)module_F6F54C, (Object)callSite5, (long)7799746308849567941L, (long)l);
                        return;
                    }
                    catch (MatchException matchException) {
                        throw NewChunks.e("\u00f5", (Object)matchException, (long)7795598939078782549L, (long)l);
                    }
                }
                object4 = ++n;
            }
        }
    }

    public NewChunks() {
        super("NewChunks", "Highlights new chunks", (ModuleCategory)((Object)NewChunks.e("r", (long)9200633234199893467L, (long)l)));
        long l = a ^ 0x38CBBF6E7DF1L;
        NewChunks.c("o", (int)25480, (long)(0x25447897321E2F9EL ^ l));
        NewChunks.c("o", (int)750, (long)(0x3E49F6F09E224EE3L ^ l));
        NewChunks module_F6F54C = this;
        this.decrypt4 = new EnumSetting<CallSite>((String)((Object)NewChunks.e("\u00f5", (Object)NewChunks.c("o", (int)29505, (long)(0x1EAE46FFF1DA3F52L ^ l)), (long)9210139514854822389L, (long)l)), NewChunks.e("r", (long)9212039190913664633L, (long)l));
        NewChunks module_F6F54C2 = this;
        module_F6F54C.field402 = new BooleanSetting((String)((Object)NewChunks.e("\u00f5", (Object)NewChunks.c("o", (int)7910, (long)(0x2874AFAE5DF552E1L ^ l)), (long)9219774644517428183L, (long)l)), (Boolean)((Object)NewChunks.e("\u00f5", (3 & 4) != 0, (long)9209444269112312916L, (long)l)));
        NewChunks module_F6F54C3 = this;
        this.field67 = new BooleanSetting((String)((Object)NewChunks.e("\u00f5", (Object)NewChunks.c("o", (int)17235, (long)(0x50B331DD16340F5DL ^ l)), (long)9210139514854822389L, (long)l)), (String)((Object)NewChunks.e("\u00f5", (Object)NewChunks.c("o", (int)28533, (long)(0x400A6333AECF237AL ^ l)), (long)9219774644517428183L, (long)l)), (Boolean)((Object)NewChunks.e("\u00f5", (3 ^ 3) != 0, (long)9209444269112312916L, (long)l)));
        NewChunks module_F6F54C4 = this;
        this.field264 = new BooleanSetting((String)((Object)NewChunks.e("\u00f5", (Object)NewChunks.c("o", (int)25516, (long)(0x4F4CBBAF879AFA9L ^ l)), (long)9210139514854822389L, (long)l)), (Boolean)((Object)NewChunks.e("\u00f5", (3 & 5) != 0, (long)9209444269112312916L, (long)l)));
        NewChunks module_F6F54C5 = this;
        this.string141 = new BooleanSetting((String)((Object)NewChunks.e("\u00f5", (Object)NewChunks.c("o", (int)25284, (long)(0x2210F921BD46AEDFL ^ l)), (long)9219774644517428183L, (long)l)), (Boolean)((Object)NewChunks.e("\u00f5", (3 & 4) != 0, (long)9209444269112312916L, (long)l)));
        NewChunks module_F6F54C6 = this;
        this.field98 = new BooleanSetting((String)((Object)NewChunks.e("\u00f5", (Object)NewChunks.c("o", (int)8251, (long)(0x5E63ED56397B6C3BL ^ l)), (long)9210139514854822389L, (long)l)), (Boolean)((Object)NewChunks.e("\u00f5", (boolean)(5 >> 3), (long)9209444269112312916L, (long)l)));
        NewChunks module_F6F54C7 = this;
        this.field519 = new BooleanSetting((String)((Object)NewChunks.e("\u00f5", (Object)NewChunks.c("o", (int)19212, (long)(0x24E831A37CF3071EL ^ l)), (long)9219774644517428183L, (long)l)), (Boolean)((Object)NewChunks.e("\u00f5", (3 ^ 3) != 0, (long)9209444269112312916L, (long)l)));
        NewChunks module_F6F54C8 = this;
        this.decrypt7 = new BooleanSetting((String)((Object)NewChunks.e("\u00f5", (Object)NewChunks.c("o", (int)24349, (long)(0x206ACD270F5130DL ^ l)), (long)9210139514854822389L, (long)l)), (String)((Object)NewChunks.e("\u00f5", (Object)NewChunks.c("o", (int)16010, (long)(0x4E8BFA0D2A13728CL ^ l)), (long)9219774644517428183L, (long)l)), (Boolean)((Object)NewChunks.e("\u00f5", (boolean)(5 >> 2), (long)9209444269112312916L, (long)l)));
        NewChunks module_F6F54C9 = this;
        this.string126 = new NullSetting((String)((Object)NewChunks.e("\u00f5", (Object)NewChunks.c("o", (int)8087, (long)(0x7DF5E5D670A7D396L ^ l)), (long)9210139514854822389L, (long)l)));
        NewChunks module_F6F54C10 = this;
        this.s = new NullSetting((String)((Object)NewChunks.e("\u00f5", (Object)NewChunks.c("o", (int)7224, (long)(0x7612AE3C87D35031L ^ l)), (long)9219774644517428183L, (long)l)));
        NewChunks module_F6F54C11 = this;
        this.field287 = new ColorSetting((String)((Object)NewChunks.e("\u00f5", (Object)NewChunks.c("o", (int)29517, (long)(0x7E425C660E0E3F49L ^ l)), (long)9210139514854822389L, (long)l)), (Color)((Object)NewChunks.e("\u00f5", (Object)NewChunks.e("r", (long)9213555566755839225L, (long)l), (int)64, (long)9206169438252132908L, (long)l)));
        NewChunks module_F6F54C12 = this;
        this.invoke3 = new ColorSetting((String)((Object)NewChunks.e("\u00f5", (Object)NewChunks.c("o", (int)23370, (long)(0x6FBCC2FEBBDF1752L ^ l)), (long)9219774644517428183L, (long)l)), (Color)((Object)NewChunks.e("\u00f5", (Object)NewChunks.e("r", (long)9207098415700753958L, (long)l), (int)64, (long)9206169438252132908L, (long)l)));
        NewChunks module_F6F54C13 = this;
        this.field616 = new ColorSetting((String)((Object)NewChunks.e("\u00f5", (Object)NewChunks.c("o", (int)19321, (long)(0x189C5268AA758775L ^ l)), (long)9210139514854822389L, (long)l)), (Color)((Object)NewChunks.e("\u00f5", (Object)NewChunks.e("r", (long)9208223280719956900L, (long)l), (int)64, (long)9206169438252132908L, (long)l)));
        NewChunks module_F6F54C14 = this;
        this.field251 = new EnumSetting<CallSite>((String)((Object)NewChunks.e("\u00f5", (Object)NewChunks.c("o", (int)27403, (long)(0x35A45283ED02714L ^ l)), (long)9219774644517428183L, (long)l)), NewChunks.e("r", (long)9214343535918557472L, (long)l));
        NewChunks module_F6F54C15 = this;
        this.method25 = NewChunks.e("\u00fc", new NumberSetting<CallSite>((String)((Object)NewChunks.e("\u00f5", (Object)NewChunks.c("o", (int)3977, (long)(0x2E132FBBF959C39EL ^ l)), (long)9210139514854822389L, (long)l)), NewChunks.e("\u00f5", (int)(3 >> 2), (long)9205589625685665028L, (long)l), NewChunks.e("\u00f5", (int)-64, (long)9205589625685665028L, (long)l), NewChunks.e("\u00f5", (int)320, (long)9205589625685665028L, (long)l)), () -> {
            long l = a ^ 0x606790332078L;
            return (boolean)NewChunks.e("\u00fc", (Object)((Object)((Rusherhack$304)((Object)((Object)NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)this, (long)2468047490006060315L, (long)l), (long)2474190382999149305L, (long)l))))), (Object)NewChunks.e("r", (long)2460338241182069347L, (long)l), (long)2475234159949627878L, (long)l);
        }, (long)9208629724103988805L, (long)l);
        NewChunks module_F6F54C16 = this;
        NewChunks module_F6F54C17 = this;
        module_F6F54C17.string144 = new BooleanSetting((String)((Object)NewChunks.e("\u00f5", (Object)NewChunks.c("o", (int)30364, (long)(0x4F49AFC88193A86L ^ l)), (long)9219774644517428183L, (long)l)), (Boolean)((Object)NewChunks.e("\u00f5", (4 ^ 5) != 0, (long)9209444269112312916L, (long)l)));
        NewChunks module_F6F54C18 = this;
        module_F6F54C16.decrypt = new BooleanSetting((String)((Object)NewChunks.e("\u00f5", (Object)NewChunks.c("o", (int)3210, (long)(0x1E46DF4905A9409FL ^ l)), (long)9210139514854822389L, (long)l)), (Boolean)((Object)NewChunks.e("\u00f5", (3 & 5) != 0, (long)9209444269112312916L, (long)l)));
        NewChunks module_F6F54C19 = this;
        module_F6F54C18.field169 = new NumberSetting<CallSite>((String)((Object)NewChunks.e("\u00f5", (Object)NewChunks.c("o", (int)15165, (long)(0x799DA3768D32F73EL ^ l)), (long)9219774644517428183L, (long)l)), NewChunks.e("\u00f5", (float)2.0f, (long)9206775441215579083L, (long)l), NewChunks.e("\u00f5", (float)1.0f, (long)9206775441215579083L, (long)l), NewChunks.e("\u00f5", (float)5.0f, (long)9206775441215579083L, (long)l));
        NewChunks module_F6F54C20 = this;
        module_F6F54C16.string49 = new HashMap();
        NewChunks module_F6F54C21 = this;
        this.field227 = new HashSet();
        NewChunks module_F6F54C22 = this;
        this.string98 = new HashSet();
        NewChunks.e("\u00f0", (Object)this, (3 & 4) != 0, (long)9219018423307552850L, (long)l);
        this.field473 = new IntOpenHashSet();
        NewChunks.e("\u00e6", (NewChunks)this, (long)9219273288888100180L, (long)l);
        NewChunks module_F6F54C23 = this;
        NewChunks.e("\u00fc", (Object)NewChunks.e("\u00fc", (Object)NewChunks.e("r", (long)9208255438289639157L, (long)l), (long)9213310602483083630L, (long)l), (Object)module_F6F54C23, (Object)NewChunks.e("\u00f5", (Object)NewChunks.c("o", (int)17126, (long)(0x5322CAC3CC340EF7L ^ l)), (long)9210139514854822389L, (long)l), () -> {
            CallSite callSite;
            CallSite callSite2;
            long l;
            block7: {
                block8: {
                    l = a ^ 0x1FC13AB85C21L;
                    CallSite callSite3 = NewChunks.e("\u00f5", (long)6779398107384621552L, (long)l);
                    try {
                        if (NewChunks.e("d", (Object)NewChunks.e("r", (long)6808624364145133449L, (long)l), (long)6777371418723045922L, (long)l) == null) {
                            return null;
                        }
                    }
                    catch (MatchException matchException) {
                        throw NewChunks.e("\u00f5", (Object)matchException, (long)6779214504966610030L, (long)l);
                    }
                    try {
                        try {
                            callSite2 = NewChunks.e("d", (Object)this, (long)6776503646179538825L, (long)l);
                            callSite = NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)NewChunks.e("r", (long)6808624364145133449L, (long)l), (long)6777371418723045922L, (long)l), (long)6776037705769048200L, (long)l);
                            if (callSite3 == null) break block7;
                            if (NewChunks.e("\u00fc", (Object)callSite2, (Object)callSite, (long)6775766167652932266L, (long)l) != false) break block8;
                        }
                        catch (MatchException matchException) {
                            throw NewChunks.e("\u00f5", (Object)matchException, (long)6779214504966610030L, (long)l);
                        }
                        return null;
                    }
                    catch (MatchException matchException) {
                        throw NewChunks.e("\u00f5", (Object)matchException, (long)6779214504966610030L, (long)l);
                    }
                }
                callSite2 = NewChunks.e("d", (Object)this, (long)6776503646179538825L, (long)l);
                callSite = NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)NewChunks.e("r", (long)6808624364145133449L, (long)l), (long)6777371418723045922L, (long)l), (long)6776037705769048200L, (long)l);
            }
            return NewChunks.e("\u00fc", (Object)callSite2, (Object)callSite, (long)6776270140158877325L, (long)l);
        }, (long)9210143271479088713L, (long)l);
        NewChunks.e("\u00fc", (Object)NewChunks.e("r", (long)9206985789044931907L, (long)l), (long)9205468273324761076L, (long)l);
        Setting[] settingArray = new Setting[4];
        settingArray[3 >> 2] = NewChunks.e("d", (Object)this, (long)9218988068229356517L, (long)l);
        settingArray[3 & 5] = NewChunks.e("d", (Object)this, (long)9213591070556995825L, (long)l);
        settingArray[2] = NewChunks.e("d", (Object)this, (long)9209381175559184981L, (long)l);
        settingArray[3] = NewChunks.e("d", (Object)this, (long)9211784544029399277L, (long)l);
        NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)this, (long)9219208734065271299L, (long)l), (Object)settingArray, (long)9220023780653224612L, (long)l);
        Setting[] settingArray2 = new Setting[5];
        settingArray2[3 ^ 3] = NewChunks.e("d", (Object)this, (long)9209748556529525476L, (long)l);
        settingArray2[3 & 5] = NewChunks.e("d", (Object)this, (long)9207922461914845330L, (long)l);
        settingArray2[2] = NewChunks.e("d", (Object)this, (long)9208847975129268120L, (long)l);
        settingArray2[3] = NewChunks.e("d", (Object)this, (long)9207429043675111677L, (long)l);
        settingArray2[4] = NewChunks.e("d", (Object)this, (long)9209912845896587870L, (long)l);
        NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)this, (long)9209034550450629889L, (long)l), (Object)settingArray2, (long)9220023780653224612L, (long)l);
        Setting[] settingArray3 = new Setting[3];
        settingArray3[3 & 4] = NewChunks.e("d", (Object)this, (long)9214039190455469101L, (long)l);
        settingArray3[3 >> 1] = NewChunks.e("d", (Object)this, (long)9220180710372009215L, (long)l);
        settingArray3[2] = NewChunks.e("d", (Object)this, (long)9205533674508505813L, (long)l);
        NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)this, (long)9209748556529525476L, (long)l), (Object)settingArray3, (long)9220023780653224612L, (long)l);
        Setting[] settingArray4 = new Setting[4 ^ 5];
        settingArray4[3 ^ 3] = NewChunks.e("d", (Object)this, (long)9213515764046816695L, (long)l);
        NewChunks.e("\u00fc", (Object)NewChunks.e("d", (Object)this, (long)9209912845896587870L, (long)l), (Object)settingArray4, (long)9220023780653224612L, (long)l);
        Setting[] settingArray5 = new Setting[5];
        settingArray5[5 >> 3] = NewChunks.e("d", (Object)this, (long)9200329975334397240L, (long)l);
        settingArray5[5 >> 2] = NewChunks.e("d", (Object)this, (long)9209144607518058396L, (long)l);
        settingArray5[2] = NewChunks.e("d", (Object)this, (long)9219208734065271299L, (long)l);
        settingArray5[3] = NewChunks.e("d", (Object)this, (long)9220206850113738781L, (long)l);
        settingArray5[4] = NewChunks.e("d", (Object)this, (long)9209034550450629889L, (long)l);
        NewChunks.e("\u00fc", (Object)this, (Object)settingArray5, (long)9207341874261037031L, (long)l);
        NewChunks.e("\u00fc", (Object)NewChunks.e("\u00fc", (Object)NewChunks.e("r", (long)9208255438289639157L, (long)l), (long)9220474375818499459L, (long)l), (Object)new Rusherhack$100(), (long)9213781731282991179L, (long)l);
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x33FB;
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
                throw new RuntimeException("org/rusherhack/client/impl/NewChunks", exception);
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
            NewChunks.c[n2] = NewChunks.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = NewChunks.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/NewChunks" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6830;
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
                throw new RuntimeException("org/rusherhack/client/impl/NewChunks", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            NewChunks.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = NewChunks.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/NewChunks" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 54;
            case 1 -> 52;
            case 2 -> 0;
            case 3 -> 50;
            case 4 -> 29;
            case 5 -> 28;
            case 6 -> 25;
            case 7 -> 55;
            case 8 -> 57;
            case 9 -> 41;
            case 10 -> 15;
            case 11 -> 59;
            case 12 -> 7;
            case 13 -> 56;
            case 14 -> 33;
            case 15 -> 24;
            case 16 -> 22;
            case 17 -> 46;
            case 18 -> 48;
            case 19 -> 1;
            case 20 -> 32;
            case 21 -> 13;
            case 22 -> 21;
            case 23 -> 3;
            case 24 -> 27;
            case 25 -> 30;
            case 26 -> 49;
            case 27 -> 58;
            case 28 -> 18;
            case 29 -> 39;
            case 30 -> 23;
            case 31 -> 37;
            case 32 -> 44;
            case 33 -> 63;
            case 34 -> 20;
            case 35 -> 35;
            case 36 -> 40;
            case 37 -> 17;
            case 38 -> 9;
            case 39 -> 14;
            case 40 -> 62;
            case 41 -> 45;
            case 42 -> 10;
            case 43 -> 53;
            case 44 -> 5;
            case 45 -> 8;
            case 46 -> 47;
            case 47 -> 4;
            case 48 -> 19;
            case 49 -> 34;
            case 50 -> 36;
            case 51 -> 38;
            case 52 -> 26;
            case 53 -> 16;
            case 54 -> 42;
            case 55 -> 43;
            case 56 -> 60;
            case 57 -> 2;
            case 58 -> 51;
            case 59 -> 11;
            case 60 -> 12;
            case 61 -> 6;
            case 62 -> 31;
            default -> 61;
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
        NewChunks.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "\"\u0015\u0012y<V\"\u0015\u0005%0Y8^\u0005;0L?/Pdi";
        objectArray[1] = "c03~VLc0$\"ZCy{$<ZV~\nuc\b\u001d";
        objectArray[2] = "!\u000b!A\u0016\t!\u000b6\u001d\u001a\u0006;@6\u0003\u001a\u0013<1gYCP";
        objectArray[3] = "\u000b\u0005h)*`\u000b\u0005\u007fu&o\u0011N\u007fk&z\u0016?.4r9";
        objectArray[4] = ":\\\u0007`'z&F\u0005<=n6EN-9f0@\u0014`<b%BN\u01de";
        objectArray[5] = "\u0007-S\\I.r\rXSXa\u000f\u0015KTQ(g";
        objectArray[6] = "\u0002l#\u0019\u0004o4I#\u0019\u001338F9R\u0013-8S>#Brl\u0010v";
        objectArray[7] = "Vu/:\u0013dJo-f\tpZlfw\rx\\i<:\b|Ikf\u045c";
        objectArray[8] = "\u0001xo\u0011'w\u001dbmM=c\ra&\\:p\u000b${Z!v\u0007do\u0011\u0017m\u0001fm^;Q\u000b~|V;e";
        objectArray[9] = "OL(#_\u0014SV*\u007fE\u0000CUanB\u0013E\u0010<hY\u0015IP(#~\u0004TJ&cJ";
        objectArray[10] = "^|[W+?UsJ\u0018J1^xNB";
        objectArray[11] = ",j}L\u0002[,jj\u0010\u000eT6!j\u000e\u000eA1P:T^\u0002";
        objectArray[12] = "\u0006&\u007f\\\fs\u0018.e\u0013jg\u001f/D\\R";
        objectArray[13] = "f&B\u001f1{m)SPK\u007f~(C\u001f}{i";
        objectArray[14] = "Dq.\u007f(\u007fDq9#$p^:9=$eYKkhw%";
        objectArray[15] = Void.TYPE;
        NewChunks.k[15] = "java/lang/Void";
        objectArray[16] = "\u001c#yHY$\u001c#n\u0014U+\u0006hn\nU>\u0001\u00198U\u0006|";
        objectArray[17] = "UgLMFTUg[\u0011J[O,[\u000fJNH]\u000bR\u001b";
        objectArray[18] = Boolean.TYPE;
        NewChunks.k[18] = "java/lang/Boolean";
        objectArray[19] = "h\u0011\u0002\u0010oXc\u001e\u0013_\u0003[m\u001c\u0011\u0010/";
        objectArray[20] = "93$\f\u001d\t%)&P\u0007\u001d5*mA\u0003\u00153/7\f\u000e\f?o\u0004N\u0000\u001e7-0";
        objectArray[21] = "z!~|#\u001dd)d3E\tc([xy";
        objectArray[22] = Integer.TYPE;
        NewChunks.k[22] = "java/lang/Integer";
        objectArray[23] = "Zl)\u0016\u0011fFv+J\u000brVu`[\u000fzPp:\u0016\u0002c\\0\u001cM\u0010{Pl\u0006Y\u0000xtN\u0007";
        objectArray[24] = ";/qv a8!)qgc4`Wvzg";
        objectArray[25] = "\u0018\u0019$L(k\u0004\u0003&\u00102\u007f\u0014\u0000m\u00016w\u0012\u00057L;n\u001eE6\u000bti\u001e\u0005'\r-0 \u0002-\u00065i!\u0002&\u0015\u0012\u007f\u0019\u000f/\u0007(\\\u0016\u0018&";
        objectArray[26] = "tB\u000bH\u001f@\u007fM\u001a\u0007bXlJ\u0013N";
        objectArray[27] = "CM ,n\u0010F\u0002\u0010$,\u001c";
        objectArray[28] = "Cs\u0017Tn._i\u0015\bt:Oj^\u0019s)I/\u0005\u000eu7_/=\u001bh3yu\u0019\u0016o";
        objectArray[29] = "\u001alP[Md\u0004dJ\u0014\u0000~\u001enSH\u0011t\u001ey\b[\u0017~\u001ddE\u0014\"e\u001f`OY!~\u001faC[\r";
        objectArray[30] = "0\u000e\u001c\u000e\u0000d0\u000e\u000bR\fk*E\u000bL\f~-4Z\u0012Y5";
        objectArray[31] = "@7\"vx\u0016@75*t\u0019Z|54t\f]\rdj!I";
        objectArray[32] = "E\\;BPYYF9\u001eJMIEr\u000fNEO@(BC\\C\u0000:\tCX_\\9BACGC=\u0002F\u0002gA8\u0019NIiA1\u0001CBN";
        objectArray[33] = "h\u001a\u000e,k\u000bh\u001a\u0019pg\u0004rQ\u0019ng\u0011u M60";
        objectArray[34] = "i\u0019szDNu\u0003q&^Ze\u0000:7ZRc\u0005`z_Vv\u0007:\u0453";
        objectArray[35] = "kZP\\tGuRJ\u0013\u0015Pk^EI)";
        objectArray[36] = "Xq@55\u0005XqWi9\nB:Ww9\u001fEK\u0006#k[";
        objectArray[37] = "\u00033W^\u0002:\u001f)U\u0002\u0018.\u000f*\u001e\u0013\u001c&\t/D^\u0011?\u0005oQ\u0013\u0013*\u001f2_\u0002\u0003a\u001b.B\u001c\u0014a%\fY\b\u0019!< \\\u0015\u0004;\t%s\u001f\u001e;\r(^\u0015\u0002";
        objectArray[38] = "P}\u001bd\u0003\u001cP}\f8\u000f\u0013J6\f&\u000f\u0006MG]rZD\u001a{\u0003+\u001d\u0006a.Z|_";
        objectArray[39] = "B:\b<=nF'\b- n\u0005(G:'r_'Jg:i_=\b\u0000=sx+R";
        objectArray[40] = "\u001b\u000b&n7\u0000\u001b\u000b12;\u000f\u0001@1,;\u001a\u00061`xkQ";
        objectArray[41] = "\f8\u0001x<\u000e:\u001d\u0001x+R6\u0012\u001b3+L6\u0007\u001cBz\u0018eBT";
        objectArray[42] = "E40vE;Y.2*_/I-y;['O(#vV>Ch\",^\"Yh8:]+I2$vs'G#9+^!D";
        objectArray[43] = "\u001f\u001c\t\u0013b\u0003\u001f\u001c\u001eOn\f\u0005W\u001eQn\u0019\u0002&K\t6Z";
        objectArray[44] = "]l\u0000z;!Cd\u001a5s!Yn\u0002rz:\u0019D\u0018oV;Y~\u0003vp&";
        objectArray[45] = "\u0007\u001fq8K'\u001b\u0005sdQ3\u000b\u00068uU;\r\u0003b8X\"\u0001Cs`\\<\u001c\u001e8aV \u0004\t8SO7\u0006\u0019U~L<\u0003";
        objectArray[46] = "8\u0014\u001fy\u0016\u001c8\u0014\b%\u001a\u0013\"_\b;\u001a\u0006%.YoIC";
        objectArray[47] = "r\u007fbN\u0006\u0011ne`\u0012\u001c\u0005~f+\u0003\u0018\rxcqN\u014d";
        objectArray[48] = "\u0013;\u0002\u0015/^\r3\u0018Zg^\u00179\u0000\u001dnEW\n\u0006\u0011eB\u001a;\u0000\u0011";
        objectArray[49] = "\u0014[\nQpi\nS\u0010\u001e8i\u0010Y\bY1rPx\u0015s1r\rO\u0011U,";
        objectArray[50] = "$&;\u001d\u000b\u00008<9A\u0011\u0014(?rP\u0015\u001c.:(\u001d\u0018\u0005\"z9E\u001c\u001b?'rD\u0016\u0007'0rv\u000f\u0010% \u001f[\f\u001b p\u0010\\\u0018\u0011";
        objectArray[51] = "\u007f=-1zRc'/m`Fs$d|gUua9z|Sy!-1MIe\"\u0019z|Sy!-";
        objectArray[52] = "M_FR\u007fjM_Q\u000eseW\u0014Q\u0010spPe\u0000D&2";
        objectArray[53] = "Y\u0016F5^1Y\u0016QiR>C]QwR+D,\u0003\"\u0000o";
        objectArray[54] = "1!\u001fH\u0010E-;\u001d\u0014\nQ=8V\u0005\u000eY;=\fH\u043d";
        objectArray[55] = "\u001bc\fj)l2Z\u0010p+0(N\u0000s`!/]\u00066='4[\nv)l\u0013J\u0017l','\u0014";
        objectArray[56] = "\u001ev7^wp\u0015y&\u0011\u0010r\u0000r&Z+";
        objectArray[57] = "\u000e0P7\"Q\u0012*Rk8E\u0002)\u0019z<M\u0004,C71T\blD|$P\b,P7\u0013K\r-EJ5P\u0015+Y~";
        objectArray[58] = "]j+@KTAp)\u001cQ@Qsb\rUHWv8@PLBtb\u012d";
        objectArray[59] = "2*m bJ.0o|x^>3$m|V86~ qO4vlkqK(*o }P9-fk>r2<\u007fbu";
        objectArray[60] = "PY}\u0010N]y`a\nL\u0001ctq\t\u0007\u0010dgwLZ\u0016\u007fa{\fN]Xpf\u0016@\u001dl.";
        objectArray[61] = "\u0010\n\ttg\u0012\r\u001fQV&\u001f\u0015\u0019";
        objectArray[62] = "%\u0005.a8)9\u001f,=\"=)\u001cg,&5/\u0019=a+,#Y:69(/\u001ag\u0006\t4?\u0019\"\u001f83)\u0012:<%.n'; )99\u0004,*";
        objectArray[63] = "q\u0019\u0015c+\u000bm\u0003\u0017?1\u001f}\u0000\\.5\u0017{\u0005\u0006c0\u0013n\u0007\\\u01e5";
        objectArray[64] = "UR\u0003\u0005\r\fIH\u0001Y\u0017\u0018YKJH\u0010\u000b_\u000e\u0017N\u000b\rSN\u0003\u00051\fVL7N\u000b\rSN\u0003";
        objectArray[65] = " \r)e+\u0012<\u0017+91\u0006,\u0014`(5\u000e*\u0011:e8\u0017&Q=2*\u0013*\u0012`\u0002\u001f\u000e*\u0013*\u0019<\u0000&\f:9 C\u000e\u001c-.*\u0014 \r";
        objectArray[66] = "Em{Z+:Ywy\u00061.It2\u00176=O1o\u0011-;Cq{Z\u0017:G}y\u0006\n*^ku\u001a>";
        objectArray[67] = "-`bN\u000e\u0001&os\u0001f\u0001(``";
        objectArray[68] = Float.TYPE;
        NewChunks.k[68] = "java/lang/Float";
        objectArray[69] = "{f+V~5g|)\nd!w\u007fb\u001b`)qz8Vm0}:*\u001dm4af)Va/pa \u001d\"\r{p9\u0014i\u0003u`)\u001fc2m";
        objectArray[70] = "\u0007c1\u001aQp\u001by3FKd\u000bzxWLw\r?#@Ji\u001b?\u0015[Oj\u001aD\"]Ov";
        objectArray[71] = ";~I\u0017\u000ba%vSXCa?|K\u001fJz\u007f]P\u0019Iq0ql\u0003Ud=vZ\u0004";
        objectArray[72] = "ZK6t 2DC,;G3UX!aa5";
        objectArray[73] = "\u0014I!V\u0016D\nA;\u0019tX\r\\";
        objectArray[74] = "h:d\\C&h:s\u0000O)rqs\u001eO<u\u0000#F\u001f{";
        objectArray[75] = "L\u0019~|YmL\u0019i UbVRi>UwQ#9f\u00053";
        objectArray[76] = ":}wG\u000bd:}`\u001b\u0007k 6`\u0005\u0007~'G4XQ?";
        objectArray[77] = "/\u007fec0L3eg?*X#f,..P%cvc#I)#w9+U3#U\"0U$Xv$.J";
        objectArray[78] = "-\u000fg74d-\u000fpk8k7Dpu8~05 (l";
        objectArray[79] = "\u0018$ia!9\u0018$~=-6\u0002o~#-#\u0005\u001e/y~f";
        objectArray[80] = ":c;B\u0013b&y9\u001e\tv6zr\u000f\r~0\u007f(B\u0000g<?9\u001a\u0004y!br\u0002\u0004c\"~.\u0007OR#t2\u00181v6z9\u0018";
        objectArray[81] = "%$_U#\f%$H\t/\u0003?oH\u0017/\u00168\u001e\u0019NwS";
        objectArray[82] = "1r\u001eRJ,1r\t\u000eF#+9\t\u0010F6,HXJ\u0014r";
        objectArray[83] = "M/pd\u000e1M/g8\u0002>Wdg&\u0002+P\u00152r[h";
        objectArray[84] = "NTJ\u0012\u000ewNT]N\u0002xT\u001f]P\u0002mSn\u000f\u0005T,";
        objectArray[85] = "Xm=\u0018Gu\\p=\tZu\u001f\u007fr\u001e]iEp\u007fC@rEj=$Ghxmv\u001fHh^k";
        objectArray[86] = "\u0000\u001c*M%x\u0000\u001c=\u0011)w\u001aW=\u000f)b\u001d&iVz#";
        objectArray[87] = "?&uX5Q#<w\u0004/E3?<\u0015(V5z~\u0019 C9:uX\u000eh?3u\u00135";
        objectArray[88] = "$0\u0016('b'<\u0005g@x=%\u0001'}";
        objectArray[89] = "<Z\u001b\u0014r03C\u0019[\u000f-;K\u0001\u0010\u0018%\"^+\u001a.)7O";
        objectArray[90] = ".>>N'\t06$\u0001M\u001d0:";
        objectArray[91] = "#U\u0018T\u0016`?O\u001a\b\ft/LQ\u0019\b|)I\u000bT\rx<KQ\u0245";
        objectArray[92] = "(-\u0012y\u001ao47\u0010%\u0000{$4[4\u0007h\"q\u00198\u000f}.1\u0012y!V(8";
        objectArray[93] = "j8UQP\u0000\u001f\u0018^^AO~\u0016UUE\u0015\n";
        objectArray[94] = "q=MQ\u001a^m'O\r\u0000J}$\u0004\u001c\u0007Y{a_\u000b\u0001Gmac0=_w#Y";
        objectArray[95] = "P)i\u001c=X%\tb\u0013,\u0017D\u0007i\u0018(M0";
        objectArray[96] = "y\rva\u0002De\u0017t=\u0018Pu\u0014?,\u001cXs\u0011ea\u0011A\u007fQd;\u0019]eQR'\u0011EC\u000bx#\u0003";
        objectArray[97] = "~d\n\u0006}\nb~\bZg\u001er}CKc\u0016tx\u0019\u0006n\u000fx8\b^j\u0011eeCZj\u0011us\u001f\u0006J\ttx\u0019zj\u0011us\u001f";
        objectArray[98] = "\u001d^!~\t\b\u0001D#\"\u0013\u001c\u0011Gh3\u0017\u0014\u0017B2~\u001a\r\u001b\u00023$\u0012\u0011\u0001\u0002\u0003>\u000f\u0014\u0006U\u0013$\u0012\u0011\u0001";
        objectArray[99] = "0Zr$r|0Zex~s*\u0011ef~f-`78&\"";
        objectArray[100] = "kN";
        objectArray[101] = "\u0007\u000eMip^\u001b\u0014O5jJ\u000b\u0017\u0004$nB\r\u0012^ic[\u0001RX\"lO\r\u000e\u0004\u000ePN\u0006\u0018O5gY[8";
        objectArray[102] = "F?'\u0014){M06[JvX6";
        objectArray[103] = Double.TYPE;
        NewChunks.k[103] = "java/lang/Double";
        objectArray[104] = "v(%]\rzj2'\u0001\u0017nz1l\u0010\u0013f|46]\u001e\u007fpt'\u0005\u001aam)l\u0001\u001aa}?0]:y|46!\u001aa}?0@;";
        objectArray[105] = "JgO-;>JgXq71P,Xo7$W]\u000f6n`";
        objectArray[106] = "Y\u00060$~8]K30F:WGY.{8\u0002Xd%\",V;3z)!\u0001I)'v+:";
        objectArray[107] = "6I\u0007r2hi\u001cNi\"T\u0233s@s68~\r]c,%\u000f";
        objectArray[108] = "p~'OZw\"{&^^\u000f(ggHIw.erY^B/}zYBW.zzYRh/\u0001\"ZO3+owULh'\u0001\"OJ?qeu[V>q\u0001\"UQ4w8\"\u001eUfx\u0001";
        objectArray[109] = "p\f'3,\u0007,\u000f/3KU\"\nD !g#\u001ac<-S5f&cqY-\u0016z'3\u0002pfue$\\u\u0014o8{VN";
        objectArray[110] = "Z)\u0016v%W\u0003>\t4\u0019\u0285g\u007f\u000f?#G\b~\u001c~$";
        objectArray[111] = "$!HK&\u000f}6W\t\u001a\u00bf\u0019s\u0017\u0010x\n{!\u0012\u001d'\u0019";
        objectArray[112] = "\u0003y\u00064V\u0004\u0007#\u0011>nS\u001d+\u0011<nRA)\u0018}\u001cH\u001cv\u0012F";
        objectArray[113] = "\u0006\u0002+e\u0001\u0010^\u0010.1;\u0007f\u0001xn_RZ\u000f(a\\+\u0007\\u;B\u0017\t\fz8;";
        objectArray[114] = "G=^/\n\u0013I(J'd\r@\u0019U)\tqF+V,]\rN,E)d";
        objectArray[115] = "0\u007f\u0013GA-8'BB\".8.\u001d\u0011uq`sA}L>5!HEM9hs";
        objectArray[116] = "\u001aw)?^UH5n2\f7L'n\u0017RXL'hS\fPOs`1E\nN kS";
        objectArray[117] = "\u0000+M(/3R.@w<QV}S\u0014(5D}u\u0005\u000bQWnC(piVi\u001ezA";
        objectArray[118] = "ED\u001b\u000fZGT\u001f\u0017G1\u0013P[\u0005P]!\u0004\u001d_\u0007\u0001vSY\tU\u0000NR^T\u00071IWN\u0017LM\tZC\u00197";
        objectArray[119] = "\nA\u00196qf\u000e\u001a@~q\t]E\u0016bm^\u0002\u0018F?\u0001c\u000e\u0018\u0002c\u007fo\u000e_B";
        objectArray[120] = "Ss\u0005=,}\nd\u001a\u007f\u0010\u00f1n%\n`)*\u0005|\u001d\u007fk";
        objectArray[121] = "(\u0018C;\u001a<q\u000f\\y&\u015a\u0015NZr\u001c,zOI3\u001b";
        objectArray[122] = "Lo3u\u0000rDl'|}!\u0018l o} Dn).\u000f:\u00191#\u0015";
        objectArray[123] = "Z\\J$6\u0007\u0003KUf\n\u026fgY\u0011`v\n\u0002\tKsj";
        objectArray[124] = "_\u0019XV\";\u0006\u000eG\u0014\u001e\u0215bOA\u001f$+\rNR^#";
        objectArray[125] = "c\baD\u000eTs\u0014*\u0005`Ah\u0003uX\tMQ\ruH\r+cYh\r\u0003\u0016h\u0000|Y`";
        objectArray[126] = "j \u0005?I\u0010v}\u001f?*\u0019t(\fT\u0013K#M\ti\u001a\u0012v3\u001exQO\u0013";
        objectArray[127] = "`Q\u001e`\bi9F\u0001\"4\u037a]VG \fa`]\u001e4X";
        objectArray[128] = "0s\t\u0013O4!(\u0005[$`%l\u0017LHRq!J\u0011\u0019\u00058}\u0017UI?%zKW$iuiOH\u0019b,}\u001b+";
        objectArray[129] = "\u007fK/\u000e~{/\u0011<\u0012\u0018d|\u00115\fu_\u007ft\"\u001fx`|N?\u0018$b\u0011\u0018o\u000b },\u00136\u001ft\u001e";
        objectArray[130] = "&&J\u0006BP2mI\u0002yN-j\u0012\u0005\u0015|})BYy\u0012.n\u0017\r\u001b\u0010+.\u001d\u001ay\u0012*oBZ\u001dE>sCZy\u0012*oBZ\u001dE>sCZyAxy\u0012Y\u000b[%&\u0018b";
        objectArray[131] = "#v\u0006f/\u000fza\u0019$\u0013\u001f\u001e$R>~Yww\u0000.q\u001a";
        objectArray[132] = "o.\ff\u0018H69\u0013$$\u0117Rx\u0015/\u001eX=y\u0006n\u0019";
        objectArray[133] = "k\u001av'6y+D'61A7\u0012492-\u0005Cpco|R\u0015ue,$,\u0019u\"lA>B1a6|5\u001b%5U";
        objectArray[134] = "C.\u000f9i\u0006\u0005x\u0016f.k\u0016{\n@x\u0017\u0003w\u0006^m\u0002\u0012uv?)\u001aDz\u0013c/W\u001b|v";
        objectArray[135] = "\u007f_z7\u0013NoC1v}OzWw+:_\u0013_7?ER.Tn+\u00111\u007f_z7\u0013NoC1v}";
        objectArray[136] = "SXOq 4\nOP3\u001c\u03b5n\u000eV8&$\u0001\u000fEy!";
        objectArray[137] = "Z9\u001c\u0018'?\u0003.\u0003Z\u001b\u04fegkH@vi\u000e8\u001aPy*";
        objectArray[138] = "7mJ\u000f%p<<@\u0015\u0019/j{@\bu\u001d>:\u001fQ(Jk:YWzw`cM\u0003\u0019";
        objectArray[139] = "];@r'w]x[jFfA5qp;oOI@j:0^7T-4y,";
        objectArray[140] = "\"R\u0004bx {E\u001b D\u0258\u001f\u0000Q!/rcS\u0006`65";
        objectArray[141] = "S3\r]p}\n$\u0012\u001fL\u0205n(S\u000e4/\bi\u0005\tL,T1\n\u001csz\u0012e\u0016d&.\u00018R\u0016<s^2i";
        objectArray[142] = "2v9!Q'9'3;mxo`3&\u0001J;!l~T\u001dn!*y\u000e ex>-m";
        objectArray[143] = "\u0010\frO1TI\u0013nD2kL\u0002rN1\u0007~T6\u0010lR)\u001e7^=\u0015\u0013^vN1kCWaNm\u0019Y\n>DV";
        objectArray[144] = "?iO5-q 5\u001ddHw-.\u00112$E{bKdt\u0012y4\u000162|{6\u001c8w\u0012";
        objectArray[145] = "Ua(Z;\u001f[1'YBMS'|W>#Ua(Z;\u001f[1'YB\u001aI3kSs_\td!\u000eBB\bl}G~LXc~>";
        objectArray[146] = "zo\u0013\f\u000e\u0011=l^VK}&;RV\u0016\u0011\u0014l\u0011\u0007AFC<\u0013\n\b\u0018=0\u0013MH}";
        objectArray[147] = "\u000f\thp'\u0019\\^)i`eMUnE\u007f\u001eWRs\u007f\u007f\u0019G8+wrYO\u0002tbr\u0005\b8+*d\u000e\u000fDx}%\u0017H8";
        objectArray[148] = "TY@25?\u000b\f\t)%\u0003\u03a5cAxss\u0013_\u001e-:h\u0003";
        objectArray[149] = "zRF\u0000\u001d,3\u0001LG\u0005B\f6coo{}\u0000\u0014L\u00012.\nST";
        objectArray[150] = "~\u001d\u0003#\u0001Q.\u001cSp\u0007m\u0003&-\u001d+$\u001b,5\u0004 7\u0002(>J^\u00155\u0013\u0003.\u0019\u00036\u0002\u0004";
        objectArray[151] = "'\u001au\u0003o\u0019\"\nx\u0003yap\u0019v\u001c\tXf\u0006!I8\u0001%\u0004jF\tXg\u0007k\u001fq]w\nk\t\t";
        objectArray[152] = "~\u001a`0\u000b\u0007t\u0004\u007fp0A-\u0019p&K?x\u0018\u007f/B\u000e$Fru0";
        objectArray[153] = "[ Bj\r;\u00027](1\u0262f9W1\u0001:\u001euK3\u000b";
        objectArray[154] = "w\u001b\u0016\u001c$Yf@\u001aTO\rb\u0004\bC#?6BQ\u0015pha\u0006\u0004F~P`\u0001Y\u0014O";
        objectArray[155] = "\u0011cOC/`G%\u001b_W:F%FG;\b\u0011g\u001c\u0018k_Od\u001aBi9Fg\u0018BW";
        objectArray[156] = "\u0007O\nS6\u000e\u0004R\u000b\u0016F\u001e\u0012T=F:\u0018\u007fQ\u001c^z\u0012\u001dMADzq";
        objectArray[157] = "\u0006^:\u0007\u001dvV\u0004)\u001b{r\u0014\f=\u0012\u0007t\u0012a~\u0017\tu\u0003\u0000 \u0015\u001c+Wa";
        objectArray[158] = "\u0013D.\"vvMF;|\"\u0017LE,8\u001d(@A.?ahML D";
        objectArray[159] = "S]-C2\u0006\u0014K.R5b\u0004B%T:\u001ej\u001c&U)\u0004\u0012\u00196X)\u0012jDc\u00007\u001bVJ3\u000f4b";
        objectArray[160] = "b\u001a&s)\u0012;\r91\u0015\u0551_L?:/\u00020M,{(";
        objectArray[161] = "fQSeE$4\u0013\u0014h\u0017F%\u0001\u0007hU:2\u00163dR:>\n\u0007r.\u007faV\rj^#%\u0014V7.,g\u0003\b2\\6:\\\u0002\t";
        objectArray[162] = "F\r)Y.!BW>S\u0016f]@:+xcPPf\u0013yd\r\u0002W";
        objectArray[163] = "6{Dz\trhyQ$]\u0013o~MZ\u000fcs\u0017Z!\u001b+l*Qx\u000f\u007f\u000f";
        objectArray[164] = "8_K\u000b\u0013Nq\fAL\u000b K%zxa\u0019?\r\u0019G\u000fPl\u0007^_";
        objectArray[165] = "Pee0x.\u00196ow`@3\u0016E\u000e3~\u0005e{`z-\u000f\"c";
        objectArray[166] = "QZ;\u0012QAA\u0017o\"Z@DK6Nh\u001d\u0003\u0011i\"O\u0017RShD\u000eAU+k\u0018VN@\u0014=^\u0002R8";
        objectArray[167] = "X&&Q\u0015z\u0019p!)IqT|+E{%\u0010$}\u0012,&Oq7\u0012\u0014,Qnw)\\&BduO\u001dpE\u001c";
        objectArray[168] = "OVlb]/\u001b\u0016am3\u02abu\u0011bf]+KF{;_\u0013";
        objectArray[169] = "H\u007fJOk@\u001dnZJ7{\u000f\u007fAXb<\u001f\u0016\u001cOvKIrK[jJI\u0016\u001cL`\u0011\u0015-I]p\u0014I\u0016";
        objectArray[170] = "'_\u001f\fOA~H\u0000Ns\u0278\u001aU\u0007W\u0012\u0013f]\u0000D\u0017";
        objectArray[171] = "L)\u0014X\u0010*I8W\\\u001e\u0014\u0018)\u0012A\u0005\u0014\u0014oYB\u0006(\u001a?VA\u007f-\b=\u001aKNhHjP\u0016\u007f~M<\b\u001d\rd\u0010c\u0002&";
        objectArray[172] = "@F\n.\u0006*]VYvk.QQs*\u0002-QA71\u0000|_@\\,\u0010/\u0007-";
        objectArray[173] = "d\u000f*?*,%G#:\"O7\u0013u<tOgFk`~*;@&?xO7Fu=)=-\u001b*7\u0012";
        objectArray[174] = "w6\\bh'3n]*{\u0018+:\\pwt\u0019n\u0019+()N'\u001azh!(fL}\u0010";
        objectArray[175] = "S\u0004\u0007ZmE\n\u0013\u0018\u0018QGn^S\u000f1K\u0000\u0016\u0004\u0006:.__\u000f\u00034@\u0017\b\u0006\bQ";
        objectArray[176] = "|\u0015{\u0013\u001e?,Oh\u000fx1vGo\u0015x0*EfT\n*w\u001alo";
        objectArray[177] = "A\u0001\u0011E#\u0001\u0012\u0003\\D:8\u001d\u0003\u001c_>T/RY\u0000d\u0003xQ\nV+C\u0004\u0011\u0007[%8";
        objectArray[178] = "\u0015\no/?Z^\u0014`1>0C\u0007a\u0006%MJ\tfM|^\u0015P%2<\nH\u0011lM";
        objectArray[179] = "\u0011CMJu\u0013B_\u0003\u0018\t\u0012\u001bCW\u0017^ED\u001f\u000b{0\u001dK\u0013\f\u00142\u0015\u0014H\u0002";
        objectArray[180] = "xF\u0004O4i'D\fM*\u0002&\u0000\u000bM*k%z\tR `pB\bU}2A";
        objectArray[181] = "\u0006\n\f[b<YL\u0003\f,CP\u001d\u001do19A\u001d\u001bu\u0004C^LPP%\u007fP\u001c_S\\";
        objectArray[182] = "\u0012A^K\u0017aKO\u001fF\u0012\u001fWPHF\fgBPLF\u001cn+\u0013\u001fLImEZLF\u000eu+D_L\u0015.\u0013EX\u0011G\u001f\u0012\u0014M\u001e\u0005q[GGY\u001d\u001f";
        objectArray[183] = "3V@f\u000eYlW\f&3]-\u0011YzH0k\u0006YlHL+\u000bTb3\\i\u0015\b}\u000eW0\u0001\\\u001e";
        objectArray[184] = "\n\fb\u0010\u0017\u0019\b\u0004=K\u0019vV\u0000/MO\u001adQi\u0010\u0010M3T<\\R\f\n\u0007>\u0011S\u00153";
        objectArray[185] = "/l\u001e6\u0012Yn$\u00173\u001a:zgG+r^\u007f{CT\u0013Hd#LiST.d\u001eT\u0013Hd#LiST.d\u001eT\u0013Hd#LiST.d\u001eT\u0013Hd#LiST.d\u001eT\u0013Hd#LiST.d\u001eT\u0010]{f\u0015l\u001aCd&.8\u0017C.~\u00133NWz\u001dBiS\u0002u I0GV\u0016sP8H\u000b.rWe\u001a:|%A4\u0011Hfx\u001e>*";
        objectArray[186] = "c:G\u0010\u001d\u0006kb\u0016\u0015~\u000egzMM\u0012<:=\u0017\u001a~\u0005tjO\u001bF\u0004s7\u001d*";
        objectArray[187] = "AhVPv*\u0000>Q(*!M2[D\u0018u\th\u0002\u0014O\"O>^\u0019w#Hc\f(";
        objectArray[188] = "\u000b;~&=\u0013\u0003<m#\u0004\n\t+}=\u007fo\u0006ze\u007fgR\r#q+\u0004";
        objectArray[189] = "FO \"~M\u0007\u0007)'v.\u0012X|@,\u0016\u0010^+26KOT\u0010";
        objectArray[190] = "d\u0014W)VR%F\u0018{\tn#F\fdU)3/\u0006gT\fl\u0017\u0007`\t^]\u0016S&\b\u0000aW\u0001iZ_]";
        objectArray[191] = "F%kZsD\u001f2t\u0018O\u0546{w4\u0001-A\u0019%1\frR";
        objectArray[192] = "\u0000+B/YW\\(J/>\u0003S=$(Z\u0011SAE+W\u001eE=\u0005&Z\u0010>";
        objectArray[193] = "\u000f3oz~a\u000b~lnFw\u0001r\u0006p{aTm;{\"u\u0000\u000e";
        objectArray[194] = "_f3OzO\u0000d;Md$8\u001d\u0011`\u0002\u001dZ93TiBX11J";
        objectArray[195] = "?\f%\u0006JK7Tt\u0003)H7]+P~\u0017o\u0000v<GX:R~\u0004F_g\u0000";
        objectArray[196] = "2=am\bln< ?X\u0015d2dVX~h2d\u000e\bvrd|eZns` \u000e";
        objectArray[197] = ";6k5\u001c\nh*%g`\u000b16qh7\\nk*\u0004\t\u0014:k{h\u0019Yn";
        objectArray[198] = "B^d![Y\u001bI{cg\u0254\u007f\f;z\u0005\\\u001d^>wZO";
        objectArray[199] = "#\u0018B\u007f\u0011?cL\u001f>X@{\n\u0016?@<}\f{|E2|\u001d\u001a\"G'\"I{";
        objectArray[200] = "aoZhq\u00068xE*M\u0573\\9C!w\u001638P`p";
        objectArray[201] = "dl\"?\u001b\u0017-?(x\u0003y\u0012\b\u0003L/ydl\"?\u001b\u0017-?(x\u0003";
        objectArray[202] = "zEp6\u0015wgUj+dsh[k!\u0018d\u007flp=\u000fd~Og7d0:U4#\u001elz\tu:dc=[ja\u0016y`\u0004`Z";
        objectArray[203] = "\u001a0B%7M\u00123V,J\rW\"y+\u0003\u001fQ3^9JJ@7J>6\nM:DEu\u001fC,C95\u0012N\"8z \u001cX%D:-\u0011V^";
        objectArray[204] = "VA\u00068\u0002|\t\u0014O#\u0012@\u01f3{\u0007w\u001bzTF\u00034\u0005<\u0013{";
        objectArray[205] = "Ph<^\u007f\u0002\u0016>%\u00018o\u0005=98j\t\u0006=?\u000f}oS!u\u0000?\f\u0012i|\u00057o";
        objectArray[206] = "ABY@\u001f,\u0018UF\u0002#\u01e4|\u0010\f\u0003H~\u0000C[BQ9";
        objectArray[207] = "y\u0013\fX7z)I\u001fDQv{@q\u001b;veW\r[6{k,\u001d\u0019('t\u0011\u0016@<s\u0017";
        objectArray[208] = "\u0017@ \u0007wq\u000bX&@\u0017/\u0012I(\u0013@xK\u001dvC\u0017%N\u0018.Aq,M\u001a.";
        objectArray[209] = "$a/iv\u0017.\u007f0)MA\u007fk&~\u001a\u0016'>y)M\u0015yk9)u\u001fgty";
        objectArray[210] = "g*\u00173p >=\bqL\u054cZ$\u0012c0u:1\u000fiwK";
        objectArray[211] = "a{o\u0002\u001e]18v\b'^c9O\tA_o*\\\u0007[Q\u000e%n\u0004E_l+{\u0010M1";
        objectArray[212] = "\u0018\u00116MM@\u0005\u0001,P<\u014dg\u001fw\u001f\\[\u0004\u0000+M\r>\u0017\r,_Q\u0004\n\np]<O^\u0010'_\u0006\u000f\u001f\u0000+!V\u0006\b\u0000wSL[W\nL";
        objectArray[213] = "z\u0007tD\u0013'r\u0004`Mnp'\u0015\u000e\u001b\u0004v8\u0012r[\t{6i1N\u0007m1\u0015qC\ncJ";
        objectArray[214] = "(]vZ{QqJi\u0018G\u01d9\u0015\u0006|\u0019'G-\u000e\u007f\r.";
        objectArray[215] = ".\u001av\n\rW~\u001b&Y\u000bkh\u001cv\u001f\u00060k\u001cv\u0005\u00047p(v\u0007\u0006kv\u001au\u0002R\u0017~\u001df\u0007k\n+Ws\u001aW\u0004{Xpc\u0007Vn^t^\f\u000fz\n\u0017\u000fV\u0012/\u0005*\u0004\u000f\u0006{f}[\u0004\u000b,\u0014g\u0006[\u0001\u0017";
        objectArray[216] = "mz=\f\u0017\u007f}7i<\u001c~xk0P.);:g\u0007yy97.Y\u0007u9pn<";
        objectArray[217] = "\u0003Wp2mIZ@opQ\u0438>R+v-D[\u0002qe1";
        objectArray[218] = ".KM\t\u0005=:\fC@w&9MQW\u001b\u0014m\u000b\t\bKC=\r[\n\u0014.5U\n\u000fw";
        objectArray[219] = "d\u0012,Lq\u0018pU\"\u0005\u0003\u0003s\u00140\u0012o1%QnM9fp\u0016<\u00172^q\u0011aE\u0003\b`\u00042D;\tgY`u";
        objectArray[220] = "jdn\"'nbgz+Z==lh+;0!Iy3Zi0cf9&)=nhB6k#2w\u007f=27f\u0014";
        objectArray[221] = "yBF\u0006\u007f?m\tE\u0002D*~\u001f\u001a\u000e\u0013z'KDb*:s\u0010OZ+=.B";
        objectArray[222] = "c6qyUr'np1FM?:qkJ!\rn40\u0015}Zm7bN5e;q6RM";
        objectArray[223] = "F.YygV\u0013?I|;m\u0011#Qz\u007f3\u0016#K~\u0003T\u0015>\u0006+g\u0003\u0001\"\u0007+\u0003";
        objectArray[224] = "\u0007Q\b9eS\u0013\u0016\u0006p\u0017H\u0010W\u0014g{zD\u0011N8/-D\u0012I:hA\u0003\u0011\u0004`--";
        objectArray[225] = "W>JpG\n\u0007dYl!\u000eBLRt]\u001e9m\nu\u0019\f\u0004fSaMo";
        objectArray[226] = "k\u001b\u000f[\u0017\f9\u001a\u0019\u0002\u000b1=\b\u000bg\u0006K.\u0004\u001e[3P9\u0006\f?V[+UO[\u0001O7TO?";
        objectArray[227] = "\u001bU#\u0017}\nDToW@;5+\u001e3\u001c.|\bi\u001f8^\u0015WhSx";
        objectArray[228] = "\u0014\u0007MmWp\u0013\u0012Mt*s\u001e\u0014\bvPd5\n\u0013QWm\u0017mJ}C{\b\u0011\npNusR\u001f~Xr\u000f\u0012\u0012sV\t";
        objectArray[229] = "b@\u0010\\N^1\\^\u000e2_h@\n\u0001e\b6\u0017RmT\u00011IU\u0016@J2M";
        objectArray[230] = "/R+)r\u0019vE4kN\u04d4\u0012\u00042`t\t}\u0005!!s";
        objectArray[231] = "k\u000bL\u0000\u0004H=M\u0018\u001c|\u0012<ME\u0004\u0010 k\u000f\u001fYCwa[O\u0003@Mj\nE\u0019|";
        objectArray[232] = "L6A\u0003\u0004K\u0015!^A8\u0384q4\u0019P\u0002C\u001c<A\u0001\u0007 \u001beJZ\u0003R\u00018\u0015P8";
        objectArray[233] = "d)_\u0006\r$=j]M\u0002\u0015;6E6\u0004m8a\n\u0007].:*\u00056";
        objectArray[234] = "lHU\"LJ;V\t}L!0S\u001aA\u001eS'\u0004\b|^OmCZA\u001eS'\u0004\b|^OmCZA\u001eS'\u0004\b|^OmCZA";
        objectArray[235] = "R@;:\u0004.F\u00075sv5EF'd\u001a\u0007\u0011\u0000\u007f;HPT\u0001#?L;Z\\?cv";
        objectArray[236] = "\"Q]\u0003,\u0007{FBA\u0010\u0431\u001f@\u0006DbT#D\\Sh";
        objectArray[237] = "\u0011zN$7^\fj\u001d|ZX\u0014l\u001a#!5R{\u001a5!I\u0012v\u0017;ZYPhK$gR\t|\u001fG";
        objectArray[238] = "W8'\u001eH\n\u0016jhL\u00176\u000fedpOR\u0013n\u0018@XZ\f2 A_\u0007^\u0003";
        objectArray[239] = "\u00041ch\b<[wl?FC\u0456K7}[,\u00034h;T{M";
        objectArray[240] = "\u0017N1I\u0005 \\P>W\u0004JAC?n\u001e,\u007f.-U\u0013(\u001f\u0016,RNz.";
        objectArray[241] = "\u001ag\u0012\\XZ\u0012?CY;R\u001e'\u0018\u0001W`C`BX;Y\r7\u001aW\u0003X\njHf";
        objectArray[242] = "[yJc\u001a[G$PcyREqC\b@\u0000\u0013\u0014C<\u0007\u0001I%Rg\u000bI\"";
        objectArray[243] = "\u0015\u001a7t @\u0002\u000b|)E[\u0005\fgs)iRI8/t>\u0015\u0016g\u007f$SY\u000fa}ETP\u001fg/7N\r@m\u0014";
        objectArray[244] = "$A2\n\fp9QaRa]\u0015vO$;\u001b$A2\n\fp9QaR";
        objectArray[245] = "`\u0005\r\u0014qs0_\u001e\b\u0017}i\\\f\u0001vpu:O\u0002~duF\u000f\u000fsj\u000eVM\u0011/u3]\u0014\u0005{\u0016";
        objectArray[246] = "k#4a\u0000\fn(-}\u007f\u001fx&\u0000q\u0002\u0016v\u0002,j\u007f\u0019)0qr\u0012\u0011qat\u0011";
        objectArray[247] = "%Sw\u001c]Y1\u0018t\u0018fG.\u001f/\u001f\nuxZsGX\"*_%B\u0005O\"\u0007tGf";
        objectArray[248] = "\u0001w[*&X\u001cg\brK~;Pf5 \u000e\u001eq\r(0]F";
        objectArray[249] = "K\u0002`\u0018\u000b>OA~^L\u0003\bPhCK\u007f\u001fGIC]g\u001e=8HYq\tAxET\u007fr\\;\u0013TzNRk\u001cW\u0003K\fk\u0012@y\u000b@zPM\u0003\u0018\u0005hB\u000bq\u0002X7H0";
        objectArray[250] = "RtYr4J\u0000 ^};,\u0005z\b|&{R'[\"u,Ru\u001d}%NPp]w2";
        objectArray[251] = "Mt-8\n,\u0014c2z6&p`r?V\"\u0013\u007f.m\u0007G\u001c\"09Uz\u0017{$m6+Mfqb\u000b \u0014r%\u0001";
        objectArray[252] = "OGHBgJ\u0006\u0014B\u0005\u007f$\u0019\u0014X&Znv\u0017Z\u0010w\u0015N\u0016]M%$";
        objectArray[253] = "bn-M~S;y2\u000fB\u00cf_84\u0004xC09'E\u007f";
        objectArray[254] = "s\u0011h1-ulHlsF(\u0011\u0011ny\"}-\u001f>v!\u0004pLc,?8~\u001cl/F";
        objectArray[255] = "$&_^1\u0019{$W\\/rpcAT-\t\u001d%VT;\tae[Y5rq'E\u0005*Oz~QQI";
        objectArray[256] = "2y\u0002D\u0018f&2\u0001@#x95ZGOJnr\u0001\u0019\u0013\u001dm;H\u001eA -'\u0002Y\u0013\u001d";
        objectArray[257] = "b@\u001f5&JcO\u00046$/\u0004m5K\u0003/b@\u001f5&JcO\u00046$";
        objectArray[258] = "\u001f\u00075\u0018\\t\u0003\u001f3_<*\u001a\u000e=\fk~DZcX< F_;^Z)E];";
        objectArray[259] = "(4_Q0:q#@\u0013\f\u0201\u0015>G\nmhi6@\u0019h";
        objectArray[260] = "o_\\\u000b9Ek\u0005K\u0001\u0001\u0018i\rX\u0010}\u001eo`\u001b\u001cp\tw\u0011\u0013\t{\u0003x`";
        objectArray[261] = "mzj?+\"4mu}\u0017\u01bcPc\u007fd'#(/cf-";
        objectArray[262] = "g0Q\u001cq\u000fxl\u0003M\u0014\tuw\u000f\u001bx;!1UB)l!3T\u0004)Tv`\u0012Mvl";
        objectArray[263] = "6)\u0018e~\u0001e7\u0007|=~w.\u001bbz~nhK`\u007fB`8Dc\u0006\u00147;\u001a?t\u000ejd\u0010\u0004";
        objectArray[264] = "\raV3y}L)_6q\u001eO}\u001a\u0015 xYO\u0007==~4)\f(q&P~\u00184p&4z^>!%F`\u0003a+\u001e";
        objectArray[265] = "\u0018\u001e\u0016\u0007zwEP\bS\u001b{\u001e!\u001f\u0007e/\tNL\u001b+}";
        objectArray[266] = "_S\u001e$*}\u0000RRd\u0017Py03\u001d[C}.2\u001dPR8\u000eT,o)QQU`/";
        Object[] objectArray2 = objectArray;
        objectArray[267] = "h8]l\u000687:Un\u0018S\u001aYeS9\u0016Q=\u0002l\u001d+:b\u0000d\u001f5";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = NewChunks.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                NewChunks.j[n] = clazz = Class.forName(k[n]);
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
        Field field = NewChunks.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = NewChunks.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = NewChunks.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = NewChunks.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = NewChunks.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = NewChunks.o(clazz3, string2, clazz2)) != null) {
                    NewChunks.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = NewChunks.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        NewChunks.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = NewChunks.D(742813477970321L, 0L);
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
        Method method = NewChunks.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = NewChunks.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = NewChunks.C(l, l2);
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
                clazz3 = NewChunks.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = NewChunks.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = NewChunks.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        NewChunks.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = NewChunks.D(742813477970321L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = NewChunks.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        NewChunks.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = NewChunks.D(742813477970321L, 0L);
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
            if (c == 'd' || c == '\u00f0' || c == 'r' || c == '\u00e6') {
                field = NewChunks.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'd' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f0' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'r' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = NewChunks.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = NewChunks.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/NewChunks" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(NewChunks.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(NewChunks.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(NewChunks.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

