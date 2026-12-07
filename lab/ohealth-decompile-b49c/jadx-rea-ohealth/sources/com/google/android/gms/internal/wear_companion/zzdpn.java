package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.WindowManager;
import androidx.annotation.AnyThread;
import androidx.annotation.WorkerThread;
import com.google.android.libraries.barhopper.Barcode;
import com.google.android.libraries.wear.companion.init.configuration.EsimConfiguration;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.google.zxing.ReaderException;
import com.oplus.aiunit.vision.co9;
import com.oplus.aiunit.vision.fkc;
import com.oplus.aiunit.vision.jkf;
import com.oplus.aiunit.vision.m2h;
import com.oplus.aiunit.vision.soe;
import com.oplus.aiunit.vision.xk1;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzdpn implements zzdpa {
    private static final zzdpb zza = new zzdpb(null);
    private static final String[] zzm = zzbni.zza(zzdgx.zzd(), "[QrCamera]");
    private final WindowManager zzb;
    private final zzbmh zzc;
    private final zzdpp zzd;
    private Job zze;
    private final Object zzf;
    private final Object zzg;
    private final fkc zzh;
    private final boolean zzi;
    private Rect zzj;
    private Camera zzk;
    private int zzl;

    public zzdpn(WindowManager windowManager, zzbmh ioCoroutineDispatcher, zzdpp barhopperWrapper, EsimConfiguration esimConfiguration) {
        Intrinsics.checkNotNullParameter(windowManager, "windowManager");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(barhopperWrapper, "barhopperWrapper");
        Intrinsics.checkNotNullParameter(esimConfiguration, "esimConfiguration");
        this.zzb = windowManager;
        this.zzc = ioCoroutineDispatcher;
        this.zzd = barhopperWrapper;
        this.zzf = new Object();
        this.zzg = new Object();
        this.zzh = new fkc();
        this.zzi = (esimConfiguration instanceof zzdsh ? (zzdsh) esimConfiguration : null) != null;
        this.zzl = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final boolean zzA(SurfaceHolder surfaceHolder) throws IOException {
        if (zzf() != null) {
            try {
                Camera cameraZzf = zzf();
                if (cameraZzf != null) {
                    cameraZzf.setPreviewDisplay(surfaceHolder);
                }
                try {
                    Camera cameraZzf2 = zzf();
                    if (cameraZzf2 != null) {
                        cameraZzf2.startPreview();
                    }
                    return true;
                } catch (RuntimeException e) {
                    String[] strArr = zzm;
                    if (Log.isLoggable(strArr[0], 6)) {
                        for (String str : StringsKt.chunked("Error starting camera preview", (4063 - strArr[1].length()) - strArr[0].length())) {
                            String str2 = strArr[1];
                            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                            sb.append(str2);
                            sb.append(" ");
                            sb.append(str);
                            Log.e(strArr[0], sb.toString(), e);
                        }
                    }
                    return false;
                }
            } catch (IOException e2) {
                String[] strArr2 = zzm;
                if (Log.isLoggable(strArr2[0], 6)) {
                    for (String str3 : StringsKt.chunked("Failure setting preview display", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                        String str4 = strArr2[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                        sb2.append(str4);
                        sb2.append(" ");
                        sb2.append(str3);
                        Log.e(strArr2[0], sb2.toString(), e2);
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzB() {
        synchronized (this.zzf) {
            try {
                Job job = this.zze;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                Camera cameraZzf = zzf();
                if (cameraZzf != null) {
                    cameraZzf.setPreviewCallback(null);
                }
                Camera cameraZzf2 = zzf();
                if (cameraZzf2 != null) {
                    cameraZzf2.stopPreview();
                }
                Camera cameraZzf3 = zzf();
                if (cameraZzf3 != null) {
                    cameraZzf3.release();
                }
                zzg(null);
                zzi(-1);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @AnyThread
    private final Point zzC(Point point, List list, double d) {
        double d2 = point.x;
        double d3 = point.y;
        Point point2 = new Point(((Camera.Size) list.get(0)).width, ((Camera.Size) list.get(0)).height);
        double dZzE = zzE(((Camera.Size) list.get(0)).width, ((Camera.Size) list.get(0)).height);
        double dZzE2 = zzE(d2, d3);
        double dAbs = Math.abs(dZzE - dZzE2) / dZzE2;
        int i = ((Camera.Size) list.get(0)).width * ((Camera.Size) list.get(0)).height;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Camera.Size size = (Camera.Size) it.next();
            int i2 = size.height;
            int i3 = size.width;
            int i4 = i2 * i3;
            double dAbs2 = Math.abs(zzE(i3, i2) - dZzE2) / dZzE2;
            if ((dAbs > d && dAbs2 <= d) || (i4 > i && dAbs2 <= d)) {
                point2.set(size.width, size.height);
                i = point2.x * point2.y;
                dAbs = dAbs2;
            }
        }
        return point2;
    }

    @WorkerThread
    private final String zzD(byte[] bArr, Camera.Size size) {
        Barcode[] barcodeArrZza = this.zzd.zza(size.width, size.height, bArr);
        if (barcodeArrZza == null || barcodeArrZza.length == 0) {
            String[] strArr = zzm;
            if (!Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
                return "";
            }
            for (String str : StringsKt.chunked("Failed to recognize QR code using barhopper", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
            return "";
        }
        String[] strArr2 = zzm;
        if (Log.isLoggable(strArr2[0], 3)) {
            for (String str3 : StringsKt.chunked("QR code: ".concat(String.valueOf(barcodeArrZza[0].rawValue)), (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.d(strArr2[0], sb2.toString());
            }
        }
        String rawValue = barcodeArrZza[0].rawValue;
        Intrinsics.checkNotNullExpressionValue(rawValue, "rawValue");
        return rawValue;
    }

    private final double zzE(double d, double d2) {
        return d < d2 ? d / d2 : d2 / d;
    }

    public static final /* synthetic */ Flow zzk(zzdpn zzdpnVar) {
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        return FlowKt.flowOn(new zzdpg(FlowKt.callbackFlow(new zzdpj(zzdpnVar, longRef, new Ref.BooleanRef(), null)), zzdpnVar), zzdpnVar.zzc.zza());
    }

    public static final /* synthetic */ String zzs(zzdpn zzdpnVar, byte[] bArr, Camera.Size size, Rect rect) {
        return zzdpnVar.zzi ? zzdpnVar.zzD(bArr, size) : zzdpnVar.zzw(bArr, size, rect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final Camera.CameraInfo zzt() {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        if (zzf() != null) {
            if (zzh() != -1) {
                Camera.getCameraInfo(zzh(), cameraInfo);
                return cameraInfo;
            }
            zzB();
        }
        int numberOfCameras = Camera.getNumberOfCameras();
        for (int i = 0; i < numberOfCameras; i++) {
            Camera.getCameraInfo(i, cameraInfo);
            if (cameraInfo.facing == 0) {
                try {
                    zzg(Camera.open(i));
                    zzi(i);
                    return cameraInfo;
                } catch (RuntimeException e) {
                    String[] strArr = zzm;
                    if (Log.isLoggable(strArr[0], 6)) {
                        for (String str : StringsKt.chunked("Error opening camera", (4063 - strArr[1].length()) - strArr[0].length())) {
                            String str2 = strArr[1];
                            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                            sb.append(str2);
                            sb.append(" ");
                            sb.append(str);
                            Log.e(strArr[0], sb.toString(), e);
                        }
                    }
                    return null;
                }
            }
        }
        String[] strArr2 = zzm;
        if (Log.isLoggable(strArr2[0], 6)) {
            for (String str3 : StringsKt.chunked("No back facing camera available", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.e(strArr2[0], sb2.toString());
            }
        }
        return null;
    }

    private final String zzu(Bitmap bitmap) {
        String[] strArr = zzm;
        String str = strArr[0];
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            for (String str2 : StringsKt.chunked("extractQrCodeImageWithBarHopper", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.d(strArr[0], sb.toString());
            }
        }
        Barcode[] barcodeArrZzb = this.zzd.zzb(bitmap);
        if (barcodeArrZzb == null || barcodeArrZzb.length == 0) {
            String str4 = strArr[0];
            if (!(zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4))) {
                return "";
            }
            for (String str5 : StringsKt.chunked("Failed to recognize QR code using barhopper", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str6 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                sb2.append(str6);
                sb2.append(" ");
                sb2.append(str5);
                Log.d(strArr[0], sb2.toString());
            }
            return "";
        }
        if (Log.isLoggable(strArr[0], 3)) {
            for (String str7 : StringsKt.chunked("QR code: ".concat(String.valueOf(barcodeArrZzb[0].rawValue)), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str8 = strArr[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                sb3.append(str8);
                sb3.append(" ");
                sb3.append(str7);
                Log.d(strArr[0], sb3.toString());
            }
        }
        String rawValue = barcodeArrZzb[0].rawValue;
        Intrinsics.checkNotNullExpressionValue(rawValue, "rawValue");
        return rawValue;
    }

    private final String zzv(Bitmap bitmap) {
        String[] strArr = zzm;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("extractQrCodeImageWithZxing", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        Bitmap bitmapZza = zzche.zza.zza(bitmap, 1000, true);
        int[] iArr = new int[bitmapZza.getWidth() * bitmapZza.getHeight()];
        bitmapZza.getPixels(iArr, 0, bitmapZza.getWidth(), 0, 0, bitmapZza.getWidth(), bitmapZza.getHeight());
        return zzx(new xk1(new co9(new jkf(bitmapZza.getWidth(), bitmapZza.getHeight(), iArr))));
    }

    @WorkerThread
    private final String zzw(byte[] bArr, Camera.Size size, Rect rect) {
        Rect rect2 = new Rect(RangesKt.coerceAtLeast(rect.left - 70, 0), RangesKt.coerceAtLeast(rect.top - 70, 0), RangesKt.coerceAtMost(rect.right + 70, size.width), RangesKt.coerceAtMost(rect.bottom + 70, size.height));
        return zzx(new xk1(new co9(new soe(bArr, size.width, size.height, rect2.left, rect2.top, rect2.width(), rect2.height(), false))));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008f A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String zzx(xk1 xk1Var) {
        fkc fkcVar;
        m2h m2hVarD;
        String strF;
        try {
            try {
                m2hVarD = this.zzh.d(xk1Var);
            } catch (ReaderException unused) {
                fkcVar = this.zzh;
                fkcVar.reset();
                m2hVarD = null;
                if (m2hVarD != null) {
                }
                return strF != null ? "" : "";
            } catch (NullPointerException unused2) {
                String[] strArr = zzm;
                if (Log.isLoggable(strArr[0], 6)) {
                    for (String str : StringsKt.chunked("preview data matrix is null", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str2 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.e(strArr[0], sb.toString());
                    }
                }
                fkcVar = this.zzh;
                fkcVar.reset();
                m2hVarD = null;
                if (m2hVarD != null) {
                }
                if (strF != null) {
                }
            }
            strF = m2hVarD != null ? m2hVarD.f() : null;
            if (strF != null && strF.length() != 0) {
                return strF;
            }
        } finally {
            this.zzh.reset();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0111  */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zzy(Point point, Camera.CameraInfo cameraInfo) {
        int i;
        Camera cameraZzf = zzf();
        if (cameraZzf == null) {
            return false;
        }
        if (point.equals(0, 0)) {
            String[] strArr = zzm;
            if (Log.isLoggable(strArr[0], 6)) {
                for (String str : StringsKt.chunked("Invalid view size of (0, 0)", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.e(strArr[0], sb.toString());
                }
            }
            return false;
        }
        Camera.Parameters parameters = cameraZzf.getParameters();
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        Intrinsics.checkNotNullExpressionValue(supportedFocusModes, "getSupportedFocusModes(...)");
        String str3 = supportedFocusModes.contains("continuous-picture") ? "continuous-picture" : supportedFocusModes.contains("auto") ? "auto" : null;
        if (str3 != null) {
            parameters.setFocusMode(str3);
        }
        if (Intrinsics.areEqual(parameters.getFocusMode(), "auto")) {
            Job job = this.zze;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.zze = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzc.zza()), null, null, new zzdpd(this, null), 3, null);
        }
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        Intrinsics.checkNotNullExpressionValue(supportedPreviewSizes, "getSupportedPreviewSizes(...)");
        Point pointZzC = zzC(point, supportedPreviewSizes, 0.1d);
        List<Camera.Size> supportedPictureSizes = parameters.getSupportedPictureSizes();
        Intrinsics.checkNotNullExpressionValue(supportedPictureSizes, "getSupportedPictureSizes(...)");
        Point pointZzC2 = zzC(point, supportedPictureSizes, 0.2d);
        parameters.setPreviewSize(pointZzC.x, pointZzC.y);
        parameters.setPictureSize(pointZzC2.x, pointZzC2.y);
        cameraZzf.setParameters(parameters);
        int i2 = cameraInfo.orientation;
        int rotation = this.zzb.getDefaultDisplay().getRotation();
        if (rotation == 0) {
            i = 0;
        } else if (rotation == 1) {
            i = 90;
        } else if (rotation == 2) {
            i = 180;
        } else if (rotation == 3) {
            i = 270;
        }
        int i3 = ((i2 - i) + LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE) % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE;
        cameraZzf.setDisplayOrientation(i3);
        return zzz(pointZzC, point, i3);
    }

    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v2 */
    private final boolean zzz(Point point, Point point2, int i) {
        Rect rect;
        ?? r17;
        char c;
        Rect rect2;
        synchronized (this.zzg) {
            rect = this.zzj;
        }
        if (rect != null) {
            if (i == 0) {
                r17 = 1;
                c = 0;
                double d = point.x;
                double d2 = point2.x;
                double d3 = point.y / point2.y;
                double d4 = d / d2;
                rect2 = new Rect((int) (d4 * rect.left), (int) (d3 * rect.top), (int) (rect.right * d4), (int) (rect.bottom * d3));
            } else {
                if (i != 90) {
                    if (i != 180) {
                        if (i != 270) {
                            String[] strArr = zzm;
                            if (Log.isLoggable(strArr[0], 6)) {
                                int length = (4063 - strArr[1].length()) - strArr[0].length();
                                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 67);
                                sb.append("Failed to adjust scanRegion because camera orientation is invalid: ");
                                sb.append(i);
                                for (String str : StringsKt.chunked(sb.toString(), length)) {
                                    String str2 = strArr[1];
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                                    sb2.append(str2);
                                    sb2.append(" ");
                                    sb2.append(str);
                                    Log.e(strArr[0], sb2.toString());
                                }
                            }
                        }
                    }
                    r17 = 1;
                    c = 0;
                    double d5 = point.x;
                    double d22 = point2.x;
                    double d32 = point.y / point2.y;
                    double d42 = d5 / d22;
                    rect2 = new Rect((int) (d42 * rect.left), (int) (d32 * rect.top), (int) (rect.right * d42), (int) (rect.bottom * d32));
                }
                double d6 = point.x;
                double d7 = point2.y;
                c = 0;
                r17 = 1;
                double d8 = point.y / point2.x;
                double d9 = d6 / d7;
                rect2 = new Rect((int) (d9 * rect.top), (int) (d8 * rect.left), (int) (rect.bottom * d9), (int) (rect.right * d8));
            }
            String[] strArr2 = zzm;
            if (Log.isLoggable(strArr2[c], zzbne.zza() ? 3 : 4)) {
                int length2 = (4063 - strArr2[r17].length()) - strArr2[c].length();
                StringBuilder sb3 = new StringBuilder(rect.toString().length() + 30 + rect2.toString().length() + 24 + String.valueOf(i).length() + 19 + point.toString().length() + 12 + String.valueOf(point2).length());
                sb3.append("Updating Scan region from ");
                sb3.append(rect);
                sb3.append(" to ");
                sb3.append(rect2);
                sb3.append(" based on [orientation: ");
                sb3.append(i);
                sb3.append(", bestPreviewSize: ");
                sb3.append(point);
                sb3.append(", viewSize: ");
                sb3.append(point2);
                for (String str3 : StringsKt.chunked(sb3.toString(), length2)) {
                    String str4 = strArr2[r17];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb4.append(str4);
                    sb4.append(" ");
                    sb4.append(str3);
                    Log.d(strArr2[c], sb4.toString());
                }
            }
            synchronized (this.zzg) {
                this.zzj = rect2;
                Unit unit = Unit.INSTANCE;
            }
            return r17;
        }
        String[] strArr3 = zzm;
        if (Log.isLoggable(strArr3[0], 6)) {
            for (String str5 : StringsKt.chunked("Scan region is not set, unable to adjust scan region with preview size.", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                String str6 = strArr3[1];
                StringBuilder sb5 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                sb5.append(str6);
                sb5.append(" ");
                sb5.append(str5);
                Log.e(strArr3[0], sb5.toString());
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.google.android.gms.internal.wear_companion.zzdox] */
    @Override // com.google.android.gms.internal.wear_companion.zzdpa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Point point, SurfaceHolder surfaceHolder, Continuation continuation) {
        zzdpk zzdpkVar;
        Ref.ObjectRef objectRef;
        if (continuation instanceof zzdpk) {
            zzdpkVar = (zzdpk) continuation;
            int i = zzdpkVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdpkVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdpkVar = new zzdpk(this, continuation);
            }
        }
        zzdpk zzdpkVar2 = zzdpkVar;
        Object obj = zzdpkVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdpkVar2.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String[] strArr = zzm;
            if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
                for (String str : StringsKt.chunked("startPreview", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.d(strArr[0], sb.toString());
                }
            }
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = zzdox.zza;
            CoroutineDispatcher coroutineDispatcherZza = this.zzc.zza();
            zzdpl zzdplVar = new zzdpl(this, objectRef2, point, surfaceHolder, null);
            zzdpkVar2.zzd = objectRef2;
            zzdpkVar2.zzc = 1;
            if (BuildersKt.withContext(coroutineDispatcherZza, zzdplVar, zzdpkVar2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef = objectRef2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = zzdpkVar2.zzd;
            ResultKt.throwOnFailure(obj);
        }
        return objectRef.element;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdpa
    public final Object zzb(boolean z, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.zzc.zza(), new zzdpm(this, z, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdpa
    public final Object zzc(Continuation continuation) {
        String[] strArr = zzm;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("closeCamera", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        Object objWithContext = BuildersKt.withContext(this.zzc.zza(), new zzdpc(this, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdpa
    public final void zzd(Rect region) {
        Intrinsics.checkNotNullParameter(region, "region");
        String[] strArr = zzm;
        String str = strArr[0];
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            for (String str2 : StringsKt.chunked("setScanRegion", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.d(strArr[0], sb.toString());
            }
        }
        if (region.left > region.right || region.top > region.bottom) {
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str4 : StringsKt.chunked("Invalid scan region coordinates", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str5 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                    sb2.append(str5);
                    sb2.append(" ");
                    sb2.append(str4);
                    Log.w(strArr[0], sb2.toString());
                }
                return;
            }
            return;
        }
        String str6 = strArr[0];
        if (zzbne.zza() ? Log.isLoggable(str6, 3) : Log.isLoggable(str6, 4)) {
            for (String str7 : StringsKt.chunked("Set scan region to ".concat(String.valueOf(region.flattenToString())), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str8 = strArr[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                sb3.append(str8);
                sb3.append(" ");
                sb3.append(str7);
                Log.d(strArr[0], sb3.toString());
            }
        }
        synchronized (this.zzg) {
            this.zzj = region;
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdpa
    public final String zze(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return this.zzi ? zzu(bitmap) : zzv(bitmap);
    }

    public final Camera zzf() {
        Camera camera;
        synchronized (this.zzf) {
            camera = this.zzk;
        }
        return camera;
    }

    public final void zzg(Camera camera) {
        synchronized (this.zzf) {
            this.zzk = camera;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final int zzh() {
        int i;
        synchronized (this.zzf) {
            i = this.zzl;
        }
        return i;
    }

    public final void zzi(int i) {
        synchronized (this.zzf) {
            this.zzl = i;
            Unit unit = Unit.INSTANCE;
        }
    }
}
