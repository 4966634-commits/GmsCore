package com.heytap.sports.record.merge.vm;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.sports.record.merge.vm.SkiMergeViewModel;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.kqi;
import com.oplus.aiunit.vision.o56;
import com.oplus.aiunit.vision.pkg;
import com.oplus.aiunit.vision.sqi;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 02\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\u0004\b\n\u0010\bJ\u001b\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00050\u0004¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u00020\u00122\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0003J#\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u001c*\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R \u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010'R\"\u0010,\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010'R\u0018\u0010/\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00062"}, d2 = {"Lcom/heytap/sports/record/merge/vm/SkiMergeViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "w", "()Landroidx/lifecycle/MutableLiveData;", "", "x", "Lcom/oplus/aiunit/vision/kqi;", "z", "Lcom/heytap/databaseengine/model/OneTimeSport;", "y", "()Lcom/heytap/databaseengine/model/OneTimeSport;", "", "current", "", "C", "(J)V", "list", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/util/List;)V", "B", "Lkotlinx/coroutines/CoroutineScope;", "", "id", "Lkotlinx/coroutines/Deferred;", "v", "(Lkotlinx/coroutines/CoroutineScope;Ljava/lang/String;)Lkotlinx/coroutines/Deferred;", "j", "Lkotlinx/coroutines/CoroutineScope;", "mScope", "Lcom/oplus/aiunit/vision/sqi;", "k", "Lcom/oplus/aiunit/vision/sqi;", "mRepository", CmcdData.STREAM_TYPE_LIVE, "Landroidx/lifecycle/MutableLiveData;", "mListData", CmcdData.OBJECT_TYPE_MANIFEST, "mMergeData", "n", "mSkiFieldData", "o", "Lcom/heytap/databaseengine/model/OneTimeSport;", "mMergeOneTimeSport", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSkiMergeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SkiMergeViewModel.kt\ncom/heytap/sports/record/merge/vm/SkiMergeViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,163:1\n1869#2,2:164\n*S KotlinDebug\n*F\n+ 1 SkiMergeViewModel.kt\ncom/heytap/sports/record/merge/vm/SkiMergeViewModel\n*L\n62#1:164,2\n*E\n"})
/* loaded from: classes7.dex */
public final class SkiMergeViewModel extends BaseViewModel {
    public static final int q = 8;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mScope;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final sqi mRepository;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<TrackMetadataStat>> mListData;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Integer> mMergeData;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<kqi>> mSkiFieldData;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public OneTimeSport mMergeOneTimeSport;

    public SkiMergeViewModel() {
        CoroutineDispatcher io2 = Dispatchers.getIO();
        StringBuilder sb = new StringBuilder();
        sb.append(io2);
        this.mScope = CoroutineScopeKt.CoroutineScope(new CoroutineName(sb.toString()));
        this.mRepository = new sqi();
        this.mListData = new MutableLiveData<>();
        this.mMergeData = new MutableLiveData<>();
        this.mSkiFieldData = new MutableLiveData<>();
    }

    public static final Unit D(SkiMergeViewModel skiMergeViewModel, List list) {
        f2b.o("SkiMergeViewModel", "queryHistoryRecords size:" + (list != null ? Integer.valueOf(list.size()) : null));
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TrackMetadataStat trackMetadataStat = (TrackMetadataStat) it.next();
                if (!pkg.a.F(trackMetadataStat.getRunExtra()) || Intrinsics.areEqual(trackMetadataStat.getDeviceCategory(), o56.i)) {
                    f2b.o("SkiMergeViewModel", "queryHistoryRecords ski has not detail in runExtra");
                } else {
                    arrayList.add(trackMetadataStat);
                }
            }
        }
        skiMergeViewModel.mListData.postValue(arrayList);
        return Unit.INSTANCE;
    }

    public final void A(@NotNull List<? extends TrackMetadataStat> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        BuildersKt__Builders_commonKt.launch$default(this.mScope, null, null, new SkiMergeViewModel$merger$1(list, this, null), 3, null);
    }

    public final void B() {
        BuildersKt__Builders_commonKt.launch$default(this.mScope, null, null, new SkiMergeViewModel$querySkiField$1(this, null), 3, null);
    }

    public final void C(long current) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(current);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        calendar.add(5, -1);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.add(5, 3);
        this.mRepository.a(705, timeInMillis, calendar.getTimeInMillis() - 1, new Function1() { // from class: com.oplus.aiunit.vision.vqi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SkiMergeViewModel.D(this.i, (List) obj);
            }
        });
    }

    public final Deferred<OneTimeSport> v(CoroutineScope coroutineScope, String str) {
        return BuildersKt__Builders_commonKt.async$default(coroutineScope, null, CoroutineStart.LAZY, new SkiMergeViewModel$buildTaskAsync$1(this, str, null), 1, null);
    }

    @NotNull
    public final MutableLiveData<List<TrackMetadataStat>> w() {
        return this.mListData;
    }

    @NotNull
    public final MutableLiveData<Integer> x() {
        return this.mMergeData;
    }

    @Nullable
    public final OneTimeSport y() {
        OneTimeSport oneTimeSport = this.mMergeOneTimeSport;
        if (oneTimeSport != null) {
            return oneTimeSport.copyData();
        }
        return null;
    }

    @NotNull
    public final MutableLiveData<List<kqi>> z() {
        return this.mSkiFieldData;
    }
}
