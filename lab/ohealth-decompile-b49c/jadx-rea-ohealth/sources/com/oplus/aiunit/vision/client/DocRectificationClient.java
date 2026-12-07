package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.data.IBitmap;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.protocol.common.ImageFormat;
import com.oplus.aiunit.vision.detector.doc.DocRectificationDetector;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.k1;
import com.oplus.aiunit.vision.o1;
import com.oplus.aiunit.vision.ym1;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\f\u0018\u0000 '2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001'B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001f\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 J7\u0010#\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u000f¢\u0006\u0004\b#\u0010$J'\u0010%\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c¢\u0006\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/client/DocRectificationClient;", "Lcom/oplus/aiunit/vision/k1;", "Lcom/oplus/aiunit/vision/ym1;", "Lcom/oplus/aiunit/vision/j78;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Bitmap;", "bitmap", "Lcom/oplus/aiunit/vision/client/Rotate;", "orientation", "docDetect$aiunit_sdk_vision_release", "(Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/client/Rotate;)Landroid/graphics/Bitmap;", "docDetect", "", "edgeDetect", "(Landroid/graphics/Bitmap;)Ljava/lang/Boolean;", "", "docDetectPoint", "(Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/client/Rotate;)[I", "docRectify", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "points", "docRectifyByPoint", "(Landroid/graphics/Bitmap;[I)Landroid/graphics/Bitmap;", "", "yuvData", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "docDetectByte", "([BII)[I", "blur", "steady", "docDetectByteWithTrack", "([BIIZZ)[I", "docRectifyByte", "([BII)Landroid/graphics/Bitmap;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class DocRectificationClient extends k1<ym1, j78> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DocRectificationClient(@NotNull Context context) {
        super(context, new DocRectificationDetector(context), "DocRectificationClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Nullable
    public final Bitmap docDetect$aiunit_sdk_vision_release(@NotNull final Bitmap bitmap, @NotNull final Rotate orientation) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        if (bitmap.isRecycled()) {
            o1.c(getTAG(), "docDetect() bitmap is recycled.");
            return null;
        }
        o1.a(getTAG(), "docDetect() bitmap = " + bitmap.getWidth() + AbstractJsonLexerKt.COMMA + bitmap.getHeight() + AbstractJsonLexerKt.COMMA + bitmap.getConfig().name());
        return (Bitmap) runAction(new k1.a<Bitmap>() { // from class: com.oplus.aiunit.vision.client.DocRectificationClient$docDetect$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public Bitmap failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                return (Bitmap) k1.a.C0535a.a(this, errorCode, str);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public Bitmap run() {
                Bitmap.Config config;
                ym1 ym1Var = (ym1) this.a.getDetector().createInputSlot();
                Rotate rotate = orientation;
                Bitmap bitmap2 = bitmap;
                ym1Var.setCustomParam("method_id", "doc_detect");
                ym1Var.setCustomParam("orientation", String.valueOf(rotate.getValue()));
                ym1Var.setValue(bitmap2, false);
                j78 j78VarCreateOutputSlot = this.a.getDetector().createOutputSlot();
                this.a.getDetector().process(ym1Var, j78VarCreateOutputSlot);
                FramePackage framePackage = j78VarCreateOutputSlot.getFramePackage();
                String strName = null;
                ParamPackage paramPackage = framePackage != null ? framePackage.getParamPackage() : null;
                IBitmap iBitmap = paramPackage != null ? (IBitmap) paramPackage.getParamCallback("result") : null;
                Bitmap bitmap3 = iBitmap != null ? iBitmap.getBitmap() : null;
                String tag = this.a.getTAG();
                StringBuilder sb = new StringBuilder("docDetect() result = ");
                sb.append(bitmap3 != null ? Integer.valueOf(bitmap3.getWidth()) : null);
                sb.append(AbstractJsonLexerKt.COMMA);
                sb.append(bitmap3 != null ? Integer.valueOf(bitmap3.getHeight()) : null);
                sb.append(AbstractJsonLexerKt.COMMA);
                if (bitmap3 != null && (config = bitmap3.getConfig()) != null) {
                    strName = config.name();
                }
                sb.append(strName);
                o1.a(tag, sb.toString());
                return bitmap3;
            }
        });
    }

    @Nullable
    public final synchronized int[] docDetectByte(@NotNull final byte[] yuvData, final int width, final int height) {
        Intrinsics.checkNotNullParameter(yuvData, "yuvData");
        o1.a(getTAG(), "docDetectByte() bitmap = " + yuvData.length + AbstractJsonLexerKt.COMMA + width + AbstractJsonLexerKt.COMMA + height);
        if (yuvData.length != 0 && width >= 1 && height >= 1) {
            return (int[]) runAction(new k1.a<int[]>() { // from class: com.oplus.aiunit.vision.client.DocRectificationClient.docDetectByte.1
                @Override // com.oplus.aiunit.vision.k1.a
                @Nullable
                public int[] failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                    return (int[]) k1.a.C0535a.a(this, errorCode, str);
                }

                @Override // com.oplus.aiunit.vision.k1.a
                @Nullable
                public int[] run() throws JSONException {
                    int[] iArr;
                    JSONArray jSONArrayOptJSONArray;
                    ym1 ym1Var = (ym1) DocRectificationClient.this.getDetector().createInputSlot();
                    int i = width;
                    int i2 = height;
                    byte[] bArr = yuvData;
                    ym1Var.setCustomParam("method_id", "doc_detect_byte");
                    ym1Var.setCustomParam("doc_width", String.valueOf(i));
                    ym1Var.setCustomParam("doc_height", String.valueOf(i2));
                    ym1Var.setTargetData(bArr, i, i2, ImageFormat.YUV_NV21);
                    try {
                        j78 j78VarCreateOutputSlot = DocRectificationClient.this.getDetector().createOutputSlot();
                        DocRectificationClient.this.getDetector().process(ym1Var, j78VarCreateOutputSlot);
                        jSONArrayOptJSONArray = new JSONObject(j78VarCreateOutputSlot.getJsonResult()).optJSONArray("ret_array");
                    } catch (Exception e) {
                        o1.c(DocRectificationClient.this.getTAG(), "docDetectByte err. " + e.getMessage());
                    }
                    if (jSONArrayOptJSONArray != null) {
                        int length = jSONArrayOptJSONArray.length();
                        iArr = new int[length];
                        for (int i3 = 0; i3 < length; i3++) {
                            Object obj = jSONArrayOptJSONArray.get(i3);
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                            iArr[i3] = ((Integer) obj).intValue();
                        }
                    } else {
                        iArr = null;
                    }
                    String tag = DocRectificationClient.this.getTAG();
                    StringBuilder sb = new StringBuilder("docDetectByte() result = ");
                    String string = Arrays.toString(iArr);
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    sb.append(string);
                    o1.a(tag, sb.toString());
                    return iArr;
                }
            });
        }
        o1.c(getTAG(), "docDetectByte() params is invalid.");
        return null;
    }

    @Nullable
    public final synchronized int[] docDetectByteWithTrack(@NotNull final byte[] yuvData, final int width, final int height, final boolean blur, final boolean steady) throws Throwable {
        try {
            try {
                Intrinsics.checkNotNullParameter(yuvData, "yuvData");
                o1.a(getTAG(), "docDetectByteWithTrack() bitmap = " + yuvData.length + AbstractJsonLexerKt.COMMA + width + AbstractJsonLexerKt.COMMA + height);
                if (yuvData.length != 0 && width >= 1 && height >= 1) {
                    return (int[]) runAction(new k1.a<int[]>() { // from class: com.oplus.aiunit.vision.client.DocRectificationClient.docDetectByteWithTrack.1
                        @Override // com.oplus.aiunit.vision.k1.a
                        @Nullable
                        public int[] failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                            return (int[]) k1.a.C0535a.a(this, errorCode, str);
                        }

                        @Override // com.oplus.aiunit.vision.k1.a
                        @Nullable
                        public int[] run() throws JSONException {
                            int[] iArr;
                            JSONArray jSONArrayOptJSONArray;
                            ym1 ym1Var = (ym1) DocRectificationClient.this.getDetector().createInputSlot();
                            boolean z = blur;
                            boolean z2 = steady;
                            int i = width;
                            int i2 = height;
                            byte[] bArr = yuvData;
                            ym1Var.setCustomParam("method_id", "doc_detect_byte_with_track");
                            ym1Var.setCustomParam("blur", String.valueOf(z));
                            ym1Var.setCustomParam("steady", String.valueOf(z2));
                            ym1Var.setCustomParam("doc_width", String.valueOf(i));
                            ym1Var.setCustomParam("doc_height", String.valueOf(i2));
                            ym1Var.setTargetData(bArr, i, i2, ImageFormat.YUV_NV21);
                            try {
                                j78 j78VarCreateOutputSlot = DocRectificationClient.this.getDetector().createOutputSlot();
                                DocRectificationClient.this.getDetector().process(ym1Var, j78VarCreateOutputSlot);
                                jSONArrayOptJSONArray = new JSONObject(j78VarCreateOutputSlot.getJsonResult()).optJSONArray("ret_array");
                            } catch (Exception e) {
                                o1.c(DocRectificationClient.this.getTAG(), "docDetectByteWithTrack err. " + e.getMessage());
                            }
                            if (jSONArrayOptJSONArray != null) {
                                int length = jSONArrayOptJSONArray.length();
                                iArr = new int[length];
                                for (int i3 = 0; i3 < length; i3++) {
                                    Object obj = jSONArrayOptJSONArray.get(i3);
                                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                                    iArr[i3] = ((Integer) obj).intValue();
                                }
                            } else {
                                iArr = null;
                            }
                            String tag = DocRectificationClient.this.getTAG();
                            StringBuilder sb = new StringBuilder("docDetectByteWithTrack() result = ");
                            String string = Arrays.toString(iArr);
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            sb.append(string);
                            o1.a(tag, sb.toString());
                            return iArr;
                        }
                    });
                }
                o1.c(getTAG(), "docDetectByteWithTrack() params is invalid.");
                return null;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    @Nullable
    public final int[] docDetectPoint(@NotNull final Bitmap bitmap, @NotNull final Rotate orientation) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        if (bitmap.isRecycled()) {
            o1.c(getTAG(), "docDetectPoint() bitmap is recycled.");
            return null;
        }
        o1.a(getTAG(), "docDetectPoint() bitmap = " + bitmap.getWidth() + AbstractJsonLexerKt.COMMA + bitmap.getHeight() + AbstractJsonLexerKt.COMMA + bitmap.getConfig().name());
        return (int[]) runAction(new k1.a<int[]>() { // from class: com.oplus.aiunit.vision.client.DocRectificationClient.docDetectPoint.1
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public int[] failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                return (int[]) k1.a.C0535a.a(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public int[] run() throws JSONException {
                int[] iArr;
                JSONArray jSONArrayOptJSONArray;
                ym1 ym1Var = (ym1) DocRectificationClient.this.getDetector().createInputSlot();
                Rotate rotate = orientation;
                Bitmap bitmap2 = bitmap;
                ym1Var.setCustomParam("method_id", "doc_detect_point");
                ym1Var.setCustomParam("orientation", String.valueOf(rotate.getValue()));
                ym1Var.setValue(bitmap2, false);
                try {
                    j78 j78VarCreateOutputSlot = DocRectificationClient.this.getDetector().createOutputSlot();
                    DocRectificationClient.this.getDetector().process(ym1Var, j78VarCreateOutputSlot);
                    jSONArrayOptJSONArray = new JSONObject(j78VarCreateOutputSlot.getJsonResult()).optJSONArray("ret_array");
                } catch (Exception e) {
                    o1.c(DocRectificationClient.this.getTAG(), "docDetectPoint err. " + e.getMessage());
                }
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    iArr = new int[length];
                    for (int i = 0; i < length; i++) {
                        Object obj = jSONArrayOptJSONArray.get(i);
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                        iArr[i] = ((Integer) obj).intValue();
                    }
                } else {
                    iArr = null;
                }
                String tag = DocRectificationClient.this.getTAG();
                StringBuilder sb = new StringBuilder("docDetectPoint() result = ");
                String string = Arrays.toString(iArr);
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                sb.append(string);
                o1.a(tag, sb.toString());
                return iArr;
            }
        });
    }

    @Nullable
    public final Bitmap docRectify(@NotNull final Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (bitmap.isRecycled()) {
            o1.c(getTAG(), "docRectify() bitmap is recycled.");
            return null;
        }
        o1.a(getTAG(), "docRectify() bitmap = " + bitmap.getWidth() + AbstractJsonLexerKt.COMMA + bitmap.getHeight() + AbstractJsonLexerKt.COMMA + bitmap.getConfig().name());
        return (Bitmap) runAction(new k1.a<Bitmap>() { // from class: com.oplus.aiunit.vision.client.DocRectificationClient.docRectify.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public Bitmap failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                return (Bitmap) k1.a.C0535a.a(this, errorCode, str);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public Bitmap run() {
                Bitmap.Config config;
                ym1 ym1Var = (ym1) DocRectificationClient.this.getDetector().createInputSlot();
                Bitmap bitmap2 = bitmap;
                ym1Var.setCustomParam("method_id", "doc_rectify");
                ym1Var.setValue(bitmap2, false);
                j78 j78VarCreateOutputSlot = DocRectificationClient.this.getDetector().createOutputSlot();
                DocRectificationClient.this.getDetector().process(ym1Var, j78VarCreateOutputSlot);
                FramePackage framePackage = j78VarCreateOutputSlot.getFramePackage();
                String strName = null;
                ParamPackage paramPackage = framePackage != null ? framePackage.getParamPackage() : null;
                IBitmap iBitmap = paramPackage != null ? (IBitmap) paramPackage.getParamCallback("result") : null;
                Bitmap bitmap3 = iBitmap != null ? iBitmap.getBitmap() : null;
                String tag = DocRectificationClient.this.getTAG();
                StringBuilder sb = new StringBuilder("docRectify() result = ");
                sb.append(bitmap3 != null ? Integer.valueOf(bitmap3.getWidth()) : null);
                sb.append(AbstractJsonLexerKt.COMMA);
                sb.append(bitmap3 != null ? Integer.valueOf(bitmap3.getHeight()) : null);
                sb.append(AbstractJsonLexerKt.COMMA);
                if (bitmap3 != null && (config = bitmap3.getConfig()) != null) {
                    strName = config.name();
                }
                sb.append(strName);
                o1.a(tag, sb.toString());
                return bitmap3;
            }
        });
    }

    @Nullable
    public final Bitmap docRectifyByPoint(@NotNull final Bitmap bitmap, @NotNull final int[] points) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(points, "points");
        if (bitmap.isRecycled()) {
            o1.c(getTAG(), "docRectifyByPoint() bitmap is recycled.");
            return null;
        }
        o1.a(getTAG(), "docRectifyByPoint() bitmap = " + bitmap.getWidth() + AbstractJsonLexerKt.COMMA + bitmap.getHeight() + AbstractJsonLexerKt.COMMA + bitmap.getConfig().name());
        String tag = getTAG();
        StringBuilder sb = new StringBuilder("docRectifyByPoint() points = ");
        String string = Arrays.toString(points);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(string);
        o1.a(tag, sb.toString());
        if (points.length >= 8) {
            return (Bitmap) runAction(new k1.a<Bitmap>() { // from class: com.oplus.aiunit.vision.client.DocRectificationClient.docRectifyByPoint.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.oplus.aiunit.vision.k1.a
                @Nullable
                public Bitmap failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                    return (Bitmap) k1.a.C0535a.a(this, errorCode, str);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.oplus.aiunit.vision.k1.a
                @Nullable
                public Bitmap run() throws JSONException {
                    Bitmap.Config config;
                    ym1 ym1Var = (ym1) DocRectificationClient.this.getDetector().createInputSlot();
                    j78 j78VarCreateOutputSlot = DocRectificationClient.this.getDetector().createOutputSlot();
                    Bitmap bitmap2 = bitmap;
                    int[] iArr = points;
                    DocRectificationClient docRectificationClient = DocRectificationClient.this;
                    ym1Var.setCustomParam("method_id", "doc_rectify_by_point");
                    ym1Var.setValue(bitmap2, false);
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject.put("point_array", jSONArray);
                    ym1Var.setJsonSource(jSONObject.toString());
                    o1.a(docRectificationClient.getTAG(), "docRectifyByPoint() points = " + jSONArray);
                    DocRectificationClient.this.getDetector().process(ym1Var, j78VarCreateOutputSlot);
                    FramePackage framePackage = j78VarCreateOutputSlot.getFramePackage();
                    String strName = null;
                    ParamPackage paramPackage = framePackage != null ? framePackage.getParamPackage() : null;
                    IBitmap iBitmap = paramPackage != null ? (IBitmap) paramPackage.getParamCallback("result") : null;
                    Bitmap bitmap3 = iBitmap != null ? iBitmap.getBitmap() : null;
                    String tag2 = DocRectificationClient.this.getTAG();
                    StringBuilder sb2 = new StringBuilder("docRectifyByPoint() result = ");
                    sb2.append(bitmap3 != null ? Integer.valueOf(bitmap3.getWidth()) : null);
                    sb2.append(AbstractJsonLexerKt.COMMA);
                    sb2.append(bitmap3 != null ? Integer.valueOf(bitmap3.getHeight()) : null);
                    sb2.append(AbstractJsonLexerKt.COMMA);
                    if (bitmap3 != null && (config = bitmap3.getConfig()) != null) {
                        strName = config.name();
                    }
                    sb2.append(strName);
                    o1.a(tag2, sb2.toString());
                    return bitmap3;
                }
            });
        }
        o1.c(getTAG(), "docRectifyByPoint() points array length less than 8.");
        return null;
    }

    @Nullable
    public final synchronized Bitmap docRectifyByte(@NotNull final byte[] yuvData, final int width, final int height) {
        Intrinsics.checkNotNullParameter(yuvData, "yuvData");
        o1.a(getTAG(), "docRectifyByte() byteArray = " + yuvData.length + AbstractJsonLexerKt.COMMA + width + AbstractJsonLexerKt.COMMA + height);
        if (yuvData.length != 0 && width >= 1 && height >= 1) {
            return (Bitmap) runAction(new k1.a<Bitmap>() { // from class: com.oplus.aiunit.vision.client.DocRectificationClient.docRectifyByte.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.oplus.aiunit.vision.k1.a
                @Nullable
                public Bitmap failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                    return (Bitmap) k1.a.C0535a.a(this, errorCode, str);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.oplus.aiunit.vision.k1.a
                @Nullable
                public Bitmap run() {
                    Bitmap.Config config;
                    ym1 ym1Var = (ym1) DocRectificationClient.this.getDetector().createInputSlot();
                    int i = width;
                    int i2 = height;
                    byte[] bArr = yuvData;
                    ym1Var.setCustomParam("method_id", "doc_rectify_byte");
                    ym1Var.setCustomParam("doc_width", String.valueOf(i));
                    ym1Var.setCustomParam("doc_height", String.valueOf(i2));
                    ym1Var.setTargetData(bArr, i, i2, ImageFormat.YUV_NV21);
                    j78 j78VarCreateOutputSlot = DocRectificationClient.this.getDetector().createOutputSlot();
                    DocRectificationClient.this.getDetector().process(ym1Var, j78VarCreateOutputSlot);
                    FramePackage framePackage = j78VarCreateOutputSlot.getFramePackage();
                    String strName = null;
                    ParamPackage paramPackage = framePackage != null ? framePackage.getParamPackage() : null;
                    IBitmap iBitmap = paramPackage != null ? (IBitmap) paramPackage.getParamCallback("result") : null;
                    Bitmap bitmap = iBitmap != null ? iBitmap.getBitmap() : null;
                    String tag = DocRectificationClient.this.getTAG();
                    StringBuilder sb = new StringBuilder("docRectifyByte() result = ");
                    sb.append(bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null);
                    sb.append(AbstractJsonLexerKt.COMMA);
                    sb.append(bitmap != null ? Integer.valueOf(bitmap.getHeight()) : null);
                    sb.append(AbstractJsonLexerKt.COMMA);
                    if (bitmap != null && (config = bitmap.getConfig()) != null) {
                        strName = config.name();
                    }
                    sb.append(strName);
                    o1.a(tag, sb.toString());
                    return bitmap;
                }
            });
        }
        o1.c(getTAG(), "docRectifyByte() params is invalid.");
        return null;
    }

    @Nullable
    public final Boolean edgeDetect(@NotNull final Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (bitmap.isRecycled()) {
            o1.c(getTAG(), "edgeDetect() bitmap is recycled.");
            return null;
        }
        o1.a(getTAG(), "edgeDetect() bitmap = " + bitmap.getWidth() + AbstractJsonLexerKt.COMMA + bitmap.getHeight() + AbstractJsonLexerKt.COMMA + bitmap.getConfig().name());
        return (Boolean) runAction(new k1.a<Boolean>() { // from class: com.oplus.aiunit.vision.client.DocRectificationClient.edgeDetect.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public Boolean failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                return (Boolean) k1.a.C0535a.a(this, errorCode, str);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public Boolean run() {
                ym1 ym1Var = (ym1) DocRectificationClient.this.getDetector().createInputSlot();
                Bitmap bitmap2 = bitmap;
                ym1Var.setCustomParam("method_id", "edge_detect");
                ym1Var.setValue(bitmap2, false);
                j78 j78VarCreateOutputSlot = DocRectificationClient.this.getDetector().createOutputSlot();
                DocRectificationClient.this.getDetector().process(ym1Var, j78VarCreateOutputSlot);
                FramePackage framePackage = j78VarCreateOutputSlot.getFramePackage();
                ParamPackage paramPackage = framePackage != null ? framePackage.getParamPackage() : null;
                Boolean boolValueOf = paramPackage != null ? Boolean.valueOf(paramPackage.getParamBoolean("is_edge")) : null;
                o1.a(DocRectificationClient.this.getTAG(), "edgeDetect() isEdge = " + boolValueOf);
                return boolValueOf;
            }
        });
    }
}
