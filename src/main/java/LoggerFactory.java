package core;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggerFactory {

    private static final Logger logger = LogManager.getLogger("TMDBTests");

    public static Logger getLogger() {
        return logger;
    }
}
