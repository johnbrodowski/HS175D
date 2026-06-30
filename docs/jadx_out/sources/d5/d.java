package d5;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
public class d implements Callback {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final b f7661c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f7662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f7663b;

    public interface b {
        Object extract(Object obj);
    }

    public d(f fVar, b bVar) {
        this.f7662a = fVar;
        this.f7663b = bVar;
    }

    @Override // retrofit2.Callback
    public void onFailure(Call call, Throwable th) {
        f fVar = this.f7662a;
        if (fVar != null) {
            fVar.onError(c.h(th));
        }
    }

    @Override // retrofit2.Callback
    public void onResponse(Call call, Response response) {
        if (this.f7662a != null) {
            if (response.isSuccessful()) {
                this.f7662a.onSuccess(this.f7663b.extract(response.body()));
            } else {
                this.f7662a.onError(c.g(response));
            }
        }
    }

    public d(f fVar) {
        this(fVar, f7661c);
    }

    static final class a implements b {
        a() {
        }

        @Override // d5.d.b
        public Object extract(Object obj) {
            return obj;
        }
    }
}
