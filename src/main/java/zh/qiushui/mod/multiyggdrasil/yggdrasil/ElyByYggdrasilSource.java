package zh.qiushui.mod.multiyggdrasil.yggdrasil;

import java.util.Map;

public class ElyByYggdrasilSource extends BaseYggdrasilSource {
    private final String apiRoot;

    public ElyByYggdrasilSource(String name, String apiRoot, int ordinal) {
        super(name, ordinal);
        this.apiRoot = apiRoot;
    }

    @Override
    public YggdrasilSourceType getType() {
        return YggdrasilSourceType.ELY_BY;
    }

    @Override
    public String getAuthHost() {
        // Ely.by uses /auth/ prefix for authentication
        // https://docs.ely.by/en/minecraft-auth.html
        // Requests will be: {authHost}/authenticate, /refresh, /validate etc.
        return this.apiRoot + "/auth";
    }

    @Override
    public String getAccountsHost() {
        // Ely.by uses the same domain for account API
        return this.apiRoot + "/api";
    }

    @Override
    public String getSessionHost() {
        // Session requests go without /auth prefix
        // Requests will be: {sessionHost}/session/join and hasJoined (WITHOUT /minecraft/)
        return this.apiRoot;
    }

    @Override
    public String getSessionBasePath() {
        // Ely.by uses /session/ path WITHOUT /minecraft/
        // According to documentation: https://authserver.ely.by/session/hasJoined
        // https://docs.ely.by/en/minecraft-auth.html#bungeecord
        return "/session/";
    }

    @Override
    public Map<String, Object> serialize() {
        return Map.of(
            this.name, Map.of(
                "type", this.getType().name(),
                "apiRoot", this.apiRoot,
                "ordinal", this.ordinal
            )
        );
    }
}
