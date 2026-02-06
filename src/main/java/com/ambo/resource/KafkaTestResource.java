package com.ambo.resource;

import com.ambo.model.ProductDTO;
import io.vertx.core.json.JsonObject;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;

@Path("/test-kafka")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class KafkaTestResource {

    @Inject
    @Channel("products-out")
    Emitter<String> productEmitter;

    @POST
    public Response sendToKafka(ProductDTO product) {
        productEmitter.send(JsonObject.mapFrom(product).encode());
        return Response.accepted().build();
    }
}
