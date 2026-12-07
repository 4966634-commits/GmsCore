package com.oplus.pantaconnect.sdk;

import com.oplus.pantaconnect.agents.WakeupParams;
import com.oplus.pantaconnect.fusionservice.ActivityConfig;
import com.oplus.pantaconnect.fusionservice.BroadcastConfig;
import com.oplus.pantaconnect.fusionservice.FusionWakeupParams;
import com.oplus.pantaconnect.fusionservice.IntentParams;
import com.oplus.pantaconnect.fusionservice.ServiceConfig;
import com.oplus.pantaconnect.fusionservice.ServiceLaunchType;
import kotlin.Metadata;
import kotlin.Triple;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001e\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\u0002\u001a\n\u0010\u0005\u001a\u00020\u0004*\u00020\u0006\u001a\n\u0010\u0007\u001a\u00020\b*\u00020\u0006\u001a\n\u0010\t\u001a\u00020\b*\u00020\u0004¨\u0006\n"}, d2 = {"extractLegacyParams", "Lkotlin/Triple;", "", "", "Lcom/oplus/pantaconnect/fusionservice/FusionWakeupParams;", "toFusionWakeupParams", "Lcom/oplus/pantaconnect/sdk/Wakeup;", "toParams", "Lcom/oplus/pantaconnect/agents/WakeupParams;", "toWakeupParams", "core_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class WakeupKt {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FusionWakeupParams.ComponentConfigCase.values().length];
            try {
                iArr[FusionWakeupParams.ComponentConfigCase.ACTIVITY_CONFIG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FusionWakeupParams.ComponentConfigCase.SERVICE_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FusionWakeupParams.ComponentConfigCase.BROADCAST_CONFIG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FusionWakeupParams.ComponentConfigCase.CP_CONFIG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final Triple<Integer, String, String> extractLegacyParams(FusionWakeupParams fusionWakeupParams) {
        FusionWakeupParams.ComponentConfigCase componentConfigCase = fusionWakeupParams.getComponentConfigCase();
        int i = componentConfigCase == null ? -1 : WhenMappings.$EnumSwitchMapping$0[componentConfigCase.ordinal()];
        if (i == 1) {
            IntentParams intentParams = fusionWakeupParams.getActivityConfig().getIntentParams();
            String packageName = intentParams.getPackageName();
            String action = intentParams.getAction();
            return new Triple<>(0, packageName, action != null ? action : "");
        }
        if (i == 2) {
            IntentParams intentParams2 = fusionWakeupParams.getServiceConfig().getIntentParams();
            String packageName2 = intentParams2.getPackageName();
            String action2 = intentParams2.getAction();
            return new Triple<>(1, packageName2, action2 != null ? action2 : "");
        }
        if (i != 3) {
            return i != 4 ? new Triple<>(0, "", "") : new Triple<>(0, "", fusionWakeupParams.getCpConfig().getUri());
        }
        IntentParams intentParams3 = fusionWakeupParams.getBroadcastConfig().getIntentParams();
        String packageName3 = intentParams3.getPackageName();
        String action3 = intentParams3.getAction();
        return new Triple<>(2, packageName3, action3 != null ? action3 : "");
    }

    @NotNull
    public static final FusionWakeupParams toFusionWakeupParams(@NotNull Wakeup wakeup) {
        FusionWakeupParams.Builder builderNewBuilder = FusionWakeupParams.newBuilder();
        IntentParams.Builder action = IntentParams.newBuilder().setAction(wakeup.getAction());
        String pkg = wakeup.getPkg();
        if (pkg == null) {
            pkg = "";
        }
        IntentParams intentParamsBuild = action.setPackageName(pkg).build();
        int componentType = wakeup.getComponentType();
        if (componentType == 0) {
            builderNewBuilder.setActivityConfig(ActivityConfig.newBuilder().setIntentParams(intentParamsBuild).build());
        } else if (componentType == 1) {
            builderNewBuilder.setServiceConfig(ServiceConfig.newBuilder().setIntentParams(intentParamsBuild).setLaunchType(ServiceLaunchType.START_SERVICE).build());
        } else if (componentType != 2) {
            builderNewBuilder.setActivityConfig(ActivityConfig.newBuilder().setIntentParams(intentParamsBuild).build());
        } else {
            builderNewBuilder.setBroadcastConfig(BroadcastConfig.newBuilder().setIntentParams(intentParamsBuild).build());
        }
        return builderNewBuilder.build();
    }

    @NotNull
    public static final WakeupParams toParams(@NotNull Wakeup wakeup) {
        return WakeupParams.newBuilder().setAction(wakeup.getAction()).setPkg(wakeup.getPkg()).setComponentType(wakeup.getComponentType()).build();
    }

    @NotNull
    public static final WakeupParams toWakeupParams(@NotNull FusionWakeupParams fusionWakeupParams) {
        Triple<Integer, String, String> tripleExtractLegacyParams = extractLegacyParams(fusionWakeupParams);
        int iIntValue = tripleExtractLegacyParams.component1().intValue();
        String strComponent2 = tripleExtractLegacyParams.component2();
        return WakeupParams.newBuilder().setComponentType(iIntValue).setPkg(strComponent2).setAction(tripleExtractLegacyParams.component3()).build();
    }
}
