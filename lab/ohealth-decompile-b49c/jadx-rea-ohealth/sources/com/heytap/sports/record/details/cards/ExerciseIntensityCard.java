package com.heytap.sports.record.details.cards;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.view.View;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.sports.record.details.cards.ExerciseIntensityCard;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.oplus.aiunit.vision.ExerciseIntensityRecordState;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.vr5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\b\u0005*\u00016\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u0003J\u0013\u0010\u000f\u001a\u00020\b*\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010&R\u0018\u0010,\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020.0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u00102R\u0016\u00105\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00102R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u0006:"}, d2 = {"Lcom/heytap/sports/record/details/cards/ExerciseIntensityCard;", "Lcom/heytap/sports/record/details/cards/e0;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.STREAMING_FORMAT_HLS, "g", "Landroidx/compose/ui/platform/ComposeView;", "z", "(Landroidx/compose/ui/platform/ComposeView;)V", "", "tag", ExifInterface.GPS_DIRECTION_TRUE, "(Ljava/lang/String;)V", "U", "(Landroid/content/Context;)V", ExifInterface.LONGITUDE_WEST, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/oplus/aiunit/vision/g47;", "R", "()Lcom/oplus/aiunit/vision/g47;", "Landroid/content/BroadcastReceiver;", "t", "Landroid/content/BroadcastReceiver;", "dataRefreshReceiver", "Lcom/heytap/databaseengine/model/OneTimeSport;", "u", "Lcom/heytap/databaseengine/model/OneTimeSport;", "record", "", "v", "Ljava/lang/Long;", "startTime", "w", "endTime", "x", "Ljava/lang/String;", "deviceUniqueId", "Landroidx/compose/runtime/MutableState;", "", "y", "Landroidx/compose/runtime/MutableState;", "devConn", "Z", "isCardVisible", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "isDeviceListenerRegistered", "com/heytap/sports/record/details/cards/ExerciseIntensityCard$deviceConnListener$1", "B", "Lcom/heytap/sports/record/details/cards/ExerciseIntensityCard$deviceConnListener$1;", "deviceConnListener", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExerciseIntensityCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExerciseIntensityCard.kt\ncom/heytap/sports/record/details/cards/ExerciseIntensityCard\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1001:1\n1225#2,6:1002\n1225#2,6:1008\n1225#2,6:1014\n1225#2,6:1020\n*S KotlinDebug\n*F\n+ 1 ExerciseIntensityCard.kt\ncom/heytap/sports/record/details/cards/ExerciseIntensityCard\n*L\n213#1:1002,6\n214#1:1008,6\n216#1:1014,6\n234#1:1020,6\n*E\n"})
/* loaded from: classes7.dex */
public final class ExerciseIntensityCard extends e0 {

    /* renamed from: A, reason: from kotlin metadata */
    public boolean isDeviceListenerRegistered;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public BroadcastReceiver dataRefreshReceiver;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public OneTimeSport record;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public Long startTime;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public Long endTime;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public String deviceUniqueId;

    /* renamed from: z, reason: from kotlin metadata */
    public boolean isCardVisible;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> devConn = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final ExerciseIntensityCard$deviceConnListener$1 deviceConnListener = new vr5() { // from class: com.heytap.sports.record.details.cards.ExerciseIntensityCard$deviceConnListener$1
        @Override // com.oplus.aiunit.vision.vr5
        public void M6(UserDeviceInfo info, int state) {
            Intrinsics.checkNotNullParameter(info, "info");
            if (this.i.R().getIsThirdPartyTaycanRecord()) {
                return;
            }
            f2b.o("ExerciseIntensityCard", "[card]conn stat changed state(" + state + ")");
            LifecycleCoroutineScope lifecycleCoroutineScopeT = this.i.t();
            if (lifecycleCoroutineScopeT != null) {
                BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScopeT, null, null, new ExerciseIntensityCard$deviceConnListener$1$notifyConnectionState$1(this.i, null), 3, null);
            }
        }
    };

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit S(ExerciseIntensityCard exerciseIntensityCard, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(434339520, i, -1, "com.heytap.sports.record.details.cards.ExerciseIntensityCard.initCompose.<anonymous> (ExerciseIntensityCard.kt:209)");
            }
            if (exerciseIntensityCard.getMSportRecordViewModel() == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                return Unit.INSTANCE;
            }
            SportRecordViewModel mSportRecordViewModel = exerciseIntensityCard.getMSportRecordViewModel();
            Intrinsics.checkNotNull(mSportRecordViewModel);
            State stateObserveAsState = LiveDataAdapterKt.observeAsState(mSportRecordViewModel.P(), composer, 0);
            if (stateObserveAsState.getValue() == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                return Unit.INSTANCE;
            }
            Object objRememberedValue = composer.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                SportRecordViewModel mSportRecordViewModel2 = exerciseIntensityCard.getMSportRecordViewModel();
                Intrinsics.checkNotNull(mSportRecordViewModel2);
                objRememberedValue = mSportRecordViewModel2.N();
                composer.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                SportRecordViewModel mSportRecordViewModel3 = exerciseIntensityCard.getMSportRecordViewModel();
                Intrinsics.checkNotNull(mSportRecordViewModel3);
                objRememberedValue2 = mSportRecordViewModel3.O();
                composer.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue2;
            Object value = stateObserveAsState.getValue();
            Intrinsics.checkNotNull(value);
            OneTimeSport oneTimeSport = (OneTimeSport) value;
            boolean zChangedInstance = composer.changedInstance(exerciseIntensityCard) | composer.changedInstance(oneTimeSport);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new ExerciseIntensityCard$initCompose$1$1$1(exerciseIntensityCard, oneTimeSport, null);
                composer.updateRememberedValue(objRememberedValue3);
            }
            EffectsKt.LaunchedEffect(oneTimeSport, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue3, composer, 0);
            if (composer.rememberedValue() == companion.getEmpty()) {
                composer.updateRememberedValue(exerciseIntensityCard.devConn);
            }
            ExerciseIntensityCardKt.p(mutableState, exerciseIntensityCard.devConn, (ExerciseIntensityRecordState) mutableState2.getValue(), composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public final ExerciseIntensityRecordState R() {
        MutableState<ExerciseIntensityRecordState> mutableStateO;
        ExerciseIntensityRecordState value;
        SportRecordViewModel mSportRecordViewModel = getMSportRecordViewModel();
        return (mSportRecordViewModel == null || (mutableStateO = mSportRecordViewModel.O()) == null || (value = mutableStateO.getValue()) == null) ? new ExerciseIntensityRecordState(null, false, false, false, 15, null) : value;
    }

    public final void T(String tag) {
        LifecycleCoroutineScope lifecycleCoroutineScopeT = t();
        if (lifecycleCoroutineScopeT != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScopeT, null, null, new ExerciseIntensityCard$loadData$1(this, tag, null), 3, null);
        }
    }

    public final void U(Context context) {
        if (this.dataRefreshReceiver == null) {
            this.dataRefreshReceiver = new BroadcastReceiver() { // from class: com.heytap.sports.record.details.cards.ExerciseIntensityCard$registerBroadcast$1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context2, Intent intent) {
                    Integer numValueOf = intent != null ? Integer.valueOf(intent.getIntExtra("refresh_type", -1)) : null;
                    if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "com.heytap.health.action_data_refresh") && numValueOf != null && 26 == numValueOf.intValue()) {
                        f2b.o("ExerciseIntensityCard", "onReceive: BroadcastAction.ACTION_DATA_REFRESH");
                        this.a.T("broadcast-receiver");
                    }
                }
            };
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.heytap.health.action_data_refresh");
            BroadcastReceiver broadcastReceiver = this.dataRefreshReceiver;
            Intrinsics.checkNotNull(broadcastReceiver);
            orf.a(context, broadcastReceiver, intentFilter, 4);
            f2b.o("ExerciseIntensityCard", "registerBroadcast: ACTION_DATA_REFRESH");
        }
    }

    public final void V() {
        boolean z = this.isCardVisible && !R().getIsThirdPartyTaycanRecord();
        if (z && !this.isDeviceListenerRegistered) {
            lo4.managerApi.q(this.deviceConnListener);
            this.isDeviceListenerRegistered = true;
        } else {
            if (z || !this.isDeviceListenerRegistered) {
                return;
            }
            lo4.managerApi.B(this.deviceConnListener);
            this.isDeviceListenerRegistered = false;
        }
    }

    public final void W() {
        try {
            Context mContext = getMContext();
            if (mContext != null) {
                mContext.unregisterReceiver(this.dataRefreshReceiver);
                f2b.o("ExerciseIntensityCard", "unregisterBroadcast: ACTION_DATA_REFRESH");
            }
        } catch (Exception e) {
            f2b.g("ExerciseIntensityCard", "unregisterBroadcast exception: " + e.getMessage());
        }
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void g() {
        super.g();
        this.isCardVisible = false;
        V();
        W();
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void h() {
        super.h();
        this.isCardVisible = false;
        V();
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void i() {
        super.i();
        this.isCardVisible = true;
        V();
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        super.k(context, cardView);
        if (context != null) {
            U(context);
        }
    }

    @Override // com.heytap.sports.record.details.cards.e0
    public void z(@NotNull ComposeView composeView) {
        Intrinsics.checkNotNullParameter(composeView, "<this>");
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(434339520, true, new Function2() { // from class: com.oplus.aiunit.vision.z27
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ExerciseIntensityCard.S(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
