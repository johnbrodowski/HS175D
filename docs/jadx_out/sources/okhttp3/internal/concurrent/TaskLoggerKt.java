package okhttp3.internal.concurrent;

import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.v;
import okhttp3.internal.http2.Http2Connection;
import q6.a;

/* JADX INFO: loaded from: classes.dex */
public final class TaskLoggerKt {
    public static final String formatDuration(long j7) {
        String str;
        if (j7 <= -999500000) {
            str = ((j7 - ((long) 500000000)) / ((long) Http2Connection.DEGRADED_PONG_TIMEOUT_NS)) + " s ";
        } else if (j7 <= -999500) {
            str = ((j7 - ((long) 500000)) / ((long) 1000000)) + " ms";
        } else if (j7 <= 0) {
            str = ((j7 - ((long) 500)) / ((long) 1000)) + " µs";
        } else if (j7 < 999500) {
            str = ((j7 + ((long) 500)) / ((long) 1000)) + " µs";
        } else if (j7 < 999500000) {
            str = ((j7 + ((long) 500000)) / ((long) 1000000)) + " ms";
        } else {
            str = ((j7 + ((long) 500000000)) / ((long) Http2Connection.DEGRADED_PONG_TIMEOUT_NS)) + " s ";
        }
        v vVar = v.f8846a;
        String str2 = String.format("%6s", Arrays.copyOf(new Object[]{str}, 1));
        j.d(str2, "java.lang.String.format(format, *args)");
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void log(Task task, TaskQueue taskQueue, String str) {
        Logger logger = TaskRunner.Companion.getLogger();
        StringBuilder sb = new StringBuilder();
        sb.append(taskQueue.getName$okhttp());
        sb.append(' ');
        v vVar = v.f8846a;
        String str2 = String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1));
        j.d(str2, "java.lang.String.format(format, *args)");
        sb.append(str2);
        sb.append(": ");
        sb.append(task.getName());
        logger.fine(sb.toString());
    }

    public static final <T> T logElapsed(Task task, TaskQueue queue, a block) {
        long jNanoTime;
        j.e(task, "task");
        j.e(queue, "queue");
        j.e(block, "block");
        boolean zIsLoggable = TaskRunner.Companion.getLogger().isLoggable(Level.FINE);
        if (zIsLoggable) {
            jNanoTime = queue.getTaskRunner$okhttp().getBackend().nanoTime();
            log(task, queue, "starting");
        } else {
            jNanoTime = -1;
        }
        try {
            T t7 = (T) block.invoke();
            i.b(1);
            if (zIsLoggable) {
                log(task, queue, "finished run in " + formatDuration(queue.getTaskRunner$okhttp().getBackend().nanoTime() - jNanoTime));
            }
            i.a(1);
            return t7;
        } catch (Throwable th) {
            i.b(1);
            if (zIsLoggable) {
                log(task, queue, "failed a run in " + formatDuration(queue.getTaskRunner$okhttp().getBackend().nanoTime() - jNanoTime));
            }
            i.a(1);
            throw th;
        }
    }

    public static final void taskLog(Task task, TaskQueue queue, a messageBlock) {
        j.e(task, "task");
        j.e(queue, "queue");
        j.e(messageBlock, "messageBlock");
        if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE)) {
            log(task, queue, (String) messageBlock.invoke());
        }
    }
}
