package com.google.android.libraries.wear.companion.esim.provisioning.qrcode.steps;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.SurfaceHolder;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@PublicApi
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0014H&J\b\u0010\u0015\u001a\u00020\nH&J\b\u0010\u0016\u001a\u00020\nH&J\b\u0010\u0017\u001a\u00020\u0014H&J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH&J\u0010\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0019H&R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u001f"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/provisioning/qrcode/steps/QrScannerSetupStep;", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "<init>", "()V", "status", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/esim/provisioning/qrcode/steps/QrScannerSetupStep$Status;", "getStatus", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "startPreview", "", "viewSize", "Landroid/graphics/Point;", "surfaceHolder", "Landroid/view/SurfaceHolder;", "setScanRegion", "region", "Landroid/graphics/Rect;", "toggleFlash", "flashOn", "", "skipToManualActivationCodeEntry", "activationCodeScanned", "navigateBack", "extractQRCodeFromImage", "", "bitmap", "Landroid/graphics/Bitmap;", "checkScannedImage", "qrCode", "Status", "java.com.google.android.libraries.wear.companion.esim.provisioning.qrcode.steps_steps"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class QrScannerSetupStep implements SetupStep {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/provisioning/qrcode/steps/QrScannerSetupStep$Status;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_STARTED", "VALID_CODE_SCANNED", "INVALID_CODE_SCANNED", "SCANNING", "CAMERA_FAILURE", "java.com.google.android.libraries.wear.companion.esim.provisioning.qrcode.steps_steps"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class Status {
        public static final Status CAMERA_FAILURE;
        public static final Status INVALID_CODE_SCANNED;
        public static final Status NOT_STARTED;
        public static final Status SCANNING;
        public static final Status VALID_CODE_SCANNED;
        private static final /* synthetic */ Status[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            Status status = new Status("NOT_STARTED", 0);
            NOT_STARTED = status;
            Status status2 = new Status("VALID_CODE_SCANNED", 1);
            VALID_CODE_SCANNED = status2;
            Status status3 = new Status("INVALID_CODE_SCANNED", 2);
            INVALID_CODE_SCANNED = status3;
            Status status4 = new Status("SCANNING", 3);
            SCANNING = status4;
            Status status5 = new Status("CAMERA_FAILURE", 4);
            CAMERA_FAILURE = status5;
            Status[] statusArr = {status, status2, status3, status4, status5};
            zza = statusArr;
            zzb = EnumEntriesKt.enumEntries(statusArr);
        }

        private Status(String str, int i) {
        }

        public static EnumEntries<Status> getEntries() {
            return zzb;
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) zza.clone();
        }
    }

    public abstract void activationCodeScanned();

    public abstract void checkScannedImage(String qrCode);

    public abstract String extractQRCodeFromImage(Bitmap bitmap);

    public abstract ValueStream<Status> getStatus();

    public abstract boolean navigateBack();

    public abstract void setScanRegion(Rect region);

    public abstract void skipToManualActivationCodeEntry();

    public abstract void startPreview(Point viewSize, SurfaceHolder surfaceHolder);

    public abstract void toggleFlash(boolean flashOn);
}
