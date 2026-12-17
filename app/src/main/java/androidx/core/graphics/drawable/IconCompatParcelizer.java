package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.a;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f3844a = aVar.p(iconCompat.f3844a, 1);
        iconCompat.f3846c = aVar.j(iconCompat.f3846c, 2);
        iconCompat.f3847d = aVar.r(iconCompat.f3847d, 3);
        iconCompat.f3848e = aVar.p(iconCompat.f3848e, 4);
        iconCompat.f3849f = aVar.p(iconCompat.f3849f, 5);
        iconCompat.f3850g = (ColorStateList) aVar.r(iconCompat.f3850g, 6);
        iconCompat.f3852i = aVar.t(iconCompat.f3852i, 7);
        iconCompat.f3853j = aVar.t(iconCompat.f3853j, 8);
        iconCompat.j();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.x(true, true);
        iconCompat.k(aVar.f());
        int i10 = iconCompat.f3844a;
        if (-1 != i10) {
            aVar.F(i10, 1);
        }
        byte[] bArr = iconCompat.f3846c;
        if (bArr != null) {
            aVar.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f3847d;
        if (parcelable != null) {
            aVar.H(parcelable, 3);
        }
        int i11 = iconCompat.f3848e;
        if (i11 != 0) {
            aVar.F(i11, 4);
        }
        int i12 = iconCompat.f3849f;
        if (i12 != 0) {
            aVar.F(i12, 5);
        }
        ColorStateList colorStateList = iconCompat.f3850g;
        if (colorStateList != null) {
            aVar.H(colorStateList, 6);
        }
        String str = iconCompat.f3852i;
        if (str != null) {
            aVar.J(str, 7);
        }
        String str2 = iconCompat.f3853j;
        if (str2 != null) {
            aVar.J(str2, 8);
        }
    }
}
