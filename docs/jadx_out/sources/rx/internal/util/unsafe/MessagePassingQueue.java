package rx.internal.util.unsafe;

/* JADX INFO: loaded from: classes2.dex */
interface MessagePassingQueue<M> {
    boolean isEmpty();

    boolean offer(M m7);

    M peek();

    M poll();

    int size();
}
