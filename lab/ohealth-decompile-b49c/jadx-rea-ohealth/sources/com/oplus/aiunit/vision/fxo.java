package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.heytap.health.watch0.watchface.business.online.local.LocalWatchFaceManager;
import com.heytap.health.watch0.watchface.datamanager.rswatch.bean.DialTypeBean;
import java.util.List;

/* loaded from: classes2.dex */
public class fxo extends owo {

    public class a implements eli<List<DialTypeBean>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(@NonNull List<DialTypeBean> list) {
            if (list == null || list.size() <= 0) {
                hnp.b("WatchFaceOnlinePresenter", "[requestRsWatchFaceCategory] --> error=dialTypes null");
                return;
            }
            pwo pwoVar = (pwo) fxo.this.i();
            if (pwoVar != null) {
                pwoVar.Q0(1, list);
            } else {
                hnp.b("WatchFaceOnlinePresenter", "[requestRsWatchFaceCategory] --> error=view is null");
            }
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(@NonNull Throwable th) {
            hnp.b("WatchFaceOnlinePresenter", "[requestRsWatchFaceCategory] onFailure " + th.toString());
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(@NonNull io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    @Override // com.oplus.aiunit.vision.qg1
    public void j(Intent intent) {
    }

    @Override // com.oplus.aiunit.vision.qg1
    public void k(Bundle bundle) {
        r();
    }

    public final void r() {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.exo
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) {
                vkiVar.onSuccess(LocalWatchFaceManager.e().c());
            }
        }).y(mqh.d()).t(oc0.b()).a(new a());
    }
}
