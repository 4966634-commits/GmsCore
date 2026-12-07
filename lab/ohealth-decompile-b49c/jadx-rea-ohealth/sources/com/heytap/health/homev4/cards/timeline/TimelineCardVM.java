package com.heytap.health.homev4.cards.timeline;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.homev4.cards.timeline.TimelineCardVM;
import com.oplus.aiunit.vision.TimelineData;
import com.oplus.aiunit.vision.gin;
import com.oplus.aiunit.vision.hhn;
import com.oplus.aiunit.vision.vjm;
import com.oplus.aiunit.vision.xx9;
import com.oplus.aiunit.vision.yz4;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\u0011\u0010\fR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/heytap/health/homev4/cards/timeline/TimelineCardVM;", "Lcom/oplus/aiunit/vision/xx9;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroidx/lifecycle/LiveData;", "Lcom/oplus/aiunit/vision/ugn;", "g", "()Landroidx/lifecycle/LiveData;", "", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/heytap/health/homev4/cards/timeline/c;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/content/Context;)Ljava/util/List;", "f", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "logicList", "Landroidx/lifecycle/MutableLiveData;", "b", "Landroidx/lifecycle/MutableLiveData;", "itemAndTagLiveData", "", "c", "Z", CmcdData.STREAMING_FORMAT_HLS, "()Z", "j", "(Z)V", "needNotifyItemChanged", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimelineCardVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineCardVM.kt\ncom/heytap/health/homev4/cards/timeline/TimelineCardVM\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,121:1\n1056#2:122\n1869#2,2:123\n*S KotlinDebug\n*F\n+ 1 TimelineCardVM.kt\ncom/heytap/health/homev4/cards/timeline/TimelineCardVM\n*L\n54#1:122\n112#1:123,2\n*E\n"})
/* loaded from: classes10.dex */
public final class TimelineCardVM implements xx9 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<c> logicList;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<TimelineData> itemAndTagLiveData;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean needNotifyItemChanged;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.homev4.cards.timeline.TimelineCardVM$1", f = "TimelineCardVM.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.homev4.cards.timeline.TimelineCardVM$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TimelineCardVM.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TimelineCardVM timelineCardVM = TimelineCardVM.this;
                this.label = 1;
                if (timelineCardVM.d(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 TimelineCardVM.kt\ncom/heytap/health/homev4/cards/timeline/TimelineCardVM\n*L\n1#1,328:1\n54#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((vjm) t).getPriority()), Integer.valueOf(((vjm) t2).getPriority()));
        }
    }

    public TimelineCardVM(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.itemAndTagLiveData = new MutableLiveData<>();
        this.logicList = i(context);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AnonymousClass1(null), 3, null);
    }

    public static final int e(hhn node1, hhn node2) {
        Intrinsics.checkNotNullParameter(node1, "node1");
        Intrinsics.checkNotNullParameter(node2, "node2");
        if (node1.getStartTime() > node2.getStartTime()) {
            return 1;
        }
        if (node1.getStartTime() < node2.getStartTime()) {
            Intrinsics.compare(node1.getStartTime(), node2.getStartTime());
            return -1;
        }
        if (node1.getEndTime() != 0 || node2.getEndTime() <= 0) {
            return (node1.getEndTime() <= 0 || node2.getEndTime() != 0) ? 0 : -1;
        }
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(@NotNull Continuation<? super Unit> continuation) {
        TimelineCardVM$fetchAllData$1 timelineCardVM$fetchAllData$1;
        if (continuation instanceof TimelineCardVM$fetchAllData$1) {
            timelineCardVM$fetchAllData$1 = (TimelineCardVM$fetchAllData$1) continuation;
            int i = timelineCardVM$fetchAllData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                timelineCardVM$fetchAllData$1.label = i - Integer.MIN_VALUE;
            } else {
                timelineCardVM$fetchAllData$1 = new TimelineCardVM$fetchAllData$1(this, continuation);
            }
        }
        Object objF = timelineCardVM$fetchAllData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = timelineCardVM$fetchAllData$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objF);
            timelineCardVM$fetchAllData$1.label = 1;
            objF = f(timelineCardVM$fetchAllData$1);
            if (objF == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objF);
        }
        TimelineData timelineData = (TimelineData) objF;
        List<hhn> listA = timelineData.a();
        List listSortedWith = CollectionsKt.sortedWith(timelineData.b(), new a());
        gin ginVar = gin.a;
        ginVar.a("sortedTags", "size=" + listSortedWith.size() + " > " + listSortedWith);
        List<? extends hhn> listSortedWith2 = CollectionsKt.sortedWith(listA, new Comparator() { // from class: com.oplus.aiunit.vision.pgn
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return TimelineCardVM.e((hhn) obj, (hhn) obj2);
            }
        });
        ginVar.a("sortedNodes", "size=" + listSortedWith2.size() + " > " + listSortedWith2);
        List listAsReversed = CollectionsKt.asReversed(yz4.a.g(listSortedWith2));
        ginVar.a("finalNodes", "size=" + listAsReversed.size() + " > " + listAsReversed);
        this.itemAndTagLiveData.postValue(new TimelineData(listAsReversed, listSortedWith));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(Continuation<? super TimelineData> continuation) {
        TimelineCardVM$getAllNodesAndTags$1 timelineCardVM$getAllNodesAndTags$1;
        List<TimelineData> list;
        if (continuation instanceof TimelineCardVM$getAllNodesAndTags$1) {
            timelineCardVM$getAllNodesAndTags$1 = (TimelineCardVM$getAllNodesAndTags$1) continuation;
            int i = timelineCardVM$getAllNodesAndTags$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                timelineCardVM$getAllNodesAndTags$1.label = i - Integer.MIN_VALUE;
            } else {
                timelineCardVM$getAllNodesAndTags$1 = new TimelineCardVM$getAllNodesAndTags$1(this, continuation);
            }
        }
        Object obj = timelineCardVM$getAllNodesAndTags$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = timelineCardVM$getAllNodesAndTags$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            TimelineCardVM$getAllNodesAndTags$2 timelineCardVM$getAllNodesAndTags$2 = new TimelineCardVM$getAllNodesAndTags$2(this, arrayList, null);
            timelineCardVM$getAllNodesAndTags$1.L$0 = arrayList;
            timelineCardVM$getAllNodesAndTags$1.label = 1;
            if (SupervisorKt.supervisorScope(timelineCardVM$getAllNodesAndTags$2, timelineCardVM$getAllNodesAndTags$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = arrayList;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) timelineCardVM$getAllNodesAndTags$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (TimelineData timelineData : list) {
            arrayList2.addAll(timelineData.c());
            arrayList3.addAll(timelineData.d());
        }
        List<vjm> listD = yz4.a.d(arrayList3);
        gin ginVar = gin.a;
        ginVar.a("getAllNodes", "size=" + arrayList2.size() + " > " + arrayList2);
        ginVar.a("getAllTags", "size=" + listD.size() + " > " + listD);
        return new TimelineData(arrayList2, listD);
    }

    @NotNull
    public final LiveData<TimelineData> g() {
        return this.itemAndTagLiveData;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getNeedNotifyItemChanged() {
        return this.needNotifyItemChanged;
    }

    public final List<c> i(Context context) {
        return CollectionsKt.listOf((Object[]) new c[]{new TimelineSport(), new TimelineDailyActivity(), new TimelineSleep(), new TimelineHeartRate(), new TimelineBloodOxygen(), new TimelineECG(), new TimelineStress(), new TimelineRelax(), new TimelineCheckup(), new TimelineSedentary()});
    }

    public final void j(boolean z) {
        this.needNotifyItemChanged = z;
    }
}
