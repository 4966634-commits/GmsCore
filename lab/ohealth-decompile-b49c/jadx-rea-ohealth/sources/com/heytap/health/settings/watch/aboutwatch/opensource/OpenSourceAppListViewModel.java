package com.heytap.health.settings.watch.aboutwatch.opensource;

import android.os.Handler;
import android.os.Looper;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watchlicenses.LicenseKey;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.protocol.dm.DMProto$OpenSourceAppInfo;
import com.heytap.health.protocol.dm.DMProto$OpenSourceAppListInfo;
import com.heytap.health.settings.watch.aboutwatch.opensource.OpenSourceAppListViewModel;
import com.oplus.aiunit.vision.OpenSourceBean;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gz0;
import com.oplus.aiunit.vision.jjc;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u001b\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\"\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/heytap/health/settings/watch/aboutwatch/opensource/OpenSourceAppListViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "timeout", "", "u", "(I)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/oplus/aiunit/vision/bmd;", "y", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/google/android/libraries/wear/companion/watch/Watch;", "watch", "z", "(Lcom/google/android/libraries/wear/companion/watch/Watch;)V", "", "isSupportGoogle", "w", "(Z)V", "", "j", "Ljava/lang/String;", "TAG", "k", "Landroidx/lifecycle/MutableLiveData;", "appListLiveData", "", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/List;", "appOpenSourceBeanList", "Landroid/os/Handler;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/os/Handler;", "timeoutHandler", "n", "I", "WAIT_GOOGLE_TIME", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class OpenSourceAppListViewModel extends BaseViewModel {

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public Handler timeoutHandler;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "OpenSourceListViewModel";

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<OpenSourceBean>> appListLiveData = new MutableLiveData<>();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final List<OpenSourceBean> appOpenSourceBeanList = new ArrayList();

    /* renamed from: n, reason: from kotlin metadata */
    public final int WAIT_GOOGLE_TIME = AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH;

    /* JADX INFO: Access modifiers changed from: private */
    public final void A() {
        Handler handler = this.timeoutHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    private final void u(int timeout) {
        if (this.timeoutHandler == null) {
            this.timeoutHandler = new Handler(Looper.getMainLooper());
        }
        Handler handler = this.timeoutHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        Handler handler2 = this.timeoutHandler;
        if (handler2 != null) {
            handler2.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.zld
                @Override // java.lang.Runnable
                public final void run() {
                    OpenSourceAppListViewModel.v(this.i);
                }
            }, timeout);
        }
    }

    public static final void v(OpenSourceAppListViewModel openSourceAppListViewModel) {
        openSourceAppListViewModel.w(false);
        f2b.g(openSourceAppListViewModel.TAG, "get app licenseKeys form google time out");
    }

    public static final void x(OpenSourceAppListViewModel openSourceAppListViewModel, boolean z, jjc.a msgCallback) throws InvalidProtocolBufferException {
        Intrinsics.checkNotNullParameter(msgCallback, "msgCallback");
        if (!msgCallback.e()) {
            openSourceAppListViewModel.appListLiveData.postValue(null);
            f2b.o(openSourceAppListViewModel.TAG, "get watch app list open source msg fail, error=" + msgCallback.a());
            return;
        }
        DMProto$OpenSourceAppListInfo from = DMProto$OpenSourceAppListInfo.parseFrom(msgCallback.d().getData());
        Intrinsics.checkNotNullExpressionValue(from, "parseFrom(...)");
        int dataCount = from.getDataCount();
        f2b.o(openSourceAppListViewModel.TAG, "notifyMessageReceived, count:" + dataCount);
        for (int i = 0; i < dataCount; i++) {
            DMProto$OpenSourceAppInfo data = from.getData(i);
            f2b.c(openSourceAppListViewModel.TAG, "reveive AppList:" + data.getName());
            String strReplace$default = StringsKt.replace$default(data.getPackage().toString(), ".", "_", false, 4, (Object) null);
            String name = data.getName();
            String str = data.getPackage();
            String version = data.getVersion();
            String str2 = data.getPackage();
            Intrinsics.checkNotNullExpressionValue(str2, "getPackage(...)");
            openSourceAppListViewModel.appOpenSourceBeanList.add(new OpenSourceBean(name, str, version, new LicenseKey(str2), strReplace$default));
        }
        if (z) {
            openSourceAppListViewModel.appOpenSourceBeanList.add(new OpenSourceBean(null, null, null, new LicenseKey("System License"), null, 23, null));
        }
        openSourceAppListViewModel.appListLiveData.postValue(openSourceAppListViewModel.appOpenSourceBeanList);
    }

    public final void w(final boolean isSupportGoogle) {
        gz0.s().L(new MessageEvent(1, 118, null), AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH, new jjc() { // from class: com.oplus.aiunit.vision.amd
            @Override // com.oplus.aiunit.vision.jjc
            public final void e(jjc.a aVar) throws InvalidProtocolBufferException {
                OpenSourceAppListViewModel.x(this.i, isSupportGoogle, aVar);
            }
        });
    }

    @NotNull
    public final MutableLiveData<List<OpenSourceBean>> y() {
        return this.appListLiveData;
    }

    public final void z(@NotNull Watch watch) {
        Intrinsics.checkNotNullParameter(watch, "watch");
        u(this.WAIT_GOOGLE_TIME);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new OpenSourceAppListViewModel$getGoogleApplist$1(watch, this, null), 3, null);
    }
}
