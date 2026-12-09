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
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.CommandData;
import org.rusherhack.core.command.ICommandManager;
import org.rusherhack.core.command.dispatch.ICommandDispatcher;
import org.rusherhack.core.command.dispatch.StringCommandDispatcher;
import org.rusherhack.core.command.processing.CommandProcessor;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.local.LocalAccess;

public class CommandManager
implements ICommandManager {
    public ICommandDispatcher<?> dispatcher;
    public final ILogger logger;
    private final Map<AbstractCommand, CommandData> field338;
    public final CommandProcessor commandProcessor;
    private static final long b = RusherhackImpl47.a(-5986809080580200105L, -1343626924883686348L, MethodHandles.lookup().lookupClass()).a(77798558663122L);
    private static final String c;
    private static final Object[] g;
    private static final String[] h;

    public CommandManager(CommandProcessor commandProcessor, ICommandDispatcher<?> object, ILogger iLogger) {
        long l = b ^ 0x43D51AE3C1D2L;
        CommandManager commandManager = object2;
        Object object2 = object;
        object = commandManager;
        object();
        Object object3 = object;
        ((CommandManager)object).field338 = new HashMap<AbstractCommand, CommandData>();
        ((CommandManager)object).logger = iLogger;
        if (object2 == null) {
            object2 = new StringCommandDispatcher((CommandManager)object);
        }
        ((CommandManager)object).commandProcessor = commandProcessor;
        ((CommandManager)object).dispatcher = object2;
    }

    public CommandManager(CommandProcessor commandProcessor, ILogger object) {
        CommandManager commandManager = object2;
        Object object2 = object;
        object = commandManager;
    }

    public CommandManager(ILogger object) {
        CommandManager commandManager = object2;
        Object object2 = object;
        object = commandManager;
    }

    @Override
    public String getPrefix() {
        return "";
    }

    @Override
    public CommandProcessor getCommandProcessor() {
        long l = b ^ 0x54D5EE4ABE08L;
        return this.commandProcessor;
    }

    @Override
    public List<AbstractCommand> getFeatures() {
        long l = b ^ 0x27A3263CB13EL;
        CommandManager commandManager = arrayList;
        ArrayList<AbstractCommand> arrayList = new ArrayList<AbstractCommand>(commandManager.field338.keySet());
        arrayList.sort(Comparator.comparing(INamed::getName));
        return arrayList;
    }

    public ILogger getLogger() {
        long l = b ^ 0x764C6B2498A8L;
        return this.logger;
    }

    /*
     * Exception decompiling
     */
    public CommandData createCommandData(AbstractCommand var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [38[WHILELOOP]], but top level block is 15[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    @Override
    public ICommandDispatcher<?> getDispatcher() {
        long l = b ^ 0x6387777F7164L;
        return this.dispatcher;
    }

    @Override
    public void registerFeature(AbstractCommand abstractCommand) {
        CommandManager commandManager;
        long l = b ^ 0x62D52D0BBCC4L;
        CommandManager commandManager2 = commandManager = commandData;
        CommandData commandData = commandManager2.createCommandData(abstractCommand);
        commandManager2.field338.put(abstractCommand, commandData);
    }

    public CommandData getCommandData(AbstractCommand object) {
        long l = b ^ 0x40598F0F02C8L;
        CommandManager commandManager = object2;
        Object object2 = object;
        object = commandManager;
        return ((CommandManager)object).field338.get(object2);
    }

    @Override
    public Optional<AbstractCommand> getFeature(String string) {
        long l = b ^ 0x56A2C4BAA866L;
        CommandManager commandManager = this;
        Iterator<AbstractCommand> iterator = commandManager.field338.keySet().iterator();
        String[] stringArray = AbstractCommand.field174();
        block6: while (true) {
            boolean bl = iterator.hasNext();
            block7: while (bl) {
                AbstractCommand abstractCommand = iterator.next();
                String[] stringArray2 = abstractCommand.getAliases();
                int n = stringArray2.length;
                int n2 = 2 & 5;
                block8: while (true) {
                    int n3;
                    int n4 = n3 = n2;
                    while (true) {
                        block11: {
                            try {
                                if (n4 >= n) continue block6;
                                n2 = stringArray2[n3].equalsIgnoreCase(string) ? 1 : 0;
                                if (stringArray != null) continue block8;
                            }
                            catch (class_151 class_1512) {
                                throw CommandManager.a(class_1512);
                            }
                            if (stringArray != null) continue block7;
                            try {
                                try {
                                    if (stringArray != null) continue;
                                    if (n2 != 0) {
                                    }
                                    break block11;
                                }
                                catch (class_151 class_1513) {
                                    throw CommandManager.a(class_1513);
                                }
                                return Optional.of(abstractCommand);
                            }
                            catch (class_151 class_1514) {
                                throw CommandManager.a(class_1514);
                            }
                        }
                        n4 = ++n3;
                    }
                    break;
                }
            }
            break;
        }
        return Optional.empty();
    }

    public CommandData getCommandData(String string) {
        long l = b ^ 0x2D1EDE3E9D38L;
        CommandManager commandManager = this;
        Iterator<CommandData> iterator = commandManager.field338.values().iterator();
        String[] stringArray = AbstractCommand.field174();
        block6: while (true) {
            boolean bl = iterator.hasNext();
            block7: while (bl) {
                CommandData commandData = iterator.next();
                String[] stringArray2 = commandData.getCommand().getAliases();
                int n = stringArray2.length;
                int n2 = 2 & 5;
                block8: while (true) {
                    int n3;
                    int n4 = n3 = n2;
                    while (true) {
                        block10: {
                            try {
                                if (n4 >= n) continue block6;
                                n2 = stringArray2[n3].equalsIgnoreCase(string) ? 1 : 0;
                                if (stringArray != null) continue block8;
                            }
                            catch (class_151 class_1512) {
                                throw CommandManager.a(class_1512);
                            }
                            if (stringArray != null) continue block7;
                            try {
                                try {
                                    if (stringArray != null) continue;
                                    if (n2 == 0) break block10;
                                }
                                catch (class_151 class_1513) {
                                    throw CommandManager.a(class_1513);
                                }
                                return commandData;
                            }
                            catch (class_151 class_1514) {
                                throw CommandManager.a(class_1514);
                            }
                        }
                        n4 = ++n3;
                    }
                    break;
                }
            }
            break;
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        g = new Object[91];
        h = new String[91];
        CommandManager.a();
        long l = b ^ 0x7EEA6A1B08F2L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u001f{v&!\u00c09\u00dd\u00a7\u00e51\u00a3f\u008e\u00d7\u0081\u00d8\u00a09x\u00f7\u00d3Y|9\u0084\u0002\u0090H=p\u0017".getBytes("ISO-8859-1"));
                c = CommandManager.a(byArray3).intern();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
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

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (h[n3] != null) {
            return n3;
        }
        Object object = g[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 45;
            case 1 -> 56;
            case 2 -> 2;
            case 3 -> 54;
            case 4 -> 38;
            case 5 -> 5;
            case 6 -> 40;
            case 7 -> 46;
            case 8 -> 41;
            case 9 -> 43;
            case 10 -> 4;
            case 11 -> 11;
            case 12 -> 10;
            case 13 -> 61;
            case 14 -> 44;
            case 15 -> 1;
            case 16 -> 18;
            case 17 -> 34;
            case 18 -> 59;
            case 19 -> 32;
            case 20 -> 26;
            case 21 -> 57;
            case 22 -> 12;
            case 23 -> 22;
            case 24 -> 17;
            case 25 -> 6;
            case 26 -> 50;
            case 27 -> 0;
            case 28 -> 63;
            case 29 -> 27;
            case 30 -> 60;
            case 31 -> 23;
            case 32 -> 19;
            case 33 -> 48;
            case 34 -> 14;
            case 35 -> 47;
            case 36 -> 21;
            case 37 -> 13;
            case 38 -> 28;
            case 39 -> 7;
            case 40 -> 25;
            case 41 -> 49;
            case 42 -> 15;
            case 43 -> 53;
            case 44 -> 35;
            case 45 -> 51;
            case 46 -> 39;
            case 47 -> 30;
            case 48 -> 33;
            case 49 -> 58;
            case 50 -> 52;
            case 51 -> 20;
            case 52 -> 29;
            case 53 -> 9;
            case 54 -> 8;
            case 55 -> 31;
            case 56 -> 36;
            case 57 -> 42;
            case 58 -> 16;
            case 59 -> 62;
            case 60 -> 3;
            case 61 -> 24;
            case 62 -> 37;
            default -> 55;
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
        CommandManager.h[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = g;
        g[0] = "\u001c`\u001e+wG\u0000z\u001cwmS\u0010yWfj@\u0016<\u001ajh_\u0012|\u001d+F]\u001e\u007f\u0018ka\u007f\u0012|\u0018b`@";
        objectArray[1] = "\t)&\u0003\u0003*\u00153$_\u0019>\u00050oN\u001e-\u0003u\"B\u001c2\u00075%\u0003\u00156\u0015+ Y\u00127H\u0012\u0002B\u001c2\u00075%i\u0018,\u0016:5N\u0019:\u0014";
        objectArray[2] = "%\u0010/\n9[;\u00185EZO?";
        objectArray[3] = "%\u0003x1\u001ca;\u000bb~q{#\u000ek3F} \f";
        objectArray[4] = "+4V'No7.T{T{'-\u001fjSh!hRfQw%(U'}x72Ch_n\u0007)\\d]t ";
        objectArray[5] = ",>Rm$(Y\u001eYb5g$\u0006Je<.L";
        objectArray[6] = "1i#Z(O:f2\u0015UW)a;\\";
        objectArray[7] = Boolean.TYPE;
        CommandManager.h[7] = "java/lang/Boolean";
        objectArray[8] = "}Wt>n\rc_nq\t\frDc+/\n";
        objectArray[9] = "\f\u000b\u0004h\u000e\u000b\u0007\u0004\u0015'o\u0005\f\u000f\u0011}";
        objectArray[10] = ")4h[T\u0016\";y\u0014.\u00121:i[\u0018\u0016&";
        objectArray[11] = "&[E\u0012<4S{N\u001d-{.c]\u001a$2F";
        objectArray[12] = "H\u0007Li/vT\u001dN55bD\u001e\u0005$2qB[H(0nF\u001bOi\u001elJ\u0018J)9GF\u0001J";
        objectArray[13] = "]\u0007+;g<A\u001d)g}(Q\u001ebvz;W[/zx$S\u001b(;e;]\u0016)ff \\\u0012bVz$_\u0014\"qE;]\u0016)ff&@";
        objectArray[14] = "\u000bV:\u0004,\f\u0015^ KQ\u001c\u0015";
        objectArray[15] = "\u001d\"ot\u0016\u0017\u0003*u;{\r\u001a3xgY\u0016\u00181";
        objectArray[16] = ",B\"\u0000%q2J8Omq(@ \bdjhe!\u000fhp/L:";
        objectArray[17] = "\t2'2tj\u0017:=}\u0016v\u0010'";
        objectArray[18] = Void.TYPE;
        CommandManager.h[18] = "java/lang/Void";
        objectArray[19] = "KW?\u001c\u0006aU_%SgdU_&\u0013Ix";
        objectArray[20] = "*.F\u0003g^_\u000eM\fv\u0011\"\u0016^\u000b\u007fXJ";
        objectArray[21] = "jeS8AYv\u007fQd[Mf|\u001au\\^`9XyTKlyS8z`jpSsA";
        objectArray[22] = "U5_\u0007,u^:NHAu^'Z";
        objectArray[23] = "2\u0005p\u001d)!9\naRu(>\bc\u001fsc\u0015\u0001r\u0014h)";
        objectArray[24] = "_y\"A\nfTv3\u000eVoSt1CP$aa$E";
        objectArray[25] = "nH\u0010W5\u0006\u001bh\u001bX$IGa\u001cZ&\u0004A*7S7\u000fZ`A";
        objectArray[26] = ")\rARZj5\u0017C\u000e@~%\u0014\b\u001fGm#QE\u0013Er'\u0011BRXm)\u001cC\u000f[v(\u0018\b?Gr+\u001eH\u0018xm)\u001cC\u000f[v(\u0018u\u0015Ft";
        objectArray[27] = "k\u0017\u0016vX)w\r\u0014*B=g\u000e_;E.aK\u001d7M;m\u000b\u0016vc\u0010k\u0002";
        objectArray[28] = "\u0004 \u001e\"1\\q\u0000\u0015- \u0013\u0010\u000e\u001e&$Id";
        objectArray[29] = "/y#\u0006\u0002p3c!Z\u0018d#`jK\u001fw%%'G\u001dh!e \u0006\u0011k.d0I\u0004l/e7\u00063j-f%F\u0014@8n']\u0004j2/\u0005Z\u0017p-n*\\";
        objectArray[30] = "\u0003EH\u001aUxveC\u0015D7\u000b}P\u0012M~c";
        objectArray[31] = ")+3(\u0016 \"$\"gY\"-%1(L%,$k\bV\",>$=Q#-";
        objectArray[32] = "\u0001,\u0017H|9\u001d6\u0015\u0014f-\r5^\u0005b%\u000b0\u0004Ho<\u0007p\u0005\u000f ;\u00070\u0014\tyb\r1\u001e\u0012k4\u001ap3\t`8\u000b&\u0004'm8\u00071\u001e";
        objectArray[33] = "\bW.p&<\u0016_4?I;\u0010W!b";
        objectArray[34] = "(5VF2\u0003]\u0015]I#L<\u001bVB'\u0016H";
        objectArray[35] = "\u00179t\u000e:C\u000b#vR W\u001b =C'D\u001depO%[\u0019%w\u000e)X\u0016$gA<_\u0017%`\u000e\u000bY\u0015&rN,s\u0000.pU<Y\n";
        objectArray[36] = "1MC#G\u001fDmH,VP9u[+_\u0019Q";
        objectArray[37] = "Z\fmir\u0018/,ffcWB,f{wB";
        objectArray[38] = "/U~\u000e [Zuu\u00011\u0014\u0006|r\u00033Y\u00007@\u0016&_O";
        objectArray[39] = "7ls!\u0014%{7%>l3s7y,lt48i(\u00018onvP\u0014rf0u`\u0017,28\u0018";
        objectArray[40] = ">0QP^P1jQ`\u0004\t08D\u001a`\u0003!m\u0019\u001f\rS2kH";
        objectArray[41] = "@S\u0016;\u0000kMZ\u0015`;wU+\u0017'ZyH\u000b\u00068VXT\u0005\t\\U'T\u0005W!X.W^la\u0003dL^WmT.\u001fb";
        objectArray[42] = "\u001c\u001d\u0018z*\r\u0019\u000b\u0001?P\u0001\b>\u0019d7\u001c\u001a\u000b\u001ee68\t\u001a\u0004o6\u001cs\u0019Nx7[\u000e\u0014G{l`NO\r`l[B\u0018G3P";
        objectArray[43] = "udU@U\u0018z>Up\u0004KhM@\u0019\u0017[nnVp\u0000Id<K\u001e\u0016^lr-";
        objectArray[44] = "tGn6TXyNmmoJw\nX<\u0004As\fy=*Hf\u0016s=\u0014%z\bl,\u0001\u0015%\u000ewoo";
        objectArray[45] = "h2y8]F~%qv;I\u007f0snGOy]4dWX3-k\u007f\u0001D\u0003";
        objectArray[46] = "\rW*iC-\u0013\u000fu|2&\u0004Mfj2'\u0003\u0005hjT9[Z}\u001b";
        objectArray[47] = "*\u0019#\u00147V<\u000e+ZQQ-\u001a\u001aO58{\u0018h\u0013=F=\u0007.QQ\u0005y\u00041\u0017j\t.Nb+";
        objectArray[48] = "Rkca\u001c\r\bu,$`\u0006\u0003|2D\u001d\u0002)};z\t\u000e\u000e\u001ab \u000b\u0019\u001aw.{]\u0006b*/\"\u001e\u0014\u0007p1m[h";
        objectArray[49] = "<_\u000bak\u0015iH\u0000c[\u001dkS3;:\u001b}B\u0001_#HkL\u0017o \u0016?Dz";
        objectArray[50] = "e\u001bR\u000eM){C\r\u001b<(gy\\\u0005CqmI\u0005\u001dZ%\t\u0015\u0000LN>o\u000bX\u0013[O";
        objectArray[51] = "h:,'\u0012\u0015m,5bh\u0003j,\u00024\u0003\u0015|+*5\f\u0015\u0007ms-\nD<a$gYxkm -\u0005\u0019\u007f6%1h";
        objectArray[52] = "U]4\u001fJ#HP*\u0000-p4\u0002j\n\\$YN1\\C\\\b\u0001>\u0010U1DZh\u000f-";
        objectArray[53] = "\u0013\u000b\u0016?>$IQC<O;C\u000b\u0000;4E\u0010\u0001Fn#;V\u001e\u0000,O";
        objectArray[54] = "Qm)s\bE\u0004z\"q8M\u0006a\u00030Ri\fx=$^N\u0010\u001d3\"H\u001d\rs%5@Sk";
        objectArray[55] = "8\u0013W5\b\u0005=\u0005Npr\u0007:\u0005y+\u0014\u000f+\u0010L,\u0015\u000eW\u0017\u00017\u0015S*\u001a\b4Nh3\u0018P'\u0019\u0016l\u001d\u000epr";
        objectArray[56] = "rZQ*qqh\tW>\u0015#\u0017\f\u0004(dwz@_~{\u000f+\u000fP2mbgT\u0006-\u0015";
        objectArray[57] = "0\u0004\fr\u0018d1PB6{i-{\\w\u0007\u00001\u0004\u0007<\u001ba<OV1{k9O\u0002j\u0015}.GL\f";
        objectArray[58] = "\u0013Oi\u0006T\u001eIQ&C(\u0000NB\f\u0011R\u0016EBTHYF]B1\u0012G\t\u0018>8EC\tN_,\u001eF\u0015#";
        objectArray[59] = "\u0013\\n\u0002YYI\u0006;\u0001([GI^\u0006T8\u001bGzP\u0015C\u0011[}\u0002(";
        objectArray[60] = "~{\u0017\u000eT\u0010q!\u0017>\u0001Izy\u0006X\u0006ve{\u0004S\u0011Uxfo\u000f\f@fa\u001e\u0001\u000fI\"";
        objectArray[61] = "7_Dn@]m\u0005\u0011m1ScG/9HC0_\u001f`PZd;\u0011~N\u0002j\u000bHfWV\u000e";
        objectArray[62] = "p9Ow#\u001b%.Du\u0013\u01c1J1\u0004$p\u0011z2Zpx|";
        objectArray[63] = "c\u000eEBCC9\u0010\n\u0007?O?\u0013=QCF4\u0013xSUA+\u0005\u0015VCXn\u007f\u0013SO\u00195\u0011\u0005DGWS\u0013EWMK2\u0007\u001eRQ&";
        objectArray[64] = "vWc\u00144/i\u0012w\bU>{\u0011O\u0000-<P\u0004v\u001cUm)\u0006b\t8!rP}q";
        objectArray[65] = "A<IMK1\rg\u001fR31\u0004~KXH\u001d\u0012eEF^\u0017\u0014xO<\u000fc\u0016rZQC8@m\"\u0001\u000b.\u001f?\u0019\r\\dL\u0003";
        objectArray[66] = "D=\\@%*\u001b&\n\\\u0015<\u0014.L0+#\u0006`T\u0000r;\u001f40";
        objectArray[67] = "8Hx/\u0000o7\u0012x\u001fR0\"WicU14U\u0000&\u000fa7\u0016;mA34";
        objectArray[68] = "\u001dDB\b\u001bB\u0018R[MaN\tgN\u001b\fT\tOO\u0014\f/O\u0016W\u0012]\u0014CA\u001dAa";
        objectArray[69] = "2dN\u0001bzhz\u0001D\u001epoi(\u0002tTep\u0016\u0016xsy\u0015\u0018\u0010n d{\u000e\u0007fn\u0002";
        objectArray[70] = "mK}Xy[+T;\u001a\u0015D+H<\tiB-%{\u0003yUgU$\u0018/IW";
        objectArray[71] = "-@VPj9 IU\u000bQ+.\rwJ))9\u001aH^*?C\u001f\u001dM6\u007f>\u0012\u0014NmD";
        objectArray[72] = "nN\\^T\"1U\nBd2:VvC\u0014.S\u0010\b\\\u0006nh\u001c_\u0016UR";
        objectArray[73] = "j_{\u000e=L`C|\\\u0000V'M~\\|P! 9VlGkPfM:[[";
        objectArray[74] = "_b>IF\u0006\u0003|t\u001b%\nD`)\\%[\u0001q?^H\u0017Z' &B\\\u0004*.GO\u0017U'NJ\u0018\fLw/^C\tP\u001a";
        objectArray[75] = "M\u0011\fmIT\u0017KYn8M\t\tg:AJJ\u0011WcYS\u001euY}G\u000b\u0010E\u0000e^_tK\u001e{\u0006QD\u0012\u0006bR5";
        objectArray[76] = "\u001b}m\r'9Njf\u000f\u00171LqZZr3!1#Xf&L}x\u000ey^";
        objectArray[77] = "Xx\u007fdW$Now*1#_{\u000feH5\rs?<P,Y\u00172cC(\u000f,>4\t{3";
        objectArray[78] = "r-\u001ct8(o1\u0019dY/x.\u0018bY)+'\u0006bi*us\u000e\u000f";
        objectArray[79] = "\f2:.5\t\u0003h:\u001eqZ\u000249bfM#8+bvM\u0000Uxnz\t]2-yq\u000bm9\u007fuyZ\f-$pe7";
        objectArray[80] = "5Qps2vl\tys_l/\nP~:r;\u0006w\u0019'-?\u0003v)$sk\u000b\u001b";
        objectArray[81] = "W\u001801y:R\u000e)t\u00038U\u000e\u000f y>]\u001f+$y\u000bI\n:2\u0003/F\u001c;;xmX\u000e:I";
        objectArray[82] = "#>\u0018PfR,d\u0018`3\u0016/0\u001c\r\u0013\u000b'<\t\u00064 +%\t`b\u001c3gP\u00077\u000b8e`P)Q<%\u0005\n7\u001eyY";
        objectArray[83] = "\u001c?'pbQ\u0013e'@5oB3!85\t\u0016e0:\\P\u0016&'):\u0004@7%@";
        objectArray[84] = "uJ\u0007\u0016\tVz\u0010\u0007&\u034dh-I\u0014OF\tw\u0013AL";
        objectArray[85] = "RP\fT-\u0003WF\u0015\u0011W\u0001PF$A1\u0003G[\u0000t>\u0014T_\u0006P:\u0014aK\u0013A,nD@\u000bO&QXZ\u0016\u0015W";
        objectArray[86] = "P\u0014*<YdC\u00065,;o^\u001c=;Ae_\u0016E8\nmZ\u0007|hR{@y,?Tj[\u0019?-Kz9";
        objectArray[87] = "Zw\u0014xPf\u0000i[=,l\u0007zbaIf\u0003`E\u0006\u0016s\u001b8\u0019aCd\u0010:)";
        objectArray[88] = "Fn\u00194IpI4\u0019\u0004\u0018#[B\u0006a\u0012'Ae9~\u0010%Jr\u001ac\rN\u0016o\u000f}\n?\u0018l\u00069w";
        objectArray[89] = "?_C\f@;)HKB&.3JO3O8;^QS\\*$N3_\u001b>&]RK@;:0";
        Object[] objectArray2 = objectArray;
        objectArray[90] = "q\u0010%)T\u001f|\u0019&ro\fx[\u0019'\n\u000f\u001f\u001d`%\u001e\u001arQ;s\u0001bq\u0010%)T\u001f|\u0019&ro";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = CommandManager.a(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                CommandManager.g[n] = clazz = Class.forName(h[n]);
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
        Field field = CommandManager.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = CommandManager.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = CommandManager.a(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = h[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandManager.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandManager.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandManager.a(clazz3, string2, clazz2)) != null) {
                    CommandManager.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandManager.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandManager.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandManager.b(685230595919975L, 0L);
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
        Method method = CommandManager.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = CommandManager.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = CommandManager.a(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = h[n];
                int n3 = string2.indexOf(8);
                clazz3 = CommandManager.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandManager.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandManager.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandManager.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandManager.b(685230595919975L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandManager.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandManager.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandManager.b(685230595919975L, 0L);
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
            if (c == '\u00b5' || c == 'y' || c == '\u00db' || c == '\u00c1') {
                field = CommandManager.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00b5' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'y' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00db' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = CommandManager.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'C' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = CommandManager.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/command/CommandManager" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(CommandManager.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

