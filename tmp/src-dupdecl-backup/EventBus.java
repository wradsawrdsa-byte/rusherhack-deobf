/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.event;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.security.Key;
import java.util.Comparator;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.IEventBus;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.MethodSubscriber;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventBus
implements IEventBus {
    private final IdentityHashMap<Class<? extends Event>, SubscriberBase[]> method12;
    private static boolean field468;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    @Override
    public void post(Event event, Runnable runnable) {
        int n;
        SubscriberBase[] subscriberBaseArray;
        boolean bl;
        block8: {
            block9: {
                long l = a ^ 0x152C96413EF6L;
                bl = EventBus.method43();
                SubscriberBase[] subscriberBaseArray2 = this;
                subscriberBaseArray = this = subscriberBaseArray2.method12.get(event.getClass());
                try {
                    if (bl) break block8;
                    if (subscriberBaseArray != null) break block9;
                }
                catch (class_151 class_1512) {
                    throw EventBus.a(class_1512);
                }
                return;
            }
            subscriberBaseArray = this;
        }
        int n2 = subscriberBaseArray.length;
        int n3 = n = 5 >> 3;
        while (n3 < n2) {
            block10: {
                SubscriberBase subscriberBase = this[n];
                try {
                    try {
                        n3 = subscriberBase.shouldInvoke(event) ? 1 : 0;
                        if (bl) continue;
                        if (n3 != 0) {
                        }
                        break block10;
                    }
                    catch (class_151 class_1513) {
                        throw EventBus.a(class_1513);
                    }
                    subscriberBase.invoke(event);
                    runnable.run();
                }
                catch (class_151 class_1514) {
                    throw EventBus.a(class_1514);
                }
            }
            n3 = ++n;
        }
    }

    public EventBus() {
        EventBus eventBus = this;
        eventBus.method12 = new IdentityHashMap();
    }

    @Override
    public void post(Event event) {
        int n;
        SubscriberBase[] subscriberBaseArray;
        boolean bl;
        block8: {
            block9: {
                long l = a ^ 0x711A1C433087L;
                bl = EventBus.method43();
                SubscriberBase[] subscriberBaseArray2 = this;
                subscriberBaseArray = this = subscriberBaseArray2.method12.get(event.getClass());
                try {
                    if (bl) break block8;
                    if (subscriberBaseArray != null) break block9;
                }
                catch (class_151 class_1512) {
                    throw EventBus.a(class_1512);
                }
                return;
            }
            subscriberBaseArray = this;
        }
        int n2 = subscriberBaseArray.length;
        int n3 = n = 3 ^ 3;
        while (n3 < n2) {
            block10: {
                SubscriberBase subscriberBase = this[n];
                try {
                    try {
                        n3 = subscriberBase.shouldInvoke(event) ? 1 : 0;
                        if (bl) continue;
                        if (n3 != 0) {
                        }
                        break block10;
                    }
                    catch (class_151 class_1513) {
                        throw EventBus.a(class_1513);
                    }
                    subscriberBase.invoke(event);
                }
                catch (class_151 class_1514) {
                    throw EventBus.a(class_1514);
                }
            }
            n3 = ++n;
        }
    }

    @Override
    public void post(Event event, Runnable runnable, Stage object) {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0x39B5045F19FDL;
                    boolean bl2 = EventBus.method43();
                    EventBus eventBus = object2;
                    Object object2 = object;
                    object = eventBus;
                    Event event2 = event;
                    event2.setStage((Stage)((Object)object2));
                    ((EventBus)object).post(event2, (Runnable)((Object)((Event)((Object)runnable))));
                    boolean bl3 = bl2;
                    try {
                        try {
                            if (Setting.string87()) break block4;
                            if (!bl3) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw EventBus.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw EventBus.a(class_1513);
                    }
                }
                bl = true;
            }
            EventBus.field433(bl);
        }
    }

    @Override
    public void post(Event event, Stage object) {
        long l = a ^ 0x3BAF889E4CAL;
        EventBus eventBus = object2;
        Object object2 = object;
        object = eventBus;
        Event event2 = event;
        event2.setStage((Stage)((Object)object2));
        ((EventBus)object).post(event2);
    }

    @Override
    public void unsubscribe(Object object) {
        Iterator<Class<? extends Event>> iterator;
        long l = a ^ 0x18D2551F1777L;
        EventBus eventBus = clazz;
        Iterator<Class<? extends Event>> iterator2 = iterator = eventBus.method12.keySet().iterator();
        while (true) {
            if (!iterator2.hasNext()) break;
            Class<? extends Event> clazz = iterator.next();
            SubscriberBase[] subscriberBaseArray = (SubscriberBase[])EventBus.b("\u00ff", (Object)eventBus.method12.get(clazz), (long)-7363883239773866644L, (long)l).filter(object2 -> {
                boolean bl;
                block5: {
                    block6: {
                        long l = a ^ 0x72A3C31514AL;
                        boolean bl2 = EventBus.method43();
                        Object object3 = object;
                        object = object2;
                        object2 = object3;
                        try {
                            try {
                                bl = Objects.equals(((SubscriberBase)object).getClassObject(), object2);
                                if (bl2) break block5;
                                if (!bl) {
                                }
                                break block6;
                            }
                            catch (class_151 class_1512) {
                                throw EventBus.a(class_1512);
                            }
                            return (3 & 5) != 0;
                        }
                        catch (class_151 class_1513) {
                            throw EventBus.a(class_1513);
                        }
                    }
                    bl = false;
                }
                return bl;
            }).toArray(SubscriberBase[]::new);
            iterator2 = iterator;
            eventBus.method12.put(clazz, subscriberBaseArray);
        }
    }

    private static /* synthetic */ int lambda$subscribe$0(SubscriberBase subscriberBase, SubscriberBase subscriberBase2) {
        long l = a ^ 0x6D9F0AB2AECL;
        SubscriberBase subscriberBase3 = subscriberBase;
        subscriberBase = subscriberBase2;
        subscriberBase2 = subscriberBase3;
        return Integer.compare(subscriberBase.getPriority(), subscriberBase2.getPriority());
    }

    public void clear() {
        long l = a ^ 0x1C8CF3BE8DE9L;
        this.method12.clear();
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public void subscribe(Object var1_3) {

    }
    public static void field433(boolean bl) {
        field468 = bl;
    }

    public static boolean method43() {
        return field468;
    }

    public static boolean field98() {
        boolean bl = EventBus.method43();
        try {
            if (!bl) {
                return true;
            }
        }
        catch (class_151 class_1512) {
            throw EventBus.a(class_1512);
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(7063725188593601867L, -3771865505763892089L, MethodHandles.lookup().lookupClass()).a(235138029797327L);
        long l = a ^ 0x5020E650126EL;
        e = new Object[77];
        f = new String[77];
        EventBus.a();
        d = new HashMap(13);
        EventBus.field433(false);
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[2];
        int n = 0;
        String string = "eHx\u0017a\u00d6\u0095a\u00adH{\u00a1\u00ee\u00der\u009d\u00a6\tt\u00a7\u00dbk|\u009a\u00f3\u0090\u0082\u00a8\u008eB{&GX\u00af$\u0010\u000f\u00c4q-\u008c\u00c4]E\u00f2\u0013\u00e3\u00a6R\u00bfp77\u00f3\u00f8 ,dQW*TG\u0089#H*$\u0094\u009c=R#\u00ee\u001dX\u0090\u00e8f\u0090\u008b\u00ed\\\u0013>\u009f_H";
        int n2 = "eHx\u0017a\u00d6\u0095a\u00adH{\u00a1\u00ee\u00der\u009d\u00a6\tt\u00a7\u00dbk|\u009a\u00f3\u0090\u0082\u00a8\u008eB{&GX\u00af$\u0010\u000f\u00c4q-\u008c\u00c4]E\u00f2\u0013\u00e3\u00a6R\u00bfp77\u00f3\u00f8 ,dQW*TG\u0089#H*$\u0094\u009c=R#\u00ee\u001dX\u0090\u00e8f\u0090\u008b\u00ed\\\u0013>\u009f_H".length();
        int n3 = 56;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = EventBus.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                b = stringArray;
                c = new String[2];
                break;
            }
            n3 = string.charAt(n4);
        }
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6C85;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().getId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/core/event/EventBus", exception);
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
            EventBus.c[n2] = EventBus.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = EventBus.a(n, l);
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
            throw new RuntimeException("org/rusherhack/core/event/EventBus" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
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
            case 0 -> 27;
            case 1 -> 12;
            case 2 -> 23;
            case 3 -> 20;
            case 4 -> 5;
            case 5 -> 59;
            case 6 -> 0;
            case 7 -> 17;
            case 8 -> 24;
            case 9 -> 28;
            case 10 -> 25;
            case 11 -> 47;
            case 12 -> 45;
            case 13 -> 49;
            case 14 -> 48;
            case 15 -> 19;
            case 16 -> 40;
            case 17 -> 46;
            case 18 -> 10;
            case 19 -> 26;
            case 20 -> 21;
            case 21 -> 42;
            case 22 -> 4;
            case 23 -> 62;
            case 24 -> 8;
            case 25 -> 13;
            case 26 -> 14;
            case 27 -> 38;
            case 28 -> 39;
            case 29 -> 32;
            case 30 -> 2;
            case 31 -> 60;
            case 32 -> 16;
            case 33 -> 18;
            case 34 -> 35;
            case 35 -> 3;
            case 36 -> 50;
            case 37 -> 1;
            case 38 -> 34;
            case 39 -> 43;
            case 40 -> 57;
            case 41 -> 44;
            case 42 -> 36;
            case 43 -> 11;
            case 44 -> 33;
            case 45 -> 37;
            case 46 -> 30;
            case 47 -> 7;
            case 48 -> 58;
            case 49 -> 56;
            case 50 -> 41;
            case 51 -> 51;
            case 52 -> 61;
            case 53 -> 63;
            case 54 -> 9;
            case 55 -> 29;
            case 56 -> 31;
            case 57 -> 6;
            case 58 -> 53;
            case 59 -> 52;
            case 60 -> 15;
            case 61 -> 54;
            case 62 -> 55;
            default -> 22;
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
        EventBus.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "&eZY|\u0004:\u007fX\u0005f\u0010*|\u0013\u0014a\u0003,9X\u0001k\u001f=9x\u0001k\u001f=UH\u0004";
        objectArray[1] = Boolean.TYPE;
        EventBus.f[1] = "java/lang/Boolean";
        objectArray[2] = Void.TYPE;
        EventBus.f[2] = "java/lang/Void";
        objectArray[3] = "fwymIex\u007fc\".tix{e\u0013iDw|d*q|";
        objectArray[4] = "\u001fD\u000b\u007f0\u001e\u0014K\u001a0Q\u0010\u001f@\u001ej";
        objectArray[5] = "NF6\u0010a[PN,_\u0006ZAU!\u0005 \\";
        objectArray[6] = "\nmfe$\r\u0014e|*y\f\u0012iqi$+\u0014~ueg";
        objectArray[7] = "s\u000bX|K]m\u0003B3\u0003]w\tZt\nF7#@i#]w\tZt\nF";
        objectArray[8] = "\u007f\u0003\u00147|E\n#\u001f8m\nk-\u00143iP\u001f";
        objectArray[9] = "u&du#\u001ek.~:^\u000ek";
        objectArray[10] = "Kw{0|\\U\u007fa\u007f\u0013[Swt\"";
        objectArray[11] = "1T\u00030\u0017wDt\b?\u00068%z\u00034\u0002bQ";
        objectArray[12] = "\u001c\u0013()t]\u0002\u001b2f<]\u0018\u0011*!5FX\",->A\u0015\u0013*-";
        objectArray[13] = "$W(Y i8M*\u0005:}(Na\u0014=n.\u000b*\u00017r?\u000b<\u00020o(W&\u001572\u0018P-\u00041n\"G*\u0005\u0010}8@";
        objectArray[14] = "B3$\r;b^)&Q!vN*m@&eHo&U,yYo7Z9r\u0003\u00045F'c";
        objectArray[15] = "SX\u000bh\u0004<XW\u001a'~8KV\nhH<\\";
        objectArray[16] = "\u0013\"b\"x\\\u0018-sm\u001f^\r&s&$";
        objectArray[17] = Integer.TYPE;
        EventBus.f[17] = "java/lang/Integer";
        objectArray[18] = "\u000fv2\\R\u0014\u0004y#\u0013.\r\u000by%_\u0010\u001d";
        objectArray[19] = "}\u007fNB%JaeL\u001e?^qf\u0007\u000f8Mw#L\u001a2Qf#Z\u00186Xw#z\u00186Xw";
        objectArray[20] = "fuuVZ+zow\n@?jl<\u001bG,l)a\u001d\\*`iuV{;}s{\u0016O";
        objectArray[21] = "U(i\u0010QlK s_0{U,|\u0005\f";
        objectArray[22] = "&7YX@u-8H\u0017-u-%\\";
        objectArray[23] = "7I\u001aYk\u0010Bi\u0011Vz_#g\u001a]~\u0005W";
        objectArray[24] = "P\u0004t6M/%$\u007f9\\`D*t2X:0";
        objectArray[25] = "O\u00051\u001dW:D\n R\u000b3C\b\"\u001f\rxh\u000b#\u0015\u001f?@\u0016";
        objectArray[26] = "lUhqO\f\u0019uc~^Cx{huZ\u0019\f";
        objectArray[27] = "V\"h*I`H*re$zQ3\u007f9\u0006aS1";
        objectArray[28] = "\u000fuTN1D\u0004zE\u0001mM\u0003xGLk\u0006(qVGpL";
        objectArray[29] = "\u0018u1j\bw\u0013z %Gu\u001c{3jRr\u001dziJHu\u001d`&\u007fOt\u001c";
        objectArray[30] = "Eg 2R\u0015@(\u0006!\u0015\u0012[U\"!\u0019\u001dB";
        objectArray[31] = "}Gj\u0012&!vH{][9eOr\u0014";
        objectArray[32] = "mhc*L^\u0018Hh%]\u0011uHh8I\u0004";
        objectArray[33] = "D\u001dHz!@1=Cu0\u000fm4Dw2Bk\u007fo~#Ip5\u0019";
        objectArray[34] = "uT\u0016\u0019[D~[\u0007V&QlA\u0005\u0015";
        objectArray[35] = "f4TJR2o8H1\u013a@5bWI\u0015'0h\u0018T";
        objectArray[36] = "\")H2{F>4\tr\u0010Y7\u0018JuqW*8[j}v66T\u000e~@5mZpb]t-1~/\\3m\npvVL";
        objectArray[37] = "d1\u0001\u000bVQa;N\u0016/N#+~HDW0'\u0006\u0001^O$WE\u0018NX./\f\u0002VL^l\u0015\u0012AF&%\u000f\nU6";
        objectArray[38] = "\u0003\n!(3l\n\u0006=Suy\u0011F]bp~ZA67k~T:d=7gTSa1nqj";
        objectArray[39] = "z\u001c\u00046{\f'[\fjJPa8\u0000b6Pqc\u0016{sM&\u0002\rt#I\u001a\u0013Co5\r!\u001d\u001aeJ";
        objectArray[40] = "$=[\u0013;.-1Gh\u0433\\=2C\u00179g3kIh";
        objectArray[41] = "VV\u0001|JQ_Z\u001d\u0007\u001d#V\u0002\u00008E\u0013F\u0000AktJ[\u001bB6DZYZ\u0011\u0007";
        objectArray[42] = "}fU\u0010e|xl\u001a\r\u001cp#mC\u0012\u001c\"):SVu'%cEh";
        objectArray[43] = "\u000e}sVX8\fntF>bXqv?\u0005oTozGLuL{\n";
        objectArray[44] = "/=ds*C!=&cI\u000216ps-\u001cK2*6\"\u0014,iit*zr9,vw\u0013w5u`I";
        objectArray[45] = "\u001f\u001di<}\u0015\u0011R.$\u001f\u000f\u0006*s8x\u0012\u0014\u001ft9y6\u0007\u000en3y\u0012}\rm'#\u0005\u0003\u0011pfcn\r\\q!#U\u0003\u0005{^";
        objectArray[46] = "{ewH/Ggx6\bDVxaB\u0019/]|gc\u0018\u0001Ti}i\u0018?9s-5\u001a A\u007fv>ED";
        objectArray[47] = "`&ga~\u0013e,(|\u0007\u001771Ct{td&\"wiN0pvb\u0007";
        objectArray[48] = "k\u0002LO(\u0006w\u001f\r\u000fC\u0017h\u0006s\u001a&\u0015\u0005\u001f\tJ(\u0016bDJ\b x";
        objectArray[49] = "\u001a\u0019QnHN\u001f\u0013\u001es1FM\u0003.-ZHN\u000fVd@PZ\u007f\u0015}PGP\u0007\\gHS ";
        objectArray[50] = "]\u0018bTs0A\u0005#\u0014\u0018!^\u001c@\u0015`#I\u000b\u007f\u0001c53\u000ec\u0011$%M\u0012~PdN";
        objectArray[51] = "Q\b#V(4T\u0002lKQ8\f\b G05\u0010-1_Qh\u0000\u000f2^)!\u001a\u0017&.!l\u000f\u0011`\u0015/5\u0005n";
        objectArray[52] = "d}\u0010FT\ts3U\n>\u0193\t2VPAK2<\u000fZ>Ngx\u0010\nWKk!\u00064";
        objectArray[53] = "@K]v}eBXZf\u001b9\u0012Lbrk%{G\u001b{de@IBq\u001b";
        objectArray[54] = ".\t ?{`z_t*\u0015;l\u0002`8i=jo!-l3vS#>k#\u0010";
        objectArray[55] = "6|y)LC';(q'G\"{+t\\*`m#~WR)w;j'\u00110g,`_X*\u007f8\u0010W\u0015?y~+YL5\u0006";
        objectArray[56] = "v.8Tac47jK\u000bt+-(Fq\u001az$0Nq\"1t*I\u000b&-%+Ard4w4+";
        objectArray[57] = ":C1T'^3O-/aK(\u000fM\u001edLc\b&K\u007fLms&T\"HjI?F RSJ#\u0015`\u0012:O/Lv,";
        objectArray[58] = "@g?NL:@'2E(/M9,BR)*6$\u0012TxK-+BPD@,mW\u0014%[#=S(.Ze(\u0017I5U5,+";
        objectArray[59] = "5B[OoS`Y[A\u0014CiC`\u0003}Wi?W\u001ay\u0001jR\u0002\u0003s\u0004\u0004\u0006UEm\u0006m\u0003Y\u001c{8";
        objectArray[60] = "\u001f\u001e&S$w^\n6\u000f\u001dgG\u0002=+s\fAF6QdsO\br\\\u001dfPC0P|}_\u00134l|0ZG5\u0013r~\u001eJL";
        objectArray[61] = "tn;^\u0001Shsz\u001ejDaM?\b\u0001Ism9b\u0004Uc*)\u001c\u0018H\"jB\f\u0012T&}<\u0010\u000f\u0015f\u0016";
        objectArray[62] = "\r]r|\u0006m\u001a\u001370l\u03c8`\u00124j\u0013/[\u001cm`l";
        objectArray[63] = "g\u0005`'e2&\u0011p{\\2?\u001bv\u0018=u\"\\sg3;fQ\ny 4d\bc'!(=a3vf0f\b6z?&X";
        objectArray[64] = "8\u00035\u001dt46Lr\u0005\u0016 7\u0001\u0000\u0019p(&\u00145\u001eq)Z\u00131\u0006*$$\u000f,GjO9\u001e5Our8M$N\u0016";
        objectArray[65] = "h]c%\u0014.=^`6q*9^c-\u001d\u0010?Gy*\u001cQhD~y\n:=_~wq!f]auJ/?W\u001e";
        objectArray[66] = "\u0017YD[e3BZGH\u0000#KArSi7]zSUm'Z=\u0002\\a\"VEKFy6&";
        objectArray[67] = "&\u001c\u0011&R\u0016d\u0005C98\u0013}2\u0007#Q\u001e\u001aF\u0011%\b^y\u0000\u0014e\u0007o{G\u0007dA\u0010u\tCi8";
        objectArray[68] = "$\u0003m\u0017\u0007M*L*\u000feY+\u0001I\u001c\u001f_#\u0010m\u0018\u001fj7\u0005|\u000eeSyCj\n\u001aI~\u001exu";
        objectArray[69] = "}5\tkdiszNs\u0006}r70njsq*\u0018s}\u0012u;Lu:sn4\u001cq\u0006";
        objectArray[70] = "@S5IrOI_)2\u0454=Y\\-Mp\u0006W\u0005'2uS\u0013\u001aw[p_J\fI";
        objectArray[71] = "z-p\n\u001bBm=c\u0002u\u001fa/\u000f\b\u001f\n`06\u0006\u001fHp";
        objectArray[72] = "|#\bMqd=7\u0018\u0011Hd?=\u000f\u001b-\u001f\"{\u0018O1`,5\\BH#$+\u001d\u00181a=y\u0002r";
        objectArray[73] = ",3:U\u0012\u001c<1{\u0006#T?6!\u0016xP,<$6YE.:GSM\u0016<i.VAO*W";
        objectArray[74] = "|\u001dXpc4e\u000fZjZtj\u0000c-44nX\n(8mxf";
        objectArray[75] = "|MK@$2)NHSA\" UnV *7HJ]A'=\u0010J\u0010 <2@N,";
        Object[] objectArray2 = objectArray;
        objectArray[76] = "u\n)_>\u0004 \t*L[\u001a\"\u00103P6{u\u00134\u0003 \u0010 \b4\r[B*T-\r2G&\r;3";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EventBus.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                EventBus.e[n] = clazz = Class.forName(f[n]);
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
        Field field = EventBus.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EventBus.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = EventBus.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = EventBus.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventBus.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventBus.a(clazz3, string2, clazz2)) != null) {
                    EventBus.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventBus.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventBus.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventBus.b(339978434635683L, 0L);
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
        Method method = EventBus.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EventBus.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = EventBus.a(l, l2);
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
                clazz3 = EventBus.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventBus.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventBus.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventBus.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventBus.b(339978434635683L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventBus.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventBus.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventBus.b(339978434635683L, 0L);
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
            if (c == '\u00c1' || c == '\u00f0' || c == 'T' || c == '\u00c5') {
                field = EventBus.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c1' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f0' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'T' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EventBus.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ff' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EventBus.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/event/EventBus" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EventBus.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EventBus.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

