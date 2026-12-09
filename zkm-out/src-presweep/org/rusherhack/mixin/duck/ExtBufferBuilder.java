package org.rusherhack.mixin.duck;

import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormatElement.Type;
import com.mojang.blaze3d.vertex.VertexFormatElement.Usage;
import net.minecraft.class_4588;

public interface ExtBufferBuilder extends class_4588 {
   VertexFormatElement OUTLINE_COLOR_VERTEX_ATTRIBUTE_ELEMENT = null;
   VertexFormatElement RADIUS_VERTEX_ATTRIBUTE_ELEMENT = null;
   VertexFormatElement DIMENSIONS_VERTEX_ATTRIBUTE_ELEMENT = null;
   VertexFormatElement LOCAL_COORD_VERTEX_ATTRIBUTE_ELEMENT = null;

   class_4588 rusherhack$setLocalCoord(float var1, float var2);

   // [decompilation] interface initialiser, commented out:
   // static {
   // boolean var10002 = true;
   // int var10001 = 3 >> 2;
   // boolean var10003 = true;
   // int var6 = 3 >> 1;
   // Usage var7 = Usage.GENERIC;
   // RADIUS_VERTEX_ATTRIBUTE_ELEMENT = VertexFormatElement.register(60, var10001, Type.FLOAT, var7, var6);
   // var10002 = true;
   // var10001 = 3 ^ 3;
   // var10003 = true;
   // boolean var10006 = true;
   // int var8 = 4;
   // Usage var9 = Usage.COLOR;
   // OUTLINE_COLOR_VERTEX_ATTRIBUTE_ELEMENT = VertexFormatElement.register(61, var10001, Type.UBYTE, var9, var8);
   // var10002 = true;
   // var10001 = 3 ^ 3;
   // var10003 = true;
   // var10006 = true;
   // int var10 = 2;
   // Usage var11 = Usage.GENERIC;
   // LOCAL_COORD_VERTEX_ATTRIBUTE_ELEMENT = VertexFormatElement.register(62, var10001, Type.FLOAT, var11, var10);
   // var10002 = true;
   // var10001 = 5 >> 3;
   // var10003 = true;
   // var10006 = true;
   // int var12 = 2;
   // Usage var13 = Usage.GENERIC;
   // DIMENSIONS_VERTEX_ATTRIBUTE_ELEMENT = VertexFormatElement.register(63, var10001, Type.FLOAT, var13, var12);
   // }

   class_4588 rusherhack$setRadius(float var1);

   class_4588 rusherhack$setDimensions(float var1, float var2);

   class_4588 rusherhack$setOutlineColor(int var1);
}
