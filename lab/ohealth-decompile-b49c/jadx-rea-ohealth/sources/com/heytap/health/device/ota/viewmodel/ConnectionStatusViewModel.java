package com.heytap.health.device.ota.viewmodel;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.heytap.health.base.base.BaseViewModel;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes10.dex */
public class ConnectionStatusViewModel extends BaseViewModel {
    public static volatile b n;
    public final String k;
    public final String l;
    public final MutableLiveData<String> j = new MutableLiveData<>();
    public final up4.a m = new a();

    public static class ConnectionStatusViewModelFactory implements ViewModelProvider.Factory {
        public final String a;
        public final String b;

        public ConnectionStatusViewModelFactory(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        @NonNull
        public <T extends ViewModel> T create(@NonNull Class<T> cls) {
            return new ConnectionStatusViewModel(this.a, this.b);
        }
    }

    public class a implements up4.a {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public void onPeerConnected(@NotNull Node node) {
            ConnectionStatusViewModel.this.z();
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public void onPeerDisconnected(@NonNull Node node) {
            if (node.isStubModule() && TextUtils.equals(ConnectionStatusViewModel.this.l, node.getNodeId())) {
                ConnectionStatusViewModel.this.x("status_disconnection_mode");
            } else if (TextUtils.equals(ConnectionStatusViewModel.this.k, node.getNodeId())) {
                ConnectionStatusViewModel.this.x("status_disconnection_mode");
            }
        }
    }

    public interface b {
        String a(String str);
    }

    public ConnectionStatusViewModel(String str, String str2) {
        this.k = str;
        this.l = str2;
        v();
    }

    private void v() {
        lo4.devicePrimary.nodeApi.h(this.m);
        z();
    }

    public static void y(b bVar) {
        n = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        ocd.d0(Boolean.TRUE).D0(pz8.a()).d(new a04() { // from class: com.oplus.aiunit.vision.ty3
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.w((Boolean) obj);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        lo4.devicePrimary.nodeApi.e(this.m);
        super.onCleared();
    }

    public LiveData<String> u() {
        return this.j;
    }

    public final /* synthetic */ void w(Boolean bool) throws Throwable {
        b bVar = n;
        if (bVar != null) {
            String strA = bVar.a(this.k);
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            x(strA);
        }
    }

    public final void x(String str) {
        f2b.o("ConnectionStatusViewModel", "[postStateValue] --> " + str);
        String value = this.j.getValue();
        if (value == null) {
            this.j.postValue(str);
        } else {
            if (TextUtils.equals(str, value)) {
                return;
            }
            this.j.postValue(str);
        }
    }
}
