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
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2561;
import net.minecraft.class_419;
import net.minecraft.class_437;
import net.minecraft.class_5244;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.gui.IMixinDisconnectedScreen;
import org.rusherhack.client.impl.ResizeableWindowImpl3;
import org.rusherhack.client.impl.RusherhackImpl26;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$23
extends class_419 {
    private boolean field58;
    private final Future<Boolean> decrypt8;
    private static final long a = RusherhackImpl47.a(1113890096007672438L, -7555125588292795538L, MethodHandles.lookup().lookupClass()).a(163706134639530L);
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

// [decompilation] body replaced: obfuscated control flow
    @Override
    public void method_25393() {

    }
    public Future<Boolean> field243() {
        long l = a ^ 0x3A855489E1D5L;
        return this.decrypt8;
    }

    public boolean field527() {
        long l = a ^ 0x25A43751E0D4L;
        return this.field58;
    }

    public Rusherhack$23(class_437 class_4372, Future<Boolean> object) {
        long l = a ^ 0x557C8B254AB0L;
        Rusherhack$23 c_279F78 = object2;
        Object object2 = object;
        Object object3 = object = c_279F78;
        long unused0 = 0x382BAE7303C89191L ^ l;
        ((Rusherhack$23)object3).field58 = (2 & 5) != 0;
        ((Rusherhack$23)object3).decrypt8 = object2;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        e = new Object[33];
        f = new String[33];
        Rusherhack$23.a();
        d = new HashMap(13);
        long l = a ^ 0x20BE0208796DL;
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
        String string = "\u009a\u0018\u00c0\u0099\u0086\u00ec\u00cd\u00cf|\u001cUv'X\"\u00ec\u00c0\u0081}\u00cb\u00bf\u00b2\u008b/\u00bc\u00cc<l\u0002\u00ad\u00b7\t\u00a4\u001b\u001d\u00f8s\u00e6\u00de\u00cb\u00d5\u0002\u001b\u00037\u0097\u00d4QUR\u00a3\u008c\u00fe\u00d6\u00c9\u00c5\u00f5\u008eWV\u00ee6\u00f7\u00a1\u009aN\u00d1A\rA\u00cf\u00b8\u00c53\u001e|\u00ff\u00f8\u00deX42%\u001f\u00f1\u00b2\u0013\u000b\u00c9\u00c8L\u00b9@\u0095\u00ee\u00c2`8i\u0002\u001a\".M\u00ed\rz\u00a1x1,8P\u00ca\u00db\u00dd\u000bNuh\u00cd(\u00f7\u0091\u00c9\n\\.\u0080\u009f\u007f\u00c2i\u0011\u0081uP\u00bb\u00dc\u00af\u00d7\u00ca\u00b8\u009c\u008d`w\u00fc+_\u00b2\u00c6\u0002\u00ae\u000b\u00be!\u00f8B\u0014\u0084\u00e4\u009f*CTKs\u00f1\u00cc\u008d\u00b6\u00e1\u00f0\b\u009d\u00f4\u009ck.\u00e2\u00af\u007f\u00a3\u0000\u00b1\u00e0\u00eaM\u00bc\u00e3\u00ee=\u00eb\u0007\u0014\u00bb\u00ebOdp$~\u0001\u0087\u000b\u0010\\,\u00c4\u00c7\u0086\u00fd\u00a9\u0082!7\u008a\u0097\u00e4! Z\u00e98\u00d1r\u00e8&\u00dd\u00c2K@PS\u008e\u0001D(L&>j\u00ff\u00d3\u00e4\u00b9\u00b6c\u00f5\u0002Q\u00a4#\u001e\\W\u0088\u0014g\u00f7\u00b3\u00be^\u00ed\u001bzH\u0081\u0082B\u00e7\u0098Jd\u0003U\u00b5\u00c2\u00efS\u008dT\u000b\u00b5\u00fd\u00e7\u00a5\u0012\u00bd\u009e\u00bb\u0092\u00aff\u00dc;\u00c7\u00b4\u00e8\u00a4\u00b4\u000fY\u00a5\u008d\u00feK\u00cd~&\u0013\u00bc8Cf\u00b9}B\u00bdQ?\u009f-\u00d2\u00bc\u00ae\u00adK\u00f4\u001e\u00ef\u00b8a\u00c6A\u00d6II\u00b2qG_\u00ee\u00e2r7\u00ef\u00f8d\u00d91\u009a\u00e8b~#\u00b1E\u00df/\u0096\u001f%g\u008a8\u00a1\u0089\u0006\u0014\u00ad\u00c5\u001aE\u00fe\u00a6<\u00e1\u0088F\nd\u0005[\u00c6\u000f\u001a\u0093;)\u00e9(\u0081";
        int n2 = "\u009a\u0018\u00c0\u0099\u0086\u00ec\u00cd\u00cf|\u001cUv'X\"\u00ec\u00c0\u0081}\u00cb\u00bf\u00b2\u008b/\u00bc\u00cc<l\u0002\u00ad\u00b7\t\u00a4\u001b\u001d\u00f8s\u00e6\u00de\u00cb\u00d5\u0002\u001b\u00037\u0097\u00d4QUR\u00a3\u008c\u00fe\u00d6\u00c9\u00c5\u00f5\u008eWV\u00ee6\u00f7\u00a1\u009aN\u00d1A\rA\u00cf\u00b8\u00c53\u001e|\u00ff\u00f8\u00deX42%\u001f\u00f1\u00b2\u0013\u000b\u00c9\u00c8L\u00b9@\u0095\u00ee\u00c2`8i\u0002\u001a\".M\u00ed\rz\u00a1x1,8P\u00ca\u00db\u00dd\u000bNuh\u00cd(\u00f7\u0091\u00c9\n\\.\u0080\u009f\u007f\u00c2i\u0011\u0081uP\u00bb\u00dc\u00af\u00d7\u00ca\u00b8\u009c\u008d`w\u00fc+_\u00b2\u00c6\u0002\u00ae\u000b\u00be!\u00f8B\u0014\u0084\u00e4\u009f*CTKs\u00f1\u00cc\u008d\u00b6\u00e1\u00f0\b\u009d\u00f4\u009ck.\u00e2\u00af\u007f\u00a3\u0000\u00b1\u00e0\u00eaM\u00bc\u00e3\u00ee=\u00eb\u0007\u0014\u00bb\u00ebOdp$~\u0001\u0087\u000b\u0010\\,\u00c4\u00c7\u0086\u00fd\u00a9\u0082!7\u008a\u0097\u00e4! Z\u00e98\u00d1r\u00e8&\u00dd\u00c2K@PS\u008e\u0001D(L&>j\u00ff\u00d3\u00e4\u00b9\u00b6c\u00f5\u0002Q\u00a4#\u001e\\W\u0088\u0014g\u00f7\u00b3\u00be^\u00ed\u001bzH\u0081\u0082B\u00e7\u0098Jd\u0003U\u00b5\u00c2\u00efS\u008dT\u000b\u00b5\u00fd\u00e7\u00a5\u0012\u00bd\u009e\u00bb\u0092\u00aff\u00dc;\u00c7\u00b4\u00e8\u00a4\u00b4\u000fY\u00a5\u008d\u00feK\u00cd~&\u0013\u00bc8Cf\u00b9}B\u00bdQ?\u009f-\u00d2\u00bc\u00ae\u00adK\u00f4\u001e\u00ef\u00b8a\u00c6A\u00d6II\u00b2qG_\u00ee\u00e2r7\u00ef\u00f8d\u00d91\u009a\u00e8b~#\u00b1E\u00df/\u0096\u001f%g\u008a8\u00a1\u0089\u0006\u0014\u00ad\u00c5\u001aE\u00fe\u00a6<\u00e1\u0088F\nd\u0005[\u00c6\u000f\u001a\u0093;)\u00e9(\u0081".length();
        int n3 = 128;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$23.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                b = stringArray;
                c = new String[3];
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static InterruptedException a(InterruptedException interruptedException) {
        return interruptedException;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5016;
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
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$23", exception);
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
            Rusherhack$23.c[n2] = Rusherhack$23.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Rusherhack$23.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$23" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 28;
            case 1 -> 46;
            case 2 -> 37;
            case 3 -> 6;
            case 4 -> 25;
            case 5 -> 48;
            case 6 -> 61;
            case 7 -> 60;
            case 8 -> 10;
            case 9 -> 39;
            case 10 -> 33;
            case 11 -> 45;
            case 12 -> 17;
            case 13 -> 27;
            case 14 -> 43;
            case 15 -> 38;
            case 16 -> 51;
            case 17 -> 55;
            case 18 -> 7;
            case 19 -> 1;
            case 20 -> 36;
            case 21 -> 22;
            case 22 -> 12;
            case 23 -> 57;
            case 24 -> 9;
            case 25 -> 35;
            case 26 -> 30;
            case 27 -> 11;
            case 28 -> 31;
            case 29 -> 32;
            case 30 -> 49;
            case 31 -> 40;
            case 32 -> 5;
            case 33 -> 3;
            case 34 -> 8;
            case 35 -> 62;
            case 36 -> 19;
            case 37 -> 18;
            case 38 -> 63;
            case 39 -> 59;
            case 40 -> 15;
            case 41 -> 53;
            case 42 -> 41;
            case 43 -> 34;
            case 44 -> 44;
            case 45 -> 29;
            case 46 -> 14;
            case 47 -> 47;
            case 48 -> 16;
            case 49 -> 4;
            case 50 -> 0;
            case 51 -> 2;
            case 52 -> 56;
            case 53 -> 42;
            case 54 -> 50;
            case 55 -> 58;
            case 56 -> 23;
            case 57 -> 20;
            case 58 -> 24;
            case 59 -> 13;
            case 60 -> 54;
            case 61 -> 21;
            case 62 -> 26;
            default -> 52;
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
        Rusherhack$23.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "\u0002B\u0010wJw\u0002B\u0007+Fx\u0018\t\u00075Fm\u001fxQk\u0013*";
        objectArray[1] = "<=+x1R<=<$=]&v<:=H!\u0007mcj\n";
        objectArray[2] = "\"n&\u0012A|>t$N[h.wo__`(r5\u0012Zd=po\u03a6";
        objectArray[3] = Boolean.TYPE;
        Rusherhack$23.f[3] = "java/lang/Boolean";
        objectArray[4] = " }4\u0006}\u007f+r%I\u001a}>y0\u0015&c>y&\"+p/l6\u000e<}";
        objectArray[5] = "xW\n\u0015t1f_\u0010Z9+|U\t\u0006(!|BR2/0gD\u0019";
        objectArray[6] = "CejM+THj{\u0002JZCa\u007fX";
        objectArray[7] = "@){fr\u001bK&j)\u000f\u0003X!c`";
        objectArray[8] = "x<Wo\u00139x<@3\u001f6bw@-\u001f#e\u0006\u0016sK`";
        objectArray[9] = "\u0017\u001fZ_Tf\u001c\u0010K\u00108e\u0012\u0012I_\u0014";
        objectArray[10] = "Pw1TVCLm3\bLW\\nx\u0019H_Zk\"TM[Oix\u00bb";
        objectArray[11] = "\u001ak+\u000f-Q\u001ak<S!^\u0000 <M!K\u0007Ql\u0010p";
        objectArray[12] = "#0JlK}#0]0Gr9{].Gg>\n\nq\u0011";
        objectArray[13] = Void.TYPE;
        Rusherhack$23.f[13] = "java/lang/Void";
        objectArray[14] = "RCG>O+NYEbU?^Z\u000esQ7X_T>\\.T\u001fg|R<\\]S";
        objectArray[15] = "*f;nQ06|92K$&\u007fr#O, z(nJ(5xr\u0393";
        objectArray[16] = "I$\u001f\"+9U>\u001d~1-E=Vo5%C8\f\"8<Ox\u0019o:)U%\u0017~*bA#\u0011\"\u0010\u0001O.\u0011b\u001d%U5\u0017b7)E\"\u001dh\n/T3\u001db";
        objectArray[17] = "\u0002H;?T\u0005\u001eR9cN\u0011\u000eQrrJ\u0019\bT(?G\u0000\u0004\u0014)x\b5\u0001_1tH\u0004/[/t";
        objectArray[18] = "L\u0015Rg+>\u0019^H\n! \u001fK_]u\u007fL\u0015\u000e\nv}\u001fTNc#&\u0017\u0011";
        objectArray[19] = "I\u0018\u0013\u0006dS\u0011\u000b]H\u0004ApY\f\u00009K\u0010\u000b\u0019T:(K\f[\u0004gH\u0019\u0019\u000f\u0007\u0004";
        objectArray[20] = "\nE/^V\u0001RVa\u00106\u03b63\u0004<_]\b\u0003Z:Q\\";
        objectArray[21] = "-\u000f\u000bx*8u\u001cE6J\u00b3\u0014O\u0010>!%,E\u0004./";
        objectArray[22] = "G=Os,n\u0019;Ar^1\u0011#q$3`\u0010.\u001av41\u0005_";
        objectArray[23] = "x~wEnk-%\u007f\u0000\u0013g,>zY\u007fU}y&\u0001+\u0002||c_r2+.eN\u0013?8.+R~3p>'>";
        objectArray[24] = "\u0005_{u,5CQpaJ2\\_rg#>eQrw'X\u0001Roa,`\u000bF\u007foJ";
        objectArray[25] = "\u000bR!\u0007h\bQWs\u0012\u0013\u04994\n\"\u000fr\u000e\u0004]p\tco\t\te\u0017r_^[c\u0006\u0013";
        objectArray[26] = "_}\u0000B\u000e<\u0001{\u000eC|m\u001fSYO\u0011\f^uGB\u001a4TaWL|";
        objectArray[27] = "eW>=STdC!2oI7V<<\u0003{c\u0017ddo\u001c#Qe WF!Wg[^\u0013`I#c\u0014@bH\\";
        objectArray[28] = "5I3Ai-mZ}\u000f\t8m^&\u0012^l6\frC\to0^9\u0003`:kV|";
        objectArray[29] = "1)P?y_g.O`\u000b\u00003\u0010\u000b,i\u0003dh\n8v\f";
        objectArray[30] = "\u0017\u0019<9$V\u0011\u000e!#U\u0179~D'8>\u000eFN3(0h";
        objectArray[31] = ",x\u001dTq;-yGW\u000f/+c{\u0005u- c#\\v;\u007fd\u001b\u0006t=}\u001f";
        Object[] objectArray2 = objectArray;
        objectArray[32] = "\u0001z|s\u0004Z\u0006ls54\u001ck8!wUQ[osqD0V;foU\u0000\u0001i`~4";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$23.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$23.e[n] = clazz = Class.forName(f[n]);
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
        Field field = Rusherhack$23.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$23.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$23.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$23.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$23.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$23.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$23.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$23.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$23.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$23.b(446235925253066L, 0L);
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
        Method method = Rusherhack$23.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$23.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$23.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$23.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$23.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$23.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$23.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$23.b(446235925253066L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$23.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$23.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$23.b(446235925253066L, 0L);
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
            if (c == '\u00c0' || c == 'H' || c == '\u00fb' || c == 't') {
                field = Rusherhack$23.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c0' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'H' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fb' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$23.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 's' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$23.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$23" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$23.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$23.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

