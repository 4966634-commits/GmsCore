package com.heytap.health.base.base;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import com.oplus.aiunit.vision.kq3;
import io.reactivex.rxjava3.disposables.a;
import java.util.Objects;

/* loaded from: classes8.dex */
public abstract class BaseViewModel extends ViewModel {
    public kq3 i;

    public void n(@NonNull a aVar) {
        Objects.requireNonNull(aVar, "disposable is null");
        if (this.i == null) {
            this.i = new kq3();
        }
        this.i.a(aVar);
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        kq3 kq3Var = this.i;
        if (kq3Var != null) {
            kq3Var.dispose();
            this.i = null;
        }
        super.onCleared();
    }
}
