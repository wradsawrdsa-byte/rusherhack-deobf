/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.dispatch;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.CommandManager;
import org.rusherhack.core.command.ICommandSource;
import org.rusherhack.core.command.dispatch.ICommandDispatcher;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.core.command.exceptions.UnknownCommandException;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class StringCommandDispatcher
implements ICommandDispatcher<String> {
    public final CommandManager commandManager;
    private static String field321;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    /*
     * Loose catch block
     */
    @Override
    public String dispatch(ICommandSource object, String object2) {
        String string;
        CallSite callSite;
        long l;
        block24: {
            boolean bl;
            block22: {
                CallSite callSite2;
                CallSite callSite3;
                block23: {
                    Object object3;
                    Object object4;
                    block20: {
                        block21: {
                            l = a ^ 0x6851DE2A2AE1L;
                            callSite = StringCommandDispatcher.b("B", (long)-9075166991343041546L, (long)l);
                            StringCommandDispatcher stringCommandDispatcher = object4;
                            object4 = object2;
                            object2 = stringCommandDispatcher;
                            try {
                                if (StringCommandDispatcher.b("p", (Object)object4, (long)-9076207646407001894L, (long)l) != false) {
                                    long unused0 = 0x126EA150107273C7L ^ l;
                                    throw new UnknownCommandException((String)((Object)StringCommandDispatcher.b("B", "Empty command", (long)-9076975327160617407L, (long)l)));
                                }
                            }
                            catch (InvocationTargetException invocationTargetException) {
                                throw StringCommandDispatcher.b("B", (Object)invocationTargetException, (long)-9072880898804152886L, (long)l);
                            }
                            callSite3 = StringCommandDispatcher.b("p", (Object)StringCommandDispatcher.b("p", (Object)StringCommandDispatcher.b("H", (Object)object2, (long)-9076395326891628083L, (long)l), (long)-9074461243023423002L, (long)l), (Object)StringCommandDispatcher.b("H", (Object)object2, (long)-9076395326891628083L, (long)l), (Object)object4, (long)-9076082640069318995L, (long)l);
                            try {
                                if (StringCommandDispatcher.b("p", (Object)object, (Object)StringCommandDispatcher.b("p", (Object)callSite3, (long)-9075252789005002344L, (long)l), (long)-9075037361520183277L, (long)l) == false) {
                                    long unused1 = 0x3123696811ADCBCAL ^ l;
                                    throw new ValidationException((String)((Object)StringCommandDispatcher.b("B", "<enc:2a4ff62>", (long)-9073400934408262448L, (long)l)));
                                }
                            }
                            catch (InvocationTargetException invocationTargetException) {
                                throw StringCommandDispatcher.b("B", (Object)invocationTargetException, (long)-9072880898804152886L, (long)l);
                            }
                            object3 = object = StringCommandDispatcher.b("p", (Object)callSite3, (3 ^ 3) != 0, (long)-9075968203330666721L, (long)l);
                            if (callSite != null) break block20;
                            try {
                                block27: {
                                    if (object3 != null) break block21;
                                    break block27;
                                    try {} catch (InvocationTargetException invocationTargetException) {
                                        throw StringCommandDispatcher.b("B", (Object)invocationTargetException, (long)-9072880898804152886L, (long)l);
                                    }
                                }
                                long unused2 = 0x4F173C1724220530L ^ l;
                                throw new UnknownCommandException("Unknown command: " + (String)object4);
                            }
                            catch (InvocationTargetException invocationTargetException) {
                                throw StringCommandDispatcher.b("B", (Object)invocationTargetException, (long)-9072880898804152886L, (long)l);
                            }
                        }
                        object3 = object;
                    }
                    object = StringCommandDispatcher.b("p", (Object)object3, (long)-9076135591399074404L, (long)l);
                    object4 = StringCommandDispatcher.b("p", (Object)StringCommandDispatcher.b("p", (Object)object3, (long)-9074373521739389081L, (long)l), (long)-9074717120337605919L, (long)l);
                    callSite3 = StringCommandDispatcher.b("p", (Object)object3, (long)-9076723269222286076L, (long)l);
                    try {
                        callSite2 = StringCommandDispatcher.b("p", (Object)object4, (long)-9073451128215577150L, (long)l);
                        if (callSite != null) break block22;
                        if (StringCommandDispatcher.b("p", (Object)callSite2, String.class, (long)-9075333069072126400L, (long)l) == false) break block23;
                    }
                    catch (InvocationTargetException invocationTargetException) {
                        throw StringCommandDispatcher.b("B", (Object)invocationTargetException, (long)-9072880898804152886L, (long)l);
                    }
                    return (String)((Object)StringCommandDispatcher.b("p", (Object)object4, (Object)StringCommandDispatcher.b("p", (Object)object, (long)-9074608698498024447L, (long)l), (Object)StringCommandDispatcher.b("p", (Object)StringCommandDispatcher.b("p", (Object)callSite3, (long)-9076611203300577563L, (long)l), (long)-9072969094351996535L, (long)l), (long)-9075430713942579382L, (long)l));
                }
                callSite2 = StringCommandDispatcher.b("p", (Object)object4, (Object)StringCommandDispatcher.b("p", (Object)object, (long)-9074608698498024447L, (long)l), (Object)StringCommandDispatcher.b("p", (Object)StringCommandDispatcher.b("p", (Object)callSite3, (long)-9076611203300577563L, (long)l), (long)-9072969094351996535L, (long)l), (long)-9075430713942579382L, (long)l);
            }
            string = null;
            if (callSite == null) break block24;
            try {
                bl = StringCommandDispatcher.b("B", (long)-9076471212772739820L, (long)l) == false;
            }
            catch (InvocationTargetException invocationTargetException) {
                throw StringCommandDispatcher.b("B", (Object)invocationTargetException, (long)-9072880898804152886L, (long)l);
            }
            StringCommandDispatcher.b("B", (boolean)bl, (long)-9074783652282820154L, (long)l);
        }
        return string;
        try {} catch (IllegalAccessException | InvocationTargetException reflectiveOperationException) {
            block26: {
                Object object5;
                block25: {
                    object5 = object4 = StringCommandDispatcher.b("p", (Object)reflectiveOperationException, (long)-9074538877833163199L, (long)l);
                    try {
                        try {
                            if (callSite != null) break block25;
                            if (!(object5 instanceof CommandException)) break block26;
                        }
                        catch (InvocationTargetException invocationTargetException) {
                            throw StringCommandDispatcher.b("B", (Object)invocationTargetException, (long)-9072880898804152886L, (long)l);
                        }
                        object5 = object4;
                    }
                    catch (InvocationTargetException invocationTargetException) {
                        throw StringCommandDispatcher.b("B", (Object)invocationTargetException, (long)-9072880898804152886L, (long)l);
                    }
                }
                throw (CommandException)object5;
            }
            long unused3 = 0x18F90BBC1A7AD0C9L ^ l;
            throw new DispatchException((String)((Object)StringCommandDispatcher.b("B", "Failed to dispatch command", (long)-9076975327160617407L, (long)l)), reflectiveOperationException);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String execute(ICommandSource iCommandSource, String string) {
        long l = a ^ 0x4003758E4796L;
        CallSite callSite = StringCommandDispatcher.b("B", (long)-1190727221803635071L, (long)l);
        StringCommandDispatcher stringCommandDispatcher = this;
        try {
            return StringCommandDispatcher.b("p", (Object)stringCommandDispatcher, (Object)iCommandSource, (Object)string, (long)-1191106551717872449L, (long)l);
        }
        catch (UnknownCommandException unknownCommandException) {
            long unused1 = 0x35A1E1F196804971L ^ l;
            unused1 = 0x4BCD9F1697EC34C6L ^ l;
            return (String)((Object)StringCommandDispatcher.b("p", (Object)unknownCommandException, (long)-1190598021132799426L, (long)l)) + " (Type " + (String)((Object)StringCommandDispatcher.b("p", (Object)StringCommandDispatcher.b("H", (Object)stringCommandDispatcher, (long)-1189791585588509510L, (long)l), (long)-1191049044840020697L, (long)l)) + "help for a list of commands)";
        }
        catch (ValidationException validationException) {
            return StringCommandDispatcher.b("p", (Object)validationException, (long)-1195850003726279459L, (long)l);
        }
        catch (CommandException commandException) {
            Object object;
            Object object2;
            CallSite callSite2;
            StringBuilder stringBuilder;
            block37: {
                reference v5;
                CallSite callSite3;
                block35: {
                    Object object3;
                    block33: {
                        block34: {
                            CallSite callSite4;
                            block31: {
                                stringBuilder = new StringBuilder((String)((Object)StringCommandDispatcher.b("p", (Object)commandException, (long)-1189114887753376006L, (long)l)));
                                callSite4 = callSite2 = StringCommandDispatcher.b("p", (Object)commandException, (long)-1197182762726384651L, (long)l);
                                try {
                                    try {
                                        if (callSite != null) break block31;
                                        if (callSite4 == null) {
                                            return StringCommandDispatcher.b("p", (Object)stringBuilder, (long)-1197856222223198502L, (long)l);
                                        }
                                    }
                                    catch (UnknownCommandException unknownCommandException) {
                                        throw StringCommandDispatcher.b("B", (Object)unknownCommandException, (long)-1197519112981550915L, (long)l);
                                    }
                                }
                                catch (UnknownCommandException unknownCommandException) {
                                    throw StringCommandDispatcher.b("B", (Object)unknownCommandException, (long)-1197519112981550915L, (long)l);
                                }
                                callSite4 = callSite2;
                            }
                            callSite3 = StringCommandDispatcher.b("B", (Object)StringCommandDispatcher.b("p", (Object)callSite4, (long)-1197706281326003091L, (long)l), (2 & 5) != 0, (long)-1197067961786845078L, (long)l);
                            object3 = this = StringCommandDispatcher.b("p", (Object)callSite4, (long)-1197421333313900514L, (long)l);
                            try {
                                try {
                                    if (callSite != null) break block33;
                                    if (object3 != null) break block34;
                                }
                                catch (UnknownCommandException unknownCommandException) {
                                    throw StringCommandDispatcher.b("B", (Object)unknownCommandException, (long)-1197519112981550915L, (long)l);
                                }
                                v5 = StringCommandDispatcher.b("p", (Object)callSite3, (long)-1190788945390321358L, (long)l);
                                break block35;
                            }
                            catch (UnknownCommandException unknownCommandException) {
                                throw StringCommandDispatcher.b("B", (Object)unknownCommandException, (long)-1197519112981550915L, (long)l);
                            }
                        }
                        object3 = this;
                    }
                    v5 = StringCommandDispatcher.b("p", (Object)object3, (long)-1197037350319942813L, (long)l) + StringCommandDispatcher.b("p", (Object)StringCommandDispatcher.b("p", (Object)this, (long)-1189008378152539955L, (long)l), (long)-1197955395035405411L, (long)l) + (3 & 5);
                }
                reference var10_16 = v5;
                long unused2 = 0x10B800E51BC5B0D0L ^ l;
                StringCommandDispatcher.b("p", (Object)stringBuilder, (Object)StringCommandDispatcher.b("B", "\\n\\nINPUT: ", (long)-1189175312575931594L, (long)l), (long)-1197747886741363985L, (long)l);
                int n = 3 & 4;
                int n2 = n;
                while (n2 <= var10_16) {
                    block39: {
                        Object object4;
                        block36: {
                            long unused3 = 0x5C6742CCD325AFB6L ^ l;
                            object4 = StringCommandDispatcher.b("B", "<enc:68e5b609>", (long)-1196860467914374745L, (long)l);
                            try {
                                object4 = (String)((Object)StringCommandDispatcher.b("p", (Object)callSite3, (int)n, (long)-1189701487560686628L, (long)l));
                            }
                            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                                object2 = n;
                                break block36;
                            }
                            try {
                                object2 = n;
                                if (callSite != null) break block37;
                            }
                            catch (UnknownCommandException unknownCommandException) {
                                throw StringCommandDispatcher.b("B", (Object)unknownCommandException, (long)-1197519112981550915L, (long)l);
                            }
                        }
                        try {
                            block38: {
                                try {
                                    if (object2 != var10_16) break block38;
                                    long unused5 = 0x1BB8862D59B00F9CL ^ l;
                                    unused5 = 0x280C203C09AB4307L ^ l;
                                    StringCommandDispatcher.b("p", (Object)StringCommandDispatcher.b("p", (Object)StringCommandDispatcher.b("p", (Object)stringBuilder, (Object)StringCommandDispatcher.b("B", "QwOwQ", (long)-1189175312575931594L, (long)l), (long)-1197747886741363985L, (long)l), (Object)object4, (long)-1197747886741363985L, (long)l), (Object)StringCommandDispatcher.b("B", "w{k{w", (long)-1196860467914374745L, (long)l), (long)-1197747886741363985L, (long)l);
                                    if (callSite == null) break block39;
                                }
                                catch (UnknownCommandException unknownCommandException) {
                                    throw StringCommandDispatcher.b("B", (Object)unknownCommandException, (long)-1197519112981550915L, (long)l);
                                }
                            }
                            StringCommandDispatcher.b("p", (Object)StringCommandDispatcher.b("p", (Object)stringBuilder, (Object)object4, (long)-1197747886741363985L, (long)l), (Object)StringCommandDispatcher.b("B", "Q", (long)-1189175312575931594L, (long)l), (long)-1197747886741363985L, (long)l);
                        }
                        catch (UnknownCommandException unknownCommandException) {
                            throw StringCommandDispatcher.b("B", (Object)unknownCommandException, (long)-1197519112981550915L, (long)l);
                        }
                    }
                    n2 = ++n;
                }
                object2 = StringCommandDispatcher.b("p", (Object)commandException, (long)-1191134147422213670L, (long)l);
            }
            if (object2 != false) {
                long unused6 = 0x1C10A08557A232D1L ^ l;
                StringCommandDispatcher.b("p", (Object)stringBuilder, (Object)StringCommandDispatcher.b("B", "M]", (long)-1196860467914374745L, (long)l), (long)-1197747886741363985L, (long)l);
                long unused7 = 0x2FA06442DA3A5627L ^ l;
                StringCommandDispatcher.b("p", (Object)stringBuilder, (Object)StringCommandDispatcher.b("B", "USAGE:    ", (long)-1189175312575931594L, (long)l), (long)-1197747886741363985L, (long)l);
                boolean bl = 3 & 5;
                CallSite callSite5 = StringCommandDispatcher.b("B", (Object)StringCommandDispatcher.b("p", (Object)callSite2, (long)-1190900863239998225L, (long)l), (boolean)bl, (boolean)bl, (long)-1189345018536779855L, (long)l);
                int n = 3 >> 2;
                int n3 = n;
                while (true) {
                    Object object5;
                    block40: {
                        try {
                            if (n3 >= StringCommandDispatcher.b("p", (Object)callSite5, (long)-1190788945390321358L, (long)l)) break;
                            object = (String)((Object)StringCommandDispatcher.b("p", (Object)callSite5, (int)n, (long)-1189701487560686628L, (long)l));
                            if (callSite != null) return object;
                        }
                        catch (UnknownCommandException unknownCommandException) {
                            throw StringCommandDispatcher.b("B", (Object)unknownCommandException, (long)-1197519112981550915L, (long)l);
                        }
                        object5 = object;
                        try {
                            try {
                                n3 = n;
                                if (callSite != null) continue;
                                if (n3 == 0) break block40;
                            }
                            catch (UnknownCommandException unknownCommandException) {
                                throw StringCommandDispatcher.b("B", (Object)unknownCommandException, (long)-1197519112981550915L, (long)l);
                            }
                            long unused8 = 0x34288A025CD07FE0L ^ l;
                            StringCommandDispatcher.b("p", (Object)stringBuilder, (Object)StringCommandDispatcher.b("B", "<enc:36011924>", (long)-1196860467914374745L, (long)l), (long)-1197747886741363985L, (long)l);
                        }
                        catch (UnknownCommandException unknownCommandException) {
                            throw StringCommandDispatcher.b("B", (Object)unknownCommandException, (long)-1197519112981550915L, (long)l);
                        }
                    }
                    StringCommandDispatcher.b("p", (Object)stringBuilder, (Object)object5, (long)-1197747886741363985L, (long)l);
                    n3 = ++n;
                }
            }
            object = StringCommandDispatcher.b("p", (Object)stringBuilder, (long)-1197856222223198502L, (long)l);
            return object;
        }
        catch (Throwable throwable) {
            long unused9 = 0x4CEDAB96647C90CFL ^ l;
            Object[] objectArray = new Object[2];
            objectArray[3 >> 2] = string;
            objectArray[3 >> 1] = StringCommandDispatcher.b("p", (Object)throwable, (long)-1189807952833255021L, (long)l);
            CallSite callSite6 = StringCommandDispatcher.b("B", (Object)StringCommandDispatcher.b("B", "<enc:5ff1aece>", (long)-1189175312575931594L, (long)l), (Object)objectArray, (long)-1189631024464938445L, (long)l);
            long unused10 = 0x3EBBBFF717985342L ^ l;
            Object[] objectArray2 = new Object[2];
            objectArray2[3 & 4] = string;
            objectArray2[3 & 5] = throwable;
            StringCommandDispatcher.b("p", (Object)StringCommandDispatcher.b("p", (Object)StringCommandDispatcher.b("H", (Object)stringCommandDispatcher, (long)-1189791585588509510L, (long)l), (long)-1197187519482541685L, (long)l), (Object)StringCommandDispatcher.b("B", "<enc:1a611ec7>", (long)-1196860467914374745L, (long)l), (Object)objectArray2, (long)-1197613009463198589L, (long)l);
            return callSite6;
        }
    }

    public StringCommandDispatcher(CommandManager object) {
        long l = a ^ 0x33E1E9046EB6L;
        StringCommandDispatcher stringCommandDispatcher = object2;
        Object object2 = object;
        object = stringCommandDispatcher;
        object();
        ((StringCommandDispatcher)object).commandManager = object2;
        String string = StringCommandDispatcher.invoke113();
        try {
            if (Setting.string140()) {
                StringCommandDispatcher.string18("tTGq5b");
            }
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            throw StringCommandDispatcher.a(indexOutOfBoundsException);
        }
    }

    public static void string18(String string) {
        field321 = string;
    }

    public static String invoke113() {
        return field321;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static Exception a(Exception exception) {
        return exception;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x44A1;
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
                throw new RuntimeException("org/rusherhack/core/command/dispatch/StringCommandDispatcher", exception);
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
            StringCommandDispatcher.c[n2] = StringCommandDispatcher.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = StringCommandDispatcher.a(n, l);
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
            throw new RuntimeException("org/rusherhack/core/command/dispatch/StringCommandDispatcher" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 55;
            case 1 -> 26;
            case 2 -> 11;
            case 3 -> 45;
            case 4 -> 51;
            case 5 -> 42;
            case 6 -> 22;
            case 7 -> 18;
            case 8 -> 12;
            case 9 -> 44;
            case 10 -> 23;
            case 11 -> 6;
            case 12 -> 3;
            case 13 -> 21;
            case 14 -> 48;
            case 15 -> 1;
            case 16 -> 59;
            case 17 -> 47;
            case 18 -> 56;
            case 19 -> 52;
            case 20 -> 30;
            case 21 -> 14;
            case 22 -> 37;
            case 23 -> 9;
            case 24 -> 53;
            case 25 -> 29;
            case 26 -> 57;
            case 27 -> 39;
            case 28 -> 15;
            case 29 -> 16;
            case 30 -> 34;
            case 31 -> 54;
            case 32 -> 8;
            case 33 -> 32;
            case 34 -> 35;
            case 35 -> 2;
            case 36 -> 20;
            case 37 -> 17;
            case 38 -> 63;
            case 39 -> 43;
            case 40 -> 10;
            case 41 -> 28;
            case 42 -> 49;
            case 43 -> 13;
            case 44 -> 27;
            case 45 -> 62;
            case 46 -> 38;
            case 47 -> 0;
            case 48 -> 36;
            case 49 -> 46;
            case 50 -> 61;
            case 51 -> 25;
            case 52 -> 50;
            case 53 -> 5;
            case 54 -> 19;
            case 55 -> 33;
            case 56 -> 7;
            case 57 -> 58;
            case 58 -> 24;
            case 59 -> 31;
            case 60 -> 40;
            case 61 -> 4;
            case 62 -> 41;
            default -> 60;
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
        StringCommandDispatcher.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "S\u0001(k\u0017)O\u001b*7\r=_\u0018a&\n.Y]< \u0011(U\u001d(k69H\u0007&+\u0002";
        objectArray[1] = Boolean.TYPE;
        StringCommandDispatcher.f[1] = "java/lang/Boolean";
        objectArray[2] = "F\u0011W\u001fS\tZ\u000bUCI\u001dJ\b\u001eRN\u000eLMS^L\u0011H\rT\u001fE\u0015Z\u0013QEB\u0014\u00070DCH\u0012N _\\L\u001dG\u0007tXR\fH\u0017SYD\u000e";
        objectArray[3] = "%\u001b.\u0013A\r.\u0014?\\*\u0019,\u001f(\u0006\u0006\u000e!";
        objectArray[4] = "#8\u00128/T(7\u0003wRL;0\n>";
        objectArray[5] = Void.TYPE;
        StringCommandDispatcher.f[5] = "java/lang/Void";
        objectArray[6] = "2>oE8\u0011.$m\u0019\"\u0005>'&\b%\u00168bk\u0004'\t<\"lE\u0003'2!e\n$\u0000\u000e#}\u0019)\u0001";
        objectArray[7] = "tndm=\u0004htf1'\u0010xw-  \u0003~2`,\"\u001czrgm*\txys7&\u001euo-\u0016!\u001aust-\f\u001evqb-+4c\u007ff3;\u0018tr";
        objectArray[8] = "j\"^!tQv8\\}nEf;\u0017liV`~Z`kId>]!vVj3\\|uMk7\u0017LiIh1WkVVj3\\|uMk7jfhO!\u001d\\{nKa\u0000K`eAv#V}";
        objectArray[9] = Integer.TYPE;
        StringCommandDispatcher.f[9] = "java/lang/Integer";
        objectArray[10] = "2;\t+x\u000b,3\u0013d\u001a\u0017+.";
        objectArray[11] = "u^\u0001W'liD\u0003\u000b=xyGH\u001a:k\u007f\u0002\u0005\u00168t{B\u0002W\u0016vwA\u0007\u00171LnE\n\n";
        objectArray[12] = "m\u00069R\u007fVq\u001c;\u000eeBa\u001fp\u001fbQgZ=\u0013`Nc\u001a:R}Qm\u0017;\u000f~Jl\u0013p?bNo\u00150\u0018]Qm\u0017;\u000f~Jl\u0013\r\u0015cH";
        objectArray[13] = "|\u0004t'L\u0002`\u001ev{V\u0016p\u001d=jQ\u0005vXpfS\u001ar\u0018w'}\u0018~\u001brgZ3r\u0002r";
        objectArray[14] = "\n.\u0006Pf4\u00164\u0004\f| \u00067O\u001dx(\u00002\u0015P},\u00150O\u00bf";
        objectArray[15] = "\\&WI}\u0005@<U\u0015g\u0011P?\u001e\u0004`\u0002VzS\bb\u001dR:TIj\bP1@\u0013f\u001f]'\u001e$`\u001d^5^\u0003J\bP1@\u0013f\u001f]";
        objectArray[16] = "\u0016Qz0[\u0012\nKxlA\u0006\u001aH3}F\u0015\u001c\r~qD\n\u0018My0j\b\u0014N|pM*\u0018M|yL\u0015";
        objectArray[17] = "T+M,[BJ#Wc9^P!^)=VM\"v,\u0005";
        objectArray[18] = "k\u0007[I\u0004'w\u001dY\u0015\u001e3g\u001e\u0012\u0004\u0019 a[P\b\u00115m\u001b[I?\u001ek\u0012[\u0002\u0004";
        objectArray[19] = ",\u0018QQD20\u0002S\r^& \u0001\u0018\u001cY5&DZ\u0010Q *\u0004QQ\u007f\u000b,\r";
        objectArray[20] = "Hw'%A\u0014=W,*P[\\Y'!T\u0001(";
        objectArray[21] = "&V'm^0-Y6\"#(>^?k2)%[5i\u0002";
        objectArray[22] = ".*c~n\u0007%%r1\u000f\t..vk";
        objectArray[23] = ";nVpqE'tT,kQ7w\u001f=lB12R1n]5rUpfH7yA*j_:o\u001f\bb\\=xP*j_:YI=f@ u^0";
        objectArray[24] = "Y#3\u0014(K,\u00038\u001b9\u0004M\r3\u0010=^9";
        objectArray[25] = "#\u0016\u0002\u007f3\b(\u0019\u00130I\f;\u0018\u0003\u007f\u007f\b,";
        objectArray[26] = "\u001d[D\u001b8\u0012\u0003S^TU\b\u001bVW\u0019b\u000e\u0018T";
        objectArray[27] = "Ts\u0005Dl\n!S\u000eK}E@]\u0005@y\u001f4";
        objectArray[28] = "<Z:$\u0004c @8x\u001ew0Csi\u0019d6\u0006>e\u001b{2F9$\u0006d<K8y\u0005\u007f=OsI\u0019{>I3n&d<K8y\u0005\u007f=O\u000ec\u0018}wx/e\u0015s [8n5y>E<d\u0012";
        objectArray[29] = "\u0000!Pj2\u0001\u000b.A%_\u0001\u000b3U";
        objectArray[30] = "X`\u0006evEFh\u001c*\u0015QB";
        objectArray[31] = "\u0016&\u007fqH/\u001d)n>\u0014&\u001a+ls\u0012m1\"}x\t'";
        objectArray[32] = "$^4\u001b45Q~?\u0014%z0p4\u001f! D";
        objectArray[33] = "\u001du$WZz\u0001o&\u000b@n\u0011lm\u001aG}\u0017) \u0016Eb\u0013i'Wk`\u001fj\"\u0017LK\u0013s\"]ej\u0006o,\u001dln\u0006f";
        objectArray[34] = "\r_O\u001fm0\u0006P^P\u00119\u0001R\\\u001d75\u0011[v\u000e&.\u0006JP\u0011-\u0019\u001f]\\\u000e75\bP";
        objectArray[35] = "6\u001c\u0010p\u000b\"*\u0006\u0012,\u00116:\u0005Y=\u0016%<@\u00141\u0014:8\u0000\u0013p\t%6\r\u0012-\n>7\tY\u001d\u0016:4\u000f\u0019:)%6\r\u0012-\n8+";
        objectArray[36] = "RNT%dWNTVy~C^W\u001dhyPX\u0012Pd{O\\RW%W@NHAjuV~S^fwLY";
        objectArray[37] = "\u000b\fK $D\u0006\u000fU=\u001bA[Lo3`U__G^!TL@V1}C]N*";
        objectArray[38] = "(># (U*>m1LY0\u001c''-W-<68!v129\\/S4)81-Sz8\\#rI;67'/EK";
        objectArray[39] = "Y\u000e\u0014\u001d#8\u0003\fQGN#[\u0017I@#BS\f\u0010^qyMV^SN'\rSD\u001e\u007f+\u0005\nS# '\u0003\u0014\u0011\u0018>}M\u0019.";
        objectArray[40] = "\u0018\u0005gB1y^\u0005-ZS3F\u0014q%m!I\u0002|\u001a)-\u001f\u001f\u001c";
        objectArray[41] = "jQ@Z*OeLFJ\u001a\u00107]qS\u007f\u001a3GVxs\u00033!\u000bQc\u0018aO\u0004ZcFZ";
        objectArray[42] = "r&c\u00143\u0015-rtQA\u001a'.kF(\u0018#J;O8\u0003u$4D8]N54[1\u0007%1iWA";
        objectArray[43] = "K\u001cy3p\u000bC\u0015\u007f,A\u04d9rE}-1L\u001d\u0019j<?0";
        objectArray[44] = "3Nh],\t;GnB\u001d^kVnPaYj-*Ut\fx\\u\u0001cI\n\u0017lCmNeK{Rc20WlIa]l@}G\u001d";
        objectArray[45] = "\u0000\u0001Hx\u0011.\u000f\u0007\u0019`uj\t\u001aT}\u0019I\u0013\u001cOe.`\u000f\u0001@iunW\fYz\u001ej\n\u0000)";
        objectArray[46] = "\u0018%\u001el#SQ7F\u0002\u01fb*^v\fr|AZ+\u0000\u0002$OC+A{t@Fs}";
        objectArray[47] = "h\u0010r9T@l\u0003s&8Wo\rT1UVc\u0001\fqBBr\rc-US|q";
        objectArray[48] = "\u0014U\u0006);J\u001bSW1_\u001a\u0010U\"%$\u000e\u0014F\nHe\u000f\u0007Y\u001b'9\u0018\u0016Wg";
        objectArray[49] = "97$&~\u001b6*\"6N\u0007\t}$2>Wf!3#0+3=$82Do*56N";
        objectArray[50] = "\u0010HM`cNP\tI+\u000fQ@E+ruE@U:a`CHT\u0015gt>FP\u001dyf_RD\rj\u000f";
        objectArray[51] = "Yug\re)\u0010g?c\u0558P\u001f&u\u0013:;\u001b{yc";
        objectArray[52] = "\u0006\u001b(^\\ \u001d\u001c.W71\u000b@<QLO\u0003F.CO>^\u0019xQ7";
        objectArray[53] = "~U?\u001b+||\u0005x]A;t\u00159N-\ng\u0000?F,%a\u0014BG~*\u007f\u0004-\\y,vo";
        objectArray[54] = "c`{4z\u0001*r#Z\u039dx%3i*%\u0013!neZ";
        objectArray[55] = "\u0001d+YNjL`~N'wS}/ONdS@3S[qN_#N[\u0018\u000f~;R\u001cv\u0000u;\f'g\u0000j2VLc]fBJ\u0019iNx)NDe>$!N@z\u000fb!\u0004X\u0018";
        objectArray[56] = "\bn}&-$Nn7>OzZq\u0006\u007f&{Sm9;*-N\rh$qh\b6v~?e7";
        objectArray[57] = "j_&E&\"bV Z\u0017r4Y=Hqu\u0016U>Hxt)<2@ik?D6Sht";
        objectArray[58] = "\u0015ceSCGItt]?ITTz[CY/f!ROKDb|^?";
        objectArray[59] = "\u0001!?(}x]6.&\u0001y\\! 1}\u0017\u0001!?(}x]6.&\u0001r\u000ba/e0~\u000388X;mA+97gzP%E";
        objectArray[60] = "\u001c\u0016\u001eGl\u000e\u001c\u0003\u0012T\u0015\r\u0001\u0018\u0017Wn\u000e0\u0018\u0019_|\u0013\u0017\u007f\u0016[k\u0007\u0017\u0007\u0012Hj\u0018{E\u0006@e\t\u0014\u0019\u0011QkuK\u000f\u0006T%ED\u0012\u0000D\u0015";
        objectArray[61] = "a\u0014ZM}?cD\u001d\u000b\u0017keKB\u001cqlNG[\u001c\u00171gW@Ny>lW\u001eu";
        objectArray[62] = "y\\|@P@'[vWo]t_I]\u0014IpLa0UHcSp_\t_r]\f";
        objectArray[63] = "14b\u0003Y:>)d\u0013id`\"y\u0016\t\n~zi\u001d\naz'em\n0||rR\b`;:\u0018";
        objectArray[64] = "\u0013\u0004p\t/\u001bSEtBC\u0004C\t\u0004\u001b8\u0006b\u00186\u000e#k\u0010\u001c \u0016#TT\u0010v\u000bC";
        objectArray[65] = "\u0004\u0006\u000e@\u0018\u001eI\u0002[Wq\u0014A\u001e\fA\n\u0017r\u0003\bQ\u0014\u0001]\u0005\u001c,K\u0016A\t\u001bC\u0017\u0001P\u0007gSO\u001dK\u001a\fW\u0012\u0011;F\u0004W\u0016\u000e\n\u0000\u0004\u001d\u000el";
        objectArray[66] = "\u0013\u001f,e</\u001fD.>X\u04b9z\u0018l~(3\u0015D{o&O@Xlt$ \u001cO}zX";
        objectArray[67] = "Jjt\u001b~P\u0010h1A\u0013ECq\u0014HoWTk\u0012TkG.n%ZoNCl%\u0014~*";
        objectArray[68] = "a\u0017\u0003\t,Xi\u001e\u0005\u0016\u001d\u000e(\u0019\u0016\u0010a\u000eXH\u0011\u0004#\u0011)\u0017E\u0013fcb\u000e\u0007\u001da\f>\u0019\u0016\u0013\u001dY\"\u000e\r\u0011r\u00055\u001f\u0003m";
        objectArray[69] = "\u0006M\u0007[iv\u000eD\u0001DX\u0169?\u0014\u0003E(1PH\u0014T&M\u0004K\u001b\\d4TD\u001e\u0004X";
        objectArray[70] = "YfN1*TV`\u001f)N\u0004]fd7(\u0017]jSP~\u001bJt\u001f`q\u0006Ld/";
        objectArray[71] = "_\u0000f8-\u0004[\u0013g'A\u0013X\u001d\\-.\u0013X\u001b\u0018&yFQ\u001a'z0\u0006\fa";
        objectArray[72] = "kr`R\u0012\u00016-6@j\fmYuW\u0003\u0001\nu?\u0017\u0000M;y7N\u0017p";
        objectArray[73] = "7+]vh\u0011d.Hq\u0010\u0004!>Qf\u0010S!>F`\u007f\u000f6/H\u001cuYa.\u000b-yQ896'u\u000b8xOwz\u000e`D";
        objectArray[74] = "\u0017u$\n\tX\u0018h\"\u001a9\u0007Jy\u0015\u0019C\u0012Jc\")_\u0014]t^YHV\\i.\u0019\tR\u0017\u0005";
        objectArray[75] = "Af\u0006TX\u0013Io\u0000KiAx?\u001aW\u0005C\u00069\bA\u0019(Bg\u001f\\\u0002VDu\t@i";
        objectArray[76] = "D\u001db\u0010;\u0012P\u0005cTA\u000bN8d\u0013 \u0011Fc\"\u0013;\u0007U\f~\u0004*\t)";
        objectArray[77] = "^$&&\u0000_J065iET?%DWW[)({\u0013[\r4H";
        objectArray[78] = "\u0002+,p!)\r6*`\u0011v_'\u001dyt|[=:EmcS=9\u001e+cH+*qwtY%V";
        objectArray[79] = "}z5Seuib4\u0017\u001fyh|\"Ls\u0010*~5Zc\u007fvi$T\u001f}n~6Pziv\u007fr*";
        objectArray[80] = "\\PL99}QJOyZ~^Fv*!jZU^G`kIJO(<|XD3";
        objectArray[81] = "pzvX0_v!\"_^G{f)X2\"r}s\u00013X(\u007f6[^";
        objectArray[82] = "|PnV8\fy_dL\u0006\\v\u0012\u001fD{Hvn4RvC$\u001cjU|T\u001b";
        objectArray[83] = "\u001cjN1F\u0018\u0013aNo}\u0019@s|1\u0018\u0013Di[V\u0005\u0012\u0011rZ=\u001bH\u001dn7";
        objectArray[84] = "R3}cx\u0004Pc:%\u0012^\\u`<~wXui[t[\u000enn&r\u0000Zi\u0000";
        Object[] objectArray2 = objectArray;
        objectArray[85] = "Uz)\u0017:YQi(\bVNRg\u001c\u00023DV};=,FTv,\u001e1[?|>\u0007+XD|+\u000b8!";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = StringCommandDispatcher.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                StringCommandDispatcher.e[n] = clazz = Class.forName(f[n]);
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
        Field field = StringCommandDispatcher.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = StringCommandDispatcher.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = StringCommandDispatcher.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = StringCommandDispatcher.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringCommandDispatcher.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringCommandDispatcher.a(clazz3, string2, clazz2)) != null) {
                    StringCommandDispatcher.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringCommandDispatcher.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringCommandDispatcher.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringCommandDispatcher.b(1585999686296949L, 0L);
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
        Method method = StringCommandDispatcher.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = StringCommandDispatcher.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = StringCommandDispatcher.a(l, l2);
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
                clazz3 = StringCommandDispatcher.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringCommandDispatcher.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringCommandDispatcher.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringCommandDispatcher.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringCommandDispatcher.b(1585999686296949L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringCommandDispatcher.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringCommandDispatcher.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringCommandDispatcher.b(1585999686296949L, 0L);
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
            if (c == 'H' || c == 'Q' || c == '\u00ce' || c == '\u00c3') {
                field = StringCommandDispatcher.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'H' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'Q' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ce' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = StringCommandDispatcher.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'p' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'B' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = StringCommandDispatcher.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/command/dispatch/StringCommandDispatcher" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(StringCommandDispatcher.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(StringCommandDispatcher.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

