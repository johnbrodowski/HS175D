package w5;

/* JADX INFO: loaded from: classes.dex */
public final class h extends a implements Runnable {
    private static final long serialVersionUID = 1811839108042568751L;

    public h(Runnable runnable) {
        super(runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f12673b = Thread.currentThread();
        try {
            this.f12672a.run();
        } finally {
            try {
            } finally {
            }
        }
    }
}
