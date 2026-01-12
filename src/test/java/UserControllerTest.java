import com.google.common.base.Stopwatch;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class UserControllerTest {
    @ParameterizedTest
    @ValueSource(booleans = {true, false})
    public void testLookupName(boolean isCoalescingEnabled) throws InterruptedException {
        UserController userController = new UserController(new UserDao(), isCoalescingEnabled);
        CountDownLatch latch = new CountDownLatch(10);
        Stopwatch timer = Stopwatch.createStarted();
        for (int i = 0; i < 10; i++) {
            CompletableFuture.runAsync(() -> {
                userController.lookupName("test");
                latch.countDown();
            });
        }
        boolean await = latch.await(10, TimeUnit.SECONDS);
        Assertions.assertTrue(await);
        long seconds = timer.elapsed(TimeUnit.SECONDS);
        IO.println("Took " + seconds + " seconds");
        if (isCoalescingEnabled) {
            Assertions.assertTrue(seconds <= 1);
        } else {
            Assertions.assertTrue(seconds >= 5);
        }
    }
}
