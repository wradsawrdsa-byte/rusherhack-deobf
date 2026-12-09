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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_1313;
import net.minecraft.class_151;
import net.minecraft.class_1511;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2824;
import net.minecraft.class_3532;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.packet.IMixinServerboundInteractPacket;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.impl.Rusherhack$130;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$254;
import org.rusherhack.client.impl.Entities;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class CommandImpl9
extends Command {
    public static final List<Rusherhack$130> field169;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final long h;
    private static final Object[] i;
    private static final String[] j;

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    @CommandExecutor
    private String field362() {
        long l = b ^ 0x617D1DAB5DD5L;
        CommandImpl9 c_88E34E = globals;
        if (field169.isEmpty()) {
            Globals globals = c_88E34E.field446(Optional.empty());
            long unused0 = 0x9E4A97D40F589AAL ^ l;
            Object[] objectArray = new Object[2 ^ 3];
            objectArray[3 >> 2] = ((class_1657)((Object)globals)).method_5477().getString();
            return CommandImpl9.b("S", "<enc:17acd4c5>", (Object)objectArray, (long)-9083484349016080076L, (long)l);
        }
        long unused1 = 0x79F7537D9AF6228BL ^ l;
        Object[] objectArray = new Object[5 >> 2];
        objectArray[3 ^ 3] = c_88E34E.field21(Optional.empty()).method_5477().getString();
        return CommandImpl9.b("S", RenderContext.$("Deleted %s"), (Object)objectArray, (long)-9083484349016080076L, (long)l);
    }

    @CommandExecutor(subCommand={"clear"})
    private String method47() {
        long l = b ^ 0x467F8AA55DL;
        field169.removeIf(c_BA455E -> {
            long l = b ^ 0x7671D2A83FB8L;
            Globals.mc.field_1687.method_2945(c_BA455E.method_5628(), class_1297.class_5529.field_26999);
            return 3 >> 1;
        });
        long unused0 = 0x11E1F134C53DF251L ^ l;
        return "I)o$x neL$a Z)k<o7y";
    }

    @CommandExecutor(subCommand={"add"})
    @CommandExecutor$Argument(value={"name"})
    private String decrypt(Optional<String> object) {
        long l = b ^ 0x35C4B71EB74EL;
        CommandImpl9 c_88E34E = object2;
        Object object2 = object;
        object = c_88E34E;
        long unused0 = 0x1293BA0B9B5D7B8DL ^ l;
        Object[] objectArray = new Object[3 >> 1];
        objectArray[5 >> 3] = ((CommandImpl9)object).field446((Optional)object2).method_5477().getString();
        return CommandImpl9.b("S", "Created %s", (Object)objectArray, (long)7740473511204252591L, (long)l);
    }

    @Subscribe
    private void invoke138(EventPacket$Send eventPacket$Send) {
        block7: {
            Object object;
            Iterator<Rusherhack$130> iterator;
            String string;
            block6: {
                long l = b ^ 0x1A6EA83F43DCL;
                string = Rusherhack$130.field273();
                CommandImpl9 c_88E34E = iterator2;
                iterator = iterator2 = eventPacket$Send.getPacket();
                try {
                    try {
                        if (string == null) break block6;
                        if (!(iterator instanceof class_2824)) break block7;
                    }
                    catch (class_151 class_1512) {
                        throw CommandImpl9.a(class_1512);
                    }
                    iterator = iterator2;
                }
                catch (class_151 class_1513) {
                    throw CommandImpl9.a(class_1513);
                }
            }
            class_2824 class_28242 = (class_2824)((Object)iterator);
            Iterator<Rusherhack$130> iterator2 = field169.iterator();
            block4: while (true) {
                if (!iterator2.hasNext()) break block7;
                object = iterator2.next();
                do {
                    if (((class_1297)object).method_5628() != ((IMixinServerboundInteractPacket)((Object)class_28242)).getEntityId()) continue block4;
                    object = eventPacket$Send;
                } while (string == null);
                break;
            }
            ((EventCancellable)object).setCancelled(5 >> 2);
            return;
        }
    }

    @CommandExecutor(subCommand={"list"})
    private String field463() {
        long l = b ^ 0x6F7BE78D34CAL;
        CommandImpl9 c_88E34E = this;
        long unused0 = 0x2CF140AF556A5505L ^ l;
        StringJoiner stringJoiner = new StringJoiner(", ");
        Object object = this = field169.iterator();
        while (true) {
            if (!object.hasNext()) break;
            Rusherhack$130 c_BA455E = (Rusherhack$130)this.next();
            object = this;
            stringJoiner.add(c_BA455E.method_5477().getString());
        }
        long unused1 = 0x3920A0A33D0113A8L ^ l;
        return "FakePlayers: " + String.valueOf(stringJoiner);
    }

    private Rusherhack$130 field446(Optional<String> object) {
        long l = b ^ 0xD29CA7FB0D4L;
        CommandImpl9 c_88E34E = object2;
        Object object2 = object;
        object = c_88E34E;
        long unused0 = 0x57338E20D1218FF6L ^ l;
        Object object3 = object2 = new Rusherhack$130(Globals.mc.field_1724, ((Optional)object2).orElse("FakePlayer"));
        ((class_1297)object3).method_5838(-new Random().nextInt((int)h));
        Globals.mc.field_1687.method_53875((class_1297)object2);
        field169.add((Rusherhack$130)object2);
        return object3;
    }

    @Subscribe
    private void string63(EventQuit object) {
        long l = b ^ 0x1478F3554491L;
        CommandImpl9 c_88E34E = object2;
        Object object2 = object;
        object = c_88E34E;
        field169.clear();
    }

    @Subscribe
    private void field274(EventUpdate object) {
        long l = b ^ 0x663DE8E6AC83L;
        CommandImpl9 c_88E34E = object2;
        Object object2 = object;
        object = c_88E34E;
        field169.forEach(c_BA455E -> {
            block16: {
                Rusherhack$130 c_BA455E2;
                double d;
                double d2;
                double d3;
                double d4;
                double d5;
                long l;
                block17: {
                    block15: {
                        Object object;
                        block14: {
                            boolean bl;
                            block12: {
                                CallSite callSite;
                                block13: {
                                    Object object2;
                                    block10: {
                                        block11: {
                                            l = b ^ 0x69CFB5363FB9L;
                                            callSite = CommandImpl9.b("S", (long)-2048622482453549997L, (long)l);
                                            try {
                                                try {
                                                    object2 = CommandImpl9.b("\u00ef", (Object)c_BA455E, (long)-2051565689968464099L, (long)l);
                                                    if (callSite == null) break block10;
                                                    if (object2 <= 0) break block11;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw CommandImpl9.a(class_1512);
                                                }
                                                Rusherhack$130 c_BA455E3 = c_BA455E;
                                                CommandImpl9.b("\u00da", (Object)c_BA455E3, (int)(CommandImpl9.b("\u00ef", (Object)c_BA455E3, (long)-2051565689968464099L, (long)l) - (5 >> 2)), (long)-2051565689968464099L, (long)l);
                                            }
                                            catch (class_151 class_1513) {
                                                throw CommandImpl9.a(class_1513);
                                            }
                                        }
                                        object2 = ((Rusherhack$254)((Object)((Object)Entities.string129.string106.getValue()))).equals((Object)Rusherhack$254.OFF);
                                    }
                                    if (object2 != false) break block16;
                                    Rusherhack$130 c_BA455E4 = c_BA455E;
                                    d5 = ((class_243)((Object)CommandImpl9.b("\u00ef", (Object)c_BA455E4, (long)-2046863788968545899L, (long)l))).field_1352;
                                    d4 = ((class_243)((Object)CommandImpl9.b("\u00ef", (Object)c_BA455E4, (long)-2046863788968545899L, (long)l))).field_1351;
                                    d3 = ((class_243)((Object)CommandImpl9.b("\u00ef", (Object)c_BA455E4, (long)-2046863788968545899L, (long)l))).field_1350;
                                    d2 = 0.0;
                                    d = 0.0;
                                    try {
                                        bl = ((Rusherhack$254)((Object)((Object)Entities.string129.string106.getValue()))).equals((Object)Rusherhack$254.CIRCLE);
                                        if (callSite == null) break block12;
                                        if (!bl) break block13;
                                    }
                                    catch (class_151 class_1514) {
                                        throw CommandImpl9.a(class_1514);
                                    }
                                    double d6 = Math.toRadians((float)CommandImpl9.b("\u00ef", (Object)c_BA455E, (long)-2048047482767550585L, (long)l) / 80.0f * ((Float)Entities.string129.string113.getValue()).floatValue() * 360.0f % 360.0f);
                                    d2 = Math.cos(d6) * (double)((Float)Entities.string129.field113.getValue()).floatValue();
                                    d = Math.sin(d6) * (double)((Float)Entities.string129.field113.getValue()).floatValue();
                                    c_BA455E2 = c_BA455E;
                                    break block17;
                                }
                                try {
                                    object = (Rusherhack$254)((Object)((Object)Entities.string129.string106.getValue()));
                                    if (callSite == null) break block14;
                                    bl = ((Enum)object).equals((Object)Rusherhack$254.DIRECTION);
                                }
                                catch (class_151 class_1515) {
                                    throw CommandImpl9.a(class_1515);
                                }
                            }
                            try {
                                if (!bl) break block15;
                                object = Entities.string129.string113.getValue();
                            }
                            catch (class_151 class_1516) {
                                throw CommandImpl9.a(class_1516);
                            }
                        }
                        double d7 = ((Float)object).floatValue() / 4.0f;
                        Rusherhack$130 c_BA455E5 = c_BA455E;
                        double d8 = Math.cos(Math.toRadians((double)(CommandImpl9.b("\u00c6", (Object)c_BA455E5, (long)-2052295372463409583L, (long)l) + 90.0f))) * d7;
                        d7 = Math.sin(Math.toRadians((double)(CommandImpl9.b("\u00c6", (Object)c_BA455E5, (long)-2052295372463409583L, (long)l) + 90.0f))) * d7;
                        CommandImpl9.b("\u00c6", (Object)c_BA455E5, (Object)((Object)class_1313.field_6308), (Object)new class_243(d8, 0.0, d7), (long)-2044689767563687214L, (long)l);
                        return;
                    }
                    c_BA455E2 = c_BA455E;
                }
                CommandImpl9.b("\u00c6", (Object)c_BA455E2, (double)(d5 + d2), (double)d4, (double)(d3 + d), (long)-2045344570436684476L, (long)l);
            }
        });
    }

    public CommandImpl9() {
        super("fakeplayer", "Spawns a fake player in the world");
        long l = b ^ 0x7DAB988858CAL;
        long unused0 = 0x7856793FABF00619L ^ l;
        long unused1 = 0x4F48D48121A3AEE0L ^ l;
        RusherhackImpl49.invoke132.subscribe(this);
    }

    @CommandExecutor(subCommand={"del", "delete", "rm", "remove"})
    @CommandExecutor$Argument(value={"name"})
    private String invoke72(Optional<String> optional) {
        long l = b ^ 0x41F2E9C6870EL;
        CommandImpl9 c_88E34E = globals;
        Globals globals = c_88E34E.field21(optional);
        try {
            if (globals != null) {
                long unused0 = 0x36857F9105782DF9L ^ l;
                Object[] objectArray = new Object[2 ^ 3];
                objectArray[2 & 5] = ((class_1657)((Object)globals)).method_5477().getString();
                return CommandImpl9.b("S", "Deleted %s", (Object)objectArray, (long)6569585908314430447L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw CommandImpl9.a(class_1512);
        }
        long unused1 = 0x1B130B1820D8C8C9L ^ l;
        Object[] objectArray = new Object[2 ^ 3];
        long unused2 = 0x3E89D3837472AEBL ^ l;
        objectArray[3 >> 2] = optional.orElse("k+seL$a Z)k<o7ye~**7o(e3o");
        return CommandImpl9.b("S", "Could not find %s", (Object)objectArray, (long)6569585908314430447L, (long)l);
    }

    @Subscribe
    private void field108(EventEntity$Remove object) {
        block16: {
            long l = b ^ 0x7B92F3982BA5L;
            CallSite callSite = CommandImpl9.b("S", (long)-608611668299859889L, (long)l);
            CommandImpl9 c_88E34E = this;
            if (((Boolean)Entities.string129.string43.getValue()).booleanValue()) {
                CallSite callSite2;
                block15: {
                    CallSite callSite3;
                    callSite2 = callSite3 = CommandImpl9.b("\u00c6", (Object)object, (long)-608778560798862516L, (long)l);
                    try {
                        try {
                            if (callSite == null) break block15;
                            if (!(callSite2 instanceof class_1511)) break block16;
                        }
                        catch (class_151 class_1512) {
                            throw CommandImpl9.a(class_1512);
                        }
                        callSite2 = callSite3;
                    }
                    catch (class_151 class_1513) {
                        throw CommandImpl9.a(class_1513);
                    }
                }
                object = (class_1511)((Object)callSite2);
                float f = 12.0f;
                Object object2 = object;
                reference var6_8 = CommandImpl9.b("\u00c6", (Object)object2, (long)-611974985256204401L, (long)l);
                reference var8_9 = CommandImpl9.b("\u00c6", (Object)object2, (long)-609304173887547872L, (long)l);
                reference var10_10 = CommandImpl9.b("\u00c6", (Object)object2, (long)-612142112171204100L, (long)l);
                class_238 class_2384 = new class_238(class_3532.method_15357((double)(var6_8 - 12.0 - 1.0)), class_3532.method_15357((double)(var8_9 - 12.0 - 1.0)), class_3532.method_15357((double)(var10_10 - 12.0 - 1.0)), class_3532.method_15357((double)(var6_8 + 12.0 + 1.0)), class_3532.method_15357((double)(var8_9 + 12.0 + 1.0)), class_3532.method_15357((double)(var10_10 + 12.0 + 1.0)));
                Iterator<Rusherhack$130> iterator = field169.iterator();
                block12: while (true) {
                    double d;
                    double d2;
                    block19: {
                        Iterator<Rusherhack$130> iterator2 = iterator;
                        while (true) {
                            double d3;
                            block18: {
                                Globals globals;
                                block17: {
                                    if (!iterator2.hasNext()) break block12;
                                    globals = iterator.next();
                                    try {
                                        if (callSite == null) break block17;
                                        if (!((class_238)((Object)CommandImpl9.b("\u00c6", (Object)globals, (long)-605632779449460818L, (long)l))).method_994(class_2384)) continue block12;
                                    }
                                    catch (class_151 class_1514) {
                                        throw CommandImpl9.a(class_1514);
                                    }
                                    globals = this;
                                }
                                d2 = Math.sqrt((double)CommandImpl9.b("\u00c6", (Object)globals, (Object)CommandImpl9.b("\u00c6", (Object)object, (long)-605077832324200479L, (long)l), (long)-608466776090771327L, (long)l)) / 12.0;
                                try {
                                    double d4 = d2 - 1.0;
                                    d3 = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                                    if (callSite == null) break block18;
                                    if (d3 > 0) continue block12;
                                }
                                catch (class_151 class_1515) {
                                    throw CommandImpl9.a(class_1515);
                                }
                                var6_8 = CommandImpl9.b("\u00c6", (Object)this, (long)-609103757876724637L, (long)l) - var6_8;
                                var8_9 = CommandImpl9.b("\u00c6", (Object)this, (long)-612338110018793846L, (long)l) - var8_9;
                                var10_10 = CommandImpl9.b("\u00c6", (Object)this, (long)-610109764751222406L, (long)l) - var10_10;
                                try {
                                    d = Math.sqrt((double)(var6_8 * var6_8 + var8_9 * var8_9 + var10_10 * var10_10));
                                    if (callSite == null) break block19;
                                    double d5 = d - 0.0;
                                    d3 = d5 == 0.0 ? 0 : (d5 > 0.0 ? 1 : -1);
                                }
                                catch (class_151 class_1516) {
                                    throw CommandImpl9.a(class_1516);
                                }
                            }
                            try {
                                if (d3 != false) break;
                                iterator2 = iterator;
                            }
                            catch (class_151 class_1517) {
                                throw CommandImpl9.a(class_1517);
                            }
                        }
                        d = (double)CommandImpl9.b("S", (Object)CommandImpl9.b("\u00c6", (Object)object, (long)-605077832324200479L, (long)l), (Object)this, (long)-605677445830210418L, (long)l);
                    }
                    double d6 = d;
                    d2 = (1.0 - d2) * d6;
                    float f2 = (int)((d2 * d2 + d2) / 2.0 * 7.0 * 12.0 + 1.0);
                    Globals globals = this;
                    CommandImpl9.b("\u00c6", (Object)globals, (float)(CommandImpl9.b("\u00c6", (Object)this, (long)-609994348992130846L, (long)l) + CommandImpl9.b("\u00c6", (Object)globals, (long)-610260683360670109L, (long)l) - f2), (long)-609668346847525000L, (long)l);
                    if (callSite == null) break;
                }
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Rusherhack$130 field21(Optional<String> optional) {
        Globals globals;
        block14: {
            block15: {
                String string;
                block13: {
                    Object object;
                    Globals globals2;
                    block11: {
                        block12: {
                            long l = b ^ 0x1BCDBBED6970L;
                            string = Rusherhack$130.field273();
                            CommandImpl9 c_88E34E = globals2;
                            try {
                                if (field169.isEmpty()) {
                                    return null;
                                }
                            }
                            catch (class_151 class_1512) {
                                throw CommandImpl9.a(class_1512);
                            }
                            globals2 = null;
                            try {
                                object = optional;
                                if (string == null) break block11;
                                if (!((Optional)object).isPresent()) break block12;
                            }
                            catch (class_151 class_1513) {
                                throw CommandImpl9.a(class_1513);
                            }
                            Iterator<Rusherhack$130> iterator = field169.iterator();
                            while (iterator.hasNext()) {
                                Rusherhack$130 c_BA455E = iterator.next();
                                while (c_BA455E.method_5477().getString().equalsIgnoreCase(optional.get())) {
                                    Rusherhack$130 c_BA455E2;
                                    c_BA455E = c_BA455E2;
                                    if (string == null) continue;
                                    globals2 = c_BA455E;
                                    break block13;
                                }
                            }
                            break block13;
                        }
                        object = field169.get(3 >> 2);
                    }
                    globals2 = (Rusherhack$130)object;
                }
                try {
                    try {
                        globals = globals2;
                        if (string == null) break block14;
                        if (globals == null) break block15;
                    }
                    catch (class_151 class_1514) {
                        throw CommandImpl9.a(class_1514);
                    }
                    Globals.mc.field_1687.method_2945(((class_1297)((Object)globals2)).method_5628(), class_1297.class_5529.field_26999);
                    field169.remove(globals2);
                }
                catch (class_151 class_1515) {
                    throw CommandImpl9.a(class_1515);
                }
            }
            globals = globals2;
        }
        return globals;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x755F;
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
                throw new RuntimeException("org/rusherhack/client/impl/CommandImpl9", exception);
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
            CommandImpl9.d[n2] = CommandImpl9.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CommandImpl9.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl9" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (j[n3] != null) {
            return n3;
        }
        Object object = i[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 4;
            case 1 -> 25;
            case 2 -> 0;
            case 3 -> 8;
            case 4 -> 31;
            case 5 -> 39;
            case 6 -> 37;
            case 7 -> 23;
            case 8 -> 13;
            case 9 -> 41;
            case 10 -> 54;
            case 11 -> 46;
            case 12 -> 32;
            case 13 -> 20;
            case 14 -> 36;
            case 15 -> 48;
            case 16 -> 18;
            case 17 -> 52;
            case 18 -> 53;
            case 19 -> 26;
            case 20 -> 49;
            case 21 -> 28;
            case 22 -> 61;
            case 23 -> 11;
            case 24 -> 43;
            case 25 -> 10;
            case 26 -> 45;
            case 27 -> 57;
            case 28 -> 15;
            case 29 -> 30;
            case 30 -> 17;
            case 31 -> 42;
            case 32 -> 22;
            case 33 -> 3;
            case 34 -> 16;
            case 35 -> 62;
            case 36 -> 55;
            case 37 -> 5;
            case 38 -> 24;
            case 39 -> 50;
            case 40 -> 29;
            case 41 -> 34;
            case 42 -> 63;
            case 43 -> 6;
            case 44 -> 51;
            case 45 -> 35;
            case 46 -> 40;
            case 47 -> 7;
            case 48 -> 14;
            case 49 -> 12;
            case 50 -> 19;
            case 51 -> 1;
            case 52 -> 33;
            case 53 -> 38;
            case 54 -> 47;
            case 55 -> 21;
            case 56 -> 56;
            case 57 -> 58;
            case 58 -> 44;
            case 59 -> 60;
            case 60 -> 9;
            case 61 -> 59;
            case 62 -> 2;
            default -> 27;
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
        CommandImpl9.j[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = i;
        i[0] = "$R\u0017\u0019X`/]\u0006V%x<Z\u000f\u001f";
        objectArray[1] = "\u0018$@:rd\u0013+Qu\u0013j\u0018 U/";
        objectArray[2] = "m\u000b\u0005\u007fL\u0013s\u0003\u001f0+\u0012b\u0018\u0012j\r\u0014";
        objectArray[3] = "k\u0019hg,}w\u0003j;6ig\u0000!*2aa\u0005{g7et\u0007!\u00f3";
        objectArray[4] = "dj\u007f<\u0015pdjh`\u0019\u007f~!h~\u0019jyP9'N(";
        objectArray[5] = "Y}\u0017nDcGu\r!&\u007f@h";
        objectArray[6] = "YI\u007f3\u0015KES}o\u000f_UP6~\bLS\u0015vr\u0013WPR{|\u0013WYU6i\u001eNS\u0015Vr\u0013WPR{|\u0013WYU";
        objectArray[7] = Boolean.TYPE;
        CommandImpl9.j[7] = "java/lang/Boolean";
        objectArray[8] = "\u0003w.~f[\u001fm,\"|O\u000fng3xG\tk=~}C\u001cig\u04ab";
        objectArray[9] = ";\\\u001a'\tn%T\u0000hto#T\u0002!mt8S\t4";
        objectArray[10] = "u\u0016STPj~\u0019B\u001b=n~\u0005vP\u000fsz\u0019FP";
        objectArray[11] = "sqtJ4 okv\u0016.4\u007fh=\u0007*<ymgJ'%u-a\u0001(1yq=6#;xfa');hfk\u0010";
        objectArray[12] = "\r4{;%j\u0013<atDo\u0013<b4js";
        objectArray[13] = "T04e\r\u0012!\u0010?j\u001c]@\u001e4a\u0018\u00074";
        objectArray[14] = "YA:P\u0007BYA-\f\u000bMC\n-\u0012\u000bXD{}KY\u0019";
        objectArray[15] = Double.TYPE;
        CommandImpl9.j[15] = "java/lang/Double";
        objectArray[16] = Integer.TYPE;
        CommandImpl9.j[16] = "java/lang/Integer";
        objectArray[17] = "G3pH~?[)r\u0014d+K*9\u0005`#M/cHm:Aor\u0010i$\\29\u0011c8D%9#z/F5R\bx#\\8";
        objectArray[18] = "5\u0018RM.T5\u0018E\u0011\"[/SE\u000f\"N(\"\u0017Qz\n";
        objectArray[19] = "{(O\fp\u007fg2MPjkw1\u0006Ancq4\\\fkgd6\u0006\u0405";
        objectArray[20] = "+_\u001b,YP7E\u0019pCD'FRaDW!\u0003\u000fg_Q-C\u001b,iJ+A\u0019cEv!Y\bkEB";
        objectArray[21] = "UVNK\u0013CUVY\u0017\u001fLO\u001dY\t\u001fYHl\u0003]G\u0018";
        objectArray[22] = "#('L?r#(0\u00103}9c0\u000e3h>\u0012aVa";
        objectArray[23] = Float.TYPE;
        CommandImpl9.j[23] = "java/lang/Float";
        objectArray[24] = "s@?\u00149\u0006s@(H5\ti\u000b(V5\u001cnzy\tl";
        objectArray[25] = "l\u0011\u0018!}\u001dp\u000b\u001a}g\t`\bQl`\u001afM\fj{\u001cj\r\u0018!\\\rw\u0017\u0016ah";
        objectArray[26] = "XYfG6?XYq\u001b:0B\u0012q\u0005:%Ec#\\j";
        objectArray[27] = "o\u001d7[\u0017No\u001d \u0007\u001bAuV \u0019\u001bTr'r@K\u0016";
        objectArray[28] = "[\f\u001dvUeP\u0003\f99f^\u0001\u000ev\u0015";
        objectArray[29] = Void.TYPE;
        CommandImpl9.j[29] = "java/lang/Void";
        objectArray[30] = "X:\u0000e\raS5\u0011*nlF3";
        objectArray[31] = "#<e\u001eYZ#<rBUU9wr\\U@>\u0006\"\u0001\u0004";
        objectArray[32] = "tlh~\u00122tl\u007f\"\u001e=n'\u007f<\u001e(iV+dI";
        objectArray[33] = "\u001b<O\u00009$\u001b<X\\5+\u0001wXB5>\u0006\u0006\r\u001dl";
        objectArray[34] = ".\nLe`\u00032\u0010N9z\u0017\"\u0013\u0005(~\u001f$\u0016_es\u0006(Vl'}\u0014 \u0014X";
        objectArray[35] = "R+p%B|L#jj>hV.i)";
        objectArray[36] = "\u00061\u0006\nd-\u00061\u0011Vh\"\u001cz\u0011Hh7\u001b\u000bC\u00178w";
        objectArray[37] = "JIn\u0004`\u0001VSlXz\u0015FP'I}\u0006@\u0015zOf\u0000LUn\u0004\\\u0001HYlXA\u0011QO`Du";
        objectArray[38] = "#w\nS*Z?m\b\u000f0N/nC\u001e4F)k\u0019S1B<iC\u0456";
        objectArray[39] = "\u0000^UG\u0005f\u001cDW\u001b\u001fr\fG\u001c\n\u0018a\n\u0002A\f\u0003g\u0006BUG2}\u001aAa\f\u0003g\u0006BU";
        objectArray[40] = "z/+(o=q :g\u0007=\u007f/)";
        objectArray[41] = "p\u0011\u001c;mnl\u000b\u001egwz|\bUvpizM\u001eczukM>czuk!\u000ef";
        objectArray[42] = "\nf\u0002b-?\u0016|\u0000>7+\u0006\u007fK/3#\u0000z\u0011b\u0400";
        objectArray[43] = "^\u001e%1D6^\u001e2mH9DU2sH,C$`-\u0010h\u0014\u0018=~Z,oNd-\u0010";
        objectArray[44] = ".s;$\u0018G0{!kPG*q9,Y\\jQ\"+EG)w?";
        objectArray[45] = "/ 1e\u0012,1(+*Z,+\"3mS7k\u00115aX0& 3a";
        objectArray[46] = "&W\u0019z5k:M\u001b&/\u007f*NP7+w,K\nz&n \u000b\u001b\"\"p=VP:\"j>J\f?i[?@\u0010 \u0017\u007f*N\u001b ";
        objectArray[47] = "\u001e\u0016IB\"\u0001\u001e\u0016^\u001e.\u000e\u0004]^\u0000.\u001b\u0003,\u000fYv^";
        objectArray[48] = "e7\f\u0017mZy-\u000eKwNi.EZsFo+\u001f\u0017~_ck\nZ|Jy6\u0004Kl\u0001z$\bRz[$\f&PgFd\u0016\u000eKiJx'\u0004LqKC+\u001f\\mNi1;X|Do1";
        objectArray[49] = "\\~fH;W@dd\u0014!CPg/\u0005&PV\"d\u0010,LG\"u\u001f9G\u001dIw\u0003'Vpmo\u0005,N_mc\n,";
        objectArray[50] = "F/(^|<^,sF\u00185@&iQb/W!\u0012\u0003!\"Mt#\u0007(-\u0006LqZ|0[&`\u0003j.=";
        objectArray[51] = "`\r]7\u001e\u00074Q^<p\u00b2^\u0000^7NKd@O \u0015zd_\u0007;\u000b\b2\u000fF:p";
        objectArray[52] = "T3WQ4\u0001\u0007-@HE\u001fT5[U)-\u0007p\u0004\t|zW6\u0003I+\u0004Ft\u0005HE\u0011D9\u0005\t/\u0013D-\u00052*DA \u0001\u000e;\u0016[v;";
        objectArray[53] = "K]x$x|\u001d\r9%\u0003k\u001cN!)oYL\u0002{\u007f\u0003nHP-.ns\u0013\f.N";
        objectArray[54] = "bSp$K\u0000bYo; \u0000oCR)D\u0012o?5yL\u001f:\u000e1pCT\u0002";
        objectArray[55] = "QJluY-\u0007\u001a-t\":\u0006Y5xN\bP\u001bi\"\u001e_\u0004\u001b-v\u0018c\u0015I7 \"";
        objectArray[56] = ".z\f|M\u001f7(\u0015a}\u0002<9(o\u0016\u000e<9py\r\u0007;x\u0012t\u0005\u000b2E";
        objectArray[57] = "iMC\u0005/-?\u001d\u0002\u0004T\u0193SH\u001c\u000e*\"cF\u001a\te";
        objectArray[58] = "eD\u0016A3R%U\u0001\u001a\u0002\t.|\n\u0012y\u00053XpBkUlX\u0010\r|\u0002e$";
        objectArray[59] = "}\u001a]\u000e\u001bax\u0007S\\u4x\tU\t\"c'T\u000ee\u00133`ZZ\nOdg\u001e";
        objectArray[60] = "\u00172\u007fS\u0001r\f\"$\rpW/\u001a\u000fr=\u001c\u00172\u007fS\u0001r\f\"$\r";
        objectArray[61] = "I{7U4\u0001O+b^F\u000fF:2[*=\u0014}k\fwjE9jG(\u0014T{lFF";
        objectArray[62] = "uN\u0002v\u0017%eC\u000bmz4pV\u001fr\u00138IX\u001fb\u0017^*XF&\u0006>eO\u0011/z";
        objectArray[63] = "?Uh\u0006\u001emq\u001c!\u0014 u\u007f\u0000\"\u0001\\symbQO~l\u0011$\u0017\u001ch\u0003";
        objectArray[64] = "du-J\u0018\u001f$d:\u0011)J9iKM\u0010I$-zI\u0019Fo\u0015";
        objectArray[65] = "r:]\u000fE?.mZK.5y/DVB\u0007.b\u0018\f.:r2ZL\u001e4t5\u00151Sn~2JV\u00112(5$RN4j5NC\u0017\"tS";
        objectArray[66] = "\u0014\u0013K7.\u0017T\u0002\\l\u001f@A\u000bQx\u001f\u001dD\u0015\u00138%]U\u0002H\t";
        objectArray[67] = "if>,h\f=:='\u0006\u045cWk=,8@m+,;cqm4d }\u0003;d%!\u0006";
        objectArray[68] = "wu(yv\u0007!%ix\r.Mtn+v\u001b3e,-w";
        objectArray[69] = "?\u0001h\u0000F%.Cn\u0001(50\u00134\u0017\u007fbjCi{A%7B)FZ%#@";
        objectArray[70] = ";~jjA\u0005$! j3\u0015';\u001b9U\u0005'#4=_nw.miO\u000e89:`3\r*#.6Y\u001cs50P";
        objectArray[71] = "%Zn\u001f9\u001e8\u00012\u001cY\u0016(\u001fl\u00145$tR0s9J'\u000fl\u001e$\u0011{\f\fN0N|\u001fl\u0001'\u0019uc";
        objectArray[72] = "0ZK\u001b6\u0004+J\u0010EG-\u0007fp\u00075Q,Y\u001e\u001c%\nr";
        objectArray[73] = "\u001cN-knpZ\u0001\"a\u0004\u054d`\u0005p>`o\u0012\u001dsex";
        objectArray[74] = "\u00119\u000e`\u000bk_pGr5|J{sg^r-\u007f\u0004p\frJ<\u0007|\\\u0012NaZpSx_8Ln5";
        objectArray[75] = "\u0003\t[yk!UY\u001ax\u00106T\u001a\u0002t|\u0004\u0007^\\,\u0010<\u0007\u001e\u000b),-U\u0004]\u0013";
        objectArray[76] = "\u0011\u000b\u0005\u001fC[M\u000fG^x\u001a\u0013\u0011:M\u0006\u0007N\u000e\u0007V\u0006\u0013LwSZ\u001e]\u000bJHZ\n_r";
        objectArray[77] = "\u00182\u001f\u00167oV{V\u0004\tlIoH\u0006dWJ\nQ\u0004b{]5\u001eC2{$7FE0jDxQ\u00129\u0016";
        objectArray[78] = "MX5A\u0011\u0017\\\u001a3@\u007f\u0007BJiV(P\u0018\u001a7:\u0016\u0017E\u001bt\u0007\r\u0017Q\u0019";
        objectArray[79] = "\rWL\u0004r1C\u001e\u0005\u0016L'\\\u0013|\u0000*)O\u0012L\u000e,.\u0000oES 8\t^AZ/s1";
        objectArray[80] = "CJzy\u0004XE\u001a/rvVL\u000b\u007fw\u001ad\u001bL$*O3H\ty,\u000f\u000eS\tm.v";
        objectArray[81] = "\u0001f6(pYW6w)\u000bNVuo%g|\u000696~\u000bBEo3;6YE{1BbU]5v\u007fyUI7\u000f+uM\u0007p20uY\u0005\tl\"oU]c}{yK;";
        objectArray[82] = "=\fs==Mk\\2<FZj\u001f*0*h:_uhF\u0004i\u001d&0/N8\f2W";
        objectArray[83] = "!(`~.m'x5u\\c.iep0Qy.>.c\u0006*kc+%;1kw)\\";
        objectArray[84] = "W{\b&d\"\u000b\u007fJg_cM}K\u001d6fR;N -fF97t!~\b~\no!j\n\u0007";
        objectArray[85] = "dX\u0006So^&\u0004PT\u0001Wx\u000b\b^V\u0003'W]\u0003\u0001D'\f\r\\f\u0006{Z\n";
        objectArray[86] = "_#rj3\u0017\ts3kH\u0000\b0+g$2_wp:pe\f2-<1X\u001729>H";
        objectArray[87] = "=T\u0003\u0016 !7\u0002\ty y)W\u0001\u0005Np5Y\u0007\u0017qzcShH*%jJT\u00055tn2\u0006\u001f%q=\r\fI/\u001e";
        objectArray[88] = "&xb\u007f\u00051%zq|>n8gy|`i8}}\u0000Q>$i*<@l>?\u0010";
        objectArray[89] = "$`E~<\u000ej)\fl\u0002\ru=\u0012now!a\u0019`:F%h\u0016+\u0002JqeLlb\u0005f2E\u0010";
        objectArray[90] = "\u000b\u001f\u0002\u0007\u0013=AN\u0013\u0013t;]\r'\u0017\u000e5V\u001e|\u0005\u0012?_\u001fC\u000fD50";
        objectArray[91] = "\u000b^(,L2]\u000ei-7%\\Mq![\u0017\f\u000e!z78\r\tk~NzJNzFY?\tJ\u007f8H}\u000fK\u0011%W$OW{4\u000e2Q1";
        objectArray[92] = "wO\tOE,}\u0019\u0003 Uz}T\u000fgE\u0013 \u0010\u000eP\u0013\"$\u0019\u0001\u001b+}\u007fB\rN\u0014w)Hb";
        objectArray[93] = "\u0002s\b;i\u0015Qm\u0017/VM^u\b5:\u007f\n4Soi(Zw\u000en/\u0015Aw\u001alVBUh\u0016/fLSoYR";
        objectArray[94] = "#\u0011\u0017:\u0001>>\u0019\u0013/?\u0100O\u0001R0P$rF\u000fmO";
        objectArray[95] = "G?\u001c0ItI|\u001fuy<x#\u0004#\u0016~G)R)y~\u001e&\r&FtH,b";
        objectArray[96] = "Dm\u001f \u001d@CxHc-RBx>:Q\\Sus7PM\u0011?\u00195PY\u0011\u0004";
        objectArray[97] = "\u0014S,?u4\t[(*K\u04e0xV;* o\u001dK3.5";
        objectArray[98] = "\u0019Y\u00117=2\u0004Q\u0015\"\u0003\u01e2u\\\u001e f%\u0013\bT;g";
        objectArray[99] = "fSJ<\rC0\u0003\u000b=v\u026f\\R\u0015=\u0019_cXC7v";
        objectArray[100] = "\u0016\t\u000bw\u000b-@YJvp:A\u001aRz\u001c\b\u0016]\t$O_E\u0018T!\tb^\u0018@#p";
        objectArray[101] = "5\u0004f7nD0\u0019he\u0000\u00110\u0017n0WFn@6\\e\u0005i\nza}\u0010/\u0018";
        objectArray[102] = "%ecx4wett#\u0005*oHa=hM,<i6=|(5f}\u0005t,iu~4p%f>F";
        objectArray[103] = "\u0014\u0018\u0003\u00132q\u001eN\t|17\u0007\u0017\f\u0007\u001d!\u001c\u0019\u0012\u0011\u0017'\u0001\u0013h\u0012:%\u0015\u0010W\u0018l/zC\u0001Ae2\u001a\f\u0016\u0016lN";
        objectArray[104] = "Mn\u001b5=g\u000b(H#R}\u001a'\b_k\"\u001b'Lno+\u0014lt";
        objectArray[105] = "\u001b\u0013|tVZOO\u007f\u007f8N%O~|\u0004ZDT.)G'DOq.EF_\u001f$m8";
        objectArray[106] = "5|;yEBw;|h}U,-go*\u0005vx3\u0003\u0005\u0007u:;zG@2+";
        objectArray[107] = "Uj=\u0003J%\u0003:|\u000219\u000eh`\u0005fiW<>i[1\u000e{yYU7\t4";
        objectArray[108] = "D0nZ7~\u00184,\u001b\f/@7Q\br\"\u001b5l\u0013r6\u0019L8\u001fjx^q#\u001f~z'";
        objectArray[109] = "A_wT\u0010s\u0017\u000f6Ukd\u0016L.Y\u0007VF\u000fv\u0001ko\u0004\b5P\u0015~F\u000e4>\u0002\u007f\u001d\f7\u0003\u0019\u007f\t\u000eN";
        objectArray[110] = "x(+&[;$\u007f,b01s=2\u007f\\\u0003#zb'\rTu<\"&\u000b>w<6&07~%,~Z&'32\u0018";
        objectArray[111] = "xsV\u0004[@6:\u001f\u0016eX?\u0006\u0003\u0012\u0019HDv\u000fW\\E$9\u0018\u0000U9";
        objectArray[112] = "\u0003L)X@*E\nzN/6P\u000e\u0000__*9H/\u000f\u0016*Y\u00078X\u001fV";
        objectArray[113] = "X\u0002@\u000fh_C\u0012\u001bQ\u0019\\X\r\u0012\u000eb1\u0018I\u0017\u001a!\u0000\u001c@\u0018Q\u0019\fHMB\u0016yC_\u001aKj";
        objectArray[114] = "I([\u0002D\u0011\u0007a\u0012\u0010z\u0003\u0011}\u0002\u0016z\u000b\u0015t\u0015\n\u0010\u001aLb\u000bl";
        objectArray[115] = "bLJ=\u001086\u0010I6~\u01e6\\M\u0011k\u0010{%\u0003X\"\u0002";
        objectArray[116] = "<\u007fR1H\u0003-=T0&\u00133m\u000e&qDi=RJO\u00034<\u0013wT\u0003 >";
        objectArray[117] = "K\u0011\u000e\u001cA>\u001dAO\u001d:)\u001c\u0002W\u0011V\u001bKE\fL\u0003L\u0018\u0000QJCq\u0003\u0000EH:";
        objectArray[118] = "@E\u0016|-\u0003]M\u0012i\u0013\u043d,USv|\u0019\u0011\u0012\u000e+c";
        objectArray[119] = "BNL\u000eH\u001e\u0014\u001e\r\u000f3\t\u0015]\u0015\u0003_;F\u0019N^3\u0003FY\u001c^\u000f\u0012\u0014CJd";
        objectArray[120] = "]\u001fX&\f7F\u000f\u0003x}\u0015e7.\b!\u0018c+c:\u000fbA\u001c\r!\u001f9\u001f";
        objectArray[121] = "<\\afub:\f4m\u0007l3\u001ddhk^dZ?67\t7\u001fb3~4,\u001fv1\u0007";
        objectArray[122] = "O\u0017}g\u007fr\u0001^4uAb\u001fCM0xg\u0003\u0017|4qhH/p`|2\u000fO?w+;s";
        objectArray[123] = "dv\u0004\u0000Tz8rFAo<`PRW\u000e)aq;R\u0011&;s\u0006I\u001129\nRE\t|~7IE\u001d~\u0007";
        objectArray[124] = "Fk\u0010D14\u0010;QEJ#\u0011xII&\u0011B<\u0012\u0015J)B|@\u0014v8\u0010f\u0016.)&\u0018zOD8\u007f\u000ed)";
        objectArray[125] = "\b\u0011\u001eSw*\u001d\u001aIC\u0007,\u0015\\<G{\"\u0004Q0M\u0007)\u001eA\u000f\\7'\u0018F@!";
        objectArray[126] = "wj.M\u0004W!:oL\u007f@ yw@\u0013rp5,\u0017\u007fO+diZOA-c&'\u001cE){qM\r\u001c?e\u0017";
        objectArray[127] = "%\u007fWp%48wSe\u001b\u0469IlN#r)-v\u0010fw";
        objectArray[128] = "c4fb4]fku/WO_ep48\r`o&>W\r9`y1h\u0007oj\u0016";
        objectArray[129] = "u[2`mc#\u000bsa\u0016t\"HkmzFr\n1:\u0016{)Uuw&u/R:\n";
        objectArray[130] = "7{[\u0006_\u007f!9\u000b\f4!:\tU\u001dX/?2P\u0000V}";
        objectArray[131] = "\u0005\u0002O\u0015/o\u0003HI\u001bJeW\u0015#I*1R\u0015I\u0018$4\ny\u001d\r&o^\u001a\u001bG a;";
        Object[] objectArray2 = objectArray;
        objectArray[132] = "Zp^ &)\u0006dX(T\"P}ZY28=g@y*9\riF~eDWkGf)tYm@)T";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = CommandImpl9.m(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                CommandImpl9.i[n] = clazz = Class.forName(j[n]);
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
        Field field = CommandImpl9.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = CommandImpl9.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = CommandImpl9.m(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandImpl9.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandImpl9.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandImpl9.g(clazz3, string2, clazz2)) != null) {
                    CommandImpl9.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandImpl9.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandImpl9.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandImpl9.n(105471649887123L, 0L);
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
        Method method = CommandImpl9.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = CommandImpl9.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = CommandImpl9.m(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = j[n];
                int n3 = string2.indexOf(8);
                clazz3 = CommandImpl9.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandImpl9.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandImpl9.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandImpl9.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandImpl9.n(105471649887123L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandImpl9.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandImpl9.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandImpl9.n(105471649887123L, 0L);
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
            if (c == '\u00ef' || c == '\u00da' || c == '\u00cc' || c == '\u00ec') {
                field = CommandImpl9.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ef' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00da' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cc' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = CommandImpl9.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'S' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = CommandImpl9.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl9" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(CommandImpl9.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CommandImpl9.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

