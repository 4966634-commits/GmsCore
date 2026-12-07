package com.heytap.health.device.ota.viewmodel;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.device.ota.bean.OTAStatus;
import com.heytap.health.device.ota.bean.OTAVersion;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.o6d;
import com.oplus.aiunit.vision.z5d;

/* loaded from: classes10.dex */
public class OTADownloadViewModel extends BaseViewModel {
    public final z5d j;

    public static class OTADownloadViewModelFactory implements ViewModelProvider.Factory {
        public final String a;
        public final String b;

        public OTADownloadViewModelFactory(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        @NonNull
        public <T extends ViewModel> T create(@NonNull Class<T> cls) {
            return new OTADownloadViewModel(this.a, this.b);
        }
    }

    public OTADownloadViewModel(String str, String str2) {
        this.j = z5d.v(str, str2);
    }

    public LiveData<String> o() {
        return this.j.s();
    }

    @Override // com.heytap.health.base.base.BaseViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        this.j.C();
        super.onCleared();
    }

    @Nullable
    public DMProto$ConnectDeviceInfo p() {
        return this.j.t();
    }

    public LiveData<OTAStatus> r() {
        return this.j.u();
    }

    public LiveData<Boolean> s() {
        return this.j.w();
    }

    public LiveData<o6d> t() {
        return this.j.x();
    }

    public LiveData<OTAVersion> u() {
        return this.j.y();
    }

    public LiveData<OTAStatus> v() {
        return this.j.z();
    }

    public void w() {
        this.j.L();
    }

    public void x() {
        this.j.M();
    }
}
