package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.health.storemodel.DataModel;
import com.heytap.health.health.storemodel.viewmodel.StoreViewModel;

/* loaded from: classes10.dex */
public abstract class xfl extends ye1 {
    public BaseFragment e;
    public FragmentActivity f;
    public StoreViewModel g;
    public final String d = "StoreRealize";
    public Observer<yfl> h = new Observer() { // from class: com.oplus.aiunit.vision.wfl
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            this.i.j((yfl) obj);
        }
    };

    public xfl() {
    }

    public boolean d(long j) {
        return j == Long.MIN_VALUE;
    }

    public <T extends StoreViewModel> void e(T t) {
        if (this.a == DataModel.NOW) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.c = jCurrentTimeMillis;
            b(new yfl(jCurrentTimeMillis, null));
        } else if (t != null) {
            g(t);
        } else {
            f2b.g("StoreRealize", "BaseStoreCard fetchLastDataTime viewModel is null");
            b(new yfl(this.c, null));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends StoreViewModel> void f(@NonNull Class<T> cls) {
        if (this.a == DataModel.NOW) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.c = jCurrentTimeMillis;
            b(new yfl(jCurrentTimeMillis, null));
            return;
        }
        h(cls);
        StoreViewModel storeViewModel = this.g;
        if (storeViewModel != null) {
            g(storeViewModel);
        } else {
            f2b.g("StoreRealize", "BaseStoreCard fetchLastDataTime viewModel is null");
            b(new yfl(this.c, null));
        }
    }

    public <T extends StoreViewModel> void g(@NonNull T t) {
        if (this.e != null) {
            t.o(t).observe(this.e, this.h);
        }
        if (this.f != null) {
            t.o(t).observe(this.f, this.h);
        }
    }

    public <T extends StoreViewModel> void h(@NonNull Class<T> cls) {
        if (this.e != null) {
            this.g = (StoreViewModel) new ViewModelProvider(this.e).get(cls);
        }
        if (this.f != null) {
            this.g = (StoreViewModel) new ViewModelProvider(this.f).get(cls);
        }
        if (this.g == null) {
            throw new IllegalArgumentException("StoreRealizemViewModel is null");
        }
    }

    public boolean i() {
        if (d(this.c) || this.a == DataModel.NOW) {
            return true;
        }
        return op9.b(this.c, System.currentTimeMillis());
    }

    public final /* synthetic */ void j(yfl yflVar) {
        this.c = yflVar.a();
        b(yflVar);
    }

    public xfl k(DataModel dataModel) {
        if (this.b) {
            this.a = DataModel.LAST;
            return this;
        }
        this.a = dataModel;
        return this;
    }

    public xfl(@NonNull BaseFragment baseFragment) {
        this.e = baseFragment;
        a();
    }

    public xfl(@NonNull FragmentActivity fragmentActivity) {
        this.f = fragmentActivity;
        a();
    }
}
