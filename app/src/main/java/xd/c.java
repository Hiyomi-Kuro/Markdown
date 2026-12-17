package xd;

import android.util.Pair;
import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f23263a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SparseArray f23264b = new SparseArray();

    public synchronized Pair a(int i10) {
        Pair pair;
        pair = (Pair) this.f23264b.get(i10);
        this.f23264b.remove(i10);
        return pair;
    }

    public synchronized int b(org.apache.cordova.b bVar, int i10) {
        int i11;
        i11 = this.f23263a;
        this.f23263a = i11 + 1;
        this.f23264b.put(i11, new Pair(bVar, Integer.valueOf(i10)));
        return i11;
    }
}
