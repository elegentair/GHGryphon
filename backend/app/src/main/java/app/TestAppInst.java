package app;

import io.ebean.Database;
import io.ebean.DB;
import io.ebean.datasource.DataSourceBuilder;
import io.javalin.Javalin;

import app.models.UserEntity;
import app.models.ClubEntity;

public class TestAppInst {
    private Javalin appInstance;
    
    // create and seed the local database and run it on a local port
    public void initializeApp() {
        // database config:
        Seeder.seed();

        Database database = DB.getDefault();

        HttpHandler<UserEntity> userHandler = new HttpHandler<>(database, UserEntity.class);
        HttpHandler<ClubEntity> clubHandler = new HttpHandler<>(database, ClubEntity.class);

        appInstance = Javalin.create(config -> {
            config.bundledPlugins.enableCors(cors -> {
                cors.addRule(it -> {
                    it.anyHost();
                    //it.reflectClientOrigin = true;
                    //it.allowCredentials = true;
                });
            });
            config.routes.get("/", ctx -> ctx.result("Hello World"));
            
            //  -------------------------get methods (entire db)-------------------------
            config.routes.get("/api/users", ctx -> userHandler.getDB(ctx));
            config.routes.get("/api/clubs", ctx -> clubHandler.getDB(ctx));
            //  -------------------------get methods (one entry)-------------------------
            config.routes.get("/api/users/{id}", ctx -> userHandler.getByID(ctx, "User"));
            config.routes.get("/api/clubs/{id}", ctx -> clubHandler.getByID(ctx, "Club"));
            // -------------------------post methods-------------------------
            config.routes.post("/api/users", ctx -> userHandler.post(ctx));
            config.routes.post("/api/clubs", ctx -> clubHandler.post(ctx));
            // -------------------------put methods-------------------------
            config.routes.put("/api/users/{id}", ctx -> userHandler.put(ctx, "User"));
            config.routes.put("/api/clubs/{id}", ctx -> clubHandler.put(ctx, "Club"));
            
            // might add patch method as needed (may require lower-level implementation)
            
            // -------------------------delete methods-------------------------
            config.routes.delete("/api/users/{id}", ctx -> userHandler.delete(ctx, "User"));
            config.routes.delete("/api/clubs/{id}", ctx -> clubHandler.delete(ctx, "Club"));
        });
    }

    // i think these functions are self-explanatory
    public void startApp() {
        appInstance.start(7070);
    }

    public void stopApp() {
        appInstance.stop();
    }
}
