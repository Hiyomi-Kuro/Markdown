package l3;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.IntCompanionObject;
import m3.o;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f13655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f13656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f13657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f13658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f13659f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    i3.i f13662i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashSet f13654a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13660g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f13661h = IntCompanionObject.MIN_VALUE;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13663a;

        static {
            int[] iArr = new int[b.values().length];
            f13663a = iArr;
            try {
                iArr[b.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13663a[b.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13663a[b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13663a[b.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13663a[b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13663a[b.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13663a[b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13663a[b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13663a[b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum b {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public d(e eVar, b bVar) {
        this.f13657d = eVar;
        this.f13658e = bVar;
    }

    public boolean a(d dVar, int i10) {
        return b(dVar, i10, IntCompanionObject.MIN_VALUE, false);
    }

    public boolean b(d dVar, int i10, int i11, boolean z10) {
        if (dVar == null) {
            q();
            return true;
        }
        if (!z10 && !p(dVar)) {
            return false;
        }
        this.f13659f = dVar;
        if (dVar.f13654a == null) {
            dVar.f13654a = new HashSet();
        }
        HashSet hashSet = this.f13659f.f13654a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f13660g = i10;
        this.f13661h = i11;
        return true;
    }

    public void c(int i10, ArrayList arrayList, o oVar) {
        HashSet hashSet = this.f13654a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                m3.i.a(((d) it.next()).f13657d, i10, arrayList, oVar);
            }
        }
    }

    public HashSet d() {
        return this.f13654a;
    }

    public int e() {
        if (this.f13656c) {
            return this.f13655b;
        }
        return 0;
    }

    public int f() {
        d dVar;
        if (this.f13657d.V() == 8) {
            return 0;
        }
        return (this.f13661h == Integer.MIN_VALUE || (dVar = this.f13659f) == null || dVar.f13657d.V() != 8) ? this.f13660g : this.f13661h;
    }

    public final d g() {
        switch (a.f13663a[this.f13658e.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                return null;
            case 2:
                return this.f13657d.Q;
            case 3:
                return this.f13657d.O;
            case 4:
                return this.f13657d.R;
            case 5:
                return this.f13657d.P;
            default:
                throw new AssertionError(this.f13658e.name());
        }
    }

    public e h() {
        return this.f13657d;
    }

    public i3.i i() {
        return this.f13662i;
    }

    public d j() {
        return this.f13659f;
    }

    public b k() {
        return this.f13658e;
    }

    public boolean l() {
        HashSet hashSet = this.f13654a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((d) it.next()).g().o()) {
                return true;
            }
        }
        return false;
    }

    public boolean m() {
        HashSet hashSet = this.f13654a;
        return hashSet != null && hashSet.size() > 0;
    }

    public boolean n() {
        return this.f13656c;
    }

    public boolean o() {
        return this.f13659f != null;
    }

    public boolean p(d dVar) {
        if (dVar == null) {
            return false;
        }
        b bVarK = dVar.k();
        b bVar = this.f13658e;
        if (bVarK == bVar) {
            return bVar != b.BASELINE || (dVar.h().Z() && h().Z());
        }
        switch (a.f13663a[bVar.ordinal()]) {
            case 1:
                return (bVarK == b.BASELINE || bVarK == b.CENTER_X || bVarK == b.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z10 = bVarK == b.LEFT || bVarK == b.RIGHT;
                if (dVar.h() instanceof h) {
                    return z10 || bVarK == b.CENTER_X;
                }
                return z10;
            case 4:
            case 5:
                boolean z11 = bVarK == b.TOP || bVarK == b.BOTTOM;
                if (dVar.h() instanceof h) {
                    return z11 || bVarK == b.CENTER_Y;
                }
                return z11;
            case 6:
                return (bVarK == b.LEFT || bVarK == b.RIGHT) ? false : true;
            case 7:
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                return false;
            default:
                throw new AssertionError(this.f13658e.name());
        }
    }

    public void q() {
        HashSet hashSet;
        d dVar = this.f13659f;
        if (dVar != null && (hashSet = dVar.f13654a) != null) {
            hashSet.remove(this);
            if (this.f13659f.f13654a.size() == 0) {
                this.f13659f.f13654a = null;
            }
        }
        this.f13654a = null;
        this.f13659f = null;
        this.f13660g = 0;
        this.f13661h = IntCompanionObject.MIN_VALUE;
        this.f13656c = false;
        this.f13655b = 0;
    }

    public void r() {
        this.f13656c = false;
        this.f13655b = 0;
    }

    public void s(i3.c cVar) {
        i3.i iVar = this.f13662i;
        if (iVar == null) {
            this.f13662i = new i3.i(i3.i.a.UNRESTRICTED, null);
        } else {
            iVar.j();
        }
    }

    public void t(int i10) {
        this.f13655b = i10;
        this.f13656c = true;
    }

    public String toString() {
        return this.f13657d.t() + ":" + this.f13658e.toString();
    }

    public void u(int i10) {
        if (o()) {
            this.f13661h = i10;
        }
    }
}
