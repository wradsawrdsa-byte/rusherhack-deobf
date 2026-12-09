/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.impl.ResizeableWindowImpl;
import org.rusherhack.client.impl.PopupWindow$3;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ListItemContent$6;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.local.LocalAccess;

public final class ListView$3
extends ListView<ListItemContent$6> {
    public final /* synthetic */ ResizeableWindowImpl field207;
    private static final long c = RusherhackImpl47.a(6638072390271354580L, -3362454054401510837L, MethodHandles.lookup().lookupClass()).a(54351296741402L);
    private static final String[] d;
    private static final String[] f;
    private static final Map h;
    private static final Object[] k;
    private static final String[] l;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public ListView$3(ResizeableWindowImpl c_34358E, String string, List listView) {
        long l = c ^ 0x71F87B13EC65L;
        ListView$3 c_663825 = listView2;
        ListView<ListItemContent$6> listView2 = listView;
        listView = c_663825;
        long unused0 = 0x431CEDB929B35C98L ^ l;
        ListView<ListItemContent$6> listView3 = listView;
        ((ListView$3)listView).field207 = c_34358E;
        listView3(string, (Window)((ListView$3)listView).field207, (List<ListItemContent$6>)((Object)listView2));
        ListView<ListItemContent$6> listView4 = listView;
        listView3.addColumn("Feea");
        long unused1 = 0x4FB62C8B68278E9EL ^ l;
        listView4.addColumn("Last Used");
        listView4.setDeleteCallback(windowContent -> {
            long l = c ^ 0x7ABAE57525C8L;
            ListView$3 c_663825 = windowContent2;
            WindowContent windowContent2 = windowContent;
            windowContent = c_663825;
            RusherhackImpl49.field381.invoke44().string117(((ListItemContent$6)windowContent2).A);
            ((ListView$3)windowContent).field207.decrypt7();
        });
        long unused2 = 0x6BF8B78ED48F1DCBL ^ l;
        listView.setContextMenu(List.of(new ContextAction(DispatchException.$("New"), () -> {
            boolean bl;
            ResizeableWindowImpl c_34358E;
            PopupWindow$3 c_7E35EB;
            PopupWindow$3 c_7E35EB2;
            IWindowManager iWindowManager;
            block3: {
                block2: {
                    long l = c ^ 0x286BF83E7C00L;
                    try {
                        PopupWindow$3 c_7E35EB3;
                        iWindowManager = RusherHackAPI.getWindowManager();
                        PopupWindow$3 c_7E35EB = c_7E35EB3;
                        c_7E35EB = c_7E35EB3;
                        ListView$3 c_663825 = this;
                        c_34358E = c_663825.field207;
                        if (c_663825.contentList != this.field207.field30) break block2;
                        bl = (4 ^ 5) != 0;
                        break block3;
                    }
                    catch (class_151 class_1512) {
                        throw ListView$3.a(class_1512);
                    }
                }
                bl = false;
            }
            c_7E35EB2(c_34358E, bl);
            iWindowManager.popupWindow(c_7E35EB);
        })));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        k = new Object[38];
        l = new String[38];
        ListView$3.d();
        h = new HashMap(13);
        long l = c ^ 0x4FA405719A19L;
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
        String[] stringArray = new String[3];
        int n = 0;
        String string = "^\u00d3\u00ef3AYt\u0015T\u0004/\u0004\u0007\u000f\u00b2> C9[\u00d5\u00fc?\u00c7(|=\u00de\u00b4bH\u00a3x\u00ff\u008fc\u00d4r\u00803\u00e0%\u0091\u009e\u00b4t\u00f9\u000eF\u0010\u00a8\u0095&\u00d3n-\u00e6\u00b8\u00c5\u00a5\u00c3/\u00ec\u008a/\u00c8";
        int n2 = "^\u00d3\u00ef3AYt\u0015T\u0004/\u0004\u0007\u000f\u00b2> C9[\u00d5\u00fc?\u00c7(|=\u00de\u00b4bH\u00a3x\u00ff\u008fc\u00d4r\u00803\u00e0%\u0091\u009e\u00b4t\u00f9\u000eF\u0010\u00a8\u0095&\u00d3n-\u00e6\u00b8\u00c5\u00a5\u00c3/\u00ec\u008a/\u00c8".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ListView$3.b(byArray3).intern();
            if ((n4 += n3) >= n2) {
                d = stringArray;
                f = new String[3];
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7AB2;
        if (f[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])h.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ListView$3", exception);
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
            ListView$3.f[n2] = ListView$3.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ListView$3.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ListView$3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (ListView$3.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 34;
            case 1 -> 10;
            case 2 -> 55;
            case 3 -> 51;
            case 4 -> 39;
            case 5 -> 46;
            case 6 -> 3;
            case 7 -> 40;
            case 8 -> 5;
            case 9 -> 54;
            case 10 -> 62;
            case 11 -> 28;
            case 12 -> 27;
            case 13 -> 29;
            case 14 -> 6;
            case 15 -> 63;
            case 16 -> 7;
            case 17 -> 41;
            case 18 -> 61;
            case 19 -> 13;
            case 20 -> 50;
            case 21 -> 36;
            case 22 -> 21;
            case 23 -> 60;
            case 24 -> 45;
            case 25 -> 37;
            case 26 -> 11;
            case 27 -> 26;
            case 28 -> 2;
            case 29 -> 22;
            case 30 -> 4;
            case 31 -> 20;
            case 32 -> 35;
            case 33 -> 32;
            case 34 -> 33;
            case 35 -> 58;
            case 36 -> 47;
            case 37 -> 15;
            case 38 -> 57;
            case 39 -> 48;
            case 40 -> 1;
            case 41 -> 9;
            case 42 -> 56;
            case 43 -> 17;
            case 44 -> 12;
            case 45 -> 44;
            case 46 -> 8;
            case 47 -> 0;
            case 48 -> 23;
            case 49 -> 18;
            case 50 -> 31;
            case 51 -> 25;
            case 52 -> 59;
            case 53 -> 38;
            case 54 -> 16;
            case 55 -> 14;
            case 56 -> 53;
            case 57 -> 42;
            case 58 -> 52;
            case 59 -> 43;
            case 60 -> 24;
            case 61 -> 30;
            case 62 -> 49;
            default -> 19;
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
        ListView$3.l[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = k;
        k[0] = ".11D\u0014\u007f2+3\u0018\u000ek\"(x\t\nc$-\"D\u0007z(m#\u0003H}(-2\u0005\u0011$7*3\u001dHF(0\"<\u000fo6";
        objectArray[1] = "Vjl;5-]e}tH5Nbt=";
        objectArray[2] = "q$*%S\u001am>(yI\u000e}=chM\u0006{89%@\u001fwx8b\u000f\u0018w8)dVAh?(|\u000f#w%9]H\nir\u000edM\u001as8";
        objectArray[3] = "K\nkH?\tW\u0010i\u0014%\u001dG\u0013\"\u0005\"\u000eAVo\t \u0011E\u0016hH(\u0004G\u001d|\u0012$\u0013J\u000b\"\"$\u000fT\u0019x\u0005%9\\\u001bi\u00169\u0015K\u0016";
        objectArray[4] = " \u0010\u001a=,S<\n\u0018a6G,\tSp1T*L\u001fz0Ba \u0014}:k.\f\u001ct;T\r\u0003\u000ev";
        objectArray[5] = "K\u000fiGsUU\u0007s\b\u0011IR\u001a";
        objectArray[6] = "\u0000_=\u0017oB\u000bP,X\u000eL\u0000[(\u0002";
        objectArray[7] = "gv$A\u0002\u0005y~>\u000eJ\u0005ct&IC\u001e#T=N_\u0005`r ";
        objectArray[8] = Void.TYPE;
        ListView$3.l[8] = "java/lang/Void";
        objectArray[9] = "7\u0006'\u0016P\u0002+\u001c%JJ\u0016;\u001fn[N\u001e=\u001a4\u0016C\u00071Z5Q\f\u00001\u001a$WUY;\u001b.LG\u0019,Z\u0017QL\u00137\u0003\u0003WL\u0003=\u001a4";
        objectArray[10] = "2TH~+\u0003.NJ\"1\u0017>M\u000135\u001f8H[~\u0406";
        objectArray[11] = "R\u00152~\u0007`N\u000f0\"\u001dt^\f{3\u0019|X\t!~\u001cxM\u000b{\u0188";
        objectArray[12] = "3\u000f\u001aQ\b\f/\u0015\u0018\r\u0012\u0018?\u0016S\u001c\u0016\u00109\u0013\tQ\u0013\u0014,\u0011S\u0125";
        objectArray[13] = "@jw\u0001}8\\pu]g,Ls>Lc$Jvd\u0001f _t>\u04cc";
        objectArray[14] = "_.\t;'6C4\u000bg=\"S7@v9*U2\u001a;<.@0@\u02ad";
        objectArray[15] = "z-Iwpcf7K+jwv4\u0000:n\u007fp1Zwk{e3\u0000\u0425";
        objectArray[16] = "\u0010\u0012\u001faXx\u0010\u0012\b=Tw\nY\b#Tb\r(Zz\u0004";
        objectArray[17] = "v\u0013[^/\u0018j\tY\u00025\fz\n\u0012\u00131\u0004|\u000fH^<\u001dpOI\u0019s\u001ap\u000fX\u001f*Co\bY\u0007s:p\u000fX\u001f*;p\u0004K";
        objectArray[18] = "0!tF6o,;v\u001a,{<8=\u000b(s:=gF%j6}`\u00117n:>=!\u0013s17|\u001f\t{12t\r6";
        objectArray[19] = ":1YdnJ&+[8t^6(\u0010)pV0-Jd}O<mX/}K 1[dkV;'Q=2h<-Z%k";
        objectArray[20] = "^@}\n\u0019,BZ\u007fV\u00038RY4G\u00070T\\n\n\n)X\u001cHQ\u00181T@RE\b2pbS";
        objectArray[21] = "c8`Rvpc`\u007fJ\u0015fRn}\u000f,dhf&\fz\u000f8a$\n~50:'\\\u0015";
        objectArray[22] = "gt\u0015\u000fbR {S\u0014\r\u0221X+\u000f\u0000|\f`x\u0014\u001fr6";
        objectArray[23] = "\u0019r`/];H#\u007fM\u0004iJXh)\u0010`@\u0013p,\u0012aBlf+\u000b\u0005\u001f|0+\u000bi\u0017rs7m";
        objectArray[24] = "|ew~:iwts _\u02bbL*3%bg!)%\u007f-\u0002";
        objectArray[25] = "I\u001b\u0005\\vWIC\u001aD\u0015\u01cex\u0017\u000f\u0004wM\u0013\u001c\u001e\u0000)";
        objectArray[26] = "].\u0010lH5Ld\u0002<6L4}\u0014x\u0007jMi\u0014:\u000b";
        objectArray[27] = "%c_Vf $d\nX\u000b\"(z\u001cXm5\u000b}\u001bI\u000br,n\u000fNj+#~\u0010";
        objectArray[28] = "\u0000\u0017Vk@P\u0004\u0005\u0002~?\u0018:\u0005\\l[PE\u0013[u?K[\u0005Yw@]\\\u001c=";
        objectArray[29] = "Gn\\x\u0010\u0001TlUg*\u001eKiHau\u0007J}Rf*\nCpOs\u0017VTaO\u0019\u0017\u001b\u0015,Pt\u0014\rOc5";
        objectArray[30] = "{\u0018Tf^J-\u0017J1!\r@\u000bY(EE?\u001d^1!^!\u000b\\3^H&\u00128";
        objectArray[31] = "(SbA\u000f\u0016q\\r^t\u0010}0,C\u0004\r}[j\u0012\u0012N\u0013\u000bs\\\u001b\frR|L\u0004w";
        objectArray[32] = "\u0010f\u0016f\b\u0019C}\th2\u0442/i\u0016o\u0003NV}\u0016-\u000f!\u0012}B*WL\u0011k\u0018e2";
        objectArray[33] = "[\n\u0011r\u0005SP\u001b\u0015,`\u00fekCKb\u000fC\n\u001aDr\u0010";
        objectArray[34] = "\u0011&-WD\u000f\u0007b)\u000fx\u001d\u0011d\fS\u001e\u001e\u001bg\u0016[\u001e\u001b\u0013u)2\u0013\r\u0015yiU\u0000\u000f\u001cfS";
        objectArray[35] = "\u001a24\bdi]=r\u0013\u000b\u03c5%m(\u0016ibA*'Pr";
        objectArray[36] = "f7:\u0004jn7f%f!=%\u001a8\u00027,4\u001d<\u0002>:0=6fg9+-<\r<1hnU['id38X13+V";
        Object[] objectArray2 = objectArray;
        objectArray[37] = "\u0019\fhuE\u000bI\u0012dq)AJ\u0012EpOFJ\u001erRD\\Zn5t[U\\\u000fl{KJ'Ss.\u0014_JPet[:";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListView$3.m(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                ListView$3.k[n] = clazz = Class.forName(ListView$3.l[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field g(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field h(Class clazz, String string, Class clazz2) {
        Field field = ListView$3.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListView$3.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = ListView$3.m(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = ListView$3.l[n];
            int n2 = string.indexOf(8);
            Class clazz = ListView$3.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListView$3.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListView$3.g(clazz3, string2, clazz2)) != null) {
                    ListView$3.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListView$3.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListView$3.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListView$3.n(448381084330045L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method g(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method h(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ListView$3.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListView$3.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = ListView$3.m(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = ListView$3.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = ListView$3.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListView$3.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListView$3.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListView$3.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListView$3.n(448381084330045L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListView$3.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListView$3.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListView$3.n(448381084330045L, 0L);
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

    private static MethodHandle d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d0' || c == '\u00c7' || c == 'U' || c == '\u00ef') {
                field = ListView$3.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d0' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c7' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'U' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListView$3.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListView$3.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ListView$3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListView$3.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ListView$3.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
}

