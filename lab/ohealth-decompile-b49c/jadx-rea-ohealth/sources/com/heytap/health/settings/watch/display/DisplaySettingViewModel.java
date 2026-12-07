package com.heytap.health.settings.watch.display;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.protocol.dm.DMProto$AodSetting;
import com.oplus.aiunit.vision.b36;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u00013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0010\u0010\u0004J\u001f\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u001f\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u000fJ\u0019\u0010\u0019\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\fJ\u0017\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001e\u001a\n \u001d*\u0004\u0018\u00010\n0\n*\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010 \u001a\u00020\u001c*\u00020\nH\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b%\u0010#R\u0014\u0010(\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b'\u0010#R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020/0)8\u0006¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b1\u0010-¨\u00064"}, d2 = {"Lcom/heytap/health/settings/watch/display/DisplaySettingViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "Lcom/oplus/aiunit/vision/jp4$a;", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "", "y", "(Ljava/lang/String;)V", "Lcom/heytap/health/protocol/dm/DMProto$AodSetting;", "z", "(Ljava/lang/String;)Lcom/heytap/health/protocol/dm/DMProto$AodSetting;", "setting", "t", "(Ljava/lang/String;Lcom/heytap/health/protocol/dm/DMProto$AodSetting;)V", "onCleared", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", CmcdData.STREAMING_FORMAT_SS, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "aodSetting", "B", "x", "w", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/heytap/health/settings/watch/display/DisplaySettingViewModel$AodSettingBean;", "kotlin.jvm.PlatformType", "D", "(Lcom/heytap/health/settings/watch/display/DisplaySettingViewModel$AodSettingBean;)Lcom/heytap/health/protocol/dm/DMProto$AodSetting;", "C", "(Lcom/heytap/health/protocol/dm/DMProto$AodSetting;)Lcom/heytap/health/settings/watch/display/DisplaySettingViewModel$AodSettingBean;", "j", "Ljava/lang/String;", "TAG", "k", "SP_NAME", CmcdData.STREAM_TYPE_LIVE, "SP_KEY", "Landroidx/lifecycle/MutableLiveData;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroidx/lifecycle/MutableLiveData;", "u", "()Landroidx/lifecycle/MutableLiveData;", "aodSettingLiveData", "", "n", "v", "errorCodeLiveData", "AodSettingBean", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class DisplaySettingViewModel extends BaseViewModel implements jp4.a {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "AodSetting";

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final String SP_NAME = "DisplaySetting";

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final String SP_KEY = "AodSetting";

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<DMProto$AodSetting> aodSettingLiveData = new MutableLiveData<>();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Integer> errorCodeLiveData = new MutableLiveData<>();

    @Keep
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\b\u0083\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/settings/watch/display/DisplaySettingViewModel$AodSettingBean;", "", "aodEnable", "", "timeRangeEnable", "startTime", "", "endTime", "<init>", "(ZZII)V", "getAodEnable", "()Z", "getTimeRangeEnable", "getStartTime", "()I", "getEndTime", "component1", "component2", "component3", "component4", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AodSettingBean {
        private final boolean aodEnable;
        private final int endTime;
        private final int startTime;
        private final boolean timeRangeEnable;

        public AodSettingBean(boolean z, boolean z2, int i, int i2) {
            this.aodEnable = z;
            this.timeRangeEnable = z2;
            this.startTime = i;
            this.endTime = i2;
        }

        public static /* synthetic */ AodSettingBean copy$default(AodSettingBean aodSettingBean, boolean z, boolean z2, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                z = aodSettingBean.aodEnable;
            }
            if ((i3 & 2) != 0) {
                z2 = aodSettingBean.timeRangeEnable;
            }
            if ((i3 & 4) != 0) {
                i = aodSettingBean.startTime;
            }
            if ((i3 & 8) != 0) {
                i2 = aodSettingBean.endTime;
            }
            return aodSettingBean.copy(z, z2, i, i2);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getAodEnable() {
            return this.aodEnable;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getTimeRangeEnable() {
            return this.timeRangeEnable;
        }

        /* renamed from: component3, reason: from getter */
        public final int getStartTime() {
            return this.startTime;
        }

        /* renamed from: component4, reason: from getter */
        public final int getEndTime() {
            return this.endTime;
        }

        @NotNull
        public final AodSettingBean copy(boolean aodEnable, boolean timeRangeEnable, int startTime, int endTime) {
            return new AodSettingBean(aodEnable, timeRangeEnable, startTime, endTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AodSettingBean)) {
                return false;
            }
            AodSettingBean aodSettingBean = (AodSettingBean) other;
            return this.aodEnable == aodSettingBean.aodEnable && this.timeRangeEnable == aodSettingBean.timeRangeEnable && this.startTime == aodSettingBean.startTime && this.endTime == aodSettingBean.endTime;
        }

        public final boolean getAodEnable() {
            return this.aodEnable;
        }

        public final int getEndTime() {
            return this.endTime;
        }

        public final int getStartTime() {
            return this.startTime;
        }

        public final boolean getTimeRangeEnable() {
            return this.timeRangeEnable;
        }

        public int hashCode() {
            return (((((Boolean.hashCode(this.aodEnable) * 31) + Boolean.hashCode(this.timeRangeEnable)) * 31) + Integer.hashCode(this.startTime)) * 31) + Integer.hashCode(this.endTime);
        }

        @NotNull
        public String toString() {
            return "AodSettingBean(aodEnable=" + this.aodEnable + ", timeRangeEnable=" + this.timeRangeEnable + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ")";
        }
    }

    public final void A() {
        lo4.devicePrimary.messageApi.r(1, DisplaySettingRepositoryKt.d(), this);
    }

    public final void B(String mac, DMProto$AodSetting aodSetting) {
        hnh.m(this.SP_NAME).B(w(mac), GsonUtil.e(C(aodSetting)));
    }

    public final AodSettingBean C(DMProto$AodSetting dMProto$AodSetting) {
        return new AodSettingBean(dMProto$AodSetting.getAodEnable(), dMProto$AodSetting.getTimeRangeEnable(), dMProto$AodSetting.getStartTime(), dMProto$AodSetting.getEndTime());
    }

    public final DMProto$AodSetting D(AodSettingBean aodSettingBean) {
        return DMProto$AodSetting.newBuilder().setAodEnable(aodSettingBean.getAodEnable()).setTimeRangeEnable(aodSettingBean.getTimeRangeEnable()).setStartTime(aodSettingBean.getStartTime()).setEndTime(aodSettingBean.getEndTime()).build();
    }

    @Override // com.heytap.health.base.base.BaseViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        A();
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(@NotNull String mac, @NotNull MessageEvent event) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getServiceId() == 1 && event.getCommandId() == DisplaySettingRepositoryKt.d()) {
            f2b.o(this.TAG, "OnReceive aod setting changed msg");
            try {
                Result.Companion companion = Result.INSTANCE;
                DMProto$AodSetting from = DMProto$AodSetting.parseFrom(event.getData());
                if (from != null) {
                    B(mac, from);
                    f2b.o(this.TAG, "Post aod setting from notify");
                    this.aodSettingLiveData.postValue(from);
                } else {
                    f2b.o(this.TAG, "Parse aod setting msg fail");
                }
                objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl == null) {
                return;
            }
            f2b.g(this.TAG, "Parse aod setting error=" + thM4892exceptionOrNullimpl);
        }
    }

    public final void s() {
        lo4.devicePrimary.messageApi.e(1, DisplaySettingRepositoryKt.d(), this);
    }

    public final void t(@NotNull String mac, @NotNull DMProto$AodSetting setting) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(setting, "setting");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new DisplaySettingViewModel$changeAodSetting$1(mac, setting, this, null), 3, null);
    }

    @NotNull
    public final MutableLiveData<DMProto$AodSetting> u() {
        return this.aodSettingLiveData;
    }

    @NotNull
    public final MutableLiveData<Integer> v() {
        return this.errorCodeLiveData;
    }

    public final String w(String mac) {
        return this.SP_KEY + mac.hashCode() + "_" + b36.a(mac).i();
    }

    public final DMProto$AodSetting x(String mac) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Object objA = GsonUtil.a(hnh.m(this.SP_NAME).u(w(mac), ""), AodSettingBean.class);
            Intrinsics.checkNotNullExpressionValue(objA, "fromJson(...)");
            objM4889constructorimpl = Result.m4889constructorimpl(D((AodSettingBean) objA));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.g(this.TAG, "get local fail " + thM4892exceptionOrNullimpl.getMessage());
            objM4889constructorimpl = null;
        }
        return (DMProto$AodSetting) objM4889constructorimpl;
    }

    public final void y(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        f2b.o(this.TAG, "Start load aod setting");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new DisplaySettingViewModel$loadAodSetting$1(mac, this, null), 3, null);
    }

    @Nullable
    public final DMProto$AodSetting z(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        return x(mac);
    }
}
