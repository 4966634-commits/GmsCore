package com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.R$string;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.protocol.fitness.FitnessProto$CommonSwitch;
import com.oplus.aiunit.vision.d26;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.kp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nn4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0004J\r\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\u0004J\r\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\u0004J\r\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\u0004J\r\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u0004J\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u001a\u001a\u00020\u00052\u0018\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000b0\u00150\u00142\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\rR\u001a\u0010!\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R=\u0010'\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000b \"*\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00150\u00150\u00148\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R=\u0010*\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000b \"*\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00150\u00150\u00148\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010&R=\u0010-\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000b \"*\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00150\u00150\u00148\u0006¢\u0006\f\n\u0004\b+\u0010$\u001a\u0004\b,\u0010&¨\u0006."}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepSettingForWatchViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "Lcom/oplus/aiunit/vision/jp4$a;", "<init>", "()V", "", "onCleared", "u", "v", "w", "x", "", "t", "()Z", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Landroidx/lifecycle/MutableLiveData;", "Lkotlin/Pair;", "", "switchData", "", CmcdConfiguration.KEY_CONTENT_ID, "y", "(Landroidx/lifecycle/MutableLiveData;I)V", "o", "j", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "kotlin.jvm.PlatformType", "k", "Landroidx/lifecycle/MutableLiveData;", TtmlNode.TAG_P, "()Landroidx/lifecycle/MutableLiveData;", "bedtimeModeEnable", CmcdData.STREAM_TYPE_LIVE, "r", "intelligentEnable", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.STREAMING_FORMAT_SS, "restEnable", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepSettingForWatchViewModel extends BaseViewModel implements jp4.a {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "SleepSettingForWatch";

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<Long, Boolean>> bedtimeModeEnable;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<Long, Boolean>> intelligentEnable;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<Long, Boolean>> restEnable;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepSettingForWatchViewModel$a", "Lcom/oplus/aiunit/vision/kp4;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "throwable", "b", "(Lcom/heytap/health/devicemanager/client/call/DMCallException;)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements kp4 {
        public final /* synthetic */ int a;
        public final /* synthetic */ MutableLiveData<Pair<Long, Boolean>> b;

        public a(int i, MutableLiveData<Pair<Long, Boolean>> mutableLiveData) {
            this.a = i;
            this.b = mutableLiveData;
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void a(String mac, MessageEvent response) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(response, "response");
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(DMCallException throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.o("BedtimeMode", "On change switch error, cid=" + this.a);
            Pair<Long, Boolean> value = this.b.getValue();
            Intrinsics.checkNotNull(value);
            Boolean second = value.getSecond();
            second.booleanValue();
            this.b.postValue(new Pair<>(Long.valueOf(System.currentTimeMillis()), second));
        }
    }

    public SleepSettingForWatchViewModel() {
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        Boolean bool = Boolean.FALSE;
        this.bedtimeModeEnable = new MutableLiveData<>(new Pair(lValueOf, bool));
        this.intelligentEnable = new MutableLiveData<>(new Pair(Long.valueOf(System.currentTimeMillis()), bool));
        this.restEnable = new MutableLiveData<>(new Pair(Long.valueOf(System.currentTimeMillis()), bool));
        d26 d26Var = lo4.devicePrimary;
        d26Var.messageApi.e(5, 212, this);
        d26Var.messageApi.e(5, 213, this);
        d26Var.messageApi.e(5, 214, this);
    }

    public final boolean o() {
        if (lo4.managerApi.isCurrentConnected()) {
            return true;
        }
        iin.d(jf8.a().getString(R$string.lib_base_device_disconnected_retry_later));
        return false;
    }

    @Override // com.heytap.health.base.base.BaseViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        d26 d26Var = lo4.devicePrimary;
        d26Var.messageApi.r(5, 212, this);
        d26Var.messageApi.r(5, 213, this);
        d26Var.messageApi.r(5, 214, this);
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(@NotNull String mac, @NotNull MessageEvent event) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            boolean enable = FitnessProto$CommonSwitch.parseFrom(event.getData()).getEnable();
            f2b.o(this.TAG, "Parse bedtime mode switch success, enable=" + enable + ", cid=" + event.getCommandId());
            switch (event.getCommandId()) {
                case 212:
                    this.bedtimeModeEnable.postValue(new Pair<>(Long.valueOf(System.currentTimeMillis()), Boolean.valueOf(enable)));
                    break;
                case 213:
                    this.intelligentEnable.postValue(new Pair<>(Long.valueOf(System.currentTimeMillis()), Boolean.valueOf(enable)));
                    break;
                case 214:
                    this.restEnable.postValue(new Pair<>(Long.valueOf(System.currentTimeMillis()), Boolean.valueOf(enable)));
                    break;
            }
        } catch (Throwable th) {
            f2b.g(this.TAG, "Parse bedtime mode switch fail=" + th + ", cid=" + event.getCommandId());
        }
    }

    @NotNull
    public final MutableLiveData<Pair<Long, Boolean>> p() {
        return this.bedtimeModeEnable;
    }

    @NotNull
    public final MutableLiveData<Pair<Long, Boolean>> r() {
        return this.intelligentEnable;
    }

    @NotNull
    public final MutableLiveData<Pair<Long, Boolean>> s() {
        return this.restEnable;
    }

    public final boolean t() {
        return lo4.managerApi.isCurrentConnected();
    }

    public final void u() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SleepSettingForWatchViewModel$loadSleepSetting$1(null), 3, null);
    }

    public final void v() {
        y(this.bedtimeModeEnable, 212);
    }

    public final void w() {
        y(this.intelligentEnable, 213);
    }

    public final void x() {
        y(this.restEnable, 214);
    }

    public final void y(MutableLiveData<Pair<Long, Boolean>> switchData, int cid) {
        if (o()) {
            FitnessProto$CommonSwitch.Builder builderNewBuilder = FitnessProto$CommonSwitch.newBuilder();
            Intrinsics.checkNotNull(switchData.getValue());
            nn4.o(lo4.devicePrimary.callApi, new MessageEvent(5, cid, builderNewBuilder.setEnable(!r0.getSecond().booleanValue()).setType(2).build().toByteArray()), new a(cid, switchData), null, 0L, 0, 28, null);
        }
    }
}
