/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.event.stage;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Stage
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Stage ON;
    public static final /* enum */ Stage POST;
    public static final /* enum */ Stage ALL;
    private static final /* synthetic */ Stage[] method48;
    public static final /* enum */ Stage PRE;
    public static final /* enum */ Stage DEFAULT;
    private final int field251;
    private static Setting[] invoke108;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public int getId() {
        long l = a ^ 0xE73B94C15D1L;
        return this.field251;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static Stage[] values() {
        long l = a ^ 0xB93F28C93C0L;
        return (Stage[])method48.clone();
    }

    public static Stage valueOf(String string) {
        long l = a ^ 0x17C36338710CL;
        return (Stage)((Object)Stage.a("y", Stage.class, (Object)string, (long)3265662978368864546L, (long)l));
    }

    private static /* synthetic */ Stage[] string10() {
        long l = a ^ 0x43531946A695L;
        Stage[] stageArray = new Stage[5];
        stageArray[3 >> 2] = PRE;
        stageArray[5 >> 2] = ON;
        stageArray[2] = POST;
        stageArray[3] = ALL;
        stageArray[4] = DEFAULT;
        return stageArray;
    }

    private Stage(int n2) {
        int n3 = n2;
        Stage stage = this;
        stage.field251 = n3;
    }

    /*
     * Exception decompiling
     */
    public static Stage getStage(int var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 2[SWITCH]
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

    public static void field350(Setting[] settingArray) {
        invoke108 = settingArray;
    }

    public static Setting[] field272() {
        return invoke108;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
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
        if (c[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 28;
            case 1 -> 24;
            case 2 -> 50;
            case 3 -> 33;
            case 4 -> 35;
            case 5 -> 21;
            case 6 -> 40;
            case 7 -> 16;
            case 8 -> 8;
            case 9 -> 63;
            case 10 -> 58;
            case 11 -> 30;
            case 12 -> 46;
            case 13 -> 42;
            case 14 -> 44;
            case 15 -> 60;
            case 16 -> 7;
            case 17 -> 38;
            case 18 -> 57;
            case 19 -> 52;
            case 20 -> 59;
            case 21 -> 26;
            case 22 -> 45;
            case 23 -> 15;
            case 24 -> 20;
            case 25 -> 51;
            case 26 -> 31;
            case 27 -> 6;
            case 28 -> 25;
            case 29 -> 47;
            case 30 -> 32;
            case 31 -> 41;
            case 32 -> 43;
            case 33 -> 17;
            case 34 -> 18;
            case 35 -> 39;
            case 36 -> 27;
            case 37 -> 62;
            case 38 -> 5;
            case 39 -> 54;
            case 40 -> 19;
            case 41 -> 36;
            case 42 -> 29;
            case 43 -> 11;
            case 44 -> 37;
            case 45 -> 61;
            case 46 -> 2;
            case 47 -> 14;
            case 48 -> 23;
            case 49 -> 22;
            case 50 -> 9;
            case 51 -> 4;
            case 52 -> 0;
            case 53 -> 48;
            case 54 -> 56;
            case 55 -> 1;
            case 56 -> 34;
            case 57 -> 3;
            case 58 -> 12;
            case 59 -> 13;
            case 60 -> 10;
            case 61 -> 53;
            case 62 -> 55;
            default -> 49;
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
        Stage.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "HTx-\u0006\u0017TNzq\u001c\u0003DM1`\u001b\u0010B\bzu\u0011\fS\blw\u0015\u0005B\bLw\u0015\u0005B";
        objectArray[1] = "d]f\u0004\rLd]qX\u0001C~\u0016qF\u0001Vyg#\u001fQ";
        objectArray[2] = "bGE\u000b,g~]GW6sn^\fF2{h[V\u000b7\u007f}Y\fW;|iPP\u000b\u057f";
        objectArray[3] = "\u0018HkqrT\u0013Gz>\u000fL\u0000@sw";
        objectArray[4] = "\u00159.\u0012-\u0010<\u00002\b/L&\u0014\"\u000bd]!\u0007$N9[:\u0001(\u000e-\u0010\u001d\u00105\u0014#P)N";
        objectArray[5] = Void.TYPE;
        Stage.c[5] = "java/lang/Void";
        objectArray[6] = "\u00036\u0007\fFB\u001f,\u0005P\\V\u000f/NA[E\tj\u000eM@^\n-\u0003C@^\u0003*NVMG\tj.M@^\n-\u0003C@^\u0003*";
        objectArray[7] = "\\\u0004p!\u0013\u0014u=l;\u0011Ho)|8ZYh:z}\u0011Lb&k}\u0007Nf/z}'Nf/zh";
        objectArray[8] = "\u0011Q$v_r8h8l].\"|(o\u0016?%o.*K9>i\"j_r\u0019x?pQ2-&";
        objectArray[9] = "V(,}\r7]'=2f5I$";
        objectArray[10] = "\u001e\u0019N,y1\u0015\u0016_c\u00141\u0015\u000bK";
        objectArray[11] = "\u000fB^((\u0006&{B2*Z<oR1aK;|Tt*^1`Et<\\5iTt\u001c\\5iTa";
        objectArray[12] = Integer.TYPE;
        Stage.c[12] = "java/lang/Integer";
        objectArray[13] = "EEx\u001d|\u001dNJiR\u001d\u0013EAm\b";
        objectArray[14] = ";X8kx./R`\u0007ZJ\u0019#l|9|.\u001dxva";
        objectArray[15] = "\u001aaT\u0018;j\u0018#K\fQ\u01b7# \\\n3gSsN[.[\u0019sZ\u0007m+Ja\u000b\u001aQ";
        objectArray[16] = ">UE\u0011\u0015f*_\u001d}(\u001eQA\u0005F\u0003\"oU\u000f\u001e";
        objectArray[17] = ".1Y\n\u0016-:;\u0001f%W\u0005J\r\u001dW\u007f;t\u0019\u0017\u000f";
        objectArray[18] = "98:\u0000~J-2bl\u0236tf |\fh\u001b&8n\u0016";
        objectArray[19] = "Y4Hy\u0003}M>\u0010\u0015\u0010C\u000fq\u001aw\b!Jq\f\u007fyz\b&\u0011d\u001b?\b0\u0019\u0015";
        objectArray[20] = "i_-F[\u0006}Uu*\u045289Xp\u0013QS;Y-Q";
        objectArray[21] = "\"(!v)E6\"y\u001a\u03cf{p!%#.\u0005-ob{S@28*x1\u0019|.`\u001a";
        objectArray[22] = "\u001eKtS/\u0001\u0018\\kU\u0013Q\"\u001dlBqARN~\u0013l}\u0018NjO/\rK\\;R\u0013";
        objectArray[23] = "&\\]\u0002A|\u007fK\bH/3qH\u001c^h#\u0018\u0013\u000e\u000fU hE\u0011P\u001fM\"E\u000eQ\u0013=qW_L/sh\u0010P]\u001e*\u007fE\u001a3";
        objectArray[24] = "\u0011'~46T\u0005-&X\u0000'0\u0015\u0018\u001c\u0010j\u0011'~46T\u0005-&";
        objectArray[25] = "\rVm\u0003\u0007\u0002\u0019\\5o\u008c<]Q0V\rW_Pm\u0014}";
        objectArray[26] = "5Q\u0004$v\t![\\HTp\u0001v?'w\f6P\u00013}T";
        Object[] objectArray2 = objectArray;
        objectArray[27] = "5z8x\\R!p`\u0014\u027blgs<-[\u0012:={u&";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Stage.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Stage.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Stage.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Stage.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Stage.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Stage.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Stage.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Stage.a(clazz3, string2, clazz2)) != null) {
                    Stage.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Stage.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Stage.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Stage.b(944364916998046L, 0L);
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
        Method method = Stage.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Stage.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Stage.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = c[n];
                int n3 = string2.indexOf(8);
                clazz3 = Stage.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Stage.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Stage.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Stage.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Stage.b(944364916998046L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Stage.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Stage.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Stage.b(944364916998046L, 0L);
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
            if (c == '\u00cc' || c == '\u00c5' || c == '\u00d3' || c == '\u00f3') {
                field = Stage.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cc' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c5' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Stage.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'z' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'y' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Stage.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/event/stage/Stage" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Stage.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

