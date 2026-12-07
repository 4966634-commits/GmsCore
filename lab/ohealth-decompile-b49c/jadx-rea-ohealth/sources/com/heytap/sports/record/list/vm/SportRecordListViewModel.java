package com.heytap.sports.record.list.vm;

import android.content.Context;
import android.content.res.Resources;
import android.text.format.DateUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.MetadataUnit;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.sporthealth.blib.data.NetResult;
import com.heytap.sports.R$string;
import com.heytap.sports.record.list.bean.RecordStatisticsBean;
import com.heytap.sports.record.list.bean.SportModeValueType;
import com.heytap.sports.record.list.model.SportRecordListRepository;
import com.oplus.aiunit.vision.bfk;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.cwk;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.eek;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fek;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.z45;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 D2\u00020\u0001:\u0001EB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0004\b\t\u0010\u0007J\u001a\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u0014\u0010\u000eJ(\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0016H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ:\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u001e2\u0006\u0010\u000f\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\b¢\u0006\u0004\b#\u0010$J9\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020)0(2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010'\u001a\u00020\f2\u0006\u0010!\u001a\u00020\f¢\u0006\u0004\b*\u0010+J'\u0010/\u001a\u00020.2\u0006\u0010&\u001a\u00020%2\u0006\u0010,\u001a\u00020\u00172\b\u0010-\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b/\u00100J,\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016022\u0006\u0010\u000f\u001a\u00020\n2\u0006\u00101\u001a\u00020\nH\u0082@¢\u0006\u0004\b3\u00104J\u0018\u00105\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\nH\u0082@¢\u0006\u0004\b5\u0010\u000eJ\u0017\u00107\u001a\u0002062\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b7\u00108R\u0016\u0010:\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00105R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010@¨\u0006F"}, d2 = {"Lcom/heytap/sports/record/list/vm/SportRecordListViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "Landroidx/lifecycle/MutableLiveData;", "Lcom/oplus/aiunit/vision/eek;", "D", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/heytap/sports/record/list/bean/RecordStatisticsBean;", "x", "", "sportType", "", "w", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sportMode", "loadDateTime", "", "K", "(ILjava/lang/Long;)V", "N", "dateTime", "", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "H", "(IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", UserInfo.SEX_FEMALE, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startTime", "endTime", "", "G", "(ILjava/lang/Long;Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data", "Lcom/oplus/aiunit/vision/fek;", "y", "(Lcom/heytap/sports/record/list/bean/RecordStatisticsBean;)Lcom/oplus/aiunit/vision/fek;", "Landroid/content/Context;", "context", "time", "Lkotlin/Pair;", "", "z", "(Landroid/content/Context;IJJ)Lkotlin/Pair;", "record", "bestRecordStat", "Lcom/oplus/aiunit/vision/qdk;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Landroid/content/Context;Lcom/heytap/databaseengine/model/TrackMetadataStat;Lcom/heytap/sports/record/list/bean/RecordStatisticsBean;)Lcom/oplus/aiunit/vision/qdk;", "anchor", "Lcom/heytap/sporthealth/blib/data/NetResult;", "M", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "I", "Lcom/heytap/sports/record/list/bean/SportModeValueType;", ExifInterface.LONGITUDE_EAST, "(I)Lcom/heytap/sports/record/list/bean/SportModeValueType;", "j", "mCurrentPage", "Lcom/heytap/sports/record/list/model/SportRecordListRepository;", "k", "Lcom/heytap/sports/record/list/model/SportRecordListRepository;", "mRepository", CmcdData.STREAM_TYPE_LIVE, "Landroidx/lifecycle/MutableLiveData;", "mSportListDataLiveData", CmcdData.OBJECT_TYPE_MANIFEST, "mHeaderStatLiveData", "n", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportRecordListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRecordListViewModel.kt\ncom/heytap/sports/record/list/vm/SportRecordListViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,524:1\n360#2,7:525\n1563#2:532\n1634#2,3:533\n1869#2,2:536\n*S KotlinDebug\n*F\n+ 1 SportRecordListViewModel.kt\ncom/heytap/sports/record/list/vm/SportRecordListViewModel\n*L\n136#1:525,7\n240#1:532\n240#1:533,3\n287#1:536,2\n*E\n"})
/* loaded from: classes7.dex */
public final class SportRecordListViewModel extends BaseViewModel {
    public static final int o = 8;

    /* renamed from: j, reason: from kotlin metadata */
    public int mCurrentPage = 1;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final SportRecordListRepository mRepository = new SportRecordListRepository();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<eek> mSportListDataLiveData = new MutableLiveData<>();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<RecordStatisticsBean> mHeaderStatLiveData = new MutableLiveData<>();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SportModeValueType.values().length];
            try {
                iArr[SportModeValueType.DistanceKm.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SportModeValueType.SwimDistanceM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SportModeValueType.RunAmount.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SportModeValueType.Duration.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.String] */
    public static final Unit B(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, String str, Object valueStr, double d, String result) {
        Intrinsics.checkNotNullParameter(valueStr, "valueStr");
        Intrinsics.checkNotNullParameter(result, "result");
        objectRef.element = valueStr.toString();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        ?? r02 = String.format(result, Arrays.copyOf(new Object[]{str, valueStr}, 2));
        Intrinsics.checkNotNullExpressionValue(r02, "format(...)");
        objectRef2.element = r02;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Object, java.lang.String] */
    public static final Unit C(Ref.ObjectRef objectRef, Object valueStr, double d, String result) {
        Intrinsics.checkNotNullParameter(valueStr, "valueStr");
        Intrinsics.checkNotNullParameter(result, "result");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        ?? r1 = String.format(result, Arrays.copyOf(new Object[]{valueStr}, 1));
        Intrinsics.checkNotNullExpressionValue(r1, "format(...)");
        objectRef.element = r1;
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void L(SportRecordListViewModel sportRecordListViewModel, int i, Long l, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            l = null;
        }
        sportRecordListViewModel.K(i, l);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    @org.jetbrains.annotations.NotNull
    public final com.oplus.aiunit.vision.SportItemUiInfo A(@org.jetbrains.annotations.NotNull android.content.Context r27, @org.jetbrains.annotations.NotNull com.heytap.databaseengine.model.TrackMetadataStat r28, @org.jetbrains.annotations.Nullable com.heytap.sports.record.list.bean.RecordStatisticsBean r29) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.sports.record.list.vm.SportRecordListViewModel.A(android.content.Context, com.heytap.databaseengine.model.TrackMetadataStat, com.heytap.sports.record.list.bean.RecordStatisticsBean):com.oplus.aiunit.vision.qdk");
    }

    @NotNull
    public final MutableLiveData<eek> D() {
        return this.mSportListDataLiveData;
    }

    public final SportModeValueType E(int sportMode) {
        return SetsKt.setOf((Object[]) new Integer[]{501, 502, 503, 504}).contains(Integer.valueOf(sportMode)) ? SportModeValueType.Duration : sportMode == 905 ? SportModeValueType.DistanceKm : (bfk.h(sportMode) || bfk.i(sportMode) || bfk.m(sportMode)) ? SportModeValueType.DistanceKm : bfk.l(sportMode) ? SportModeValueType.SwimDistanceM : bfk.j(sportMode) ? SportModeValueType.RunAmount : SportModeValueType.Duration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:23:0x012c, B:26:0x013e], limit reached: 30 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x011f -> B:21:0x0124). Please report as a decompilation issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object F(@NotNull Continuation<? super List<Long>> continuation) {
        SportRecordListViewModel$loadBestRunRecords$1 sportRecordListViewModel$loadBestRunRecords$1;
        List list;
        Object obj;
        Object obj2;
        int i;
        Iterator it;
        ArrayList arrayList;
        int i2;
        MetadataUnit metadataUnit;
        if (continuation instanceof SportRecordListViewModel$loadBestRunRecords$1) {
            sportRecordListViewModel$loadBestRunRecords$1 = (SportRecordListViewModel$loadBestRunRecords$1) continuation;
            int i3 = sportRecordListViewModel$loadBestRunRecords$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sportRecordListViewModel$loadBestRunRecords$1.label = i3 - Integer.MIN_VALUE;
            } else {
                sportRecordListViewModel$loadBestRunRecords$1 = new SportRecordListViewModel$loadBestRunRecords$1(this, continuation);
            }
        }
        Object obj3 = sportRecordListViewModel$loadBestRunRecords$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = sportRecordListViewModel$loadBestRunRecords$1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj3);
            List listListOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Boxing.boxInt(600027), Boxing.boxInt(4)), TuplesKt.to(Boxing.boxInt(600020), Boxing.boxInt(5)), TuplesKt.to(Boxing.boxInt(600030), Boxing.boxInt(4))});
            List list2 = listListOf;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it2 = list2.iterator();
            list = listListOf;
            obj = list2;
            obj2 = obj;
            i = 0;
            it = it2;
            arrayList = arrayList2;
            i2 = 0;
            if (it.hasNext()) {
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = sportRecordListViewModel$loadBestRunRecords$1.I$1;
            i2 = sportRecordListViewModel$loadBestRunRecords$1.I$0;
            ?? r8 = (Collection) sportRecordListViewModel$loadBestRunRecords$1.L$7;
            Iterator it3 = (Iterator) sportRecordListViewModel$loadBestRunRecords$1.L$4;
            ?? r10 = (Collection) sportRecordListViewModel$loadBestRunRecords$1.L$3;
            Object obj4 = (Iterable) sportRecordListViewModel$loadBestRunRecords$1.L$2;
            Object obj5 = (Iterable) sportRecordListViewModel$loadBestRunRecords$1.L$1;
            List list3 = (List) sportRecordListViewModel$loadBestRunRecords$1.L$0;
            ResultKt.throwOnFailure(obj3);
            ArrayList arrayList3 = r8;
            arrayList = r10;
            obj = obj4;
            obj2 = obj5;
            list = list3;
            List list4 = (List) ((NetResult) obj3).body;
            arrayList3.add((list4 != null || (metadataUnit = (MetadataUnit) CollectionsKt.getOrNull(list4, 0)) == null) ? null : Boxing.boxLong((long) metadataUnit.getValue()));
            it = it3;
            if (it.hasNext()) {
                Object next = it.next();
                Pair pair = (Pair) next;
                SportRecordListRepository sportRecordListRepository = this.mRepository;
                long jCurrentTimeMillis = System.currentTimeMillis();
                Map mapMapOf = MapsKt.mapOf(TuplesKt.to(pair.getFirst(), pair.getSecond()));
                sportRecordListViewModel$loadBestRunRecords$1.L$0 = SpillingKt.nullOutSpilledVariable(list);
                sportRecordListViewModel$loadBestRunRecords$1.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
                sportRecordListViewModel$loadBestRunRecords$1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                sportRecordListViewModel$loadBestRunRecords$1.L$3 = arrayList;
                sportRecordListViewModel$loadBestRunRecords$1.L$4 = it;
                sportRecordListViewModel$loadBestRunRecords$1.L$5 = SpillingKt.nullOutSpilledVariable(next);
                sportRecordListViewModel$loadBestRunRecords$1.L$6 = SpillingKt.nullOutSpilledVariable(pair);
                sportRecordListViewModel$loadBestRunRecords$1.L$7 = arrayList;
                sportRecordListViewModel$loadBestRunRecords$1.I$0 = i2;
                sportRecordListViewModel$loadBestRunRecords$1.I$1 = i;
                sportRecordListViewModel$loadBestRunRecords$1.I$2 = 0;
                sportRecordListViewModel$loadBestRunRecords$1.label = 1;
                SportRecordListViewModel$loadBestRunRecords$1 sportRecordListViewModel$loadBestRunRecords$12 = sportRecordListViewModel$loadBestRunRecords$1;
                Object objD = SportRecordListRepository.d(sportRecordListRepository, 100, 0L, jCurrentTimeMillis, mapMapOf, 8, null, 0, sportRecordListViewModel$loadBestRunRecords$12, 96, null);
                if (objD == coroutine_suspended) {
                    return coroutine_suspended;
                }
                it3 = it;
                obj3 = objD;
                arrayList3 = arrayList;
                sportRecordListViewModel$loadBestRunRecords$1 = sportRecordListViewModel$loadBestRunRecords$12;
                List list42 = (List) ((NetResult) obj3).body;
                arrayList3.add((list42 != null || (metadataUnit = (MetadataUnit) CollectionsKt.getOrNull(list42, 0)) == null) ? null : Boxing.boxLong((long) metadataUnit.getValue()));
                it = it3;
                if (it.hasNext()) {
                    return arrayList;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(int i, @Nullable Long l, @Nullable Long l2, @NotNull Continuation<? super Map<Long, Long>> continuation) {
        SportRecordListViewModel$loadGroupTitle$1 sportRecordListViewModel$loadGroupTitle$1;
        if (continuation instanceof SportRecordListViewModel$loadGroupTitle$1) {
            sportRecordListViewModel$loadGroupTitle$1 = (SportRecordListViewModel$loadGroupTitle$1) continuation;
            int i2 = sportRecordListViewModel$loadGroupTitle$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sportRecordListViewModel$loadGroupTitle$1.label = i2 - Integer.MIN_VALUE;
            } else {
                sportRecordListViewModel$loadGroupTitle$1 = new SportRecordListViewModel$loadGroupTitle$1(this, continuation);
            }
        }
        SportRecordListViewModel$loadGroupTitle$1 sportRecordListViewModel$loadGroupTitle$12 = sportRecordListViewModel$loadGroupTitle$1;
        Object objD = sportRecordListViewModel$loadGroupTitle$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = sportRecordListViewModel$loadGroupTitle$12.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objD);
            if (l == null || l2 == null) {
                return null;
            }
            LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(l.longValue()), ZoneId.systemDefault()).toLocalDate();
            Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
            long jN = z45.n(z45.o(localDate));
            LocalDate localDate2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(l2.longValue()), ZoneId.systemDefault()).toLocalDate();
            Intrinsics.checkNotNullExpressionValue(localDate2, "toLocalDate(...)");
            LocalDate localDatePlusMonths = z45.o(localDate2).plusMonths(1L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusMonths, "plusMonths(...)");
            long jN2 = z45.n(localDatePlusMonths) - 1;
            int i4 = b.$EnumSwitchMapping$0[E(i).ordinal()];
            int i5 = 600027;
            if (i4 != 1 && i4 != 2 && i4 != 3) {
                if (i4 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                i5 = 600030;
            }
            SportRecordListRepository sportRecordListRepository = this.mRepository;
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to(Boxing.boxInt(i5), Boxing.boxInt(1)));
            sportRecordListViewModel$loadGroupTitle$12.L$0 = SpillingKt.nullOutSpilledVariable(l);
            sportRecordListViewModel$loadGroupTitle$12.L$1 = SpillingKt.nullOutSpilledVariable(l2);
            sportRecordListViewModel$loadGroupTitle$12.I$0 = i;
            sportRecordListViewModel$loadGroupTitle$12.J$0 = jN;
            sportRecordListViewModel$loadGroupTitle$12.J$1 = jN2;
            sportRecordListViewModel$loadGroupTitle$12.I$1 = i5;
            sportRecordListViewModel$loadGroupTitle$12.label = 1;
            objD = SportRecordListRepository.d(sportRecordListRepository, i, jN, jN2, mapMapOf, 6, null, 0, sportRecordListViewModel$loadGroupTitle$12, 96, null);
            if (objD == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objD);
        }
        HashMap map = new HashMap();
        List<MetadataUnit> list = (List) ((NetResult) objD).body;
        if (list != null) {
            for (MetadataUnit metadataUnit : list) {
                LocalDate localDate3 = LocalDateTime.ofInstant(Instant.ofEpochMilli(metadataUnit.getStartTimestamp()), ZoneId.systemDefault()).toLocalDate();
                f2b.n("loadGroupTitle() month=" + localDate3 + "; value=" + metadataUnit.getValue());
                Intrinsics.checkNotNull(localDate3);
                map.put(Boxing.boxLong(z45.n(z45.o(localDate3))), Boxing.boxLong((long) metadataUnit.getValue()));
            }
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object H(int i, long j, @NotNull Continuation<? super List<? extends TrackMetadataStat>> continuation) {
        SportRecordListViewModel$loadMoreDataUntilDate$1 sportRecordListViewModel$loadMoreDataUntilDate$1;
        List list;
        List list2;
        List listEmptyList;
        List list3;
        List list4;
        if (continuation instanceof SportRecordListViewModel$loadMoreDataUntilDate$1) {
            sportRecordListViewModel$loadMoreDataUntilDate$1 = (SportRecordListViewModel$loadMoreDataUntilDate$1) continuation;
            int i2 = sportRecordListViewModel$loadMoreDataUntilDate$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sportRecordListViewModel$loadMoreDataUntilDate$1.label = i2 - Integer.MIN_VALUE;
            } else {
                sportRecordListViewModel$loadMoreDataUntilDate$1 = new SportRecordListViewModel$loadMoreDataUntilDate$1(this, continuation);
            }
        }
        Object objM = sportRecordListViewModel$loadMoreDataUntilDate$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = sportRecordListViewModel$loadMoreDataUntilDate$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objM);
            f2b.c("SportRecordListViewModel", "递归查询 currentPage:" + this.mCurrentPage);
            int i4 = (this.mCurrentPage - 1) * 30;
            sportRecordListViewModel$loadMoreDataUntilDate$1.I$0 = i;
            sportRecordListViewModel$loadMoreDataUntilDate$1.J$0 = j;
            sportRecordListViewModel$loadMoreDataUntilDate$1.label = 1;
            objM = M(i, i4, sportRecordListViewModel$loadMoreDataUntilDate$1);
            if (objM != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list2 = (List) sportRecordListViewModel$loadMoreDataUntilDate$1.L$0;
                ResultKt.throwOnFailure(objM);
                List list5 = (List) objM;
                return list5 == null ? CollectionsKt.plus((Collection) list2, (Iterable) list5) : list2;
            }
            list4 = (List) sportRecordListViewModel$loadMoreDataUntilDate$1.L$1;
            list3 = (List) sportRecordListViewModel$loadMoreDataUntilDate$1.L$0;
            ResultKt.throwOnFailure(objM);
            listEmptyList = (List) ((NetResult) objM).body;
            if (listEmptyList != null || listEmptyList.isEmpty()) {
                listEmptyList = list4;
            }
            list = list3;
            return CollectionsKt.plus((Collection) list, (Iterable) listEmptyList);
        }
        j = sportRecordListViewModel$loadMoreDataUntilDate$1.J$0;
        i = sportRecordListViewModel$loadMoreDataUntilDate$1.I$0;
        ResultKt.throwOnFailure(objM);
        list = (List) ((NetResult) objM).body;
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (((TrackMetadataStat) CollectionsKt.last(list)).getStartTimestamp() <= j) {
            Iterator it = list.iterator();
            int i5 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i5 = -1;
                    break;
                }
                if (((TrackMetadataStat) it.next()).getStartTimestamp() <= j) {
                    break;
                }
                i5++;
            }
            listEmptyList = CollectionsKt.emptyList();
            if (list.size() - i5 > 8) {
                int i6 = this.mCurrentPage + 1;
                this.mCurrentPage = i6;
                f2b.c("SportRecordListViewModel", "递归查询 loadMoreOnce currentPage:" + i6);
                int i7 = (this.mCurrentPage - 1) * 30;
                sportRecordListViewModel$loadMoreDataUntilDate$1.L$0 = list;
                sportRecordListViewModel$loadMoreDataUntilDate$1.L$1 = listEmptyList;
                sportRecordListViewModel$loadMoreDataUntilDate$1.I$0 = i;
                sportRecordListViewModel$loadMoreDataUntilDate$1.J$0 = j;
                sportRecordListViewModel$loadMoreDataUntilDate$1.I$1 = i5;
                sportRecordListViewModel$loadMoreDataUntilDate$1.label = 2;
                Object objM2 = M(i, i7, sportRecordListViewModel$loadMoreDataUntilDate$1);
                if (objM2 != coroutine_suspended) {
                    list3 = list;
                    objM = objM2;
                    list4 = listEmptyList;
                    listEmptyList = (List) ((NetResult) objM).body;
                    if (listEmptyList != null) {
                        listEmptyList = list4;
                        list = list3;
                    }
                }
            }
            return CollectionsKt.plus((Collection) list, (Iterable) listEmptyList);
        }
        this.mCurrentPage++;
        sportRecordListViewModel$loadMoreDataUntilDate$1.L$0 = list;
        sportRecordListViewModel$loadMoreDataUntilDate$1.I$0 = i;
        sportRecordListViewModel$loadMoreDataUntilDate$1.J$0 = j;
        sportRecordListViewModel$loadMoreDataUntilDate$1.label = 3;
        Object objH = H(i, j, sportRecordListViewModel$loadMoreDataUntilDate$1);
        if (objH != coroutine_suspended) {
            objM = objH;
            list2 = list;
            List list52 = (List) objM;
            if (list52 == null) {
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object I(int i, Continuation<? super Unit> continuation) {
        SportRecordListViewModel$loadSportStatData$1 sportRecordListViewModel$loadSportStatData$1;
        int i2;
        int i3;
        Object objD;
        int i4;
        int i5;
        RecordStatisticsBean recordStatisticsBean;
        int i6;
        Object objF;
        MetadataUnit metadataUnit;
        if (continuation instanceof SportRecordListViewModel$loadSportStatData$1) {
            sportRecordListViewModel$loadSportStatData$1 = (SportRecordListViewModel$loadSportStatData$1) continuation;
            int i7 = sportRecordListViewModel$loadSportStatData$1.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                sportRecordListViewModel$loadSportStatData$1.label = i7 - Integer.MIN_VALUE;
            } else {
                sportRecordListViewModel$loadSportStatData$1 = new SportRecordListViewModel$loadSportStatData$1(this, continuation);
            }
        }
        SportRecordListViewModel$loadSportStatData$1 sportRecordListViewModel$loadSportStatData$12 = sportRecordListViewModel$loadSportStatData$1;
        Object obj = sportRecordListViewModel$loadSportStatData$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i8 = sportRecordListViewModel$loadSportStatData$12.label;
        if (i8 == 0) {
            ResultKt.throwOnFailure(obj);
            int i9 = b.$EnumSwitchMapping$0[E(i).ordinal()];
            if (i9 == 1 || i9 == 2 || i9 == 3) {
                i2 = 600027;
            } else {
                if (i9 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                i2 = 600030;
            }
            SportRecordListRepository sportRecordListRepository = this.mRepository;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to(Boxing.boxInt(i2), Boxing.boxInt(1)));
            sportRecordListViewModel$loadSportStatData$12.I$0 = i;
            sportRecordListViewModel$loadSportStatData$12.I$1 = i2;
            sportRecordListViewModel$loadSportStatData$12.label = 1;
            int i10 = i2;
            i3 = 0;
            objD = SportRecordListRepository.d(sportRecordListRepository, i, 0L, jCurrentTimeMillis, mapMapOf, 8, null, 0, sportRecordListViewModel$loadSportStatData$12, 96, null);
            if (objD != coroutine_suspended) {
                i4 = i;
                i5 = i10;
            }
            return coroutine_suspended;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            recordStatisticsBean = (RecordStatisticsBean) sportRecordListViewModel$loadSportStatData$12.L$1;
            ResultKt.throwOnFailure(obj);
            objF = obj;
            i3 = 0;
            i6 = 2;
            List list = (List) objF;
            Long l = (Long) list.get(i3);
            Long l2 = (Long) list.get(1);
            Long l3 = (Long) list.get(i6);
            recordStatisticsBean.setLongestDistance(l == null ? l.longValue() : 0L);
            recordStatisticsBean.setFastAvgPace(l2 == null ? l2.longValue() : 0L);
            recordStatisticsBean.setMaxDuration(l3 != null ? l3.longValue() : 0L);
            this.mHeaderStatLiveData.postValue(recordStatisticsBean);
            return Unit.INSTANCE;
        }
        int i11 = sportRecordListViewModel$loadSportStatData$12.I$1;
        int i12 = sportRecordListViewModel$loadSportStatData$12.I$0;
        ResultKt.throwOnFailure(obj);
        objD = obj;
        i3 = 0;
        i5 = i11;
        i4 = i12;
        List list2 = (List) ((NetResult) objD).body;
        Long lBoxLong = (list2 == null || (metadataUnit = (MetadataUnit) CollectionsKt.getOrNull(list2, i3)) == null) ? null : Boxing.boxLong((long) metadataUnit.getValue());
        RecordStatisticsBean recordStatisticsBean2 = new RecordStatisticsBean(i4, 0L, 0L, 0L, 0L, 0L, 62, null);
        int i13 = i4;
        if (lBoxLong != null) {
            if (i5 == 600027) {
                recordStatisticsBean2.setTotalDistance(lBoxLong.longValue());
            } else if (i5 == 600030) {
                recordStatisticsBean2.setTotalDuration(lBoxLong.longValue());
            }
        }
        if (!bfk.j(i13)) {
            recordStatisticsBean = recordStatisticsBean2;
            this.mHeaderStatLiveData.postValue(recordStatisticsBean);
            return Unit.INSTANCE;
        }
        sportRecordListViewModel$loadSportStatData$12.L$0 = SpillingKt.nullOutSpilledVariable(lBoxLong);
        sportRecordListViewModel$loadSportStatData$12.L$1 = recordStatisticsBean2;
        sportRecordListViewModel$loadSportStatData$12.I$0 = i13;
        sportRecordListViewModel$loadSportStatData$12.I$1 = i5;
        i6 = 2;
        sportRecordListViewModel$loadSportStatData$12.label = 2;
        objF = F(sportRecordListViewModel$loadSportStatData$12);
        if (objF != coroutine_suspended) {
            recordStatisticsBean = recordStatisticsBean2;
            List list3 = (List) objF;
            Long l4 = (Long) list3.get(i3);
            Long l22 = (Long) list3.get(1);
            Long l32 = (Long) list3.get(i6);
            recordStatisticsBean.setLongestDistance(l4 == null ? l4.longValue() : 0L);
            recordStatisticsBean.setFastAvgPace(l22 == null ? l22.longValue() : 0L);
            recordStatisticsBean.setMaxDuration(l32 != null ? l32.longValue() : 0L);
            this.mHeaderStatLiveData.postValue(recordStatisticsBean);
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    public final void K(int sportMode, @Nullable Long loadDateTime) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SportRecordListViewModel$reLoadData$1(this, sportMode, loadDateTime, null), 3, null);
    }

    public final Object M(int i, int i2, Continuation<? super NetResult<List<TrackMetadataStat>>> continuation) {
        return this.mRepository.b(i, 0L, System.currentTimeMillis(), 1, i2, 30, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0083 A[Catch: all -> 0x0081, TRY_LEAVE, TryCatch #0 {all -> 0x0081, blocks: (B:20:0x0069, B:22:0x0072, B:26:0x007b, B:29:0x0083), top: B:34:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object N(int i, @NotNull Continuation<? super eek> continuation) {
        SportRecordListViewModel$up2LoadMoreData$1 sportRecordListViewModel$up2LoadMoreData$1;
        Object dVar;
        if (continuation instanceof SportRecordListViewModel$up2LoadMoreData$1) {
            sportRecordListViewModel$up2LoadMoreData$1 = (SportRecordListViewModel$up2LoadMoreData$1) continuation;
            int i2 = sportRecordListViewModel$up2LoadMoreData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sportRecordListViewModel$up2LoadMoreData$1.label = i2 - Integer.MIN_VALUE;
            } else {
                sportRecordListViewModel$up2LoadMoreData$1 = new SportRecordListViewModel$up2LoadMoreData$1(this, continuation);
            }
        }
        Object objM = sportRecordListViewModel$up2LoadMoreData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = sportRecordListViewModel$up2LoadMoreData$1.label;
        boolean z = true;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objM);
            int i4 = this.mCurrentPage + 1;
            this.mCurrentPage = i4;
            f2b.c("SportRecordListViewModel", "发起查询 currentPage:" + i4);
            int i5 = (this.mCurrentPage - 1) * 30;
            sportRecordListViewModel$up2LoadMoreData$1.I$0 = i;
            sportRecordListViewModel$up2LoadMoreData$1.label = 1;
            objM = M(i, i5, sportRecordListViewModel$up2LoadMoreData$1);
            if (objM == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objM);
        }
        List list = (List) ((NetResult) objM).body;
        synchronized (this) {
            if (list != null) {
                try {
                    if (list.isEmpty()) {
                        dVar = eek.c.a;
                    } else {
                        if (list.size() < 30) {
                            z = false;
                        }
                        dVar = new eek.d(list, z);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(int i, @NotNull Continuation<? super Long> continuation) {
        SportRecordListViewModel$findFirstRecordTime$1 sportRecordListViewModel$findFirstRecordTime$1;
        List list;
        TrackMetadataStat trackMetadataStat;
        if (continuation instanceof SportRecordListViewModel$findFirstRecordTime$1) {
            sportRecordListViewModel$findFirstRecordTime$1 = (SportRecordListViewModel$findFirstRecordTime$1) continuation;
            int i2 = sportRecordListViewModel$findFirstRecordTime$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sportRecordListViewModel$findFirstRecordTime$1.label = i2 - Integer.MIN_VALUE;
            } else {
                sportRecordListViewModel$findFirstRecordTime$1 = new SportRecordListViewModel$findFirstRecordTime$1(this, continuation);
            }
        }
        SportRecordListViewModel$findFirstRecordTime$1 sportRecordListViewModel$findFirstRecordTime$12 = sportRecordListViewModel$findFirstRecordTime$1;
        Object objB = sportRecordListViewModel$findFirstRecordTime$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = sportRecordListViewModel$findFirstRecordTime$12.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objB);
            SportRecordListRepository sportRecordListRepository = this.mRepository;
            long jCurrentTimeMillis = System.currentTimeMillis();
            sportRecordListViewModel$findFirstRecordTime$12.I$0 = i;
            sportRecordListViewModel$findFirstRecordTime$12.label = 1;
            objB = sportRecordListRepository.b(i, 0L, jCurrentTimeMillis, 0, 0, 1, sportRecordListViewModel$findFirstRecordTime$12);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objB);
        }
        NetResult netResult = (NetResult) objB;
        if (!netResult.isSucceed() || (list = (List) netResult.body) == null || (trackMetadataStat = (TrackMetadataStat) CollectionsKt.getOrNull(list, 0)) == null) {
            return null;
        }
        return Boxing.boxLong(trackMetadataStat.getStartTimestamp());
    }

    @NotNull
    public final MutableLiveData<RecordStatisticsBean> x() {
        return this.mHeaderStatLiveData;
    }

    @NotNull
    public final fek y(@NotNull RecordStatisticsBean data) {
        Intrinsics.checkNotNullParameter(data, "data");
        int i = b.$EnumSwitchMapping$0[E(data.getSportMode()).ordinal()];
        if (i == 1) {
            return new fek.a(data.getTotalDistance());
        }
        if (i == 2) {
            return new fek.d(data.getTotalDistance());
        }
        if (i == 3) {
            return new fek.c(data.getTotalDistance());
        }
        if (i == 4) {
            return new fek.b(data.getTotalDuration());
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final Pair<String, String> z(@NotNull Context context, int sportMode, long time, long data) throws Resources.NotFoundException {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        int i = b.$EnumSwitchMapping$0[E(sportMode).ordinal()];
        if (i == 1) {
            Double dC = fwk.c(Double.valueOf(data / 1000.0d));
            Intrinsics.checkNotNullExpressionValue(dC, "autoFormat2Mile(...)");
            String strA = d3d.a(2, dC.doubleValue());
            Intrinsics.checkNotNullExpressionValue(strA, "formatDataModeDownWithXDecimalPlaces(...)");
            str = strA + " " + cwk.INSTANCE.c();
        } else if (i == 2) {
            int iJ = fwk.j((int) data);
            str = c3d.h(iJ) + " " + cwk.INSTANCE.e(iJ);
        } else if (i == 3) {
            Double dC2 = fwk.c(Double.valueOf(data / 1000.0d));
            Intrinsics.checkNotNullExpressionValue(dC2, "autoFormat2Mile(...)");
            String strA2 = d3d.a(2, dC2.doubleValue());
            Intrinsics.checkNotNullExpressionValue(strA2, "formatDataModeDownWithXDecimalPlaces(...)");
            str = strA2 + " " + cwk.INSTANCE.c();
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            long j = data / 3600000;
            long j2 = (data / 60000) % 60;
            if (j <= 0) {
                String string = context.getString(R$string.sports_record_recovery_time_unit_min);
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                str = String.format(string, Arrays.copyOf(new Object[]{c3d.i(j2)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            } else if (j2 == 0) {
                String string2 = context.getString(R$string.sports_record_recovery_time_unit_hour);
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                str = String.format(string2, Arrays.copyOf(new Object[]{c3d.i(j)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            } else {
                String string3 = context.getString(R$string.sports_record_recovery_time_unit_hour_min);
                StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                str = String.format(string3, Arrays.copyOf(new Object[]{c3d.i(j), c3d.i(j2)}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            }
        }
        String dateTime = DateUtils.formatDateTime(context, time, 36);
        f2b.c("SportRecordListViewModel", "getMonthGroupTextInfo() monthString:" + dateTime + "; valueString:" + str);
        return TuplesKt.to(dateTime, str);
    }
}
