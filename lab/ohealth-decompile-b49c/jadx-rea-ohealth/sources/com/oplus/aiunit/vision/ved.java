package com.oplus.aiunit.vision;

import com.oplus.nearx.track.internal.common.TrackEnv;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
/* loaded from: classes12.dex */
public final /* synthetic */ class ved {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;
    public static final /* synthetic */ int[] $EnumSwitchMapping$1;

    static {
        int[] iArr = new int[TrackEnv.values().length];
        $EnumSwitchMapping$0 = iArr;
        TrackEnv trackEnv = TrackEnv.TEST;
        iArr[trackEnv.ordinal()] = 1;
        int[] iArr2 = new int[TrackEnv.values().length];
        $EnumSwitchMapping$1 = iArr2;
        iArr2[trackEnv.ordinal()] = 1;
    }
}
