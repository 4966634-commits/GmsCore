package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.annotation.DrawableRes;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.drawable.DrawableKt;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a#\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\u000f\u001a\u00020\f*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010\u001aC\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001c\u0010\u001d\u001aC\u0010\u001f\u001a\u00020\u001b2\b\b\u0001\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u0015\u001a\u00020\u001e2\b\b\u0002\u0010\u0016\u001a\u00020\u001eH\u0007¢\u0006\u0004\b\u001f\u0010 \u001a\u000f\u0010!\u001a\u00020\u0019H\u0007¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Landroidx/compose/runtime/MutableState;", "Landroid/graphics/Bitmap;", "bitmap", "Lcom/oplus/aiunit/vision/syg;", "Landroid/graphics/drawable/Drawable;", "d", "(Landroidx/compose/runtime/MutableState;)Lcom/oplus/aiunit/vision/syg;", "Lkotlin/Function1;", "", "callback", "e", "(Lkotlin/jvm/functions/Function1;)Lcom/oplus/aiunit/vision/syg;", "Landroidx/compose/ui/Modifier;", "", "isFatMode", CmcdData.STREAMING_FORMAT_HLS, "(Landroidx/compose/ui/Modifier;Z)Landroidx/compose/ui/Modifier;", "Landroid/content/Context;", "context", "", "vectorRes", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "Landroid/graphics/Shader;", "gradient", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/graphics/ImageBitmap;", "c", "(Landroid/content/Context;IIILandroid/graphics/Shader;Landroidx/compose/ui/graphics/Color;)Landroidx/compose/ui/graphics/ImageBitmap;", "Landroidx/compose/ui/unit/Dp;", "j", "(IZLandroidx/compose/ui/graphics/Color;FFLandroidx/compose/runtime/Composer;II)Landroidx/compose/ui/graphics/ImageBitmap;", "g", "(Landroidx/compose/runtime/Composer;I)J", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposeHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeHelper.kt\ncom/heytap/sports/utils/ComposeHelperKt\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,187:1\n90#2,6:188\n90#2,6:204\n154#3:194\n77#4:195\n77#4:196\n77#4:210\n1#5:197\n1225#6,6:198\n1225#6,6:211\n1225#6,6:217\n*S KotlinDebug\n*F\n+ 1 ComposeHelper.kt\ncom/heytap/sports/utils/ComposeHelperKt\n*L\n108#1:188,6\n166#1:204,6\n137#1:194\n140#1:195\n141#1:196\n178#1:210\n146#1:198,6\n179#1:211,6\n82#1:217,6\n*E\n"})
/* loaded from: classes7.dex */
public final class sp3 {

    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"com/oplus/aiunit/vision/sp3$a", "Lcom/oplus/aiunit/vision/syg;", "Landroid/graphics/drawable/Drawable;", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "Lcom/oplus/aiunit/vision/ikm;", TypedValues.AttributesType.S_TARGET, "", "isFirstResource", "b", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;Lcom/oplus/aiunit/vision/ikm;Z)Z", "resource", "Lcom/bumptech/glide/load/DataSource;", "dataSource", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;Lcom/oplus/aiunit/vision/ikm;Lcom/bumptech/glide/load/DataSource;Z)Z", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements syg<Drawable> {
        public final /* synthetic */ Function1<Bitmap, Unit> i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super Bitmap, Unit> function1) {
            this.i = function1;
        }

        @Override // com.oplus.aiunit.vision.syg
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean e(Drawable resource, Object model, ikm<Drawable> target, DataSource dataSource, boolean isFirstResource) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            f2b.c("getLoadListener", "onResourceReady");
            this.i.invoke(DrawableKt.toBitmap$default(resource, 0, 0, null, 7, null));
            return true;
        }

        @Override // com.oplus.aiunit.vision.syg
        public boolean b(GlideException e, Object model, ikm<Drawable> target, boolean isFirstResource) {
            Intrinsics.checkNotNullParameter(target, "target");
            f2b.c("getLoadListener", "onLoadFailed");
            this.i.invoke(null);
            return false;
        }
    }

    @NotNull
    public static final ImageBitmap c(@NotNull Context context, @DrawableRes int i, int i2, int i3, @Nullable Shader shader, @Nullable Color color) {
        Drawable drawableMutate;
        Intrinsics.checkNotNullParameter(context, "context");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Drawable drawable = ContextCompat.getDrawable(context, i);
        if (drawable == null || (drawableMutate = drawable.mutate()) == null) {
            return AndroidImageBitmap_androidKt.asImageBitmap(bitmapCreateBitmap);
        }
        drawableMutate.setTintList(null);
        drawableMutate.setColorFilter(null);
        drawableMutate.setAlpha(255);
        drawableMutate.setBounds(0, 0, i2, i3);
        drawableMutate.draw(canvas);
        if (shader != null || color != null) {
            Paint paint = new Paint();
            if (shader != null) {
                paint.setShader(shader);
            }
            if (color != null) {
                paint.setColor(ColorKt.m2113toArgb8_81llA(color.m2069unboximpl()));
            }
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas.drawRect(0.0f, 0.0f, i2, i3, paint);
        }
        return AndroidImageBitmap_androidKt.asImageBitmap(bitmapCreateBitmap);
    }

    @NotNull
    public static final syg<Drawable> d(@NotNull final MutableState<Bitmap> bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return e(new Function1() { // from class: com.oplus.aiunit.vision.qp3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return sp3.f(bitmap, (Bitmap) obj);
            }
        });
    }

    @NotNull
    public static final syg<Drawable> e(@NotNull Function1<? super Bitmap, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new a(callback);
    }

    public static final Unit f(MutableState mutableState, Bitmap bitmap) {
        mutableState.setValue(bitmap);
        return Unit.INSTANCE;
    }

    @Composable
    public static final long g(@Nullable Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-807408264, i, -1, "com.heytap.sports.utils.recordCardBgColor (ComposeHelper.kt:176)");
        }
        Context context = (Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext());
        boolean zChanged = composer.changed(eq3.a(composer, 0));
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = Color.m2049boximpl(ColorKt.Color(ColorUtils.compositeColors(context.getColor(com.heytap.sports.R$color.sports_record_detail_card), zb2.a(context, com.support.appcompat.R$attr.couiColorBackgroundWithCard))));
            composer.updateRememberedValue(objRememberedValue);
        }
        long jM2069unboximpl = ((Color) objRememberedValue).m2069unboximpl();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return jM2069unboximpl;
    }

    @NotNull
    public static final Modifier h(@NotNull Modifier modifier, final boolean z) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return ComposedModifierKt.composed$default(modifier, null, new Function3() { // from class: com.oplus.aiunit.vision.rp3
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return sp3.i(z, (Modifier) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null);
    }

    @Composable
    public static final Modifier i(boolean z, Modifier composed, Composer composer, int i) {
        Modifier modifierM202backgroundbw27NRU$default;
        Intrinsics.checkNotNullParameter(composed, "$this$composed");
        composer.startReplaceGroup(-941068866);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-941068866, i, -1, "com.heytap.sports.utils.recordCircleBg.<anonymous> (ComposeHelper.kt:80)");
        }
        if (z) {
            composer.startReplaceGroup(-2131017120);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = Brush.Companion.m2010linearGradientmHitzGk$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294955606L)), Color.m2049boximpl(ColorKt.Color(4294936632L))}), 0L, 0L, 0, 14, (Object) null);
                composer.updateRememberedValue(objRememberedValue);
            }
            modifierM202backgroundbw27NRU$default = BackgroundKt.background$default(ClipKt.clip(composed, RoundedCornerShapeKt.getCircleShape()), (Brush) objRememberedValue, null, 0.0f, 6, null);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-2130759355);
            composer.endReplaceGroup();
            modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(composed, RoundedCornerShapeKt.getCircleShape()), ColorKt.Color(4280804712L), null, 2, null);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return modifierM202backgroundbw27NRU$default;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007f A[PHI: r8
  0x007f: PHI (r8v8 int) = (r8v6 int), (r8v9 int) binds: [B:32:0x007d, B:28:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fc  */
    @Composable
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ImageBitmap j(@DrawableRes int i, boolean z, @Nullable Color color, float f, float f2, @Nullable Composer composer, int i2, int i3) {
        int i4;
        boolean z2;
        boolean zChanged;
        Object objRememberedValue;
        LinearGradient linearGradient;
        boolean z3 = (i3 & 2) != 0 ? false : z;
        Color colorM2049boximpl = null;
        Color color2 = (i3 & 4) != 0 ? null : color;
        float fM4370constructorimpl = (i3 & 8) != 0 ? Dp.m4370constructorimpl(32) : f;
        float f3 = (i3 & 16) != 0 ? fM4370constructorimpl : f2;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1491277530, i2, -1, "com.heytap.sports.utils.rememberGradientBitmap (ComposeHelper.kt:138)");
        }
        Context context = (Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext());
        Density density = (Density) composer.consume(CompositionLocalsKt.getLocalDensity());
        int iMo299roundToPx0680j_4 = density.mo299roundToPx0680j_4(fM4370constructorimpl);
        int iMo299roundToPx0680j_42 = density.mo299roundToPx0680j_4(f3);
        Integer numValueOf = color2 != null ? Integer.valueOf(ColorKt.m2113toArgb8_81llA(color2.m2069unboximpl())) : null;
        if (((i2 & 14) ^ 6) > 4) {
            i4 = i;
            if (composer.changed(i4)) {
                z2 = true;
            }
            zChanged = z2 | composer.changed(iMo299roundToPx0680j_4) | composer.changed(iMo299roundToPx0680j_42) | ((((i2 & 112) ^ 48) <= 32 && composer.changed(z3)) || (i2 & 48) == 32) | composer.changed(numValueOf);
            objRememberedValue = composer.rememberedValue();
            if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                if (z3) {
                    linearGradient = null;
                } else {
                    float f4 = iMo299roundToPx0680j_4 / 2.0f;
                    linearGradient = new LinearGradient(f4, 0.0f, f4, iMo299roundToPx0680j_42, new int[]{Integer.MIN_VALUE, ViewCompat.MEASURED_STATE_MASK}, (float[]) null, Shader.TileMode.CLAMP);
                }
                if (!z3) {
                    colorM2049boximpl = Color.m2049boximpl(color2 != null ? color2.m2069unboximpl() : ColorKt.Color(4278190080L));
                }
                objRememberedValue = c(context, i4, iMo299roundToPx0680j_4, iMo299roundToPx0680j_42, linearGradient, colorM2049boximpl);
                composer.updateRememberedValue(objRememberedValue);
            }
            ImageBitmap imageBitmap = (ImageBitmap) objRememberedValue;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return imageBitmap;
        }
        i4 = i;
        if ((i2 & 6) != 4) {
            z2 = false;
        }
        zChanged = z2 | composer.changed(iMo299roundToPx0680j_4) | composer.changed(iMo299roundToPx0680j_42) | ((((i2 & 112) ^ 48) <= 32 && composer.changed(z3)) || (i2 & 48) == 32) | composer.changed(numValueOf);
        objRememberedValue = composer.rememberedValue();
        if (!zChanged) {
            if (z3) {
            }
            if (!z3) {
            }
            objRememberedValue = c(context, i4, iMo299roundToPx0680j_4, iMo299roundToPx0680j_42, linearGradient, colorM2049boximpl);
            composer.updateRememberedValue(objRememberedValue);
        }
        ImageBitmap imageBitmap2 = (ImageBitmap) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
        }
        return imageBitmap2;
    }
}
