package com.heytap.sports.home.compose;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import androidx.compose.runtime.MutableState;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.d0h;
import com.oplus.aiunit.vision.en1;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gtn;
import com.oplus.aiunit.vision.m3a;
import com.oplus.aiunit.vision.o6b;
import com.oplus.aiunit.vision.sp3;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.home.compose.SportsHomeCommonKt$getSportsHomeKeepItemBackground$1", f = "SportsHomeCommon.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
final class SportsHomeCommonKt$getSportsHomeKeepItemBackground$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ int $height;
    final /* synthetic */ String $imgUrl;
    final /* synthetic */ int $maskHeight;
    final /* synthetic */ MutableState<Bitmap> $this_getSportsHomeKeepItemBackground;
    final /* synthetic */ int $width;
    int label;

    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J;\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"com/heytap/sports/home/compose/SportsHomeCommonKt$getSportsHomeKeepItemBackground$1$a", "Lcom/oplus/aiunit/vision/gtn;", "Landroid/graphics/Bitmap;", "Ljava/security/MessageDigest;", "messageDigest", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/security/MessageDigest;)V", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/d0h;", "resource", "", "outWidth", "outHeight", "b", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/d0h;II)Lcom/oplus/aiunit/vision/d0h;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements gtn<Bitmap> {
        public final /* synthetic */ String b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;

        public a(String str, int i, int i2, int i3) {
            this.b = str;
            this.c = i;
            this.d = i2;
            this.e = i3;
        }

        @Override // com.oplus.aiunit.vision.nka
        public void a(MessageDigest messageDigest) {
            Intrinsics.checkNotNullParameter(messageDigest, "messageDigest");
            String str = "SportsHomeKeepItemBackground" + this.b;
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            byte[] bytes = str.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            messageDigest.update(bytes);
        }

        @Override // com.oplus.aiunit.vision.gtn
        public d0h<Bitmap> b(Context context, d0h<Bitmap> resource, int outWidth, int outHeight) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(resource, "resource");
            Bitmap bitmap = resource.get();
            Intrinsics.checkNotNullExpressionValue(bitmap, "get(...)");
            Bitmap bitmap2 = bitmap;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.c, this.d, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            float width = (this.c * 1.0f) / bitmap2.getWidth();
            float height = (this.d * 1.0f) / bitmap2.getHeight();
            Matrix matrix = new Matrix();
            if (width >= height) {
                matrix.postScale(width, width);
                matrix.postTranslate(0.0f, (this.d - (bitmap2.getHeight() * width)) / 2);
            } else {
                matrix.postScale(height, height);
                matrix.postTranslate((this.c - (bitmap2.getWidth() * height)) / 2, 0.0f);
            }
            canvas.drawBitmap(bitmap2, matrix, null);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setShader(new LinearGradient(0.0f, r5 - this.e, 0.0f, this.d, 0, Integer.MIN_VALUE, Shader.TileMode.REPEAT));
            canvas.drawRect(0.0f, r5 - this.e, this.c, this.d, paint);
            f2b.o("SportsHomeCommon", "SportsHomeKeepItemBackground transform(" + this.c + Consistents.CONTACT_DOS + this.d + ") key=" + this.b + " transform:" + Intrinsics.areEqual(bitmap2, bitmapCreateBitmap));
            if (Intrinsics.areEqual(bitmap2, bitmapCreateBitmap)) {
                return resource;
            }
            en1 en1VarC = en1.c(bitmapCreateBitmap, com.bumptech.glide.a.c(context).f());
            Intrinsics.checkNotNull(en1VarC);
            return en1VarC;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportsHomeCommonKt$getSportsHomeKeepItemBackground$1(String str, int i, int i2, Context context, MutableState<Bitmap> mutableState, int i3, Continuation<? super SportsHomeCommonKt$getSportsHomeKeepItemBackground$1> continuation) {
        super(2, continuation);
        this.$imgUrl = str;
        this.$width = i;
        this.$height = i2;
        this.$context = context;
        this.$this_getSportsHomeKeepItemBackground = mutableState;
        this.$maskHeight = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportsHomeCommonKt$getSportsHomeKeepItemBackground$1(this.$imgUrl, this.$width, this.$height, this.$context, this.$this_getSportsHomeKeepItemBackground, this.$maskHeight, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strG;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String str = this.$imgUrl;
        if (str == null || str.length() == 0) {
            strG = "";
        } else {
            strG = o6b.g(this.$imgUrl + this.$width + this.$height);
            Intrinsics.checkNotNullExpressionValue(strG, "strToMD5(...)");
        }
        f2b.o("SportsHomeCommon", "SportsHomeKeepItemBackground (" + this.$width + Consistents.CONTACT_DOS + this.$height + ") key=" + strG);
        m3a.c(this.$context, this.$imgUrl, 5000, new a(strG, this.$width, this.$height, this.$maskHeight), sp3.d(this.$this_getSportsHomeKeepItemBackground));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportsHomeCommonKt$getSportsHomeKeepItemBackground$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
