package com.heytap.health.watchpair.watchconnect.pair.pair;

import android.app.Application;
import android.text.TextUtils;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.bluetooth.MixBluetoothScannerImpl;
import com.heytap.health.devicemanager.bluetooth.b;
import com.heytap.health.devicemanager.lock.LocKDMHashSet;
import com.heytap.health.watchpair.watchconnect.pair.pair.DeviceListViewModel;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.es5;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.k6e;
import com.oplus.aiunit.vision.zph;
import com.oplus.aiunit.vision.zw1;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001AB\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\n¢\u0006\u0004\b\u0010\u0010\rJ\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0015\u0010\u0013J\u0019\u0010\u0018\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u0013J\u000f\u0010\u001b\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001b\u0010\u0013J\r\u0010\u001c\u001a\u00020\u0011¢\u0006\u0004\b\u001c\u0010\u0013J\u000f\u0010\u001d\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u0013J\u0017\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001f\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8\u0002X\u0082D¢\u0006\u0006\n\u0004\b%\u0010&R\u0017\u0010+\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b(\u0010&\u001a\u0004\b)\u0010*R\u0017\u0010.\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b,\u0010&\u001a\u0004\b-\u0010*R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u000f058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000f098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010:R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u000b0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010=R \u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010=¨\u0006B"}, d2 = {"Lcom/heytap/health/watchpair/watchconnect/pair/pair/DeviceListViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/oplus/aiunit/vision/zph;", "Ljava/lang/Runnable;", "Landroid/app/Application;", "context", "Landroidx/lifecycle/SavedStateHandle;", "handle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "Landroidx/lifecycle/LiveData;", "Lcom/heytap/health/watchpair/watchconnect/pair/pair/DeviceListViewModel$ViewState;", "u", "()Landroidx/lifecycle/LiveData;", "", "Lcom/oplus/aiunit/vision/k6e;", "r", "", "x", "()V", "y", "onCleared", "Lcom/oplus/aiunit/vision/zw1;", "bluetoothDevice", "f", "(Lcom/oplus/aiunit/vision/zw1;)V", "g", "run", TtmlNode.TAG_P, "o", "deviceWrapper", "w", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/app/Application;", "getContext", "()Landroid/app/Application;", "", "j", "Ljava/lang/String;", "TAG", "k", CmcdData.STREAMING_FORMAT_SS, "()Ljava/lang/String;", "deviceModel", CmcdData.STREAM_TYPE_LIVE, "getDevicePrefixName", "devicePrefixName", "Lcom/heytap/health/devicemanager/bluetooth/MixBluetoothScannerImpl;", CmcdData.OBJECT_TYPE_MANIFEST, "Lkotlin/Lazy;", "t", "()Lcom/heytap/health/devicemanager/bluetooth/MixBluetoothScannerImpl;", "mBluetoothScanner", "Lcom/heytap/health/devicemanager/lock/LocKDMHashSet;", "n", "Lcom/heytap/health/devicemanager/lock/LocKDMHashSet;", "mDeviceList", "", "Ljava/util/Set;", "mTempDeviceList", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/MutableLiveData;", "viewStateLiveData", "q", "deviceListLiveData", "ViewState", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceListViewModel.kt\ncom/heytap/health/watchpair/watchconnect/pair/pair/DeviceListViewModel\n+ 2 LockUtils.kt\ncom/heytap/health/devicemanager/lock/LockUtilsKt\n*L\n1#1,158:1\n17#2,9:159\n28#2,9:168\n17#2,9:177\n17#2,9:186\n*S KotlinDebug\n*F\n+ 1 DeviceListViewModel.kt\ncom/heytap/health/watchpair/watchconnect/pair/pair/DeviceListViewModel\n*L\n73#1:159,9\n84#1:168,9\n144#1:177,9\n151#1:186,9\n*E\n"})
/* loaded from: classes2.dex */
public final class DeviceListViewModel extends AndroidViewModel implements zph, Runnable {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Application context;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final String deviceModel;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final String devicePrefixName;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy mBluetoothScanner;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final LocKDMHashSet<k6e> mDeviceList;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Set<k6e> mTempDeviceList;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<ViewState> viewStateLiveData;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Set<k6e>> deviceListLiveData;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/heytap/health/watchpair/watchconnect/pair/pair/DeviceListViewModel$ViewState;", "", "<init>", "(Ljava/lang/String;I)V", "EMPTY", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ViewState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ViewState[] $VALUES;
        public static final ViewState EMPTY = new ViewState("EMPTY", 0);

        private static final /* synthetic */ ViewState[] $values() {
            return new ViewState[]{EMPTY};
        }

        static {
            ViewState[] viewStateArr$values = $values();
            $VALUES = viewStateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(viewStateArr$values);
        }

        private ViewState(String str, int i) {
        }

        @NotNull
        public static EnumEntries<ViewState> getEntries() {
            return $ENTRIES;
        }

        public static ViewState valueOf(String str) {
            return (ViewState) Enum.valueOf(ViewState.class, str);
        }

        public static ViewState[] values() {
            return (ViewState[]) $VALUES.clone();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceListViewModel(@NotNull Application context, @NotNull SavedStateHandle handle) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handle, "handle");
        this.context = context;
        this.TAG = "DeviceListViewModel";
        String str = (String) handle.get("device_model");
        this.deviceModel = str == null ? "" : str;
        String str2 = (String) handle.get("DEVICE_PREFIXNAME");
        this.devicePrefixName = str2 != null ? str2 : "";
        this.mBluetoothScanner = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ny5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeviceListViewModel.v(this.i);
            }
        });
        this.mDeviceList = new LocKDMHashSet<>();
        this.mTempDeviceList = new LinkedHashSet();
        this.viewStateLiveData = new MutableLiveData<>();
        this.deviceListLiveData = new MutableLiveData<>();
    }

    public static final MixBluetoothScannerImpl v(DeviceListViewModel deviceListViewModel) {
        MixBluetoothScannerImpl mixBluetoothScannerImpl = new MixBluetoothScannerImpl(deviceListViewModel.context);
        mixBluetoothScannerImpl.s(new b());
        return mixBluetoothScannerImpl;
    }

    @Override // com.oplus.aiunit.vision.zph
    public void f(@Nullable zw1 bluetoothDevice) {
        gp4.a(this.TAG, "onScanDevice " + bluetoothDevice);
        if (bluetoothDevice != null) {
            w(bluetoothDevice);
        }
    }

    @Override // com.oplus.aiunit.vision.zph
    public void g() {
        gp4.d(this.TAG, "onScanFinished");
    }

    public final void o() {
        LocKDMHashSet<k6e> locKDMHashSet = this.mDeviceList;
        try {
            locKDMHashSet.readLock();
            if (this.mDeviceList.isEmpty() && this.mTempDeviceList.isEmpty()) {
                this.viewStateLiveData.postValue(ViewState.EMPTY);
            } else {
                this.mDeviceList.addAll(this.mTempDeviceList);
                this.deviceListLiveData.postValue(this.mDeviceList);
            }
            Unit unit = Unit.INSTANCE;
            locKDMHashSet.readUnLock();
        } catch (Throwable th) {
            locKDMHashSet.readUnLock();
            throw th;
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        y();
        t().r();
        t().a(this);
        t().destroy();
    }

    public final void p() {
        LocKDMHashSet<k6e> locKDMHashSet = this.mDeviceList;
        try {
            locKDMHashSet.writeLock();
            this.mTempDeviceList.addAll(this.mDeviceList);
            ThreadUtils.doInUiThread(this, 1000L);
            this.mDeviceList.clear();
            Unit unit = Unit.INSTANCE;
        } finally {
            locKDMHashSet.writeUnLock();
        }
    }

    @NotNull
    public final LiveData<Set<k6e>> r() {
        return this.deviceListLiveData;
    }

    @Override // java.lang.Runnable
    public void run() {
        LocKDMHashSet<k6e> locKDMHashSet = this.mDeviceList;
        try {
            locKDMHashSet.writeLock();
            this.mDeviceList.addAll(this.mTempDeviceList);
            this.deviceListLiveData.postValue(this.mDeviceList);
            Unit unit = Unit.INSTANCE;
        } finally {
            locKDMHashSet.writeUnLock();
        }
    }

    @NotNull
    /* renamed from: s, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final MixBluetoothScannerImpl t() {
        return (MixBluetoothScannerImpl) this.mBluetoothScanner.getValue();
    }

    @NotNull
    public final LiveData<ViewState> u() {
        return this.viewStateLiveData;
    }

    public final void w(zw1 deviceWrapper) {
        String strB = deviceWrapper.b();
        String strA = deviceWrapper.a();
        k6e k6eVar = new k6e(deviceWrapper.c());
        k6eVar.e(strA);
        es5.DeviceParams.Companion companion = es5.DeviceParams.INSTANCE;
        Pattern patternC = es5.DeviceParams.Companion.c(companion, this.devicePrefixName, false, 2, null);
        if (!TextUtils.isEmpty(strB) && !this.mDeviceList.contains(k6eVar)) {
            Intrinsics.checkNotNull(strB);
            if (companion.d(patternC, strB)) {
                k6eVar.f(strB);
                k6eVar.g(deviceWrapper.e());
                this.mDeviceList.add(k6eVar);
                gp4.d(this.TAG, "current device name is " + k6eVar.b());
                this.deviceListLiveData.postValue(this.mDeviceList);
                return;
            }
        }
        gp4.b(this.TAG, "filter contains name:" + strB + "   mac:" + d7b.a(strA) + " devicePrefixName:" + this.devicePrefixName);
    }

    public final void x() {
        t().f(this);
        gp4.d(this.TAG, "Enter startRefresh");
        if (!t().t()) {
            o();
            return;
        }
        LocKDMHashSet<k6e> locKDMHashSet = this.mDeviceList;
        try {
            locKDMHashSet.writeLock();
            this.mTempDeviceList.addAll(this.mDeviceList);
            ThreadUtils.doInUiThread(this, 1000L);
            this.mDeviceList.clear();
            Unit unit = Unit.INSTANCE;
        } finally {
            locKDMHashSet.writeUnLock();
        }
    }

    public final void y() {
        t().b();
    }
}
