package com.heytap.health.watchface.business.creation.category.template.editor.io;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.health.watchface.business.creation.category.template.editor.io.VideoEditDraftIo;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.j3n;
import com.oplus.aiunit.vision.ln1;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.osh;
import com.oplus.aiunit.vision.s98;
import com.oplus.aiunit.vision.yr6;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002:BB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ1\u0010!\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\"J'\u0010&\u001a\u00020%2\u0006\u0010#\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00062\u0006\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010'J=\u0010,\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010)\u001a\u00020(2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010+\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010-J+\u0010.\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010+\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00100\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b0\u0010\u0016J%\u00103\u001a\u0004\u0018\u0001012\b\u00102\u001a\u0004\u0018\u0001012\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b3\u00104J\u0013\u00105\u001a\u00020\r*\u00020\u0006H\u0002¢\u0006\u0004\b5\u00106J\u001b\u00108\u001a\u0004\u0018\u00010\u00062\b\u00107\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b8\u00109J\u001f\u0010;\u001a\u00020\r2\u0006\u0010:\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b;\u0010<J!\u0010=\u001a\u00020\r2\b\u00107\u001a\u0004\u0018\u00010\t2\u0006\u0010+\u001a\u00020\u0006H\u0002¢\u0006\u0004\b=\u0010>J\u001f\u0010@\u001a\u00020\r2\u0006\u0010?\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b@\u0010<J\u001b\u0010A\u001a\u0004\u0018\u00010\t2\b\u00107\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\bA\u0010\u0019¨\u0006C"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/io/VideoEditDraftIo;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/nsh;", "fileStore", "Ljava/io/File;", "b", "(Lcom/oplus/aiunit/vision/nsh;)Ljava/io/File;", "", "c", "(Lcom/oplus/aiunit/vision/nsh;)Ljava/lang/String;", "path", "", "g", "(Lcom/oplus/aiunit/vision/nsh;Ljava/lang/String;)Z", "slotKey", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "u", "(Lcom/oplus/aiunit/vision/nsh;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", CmcdData.STREAMING_FORMAT_SS, "(Lcom/oplus/aiunit/vision/nsh;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "o", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;)Ljava/lang/String;", "", "Lcom/heytap/health/watchface/business/creation/category/template/editor/io/VideoEditDraftIo$a;", "e", "(Ljava/lang/String;)Ljava/util/List;", "artifact", "root", "dest", "v", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/io/VideoEditDraftIo$a;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/io/File;Ljava/io/File;)Ljava/io/File;", "src", "name", "", "d", "(Ljava/io/File;Ljava/io/File;Ljava/lang/String;)V", "Lcom/heytap/health/watchface/business/creation/category/template/editor/io/VideoEditDraftIo$DraftField;", DataCollection.FIELD, "artifacts", "editDir", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/editor/io/VideoEditDraftIo$DraftField;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/util/List;Ljava/io/File;)Ljava/lang/String;", "n", "(Ljava/lang/String;Ljava/io/File;Ljava/io/File;)Ljava/lang/String;", "q", "Landroid/graphics/Bitmap;", "existing", "k", "(Landroid/graphics/Bitmap;Ljava/lang/String;)Landroid/graphics/Bitmap;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/io/File;)Z", "pathOrUri", TtmlNode.TAG_P, "(Ljava/lang/String;)Ljava/io/File;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "t", "(Ljava/io/File;Ljava/io/File;)Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Ljava/io/File;)Z", "file", "j", "w", "DraftField", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoEditDraftIo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoEditDraftIo.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/io/VideoEditDraftIo\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 FusionMode.kt\ncom/heytap/health/video/model/FusionMode$Companion\n*L\n1#1,432:1\n1#2:433\n1869#3,2:434\n1563#3:436\n1634#3,3:437\n774#3:440\n865#3,2:441\n1563#3:443\n1634#3,3:444\n1869#3,2:447\n1869#3,2:449\n295#3,2:455\n32#4,4:451\n*S KotlinDebug\n*F\n+ 1 VideoEditDraftIo.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/io/VideoEditDraftIo\n*L\n68#1:434,2\n81#1:436\n81#1:437,3\n85#1:440\n85#1:441,2\n85#1:443\n85#1:444,3\n106#1:447,2\n136#1:449,2\n311#1:455,2\n251#1:451,4\n*E\n"})
/* loaded from: classes2.dex */
public final class VideoEditDraftIo {

    @NotNull
    public static final VideoEditDraftIo a = new VideoEditDraftIo();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\rJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000fj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/io/VideoEditDraftIo$DraftField;", "", "<init>", "(Ljava/lang/String;I)V", "COVER", "MASK", "STROKE_MASK", "BLACK_SOURCE", "STROKE_COVER", "DOF", "OUTLINE", "FUSED", StravaActivity.READ_SCOPE, "", "item", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "write", "path", "present", "", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DraftField {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DraftField[] $VALUES;
        public static final DraftField COVER = new DraftField("COVER", 0);
        public static final DraftField MASK = new DraftField("MASK", 1);
        public static final DraftField STROKE_MASK = new DraftField("STROKE_MASK", 2);
        public static final DraftField BLACK_SOURCE = new DraftField("BLACK_SOURCE", 3);
        public static final DraftField STROKE_COVER = new DraftField("STROKE_COVER", 4);
        public static final DraftField DOF = new DraftField("DOF", 5);
        public static final DraftField OUTLINE = new DraftField("OUTLINE", 6);
        public static final DraftField FUSED = new DraftField("FUSED", 7);

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[DraftField.values().length];
                try {
                    iArr[DraftField.COVER.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DraftField.MASK.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[DraftField.STROKE_MASK.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[DraftField.BLACK_SOURCE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[DraftField.STROKE_COVER.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[DraftField.DOF.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[DraftField.OUTLINE.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[DraftField.FUSED.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private static final /* synthetic */ DraftField[] $values() {
            return new DraftField[]{COVER, MASK, STROKE_MASK, BLACK_SOURCE, STROKE_COVER, DOF, OUTLINE, FUSED};
        }

        static {
            DraftField[] draftFieldArr$values = $values();
            $VALUES = draftFieldArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(draftFieldArr$values);
        }

        private DraftField(String str, int i) {
        }

        @NotNull
        public static EnumEntries<DraftField> getEntries() {
            return $ENTRIES;
        }

        public static DraftField valueOf(String str) {
            return (DraftField) Enum.valueOf(DraftField.class, str);
        }

        public static DraftField[] values() {
            return (DraftField[]) $VALUES.clone();
        }

        public final boolean present(@NotNull TemplateImageItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            String str = read(item);
            return !(str == null || StringsKt.isBlank(str));
        }

        @Nullable
        public final String read(@NotNull TemplateImageItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            switch (a.$EnumSwitchMapping$0[ordinal()]) {
                case 1:
                    return item.getCover();
                case 2:
                    return item.getVideoMaskUri();
                case 3:
                    return item.getVideoStrokeMaskUri();
                case 4:
                    return item.getStrokeBlackSourceVideoPath();
                case 5:
                    return item.getStrokeCoverImagePath();
                case 6:
                    return item.getDofBitmapPath();
                case 7:
                    return item.getBorderDofBitmapPath();
                case 8:
                    return item.getVideoFusedUri();
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        @NotNull
        public final TemplateImageItem write(@NotNull TemplateImageItem item, @Nullable String path) {
            Intrinsics.checkNotNullParameter(item, "item");
            switch (a.$EnumSwitchMapping$0[ordinal()]) {
                case 1:
                    return TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, path, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -8388609, -1, 3, null);
                case 2:
                    return TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, path, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -131073, 3, null);
                case 3:
                    return TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, path, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -262145, 3, null);
                case 4:
                    return TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, path, null, null, -1, Integer.MAX_VALUE, 3, null);
                case 5:
                    return TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, path, null, null, null, -1, -1073741825, 3, null);
                case 6:
                    return TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, path, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -4097, 3, null);
                case 7:
                    return TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, path, null, null, null, null, -1, -536870913, 3, null);
                case 8:
                    return TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, path, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -524289, 3, null);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final boolean f(s98 s98Var, TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return DraftField.FUSED.present(item) && Intrinsics.areEqual(j3n.a.a(item.getVideoFusionModeName()), s98Var);
    }

    public static final String r(nsh nshVar, File file, String str) {
        if (str != null && !StringsKt.isBlank(str)) {
            VideoEditDraftIo videoEditDraftIo = a;
            if (videoEditDraftIo.g(nshVar, str)) {
                File file2 = new File(file, new File(str).getName());
                if (videoEditDraftIo.h(file2)) {
                    return file2.getAbsolutePath();
                }
            }
        }
        return str;
    }

    @NotNull
    public final File b(@NotNull nsh fileStore) {
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        File file = new File(fileStore.getRoot(), "edit");
        file.mkdirs();
        return file;
    }

    @NotNull
    public final String c(@NotNull nsh fileStore) {
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        String absolutePath = b(fileStore).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(File src, File dest, String name) {
        File file;
        File file2;
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            File parentFile = dest.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            file = src;
            file2 = dest;
        } catch (Throwable th) {
            th = th;
            file = src;
            file2 = dest;
        }
        try {
            FilesKt.copyTo$default(file, file2, true, 0, 4, null);
            file2.setLastModified(file.lastModified());
        } catch (Throwable th2) {
            th = th2;
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
            }
            if (h(file2)) {
            }
        }
        if (!h(file2)) {
            throw new IllegalStateException(("seed dest empty: " + file2.getAbsolutePath()).toString());
        }
        objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            try {
                yr6.a.f("VideoEditDraftIo", "seed " + name + " failed: " + thM4892exceptionOrNullimpl.getMessage());
                Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion3 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th3));
            }
        }
        if (h(file2)) {
            return;
        }
        try {
            yr6.a.d("VideoEditDraftIo", "seed " + name + " from=" + file.getAbsolutePath() + " -> " + file2.getAbsolutePath());
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th4) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th4));
        }
    }

    public final List<a> e(String slotKey) {
        d.Companion companion = d.INSTANCE;
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        a.Companion companion2 = a.INSTANCE;
        listCreateListBuilder.add(a.Companion.e(companion2, a.l(slotKey), null, 2, null));
        listCreateListBuilder.add(companion2.d("cover_frame.jpg", DraftField.COVER));
        DraftField draftField = DraftField.MASK;
        listCreateListBuilder.add(companion2.g("mask_video.mp4", draftField));
        listCreateListBuilder.add(companion2.g("stroke_mask_video.mp4", DraftField.STROKE_MASK));
        listCreateListBuilder.add(companion2.g("black_source_video.mp4", DraftField.BLACK_SOURCE));
        listCreateListBuilder.add(companion2.g("stroke_cover.png", DraftField.STROKE_COVER));
        listCreateListBuilder.add(companion2.g("template_matting_fg.png", DraftField.DOF));
        listCreateListBuilder.add(companion2.g("template_matting_outline.png", DraftField.OUTLINE));
        String strE = companion.e(slotKey);
        DraftField draftField2 = DraftField.FUSED;
        listCreateListBuilder.add(companion2.g(strE, draftField2));
        s98.Companion companion3 = s98.INSTANCE;
        final s98.c cVar = s98.c.c;
        listCreateListBuilder.add(new a(companion.c(cVar), draftField2, new Function1() { // from class: com.oplus.aiunit.vision.kfo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(VideoEditDraftIo.f(cVar, (TemplateImageItem) obj));
            }
        }));
        final s98.d dVar = s98.d.c;
        listCreateListBuilder.add(new a(companion.c(dVar), draftField2, new Function1() { // from class: com.oplus.aiunit.vision.kfo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(VideoEditDraftIo.f(dVar, (TemplateImageItem) obj));
            }
        }));
        final s98.b bVar = s98.b.c;
        listCreateListBuilder.add(new a(companion.c(bVar), draftField2, new Function1() { // from class: com.oplus.aiunit.vision.kfo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(VideoEditDraftIo.f(bVar, (TemplateImageItem) obj));
            }
        }));
        listCreateListBuilder.add(companion2.i("stroke_deferred_contours.json", draftField));
        listCreateListBuilder.add(companion2.i("cover_mask.png", draftField));
        listCreateListBuilder.add(companion2.i("cover_stroke_meta.json", draftField));
        listCreateListBuilder.add(companion2.i("cover_probe_failed", draftField));
        listCreateListBuilder.add(companion2.i("fused_video.mp4", draftField2));
        return CollectionsKt.build(listCreateListBuilder);
    }

    public final boolean g(@NotNull nsh fileStore, @Nullable String path) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        if (path == null || StringsKt.isBlank(path)) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(new File(fileStore.getRoot(), "edit").getCanonicalFile());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        File file = (File) objM4889constructorimpl;
        if (file == null) {
            return false;
        }
        return i(path, file);
    }

    public final boolean h(File file) {
        return file.isFile() && file.length() > 0;
    }

    public final boolean i(String pathOrUri, File editDir) {
        Object objM4889constructorimpl;
        Object objM4889constructorimpl2;
        String strW = w(pathOrUri);
        if (strW == null) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(new File(strW).getCanonicalFile());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl) != null) {
            return false;
        }
        File file = (File) objM4889constructorimpl;
        try {
            objM4889constructorimpl2 = Result.m4889constructorimpl(editDir.getCanonicalFile());
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.INSTANCE;
            objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl2) != null) {
            return false;
        }
        File file2 = (File) objM4889constructorimpl2;
        String path = file.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        if (!StringsKt.startsWith$default(path, file2.getPath() + File.separator, false, 2, (Object) null)) {
            File parentFile = file.getParentFile();
            if (!Intrinsics.areEqual(parentFile != null ? parentFile.getCanonicalPath() : null, file2.getPath())) {
                return false;
            }
        }
        return true;
    }

    public final boolean j(File file, File root) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(root.getCanonicalFile());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl) != null) {
            return false;
        }
        File file2 = (File) objM4889constructorimpl;
        File parentFile = file.getParentFile();
        return Intrinsics.areEqual(parentFile != null ? parentFile.getCanonicalPath() : null, file2.getPath());
    }

    public final Bitmap k(Bitmap existing, String path) {
        Object objM4889constructorimpl;
        if (existing != null) {
            if (existing.isRecycled() || existing.getWidth() <= 0 || existing.getHeight() <= 0) {
                existing = null;
            }
            if (existing != null) {
                return existing;
            }
        }
        if (path == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ln1.b(path));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        return (Bitmap) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    @NotNull
    public final String l(@NotNull String slotKey) {
        Intrinsics.checkNotNullParameter(slotKey, "slotKey");
        return "template_trim_" + slotKey + ".mp4";
    }

    public final String m(String path, DraftField field, TemplateImageItem item, List<a> artifacts, File editDir) {
        Object next;
        if (!i(path, editDir)) {
            Iterator<T> it = artifacts.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                a aVar = (a) next;
                if (aVar.getField() == field && aVar.c().invoke(item).booleanValue() && a.h(new File(editDir, aVar.getName()))) {
                    break;
                }
            }
            a aVar2 = (a) next;
            if (aVar2 != null) {
                String absolutePath = new File(editDir, aVar2.getName()).getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                return absolutePath;
            }
        }
        return path;
    }

    public final String n(String path, File editDir, File root) {
        String strW;
        Object objM4889constructorimpl;
        if (path != null && !StringsKt.isBlank(path) && !i(path, editDir) && (strW = w(path)) != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(new File(strW).getCanonicalFile());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl) != null) {
                return path;
            }
            File file = (File) objM4889constructorimpl;
            Intrinsics.checkNotNull(file);
            if (j(file, root)) {
                File file2 = new File(editDir, file.getName());
                return h(file2) ? file2.getAbsolutePath() : path;
            }
        }
        return path;
    }

    @NotNull
    public final TemplateImageItem o(@NotNull nsh fileStore, @NotNull String slotKey, @NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        Intrinsics.checkNotNullParameter(slotKey, "slotKey");
        Intrinsics.checkNotNullParameter(item, "item");
        File file = new File(fileStore.getRoot(), "edit");
        boolean z = false;
        if (file.isDirectory()) {
            for (a aVar : e(slotKey)) {
                File file2 = new File(file, aVar.getName());
                if (a.h(file2)) {
                    String strE = osh.e(fileStore, file2.getAbsolutePath());
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        yr6.a.d("VideoEditDraftIo", "promote " + aVar.getName() + " -> " + strE);
                        Result.m4889constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th));
                    }
                    z = true;
                }
            }
        }
        if (z) {
            return q(fileStore, item);
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            yr6.a.d("VideoEditDraftIo", "promote skip no draft widgetId=" + item.getWidgetId() + " root=" + fileStore.getRoot().getAbsolutePath());
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        return item;
    }

    public final File p(String pathOrUri) {
        String strW = w(pathOrUri);
        if (strW == null) {
            return null;
        }
        File file = new File(strW);
        if (a.h(file)) {
            return file;
        }
        return null;
    }

    public final TemplateImageItem q(nsh fileStore, TemplateImageItem item) {
        File root = fileStore.getRoot();
        File file = new File(root, "cover_frame.jpg");
        String absolutePath = null;
        if (!a.h(file)) {
            file = null;
        }
        String absolutePath2 = file != null ? file.getAbsolutePath() : null;
        Bitmap bitmapB = absolutePath2 != null ? ln1.b(absolutePath2) : null;
        if (absolutePath2 == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                yr6.a.f("VideoEditDraftIo", "remap cover skip, root cover_frame missing root=" + root.getAbsolutePath());
                Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                yr6.a.d("VideoEditDraftIo", "remap cover=" + absolutePath2 + " origin=" + (bitmapB != null ? Integer.valueOf(bitmapB.getWidth()) : null) + "x" + (bitmapB != null ? Integer.valueOf(bitmapB.getHeight()) : null));
                Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th2));
            }
        }
        String strR = r(fileStore, root, item.getDofBitmapPath());
        if (strR == null) {
            File file2 = new File(root, "template_matting_fg.png");
            if (!item.getDofEnabled() || !a.h(file2)) {
                file2 = null;
            }
            strR = file2 != null ? file2.getAbsolutePath() : null;
        }
        String strR2 = r(fileStore, root, item.getBorderDofBitmapPath());
        if (strR2 == null) {
            File file3 = new File(root, "template_matting_outline.png");
            if (!item.getStrokeParams().getEnabled() || !a.h(file3)) {
                file3 = null;
            }
            if (file3 != null) {
                absolutePath = file3.getAbsolutePath();
            }
        } else {
            absolutePath = strR2;
        }
        return TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, bitmapB, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, r(fileStore, root, item.getSourceUri()), absolutePath2, false, null, r(fileStore, root, item.getUserImagePath()), false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, strR, null, 0L, k(item.getDofBitmap(), strR), null, r(fileStore, root, item.getVideoMaskUri()), r(fileStore, root, item.getVideoStrokeMaskUri()), r(fileStore, root, item.getVideoFusedUri()), null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, absolutePath, r(fileStore, root, item.getStrokeCoverImagePath()), r(fileStore, root, item.getStrokeBlackSourceVideoPath()), k(item.getBorderDofBitmap(), absolutePath), null, -79692033, 535916543, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0067  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TemplateImageItem s(@NotNull nsh fileStore, @NotNull TemplateImageItem item) {
        Object objM4889constructorimpl;
        Object objM4889constructorimpl2;
        DraftField next;
        String str;
        TemplateImageItem item2 = item;
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        Intrinsics.checkNotNullParameter(item2, "item");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(fileStore.getRoot().getCanonicalFile());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl) == null) {
            File file = (File) objM4889constructorimpl;
            try {
                objM4889constructorimpl2 = Result.m4889constructorimpl(new File(file, "edit").getCanonicalFile());
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.INSTANCE;
                objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl2) == null) {
                File file2 = (File) objM4889constructorimpl2;
                String widgetId = item2.getWidgetId();
                if (widgetId == null) {
                    widgetId = "idx_no";
                } else {
                    if (StringsKt.isBlank(widgetId)) {
                        widgetId = null;
                    }
                    if (widgetId == null) {
                    }
                }
                List<a> listE = e(widgetId);
                Iterator<DraftField> it = DraftField.getEntries().iterator();
                while (true) {
                    TemplateImageItem templateImageItem = item2;
                    while (it.hasNext()) {
                        next = it.next();
                        str = next.read(templateImageItem);
                        if (str == null) {
                        }
                    }
                    String sourceUri = templateImageItem.getSourceUri();
                    Intrinsics.checkNotNull(file2);
                    Intrinsics.checkNotNull(file);
                    return TemplateImageItem.copy$default(templateImageItem, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, n(sourceUri, file2, file), null, false, null, n(templateImageItem.getUserImagePath(), file2, file), false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -71303169, -1, 3, null);
                    VideoEditDraftIo videoEditDraftIo = a;
                    Intrinsics.checkNotNull(file2);
                    item2 = next.write(templateImageItem, videoEditDraftIo.m(str, next, templateImageItem, listE, file2));
                }
            }
        }
        return item2;
    }

    public final boolean t(File a2, File b) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(Intrinsics.areEqual(a2.getCanonicalFile(), b.getCanonicalFile())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = bool;
        }
        return ((Boolean) objM4889constructorimpl).booleanValue();
    }

    @NotNull
    public final TemplateImageItem u(@NotNull nsh fileStore, @NotNull String slotKey, @NotNull TemplateImageItem item) {
        File fileV;
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        Intrinsics.checkNotNullParameter(slotKey, "slotKey");
        Intrinsics.checkNotNullParameter(item, "item");
        File root = fileStore.getRoot();
        File fileB = b(fileStore);
        for (a aVar : e(slotKey)) {
            if (aVar.c().invoke(item).booleanValue()) {
                File file = new File(fileB, aVar.getName());
                VideoEditDraftIo videoEditDraftIo = a;
                if (!videoEditDraftIo.h(file) && (fileV = videoEditDraftIo.v(aVar, item, root, file)) != null) {
                    videoEditDraftIo.d(fileV, file, aVar.getName());
                }
            }
        }
        return s(fileStore, item);
    }

    public final File v(a artifact, TemplateImageItem item, File root, File dest) {
        File fileP = p(artifact.getField() != null ? artifact.getField().read(item) : new File(root, artifact.getName()).getAbsolutePath());
        if (fileP == null || a.t(fileP, dest)) {
            return null;
        }
        return fileP;
    }

    public final String w(String pathOrUri) {
        if (pathOrUri != null && !StringsKt.isBlank(pathOrUri)) {
            String string = StringsKt.trim((CharSequence) pathOrUri).toString();
            if (StringsKt.startsWith$default(string, "file://", false, 2, (Object) null)) {
                string = Uri.parse(string).getPath();
            }
            if (string != null && !StringsKt.isBlank(string)) {
                return string;
            }
        }
        return null;
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\fB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\f\u0010\u0011R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/io/VideoEditDraftIo$a;", "", "", "name", "Lcom/heytap/health/watchface/business/creation/category/template/editor/io/VideoEditDraftIo$DraftField;", DataCollection.FIELD, "Lkotlin/Function1;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "", "restoreIf", "<init>", "(Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/editor/io/VideoEditDraftIo$DraftField;Lkotlin/jvm/functions/Function1;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/io/VideoEditDraftIo$DraftField;", "()Lcom/heytap/health/watchface/business/creation/category/template/editor/io/VideoEditDraftIo$DraftField;", "c", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "d", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String name;

        /* renamed from: b, reason: from kotlin metadata */
        @Nullable
        public final DraftField field;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final Function1<TemplateImageItem, Boolean> restoreIf;

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/io/VideoEditDraftIo$a$a;", "", "<init>", "()V", "", "name", "Lcom/heytap/health/watchface/business/creation/category/template/editor/io/VideoEditDraftIo$DraftField;", DataCollection.FIELD, "Lcom/heytap/health/watchface/business/creation/category/template/editor/io/VideoEditDraftIo$a;", "d", "(Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/editor/io/VideoEditDraftIo$DraftField;)Lcom/heytap/health/watchface/business/creation/category/template/editor/io/VideoEditDraftIo$a;", "g", "with", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.io.VideoEditDraftIo$a$a, reason: collision with other inner class name and from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static /* synthetic */ a e(Companion companion, String str, DraftField draftField, int i, Object obj) {
                if ((i & 2) != 0) {
                    draftField = null;
                }
                return companion.d(str, draftField);
            }

            public static final boolean f(TemplateImageItem it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return true;
            }

            public static final boolean h(DraftField draftField, TemplateImageItem it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return draftField.present(it);
            }

            public static final boolean j(DraftField draftField, TemplateImageItem it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return draftField.present(it);
            }

            @NotNull
            public final a d(@NotNull String name, @Nullable DraftField field) {
                Intrinsics.checkNotNullParameter(name, "name");
                return new a(name, field, new Function1() { // from class: com.oplus.aiunit.vision.lfo
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(VideoEditDraftIo.a.Companion.f((TemplateImageItem) obj));
                    }
                });
            }

            @NotNull
            public final a g(@NotNull String name, @NotNull final DraftField field) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(field, "field");
                return new a(name, field, new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.io.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(VideoEditDraftIo.a.Companion.h(field, (TemplateImageItem) obj));
                    }
                });
            }

            @NotNull
            public final a i(@NotNull String name, @NotNull final DraftField with) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(with, "with");
                return new a(name, null, new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.io.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(VideoEditDraftIo.a.Companion.j(with, (TemplateImageItem) obj));
                    }
                }, 2, null);
            }

            public Companion() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull String name, @Nullable DraftField draftField, @NotNull Function1<? super TemplateImageItem, Boolean> restoreIf) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(restoreIf, "restoreIf");
            this.name = name;
            this.field = draftField;
            this.restoreIf = restoreIf;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final DraftField getField() {
            return this.field;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final Function1<TemplateImageItem, Boolean> c() {
            return this.restoreIf;
        }

        public /* synthetic */ a(String str, DraftField draftField, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : draftField, function1);
        }
    }
}
