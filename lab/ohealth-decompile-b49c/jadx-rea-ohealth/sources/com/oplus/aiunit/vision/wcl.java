package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.health.base.livedata.OLiveData;
import com.platform.account.webview.constant.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/wcl;", "", "<init>", "()V", "Lcom/heytap/health/base/livedata/OLiveData;", "", "observableStepGoal", "", "b", "(Lcom/heytap/health/base/livedata/OLiveData;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "TAG", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class wcl {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "StepGoalRepository";

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/oplus/aiunit/vision/wcl$a", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "commonBackBean", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends yv0<CommonBackBean> {
        public final /* synthetic */ Ref.ObjectRef<String> i;
        public final /* synthetic */ wcl j;
        public final /* synthetic */ OLiveData<String> k;

        public a(Ref.ObjectRef<String> objectRef, wcl wclVar, OLiveData<String> oLiveData) {
            this.i = objectRef;
            this.j = wclVar;
            this.k = oLiveData;
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            super.onError(e);
            f2b.g(this.j.TAG, "obtain queryStepGoal error, msg : " + e.getMessage());
            this.k.postValue(this.i.element);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            if (commonBackBean.getErrorCode() != 0) {
                f2b.c(this.j.TAG, "queryStepGoal error " + commonBackBean.getErrorCode());
            } else if (commonBackBean.getObj() != null) {
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.UserGoalInfo?>");
                List list = (List) obj;
                if (list.get(0) != null) {
                    UserGoalInfo userGoalInfo = (UserGoalInfo) list.get(0);
                    this.i.element = userGoalInfo != null ? userGoalInfo.getValue() : 0;
                    f2b.c(this.j.TAG, "queryStepGoal Success:" + ((Object) this.i.element));
                } else {
                    f2b.c(this.j.TAG, "queryStepGoal Fail");
                }
            } else {
                f2b.c(this.j.TAG, "queryStepGoal Fail");
            }
            this.k.postValue(this.i.element);
            f2b.c(this.j.TAG, "queryStepGoal finished");
        }
    }

    public final void b(@NotNull OLiveData<String> observableStepGoal) {
        Intrinsics.checkNotNullParameter(observableStepGoal, "observableStepGoal");
        f2b.c(this.TAG, "queryStepGoal start");
        String strT = hnh.l().t("user_ssoid");
        Intrinsics.checkNotNullExpressionValue(strT, "getString(...)");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = UserGoalInfo.STEPS_GOAL_DEFAULT;
        SportHealthDataAPI.getInstance().getUserGoalInfo(strT, 0).D0(mqh.d()).subscribe(new a(objectRef, this, observableStepGoal));
    }
}
