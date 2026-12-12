package org.antarcticgardens.cna.config;

import net.fabricmc.loader.api.FabricLoader;

public class CNAConfig {
    private static final ClientConfig CLIENT;
    private static final ServerConfig SERVER;

    static {
        var client = new ConfigBuilder();
        CLIENT = new ClientConfig(client);
        client.load(FabricLoader.getInstance().getConfigDir().resolve("create_new_age-client.json"));
        var server = new ConfigBuilder();
        SERVER = new ServerConfig(server);
        server.load(FabricLoader.getInstance().getConfigDir().resolve("create_new_age-server.json"));
    }

    public static ClientConfig getClient() {
        return CLIENT;
    }

    public static ServerConfig getServer() {
        return SERVER;
    }

    public static void load() {
    }
}
