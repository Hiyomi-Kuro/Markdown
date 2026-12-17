package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements m {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected Context f1376p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected Context f1377q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected g f1378r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected LayoutInflater f1379s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected LayoutInflater f1380t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private m.a f1381u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f1382v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f1383w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected n f1384x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f1385y;

    public b(Context context, int i10, int i11) {
        this.f1376p = context;
        this.f1379s = LayoutInflater.from(context);
        this.f1382v = i10;
        this.f1383w = i11;
    }

    protected void a(View view, int i10) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f1384x).addView(view, i10);
    }

    public abstract void b(i iVar, n.a aVar);

    @Override // androidx.appcompat.view.menu.m
    public void c(g gVar, boolean z10) {
        m.a aVar = this.f1381u;
        if (aVar != null) {
            aVar.c(gVar, z10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.m
    public void d(boolean z10) {
        ViewGroup viewGroup = (ViewGroup) this.f1384x;
        if (viewGroup == null) {
            return;
        }
        g gVar = this.f1378r;
        int i10 = 0;
        if (gVar != null) {
            gVar.r();
            ArrayList arrayListE = this.f1378r.E();
            int size = arrayListE.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                i iVar = (i) arrayListE.get(i12);
                if (q(i11, iVar)) {
                    View childAt = viewGroup.getChildAt(i11);
                    i itemData = childAt instanceof n.a ? ((n.a) childAt).getItemData() : null;
                    View viewN = n(iVar, childAt, viewGroup);
                    if (iVar != itemData) {
                        viewN.setPressed(false);
                        viewN.jumpDrawablesToCurrentState();
                    }
                    if (viewN != childAt) {
                        a(viewN, i11);
                    }
                    i11++;
                }
            }
            i10 = i11;
        }
        while (i10 < viewGroup.getChildCount()) {
            if (!l(viewGroup, i10)) {
                i10++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean f(g gVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean g(g gVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void h(m.a aVar) {
        this.f1381u = aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public void i(Context context, g gVar) {
        this.f1377q = context;
        this.f1380t = LayoutInflater.from(context);
        this.f1378r = gVar;
    }

    public n.a j(ViewGroup viewGroup) {
        return (n.a) this.f1379s.inflate(this.f1383w, viewGroup, false);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.appcompat.view.menu.m
    public boolean k(r rVar) {
        m.a aVar = this.f1381u;
        g gVar = rVar;
        if (aVar == null) {
            return false;
        }
        if (rVar == null) {
            gVar = this.f1378r;
        }
        return aVar.d(gVar);
    }

    protected boolean l(ViewGroup viewGroup, int i10) {
        viewGroup.removeViewAt(i10);
        return true;
    }

    public m.a m() {
        return this.f1381u;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View n(i iVar, View view, ViewGroup viewGroup) {
        n.a aVarJ = view instanceof n.a ? (n.a) view : j(viewGroup);
        b(iVar, aVarJ);
        return (View) aVarJ;
    }

    public n o(ViewGroup viewGroup) {
        if (this.f1384x == null) {
            n nVar = (n) this.f1379s.inflate(this.f1382v, viewGroup, false);
            this.f1384x = nVar;
            nVar.b(this.f1378r);
            d(true);
        }
        return this.f1384x;
    }

    public void p(int i10) {
        this.f1385y = i10;
    }

    public abstract boolean q(int i10, i iVar);
}
