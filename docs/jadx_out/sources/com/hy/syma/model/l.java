package com.hy.syma.model;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.File;
import java.io.Serializable;
import org.libsdl.app.MusicInfo;

/* JADX INFO: loaded from: classes.dex */
public class l implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f6037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f6038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MusicInfo f6039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f6040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6041e = true;

    public l(a aVar) {
        this.f6040d = aVar;
    }

    public int a() {
        return this.f6040d.a();
    }

    public String b() {
        if (this.f6041e) {
            if (this.f6040d.c() == null || !new File(this.f6040d.c()).exists()) {
                return null;
            }
            return this.f6040d.c();
        }
        if (this.f6038b == null || !new File(this.f6038b).exists()) {
            return null;
        }
        return this.f6038b;
    }

    public int c() {
        int iD = this.f6041e ? this.f6040d.d() : ((int) this.f6039c.getDuration()) / 1000;
        if (iD <= 20) {
            return 60;
        }
        if (iD > 20 && iD <= 40) {
            return 120;
        }
        if (iD <= 40 || iD > 60) {
            return 240;
        }
        return SubsamplingScaleImageView.ORIENTATION_180;
    }

    public MusicInfo d() {
        return this.f6039c;
    }

    public String e() {
        return this.f6041e ? this.f6040d.b() : this.f6039c.getName();
    }

    public String f() {
        return this.f6039c.getFilePath();
    }

    public int g() {
        return j() ? this.f6040d.d() : (int) (this.f6039c.getDuration() / 1000);
    }

    public boolean h() {
        return this.f6037a;
    }

    public boolean i() {
        return b() != null && new File(b()).exists();
    }

    public boolean j() {
        return this.f6041e;
    }

    public void k(boolean z7) {
        this.f6037a = z7;
    }

    public void l() {
        this.f6037a = !this.f6037a;
    }

    public void m(String str) {
        this.f6038b = str;
    }

    public String toString() {
        return "MusicManagerInfo{isCollection=" + this.f6037a + ", localPath='" + this.f6038b + "', musicInfo=" + this.f6039c + ", aacInfo=" + this.f6040d.toString() + ", isLocal=" + this.f6041e + '}';
    }

    public l(MusicInfo musicInfo) {
        this.f6039c = musicInfo;
    }
}
