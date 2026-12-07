package com.heytap.health.settings.watch.sporthealthsettings2.autorecognizesport;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.res.Resources;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.settings.R$array;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel;
import com.heytap.sporthealth.blib.basic.BasicStateViewModel;
import com.heytap.sporthealth.blib.helper.ExpandKt;
import com.oplus.aiunit.vision.PrefStruct;
import com.oplus.aiunit.vision.bbo;
import com.oplus.aiunit.vision.bwk;
import com.oplus.aiunit.vision.hyj;
import com.oplus.aiunit.vision.jyk;
import com.oplus.aiunit.vision.kki;
import com.oplus.aiunit.vision.w0h;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\"\u0010\u0013\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u001c\u0010\u0018¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/autorecognizesport/AutoRecognizeSportViewModel;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingBaseViewModel;", "Lcom/oplus/aiunit/vision/hyj;", "Landroidx/lifecycle/SavedStateHandle;", "stateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "", "m0", "()Z", "", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "w0", "()Ljava/util/Set;", "I", "(Landroidx/lifecycle/SavedStateHandle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/bwk;", "sportType", XmlReader.VALUE_ENABLE, "H0", "(Lcom/oplus/aiunit/vision/bwk;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/app/Activity;", "activity", "G0", "(Landroid/app/Activity;Lcom/oplus/aiunit/vision/bwk;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "J0", "()Lcom/oplus/aiunit/vision/hyj;", "", "I0", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAutoRecognizeSportUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoRecognizeSportUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/autorecognizesport/AutoRecognizeSportViewModel\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,271:1\n351#2,11:272\n*S KotlinDebug\n*F\n+ 1 AutoRecognizeSportUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/autorecognizesport/AutoRecognizeSportViewModel\n*L\n256#1:272,11\n*E\n"})
/* loaded from: classes11.dex */
public final class AutoRecognizeSportViewModel extends SHSettingBaseViewModel<hyj> {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements DialogInterface.OnClickListener {
        public final /* synthetic */ CancellableContinuation<Integer> i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(CancellableContinuation<? super Integer> cancellableContinuation) {
            this.i = cancellableContinuation;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            if (this.i.isActive()) {
                CancellableContinuation<Integer> cancellableContinuation = this.i;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(Integer.valueOf(i == Integer.MIN_VALUE ? -1 : i + 1)));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoRecognizeSportViewModel(@NotNull SavedStateHandle stateHandle) {
        super(stateHandle);
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G0(@NotNull Activity activity, @NotNull bwk bwkVar, @NotNull Continuation<? super Boolean> continuation) throws Resources.NotFoundException {
        AutoRecognizeSportViewModel$changeRecordType$1 autoRecognizeSportViewModel$changeRecordType$1;
        int iIntValue;
        Object objA;
        Activity activity2;
        bwk bwkVar2;
        Object objA0;
        int i;
        if (continuation instanceof AutoRecognizeSportViewModel$changeRecordType$1) {
            autoRecognizeSportViewModel$changeRecordType$1 = (AutoRecognizeSportViewModel$changeRecordType$1) continuation;
            int i2 = autoRecognizeSportViewModel$changeRecordType$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                autoRecognizeSportViewModel$changeRecordType$1.label = i2 - Integer.MIN_VALUE;
            } else {
                autoRecognizeSportViewModel$changeRecordType$1 = new AutoRecognizeSportViewModel$changeRecordType$1(this, continuation);
            }
        }
        Object objI0 = autoRecognizeSportViewModel$changeRecordType$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = autoRecognizeSportViewModel$changeRecordType$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objI0);
            autoRecognizeSportViewModel$changeRecordType$1.L$0 = SpillingKt.nullOutSpilledVariable(activity);
            autoRecognizeSportViewModel$changeRecordType$1.L$1 = bwkVar;
            autoRecognizeSportViewModel$changeRecordType$1.label = 1;
            objI0 = I0(activity, bwkVar, autoRecognizeSportViewModel$changeRecordType$1);
            if (objI0 != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = autoRecognizeSportViewModel$changeRecordType$1.I$0;
                bwkVar2 = (bwk) autoRecognizeSportViewModel$changeRecordType$1.L$1;
                ResultKt.throwOnFailure(objI0);
                if (((Boolean) objI0).booleanValue()) {
                    return Boxing.boxBoolean(false);
                }
                bwkVar2.f(i);
                return Boxing.boxBoolean(true);
            }
            int i4 = autoRecognizeSportViewModel$changeRecordType$1.I$0;
            AutoRecognizeSportViewModel autoRecognizeSportViewModel = (AutoRecognizeSportViewModel) autoRecognizeSportViewModel$changeRecordType$1.L$2;
            bwk bwkVar3 = (bwk) autoRecognizeSportViewModel$changeRecordType$1.L$1;
            Activity activity3 = (Activity) autoRecognizeSportViewModel$changeRecordType$1.L$0;
            ResultKt.throwOnFailure(objI0);
            iIntValue = i4;
            this = autoRecognizeSportViewModel;
            bwkVar2 = bwkVar3;
            activity2 = activity3;
            objA = objI0;
            autoRecognizeSportViewModel$changeRecordType$1.L$0 = SpillingKt.nullOutSpilledVariable(activity2);
            autoRecognizeSportViewModel$changeRecordType$1.L$1 = bwkVar2;
            autoRecognizeSportViewModel$changeRecordType$1.L$2 = null;
            autoRecognizeSportViewModel$changeRecordType$1.I$0 = iIntValue;
            autoRecognizeSportViewModel$changeRecordType$1.label = 3;
            objA0 = this.A0((Integer) objA, autoRecognizeSportViewModel$changeRecordType$1);
            if (objA0 != coroutine_suspended) {
                int i5 = iIntValue;
                objI0 = objA0;
                i = i5;
                if (((Boolean) objI0).booleanValue()) {
                }
            }
            return coroutine_suspended;
        }
        bwkVar = (bwk) autoRecognizeSportViewModel$changeRecordType$1.L$1;
        activity = (Activity) autoRecognizeSportViewModel$changeRecordType$1.L$0;
        ResultKt.throwOnFailure(objI0);
        iIntValue = ((Number) objI0).intValue();
        if (iIntValue < 0) {
            return Boxing.boxBoolean(false);
        }
        MutableLiveData<Integer> mutableLiveDataR = p0().r(bwkVar.getType(), MapsKt.mapOf(TuplesKt.to(bwkVar.getType(), bbo.h(bwkVar.getDetail().getIsCheck())), TuplesKt.to(bwkVar.getRecordTypeKey(), String.valueOf(iIntValue))));
        autoRecognizeSportViewModel$changeRecordType$1.L$0 = SpillingKt.nullOutSpilledVariable(activity);
        autoRecognizeSportViewModel$changeRecordType$1.L$1 = bwkVar;
        autoRecognizeSportViewModel$changeRecordType$1.L$2 = this;
        autoRecognizeSportViewModel$changeRecordType$1.I$0 = iIntValue;
        autoRecognizeSportViewModel$changeRecordType$1.label = 2;
        objA = ExpandKt.a(mutableLiveDataR, autoRecognizeSportViewModel$changeRecordType$1);
        if (objA != coroutine_suspended) {
            bwk bwkVar4 = bwkVar;
            activity2 = activity;
            bwkVar2 = bwkVar4;
            autoRecognizeSportViewModel$changeRecordType$1.L$0 = SpillingKt.nullOutSpilledVariable(activity2);
            autoRecognizeSportViewModel$changeRecordType$1.L$1 = bwkVar2;
            autoRecognizeSportViewModel$changeRecordType$1.L$2 = null;
            autoRecognizeSportViewModel$changeRecordType$1.I$0 = iIntValue;
            autoRecognizeSportViewModel$changeRecordType$1.label = 3;
            objA0 = this.A0((Integer) objA, autoRecognizeSportViewModel$changeRecordType$1);
            if (objA0 != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object H0(@Nullable bwk bwkVar, boolean z, @NotNull Continuation<? super Boolean> continuation) {
        AutoRecognizeSportViewModel$changeState$1 autoRecognizeSportViewModel$changeState$1;
        if (continuation instanceof AutoRecognizeSportViewModel$changeState$1) {
            autoRecognizeSportViewModel$changeState$1 = (AutoRecognizeSportViewModel$changeState$1) continuation;
            int i = autoRecognizeSportViewModel$changeState$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                autoRecognizeSportViewModel$changeState$1.label = i - Integer.MIN_VALUE;
            } else {
                autoRecognizeSportViewModel$changeState$1 = new AutoRecognizeSportViewModel$changeState$1(this, continuation);
            }
        }
        AutoRecognizeSportViewModel$changeState$1 autoRecognizeSportViewModel$changeState$12 = autoRecognizeSportViewModel$changeState$1;
        Object objC = autoRecognizeSportViewModel$changeState$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = autoRecognizeSportViewModel$changeState$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            AutoRecognizeSportViewModel$changeState$2 autoRecognizeSportViewModel$changeState$2 = new AutoRecognizeSportViewModel$changeState$2(this, bwkVar, z, null);
            autoRecognizeSportViewModel$changeState$12.L$0 = SpillingKt.nullOutSpilledVariable(bwkVar);
            autoRecognizeSportViewModel$changeState$12.Z$0 = z;
            autoRecognizeSportViewModel$changeState$12.label = 1;
            objC = BasicStateViewModel.C(this, null, autoRecognizeSportViewModel$changeState$2, autoRecognizeSportViewModel$changeState$12, 1, null);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
        }
        Boolean bool = (Boolean) objC;
        return Boxing.boxBoolean(bool != null ? bool.booleanValue() : false);
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicStateViewModel
    @Nullable
    public Object I(@NotNull SavedStateHandle savedStateHandle, @NotNull Continuation<? super hyj> continuation) {
        return J0();
    }

    public final Object I0(Activity activity, bwk bwkVar, Continuation<? super Integer> continuation) throws Resources.NotFoundException {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        String strM = w0h.m(R$string.settings_health_auto_recognize_sport_record_type, bwkVar.getDetail().getTitle());
        String[] strArrP = w0h.p(R$array.settings_sport_record_type);
        boolean[] zArr = new boolean[2];
        int i = 0;
        while (i < 2) {
            int i2 = i + 1;
            zArr[i] = bwkVar.getRecordType() == i2;
            i = i2;
        }
        kki.D(activity, strM, null, strArrP, null, zArr, new a(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final hyj J0() {
        jyk sportsAutoRecognize = p0().v().getSportsAutoRecognize();
        boolean zP0 = h0().P0();
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        listCreateListBuilder.add(new bwk(SportHealthSetting.AUTO_RECOGNIZE_SPORT_RUN_ENABLE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_RUN_RECORDTYPE, sportsAutoRecognize.getSportRunRecordType(), new PrefStruct(w0h.j(R$string.settings_health_auto_recognize_sport_run), null, null, sportsAutoRecognize.getSportRunEnable(), false, 22, null)));
        listCreateListBuilder.add(new bwk(SportHealthSetting.AUTO_RECOGNIZE_SPORT_WALK_ENABLE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_WALK_RECORDTYPE, sportsAutoRecognize.getSportWalkRecordType(), new PrefStruct(w0h.j(R$string.settings_health_auto_recognize_sport_walk), null, null, sportsAutoRecognize.getSportWalkEnable(), false, 22, null)));
        if (zP0) {
            listCreateListBuilder.add(new bwk(SportHealthSetting.AUTO_RECOGNIZE_SPORT_ROWING_ENABLE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_ROWING_RECORDTYPE, sportsAutoRecognize.getSportRowingRecordType(), new PrefStruct(w0h.j(R$string.settings_health_auto_recognize_sport_rowing), null, null, sportsAutoRecognize.getSportRowingEnable(), false, 22, null)));
            listCreateListBuilder.add(new bwk(SportHealthSetting.AUTO_RECOGNIZE_SPORT_ELLIPTICAL_ENABLE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_ELLIPTICAL_RECORDTYPE, sportsAutoRecognize.getSportEllipticalRecordType(), new PrefStruct(w0h.j(R$string.settings_health_auto_recognize_sport_elliptical), null, null, sportsAutoRecognize.getSportEllipticalEnable(), false, 22, null)));
        }
        listCreateListBuilder.add(new bwk(SportHealthSetting.AUTO_RECOGNIZE_SPORT_RIDE_ENABLE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_RIDE_RECORDTYPE, sportsAutoRecognize.getSportRideRecordType(), new PrefStruct(w0h.j(R$string.settings_health_auto_recognize_sport_ride), null, null, sportsAutoRecognize.getSportRideEnable(), false, 22, null)));
        if (zP0) {
            listCreateListBuilder.add(new bwk(SportHealthSetting.AUTO_RECOGNIZE_SPORT_SWIM_ENABLE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_SWIM_RECORDTYPE, sportsAutoRecognize.getSportSwimRecordType(), new PrefStruct(w0h.j(R$string.settings_health_auto_recognize_sport_swim), null, null, sportsAutoRecognize.getSportSwimEnable(), false, 22, null)));
        }
        return new hyj(sportsAutoRecognize.getAutoRecognizeSportEnable(), CollectionsKt.build(listCreateListBuilder));
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel
    public boolean m0() {
        return false;
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel
    @NotNull
    public Set<SportHealthSetting> w0() {
        return SetsKt.linkedSetOf(SportHealthSetting.AUTO_RECOGNIZE_SPORT_ENABLE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_RUN_ENABLE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_RUN_RECORDTYPE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_WALK_ENABLE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_WALK_RECORDTYPE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_ROWING_ENABLE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_ROWING_RECORDTYPE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_ELLIPTICAL_ENABLE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_ELLIPTICAL_RECORDTYPE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_RIDE_ENABLE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_RIDE_RECORDTYPE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_SWIM_ENABLE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_SWIM_RECORDTYPE);
    }
}
