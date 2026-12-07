package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.homev4.cards.health_setting.bean.HealthSettingType;
import com.platform.account.webview.constant.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/pm0;", "Lcom/oplus/aiunit/vision/vz8;", "<init>", "()V", "Lcom/heytap/health/homev4/cards/health_setting/bean/HealthSettingType;", "d", "()Lcom/heytap/health/homev4/cards/health_setting/bean/HealthSettingType;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Ljava/lang/String;", "e", "c", "", "f", "()I", "g", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class pm0 extends vz8 {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int c = 8;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\u0003R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/pm0$a;", "", "<init>", "()V", "Landroidx/lifecycle/LiveData;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Landroidx/lifecycle/LiveData;", "", "b", "", "TAG", "Ljava/lang/String;", "SP_NAME", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.pm0$a, reason: from kotlin metadata */
    public static final class Companion {

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/pm0$a$a", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "result", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.pm0$a$a, reason: collision with other inner class name */
        public static final class C0551a extends yv0<CommonBackBean> {
            public final /* synthetic */ MutableLiveData<Boolean> i;

            public C0551a(MutableLiveData<Boolean> mutableLiveData) {
                this.i = mutableLiveData;
            }

            @Override // com.oplus.aiunit.vision.yv0
            public void next(CommonBackBean result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (result.getErrorCode() != 0 || result.getObj() == null) {
                    this.i.postValue(Boolean.TRUE);
                    f2b.g("ArchivesSettingBean", "getUserInfo error. result=" + result);
                    return;
                }
                Object obj = result.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.UserInfo>");
                List list = (List) obj;
                if (list.isEmpty()) {
                    this.i.postValue(Boolean.TRUE);
                    f2b.g("ArchivesSettingBean", "getUserInfo result is empty");
                    return;
                }
                UserInfo userInfo = (UserInfo) CollectionsKt.first(list);
                if (Intrinsics.areEqual(userInfo.getBirthday(), UserInfo.BIRTHDAY_DEFAULT) || Intrinsics.areEqual(userInfo.getHeight(), UserInfo.HEIGHT_DEFAULT) || Intrinsics.areEqual(userInfo.getWeight(), "60000") || userInfo.getModifiedTime() <= 1) {
                    this.i.postValue(Boolean.FALSE);
                } else {
                    this.i.postValue(Boolean.TRUE);
                }
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final LiveData<Boolean> a() {
            MutableLiveData mutableLiveData = new MutableLiveData();
            if (hnh.m("archives_setting").g("archives_setting")) {
                mutableLiveData.postValue(Boolean.TRUE);
                return mutableLiveData;
            }
            kc9 kc9Var = kc9.a;
            if (kc9Var.e() || kc9Var.f() || kc9Var.d() || kc9Var.c()) {
                mutableLiveData.postValue(Boolean.FALSE);
                return mutableLiveData;
            }
            SportHealthDataAPI.getInstance().getUserInfo(bm.a().getSsoid()).subscribe(new C0551a(mutableLiveData));
            return mutableLiveData;
        }

        public final void b() {
            hnh.m("archives_setting").D("archives_setting", true);
        }

        public Companion() {
        }
    }

    @Override // com.oplus.aiunit.vision.vz8
    @NotNull
    public String c() {
        String string = jf8.a().getString(com.heytap.health.home.impl.R$string.home_archives_button);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.oplus.aiunit.vision.vz8
    @NotNull
    public HealthSettingType d() {
        return HealthSettingType.TYPE_ARCHIVES;
    }

    @Override // com.oplus.aiunit.vision.vz8
    @NotNull
    public String e() {
        String string = jf8.a().getString(com.heytap.health.home.impl.R$string.home_archives_desc);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.oplus.aiunit.vision.vz8
    public int f() {
        return com.heytap.health.home.impl.R$drawable.home_icon_setting_archives;
    }

    @Override // com.oplus.aiunit.vision.vz8
    public int g() {
        return b() ? 10 : 5;
    }

    @Override // com.oplus.aiunit.vision.vz8
    @NotNull
    public String i() {
        String string = jf8.a().getString(com.heytap.health.home.impl.R$string.home_archives_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
