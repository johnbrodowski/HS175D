package d5;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
public class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f7659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Response f7660b;

    private c(Throwable th) {
        this.f7659a = th;
    }

    public static c g(Response response) {
        return new c(response);
    }

    public static c h(Throwable th) {
        return new c(th);
    }

    @Override // d5.a
    public String a() {
        Response response = this.f7660b;
        return (response == null || response.errorBody() == null) ? "" : this.f7660b.errorBody().contentType().toString();
    }

    @Override // d5.a
    public boolean b() {
        Throwable th = this.f7659a;
        return th != null && (th instanceof IOException);
    }

    @Override // d5.a
    public String c() {
        Response response = this.f7660b;
        return (response == null || response.raw().request() == null || this.f7660b.raw().request().url() == null) ? "" : this.f7660b.raw().request().url().toString();
    }

    @Override // d5.a
    public String d() {
        Throwable th = this.f7659a;
        if (th != null) {
            return th.getMessage();
        }
        StringBuilder sb = new StringBuilder();
        Response response = this.f7660b;
        if (response != null) {
            if (e5.f.b(response.message())) {
                sb.append(this.f7660b.message());
            } else {
                sb.append(this.f7660b.code());
            }
        }
        return sb.toString();
    }

    @Override // d5.a
    public String e() {
        Response response = this.f7660b;
        if (response != null && response.errorBody() != null) {
            try {
                return new String(this.f7660b.errorBody().bytes(), "UTF-8");
            } catch (UnsupportedEncodingException unused) {
                throw new AssertionError("UTF-8 must be supported");
            } catch (IOException unused2) {
            }
        }
        return "";
    }

    @Override // d5.a
    public boolean f() {
        Response response;
        return (this.f7659a != null || (response = this.f7660b) == null || response.isSuccessful()) ? false : true;
    }

    @Override // d5.a
    public int getStatus() {
        Response response = this.f7660b;
        if (response != null) {
            return response.code();
        }
        return -1;
    }

    private c(Response response) {
        this.f7660b = response;
    }
}
