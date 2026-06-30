package rx.internal.producers;

import rx.Producer;

/* JADX INFO: loaded from: classes2.dex */
public final class ProducerArbiter implements Producer {
    static final Producer NULL_PRODUCER = new Producer() { // from class: rx.internal.producers.ProducerArbiter.1
        @Override // rx.Producer
        public void request(long j7) {
        }
    };
    Producer currentProducer;
    boolean emitting;
    long missedProduced;
    Producer missedProducer;
    long missedRequested;
    long requested;

    public void emitLoop() {
        while (true) {
            synchronized (this) {
                try {
                    long j7 = this.missedRequested;
                    long j8 = this.missedProduced;
                    Producer producer = this.missedProducer;
                    if (j7 == 0 && j8 == 0 && producer == null) {
                        this.emitting = false;
                        return;
                    }
                    this.missedRequested = 0L;
                    this.missedProduced = 0L;
                    this.missedProducer = null;
                    long j9 = this.requested;
                    if (j9 != Long.MAX_VALUE) {
                        long j10 = j9 + j7;
                        if (j10 < 0 || j10 == Long.MAX_VALUE) {
                            this.requested = Long.MAX_VALUE;
                            j9 = Long.MAX_VALUE;
                        } else {
                            j9 = j10 - j8;
                            if (j9 < 0) {
                                throw new IllegalStateException("more produced than requested");
                            }
                            this.requested = j9;
                        }
                    }
                    if (producer == null) {
                        Producer producer2 = this.currentProducer;
                        if (producer2 != null && j7 != 0) {
                            producer2.request(j7);
                        }
                    } else if (producer == NULL_PRODUCER) {
                        this.currentProducer = null;
                    } else {
                        this.currentProducer = producer;
                        producer.request(j9);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void produced(long j7) {
        if (j7 <= 0) {
            throw new IllegalArgumentException("n > 0 required");
        }
        synchronized (this) {
            try {
                if (this.emitting) {
                    this.missedProduced += j7;
                    return;
                }
                this.emitting = true;
                try {
                    long j8 = this.requested;
                    if (j8 != Long.MAX_VALUE) {
                        long j9 = j8 - j7;
                        if (j9 < 0) {
                            throw new IllegalStateException("more items arrived than were requested");
                        }
                        this.requested = j9;
                    }
                    emitLoop();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.emitting = false;
                        throw th;
                    }
                }
            } finally {
            }
        }
    }

    @Override // rx.Producer
    public void request(long j7) {
        if (j7 < 0) {
            throw new IllegalArgumentException("n >= 0 required");
        }
        if (j7 == 0) {
            return;
        }
        synchronized (this) {
            try {
                if (this.emitting) {
                    this.missedRequested += j7;
                    return;
                }
                this.emitting = true;
                try {
                    long j8 = this.requested + j7;
                    if (j8 < 0) {
                        j8 = Long.MAX_VALUE;
                    }
                    this.requested = j8;
                    Producer producer = this.currentProducer;
                    if (producer != null) {
                        producer.request(j7);
                    }
                    emitLoop();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.emitting = false;
                        throw th;
                    }
                }
            } finally {
            }
        }
    }

    public void setProducer(Producer producer) {
        synchronized (this) {
            try {
                if (this.emitting) {
                    if (producer == null) {
                        producer = NULL_PRODUCER;
                    }
                    this.missedProducer = producer;
                    return;
                }
                this.emitting = true;
                try {
                    this.currentProducer = producer;
                    if (producer != null) {
                        producer.request(this.requested);
                    }
                    emitLoop();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.emitting = false;
                        throw th;
                    }
                }
            } finally {
            }
        }
    }
}
