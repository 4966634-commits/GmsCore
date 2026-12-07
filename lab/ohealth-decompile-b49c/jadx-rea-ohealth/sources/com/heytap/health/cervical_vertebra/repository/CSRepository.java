package com.heytap.health.cervical_vertebra.repository;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.cervical_vertebra.bean.CSData;
import com.heytap.health.cervical_vertebra.bean.CSStatData;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i55;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000b\u0010\fJ.\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000e\u0010\fJ9\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/cervical_vertebra/repository/CSRepository;", "", "<init>", "()V", "", "type", "", "startTime", "endTime", "", "Lcom/heytap/health/cervical_vertebra/bean/CSStatData;", "b", "(IJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/cervical_vertebra/bean/CSData;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "dataList", "c", "(JJLjava/util/List;I)Ljava/util/List;", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CSRepository {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r12v2, types: [T, java.util.ArrayList] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int i, long j, long j2, @NotNull Continuation<? super List<CSData>> continuation) {
        CSRepository$fetchCSData$1 cSRepository$fetchCSData$1;
        Ref.ObjectRef objectRef;
        if (continuation instanceof CSRepository$fetchCSData$1) {
            cSRepository$fetchCSData$1 = (CSRepository$fetchCSData$1) continuation;
            int i2 = cSRepository$fetchCSData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cSRepository$fetchCSData$1.label = i2 - Integer.MIN_VALUE;
            } else {
                cSRepository$fetchCSData$1 = new CSRepository$fetchCSData$1(this, continuation);
            }
        }
        Object obj = cSRepository$fetchCSData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = cSRepository$fetchCSData$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = new ArrayList();
            CoroutineDispatcher io2 = Dispatchers.getIO();
            CSRepository$fetchCSData$2 cSRepository$fetchCSData$2 = new CSRepository$fetchCSData$2(j, j2, i, objectRef2, null);
            cSRepository$fetchCSData$1.L$0 = objectRef2;
            cSRepository$fetchCSData$1.I$0 = i;
            cSRepository$fetchCSData$1.J$0 = j;
            cSRepository$fetchCSData$1.J$1 = j2;
            cSRepository$fetchCSData$1.label = 1;
            if (BuildersKt.withContext(io2, cSRepository$fetchCSData$2, cSRepository$fetchCSData$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef = objectRef2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) cSRepository$fetchCSData$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return objectRef.element;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(int i, long j, long j2, @NotNull Continuation<? super List<CSStatData>> continuation) {
        CSRepository$fetchCSStatData$1 cSRepository$fetchCSStatData$1;
        List list;
        if (continuation instanceof CSRepository$fetchCSStatData$1) {
            cSRepository$fetchCSStatData$1 = (CSRepository$fetchCSStatData$1) continuation;
            int i2 = cSRepository$fetchCSStatData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cSRepository$fetchCSStatData$1.label = i2 - Integer.MIN_VALUE;
            } else {
                cSRepository$fetchCSStatData$1 = new CSRepository$fetchCSStatData$1(this, continuation);
            }
        }
        CSRepository$fetchCSStatData$1 cSRepository$fetchCSStatData$12 = cSRepository$fetchCSStatData$1;
        Object obj = cSRepository$fetchCSStatData$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = cSRepository$fetchCSStatData$12.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            cSRepository$fetchCSStatData$12.L$0 = arrayList;
            cSRepository$fetchCSStatData$12.I$0 = i;
            cSRepository$fetchCSStatData$12.J$0 = j;
            cSRepository$fetchCSStatData$12.J$1 = j2;
            cSRepository$fetchCSStatData$12.label = 1;
            Object objA = a(i, j, j2, cSRepository$fetchCSStatData$12);
            if (objA != coroutine_suspended) {
                obj = objA;
                list = arrayList;
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List list2 = (List) cSRepository$fetchCSStatData$12.L$0;
            ResultKt.throwOnFailure(obj);
            return list2;
        }
        j2 = cSRepository$fetchCSStatData$12.J$1;
        j = cSRepository$fetchCSStatData$12.J$0;
        i = cSRepository$fetchCSStatData$12.I$0;
        list = (List) cSRepository$fetchCSStatData$12.L$0;
        ResultKt.throwOnFailure(obj);
        List list3 = (List) obj;
        CoroutineDispatcher io2 = Dispatchers.getIO();
        CSRepository$fetchCSStatData$2 cSRepository$fetchCSStatData$2 = new CSRepository$fetchCSStatData$2(list3, list, null);
        cSRepository$fetchCSStatData$12.L$0 = list;
        cSRepository$fetchCSStatData$12.L$1 = SpillingKt.nullOutSpilledVariable(list3);
        cSRepository$fetchCSStatData$12.I$0 = i;
        cSRepository$fetchCSStatData$12.J$0 = j;
        cSRepository$fetchCSStatData$12.J$1 = j2;
        cSRepository$fetchCSStatData$12.label = 2;
        return BuildersKt.withContext(io2, cSRepository$fetchCSStatData$2, cSRepository$fetchCSStatData$12) == coroutine_suspended ? coroutine_suspended : list;
    }

    @NotNull
    public final List<CSData> c(long startTime, long endTime, @NotNull List<CSData> dataList, int type) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        f2b.o("CSRepository", "startTime" + i55.a(startTime, "yyyy-MM-dd HH:mm:ss"));
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(endTime), ZoneId.systemDefault());
        LocalDateTime localDateTimeAtStartOfDay = LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), ZoneId.systemDefault()).toLocalDate().atStartOfDay();
        int totalMonths = type == 2 ? (int) (Period.between(localDateTimeAtStartOfDay.toLocalDate().withDayOfMonth(1), localDateTimeOfInstant.toLocalDate().withDayOfMonth(1)).toTotalMonths() + 1) : ((int) Math.ceil((localDateTimeOfInstant.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - localDateTimeAtStartOfDay.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()) / 86400000)) + 1;
        ArrayList arrayList = new ArrayList(totalMonths);
        for (int i = 0; i < totalMonths; i++) {
            CSData cSData = new CSData(0L, 0, 0, 0, 0, 0, 0, 0, 255, null);
            cSData.setDate(type == 2 ? localDateTimeAtStartOfDay.plusMonths(i).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() : localDateTimeAtStartOfDay.plusDays(i).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
            arrayList.add(cSData);
        }
        for (CSData cSData2 : dataList) {
            arrayList.set((int) (type == 2 ? Period.between(localDateTimeAtStartOfDay.toLocalDate().withDayOfMonth(1), LocalDateTime.ofInstant(Instant.ofEpochMilli(cSData2.getDate()), ZoneId.systemDefault()).toLocalDate().withDayOfMonth(1)).toTotalMonths() : Math.ceil((r8.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - localDateTimeAtStartOfDay.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()) / 86400000)), cSData2);
        }
        return arrayList;
    }
}
