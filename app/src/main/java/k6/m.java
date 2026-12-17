package k6;

import android.os.Build;
import androidx.work.OverwritingInputMerger;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class m extends v {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends v.a {
        public a(Class cls) {
            super(cls);
            this.f13338c.f18222d = OverwritingInputMerger.class.getName();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // k6.v.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public m c() {
            if (this.f13336a && Build.VERSION.SDK_INT >= 23 && this.f13338c.f18228j.h()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            return new m(this);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // k6.v.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public a d() {
            return this;
        }
    }

    m(a aVar) {
        super(aVar.f13337b, aVar.f13338c, aVar.f13339d);
    }

    public static m d(Class cls) {
        return (m) new a(cls).b();
    }
}
