package com.heytap.sports.record.stat.vm;

import android.content.Context;
import android.content.res.Resources;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.MetadataUnit;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.sporthealth.blib.data.NetResult;
import com.heytap.sports.R$string;
import com.heytap.sports.record.list.bean.SportModeSelectNode;
import com.heytap.sports.record.list.helper.DataHelper;
import com.heytap.sports.record.stat.model.SportStatRepository;
import com.heytap.sports.record.stat.p004const.SportStatDateType;
import com.heytap.sports.record.stat.vm.SportStatisticsViewModel;
import com.oplus.aiunit.vision.AllSportModeChatBean;
import com.oplus.aiunit.vision.SportStatCardBean;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.xpk;
import com.oplus.aiunit.vision.ypk;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 C2\u00020\u0001:\u0001DB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0004¢\u0006\u0004\b\n\u0010\u0007J\u001a\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\r\u0010\u000eJ>\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0014H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018JR\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00052\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u00142\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u0014H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001eJ2\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u000b\u001a\u00020\u00052\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0014H\u0086@¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010#\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b%\u0010\u000eJ4\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020)0(2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\f2\u0006\u0010'\u001a\u00020\fH\u0086@¢\u0006\u0004\b*\u0010+J-\u0010.\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00052\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\bH\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u001cH\u0002¢\u0006\u0004\b0\u0010\u0003J\u0016\u00101\u001a\b\u0012\u0004\u0012\u00020\f0\bH\u0082@¢\u0006\u0004\b1\u00102JW\u00106\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000b\u001a\u00020\u00052\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050(2\u0006\u0010&\u001a\u00020\f2\f\u00104\u001a\b\u0012\u0004\u0012\u00020,0\b2\u000e\u00105\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010\bH\u0002¢\u0006\u0004\b6\u00107R\u001b\u0010=\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R \u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010?¨\u0006E"}, d2 = {"Lcom/heytap/sports/record/stat/vm/SportStatisticsViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "Landroidx/lifecycle/MutableLiveData;", "", "y", "()Landroidx/lifecycle/MutableLiveData;", "", "Lcom/oplus/aiunit/vision/lpk;", "x", "sportType", "", ExifInterface.LONGITUDE_EAST, "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "context", "sportMetadataType", "Lcom/heytap/sports/record/stat/const/SportStatDateType;", "pageType", "Lkotlin/Pair;", "startEndTime", "Lcom/oplus/aiunit/vision/v80$a;", "z", "(Landroid/content/Context;ILcom/heytap/sports/record/stat/const/SportStatDateType;Lkotlin/Pair;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lastTimeStartEndTime", "H", "(Lcom/heytap/sports/record/stat/const/SportStatDateType;ILkotlin/Pair;Lkotlin/Pair;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", UserInfo.SEX_FEMALE, "(I)V", "", "Ljava/time/LocalDate;", "D", "(ILkotlin/Pair;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cardType", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "C", "startTime", "endTime", "", "", "G", "(Lcom/heytap/sports/record/stat/const/SportStatDateType;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/databaseengine/model/MetadataUnit;", "list", "u", "(Landroid/content/Context;ILjava/util/List;)Lcom/oplus/aiunit/vision/v80$a;", "B", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readConfigMap", "metadataList", "lastTimeList", "v", "(ILjava/util/Map;JLjava/util/List;Ljava/util/List;)Ljava/util/List;", "Lcom/heytap/sports/record/stat/model/SportStatRepository;", "j", "Lkotlin/Lazy;", "w", "()Lcom/heytap/sports/record/stat/model/SportStatRepository;", "mSportRepository", "k", "Landroidx/lifecycle/MutableLiveData;", "mSportModeLiveData", CmcdData.STREAM_TYPE_LIVE, "mSportHighOrderData", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportStatisticsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportStatisticsViewModel.kt\ncom/heytap/sports/record/stat/vm/SportStatisticsViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,461:1\n1491#2:462\n1516#2,3:463\n1519#2,3:473\n1252#2,2:478\n1255#2:481\n1563#2:482\n1634#2,3:483\n1068#2:486\n1573#2:487\n1604#2,4:488\n1669#2,8:492\n1056#2:500\n1563#2:501\n1634#2,3:502\n1056#2:505\n1563#2:506\n1634#2,3:507\n1563#2:510\n1634#2,2:511\n774#2:513\n865#2,2:514\n1563#2:516\n1634#2,3:517\n1636#2:520\n1869#2,2:521\n382#3,7:466\n463#3:476\n413#3:477\n1#4:480\n*S KotlinDebug\n*F\n+ 1 SportStatisticsViewModel.kt\ncom/heytap/sports/record/stat/vm/SportStatisticsViewModel\n*L\n128#1:462\n128#1:463,3\n128#1:473,3\n131#1:478,2\n131#1:481\n134#1:482\n134#1:483,3\n139#1:486\n142#1:487\n142#1:488,4\n320#1:492,8\n321#1:500\n327#1:501\n327#1:502,3\n327#1:505\n348#1:506\n348#1:507,3\n371#1:510\n371#1:511,2\n372#1:513\n372#1:514,2\n374#1:516\n374#1:517,3\n371#1:520\n448#1:521,2\n128#1:466,7\n131#1:476\n131#1:477\n*E\n"})
/* loaded from: classes7.dex */
public final class SportStatisticsViewModel extends BaseViewModel {
    public static final int n = 8;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy mSportRepository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.aqk
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SportStatisticsViewModel.I();
        }
    });

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Integer> mSportModeLiveData = new MutableLiveData<>();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<SportStatCardBean>> mSportHighOrderData = new MutableLiveData<>();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SportStatDateType.values().length];
            try {
                iArr[SportStatDateType.Week.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SportStatDateType.Month.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SportStatDateType.Year.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 SportStatisticsViewModel.kt\ncom/heytap/sports/record/stat/vm/SportStatisticsViewModel\n*L\n1#1,328:1\n141#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues((Double) ((Map.Entry) t2).getValue(), (Double) ((Map.Entry) t).getValue());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SportStatisticsViewModel.kt\ncom/heytap/sports/record/stat/vm/SportStatisticsViewModel\n*L\n1#1,328:1\n321#2:329\n*E\n"})
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((MetadataUnit) t).getStartTimestamp()), Long.valueOf(((MetadataUnit) t2).getStartTimestamp()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SportStatisticsViewModel.kt\ncom/heytap/sports/record/stat/vm/SportStatisticsViewModel\n*L\n1#1,328:1\n327#2:329\n*E\n"})
    public static final class e<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((Number) t).longValue()), Long.valueOf(((Number) t2).longValue()));
        }
    }

    public static final SportStatRepository I() {
        return new SportStatRepository();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A(Continuation<? super List<Long>> continuation) {
        SportStatisticsViewModel$loadBadmintonHighOrderStartTime$1 sportStatisticsViewModel$loadBadmintonHighOrderStartTime$1;
        SportStatisticsViewModel sportStatisticsViewModel;
        if (continuation instanceof SportStatisticsViewModel$loadBadmintonHighOrderStartTime$1) {
            sportStatisticsViewModel$loadBadmintonHighOrderStartTime$1 = (SportStatisticsViewModel$loadBadmintonHighOrderStartTime$1) continuation;
            int i = sportStatisticsViewModel$loadBadmintonHighOrderStartTime$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sportStatisticsViewModel$loadBadmintonHighOrderStartTime$1.label = i - Integer.MIN_VALUE;
                sportStatisticsViewModel = this;
            } else {
                sportStatisticsViewModel = this;
                sportStatisticsViewModel$loadBadmintonHighOrderStartTime$1 = new SportStatisticsViewModel$loadBadmintonHighOrderStartTime$1(sportStatisticsViewModel, continuation);
            }
        }
        SportStatisticsViewModel$loadBadmintonHighOrderStartTime$1 sportStatisticsViewModel$loadBadmintonHighOrderStartTime$12 = sportStatisticsViewModel$loadBadmintonHighOrderStartTime$1;
        Object objC = sportStatisticsViewModel$loadBadmintonHighOrderStartTime$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sportStatisticsViewModel$loadBadmintonHighOrderStartTime$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            SportStatRepository sportStatRepositoryW = sportStatisticsViewModel.w();
            long jCurrentTimeMillis = System.currentTimeMillis();
            LinkedHashMap linkedHashMapLinkedMapOf = MapsKt.linkedMapOf(TuplesKt.to(Boxing.boxInt(600008), Boxing.boxInt(0)), TuplesKt.to(Boxing.boxInt(600009), Boxing.boxInt(0)));
            sportStatisticsViewModel$loadBadmintonHighOrderStartTime$12.label = 1;
            objC = sportStatRepositoryW.c(31, SlicePageUtil.CHART_DETAILS_START_TIME, jCurrentTimeMillis, linkedHashMapLinkedMapOf, 1, (32 & 32) != 0 ? null : null, (32 & 64) != 0 ? 0 : 7, (32 & 128) != 0 ? false : true, (32 & 256) != 0 ? 1 : 1, sportStatisticsViewModel$loadBadmintonHighOrderStartTime$12);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
        }
        NetResult netResult = (NetResult) objC;
        if (netResult.isSucceed()) {
            D body = netResult.body;
            Intrinsics.checkNotNullExpressionValue(body, "body");
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : (Iterable) body) {
                if (hashSet.add(Boxing.boxLong(((MetadataUnit) obj).getStartTimestamp()))) {
                    arrayList.add(obj);
                }
            }
            List listSortedWith = CollectionsKt.sortedWith(arrayList, new d());
            if (!listSortedWith.isEmpty()) {
                if (listSortedWith.size() > 7) {
                    listSortedWith = listSortedWith.subList(listSortedWith.size() - 7, listSortedWith.size());
                }
                List list = listSortedWith;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Boxing.boxLong(((MetadataUnit) it.next()).getStartTimestamp()));
                }
                return CollectionsKt.sortedWith(arrayList2, new e());
            }
        }
        return CollectionsKt.emptyList();
    }

    public final void B() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new SportStatisticsViewModel$loadBadmintonHighOrderStatData$1(this, null), 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object C(int i, @NotNull Continuation<? super TrackMetadataStat> continuation) {
        SportStatisticsViewModel$loadBestRunRecord$1 sportStatisticsViewModel$loadBestRunRecord$1;
        String str;
        if (continuation instanceof SportStatisticsViewModel$loadBestRunRecord$1) {
            sportStatisticsViewModel$loadBestRunRecord$1 = (SportStatisticsViewModel$loadBestRunRecord$1) continuation;
            int i2 = sportStatisticsViewModel$loadBestRunRecord$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sportStatisticsViewModel$loadBestRunRecord$1.label = i2 - Integer.MIN_VALUE;
            } else {
                sportStatisticsViewModel$loadBestRunRecord$1 = new SportStatisticsViewModel$loadBestRunRecord$1(this, continuation);
            }
        }
        SportStatisticsViewModel$loadBestRunRecord$1 sportStatisticsViewModel$loadBestRunRecord$12 = sportStatisticsViewModel$loadBestRunRecord$1;
        Object objB = sportStatisticsViewModel$loadBestRunRecord$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = sportStatisticsViewModel$loadBestRunRecord$12.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objB);
            switch (i) {
                case 600020:
                    str = "fastest_avg_pace";
                    break;
                case 600027:
                    str = "longest_distance";
                    break;
                case 600028:
                    str = "max_calories";
                    break;
                case 600030:
                    str = "max_duration";
                    break;
                default:
                    return null;
            }
            String str2 = str;
            SportStatRepository sportStatRepositoryW = w();
            long jCurrentTimeMillis = System.currentTimeMillis();
            sportStatisticsViewModel$loadBestRunRecord$12.L$0 = SpillingKt.nullOutSpilledVariable(str2);
            sportStatisticsViewModel$loadBestRunRecord$12.I$0 = i;
            sportStatisticsViewModel$loadBestRunRecord$12.label = 1;
            objB = sportStatRepositoryW.b(100, 0L, jCurrentTimeMillis, 8, str2, sportStatisticsViewModel$loadBestRunRecord$12);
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
        if (netResult.isSucceed()) {
            return (TrackMetadataStat) netResult.body;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object D(int i, @NotNull Pair<Long, Long> pair, @NotNull Continuation<? super Set<LocalDate>> continuation) {
        SportStatisticsViewModel$loadEachMonthStatData$1 sportStatisticsViewModel$loadEachMonthStatData$1;
        SportStatisticsViewModel sportStatisticsViewModel;
        if (continuation instanceof SportStatisticsViewModel$loadEachMonthStatData$1) {
            sportStatisticsViewModel$loadEachMonthStatData$1 = (SportStatisticsViewModel$loadEachMonthStatData$1) continuation;
            int i2 = sportStatisticsViewModel$loadEachMonthStatData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sportStatisticsViewModel$loadEachMonthStatData$1.label = i2 - Integer.MIN_VALUE;
                sportStatisticsViewModel = this;
            } else {
                sportStatisticsViewModel = this;
                sportStatisticsViewModel$loadEachMonthStatData$1 = new SportStatisticsViewModel$loadEachMonthStatData$1(sportStatisticsViewModel, continuation);
            }
        }
        SportStatisticsViewModel$loadEachMonthStatData$1 sportStatisticsViewModel$loadEachMonthStatData$12 = sportStatisticsViewModel$loadEachMonthStatData$1;
        Object objC = sportStatisticsViewModel$loadEachMonthStatData$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = sportStatisticsViewModel$loadEachMonthStatData$12.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objC);
            f2b.c("SportStatisticsViewModel", "loadMonthStatData() sportType=" + i);
            SportStatRepository sportStatRepositoryW = sportStatisticsViewModel.w();
            long jLongValue = pair.getFirst().longValue();
            long jLongValue2 = pair.getSecond().longValue();
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to(Boxing.boxInt(600030), Boxing.boxInt(1)));
            sportStatisticsViewModel$loadEachMonthStatData$12.L$0 = SpillingKt.nullOutSpilledVariable(pair);
            sportStatisticsViewModel$loadEachMonthStatData$12.I$0 = i;
            sportStatisticsViewModel$loadEachMonthStatData$12.label = 1;
            objC = sportStatRepositoryW.c(i, jLongValue, jLongValue2, mapMapOf, 4, (32 & 32) != 0 ? null : null, (32 & 64) != 0 ? 0 : 0, (32 & 128) != 0 ? false : false, (32 & 256) != 0 ? 1 : 0, sportStatisticsViewModel$loadEachMonthStatData$12);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
        }
        NetResult netResult = (NetResult) objC;
        if (!netResult.isSucceed()) {
            return SetsKt.emptySet();
        }
        D body = netResult.body;
        Intrinsics.checkNotNullExpressionValue(body, "body");
        Iterable iterable = (Iterable) body;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(LocalDateTime.ofInstant(Instant.ofEpochMilli(((MetadataUnit) it.next()).getStartTimestamp()), ZoneId.systemDefault()).toLocalDate());
        }
        return CollectionsKt.toSet(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object E(int i, @NotNull Continuation<? super Long> continuation) {
        SportStatisticsViewModel$loadFirstRecordTime$1 sportStatisticsViewModel$loadFirstRecordTime$1;
        TrackMetadataStat trackMetadataStat;
        if (continuation instanceof SportStatisticsViewModel$loadFirstRecordTime$1) {
            sportStatisticsViewModel$loadFirstRecordTime$1 = (SportStatisticsViewModel$loadFirstRecordTime$1) continuation;
            int i2 = sportStatisticsViewModel$loadFirstRecordTime$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sportStatisticsViewModel$loadFirstRecordTime$1.label = i2 - Integer.MIN_VALUE;
            } else {
                sportStatisticsViewModel$loadFirstRecordTime$1 = new SportStatisticsViewModel$loadFirstRecordTime$1(this, continuation);
            }
        }
        SportStatisticsViewModel$loadFirstRecordTime$1 sportStatisticsViewModel$loadFirstRecordTime$12 = sportStatisticsViewModel$loadFirstRecordTime$1;
        Object objA = sportStatisticsViewModel$loadFirstRecordTime$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = sportStatisticsViewModel$loadFirstRecordTime$12.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            SportStatRepository sportStatRepositoryW = w();
            long jCurrentTimeMillis = System.currentTimeMillis();
            sportStatisticsViewModel$loadFirstRecordTime$12.I$0 = i;
            sportStatisticsViewModel$loadFirstRecordTime$12.label = 1;
            objA = sportStatRepositoryW.a(i, 0L, jCurrentTimeMillis, 0, 0, 1, sportStatisticsViewModel$loadFirstRecordTime$12);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        NetResult netResult = (NetResult) objA;
        if (!netResult.isSucceed()) {
            f2b.c("SportStatisticsViewModel", "loadFirstRecordTime() return null");
            return null;
        }
        List list = (List) netResult.body;
        Long lBoxLong = (list == null || (trackMetadataStat = (TrackMetadataStat) CollectionsKt.getOrNull(list, 0)) == null) ? null : Boxing.boxLong(trackMetadataStat.getStartTimestamp());
        if (lBoxLong != null && lBoxLong.longValue() == 0) {
            return null;
        }
        return lBoxLong;
    }

    public final void F(int sportType) {
        if (sportType == 31) {
            B();
        } else {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new SportStatisticsViewModel$loadHighOrderStatData$1(this, sportType, ypk.a(sportType), 1, null), 2, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(@NotNull SportStatDateType sportStatDateType, long j, long j2, @NotNull Continuation<? super Map<Integer, Double>> continuation) {
        SportStatisticsViewModel$loadRunAvgTimeData$1 sportStatisticsViewModel$loadRunAvgTimeData$1;
        SportStatisticsViewModel sportStatisticsViewModel;
        Map map;
        if (continuation instanceof SportStatisticsViewModel$loadRunAvgTimeData$1) {
            sportStatisticsViewModel$loadRunAvgTimeData$1 = (SportStatisticsViewModel$loadRunAvgTimeData$1) continuation;
            int i = sportStatisticsViewModel$loadRunAvgTimeData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sportStatisticsViewModel$loadRunAvgTimeData$1.label = i - Integer.MIN_VALUE;
                sportStatisticsViewModel = this;
            } else {
                sportStatisticsViewModel = this;
                sportStatisticsViewModel$loadRunAvgTimeData$1 = new SportStatisticsViewModel$loadRunAvgTimeData$1(sportStatisticsViewModel, continuation);
            }
        }
        SportStatisticsViewModel$loadRunAvgTimeData$1 sportStatisticsViewModel$loadRunAvgTimeData$12 = sportStatisticsViewModel$loadRunAvgTimeData$1;
        Object obj = sportStatisticsViewModel$loadRunAvgTimeData$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sportStatisticsViewModel$loadRunAvgTimeData$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            LinkedHashMap linkedHashMapLinkedMapOf = MapsKt.linkedMapOf(TuplesKt.to(Boxing.boxInt(600030), Boxing.boxInt(3)), TuplesKt.to(Boxing.boxInt(600020), Boxing.boxInt(3)), TuplesKt.to(Boxing.boxInt(600025), Boxing.boxInt(3)));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int i3 = b.$EnumSwitchMapping$0[sportStatDateType.ordinal()];
            int i4 = i3 != 1 ? i3 != 2 ? i3 != 3 ? 8 : 7 : 6 : 5;
            SportStatRepository sportStatRepositoryW = sportStatisticsViewModel.w();
            sportStatisticsViewModel$loadRunAvgTimeData$12.L$0 = SpillingKt.nullOutSpilledVariable(sportStatDateType);
            sportStatisticsViewModel$loadRunAvgTimeData$12.L$1 = SpillingKt.nullOutSpilledVariable(linkedHashMapLinkedMapOf);
            sportStatisticsViewModel$loadRunAvgTimeData$12.L$2 = linkedHashMap;
            sportStatisticsViewModel$loadRunAvgTimeData$12.J$0 = j;
            sportStatisticsViewModel$loadRunAvgTimeData$12.J$1 = j2;
            sportStatisticsViewModel$loadRunAvgTimeData$12.I$0 = i4;
            sportStatisticsViewModel$loadRunAvgTimeData$12.label = 1;
            Object objC = sportStatRepositoryW.c(100, j, j2, linkedHashMapLinkedMapOf, i4, (32 & 32) != 0 ? null : null, (32 & 64) != 0 ? 0 : 0, (32 & 128) != 0 ? false : false, (32 & 256) != 0 ? 1 : 0, sportStatisticsViewModel$loadRunAvgTimeData$12);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            map = linkedHashMap;
            obj = objC;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            map = (Map) sportStatisticsViewModel$loadRunAvgTimeData$12.L$2;
            ResultKt.throwOnFailure(obj);
        }
        NetResult netResult = (NetResult) obj;
        f2b.c("SportStatisticsViewModel", "loadStatData() lastTime=" + netResult.body);
        if (netResult.isSucceed()) {
            D body = netResult.body;
            Intrinsics.checkNotNullExpressionValue(body, "body");
            for (MetadataUnit metadataUnit : (Iterable) body) {
                map.put(Boxing.boxInt(metadataUnit.getType()), Boxing.boxDouble(metadataUnit.getValue()));
            }
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x022c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r0v11, types: [D, T] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object H(@NotNull SportStatDateType sportStatDateType, int i, @NotNull Pair<Long, Long> pair, @Nullable Pair<Long, Long> pair2, @NotNull Continuation<? super List<SportStatCardBean>> continuation) {
        SportStatisticsViewModel$loadStatData$1 sportStatisticsViewModel$loadStatData$1;
        SportStatisticsViewModel sportStatisticsViewModel;
        int i2;
        String str;
        int i3;
        Object obj;
        SportStatisticsViewModel$loadStatData$1 sportStatisticsViewModel$loadStatData$12;
        SportStatDateType sportStatDateType2;
        Pair<Long, Long> pair3;
        Pair<Long, Long> pair4;
        xpk xpkVar;
        Object obj2;
        int i4;
        int i5;
        NetResult netResult;
        xpk xpkVar2;
        Pair<Long, Long> pair5;
        Ref.ObjectRef objectRef;
        int i6;
        Object objC;
        xpk xpkVar3;
        Pair<Long, Long> pair6;
        Ref.ObjectRef objectRef2;
        NetResult netResult2;
        NetResult netResult3;
        if (continuation instanceof SportStatisticsViewModel$loadStatData$1) {
            sportStatisticsViewModel$loadStatData$1 = (SportStatisticsViewModel$loadStatData$1) continuation;
            int i7 = sportStatisticsViewModel$loadStatData$1.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                sportStatisticsViewModel$loadStatData$1.label = i7 - Integer.MIN_VALUE;
                sportStatisticsViewModel = this;
            } else {
                sportStatisticsViewModel = this;
                sportStatisticsViewModel$loadStatData$1 = new SportStatisticsViewModel$loadStatData$1(sportStatisticsViewModel, continuation);
            }
        }
        Object obj3 = sportStatisticsViewModel$loadStatData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i8 = sportStatisticsViewModel$loadStatData$1.label;
        int i9 = 6;
        if (i8 == 0) {
            ResultKt.throwOnFailure(obj3);
            f2b.c("SportStatisticsViewModel", "loadStatData() pageType=" + sportStatDateType);
            int i10 = b.$EnumSwitchMapping$0[sportStatDateType.ordinal()];
            i2 = (i10 == 1 || i10 == 2) ? 4 : i10 != 3 ? 7 : 6;
            xpk xpkVarB = ypk.b(i);
            SportStatRepository sportStatRepositoryW = sportStatisticsViewModel.w();
            long jLongValue = pair.getFirst().longValue();
            long jLongValue2 = pair.getSecond().longValue();
            LinkedHashMap<Integer, Integer> linkedHashMapA = xpkVarB.a();
            sportStatisticsViewModel$loadStatData$1.L$0 = sportStatDateType;
            sportStatisticsViewModel$loadStatData$1.L$1 = pair;
            sportStatisticsViewModel$loadStatData$1.L$2 = pair2;
            sportStatisticsViewModel$loadStatData$1.L$3 = xpkVarB;
            sportStatisticsViewModel$loadStatData$1.I$0 = i;
            sportStatisticsViewModel$loadStatData$1.I$1 = i2;
            sportStatisticsViewModel$loadStatData$1.label = 1;
            str = "SportStatisticsViewModel";
            i3 = 1;
            SportStatisticsViewModel$loadStatData$1 sportStatisticsViewModel$loadStatData$13 = sportStatisticsViewModel$loadStatData$1;
            obj = coroutine_suspended;
            Object objC2 = sportStatRepositoryW.c(i, jLongValue, jLongValue2, linkedHashMapA, i2, (32 & 32) != 0 ? null : null, (32 & 64) != 0 ? 0 : 0, (32 & 128) != 0 ? false : false, (32 & 256) != 0 ? 1 : 0, sportStatisticsViewModel$loadStatData$13);
            sportStatisticsViewModel$loadStatData$12 = sportStatisticsViewModel$loadStatData$13;
            if (objC2 != obj) {
                sportStatDateType2 = sportStatDateType;
                pair3 = pair;
                pair4 = pair2;
                xpkVar = xpkVarB;
                obj2 = objC2;
                i4 = i;
            }
            return obj;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i11 = sportStatisticsViewModel$loadStatData$1.I$0;
            objectRef2 = (Ref.ObjectRef) sportStatisticsViewModel$loadStatData$1.L$5;
            NetResult netResult4 = (NetResult) sportStatisticsViewModel$loadStatData$1.L$4;
            xpkVar3 = (xpk) sportStatisticsViewModel$loadStatData$1.L$3;
            pair6 = (Pair) sportStatisticsViewModel$loadStatData$1.L$1;
            ResultKt.throwOnFailure(obj3);
            netResult = netResult4;
            i5 = i11;
            str = "SportStatisticsViewModel";
            netResult3 = (NetResult) obj3;
            f2b.c(str, "loadStatData() lastTime=" + netResult3.body);
            if (netResult3.isSucceed()) {
                objectRef2.element = netResult3.body;
            }
            objectRef = objectRef2;
            pair5 = pair6;
            xpkVar2 = xpkVar3;
            int i12 = i5;
            netResult2 = netResult;
            if (!netResult2.isSucceed()) {
                return null;
            }
            LinkedHashMap<Integer, Integer> linkedHashMapA2 = xpkVar2.a();
            long jLongValue3 = pair5.getFirst().longValue();
            D body = netResult2.body;
            Intrinsics.checkNotNullExpressionValue(body, "body");
            return sportStatisticsViewModel.v(i12, linkedHashMapA2, jLongValue3, (List) body, (List) objectRef.element);
        }
        int i13 = sportStatisticsViewModel$loadStatData$1.I$1;
        int i14 = sportStatisticsViewModel$loadStatData$1.I$0;
        xpk xpkVar4 = (xpk) sportStatisticsViewModel$loadStatData$1.L$3;
        pair4 = (Pair) sportStatisticsViewModel$loadStatData$1.L$2;
        Pair<Long, Long> pair7 = (Pair) sportStatisticsViewModel$loadStatData$1.L$1;
        sportStatDateType2 = (SportStatDateType) sportStatisticsViewModel$loadStatData$1.L$0;
        ResultKt.throwOnFailure(obj3);
        i2 = i13;
        str = "SportStatisticsViewModel";
        pair3 = pair7;
        sportStatisticsViewModel$loadStatData$12 = sportStatisticsViewModel$loadStatData$1;
        obj = coroutine_suspended;
        i4 = i14;
        obj2 = obj3;
        i3 = 1;
        xpkVar = xpkVar4;
        NetResult netResult5 = (NetResult) obj2;
        f2b.c(str, "loadStatData() result=" + netResult5.body);
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        if (pair4 != null && sportStatDateType2 != SportStatDateType.Total) {
            int i15 = b.$EnumSwitchMapping$0[sportStatDateType2.ordinal()];
            if (i15 != i3) {
                if (i15 != 2) {
                    i6 = 7;
                }
                SportStatRepository sportStatRepositoryW2 = sportStatisticsViewModel.w();
                long jLongValue4 = pair4.getFirst().longValue();
                long jLongValue5 = pair4.getSecond().longValue();
                Pair<Long, Long> pair8 = pair4;
                LinkedHashMap<Integer, Integer> linkedHashMapA3 = xpkVar.a();
                sportStatisticsViewModel$loadStatData$12.L$0 = SpillingKt.nullOutSpilledVariable(sportStatDateType2);
                sportStatisticsViewModel$loadStatData$12.L$1 = pair3;
                sportStatisticsViewModel$loadStatData$12.L$2 = SpillingKt.nullOutSpilledVariable(pair8);
                sportStatisticsViewModel$loadStatData$12.L$3 = xpkVar;
                sportStatisticsViewModel$loadStatData$12.L$4 = netResult5;
                sportStatisticsViewModel$loadStatData$12.L$5 = objectRef3;
                sportStatisticsViewModel$loadStatData$12.I$0 = i4;
                sportStatisticsViewModel$loadStatData$12.I$1 = i2;
                sportStatisticsViewModel$loadStatData$12.I$2 = i6;
                sportStatisticsViewModel$loadStatData$12.label = 2;
                xpk xpkVar5 = xpkVar;
                SportStatisticsViewModel$loadStatData$1 sportStatisticsViewModel$loadStatData$14 = sportStatisticsViewModel$loadStatData$12;
                i5 = i4;
                Pair<Long, Long> pair9 = pair3;
                netResult = netResult5;
                objC = sportStatRepositoryW2.c(i5, jLongValue4, jLongValue5, linkedHashMapA3, i6, (32 & 32) != 0 ? null : null, (32 & 64) != 0 ? 0 : 0, (32 & 128) != 0 ? false : false, (32 & 256) != 0 ? 1 : 0, sportStatisticsViewModel$loadStatData$14);
                if (objC != obj) {
                    xpkVar3 = xpkVar5;
                    obj3 = objC;
                    pair6 = pair9;
                    objectRef2 = objectRef3;
                    netResult3 = (NetResult) obj3;
                    f2b.c(str, "loadStatData() lastTime=" + netResult3.body);
                    if (netResult3.isSucceed()) {
                    }
                    objectRef = objectRef2;
                    pair5 = pair6;
                    xpkVar2 = xpkVar3;
                    int i122 = i5;
                    netResult2 = netResult;
                    if (!netResult2.isSucceed()) {
                    }
                }
                return obj;
            }
            i9 = 5;
            i6 = i9;
            SportStatRepository sportStatRepositoryW22 = sportStatisticsViewModel.w();
            long jLongValue42 = pair4.getFirst().longValue();
            long jLongValue52 = pair4.getSecond().longValue();
            Pair<Long, Long> pair82 = pair4;
            LinkedHashMap<Integer, Integer> linkedHashMapA32 = xpkVar.a();
            sportStatisticsViewModel$loadStatData$12.L$0 = SpillingKt.nullOutSpilledVariable(sportStatDateType2);
            sportStatisticsViewModel$loadStatData$12.L$1 = pair3;
            sportStatisticsViewModel$loadStatData$12.L$2 = SpillingKt.nullOutSpilledVariable(pair82);
            sportStatisticsViewModel$loadStatData$12.L$3 = xpkVar;
            sportStatisticsViewModel$loadStatData$12.L$4 = netResult5;
            sportStatisticsViewModel$loadStatData$12.L$5 = objectRef3;
            sportStatisticsViewModel$loadStatData$12.I$0 = i4;
            sportStatisticsViewModel$loadStatData$12.I$1 = i2;
            sportStatisticsViewModel$loadStatData$12.I$2 = i6;
            sportStatisticsViewModel$loadStatData$12.label = 2;
            xpk xpkVar52 = xpkVar;
            SportStatisticsViewModel$loadStatData$1 sportStatisticsViewModel$loadStatData$142 = sportStatisticsViewModel$loadStatData$12;
            i5 = i4;
            Pair<Long, Long> pair92 = pair3;
            netResult = netResult5;
            objC = sportStatRepositoryW22.c(i5, jLongValue42, jLongValue52, linkedHashMapA32, i6, (32 & 32) != 0 ? null : null, (32 & 64) != 0 ? 0 : 0, (32 & 128) != 0 ? false : false, (32 & 256) != 0 ? 1 : 0, sportStatisticsViewModel$loadStatData$142);
            if (objC != obj) {
            }
            return obj;
        }
        i5 = i4;
        netResult = netResult5;
        xpkVar2 = xpkVar;
        pair5 = pair3;
        objectRef = objectRef3;
        int i1222 = i5;
        netResult2 = netResult;
        if (!netResult2.isSucceed()) {
        }
    }

    public final AllSportModeChatBean.a u(Context context, int sportMetadataType, List<MetadataUnit> list) throws Resources.NotFoundException {
        double dDoubleValue;
        String name;
        List listListOf = sportMetadataType != 600028 ? sportMetadataType != 600030 ? CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4278221823L)), Color.m2049boximpl(ColorKt.Color(4283147007L)), Color.m2049boximpl(ColorKt.Color(4287349759L)), Color.m2049boximpl(ColorKt.Color(4292537599L))}) : CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4287027230L)), Color.m2049boximpl(ColorKt.Color(4289389666L)), Color.m2049boximpl(ColorKt.Color(4291817381L)), Color.m2049boximpl(ColorKt.Color(4293392338L))}) : CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294928184L)), Color.m2049boximpl(ColorKt.Color(4294940020L)), Color.m2049boximpl(ColorKt.Color(4294951599L)), Color.m2049boximpl(ColorKt.Color(4294959575L))});
        DataHelper dataHelper = DataHelper.a;
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        SportModeSelectNode sportModeSelectNodeC = dataHelper.c(resources, DataHelper.SportNameType.CommonName);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            Integer numValueOf = Integer.valueOf(DataHelper.a.a(((MetadataUnit) obj).getSportMode()));
            Object arrayList = linkedHashMap.get(numValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
        Iterator it = linkedHashMap.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            dDoubleValue = AudioStats.AUDIO_AMPLITUDE_NONE;
            if (!zHasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Iterator it2 = ((Iterable) entry.getValue()).iterator();
            while (it2.hasNext()) {
                dDoubleValue += ((MetadataUnit) it2.next()).getValue();
            }
            linkedHashMap2.put(key, Double.valueOf(dDoubleValue));
        }
        Set<Map.Entry> setEntrySet = linkedHashMap2.entrySet();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10));
        int i = 0;
        int i2 = 0;
        for (Map.Entry entry2 : setEntrySet) {
            dDoubleValue += ((Number) entry2.getValue()).doubleValue();
            i2++;
            arrayList2.add(entry2);
        }
        List listSubList = CollectionsKt.sortedWith(arrayList2, new c()).subList(0, i2 < 4 ? i2 : 3);
        List arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSubList, 10));
        float f = 0.0f;
        for (Object obj2 : listSubList) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Map.Entry entry3 = (Map.Entry) obj2;
            float fDoubleValue = (float) ((Number) entry3.getValue()).doubleValue();
            f += fDoubleValue;
            SportModeSelectNode sportModeSelectNodeFindNode = sportModeSelectNodeC.findNode(((Number) entry3.getKey()).intValue());
            if (sportModeSelectNodeFindNode == null || (name = sportModeSelectNodeFindNode.getName()) == null) {
                name = "";
            }
            arrayList3.add(new Triple(Float.valueOf(fDoubleValue), listListOf.get(i), name));
            i = i3;
        }
        Triple triple = new Triple(Float.valueOf((float) (dDoubleValue - f)), listListOf.get(arrayList3.size() - 1), context.getString(R$string.sports_record_swim_stroke_others));
        if (i2 >= 4) {
            arrayList3 = CollectionsKt.plus((Collection) arrayList3, (Iterable) CollectionsKt.listOf(triple));
        }
        return new AllSportModeChatBean.a(sportMetadataType, dDoubleValue, arrayList3);
    }

    public final List<SportStatCardBean> v(int sportType, Map<Integer, Integer> readConfigMap, long startTime, List<MetadataUnit> metadataList, List<MetadataUnit> lastTimeList) {
        Object next;
        Set<Map.Entry<Integer, Integer>> setEntrySet = readConfigMap.entrySet();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            ArrayList<MetadataUnit> arrayList2 = new ArrayList();
            for (Object obj : metadataList) {
                if (((MetadataUnit) obj).getType() == ((Number) entry.getKey()).intValue()) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            for (MetadataUnit metadataUnit : arrayList2) {
                arrayList3.add(TuplesKt.to(Long.valueOf(metadataUnit.getStartTimestamp()), Double.valueOf(metadataUnit.getValue())));
            }
            f2b.c("SportStatisticsViewModel", "convertStatData() configType=" + entry.getKey() + "; filterList=" + arrayList3);
            Double dValueOf = null;
            if (lastTimeList != null) {
                Iterator<T> it2 = lastTimeList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    if (((MetadataUnit) next).getType() == ((Number) entry.getKey()).intValue()) {
                        break;
                    }
                }
                MetadataUnit metadataUnit2 = (MetadataUnit) next;
                if (metadataUnit2 != null) {
                    dValueOf = Double.valueOf(metadataUnit2.getValue());
                }
            }
            arrayList.add(new SportStatCardBean(sportType, ((Number) entry.getKey()).intValue(), startTime, arrayList3, dValueOf, null, null, 96, null));
        }
        return arrayList;
    }

    public final SportStatRepository w() {
        return (SportStatRepository) this.mSportRepository.getValue();
    }

    @NotNull
    public final MutableLiveData<List<SportStatCardBean>> x() {
        return this.mSportHighOrderData;
    }

    @NotNull
    public final MutableLiveData<Integer> y() {
        return this.mSportModeLiveData;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object z(@NotNull Context context, int i, @NotNull SportStatDateType sportStatDateType, @NotNull Pair<Long, Long> pair, @NotNull Continuation<? super AllSportModeChatBean.a> continuation) {
        SportStatisticsViewModel$loadAllSportPercentData$1 sportStatisticsViewModel$loadAllSportPercentData$1;
        String str;
        int i2;
        Object obj;
        Context context2;
        if (continuation instanceof SportStatisticsViewModel$loadAllSportPercentData$1) {
            sportStatisticsViewModel$loadAllSportPercentData$1 = (SportStatisticsViewModel$loadAllSportPercentData$1) continuation;
            int i3 = sportStatisticsViewModel$loadAllSportPercentData$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sportStatisticsViewModel$loadAllSportPercentData$1.label = i3 - Integer.MIN_VALUE;
            } else {
                sportStatisticsViewModel$loadAllSportPercentData$1 = new SportStatisticsViewModel$loadAllSportPercentData$1(this, continuation);
            }
        }
        SportStatisticsViewModel$loadAllSportPercentData$1 sportStatisticsViewModel$loadAllSportPercentData$12 = sportStatisticsViewModel$loadAllSportPercentData$1;
        Object obj2 = sportStatisticsViewModel$loadAllSportPercentData$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = sportStatisticsViewModel$loadAllSportPercentData$12.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj2);
            f2b.c("SportStatisticsViewModel", "loadAllSportPercentData() pageType=" + sportStatDateType);
            int i5 = b.$EnumSwitchMapping$0[sportStatDateType.ordinal()];
            int i6 = i5 != 1 ? i5 != 2 ? i5 != 3 ? 8 : 7 : 6 : 5;
            SportStatRepository sportStatRepositoryW = w();
            long jLongValue = pair.getFirst().longValue();
            long jLongValue2 = pair.getSecond().longValue();
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to(Boxing.boxInt(i), Boxing.boxInt(1)));
            sportStatisticsViewModel$loadAllSportPercentData$12.L$0 = context;
            sportStatisticsViewModel$loadAllSportPercentData$12.L$1 = SpillingKt.nullOutSpilledVariable(sportStatDateType);
            sportStatisticsViewModel$loadAllSportPercentData$12.L$2 = SpillingKt.nullOutSpilledVariable(pair);
            sportStatisticsViewModel$loadAllSportPercentData$12.I$0 = i;
            sportStatisticsViewModel$loadAllSportPercentData$12.I$1 = i6;
            sportStatisticsViewModel$loadAllSportPercentData$12.label = 1;
            str = "SportStatisticsViewModel";
            Object objC = sportStatRepositoryW.c(-2, jLongValue, jLongValue2, mapMapOf, i6, (32 & 32) != 0 ? null : "sport_mode_ratio", (32 & 64) != 0 ? 0 : 0, (32 & 128) != 0 ? false : false, (32 & 256) != 0 ? 1 : 0, sportStatisticsViewModel$loadAllSportPercentData$12);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            i2 = i;
            obj = objC;
            context2 = context;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = sportStatisticsViewModel$loadAllSportPercentData$12.I$0;
            context2 = (Context) sportStatisticsViewModel$loadAllSportPercentData$12.L$0;
            ResultKt.throwOnFailure(obj2);
            obj = obj2;
            str = "SportStatisticsViewModel";
        }
        NetResult netResult = (NetResult) obj;
        f2b.c(str, "loadAllSportPercentData() result=" + netResult.body);
        if (!netResult.isSucceed()) {
            return null;
        }
        D body = netResult.body;
        Intrinsics.checkNotNullExpressionValue(body, "body");
        return u(context2, i2, (List) body);
    }
}
