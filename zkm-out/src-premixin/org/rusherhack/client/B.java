package org.rusherhack.client;

import net.minecraft.IdentifierException;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.Vec3;
import net.minecraft.util.Mth;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;

public final class B implements Globals {
   private static int o;

   public static float Render$20(Vec3 var0) {
      Vec3 var10001 = LocalPlayer.position();
      Vec3 var7 = var0;
      return C_0442(var10001, var7);
   }

   public static float C_0442(Vec3 var0, Vec3 var1) {
      Vec3 var7 = var1;
      var1 = var0;
      member_0168();
      float var8 = (float)(var7.x - var1.x);
      float var5 = (float)(var7.y - var1.y);
      float var6 = (float)(var7.z - var1.z);
      return Mth.sqrt(var8 * var8 + var5 * var5 + var6 * var6);
   }

   public static float GlobalsImpl4(Vec3 var0, boolean var1) {
      RusherhackImpl49 var4;
      Vec3 var5;
      RusherhackImpl49 var10002;
      label66: {
         label65: {
            var5 = var0;
            member_0168();
            RusherhackImpl49 var10001 = RusherhackImpl49.EventCancellable$4;
            var7 = RusherhackImpl49.member_0410();
            var4 = var10001;
            org.rusherhack.client.impl.RotationManagerImpl var10 = (org.rusherhack.client.impl.RotationManagerImpl)var1;
            var10002 = var4;
            if (var4 != false) {
               if (var1 == false) {
                  break label65;
               }

               var10 = var7;
               var10002 = var4;
               if (var4 == false) {
                  break label66;
               }

               var10002 = org.rusherhack.client.impl.RotationManagerImpl.member_0504();
            }

            if (var10 != false) {
               break label66;
            }
         }

         var10002 = LocalPlayer.getYRot();
      }

      RusherhackImpl49 var6;
      RusherhackImpl49 var10003;
      label53: {
         label52: {
            var6 = var10002;
            org.rusherhack.client.impl.RotationManagerImpl var11 = (org.rusherhack.client.impl.RotationManagerImpl)var1;
            var10003 = var4;
            if (var4 != false) {
               if (var1 == false) {
                  break label52;
               }

               var11 = var7;
               var10003 = var4;
               if (var4 == false) {
                  break label53;
               }

               var10003 = org.rusherhack.client.impl.RotationManagerImpl.member_0504();
            }

            if (var11 != false) {
               break label53;
            }
         }

         var10003 = LocalPlayer.getXRot();
      }

      RusherhackImpl49 var9 = var10003;
      float[] var8;
      float[] var12 = var8 = RotationUtils.getRotations(var5);
      int var10004 = 3 & 4;
      boolean var10006 = true;
      float var13 = Mth.degreesDifferenceAbs(var12[var10004], (float)var6);
      int var10008 = 2 ^ 3;
      float var14 = MathUtils.hypot(var13, var9 - var8[2 ^ 3]);
      if (var4 == false) {
         Setting.member_01EC(!Setting.member_0509());
      }

      return var14;
   }

   public static float Render$24(Vec3i var0) {
      return member_0502(Vec3.atCenterOf(var0));
   }

   public static float member_04BB(float var0, float var1, float var2, float var3) {
      float var7 = var0;
      Module_2A3B58();
      var0 = var7;
      if (var1 > var0) {
         var0 = var1;
      }

      if (var2 > var0) {
         var0 = var2;
      }

      if (var3 > var0) {
         var0 = var3;
      }

      return var0;
   }

   public static float T(Vec3i var0) {
      return Render$20(Vec3.atCenterOf(var0));
   }

   public static float member_0502(Vec3 var0) {
      Vec3 var10001 = LocalPlayer.bV();
      Vec3 var7 = var0;
      return C_0442(var10001, var7);
   }

   public static Vec3 member_0243(float var0, float var1) {
      float var2 = var1;
      var1 = var0;
      return new Vec3(Math.cos(Math.toRadians(var1 + 90.0F)) * var2, 0.0, Math.sin(Math.toRadians(var1 + 90.0F)) * var2);
   }

   public static void Rusherhack$99(int var0) {
      o = var0;
   }

   public static int member_0168() {
      return o;
   }

   public static int Module_2A3B58() {
      int var0 = member_0168();
      return var0 == 0 ? 118 : 0;
   }

   static {
      if (member_0168() == 0) {
         Rusherhack$99(7);
      }
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
