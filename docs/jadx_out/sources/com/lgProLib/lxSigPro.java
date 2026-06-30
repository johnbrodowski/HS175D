package com.lgProLib;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class lxSigPro extends lgPro {
    private static final lxSigPro mSigPro = new lxSigPro();

    private lxSigPro() {
        super(lgPro.TAG);
    }

    public static lxSigPro getLogicInstance() {
        return mSigPro;
    }

    public void initLib() {
        Log.w(lgPro.TAG, "onCreate: " + ntvVersion() + "  " + ntvBuildDate());
        SetDevId();
        Connect(0);
    }
}
