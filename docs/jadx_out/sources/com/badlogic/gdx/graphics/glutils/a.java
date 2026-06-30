package com.badlogic.gdx.graphics.glutils;

import com.badlogic.gdx.graphics.glutils.ETC1;
import f.f;
import f0.j;
import n.e;
import n.j;
import n.n;

/* JADX INFO: loaded from: classes.dex */
public class a implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    m.a f680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ETC1.a f681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f683d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f684e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f685f = false;

    public a(m.a aVar, boolean z7) {
        this.f680a = aVar;
        this.f682c = z7;
    }

    @Override // n.n
    public int a() {
        return this.f683d;
    }

    @Override // n.n
    public boolean b() {
        return true;
    }

    @Override // n.n
    public n.b c() {
        return n.b.Custom;
    }

    @Override // n.n
    public boolean d() {
        return this.f685f;
    }

    @Override // n.n
    public boolean f() {
        throw new j("This TextureData implementation does not return a Pixmap");
    }

    @Override // n.n
    public void g(int i7) {
        if (!this.f685f) {
            throw new j("Call prepare() before calling consumeCompressedData()");
        }
        if (f.f7818b.h("GL_OES_compressed_ETC1_RGB8_texture")) {
            e eVar = f.f7822f;
            int i8 = ETC1.f675b;
            int i9 = this.f683d;
            int i10 = this.f684e;
            int iCapacity = this.f681b.f678c.capacity();
            ETC1.a aVar = this.f681b;
            eVar.h(i7, 0, i8, i9, i10, 0, iCapacity - aVar.f679d, aVar.f678c);
            if (i()) {
                f.f7823g.a(3553);
            }
        } else {
            n.j jVarA = ETC1.a(this.f681b, j.c.RGB565);
            f.f7822f.G(i7, 0, jVarA.j(), jVarA.n(), jVarA.l(), 0, jVarA.i(), jVarA.k(), jVarA.m());
            if (this.f682c) {
                y.f.a(i7, jVarA, jVarA.n(), jVarA.l());
            }
            jVarA.dispose();
            this.f682c = false;
        }
        this.f681b.dispose();
        this.f681b = null;
        this.f685f = false;
    }

    @Override // n.n
    public int getHeight() {
        return this.f684e;
    }

    @Override // n.n
    public n.j h() {
        throw new f0.j("This TextureData implementation does not return a Pixmap");
    }

    @Override // n.n
    public boolean i() {
        return this.f682c;
    }

    @Override // n.n
    public j.c j() {
        return j.c.RGB565;
    }

    @Override // n.n
    public void prepare() {
        if (this.f685f) {
            throw new f0.j("Already prepared");
        }
        m.a aVar = this.f680a;
        if (aVar == null && this.f681b == null) {
            throw new f0.j("Can only load once from ETC1Data");
        }
        if (aVar != null) {
            this.f681b = new ETC1.a(aVar);
        }
        ETC1.a aVar2 = this.f681b;
        this.f683d = aVar2.f676a;
        this.f684e = aVar2.f677b;
        this.f685f = true;
    }
}
