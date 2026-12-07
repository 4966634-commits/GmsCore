package com.oplus.aiunit.vision;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.PickVisualMediaRequestKt;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.gallery.openapi.OpenApiConstants;
import java.io.File;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.UStringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\nJ'\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/c4n;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "", "f", "(Landroid/content/Context;Landroid/net/Uri;)Z", "c", "d", "e", "Ljava/io/File;", "exportDir", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/content/Context;Landroid/net/Uri;Ljava/io/File;)Landroid/net/Uri;", "Landroidx/activity/result/PickVisualMediaRequest;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Landroidx/activity/result/PickVisualMediaRequest;", "b", "j", "(Landroid/content/Context;)Z", "", "maxCount", "Landroid/content/Intent;", "g", "(Landroid/content/Context;I)Landroid/content/Intent;", "data", "", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/content/Intent;)Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateVisualMediaHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVisualMediaHelper.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/TemplateVisualMediaHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,128:1\n1#2:129\n*E\n"})
/* loaded from: classes2.dex */
public final class c4n {

    @NotNull
    public static final c4n a = new c4n();

    @NotNull
    public final PickVisualMediaRequest a() {
        return PickVisualMediaRequestKt.PickVisualMediaRequest$default(ActivityResultContracts.PickVisualMedia.ImageAndVideo.INSTANCE, 0, false, null, 14, null);
    }

    @NotNull
    public final PickVisualMediaRequest b() {
        return PickVisualMediaRequestKt.PickVisualMediaRequest$default(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE, 0, false, null, 14, null);
    }

    public final boolean c(@NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String type = context.getContentResolver().getType(uri);
        if (type != null && StringsKt.contains((CharSequence) type, (CharSequence) "gif", true)) {
            return true;
        }
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.endsWith(string, ".gif", true);
    }

    public final boolean d(@NotNull Context context, @NotNull Uri uri) {
        Object objM4889constructorimpl;
        String strN;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            Result.Companion companion = Result.INSTANCE;
            strN = lp7.n(context, uri);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (strN == null) {
            return false;
        }
        objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(ixa.a.e(strN).a()));
        Boolean bool = Boolean.FALSE;
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = bool;
        }
        return ((Boolean) objM4889constructorimpl).booleanValue();
    }

    public final boolean e(@NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return f(context, uri) || d(context, uri);
    }

    public final boolean f(@NotNull Context context, @NotNull Uri uri) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String type = context.getContentResolver().getType(uri);
        if (type != null && StringsKt.startsWith$default(type, "video/", false, 2, (Object) null)) {
            return true;
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment != null) {
            lowerCase = lastPathSegment.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase == null) {
            lowerCase = "";
        }
        return StringsKt.endsWith$default(lowerCase, ".mp4", false, 2, (Object) null) || StringsKt.endsWith$default(lowerCase, ".mov", false, 2, (Object) null) || StringsKt.endsWith$default(lowerCase, ".mkv", false, 2, (Object) null) || StringsKt.endsWith$default(lowerCase, ".3gp", false, 2, (Object) null) || StringsKt.endsWith$default(lowerCase, ".webm", false, 2, (Object) null);
    }

    @NotNull
    public final Intent g(@NotNull Context context, int maxCount) {
        Intrinsics.checkNotNullParameter(context, "context");
        hnp.a("TemplateVisualMediaHelper", "oppoMultiPickIntent maxCount=" + maxCount);
        String str = (xim.D() && xim.w(context)) ? OpenApiConstants.GALLERY_PACKAGE_NAME_ONEPLUS : OpenApiConstants.GALLERY_PACKAGE_NAME;
        Intent intent = new Intent("android.intent.action.PICK");
        intent.setType("*/*");
        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        if (maxCount > 0) {
            intent.putExtra("max-count-limit", maxCount);
        }
        intent.setPackage(str);
        return intent;
    }

    @NotNull
    public final List<Uri> h(@Nullable Intent data) {
        if (data == null) {
            return CollectionsKt.emptyList();
        }
        ClipData clipData = data.getClipData();
        if (clipData == null || clipData.getItemCount() <= 0) {
            Uri data2 = data.getData();
            return data2 != null ? CollectionsKt.listOf(data2) : CollectionsKt.emptyList();
        }
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        int itemCount = clipData.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            Uri uri = clipData.getItemAt(i).getUri();
            if (uri != null) {
                listCreateListBuilder.add(uri);
            }
        }
        return CollectionsKt.build(listCreateListBuilder);
    }

    @Nullable
    public final Uri i(@NotNull Context context, @NotNull Uri uri, @NotNull File exportDir) {
        String strN;
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(exportDir, "exportDir");
        if (f(context, uri)) {
            return uri;
        }
        if (!d(context, uri) || (strN = lp7.n(context, uri)) == null) {
            return null;
        }
        exportDir.mkdirs();
        File file = new File(exportDir, "livephoto_trim_src_" + UStringsKt.m6201toStringV7xB4Y4(UInt.m4984constructorimpl(uri.hashCode()), 16) + ".mp4");
        if (file.exists() && file.length() > 0) {
            return Uri.fromFile(file);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ixa.a.e(strN));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        b5d b5dVar = (b5d) objM4889constructorimpl;
        if (b5dVar == null) {
            return null;
        }
        ixa ixaVar = ixa.a;
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        if (!ixaVar.d(b5dVar, absolutePath) || !file.exists() || file.length() <= 0) {
            return null;
        }
        hnp.a("TemplateVisualMediaHelper", "resolveTrimSourceUri livephoto exported path=" + file.getAbsolutePath());
        return Uri.fromFile(file);
    }

    public final boolean j(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return xim.F();
    }
}
