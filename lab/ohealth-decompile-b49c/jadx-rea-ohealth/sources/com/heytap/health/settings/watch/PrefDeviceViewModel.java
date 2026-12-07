package com.heytap.health.settings.watch;

import android.util.ArraySet;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.settings.watch.PrefDeviceViewModel;
import com.oplus.aiunit.vision.DeviceSettingUIState;
import com.oplus.aiunit.vision.d26;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJD\u0010\u000f\u001a\u00020\u000e*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\t2#\u0010\r\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\u000b¢\u0006\u0002\b\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001f\u001a\u00020\u000e2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010$\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u001dH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H&¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020&H&¢\u0006\u0004\b)\u0010(J\u0017\u0010,\u001a\u00028\u00002\u0006\u0010+\u001a\u00020*H&¢\u0006\u0004\b,\u0010-J\u0013\u0010.\u001a\u00020**\u00028\u0000H&¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u000eH\u0014¢\u0006\u0004\b0\u0010\u0012J\u000f\u00101\u001a\u00020\u000eH\u0002¢\u0006\u0004\b1\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R'\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R#\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n098\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/heytap/health/settings/watch/PrefDeviceViewModel;", "PB", "Landroidx/lifecycle/ViewModel;", "Lcom/oplus/aiunit/vision/jp4$a;", "Lcom/oplus/aiunit/vision/up4$b;", "Landroidx/lifecycle/SavedStateHandle;", "stateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "Landroidx/lifecycle/MutableLiveData;", "Lcom/oplus/aiunit/vision/w36;", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "change", "", "L", "(Landroidx/lifecycle/MutableLiveData;Lkotlin/jvm/functions/Function1;)V", UserInfo.SEX_FEMALE, "()V", "data", "G", "(Ljava/lang/Object;)V", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Landroid/util/ArraySet;", "Lcom/oplus/aiunit/vision/mvc;", "interests", "getInterestingStatus", "(Landroid/util/ArraySet;)V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "nodeStatus", "J", "(Lcom/oplus/wearable/linkservice/sdk/Node;Lcom/oplus/aiunit/vision/mvc;)V", "", "I", "()I", "x", "", "byteArray", ExifInterface.LONGITUDE_EAST, "([B)Ljava/lang/Object;", "K", "(Ljava/lang/Object;)[B", "onCleared", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/lifecycle/SavedStateHandle;", "j", "Lkotlin/Lazy;", "z", "()Landroidx/lifecycle/MutableLiveData;", "_uiLiveData", "Landroidx/lifecycle/LiveData;", "k", "Landroidx/lifecycle/LiveData;", "y", "()Landroidx/lifecycle/LiveData;", "uiState", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseSettingActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseSettingActivity.kt\ncom/heytap/health/settings/watch/PrefDeviceViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,162:1\n1#2:163\n*E\n"})
/* loaded from: classes11.dex */
public abstract class PrefDeviceViewModel<PB> extends ViewModel implements jp4.a, up4.b {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final SavedStateHandle stateHandle;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy _uiLiveData;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final LiveData<DeviceSettingUIState<PB>> uiState;

    public PrefDeviceViewModel(@NotNull SavedStateHandle stateHandle) {
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
        this.stateHandle = stateHandle;
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.yse
            @Override // java.lang.Runnable
            public final void run() {
                PrefDeviceViewModel.v(this.i);
            }
        });
        this._uiLiveData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.zse
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PrefDeviceViewModel.w(this.i);
            }
        });
        this.uiState = z();
    }

    public static final DeviceSettingUIState B(DeviceSettingUIState update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return DeviceSettingUIState.b(update, false, null, 2, null);
    }

    public static final DeviceSettingUIState C(Object obj, DeviceSettingUIState update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return update.a(true, obj);
    }

    public static final DeviceSettingUIState D(DeviceSettingUIState update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return DeviceSettingUIState.b(update, false, null, 2, null);
    }

    public static final DeviceSettingUIState H(Object obj, DeviceSettingUIState update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return DeviceSettingUIState.b(update, false, obj, 1, null);
    }

    private final void L(final MutableLiveData<DeviceSettingUIState<PB>> mutableLiveData, final Function1<? super DeviceSettingUIState<PB>, DeviceSettingUIState<PB>> function1) {
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.cte
            @Override // java.lang.Runnable
            public final void run() {
                PrefDeviceViewModel.M(mutableLiveData, function1);
            }
        });
    }

    public static final void M(MutableLiveData mutableLiveData, Function1 function1) {
        T value = mutableLiveData.getValue();
        Intrinsics.checkNotNull(value);
        mutableLiveData.setValue(function1.invoke(value));
    }

    public static final void v(PrefDeviceViewModel prefDeviceViewModel) {
        prefDeviceViewModel.A();
        prefDeviceViewModel.F();
    }

    public static final MutableLiveData w(PrefDeviceViewModel prefDeviceViewModel) {
        byte[] bArr = (byte[]) prefDeviceViewModel.stateHandle.get("byteArray");
        return new MutableLiveData(new DeviceSettingUIState(true, bArr != null ? prefDeviceViewModel.E(bArr) : null));
    }

    public final void A() {
        d26 d26Var = lo4.devicePrimary;
        d26Var.messageApi.e(I(), x(), this);
        d26Var.nodeApi.b(this);
        if (lo4.managerApi.isCurrentConnected()) {
            return;
        }
        L(z(), new Function1() { // from class: com.oplus.aiunit.vision.ate
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PrefDeviceViewModel.B((DeviceSettingUIState) obj);
            }
        });
    }

    public abstract PB E(@NotNull byte[] byteArray);

    public abstract void F();

    public void G(@Nullable final PB data) {
        L(z(), new Function1() { // from class: com.oplus.aiunit.vision.bte
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PrefDeviceViewModel.H(data, (DeviceSettingUIState) obj);
            }
        });
        f2b.o("PrefDeviceViewModel", "sendMessage -> " + data);
        lo4.devicePrimary.messageApi.b(new MessageEvent(I(), x(), data != null ? K(data) : null));
    }

    public abstract int I();

    @Override // com.oplus.aiunit.vision.up4.b
    public void J(@NotNull Node node, @NotNull mvc nodeStatus) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(nodeStatus, "nodeStatus");
        if (Intrinsics.areEqual(nodeStatus, mvc.e.e)) {
            F();
        } else {
            L(z(), new Function1() { // from class: com.oplus.aiunit.vision.dte
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PrefDeviceViewModel.D((DeviceSettingUIState) obj);
                }
            });
        }
    }

    @NotNull
    public abstract byte[] K(PB pb);

    @Override // com.oplus.aiunit.vision.up4.b
    public void getInterestingStatus(@NotNull ArraySet<mvc> interests) {
        Intrinsics.checkNotNullParameter(interests, "interests");
        interests.add(mvc.f.e);
        interests.add(mvc.e.e);
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        lo4.devicePrimary.messageApi.r(I(), x(), this);
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(@NotNull String mac, @NotNull MessageEvent event) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        byte[] data = event.getData();
        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
        final PB pbE = E(data);
        L(z(), new Function1() { // from class: com.oplus.aiunit.vision.ete
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PrefDeviceViewModel.C(pbE, (DeviceSettingUIState) obj);
            }
        });
        f2b.o("PrefDeviceViewModel", "onMessageReceived -> " + pbE);
    }

    public abstract int x();

    @NotNull
    public final LiveData<DeviceSettingUIState<PB>> y() {
        return this.uiState;
    }

    public final MutableLiveData<DeviceSettingUIState<PB>> z() {
        return (MutableLiveData) this._uiLiveData.getValue();
    }
}
