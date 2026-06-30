package rx.schedulers;

/* JADX INFO: loaded from: classes2.dex */
public class TimeInterval<T> {
    private final long intervalInMilliseconds;
    private final T value;

    public TimeInterval(long j7, T t7) {
        this.value = t7;
        this.intervalInMilliseconds = j7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TimeInterval timeInterval = (TimeInterval) obj;
        if (this.intervalInMilliseconds != timeInterval.intervalInMilliseconds) {
            return false;
        }
        T t7 = this.value;
        if (t7 == null) {
            if (timeInterval.value != null) {
                return false;
            }
        } else if (!t7.equals(timeInterval.value)) {
            return false;
        }
        return true;
    }

    public long getIntervalInMilliseconds() {
        return this.intervalInMilliseconds;
    }

    public T getValue() {
        return this.value;
    }

    public int hashCode() {
        long j7 = this.intervalInMilliseconds;
        int i7 = (((int) (j7 ^ (j7 >>> 32))) + 31) * 31;
        T t7 = this.value;
        return i7 + (t7 == null ? 0 : t7.hashCode());
    }

    public String toString() {
        return "TimeInterval [intervalInMilliseconds=" + this.intervalInMilliseconds + ", value=" + this.value + "]";
    }
}
