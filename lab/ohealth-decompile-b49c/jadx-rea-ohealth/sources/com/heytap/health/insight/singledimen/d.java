package com.heytap.health.insight.singledimen;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.health.insight.ModuleType;
import com.heytap.health.insight.singledimen.DimenDataFetcher;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.r51;
import com.oplus.aiunit.vision.ski;
import com.oplus.aiunit.vision.z2b;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u001b\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001a\u001a\u00020\u00042\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u0006¢\u0006\u0004\b\u001a\u0010\nJ\r\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u001cR!\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R!\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!¨\u0006'"}, d2 = {"Lcom/heytap/health/insight/singledimen/d;", "", "<init>", "()V", "", "k", "", "Lcom/oplus/aiunit/vision/ski;", "eventList", "n", "(Ljava/util/List;)V", "Lcom/heytap/health/health/insight/ModuleType;", "moduleType", TtmlNode.TAG_P, "(Lcom/heytap/health/health/insight/ModuleType;)V", "", CityBean.POS, "Lcom/oplus/aiunit/vision/r51;", "g", "(I)Lcom/oplus/aiunit/vision/r51;", "f", "(I)I", "", CmcdData.STREAM_TYPE_LIVE, "()Ljava/lang/String;", "contentLogics", CmcdData.OBJECT_TYPE_MANIFEST, "e", "()I", "Landroidx/lifecycle/MutableLiveData;", "b", "Lkotlin/Lazy;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Landroidx/lifecycle/MutableLiveData;", "logicLiveData", "Lcom/heytap/health/insight/singledimen/DimenDataFetcher;", "c", CmcdData.STREAMING_FORMAT_HLS, "dataFetcherLiveData", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class d {

    @NotNull
    public static final d a = new d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Lazy logicLiveData;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Lazy dataFetcherLiveData;
    public static final int d;

    static {
        f2b.o("InsightTrendCardControl", "create trendCardControl");
        logicLiveData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.pvn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.health.insight.singledimen.d.j();
            }
        });
        dataFetcherLiveData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.qvn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.health.insight.singledimen.d.d();
            }
        });
        d = 8;
    }

    public static final MutableLiveData d() {
        return new MutableLiveData();
    }

    public static final MutableLiveData j() {
        return new MutableLiveData();
    }

    public static final Unit o(DimenDataFetcher it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f2b.o("InsightTrendCardControl", "startCompute end:" + it);
        d dVar = a;
        DimenDataFetcher value = dVar.h().getValue();
        if (value != null && value.q() == 0 && it.q() == 0) {
            f2b.o("InsightTrendCardControl", "before and this time card size zero, do nothing refresh");
            return Unit.INSTANCE;
        }
        dVar.h().postValue(it);
        MutableLiveData<Integer> mutableLiveDataI = dVar.i();
        Integer value2 = dVar.i().getValue();
        mutableLiveDataI.postValue(Integer.valueOf((value2 != null ? value2.intValue() : 0) + 1));
        return Unit.INSTANCE;
    }

    public final int e() {
        DimenDataFetcher value = h().getValue();
        if (value != null) {
            return value.q();
        }
        return 0;
    }

    public final int f(int pos) {
        z2b finalVisibleType;
        f2b.o("InsightTrendCardControl", "getCardViewType allCard:" + l());
        DimenDataFetcher value = h().getValue();
        if (value == null) {
            return 39;
        }
        r51 r51VarN = value.n(pos);
        return ((r51VarN == null || (finalVisibleType = r51VarN.getFinalVisibleType()) == null) ? -1 : finalVisibleType.getId()) + 40;
    }

    @Nullable
    public final r51 g(int pos) {
        f2b.o("InsightTrendCardControl", "getContentLogic " + pos + ", dataFetcher:" + h().getValue());
        DimenDataFetcher value = h().getValue();
        if (value == null) {
            return null;
        }
        return value.n(pos);
    }

    public final MutableLiveData<DimenDataFetcher> h() {
        return (MutableLiveData) dataFetcherLiveData.getValue();
    }

    @NotNull
    public final MutableLiveData<Integer> i() {
        return (MutableLiveData) logicLiveData.getValue();
    }

    public final void k() {
        f2b.c("InsightTrendCardControl", "preloadData");
        n(CollectionsKt.emptyList());
    }

    @NotNull
    public final String l() {
        String strW;
        DimenDataFetcher value = h().getValue();
        if (value != null && (strW = value.w()) != null) {
            return strW;
        }
        return i().getValue() + ", card is null";
    }

    public final void m(@NotNull List<? extends r51> contentLogics) {
        Intrinsics.checkNotNullParameter(contentLogics, "contentLogics");
        DimenDataFetcher.INSTANCE.a(contentLogics);
    }

    public final void n(@NotNull List<? extends ski> eventList) {
        Intrinsics.checkNotNullParameter(eventList, "eventList");
        f2b.o("InsightTrendCardControl", "startCompute start:" + h().getValue());
        new DimenDataFetcher(eventList, new Function1() { // from class: com.oplus.aiunit.vision.rvn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.heytap.health.insight.singledimen.d.o((DimenDataFetcher) obj);
            }
        }).x();
    }

    public final void p(@NotNull ModuleType moduleType) {
        Intrinsics.checkNotNullParameter(moduleType, "moduleType");
        f2b.o("InsightTrendCardControl", "updateSingleModule " + moduleType);
        n(CollectionsKt.emptyList());
    }
}
