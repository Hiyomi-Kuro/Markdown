package com.capacitorjs.plugins.browser;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7434a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f7435b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f7436c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    interface a {
        void a();
    }

    public f(a aVar) {
        this.f7436c = aVar;
    }

    private void a() {
        a aVar;
        if (this.f7434a <= 0) {
            if (!this.f7435b && (aVar = this.f7436c) != null) {
                aVar.a();
            }
            this.f7435b = true;
        }
    }

    public void b() {
        this.f7434a++;
    }

    public void c() {
        this.f7434a--;
        a();
    }

    public void d() {
        this.f7434a = 0;
        this.f7435b = false;
    }
}
