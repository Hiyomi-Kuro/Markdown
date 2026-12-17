package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class o implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final androidx.fragment.app.q f4497p;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ v f4498p;

        a(v vVar) {
            this.f4498p = vVar;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            androidx.fragment.app.i iVarK = this.f4498p.k();
            this.f4498p.m();
            f0.r((ViewGroup) iVarK.X.getParent(), o.this.f4497p).n();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    o(androidx.fragment.app.q qVar) {
        this.f4497p = qVar;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        v vVarT;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.f4497p);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v4.c.f20829a);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(v4.c.f20830b);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(v4.c.f20831c, -1);
        String string = typedArrayObtainStyledAttributes.getString(v4.c.f20832d);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !m.b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id2 = view != null ? view.getId() : 0;
        if (id2 == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        androidx.fragment.app.i iVarE0 = resourceId != -1 ? this.f4497p.e0(resourceId) : null;
        if (iVarE0 == null && string != null) {
            iVarE0 = this.f4497p.f0(string);
        }
        if (iVarE0 == null && id2 != -1) {
            iVarE0 = this.f4497p.e0(id2);
        }
        if (iVarE0 == null) {
            iVarE0 = this.f4497p.q0().a(context.getClassLoader(), attributeValue);
            iVarE0.D = true;
            iVarE0.M = resourceId != 0 ? resourceId : id2;
            iVarE0.N = id2;
            iVarE0.O = string;
            iVarE0.E = true;
            androidx.fragment.app.q qVar = this.f4497p;
            iVarE0.I = qVar;
            iVarE0.J = qVar.s0();
            iVarE0.y0(this.f4497p.s0().j(), attributeSet, iVarE0.f4435q);
            vVarT = this.f4497p.h(iVarE0);
            if (androidx.fragment.app.q.F0(2)) {
                Log.v("FragmentManager", "Fragment " + iVarE0 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        } else {
            if (iVarE0.E) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id2) + " with another fragment for " + attributeValue);
            }
            iVarE0.E = true;
            androidx.fragment.app.q qVar2 = this.f4497p;
            iVarE0.I = qVar2;
            iVarE0.J = qVar2.s0();
            iVarE0.y0(this.f4497p.s0().j(), attributeSet, iVarE0.f4435q);
            vVarT = this.f4497p.t(iVarE0);
            if (androidx.fragment.app.q.F0(2)) {
                Log.v("FragmentManager", "Retained Fragment " + iVarE0 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        x4.c.g(iVarE0, viewGroup);
        iVarE0.W = viewGroup;
        vVarT.m();
        vVarT.j();
        View view2 = iVarE0.X;
        if (view2 == null) {
            throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (iVarE0.X.getTag() == null) {
            iVarE0.X.setTag(string);
        }
        iVarE0.X.addOnAttachStateChangeListener(new a(vVarT));
        return iVarE0.X;
    }
}
