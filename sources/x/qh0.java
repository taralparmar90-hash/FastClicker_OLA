package x;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class qh0 extends m7 {
    public final Socket m;

    public qh0(Socket socket) {
        this.m = socket;
    }

    @Override // x.m7
    public final IOException k(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // x.m7
    public final void l() {
        Level level;
        StringBuilder sb;
        Logger logger;
        Throwable th;
        Socket socket = this.m;
        try {
            socket.close();
        } catch (AssertionError e) {
            if (!eq.x(e)) {
                throw e;
            }
            Logger logger2 = v00.a;
            level = Level.WARNING;
            sb = new StringBuilder("Failed to close timed out socket ");
            th = e;
            logger = logger2;
            sb.append(socket);
            logger.log(level, sb.toString(), th);
        } catch (Exception e2) {
            Logger logger3 = v00.a;
            level = Level.WARNING;
            sb = new StringBuilder("Failed to close timed out socket ");
            th = e2;
            logger = logger3;
            sb.append(socket);
            logger.log(level, sb.toString(), th);
        }
    }
}
