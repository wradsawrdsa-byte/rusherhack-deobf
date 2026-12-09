/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.hud;

import java.awt.Color;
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
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_310;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$1;
import org.rusherhack.client.api.feature.hud.ListHudElement$ColorMode;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.api.feature.hud.ListHudElement$SortingMode;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class ListHudElement
extends HudElement {
    public final ColorSetting color;
    public final EnumSetting<ListHudElement$ColorMode> colorMode;
    private double field588;
    private List<String> field319;
    public List<ListHudElement$ListItem> members;
    public final BooleanSetting animations;
    private int field88;
    private double invoke20;
    private final boolean field28;
    public final EnumSetting<ListHudElement$SortingMode> sortMode;
    private static int[] field605;
    private static final long c;
    private static final String[] g;
    private static final String[] m;
    private static final Map n;
    private static final long[] r;
    private static final Integer[] s;
    private static final Map t;
    private static final Object[] H;
    private static final String[] I;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public double getHeight() {
        double d;
        block15: {
            class_310 class_3102;
            block16: {
                long l = c ^ 0x14C0E41CCB84L;
                int[] nArray = HudElement.invoke23();
                try {
                    try {
                        try {
                            try {
                                d = this.field588;
                                if (nArray != null) return d;
                                if (d <= 0.0) {
                                }
                                break block15;
                            }
                            catch (MatchException matchException) {
                                throw ListHudElement.b(matchException);
                            }
                            class_3102 = Globals.mc;
                            if (nArray == null) {
                            }
                            break block16;
                        }
                        catch (MatchException matchException) {
                            throw ListHudElement.b(matchException);
                        }
                        if (class_3102.field_1724 == null) return this.getFontRenderer().getFontHeight() + 2.0;
                    }
                    catch (MatchException matchException) {
                        throw ListHudElement.b(matchException);
                    }
                    class_3102 = Globals.mc;
                }
                catch (MatchException matchException) {
                    throw ListHudElement.b(matchException);
                }
            }
            try {
                if (class_3102.field_1687 != null) break block15;
                return this.getFontRenderer().getFontHeight() + 2.0;
            }
            catch (MatchException matchException) {
                throw ListHudElement.b(matchException);
            }
        }
        d = this.field588;
        return d;
    }

    public void setMax(int n) {
        long l = c ^ 0x1B9B3413B3C1L;
        int n2 = n;
        ListHudElement listHudElement = this;
        listHudElement.field88 = n2;
    }

    @Override
    public void tick() {
        block22: {
            ListHudElement listHudElement;
            block24: {
                boolean bl;
                ListHudElement listHudElement2;
                block23: {
                    Object object;
                    long l = c ^ 0x548858240A36L;
                    int[] nArray = HudElement.invoke23();
                    listHudElement2 = this;
                    Object object2 = this = listHudElement2.members.iterator();
                    while (true) {
                        if (!object2.hasNext()) break;
                        object = (ListHudElement$ListItem)this.next();
                        object2 = this;
                        ((ListHudElement$ListItem)object).tick();
                    }
                    listHudElement2.members.removeIf(ListHudElement$ListItem::invoke102);
                    int n = 3 ^ 3;
                    int n2 = n;
                    while (true) {
                        block21: {
                            try {
                                try {
                                    try {
                                        if (n2 >= listHudElement2.members.size()) break;
                                        n2 = n;
                                        if (nArray != null) continue;
                                    }
                                    catch (MatchException matchException) {
                                        throw ListHudElement.b(matchException);
                                    }
                                    if (n2 > listHudElement2.field88) {
                                    }
                                    break block21;
                                }
                                catch (MatchException matchException) {
                                    throw ListHudElement.b(matchException);
                                }
                                int n3 = n--;
                                listHudElement2.members.remove(n3);
                            }
                            catch (MatchException matchException) {
                                throw ListHudElement.b(matchException);
                            }
                        }
                        n2 = ++n;
                    }
                    ArrayList<String> arrayList = new ArrayList<String>();
                    Object object3 = object = listHudElement2.members.iterator();
                    while (true) {
                        if (!object3.hasNext()) break;
                        ListHudElement$ListItem listHudElement$ListItem = (ListHudElement$ListItem)object.next();
                        try {
                            if (nArray == null) {
                                object3 = object;
                                arrayList.add(listHudElement$ListItem.invoke34().getString());
                                continue;
                            }
                            break block22;
                        }
                        catch (MatchException matchException) {
                            throw ListHudElement.b(matchException);
                        }
                    }
                    try {
                        try {
                            try {
                                bl = arrayList.equals(listHudElement2.field319);
                                if (nArray != null) break block23;
                                if (bl) break block22;
                            }
                            catch (MatchException matchException) {
                                throw ListHudElement.b(matchException);
                            }
                            listHudElement = listHudElement2;
                            listHudElement2.field319 = arrayList;
                            if (nArray == null) {
                            }
                            break block24;
                        }
                        catch (MatchException matchException) {
                            throw ListHudElement.b(matchException);
                        }
                        bl = listHudElement.shouldAutomaticallyResort();
                    }
                    catch (MatchException matchException) {
                        throw ListHudElement.b(matchException);
                    }
                }
                if (!bl) {
                    return;
                }
                listHudElement = listHudElement2;
            }
            listHudElement.resort();
        }
    }

    public ListHudElement(String object) {
        ListHudElement listHudElement = object2;
        Object object2 = object;
        object = listHudElement;
    }

    public List<ListHudElement$ListItem> getMembers() {
        long l = c ^ 0x25F5A998F9A5L;
        return this.members;
    }

    @Override
    public void renderContent(RenderContext object, double d, double d2) {
        Object object2;
        Object object3;
        long l;
        block9: {
            block10: {
                block12: {
                    CallSite callSite;
                    block11: {
                        l = c ^ 0x7AF0041CAD41L;
                        CallSite callSite2 = ListHudElement.p("L", (long)-6368449373013047702L, (long)l);
                        ListHudElement listHudElement = object3;
                        object3 = object;
                        object = listHudElement;
                        try {
                            try {
                                try {
                                    try {
                                        object2 = object;
                                        if (callSite2 != null) break block9;
                                        if (ListHudElement.p("\u00ce", (Object)ListHudElement.p("\u00ba", (Object)object2, (long)-6368440872238873549L, (long)l), (long)-6374001387875875219L, (long)l) == false) break block10;
                                    }
                                    catch (MatchException matchException) {
                                        throw ListHudElement.p("L", (Object)matchException, (long)-6375380611619472041L, (long)l);
                                    }
                                    callSite = ListHudElement.p("\u00ba", (Object)ListHudElement.p("g", (long)-6363515465424865524L, (long)l), (long)-6373635913864595534L, (long)l);
                                    if (callSite2 != null) break block11;
                                }
                                catch (MatchException matchException) {
                                    throw ListHudElement.p("L", (Object)matchException, (long)-6375380611619472041L, (long)l);
                                }
                                if (callSite == null) break block12;
                            }
                            catch (MatchException matchException) {
                                throw ListHudElement.p("L", (Object)matchException, (long)-6375380611619472041L, (long)l);
                            }
                            callSite = ListHudElement.p("\u00ba", (Object)ListHudElement.p("g", (long)-6363515465424865524L, (long)l), (long)-6373635913864595534L, (long)l);
                        }
                        catch (MatchException matchException) {
                            throw ListHudElement.p("L", (Object)matchException, (long)-6375380611619472041L, (long)l);
                        }
                    }
                    if (callSite.equals(ListHudElement.p("\u00ce", (Object)ListHudElement.p("L", (long)-6376781292531611329L, (long)l), (long)-6368715144098137048L, (long)l))) {
                        long unused0 = 0x3844CB589A24DFCEL ^ l;
                        ListHudElement.p("L", "(empty list)", (long)-6376303973176147129L, (long)l);
                        CallSite callSite2 = ListHudElement.p("\u00ce", (Object)object, (long)-6376094727159301434L, (long)l);
                        long unused1 = 0x7CBA92CF6FC79CB8L ^ l;
                        reference var9_6 = ListHudElement.p("\u00ce", (Object)callSite2, (Object)ListHudElement.p("L", "(empty list)", (long)-6376357418291006925L, (long)l), (long)-6368531241372473731L, (long)l) + 2.0;
                        reference var11_7 = ListHudElement.p("\u00ce", (Object)callSite2, (long)-6363578373758356224L, (long)l) + 2.0;
                        long unused2 = 0x2F2CD7418974C527L ^ l;
                        ListHudElement.p("\u00ce", (Object)callSite2, (Object)ListHudElement.p("L", "(empty list)", (long)-6376303973176147129L, (long)l), (double)1.0, (double)1.0, (int)ListHudElement.p("\u00ce", (Object)ListHudElement.p("\u00ba", (Object)object, (long)-6373076762848494138L, (long)l), (long)-6368362069147870939L, (long)l), (long)-6376431457929057462L, (long)l);
                        Object object4 = object;
                        ListHudElement.p("\u00c1", (Object)object4, (double)var9_6, (long)-6372691335505332833L, (long)l);
                        ListHudElement.p("\u00c1", (Object)object4, (double)var11_7, (long)-6373406003891064112L, (long)l);
                        return;
                    }
                }
                ListHudElement.p("\u00c1", (Object)object, (double)0.0, (long)-6373406003891064112L, (long)l);
                return;
            }
            object2 = object;
        }
        ListHudElement.p("\u00ce", (Object)object2, (Object)object3, (long)-6376598004849746379L, (long)l);
    }

    public ListHudElement(String string, boolean bl) {
        super(string);
        block10: {
            boolean bl2;
            block12: {
                block11: {
                    int[] nArray;
                    block9: {
                        Setting[] settingArray;
                        ListHudElement listHudElement;
                        long l;
                        block8: {
                            ListHudElement listHudElement2;
                            l = c ^ 0x620F259BD7E3L;
                            boolean bl3 = bl;
                            ListHudElement listHudElement3 = listHudElement2 = this;
                            ListHudElement listHudElement4 = listHudElement2;
                            listHudElement4.field319 = new ArrayList<String>();
                            ListHudElement listHudElement5 = listHudElement2;
                            listHudElement3.members = new ArrayList<ListHudElement$ListItem>();
                            listHudElement3.field88 = (int)2147483647;
                            ListHudElement listHudElement6 = listHudElement2;
                            long unused0 = 0x792A0612A18533C7L ^ l;
                            listHudElement3.color = ((ColorSetting)new ListHudElement$1(listHudElement2, "Color", new Color(3 & 4, (int)100, (int)255)).setVisibility(() -> {
                                boolean bl;
                                block5: {
                                    block6: {
                                        long l = c ^ 0x39EF674E4B08L;
                                        int[] nArray = HudElement.invoke23();
                                        try {
                                            try {
                                                bl = RusherHackAPI.getHudManager().isThemeColorSynced();
                                                if (nArray != null) break block5;
                                                if (!bl) {
                                                }
                                                break block6;
                                            }
                                            catch (MatchException matchException) {
                                                throw ListHudElement.b(matchException);
                                            }
                                            return (3 & 5) != 0;
                                        }
                                        catch (MatchException matchException) {
                                            throw ListHudElement.b(matchException);
                                        }
                                    }
                                    bl = false;
                                }
                                return bl;
                            })).setAlphaAllowed((3 & 4) != 0);
                            ListHudElement listHudElement7 = listHudElement2;
                            long unused1 = 0x3ACA67A761F20580L ^ l;
                            EnumSetting<ListHudElement$ColorMode> enumSetting = new EnumSetting<ListHudElement$ColorMode>("ColorMode", ListHudElement$ColorMode.DYNAMIC);
                            ColorSetting colorSetting = listHudElement2.color;
                            Objects.requireNonNull(colorSetting);
                            listHudElement2.colorMode = enumSetting.setVisibility(colorSetting::isRainbow);
                            ListHudElement listHudElement8 = listHudElement2;
                            long unused2 = 0x5760AB21DDB9D6C4L ^ l;
                            listHudElement2.sortMode = new EnumSetting<ListHudElement$SortingMode>("Sorting", ListHudElement$SortingMode.LEXICOGRAPHICAL).onChange(listHudElement2::resort);
                            nArray = HudElement.invoke23();
                            try {
                                try {
                                    listHudElement = listHudElement2;
                                    ListHudElement listHudElement9 = listHudElement2;
                                    long unused3 = 0x1CAD65CA26E1A613L ^ l;
                                    listHudElement9.animations = new BooleanSetting("Animations", 3 >> 1);
                                    listHudElement2.field28 = bl3;
                                    Setting[] settingArray2 = new Setting[3];
                                    settingArray2[2 & 5] = listHudElement2.color;
                                    settingArray2[5 >> 2] = listHudElement2.animations;
                                    settingArray = settingArray2;
                                    settingArray2[2] = listHudElement2.colorMode;
                                    if (nArray != null) break block8;
                                    ListHudElement.p("\u00ce", (Object)listHudElement, (Object)settingArray, (long)-2511959162605268420L, (long)l);
                                    if (!bl3) break block9;
                                }
                                catch (MatchException matchException) {
                                    throw ListHudElement.b(matchException);
                                }
                                listHudElement = listHudElement2;
                                Setting[] settingArray3 = new Setting[4 ^ 5];
                                settingArray = settingArray3;
                                settingArray3[3 >> 2] = listHudElement2.sortMode;
                            }
                            catch (MatchException matchException) {
                                throw ListHudElement.b(matchException);
                            }
                        }
                        ListHudElement.p("\u00ce", (Object)listHudElement, (Object)settingArray, (long)-2511959162605268420L, (long)l);
                    }
                    try {
                        try {
                            if (nArray == null) break block10;
                            if (!Setting.string140()) break block11;
                        }
                        catch (MatchException matchException) {
                            throw ListHudElement.b(matchException);
                        }
                        bl2 = false;
                        break block12;
                    }
                    catch (MatchException matchException) {
                        throw ListHudElement.b(matchException);
                    }
                }
                bl2 = true;
            }
            Setting.field206(bl2);
        }
    }

    public boolean shouldAutomaticallyResort() {
        long l = c ^ 0x444D820F1533L;
        try {
            if (this.getComparator() != null) {
                return (4 ^ 5) != 0;
            }
        }
        catch (MatchException matchException) {
            throw ListHudElement.b(matchException);
        }
        return false;
    }

    public void resort() {
        long l = c ^ 0x6D3603E82B4CL;
        ListHudElement listHudElement = comparator;
        Comparator<? super ListHudElement$ListItem> comparator = listHudElement.getComparator();
        try {
            if (comparator != null) {
                listHudElement.members.sort((Comparator<ListHudElement$ListItem>)comparator);
            }
        }
        catch (MatchException matchException) {
            throw ListHudElement.b(matchException);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public double getWidth() {
        double d;
        block15: {
            class_310 class_3102;
            block16: {
                long l = c ^ 0xA8E98407E6EL;
                int[] nArray = HudElement.invoke23();
                try {
                    try {
                        try {
                            try {
                                d = this.invoke20;
                                if (nArray != null) return d;
                                if (d <= 0.0) {
                                }
                                break block15;
                            }
                            catch (MatchException matchException) {
                                throw ListHudElement.b(matchException);
                            }
                            class_3102 = Globals.mc;
                            if (nArray == null) {
                            }
                            break block16;
                        }
                        catch (MatchException matchException) {
                            throw ListHudElement.b(matchException);
                        }
                        if (class_3102.field_1724 == null) return this.getFontRenderer().getStringWidth(this.getDisplayName());
                    }
                    catch (MatchException matchException) {
                        throw ListHudElement.b(matchException);
                    }
                    class_3102 = Globals.mc;
                }
                catch (MatchException matchException) {
                    throw ListHudElement.b(matchException);
                }
            }
            try {
                if (class_3102.field_1687 != null) break block15;
                return this.getFontRenderer().getStringWidth(this.getDisplayName());
            }
            catch (MatchException matchException) {
                throw ListHudElement.b(matchException);
            }
        }
        d = this.invoke20;
        return d;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public Comparator<? super ListHudElement$ListItem> getComparator() {
        long l = c ^ 0x1E57722895D6L;
        int[] nArray = HudElement.invoke23();
        try {
            ListHudElement listHudElement;
            try {
                listHudElement = this;
                if (nArray != null) return ((ListHudElement$SortingMode)((Object)listHudElement)).comparator;
                if (!listHudElement.field28) return null;
            }
            catch (MatchException matchException) {
                throw ListHudElement.b(matchException);
            }
            listHudElement = this.sortMode.getValue();
            return ((ListHudElement$SortingMode)((Object)listHudElement)).comparator;
        }
        catch (MatchException matchException) {
            throw ListHudElement.b(matchException);
        }
    }

    public void add(ListHudElement$ListItem object) {
        long l = c ^ 0x48781DFF0C89L;
        ListHudElement listHudElement = object2;
        Object object2 = object;
        object = listHudElement;
        ((ListHudElement)object).members.add((ListHudElement$ListItem)object2);
        ((ListHudElement$ListItem)object2).tick();
        ((ListHudElement)object).resort();
    }

    /*
     * Exception decompiling
     */
    public void renderList(RenderContext var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Nonsensical loop would be emitted - failure
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:438)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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

    public static void string21(int[] nArray) {
        field605 = nArray;
    }

    public static int[] invoke57() {
        return field605;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static MatchException b(MatchException matchException) {
        return matchException;
    }

    private static String d(byte[] byArray) {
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

    private static String b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x358D;
        if (m[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])ListHudElement.n.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    ListHudElement.n.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/api/feature/hud/ListHudElement", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = g[n2].getBytes("ISO-8859-1");
            ListHudElement.m[n2] = ListHudElement.d(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return m[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ListHudElement.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/ListHudElement" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7DA0;
        if (s[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = r[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])t.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    t.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/api/feature/hud/ListHudElement", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ListHudElement.s[n2] = n3;
        }
        return s[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ListHudElement.d(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/ListHudElement" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int O(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (I[n3] != null) {
            return n3;
        }
        Object object = H[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 6;
            case 1 -> 46;
            case 2 -> 55;
            case 3 -> 22;
            case 4 -> 56;
            case 5 -> 23;
            case 6 -> 47;
            case 7 -> 3;
            case 8 -> 34;
            case 9 -> 38;
            case 10 -> 31;
            case 11 -> 15;
            case 12 -> 7;
            case 13 -> 42;
            case 14 -> 62;
            case 15 -> 0;
            case 16 -> 13;
            case 17 -> 37;
            case 18 -> 27;
            case 19 -> 20;
            case 20 -> 48;
            case 21 -> 43;
            case 22 -> 61;
            case 23 -> 1;
            case 24 -> 57;
            case 25 -> 33;
            case 26 -> 16;
            case 27 -> 60;
            case 28 -> 49;
            case 29 -> 63;
            case 30 -> 32;
            case 31 -> 10;
            case 32 -> 44;
            case 33 -> 45;
            case 34 -> 41;
            case 35 -> 52;
            case 36 -> 25;
            case 37 -> 59;
            case 38 -> 28;
            case 39 -> 40;
            case 40 -> 11;
            case 41 -> 35;
            case 42 -> 18;
            case 43 -> 9;
            case 44 -> 26;
            case 45 -> 17;
            case 46 -> 4;
            case 47 -> 12;
            case 48 -> 51;
            case 49 -> 36;
            case 50 -> 24;
            case 51 -> 14;
            case 52 -> 30;
            case 53 -> 19;
            case 54 -> 54;
            case 55 -> 50;
            case 56 -> 39;
            case 57 -> 8;
            case 58 -> 21;
            case 59 -> 58;
            case 60 -> 29;
            case 61 -> 5;
            case 62 -> 53;
            default -> 2;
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
        ListHudElement.I[n3] = new String(cArray);
        return n3;
    }

    private static void k() {
        Object[] objectArray = H;
        H[0] = ".*+14i20)m.}\"3b|)n$v?z2h(6+1\u0015y5,%q!";
        objectArray[1] = Boolean.TYPE;
        ListHudElement.I[1] = "java/lang/Boolean";
        objectArray[2] = "\r953&[\u0011#7o<O\u0001 |~8G\u0007%&35^\u000be4x5Z\u0017973<[\u0006e\u001et'Z*>6X8K\u000f.<i";
        objectArray[3] = "n!<\u001cXEr;>@BQb8uQEBd}(W^Dh=<\u001co^t>\bW^Dh=<";
        objectArray[4] = "\u0017\u0014G3kR\t\u001c]|\nE\u0017\u0010R&6";
        objectArray[5] = "}z&q/{vu7>Nu}~3d";
        objectArray[6] = "93\u0004\u001ebl%)\u0006Bxx5*MS|p3/\u0017\u001eqi?o\u0010Udm?/\u0004\u001eSv:.\u0011cum\"(\rW";
        objectArray[7] = "\u0001!\u0011>mQ\n.\u0000q\u0001R\u0004,\u0002>-";
        objectArray[8] = Integer.TYPE;
        ListHudElement.I[8] = "java/lang/Integer";
        objectArray[9] = "XnJ\u001d(!FfPR`!\\lH\u0015i:\u001cMS\u0013j1Sao\tv$^fY\u000e";
        objectArray[10] = "\nZ\u000f8\u0011I\u0016@\rd\u000b]\u0006CFu\u000fU\u0000F\u001c8\u0002L\f\u0006\u000es\u0002H\u0010Z\r8\u000bI\u0001\u0006 c\u0007y\tM\u0005s\rH";
        objectArray[11] = "v\\";
        objectArray[12] = "h`\u0019IInvh\u0003\u0006+rqu";
        objectArray[13] = "m$\u001c\\!eq>\u001e\u0000;qa=U\u0011<bgx\b\u0017'dk8\u001c\\\u0011\u007fm:\u001e\u0013=Cg\"\u000f\u001b=w";
        objectArray[14] = "\u0005ca\u0007'G\u0019yc[=S\tz(J9[\u000f\u007fr\u00074B\u0003?`L4F\u001fcc\u0007=G\u000e?J@&F\"dbl9W\u0007th]qq\u0005}i[\u0018]\u000et";
        objectArray[15] = Void.TYPE;
        ListHudElement.I[15] = "java/lang/Void";
        objectArray[16] = "^!pyTTB;r%N@R894IST}q2GUD!ryogT2c\"TDr<y1OFD!v5JD";
        objectArray[17] = "\u0003\u0010.&\u0011r*)2<\u0013.0=\"?X?7.$z\u00059,((:\u0011r\u000b95 \u001f2?g";
        objectArray[18] = "H|k\u0016U<CszY)%Ls|\u0015\u00175";
        objectArray[19] = "BMCIU.IBR\u00066#\\O]m\u0003!M\\AA\u0014,";
        objectArray[20] = "us\u000bH|\u0001ii\t\u0014f\u0015yjB\u0005b\u001d\u007fo\u0018Ho\u0004s/\n\u0003o\u0000os\tHf\u0001~/ \u000f}\u0000Rt\b#b\u0011wd\u0002\u0012*'us\u0018\u000f`\u0013Wn\b\u0003";
        objectArray[21] = "S~;+\bFOd9w\u0012R_grf\u0015AY\"?j\u0017^]b8+\nASo9v\tZRkrF\u0015^Qm2a*ASo9v\tZRk\u000fl\u0014X";
        objectArray[22] = "F\u0000'2I|M\u000f6}4d^\b?4";
        objectArray[23] = "\"\\\u000fN9l>F\r\u0012#x.EF\u0003'p(@\u001cN*i$\u0000\u000e\u0005*m8\\\rN(v C\t\u000e/7,\\\u000fN\u000ew.F\t\u000e?K(H\r\u0012.w.K";
        objectArray[24] = ";fEK\u0010L'|G\u0017\nX7\u007f\f\u0006\u000eP1zVK\u0003I=:D\u0000\u0003M!fGK\nL0:j\u0010\u0006|8qO\u0000\fMpUN\f\u0005W9qL\u0011";
        objectArray[25] = "JNd}4NVTf!.ZFW-0*R@Rw}'KL\u0012e6'OPNf}.NA\u0012O:5OmIg\u0016*^HYm'bwLOw\u001a2^H";
        objectArray[26] = "_\u001fG\u001d\u001a9C\u0005EA\u0000-S\u0006\u000eP\u0007>UCA]\u0001!Q\u0019I\\\u0006bq\u0003I^\t8Y\u0002N";
        objectArray[27] = "}lQN\u0016\u0018\u007fr\u0018-\u001d\u0003`wNS\u0004EtMB\u0001\u001f\u001c";
        objectArray[28] = "7t_+\"Z<{NdAW)}";
        objectArray[29] = Double.TYPE;
        ListHudElement.I[29] = "java/lang/Double";
        objectArray[30] = "Pv?\t\u0000~Ll=U\u001aj\\ovD\u001ebZj,\t\u0013{V*>B\u0013\u007fJv=\t\u001a~[*\u0014N\u0001\u007fwq<b\u001enRa6SV9";
        objectArray[31] = "Yg";
        objectArray[32] = ")2P5>05(Ri$$%+\u0019x ,#.C5-5/nE~\"!#2\u0019I)+\"%EX#+2%Oo";
        objectArray[33] = Float.TYPE;
        ListHudElement.I[33] = "java/lang/Float";
        objectArray[34] = "f\u001c<R\u00001d\u0002u1\u000b*{\u0007#O\u0012lo";
        objectArray[35] = "nE?7K}pM%x&giT($\u0004|kV";
        objectArray[36] = ";\u0005b,\r/'\u001f`p\u0017;7\u001c+a\u001331\u0019q,\u001e*=Ywg\u0011>1\u0005+d\u00104 YLD\u00104 %`l\u001b?&\u0012w";
        objectArray[37] = "\u000b\u0002\\v+d\u0017\u0018^*1p\u0007\u001b\u0015;5x\u0001\u001eOv8a\r^N1we\f\u0015V=wX0\u0018^5<\\\u0005\u001eZ?<c";
        objectArray[38] = "(\u0000\nf|Z(\u0000\u001d:pU2K\u001d$p@5:J{&";
        objectArray[39] = "i%\u0005u\u001fzu?\u0007)\u0005ne<L8\u0001fc9\u0016u\f\u007foy0.\u001egc%*:\u000edG\u0007+";
        objectArray[40] = "{\u00145o{a{\u0014\"3wna_\"-w{f.rp&";
        objectArray[41] = "m7v8\n,q-td\u00108a.?u\u00140g+e8\u0019)kkVz\u0017;c)b";
        objectArray[42] = "!\u0017";
        objectArray[43] = "8sVMc*8sA\u0011o%\"8A\u000fo0%I\u0015W8";
        objectArray[44] = "\u0007\u0016Gk\u000fy\u0007\u0016P7\u0003v\u001d]P)\u0003c\u001a,\u0005vZ";
        objectArray[45] = "@\n=u>\u0017^\u0002':Q\u0010X\n2Xy\u0011^";
        objectArray[46] = "vy\u00199q\u0007vy\u000ee}\bl2\u000e{}\u001dkC_\"*_";
        objectArray[47] = "\u000f\u0014Z\u000bVN\u0011\u001c@D\u001eN\u000b\u0016X\u0003\u0017UK%^\u000f\u001cR\u0006\u0014X\u000f";
        objectArray[48] = "\f\u001d1\u0014On\u0012\u0015+[(o\u0003\u000e&\u0001\u000ei";
        objectArray[49] = ",u'tw`0o%(mt ln9i|&i4tde*)3#va&jn\u0013M`'J!4dr&u";
        objectArray[50] = "~>\u0018}\u0018fzv\u0016nwqlbj'\u000frfn\u0005f\u0010 :\u000e\u0018a\trxd\f!\u001c\u0018";
        objectArray[51] = "\u0016K#\u007f&U\u0012\u0003-lIF\u0011\u00068z2+S\u0003;x)D\u0012\u001ci$IY\u0015\u0005;f#MU\u0010Q";
        objectArray[52] = " |-,Cx*}:~8o7=\u0014:TE3'=(UzZ0;7Ed8 9'T\u0000";
        objectArray[53] = "V>eQ\u001fH\u0007%,)K\u001a@\u0019~MY\u001a<|oCB\u0017S=p\u0011\u001ew";
        objectArray[54] = "&$_t`bh\"\\9Yvw#r!!ms\u0016_!>rw3;7$sp'Q#df\u001ac@!h4u-F\"%\r";
        objectArray[55] = "\u000b\u0018gTyi\u001fZn\u0016\u0012|\u001f[B\u0010~^\u001eF~\nhH\u0019]o\u0000t\u0013\u000b\\`Q~\"\f_|\u0015\u0012";
        objectArray[56] = "h ;C\u001c}'5)G$w97?:\u0019w1<8C\u001db;\"R";
        objectArray[57] = "\u0002\u000b\u0016=7S\u0000CXhNW\u0017F<-4Y\u001cU80\"D\u001a:\t.3\u0004\bJ]/+[zY\rn'^\u0001DY#?8";
        objectArray[58] = "\u001ej\u0005#6,Pa\u00123\u0007\u0111 fS2k4\u001bd\u0003vkN";
        objectArray[59] = "QsiAs'\u0002e4\u0005Js\u0005xe\u00160mh-j\u00123.\u0019b\u007f\u00007";
        objectArray[60] = "G%\u0012ELR\t#\u0011\buR\u0016\"(\u001d\u0011@\u0016\u00049>u\u0000\u00007\u000f\u001e\f\u0004\u0015=\u0011t";
        objectArray[61] = "4\u0005 \u0006w\u0013{\u00102\u0002O\u0018i\u0005.\u0001\"b9\u001b \u0006%\u001b=\u000e*\u0018OY|\n/\u001f \u0018cXs\u007f";
        objectArray[62] = "-{eYY\u00018<\"\be\n6m=Z2]i0f6\u0018\u0006;9?S\u0003\u001d4m";
        objectArray[63] = "!`_,%Zrv\u0002h\u001c\u0002~o\\\u007f`\n\u007fhB\u0016-Qr?_\u007fb\u0017rv";
        objectArray[64] = "{\fcj\u007f\u0018y\u0003p8GY,OE4<C+R\u007f4;SA\rxl\u007fE&Pu6#\"{\fcj\u007f\u0018y\u0003p8G";
        objectArray[65] = "$\u00023\u0015Guw\u0014nQ~\u02ed\u001d\\0F\u0007|l\u0013%T\u0003";
        objectArray[66] = "`\fksC\t#H|~y\u0013:S~}\u0010\u001f\u0003]~m\u0014y/Idz\u0001\u0013;\tq\u0010";
        objectArray[67] = "\u0015\u0014O\u001cq\u0015Z\u0001]\u0018I\u0005Y\u001c\\\f5\u0003_qV\u0003)_J\u001f\u001c\u000fu]%";
        objectArray[68] = "\u000eq6tM`\u0004p!&6w\u00190\u0013\u007f[}\u0019\t&y_w\u00196Of\t}M'5rKt\u000fL";
        objectArray[69] = "o=Y?V;>&\u0010G\u0189\u0004w9U-\u0015ncy@G\u0004x| O.\u000bkn|+";
        objectArray[70] = "\u00139\f\b\u0011a\u00010R\u000bk!\u0014;\u000b\u0013\u00176\u0003\u000f\u0007\u0014\u0017:\u001f;\u0011h\u0000d\u001ao\u000e\u0007P=D,j\u0001\u0017\"\u001d0\u0003\u000e\u00040AT";
        objectArray[71] = "\u0015p\u001c\fg1FfAH^zAx\u0016[$DMe\u00066;k\u0014$\u0003\r5jU%z_\"yHz\u0013P1k\u0014\u001e";
        objectArray[72] = "T\u001a~a<\u0016V\u0015m3\u0004K\bnf7bC\u0003%m&t\u0012_Bffu\u0017n\u001f9&;\u0014T\u001d65i,";
        objectArray[73] = "6/1\u001ex)4g\u007fK\u0001.4w?)}8/x/ro=3\"2\u0002;<+}@\u0011k}'x;\f?0?\u001e#\u0018>+(e>Ls3N#;\u001bx(7'.\u0011fB-t\u007f\u001bg90 2\u0003\u0001";
        objectArray[74] = "U\u0001\u0007\u0015\u001e\fHFVSxL8\u0011\u0018QD\u0012HE\u0019I\u001b`V\u0000\u001a\u0010\n\u0010\u0002\u0001\u0002Ox";
        objectArray[75] = ")<\u001bB8{5p\u001eGIkG\"\u001cYu57v\u001dA*G)3\u001e\u0018;7}2\u0006GI";
        objectArray[76] = "D&O%}^\u00170\u0012aD\u0000\u00104v~(\u0013\u001dHJu{\u0006\u001b3W!6\u001e}";
        objectArray[77] = "\u0011\u0003T|=\u0016@\u0018\u001d\u0004\u0507)\t\u0007Xn~C\u001dGM\u0004";
        objectArray[78] = "3.%K\u000f8}%2[>5`\"\rCX&W3%HS `$C\\\u000f+a'(^Ge4^";
        objectArray[79] = "\u0015.gl\u0013M\fz:miP*=dn\u0002\u001c4+}>\u000e\u0006\u001en\u007fo\u0012\u001c\u001c8e{\u0002\u001f])as\u0004\u001a\rnlj\bP\u001f/ln\u0014\u0006\u001cneo\u0005P1?i_\r\u0011\u0014/cnE5\u0015#jt\f\u0011\u0017>\u0005nY\u0002\u001d8>l\tF\u001d";
        objectArray[80] = "4A(X#\u00016\u0002+\u001e\u001d\u01d6TDh\rpC(\\l\u001bts";
        objectArray[81] = "#\u0017\u001e=g}l\u0002\f9_v~\u0017\u0010:2M}r\u0007z?sv\u000f\u0014&&k\u0013\u0000\n:5ty\u0014J/_";
        objectArray[82] = "+\u001d\u0004V\u0004\u0007hY\u0013[>\t\u007fA\bXy\u0019\u0016W\bKT\u000f|CH^>J.T\u0016\u000fN\tjC\u001b5";
        objectArray[83] = "\tC?Mj[ZUb\tS\u0005]Q\u0019\u001a2\u0005PQY\u00149UYK\"\tm\u0018A-";
        objectArray[84] = "?C\u0005#sW1BD\"\n\u0014=SP\u0019k\u0010f\u0012V&i\u0010<\u0013=";
        objectArray[85] = "GB\u0002\u0001bs\bW\u0010\u0005Zm\u001a[kE!k\u000eM\u0012A4a\u0010'P\u00000d\u0017H\u0011\u001fb8w";
        objectArray[86] = "v'Dt\u0019~%1\u00190 \u0170O5\u00120L5t7BtLO&5[*D&)&Iv ";
        objectArray[87] = "\u001d\u0018TCa\u0014\u001f\u0018\u000eB\nW\u0006\r\u000e\u0002nB\u0000\th\u001fjD\u0000\u001b\u0012\u0010o\u001a\u0012d\u000e\u0019eW\u0003\u001e\u0001\u001c;E|\u0002\u000b\u0000a\u001a\u0013\u000f\f\u0012c+";
        objectArray[88] = "~m?M\u0017\u0001-{b\t.ZGo9\u0006\u0015P=|2\u0012U0+c(LNJ8h<\f.";
        objectArray[89] = "CL?F;2QP?TT\u0012bm\fa\u0013\u0019ut\u0015j\u0015\u001dfyMF%$CR)T9$Q";
        objectArray[90] = "9|\u007f?R#;|%>9d%{#@P`\"a3\u0005X`d:(:Z`>;C";
        objectArray[91] = "`L\u0002-,HxH\u0014)\u001c[r\r4<fUy\u001eo.cI#\u0003\u001fzbQ|q";
        objectArray[92] = "\u0004ny\u0004h\u0017\u0006-zBV\u0019\u0005\u007fg<?\u0019\u001dp`U0\n\u000f,\u0004";
        objectArray[93] = "O]6 \u0019~D\u001d0usIh1\u0012X6Tu,\u0001_/\u0003O]6 \u0019~D\u001d0u";
        objectArray[94] = "\u001e2%/TE\u001cq&ijX\u00134\u0011q\u000bR\u001749p\f7\u001f#9m\tN\u001e'=lj";
        objectArray[95] = "ZU\"5\u0014;XUx4\u007f|\\Q[f\u0003~ZY\u001en\u00038\u0001B!l\u0003b\u0000)";
        objectArray[96] = "\th\u0018`\u0001\rK8\u001a$a\u001a_(\u00028\u001b\rt6\u0019\u001f\u001c\u0004VQD!\u000b\u0006R>\u0005>YZ2j\u00073\u0007\u0000]+\u0018a[`";
        objectArray[97] = "!3`tm?*sf!\u0007/8~q/|Bz{r-g-;d q\u00070<}r3m$|h\u0018";
        objectArray[98] = "e7\u0010};Ew+\u0010oTJn#\u001ax.Hu!\u0018\u00113_j~\bimN6\u007f";
        objectArray[99] = "1+\u000f cEmy\u0001'\u0001B93\u007f~k\u0014:.\u0004c?Y\"H\u001cw>B53\u0001#sZS";
        objectArray[100] = "(ZE\\j\u0016=\u001d\u0002\rV\u001d3L\u001d_\u0001Jm\u001bE3*\b5PFZh\u0015mH";
        objectArray[101] = "*\u0007\u001f`b\u0010y\u0011B$[[~\u0012\u001e '!z\u0015\u0000>?Hu\u0006\u0012b[";
        objectArray[102] = "\u001a!Tj+-I7\t.\u0012\u013e#rI9kvZv\\3u";
        objectArray[103] = "M?\u001d\u0003\u0005Z\u00039\u001eN<N\u001c8'SGT\u001b%\u001dS@Dqz\u001a\u000b\u0004R\u0016'\u0017QX5M?\u001d\u0003\u0005Z\u00039\u001eN<";
        objectArray[104] = "kS\u001cr\u007f}!_@p\u0010uvE\u0000I+kqS\u001c&jt#\u000f|";
        objectArray[105] = "os\u0012y^\u000e3!\u001c~<\u0005d`b'V_dv\u0019:\u0002\u0012|\u0010\u0001.\u0003\tkk\u001czN\u0011\rs\b{U\u0006vn\\6M`";
        objectArray[106] = "n\u0019+v|ClZ(0B^c\u001f\u0016##^n\u001fV-(\u000eg\u0005-0|C\u007fc";
        objectArray[107] = "M6\u0013P\u001b\u001c\u0002#\u0001T#\f\u0006\u001e\u001fQ_\u001c}!\u0007WI\u0015\u00175GB#";
        objectArray[108] = "p(\u0006\u001f*h#>[[\u00132.\"\u0007_V>%+`\u001f,!v~Z\u001d#2$";
        objectArray[109] = "\r\u001e\"r\u0014FC\u00155b%K^\u0012\ryDKU\u000b){Y$S^<\"OYX\u001e:w%";
        objectArray[110] = "h)]\f \u0015\"%\u0001\u000eO\u001bq4{Z?\u0007\u0018=@I%\u0003r)\u0000\\O";
        objectArray[111] = "-1\r]0ic:\u001aM\u0001d~='Szsw(\u001athn~A\u0005M|7a1QLdh\u0013";
        objectArray[112] = "IV.E`\u001dYT>T\u0004\u001eCe>Ua\u0012s^:_~$I_5Uh\u007fJD R|\u0015^\u000458";
        objectArray[113] = "\u0005Q\u0019A\"u\u0010\u0016^\u0010\u001e~\u001eGABI)@\u0017\u0018.gk\u001d\u0016I\u001f`h\u0001R";
        objectArray[114] = "P]\u0019(N`[\u001d\u001f}$zJ\u0001\u0000qMy0P\u001a~]wIT\u000ftC\u001d";
        objectArray[115] = "s34@+\u007f %i\u0004\u0012!'!\u0019\u001dw6#';\u0006u4J:,\u0019*$2d=E+N";
        objectArray[116] = "\u000fH,y:\u0018\\^q=\u0003\u053c6E |jOMXt1r";
        objectArray[117] = "@=\bs-,K}\u000e&G\u001bgQ,\u000b\u0002\u0006d@>\u0010G1\u0010uO&::Ps\u001a";
        objectArray[118] = "\u00032Oz+oP$\u0012>\u0012%]&U\u0005u2W\\\u0013\u007fja\u0002f\u0011py3";
        objectArray[119] = "lK&^)\u001f?]{\u001a\u0010U5B=\u0000|g(Y'\u0001yR4N)\u0000t_\u000fH;\u0003jRUW=\u001azV?C}\u000f\u0010";
        objectArray[120] = "\u0017[\u0011jO\u0007XN\u0003nw\u001fKRx(\u000f\u001cA^\u0017i\u0010N\u001d>\nn\t\u001c_T\u001e.\u001cv";
        objectArray[121] = "X<tG\u001bu\u000b*)\u0003\"/\u00066u\u0007\"x\u001a6#DM6\u001c5n";
        objectArray[122] = "\"I\u0011\u000foc#M\u0015\u000e\fu.^p\u0016f%*D\u000b\u000b2h2\"";
        objectArray[123] = "_q\u0016+; ]2\u0015m\u0005=Rw4ri._\u000b\by:;Yp\u0015-w#?";
        objectArray[124] = " Z\u007f\u001c\u007f\u0013\"\u0019|ZA\u001b-FnI;a%K:\u001e8Z+J{\u001fA\\;I{N8X.Ce$(\u001d9DfM'\u000e+\u0018\u0002";
        objectArray[125] = "\u0017\tSJ)\u0015@\u001dQDB2w4yc\u00035&CKE.\u0015M\u0014_G ";
        objectArray[126] = "8y\fQ:OkoQ\u0015\u0003\u0143\u0001t\u0000Tj\u0018ziT\u0019r";
        objectArray[127] = "PA\u001cm#B\u0003WA)\u001a\u00b0i]\u0007)p\u000b\u0003IG<";
        objectArray[128] = "a$\n|ojclD)\u0016nti5wp}Yx\u001a\u007fv}\u0019v\u0011/\u007fgbkEbg\u0001";
        objectArray[129] = "A\u0002N7\u0010+TCNej0Q}P'V:\u0006\u0018E`\u0011k";
        Object[] objectArray2 = objectArray;
        objectArray[130] = "h\u0017B9aG'\u0002P=YM?\bW@>H;JA8`YgK+)%O<\u0016B&6]`r";
    }

    private static Class P(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListHudElement.O(l, l2);
            object = H[n];
            try {
                if (!(object instanceof String)) break block2;
                ListHudElement.H[n] = clazz = Class.forName(I[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field u(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field v(Class clazz, String string, Class clazz2) {
        Field field = ListHudElement.u(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListHudElement.v(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field Q(long l, long l2) {
        int n = ListHudElement.O(l, l2);
        Object object = H[n];
        if (object instanceof String) {
            String string = I[n];
            int n2 = string.indexOf(8);
            Class clazz = ListHudElement.P(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListHudElement.P(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListHudElement.u(clazz3, string2, clazz2)) != null) {
                    ListHudElement.H[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListHudElement.v(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListHudElement.H[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListHudElement.P(376120745580098L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method u(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method v(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ListHudElement.u(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListHudElement.v(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method R(long l, long l2) {
        int n = ListHudElement.O(l, l2);
        Object object = H[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = I[n];
                int n3 = string2.indexOf(8);
                clazz3 = ListHudElement.P(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListHudElement.P(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListHudElement.u(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListHudElement.H[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListHudElement.P(376120745580098L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListHudElement.v(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListHudElement.H[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListHudElement.P(376120745580098L, 0L);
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

    private static MethodHandle k(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ba' || c == '\u00c1' || c == 'g' || c == '\u00dc') {
                field = ListHudElement.Q(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ba' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c1' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'g' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListHudElement.R(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ce' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'L' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object k(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListHudElement.k(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite p(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/ListHudElement" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListHudElement.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ListHudElement.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle2() {
        try {
            return MethodHandles.lookup().findStatic(ListHudElement.class, "k", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

