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
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.StringJoiner;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_124;
import net.minecraft.class_2558;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.CommandManager;
import org.rusherhack.core.command.ICommandSource;
import org.rusherhack.core.command.dispatch.ICommandDispatcher;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.core.command.exceptions.UnknownCommandException;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.local.LocalAccess;

public final class CommandDispatcherImpl
implements ICommandDispatcher<class_2561> {
    private final CommandManager field445;
    public static final class_2583 field461;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    /*
     * Loose catch block
     */
    public class_2561 method14(ICommandSource object, String object2) {
        Object object3;
        CallSite callSite;
        Object object4;
        CallSite callSite2;
        long l;
        block23: {
            block24: {
                l = a ^ 0x339B38446572L;
                callSite2 = CommandDispatcherImpl.c("\u00ca", (long)-584341572422965420L, (long)l);
                CommandDispatcherImpl c_027B03 = object4;
                object4 = object2;
                object2 = c_027B03;
                try {
                    if (CommandDispatcherImpl.c("b", (Object)object4, (long)-584788031600046347L, (long)l) != false) {
                        long unused0 = 0x5AF4C16BFFD0CA0AL ^ l;
                        throw new UnknownCommandException((String)((Object)CommandDispatcherImpl.c("\u00ca", "Empty command", (long)-576967774200983336L, (long)l)));
                    }
                }
                catch (InvocationTargetException invocationTargetException) {
                    throw CommandDispatcherImpl.c("\u00ca", (Object)invocationTargetException, (long)-583219802675211607L, (long)l);
                }
                callSite = CommandDispatcherImpl.c("b", (Object)CommandDispatcherImpl.c("b", (Object)CommandDispatcherImpl.c("c", (Object)object2, (long)-585451472505361724L, (long)l), (long)-582436979411693645L, (long)l), (Object)CommandDispatcherImpl.c("c", (Object)object2, (long)-585451472505361724L, (long)l), (Object)object4, (long)-584893954067838291L, (long)l);
                try {
                    if (CommandDispatcherImpl.c("b", (Object)object, (Object)CommandDispatcherImpl.c("b", (Object)callSite, (long)-576758360762538051L, (long)l), (long)-576869333053116587L, (long)l) == false) {
                        long unused1 = 0x6B33D8F3E9F1BF03L ^ l;
                        throw new ValidationException((String)((Object)CommandDispatcherImpl.c("\u00ca", "You do not have permission to execute this command", (long)-576741623379724920L, (long)l)));
                    }
                }
                catch (InvocationTargetException invocationTargetException) {
                    throw CommandDispatcherImpl.c("\u00ca", (Object)invocationTargetException, (long)-583219802675211607L, (long)l);
                }
                object3 = object = CommandDispatcherImpl.c("b", (Object)callSite, (boolean)(3 >> 2), (long)-585379125076480319L, (long)l);
                if (callSite2 != null) break block23;
                try {
                    block32: {
                        if (object3 != null) break block24;
                        break block32;
                        try {} catch (InvocationTargetException invocationTargetException) {
                            throw CommandDispatcherImpl.c("\u00ca", (Object)invocationTargetException, (long)-583219802675211607L, (long)l);
                        }
                    }
                    long unused2 = 0x30C3686E8C3E0865L ^ l;
                    throw new UnknownCommandException("Unknown command: " + (String)object4);
                }
                catch (InvocationTargetException invocationTargetException) {
                    throw CommandDispatcherImpl.c("\u00ca", (Object)invocationTargetException, (long)-583219802675211607L, (long)l);
                }
            }
            object3 = object;
        }
        object = CommandDispatcherImpl.c("b", (Object)object3, (long)-585106016169009889L, (long)l);
        object4 = CommandDispatcherImpl.c("b", (Object)CommandDispatcherImpl.c("b", (Object)object3, (long)-582644784706210414L, (long)l), (long)-582238092252301392L, (long)l);
        callSite = CommandDispatcherImpl.c("b", (Object)object3, (long)-584540576234387430L, (long)l);
        try {
            block29: {
                CallSite callSite3;
                CallSite callSite4;
                block25: {
                    block26: {
                        String string;
                        block27: {
                            String string2;
                            block28: {
                                try {
                                    callSite4 = CommandDispatcherImpl.c("b", (Object)CommandDispatcherImpl.c("b", (Object)object4, (long)-583558587984255071L, (long)l), String.class, (long)-578502827141701895L, (long)l);
                                    if (callSite2 != null) break block25;
                                    if (callSite4 == false) break block26;
                                }
                                catch (InvocationTargetException invocationTargetException) {
                                    throw CommandDispatcherImpl.c("\u00ca", (Object)invocationTargetException, (long)-583219802675211607L, (long)l);
                                }
                                string = string2 = (String)((Object)CommandDispatcherImpl.c("b", (Object)object4, (Object)CommandDispatcherImpl.c("b", (Object)object, (long)-582226957249193930L, (long)l), (Object)CommandDispatcherImpl.c("b", (Object)CommandDispatcherImpl.c("b", (Object)callSite, (long)-577428808450319050L, (long)l), (long)-584035860418241134L, (long)l), (long)-576593261167777429L, (long)l));
                                try {
                                    if (callSite2 != null) break block27;
                                    if (string != null) break block28;
                                }
                                catch (InvocationTargetException invocationTargetException) {
                                    throw CommandDispatcherImpl.c("\u00ca", (Object)invocationTargetException, (long)-583219802675211607L, (long)l);
                                }
                                return null;
                            }
                            string = string2;
                        }
                        return CommandDispatcherImpl.c("\u00ca", string, (long)-583719797601697390L, (long)l);
                    }
                    try {
                        callSite3 = CommandDispatcherImpl.c("b", (Object)object4, (long)-583558587984255071L, (long)l);
                        if (callSite2 != null) break block29;
                        callSite4 = CommandDispatcherImpl.c("b", (Object)callSite3, class_2561.class, (long)-578502827141701895L, (long)l);
                    }
                    catch (InvocationTargetException invocationTargetException) {
                        throw CommandDispatcherImpl.c("\u00ca", (Object)invocationTargetException, (long)-583219802675211607L, (long)l);
                    }
                }
                if (callSite4 != false) {
                    return (class_2561)((Object)CommandDispatcherImpl.c("b", (Object)object4, (Object)CommandDispatcherImpl.c("b", (Object)object, (long)-582226957249193930L, (long)l), (Object)CommandDispatcherImpl.c("b", (Object)CommandDispatcherImpl.c("b", (Object)callSite, (long)-577428808450319050L, (long)l), (long)-584035860418241134L, (long)l), (long)-576593261167777429L, (long)l));
                }
                callSite3 = CommandDispatcherImpl.c("b", (Object)object4, (Object)CommandDispatcherImpl.c("b", (Object)object, (long)-582226957249193930L, (long)l), (Object)CommandDispatcherImpl.c("b", (Object)CommandDispatcherImpl.c("b", (Object)callSite, (long)-577428808450319050L, (long)l), (long)-584035860418241134L, (long)l), (long)-576593261167777429L, (long)l);
            }
            return null;
        }
        catch (IllegalAccessException | InvocationTargetException reflectiveOperationException) {
            block31: {
                Object object5;
                block30: {
                    object5 = object = CommandDispatcherImpl.c("b", (Object)reflectiveOperationException, (long)-582139220830350052L, (long)l);
                    try {
                        try {
                            if (callSite2 != null) break block30;
                            if (!(object5 instanceof CommandException)) break block31;
                        }
                        catch (InvocationTargetException invocationTargetException) {
                            throw CommandDispatcherImpl.c("\u00ca", (Object)invocationTargetException, (long)-583219802675211607L, (long)l);
                        }
                        object5 = object;
                    }
                    catch (InvocationTargetException invocationTargetException) {
                        throw CommandDispatcherImpl.c("\u00ca", (Object)invocationTargetException, (long)-583219802675211607L, (long)l);
                    }
                }
                throw (CommandException)object5;
            }
            long unused3 = 0xF33965F31E98502L ^ l;
            throw new DispatchException((String)((Object)CommandDispatcherImpl.c("\u00ca", "Failed to dispatch command", (long)-576967774200983336L, (long)l)), reflectiveOperationException);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public class_2561 decrypt5(ICommandSource var1_3, String var2_8) {
        var3_9 = CommandDispatcherImpl.a ^ 104986084726518L;
        var5_10 = CommandDispatcherImpl.c("\u00ca", (long)-4296314681629256496L, (long)var3_9);
        var6_11 = this;
        try {
            return CommandDispatcherImpl.c("b", (Object)var6_11, (Object)var1_3, (Object)var2_8, (long)-4295060213156724340L, (long)var3_9);
        }
        catch (UnknownCommandException var1_4) {
            return CommandDispatcherImpl.c("\u00ca", (String)CommandDispatcherImpl.c("b", (Object)var1_4, (long)-4288374785080588511L, (long)var3_9) + " (Type " + (String)CommandDispatcherImpl.c("b", (Object)CommandDispatcherImpl.c("c", (Object)var6_11, (long)-4295200271835096768L, (long)var3_9), (long)-4289237219843473780L, (long)var3_9) + "help for a list of commands)", (long)-4295773173370342890L, (long)var3_9);
        }
        catch (ValidationException var1_5) {
            return CommandDispatcherImpl.c("b", (Object)CommandDispatcherImpl.c("\u00ca", (Object)CommandDispatcherImpl.c("b", (Object)var1_5, (long)-4292106271573161575L, (long)var3_9), (long)-4295773173370342890L, (long)var3_9), (Object)CommandDispatcherImpl.c("\u00f6", (long)-4289385892452114287L, (long)var3_9), (long)-4295821947615617248L, (long)var3_9);
        }
        catch (CommandException var1_6) {
            block54: {
                block47: {
                    block48: {
                        block44: {
                            block43: {
                                block41: {
                                    block42: {
                                        block39: {
                                            block40: {
                                                var9_12 = CommandDispatcherImpl.c("b", (Object)CommandDispatcherImpl.c("\u00ca", (long)-4292432421535132188L, (long)var3_9), (Object)CommandDispatcherImpl.c("b", (Object)CommandDispatcherImpl.c("\u00ca", (Object)CommandDispatcherImpl.c("b", (Object)var1_6, (long)-4289646980589607161L, (long)var3_9), (long)-4295773173370342890L, (long)var3_9), (Object)CommandDispatcherImpl.c("\u00f6", (long)-4289385892452114287L, (long)var3_9), (long)-4295821947615617248L, (long)var3_9), (long)-4294376867480131610L, (long)var3_9);
                                                v0 = var7_14 = CommandDispatcherImpl.c("b", (Object)var1_6, (long)-4295636640570490491L, (long)var3_9);
                                                try {
                                                    try {
                                                        if (var5_10 != null) break block39;
                                                        if (v0 != null) break block40;
                                                    }
                                                    catch (UnknownCommandException v1) {
                                                        throw CommandDispatcherImpl.c("\u00ca", (Object)v1, (long)-4295430958361927379L, (long)var3_9);
                                                    }
                                                    return var9_12;
                                                }
                                                catch (UnknownCommandException v2) {
                                                    throw CommandDispatcherImpl.c("\u00ca", (Object)v2, (long)-4295430958361927379L, (long)var3_9);
                                                }
                                            }
                                            v0 = var7_14;
                                        }
                                        var8_16 = CommandDispatcherImpl.c("\u00ca", (Object)CommandDispatcherImpl.c("b", (Object)v0, (long)-4296183787799611587L, (long)var3_9), (boolean)(3 >> 2), (long)-4295345910560453817L, (long)var3_9);
                                        v3 = this = CommandDispatcherImpl.c("b", (Object)v0, (long)-4295901575591570642L, (long)var3_9);
                                        try {
                                            try {
                                                if (var5_10 != null) break block41;
                                                if (v3 != null) break block42;
                                            }
                                            catch (UnknownCommandException v4) {
                                                throw CommandDispatcherImpl.c("\u00ca", (Object)v4, (long)-4295430958361927379L, (long)var3_9);
                                            }
                                            v5 = CommandDispatcherImpl.c("b", (Object)var8_16, (long)-4289063838266246092L, (long)var3_9);
                                            break block43;
                                        }
                                        catch (UnknownCommandException v6) {
                                            throw CommandDispatcherImpl.c("\u00ca", (Object)v6, (long)-4295430958361927379L, (long)var3_9);
                                        }
                                    }
                                    v3 = this;
                                }
                                v5 = CommandDispatcherImpl.c("b", (Object)v3, (long)-4295531911039538099L, (long)var3_9) + CommandDispatcherImpl.c("b", (Object)CommandDispatcherImpl.c("b", (Object)this, (long)-4289527794154743910L, (long)var3_9), (long)-4296239999471567992L, (long)var3_9) + (3 >> 1);
                            }
                            var10_18 = v5;
                            CommandDispatcherImpl.c("b", (Object)var9_12, (Object)CommandDispatcherImpl.c("\u00ca", "\\n\\nINPUT: ", (long)-4288715007529990644L, (long)var3_9), (long)-4288831541812725024L, (long)var3_9);
                            var0_1 = 3 & 4;
                            v7 = var0_1;
                            while (v7 <= var10_18) {
                                block46: {
                                    var11_20 = CommandDispatcherImpl.c("\u00ca", "[missing argument]", (long)-4289012078998838436L, (long)var3_9);
                                    var11_20 = (String)CommandDispatcherImpl.c("b", (Object)var8_16, (int)var0_1, (long)-4294293872691695182L, (long)var3_9);
                                    try {
                                        v8 /* !! */  = (CallSite)var0_1;
                                        if (var5_10 == null) {
                                        }
                                        break block44;
                                    }
                                    catch (UnknownCommandException v9) {
                                        throw CommandDispatcherImpl.c("\u00ca", (Object)v9, (long)-4295430958361927379L, (long)var3_9);
                                    }
                                    catch (IndexOutOfBoundsException var12_21) {
                                        v8 /* !! */  = (CallSite)var0_1;
                                    }
                                    try {
                                        block45: {
                                            try {
                                                if (v8 /* !! */  != var10_18) break block45;
                                                CommandDispatcherImpl.c("b", (Object)CommandDispatcherImpl.c("b", (Object)var9_12, (Object)CommandDispatcherImpl.c("b", (Object)CommandDispatcherImpl.c("\u00ca", (Object)var11_20, (long)-4295773173370342890L, (long)var3_9), (Object)CommandDispatcherImpl.c("\u00f6", (long)-4289385892452114287L, (long)var3_9), (long)-4295821947615617248L, (long)var3_9), (long)-4294376867480131610L, (long)var3_9), (Object)CommandDispatcherImpl.c("\u00ca", "\u001d", (long)-4288715007529990644L, (long)var3_9), (long)-4288831541812725024L, (long)var3_9);
                                                if (var5_10 == null) break block46;
                                            }
                                            catch (UnknownCommandException v10) {
                                                throw CommandDispatcherImpl.c("\u00ca", (Object)v10, (long)-4295430958361927379L, (long)var3_9);
                                            }
                                        }
                                        CommandDispatcherImpl.c("b", (Object)CommandDispatcherImpl.c("b", (Object)var9_12, (Object)var11_20, (long)-4288831541812725024L, (long)var3_9), (Object)CommandDispatcherImpl.c("\u00ca", "a", (long)-4289012078998838436L, (long)var3_9), (long)-4288831541812725024L, (long)var3_9);
                                    }
                                    catch (UnknownCommandException v11) {
                                        throw CommandDispatcherImpl.c("\u00ca", (Object)v11, (long)-4295430958361927379L, (long)var3_9);
                                    }
                                }
                                v7 = ++var0_1;
                            }
                            v8 /* !! */  = CommandDispatcherImpl.c("b", (Object)var1_6, (long)-4289320170420112282L, (long)var3_9);
                        }
                        if (v8 /* !! */  == false) break block54;
                        CommandDispatcherImpl.c("b", (Object)var9_12, (Object)CommandDispatcherImpl.c("\u00ca", "\\n\\n", (long)-4288715007529990644L, (long)var3_9), (long)-4288831541812725024L, (long)var3_9);
                        CommandDispatcherImpl.c("b", (Object)var9_12, (Object)CommandDispatcherImpl.c("\u00ca", "USAGE:    ", (long)-4289012078998838436L, (long)var3_9), (long)-4288831541812725024L, (long)var3_9);
                        v12 = 4 ^ 5;
                        var0_2 = CommandDispatcherImpl.c("\u00ca", (Object)CommandDispatcherImpl.c("b", (Object)var7_14, (long)-4288942301322013639L, (long)var3_9), (boolean)v12, (boolean)v12, (int)v12, (long)-4294225368679220770L, (long)var3_9);
                        var11_20 = new StringJoiner((CharSequence)CommandDispatcherImpl.c("\u00ca", "7", (long)-4288715007529990644L, (long)var3_9));
                        v13 = var11_20;
                        CommandDispatcherImpl.c("\u00ca", (Object)v13, (long)-4295130563091479409L, (long)var3_9);
                        CommandDispatcherImpl.c("b", (Object)var0_2, (Consumer<String>)((java.lang.invoke.CallSite)LambdaMetafactory.metafactory(null, null, null, null, null, null)).dynamicInvoker().invokeExact((StringJoiner)v13), (long)-4289568487177082392L, (long)var3_9);
                        var12_22 = CommandDispatcherImpl.c("b", (Object)CommandDispatcherImpl.c("\u00ca", (Object)CommandDispatcherImpl.c("\u00ca", "<enc:3b3d7eb6>", (long)-4289012078998838436L, (long)var3_9), (long)-4295773173370342890L, (long)var3_9), (Object)CommandDispatcherImpl.c("b", (Object)CommandDispatcherImpl.c("\u00f6", (long)-4289385892452114287L, (long)var3_9), (Object)new class_2558.class_10609("rusherhack.chat:" + (String)CommandDispatcherImpl.c("\u00ca", (Object)var11_20, (long)-4294790931853812315L, (long)var3_9)), (long)-4288641210334322539L, (long)var3_9), (long)-4295821947615617248L, (long)var3_9);
                        try {
                            try {
                                v14 /* !! */  = CommandDispatcherImpl.c("b", (Object)var0_2, (long)-4289063838266246092L, (long)var3_9);
                                v15 /* !! */  = CommandDispatcherImpl.b("e", (int)26312, (long)(2952677524065361149L ^ var3_9));
                                if (var5_10 != null) break block47;
                                if (v14 /* !! */  <= v15 /* !! */ ) break block48;
                            }
                            catch (UnknownCommandException v16) {
                                throw CommandDispatcherImpl.c("\u00ca", (Object)v16, (long)-4295430958361927379L, (long)var3_9);
                            }
                            v14 /* !! */  = (CallSite)(5 >> 2);
                            break block47;
                        }
                        catch (UnknownCommandException v17) {
                            throw CommandDispatcherImpl.c("\u00ca", (Object)v17, (long)-4295430958361927379L, (long)var3_9);
                        }
                    }
                    v14 /* !! */  = (CallSite)false;
                    v15 /* !! */  = (CallSite)true;
                }
                var7_15 /* !! */  = v14 /* !! */ ;
                v18 = var8_17 = 3 >> 2;
                while (true) {
                    block53: {
                        block51: {
                            block49: {
                                block50: {
                                    if (v18 >= CommandDispatcherImpl.c("\u00ca", (int)CommandDispatcherImpl.c("b", (Object)var0_2, (long)-4289063838266246092L, (long)var3_9), (int)CommandDispatcherImpl.b("e", (int)8864, (long)(8328474822008690839L ^ var3_9)), (long)-4289154537981480439L, (long)var3_9)) break;
                                    var10_19 = (String)CommandDispatcherImpl.c("b", (Object)var0_2, (int)var8_17, (long)-4294293872691695182L, (long)var3_9);
                                    try {
                                        try {
                                            v19 /* !! */  = var8_17;
                                            if (var5_10 != null) break block49;
                                            if (v19 /* !! */  == 0) break block50;
                                        }
                                        catch (UnknownCommandException v20) {
                                            throw CommandDispatcherImpl.c("\u00ca", (Object)v20, (long)-4295430958361927379L, (long)var3_9);
                                        }
                                        CommandDispatcherImpl.c("b", (Object)var9_12, (Object)CommandDispatcherImpl.c("\u00ca", "\\n\\t\\tOR:    ", (long)-4288715007529990644L, (long)var3_9), (long)-4288831541812725024L, (long)var3_9);
                                    }
                                    catch (UnknownCommandException v21) {
                                        throw CommandDispatcherImpl.c("\u00ca", (Object)v21, (long)-4295430958361927379L, (long)var3_9);
                                    }
                                }
                                v19 /* !! */  = (int)var7_15 /* !! */ ;
                            }
                            try {
                                if (var5_10 != null) break block51;
                                if (v19 /* !! */  != 0) {
                                }
;
                            }
                            catch (UnknownCommandException v22) {
                                throw CommandDispatcherImpl.c("\u00ca", (Object)v22, (long)-4295430958361927379L, (long)var3_9);
                            }
                            v19 /* !! */  = var8_17;
                        }
                        try {
                            block52: {
                                try {
                                    if (v19 /* !! */  != CommandDispatcherImpl.b("e", (int)11736, (long)(3229725503970727916L ^ var3_9))) break block52;
                                    CommandDispatcherImpl.c("b", (Object)var9_12, (Object)var12_22, (long)-4294376867480131610L, (long)var3_9);
                                    if (var5_10 == null) break block53;
                                }
                                catch (UnknownCommandException v23) {
                                    throw CommandDispatcherImpl.c("\u00ca", (Object)v23, (long)-4295430958361927379L, (long)var3_9);
                                }
                            }
                            CommandDispatcherImpl.c("b", (Object)var9_12, (Object)var10_19, (long)-4288831541812725024L, (long)var3_9);
                        }
                        catch (UnknownCommandException v24) {
                            throw CommandDispatcherImpl.c("\u00ca", (Object)v24, (long)-4295430958361927379L, (long)var3_9);
                        }
                    }
                    v18 = ++var8_17;
                }
            }
            return var9_12;
        }
        catch (Throwable var1_7) {
            v25 = new Object[2];
            v25[2 & 5] = var2_8;
            v25[5 >> 2] = CommandDispatcherImpl.c("b", (Object)var1_7, (long)-4294903403254168009L, (long)var3_9);
            var9_13 = CommandDispatcherImpl.c("\u00ca", (Object)CommandDispatcherImpl.c("\u00ca", "<enc:632a1d4e>", (long)-4289012078998838436L, (long)var3_9), (Object)v25, (long)-4294574666810367126L, (long)var3_9);
            v26 = new Object[2];
            v26[3 & 4] = var2_8;
            v26[2 ^ 3] = var1_7;
            CommandDispatcherImpl.c("b", (Object)CommandDispatcherImpl.c("b", (Object)CommandDispatcherImpl.c("c", (Object)var6_11, (long)-4295200271835096768L, (long)var3_9), (long)-4296094058072527629L, (long)var3_9), (Object)CommandDispatcherImpl.c("\u00ca", "Error whilst executing {0}", (long)-4288715007529990644L, (long)var3_9), (Object)v26, (long)-4295953235790919701L, (long)var3_9);
            return CommandDispatcherImpl.c("b", (Object)CommandDispatcherImpl.c("\u00ca", (Object)var9_13, (long)-4295773173370342890L, (long)var3_9), (Object)CommandDispatcherImpl.c("\u00f6", (long)-4289385892452114287L, (long)var3_9), (long)-4295821947615617248L, (long)var3_9);
        }
    }

    public CommandDispatcherImpl(CommandManager object) {
        CommandDispatcherImpl c_027B03 = object2;
        Object object2 = object;
        object = c_027B03;
        object();
        ((CommandDispatcherImpl)object).field445 = object2;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3C17;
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
                throw new RuntimeException("org/rusherhack/client/impl/CommandDispatcherImpl", exception);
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
            CommandDispatcherImpl.c[n2] = CommandDispatcherImpl.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CommandDispatcherImpl.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/CommandDispatcherImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3E42;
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
                throw new RuntimeException("org/rusherhack/client/impl/CommandDispatcherImpl", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            CommandDispatcherImpl.f[n2] = n3;
        }
        return f[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = CommandDispatcherImpl.b(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/CommandDispatcherImpl" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 31;
            case 1 -> 8;
            case 2 -> 28;
            case 3 -> 4;
            case 4 -> 53;
            case 5 -> 12;
            case 6 -> 7;
            case 7 -> 9;
            case 8 -> 17;
            case 9 -> 62;
            case 10 -> 48;
            case 11 -> 3;
            case 12 -> 42;
            case 13 -> 60;
            case 14 -> 59;
            case 15 -> 57;
            case 16 -> 35;
            case 17 -> 52;
            case 18 -> 47;
            case 19 -> 39;
            case 20 -> 55;
            case 21 -> 20;
            case 22 -> 0;
            case 23 -> 45;
            case 24 -> 54;
            case 25 -> 51;
            case 26 -> 36;
            case 27 -> 29;
            case 28 -> 46;
            case 29 -> 32;
            case 30 -> 61;
            case 31 -> 30;
            case 32 -> 14;
            case 33 -> 38;
            case 34 -> 40;
            case 35 -> 25;
            case 36 -> 49;
            case 37 -> 16;
            case 38 -> 44;
            case 39 -> 63;
            case 40 -> 11;
            case 41 -> 5;
            case 42 -> 6;
            case 43 -> 23;
            case 44 -> 22;
            case 45 -> 56;
            case 46 -> 1;
            case 47 -> 26;
            case 48 -> 15;
            case 49 -> 18;
            case 50 -> 37;
            case 51 -> 24;
            case 52 -> 41;
            case 53 -> 33;
            case 54 -> 21;
            case 55 -> 10;
            case 56 -> 19;
            case 57 -> 58;
            case 58 -> 34;
            case 59 -> 50;
            case 60 -> 43;
            case 61 -> 27;
            case 62 -> 2;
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
        CommandDispatcherImpl.i[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = h;
        h[0] = "wq\u0010ms3wq\u00071\u007f<m:\u0007/\u007f)jKVv&i";
        objectArray[1] = "I$E>U\u0013I$RbY\u001cSoR|Y\tT\u001e\u0000\"\f";
        objectArray[2] = "&Htwn*8@n8\u00030 Egu46#G";
        objectArray[3] = "y\u00146\u0017\u0005:\f4=\u0018\u0014um:6\u0013\u0010/\u0019";
        objectArray[4] = "\u0019\u001ff\u0006\fs\u0005\u0005dZ\u0016g\u0015\u0006/K\u0011t\u0013CbG\u0013k\u0017\u0003e\u0006\u000et\u0019\u000ed[\ro\u0018\n/k\u0011k\u001b\foL.t\u0019\u000ed[\ro\u0018\nRA\u0010m";
        objectArray[5] = Boolean.TYPE;
        CommandDispatcherImpl.i[5] = "java/lang/Boolean";
        objectArray[6] = " \u007fYm$\n<e[1>\u001e,f\u0010 9\r*#],;\u0012.cZm&\r n[0%\u0016!j\u0010\u00009\u0012\"lP'\u0006\r n[0%\u0016!jm*8\u0014k]L,5\u001a<~['\u0015\u0010\"`_-2";
        objectArray[7] = "-k_\u0001xr1q]]bf!r\u0016Lfn'wL\u0001cj2u\u0016\u0142";
        objectArray[8] = "eP\tg<{yJ\u000b;&oiI@*!|o\f\r&#ckL\ng\ragO\u000f'*CkL\u000f.+|";
        objectArray[9] = "\u0007D3$=&\fK\"kP&\fV6";
        objectArray[10] = ".yElFS0q_#%G4";
        objectArray[11] = "bmo /~ib~oDjkii5h}f";
        objectArray[12] = "~\u0010u\u00038Tb\nw_\"@r\t<N&Ht\ff\u0003#La\u000e<\u04d5";
        objectArray[13] = "iF";
        objectArray[14] = "B7dYEc^-f\u0005_wN.-\u0014[\u007fH+wYVfDkv\u0003^z^kl\u0015]sN1pYgzL<f\u0005~x]0w";
        objectArray[15] = "tg(\u001d/T\u007fh9RRLlo0\u001b";
        objectArray[16] = "1%5\u0001v :*$N*)=(&\u0003,b\u0016!7\b7(";
        objectArray[17] = "?~nk\u0007:4q\u007f$f4?z{~";
        objectArray[18] = "qw3KB\u001d\u0004W8DSReY3OW\b\u0011";
        objectArray[19] = "VQP\u0019\u001a\fJKRE\u0000\u0018ZH\u0019T\u0004\u0010\\MC\u0019\t\tP\rBC\u0001\u0015J\rXU\u0002\u001cZWD\u00198\u0015XZRE%\u001cJPVP\r";
        objectArray[20] = "M\u0010}J\u0005PQ\n\u007f\u0016\u001fDA\t4\u0007\u0018WGLy\u000b\u001aHC\f~J4JO\u000f{\n\u0013aC\u0016{";
        objectArray[21] = "\u0014x2[O}\bb0\u0007Ui\u0018a{\u0016Rz\u001e$6\u001aPe\u001ad1[tK\u0014g8\u0014Sl(e \u0007^m";
        objectArray[22] = ">\u0017\u001awfF>\u0017\r+jI$\\\r5j\\#-\\l=\u001e";
        objectArray[23] = "_v\u0006\u0005tC_v\u0011YxLE=\u0011GxYBLG\u0019,\u001a";
        objectArray[24] = "2\u000bbq\u000fh.\u0011`-\u0015|>\u0012+<\u0012o8Wf0\u0010p<\u0017aq>r0\u0014d1\u0019Y<\rd{0x)\u0011j;9|)\u0018";
        objectArray[25] = "_\r\f|R\u001bT\u0002\u001d3.\u0012S\u0000\u001f~\b\u001eC\t5m\u0019\u0005T\u0018\u0013r\u00122M\u000f\u001fm\b\u001eZ\u0002";
        objectArray[26] = "Uq\ft#=^~\u001d;Y9M\u007f\rto=Z";
        objectArray[27] = "hYC\u0017h5tCAKr!d@\nZu2b\u0005GVw-fE@\u0017j2hHAJi)iL\nzu-jJJ]J2hHAJi/u";
        objectArray[28] = "\"?99\u001fa>%;e\u0005u.&pt\u0002f(c=x\u0000y,#:9,v>9,v\u000e`\u000e\"3z\fz)";
        objectArray[29] = "P\u001ex<e|L\u0004z`\u007fh\\\u00071qx{ZB|}zd^\u0002{<rq\\\tof~fQ\u001f1GybQ\u0003h|TfR\u0001~|sLG\u000fzbc`P\u0002";
        objectArray[30] = "\u0012Ip\b/K\fAjGN\\\u0012Me\u001dr";
        objectArray[31] = "\u001a+V\u0019\u0015\u0013\u00061TE\u000f\u0007\u00162\u001fT\b\u0014\u0010wRX\n\u000b\u00147U\u0019\u0017\u0014\u001a:TD\u0014\u000f\u001b>\u001ft\b\u000b\u00188_S7\u0014\u001a:TD\u0014\u000f\u001b>b^\t\rQ\u0014TC\u000f\t\u0011\tCX\u0004\u0003\u0006*^E";
        objectArray[32] = Integer.TYPE;
        CommandDispatcherImpl.i[32] = "java/lang/Integer";
        objectArray[33] = "|V+<\u007f\u001e|V<`s\u0011f\u001d<~s\u0004alm''O";
        objectArray[34] = "@'@PB@^/Z\u001f \\Y2";
        objectArray[35] = "\u0007l\u0013H}l\u001bv\u0011\u0014gx\u000buZ\u0005`k\r0\u0017\tbt\tp\u0010HLv\u0005s\u0015\bkL\u001cw\u0018\u0015";
        objectArray[36] = ";\u0010\u0011VS1'\n\u0013\nI%7\tX\u001bN61L\u0015\u0017L)5\f\u0012VD<7\u0007\u0006\fH+:\u0011X;N)9\u0003\u0018\u001cd<7\u0007\u0006\fH+:";
        objectArray[37] = "3 LS0\u00168/]\u001cS\u001b-)";
        objectArray[38] = "\u001b-7w~\u001d\u0005%-86\u001d\u001f/5\u007f?\u0006_\u000f.x#\u001d\u001c)3";
        objectArray[39] = Void.TYPE;
        CommandDispatcherImpl.i[39] = "java/lang/Void";
        objectArray[40] = "+\u0016\u0000zrI5\u001e\u001a5\u0010U/\u001c\u0013\u007f\u0014]2\u001f;z,";
        objectArray[41] = "<\u0014o\u0006Z\f \u000emZ@\u00180\r&KG\u000b6HdGO\u001e:\bo\u0006a5<\u0001oMZ";
        objectArray[42] = "nMj\u000f\u0006:rWhS\u001c.bT#B\u001b=d\u0011aN\u0013(hQj\u000f=\u0003nX";
        objectArray[43] = "\"8WL;\bW\u0018\\C*G6\u0016WH.\u001dB";
        objectArray[44] = "-\u0002Gk1;1\u0018E7+/!\u001b\u000e&,<'^C*.##\u001eDk&6!\u0015P1*!,\u0003\u000e\u0013\"\"+\u0014A1*!,5X&&>6\u0019O+";
        objectArray[45] = "6\u0019#\u0001_nC9(\u000eN!\"7#\u0005J{V";
        objectArray[46] = " \u007f:I\bD!*gSeZ.iFE\u001eN*zn(\u000f\r/~gG\nH/+\u0003";
        objectArray[47] = "1\u0010@Mv\r?T\u001a@M\u0014t&\u0003P,\u001ai\u0006\u0012O ;u\b\u001d+s\n7\tCS}Nm\u0004x\u0017w\r>\bGN3\u001a7o";
        objectArray[48] = "h\u000f.A\b}}StZryj\u0010sF\u001eK=S-\u0010I\u001cmT\u007fJ\u0016sh\u0011\u007f\u001frsdQs[\u0013f8\u000bh!";
        objectArray[49] = "\u0016B\u0001,\u0012=_\t\u00078i|'Z_9\u00024H_\u001a9WPM\b\u000b>\r?HM\u000bki";
        objectArray[50] = "\u0017\u001fi\u0003N!U\u0018srV1TA~\u001ede\u0010\u0010$B3:BL)\u0003S7T\\{r\fbXPd\u000fNeB!";
        objectArray[51] = "xkF^\u001bp#iG\u0003#otlXYN\u000ey}CH@0v\"Q]#pn`EWHr((\u0002:Han`\\\u0004G>|u?";
        objectArray[52] = "u\u001d}\u0014:\u0011,\u0011\"\u001fYWr\u001ewf<\u001c,\u0012sY Lk\u001d\u001a";
        objectArray[53] = "\u000eA\u001eTQ\u0015X\u0019Y\u0000(YbB\u0019\u0005C\u0011\rG\\\u0005\u0016u\b\u0010M\u0002L\u001a\rUMW(";
        objectArray[54] = "`w\u00191i\\k ^}\u0002_6fmfgU2|JMkL2\u001aK;<\rcwZ:xM[";
        objectArray[55] = "RB\u001bt g\u0005P\u001aj\u0011xVXEjxzR<I</;\u0007QX=k{?\u0000\u001e~ a\u0000YZi)\u0006";
        objectArray[56] = "l,\u0011DbL |[R\u0003\u046cQs\u001eZr],1\u0019@";
        objectArray[57] = "\u000b\fK3\n\u001f\u001d\u000f\\+4\u001e\u0013SP,X=\tUK4o\u0014\u0015HD84YIL\u001c/\u000b\u0000\r[\u0015H";
        objectArray[58] = "c\u000bI\\6\u0016\"\u0002I\u001aS\u00063\u0005l^>\u0007?\t4Nk\u00055\u001d[K.\u0005`y";
        objectArray[59] = "n\u000b\u0003l#'hPIoI>v\\;pydiS\u0004l)#f:^%v%~\u0005Bu1*\u0017_\u000b*72(C[m8[";
        objectArray[60] = "l\u001fQ\n*4z\u001cF\u0012\u0014!y[r\u001co5}HZq~vxLS\u001e{3x\u00197";
        objectArray[61] = "D\u0014vhGE\u001d\u0018)c$\u0016E\u001f\\sO\u0018\"\u001cl|_EX\u0006|&IxX\u000bi\"G\u0006O\u0003}&$";
        objectArray[62] = "\u0019\u0000?&K_\u0003]6~*\u000f\u0011D\f*P\u001b\u0011T\u001d9E\u001d\u0019U2?Q`\u0006H:|X\u0001\u0002\u0001(/*";
        objectArray[63] = "-_lzN\u001aw\u0006<$5[{\u000b|)N%(Wg'QKy\nf;5";
        objectArray[64] = "%\r<eP+c\u0004+8k=p\u001a\"7\u0007\fc\u000f$?\u0006#e\u001bYe[('\u001bf?\u0002xy`";
        objectArray[65] = "-ffEc28:<^\u00196/y;Bu\u0004{=k\u0018#S,kcHg3=f'N\u0019<!8;_x)}b %";
        objectArray[66] = "66WIX8o:\bB;j=;0^\u000b:..\u000fB[}!G[TGw3yT\u000bUbP";
        objectArray[67] = "C5\u0005~Q`C\"\u0000fhiI#\u0015m\u0001zI\u001e\tq\u0014oT\u0001\u0019l\u0014\u0006I\u007fF*PkX~\u0002jh:\u001e=IpWcZ*@\u0017T<\\t\u001f(\rxK}xrX9Z,Gn\b~UE\u001ef\u000ftGxGjP\u007f$";
        objectArray[68] = "=1@q.18t@$J?,DIb6/W5\u0016b{9hlRur^";
        objectArray[69] = ":RO]s])\u001b\\\u0001C_!M^\n8\\\u0010MP\u0002*A7*\b\u0015>_>UI\u001c>\u0019[@\r\u000b(C4EH\u000b}'`G\nW(Kk\u0010M\u001bC";
        objectArray[70] = "fW/\rz\u0002c\u0012/X\u001e\u0003k\u0015&\u000fbmfW/\rz\u0002c\u0012/X\u001e\u0013p\u001d9\u000bu\u00116U~ftU`\u0004'\tq\u0010`QC";
        objectArray[71] = "tt\u0005$a'6s\u001fUr;&.\u0019\u0002&fptMU#d;;\b(ac!";
        objectArray[72] = "~I3=\n68@$`13%A3kW4\u000eM*k15x\u001ak:\\$y^+\u0002";
        objectArray[73] = "F\b\u001bo>\"^D\u001a$_tJDc8$`NWKU5#KSB:0fK\u0006&";
        objectArray[74] = "y#WOA\u0006;$M>Y\u0016:}@RkB~,\u0018\u0001<B,oU\u0003P\u001e>w]>\u0003E6lZCAB,\u001d";
        objectArray[75] = "s_la]7v\u001al49&p\u0003}g~6\u0019\fovK;'\u00030d^Xs_la]7v\u001al49";
        objectArray[76] = "\u00160}R\u001e\u0019\u001dg:\u001eu\u001bL;#\u0019\u0015u\u0011g:S\u0012JH#-ZuI@8}Y\u001b\u000fI/ b";
        objectArray[77] = "@PxDzt\f\u00002R\u001b\u0433}\r;Wc}\u0002L2W%";
        objectArray[78] = "=i\u0013z\u0002jce\bx`-3n\u0012|\u001a:\u0018p\t[\u001d3:\u0017\u0004r\u001c%=)\u000b-\u000e0^|\u0000a\u00124`s_s\u0007W";
        objectArray[79] = "m\u000eFl\u001a\u0007!^\fz{\u010dP\u0003\t=\tZ1T\u001b<\u0017k:V\u001bi\u001f\u0004?\u0013\u001b<{\u0005>V\u001a|\u001b\u00143\u0012\u001c\u0002";
        objectArray[80] = "$d)E \u0004>9 \u001dAT, \bI:V\r1:\\!;$l}^(\u00048<:QA";
        objectArray[81] = "%3\u001e\u001ch\u0018icT\n\t\u023d\u0018>QM{EyiCLetrkC\u0019m\u001bw.CL\t\u001avkB\fi\u000b{/Dr";
        objectArray[82] = "\t[\u0003'Y$E\u000bI18!4\u0004H&\u0007%TI_$YH\u000bA]vU(FV_(8";
        objectArray[83] = "/=|UBk/*yM{u2*jQ\u0000v\u00017nA\u001e`.1z<\u00115$&eS\u0014p$s\u0001\u0000Auy*>Y\u0005bpMgM\u001c\u007f+p>ACtH";
        objectArray[84] = "Mz\\\u0003eQX&\u0006\u0018\u001fUOe\u0001\u0004sg\u0018&_R!0\u001d'\u0011\u0012bM_ \u000bcpS\u001fy\u001b\u0002e\u000fEba";
        objectArray[85] = "8($L:))%`JD,;:|F(\u001ej} \u001e|I<~pJ &9;p\u001fD&5{|[%3i!g!";
        objectArray[86] = "H>-@H\\\u0013<,\u001dpMO;\u000eI\f_X!\bU\bO\"y+\u001c\u0016\u0019ZwoF\u001b\"";
        objectArray[87] = "\u0006m%A?\u0002\u0010n2Y\u0001\u0017\u0013)\b]g\u0004\u0013%?::\u0015Ae(V1B\u0006)C";
        objectArray[88] = "G\u0019=r'\n\u0006\u0010=4B\u001a\u0017\u0017\u0004m-\u001a\u0017\u0011@vz\r\u001dU|3<\r@k";
        objectArray[89] = "J\u0015/},+\u001bH.aH9\u0017d3d!4pS5l2(\u001bQs$uE";
        objectArray[90] = ">c[X#\n=5\u0003TS\u00158p\\AS\u0012zfP_<\u0017?f\u0005;-\u00040pVP/Bx7;A=\u0000ziEV5\u0014~\n";
        objectArray[91] = "\u0001/n\u007fjP\nx)3\u0001SW>\u001a2{FW$-\u0002g@@3Q*9W_#n0d^\u0007B";
        objectArray[92] = "\\9\u0017\tbs\u0000+\u000f\u0001_q\u0004>\u0001\u0017\b&]m\\{fu\u0017!X\u0017:g\u000f)";
        objectArray[93] = "\u0013%-^JaZprNv\u015f#q!H\u000fjO*7K\u0015\f";
        objectArray[94] = "c\u001dpo:)gTb<H3x\u001fsP-x&\u0013wo1(a\u001c\u001e";
        objectArray[95] = "'u$R-V,\"c\u001eFUqdP\u0005#_u~w9:@}~tb,\u0002ps\u007f\r)Gp&\u001b";
        objectArray[96] = "P\u0004iU&cU\u0017hVMeR\u00029U!\u0000U\u0007 Vu~\u000e\u0005!\u000bM";
        objectArray[97] = "C<\u0006sEqX;\u0018 | S!;t\u00074W2\u0013\u0019\u0016wR6\u001av\u00132Rc~";
        objectArray[98] = "\u0014*UcgQ\b>\t}\u001cY\u0019=xuaM\u0019AR,!\f\u0015xJ` Gt";
        objectArray[99] = "B\u001d;2`SS\u001c\u007frXQB[Nh=[FAi\u000f:OT]f~$PED\u0005";
        objectArray[100] = "L4AVjd]9\u0005P\u0014aO&\u0019\\xS\u001eaE\u0004/\u0004M9D[neXe\u001e@\u0014";
        objectArray[101] = "7_cpcKqVt-X@fNf(4ibNoO7_;Um,2L:V\u0006";
        Object[] objectArray2 = objectArray;
        objectArray[102] = "\u0004AG0'mEHGvB}TOq/'wPUV\u00108uR^A3%h9RB2x\"CA\u000b!$\u0012";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = CommandDispatcherImpl.a(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                CommandDispatcherImpl.h[n] = clazz = Class.forName(i[n]);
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
        Field field = CommandDispatcherImpl.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = CommandDispatcherImpl.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = CommandDispatcherImpl.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandDispatcherImpl.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandDispatcherImpl.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandDispatcherImpl.a(clazz3, string2, clazz2)) != null) {
                    CommandDispatcherImpl.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandDispatcherImpl.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandDispatcherImpl.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandDispatcherImpl.b(1266207207072756L, 0L);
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
        Method method = CommandDispatcherImpl.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = CommandDispatcherImpl.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = CommandDispatcherImpl.a(l, l2);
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
                clazz3 = CommandDispatcherImpl.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandDispatcherImpl.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandDispatcherImpl.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandDispatcherImpl.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandDispatcherImpl.b(1266207207072756L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandDispatcherImpl.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandDispatcherImpl.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandDispatcherImpl.b(1266207207072756L, 0L);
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
            if (c == 'c' || c == '\u00a3' || c == '\u00f6' || c == 'e') {
                field = CommandDispatcherImpl.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'c' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a3' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f6' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = CommandDispatcherImpl.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'b' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ca' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = CommandDispatcherImpl.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/CommandDispatcherImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(CommandDispatcherImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CommandDispatcherImpl.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(CommandDispatcherImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

