package com.heytap.health.watchface.business.creation.category.template.editor;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.watchface.business.creation.category.template.editor.LocalMediaResolver;
import com.heytap.health.watchface.business.creation.category.template.editor.io.VideoEditDraftIo;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotMediaType;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import com.oplus.aiunit.vision.bt6;
import com.oplus.aiunit.vision.in1;
import com.oplus.aiunit.vision.ln1;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.osh;
import com.oplus.aiunit.vision.q1a;
import com.oplus.aiunit.vision.tgj;
import com.oplus.aiunit.vision.yr6;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0018\b\u0007\u0018\u0000 D2\u00020\u0001:\u0002DAB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J0\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J#\u0010\u0019\u001a\u0004\u0018\u00010\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ;\u0010 \u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J%\u0010%\u001a\u0004\u0018\u00010\u00132\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010$\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010(\u001a\u0004\u0018\u00010\u00132\b\u0010'\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\"H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020-2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00132\u0006\u00100\u001a\u00020-H\u0002¢\u0006\u0004\b1\u00102J\u001f\u00104\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\"2\u0006\u00103\u001a\u00020\"H\u0002¢\u0006\u0004\b4\u00105J\u0019\u00106\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b6\u00107J\u001b\u00109\u001a\u0004\u0018\u00010\"2\b\u00108\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b9\u0010:J\u001f\u0010=\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020\"2\u0006\u0010<\u001a\u00020\"H\u0002¢\u0006\u0004\b=\u0010>J\u001f\u0010?\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\"H\u0002¢\u0006\u0004\b?\u0010,R\u001c\u0010C\u001a\n @*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006E"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/LocalMediaResolver;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/net/Uri;", "uri", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "templateItem", "Lcom/oplus/aiunit/vision/nsh;", "fileStore", "Lcom/heytap/health/watchface/business/creation/category/template/editor/LocalMediaResolver$b;", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/net/Uri;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/nsh;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "w", "()V", "sourceUri", "", "widgetId", "q", "(Landroid/net/Uri;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/nsh;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/editor/LocalMediaResolver$b;", CmcdData.STREAMING_FORMAT_SS, "cover", "o", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/nsh;)Ljava/lang/String;", "localPath", "Landroid/graphics/Bitmap;", "originBitmap", "", "userImageReplaced", "g", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;Z)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Ljava/io/File;", "file", TtmlNode.ATTR_TTS_ORIGIN, "v", "(Ljava/io/File;Landroid/graphics/Bitmap;)Ljava/lang/String;", "coverPath", "u", "(Ljava/lang/String;)Ljava/lang/String;", "destFile", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/net/Uri;Ljava/io/File;)V", "", "x", "(Landroid/net/Uri;)J", "bytes", CmcdData.STREAM_TYPE_LIVE, "(J)Ljava/lang/String;", "slotRoot", "n", "(Ljava/io/File;Ljava/io/File;)Z", "k", "(Landroid/net/Uri;)Ljava/io/File;", "pathOrUri", "y", "(Ljava/lang/String;)Ljava/io/File;", "src", "dest", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/io/File;Ljava/io/File;)V", "j", "kotlin.jvm.PlatformType", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "appContext", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocalMediaResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalMediaResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/LocalMediaResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,422:1\n1#2:423\n*E\n"})
/* loaded from: classes2.dex */
public final class LocalMediaResolver {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public final Context appContext;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/LocalMediaResolver$a;", "", "<init>", "()V", "", ResourcesUtil.ResourceType.RAW, "Landroid/net/Uri;", "b", "(Ljava/lang/String;)Landroid/net/Uri;", "TAG", "Ljava/lang/String;", "", "MAX_LONG_SIDE", "I", "JPEG_QUALITY", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.LocalMediaResolver$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Uri b(String raw) {
            String string = StringsKt.trim((CharSequence) raw).toString();
            String lowerCase = StringsKt.substringBefore(string, AbstractJsonLexerKt.COLON, "").toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, DataCollection.CONTENT) || Intrinsics.areEqual(lowerCase, "file")) {
                Uri uri = Uri.parse(string);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                return uri;
            }
            Uri uriFromFile = Uri.fromFile(new File(string));
            Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
            return uriFromFile;
        }

        public Companion() {
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ:\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001e\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/LocalMediaResolver$b;", "", "", "localPath", "", "isNewImage", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "imageItem", "mattingKey", "<init>", "(Ljava/lang/String;ZLcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;ZLcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/editor/LocalMediaResolver$b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLocalPath", "b", "Z", "e", "()Z", "c", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "d", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.LocalMediaResolver$b, reason: from toString */
    public static final /* data */ class LocalizeResult {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String localPath;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isNewImage;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final TemplateImageItem imageItem;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        public final String mattingKey;

        public LocalizeResult(@NotNull String localPath, boolean z, @NotNull TemplateImageItem imageItem, @Nullable String str) {
            Intrinsics.checkNotNullParameter(localPath, "localPath");
            Intrinsics.checkNotNullParameter(imageItem, "imageItem");
            this.localPath = localPath;
            this.isNewImage = z;
            this.imageItem = imageItem;
            this.mattingKey = str;
        }

        public static /* synthetic */ LocalizeResult b(LocalizeResult localizeResult, String str, boolean z, TemplateImageItem templateImageItem, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = localizeResult.localPath;
            }
            if ((i & 2) != 0) {
                z = localizeResult.isNewImage;
            }
            if ((i & 4) != 0) {
                templateImageItem = localizeResult.imageItem;
            }
            if ((i & 8) != 0) {
                str2 = localizeResult.mattingKey;
            }
            return localizeResult.a(str, z, templateImageItem, str2);
        }

        @NotNull
        public final LocalizeResult a(@NotNull String localPath, boolean isNewImage, @NotNull TemplateImageItem imageItem, @Nullable String mattingKey) {
            Intrinsics.checkNotNullParameter(localPath, "localPath");
            Intrinsics.checkNotNullParameter(imageItem, "imageItem");
            return new LocalizeResult(localPath, isNewImage, imageItem, mattingKey);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final TemplateImageItem getImageItem() {
            return this.imageItem;
        }

        @Nullable
        /* renamed from: d, reason: from getter */
        public final String getMattingKey() {
            return this.mattingKey;
        }

        /* renamed from: e, reason: from getter */
        public final boolean getIsNewImage() {
            return this.isNewImage;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LocalizeResult)) {
                return false;
            }
            LocalizeResult localizeResult = (LocalizeResult) other;
            return Intrinsics.areEqual(this.localPath, localizeResult.localPath) && this.isNewImage == localizeResult.isNewImage && Intrinsics.areEqual(this.imageItem, localizeResult.imageItem) && Intrinsics.areEqual(this.mattingKey, localizeResult.mattingKey);
        }

        public int hashCode() {
            int iHashCode = ((((this.localPath.hashCode() * 31) + Boolean.hashCode(this.isNewImage)) * 31) + this.imageItem.hashCode()) * 31;
            String str = this.mattingKey;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "LocalizeResult(localPath=" + this.localPath + ", isNewImage=" + this.isNewImage + ", imageItem=" + this.imageItem + ", mattingKey=" + this.mattingKey + ")";
        }
    }

    public LocalMediaResolver(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.appContext = context.getApplicationContext();
    }

    public static final Unit p(LocalMediaResolver localMediaResolver, File file, File dest) throws Throwable {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(dest, "dest");
        try {
            Result.Companion companion = Result.INSTANCE;
            localMediaResolver.i(file, dest);
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            return Unit.INSTANCE;
        }
        yr6.a.f("MediaEditPick", "localizeCover copy failed: " + thM4892exceptionOrNullimpl.getMessage());
        throw thM4892exceptionOrNullimpl;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (r3.equals("") != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit r(LocalMediaResolver localMediaResolver, String str, Uri uri, File file, File dest) throws Throwable {
        Object objM4889constructorimpl;
        Object obj;
        Intrinsics.checkNotNullParameter(dest, "dest");
        try {
            Result.Companion companion = Result.INSTANCE;
            int iHashCode = str.hashCode();
            if (iHashCode != 0) {
                if (iHashCode != 3143036) {
                    if (iHashCode == 951530617 && str.equals(DataCollection.CONTENT)) {
                        localMediaResolver.h(uri, dest);
                        obj = Unit.INSTANCE;
                    }
                } else if (str.equals("file")) {
                    if (file == null) {
                        throw new IllegalStateException("file uri path empty");
                    }
                    if (!file.exists()) {
                        throw new IllegalStateException(("source file not exists: " + file.getAbsolutePath()).toString());
                    }
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(dest);
                        try {
                            long jCopyTo$default = ByteStreamsKt.copyTo$default(fileInputStream, fileOutputStream, 0, 2, null);
                            CloseableKt.closeFinally(fileOutputStream, null);
                            Long lValueOf = Long.valueOf(jCopyTo$default);
                            CloseableKt.closeFinally(fileInputStream, null);
                            obj = lValueOf;
                        } finally {
                        }
                    } finally {
                    }
                }
                throw new IllegalStateException(("unsupported scheme: " + str).toString());
            }
            objM4889constructorimpl = Result.m4889constructorimpl(obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            return Unit.INSTANCE;
        }
        yr6.a.f("MediaEditPick", "localizeImage copy failed: " + thM4892exceptionOrNullimpl.getMessage());
        throw thM4892exceptionOrNullimpl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.String] */
    public static final Unit t(LocalMediaResolver localMediaResolver, File file, String str, Uri uri, File file2, File dest) throws Throwable {
        Object objM4889constructorimpl;
        ?? absolutePath;
        Intrinsics.checkNotNullParameter(dest, "dest");
        try {
            Result.Companion companion = Result.INSTANCE;
            if (file != null) {
                localMediaResolver.i(file, dest);
            } else {
                if (!Intrinsics.areEqual(str, DataCollection.CONTENT)) {
                    if (file2 != null && (absolutePath = file2.getAbsolutePath()) != 0) {
                        uri = absolutePath;
                    }
                    throw new IllegalStateException(("source file not exists: " + uri).toString());
                }
                localMediaResolver.j(uri, dest);
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            return Unit.INSTANCE;
        }
        yr6.a.f("MediaEditPick", "localizeVideo copy failed: " + thM4892exceptionOrNullimpl.getMessage());
        throw thM4892exceptionOrNullimpl;
    }

    public final TemplateImageItem g(TemplateImageItem templateItem, String widgetId, String localPath, Bitmap originBitmap, boolean userImageReplaced) {
        TemplateImageItem templateImageItem;
        if (templateItem == null || (templateImageItem = TemplateImageItem.copy$default(templateItem, null, null, null, null, null, null, null, null, originBitmap, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, localPath, null, false, null, localPath, userImageReplaced, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, TemplateSlotMediaType.IMAGE, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -213909761, -65537, 3, null)) == null) {
            templateImageItem = new TemplateImageItem(null, null, null, null, null, null, null, null, originBitmap, null, null, null, null, null, 0, 0, 0, 0, widgetId, null, null, null, localPath, null, false, null, localPath, userImageReplaced, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, TemplateSlotMediaType.IMAGE, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -205783297, -65537, 3, null);
        }
        return TemplateImageItem.validBitmap$default(templateImageItem, null, 1, null);
    }

    public final void h(Uri sourceUri, File destFile) throws IOException {
        long jX = x(sourceUri);
        Bitmap bitmapT = in1.t(sourceUri);
        if (bitmapT == null) {
            throw new IllegalStateException(("getBestSampleBitmap null: " + sourceUri).toString());
        }
        int width = bitmapT.getWidth();
        int height = bitmapT.getHeight();
        Bitmap.Config config = bitmapT.getConfig();
        ColorSpace colorSpace = bitmapT.getColorSpace();
        Bitmap bitmapS = in1.S(bitmapT, 1280);
        if (bitmapS == null) {
            bitmapS = bitmapT;
        }
        if (bitmapS != bitmapT && !bitmapT.isRecycled()) {
            bitmapT.recycle();
        }
        try {
            in1.I(bitmapS, destFile.getAbsolutePath());
            yr6.a.d("MediaEditPick", "content scale before=" + width + "x" + height + " srcSize=" + l(jX) + " decodedConfig=" + config + " decodedColorSpace=" + colorSpace + " readyConfig=" + bitmapS.getConfig() + " after=" + bitmapS.getWidth() + "x" + bitmapS.getHeight() + " destSize=" + l(destFile.length()));
        } finally {
            if (!bitmapS.isRecycled()) {
                bitmapS.recycle();
            }
        }
    }

    public final void i(File src, File dest) {
        if (!src.isFile() || src.length() <= 0) {
            throw new IllegalStateException(("source file not exists: " + src.getAbsolutePath()).toString());
        }
        if (Intrinsics.areEqual(src.getCanonicalFile(), dest.getCanonicalFile())) {
            return;
        }
        File parentFile = dest.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        if (dest.exists() && !dest.delete()) {
            yr6.a.f("MediaEditPick", "copyFile delete dest failed: " + dest.getAbsolutePath());
        }
        FilesKt.copyTo$default(src, dest, true, 0, 4, null);
        if (!dest.isFile() || dest.length() <= 0) {
            throw new IllegalStateException(("copy dest empty: " + dest.getAbsolutePath()).toString());
        }
        if (dest.setLastModified(src.lastModified())) {
            return;
        }
        yr6.a.f("MediaEditPick", "copyFile mtime failed dest=" + dest.getAbsolutePath());
    }

    public final void j(Uri sourceUri, File destFile) throws FileNotFoundException {
        InputStream inputStreamOpenInputStream = this.appContext.getContentResolver().openInputStream(sourceUri);
        if (inputStreamOpenInputStream == null) {
            throw new IllegalStateException(("openInputStream null: " + sourceUri).toString());
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(destFile);
            try {
                ByteStreamsKt.copyTo$default(inputStreamOpenInputStream, fileOutputStream, 0, 2, null);
                CloseableKt.closeFinally(fileOutputStream, null);
                CloseableKt.closeFinally(inputStreamOpenInputStream, null);
                if (!destFile.isFile() || destFile.length() <= 0) {
                    throw new IllegalStateException(("copy uri dest empty: " + destFile.getAbsolutePath()).toString());
                }
            } finally {
            }
        } finally {
        }
    }

    public final File k(Uri uri) {
        String lowerCase;
        String path;
        String scheme = uri.getScheme();
        if (scheme != null) {
            lowerCase = scheme.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase == null) {
            lowerCase = "";
        }
        if ((Intrinsics.areEqual(lowerCase, "file") || lowerCase.length() <= 0) && (path = uri.getPath()) != null) {
            return new File(path);
        }
        return null;
    }

    public final String l(long bytes) {
        if (bytes < 0) {
            return "-1";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%.2fM", Arrays.copyOf(new Object[]{Float.valueOf(bytes / 1048576.0f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Nullable
    public final Object m(@Nullable Uri uri, @Nullable TemplateImageItem templateImageItem, @NotNull nsh nshVar, @NotNull Continuation<? super LocalizeResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new LocalMediaResolver$invoke$2(nshVar, templateImageItem, uri, this, null), continuation);
    }

    public final boolean n(File file, File slotRoot) {
        Object objM4889constructorimpl;
        File parentFile;
        File canonicalFile;
        if (!file.isFile() || file.length() <= 0) {
            return false;
        }
        File file2 = new File(slotRoot, "edit");
        try {
            Result.Companion companion = Result.INSTANCE;
            parentFile = file.getParentFile();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (parentFile != null && (canonicalFile = parentFile.getCanonicalFile()) != null) {
            objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(Intrinsics.areEqual(canonicalFile, slotRoot.getCanonicalFile()) || Intrinsics.areEqual(canonicalFile, file2.getCanonicalFile())));
            Boolean bool = Boolean.FALSE;
            if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                objM4889constructorimpl = bool;
            }
            return ((Boolean) objM4889constructorimpl).booleanValue();
        }
        return false;
    }

    public final String o(String cover, nsh fileStore) {
        final File fileY = y(cover);
        if (fileY == null) {
            return cover;
        }
        if (n(fileY, fileStore.getRoot())) {
            yr6.a.d("MediaEditPick", "localizeCover skip, already in slot work dir: " + fileY.getAbsolutePath());
            return fileY.getAbsolutePath();
        }
        yr6 yr6Var = yr6.a;
        yr6Var.d("MediaEditPick", "localizeCover copy start. src=" + fileY.getAbsolutePath() + " destName=cover_frame.jpg");
        File fileB = osh.b(fileStore, "cover_frame.jpg", new Function1() { // from class: com.oplus.aiunit.vision.nya
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LocalMediaResolver.p(this.i, fileY, (File) obj);
            }
        });
        yr6Var.d("MediaEditPick", "localizeCover copy success dest=" + fileB.getAbsolutePath());
        return fileB.getAbsolutePath();
    }

    public final LocalizeResult q(final Uri sourceUri, TemplateImageItem templateItem, nsh fileStore, String widgetId) {
        final String lowerCase;
        String str;
        boolean userImageReplaced;
        TemplateImageItem templateImageItem;
        Bitmap bitmap;
        boolean userImageReplaced2;
        String str2;
        String str3;
        Bitmap bitmap2;
        TemplateImageItem templateImageItem2;
        File root = fileStore.getRoot();
        final File fileK = k(sourceUri);
        String str4 = AbstractJsonLexerKt.NULL;
        if (fileK != null && n(fileK, root)) {
            String absolutePath = fileK.getAbsolutePath();
            yr6 yr6Var = yr6.a;
            yr6Var.d("MediaEditPick", "localizeImage skip, already in slot work dir: " + absolutePath);
            Bitmap bitmapB = ln1.b(absolutePath);
            String strV = v(fileK, bitmapB);
            if (strV != null) {
                String str5 = StringsKt.take(strV, 16) + "...";
                if (str5 != null) {
                    str4 = str5;
                }
            }
            yr6Var.d("MediaEditPick", "localizeImage skip, already in slot work dir: " + absolutePath + " mattingKey=" + str4 + " origin=" + (bitmapB != null ? bitmapB.getWidth() : 0) + "x" + (bitmapB != null ? bitmapB.getHeight() : 0));
            Intrinsics.checkNotNull(absolutePath);
            if (templateItem != null) {
                userImageReplaced2 = templateItem.getUserImageReplaced();
                str3 = absolutePath;
                bitmap2 = bitmapB;
                templateImageItem2 = templateItem;
                str2 = widgetId;
            } else {
                userImageReplaced2 = false;
                str2 = widgetId;
                str3 = absolutePath;
                bitmap2 = bitmapB;
                templateImageItem2 = templateItem;
            }
            return new LocalizeResult(str3, false, g(templateImageItem2, str2, str3, bitmap2, userImageReplaced2), strV);
        }
        String scheme = sourceUri.getScheme();
        if (scheme != null) {
            lowerCase = scheme.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase == null) {
            lowerCase = "";
        }
        if (Intrinsics.areEqual(lowerCase, DataCollection.CONTENT)) {
            str = "template_src.jpg";
        } else {
            bt6 bt6Var = bt6.a;
            Context appContext = this.appContext;
            Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
            str = "template_src." + bt6Var.d(appContext, sourceUri);
        }
        yr6 yr6Var2 = yr6.a;
        yr6Var2.d("MediaEditPick", "localizeImage copy start. scheme=" + lowerCase + " src=" + sourceUri + " destName=" + str);
        File fileB = osh.b(fileStore, str, new Function1() { // from class: com.oplus.aiunit.vision.lya
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LocalMediaResolver.r(this.i, lowerCase, sourceUri, fileK, (File) obj);
            }
        });
        String absolutePath2 = fileB.getAbsolutePath();
        Bitmap bitmapB2 = ln1.b(absolutePath2);
        String strV2 = v(fileB, bitmapB2);
        if (strV2 != null) {
            String str6 = StringsKt.take(strV2, 16) + "...";
            if (str6 != null) {
                str4 = str6;
            }
        }
        yr6Var2.d("MediaEditPick", "localizeImage copy success dest=" + absolutePath2 + " mattingKey=" + str4 + " origin=" + (bitmapB2 != null ? bitmapB2.getWidth() : 0) + "x" + (bitmapB2 != null ? bitmapB2.getHeight() : 0));
        Intrinsics.checkNotNull(absolutePath2);
        if (templateItem != null) {
            userImageReplaced = templateItem.getUserImageReplaced();
            bitmap = bitmapB2;
            templateImageItem = templateItem;
        } else {
            userImageReplaced = true;
            templateImageItem = templateItem;
            bitmap = bitmapB2;
        }
        return new LocalizeResult(absolutePath2, true, g(templateImageItem, widgetId, absolutePath2, bitmap, userImageReplaced), strV2);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LocalizeResult s(final Uri sourceUri, TemplateImageItem templateItem, nsh fileStore, String widgetId) {
        final String lowerCase;
        String widgetId2;
        String absolutePath;
        boolean z;
        String str;
        String str2;
        String str3;
        TemplateImageItem templateImageItem;
        Function1 function1;
        int i;
        String str4;
        boolean z2;
        File root = fileStore.getRoot();
        final File fileK = k(sourceUri);
        final File fileB = tgj.a.b(fileK, root, widgetId);
        String scheme = sourceUri.getScheme();
        if (scheme != null) {
            lowerCase = scheme.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase == null) {
            lowerCase = "";
        }
        if (fileB != null && n(fileB, root)) {
            absolutePath = fileB.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            yr6.a.d("MediaEditPick", "localizeVideo skip, already in slot work dir: " + absolutePath);
            z = false;
        } else if (templateItem == null || (widgetId2 = templateItem.getWidgetId()) == null) {
            widgetId2 = "idx_no";
            String strL = VideoEditDraftIo.a.l(widgetId2);
            yr6 yr6Var = yr6.a;
            yr6Var.d("MediaEditPick", "localizeVideo copy start. scheme=" + lowerCase + " src=" + sourceUri + " destName=" + strL);
            absolutePath = osh.b(fileStore, strL, new Function1() { // from class: com.oplus.aiunit.vision.mya
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LocalMediaResolver.t(this.i, fileB, lowerCase, sourceUri, fileK, (File) obj);
                }
            }).getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            StringBuilder sb = new StringBuilder();
            sb.append("localizeVideo copy success dest=");
            sb.append(absolutePath);
            yr6Var.d("MediaEditPick", sb.toString());
            z = true;
        } else {
            if (StringsKt.isBlank(widgetId2)) {
                widgetId2 = null;
            }
            if (widgetId2 == null) {
            }
            String strL2 = VideoEditDraftIo.a.l(widgetId2);
            yr6 yr6Var2 = yr6.a;
            yr6Var2.d("MediaEditPick", "localizeVideo copy start. scheme=" + lowerCase + " src=" + sourceUri + " destName=" + strL2);
            absolutePath = osh.b(fileStore, strL2, new Function1() { // from class: com.oplus.aiunit.vision.mya
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LocalMediaResolver.t(this.i, fileB, lowerCase, sourceUri, fileK, (File) obj);
                }
            }).getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("localizeVideo copy success dest=");
            sb2.append(absolutePath);
            yr6Var2.d("MediaEditPick", sb2.toString());
            z = true;
        }
        String str5 = absolutePath;
        String strO = o(templateItem != null ? templateItem.getCover() : null, fileStore);
        String strU = u(strO);
        yr6 yr6Var3 = yr6.a;
        if (strU != null) {
            str = StringsKt.take(strU, 16) + "...";
            if (str == null) {
                str = AbstractJsonLexerKt.NULL;
            }
        }
        yr6Var3.d("MediaEditPick", "localizeVideo cover=" + strO + " mattingKey=" + str);
        if (templateItem != null) {
            str3 = str5;
            TemplateImageItem templateImageItemCopy$default = TemplateImageItem.copy$default(templateItem, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, str3, strO, false, null, str3, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -79692033, -1, 3, null);
            str2 = strO;
            if (templateImageItemCopy$default != null) {
                templateImageItem = templateImageItemCopy$default;
                function1 = null;
                i = 1;
                z2 = z;
                str4 = str3;
            }
            return new LocalizeResult(str4, z2, TemplateImageItem.validBitmap$default(templateImageItem, function1, i, function1), strU);
        }
        str2 = strO;
        str3 = str5;
        function1 = null;
        i = 1;
        String str6 = str3;
        boolean z3 = z;
        templateImageItem = new TemplateImageItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, widgetId, null, null, null, str6, str2, false, null, str6, z3, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, TemplateSlotMediaType.VIDEO, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -214171905, -65537, 3, null);
        str4 = str6;
        z2 = z3;
        return new LocalizeResult(str4, z2, TemplateImageItem.validBitmap$default(templateImageItem, function1, i, function1), strU);
    }

    public final String u(String coverPath) {
        Bitmap bitmapB;
        File fileY = y(coverPath);
        if (fileY == null || (bitmapB = ln1.b(fileY.getAbsolutePath())) == null) {
            return null;
        }
        try {
            return v(fileY, bitmapB);
        } finally {
            if (!bitmapB.isRecycled()) {
                bitmapB.recycle();
            }
        }
    }

    public final String v(File file, Bitmap origin) {
        if (file == null || !file.isFile() || origin == null) {
            return null;
        }
        q1a.Companion aVar = q1a.INSTANCE;
        return aVar.a(aVar.d(file), origin.getWidth(), origin.getHeight());
    }

    public final void w() {
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003a A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:3:0x0004, B:11:0x0027, B:13:0x002c, B:39:0x006c, B:22:0x003a, B:29:0x0058, B:37:0x0066, B:34:0x0060, B:35:0x0063, B:20:0x0036, B:21:0x0039, B:6:0x0015, B:18:0x0034, B:24:0x0046, B:32:0x005e), top: B:47:0x0004, inners: #1, #2, #3, #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long x(Uri uri) {
        Object objM4889constructorimpl;
        long jLongValue;
        try {
            Result.Companion companion = Result.INSTANCE;
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.appContext.getContentResolver().openAssetFileDescriptor(uri, "r");
            Long l = null;
            if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                try {
                    Long lValueOf = Long.valueOf(assetFileDescriptorOpenAssetFileDescriptor.getLength());
                    if (lValueOf.longValue() < 0) {
                        lValueOf = null;
                    }
                    CloseableKt.closeFinally(assetFileDescriptorOpenAssetFileDescriptor, null);
                    if (lValueOf != null) {
                        jLongValue = lValueOf.longValue();
                    } else {
                        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.appContext.getContentResolver().openFileDescriptor(uri, "r");
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            try {
                                Long lValueOf2 = Long.valueOf(parcelFileDescriptorOpenFileDescriptor.getStatSize());
                                if (lValueOf2.longValue() < 0) {
                                    lValueOf2 = null;
                                }
                                CloseableKt.closeFinally(parcelFileDescriptorOpenFileDescriptor, null);
                                l = lValueOf2;
                            } finally {
                            }
                        }
                        jLongValue = l != null ? l.longValue() : -1L;
                    }
                    objM4889constructorimpl = Result.m4889constructorimpl(Long.valueOf(jLongValue));
                } finally {
                }
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = -1L;
        }
        return ((Number) objM4889constructorimpl).longValue();
    }

    public final File y(String pathOrUri) {
        File fileK;
        if (pathOrUri == null || StringsKt.isBlank(pathOrUri) || (fileK = k(INSTANCE.b(pathOrUri))) == null || !fileK.isFile() || fileK.length() <= 0) {
            return null;
        }
        return fileK;
    }
}
