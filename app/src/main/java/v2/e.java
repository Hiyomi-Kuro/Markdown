package v2;

import java.text.BreakIterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f20794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BreakIterator f20795b;

    public e(CharSequence charSequence) {
        this.f20794a = charSequence;
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(charSequence.toString());
        this.f20795b = characterInstance;
    }

    @Override // v2.b
    public int e(int i10) {
        return this.f20795b.following(i10);
    }

    @Override // v2.b
    public int f(int i10) {
        return this.f20795b.preceding(i10);
    }
}
