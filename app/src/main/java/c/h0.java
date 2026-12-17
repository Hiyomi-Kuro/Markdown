package c;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h0 implements androidx.lifecycle.n {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final c f6847q = new c(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final y8.o f6848r = y8.p.a(b.f6850q);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Activity f6849p;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public abstract boolean a(InputMethodManager inputMethodManager);

        public abstract Object b(InputMethodManager inputMethodManager);

        public abstract View c(InputMethodManager inputMethodManager);

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f6850q = new b();

        b() {
            super(0);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a b() {
            try {
                Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
                declaredField.setAccessible(true);
                Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
                declaredField2.setAccessible(true);
                Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
                declaredField3.setAccessible(true);
                m9.t.d(declaredField3, "hField");
                m9.t.d(declaredField, "servedViewField");
                m9.t.d(declaredField2, "nextServedViewField");
                return new e(declaredField3, declaredField, declaredField2);
            } catch (NoSuchFieldException unused) {
                return d.f6851a;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c {
        public /* synthetic */ c(m9.k kVar) {
            this();
        }

        public final a a() {
            return (a) h0.f6848r.getValue();
        }

        private c() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f6851a = new d();

        private d() {
            super(null);
        }

        @Override // c.h0.a
        public boolean a(InputMethodManager inputMethodManager) {
            m9.t.e(inputMethodManager, "<this>");
            return false;
        }

        @Override // c.h0.a
        public Object b(InputMethodManager inputMethodManager) {
            m9.t.e(inputMethodManager, "<this>");
            return null;
        }

        @Override // c.h0.a
        public View c(InputMethodManager inputMethodManager) {
            m9.t.e(inputMethodManager, "<this>");
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class e extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Field f6852a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Field f6853b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Field f6854c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Field field, Field field2, Field field3) {
            super(null);
            m9.t.e(field, "hField");
            m9.t.e(field2, "servedViewField");
            m9.t.e(field3, "nextServedViewField");
            this.f6852a = field;
            this.f6853b = field2;
            this.f6854c = field3;
        }

        @Override // c.h0.a
        public boolean a(InputMethodManager inputMethodManager) {
            m9.t.e(inputMethodManager, "<this>");
            try {
                this.f6854c.set(inputMethodManager, null);
                return true;
            } catch (IllegalAccessException unused) {
                return false;
            }
        }

        @Override // c.h0.a
        public Object b(InputMethodManager inputMethodManager) {
            m9.t.e(inputMethodManager, "<this>");
            try {
                return this.f6852a.get(inputMethodManager);
            } catch (IllegalAccessException unused) {
                return null;
            }
        }

        @Override // c.h0.a
        public View c(InputMethodManager inputMethodManager) {
            m9.t.e(inputMethodManager, "<this>");
            try {
                return (View) this.f6853b.get(inputMethodManager);
            } catch (ClassCastException | IllegalAccessException unused) {
                return null;
            }
        }
    }

    public h0(Activity activity) {
        m9.t.e(activity, "activity");
        this.f6849p = activity;
    }

    @Override // androidx.lifecycle.n
    public void i(androidx.lifecycle.p pVar, androidx.lifecycle.l.a aVar) {
        m9.t.e(pVar, "source");
        m9.t.e(aVar, "event");
        if (aVar != androidx.lifecycle.l.a.ON_DESTROY) {
            return;
        }
        Object systemService = this.f6849p.getSystemService("input_method");
        m9.t.c(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        a aVarA = f6847q.a();
        Object objB = aVarA.b(inputMethodManager);
        if (objB == null) {
            return;
        }
        synchronized (objB) {
            View viewC = aVarA.c(inputMethodManager);
            if (viewC == null) {
                return;
            }
            if (viewC.isAttachedToWindow()) {
                return;
            }
            boolean zA = aVarA.a(inputMethodManager);
            if (zA) {
                inputMethodManager.isActive();
            }
        }
    }
}
