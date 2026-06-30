package m5;

import z5.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static RuntimeException a(Throwable th) {
        throw j.c(th);
    }

    public static void b(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }
}
