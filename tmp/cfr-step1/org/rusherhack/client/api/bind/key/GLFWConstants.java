/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap
 */
package org.rusherhack.client.api.bind.key;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.bind.key.GLFWKey;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.notification.type.Notification;

public final class GLFWConstants {
    public static final Int2ObjectMap<String[]> GAMEPAD_MAP;
    public static final String KEYBOARD_PREFIX;
    public static final String MOUSE_PREFIX;
    public static final String GAMEPAD_PREFIX;
    public static final Int2ObjectMap<String[]> KEYBOARD_MAP;
    public static final Int2ObjectMap<String[]> MOUSE_MAP;
    private static final long a;

    /*
     * Exception decompiling
     */
    public static int getKeyboardKey(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl42 : ILOAD - null : trying to set 9 previously set to 7
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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

    /*
     * Exception decompiling
     */
    public static int getMouseKey(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl42 : ILOAD - null : trying to set 9 previously set to 7
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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

    public static String getKeyboardKeyString(int n, boolean bl) {
        String[] stringArray = GLFWKey.Z();
        int n2 = n;
        Int2ObjectMap<String[]> int2ObjectMap = KEYBOARD_MAP;
        Object object = (String[])Int2ObjectMap.get((int)n2);
        if (object == null) {
            return GLFWConstants.getKeyboardKeyString(-1, bl);
        }
        object = object[5 >> 3];
        if (bl) {
            return "KEY_" + (String)object;
        }
        return object;
    }

    public static String getMouseKeyString(int n, boolean bl) {
        int n2 = n;
        Int2ObjectMap<String[]> int2ObjectMap = MOUSE_MAP;
        String string = ((String[])Int2ObjectMap.get((int)n2))[2 & 5];
        if (bl) {
            return "MOUSE_" + string;
        }
        return string;
    }

    /*
     * Exception decompiling
     */
    public static IKey fromLabel(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl101 : GETSTATIC - null : trying to set 0 previously set to 5
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                GLFWConstants.a = 9615212112197L;
                var20 = GLFWConstants.a ^ 63742737463221L;
                var1_1 = Cipher.getInstance("DES/CBC/NoPadding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var20 >>> 56);
                for (var2_2 = 1; var2_2 < 8; ++var2_2) {
                    v2 = v2;
                    v2[var2_2] = (byte)(var20 << var2_2 * 8 >>> 56);
                }
                var1_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var0_3 = new long[130];
                var4_4 = 0;
                var5_5 = "gÑuÃb!Ö¼8Ä[OãhÖ#ÖïsÊ_e]ä6æ{+íPYítñ ºØætÒ'FxO\fLò~ÄMãT:Ä¹K°Ùþ?e ÂÿdRE+èÙ éjÝZÉyÃF_Hº·öZÔ,àèê¤ëÐ]U¬ßwÒßÜDXäW¹¯4½«ÆÚ%,;±,³Óú~!QNX­ÅÝ,ÉOºµf1\rÕbö°FýÂc2bäVó<É¼A@\fBD=`³ñÞ×²Mô°cj @|[¼®Ü£¶¯ðWNÊZË|×ôZa×¿Ë|HñKÃ*¦¶DE^RuÚ{È'îÂ ÀeF4£Ì\\Q\b7w¼1d¶c\n«oâ¤Q´U ô58á¨§æ´êRt»ÕUeíû/ØÅ)¹Í¦t%\\VªM¨?¡{Ä¹i¢+}ÿ}K%Ósq^©´|r>ÊuæÍ¿DWýEb QXB\f§èZ*:W§²0¡qÎ¯bH|hÈc5î^ÀÀÞiYÁïB-,ù÷¥g´êGRòÁdqÔMsÔq³´òwVDôO²ÇÎÇ¤ù<ÅdÝ/úÇb9Ãáw±tÐX½Ã°Ú5¢¨4Û©Ë ù½üÖµqÛ'>(wüGÙðë.'½qÅ6QÏþ_XÍ$*Ö²Ko¹ÜFm'OFF»Ê`È8#úH(åE{B0\róÊ¦M«ñÙq\n£BÿÁ÷uÿÉ½¥UöÎ¹úegcámÊ²%Ð.Ê%±cÒíÜ ·^Ayt2òL4<y\f8b:K íðC¨Ä2\nn\rqUoi<kæ'LAeÕ®+4U¢i)dI\bþtO¼µÅÊß¶v^Ê\fC;vñÀ`ÙDÍ]¦¨o<|¨sª8kú¢KüÁ(²­Ö>ßiL(V¦\\Y³\rªº|Ë`Æ*®|§Û¼Í ^©r#\nbö«ò[VOÒ®¤IÓÓ^â<»3vòÂU<ê½\f¶múDà\f Â?ÏðÃòðy­Sd­ÕAÀQ&Í¶ê/·Ç£îh_Ø7Å¢£«Æ·ÚZ¢¹Aq£~åk«¢K>e\rl^Y2­äcà²BàýÇ·iPVQ¿¿l6êØòÄÎ¹+!áÕéd@×0«mª×\tlY`Ð\"IÓxÍÙÝ£,¼¢©ðð";
                var6_6 = "gÑuÃb!Ö¼8Ä[OãhÖ#ÖïsÊ_e]ä6æ{+íPYítñ ºØætÒ'FxO\fLò~ÄMãT:Ä¹K°Ùþ?e ÂÿdRE+èÙ éjÝZÉyÃF_Hº·öZÔ,àèê¤ëÐ]U¬ßwÒßÜDXäW¹¯4½«ÆÚ%,;±,³Óú~!QNX­ÅÝ,ÉOºµf1\rÕbö°FýÂc2bäVó<É¼A@\fBD=`³ñÞ×²Mô°cj @|[¼®Ü£¶¯ðWNÊZË|×ôZa×¿Ë|HñKÃ*¦¶DE^RuÚ{È'îÂ ÀeF4£Ì\\Q\b7w¼1d¶c\n«oâ¤Q´U ô58á¨§æ´êRt»ÕUeíû/ØÅ)¹Í¦t%\\VªM¨?¡{Ä¹i¢+}ÿ}K%Ósq^©´|r>ÊuæÍ¿DWýEb QXB\f§èZ*:W§²0¡qÎ¯bH|hÈc5î^ÀÀÞiYÁïB-,ù÷¥g´êGRòÁdqÔMsÔq³´òwVDôO²ÇÎÇ¤ù<ÅdÝ/úÇb9Ãáw±tÐX½Ã°Ú5¢¨4Û©Ë ù½üÖµqÛ'>(wüGÙðë.'½qÅ6QÏþ_XÍ$*Ö²Ko¹ÜFm'OFF»Ê`È8#úH(åE{B0\róÊ¦M«ñÙq\n£BÿÁ÷uÿÉ½¥UöÎ¹úegcámÊ²%Ð.Ê%±cÒíÜ ·^Ayt2òL4<y\f8b:K íðC¨Ä2\nn\rqUoi<kæ'LAeÕ®+4U¢i)dI\bþtO¼µÅÊß¶v^Ê\fC;vñÀ`ÙDÍ]¦¨o<|¨sª8kú¢KüÁ(²­Ö>ßiL(V¦\\Y³\rªº|Ë`Æ*®|§Û¼Í ^©r#\nbö«ò[VOÒ®¤IÓÓ^â<»3vòÂU<ê½\f¶múDà\f Â?ÏðÃòðy­Sd­ÕAÀQ&Í¶ê/·Ç£îh_Ø7Å¢£«Æ·ÚZ¢¹Aq£~åk«¢K>e\rl^Y2­äcà²BàýÇ·iPVQ¿¿l6êØòÄÎ¹+!áÕéd@×0«mª×\tlY`Ð\"IÓxÍÙÝ£,¼¢©ðð".length();
                var3_7 = 0;
                while (true) {
                    var7_8 = var5_5.substring(var3_7, var3_7 += 8).getBytes("ISO-8859-1");
                    v3 = var0_3;
                    v4 = var4_4++;
                    v5 = ((long)var7_8[0] & 255L) << 56 | ((long)var7_8[1] & 255L) << 48 | ((long)var7_8[2] & 255L) << 40 | ((long)var7_8[3] & 255L) << 32 | ((long)var7_8[4] & 255L) << 24 | ((long)var7_8[5] & 255L) << 16 | ((long)var7_8[6] & 255L) << 8 | (long)var7_8[7] & 255L;
                    v6 = -1;
                    break block8;
                    break;
                }
lbl25:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var3_7 < var6_6) ** continue;
                    var5_5 = "S²i`?s2ÁR/Û";
                    var6_6 = "S²i`?s2ÁR/Û".length();
                    var3_7 = 0;
                    while (true) {
                        var7_8 = var5_5.substring(var3_7, var3_7 += 8).getBytes("ISO-8859-1");
                        v3 = var0_3;
                        v4 = var4_4++;
                        v5 = ((long)var7_8[0] & 255L) << 56 | ((long)var7_8[1] & 255L) << 48 | ((long)var7_8[2] & 255L) << 40 | ((long)var7_8[3] & 255L) << 32 | ((long)var7_8[4] & 255L) << 24 | ((long)var7_8[5] & 255L) << 16 | ((long)var7_8[6] & 255L) << 8 | (long)var7_8[7] & 255L;
                        v6 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl38:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var3_7 < var6_6) ** continue;
                    break block9;
                    break;
                }
            }
            var8_9 = v5;
            var10_10 = var1_1.doFinal(new byte[]{(byte)(var8_9 >>> 56), (byte)(var8_9 >>> 48), (byte)(var8_9 >>> 40), (byte)(var8_9 >>> 32), (byte)(var8_9 >>> 24), (byte)(var8_9 >>> 16), (byte)(var8_9 >>> 8), (byte)var8_9});
            v7 = ((long)var10_10[0] & 255L) << 56 | ((long)var10_10[1] & 255L) << 48 | ((long)var10_10[2] & 255L) << 40 | ((long)var10_10[3] & 255L) << 32 | ((long)var10_10[4] & 255L) << 24 | ((long)var10_10[5] & 255L) << 16 | ((long)var10_10[6] & 255L) << 8 | (long)var10_10[7] & 255L;
            switch (v6) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl51:
                // 1 sources

                ** continue;
            }
        }
        GLFWConstants.KEYBOARD_MAP = new Int2ObjectOpenHashMap();
        GLFWConstants.MOUSE_MAP = new Int2ObjectOpenHashMap();
        GLFWConstants.GAMEPAD_MAP = new Int2ObjectOpenHashMap();
        v8 = GLFWConstants.KEYBOARD_MAP;
        v9 = new String[5 >> 2];
        v9[2 & 5] = CommandProcessingSink.$("\"0\n4");
        Int2ObjectMap.put((int)((int)var0_3[23]), (Object)v9);
        v10 = GLFWConstants.KEYBOARD_MAP;
        v11 = new String[4];
        v11[5 >> 3] = Notification.$("sp\fqsf");
        v11[2 ^ 3] = CommandProcessingSink.$(" >4");
        v11[2] = Notification.$("");
        v11[3] = CommandProcessingSink.$("V");
        Int2ObjectMap.put((int)((int)var0_3[22]), (Object)v11);
        v12 = GLFWConstants.KEYBOARD_MAP;
        v13 = new String[3];
        v13[2 & 5] = Notification.$("`nb");
        v13[2 ^ 3] = CommandProcessingSink.$("]");
        v13[2] = Notification.$("");
        Int2ObjectMap.put((int)((int)var0_3[74]), (Object)v13);
        v14 = GLFWConstants.KEYBOARD_MAP;
        v15 = new String[2];
        v15[2 & 5] = CommandProcessingSink.$("< ?\"");
        v15[5 >> 2] = Notification.$("");
        Int2ObjectMap.put((int)((int)var0_3[67]), (Object)v15);
        v16 = GLFWConstants.KEYBOARD_MAP;
        v17 = new String[3];
        v17[5 >> 3] = CommandProcessingSink.$("485");
        v17[3 >> 1] = Notification.$("\r");
        v17[2] = CommandProcessingSink.$("O");
        Int2ObjectMap.put((int)((int)var0_3[68]), (Object)v17);
        v18 = GLFWConstants.KEYBOARD_MAP;
        v19 = new String[3];
        v19[2 & 5] = Notification.$("pbk");
        v19[3 & 5] = CommandProcessingSink.$("^");
        v19[2] = Notification.$("");
        Int2ObjectMap.put((int)((int)var0_3[37]), (Object)v19);
        v20 = GLFWConstants.KEYBOARD_MAP;
        v21 = new String[2];
        v21[3 ^ 3] = CommandProcessingSink.$("A");
        v21[5 >> 2] = Notification.$("\n");
        Int2ObjectMap.put((int)((int)var0_3[79]), (Object)v21);
        v22 = GLFWConstants.KEYBOARD_MAP;
        v23 = new String[2];
        v23[3 >> 2] = CommandProcessingSink.$("@");
        v23[5 >> 2] = Notification.$("");
        Int2ObjectMap.put((int)((int)var0_3[20]), (Object)v23);
        v24 = GLFWConstants.KEYBOARD_MAP;
        v25 = new String[2];
        v25[2 & 5] = CommandProcessingSink.$("C");
        v25[2 ^ 3] = Notification.$("c");
        Int2ObjectMap.put((int)((int)var0_3[4]), (Object)v25);
        v26 = GLFWConstants.KEYBOARD_MAP;
        v27 = new String[2];
        v27[3 ^ 3] = CommandProcessingSink.$("B");
        v27[3 & 5] = Notification.$(" ");
        Int2ObjectMap.put((int)((int)var0_3[101]), (Object)v27);
        v28 = GLFWConstants.KEYBOARD_MAP;
        v29 = new String[2];
        v29[3 & 4] = CommandProcessingSink.$("E");
        v29[3 >> 1] = Notification.$("");
        Int2ObjectMap.put((int)((int)var0_3[106]), (Object)v29);
        v30 = GLFWConstants.KEYBOARD_MAP;
        v31 = new String[2];
        v31[5 >> 3] = CommandProcessingSink.$("D");
        v31[4 ^ 5] = Notification.$("");
        Int2ObjectMap.put((int)((int)var0_3[99]), (Object)v31);
        v32 = GLFWConstants.KEYBOARD_MAP;
        v33 = new String[2];
        v33[3 >> 2] = CommandProcessingSink.$("G");
        v33[5 >> 2] = Notification.$("}");
        Int2ObjectMap.put((int)((int)var0_3[12]), (Object)v33);
        v34 = GLFWConstants.KEYBOARD_MAP;
        v35 = new String[2];
        v35[3 >> 2] = CommandProcessingSink.$("F");
        v35[3 & 5] = Notification.$("");
        Int2ObjectMap.put((int)((int)var0_3[72]), (Object)v35);
        v36 = GLFWConstants.KEYBOARD_MAP;
        v37 = new String[2];
        v37[2 & 5] = CommandProcessingSink.$("I");
        v37[4 ^ 5] = "*";
        Int2ObjectMap.put((int)((int)var0_3[97]), (Object)v37);
        v38 = GLFWConstants.KEYBOARD_MAP;
        v39 = new String[2];
        v39[3 ^ 3] = Notification.$("");
        v39[3 & 5] = CommandProcessingSink.$("Y");
        Int2ObjectMap.put((int)((int)var0_3[14]), (Object)v39);
        v40 = GLFWConstants.KEYBOARD_MAP;
        v41 = new String[4];
        v41[2 & 5] = Notification.$("pn`om");
        v41[3 & 5] = CommandProcessingSink.$("2=?");
        v41[2] = Notification.$("");
        v41[3] = CommandProcessingSink.$("K");
        Int2ObjectMap.put((int)((int)var0_3[103]), (Object)v41);
        v42 = GLFWConstants.KEYBOARD_MAP;
        v43 = new String[3];
        v43[5 >> 3] = Notification.$("f\tvo");
        v43[3 & 5] = CommandProcessingSink.$("L");
        v43[2] = Notification.$("\b");
        Int2ObjectMap.put((int)((int)var0_3[105]), (Object)v43);
        v44 = GLFWConstants.KEYBOARD_MAP;
        v45 = new String[3 & 5];
        v45[3 & 4] = CommandProcessingSink.$("0");
        Int2ObjectMap.put((int)((int)var0_3[113]), (Object)v45);
        v46 = GLFWConstants.KEYBOARD_MAP;
        v47 = new String[3 & 5];
        v47[2 & 5] = Notification.$("a");
        Int2ObjectMap.put((int)((int)var0_3[1]), (Object)v47);
        v48 = GLFWConstants.KEYBOARD_MAP;
        v49 = new String[3 >> 1];
        v49[5 >> 3] = CommandProcessingSink.$("2");
        Int2ObjectMap.put((int)((int)var0_3[125]), (Object)v49);
        v50 = GLFWConstants.KEYBOARD_MAP;
        v51 = new String[3 & 5];
        v51[2 & 5] = Notification.$("g");
        Int2ObjectMap.put((int)((int)var0_3[43]), (Object)v51);
        v52 = GLFWConstants.KEYBOARD_MAP;
        v53 = new String[2 ^ 3];
        v53[3 & 4] = CommandProcessingSink.$("4");
        Int2ObjectMap.put((int)((int)var0_3[95]), (Object)v53);
        v54 = GLFWConstants.KEYBOARD_MAP;
        v55 = new String[3 & 5];
        v55[2 & 5] = Notification.$("e");
        Int2ObjectMap.put((int)((int)var0_3[120]), (Object)v55);
        v56 = GLFWConstants.KEYBOARD_MAP;
        v57 = new String[2 ^ 3];
        v57[5 >> 3] = CommandProcessingSink.$("6");
        Int2ObjectMap.put((int)((int)var0_3[7]), (Object)v57);
        v58 = GLFWConstants.KEYBOARD_MAP;
        v59 = new String[3 & 5];
        v59[3 >> 2] = Notification.$("k");
        Int2ObjectMap.put((int)((int)var0_3[47]), (Object)v59);
        v60 = GLFWConstants.KEYBOARD_MAP;
        v61 = new String[2 ^ 3];
        v61[3 ^ 3] = CommandProcessingSink.$("8");
        Int2ObjectMap.put((int)((int)var0_3[129]), (Object)v61);
        v62 = GLFWConstants.KEYBOARD_MAP;
        v63 = new String[2 ^ 3];
        v63[5 >> 3] = Notification.$("i");
        Int2ObjectMap.put((int)((int)var0_3[15]), (Object)v63);
        v64 = GLFWConstants.KEYBOARD_MAP;
        v65 = new String[3 & 5];
        v65[3 >> 2] = CommandProcessingSink.$(":");
        Int2ObjectMap.put((int)((int)var0_3[73]), (Object)v65);
        v66 = GLFWConstants.KEYBOARD_MAP;
        v67 = new String[3 & 5];
        v67[5 >> 3] = Notification.$("o");
        Int2ObjectMap.put((int)((int)var0_3[94]), (Object)v67);
        v68 = GLFWConstants.KEYBOARD_MAP;
        v69 = new String[4 ^ 5];
        v69[3 & 4] = CommandProcessingSink.$("<");
        Int2ObjectMap.put((int)((int)var0_3[128]), (Object)v69);
        v70 = GLFWConstants.KEYBOARD_MAP;
        v71 = new String[3 >> 1];
        v71[3 & 4] = Notification.$("m");
        Int2ObjectMap.put((int)((int)var0_3[27]), (Object)v71);
        v72 = GLFWConstants.KEYBOARD_MAP;
        v73 = new String[1];
        v73[0] = CommandProcessingSink.$(">");
        Int2ObjectMap.put((int)((int)var0_3[34]), (Object)v73);
        v74 = GLFWConstants.KEYBOARD_MAP;
        v75 = new String[1];
        v75[0] = Notification.$("s");
        Int2ObjectMap.put((int)((int)var0_3[98]), (Object)v75);
        v76 = GLFWConstants.KEYBOARD_MAP;
        v77 = new String[1];
        v77[0] = CommandProcessingSink.$(" ");
        Int2ObjectMap.put((int)((int)var0_3[19]), (Object)v77);
        v78 = GLFWConstants.KEYBOARD_MAP;
        v79 = new String[1];
        v79[0] = Notification.$("q");
        Int2ObjectMap.put((int)((int)var0_3[83]), (Object)v79);
        v80 = GLFWConstants.KEYBOARD_MAP;
        v81 = new String[1];
        v81[0] = CommandProcessingSink.$("\"");
        Int2ObjectMap.put((int)((int)var0_3[40]), (Object)v81);
        v82 = GLFWConstants.KEYBOARD_MAP;
        v83 = new String[1];
        v83[0] = Notification.$("w");
        Int2ObjectMap.put((int)((int)var0_3[85]), (Object)v83);
        v84 = GLFWConstants.KEYBOARD_MAP;
        v85 = new String[1];
        v85[0] = CommandProcessingSink.$("$");
        Int2ObjectMap.put((int)((int)var0_3[59]), (Object)v85);
        v86 = GLFWConstants.KEYBOARD_MAP;
        v87 = new String[1];
        v87[0] = Notification.$("u");
        Int2ObjectMap.put((int)((int)var0_3[109]), (Object)v87);
        v88 = GLFWConstants.KEYBOARD_MAP;
        v89 = new String[1];
        v89[0] = CommandProcessingSink.$("&");
        Int2ObjectMap.put((int)((int)var0_3[24]), (Object)v89);
        v90 = GLFWConstants.KEYBOARD_MAP;
        v91 = new String[1];
        v91[0] = Notification.$("{");
        Int2ObjectMap.put((int)((int)var0_3[51]), (Object)v91);
        v92 = GLFWConstants.KEYBOARD_MAP;
        v93 = new String[1];
        v93[0] = CommandProcessingSink.$("(");
        Int2ObjectMap.put((int)((int)var0_3[110]), (Object)v93);
        v94 = GLFWConstants.KEYBOARD_MAP;
        v95 = new String[1];
        v95[0] = Notification.$("y");
        Int2ObjectMap.put((int)((int)var0_3[29]), (Object)v95);
        v96 = GLFWConstants.KEYBOARD_MAP;
        v97 = new String[4];
        v97[0] = CommandProcessingSink.$("4%30\n:\f%");
        v97[1] = Notification.$("a\nbhw");
        v97[2] = CommandProcessingSink.$("*");
        v97[3] = Notification.$("X");
        Int2ObjectMap.put((int)((int)var0_3[46]), (Object)v97);
        v98 = GLFWConstants.KEYBOARD_MAP;
        v99 = new String[3];
        v99[0] = CommandProcessingSink.$("3\b2\"09");
        v99[1] = Notification.$("");
        v99[2] = CommandProcessingSink.$("\r");
        Int2ObjectMap.put((int)((int)var0_3[41]), (Object)v99);
        v100 = GLFWConstants.KEYBOARD_MAP;
        v101 = new String[4];
        v101[0] = Notification.$("qdwa\nbhw");
        v101[1] = CommandProcessingSink.$("30\n:\f%");
        v101[2] = Notification.$("~");
        v101[3] = CommandProcessingSink.$("\f");
        Int2ObjectMap.put((int)((int)var0_3[61]), (Object)v101);
        v102 = GLFWConstants.KEYBOARD_MAP;
        v103 = new String[3];
        v103[0] = Notification.$("d\nbf");
        v103[1] = CommandProcessingSink.$("");
        v103[2] = Notification.$("]");
        Int2ObjectMap.put((int)((int)var0_3[92]), (Object)v103);
        v104 = GLFWConstants.KEYBOARD_MAP;
        v105 = new String[2];
        v105[0] = CommandProcessingSink.$("\f\"\n04");
        v105[1] = Notification.$("f`");
        Int2ObjectMap.put((int)((int)var0_3[114]), (Object)v105);
        v106 = GLFWConstants.KEYBOARD_MAP;
        v107 = new String[2];
        v107[0] = CommandProcessingSink.$("4%\f#");
        v107[1] = Notification.$("\nf\fv\nm");
        Int2ObjectMap.put((int)((int)var0_3[53]), (Object)v107);
        v108 = GLFWConstants.KEYBOARD_MAP;
        v109 = new String[1];
        v109[0] = CommandProcessingSink.$("%\b3");
        Int2ObjectMap.put((int)((int)var0_3[44]), (Object)v109);
        v110 = GLFWConstants.KEYBOARD_MAP;
        v111 = new String[2];
        v111[0] = Notification.$("a`p\bbf");
        v111[1] = CommandProcessingSink.$("0\n:");
        Int2ObjectMap.put((int)((int)var0_3[36]), (Object)v111);
        v112 = GLFWConstants.KEYBOARD_MAP;
        v113 = new String[1];
        v113[0] = Notification.$("mf\nw");
        Int2ObjectMap.put((int)((int)var0_3[90]), (Object)v113);
        v114 = GLFWConstants.KEYBOARD_MAP;
        v115 = new String[2];
        v115[0] = CommandProcessingSink.$("\r444");
        v115[1] = Notification.$("go");
        Int2ObjectMap.put((int)((int)var0_3[86]), (Object)v115);
        v116 = GLFWConstants.KEYBOARD_MAP;
        v117 = new String[1];
        v117[0] = CommandProcessingSink.$("# 6%");
        Int2ObjectMap.put((int)((int)var0_3[126]), (Object)v117);
        v118 = GLFWConstants.KEYBOARD_MAP;
        v119 = new String[1];
        v119[0] = Notification.$("fw");
        Int2ObjectMap.put((int)((int)var0_3[77]), (Object)v119);
        v120 = GLFWConstants.KEYBOARD_MAP;
        v121 = new String[1];
        v121[0] = CommandProcessingSink.$("\r>?");
        Int2ObjectMap.put((int)((int)var0_3[52]), (Object)v121);
        v122 = GLFWConstants.KEYBOARD_MAP;
        v123 = new String[1];
        v123[0] = Notification.$("\rs");
        Int2ObjectMap.put((int)((int)var0_3[112]), (Object)v123);
        v124 = GLFWConstants.KEYBOARD_MAP;
        v125 = new String[1];
        v125[0] = CommandProcessingSink.$("!\b6\f.!");
        Int2ObjectMap.put((int)((int)var0_3[62]), (Object)v125);
        v126 = GLFWConstants.KEYBOARD_MAP;
        v127 = new String[1];
        v127[0] = Notification.$("sd|lm");
        Int2ObjectMap.put((int)((int)var0_3[69]), (Object)v127);
        v128 = GLFWConstants.KEYBOARD_MAP;
        v129 = new String[1];
        v129[0] = CommandProcessingSink.$(">4");
        Int2ObjectMap.put((int)((int)var0_3[65]), (Object)v129);
        v130 = GLFWConstants.KEYBOARD_MAP;
        v131 = new String[1];
        v131[0] = Notification.$("fg");
        Int2ObjectMap.put((int)((int)var0_3[38]), (Object)v131);
        v132 = GLFWConstants.KEYBOARD_MAP;
        v133 = new String[2];
        v133[0] = CommandProcessingSink.$("2\b!.>\n:");
        v133[1] = Notification.$("b\bp");
        Int2ObjectMap.put((int)((int)var0_3[81]), (Object)v133);
        v134 = GLFWConstants.KEYBOARD_MAP;
        v135 = new String[1];
        v135[0] = CommandProcessingSink.$("\"\n#=.>\n:");
        Int2ObjectMap.put((int)((int)var0_3[50]), (Object)v135);
        v136 = GLFWConstants.KEYBOARD_MAP;
        v137 = new String[1];
        v137[0] = Notification.$("v|lh");
        Int2ObjectMap.put((int)((int)var0_3[93]), (Object)v137);
        v138 = GLFWConstants.KEYBOARD_MAP;
        v139 = new String[1];
        v139[0] = CommandProcessingSink.$("!\b$4");
        Int2ObjectMap.put((int)((int)var0_3[122]), (Object)v139);
        v140 = GLFWConstants.KEYBOARD_MAP;
        v141 = new String[1];
        v141[0] = Notification.$("");
        Int2ObjectMap.put((int)((int)var0_3[25]), (Object)v141);
        v142 = GLFWConstants.KEYBOARD_MAP;
        v143 = new String[1];
        v143[0] = CommandProcessingSink.$("C");
        Int2ObjectMap.put((int)((int)var0_3[64]), (Object)v143);
        v144 = GLFWConstants.KEYBOARD_MAP;
        v145 = new String[1];
        v145[0] = Notification.$("");
        Int2ObjectMap.put((int)((int)var0_3[55]), (Object)v145);
        v146 = GLFWConstants.KEYBOARD_MAP;
        v147 = new String[1];
        v147[0] = CommandProcessingSink.$("E");
        Int2ObjectMap.put((int)((int)var0_3[102]), (Object)v147);
        v148 = GLFWConstants.KEYBOARD_MAP;
        v149 = new String[1];
        v149[0] = Notification.$("");
        Int2ObjectMap.put((int)((int)var0_3[115]), (Object)v149);
        v150 = GLFWConstants.KEYBOARD_MAP;
        v151 = new String[1];
        v151[0] = CommandProcessingSink.$("G");
        Int2ObjectMap.put((int)((int)var0_3[84]), (Object)v151);
        v152 = GLFWConstants.KEYBOARD_MAP;
        v153 = new String[1];
        v153[0] = Notification.$("");
        Int2ObjectMap.put((int)((int)var0_3[6]), (Object)v153);
        v154 = GLFWConstants.KEYBOARD_MAP;
        v155 = new String[1];
        v155[0] = CommandProcessingSink.$("I");
        Int2ObjectMap.put((int)((int)var0_3[18]), (Object)v155);
        v156 = GLFWConstants.KEYBOARD_MAP;
        v157 = new String[1];
        v157[0] = Notification.$("");
        Int2ObjectMap.put((int)((int)var0_3[89]), (Object)v157);
        v158 = GLFWConstants.KEYBOARD_MAP;
        v159 = new String[1];
        v159[0] = CommandProcessingSink.$("7xA");
        Int2ObjectMap.put((int)((int)var0_3[78]), (Object)v159);
        v160 = GLFWConstants.KEYBOARD_MAP;
        v161 = new String[1];
        v161[0] = Notification.$("ei");
        Int2ObjectMap.put((int)((int)var0_3[87]), (Object)v161);
        v162 = GLFWConstants.KEYBOARD_MAP;
        v163 = new String[1];
        v163[0] = CommandProcessingSink.$("7xC");
        Int2ObjectMap.put((int)((int)var0_3[10]), (Object)v163);
        v164 = GLFWConstants.KEYBOARD_MAP;
        v165 = new String[1];
        v165[0] = Notification.$("ei");
        Int2ObjectMap.put((int)((int)var0_3[66]), (Object)v165);
        v166 = GLFWConstants.KEYBOARD_MAP;
        v167 = new String[1];
        v167[0] = CommandProcessingSink.$("7xE");
        Int2ObjectMap.put((int)((int)var0_3[49]), (Object)v167);
        v168 = GLFWConstants.KEYBOARD_MAP;
        v169 = new String[1];
        v169[0] = Notification.$("ei");
        Int2ObjectMap.put((int)((int)var0_3[39]), (Object)v169);
        v170 = GLFWConstants.KEYBOARD_MAP;
        v171 = new String[1];
        v171[0] = CommandProcessingSink.$("7xG");
        Int2ObjectMap.put((int)((int)var0_3[118]), (Object)v171);
        v172 = GLFWConstants.KEYBOARD_MAP;
        v173 = new String[1];
        v173[0] = Notification.$("ei");
        Int2ObjectMap.put((int)((int)var0_3[107]), (Object)v173);
        v174 = GLFWConstants.KEYBOARD_MAP;
        v175 = new String[1];
        v175[0] = CommandProcessingSink.$("7xI");
        Int2ObjectMap.put((int)((int)var0_3[48]), (Object)v175);
        v176 = GLFWConstants.KEYBOARD_MAP;
        v177 = new String[1];
        v177[0] = Notification.$("ei");
        Int2ObjectMap.put((int)((int)var0_3[21]), (Object)v177);
        v178 = GLFWConstants.KEYBOARD_MAP;
        v179 = new String[1];
        v179[0] = CommandProcessingSink.$("7{A");
        Int2ObjectMap.put((int)((int)var0_3[119]), (Object)v179);
        v180 = GLFWConstants.KEYBOARD_MAP;
        v181 = new String[1];
        v181[0] = Notification.$("ej");
        Int2ObjectMap.put((int)((int)var0_3[91]), (Object)v181);
        v182 = GLFWConstants.KEYBOARD_MAP;
        v183 = new String[1];
        v183[0] = CommandProcessingSink.$("7{C");
        Int2ObjectMap.put((int)((int)var0_3[111]), (Object)v183);
        v184 = GLFWConstants.KEYBOARD_MAP;
        v185 = new String[1];
        v185[0] = Notification.$("ej");
        Int2ObjectMap.put((int)((int)var0_3[9]), (Object)v185);
        v186 = GLFWConstants.KEYBOARD_MAP;
        v187 = new String[1];
        v187[0] = CommandProcessingSink.$("7{E");
        Int2ObjectMap.put((int)((int)var0_3[0]), (Object)v187);
        v188 = GLFWConstants.KEYBOARD_MAP;
        v189 = new String[1];
        v189[0] = Notification.$("ej");
        Int2ObjectMap.put((int)((int)var0_3[32]), (Object)v189);
        v190 = GLFWConstants.KEYBOARD_MAP;
        v191 = new String[1];
        v191[0] = CommandProcessingSink.$("!A");
        Int2ObjectMap.put((int)((int)var0_3[121]), (Object)v191);
        v192 = GLFWConstants.KEYBOARD_MAP;
        v193 = new String[1];
        v193[0] = Notification.$("s");
        Int2ObjectMap.put((int)((int)var0_3[88]), (Object)v193);
        v194 = GLFWConstants.KEYBOARD_MAP;
        v195 = new String[1];
        v195[0] = CommandProcessingSink.$("!C");
        Int2ObjectMap.put((int)((int)var0_3[54]), (Object)v195);
        v196 = GLFWConstants.KEYBOARD_MAP;
        v197 = new String[1];
        v197[0] = Notification.$("s");
        Int2ObjectMap.put((int)((int)var0_3[63]), (Object)v197);
        v198 = GLFWConstants.KEYBOARD_MAP;
        v199 = new String[1];
        v199[0] = CommandProcessingSink.$("!E");
        Int2ObjectMap.put((int)((int)var0_3[123]), (Object)v199);
        v200 = GLFWConstants.KEYBOARD_MAP;
        v201 = new String[1];
        v201[0] = Notification.$("s");
        Int2ObjectMap.put((int)((int)var0_3[16]), (Object)v201);
        v202 = GLFWConstants.KEYBOARD_MAP;
        v203 = new String[1];
        v203[0] = CommandProcessingSink.$("!G");
        Int2ObjectMap.put((int)((int)var0_3[13]), (Object)v203);
        v204 = GLFWConstants.KEYBOARD_MAP;
        v205 = new String[1];
        v205[0] = Notification.$("s");
        Int2ObjectMap.put((int)((int)var0_3[76]), (Object)v205);
        v206 = GLFWConstants.KEYBOARD_MAP;
        v207 = new String[1];
        v207[0] = CommandProcessingSink.$("!I");
        Int2ObjectMap.put((int)((int)var0_3[116]), (Object)v207);
        v208 = GLFWConstants.KEYBOARD_MAP;
        v209 = new String[1];
        v209[0] = Notification.$("s");
        Int2ObjectMap.put((int)((int)var0_3[11]), (Object)v209);
        v210 = GLFWConstants.KEYBOARD_MAP;
        v211 = new String[1];
        v211[0] = CommandProcessingSink.$("!5\f2 <\b=");
        Int2ObjectMap.put((int)((int)var0_3[2]), (Object)v211);
        v212 = GLFWConstants.KEYBOARD_MAP;
        v213 = new String[1];
        v213[0] = Notification.$("h\b|jjf");
        Int2ObjectMap.put((int)((int)var0_3[5]), (Object)v213);
        v214 = GLFWConstants.KEYBOARD_MAP;
        v215 = new String[1];
        v215[0] = CommandProcessingSink.$(":.$% !(");
        Int2ObjectMap.put((int)((int)var0_3[33]), (Object)v215);
        v216 = GLFWConstants.KEYBOARD_MAP;
        v217 = new String[1];
        v217[0] = Notification.$("h\b|vw\nbw");
        Int2ObjectMap.put((int)((int)var0_3[127]), (Object)v217);
        v218 = GLFWConstants.KEYBOARD_MAP;
        v219 = new String[1];
        v219[0] = CommandProcessingSink.$("!0\r5");
        Int2ObjectMap.put((int)((int)var0_3[100]), (Object)v219);
        v220 = GLFWConstants.KEYBOARD_MAP;
        v221 = new String[1];
        v221[0] = Notification.$("sfwq");
        Int2ObjectMap.put((int)((int)var0_3[104]), (Object)v221);
        v222 = GLFWConstants.KEYBOARD_MAP;
        v223 = new String[1];
        v223[0] = CommandProcessingSink.$("!4$\b=");
        Int2ObjectMap.put((int)((int)var0_3[60]), (Object)v223);
        v224 = GLFWConstants.KEYBOARD_MAP;
        v225 = new String[2];
        v225[0] = Notification.$("fwpjw");
        v225[1] = CommandProcessingSink.$("\"8%");
        Int2ObjectMap.put((int)((int)var0_3[124]), (Object)v225);
        v226 = GLFWConstants.KEYBOARD_MAP;
        v227 = new String[2];
        v227[0] = Notification.$("fw`m\fqo");
        v227[1] = CommandProcessingSink.$("=\n%=");
        Int2ObjectMap.put((int)((int)var0_3[80]), (Object)v227);
        v228 = GLFWConstants.KEYBOARD_MAP;
        v229 = new String[2];
        v229[0] = Notification.$("fwbw");
        v229[1] = CommandProcessingSink.$("0%");
        Int2ObjectMap.put((int)((int)var0_3[70]), (Object)v229);
        v230 = GLFWConstants.KEYBOARD_MAP;
        v231 = new String[3];
        v231[0] = Notification.$("fwp\rsq");
        v231[1] = CommandProcessingSink.$("& ?\r>\"");
        v231[2] = Notification.$("tm");
        Int2ObjectMap.put((int)((int)var0_3[30]), (Object)v231);
        v232 = GLFWConstants.KEYBOARD_MAP;
        v233 = new String[2];
        v233[0] = CommandProcessingSink.$("# 6%\"8%");
        v233[1] = Notification.$("\npjw");
        Int2ObjectMap.put((int)((int)var0_3[108]), (Object)v233);
        v234 = GLFWConstants.KEYBOARD_MAP;
        v235 = new String[2];
        v235[0] = CommandProcessingSink.$("# 6%2?#=");
        v235[1] = Notification.$("qw\no");
        Int2ObjectMap.put((int)((int)var0_3[28]), (Object)v235);
        v236 = GLFWConstants.KEYBOARD_MAP;
        v237 = new String[2];
        v237[0] = CommandProcessingSink.$("# 6%0%");
        v237[1] = Notification.$("\nbw");
        Int2ObjectMap.put((int)((int)var0_3[117]), (Object)v237);
        v238 = GLFWConstants.KEYBOARD_MAP;
        v239 = new String[2];
        v239[0] = CommandProcessingSink.$("# 6%\"!\f#");
        v239[1] = Notification.$("\ntm");
        Int2ObjectMap.put((int)((int)var0_3[8]), (Object)v239);
        v240 = GLFWConstants.KEYBOARD_MAP;
        v241 = new String[1];
        v241[0] = CommandProcessingSink.$("4$");
        Int2ObjectMap.put((int)((int)var0_3[35]), (Object)v241);
        v242 = GLFWConstants.KEYBOARD_MAP;
        v243 = new String[1];
        v243[0] = Notification.$("tqg");
        Int2ObjectMap.put((int)((int)var0_3[56]), (Object)v243);
        v244 = GLFWConstants.KEYBOARD_MAP;
        v245 = new String[1];
        v245[0] = CommandProcessingSink.$("&#5C");
        Int2ObjectMap.put((int)((int)var0_3[42]), (Object)v245);
        v246 = GLFWConstants.KEYBOARD_MAP;
        v247 = new String[1];
        v247[0] = Notification.$("vhlm");
        Int2ObjectMap.put((int)-1, (Object)v247);
        v248 = GLFWConstants.MOUSE_MAP;
        v249 = new String[2];
        v249[0] = CommandProcessingSink.$("@");
        v249[1] = Notification.$("fw");
        Int2ObjectMap.put((int)0, (Object)v249);
        v250 = GLFWConstants.MOUSE_MAP;
        v251 = new String[2];
        v251[0] = CommandProcessingSink.$("C");
        v251[1] = Notification.$("qdw");
        Int2ObjectMap.put((int)1, (Object)v251);
        v252 = GLFWConstants.MOUSE_MAP;
        v253 = new String[2];
        v253[0] = CommandProcessingSink.$("B");
        v253[1] = Notification.$("jgf");
        Int2ObjectMap.put((int)2, (Object)v253);
        v254 = GLFWConstants.MOUSE_MAP;
        v255 = new String[1];
        v255[0] = CommandProcessingSink.$("E");
        Int2ObjectMap.put((int)3, (Object)v255);
        v256 = GLFWConstants.MOUSE_MAP;
        v257 = new String[1];
        v257[0] = Notification.$("");
        Int2ObjectMap.put((int)4, (Object)v257);
        v258 = GLFWConstants.MOUSE_MAP;
        v259 = new String[1];
        v259[0] = CommandProcessingSink.$("G");
        Int2ObjectMap.put((int)5, (Object)v259);
        v260 = GLFWConstants.MOUSE_MAP;
        v261 = new String[1];
        v261[0] = Notification.$("");
        Int2ObjectMap.put((int)((int)var0_3[26]), (Object)v261);
        v262 = GLFWConstants.MOUSE_MAP;
        v263 = new String[1];
        v263[0] = CommandProcessingSink.$("I");
        Int2ObjectMap.put((int)((int)var0_3[75]), (Object)v263);
        v264 = GLFWConstants.GAMEPAD_MAP;
        v265 = new String[2];
        v265[0] = Notification.$("b");
        v265[1] = CommandProcessingSink.$("2>\"");
        Int2ObjectMap.put((int)0, (Object)v265);
        v266 = GLFWConstants.GAMEPAD_MAP;
        v267 = new String[2];
        v267[0] = Notification.$("a");
        v267[1] = CommandProcessingSink.$("\n824");
        Int2ObjectMap.put((int)1, (Object)v267);
        v268 = GLFWConstants.GAMEPAD_MAP;
        v269 = new String[2];
        v269[0] = Notification.$("{");
        v269[1] = CommandProcessingSink.$(" 04");
        Int2ObjectMap.put((int)2, (Object)v269);
        v270 = GLFWConstants.GAMEPAD_MAP;
        v271 = new String[2];
        v271[0] = Notification.$("z");
        v271[1] = CommandProcessingSink.$("# 064");
        Int2ObjectMap.put((int)3, (Object)v271);
        v272 = GLFWConstants.GAMEPAD_MAP;
        v273 = new String[2];
        v273[0] = Notification.$("oe\f|vsq");
        v273[1] = CommandProcessingSink.$("3");
        Int2ObjectMap.put((int)4, (Object)v273);
        v274 = GLFWConstants.GAMEPAD_MAP;
        v275 = new String[2];
        v275[0] = Notification.$("\njk\f|vsq");
        v275[1] = CommandProcessingSink.$("3");
        Int2ObjectMap.put((int)5, (Object)v275);
        v276 = GLFWConstants.GAMEPAD_MAP;
        v277 = new String[2];
        v277[0] = Notification.$("bh");
        v277[1] = CommandProcessingSink.$("44\n%");
        Int2ObjectMap.put((int)((int)var0_3[45]), (Object)v277);
        v278 = GLFWConstants.GAMEPAD_MAP;
        v279 = new String[2];
        v279[0] = Notification.$("p\fb\nw");
        v279[1] = CommandProcessingSink.$(">% >\"");
        Int2ObjectMap.put((int)((int)var0_3[31]), (Object)v279);
        v280 = GLFWConstants.GAMEPAD_MAP;
        v281 = new String[1];
        v281[0] = Notification.$("d\rjf");
        Int2ObjectMap.put((int)((int)var0_3[57]), (Object)v281);
        v282 = GLFWConstants.GAMEPAD_MAP;
        v283 = new String[2];
        v283[0] = CommandProcessingSink.$("4%%$3");
        v283[1] = Notification.$("wva");
        Int2ObjectMap.put((int)((int)var0_3[3]), (Object)v283);
        v284 = GLFWConstants.GAMEPAD_MAP;
        v285 = new String[2];
        v285[0] = CommandProcessingSink.$("# 6%%$3");
        v285[1] = Notification.$("\nwva");
        Int2ObjectMap.put((int)((int)var0_3[17]), (Object)v285);
        v286 = GLFWConstants.GAMEPAD_MAP;
        v287 = new String[2];
        v287[0] = CommandProcessingSink.$("50\r.!");
        v287[1] = Notification.$("g\bb|\rs");
        Int2ObjectMap.put((int)((int)var0_3[58]), (Object)v287);
        v288 = GLFWConstants.GAMEPAD_MAP;
        v289 = new String[2];
        v289[0] = CommandProcessingSink.$("\r!\b5# 6%");
        v289[1] = Notification.$("sgqdw");
        Int2ObjectMap.put((int)((int)var0_3[96]), (Object)v289);
        v290 = GLFWConstants.GAMEPAD_MAP;
        v291 = new String[2];
        v291[0] = CommandProcessingSink.$("50\r.\r>?");
        v291[1] = Notification.$("g\bb|lm");
        Int2ObjectMap.put((int)((int)var0_3[82]), (Object)v291);
        v292 = GLFWConstants.GAMEPAD_MAP;
        v293 = new String[2];
        v293[0] = CommandProcessingSink.$("50\r.4%");
        v293[1] = Notification.$("g\bb|fw");
        Int2ObjectMap.put((int)((int)var0_3[71]), (Object)v293);
        v294 = GLFWConstants.GAMEPAD_MAP;
        v295 = new String[2];
        v295[0] = CommandProcessingSink.$("4%)");
        v295[1] = Notification.$("{");
        Int2ObjectMap.put((int)0, (Object)v295);
        v296 = GLFWConstants.GAMEPAD_MAP;
        v297 = new String[2];
        v297[0] = CommandProcessingSink.$("4%(");
        v297[1] = Notification.$("z");
        Int2ObjectMap.put((int)1, (Object)v297);
        v298 = GLFWConstants.GAMEPAD_MAP;
        v299 = new String[2];
        v299[0] = CommandProcessingSink.$("# 6%)");
        v299[1] = Notification.$("\n{");
        Int2ObjectMap.put((int)2, (Object)v299);
        v300 = GLFWConstants.GAMEPAD_MAP;
        v301 = new String[2];
        v301[0] = CommandProcessingSink.$("# 6%(");
        v301[1] = Notification.$("\nz");
        Int2ObjectMap.put((int)3, (Object)v301);
        v302 = GLFWConstants.GAMEPAD_MAP;
        v303 = new String[2];
        v303[0] = CommandProcessingSink.$("4%%86\f#");
        v303[1] = Notification.$("w");
        Int2ObjectMap.put((int)4, (Object)v303);
        v304 = GLFWConstants.GAMEPAD_MAP;
        v305 = new String[2];
        v305[0] = CommandProcessingSink.$("# 6%%86\f#");
        v305[1] = Notification.$("\nw");
        Int2ObjectMap.put((int)5, (Object)v305);
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c2;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c2 = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c2 = (char)(c2 | (char)(n3 & 0x3F));
                cArray[n++] = c2;
                continue;
            }
            if (i >= n2 - 2) continue;
            c2 = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F));
            cArray[n++] = c2;
        }
        return new String(cArray, 0, n);
    }
}

