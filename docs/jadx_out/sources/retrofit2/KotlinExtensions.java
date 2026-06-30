package retrofit2;

import androidx.exifinterface.media.ExifInterface;
import g6.k;
import g6.l;
import java.lang.reflect.Method;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: loaded from: classes2.dex */
public final class KotlinExtensions {

    /* JADX INFO: renamed from: retrofit2.KotlinExtensions$suspendAndThrow$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.e(c = "retrofit2.KotlinExtensions", f = "KotlinExtensions.kt", l = {113}, m = "suspendAndThrow")
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KotlinExtensions.suspendAndThrow(null, this);
        }
    }

    public static final <T> Object await(Call<T> call, Continuation continuation) {
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(k6.c.a(continuation), 1);
        final CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
        cancellableContinuation.invokeOnCancellation(new KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$1(call));
        call.enqueue(new Callback<T>() { // from class: retrofit2.KotlinExtensions$await$2$2
            @Override // retrofit2.Callback
            public void onFailure(Call<T> call2, Throwable t7) {
                j.f(call2, "call");
                j.f(t7, "t");
                Continuation continuation2 = cancellableContinuation;
                k.a aVar = k.f8271a;
                continuation2.resumeWith(k.a(l.a(t7)));
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<T> call2, Response<T> response) {
                j.f(call2, "call");
                j.f(response, "response");
                if (!response.isSuccessful()) {
                    Continuation continuation2 = cancellableContinuation;
                    HttpException httpException = new HttpException(response);
                    k.a aVar = k.f8271a;
                    continuation2.resumeWith(k.a(l.a(httpException)));
                    return;
                }
                T tBody = response.body();
                if (tBody != null) {
                    cancellableContinuation.resumeWith(k.a(tBody));
                    return;
                }
                Object objTag = call2.request().tag(Invocation.class);
                if (objTag == null) {
                    j.n();
                }
                j.b(objTag, "call.request().tag(Invocation::class.java)!!");
                Method method = ((Invocation) objTag).method();
                StringBuilder sb = new StringBuilder();
                sb.append("Response from ");
                j.b(method, "method");
                Class<?> declaringClass = method.getDeclaringClass();
                j.b(declaringClass, "method.declaringClass");
                sb.append(declaringClass.getName());
                sb.append('.');
                sb.append(method.getName());
                sb.append(" was null but response body type was declared as non-null");
                g6.e eVar = new g6.e(sb.toString());
                Continuation continuation3 = cancellableContinuation;
                k.a aVar2 = k.f8271a;
                continuation3.resumeWith(k.a(l.a(eVar)));
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == k6.d.b()) {
            kotlin.coroutines.jvm.internal.g.b(continuation);
        }
        return result;
    }

    public static final <T> Object awaitNullable(Call<T> call, Continuation continuation) {
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(k6.c.a(continuation), 1);
        final CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
        cancellableContinuation.invokeOnCancellation(new KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$2(call));
        call.enqueue(new Callback<T>() { // from class: retrofit2.KotlinExtensions$await$4$2
            @Override // retrofit2.Callback
            public void onFailure(Call<T> call2, Throwable t7) {
                j.f(call2, "call");
                j.f(t7, "t");
                Continuation continuation2 = cancellableContinuation;
                k.a aVar = k.f8271a;
                continuation2.resumeWith(k.a(l.a(t7)));
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<T> call2, Response<T> response) {
                j.f(call2, "call");
                j.f(response, "response");
                if (response.isSuccessful()) {
                    cancellableContinuation.resumeWith(k.a(response.body()));
                    return;
                }
                Continuation continuation2 = cancellableContinuation;
                HttpException httpException = new HttpException(response);
                k.a aVar = k.f8271a;
                continuation2.resumeWith(k.a(l.a(httpException)));
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == k6.d.b()) {
            kotlin.coroutines.jvm.internal.g.b(continuation);
        }
        return result;
    }

    public static final <T> Object awaitResponse(Call<T> call, Continuation continuation) {
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(k6.c.a(continuation), 1);
        final CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
        cancellableContinuation.invokeOnCancellation(new KotlinExtensions$awaitResponse$$inlined$suspendCancellableCoroutine$lambda$1(call));
        call.enqueue(new Callback<T>() { // from class: retrofit2.KotlinExtensions$awaitResponse$2$2
            @Override // retrofit2.Callback
            public void onFailure(Call<T> call2, Throwable t7) {
                j.f(call2, "call");
                j.f(t7, "t");
                Continuation continuation2 = cancellableContinuation;
                k.a aVar = k.f8271a;
                continuation2.resumeWith(k.a(l.a(t7)));
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<T> call2, Response<T> response) {
                j.f(call2, "call");
                j.f(response, "response");
                cancellableContinuation.resumeWith(k.a(response));
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == k6.d.b()) {
            kotlin.coroutines.jvm.internal.g.b(continuation);
        }
        return result;
    }

    public static final /* synthetic */ <T> T create(Retrofit create) {
        j.f(create, "$this$create");
        j.i(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) create.create(Object.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object suspendAndThrow(final java.lang.Exception r4, kotlin.coroutines.Continuation r5) throws java.lang.Throwable {
        /*
            boolean r0 = r5 instanceof retrofit2.KotlinExtensions.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            retrofit2.KotlinExtensions$suspendAndThrow$1 r0 = (retrofit2.KotlinExtensions.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            retrofit2.KotlinExtensions$suspendAndThrow$1 r0 = new retrofit2.KotlinExtensions$suspendAndThrow$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = k6.b.b()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.L$0
            java.lang.Exception r4 = (java.lang.Exception) r4
            g6.l.b(r5)
            goto L5c
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            g6.l.b(r5)
            r0.L$0 = r4
            r0.label = r3
            kotlinx.coroutines.CoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getDefault()
            r0.getContext()
            retrofit2.KotlinExtensions$suspendAndThrow$$inlined$suspendCoroutineUninterceptedOrReturn$lambda$1 r2 = new retrofit2.KotlinExtensions$suspendAndThrow$$inlined$suspendCoroutineUninterceptedOrReturn$lambda$1
            r2.<init>()
            r4 = 0
            r5.dispatch(r4, r2)
            java.lang.Object r4 = k6.b.b()
            java.lang.Object r5 = k6.b.b()
            if (r4 != r5) goto L59
            kotlin.coroutines.jvm.internal.g.b(r0)
        L59:
            if (r4 != r1) goto L5c
            return r1
        L5c:
            g6.q r4 = g6.q.f8277a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.KotlinExtensions.suspendAndThrow(java.lang.Exception, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
