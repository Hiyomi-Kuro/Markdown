package com.google.android.material.carousel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f7962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f7963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f7964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f7965d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f7966a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private C0129c f7968c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private C0129c f7969d;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f7967b = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f7970e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f7971f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f7972g = 0.0f;

        b(float f10) {
            this.f7966a = f10;
        }

        private static float f(float f10, float f11, int i10, int i11) {
            return (f10 - (i10 * f11)) + (i11 * f11);
        }

        b a(float f10, float f11, float f12) {
            return b(f10, f11, f12, false);
        }

        b b(float f10, float f11, float f12, boolean z10) {
            if (f12 <= 0.0f) {
                return this;
            }
            C0129c c0129c = new C0129c(Float.MIN_VALUE, f10, f11, f12);
            if (z10) {
                if (this.f7968c == null) {
                    this.f7968c = c0129c;
                    this.f7970e = this.f7967b.size();
                }
                if (this.f7971f != -1 && this.f7967b.size() - this.f7971f > 1) {
                    throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                }
                if (f12 != this.f7968c.f7976d) {
                    throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
                this.f7969d = c0129c;
                this.f7971f = this.f7967b.size();
            } else {
                if (this.f7968c == null && c0129c.f7976d < this.f7972g) {
                    throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
                }
                if (this.f7969d != null && c0129c.f7976d > this.f7972g) {
                    throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                }
            }
            this.f7972g = c0129c.f7976d;
            this.f7967b.add(c0129c);
            return this;
        }

        b c(float f10, float f11, float f12, int i10) {
            return d(f10, f11, f12, i10, false);
        }

        b d(float f10, float f11, float f12, int i10, boolean z10) {
            if (i10 > 0 && f12 > 0.0f) {
                for (int i11 = 0; i11 < i10; i11++) {
                    b((i11 * f12) + f10, f11, f12, z10);
                }
            }
            return this;
        }

        c e() {
            if (this.f7968c == null) {
                throw new IllegalStateException("There must be a keyline marked as focal.");
            }
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < this.f7967b.size(); i10++) {
                C0129c c0129c = (C0129c) this.f7967b.get(i10);
                arrayList.add(new C0129c(f(this.f7968c.f7974b, this.f7966a, this.f7970e, i10), c0129c.f7974b, c0129c.f7975c, c0129c.f7976d));
            }
            return new c(this.f7966a, arrayList, this.f7970e, this.f7971f);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.carousel.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class C0129c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final float f7973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final float f7974b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final float f7975c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final float f7976d;

        C0129c(float f10, float f11, float f12, float f13) {
            this.f7973a = f10;
            this.f7974b = f11;
            this.f7975c = f12;
            this.f7976d = f13;
        }

        static C0129c a(C0129c c0129c, C0129c c0129c2, float f10) {
            return new C0129c(q7.a.a(c0129c.f7973a, c0129c2.f7973a, f10), q7.a.a(c0129c.f7974b, c0129c2.f7974b, f10), q7.a.a(c0129c.f7975c, c0129c2.f7975c, f10), q7.a.a(c0129c.f7976d, c0129c2.f7976d, f10));
        }
    }

    static c i(c cVar, c cVar2, float f10) {
        if (cVar.d() != cVar2.d()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
        }
        List listE = cVar.e();
        List listE2 = cVar2.e();
        if (listE.size() != listE2.size()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < cVar.e().size(); i10++) {
            arrayList.add(C0129c.a((C0129c) listE.get(i10), (C0129c) listE2.get(i10), f10));
        }
        return new c(cVar.d(), arrayList, q7.a.c(cVar.b(), cVar2.b(), f10), q7.a.c(cVar.g(), cVar2.g(), f10));
    }

    static c j(c cVar) {
        b bVar = new b(cVar.d());
        float f10 = cVar.c().f7974b - (cVar.c().f7976d / 2.0f);
        int size = cVar.e().size() - 1;
        while (size >= 0) {
            C0129c c0129c = (C0129c) cVar.e().get(size);
            bVar.b((c0129c.f7976d / 2.0f) + f10, c0129c.f7975c, c0129c.f7976d, size >= cVar.b() && size <= cVar.g());
            f10 += c0129c.f7976d;
            size--;
        }
        return bVar.e();
    }

    C0129c a() {
        return (C0129c) this.f7963b.get(this.f7964c);
    }

    int b() {
        return this.f7964c;
    }

    C0129c c() {
        return (C0129c) this.f7963b.get(0);
    }

    float d() {
        return this.f7962a;
    }

    List e() {
        return this.f7963b;
    }

    C0129c f() {
        return (C0129c) this.f7963b.get(this.f7965d);
    }

    int g() {
        return this.f7965d;
    }

    C0129c h() {
        List list = this.f7963b;
        return (C0129c) list.get(list.size() - 1);
    }

    private c(float f10, List list, int i10, int i11) {
        this.f7962a = f10;
        this.f7963b = Collections.unmodifiableList(list);
        this.f7964c = i10;
        this.f7965d = i11;
    }
}
