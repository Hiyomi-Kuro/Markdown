package com.capacitorjs.plugins.keyboard;

import android.R;
import android.graphics.Rect;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import f4.f0;
import f4.h1;
import f4.u0;
import f4.u1;
import java.util.Spliterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private androidx.appcompat.app.c f7456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f7457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FrameLayout.LayoutParams f7459d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f7460e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f7461f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InterfaceC0125b f7462g;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends h1.b {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ KeyboardPlugin f7463r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ boolean f7464s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i10, KeyboardPlugin keyboardPlugin, boolean z10) {
            super(i10);
            this.f7463r = keyboardPlugin;
            this.f7464s = z10;
        }

        @Override // f4.h1.b
        public void c(h1 h1Var) {
            if ((h1Var.d() | u1.m.c()) == 0) {
                return;
            }
            u1 u1VarJ = u0.J(b.this.f7457b);
            u3.f fVarF = u1VarJ.f(u1.m.c());
            boolean zQ = u1VarJ.q(u1.m.c());
            int i10 = fVarF.f20223d;
            float f10 = b.this.f7456a.getResources().getDisplayMetrics().density;
            if (zQ) {
                b.this.f7462g.a("keyboardDidShow", Math.round(b.this.f7457b.getHeight() / f10), Math.round(i10 / f10));
            } else {
                b.this.f7462g.a("keyboardDidHide", Math.round(b.this.f7457b.getHeight() / f10), 0);
            }
            b.this.f7461f = zQ;
            this.f7463r.getBridge().h("document.body.classList.remove('keyboard-animating')", null);
        }

        @Override // f4.h1.b
        public void d(h1 h1Var) {
            if ((h1Var.d() | u1.m.c()) == 0) {
                return;
            }
            float f10 = b.this.f7456a.getResources().getDisplayMetrics().density;
            if (b.this.f7461f) {
                b.this.f7462g.a("keyboardWillHide", Math.round(b.this.f7457b.getHeight() / f10), 0);
            }
            this.f7463r.getBridge().h("document.body.classList.add('keyboard-animating')", null);
        }

        @Override // f4.h1.b
        public u1 e(u1 u1Var, List list) {
            return u1Var;
        }

        @Override // f4.h1.b
        public h1.a f(h1 h1Var, h1.a aVar) {
            if ((h1Var.d() | u1.m.c()) != 0) {
                u1 u1VarJ = u0.J(b.this.f7457b);
                u3.f fVarF = u1VarJ.f(u1.m.c());
                boolean zQ = u1VarJ.q(u1.m.c());
                int i10 = fVarF.f20223d;
                float f10 = b.this.f7456a.getResources().getDisplayMetrics().density;
                if (this.f7464s) {
                    b.this.l(zQ);
                }
                if (zQ) {
                    b.this.f7462g.a("keyboardWillShow", Math.round(b.this.f7457b.getHeight() / f10), Math.round(i10 / f10));
                }
            }
            return aVar;
        }
    }

    /* JADX INFO: renamed from: com.capacitorjs.plugins.keyboard.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    interface InterfaceC0125b {
        void a(String str, int i10, int i11);
    }

    public b(final KeyboardPlugin keyboardPlugin, boolean z10) {
        androidx.appcompat.app.c activity = keyboardPlugin.getActivity();
        this.f7456a = activity;
        View decorView = activity.getWindow().getDecorView();
        this.f7457b = decorView;
        u0.C0(decorView, new f0() { // from class: com.capacitorjs.plugins.keyboard.a
            @Override // f4.f0
            public final u1 a(View view, u1 u1Var) {
                return b.this.k(keyboardPlugin, view, u1Var);
            }
        });
        u0.H0(this.f7457b, new a(0, keyboardPlugin, z10));
        this.f7457b.requestApplyInsets();
        View childAt = ((FrameLayout) this.f7457b.findViewById(R.id.content)).getChildAt(0);
        this.f7460e = childAt;
        this.f7459d = (FrameLayout.LayoutParams) childAt.getLayoutParams();
    }

    private int h() {
        Rect rect = new Rect();
        this.f7460e.getWindowVisibleDisplayFrame(rect);
        return j() ? rect.bottom : rect.height();
    }

    private boolean j() {
        return (this.f7456a.getWindow().getDecorView().getSystemUiVisibility() & Spliterator.IMMUTABLE) == 1024;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ u1 k(KeyboardPlugin keyboardPlugin, View view, u1 u1Var) {
        u3.f fVarF = u1Var.f(u1.m.h() | u1.m.b() | u1.m.f() | u1.m.c());
        float f10 = this.f7456a.getResources().getDisplayMetrics().density;
        keyboardPlugin.getBridge().h("(()=>{let apply=()=>{let s=document.documentElement.style;let set=(k,v)=>s.setProperty('--'+k,v+'px');set('safe-area-inset-top'," + (fVarF.f20221b / f10) + ");set('safe-area-inset-right'," + (fVarF.f20222c / f10) + ");set('safe-area-inset-bottom'," + (fVarF.f20223d / f10) + ");set('safe-area-inset-left'," + (fVarF.f20220a / f10) + ");set('keyboard-height'," + (u1Var.f(u1.m.c()).f20223d / f10) + ");};if(document.readyState=='complete'){apply()}else{window.addEventListener('load',apply,{once:true})}})();", null);
        return u1Var.n(fVarF);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(boolean z10) {
        int iH = z10 ? h() : -1;
        if (this.f7458c != iH) {
            this.f7459d.height = iH;
            this.f7460e.requestLayout();
            this.f7458c = iH;
        }
    }

    public boolean i() {
        InputMethodManager inputMethodManager = (InputMethodManager) this.f7456a.getSystemService("input_method");
        View currentFocus = this.f7456a.getCurrentFocus();
        if (currentFocus == null) {
            return false;
        }
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
        return true;
    }

    public void m(InterfaceC0125b interfaceC0125b) {
        this.f7462g = interfaceC0125b;
    }

    public void n() {
        ((InputMethodManager) this.f7456a.getSystemService("input_method")).showSoftInput(this.f7456a.getCurrentFocus(), 0);
    }
}
