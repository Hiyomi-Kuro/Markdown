package o2;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import androidx.compose.ui.platform.r0;
import java.io.IOException;
import lc.p;
import m9.t;
import org.xmlpull.v1.XmlPullParserException;
import r1.y2;
import w1.r;
import x0.o;
import x0.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    private static final y2 a(CharSequence charSequence, Resources resources, int i10) {
        try {
            return a.a(y2.f17235a, resources, i10);
        } catch (Exception e10) {
            throw new e("Error attempting to load resource: " + ((Object) charSequence), e10);
        }
    }

    private static final w1.d b(Resources.Theme theme, Resources resources, int i10, int i11, o oVar, int i12) throws XmlPullParserException, IOException {
        if (y.L()) {
            y.U(21855625, i12, -1, "androidx.compose.ui.res.loadVectorResource (PainterResources.android.kt:87)");
        }
        b bVar = (b) oVar.A(r0.h());
        b.C0289b c0289b = new b.C0289b(theme, i10);
        b.a aVarB = bVar.b(c0289b);
        if (aVarB == null) {
            XmlResourceParser xml = resources.getXml(i10);
            if (!t.a(x1.c.j(xml).getName(), "vector")) {
                throw new IllegalArgumentException("Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP");
            }
            aVarB = g.a(theme, resources, xml, i11);
            bVar.d(c0289b, aVarB);
        }
        w1.d dVarB = aVarB.b();
        if (y.L()) {
            y.T();
        }
        return dVarB;
    }

    public static final v1.b c(int i10, o oVar, int i11) {
        v1.b bVarG;
        if (y.L()) {
            y.U(473971343, i11, -1, "androidx.compose.ui.res.painterResource (PainterResources.android.kt:56)");
        }
        Context context = (Context) oVar.A(r0.g());
        Resources resources = (Resources) oVar.A(r0.j());
        TypedValue typedValueB = ((d) oVar.A(r0.i())).b(resources, i10);
        CharSequence charSequence = typedValueB.string;
        boolean z10 = true;
        if (charSequence == null || !p.W(charSequence, ".xml", false, 2, null)) {
            oVar.V(-1771631096);
            Object theme = context.getTheme();
            boolean zU = oVar.U(charSequence);
            if ((((i11 & 14) ^ 6) <= 4 || !oVar.i(i10)) && (i11 & 6) != 4) {
                z10 = false;
            }
            boolean zU2 = oVar.U(theme) | zU | z10;
            Object objG = oVar.g();
            if (zU2 || objG == o.f22761a.a()) {
                objG = a(charSequence, resources, i10);
                oVar.L(objG);
            }
            v1.a aVar = new v1.a((y2) objG, 0L, 0L, 6, null);
            oVar.K();
            bVarG = aVar;
        } else {
            oVar.V(-1771786530);
            bVarG = r.g(readVector(context.getTheme(), resources, i10, typedValueB.changingConfigurations, oVar, (i11 << 6) & 896), oVar, 0);
            oVar.K();
        }
        if (y.L()) {
            y.T();
        }
        return bVarG;
    }
    private static w1.d readVector(Resources.Theme theme, Resources resources, int id, int flags, o composer, int changed) {
        try { return b(theme, resources, id, flags, composer, changed); }
        catch (XmlPullParserException | IOException failure) { throw y8.y.nativeRethrow(failure); }
    }

}
