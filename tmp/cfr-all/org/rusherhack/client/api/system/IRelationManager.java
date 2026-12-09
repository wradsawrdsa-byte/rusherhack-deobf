/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_2561
 */
package org.rusherhack.client.api.system;

import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_2561;
import org.rusherhack.client.api.utils.objects.PlayerRelation;

public interface IRelationManager {
    public void addEnemy(String var1);

    default public boolean isFriend(class_1297 object) {
        IRelationManager iRelationManager = iRelationManager2;
        IRelationManager iRelationManager2 = object;
        Object object2 = object = iRelationManager;
        IRelationManager iRelationManager3 = iRelationManager2;
        class_2561 class_25612 = class_1297.method_5477();
        return IRelationManager.isFriend(class_2561.getString());
    }

    public boolean isFriend(String var1);

    public void addFriend(String var1);

    public void removeFriend(String var1);

    default public boolean isEnemy(class_1297 object) {
        IRelationManager iRelationManager = iRelationManager2;
        IRelationManager iRelationManager2 = object;
        Object object2 = object = iRelationManager;
        IRelationManager iRelationManager3 = iRelationManager2;
        class_2561 class_25612 = class_1297.method_5477();
        return IRelationManager.isEnemy(class_2561.getString());
    }

    public boolean isEnemy(String var1);

    default public void addFriend(class_1297 object) {
        IRelationManager iRelationManager = iRelationManager2;
        IRelationManager iRelationManager2 = object;
        Object object2 = object = iRelationManager;
        IRelationManager iRelationManager3 = iRelationManager2;
        class_2561 class_25612 = class_1297.method_5477();
        IRelationManager.addFriend(class_2561.getString());
    }

    public List<PlayerRelation> getEnemies();

    default public void removeEnemy(class_1297 object) {
        IRelationManager iRelationManager = iRelationManager2;
        IRelationManager iRelationManager2 = object;
        Object object2 = object = iRelationManager;
        IRelationManager iRelationManager3 = iRelationManager2;
        class_2561 class_25612 = class_1297.method_5477();
        IRelationManager.removeEnemy(class_2561.getString());
    }

    default public void removeFriend(class_1297 object) {
        IRelationManager iRelationManager = iRelationManager2;
        IRelationManager iRelationManager2 = object;
        Object object2 = object = iRelationManager;
        IRelationManager iRelationManager3 = iRelationManager2;
        class_2561 class_25612 = class_1297.method_5477();
        IRelationManager.removeFriend(class_2561.getString());
    }

    default public void addEnemy(class_1297 object) {
        IRelationManager iRelationManager = iRelationManager2;
        IRelationManager iRelationManager2 = object;
        Object object2 = object = iRelationManager;
        IRelationManager iRelationManager3 = iRelationManager2;
        class_2561 class_25612 = class_1297.method_5477();
        IRelationManager.addEnemy(class_2561.getString());
    }

    public void removeEnemy(String var1);

    public List<PlayerRelation> getFriends();
}

