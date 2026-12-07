package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;

/* loaded from: classes9.dex */
public final class qre implements k27<pre, mre> {
    public final k27<lre, mre> a = new a();
    public final k27<kre, mre> b = new b();
    public StringBuilder c;

    public class a implements k27<lre, mre> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.k27
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public k27<lre, mre> a(lre lreVar, mre mreVar) {
            lreVar.a(mreVar);
            return this;
        }
    }

    public class b implements k27<kre, mre> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.k27
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public k27<kre, mre> a(kre kreVar, mre mreVar) {
            if (!kreVar.getPopupMenuRuleEnabled()) {
                sd2.d("PopupMenuRuleExecutor", "Skip disabled rule " + kreVar);
                return this;
            }
            qre.this.k(kreVar, mreVar);
            int type = kreVar.getType();
            if (type == 0) {
                mreVar.a.set(kreVar.getDisplayFrame());
                return this;
            }
            if (type == 1) {
                mreVar.b.set(kreVar.getDisplayFrame());
                mreVar.h.set(kreVar.getOutsets());
                return this;
            }
            if (type == 2) {
                Rect rectI = qre.this.i(kreVar.getDisplayFrame(), kreVar.getOutsets());
                qre.this.g(rectI);
                int barrierDirection = kreVar.getBarrierDirection();
                if (barrierDirection == 0) {
                    Rect rect = mreVar.i;
                    rect.left = Math.max(rect.left, rectI.right - mreVar.a.left);
                    return this;
                }
                if (barrierDirection == 1) {
                    Rect rect2 = mreVar.i;
                    rect2.top = Math.max(rect2.top, rectI.bottom - mreVar.a.top);
                    return this;
                }
                if (barrierDirection == 2) {
                    Rect rect3 = mreVar.i;
                    rect3.right = Math.max(rect3.right, mreVar.a.right - rectI.left);
                    return this;
                }
                if (barrierDirection == 3) {
                    Rect rect4 = mreVar.i;
                    rect4.bottom = Math.max(rect4.bottom, mreVar.a.bottom - rectI.top);
                    return this;
                }
                if (barrierDirection == 4) {
                    Rect rect5 = mreVar.i;
                    rect5.left = Math.max(rect5.left, rectI.left - mreVar.a.left);
                    Rect rect6 = mreVar.i;
                    rect6.top = Math.max(rect6.top, rectI.top - mreVar.a.top);
                    Rect rect7 = mreVar.i;
                    rect7.right = Math.max(rect7.right, mreVar.a.right - rectI.right);
                    Rect rect8 = mreVar.i;
                    rect8.bottom = Math.max(rect8.bottom, mreVar.a.bottom - rectI.bottom);
                    return this;
                }
            } else if (type == 3) {
                mreVar.g.set(kreVar.getDisplayFrame());
                return this;
            }
            return this;
        }
    }

    public void e() {
        this.c = new StringBuilder();
    }

    public void f() {
        StringBuilder sb = this.c;
        if (sb != null) {
            sd2.d("PopupMenuRuleExecutor", sb.toString());
        } else {
            sd2.c("PopupMenuRuleExecutor", "No config rules record! Not initialized!");
        }
    }

    public final void g(Rect rect) {
        if (rect.left < 0) {
            Log.e("PopupMenuRuleExecutor", "barrier left < 0 !!");
            rect.left = 0;
        }
        if (rect.top < 0) {
            Log.e("PopupMenuRuleExecutor", "barrier top < 0 !!");
            rect.top = 0;
        }
        if (rect.right < 0) {
            Log.e("PopupMenuRuleExecutor", "barrier right < 0 !!");
            rect.right = 0;
        }
        if (rect.bottom < 0) {
            Log.e("PopupMenuRuleExecutor", "barrier bottom < 0 !!");
            rect.bottom = 0;
        }
    }

    @Override // com.oplus.aiunit.vision.k27
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public k27<pre, mre> a(pre preVar, mre mreVar) {
        if (preVar instanceof lre) {
            this.a.a((lre) preVar, mreVar);
            return this;
        }
        if (preVar instanceof kre) {
            this.b.a((kre) preVar, mreVar);
        }
        return this;
    }

    public final Rect i(Rect rect, Rect rect2) {
        return new Rect(rect.left - rect2.left, rect.top - rect2.top, rect.right + rect2.right, rect.bottom + rect2.bottom);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(kre kreVar, mre mreVar) {
        Rect rectI = i(kreVar.getDisplayFrame(), kreVar.getOutsets());
        int barrierDirection = kreVar.getBarrierDirection();
        if (barrierDirection == -1) {
            this.c.append("#BARRIER_GONE:");
        } else if (barrierDirection == 0) {
            this.c.append("#BARRIER_FROM_LEFT:");
        } else if (barrierDirection == 1) {
            this.c.append("#BARRIER_FROM_TOP:");
        } else if (barrierDirection == 2) {
            this.c.append("#BARRIER_FROM_RIGHT:");
        } else if (barrierDirection == 3) {
            this.c.append("#BARRIER_FROM_BOTTOM:");
        } else if (barrierDirection == 4) {
            this.c.append("#BARRIER_WINDOW:");
        }
        this.c.append("old domain window barrier:");
        this.c.append(mreVar.i);
        this.c.append(" barrier:");
        this.c.append(rectI);
        this.c.append(" domain window:");
        this.c.append(mreVar.a);
        this.c.append(" rule: ");
        this.c.append(kreVar);
        if (kreVar instanceof View) {
            this.c.append(" parent: ");
            this.c.append(((View) kreVar).getParent());
        }
        this.c.append("\n");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(kre kreVar, mre mreVar) {
        if (this.c == null) {
            this.c = new StringBuilder();
        }
        int type = kreVar.getType();
        if (type == 0) {
            this.c.append("#TYPE_WINDOW: display frame: ");
            this.c.append(kreVar.getDisplayFrame());
            this.c.append(" rule: ");
            this.c.append(kreVar);
            if (kreVar instanceof View) {
                this.c.append(" parent: ");
                this.c.append(((View) kreVar).getParent());
            }
            this.c.append("\n");
            return;
        }
        if (type == 1) {
            this.c.append("#TYPE_ANCHOR: display frame: ");
            this.c.append(kreVar.getDisplayFrame());
            this.c.append(" outsets: ");
            this.c.append(kreVar.getOutsets());
            this.c.append(" rule: ");
            this.c.append(kreVar);
            if (kreVar instanceof View) {
                this.c.append(" parent: ");
                this.c.append(((View) kreVar).getParent());
            }
            this.c.append("\n");
            return;
        }
        if (type == 2) {
            j(kreVar, mreVar);
            return;
        }
        if (type != 3) {
            return;
        }
        this.c.append("#TYPE_SUBMENU_ANCHOR: display frame: ");
        this.c.append(kreVar.getDisplayFrame());
        this.c.append(" rule: ");
        this.c.append(kreVar);
        if (kreVar instanceof View) {
            this.c.append(" parent: ");
            this.c.append(((View) kreVar).getParent());
        }
        this.c.append("\n");
    }
}
