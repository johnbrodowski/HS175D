package okio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public interface BufferedSink extends Sink, WritableByteChannel {
    Buffer buffer();

    BufferedSink emit() throws IOException;

    BufferedSink emitCompleteSegments() throws IOException;

    @Override // okio.Sink, java.io.Flushable
    void flush() throws IOException;

    Buffer getBuffer();

    OutputStream outputStream();

    BufferedSink write(ByteString byteString) throws IOException;

    BufferedSink write(ByteString byteString, int i7, int i8) throws IOException;

    BufferedSink write(Source source, long j7) throws IOException;

    BufferedSink write(byte[] bArr) throws IOException;

    BufferedSink write(byte[] bArr, int i7, int i8) throws IOException;

    long writeAll(Source source) throws IOException;

    BufferedSink writeByte(int i7) throws IOException;

    BufferedSink writeDecimalLong(long j7) throws IOException;

    BufferedSink writeHexadecimalUnsignedLong(long j7) throws IOException;

    BufferedSink writeInt(int i7) throws IOException;

    BufferedSink writeIntLe(int i7) throws IOException;

    BufferedSink writeLong(long j7) throws IOException;

    BufferedSink writeLongLe(long j7) throws IOException;

    BufferedSink writeShort(int i7) throws IOException;

    BufferedSink writeShortLe(int i7) throws IOException;

    BufferedSink writeString(String str, int i7, int i8, Charset charset) throws IOException;

    BufferedSink writeString(String str, Charset charset) throws IOException;

    BufferedSink writeUtf8(String str) throws IOException;

    BufferedSink writeUtf8(String str, int i7, int i8) throws IOException;

    BufferedSink writeUtf8CodePoint(int i7) throws IOException;
}
