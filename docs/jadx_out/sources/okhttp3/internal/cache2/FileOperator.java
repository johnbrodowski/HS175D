package okhttp3.internal.cache2;

import java.io.IOException;
import java.nio.channels.FileChannel;
import kotlin.jvm.internal.j;
import okio.Buffer;

/* JADX INFO: loaded from: classes.dex */
public final class FileOperator {
    private final FileChannel fileChannel;

    public FileOperator(FileChannel fileChannel) {
        j.e(fileChannel, "fileChannel");
        this.fileChannel = fileChannel;
    }

    public final void read(long j7, Buffer sink, long j8) throws IOException {
        j.e(sink, "sink");
        if (j8 < 0) {
            throw new IndexOutOfBoundsException();
        }
        while (j8 > 0) {
            long jTransferTo = this.fileChannel.transferTo(j7, j8, sink);
            j7 += jTransferTo;
            j8 -= jTransferTo;
        }
    }

    public final void write(long j7, Buffer source, long j8) throws IOException {
        j.e(source, "source");
        if (j8 < 0 || j8 > source.size()) {
            throw new IndexOutOfBoundsException();
        }
        while (j8 > 0) {
            long jTransferFrom = this.fileChannel.transferFrom(source, j7, j8);
            j7 += jTransferFrom;
            j8 -= jTransferFrom;
        }
    }
}
