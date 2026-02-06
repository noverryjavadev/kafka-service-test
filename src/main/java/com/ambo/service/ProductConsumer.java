package com.ambo.service;

import com.ambo.entity.Product;
import com.ambo.model.ProductDTO;
import io.smallrye.common.annotation.Blocking;
import io.vertx.core.json.JsonObject;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import org.eclipse.microprofile.reactive.messaging.Incoming;
import org.jboss.logging.Logger;

@ApplicationScoped
public class ProductConsumer {

    private static final Logger LOG = Logger.getLogger(ProductConsumer.class);

    @Incoming("products-in")
    @Blocking
    @Transactional
    public void consume(String payload) {
        ProductDTO productDTO = new JsonObject(payload).mapTo(ProductDTO.class);
        LOG.infof("Menerima data dari Kafka: %s", productDTO);

        // Manipulasi data sederhana: Ubah category ke UPPERCASE
        String manipulatedCategory = productDTO.category != null ? productDTO.category.toUpperCase() : "UNKNOWN";

        // Simpan ke database
        Product product = new Product(productDTO.name, productDTO.price, manipulatedCategory);
        product.persist();

        LOG.infof("Data berhasil disimpan ke database dengan ID: %d", product.id);
    }
}
