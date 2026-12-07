package com.heytap.sports.recommend.service;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.recommend.bean.AnalyzeResult;
import com.platform.usercenter.account.ams.ipc.RequestConstant;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.JobKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001BÁ\u0001\u0012\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012#\u0010\u000f\u001a\u001f\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0002\u00126\u0010\u0012\u001a2\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\t0\u0010\u0012!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00130\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0084\u0001\u0010\u001e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u00190\u001c\"\u0004\b\u0000\u0010\u00172\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u001c\u0010\u001b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000220\u0010\u001d\u001a,\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u00190\u001c0\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010H\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010 \u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0018\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b \u0010!J\u0019\u0010\"\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\"\u0010#R*\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010&R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010&R1\u0010\u000f\u001a\u001f\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010%RD\u0010\u0012\u001a2\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\t0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R/\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00130\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010%¨\u0006*"}, d2 = {"Lcom/heytap/sports/recommend/service/RegionCheckedRecommendationRequest;", "", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/heytap/sports/recommend/service/AiCoachRegionState;", "checkRegion", "Lkotlin/Function0;", "", "currentScope", "", "isCloudSyncClosed", "Lkotlin/ParameterName;", "name", "scope", "Lcom/heytap/sports/recommend/bean/AnalyzeResult;", "readCache", "Lkotlin/Function2;", "result", "saveResult", "", "clearCache", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "P", "requestScope", "", "updateTimestamp", "prepare", "Lkotlin/Pair;", "generate", "b", "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "(Ljava/lang/String;)Ljava/lang/Integer;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function0;", "e", "Lkotlin/jvm/functions/Function2;", "f", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRegionCheckedRecommendationRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RegionCheckedRecommendationRequest.kt\ncom/heytap/sports/recommend/service/RegionCheckedRecommendationRequest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,82:1\n1#2:83\n326#3:84\n326#3:85\n326#3:86\n326#3:87\n326#3:88\n*S KotlinDebug\n*F\n+ 1 RegionCheckedRecommendationRequest.kt\ncom/heytap/sports/recommend/service/RegionCheckedRecommendationRequest\n*L\n28#1:84\n40#1:85\n45#1:86\n56#1:87\n59#1:88\n*E\n"})
/* loaded from: classes7.dex */
public final class RegionCheckedRecommendationRequest {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<Continuation<? super AiCoachRegionState>, Object> checkRegion;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<String> currentScope;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<Boolean> isCloudSyncClosed;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, AnalyzeResult> readCache;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function2<AnalyzeResult, String, Boolean> saveResult;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Unit> clearCache;

    /* JADX WARN: Multi-variable type inference failed */
    public RegionCheckedRecommendationRequest(@NotNull Function1<? super Continuation<? super AiCoachRegionState>, ? extends Object> checkRegion, @NotNull Function0<String> currentScope, @NotNull Function0<Boolean> isCloudSyncClosed, @NotNull Function1<? super String, AnalyzeResult> readCache, @NotNull Function2<? super AnalyzeResult, ? super String, Boolean> saveResult, @NotNull Function1<? super String, Unit> clearCache) {
        Intrinsics.checkNotNullParameter(checkRegion, "checkRegion");
        Intrinsics.checkNotNullParameter(currentScope, "currentScope");
        Intrinsics.checkNotNullParameter(isCloudSyncClosed, "isCloudSyncClosed");
        Intrinsics.checkNotNullParameter(readCache, "readCache");
        Intrinsics.checkNotNullParameter(saveResult, "saveResult");
        Intrinsics.checkNotNullParameter(clearCache, "clearCache");
        this.checkRegion = checkRegion;
        this.currentScope = currentScope;
        this.isCloudSyncClosed = isCloudSyncClosed;
        this.readCache = readCache;
        this.saveResult = saveResult;
        this.clearCache = clearCache;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0173 A[Catch: CancellationException -> 0x00cd, TryCatch #1 {CancellationException -> 0x00cd, blocks: (B:76:0x01a5, B:69:0x016f, B:71:0x0173, B:73:0x0180, B:65:0x014d, B:38:0x00c9, B:46:0x00e8, B:48:0x00ec, B:50:0x00f9, B:53:0x0105, B:55:0x010b, B:57:0x0118, B:59:0x0125, B:61:0x012e, B:43:0x00d6), top: B:99:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0180 A[Catch: CancellationException -> 0x00cd, TryCatch #1 {CancellationException -> 0x00cd, blocks: (B:76:0x01a5, B:69:0x016f, B:71:0x0173, B:73:0x0180, B:65:0x014d, B:38:0x00c9, B:46:0x00e8, B:48:0x00ec, B:50:0x00f9, B:53:0x0105, B:55:0x010b, B:57:0x0118, B:59:0x0125, B:61:0x012e, B:43:0x00d6), top: B:99:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01d6 A[Catch: CancellationException -> 0x004b, TryCatch #0 {CancellationException -> 0x004b, blocks: (B:16:0x0046, B:80:0x01d2, B:82:0x01d6, B:84:0x01e3, B:87:0x01ec, B:89:0x0201, B:91:0x0211, B:93:0x021e), top: B:98:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01e3 A[Catch: CancellationException -> 0x004b, TryCatch #0 {CancellationException -> 0x004b, blocks: (B:16:0x0046, B:80:0x01d2, B:82:0x01d6, B:84:0x01e3, B:87:0x01ec, B:89:0x0201, B:91:0x0211, B:93:0x021e), top: B:98:0x0046 }] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <P> Object b(@NotNull String str, int i, @NotNull Function1<? super Continuation<? super P>, ? extends Object> function1, @NotNull Function2<? super P, ? super Continuation<? super Pair<AnalyzeResult, Integer>>, ? extends Object> function2, @NotNull Continuation<? super Pair<AnalyzeResult, Integer>> continuation) {
        RegionCheckedRecommendationRequest$execute$1 regionCheckedRecommendationRequest$execute$1;
        String str2;
        CancellationException e;
        AnalyzeResult analyzeResultInvoke;
        Object objInvoke;
        Function1<? super Continuation<? super P>, ? extends Object> function12;
        Function2<? super P, ? super Continuation<? super Pair<AnalyzeResult, Integer>>, ? extends Object> function22;
        Object objD;
        Function2<? super P, ? super Continuation<? super Pair<AnalyzeResult, Integer>>, ? extends Object> function23;
        AnalyzeResult analyzeResult;
        Function1<? super Continuation<? super P>, ? extends Object> function13;
        Integer num;
        Object objD2;
        Pair pair;
        Integer num2;
        if (continuation instanceof RegionCheckedRecommendationRequest$execute$1) {
            regionCheckedRecommendationRequest$execute$1 = (RegionCheckedRecommendationRequest$execute$1) continuation;
            int i2 = regionCheckedRecommendationRequest$execute$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                regionCheckedRecommendationRequest$execute$1.label = i2 - Integer.MIN_VALUE;
            } else {
                regionCheckedRecommendationRequest$execute$1 = new RegionCheckedRecommendationRequest$execute$1(this, continuation);
            }
        }
        Object objD3 = regionCheckedRecommendationRequest$execute$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = regionCheckedRecommendationRequest$execute$1.label;
        try {
        } catch (CancellationException e2) {
            str2 = str;
            e = e2;
        }
        if (i3 == 0) {
            ResultKt.throwOnFailure(objD3);
            regionCheckedRecommendationRequest$execute$1.L$0 = str;
            regionCheckedRecommendationRequest$execute$1.L$1 = function1;
            regionCheckedRecommendationRequest$execute$1.L$2 = function2;
            regionCheckedRecommendationRequest$execute$1.I$0 = i;
            regionCheckedRecommendationRequest$execute$1.label = 1;
            objD3 = d(str, regionCheckedRecommendationRequest$execute$1);
            if (objD3 == coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                int i4 = regionCheckedRecommendationRequest$execute$1.I$0;
                AnalyzeResult analyzeResult2 = (AnalyzeResult) regionCheckedRecommendationRequest$execute$1.L$3;
                function22 = (Function2) regionCheckedRecommendationRequest$execute$1.L$2;
                function12 = (Function1) regionCheckedRecommendationRequest$execute$1.L$1;
                String str3 = (String) regionCheckedRecommendationRequest$execute$1.L$0;
                try {
                    ResultKt.throwOnFailure(objD3);
                    i = i4;
                    str = str3;
                    objInvoke = objD3;
                    analyzeResultInvoke = analyzeResult2;
                    regionCheckedRecommendationRequest$execute$1.L$0 = str;
                    regionCheckedRecommendationRequest$execute$1.L$1 = SpillingKt.nullOutSpilledVariable(function12);
                    regionCheckedRecommendationRequest$execute$1.L$2 = function22;
                    regionCheckedRecommendationRequest$execute$1.L$3 = SpillingKt.nullOutSpilledVariable(analyzeResultInvoke);
                    regionCheckedRecommendationRequest$execute$1.L$4 = objInvoke;
                    regionCheckedRecommendationRequest$execute$1.I$0 = i;
                    regionCheckedRecommendationRequest$execute$1.label = 3;
                    objD = d(str, regionCheckedRecommendationRequest$execute$1);
                    if (objD != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Function1<? super Continuation<? super P>, ? extends Object> function14 = function12;
                    function23 = function22;
                    analyzeResult = analyzeResultInvoke;
                    objD3 = objD;
                    function13 = function14;
                    num = (Integer) objD3;
                    if (num == null) {
                    }
                } catch (CancellationException e3) {
                    e = e3;
                    str2 = str3;
                }
            } else if (i3 == 3) {
                int i5 = regionCheckedRecommendationRequest$execute$1.I$0;
                Object obj = regionCheckedRecommendationRequest$execute$1.L$4;
                analyzeResult = (AnalyzeResult) regionCheckedRecommendationRequest$execute$1.L$3;
                function23 = (Function2) regionCheckedRecommendationRequest$execute$1.L$2;
                Function1<? super Continuation<? super P>, ? extends Object> function15 = (Function1) regionCheckedRecommendationRequest$execute$1.L$1;
                String str4 = (String) regionCheckedRecommendationRequest$execute$1.L$0;
                try {
                    ResultKt.throwOnFailure(objD3);
                    i = i5;
                    str = str4;
                    function13 = function15;
                    objInvoke = obj;
                    num = (Integer) objD3;
                    if (num == null) {
                        return TuplesKt.to(null, Boxing.boxInt(num.intValue()));
                    }
                    regionCheckedRecommendationRequest$execute$1.L$0 = str;
                    regionCheckedRecommendationRequest$execute$1.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                    regionCheckedRecommendationRequest$execute$1.L$2 = SpillingKt.nullOutSpilledVariable(function23);
                    regionCheckedRecommendationRequest$execute$1.L$3 = SpillingKt.nullOutSpilledVariable(analyzeResult);
                    regionCheckedRecommendationRequest$execute$1.L$4 = SpillingKt.nullOutSpilledVariable(objInvoke);
                    regionCheckedRecommendationRequest$execute$1.I$0 = i;
                    regionCheckedRecommendationRequest$execute$1.label = 4;
                    objD3 = function23.invoke(objInvoke, regionCheckedRecommendationRequest$execute$1);
                    if (objD3 != coroutine_suspended) {
                        Pair pair2 = (Pair) objD3;
                        regionCheckedRecommendationRequest$execute$1.L$0 = str;
                        regionCheckedRecommendationRequest$execute$1.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                        regionCheckedRecommendationRequest$execute$1.L$2 = SpillingKt.nullOutSpilledVariable(function23);
                        regionCheckedRecommendationRequest$execute$1.L$3 = SpillingKt.nullOutSpilledVariable(analyzeResult);
                        regionCheckedRecommendationRequest$execute$1.L$4 = SpillingKt.nullOutSpilledVariable(objInvoke);
                        regionCheckedRecommendationRequest$execute$1.L$5 = pair2;
                        regionCheckedRecommendationRequest$execute$1.I$0 = i;
                        regionCheckedRecommendationRequest$execute$1.label = 5;
                        objD2 = d(str, regionCheckedRecommendationRequest$execute$1);
                        if (objD2 != coroutine_suspended) {
                        }
                    }
                    return coroutine_suspended;
                } catch (CancellationException e4) {
                    e = e4;
                    str2 = str4;
                }
            } else if (i3 == 4) {
                int i6 = regionCheckedRecommendationRequest$execute$1.I$0;
                Object obj2 = regionCheckedRecommendationRequest$execute$1.L$4;
                analyzeResult = (AnalyzeResult) regionCheckedRecommendationRequest$execute$1.L$3;
                function23 = (Function2) regionCheckedRecommendationRequest$execute$1.L$2;
                Function1<? super Continuation<? super P>, ? extends Object> function16 = (Function1) regionCheckedRecommendationRequest$execute$1.L$1;
                String str5 = (String) regionCheckedRecommendationRequest$execute$1.L$0;
                try {
                    ResultKt.throwOnFailure(objD3);
                    function13 = function16;
                    objInvoke = obj2;
                    i = i6;
                    str = str5;
                    Pair pair22 = (Pair) objD3;
                    regionCheckedRecommendationRequest$execute$1.L$0 = str;
                    regionCheckedRecommendationRequest$execute$1.L$1 = SpillingKt.nullOutSpilledVariable(function13);
                    regionCheckedRecommendationRequest$execute$1.L$2 = SpillingKt.nullOutSpilledVariable(function23);
                    regionCheckedRecommendationRequest$execute$1.L$3 = SpillingKt.nullOutSpilledVariable(analyzeResult);
                    regionCheckedRecommendationRequest$execute$1.L$4 = SpillingKt.nullOutSpilledVariable(objInvoke);
                    regionCheckedRecommendationRequest$execute$1.L$5 = pair22;
                    regionCheckedRecommendationRequest$execute$1.I$0 = i;
                    regionCheckedRecommendationRequest$execute$1.label = 5;
                    objD2 = d(str, regionCheckedRecommendationRequest$execute$1);
                    if (objD2 != coroutine_suspended) {
                        str2 = str;
                        pair = pair22;
                        objD3 = objD2;
                        num2 = (Integer) objD3;
                        if (num2 == null) {
                        }
                    }
                    return coroutine_suspended;
                } catch (CancellationException e5) {
                    e = e5;
                    str2 = str5;
                }
            } else {
                if (i3 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pair = (Pair) regionCheckedRecommendationRequest$execute$1.L$5;
                str2 = (String) regionCheckedRecommendationRequest$execute$1.L$0;
                try {
                    ResultKt.throwOnFailure(objD3);
                    num2 = (Integer) objD3;
                    if (num2 == null) {
                        return TuplesKt.to(null, Boxing.boxInt(num2.intValue()));
                    }
                    AnalyzeResult analyzeResult3 = (AnalyzeResult) pair.getFirst();
                    if (analyzeResult3 != null) {
                        JobKt.ensureActive(regionCheckedRecommendationRequest$execute$1.getContext());
                        if (!this.saveResult.invoke(analyzeResult3, str2).booleanValue()) {
                            this.clearCache.invoke(str2);
                            return TuplesKt.to(null, Boxing.boxInt(RequestConstant.TYPE_PROFILE_REQUEST));
                        }
                        JobKt.ensureActive(regionCheckedRecommendationRequest$execute$1.getContext());
                        Integer numC = c(str2);
                        if (numC != null) {
                            return TuplesKt.to(null, Boxing.boxInt(numC.intValue()));
                        }
                    }
                    return pair;
                } catch (CancellationException e6) {
                    e = e6;
                }
            }
            this.clearCache.invoke(str2);
            throw e;
        }
        i = regionCheckedRecommendationRequest$execute$1.I$0;
        function2 = (Function2) regionCheckedRecommendationRequest$execute$1.L$2;
        function1 = (Function1) regionCheckedRecommendationRequest$execute$1.L$1;
        str = (String) regionCheckedRecommendationRequest$execute$1.L$0;
        ResultKt.throwOnFailure(objD3);
        Integer num3 = (Integer) objD3;
        if (num3 != null) {
            return TuplesKt.to(null, Boxing.boxInt(num3.intValue()));
        }
        analyzeResultInvoke = this.readCache.invoke(str);
        if (i != 0 && analyzeResultInvoke != null && analyzeResultInvoke.getDeviceUpdateTime() == i) {
            JobKt.ensureActive(regionCheckedRecommendationRequest$execute$1.getContext());
            Integer numC2 = c(str);
            return numC2 != null ? TuplesKt.to(null, Boxing.boxInt(numC2.intValue())) : TuplesKt.to(analyzeResultInvoke, Boxing.boxInt(1));
        }
        regionCheckedRecommendationRequest$execute$1.L$0 = str;
        regionCheckedRecommendationRequest$execute$1.L$1 = SpillingKt.nullOutSpilledVariable(function1);
        regionCheckedRecommendationRequest$execute$1.L$2 = function2;
        regionCheckedRecommendationRequest$execute$1.L$3 = SpillingKt.nullOutSpilledVariable(analyzeResultInvoke);
        regionCheckedRecommendationRequest$execute$1.I$0 = i;
        regionCheckedRecommendationRequest$execute$1.label = 2;
        objInvoke = function1.invoke(regionCheckedRecommendationRequest$execute$1);
        if (objInvoke == coroutine_suspended) {
            return coroutine_suspended;
        }
        Function2<? super P, ? super Continuation<? super Pair<AnalyzeResult, Integer>>, ? extends Object> function24 = function2;
        function12 = function1;
        function22 = function24;
        regionCheckedRecommendationRequest$execute$1.L$0 = str;
        regionCheckedRecommendationRequest$execute$1.L$1 = SpillingKt.nullOutSpilledVariable(function12);
        regionCheckedRecommendationRequest$execute$1.L$2 = function22;
        regionCheckedRecommendationRequest$execute$1.L$3 = SpillingKt.nullOutSpilledVariable(analyzeResultInvoke);
        regionCheckedRecommendationRequest$execute$1.L$4 = objInvoke;
        regionCheckedRecommendationRequest$execute$1.I$0 = i;
        regionCheckedRecommendationRequest$execute$1.label = 3;
        objD = d(str, regionCheckedRecommendationRequest$execute$1);
        if (objD != coroutine_suspended) {
        }
    }

    public final Integer c(String requestScope) {
        if (!Intrinsics.areEqual(this.currentScope.invoke(), requestScope)) {
            this.clearCache.invoke(requestScope);
            return Integer.valueOf(RequestConstant.TYPE_PROFILE_REQUEST);
        }
        if (!this.isCloudSyncClosed.invoke().booleanValue()) {
            return null;
        }
        this.clearCache.invoke(requestScope);
        return 4;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, Continuation<? super Integer> continuation) {
        RegionCheckedRecommendationRequest$preflight$1 regionCheckedRecommendationRequest$preflight$1;
        if (continuation instanceof RegionCheckedRecommendationRequest$preflight$1) {
            regionCheckedRecommendationRequest$preflight$1 = (RegionCheckedRecommendationRequest$preflight$1) continuation;
            int i = regionCheckedRecommendationRequest$preflight$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                regionCheckedRecommendationRequest$preflight$1.label = i - Integer.MIN_VALUE;
            } else {
                regionCheckedRecommendationRequest$preflight$1 = new RegionCheckedRecommendationRequest$preflight$1(this, continuation);
            }
        }
        Object objInvoke = regionCheckedRecommendationRequest$preflight$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = regionCheckedRecommendationRequest$preflight$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            JobKt.ensureActive(regionCheckedRecommendationRequest$preflight$1.getContext());
            Integer numC = c(str);
            if (numC != null) {
                return Boxing.boxInt(numC.intValue());
            }
            Function1<Continuation<? super AiCoachRegionState>, Object> function1 = this.checkRegion;
            regionCheckedRecommendationRequest$preflight$1.L$0 = str;
            regionCheckedRecommendationRequest$preflight$1.label = 1;
            objInvoke = function1.invoke(regionCheckedRecommendationRequest$preflight$1);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) regionCheckedRecommendationRequest$preflight$1.L$0;
            ResultKt.throwOnFailure(objInvoke);
        }
        AiCoachRegionState aiCoachRegionState = (AiCoachRegionState) objInvoke;
        JobKt.ensureActive(regionCheckedRecommendationRequest$preflight$1.getContext());
        Integer numC2 = c(str);
        if (numC2 != null) {
            return Boxing.boxInt(numC2.intValue());
        }
        if (aiCoachRegionState == AiCoachRegionState.AVAILABLE) {
            return null;
        }
        this.clearCache.invoke(str);
        return aiCoachRegionState == AiCoachRegionState.DISABLED ? Boxing.boxInt(-1001) : Boxing.boxInt(RequestConstant.TYPE_PROFILE_REQUEST);
    }
}
