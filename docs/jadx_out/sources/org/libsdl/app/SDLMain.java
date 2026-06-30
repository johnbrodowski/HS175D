package org.libsdl.app;

/* JADX INFO: loaded from: classes.dex */
public class SDLMain extends Thread {
    private int followState;

    public SDLMain(int i7) {
        this.followState = i7;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        SDLActivity.nativeInit(SDLActivity.mSingleton.getArguments(this.followState));
    }
}
