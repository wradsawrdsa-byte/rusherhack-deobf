/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 */
package com.jagrosh.discordipc.entities.pipe;

import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.jagrosh.discordipc.IPCClient;
import com.jagrosh.discordipc.entities.Callback;
import com.jagrosh.discordipc.entities.Packet;
import com.jagrosh.discordipc.entities.pipe.Pipe;
import com.jagrosh.discordipc.entities.pipe.PipeStatus;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import org.newsclub.net.unix.AFInputStream;
import org.newsclub.net.unix.AFUNIXSocket;
import org.newsclub.net.unix.AFUNIXSocketAddress;
import org.rusherhack.local.LocalAccess;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UnixPipe
extends Pipe {
    private static final Logger LOGGER = LoggerFactory.getLogger(UnixPipe.class);
    private final AFUNIXSocket socket = AFUNIXSocket.newInstance();

    UnixPipe(IPCClient ipcClient, HashMap<String, Callback> callbacks, File location) throws IOException {
        super(ipcClient, callbacks);
        this.socket.connect(AFUNIXSocketAddress.of(location));
    }

    @Override
    public Packet read() throws IOException, JsonParseException {
        AFInputStream is = this.socket.getInputStream();
        while ((this.status == PipeStatus.CONNECTED || this.status == PipeStatus.CLOSING) && is.available() == 0) {
            try {
                Thread.sleep(50L);
            }
            catch (InterruptedException interruptedException) {}
        }
        if (this.status == PipeStatus.DISCONNECTED) {
            throw new IOException("Disconnected!");
        }
        if (this.status == PipeStatus.CLOSED) {
            return new Packet(Packet.OpCode.CLOSE, null, this.ipcClient.getEncoding());
        }
        byte[] d2 = new byte[8];
        int readResult = is.read(d2);
        ByteBuffer bb = ByteBuffer.wrap(d2);
        if (this.ipcClient.isDebugMode() && this.ipcClient.isVerboseLogging()) {
            this.ipcClient.getCurrentLogger(LOGGER).info(String.format("[DEBUG] Read Byte Data: %s with result %s", new String(d2), readResult));
        }
        Packet.OpCode op = Packet.OpCode.values()[Integer.reverseBytes(bb.getInt())];
        d2 = new byte[Integer.reverseBytes(bb.getInt())];
        int reversedResult = is.read(d2);
        if (this.ipcClient.isDebugMode() && this.ipcClient.isVerboseLogging()) {
            this.ipcClient.getCurrentLogger(LOGGER).info(String.format("[DEBUG] Read Reversed Byte Data: %s with result %s", new String(d2), reversedResult));
        }
        return this.receive(op, d2);
    }

    @Override
    public void write(byte[] b2) throws IOException {
        this.socket.getOutputStream().write(b2);
    }

    @Override
    public void close() throws IOException {
        if (this.ipcClient.isDebugMode()) {
            this.ipcClient.getCurrentLogger(LOGGER).info("[DEBUG] Closing IPC pipe...");
        }
        this.status = PipeStatus.CLOSING;
        this.send(Packet.OpCode.CLOSE, new JsonObject());
        this.status = PipeStatus.CLOSED;
        this.socket.close();
    }

    public boolean mkdir(String path) {
        File file = new File(path);
        return file.exists() && file.isDirectory() || file.mkdir();
    }

    @Override
    public void registerApp(String applicationId, String command) {
        String home = System.getenv("HOME");
        if (home == null) {
            throw new RuntimeException("Unable to find user HOME directory");
        }
        if (command == null) {
            try {
                command = Files.readSymbolicLink(Paths.get("/proc/self/exe", new String[0])).toString();
            }
            catch (Exception ex) {
                throw new RuntimeException("Unable to get current exe path from /proc/self/exe", ex);
            }
        }
        String desktopFile = "[Desktop Entry]\nName=Game " + applicationId + "\nExec=" + command + " %%u\nType=Application\nNoDisplay=true\nCategories=Discord;Games;\nMimeType=x-scheme-handler/discord-" + applicationId + ";\n";
        String desktopFileName = "/discord-" + applicationId + ".desktop";
        String desktopFilePath = home + "/.local";
        if (this.mkdir(desktopFilePath)) {
            this.ipcClient.getCurrentLogger(LOGGER).warn("[DEBUG] Failed to create directory '" + desktopFilePath + "', may already exist");
        }
        if (this.mkdir(desktopFilePath = desktopFilePath + "/share")) {
            this.ipcClient.getCurrentLogger(LOGGER).warn("[DEBUG] Failed to create directory '" + desktopFilePath + "', may already exist");
        }
        if (this.mkdir(desktopFilePath = desktopFilePath + "/applications")) {
            this.ipcClient.getCurrentLogger(LOGGER).warn("[DEBUG] Failed to create directory '" + desktopFilePath + "', may already exist");
        }
        desktopFilePath = desktopFilePath + desktopFileName;
        try (FileWriter fileWriter = new FileWriter(desktopFilePath);){
            fileWriter.write(desktopFile);
        }
        catch (Exception ex) {
            throw new RuntimeException("Failed to write desktop info into '" + desktopFilePath + "'");
        }
        String xdgMimeCommand = "xdg-mime default discord-" + applicationId + ".desktop x-scheme-handler/discord-" + applicationId;
        try {
            ProcessBuilder processBuilder = new ProcessBuilder(xdgMimeCommand.split(" "));
            processBuilder.environment();
            int result = LocalAccess.start(processBuilder).waitFor();
            if (result < 0) {
                throw new Exception("xdg-mime returned " + result);
            }
        }
        catch (Exception ex) {
            throw new RuntimeException("Failed to register mime handler", ex);
        }
    }

    @Override
    public void registerSteamGame(String applicationId, String steamId) {
        this.registerApp(applicationId, "xdg-open steam://rungameid/" + steamId);
    }
}

