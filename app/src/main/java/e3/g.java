package e3;

import kotlin.KotlinVersion;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(int i10, int i11, int i12) {
        return i10 | (i11 << 8) | (i12 << 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int f(int i10) {
        return i10 & KotlinVersion.MAX_COMPONENT_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int g(int i10) {
        return (i10 >> 8) & KotlinVersion.MAX_COMPONENT_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int h(int i10) {
        return (i10 >> 16) & KotlinVersion.MAX_COMPONENT_VALUE;
    }
}
