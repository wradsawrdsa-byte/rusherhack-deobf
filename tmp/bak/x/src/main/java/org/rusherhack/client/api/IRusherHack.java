/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api;

import java.nio.file.Path;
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
import org.rusherhack.core.command.ICommandManager;
import org.rusherhack.core.event.IEventBus;
import org.rusherhack.core.feature.IFeatureManager;
import org.rusherhack.core.locale.Language;
import org.rusherhack.core.logging.ILogger;

public interface IRusherHack {
    public Path getPath();

    public IRelationManager getRelationManager();

    public IHudManager getHudManager();

    public IConfigManager getConfigManager();

    public INotificationManager getNotificationManager();

    public IWaypointManager getWaypointManager();

    public IBindManager getBindManager();

    public Colors colors();

    public IRenderer3D getRenderer3D();

    public ILogger createLogger(String var1);

    public IRenderer2D getRenderer2D();

    public IEventBus getEventBus();

    public IServerState getServerState();

    public String getVersion();

    public IRotationManager getRotationManager();

    public ICommandManager getCommandManager();

    public Fonts fonts();

    public IWindowManager getWindowManager();

    public Entities entities();

    public IThemeManager getThemeManager();

    public IFeatureManager<IModule> getModuleManager();

    public IChunkProcessor getChunkProcessor();

    public IRusherHackRegistry getRegistry();

    public Language getLanguage();

    public IInteractions interactions();

    public IFieldRegistry getFieldRegistry();
}

