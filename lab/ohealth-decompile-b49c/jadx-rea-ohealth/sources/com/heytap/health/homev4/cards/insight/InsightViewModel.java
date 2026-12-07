package com.heytap.health.homev4.cards.insight;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.health.insight.InsightService;
import com.heytap.health.homev4.cards.insight.InsightViewModel;
import com.oplus.aiunit.vision.baa;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ski;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.xx9;
import com.oplus.aiunit.vision.z45;
import java.util.ArrayList;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\u0003J\r\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u0003J\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u0003J\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\nJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0003J\u0011\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0019\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\n\"\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR!\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00040 8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010#R!\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040%8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/heytap/health/homev4/cards/insight/InsightViewModel;", "Lcom/oplus/aiunit/vision/xx9;", "<init>", "()V", "", "mergeSourceNum", "", "n", "(I)Z", "o", "()Z", "", "u", "r", "g", CmcdData.OBJECT_TYPE_MANIFEST, "v", "Landroidx/lifecycle/LiveData;", CmcdData.STREAMING_FORMAT_HLS, "()Landroidx/lifecycle/LiveData;", "b", "Z", "k", "t", "(Z)V", "preload", "Lcom/heytap/health/health/insight/InsightService;", "c", "Lkotlin/Lazy;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/heytap/health/health/insight/InsightService;", "insightService", "Landroidx/lifecycle/MutableLiveData;", "d", CmcdData.STREAM_TYPE_LIVE, "()Landroidx/lifecycle/MutableLiveData;", "refreshLiveData", "Landroidx/lifecycle/MediatorLiveData;", "e", "j", "()Landroidx/lifecycle/MediatorLiveData;", "mergeSourceLiveData", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class InsightViewModel implements xx9 {

    @NotNull
    public static final InsightViewModel a;

    /* renamed from: b, reason: from kotlin metadata */
    public static boolean preload;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Lazy insightService;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Lazy refreshLiveData;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Lazy mergeSourceLiveData;
    public static final int f;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function1 {
        public static final a i = new a();

        public final void a(Object obj) {
            InsightViewModel insightViewModel = InsightViewModel.a;
            Integer value = insightViewModel.j().getValue();
            int iIntValue = (value != null ? value.intValue() : 0) + 1;
            f2b.o("InsightHomeViewModel", "signsLiveData has back:" + iIntValue);
            insightViewModel.j().postValue(Integer.valueOf(iIntValue));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    static {
        InsightViewModel insightViewModel = new InsightViewModel();
        a = insightViewModel;
        insightService = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.xba
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InsightViewModel.p();
            }
        });
        refreshLiveData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.yba
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InsightViewModel.s();
            }
        });
        mergeSourceLiveData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.zba
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InsightViewModel.q();
            }
        });
        f2b.o("InsightHomeViewModel", "InsightViewModel startInsightCompute");
        insightViewModel.j().addSource(insightViewModel.i().y(), new b(a.i));
        insightViewModel.j().addSource(insightViewModel.i().v0(), new b(new Function1() { // from class: com.oplus.aiunit.vision.aca
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InsightViewModel.e((Integer) obj);
            }
        }));
        f = 8;
    }

    public static final Unit e(Integer num) {
        InsightViewModel insightViewModel = a;
        Integer value = insightViewModel.j().getValue();
        int iIntValue = (value != null ? value.intValue() : 0) + 1;
        f2b.o("InsightHomeViewModel", "getDimenLiveData has back:" + iIntValue);
        insightViewModel.j().postValue(Integer.valueOf(iIntValue));
        return Unit.INSTANCE;
    }

    public static final InsightService p() {
        return (InsightService) u1.c().g(InsightService.class);
    }

    public static final MediatorLiveData q() {
        return new MediatorLiveData();
    }

    public static final MutableLiveData s() {
        return new MutableLiveData();
    }

    public final void g() {
        baa.d(0L);
    }

    @NotNull
    public final LiveData<?> h() {
        return i().y();
    }

    public final InsightService i() {
        Object value = insightService.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (InsightService) value;
    }

    @NotNull
    public final MediatorLiveData<Integer> j() {
        return (MediatorLiveData) mergeSourceLiveData.getValue();
    }

    public final boolean k() {
        return preload;
    }

    @NotNull
    public final MutableLiveData<Integer> l() {
        return (MutableLiveData) refreshLiveData.getValue();
    }

    public final boolean m() {
        long jA = baa.a();
        f2b.o("InsightHomeViewModel", "checkIfNeedFetchDataAgain:" + z45.t(System.currentTimeMillis()) + ", lastFetchTime:" + z45.t(jA));
        return z45.t(System.currentTimeMillis()).isAfter(z45.t(jA));
    }

    public final boolean n(int mergeSourceNum) {
        return true;
    }

    public final boolean o() {
        return i().B();
    }

    public final void r() {
        f2b.o("InsightHomeViewModel", "InsightViewModel preloadDataForLaunch");
        preload = true;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new InsightViewModel$preloadDataForLaunch$1(null), 3, null);
    }

    public final void t(boolean z) {
        preload = z;
    }

    public final void u() {
        int iV2 = 5 - i().V2();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ski.a(iV2));
        if (i().B()) {
            arrayList.add(new ski.b());
        }
        i().L1(arrayList);
        f2b.o("InsightHomeViewModel", "refreshDimenCards " + arrayList);
    }

    public final void v() {
        i().M3();
    }
}
