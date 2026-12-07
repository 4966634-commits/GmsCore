package com.heytap.sports.home.frag.badminton;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.MetadataUnit;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.oplus.aiunit.vision.fw8;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\t\u0010\nJ \u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\rH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0086@¢\u0006\u0004\b\u0012\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/heytap/sports/home/frag/badminton/BadmintonHomeRepo;", "", "<init>", "()V", "", "startTime", "endTime", "Lkotlin/Pair;", "", "c", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/ArrayList;", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "Lkotlin/collections/ArrayList;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/heytap/databaseengine/model/MetadataUnit;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBadmintonHomeRepo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BadmintonHomeRepo.kt\ncom/heytap/sports/home/frag/badminton/BadmintonHomeRepo\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,187:1\n1869#2,2:188\n*S KotlinDebug\n*F\n+ 1 BadmintonHomeRepo.kt\ncom/heytap/sports/home/frag/badminton/BadmintonHomeRepo\n*L\n59#1:188,2\n*E\n"})
/* loaded from: classes7.dex */
public final class BadmintonHomeRepo {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(@NotNull Continuation<? super List<MetadataUnit>> continuation) {
        BadmintonHomeRepo$getLatestAdvanceRecord$1 badmintonHomeRepo$getLatestAdvanceRecord$1;
        if (continuation instanceof BadmintonHomeRepo$getLatestAdvanceRecord$1) {
            badmintonHomeRepo$getLatestAdvanceRecord$1 = (BadmintonHomeRepo$getLatestAdvanceRecord$1) continuation;
            int i = badmintonHomeRepo$getLatestAdvanceRecord$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                badmintonHomeRepo$getLatestAdvanceRecord$1.label = i - Integer.MIN_VALUE;
            } else {
                badmintonHomeRepo$getLatestAdvanceRecord$1 = new BadmintonHomeRepo$getLatestAdvanceRecord$1(this, continuation);
            }
        }
        Object objWithContext = badmintonHomeRepo$getLatestAdvanceRecord$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = badmintonHomeRepo$getLatestAdvanceRecord$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineContext coroutineContextB = fw8.a.b("BadmintonHom");
            BadmintonHomeRepo$getLatestAdvanceRecord$dataList$1 badmintonHomeRepo$getLatestAdvanceRecord$dataList$1 = new BadmintonHomeRepo$getLatestAdvanceRecord$dataList$1(null);
            badmintonHomeRepo$getLatestAdvanceRecord$1.label = 1;
            objWithContext = BuildersKt.withContext(coroutineContextB, badmintonHomeRepo$getLatestAdvanceRecord$dataList$1, badmintonHomeRepo$getLatestAdvanceRecord$1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        return (List) objWithContext;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(@NotNull Continuation<? super ArrayList<TrackMetadataStat>> continuation) {
        BadmintonHomeRepo$getLatestRecord$1 badmintonHomeRepo$getLatestRecord$1;
        if (continuation instanceof BadmintonHomeRepo$getLatestRecord$1) {
            badmintonHomeRepo$getLatestRecord$1 = (BadmintonHomeRepo$getLatestRecord$1) continuation;
            int i = badmintonHomeRepo$getLatestRecord$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                badmintonHomeRepo$getLatestRecord$1.label = i - Integer.MIN_VALUE;
            } else {
                badmintonHomeRepo$getLatestRecord$1 = new BadmintonHomeRepo$getLatestRecord$1(this, continuation);
            }
        }
        Object objWithContext = badmintonHomeRepo$getLatestRecord$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = badmintonHomeRepo$getLatestRecord$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineContext coroutineContextB = fw8.a.b("BadmintonHom");
            BadmintonHomeRepo$getLatestRecord$dataList$1 badmintonHomeRepo$getLatestRecord$dataList$1 = new BadmintonHomeRepo$getLatestRecord$dataList$1(null);
            badmintonHomeRepo$getLatestRecord$1.label = 1;
            objWithContext = BuildersKt.withContext(coroutineContextB, badmintonHomeRepo$getLatestRecord$dataList$1, badmintonHomeRepo$getLatestRecord$1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        ArrayList arrayList = (ArrayList) objWithContext;
        ArrayList arrayList2 = new ArrayList();
        if (!arrayList.isEmpty()) {
            arrayList2.add(arrayList.get(0));
        }
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(long j, long j2, @NotNull Continuation<? super Pair<Integer, Integer>> continuation) {
        BadmintonHomeRepo$queryTotalStatByTimeRange$1 badmintonHomeRepo$queryTotalStatByTimeRange$1;
        if (continuation instanceof BadmintonHomeRepo$queryTotalStatByTimeRange$1) {
            badmintonHomeRepo$queryTotalStatByTimeRange$1 = (BadmintonHomeRepo$queryTotalStatByTimeRange$1) continuation;
            int i = badmintonHomeRepo$queryTotalStatByTimeRange$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                badmintonHomeRepo$queryTotalStatByTimeRange$1.label = i - Integer.MIN_VALUE;
            } else {
                badmintonHomeRepo$queryTotalStatByTimeRange$1 = new BadmintonHomeRepo$queryTotalStatByTimeRange$1(this, continuation);
            }
        }
        Object objWithContext = badmintonHomeRepo$queryTotalStatByTimeRange$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = badmintonHomeRepo$queryTotalStatByTimeRange$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineContext coroutineContextB = fw8.a.b("BadmintonHom");
            BadmintonHomeRepo$queryTotalStatByTimeRange$dataList$1 badmintonHomeRepo$queryTotalStatByTimeRange$dataList$1 = new BadmintonHomeRepo$queryTotalStatByTimeRange$dataList$1(j, j2, null);
            badmintonHomeRepo$queryTotalStatByTimeRange$1.J$0 = j;
            badmintonHomeRepo$queryTotalStatByTimeRange$1.J$1 = j2;
            badmintonHomeRepo$queryTotalStatByTimeRange$1.label = 1;
            objWithContext = BuildersKt.withContext(coroutineContextB, badmintonHomeRepo$queryTotalStatByTimeRange$dataList$1, badmintonHomeRepo$queryTotalStatByTimeRange$1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        int value = 0;
        int value2 = 0;
        for (MetadataUnit metadataUnit : (ArrayList) objWithContext) {
            int type = metadataUnit.getType();
            if (type == 600028) {
                value2 = (int) metadataUnit.getValue();
            } else if (type == 600030) {
                value = (int) metadataUnit.getValue();
            }
        }
        return TuplesKt.to(Boxing.boxInt(value), Boxing.boxInt(value2));
    }
}
