package x0;

import java.util.List;
import java.util.Set;

final class v3 implements l9.l {
    private final t3 recomposer;
    private final p.p0 changes;
    private final p.p0 sideEffects;
    private final List pendingChanges;
    private final List recompositionChanges;
    private final p.p0 pendingComposition;
    private final List movableContent;
    private final p.p0 invalidations;
    private final Set removed;

    v3(t3 recomposer, p.p0 changes, p.p0 sideEffects, List pendingChanges,
       List recompositionChanges, p.p0 pendingComposition, List movableContent,
       p.p0 invalidations, Set removed) {
        this.recomposer = recomposer;
        this.changes = changes;
        this.sideEffects = sideEffects;
        this.pendingChanges = pendingChanges;
        this.recompositionChanges = recompositionChanges;
        this.pendingComposition = pendingComposition;
        this.movableContent = movableContent;
        this.invalidations = invalidations;
        this.removed = removed;
    }

    @Override
    public Object m(Object frameTime) {
        return t3.g.I(
                this.recomposer,
                this.changes,
                this.sideEffects,
                this.pendingChanges,
                this.recompositionChanges,
                this.pendingComposition,
                this.movableContent,
                this.invalidations,
                this.removed,
                ((Long) frameTime).longValue());
    }
}
