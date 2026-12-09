/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 */
package org.rusherhack.client.impl;

import com.google.common.collect.ImmutableMap;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_332;
import net.minecraft.class_7469;
import net.minecraft.class_7591;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventMouse;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.system.INotificationManager;
import org.rusherhack.client.api.ui.notification.RenderableNotification;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.RenderableNotificationImpl;
import org.rusherhack.client.impl.HUD;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.notification.type.LivingNotification;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.local.LocalAccess;

public final class NotificationManagerImpl
implements INotificationManager,
IRenderable2D,
Globals {
    private final List<LivingNotification> field235;
    public static ImmutableMap<NotificationType, IGraphic> field148;
    private final List<RenderableNotification> invoke43;
    private final Queue<Runnable> string41;
    private static final byte[] field405;
    private static int[] field153;
    private static final long b;
    private static final String[] h;
    private static final String[] i;
    private static final Map j;
    private static final long[] k;
    private static final Integer[] l;
    private static final Map m;
    private static final Object[] r;
    private static final String[] s;

    public void decode2(RenderableNotification iRenderable2D) {
        long l = b ^ 0x96022C27F1AL;
        NotificationManagerImpl c_0954A2 = iRenderable2D2;
        IRenderable2D iRenderable2D2 = iRenderable2D;
        iRenderable2D = c_0954A2;
        ((NotificationManagerImpl)iRenderable2D).invoke43.add((RenderableNotification)iRenderable2D2);
    }

    private /* synthetic */ void lambda$send$1(class_2561 class_25612, NotificationType notificationType, int n) {
        int n2;
        NotificationType notificationType2;
        class_2561 class_25613;
        RenderableNotificationImpl c_E26028;
        RenderableNotificationImpl c_E260282;
        NotificationManagerImpl c_0954A2;
        NotificationManagerImpl c_0954A22;
        block3: {
            int n3;
            block2: {
                long l = b ^ 0x755884E05042L;
                n3 = n;
                c_0954A22 = this;
                try {
                    RenderableNotificationImpl c_E260283;
                    c_0954A2 = c_0954A22;
                    c_E260282 = c_E260283;
                    c_E26028 = c_E260283;
                    class_25613 = class_25612;
                    if (notificationType != null) break block2;
                    notificationType2 = NotificationType.INFO;
                    n2 = n3;
                    break block3;
                }
                catch (class_151 class_1512) {
                    throw NotificationManagerImpl.a(class_1512);
                }
            }
            notificationType2 = notificationType;
            n2 = n3;
        }
        c_E260282(class_25613, notificationType2, n2, c_0954A22);
        c_0954A2.field584(c_E26028);
    }

    public void string16(class_2561 object, int n, class_2583 class_25832, int n2, boolean bl) {
        long l = b ^ 0x3BB649E0496L;
        NotificationManagerImpl c_0954A2 = object2;
        Object object2 = object;
        object = c_0954A2;
        try {
            if (bl) {
                RusherhackImpl49.field591.info(object2.getString());
            }
        }
        catch (class_151 class_1512) {
            throw NotificationManagerImpl.a(class_1512);
        }
        try {
            if (Globals.mc.field_1687 == null) {
                return;
            }
        }
        catch (class_151 class_1513) {
            throw NotificationManagerImpl.a(class_1513);
        }
        ((NotificationManagerImpl)object).string41.add(() -> NotificationManagerImpl.lambda$chat$2((class_2561)object2, n, class_25832, n2));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public NotificationManagerImpl() {
        long l = b ^ 0x55BA430B58D1L;
        NotificationManagerImpl c_0954A2 = this;
        NotificationManagerImpl c_0954A22 = c_0954A2;
        c_0954A2.field235 = new CopyOnWriteArrayList<LivingNotification>();
        NotificationManagerImpl c_0954A23 = c_0954A2;
        c_0954A22.invoke43 = new CopyOnWriteArrayList<RenderableNotification>();
        NotificationManagerImpl c_0954A24 = c_0954A2;
        c_0954A2.string41 = new ConcurrentLinkedQueue<Runnable>();
        try {
            long unused0 = 0xB796AC80B8BF809L ^ l;
            long unused1 = 0x63421B6F07B499B2L ^ l;
            long unused2 = 0x136D76C46B584EF7L ^ l;
            long unused3 = 0x75861AE4DFF7DD92L ^ l;
            long unused4 = 0x12A4C5206B84E5B4L ^ l;
            field148 = ImmutableMap.builder().put((Object)NotificationType.INFO, (Object)new VectorGraphic("rusherhack/graphics/notices/info.svg", (int)112, (int)126)).put((Object)NotificationType.WARNING, (Object)new VectorGraphic("rusherhack/graphics/notices/warning.svg", (int)128, (int)128)).put((Object)NotificationType.ERROR, (Object)new VectorGraphic("rusherhack/graphics/notices/error.svg", (int)128, (int)128)).put((Object)NotificationType.HINT, (Object)new VectorGraphic("rusherhack/graphics/notices/hint.svg", (int)128, (int)128)).put((Object)NotificationType.DEBUG, (Object)new VectorGraphic("rusherhack/graphics/notices/warning.svg", (int)128, (int)128)).build();
            try {
            }
            catch (Throwable throwable) {}
        }
        catch (Throwable throwable) {
            long unused5 = 0x65EE2DD216E0D7FDL ^ l;
            Object[] objectArray = new Object[3 & 5];
            objectArray[5 >> 3] = throwable;
            RusherhackImpl49.field591.error("Failed to load notification icons.", objectArray);
        }
        try {
            if (RusherhackImpl49.field625) {
                RusherhackImpl49.field381.invoke113().register(() -> {
                    l = b ^ 0x4603987EBEB7L;                    long unused0 = 0x4F400131F0E2F083L ^ l;
                    this.decode2(new RenderableNotificationImpl((class_2561)class_2561.method_43470("This is a test notification."), NotificationType.values()[new Random().nextInt(NotificationType.values().length)], this));
                }, (IKey)((Object)((IBindable)((Object)new KeyboardKey((int)296)))));
            }
        }
        catch (Throwable throwable) {
            throw NotificationManagerImpl.a(throwable);
        }
        RusherhackImpl49.invoke132.subscribe(c_0954A2);
    }

    private static void string14(class_2561 class_25612, int n, class_2583 object, int n2) {
        long l = b ^ 0x44FFAB72859BL;
        int n3 = n2;
        class_2561 class_25613 = class_25612;
        if (NotificationManagerImpl.g("\u00de", (Object)NotificationManagerImpl.g("I", (long)-6454802292881345238L, (long)l), (long)-6453055736346257263L, (long)l) != null) {
            long unused0 = 0x21CD417C26D3B7E5L ^ l;
            long unused1 = 0x1B468FEE7F4440CL ^ l;
            class_7591 class_75912 = new class_7591(n, null, (class_2561)((Object)NotificationManagerImpl.g("\u00fd", (Object)NotificationManagerImpl.g("\u00fd", "RusherHack", (long)-6453184920554752131L, (long)l), (long)-6450535601725009062L, (long)l)), (String)((Object)InputBuilder.$("f\\GAQ[|HWB")));
            long unused2 = 0x6ACCE2FBCCD1BBDAL ^ l;
            long unused3 = 0x430140D8F21B9499L ^ l;
            object = NotificationManagerImpl.g("\u00e5", (Object)NotificationManagerImpl.g("\u00e5", (Object)NotificationManagerImpl.g("\u00fd", (Object)NotificationManagerImpl.g("\u00fd", "\u001a", (long)-6453184920554752131L, (long)l), (long)-6450535601725009062L, (long)l), (Object)NotificationManagerImpl.g("\u00e5", (Object)NotificationManagerImpl.g("\u00fd", "rusherhack", (long)-6450535601725009062L, (long)l), (Object)object, (long)-6450742694936286009L, (long)l), (long)-6449698293597692173L, (long)l), (Object)NotificationManagerImpl.g("\u00fd", (Object)NotificationManagerImpl.g("\u00fd", "] ", (long)-6454022336816659863L, (long)l), (long)-6450535601725009062L, (long)l), (long)-6449698293597692173L, (long)l);
            CallSite callSite = NotificationManagerImpl.g("\u00fd", (Object)NotificationManagerImpl.g("I", (long)-6466303363380267830L, (long)l), (int)256, (long)-6465143843924227089L, (long)l);
            NotificationManagerImpl.g("\u00e5", (Object)NotificationManagerImpl.g("\u00fd", (Object)callSite, (long)-6465879488419934135L, (long)l), (int)((CallSite)NotificationManagerImpl.g("I", (long)-6466303363380267830L, (long)l)).length, (int)n3, (long)-6452076331895647241L, (long)l);
            class_7469 class_74692 = new class_7469((byte[])callSite);
            NotificationManagerImpl.g("\u00e5", (Object)NotificationManagerImpl.g("\u00e5", (Object)NotificationManagerImpl.g("\u00de", (Object)NotificationManagerImpl.g("I", (long)-6454802292881345238L, (long)l), (long)-6455394805344105844L, (long)l), (long)-6451408949898763774L, (long)l), (Object)NotificationManagerImpl.g("\u00e5", (Object)object, (Object)class_25613, (long)-6449698293597692173L, (long)l), (Object)class_74692, (Object)class_75912, (long)-6465830268156657890L, (long)l);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    @Subscribe
    private void field374(EventMouse$Key object) {
        block11: {
            int n;
            block10: {
                long l = b ^ 0x1E3BE32EE427L;
                int[] nArray = NotificationManagerImpl.invoke68();
                NotificationManagerImpl c_0954A2 = object2;
                Object object2 = object;
                object = c_0954A2;
                try {
                    try {
                        n = ((EventMouse$Key)object2).getAction();
                        if (nArray != null) break block10;
                        if (n == 3 >> 1) {
                        }
                        break block11;
                    }
                    catch (class_151 class_1512) {
                        throw NotificationManagerImpl.a(class_1512);
                    }
                    n = ((EventMouse$Key)object2).getButton();
                }
                catch (class_151 class_1513) {
                    throw NotificationManagerImpl.a(class_1513);
                }
            }
            if (n == 0) {
                Iterator<RenderableNotification> iterator;
                Iterator<RenderableNotification> iterator2 = iterator = ((NotificationManagerImpl)object).invoke43.iterator();
                try {
                    while (true) {
                        if (iterator2.hasNext()) {
                            iterator.next().mouseClicked(((EventMouse)object2).getMouseX(), ((EventMouse)object2).getMouseY(), ((EventMouse$Key)object2).getButton());
                            iterator2 = iterator;
                            continue;
                        }
                        break;
                    }
                }
                catch (class_151 class_1514) {
                    throw NotificationManagerImpl.a(class_1514);
                }
            }
        }
    }

    @Subscribe(stage=Stage.PRE)
    private void string33(EventRender2D object) {
        long l = b ^ 0x425D256A0E6EL;
        NotificationManagerImpl c_0954A2 = object2;
        Object object2 = object;
        object = c_0954A2;
        Object object3 = object2 = ((NotificationManagerImpl)object).string41.poll();
        while (object3 != null) {
            object2.run();
            object3 = ((NotificationManagerImpl)object).string41.poll();
        }
    }

    @Override
    public void chat(class_2561 class_25612, int n, class_2583 class_25832, int n2) {
        long l = b ^ 0x4AAC9DB3DCB1L;
        int n3 = n2;
        NotificationManagerImpl c_0954A2 = this;
        CallSite callSite = NotificationManagerImpl.g("\u00fd", (long)-48327951828877094L, (long)l);
        NotificationManagerImpl.g("\u00e5", (Object)c_0954A2, (Object)class_25612, (int)n, (Object)class_25832, (int)n3, (boolean)((5 >> 2)) != 0, (long)-46999459013022424L, (long)l);
        CallSite callSite2 = callSite;
        try {
            if (NotificationManagerImpl.g("\u00fd", (long)-52183593460177473L, (long)l) == false) {
                NotificationManagerImpl.g("\u00fd", (Object)new int[5], (long)-45080947315250459L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw (Throwable)NotificationManagerImpl.g("\u00fd", (Object)class_1512, (long)-51823297743883837L, (long)l);
        }
    }

    @Override
    public void render(RenderContext object, double d, double d2) {
        block12: {
            Iterator<RenderableNotification> iterator;
            List<RenderableNotification> list;
            int[] nArray;
            block9: {
                block10: {
                    long l = b ^ 0x62978F298A94L;
                    nArray = NotificationManagerImpl.invoke68();
                    NotificationManagerImpl c_0954A2 = object2;
                    Object object2 = object;
                    object = c_0954A2;
                    try {
                        try {
                            list = ((NotificationManagerImpl)object).invoke43;
                            if (nArray != null) break block9;
                            if (!list.isEmpty()) break block10;
                        }
                        catch (class_151 class_1512) {
                            throw NotificationManagerImpl.a(class_1512);
                        }
                        return;
                    }
                    catch (class_151 class_1513) {
                        throw NotificationManagerImpl.a(class_1513);
                    }
                }
                Object object3 = object;
                object3.getRenderer().begin(((RenderContext)object2).graphics(), (IFontRenderer)((Object)((class_332)((Object)object.getFontRenderer()))));
                list = ((NotificationManagerImpl)object3).invoke43;
            }
            Iterator<RenderableNotification> iterator2 = iterator = list.iterator();
            try {
                while (true) {
                    try {
                        if (!iterator2.hasNext()) break;
                        iterator.next().render((RenderContext)object2);
                        if (nArray != null) break block12;
                    }
                    catch (class_151 class_1514) {
                        throw NotificationManagerImpl.a(class_1514);
                    }
                    iterator2 = iterator;
                }
            }
            catch (class_151 class_1515) {
                throw NotificationManagerImpl.a(class_1515);
            }
            object.getRenderer().end();
        }
    }

    public void field584(Notification object) {
        block12: {
            Object object2;
            Object object3;
            block13: {
                boolean bl;
                block11: {
                    long l = b ^ 0x3CF62C9283A0L;
                    int[] nArray = NotificationManagerImpl.invoke68();
                    NotificationManagerImpl c_0954A2 = object3;
                    object3 = object;
                    object = c_0954A2;
                    try {
                        try {
                            try {
                                bl = object3 instanceof LivingNotification;
                                if (nArray != null) break block11;
                                if (bl) {
                                }
                                break block12;
                            }
                            catch (class_151 class_1512) {
                                throw NotificationManagerImpl.a(class_1512);
                            }
                            ((NotificationManagerImpl)object).field235.add((LivingNotification)object3);
                            object2 = object3;
                            if (nArray != null) break block13;
                        }
                        catch (class_151 class_1513) {
                            throw NotificationManagerImpl.a(class_1513);
                        }
                        bl = object2 instanceof RenderableNotification;
                    }
                    catch (class_151 class_1514) {
                        throw NotificationManagerImpl.a(class_1514);
                    }
                }
                if (!bl) break block12;
                object2 = object3;
            }
            object3 = (RenderableNotification)object2;
            ((NotificationManagerImpl)object).decode2((RenderableNotification)object3);
        }
    }

    @Subscribe
    private void field491(EventUpdate object) {
        long l = b ^ 0x3079CB724BD3L;
        NotificationManagerImpl c_0954A2 = object2;
        Object object2 = object;
        object = c_0954A2;
        ((NotificationManagerImpl)object).invoke43.removeIf(LivingNotification::shouldKillSelf);
        ((NotificationManagerImpl)object).field235.removeIf(LivingNotification::shouldKillSelf);
        ((NotificationManagerImpl)object).field235.forEach(ITickable::tick);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void send(NotificationType var1_3, String var2_4, class_2561 var3_6, int var4_7) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [4[TRYBLOCK]], but top level block is 20[SWITCH]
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

    /*
     * Exception decompiling
     */
    private void field219(int var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: CONTINUE without a while class org.benf.cfr.reader.bytecode.analysis.parse.statement.IfStatement
         *     at org.benf.cfr.reader.bytecode.analysis.parse.statement.GotoStatement.getTargetStartBlock(GotoStatement.java:102)
         *     at org.benf.cfr.reader.bytecode.analysis.parse.statement.GotoStatement.getStructuredStatement(GotoStatement.java:116)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.getStructuredStatementPlaceHolder(Op03SimpleStatement.java:550)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:727)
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

    @Override
    public boolean shouldNotifyModuleToggles() {
        long l = b ^ 0x48824E519C44L;
        return (Boolean)HUD.x.getValue();
    }

    public List<RenderableNotification> field454() {
        long l = b ^ 0x438777ED8333L;
        return this.invoke43;
    }

    private static /* synthetic */ void lambda$chat$2(class_2561 class_25612, int n, class_2583 class_25832, int n2) {
        long l = b ^ 0x7FE34DCBAECEL;
        int n3 = n2;
        class_2561 class_25613 = class_25612;
        NotificationManagerImpl.g("\u00fd", (Object)class_25613, (int)n, (Object)class_25832, (int)n3, (long)-8270099809537860526L, (long)l);
    }

    public static void field524(int[] nArray) {
        field153 = nArray;
    }

    public static int[] invoke68() {
        return field153;
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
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

    private static String b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x53CF;
        if (i[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])j.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/NotificationManagerImpl", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = h[n2].getBytes("ISO-8859-1");
            NotificationManagerImpl.i[n2] = NotificationManagerImpl.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return i[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = NotificationManagerImpl.b(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/NotificationManagerImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x24B3;
        if (NotificationManagerImpl.l[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = k[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])m.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    m.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/NotificationManagerImpl", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            NotificationManagerImpl.l[n2] = n3;
        }
        return NotificationManagerImpl.l[n2];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = NotificationManagerImpl.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/NotificationManagerImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int q(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (s[n3] != null) {
            return n3;
        }
        Object object = r[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 50;
            case 1 -> 11;
            case 2 -> 35;
            case 3 -> 0;
            case 4 -> 36;
            case 5 -> 32;
            case 6 -> 46;
            case 7 -> 49;
            case 8 -> 44;
            case 9 -> 37;
            case 10 -> 8;
            case 11 -> 14;
            case 12 -> 20;
            case 13 -> 23;
            case 14 -> 56;
            case 15 -> 6;
            case 16 -> 7;
            case 17 -> 9;
            case 18 -> 30;
            case 19 -> 21;
            case 20 -> 45;
            case 21 -> 33;
            case 22 -> 40;
            case 23 -> 16;
            case 24 -> 54;
            case 25 -> 52;
            case 26 -> 60;
            case 27 -> 48;
            case 28 -> 38;
            case 29 -> 63;
            case 30 -> 43;
            case 31 -> 29;
            case 32 -> 17;
            case 33 -> 39;
            case 34 -> 57;
            case 35 -> 10;
            case 36 -> 15;
            case 37 -> 41;
            case 38 -> 5;
            case 39 -> 47;
            case 40 -> 27;
            case 41 -> 19;
            case 42 -> 24;
            case 43 -> 58;
            case 44 -> 25;
            case 45 -> 28;
            case 46 -> 51;
            case 47 -> 3;
            case 48 -> 55;
            case 49 -> 31;
            case 50 -> 13;
            case 51 -> 34;
            case 52 -> 62;
            case 53 -> 4;
            case 54 -> 22;
            case 55 -> 2;
            case 56 -> 42;
            case 57 -> 26;
            case 58 -> 61;
            case 59 -> 1;
            case 60 -> 12;
            case 61 -> 53;
            case 62 -> 59;
            default -> 18;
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
        NotificationManagerImpl.s[n3] = new String(cArray);
        return n3;
    }

    private static void e() {
        Object[] objectArray = r;
        r[0] = "I\u0016l-\nRU\fnq\u0010FE\u000f%`\u0014NC\n\u007f-\u0011JV\b%\u02a8";
        objectArray[1] = "\u000bF\u00104KU\u0015N\n{)I\u0012S";
        objectArray[2] = "X\u0002Y\u000507F\nCJx7\\\u0000[\rq,\u001c3]\u0001z+Q\u0002[\u0001";
        objectArray[3] = Boolean.TYPE;
        NotificationManagerImpl.s[3] = "java/lang/Boolean";
        objectArray[4] = ":(\bP8T$ \u0012\u001fpT>*\nXyO~\n\u0011_eT=,\f";
        objectArray[5] = Void.TYPE;
        NotificationManagerImpl.s[5] = "java/lang/Void";
        objectArray[6] = "*l],\u000f\u007f&d\\gFs&n]m\u0006>*l\\n\rs=-yo\u0005e=bRn\r](s";
        objectArray[7] = "g\u0010QG*uk\u0018P\fcyk\u0012Q\u0006#4g\u0010P\u0005(ypQu\u0004 op\u001e^\u0005(We\u000f\u0018+8sh\u001bY\u001b";
        objectArray[8] = "kt\u001dQ\u0019%wn\u001f\r\u00031gmT\u001c\u0004\"a(\u001f\t\u000e>p(?\t\u000e>pD\u000f\f";
        objectArray[9] = "kmQ1!|`b@~@rkiD$";
        objectArray[10] = "p\u0017\"o-X\u007f\u0002z[Qz";
        objectArray[11] = "A:][\u0005\u001eN/\u0005oy9";
        objectArray[12] = "f1/G\rHz+-\u001b\u0017\\j(f\n\u0010Olm*\u0000\u0011Y'\u0001!\u0007\u001bph-)\u000e\u001aOK\";\f";
        objectArray[13] = "Z\t\u0012>\u000fUF\u0013\u0010b\u0015AV\u0010[s\u0012RPU\u0017y\u0013D\u001b27y\u0013DT\u0019\u0019u";
        objectArray[14] = "\u00184pc!O\u0004.r?;[\u0014-9.<H\u0012hu$=^Y-r4}s<#n";
        objectArray[15] = "M6^WO\u0017Q,\\\u000bU\u0003A/\u0017\u001aQ\u000bG*MW\\\u0012KjL\rT\u000eQjp\u0017M\u0017V\u0006L\u0010Q\u0006G6";
        objectArray[16] = "x.k`=]s!z/@E`&sf";
        objectArray[17] = "zj<\u001d]guh?\u000e\u001a`i%\t\u0013\u0017qCd?\u000e\u0010q";
        objectArray[18] = "z/5H;uy!mO|wu`\u0013Has";
        objectArray[19] = "a:\n6wEdu:>5I";
        objectArray[20] = "ZabJy6F{`\u0016c\"Vx+\u0007g*P}qJj3\\=p\u0010b/F=j\u0006a&VgvJ[/Tj`\u0016F&F`d\u0003n";
        objectArray[21] = "{\u0000\"~\u0006'g\u001a \"\u001c3w\u0019k3\u0018;q\u001c1~\u042b";
        objectArray[22] = "<fLW-U |N\u000b7A0\u007f\u0005\u001a0R6:G\u00168G:zLW\u0013O4sN\u000b";
        objectArray[23] = "44{8sH(.ydi\\8-2unO>hryuT=/\u007fwuT4(2XnI2 uu`I2)rBxM>";
        objectArray[24] = "\u0018D9J-s\u001d\u000b\r^e|\u0017W*OLo\u0006U:_Pn\u0000@.F";
        objectArray[25] = "\b:";
        objectArray[26] = Integer.TYPE;
        NotificationManagerImpl.s[26] = "java/lang/Integer";
        objectArray[27] = "&\u0014y\u0019\u0002N:\u000e{E\u0018Z*\r0T\u001cR,\bj\u0019\u0019V9\n0\u0137";
        objectArray[28] = "j!b\u000e\u0004\nv;`R\u001e\u001ef8+C\u0019\r`}iO\u0011\u0018l=b\u000e?3j4";
        objectArray[29] = "\u001e97%\n\u0002k\u0019<*\u001bM\n\u00177!\u001f\u0017~";
        objectArray[30] = "R%UK\u001d7Q+\rLZ5]jsKG1K";
        objectArray[31] = "\u0019\b\u0004\u000eN}\u0016\n\u0007\u001d\tz\nG\"\u001d\u000fz\u0016\n\u0006\u0006\u000f`7\u0006\u001f\u000e\t`";
        objectArray[32] = "|V;-:\u0016wY*b@\u0012dX:-v\u0016s";
        objectArray[33] = "\u0018$V\nT\u0002\u0013+GE9\u0002\u00136S";
        objectArray[34] = "Z<";
        objectArray[35] = "%[>\u0016\u0016\u001d9A<J\f\t)Bw[\u000b\u001a/\u0007*]\u0010\u001c#G>\u00167\r>]0V\u0003";
        objectArray[36] = "-@";
        objectArray[37] = "uve\"U-uvr~Y\"o=r`Y7hL#9\u000eu";
        objectArray[38] = ")TZNDO)TM\u0012H@3\u001fM\fHU4n\u001cU\u0011\u0015";
        objectArray[39] = "\u0011(\\L\u00077\u000f F\u0003x7\u001e<O";
        objectArray[40] = "f\u000e>\u0000kZm\u0001/O\u0017Cb\u0001)\u0003)S";
        objectArray[41] = "mB\u0006\\\u0002\u0001mB\u0011\u0000\u000e\u000ew\t\u0011\u001e\u000e\u001bpxAAW";
        objectArray[42] = "kWl\u0010{CkW{LwLq\u001c{RwYvm/\n \u0013";
        objectArray[43] = "\u001cBFOnk\u001cBQ\u0013bd\u0006\tQ\rbq\u0001x\u0005T:3";
        objectArray[44] = "\u0011E\u00108\"\n\u0012KH\u001bu\u0010\u001ef\u0013?j\u0001\t";
        objectArray[45] = "Y%";
        objectArray[46] = "P7u\u0000\u0016+P7b\\\u001a$J|bB\u001a1M\r2\u001fK";
        objectArray[47] = "KP#U*3KP4\t&<Q\u001b4\u0017&)VjdI~";
        objectArray[48] = "q\u0003W\u0004+eo\u000bMKDbi\u0003X\u0016";
        objectArray[49] = "\u0007Z";
        objectArray[50] = "I2";
        objectArray[51] = "'vzY#U'vm\u0005/Z==m\u001b/O:L;E{\f";
        objectArray[52] = "\u00005F#\t0\u00005Q\u007f\u0005?\u001a~Qa\u0005*\u001d\u000f\u0004>\\";
        objectArray[53] = "j\u001aL_:\u0015v\u0000N\u0003 \u0001f\u0003\u0005\u0012$\t`\u0006__)\u0010lFl\u001d'\u0002d\u0004X";
        objectArray[54] = "j\u0001";
        objectArray[55] = "#\r0[iN?\u00172\u0007sZ/\u0014y\u0016wR)\u0011#[zK%Q6\u0016x^?\f8\u0007h\u0015+\n>[Rv%\u0007>\u001bXS-\u000b\u0014\u001avK#\u00112\u001bo";
        objectArray[56] = "\u0011(";
        objectArray[57] = "[^ TW\u0002EV:\u001b6\u0015[Z5A\n";
        objectArray[58] = "2stY\u000b$,{n\u0016f>4~g[Q87|";
        objectArray[59] = "\u001bA";
        objectArray[60] = "V\u0000";
        objectArray[61] = "\u0019\bDe`Z\u0005\u0012F9zN\u0015\u0011\r(}]\u0013TM$fF\u0010\u0013@*fF\u0019\u0014\r?k_\u0013To\"dF\u0018\u001dm$fF\u0010\u0013@*fF\u0019\u0014";
        objectArray[62] = "\tBqw}Q\u0015Xs+gE\u0005[8:cM\u0003^bwfI\u0016\\8\u0012";
        objectArray[63] = "\u0013\nO\u001c;_\r\u0002US\\^\u001c\u0019X\tzX";
        objectArray[64] = "k\u0001\\yQ\u0018\u001e!Wv@W\u007f/\\}D\r\u000b";
        objectArray[65] = "jV!K\u0016njV6\u0017\u001aap\u001d6\t\u001atwlfUH";
        objectArray[66] = "\u007fa";
        objectArray[67] = "W\b";
        objectArray[68] = "\u0019\u0000~1[t\u0005\u001a|mA`\u0015\u00197|Fs\u0013\\wp]h\u0010\u001bz~]h\u0019\u001c7kPq\u0013\\Wp]h\u0010\u001bz~]h\u0019\u001c";
        objectArray[69] = "\u000fy\u0013\u0002GE\u0011q\tM:U\u0011";
        objectArray[70] = ">v3Ax\b\"l1\u001db\u001c2oz\ff\u00144j Ac\u0010!hz\u0490";
        objectArray[71] = "A7YP.h]-[\f4|M.\u0010\u001d3oKkM\u001b(iG+YP\u0019s[(m\u001b(iG+Y";
        objectArray[72] = ")\u0015Z\n$f5\u000fXV>r%\f\u0013G:z#\tI\n7c/IoQ%{#\u0015uE5x\u00077t";
        objectArray[73] = "SLP\r\u0014WOVRQ\u000eC_U\u0019@\nKYPC\r\u0007RU\u0010BJHLSJ^E\u000fA]J^L\b\fn[YG\u0003P]\\[F(MHWQJ\u0005CHWXM";
        objectArray[74] = "n\u0011]\\s8G(AFqd]<QE:uZ/W\u0000zyA4TGwwA4]@:XZ)[H}uT)[AzBL-W\u0015";
        objectArray[75] = ":\u000b\u0000\rN\u001f$\u0003\u001aB2\u000b>\u000e\u0019\u0001";
        objectArray[76] = "yS\b\u000b\u0000\u000fyS\u001fW\f\u0000c\u0018\u001fI\f\u0015diM\u0017Y";
        objectArray[77] = "Xb.t5\tDx,(/\u001dT{g9(\u000eR>,,\"\u0012C>=#7\u0019\u0019U??)\b";
        objectArray[78] = "^| 6!GBf\"j;SRei{<@T 4}'FX` 6\u0011]^b\"y=aTz3q=U";
        objectArray[79] = "~\nGga\u0012b\u0010E;{\u0006r\u0013\u000e*\u007f\u000et\u0016Tgr\u0017xVS0`\u0013t\u0015\u000e\n|\u000b~\nS";
        objectArray[80] = "B_&]1F^E$\u0001+RNFo\u0010/ZHC5]*^]Ao\u027e";
        objectArray[81] = "'jSCI-;pQ\u001fS9+s\u001a\u000eW1-v@CR58t\u001a\u0434";
        objectArray[82] = "H>";
        objectArray[83] = "\u0007D\u0004H\u0000}\fK\u0015\u0007l~\u0002I\u0017H@";
        objectArray[84] = "I qiG\tU:s5]\u001dE98$Y\u0015C<biT\fO|e\"A\bO<qiv\u0013J=d\u0014P\bR;x ";
        objectArray[85] = "\u0005yU.{y\u0018l\r\f:t\u0000j";
        objectArray[86] = "M\\ES&aQFG\u000f<uAE\f\u001e8}G@VS5dK\u0000W\t=xQ\u0000a\u00155`wZK\u0011'";
        objectArray[87] = "Jt\u0001W\u0017O?T\nX\u0006\u0000^Z\u0001S\u0002Z*";
        objectArray[88] = "xg\u000e\u00132-d}\fO(9t~G^/*r;\fK%6c;\u001dD0=9P\u001fX.,Tt\u0007^%4{t\u000bQ%";
        objectArray[89] = "^\t\neA\u001dB\u0013\b9[\tR\u0010C(_\u0001T\u0015\u0019eR\u0018XU\b=V\u0006E\bC(_\u0001T\u0015\u0019eZ\u0006A\u000e\u0019ev\u001eT\u0015\u0019\u0006\\\u001dB\u001eI\u0000V\u0011";
        objectArray[90] = "#Nw\u0012j\u0016?TuNp\u0002/W>_t\n)Rd\u0012y\u0013%\u0012uJ}\r8O>_t\n)Rd\u0012q\r<Id\u0012]\u0015)Rdqw\u0016?Y";
        objectArray[91] = Double.TYPE;
        NotificationManagerImpl.s[91] = "java/lang/Double";
        objectArray[92] = "j!yz-`v;{&7tf8070g`}w:+pw5\u007f7:f+\u001a]86vn2|8:";
        objectArray[93] = "\u001a)\u0016\\\"K\u00063\u0014\u00008_\u00160_\u0011<W\u00105\u0005\\1N\u001cu\u0003\u0017>Z\u0010)_;\u0002[\u001b?\u0014\u00001\\\u0019>C6";
        objectArray[94] = "=h\u001bcL0!r\u0019?V$1qR.R,7t\bc_5;4\u000e(P!7hR\u0004l <~\u0019?[7`^";
        objectArray[95] = "ASI5S]AS^i_R[\u0018^w_G\\i\u000e(\f";
        objectArray[96] = "\u0004h\u001e\u0019KG\u0018r\u001cEQS\bqWTU[\u000et\r\u0019XB\u00024\u000bRWV\u000ehWQV\\\u001f40qV\\\u001fH\u001cY]W\u0019\u007f\u000b";
        objectArray[97] = "\r\bX6e\u0001\u0011\u0012Zj\u007f\u0015\u0001\u0011\u0011{{\u001d\u0007\u0014K6v\u0004\u000bTM}y\u0010\u0007\b\u0011Jr\u001a\u0006\u001fM[x\u001a\u0016\u001fGl";
        objectArray[98] = "SA\u0014cua\u0015^P>\u000b~EE\t:gL\u0014\u0005Yd2\u001bQ\u0007\u0007fn\u007fWI\u000f \u000bg\u0018Y\u00199upD\u0003\u0012]v+QI\u0011-k*OWia7q\u0012\u0000\u001b/s%L9";
        objectArray[99] = "%#MFozezQ[W\u007f!rX4njcrDY<0=rG4)86i\u0018Nia*t ";
        objectArray[100] = "`E5U3\u00166O<CB\n8t\nkBFnFoD'\f?F**";
        objectArray[101] = "9=}MSA06gY)N.'ngG\u007f 9pM)\u001c#gvDDNy9vG)D'/.J[Z'%t HK9nuRVK34\u001f\u0019C\u001d ;rK\u0019C 8\u001f";
        objectArray[102] = "\u001d+\u007f\u0001'M\u00103%\u001dHG@>\"\u001e4PWQr\u000epG\\>\"\u0014%Z-8r\u001d6\u0007\u0012=#\f5=\u0011m)_qO_)}\u0001H";
        objectArray[103] = "N\u0004Cp^N\u0014\u0000Xi=I\u000e\u0016 -T\u000f\u0019\u000bM(B\u0000\u0017j\u001ez\u0003[\u0012\u0007\u001bl\fUsWNp^R\f\rJkG1";
        objectArray[104] = "%5m<\\4b0a~AMv$?\"FM%4` E0|rhxQM%4)\"]+ wi,\u001aM u:y\u0019?n1n' ";
        objectArray[105] = "9\u0014(;,\u000e`\r/:-\u007fz\u00027.9\u0005\u0000V/.2\u00040Va 7N\u0000Sm(nFr\u001d)|0\u007f";
        objectArray[106] = "V\u007fc\nw#\u0017\u007f&\u0005k\u001c\u001f\u0013d\u0004zyPm4\u001ak'\u0005";
        objectArray[107] = "vbm<vV}9 !\u001cEzO~\"q9q?f)#\u0003l=u \u001c";
        objectArray[108] = "\u00124\u0003\u001b`7\u0010f\u001dYjYlE+%hfM5TKj4Sw^";
        objectArray[109] = "nlFXYogg\\L#`yvUrM\u000b'd\u001c\\Gfu>B\\D\u000b\u007f`T\u0004Iya`^^#2t6MQN`.hMR#";
        objectArray[110] = "\u0012egBmDB<m\u0003{6\u00cd\u0006n]-\u000fA::WzS\u0013";
        objectArray[111] = "tBDFF`sMR\tZ\u0018\r}y4\u0001z<RKL\u0006u*\u001dW";
        objectArray[112] = "\u001c\\j\f9#E_eq\u0146E\u001a\u000e'\nguN\u0002tJ{E\u001f\\qK97Q\u0018%\u0015\u0000";
        objectArray[113] = "G_dFj\u000e\u001eFcGk\u007f\u0011Iaqu\u0019\u0002~pY~\u0012\u0004Ig?+\u0002\u0007E`Y.AGK'?";
        objectArray[114] = "8\u0016T{V81Q\u0017}6\u0524V\u0015L,\u0007{&T\u0016%W";
        objectArray[115] = "rUh\fb)t\u001b`J\u0007(f\u0017fPk\u001a1T8\t>My\u0006wZw2m\u0019jQ\u0007";
        objectArray[116] = "X*YA&+\u0010-P\r=\u0017\u000b(\u0006Y!~\u0007\u0011\bY1zau\u0002\r}.\u00114X\u0004-\u0017";
        objectArray[117] = ",\u000e(\\\u0005\u007f$Y|F`P\u000et\u001bc`ssP6I\u0003{$\u0004,";
        objectArray[118] = "m\u0004brP|4\u0007m\u000f\u0279\u001akTmf\u0010+7\u0007uo";
        objectArray[119] = "Q\u000b\u000e\n3n\\ZQ\u0017BiKW\u001c\u0003B/[\u000e\t\n/}\u0001P\t\tBw_FQ\u00040i_L\u000bn#xA\u0007\n\u001c=xK]`R~|\u000b\u000f\u0012\u001c:(U6";
        objectArray[120] = "@CY|\u0007\u000bI\u0004\u001azg\u0498.\u001bYr\u0016\u0011T\u0017\u0019u\nq";
        objectArray[121] = "\rlF\u001fAm\bm\u0015M\"l\u0006w\u0019sH~\u0013w\u000e\bK\"\u0000l\u007fJEw_sN\u0003\\c\u0015n\u007fO\u001eyU4\r\u0001Z-\u000b\r";
        objectArray[122] = "p[i\u001c\u000bz)Xfa\u01bc\u001cs\ti\u001aQf*\u000b!\u0011";
        objectArray[123] = "Xyi.u}Z+wl\u007f\u0013\f?ry haxf..r\f}p! \u0013[%?!}c\u001a\u007f6qD";
        objectArray[124] = "\u0007>1:?bGwxae\\UhoxUm\u00072\n|2<NktknfE\u000f";
        objectArray[125] = "Lj,\u0000!o\u0015i#}\u03f5\tJ<e\u0014|d\u0018f;\u0014\u007f";
        objectArray[126] = "B\u0017u\u00045+\u0005\u0012yF(R\u0016\r${un\u0011Qq\t;*E\u000fH";
        objectArray[127] = "Kf\u0007\u00115g\u00175\u001f\u0018L8\u0015p4\u0011'6r1\u0015\u0011>k\u0018jI\n'VN6\u0013Bu$\u0000rG\u001cL";
        objectArray[128] = "Sv\u0003u\u0019BTy\u0015:\u0005:\u0007m\u000fn\u0003Aj*\u001b9\r[\u0007/\r6\u0003:PwB6^J\u0011-Kfg";
        objectArray[129] = "b(\u000fJ&Dw1\n\u001fL\u0522\u0005o\u0011\u001e}\u001au.K\u0017-#";
        objectArray[130] = "\u001fG\f0(f\u0017\u0010X*MH*-%\u001aMj@\u0019\u0012%.b\u0017M\b";
        objectArray[131] = ":|\u0005Q_Vc\u007f\n,\u02730<,\nE\u001f\u0001`\u007f\u0012L";
        objectArray[132] = "th\u001dd\u0010@(;\u0005mi\u000b a\u0004s\u00040#\u0004Zw\u0003M t\u001fuQ\u001dM>\u0000=XH=\u007fZ4\bq";
        objectArray[133] = "\u001cK\u0012\u0010 l\u0014\u001cF\nEh\t\u0017\u001d\u0006,ks\u001a\u0012\u0010te\u0001\u0004\u0012\u001a.\u000f";
        objectArray[134] = "##E\u007f}^b#\u0000paa\u039eOB|a\u0001v~\t q\u0005g";
        objectArray[135] = "4k}c]\u0006n6gbXyupl|\f\u0003|Aj}\u0002\u0003\r3ha_@kp5$U\u0000\r";
        objectArray[136] = "j\u001b\u001c\u0001\u007f\u00153\u0018\u0013|\u02ecslCVE,O8I\u0001\u0019~s";
        objectArray[137] = "NN]f$mZQ@mTwQ_Ll8E\u0005\u001b\u001c6n\u0012E\u001dB01vCSJvT`QRA{+tNOJ\u000b";
        objectArray[138] = ",9jpE3!h5m4 (c\u007fy4wpn>-F94:`\u0014";
        objectArray[139] = "2!nS'\u001e1}}HV\u0004#\u0001wQ*\u0014Xvq\u0019g\\(7+\u00107e";
        objectArray[140] = "Z\u0013\u00011<eP\u0001Q+CbL\u0011:n*5J\u001cWk<:D}\u00003s:\u0019\rAizj ";
        objectArray[141] = "9-gQ=r\"b9_Of?v\u0003]svx)q\u00137\"&\u0010";
        objectArray[142] = "\u001d\u000fgV\u001e \u001eStMo5\u0010\u0018~E\u0013[\u001d\u000fgV\u001e \u001eStMob\u0010\u0006+R^+\t\u0012aOo1\u001a\u001ea]\u00142F\rz,";
        objectArray[143] = "= *&\u001d)4gi }\u039bSwh:\u001a3)~/y\u001c";
        objectArray[144] = "W\u000f\u001c5(xPM\u0003w\u0010qO\u001c\u0001 G%\u0012J[t\u0010fP\b\u001ctwa\u0012\u0017^";
        objectArray[145] = "B\u001d\u0003G d\u001b\u001fKLCt\u0003\u0012\u0016P.d~N\u001c_ }\u0001\u0014\u0018D9\u001e";
        objectArray[146] = "Yn\u0015zA3^,\n8y1Ml\fd\u0015\u0003\u0019(]<FT\u0019pQi\u001d.]~Po\u0006TYn\u0015zA3^,\n8y";
        objectArray[147] = "\u001e9\u0010aCNHyM(A,HnWXXHbnPjUCJx+(PRNz\u001at\u0003JG\u0003";
        objectArray[148] = ";\u0013\u001e!\u00156,OD*q# F\u0006\u0006@rz#G;I!#N\u0015a\u0017! #";
        objectArray[149] = "*\u007f6?W7phpy\u0010\\|ks\u000eE raiGO2c7e5Q2im\u000f";
        objectArray[150] = "\u001a{~N#sMv}ORc\u001cmWU9e\rptTR3\u001dtlC2e\u0017}z2";
        objectArray[151] = "hBs9K\u0015=L$y5\u000f`G-\u0005_\u0003zS;~\\_iHJ9\t\u0004<\u00108wMPb)";
        objectArray[152] = "xZ\u0001MrglE\u001cF\u0002}gK\u0010GnO0\bN\u0011<\u0018sI\tY:\u007ft\u000b\u0016\u001b\u0002jgF\u001dP}~x[\u0016 ";
        objectArray[153] = "\rH.O\u0019LU\u000fk\u000fUqR\u001a!IkO]I;T\u0006JKF55";
        objectArray[154] = "~}\f$Xdyr\u001akD\u001c\f_4\n&%%n\u000f(^\"*x@4";
        objectArray[155] = "J\"ECn\u001f\u00105\u0003\u0005)t\u001c6\u0000qj\b\u000f<\u001a;v\u001a\u0003j\u0016Ih\u001a\t0|";
        objectArray[156] = "\u001cC@XB)\u0015\u0004\u0003^\"\u057fr\u0014P\u0006\u001e-\tA^Q^";
        objectArray[157] = "\u0000~* \f\u0011\u00060\"fi\u0010\u0014<$|\u0005\"E{x$Qu\u0013-8a\u0018\u000e\u0010q+zi\u0007\u00141)k\u0016\u0013\u000b,\"\u001b";
        objectArray[158] = "BB(\u000ecY\u0004[$[zc\u0014V%${\u001e\u0000V\ta%\u0019EE>^wR\u0014Y5a";
        objectArray[159] = "\u0019d\u0001\u001as\u000f\u001b6\u001fXyai\u001f#${^FeVJy\fX'\\";
        objectArray[160] = "Cz\u001e\r)\u0011\u0000'[\u0007iw\u0015r\u001am}\u001e\u001eA\u000fSm\u001az&\u0003Ep\u0011\u000b W\u0006a\nz";
        objectArray[161] = "h8eb\u001e,0\u007f \"R\u00111na^\u0001a-\u0007 {\\ hwa!UpQ";
        objectArray[162] = "\u000e\u000e\u0001zv#\u0007\u0005\u001bn\f*\u0007\u0011\nswGG\u0006[~h*\u0015\\\u0005~kGG\u0006[~h*\u0015\\\u0005~kGD\u000fS&57\u0005UZv\f";
        objectArray[163] = "c\u0014 w~Y6\u001aw7\u0000Ow\u0005~1\u0000H`\u0003c:{K<\u0010xK<\u001egE 9rZ3\u001b\u0019";
        objectArray[164] = "`6IP\u0007wgtV\u0012?ut4PNSG\"v\t\u0012\u000e\u0010x&@\u0018Ubf&JB?ig1I\u0011Xn%.\u000b)";
        objectArray[165] = "ha5vXem`f$;vpzk`;qg|vk@r;om\u001a\u0002|n0r+Kezzo\u001a\u0007'`:5hIc4d\f";
        objectArray[166] = "\u001c\"]`5\u0002E!R\u001d\u04b1d\u001az\u0017$fXNp@x4d\u001f\"F'5\u0016Qf\u0012y\f";
        objectArray[167] = "\u001a>g\u000f\u0004\u0006Zg{\u0012<\u0004\u0019zK\u001b@|\u0005hzLV\u000e\u001bhp\u0016<\u001d\nv;\u0017N\u0003\n|a}BD\tt2\u0007\u0002\u001d\u0015i\n";
        objectArray[168] = "\u001a+\u0019B\u0018-\u0006m\u0012]%'\u0013mt\f\u0014'A\u007f\u0011FE'\u0004\u0011\u001f_W2\u0014~\u0014\u0004\u001a/~";
        objectArray[169] = "zQ6S\u0010>&\u0002.Zif/QH\u0004\u00001)\\%\u0001\u0016>'=rYY>zM3\u0003PnC";
        objectArray[170] = "\u001dv/6.DDu K\u050a\"\u001b b-p^E#</y\"\u001ev4q.PP2`/\u0017";
        objectArray[171] = "\u0013('j7\u0010I,<sT\u0005S' eTS@7?j.\nB\u007f4\t";
        objectArray[172] = "p\u0004u{\u0014\u0014xS!aq(Vn]J78\u001f[+e\u0001\u0012|S|1\u001b";
        objectArray[173] = "\u007f\u0014\u0017\"T\u001b%\u0010\u000b;\u0010# \u0016\n?jE:{\u001b-[\u0012,\t\u0005-QHF\u001a\u00143\u001aI4\u0004\u00149@#";
        objectArray[174] = "Fw\u0004iY9\\+\u0011se.Tn\u001dp\t\u001c\u0000-A,e0AoCi\u001fv^+\u001e\u0017";
        objectArray[175] = "\u000f\u000bOVOSV\u0012HWN\"Y\u001dJuZDZ\u001dLBM\"\u000f\f\u000bPK[H\t\u0007\u0012V\"";
        objectArray[176] = "WtzU/\b_#.OJ\rQ!y% \u0006D>e^#ZW%\u0014";
        objectArray[177] = "\u0012\u0010\u001d<\u001b.J\u000bI9\"%R\u000b]oX?E\f&:K`E\u0000K?]oKa\u001a8Hd\u0016\u0013T|\u001c:/";
        objectArray[178] = "P6P}ZE\b-\u0004xcM\n<\u0017EZU\t%W;\u0013OP5\u001bE_\t\u0007}R7\u0011MS#k";
        objectArray[179] = "\u0001\u0011[$(.AHG9\u0010;\u0012Uw0lT\u001eGFgz&\u0000GL=\u00105\u0011Y\u0007<b+\u0011S]V";
        objectArray[180] = "L4\\\u0018Q;Y-YM;3F5\u007f\u0015_!FI\u001f\u0015\u00056J$\u001a\u0003\n8+";
        objectArray[181] = "\u007f.\u000fA;J\u007f`\u0001Dqz)*\n_ \u001b-+c\u001e=J%5\u001eG{B}!c";
        objectArray[182] = "st{-\u001a\u00052t>\"\u0006:\u04ce\u0018|#\u0017_uf,=\u0006\u0001 ";
        objectArray[183] = "z\f\u001eC|v~\u0018\u001e\n\u001e1\u0017\r\u000e\u000edll\u000eR\u001d\u007f\u001d}\n\u001f\bof~V\f\u0013\u001e";
        objectArray[184] = "KxH`2P\u001ev\u001f LTLi\u0017\\&FYi\u0000'%\u001aJrq`pA\u001f*\u0003.4\u0015A\u0013";
        objectArray[185] = "\u0010L}MQI\u001e\u001c|MhV\u000e\u001b}\u0010?\u0001QF&|Q\u0000P\u0014(\u0003\u0005\u0005S\u0012(";
        objectArray[186] = "\u007fKQh-\u0013>K\u0014g1,\u0477'Vf IyY\u0006x1\u0017,";
        objectArray[187] = "WxFnJw\u000b+^g3'\u0012yBnO!\u0014\u0014\u00018L<\u001c)Y\u007f\t|P\u0014";
        objectArray[188] = "':'\u0003\u0006-a#+V\u001f\u0017q.*)\u001eje.\u0007l@m =1S\u0012&q!:l";
        objectArray[189] = "bQ]q2S;RR\f\u012b5$SB7nQ\"\u001dJq\u000bT3\u001d\u001dfyJ3\u0017G\frK$\u0014\u0014ku\t;V,meEl\u0007^seO6m\u0016o;\u0004d\u001dW52T]Q\u0010f1\f/\u001fT2o5";
        objectArray[190] = "N2\u007fASU[+z\u00149\u01d6)ua\u0015\b\u000bY4;\u001cX2\u0015sh\u001f\u0000@[7<A9";
        objectArray[191] = "\u0014j\b76>D|\u0001ag\u000fVp\u0002lqAJv\u001ddusLj\u0017\rcbQv\tv`>BmxgdsW}\u0003d8`L\f";
        objectArray[192] = "D8\u001c\u0012S~\u00058Y\u001dOA\u0251T\u001b\u0011O!\u0011ePM_%\u0000";
        objectArray[193] = "f__t\u0012\\;HR\u007fZ?:C\u001fcNt;E\t{NS_\u001d\u0018&]X`OSwAS_\u001d\u0018&]X`OSwAS_E\fh\u0012U-[\fbH?eGR)\u001aO$\u001d[y#";
        objectArray[194] = "u\fv?c{|K59\u0003\u0547\u001b\b|c;8kPg7>";
        objectArray[195] = "$~o\u0007JS1gjR \u03efC9qS\u0011\r3x+ZA4";
        objectArray[196] = "\u0002\u0005P o\u0019[\u0006_]\u025e\u007f\\WQl<\rBW[6VC\u0001S\u001bd$\rE\u0007E]";
        objectArray[197] = "D;E\u0002M\u000eN)\u0015\u00182\u0018Y1\u001ac\f\t\u0000?\u001f\u000e\t\u001f\u000f1~";
        objectArray[198] = "b1eV5r;2j+e\u00148mfE=(24~E\fq=\u007fz\u001a0{dgz+";
        objectArray[199] = "O>n\nLz\u0019>|\u001d\nD\u0017=I\u001f\u0010/\u001b\"f\u001b\u001aDL%2GO4\r\u007f;\u0017v";
        objectArray[200] = "V{Bu~VP5J3\u001b]B9w2aSI*,$vNU4W'*]NE";
        objectArray[201] = "$+} !Y}q4!\u007f8gz?3 BpQ!(\u0007EysFp(\u0006wv+u>\ty\u0017x'\u007fR|z}1p\\\u001d";
        objectArray[202] = "J=#u=j\u0016n;|D!\u001e4:b)\u0012\u00175]%x \u000bj;x'5\u001e*]&'kBh-g}b\u0012Q";
        objectArray[203] = "KU4\u0011e\u001b\u001aQ7U\u0003\\\"]>Vy\u0001Y^bEbpHZ/Pr\u000bK\u0006<K\u0003";
        objectArray[204] = "\u007f\u0002\u0002_K{7S\u001dLHA%]\u000bW+}zVU\nY3>\u0002\u000b3";
        objectArray[205] = "7M_\u001c\u0019UsC^\u001a\u0002/`L\u000f\u0012\u0011x7\u0015_J}\u0016n\u0010\b\u0012\u0007R`\u0011\u000e\t";
        objectArray[206] = "l>@mWt7,KeV\u0006>4DaU}UjAvU>*0\u001clT;U";
        objectArray[207] = "lrE\fUs5qJq\u017f\u0015*pZJ\tq,>R\flt=>\u0005\u001b\u001ej=4_q\u0015k*7\f\u0016\u0012)5u4\u0010\u0002eb$F\u000e\u0002o8N\bM\u0006/j<F\tRqS";
        objectArray[208] = "D\u0006O&_E\u0018UW/&\u0015\u0006'T7Z\u0005}PR\u007f\u0017M\r\u0011\bvGt";
        objectArray[209] = "+\rb\u0013MJ~\u00035S3](\f&@3[(\u001a!^HXt\t:/\u000f\r/\\b]AI{\u0002[";
        objectArray[210] = "SK\u0001\u0015+n[\u001cU\u000fNLz5(e!=R\u000b\n\u0006)j\u0006\u0011";
        objectArray[211] = "k\t\u001e6Kgc^J,.zm]\r+U\u0004=W\f&^|8\u0006H%P\u0004";
        objectArray[212] = "]2F\u001d\u000b\u000eUe\u0012\u0007n-sDtm\u0001]\\rM\u000e\t\n\bh";
        objectArray[213] = "7c_rfDi`\u0001po8ad\u001fUM8og\u0013%kJqg\u0019\u007f\u0001";
        objectArray[214] = "A\u001d\u000b\u0000\u0011nOM\n\u0000(q_J\u000b]\u007f&\u0001\u001fR1WzGYSCM&RC";
        objectArray[215] = "9ZhAz`}TiGa\u001an[8OrM9\u0002k\u0012\u001e#`\u0007?Odgn\u00069T";
        objectArray[216] = "\u0010#\u0017''%Dy\u001c}*AH3`'9=XH\u0017!qp\u00108V{x )";
        objectArray[217] = "9=dTzkmgo\u000ew\u000fi:21\"f><?\\'p12^\u000b\u007f?1o.J%6aV";
        objectArray[218] = "B.\u0012b\u000bPDzQs\u0010!\u0014&\u001cX\"k{*\u000er\\K\t4\u000ex\u0006!";
        objectArray[219] = "R\u0018\r>Z[K@\u000e4bVZ]'>\u000eTlF\u0011#\tT7J\u00064\u001eHH\u001d\u000b7\u001f9";
        objectArray[220] = "\u0015]\u007ft\u001eZL^p\t\u019b<P\u000f5hXRZ\u001der";
        objectArray[221] = "\bx9\u0015\u000fPSj2\u001d\u000e\"J~9\u0013\u001b_UxY\u0005JF\u0001g7\u001e\u0005\u0018\u000f\u0015eB\u001d\u0018\bg+\u0006IF1";
        objectArray[222] = "CpPAc.K8\u0011\u0004iU\u001f#.\u0006?1Kq_\bo0K";
        Object[] objectArray2 = objectArray;
        objectArray[223] = "Qn-;m1\tz(9QeYcJ-6vYtn66lxxw>0l4z+662Vcs5<\n";
    }

    private static Class r(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = NotificationManagerImpl.q(l, l2);
            object = r[n];
            try {
                if (!(object instanceof String)) break block2;
                NotificationManagerImpl.r[n] = clazz = Class.forName(s[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field i(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field j(Class clazz, String string, Class clazz2) {
        Field field = NotificationManagerImpl.i(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = NotificationManagerImpl.j(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field s(long l, long l2) {
        int n = NotificationManagerImpl.q(l, l2);
        Object object = r[n];
        if (object instanceof String) {
            String string = s[n];
            int n2 = string.indexOf(8);
            Class clazz = NotificationManagerImpl.r(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = NotificationManagerImpl.r(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = NotificationManagerImpl.i(clazz3, string2, clazz2)) != null) {
                    NotificationManagerImpl.r[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = NotificationManagerImpl.j(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        NotificationManagerImpl.r[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = NotificationManagerImpl.r(638066080762905L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method i(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method j(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = NotificationManagerImpl.i(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = NotificationManagerImpl.j(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method t(long l, long l2) {
        int n = NotificationManagerImpl.q(l, l2);
        Object object = r[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = s[n];
                int n3 = string2.indexOf(8);
                clazz3 = NotificationManagerImpl.r(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = NotificationManagerImpl.r(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = NotificationManagerImpl.i(clazz, string, clazz2, n2, classArray2)) != null) {
                        NotificationManagerImpl.r[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = NotificationManagerImpl.r(638066080762905L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = NotificationManagerImpl.j(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        NotificationManagerImpl.r[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = NotificationManagerImpl.r(638066080762905L, 0L);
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

    private static MethodHandle e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00de' || c == '\u00ff' || c == 'I' || c == '\u00f2') {
                field = NotificationManagerImpl.s(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00de' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ff' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'I' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = NotificationManagerImpl.t(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = NotificationManagerImpl.e(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite g(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/NotificationManagerImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(NotificationManagerImpl.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(NotificationManagerImpl.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(NotificationManagerImpl.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T run(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T g(Object... args) { return null; }
}

