package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.BaseJobAgent;
import com.oplus.nearx.track.internal.utils.Logger;
import com.oplus.nearx.track.internal.utils.TrackAreaCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "region", "Lcom/oplus/nearx/track/internal/utils/TrackAreaCode;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/oplus/nearx/track/internal/utils/TrackAreaCode;", "core-statistics_release"}, k = 2, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class bpn {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f6  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final TrackAreaCode a(@NotNull String region) {
        TrackAreaCode trackAreaCode;
        Intrinsics.checkParameterIsNotNull(region, "region");
        switch (region.hashCode()) {
            case 2099:
                if (!region.equals("AT")) {
                    trackAreaCode = TrackAreaCode.SEA;
                    break;
                } else {
                    trackAreaCode = TrackAreaCode.EU;
                    break;
                }
            case 2111:
                if (region.equals("BA")) {
                }
                break;
            case 2115:
                if (region.equals("BE")) {
                }
                break;
            case 2117:
                if (region.equals("BG")) {
                }
                break;
            case 2149:
                if (region.equals("CH")) {
                }
                break;
            case 2155:
                if (region.equals("CN")) {
                    trackAreaCode = TrackAreaCode.CN;
                    break;
                }
                break;
            case 2166:
                if (region.equals("CY")) {
                }
                break;
            case 2167:
                if (region.equals("CZ")) {
                }
                break;
            case 2177:
                if (region.equals("DE")) {
                }
                break;
            case 2183:
                if (region.equals("DK")) {
                }
                break;
            case 2208:
                if (region.equals("EE")) {
                }
                break;
            case 2222:
                if (region.equals("ES")) {
                }
                break;
            case 2243:
                if (region.equals("FI")) {
                }
                break;
            case 2252:
                if (region.equals("FR")) {
                }
                break;
            case 2267:
                if (region.equals("GB")) {
                }
                break;
            case 2283:
                if (region.equals("GR")) {
                }
                break;
            case 2314:
                if (region.equals("HR")) {
                }
                break;
            case 2317:
                if (region.equals("HU")) {
                }
                break;
            case 2332:
                if (region.equals("IE")) {
                }
                break;
            case 2341:
                if (region.equals("IN")) {
                    trackAreaCode = TrackAreaCode.SA;
                    break;
                }
                break;
            case 2346:
                if (region.equals("IS")) {
                }
                break;
            case 2347:
                if (region.equals("IT")) {
                }
                break;
            case 2429:
                if (region.equals("LI")) {
                }
                break;
            case 2440:
                if (region.equals("LT")) {
                }
                break;
            case 2441:
                if (region.equals("LU")) {
                }
                break;
            case 2442:
                if (region.equals("LV")) {
                }
                break;
            case 2471:
                if (region.equals("MT")) {
                }
                break;
            case 2494:
                if (region.equals("NL")) {
                }
                break;
            case 2497:
                if (region.equals("NO")) {
                }
                break;
            case 2516:
                if (region.equals("OC")) {
                }
                break;
            case 2556:
                if (region.equals("PL")) {
                }
                break;
            case BaseJobAgent.ERROR_AGENT_REQUEST_IN_PROGRESS /* 2564 */:
                if (region.equals("PT")) {
                }
                break;
            case 2621:
                if (region.equals("RO")) {
                }
                break;
            case 2625:
                if (region.equals("RS")) {
                }
                break;
            case 2627:
                if (region.equals("RU")) {
                    trackAreaCode = TrackAreaCode.RU;
                    break;
                }
                break;
            case 2638:
                if (region.equals("SA")) {
                }
                break;
            case 2642:
                if (region.equals("SE")) {
                }
                break;
            case 2646:
                if (region.equals("SI")) {
                }
                break;
            case 2648:
                if (region.equals("SK")) {
                }
                break;
            case 2686:
                if (region.equals("TR")) {
                }
                break;
            case 2718:
                if (region.equals("US")) {
                    trackAreaCode = TrackAreaCode.US;
                    break;
                }
                break;
            case 2139491:
                if (region.equals("EUEX")) {
                }
                break;
        }
        Logger.l(upn.b(), "Region", "track area code=[" + trackAreaCode.getValue() + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
        return trackAreaCode;
    }

    public static /* synthetic */ TrackAreaCode b(String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pf8.m.i();
        }
        return a(str);
    }
}
