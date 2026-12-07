package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.settings.manager.WatchSettingsModel;
import com.google.android.libraries.wear.protogen.SettingSpec;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.WatchSpecificSetting;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import com.google.android.libraries.wear.protogen.manager.a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzfzy implements WatchSettingsModel {
    private final String zza;
    private final a zzb;
    private final zzbuo zzc;
    private final CoroutineDispatcher zzd;

    public zzfzy(String nodeId, a settingManager, zzbuo auditRecording, CoroutineDispatcher mainDispatcher) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        Intrinsics.checkNotNullParameter(auditRecording, "auditRecording");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        this.zza = nodeId;
        this.zzb = settingManager;
        this.zzc = auditRecording;
        this.zzd = mainDispatcher;
    }

    public static /* synthetic */ Unit zzc(zzfzy zzfzyVar, Object obj, SettingSpec settingSpec, SuccessOrFailure it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isSuccess()) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzfzyVar.zzd), null, null, new zzfzx(obj, zzfzyVar, settingSpec, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.libraries.wear.companion.settings.manager.WatchSettingsModel
    public final <T> SingleValueStream<SettingResult<T>> get(SettingSpec<T> setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        if (setting instanceof WatchSpecificSetting) {
            return this.zzb.zze((WatchSpecificSetting) setting, this.zza);
        }
        if (setting instanceof SharedSetting) {
            return this.zzb.zzb((SharedSetting) setting);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.google.android.libraries.wear.companion.settings.manager.WatchSettingsModel
    public final <T> SingleValueStream<SuccessOrFailure> set(final SettingSpec<T> setting, final T t) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        if (!(setting instanceof WatchSpecificSetting)) {
            if (setting instanceof SharedSetting) {
                return this.zzb.zza((SharedSetting) setting, t);
            }
            throw new NoWhenBranchMatchedException();
        }
        WatchSpecificSetting watchSpecificSetting = (WatchSpecificSetting) setting;
        SingleValueStream<SuccessOrFailure> singleValueStreamZzd = this.zzb.zzd(watchSpecificSetting, this.zza, t);
        if (Intrinsics.areEqual(watchSpecificSetting.getFeatureName(), "location") && Intrinsics.areEqual(watchSpecificSetting.getName(), "fused_location")) {
            singleValueStreamZzd.subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzfzw
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj) {
                    return zzfzy.zzc(this.zza, t, setting, (SuccessOrFailure) obj);
                }
            });
        }
        return singleValueStreamZzd;
    }

    @Override // com.google.android.libraries.wear.companion.settings.manager.WatchSettingsModel
    public final <T> ValueStream<SettingResult<T>> subscribeTo(SettingSpec<T> setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        if (setting instanceof WatchSpecificSetting) {
            return this.zzb.zzf((WatchSpecificSetting) setting, this.zza);
        }
        if (setting instanceof SharedSetting) {
            return this.zzb.zzc((SharedSetting) setting);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.google.android.libraries.wear.companion.settings.manager.WatchSettingsModel
    public final <T> void unsubscribeFrom(ValueStream<? extends SettingResult<? extends T>> valueStream) {
        Intrinsics.checkNotNullParameter(valueStream, "valueStream");
        this.zzb.zzg(valueStream);
    }
}
