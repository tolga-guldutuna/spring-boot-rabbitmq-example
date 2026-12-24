package guru.springframework;

import guru.springframework.domain.Product;
import guru.springframework.repositories.ProductRepository;
import guru.springframework.services.ProductService;
import org.junit.Assume;
import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.Assert.assertTrue;

/** Sends a message through a disposable broker. Skipped unless TEST_RABBITMQ_HOST is set. */
@RunWith(SpringRunner.class)
@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:rabbitmq-integration;DB_CLOSE_DELAY=-1")
public class RabbitMqIntegrationTest {
    @Autowired
    private ProductService productService;
    @Autowired
    private ProductRepository products;

    @BeforeClass
    public static void requireBroker() {
        Assume.assumeTrue(System.getenv("TEST_RABBITMQ_HOST") != null);
    }

    @Test
    public void messageReachesTheListenerAndUpdatesTheProduct() throws Exception {
        Product product = productService.saveOrUpdate(new Product());
        productService.sendProductMessage(String.valueOf(product.getId()));

        boolean received = false;
        for (int i = 0; i < 100 && !received; i++) {
            Thread.sleep(100);
            received = products.findById(product.getId()).get().isMessageReceived();
        }
        assertTrue(received);
    }
}
