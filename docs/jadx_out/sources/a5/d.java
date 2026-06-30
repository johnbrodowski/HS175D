package a5;

import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f185g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f186h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f187i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f188j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f189k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f190l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f191m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f192n;

    public d(int i7, int i8, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, int i9, int i10, int i11, long j15) {
        this.f179a = i7;
        this.f180b = i8;
        this.f181c = j7;
        this.f182d = j8;
        this.f183e = j9;
        this.f184f = j10;
        this.f185g = j11;
        this.f186h = j12;
        this.f187i = j13;
        this.f188j = j14;
        this.f189k = i9;
        this.f190l = i10;
        this.f191m = i11;
        this.f192n = j15;
    }

    public void a(PrintWriter printWriter) {
        printWriter.println("===============BEGIN PICASSO STATS ===============");
        printWriter.println("Memory Cache Stats");
        printWriter.print("  Max Cache Size: ");
        printWriter.println(this.f179a);
        printWriter.print("  Cache Size: ");
        printWriter.println(this.f180b);
        printWriter.print("  Cache % Full: ");
        printWriter.println((int) Math.ceil((this.f180b / this.f179a) * 100.0f));
        printWriter.print("  Cache Hits: ");
        printWriter.println(this.f181c);
        printWriter.print("  Cache Misses: ");
        printWriter.println(this.f182d);
        printWriter.println("Network Stats");
        printWriter.print("  Download Count: ");
        printWriter.println(this.f189k);
        printWriter.print("  Total Download Size: ");
        printWriter.println(this.f183e);
        printWriter.print("  Average Download Size: ");
        printWriter.println(this.f186h);
        printWriter.println("Bitmap Stats");
        printWriter.print("  Total Bitmaps Decoded: ");
        printWriter.println(this.f190l);
        printWriter.print("  Total Bitmap Size: ");
        printWriter.println(this.f184f);
        printWriter.print("  Total Transformed Bitmaps: ");
        printWriter.println(this.f191m);
        printWriter.print("  Total Transformed Bitmap Size: ");
        printWriter.println(this.f185g);
        printWriter.print("  Average Bitmap Size: ");
        printWriter.println(this.f187i);
        printWriter.print("  Average Transformed Bitmap Size: ");
        printWriter.println(this.f188j);
        printWriter.println("===============END PICASSO STATS ===============");
        printWriter.flush();
    }

    public String toString() {
        return "StatsSnapshot{maxSize=" + this.f179a + ", size=" + this.f180b + ", cacheHits=" + this.f181c + ", cacheMisses=" + this.f182d + ", downloadCount=" + this.f189k + ", totalDownloadSize=" + this.f183e + ", averageDownloadSize=" + this.f186h + ", totalOriginalBitmapSize=" + this.f184f + ", totalTransformedBitmapSize=" + this.f185g + ", averageOriginalBitmapSize=" + this.f187i + ", averageTransformedBitmapSize=" + this.f188j + ", originalBitmapCount=" + this.f190l + ", transformedBitmapCount=" + this.f191m + ", timeStamp=" + this.f192n + '}';
    }
}
