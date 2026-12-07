package com.oplus.aiunit.smartlayout.data;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class SmartLayoutRspData {

    @Nullable
    private final List<DetectedRegion> bodies;
    private final int bodyCount;
    private int code;

    @Nullable
    private String errorMsg;
    private final int faceCount;

    @Nullable
    private final List<DetectedRegion> faces;
    private final int pairCount;

    @Nullable
    private final List<DetectedPair> pairs;

    public SmartLayoutRspData() {
        this(0, null, 0, null, 0, null, 0, null, 255, null);
    }

    public static /* synthetic */ SmartLayoutRspData copy$default(SmartLayoutRspData smartLayoutRspData, int i, String str, int i2, List list, int i3, List list2, int i4, List list3, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = smartLayoutRspData.code;
        }
        if ((i5 & 2) != 0) {
            str = smartLayoutRspData.errorMsg;
        }
        if ((i5 & 4) != 0) {
            i2 = smartLayoutRspData.faceCount;
        }
        if ((i5 & 8) != 0) {
            list = smartLayoutRspData.faces;
        }
        if ((i5 & 16) != 0) {
            i3 = smartLayoutRspData.bodyCount;
        }
        if ((i5 & 32) != 0) {
            list2 = smartLayoutRspData.bodies;
        }
        if ((i5 & 64) != 0) {
            i4 = smartLayoutRspData.pairCount;
        }
        if ((i5 & 128) != 0) {
            list3 = smartLayoutRspData.pairs;
        }
        int i6 = i4;
        List list4 = list3;
        int i7 = i3;
        List list5 = list2;
        return smartLayoutRspData.copy(i, str, i2, list, i7, list5, i6, list4);
    }

    public final int component1() {
        return this.code;
    }

    @Nullable
    public final String component2() {
        return this.errorMsg;
    }

    public final int component3() {
        return this.faceCount;
    }

    @Nullable
    public final List<DetectedRegion> component4() {
        return this.faces;
    }

    public final int component5() {
        return this.bodyCount;
    }

    @Nullable
    public final List<DetectedRegion> component6() {
        return this.bodies;
    }

    public final int component7() {
        return this.pairCount;
    }

    @Nullable
    public final List<DetectedPair> component8() {
        return this.pairs;
    }

    @NotNull
    public final SmartLayoutRspData copy(int i, @Nullable String str, int i2, @Nullable List<DetectedRegion> list, int i3, @Nullable List<DetectedRegion> list2, int i4, @Nullable List<DetectedPair> list3) {
        return new SmartLayoutRspData(i, str, i2, list, i3, list2, i4, list3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SmartLayoutRspData)) {
            return false;
        }
        SmartLayoutRspData smartLayoutRspData = (SmartLayoutRspData) obj;
        return this.code == smartLayoutRspData.code && Intrinsics.areEqual(this.errorMsg, smartLayoutRspData.errorMsg) && this.faceCount == smartLayoutRspData.faceCount && Intrinsics.areEqual(this.faces, smartLayoutRspData.faces) && this.bodyCount == smartLayoutRspData.bodyCount && Intrinsics.areEqual(this.bodies, smartLayoutRspData.bodies) && this.pairCount == smartLayoutRspData.pairCount && Intrinsics.areEqual(this.pairs, smartLayoutRspData.pairs);
    }

    @Nullable
    public final List<DetectedRegion> getBodies() {
        return this.bodies;
    }

    public final int getBodyCount() {
        return this.bodyCount;
    }

    public final int getCode() {
        return this.code;
    }

    @Nullable
    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final int getFaceCount() {
        return this.faceCount;
    }

    @Nullable
    public final List<DetectedRegion> getFaces() {
        return this.faces;
    }

    public final int getPairCount() {
        return this.pairCount;
    }

    @Nullable
    public final List<DetectedPair> getPairs() {
        return this.pairs;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.code) * 31;
        String str = this.errorMsg;
        int iHashCode2 = (Integer.hashCode(this.faceCount) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        List<DetectedRegion> list = this.faces;
        int iHashCode3 = (Integer.hashCode(this.bodyCount) + ((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31)) * 31;
        List<DetectedRegion> list2 = this.bodies;
        int iHashCode4 = (Integer.hashCode(this.pairCount) + ((iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31)) * 31;
        List<DetectedPair> list3 = this.pairs;
        return iHashCode4 + (list3 != null ? list3.hashCode() : 0);
    }

    public final void setCode(int i) {
        this.code = i;
    }

    public final void setErrorMsg(@Nullable String str) {
        this.errorMsg = str;
    }

    @NotNull
    public String toString() {
        return "SmartLayoutRspData(code=" + this.code + ", errorMsg=" + this.errorMsg + ", faceCount=" + this.faceCount + ", faces=" + this.faces + ", bodyCount=" + this.bodyCount + ", bodies=" + this.bodies + ", pairCount=" + this.pairCount + ", pairs=" + this.pairs + ")";
    }

    public SmartLayoutRspData(int i, @Nullable String str, int i2, @Nullable List<DetectedRegion> list, int i3, @Nullable List<DetectedRegion> list2, int i4, @Nullable List<DetectedPair> list3) {
        this.code = i;
        this.errorMsg = str;
        this.faceCount = i2;
        this.faces = list;
        this.bodyCount = i3;
        this.bodies = list2;
        this.pairCount = i4;
        this.pairs = list3;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ SmartLayoutRspData(int r3, java.lang.String r4, int r5, java.util.List r6, int r7, java.util.List r8, int r9, java.util.List r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
        /*
            r2 = this;
            r12 = r11 & 1
            if (r12 == 0) goto L5
            r3 = -1
        L5:
            r12 = r11 & 2
            r0 = 0
            if (r12 == 0) goto Lb
            r4 = r0
        Lb:
            r12 = r11 & 4
            r1 = 0
            if (r12 == 0) goto L11
            r5 = r1
        L11:
            r12 = r11 & 8
            if (r12 == 0) goto L16
            r6 = r0
        L16:
            r12 = r11 & 16
            if (r12 == 0) goto L1b
            r7 = r1
        L1b:
            r12 = r11 & 32
            if (r12 == 0) goto L20
            r8 = r0
        L20:
            r12 = r11 & 64
            if (r12 == 0) goto L25
            r9 = r1
        L25:
            r11 = r11 & 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L33
            r12 = r0
            r10 = r8
            r11 = r9
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            goto L3c
        L33:
            r12 = r10
            r11 = r9
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r4 = r2
        L3c:
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.smartlayout.data.SmartLayoutRspData.<init>(int, java.lang.String, int, java.util.List, int, java.util.List, int, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
