package com.heytap.sports.recommend.viewmodel;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.constant.Constants;
import com.heytap.sports.recommend.R$string;
import com.heytap.sports.recommend.bean.AnalyzeResult;
import com.heytap.sports.recommend.bean.HealthStatus;
import com.heytap.sports.recommend.service.AiCoachRegionState;
import com.heytap.sports.recommend.service.RecommendInitializer;
import com.heytap.sports.recommend.viewmodel.RecommendDataVM;
import com.heytap.sportwatch.proto.RecommendProto;
import com.oplus.aiunit.vision.esf;
import com.oplus.aiunit.vision.euf;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.tlo;
import com.oplus.aiunit.vision.w0h;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000i\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004*\u0001O\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0006H\u0080@¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0014J \u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010\u0003J)\u0010%\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010&R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020(0'8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020\u00040'8\u0006¢\u0006\f\n\u0004\b.\u0010*\u001a\u0004\b/\u0010,R\u001f\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0'8\u0006¢\u0006\f\n\u0004\b1\u0010*\u001a\u0004\b2\u0010,R \u00106\u001a\b\u0012\u0004\u0012\u00020\u001c0'8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b4\u0010*\u001a\u0004\b5\u0010,R\u001d\u00109\u001a\b\u0012\u0004\u0012\u00020\u00060'8\u0006¢\u0006\f\n\u0004\b7\u0010*\u001a\u0004\b8\u0010,R\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00060'8\u0006¢\u0006\f\n\u0004\b:\u0010*\u001a\u0004\b;\u0010,R\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020#0'8\u0006¢\u0006\f\n\u0004\b\u0017\u0010*\u001a\u0004\b=\u0010,R\u0018\u0010@\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010?R\u0018\u0010B\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010I\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010HR\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010HR\u0018\u0010K\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010AR\u0014\u0010N\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010MR\u0014\u0010Q\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010P¨\u0006R"}, d2 = {"Lcom/heytap/sports/recommend/viewmodel/RecommendDataVM;", "", "<init>", "()V", "Lcom/heytap/sports/recommend/bean/HealthStatus;", "healthData", "", "isAuto", "", "y", "(Lcom/heytap/sports/recommend/bean/HealthStatus;Z)V", "u", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "x", "(Z)V", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/sports/recommend/bean/HealthStatus;)Z", "", Constants.EXTRA_INTENT_ACTION, "j", "(Ljava/lang/String;)V", "t", "scope", CmcdData.STREAMING_FORMAT_HLS, "requestScope", "showFailure", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/sports/recommend/service/AiCoachRegionState;", "state", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/sports/recommend/service/AiCoachRegionState;Ljava/lang/String;Z)V", "v", "Lcom/heytap/sports/recommend/bean/AnalyzeResult;", "result", "", "errorCode", "w", "(Lcom/heytap/sports/recommend/bean/AnalyzeResult;IZ)V", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/oplus/aiunit/vision/tlo;", "b", "Lkotlinx/coroutines/flow/MutableStateFlow;", CmcdData.STREAMING_FORMAT_SS, "()Lkotlinx/coroutines/flow/MutableStateFlow;", "viewState", "c", "o", "mHealthData", "d", "n", "mAnalyzeResult", "e", "r", "regionState", "f", "q", "regionChecking", "g", CmcdData.OBJECT_TYPE_MANIFEST, "analyzeAutoState", TtmlNode.TAG_P, "refreshUIForce", "Ljava/lang/Integer;", "mLastAutoAnalyzeTimestamp", "Ljava/lang/String;", "mLastAutoAnalyzeScope", "Lkotlinx/coroutines/CoroutineScope;", "k", "Lkotlinx/coroutines/CoroutineScope;", "uiScope", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/Job;", "analyzeJob", "resultCheckJob", "presentationScope", "Lcom/heytap/sports/recommend/viewmodel/RegionUiCheckGate;", "Lcom/heytap/sports/recommend/viewmodel/RegionUiCheckGate;", "regionCheckGate", "com/heytap/sports/recommend/viewmodel/RecommendDataVM$mAnalyzeResultBroadcastReceiver$1", "Lcom/heytap/sports/recommend/viewmodel/RecommendDataVM$mAnalyzeResultBroadcastReceiver$1;", "mAnalyzeResultBroadcastReceiver", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class RecommendDataVM {

    @NotNull
    public static final RecommendDataVM a;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final MutableStateFlow<tlo> viewState;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final MutableStateFlow<HealthStatus> mHealthData;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final MutableStateFlow<AnalyzeResult> mAnalyzeResult;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final MutableStateFlow<AiCoachRegionState> regionState;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final MutableStateFlow<Boolean> regionChecking;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final MutableStateFlow<Boolean> analyzeAutoState;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final MutableStateFlow<Integer> refreshUIForce;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public static Integer mLastAutoAnalyzeTimestamp;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public static String mLastAutoAnalyzeScope;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final CoroutineScope uiScope;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public static Job analyzeJob;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public static Job resultCheckJob;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public static String presentationScope;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final RegionUiCheckGate regionCheckGate;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final RecommendDataVM$mAnalyzeResultBroadcastReceiver$1 mAnalyzeResultBroadcastReceiver;
    public static final int q;

    /* JADX WARN: Type inference failed for: r3v9, types: [com.heytap.sports.recommend.viewmodel.RecommendDataVM$mAnalyzeResultBroadcastReceiver$1] */
    static {
        RecommendDataVM recommendDataVM = new RecommendDataVM();
        a = recommendDataVM;
        viewState = StateFlowKt.MutableStateFlow(tlo.c.a);
        euf eufVar = euf.a;
        mHealthData = StateFlowKt.MutableStateFlow(eufVar.n());
        mAnalyzeResult = StateFlowKt.MutableStateFlow(null);
        regionState = StateFlowKt.MutableStateFlow(AiCoachRegionState.UNKNOWN);
        regionChecking = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        analyzeAutoState = StateFlowKt.MutableStateFlow(Boolean.valueOf(eufVar.h()));
        refreshUIForce = StateFlowKt.MutableStateFlow(1);
        uiScope = CoroutineScopeKt.MainScope();
        regionCheckGate = new RegionUiCheckGate();
        mAnalyzeResultBroadcastReceiver = new BroadcastReceiver() { // from class: com.heytap.sports.recommend.viewmodel.RecommendDataVM$mAnalyzeResultBroadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                f2b.o("RecommendDataVM", "onReceive: " + (intent != null ? intent.getAction() : null));
                if (!Intrinsics.areEqual(intent != null ? intent.getAction() : null, "com.heytap.sports.recommend.action.FATMAX_SPORTS_UPDATED")) {
                    RecommendDataVM.a.j(intent != null ? intent.getAction() : null);
                } else {
                    MutableStateFlow<Integer> mutableStateFlowP = RecommendDataVM.a.p();
                    mutableStateFlowP.setValue(Integer.valueOf(mutableStateFlowP.getValue().intValue() + 1));
                }
            }
        };
        k(recommendDataVM, null, 1, null);
        recommendDataVM.t();
        q = 8;
    }

    public static final Unit B(String str, boolean z, AiCoachRegionState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        regionState.setValue(state);
        if (state != AiCoachRegionState.AVAILABLE) {
            a.i(state, str, z);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void k(RecommendDataVM recommendDataVM, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        recommendDataVM.j(str);
    }

    public static /* synthetic */ void z(RecommendDataVM recommendDataVM, HealthStatus healthStatus, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        recommendDataVM.y(healthStatus, z);
    }

    public final Object A(final String str, final boolean z, Continuation<? super Boolean> continuation) {
        return regionCheckGate.a(str, new RecommendDataVM$verifyRegion$2(euf.a), new RecommendDataVM$verifyRegion$3(null), new Function1() { // from class: com.oplus.aiunit.vision.dsf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecommendDataVM.B(str, z, (AiCoachRegionState) obj);
            }
        }, continuation);
    }

    public final void h(String scope) {
        if (Intrinsics.areEqual(presentationScope, scope)) {
            return;
        }
        Job job = analyzeJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = resultCheckJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        regionChecking.setValue(Boolean.FALSE);
        presentationScope = scope;
        regionState.setValue(AiCoachRegionState.UNKNOWN);
        mAnalyzeResult.setValue(null);
        MutableStateFlow<HealthStatus> mutableStateFlow = mHealthData;
        euf eufVar = euf.a;
        mutableStateFlow.setValue(eufVar.n());
        analyzeAutoState.setValue(Boolean.valueOf(eufVar.h()));
        viewState.setValue(eufVar.m() ? tlo.c.a : tlo.d.a);
    }

    public final void i(AiCoachRegionState state, String requestScope, boolean showFailure) {
        euf eufVar = euf.a;
        eufVar.c(requestScope);
        if (Intrinsics.areEqual(requestScope, eufVar.f()) && Intrinsics.areEqual(presentationScope, requestScope)) {
            regionState.setValue(state);
            mAnalyzeResult.setValue(null);
            MutableStateFlow<tlo> mutableStateFlow = viewState;
            if (!Intrinsics.areEqual(mutableStateFlow.getValue(), tlo.d.a)) {
                mutableStateFlow.setValue(tlo.c.a);
            }
            if (showFailure) {
                iin.e(w0h.j(state == AiCoachRegionState.DISABLED ? R$string.recommend_region_unsupported : R$string.recommend_region_check_failed));
            }
        }
    }

    public final void j(String action) {
        Job job;
        Job job2 = resultCheckJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        euf eufVar = euf.a;
        h(eufVar.f());
        MutableStateFlow<Boolean> mutableStateFlow = analyzeAutoState;
        mutableStateFlow.setValue(Boolean.valueOf(eufVar.h()));
        HealthStatus healthStatusN = eufVar.n();
        MutableStateFlow<HealthStatus> mutableStateFlow2 = mHealthData;
        if (mutableStateFlow2.getValue().getUpdateTimestamp() != healthStatusN.getUpdateTimestamp() && (job = analyzeJob) != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        if (esf.b(mutableStateFlow2.getValue(), healthStatusN)) {
            mutableStateFlow2.setValue(healthStatusN);
        }
        if (!eufVar.m()) {
            mAnalyzeResult.setValue(null);
            viewState.setValue(tlo.d.a);
            return;
        }
        if (Intrinsics.areEqual(action, "com.heytap.sports.recommend.action.RECOMMEND_ANALYZING_RESULT")) {
            Job job3 = analyzeJob;
            if (job3 != null) {
                Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
            }
            mAnalyzeResult.setValue(null);
            viewState.setValue((mutableStateFlow.getValue().booleanValue() || regionState.getValue() == AiCoachRegionState.DISABLED) ? tlo.c.a : tlo.b.a);
        } else if (Intrinsics.areEqual(action, "com.heytap.sports.recommend.action.HEALTH_DATA_BROADCAST_ACTION")) {
            mAnalyzeResult.setValue(null);
            viewState.setValue(tlo.c.a);
            v();
        } else {
            MutableStateFlow<AnalyzeResult> mutableStateFlow3 = mAnalyzeResult;
            AnalyzeResult value = mutableStateFlow3.getValue();
            if (value == null || value.getDeviceUpdateTime() != healthStatusN.getUpdateTimestamp()) {
                mutableStateFlow3.setValue(null);
                viewState.setValue(tlo.c.a);
            }
        }
        MutableStateFlow<Integer> mutableStateFlow4 = refreshUIForce;
        mutableStateFlow4.setValue(Integer.valueOf(mutableStateFlow4.getValue().intValue() + 1));
    }

    public final boolean l(@Nullable HealthStatus healthData) {
        if (healthData == null) {
            return false;
        }
        int updateTimestamp = healthData.getUpdateTimestamp();
        String strF = euf.a.f();
        Integer num = mLastAutoAnalyzeTimestamp;
        if (num != null && num.intValue() == updateTimestamp && Intrinsics.areEqual(mLastAutoAnalyzeScope, strF)) {
            f2b.o("RecommendDataVM", "consumeAutoAnalyzeChance skip, already auto analyzed. updateTimestamp=" + updateTimestamp);
            return false;
        }
        mLastAutoAnalyzeTimestamp = Integer.valueOf(updateTimestamp);
        mLastAutoAnalyzeScope = strF;
        f2b.o("RecommendDataVM", "consumeAutoAnalyzeChance success. updateTimestamp=" + updateTimestamp);
        return true;
    }

    @NotNull
    public final MutableStateFlow<Boolean> m() {
        return analyzeAutoState;
    }

    @NotNull
    public final MutableStateFlow<AnalyzeResult> n() {
        return mAnalyzeResult;
    }

    @NotNull
    public final MutableStateFlow<HealthStatus> o() {
        return mHealthData;
    }

    @NotNull
    public final MutableStateFlow<Integer> p() {
        return refreshUIForce;
    }

    @NotNull
    public final MutableStateFlow<Boolean> q() {
        return regionChecking;
    }

    @NotNull
    public final MutableStateFlow<AiCoachRegionState> r() {
        return regionState;
    }

    @NotNull
    public final MutableStateFlow<tlo> s() {
        return viewState;
    }

    @SuppressLint({"HealthLint_AndroidReceiverDetector", "UnspecifiedRegisterReceiverFlag"})
    public final void t() {
        Context contextA = jf8.a();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.heytap.sports.recommend.action.GUIDE_BROADCAST_ACTION");
        intentFilter.addAction("com.heytap.sports.recommend.action.HEALTH_DATA_BROADCAST_ACTION");
        intentFilter.addAction("com.heytap.sports.recommend.action.RECOMMEND_ANALYZING_RESULT");
        intentFilter.addAction("com.heytap.sports.recommend.action.FATMAX_SPORTS_UPDATED");
        intentFilter.addAction("android.intent.action.DATE_CHANGED");
        if (Build.VERSION.SDK_INT >= 33) {
            contextA.registerReceiver(mAnalyzeResultBroadcastReceiver, intentFilter, 2);
        } else {
            contextA.registerReceiver(mAnalyzeResultBroadcastReceiver, intentFilter);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(@NotNull Continuation<? super Boolean> continuation) {
        RecommendDataVM$refreshRegion$1 recommendDataVM$refreshRegion$1;
        Job job;
        Job job2;
        String str;
        AnalyzeResult value;
        if (continuation instanceof RecommendDataVM$refreshRegion$1) {
            recommendDataVM$refreshRegion$1 = (RecommendDataVM$refreshRegion$1) continuation;
            int i = recommendDataVM$refreshRegion$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                recommendDataVM$refreshRegion$1.label = i - Integer.MIN_VALUE;
            } else {
                recommendDataVM$refreshRegion$1 = new RecommendDataVM$refreshRegion$1(this, continuation);
            }
        }
        Object obj = recommendDataVM$refreshRegion$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = recommendDataVM$refreshRegion$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Job job3 = analyzeJob;
            job = resultCheckJob;
            String strF = euf.a.f();
            h(strF);
            recommendDataVM$refreshRegion$1.L$0 = job3;
            recommendDataVM$refreshRegion$1.L$1 = job;
            recommendDataVM$refreshRegion$1.L$2 = strF;
            recommendDataVM$refreshRegion$1.label = 1;
            Object objA = A(strF, false, recommendDataVM$refreshRegion$1);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
            job2 = job3;
            obj = objA;
            str = strF;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) recommendDataVM$refreshRegion$1.L$2;
            job = (Job) recommendDataVM$refreshRegion$1.L$1;
            job2 = (Job) recommendDataVM$refreshRegion$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        euf eufVar = euf.a;
        if (!Intrinsics.areEqual(str, eufVar.f())) {
            h(eufVar.f());
            return Boxing.boxBoolean(false);
        }
        HealthStatus healthStatusN = eufVar.n();
        mHealthData.setValue(healthStatusN);
        MutableStateFlow<AnalyzeResult> mutableStateFlow = mAnalyzeResult;
        if (mutableStateFlow.getValue() != null && (healthStatusN.getUpdateTimestamp() <= 0 || (value = mutableStateFlow.getValue()) == null || value.getDeviceUpdateTime() != healthStatusN.getUpdateTimestamp())) {
            mutableStateFlow.setValue(null);
            viewState.setValue(tlo.c.a);
        }
        if (!zBooleanValue) {
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
        }
        return Boxing.boxBoolean(true);
    }

    public final void v() {
        resultCheckJob = BuildersKt__Builders_commonKt.launch$default(uiScope, null, null, new RecommendDataVM$refreshStoredResult$1(euf.a.f(), null), 3, null);
    }

    public final void w(AnalyzeResult result, int errorCode, boolean isAuto) {
        RecommendInitializer.Companion.c(RecommendInitializer.INSTANCE, result, 60, errorCode, isAuto ? RecommendProto.REQUEST_TYPE.REQUEST_BACK : RecommendProto.REQUEST_TYPE.REQUEST_FRONT, null, 16, null);
    }

    public final void x(boolean isAuto) {
        euf.a.A(isAuto);
        analyzeAutoState.setValue(Boolean.valueOf(isAuto));
    }

    public final void y(@Nullable HealthStatus healthData, boolean isAuto) {
        String strF = euf.a.f();
        boolean zAreEqual = Intrinsics.areEqual(presentationScope, strF);
        h(strF);
        if (!zAreEqual || healthData == null) {
            return;
        }
        Job job = analyzeJob;
        if (job == null || !job.isActive()) {
            Job job2 = resultCheckJob;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            regionChecking.setValue(Boolean.TRUE);
            analyzeJob = BuildersKt__Builders_commonKt.launch$default(uiScope, null, null, new RecommendDataVM$startAnalyze$1(strF, isAuto, healthData, null), 3, null);
        }
    }
}
