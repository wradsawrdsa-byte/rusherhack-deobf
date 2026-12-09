/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonObject
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.io.File;
import java.io.FileWriter;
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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.command.FeatureCommand;
import org.rusherhack.client.api.feature.hud.IHudElement;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CommandImpl
extends Command {
    private static final File field106;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private String field564(INamed iNamed) {
        INamed iNamed2;
        long l;
        block4: {
            block5: {
                l = b ^ 0x1FAF4C32F1E1L;
                CallSite callSite = CommandImpl.b("\u00e4", (long)-8780014336644485556L, (long)l);
                CommandImpl c_201A79 = iNamed3;
                INamed iNamed3 = iNamed;
                iNamed = c_201A79;
                try {
                    try {
                        iNamed2 = iNamed3;
                        if (callSite == null) break block4;
                        if (!(iNamed2 instanceof IReferenceable)) break block5;
                    }
                    catch (RuntimeException runtimeException) {
                        throw CommandImpl.b("\u00e4", (Object)runtimeException, (long)-8785437432644188551L, (long)l);
                    }
                    return CommandImpl.b("\u00d8", (Object)iNamed3, (long)-8783702881899021797L, (long)l);
                }
                catch (RuntimeException runtimeException) {
                    throw CommandImpl.b("\u00e4", (Object)runtimeException, (long)-8785437432644188551L, (long)l);
                }
            }
            iNamed2 = iNamed3;
        }
        return CommandImpl.b("\u00d8", (Object)CommandImpl.b("\u00d8", (Object)CommandImpl.b("\u00d8", (Object)iNamed2, (long)-8784711310843879014L, (long)l), (long)-8780804282027256776L, (long)l), (Object)CommandImpl.b("\u00e4", "4", (long)-8780449421006659836L, (long)l), (Object)CommandImpl.b("\u00e4", "K", (long)-8780449421006659836L, (long)l), (long)-8778719396204216646L, (long)l);
    }

    @CommandExecutor
    private void field577() {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        IModule iModule;
        AbstractCommand abstractCommand;
        long l = b ^ 0x24CFBEEBDFCFL;
        CommandImpl c_201A79 = abstractCommand;
        JsonObject jsonObject = new JsonObject();
        CallSite callSite = CommandImpl.b("\u00e4", (long)-6338495305256877982L, (long)l);
        long unused0 = 0x64610EB491667142L ^ l;
        JsonObject jsonObject2 = jsonObject;
        long unused1 = 0x74ACC297C2773F0DL ^ l;
        CommandImpl.b("\u00d8", (Object)jsonObject2, (Object)CommandImpl.b("\u00e4", "b f6}*z", (long)-6337786622657679062L, (long)l), (Object)CommandImpl.b("Q", (long)-6326151525621620847L, (long)l), (long)-6338201021405583689L, (long)l);
        CommandImpl.b("\u00d8", (Object)jsonObject2, (Object)CommandImpl.b("\u00e4", "!u1q", (long)-6337786622657679062L, (long)l), (Object)CommandImpl.b("\u00d8", (Object)CommandImpl.b("\u00e4", (Object)CommandImpl.b("\u00e4", (long)-6324442596436854600L, (long)l), (long)-6337723096938041307L, (long)l), (long)-6326249885397253138L, (long)l), (long)-6338201021405583689L, (long)l);
        CallSite callSite2 = CommandImpl.b("\u00d8", (Object)CommandImpl.b("\u00d8", (Object)CommandImpl.b("Q", (long)-6337923586352892096L, (long)l), (long)-6325062352052644413L, (long)l), (long)-6340866907566777632L, (long)l);
        CallSite callSite3 = callSite;
        Object object5 = new JsonObject();
        callSite2 = CommandImpl.b("\u00d8", (Object)callSite2, (long)-6323810365899462389L, (long)l);
        block6: while (true) {
            CallSite callSite4 = callSite2;
            block7: while (CommandImpl.b("\u00d8", (Object)callSite4, (long)-6339310839436014756L, (long)l) != false) {
                Object object6;
                CallSite callSite5 = CommandImpl.b("\u00d8", (Object)callSite2, (long)-6339799129969961243L, (long)l);
                do {
                    if (!((iModule = (IModule)((Object)callSite5)) instanceof Module)) continue block6;
                    object4 = (Module)iModule;
                    abstractCommand = new JsonObject();
                    long unused2 = 0x74AF0BAC0E59F67DL ^ l;
                    CommandImpl c_201A792 = abstractCommand;
                    long unused4 = 0x62D8101EE1ADE7A5L ^ l;
                    unused4 = 0x2E2D4AC9B2965446L ^ l;
                    CommandImpl.b("\u00d8", (Object)abstractCommand, (Object)CommandImpl.b("\u00e4", "+u(q", (long)-6337786622657679062L, (long)l), (Object)CommandImpl.b("\u00d8", (Object)object4, (long)-6337205223312068137L, (long)l), (long)-6338201021405583689L, (long)l);
                    CommandImpl.b("\u00d8", (Object)c_201A792, (Object)CommandImpl.b("\u00e4", "p g&f,d1}*z", (long)-6337786622657679062L, (long)l), (Object)CommandImpl.b("\u00d8", (Object)object4, (long)-6324463584764525144L, (long)l), (long)-6338201021405583689L, (long)l);
                    CommandImpl.b("\u00d8", (Object)c_201A792, (Object)CommandImpl.b("\u00e4", "<enc:698cc99d>", (long)-6337786622657679062L, (long)l), (Object)CommandImpl.b("\u00d8", (Object)CommandImpl.b("\u00d8", (Object)object4, (long)-6337852320054974306L, (long)l), (long)-6338965254943367462L, (long)l), (long)-6338201021405583689L, (long)l);
                    object3 = new JsonArray();
                    callSite5 = CommandImpl.b("\u00d8", (Object)CommandImpl.b("\u00d8", (Object)object4, (long)-6325163018302385056L, (long)l), (long)-6323810365899462389L, (long)l);
                } while (callSite3 == null);
                object2 = callSite5;
                CallSite callSite6 = object2;
                while (CommandImpl.b("\u00d8", (Object)callSite6, (long)-6339310839436014756L, (long)l) != false) {
                    object = (Setting)((Object)CommandImpl.b("\u00d8", (Object)object2, (long)-6339799129969961243L, (long)l));
                    object6 = new JsonObject();
                    callSite4 = object2;
                    JsonObject jsonObject3 = object6;
                    CommandImpl.b("\u00d8", (Object)c_201A79, (Object)object, (Object)jsonObject3, (long)-6339903909938612429L, (long)l);
                    CommandImpl.b("\u00d8", (Object)object3, (Object)jsonObject3, (long)-6340194751070422347L, (long)l);
                    if (callSite3 == null) continue block7;
                }
                long unused5 = 0x296C98CA03A3ADBL ^ l;
                CommandImpl.b("\u00d8", (Object)abstractCommand, (Object)CommandImpl.b("\u00e4", "6q1`,z\"g", (long)-6337786622657679062L, (long)l), (Object)object3, (long)-6323868206758547834L, (long)l);
                object2 = CommandImpl.b("\u00d8", (Object)CommandImpl.b("\u00d8", (Object)CommandImpl.b("Q", (long)-6337923586352892096L, (long)l), (long)-6339951289927427271L, (long)l), (Object)CommandImpl.b("\u00d8", (Object)object4, (long)-6337035680523157477L, (long)l), (long)-6325472201876303286L, (long)l);
                if (object2 != null) {
                    object = new JsonArray();
                    boolean bl = 2 ^ 3;
                    object6 = CommandImpl.b("\u00e4", (Object)object2, (boolean)bl, (boolean)bl, (long)-6323193614205375303L, (long)l);
                    Object object7 = object;
                    CommandImpl.b("\u00e4", (Object)object7, (long)-6324707838540779912L, (long)l);
                    CommandImpl.b("\u00d8", (Object)object6, arg_0 -> ((JsonArray)object7).add(arg_0), (long)-6338718659921987547L, (long)l);
                    long unused6 = 0x1DCD460B8079CC09L ^ l;
                    CommandImpl.b("\u00d8", (Object)abstractCommand, (Object)CommandImpl.b("\u00e4", "&{(y$z!g", (long)-6337786622657679062L, (long)l), (Object)object, (long)-6323868206758547834L, (long)l);
                }
                CommandImpl.b("\u00d8", (Object)object5, (Object)CommandImpl.b("\u00d8", (Object)object4, (long)-6337035680523157477L, (long)l), (Object)abstractCommand, (long)-6323868206758547834L, (long)l);
                callSite4 = callSite2;
            }
            break;
        }
        long unused7 = 0x6F0B17F45294967FL ^ l;
        CommandImpl.b("\u00d8", (Object)jsonObject, (Object)CommandImpl.b("\u00e4", "y*p0x g", (long)-6337786622657679062L, (long)l), (Object)object5, (long)-6323868206758547834L, (long)l);
        callSite2 = CommandImpl.b("\u00d8", (Object)CommandImpl.b("\u00d8", (Object)CommandImpl.b("Q", (long)-6337923586352892096L, (long)l), (long)-6339951289927427271L, (long)l), (long)-6336727897700353921L, (long)l);
        iModule = new JsonObject();
        object4 = CommandImpl.b("\u00d8", (Object)callSite2, (long)-6323810365899462389L, (long)l);
        block10: while (true) {
            block20: {
                Object object8 = object4;
                block11: while (true) {
                    Object object9 = CommandImpl.b("\u00d8", (Object)object8, (long)-6339310839436014756L, (long)l);
                    block12: while (object9 != false) {
                        abstractCommand = (AbstractCommand)((Object)CommandImpl.b("\u00d8", (Object)object4, (long)-6339799129969961243L, (long)l));
                        if (abstractCommand.equals(c_201A79)) continue block10;
                        object9 = abstractCommand instanceof FeatureCommand;
                        if (callSite3 == null) continue;
                        try {
                            if (object9 != false) {
                                object8 = object4;
                                continue block11;
                            }
                        }
                        catch (Exception exception) {
                            throw CommandImpl.b("\u00e4", (Object)exception, (long)-6323651653798205353L, (long)l);
                        }
                        object3 = new JsonObject();
                        long unused8 = 0x2E2D4AC9B2965446L ^ l;
                        CommandImpl.b("\u00d8", (Object)object3, (Object)CommandImpl.b("\u00e4", "+u(q", (long)-6337786622657679062L, (long)l), (Object)CommandImpl.b("\u00d8", (Object)abstractCommand, (long)-6338308875495236143L, (long)l), (long)-6338201021405583689L, (long)l);
                        object2 = new JsonArray();
                        object = CommandImpl.b("\u00d8", (Object)abstractCommand, (long)-6338747785992356117L, (long)l);
                        int n = ((CallSite)object).length;
                        int n2 = 3 & 4;
                        while (n2 < n) {
                            int n3;
                            object5 = object[n3];
                            CommandImpl.b("\u00d8", (Object)object2, (Object)object5, (long)-6325292937018813840L, (long)l);
                            object9 = ++n3;
                            if (callSite3 == null) continue block12;
                        }
                        long unused10 = 0x62D8101EE1ADE7A5L ^ l;
                        unused10 = 0x7FB18F4BE2E43BDBL ^ l;
                        CommandImpl.b("\u00d8", (Object)object3, (Object)CommandImpl.b("\u00e4", "u)}$g g", (long)-6337786622657679062L, (long)l), (Object)object2, (long)-6323868206758547834L, (long)l);
                        CommandImpl.b("\u00d8", (Object)object3, (Object)CommandImpl.b("\u00e4", "p g&f,d1}*z", (long)-6337786622657679062L, (long)l), (Object)CommandImpl.b("\u00d8", (Object)abstractCommand, (long)-6340792999123203101L, (long)l), (long)-6338201021405583689L, (long)l);
                        object = CommandImpl.b("\u00d8", (Object)CommandImpl.b("\u00d8", (Object)CommandImpl.b("Q", (long)-6337923586352892096L, (long)l), (long)-6339951289927427271L, (long)l), (Object)abstractCommand, (long)-6338600335594034797L, (long)l);
                        if (object != null) {
                            JsonArray jsonArray = new JsonArray();
                            boolean bl = 2 ^ 3;
                            CallSite callSite7 = CommandImpl.b("\u00e4", (Object)object, (boolean)bl, (boolean)bl, (long)-6323193614205375303L, (long)l);
                            JsonArray jsonArray2 = jsonArray;
                            CommandImpl.b("\u00e4", (Object)jsonArray2, (long)-6324707838540779912L, (long)l);
                            CommandImpl.b("\u00d8", (Object)callSite7, arg_0 -> ((JsonArray)jsonArray2).add(arg_0), (long)-6338718659921987547L, (long)l);
                            long unused11 = 0x6EFB6AE4EC310FA0L ^ l;
                            CommandImpl.b("\u00d8", (Object)object3, (Object)CommandImpl.b("\u00e4", "6m+`$l", (long)-6337786622657679062L, (long)l), (Object)jsonArray, (long)-6323868206758547834L, (long)l);
                        }
                        CommandImpl.b("\u00d8", (Object)iModule, (Object)CommandImpl.b("\u00d8", (Object)abstractCommand, (long)-6325758139457788170L, (long)l), (Object)object3, (long)-6323868206758547834L, (long)l);
                        object8 = object4;
                        continue block11;
                    }
                    break;
                }
                long unused12 = 0xEA170F82F82340BL ^ l;
                CommandImpl.b("\u00d8", (Object)jsonObject, (Object)CommandImpl.b("\u00e4", "&{(y$z!g", (long)-6337786622657679062L, (long)l), (Object)iModule, (long)-6323868206758547834L, (long)l);
                object4 = CommandImpl.b("\u00d8", (Object)CommandImpl.b("\u00d8", (Object)CommandImpl.b("Q", (long)-6337923586352892096L, (long)l), (long)-6323722290425118782L, (long)l), (long)-6340250096290614625L, (long)l);
                abstractCommand = new JsonObject();
                object3 = CommandImpl.b("\u00d8", (Object)object4, (long)-6323353463109962085L, (long)l);
                CallSite callSite7 = object3;
                block14: while (CommandImpl.b("\u00d8", (Object)callSite7, (long)-6339310839436014756L, (long)l) != false) {
                    object2 = (IHudElement)((Object)CommandImpl.b("\u00d8", (Object)object3, (long)-6339799129969961243L, (long)l));
                    object = new JsonObject();
                    long unused13 = 0x62D8101EE1ADE7A5L ^ l;
                    CallSite callSite8 = object;
                    long unused14 = 0x2E2D4AC9B2965446L ^ l;
                    CommandImpl.b("\u00d8", (Object)callSite8, (Object)CommandImpl.b("\u00e4", "+u(q", (long)-6337786622657679062L, (long)l), (Object)CommandImpl.b("\u00d8", (Object)object2, (long)-6337064280511841132L, (long)l), (long)-6338201021405583689L, (long)l);
                    CommandImpl.b("\u00d8", (Object)callSite8, (Object)CommandImpl.b("\u00e4", "description", (long)-6337786622657679062L, (long)l), (Object)CommandImpl.b("\u00d8", (Object)object2, (long)-6340485910848881938L, (long)l), (long)-6338201021405583689L, (long)l);
                    JsonArray jsonArray = new JsonArray();
                    if (callSite3 != null) {
                        CallSite callSite9 = CommandImpl.b("\u00d8", (Object)CommandImpl.b("\u00d8", (Object)object2, (long)-6340651497861812599L, (long)l), (long)-6323810365899462389L, (long)l);
                        while (CommandImpl.b("\u00d8", (Object)callSite9, (long)-6339310839436014756L, (long)l) != false) {
                            object5 = (Setting)((Object)CommandImpl.b("\u00d8", (Object)callSite2, (long)-6339799129969961243L, (long)l));
                            iModule = new JsonObject();
                            try {
                                callSite7 = callSite2;
                                IModule iModule2 = iModule;
                                CommandImpl.b("\u00d8", (Object)c_201A79, (Object)object5, (Object)iModule2, (long)-6339903909938612429L, (long)l);
                                CommandImpl.b("\u00d8", (Object)jsonArray, (Object)iModule2, (long)-6340194751070422347L, (long)l);
                                if (callSite3 == null) continue block14;
                            }
                            catch (Exception exception) {
                                throw CommandImpl.b("\u00e4", (Object)exception, (long)-6323651653798205353L, (long)l);
                            }
                        }
                        long unused15 = 0x363034A574F019AFL ^ l;
                        CommandImpl.b("\u00d8", (Object)object, (Object)CommandImpl.b("\u00e4", "6q1`,z\"g", (long)-6337786622657679062L, (long)l), (Object)jsonArray, (long)-6323868206758547834L, (long)l);
                        callSite7 = object3;
                        CommandImpl.b("\u00d8", (Object)abstractCommand, (Object)CommandImpl.b("\u00d8", (Object)object2, (long)-6325212235936149580L, (long)l), (Object)object, (long)-6323868206758547834L, (long)l);
                        continue;
                    }
                    break block20;
                }
                long unused16 = 0x255F5E5BFF43FE76L ^ l;
                CommandImpl.b("\u00d8", (Object)jsonObject, (Object)CommandImpl.b("\u00e4", "hudElements", (long)-6337786622657679062L, (long)l), (Object)abstractCommand, (long)-6323868206758547834L, (long)l);
            }
            try {
                object3 = CommandImpl.b("\u00d8", (Object)CommandImpl.b("Q", (long)-6323993375595413609L, (long)l), (Object)new FileWriter((File)((Object)CommandImpl.b("Q", (long)-6324344800526596226L, (long)l))), (long)-6340770592651946245L, (long)l);
                CommandImpl.b("\u00d8", (Object)CommandImpl.b("Q", (long)-6323993375595413609L, (long)l), (Object)jsonObject, (Object)object3, (long)-6324608737210922478L, (long)l);
                CommandImpl.b("\u00d8", (Object)object3, (long)-6340929967331732188L, (long)l);
                return;
            }
            catch (Exception exception) {
                long unused17 = 0x60D3015D84682FF7L ^ l;
                Object[] objectArray = new Object[4 ^ 5];
                objectArray[5 >> 3] = exception;
                CommandImpl.b("\u00d8", (Object)CommandImpl.b("Q", (long)-6339616207847410981L, (long)l), (Object)CommandImpl.b("\u00e4", "Failed to dump client data", (long)-6337786622657679062L, (long)l), (Object)objectArray, (long)-6338821817493061202L, (long)l);
                return;
            }
            break;
        }
    }

    private void field518(Setting<?> setting, JsonObject jsonObject) {
        block25: {
            CallSite callSite;
            CommandImpl c_201A79;
            long l;
            block23: {
                block24: {
                    CommandImpl c_201A792;
                    CallSite callSite2;
                    Object object;
                    Object object2;
                    Setting setting2;
                    CallSite callSite3;
                    CommandImpl c_201A793;
                    CallSite callSite4;
                    block27: {
                        int n;
                        block21: {
                            Setting<?> setting3;
                            block22: {
                                block20: {
                                    Setting<?> setting4;
                                    block26: {
                                        Object object3;
                                        block18: {
                                            block19: {
                                                int n2;
                                                l = b ^ 0x6DBE699CA0CDL;
                                                callSite4 = CommandImpl.b("\u00e4", (long)-2951144822052110496L, (long)l);
                                                c_201A793 = c_201A794;
                                                CommandImpl c_201A794 = new JsonObject();
                                                long unused0 = 0x5F8B39834EA6C43BL ^ l;
                                                Setting<?> setting5 = setting;
                                                object3 = setting5;
                                                CommandImpl.b("\u00d8", (Object)c_201A794, (Object)CommandImpl.b("\u00e4", "+u(q", (long)-2951579777545056728L, (long)l), (Object)CommandImpl.b("\u00d8", setting5, (long)-2939465297101227799L, (long)l), (long)-2951996644214875723L, (long)l);
                                                callSite3 = CommandImpl.b("\u00d8", setting5, (long)-2953277385033692892L, (long)l);
                                                try {
                                                    if (callSite4 == null) break block18;
                                                    if (!(object3 instanceof EnumSetting)) break block19;
                                                }
                                                catch (RuntimeException runtimeException) {
                                                    throw CommandImpl.b("\u00e4", (Object)runtimeException, (long)-2936442464711698603L, (long)l);
                                                }
                                                setting2 = (EnumSetting)setting;
                                                long unused1 = 0xD5DE5E6DF5417ACL ^ l;
                                                callSite3 = "(Enum) " + (String)((Object)callSite3);
                                                object2 = new JsonObject();
                                                object = new JsonArray();
                                                callSite2 = CommandImpl.b("\u00d8", (Object)setting2, (3 & 5) != 0, (long)-2952231691422088211L, (long)l);
                                                int n3 = ((CallSite)callSite2).length;
                                                int n4 = n2 = 5 >> 3;
                                                while (n4 < n3) {
                                                    CallSite callSite5 = callSite2[n2];
                                                    JsonObject jsonObject2 = new JsonObject();
                                                    try {
                                                        long unused2 = 0x2E2D03B865E12B44L ^ l;
                                                        CallSite callSite6 = callSite5;
                                                        CommandImpl.b("\u00d8", (Object)jsonObject2, (Object)CommandImpl.b("\u00e4", "+u(q", (long)-2951579777545056728L, (long)l), (Object)callSite6, (long)-2951996644214875723L, (long)l);
                                                        CommandImpl.b("\u00d8", (Object)object2, (Object)callSite6, (Object)jsonObject2, (long)-2936538070764072572L, (long)l);
                                                        n = ++n2;
                                                        if (callSite4 != null) {
                                                            continue;
                                                        }
                                                        break block20;
                                                    }
                                                    catch (RuntimeException runtimeException) {
                                                        throw CommandImpl.b("\u00e4", (Object)runtimeException, (long)-2936442464711698603L, (long)l);
                                                    }
                                                }
                                                CommandImpl.b("\u00d8", (Object)object, (Object)object2, (long)-2953988591571581513L, (long)l);
                                                long unused3 = 0x5334D3226D78E717L ^ l;
                                                CommandImpl c_201A795 = c_201A794;
                                                long unused4 = 0x2C620E651ED6651BL ^ l;
                                                long unused5 = 0x72E351A82D680643L ^ l;
                                                long unused6 = 0x2F62E33153B7453BL ^ l;
                                                CommandImpl.b("\u00d8", (Object)c_201A794, (Object)CommandImpl.b("\u00e4", "1m5q", (long)-2951579777545056728L, (long)l), (Object)CommandImpl.b("\u00e4", "Enum", (long)-2951579777545056728L, (long)l), (long)-2951996644214875723L, (long)l);
                                                CommandImpl.b("\u00d8", (Object)c_201A795, (Object)CommandImpl.b("\u00e4", "q+a([5`,{+g", (long)-2951579777545056728L, (long)l), (Object)object, (long)-2936538070764072572L, (long)l);
                                                CommandImpl.b("\u00d8", (Object)c_201A795, (Object)CommandImpl.b("\u00e4", "<enc:78a5c127>", (long)-2951579777545056728L, (long)l), (Object)CommandImpl.b("\u00d8", (Object)((Enum)((Object)CommandImpl.b("\u00d8", (Object)setting2, (long)-2936804120904463452L, (long)l))), (long)-2953307105549684138L, (long)l), (long)-2951996644214875723L, (long)l);
                                                setting4 = setting;
                                                break block26;
                                            }
                                            object3 = CommandImpl.b("\u00d8", setting, (long)-2953839557418621013L, (long)l);
                                        }
                                        try {
                                            if (object3 != null) {
                                                long unused7 = 0x1BFA693D8A23DD14L ^ l;
                                                CommandImpl.b("\u00d8", (Object)c_201A794, (Object)CommandImpl.b("\u00e4", "1m5q", (long)-2951579777545056728L, (long)l), (Object)CommandImpl.b("\u00d8", CommandImpl.b("\u00d8", setting, (long)-2953839557418621013L, (long)l).getClass(), (long)-2939626027635610741L, (long)l), (long)-2951996644214875723L, (long)l);
                                            }
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw CommandImpl.b("\u00e4", (Object)runtimeException, (long)-2936442464711698603L, (long)l);
                                        }
                                        setting4 = setting;
                                    }
                                    n = setting4 instanceof NumberSetting;
                                }
                                try {
                                    if (callSite4 == null) break block21;
                                    setting3 = setting;
                                    if (n == 0) break block22;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw CommandImpl.b("\u00e4", (Object)runtimeException, (long)-2936442464711698603L, (long)l);
                                }
                                setting2 = (NumberSetting)setting3;
                                long unused8 = 0x24772AB55E308EDDL ^ l;
                                CommandImpl.b("\u00d8", (Object)c_201A794, (Object)CommandImpl.b("\u00e4", "!q#u0x1B$x0q", (long)-2951579777545056728L, (long)l), (Object)((Number)((Object)CommandImpl.b("\u00d8", (Object)setting2, (long)-2936804120904463452L, (long)l))), (long)-2951238746647224332L, (long)l);
                                long unused9 = 0x46621A3B56B548ADL ^ l;
                                CommandImpl c_201A796 = c_201A794;
                                c_201A792 = c_201A796;
                                long unused10 = 0x4654364BEB1AF74CL ^ l;
                                CommandImpl.b("\u00d8", (Object)c_201A796, (Object)CommandImpl.b("\u00e4", "y,z", (long)-2951579777545056728L, (long)l), (Object)CommandImpl.b("\u00d8", (Object)setting2, (long)-2954091290536450974L, (long)l), (long)-2951238746647224332L, (long)l);
                                CommandImpl.b("\u00d8", (Object)c_201A796, (Object)CommandImpl.b("\u00e4", "<enc:24c036b7>", (long)-2951579777545056728L, (long)l), (Object)CommandImpl.b("\u00d8", (Object)setting2, (long)-2939371511510187263L, (long)l), (long)-2951238746647224332L, (long)l);
                                break block27;
                            }
                            n = setting3 instanceof BooleanSetting;
                        }
                        if (n != 0) {
                            object2 = (BooleanSetting)setting;
                            long unused11 = 0x24772AB55E308EDDL ^ l;
                            CommandImpl.b("\u00d8", (Object)c_201A794, (Object)CommandImpl.b("\u00e4", "!q#u0x1B$x0q", (long)-2951579777545056728L, (long)l), (Object)((Boolean)((Object)CommandImpl.b("\u00d8", (Object)object2, (long)-2936804120904463452L, (long)l))), (long)-2939235691241555932L, (long)l);
                        }
                        c_201A792 = c_201A794;
                    }
                    try {
                        long unused12 = 0x4CDD5E0B9F57DEB4L ^ l;
                        CommandImpl.b("\u00d8", (Object)c_201A792, (Object)CommandImpl.b("\u00e4", "p g&f,d1}*z", (long)-2951579777545056728L, (long)l), (Object)callSite3, (long)-2951996644214875723L, (long)l);
                        c_201A79 = c_201A794;
                        long unused13 = 0x762A8CFEF22C64DDL ^ l;
                        callSite = CommandImpl.b("\u00e4", "-}!p z", (long)-2951579777545056728L, (long)l);
                        if (callSite4 == null) break block23;
                        Setting<?> setting6 = setting;
                        CommandImpl.b("\u00d8", (Object)c_201A79, (Object)callSite, (Object)CommandImpl.b("\u00e4", (boolean)CommandImpl.b("\u00d8", setting6, (long)-2938678105744929955L, (long)l), (long)-2951005353239278838L, (long)l), (long)-2939235691241555932L, (long)l);
                        if (CommandImpl.b("\u00d8", (Object)CommandImpl.b("\u00d8", setting6, (long)-2937167839176540908L, (long)l), (long)-2938072448732874856L, (long)l) != false) break block24;
                    }
                    catch (RuntimeException runtimeException) {
                        throw CommandImpl.b("\u00e4", (Object)runtimeException, (long)-2936442464711698603L, (long)l);
                    }
                    setting2 = new JsonArray();
                    Object object4 = object2 = CommandImpl.b("\u00d8", (Object)CommandImpl.b("\u00d8", setting, (long)-2937167839176540908L, (long)l), (long)-2936621233676593655L, (long)l);
                    while (CommandImpl.b("\u00d8", (Object)object4, (long)-2953104539779763106L, (long)l) != false) {
                        object = (Setting)((Object)CommandImpl.b("\u00d8", (Object)object2, (long)-2952449071937738265L, (long)l));
                        callSite2 = new JsonObject();
                        try {
                            if (callSite4 != null) {
                                object4 = object2;
                                CallSite callSite7 = callSite2;
                                CommandImpl.b("\u00d8", (Object)c_201A793, (Object)object, (Object)callSite7, (long)-2952554264598624207L, (long)l);
                                CommandImpl.b("\u00d8", (Object)setting2, (Object)callSite7, (long)-2953988591571581513L, (long)l);
                                continue;
                            }
                            break block25;
                        }
                        catch (RuntimeException runtimeException) {
                            throw CommandImpl.b("\u00e4", (Object)runtimeException, (long)-2936442464711698603L, (long)l);
                        }
                    }
                    long unused14 = 0x653FE1BEE610A63L ^ l;
                    CommandImpl.b("\u00d8", (Object)c_201A794, (Object)CommandImpl.b("\u00e4", "subSettings", (long)-2951579777545056728L, (long)l), (Object)setting2, (long)-2936538070764072572L, (long)l);
                }
                c_201A79 = jsonObject;
                callSite = CommandImpl.b("\u00d8", setting, (long)-2939534774427460738L, (long)l);
            }
            CommandImpl.b("\u00d8", (Object)c_201A79, (Object)callSite, (Object)c_201A794, (long)-2936538070764072572L, (long)l);
        }
    }

    public CommandImpl() {
        super("debugdump", "description");
        long l = b ^ 0x39A9C61A06B4L;
        CallSite callSite = CommandImpl.b("\u00e4", (long)8174659479432796441L, (long)l);
        long unused0 = 0x6A37E681ABE61016L ^ l;
        long unused1 = 0x62D80D78995C3EDEL ^ l;
        CallSite callSite2 = callSite;
        try {
            if (CommandImpl.b("\u00e4", (long)8175030398456205805L, (long)l) != false) {
                CommandImpl.b("\u00e4", (Object)new Setting[4], (long)8162077657146852234L, (long)l);
            }
        }
        catch (RuntimeException runtimeException) {
            throw CommandImpl.b("\u00e4", (Object)runtimeException, (long)8162489780022161708L, (long)l);
        }
    }

    /*
     * Exception decompiling
     */
    @CommandExecutor(subCommand={"language"})
    private void invoke7() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: non catch before exception catch block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2354)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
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

    private static Throwable a(Throwable throwable) {
        return throwable;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4616;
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
                throw new RuntimeException("org/rusherhack/client/impl/CommandImpl", exception);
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
            CommandImpl.d[n2] = CommandImpl.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CommandImpl.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 52;
            case 1 -> 51;
            case 2 -> 47;
            case 3 -> 44;
            case 4 -> 13;
            case 5 -> 23;
            case 6 -> 32;
            case 7 -> 21;
            case 8 -> 54;
            case 9 -> 42;
            case 10 -> 11;
            case 11 -> 22;
            case 12 -> 24;
            case 13 -> 63;
            case 14 -> 17;
            case 15 -> 25;
            case 16 -> 46;
            case 17 -> 0;
            case 18 -> 16;
            case 19 -> 59;
            case 20 -> 56;
            case 21 -> 20;
            case 22 -> 41;
            case 23 -> 10;
            case 24 -> 61;
            case 25 -> 57;
            case 26 -> 34;
            case 27 -> 45;
            case 28 -> 49;
            case 29 -> 40;
            case 30 -> 5;
            case 31 -> 3;
            case 32 -> 2;
            case 33 -> 37;
            case 34 -> 27;
            case 35 -> 19;
            case 36 -> 50;
            case 37 -> 33;
            case 38 -> 55;
            case 39 -> 38;
            case 40 -> 12;
            case 41 -> 18;
            case 42 -> 6;
            case 43 -> 58;
            case 44 -> 62;
            case 45 -> 48;
            case 46 -> 4;
            case 47 -> 31;
            case 48 -> 43;
            case 49 -> 36;
            case 50 -> 60;
            case 51 -> 35;
            case 52 -> 9;
            case 53 -> 15;
            case 54 -> 26;
            case 55 -> 53;
            case 56 -> 7;
            case 57 -> 39;
            case 58 -> 14;
            case 59 -> 8;
            case 60 -> 30;
            case 61 -> 1;
            case 62 -> 28;
            default -> 29;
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
        CommandImpl.i[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = h;
        h[0] = "\u001dZ\u001ax\u0012s\u0001@\u0018$\bg\u0011CS5\fo\u0017F\tx\u043f";
        objectArray[1] = "<\u0006rw:A9IB\u007fxM";
        objectArray[2] = "x\u00187c\"\td\u00025?8\u001dt\u0001~.<\u0015r\u0004$c1\f~D%$~9{\u000f=(>\bU\u000b#(";
        objectArray[3] = "Q&\u0017\u001a^\rZ)\u0006U#\u0015I.\u000f\u001c";
        objectArray[4] = "#\u0014\u0015(\f7?\u000e\u0017t\u0016#/\r\\e\u00110)H\u0001c\n6%\b\u0015(-'8\u0012\u001bh\u0019";
        objectArray[5] = Boolean.TYPE;
        CommandImpl.i[5] = "java/lang/Boolean";
        objectArray[6] = "RYi(\u0003\u0019NCkt\u0019\r^@ e\u001d\u0005XEz(\u0018\u0001MG \u018f";
        objectArray[7] = "W\u001fu\u0015m]~&i\u000fo\u0001d2y\f$\u0010c!\u007fIy\u0016x's\tm]_6n\u0013c\u001dkh";
        objectArray[8] = "TkJ\u0004sIHqHXi]Xr\u0003ImU^wY\u0004hQKu\u0003\u0525";
        objectArray[9] = ";/\u001e\\\u000ea0 \u000f\u0013te#!\u001f\\Ba4";
        objectArray[10] = "\u0017UrJ_0>lnP]l$x~S\u0016}#kx\u0016K{8mtV_0\u001f|iLQp+\"";
        objectArray[11] = Void.TYPE;
        CommandImpl.i[11] = "java/lang/Void";
        objectArray[12] = "8Dzdl~$^x8vj4]3)qy2\u0018n/j\u007f>XzdP~:Tx8Mn#Bt$y";
        objectArray[13] = "'\u0000U\u0002\u0011T,\u000fDMqM \u0003F\u0011";
        objectArray[14] = "\u000bV\u0015\u0015z[\u0007^\u0014^3S\u001bV\u0016\u0015WG\u0007W7YwQ\u000bM";
        objectArray[15] = "\u0018%G$\u00061\u0014-FoO9\b%D$+-\u0014$kx\u0013?\u0002";
        objectArray[16] = "9X3cI[5P2(\u0000S)X0cdG5Y\u001b!KY?Y*";
        objectArray[17] = "s3l\u0006bix<}I\u0003gs7y\u0013";
        objectArray[18] = ".\u0007 \u0011|Q0\u000f:^\u001bP!\u00147\u0004=V";
        objectArray[19] = "mu\u0015E\u0003;s}\u000f\na't`";
        objectArray[20] = "Jz9\u001dR'V`;AH3FcpPO @&-VT&Lf9\u001de<Pe\rVT&Lf9";
        objectArray[21] = "zqV\u0011y\u0002\u000fQ]\u001ehMrIN\u0019a\u0004\u001a";
        objectArray[22] = "4s+-jI?|:b\u0007I?a.";
        objectArray[23] = "2p! \bw9\u007f0odt7}2 H";
        objectArray[24] = "H\u0011\u001bk\u0013*C\u001e\n$x(W\u001d";
        objectArray[25] = "_1[7\u0017YC+Yk\rMS(\u0012z\n^UmUw\u0011IB%]z\u0000_\u001e\nrx\bIT";
        objectArray[26] = "8%\u001e-Tz3*\u000fb9~36;)\u000bc7*\u000b)";
        objectArray[27] = "EvGL8}YlE\u0010\"iIo\u000e\u0001%zO*I\f>mXbA\u0001/{\u0004Mr\u0007,mXaN\u0001/iHhE";
        objectArray[28] = "\t\u0002\r48l\fM=<z`4\u0011\u0012!sw";
        objectArray[29] = "Gd8@,/[~:\u001c6;K}q\r23Mx+@77Xzq\u0549";
        objectArray[30] = "\u001d3\u00009A\u0017\u0003;\u001av\f\r\u00191\u0003*\u001d\u0007\u0019&X\u001b\u0000\u0012\u000e\u001d\u0018\u000f\u001d\u000b\u000377*\u001d\u0003\u000e\u001e\u001f+\u001b";
        objectArray[31] = "O*N\u0018$.S0LD>:C3\u0007U:2E6]\u0018?6P4\u0007\u0496";
        objectArray[32] = "\u0016'\u000fAIM\b/\u0015\u000e4L\u000e/\u0017G-W\u0015(\u001cR";
        objectArray[33] = ";`F\u00072@'zD[(T7y\u000fJ,\\1|U\u0007!E=<GL!A!`D\u00077\\:vN^nb=|EF7";
        objectArray[34] = "b\u0017u\u0006\u007fO~\rwZe[n\u000e<KaSh\u000bf\u0006dW}\t<\u01d9";
        objectArray[35] = "\u0018h)o\u0014q\u0013g8 si\u0017{>lVx";
        objectArray[36] = "\nw\u0018\tOz\u0016m\u001aUUn\u0006nQDQf\u0000k\u000b\tTb\u0015iQ\u0485";
        objectArray[37] = "\u001dn8<(C\u0001t:`2W\u0011wqq6_\u0017r+<;F\u001b2*{tF\u0013r:~tf\u0013r:~\u0018W\u0001y";
        objectArray[38] = "g*w~=T{0u\"'@k3>3#Hm6d~&Lx4>#";
        objectArray[39] = "\u0004!~:G7\u001a)du!#\u001d(E:\u0019";
        objectArray[40] = "\u001b3s;f\u000e\u0007)qg|\u001a\u0017*:vx\u0012\u0011/`;u\u000b\u001doa|:\u000b\u0015/qy:+\u0015/qy\\\u001a\u001a%xpf9\u00152q";
        objectArray[41] = "~D\u001aM\u0012*b^\u0018\u0011\b>r]S\u0000\f6tX\tM\u0001/x\u0018\u001b\u0006\u0001+dD\u0018M\r0uC\u0011\u0006N\u0012~R\b\u000f\u0005\u001cpB\u0018\u0004\u000f-h";
        objectArray[42] = "I+\u0007[\btU1\u0005\u0007\u0012`E2N\u0016\u0016hC7\u0014[\u0013lV5N\u02f4";
        objectArray[43] = ".bsO&\u0002[Bx@7M:LsK3\u0017N";
        objectArray[44] = "P\u0014I4z'L\u000eKh`3\\\r\u0000yd;Z\bZ4i\"VH[s&:J\u0002\u0000R}6w\u0007@~d7M$Oim";
        objectArray[45] = "\u0018p\u001agl-\u0004j\u0018;v9\u0014iS*r1\u0012l\tg\u007f(\u001e,\u001b,\u007f,\u0002p\u0018gv-\u0013,5<z\u001d\u001bg\u0010,p,";
        objectArray[46] = "J\\#lffVF!0|rFEj!xz@@0l}~UBj\u0151";
        objectArray[47] = "'\u000b?CvX;\u0011=\u001flL+\u0012v\u000ek_-W-\u0019mA;W\u0011\"QY!\u0015+";
        objectArray[48] = "R&V]\u0016\u0014N<T\u0001\f\u0000^?\u001f\u0010\u000b\u0013XzW\u0016\u0005\u0015H&T]-'X5E\u0006\u0016\u0004~;_\u0015\r\u0006H&P\u0011\b\u0004";
        objectArray[49] = "/_ G$G3E\"\u001b>S#Fi\n9@%\u0003!\f7F5_\"G\u001ft%L3\u001c$W";
        objectArray[50] = "'QAcS\u001d;KC?I\t+H\b.M\u0001-MRc@\u0018!\r@(@\u001c=QCcL\u0007,VJ(\u000f%'GS!D";
        objectArray[51] = "\\\u001fZYC}@\u0005X\u0005YiP\u0006\u0013\u0014]aV\u0003IYXeC\u0001\u0013\u048f";
        objectArray[52] = "\u0002ji>\u0012\u0013\u001epkb\b\u0007\u000es s\f\u000f\bvz>\u0001\u0016\u00046m\u007f\u000e\u0000\u0004\u007f Z\u0013\t\u0003[a~\u0006\u000f\nm|q\u0014\u000f\u0002v";
        objectArray[53] = "su\u001bbJl\u007f}\u001a)\u0003dcu\u0018bjp\u007ft";
        objectArray[54] = "0S\u0000Y18,I\u0002\u0005+,<JI\u0014,?:\u000f\u0004\u0018. >O\u0003Y\u0000\"2L\u0006\u0019'\u0000>O\u0006\u0010&?";
        objectArray[55] = "unJ\u0001p\ritH]j\u0019yw\u0003Lm\n\u007f2N@o\u0015{rI\u0001C\u001aih_Na\fYs@Bc\u0016~";
        objectArray[56] = "FO-^t=3o&QerNw5Vl;&";
        objectArray[57] = "==\u0014\u001cg4#5\u000eS/49?\u0016\u0014&/y\u001f\r\u0013:4:9\u0010";
        objectArray[58] = "l\n?b\u0010zp\u0010=>\nn`\u0013v/\r}fV;#\u000fbb\u0016<b!`n\u00159\"\u0006Kb\f9";
        objectArray[59] = "&\u0019<\u001b8|:\u0003>G\"h*\u0000uV%{,E8Z'd(\u0005?\u001b\tf$\u0006:[.\\=\u00027F";
        objectArray[60] = "\u000bMX\u001dD}\u0015EBR.i\u0015I";
        objectArray[61] = "q\u001fdC$Mr\u0013w\fCWh\nsL~";
        objectArray[62] = "Cf\u0006m]T]n\u001c\"<CCb\u0013x\u0000";
        objectArray[63] = "d\u0012\u001fu1Kh\u001a\u001e>xCt\u0012\u001cu%Pu\u0018\u00136xnt\u0012\u001c\f$Ms\u0018\u0000";
        objectArray[64] = "\u00156{\u0001og\t,y]us\u0019/2Lr`\u001fjp@zu\u0013*{\u0001Q}\u001d#y]";
        objectArray[65] = "[\u000593[)G\u001f;oA=W\u001cp~E5Q\u0019*3\u0470";
        objectArray[66] = "FT\u0005\u001c3lZN\u0007@)xJMLQ.kL\b\u000e]&~@H\u0005\u001c\bUFA";
        objectArray[67] = "x1V\u0004_\u0014\r\u0011]\u000bN[l\u001fV\u0000J\u0001\u0018";
        objectArray[68] = "0\u0018\u0003{Fp5W\"h\u0001m?\u000b";
        objectArray[69] = "\u000bRQNIw\u000fET\u0011w8\u0013V\u0014\u001dw}\u0005\u0007Y@\u0007z\u0005P\u0002pGz\u000eMW\u001c\u0015~VYh";
        objectArray[70] = "{8P\u0019\u000b&i?\u0001\u0013qvg;-\u0016\nan.\u00101\u0018|gG[\u001bA(:7\\\u001b\u0016s\n";
        objectArray[71] = ".\u000e*t,d\u007fAk\u0015\u052e\u0000 G.+*8}\u001b+q\u0011";
        objectArray[72] = "d\u0001fMeBm\u0014f\t\u001b\u0015i\u0002ZP`\u0002`\u0017gwr\u001fi~,]+K4\u000e+]|\u0010\u0004";
        objectArray[73] = "\u001bJ,t\"0\tM}~X`\u0007I[s=bj\u000fq*i?\u001a\bq}2\u000f";
        objectArray[74] = "\u0018\u000fE*<0D\r\u001az\u0004#\u0013O6*\u007f'\u0004R\u0002;e+\u00183@+4}NCG+c&~";
        objectArray[75] = "#\u001f/\n/~rPnk\u0103\u001a.\u0016o\u0017jyt\u00004\u001b\u0012";
        objectArray[76] = "Vj==`hAx*#\f\u00a5.{.5~>\u0014l<\"`";
        objectArray[77] = "l7\u001b2k\u001a3p\u0015?$h:c\u0015\u0011x\u0001)s\u00132nh9e\u0005e)T,l\u0019d\u0015";
        objectArray[78] = "V:>\u0005\u0017}\u0011z \u0007'\u00b1/9!\u0004Cr\u0010~a\u001aA";
        objectArray[79] = "\u001c\u000b<G\u0007XG\b Zb\u0499!\u0012%F\u001e\u001d\u0019\u001b0FZc\u001b\u001ej\u0007R\u0013\u001c\u001e=\\b";
        objectArray[80] = "b~\u001b7XUb$H$Ld4)\b\u0004N\u00052?\u00196*]`*D&\u0015Z9<\u0015)*";
        objectArray[81] = "0\u0006 wQJ%\u000f<vm\u0018;\u0017\u0001$\u0006\u0016\\Tpq\u0014\u000f&\\,+\u0015\u0017\\]q*\u0017I0\u000fur\u0003v";
        objectArray[82] = "W\u0002\u0001b\u000f|\n\u0006\u0010}7\u0501mD\u0002{Q\u007fS\u001d\u001fv\n\u0000";
        objectArray[83] = "K^@A\f|\u0014\u0019NLC\u000e\u001d\nNg\u0015k\u0017\u000eT@>g\u000e\u000e2\u0015Ha\b\u0015\u0003\u0015\u00122\u001b\u00012\u0015Nb\u0017YM\u0011\u001f4\n\u001b2";
        objectArray[84] = "N/R7\u000b\u0002\u0010;\u0005<0\u0535r|^bH\u000eM|]d[n";
        objectArray[85] = "\tbt8pnY,6/\t;T~\u0010-n*Uh4&\thT\"ygyoTu\"W83Gs1mm8Q~Hg45B-$50mV\u0012";
        objectArray[86] = "\u001ej_o\u00191\u0017>]hr \u00186Y:50qiY5\u0014!O0D8O^\u001ej_o\u00191\u0017>]hr";
        objectArray[87] = ";\u0002\f@+\n;X_S?;mU\u001fv8@z\\\nK\u001fRgUc\u00005\u000b3\b\u0013\u00075\\h8";
        objectArray[88] = "aE9J}.1\u000b{]\u0004{<Y]_cj=OyT\u0004(<\u00054\u0015t/<Ro%>~`\u00045U9~7_\u0005\u00159u*\niG=->5";
        objectArray[89] = "h\\)-\u0019\u007fo\\~v)s5t~cDu\u0019Ybq)5>\u0000(,Y2>Ws\u001c";
        objectArray[90] = "\b820\u0012k\n{'o\u007f<\u0019~\u0013<\u0003>\u001be\"4\u0012(tn39EoH{:%DS";
        objectArray[91] = "tW@$%@sW\u0017\u007f\u0015^)A\u0015|i0tW@$%@sW\u0017\u007f\u0015\t'D\u000f|+Z VAm\u0015\n\"\u000bA%e\r\"\\\u001a\u0015";
        objectArray[92] = "a\u001e\nf\u0018'0QK\u0007\u03edCa\u001e\nf\u0018'0QK";
        objectArray[93] = "qt\u0003F\u000eJcsRLt\u001amwyA\b\u0018olHYt\t:aWEL\u000byt\b(";
        objectArray[94] = "W\u0003\u001d_c%\n\u001bEN\u001b3nFI\u001f*/\u001eAIHq\u001fT\u0010\u0015\u001e+oS\u0010BE\u001b";
        objectArray[95] = "j3\u001aO_\f7s\u001aQ\u001b0=t\u0001X'\tmd\tXI\noj\u001cA'\tnr\u0014E\u001bT.r\n\u0001'";
        objectArray[96] = ":H\u001c\u0010\u0012CaK\u0000\rw\u04dc\u0007\u000b\u0007\u001f\f@{V\u0003\u000e\u0013x6AF\u000e\u000eDf\u000f\u0004\u0019wH:V\u0000^\u001b\u001a>\u000e\u0014a";
        objectArray[97] = "Z\u0015 \b3[^\u0002%W\r\u0000\\\u0017b[\r[\u0005\u0017c\ta\t\u0001Ow6";
        objectArray[98] = "[rS%4>\u0001(\u0014>T6]`SB?<\f(];0;Lh/";
        objectArray[99] = "C\u000b?l\n\u0012E\u0018>ksMX\u0005+8\u000fK^h:3\u000fKD\u0006`iHP$";
        objectArray[100] = "\u000f{El)B^4\u0004\r\u0538&]:S|m\u001c\u001ec[`y";
        objectArray[101] = "B0/\u0002Lq\u0013\u007fnc\u0299\u0015\u0010-<\\\u001deK9c\u0005";
        objectArray[102] = "\u000b{BCh\u001f\f{\u0015\u0018X\u0015\\o\u0016\u001b3\u00021v\u0014\u001f(\u0003_oL\u001b9oPq\u001f\u00024\u0001I)\u001b\u0013XU]'CB(R]p\u0018r";
        objectArray[103] = "\u001a+\u0000,|5\u001c&\u0014m\u000e7\u001a<>-r9\u0010&\u0002U5%\u0015&\u0006kl8\u0018}yl56G+Fkl \u0016$y";
        objectArray[104] = "1T4<SSk\u000es'3]3M\u000e6CAZ\r59UBdT(4\u000e=";
        objectArray[105] = "\u0005\u00195]\u00191\u0001\u0018\"\u0018#\"\u0016\u000f\u0003\u0003X5\u001f\u001a>$J(\u0016su\u000e\u0013|K\u0003r\u000eD'{";
        objectArray[106] = "V\u0005/Lh\\\n\u0007p\u001cPO]E\\@+XTPag9E]9*M`\u0011\u0000I-M7J0";
        objectArray[107] = "(yX\u001e*,$8T\f\u0010?\"(X\u0012}\u001a9!\\n)86z]\u001er,i#1Um6>:\u000f\fp;eE";
        objectArray[108] = "\u001byVy\u001aG\u001d~\u000f wH\u000eyk(\u0019J\u0019hW.\u001ad\u000et1\u007f\u001b\u0017R5Ax\u001b@\t\u0005";
        objectArray[109] = "##7R%)!`\"\rH~2e\u001b^-|_#1\u0007y!/$1P\"\u0011";
        objectArray[110] = "Npz\u0006\u001cD\\}|QmS\\e\u001cP\u0003QKt V\u0000\u007f\\hF\u0007\u0001\f\u0000)6\u0000\u0001[[\u0019";
        objectArray[111] = "\\\u001d\n\u0012{\u001e\n\u0006\u0004\r#\"\b\u000e\u001a\u00139\"_\u0018PEsRX\u0018\u0007\u001eC\u001b\f\u000b\u001f\u001d}H\u000b\u0019Q\fC\u0012X\u0013\u001aK/@\\K\u000et";
        objectArray[112] = "R\tc\u000b\u0014\u001eG\u0000\u007f\n(KR\u000e\u000fZD\u001e\u0006\u0010vUC^Fb4LJDA\\mQG\u001f>";
        objectArray[113] = "7w\u0018C?\u007f4:P\u001b-\u001ee,\u000f\u0007=\u001e>u\u000f\u0006orlqW\u0012P";
        objectArray[114] = "\u001dmx9:\u0006ZfcaQ\u04cdafbikD]skujx";
        objectArray[115] = "c66EENcleVQ\u007f5a%sZ\u00041v8GK\u001e=jY\u0005[Ok<)\u0002[\u00180\f";
        objectArray[116] = "\u0017M\u001fl+5H\u0019\u0013kjOH\u0018\u001cO.(H*\u0019l)\"TuZg?)VE_<+&CuZ2%pA\u0014Y\u007fm(Su";
        objectArray[117] = ";o>%\u0016\u0000*h~fh\u000f&u[q\u0014\u001c*oogh\f e: T\u0019)y;\u001c";
        objectArray[118] = "m(0\"'a0,!=\u001fr:)\u00024dv-46%~z1Ut5/,g%s5xwW";
        objectArray[119] = "9\rR\b\"/gNI\u000fK/?\u0017C1q%fC\u001eAv%1\u0018.";
        objectArray[120] = "\bs\u0012t\u0014\r\u000b&@\u007fzX\u0014dn`\u0001\\\u0003yZq\u001bP\u001f\u0018\u0018aJ\u0006Ih\u001fa\u001d]y";
        objectArray[121] = "uo}=\u001e|qnjx$ofyKo_kqd\u007f~Egm\u0005=n\u00141;u:nCj\u000b";
        objectArray[122] = ">Ay\u0001Y\u0005d_=\u0018h\u0011cR\u0005\u0007\u000e\u001fkS%fY\u001fqO9\\\f\u0014gB@";
        objectArray[123] = "\u0013Q\u0004CpP\u0015\f\u001aF\u0010-pTX\u0014v\u0013\bAQ\u000b/n";
        objectArray[124] = "R`/YO\u0012U{:\u0012q\u001cWl_B\u0017J\n{%I\u0011\u001eP\u0000o\u0015\u0016\u000f\u0004l=\u0011N\u001b;";
        objectArray[125] = "\u0000\u00115wpu\u000eN6n\u0015n\u0002{4ntt\n rx%#UPuxrxe";
        objectArray[126] = "z;jP\fd'?{O4w-:JBPe-F\u007fG\b 2?p@H`@";
        objectArray[127] = "\u0005\u00036DjrTLw%\u00a3\u0016\u001c\u001ezY6{\u0015\u0012.OW";
        objectArray[128] = "\u0012U.I\u0010UOQ?V(FET\u001c_F@UL,lAMUEPYD\u0015\u0010Z)VCUP(";
        objectArray[129] = "!R\u0015F#\u0012{DNJ[\u001e*VfW2\r:PEA[\u0016$D\u0015Ce\u00107E\u0012:";
        objectArray[130] = "3*\u0017_t\u0019gh\u0018\u000b~dEI;!\u0018]2n\u001d\u0019b\u0002fb\u001aX";
        objectArray[131] = "%\u001el\u0002x4#\u00195[\u0015;0\u001eG_n,9\u000bzx|10b1R%em\u00126Rr>]";
        objectArray[132] = "wspq\u0010Z'=2fi\u000f*oL$\u0005Vw3<#\u0005\u0001,\u0003&xVW=y-~\u0002\rF3qy\u0013Y*au!\u0007f";
        objectArray[133] = "!_.\u001bmZ4V2\u001aQ\u00071Y8H-\u000174)C-\u0001-Zs\u0019j\u001aM";
        objectArray[134] = "\u0000#\u001c\u0019JBQl]x\u00a3&\b3\u0005B\u0017\u0018\u000en\u001bGw";
        objectArray[135] = "/\u0002s\u0001\u0012yt\u0001o\u001cw+\u0012Ev\u0011\u000bz+Jr\u001f\u0011B,\u0018t\fO{#\u001cz\u0016w";
        objectArray[136] = "0tT\u0011 Tm(QK\u001b\u0102U FC!Pi5O_ l";
        objectArray[137] = "]#\u0012k\u0002PBr\u0007.>PZb+<wB\\s\f.>CK\"R GLLb\u0012RUD\u001b&\u0018+ZC[fj9R\u0014\u001fl\u00136UT_\u001e";
        objectArray[138] = "j\u0010\u0016\fa>4\u0004A\u0007Z\u023dVC\u001aY\"2iC\u0019_1RfA@\u001ce>4E\u0018\bZ";
        objectArray[139] = "))wtT\u001b< h-)\u00021|`{U\u00047\u0011qpU\u0004-\u007f+*\u0012\u001fM";
        objectArray[140] = "sy\u001f\u001a\u0003,o;\u000e\u0013b}dw9\u0019\u000fwdm\b\u0006b~bgNA^kk{O}";
        objectArray[141] = "0H\"Pt\u000emL3OL\u001dgI\u0007V&)gI J*\u001dq50@ H6\t%I<I\n";
        objectArray[142] = "Z\u001c$T\u0018c\u000fC5X\u0001\f\fL-D\u001ae\u001fL\u0010X\u0006p\nQ\u000fH\u001bpc\u0018wE\u00052\u001c\u001c&\u0013\u0018pc\u001a6K\u0006s]C+F]\fX\\)O\u001f2\u0001A$\u0014``\bMq\u0015\\u\u0001Qp)";
        objectArray[143] = "4\u000f\\@CZ+^I\u0005\u007fM#N$\u0012\u0013\u001ev@]\u001d\u0014^62O\u0015C\u001a<K@\u0012\u0003ZN";
        objectArray[144] = "/x>\ti8(c+BW6*tNB;ow(>E;8,\u0018~E0%yt,Ah1F";
        objectArray[145] = "\b;H\u0005WJ\u0001.HA)\u001d\u00058~\u0010L\u001fh~TI\u0018B\u0018yT\u001eCr";
        objectArray[146] = "|d{K%lnc*A_<`g\u0011H#/l}%^_?fwp\u0019c*okq%";
        objectArray[147] = "\u001f,R!\nONc\u0013@\u0155+\b:^|\\UO1E$7";
        objectArray[148] = "\u0018\u0000;qz[E\\>+A\f\u0010D\t+ \b\u001ew?.\u0001\n\u001bT&\";c\u0007J)( ]\u001b\b8!A";
        objectArray[149] = "x;\u001f.(\u001ew?\u00114\u0010N*4%/h_<5\u0005)}KFf\u001d3l\u001f\u007fi\u0019=v've\u0019(/K$aA<\u0010";
        objectArray[150] = "]\u0011#{\u001a(\u0001\u0013|+\";VQG{^(ZKsm\"8PA&*\u001e-Y]'\u0016";
        objectArray[151] = "#?\u0014B(%?aE\u0007\u0017s0x3^zy0b\u0002A\u0017p6hD\u0006+e?tE:";
        objectArray[152] = "\u0006\u007f?d-\u0007\u0001|djl=E-%g4GR\u0006;|\u0013@[$\\q9\u0001\u00072%~>AG@7vi\u0005M98q)E?";
        objectArray[153] = "LmN\ba\u0013\u00139B\u000f i\t2p\u0012x\u000fu?TV.\u0012\u000f4R\u0002tiLjBVp\bO'\n\u000ebiEhU\u0013 \u0005\u0017l\r\u0007\u001f";
        objectArray[154] = "=, m\u0016K:,w6&V~=y8]zh&w&Kpn;}\\\u001cW7q ,\u001bW`*\u0010g[Ya?.>FT:@";
        objectArray[155] = "fJ`\u001c?\u0011tM1\u0016EAzI\u001d\u001f>EmT)\u000e$Iq5k\u001eu\u001f'El\u001e\"D\u0017";
        objectArray[156] = "m:\u0001$\u0003\u0017n8\u000f1\u001ay2c\u0014K_G>k\u000e%\\E0~\u0017K";
        objectArray[157] = "\u001c?\u001126lG<\r/S\u0119!\u007f\u001b-l;Q$\u000fr5";
        objectArray[158] = "\fm$\u0013\u000b0\u0019d8\u00127m\u001bK-QK}`=5KQs^d(F\n\f";
        objectArray[159] = "I\u000b\u007fQn1M\nh\u0014T\"Z\u001d^\u0003(1V\u0007j\u0015T!\\\r?Rh4U\u0011>n";
        objectArray[160] = "06c&\u0000\u007fcai&ey?vY9\u000b{(ge?\bU?{\u0003n\t&c:si\tq8\n";
        objectArray[161] = "|@VQ/-nMP\u0006^:nU&\u000b%-g@\u001b,70n)P\u0006nd3YW\u00069?\u0003";
        objectArray[162] = "I@(Di\u0000\u0014\u0000(Z-<\f\u001a\u001bsMg\f\u00075P~<J\u0011d\u0007!LM\u00113\\\u0011";
        objectArray[163] = "\bK\u0003V\u0006MX\u0014WHYw\u00c7z\u0002XYF\u0001\n\u0005X\u000e\u001d";
        objectArray[164] = "+Ji`9\"vNx\u007f\u00011|K^\u007fe\u0005l]Lv}\"pQx`\u00012z[-'='sG,\u001b";
        objectArray[165] = "o\u0000=\u0002\u000elmC(]c;~F\u001b\u0006\u0018,wS&!\n1~:m\u000bSe#Jj\u000b\u0004>\u0013";
        objectArray[166] = "3W\u0005gVAn\u000b\u0000=m\u0016;\u0013<$\u00019?\t\u0010=\u0000\u0003V\u0011G3\u0015Fo\r\u0019bPy";
        objectArray[167] = "\u0005\u000fk*\u001aAX\u000bz5\"\\D2t=NPY8d\u001dOSV\u000fq-\"\u0006B\u0010s.\u001c__\u001d(Q";
        objectArray[168] = "0G\u0017O5\tb@\u0014NN\u00053E7\u0012+\u0012:T*\u001a+\u0007^\u0003\u0000C\u007fZ.\u0004\u0000\u0014$j";
        objectArray[169] = "\\h^#\u0016\u0000\\2\r0\u00021\n?M\u001f\rT\bR\u000b5T\u0000U\"\f5\u0003[e";
        objectArray[170] = "!1&m\u001f3|57r' v0\u0014w\\7\u007f%)PN*vLbz\u0017~+<ez@%\u001b";
        objectArray[171] = "9+'EJ6d/6Zr%n*\u001fW\u0017'\u0003l5\u000eCzsk5Y\u0018J";
        objectArray[172] = "=r\u0005z*yglAc\u001bm`aytkch`Y\u001d*cr|E'\u007fhdq<";
        objectArray[173] = "LF]\u000e\u0007)\u0013\u0001S\u0003H[\u001a\u0012S(\u001e>\u0010\u0016I\u000f52\t\u0016/Y\u0015kDO_^\u0015<\u001f\u007f\u0016_\u0015>K\u0000\u0012\u000eC#\t\u007f";
        objectArray[174] = "LD\u001aKB=B\u001b\u0019R'3E\u0019gIA7Y\u0019\tP\u00193Hu\u0002\u0019Z9L\u0012\fFY )";
        Object[] objectArray2 = objectArray;
        objectArray[175] = "\u001bI\u000bq&\u0007K\u0007If_RFUod8CGCKo_\u0001F\t\u0006./\u0006F^]\u001e0\u0003Q\u0001\\q9WS\u00067.b\\P\u0006[|f\u0004D9";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = CommandImpl.m(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                CommandImpl.h[n] = clazz = Class.forName(i[n]);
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
        Field field = CommandImpl.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = CommandImpl.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = CommandImpl.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandImpl.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandImpl.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandImpl.g(clazz3, string2, clazz2)) != null) {
                    CommandImpl.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandImpl.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandImpl.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandImpl.n(1255709526456877L, 0L);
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
        Method method = CommandImpl.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = CommandImpl.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = CommandImpl.m(l, l2);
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
                clazz3 = CommandImpl.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandImpl.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandImpl.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandImpl.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandImpl.n(1255709526456877L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandImpl.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandImpl.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandImpl.n(1255709526456877L, 0L);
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
            if (c == '\u00cc' || c == 'S' || c == 'Q' || c == 'y') {
                field = CommandImpl.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cc' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'S' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'Q' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = CommandImpl.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = CommandImpl.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(CommandImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CommandImpl.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

