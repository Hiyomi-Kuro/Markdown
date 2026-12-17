package u4;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f20266a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextView f20267a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f20268b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f20269c = true;

        a(TextView textView) {
            this.f20267a = textView;
            this.f20268b = new d(textView);
        }

        private InputFilter[] d(InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.f20268b) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.f20268b;
            return inputFilterArr2;
        }

        private SparseArray e(InputFilter[] inputFilterArr) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i10 = 0; i10 < inputFilterArr.length; i10++) {
                InputFilter inputFilter = inputFilterArr[i10];
                if (inputFilter instanceof d) {
                    sparseArray.put(i10, inputFilter);
                }
            }
            return sparseArray;
        }

        private InputFilter[] f(InputFilter[] inputFilterArr) {
            SparseArray sparseArrayE = e(inputFilterArr);
            if (sparseArrayE.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArrayE.size()];
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                if (sparseArrayE.indexOfKey(i11) < 0) {
                    inputFilterArr2[i10] = inputFilterArr[i11];
                    i10++;
                }
            }
            return inputFilterArr2;
        }

        private TransformationMethod h(TransformationMethod transformationMethod) {
            return transformationMethod instanceof h ? ((h) transformationMethod).a() : transformationMethod;
        }

        private void i() {
            this.f20267a.setFilters(a(this.f20267a.getFilters()));
        }

        private TransformationMethod k(TransformationMethod transformationMethod) {
            return ((transformationMethod instanceof h) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new h(transformationMethod);
        }

        @Override // u4.f.b
        InputFilter[] a(InputFilter[] inputFilterArr) {
            return !this.f20269c ? f(inputFilterArr) : d(inputFilterArr);
        }

        @Override // u4.f.b
        void b(boolean z10) {
            if (z10) {
                j();
            }
        }

        @Override // u4.f.b
        void c(boolean z10) {
            this.f20269c = z10;
            j();
            i();
        }

        void g(boolean z10) {
            this.f20269c = z10;
        }

        void j() {
            this.f20267a.setTransformationMethod(l(this.f20267a.getTransformationMethod()));
        }

        TransformationMethod l(TransformationMethod transformationMethod) {
            return this.f20269c ? k(transformationMethod) : h(transformationMethod);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static abstract class b {
        b() {
        }

        abstract InputFilter[] a(InputFilter[] inputFilterArr);

        abstract void b(boolean z10);

        abstract void c(boolean z10);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f20270a;

        c(TextView textView) {
            this.f20270a = new a(textView);
        }

        private boolean d() {
            return !androidx.emoji2.text.f.k();
        }

        @Override // u4.f.b
        InputFilter[] a(InputFilter[] inputFilterArr) {
            return d() ? inputFilterArr : this.f20270a.a(inputFilterArr);
        }

        @Override // u4.f.b
        void b(boolean z10) {
            if (d()) {
                return;
            }
            this.f20270a.b(z10);
        }

        @Override // u4.f.b
        void c(boolean z10) {
            if (d()) {
                this.f20270a.g(z10);
            } else {
                this.f20270a.c(z10);
            }
        }
    }

    public f(TextView textView, boolean z10) {
        e4.h.h(textView, "textView cannot be null");
        if (z10) {
            this.f20266a = new a(textView);
        } else {
            this.f20266a = new c(textView);
        }
    }

    public InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f20266a.a(inputFilterArr);
    }

    public void b(boolean z10) {
        this.f20266a.b(z10);
    }

    public void c(boolean z10) {
        this.f20266a.c(z10);
    }
}
