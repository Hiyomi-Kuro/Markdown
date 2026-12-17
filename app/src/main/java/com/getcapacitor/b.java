package com.getcapacitor;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InterfaceC0126b f7563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f7564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7565c = false;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface a {
        void a(c1 c1Var);
    }

    /* JADX INFO: renamed from: com.getcapacitor.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface InterfaceC0126b {
        void a(Boolean bool);
    }

    protected void a(c1 c1Var) {
        a aVar = this.f7564b;
        if (aVar != null) {
            aVar.a(c1Var);
        }
    }

    public void b(boolean z10) {
        this.f7565c = z10;
        InterfaceC0126b interfaceC0126b = this.f7563a;
        if (interfaceC0126b != null) {
            interfaceC0126b.a(Boolean.valueOf(z10));
        }
    }

    public boolean c() {
        return this.f7565c;
    }

    public void d(a aVar) {
        this.f7564b = aVar;
    }

    public void e(InterfaceC0126b interfaceC0126b) {
        this.f7563a = interfaceC0126b;
    }
}
