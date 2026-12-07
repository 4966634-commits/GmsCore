package com.heytap.health.watchface.business.creation.category.template.preview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.net.Uri;
import android.util.Size;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateVideoMattingMaskNormalizer;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "coverUri", "maskUri", "", "", "subjectBbox", "f", "(Landroid/content/Context;Landroid/net/Uri;Landroid/net/Uri;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "values", "Landroid/graphics/Rect;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/util/List;)Landroid/graphics/Rect;", "uri", "Landroid/util/Size;", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/content/Context;Landroid/net/Uri;)Landroid/util/Size;", "Landroid/graphics/Bitmap;", "e", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/graphics/Bitmap;", "bitmap", "", "g", "(Landroid/content/Context;Landroid/net/Uri;Landroid/graphics/Bitmap;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateVideoMattingMaskNormalizer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVideoMattingMaskNormalizer.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateVideoMattingMaskNormalizer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,97:1\n1#2:98\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateVideoMattingMaskNormalizer {

    @NotNull
    public static final TemplateVideoMattingMaskNormalizer a = new TemplateVideoMattingMaskNormalizer();

    public final Bitmap e(Context context, Uri uri) throws FileNotFoundException {
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream == null) {
            return null;
        }
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
            CloseableKt.closeFinally(inputStreamOpenInputStream, null);
            return bitmapDecodeStream;
        } finally {
        }
    }

    @Nullable
    public final Object f(@NotNull Context context, @NotNull Uri uri, @NotNull Uri uri2, @Nullable List<Integer> list, @NotNull Continuation<? super Uri> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TemplateVideoMattingMaskNormalizer$normalizeToCoverSize$2(context, uri, uri2, list, null), continuation);
    }

    public final void g(Context context, Uri uri, Bitmap bitmap) throws TemplateVideoMattingException, FileNotFoundException {
        String lowerCase;
        String path = uri.getPath();
        if (path != null && !StringsKt.isBlank(path)) {
            String scheme = uri.getScheme();
            if (scheme != null) {
                lowerCase = scheme.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (Intrinsics.areEqual(lowerCase, "file")) {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(path));
                try {
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    CloseableKt.closeFinally(fileOutputStream, null);
                    return;
                } finally {
                }
            }
        }
        OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri, "wt");
        if (outputStreamOpenOutputStream == null) {
            throw new TemplateVideoMattingException("无法回写 mask: " + uri, null, 2, null);
        }
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStreamOpenOutputStream);
            CloseableKt.closeFinally(outputStreamOpenOutputStream, null);
        } finally {
        }
    }

    public final Size h(Context context, Uri uri) throws TemplateVideoMattingException, FileNotFoundException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream != null) {
            try {
                BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                CloseableKt.closeFinally(inputStreamOpenInputStream, null);
            } finally {
            }
        }
        if (options.outWidth > 0 && options.outHeight > 0) {
            return new Size(options.outWidth, options.outHeight);
        }
        throw new TemplateVideoMattingException("无法读取封面尺寸: " + uri, null, 2, null);
    }

    public final Rect i(List<Integer> values) {
        if (values.size() < 4) {
            return null;
        }
        return new Rect(values.get(0).intValue(), values.get(1).intValue(), values.get(2).intValue(), values.get(3).intValue());
    }
}
