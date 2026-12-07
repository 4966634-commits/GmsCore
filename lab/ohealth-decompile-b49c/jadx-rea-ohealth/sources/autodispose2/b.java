package autodispose2;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.dl3;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.udd;
import com.oplus.aiunit.vision.wdd;

/* loaded from: classes9.dex */
public final class b<T> extends ocd<T> implements wdd<T> {
    public final udd<T> i;
    public final dl3 j;

    public b(udd<T> uddVar, dl3 dl3Var) {
        this.i = uddVar;
        this.j = dl3Var;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        this.i.subscribe(new AutoDisposingObserverImpl(this.j, bedVar));
    }
}
