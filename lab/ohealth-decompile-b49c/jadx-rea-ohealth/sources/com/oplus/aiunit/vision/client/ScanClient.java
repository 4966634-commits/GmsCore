package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.protocol.common.ImageFormat;
import com.oplus.aiunit.vision.detector.scan.ScanDetector;
import com.oplus.aiunit.vision.h5q;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.j3q;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.k1;
import com.oplus.aiunit.vision.o1;
import com.oplus.aiunit.vision.result.scan.DetectData;
import com.oplus.aiunit.vision.result.scan.ScanResult;
import com.oplus.aiunit.vision.slot.scan.ScanInputSlot;
import com.oplus.aiunit.vision.slot.scan.ScanOutputSlot;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001d2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ=\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/client/ScanClient;", "Lcom/oplus/aiunit/vision/k1;", "Lcom/oplus/aiunit/vision/slot/scan/ScanInputSlot;", "Lcom/oplus/aiunit/vision/slot/scan/ScanOutputSlot;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Bitmap;", "bitmap", "Lcom/oplus/aiunit/vision/slot/scan/ScanInputSlot$ScanOptions;", "options", "Lcom/oplus/aiunit/vision/result/scan/ScanResult;", "process", "(Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/slot/scan/ScanInputSlot$ScanOptions;)Lcom/oplus/aiunit/vision/result/scan/ScanResult;", "", "bytes", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "Lcom/oplus/aiunit/core/protocol/common/ImageFormat;", "format", "([BIILcom/oplus/aiunit/core/protocol/common/ImageFormat;Lcom/oplus/aiunit/vision/slot/scan/ScanInputSlot$ScanOptions;)Lcom/oplus/aiunit/vision/result/scan/ScanResult;", "", "clearTrack", "()V", "Lcom/oplus/aiunit/vision/scan/ScanTrack;", "scanTrack", "Lcom/oplus/aiunit/vision/scan/ScanTrack;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ScanClient extends k1<ScanInputSlot, ScanOutputSlot> {

    @NotNull
    public final j3q a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanClient(@NotNull Context context) {
        super(context, new ScanDetector(context), "ScanClient");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new j3q();
    }

    public static /* synthetic */ ScanResult process$default(ScanClient scanClient, Bitmap bitmap, ScanInputSlot.ScanOptions scanOptions, int i, Object obj) {
        if ((i & 2) != 0) {
            scanOptions = null;
        }
        return scanClient.process(bitmap, scanOptions);
    }

    public final void clearTrack() {
        runAction(new k1.a<Unit>() { // from class: com.oplus.aiunit.vision.client.ScanClient.clearTrack.1
            @Override // com.oplus.aiunit.vision.k1.a
            public /* bridge */ /* synthetic */ Unit run() {
                run2();
                return Unit.INSTANCE;
            }

            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public Unit failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                return (Unit) k1.a.C0535a.a(this, errorCode, str);
            }

            /* renamed from: run, reason: avoid collision after fix types in other method */
            public void run2() {
                FrameDetector detector = ScanClient.this.getDetector();
                ScanDetector scanDetector = detector instanceof ScanDetector ? (ScanDetector) detector : null;
                if (scanDetector != null) {
                    scanDetector.clearTrack();
                }
            }
        });
    }

    @JvmOverloads
    @Nullable
    public final ScanResult process(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, null, 2, null);
    }

    public static /* synthetic */ ScanResult process$default(ScanClient scanClient, byte[] bArr, int i, int i2, ImageFormat imageFormat, ScanInputSlot.ScanOptions scanOptions, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            scanOptions = null;
        }
        return scanClient.process(bArr, i, i2, imageFormat, scanOptions);
    }

    @JvmOverloads
    @Nullable
    public final ScanResult process(@NotNull byte[] bytes, int i, int i2, @NotNull ImageFormat format) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(format, "format");
        return process$default(this, bytes, i, i2, format, null, 16, null);
    }

    @JvmOverloads
    @Nullable
    public final ScanResult process(@NotNull final Bitmap bitmap, @Nullable final ScanInputSlot.ScanOptions options) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return (ScanResult) runAction(new k1.a<ScanResult>() { // from class: com.oplus.aiunit.vision.client.ScanClient.process.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public ScanResult failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                return (ScanResult) k1.a.C0535a.a(this, errorCode, str);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public ScanResult run() {
                i78 i78VarCreateInputSlot = ScanClient.this.getDetector().createInputSlot();
                Intrinsics.checkNotNullExpressionValue(i78VarCreateInputSlot, "createInputSlot(...)");
                ScanInputSlot scanInputSlot = (ScanInputSlot) i78VarCreateInputSlot;
                j78 j78VarCreateOutputSlot = ScanClient.this.getDetector().createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(j78VarCreateOutputSlot, "createOutputSlot(...)");
                ScanOutputSlot scanOutputSlot = (ScanOutputSlot) j78VarCreateOutputSlot;
                scanInputSlot.setValue(bitmap, options);
                ScanClient.this.getDetector().process(scanInputSlot, scanOutputSlot);
                return scanOutputSlot.getResult();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ce  */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, com.oplus.aiunit.vision.result.scan.ScanResult] */
    @JvmOverloads
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ScanResult process(@NotNull final byte[] bytes, int width, int height, @NotNull final ImageFormat format, @Nullable final ScanInputSlot.ScanOptions options) {
        final boolean z;
        int i;
        int i2;
        Point point;
        int[] iArr;
        ArrayList<DetectData> arrayList;
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(format, "format");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (options != null) {
            z = options.getRunType() == 1 && options.getOptimizeTrack() && !options.getForceDetect();
        }
        if (z) {
            j3q j3qVar = this.a;
            if (options == null || (point = options.getPoint()) == null) {
                point = new Point();
            }
            j3qVar.getClass();
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            Intrinsics.checkNotNullParameter(point, "point");
            h5q h5qVar = new h5q();
            i = width;
            h5qVar.a = i;
            i2 = height;
            h5qVar.b = i2;
            if (bytes != null) {
                Intrinsics.checkNotNullParameter(bytes, "input");
                int length = bytes.length / 100;
                iArr = new int[100];
                int i3 = 0;
                while (i3 < 100) {
                    int i4 = i3 + 1;
                    int i5 = i4 * length;
                    int i6 = 0;
                    for (int i7 = i3 * length; i7 < i5; i7++) {
                        i6 += bytes[i7];
                    }
                    iArr[i3] = i6;
                    i3 = i4;
                }
            } else {
                iArr = null;
            }
            h5qVar.e = iArr;
            h5qVar.c = point.x;
            h5qVar.d = point.y;
            h5q frame = j3qVar.a;
            if (frame == null) {
                j3qVar.a = h5qVar;
                arrayList = null;
            } else if (System.currentTimeMillis() - j3qVar.c < 180) {
                Intrinsics.checkNotNullParameter(frame, "frame");
                if (frame.a == h5qVar.a && frame.b == h5qVar.b && frame.c == h5qVar.c && frame.d == h5qVar.d && h5q.a(frame.e, h5qVar.e)) {
                    o1.a("ScanTrack", "track by local.");
                    arrayList = j3qVar.b;
                } else {
                    arrayList = null;
                }
                j3qVar.a = h5qVar;
            }
            if (arrayList != null) {
                ?? scanResult = new ScanResult();
                scanResult.setDetectResult(arrayList);
                objectRef.element = scanResult;
            }
        } else {
            i = width;
            i2 = height;
        }
        T t = objectRef.element;
        if (t != 0) {
            return (ScanResult) t;
        }
        final int i8 = i;
        final int i9 = i2;
        return (ScanResult) runAction(new k1.a<ScanResult>() { // from class: com.oplus.aiunit.vision.client.ScanClient.process.3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public ScanResult failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                return (ScanResult) k1.a.C0535a.a(this, errorCode, str);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public ScanResult run() {
                i78 i78VarCreateInputSlot = ScanClient.this.getDetector().createInputSlot();
                Intrinsics.checkNotNullExpressionValue(i78VarCreateInputSlot, "createInputSlot(...)");
                ScanInputSlot scanInputSlot = (ScanInputSlot) i78VarCreateInputSlot;
                j78 j78VarCreateOutputSlot = ScanClient.this.getDetector().createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(j78VarCreateOutputSlot, "createOutputSlot(...)");
                ScanOutputSlot scanOutputSlot = (ScanOutputSlot) j78VarCreateOutputSlot;
                scanInputSlot.setValue(bytes, i8, i9, format, options);
                ScanClient.this.getDetector().process(scanInputSlot, scanOutputSlot);
                ScanResult result = scanOutputSlot.getResult();
                boolean z2 = z;
                ScanClient scanClient = ScanClient.this;
                if (z2) {
                    j3q j3qVar2 = scanClient.a;
                    ArrayList<DetectData> detectResult = result != null ? result.getDetectResult() : null;
                    j3qVar2.getClass();
                    j3qVar2.c = System.currentTimeMillis();
                    j3qVar2.b = detectResult;
                }
                return result;
            }
        });
    }
}
