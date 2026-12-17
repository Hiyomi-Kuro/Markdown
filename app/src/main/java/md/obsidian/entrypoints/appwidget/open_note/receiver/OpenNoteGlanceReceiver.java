package md.obsidian.entrypoints.appwidget.open_note.receiver;

import a5.b0;
import a5.y;
import id.a;
import kd.g;
import kotlin.Metadata;
import rd.c;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lmd/obsidian/entrypoints/appwidget/open_note/receiver/OpenNoteGlanceReceiver;", "Lid/a;", "<init>", "()V", "La5/y;", "e", "La5/y;", "c", "()La5/y;", "glanceAppWidget", "app_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OpenNoteGlanceReceiver extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f14520f = b0.f105c | y.f732e;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final y glanceAppWidget = new c(g.OPEN_NOTE);

    @Override // a5.b0
    public y c() {
        return this.glanceAppWidget;
    }
}
