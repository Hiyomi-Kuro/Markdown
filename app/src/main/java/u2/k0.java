package u2;

import java.text.CharacterIterator;
import kotlin.jvm.internal.CharCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class k0 implements CharacterIterator {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final CharSequence f20152p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f20153q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f20154r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f20155s;

    public k0(CharSequence charSequence, int i10, int i11) {
        this.f20152p = charSequence;
        this.f20153q = i10;
        this.f20154r = i11;
        this.f20155s = i10;
    }

    @Override // java.text.CharacterIterator
    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public char current() {
        int i10 = this.f20155s;
        return i10 == this.f20154r ? CharCompanionObject.MAX_VALUE : this.f20152p.charAt(i10);
    }

    @Override // java.text.CharacterIterator
    public char first() {
        this.f20155s = this.f20153q;
        return current();
    }

    @Override // java.text.CharacterIterator
    public int getBeginIndex() {
        return this.f20153q;
    }

    @Override // java.text.CharacterIterator
    public int getEndIndex() {
        return this.f20154r;
    }

    @Override // java.text.CharacterIterator
    public int getIndex() {
        return this.f20155s;
    }

    @Override // java.text.CharacterIterator
    public char last() {
        int i10 = this.f20153q;
        int i11 = this.f20154r;
        if (i10 == i11) {
            this.f20155s = i11;
            return CharCompanionObject.MAX_VALUE;
        }
        int i12 = i11 - 1;
        this.f20155s = i12;
        return this.f20152p.charAt(i12);
    }

    @Override // java.text.CharacterIterator
    public char next() {
        int i10 = this.f20155s + 1;
        this.f20155s = i10;
        int i11 = this.f20154r;
        if (i10 < i11) {
            return this.f20152p.charAt(i10);
        }
        this.f20155s = i11;
        return CharCompanionObject.MAX_VALUE;
    }

    @Override // java.text.CharacterIterator
    public char previous() {
        int i10 = this.f20155s;
        if (i10 <= this.f20153q) {
            return CharCompanionObject.MAX_VALUE;
        }
        int i11 = i10 - 1;
        this.f20155s = i11;
        return this.f20152p.charAt(i11);
    }

    @Override // java.text.CharacterIterator
    public char setIndex(int i10) {
        int i11 = this.f20153q;
        if (i10 > this.f20154r || i11 > i10) {
            throw new IllegalArgumentException("invalid position");
        }
        this.f20155s = i10;
        return current();
    }
}
