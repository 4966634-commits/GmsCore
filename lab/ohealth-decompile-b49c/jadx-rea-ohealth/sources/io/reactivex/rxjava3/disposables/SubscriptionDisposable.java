package io.reactivex.rxjava3.disposables;

import com.oplus.aiunit.vision.ktl;

/* loaded from: classes12.dex */
final class SubscriptionDisposable extends ReferenceDisposable<ktl> {
    private static final long serialVersionUID = -707001650852963139L;

    public SubscriptionDisposable(ktl ktlVar) {
        super(ktlVar);
    }

    @Override // io.reactivex.rxjava3.disposables.ReferenceDisposable
    public void onDisposed(ktl ktlVar) {
        ktlVar.cancel();
    }
}
