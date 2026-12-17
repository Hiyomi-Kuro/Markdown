package x1;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import m9.t;
import org.xmlpull.v1.XmlPullParser;
import t3.d;
import t3.k;
import w1.j;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final XmlPullParser f22991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f22993c;

    public a(XmlPullParser xmlPullParser, int i10) {
        this.f22991a = xmlPullParser;
        this.f22992b = i10;
        this.f22993c = new j();
    }

    private final void m(int i10) {
        this.f22992b = i10 | this.f22992b;
    }

    public final int a() {
        return this.f22992b;
    }

    public final float b(TypedArray typedArray, int i10, float f10) {
        float dimension = typedArray.getDimension(i10, f10);
        m(typedArray.getChangingConfigurations());
        return dimension;
    }

    public final float c(TypedArray typedArray, int i10, float f10) {
        float f11 = typedArray.getFloat(i10, f10);
        m(typedArray.getChangingConfigurations());
        return f11;
    }

    public final int d(TypedArray typedArray, int i10, int i11) {
        int i12 = typedArray.getInt(i10, i11);
        m(typedArray.getChangingConfigurations());
        return i12;
    }

    public final boolean e(TypedArray typedArray, String str, int i10, boolean z10) {
        boolean zA = k.a(typedArray, this.f22991a, str, i10, z10);
        m(typedArray.getChangingConfigurations());
        return zA;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return t.a(this.f22991a, aVar.f22991a) && this.f22992b == aVar.f22992b;
    }

    public final ColorStateList f(TypedArray typedArray, Resources.Theme theme, String str, int i10) {
        ColorStateList colorStateListC = k.c(typedArray, this.f22991a, theme, str, i10);
        m(typedArray.getChangingConfigurations());
        return colorStateListC;
    }

    public final d g(TypedArray typedArray, Resources.Theme theme, String str, int i10, int i11) {
        d dVarE = k.e(typedArray, this.f22991a, theme, str, i10, i11);
        m(typedArray.getChangingConfigurations());
        return dVarE;
    }

    public final float h(TypedArray typedArray, String str, int i10, float f10) {
        float f11 = k.f(typedArray, this.f22991a, str, i10, f10);
        m(typedArray.getChangingConfigurations());
        return f11;
    }

    public int hashCode() {
        return (this.f22991a.hashCode() * 31) + this.f22992b;
    }

    public final int i(TypedArray typedArray, String str, int i10, int i11) {
        int iG = k.g(typedArray, this.f22991a, str, i10, i11);
        m(typedArray.getChangingConfigurations());
        return iG;
    }

    public final String j(TypedArray typedArray, int i10) {
        String string = typedArray.getString(i10);
        m(typedArray.getChangingConfigurations());
        return string;
    }

    public final XmlPullParser k() {
        return this.f22991a;
    }

    public final TypedArray l(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        TypedArray typedArrayK = k.k(resources, theme, attributeSet, iArr);
        m(typedArrayK.getChangingConfigurations());
        return typedArrayK;
    }

    public String toString() {
        return "AndroidVectorParser(xmlParser=" + this.f22991a + ", config=" + this.f22992b + ')';
    }

    public /* synthetic */ a(XmlPullParser xmlPullParser, int i10, int i11, m9.k kVar) {
        this(xmlPullParser, (i11 & 2) != 0 ? 0 : i10);
    }
}
