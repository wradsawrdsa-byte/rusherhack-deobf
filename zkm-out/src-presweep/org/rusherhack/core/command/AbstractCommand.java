package org.rusherhack.core.command;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.StringUtils;

public abstract class AbstractCommand implements IFeature, IHideable {
   private final List<AbstractCommand> ր;
   private final List<String> Y;
   private final AbstractCommand ϖ;
   private final String Module_14C56F;
   private final String C_0236;
   private static String[] ɶ;

   public AbstractCommand getParent() {
      return this.ϖ;
   }

   public List<AbstractCommand> getSubCommands() {
      return this.ր;
   }

   @Override
   public String getReferenceKey() {
      return "feature.command." + IFeature.super.getReferenceKey();
   }

   @Override
   public String getDescription() {
      return this.Module_14C56F;
   }

   @Override
   public boolean isHidden() {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   public void addAliases(String... var1) {
      String[] var2 = var1;
      List.addAll(Arrays.asList(var2));
   }

   @Override
   public String getDisplayName() {
      return StringUtils.toTitleCase(this.C_0236);
   }

   @Override
   public String getName() {
      return this.C_0236;
   }

   public AbstractCommand(AbstractCommand var1, String var2, String var3) {
      String var7 = var2;
      AbstractCommand var8 = this;
      Ƶ();
      int var10002 = 2 ^ 3;
      super();
      var8.Y = new ArrayList<>();
      var8.ր = new ArrayList<>();
      var8.ϖ = var1;
      var8.C_0236 = var7;
      var8.Module_14C56F = var3;
      int var10004 = 1;
      String[] var9 = new String[var10002];
      var10004 = true;
      var10004 = 2 & 5;
      boolean var10006 = true;
      var9[var10004] = var7;
      addAliases(var9);
      AbstractCommand var6 = var8;
      if (var6 != null) {
         Setting.Ǭ(true);
      }
   }

   public void registerSubCommand(AbstractCommand var1) {
      this = var1;
      List.add(this);
   }

   @Override
   public String[] getAliases() {
      int var10001 = 5 >> 3;
      boolean var10003 = true;
      String[] var1 = new String[var10001];
      var10003 = true;
      return List.toArray(var1);
   }

   public AbstractCommand(String var1, String var2) {
      String var3 = var2;
      AbstractCommand var4 = this;
      this(null, var1, var3);
   }

   public static void Ȥ(String[] var0) {
      ɶ = var0;
   }

   public static String[] Ƶ() {
      return ɶ;
   }

   static {
      if (Ƶ() != null) {
         Ȥ(new String[3]);
      }
   }

   private static String a(byte[] var0) {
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
