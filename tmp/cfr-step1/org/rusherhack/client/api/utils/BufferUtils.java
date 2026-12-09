/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.system.MemoryUtil
 *  org.lwjgl.system.MemoryUtil$MemoryAllocator
 */
package org.rusherhack.client.api.utils;

import java.io.File;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.lwjgl.system.MemoryUtil;
import org.rusherhack.client.api.utils.ItemUtils;

public final class BufferUtils {
    public static final MemoryUtil.MemoryAllocator ALLOCATOR;
    private static final long a;
    private static final long e;

    public static ByteBuffer resize(ByteBuffer byteBuffer, int n) {
        String string = ItemUtils.ү();
        int n2 = n;
        ByteBuffer byteBuffer2 = byteBuffer;
        MemoryUtil.MemoryAllocator memoryAllocator = ALLOCATOR;
        long l = MemoryUtil.MemoryAllocator.realloc((long)MemoryUtil.memAddress0((Buffer)byteBuffer2), (long)n2);
        if (l == 0L) {
            OutOfMemoryError outOfMemoryError;
            OutOfMemoryError outOfMemoryError2 = outOfMemoryError;
            ((OutOfMemoryError)((Object)byteBuffer2))("Failed to resize buffer from " + ByteBuffer.capacity() + " bytes to " + n2 + " bytes");
            throw outOfMemoryError;
        }
        return MemoryUtil.memByteBuffer((long)l, (int)n2);
    }

    public static ByteBuffer resourceToByteBuffer(ClassLoader object, String object2) {
        ClassLoader classLoader = object;
        object = object2;
        Object object3 = object2 = classLoader;
        return BufferUtils.inputStreamToByteBuffer(ClassLoader.getResourceAsStream((String)object));
    }

    public static ByteBuffer fileToByteBuffer(File file) {
        File file2 = file;
        OpenOption[] openOptionArray = new OpenOption[5 >> 3];
        return BufferUtils.inputStreamToByteBuffer(Files.newInputStream(File.toPath(), openOptionArray));
    }

    /*
     * Exception decompiling
     */
    public static ByteBuffer inputStreamToByteBuffer(InputStream var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl14.1 : ALOAD_0 - null : trying to set 2 previously set to 0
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

    public static ByteBuffer create(int n) {
        String string = ItemUtils.ү();
        MemoryUtil.MemoryAllocator memoryAllocator = ALLOCATOR;
        long l = MemoryUtil.MemoryAllocator.malloc((long)n);
        if (l == 0L) {
            throw new OutOfMemoryError("Failed to allocate " + n + " bytes");
        }
        return MemoryUtil.memByteBuffer((long)l, (int)n);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = 122082851700415L;
        long l = a ^ 0x5986FA40C73EL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -6862442268621467003L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                e = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                ALLOCATOR = MemoryUtil.getAllocator((boolean)(5 >> 3));
                return;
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

