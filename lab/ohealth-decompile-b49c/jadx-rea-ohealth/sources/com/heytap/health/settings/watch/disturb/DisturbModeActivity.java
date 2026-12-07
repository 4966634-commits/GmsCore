package com.heytap.health.settings.watch.disturb;

import android.content.Intent;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.preference.COUIJumpPreference;
import com.coui.appcompat.preference.COUISwitchPreference;
import com.heytap.health.protocol.fitness.FitnessProto$DisturbMode;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.BaseSettingActivity;
import com.heytap.health.settings.watch.disturb.DisturbModeActivity;
import com.heytap.sporthealth.blib.helper.a;
import com.oplus.aiunit.vision.DeviceSettingUIState;
import com.oplus.aiunit.vision.cue;
import com.oplus.aiunit.vision.xse;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\n8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/settings/watch/disturb/DisturbModeActivity;", "Lcom/heytap/health/settings/watch/BaseSettingActivity;", "<init>", "()V", "", "ta", "()I", "Lcom/oplus/aiunit/vision/cue;", "ra", "()Lcom/oplus/aiunit/vision/cue;", "Lcom/heytap/health/settings/watch/disturb/DisturbModeViewModel;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "Da", "()Lcom/heytap/health/settings/watch/disturb/DisturbModeViewModel;", "vm", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisturbModeActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisturbModeActivity.kt\ncom/heytap/health/settings/watch/disturb/DisturbModeActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n*L\n1#1,166:1\n70#2,11:167\n*S KotlinDebug\n*F\n+ 1 DisturbModeActivity.kt\ncom/heytap/health/settings/watch/disturb/DisturbModeActivity\n*L\n44#1:167,11\n*E\n"})
/* loaded from: classes11.dex */
public final class DisturbModeActivity extends BaseSettingActivity {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy vm;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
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

    public DisturbModeActivity() {
        final Function0 function0 = null;
        this.vm = new ViewModelLazy(Reflection.getOrCreateKotlinClass(DisturbModeViewModel.class), new Function0<ViewModelStore>() { // from class: com.heytap.health.settings.watch.disturb.DisturbModeActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return this.getStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.health.settings.watch.disturb.DisturbModeActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.heytap.health.settings.watch.disturb.DisturbModeActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = function0;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
    }

    public static final Unit Ea(DisturbModeActivity disturbModeActivity, final COUISwitchPreference PreSwitch) {
        Intrinsics.checkNotNullParameter(PreSwitch, "$this$PreSwitch");
        PreSwitch.setEnabled(false);
        disturbModeActivity.mapChangeNoNull(disturbModeActivity.pa().y(), new Function1() { // from class: com.oplus.aiunit.vision.od6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisturbModeActivity.Fa((DeviceSettingUIState) obj);
            }
        }).observe(disturbModeActivity, new a(new Function1() { // from class: com.oplus.aiunit.vision.pd6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisturbModeActivity.Ga(PreSwitch, (Boolean) obj);
            }
        }));
        return Unit.INSTANCE;
    }

    public static final Boolean Fa(DeviceSettingUIState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FitnessProto$DisturbMode fitnessProto$DisturbMode = (FitnessProto$DisturbMode) it.d();
        if (fitnessProto$DisturbMode != null) {
            return Boolean.valueOf(fitnessProto$DisturbMode.getSwitch());
        }
        return null;
    }

    public static final Unit Ga(COUISwitchPreference cOUISwitchPreference, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        cOUISwitchPreference.setChecked(bool.booleanValue());
        cOUISwitchPreference.setEnabled(true);
        return Unit.INSTANCE;
    }

    public static final Unit Ha(DisturbModeActivity disturbModeActivity, COUISwitchPreference cOUISwitchPreference, final boolean z) {
        Intrinsics.checkNotNullParameter(cOUISwitchPreference, "<unused var>");
        disturbModeActivity.pa().N(new Function1() { // from class: com.oplus.aiunit.vision.sd6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisturbModeActivity.Ia(z, (FitnessProto$DisturbMode.Builder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit Ia(boolean z, FitnessProto$DisturbMode.Builder changeData) {
        Intrinsics.checkNotNullParameter(changeData, "$this$changeData");
        changeData.setSwitch(z);
        return Unit.INSTANCE;
    }

    public static final Unit Ja(DisturbModeActivity disturbModeActivity, final COUIJumpPreference PreJump) {
        Intrinsics.checkNotNullParameter(PreJump, "$this$PreJump");
        PreJump.setEnabled(false);
        disturbModeActivity.mapChangeNoNull(disturbModeActivity.pa().y(), new Function1() { // from class: com.oplus.aiunit.vision.qd6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisturbModeActivity.Ka((DeviceSettingUIState) obj);
            }
        }).observe(disturbModeActivity, new a(new Function1() { // from class: com.oplus.aiunit.vision.rd6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisturbModeActivity.La(PreJump, (Boolean) obj);
            }
        }));
        return Unit.INSTANCE;
    }

    public static final Boolean Ka(DeviceSettingUIState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FitnessProto$DisturbMode fitnessProto$DisturbMode = (FitnessProto$DisturbMode) it.d();
        if (fitnessProto$DisturbMode != null) {
            return Boolean.valueOf(fitnessProto$DisturbMode.getSwitch());
        }
        return null;
    }

    public static final Unit La(COUIJumpPreference cOUIJumpPreference, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        cOUIJumpPreference.setEnabled(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public static final Unit Ma(DisturbModeActivity disturbModeActivity, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intent intent = new Intent(disturbModeActivity, (Class<?>) DisturbModeCustomActivity.class);
        DeviceSettingUIState<FitnessProto$DisturbMode> value = disturbModeActivity.pa().y().getValue();
        Intrinsics.checkNotNull(value);
        FitnessProto$DisturbMode fitnessProto$DisturbModeD = value.d();
        Intrinsics.checkNotNull(fitnessProto$DisturbModeD);
        intent.putExtra("byteArray", fitnessProto$DisturbModeD.toByteArray());
        disturbModeActivity.startActivity(intent);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.settings.watch.BaseSettingActivity
    @NotNull
    /* renamed from: Da, reason: merged with bridge method [inline-methods] */
    public DisturbModeViewModel pa() {
        return (DisturbModeViewModel) this.vm.getValue();
    }

    @Override // com.heytap.health.settings.watch.BaseSettingActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.settings.watch.BaseSettingActivity
    @NotNull
    public cue ra() {
        return new cue(CollectionsKt.listOf(new xse(null, CollectionsKt.listOf((Object[]) new com.heytap.sporthealth.blib.helper.a[]{new a.c(R$string.settings_disturb_title, "disturb_mode_switch", new Function1() { // from class: com.oplus.aiunit.vision.kd6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisturbModeActivity.Ea(this.i, (COUISwitchPreference) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.ld6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DisturbModeActivity.Ha(this.i, (COUISwitchPreference) obj, ((Boolean) obj2).booleanValue());
            }
        }), new a.C0469a(R$string.settings_disturb_mode_custom, null, new Function1() { // from class: com.oplus.aiunit.vision.md6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisturbModeActivity.Ja(this.i, (COUIJumpPreference) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.nd6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisturbModeActivity.Ma(this.i, (View) obj);
            }
        }, 2, null)}), 1, null)));
    }

    @Override // com.heytap.health.settings.watch.BaseSettingActivity
    public int ta() {
        return R$string.settings_disturb_title;
    }
}
