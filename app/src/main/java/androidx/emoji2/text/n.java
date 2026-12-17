package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import java.util.Spliterator;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t4.b f4291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char[] f4292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f4293c = new a(Spliterator.IMMUTABLE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Typeface f4294d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseArray f4295a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private __NativeAlias_p_e112dc f4296b;

        private a() {
            this(1);
        }

        a a(int i10) {
            SparseArray sparseArray = this.f4295a;
            if (sparseArray == null) {
                return null;
            }
            return (a) sparseArray.get(i10);
        }

        final __NativeAlias_p_e112dc b() {
            return this.f4296b;
        }

        void c(__NativeAlias_p_e112dc pVar, int i10, int i11) {
            a aVarA = a(pVar.b(i10));
            if (aVarA == null) {
                aVarA = new a();
                this.f4295a.put(pVar.b(i10), aVarA);
            }
            if (i11 > i10) {
                aVarA.c(pVar, i10 + 1, i11);
            } else {
                aVarA.f4296b = pVar;
            }
        }

        a(int i10) {
            this.f4295a = new SparseArray(i10);
        }
    }

    private n(Typeface typeface, t4.b bVar) {
        this.f4294d = typeface;
        this.f4291a = bVar;
        this.f4292b = new char[bVar.k() * 2];
        a(bVar);
    }

    private void a(t4.b bVar) {
        int iK = bVar.k();
        for (int i10 = 0; i10 < iK; i10++) {
            __NativeAlias_p_e112dc pVar = new __NativeAlias_p_e112dc(this, i10);
            Character.toChars(pVar.f(), this.f4292b, i10 * 2);
            h(pVar);
        }
    }

    public static n b(Typeface typeface, ByteBuffer byteBuffer) {
        try {
            z3.o.a("EmojiCompat.MetadataRepo.create");
            return new n(typeface, m.b(byteBuffer));
        } finally {
            z3.o.b();
        }
    }

    public char[] c() {
        return this.f4292b;
    }

    public t4.b d() {
        return this.f4291a;
    }

    int e() {
        return this.f4291a.l();
    }

    a f() {
        return this.f4293c;
    }

    Typeface g() {
        return this.f4294d;
    }

    void h(__NativeAlias_p_e112dc pVar) {
        e4.h.h(pVar, "emoji metadata cannot be null");
        e4.h.b(pVar.c() > 0, "invalid metadata codepoint length");
        this.f4293c.c(pVar, 0, pVar.c() - 1);
    }
}
