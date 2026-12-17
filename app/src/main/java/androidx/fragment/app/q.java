package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.v0;
import androidx.lifecycle.w0;
import c.i0;
import c.k0;
import c.m0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q {
    private static boolean S;
    private androidx.activity.result.ActivityResultLauncher D;
    private androidx.activity.result.ActivityResultLauncher E;
    private androidx.activity.result.ActivityResultLauncher F;
    private boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private ArrayList M;
    private ArrayList N;
    private ArrayList O;
    private t P;
    private x4.c.C0393c Q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4503b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList f4505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList f4506e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private k0 f4508g;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ArrayList f4514m;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private androidx.fragment.app.n f4523v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private w4.k f4524w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private androidx.fragment.app.i f4525x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    androidx.fragment.app.i f4526y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f4502a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w f4504c = new w();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final o f4507f = new o(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final i0 f4509h = new b(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicInteger f4510i = new AtomicInteger();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map f4511j = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Map<String, Bundle> f4512k = Collections.synchronizedMap(new HashMap<>());

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map f4513l = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final androidx.fragment.app.p f4515n = new androidx.fragment.app.p(this);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final CopyOnWriteArrayList f4516o = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final e4.a f4517p = new e4.a() { // from class: w4.l
        @Override // e4.a
        public final void accept(Object obj) {
            androidx.fragment.app.q.e(q.this, (Configuration) obj);
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final e4.a f4518q = new e4.a() { // from class: w4.m
        @Override // e4.a
        public final void accept(Object obj) {
            androidx.fragment.app.q.a(q.this, (Integer) obj);
        }
    };

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final e4.a f4519r = new e4.a() { // from class: w4.n
        @Override // e4.a
        public final void accept(Object obj) {
            androidx.fragment.app.q.d(q.this, (q3.h) obj);
        }
    };

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final e4.a f4520s = new e4.a() { // from class: w4.o
        @Override // e4.a
        public final void accept(Object obj) {
            androidx.fragment.app.q.c(q.this, (q3.n) obj);
        }
    };

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final f4.z f4521t = new c();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f4522u = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private androidx.fragment.app.m f4527z = null;
    private androidx.fragment.app.m A = new d();
    private g0 B = null;
    private g0 C = new e();
    ArrayDeque G = new ArrayDeque();
    private Runnable R = new f();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements androidx.activity.result.ActivityResultCallback<Map<String, Boolean>> {
        a() {
        }

        @Override // f.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onActivityResult(Map<String, Boolean> map) {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                iArr[i10] = ((Boolean) arrayList.get(i10)).booleanValue() ? 0 : -1;
            }
            k kVar = (k) q.this.G.pollFirst();
            if (kVar == null) {
                Log.w("FragmentManager", "No permissions were requested for " + this);
                return;
            }
            String str = kVar.f4538p;
            int i11 = kVar.f4539q;
            androidx.fragment.app.i iVarI = q.this.f4504c.i(str);
            if (iVarI != null) {
                iVarI.G0(i11, strArr, iArr);
                return;
            }
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b extends i0 {
        b(boolean z10) {
            super(z10);
        }

        @Override // c.i0
        public void d() {
            q.this.B0();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c implements f4.z {
        c() {
        }

        @Override // f4.z
        public boolean a(MenuItem menuItem) {
            return q.this.H(menuItem);
        }

        @Override // f4.z
        public void b(Menu menu) {
            q.this.I(menu);
        }

        @Override // f4.z
        public void c(Menu menu, MenuInflater menuInflater) {
            q.this.A(menu, menuInflater);
        }

        @Override // f4.z
        public void d(Menu menu) {
            q.this.M(menu);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class d extends androidx.fragment.app.m {
        d() {
        }

        @Override // androidx.fragment.app.m
        public androidx.fragment.app.i a(ClassLoader classLoader, String str) {
            return q.this.s0().d(q.this.s0().j(), str, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class e implements g0 {
        e() {
        }

        @Override // androidx.fragment.app.g0
        public f0 a(ViewGroup viewGroup) {
            return new androidx.fragment.app.f(viewGroup);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            q.this.Y(true);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class g implements w4.q {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.i f4534p;

        g(androidx.fragment.app.i iVar) {
            this.f4534p = iVar;
        }

        @Override // w4.q
        public void a(q qVar, androidx.fragment.app.i iVar) {
            this.f4534p.k0(iVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class h implements androidx.activity.result.ActivityResultCallback<androidx.activity.result.ActivityResult> {
        h() {
        }

        @Override // f.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onActivityResult(androidx.activity.result.ActivityResult aVar) {
            k kVar = (k) q.this.G.pollLast();
            if (kVar == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = kVar.f4538p;
            int i10 = kVar.f4539q;
            androidx.fragment.app.i iVarI = q.this.f4504c.i(str);
            if (iVarI != null) {
                iVarI.h0(i10, aVar.getResultCode(), aVar.getData());
                return;
            }
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class i implements androidx.activity.result.ActivityResultCallback<androidx.activity.result.ActivityResult> {
        i() {
        }

        @Override // f.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onActivityResult(androidx.activity.result.ActivityResult aVar) {
            k kVar = (k) q.this.G.pollFirst();
            if (kVar == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = kVar.f4538p;
            int i10 = kVar.f4539q;
            androidx.fragment.app.i iVarI = q.this.f4504c.i(str);
            if (iVarI != null) {
                iVarI.h0(i10, aVar.getResultCode(), aVar.getData());
                return;
            }
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class j extends androidx.activity.result.contract.ActivityResultContract<androidx.activity.result.IntentSenderRequest, androidx.activity.result.ActivityResult> {
        j() {
        }

        @Override // g.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent createIntent(Context context, androidx.activity.result.IntentSenderRequest gVar) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent intentA = gVar.getFillInIntent();
            if (intentA != null && (bundleExtra = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (intentA.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    gVar = new androidx.activity.result.IntentSenderRequest.Builder(gVar.getIntentSender()).setFillInIntent(null).setFlags(gVar.getFlagsValues(), gVar.getFlagsMask()).build();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", gVar);
            if (q.F0(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // g.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public androidx.activity.result.ActivityResult parseResult(int i10, Intent intent) {
            return new androidx.activity.result.ActivityResult(i10, intent);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class k implements Parcelable {
        public static final Parcelable.Creator<k> CREATOR = new a();

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        String f4538p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f4539q;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public k createFromParcel(Parcel parcel) {
                return new k(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public k[] newArray(int i10) {
                return new k[i10];
            }
        }

        k(Parcel parcel) {
            this.f4538p = parcel.readString();
            this.f4539q = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f4538p);
            parcel.writeInt(this.f4539q);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    interface l {
        boolean a(ArrayList arrayList, ArrayList arrayList2);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class m implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f4540a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f4541b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f4542c;

        m(String str, int i10, int i11) {
            this.f4540a = str;
            this.f4541b = i10;
            this.f4542c = i11;
        }

        @Override // androidx.fragment.app.q.l
        public boolean a(ArrayList arrayList, ArrayList arrayList2) {
            androidx.fragment.app.i iVar = q.this.f4526y;
            if (iVar == null || this.f4541b >= 0 || this.f4540a != null || !iVar.r().S0()) {
                return q.this.V0(arrayList, arrayList2, this.f4540a, this.f4541b, this.f4542c);
            }
            return false;
        }
    }

    public static boolean F0(int i10) {
        return S || Log.isLoggable("FragmentManager", i10);
    }

    private boolean G0(androidx.fragment.app.i iVar) {
        return (iVar.T && iVar.U) || iVar.K.n();
    }

    private boolean H0() {
        androidx.fragment.app.i iVar = this.f4525x;
        if (iVar == null) {
            return true;
        }
        return iVar.Z() && this.f4525x.G().H0();
    }

    private void J(androidx.fragment.app.i iVar) {
        if (iVar == null || !iVar.equals(c0(iVar.f4440u))) {
            return;
        }
        iVar.f1();
    }

    private void Q(int i10) {
        try {
            this.f4503b = true;
            this.f4504c.d(i10);
            N0(i10, false);
            Iterator it = r().iterator();
            while (it.hasNext()) {
                ((f0) it.next()).n();
            }
            this.f4503b = false;
            Y(true);
        } catch (Throwable th) {
            this.f4503b = false;
            throw th;
        }
    }

    private void T() {
        if (this.L) {
            this.L = false;
            i1();
        }
    }

    private boolean U0(String str, int i10, int i11) {
        Y(false);
        X(true);
        androidx.fragment.app.i iVar = this.f4526y;
        if (iVar != null && i10 < 0 && str == null && iVar.r().S0()) {
            return true;
        }
        boolean zV0 = V0(this.M, this.N, str, i10, i11);
        if (zV0) {
            this.f4503b = true;
            try {
                X0(this.M, this.N);
                p();
            } catch (Throwable th) {
                p();
                throw th;
            }
        }
        k1();
        T();
        this.f4504c.b();
        return zV0;
    }

    private void V() {
        Iterator it = r().iterator();
        while (it.hasNext()) {
            ((f0) it.next()).n();
        }
    }

    private void X(boolean z10) {
        if (this.f4503b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f4523v == null) {
            if (!this.K) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f4523v.m().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z10) {
            o();
        }
        if (this.M == null) {
            this.M = new ArrayList();
            this.N = new ArrayList();
        }
    }

    private void X0(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            if (!((androidx.fragment.app.a) arrayList.get(i10)).f4600r) {
                if (i11 != i10) {
                    b0(arrayList, arrayList2, i11, i10);
                }
                i11 = i10 + 1;
                if (((Boolean) arrayList2.get(i10)).booleanValue()) {
                    while (i11 < size && ((Boolean) arrayList2.get(i11)).booleanValue() && !((androidx.fragment.app.a) arrayList.get(i11)).f4600r) {
                        i11++;
                    }
                }
                b0(arrayList, arrayList2, i10, i11);
                i10 = i11 - 1;
            }
            i10++;
        }
        if (i11 != size) {
            b0(arrayList, arrayList2, i11, size);
        }
    }

    private void Y0() {
        ArrayList arrayList = this.f4514m;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        androidx.appcompat.app.g0.a(this.f4514m.get(0));
        throw null;
    }

    public static /* synthetic */ void a(q qVar, Integer num) {
        if (qVar.H0() && num.intValue() == 80) {
            qVar.D(false);
        }
    }

    private static void a0(ArrayList arrayList, ArrayList arrayList2, int i10, int i11) {
        while (i10 < i11) {
            androidx.fragment.app.a aVar = (androidx.fragment.app.a) arrayList.get(i10);
            if (((Boolean) arrayList2.get(i10)).booleanValue()) {
                aVar.o(-1);
                aVar.t();
            } else {
                aVar.o(1);
                aVar.s();
            }
            i10++;
        }
    }

    static int a1(int i10) {
        if (i10 == 4097) {
            return 8194;
        }
        if (i10 == 8194) {
            return 4097;
        }
        if (i10 == 8197) {
            return 4100;
        }
        if (i10 != 4099) {
            return i10 != 4100 ? 0 : 8197;
        }
        return 4099;
    }

    private void b0(ArrayList arrayList, ArrayList arrayList2, int i10, int i11) {
        ArrayList arrayList3;
        boolean z10 = ((androidx.fragment.app.a) arrayList.get(i10)).f4600r;
        ArrayList arrayList4 = this.O;
        if (arrayList4 == null) {
            this.O = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.O.addAll(this.f4504c.o());
        androidx.fragment.app.i iVarW0 = w0();
        boolean z11 = false;
        for (int i12 = i10; i12 < i11; i12++) {
            androidx.fragment.app.a aVar = (androidx.fragment.app.a) arrayList.get(i12);
            iVarW0 = !((Boolean) arrayList2.get(i12)).booleanValue() ? aVar.u(this.O, iVarW0) : aVar.x(this.O, iVarW0);
            z11 = z11 || aVar.f4591i;
        }
        this.O.clear();
        if (!z10 && this.f4522u >= 1) {
            for (int i13 = i10; i13 < i11; i13++) {
                Iterator it = ((androidx.fragment.app.a) arrayList.get(i13)).f4585c.iterator();
                while (it.hasNext()) {
                    androidx.fragment.app.i iVar = ((x.a) it.next()).f4603b;
                    if (iVar != null && iVar.I != null) {
                        this.f4504c.r(t(iVar));
                    }
                }
            }
        }
        a0(arrayList, arrayList2, i10, i11);
        boolean zBooleanValue = ((Boolean) arrayList2.get(i11 - 1)).booleanValue();
        if (z11 && (arrayList3 = this.f4514m) != null && !arrayList3.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(k0((androidx.fragment.app.a) it2.next()));
            }
            Iterator it3 = this.f4514m.iterator();
            while (it3.hasNext()) {
                androidx.appcompat.app.g0.a(it3.next());
                Iterator it4 = linkedHashSet.iterator();
                if (it4.hasNext()) {
                    throw null;
                }
            }
            Iterator it5 = this.f4514m.iterator();
            while (it5.hasNext()) {
                androidx.appcompat.app.g0.a(it5.next());
                Iterator it6 = linkedHashSet.iterator();
                if (it6.hasNext()) {
                    throw null;
                }
            }
        }
        for (int i14 = i10; i14 < i11; i14++) {
            androidx.fragment.app.a aVar2 = (androidx.fragment.app.a) arrayList.get(i14);
            if (zBooleanValue) {
                for (int size = aVar2.f4585c.size() - 1; size >= 0; size--) {
                    androidx.fragment.app.i iVar2 = ((x.a) aVar2.f4585c.get(size)).f4603b;
                    if (iVar2 != null) {
                        t(iVar2).m();
                    }
                }
            } else {
                Iterator it7 = aVar2.f4585c.iterator();
                while (it7.hasNext()) {
                    androidx.fragment.app.i iVar3 = ((x.a) it7.next()).f4603b;
                    if (iVar3 != null) {
                        t(iVar3).m();
                    }
                }
            }
        }
        N0(this.f4522u, true);
        for (f0 f0Var : s(arrayList, i10, i11)) {
            f0Var.v(zBooleanValue);
            f0Var.t();
            f0Var.k();
        }
        while (i10 < i11) {
            androidx.fragment.app.a aVar3 = (androidx.fragment.app.a) arrayList.get(i10);
            if (((Boolean) arrayList2.get(i10)).booleanValue() && aVar3.f4316v >= 0) {
                aVar3.f4316v = -1;
            }
            aVar3.w();
            i10++;
        }
        if (z11) {
            Y0();
        }
    }

    public static /* synthetic */ void c(q qVar, q3.n nVar) {
        if (qVar.H0()) {
            qVar.L(nVar.a(), false);
        }
    }

    public static /* synthetic */ void d(q qVar, q3.h hVar) {
        if (qVar.H0()) {
            qVar.E(hVar.a(), false);
        }
    }

    private int d0(String str, int i10, boolean z10) {
        ArrayList arrayList = this.f4505d;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        if (str == null && i10 < 0) {
            if (z10) {
                return 0;
            }
            return this.f4505d.size() - 1;
        }
        int size = this.f4505d.size() - 1;
        while (size >= 0) {
            androidx.fragment.app.a aVar = (androidx.fragment.app.a) this.f4505d.get(size);
            if ((str != null && str.equals(aVar.v())) || (i10 >= 0 && i10 == aVar.f4316v)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z10) {
            if (size == this.f4505d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            androidx.fragment.app.a aVar2 = (androidx.fragment.app.a) this.f4505d.get(size - 1);
            if ((str == null || !str.equals(aVar2.v())) && (i10 < 0 || i10 != aVar2.f4316v)) {
                break;
            }
            size--;
        }
        return size;
    }

    public static /* synthetic */ void e(q qVar, Configuration configuration) {
        if (qVar.H0()) {
            qVar.x(configuration, false);
        }
    }

    private void g1(androidx.fragment.app.i iVar) {
        ViewGroup viewGroupP0 = p0(iVar);
        if (viewGroupP0 == null || iVar.t() + iVar.x() + iVar.I() + iVar.J() <= 0) {
            return;
        }
        if (viewGroupP0.getTag(v4.b.f20828c) == null) {
            viewGroupP0.setTag(v4.b.f20828c, iVar);
        }
        ((androidx.fragment.app.i) viewGroupP0.getTag(v4.b.f20828c)).y1(iVar.H());
    }

    static q h0(View view) {
        androidx.fragment.app.j jVar;
        androidx.fragment.app.i iVarI0 = i0(view);
        if (iVarI0 != null) {
            if (iVarI0.Z()) {
                return iVarI0.r();
            }
            throw new IllegalStateException("The Fragment " + iVarI0 + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                jVar = null;
                break;
            }
            if (context instanceof androidx.fragment.app.j) {
                jVar = (androidx.fragment.app.j) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (jVar != null) {
            return jVar.g0();
        }
        throw new IllegalStateException("View " + view + " is not within a subclass of FragmentActivity.");
    }

    static androidx.fragment.app.i i0(View view) {
        while (view != null) {
            androidx.fragment.app.i iVarZ0 = z0(view);
            if (iVarZ0 != null) {
                return iVarZ0;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    private void i1() {
        Iterator it = this.f4504c.k().iterator();
        while (it.hasNext()) {
            Q0((v) it.next());
        }
    }

    private void j0() {
        Iterator it = r().iterator();
        while (it.hasNext()) {
            ((f0) it.next()).o();
        }
    }

    private void j1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new c0("FragmentManager"));
        androidx.fragment.app.n nVar = this.f4523v;
        if (nVar != null) {
            try {
                nVar.p("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e10) {
                Log.e("FragmentManager", "Failed dumping state", e10);
                throw runtimeException;
            }
        }
        try {
            U("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e11) {
            Log.e("FragmentManager", "Failed dumping state", e11);
            throw runtimeException;
        }
    }

    private Set k0(androidx.fragment.app.a aVar) {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < aVar.f4585c.size(); i10++) {
            androidx.fragment.app.i iVar = ((x.a) aVar.f4585c.get(i10)).f4603b;
            if (iVar != null && aVar.f4591i) {
                hashSet.add(iVar);
            }
        }
        return hashSet;
    }

    private void k1() {
        synchronized (this.f4502a) {
            try {
                if (this.f4502a.isEmpty()) {
                    this.f4509h.j(m0() > 0 && K0(this.f4525x));
                } else {
                    this.f4509h.j(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean l0(ArrayList arrayList, ArrayList arrayList2) {
        synchronized (this.f4502a) {
            if (this.f4502a.isEmpty()) {
                return false;
            }
            try {
                int size = this.f4502a.size();
                boolean zA = false;
                for (int i10 = 0; i10 < size; i10++) {
                    zA |= ((l) this.f4502a.get(i10)).a(arrayList, arrayList2);
                }
                this.f4502a.clear();
                this.f4523v.m().removeCallbacks(this.R);
                return zA;
            } catch (Throwable th) {
                this.f4502a.clear();
                this.f4523v.m().removeCallbacks(this.R);
                throw th;
            }
        }
    }

    private t n0(androidx.fragment.app.i iVar) {
        return this.P.k(iVar);
    }

    private void o() {
        if (M0()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    private void p() {
        this.f4503b = false;
        this.N.clear();
        this.M.clear();
    }

    private ViewGroup p0(androidx.fragment.app.i iVar) {
        ViewGroup viewGroup = iVar.W;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (iVar.N > 0 && this.f4524w.g()) {
            View viewF = this.f4524w.f(iVar.N);
            if (viewF instanceof ViewGroup) {
                return (ViewGroup) viewF;
            }
        }
        return null;
    }

    private void q() {
        boolean zO;
        androidx.fragment.app.n nVar = this.f4523v;
        if (nVar instanceof w0) {
            zO = this.f4504c.p().o();
        } else {
            zO = nVar.j() instanceof Activity ? !((Activity) this.f4523v.j()).isChangingConfigurations() : true;
        }
        if (zO) {
            Iterator it = this.f4511j.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((androidx.fragment.app.c) it.next()).f4341p.iterator();
                while (it2.hasNext()) {
                    this.f4504c.p().h((String) it2.next());
                }
            }
        }
    }

    private Set r() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f4504c.k().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((v) it.next()).k().W;
            if (viewGroup != null) {
                hashSet.add(f0.s(viewGroup, x0()));
            }
        }
        return hashSet;
    }

    private Set<f0> s(ArrayList arrayList, int i10, int i11) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i10 < i11) {
            Iterator it = ((androidx.fragment.app.a) arrayList.get(i10)).f4585c.iterator();
            while (it.hasNext()) {
                androidx.fragment.app.i iVar = ((x.a) it.next()).f4603b;
                if (iVar != null && (viewGroup = iVar.W) != null) {
                    hashSet.add(f0.r(viewGroup, this));
                }
            }
            i10++;
        }
        return hashSet;
    }

    static androidx.fragment.app.i z0(View view) {
        Object tag = view.getTag(v4.b.f20826a);
        if (tag instanceof androidx.fragment.app.i) {
            return (androidx.fragment.app.i) tag;
        }
        return null;
    }

    boolean A(Menu menu, MenuInflater menuInflater) {
        if (this.f4522u < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z10 = false;
        for (androidx.fragment.app.i iVar : this.f4504c.o()) {
            if (iVar != null && J0(iVar) && iVar.S0(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(iVar);
                z10 = true;
            }
        }
        if (this.f4506e != null) {
            for (int i10 = 0; i10 < this.f4506e.size(); i10++) {
                androidx.fragment.app.i iVar2 = (androidx.fragment.app.i) this.f4506e.get(i10);
                if (arrayList == null || !arrayList.contains(iVar2)) {
                    iVar2.s0();
                }
            }
        }
        this.f4506e = arrayList;
        return z10;
    }

    v0 A0(androidx.fragment.app.i iVar) {
        return this.P.n(iVar);
    }

    void B() {
        this.K = true;
        Y(true);
        V();
        q();
        Q(-1);
        Object obj = this.f4523v;
        if (obj instanceof r3.d) {
            ((r3.d) obj).x(this.f4518q);
        }
        Object obj2 = this.f4523v;
        if (obj2 instanceof r3.c) {
            ((r3.c) obj2).k(this.f4517p);
        }
        Object obj3 = this.f4523v;
        if (obj3 instanceof q3.k) {
            ((q3.k) obj3).h(this.f4519r);
        }
        Object obj4 = this.f4523v;
        if (obj4 instanceof q3.l) {
            ((q3.l) obj4).o(this.f4520s);
        }
        Object obj5 = this.f4523v;
        if ((obj5 instanceof f4.w) && this.f4525x == null) {
            ((f4.w) obj5).c(this.f4521t);
        }
        this.f4523v = null;
        this.f4524w = null;
        this.f4525x = null;
        if (this.f4508g != null) {
            this.f4509h.h();
            this.f4508g = null;
        }
        androidx.activity.result.ActivityResultLauncher cVar = this.D;
        if (cVar != null) {
            cVar.unregister();
            this.E.unregister();
            this.F.unregister();
        }
    }

    void B0() {
        Y(true);
        if (this.f4509h.g()) {
            S0();
        } else {
            this.f4508g.k();
        }
    }

    void C() {
        Q(1);
    }

    void C0(androidx.fragment.app.i iVar) {
        if (F0(2)) {
            Log.v("FragmentManager", "hide: " + iVar);
        }
        if (iVar.P) {
            return;
        }
        iVar.P = true;
        iVar.f4421d0 = true ^ iVar.f4421d0;
        g1(iVar);
    }

    void D(boolean z10) {
        if (z10 && (this.f4523v instanceof r3.d)) {
            j1(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (androidx.fragment.app.i iVar : this.f4504c.o()) {
            if (iVar != null) {
                iVar.Y0();
                if (z10) {
                    iVar.K.D(true);
                }
            }
        }
    }

    void D0(androidx.fragment.app.i iVar) {
        if (iVar.A && G0(iVar)) {
            this.H = true;
        }
    }

    void E(boolean z10, boolean z11) {
        if (z11 && (this.f4523v instanceof q3.k)) {
            j1(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (androidx.fragment.app.i iVar : this.f4504c.o()) {
            if (iVar != null) {
                iVar.Z0(z10);
                if (z11) {
                    iVar.K.E(z10, true);
                }
            }
        }
    }

    public boolean E0() {
        return this.K;
    }

    void F(androidx.fragment.app.i iVar) {
        Iterator it = this.f4516o.iterator();
        while (it.hasNext()) {
            ((w4.q) it.next()).a(this, iVar);
        }
    }

    void G() {
        for (androidx.fragment.app.i iVar : this.f4504c.l()) {
            if (iVar != null) {
                iVar.w0(iVar.a0());
                iVar.K.G();
            }
        }
    }

    boolean H(MenuItem menuItem) {
        if (this.f4522u < 1) {
            return false;
        }
        for (androidx.fragment.app.i iVar : this.f4504c.o()) {
            if (iVar != null && iVar.a1(menuItem)) {
                return true;
            }
        }
        return false;
    }

    void I(Menu menu) {
        if (this.f4522u < 1) {
            return;
        }
        for (androidx.fragment.app.i iVar : this.f4504c.o()) {
            if (iVar != null) {
                iVar.b1(menu);
            }
        }
    }

    boolean I0(androidx.fragment.app.i iVar) {
        if (iVar == null) {
            return false;
        }
        return iVar.a0();
    }

    boolean J0(androidx.fragment.app.i iVar) {
        if (iVar == null) {
            return true;
        }
        return iVar.c0();
    }

    void K() {
        Q(5);
    }

    boolean K0(androidx.fragment.app.i iVar) {
        if (iVar == null) {
            return true;
        }
        q qVar = iVar.I;
        return iVar.equals(qVar.w0()) && K0(qVar.f4525x);
    }

    void L(boolean z10, boolean z11) {
        if (z11 && (this.f4523v instanceof q3.l)) {
            j1(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (androidx.fragment.app.i iVar : this.f4504c.o()) {
            if (iVar != null) {
                iVar.d1(z10);
                if (z11) {
                    iVar.K.L(z10, true);
                }
            }
        }
    }

    boolean L0(int i10) {
        return this.f4522u >= i10;
    }

    boolean M(Menu menu) {
        boolean z10 = false;
        if (this.f4522u < 1) {
            return false;
        }
        for (androidx.fragment.app.i iVar : this.f4504c.o()) {
            if (iVar != null && J0(iVar) && iVar.e1(menu)) {
                z10 = true;
            }
        }
        return z10;
    }

    public boolean M0() {
        return this.I || this.J;
    }

    void N() {
        k1();
        J(this.f4526y);
    }

    void N0(int i10, boolean z10) {
        androidx.fragment.app.n nVar;
        if (this.f4523v == null && i10 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z10 || i10 != this.f4522u) {
            this.f4522u = i10;
            this.f4504c.t();
            i1();
            if (this.H && (nVar = this.f4523v) != null && this.f4522u == 7) {
                nVar.z();
                this.H = false;
            }
        }
    }

    void O() {
        this.I = false;
        this.J = false;
        this.P.q(false);
        Q(7);
    }

    void O0() {
        if (this.f4523v == null) {
            return;
        }
        this.I = false;
        this.J = false;
        this.P.q(false);
        for (androidx.fragment.app.i iVar : this.f4504c.o()) {
            if (iVar != null) {
                iVar.f0();
            }
        }
    }

    void P() {
        this.I = false;
        this.J = false;
        this.P.q(false);
        Q(5);
    }

    void P0(FragmentContainerView fragmentContainerView) {
        View view;
        for (v vVar : this.f4504c.k()) {
            androidx.fragment.app.i iVarK = vVar.k();
            if (iVarK.N == fragmentContainerView.getId() && (view = iVarK.X) != null && view.getParent() == null) {
                iVarK.W = fragmentContainerView;
                vVar.b();
            }
        }
    }

    void Q0(v vVar) {
        androidx.fragment.app.i iVarK = vVar.k();
        if (iVarK.Y) {
            if (this.f4503b) {
                this.L = true;
            } else {
                iVarK.Y = false;
                vVar.m();
            }
        }
    }

    void R() {
        this.J = true;
        this.P.q(true);
        Q(4);
    }

    void R0(int i10, int i11, boolean z10) {
        if (i10 >= 0) {
            W(new m(null, i10, i11), z10);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i10);
    }

    void S() {
        Q(2);
    }

    public boolean S0() {
        return U0(null, -1, 0);
    }

    public boolean T0(int i10, int i11) {
        if (i10 >= 0) {
            return U0(null, i10, i11);
        }
        throw new IllegalArgumentException("Bad id: " + i10);
    }

    public void U(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.f4504c.e(str, fileDescriptor, printWriter, strArr);
        ArrayList arrayList = this.f4506e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i10 = 0; i10 < size2; i10++) {
                androidx.fragment.app.i iVar = (androidx.fragment.app.i) this.f4506e.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(iVar.toString());
            }
        }
        ArrayList arrayList2 = this.f4505d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i11 = 0; i11 < size; i11++) {
                androidx.fragment.app.a aVar = (androidx.fragment.app.a) this.f4505d.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.q(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f4510i.get());
        synchronized (this.f4502a) {
            try {
                int size3 = this.f4502a.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i12 = 0; i12 < size3; i12++) {
                        l lVar = (l) this.f4502a.get(i12);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i12);
                        printWriter.print(": ");
                        printWriter.println(lVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f4523v);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f4524w);
        if (this.f4525x != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f4525x);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f4522u);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.I);
        printWriter.print(" mStopped=");
        printWriter.print(this.J);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.K);
        if (this.H) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.H);
        }
    }

    boolean V0(ArrayList arrayList, ArrayList arrayList2, String str, int i10, int i11) {
        int iD0 = d0(str, i10, (i11 & 1) != 0);
        if (iD0 < 0) {
            return false;
        }
        for (int size = this.f4505d.size() - 1; size >= iD0; size--) {
            arrayList.add((androidx.fragment.app.a) this.f4505d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    void W(l lVar, boolean z10) {
        if (!z10) {
            if (this.f4523v == null) {
                if (!this.K) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            o();
        }
        synchronized (this.f4502a) {
            try {
                if (this.f4523v == null) {
                    if (!z10) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f4502a.add(lVar);
                    c1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void W0(androidx.fragment.app.i iVar) {
        if (F0(2)) {
            Log.v("FragmentManager", "remove: " + iVar + " nesting=" + iVar.H);
        }
        boolean zB0 = iVar.b0();
        if (iVar.Q && zB0) {
            return;
        }
        this.f4504c.u(iVar);
        if (G0(iVar)) {
            this.H = true;
        }
        iVar.B = true;
        g1(iVar);
    }

    boolean Y(boolean z10) {
        X(z10);
        boolean z11 = false;
        while (l0(this.M, this.N)) {
            z11 = true;
            this.f4503b = true;
            try {
                X0(this.M, this.N);
                p();
            } catch (Throwable th) {
                p();
                throw th;
            }
        }
        k1();
        T();
        this.f4504c.b();
        return z11;
    }

    void Z(l lVar, boolean z10) {
        if (z10 && (this.f4523v == null || this.K)) {
            return;
        }
        X(z10);
        if (lVar.a(this.M, this.N)) {
            this.f4503b = true;
            try {
                X0(this.M, this.N);
                p();
            } catch (Throwable th) {
                p();
                throw th;
            }
        }
        k1();
        T();
        this.f4504c.b();
    }

    void Z0(Parcelable parcelable) {
        v vVar;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.f4523v.j().getClassLoader());
                this.f4512k.put(str.substring(7), bundle2);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.f4523v.j().getClassLoader());
                map.put(str2.substring(9), bundle);
            }
        }
        this.f4504c.x(map);
        s sVar = (s) bundle3.getParcelable("state");
        if (sVar == null) {
            return;
        }
        this.f4504c.v();
        Iterator it = sVar.f4544p.iterator();
        while (it.hasNext()) {
            Bundle bundleB = this.f4504c.B((String) it.next(), null);
            if (bundleB != null) {
                androidx.fragment.app.i iVarJ = this.P.j(((u) bundleB.getParcelable("state")).f4561q);
                if (iVarJ != null) {
                    if (F0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + iVarJ);
                    }
                    vVar = new v(this.f4515n, this.f4504c, iVarJ, bundleB);
                } else {
                    vVar = new v(this.f4515n, this.f4504c, this.f4523v.j().getClassLoader(), q0(), bundleB);
                }
                androidx.fragment.app.i iVarK = vVar.k();
                iVarK.f4435q = bundleB;
                iVarK.I = this;
                if (F0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + iVarK.f4440u + "): " + iVarK);
                }
                vVar.o(this.f4523v.j().getClassLoader());
                this.f4504c.r(vVar);
                vVar.s(this.f4522u);
            }
        }
        for (androidx.fragment.app.i iVar : this.P.m()) {
            if (!this.f4504c.c(iVar.f4440u)) {
                if (F0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + iVar + " that was not found in the set of active Fragments " + sVar.f4544p);
                }
                this.P.p(iVar);
                iVar.I = this;
                v vVar2 = new v(this.f4515n, this.f4504c, iVar);
                vVar2.s(1);
                vVar2.m();
                iVar.B = true;
                vVar2.m();
            }
        }
        this.f4504c.w(sVar.f4545q);
        if (sVar.f4546r != null) {
            this.f4505d = new ArrayList(sVar.f4546r.length);
            int i10 = 0;
            while (true) {
                androidx.fragment.app.b[] bVarArr = sVar.f4546r;
                if (i10 >= bVarArr.length) {
                    break;
                }
                androidx.fragment.app.a aVarB = bVarArr[i10].b(this);
                if (F0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i10 + " (index " + aVarB.f4316v + "): " + aVarB);
                    PrintWriter printWriter = new PrintWriter(new c0("FragmentManager"));
                    aVarB.r("  ", printWriter, false);
                    printWriter.close();
                }
                this.f4505d.add(aVarB);
                i10++;
            }
        } else {
            this.f4505d = null;
        }
        this.f4510i.set(sVar.f4547s);
        String str3 = sVar.f4548t;
        if (str3 != null) {
            androidx.fragment.app.i iVarC0 = c0(str3);
            this.f4526y = iVarC0;
            J(iVarC0);
        }
        ArrayList arrayList = sVar.f4549u;
        if (arrayList != null) {
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                this.f4511j.put((String) arrayList.get(i11), (androidx.fragment.app.c) sVar.f4550v.get(i11));
            }
        }
        this.G = new ArrayDeque(sVar.f4551w);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bundle b1() {
        androidx.fragment.app.b[] bVarArr;
        int size;
        Bundle bundle = new Bundle();
        j0();
        V();
        Y(true);
        this.I = true;
        this.P.q(true);
        ArrayList arrayListY = this.f4504c.y();
        HashMap<String, Bundle> mapM = this.f4504c.m();
        if (!mapM.isEmpty()) {
            ArrayList arrayListZ = this.f4504c.z();
            ArrayList arrayList = this.f4505d;
            if (arrayList == null || (size = arrayList.size()) <= 0) {
                bVarArr = null;
            } else {
                bVarArr = new androidx.fragment.app.b[size];
                for (int i10 = 0; i10 < size; i10++) {
                    bVarArr[i10] = new androidx.fragment.app.b((androidx.fragment.app.a) this.f4505d.get(i10));
                    if (F0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i10 + ": " + this.f4505d.get(i10));
                    }
                }
            }
            s sVar = new s();
            sVar.f4544p = arrayListY;
            sVar.f4545q = arrayListZ;
            sVar.f4546r = bVarArr;
            sVar.f4547s = this.f4510i.get();
            androidx.fragment.app.i iVar = this.f4526y;
            if (iVar != null) {
                sVar.f4548t = iVar.f4440u;
            }
            sVar.f4549u.addAll(this.f4511j.keySet());
            sVar.f4550v.addAll(this.f4511j.values());
            sVar.f4551w = new ArrayList(this.G);
            bundle.putParcelable("state", sVar);
            for (String str : this.f4512k.keySet()) {
                bundle.putBundle("result_" + str, (Bundle) this.f4512k.get(str));
            }
            for (String str2 : mapM.keySet()) {
                bundle.putBundle("fragment_" + str2, (Bundle) mapM.get(str2));
            }
        } else if (F0(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    androidx.fragment.app.i c0(String str) {
        return this.f4504c.f(str);
    }

    void c1() {
        synchronized (this.f4502a) {
            try {
                if (this.f4502a.size() == 1) {
                    this.f4523v.m().removeCallbacks(this.R);
                    this.f4523v.m().post(this.R);
                    k1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void d1(androidx.fragment.app.i iVar, boolean z10) {
        ViewGroup viewGroupP0 = p0(iVar);
        if (viewGroupP0 == null || !(viewGroupP0 instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupP0).setDrawDisappearingViewsLast(!z10);
    }

    public androidx.fragment.app.i e0(int i10) {
        return this.f4504c.g(i10);
    }

    void e1(androidx.fragment.app.i iVar, androidx.lifecycle.l.b bVar) {
        if (iVar.equals(c0(iVar.f4440u)) && (iVar.J == null || iVar.I == this)) {
            iVar.f4425h0 = bVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + iVar + " is not an active fragment of FragmentManager " + this);
    }

    public androidx.fragment.app.i f0(String str) {
        return this.f4504c.h(str);
    }

    void f1(androidx.fragment.app.i iVar) {
        if (iVar == null || (iVar.equals(c0(iVar.f4440u)) && (iVar.J == null || iVar.I == this))) {
            androidx.fragment.app.i iVar2 = this.f4526y;
            this.f4526y = iVar;
            J(iVar2);
            J(this.f4526y);
            return;
        }
        throw new IllegalArgumentException("Fragment " + iVar + " is not an active fragment of FragmentManager " + this);
    }

    void g(androidx.fragment.app.a aVar) {
        if (this.f4505d == null) {
            this.f4505d = new ArrayList();
        }
        this.f4505d.add(aVar);
    }

    androidx.fragment.app.i g0(String str) {
        return this.f4504c.i(str);
    }

    v h(androidx.fragment.app.i iVar) {
        String str = iVar.f4424g0;
        if (str != null) {
            x4.c.f(iVar, str);
        }
        if (F0(2)) {
            Log.v("FragmentManager", "add: " + iVar);
        }
        v vVarT = t(iVar);
        iVar.I = this;
        this.f4504c.r(vVarT);
        if (!iVar.Q) {
            this.f4504c.a(iVar);
            iVar.B = false;
            if (iVar.X == null) {
                iVar.f4421d0 = false;
            }
            if (G0(iVar)) {
                this.H = true;
            }
        }
        return vVarT;
    }

    void h1(androidx.fragment.app.i iVar) {
        if (F0(2)) {
            Log.v("FragmentManager", "show: " + iVar);
        }
        if (iVar.P) {
            iVar.P = false;
            iVar.f4421d0 = !iVar.f4421d0;
        }
    }

    public void i(w4.q qVar) {
        this.f4516o.add(qVar);
    }

    int j() {
        return this.f4510i.getAndIncrement();
    }

    /* JADX WARN: Multi-variable type inference failed */
    void k(androidx.fragment.app.n nVar, w4.k kVar, androidx.fragment.app.i iVar) {
        String str;
        androidx.lifecycle.p pVar;
        if (this.f4523v != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f4523v = nVar;
        this.f4524w = kVar;
        this.f4525x = iVar;
        if (iVar != null) {
            i(new g(iVar));
        } else if (nVar instanceof w4.q) {
            i((w4.q) nVar);
        }
        if (this.f4525x != null) {
            k1();
        }
        if (nVar instanceof m0) {
            m0 m0Var = (m0) nVar;
            k0 k0VarB = m0Var.b();
            this.f4508g = k0VarB;
            if (iVar != null) {
                pVar = m0Var;
                pVar = iVar;
            }
            pVar = m0Var;
            k0VarB.h(pVar, this.f4509h);
        }
        if (iVar != null) {
            this.P = iVar.I.n0(iVar);
        } else if (nVar instanceof w0) {
            this.P = t.l(((w0) nVar).n());
        } else {
            this.P = new t(false);
        }
        this.P.q(M0());
        this.f4504c.A(this.P);
        Object obj = this.f4523v;
        if ((obj instanceof z5.i) && iVar == null) {
            z5.f fVarQ = ((z5.i) obj).q();
            fVarQ.c("android:support:fragments", new z5.f.b() { // from class: w4.p
                @Override // z5.f.b
                public final Bundle a() {
                    return q.this.b1();
                }
            });
            Bundle bundleA = fVarQ.a("android:support:fragments");
            if (bundleA != null) {
                Z0(bundleA);
            }
        }
        Object obj2 = this.f4523v;
        if (obj2 instanceof androidx.activity.result.ActivityResultRegistryOwner) {
            androidx.activity.result.ActivityResultRegistry eVarL = ((androidx.activity.result.ActivityResultRegistryOwner) obj2).getActivityResultRegistry();
            if (iVar != null) {
                str = iVar.f4440u + ":";
            } else {
                str = "";
            }
            String str2 = "FragmentManager:" + str;
            this.D = eVarL.register(str2 + "StartActivityForResult", new androidx.activity.result.contract.ActivityResultContracts.StartActivityForResult(), new h());
            this.E = eVarL.register(str2 + "StartIntentSenderForResult", new j(), new i());
            this.F = eVarL.register(str2 + "RequestPermissions", new androidx.activity.result.contract.ActivityResultContracts.RequestMultiplePermissions(), new a());
        }
        Object obj3 = this.f4523v;
        if (obj3 instanceof r3.c) {
            ((r3.c) obj3).s(this.f4517p);
        }
        Object obj4 = this.f4523v;
        if (obj4 instanceof r3.d) {
            ((r3.d) obj4).v(this.f4518q);
        }
        Object obj5 = this.f4523v;
        if (obj5 instanceof q3.k) {
            ((q3.k) obj5).e(this.f4519r);
        }
        Object obj6 = this.f4523v;
        if (obj6 instanceof q3.l) {
            ((q3.l) obj6).u(this.f4520s);
        }
        Object obj7 = this.f4523v;
        if ((obj7 instanceof f4.w) && iVar == null) {
            ((f4.w) obj7).t(this.f4521t);
        }
    }

    void l(androidx.fragment.app.i iVar) {
        if (F0(2)) {
            Log.v("FragmentManager", "attach: " + iVar);
        }
        if (iVar.Q) {
            iVar.Q = false;
            if (iVar.A) {
                return;
            }
            this.f4504c.a(iVar);
            if (F0(2)) {
                Log.v("FragmentManager", "add from attach: " + iVar);
            }
            if (G0(iVar)) {
                this.H = true;
            }
        }
    }

    public x m() {
        return new androidx.fragment.app.a(this);
    }

    public int m0() {
        ArrayList arrayList = this.f4505d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    boolean n() {
        boolean zG0 = false;
        for (androidx.fragment.app.i iVar : this.f4504c.l()) {
            if (iVar != null) {
                zG0 = G0(iVar);
            }
            if (zG0) {
                return true;
            }
        }
        return false;
    }

    w4.k o0() {
        return this.f4524w;
    }

    public androidx.fragment.app.m q0() {
        androidx.fragment.app.m mVar = this.f4527z;
        if (mVar != null) {
            return mVar;
        }
        androidx.fragment.app.i iVar = this.f4525x;
        return iVar != null ? iVar.I.q0() : this.A;
    }

    public List r0() {
        return this.f4504c.o();
    }

    public androidx.fragment.app.n s0() {
        return this.f4523v;
    }

    v t(androidx.fragment.app.i iVar) {
        v vVarN = this.f4504c.n(iVar.f4440u);
        if (vVarN != null) {
            return vVarN;
        }
        v vVar = new v(this.f4515n, this.f4504c, iVar);
        vVar.o(this.f4523v.j().getClassLoader());
        vVar.s(this.f4522u);
        return vVar;
    }

    LayoutInflater.Factory2 t0() {
        return this.f4507f;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(Uuid.SIZE_BITS);
        sb2.append("FragmentManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        androidx.fragment.app.i iVar = this.f4525x;
        if (iVar != null) {
            sb2.append(iVar.getClass().getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(this.f4525x)));
            sb2.append("}");
        } else {
            androidx.fragment.app.n nVar = this.f4523v;
            if (nVar != null) {
                sb2.append(nVar.getClass().getSimpleName());
                sb2.append("{");
                sb2.append(Integer.toHexString(System.identityHashCode(this.f4523v)));
                sb2.append("}");
            } else {
                sb2.append("null");
            }
        }
        sb2.append("}}");
        return sb2.toString();
    }

    void u(androidx.fragment.app.i iVar) {
        if (F0(2)) {
            Log.v("FragmentManager", "detach: " + iVar);
        }
        if (iVar.Q) {
            return;
        }
        iVar.Q = true;
        if (iVar.A) {
            if (F0(2)) {
                Log.v("FragmentManager", "remove from detach: " + iVar);
            }
            this.f4504c.u(iVar);
            if (G0(iVar)) {
                this.H = true;
            }
            g1(iVar);
        }
    }

    androidx.fragment.app.p u0() {
        return this.f4515n;
    }

    void v() {
        this.I = false;
        this.J = false;
        this.P.q(false);
        Q(4);
    }

    androidx.fragment.app.i v0() {
        return this.f4525x;
    }

    void w() {
        this.I = false;
        this.J = false;
        this.P.q(false);
        Q(0);
    }

    public androidx.fragment.app.i w0() {
        return this.f4526y;
    }

    void x(Configuration configuration, boolean z10) {
        if (z10 && (this.f4523v instanceof r3.c)) {
            j1(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (androidx.fragment.app.i iVar : this.f4504c.o()) {
            if (iVar != null) {
                iVar.P0(configuration);
                if (z10) {
                    iVar.K.x(configuration, true);
                }
            }
        }
    }

    g0 x0() {
        g0 g0Var = this.B;
        if (g0Var != null) {
            return g0Var;
        }
        androidx.fragment.app.i iVar = this.f4525x;
        return iVar != null ? iVar.I.x0() : this.C;
    }

    boolean y(MenuItem menuItem) {
        if (this.f4522u < 1) {
            return false;
        }
        for (androidx.fragment.app.i iVar : this.f4504c.o()) {
            if (iVar != null && iVar.Q0(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public x4.c.C0393c y0() {
        return this.Q;
    }

    void z() {
        this.I = false;
        this.J = false;
        this.P.q(false);
        Q(1);
    }
}
