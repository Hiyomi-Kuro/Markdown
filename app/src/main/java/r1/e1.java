package r1;

import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e1 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends s3 {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Shader f17139f;

        a(Shader shader) {
            this.f17139f = shader;
        }

        @Override // r1.s3
        public Shader b(long j10) {
            return this.f17139f;
        }
    }

    public static final s3 a(Shader shader) {
        return new a(shader);
    }
}
