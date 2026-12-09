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
import java.net.URI;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_124;
import net.minecraft.class_151;
import net.minecraft.class_2558;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.RusherhackImpl31;
import org.rusherhack.client.impl.Rusherhack$130;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class CommandImpl12
extends Command {
    private static final class_2561 field445;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private class_2561 field220(RusherhackImpl31 object, boolean bl) {
        String[] stringArray;
        Object object2;
        long l;
        block42: {
            Object object3;
            String string;
            block40: {
                block41: {
                    block39: {
                        class_124 class_1242;
                        Object object4;
                        block38: {
                            block37: {
                                boolean bl2;
                                block36: {
                                    String string2;
                                    block35: {
                                        String string3;
                                        block34: {
                                            block33: {
                                                l = b ^ 0x2C142672FF43L;
                                                CommandImpl12 c_B2AA74 = object5;
                                                Object object5 = object;
                                                object = c_B2AA74;
                                                bl2 = RusherhackImpl49.field381.string121().invoke33().contains(object5);
                                                string = Rusherhack$130.field273();
                                                object2 = new StringBuilder(((RusherhackImpl31)object5).field143());
                                                try {
                                                    try {
                                                        try {
                                                            if (bl) break block33;
                                                            string3 = ((RusherhackImpl31)object5).string15();
                                                            if (string == null) break block34;
                                                        }
                                                        catch (class_151 class_1512) {
                                                            throw CommandImpl12.a(class_1512);
                                                        }
                                                        if (string3 == null) break block33;
                                                    }
                                                    catch (class_151 class_1513) {
                                                        throw CommandImpl12.a(class_1513);
                                                    }
                                                    ((StringBuilder)object2).append("4").append(((RusherhackImpl31)object5).string15());
                                                }
                                                catch (class_151 class_1514) {
                                                    throw CommandImpl12.a(class_1514);
                                                }
                                            }
                                            string3 = ((StringBuilder)object2).toString();
                                        }
                                        object2 = class_2561.method_43470(string3);
                                        try {
                                            try {
                                                string2 = ((RusherhackImpl31)object5).field124();
                                                if (string == null) break block35;
                                                if (string2 == null) break block36;
                                            }
                                            catch (class_151 class_1515) {
                                                throw CommandImpl12.a(class_1515);
                                            }
                                            string2 = ((RusherhackImpl31)object5).field124();
                                        }
                                        catch (class_151 class_1516) {
                                            throw CommandImpl12.a(class_1516);
                                        }
                                    }
                                    try {
                                        if (!string2.isBlank()) {
                                            ((class_5250)object2).method_27696(class_2583.field_24360.method_10958(new class_2558.class_10608(URI.create(((RusherhackImpl31)object5).field124()))));
                                        }
                                    }
                                    catch (class_151 class_1517) {
                                        throw CommandImpl12.a(class_1517);
                                    }
                                }
                                try {
                                    object4 = object2;
                                    if (!bl2) break block37;
                                    class_1242 = class_124.field_1061;
                                    break block38;
                                }
                                catch (class_151 class_1518) {
                                    throw CommandImpl12.a(class_1518);
                                }
                            }
                            class_1242 = class_124.field_1060;
                        }
                        try {
                            Object object6;
                            try {
                                object6 = ((class_5250)object4).method_27692(class_1242);
                                if (string == null) return object6;
                                if (!bl) break block39;
                            }
                            catch (class_151 class_1519) {
                                throw CommandImpl12.a(class_1519);
                            }
                            object6 = object2;
                            return object6;
                        }
                        catch (class_151 class_15110) {
                            throw CommandImpl12.a(class_15110);
                        }
                    }
                    try {
                        try {
                            try {
                                try {
                                    object3 = object5;
                                    if (string == null) break block40;
                                    if (((RusherhackImpl31)object3).field541() == null) break block41;
                                }
                                catch (class_151 class_15111) {
                                    throw CommandImpl12.a(class_15111);
                                }
                                object3 = object5;
                                if (string == null) break block40;
                            }
                            catch (class_151 class_15112) {
                                throw CommandImpl12.a(class_15112);
                            }
                            if (((RusherhackImpl31)object3).field541().isBlank()) break block41;
                        }
                        catch (class_151 class_15113) {
                            throw CommandImpl12.a(class_15113);
                        }
                        long unused0 = 0x4AC66E2A31C7BCEDL ^ l;
                        ((class_5250)object2).method_27693("\\n  Description: " + ((RusherhackImpl31)object5).field541());
                    }
                    catch (class_151 class_15114) {
                        throw CommandImpl12.a(class_15114);
                    }
                }
                object3 = object5;
            }
            try {
                try {
                    stringArray = ((RusherhackImpl31)object3).field161();
                    if (string == null) break block42;
                    if (stringArray == null) return object2;
                }
                catch (class_151 class_15115) {
                    throw CommandImpl12.a(class_15115);
                }
                stringArray = ((RusherhackImpl31)object5).field161();
            }
            catch (class_151 class_15116) {
                throw CommandImpl12.a(class_15116);
            }
        }
        try {
            if (stringArray.length <= 0) return object2;
            long unused1 = 0x6FC2189B6756B354L ^ l;
            long unused2 = 0x57EB328BFA5C89BEL ^ l;
            ((class_5250)object2).method_27693("\\n  Authors: " + (String)((Object)CommandImpl12.b("\u00d5", ", ", (Object)((RusherhackImpl31)object5).field161(), (long)-6805326466454023330L, (long)l)));
            return object2;
        }
        catch (class_151 class_15117) {
            throw CommandImpl12.a(class_15117);
        }
    }

    public CommandImpl12() {
        super("plugin", "Manage rusherhack plugins");
        long l = b ^ 0x7CE6E0EA0000L;
        CommandImpl12 c_B2AA74 = this;
        long unused0 = 0x7FFDABF6E102BDABL ^ l;
        long unused1 = 0x6399581F399FE52FL ^ l;
        String[] stringArray = new String[2];
        long unused2 = 0x4038B2A27932C86FL ^ l;
        stringArray[5 >> 3] = "plugins";
        long unused3 = 0x1EE13E0083A09C71L ^ l;
        stringArray[2 ^ 3] = "5x";
        c_B2AA74.addAliases(stringArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @CommandExecutor
    private class_2561 T() {
        Object object;
        RusherhackImpl31 c_86EDD6;
        Object object2;
        Object object3;
        int n;
        CallSite callSite;
        CallSite callSite2;
        CommandImpl12 c_B2AA74;
        long l;
        block22: {
            l = b ^ 0x672FEB7F6DC7L;
            c_B2AA74 = object2;
            CallSite callSite3 = CommandImpl12.b("\u00c1", (Object)CommandImpl12.b("\u00c1", (Object)CommandImpl12.b("\u00ff", (long)3680217407040955412L, (long)l), (long)3678351616918176843L, (long)l), (long)3679254797390024467L, (long)l);
            callSite2 = CommandImpl12.b("\u00d5", (long)3678286610637953522L, (long)l);
            CallSite callSite4 = CommandImpl12.b("\u00c1", (Object)CommandImpl12.b("\u00c1", (Object)CommandImpl12.b("\u00ff", (long)3680217407040955412L, (long)l), (long)3678351616918176843L, (long)l), (long)3678101120148394611L, (long)l);
            callSite = CommandImpl12.b("\u00d5", (Object)CommandImpl12.b("\u00d5", "x", (long)3677781685751810422L, (long)l), (long)3677724305288517033L, (long)l);
            n = 5 >> 2;
            if (CommandImpl12.b("\u00c1", (Object)callSite4, (long)3679880724126412689L, (long)l) == false) {
                long unused0 = 0x3356E499A7C8EF38L ^ l;
                Object[] objectArray = new Object[3 & 5];
                objectArray[3 >> 2] = CommandImpl12.b("\u00d5", (int)CommandImpl12.b("\u00c1", (Object)callSite4, (long)3679344890027143825L, (long)l), (long)3678161425063502561L, (long)l);
                object3 = CommandImpl12.b("\u00c1", (Object)CommandImpl12.b("\u00d5", (Object)CommandImpl12.b("\u00d5", (Object)CommandImpl12.b("\u00d5", "Core Plugins (%d): \\n", (long)3679855029763179414L, (long)l), (Object)objectArray, (long)3680079607697850071L, (long)l), (long)3677724305288517033L, (long)l), (Object)CommandImpl12.b("\u00ff", (long)3679421946104500906L, (long)l), (long)3679151889011647161L, (long)l);
                CommandImpl12.b("\u00c1", (Object)callSite, (Object)object3, (long)3678406516302281483L, (long)l);
                object2 = CommandImpl12.b("\u00c1", (Object)callSite4, (long)3677351574585103813L, (long)l);
                Object object4 = object2;
                while (CommandImpl12.b("\u00c1", (Object)object4, (long)3679206040827360698L, (long)l) != false) {
                    block20: {
                        block21: {
                            c_86EDD6 = (RusherhackImpl31)((Object)CommandImpl12.b("\u00c1", (Object)object2, (long)3677606502724591997L, (long)l));
                            try {
                                try {
                                    if (callSite2 == null) break block20;
                                    if (n != 0) break block21;
                                }
                                catch (class_151 class_1512) {
                                    throw (Throwable)CommandImpl12.b("\u00d5", (Object)class_1512, (long)3680035322376378044L, (long)l);
                                }
                                long unused1 = 0x71A2FA8BB721EAA1L ^ l;
                                CommandImpl12.b("\u00c1", (Object)callSite, (Object)CommandImpl12.b("\u00d5", ", ", (long)3677781685751810422L, (long)l), (long)3678183548340281379L, (long)l);
                            }
                            catch (class_151 class_1513) {
                                throw (Throwable)CommandImpl12.b("\u00d5", (Object)class_1513, (long)3680035322376378044L, (long)l);
                            }
                        }
                        CommandImpl12.b("\u00c1", (Object)callSite, (Object)CommandImpl12.b("\u00c1", (Object)c_B2AA74, (Object)c_86EDD6, (3 & 5) != 0, (long)3678534242844891202L, (long)l), (long)3678406516302281483L, (long)l);
                        n = 2 & 5;
                    }
                    object4 = object2;
                }
            }
            object3 = new ArrayList();
            object2 = CommandImpl12.b("\u00c1", (Object)callSite3, (long)3677351574585103813L, (long)l);
            while (CommandImpl12.b("\u00c1", (Object)object2, (long)3679206040827360698L, (long)l) != false) {
                block23: {
                    c_86EDD6 = (RusherhackImpl31)((Object)CommandImpl12.b("\u00c1", (Object)object2, (long)3677606502724591997L, (long)l));
                    try {
                        try {
                            object = CommandImpl12.b("\u00c1", (Object)callSite4, (Object)c_86EDD6, (long)3677664205129216101L, (long)l);
                            if (callSite2 == null) break block22;
                            if (callSite2 == null) break block23;
                        }
                        catch (class_151 class_1514) {
                            throw (Throwable)CommandImpl12.b("\u00d5", (Object)class_1514, (long)3680035322376378044L, (long)l);
                        }
                        if (object != 0) continue;
                    }
                    catch (class_151 class_1515) {
                        throw (Throwable)CommandImpl12.b("\u00d5", (Object)class_1515, (long)3680035322376378044L, (long)l);
                    }
                    CommandImpl12.b("\u00c1", object3, (Object)c_86EDD6, (long)3676236656246891086L, (long)l);
                }
                if (callSite2 != null) continue;
            }
            object = n;
        }
        try {
            if (object == 0) {
                CommandImpl12.b("\u00c1", (Object)callSite, (Object)CommandImpl12.b("\u00d5", "\u001e", (long)3679855029763179414L, (long)l), (long)3678183548340281379L, (long)l);
            }
        }
        catch (class_151 class_1516) {
            throw (Throwable)CommandImpl12.b("\u00d5", (Object)class_1516, (long)3680035322376378044L, (long)l);
        }
        long unused2 = 0x5DEA141C957F25D7L ^ l;
        Object[] objectArray = new Object[3 & 5];
        objectArray[2 & 5] = CommandImpl12.b("\u00d5", (int)CommandImpl12.b("\u00c1", object3, (long)3677447249692749971L, (long)l), (long)3678161425063502561L, (long)l);
        CommandImpl12.b("\u00c1", (Object)callSite, (Object)CommandImpl12.b("\u00c1", (Object)CommandImpl12.b("\u00d5", (Object)CommandImpl12.b("\u00d5", (Object)CommandImpl12.b("\u00d5", "Plugins (%d): \\n", (long)3677781685751810422L, (long)l), (Object)objectArray, (long)3680079607697850071L, (long)l), (long)3677724305288517033L, (long)l), (Object)CommandImpl12.b("\u00ff", (long)3678935315985567151L, (long)l), (long)3679151889011647161L, (long)l), (long)3678406516302281483L, (long)l);
        n = 5 >> 2;
        object2 = CommandImpl12.b("\u00c1", (Object)object3, (long)3678975528547054826L, (long)l);
        Object object5 = object2;
        while (true) {
            block24: {
                block25: {
                    if (CommandImpl12.b("\u00c1", (Object)object5, (long)3679206040827360698L, (long)l) == false) {
                        return callSite;
                    }
                    c_86EDD6 = (RusherhackImpl31)((Object)CommandImpl12.b("\u00c1", (Object)object2, (long)3677606502724591997L, (long)l));
                    try {
                        try {
                            if (callSite2 == null) break block24;
                            if (n != 0) break block25;
                        }
                        catch (class_151 class_1517) {
                            throw (Throwable)CommandImpl12.b("\u00d5", (Object)class_1517, (long)3680035322376378044L, (long)l);
                        }
                        long unused3 = 0x369C28731E475200L ^ l;
                        CommandImpl12.b("\u00c1", (Object)callSite, (Object)CommandImpl12.b("\u00d5", "i4", (long)3679855029763179414L, (long)l), (long)3678183548340281379L, (long)l);
                    }
                    catch (class_151 class_1518) {
                        throw (Throwable)CommandImpl12.b("\u00d5", (Object)class_1518, (long)3680035322376378044L, (long)l);
                    }
                }
                CommandImpl12.b("\u00c1", (Object)callSite, (Object)CommandImpl12.b("\u00c1", (Object)c_B2AA74, (Object)c_86EDD6, (boolean)((5 >> 2)) != 0, (long)3678534242844891202L, (long)l), (long)3678406516302281483L, (long)l);
                n = 3 >> 2;
            }
            object5 = object2;
        }
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    @CommandExecutor
    @CommandExecutor$Argument(value={"plugin"})
    private class_2561 field53(String string) {
        long l = b ^ 0x477E1E632476L;
        CommandImpl12 c_B2AA74 = callSite;
        CallSite callSite = CommandImpl12.b("\u00c1", (Object)CommandImpl12.b("\u00c1", (Object)CommandImpl12.b("\u00c1", (Object)CommandImpl12.b("\u00ff", (long)8837155840335998373L, (long)l), (long)8844226477902269946L, (long)l), (long)8844637488439477922L, (long)l), (long)8843296808605195380L, (long)l);
        CallSite callSite2 = CommandImpl12.b("\u00d5", (long)8843599066726846531L, (long)l);
        while (CommandImpl12.b("\u00c1", (Object)callSite, (long)8844517951351569419L, (long)l) != false) {
            RusherhackImpl31 c_86EDD6;
            CallSite callSite3 = CommandImpl12.b("\u00c1", (Object)callSite, (long)8842918958308567244L, (long)l);
            while (CommandImpl12.b("\u00c1", (Object)CommandImpl12.b("\u00c1", (Object)(c_86EDD6 = (RusherhackImpl31)((Object)callSite3)), (long)8844060305007507437L, (long)l), (Object)string, (long)8843833833039637607L, (long)l) != false) {
                callSite3 = CommandImpl12.b("\u00c1", (Object)c_B2AA74, (Object)c_86EDD6, (boolean)((3 >> 2)) != 0, (long)8844479464554172915L, (long)l);
                if (callSite2 == null) continue;
                return callSite3;
            }
        }
        long unused0 = 0x158E98FE8E8A578EL ^ l;
        return CommandImpl12.b("\u00d5", (Object)CommandImpl12.b("\u00d5", "Plugin not found.", (long)8843726773241823431L, (long)l), (long)8843036210983509016L, (long)l);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x490B;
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
                throw new RuntimeException("org/rusherhack/client/impl/CommandImpl12", exception);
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
            CommandImpl12.d[n2] = CommandImpl12.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CommandImpl12.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl12" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 49;
            case 1 -> 40;
            case 2 -> 16;
            case 3 -> 47;
            case 4 -> 28;
            case 5 -> 51;
            case 6 -> 32;
            case 7 -> 53;
            case 8 -> 29;
            case 9 -> 60;
            case 10 -> 6;
            case 11 -> 25;
            case 12 -> 26;
            case 13 -> 15;
            case 14 -> 14;
            case 15 -> 62;
            case 16 -> 24;
            case 17 -> 23;
            case 18 -> 36;
            case 19 -> 37;
            case 20 -> 59;
            case 21 -> 18;
            case 22 -> 52;
            case 23 -> 7;
            case 24 -> 33;
            case 25 -> 43;
            case 26 -> 41;
            case 27 -> 17;
            case 28 -> 42;
            case 29 -> 4;
            case 30 -> 58;
            case 31 -> 38;
            case 32 -> 27;
            case 33 -> 22;
            case 34 -> 21;
            case 35 -> 0;
            case 36 -> 3;
            case 37 -> 54;
            case 38 -> 19;
            case 39 -> 31;
            case 40 -> 10;
            case 41 -> 61;
            case 42 -> 46;
            case 43 -> 9;
            case 44 -> 5;
            case 45 -> 20;
            case 46 -> 39;
            case 47 -> 56;
            case 48 -> 11;
            case 49 -> 48;
            case 50 -> 45;
            case 51 -> 63;
            case 52 -> 35;
            case 53 -> 44;
            case 54 -> 12;
            case 55 -> 13;
            case 56 -> 50;
            case 57 -> 8;
            case 58 -> 57;
            case 59 -> 1;
            case 60 -> 30;
            case 61 -> 55;
            case 62 -> 2;
            default -> 34;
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
        CommandImpl12.i[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = h;
        h[0] = "\u001arN$Uq\u0015g\u0016\u0010)V";
        objectArray[1] = "\u0004RTT\u001f`\u000f]E\u001bbx\u001cZLR";
        objectArray[2] = "<`LY,\"<`[\u0005 -&+[\u001b 8!Z\rEt{";
        objectArray[3] = "Ig \\hUU}\"\u0000rAE~i\u0011vIC{3\\sMVyi\u00c8";
        objectArray[4] = "\u0012<\u000fsRQ\u000e&\r/HE\u001e%F>LM\u0018 \u001csAT\u0014`\u001d)IH\u000e`!)EI(:\u00011S";
        objectArray[5] = "I\u0019O\u0010>\nI\u0019XL2\u0005SRXR2\u0010T#\t\u000bkP";
        objectArray[6] = "8\u0002\u001d\u000fx$8\u0002\nSt+\"I\nMt>%8[\u0014 u";
        objectArray[7] = "$J7U%$/E&\u001aH /Y\u0012Qz=+E\"Q";
        objectArray[8] = "\fpc?y\u000eyPh0hA\u0014Th,\\\n&Il0l\nl";
        objectArray[9] = "\u0011\u0017;\u0004\u0007U\u000f\u001f!KjO\u0017\u001a(\u0006]I\u0014\u0018";
        objectArray[10] = "\"[V;\u001cS)TGt}]\"_C.";
        objectArray[11] = Boolean.TYPE;
        CommandImpl12.i[11] = "java/lang/Boolean";
        objectArray[12] = "}&{Ba?}&l\u001em0gml\u0000m%`\u001c=Y:g";
        objectArray[13] = "g6_V\u0019B{,]\n\u0003Vk/\u0016\u001b\u0007^m*LV\u0002Zx(\u0016\u0218";
        objectArray[14] = "p\u000f\u0011I\u0019[l\u0015\u0013\u0015\u0003O|\u0016X\u0004\u0007Gz\u0013\u0002I\u0002Co\u0011X\u03ef";
        objectArray[15] = "edbH-\u0018edu\u0014!\u0017\u007f/u\n!\u0002x^'Tt";
        objectArray[16] = "\u007f\u0010\f}\u0000Xt\u001f\u001d2}@g\u0018\u0014{lA|\u001d\u001ey\\";
        objectArray[17] = "1l\u0000?ui-v\u0002co}=uIrku;p\u0013?\u0458";
        objectArray[18] = ";K<!Y\u0003Nk7.HL3s$)A\u0005[";
        objectArray[19] = "Qkp)ZWMqru@C]r9dDK[wc)AONu9\u0170";
        objectArray[20] = "{I0';<{I'{73a\u0002'e7&fsu<g";
        objectArray[21] = "Qs)nC4Mi+2Y ]j`#]([o:nP1W/;)\u001f\u0004Rd#%_5|`=%";
        objectArray[22] = "5\u001f+C[q+\u00171\f<p:\f<V\u001av";
        objectArray[23] = "9Gc1;+%]am!?5^*|&,3\u001bgp$37[`1\b<%Av~**\u0015Zir(02";
        objectArray[24] = "w\u0016.z\u0000E\u00026%u\u0011\n\u007f.6r\u0018C\u0017";
        objectArray[25] = Void.TYPE;
        CommandImpl12.i[25] = "java/lang/Void";
        objectArray[26] = "\u0019\u0010>\u0016x4\u0007\u0018$Y\u00173\u0001\u00101;?2\u0007";
        objectArray[27] = "\f S@#'\u0007/B\u000fD%\u0012$BD\u007f";
        objectArray[28] = Integer.TYPE;
        CommandImpl12.i[28] = "java/lang/Integer";
        objectArray[29] = " \u0019/\u0019FKU9$\u0016W\u000447/\u001dS^@";
        objectArray[30] = "TgqP:\bMocR\u0007[Yl\u001eUvTXz{\u0016jRP\u0000.R:@Pb\u007f\u0011cI5";
        objectArray[31] = "\t9vR0mGd=00,U2z][o\u0004'bJ?6@<;0j4H9m\u000b$i\u0003[";
        objectArray[32] = "\u0000K>~D\u001a\rI?$<\u052d1N$m[QW\r-{Sj";
        objectArray[33] = "Q=&]\u0003[\u000f1=RqNY''B6^0!9EOU^& R\t0Q=&]\u0003[\u000f1=Rq";
        objectArray[34] = "Wr~0PSP}~o.M\u0003q#gB\u007fT2}1\u0015(W1?dTL\u000eu$=.\u0011\u00110s~U\u0016\u001e0,\u0000";
        objectArray[35] = "I}$\u0002Y]\u001c}i\u001e+\u0269s#(\u001cOM\u0017zl\u0007\u00167";
        objectArray[36] = "2\u001cL\u0012W0y\\IH7d\t\u001e\u0019\tS2mG]\u0012\nH0\u001bY\u0011M,i_BH7";
        objectArray[37] = "9&WG90d&\u001e@K$hg\u000eC'\u0016<#_\u0019{A9w\n_;(odSJK}8\"\rV: 8k\n$";
        objectArray[38] = "\n^\u0005@tBS\u001a\u001e\u0019\u000eKJ\u001f\u0010@ug\\\u0004\u001e^cmZ\u0019\u0014$7\u001aO\u0006\u0003@n^T_y\u00147\u001bA\u0007\u001bEtBHb";
        objectArray[39] = "iJm!0Z0\u000evxJ\\7\u0017wEw\u0003jHk!4C`\u0015\u0011x7RhN/(7P2v(y6Z*\u0012q=-\u0003P";
        objectArray[40] = "\u0000tVUW;\u0007{V\n)%Tw\u000b\u0002E\u0017\u00034UT\u0017@\u00056R\u0006[1X6\u001b\u0001)yF6[\u001bR~I6\u0004e";
        objectArray[41] = "\u0010`Ue\u00062F7\u0007wv6\u0013y\u0019\u0015H!\u0018d\u001fp\u000b=\u001ele";
        objectArray[42] = "a\u0003nnA<\"\nxfz18\u000f``\u001b<$i\"x\u001c7%\fad\u001a?_Y%4\b?=\bfm\u0001Z";
        objectArray[43] = "F\\tKo\u0000\u001cG$\u0018\u0013\u0015\u001bA)\u0016\u007f'J\u0006uN+pO\u00015\u0015i\u0014\u0016E.L\u0013I\t\u0000y\u000fhN\u0006\u0000&q";
        objectArray[44] = "'tRUsi*vS\u000f\u000b\u01b2\u0016qHFl\"p2APd\u0019";
        objectArray[45] = "v\u007fcj3^\u007f({iJ\u015f\u001f*9l.O{s}ww5";
        objectArray[46] = "l}M,$~/t[$\u001fy.zE\"c\u007f(\u0017Q\"/h\"u\u0007u}zR";
        objectArray[47] = "YyR\u00033=@q@\u0001\u000e|YlP8ldR XVk}Ef=";
        objectArray[48] = "m\"o \fJ;u=2|Hj0\u0019=\fT\u0003{fm\u000eMa*%4\u0007(";
        objectArray[49] = "=\u0017\u0010rM-0\u0015\u0011(5\u010d\f\u0012\naRfjQ\u0003wZ]";
        objectArray[50] = "B3G;Ig\u0001:Q3rz\u001d+X\\\u0010b\u0016gP2\u0017{\u0001!5";
        objectArray[51] = "\u0016#Hv:\u0002\u0002\"Ul\u0002\u0016\u001e4@zUAGf\u0014\u0016k\u0002\u00139\u001cl\u007f\u0003\u000e#";
        objectArray[52] = "2 bTS`&!\u007fNkt:7jX<#ce34\u0002`7:6N\u0016a* ";
        objectArray[53] = "\u0000E:'=P\u0019M(%\u0000\u000b\u001dO/u|\r\u001b\";u0\u001a\u0011@m\"b\ba";
        objectArray[54] = "q\n\u001f\u0016p\u001ee\u000b\u0002\fH\ny\u001d\u0017\u001a\u001f] NHv!\u001et\u0010K\f5\u001fi\n";
        objectArray[55] = "\u001bF\tbwk\u001cI\t=\tuOET5eG\u0018\u0006\nc3\u0010KCX21j_BE(\t)]\u0004\u0004,r.R\u0004[R";
        objectArray[56] = "\u0000 :y\u0016N\u0014!'c.Z\b72uy\rQdo\u0019GN\u0005:ncSO\u0018 ";
        objectArray[57] = "Y>\u0004\u0007\u0004YPi\u001c\u0004}\u01470k^\u0001\u0019HT2\u001a\u001a@2";
        objectArray[58] = "w\u0007 \t&mc]{\u001cMqz=`\u0019,krf%_1ig\u0002|\u001b*0\u001d";
        objectArray[59] = "K''l?\u0016\u0014{\"8G\u001aHv\f5&\u001a_w>Q'LB&;#!\u001fJ%E1:I_b: ?\u001dT\u001a";
        objectArray[60] = "fD\u0006g\u0003:l\u0010\tg:\u048d\r\u0018\u0003-[|}\u0015\u0001,\u0001\u0004";
        objectArray[61] = "L\u0010]\u001d\b\u0005K\u001f]Bv\u001b\u0018\u0013\u0000J\u001a)LWP\u0010L~E\u000e]\u0017\n\u000e\u001f\u0015\rDvG\nRPS\r@\u0005R\u000f-";
        objectArray[62] = "la\b\u0005rnx;S\u0010\u0019g~xY\tu\u000e?<H\u000bcjfxSR\u0019dg<^\u0004yp=gKo";
        objectArray[63] = "\u001dZ_OzBAD\u0015\bC\u0237qVA\u00149G\u001a_\u0016\f:>A\u0006\u0010\u0000&\\\u0010EI\tC\u000e\u0010\u0002\u0017\u000e3T\u000bRDr";
        objectArray[64] = "\\\"\tl6rUu\u0011oO\u01885.PpsgG(\u0003xp\u0019";
        objectArray[65] = "B\u0004W\u001e%eKSO\u001d\\\u0125+Q\r\u00188tO\bI\u0003a\u000e";
        objectArray[66] = "t\u001e/^C\u001d`\u001f2D{\t|\t'R,^%Z{>\u0012\u001dq\u0004{D\u0006\u001cl\u001e";
        objectArray[67] = "@p5\n\u0006\u0014I'-\t\u007f\u04ba)%o\f\u001b\u0005M|+\u0017B\u007f";
        objectArray[68] = "8td\\\u001akdj.\u001b#~T|{\\Zh*ms\u0010\u001c\u00179|+\u0018\\i(tg^#";
        objectArray[69] = "m\u0005\u00040qP4A\u001fi\u000bZ3C\u001d=w4m\u0005\u00040qP4A\u001fi\u000bW;\u0007\u0004/a^7@\nT2\b(]\u00020kL3\u0004x";
        objectArray[70] = "\u001bh--\u001cMFhd*nRF8p\"9\u0006\u001bn*vn\u0000\u001alw<\u001f]\u001a%p";
        objectArray[71] = "\u001c:\u0016hOQ\u0016n\u0019hv\u03a7w<ElLVI6\u0011cL";
        objectArray[72] = "\u0010l6(E>I(-q?;R\u001a.%Y9)`sqM?K10(DZ";
        objectArray[73] = "3L\u0007L\u0003\u00047W\u001bM3K^\u0010VNW\u001d:I\u0012U\u000egg\u0015\u0016VI\u0003>Q\r\u000f3";
        Object[] objectArray2 = objectArray;
        objectArray[74] = "\u0004T-S02G];[\u000b5As:Lw%:\u000ef\ty1X_%PpT";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = CommandImpl12.m(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                CommandImpl12.h[n] = clazz = Class.forName(i[n]);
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
        Field field = CommandImpl12.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = CommandImpl12.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = CommandImpl12.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandImpl12.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandImpl12.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandImpl12.g(clazz3, string2, clazz2)) != null) {
                    CommandImpl12.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandImpl12.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandImpl12.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandImpl12.n(707111998547674L, 0L);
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
        Method method = CommandImpl12.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = CommandImpl12.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = CommandImpl12.m(l, l2);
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
                clazz3 = CommandImpl12.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandImpl12.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandImpl12.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandImpl12.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandImpl12.n(707111998547674L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandImpl12.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandImpl12.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandImpl12.n(707111998547674L, 0L);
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
            if (c == '\u00ea' || c == 'P' || c == '\u00ff' || c == 'Y') {
                field = CommandImpl12.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ea' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'P' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ff' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = CommandImpl12.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = CommandImpl12.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl12" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(CommandImpl12.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CommandImpl12.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

