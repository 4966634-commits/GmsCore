package com.heytap.health.cervical_vertebra.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.cervicalspine.CervicalSpineAction;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.cervical_vertebra.viewmodel.MobilityHistoryViewModel;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.kbc;
import io.reactivex.rxjava3.disposables.a;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0017\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R5\u0010\u001c\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00180\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\bR\u001b\u0010!\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0010\u001a\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/heytap/health/cervical_vertebra/viewmodel/MobilityHistoryViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "Landroidx/lifecycle/LiveData;", "", "Lcom/heytap/databaseengine/model/cervicalspine/CervicalSpineAction;", "v", "()Landroidx/lifecycle/LiveData;", "", "timestamp", "", "z", "(J)I", "Lcom/oplus/aiunit/vision/kbc;", "j", "Lkotlin/Lazy;", "y", "()Lcom/oplus/aiunit/vision/kbc;", "repository", "Landroidx/lifecycle/MutableLiveData;", "k", "Landroidx/lifecycle/MutableLiveData;", "_historyData", "Lkotlin/Pair;", CmcdData.STREAM_TYPE_LIVE, "Landroidx/lifecycle/LiveData;", "x", "dataGroupByYear", "Ljava/util/Calendar;", CmcdData.OBJECT_TYPE_MANIFEST, "w", "()Ljava/util/Calendar;", "calendar", "n", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobilityHistoryViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobilityHistoryViewModel.kt\ncom/heytap/health/cervical_vertebra/viewmodel/MobilityHistoryViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,67:1\n1869#2,2:68\n*S KotlinDebug\n*F\n+ 1 MobilityHistoryViewModel.kt\ncom/heytap/health/cervical_vertebra/viewmodel/MobilityHistoryViewModel\n*L\n24#1:68,2\n*E\n"})
/* loaded from: classes8.dex */
public final class MobilityHistoryViewModel extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy repository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.pbc
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MobilityHistoryViewModel.A();
        }
    });

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<CervicalSpineAction>> _historyData;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final LiveData<List<Pair<Integer, List<CervicalSpineAction>>>> dataGroupByYear;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy calendar;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            if (commonBackBean.getObj() == null) {
                f2b.v("MobilityHistoryViewMode", "commonBackBean.obj=null, errorCode=" + commonBackBean.getErrorCode());
                MobilityHistoryViewModel.this._historyData.postValue(null);
                return;
            }
            Object obj = commonBackBean.getObj();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.cervicalspine.CervicalSpineAction>");
            List list = (List) obj;
            if (!list.isEmpty()) {
                MobilityHistoryViewModel.this._historyData.postValue(list);
            } else {
                f2b.v("MobilityHistoryViewMode", "fetchHistoryData data null");
                MobilityHistoryViewModel.this._historyData.postValue(null);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            MobilityHistoryViewModel.this._historyData.postValue(null);
            f2b.h("MobilityHistoryViewMode", "fetchHistoryData failed: ", throwable);
        }
    }

    public MobilityHistoryViewModel() {
        MutableLiveData<List<CervicalSpineAction>> mutableLiveData = new MutableLiveData<>();
        this._historyData = mutableLiveData;
        this.dataGroupByYear = Transformations.map(mutableLiveData, new Function1() { // from class: com.oplus.aiunit.vision.qbc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MobilityHistoryViewModel.u(this.i, (List) obj);
            }
        });
        this.calendar = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.rbc
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MobilityHistoryViewModel.t();
            }
        });
    }

    public static final kbc A() {
        return new kbc();
    }

    public static final Calendar t() {
        return Calendar.getInstance();
    }

    public static final List u(MobilityHistoryViewModel mobilityHistoryViewModel, List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CervicalSpineAction cervicalSpineAction = (CervicalSpineAction) it.next();
                int iZ = mobilityHistoryViewModel.z(cervicalSpineAction.getStartTimestamp());
                LinkedList linkedList = (LinkedList) linkedHashMap.get(Integer.valueOf(iZ));
                if (linkedList == null) {
                    linkedList = new LinkedList();
                    linkedHashMap.put(Integer.valueOf(iZ), linkedList);
                }
                linkedList.add(cervicalSpineAction);
            }
        }
        return MapsKt.toList(linkedHashMap);
    }

    @NotNull
    public final LiveData<List<CervicalSpineAction>> v() {
        a aVarB = y().c().b(new b(), new c());
        Intrinsics.checkNotNullExpressionValue(aVarB, "subscribe(...)");
        n(aVarB);
        return this._historyData;
    }

    public final Calendar w() {
        Object value = this.calendar.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Calendar) value;
    }

    @NotNull
    public final LiveData<List<Pair<Integer, List<CervicalSpineAction>>>> x() {
        return this.dataGroupByYear;
    }

    public final kbc y() {
        return (kbc) this.repository.getValue();
    }

    public final int z(long timestamp) {
        w().setTimeInMillis(timestamp);
        return w().get(1);
    }
}
