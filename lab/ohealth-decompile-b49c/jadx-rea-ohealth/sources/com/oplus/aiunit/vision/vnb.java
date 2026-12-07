package com.oplus.aiunit.vision;

import android.app.Application;
import androidx.annotation.StringRes;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.health.watchface.business.creation.category.template.editor.MediaEditKind;
import com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditActionStrategy;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.StrokeParams;
import com.heytap.health.watchface.business.creation.category.template.editor.video.VideoEditActionStrategy;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.q83;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 ;2\u00020\u0001:\u0001;J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0007H¦@¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000bH¦@¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u000eH¦@¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0011H¦@¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0014H¦@¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H&¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH'¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH'¢\u0006\u0004\b!\u0010 J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H&¢\u0006\u0004\b%\u0010&J\u001f\u0010+\u001a\u00020*2\u0006\u0010'\u001a\u00020\b2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010-\u001a\u00020*2\u0006\u0010'\u001a\u00020\b2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b-\u0010,J'\u00100\u001a\u00020*2\u0006\u0010'\u001a\u00020\b2\u0006\u0010)\u001a\u00020(2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J/\u00106\u001a\u0002052\u0006\u0010'\u001a\u00020\b2\u0006\u00102\u001a\u00020.2\u0006\u0010/\u001a\u00020.2\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b6\u00107J\u0010\u00109\u001a\u000208H¦@¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0015H\u0016¢\u0006\u0004\b;\u0010\u0019R\u0014\u0010?\u001a\u00020<8&X¦\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>¨\u0006@À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/vnb;", "", "Lcom/oplus/aiunit/vision/ap5;", "request", "Lcom/oplus/aiunit/vision/bp5;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/ap5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/bm0;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "k", "(Lcom/oplus/aiunit/vision/bm0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/am0;", "f", "(Lcom/oplus/aiunit/vision/am0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/gm0;", "o", "(Lcom/oplus/aiunit/vision/gm0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/vh3;", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/vh3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/ja6;", "", "n", "(Lcom/oplus/aiunit/vision/ja6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "release", "()V", "Lcom/oplus/aiunit/vision/job;", "context", "d", "(Lcom/oplus/aiunit/vision/job;)V", "", CmcdData.STREAMING_FORMAT_HLS, "()I", "j", "Lcom/oplus/aiunit/vision/mob;", "uiState", "Lcom/oplus/aiunit/vision/fob;", "g", "(Lcom/oplus/aiunit/vision/mob;)Lcom/oplus/aiunit/vision/fob;", "item", "Lcom/oplus/aiunit/vision/nsh;", "fileStore", "Lcom/oplus/aiunit/vision/q83;", "e", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/nsh;)Lcom/oplus/aiunit/vision/q83;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;", "nextParams", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/nsh;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;)Lcom/oplus/aiunit/vision/q83;", "previousParams", "", "dofEnabled", "Lcom/oplus/aiunit/vision/fql;", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;Z)Lcom/oplus/aiunit/vision/fql;", "Lcom/oplus/aiunit/vision/gql;", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditKind;", "getKind", "()Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditKind;", "kind", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public interface vnb {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/vnb$a;", "", "<init>", "()V", "Landroid/app/Application;", zzfjs.zzaA, "Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditKind;", "kind", "Lcom/oplus/aiunit/vision/vnb;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/app/Application;Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditKind;)Lcom/oplus/aiunit/vision/vnb;", "Lcom/oplus/aiunit/vision/zo5;", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditKind;)Lcom/oplus/aiunit/vision/zo5;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.vnb$a, reason: from kotlin metadata */
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.vnb$a$a, reason: collision with other inner class name */
        public static final /* synthetic */ class C0577a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[MediaEditKind.values().length];
                try {
                    iArr[MediaEditKind.IMAGE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[MediaEditKind.VIDEO.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        @NotNull
        public final vnb a(@NotNull Application app, @NotNull MediaEditKind kind) {
            Intrinsics.checkNotNullParameter(app, "app");
            Intrinsics.checkNotNullParameter(kind, "kind");
            int i = C0577a.$EnumSwitchMapping$0[kind.ordinal()];
            if (i == 1) {
                return new ImageEditActionStrategy();
            }
            if (i == 2) {
                return new VideoEditActionStrategy(app);
            }
            throw new NoWhenBranchMatchedException();
        }

        @NotNull
        public final DetectProcessPlan b(@NotNull MediaEditKind kind) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            int i = C0577a.$EnumSwitchMapping$0[kind.ordinal()];
            if (i == 1) {
                return new DetectProcessPlan(true, Dispatchers.getIO());
            }
            if (i == 2) {
                return new DetectProcessPlan(false, Dispatchers.getIO());
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    default void a() {
    }

    @NotNull
    default q83 b(@NotNull TemplateImageItem item, @NotNull nsh fileStore, @NotNull StrokeParams nextParams) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        Intrinsics.checkNotNullParameter(nextParams, "nextParams");
        return q83.c.a;
    }

    @Nullable
    Object c(@NotNull Continuation<? super StrokeCapabilitySnapshot> continuation);

    default void d(@NotNull MediaEditSessionContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @NotNull
    default q83 e(@NotNull TemplateImageItem item, @NotNull nsh fileStore) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        return q83.c.a;
    }

    @Nullable
    Object f(@NotNull ApplyCutoutRequest applyCutoutRequest, @NotNull Continuation<? super TemplateImageItem> continuation);

    @NotNull
    MediaEditDofTogglePlan g(@NotNull MediaEditUiState uiState);

    @NotNull
    MediaEditKind getKind();

    @StringRes
    int h();

    @Nullable
    Object i(@NotNull DetectRequest detectRequest, @NotNull Continuation<? super DetectResult> continuation);

    @StringRes
    int j();

    @Nullable
    Object k(@NotNull ApplyDofRequest applyDofRequest, @NotNull Continuation<? super TemplateImageItem> continuation);

    @NotNull
    default q83 l(@NotNull TemplateImageItem item, @NotNull nsh fileStore) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        return q83.c.a;
    }

    @NotNull
    default StrokeApplyPlan m(@NotNull TemplateImageItem item, @NotNull StrokeParams previousParams, @NotNull StrokeParams nextParams, boolean dofEnabled) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(previousParams, "previousParams");
        Intrinsics.checkNotNullParameter(nextParams, "nextParams");
        return new StrokeApplyPlan(true, Dispatchers.getIO(), null, 4, null);
    }

    @Nullable
    Object n(@NotNull DiscardChangesRequest discardChangesRequest, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object o(@NotNull ApplyStrokeRequest applyStrokeRequest, @NotNull Continuation<? super TemplateImageItem> continuation);

    @Nullable
    Object p(@NotNull CommitChangesRequest commitChangesRequest, @NotNull Continuation<? super TemplateImageItem> continuation);

    void release();
}
