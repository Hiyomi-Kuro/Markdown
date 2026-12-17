package androidx.compose.ui.platform;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class __NativeAlias_i2_7ca6ee {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class[] f2938a = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ boolean f2939q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ z5.f f2940r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ String f2941s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z10, z5.f fVar, String str) {
            super(0);
            this.f2939q = z10;
            this.f2940r = fVar;
            this.f2941s = str;
        }

        public final void a() {
            if (this.f2939q) {
                this.f2940r.e(this.f2941s);
            }
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f2942q = new b();

        b() {
            super(1);
        }

        @Override // l9.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean m(Object obj) {
            return Boolean.valueOf(__NativeAlias_i2_7ca6ee.f(obj));
        }
    }

    public static final __NativeAlias_g2_7ca6ee b(View view, z5.i iVar) {
        Object parent = view.getParent();
        m9.t.c(parent, "null cannot be cast to non-null type android.view.View");
        View view2 = (View) parent;
        Object tag = view2.getTag(k1.s.H);
        String strValueOf = tag instanceof String ? (String) tag : null;
        if (strValueOf == null) {
            strValueOf = String.valueOf(view2.getId());
        }
        return c(strValueOf, iVar);
    }

    public static final __NativeAlias_g2_7ca6ee c(String str, z5.i iVar) {
        boolean z10;
        String str2 = g1.g.class.getSimpleName() + ':' + str;
        z5.f fVarQ = iVar.q();
        Bundle bundleA = fVarQ.a(str2);
        final g1.g gVarC = g1.j.c(bundleA != null ? h(bundleA) : null, b.f2942q);
        try {
            fVarQ.c(str2, new z5.f.b() { // from class: androidx.compose.ui.platform.h2
                @Override // z5.f.b
                public final Bundle a() {
                    return __NativeAlias_i2_7ca6ee.d(gVarC);
                }
            });
            z10 = true;
        } catch (IllegalArgumentException unused) {
            z10 = false;
        }
        return new __NativeAlias_g2_7ca6ee(gVarC, new a(z10, fVarQ, str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle d(g1.g gVar) {
        return g(gVar.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(Object obj) {
        if (obj instanceof h1.x) {
            h1.x xVar = (h1.x) obj;
            if (xVar.c() != x0.a5.h() && xVar.c() != x0.a5.n() && xVar.c() != x0.a5.k()) {
                return false;
            }
            Object value = xVar.getValue();
            if (value == null) {
                return true;
            }
            return f(value);
        }
        if ((obj instanceof y8.i) && (obj instanceof Serializable)) {
            return false;
        }
        for (Class cls : f2938a) {
            if (cls.isInstance(obj)) {
                return true;
            }
        }
        return false;
    }

    private static final Bundle g(Map map) {
        Bundle bundle = new Bundle();
        for (Object entryObject : map.entrySet()) {
            Map.Entry entry = (Map.Entry) entryObject;
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            bundle.putParcelableArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
        }
        return bundle;
    }

    private static final Map h(Bundle bundle) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : bundle.keySet()) {
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(str);
            m9.t.c(parcelableArrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>");
            linkedHashMap.put(str, parcelableArrayList);
        }
        return linkedHashMap;
    }
}
