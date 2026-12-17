package md;

import android.content.ComponentName;
import android.os.Build;
import kd.g;
import m9.t;
import md.obsidian.entrypoints.appwidget.daily.receiver.DailyNoteGlanceReceiver;
import md.obsidian.entrypoints.appwidget.new_note.receiver.NewNoteGlanceReceiver;
import md.obsidian.entrypoints.appwidget.open_app.receiver.OpenAppGlanceReceiver;
import md.obsidian.entrypoints.appwidget.open_note.receiver.OpenNoteGlanceReceiver;
import md.obsidian.entrypoints.appwidget.search.receiver.SearchGlanceReceiver;
import md.obsidian.entrypoints.qstile.daily.service.DailyQSTileService;
import md.obsidian.entrypoints.qstile.new_note.service.NewNoteQSTileService;
import md.obsidian.entrypoints.qstile.open_app.service.OpenAppQSTileService;
import md.obsidian.entrypoints.qstile.open_note.service.OpenNoteQSTileService;
import md.obsidian.entrypoints.qstile.search.service.SearchQSTileService;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    /* JADX WARN: Code duplicated, block: B:34:0x00ae  */
    public static final g a(ComponentName componentName) {
        g gVar;
        t.e(componentName, "provider");
        String className = componentName.getClassName();
        t.d(className, "getClassName(...)");
        if (t.a(className, OpenAppGlanceReceiver.class.getName())) {
            gVar = g.OPEN_APP;
        } else if (t.a(className, NewNoteGlanceReceiver.class.getName())) {
            gVar = g.NEW;
        } else if (t.a(className, SearchGlanceReceiver.class.getName())) {
            gVar = g.SEARCH;
        } else if (t.a(className, DailyNoteGlanceReceiver.class.getName())) {
            gVar = g.DAILY;
        } else if (t.a(className, OpenNoteGlanceReceiver.class.getName())) {
            gVar = g.OPEN_NOTE;
        } else if (Build.VERSION.SDK_INT < 24) {
            gVar = null;
        } else if (t.a(className, OpenAppQSTileService.class.getName())) {
            gVar = g.OPEN_APP;
        } else if (t.a(className, DailyQSTileService.class.getName())) {
            gVar = g.DAILY;
        } else if (t.a(className, OpenNoteQSTileService.class.getName())) {
            gVar = g.OPEN_NOTE;
        } else if (t.a(className, SearchQSTileService.class.getName())) {
            gVar = g.SEARCH;
        } else if (t.a(className, NewNoteQSTileService.class.getName())) {
            gVar = g.NEW;
        } else {
            gVar = null;
        }
        if (gVar != null) {
            return gVar;
        }
        throw new IllegalArgumentException(("Unknown quick action kind provider: " + componentName).toString());
    }
}
