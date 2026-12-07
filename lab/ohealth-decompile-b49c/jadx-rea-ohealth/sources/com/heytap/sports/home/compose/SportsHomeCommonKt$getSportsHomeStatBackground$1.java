package com.heytap.sports.home.compose;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sports.R$drawable;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.home.compose.SportsHomeCommonKt$getSportsHomeStatBackground$1", f = "SportsHomeCommon.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class SportsHomeCommonKt$getSportsHomeStatBackground$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $bgId;
    final /* synthetic */ Function1<Bitmap, Unit> $callback;
    final /* synthetic */ Context $context;
    final /* synthetic */ int $height;
    final /* synthetic */ int $width;
    int label;

    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J;\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"com/heytap/sports/home/compose/SportsHomeCommonKt$getSportsHomeStatBackground$1$a", "Lcom/oplus/aiunit/vision/gtn;", "Landroid/graphics/Bitmap;", "Ljava/security/MessageDigest;", "messageDigest", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/security/MessageDigest;)V", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/d0h;", "resource", "", "outWidth", "outHeight", "b", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/d0h;II)Lcom/oplus/aiunit/vision/d0h;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements gtn<Bitmap> {
        public final /* synthetic */ String b;
        public final /* synthetic */ int c;
        public final /* synthetic */ Canvas d;
        public final /* synthetic */ int e;
        public final /* synthetic */ Bitmap f;

        public a(String str, int i, Canvas canvas, int i2, Bitmap bitmap) {
            this.b = str;
            this.c = i;
            this.d = canvas;
            this.e = i2;
            this.f = bitmap;
        }

        @Override // com.oplus.aiunit.vision.nka
        public void a(MessageDigest messageDigest) {
            Intrinsics.checkNotNullParameter(messageDigest, "messageDigest");
            String str = "SportsHomeStatBackground" + this.b;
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
            float height = (this.c * 1.0f) / bitmap2.getHeight();
            Matrix matrix = new Matrix();
            matrix.setScale(height, height, 0.0f, 0.0f);
            this.d.drawBitmap(bitmap2, matrix, null);
            Drawable drawable = AppCompatResources.getDrawable(context, R$drawable.sports_normal_card_mask);
            if (drawable != null) {
                Canvas canvas = this.d;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                drawable.setBounds(0, 0, canvas2.getWidth(), canvas2.getHeight());
                drawable.draw(canvas2);
                canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, (Paint) null);
            }
            f2b.o("SportsHomeCommon", "SportsHomeStatBackground transform(" + this.e + Consistents.CONTACT_DOS + this.c + ") key=" + this.b + " transform:" + Intrinsics.areEqual(bitmap2, this.f));
            if (Intrinsics.areEqual(bitmap2, this.f)) {
                return resource;
            }
            en1 en1VarC = en1.c(this.f, com.bumptech.glide.a.c(context).f());
            Intrinsics.checkNotNull(en1VarC);
            return en1VarC;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SportsHomeCommonKt$getSportsHomeStatBackground$1(int i, int i2, int i3, Context context, Function1<? super Bitmap, Unit> function1, Continuation<? super SportsHomeCommonKt$getSportsHomeStatBackground$1> continuation) {
        super(2, continuation);
        this.$bgId = i;
        this.$width = i2;
        this.$height = i3;
        this.$context = context;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportsHomeCommonKt$getSportsHomeStatBackground$1(this.$bgId, this.$width, this.$height, this.$context, this.$callback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        int i = this.$bgId;
        int i2 = this.$width;
        int i3 = this.$height;
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(i2);
        sb.append(i3);
        String strG = o6b.g(sb.toString());
        Intrinsics.checkNotNullExpressionValue(strG, "strToMD5(...)");
        f2b.o("SportsHomeCommon", "SportsHomeStatBackground(" + this.$width + Consistents.CONTACT_DOS + this.$height + ") key=" + strG);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.$width, this.$height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        m3a.c(this.$context, Boxing.boxInt(this.$bgId), 5000, new a(strG, this.$height, new Canvas(bitmapCreateBitmap), this.$width, bitmapCreateBitmap), sp3.e(this.$callback));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportsHomeCommonKt$getSportsHomeStatBackground$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
