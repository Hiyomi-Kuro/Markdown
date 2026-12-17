package a1;

import java.util.Collection;
import java.util.List;
import l9.l;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public interface f extends d, b {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface a extends List, Collection, n9.b, n9.c {
        f build();
    }


    f addPersistent(int i10, Object obj);


    f addPersistent(Object obj);


    f addAllPersistent(Collection collection);

    a builder();

    f g(int i10);

    f q(l lVar);


    f removePersistent(Object obj);


    f removeAllPersistent(Collection collection);

    @Override // java.util.List
    f set(int i10, Object obj);
}
