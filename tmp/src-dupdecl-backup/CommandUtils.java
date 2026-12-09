/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl25;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.CommandData;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.CommandData$MethodData;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CommandUtils {
    private static int field450;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

// [decompilation] body replaced: obfuscated control flow
    public static List<String> processArguments(String var0, boolean var1_1) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public static List<String> generateSyntaxList(CommandData commandData, boolean bl, boolean bl2) {
        long l = a ^ 0x165075048FA3L;
        boolean bl3 = bl2;
        CommandData commandData2 = commandData;
        return CommandUtils.c("\u00d4", (Object)commandData2, (boolean)bl, (boolean)bl3, (int)99, (long)3930291996425004283L, (long)l);
    }

    public static List<String> generateSyntaxList(CommandData commandData, boolean bl, boolean bl2, int n) {
        long l = a ^ 0xF497EA4BC23L;
        int n2 = n;
        CommandData commandData2 = commandData;
        return CommandUtils.c("\u00d4", (Object)commandData2, (boolean)bl, (boolean)bl2, (int)n2, (int)(5 >> 3), (long)364006234960491914L, (long)l);
    }

    private static List<String> field40(CommandData object, boolean n, boolean bl, int n2, int n3) {
        ArrayList<String> arrayList;
        block19: {
            CallSite callSite;
            Object object4;
            long l;
            block17: {
                int n4;
                CallSite commandData;
                block18: {
                    CallSite callSite2;
                    block15: {
                        l = a ^ 0x5946336F66F2L;
                        commandData = object;
                        arrayList = new ArrayList<String>();
                        callSite2 = CommandUtils.c("\u00d4", (long)-2317237766538315794L, (long)l);
                        Object object3 = object = CommandUtils.c("\u00cb", (Object)CommandUtils.c("\u00cb", (Object)commandData, (long)-2316379817457080076L, (long)l), (long)-2317569832054381858L, (long)l);
                        while (CommandUtils.c("\u00cb", (Object)object3, (long)-2317411114239504074L, (long)l) != false) {
                            StringBuilder stringBuilder;
                            block14: {
                                block16: {
                                    object4 = (CommandData$MethodData)((Object)CommandUtils.c("\u00cb", (Object)object, (long)-2317119351059436523L, (long)l));
                                    stringBuilder = new StringBuilder();
                                    try {
                                        try {
                                            if (callSite2 != null) break block14;
                                            n4 = bl ? 1 : 0;
                                            if (callSite2 != null) break block15;
                                        }
                                        catch (class_151 class_1512) {
                                            throw CommandUtils.c("\u00d4", (Object)class_1512, (long)-2315985891871411558L, (long)l);
                                        }
                                        if (n4 == 0) break block16;
                                    }
                                    catch (class_151 class_1513) {
                                        throw CommandUtils.c("\u00d4", (Object)class_1513, (long)-2315985891871411558L, (long)l);
                                    }
                                    callSite = commandData;
                                    while (CommandUtils.c("\u00cb", (Object)callSite, (long)-2316129388801294166L, (long)l) != null) {
                                        CallSite callSite22;
                                        CommandUtils.c("\u00cb", (Object)stringBuilder, (int)(5 >> 3), (Object)((String)((Object)CommandUtils.c("\u00cb", (Object)CommandUtils.c("\u00cb", (Object)callSite22, (long)-2316129388801294166L, (long)l), (long)-2316759392451283450L, (long)l)) + " "), (long)-2317068884177155828L, (long)l);
                                        callSite22 = CommandUtils.c("\u00cb", (Object)callSite22, (long)-2316129388801294166L, (long)l);
                                        try {
                                            callSite = callSite22;
                                            if (callSite2 == null) {
                                                continue;
                                            }
                                            break block17;
                                        }
                                        catch (class_151 class_1514) {
                                            throw CommandUtils.c("\u00d4", (Object)class_1514, (long)-2315985891871411558L, (long)l);
                                        }
                                    }
                                    CommandUtils.c("\u00cb", (Object)stringBuilder, (Object)CommandUtils.c("\u00cb", (Object)commandData, (long)-2316759392451283450L, (long)l), (long)-2316489906319763604L, (long)l);
                                }
                                CommandUtils.c("\u00cb", (Object)CommandUtils.c("\u00cb", (Object)object4, (long)-2316640707879914760L, (long)l), object2 -> {
                                    String string;
                                    Object object3;
                                    long l;
                                    block3: {
                                        block2: {
                                            l = a ^ 0x47C34BFA9192L;
                                            StringBuilder stringBuilder = stringBuilder;
                                            stringBuilder = object2;
                                            object2 = stringBuilder;
                                            try {
                                                object3 = object2;
                                                if (!((CommandData$ArgumentData)((Object)stringBuilder)).optional()) break block2;
                                                long unused0 = 0x44EF2F80CB1E5781L ^ l;
                                                string = RusherhackImpl25.field83("<enc:9ba905b>");
                                                break block3;
                                            }
                                            catch (class_151 class_1512) {
                                                throw CommandUtils.a(class_1512);
                                            }
                                        }
                                        long unused1 = 0x7ECA558B50622F2CL ^ l;
                                        string = " <%s>";
                                    }
                                    Object[] objectArray = new Object[1];
                                    objectArray[2 & 5] = ((CommandData$ArgumentData)((Object)stringBuilder)).name();
                                    ((StringBuilder)object3).append((String)((Object)CommandUtils.c("\u00d4", string, (Object)objectArray, (long)2935229205697395695L, (long)l)));
                                }, (long)-2316566964622629868L, (long)l);
                            }
                            object3 = object;
                            CommandUtils.c("\u00cb", arrayList, (Object)CommandUtils.c("\u00cb", (Object)stringBuilder, (long)-2316877770600239876L, (long)l), (long)-2316237289032504929L, (long)l);
                        }
                        n4 = n;
                    }
                    try {
                        if (callSite2 != null) break block18;
                        if (n4 == 0) break block19;
                    }
                    catch (class_151 class_1515) {
                        throw CommandUtils.c("\u00d4", (Object)class_1515, (long)-2315985891871411558L, (long)l);
                    }
                    n4 = n3;
                }
                try {
                    if (n4 >= n2) break block19;
                    callSite = commandData;
                }
                catch (class_151 class_1516) {
                    throw CommandUtils.c("\u00d4", (Object)class_1516, (long)-2315985891871411558L, (long)l);
                }
            }
            Object object5 = object = CommandUtils.c("\u00cb", (Object)CommandUtils.c("\u00cb", (Object)callSite, (long)-2317620146835524545L, (long)l), (long)-2317569832054381858L, (long)l);
            while (CommandUtils.c("\u00cb", (Object)object5, (long)-2317411114239504074L, (long)l) != false) {
                object4 = (CommandData)((Object)CommandUtils.c("\u00cb", (Object)object, (long)-2317119351059436523L, (long)l));
                object5 = object;
                boolean bl2 = (5 >> 2) != 0;
                CommandUtils.c("\u00cb", arrayList, (Object)CommandUtils.c("\u00d4", (Object)object4, (boolean)bl2, (boolean)bl2, (int)n2, (int)(n3 + (4 ^ 5)), (long)-2315866489148461221L, (long)l), (long)-2317475303425719556L, (long)l);
            }
        }
        return arrayList;
    }

    public static String $(String string) {
        long l = a ^ 0x3E301094056BL;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (5 >> 2);
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ (3 << 2 ^ (2 ^ 3));
        int unused0 = (2 ^ 5) << 4 ^ 4 << (4 ^ 5);
        int n4 = n2;
        int n5 = 4 << 3 ^ 5 >> 2;
        try {
            while (true) {
                try {
                    if (n4 < 0) break;
                    int n6 = n2--;
                    cArray[n6] = (char)(string2.charAt(n6) ^ n5);
                    if (n2 < 0) break;
                }
                catch (class_151 class_1512) {
                    throw CommandUtils.a(class_1512);
                }
                int n7 = n2--;
                cArray[n7] = (char)(string2.charAt(n7) ^ n3);
                n4 = n2;
            }
        }
        catch (class_151 class_1513) {
            throw CommandUtils.a(class_1513);
        }
        return new String(cArray);
    }

    public static void h(int n) {
        field450 = n;
    }

    public static int invoke33() {
        return field450;
    }

    public static int field517() {
        int n = CommandUtils.invoke33();
        try {
            if (n == 0) {
                return 74;
            }
        }
        catch (class_151 class_1512) {
            throw CommandUtils.a(class_1512);
        }
        return 0;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 a(class_151 class_1512) {
        return class_1512;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x70DD;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/core/command/CommandUtils", exception);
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
            CommandUtils.c[n2] = CommandUtils.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CommandUtils.a(n, l);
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
            throw new RuntimeException("org/rusherhack/core/command/CommandUtils" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2D64;
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/core/command/CommandUtils", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            CommandUtils.f[n2] = n3;
        }
        return f[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = CommandUtils.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/command/CommandUtils" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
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
            case 0 -> 6;
            case 1 -> 34;
            case 2 -> 57;
            case 3 -> 18;
            case 4 -> 59;
            case 5 -> 37;
            case 6 -> 55;
            case 7 -> 58;
            case 8 -> 24;
            case 9 -> 36;
            case 10 -> 25;
            case 11 -> 63;
            case 12 -> 39;
            case 13 -> 17;
            case 14 -> 19;
            case 15 -> 21;
            case 16 -> 0;
            case 17 -> 28;
            case 18 -> 53;
            case 19 -> 41;
            case 20 -> 8;
            case 21 -> 14;
            case 22 -> 13;
            case 23 -> 60;
            case 24 -> 51;
            case 25 -> 52;
            case 26 -> 61;
            case 27 -> 5;
            case 28 -> 7;
            case 29 -> 27;
            case 30 -> 22;
            case 31 -> 49;
            case 32 -> 42;
            case 33 -> 62;
            case 34 -> 43;
            case 35 -> 50;
            case 36 -> 45;
            case 37 -> 46;
            case 38 -> 4;
            case 39 -> 38;
            case 40 -> 33;
            case 41 -> 1;
            case 42 -> 3;
            case 43 -> 30;
            case 44 -> 54;
            case 45 -> 15;
            case 46 -> 48;
            case 47 -> 29;
            case 48 -> 11;
            case 49 -> 40;
            case 50 -> 9;
            case 51 -> 20;
            case 52 -> 16;
            case 53 -> 2;
            case 54 -> 10;
            case 55 -> 12;
            case 56 -> 23;
            case 57 -> 56;
            case 58 -> 44;
            case 59 -> 47;
            case 60 -> 32;
            case 61 -> 35;
            case 62 -> 31;
            default -> 26;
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
        CommandUtils.i[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = h;
        h[0] = "zu3*t'fo1vn3vlzgi p)'ar&|i3*U7as=ja";
        objectArray[1] = Boolean.TYPE;
        CommandUtils.i[1] = "java/lang/Boolean";
        objectArray[2] = ":XwL\u001a\u00071Wf\u0003g\u001f\"PoJ";
        objectArray[3] = Integer.TYPE;
        CommandUtils.i[3] = "java/lang/Integer";
        objectArray[4] = Character.TYPE;
        CommandUtils.i[4] = "java/lang/Character";
        objectArray[5] = "\r\u0013\u0015!\u0007\f\u0006\u001c\u0004nz\u0014\u0015\u001b\r'k\u0015\u000e\u001e\u0007%[";
        objectArray[6] = "pP\n\u0010ZZlJ\bL@N|IC]G]z\f\u000eQEB~L\t\u0010iMlV\u001f_K[\\M\u0000SIA{";
        objectArray[7] = "\u0015l LzI`L+Ck\u0006\u001dT8DbOu";
        objectArray[8] = Void.TYPE;
        CommandUtils.i[8] = "java/lang/Void";
        objectArray[9] = "&\t{%K`8\u0001aj)|?\u001c";
        objectArray[10] = "gA$E\u0004glN5\neigE1P";
        objectArray[11] = "wHs\u0004wN\u0002hx\u000bf\u0001\u007fpk\foH\u0017";
        objectArray[12] = "DLo\u0003\u0017eXVm_\rqHU&N\nbN\u0010kB\b}JPl\u0003&\u007fFSiC\u0001E_Wd^";
        objectArray[13] = "\"jF\u0012.O\"jQN\"@8!QP\"U?P\u0003\tr";
        objectArray[14] = "\u0005\tV(pp\u0019\u0013Ttjd\t\u0010\u001femw\u000fURioh\u000b\u0015U(Aj\u0007\u0016PhfA\u000b\u000fP";
        objectArray[15] = "XRA\u0011g'FZ[^\u0000&WAV\u0004& ";
        objectArray[16] = "\r\u0007T\u0016^;\u0013\u000fNY3!\u000b\nG\u0014\u0004'\b\b";
        objectArray[17] = "2A\u0015P\by.[\u0017\f\u0012m>X\\\u001d\u0015~8\u001d\u0011\u0011\u0017a<]\u0016P9c0^\u0013\u0010\u001eH<G\u0013Z7i)[\u001d\u001a>m)R";
        objectArray[18] = "*65M!14>/\u0002i1.47E`*n\u0014,B|1-21";
        objectArray[19] = ")\u0001Ps\\\u00135\u001bR/F\u0007%\u0018\u0019>A\u0014#]T2C\u000b'\u001dSsm\t+\u001eV3J\"'\u0007Vyo\u0014!\u0006Z8@\u0012\u0002\u0012C<";
        objectArray[20] = "0>Ao:!,$C3 5<'\b\"$=:\"Ro)$6b@$) *>Co+;2!G/,z>>Ao\u0001 :!t$.1-)H\"-";
        objectArray[21] = "[\u000e\u0000\u0007}WG\u0014\u0002[gCW\u0017IJcKQ\u0012\u0013\u0007fOD\u0010I\u0155";
        objectArray[22] = ")~\u000f;\t-\\^\u00044\u0018b=P\u000f?\u001c8I";
        objectArray[23] = "{V~;9\u0002yS`j_\u0018\"^e\u001d#sxW~k\"\u0014y].>_I?Tf,b\t)EbT";
        objectArray[24] = "L^\u0006&\u001eQ\n\u0002Yxb\u0240p\u000eS!\u0004\u0012\fNS\"\u0010lN\u000e\u0002d\u001b\u0014LRScb";
        objectArray[25] = "5<uGS849*\u001bk:!'u\u0010\r4=[eF\u0015f5!w\u0005R]";
        objectArray[26] = ";\u0010s7V$}L,i*\u01a4\u0007@&0Lg{\u0000&3X\u0019";
        objectArray[27] = "r.X\u0003hD!.X\u0015XCv#[hg\u0018j<B\u0015!Wzj'";
        objectArray[28] = "CR\r\u001b!#O\u0004\u0010AL<GE1\u0002&\u0018M\\\u000f\u0016*?Q9T\u0004s!L\u0004\u0003F&k*";
        objectArray[29] = "W\bKw0F\u0000J\u001e=V\u001a\u0015\u001e\u000el*\u001c\u0013s\u001dx)\u0010Y\u0012Nx)\u0006i";
        objectArray[30] = "3\u0014\u000f\u0005s%dVZO\u0015qa\u0003y\u0013q\u0018gQT\u0007(ijSM\u0019\u0015i<\u0011\u000b\u001bo{\u007fV0";
        objectArray[31] = "2c*<B-ac**r,2e\u0013:\u00020[od)I !}'nr";
        objectArray[32] = "[#5KJKWu(\u0011'T_4\u0014FBV2q3NH]Cs6P\u0019;";
        objectArray[33] = "t-y_\u007f{uu=\f\u0007e3Y$K{uHepM<h2w3\n\u0007";
        objectArray[34] = "D\u001ebO\u0017FC\u000ei\u0013,\u0012T\u000fr\u0012A\u001dR\u001b\u000fIWD\\\u00062\u001e\u0015\u0011\u0016`";
        objectArray[35] = "mk'I:\u0017:)r\u0003\\D4jUR7JS{\u007fY'\u0013#*\"Xe*m rG%Ro|#@\\";
        objectArray[36] = "ct\u001b[k<b,_\b\u0013\"96NMoCe-B\bn$d'\u0012]\u0013z>,LQbx;2\u001d7/zg![H.\"#r#";
        objectArray[37] = "Xc\n\u0007XTH;\tg\u0521:Fo\u0015\\L@T,Rg";
        objectArray[38] = "Q\u001e\u0003\u0016\u0004&P\u001b\\J<%T\u001c\u000f&\u0005\"\\\u0016\u0004W\u0007'BGb";
        objectArray[39] = "}\nY\u007f,T|R\u001d,TW&h\u001di5M.3Xr5D'BZw+\u0015A";
        objectArray[40] = "k\by\u007f\b}<J,5n)9\u001fF2S1:\u0016;t\u001c!ls7<\u0010{9\t%\u007fW@";
        objectArray[41] = "j\u0015g+o?fCzq\u0002 n\u0002X&x\"e\u0002\u0000&i(g\u0013p*?5=~";
        objectArray[42] = "\bX7@'$\n])\u0011A)KX3/x4PV0^z1N\u0007V";
        objectArray[43] = ".M\u0002\u0017[p'\f\b\u0017*r\u001e\u0003\u0002\u0002\u001b #@\u0001\u0002S\u001b/X\u0001Z\u0011&l[\u0001\u0012*";
        objectArray[44] = "\u0012LD\u0001\f_\u0013\u0014\u0000RtIV\r\u0011\u000b\u0018 \u0017\u0014\u001d\u0002\u0012Q\u0015\u0011\u0003St\u001c\u0017M\u0010\u0015\u000b\u001dO\tCm";
        objectArray[45] = "\u000bI&\u007ff\u0015\u0002\b,\u007f\u0017\u0011VP!y~\u0002Vm=ek\u0017Kr-xk~R]+gz\u000e^\u000b6=\u0017\u000f\nHwom\u001dI\u000fLr&\u0000\u0000Z6`eG;\f,b(\u0003\\\r&2}~\u0005MsqqCR\u000f&;\u0017";
        objectArray[46] = "l\u0004$5!\u0003`R9oL\u001ch\u0013\u0006<0\u0013b\u00038Qr\b:\u001d%l%JoWC";
        objectArray[47] = "60\u0002EgW45\u001c\u0014\u0001Bb7\fVa&51\u0002\u0015|A4;R@\u0001";
        objectArray[48] = "/%\u0006])\n\u007f5\u001b\u0005\u0015\u0019Bv\u0017YzS3t\u0012G+5{.\u0017WsDy+\t\u0006\u0015";
        objectArray[49] = "-m8\u001e|\u0007$,2\u001e\r\f\u001d(2\u00032\u0011z)8Sgl#\"8\u001et\u0014!~i\u0019\r";
        objectArray[50] = "\u0016u8\f\u001fG\u0017-|_gQR4m\u0006\u000b8\u00101c\u0019\u001f\u0005P'r\u001dg\u0004\u0013tl\u0018\u0018\u0005K0?`";
        objectArray[51] = "Vf!F\u001a/\u000b8\u007fN*\u017c;</BE3J>*\\\u0014U\u0002d/LL$\u0000a1\u001d*";
        objectArray[52] = "f7pu\u0003\\d2n$eC8,ts\u0019-f7pu\u0003\\d2n$eC0'z'Z\u0010.jx\u001a\\L>9wk^I h\u0011";
        objectArray[53] = "l\u0006\bd#`eG\u0002dR\u00e1\\\u0010\t\u007f6f,\u001c_bl\u000b-H\u001c#>q?\u000b[\u0018#:\"B\u000eb1yeyXx34!\u001eYrca\\C\u0002ymv;B\b)8\u000bb\u0002]j465@\b R";
        Object[] objectArray2 = objectArray;
        objectArray[54] = "RiZ\u001a\u000b1S1\u001eIs5\u0003,&\u001b\u0015!\u00120bL\u0013/Q-\u0005M\u0019\u007f\u0004P\\F\u00192\u0017(^\u001aH5n";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = CommandUtils.a(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                CommandUtils.h[n] = clazz = Class.forName(i[n]);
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
        Field field = CommandUtils.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = CommandUtils.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = CommandUtils.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandUtils.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandUtils.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandUtils.a(clazz3, string2, clazz2)) != null) {
                    CommandUtils.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandUtils.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandUtils.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandUtils.b(727725838216249L, 0L);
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
        Method method = CommandUtils.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = CommandUtils.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = CommandUtils.a(l, l2);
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
                clazz3 = CommandUtils.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandUtils.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandUtils.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandUtils.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandUtils.b(727725838216249L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandUtils.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandUtils.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandUtils.b(727725838216249L, 0L);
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
            if (c == 'b' || c == 'O' || c == 'F' || c == '\u00d8') {
                field = CommandUtils.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'b' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'O' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'F' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = CommandUtils.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = CommandUtils.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/command/CommandUtils" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(CommandUtils.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CommandUtils.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(CommandUtils.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

