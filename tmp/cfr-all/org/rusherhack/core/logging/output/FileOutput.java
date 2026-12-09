/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.logging.output;

import java.io.File;
import java.nio.file.Path;
import java.security.Key;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.render.ɭ;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.notification.type.Notification;

public class FileOutput
implements ILog {
    public static final SimpleDateFormat DATE_FORMAT;
    private File ӱ;
    private static String Č;
    private static final long b;
    private static final Map i;
    private static final long j;

    public FileOutput(Path object) {
        FileOutput fileOutput = object2;
        Object object2 = object;
        Object object3 = object = fileOutput;
        object();
        Object var8_2 = null;
        ((FileOutput)object).ӱ = var8_2;
        FileOutput.Ѷ((Path)object2);
    }

    @Override
    public void debug(String object) {
        FileOutput fileOutput = object2;
        Object object2 = object;
        Object object3 = object = fileOutput;
        Object object4 = object2;
        FileOutput.ɵ(ɭ.ȭ("[U]EX"), (String)object4);
    }

    @Override
    public void error(String object) {
        FileOutput fileOutput = object2;
        Object object2 = object;
        Object object3 = object = fileOutput;
        Object object4 = object2;
        FileOutput.ɵ(Notification.$("f\nqq"), (String)object4);
    }

    /*
     * Exception decompiling
     */
    private void ɵ(String var1, String var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl100 : ASTORE_2 - null : trying to set 5 previously set to 6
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

    public SimpleDateFormat getTimestampFormat() {
        return DATE_FORMAT;
    }

    @Override
    public void info(String object) {
        FileOutput fileOutput = object2;
        Object object2 = object;
        Object object3 = object = fileOutput;
        Object object4 = object2;
        FileOutput.ɵ(Notification.$("ml"), (String)object4);
    }

    public FileOutput(File object) {
        Object object2;
        FileOutput fileOutput = object3;
        Object object3 = object;
        Object object4 = object = fileOutput;
        object();
        Object var9_2 = null;
        ((FileOutput)object4).ӱ = var9_2;
        ((FileOutput)object4).ӱ = object2 = object3;
        String string = FileOutput.Ì();
    }

    @Override
    public void warn(String object) {
        FileOutput fileOutput = object2;
        Object object2 = object;
        object = fileOutput;
        String string = FileOutput.Ì();
        Object object3 = object2;
        FileOutput.ɵ(ɭ.ȭ("G^BQ"), (String)object3);
        Object object4 = object;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        b = 78276600776504L;
        long l = b ^ 0x71EE99722D0L;
        i = new HashMap(13);
        FileOutput.Ϯ(null);
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 931275121654256357L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                j = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                DATE_FORMAT = new SimpleDateFormat(ɭ.ȭ("fifi2]R={t?XW*r}%cl"));
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    /*
     * Exception decompiling
     */
    private void Ѷ(Path var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl138 : ILOAD_1 - null : trying to set 16 previously set to 10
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

    public static void Ϯ(String string) {
        Č = string;
    }

    public static String Ì() {
        return Č;
    }

    private static Exception a(Exception exception) {
        return exception;
    }

    private static String b(byte[] byArray) {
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

