/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.logging;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.ILogger;

public abstract class Logger
implements ILogger {
    public final List<ILog> outputs;
    private final String ț;
    private final ILogger Ͽ;
    private static String[] Ν;
    private static final Map i;

    @Override
    public ILogger getParent() {
        return this.Ͽ;
    }

    private static /* synthetic */ void lambda$error$2(String object, ILog object2) {
        String string = object;
        object = object2;
        object2 = string;
        Object object3 = object;
        ILog.error((String)object2);
    }

    @Override
    public void info(String object) {
        String[] stringArray = Logger.Б();
        Logger logger = object2;
        Object object2 = object;
        object = logger;
        if (((Logger)object).Ͽ != null) {
            ILogger iLogger = ((Logger)object).Ͽ;
            String string = PlayerInput.$("fPN(PN");
            Object[] objectArray = new Object[2];
            (3 ^ 3)[object] = Logger.getName();
            objectArray[5 >> 2] = object2;
            Object[] objectArray2 = objectArray;
            ILog.info(String.format((String)objectArray, objectArray2));
            return;
        }
        List<ILog> list = ((Logger)object).outputs;
        List.forEach(arg_0 -> Logger.lambda$wrap$0((String)object2, arg_0));
    }

    /*
     * Exception decompiling
     */
    public Logger(String var1, ILogger var2, Path var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl32 : RETURN - null : trying to set 0 previously set to 1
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

    @Deprecated
    public void log(String object) {
        Logger logger = object2;
        Object object2 = object;
        object = logger;
    }

    @Override
    public void debug(String object) {
        String[] stringArray = Logger.Б();
        Logger logger = object2;
        Object object2 = object;
        object = logger;
        if (((Logger)object).Ͽ != null) {
            ILogger iLogger = ((Logger)object).Ͽ;
            String string = WindowContentHandlerBase.$("!`\tZ`\t");
            Object[] objectArray = new Object[2];
            (3 & 4)[object] = Logger.getName();
            objectArray[2 ^ 3] = object2;
            Object[] objectArray2 = objectArray;
            ILog.debug(String.format((String)objectArray, objectArray2));
            return;
        }
        List<ILog> list = ((Logger)object).outputs;
        List.forEach(arg_0 -> Logger.lambda$wrap$1((String)object2, arg_0));
    }

    @Override
    public void warn(String object) {
        Logger logger = object2;
        Object object2 = object;
        object = logger;
        if (((Logger)object).Ͽ != null) {
            ILogger iLogger = ((Logger)object).Ͽ;
            String string = WindowContentHandlerBase.$("!`\tZ`\t");
            Object[] objectArray = new Object[2];
            (5 >> 3)[object] = Logger.getName();
            objectArray[5 >> 2] = object2;
            Object[] objectArray2 = objectArray;
            ILog.warn(String.format((String)objectArray, objectArray2));
            return;
        }
        List<ILog> list = ((Logger)object).outputs;
        List.forEach(arg_0 -> Logger.lambda$wrap$2((String)object2, arg_0));
    }

    public Logger(String object) {
        Logger logger = object2;
        Object object2 = object;
        object = logger;
        ((Logger)object)((String)object2, (Path)null);
    }

    private static /* synthetic */ void lambda$info$0(String object, ILog object2) {
        String string = object;
        object = object2;
        object2 = string;
        Object object3 = object;
        ILog.info((String)object2);
    }

    @Override
    public String getName() {
        return this.ț;
    }

    @Override
    public void error(String object) {
        String[] stringArray = Logger.Б();
        Logger logger = object2;
        Object object2 = object;
        object = logger;
        if (((Logger)object).Ͽ != null) {
            ILogger iLogger = ((Logger)object).Ͽ;
            String string = PlayerInput.$("fPN(PN");
            Object[] objectArray = new Object[2];
            (3 ^ 3)[object] = Logger.getName();
            objectArray[3 >> 1] = object2;
            Object[] objectArray2 = objectArray;
            ILog.error(String.format((String)objectArray, objectArray2));
            return;
        }
        List<ILog> list = ((Logger)object).outputs;
        List.forEach(arg_0 -> Logger.lambda$wrap$3((String)object2, arg_0));
    }

    private static /* synthetic */ void lambda$warn$1(String object, ILog object2) {
        String string = object;
        object = object2;
        object2 = string;
        Object object3 = object;
        ILog.warn((String)object2);
    }

    public Logger(String string, ILogger iLogger) {
        Logger logger = iLogger2;
        ILogger iLogger2 = iLogger;
        iLogger = logger;
        super(string, iLogger2, null);
    }

    public Logger(String string, Path object) {
        Logger logger = object2;
        Object object2 = object;
        object = logger;
        ((Logger)object)(string, null, (Path)object2);
    }

    private static /* synthetic */ void lambda$debug$3(String object, ILog object2) {
        String string = object;
        object = object2;
        object2 = string;
        Object object3 = object;
        ILog.debug((String)object2);
    }

    public static void յ(String[] stringArray) {
        Ν = stringArray;
    }

    public static String[] Б() {
        return Ν;
    }

    static {
        i = new HashMap(13);
        Logger.յ(new String[4]);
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

    private static /* synthetic */ void lambda$wrap$0(String string, Object object) {
        Logger.lambda$info$0(string, (ILog)object);
    }

    private static /* synthetic */ void lambda$wrap$1(String string, Object object) {
        Logger.lambda$debug$3(string, (ILog)object);
    }

    private static /* synthetic */ void lambda$wrap$2(String string, Object object) {
        Logger.lambda$warn$1(string, (ILog)object);
    }

    private static /* synthetic */ void lambda$wrap$3(String string, Object object) {
        Logger.lambda$error$2(string, (ILog)object);
    }
}

