package s4;

import java.io.File;
import java.util.List;
import m9.t;
import m9.v;
import oc.j0;
import oc.k0;
import oc.m2;
import oc.x0;
import p4.e0;
import p4.j;
import p4.o;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f18175a = new e();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ l9.a f18176q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l9.a aVar) {
            super(0);
            this.f18176q = aVar;
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final File b() {
            File file = (File) this.f18176q.b();
            if (t.a(j9.c.a(file), "preferences_pb")) {
                File absoluteFile = file.getAbsoluteFile();
                t.d(absoluteFile, "file.absoluteFile");
                return absoluteFile;
            }
            throw new IllegalStateException(("File extension for file: " + file + " does not match required extension for Preferences file: preferences_pb").toString());
        }
    }

    private e() {
    }

    public static /* synthetic */ p4.i c(e eVar, q4.b bVar, List list, j0 j0Var, l9.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bVar = null;
        }
        if ((i10 & 2) != 0) {
            list = u.l();
        }
        if ((i10 & 4) != 0) {
            j0Var = k0.a(x0.b().y(m2.b(null, 1, null)));
        }
        return eVar.b(bVar, list, j0Var, aVar);
    }

    public final p4.i a(e0 e0Var, q4.b bVar, List list, j0 j0Var) {
        t.e(e0Var, "storage");
        t.e(list, "migrations");
        t.e(j0Var, "scope");
        return new d(j.f15948a.b(e0Var, bVar, list, j0Var));
    }

    public final p4.i b(q4.b bVar, List list, j0 j0Var, l9.a aVar) {
        t.e(list, "migrations");
        t.e(j0Var, "scope");
        t.e(aVar, "produceFile");
        return new d(a(new o(h.f18178a, null, new a(aVar), 2, null), bVar, list, j0Var));
    }
}
