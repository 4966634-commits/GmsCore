package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.file.model.Constant;
import com.heytap.health.watch.watchface.business.legacy.creation.album.bean.FrontBgStatus;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams;
import com.oplus.aiunit.vision.TemplateDepthExportPaths;
import com.oplus.aiunit.vision.erm;
import com.oplus.aiunit.vision.fom;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ic4;
import com.oplus.aiunit.vision.jc4;
import com.oplus.aiunit.vision.ln1;
import com.oplus.aiunit.vision.otm;
import com.oplus.aiunit.vision.q1n;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.UInt;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.UStringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001:\u00015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0016\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ3\u0010\u001e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u0004\u0018\u00010#*\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b$\u0010%JX\u0010*\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010(\u001a\u00020\r2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b,\u0010\u000fJI\u00103\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010.\u001a\u00020-2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010/\u001a\u00020\u00142\u0006\u00100\u001a\u00020\u00142\u0006\u00101\u001a\u00020\u00102\b\b\u0002\u00102\u001a\u00020\r¢\u0006\u0004\b3\u00104¨\u00066"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateImageSaveRebaker;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "outputDirPath", "e", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "path", "", "g", "(Ljava/lang/String;)Z", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateImageSaveRebaker$a;", "meta", "d", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateImageSaveRebaker$a;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "", "slotIndex", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;I)Ljava/lang/String;", "Ljava/io/File;", "dir", "f", "(Ljava/io/File;)Ljava/lang/String;", Constant.SOURCE_PATH, "layer", "j", "(Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/io/File;Ljava/lang/String;)Ljava/io/File;", "Lcom/oplus/aiunit/vision/ic4;", "Lcom/oplus/aiunit/vision/ic4$c;", "n", "(Lcom/oplus/aiunit/vision/ic4;)Lcom/oplus/aiunit/vision/ic4$c;", "screenW", "screenH", "isMultiImage", "templateRootDirPath", CmcdData.STREAM_TYPE_LIVE, "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IIILjava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/oplus/aiunit/vision/fpm;", "exportPaths", "slotW", "slotH", "editorMeta", "persistFgPath", "k", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/fpm;Ljava/lang/String;IILcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateImageSaveRebaker$a;Z)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateImageSaveRebaker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateImageSaveRebaker.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateImageSaveRebaker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,777:1\n1#2:778\n17123#3,14:779\n*S KotlinDebug\n*F\n+ 1 TemplateImageSaveRebaker.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateImageSaveRebaker\n*L\n680#1:779,14\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateImageSaveRebaker {

    @NotNull
    public static final TemplateImageSaveRebaker a = new TemplateImageSaveRebaker();

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0001\u0014Bs\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0012\u0010\u0013J~\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0019R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b&\u0010)\u001a\u0004\b+\u0010\u0019R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b!\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b-\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010#\u001a\u0004\b(\u0010\u0017R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b$\u0010.¨\u00062"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateImageSaveRebaker$a;", "", "", "dofEnabled", "cutoutEnabled", "", "bgColorHex", "Lcom/oplus/aiunit/vision/ic4;", "cropRegion", "", "previewViewWidth", "previewViewHeight", "Landroid/graphics/Bitmap;", "dofBitmap", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;", "strokeParams", "borderDofBitmapPath", "borderDofBitmap", "<init>", "(ZZLjava/lang/String;Lcom/oplus/aiunit/vision/ic4;IILandroid/graphics/Bitmap;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;Ljava/lang/String;Landroid/graphics/Bitmap;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZZLjava/lang/String;Lcom/oplus/aiunit/vision/ic4;IILandroid/graphics/Bitmap;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;Ljava/lang/String;Landroid/graphics/Bitmap;)Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateImageSaveRebaker$a;", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Z", "b", "g", "c", "Ljava/lang/String;", "d", "Lcom/oplus/aiunit/vision/ic4;", "f", "()Lcom/oplus/aiunit/vision/ic4;", "e", "I", "k", "j", "Landroid/graphics/Bitmap;", CmcdData.STREAMING_FORMAT_HLS, "()Landroid/graphics/Bitmap;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;", CmcdData.STREAM_TYPE_LIVE, "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateImageSaveRebaker$a, reason: from toString */
    public static final /* data */ class StaticSlotEditorMeta {

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        public static final int l = 8;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean dofEnabled;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean cutoutEnabled;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final String bgColorHex;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        public final ic4 cropRegion;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int previewViewWidth;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final int previewViewHeight;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap dofBitmap;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final TemplateStrokeParams strokeParams;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        @Nullable
        public final String borderDofBitmapPath;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap borderDofBitmap;

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateImageSaveRebaker$a$a;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateImageSaveRebaker$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateImageSaveRebaker$a;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateImageSaveRebaker$a$a, reason: collision with other inner class name and from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final StaticSlotEditorMeta a(@NotNull TemplateImageItem item) {
                Intrinsics.checkNotNullParameter(item, "item");
                return new StaticSlotEditorMeta(item.getDofEnabled(), item.getCutoutEnabled(), item.getBgColor(), item.readPersistedCropRegion(), item.getContentViewWidth(), item.getContentViewHeight(), item.getDofBitmap(), item.getStrokeParams(), item.getBorderDofBitmapPath(), item.getBorderDofBitmap());
            }

            public Companion() {
            }
        }

        public StaticSlotEditorMeta(boolean z, boolean z2, @Nullable String str, @Nullable ic4 ic4Var, int i, int i2, @Nullable Bitmap bitmap, @NotNull TemplateStrokeParams strokeParams, @Nullable String str2, @Nullable Bitmap bitmap2) {
            Intrinsics.checkNotNullParameter(strokeParams, "strokeParams");
            this.dofEnabled = z;
            this.cutoutEnabled = z2;
            this.bgColorHex = str;
            this.cropRegion = ic4Var;
            this.previewViewWidth = i;
            this.previewViewHeight = i2;
            this.dofBitmap = bitmap;
            this.strokeParams = strokeParams;
            this.borderDofBitmapPath = str2;
            this.borderDofBitmap = bitmap2;
        }

        public static /* synthetic */ StaticSlotEditorMeta b(StaticSlotEditorMeta staticSlotEditorMeta, boolean z, boolean z2, String str, ic4 ic4Var, int i, int i2, Bitmap bitmap, TemplateStrokeParams templateStrokeParams, String str2, Bitmap bitmap2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                z = staticSlotEditorMeta.dofEnabled;
            }
            if ((i3 & 2) != 0) {
                z2 = staticSlotEditorMeta.cutoutEnabled;
            }
            if ((i3 & 4) != 0) {
                str = staticSlotEditorMeta.bgColorHex;
            }
            if ((i3 & 8) != 0) {
                ic4Var = staticSlotEditorMeta.cropRegion;
            }
            if ((i3 & 16) != 0) {
                i = staticSlotEditorMeta.previewViewWidth;
            }
            if ((i3 & 32) != 0) {
                i2 = staticSlotEditorMeta.previewViewHeight;
            }
            if ((i3 & 64) != 0) {
                bitmap = staticSlotEditorMeta.dofBitmap;
            }
            if ((i3 & 128) != 0) {
                templateStrokeParams = staticSlotEditorMeta.strokeParams;
            }
            if ((i3 & 256) != 0) {
                str2 = staticSlotEditorMeta.borderDofBitmapPath;
            }
            if ((i3 & 512) != 0) {
                bitmap2 = staticSlotEditorMeta.borderDofBitmap;
            }
            String str3 = str2;
            Bitmap bitmap3 = bitmap2;
            Bitmap bitmap4 = bitmap;
            TemplateStrokeParams templateStrokeParams2 = templateStrokeParams;
            int i4 = i;
            int i5 = i2;
            return staticSlotEditorMeta.a(z, z2, str, ic4Var, i4, i5, bitmap4, templateStrokeParams2, str3, bitmap3);
        }

        @NotNull
        public final StaticSlotEditorMeta a(boolean dofEnabled, boolean cutoutEnabled, @Nullable String bgColorHex, @Nullable ic4 cropRegion, int previewViewWidth, int previewViewHeight, @Nullable Bitmap dofBitmap, @NotNull TemplateStrokeParams strokeParams, @Nullable String borderDofBitmapPath, @Nullable Bitmap borderDofBitmap) {
            Intrinsics.checkNotNullParameter(strokeParams, "strokeParams");
            return new StaticSlotEditorMeta(dofEnabled, cutoutEnabled, bgColorHex, cropRegion, previewViewWidth, previewViewHeight, dofBitmap, strokeParams, borderDofBitmapPath, borderDofBitmap);
        }

        @Nullable
        /* renamed from: c, reason: from getter */
        public final String getBgColorHex() {
            return this.bgColorHex;
        }

        @Nullable
        /* renamed from: d, reason: from getter */
        public final Bitmap getBorderDofBitmap() {
            return this.borderDofBitmap;
        }

        @Nullable
        /* renamed from: e, reason: from getter */
        public final String getBorderDofBitmapPath() {
            return this.borderDofBitmapPath;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StaticSlotEditorMeta)) {
                return false;
            }
            StaticSlotEditorMeta staticSlotEditorMeta = (StaticSlotEditorMeta) other;
            return this.dofEnabled == staticSlotEditorMeta.dofEnabled && this.cutoutEnabled == staticSlotEditorMeta.cutoutEnabled && Intrinsics.areEqual(this.bgColorHex, staticSlotEditorMeta.bgColorHex) && Intrinsics.areEqual(this.cropRegion, staticSlotEditorMeta.cropRegion) && this.previewViewWidth == staticSlotEditorMeta.previewViewWidth && this.previewViewHeight == staticSlotEditorMeta.previewViewHeight && Intrinsics.areEqual(this.dofBitmap, staticSlotEditorMeta.dofBitmap) && Intrinsics.areEqual(this.strokeParams, staticSlotEditorMeta.strokeParams) && Intrinsics.areEqual(this.borderDofBitmapPath, staticSlotEditorMeta.borderDofBitmapPath) && Intrinsics.areEqual(this.borderDofBitmap, staticSlotEditorMeta.borderDofBitmap);
        }

        @Nullable
        /* renamed from: f, reason: from getter */
        public final ic4 getCropRegion() {
            return this.cropRegion;
        }

        /* renamed from: g, reason: from getter */
        public final boolean getCutoutEnabled() {
            return this.cutoutEnabled;
        }

        @Nullable
        /* renamed from: h, reason: from getter */
        public final Bitmap getDofBitmap() {
            return this.dofBitmap;
        }

        public int hashCode() {
            int iHashCode = ((Boolean.hashCode(this.dofEnabled) * 31) + Boolean.hashCode(this.cutoutEnabled)) * 31;
            String str = this.bgColorHex;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            ic4 ic4Var = this.cropRegion;
            int iHashCode3 = (((((iHashCode2 + (ic4Var == null ? 0 : ic4Var.hashCode())) * 31) + Integer.hashCode(this.previewViewWidth)) * 31) + Integer.hashCode(this.previewViewHeight)) * 31;
            Bitmap bitmap = this.dofBitmap;
            int iHashCode4 = (((iHashCode3 + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + this.strokeParams.hashCode()) * 31;
            String str2 = this.borderDofBitmapPath;
            int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Bitmap bitmap2 = this.borderDofBitmap;
            return iHashCode5 + (bitmap2 != null ? bitmap2.hashCode() : 0);
        }

        /* renamed from: i, reason: from getter */
        public final boolean getDofEnabled() {
            return this.dofEnabled;
        }

        /* renamed from: j, reason: from getter */
        public final int getPreviewViewHeight() {
            return this.previewViewHeight;
        }

        /* renamed from: k, reason: from getter */
        public final int getPreviewViewWidth() {
            return this.previewViewWidth;
        }

        @NotNull
        /* renamed from: l, reason: from getter */
        public final TemplateStrokeParams getStrokeParams() {
            return this.strokeParams;
        }

        @NotNull
        public String toString() {
            return "StaticSlotEditorMeta(dofEnabled=" + this.dofEnabled + ", cutoutEnabled=" + this.cutoutEnabled + ", bgColorHex=" + this.bgColorHex + ", cropRegion=" + this.cropRegion + ", previewViewWidth=" + this.previewViewWidth + ", previewViewHeight=" + this.previewViewHeight + ", dofBitmap=" + this.dofBitmap + ", strokeParams=" + this.strokeParams + ", borderDofBitmapPath=" + this.borderDofBitmapPath + ", borderDofBitmap=" + this.borderDofBitmap + ")";
        }
    }

    public final TemplateImageItem d(TemplateImageItem item, StaticSlotEditorMeta meta) {
        Triple<Float, Float, Float> tripleM;
        TemplateImageItem templateImageItemWithPersistedCropRegion;
        ic4.User userN = n(meta.getCropRegion());
        Integer numValueOf = Integer.valueOf(meta.getPreviewViewWidth());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : item.getContentViewWidth();
        Integer numValueOf2 = Integer.valueOf(meta.getPreviewViewHeight());
        if (numValueOf2.intValue() <= 0) {
            numValueOf2 = null;
        }
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : item.getContentViewHeight();
        Bitmap origin = item.getOrigin();
        if (userN == null || origin == null || iIntValue <= 0 || iIntValue2 <= 0) {
            tripleM = null;
        } else {
            erm ermVar = erm.a;
            tripleM = ermVar.m(iIntValue, iIntValue2, origin.getWidth(), origin.getHeight(), jc4.a(userN), iIntValue, iIntValue2, ermVar.t(item));
        }
        TemplateImageItem templateImageItem = (userN == null || (templateImageItemWithPersistedCropRegion = item.withPersistedCropRegion(userN)) == null) ? item : templateImageItemWithPersistedCropRegion;
        boolean dofEnabled = meta.getDofEnabled();
        boolean cutoutEnabled = meta.getCutoutEnabled();
        String bgColorHex = meta.getBgColorHex();
        if (bgColorHex == null) {
            bgColorHex = item.getBgColor();
        }
        String str = bgColorHex;
        float fFloatValue = tripleM != null ? tripleM.getFirst().floatValue() : item.getContentScale();
        float fFloatValue2 = tripleM != null ? tripleM.getSecond().floatValue() : item.getContentTranslateX();
        float fFloatValue3 = tripleM != null ? tripleM.getThird().floatValue() : item.getContentTranslateY();
        Integer numValueOf3 = Integer.valueOf(iIntValue);
        if (numValueOf3.intValue() <= 0) {
            numValueOf3 = null;
        }
        int iIntValue3 = numValueOf3 != null ? numValueOf3.intValue() : item.getContentViewWidth();
        Integer numValueOf4 = Integer.valueOf(iIntValue2);
        Integer num = numValueOf4.intValue() > 0 ? numValueOf4 : null;
        int iIntValue4 = num != null ? num.intValue() : item.getContentViewHeight();
        Bitmap dofBitmap = meta.getDofBitmap();
        if (dofBitmap == null) {
            dofBitmap = item.getDofBitmap();
        }
        Bitmap bitmap = dofBitmap;
        TemplateStrokeParams strokeParams = meta.getStrokeParams();
        String borderDofBitmapPath = meta.getBorderDofBitmapPath();
        if (borderDofBitmapPath == null) {
            borderDofBitmapPath = item.getBorderDofBitmapPath();
        }
        String str2 = borderDofBitmapPath;
        Bitmap borderDofBitmap = meta.getBorderDofBitmap();
        if (borderDofBitmap == null) {
            borderDofBitmap = item.getBorderDofBitmap();
        }
        return TemplateImageItem.copy$default(templateImageItem, null, null, null, null, null, null, null, null, null, null, null, null, null, meta.getDofEnabled() ? FrontBgStatus.SUPPORT_AND_DEFAULT_USE : item.getFgStatus(), 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, dofEnabled, false, false, null, false, false, cutoutEnabled, fFloatValue, fFloatValue2, fFloatValue3, iIntValue3, iIntValue4, str, null, null, false, null, null, 0L, bitmap, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, strokeParams, str2, null, null, borderDofBitmap, null, -268443649, -805339645, 2, null);
    }

    public final TemplateImageItem e(Context context, TemplateImageItem item, String outputDirPath) {
        TemplateImageItem templateImageItemCopy$default = TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -3, -1, 3, null);
        String bgShadeMask = templateImageItemCopy$default.getBgShadeMask();
        boolean z = bgShadeMask == null || StringsKt.isBlank(bgShadeMask);
        boolean z2 = !z;
        String bgPath = null;
        if (z) {
            String bgPath2 = templateImageItemCopy$default.getBgPath();
            if (bgPath2 != null && !a.g(bgPath2)) {
                bgPath = bgPath2;
            }
        } else {
            Integer numValueOf = templateImageItemCopy$default.getBgShadeNotTint() ? Integer.valueOf(fom.a.i(templateImageItemCopy$default)) : otm.a.c(templateImageItemCopy$default.getBgColor());
            if (numValueOf != null) {
                bgPath = fom.d(fom.a, templateImageItemCopy$default, numValueOf.intValue(), outputDirPath, null, null, null, null, 120, null);
            }
        }
        if ((bgPath == null || StringsKt.isBlank(bgPath)) && !z) {
            hnp.g("TemplateImageSaveRebaker", "finalizeVideoFrameMaskWithoutThumbnail keep previous bgPath widgetId=" + item.getWidgetId());
        }
        TemplateImageItem templateImageItemP = erm.a.p(templateImageItemCopy$default, templateImageItemCopy$default.getWidthPx(), templateImageItemCopy$default.getHeightPx(), context);
        String widgetId = item.getWidgetId();
        boolean z3 = bgPath != null;
        hnp.d("TemplateImageSaveRebaker", "finalizeVideoFrameMaskWithoutThumbnail widgetId=" + widgetId + " shade=" + z2 + " bg=" + z3 + " tw=" + templateImageItemP.getTextureWindowVisibleW() + "x" + templateImageItemP.getTextureWindowVisibleH());
        if (bgPath == null) {
            bgPath = item.getBgPath();
        }
        return TemplateImageItem.copy$default(templateImageItemP, bgPath, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, System.currentTimeMillis(), null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -2, -16385, 3, null);
    }

    public final String f(File dir) {
        File file;
        String absolutePath;
        File[] fileArrListFiles = dir.listFiles();
        if (fileArrListFiles != null) {
            if (fileArrListFiles.length == 0) {
                file = null;
            } else {
                file = fileArrListFiles[0];
                int lastIndex = ArraysKt.getLastIndex(fileArrListFiles);
                if (lastIndex != 0) {
                    String name = file.getName();
                    int i = 1;
                    if (1 <= lastIndex) {
                        while (true) {
                            File file2 = fileArrListFiles[i];
                            String name2 = file2.getName();
                            if (name.compareTo(name2) > 0) {
                                file = file2;
                                name = name2;
                            }
                            if (i == lastIndex) {
                                break;
                            }
                            i++;
                        }
                    }
                }
            }
            if (file != null && (absolutePath = file.getAbsolutePath()) != null && new File(absolutePath).exists()) {
                return absolutePath;
            }
        }
        return null;
    }

    public final boolean g(String path) {
        if (StringsKt.isBlank(path)) {
            return false;
        }
        String name = new File(path).getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return StringsKt.startsWith$default(name, "save_fg_", false, 2, (Object) null);
    }

    public final boolean h(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String lowerCase = StringsKt.substringAfterLast$default(StringsKt.substringAfterLast$default(path, '/', (String) null, 2, (Object) null), AbstractJsonLexerKt.STRING_ESC, (String) null, 2, (Object) null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.endsWith$default(lowerCase, ".mp4", false, 2, (Object) null) || StringsKt.endsWith$default(lowerCase, ".webm", false, 2, (Object) null) || StringsKt.endsWith$default(lowerCase, ".mkv", false, 2, (Object) null);
    }

    public final File i(TemplateImageItem item, File dir, String layer) {
        String string;
        if (item.isVideoSlot()) {
            StringBuilder sb = new StringBuilder();
            String widgetId = item.getWidgetId();
            if (widgetId == null) {
                widgetId = "";
            }
            sb.append(widgetId);
            sb.append("#video#");
            String sourceUri = item.getSourceUri();
            sb.append(sourceUri != null ? sourceUri : "");
            string = sb.toString();
        } else {
            StringBuilder sb2 = new StringBuilder();
            String widgetId2 = item.getWidgetId();
            if (widgetId2 == null) {
                widgetId2 = "";
            }
            sb2.append(widgetId2);
            sb2.append("#");
            String sourceUri2 = item.getSourceUri();
            sb2.append(sourceUri2 != null ? sourceUri2 : "");
            string = sb2.toString();
        }
        if (StringsKt.isBlank(string)) {
            string = "default_slot";
        }
        return new File(dir, "save_" + layer + "_" + UStringsKt.m6201toStringV7xB4Y4(UInt.m4984constructorimpl(string.hashCode()), 16) + ".png");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String j(String sourcePath, TemplateImageItem item, String outputDirPath, String layer) {
        File file;
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        Object objM4889constructorimpl2;
        Object objM4889constructorimpl3;
        String strM4889constructorimpl;
        FileOutputStream fileOutputStream;
        Object objM4889constructorimpl4;
        File file2 = new File(sourcePath);
        if (!file2.exists()) {
            return null;
        }
        if (outputDirPath != null) {
            if (StringsKt.isBlank(outputDirPath)) {
                outputDirPath = null;
            }
            if (outputDirPath != null) {
                File file3 = new File(outputDirPath);
                if (!file3.exists()) {
                    file3.mkdirs();
                }
                File fileI = i(item, file3, layer);
                if (StringsKt.equals(FilesKt.getExtension(file2), "png", true)) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        try {
                            file = fileI;
                            try {
                                objM4889constructorimpl = Result.m4889constructorimpl(FilesKt.copyTo$default(file2, fileI, true, 0, 4, null));
                            } catch (Throwable th) {
                                th = th;
                                Throwable th2 = th;
                                Result.Companion companion2 = Result.INSTANCE;
                                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th2));
                                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                                if (thM4892exceptionOrNullimpl != null) {
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            file = fileI;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        file = fileI;
                    }
                    thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                    if (thM4892exceptionOrNullimpl != null) {
                        return file.getAbsolutePath();
                    }
                    hnp.g("TemplateImageSaveRebaker", "persistExportFile copy png failed: " + thM4892exceptionOrNullimpl.getMessage());
                    return sourcePath;
                }
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM4889constructorimpl2 = Result.m4889constructorimpl(ln1.b(file2.getAbsolutePath()));
                } catch (Throwable th5) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th5));
                }
                if (Result.m4895isFailureimpl(objM4889constructorimpl2)) {
                    objM4889constructorimpl2 = null;
                }
                Bitmap bitmap = (Bitmap) objM4889constructorimpl2;
                if (bitmap == null) {
                    try {
                        objM4889constructorimpl3 = Result.m4889constructorimpl(BitmapFactory.decodeFile(file2.getAbsolutePath()));
                    } catch (Throwable th6) {
                        Result.Companion companion5 = Result.INSTANCE;
                        objM4889constructorimpl3 = Result.m4889constructorimpl(ResultKt.createFailure(th6));
                    }
                    if (Result.m4895isFailureimpl(objM4889constructorimpl3)) {
                        objM4889constructorimpl3 = null;
                    }
                    bitmap = (Bitmap) objM4889constructorimpl3;
                }
                if (bitmap != null) {
                    try {
                        fileOutputStream = new FileOutputStream(fileI);
                    } catch (Throwable th7) {
                        Result.Companion companion6 = Result.INSTANCE;
                        strM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th7));
                    }
                    try {
                        bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        CloseableKt.closeFinally(fileOutputStream, null);
                        strM4889constructorimpl = Result.m4889constructorimpl(fileI.getAbsolutePath());
                        Throwable thM4892exceptionOrNullimpl2 = Result.m4892exceptionOrNullimpl(strM4889constructorimpl);
                        if (thM4892exceptionOrNullimpl2 == null) {
                            sourcePath = strM4889constructorimpl;
                        } else {
                            hnp.g("TemplateImageSaveRebaker", "persistExportFile encode failed: " + thM4892exceptionOrNullimpl2.getMessage());
                        }
                        String str = sourcePath;
                        if (!bitmap.isRecycled()) {
                            bitmap.recycle();
                        }
                        return str;
                    } finally {
                    }
                } else {
                    try {
                        objM4889constructorimpl4 = Result.m4889constructorimpl(FilesKt.copyTo$default(file2, fileI, true, 0, 4, null));
                    } catch (Throwable th8) {
                        Result.Companion companion7 = Result.INSTANCE;
                        objM4889constructorimpl4 = Result.m4889constructorimpl(ResultKt.createFailure(th8));
                    }
                    Throwable thM4892exceptionOrNullimpl3 = Result.m4892exceptionOrNullimpl(objM4889constructorimpl4);
                    if (thM4892exceptionOrNullimpl3 == null) {
                        return fileI.getAbsolutePath();
                    }
                    hnp.g("TemplateImageSaveRebaker", "persistExportFile copy failed: " + thM4892exceptionOrNullimpl3.getMessage());
                }
            }
        }
        return sourcePath;
    }

    @NotNull
    public final TemplateImageItem k(@NotNull TemplateImageItem item, @NotNull TemplateDepthExportPaths exportPaths, @Nullable String outputDirPath, int slotW, int slotH, @NotNull StaticSlotEditorMeta editorMeta, boolean persistFgPath) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(exportPaths, "exportPaths");
        Intrinsics.checkNotNullParameter(editorMeta, "editorMeta");
        if (!persistFgPath) {
            return d(TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -3, -1, 3, null), editorMeta);
        }
        String fgPath = exportPaths.getFgPath();
        String strJ = fgPath != null ? a.j(fgPath, item, outputDirPath, "fg") : null;
        return d(TemplateImageItem.copy$default(item, null, strJ, null, null, null, null, null, null, null, null, null, null, null, strJ != null ? FrontBgStatus.SUPPORT_AND_DEFAULT_USE : item.getFgStatus(), 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -8195, -1, 3, null), editorMeta);
    }

    @Nullable
    public final Object l(@NotNull Context context, @NotNull TemplateImageItem templateImageItem, int i, int i2, int i3, @Nullable String str, boolean z, @Nullable String str2, @NotNull Continuation<? super TemplateImageItem> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TemplateImageSaveRebaker$rebakeItemAfterFrameMaskChange$2(templateImageItem, i2, i3, str, i, context, null), continuation);
    }

    public final String m(String outputDirPath, TemplateImageItem item, int slotIndex) {
        if (outputDirPath == null) {
            return null;
        }
        if (StringsKt.isBlank(outputDirPath)) {
            outputDirPath = null;
        }
        if (outputDirPath == null) {
            return null;
        }
        q1n q1nVar = q1n.a;
        return q1nVar.H(outputDirPath, q1nVar.C(item, slotIndex));
    }

    public final ic4.User n(ic4 ic4Var) {
        if (ic4Var instanceof ic4.User) {
            ic4.User user = (ic4.User) ic4Var;
            if (user.getVisibleWidth() > 0.0f && user.getVisibleHeight() > 0.0f && Math.abs(user.getVisibleWidth()) <= Float.MAX_VALUE && Math.abs(user.getVisibleHeight()) <= Float.MAX_VALUE && Math.abs(user.getPanX()) <= Float.MAX_VALUE && Math.abs(user.getPanY()) <= Float.MAX_VALUE) {
                return user;
            }
        }
        return null;
    }
}
