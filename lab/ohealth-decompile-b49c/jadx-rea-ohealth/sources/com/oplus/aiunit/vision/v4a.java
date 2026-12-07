package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.sporthealth.blib.Consistents;
import java.io.File;
import java.security.MessageDigest;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001\u0016B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010!J\u0011\u0010\"\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010%R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010%R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010&¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/v4a;", "Lcom/oplus/aiunit/vision/fn1;", "", "contentScale", "contentTranslateX", "contentTranslateY", "", "slotMaskPath", "<init>", "(FFFLjava/lang/String;)V", "Lcom/oplus/aiunit/vision/cn1;", "pool", "Landroid/graphics/Bitmap;", "toTransform", "", "outWidth", "outHeight", "c", "(Lcom/oplus/aiunit/vision/cn1;Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "Ljava/security/MessageDigest;", "messageDigest", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/security/MessageDigest;)V", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "source", "d", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "e", "()Landroid/graphics/Bitmap;", "b", UserInfo.SEX_FEMALE, "Ljava/lang/String;", "f", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImgLinkageGradientTransformation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImgLinkageGradientTransformation.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgLinkageGradientTransformation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,138:1\n1#2:139\n*E\n"})
/* loaded from: classes2.dex */
public final class v4a extends fn1 {
    public static final int g = 8;

    @NotNull
    public static final byte[] h;

    @NotNull
    public static final int[] i;

    @NotNull
    public static final float[] j;

    @NotNull
    public static final PorterDuffXfermode k;

    /* renamed from: b, reason: from kotlin metadata */
    public final float contentScale;

    /* renamed from: c, reason: from kotlin metadata */
    public final float contentTranslateX;

    /* renamed from: d, reason: from kotlin metadata */
    public final float contentTranslateY;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public final String slotMaskPath;

    static {
        byte[] bytes = "com.heytap.health.watchface.ImgLinkageGradientTransformation.1".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        h = bytes;
        i = new int[]{0, -1728053248, -1728053248};
        j = new float[]{0.0f, 0.67f, 1.0f};
        k = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    }

    public v4a(float f, float f2, float f3, @Nullable String str) {
        this.contentScale = f;
        this.contentTranslateX = f2;
        this.contentTranslateY = f3;
        this.slotMaskPath = str;
    }

    @Override // com.oplus.aiunit.vision.nka
    public void a(@NotNull MessageDigest messageDigest) {
        Intrinsics.checkNotNullParameter(messageDigest, "messageDigest");
        messageDigest.update(h);
        float f = this.contentScale;
        float f2 = this.contentTranslateX;
        float f3 = this.contentTranslateY;
        String str = this.slotMaskPath;
        if (str == null) {
            str = "";
        }
        byte[] bytes = (f + Consistents.CONTACT_DOS + f2 + Consistents.CONTACT_DOS + f3 + Consistents.CONTACT_DOS + str).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        messageDigest.update(bytes);
    }

    @Override // com.oplus.aiunit.vision.fn1
    @NotNull
    public Bitmap c(@NotNull cn1 pool, @NotNull Bitmap toTransform, int outWidth, int outHeight) {
        Intrinsics.checkNotNullParameter(pool, "pool");
        Intrinsics.checkNotNullParameter(toTransform, "toTransform");
        if (toTransform.isRecycled()) {
            return toTransform;
        }
        Bitmap bitmapE = e();
        try {
            Bitmap bitmapB = w4a.a.b(toTransform, this.contentScale, this.contentTranslateX, this.contentTranslateY, bitmapE);
            if (bitmapE != null && !bitmapE.isRecycled()) {
                bitmapE.recycle();
            }
            Bitmap bitmapD = d(bitmapB == null ? toTransform : bitmapB);
            if (bitmapB != null && bitmapB != bitmapD && !bitmapB.isRecycled()) {
                bitmapB.recycle();
            }
            return bitmapD;
        } finally {
        }
    }

    public final Bitmap d(Bitmap source) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(source.getWidth(), 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(source.getHeight(), 1);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCoerceAtLeast, iCoerceAtLeast2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        bitmapCreateBitmap.setHasAlpha(true);
        bitmapCreateBitmap.eraseColor(0);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(source, 0.0f, 0.0f, (Paint) null);
        Paint paint = new Paint(1);
        paint.setXfermode(k);
        float f = iCoerceAtLeast;
        paint.setShader(new LinearGradient(0.0f, 0.0f, f, 0.0f, i, j, Shader.TileMode.CLAMP));
        canvas.drawRect(0.0f, 0.0f, f, iCoerceAtLeast2, paint);
        return bitmapCreateBitmap;
    }

    public final Bitmap e() {
        Object objM4889constructorimpl;
        String str = this.slotMaskPath;
        String string = str != null ? StringsKt.trim((CharSequence) str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return null;
        }
        if (StringsKt.startsWith$default(string, "file://", false, 2, (Object) null)) {
            string = Uri.parse(string).getPath();
        }
        if (string == null || StringsKt.isBlank(string) || !new File(string).exists()) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(BitmapFactory.decodeFile(string));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        return (Bitmap) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    @Override // com.oplus.aiunit.vision.nka
    public boolean equals(@Nullable Object other) {
        if (!(other instanceof v4a)) {
            return false;
        }
        v4a v4aVar = (v4a) other;
        return Float.floatToRawIntBits(this.contentScale) == Float.floatToRawIntBits(v4aVar.contentScale) && Float.floatToRawIntBits(this.contentTranslateX) == Float.floatToRawIntBits(v4aVar.contentTranslateX) && Float.floatToRawIntBits(this.contentTranslateY) == Float.floatToRawIntBits(v4aVar.contentTranslateY) && Intrinsics.areEqual(this.slotMaskPath, v4aVar.slotMaskPath);
    }

    @Override // com.oplus.aiunit.vision.nka
    public int hashCode() {
        int iFloatToRawIntBits = ((((((-1644727704) + Float.floatToRawIntBits(this.contentScale)) * 31) + Float.floatToRawIntBits(this.contentTranslateX)) * 31) + Float.floatToRawIntBits(this.contentTranslateY)) * 31;
        String str = this.slotMaskPath;
        return iFloatToRawIntBits + (str != null ? str.hashCode() : 0);
    }
}
