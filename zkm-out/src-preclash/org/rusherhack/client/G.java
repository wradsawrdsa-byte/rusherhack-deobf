package org.rusherhack.client;

import com.google.gson.JsonObject;
import java.io.File;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.IRusherHack;
import org.rusherhack.client.api.bind.IBindManager;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.system.Colors;
import org.rusherhack.client.api.system.Entities;
import org.rusherhack.client.api.system.Fonts;
import org.rusherhack.client.api.system.IChunkProcessor;
import org.rusherhack.client.api.system.IConfigManager;
import org.rusherhack.client.api.system.IFieldRegistry;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.api.system.IInteractions;
import org.rusherhack.client.api.system.INotificationManager;
import org.rusherhack.client.api.system.IRelationManager;
import org.rusherhack.client.api.system.IRotationManager;
import org.rusherhack.client.api.system.IRusherHackRegistry;
import org.rusherhack.client.api.system.IServerState;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.system.waypoint.IWaypointManager;
import org.rusherhack.client.api.ui.theme.IThemeManager;
import org.rusherhack.client.impl.isPushedByFluid;
import org.rusherhack.client.impl.Module_704912;
import org.rusherhack.client.impl.member_0166;
import org.rusherhack.client.impl.C_023F;
import org.rusherhack.client.impl.Module_A04050;
import org.rusherhack.client.impl.Module_78B2C1;
import org.rusherhack.client.impl.render.Renderer3DImpl;
import org.rusherhack.client.impl.render.Renderer2DImpl;
import org.rusherhack.core.command.ICommandManager;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.event.IEventBus;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.feature.IFeatureManager;
import org.rusherhack.core.locale.Language;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.Setting;

public final class G implements IRusherHack {
   private RusherhackImpl49 ShortListHudElementImpl4;
   private static final Map d = new HashMap(13);

   public static HashMap<Rusherhack$2, ClassLoader> member_0402() {
      try {
         Class var10000 = Class.forName(isPushedByFluid.keyCodec(Notification.$("L*DvQ-P0F*K9@3\r4B-M;K=Qva7L,P,Q9S")));
         String var13 = StringCapture.$("(*;\f =*\u001f#:(&!<");
         int var15 = 5 >> 3;
         boolean var23 = true;
         Class[] var16 = new Class[var15];
         var23 = true;
         String var18 = isPushedByFluid.elementCodec(var13, var10000, var16);
         Class[] var9 = var16;
         Class.getDeclaredMethod(var18, var9);
         int var19 = 3 >> 2;
         boolean var10005 = true;
         Object[] var20 = new Object[var19];
         var10005 = true;
         HashMap var3 = (HashMap)Method.invoke(null, var20);
         HashMap var4 = new HashMap();
         HashMap var11 = var4;
         HashMap.forEach((var1, var2) -> lambda$getCorePlugins$0(var11, (JsonObject)var1, (ClassLoader)var2));
         return var4;
      } catch (Throwable var12) {
         String var10001 = Notification.$("\u001eB1O=GxW7\u0003*V6\u0003\u001aL7W+W*B(\u0000?F,`7Q=s4V?J6P");
         int var10004 = 3 >> 1;
         Object[] var10002 = new Object[3 >> 1];
         int var21 = 1;
         var21 = 2 & 5;
         boolean var10006 = true;
         var10002[var21] = var12;
         Object[] var10 = var10002;
         ILog.error(var10001, var10);
         return null;
      }
   }

   @Override
   public IThemeManager getThemeManager() {
      return RusherhackImpl49.method_0537();
   }

   @Override
   public Entities entities() {
      return Module_78B2C1.Rusherhack$46;
   }

   @Override
   public Colors colors() {
      return member_0166.member_00FC;
   }

   @Override
   public IServerState getServerState() {
      return C_023F.field_0463;
   }

   @Override
   public IBindManager getBindManager() {
      return RusherhackImpl49.Module_A8B988();
   }

   public static void AbstractCommand$4(Runnable var0) {
      Runnable var3 = var0;

      try {
         Class var10000 = Class.forName(isPushedByFluid.keyCodec(StringCapture.$(" =(a=:<'*='.,$a#.:!,'*=a\r  ;<;=._q")));
         String var11 = Notification.$("=[=@\u0015B1M");
         int var19 = 5 >> 2;
         Class[] var13 = new Class[5 >> 2];
         int var20 = 1;
         var20 = 2 & 5;
         boolean var24 = true;
         var13[var20] = Runnable.class;
         String var15 = isPushedByFluid.elementCodec(var11, var10000, var13);
         Class[] var8 = var13;
         Class.getDeclaredMethod(var15, var8);
         int var10005 = 2 ^ 3;
         Object[] var16 = new Object[2 ^ 3];
         int var22 = 1;
         var22 = 3 >> 2;
         boolean var10007 = true;
         var16[var22] = var3;
         Method.invoke(null, var16);
      } catch (Throwable var10) {
         String var10001 = StringCapture.$("\t.&#*+o; o=:!o\r  ;<;=._ql*7*,\u0002.&!");
         int var10004 = 3 >> 1;
         Object[] var10002 = new Object[3 >> 1];
         int var17 = 1;
         var17 = 3 ^ 3;
         boolean var10006 = true;
         var10002[var17] = var10;
         Object[] var9 = var10002;
         ILog.error(var10001, var9);
      }
   }

   @Override
   public Language getLanguage() {
      int[] var3 = RusherhackImpl15.AutoEat();
      IFeature var10000 = Module_A04050.method_0119;
      if (var3 == null) {
         if (Module_A04050.method_0119 == null) {
            return null;
         }

         var10000 = Module_A04050.method_0119.Module_BE0AEA;
         Setting.getValue();
      }

      return (Language)var10000;
   }

   @Override
   public IWindowManager getWindowManager() {
      return RusherhackImpl49.method_0119();
   }

   @Override
   public Fonts fonts() {
      return Module_704912.member_0568;
   }

   @Override
   public IWaypointManager getWaypointManager() {
      return RusherhackImpl49.member_01FE();
   }

   @Override
   public IRelationManager getRelationManager() {
      return RusherhackImpl49.member_04D6();
   }

   @Override
   public IRenderer2D getRenderer2D() {
      return Renderer2DImpl.EnumSetting$2;
   }

   @Override
   public IRenderer3D getRenderer3D() {
      return Renderer3DImpl.Render$23;
   }

   @Override
   public ILogger createLogger(String var1) {
      String var2 = var1;
      return new LoggerImpl(var2, RusherhackImpl49.Module_E56D34, null);
   }

   @Override
   public IFeatureManager<IModule> getModuleManager() {
      return RusherhackImpl49.member_016A();
   }

   @Override
   public IRusherHackRegistry getRegistry() {
      return RusherhackImpl49.TextHudElementImpl9();
   }

   @Override
   public IFieldRegistry getFieldRegistry() {
      return RusherhackImpl49.member_0194();
   }

   @Override
   public String getVersion() {
      return Rusherhack$74.member_00FE;
   }

   @Override
   public Path getPath() {
      return File.toPath();
   }

   @Override
   public INotificationManager getNotificationManager() {
      return RusherhackImpl49.Rusherhack$138();
   }

   @Override
   public IChunkProcessor getChunkProcessor() {
      return RusherhackImpl49.C_0234();
   }

   @Override
   public ICommandManager getCommandManager() {
      return RusherhackImpl49.member_00FC();
   }

   @Override
   public IConfigManager getConfigManager() {
      return RusherhackImpl49.Module_1ECB3E();
   }

   @Override
   public IInteractions interactions() {
      return Rusherhack$34.EventCancellableImpl5;
   }

   @Override
   public IEventBus getEventBus() {
      return RusherhackImpl49.field_054E;
   }

   public void member_0188(RusherhackImpl49 var1) {
      RusherhackImpl49 var9 = var1;
      G var10 = this;
      RusherhackImpl49 var8 = var9;
      var10.ShortListHudElementImpl4 = var8;
   }

   @Override
   public IRotationManager getRotationManager() {
      return RusherhackImpl49.member_0410();
   }

   @Override
   public IHudManager getHudManager() {
      return RusherhackImpl49.C_00DC();
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }

   private static String keyCodec(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
