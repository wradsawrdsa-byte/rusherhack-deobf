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
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_124;
import net.minecraft.class_151;
import net.minecraft.class_243;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.impl.ServerStateImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.Waypoints;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.local.LocalAccess;

public final class ModuleCommand$4
extends ModuleCommand {
    private static final long d;
    private static final String[] m;
    private static final String[] n;
    private static final Map o;
    private static final Object[] p;
    private static final String[] q;

    @Override
    public boolean isHidden() {
        return (2 & 5) != 0;
    }

    @CommandExecutor(subCommand={"remove", "delete", "del", "rm"})
    @CommandExecutor$Argument(value={"name"})
    private String string134(String string) {
        boolean bl;
        long l;
        block8: {
            boolean bl2;
            block9: {
                l = d ^ 0x7A06FCC458B3L;
                ModuleCommand$4 c_38F25F = string2;
                String string2 = ServerStateImpl.field482.getServerIP();
                String[] stringArray = FastBreak.field328();
                bl = bl2 = RusherhackImpl49.field381.invoke37().getWaypoints().removeIf(object2 -> {
                    long l = d ^ 0x3452421644CCL;
                    String[] stringArray = FastBreak.field328();
                    Object object3 = string2;
                    string2 = object2;
                    object2 = object3;
                    try {
                        try {
                            boolean bl;
                            try {
                                block10: {
                                    try {
                                        try {
                                            if (Globals.mc.field_1687 == null) break block10;
                                            bl = ((Waypoint)((Object)string2)).getServer().equalsIgnoreCase((String)object2);
                                            if (stringArray == null) return bl;
                                        }
                                        catch (class_151 class_1512) {
                                            throw ModuleCommand$4.e(class_1512);
                                        }
                                        if (!bl) return false;
                                    }
                                    catch (class_151 class_1513) {
                                        throw ModuleCommand$4.e(class_1513);
                                    }
                                }
                                bl = ((Waypoint)((Object)string2)).getName().equalsIgnoreCase(string);
                                if (stringArray == null) return bl;
                            }
                            catch (class_151 class_1514) {
                                throw ModuleCommand$4.e(class_1514);
                            }
                            if (!bl) return false;
                            return (2 ^ 3) != 0;
                        }
                        catch (class_151 class_1515) {
                            throw ModuleCommand$4.e(class_1515);
                        }
                    }
                    catch (class_151 class_1516) {
                        throw ModuleCommand$4.e(class_1516);
                    }
                });
                try {
                    try {
                        if (stringArray == null) break block8;
                        if (bl) {
                        }
                        break block9;
                    }
                    catch (class_151 class_1512) {
                        throw ModuleCommand$4.e(class_1512);
                    }
                    RusherhackImpl49.field381.invoke37().field382();
                }
                catch (class_151 class_1513) {
                    throw ModuleCommand$4.e(class_1513);
                }
            }
            bl = bl2;
        }
        try {
            if (bl) {
                long unused0 = 0x119A6530C7FBAF7DL ^ l;
                Object[] objectArray = new Object[2 ^ 3];
                objectArray[5 >> 3] = string;
                return ModuleCommand$4.d("o", "Removed all waypoints with the name \"%s\"", (Object)objectArray, (long)-3578117695559533852L, (long)l);
            }
        }
        catch (class_151 class_1514) {
            throw ModuleCommand$4.e(class_1514);
        }
        long unused1 = 0x58E0047730D6776L ^ l;
        Object[] objectArray = new Object[3 & 5];
        objectArray[3 & 4] = string;
        return ModuleCommand$4.d("o", "Could not find any waypoints with the name \"%s\"", (Object)objectArray, (long)-3578117695559533852L, (long)l);
    }

    @CommandExecutor(subCommand={"add"})
    @CommandExecutor$Argument(value={"name", "x", "z", "dimension", "server"})
    public String field59(String string, double d, double d2, Optional<Dimension> optional, Optional<String> object) {
        long l = ModuleCommand$4.d ^ 0x1E8A6F29FC8BL;
        ModuleCommand$4 c_38F25F = object2;
        Object object2 = object;
        object = c_38F25F;
        try {
            if (ModuleCommand$4.d("\u00a2", (Object)Globals.mc, (long)7671759464580596719L, (long)l) == null) {
                long unused0 = 0xDF730F0A74BAAF3L ^ l;
                throw new CommandException(ContextAction.$("Please specify the Y coordinate"));
            }
        }
        catch (class_151 class_1512) {
            throw ModuleCommand$4.e(class_1512);
        }
        return ((ModuleCommand$4)object).field290(string, d, (double)ModuleCommand$4.d("m", (Object)ModuleCommand$4.d("\u00a2", (Object)Globals.mc, (long)7671759464580596719L, (long)l), (long)7669089790229972379L, (long)l), d2, optional, (Optional<String>)((Object)((String)((Object)((Optional)object2)))));
    }

    @CommandExecutor(subCommand={"toggle"})
    @CommandExecutor$Argument(value={"name"})
    private String string154(String string) {
        long l;
        block14: {
            String string2;
            Object[] objectArray;
            String string3;
            block19: {
                String string4;
                block17: {
                    block18: {
                        boolean bl;
                        Object object;
                        String[] stringArray;
                        Object object4;
                        block15: {
                            block16: {
                                Object object2;
                                List<Waypoint> list;
                                l = d ^ 0x69ECCEF5DEE8L;
                                ModuleCommand$4 c_38F25F = object4;
                                Object object3 = ServerStateImpl.field482.getServerIP();
                                stringArray = FastBreak.field328();
                                try {
                                    if (Globals.mc.field_1687 == null) {
                                        list = RusherhackImpl49.field381.invoke37().getWaypoints();
                                    }
                                }
                                catch (class_151 class_1512) {
                                    throw ModuleCommand$4.e(class_1512);
                                }
                                list = RusherhackImpl49.field381.invoke37().getWaypointsForServer((String)object3);
                                object4 = list;
                                object3 = object4.iterator();
                                block10: while (true) {
                                    if (!object3.hasNext()) break block14;
                                    Waypoint waypoint = (Waypoint)object3.next();
                                    Object object = waypoint;
                                    object = waypoint;
                                    do {
                                        object4 = object2;
                                        if (!((Waypoint)object).getName().equalsIgnoreCase(string)) continue block10;
                                        Object object = object4;
                                        object = object;
                                        object = object5;
                                    } while (stringArray == null);
                                    break;
                                }
                                try {
                                    try {
                                        bl = ((Waypoint)object2).isEnabled();
                                        if (stringArray == null) break block15;
                                        if (bl) break block16;
                                    }
                                    catch (class_151 class_1513) {
                                        throw ModuleCommand$4.e(class_1513);
                                    }
                                    bl = (2 ^ 3) != 0;
                                    break block15;
                                }
                                catch (class_151 class_1514) {
                                    throw ModuleCommand$4.e(class_1514);
                                }
                            }
                            bl = false;
                        }
                        try {
                            try {
                                ((Waypoint)object).setEnabled(bl);
                                RusherhackImpl49.field381.invoke37().field382();
                                long unused0 = 0x6BD843C16255C9AL ^ l;
                                string3 = "<enc:4f1a6259>";
                                Object[] objectArray = new Object[2];
                                objectArray = objectArray;
                                objectArray = objectArray2;
                                int n = 5 >> 3;
                                string4 = ((Waypoint)object4).getName();
                                if (stringArray == null) break block17;
                                objectArray3[n] = string4;
                                Object[] objectArray = objectArray;
                                objectArray = objectArray;
                                n = 3 & 5;
                                if (!((Waypoint)object4).isEnabled()) break block18;
                            }
                            catch (class_151 class_1515) {
                                throw ModuleCommand$4.e(class_1515);
                            }
                            long unused1 = 0x34E958F176B0A388L ^ l;
                            string2 = "on";
                            break block19;
                        }
                        catch (class_151 class_1516) {
                            throw ModuleCommand$4.e(class_1516);
                        }
                    }
                    long unused2 = 0x7B683FD024013799L ^ l;
                    string4 = "off";
                }
                string2 = ContextAction.$(string4);
            }
            objectArray3[n] = string2;
            return ModuleCommand$4.d("o", string3, (Object)objectArray, (long)5191782872554667199L, (long)l);
        }
        long unused3 = 0x7E6C60153E6F4B64L ^ l;
        Object[] objectArray = new Object[5 >> 2];
        objectArray[3 ^ 3] = string;
        return ModuleCommand$4.d("o", ItemUtils.$("Could not find any waypoints with the name \"%s\""), (Object)objectArray, (long)5191782872554667199L, (long)l);
    }

    @CommandExecutor(subCommand={"clear"})
    private String field106() {
        long l;
        block6: {
            block5: {
                l = d ^ 0x15206DA4D620L;
                String[] stringArray = FastBreak.field328();
                ModuleCommand$4 c_38F25F = string;
                try {
                    try {
                        if (stringArray == null) break block5;
                        if (Globals.mc.field_1687 == null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ModuleCommand$4.e(class_1512);
                    }
                    RusherhackImpl49.field381.invoke37().getWaypoints().clear();
                    RusherhackImpl49.field381.invoke37().field382();
                }
                catch (class_151 class_1513) {
                    throw ModuleCommand$4.e(class_1513);
                }
            }
            long unused0 = 0x73CFA50D5B549E4BL ^ l;
            return "Cleared all waypoints";
        }
        String string = ServerStateImpl.field482.getServerIP();
        RusherhackImpl49.field381.invoke37().getWaypoints().removeIf(object2 -> {
            long l = d ^ 0x320D061A1809L;
            String string = string;
            string = object2;
            object2 = string;
            return ((Waypoint)((Object)string)).getServer().equalsIgnoreCase((String)object2);
        });
        RusherhackImpl49.field381.invoke37().field382();
        long unused1 = 0x5C268B7DE4163DD8L ^ l;
        Object[] objectArray = new Object[4 ^ 5];
        objectArray[3 >> 2] = string;
        return ModuleCommand$4.d("o", ItemUtils.$("<enc:1bba5848>"), (Object)objectArray, (long)4667022030498100343L, (long)l);
    }

    @CommandExecutor(subCommand={"add"})
    @CommandExecutor$Argument(value={"name", "x", "y", "z", "dimension", "server"})
    public String field290(String string, double d, double d2, double d3, Optional<Dimension> object, Optional<String> object2) {
        Object object3;
        Object object4;
        long l;
        block12: {
            block13: {
                l = ModuleCommand$4.d ^ 0x448403F1D6DCL;
                String[] stringArray = FastBreak.field328();
                ModuleCommand$4 c_38F25F = object4;
                object4 = object2;
                object2 = c_38F25F;
                try {
                    try {
                        try {
                            try {
                                object3 = object4;
                                if (stringArray == null) break block12;
                                if (((Optional)object3).isEmpty()) {
                                }
                                break block13;
                            }
                            catch (class_151 class_1512) {
                                throw ModuleCommand$4.e(class_1512);
                            }
                            object3 = Globals.mc.field_1687;
                            if (stringArray == null) break block12;
                        }
                        catch (class_151 class_1513) {
                            throw ModuleCommand$4.e(class_1513);
                        }
                        if (object3 != null) break block13;
                    }
                    catch (class_151 class_1514) {
                        throw ModuleCommand$4.e(class_1514);
                    }
                    long unused0 = 0x61EB20E4F5A57180L ^ l;
                    throw new CommandException("Please specify the server");
                }
                catch (class_151 class_1515) {
                    throw ModuleCommand$4.e(class_1515);
                }
            }
            ServerStateImpl c_A3BEC9 = ServerStateImpl.field482;
            Objects.requireNonNull(c_A3BEC9);
            object3 = ((Optional)object4).orElseGet(c_A3BEC9::getServerIP);
        }
        object4 = (String)object3;
        object = object.orElseGet(Dimension::getLoaded);
        try {
            if (object == null) {
                long unused1 = 0x5B6C0D72D7DD132FL ^ l;
                throw new CommandException("Please specify the dimension");
            }
        }
        catch (class_151 class_1516) {
            throw ModuleCommand$4.e(class_1516);
        }
        class_243 class_2432 = new class_243(d, d2, d3);
        RusherhackImpl49.field381.invoke37().addWaypoint(new Waypoint(string, (String)object4, class_2432, (Dimension)((Object)object)));
        long unused2 = 0x3C19DF3474A843ACL ^ l;
        Object[] objectArray = new Object[4];
        objectArray[5 >> 3] = string;
        objectArray[2 ^ 3] = class_2432.field_1352;
        objectArray[2] = class_2432.field_1351;
        objectArray[3] = class_2432.field_1350;
        return ModuleCommand$4.d("o", ItemUtils.$("<enc:70aebcee>"), (Object)objectArray, (long)4627666780533814411L, (long)l);
    }

    @CommandExecutor(subCommand={"add"})
    @CommandExecutor$Argument(value={"name"})
    public String field160(String string) {
        long l = d ^ 0x113DC0275A21L;
        ModuleCommand$4 c_38F25F = class_2432;
        try {
            if (Globals.mc.field_1687 == null) {
                long unused0 = 0xC6B9A4F6E0AE896L ^ l;
                return "Please specify the coordinates, dimension, and server";
            }
        }
        catch (class_151 class_1512) {
            throw ModuleCommand$4.e(class_1512);
        }
        String string2 = ServerStateImpl.field482.getServerIP();
        class_243 class_2432 = Globals.mc.field_1724.method_73189();
        RusherhackImpl49.field381.invoke37().addWaypoint(new Waypoint(string, string2, class_2432, Dimension.getLoaded()));
        long unused1 = 0x3E3DA647C33E415BL ^ l;
        long unused2 = 0x73DA903A1B7D6AB4L ^ l;
        return "Added waypoint " + string + " at your current position";
    }

    @CommandExecutor(subCommand={"list"})
    private String field128() {
        StringJoiner stringJoiner;
        block8: {
            List<Waypoint> list;
            long l = d ^ 0x10012667A61EL;
            ModuleCommand$4 c_38F25F = object2;
            String[] stringArray = FastBreak.field328();
            StringJoiner stringJoiner2 = new StringJoiner("\n" + String.valueOf(class_124.field_1060));
            stringJoiner2.add("");
            Object object = ServerStateImpl.field482.getServerIP();
            String[] stringArray2 = stringArray;
            try {
                if (Globals.mc.field_1687 == null) {
                    list = RusherhackImpl49.field381.invoke37().getWaypoints();
                }
            }
            catch (class_151 class_1512) {
                throw ModuleCommand$4.e(class_1512);
            }
            list = RusherhackImpl49.field381.invoke37().getWaypointsForServer((String)object);
            Object object2 = list;
            Object object3 = object = object2.iterator();
            while (true) {
                if (!object3.hasNext()) break;
                object2 = (Waypoint)object.next();
                try {
                    long unused0 = 0x181FEAB2BC76C411L ^ l;
                    Object[] objectArray = new Object[4];
                    objectArray[3 & 4] = ((Waypoint)object2).getName();
                    long unused1 = 0x6BBB2FCC822F9F96L ^ l;
                    Object[] objectArray2 = new Object[3];
                    objectArray2[3 & 4] = ((Waypoint)object2).getPos().field_1352;
                    objectArray2[3 & 5] = ((Waypoint)object2).getPos().field_1351;
                    objectArray2[2] = ((Waypoint)object2).getPos().field_1350;
                    objectArray[3 & 5] = ModuleCommand$4.d("o", "(%.1f, %.1f, %.1f)", (Object)objectArray2, (long)3529294808982062153L, (long)l);
                    objectArray[2] = ((Waypoint)object2).getServer();
                    objectArray[3] = ((Waypoint)object2).getDimension().getDisplayName();
                    stringJoiner = stringJoiner2.add((CharSequence)((Object)ModuleCommand$4.d("o", "Name: %s, Pos: %s, Server: %s, Dimension: %s", (Object)objectArray, (long)3529294808982062153L, (long)l)));
                    if (stringArray2 != null) {
                        object3 = object;
                        continue;
                    }
                    break block8;
                }
                catch (class_151 class_1513) {
                    throw ModuleCommand$4.e(class_1513);
                }
            }
            stringJoiner = stringJoiner2;
        }
        return stringJoiner.toString();
    }

    public ModuleCommand$4(Waypoints module_B2AB97, IModule iFeature) {
        super((IModule)iFeature2);
        ModuleCommand$4 c_38F25F = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = c_38F25F;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 e(class_151 class_1512) {
        return class_1512;
    }

    private static String d(byte[] byArray) {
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7DDB;
        if (ModuleCommand$4.n[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])o.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    o.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ModuleCommand$4", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = m[n2].getBytes("ISO-8859-1");
            ModuleCommand$4.n[n2] = ModuleCommand$4.d(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return ModuleCommand$4.n[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ModuleCommand$4.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ModuleCommand$4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (q[n3] != null) {
            return n3;
        }
        Object object = p[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 47;
            case 1 -> 12;
            case 2 -> 6;
            case 3 -> 40;
            case 4 -> 34;
            case 5 -> 24;
            case 6 -> 61;
            case 7 -> 62;
            case 8 -> 14;
            case 9 -> 50;
            case 10 -> 27;
            case 11 -> 2;
            case 12 -> 63;
            case 13 -> 55;
            case 14 -> 54;
            case 15 -> 44;
            case 16 -> 58;
            case 17 -> 18;
            case 18 -> 60;
            case 19 -> 45;
            case 20 -> 15;
            case 21 -> 37;
            case 22 -> 49;
            case 23 -> 30;
            case 24 -> 11;
            case 25 -> 25;
            case 26 -> 8;
            case 27 -> 28;
            case 28 -> 36;
            case 29 -> 19;
            case 30 -> 17;
            case 31 -> 5;
            case 32 -> 33;
            case 33 -> 9;
            case 34 -> 48;
            case 35 -> 43;
            case 36 -> 41;
            case 37 -> 10;
            case 38 -> 23;
            case 39 -> 0;
            case 40 -> 1;
            case 41 -> 32;
            case 42 -> 35;
            case 43 -> 16;
            case 44 -> 26;
            case 45 -> 13;
            case 46 -> 52;
            case 47 -> 51;
            case 48 -> 59;
            case 49 -> 42;
            case 50 -> 39;
            case 51 -> 46;
            case 52 -> 57;
            case 53 -> 4;
            case 54 -> 21;
            case 55 -> 38;
            case 56 -> 31;
            case 57 -> 29;
            case 58 -> 7;
            case 59 -> 56;
            case 60 -> 22;
            case 61 -> 53;
            case 62 -> 3;
            default -> 20;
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
        ModuleCommand$4.q[n3] = new String(cArray);
        return n3;
    }

    private static void h() {
        Object[] objectArray = p;
        p[0] = "t7e\t\u0018\u001eh-gU\u0002\nx.,D\u0006\u0002~+v\t\u000b\u001brkq^\u0019\u001f~(,P\u000b\u0012k*kI\u001eEL${W\u0005\u0002u1";
        objectArray[1] = "FG\u00022\\0MH\u0013}!(^O\u001a4";
        objectArray[2] = Boolean.TYPE;
        ModuleCommand$4.q[2] = "java/lang/Boolean";
        objectArray[3] = "]\u0000\u001376[A\u001a\u0011k,OQ\u0019Zz(GW\u001c\u00007-CB\u001eZ\u0189";
        objectArray[4] = "8\u0000a,\u001d\u007fM j#\f008y$\u0005yX";
        objectArray[5] = "(G\u0016\u000bce6O\fD\u0001y1R";
        objectArray[6] = "L.\u0014x\u0017\u0012R&\u000e7_\u0012H,\u0016pV\t\b\u001f\u0010|]\u000eE.\u0016|";
        objectArray[7] = ":1xx/\u001a&+z$5\u000e6(151\u00060-kx<\u001f<mj\"4\u0003&mV\"8\u0002\u00007v:.";
        objectArray[8] = "q$\u0016`D\u000bm>\u0014<^\u001f}=_-Z\u0017{8\u0005`W\u000ewx\u0004'\u0018\tw8\u0015!AP}9\u001f:S\u0006jx2!X\n{.\u0005\u000fU\nw9\u001f";
        objectArray[9] = "#\u0016\u0011[-;?\f\u0013\u00077//\u000fX\u00163')\n\u0002[6#<\bX\u0542";
        objectArray[10] = Void.TYPE;
        ModuleCommand$4.q[10] = "java/lang/Void";
        objectArray[11] = "=\u001b91\u001dz!\u0001;m\u0007n1\u0002p|\u0003f7\u0007*1\u0006b\"\u0005p\u0220";
        objectArray[12] = "\u0019\u0013\fJ\u0012Tl3\u0007E\u0003\u001b\r=\fN\u0007Ay";
        objectArray[13] = "l\u001c#=cep\u0006!ayq`\u0005jp}yf\u00000=\u044e";
        objectArray[14] = "c#X\u000e'_\u007f9ZR=Ko:\u0011C9Ci?K\u000e<G|=\u0011\u027d";
        objectArray[15] = "\u0018yD\u001f-P\u0018ySC!_\u00022S]!J\u0005C\u0001\u0004q";
        objectArray[16] = "X*j8\t%X*}d\u0005*Ba}z\u0005?E\u0010-'T";
        objectArray[17] = "PjiWSBPj~\u000b_MJ!~\u0015_XMP*M\b";
        objectArray[18] = Double.TYPE;
        ModuleCommand$4.q[18] = "java/lang/Double";
        objectArray[19] = "^\f-q02B\u0016/-*&R\u0015d<..T\u0010>q#7XP\r3-%P\u00129";
        objectArray[20] = "V,cT\u001a{H$y\u001b{~H$z[Ub";
        objectArray[21] = "i<:\u001a;yw4 Usym>8\u0012zb-\u000e9\u000be`j8>";
        objectArray[22] = "1N\u000b\f@\u0005:A\u001aC!\u000b1J\u001e\u0019";
        objectArray[23] = "\u000f@X\nGW\u0011HBE&@\u000fDM\u001f\u001a";
        objectArray[24] = "q5Q\u000bP2z:@D:1n6K\u000f";
        objectArray[25] = "9!b\u0006nA9!uZbN#juDb[$\u001b$\u001c0";
        objectArray[26] = "$!\rK&u$!\u001a\u0017*z>j\u001a\t*o9\u001bOVs";
        objectArray[27] = "I;\u001a\"u\u0012W3\u0000m\b\u0013Q3\u0002$\u0011\bJ4\t1";
        objectArray[28] = "{\u00146\u0010\u0000|e\u001c,_g}t\u0007!\u0005A{";
        objectArray[29] = "n=d\u001dx=r'fAb)b$-Pf!d!w\u001dk8havGc$ralQ`-b;p\u001dN!l*m@c'o";
        objectArray[30] = "\u0015\\\u001fz\u0015_\u0015\\\b&\u0019P\u000f\u0017\b8\u0019E\bfZfL";
        objectArray[31] = "(d}\n\u0003\f#klEn\b#wX\u000e\\\u0015'kh\u000e";
        objectArray[32] = "\u000f\u001c1N\u0018\u001c[\u0004=\u000f{\u0006\u0018;7\b\u0016.\u000f\nS\u001e\u001d\u0019\t\u0018!L\u0015\f\u001dv=\f\u0011\u0006\u0004J>\u000eK\u001ab";
        objectArray[33] = "\u0001\t\u001ayC'\u0001\b\rry!Q\\\u0015y>18V\u0017~\u001e9\u0004U\u0015$\u0002_\u0001\t\u001ayC'\u0001\b\rry";
        objectArray[34] = "{ \u0005_Tg.!\u0000F7\u007fy7GFMhR)\\aJapNTX]brrWZ\u0007~\u0014 EMPc(#G\u0017L\u0005";
        objectArray[35] = "r,6.;L`pulPK{w4<\u0017[\u0012\u007fs0,\u0005xi18;5r,6.;L`pulP";
        objectArray[36] = "faw!XNl`yE\u000e@u\u000b*?\u001f@sP~t\u0013@3(~u\u0004K\t";
        objectArray[37] = "\u0017\u00025FtXW\u001dwU\u0006\u0010+I4Nk\u0006SI5Y`<\u0012AwQ<D\u0012@`Z\u0006";
        objectArray[38] = "gP\u001f\u0012s\u0007aA\f\u0016\u001fCbb\u001f\u0007~Yj9ZLmR?AZMzY\u0005";
        objectArray[39] = "Fg}\u0002W\u001aPxvS%\rMkt^rZ\u0013<,2N\f\u001c}lWA\u001a\u0011}";
        objectArray[40] = "$X}\u0019d6$Yj\u0012^#d\u0014f\u0010%\u000fr\u000fh\u000e3\u0005t\u0012btg\u007fo\u00045\fg~x\u000f\u000fM$+-\u0015>\u00148\u007f i";
        objectArray[41] = "j\u00013#z,hH3$C=8]\u000f*2,3P6?C;e\u00014z 1d\u000fP|\u007fl3\u000e6(39%1";
        objectArray[42] = "KJV\u0014f\u0015\u0013\u001a\u0004\u0014Z\u001fDUA-4\u0006CB[\u00117\u0004\u0019^=";
        objectArray[43] = "o+2\r\tOe*<i_A|Vc\f]J{{e\u000f0Onhz\u0011\bBz xi";
        objectArray[44] = "|Y4v\u001c{vX:\u0012Juo.mwH\u0018*Yv\u007f\u001f`*Xat%";
        objectArray[45] = "ia\u0004\\fn\u007f~\u000f\r\u0014ybm\r\u0000C.=0Vlu,?8\u0017\u0017qnqx";
        objectArray[46] = "\u001a?F4\u0012HU-B|v\u041a%xQkF\u0015\u001c7Co\u000e";
        objectArray[47] = "J#\\9T\u0002\u001bz\u001e&$\u0006\r/\u00162X\u0000\u000bB\u000e4O^M.Vd\u001d^q";
        objectArray[48] = "bDX]G\u0001`\rXZ~\u00161\bdT\u000f\u0001;\u0015]A\u0005yg\u0015\u000b_\u000e\u001c6LI@~";
        objectArray[49] = "\u0005X1fQ,\u0006Z;|(|\u0004X%w\u007f+^\bx\u001bD(\u0004IqqRj\f^";
        objectArray[50] = "\u007fa(\")n'1z\"\u0015btu\u0005ve~\u001d79~%~,n%*(\u0002";
        objectArray[51] = "\u001enL%T:O7\u000e:$4Ab\u0015=$`\u00197\u001bxB4Ub\rG";
        objectArray[52] = "K\u0018s!`\u0002D\u000e~!\u001c\u0002M\u000b#=p0\u001fLzj-g@\u001a3'eYC\u00189=\u001c";
        objectArray[53] = "\u0013-#\u0007\u001d\u001a\u0010/)\u001ddJ\u0012-7\u00163\u001dH}kz\b\u001e\u0012<c\u0010\u001e\\\u001a+";
        objectArray[54] = ",84\u0011u\u0016\"|&\u0018J\u0005Ekp\u0014;\u000ft0u\u0003wh/8/\u0003-Yt=8OJ";
        objectArray[55] = "\u0007\u001f((m\u001f\n\u000b`*\u0015H\t\r\u00161n_\u0000\u0018+\u0016|B\tqcagJ^\tc`pAd";
        objectArray[56] = "CZ\u0017}k\bM\u001e\u0005tT\u020c*Z[l9LRZZ{2vFY\u000bbd\u001cP\u001b\u0003uT\u001a\u0010\u0002\u0016.>\fR\n\u0001\u001e8LK\u001fZt.\u000eC\bjs>\u0014\u0017\u0000\u0017'&\u0018Vc\u0007t6KI\u001eSl:\n*Z[l9LRZZ{2v";
        objectArray[57] = "\u0014}\f;\u0017E\u001e|\u0002_UK\u0007\u0001Z6DB\u0016 <fTCK0\r?H\u0017FL\u0003c\u0016AD*W/CW{";
        objectArray[58] = "D\tvJ-\u0000N\bx.u\u0018f^/Dp\u000eG8\u007fTqSW\t&H%^+";
        objectArray[59] = "\u0006L\u0019\nN\bZ\u0018F\u001cw\u02df<\u0013F\u001e\u000f\u0016XGH\u0005\u0012g";
        objectArray[60] = "\u0011\ty62v@P;)BiG\r.*/RDhu,\u007fj\u001a\u0001-%zc*Q31ro\u001b\b/e\u007f\u0013";
        objectArray[61] = "z;h7\u000eby9b-w2{;|& e!k\"J\u001bf{*( \r$s=";
        objectArray[62] = "jU8-\u00156gAp/madG\u000e2\u0004bdWJ6\u0003|qCr;\u00174s;";
        objectArray[63] = "QgN}\u0019gS$\t&y;oa\u00025\u0014-\u0017a\u0003\"\u001f\u0017ViA*CoVhV!y";
        objectArray[64] = "y\u001c##B>{U#${)*P\u001f*\n> M&?\u0000\b V\u001b.\u00018*V@zJ4*\u00168zK#!,{\"K$7I*{\t;G";
        objectArray[65] = "{D:iZYtR7i&Y}WjuJk*\u00101+\u0016<|\u0011kn\u0016VjScy&";
        objectArray[66] = "\u0002\r^2\u000b\u001d\u0000D^52\u03ac<\u0002\u0001jUZZVM?Ce";
        objectArray[67] = "E<F\tz!O=Hm,/VU\u0011\u0016C\"G}\u000b\u0014}!Ew\u0011m";
        objectArray[68] = "w1\nN\u0004\u0019wiX\u000b8IrdP\u001co\u001e+7\fp\\\u001f-7\bN\\G\u007fr";
        objectArray[69] = "+\u000b0'\u001a\\d\u00194o~\ny\u000f\u0004z\u0004\u001by\t\u001eO~\\%\u00012-\u0006\\$\u00169\u0017";
        objectArray[70] = "d_\u000bSIl0G\u0007\u0012*prx\f\u0016V`\t\f\u0013\u000b\u001am8U\u000f_\u0017\u0011";
        objectArray[71] = "*q%\u0004\u0002\u0019*p2\u000f8\u000ft:2\u0000Da*q%\u0004\u0002\u0019*p2\u000f8Qvp2U\u0001Zm}9i\u0001Pa-m\u0011\u0001Qv&W";
        objectArray[72] = "\u0019Y+M\u0004oGP*\u001c~\u03ce(\u0001sMO|A_zL\u001e";
        objectArray[73] = "\u0019%ro\u0001\u001e\t|`s;\u0014\u001eGtkVA\u0007>bt]\u0010";
        objectArray[74] = "3\u0002\u001f\u000f`*m\u000b\u001e^\u001a\u01b5\u0002U\u001e]zzzWW]}C";
        Object[] objectArray2 = objectArray;
        objectArray[75] = "B:^\bn\u0012D+M\f\u0002CL?\"\u0003fLB9\\\u0019?Q\u001fS@\u000e~ELkF\u001fmA ";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ModuleCommand$4.C(l, l2);
            object = p[n];
            try {
                if (!(object instanceof String)) break block2;
                ModuleCommand$4.p[n] = clazz = Class.forName(q[n]);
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
        Field field = ModuleCommand$4.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ModuleCommand$4.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = ModuleCommand$4.C(l, l2);
        Object object = p[n];
        if (object instanceof String) {
            String string = q[n];
            int n2 = string.indexOf(8);
            Class clazz = ModuleCommand$4.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ModuleCommand$4.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ModuleCommand$4.o(clazz3, string2, clazz2)) != null) {
                    ModuleCommand$4.p[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ModuleCommand$4.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ModuleCommand$4.p[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ModuleCommand$4.D(1614590513778844L, 0L);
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
        Method method = ModuleCommand$4.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ModuleCommand$4.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = ModuleCommand$4.C(l, l2);
        Object object = p[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = q[n];
                int n3 = string2.indexOf(8);
                clazz3 = ModuleCommand$4.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ModuleCommand$4.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ModuleCommand$4.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        ModuleCommand$4.p[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ModuleCommand$4.D(1614590513778844L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ModuleCommand$4.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ModuleCommand$4.p[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ModuleCommand$4.D(1614590513778844L, 0L);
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
            if (c == '\u00a2' || c == 'u' || c == '\u00e7' || c == '\u00da') {
                field = ModuleCommand$4.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a2' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'u' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e7' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ModuleCommand$4.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'm' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'o' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ModuleCommand$4.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ModuleCommand$4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ModuleCommand$4.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ModuleCommand$4.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T d(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

