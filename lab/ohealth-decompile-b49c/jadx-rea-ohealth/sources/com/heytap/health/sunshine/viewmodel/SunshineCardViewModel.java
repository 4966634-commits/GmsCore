package com.heytap.health.sunshine.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.sunshine.SunshineStat;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.health.storemodel.viewmodel.LastTimeViewModel;
import com.heytap.health.sunshine.model.SunshineRepository;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0002\u0017\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001c\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/sunshine/viewmodel/SunshineCardViewModel;", "Lcom/heytap/health/health/storemodel/viewmodel/LastTimeViewModel;", "<init>", "()V", "", "w", "", "y", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/sunshine/model/SunshineRepository;", "n", "Lcom/heytap/health/sunshine/model/SunshineRepository;", "mRepository", "Lcom/heytap/health/base/livedata/OLiveData;", "Lcom/heytap/health/sunshine/viewmodel/SunshineCardViewModel$b;", "o", "Lcom/heytap/health/base/livedata/OLiveData;", "_cardData", "Landroidx/lifecycle/LiveData;", "x", "()Landroidx/lifecycle/LiveData;", "cardData", TtmlNode.TAG_P, "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSunshineCardViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SunshineCardViewModel.kt\ncom/heytap/health/sunshine/viewmodel/SunshineCardViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,121:1\n543#2,6:122\n543#2,6:128\n*S KotlinDebug\n*F\n+ 1 SunshineCardViewModel.kt\ncom/heytap/health/sunshine/viewmodel/SunshineCardViewModel\n*L\n98#1:122,6\n99#1:128,6\n*E\n"})
/* loaded from: classes11.dex */
public final class SunshineCardViewModel extends LastTimeViewModel {
    public static final int q = 8;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final SunshineRepository mRepository;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<SunshineCardData> _cardData;

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0016\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/sunshine/viewmodel/SunshineCardViewModel$b;", "", "", "timeStamp", "", "duration", TypedValues.AttributesType.S_TARGET, "<init>", "(JII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "c", "()J", "b", "I", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.sunshine.viewmodel.SunshineCardViewModel$b, reason: from toString */
    public static final /* data */ class SunshineCardData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long timeStamp;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int duration;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int target;

        public SunshineCardData() {
            this(0L, 0, 0, 7, null);
        }

        /* renamed from: a, reason: from getter */
        public final int getDuration() {
            return this.duration;
        }

        /* renamed from: b, reason: from getter */
        public final int getTarget() {
            return this.target;
        }

        /* renamed from: c, reason: from getter */
        public final long getTimeStamp() {
            return this.timeStamp;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SunshineCardData)) {
                return false;
            }
            SunshineCardData sunshineCardData = (SunshineCardData) other;
            return this.timeStamp == sunshineCardData.timeStamp && this.duration == sunshineCardData.duration && this.target == sunshineCardData.target;
        }

        public int hashCode() {
            return (((Long.hashCode(this.timeStamp) * 31) + Integer.hashCode(this.duration)) * 31) + Integer.hashCode(this.target);
        }

        @NotNull
        public String toString() {
            return "SunshineCardData(timeStamp=" + this.timeStamp + ", duration=" + this.duration + ", target=" + this.target + ")";
        }

        public SunshineCardData(long j, int i, int i2) {
            this.timeStamp = j;
            this.duration = i;
            this.target = i2;
        }

        public /* synthetic */ SunshineCardData(long j, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 0L : j, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 20 : i2);
        }
    }

    public SunshineCardViewModel() {
        SunshineRepository sunshineRepository = new SunshineRepository();
        this.mRepository = sunshineRepository;
        s(sunshineRepository);
        this._cardData = new OLiveData<>();
    }

    public final void w() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), fw8.a.b("sunCardVM"), null, new SunshineCardViewModel$fetchCardMainData$1(this, null), 2, null);
    }

    @NotNull
    public final LiveData<SunshineCardData> x() {
        return this._cardData;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(Continuation<? super Long> continuation) {
        SunshineCardViewModel$resolveLastValidSunshineTime$1 sunshineCardViewModel$resolveLastValidSunshineTime$1;
        Object obj;
        Object objPrevious;
        if (continuation instanceof SunshineCardViewModel$resolveLastValidSunshineTime$1) {
            sunshineCardViewModel$resolveLastValidSunshineTime$1 = (SunshineCardViewModel$resolveLastValidSunshineTime$1) continuation;
            int i = sunshineCardViewModel$resolveLastValidSunshineTime$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sunshineCardViewModel$resolveLastValidSunshineTime$1.label = i - Integer.MIN_VALUE;
            } else {
                sunshineCardViewModel$resolveLastValidSunshineTime$1 = new SunshineCardViewModel$resolveLastValidSunshineTime$1(this, continuation);
            }
        }
        SunshineCardViewModel$resolveLastValidSunshineTime$1 sunshineCardViewModel$resolveLastValidSunshineTime$12 = sunshineCardViewModel$resolveLastValidSunshineTime$1;
        Object objH = sunshineCardViewModel$resolveLastValidSunshineTime$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sunshineCardViewModel$resolveLastValidSunshineTime$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objH);
            LocalDate localDateNow = LocalDate.now();
            LocalDateTime localDateTimeAtStartOfDay = localDateNow.minusDays(365L).atStartOfDay();
            Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay, "atStartOfDay(...)");
            long jY = z45.y(localDateTimeAtStartOfDay);
            LocalDateTime localDateTimeAtStartOfDay2 = localDateNow.plusDays(1L).atStartOfDay();
            Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay2, "atStartOfDay(...)");
            long jY2 = z45.y(localDateTimeAtStartOfDay2) - 1;
            SunshineRepository sunshineRepository = this.mRepository;
            sunshineCardViewModel$resolveLastValidSunshineTime$12.L$0 = SpillingKt.nullOutSpilledVariable(localDateNow);
            sunshineCardViewModel$resolveLastValidSunshineTime$12.J$0 = jY;
            sunshineCardViewModel$resolveLastValidSunshineTime$12.J$1 = jY2;
            sunshineCardViewModel$resolveLastValidSunshineTime$12.label = 1;
            objH = SunshineRepository.h(sunshineRepository, jY, jY2, 0, sunshineCardViewModel$resolveLastValidSunshineTime$12, 4, null);
            if (objH == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objH);
        }
        List list = (List) objH;
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            obj = null;
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            if (StringsKt.contains$default((CharSequence) ((SunshineStat) objPrevious).getDataClient(), (CharSequence) ":", false, 2, (Object) null)) {
                break;
            }
        }
        SunshineStat sunshineStat = (SunshineStat) objPrevious;
        if (sunshineStat == null) {
            ListIterator listIterator2 = list.listIterator(list.size());
            while (true) {
                if (!listIterator2.hasPrevious()) {
                    break;
                }
                Object objPrevious2 = listIterator2.previous();
                if (((SunshineStat) objPrevious2).getTotalDuration() > 0) {
                    obj = objPrevious2;
                    break;
                }
            }
            sunshineStat = (SunshineStat) obj;
        }
        return sunshineStat != null ? Boxing.boxLong(h55.a(sunshineStat.getDate())) : Boxing.boxLong(Long.MIN_VALUE);
    }
}
