package com.heytap.health.menstrual_period.viewmodel;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.menstrual_period.data.SymptomType;
import com.heytap.health.menstrual_period.net.CycleNetRepository;
import com.heytap.health.menstrual_period.viewmodel.MarkSymptomViewModel;
import com.heytap.sporthealth.blib.helper.ExpandKt;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.r0c;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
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

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 12\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\u001d\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\t0%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020\u000e0+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00063"}, d2 = {"Lcom/heytap/health/menstrual_period/viewmodel/MarkSymptomViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "", "u", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/heytap/health/menstrual_period/data/SymptomType$Type;", "symptomType", "", "isChecked", "D", "(Lcom/heytap/health/menstrual_period/data/SymptomType$Type;Z)V", "C", "Lcom/heytap/health/menstrual_period/net/CycleNetRepository$MarkSymptoms;", "markedSymptom", "B", "(Lcom/heytap/health/menstrual_period/net/CycleNetRepository$MarkSymptoms;)V", "symptom1", "symptom2", "t", "(Lcom/heytap/health/menstrual_period/net/CycleNetRepository$MarkSymptoms;Lcom/heytap/health/menstrual_period/net/CycleNetRepository$MarkSymptoms;)Z", "v", "()Z", "Lcom/heytap/health/menstrual_period/net/CycleNetRepository;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "x", "()Lcom/heytap/health/menstrual_period/net/CycleNetRepository;", "cycleRepository", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "j", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "k", "Lcom/heytap/health/menstrual_period/net/CycleNetRepository$MarkSymptoms;", "oriSymptom", "Landroidx/compose/runtime/MutableState;", CmcdData.STREAM_TYPE_LIVE, "Landroidx/compose/runtime/MutableState;", "y", "()Landroidx/compose/runtime/MutableState;", "enableState", "Landroidx/lifecycle/MutableLiveData;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroidx/lifecycle/MutableLiveData;", "z", "()Landroidx/lifecycle/MutableLiveData;", "markedSymptomLiveData", "n", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkSymptomViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkSymptomViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/MarkSymptomViewModel\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,132:1\n46#2,4:133\n*S KotlinDebug\n*F\n+ 1 MarkSymptomViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/MarkSymptomViewModel\n*L\n36#1:133,4\n*E\n"})
/* loaded from: classes10.dex */
public final class MarkSymptomViewModel extends ViewModel {
    public static final int o = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleRepository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.m9b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MarkSymptomViewModel.w();
        }
    });

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final CoroutineExceptionHandler exceptionHandler = new b(CoroutineExceptionHandler.INSTANCE);

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public CycleNetRepository.MarkSymptoms oriSymptom = x().i();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> enableState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<CycleNetRepository.MarkSymptoms> markedSymptomLiveData = new MutableLiveData<>(x().i());

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 MarkSymptomViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/MarkSymptomViewModel\n*L\n1#1,48:1\n37#2,2:49\n*E\n"})
    public static final class b extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public b(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.g("MarkSymptomViewModel", "error:" + exception.getMessage());
        }
    }

    public static final CycleNetRepository w() {
        return new CycleNetRepository();
    }

    public final void A() {
        f2b.o("MarkSymptomViewModel", "queryFollowedSymptom");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.exceptionHandler, null, new MarkSymptomViewModel$queryFollowedSymptom$1(this, null), 2, null);
    }

    public final void B(CycleNetRepository.MarkSymptoms markedSymptom) {
        f2b.o("MarkSymptomViewModel", "saveMarkedSymptom:" + markedSymptom);
        r0c.k0(ExpandKt.b(markedSymptom));
    }

    public final void C() {
        f2b.o("MarkSymptomViewModel", "syncFollowedSymptom");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.exceptionHandler, null, new MarkSymptomViewModel$syncFollowedSymptom$1(this, null), 2, null);
    }

    public final void D(@NotNull SymptomType.Type symptomType, boolean isChecked) {
        Intrinsics.checkNotNullParameter(symptomType, "symptomType");
        f2b.o("MarkSymptomViewModel", "updateFollowedState " + symptomType + ", isChecked:" + isChecked);
        CycleNetRepository.MarkSymptoms value = this.markedSymptomLiveData.getValue();
        if ((value != null ? value.getFollowSymptoms() : null) == null) {
            f2b.g("MarkSymptomViewModel", "updateFollowedState liveData is null");
            return;
        }
        List mutableList = CollectionsKt.toMutableList((Collection) value.getFollowSymptoms());
        f2b.o("MarkSymptomViewModel", "updateFollowedState " + mutableList);
        if (isChecked && !mutableList.contains(Integer.valueOf(symptomType.getType()))) {
            mutableList.add(Integer.valueOf(symptomType.getType()));
        } else if (!isChecked && mutableList.contains(Integer.valueOf(symptomType.getType()))) {
            mutableList.remove(Integer.valueOf(symptomType.getType()));
        }
        this.markedSymptomLiveData.setValue(new CycleNetRepository.MarkSymptoms(CollectionsKt.toList(mutableList)));
        u();
    }

    public final boolean t(CycleNetRepository.MarkSymptoms symptom1, CycleNetRepository.MarkSymptoms symptom2) {
        if ((symptom1 != null ? symptom1.getFollowSymptoms() : null) == null) {
            if ((symptom2 != null ? symptom2.getFollowSymptoms() : null) == null) {
                return true;
            }
        }
        if ((symptom1 != null ? symptom1.getFollowSymptoms() : null) == null) {
            return false;
        }
        if ((symptom2 != null ? symptom2.getFollowSymptoms() : null) == null) {
            return false;
        }
        return Arrays.equals(CollectionsKt.toIntArray(symptom1.getFollowSymptoms()), CollectionsKt.toIntArray(symptom2.getFollowSymptoms()));
    }

    public final void u() {
        this.enableState.setValue(Boolean.valueOf(v()));
        f2b.o("MarkSymptomViewModel", "checkIfModified:" + this.enableState.getValue());
    }

    public final boolean v() {
        return !t(this.oriSymptom, this.markedSymptomLiveData.getValue());
    }

    public final CycleNetRepository x() {
        return (CycleNetRepository) this.cycleRepository.getValue();
    }

    @NotNull
    public final MutableState<Boolean> y() {
        return this.enableState;
    }

    @NotNull
    public final MutableLiveData<CycleNetRepository.MarkSymptoms> z() {
        return this.markedSymptomLiveData;
    }
}
