package x;

import android.util.Log;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;

/* JADX INFO: loaded from: classes.dex */
public final class d3 extends Handler {
    public static final d3 a = new d3();

    @Override // java.util.logging.Handler
    public final void close() {
    }

    @Override // java.util.logging.Handler
    public final void flush() {
    }

    @Override // java.util.logging.Handler
    public final void publish(LogRecord logRecord) {
        int i;
        int iMin;
        yn0.m(logRecord, "record");
        CopyOnWriteArraySet copyOnWriteArraySet = c3.a;
        String loggerName = logRecord.getLoggerName();
        yn0.l(loggerName, "record.loggerName");
        int iIntValue = logRecord.getLevel().intValue();
        Level level = Level.INFO;
        if (iIntValue > level.intValue()) {
            i = 5;
        } else {
            i = logRecord.getLevel().intValue() == level.intValue() ? 4 : 3;
        }
        String message = logRecord.getMessage();
        yn0.l(message, "record.message");
        Throwable thrown = logRecord.getThrown();
        String strP0 = (String) c3.b.get(loggerName);
        if (strP0 == null) {
            strP0 = xi0.p0(loggerName, 23);
        }
        if (Log.isLoggable(strP0, i)) {
            if (thrown != null) {
                message = message + '\n' + Log.getStackTraceString(thrown);
            }
            int length = message.length();
            int i2 = 0;
            while (i2 < length) {
                int iY = wi0.Y(message, '\n', i2, false, 4);
                if (iY == -1) {
                    iY = length;
                }
                while (true) {
                    iMin = Math.min(iY, i2 + 4000);
                    String strSubstring = message.substring(i2, iMin);
                    yn0.l(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    Log.println(i, strP0, strSubstring);
                    if (iMin >= iY) {
                        break;
                    } else {
                        i2 = iMin;
                    }
                }
                i2 = iMin + 1;
            }
        }
    }
}
