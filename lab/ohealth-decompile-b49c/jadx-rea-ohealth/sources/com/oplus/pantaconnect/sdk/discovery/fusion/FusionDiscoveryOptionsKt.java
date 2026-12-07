package com.oplus.pantaconnect.sdk.discovery.fusion;

import android.bluetooth.le.ScanFilter;
import android.os.Parcel;
import androidx.annotation.RequiresApi;
import com.google.protobuf.ByteString;
import com.oplus.pantaconnect.agents.InternalAgentClient;
import com.oplus.pantaconnect.agents.WakeupParams;
import com.oplus.pantaconnect.fusionservice.DiscoveryFilterParams;
import com.oplus.pantaconnect.fusionservice.FusionDiscoveryParams;
import com.oplus.pantaconnect.fusionservice.FusionWakeupParams;
import com.oplus.pantaconnect.fusionservice.ScanCallbackTypeParams;
import com.oplus.pantaconnect.sdk.Wakeup;
import com.oplus.pantaconnect.sdk.logger.SdkLogger;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0004\u001a\u00020\u0005*\u00020\u0006H\u0000\u001a\f\u0010\u0004\u001a\u00020\u0007*\u00020\bH\u0000\u001a\u0014\u0010\u0004\u001a\u00020\t*\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0001\u001a\f\u0010\u0004\u001a\u00020\r*\u00020\u000eH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"FUSION_DISCOVERY_INTERVAL_HIGH", "", "FUSION_DISCOVERY_INTERVAL_LOW", "FUSION_DISCOVERY_INTERVAL_MEDIUM", "toParams", "Lcom/oplus/pantaconnect/agents/WakeupParams;", "Lcom/oplus/pantaconnect/sdk/Wakeup;", "Lcom/oplus/pantaconnect/fusionservice/DiscoveryFilterParams;", "Lcom/oplus/pantaconnect/sdk/discovery/fusion/DiscoveryFilter;", "Lcom/oplus/pantaconnect/fusionservice/FusionDiscoveryParams;", "Lcom/oplus/pantaconnect/sdk/discovery/fusion/FusionDiscoveryOptions;", "client", "Lcom/oplus/pantaconnect/agents/InternalAgentClient;", "Lcom/oplus/pantaconnect/fusionservice/ScanCallbackTypeParams;", "Lcom/oplus/pantaconnect/sdk/discovery/fusion/ScanCallbackType;", "core_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFusionDiscoveryOptions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FusionDiscoveryOptions.kt\ncom/oplus/pantaconnect/sdk/discovery/fusion/FusionDiscoveryOptionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,141:1\n1855#2,2:142\n*S KotlinDebug\n*F\n+ 1 FusionDiscoveryOptions.kt\ncom/oplus/pantaconnect/sdk/discovery/fusion/FusionDiscoveryOptionsKt\n*L\n123#1:142,2\n*E\n"})
/* loaded from: classes12.dex */
public final class FusionDiscoveryOptionsKt {
    public static final int FUSION_DISCOVERY_INTERVAL_HIGH = 100;
    public static final int FUSION_DISCOVERY_INTERVAL_LOW = 5;
    public static final int FUSION_DISCOVERY_INTERVAL_MEDIUM = 10;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ScanCallbackType.values().length];
            try {
                iArr[ScanCallbackType.ALL_MATCHES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScanCallbackType.FIRST_MATCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ScanCallbackType.MATCH_LOST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @RequiresApi(33)
    @NotNull
    public static final FusionDiscoveryParams toParams(@NotNull FusionDiscoveryOptions fusionDiscoveryOptions, @NotNull InternalAgentClient internalAgentClient) {
        FusionWakeupParams wakeup = fusionDiscoveryOptions.getWakeup();
        DiscoveryFilter discoveryFilter = fusionDiscoveryOptions.getDiscoveryFilter();
        DiscoveryFilterParams params = discoveryFilter != null ? toParams(discoveryFilter) : null;
        FusionDiscoveryParams.Builder minRssi = FusionDiscoveryParams.newBuilder().setClient(internalAgentClient).setDiscoveryStrategy(fusionDiscoveryOptions.getDiscoveryStrategy()).setAcceptStickyResult(fusionDiscoveryOptions.getAcceptStickyResult()).setStickyTTL(fusionDiscoveryOptions.getStickyTTL()).setScreenOffDiscoverable(fusionDiscoveryOptions.getScreenOffDiscoverable()).setCallbackType(toParams(fusionDiscoveryOptions.getCallbackType())).setDurationMillis(fusionDiscoveryOptions.getDuration()).setInterval(fusionDiscoveryOptions.getInterval()).setMinRssi(fusionDiscoveryOptions.getMinRssi());
        if (wakeup != null) {
            minRssi.setWakeup(wakeup);
        }
        if (params != null) {
            minRssi.setDiscoveryFilter(params);
        }
        return minRssi.build();
    }

    @NotNull
    public static final WakeupParams toParams(@NotNull Wakeup wakeup) {
        return WakeupParams.newBuilder().setAction(wakeup.getAction()).setPkg(wakeup.getPkg()).setComponentType(wakeup.getComponentType()).build();
    }

    private static final ScanCallbackTypeParams toParams(ScanCallbackType scanCallbackType) {
        int i = WhenMappings.$EnumSwitchMapping$0[scanCallbackType.ordinal()];
        if (i == 1) {
            return ScanCallbackTypeParams.ALL_MATCHES;
        }
        if (i == 2) {
            return ScanCallbackTypeParams.FIRST_MATCH;
        }
        if (i == 3) {
            return ScanCallbackTypeParams.MATCH_LOST;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final DiscoveryFilterParams toParams(@NotNull DiscoveryFilter discoveryFilter) {
        ArrayList arrayList = new ArrayList();
        List<ScanFilter> leScanFilter = discoveryFilter.getLeScanFilter();
        if (leScanFilter == null || leScanFilter.isEmpty()) {
            arrayList = null;
        } else {
            for (ScanFilter scanFilter : discoveryFilter.getLeScanFilter()) {
                Parcel parcelObtain = Parcel.obtain();
                scanFilter.writeToParcel(parcelObtain, 0);
                arrayList.add(ByteString.copyFrom(parcelObtain.marshall()));
            }
        }
        SdkLogger default$default = SdkLogger.Companion.getDefault$default(SdkLogger.INSTANCE, "DiscoveryFilter", null, 2, null);
        StringBuilder sb = new StringBuilder("DiscoveryFilter type: ");
        sb.append(discoveryFilter.getFilterType().ordinal());
        sb.append(", scan filter num: ");
        sb.append(arrayList != null ? Integer.valueOf(arrayList.size()) : null);
        sb.append(' ');
        default$default.info(sb.toString());
        DiscoveryFilterParams.Builder filterType = DiscoveryFilterParams.newBuilder().setFilterType(discoveryFilter.getFilterType().ordinal());
        if (arrayList != null) {
            filterType.addAllLeScanFilters(arrayList);
        }
        return filterType.build();
    }
}
