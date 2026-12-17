package i1;

import a1.f;
import androidx.appcompat.app.g0;
import h1.l;
import java.util.Map;
import p.a1;
import y8.c0;
import y8.v;
import z8.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static f f11811a;

    public static final void b(f fVar, l lVar, l lVar2, Map map) {
        if (fVar.size() > 0) {
            g0.a(fVar.get(0));
            if (map == null) {
                throw null;
            }
            throw null;
        }
    }

    public static final void c(l lVar, a1 a1Var) {
        f fVar = f11811a;
        if (fVar == null || fVar.isEmpty()) {
            return;
        }
        if (a1Var == null || z0.f.a(a1Var) == null) {
            x0.d();
        }
        if (fVar.size() <= 0) {
            return;
        }
        g0.a(fVar.get(0));
        throw null;
    }

    public static final void d(l lVar) {
        f fVar = f11811a;
        if (fVar == null || fVar.size() <= 0) {
            return;
        }
        g0.a(fVar.get(0));
        throw null;
    }

    public static final v e(f fVar, l lVar, boolean z10, l9.l lVar2, l9.l lVar3) {
        if (fVar.size() <= 0) {
            return c0.a(new a(lVar2, lVar3), null);
        }
        g0.a(fVar.get(0));
        throw null;
    }

    public static final f a() { return f11811a; }
}

