/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2ObjectMap$Entry
 *  it.unimi.dsi.fastutil.objects.ObjectIterator
 */
package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_124;
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.Rusherhack$130;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.local.LocalAccess;

public final class bindCommand
extends Command {
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    public bindCommand() {
        super("bind", "Manage keybinds for features");
        long l = b ^ 0x374F0A8B017BL;
        long unused0 = 0x2DF02C4EE4647B7DL ^ l;
        long unused1 = 0x5DEFF35596D9D8CEL ^ l;
    }

    @CommandExecutor(subCommand={"clear"})
    @CommandExecutor$Argument(value={"key"})
    private String invoke50(Optional<IKey> optional) {
        long l = b ^ 0x7DDE22FB65D8L;
        String string = Rusherhack$130.field273();
        bindCommand c_D57058 = c_D570582;
        bindCommand c_D570582 = RusherhackImpl49.field381.invoke113().getBindRegistry().entrySet().iterator();
        Object object = c_D570582;
        while (true) {
            Map.Entry entry;
            block16: {
                boolean bl;
                block15: {
                    block13: {
                        block14: {
                            if (!object.hasNext()) break;
                            entry = (Map.Entry)c_D570582.next();
                            try {
                                try {
                                    bl = entry.getKey() instanceof IFeature;
                                    if (string == null) break block13;
                                    if (bl) break block14;
                                }
                                catch (class_151 class_1512) {
                                    throw bindCommand.a(class_1512);
                                }
                                object = c_D570582;
                            }
                            catch (class_151 class_1513) {
                                throw bindCommand.a(class_1513);
                            }
                        }
                        bl = optional.isPresent();
                    }
                    try {
                        try {
                            if (string == null) break block15;
                            if (bl) {
                            }
                            break block16;
                        }
                        catch (class_151 class_1514) {
                            throw bindCommand.a(class_1514);
                        }
                        bl = ((IKey)entry.getValue()).equals(optional.get());
                    }
                    catch (class_151 class_1515) {
                        throw bindCommand.a(class_1515);
                    }
                }
                try {
                    if (!bl) {
                        object = c_D570582;
                    }
                }
                catch (class_151 class_1516) {
                    throw bindCommand.a(class_1516);
                }
            }
            RusherhackImpl49.field381.invoke113().setBind((IBindable)entry.getKey(), (IKey)((Object)((IBindable)((Object)NullKey.INSTANCE))));
            object = c_D570582;
        }
        long unused0 = 0x445CFAA100882554L ^ l;
        return "Cleared binds";
    }

// [decompilation] body replaced: obfuscated control flow
    @CommandExecutor(subCommand={"del", "delete", "rm", "remove"})
    @CommandExecutor$Argument(value={"feature"})
    private String invoke77(IFeature var1_1) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    @CommandExecutor(subCommand={"list"})
    private String invoke49() {
        long l = b ^ 0x75F42797E516L;
        bindCommand c_D57058 = object2;
        ObjectIterator objectIterator = RusherhackImpl49.field381.invoke113().getBindRegistry();
        long unused0 = 0x16D5B7B52DAF5A2FL ^ l;
        StringJoiner stringJoiner = new StringJoiner(", \\n");
        String string = Rusherhack$130.field273();
        int n = 5 >> 3;
        objectIterator = objectIterator.object2ObjectEntrySet().iterator();
        block2: while (true) {
            boolean bl = objectIterator.hasNext();
            while (bl) {
                Object object;
                IBindable iBindable;
                Object object2;
                block4: {
                    object2 = (Object2ObjectMap.Entry)objectIterator.next();
                    iBindable = (IBindable)object2.getKey();
                    object2 = (IKey)object2.getValue();
                    bl = iBindable instanceof IFeature;
                    if (string == null) continue;
                    if (!bl) continue block2;
                    try {
                        object = object2;
                        if (string == null) break block4;
                        if (object == null) continue block2;
                    }
                    catch (class_151 class_1512) {
                        throw bindCommand.a(class_1512);
                    }
                    object = object2;
                }
                if (object == NullKey.INSTANCE) continue block2;
                ++n;
                long unused1 = 0x5F41F30A3F0AF6B5L ^ l;
                object2 = ((IFeature)((Object)iBindable)).getDisplayName() + " - " + object2.getLabel((3 & 5) != 0);
                stringJoiner.add(String.valueOf(class_124.field_1060) + (String)object2 + String.valueOf(class_124.field_1070));
                if (string == null) break block2;
                continue block2;
            }
            break;
        }
        long unused2 = 0xFC08A0C6D90260CL ^ l;
        Object[] objectArray = new Object[2];
        objectArray[2 & 5] = n;
        objectArray[5 >> 2] = stringJoiner;
        return bindCommand.b("\u00fe", "Feature Binds {%s}: \\n%s", (Object)objectArray, (long)-5535241667723676622L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    @CommandExecutor(subCommand={"add", "set"})
    @CommandExecutor$Argument(value={"feature", "key"})
    private String field146(IFeature var1_1, IKey var2_2) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    static {
        block11: {
            block10: {
                bindCommand.b = RusherhackImpl47.a(7844266838883526774L, 429857859373914036L, MethodHandles.lookup().lookupClass()).a(88277418178388L);
                bindCommand.h = new Object[58];
                bindCommand.i = new String[58];
                bindCommand.d();
                bindCommand.g = new HashMap<K, V>(13);
                var0 = bindCommand.b ^ 1538392340594L;
                var2_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[11];
                var7_4 = 0;
                var6_5 = "\u0003\u00ca\u000b\u00a7s\u00ec\u009d\u0003\u00ff)\u00e4q\u00dc\u00f6\u009e\u00fb0^(\u00aa\u00caT [)r\u00a8\u00ea\u00be\u00ab\u00e4\u008cIQ\u00f8\u00a3\r\u0097o\u0013\u00cb\u0086\u0091z}\u00f2\u00aeH\u00c3\u00ba\u00a3\u00fcc\u008c;\u0098\u00c3\u00e3T\u00ba]F-\u00d028\u001f\u00e9\u00b2\u000e\u00dcy\u00ff#\u00b4\u0007\u00a9\u00fdr\u0019f\u00ac\u00df1\u00be\u00b0\u0005\u00a6\u009b\u0094\u00d0\u00f6^\u009d\u00dd\u0096B\\s\u0095\u0001\u00cdz\u0096-\u0011C\u00b0\u00a3\u00b8t\u00fcn5J\u00b1\u00cd\u0097\u00d1L\u0087- U\u00c3_\u0097\u0007\u0093\u00d6\u0019\u00f5\u0091&@*^\u00e8\u00aahK3'\u00ff+&\u009a\u00f4\u000bP\u009d\u00dbc\u0090> \u00c8\u007f\u0011t\u000e<\u0096\r\u00c4\u009d\u00b2/\u0006G,\u0094\u00c9l\u00eeQ?C\u00c1\u00b9\u00925\u007f\u00ffk\u00e5\u008b\u00ea8\u00e0\u00fe\u00cc\u009c\u00c3\u00a3w\u000fo\u00aa\u00d6\u00e3w\u0097\u0098tc<\u0098\u00b9'V\u0007a\u007f`\u00f8!\u0019\u00ad'$\u00df\u009fa\u000b{\u00ef\u00e9\u00a9h\u00c5)\u00bb\u00ed\u0000^\u00b8sH\u0010\u00c9\u00ddK]\u000f\u0010\u0096\u0018\u0092U\u00a9\u000f{\u0089(\u00a5\n\u00d4\u00c1j\u00fd\u0087\u0010\u00c8\u00ccx\u00c58\u00a1Hb\u00b6\u00d7F\u0098}~og\u0010\u00a7\u00a3\u00a2)\u001d\u00e4mO\u00c5\u00c1-^\u00ac\u00e6\u008f\u009e";
                var8_6 = "\u0003\u00ca\u000b\u00a7s\u00ec\u009d\u0003\u00ff)\u00e4q\u00dc\u00f6\u009e\u00fb0^(\u00aa\u00caT [)r\u00a8\u00ea\u00be\u00ab\u00e4\u008cIQ\u00f8\u00a3\r\u0097o\u0013\u00cb\u0086\u0091z}\u00f2\u00aeH\u00c3\u00ba\u00a3\u00fcc\u008c;\u0098\u00c3\u00e3T\u00ba]F-\u00d028\u001f\u00e9\u00b2\u000e\u00dcy\u00ff#\u00b4\u0007\u00a9\u00fdr\u0019f\u00ac\u00df1\u00be\u00b0\u0005\u00a6\u009b\u0094\u00d0\u00f6^\u009d\u00dd\u0096B\\s\u0095\u0001\u00cdz\u0096-\u0011C\u00b0\u00a3\u00b8t\u00fcn5J\u00b1\u00cd\u0097\u00d1L\u0087- U\u00c3_\u0097\u0007\u0093\u00d6\u0019\u00f5\u0091&@*^\u00e8\u00aahK3'\u00ff+&\u009a\u00f4\u000bP\u009d\u00dbc\u0090> \u00c8\u007f\u0011t\u000e<\u0096\r\u00c4\u009d\u00b2/\u0006G,\u0094\u00c9l\u00eeQ?C\u00c1\u00b9\u00925\u007f\u00ffk\u00e5\u008b\u00ea8\u00e0\u00fe\u00cc\u009c\u00c3\u00a3w\u000fo\u00aa\u00d6\u00e3w\u0097\u0098tc<\u0098\u00b9'V\u0007a\u007f`\u00f8!\u0019\u00ad'$\u00df\u009fa\u000b{\u00ef\u00e9\u00a9h\u00c5)\u00bb\u00ed\u0000^\u00b8sH\u0010\u00c9\u00ddK]\u000f\u0010\u0096\u0018\u0092U\u00a9\u000f{\u0089(\u00a5\n\u00d4\u00c1j\u00fd\u0087\u0010\u00c8\u00ccx\u00c58\u00a1Hb\u00b6\u00d7F\u0098}~og\u0010\u00a7\u00a3\u00a2)\u001d\u00e4mO\u00c5\u00c1-^\u00ac\u00e6\u008f\u009e".length();
                var5_7 = 16;
                var4_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var4_8;
                    v4 = var6_5.substring(v3, v3 + var5_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = bindCommand.b(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        continue;
                    }
                    var6_5 = "\u00c5\u00a6\u0004U\u00cffr<\u0092F\u00b91\u00fa\u0013/B8j\u00f5\u00aa%\u0014\u00d70wb8b_v$~\u00ddP\u00ab\u00bdf\u001e\u00e1\u0088\u00b1\u0016\u00c5]\u0005L'\u00b6l\u000e\u00e1<u\u0012\u00a8\u008cI\u00d0\u00aa\u0014\u00c1\u00eb;\u00bdj\u00b7\u00ba\u00f1\u0093LT\u00d1Y";
                    var8_6 = "\u00c5\u00a6\u0004U\u00cffr<\u0092F\u00b91\u00fa\u0013/B8j\u00f5\u00aa%\u0014\u00d70wb8b_v$~\u00ddP\u00ab\u00bdf\u001e\u00e1\u0088\u00b1\u0016\u00c5]\u0005L'\u00b6l\u000e\u00e1<u\u0012\u00a8\u008cI\u00d0\u00aa\u0014\u00c1\u00eb;\u00bdj\u00b7\u00ba\u00f1\u0093LT\u00d1Y".length();
                    var5_7 = 16;
                    var4_8 = -1;
lbl37:
                    // 2 sources

                    while (true) {
                        v6 = ++var4_8;
                        v4 = var6_5.substring(v6, v6 + var5_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = bindCommand.b(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2_1.doFinal(v4.getBytes("ISO-8859-1"));
            switch (v5) {
                default: {
                    break;                }
                case 0:
lbl54:
                // 1 sources

                break;            }
        }
        bindCommand.c = var9_3;
        bindCommand.d = new String[11];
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x228F;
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
                throw new RuntimeException("org/rusherhack/client/impl/bindCommand", exception);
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
            bindCommand.d[n2] = bindCommand.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = bindCommand.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/bindCommand" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 20;
            case 1 -> 19;
            case 2 -> 50;
            case 3 -> 42;
            case 4 -> 36;
            case 5 -> 3;
            case 6 -> 60;
            case 7 -> 61;
            case 8 -> 39;
            case 9 -> 8;
            case 10 -> 22;
            case 11 -> 2;
            case 12 -> 29;
            case 13 -> 17;
            case 14 -> 1;
            case 15 -> 52;
            case 16 -> 49;
            case 17 -> 12;
            case 18 -> 58;
            case 19 -> 45;
            case 20 -> 31;
            case 21 -> 48;
            case 22 -> 53;
            case 23 -> 35;
            case 24 -> 5;
            case 25 -> 18;
            case 26 -> 54;
            case 27 -> 30;
            case 28 -> 24;
            case 29 -> 0;
            case 30 -> 59;
            case 31 -> 28;
            case 32 -> 63;
            case 33 -> 13;
            case 34 -> 32;
            case 35 -> 23;
            case 36 -> 27;
            case 37 -> 37;
            case 38 -> 10;
            case 39 -> 15;
            case 40 -> 38;
            case 41 -> 33;
            case 42 -> 7;
            case 43 -> 56;
            case 44 -> 9;
            case 45 -> 6;
            case 46 -> 40;
            case 47 -> 25;
            case 48 -> 16;
            case 49 -> 41;
            case 50 -> 34;
            case 51 -> 55;
            case 52 -> 47;
            case 53 -> 11;
            case 54 -> 4;
            case 55 -> 44;
            case 56 -> 57;
            case 57 -> 26;
            case 58 -> 51;
            case 59 -> 21;
            case 60 -> 43;
            case 61 -> 62;
            case 62 -> 14;
            default -> 46;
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
        bindCommand.i[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = h;
        h[0] = "AQN\u0006@P]KLZZDMH\u0007K^LKM]\u0006SUG\r[M\\AKQ\u0007zWKJF[k]KZFQ\\";
        objectArray[1] = ">\u000b?9Iq5\u0004.v4i&\u0003'?";
        objectArray[2] = "~g$J:bb}&\u0016 vr~m\u0007'et;!\r&s?W*\n,Zp{\"\u0003-eSt0\u0001";
        objectArray[3] = "\u0002\u001fm>B,\u001e\u0005obX8\u000e\u0006$s_+\bChy^=C$Hy^=\f\u000ffu";
        objectArray[4] = "l!\u0010,G5p;\u0012p]!`8YaZ2f}\u0015k[$-8\u0012{\u001b\tH6\u000e";
        objectArray[5] = Void.TYPE;
        bindCommand.i[5] = "java/lang/Void";
        objectArray[6] = "Ye+5\u0013 E\u007f)i\t4U|bx\r<Sy85\b8F{b\u00a1";
        objectArray[7] = "\u0018OZ\u000b|k\u0004UXWf\u007f\u0014V\u0013Fal\u0012\u0013TKz{\u0005[\\FkmYtsDc{\u0013";
        objectArray[8] = "M+B\u0016hvQ1@JrbA2\u000b[vjG7Q\u0016\u0445";
        objectArray[9] = "b&\u0019$d~~<\u001bx~jn?Pizbh:\n$\u007ff}8P\u010a";
        objectArray[10] = "da'\u0001H[\u0011A,\u000eY\u0014pO'\u0005]N\u0004";
        objectArray[11] = "%P\u001d>`U9J\u001fbzA)ITs}R/\f\u0018y|DdI\u001fi<n?N\u0016[wY";
        objectArray[12] = "F@B\u0011q)ZZ@Mk=JY\u000b\\o5L\\Q\u0011j1Y^\u000b\u03df";
        objectArray[13] = "C5rB\"\u0017C5e\u001e.\u0018Y~e\u0000.\r^\u000f7Y~";
        objectArray[14] = "\"xmDA#<pw\u000b\"78=^K\u001b$1";
        objectArray[15] = "~Xqtj?uW`;\u000b1~\\da";
        objectArray[16] = "\u0007\u001c\u0019{b\u001e\u001b\u0006\u001b'x\n\u000b\u0005P6\u007f\u0019\r@\u001f;y\u0006\t\u001a\u0017:~E)\u0000\u00178q\u001f\u0001\u0001\u0010";
        objectArray[17] = "G;\u000f\u000f!%C&\u000f\u001e<%\u0000)@\t;9Z&MT .D*B\u000e<ba-K\u001f,8\u001c\u0000C\u0010*/Z\u0002@\n";
        objectArray[18] = "sIaN\u0001\u0010wTa_\u001c\u00104[.H\u001b\fnT#\u0015\u0000\u001bpX,O\u001cWU_%^\f\rIX;";
        objectArray[19] = "\f3,<yD\b.,-dDK!c:cX\u0011.ngxO\u000f\"a=d\u0003*%h,tY,3g;vY\n5";
        objectArray[20] = "]\u001e5X\u000eJC\u0016/\u0017iKR\r\"MOM";
        objectArray[21] = "Q7\u0013 ;^O?\toZ[O?\n/tG";
        objectArray[22] = Boolean.TYPE;
        bindCommand.i[22] = "java/lang/Boolean";
        objectArray[23] = "x4\u0007SVs|)\u0007BKs?&HULoe)E\bWx{%JRK4^\"CC[n#\u000fKL]ye\rHV\u001c_\u007f4[_";
        objectArray[24] = "p\u0015UYIv{\u001aD\u0016.tn\u0011D]\u0015";
        objectArray[25] = Integer.TYPE;
        bindCommand.i[25] = "java/lang/Integer";
        objectArray[26] = "xi\f/\u001d^xi\u001bs\u0011Qb\"\u001bm\u0011DeSI3D";
        objectArray[27] = "y0z\u001b@\fg8`T=\ra8b\u001d$\u0016z?i\b";
        objectArray[28] = "\u00028\u0013\u0016`y\t7\u0002Y\r}\t+6\u0012?`\r7\u0006\u0012";
        objectArray[29] = "':vT|9 g+?fj9 \u007fxv\u000340v[|o91oE\u0018y:9y[\"~gd\u0012";
        objectArray[30] = "eC\u0002w^&lCP\"a4a\u00010.\u0005&a}\u0007*\u0005?h\u0011\n+\u001c!\f";
        objectArray[31] = "b\u000e\re\u001e\u001a7\fL<|H`\u0012sh\r'd\u0003Ta\u0018Ki\u0002M\u007f|";
        objectArray[32] = "3lzn6)lha\u0014yBub{\u007f1xr?&\u0014/%kn{.(x6\u0005";
        objectArray[33] = "T\u001c;#~nH\u0018#2\u0018s]\u00114._c4\u001582\u007fcHE0$|\rT\u001c;#~nH\u0018#2\u0018";
        objectArray[34] = "\u0019\u001e\u000f\u0018xC\u001b\u001fW\u001d\u0004\u0005M\u0019'Db\u0012 _\tYv\u000e\u0010\tV\u001ac~\u001b^\u0002[?\u0006L[\u001cA\u0004EX\u000bTU8\u0002P\u001a\u0013%";
        objectArray[35] = "}K\u0013soJ0O\u000f4\u0006\u0279AZ\u000b/mC{]Vr\u0006";
        objectArray[36] = "b.~FgG%$lK_H2=RU$_;(or6B2AdS;L;{c\u000ef'";
        objectArray[37] = "9mef{0;l=c\u0007bmjM:aaZ{h:|qzg\u00071u==.egf7;\u0016";
        objectArray[38] = "n^T<EU<HX,z^yN\u001e+\u0006X\u007f#\b-\u0019_h\u001fU\"\u001d\u0006\u0005";
        objectArray[39] = "f\\bxe[aUfq\f[fC&\u001eePoW>rhQvIZ";
        objectArray[40] = "P\u0001i\u0002KXF\t|^![F(h\nZW[\f\u0012\tXBP\rb\u0000YV^p";
        objectArray[41] = "+\u0015\u0006oG\\=\u001d\u00133-Q+\u0018}c@Z\"\u0000\u0011nAC<d";
        objectArray[42] = "y,\\tdxp,\u000e![j}ns)*\u0005y\u007fT ?it~M>[";
        objectArray[43] = "\u0005?y\u0014\fEP=8Mn\u0017\u0007#\u001a\u001d\n\u0005\u0007_-\u0019\n\u001c\u000e3 \u0018\u0013\u0002j";
        objectArray[44] = "\u0005\u0001G3!vE\u0015Hc\u0018\u04a48AE t6]N\u001d xM";
        objectArray[45] = "*\u00195K-{-\u00101BD}.\rK@4aG\u0018tU)`7\u0011uA'\u001d";
        objectArray[46] = "\u001a.5h{1\u001473j\u0016<*b#/}1\u0015.p9)U\u001b:68rjWi l\u0016";
        objectArray[47] = "\u001d{>7\\\b\r}u9$Nw>+-O\u0006M9vp$\u0018\u0010 '-\u001e\u001fM}L";
        objectArray[48] = "eO$HZ\u0016\"E6Eb\u00195\\\u0002S\u0007\u001bXZ#^\t\u0012b]~\u0003b";
        objectArray[49] = "oT4 \u0018A9G>& DoDiv\\\u0019BLfpK_H@xgQxhZ\u0004v]\u0013{\u0019n$K\u001fk&";
        objectArray[50] = "yuA>dmq'D<\u0019<y'I9Nk t\u0015Uxmt!Pjp?q#";
        objectArray[51] = "c\u000e4\\X\u00055\u001d>Z`\no\u0000~\u0010;\nu|o\u001cP\u00196\u0016=\n\\\t\t";
        objectArray[52] = "*S\u001cT\u0007z}V\u0002N<m|\u00147CVouh\u001dSDol\u0018\u0014RPa\u0011\u0012\u0014NWf+\u0015I\u0013<";
        objectArray[53] = ";\tP3Ec3[U182;[X4oeb\t\u0004XYc6]AgQ13_";
        objectArray[54] = "\u0013'J#\u0002C\u0014z\u0017H\b\u001e\u0013%G4f\u0003\u000e$E,\\\u0004Sy.wZ\u0003\u0016>S/\u0007\u0012T@T/\u0002\u0012\rzSr_y";
        objectArray[55] = "}@&\n;k8\u0005<UZ[\u0004b\u0006\"\u001cQ\u000f9e\u0012&{#H W<$";
        objectArray[56] = "R|:Wh*\u0012h5\u0007Q\u03d9o?!^=(T\u007f5Qm";
        Object[] objectArray2 = objectArray;
        objectArray[57] = "JK*\u001c.A\u0012\tjJJTD\u001aZC2FC\u0014(J0XAv8\u001c:\u0000L\n`^zV(";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = bindCommand.m(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                bindCommand.h[n] = clazz = Class.forName(i[n]);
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
        Field field = bindCommand.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = bindCommand.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = bindCommand.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = bindCommand.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = bindCommand.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = bindCommand.g(clazz3, string2, clazz2)) != null) {
                    bindCommand.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = bindCommand.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        bindCommand.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = bindCommand.n(1056787757886051L, 0L);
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
        Method method = bindCommand.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = bindCommand.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = bindCommand.m(l, l2);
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
                clazz3 = bindCommand.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = bindCommand.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = bindCommand.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        bindCommand.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = bindCommand.n(1056787757886051L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = bindCommand.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        bindCommand.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = bindCommand.n(1056787757886051L, 0L);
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
            if (c == '\u00e0' || c == 'd' || c == 'H' || c == 'j') {
                field = bindCommand.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e0' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'd' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'H' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = bindCommand.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'A' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fe' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = bindCommand.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/bindCommand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(bindCommand.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(bindCommand.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
    static <T> T d(Object... args) { return null; }
}

