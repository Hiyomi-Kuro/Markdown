package androidx.compose.foundation.text.modifiers;

import d0.a2;
import e3.w;
import j2.b1;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import l9.l;
import m9.k;
import m9.t;
import r1.__NativeAlias_q1_5573e3;
import t2.e;
import t2.__NativeAlias_x2_2a5bd0;
import x2.h;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B»\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011\u0012\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0018\u00010\u0014\u0012\u001e\b\u0002\u0010\u0019\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0014\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u0002H\u0016¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010'H\u0096\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0011H\u0016¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\"\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00106R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00106R\"\u0010\u0017\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010;R*\u0010\u0019\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0014\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00104R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006@"}, d2 = {"Landroidx/compose/foundation/text/modifiers/SelectableTextAnnotatedStringElement;", "Lj2/b1;", "Landroidx/compose/foundation/text/modifiers/a;", "Lt2/e;", "text", "Lt2/x2;", "style", "Lx2/h$b;", "fontFamilyResolver", "Lkotlin/Function1;", "Lt2/s2;", "Ly8/n0;", "onTextLayout", "Le3/w;", "overflow", "", "softWrap", "", "maxLines", "minLines", "", "Lt2/e$d;", "Lt2/e0;", "placeholders", "Lq1/g;", "onPlaceholderLayout", "Lo0/h;", "selectionController", "Lr1/q1;", "color", "Ld0/a2;", "autoSize", "<init>", "(Lt2/e;Lt2/x2;Lx2/h$b;Ll9/l;IZIILjava/util/List;Ll9/l;Lo0/h;Lr1/q1;Ld0/a2;Lm9/k;)V", "j", "()Landroidx/compose/foundation/text/modifiers/a;", "node", "k", "(Landroidx/compose/foundation/text/modifiers/a;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "b", "Lt2/e;", "c", "Lt2/x2;", "d", "Lx2/h$b;", "e", "Ll9/l;", "f", "I", "g", "Z", "h", "i", "Ljava/util/List;", "l", "Lo0/h;", "m", "Lr1/q1;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SelectableTextAnnotatedStringElement extends b1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final e text;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final __NativeAlias_x2_2a5bd0 style;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final h.b fontFamilyResolver;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final l onTextLayout;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int overflow;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final boolean softWrap;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final int maxLines;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final int minLines;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final List placeholders;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final l onPlaceholderLayout;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final o0.h selectionController;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final __NativeAlias_q1_5573e3 color;

    public /* synthetic */ SelectableTextAnnotatedStringElement(e eVar, __NativeAlias_x2_2a5bd0 x2Var, h.b bVar, l lVar, int i10, boolean z10, int i11, int i12, List list, l lVar2, o0.h hVar, __NativeAlias_q1_5573e3 q1Var, a2 a2Var, k kVar) {
        this(eVar, x2Var, bVar, lVar, i10, z10, i11, i12, list, lVar2, hVar, q1Var, a2Var);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectableTextAnnotatedStringElement)) {
            return false;
        }
        SelectableTextAnnotatedStringElement selectableTextAnnotatedStringElement = (SelectableTextAnnotatedStringElement) other;
        return t.a(this.color, selectableTextAnnotatedStringElement.color) && t.a(this.text, selectableTextAnnotatedStringElement.text) && t.a(this.style, selectableTextAnnotatedStringElement.style) && t.a(this.placeholders, selectableTextAnnotatedStringElement.placeholders) && t.a(this.fontFamilyResolver, selectableTextAnnotatedStringElement.fontFamilyResolver) && t.a(null, null) && this.onTextLayout == selectableTextAnnotatedStringElement.onTextLayout && w.g(this.overflow, selectableTextAnnotatedStringElement.overflow) && this.softWrap == selectableTextAnnotatedStringElement.softWrap && this.maxLines == selectableTextAnnotatedStringElement.maxLines && this.minLines == selectableTextAnnotatedStringElement.minLines && this.onPlaceholderLayout == selectableTextAnnotatedStringElement.onPlaceholderLayout && t.a(this.selectionController, selectableTextAnnotatedStringElement.selectionController);
    }

    public int hashCode() {
        int iHashCode = ((((this.text.hashCode() * 31) + this.style.hashCode()) * 31) + this.fontFamilyResolver.hashCode()) * 31;
        l lVar = this.onTextLayout;
        int iHashCode2 = (((((((((iHashCode + (lVar != null ? lVar.hashCode() : 0)) * 31) + w.h(this.overflow)) * 31) + u.__NativeAlias_w_51e698.a(this.softWrap)) * 31) + this.maxLines) * 31) + this.minLines) * 31;
        List list = this.placeholders;
        int iHashCode3 = (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        l lVar2 = this.onPlaceholderLayout;
        int iHashCode4 = (((iHashCode3 + (lVar2 != null ? lVar2.hashCode() : 0)) * 31) + 0) * 961;
        __NativeAlias_q1_5573e3 q1Var = this.color;
        return iHashCode4 + (q1Var != null ? q1Var.hashCode() : 0);
    }

    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public androidx.compose.foundation.text.modifiers.a j() {
        return new androidx.compose.foundation.text.modifiers.a(this.text, this.style, this.fontFamilyResolver, this.onTextLayout, this.overflow, this.softWrap, this.maxLines, this.minLines, this.placeholders, this.onPlaceholderLayout, this.selectionController, this.color, null, null, ConstantsKt.DEFAULT_BUFFER_SIZE, null);
    }

    @Override // j2.b1
    public /* bridge */ /* synthetic */ k1.n.c g() {
        return (k1.n.c) (Object) j();
    }

     // j2.b1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void i(androidx.compose.foundation.text.modifiers.a node) {
        node.k2(this.text, this.style, this.placeholders, this.minLines, this.maxLines, this.softWrap, this.fontFamilyResolver, this.overflow, this.onTextLayout, this.onPlaceholderLayout, this.selectionController, this.color, null);
    }

    private SelectableTextAnnotatedStringElement(e eVar, __NativeAlias_x2_2a5bd0 x2Var, h.b bVar, l lVar, int i10, boolean z10, int i11, int i12, List list, l lVar2, o0.h hVar, __NativeAlias_q1_5573e3 q1Var, a2 a2Var) {
        this.text = eVar;
        this.style = x2Var;
        this.fontFamilyResolver = bVar;
        this.onTextLayout = lVar;
        this.overflow = i10;
        this.softWrap = z10;
        this.maxLines = i11;
        this.minLines = i12;
        this.placeholders = list;
        this.onPlaceholderLayout = lVar2;
        this.selectionController = hVar;
        this.color = q1Var;
    }


    @Override
    public void i(k1.n.c node) {
        i((androidx.compose.foundation.text.modifiers.a) node);
    }
}
