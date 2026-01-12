import com.google.common.base.Stopwatch;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

@Slf4j
public class UserDao {
    // use synchronized to simulate an even higher load by allowing only one thread to go through
    public synchronized User fetchByName(String name) {
        // simulate db fetch which takes 0.5 sec
        Stopwatch started = Stopwatch.createStarted();
        LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(500));
        User user = new User(name);
        long elapsed = started.elapsed(TimeUnit.MILLISECONDS);
        log.info("Took {} ms to fetch user", elapsed);
        return user;
    }
}
