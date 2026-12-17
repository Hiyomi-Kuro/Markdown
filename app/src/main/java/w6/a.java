package w6;

import android.util.Log;
import com.getcapacitor.v0;
import o7.c;
import o7.d;
import o7.f;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: w6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class C0377a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v0 f22112a;

        C0377a(v0 v0Var) {
            this.f22112a = v0Var;
        }

        @Override // o7.c
        public void a(Exception exc) {
            exc.printStackTrace();
            this.f22112a.r("Request review failed", exc);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements o7.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j8.c f22114a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.c f22115b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ v0 f22116c;

        /* JADX INFO: renamed from: w6.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class C0378a implements o7.b {
            C0378a() {
            }

            @Override // o7.b
            public void a(f fVar) {
                Log.i("RateApp", "Request review flow finished");
                b.this.f22116c.w();
            }
        }

        /* JADX INFO: renamed from: w6.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class C0379b implements d {
            C0379b() {
            }


            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(Object value) { a((Void) value); }

            public void a(Void r10) {
                b.this.f22116c.w();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class c implements o7.c {
            c() {
            }

            @Override // o7.c
            public void a(Exception exc) {
                exc.printStackTrace();
                b.this.f22116c.r("Request review flow Failed", exc);
            }
        }

        b(j8.c cVar, androidx.appcompat.app.c cVar2, v0 v0Var) {
            this.f22114a = cVar;
            this.f22115b = cVar2;
            this.f22116c = v0Var;
        }

        @Override // o7.b
        public void a(f fVar) {
            if (!fVar.h()) {
                this.f22116c.q("Request review task Failed");
                return;
            }
            f fVarA = this.f22114a.a(this.f22115b, (j8.b) fVar.e());
            fVarA.a(new C0378a());
            fVarA.c(new C0379b());
            fVarA.b(new c());
        }
    }

    public void a(v0 v0Var, androidx.appcompat.app.c cVar) {
        j8.c cVarA = j8.d.a(cVar);
        f fVarB = cVarA.b();
        fVarB.b(new C0377a(v0Var));
        fVarB.a(new b(cVarA, cVar, v0Var));
    }
}
