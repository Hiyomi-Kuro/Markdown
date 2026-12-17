package d0;

import android.view.KeyEvent;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class __NativeAlias_g1_98c4c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f1 f8661a = new c(a(new m9.g0(b2.d.class, "isCtrlPressed", "isCtrlPressed-ZmokQxo(Landroid/view/KeyEvent;)Z", 1) { // from class: d0.g1.b
        @Override // m9.g0, t9.m
        public Object get(Object obj) {
            return Boolean.valueOf(b2.d.e(((b2.b) obj).f()));
        }
    }));

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l9.l f8662a;

        a(l9.l lVar) {
            this.f8662a = lVar;
        }

        @Override // d0.f1
        public d1 a(KeyEvent keyEvent) {
            if (((Boolean) this.f8662a.m(b2.b.a(keyEvent))).booleanValue() && b2.d.f(keyEvent)) {
                if (b2.a.q(b2.d.a(keyEvent), v1.f8952a.z())) {
                    return d1.REDO;
                }
                return null;
            }
            if (((Boolean) this.f8662a.m(b2.b.a(keyEvent))).booleanValue()) {
                long jA = b2.d.a(keyEvent);
                v1 v1Var = v1.f8952a;
                if (b2.a.q(jA, v1Var.d()) || b2.a.q(jA, v1Var.o())) {
                    return d1.COPY;
                }
                if (b2.a.q(jA, v1Var.w())) {
                    return d1.PASTE;
                }
                if (b2.a.q(jA, v1Var.x())) {
                    return d1.CUT;
                }
                if (b2.a.q(jA, v1Var.a())) {
                    return d1.SELECT_ALL;
                }
                if (b2.a.q(jA, v1Var.y())) {
                    return d1.REDO;
                }
                if (b2.a.q(jA, v1Var.z())) {
                    return d1.UNDO;
                }
                return null;
            }
            if (b2.d.e(keyEvent)) {
                return null;
            }
            if (b2.d.f(keyEvent)) {
                long jA2 = b2.d.a(keyEvent);
                v1 v1Var2 = v1.f8952a;
                if (b2.a.q(jA2, v1Var2.j())) {
                    return d1.SELECT_LEFT_CHAR;
                }
                if (b2.a.q(jA2, v1Var2.k())) {
                    return d1.SELECT_RIGHT_CHAR;
                }
                if (b2.a.q(jA2, v1Var2.l())) {
                    return d1.SELECT_UP;
                }
                if (b2.a.q(jA2, v1Var2.i())) {
                    return d1.SELECT_DOWN;
                }
                if (b2.a.q(jA2, v1Var2.t())) {
                    return d1.SELECT_PAGE_UP;
                }
                if (b2.a.q(jA2, v1Var2.s())) {
                    return d1.SELECT_PAGE_DOWN;
                }
                if (b2.a.q(jA2, v1Var2.q())) {
                    return d1.SELECT_LINE_START;
                }
                if (b2.a.q(jA2, v1Var2.p())) {
                    return d1.SELECT_LINE_END;
                }
                if (b2.a.q(jA2, v1Var2.o())) {
                    return d1.PASTE;
                }
                return null;
            }
            long jA3 = b2.d.a(keyEvent);
            v1 v1Var3 = v1.f8952a;
            if (b2.a.q(jA3, v1Var3.j())) {
                return d1.LEFT_CHAR;
            }
            if (b2.a.q(jA3, v1Var3.k())) {
                return d1.RIGHT_CHAR;
            }
            if (b2.a.q(jA3, v1Var3.l())) {
                return d1.UP;
            }
            if (b2.a.q(jA3, v1Var3.i())) {
                return d1.DOWN;
            }
            if (b2.a.q(jA3, v1Var3.h())) {
                return d1.CENTER;
            }
            if (b2.a.q(jA3, v1Var3.t())) {
                return d1.PAGE_UP;
            }
            if (b2.a.q(jA3, v1Var3.s())) {
                return d1.PAGE_DOWN;
            }
            if (b2.a.q(jA3, v1Var3.q())) {
                return d1.LINE_START;
            }
            if (b2.a.q(jA3, v1Var3.p())) {
                return d1.LINE_END;
            }
            if (b2.a.q(jA3, v1Var3.m()) || b2.a.q(jA3, v1Var3.r())) {
                return d1.NEW_LINE;
            }
            if (b2.a.q(jA3, v1Var3.c())) {
                return d1.DELETE_PREV_CHAR;
            }
            if (b2.a.q(jA3, v1Var3.g())) {
                return d1.DELETE_NEXT_CHAR;
            }
            if (b2.a.q(jA3, v1Var3.u())) {
                return d1.PASTE;
            }
            if (b2.a.q(jA3, v1Var3.f())) {
                return d1.CUT;
            }
            if (b2.a.q(jA3, v1Var3.e())) {
                return d1.COPY;
            }
            if (b2.a.q(jA3, v1Var3.v())) {
                return d1.TAB;
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c implements f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f1 f8664a;

        c(f1 f1Var) {
            this.f8664a = f1Var;
        }

        @Override // d0.f1
        public d1 a(KeyEvent keyEvent) {
            d1 d1Var = null;
            if (b2.d.f(keyEvent) && b2.d.e(keyEvent)) {
                long jA = b2.d.a(keyEvent);
                v1 v1Var = v1.f8952a;
                if (b2.a.q(jA, v1Var.j())) {
                    d1Var = d1.SELECT_LEFT_WORD;
                } else if (b2.a.q(jA, v1Var.k())) {
                    d1Var = d1.SELECT_RIGHT_WORD;
                } else if (b2.a.q(jA, v1Var.l())) {
                    d1Var = d1.SELECT_PREV_PARAGRAPH;
                } else if (b2.a.q(jA, v1Var.i())) {
                    d1Var = d1.SELECT_NEXT_PARAGRAPH;
                }
            } else if (b2.d.e(keyEvent)) {
                long jA2 = b2.d.a(keyEvent);
                v1 v1Var2 = v1.f8952a;
                if (b2.a.q(jA2, v1Var2.j())) {
                    d1Var = d1.LEFT_WORD;
                } else if (b2.a.q(jA2, v1Var2.k())) {
                    d1Var = d1.RIGHT_WORD;
                } else if (b2.a.q(jA2, v1Var2.l())) {
                    d1Var = d1.PREV_PARAGRAPH;
                } else if (b2.a.q(jA2, v1Var2.i())) {
                    d1Var = d1.NEXT_PARAGRAPH;
                } else if (b2.a.q(jA2, v1Var2.n())) {
                    d1Var = d1.DELETE_PREV_CHAR;
                } else if (b2.a.q(jA2, v1Var2.g())) {
                    d1Var = d1.DELETE_NEXT_WORD;
                } else if (b2.a.q(jA2, v1Var2.c())) {
                    d1Var = d1.DELETE_PREV_WORD;
                } else if (b2.a.q(jA2, v1Var2.b())) {
                    d1Var = d1.DESELECT;
                }
            } else if (b2.d.f(keyEvent)) {
                long jA3 = b2.d.a(keyEvent);
                v1 v1Var3 = v1.f8952a;
                if (b2.a.q(jA3, v1Var3.q())) {
                    d1Var = d1.SELECT_LINE_START;
                } else if (b2.a.q(jA3, v1Var3.p())) {
                    d1Var = d1.SELECT_LINE_END;
                }
            } else if (b2.d.d(keyEvent)) {
                long jA4 = b2.d.a(keyEvent);
                v1 v1Var4 = v1.f8952a;
                if (b2.a.q(jA4, v1Var4.c())) {
                    d1Var = d1.DELETE_FROM_LINE_START;
                } else if (b2.a.q(jA4, v1Var4.g())) {
                    d1Var = d1.DELETE_TO_LINE_END;
                }
            }
            return d1Var == null ? this.f8664a.a(keyEvent) : d1Var;
        }
    }

    public static final f1 a(l9.l lVar) {
        return new a(lVar);
    }

    public static final f1 b() {
        return f8661a;
    }
}
