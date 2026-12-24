package guru.springframework.listener;

import guru.springframework.domain.Product;
import guru.springframework.repositories.ProductRepository;
import org.junit.Test;

import java.util.Collections;
import java.util.Optional;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class ProductMessageListenerTest {
    private final ProductRepository products = mock(ProductRepository.class);
    private final ProductMessageListener listener = new ProductMessageListener(products);

    @Test
    public void marksTheProductAndCountsEachMessage() {
        Product product = new Product();
        when(products.findById(7L)).thenReturn(Optional.of(product));

        listener.receiveMessage(Collections.singletonMap("id", "7"));
        listener.receiveMessage(Collections.singletonMap("id", "7"));

        assertTrue(product.isMessageReceived());
        assertEquals(2, product.getMessageCount().intValue());
    }

    @Test
    public void ignoresMessagesForDeletedProducts() {
        when(products.findById(7L)).thenReturn(Optional.empty());
        listener.receiveMessage(Collections.singletonMap("id", "7"));
        verify(products, never()).save(any());
    }
}
