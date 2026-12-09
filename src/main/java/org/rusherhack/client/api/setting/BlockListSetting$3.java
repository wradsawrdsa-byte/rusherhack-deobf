/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.setting;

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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_124;
import net.minecraft.class_151;
import net.minecraft.class_2248;
import net.minecraft.class_2561;
import net.minecraft.class_2568;
import net.minecraft.class_2583;
import net.minecraft.class_4970;
import net.minecraft.class_5250;
import org.rusherhack.client.api.setting.BlockListSetting;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.local.LocalAccess;

public final class BlockListSetting$3
extends AbstractCommand {
    public final /* synthetic */ BlockListSetting this$0;
    private static final long a = RusherhackImpl47.a(3397299386680805408L, -5912828721976175942L, MethodHandles.lookup().lookupClass()).a(10608152286429L);
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] g;
    private static final String[] h;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @CommandExecutor
    private class_2561 invoke4() {
        int n;
        long l = a ^ 0x2D954E65DE4CL;
        BlockListSetting$3 blockListSetting$3 = object;
        long unused0 = 0x4F1F9BBF13E20AF8L ^ l;
        class_5250 class_52502 = class_2561.method_43470("i4");
        ArrayList arrayList = new ArrayList(blockListSetting$3.this$0.getList());
        arrayList.sort(Comparator.comparing(blockListSetting$3.this$0::getElementDisplayName));
        long unused1 = 0xA92910174686133L ^ l;
        Object[] objectArray = new Object[2];
        objectArray[2 & 5] = blockListSetting$3.this$0.getDisplayString();
        objectArray[2 ^ 3] = arrayList.size();
        class_5250 class_52503 = class_2561.method_43470((String)((Object)BlockListSetting$3.b("Z", "%s {%s}: ", (Object)objectArray, (long)-3253816848318797741L, (long)l)));
        int n2 = n = 5 >> 3;
        while (n2 < arrayList.size()) {
            Object object = (class_2248)arrayList.get(n);
            try {
                if (n != 0) {
                    class_52503.method_10852(class_52502);
                }
            }
            catch (class_151 class_1512) {
                throw BlockListSetting$3.a(class_1512);
            }
            Object object2 = new class_2568.class_10613(class_2561.method_43470(((class_4970)object).method_63499()));
            object2 = class_2583.field_24360.method_10949((class_2568)object2).method_10977(class_124.field_1060);
            object = class_2561.method_43470(blockListSetting$3.this$0.getElementDisplayName((class_2248)object)).method_27696((class_2583)object2);
            class_52503.method_10852((class_2561)object);
            n2 = ++n;
        }
        return class_52503;
    }

    public BlockListSetting$3(BlockListSetting blockListSetting, AbstractCommand abstractCommand, String string, String object) {
        BlockListSetting$3 blockListSetting$3 = object2;
        Object object2 = object;
        object = blockListSetting$3;
        ((BlockListSetting$3)object).this$0 = blockListSetting;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        g = new Object[43];
        h = new String[43];
        BlockListSetting$3.a();
        d = new HashMap(13);
        long l = a ^ 0x15F0EF5E9ECAL;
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
        String[] stringArray = new String[2];
        int n = 0;
        String string = "\u000eG\u00c9\u00a1\u008c\u00a9\u008d\u00bb\u00fdB\f\u00a7\u0081e\u00ad\u0086\u0018\u00c3\r\u0000?\u009c\u00c5\u0001\u0007\u00f2\u0015R\u00d6\u00db\u00b3\u00a1FR\u00c2\u00c8\u00a7\u00d5a\u00bb.";
        int n2 = "\u000eG\u00c9\u00a1\u008c\u00a9\u008d\u00bb\u00fdB\f\u00a7\u0081e\u00ad\u0086\u0018\u00c3\r\u0000?\u009c\u00c5\u0001\u0007\u00f2\u0015R\u00d6\u00db\u00b3\u00a1FR\u00c2\u00c8\u00a7\u00d5a\u00bb.".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = BlockListSetting$3.b(byArray3).intern();
            if ((n4 += n3) >= n2) {
                b = stringArray;
                c = new String[2];
                break;
            }
            n3 = string.charAt(n4);
        }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5B53;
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
                throw new RuntimeException("org/rusherhack/client/api/setting/BlockListSetting$3", exception);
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
            BlockListSetting$3.c[n2] = BlockListSetting$3.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BlockListSetting$3.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/api/setting/BlockListSetting$3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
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
            case 0 -> 40;
            case 1 -> 0;
            case 2 -> 33;
            case 3 -> 14;
            case 4 -> 36;
            case 5 -> 3;
            case 6 -> 44;
            case 7 -> 32;
            case 8 -> 9;
            case 9 -> 55;
            case 10 -> 34;
            case 11 -> 52;
            case 12 -> 25;
            case 13 -> 41;
            case 14 -> 62;
            case 15 -> 61;
            case 16 -> 37;
            case 17 -> 35;
            case 18 -> 49;
            case 19 -> 15;
            case 20 -> 16;
            case 21 -> 13;
            case 22 -> 38;
            case 23 -> 50;
            case 24 -> 42;
            case 25 -> 46;
            case 26 -> 43;
            case 27 -> 31;
            case 28 -> 24;
            case 29 -> 11;
            case 30 -> 48;
            case 31 -> 23;
            case 32 -> 29;
            case 33 -> 22;
            case 34 -> 27;
            case 35 -> 45;
            case 36 -> 26;
            case 37 -> 2;
            case 38 -> 63;
            case 39 -> 28;
            case 40 -> 4;
            case 41 -> 21;
            case 42 -> 30;
            case 43 -> 18;
            case 44 -> 47;
            case 45 -> 53;
            case 46 -> 5;
            case 47 -> 7;
            case 48 -> 58;
            case 49 -> 54;
            case 50 -> 6;
            case 51 -> 39;
            case 52 -> 57;
            case 53 -> 56;
            case 54 -> 20;
            case 55 -> 10;
            case 56 -> 12;
            case 57 -> 51;
            case 58 -> 8;
            case 59 -> 1;
            case 60 -> 17;
            case 61 -> 59;
            case 62 -> 19;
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
        BlockListSetting$3.h[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = g;
        g[0] = "oyX9(royOe$}u2O{$hrC\u001e\"}(";
        objectArray[1] = "%\u001d%fpW%\u001d2:|X?V2$|M8'`z)";
        objectArray[2] = "\u0006[k\u007f\u0002(\u0006[|#\u000e'\u001c\u0010|=\u000e2\u001ba-dYy";
        objectArray[3] = "sA6sJ6xN'<-4mE'w\u0016";
        objectArray[4] = Integer.TYPE;
        BlockListSetting$3.h[4] = "java/lang/Integer";
        objectArray[5] = "a\u0000wv\u00102\u007f\bm9\u007f5y\u0000x[W4\u007f";
        objectArray[6] = "\\MB}S4WBS22:\\IWh";
        objectArray[7] = "L6%\u000fOnP,'SUz@/lBQrF*6\u000f\\kJj1DIoJ*%\u000f\u007fwL')mThW\u0017'UIrM#f\u0012";
        objectArray[8] = ">.R\u001an}>.EFbr$eEXbg#\u0014\u0017\u00012";
        objectArray[9] = "cR+BV\u0019cR<\u001eZ\u0016y\u0019<\u0000Z\u0003~hj^\u000e@";
        objectArray[10] = "&)>\u000e\u0007m&))R\u000bb<b)L\u000bw;\u0013x\u0015\\5";
        objectArray[11] = "\u0016j2l\u001cl\np00\u0006x\u001as{!\u0001k\u001c6 6\u0007u\n6\u0003'\u001cj\u0010w;";
        objectArray[12] = "\\P\u0017!\u001dfW_\u0006n`~DX\u000f'";
        objectArray[13] = "\u0006\u0010xCUm\u001a\nz\u001fOy\n\t1\u000eKq\f\fkCFh\u0000Ll\bSl\u0000\fxCet\u0006\u0001t!Nk\u001d1z\u0019Sq\u0007\u0005";
        objectArray[14] = "G\u001bp\u0014L$G\u001bgH@+]PgV@>Z!6\b\u0015u";
        objectArray[15] = "AZz-|g]@xqfsMC3`a`K\u0006nfzfGFz-B{]\\NfzfGFz";
        objectArray[16] = "\u0007i[wO\u0007\u0019aA8\"\u001d\u0001dHu\u0015\u001b\u0002f";
        objectArray[17] = "\tV-G\u0018\u0003|v&H\tL\u001dx-C\r\u0016i";
        objectArray[18] = "sb4)Xlmj.f5vts#:\u0017mvq";
        objectArray[19] = "]gN\u0014AqCoT[\tqYeL\u001c\u0000j\u0019@M\u001b\fp^iV";
        objectArray[20] = Void.TYPE;
        BlockListSetting$3.h[20] = "java/lang/Void";
        objectArray[21] = "n)e=B/r3gaX;b0,p\\3d5v=Q*huwz\u001e\u001fm>ov^.C:qv";
        objectArray[22] = "O\u0002..\u007fFL\u0006 W|N\r\u00059;N\u001aITah\u0019Z\u001b[?'x\u001c\u000f\u0003^i~S\b\u0003;jz]q";
        objectArray[23] = "\b\u0015\u001aa3<\u000b\u0011\u0014\u001804J\u0012\rt\u0002`\u000eCV)U`VK\u0016%%<VO\r\u0018k>F\u000b\f}h:Hr";
        objectArray[24] = "[Y\u007f\u0000F\u001f\u001fSr\u001ay\u000f\b\u0006\u007f\b>\u001faXpXCN[\\x\t\u0019q[Y\u007f\u0000F\u001f\u001fSr\u001ay";
        objectArray[25] = "Qb$R\u00132\u0016 oYz%\u0000%\u0015\t\bwWf/\r\u0000&\rY)V\u0013wS'+\r\u001e;m";
        objectArray[26] = "\nIt\u0013\u0015yYA?Be*6\u0006y@\u0003<D\u0001-P[C\b\u0005&D\u001a1\u000fQ6\u001ce";
        objectArray[27] = "bisq<5?.bq\u0007;1jypk\te.)*=^c{p.<;'z(z\u0007`#|\u007f,l=dm\u007f\u0017";
        objectArray[28] = "\u0011}T_DeL:E_\u007fkB~^^\u0013Y\u0015=\u0000\bA\u000e\u0011eN@\u0019k\u0012a@9AqEd\u0005R\u001c6Td>";
        objectArray[29] = "v!\u00169\u0005s>/\u0000`w0Fx\u001fc\u0018y(r\u001c9\t\u001cv/\u001bo\u0012r|,A~w";
        objectArray[30] = "I\u0007ORit\r\u0006\u0017\u0006Rt\u001b\u0016F\f>FJQ\u001aTj\u0011F\rE\u00047\u007fL\u000e\u001f\u0015R/\t\u0000@P9rN\u0011@k";
        objectArray[31] = "CBpmOq\u0010J;<?7\u001fR;p\u0007KNW13\\ \u0016\ry\"";
        objectArray[32] = "\rJ('}zJ\bc,\u0014yP\u0003tF.p\fK&|*x]\u0011\u0019";
        objectArray[33] = "]D%M>y\u001bP}, yIJw{w \u001a\u0016\u001bU$&E^z\u00130~";
        objectArray[34] = "\t\u000bOG{\bQQ\u0007V\u0018\fU\u0013sLu\u0006U\tBdy\u0018@\u000bWY^\n]\u0002>Aq\u0006\\SWZxZUo\u000eO{\f]\u0001\u0004L!\u001d8";
        objectArray[35] = "\u0015)\\) M\u001b%[uF\u001c\u0011)t)=\u000f|?\u0001*#\u000e\fn\\:?s";
        objectArray[36] = "\u001eu&x!?\u0014v|iD?Ih ~8Q\u001eu&x!?\u0014v|iD:\u0010(;+;hD*:\u0017t6M} y~5\u0017lE";
        objectArray[37] = "4t\"Y\u007f\u000eo?}]\r\b8k4\bw\u00029aL\rcY.33\u0019q_$\u000e'\u001bc[-c|P<__";
        objectArray[38] = "F|C\nX\u0000ExMsP\u0004\u0015\u007f_$\u0004YC%\u000bs\u0000\u0002\bbU\u0016\u0003\u0006\u0006";
        objectArray[39] = "Ii\u001bQ\"\u0016Ge\u001c\rDGMi;Q?PD|\u0006k8RAs\u00180tOCz\u0012^~L\u0019kw";
        objectArray[40] = "X r\u0000\u0011_\u001fb9\u000bx\\\u0003a?a\u0013]\n#1\fH\u0016U'C\f@@\u000bx{\u0004\u001fZU\u001b";
        objectArray[41] = "\r\u001a!O\u0004q\u001d]f\u0018t1`U:\u001c\u001bx\u000e_9F\n\u001dP\u0002>\u0010\u0011sZ\u0001d\u0001t";
        Object[] objectArray2 = objectArray;
        objectArray[42] = "bd:}6:ymft\n6fq?~f\u000456c(;S;j<vo=1ifg\n";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = BlockListSetting$3.a(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                BlockListSetting$3.g[n] = clazz = Class.forName(h[n]);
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
        Field field = BlockListSetting$3.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = BlockListSetting$3.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = BlockListSetting$3.a(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = h[n];
            int n2 = string.indexOf(8);
            Class clazz = BlockListSetting$3.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BlockListSetting$3.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BlockListSetting$3.a(clazz3, string2, clazz2)) != null) {
                    BlockListSetting$3.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BlockListSetting$3.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BlockListSetting$3.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BlockListSetting$3.b(469099185343990L, 0L);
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
        Method method = BlockListSetting$3.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = BlockListSetting$3.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = BlockListSetting$3.a(l, l2);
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
                clazz3 = BlockListSetting$3.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BlockListSetting$3.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BlockListSetting$3.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        BlockListSetting$3.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BlockListSetting$3.b(469099185343990L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BlockListSetting$3.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BlockListSetting$3.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BlockListSetting$3.b(469099185343990L, 0L);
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
            if (c == '\u00f3' || c == '\u00ea' || c == 'c' || c == 'A') {
                field = BlockListSetting$3.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f3' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ea' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'c' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = BlockListSetting$3.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'T' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = BlockListSetting$3.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/setting/BlockListSetting$3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(BlockListSetting$3.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BlockListSetting$3.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

