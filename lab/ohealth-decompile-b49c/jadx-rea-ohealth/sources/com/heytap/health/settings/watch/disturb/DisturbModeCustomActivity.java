package com.heytap.health.settings.watch.disturb;

import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.preference.COUISwitchPreference;
import com.heytap.health.protocol.fitness.FitnessProto$DisturbMode;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.BaseSettingActivity;
import com.heytap.health.settings.watch.disturb.DisturbModeActivity;
import com.heytap.health.settings.watch.disturb.DisturbModeCustomActivity;
import com.heytap.sporthealth.blib.helper.a;
import com.oplus.aiunit.vision.DeviceSettingUIState;
import com.oplus.aiunit.vision.cue;
import com.oplus.aiunit.vision.xse;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\n8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/settings/watch/disturb/DisturbModeCustomActivity;", "Lcom/heytap/health/settings/watch/BaseSettingActivity;", "<init>", "()V", "", "ta", "()I", "Lcom/oplus/aiunit/vision/cue;", "ra", "()Lcom/oplus/aiunit/vision/cue;", "Lcom/heytap/health/settings/watch/disturb/DisturbModeViewModel;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "Oa", "()Lcom/heytap/health/settings/watch/disturb/DisturbModeViewModel;", "vm", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisturbModeActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisturbModeActivity.kt\ncom/heytap/health/settings/watch/disturb/DisturbModeCustomActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n*L\n1#1,166:1\n70#2,11:167\n*S KotlinDebug\n*F\n+ 1 DisturbModeActivity.kt\ncom/heytap/health/settings/watch/disturb/DisturbModeCustomActivity\n*L\n89#1:167,11\n*E\n"})
/* loaded from: classes11.dex */
public final class DisturbModeCustomActivity extends BaseSettingActivity {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy vm;

    public DisturbModeCustomActivity() {
        final Function0 function0 = null;
        this.vm = new ViewModelLazy(Reflection.getOrCreateKotlinClass(DisturbModeViewModel.class), new Function0<ViewModelStore>() { // from class: com.heytap.health.settings.watch.disturb.DisturbModeCustomActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return this.getStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.health.settings.watch.disturb.DisturbModeCustomActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.heytap.health.settings.watch.disturb.DisturbModeCustomActivity$special$$inlined$viewModels$default$3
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

    public static final Unit Pa(DisturbModeCustomActivity disturbModeCustomActivity, final COUISwitchPreference PreSwitch) {
        Intrinsics.checkNotNullParameter(PreSwitch, "$this$PreSwitch");
        disturbModeCustomActivity.mapChangeNoNull(disturbModeCustomActivity.pa().y(), new Function1() { // from class: com.oplus.aiunit.vision.be6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisturbModeCustomActivity.Qa((DeviceSettingUIState) obj);
            }
        }).observe(disturbModeCustomActivity, new DisturbModeActivity.a(new Function1() { // from class: com.oplus.aiunit.vision.ce6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisturbModeCustomActivity.Ra(PreSwitch, (Boolean) obj);
            }
        }));
        return Unit.INSTANCE;
    }

    public static final Boolean Qa(DeviceSettingUIState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FitnessProto$DisturbMode fitnessProto$DisturbMode = (FitnessProto$DisturbMode) it.d();
        if (fitnessProto$DisturbMode != null) {
            return Boolean.valueOf(fitnessProto$DisturbMode.getAlarm());
        }
        return null;
    }

    public static final Unit Ra(COUISwitchPreference cOUISwitchPreference, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        cOUISwitchPreference.setChecked(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public static final Unit Sa(DisturbModeCustomActivity disturbModeCustomActivity, COUISwitchPreference cOUISwitchPreference, final boolean z) {
        Intrinsics.checkNotNullParameter(cOUISwitchPreference, "<unused var>");
        disturbModeCustomActivity.pa().N(new Function1() { // from class: com.oplus.aiunit.vision.ae6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisturbModeCustomActivity.Ta(z, (FitnessProto$DisturbMode.Builder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit Ta(boolean z, FitnessProto$DisturbMode.Builder changeData) {
        Intrinsics.checkNotNullParameter(changeData, "$this$changeData");
        changeData.setAlarm(z);
        return Unit.INSTANCE;
    }

    public static final Unit Ua(DisturbModeCustomActivity disturbModeCustomActivity, final COUISwitchPreference PreSwitch) {
        Intrinsics.checkNotNullParameter(PreSwitch, "$this$PreSwitch");
        disturbModeCustomActivity.mapChangeNoNull(disturbModeCustomActivity.pa().y(), new Function1() { // from class: com.oplus.aiunit.vision.ud6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisturbModeCustomActivity.Va((DeviceSettingUIState) obj);
            }
        }).observe(disturbModeCustomActivity, new DisturbModeActivity.a(new Function1() { // from class: com.oplus.aiunit.vision.vd6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisturbModeCustomActivity.Wa(PreSwitch, (Boolean) obj);
            }
        }));
        return Unit.INSTANCE;
    }

    public static final Boolean Va(DeviceSettingUIState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FitnessProto$DisturbMode fitnessProto$DisturbMode = (FitnessProto$DisturbMode) it.d();
        if (fitnessProto$DisturbMode != null) {
            return Boolean.valueOf(fitnessProto$DisturbMode.getMedia());
        }
        return null;
    }

    public static final Unit Wa(COUISwitchPreference cOUISwitchPreference, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        cOUISwitchPreference.setChecked(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public static final Unit Xa(DisturbModeCustomActivity disturbModeCustomActivity, COUISwitchPreference cOUISwitchPreference, final boolean z) {
        Intrinsics.checkNotNullParameter(cOUISwitchPreference, "<unused var>");
        disturbModeCustomActivity.pa().N(new Function1() { // from class: com.oplus.aiunit.vision.zd6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisturbModeCustomActivity.Ya(z, (FitnessProto$DisturbMode.Builder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit Ya(boolean z, FitnessProto$DisturbMode.Builder changeData) {
        Intrinsics.checkNotNullParameter(changeData, "$this$changeData");
        changeData.setMedia(z);
        return Unit.INSTANCE;
    }

    public static final Unit Za(DisturbModeCustomActivity disturbModeCustomActivity, final COUISwitchPreference PreSwitch) {
        Intrinsics.checkNotNullParameter(PreSwitch, "$this$PreSwitch");
        disturbModeCustomActivity.mapChangeNoNull(disturbModeCustomActivity.pa().y(), new Function1() { // from class: com.oplus.aiunit.vision.le6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisturbModeCustomActivity.ab((DeviceSettingUIState) obj);
            }
        }).observe(disturbModeCustomActivity, new DisturbModeActivity.a(new Function1() { // from class: com.oplus.aiunit.vision.me6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisturbModeCustomActivity.bb(PreSwitch, (Boolean) obj);
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean ab(DeviceSettingUIState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FitnessProto$DisturbMode fitnessProto$DisturbMode = (FitnessProto$DisturbMode) it.d();
        if (fitnessProto$DisturbMode != null) {
            return Boolean.valueOf(fitnessProto$DisturbMode.getContact());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bb(COUISwitchPreference cOUISwitchPreference, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        cOUISwitchPreference.setChecked(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public static final Unit cb(DisturbModeCustomActivity disturbModeCustomActivity, COUISwitchPreference cOUISwitchPreference, final boolean z) {
        Intrinsics.checkNotNullParameter(cOUISwitchPreference, "<unused var>");
        disturbModeCustomActivity.pa().N(new Function1() { // from class: com.oplus.aiunit.vision.wd6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisturbModeCustomActivity.db(z, (FitnessProto$DisturbMode.Builder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit db(boolean z, FitnessProto$DisturbMode.Builder changeData) {
        Intrinsics.checkNotNullParameter(changeData, "$this$changeData");
        changeData.setContact(z);
        return Unit.INSTANCE;
    }

    public static final Unit eb(DisturbModeCustomActivity disturbModeCustomActivity, final COUISwitchPreference PreSwitch) {
        Intrinsics.checkNotNullParameter(PreSwitch, "$this$PreSwitch");
        disturbModeCustomActivity.mapChangeNoNull(disturbModeCustomActivity.pa().y(), new Function1() { // from class: com.oplus.aiunit.vision.xd6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisturbModeCustomActivity.fb((DeviceSettingUIState) obj);
            }
        }).observe(disturbModeCustomActivity, new DisturbModeActivity.a(new Function1() { // from class: com.oplus.aiunit.vision.yd6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisturbModeCustomActivity.gb(PreSwitch, (Boolean) obj);
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean fb(DeviceSettingUIState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FitnessProto$DisturbMode fitnessProto$DisturbMode = (FitnessProto$DisturbMode) it.d();
        if (fitnessProto$DisturbMode != null) {
            return Boolean.valueOf(fitnessProto$DisturbMode.getIncoming());
        }
        return null;
    }

    public static final Unit gb(COUISwitchPreference cOUISwitchPreference, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        cOUISwitchPreference.setChecked(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public static final Unit hb(DisturbModeCustomActivity disturbModeCustomActivity, COUISwitchPreference cOUISwitchPreference, final boolean z) {
        Intrinsics.checkNotNullParameter(cOUISwitchPreference, "<unused var>");
        disturbModeCustomActivity.pa().N(new Function1() { // from class: com.oplus.aiunit.vision.de6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisturbModeCustomActivity.ib(z, (FitnessProto$DisturbMode.Builder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit ib(boolean z, FitnessProto$DisturbMode.Builder changeData) {
        Intrinsics.checkNotNullParameter(changeData, "$this$changeData");
        changeData.setIncoming(z);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.settings.watch.BaseSettingActivity
    @NotNull
    /* renamed from: Oa, reason: merged with bridge method [inline-methods] */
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
        return new cue(CollectionsKt.listOf(new xse(Integer.valueOf(R$string.settings_disturb_custom_category), CollectionsKt.listOf((Object[]) new a.c[]{new a.c(R$string.settings_disturb_custom_contact, "settings_disturb_custom_contact", new Function1() { // from class: com.oplus.aiunit.vision.td6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisturbModeCustomActivity.Za(this.i, (COUISwitchPreference) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.ee6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DisturbModeCustomActivity.cb(this.i, (COUISwitchPreference) obj, ((Boolean) obj2).booleanValue());
            }
        }), new a.c(R$string.settings_disturb_custom_incoming, "settings_disturb_custom_incoming", new Function1() { // from class: com.oplus.aiunit.vision.fe6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisturbModeCustomActivity.eb(this.i, (COUISwitchPreference) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.ge6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DisturbModeCustomActivity.hb(this.i, (COUISwitchPreference) obj, ((Boolean) obj2).booleanValue());
            }
        }), new a.c(R$string.settings_disturb_custom_alarm, "settings_disturb_custom_alarm", new Function1() { // from class: com.oplus.aiunit.vision.he6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisturbModeCustomActivity.Pa(this.i, (COUISwitchPreference) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.ie6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DisturbModeCustomActivity.Sa(this.i, (COUISwitchPreference) obj, ((Boolean) obj2).booleanValue());
            }
        }), new a.c(R$string.settings_disturb_custom_media, "settings_disturb_custom_media", new Function1() { // from class: com.oplus.aiunit.vision.je6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisturbModeCustomActivity.Ua(this.i, (COUISwitchPreference) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.ke6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DisturbModeCustomActivity.Xa(this.i, (COUISwitchPreference) obj, ((Boolean) obj2).booleanValue());
            }
        })}))));
    }

    @Override // com.heytap.health.settings.watch.BaseSettingActivity
    public int ta() {
        return R$string.settings_disturb_title;
    }
}
