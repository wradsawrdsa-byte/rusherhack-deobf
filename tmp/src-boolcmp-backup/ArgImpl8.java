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
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.ArgImpl4;
import org.rusherhack.client.impl.RusherhackImpl26;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.Setting$SettingCommand;
import org.rusherhack.core.setting.Setting$ValueHolder;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.local.LocalAccess;

public final class ArgImpl8
implements IArg<Setting$ValueHolder> {
    private static final long a;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final Object[] h;
    private static final String[] i;

    @Override
    public List<String> getSuggestions(CommandProcessingSink object, CommandData$ArgumentData object2, String string) {
        block37: {
            Object object3;
            boolean bl;
            boolean bl2;
            block35: {
                block36: {
                    block32: {
                        block33: {
                            int n;
                            block30: {
                                block31: {
                                    Object object4;
                                    long l;
                                    block28: {
                                        block29: {
                                            l = a ^ 0x4F5A280ACDBDL;
                                            ArgImpl8 c_A73B74 = object3;
                                            object2 = new ArrayList();
                                            bl2 = ArgImpl4.field42();
                                            object4 = object = c_A73B74.field438((CommandProcessingSink)object);
                                            try {
                                                try {
                                                    if (!bl2) break block28;
                                                    if (object4 != null) break block29;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw ArgImpl8.a(class_1512);
                                                }
                                                return object2;
                                            }
                                            catch (class_151 class_1513) {
                                                throw ArgImpl8.a(class_1513);
                                            }
                                        }
                                        object4 = object;
                                    }
                                    try {
                                        try {
                                            bl = object4 instanceof BooleanSetting;
                                            if (!bl2) break block30;
                                            if (!bl) break block31;
                                        }
                                        catch (class_151 class_1514) {
                                            throw ArgImpl8.a(class_1514);
                                        }
                                        long unused0 = 0x4BCB5F5B34D294E5L ^ l;
                                        Object object5 = object2;
                                        object2.add(RusherhackImpl26.field571("3%22"));
                                        long unused1 = 0x43FC814D7E5A3D8EL ^ l;
                                        object5.add("false");
                                        return object5;
                                    }
                                    catch (class_151 class_1515) {
                                        throw ArgImpl8.a(class_1515);
                                    }
                                }
                                bl = object instanceof EnumSetting;
                            }
                            try {
                                if (!bl2) break block32;
                                if (bl) {
                                }
                                break block33;
                            }
                            catch (class_151 class_1516) {
                                throw ArgImpl8.a(class_1516);
                            }
                            object3 = (Enum[])((Enum)((EnumSetting)object).getValue()).getClass().getEnumConstants();
                            int n2 = ((Enum[])object3).length;
                            int n3 = n = 5 >> 3;
                            while (n3 < n2) {
                                block34: {
                                    String string2 = StringUtils.toTitleCase(((Enum)object3[n]).name());
                                    try {
                                        try {
                                            n3 = string2.toLowerCase().contains(string.toLowerCase()) ? 1 : 0;
                                            if (!bl2) continue;
                                            if (n3 != 0) {
                                            }
                                            break block34;
                                        }
                                        catch (class_151 class_1517) {
                                            throw ArgImpl8.a(class_1517);
                                        }
                                        object2.add(string2);
                                    }
                                    catch (class_151 class_1518) {
                                        throw ArgImpl8.a(class_1518);
                                    }
                                }
                                n3 = ++n;
                            }
                            break block37;
                        }
                        bl = object instanceof StringSetting;
                    }
                    try {
                        if (!bl2) break block35;
                        if (bl) {
                        }
                        break block36;
                    }
                    catch (class_151 class_1519) {
                        throw ArgImpl8.a(class_1519);
                    }
                    object3 = ((StringSetting)object).getOptions().iterator();
                    while (true) {
                        boolean bl3;
                        if (!object3.hasNext()) break block37;
                        String string3 = (String)object3.next();
                        try {
                            bl3 = string3.toLowerCase().contains(string.toLowerCase());
                            if (!bl2) continue;
                            if (!bl3) continue;
                        }
                        catch (class_151 class_15110) {
                            throw ArgImpl8.a(class_15110);
                        }
                        bl3 = object2.add(string3);
                    }
                }
                bl = object instanceof ColorSetting;
            }
            if (bl) {
                object3 = ColorUtils.COLOR_MAP.keySet().iterator();
                while (true) {
                    block38: {
                        boolean bl4;
                        if (!object3.hasNext()) break;
                        String[] stringArray = (String[])object3.next();
                        try {
                            bl4 = stringArray[2 & 5].toLowerCase().contains(string.toLowerCase());
                            if (bl2) {
                                if (!bl4) continue;
                            }
                            break block38;
                        }
                        catch (class_151 class_15111) {
                            throw ArgImpl8.a(class_15111);
                        }
                        bl4 = object2.add(stringArray[3 & 4]);
                    }
                    if (!bl2) break;
                }
            }
        }
        return object2;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Setting$ValueHolder invoke40(CommandProcessingSink object, String string) {
        Object object2;
        Object object3;
        long l;
        block63: {
            block62: {
                CallSite callSite;
                block61: {
                    CallSite callSite2;
                    block55: {
                        int n;
                        CallSite callSite3;
                        EnumSetting enumSetting;
                        block60: {
                            Object object4;
                            block59: {
                                block56: {
                                    int n2;
                                    CallSite callSite4;
                                    String string2;
                                    block54: {
                                        Object object5;
                                        block53: {
                                            Object object6;
                                            block46: {
                                                block47: {
                                                    Object object7;
                                                    block52: {
                                                        boolean bl;
                                                        block48: {
                                                            block49: {
                                                                Object object8;
                                                                block50: {
                                                                    block51: {
                                                                        l = a ^ 0x150325E8C92CL;
                                                                        ArgImpl8 c_A73B74 = object9;
                                                                        Object object9 = object;
                                                                        object = c_A73B74;
                                                                        object9 = ArgImpl8.c("c", (Object)object, (Object)object9, (long)-326670883209970973L, (long)l);
                                                                        object3 = null;
                                                                        callSite2 = ArgImpl8.c("T", (long)-327340312415246942L, (long)l);
                                                                        try {
                                                                            if (object9 == null) {
                                                                                long unused0 = 0x176C13A8934F8491L ^ l;
                                                                                throw new ArgumentException((String)((Object)ArgImpl8.c("T", "<enc:a0b8f79>", (long)-327738959291561119L, (long)l)));
                                                                            }
                                                                        }
                                                                        catch (class_151 class_1512) {
                                                                            throw (Throwable)ArgImpl8.c("T", (Object)class_1512, (long)-327067231203159548L, (long)l);
                                                                        }
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    object6 = ArgImpl8.c("c", string, (long)-326901856511398684L, (long)l);
                                                                                    if (callSite2 != false) break block46;
                                                                                    if (object6 == false) break block47;
                                                                                }
                                                                                catch (class_151 class_1513) {
                                                                                    throw (Throwable)ArgImpl8.c("T", (Object)class_1513, (long)-327067231203159548L, (long)l);
                                                                                }
                                                                                bl = object9 instanceof BooleanSetting;
                                                                                if (callSite2 != false) break block48;
                                                                            }
                                                                            catch (class_151 class_1514) {
                                                                                throw (Throwable)ArgImpl8.c("T", (Object)class_1514, (long)-327067231203159548L, (long)l);
                                                                            }
                                                                            if (!bl) break block49;
                                                                        }
                                                                        catch (class_151 class_1515) {
                                                                            throw (Throwable)ArgImpl8.c("T", (Object)class_1515, (long)-327067231203159548L, (long)l);
                                                                        }
                                                                        BooleanSetting booleanSetting = (BooleanSetting)object9;
                                                                        try {
                                                                            try {
                                                                                object8 = ArgImpl8.c("c", (Object)((Boolean)((Object)ArgImpl8.c("c", (Object)booleanSetting, (long)-328294267480106644L, (long)l))), (long)-327797990475373099L, (long)l);
                                                                                if (callSite2 != false) break block50;
                                                                                if (object8 != false) break block51;
                                                                            }
                                                                            catch (class_151 class_1516) {
                                                                                throw (Throwable)ArgImpl8.c("T", (Object)class_1516, (long)-327067231203159548L, (long)l);
                                                                            }
                                                                            object8 = 4 ^ 5;
                                                                            break block50;
                                                                        }
                                                                        catch (class_151 class_1517) {
                                                                            throw (Throwable)ArgImpl8.c("T", (Object)class_1517, (long)-327067231203159548L, (long)l);
                                                                        }
                                                                    }
                                                                    object8 = false;
                                                                }
                                                                object2 = object3 = ArgImpl8.c("T", (boolean)object8, (long)-327387007123364132L, (long)l);
                                                                break block63;
                                                            }
                                                            try {
                                                                object7 = object9;
                                                                if (callSite2 != false) break block52;
                                                                bl = object7 instanceof EnumSetting;
                                                            }
                                                            catch (class_151 class_1518) {
                                                                throw (Throwable)ArgImpl8.c("T", (Object)class_1518, (long)-327067231203159548L, (long)l);
                                                            }
                                                        }
                                                        if (!bl) {
                                                            long unused1 = 0x5CA11119532D49F1L ^ l;
                                                            throw new ArgumentException((String)((Object)ArgImpl8.c("T", "No setting value was provided", (long)-330524971700039343L, (long)l)));
                                                        }
                                                        object7 = object9;
                                                    }
                                                    EnumSetting enumSetting2 = (EnumSetting)object7;
                                                    Enum[] enumArray = (Enum[])ArgImpl8.c("c", ((Enum)((Object)ArgImpl8.c("c", (Object)enumSetting2, (long)-328294267480106644L, (long)l))).getClass(), (long)-326617107322205602L, (long)l);
                                                    reference var10_12 = ArgImpl8.c("c", (Object)((Enum)((Object)ArgImpl8.c("c", (Object)enumSetting2, (long)-328294267480106644L, (long)l))), (long)-327274228122926508L, (long)l) + (3 >> 1);
                                                    object3 = var10_12 > enumArray.length - (4 ^ 5) ? enumArray[5 >> 3] : enumArray[var10_12];
                                                    break block62;
                                                }
                                                try {
                                                    object5 = object9;
                                                    if (callSite2 != false) break block53;
                                                    object6 = object5 instanceof EnumSetting;
                                                }
                                                catch (class_151 class_1519) {
                                                    throw (Throwable)ArgImpl8.c("T", (Object)class_1519, (long)-327067231203159548L, (long)l);
                                                }
                                            }
                                            if (object6 == false) break block55;
                                            object5 = object9;
                                        }
                                        enumSetting = (EnumSetting)object5;
                                        try {
                                            try {
                                                string2 = string;
                                                callSite4 = ArgImpl8.c("T", "{", (long)-327738959291561119L, (long)l);
                                                if (callSite2 != false) break block54;
                                                if (ArgImpl8.c("c", string2, (Object)callSite4, (long)-330656964680881555L, (long)l) == false) break block55;
                                            }
                                            catch (class_151 class_15110) {
                                                throw (Throwable)ArgImpl8.c("T", (Object)class_15110, (long)-327067231203159548L, (long)l);
                                            }
                                            string2 = string;
                                            callSite4 = ArgImpl8.c("T", "\u000f", (long)-330524971700039343L, (long)l);
                                        }
                                        catch (class_151 class_15111) {
                                            throw (Throwable)ArgImpl8.c("T", (Object)class_15111, (long)-327067231203159548L, (long)l);
                                        }
                                    }
                                    callSite3 = ArgImpl8.c("c", string2, (Object)callSite4, (long)-328404157002966946L, (long)l);
                                    n = 3 ^ 3;
                                    Object object10 = n2 = 2 & 5;
                                    block40: while (true) {
                                        block58: {
                                            block57: {
                                                try {
                                                    try {
                                                        do {
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (object10 >= ((CallSite)callSite3).length) break block40;
                                                                        object4 = ArgImpl8.c("c", (Object)ArgImpl8.c("c", (Object)((Enum)((Object)ArgImpl8.c("c", (Object)enumSetting, (long)-328294267480106644L, (long)l))), (long)-330485079383354559L, (long)l), (Object)callSite3[var10_14], (long)-328554314503131529L, (long)l);
                                                                        if (callSite2 != false) break block56;
                                                                    }
                                                                    catch (class_151 class_15112) {
                                                                        throw (Throwable)ArgImpl8.c("T", (Object)class_15112, (long)-327067231203159548L, (long)l);
                                                                    }
                                                                    if (callSite2 != false) break block56;
                                                                }
                                                                catch (class_151 class_15113) {
                                                                    throw (Throwable)ArgImpl8.c("T", (Object)class_15113, (long)-327067231203159548L, (long)l);
                                                                }
                                                                if (object4 != 0) break block57;
                                                            }
                                                            catch (class_151 class_15114) {
                                                                throw (Throwable)ArgImpl8.c("T", (Object)class_15114, (long)-327067231203159548L, (long)l);
                                                            }
                                                            object10 = ArgImpl8.c("c", (Object)ArgImpl8.c("c", (Object)enumSetting, (long)-328253851307793267L, (long)l), (Object)callSite3[var10_14], (long)-328554314503131529L, (long)l);
                                                        } while (callSite2 != false);
                                                    }
                                                    catch (class_151 class_15115) {
                                                        throw (Throwable)ArgImpl8.c("T", (Object)class_15115, (long)-327067231203159548L, (long)l);
                                                    }
                                                    if (object10 == 0) break block58;
                                                }
                                                catch (class_151 class_15116) {
                                                    throw (Throwable)ArgImpl8.c("T", (Object)class_15116, (long)-327067231203159548L, (long)l);
                                                }
                                            }
                                            object4 = n = var10_14 + (3 & 5);
                                            break block56;
                                        }
                                        object10 = ++var10_14;
                                    }
                                    object4 = n;
                                }
                                try {
                                    int n3;
                                    try {
                                        n3 = ((CallSite)callSite3).length;
                                        if (callSite2 != false) break block59;
                                        if (object4 < n3) break block60;
                                    }
                                    catch (class_151 class_15117) {
                                        throw (Throwable)ArgImpl8.c("T", (Object)class_15117, (long)-327067231203159548L, (long)l);
                                    }
                                    object4 = 5 >> 3;
                                    n3 = 1;
                                }
                                catch (class_151 class_15118) {
                                    throw (Throwable)ArgImpl8.c("T", (Object)class_15118, (long)-327067231203159548L, (long)l);
                                }
                            }
                            n = object4;
                        }
                        object3 = enumSetting.parseValue(callSite3[n], (5 >> 3));
                    }
                    try {
                        try {
                            callSite = object3;
                            if (callSite2 != false) break block61;
                            if (callSite != null) break block62;
                        }
                        catch (class_151 class_15119) {
                            throw (Throwable)ArgImpl8.c("T", (Object)class_15119, (long)-327067231203159548L, (long)l);
                        }
                        callSite = object9.parseValue(string, (3 >> 2));
                    }
                    catch (class_151 class_15120) {
                        throw (Throwable)ArgImpl8.c("T", (Object)class_15120, (long)-327067231203159548L, (long)l);
                    }
                }
                object3 = callSite;
            }
            object2 = object3;
        }
        try {
            if (object2 != null) {
                return new Setting$ValueHolder((Setting<?>)object9, object3);
            }
        }
        catch (class_151 class_15121) {
            throw (Throwable)ArgImpl8.c("T", (Object)class_15121, (long)-327067231203159548L, (long)l);
        }
        long unused3 = 0x62098333B23FCF83L ^ l;
        unused3 = 0x238CAE7C376D6C31L ^ l;
        throw new ArgumentException("Failed to set " + (String)((Object)object9.getName()) + " to " + string);
    }

    private Setting<?> field438(CommandProcessingSink commandProcessingSink) {
        Setting setting;
        block9: {
            AbstractCommand abstractCommand;
            Object object;
            block8: {
                Object object2;
                long l = a ^ 0x3FC68D5CEB3AL;
                ArgImpl8 c_A73B74 = object;
                setting = null;
                object = commandProcessingSink.getCurrentEntry().getParsedArguments().values().iterator();
                boolean bl = ArgImpl4.field42();
                while (true) {
                    Object e;
                    block7: {
                        if (!object.hasNext()) break;
                        e = object.next();
                        try {
                            if (!bl) break block7;
                            if (!(e instanceof Setting)) continue;
                        }
                        catch (class_151 class_1512) {
                            throw ArgImpl8.a(class_1512);
                        }
                        e = object2;
                    }
                    setting = (Setting)e;
                    if (!bl) break;
                }
                object2 = commandProcessingSink.getCommandData().getCommand();
                abstractCommand = object2;
                try {
                    try {
                        if (!bl) break block8;
                        if (!(abstractCommand instanceof Setting$SettingCommand)) break block9;
                    }
                    catch (class_151 class_1513) {
                        throw ArgImpl8.a(class_1513);
                    }
                    abstractCommand = object2;
                }
                catch (class_151 class_1514) {
                    throw ArgImpl8.a(class_1514);
                }
            }
            object = (Setting$SettingCommand)abstractCommand;
            return ((Setting$SettingCommand)object).getSetting();
        }
        return setting;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1E37;
        if (d[n2] == null) {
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
                throw new RuntimeException("org/rusherhack/client/impl/ArgImpl8", exception);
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
            ArgImpl8.d[n2] = ArgImpl8.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ArgImpl8.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ArgImpl8" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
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
            case 0 -> 33;
            case 1 -> 49;
            case 2 -> 50;
            case 3 -> 35;
            case 4 -> 1;
            case 5 -> 6;
            case 6 -> 26;
            case 7 -> 58;
            case 8 -> 7;
            case 9 -> 30;
            case 10 -> 40;
            case 11 -> 54;
            case 12 -> 25;
            case 13 -> 22;
            case 14 -> 28;
            case 15 -> 41;
            case 16 -> 47;
            case 17 -> 11;
            case 18 -> 32;
            case 19 -> 9;
            case 20 -> 5;
            case 21 -> 0;
            case 22 -> 45;
            case 23 -> 55;
            case 24 -> 27;
            case 25 -> 34;
            case 26 -> 56;
            case 27 -> 20;
            case 28 -> 43;
            case 29 -> 63;
            case 30 -> 60;
            case 31 -> 15;
            case 32 -> 44;
            case 33 -> 23;
            case 34 -> 31;
            case 35 -> 21;
            case 36 -> 52;
            case 37 -> 3;
            case 38 -> 48;
            case 39 -> 42;
            case 40 -> 39;
            case 41 -> 12;
            case 42 -> 2;
            case 43 -> 10;
            case 44 -> 46;
            case 45 -> 57;
            case 46 -> 59;
            case 47 -> 19;
            case 48 -> 37;
            case 49 -> 16;
            case 50 -> 29;
            case 51 -> 38;
            case 52 -> 8;
            case 53 -> 17;
            case 54 -> 14;
            case 55 -> 4;
            case 56 -> 36;
            case 57 -> 18;
            case 58 -> 51;
            case 59 -> 13;
            case 60 -> 24;
            case 61 -> 53;
            case 62 -> 61;
            default -> 62;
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
        ArgImpl8.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = h;
        h[0] = "\u0003e52\u0014E\bj$}i]\u001bm-4";
        objectArray[1] = "\u0019)\u0003\u0010Rhl\t\b\u001fC'\u0011\u0011\u001b\u0018Jny";
        objectArray[2] = "x\u0011H(~ed\u000bJtdqt\b\u0001ecbrM\\cxd~\rH(_uc\u0017Fhk";
        objectArray[3] = ")+5h>k\"$$'_e)/ }";
        objectArray[4] = "DN\u001fL8\u0007XT\u001d\u0010\"\u0013HWV\u0001%\u0000N\u0012\u000b\u0007>\u0006BR\u001fL\u000f\u001c^Q+\u0007>\u0006BR\u001f";
        objectArray[5] = "TNkfZ\r_Az)6\u000eQCxf\u001a";
        objectArray[6] = Boolean.TYPE;
        ArgImpl8.i[6] = "java/lang/Boolean";
        objectArray[7] = "vX\u001b\u0013\u001e\u000ejB\u0019O\u0004\u001azAR^\u0000\u0012|D\b\u0013\u0005\u0016iFR\u01a8";
        objectArray[8] = "C+)\u0012\u0018~_1+N\u0002jO2`_\u0005yIw-S\u0007fM7*\u0012\u001ayC:+O\u0019bB>`\u007f\u0005fA8 X:yC:+O\u0019bB>\u001dU\u0004`";
        objectArray[9] = "G\u0005\u000eUK\u001bL\n\u001f\u001a&\u001bL\u0017\u000b";
        objectArray[10] = "0W;#luEw0,}:$y;'y`P";
        objectArray[11] = "\u007f^\u0004F?\u000e\u007f^\u0013\u001a3\u0001e\u0015\u0013\u00043\u0014bdA]c";
        objectArray[12] = "w\ra_~pk\u0017c\u0003dd{\u0014(\u0012`l}\u0011r_ehh\u0013(\u00b0";
        objectArray[13] = "MCW\u0017 \u0017FLFXM\u0013FPr\u0013\u007f\u000eBLB\u0013";
        objectArray[14] = "F\u000ff\u0012&MZ\u0015dN<YJ\u0016/_;JLSoS QO\u0014b] QF\u0013/H-HLSOS QO\u0014b] QF\u0013";
        objectArray[15] = "\u00180- Tq\u0013?<o?s\u0007<";
        objectArray[16] = "7\r\u000b\r^=+\u0017\tQD);\u0014B@@!=\u0011\u0018\rE%(\u0013B\u0487";
        objectArray[17] = Integer.TYPE;
        ArgImpl8.i[17] = "java/lang/Integer";
        objectArray[18] = "G\u0011fqg$[\u000bd-}0K\b/<z#MMb0x<I\reqe#G\u0000d,f8F\u0004/\u001cz<E\u0002o;E#G\u0000d,f8F\u0004R6{:\f.d+}>L3s0v4[\u0010n-";
        objectArray[19] = "cMB\u0016mr}EXY\u000fngGQ\u0013\u000bfzDy\u00163";
        objectArray[20] = "V\bh\u001cE\rH\u0000rS(\u0017P\u0005{\u001e\u001f\u0011S\u0007";
        objectArray[21] = "%X\u0002Wm\u0011;P\u0018\u0018\n\u0010*K\u0015B,\u0016";
        objectArray[22] = "Jc\u0015\u0018.\u0006Vy\u0017D4\u0012Fz\\U3\u0001@?\u0011Y1\u001eD\u007f\u0016\u0018\u001f\u001cH|\u0013X87De\u0013";
        objectArray[23] = "cO\u0016#\u0001m\u007fU\u0014\u007f\u001byoV_n\u001cji\u0013\u0002h\u0007leS\u0016# }xI\u0018c\u0014<_X\u0005y\u001avk~\u001e`\u001eybY";
        objectArray[24] = "CH@\u000ec!_RBRy5OQ\tC~&I\u0014DO|9MTC\u000eP6_NUAr oUJMp:H";
        objectArray[25] = "Y,x\u00000FE6z\\*RU51M-ASpjZ+_Ep\\A.\\D\u000bkG.@";
        objectArray[26] = "\u0002\n\u000fe'n\u001c\u0002\u0015*Az\u001b\u00034ey";
        objectArray[27] = "a]\u0002\u0017TB\u007fU\u0018X6^xH";
        objectArray[28] = "}\u0015f0Pnc\u001d|\u007f2ry\u001fu56zd\u001cC4\n";
        objectArray[29] = "?/f\u000b?\u000f#5dW%\u001b36/F\"\b5stQ$\u0016#sRQ?\u0013>:TQ$\u0016#";
        objectArray[30] = "\u001c\u001fm\u00180J\u0002\u0017wWMZ\u0002";
        objectArray[31] = "u&\u001b\u0002I8i<\u0019^S,y?ROT?\u007fz\u000fIO9s:\u001b\u0002h9h=\u0012Kh(n \u0015B\\";
        objectArray[32] = "FlGoS[ZvE3IOJu\u000e\"N\\L0S$UZ@pGorK]jI/F\n\u007f\u007fL4DfFrD$S";
        objectArray[33] = "\n\u001fVry\u0004[D79k\u0010W\u00027~r\u0015\u0006\u0014G/)tF\u001cI-a\u0017\b\u0007\u000eB";
        objectArray[34] = "t\r#\u0013t\u001e.V|\u0006\u0012\f \u0016F\u0004v\u001e j\"\rm\u00072\u0001\u007f\fiRM";
        objectArray[35] = "\tG\u0018\u0015u\u0005\tCLA\nP_Q>\u001bqGVD\u0003$c[O@rFk^\u0002G\u0002\u00170?";
        objectArray[36] = "*Fd\u000e3+3\u0018|GJz4N}\u00176|2#j\u000e.&rDm\u000e3$H";
        objectArray[37] = "Wff)5J_lv-D\u0005Rar ?{V:?px\u001e\u0007ic D";
        objectArray[38] = "KWN\u001bi\u0017\u001a\f/Fz\u001a\u001eRTjl\u0001\u0010LB`j\u001c\u001a6\u0013JbW\u001dFB\u0011\u0003[\u0019N\u0015W\u007fY\u0016U\u0010+";
        objectArray[39] = "\n0;tg!\r0&v] \n0#Ig&\u0018$ \":'\u001cq_";
        objectArray[40] = "agSAf\t#%UV\u001b\u00142'}A~\u001e6=Zjr\u00076[X\u0017a@c`T[{\u0001_";
        objectArray[41] = "fcPoqM,|\u0006?\u0018\u001d:x\u000enq\u0011\u0003v\u000e~uwaq\u00129d\u000bc~\t<\u0018";
        objectArray[42] = "}'=\u000f+|*/7UU\u04ebMa$Tew=0\u007f5i|,m/E8'M";
        objectArray[43] = "l\b:B\u0011\u0006=[f\u0012-\u0002}Zp\u0016Q\u0004{7g\u000fI^;P`\u000fT\\\u0001";
        objectArray[44] = "jz`u0c?phyHmhgAd4~d}u\tqe>e|t+>ap\u001a";
        objectArray[45] = "q59P+\u0003v5$R\u0011\u0004u>\u001b\u0000a\u0018\u001cy3\u0015+\u0018`{<\u000e.d";
        objectArray[46] = "#\u001c\u0019\u0013wp5\u0010_\f\u001e|;\u001c\u001a\u0018bz=q\r\u0001z }\u0016\n\u0001g\"G";
        objectArray[47] = "6dS\u0018{.;zP\u001b\u0015|:wi\u001ai\u001f3kK\u0015|r%g\r\n\u0015";
        objectArray[48] = "\u001dpQ0YS\b$\u00199)\u0113w'\u0006$\u0013K\u000b%\t?\u00167";
        objectArray[49] = "f\u001ev\"\u0006->\bi-kqu\u001cn;\u0002r\u000f\u001b4e\u001bgdA`>S\u0016";
        objectArray[50] = "\u0002ctDYs\u0015=6Oaa\u0003'UT\u001bu\u00037DG\u000es\u000b6kA\u001a\u000e\u00028dY\u0010?\n2t]a";
        objectArray[51] = "?p1\u0019\u001a0>t(Mv\u001e\u0018J\u0016)!\u0010\u0016VQ\u0012\u001440``\u001f\n73";
        objectArray[52] = ":[\u00024l9x\u0019\u0004#\u0011$i\u001b,.k1i\u0001\u001b\u001ew7~\u0016g?)2}_\u001a(wpvg";
        objectArray[53] = "9*>\u001f$Ttta\u0000\u001c\u0272\u0004tb\u001e{\u0016v6 \u0018lk8+?Kv\u001bip^\u001ew\u001a?q9\u0001c\u000bnJ";
        objectArray[54] = "#j\u00153c\u0007~i\u00164\u0011\u0011-<w5q\u0007%/\u001chp\u0003pPKaiB=,InrGA";
        objectArray[55] = "\u0000o\r9K&Jp[i\"bRwJ8er;/Y-\u0018`G-V6\u001d\u001c\u0000o\r9K&Jp[i\"";
        objectArray[56] = "s2UFo\u0018)i\nS\t\n')(Ql\bJi\u000fY9\u000f:8T8";
        objectArray[57] = "e@W9fZ(\u001e\b&^\u0476X\u001e\u000b89\u0018*\\I>.eaG\f#8\u0018;\u001cS6^";
        objectArray[58] = "wy\u001aY\tP }\f\bhB$j*Q\u0015H\u0002q\u0001L\u0014D/j\u001c7WH\"g\u001f]V\u0015'|g";
        objectArray[59] = "\t\u0019?;\u000f?XB^w\u0002\u000bR\u00073q.&N\u0015^7\u0004.\u0005\u0012.f_O";
        objectArray[60] = "`Y@\"\tS-\u0007\u001f=1\u0005]\t\u001b9_\u0010;ZJ\u007fNlm\u0002_(M\n>S\u001991";
        objectArray[61] = "H\u0014?A]#\u0012O`T;&\u0018\t\u007fRe7\u0015\u000ei?\u0007?\u0010CnOVdqOjG\u0001\"\rMe\\\u0004^K\u0013{[D5\u0016\u0012\u007f\u000e;";
        objectArray[62] = "\u0015$HnOcD\u007f)?^^L=U/%/G=\u0013\"Y-H&\u0016^";
        objectArray[63] = "V$o?C\u0019Cp'63\u0090<s8+\t\u0001@q70\f}";
        objectArray[64] = "\u0000Lnd#y\tJzxZ{\u0004qt\u007f>j(DnnZ;\u0002L%i*jY-)b;7\t]x9Z";
        objectArray[65] = "TI}a\u0015\u0011\u0005\u0012\u001c:\u0018\u0007\u0014A}7\u0004aY\u0011v5\u000e\u0001\nFxo\u007f]\u0006P&-\u0003_\tK#Q";
        objectArray[66] = "_\u0014X\u0002\u0007a\u0015[\u0000X=-nX[\u0002\rk\u001e\t\u0000c\u0001`\u000fTP\u0013P;n";
        objectArray[67] = "l\u001e*|Z\u00144\b5s7Il\u0015>\u0003\u000bNd@9sZ\u0015\u0005";
        objectArray[68] = "K`\u001aY+KG,\u0000\u0018\u0017\u001fH-+\u0005r\u0015L7\fbx\tUm\u0011[kKYk`";
        objectArray[69] = "SfX(0a^%I3UjZdc-)dP~_U7`Th]e.>L!$";
        Object[] objectArray2 = objectArray;
        objectArray[70] = "h\u007fB\u0013\u0007[h{\u0016Gx\u0019:oS\u0011&\b7hE|D\u00002%B\f\u0015[S)F\u0004B\u001d/+I\u001fGa:{Q\u0003\u0015ZbmN\fx";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ArgImpl8.e(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                ArgImpl8.h[n] = clazz = Class.forName(i[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = ArgImpl8.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ArgImpl8.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = ArgImpl8.e(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = ArgImpl8.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ArgImpl8.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ArgImpl8.c(clazz3, string2, clazz2)) != null) {
                    ArgImpl8.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ArgImpl8.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ArgImpl8.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ArgImpl8.f(253634103660825L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ArgImpl8.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ArgImpl8.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = ArgImpl8.e(l, l2);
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
                clazz3 = ArgImpl8.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ArgImpl8.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ArgImpl8.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        ArgImpl8.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ArgImpl8.f(253634103660825L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ArgImpl8.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ArgImpl8.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ArgImpl8.f(253634103660825L, 0L);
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

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'i' || c == 'p' || c == 'K' || c == '\u00c5') {
                field = ArgImpl8.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'i' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'p' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'K' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ArgImpl8.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'c' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'T' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ArgImpl8.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ArgImpl8" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ArgImpl8.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ArgImpl8.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T add(Object... args) {
        return null;
    }
    private static <T> T c(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

