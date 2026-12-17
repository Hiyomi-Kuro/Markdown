package ld;

import kd.g;
import m9.k;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static final g a(kd.b bVar) {
        t.e(bVar, "<this>");
        if (bVar instanceof kd.b.Daily) {
            return g.DAILY;
        }
        if (bVar instanceof kd.b.New) {
            return g.NEW;
        }
        if (t.a(bVar, kd.b.d.INSTANCE)) {
            return g.OPEN_APP;
        }
        if (bVar instanceof kd.b.OpenNote) {
            return g.OPEN_NOTE;
        }
        if (bVar instanceof kd.b.Search) {
            return g.SEARCH;
        }
        throw new y8.t();
    }

    public static final hd.b.Loaded b(kd.b bVar) {
        t.e(bVar, "<this>");
        String string = a(bVar).toString();
        if (bVar instanceof kd.b.Daily) {
            return new hd.b.Loaded(string, ((kd.b.Daily) bVar).getVaultName(), (String) null, (String) null, 12, (k) null);
        }
        if (bVar instanceof kd.b.New) {
            return new hd.b.Loaded(string, ((kd.b.New) bVar).getVaultName(), (String) null, (String) null, 12, (k) null);
        }
        if (t.a(bVar, kd.b.d.INSTANCE)) {
            return new hd.b.Loaded(string, (String) null, (String) null, (String) null, 14, (k) null);
        }
        if (bVar instanceof kd.b.OpenNote) {
            kd.b.OpenNote openNote = (kd.b.OpenNote) bVar;
            return new hd.b.Loaded(string, openNote.getVaultName(), openNote.getFileOrPath(), (String) null, 8, (k) null);
        }
        if (!(bVar instanceof kd.b.Search)) {
            throw new y8.t();
        }
        kd.b.Search search = (kd.b.Search) bVar;
        return new hd.b.Loaded(string, search.getVaultName(), (String) null, search.getQuery(), 4, (k) null);
    }
}
