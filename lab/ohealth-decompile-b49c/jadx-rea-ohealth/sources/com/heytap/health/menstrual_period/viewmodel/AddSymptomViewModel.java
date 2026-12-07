package com.heytap.health.menstrual_period.viewmodel;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.menstrual_period.data.SymptomType;
import com.heytap.health.menstrual_period.datahandler.SimpleSymptom;
import com.heytap.health.menstrual_period.viewmodel.AddSymptomViewModel;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.bk4;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.xyl;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\f\b\u0007\u0018\u0000 S2\u00020\u0001:\u0001TB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\nJ%\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u00162\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u000f¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010#\u001a\u00020\bH\u0002¢\u0006\u0004\b#\u0010\u0003J\u000f\u0010$\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010\u0003R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001b\u0010.\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001b\u00103\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b1\u00102R\u0016\u00106\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R#\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u00168\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001d\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00120<8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R<\u0010F\u001a*\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00160Bj\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0016`C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER0\u0010H\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00120Bj\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0012`C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010ER\u001f\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010I0\u00168\u0006¢\u0006\f\n\u0004\bJ\u00108\u001a\u0004\bK\u0010:R\u001f\u0010O\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010I0\u00168\u0006¢\u0006\f\n\u0004\bM\u00108\u001a\u0004\bN\u0010:R\u001d\u0010R\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00168\u0006¢\u0006\f\n\u0004\bP\u00108\u001a\u0004\bQ\u0010:¨\u0006U"}, d2 = {"Lcom/heytap/health/menstrual_period/viewmodel/AddSymptomViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "Ljava/time/LocalDate;", "u", "()Ljava/time/LocalDate;", "date", "", "I", "(Ljava/time/LocalDate;)V", "K", "L", "Lcom/heytap/health/menstrual_period/data/SymptomType$Type;", "type", "", "Lcom/heytap/health/menstrual_period/data/SymptomType;", "symptomList", "", "C", "(Lcom/heytap/health/menstrual_period/data/SymptomType$Type;Ljava/util/List;)I", "symptomType", "Landroidx/compose/runtime/MutableState;", "B", "(Lcom/heytap/health/menstrual_period/data/SymptomType;)Landroidx/compose/runtime/MutableState;", "Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;", "symptomValueBase", "", "checked", "G", "(Lcom/heytap/health/menstrual_period/data/SymptomType;Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;Z)V", "Lcom/heytap/health/menstrual_period/datahandler/SimpleSymptom;", "x", "()Ljava/util/List;", "H", UserInfo.SEX_FEMALE, "M", "Lkotlinx/coroutines/CoroutineExceptionHandler;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "Lcom/heytap/health/menstrual_period/viewmodel/SymptomRepository;", "j", "Lkotlin/Lazy;", "z", "()Lcom/heytap/health/menstrual_period/viewmodel/SymptomRepository;", "repository", "Lcom/oplus/aiunit/vision/xyl;", "k", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Lcom/oplus/aiunit/vision/xyl;", "symptomDataHandler", CmcdData.STREAM_TYPE_LIVE, "Ljava/time/LocalDate;", "curDate", CmcdData.OBJECT_TYPE_MANIFEST, "Landroidx/compose/runtime/MutableState;", "v", "()Landroidx/compose/runtime/MutableState;", "curDateSymptom", "Landroidx/lifecycle/MediatorLiveData;", "n", "Landroidx/lifecycle/MediatorLiveData;", "y", "()Landroidx/lifecycle/MediatorLiveData;", "observeCurSymptomChangeLiveData", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "o", "Ljava/util/HashMap;", "curDaySymptomMap", TtmlNode.TAG_P, "oriSingleSymptomList", "", "q", "D", "weightState", "r", ExifInterface.LONGITUDE_EAST, "wristState", CmcdData.STREAMING_FORMAT_SS, "w", "enableState", "t", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddSymptomViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddSymptomViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/AddSymptomViewModel\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,159:1\n46#2,4:160\n13472#3,2:164\n13472#3,2:166\n1869#4,2:168\n1869#4,2:170\n1869#4,2:172\n*S KotlinDebug\n*F\n+ 1 AddSymptomViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/AddSymptomViewModel\n*L\n26#1:160,4\n84#1:164,2\n98#1:166,2\n102#1:168,2\n108#1:170,2\n149#1:172,2\n*E\n"})
/* loaded from: classes10.dex */
public final class AddSymptomViewModel extends ViewModel {
    public static final int u = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final CoroutineExceptionHandler exceptionHandler = new b(CoroutineExceptionHandler.INSTANCE);

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy repository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.hv
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AddSymptomViewModel.N();
        }
    });

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy symptomDataHandler = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.iv
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AddSymptomViewModel.O();
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public LocalDate curDate;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final MutableState<List<SymptomType>> curDateSymptom;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final MediatorLiveData<Integer> observeCurSymptomChangeLiveData;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final HashMap<SymptomType.Type, MutableState<Integer>> curDaySymptomMap;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final HashMap<SymptomType.Type, Integer> oriSingleSymptomList;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Float> weightState;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Float> wristState;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> enableState;

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 AddSymptomViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/AddSymptomViewModel\n*L\n1#1,48:1\n27#2,2:49\n*E\n"})
    public static final class b extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public b(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.g("SymptomDetailViewModel", "AddSymptomViewModel " + exception.getMessage());
        }
    }

    public AddSymptomViewModel() {
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        this.curDate = localDateNow;
        this.curDateSymptom = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
        this.observeCurSymptomChangeLiveData = new MediatorLiveData<>();
        this.curDaySymptomMap = new HashMap<>();
        this.oriSingleSymptomList = new HashMap<>();
        this.weightState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.wristState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.enableState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
    }

    public static final SymptomRepository N() {
        return new SymptomRepository();
    }

    public static final xyl O() {
        return new xyl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u, reason: from getter */
    public final LocalDate getCurDate() {
        return this.curDate;
    }

    public final xyl A() {
        return (xyl) this.symptomDataHandler.getValue();
    }

    @NotNull
    public final MutableState<Integer> B(@NotNull SymptomType symptomType) {
        Intrinsics.checkNotNullParameter(symptomType, "symptomType");
        f2b.c("SymptomDetailViewModel", "curDaySumptomMap:" + this.curDaySymptomMap + Consistents.SPLIT_DOS + symptomType);
        if (this.curDaySymptomMap.isEmpty()) {
            H();
        }
        MutableState<Integer> mutableState = this.curDaySymptomMap.get(symptomType.getTypeValue());
        Intrinsics.checkNotNull(mutableState);
        return mutableState;
    }

    public final int C(@NotNull SymptomType.Type type, @Nullable List<? extends SymptomType> symptomList) {
        Intrinsics.checkNotNullParameter(type, "type");
        bk4.INSTANCE.b("SymptomDetailViewModel", "getSymptomValue ori:" + type + Consistents.SPLIT_DOS + symptomList);
        MutableState<Integer> mutableState = this.curDaySymptomMap.get(type);
        if (mutableState != null) {
            return mutableState.getValue().intValue();
        }
        return 0;
    }

    @NotNull
    public final MutableState<Float> D() {
        return this.weightState;
    }

    @NotNull
    public final MutableState<Float> E() {
        return this.wristState;
    }

    public final void F() {
        f2b.o("SymptomDetailViewModel", "initOriSingleSymptomList");
        if (!this.oriSingleSymptomList.isEmpty()) {
            f2b.o("SymptomDetailViewModel", "has already init oriSymptom");
            return;
        }
        if (this.oriSingleSymptomList.isEmpty()) {
            for (SymptomType.Type type : SymptomType.Type.values()) {
                this.oriSingleSymptomList.put(type, 0);
            }
        }
        for (SymptomType symptomType : this.curDateSymptom.getValue()) {
            this.oriSingleSymptomList.put(symptomType.getTypeValue(), Integer.valueOf(symptomType.getValue()));
        }
    }

    public final void G(@NotNull SymptomType symptomType, @NotNull SymptomType.SymptomValueBase symptomValueBase, boolean checked) {
        Intrinsics.checkNotNullParameter(symptomType, "symptomType");
        Intrinsics.checkNotNullParameter(symptomValueBase, "symptomValueBase");
        f2b.o("SymptomDetailViewModel", "modifyCurDaySymptom symptomType:" + symptomType + ", subType:" + symptomValueBase + ", checked:" + checked);
        symptomType.setSymptomChecked(symptomValueBase, checked);
        MutableState<Integer> mutableState = this.curDaySymptomMap.get(symptomType.getTypeValue());
        if (mutableState != null) {
            mutableState.setValue(Integer.valueOf(symptomType.getValue()));
        }
        this.enableState.setValue(Boolean.valueOf(!x().isEmpty()));
    }

    public final void H() {
        if (this.curDaySymptomMap.isEmpty()) {
            for (SymptomType.Type type : SymptomType.Type.values()) {
                this.curDaySymptomMap.put(type, SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null));
            }
        }
        M();
    }

    public final void I(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.curDate = date;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.exceptionHandler, null, new AddSymptomViewModel$querySymptomDetail$1(this, null), 2, null);
    }

    public final void K(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.exceptionHandler, null, new AddSymptomViewModel$queryWeight$1(this, date, null), 2, null);
    }

    public final void L(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.exceptionHandler, null, new AddSymptomViewModel$queryWrist$1(this, date, null), 2, null);
    }

    public final void M() {
        MutableState<Integer> mutableState;
        for (SymptomType symptomType : this.curDateSymptom.getValue()) {
            if (this.curDaySymptomMap.containsKey(symptomType.getTypeValue()) && (mutableState = this.curDaySymptomMap.get(symptomType.getTypeValue())) != null) {
                mutableState.setValue(Integer.valueOf(symptomType.getValue()));
            }
        }
    }

    @NotNull
    public final MutableState<List<SymptomType>> v() {
        return this.curDateSymptom;
    }

    @NotNull
    public final MutableState<Boolean> w() {
        return this.enableState;
    }

    @NotNull
    public final List<SimpleSymptom> x() {
        f2b.o("SymptomDetailViewModel", "insertModifiedSymptom");
        ArrayList arrayList = new ArrayList();
        Set<Map.Entry<SymptomType.Type, MutableState<Integer>>> setEntrySet = this.curDaySymptomMap.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            xyl xylVarA = A();
            int type = ((SymptomType.Type) entry.getKey()).getType();
            Object value = ((MutableState) entry.getValue()).getValue();
            Intrinsics.checkNotNull(value);
            SymptomType symptomTypeH = xyl.h(xylVarA, type, ((Number) value).intValue(), 0L, 0L, 12, null);
            Integer num = this.oriSingleSymptomList.get(entry.getKey());
            if (num != null && symptomTypeH.getValue() != num.intValue()) {
                symptomTypeH.setModifiedTime(System.currentTimeMillis());
                arrayList.add(symptomTypeH);
            }
        }
        return A().f(arrayList);
    }

    @NotNull
    public final MediatorLiveData<Integer> y() {
        return this.observeCurSymptomChangeLiveData;
    }

    public final SymptomRepository z() {
        return (SymptomRepository) this.repository.getValue();
    }
}
