package com.heytap.health.insight.singledimen;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.health.insight.NotifyCategoryId;
import com.heytap.health.health.insight.SingleDimenType;
import com.heytap.health.health.insight.Sleep;
import com.heytap.health.health.insight.Snore;
import com.heytap.health.insight.device.InsightDeviceApi;
import com.heytap.health.insight.service.InsightDevSync;
import com.heytap.health.insight.signs.InsightRepository;
import com.heytap.health.insight.singledimen.SingleDimenDevApi;
import com.heytap.health.insight.singledimen.heartrate.HeartRateModuleLogic;
import com.heytap.health.insight.singledimen.sleep.SleepModuleLogic;
import com.heytap.health.insight.singledimen.snore.SnoreModuleLogic;
import com.heytap.health.insight.singledimen.util.TrackUtil;
import com.oplus.aiunit.vision.aaa;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fx9;
import com.oplus.aiunit.vision.g8a;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.r51;
import com.oplus.aiunit.vision.r9a;
import com.oplus.aiunit.vision.sb1;
import com.oplus.aiunit.vision.z2b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\n\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\u0012\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J0\u0010\u0016\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\bJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/heytap/health/insight/singledimen/SingleDimenDevApi;", "Lcom/oplus/aiunit/vision/fx9;", "Lcom/heytap/health/insight/service/InsightDevSync;", "insightSync", "<init>", "(Lcom/heytap/health/insight/service/InsightDevSync;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "q", TtmlNode.TAG_P, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/health/insight/SingleDimenType;", "singleDimenType", "Lcom/oplus/aiunit/vision/aaa;", "freqControl", "Lcom/heytap/health/insight/device/InsightDeviceApi;", "insightDeviceApi", "r", "(Lcom/heytap/health/health/insight/SingleDimenType;Lcom/oplus/aiunit/vision/aaa;Lcom/heytap/health/insight/device/InsightDeviceApi;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/sb1;", "moduleLogic", "k", "(Lcom/heytap/health/health/insight/SingleDimenType;Lcom/oplus/aiunit/vision/sb1;Lcom/heytap/health/insight/device/InsightDeviceApi;Lcom/oplus/aiunit/vision/aaa;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/health/insight/signs/InsightRepository$b;", "scoreData", "", "n", "(Lcom/heytap/health/insight/signs/InsightRepository$b;)Z", "t", "Lcom/heytap/health/insight/service/InsightDevSync;", "Lcom/oplus/aiunit/vision/r9a;", "b", "Lkotlin/Lazy;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/oplus/aiunit/vision/r9a;", "insightWord", "c", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSingleDimenDevApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleDimenDevApi.kt\ncom/heytap/health/insight/singledimen/SingleDimenDevApi\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,198:1\n3829#2:199\n4344#2,2:200\n1869#3,2:202\n1563#3:205\n1634#3,3:206\n774#3:209\n865#3,2:210\n1056#3:212\n1#4:204\n*S KotlinDebug\n*F\n+ 1 SingleDimenDevApi.kt\ncom/heytap/health/insight/singledimen/SingleDimenDevApi\n*L\n69#1:199\n69#1:200,2\n73#1:202,2\n115#1:205\n115#1:206,3\n115#1:209\n115#1:210,2\n116#1:212\n*E\n"})
/* loaded from: classes10.dex */
public final class SingleDimenDevApi implements fx9 {
    public static final int d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InsightDevSync insightSync;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy insightWord;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SingleDimenType.values().length];
            try {
                iArr[SingleDimenType.SINGLE_SLEEP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SingleDimenType.SINGLE_SNORE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SingleDimenType.SINGLE_HEART.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SingleDimenDevApi.kt\ncom/heytap/health/insight/singledimen/SingleDimenDevApi\n*L\n1#1,328:1\n116#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            z2b finalVisibleType = ((r51) t).getFinalVisibleType();
            Intrinsics.checkNotNull(finalVisibleType);
            Integer numValueOf = Integer.valueOf(finalVisibleType.getPriority());
            z2b finalVisibleType2 = ((r51) t2).getFinalVisibleType();
            Intrinsics.checkNotNull(finalVisibleType2);
            return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(finalVisibleType2.getPriority()));
        }
    }

    public SingleDimenDevApi(@NotNull InsightDevSync insightSync) {
        Intrinsics.checkNotNullParameter(insightSync, "insightSync");
        this.insightSync = insightSync;
        this.insightWord = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.rki
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SingleDimenDevApi.o();
            }
        });
    }

    public static final Unit l(aaa aaaVar, SingleDimenType singleDimenType) {
        aaaVar.z(singleDimenType);
        return Unit.INSTANCE;
    }

    public static final r9a o() {
        return new r9a();
    }

    @Override // com.oplus.aiunit.vision.fx9
    public void a() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new SingleDimenDevApi$startCompute$1(this, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(final SingleDimenType singleDimenType, sb1 sb1Var, InsightDeviceApi insightDeviceApi, final aaa aaaVar, Continuation<? super Unit> continuation) {
        SingleDimenDevApi$commonSendNotify$1 singleDimenDevApi$commonSendNotify$1;
        if (continuation instanceof SingleDimenDevApi$commonSendNotify$1) {
            singleDimenDevApi$commonSendNotify$1 = (SingleDimenDevApi$commonSendNotify$1) continuation;
            int i = singleDimenDevApi$commonSendNotify$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                singleDimenDevApi$commonSendNotify$1.label = i - Integer.MIN_VALUE;
            } else {
                singleDimenDevApi$commonSendNotify$1 = new SingleDimenDevApi$commonSendNotify$1(this, continuation);
            }
        }
        Object objB = singleDimenDevApi$commonSendNotify$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = singleDimenDevApi$commonSendNotify$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            singleDimenDevApi$commonSendNotify$1.L$0 = singleDimenType;
            singleDimenDevApi$commonSendNotify$1.L$1 = SpillingKt.nullOutSpilledVariable(sb1Var);
            singleDimenDevApi$commonSendNotify$1.L$2 = insightDeviceApi;
            singleDimenDevApi$commonSendNotify$1.L$3 = aaaVar;
            singleDimenDevApi$commonSendNotify$1.L$4 = SpillingKt.nullOutSpilledVariable(sb1Var);
            singleDimenDevApi$commonSendNotify$1.I$0 = 0;
            singleDimenDevApi$commonSendNotify$1.label = 1;
            objB = sb1Var.b(singleDimenDevApi$commonSendNotify$1);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aaaVar = (aaa) singleDimenDevApi$commonSendNotify$1.L$3;
            insightDeviceApi = (InsightDeviceApi) singleDimenDevApi$commonSendNotify$1.L$2;
            singleDimenType = (SingleDimenType) singleDimenDevApi$commonSendNotify$1.L$0;
            ResultKt.throwOnFailure(objB);
        }
        InsightDeviceApi insightDeviceApi2 = insightDeviceApi;
        List<r51> list = (List) objB;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (r51 r51Var : list) {
            arrayList.add(r51Var.getFinalVisibleType() + r51Var.getDeviceTitle());
        }
        f2b.o("SingleDimenDevApi", "commonSendNotify count logics:" + arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : (Iterable) objB) {
            if (((r51) obj).getDeviceTitle().length() > 0) {
                arrayList2.add(obj);
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList2, new c());
        f2b.o("SingleDimenDevApi", "commonSendNotify dimenType:" + singleDimenType + ", finalCountVisibleLogic:" + listSortedWith);
        r51 r51Var2 = !listSortedWith.isEmpty() ? (r51) CollectionsKt.first(listSortedWith) : null;
        if (r51Var2 != null) {
            if (r51Var2.getFinalVisibleType() == Sleep.SLEEP_SCORE_WEEK || r51Var2.getFinalVisibleType() == Snore.SNORE_RISK_WEEK) {
                f2b.o("SingleDimenDevApi", "this logic type has send:" + r51Var2.getFinalVisibleType());
                return Unit.INSTANCE;
            }
            TrackUtil trackUtil = TrackUtil.a;
            TrackUtil.NotifySource notifySource = TrackUtil.NotifySource.LOCAL;
            z2b finalVisibleType = r51Var2.getFinalVisibleType();
            Intrinsics.checkNotNull(finalVisibleType);
            trackUtil.d(notifySource, finalVisibleType.getNotifyId());
            int category = NotifyCategoryId.SINGLE_DIMEN.getCategory();
            z2b finalVisibleType2 = r51Var2.getFinalVisibleType();
            Intrinsics.checkNotNull(finalVisibleType2);
            insightDeviceApi2.G(category, finalVisibleType2.getNotifyId(), r51Var2.getDeviceTitle(), r51Var2.getDeviceContent(), new Function0() { // from class: com.oplus.aiunit.vision.qki
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SingleDimenDevApi.l(aaaVar, singleDimenType);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public final r9a m() {
        return (r9a) this.insightWord.getValue();
    }

    public final boolean n(InsightRepository.DevScoreData scoreData) {
        return scoreData.getAfterAvgScore() < scoreData.getBeforeAvgScore() && g8a.a(lo4.managerApi.getCurrActiveMac()).w2();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(Continuation<? super Unit> continuation) {
        SingleDimenDevApi$sendNotify$1 singleDimenDevApi$sendNotify$1;
        Iterator it;
        aaa aaaVar;
        InsightDeviceApi insightDeviceApi;
        int i;
        List list;
        Object obj;
        if (continuation instanceof SingleDimenDevApi$sendNotify$1) {
            singleDimenDevApi$sendNotify$1 = (SingleDimenDevApi$sendNotify$1) continuation;
            int i2 = singleDimenDevApi$sendNotify$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                singleDimenDevApi$sendNotify$1.label = i2 - Integer.MIN_VALUE;
            } else {
                singleDimenDevApi$sendNotify$1 = new SingleDimenDevApi$sendNotify$1(this, continuation);
            }
        }
        Object obj2 = singleDimenDevApi$sendNotify$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = singleDimenDevApi$sendNotify$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj2);
            aaa aaaVarN = this.insightSync.n();
            InsightDeviceApi insightDeviceApiP = this.insightSync.p();
            SingleDimenType[] singleDimenTypeArrValues = SingleDimenType.values();
            ArrayList arrayList = new ArrayList();
            for (SingleDimenType singleDimenType : singleDimenTypeArrValues) {
                if (aaaVarN.p(singleDimenType)) {
                    arrayList.add(singleDimenType);
                }
            }
            f2b.o("SingleDimenDevApi", "sendNotify canSendModule:" + arrayList);
            it = arrayList.iterator();
            aaaVar = aaaVarN;
            insightDeviceApi = insightDeviceApiP;
            i = 0;
            list = arrayList;
            obj = arrayList;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = singleDimenDevApi$sendNotify$1.I$0;
            it = (Iterator) singleDimenDevApi$sendNotify$1.L$4;
            Object obj3 = (Iterable) singleDimenDevApi$sendNotify$1.L$3;
            list = (List) singleDimenDevApi$sendNotify$1.L$2;
            insightDeviceApi = (InsightDeviceApi) singleDimenDevApi$sendNotify$1.L$1;
            aaaVar = (aaa) singleDimenDevApi$sendNotify$1.L$0;
            ResultKt.throwOnFailure(obj2);
            obj = obj3;
        }
        while (it.hasNext()) {
            Object next = it.next();
            SingleDimenType singleDimenType2 = (SingleDimenType) next;
            singleDimenDevApi$sendNotify$1.L$0 = aaaVar;
            singleDimenDevApi$sendNotify$1.L$1 = insightDeviceApi;
            singleDimenDevApi$sendNotify$1.L$2 = SpillingKt.nullOutSpilledVariable(list);
            singleDimenDevApi$sendNotify$1.L$3 = SpillingKt.nullOutSpilledVariable(obj);
            singleDimenDevApi$sendNotify$1.L$4 = it;
            singleDimenDevApi$sendNotify$1.L$5 = SpillingKt.nullOutSpilledVariable(next);
            singleDimenDevApi$sendNotify$1.L$6 = SpillingKt.nullOutSpilledVariable(singleDimenType2);
            singleDimenDevApi$sendNotify$1.I$0 = i;
            singleDimenDevApi$sendNotify$1.I$1 = 0;
            singleDimenDevApi$sendNotify$1.label = 1;
            if (r(singleDimenType2, aaaVar, insightDeviceApi, singleDimenDevApi$sendNotify$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    public final void q() {
        f2b.o("SingleDimenDevApi", "sendOnlyData");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new SingleDimenDevApi$sendOnlyData$1(this, null), 3, null);
    }

    public final Object r(SingleDimenType singleDimenType, aaa aaaVar, InsightDeviceApi insightDeviceApi, Continuation<? super Unit> continuation) {
        Object objK;
        int i = b.$EnumSwitchMapping$0[singleDimenType.ordinal()];
        if (i == 1) {
            Object objK2 = k(SingleDimenType.SINGLE_SLEEP, new SleepModuleLogic(), insightDeviceApi, aaaVar, continuation);
            return objK2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK2 : Unit.INSTANCE;
        }
        if (i != 2) {
            return (i == 3 && (objK = k(SingleDimenType.SINGLE_HEART, new HeartRateModuleLogic(), insightDeviceApi, aaaVar, continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objK : Unit.INSTANCE;
        }
        Object objK3 = k(SingleDimenType.SINGLE_SNORE, new SnoreModuleLogic(), insightDeviceApi, aaaVar, continuation);
        return objK3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK3 : Unit.INSTANCE;
    }

    public final void s() {
        f2b.o("SingleDimenDevApi", "sendSleepScoreData");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new SingleDimenDevApi$sendSleepScoreData$1(this, null), 3, null);
    }

    public final void t() {
        f2b.o("SingleDimenDevApi", "sendSleepSnoreData");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new SingleDimenDevApi$sendSleepSnoreData$1(this, null), 3, null);
    }
}
