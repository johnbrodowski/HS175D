package y3;

import android.media.AudioRecord;
import android.os.AsyncTask;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class c extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f13198a = "RecordTask";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f13199b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f13200c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f13201d = 44100;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f13202e = 12;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f13203f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f13204g = false;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Void doInBackground(Void... voidArr) {
        try {
            int minBufferSize = AudioRecord.getMinBufferSize(this.f13201d, this.f13202e, this.f13203f);
            AudioRecord audioRecord = new AudioRecord(1, this.f13201d, this.f13202e, this.f13203f, minBufferSize);
            audioRecord.startRecording();
            a aVar = new a(this.f13204g);
            byte[] bArr = new byte[minBufferSize];
            while (this.f13200c) {
                Log.i("RecordTask", "record.read START");
                int i7 = audioRecord.read(bArr, 0, minBufferSize);
                Log.i("RecordTask", "record.read END");
                if (-3 != i7) {
                    aVar.d(bArr);
                }
            }
            audioRecord.stop();
            aVar.b();
            return null;
        } catch (Exception e8) {
            e8.printStackTrace();
            return null;
        }
    }

    public void b(boolean z7) {
        this.f13200c = z7;
    }

    public void c(boolean z7) {
        this.f13204g = z7;
    }
}
