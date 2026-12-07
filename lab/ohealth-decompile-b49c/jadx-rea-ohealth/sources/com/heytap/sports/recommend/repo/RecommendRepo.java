package com.heytap.sports.recommend.repo;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.network.core.BaseResponse;
import com.heytap.sports.recommend.IRecommendCB;
import com.heytap.sports.recommend.bean.AnalyzeResult;
import com.heytap.sports.recommend.bean.HealthStatus;
import com.heytap.sports.recommend.ui.UploadSelectedData;
import com.heytap.sportwatch.proto.RecommendProto;
import com.oplus.aiunit.vision.euf;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hn8;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.kp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.xrf;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ&\u0010\u0013\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00120\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0018\u001a\n \u0016*\u0004\u0018\u00010\u00150\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/heytap/sports/recommend/repo/RecommendRepo;", "", "<init>", "()V", "Lcom/heytap/sports/recommend/ui/UploadSelectedData;", "selectedAll", "", "c", "(Lcom/heytap/sports/recommend/ui/UploadSelectedData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "data", "", "b", "([B)V", "Lcom/heytap/sports/recommend/bean/HealthStatus;", "healthStatusData", "Lkotlin/Pair;", "Lcom/heytap/sports/recommend/bean/AnalyzeResult;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/recommend/bean/HealthStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/xrf;", "kotlin.jvm.PlatformType", "Lcom/oplus/aiunit/vision/xrf;", "mApi", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommendRepo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommendRepo.kt\ncom/heytap/sports/recommend/repo/RecommendRepo\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,125:1\n1#2:126\n1761#3,3:127\n351#4,11:130\n*S KotlinDebug\n*F\n+ 1 RecommendRepo.kt\ncom/heytap/sports/recommend/repo/RecommendRepo\n*L\n70#1:127,3\n103#1:130,11\n*E\n"})
/* loaded from: classes7.dex */
public final class RecommendRepo {
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public final xrf mApi = (xrf) k3h.a(xrf.class);

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Function1<Throwable, Unit> {
        public static final b i = new b();

        public final void a(Throwable th) {
            f2b.o("RecommendRepo", "analyzeViaService() cancelled");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/sports/recommend/repo/RecommendRepo$c", "Lcom/oplus/aiunit/vision/kp4;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "throwable", "b", "(Lcom/heytap/health/devicemanager/client/call/DMCallException;)V", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements kp4 {
        @Override // com.oplus.aiunit.vision.kp4
        public void a(String mac, MessageEvent response) throws InvalidProtocolBufferException {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(response, "response");
            RecommendProto.base_info.parseFrom(response.getData());
            f2b.o("RecommendRepo", "sendRecommendQuestionData2Device() success");
            euf.a.I(true);
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(DMCallException throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.o("RecommendRepo", "sendRecommendQuestionData2Device() onResult error = " + throwable);
        }
    }

    @Nullable
    public final Object a(@NotNull HealthStatus healthStatus, @NotNull Continuation<? super Pair<AnalyzeResult, Integer>> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        hn8.a.b(healthStatus, new IRecommendCB.Stub() { // from class: com.heytap.sports.recommend.repo.RecommendRepo$analyze$2$callBack$1
            @Override // com.heytap.sports.recommend.IRecommendCB
            public void onResult(AnalyzeResult analyzeResult, int errorCode) {
                f2b.o("RecommendRepo", "analyzeViaService() completed, errorCode: " + errorCode);
                if (cancellableContinuationImpl.isActive()) {
                    CancellableContinuation<Pair<AnalyzeResult, Integer>> cancellableContinuation = cancellableContinuationImpl;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m4889constructorimpl(TuplesKt.to(analyzeResult, Integer.valueOf(errorCode))));
                }
            }
        });
        cancellableContinuationImpl.invokeOnCancellation(b.i);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final void b(@NotNull byte[] data) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(data, "data");
        String currActiveMac = lo4.managerApi.getCurrActiveMac();
        if (currActiveMac == null) {
            f2b.v("RecommendRepo", "Questionnaire send skipped because target MAC is unavailable");
            return;
        }
        euf eufVar = euf.a;
        if (!eufVar.b()) {
            f2b.v("RecommendRepo", "Questionnaire send blocked by privacy state");
            return;
        }
        if (!eufVar.m()) {
            f2b.v("RecommendRepo", "Questionnaire send skipped: initialization is incomplete");
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(RecommendProto.base_info.parseFrom(data).getData());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        RecommendProto.question_naire question_naireVar = (RecommendProto.question_naire) objM4889constructorimpl;
        if (question_naireVar != null && question_naireVar.getAnsCount() != 0) {
            List<RecommendProto.motion_question> ansList = question_naireVar.getAnsList();
            Intrinsics.checkNotNullExpressionValue(ansList, "getAnsList(...)");
            List<RecommendProto.motion_question> list = ansList;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((RecommendProto.motion_question) it.next()).getAnswerCount() == 0) {
                    }
                }
            }
            nn4.m(lo4.devicePrimary.callApi, currActiveMac, new MessageEvent(4, 56, data), new c(), null, 0L, 0, 56, null);
            return;
        }
        f2b.v("RecommendRepo", "Questionnaire send skipped: empty answers");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(@NotNull UploadSelectedData uploadSelectedData, @NotNull Continuation<? super Boolean> continuation) {
        RecommendRepo$updateGuideToCloud$1 recommendRepo$updateGuideToCloud$1;
        Ref.BooleanRef booleanRef;
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        if (continuation instanceof RecommendRepo$updateGuideToCloud$1) {
            recommendRepo$updateGuideToCloud$1 = (RecommendRepo$updateGuideToCloud$1) continuation;
            int i = recommendRepo$updateGuideToCloud$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                recommendRepo$updateGuideToCloud$1.label = i - Integer.MIN_VALUE;
            } else {
                recommendRepo$updateGuideToCloud$1 = new RecommendRepo$updateGuideToCloud$1(this, continuation);
            }
        }
        Object obj = recommendRepo$updateGuideToCloud$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = recommendRepo$updateGuideToCloud$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!euf.a.b()) {
                f2b.v("RecommendRepo", "Questionnaire upload blocked by privacy state");
                return Boxing.boxBoolean(false);
            }
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            try {
                Result.Companion companion = Result.INSTANCE;
                xrf xrfVar = this.mApi;
                recommendRepo$updateGuideToCloud$1.L$0 = SpillingKt.nullOutSpilledVariable(uploadSelectedData);
                recommendRepo$updateGuideToCloud$1.L$1 = booleanRef2;
                recommendRepo$updateGuideToCloud$1.I$0 = 0;
                recommendRepo$updateGuideToCloud$1.label = 1;
                Object objA = xrfVar.a(uploadSelectedData, recommendRepo$updateGuideToCloud$1);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objA;
                booleanRef = booleanRef2;
            } catch (Throwable th) {
                th = th;
                booleanRef = booleanRef2;
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                }
                return Boxing.boxBoolean(booleanRef.element);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            booleanRef = (Ref.BooleanRef) recommendRepo$updateGuideToCloud$1.L$1;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th2) {
                th = th2;
                Result.Companion companion22 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                }
                return Boxing.boxBoolean(booleanRef.element);
            }
        }
        if (((BaseResponse) obj).isSuccess() && euf.a.b()) {
            booleanRef.element = true;
        }
        objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.g("RecommendRepo", "updateGuideToCloud error: " + thM4892exceptionOrNullimpl.getMessage());
        }
        return Boxing.boxBoolean(booleanRef.element);
    }
}
