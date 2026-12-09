/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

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
import java.util.Set;
import java.util.WeakHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1511;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventInteract;
import org.rusherhack.client.api.events.player.EventInteract$Action;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.impl.ResizeableHudElementImpl3;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class TextHudElementImpl8
extends TextHudElement {
    private final Map<class_1511, Long> field392;
    private final Set<Long> method15;
    private static final long e = RusherhackImpl47.a(-8873260313784728537L, -8268500656397226929L, MethodHandles.lookup().lookupClass()).a(79749320293225L);
    private static final String[] f;
    private static final String[] o;
    private static final Map p;
    private static final long[] q;
    private static final Long[] u;
    private static final Map v;
    private static final Object[] I;
    private static final String[] J;

    @Override
    public String getLabel() {
        long l = e ^ 0x3B7B179B7314L;
        long unused0 = 0x592D051544A7B607L ^ l;
        return "_TeUhGpU3u";
    }

    @Subscribe
    private void method28(EventUpdate object) {
        long l2 = e ^ 0x46E73C3FDEB0L;
        TextHudElementImpl8 c_79E4A6 = object2;
        Object object2 = object;
        object = c_79E4A6;
        ((TextHudElementImpl8)object).method15.removeIf(l -> {
            long l2;
            block5: {
                block6: {
                    long l3 = e ^ 0x35FB31AFCB4DL;
                    Setting[] settingArray = ResizeableHudElementImpl3.invoke62();
                    try {
                        try {
                            long l4 = System.currentTimeMillis() - l - TextHudElementImpl8.e("b", (int)15156, (long)(0x2B97FDFBE3D4D9A8L ^ l3));
                            l2 = l4 == 0L ? 0 : (l4 < 0L ? -1 : 1);
                            if (settingArray != null) break block5;
                            if (l2 > 0) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw TextHudElementImpl8.b(class_1512);
                        }
                        return 5 >> 2;
                    }
                    catch (class_151 class_1513) {
                        throw TextHudElementImpl8.b(class_1513);
                    }
                }
                l2 = 0;
            }
            return (boolean)l2;
        });
        ((TextHudElementImpl8)object).field392.entrySet().removeIf(entry -> {
            long l;
            block5: {
                block6: {
                    long l2 = e ^ 0x65F9B771F01L;
                    Setting[] settingArray = ResizeableHudElementImpl3.invoke62();
                    try {
                        try {
                            long l3 = System.currentTimeMillis() - (Long)entry.getValue() - TextHudElementImpl8.e("b", (int)4442, (long)(0x1C52B4264B83278BL ^ l2));
                            l = l3 == 0L ? 0 : (l3 < 0L ? -1 : 1);
                            if (settingArray != null) break block5;
                            if (l > 0) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw TextHudElementImpl8.b(class_1512);
                        }
                        return (2 ^ 3) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw TextHudElementImpl8.b(class_1513);
                    }
                }
                l = 0;
            }
            return (boolean)l;
        });
    }

    @Subscribe
    private void invoke15(EventInteract object) {
        block11: {
            class_1297 class_12972;
            Object object2;
            block10: {
                class_1297 class_12973;
                Object object3;
                Setting[] settingArray;
                block8: {
                    block9: {
                        long l = e ^ 0x5A4ED5051922L;
                        settingArray = ResizeableHudElementImpl3.invoke62();
                        TextHudElementImpl8 c_79E4A6 = object2;
                        object2 = object;
                        object = c_79E4A6;
                        try {
                            try {
                                object3 = object2;
                                if (settingArray != null) break block8;
                                if (((EventInteract)object3).getAction() == EventInteract$Action.ATTACK) break block9;
                            }
                            catch (class_151 class_1512) {
                                throw TextHudElementImpl8.b(class_1512);
                            }
                            return;
                        }
                        catch (class_151 class_1513) {
                            throw TextHudElementImpl8.b(class_1513);
                        }
                    }
                    object3 = object2;
                }
                class_12972 = class_12973 = ((EventInteract)object3).getTargetEntity();
                try {
                    try {
                        if (settingArray != null) break block10;
                        if (!(class_12972 instanceof class_1511)) break block11;
                    }
                    catch (class_151 class_1514) {
                        throw TextHudElementImpl8.b(class_1514);
                    }
                    class_12972 = class_12973;
                }
                catch (class_151 class_1515) {
                    throw TextHudElementImpl8.b(class_1515);
                }
            }
            object2 = (class_1511)class_12972;
            ((TextHudElementImpl8)object).field392.put((class_1511)object2, System.currentTimeMillis());
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void string28(EventEntity$Remove object) {
        block9: {
            Object object2;
            Map<class_1511, Long> map;
            block10: {
                class_1297 class_12972;
                Object object3;
                Setting[] settingArray;
                block8: {
                    class_1297 class_12973;
                    long l = e ^ 0x7993DC505589L;
                    settingArray = ResizeableHudElementImpl3.invoke62();
                    TextHudElementImpl8 c_79E4A6 = object3;
                    object3 = object;
                    object = c_79E4A6;
                    class_12972 = class_12973 = ((EventEntity)object3).getEntity();
                    try {
                        try {
                            if (settingArray != null) break block8;
                            if (!(class_12972 instanceof class_1511)) break block9;
                        }
                        catch (class_151 class_1512) {
                            throw TextHudElementImpl8.b(class_1512);
                        }
                        class_12972 = class_12973;
                    }
                    catch (class_151 class_1513) {
                        throw TextHudElementImpl8.b(class_1513);
                    }
                }
                object3 = (class_1511)class_12972;
                try {
                    try {
                        map = ((TextHudElementImpl8)object).field392;
                        object2 = object3;
                        if (settingArray != null) break block10;
                        if (!map.containsKey(object2)) break block9;
                    }
                    catch (class_151 class_1514) {
                        throw TextHudElementImpl8.b(class_1514);
                    }
                    map = ((TextHudElementImpl8)object).field392;
                    object2 = object3;
                }
                catch (class_151 class_1515) {
                    throw TextHudElementImpl8.b(class_1515);
                }
            }
            map.remove(object2);
            ((TextHudElementImpl8)object).method15.add(System.currentTimeMillis());
        }
    }

    public TextHudElementImpl8() {
        super("CrystalCounter");
        long l = e ^ 0xF2E14DE0FF3L;
        long unused0 = 0x659CD8BDA60FFA1FL ^ l;
        long unused1 = 0x4954F8ABC707E41BL ^ l;
        TextHudElementImpl8 c_79E4A6 = this;
        this.field392 = new WeakHashMap<class_1511, Long>();
        TextHudElementImpl8 c_79E4A62 = this;
        this.method15 = new HashSet<Long>();
        this.setDescription(BlockReference.$("The number of crystals the player is breaking per second"));
    }

    @Override
    public String getText() {
        long l = e ^ 0x79811D2B5C81L;
        return String.valueOf(this.method15.size());
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        I = new Object[46];
        J = new String[46];
        TextHudElementImpl8.l();
        p = new HashMap(13);
        long l = e ^ 0x3CC9B6DC4E15L;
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
        String[] stringArray = new String[3];
        int n = 0;
        String string = "\u009a|\u00f4h\u0002@\u008bfe\u00ecM\u009dT\u0015C-\u00a6j\u00b9\u00f2\u0083\u00e7\u0082S`\u00aa\u00a7\u0013i\u0007\u009c\u0003{\u00f2\t\u00aczYQx\u0092\u00be\u00d2\u00f4\u00dcl\u00c0\u0013\u00dc\u00e4\u00d3!(\b\u0006\u0088\u008a\u00f5\"Gv\u009d\u00c9\u0097\r\u00e4\u00b7,+\u000e\"`\u00bf\u001e=\"9\u00e0\u00fa4\u00aa\u0014\u00e1N\u00ed?\u008a\u00e9ntE\\Z\f\u0084\u00d6\u0003\u0085\u0084\u00f5j\u0094~~\u0090\u0087 \u0099\u0012\u00bd\u00044\u00c9K\u001eM\u0001\u0016\u00b2_\u0004 XG\\\u00b4h<Ar\u00ec\u00df\u000f\u00d2~rK\u00e2!\u00ed\u0004&Yw\u00dd\u00ea\u00b5\u00a7\u009f\u00d1\u001b\u00ee\u00c8\u00c2";
        int n2 = "\u009a|\u00f4h\u0002@\u008bfe\u00ecM\u009dT\u0015C-\u00a6j\u00b9\u00f2\u0083\u00e7\u0082S`\u00aa\u00a7\u0013i\u0007\u009c\u0003{\u00f2\t\u00aczYQx\u0092\u00be\u00d2\u00f4\u00dcl\u00c0\u0013\u00dc\u00e4\u00d3!(\b\u0006\u0088\u008a\u00f5\"Gv\u009d\u00c9\u0097\r\u00e4\u00b7,+\u000e\"`\u00bf\u001e=\"9\u00e0\u00fa4\u00aa\u0014\u00e1N\u00ed?\u008a\u00e9ntE\\Z\f\u0084\u00d6\u0003\u0085\u0084\u00f5j\u0094~~\u0090\u0087 \u0099\u0012\u00bd\u00044\u00c9K\u001eM\u0001\u0016\u00b2_\u0004 XG\\\u00b4h<Ar\u00ec\u00df\u000f\u00d2~rK\u00e2!\u00ed\u0004&Yw\u00dd\u00ea\u00b5\u00a7\u009f\u00d1\u001b\u00ee\u00c8\u00c2".length();
        int n3 = 24;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = TextHudElementImpl8.e(byArray3).intern();
            if ((n4 += n3) >= n2) break;
            n3 = string.charAt(n4);
        }
        f = stringArray;
        o = new String[3];
        v = new HashMap(13);
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray5 = byArray5;
            byArray5[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[2];
        int n6 = 0;
        String string2 = "\u001eI\u0083\u0019\u0090Ob\u00da\u00ef*\u009a\u000b c\u0018\u0015";
        int n7 = "\u001eI\u0083\u0019\u0090Ob\u00da\u00ef*\u009a\u000b c\u0018\u0015".length();
        int n8 = 0;
        do {
            byte[] byArray6 = string2.substring(n8, n8 += 8).getBytes("ISO-8859-1");
            int n9 = n6++;
            long l2 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
            byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n9] = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[2] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
        } while (n8 < n7);
        q = lArray;
        u = new Long[2];
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static String e(byte[] byArray) {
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x321D;
        if (o[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])p.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    p.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl8", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = f[n2].getBytes("ISO-8859-1");
            TextHudElementImpl8.o[n2] = TextHudElementImpl8.e(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = TextHudElementImpl8.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl8" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long e(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4327;
        if (u[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = q[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])v.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    v.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl8", exception);
            }
            long l4 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[2] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            TextHudElementImpl8.u[n2] = l4;
        }
        return u[n2];
    }

    private static long e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = TextHudElementImpl8.e(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl8" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int S(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (J[n3] != null) {
            return n3;
        }
        Object object = I[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 45;
            case 1 -> 57;
            case 2 -> 11;
            case 3 -> 14;
            case 4 -> 44;
            case 5 -> 23;
            case 6 -> 2;
            case 7 -> 58;
            case 8 -> 36;
            case 9 -> 5;
            case 10 -> 10;
            case 11 -> 0;
            case 12 -> 35;
            case 13 -> 39;
            case 14 -> 38;
            case 15 -> 12;
            case 16 -> 48;
            case 17 -> 22;
            case 18 -> 13;
            case 19 -> 62;
            case 20 -> 3;
            case 21 -> 53;
            case 22 -> 43;
            case 23 -> 37;
            case 24 -> 46;
            case 25 -> 28;
            case 26 -> 29;
            case 27 -> 20;
            case 28 -> 15;
            case 29 -> 54;
            case 30 -> 7;
            case 31 -> 47;
            case 32 -> 50;
            case 33 -> 41;
            case 34 -> 18;
            case 35 -> 63;
            case 36 -> 31;
            case 37 -> 19;
            case 38 -> 16;
            case 39 -> 59;
            case 40 -> 52;
            case 41 -> 25;
            case 42 -> 55;
            case 43 -> 17;
            case 44 -> 60;
            case 45 -> 34;
            case 46 -> 32;
            case 47 -> 33;
            case 48 -> 40;
            case 49 -> 1;
            case 50 -> 6;
            case 51 -> 24;
            case 52 -> 51;
            case 53 -> 21;
            case 54 -> 9;
            case 55 -> 61;
            case 56 -> 26;
            case 57 -> 56;
            case 58 -> 27;
            case 59 -> 4;
            case 60 -> 42;
            case 61 -> 30;
            case 62 -> 8;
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
        TextHudElementImpl8.J[n3] = new String(cArray);
        return n3;
    }

    private static void l() {
        Object[] objectArray = I;
        I[0] = "e}FO6\u0010nrW\u0000K\b}u^I";
        objectArray[1] = Integer.TYPE;
        TextHudElementImpl8.J[1] = "java/lang/Integer";
        objectArray[2] = "?(G\u000bcj#2EWy~31\u000eF}v54T\u000bxr 6\u000eA";
        objectArray[3] = "\u000b\u001b\u000b\u0015>w\u0015\u0013\u0011ZCg\u0015";
        objectArray[4] = "BySB,KIvB\rNHF\u007f";
        objectArray[5] = Long.TYPE;
        TextHudElementImpl8.J[5] = "java/lang/Long";
        objectArray[6] = "(nVN[Z6fL\u00018N2+eA\u0001];";
        objectArray[7] = "4(A@y!?'P\u000f\u0018/4,TU";
        objectArray[8] = "Z\u0007\u0003\u0015p/Q\b\u0012Z\r:C\u0012\u0010\u0019";
        objectArray[9] = "X\u0007\u0016IZHX\u0007\u0001\u0015VGBL\u0001\u000bVRE=SR\u0006";
        objectArray[10] = "\u0001\u0016;\u0014\u0010\u0001\u001d\f9H\n\u0015\r\u000frY\u000e\u001d\u000b\n(\u0014\u000b\u0019\u001e\br\u041f";
        objectArray[11] = "ec\u001cW\u0003\u0018LZ\u0000M\u0001DVN\u0010NJUQ]\u0016\u000b\u0017SJ[\u001aK\u0003\u0018mJ\u0007Q\rXY\u0014";
        objectArray[12] = "\u0006\u0013`AFW\u0018\u001bz\u000e%C\u001c";
        objectArray[13] = Boolean.TYPE;
        TextHudElementImpl8.J[13] = "java/lang/Boolean";
        objectArray[14] = "4Er0nY(_pltM8\\;}pE>Ya0}\\2\u0019phyB/D;is^7S;[jI5CPphE/N";
        objectArray[15] = "\u0001*$\fH>\u0001*3PD1\u001ba3ND$\u001c\u0010a\u0010\u001c`";
        objectArray[16] = "=\u0010\u000e\u0013\u0005W!\n\fO\u001fC1\tG^\u0018P7L\u001cI\u001eN!L$\\\u0003J\u0007\u0016\u0000Q\u0004";
        objectArray[17] = "\\Z\u001bqi\"@@\u0019-s6PCR<w>VF\bqz'Z\u0006\u0019)~9G[R/w6JM\u000eq^!VF\b\u0016u#VZ\u001d<osrK\b6t9";
        objectArray[18] = ":idI\u0004v&sf\u0015\u001eb6p-\u0004\u001aj0uwI\u0017s<5f\u0011\u0013m!h-\u0017\u001ab,~qI3u0uw.\u0018w0ib\u0004\u0002";
        objectArray[19] = "f+\u0002\u0010m0z1\u0000Lw$j2K]s,l7\u0011\u0010~5`w\u0003[~1|+\u0000\u0010w0mw-K{\u0000e<\b[q1";
        objectArray[20] = Void.TYPE;
        TextHudElementImpl8.J[20] = "java/lang/Void";
        objectArray[21] = ":^R[\t\u0002&DP\u0007\u0013\u00166G\u001b\u0016\u0017\u001e0BA[\u001a\u0007<\u0002S\u0010\u001a\u0003 ^P[\u0018\u00188AT\u001b\u001fY4^R[9\u001b:O^'\u001e\u00110^P\u001b\u0018\u0012";
        objectArray[22] = "\u000boJ\u001cio\u0015gPS!o\u000fmH\u0014(tO^N\u0018#s\u0002oH\u0018";
        objectArray[23] = "K'!\u00142\u000b\u001b/$A\u0003\u03earsfAaN\u001c)$\u0018~";
        objectArray[24] = "\u0013\u001eq\u001dP(GN-\u00072\u000e$}\u00016qG\u0013\u001eq\u001dP(GN-\u0007";
        objectArray[25] = "\bE+[\u0007}\u000f\u001e>Cn#T\u001b/l\u0007#N\u0010@\t\u000ev\\E!K\u0016:A}";
        objectArray[26] = "\u0012$\u001e\u0000L(\u001d&\u0018Hpx\u0014';X\nx\u0014'*W\fv\u0005*gX\u001dxCf\u001d\b\u000efF[";
        objectArray[27] = "\u000b[SZ7\u000e\n\t]\u0003\f\u0000Z\u0017o\th\u0012Zk\r\u0011}RK\u0004C\u001bc\r7";
        objectArray[28] = "Q=?Fn;\u000b\u007ffY\u0016>\u0007c}Mw3\u001bFlU\u0016i\u0011t<Xy'\u001bjc$'<\u000b>aDr2\u000f~\u0001";
        objectArray[29] = "|BA+7\t&\u0000\u00184O\u001f0\u0006\u007fu>\u0016p\u0006\u0010;4\b/zC8>Z1\u0015\r2 \u0005MF\u000e8r\u001b\"\b\u0004&-g";
        objectArray[30] = "X3lr\u0004\"Yi'\u000bF0Q\u007fsLVY\f?~5J(\b<gj84\u0004pg7C5^;\u001e";
        objectArray[31] = "&=~?P{.\u007f-c4.z9_?H k4\u00120Y.-xh`J0(E";
        objectArray[32] = "W\"-\f\u00049Uv#V~-\u0014a>\u0000\u0018:5z!\u0000;'\r\u007f%\u0016~}\t*+U\u001f?\u0011f6m";
        objectArray[33] = "^vnU\u0007H\u000e~k\u00006\u001fg- GW\u000b[/,WNuY\"h_HI[.xF6";
        objectArray[34] = "\u0007\u000b<\u0007\u001ea\b\t:O\"1\u0001\b\f]^?\u000b\u0012E]\u001dg\f\u0016*\tM;\u0016t";
        objectArray[35] = "7\u0004'MDKmF~R<_kY~QQ%:Mh\u0012@JtGvM<\u0019wM$SSW}S{/";
        objectArray[36] = "8e\u0010m\u007f\u001de3O;\u001cLn6/;mT?&@ugJ`Z\u001enw\u001eb:K`s^\u0002";
        objectArray[37] = "AM]Y\u001a`\u001b\u000f\u0004Fbc\u0016\t\u0019J9c\fuY\u0004]d\u0013M\u0004R\u00022p";
        objectArray[38] = "DNn\u0014\u0014U\u0014FkA%\u01fa}\u0011.@O\u000bELx\u001f\u0019";
        objectArray[39] = "&m\u001d!\u000eV:iF lG'|j(\u0017W0a^9\r[,\u0000Kt\u001eEv{J.U<':[+T\u0007s{M!l";
        objectArray[40] = "V}OU\u000b6E<D\u001d1c;o\u0015\u001fHs@nOT1\"\np]QJ#P;$";
        objectArray[41] = "H.MRY\u0013A~\u001cBiV\"/\u001cO\u0010FY.F\u0004i\u0017\u00130T\u0001\u0012\u0016I{-";
        objectArray[42] = "%@\r8>ux\u0016Rn]6~\r_Rdp\u007fA@#`sf\u001e2";
        objectArray[43] = "p~bC\t?w%w[`{\"\"tG'kK}i\u001b\u000f=*?qW\u0012\u0005p~bC\t?w%w[`";
        objectArray[44] = "pFeg\u000fk-\u0010:1l)'\u001c=s\u0001\u0012$y4cTk&\u00003n\u00053JH3fW3*\u001d=b\u0017S";
        Object[] objectArray2 = objectArray;
        objectArray[45] = "mLC%\"|h\u0001\f4G\u028cS\u0001\u000fl}7jR\u0011n7\u000e";
    }

    private static Class T(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = TextHudElementImpl8.S(l, l2);
            object = I[n];
            try {
                if (!(object instanceof String)) break block2;
                TextHudElementImpl8.I[n] = clazz = Class.forName(J[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field w(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field x(Class clazz, String string, Class clazz2) {
        Field field = TextHudElementImpl8.w(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = TextHudElementImpl8.x(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field U(long l, long l2) {
        int n = TextHudElementImpl8.S(l, l2);
        Object object = I[n];
        if (object instanceof String) {
            String string = J[n];
            int n2 = string.indexOf(8);
            Class clazz = TextHudElementImpl8.T(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextHudElementImpl8.T(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextHudElementImpl8.w(clazz3, string2, clazz2)) != null) {
                    TextHudElementImpl8.I[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextHudElementImpl8.x(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextHudElementImpl8.I[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextHudElementImpl8.T(504834611080915L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method w(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method x(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = TextHudElementImpl8.w(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = TextHudElementImpl8.x(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method V(long l, long l2) {
        int n = TextHudElementImpl8.S(l, l2);
        Object object = I[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = J[n];
                int n3 = string2.indexOf(8);
                clazz3 = TextHudElementImpl8.T(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextHudElementImpl8.T(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextHudElementImpl8.w(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextHudElementImpl8.I[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextHudElementImpl8.T(504834611080915L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextHudElementImpl8.x(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextHudElementImpl8.I[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextHudElementImpl8.T(504834611080915L, 0L);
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

    private static MethodHandle l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00de' || c == '\u00fd' || c == '\u00d0' || c == 'm') {
                field = TextHudElementImpl8.U(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00de' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fd' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = TextHudElementImpl8.V(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'V' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 't' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = TextHudElementImpl8.l(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite q(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl8" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(TextHudElementImpl8.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TextHudElementImpl8.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(TextHudElementImpl8.class, "l", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T l(Object... args) { return null; }
    static <T> T q(Object... args) { return null; }
}

