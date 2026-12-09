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
import net.minecraft.class_1792;
import net.minecraft.class_2561;
import net.minecraft.class_2568;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import org.rusherhack.client.api.setting.ItemListSetting;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.local.LocalAccess;

public final class ItemListSetting$3
extends AbstractCommand {
    public final /* synthetic */ ItemListSetting this$0;
    private static final long a = RusherhackImpl47.a(189007652867447305L, -8056687907950963959L, MethodHandles.lookup().lookupClass()).a(182287102345755L);
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] g;
    private static final String[] h;

    public ItemListSetting$3(ItemListSetting itemListSetting, AbstractCommand abstractCommand, String string, String object) {
        ItemListSetting$3 itemListSetting$3 = object2;
        Object object2 = object;
        object = itemListSetting$3;
        ((ItemListSetting$3)object).this$0 = itemListSetting;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @CommandExecutor
    private class_2561 field403() {
        int n;
        long l = a ^ 0x659E3AC2286DL;
        ItemListSetting$3 itemListSetting$3 = object;
        long unused0 = 0x6F0C79675CEB3EB0L ^ l;
        class_5250 class_52502 = class_2561.method_43470(", ");
        ArrayList arrayList = new ArrayList(itemListSetting$3.this$0.getList());
        arrayList.sort(Comparator.comparing(itemListSetting$3.this$0::getElementDisplayName));
        long unused1 = 0x4260A5A59DFB18C8L ^ l;
        Object[] objectArray = new Object[2];
        objectArray[3 >> 2] = itemListSetting$3.this$0.getDisplayString();
        objectArray[3 >> 1] = arrayList.size();
        class_5250 class_52503 = class_2561.method_43470((String)((Object)ItemListSetting$3.b("\u00c6", "%s {%s}: ", (Object)objectArray, (long)-5129276792379416558L, (long)l)));
        int n2 = n = 3 ^ 3;
        while (n2 < arrayList.size()) {
            Object object = (class_1792)arrayList.get(n);
            try {
                if (n != 0) {
                    class_52503.method_10852(class_52502);
                }
            }
            catch (class_151 class_1512) {
                throw ItemListSetting$3.a(class_1512);
            }
            Object object2 = new class_2568.class_10613(class_2561.method_43470(((class_1792)object).method_7876()));
            object2 = class_2583.field_24360.method_10949((class_2568)object2).method_10977(class_124.field_1060);
            object = class_2561.method_43470(itemListSetting$3.this$0.getElementDisplayName((class_1792)object)).method_27696((class_2583)object2);
            class_52503.method_10852((class_2561)object);
            n2 = ++n;
        }
        return class_52503;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        g = new Object[43];
        h = new String[43];
        ItemListSetting$3.a();
        d = new HashMap(13);
        long l = a ^ 0x702353C78F3CL;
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
        String string = "\u00ab`|$\u009f\u0013\u007fx~\u0010\u008ak[[\u00b9\u00ce .\u0080\u00aa\u00b0W\u00db\u00ab\u00e2qO0\u00a2\u00d4\u001bb9\u00e4\u001b\u008c:\u0019J>\u00a0d\u009d\u009d\u00a5?\u00c0\u00aa2";
        int n2 = "\u00ab`|$\u009f\u0013\u007fx~\u0010\u008ak[[\u00b9\u00ce .\u0080\u00aa\u00b0W\u00db\u00ab\u00e2qO0\u00a2\u00d4\u001bb9\u00e4\u001b\u008c:\u0019J>\u00a0d\u009d\u009d\u00a5?\u00c0\u00aa2".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ItemListSetting$3.b(byArray3).intern();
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6BCE;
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
                throw new RuntimeException("org/rusherhack/client/api/setting/ItemListSetting$3", exception);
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
            ItemListSetting$3.c[n2] = ItemListSetting$3.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ItemListSetting$3.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/api/setting/ItemListSetting$3" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 36;
            case 1 -> 48;
            case 2 -> 52;
            case 3 -> 12;
            case 4 -> 58;
            case 5 -> 15;
            case 6 -> 28;
            case 7 -> 45;
            case 8 -> 33;
            case 9 -> 22;
            case 10 -> 30;
            case 11 -> 53;
            case 12 -> 38;
            case 13 -> 61;
            case 14 -> 25;
            case 15 -> 16;
            case 16 -> 49;
            case 17 -> 34;
            case 18 -> 31;
            case 19 -> 24;
            case 20 -> 14;
            case 21 -> 55;
            case 22 -> 63;
            case 23 -> 8;
            case 24 -> 10;
            case 25 -> 39;
            case 26 -> 18;
            case 27 -> 60;
            case 28 -> 4;
            case 29 -> 19;
            case 30 -> 62;
            case 31 -> 3;
            case 32 -> 41;
            case 33 -> 56;
            case 34 -> 0;
            case 35 -> 1;
            case 36 -> 51;
            case 37 -> 47;
            case 38 -> 59;
            case 39 -> 37;
            case 40 -> 54;
            case 41 -> 9;
            case 42 -> 17;
            case 43 -> 21;
            case 44 -> 57;
            case 45 -> 20;
            case 46 -> 2;
            case 47 -> 50;
            case 48 -> 6;
            case 49 -> 27;
            case 50 -> 46;
            case 51 -> 44;
            case 52 -> 23;
            case 53 -> 26;
            case 54 -> 11;
            case 55 -> 42;
            case 56 -> 43;
            case 57 -> 13;
            case 58 -> 5;
            case 59 -> 40;
            case 60 -> 35;
            case 61 -> 7;
            case 62 -> 32;
            default -> 29;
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
        ItemListSetting$3.h[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = g;
        g[0] = "<%HDt; ?J\u0018n/0<\u0001\ti<6yZ\u001eo\" y\u007f\u000bo<";
        objectArray[1] = "~\u001e\u0010!kQu\u0011\u0001n\u0016If\u0016\b'";
        objectArray[2] = "$\u0019]r*v8\u0003_.0b(\u0000\u0014?4j.\u0005Nr9s\"EI9,w\"\u0005]r\u0011w.\u0006v5+w\u0018\u000eN(1m,O\t";
        objectArray[3] = ">(\u0010D\u000f\u0014>(\u0007\u0018\u0003\u001b$c\u0007\u0006\u0003\u000e#\u0012U_S";
        objectArray[4] = "\u0011\u0019H]^w\u0011\u0019_\u0001Rx\u000bR_\u001fRm\f#\u000eF\u000b-";
        objectArray[5] = "%oc\u0005S]%otY_R?$tG_G8U&\u0019\n";
        objectArray[6] = "\u001cXHJUJ\u001cX_\u0016YE\u0006\u0013_\bYP\u0001b\u000eQ\u000e\u001b";
        objectArray[7] = "\u000b'{4>J\u0000(j{YH\u0015#j0b";
        objectArray[8] = Integer.TYPE;
        ItemListSetting$3.h[8] = "java/lang/Integer";
        objectArray[9] = "~\u0013xv\u001cd`\u001bb9scf\u0013w[[b`";
        objectArray[10] = "dS68hto\\'w\tzdW#-";
        objectArray[11] = "\u0007<m\u0012\u0013b\u001b&oN\tv\u000b%$_\r~\r ~\u0012\u0000g\u0001`yY\u0015c\u0001 m\u0012(c\r#FU\u0012c;+~H\by\u000f";
        objectArray[12] = "\t[A_&3\t[V\u0003*<\u0013\u0010V\u001d*)\u0014a\u0004Frh";
        objectArray[13] = "M6\u0015\u000br;M6\u0002W~4W}\u0002I~!P\fT\u0017*b";
        objectArray[14] = "\u001c~\u001f\u0007z\u0002\u001c~\b[v\r\u00065\bEv\u0018\u0001DY\u001c!Z";
        objectArray[15] = "?, \u0014=Q#6\"H'E35iY V5p4_;P90 \u0014\u0003M#*\u0014_;P90 ";
        objectArray[16] = "_!S$VfA)Ik;|Y,@&\fzZ.";
        objectArray[17] = "ufg&\u0011\u0017\u0000Fl)\u0000XaHg\"\u0004\u0002\u0015";
        objectArray[18] = "SA\b\u001dp\tMI\u0012R\u001d\u0013TP\u001f\u000e?\bVR";
        objectArray[19] = "W\u0019~\u0016w\u0019I\u0011dY?\u0019S\u001b|\u001e6\u0002\u0013>}\u0019:\u0018T\u0017f";
        objectArray[20] = Void.TYPE;
        ItemListSetting$3.h[20] = "java/lang/Void";
        objectArray[21] = "<\u0014E'$f \u000eG{>r0\r\fj:z6\bV'7c:HDl7g&\u0014G'5|>\u000bCg2=2\u0014E'\u0013}0\u000eCg\"A6\u0000G{3}0\u0003";
        objectArray[22] = "c\u007feO\u001a\u00146{{>V,p:`CDAq;p>\u0000\u0011tz S\u0001\u0010d\u0007";
        objectArray[23] = "8r@#\u0015\r>%]<j\u001a\u0002pJ1\u0017\u000e8w\u001c=\u0005s8&O%\u0017I?pC7j";
        objectArray[24] = "\u0006h;\u0019\b0_evYc/P}+\u0006\u000f\u001d\u00049z^\\J\u0006f)\u0002\u00075\u00021*\u0013cqTq3\n\u0019(Y<sa";
        objectArray[25] = "\u0002^\"e>![So%U>TK2z9\f\u0000\u000fc!d[\u0005K2`<4[K+aU`PG*v/9]\nj\u001d";
        objectArray[26] = "xH\bH=a,G\bI\u0000!,F\u000bEG1E\u001f\rPya,M\u0012\u0011<_xH\bH=a,G\bI\u0000";
        objectArray[27] = "\u0017I\u0001\u00049NDM\u000bVIHDQjP2_P\u0013\u0003\u0002-\u001e\u0015-UP;JOL\u0018\u0012q\u0018)";
        objectArray[28] = "&\fvKC~tEs\u0012:a{@\u0003\u001fWk{Z27[unX'\n|gsQNKWu*[p\u0004U5g<4FDs(Q5GT\u000e";
        objectArray[29] = "t.\u0005d\u0013U4xUeiI(>\fe\u0005{|z\\?S,,|\u0003<\n\u0012>3\u001dei\u001d)+\nx\u0010]\u007f{\u000b\u0002";
        objectArray[30] = "#SEd,\u001dc\u0005\u0015eV\u0001\u007fCLe:3(\u0000\u00123hd)V\\z=\u001ep[\u0011:VU~VJx/\u0015(\u0006K\u0002";
        objectArray[31] = "f0\u0011I[\u0017)2Q\u0004<L;!\n\u0012P~imUK<Sk#\u0017KQRj3j";
        objectArray[32] = "\b*WiI \u001aeI0*{\fhX0FI]/\u0004h\u0012\u001e\u001b)F*\u0014s\u001a(VW\u001br\brB.[$Xs8";
        objectArray[33] = "#rsv\u001a(pvy$j:|du\u001fW:eo&v\u0005%$*\u0018";
        objectArray[34] = "\u0012L,Tnx\u0016\u001b/E\niHF*[]>\u0011\u0015v71`KH*H57HY";
        objectArray[35] = "dI R\"mbIxUOi`Q\u0002V4z\rG#G~du\u0015{\t/\u0006";
        objectArray[36] = "l\fw:%Im\rgGuClT`;\u001b^+Otyv_*_\t,w\u001fj_s9b\u0018n1szeY(\\r{u$";
        objectArray[37] = "^|b7\u00029_=ec|*U !n\u0006 T*Yk\u0015*K=4w\u0013.KE5>GqL=4\u007f@%2";
        objectArray[38] = "/<]rp\u000bv1\u00102\u001b\u001fu8IfLK(n\u00132\u001bJ}%Uaa\u0013ph\u0015";
        objectArray[39] = "\u0010y\"\r`\u001d\u0016yz\n\r\u0019\u0014a\b\tv\u000e\u001dt53q\f\u0018{+hwK\u0007`z\u0005vJ\u0017\u001d";
        objectArray[40] = "b5]\u0005tbdb@\u001a\u000b`8l@R3\u001ch=\u0003Nrl:t\u0006\u0017";
        objectArray[41] = "\u001aPKI%iITA\u001bU{CN\\ 99\u001f\u0004^X8x\u0018P Mkz^V\u0010B/aO4";
        Object[] objectArray2 = objectArray;
        objectArray[42] = "O&LP@\u007fFp\u001a^ /!d\u0017D]=Le\u0016T y\u001c`W\u0004Mx\u001dp*";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ItemListSetting$3.a(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                ItemListSetting$3.g[n] = clazz = Class.forName(h[n]);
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
        Field field = ItemListSetting$3.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ItemListSetting$3.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = ItemListSetting$3.a(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = h[n];
            int n2 = string.indexOf(8);
            Class clazz = ItemListSetting$3.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ItemListSetting$3.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ItemListSetting$3.a(clazz3, string2, clazz2)) != null) {
                    ItemListSetting$3.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ItemListSetting$3.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ItemListSetting$3.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ItemListSetting$3.b(727799889541831L, 0L);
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
        Method method = ItemListSetting$3.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ItemListSetting$3.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = ItemListSetting$3.a(l, l2);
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
                clazz3 = ItemListSetting$3.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ItemListSetting$3.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ItemListSetting$3.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        ItemListSetting$3.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ItemListSetting$3.b(727799889541831L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ItemListSetting$3.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ItemListSetting$3.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ItemListSetting$3.b(727799889541831L, 0L);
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
            if (c == '\u00c3' || c == 'q' || c == '\u00c7' || c == '\u00e0') {
                field = ItemListSetting$3.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c3' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'q' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c7' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ItemListSetting$3.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ItemListSetting$3.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/setting/ItemListSetting$3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ItemListSetting$3.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ItemListSetting$3.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

