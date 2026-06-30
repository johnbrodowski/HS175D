package rx.schedulers;

/* JADX INFO: loaded from: classes2.dex */
public final class Timestamped<T> {
    private final long timestampMillis;
    private final T value;

    public Timestamped(long j7, T t7) {
        this.value = t7;
        this.timestampMillis = j7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Timestamped)) {
            return false;
        }
        Timestamped timestamped = (Timestamped) obj;
        if (this.timestampMillis != timestamped.timestampMillis) {
            return false;
        }
        T t7 = this.value;
        if (t7 == null) {
            if (timestamped.value != null) {
                return false;
            }
        } else if (!t7.equals(timestamped.value)) {
            return false;
        }
        return true;
    }

    public long getTimestampMillis() {
        return this.timestampMillis;
    }

    public T getValue() {
        return this.value;
    }

    public int hashCode() {
        long j7 = this.timestampMillis;
        int i7 = (((int) (j7 ^ (j7 >>> 32))) + 31) * 31;
        T t7 = this.value;
        return i7 + (t7 == null ? 0 : t7.hashCode());
    }

    public String toString() {
        return String.format("Timestamped(timestampMillis = %d, value = %s)", Long.valueOf(this.timestampMillis), this.value.toString());
    }
}
