package com.oplus.aiunit.vision.result.scan;

import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016R.\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR.\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\f\u0018\u0001`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/result/scan/ScanResult;", "", "()V", "decodeResult", "Ljava/util/ArrayList;", "Lcom/oplus/aiunit/vision/result/scan/QBarScanResult;", "Lkotlin/collections/ArrayList;", "getDecodeResult", "()Ljava/util/ArrayList;", "setDecodeResult", "(Ljava/util/ArrayList;)V", "detectResult", "Lcom/oplus/aiunit/vision/result/scan/DetectData;", "getDetectResult", "setDetectResult", "toString", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ScanResult {

    @Nullable
    public ArrayList<DetectData> a;

    @Nullable
    public ArrayList<QBarScanResult> b;

    @Nullable
    public final ArrayList<QBarScanResult> getDecodeResult() {
        return this.b;
    }

    @Nullable
    public final ArrayList<DetectData> getDetectResult() {
        return this.a;
    }

    public final void setDecodeResult(@Nullable ArrayList<QBarScanResult> arrayList) {
        this.b = arrayList;
    }

    public final void setDetectResult(@Nullable ArrayList<DetectData> arrayList) {
        this.a = arrayList;
    }

    @NotNull
    public String toString() {
        return "detectResult: " + this.a + "\ndecodeResult: " + this.b;
    }
}
