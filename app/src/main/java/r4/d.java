package r4;

import androidx.datastore.preferences.protobuf.v;
import java.io.InputStream;
import m9.k;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17281a = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final f a(InputStream inputStream) throws p4.d {
            t.e(inputStream, "input");
            try {
                f fVarV = f.V(inputStream);
                t.d(fVarV, "{\n                Prefer…From(input)\n            }");
                return fVarV;
            } catch (v e10) {
                throw new p4.d("Unable to parse preferences proto.", e10);
            }
        }

        private a() {
        }
    }
}
