package fr.rhodless.shared;

import fr.rhodless.shared.mongo.MongoHandler;
import fr .rhodless.shared.profile.ClientProfileHandler;
import lombok.Getter;

import java.util.logging.Logger;

@Getter
public class ClientAPI implements API.Implementation {
    @Getter
    private static ClientAPI instance;

    private final Logger logger;

    private final MongoHandler mongoHandler;
    private final ClientProfileHandler profileHandler;

    public ClientAPI(Logger logger) {
        instance = this;

        this.logger = logger;

        this.mongoHandler = new MongoHandler(this);
        this.profileHandler = new ClientProfileHandler(this);
    }
}
