package com.heytap.health.main.viewmodel;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.main.viewmodel.a;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.tx5;
import com.oplus.aiunit.vision.y12;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0005*\u0001\u001a\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/main/viewmodel/EcgCardViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/oplus/aiunit/vision/tx5;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "onCleared", "()V", "", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "list", "q", "(Ljava/util/List;)V", "Landroidx/lifecycle/MutableLiveData;", "Lcom/heytap/health/main/viewmodel/a;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/lifecycle/MutableLiveData;", "liveData", "Landroidx/lifecycle/LiveData;", "j", "Landroidx/lifecycle/LiveData;", "o", "()Landroidx/lifecycle/LiveData;", "uiAction", "com/heytap/health/main/viewmodel/EcgCardViewModel$ecgBroadCastReceiver$1", "k", "Lcom/heytap/health/main/viewmodel/EcgCardViewModel$ecgBroadCastReceiver$1;", "ecgBroadCastReceiver", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class EcgCardViewModel extends AndroidViewModel implements tx5 {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<a> liveData;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final LiveData<a> uiAction;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final EcgCardViewModel$ecgBroadCastReceiver$1 ecgBroadCastReceiver;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.content.BroadcastReceiver, com.heytap.health.main.viewmodel.EcgCardViewModel$ecgBroadCastReceiver$1] */
    public EcgCardViewModel(@NotNull Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        MutableLiveData<a> mutableLiveData = new MutableLiveData<>();
        this.liveData = mutableLiveData;
        this.uiAction = mutableLiveData;
        ?? r4 = new BroadcastReceiver() { // from class: com.heytap.health.main.viewmodel.EcgCardViewModel$ecgBroadCastReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(intent, "intent");
                this.a.liveData.postValue(new a.EcgBroadCast(intent));
            }
        };
        this.ecgBroadCastReceiver = r4;
        y12.a(getApplication(), r4, new IntentFilter("com.heytap.health.action_sync_ecg_record_data"));
        lo4.managerApi.e(this);
    }

    @NotNull
    public final LiveData<a> o() {
        return this.uiAction;
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        lo4.managerApi.t(this);
        y12.c(getApplication(), this.ecgBroadCastReceiver);
    }

    @Override // com.oplus.aiunit.vision.tx5
    public void q(@NotNull List<? extends UserDeviceInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.liveData.postValue(new a.EcgDeviceInfo(list));
    }
}
