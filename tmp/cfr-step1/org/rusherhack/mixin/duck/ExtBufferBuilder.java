/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.VertexFormatElement
 *  com.mojang.blaze3d.vertex.VertexFormatElement$Type
 *  com.mojang.blaze3d.vertex.VertexFormatElement$Usage
 *  net.minecraft.class_4588
 */
package org.rusherhack.mixin.duck;

import com.mojang.blaze3d.vertex.VertexFormatElement;
import net.minecraft.class_4588;

public interface ExtBufferBuilder
extends class_4588 {
    public static final VertexFormatElement OUTLINE_COLOR_VERTEX_ATTRIBUTE_ELEMENT;
    public static final VertexFormatElement RADIUS_VERTEX_ATTRIBUTE_ELEMENT;
    public static final VertexFormatElement DIMENSIONS_VERTEX_ATTRIBUTE_ELEMENT;
    public static final VertexFormatElement LOCAL_COORD_VERTEX_ATTRIBUTE_ELEMENT;

    public class_4588 rusherhack$setLocalCoord(float var1, float var2);

    static {
        int n = 3 >> 1;
        VertexFormatElement.Usage usage = VertexFormatElement.Usage.GENERIC;
        RADIUS_VERTEX_ATTRIBUTE_ELEMENT = VertexFormatElement.register((int)60, (int)(3 >> 2), (VertexFormatElement.Type)VertexFormatElement.Type.FLOAT, (VertexFormatElement.Usage)usage, (int)n);
        int n2 = 4;
        VertexFormatElement.Usage usage2 = VertexFormatElement.Usage.COLOR;
        OUTLINE_COLOR_VERTEX_ATTRIBUTE_ELEMENT = VertexFormatElement.register((int)61, (int)(3 ^ 3), (VertexFormatElement.Type)VertexFormatElement.Type.UBYTE, (VertexFormatElement.Usage)usage2, (int)n2);
        int n3 = 2;
        VertexFormatElement.Usage usage3 = VertexFormatElement.Usage.GENERIC;
        LOCAL_COORD_VERTEX_ATTRIBUTE_ELEMENT = VertexFormatElement.register((int)62, (int)(3 ^ 3), (VertexFormatElement.Type)VertexFormatElement.Type.FLOAT, (VertexFormatElement.Usage)usage3, (int)n3);
        int n4 = 2;
        VertexFormatElement.Usage usage4 = VertexFormatElement.Usage.GENERIC;
        DIMENSIONS_VERTEX_ATTRIBUTE_ELEMENT = VertexFormatElement.register((int)63, (int)(5 >> 3), (VertexFormatElement.Type)VertexFormatElement.Type.FLOAT, (VertexFormatElement.Usage)usage4, (int)n4);
    }

    public class_4588 rusherhack$setRadius(float var1);

    public class_4588 rusherhack$setDimensions(float var1, float var2);

    public class_4588 rusherhack$setOutlineColor(int var1);
}

