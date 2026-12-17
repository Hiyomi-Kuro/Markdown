package androidx.room;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class k implements c6.c.InterfaceC0118c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f5646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c6.c.InterfaceC0118c f5647c;

    k(String str, File file, c6.c.InterfaceC0118c interfaceC0118c) {
        this.f5645a = str;
        this.f5646b = file;
        this.f5647c = interfaceC0118c;
    }

    @Override // c6.c.InterfaceC0118c
    public c6.c a(c6.c.b bVar) {
        return new j(bVar.f7075a, this.f5645a, this.f5646b, bVar.f7077c.f7074a, this.f5647c.a(bVar));
    }
}
