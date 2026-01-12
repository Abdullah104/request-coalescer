public class UserController {
    private final boolean isCoalescingEnabled;
    UserDao userDao;
    RequestCoalescer<User> requestCoalescer;

    public UserController(UserDao userDao, boolean isCoalescingEnabled) {
        this.isCoalescingEnabled = isCoalescingEnabled;
        this.userDao = userDao;
        this.requestCoalescer = new RequestCoalescer<>();
    }

    public User lookupName(String name) {
        if (isCoalescingEnabled) return requestCoalescer.subscribe(name, () -> userDao.fetchByName(name));
        else return userDao.fetchByName(name);
    }
}
