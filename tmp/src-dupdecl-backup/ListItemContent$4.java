/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client.impl;

import java.io.File;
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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.impl.ResizeableWindowImpl3;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ResizeableWindowImpl6;
import org.rusherhack.local.LocalAccess;

public final class ListItemContent$4
extends ListItemContent {
    public final /* synthetic */ ResizeableWindowImpl6 field135;
    private final File invoke4;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map f;
    private static final Object[] j;
    private static final String[] k;

    public boolean string123() {
        long l = c ^ 0x7396B2C33EFBL;
        return this.invoke129().equalsIgnoreCase(RusherhackImpl49.field381.invoke26().field452());
    }

    public ListItemContent$4(ResizeableWindowImpl6 c_D41B8A, Window window, File object) {
        long l = c ^ 0x113F675276C8L;
        ListItemContent$4 c_6D58C2 = object2;
        Object object2 = object;
        object = c_6D58C2;
        ((ListItemContent$4)object).field135 = c_D41B8A;
        ((ListItemContent$4)object).invoke4 = object2;
    }

    public String invoke129() {
        long l = c ^ 0x1EFBB518BFDCL;
        long unused0 = 0x592B981C654A0CB2L ^ l;
        return this.invoke4.getName().replace(".json", "");
    }

    @Override
    public void onDoubleClick() {
        long l = c ^ 0x502101C2C567L;
        ListItemContent$4 c_6D58C2 = callSite;
        CallSite callSite = ListItemContent$4.d("\u00cc", (Object)c_6D58C2, (long)-4548901374426080220L, (long)l);
        ListItemContent$4.d("\u00cc", (Object)ListItemContent$4.d("\u00cc", (Object)ListItemContent$4.d("Z", (long)-4552648716353789084L, (long)l), (long)-4552865608587414154L, (long)l), (Object)callSite, (3 & 5) != 0, (long)-4552979908072783874L, (long)l);
    }

    @Override
    public String getAsString(ListView$Column object) {
        long l = c ^ 0xB2AA6D4918BL;
        ListItemContent$4 c_6D58C2 = object2;
        Object object2 = object;
        object = c_6D58C2;
        try {
            if (object2 == ((ListItemContent$4)object).field135.field606) {
                return ((ListItemContent$4)object).invoke129();
            }
        }
        catch (class_151 class_1512) {
            throw ListItemContent$4.b(class_1512);
        }
        long unused0 = 0x7B7D3BE3AE6203D5L ^ l;
        return "null";
    }

    @Override
    @Nullable
    public List<ContextAction> getContextMenu() {
        block5: {
            long l = c ^ 0x737FA513BC51L;
            ListItemContent$4 c_6D58C2 = arrayList;
            ArrayList arrayList = new ArrayList();
            boolean bl = ResizeableWindowImpl3.invoke15();
            long unused0 = 0x14B51F641331ED37L ^ l;
            arrayList.add(new ContextAction("Load", () -> {
                long l = c ^ 0x3DF484C57D61L;
                ListItemContent$4 c_6D58C2 = callSite;
                CallSite callSite = ListItemContent$4.d("\u00cc", (Object)c_6D58C2, (long)8708100861501088802L, (long)l);
                ListItemContent$4.d("\u00cc", (Object)ListItemContent$4.d("\u00cc", (Object)ListItemContent$4.d("Z", (long)8707661262900665186L, (long)l), (long)8707310810068307312L, (long)l), (Object)callSite, (3 & 5) != 0, (long)8707425316208052216L, (long)l);
            }));
            boolean bl2 = bl;
            try {
                boolean bl3;
                try {
                    bl3 = c_6D58C2.string123();
                    if (!bl2 && !bl3) {
                    }
                    break block5;
                }
                catch (class_151 class_1512) {
                    throw ListItemContent$4.b(class_1512);
                }
                long unused1 = 0x6FA29E79F4D39B42L ^ l;
                bl3 = arrayList.add(new ContextAction("Delete", () -> {
                    long l = c ^ 0x5597EFB94ED6L;
                    this.invoke4.delete();
                    this.field135.field472();
                }));
            }
            catch (class_151 class_1513) {
                throw ListItemContent$4.b(class_1513);
            }
        }
        return arrayList;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 b(class_151 class_1512) {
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x402C;
        if (e[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ListItemContent$4", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = d[n2].getBytes("ISO-8859-1");
            ListItemContent$4.e[n2] = ListItemContent$4.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ListItemContent$4.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ListItemContent$4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (k[n3] != null) {
            return n3;
        }
        Object object = j[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 22;
            case 1 -> 8;
            case 2 -> 3;
            case 3 -> 52;
            case 4 -> 53;
            case 5 -> 30;
            case 6 -> 61;
            case 7 -> 1;
            case 8 -> 31;
            case 9 -> 21;
            case 10 -> 27;
            case 11 -> 59;
            case 12 -> 36;
            case 13 -> 9;
            case 14 -> 4;
            case 15 -> 25;
            case 16 -> 6;
            case 17 -> 50;
            case 18 -> 35;
            case 19 -> 55;
            case 20 -> 12;
            case 21 -> 33;
            case 22 -> 41;
            case 23 -> 44;
            case 24 -> 39;
            case 25 -> 47;
            case 26 -> 7;
            case 27 -> 5;
            case 28 -> 20;
            case 29 -> 37;
            case 30 -> 49;
            case 31 -> 29;
            case 32 -> 28;
            case 33 -> 58;
            case 34 -> 45;
            case 35 -> 40;
            case 36 -> 15;
            case 37 -> 13;
            case 38 -> 54;
            case 39 -> 16;
            case 40 -> 11;
            case 41 -> 14;
            case 42 -> 43;
            case 43 -> 38;
            case 44 -> 46;
            case 45 -> 18;
            case 46 -> 26;
            case 47 -> 62;
            case 48 -> 19;
            case 49 -> 56;
            case 50 -> 24;
            case 51 -> 32;
            case 52 -> 63;
            case 53 -> 10;
            case 54 -> 57;
            case 55 -> 17;
            case 56 -> 48;
            case 57 -> 0;
            case 58 -> 23;
            case 59 -> 34;
            case 60 -> 2;
            case 61 -> 42;
            case 62 -> 51;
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
        ListItemContent$4.k[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = j;
        j[0] = "~hyP\u000f\u0007{'IXM\u000b";
        objectArray[1] = "-V\u007f#`|&Ynl\u001dd5^g%";
        objectArray[2] = "?\fTlfV#\u0016V0|B3\u0015\u001d!xJ5\u0010GluS9PF6}O#P\\ ~F3\n@lDO1\u0007V0]M \u000bG";
        objectArray[3] = "+\u000b=kAE \u0004,$,A \u0018\u0018o\u001e\\$\u0004(o";
        objectArray[4] = " bUi)/<xW53;,{\u001c$73*~Fi27?|\u001c\u04cb";
        objectArray[5] = Boolean.TYPE;
        ListItemContent$4.k[5] = "java/lang/Boolean";
        objectArray[6] = "J\u0013<}~\u000bV\t>!d\u001fF\nu0`\u0017@\u000f/}\u0453";
        objectArray[7] = "RgOL\u0014\\N}M\u0010\u000eH^~\u0006\u0001\n@X{\\L\u000fDMy\u0006\u02e3";
        objectArray[8] = "\\?{LS\u0015@%y\u0010I\u0001P&2\u0001M\tV#hLH\rC!2\u0427";
        objectArray[9] = "p<\u001cp\u001c(l&\u001e,\u0006<|%U=\u00024z \u000fp\u000f-v`\u000e7@*v \u001f1\u0019si'\u001e)@\u0011v=\u000f\b\u00078h";
        objectArray[10] = Void.TYPE;
        ListItemContent$4.k[10] = "java/lang/Void";
        objectArray[11] = "\u0003r\u0011)M\u0012\u001dz\u000bf/\u000e\u001ag";
        objectArray[12] = " 5W\u0006D,+:FI%\" 1B\u0013";
        objectArray[13] = "S8\u001c\u001d(;O\"\u001eA2/_!UP6'Y$\u000f\u001d;>Ud\u001dV;:I8\u001e\u001d9!Q'\u001a]>`]8\u001c\u001d\u0013:Y')V<+N/\u0015P?";
        objectArray[14] = "PfD,|'L|Fpf3\\\u007f\rab;ZzW,g?Ox\r\u03d1";
        objectArray[15] = "s\u0007||\u0012}s\u0007k \u001eriLk>\u001egn=9gN";
        objectArray[16] = "b\u0005f\fH\u001d~\u001fdPR\tn\u001c/AV\u0001h\u0019u\f[\u0018dYtK\u0014\u001fd\u0019eMMF{\u001edU\u0014$d\u0004utS\rzSBMV\u001d`\u0019";
        objectArray[17] = "p\u0010DmU24\\Hl-\u04d1K\u001bGx\\3&MMqTH";
        objectArray[18] = "3LEcyw.GI\fd|#1Lif\u0011f\u001c\u0015k1oe\u0019\u001f=\u000b";
        objectArray[19] = "\u0006yQgY0Dx\u0006a6\u0455;;_<\nb\u0007{\u001bpR\t";
        objectArray[20] = "\u000f3VF\n8\\|H\b5*So4\u0006V.\u000ehLTY!N\u0003\u000fSY2DnYYP:?";
        objectArray[21] = "9\u0018%J\u0015lb\\8\u0007n2\u0000^.G\t$~]+M_\u001e9\fu\u0010T`:\t\u007fFn";
        objectArray[22] = "w8`!H\u001ft=jwr\f7.9\"\t !57<\u001f*'(=FK\n~4j8H\u000ftbP}\u0017\r?(=+\u001d\u00047S";
        objectArray[23] = "JBy;yx\u000e\u000eu:\u0001\u0178qObsgmH\rc$a";
        objectArray[24] = "BG\u001ch&\"AB\u0016>\u001c&\u0016THfw1{\u0016Vvda\u0003N\u0017k%\\AVUw!$\u0019\u0017H6\u001ce\u0010\u001cK5bf\u0015\u0016\u001d\u000f";
        objectArray[25] = "[WGnN7[\u0007F#twjW\u0016#\u0013a\u0014T\u0013)E[S\u0005MtN%P\u0000G\"t";
        objectArray[26] = "JS6\u001d\t8\u001aJ4\u0000l\u01f8w\n&S\u000b<\t\t#Y]\u0006LV!\u0012\u0017k\u001a\\(\u001al9H\u000eq\bPy\fB)c";
        objectArray[27] = "k(\u001b\u0017^\u001942AB$\u010bWhJRZ\fi8SPGi";
        objectArray[28] = "\u0010\t%\u0018\u000f*\r\u0002)w\u0011!\u0018_9\u001a}w\u0019^4\f\u0010!\u0013W<w";
        objectArray[29] = "HZoO0\u0012\f\u0016cNH\u00b5s\u00062V'\u001a\u0015\u001b9Z";
        objectArray[30] = "\r0!\u001cH]R*{I2\u03e51qm\u0013\fWA.wIY";
        objectArray[31] = "\\qAme2\u001ep\u0016k\n\u047ca2\u0014wvd\u000f|Jna";
        objectArray[32] = "xYTJ\u00170t\u0018\b\u0014r\u014a\u0011]UH\u0003 |\u000b_A\u000b[";
        objectArray[33] = "v>x%s%2rt$\u000b5Mg|?l%2~!1`_$l};q =1s7\u000b";
        objectArray[34] = "\u00046\u001d\u0007\u0012kF7J\u0001}\u05199!\u0017\u0000\r>\u0004w@\u0011\u0014";
        objectArray[35] = "pv\b|i\u000b o\na\f\u0412M/\u00182k\u000f3,\u001d8=5";
        Object[] objectArray2 = objectArray;
        objectArray[36] = "\u0004\u0006:#T/@J6\",\u0543?\u000f7jKoA\f2`\u001dU";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListItemContent$4.i(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                ListItemContent$4.j[n] = clazz = Class.forName(k[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field e(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field f(Class clazz, String string, Class clazz2) {
        Field field = ListItemContent$4.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListItemContent$4.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = ListItemContent$4.i(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = ListItemContent$4.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListItemContent$4.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListItemContent$4.e(clazz3, string2, clazz2)) != null) {
                    ListItemContent$4.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListItemContent$4.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListItemContent$4.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListItemContent$4.j(870019309323358L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method e(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method f(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ListItemContent$4.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListItemContent$4.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = ListItemContent$4.i(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = k[n];
                int n3 = string2.indexOf(8);
                clazz3 = ListItemContent$4.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListItemContent$4.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListItemContent$4.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListItemContent$4.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListItemContent$4.j(870019309323358L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListItemContent$4.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListItemContent$4.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListItemContent$4.j(870019309323358L, 0L);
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

    private static MethodHandle c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e4' || c == '\u00fd' || c == 'Z' || c == '\u00da') {
                field = ListItemContent$4.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fd' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'Z' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListItemContent$4.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'g' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListItemContent$4.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ListItemContent$4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListItemContent$4.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ListItemContent$4.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}

