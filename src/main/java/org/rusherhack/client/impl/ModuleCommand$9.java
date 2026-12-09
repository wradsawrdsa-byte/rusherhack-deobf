/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.File;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.impl.Rusherhack$84;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.BreadCrumbs;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class ModuleCommand$9
extends ModuleCommand {
    public final /* synthetic */ BreadCrumbs field571;
    private static final long d;
    private static final String[] m;
    private static final String[] n;
    private static final Map o;
    private static final Object[] p;
    private static final String[] q;

    /*
     * Exception decompiling
     */
    @CommandExecutor(subCommand={"save"})
    @CommandExecutor$Argument(value={"name"})
    private String decode8(Optional<String> var1_2) {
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

    public ModuleCommand$9(BreadCrumbs module_C25ED6, IModule iFeature) {
        super((IModule)iFeature2);
        ModuleCommand$9 c_EEFC0E = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = c_EEFC0E;
        ((ModuleCommand$9)iFeature).field571 = module_C25ED6;
    }

// [decompilation] body replaced: obfuscated control flow
    @CommandExecutor(subCommand={"load"})
    @CommandExecutor$Argument(value={"name"})
    private String field159(String var1_1) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    static {
        block11: {
            block10: {
                ModuleCommand$9.d = RusherhackImpl47.a(-7496816743023543306L, 2461945892263072964L, MethodHandles.lookup().lookupClass()).a(221438561677133L);
                ModuleCommand$9.p = new Object[62];
                ModuleCommand$9.q = new String[62];
                ModuleCommand$9.h();
                ModuleCommand$9.o = new HashMap<K, V>(13);
                var0 = ModuleCommand$9.d ^ 81947823210719L;
                var2_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[11];
                var7_4 = 0;
                var6_5 = "\u0085\u00e2\u00cb\b<I\u0096\u00cd\u0098I\u00b2\u00b8\u00fe\u0083\u001148\u009b$\u00a8Q\u00e81y\u00d1\u0002\u001czf\u008bl\u00c4A\u00ae\u00b8\u00fep\u00e9\u00d5Z\u00ef\u00e4\u00d68\u00f0\u00bd_\u00aaW\u0085\u00d4\u00e4\u0012\u00b7\u0007\u000b\u00cb\b\f\u00e8\u008bN\u000f\u00e7\u00bd\u00cb\u008d\u0016\u0099\u0084\u00d9\u00f9\u00ad\u0010\u00ce7\u009e\u0082\u00eb\u0012\u0097\u00d5o\u00a7\u00ec\u0088Y\u00afLU0\u00ba\u0093\u00cf\u0015\u0011\u00b1\u00aa\u0018\u00c0\u00d1A\u009fgZH\u0017\u0091\u00f0H\u00eevV_U\u001a\u00ea\\\u00ca{\u00d8\u00f0a\u00a2p\u00f9\u00b2\u00d4\u00ec>\u00f7.9'\u0014\u00a1\u0018!l\u0010\u0080\u0014\u009f\u0090\u00a7\u00a9YT2OE,t\u0090\"+0\u00da\u0014\u00b6.i\b0a\u00da\u00e9\u00fc'\u00f7\u00b6\u0010\u00fe\u00c8\u00813\u00d5\u00d3\u0097\u00c4\u00a5\u00ce\u00c9\u008aU\n4n\f2\u0011L:+~h\u0098\u0017\u00ce<\u00fc;S\u00b9\u00d58\u00e3\u0017-s\u00ea\u00d9tL\u00bcij\u00e1\u0080d\u00c8\u0088\u00a67O\u00e7\u00c2\u00fcN\u0081\u00d6\u0004'q\u00c1\u00dc\u00dd\u00ba\u00b66\fO \u008b\u008c_r\u00fdMg\u00d3?K\u0010\u00dc'\u008a3\u00b3\u00fdNi(W\u0001\u00cc\u00bcE\"8\u00edVvs\u0090\u0083\u0012\u00e5N\u0011\u00baP`\u00dc\u00c7Q\u00eb\u00e9\u008a\u00ebo\u0084\u00a7\u00db\u00b5b\u00d5\u00af@\u00b7\u00dbL{\u0010\u00ec]x\u00c9v\u00b0\rQ\u00cc\u00f1\u00a1t\u00de\u00f8.\u00c6";
                var8_6 = "\u0085\u00e2\u00cb\b<I\u0096\u00cd\u0098I\u00b2\u00b8\u00fe\u0083\u001148\u009b$\u00a8Q\u00e81y\u00d1\u0002\u001czf\u008bl\u00c4A\u00ae\u00b8\u00fep\u00e9\u00d5Z\u00ef\u00e4\u00d68\u00f0\u00bd_\u00aaW\u0085\u00d4\u00e4\u0012\u00b7\u0007\u000b\u00cb\b\f\u00e8\u008bN\u000f\u00e7\u00bd\u00cb\u008d\u0016\u0099\u0084\u00d9\u00f9\u00ad\u0010\u00ce7\u009e\u0082\u00eb\u0012\u0097\u00d5o\u00a7\u00ec\u0088Y\u00afLU0\u00ba\u0093\u00cf\u0015\u0011\u00b1\u00aa\u0018\u00c0\u00d1A\u009fgZH\u0017\u0091\u00f0H\u00eevV_U\u001a\u00ea\\\u00ca{\u00d8\u00f0a\u00a2p\u00f9\u00b2\u00d4\u00ec>\u00f7.9'\u0014\u00a1\u0018!l\u0010\u0080\u0014\u009f\u0090\u00a7\u00a9YT2OE,t\u0090\"+0\u00da\u0014\u00b6.i\b0a\u00da\u00e9\u00fc'\u00f7\u00b6\u0010\u00fe\u00c8\u00813\u00d5\u00d3\u0097\u00c4\u00a5\u00ce\u00c9\u008aU\n4n\f2\u0011L:+~h\u0098\u0017\u00ce<\u00fc;S\u00b9\u00d58\u00e3\u0017-s\u00ea\u00d9tL\u00bcij\u00e1\u0080d\u00c8\u0088\u00a67O\u00e7\u00c2\u00fcN\u0081\u00d6\u0004'q\u00c1\u00dc\u00dd\u00ba\u00b66\fO \u008b\u008c_r\u00fdMg\u00d3?K\u0010\u00dc'\u008a3\u00b3\u00fdNi(W\u0001\u00cc\u00bcE\"8\u00edVvs\u0090\u0083\u0012\u00e5N\u0011\u00baP`\u00dc\u00c7Q\u00eb\u00e9\u008a\u00ebo\u0084\u00a7\u00db\u00b5b\u00d5\u00af@\u00b7\u00dbL{\u0010\u00ec]x\u00c9v\u00b0\rQ\u00cc\u00f1\u00a1t\u00de\u00f8.\u00c6".length();
                var5_7 = 16;
                var4_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var4_8;
                    v4 = var6_5.substring(v3, v3 + var5_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = ModuleCommand$9.d(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        continue;
                    }
                    var6_5 = "\u00e7\u00f82\u00a4\u008d\u0005t#\u00842\u00f1H!\u00b9:\u008d\u0013\u0007\\\u00e7\u0096='>'v\u0093\u0013\u0005f\u0082\u008c\u00bb\u009d\u0000\u00e5\u00a6/\u0086\b8\u00cc\u00f6\u0092\u00c78\u00f4\u00d8\u00fd\fB\u009a<uT\u00db\u00ae[K\u00bcg\u00d9C\u00a9\u00a2\u00e0~\u00b7\u00b2\u00fa\u00ec~GaT&\u009e#\u00bf\u00e9M\u0083-8\u00f9/\u00adg^\u0096\u0096\u00f9\u008f\u00ea\u00a3<\u0083";
                    var8_6 = "\u00e7\u00f82\u00a4\u008d\u0005t#\u00842\u00f1H!\u00b9:\u008d\u0013\u0007\\\u00e7\u0096='>'v\u0093\u0013\u0005f\u0082\u008c\u00bb\u009d\u0000\u00e5\u00a6/\u0086\b8\u00cc\u00f6\u0092\u00c78\u00f4\u00d8\u00fd\fB\u009a<uT\u00db\u00ae[K\u00bcg\u00d9C\u00a9\u00a2\u00e0~\u00b7\u00b2\u00fa\u00ec~GaT&\u009e#\u00bf\u00e9M\u0083-8\u00f9/\u00adg^\u0096\u0096\u00f9\u008f\u00ea\u00a3<\u0083".length();
                    var5_7 = 40;
                    var4_8 = -1;
lbl37:
                    // 2 sources

                    while (true) {
                        v6 = ++var4_8;
                        v4 = var6_5.substring(v6, v6 + var5_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = ModuleCommand$9.d(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2_1.doFinal(v4.getBytes("ISO-8859-1"));
            switch (v5) {
                default: {
                    break;                }
                case 0:
lbl54:
                // 1 sources

                break;            }
        }
        ModuleCommand$9.m = var9_3;
        ModuleCommand$9.n = new String[11];
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x352D;
        if (ModuleCommand$9.n[n2] == null) {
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
                throw new RuntimeException("org/rusherhack/client/impl/ModuleCommand$9", exception);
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
            ModuleCommand$9.n[n2] = ModuleCommand$9.d(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return ModuleCommand$9.n[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ModuleCommand$9.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ModuleCommand$9" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 33;
            case 1 -> 50;
            case 2 -> 14;
            case 3 -> 62;
            case 4 -> 30;
            case 5 -> 41;
            case 6 -> 7;
            case 7 -> 6;
            case 8 -> 28;
            case 9 -> 1;
            case 10 -> 12;
            case 11 -> 21;
            case 12 -> 19;
            case 13 -> 55;
            case 14 -> 20;
            case 15 -> 43;
            case 16 -> 32;
            case 17 -> 48;
            case 18 -> 58;
            case 19 -> 8;
            case 20 -> 59;
            case 21 -> 3;
            case 22 -> 17;
            case 23 -> 53;
            case 24 -> 27;
            case 25 -> 2;
            case 26 -> 39;
            case 27 -> 45;
            case 28 -> 10;
            case 29 -> 31;
            case 30 -> 18;
            case 31 -> 42;
            case 32 -> 56;
            case 33 -> 26;
            case 34 -> 15;
            case 35 -> 23;
            case 36 -> 9;
            case 37 -> 46;
            case 38 -> 25;
            case 39 -> 0;
            case 40 -> 51;
            case 41 -> 36;
            case 42 -> 49;
            case 43 -> 54;
            case 44 -> 63;
            case 45 -> 57;
            case 46 -> 52;
            case 47 -> 61;
            case 48 -> 16;
            case 49 -> 22;
            case 50 -> 47;
            case 51 -> 4;
            case 52 -> 29;
            case 53 -> 24;
            case 54 -> 38;
            case 55 -> 35;
            case 56 -> 13;
            case 57 -> 34;
            case 58 -> 37;
            case 59 -> 40;
            case 60 -> 44;
            case 61 -> 11;
            case 62 -> 5;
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
        ModuleCommand$9.q[n3] = new String(cArray);
        return n3;
    }

    private static void h() {
        Object[] objectArray = p;
        p[0] = "RY(1u/W\u0016\u001897#oJ7$>4";
        objectArray[1] = "~S\u0014@V\u000bu\\\u0005\u000f+\u0013f[\fF";
        objectArray[2] = Void.TYPE;
        ModuleCommand$9.q[2] = "java/lang/Void";
        objectArray[3] = "\u000f\u0001C\u0007Z\u007f\u0013\u001bA[@k\u0003\u0018\nJDc\u0005\u001dP\u0007Ag\u0010\u001f\n_";
        objectArray[4] = "\u001923>\u0005,\u001c}\u00036G ";
        objectArray[5] = Boolean.TYPE;
        ModuleCommand$9.q[5] = "java/lang/Boolean";
        objectArray[6] = "aF]!%\u0014}\\_}?\u0000m_\u0014l8\u0013k\u001aV`0\u0006gZ]!\u001e-aS";
        objectArray[7] = "/zeT\r\u0013ZZn[\u001c\\;TeP\u0018\u0006O";
        objectArray[8] = "/2\t|\r=$=\u00183p(6'\u001ap";
        objectArray[9] = Long.TYPE;
        ModuleCommand$9.q[9] = "java/lang/Long";
        objectArray[10] = "{\u0015( #\u0003e\u001d2oB\u0006e\u001d1/l\u001a";
        objectArray[11] = "a\u001a|\u0015H-j\u0015mZ)#a\u001ei\u0000";
        objectArray[12] = ",\u0017}\u0011$\u00040\r\u007fM>\u0010 \u000e4\\:\u0018&\u000bn\u0011?\u001c3\t4f";
        objectArray[13] = "\fcu-\u0002w\u0012kobev\u0003pb8Cp";
        objectArray[14] = "=\u0014X!l !\u000eZ}v41\r\u0011lr<7\bK!\u007f%;HYj\u007f!'\u0014Z!s:6\u0013Sj0\u0018=\u0002Jc{";
        objectArray[15] = "TyEa|wHcG=fcX`\f,ap^%N ieReEaGNTlE*|";
        objectArray[16] = "4\u0015- aJ(\u000f/|{^8\fdm\u007fV>\t> zR+\u000bd\u037e";
        objectArray[17] = "9O0\u0002JH%U2^P\\5VyOWO3\u0013\"XQQ%\u0013\u001aMLU\u0003I>@K";
        objectArray[18] = "\u0012kDLX\u0001\fc^\u0003:\u001d\u000b~";
        objectArray[19] = "\u0019>J\u0014\u0014|\u0005$HH\u000eh\u0015'\u0003Y\n`\u0013\"Y\u0014\u0007y\u001fbK_\u0007}\u0003>H\u0014\u0005f\u001b!LT\u0002'\u0017>J\u0014/}\u0013!\u007f_\u0000l\u0004)CY\u0003";
        objectArray[20] = "Bx*Ou\u0007Iw;\u0000\u000f\u0003Zv+O9\u0007M";
        objectArray[21] = "\u0018``\u0014E9\u0004zbH_-\u0014y)Y[%\u0012|s\u0014^!\u0007~)\u05b8";
        objectArray[22] = "QG\bbd\u0016$g\u0003muYY\u007f\u0010j|\u00101";
        objectArray[23] = "%\u0011\u0001\u0002G\u0017&\u001fY\u0005\u0000\u0015*^'\u0002\u001d\u0011";
        objectArray[24] = "\t\u0001$of'\n\u000f|h!%\u0006N\u0014g$,\u0010";
        objectArray[25] = "LP/,\u000f6LP8p\u00039V\u001b8n\u0003,Qjj;Qh";
        objectArray[26] = "\b\u001fmcd\u0000\b\u001fz?h\u000f\u0012Tz!h\u001a\u0015%,~;X";
        objectArray[27] = "\u0010lr,$D\u001bcccI@\u001b\u007fW({]\u001fcg(";
        objectArray[28] = "\u001d\u0016e\u001f>\u0010\u0016\u0019tPT\u0013\u0002\u0015\u007f\u001b";
        objectArray[29] = Double.TYPE;
        ModuleCommand$9.q[29] = "java/lang/Double";
        objectArray[30] = "L9 0\u001aPO;<1uU\rc>qu\u0017Kxbb\u000b\u0014Idc\r\u001bP\u001eg=7\u0018J\u0013y_";
        objectArray[31] = "\u001fO'~VD\u001dL1\u0002\u0011E\u001f\b&\u0002W\u0001\u0001I$|T\u0003\u001dHK;\rPN\u001ev;\u0010_\u0011t";
        objectArray[32] = "(\u0019)w$\u0000tR!1O\u0014q\u0007824q)\u000f5q)H#S uO";
        objectArray[33] = "\u0019\r(c{{\u001b\u000e>\u001f(d\u001fM)\u001fzc\u0017\u0006.\"z~\u0018YD";
        objectArray[34] = "_\u0004cOhv\u0010\u000f\u007f\u001f\u0002i\u001aydZo\u000eP]e\\a|\u0003J\u007fM\u0002>\tQ}Bpm\u001eKl!";
        objectArray[35] = "\tIJu\f%\u000bJ\\\tZ:\u0015\tF\t\r=\u0007BL4\r \b\u001d&";
        objectArray[36] = "Wp7R{l\f3>Q\u0006h\u000b;0i6g\u00036/\u001bep\u0019'L";
        objectArray[37] = "\u0006\"\\x8IW5QmECZ\"ye*CZ$=k7\u001dG8^~(\u0017\u000e^";
        objectArray[38] = "\u0010\u001e<\u0004\f&\nM}T6+\u0011\u0011%\u0002a\u007fMEqW6$MF=\b_xO\u0005>";
        objectArray[39] = "Y\u001f(2\u0016&\fO.+-.N\u00121!Q(H\u007fzsVtO\u001d!0_w2";
        objectArray[40] = "\u007f\u0006^sz\n$EWp\u0007\b'Fc%w\u0014N\u0006A$>\u000ew\f\u001d1:h";
        objectArray[41] = "\u007f\u0002z\u0002PTeQ;RjY~\rc\u0004=\r\"Y7PjV\"Z{\u000e\u0003\n \u0019x";
        objectArray[42] = "H[h+*L\u001fDo:[\u0019xX *j\u001d\u0004Rn/'p\u0014D2y6\f\u001e\n74[";
        objectArray[43] = "!\u0013\rws#`T\u001ar\r,~H\nV`0vT\u000eqj2\u001f\u0017Yr0'a\u0014[n1H";
        objectArray[44] = "Fgg;=\u001c\u000e~r\"\u0004\u0227|%j ;\u001d\ry!(}";
        objectArray[45] = "\u001f\"\u000fW1C\u001b(\u000f\u000e\u000f\u0016Y5W\u0016\u000fB\u001d0\r\u0003qA\u001f,\fl2\u001aGuB\u001caEBq0Ul\u0014\u0013%\rUq\u001bLO";
        objectArray[46] = "T\u000brd\u001c\u0014\u0015Leab\u0014\u0017Lbs\u0004\u00036W}s'\u001e\u000eRyebA\u0001U#{[O\u0000Tg\u001e";
        objectArray[47] = "V\u001e|T)EU\u001c`UFE\u0006D~\u0004\u0001Uo\u001eh\n}^V\u0010i\u000b9;V\u001e|T)EU\u001c`UF";
        objectArray[48] = "u\u0003f\u001a\u0015\u0013 S`\u0003.\u0013r\u000f\u0005PG\u001fc\u0000w\u0003P\u0005rc>\u0004BCxZ4XWG\u001e";
        objectArray[49] = "\u00121\r'g;Nz\u0005a\f6O\u001b\u0014dlJG*E(p(R/\u0002s\f";
        objectArray[50] = " w\u0003;f=|<\u000b}\r!jd\bxvL!a\u001f=ku+=\n9\r";
        objectArray[51] = "\u0015/od6\u0000B0huG\u04ca%z/x,\u0005O26m5";
        objectArray[52] = "1usW{S1mp\u0014\u0012E3yg$v[\u001aqm\u0000i?1y3]n]$|t\u0006\u0012T>sqV{\u0001nuhm";
        objectArray[53] = "=@_\u001eX]o\u0012\\\u0001>\u056cWE\u0005\u0011\u0003L)F\u0007\r\u0002#";
        objectArray[54] = "X{\u0004-nHV'P%W\u001c3}\u0007<j_M~\u0005 k0\nzF~8N\txZ\u007fW";
        objectArray[55] = ">mRBN>vtG[w\u03d0\u0004~MJ\rom+\u001dL\u0014";
        objectArray[56] = "l^:j\u007f\u0018\u007fP1c\u0005K\u0000\u001b5y8\b~\u00187e9g9\u001ct;j\u0019:\u001eh:\u0005";
        objectArray[57] = "\u0002\\[>q,\u0001^G?\u001e9\\\u0004Xj\u007f4@bF8c([\u001eGnwh;Y@o'4\u0002S\u001cz#R";
        objectArray[58] = "q\u0018=89qa\u001fh4X`z\u0018z6\u0014\u007fn\be6X!-\u001d<4&\"/\u0001=[;qx\t0&?%h\u000b\u0001";
        objectArray[59] = "S\u0019xlh\u001dYW}!\u0005\bS\u0005A }\u0019E\u0004a&h\r?\u0005j?4\fC\u000f$:ya\u0006\numo\\\u0006\u0017z2\u0005";
        objectArray[60] = "[\u0011#P>N\u000e\u000ev\u000eW\u05196K&Ij_HH$Uk0";
        Object[] objectArray2 = objectArray;
        objectArray[61] = "De*z\u001ed^6k*$iEj3|s=\u0019>h!$f\u0019=+vM:\u001b~(";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ModuleCommand$9.C(l, l2);
            object = p[n];
            try {
                if (!(object instanceof String)) break block2;
                ModuleCommand$9.p[n] = clazz = Class.forName(q[n]);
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
        Field field = ModuleCommand$9.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ModuleCommand$9.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = ModuleCommand$9.C(l, l2);
        Object object = p[n];
        if (object instanceof String) {
            String string = q[n];
            int n2 = string.indexOf(8);
            Class clazz = ModuleCommand$9.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ModuleCommand$9.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ModuleCommand$9.o(clazz3, string2, clazz2)) != null) {
                    ModuleCommand$9.p[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ModuleCommand$9.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ModuleCommand$9.p[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ModuleCommand$9.D(842481336586621L, 0L);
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
        Method method = ModuleCommand$9.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ModuleCommand$9.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = ModuleCommand$9.C(l, l2);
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
                clazz3 = ModuleCommand$9.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ModuleCommand$9.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ModuleCommand$9.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        ModuleCommand$9.p[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ModuleCommand$9.D(842481336586621L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ModuleCommand$9.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ModuleCommand$9.p[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ModuleCommand$9.D(842481336586621L, 0L);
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
            if (c == 'm' || c == 'K' || c == 'C' || c == '\u00ff') {
                field = ModuleCommand$9.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'm' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'K' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'C' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ModuleCommand$9.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Q' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ModuleCommand$9.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ModuleCommand$9" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ModuleCommand$9.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ModuleCommand$9.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

