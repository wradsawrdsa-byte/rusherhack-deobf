/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.channel.Channel
 *  io.netty.channel.ChannelFutureListener
 *  io.netty.channel.EventLoop
 */
package org.rusherhack.client.impl;

import io.netty.channel.Channel;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.EventLoop;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.RejectedExecutionException;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2535;
import net.minecraft.class_2547;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_2827;
import net.minecraft.class_2987;
import net.minecraft.class_310;
import net.minecraft.class_746;
import net.minecraft.class_9145;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.client.IMixinConnection;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl4;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$220;
import org.rusherhack.client.impl.Rusherhack$231;
import org.rusherhack.client.impl.method38;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class PingSpoof
extends ToggleableModule {
    public final List<class_9145<?>> method41;
    private final EnumSetting<Rusherhack$231> field290;
    private final EnumSetting<Rusherhack$220> field49;
    private final NumberSetting<Integer> method23;
    public static PingSpoof field367;
    private boolean field176;
    private final Map<class_2596<?>, Long> field515;
    private final Map<class_2596<?>, Long> field408;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe(priority=-1010, ignoreCancelled=true)
    private void field359(EventPacket$Send object) {
        Object object2;
        boolean bl;
        int n;
        block38: {
            block37: {
                block36: {
                    class_746 class_7462;
                    block35: {
                        class_310 class_3102;
                        block34: {
                            block33: {
                                boolean bl2;
                                block32: {
                                    long l = a ^ 0x438811FC5B18L;
                                    n = RusherhackImpl33.field192();
                                    PingSpoof module_425F2B = object3;
                                    Object object3 = object;
                                    object = module_425F2B;
                                    try {
                                        try {
                                            bl2 = ((Rusherhack$231)((Object)((PingSpoof)object).field290.getValue())).equals((Object)Rusherhack$231.OUT);
                                            if (n != 0) break block32;
                                            if (bl2) break block33;
                                        }
                                        catch (ConcurrentModificationException concurrentModificationException) {
                                            throw PingSpoof.a(concurrentModificationException);
                                        }
                                        bl2 = ((Rusherhack$220)((Object)((PingSpoof)object).field49.getValue())).equals((Object)Rusherhack$220.DELAY);
                                    }
                                    catch (ConcurrentModificationException concurrentModificationException) {
                                        throw PingSpoof.a(concurrentModificationException);
                                    }
                                }
                                if (bl2) {
                                    return;
                                }
                            }
                            try {
                                try {
                                    class_3102 = Globals.mc;
                                    if (n != 0) break block34;
                                    if (class_3102.field_1687 == null) return;
                                }
                                catch (ConcurrentModificationException concurrentModificationException) {
                                    throw PingSpoof.a(concurrentModificationException);
                                }
                                class_3102 = Globals.mc;
                            }
                            catch (ConcurrentModificationException concurrentModificationException) {
                                throw PingSpoof.a(concurrentModificationException);
                            }
                        }
                        try {
                            try {
                                class_7462 = class_3102.field_1724;
                                if (n != 0) break block35;
                                if (class_7462 == null) return;
                            }
                            catch (ConcurrentModificationException concurrentModificationException) {
                                throw PingSpoof.a(concurrentModificationException);
                            }
                            class_7462 = Globals.mc.field_1724;
                        }
                        catch (ConcurrentModificationException concurrentModificationException) {
                            throw PingSpoof.a(concurrentModificationException);
                        }
                    }
                    try {
                        try {
                            bl = class_7462.method_5805();
                            if (n != 0) break block36;
                            if (!bl) return;
                        }
                        catch (ConcurrentModificationException concurrentModificationException) {
                            throw PingSpoof.a(concurrentModificationException);
                        }
                        bl = Globals.mc.method_1542();
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw PingSpoof.a(concurrentModificationException);
                    }
                }
                try {
                    try {
                        if (n != 0) break block37;
                        if (bl) return;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw PingSpoof.a(concurrentModificationException);
                    }
                    bl = ((PingSpoof)object).method41.contains(((EventPacket)object3).getPacket().method_65080());
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw PingSpoof.a(concurrentModificationException);
                }
            }
            try {
                if (n != 0) break block38;
                if (!bl) {
                    return;
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw PingSpoof.a(concurrentModificationException);
            }
            try {
                object2 = (Rusherhack$220)((Object)((PingSpoof)object).field49.getValue());
                if (n != 0) return;
                bl = ((Enum)object2).equals((Object)Rusherhack$220.DELAY);
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw PingSpoof.a(concurrentModificationException);
            }
        }
        try {
            block39: {
                try {
                    try {
                        if (bl) break block39;
                        object2 = ((EventPacket)object3).getPacket();
                        if (n != 0) return;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw PingSpoof.a(concurrentModificationException);
                    }
                    if (!(object2 instanceof class_2827)) return;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw PingSpoof.a(concurrentModificationException);
                }
            }
            object2 = ((PingSpoof)object).field408.put(((EventPacket)object3).getPacket(), System.currentTimeMillis());
            ((EventCancellable)object3).setCancelled((3 >> 1) != 0);
            return;
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw PingSpoof.a(concurrentModificationException);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe(stage=Stage.POST)
    private void invoke94(EventRender2D var1_1) {

    }
    @Subscribe(stage=Stage.PRE)
    private void string110(EventUpdate object) {
        PingSpoof module_425F2B = object2;
        Object object2 = object;
        object = module_425F2B;
    }

    @Override
    public String getMetadata() {
        long l = a ^ 0x53C62BC530A6L;
        long unused0 = 0x20040110E446FAB0L ^ l;
        Object[] objectArray = new Object[5 >> 2];
        objectArray[3 ^ 3] = this.method23.getValue();
        return PingSpoof.e("\u00e6", "%sms", (Object)objectArray, (long)2341386610059557851L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void field169(class_2596<?> object) {
        long l = a ^ 0x2FE1AF506EFCL;
        Object class_25962 = object;
        object = Globals.mc.field_1724.field_3944.method_48296();
        try {
            if (!((IMixinConnection)object).getChannel().isOpen()) return;
            try {
                IMixinConnection.invokeGenericsFtw(class_25962, (class_2547)((Object)((class_2596)((Object)((class_2535)((Object)object)).method_10744()))));
                return;
            }
            catch (class_2987 class_29872) {
                return;
            }
            catch (RejectedExecutionException rejectedExecutionException) {
                long unused0 = 0x5A875115376BA724L ^ l;
                ((class_2535)((Object)object)).method_10747(class_2561.method_43471("multiplayer.disconnect.server_shutdown"));
                return;
            }
            catch (ClassCastException classCastException) {
                long unused1 = 0xF9969D993A39D62L ^ l;
                ((class_2535)((Object)object)).method_10747(class_2561.method_43471("multiplayer.disconnect.invalid_packet"));
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw PingSpoof.a(concurrentModificationException);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean field67(class_2596<?> class_25962) {
        int n;
        PingSpoof module_425F2B;
        int n2;
        block38: {
            class_746 class_7462;
            block37: {
                class_310 class_3102;
                block36: {
                    block35: {
                        long l = a ^ 0x640A15C995BCL;
                        n2 = RusherhackImpl33.field192();
                        module_425F2B = entry;
                        try {
                            try {
                                boolean bl;
                                try {
                                    try {
                                        bl = ((Rusherhack$231)((Object)module_425F2B.field290.getValue())).equals((Object)Rusherhack$231.IN);
                                        if (n2 != 0) return bl;
                                        if (!bl) return false;
                                    }
                                    catch (ConcurrentModificationException concurrentModificationException) {
                                        throw PingSpoof.a(concurrentModificationException);
                                    }
                                    bl = ((Rusherhack$220)((Object)module_425F2B.field49.getValue())).equals((Object)Rusherhack$220.DELAY);
                                    if (n2 != 0) return bl;
                                }
                                catch (ConcurrentModificationException concurrentModificationException) {
                                    throw PingSpoof.a(concurrentModificationException);
                                }
                                if (bl) break block35;
                                return false;
                            }
                            catch (ConcurrentModificationException concurrentModificationException) {
                                throw PingSpoof.a(concurrentModificationException);
                            }
                        }
                        catch (ConcurrentModificationException concurrentModificationException) {
                            throw PingSpoof.a(concurrentModificationException);
                        }
                    }
                    try {
                        try {
                            class_3102 = Globals.mc;
                            if (n2 == 0) {
                                if (class_3102.field_1687 == null) return false;
                            }
                            break block36;
                        }
                        catch (ConcurrentModificationException concurrentModificationException) {
                            throw PingSpoof.a(concurrentModificationException);
                        }
                        class_3102 = Globals.mc;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw PingSpoof.a(concurrentModificationException);
                    }
                }
                try {
                    try {
                        class_7462 = class_3102.field_1724;
                        if (n2 == 0) {
                            if (class_7462 == null) return false;
                        }
                        break block37;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw PingSpoof.a(concurrentModificationException);
                    }
                    class_7462 = Globals.mc.field_1724;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw PingSpoof.a(concurrentModificationException);
                }
            }
            try {
                try {
                    boolean bl;
                    try {
                        try {
                            try {
                                try {
                                    bl = class_7462.method_5805();
                                    if (n2 != 0) return bl;
                                    if (!bl) return false;
                                }
                                catch (ConcurrentModificationException concurrentModificationException) {
                                    throw PingSpoof.a(concurrentModificationException);
                                }
                                bl = Globals.mc.method_1542();
                                if (n2 != 0) return bl;
                            }
                            catch (ConcurrentModificationException concurrentModificationException) {
                                throw PingSpoof.a(concurrentModificationException);
                            }
                            if (bl) return false;
                        }
                        catch (ConcurrentModificationException concurrentModificationException) {
                            throw PingSpoof.a(concurrentModificationException);
                        }
                        bl = module_425F2B.method41.contains(class_25962.method_65080());
                        if (n2 != 0) return bl;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw PingSpoof.a(concurrentModificationException);
                    }
                    if (bl) break block38;
                    return false;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw PingSpoof.a(concurrentModificationException);
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw PingSpoof.a(concurrentModificationException);
            }
        }
        ArrayList<class_2596> arrayList = new ArrayList<class_2596>();
        Iterator<Map.Entry<class_2596<?>, Long>> iterator = module_425F2B.field515.entrySet().iterator();
        while (true) {
            block39: {
                if (!iterator.hasNext()) break;
                Map.Entry<class_2596<?>, Long> entry = iterator.next();
                try {
                    try {
                        long l = System.currentTimeMillis() - (Long)entry.getValue() - (long)((Integer)module_425F2B.method23.getValue()).intValue();
                        n = l == 0L ? 0 : (l < 0L ? -1 : 1);
                        if (n2 != 0) return n != 0;
                        if (n2 != 0) break block39;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw PingSpoof.a(concurrentModificationException);
                    }
                    if (n < 0) continue;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw PingSpoof.a(concurrentModificationException);
                }
                PingSpoof.field169((class_2596)entry.getKey());
                arrayList.add((class_2596)entry.getKey());
            }
            if (n2 != 0) break;
        }
        Map<class_2596<?>, Long> map = module_425F2B.field515;
        Objects.requireNonNull(map);
        arrayList.forEach(map::remove);
        n = 3 >> 1;
        module_425F2B.field515.put(class_25962, System.currentTimeMillis());
        return n != 0;
    }

    @Override
    public void onDisable() {
        block9: {
            block7: {
                long l = a ^ 0x747A3E0FD694L;
                int n = RusherhackImpl33.field192();
                try {
                    block8: {
                        try {
                            try {
                                if (n != 0) break block7;
                                if (Globals.mc.field_1687 != null) {
                                }
                                break block8;
                            }
                            catch (ConcurrentModificationException concurrentModificationException) {
                                throw PingSpoof.a(concurrentModificationException);
                            }
                            if (!Globals.mc.method_1542()) break block9;
                        }
                        catch (ConcurrentModificationException concurrentModificationException) {
                            throw PingSpoof.a(concurrentModificationException);
                        }
                    }
                    PingSpoof module_425F2B = this;
                    module_425F2B.field408.clear();
                    module_425F2B.field515.clear();
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw PingSpoof.a(concurrentModificationException);
                }
            }
            return;
        }
        this.field408.keySet().forEach(PingSpoof::field564);
        this.field408.clear();
    }

    public PingSpoof() {
        super("PingSpoof", "Spoof your ping", ModuleCategory.MISC);
        long l = a ^ 0x5D9972FED0CAL;
        long unused0 = 0x4E425C06D05172D0L ^ l;
        long unused1 = 0xF66AC09290F21ECL ^ l;
        PingSpoof module_425F2B = this;
        long unused2 = 0x947CA26F9CAE6B9L ^ l;
        this.field49 = new EnumSetting<Rusherhack$220>("Mode", Rusherhack$220.SPOOF);
        PingSpoof module_425F2B2 = this;
        long unused3 = 0x432031FE5FFDE889L ^ l;
        module_425F2B.field290 = new EnumSetting<Rusherhack$231>("V_~[kw}^w", Rusherhack$231.OUT).setVisibility(() -> {
            l = a ^ 0x643B811DBA31L;            return ((Rusherhack$220)((Object)((Object)this.field49.getValue()))).equals((Object)Rusherhack$220.DELAY);
        });
        PingSpoof module_425F2B3 = this;
        PingSpoof module_425F2B4 = this;
        long unused4 = 0x7E8F7692B8C8322DL ^ l;
        module_425F2B4.method23 = new NumberSetting<Integer>("Delay", (int)500, 5 >> 3, (int)1000);
        PingSpoof module_425F2B5 = this;
        module_425F2B4.field408 = Collections.synchronizedMap(new LinkedHashMap());
        PingSpoof module_425F2B6 = this;
        module_425F2B3.field515 = Collections.synchronizedMap(new LinkedHashMap());
        PingSpoof module_425F2B7 = this;
        module_425F2B3.method41 = new ArrayList();
        module_425F2B3.field176 = (5 >> 3) != 0;
        field367 = this;
        field367.method41.addAll((Collection)RusherhackImpl4.field87.keySet());
        this.method41.addAll((Collection)RusherhackImpl4.invoke85.keySet());
        Setting[] settingArray = new Setting[3];
        settingArray[2 & 5] = this.field49;
        settingArray[3 >> 1] = this.field290;
        settingArray[2] = this.method23;
        field367.registerSettings(settingArray);
    }

    public static void field564(class_2596<?> object) {
        EventLoop eventLoop;
        class_2596<?> class_25962;
        block8: {
            Channel channel;
            block9: {
                long l = a ^ 0x6305124D6ECAL;
                int n = method38.field535();
                class_25962 = object;
                try {
                    if (class_25962 == null) {
                        return;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw (Throwable)PingSpoof.e("\u00e6", (Object)concurrentModificationException, (long)9085372261702654690L, (long)l);
                }
                object = (IMixinConnection)((Object)PingSpoof.e("B", (Object)PingSpoof.e("\u00c6", (Object)PingSpoof.e("\u00c6", (Object)Globals.mc, (long)9084619381408578402L, (long)l), (long)9086066026253481378L, (long)l), (long)9086328977439232786L, (long)l));
                channel = object.getChannel();
                try {
                    try {
                        eventLoop = channel.eventLoop();
                        if (n == 0) break block8;
                        if (eventLoop.inEventLoop()) {
                        }
                        break block9;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw (Throwable)PingSpoof.e("\u00e6", (Object)concurrentModificationException, (long)9085372261702654690L, (long)l);
                    }
                    object.invokeDoSendPacket(class_25962, null, (boolean)((class_2596)((ChannelFutureListener)(4 ^ 5))));
                    return;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw (Throwable)PingSpoof.e("\u00e6", (Object)concurrentModificationException, (long)9085372261702654690L, (long)l);
                }
            }
            eventLoop = channel.eventLoop();
        }
        eventLoop.execute(() -> PingSpoof.lambda$sendPacket$1((IMixinConnection)object, class_25962));
    }

    private static /* synthetic */ void lambda$sendPacket$1(IMixinConnection object, class_2596 object2) {
        long l = a ^ 0x60679362CE62L;
        IMixinConnection iMixinConnection = object;
        object = object2;
        object2 = iMixinConnection;
        object2.invokeDoSendPacket((class_2596<?>)object, null, (boolean)((class_2596)((ChannelFutureListener)(3 >> 1))));
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static ConcurrentModificationException a(ConcurrentModificationException concurrentModificationException) {
        return concurrentModificationException;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x656A;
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
                throw new RuntimeException("org/rusherhack/client/impl/PingSpoof", exception);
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
            PingSpoof.c[n2] = PingSpoof.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = PingSpoof.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/PingSpoof" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4D2A;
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
                throw new RuntimeException("org/rusherhack/client/impl/PingSpoof", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            PingSpoof.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = PingSpoof.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/PingSpoof" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 63;
            case 1 -> 3;
            case 2 -> 29;
            case 3 -> 17;
            case 4 -> 25;
            case 5 -> 57;
            case 6 -> 42;
            case 7 -> 60;
            case 8 -> 40;
            case 9 -> 39;
            case 10 -> 49;
            case 11 -> 47;
            case 12 -> 59;
            case 13 -> 14;
            case 14 -> 48;
            case 15 -> 45;
            case 16 -> 10;
            case 17 -> 62;
            case 18 -> 37;
            case 19 -> 19;
            case 20 -> 12;
            case 21 -> 54;
            case 22 -> 38;
            case 23 -> 50;
            case 24 -> 26;
            case 25 -> 5;
            case 26 -> 51;
            case 27 -> 41;
            case 28 -> 34;
            case 29 -> 58;
            case 30 -> 7;
            case 31 -> 35;
            case 32 -> 1;
            case 33 -> 52;
            case 34 -> 27;
            case 35 -> 31;
            case 36 -> 0;
            case 37 -> 9;
            case 38 -> 23;
            case 39 -> 24;
            case 40 -> 55;
            case 41 -> 56;
            case 42 -> 18;
            case 43 -> 15;
            case 44 -> 11;
            case 45 -> 33;
            case 46 -> 22;
            case 47 -> 2;
            case 48 -> 44;
            case 49 -> 30;
            case 50 -> 43;
            case 51 -> 21;
            case 52 -> 16;
            case 53 -> 53;
            case 54 -> 20;
            case 55 -> 4;
            case 56 -> 46;
            case 57 -> 13;
            case 58 -> 6;
            case 59 -> 36;
            case 60 -> 8;
            case 61 -> 61;
            case 62 -> 32;
            default -> 28;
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
        PingSpoof.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "kxQu\u0001[upK:|Ku";
        objectArray[1] = "sV\u001b{\u0002\u0012m^\u00014J\u0012wT\u0019sC\t7t\u0002t_\u0012tR\u001f";
        objectArray[2] = Void.TYPE;
        PingSpoof.k[2] = "java/lang/Void";
        objectArray[3] = "?\n!=\u0013A#\u0010#a\tU3\u0013hp\r]5\u00162=\bY \u0014h\u03fb";
        objectArray[4] = "\u0015,d\u001dO\f\u000b$~R,\u0018\u000f";
        objectArray[5] = "1\th)\u0006%-\u0013ju\u001c1=\u0010!d\u00189;\u0015{)\u001d=.\u0017!\u037b";
        objectArray[6] = Integer.TYPE;
        PingSpoof.k[6] = "java/lang/Integer";
        objectArray[7] = "T5\u0007 V\u001bT5\u0010|Z\u0014N~\u0010bZ\u0001I\u000f@?\u000b";
        objectArray[8] = "V'u}\u0001\u000bV'b!\r\u0004Llb?\r\u0011K\u001d7`T";
        objectArray[9] = "\u0014bxC0>\njb\f]$\u0010`{Pl.\u0010wCMz\"\u0018jmCj\"\u0011mKZ}.\u000ewgMp";
        objectArray[10] = Boolean.TYPE;
        PingSpoof.k[10] = "java/lang/Boolean";
        objectArray[11] = "'\b1!w?;\u00123}m++\u0011xli#-\u0014\"!d:!T\u0011cj()\u0016%";
        objectArray[12] = "\\7\u001b^\u0003)@-\u0019\u0002\u0019=P.R\u0013\u001d5V+\b^\u0010,Zk\u001d\u0013\u00129@6\u0013\u0002\u0002rP)\u0015\u0015\u001f(\u001d\f1\u0019\t5]\u0006\u0013\u001e\u001f9P1\u0015\u001f\u001f";
        objectArray[13] = "{%\t\u000bG5f3\t\u0006J |$B\t\f\u0002z+I\u000bG-";
        objectArray[14] = "z\u0000\u0003O\u0019\u001ag\u0016\u0003B\u0014\u000f}\u0001HMR+e\nCU0\u0001|\u001f";
        objectArray[15] = "Wb9Q4\u0005Wb.\r8\nM).\u00138\u001fJXzKo";
        objectArray[16] = "I2=(\u0015&I2*t\u0019)Sy*j\u0019<T\b\u007f5L";
        objectArray[17] = "`ZA\u000b:\u007f`ZVW6pz\u0011VI6e}`\u0007\u0010n ";
        objectArray[18] = "r\u0015\u0001\u001dD\bo\u0003\u0001\u0010I\u001du\u0014J\u001f\u000f?s\u001bA\u001dD\u0010]\u000f[\u0006S\u0019W\u0013\\\u0007D\u0012~\b";
        objectArray[19] = "\u001ds\u0001%\u000e8\u0016|\u0010jr!\u0019|\u0016&L1";
        objectArray[20] = "\u0004\u0014o[a \u0004\u0014x\u0007m/\u001e_x\u0019m:\u0019.)@?|";
        objectArray[21] = "$\u001dbe\u000b@8\u0007`9\u0011T(\u0004+(\u0016G.Av.\rA\"\u0001be<[>\u0002V.\rA\"\u0001b";
        objectArray[22] = "}@\u0015henvO\u0004'\u0004`}D\u0000}";
        objectArray[23] = "fuS`\u0010imzB/m|\u007f`@l";
        objectArray[24] = Long.TYPE;
        PingSpoof.k[24] = "java/lang/Long";
        objectArray[25] = "\\!Y\u0006\rZ@;[Z\u0017NP8\u0010K\u0010]V}MM\u000b[Z=Y\u0006,JG'WF\u0018";
        objectArray[26] = "|\u0004y\u00194\u0001`\u001e{E.\u0015p\u001d0T*\u001dv\u0018j\u0019/\u0019c\u001a0\u0236";
        objectArray[27] = " {\u0015-Nk<a\u0017qT\u007f,b\\`Pw*g\u0006-]n&'\u0017uYp;z\\mYj8f\u0000h\u0012[9l\u001cwl\u007f,b\u0017w";
        objectArray[28] = "\fJc6>&\u0012Byy\\:\u0015_";
        objectArray[29] = "\r<0Mge\r<'\u0011kj\u0017w'\u000fk\u007f\u0010\u0006}R>9";
        objectArray[30] = "Q,>pYiM6<,C}]5w=Gu[0-pBqN2w\u0182";
        objectArray[31] = "?th<X\b#nj`B\u001c3m!qE\u000f5(jdO\u0013$({kZ\u0018~CywD\t\u0013gaqO\u0011<gm~O";
        objectArray[32] = "\tjE\u000b<i\u0002eTD^j\rl";
        objectArray[33] = ")\tM{,b7\u0001W4Ov3L~tve:";
        objectArray[34] = "L;\u0005\u0016'=R3\u001fYF*L?\u0010\u0003z";
        objectArray[35] = "0D@ca6.LZ,\u00067?WWv 1";
        objectArray[36] = "!M\u0016Y:F*B\u0007\u0016]D?I\u0007]f";
        objectArray[37] = "\u0005\u0013^A*\u0019\u0019\t\\\u001d0\r\t\n\u0017\f7\u001e\u000fOJ\n,\u0018\u0003\u000f^A\u0016\u0019\u0007\u0003\\\u001d\u000b\t\u001e\u0015P\u0001?";
        objectArray[38] = "\u0005\u0006Htkf\u0005\u0006_(gi\u001fM_6g|\u0018<\u000eo28";
        objectArray[39] = "xR0i8\u001adH25\"\u000etKy$&\u0006rN#i+\u001f~\u000e\"3#\u0003d\u000e\u001e3/\u0002BT>+9";
        objectArray[40] = "*oe\u0002p1!`tM\r)2g}\u0004";
        objectArray[41] = "y N>\u00079y Yb\u000b6ckY|\u000b#d\u001a\b%\\a";
        objectArray[42] = "\u0014\tifX;\b\u0013k:B/\u0018\u0010 +E<\u001eUm'G#\u001a\u0015jfO6\u0018\u001e~<C!\u0015\b \u000bE#\u0016\u001a`,o6\u0018\u001e~<C!\u0015";
        objectArray[43] = "vQ'?c-vQ0co\"l\u001a0}o7kkf#;t";
        objectArray[44] = "9_>!@3L\u007f5.Q|-q>%U&Y";
        objectArray[45] = "\u0010\u001bb\u0005\tb\f\u0001`Y\u0013v\u001c\u0002+H\u0017~\u001a\u0007q\u0005\u001ag\u0016GcN\u001ac\n\u001b`\u0005\u0016x\u001b\u001ciNUZ\u0010\rpG\u001eT\u001e\u001d`L\u0014e\u0006";
        objectArray[46] = "jA#-!\u0012v[!q;\u0006fXj`?\u000e`]0-:\nu_j\u0431";
        objectArray[47] = "r\u0004[\\ ml\fA\u0013Fyk\r`\\~";
        objectArray[48] = "g\u0007\u0015 9\u000ey\u000f\u000foT\u0014a\n\u0006\"c\u0012b\b\u0010";
        objectArray[49] = "zgSs\u0016AdoI<^A~eQ{WZ>DJ}TQqhvgHD|o@`";
        objectArray[50] = "\u001d9d` \\\u0001#f<:H\u0011 -->@\u0017%w`3Y\u001bee+3]\u00079f`?F\u0016>o+|d\u001d/v\"7";
        objectArray[51] = "+W\u001ec\u001eT\u0002n\u0002y\u001c\b\u0018z\u0012zW\u0019\u001fi\u0014?\n\u001f\u0004o\u0018\u007f\u001eT#~\u0005e\u0010\u0014\u0017 ";
        objectArray[52] = "}\\hf8\u0016cTr)U\f{Q{db\nxS";
        objectArray[53] = "e\u000561r?-\u0012pa\fk8\u0002@meb3\u0013o\r=ehNrso|3\u0003\u000b";
        objectArray[54] = "\u0013t'\u001alz\u0012ej\u0012T\u03e1)!5\u000e=}\u0016 $C5";
        objectArray[55] = "ky\u0014\u000f\u0012u.+\u0019\u0013.5z\u007f\u0003\u0019i%\u0013'\u0007\u000e\u0015vj$@\u0004LKky\u0014\u000f\u0012u.+\u0019\u0013.";
        objectArray[56] = ",xZFuup(WU\u0012\u0017\u0015\u000fzk\u0012-}/^B+q-\"M";
        objectArray[57] = "\t\fAz\u0001|\u0011\u0019\u0000ph9s\u0012\u0011o\u0016kC\u0018\u001dm\u0018\u0015\b\u0002\na\u0016%\u0002\u000e\boh";
        objectArray[58] = "!ekh\\\u0006z6\u007f5;\n,wN`_\u0018,\u000b~h\\\n8a.iZ\\A";
        objectArray[59] = "8\u0007\u0000\u000f\u001d$dW\r\u001czQ\u0014s.=z|iP\u0004\u000bC 9]\u0017";
        objectArray[60] = "b_JInd7IQ\u0019\u001fv?MHVDv%1\fD%wi\r\t\u001fy\u001b";
        objectArray[61] = "l\u0002}6M\\y\u0005%6}#SgR\u000f\u0003Xv\u0005)5\u0016_.\u0005";
        objectArray[62] = "qg\"S,}?f*\\\u0016\u0446\u000e&8\u0003,7w2;T.";
        objectArray[63] = "\u0012QYL\u0018\u001a\\PQC\"\u010dm\u0010C\u001c\u0018P\u0014\u0004@K\u001a";
        objectArray[64] = "7!z,R\u0006(!'~.\u001b80\u001c~E\u001780D}^H0(6wB\u0019%L";
        objectArray[65] = "YE[4PV\fS@d!B\u0006FJ !\u0010\u001aDQ \u001fU\bUDZ";
        objectArray[66] = "]v4}\u001a3\u0001&9n}gE;:z\u0006\nR'4q\u0004`\u0002&2'}5\u0003/\"a\u00124\r(h\u001e";
        objectArray[67] = "/\u0005aJ.tg\u0012'\u001aP.y\u0000;\u0015=\u0003x%1\u0010<\u0017v\u0015?\u001b,Ou\u000e`\u00134=\u007f\u00121\u0006P$oB<\u001a- m\u0011!vopv\u000f#\u0019n~qE\\O( m\u0004b\n:1x~";
        objectArray[68] = "%\u0002`FH!r\u0002k[1>x\u001f4Tfi'Bo8\f+`\u0019(\b\u000f(xI";
        objectArray[69] = "be^d,+>aTqFkb~iy=qecSy:a\u000fs\u0006i%tulWy+\u0010be^d,+>aTqF";
        objectArray[70] = "\u0014V\u0003k\u0007c\u0015GNc?5.\u0007\u0001k\u0001%HZAkZ\\\u0010F\u0017<F:M\u0006\u0017g?";
        objectArray[71] = "&_@1im'N\r9Q\u0259\u001cIT717{QLf7";
        objectArray[72] = "}\n\u0012\u001c1r|\u001b_\u0014\t\u01eeG\u000f\u001fIl)5\u0005\u0003\u0018yM~\u001d\u0000\u0007ss;\u000f\u0011\u0012\t";
        objectArray[73] = "\u001aX19\u001f\u0007\u0016B9yq\u0012\u0014R\nm\u0015{A\u0006yxA\u0016\u0001\u00033v\u0014{G\u0001*x\u000e\u0014F\u000f-2q";
        objectArray[74] = "\u000b\u0003yPJ]\fA2O'X\u0002\u0001\u0003XAH\u0002\u0019,\\K#PB!@XLQL&\n'\u001a\u0017\u0012:K\u0019_\u0005\u0003/1";
        objectArray[75] = "\rV014z\u0019Ug3F`\u001fZZf:\u0003LH;gv?I\u0013g\u000b";
        objectArray[76] = "VU]p\u0018+WD\u0010x \u01a4l\u0005\u001fpQk\u0003\u0004\u0011w\u001b";
        objectArray[77] = "zDuZ\rXv^}\u001acJ\u007fXJ\u0003\bD\u0018\u001b?\u0011YX\u007f\\hP\u0003$!Zh\u0018\u0019\u001adHy\rc";
        objectArray[78] = "\u0004\u0006q`gn\u0005\u0017<h_\u022b>\u0004k`#;\u0005Xoj6";
        objectArray[79] = "oyewJFh}#o8Zo>>qTh;za*\u0004?{,d)XTr':s8";
        objectArray[80] = "Sx7}\u0011'[x6{i.Qx;B\u0000.KsT|V-Iw*`\u0010)W\u001e";
        objectArray[81] = "@\u0011$ \"c\n\u0002\"e[\u007f\u0017\"=6=b5\b$#[!N\u00062$4 @\u0001x[";
        objectArray[82] = "~\u0016%'iPr@r\"\u0017\u0015\u007f\u001at|m\th\u001dmq{+g\u0004\u001f'y\u0016`\r`ro\r0|$ro\u0000\u007f\u0003qdtP\u000e";
        objectArray[83] = "\\M\\\u0010yUPWTP\u0017BYMRIvOE+@ApFGA\u0010@v\u0010>\u0014\u0011IfVQ\u0015\u001fN,)";
        objectArray[84] = "?jN\u0019w\u0010>m\u0011\u000b\u001b\u0005%hF\u0001`h2tH\nb\u0002buN\\\u001bWc|^\u001atVm{\u0014e";
        objectArray[85] = "\\\u001edr-\\\t\b\u007f\"\\@\n\u0001Gq #Y\u0013&pl\u001f\\Hz\u001c";
        objectArray[86] = "\u001fa2\u0017C\u0015\u001ep\u007f\u001f{\u048b%5!\u0006\u0015[Z`7\u001dE";
        objectArray[87] = "!\u007f/Pz} nbXB\u044b\u001br4Kr,g~.C2";
        objectArray[88] = "cRwm9\u000bdV1uK\u0017c\u0015,k'%7Qs0tru\r'|&\u00116\u0017,<KKv\u0006>vu\u000ed\u0017+\f";
        objectArray[89] = "5\u0019CsD\u0016?\u0015A}:H)\bVdF&5\u0019CsD\u0016?\u0015A}:[.\u0002S4S\u0016tI\u000e\rAM>\fM=KA<\u00023";
        objectArray[90] = "\u0004e@,\u00150Py@`r3\fk\u007f5\u0016!\f\u0017O=\u00153\u0018}\u001f<\u0013ea";
        objectArray[91] = "_}<5\"{Z\"7g\u001alU9qj`{~'jMgr\\@bj}yA*2k{/8.mluoR~lj#\u0016";
        objectArray[92] = "S\u0011\u00189?S\u0004\u0011\u0013$FL\u000e\fL+\u0011\u001bP[\u0014G/Z\u0013^N:<F\u0003\n";
        objectArray[93] = "Jc)\u0007\u0011\b\u0018zrJh\u001b\u0005orK,\u0011\u001cz\u0014\u0006\u0016\u0011\u0000{iL\u0005\u0017E\u0002";
        objectArray[94] = "CT6Z!!PH&\u000eG9GP*\u0002+\u000b\u0017\u001crXGc\u0015E;\u001a(b\u001bBqe";
        objectArray[95] = "\u0011\u000f}RQBE\f0Q#\u01ff*IxV\u0018\u0012SJ?\\A/";
        objectArray[96] = "UvGxU\u0000]vG\u007f%\u0005_iXDK\u0002Uv].\u001b\u0003S $";
        objectArray[97] = "\u001b=p\u0001\\[\u0011!!\u00148L\u001c1,\u0003T~OptT\u0000)\u0012/|^G\u0015\u000e?&_8";
        objectArray[98] = "\u0004bEGNcA0H[r<\u001a|qU\u0016 \u0011\u0000\u0013E\bfAy\u0010\u0002\u0002?|";
        objectArray[99] = "u \u00161\u0014\u0010!<\u0016}s\u0013}.4,\u0002|~3\u0010.\n\u0016.2\u0016xs";
        objectArray[100] = "dT9O\b#,Ds\u0017vexJh\b\nro~d\u000f\n~sJrs\u0004n(Jl\u0010\u0018m\u007fX\tJ\u000epg_7\u000f\u001car%";
        objectArray[101] = "\r\u001f(\u0015swZ\u001f#\b\nc\\\u0013x\ffQ\bR$Q\n9\u000e\u0006i\u0014e8\u0000\u0001#k";
        objectArray[102] = "F\u0018|o\u001dJN\u0018|hmIH\fY>\u001dU!H :\u001cVNI.=V)";
        objectArray[103] = "Pr=0DZU)a\\\u0015\u001a\u0003kn \u0013\u001cnvh?H\u0016\r~h?Of";
        objectArray[104] = "\u001eb\\\u00029V\u001fs\u0011\n\u0001\u008c$`F\u0002}\u0003\u001f<B\bh";
        objectArray[105] = "}Q`Q\r\u007f/H;\u001ct`7w%\f\u0012\u0001s\u000f4\u0010\u000bnr\u00013Zt";
        objectArray[106] = "7>+(\u0014\u001a2ewDJAs\u0010x/D&0ej~XAw2+$$\u001fq2c>\u001aZc#vD";
        objectArray[107] = "]\u001b7v ?\b\r,&Q8\u001b\tOv0'\t\f%&1!_u!y6/\u001f\u001fqx0yf\u001b.\u007f>9\fK/yh@";
        objectArray[108] = "lMRQ;Nm\\\u001fY\u0003\u0391V\u0019A@m\u0000)LW[=";
        objectArray[109] = "\u001e\u000e\u0007<T6J\rJ?&\u0496%H\u00028\u001df\\KE2D[";
        objectArray[110] = "t-\u0002~4T#{Q2\tEfk\u0011#oRGp\u000e#LO\u007fu\n5\tN$v\u0014'wRbr\nN";
        objectArray[111] = "ib\u000ej\u001agex\u0006*trgh|4\u0015|d}\u0016d\u0014z2\u0004Ce\u001djtkBk\u001a \u000b";
        objectArray[112] = "\u0011qG3\u0001\u000b\u0002mWgg\u0018\u0019d_`0MI5\u0007\f\r\u0011@p\u0002s\n\u0006Eq";
        objectArray[113] = "*\f]+\t\u001f`\u001f[np\u000fk\u001fQ-\f\u000f\u001b\u001eC-L\u000ee\u000fB9\bb\"\nU\"\n\\g\u0018D7p";
        objectArray[114] = "\u0013/v\u0002^i\u0012()\u00102V-\f\u0017\u001dMp\f<o\u001cJ/\u001e";
        objectArray[115] = "sD\u0007xh\u0016rUJpP\u04d3IA\n-5M;K\u0016| )pS\u0015c*\u00175A\u0004vP";
        objectArray[116] = ".kP).,)|U(\u00176)p\b7{\u0004x<Ra)S)7S1e*.3\u0015)\u0017";
        objectArray[117] = "k\u000fpJ}^wVqX\u000f\u0015\u0017\u0017dXqG'\u001dhZ\u007f9l\u0007\u007fVq\tf\u000b}X\u000f";
        objectArray[118] = "\f\u0001O\u00030hI\u0006HZ\toXyM\u00169tJ\b\u001a\u00162i";
        objectArray[119] = "\"\u000e2??z*\u000e39Gi.\f,3\u0000yG\bn98~9\u0014(=&\u0017\"\u000e2??z*\u000e39G";
        objectArray[120] = "y\u0007tA9)x\u0000+SU\u0010\\xvB4-v\u0000wEk?";
        objectArray[121] = "\u0019\u0005G\u001c8bQ\u0012\u0001LF8O\u0000\u001dC+\u0016D\u0018\u0017Z'2R0\u0006_F3YB\u001fD49E\u0013\n ?7\u0013A\u001aK6<M\u001bz\u0019>6[\u0004D\\,'N~";
        Object[] objectArray2 = objectArray;
        objectArray[122] = "\u0013th\u0003}fPncC\u0010`\u0005lc\u0014|RT+?L)\u0005\u0013{s\rn5\u0019wq\u0003\u0010y\u0015k~Ibc\u0005`~s";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = PingSpoof.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                PingSpoof.j[n] = clazz = Class.forName(k[n]);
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
        Field field = PingSpoof.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = PingSpoof.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = PingSpoof.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = PingSpoof.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PingSpoof.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PingSpoof.o(clazz3, string2, clazz2)) != null) {
                    PingSpoof.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PingSpoof.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PingSpoof.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PingSpoof.D(1576096487715097L, 0L);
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
        Method method = PingSpoof.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = PingSpoof.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = PingSpoof.C(l, l2);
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
                clazz3 = PingSpoof.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PingSpoof.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PingSpoof.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        PingSpoof.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PingSpoof.D(1576096487715097L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PingSpoof.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PingSpoof.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PingSpoof.D(1576096487715097L, 0L);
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
            if (c == '\u00c6' || c == 'C' || c == '\u00a5' || c == 'J') {
                field = PingSpoof.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c6' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'C' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = PingSpoof.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'B' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = PingSpoof.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/PingSpoof" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(PingSpoof.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PingSpoof.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(PingSpoof.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

