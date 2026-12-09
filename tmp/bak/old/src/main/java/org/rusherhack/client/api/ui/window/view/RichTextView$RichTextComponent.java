/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client.api.ui.window.view;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ParagraphComponent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class RichTextView$RichTextComponent
extends ParagraphComponent {
    private final class_2561 field549;
    private static final long d = RusherhackImpl47.a(-7614622809048240279L, -1477534992530093068L, MethodHandles.lookup().lookupClass()).a(229110305074750L);
    private static final String e;
    private static final Object[] j;
    private static final String[] k;

    public RichTextView$RichTextComponent(Window window, class_2561 object) {
        RichTextView$RichTextComponent richTextView$RichTextComponent = object2;
        Object object2 = object;
        object = richTextView$RichTextComponent;
        ((RichTextView$RichTextComponent)object).field549 = object2;
    }

    @Override
    @Nullable
    public List<ContextAction> getContextMenu() {
        long l = d ^ 0x22A6E8669B2FL;
        RichTextView$RichTextComponent richTextView$RichTextComponent = arrayList;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ContextAction(ItemUtils.$(e), () -> {
            long l = d ^ 0x242AC1B13EE1L;
            Globals.mc.field_1774.method_1455(this.getText());
        }));
        return arrayList;
    }

    public RichTextView$RichTextComponent(Window window, String object) {
        RichTextView$RichTextComponent richTextView$RichTextComponent = object2;
        Object object2 = object;
        object = richTextView$RichTextComponent;
        ((RichTextView$RichTextComponent)object).field549 = null;
    }

    @Override
    public void renderContent(double d, double d2, WindowView windowContent) {
        WindowContent windowContent2;
        block4: {
            block5: {
                long l = RichTextView$RichTextComponent.d ^ 0x66A9A4CB7352L;
                CallSite callSite = RichTextView$RichTextComponent.d("E", (long)5880198302387554310L, (long)l);
                RichTextView$RichTextComponent richTextView$RichTextComponent = windowContent3;
                WindowContent windowContent3 = windowContent;
                windowContent = richTextView$RichTextComponent;
                try {
                    try {
                        windowContent2 = windowContent;
                        if (callSite != false) break block4;
                        if (RichTextView$RichTextComponent.d("I", (Object)windowContent2, (long)5880076226642438591L, (long)l) == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw RichTextView$RichTextComponent.d("E", (Object)class_1512, (long)5880571504549973080L, (long)l);
                    }
                    WindowContent windowContent4 = windowContent;
                    RichTextView$RichTextComponent.d("G", (Object)windowContent4, (WindowView)windowContent3, (long)5880147120750048558L, (long)l);
                    WindowContent windowContent5 = windowContent;
                    WindowContent windowContent6 = windowContent;
                    RichTextView$RichTextComponent.d("G", (Object)windowContent5, (double)RichTextView$RichTextComponent.d("\u00ff", (Object)RichTextView$RichTextComponent.d("\u00ff", (Object)windowContent4, (long)5878831142875289618L, (long)l), (Object)RichTextView$RichTextComponent.d("I", (Object)windowContent, (long)5880076226642438591L, (long)l), (double)RichTextView$RichTextComponent.d("I", (Object)windowContent5, (long)5879694798151787192L, (long)l), (double)RichTextView$RichTextComponent.d("I", (Object)windowContent, (long)5878610814007444662L, (long)l), (int)RichTextView$RichTextComponent.d("I", (Object)windowContent6, (long)5878408361384890111L, (long)l), (double)RichTextView$RichTextComponent.d("\u00ff", (Object)RichTextView$RichTextComponent.d("I", (Object)windowContent6, (long)5880147120750048558L, (long)l), (long)5878358467684544719L, (long)l), (double)RichTextView$RichTextComponent.d("I", (Object)windowContent, (long)5879601595698147699L, (long)l), (long)5880270853161399185L, (long)l), (long)5880442556916596890L, (long)l);
                    return;
                }
                catch (class_151 class_1513) {
                    throw RichTextView$RichTextComponent.d("E", (Object)class_1513, (long)5880571504549973080L, (long)l);
                }
            }
            windowContent2 = windowContent;
        }
        super.renderContent(d, d2, (WindowView)windowContent3);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        j = new Object[38];
        k = new String[38];
        RichTextView$RichTextComponent.d();
        long l = d ^ 0x1B71B4AA7C92L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u0007\u00b6CfN\u0013\n\u0013".getBytes("ISO-8859-1"));
                e = RichTextView$RichTextComponent.a(byArray3).intern();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

    private static int m(long l, long l2) {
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
            case 0 -> 31;
            case 1 -> 1;
            case 2 -> 39;
            case 3 -> 35;
            case 4 -> 3;
            case 5 -> 59;
            case 6 -> 33;
            case 7 -> 62;
            case 8 -> 11;
            case 9 -> 57;
            case 10 -> 38;
            case 11 -> 14;
            case 12 -> 25;
            case 13 -> 23;
            case 14 -> 0;
            case 15 -> 50;
            case 16 -> 9;
            case 17 -> 52;
            case 18 -> 58;
            case 19 -> 20;
            case 20 -> 61;
            case 21 -> 27;
            case 22 -> 43;
            case 23 -> 30;
            case 24 -> 22;
            case 25 -> 15;
            case 26 -> 7;
            case 27 -> 5;
            case 28 -> 24;
            case 29 -> 17;
            case 30 -> 29;
            case 31 -> 49;
            case 32 -> 55;
            case 33 -> 41;
            case 34 -> 44;
            case 35 -> 45;
            case 36 -> 53;
            case 37 -> 51;
            case 38 -> 40;
            case 39 -> 47;
            case 40 -> 63;
            case 41 -> 26;
            case 42 -> 18;
            case 43 -> 2;
            case 44 -> 48;
            case 45 -> 28;
            case 46 -> 34;
            case 47 -> 4;
            case 48 -> 12;
            case 49 -> 16;
            case 50 -> 37;
            case 51 -> 19;
            case 52 -> 36;
            case 53 -> 6;
            case 54 -> 8;
            case 55 -> 60;
            case 56 -> 21;
            case 57 -> 46;
            case 58 -> 13;
            case 59 -> 10;
            case 60 -> 42;
            case 61 -> 32;
            case 62 -> 54;
            default -> 56;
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
        RichTextView$RichTextComponent.k[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = j;
        j[0] = "\u0010yv\u0013y\u0017\u0010yaOu\u0018\n2aQu\r\rC1\r-";
        objectArray[1] = "\u001d@\b8m\u0013\u0016O\u0019w\u0010\u000b\u0005H\u0010>";
        objectArray[2] = Void.TYPE;
        RichTextView$RichTextComponent.k[2] = "java/lang/Void";
        objectArray[3] = "kM\u0003>}\u0018kM\u0014bq\u0017q\u0006\u0014|q\u0002vwD! ";
        objectArray[4] = "v\u007fW%.ljeUy4xzf\u001eh0p|cD%=ip#wg3{xaC";
        objectArray[5] = "\u0016$Ks[N\n>I/AZ\u001a=\u0002>ER\u001c8XsHK\u0010xY4\u0007L\u00108H2^\u0015\u001a9B)LU\rxO2DK\u00168I3]\u0015-3T)jT\u0014&C3LU\r";
        objectArray[6] = "~'\u0019B?\t`/\u0003\r]\u0015g2";
        objectArray[7] = "A_7}a;JP&2\u00005A[\"h";
        objectArray[8] = Boolean.TYPE;
        RichTextView$RichTextComponent.k[8] = "java/lang/Boolean";
        objectArray[9] = "\u0012f$>k\u0014\u000e|&bq\u0000\u001e\u007fmsu\b\u0018z7>x\u0011\u0014:6dp\r\u000e:\nd|\f(`*|j";
        objectArray[10] = "()\b2\rh43\nn\u0017|$0A\u007f\u0013t\"5\u001b2\u001em.u\u001auQj.5\u000bs\b3$4\u0001h\u001as3u8u\u0011y(,,s\u0011i\"5\u001b";
        objectArray[11] = Double.TYPE;
        RichTextView$RichTextComponent.k[11] = "java/lang/Double";
        objectArray[12] = "\u0006NGSm[\u001aTE\u000fwO\nW\u000e\u001esG\fRTS~^\u0000\u0012U\u00141Y\u0000RD\u0012h\u0000\nSN\tz@\u001d\u0012C\u0012r^\u0006RE\u0013k\u00009]R\u001cx\\\bLH>pC\u0019SN\u0018qZ";
        objectArray[13] = "Q\u0007\u000f*\u0002QM\u001d\rv\u0018E]\u001eFg\u001cM[\u001b\u001c*\u0011TW[\u001dm^SW\u001b\fk\u0007\nH\u001c\rs^vW\u0016\u0000P\u0015\\J#\u0001a\u0007\u0000l\u001c\u000bl$AF\u0001+k\u001dTQ\u001b\rj\u0004";
        objectArray[14] = "\u0003\u0005_87X\u0003\u0005Hd;W\u0019NHz;B\u001e?\u001a#k";
        objectArray[15] = "n7&@\u0003Wr-$\u001c\u0019Cb.o\r\u001dKd+5@\u0010Rhk4\u0007_Uh+%\u0001\u0006\fw,$\u0019_uh+%\u0001\u0006th 6";
        objectArray[16] = "\u0001\u007f\u001a-AR\u0001\u007f\rqM]\u001b4\roMH\u001cE\\6\u001a\n";
        objectArray[17] = "w\u0004u\u0003PSk\u001ew_JG{\u001d<NNO}\u0018f\u0003CVqX`HLB}\u0004<KMHlX[kMHl$wCFCj\u0013`";
        objectArray[18] = "\u001eK~^V5\u001eKi\u0002Z:\u0004\u0000i\u001cZ/\u0003q?C\u000fd";
        objectArray[19] = Integer.TYPE;
        RichTextView$RichTextComponent.k[19] = "java/lang/Integer";
        objectArray[20] = "oCWT\u001a}hKm\u0000\u0013>dT\u00012G~9\u000em\\\u0015>b\u000b\u000b\u0007D-k3T\u0018\u0003=bA\u0014XBy\u0004";
        objectArray[21] = "q\u0005GM\u0000\u000bu\u0004^OoX*\u000eAS8\u000ft\\\u0019?\u0004FqRA\u0000\u0003N";
        objectArray[22] = "e\u001clV_G`\u0014,\u00069\bZ\u0013!\rX\u00006T3VV";
        objectArray[23] = "(8uGW'`84\u000692y=d'A?s:o\u00139ih<h\u0004U.zgf";
        objectArray[24] = "\tsVFEZIbC\u0015/^Yc=\u0015PH\u000f4MVRSW\u000f\u0003\u0013\u0013]\\7R\u0018PN5";
        objectArray[25] = "\u001c?\nu\u0019Q_?\u0007q(F\"j\rqNRD1\\bGj\u001b8\u001ak\u0010\f@i\tb(";
        objectArray[26] = "r\u000f\u0017Lj%.\f\u000fA\u0003tC\nW\u0013qt'\u0019\u0014Th\u001d*YR^jy9\u001a\u0015G\u0003";
        objectArray[27] = "g\rQ\u0019\u001b\u001b/\r\u0010Xu\n:\u000fBB\t!>\u0005MOuU'\tLZ\u0019\u00125RB";
        objectArray[28] = "\u001c0\u0005WTeT0D\u0016:lE)\u0014\nF\u0014E6@\rP,L!\u0004T";
        objectArray[29] = "  x)>!|#`$W\u04c8\u0011&2qo)k,g/m";
        objectArray[30] = "\u0012>\b.@\u001d\u001f}\u000e+\"\u0016\u0002*\u0015JX\u0013\u0000;\u0007y~\u0017\b?jy\u001f\u0001\u0013<\u000er^\u0017\u001fCUeE\u001b\u0000/\u0012w\u001e\u0015x|\u001arC\u0002\u0014;\b)Mz\u0014/\f*O\u0013\u001e\u007f\u0016,\"E\b$\u000bmN\u0002\u001a\u007f\u0005\u0015\u001d\n\u001f\"\u0012yZ\u0018D,j*R\u001d\u0019;\u0006m@F\u0017C";
        objectArray[31] = "z\u001b(7g]s\fln\r\u0109\u0013@+jg\f+\u0011 )te";
        objectArray[32] = "f!\u0007\u0003N.b5\u0007\u0010,77PV\u001dN 3mR\u001cW\"";
        objectArray[33] = ">S\u0010k\u001eF;[P;x\b\u0001\\]0\u0019\u0001m\u001bOk\u0017";
        objectArray[34] = "\u0017\u0003\u0012\u000f2o\u0012\u000bR_T?EOaT2,r^I_9*EI/Y)2\u0013QHTj4\u00163";
        objectArray[35] = "!W\u001a8I\u0018 \u0007O;pIp\u0012zj\u0000Z\u001dWM{\u0016\u001e{\f\u001ch\u001f&";
        objectArray[36] = "\u0010woVy:Xw.\u0017\u0017 Gpt\u0017\u0017'Lr,\u0000~-\u001ch*";
        Object[] objectArray2 = objectArray;
        objectArray[37] = "7$\u000bug%>3O,\rr3=lu`b\u0001 ^hm\u001da1Uuuq&#\u000e{\r";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RichTextView$RichTextComponent.m(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                RichTextView$RichTextComponent.j[n] = clazz = Class.forName(k[n]);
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
        Field field = RichTextView$RichTextComponent.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RichTextView$RichTextComponent.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = RichTextView$RichTextComponent.m(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = RichTextView$RichTextComponent.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RichTextView$RichTextComponent.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RichTextView$RichTextComponent.g(clazz3, string2, clazz2)) != null) {
                    RichTextView$RichTextComponent.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RichTextView$RichTextComponent.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RichTextView$RichTextComponent.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RichTextView$RichTextComponent.n(499027588886503L, 0L);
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
        Method method = RichTextView$RichTextComponent.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RichTextView$RichTextComponent.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = RichTextView$RichTextComponent.m(l, l2);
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
                clazz3 = RichTextView$RichTextComponent.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RichTextView$RichTextComponent.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RichTextView$RichTextComponent.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        RichTextView$RichTextComponent.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RichTextView$RichTextComponent.n(499027588886503L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RichTextView$RichTextComponent.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RichTextView$RichTextComponent.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RichTextView$RichTextComponent.n(499027588886503L, 0L);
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
            if (c == 'I' || c == 'G' || c == '\u00f6' || c == 'c') {
                field = RichTextView$RichTextComponent.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'I' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'G' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f6' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RichTextView$RichTextComponent.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ff' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'E' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RichTextView$RichTextComponent.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/window/view/RichTextView$RichTextComponent" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RichTextView$RichTextComponent.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

