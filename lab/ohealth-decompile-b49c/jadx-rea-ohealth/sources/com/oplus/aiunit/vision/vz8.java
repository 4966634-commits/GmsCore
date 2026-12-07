package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.homev4.cards.health_setting.bean.HealthSettingType;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\u0006J\u000f\u0010\f\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0013J\r\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0013R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/vz8;", "", "<init>", "()V", "", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/String;", "Lcom/heytap/health/homev4/cards/health_setting/bean/HealthSettingType;", "d", "()Lcom/heytap/health/homev4/cards/health_setting/bean/HealthSettingType;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "e", "c", "", "f", "()I", "g", "", CmcdData.STREAM_TYPE_LIVE, "()Z", CmcdData.OBJECT_TYPE_MANIFEST, "b", "j", "Landroidx/lifecycle/MutableLiveData;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroidx/lifecycle/MutableLiveData;", "getShowCardLiveData", "()Landroidx/lifecycle/MutableLiveData;", "showCardLiveData", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class vz8 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Integer> showCardLiveData = new MutableLiveData<>();

    public static final boolean k(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.G7();
    }

    public final boolean b() {
        return !bwa.a(lo4.managerApi.getBoundDeviceInfos());
    }

    @NotNull
    public abstract String c();

    @NotNull
    public abstract HealthSettingType d();

    @NotNull
    public abstract String e();

    public abstract int f();

    public abstract int g();

    @NotNull
    public final String h() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public abstract String i();

    public final boolean j() {
        return ((Boolean) ur5.d(lo4.managerApi.getCurrActiveMac()).a(new Function1() { // from class: com.oplus.aiunit.vision.uz8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(vz8.k((uv5) obj));
            }
        })).booleanValue();
    }

    public final boolean l() {
        boolean zH = hnh.m("HOME_SP_NAME_SETTING").h(h(), false);
        f2b.o("HealthSettingBean", "key is " + h() + ",localStatus = " + zH);
        return zH;
    }

    public boolean m() {
        return false;
    }
}
