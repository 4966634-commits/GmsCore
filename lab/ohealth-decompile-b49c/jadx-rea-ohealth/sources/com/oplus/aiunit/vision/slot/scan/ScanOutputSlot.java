package com.oplus.aiunit.vision.slot.scan;

import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.camera.video.AudioStats;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.data.IBitmap;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.l1;
import com.oplus.aiunit.vision.o1;
import com.oplus.aiunit.vision.result.scan.BarcodeFormat;
import com.oplus.aiunit.vision.result.scan.ByteArrayEntity;
import com.oplus.aiunit.vision.result.scan.DetectData;
import com.oplus.aiunit.vision.result.scan.QBarScanResult;
import com.oplus.aiunit.vision.result.scan.ScanResult;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/slot/scan/ScanOutputSlot;", "Lcom/oplus/aiunit/vision/j78;", "Lcom/oplus/aiunit/vision/l1;", "aiContext", "<init>", "(Lcom/oplus/aiunit/vision/l1;)V", "Lcom/oplus/aiunit/vision/result/scan/ScanResult;", "getResult", "()Lcom/oplus/aiunit/vision/result/scan/ScanResult;", "temp", "Lcom/oplus/aiunit/vision/result/scan/ScanResult;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ScanOutputSlot extends j78 {

    @Nullable
    public ScanResult a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanOutputSlot(@NotNull l1 aiContext) {
        super(aiContext);
        Intrinsics.checkNotNullParameter(aiContext, "aiContext");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.oplus.aiunit.core.data.IBitmap] */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.oplus.aiunit.vision.result.scan.ScanResult] */
    @Nullable
    public final ScanResult getResult() {
        byte[] bArr;
        String str;
        JSONObject jSONObject;
        JSONArray jSONArray;
        String str2;
        int i;
        BarcodeFormat barcodeFormatValueOf;
        ?? r02;
        byte[] bArrRemoveShareMemory;
        Bitmap bitmap;
        ParamPackage paramPackage;
        String str3;
        int i2;
        JSONObject jSONObject2;
        IBitmap iBitmap;
        byte[] bArrRemoveShareMemory2;
        Bitmap bitmap2;
        ParamPackage paramPackage2;
        String str4 = "optString(...)";
        ScanResult scanResult = this.a;
        if (scanResult != null) {
            return scanResult;
        }
        String jsonResult = getJsonResult();
        if (jsonResult == null || jsonResult.length() == 0) {
            return null;
        }
        try {
            JSONObject jSONObject3 = new JSONObject(jsonResult);
            ScanResult scanResult2 = new ScanResult();
            JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray("detectResult");
            String str5 = "mIndex";
            if (jSONArrayOptJSONArray != null) {
                ArrayList<DetectData> arrayList = new ArrayList<>();
                int length = jSONArrayOptJSONArray.length();
                int i3 = 0;
                bArr = null;
                while (i3 < length) {
                    try {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                        if (jSONObjectOptJSONObject != null) {
                            int iOptInt = jSONObjectOptJSONObject.optInt("mIndex");
                            str3 = str4;
                            i2 = i3;
                            jSONObject2 = jSONObject3;
                            DetectData detectData = new DetectData(null, null, new Rect(jSONObjectOptJSONObject.optInt("rect_left"), jSONObjectOptJSONObject.optInt("rect_top"), jSONObjectOptJSONObject.optInt("rect_right"), jSONObjectOptJSONObject.optInt("rect_bottom")), jSONObjectOptJSONObject.optInt("codeFormat"), (float) jSONObjectOptJSONObject.optDouble("score", AudioStats.AUDIO_AMPLITUDE_NONE), (float) jSONObjectOptJSONObject.optDouble("blurScore", AudioStats.AUDIO_AMPLITUDE_NONE));
                            FramePackage framePackage = getFramePackage();
                            if (framePackage == null || (paramPackage2 = framePackage.getParamPackage()) == null) {
                                iBitmap = null;
                            } else {
                                iBitmap = (IBitmap) paramPackage2.getParamCallback("custom::scan_detect_bitmap_" + iOptInt);
                            }
                            if (iBitmap != null && (bitmap2 = iBitmap.getBitmap()) != null) {
                                Intrinsics.checkNotNull(bitmap2);
                                detectData.setOriginBitmap(bitmap2);
                            }
                            FramePackage framePackage2 = getFramePackage();
                            if (framePackage2 != null) {
                                bArrRemoveShareMemory2 = framePackage2.removeShareMemory("custom::scan_detect_bitmap_" + iOptInt);
                            } else {
                                bArrRemoveShareMemory2 = null;
                            }
                            if (bArrRemoveShareMemory2 != null) {
                                detectData.setByteEntity(new ByteArrayEntity(bArrRemoveShareMemory2, jSONObjectOptJSONObject.optInt("detect_byte_entity_width"), jSONObjectOptJSONObject.optInt("detect_byte_entity_height")));
                            }
                            arrayList.add(detectData);
                        } else {
                            str3 = str4;
                            i2 = i3;
                            jSONObject2 = jSONObject3;
                        }
                        i3 = i2 + 1;
                        str4 = str3;
                        jSONObject3 = jSONObject2;
                    } catch (Exception e) {
                        e = e;
                        o1.c("ScanOutputSlot", "getResult failed. " + e.getMessage());
                        return bArr;
                    }
                }
                str = str4;
                jSONObject = jSONObject3;
                scanResult2.setDetectResult(arrayList);
            } else {
                str = "optString(...)";
                jSONObject = jSONObject3;
                bArr = null;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("decodeResult");
            if (jSONArrayOptJSONArray2 != null) {
                ArrayList<QBarScanResult> arrayList2 = new ArrayList<>();
                int length2 = jSONArrayOptJSONArray2.length();
                int i4 = 0;
                while (i4 < length2) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i4);
                    if (jSONObjectOptJSONObject2 != null) {
                        int iOptInt2 = jSONObjectOptJSONObject2.optInt(str5);
                        QBarScanResult qBarScanResult = new QBarScanResult();
                        String strOptString = jSONObjectOptJSONObject2.optString("mShowResult");
                        String str6 = str;
                        Intrinsics.checkNotNullExpressionValue(strOptString, str6);
                        qBarScanResult.setMShowResult(strOptString);
                        try {
                            String strOptString2 = jSONObjectOptJSONObject2.optString("mScanType");
                            Intrinsics.checkNotNullExpressionValue(strOptString2, str6);
                            barcodeFormatValueOf = BarcodeFormat.valueOf(strOptString2);
                        } catch (IllegalArgumentException unused) {
                            barcodeFormatValueOf = BarcodeFormat.ERROR_FORMAT;
                        }
                        qBarScanResult.setMScanType(barcodeFormatValueOf);
                        str2 = str5;
                        i = i4;
                        str = str6;
                        qBarScanResult.setMScore((float) jSONObjectOptJSONObject2.optDouble("mScore", AudioStats.AUDIO_AMPLITUDE_NONE));
                        qBarScanResult.setMMaxZoomValue(jSONObjectOptJSONObject2.optInt("mMaxZoomValue"));
                        jSONArray = jSONArrayOptJSONArray2;
                        qBarScanResult.setMRect(new Rect(jSONObjectOptJSONObject2.optInt("rect_left"), jSONObjectOptJSONObject2.optInt("rect_top"), jSONObjectOptJSONObject2.optInt("rect_right"), jSONObjectOptJSONObject2.optInt("rect_bottom")));
                        FramePackage framePackage3 = getFramePackage();
                        if (framePackage3 == null || (paramPackage = framePackage3.getParamPackage()) == null) {
                            r02 = bArr;
                        } else {
                            r02 = (IBitmap) paramPackage.getParamCallback("custom::scan_decode_bitmap_" + iOptInt2);
                        }
                        if (r02 != 0 && (bitmap = r02.getBitmap()) != null) {
                            Intrinsics.checkNotNull(bitmap);
                            qBarScanResult.setDecodeImg(bitmap);
                        }
                        FramePackage framePackage4 = getFramePackage();
                        if (framePackage4 != null) {
                            bArrRemoveShareMemory = framePackage4.removeShareMemory("custom::scan_decode_bitmap_" + iOptInt2);
                        } else {
                            bArrRemoveShareMemory = bArr;
                        }
                        if (bArrRemoveShareMemory != null) {
                            qBarScanResult.setByteArrayEntity(new ByteArrayEntity(bArrRemoveShareMemory, jSONObjectOptJSONObject2.optInt("decode_byte_entity_width"), jSONObjectOptJSONObject2.optInt("decode_byte_entity_height")));
                        }
                        arrayList2.add(qBarScanResult);
                    } else {
                        jSONArray = jSONArrayOptJSONArray2;
                        str2 = str5;
                        i = i4;
                    }
                    i4 = i + 1;
                    str5 = str2;
                    jSONArrayOptJSONArray2 = jSONArray;
                }
                scanResult2.setDecodeResult(arrayList2);
            }
            this.a = scanResult2;
            return scanResult2;
        } catch (Exception e2) {
            e = e2;
            bArr = null;
        }
    }
}
