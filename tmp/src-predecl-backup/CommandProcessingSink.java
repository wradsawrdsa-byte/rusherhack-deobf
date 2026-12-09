/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.processing;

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
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.CommandData;
import org.rusherhack.core.command.CommandData$MethodData;
import org.rusherhack.core.command.CommandManager;
import org.rusherhack.core.command.exceptions.BadSyntaxException;
import org.rusherhack.core.command.exceptions.UnknownCommandException;
import org.rusherhack.core.command.processing.CommandProcessingSink$MethodProcessor;
import org.rusherhack.core.command.processing.CommandProcessingSink$ProcessedCommand;
import org.rusherhack.core.command.processing.CommandProcessor;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CommandProcessingSink
implements Consumer<String> {
    public StringBuilder inputBuffer;
    public final StringJoiner commandString;
    public LinkedHashMap<CommandData, HashSet<CommandProcessingSink$MethodProcessor>> candidates;
    public final CommandProcessor commandProcessor;
    public CommandData commandData;
    private CommandProcessingSink$MethodProcessor field79;
    public final CommandManager commandManager;
    public ArrayList<String> arguments;
    private static Setting[] field387;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    public static String $(String string) {
        long l = a ^ 0x1A5B63F9200BL;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (4 ^ 5);
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ (2 << 2 ^ 3 & 5);
        int unused0 = (2 ^ 5) << 3 ^ 2;
        int n4 = n2;
        int n5 = (2 ^ 5) << 4 ^ (2 ^ 3);
        try {
            while (true) {
                try {
                    if (n4 < 0) break;
                    int n6 = n2--;
                    cArray[n6] = (char)(string2.charAt(n6) ^ n5);
                    if (n2 < 0) break;
                }
                catch (class_151 class_1512) {
                    throw CommandProcessingSink.a(class_1512);
                }
                int n7 = n2--;
                cArray[n7] = (char)(string2.charAt(n7) ^ n3);
                n4 = n2;
            }
        }
        catch (class_151 class_1513) {
            throw CommandProcessingSink.a(class_1513);
        }
        return new String(cArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void accept(String string) {
        CommandData commandData;
        CommandProcessingSink commandProcessingSink;
        block26: {
            CommandData commandData2;
            block27: {
                Iterator<CommandData$MethodData> iterator;
                Setting[] settingArray;
                block28: {
                    Object object;
                    block29: {
                        CommandData commandData3;
                        block25: {
                            CommandProcessingSink commandProcessingSink2;
                            block23: {
                                block24: {
                                    block21: {
                                        block22: {
                                            long l = a ^ 0x6B30D2B0490DL;
                                            settingArray = CommandProcessingSink.field628();
                                            commandProcessingSink = commandData4;
                                            try {
                                                try {
                                                    CommandProcessingSink commandProcessingSink3 = commandProcessingSink;
                                                    commandProcessingSink2 = commandProcessingSink3;
                                                    commandProcessingSink3.commandString.add(string);
                                                    if (settingArray != null) break block21;
                                                    if (commandProcessingSink2.inputBuffer.isEmpty()) break block22;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw CommandProcessingSink.a(class_1512);
                                                }
                                                commandProcessingSink.inputBuffer.append("\u001d");
                                            }
                                            catch (class_151 class_1513) {
                                                throw CommandProcessingSink.a(class_1513);
                                            }
                                        }
                                        CommandProcessingSink commandProcessingSink4 = commandProcessingSink;
                                        commandProcessingSink2 = commandProcessingSink4;
                                        commandProcessingSink4.inputBuffer.append(string);
                                    }
                                    try {
                                        try {
                                            if (settingArray != null) break block23;
                                            if (commandProcessingSink2.commandData != null) break block24;
                                        }
                                        catch (class_151 class_1514) {
                                            throw CommandProcessingSink.a(class_1514);
                                        }
                                        CommandProcessingSink commandProcessingSink5 = commandProcessingSink;
                                        commandData3 = commandProcessingSink5.commandManager.getCommandData(commandProcessingSink5.inputBuffer.toString());
                                        break block25;
                                    }
                                    catch (class_151 class_1515) {
                                        throw CommandProcessingSink.a(class_1515);
                                    }
                                }
                                commandProcessingSink2 = commandProcessingSink;
                            }
                            commandData3 = commandProcessingSink2.commandData.findSubCommand(commandProcessingSink2.inputBuffer.toString());
                        }
                        CommandData commandData4 = commandData3;
                        commandData2 = commandProcessingSink.commandData;
                        try {
                            try {
                                try {
                                    try {
                                        commandData = commandData4;
                                        if (settingArray != null) break block26;
                                        if (commandData == null) break block27;
                                    }
                                    catch (class_151 class_1516) {
                                        throw CommandProcessingSink.a(class_1516);
                                    }
                                    commandProcessingSink.inputBuffer = new StringBuilder();
                                    object = commandProcessingSink.commandData;
                                    if (settingArray != null) break block28;
                                }
                                catch (class_151 class_1517) {
                                    throw CommandProcessingSink.a(class_1517);
                                }
                                if (object != null) break block29;
                            }
                            catch (class_151 class_1518) {
                                throw CommandProcessingSink.a(class_1518);
                            }
                            commandProcessingSink.arguments.clear();
                        }
                        catch (class_151 class_1519) {
                            throw CommandProcessingSink.a(class_1519);
                        }
                    }
                    commandProcessingSink.commandData = commandData4;
                    object = commandProcessingSink.candidates.put(commandData4, new LinkedHashSet());
                }
                Iterator<CommandData$MethodData> iterator2 = iterator = commandData4.getMethods().iterator();
                while (iterator2.hasNext()) {
                    CommandData$MethodData commandData$MethodData = iterator.next();
                    try {
                        commandProcessingSink.candidates.get(commandData4).add(new CommandProcessingSink$MethodProcessor(commandProcessingSink, commandData4, commandData$MethodData));
                        if (settingArray != null) return;
                        iterator2 = iterator;
                    }
                    catch (class_151 class_15110) {
                        throw CommandProcessingSink.a(class_15110);
                    }
                }
            }
            commandData = commandData2;
        }
        try {
            if (commandData == null) return;
            commandProcessingSink.arguments.add(string);
            return;
        }
        catch (class_151 class_15111) {
            throw CommandProcessingSink.a(class_15111);
        }
    }

    public CommandData getCommandData() {
        long l = a ^ 0x21BAE9576B20L;
        return this.commandData;
    }

    public String getCommandString() {
        long l = a ^ 0x33777E417101L;
        return this.commandString.toString();
    }

    public CommandProcessingSink$MethodProcessor getCurrentEntry() {
        long l = a ^ 0x35FAEF0C6F52L;
        return this.field79;
    }

    public List<String> getArguments() {
        long l = a ^ 0x67460B482E25L;
        return this.arguments;
    }

// [decompilation] body replaced: obfuscated control flow
    public CommandProcessingSink$ProcessedCommand finish(boolean var1_1) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public CommandProcessingSink(CommandManager commandManager, CommandProcessor object) {
        long l = a ^ 0x62E414AE1BC9L;
        CommandProcessingSink commandProcessingSink = object2;
        Object object2 = object;
        object = commandProcessingSink;
        Object object3 = object;
        Object object4 = object;
        object();
        ((CommandProcessingSink)object).commandData = null;
        Object object5 = object;
        ((CommandProcessingSink)object4).commandString = new StringJoiner("a");
        Object object6 = object;
        ((CommandProcessingSink)object5).inputBuffer = new StringBuilder();
        Object object7 = object;
        ((CommandProcessingSink)object4).arguments = new ArrayList();
        Object object8 = object;
        ((CommandProcessingSink)object4).candidates = new LinkedHashMap();
        ((CommandProcessingSink)object3).commandManager = commandManager;
        ((CommandProcessingSink)object3).commandProcessor = object2;
        Setting[] settingArray = CommandProcessingSink.field628();
        try {
            if (Setting.string140()) {
                CommandProcessingSink.b("\u00eb", (Object)new Setting[2], (long)-756435549420417219L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw CommandProcessingSink.a(class_1512);
        }
    }

    public static void method42(Setting[] settingArray) {
        field387 = settingArray;
    }

    public static Setting[] field628() {
        return field387;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(2880916095916496199L, 6450050615226587673L, MethodHandles.lookup().lookupClass()).a(108566695727510L);
        long l = a ^ 0x477DC4F098BBL;
        e = new Object[80];
        f = new String[80];
        CommandProcessingSink.a();
        d = new HashMap(13);
        CommandProcessingSink.b("\u00eb", null, (long)8571120272827944015L, (long)l);
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[3];
        int n = 0;
        String string = "&\u00d2\u00e8b\u00f3\u0093\u00da\f\u00f3\u00049*\u0018\u0019\u00c1\u0092(\u0081\u00c6\u0094I\u001a\u008c\"\u001c\u001a!\u00d9\u00063P\u00b17\u00f6v\u00d5\u00f6?\u0015\u009dg\u00e9\u00c7&Y^W\u0095\u0080\u00a1\u00e2k\u00cbM\u00df\u00e0/ 0\u000b\u00f7\"\u00d8L*\u00168a6%\u0081\n1\u00c2Zz\u00f0\u00d4\u0083\u00cf\t\"\u00f9I\u00d0)\u0014\u00ad\u009b\u0012";
        int n2 = "&\u00d2\u00e8b\u00f3\u0093\u00da\f\u00f3\u00049*\u0018\u0019\u00c1\u0092(\u0081\u00c6\u0094I\u001a\u008c\"\u001c\u001a!\u00d9\u00063P\u00b17\u00f6v\u00d5\u00f6?\u0015\u009dg\u00e9\u00c7&Y^W\u0095\u0080\u00a1\u00e2k\u00cbM\u00df\u00e0/ 0\u000b\u00f7\"\u00d8L*\u00168a6%\u0081\n1\u00c2Zz\u00f0\u00d4\u0083\u00cf\t\"\u00f9I\u00d0)\u0014\u00ad\u009b\u0012".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = CommandProcessingSink.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                b = stringArray;
                c = new String[3];
                break;
            }
            n3 = string.charAt(n4);
        }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x59F;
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
                throw new RuntimeException("org/rusherhack/core/command/processing/CommandProcessingSink", exception);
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
            CommandProcessingSink.c[n2] = CommandProcessingSink.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CommandProcessingSink.a(n, l);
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
            throw new RuntimeException("org/rusherhack/core/command/processing/CommandProcessingSink" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 46;
            case 1 -> 17;
            case 2 -> 61;
            case 3 -> 52;
            case 4 -> 58;
            case 5 -> 53;
            case 6 -> 4;
            case 7 -> 19;
            case 8 -> 34;
            case 9 -> 5;
            case 10 -> 26;
            case 11 -> 54;
            case 12 -> 2;
            case 13 -> 49;
            case 14 -> 63;
            case 15 -> 48;
            case 16 -> 37;
            case 17 -> 28;
            case 18 -> 41;
            case 19 -> 14;
            case 20 -> 31;
            case 21 -> 16;
            case 22 -> 24;
            case 23 -> 10;
            case 24 -> 60;
            case 25 -> 51;
            case 26 -> 32;
            case 27 -> 27;
            case 28 -> 33;
            case 29 -> 45;
            case 30 -> 15;
            case 31 -> 39;
            case 32 -> 7;
            case 33 -> 30;
            case 34 -> 40;
            case 35 -> 11;
            case 36 -> 1;
            case 37 -> 29;
            case 38 -> 35;
            case 39 -> 38;
            case 40 -> 57;
            case 41 -> 20;
            case 42 -> 18;
            case 43 -> 23;
            case 44 -> 0;
            case 45 -> 55;
            case 46 -> 22;
            case 47 -> 3;
            case 48 -> 8;
            case 49 -> 47;
            case 50 -> 9;
            case 51 -> 25;
            case 52 -> 13;
            case 53 -> 36;
            case 54 -> 43;
            case 55 -> 42;
            case 56 -> 56;
            case 57 -> 50;
            case 58 -> 44;
            case 59 -> 62;
            case 60 -> 12;
            case 61 -> 6;
            case 62 -> 21;
            default -> 59;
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
        CommandProcessingSink.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "92i\u001bH\n%(kGR\u001e5+ VU\r3nmZW\u00127.j\u001bJ\r9#kFI\u00168' vU\u0012;!`Qj\r9#kFI\u00168']\\T\u0014";
        objectArray[1] = "\u0013\u00018\n\u007fn\u000f\u001b:Vez\u001f\u0018qGbi\u0019]<K`v\u001d\u001d;\nNt\u0011\u001e>Ji_\u001d\u0007>";
        objectArray[2] = "y)c\u0001aFe3a]{Ru0*L|Asug@~^w5`\u0001cAy8a\\`Zx<*l|^{:jKCAy8a\\`Zx<WF}X2\u0016a[{\\r\u000bv@pVe(k]";
        objectArray[3] = "\u001d\u007fhse9\u0001ej/\u007f-\u0011f!>x>\u0017#l2z!\u0013cksg>\u001dnj.d%\u001cj!\u001ex!\u001fla9G>\u001dnj.d%\u001cj\\4y'V]}2t)\u0001~j9T#\u001f`n3s";
        objectArray[4] = "?\u0005i0\u00037#\u001fkl\u0019#3\u001c }\u001d+5\u0019z0\u001029Y{j\u0018.#Ya|\u001b'3\u0003}0!.1\u000ekl8, \u0002z";
        objectArray[5] = "\u0011Qc\u0003\u00046\u001a^rLy.\tY{\u0005";
        objectArray[6] = "V\u0015`*\u0019\u0001H\u001dzev\u0006N\u0015o\u0007^\u0007H";
        objectArray[7] = Integer.TYPE;
        CommandProcessingSink.f[7] = "java/lang/Integer";
        objectArray[8] = "\u001fcx!lM\u0001kbn\u000eQ\u0006v";
        objectArray[9] = "/i:NCU1a \u0001%A6`\u001fJ\u0019";
        objectArray[10] = "^NUy\u0005\u007f@FO6b~Q]BlDx";
        objectArray[11] = "\u0003\u000b\u0002N@\u0016\u001f\u0011\u0000\u0012Z\u0002\u000f\u0012K\u0003^\n\t\u0017\u0011NS\u0013\u0005W\u0010\u0014[\u000f\u001fW\n\u0002X\u0006\u000f\r\u0016Nb\u000f\r\u0000\u0000\u0012\u007f\u0006\u001f\n\u0004\u0007W";
        objectArray[12] = "PR1Z\u0002\f[] \u0015c\u0002PV$O";
        objectArray[13] = "\u000b'Z5c\\\u0015/@z\u0001@\u000f-I0\u0005H\u0012.a5=";
        objectArray[14] = Boolean.TYPE;
        CommandProcessingSink.f[14] = "java/lang/Boolean";
        objectArray[15] = "\bk\u0015]\u0010\u0002\u0016c\u000f\u0012m\u0012\u0016";
        objectArray[16] = "\u000e>F\t\u001f%\u0012$DU\u00051\u0002'\u000fD\u0002\"\u0004bBH\u0000=\u0000\"E\t.?\f!@I\t\u0014\u00008@\u0003 5\u0015$NC)1\u0015-";
        objectArray[17] = "/@;*cv$O*e\u001en7H#,\u000fo,M).?";
        objectArray[18] = "\"P$\u00106N)_5_]Z+T\"\u0005qM&";
        objectArray[19] = "X6r\u001fR;S9cP??S%W\u001b\r\"W9g\u001b";
        objectArray[20] = ")\\o\u000e9z5FmR#n%E&C$}#\u0000kO&b'@l\u000e.w%KxT\"`(]&c$b+OfD\u000ew%KxT\"`(";
        objectArray[21] = ")pi0\u007fS\u0000Iu*}\u000f\u001a]e)6\u001e\u001dNclk\u0018\u0006Ho,\u007fS!Yr6q\u0013\u0015\u0007";
        objectArray[22] = "]K\u0004C\u0000|(k\u000fL\u00113Us\u001cK\u0018z=";
        objectArray[23] = Void.TYPE;
        CommandProcessingSink.f[23] = "java/lang/Void";
        objectArray[24] = "s\u001c`\u0005b_\u0006<k\ns\u0010g2`\u0001wJ\u0013";
        objectArray[25] = "\u0006c]ptEsCV\u007fe\n\u0012M]taPf";
        objectArray[26] = Character.TYPE;
        CommandProcessingSink.f[26] = "java/lang/Character";
        objectArray[27] = "!v\rg#z?~\u0017(^{9~\u0015aG`\"y\u001et";
        objectArray[28] = "%*\u000fe\u0018\u0002\f\u0013\u0013\u007f\u001a^\u0016\u0007\u0003|QO\u0011\u0014\u00059\fI\n\u0012\ty\u0018\u0002-\u0003\u0014c\u0016B\u0019]";
        objectArray[29] = "\b**\u0018NO\u00140(DT[\u00043cUSH\u0002v>SHN\u000e6*\u0018o_\u0013,$X[";
        objectArray[30] = "\u000f\u0013?B\n.\u0013\t=\u001e\u0010:\u0003\nv\u000f\u0017)\u0005O;\u0003\u00156\u0001\u000f<B;4\r\f9\u0002\u001c\u0016\u0001\u000f9\u000b\u001d)";
        objectArray[31] = "\u0006v2*rsUseR\u0471\u0003\u000f1n\"sh\fy5(NlP/7h~x\u0012)~R";
        objectArray[32] = "0rB\u0003Acva\u0006\\\"s`wz\u000bD$m~\u000b\n\u001fd3\u001bKD\u001dgkqK[\u001dg\f";
        objectArray[33] = "\u0012T$WC7TG`\b %JPu\u0015 !\u0013['U\u00105Q]no";
        objectArray[34] = "Ho\u000fA.5\u001ae\u0014D\u0011t\u000bp\u0006\u0010jw\u001c{mGqfIj\u0016\u001a{j\u0010\u0017";
        objectArray[35] = "cn\u0003yPV$t\u001byj\u00078y\u0013P\u0016ler\u0006#\u0001\u0001\"`\u001b$j\r;aRpV\r;uR\u0019";
        objectArray[36] = "71>R\u0006\u001b.k4\\c\u001d2\u0001\"\u0016\u0002\u0007:Ze\u0012\t\u0001o`\"\b\u0011\u0001U";
        objectArray[37] = "_O+Qm:\\J'N\fkdNhEl}^\tr]lG_\u000b|O6}\u0018\u0011dO\f";
        objectArray[38] = ";\u0011ay+\u0002;\u0019b \u0016\u001ag\u00072\u001d+\u0003iO4pl\u0011tH_";
        objectArray[39] = "\u001e~NN[wQaFV>b!:\bA^t\u001b}\u0012Y^N\u001a\u007f\u001cK\u0004t]e\u0004K>";
        objectArray[40] = "MHR\u0010(j\u0016Y[\u001b\u0011>\u0011Y0Pwo\u001d@AQ,/C%\u0000\u0006/0\u0019T\u0001]on|";
        objectArray[41] = "cz\u0011@25cr\u0012\u0019\u000f7\"sUMs1$\u001e\u0010Hq+ nOI49^";
        objectArray[42] = "\u000bgY\f4=\nk\u000f3* \u0013jnN.\n\u0012cPZ\"-u=KY${OzQA$A\u000bgY\f4=\nk\u000f3";
        objectArray[43] = "\u0007<-I;A\u001dk/\\\\E\u0017mi]1J\u0011y\u0014\u00058\u0012\t?w\u00050\u0011P\u0002";
        objectArray[44] = "\u0000\u0005zeW<R\u000fa`hjT\u0001@0\u0012~T\u0011Q#\u0007x\\\u0010~%\u0013\u0005\b\u0010z)Q>S\u0001s\"h";
        objectArray[45] = "~?zFL\u001e&\"t\u0005q\u057d\u001dw`\u000b\f\u001bww\u007f\u000b\f|";
        objectArray[46] = "A\u0004\"kV)FKac8)\u0013YY7^~\u001eP(6\u0005>@5hx\u0007=\u0018_hg\u0007=\u007f";
        objectArray[47] = "\u0012P-,\u00004AIz%`>\u0014^\u00018\u001b*\u0010M)U[/\u0013B~o\u001c5\u000bBD";
        objectArray[48] = "tT4DO~'Qc<\u001aet\u0006r@s5a\u0001j\u0006Ir{\u0019j<\u001c3yP0\f\bq\u007f\u0019\n";
        objectArray[49] = "m\"|u,a>'+\r{vcx+k|]oa+\rnpj\"2qo|<";
        objectArray[50] = "\u0005Dm\u0015WrVA:m\u017f\u0002W\u00031QT;\u0005\t*T";
        objectArray[51] = "\u0003\u000e\u0011\u0012w2P\u000bFj*$\u0010LS 6,\u0006\\Uj!?\u0013]B\u0004;)\nX";
        objectArray[52] = "/\u000b@Mq?.\u0007\u0016rn.-/A\u000ea$=\u0011,Oe}5WOOm~lj";
        objectArray[53] = "4\u0001c\u0011M:s\u001b{\u0011wdb\u0019f\r\u0017\u00002\u001dfK\u001cmu\u000f{Lw";
        objectArray[54] = "(^TZ\",{[\u0003\"\u0565\\!\u0019\bR#7\"QSX\u001e";
        objectArray[55] = "+<\u00017\u007f\u0015y6\u001a2@Th#\bf;W\u0012*\u000501J\u007f?Srq,}y\u00050z\u001ci;\u0003y@";
        objectArray[56] = "S\u000fM\u00023KS\u0007N[\u000eT\t\"\t\u001cgYn\u000b\u0014\nj\u0019\u0016\f\u0019\u0016e(\u000e\f\u001f\u0002?P\t\u0001\u0003\r\u000e";
        objectArray[57] = "3\u0011\u0013By\u0007u\u0002W\u001d\u001a\u0005r\u0012o\u001ba\u0002\u000fEI\u0015 \u0015b\u0002[\b'~2\u001aD@q\u0013u\bYG\u001aCkFOGyCcE\u0016z";
        objectArray[58] = "\u0018'yi\u0017\u0005\u001fh:ay\rZ{xl\u0005\u000b\\\u0016=i\u0007\u0011XfbhB\u0003&";
        objectArray[59] = ";B~`\u0018=dC;rf+i^|\u001dV+:OelWpz\u0011\u0000";
        objectArray[60] = "\u0018\bofj{C\u0019fmS8T\u0019\r&5~H\u0000|'n>\u0016e=pm!L\u0014<+-\u007f)Uk(2%XT0hl@";
        objectArray[61] = " F\u0007h\u0015$sCP\u0010B3.\u001cPvE\u0011\"\u001fP\u007fD.K\u001dVoPe*\u0017D~X";
        objectArray[62] = "-0N{o^~5\u0019\u0003:T)r\u0015n5R=\u000fLjk\u0016%v\ny/I";
        objectArray[63] = "O\u001a\nc\r+\t\tN<n)\u0012\u0001_[S0\u001cIY6\u0014\"\u0001N2";
        objectArray[64] = "\u000e$\u001a\u0002IVQ%_\u00107FX3\"\u0012GZ1y\u001b@JA[y\u0004@J&";
        objectArray[65] = "\u007f\u00179c\u0011a'\u001eva.nj\u0002|tRhlo9qPrh\u001ffp\u0015`\u0016";
        objectArray[66] = "nt_9>ZtbF<SU\u007fDA-/E\u00048[j.Sn8Dj.4";
        objectArray[67] = "|f\t\u0018`\u007f'w\u0000\u0013Y' z0\u0005%D$sT\u0016f*|z\u001b\u0014Y";
        objectArray[68] = "\u0011X2',7\u000bN+\"A%\u001c~51 ?\u0014%r5+9A\u001f5/39{";
        objectArray[69] = "Q+\u001f\u001e\u001cJ\u0003!\u0004\u001b#\u001c\u0005/8O_\u0013\u000f?1K_\u001ah9C\u001bR\u0014\u0005#\u0014\u0019Gs";
        objectArray[70] = "F\"\u000b\u001a7'\u001d3\u0002\u0011\u000eg\u0016=\u0004j3~\u0018u\u0002\u0007tl\u0005ri";
        objectArray[71] = "\u0006->\u00001VU(ixfA\bwi\u001ea}\u0011ha\u001eb&\u000fy`Fh\\\u0016#jH";
        objectArray[72] = "lqcf\u001et?t4\u001eK\u0004l<4gBa?%cn\"ou'$~G<lp-\u001e";
        objectArray[73] = "`\u0002z\u001bhf2\ba\u001eW\u02fdYGzHm44\u0000hUj";
        objectArray[74] = "s\u0016\u0018\u0012\u007fFi\u0000\u0001\u0017\u0012Aa\u0013\u000e\u0018~(\"\u0015\t\u001e(\u0012e\u000f\u0011\u001e\u0012Bd\u0010\u000f\u0013|Xr\t\n~";
        objectArray[75] = "VzJ\u0004F\u0003\u0011`R\u0004|R\nb\\\r\u001d_\u0016\u0004L\u001f\u0019^\u0004=B\u000e\u0015Zm5_[\u0001^\u00075@[\u00019";
        objectArray[76] = "1\u007f\u0001\u001e<5;m\u0010\u0016\r;8l5\u0000h1<v\u0012+d(<\u0010E\u0019g4o*\u0002\u0003\u007f4Un\u001f\u000b2$)o\u0013]\r";
        objectArray[77] = "C\u0017>\u00058m\u0011\u001d%\u0000\u0007\u0089z\u0002bGel\u001b\u00038S9";
        objectArray[78] = "7{\u000f0rI.!\u0005>\u0017Z9|oblV2yVl}Z6\u0010\rew\r0j\u0014?}\u0003U";
        Object[] objectArray2 = objectArray;
        objectArray[79] = "nHTD\u001ey=M\u0003<I`c\u001b\u000bPKuh\fj\rOkuNQV^b~";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = CommandProcessingSink.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                CommandProcessingSink.e[n] = clazz = Class.forName(f[n]);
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
        Field field = CommandProcessingSink.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = CommandProcessingSink.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = CommandProcessingSink.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandProcessingSink.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandProcessingSink.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandProcessingSink.a(clazz3, string2, clazz2)) != null) {
                    CommandProcessingSink.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandProcessingSink.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandProcessingSink.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandProcessingSink.b(877875936075763L, 0L);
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
        Method method = CommandProcessingSink.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = CommandProcessingSink.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = CommandProcessingSink.a(l, l2);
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
                clazz3 = CommandProcessingSink.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandProcessingSink.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandProcessingSink.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandProcessingSink.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandProcessingSink.b(877875936075763L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandProcessingSink.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandProcessingSink.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandProcessingSink.b(877875936075763L, 0L);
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
            if (c == '\u00c1' || c == 'r' || c == '\u00f6' || c == '\u00d0') {
                field = CommandProcessingSink.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c1' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'r' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f6' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = CommandProcessingSink.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00b5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00eb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = CommandProcessingSink.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/command/processing/CommandProcessingSink" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(CommandProcessingSink.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CommandProcessingSink.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
}

