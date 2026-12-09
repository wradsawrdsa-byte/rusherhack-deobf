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
import java.util.Map;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.JsonSerializableImpl2;
import org.rusherhack.client.impl.RusherhackImpl26;
import org.rusherhack.client.impl.Rusherhack$130;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.RenderImpl7;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.local.LocalAccess;

public final class CommandImpl11
extends Command {
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    @CommandExecutor(subCommand={"delete", "del"})
    @CommandExecutor$Argument(value={"macro"})
    private String field425(JsonSerializableImpl2 iNamed) {
        long l = b ^ 0x17A833F89CABL;
        CommandImpl11 c_AFC0B0 = iNamed2;
        INamed iNamed2 = iNamed;
        iNamed = c_AFC0B0;
        RusherhackImpl49.field381.field469().invoke30((JsonSerializableImpl2)iNamed2);
        long unused0 = 0x6E3DD34A16860A45L ^ l;
        return "Removed macro " + ((JsonSerializableImpl2)iNamed2).getName();
    }

    @CommandExecutor
    @CommandExecutor$Argument(value={"macro"})
    private void method25(JsonSerializableImpl2 iNamed) {
        long l = b ^ 0x7791FBDE9448L;
        CommandImpl11 c_AFC0B0 = iNamed2;
        INamed iNamed2 = iNamed;
        iNamed = c_AFC0B0;
        ((JsonSerializableImpl2)iNamed2).onKeybindEvent();
    }

    @CommandExecutor(subCommand={"create"})
    @CommandExecutor$Argument(value={"name", "key"})
    private String field535(String object, Optional<IKey> optional) {
        long l = b ^ 0x1294E1A2B574L;
        CommandImpl11 c_AFC0B0 = object3;
        Object object3 = object;
        object = c_AFC0B0;
        JsonSerializableImpl2 c_17A0D4 = RusherhackImpl49.field381.field469().invoke4((String)object3);
        if (c_17A0D4 != null) {
            long unused0 = 0x556C63C09CD38DCCL ^ l;
            String string = "Created macro " + (String)object3;
            optional.ifPresent(object2 -> {
                long l = b ^ 0x67DC3899F056L;
                JsonSerializableImpl2 c_17A0D4 = c_17A0D4;
                c_17A0D4 = object2;
                object2 = c_17A0D4;
                RusherhackImpl49.field381.invoke113().setBind((IBindable)object2, (IKey)((Object)((IBindable)((Object)((IKey)((Object)c_17A0D4))))));
            });
            return string + optional.map(iKey -> {
                long l = b ^ 0x23BFB90122L;
                long unused0 = 0x7F0E56222CEEFA64L ^ l;
                return " and bound to " + iKey.getLabel((5 >> 2) != 0);
            }).orElse("");
        }
        long unused1 = 0x18AC4809E9FA4C70L ^ l;
        long unused2 = 0x53EAFA2D5A2C488BL ^ l;
        return "Macro " + (String)object3 + " already exists";
    }

    public CommandImpl11() {
        super(RusherhackImpl26.field571(":&458"), RenderImpl7.field245("Manage macros"));
        long l = b ^ 0x6D5D7ACBF172L;
        CommandImpl11 c_AFC0B0 = this;
        long unused0 = 0x17F9B3C6F94BFE73L ^ l;
        long unused1 = 0x62B99C42E2803A98L ^ l;
        String[] stringArray = new String[3 & 5];
        long unused2 = 0x457FC4735E645F39L ^ l;
        stringArray[2 & 5] = RusherhackImpl26.field571("*6$%($");
        c_AFC0B0.addAliases(stringArray);
    }

    @CommandExecutor(subCommand={"bind"})
    @CommandExecutor$Argument(value={"macro", "bind"})
    private String string9(JsonSerializableImpl2 c_17A0D4, IKey object) {
        long l = b ^ 0x2A1F75A89635L;
        CommandImpl11 c_AFC0B0 = object2;
        Object object2 = object;
        object = c_AFC0B0;
        RusherhackImpl49.field381.invoke113().setBind(c_17A0D4, (IKey)((Object)((IBindable)((Object)((IKey)object2)))));
        long unused0 = 0x563852E27EC7D1F2L ^ l;
        long unused1 = 0x59BCDC7B2A6DD593L ^ l;
        return "Bound macro " + c_17A0D4.getName() + " to " + object2.getLabel(3 >> 1);
    }

    @CommandExecutor(subCommand={"remove", "rm"})
    @CommandExecutor$Argument(value={"macro", "command"})
    private String field613(JsonSerializableImpl2 c_17A0D4, String object) {
        long l = b ^ 0x2454D8174C6FL;
        CommandImpl11 c_AFC0B0 = object2;
        Object object2 = object;
        object = c_AFC0B0;
        try {
            if (c_17A0D4.method51().remove(object2)) {
                long unused0 = 0x1169698DCB38C5E0L ^ l;
                long unused1 = 0x49891C21A8FB88BDL ^ l;
                return "Removed command " + (String)object2 + " from macro " + c_17A0D4.getName();
            }
        }
        catch (class_151 class_1512) {
            throw CommandImpl11.a(class_1512);
        }
        long unused2 = 0x128E2E582AA865FEL ^ l;
        long unused3 = 0x28CA45AD5EF6A17BL ^ l;
        return "Command " + (String)object2 + " does not exist in macro " + c_17A0D4.getName();
    }

    @CommandExecutor(subCommand={"list"})
    @CommandExecutor$Argument(value={"macro"})
    private String method16(Optional<JsonSerializableImpl2> object) {
        StringBuilder stringBuilder;
        block26: {
            StringBuilder stringBuilder2;
            block25: {
                String string;
                long l;
                block24: {
                    Object object2;
                    block23: {
                        l = b ^ 0x7CC2C49CE15FL;
                        CommandImpl11 c_AFC0B0 = iNamed;
                        stringBuilder2 = new StringBuilder();
                        string = Rusherhack$130.field273();
                        try {
                            try {
                                object2 = object;
                                if (string == null) break block23;
                                if (((Optional)object2).isPresent()) {
                                }
                                break block24;
                            }
                            catch (class_151 class_1512) {
                                throw CommandImpl11.a(class_1512);
                            }
                            object2 = ((Optional)object).get();
                        }
                        catch (class_151 class_1513) {
                            throw CommandImpl11.a(class_1513);
                        }
                    }
                    INamed iNamed = (JsonSerializableImpl2)object2;
                    long unused0 = 0x594D9EBE59134A0DL ^ l;
                    stringBuilder2.append(((JsonSerializableImpl2)iNamed).getName()).append(RenderImpl7.field245("<enc:76f65a8b>"));
                    int n = 5 >> 3;
                    int n2 = n;
                    while (true) {
                        block27: {
                            if (n2 >= ((JsonSerializableImpl2)iNamed).method51().size()) break block25;
                            object = ((JsonSerializableImpl2)iNamed).method51().get(n);
                            try {
                                try {
                                    try {
                                        stringBuilder = stringBuilder2;
                                        if (string != null) {
                                            int n3 = n;
                                            n2 = n3;
                                            long unused1 = 0x601828EB06AC8299L ^ l;
                                            stringBuilder.append(n3 + (3 >> 1)).append(RusherhackImpl26.field571("iw")).append((String)object);
                                            if (string == null) continue;
                                        }
                                        break block26;
                                    }
                                    catch (class_151 class_1514) {
                                        throw CommandImpl11.a(class_1514);
                                    }
                                    if (n2 != ((JsonSerializableImpl2)iNamed).method51().size() - (2 ^ 3)) {
                                    }
                                    break block27;
                                }
                                catch (class_151 class_1515) {
                                    throw CommandImpl11.a(class_1515);
                                }
                                stringBuilder2.append(RenderImpl7.field245("\u0015"));
                            }
                            catch (class_151 class_1516) {
                                throw CommandImpl11.a(class_1516);
                            }
                        }
                        n2 = ++n;
                    }
                }
                long unused2 = 0x6B70FC8FCFC15EA6L ^ l;
                stringBuilder2.append(RusherhackImpl26.field571("<enc:34341b2a>"));
                int n = 3 >> 2;
                int n4 = n;
                while (true) {
                    block28: {
                        if (n4 >= RusherhackImpl49.field381.field469().field131().size()) break;
                        JsonSerializableImpl2 c_17A0D4 = RusherhackImpl49.field381.field469().field131().get(n);
                        try {
                            try {
                                try {
                                    stringBuilder = stringBuilder2;
                                    if (string != null) {
                                        int n5 = n;
                                        n4 = n5;
                                        long unused3 = 0x6B1B6B6074D203EFL ^ l;
                                        long unused4 = 0x89F750B740123C2L ^ l;
                                        long unused5 = 0x620C11EE8A44D419L ^ l;
                                        stringBuilder.append(n5 + (3 >> 1)).append(RenderImpl7.field245(">?")).append(c_17A0D4.getName()).append(RusherhackImpl26.field571("<enc:4e826e33>")).append(c_17A0D4.method51().size()).append(RenderImpl7.field245("<enc:7d66a634>"));
                                        if (string == null) continue;
                                    }
                                    break block26;
                                }
                                catch (class_151 class_1517) {
                                    throw CommandImpl11.a(class_1517);
                                }
                                if (n4 != RusherhackImpl49.field381.field469().field131().size() - (4 ^ 5)) {
                                }
                                break block28;
                            }
                            catch (class_151 class_1518) {
                                throw CommandImpl11.a(class_1518);
                            }
                            stringBuilder2.append(RusherhackImpl26.field571("]"));
                        }
                        catch (class_151 class_1519) {
                            throw CommandImpl11.a(class_1519);
                        }
                    }
                    n4 = ++n;
                }
            }
            stringBuilder = stringBuilder2;
        }
        return stringBuilder.toString();
    }

    @CommandExecutor(subCommand={"add"})
    @CommandExecutor$Argument(value={"macro", "command"})
    private String invoke19(JsonSerializableImpl2 iNamed, StringCapture stringCapture) {
        long l = b ^ 0x40121B0E25B0L;
        CommandImpl11 c_AFC0B0 = iNamed2;
        INamed iNamed2 = iNamed;
        iNamed = c_AFC0B0;
        StringCapture stringCapture2 = stringCapture;
        ((JsonSerializableImpl2)iNamed2).method51().add(stringCapture2.string());
        long unused0 = 0x5D2E208C8087EB14L ^ l;
        long unused1 = 0x548EA91A2BAB656AL ^ l;
        return "Added command \"" + stringCapture2.string() + "\" to macro " + ((JsonSerializableImpl2)iNamed2).getName();
    }

// [decompilation] body replaced: obfuscated control flow
    static {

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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6531;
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
                throw new RuntimeException("org/rusherhack/client/impl/CommandImpl11", exception);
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
            CommandImpl11.d[n2] = CommandImpl11.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CommandImpl11.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl11" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 23;
            case 1 -> 57;
            case 2 -> 46;
            case 3 -> 36;
            case 4 -> 55;
            case 5 -> 7;
            case 6 -> 10;
            case 7 -> 24;
            case 8 -> 31;
            case 9 -> 29;
            case 10 -> 50;
            case 11 -> 45;
            case 12 -> 33;
            case 13 -> 41;
            case 14 -> 4;
            case 15 -> 51;
            case 16 -> 40;
            case 17 -> 27;
            case 18 -> 16;
            case 19 -> 20;
            case 20 -> 44;
            case 21 -> 14;
            case 22 -> 54;
            case 23 -> 25;
            case 24 -> 1;
            case 25 -> 12;
            case 26 -> 9;
            case 27 -> 17;
            case 28 -> 39;
            case 29 -> 32;
            case 30 -> 56;
            case 31 -> 34;
            case 32 -> 63;
            case 33 -> 19;
            case 34 -> 11;
            case 35 -> 42;
            case 36 -> 48;
            case 37 -> 53;
            case 38 -> 22;
            case 39 -> 49;
            case 40 -> 28;
            case 41 -> 6;
            case 42 -> 38;
            case 43 -> 2;
            case 44 -> 18;
            case 45 -> 26;
            case 46 -> 13;
            case 47 -> 43;
            case 48 -> 30;
            case 49 -> 8;
            case 50 -> 3;
            case 51 -> 21;
            case 52 -> 0;
            case 53 -> 62;
            case 54 -> 59;
            case 55 -> 60;
            case 56 -> 37;
            case 57 -> 61;
            case 58 -> 5;
            case 59 -> 58;
            case 60 -> 35;
            case 61 -> 52;
            case 62 -> 15;
            default -> 47;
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
        CommandImpl11.i[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = h;
        h[0] = "[B\u0014eywGX\u00169ccW[](gkQ^\u0007eboD\\]9nlPU\u0001e\u0266";
        objectArray[1] = "\u000e$w}5\b\u0005+f2H\u0010\u0016,o{";
        objectArray[2] = "e\u0005QzE\by\u001fS&_\u001ci\u001c\u00187[\u0014o\u0019Bz^\u0010z\u001b\u0018\u0210";
        objectArray[3] = "}G0\u0013\u0002}}G'O\u000erg\f'Q\u000eg`}u\b^";
        objectArray[4] = "]x\u0013\u001d\u0004eAb\u0011A\u001eqQaZP\u001ayWd\u0000\u001d\u001f}BfZ\u039a";
        objectArray[5] = "I\u0017<[MGW\u001f&\u0014/[P\u0002";
        objectArray[6] = "\u0012\nVn\\N\u000e\u0010T2FZ\u001e\u0013\u001f#BR\u0018\u0016En\u0471";
        objectArray[7] = "6 \f\u00117>*:\u000eM-*:9E\\)\"<<\u001f\u0011,&)>E\u01c4";
        objectArray[8] = ":\u001c@\u0004,z1\u0013QKQb\"\u0014X\u0002@c9\u0011R\u0000p";
        objectArray[9] = "\u000fH)@(\u0010\u0013R+\u001c2\u0004\u0003Q`\r6\f\u0005T:@3\b\u0010V`\u00d4";
        objectArray[10] = Integer.TYPE;
        CommandImpl11.i[10] = "java/lang/Integer";
        objectArray[11] = "gyZ]\u0014\rlvK\u0012u\u0003g}OH";
        objectArray[12] = "A/#{!x_'94@}_':tna";
        objectArray[13] = Boolean.TYPE;
        CommandImpl11.i[13] = "java/lang/Boolean";
        objectArray[14] = "\u0000v\u0014`\"(\u001cl\u0016<8<\fo]-<4\nj\u0007`90\u001fh]\u008f";
        objectArray[15] = "<h3u\u0003\u0000 r1)\u0019\u00140qz8\u001e\u00076462\u001f\u0011}q1\"_<\u0018\u007f-";
        objectArray[16] = Void.TYPE;
        CommandImpl11.i[16] = "java/lang/Void";
        objectArray[17] = "\u001d\u0019RipV\u0001\u0003P5jB\u0011\u0000\u001b$mQ\u0017EV(oN\u0013\u0005QicQ\u0015\u001eX\"lW\\8A5kM\u0015(T7vV\u0000\u000e";
        objectArray[18] = "_NO[GbCTM\u0007]vSW\u0006\u0016ZeU\u0012J\u001c[s\u001e~A\u001bQZQRI\u0012Per][\u0010";
        objectArray[19] = "1J<CqO-P>\u001fk[=Su\u000elH;\u00169\u0004m^pq\u0019\u0004m^?Z7\b";
        objectArray[20] = "\u0011J.U:q\rP,\t e\u001dSg\u0018$m\u001bV=U!i\u000eTg\u017b";
        objectArray[21] = "0JRB)~,PP\u001e3j<S\u001b\u000f4y:\u0016V\u00036f>VQB\u001ai,LG\r8\u007f\u001cWX\u0001:e;";
        objectArray[22] = "3\u001bgR\u0013[F;l]\u0002\u0014;#\u007fZ\u000b]S";
        objectArray[23] = "s{c{\\amsy4\u0014awyas\u001dz7\\`t\u0011`pu{";
        objectArray[24] = "C\u007f7@,b]w-\u000fdbG}5Hmy\u0007].OqbD{3";
        objectArray[25] = "I\u001e#E^\rHG%Ce\u0104r\u001c!\u001b\\P\u000fU7\u0016\u0007`";
        objectArray[26] = "AB\bq\u000b\u0011\u001cX\u0002{`\u0474}\u0003U~X\u0017\u0010\u0002\fx^,";
        objectArray[27] = "3DQ4kH7FBl\u000e\u048d\u000e\u0012Pk7\ns[Ffl:";
        objectArray[28] = "aV\u0018WJc5_\u0014Gw{gI.K\u0011l\nY\nN\u0015ceV\u001fZ\u0017\u0000cZ\u0018R\u0019\u007fcZ\rNwjnH\b\u0010\u001cbv\u0005\u001d*";
        objectArray[29] = "?1k[\u001c]~$9Ap\u0261\u000139Z\rXop}Ep";
        objectArray[30] = "]t\"z5\u000f\tav I\u0003\u0017F#a$dRs?# \u001aVr.aI[\u0015s~s7_\u0014b<\u001a";
        objectArray[31] = "P|\tk`RQ%\u000fm[\u00e2k=L7&X\u0005~\b([\u0002\u00068N6)\u0006\u0004+\u0016S";
        objectArray[32] = "\u0018*\u0004;\u00074Q<\t`72B$\u000f\u0002\b\"D<\u000e\u007fKpA7b";
        objectArray[33] = "$\u0010@\u0010_%p\u0005\u0014J#/o7_\u001dX#r\u0013%A\u001dw{\u0013C\u001aA,mo";
        objectArray[34] = "6\u0004@\u0003h;b\u0011\u0014Y\u0014?k\u0007%\\l(?\u0012[Xm9}{";
        objectArray[35] = "%q5-J\u0000*-43q\u04c6L1o.\fW\"r+1qHw-)-\u001f\u000b32T";
        objectArray[36] = "\f\u0011\">#E\b\u00131fFX\\\u0000\u0019n#Z1\u0004dc;P_G |F";
        objectArray[37] = "!\u0017,\u0018t\u0002|\r&\u0012\u001f\u04d6\u001d\u00019\u000bu\u0001y]&Pb?";
        objectArray[38] = "X4Tj<i\\6G2Y|\u0003\u001aD\"3z\u00035d-4}\u0019YC7$w_2K/ibe";
        objectArray[39] = "\nPv\u001b$\u001bXQpz\u023a\"\u001d\u0016{\u0007xL^Rdzg\u0019\u0001Px\u0014$]\u001e-";
        objectArray[40] = "#WXl\u001aH|]\u001c,w@\u001a\u0003Mb\u000f\u0014\"_\\n\u000b) WQhJ\u0011|F]lw";
        objectArray[41] = ";+4=dbz<pl\u001eea\u0017w*\u007f\u007fiLskzda\"0/e\u0019";
        objectArray[42] = "t\u0005]#\u000evsTV~bcc\u0015\u0006}\r\u0018gT\u0003f\u0005v$\u0010\u001c\u001b";
        objectArray[43] = "\u007fC\u0012\u0012/06U\u001fI\u001f$(St\u0014g5}V\n\u0010f$??E\u0015&\"8Y\u001eI}4D";
        objectArray[44] = "9@f\\J\u0004k\u00178I1T;\u0016KDPT,\u0017y _B;\u0018{OL\u0005&\u0006\u0002JU@;@iBM\r.z";
        objectArray[45] = "\u0003/sqK\u0006J9~*{\u0014U/\u0015w\u0010\u001cR?h4B\u0019YS*0\u0003BQ-.1\u0012\u00008";
        objectArray[46] = "3\u001f,|D^r\bh->Lv\u0000~wR%vCwlYK5\u0007h\u0011\u0003B1\u0015ijBUuD\u0013";
        objectArray[47] = "\u0005'<({q\u0004~:.@\u018f>#/myyL'-~!\u001c\u000f {\u007f<zT| i@";
        objectArray[48] = "6f\u001f_\u0002:bsK\u0005~4oazPO7|u\u0003M\u0005l}\u0019J@\u001b1zr\u001eUOk\u0006";
        objectArray[49] = "i|PR\u0003\u0015(k\u0014\u0003y\u0007,c\u0002Y\u0015nkp\bU\u0015\u0013(\"\r^yS3$\u0002E\u0002\u0012$`S?";
        objectArray[50] = "\u0000[\u0003)\u0005<\u0000[\u00165k,\u0004H;8\u0001.\r4NoR,\u0015R\u00153\t:iLD5\u0016$\u0007\u000f\u0000*k";
        objectArray[51] = "Su Xo\u0005\u0007`t\u0002\u0013\u000f\rR?Uh\u0003\u0005vEX-_\f0yT\u007f\u000f\u001c\n/\\n\u0002Ya'D#\u0017c";
        objectArray[52] = "h\rnG-\u00045\u0017dMF\u03f1TKpR7Ri\u0016jX=";
        Object[] objectArray2 = objectArray;
        objectArray[53] = "7\u001d/i{g~\u000b\"2K`a\u0004..&\u001a3\u00191i\"d7\u0018 +K+2X&,-pn\u00030P";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = CommandImpl11.m(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                CommandImpl11.h[n] = clazz = Class.forName(i[n]);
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
        Field field = CommandImpl11.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = CommandImpl11.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = CommandImpl11.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandImpl11.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandImpl11.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandImpl11.g(clazz3, string2, clazz2)) != null) {
                    CommandImpl11.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandImpl11.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandImpl11.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandImpl11.n(783409382153956L, 0L);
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
        Method method = CommandImpl11.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = CommandImpl11.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = CommandImpl11.m(l, l2);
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
                clazz3 = CommandImpl11.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandImpl11.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandImpl11.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandImpl11.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandImpl11.n(783409382153956L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandImpl11.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandImpl11.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandImpl11.n(783409382153956L, 0L);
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
            if (c == 'A' || c == 'f' || c == '\u00e8' || c == '\u00da') {
                field = CommandImpl11.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'A' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'f' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e8' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = CommandImpl11.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = CommandImpl11.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl11" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(CommandImpl11.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CommandImpl11.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}

