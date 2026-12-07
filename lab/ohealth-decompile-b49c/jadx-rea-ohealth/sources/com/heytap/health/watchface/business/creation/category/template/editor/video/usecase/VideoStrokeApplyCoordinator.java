package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.StrokeParams;
import com.heytap.health.watchface.business.creation.category.template.editor.io.VideoEditDraftIo;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams;
import com.oplus.aiunit.vision.e3n;
import com.oplus.aiunit.vision.kql;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.s98;
import com.oplus.aiunit.vision.wgo;
import com.oplus.aiunit.vision.yr6;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0002*,B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J2\u0010\u0013\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u0013\u0010\u000fJ9\u0010\u0018\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJB\u0010$\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010!\u001a\u00020 2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"H\u0082@¢\u0006\u0004\b$\u0010%J'\u0010(\u001a\u00020\u00102\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoStrokeApplyCoordinator;", "", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/RenderAnimatedStrokeUseCase;", "renderAnimatedStrokeUseCase", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/RenderAnimatedStrokeUseCase;)V", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoStrokeApplyCoordinator$b;", "sessionContext", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;", Constants.EXTRA_PARAMS, "Lcom/oplus/aiunit/vision/nsh;", "fileStore", "f", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoStrokeApplyCoordinator$b;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;Lcom/oplus/aiunit/vision/nsh;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CmcdData.STREAM_TYPE_LIVE, "()V", CmcdData.STREAMING_FORMAT_HLS, "targetItem", "previousParams", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/d;", "artifacts", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/d;Lcom/oplus/aiunit/vision/nsh;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "", "path", "k", "(Ljava/lang/String;)Ljava/lang/String;", "j", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/d;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "", "dofEnabled", "", "applyGeneration", "g", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoStrokeApplyCoordinator$b;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;ZLcom/oplus/aiunit/vision/nsh;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "session", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoStrokeApplyCoordinator$b;I)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/RenderAnimatedStrokeUseCase;", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoStrokeApplyCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoStrokeApplyCoordinator.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoStrokeApplyCoordinator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 FusionMode.kt\ncom/heytap/health/video/model/FusionMode$Companion\n*L\n1#1,382:1\n1#2:383\n32#3,4:384\n*S KotlinDebug\n*F\n+ 1 VideoStrokeApplyCoordinator.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoStrokeApplyCoordinator\n*L\n324#1:384,4\n*E\n"})
/* loaded from: classes2.dex */
public final class VideoStrokeApplyCoordinator {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final RenderAnimatedStrokeUseCase renderAnimatedStrokeUseCase;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoStrokeApplyCoordinator$a;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;", "previous", com.platform.account.webview.constant.Constants.JS_VIP_NEXT_BTN_PRESS, "", "dofEnabled", "e", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;Z)Z", "c", "", "d", "(II)Z", "", "TAG", "Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeApplyCoordinator$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean c(TemplateImageItem item, StrokeParams previous, StrokeParams next, boolean dofEnabled) {
            return next.getEnabled() && previous.getEnabled() && previous.getStrokeWidth() == next.getStrokeWidth() && !d(previous.getStyle(), next.getStyle()) && previous.getStrokeOffset() == next.getStrokeOffset() && previous.getCapStyle() == next.getCapStyle() && e3n.k(item) != null && e3n.g(item, dofEnabled, true) != null;
        }

        public final boolean d(int previous, int next) {
            return previous != next;
        }

        public final boolean e(@NotNull TemplateImageItem item, @NotNull StrokeParams previous, @NotNull StrokeParams next, boolean dofEnabled) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(previous, "previous");
            Intrinsics.checkNotNullParameter(next, "next");
            if (next.getEnabled()) {
                return !c(item, previous, next, dofEnabled);
            }
            return false;
        }

        public Companion() {
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001B\u0092\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u001e\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\b\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\r\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\r\u0012¤\u0001\b\u0002\u0010\u001a\u001a\u009d\u0001\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012+\u0012)\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010$\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b)\u0010/R/\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\b8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\r8\u0006¢\u0006\f\n\u0004\b2\u00104\u001a\u0004\b-\u00105R#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\r8\u0006¢\u0006\f\n\u0004\b+\u00104\u001a\u0004\b0\u00105R³\u0001\u0010\u001a\u001a\u009d\u0001\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u0012+\u0012)\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00108\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b6\u00108¨\u00069"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoStrokeApplyCoordinator$b;", "", "Landroid/content/Context;", "context", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "session", "", "dofEnabled", "Lkotlin/Function3;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;", "", "onPreviewUpdated", "Lkotlin/Function1;", "onApplyGateEnter", "onApplyGateExit", "Lkotlin/Function6;", "Lkotlin/ParameterName;", "name", "restoreItem", "placeholderItem", "Lcom/oplus/aiunit/vision/nsh;", "fileStore", "allowCachedStrokeCover", "Lkotlin/coroutines/Continuation;", "prepareMountedItem", "swapLiveSlot", "<init>", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;ZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function6;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "()Landroid/content/Context;", "b", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "f", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "c", "Z", "()Z", "d", "Lkotlin/jvm/functions/Function3;", "e", "()Lkotlin/jvm/functions/Function3;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "g", "Lkotlin/jvm/functions/Function6;", "()Lkotlin/jvm/functions/Function6;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeApplyCoordinator$b, reason: from toString */
    public static final /* data */ class SessionContext {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Context context;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.heytap.health.watchface.business.creation.category.template.preview.session.a session;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean dofEnabled;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function3<TemplateImageItem, Boolean, TemplateStrokeParams, Unit> onPreviewUpdated;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function1<com.heytap.health.watchface.business.creation.category.template.preview.session.a, Unit> onApplyGateEnter;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function1<com.heytap.health.watchface.business.creation.category.template.preview.session.a, Unit> onApplyGateExit;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function6<TemplateImageItem, TemplateImageItem, nsh, Boolean, Function1<? super Continuation<? super TemplateImageItem>, ? extends Object>, Continuation<? super TemplateImageItem>, Object> swapLiveSlot;

        /* JADX WARN: Multi-variable type inference failed */
        public SessionContext(@NotNull Context context, @NotNull com.heytap.health.watchface.business.creation.category.template.preview.session.a session, boolean z, @NotNull Function3<? super TemplateImageItem, ? super Boolean, ? super TemplateStrokeParams, Unit> onPreviewUpdated, @NotNull Function1<? super com.heytap.health.watchface.business.creation.category.template.preview.session.a, Unit> onApplyGateEnter, @NotNull Function1<? super com.heytap.health.watchface.business.creation.category.template.preview.session.a, Unit> onApplyGateExit, @NotNull Function6<? super TemplateImageItem, ? super TemplateImageItem, ? super nsh, ? super Boolean, ? super Function1<? super Continuation<? super TemplateImageItem>, ? extends Object>, ? super Continuation<? super TemplateImageItem>, ? extends Object> swapLiveSlot) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(onPreviewUpdated, "onPreviewUpdated");
            Intrinsics.checkNotNullParameter(onApplyGateEnter, "onApplyGateEnter");
            Intrinsics.checkNotNullParameter(onApplyGateExit, "onApplyGateExit");
            Intrinsics.checkNotNullParameter(swapLiveSlot, "swapLiveSlot");
            this.context = context;
            this.session = session;
            this.dofEnabled = z;
            this.onPreviewUpdated = onPreviewUpdated;
            this.onApplyGateEnter = onApplyGateEnter;
            this.onApplyGateExit = onApplyGateExit;
            this.swapLiveSlot = swapLiveSlot;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Context getContext() {
            return this.context;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getDofEnabled() {
            return this.dofEnabled;
        }

        @NotNull
        public final Function1<com.heytap.health.watchface.business.creation.category.template.preview.session.a, Unit> c() {
            return this.onApplyGateEnter;
        }

        @NotNull
        public final Function1<com.heytap.health.watchface.business.creation.category.template.preview.session.a, Unit> d() {
            return this.onApplyGateExit;
        }

        @NotNull
        public final Function3<TemplateImageItem, Boolean, TemplateStrokeParams, Unit> e() {
            return this.onPreviewUpdated;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SessionContext)) {
                return false;
            }
            SessionContext sessionContext = (SessionContext) other;
            return Intrinsics.areEqual(this.context, sessionContext.context) && Intrinsics.areEqual(this.session, sessionContext.session) && this.dofEnabled == sessionContext.dofEnabled && Intrinsics.areEqual(this.onPreviewUpdated, sessionContext.onPreviewUpdated) && Intrinsics.areEqual(this.onApplyGateEnter, sessionContext.onApplyGateEnter) && Intrinsics.areEqual(this.onApplyGateExit, sessionContext.onApplyGateExit) && Intrinsics.areEqual(this.swapLiveSlot, sessionContext.swapLiveSlot);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final com.heytap.health.watchface.business.creation.category.template.preview.session.a getSession() {
            return this.session;
        }

        @NotNull
        public final Function6<TemplateImageItem, TemplateImageItem, nsh, Boolean, Function1<? super Continuation<? super TemplateImageItem>, ? extends Object>, Continuation<? super TemplateImageItem>, Object> g() {
            return this.swapLiveSlot;
        }

        public int hashCode() {
            return (((((((((((this.context.hashCode() * 31) + this.session.hashCode()) * 31) + Boolean.hashCode(this.dofEnabled)) * 31) + this.onPreviewUpdated.hashCode()) * 31) + this.onApplyGateEnter.hashCode()) * 31) + this.onApplyGateExit.hashCode()) * 31) + this.swapLiveSlot.hashCode();
        }

        @NotNull
        public String toString() {
            return "SessionContext(context=" + this.context + ", session=" + this.session + ", dofEnabled=" + this.dofEnabled + ", onPreviewUpdated=" + this.onPreviewUpdated + ", onApplyGateEnter=" + this.onApplyGateEnter + ", onApplyGateExit=" + this.onApplyGateExit + ", swapLiveSlot=" + this.swapLiveSlot + ")";
        }
    }

    public VideoStrokeApplyCoordinator(@NotNull RenderAnimatedStrokeUseCase renderAnimatedStrokeUseCase) {
        Intrinsics.checkNotNullParameter(renderAnimatedStrokeUseCase, "renderAnimatedStrokeUseCase");
        this.renderAnimatedStrokeUseCase = renderAnimatedStrokeUseCase;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0604  */
    /* JADX WARN: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x04c3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v4, types: [int] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r9v14, types: [int] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(@NotNull SessionContext sessionContext, @NotNull TemplateImageItem templateImageItem, @NotNull StrokeParams strokeParams, @NotNull nsh nshVar, @NotNull Continuation<? super TemplateImageItem> continuation) throws Throwable {
        VideoStrokeApplyCoordinator$applyStroke$1 videoStrokeApplyCoordinator$applyStroke$1;
        VideoStrokeApplyCoordinator videoStrokeApplyCoordinator;
        Context context;
        com.heytap.health.watchface.business.creation.category.template.preview.session.a session;
        boolean dofEnabled;
        boolean z;
        StrokeParams strokeParams2;
        Ref.IntRef intRef;
        StrokeParams strokeParams3;
        TemplateImageItem templateImageItem2;
        d dVar;
        SessionContext sessionContext2;
        nsh nshVar2;
        String str;
        Object obj;
        VideoStrokeApplyCoordinator$applyStroke$1 videoStrokeApplyCoordinator$applyStroke$12;
        boolean z2;
        SessionContext sessionContext3;
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar;
        boolean z3;
        Context context2;
        VideoStrokeApplyCoordinator$applyStroke$1 videoStrokeApplyCoordinator$applyStroke$13;
        String str2;
        boolean z4;
        nsh nshVar3;
        d dVar2;
        Object obj2;
        StrokeParams strokeParams4;
        Ref.IntRef intRef2;
        TemplateImageItem templateImageItem3;
        nsh nshVar4;
        String str3;
        Ref.IntRef intRef3;
        SessionContext sessionContext4;
        boolean z5;
        d dVar3;
        TemplateImageItem templateImageItem4;
        ?? r10;
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar2;
        ?? r9;
        StrokeParams strokeParams5;
        VideoStrokeApplyCoordinator$applyStroke$updated$1 videoStrokeApplyCoordinator$applyStroke$updated$1;
        VideoStrokeApplyCoordinator$applyStroke$1 videoStrokeApplyCoordinator$applyStroke$14;
        Object obj3;
        TemplateImageItem templateImageItem5;
        Object objInvoke;
        Object obj4;
        int i;
        int i2;
        TemplateImageItem templateImageItem6;
        MainCoroutineDispatcher main;
        VideoStrokeApplyCoordinator$applyStroke$updated$2 videoStrokeApplyCoordinator$applyStroke$updated$2;
        MainCoroutineDispatcher main2;
        VideoStrokeApplyCoordinator$applyStroke$updated$2 videoStrokeApplyCoordinator$applyStroke$updated$22;
        Object obj5;
        TemplateImageItem templateImageItem7;
        SessionContext sessionContext5;
        int i3;
        boolean z6;
        d dVar4;
        StrokeParams strokeParams6;
        String str4;
        nsh nshVar5;
        TemplateImageItem templateImageItem8;
        TemplateImageItem templateImageItem9;
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar3;
        int i4;
        if (continuation instanceof VideoStrokeApplyCoordinator$applyStroke$1) {
            videoStrokeApplyCoordinator$applyStroke$1 = (VideoStrokeApplyCoordinator$applyStroke$1) continuation;
            int i5 = videoStrokeApplyCoordinator$applyStroke$1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                videoStrokeApplyCoordinator$applyStroke$1.label = i5 - Integer.MIN_VALUE;
                videoStrokeApplyCoordinator = this;
            } else {
                videoStrokeApplyCoordinator = this;
                videoStrokeApplyCoordinator$applyStroke$1 = new VideoStrokeApplyCoordinator$applyStroke$1(videoStrokeApplyCoordinator, continuation);
            }
        }
        VideoStrokeApplyCoordinator$applyStroke$1 videoStrokeApplyCoordinator$applyStroke$15 = videoStrokeApplyCoordinator$applyStroke$1;
        Object obj6 = videoStrokeApplyCoordinator$applyStroke$15.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (videoStrokeApplyCoordinator$applyStroke$15.label) {
            case 0:
                ResultKt.throwOnFailure(obj6);
                context = sessionContext.getContext();
                session = sessionContext.getSession();
                VideoEditDraftIo videoEditDraftIo = VideoEditDraftIo.a;
                String strC = videoEditDraftIo.c(nshVar);
                dofEnabled = sessionContext.getDofEnabled();
                d dVar5 = new d(videoEditDraftIo.b(nshVar));
                StrokeParams strokeParamsA = kql.a(templateImageItem.getStrokeParams());
                if (strokeParams.getEnabled() && INSTANCE.c(templateImageItem, strokeParamsA, strokeParams, dofEnabled)) {
                    videoStrokeApplyCoordinator$applyStroke$15.L$0 = SpillingKt.nullOutSpilledVariable(sessionContext);
                    videoStrokeApplyCoordinator$applyStroke$15.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                    videoStrokeApplyCoordinator$applyStroke$15.L$2 = SpillingKt.nullOutSpilledVariable(strokeParams);
                    videoStrokeApplyCoordinator$applyStroke$15.L$3 = SpillingKt.nullOutSpilledVariable(nshVar);
                    videoStrokeApplyCoordinator$applyStroke$15.L$4 = SpillingKt.nullOutSpilledVariable(context);
                    videoStrokeApplyCoordinator$applyStroke$15.L$5 = SpillingKt.nullOutSpilledVariable(session);
                    videoStrokeApplyCoordinator$applyStroke$15.L$6 = SpillingKt.nullOutSpilledVariable(strC);
                    videoStrokeApplyCoordinator$applyStroke$15.L$7 = SpillingKt.nullOutSpilledVariable(dVar5);
                    videoStrokeApplyCoordinator$applyStroke$15.L$8 = SpillingKt.nullOutSpilledVariable(strokeParamsA);
                    videoStrokeApplyCoordinator$applyStroke$15.Z$0 = dofEnabled;
                    videoStrokeApplyCoordinator$applyStroke$15.label = 1;
                    Object objH = videoStrokeApplyCoordinator.h(sessionContext, templateImageItem, strokeParams, nshVar, videoStrokeApplyCoordinator$applyStroke$15);
                    if (objH != coroutine_suspended) {
                        return objH;
                    }
                } else {
                    Ref.IntRef intRef4 = new Ref.IntRef();
                    MainCoroutineDispatcher main3 = Dispatchers.getMain();
                    z = true;
                    VideoStrokeApplyCoordinator$applyStroke$2 videoStrokeApplyCoordinator$applyStroke$2 = new VideoStrokeApplyCoordinator$applyStroke$2(intRef4, session, sessionContext, null);
                    videoStrokeApplyCoordinator$applyStroke$15.L$0 = sessionContext;
                    videoStrokeApplyCoordinator$applyStroke$15.L$1 = templateImageItem;
                    videoStrokeApplyCoordinator$applyStroke$15.L$2 = strokeParams;
                    videoStrokeApplyCoordinator$applyStroke$15.L$3 = nshVar;
                    videoStrokeApplyCoordinator$applyStroke$15.L$4 = context;
                    videoStrokeApplyCoordinator$applyStroke$15.L$5 = session;
                    videoStrokeApplyCoordinator$applyStroke$15.L$6 = strC;
                    videoStrokeApplyCoordinator$applyStroke$15.L$7 = dVar5;
                    videoStrokeApplyCoordinator$applyStroke$15.L$8 = strokeParamsA;
                    videoStrokeApplyCoordinator$applyStroke$15.L$9 = intRef4;
                    videoStrokeApplyCoordinator$applyStroke$15.Z$0 = dofEnabled;
                    videoStrokeApplyCoordinator$applyStroke$15.label = 2;
                    if (BuildersKt.withContext(main3, videoStrokeApplyCoordinator$applyStroke$2, videoStrokeApplyCoordinator$applyStroke$15) != coroutine_suspended) {
                        strokeParams2 = strokeParams;
                        intRef = intRef4;
                        strokeParams3 = strokeParamsA;
                        templateImageItem2 = templateImageItem;
                        dVar = dVar5;
                        sessionContext2 = sessionContext;
                        nshVar2 = nshVar;
                        str = strC;
                        if (strokeParams2.getEnabled()) {
                            d dVar6 = dVar;
                            int i6 = intRef.element;
                            videoStrokeApplyCoordinator$applyStroke$15.L$0 = SpillingKt.nullOutSpilledVariable(sessionContext2);
                            videoStrokeApplyCoordinator$applyStroke$15.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                            videoStrokeApplyCoordinator$applyStroke$15.L$2 = SpillingKt.nullOutSpilledVariable(strokeParams2);
                            videoStrokeApplyCoordinator$applyStroke$15.L$3 = SpillingKt.nullOutSpilledVariable(nshVar2);
                            videoStrokeApplyCoordinator$applyStroke$15.L$4 = SpillingKt.nullOutSpilledVariable(context);
                            videoStrokeApplyCoordinator$applyStroke$15.L$5 = SpillingKt.nullOutSpilledVariable(session);
                            videoStrokeApplyCoordinator$applyStroke$15.L$6 = SpillingKt.nullOutSpilledVariable(str);
                            videoStrokeApplyCoordinator$applyStroke$15.L$7 = SpillingKt.nullOutSpilledVariable(dVar6);
                            videoStrokeApplyCoordinator$applyStroke$15.L$8 = SpillingKt.nullOutSpilledVariable(strokeParams3);
                            videoStrokeApplyCoordinator$applyStroke$15.L$9 = SpillingKt.nullOutSpilledVariable(intRef);
                            videoStrokeApplyCoordinator$applyStroke$15.Z$0 = dofEnabled;
                            videoStrokeApplyCoordinator$applyStroke$15.label = 3;
                            Object objG = g(sessionContext2, templateImageItem2, strokeParams2, dofEnabled, nshVar2, i6, videoStrokeApplyCoordinator$applyStroke$15);
                            if (objG != coroutine_suspended) {
                                return objG;
                            }
                        } else {
                            d dVar7 = dVar;
                            boolean z7 = dofEnabled;
                            if (INSTANCE.d(strokeParams3.getStyle(), strokeParams2.getStyle()) || strokeParams3.getStrokeWidth() != strokeParams2.getStrokeWidth()) {
                                videoStrokeApplyCoordinator$applyStroke$12 = videoStrokeApplyCoordinator$applyStroke$15;
                                z2 = z;
                            } else {
                                videoStrokeApplyCoordinator$applyStroke$12 = videoStrokeApplyCoordinator$applyStroke$15;
                                z2 = false;
                            }
                            boolean z8 = (z2 || strokeParams3.getColor() != strokeParams2.getColor()) ? z : false;
                            TemplateImageItem templateImageItemCopy$default = TemplateImageItem.copy$default(templateImageItem2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, kql.b(strokeParams2), null, null, null, null, null, -1, -268435457, 3, null);
                            try {
                                Function6<TemplateImageItem, TemplateImageItem, nsh, Boolean, Function1<? super Continuation<? super TemplateImageItem>, ? extends Object>, Continuation<? super TemplateImageItem>, Object> function6G = sessionContext2.g();
                                Boolean boolBoxBoolean = Boxing.boxBoolean(!z8);
                                try {
                                    sessionContext3 = sessionContext2;
                                    com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar4 = session;
                                    z3 = z8;
                                    videoStrokeApplyCoordinator$applyStroke$14 = videoStrokeApplyCoordinator$applyStroke$12;
                                    str2 = str;
                                    TemplateImageItem templateImageItem10 = templateImageItem2;
                                    obj3 = null;
                                    try {
                                        videoStrokeApplyCoordinator$applyStroke$updated$1 = new VideoStrokeApplyCoordinator$applyStroke$updated$1(aVar4, intRef, templateImageItem10, z2, this, dVar7, context, z7, str2, nshVar2, strokeParams2, strokeParams3, null);
                                        aVar = aVar4;
                                        templateImageItem5 = templateImageItem10;
                                        context2 = context;
                                        nshVar3 = nshVar2;
                                        strokeParams4 = strokeParams2;
                                        intRef2 = intRef;
                                        z4 = z2;
                                        dVar2 = dVar7;
                                        try {
                                            videoStrokeApplyCoordinator$applyStroke$14.L$0 = sessionContext3;
                                            videoStrokeApplyCoordinator$applyStroke$14.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem5);
                                            videoStrokeApplyCoordinator$applyStroke$14.L$2 = strokeParams4;
                                            videoStrokeApplyCoordinator$applyStroke$14.L$3 = SpillingKt.nullOutSpilledVariable(nshVar3);
                                            videoStrokeApplyCoordinator$applyStroke$14.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                            videoStrokeApplyCoordinator$applyStroke$14.L$5 = aVar;
                                            videoStrokeApplyCoordinator$applyStroke$14.L$6 = SpillingKt.nullOutSpilledVariable(str2);
                                            videoStrokeApplyCoordinator$applyStroke$14.L$7 = SpillingKt.nullOutSpilledVariable(dVar2);
                                            videoStrokeApplyCoordinator$applyStroke$14.L$8 = SpillingKt.nullOutSpilledVariable(strokeParams3);
                                            videoStrokeApplyCoordinator$applyStroke$14.L$9 = intRef2;
                                            videoStrokeApplyCoordinator$applyStroke$14.L$10 = SpillingKt.nullOutSpilledVariable(templateImageItemCopy$default);
                                            videoStrokeApplyCoordinator$applyStroke$14.Z$0 = z7;
                                            videoStrokeApplyCoordinator$applyStroke$14.I$0 = z4 ? 1 : 0;
                                        } catch (Throwable th) {
                                            th = th;
                                            videoStrokeApplyCoordinator$applyStroke$13 = videoStrokeApplyCoordinator$applyStroke$14;
                                            sessionContext3 = sessionContext3;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        aVar = aVar4;
                                        templateImageItem5 = templateImageItem10;
                                        context2 = context;
                                        nshVar3 = nshVar2;
                                        strokeParams4 = strokeParams2;
                                        intRef2 = intRef;
                                        z4 = z2;
                                        dVar2 = dVar7;
                                        templateImageItem3 = templateImageItemCopy$default;
                                        videoStrokeApplyCoordinator$applyStroke$13 = videoStrokeApplyCoordinator$applyStroke$14;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    sessionContext3 = sessionContext2;
                                    z3 = z8;
                                    context2 = context;
                                    videoStrokeApplyCoordinator$applyStroke$13 = videoStrokeApplyCoordinator$applyStroke$12;
                                    strokeParams4 = strokeParams2;
                                    intRef2 = intRef;
                                    str2 = str;
                                    z4 = z2;
                                    nshVar3 = nshVar2;
                                    templateImageItem3 = templateImageItemCopy$default;
                                    dVar2 = dVar7;
                                    obj2 = coroutine_suspended;
                                    aVar = session;
                                }
                                try {
                                    videoStrokeApplyCoordinator$applyStroke$14.I$1 = z3 ? 1 : 0;
                                    videoStrokeApplyCoordinator$applyStroke$14.label = 4;
                                    videoStrokeApplyCoordinator$applyStroke$13 = videoStrokeApplyCoordinator$applyStroke$14;
                                    sessionContext3 = sessionContext3;
                                    z3 = z3 ? 1 : 0;
                                    templateImageItem3 = templateImageItemCopy$default;
                                    try {
                                        objInvoke = function6G.invoke(templateImageItem5, templateImageItem3, nshVar3, boolBoxBoolean, videoStrokeApplyCoordinator$applyStroke$updated$1, videoStrokeApplyCoordinator$applyStroke$13);
                                        obj4 = coroutine_suspended;
                                        if (objInvoke == obj4) {
                                            return obj4;
                                        }
                                        nshVar4 = nshVar3;
                                        str3 = str2;
                                        intRef3 = intRef2;
                                        sessionContext4 = sessionContext3;
                                        z5 = z7;
                                        dVar3 = dVar2;
                                        templateImageItem4 = templateImageItem3;
                                        i = z4 ? 1 : 0;
                                        aVar2 = aVar;
                                        i2 = z3 ? 1 : 0;
                                        strokeParams5 = strokeParams4;
                                        templateImageItem6 = templateImageItem5;
                                        try {
                                            TemplateImageItem templateImageItem11 = (TemplateImageItem) objInvoke;
                                            main2 = Dispatchers.getMain();
                                            TemplateImageItem templateImageItem12 = templateImageItem6;
                                            TemplateImageItem templateImageItem13 = templateImageItem4;
                                            obj5 = obj4;
                                            videoStrokeApplyCoordinator$applyStroke$updated$22 = new VideoStrokeApplyCoordinator$applyStroke$updated$2(this, aVar2, sessionContext4, intRef3, null);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$0 = sessionContext4;
                                            videoStrokeApplyCoordinator$applyStroke$13.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem12);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$2 = strokeParams5;
                                            videoStrokeApplyCoordinator$applyStroke$13.L$3 = SpillingKt.nullOutSpilledVariable(nshVar4);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$5 = SpillingKt.nullOutSpilledVariable(aVar2);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$6 = SpillingKt.nullOutSpilledVariable(str3);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$7 = SpillingKt.nullOutSpilledVariable(dVar3);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$8 = SpillingKt.nullOutSpilledVariable(strokeParams3);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$9 = SpillingKt.nullOutSpilledVariable(intRef3);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$10 = SpillingKt.nullOutSpilledVariable(templateImageItem13);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$11 = templateImageItem11;
                                            videoStrokeApplyCoordinator$applyStroke$13.Z$0 = z5;
                                            videoStrokeApplyCoordinator$applyStroke$13.I$0 = i;
                                            videoStrokeApplyCoordinator$applyStroke$13.I$1 = i2;
                                            videoStrokeApplyCoordinator$applyStroke$13.label = 5;
                                            if (BuildersKt.withContext(main2, videoStrokeApplyCoordinator$applyStroke$updated$22, videoStrokeApplyCoordinator$applyStroke$13) != obj5) {
                                                return obj5;
                                            }
                                            templateImageItem7 = templateImageItem11;
                                            sessionContext5 = sessionContext4;
                                            i3 = i;
                                            z6 = z5;
                                            dVar4 = dVar3;
                                            strokeParams6 = strokeParams5;
                                            str4 = str3;
                                            nshVar5 = nshVar4;
                                            templateImageItem8 = templateImageItem12;
                                            templateImageItem9 = templateImageItem13;
                                            aVar3 = aVar2;
                                            i4 = i2;
                                            if (templateImageItem7 != null) {
                                                return obj3;
                                            }
                                            TemplateStrokeParams templateStrokeParamsB = kql.b(strokeParams6);
                                            MainCoroutineDispatcher main4 = Dispatchers.getMain();
                                            VideoStrokeApplyCoordinator$applyStroke$3 videoStrokeApplyCoordinator$applyStroke$3 = new VideoStrokeApplyCoordinator$applyStroke$3(sessionContext5, templateImageItem7, z6, templateStrokeParamsB, null);
                                            TemplateImageItem templateImageItem14 = templateImageItem7;
                                            videoStrokeApplyCoordinator$applyStroke$13.L$0 = SpillingKt.nullOutSpilledVariable(sessionContext5);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem8);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$2 = SpillingKt.nullOutSpilledVariable(strokeParams6);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$3 = SpillingKt.nullOutSpilledVariable(nshVar5);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$5 = SpillingKt.nullOutSpilledVariable(aVar3);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$6 = SpillingKt.nullOutSpilledVariable(str4);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$7 = SpillingKt.nullOutSpilledVariable(dVar4);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$8 = SpillingKt.nullOutSpilledVariable(strokeParams3);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$9 = SpillingKt.nullOutSpilledVariable(intRef3);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$10 = SpillingKt.nullOutSpilledVariable(templateImageItem9);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$11 = templateImageItem14;
                                            videoStrokeApplyCoordinator$applyStroke$13.L$12 = SpillingKt.nullOutSpilledVariable(templateStrokeParamsB);
                                            videoStrokeApplyCoordinator$applyStroke$13.Z$0 = z6;
                                            videoStrokeApplyCoordinator$applyStroke$13.I$0 = i3;
                                            videoStrokeApplyCoordinator$applyStroke$13.I$1 = i4;
                                            videoStrokeApplyCoordinator$applyStroke$13.label = 7;
                                            return BuildersKt.withContext(main4, videoStrokeApplyCoordinator$applyStroke$3, videoStrokeApplyCoordinator$applyStroke$13) == obj5 ? obj5 : templateImageItem14;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            TemplateImageItem templateImageItem15 = templateImageItem6;
                                            obj2 = obj4;
                                            templateImageItem2 = templateImageItem15;
                                            r9 = i2;
                                            r10 = i;
                                            main = Dispatchers.getMain();
                                            videoStrokeApplyCoordinator$applyStroke$updated$2 = new VideoStrokeApplyCoordinator$applyStroke$updated$2(this, aVar2, sessionContext4, intRef3, null);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$0 = SpillingKt.nullOutSpilledVariable(sessionContext4);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$2 = SpillingKt.nullOutSpilledVariable(strokeParams5);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$3 = SpillingKt.nullOutSpilledVariable(nshVar4);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$5 = SpillingKt.nullOutSpilledVariable(aVar2);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$6 = SpillingKt.nullOutSpilledVariable(str3);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$7 = SpillingKt.nullOutSpilledVariable(dVar3);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$8 = SpillingKt.nullOutSpilledVariable(strokeParams3);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$9 = SpillingKt.nullOutSpilledVariable(intRef3);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$10 = SpillingKt.nullOutSpilledVariable(templateImageItem4);
                                            videoStrokeApplyCoordinator$applyStroke$13.L$11 = th;
                                            videoStrokeApplyCoordinator$applyStroke$13.Z$0 = z5;
                                            videoStrokeApplyCoordinator$applyStroke$13.I$0 = r10;
                                            videoStrokeApplyCoordinator$applyStroke$13.I$1 = r9;
                                            videoStrokeApplyCoordinator$applyStroke$13.label = 6;
                                            if (BuildersKt.withContext(main, videoStrokeApplyCoordinator$applyStroke$updated$2, videoStrokeApplyCoordinator$applyStroke$13) != obj2) {
                                            }
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        strokeParams4 = strokeParams4;
                                        obj2 = coroutine_suspended;
                                        templateImageItem2 = templateImageItem5;
                                        nshVar4 = nshVar3;
                                        str3 = str2;
                                        intRef3 = intRef2;
                                        sessionContext4 = sessionContext3;
                                        z5 = z7;
                                        dVar3 = dVar2;
                                        templateImageItem4 = templateImageItem3;
                                        r10 = z4;
                                        aVar2 = aVar;
                                        r9 = z3;
                                        strokeParams5 = strokeParams4;
                                        main = Dispatchers.getMain();
                                        videoStrokeApplyCoordinator$applyStroke$updated$2 = new VideoStrokeApplyCoordinator$applyStroke$updated$2(this, aVar2, sessionContext4, intRef3, null);
                                        videoStrokeApplyCoordinator$applyStroke$13.L$0 = SpillingKt.nullOutSpilledVariable(sessionContext4);
                                        videoStrokeApplyCoordinator$applyStroke$13.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                        videoStrokeApplyCoordinator$applyStroke$13.L$2 = SpillingKt.nullOutSpilledVariable(strokeParams5);
                                        videoStrokeApplyCoordinator$applyStroke$13.L$3 = SpillingKt.nullOutSpilledVariable(nshVar4);
                                        videoStrokeApplyCoordinator$applyStroke$13.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                        videoStrokeApplyCoordinator$applyStroke$13.L$5 = SpillingKt.nullOutSpilledVariable(aVar2);
                                        videoStrokeApplyCoordinator$applyStroke$13.L$6 = SpillingKt.nullOutSpilledVariable(str3);
                                        videoStrokeApplyCoordinator$applyStroke$13.L$7 = SpillingKt.nullOutSpilledVariable(dVar3);
                                        videoStrokeApplyCoordinator$applyStroke$13.L$8 = SpillingKt.nullOutSpilledVariable(strokeParams3);
                                        videoStrokeApplyCoordinator$applyStroke$13.L$9 = SpillingKt.nullOutSpilledVariable(intRef3);
                                        videoStrokeApplyCoordinator$applyStroke$13.L$10 = SpillingKt.nullOutSpilledVariable(templateImageItem4);
                                        videoStrokeApplyCoordinator$applyStroke$13.L$11 = th;
                                        videoStrokeApplyCoordinator$applyStroke$13.Z$0 = z5;
                                        videoStrokeApplyCoordinator$applyStroke$13.I$0 = r10;
                                        videoStrokeApplyCoordinator$applyStroke$13.I$1 = r9;
                                        videoStrokeApplyCoordinator$applyStroke$13.label = 6;
                                        if (BuildersKt.withContext(main, videoStrokeApplyCoordinator$applyStroke$updated$2, videoStrokeApplyCoordinator$applyStroke$13) != obj2) {
                                            return obj2;
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    videoStrokeApplyCoordinator$applyStroke$13 = videoStrokeApplyCoordinator$applyStroke$14;
                                    sessionContext3 = sessionContext3;
                                    z3 = z3 ? 1 : 0;
                                    templateImageItem3 = templateImageItemCopy$default;
                                    obj2 = coroutine_suspended;
                                    templateImageItem2 = templateImageItem5;
                                    nshVar4 = nshVar3;
                                    str3 = str2;
                                    intRef3 = intRef2;
                                    sessionContext4 = sessionContext3;
                                    z5 = z7;
                                    dVar3 = dVar2;
                                    templateImageItem4 = templateImageItem3;
                                    r10 = z4;
                                    aVar2 = aVar;
                                    r9 = z3;
                                    strokeParams5 = strokeParams4;
                                    main = Dispatchers.getMain();
                                    videoStrokeApplyCoordinator$applyStroke$updated$2 = new VideoStrokeApplyCoordinator$applyStroke$updated$2(this, aVar2, sessionContext4, intRef3, null);
                                    videoStrokeApplyCoordinator$applyStroke$13.L$0 = SpillingKt.nullOutSpilledVariable(sessionContext4);
                                    videoStrokeApplyCoordinator$applyStroke$13.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                    videoStrokeApplyCoordinator$applyStroke$13.L$2 = SpillingKt.nullOutSpilledVariable(strokeParams5);
                                    videoStrokeApplyCoordinator$applyStroke$13.L$3 = SpillingKt.nullOutSpilledVariable(nshVar4);
                                    videoStrokeApplyCoordinator$applyStroke$13.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                                    videoStrokeApplyCoordinator$applyStroke$13.L$5 = SpillingKt.nullOutSpilledVariable(aVar2);
                                    videoStrokeApplyCoordinator$applyStroke$13.L$6 = SpillingKt.nullOutSpilledVariable(str3);
                                    videoStrokeApplyCoordinator$applyStroke$13.L$7 = SpillingKt.nullOutSpilledVariable(dVar3);
                                    videoStrokeApplyCoordinator$applyStroke$13.L$8 = SpillingKt.nullOutSpilledVariable(strokeParams3);
                                    videoStrokeApplyCoordinator$applyStroke$13.L$9 = SpillingKt.nullOutSpilledVariable(intRef3);
                                    videoStrokeApplyCoordinator$applyStroke$13.L$10 = SpillingKt.nullOutSpilledVariable(templateImageItem4);
                                    videoStrokeApplyCoordinator$applyStroke$13.L$11 = th;
                                    videoStrokeApplyCoordinator$applyStroke$13.Z$0 = z5;
                                    videoStrokeApplyCoordinator$applyStroke$13.I$0 = r10;
                                    videoStrokeApplyCoordinator$applyStroke$13.I$1 = r9;
                                    videoStrokeApplyCoordinator$applyStroke$13.label = 6;
                                    if (BuildersKt.withContext(main, videoStrokeApplyCoordinator$applyStroke$updated$2, videoStrokeApplyCoordinator$applyStroke$13) != obj2) {
                                    }
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                sessionContext3 = sessionContext2;
                                aVar = session;
                                z3 = z8;
                                context2 = context;
                                videoStrokeApplyCoordinator$applyStroke$13 = videoStrokeApplyCoordinator$applyStroke$12;
                                str2 = str;
                                z4 = z2;
                                nshVar3 = nshVar2;
                                dVar2 = dVar7;
                                obj2 = coroutine_suspended;
                                strokeParams4 = strokeParams2;
                                intRef2 = intRef;
                                templateImageItem3 = templateImageItemCopy$default;
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 1:
                obj = obj6;
                ResultKt.throwOnFailure(obj);
                return obj;
            case 2:
                boolean z9 = videoStrokeApplyCoordinator$applyStroke$15.Z$0;
                Ref.IntRef intRef5 = (Ref.IntRef) videoStrokeApplyCoordinator$applyStroke$15.L$9;
                StrokeParams strokeParams7 = (StrokeParams) videoStrokeApplyCoordinator$applyStroke$15.L$8;
                d dVar8 = (d) videoStrokeApplyCoordinator$applyStroke$15.L$7;
                str = (String) videoStrokeApplyCoordinator$applyStroke$15.L$6;
                session = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) videoStrokeApplyCoordinator$applyStroke$15.L$5;
                context = (Context) videoStrokeApplyCoordinator$applyStroke$15.L$4;
                nsh nshVar6 = (nsh) videoStrokeApplyCoordinator$applyStroke$15.L$3;
                StrokeParams strokeParams8 = (StrokeParams) videoStrokeApplyCoordinator$applyStroke$15.L$2;
                TemplateImageItem templateImageItem16 = (TemplateImageItem) videoStrokeApplyCoordinator$applyStroke$15.L$1;
                SessionContext sessionContext6 = (SessionContext) videoStrokeApplyCoordinator$applyStroke$15.L$0;
                ResultKt.throwOnFailure(obj6);
                strokeParams3 = strokeParams7;
                sessionContext2 = sessionContext6;
                z = true;
                templateImageItem2 = templateImageItem16;
                dVar = dVar8;
                strokeParams2 = strokeParams8;
                intRef = intRef5;
                nshVar2 = nshVar6;
                dofEnabled = z9;
                if (strokeParams2.getEnabled()) {
                }
                break;
            case 3:
                obj = obj6;
                ResultKt.throwOnFailure(obj);
                return obj;
            case 4:
                int i7 = videoStrokeApplyCoordinator$applyStroke$15.I$1;
                int i8 = videoStrokeApplyCoordinator$applyStroke$15.I$0;
                boolean z10 = videoStrokeApplyCoordinator$applyStroke$15.Z$0;
                TemplateImageItem templateImageItem17 = (TemplateImageItem) videoStrokeApplyCoordinator$applyStroke$15.L$10;
                Ref.IntRef intRef6 = (Ref.IntRef) videoStrokeApplyCoordinator$applyStroke$15.L$9;
                StrokeParams strokeParams9 = (StrokeParams) videoStrokeApplyCoordinator$applyStroke$15.L$8;
                d dVar9 = (d) videoStrokeApplyCoordinator$applyStroke$15.L$7;
                String str5 = (String) videoStrokeApplyCoordinator$applyStroke$15.L$6;
                com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar5 = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) videoStrokeApplyCoordinator$applyStroke$15.L$5;
                Context context3 = (Context) videoStrokeApplyCoordinator$applyStroke$15.L$4;
                nsh nshVar7 = (nsh) videoStrokeApplyCoordinator$applyStroke$15.L$3;
                strokeParams5 = (StrokeParams) videoStrokeApplyCoordinator$applyStroke$15.L$2;
                templateImageItem2 = (TemplateImageItem) videoStrokeApplyCoordinator$applyStroke$15.L$1;
                SessionContext sessionContext7 = (SessionContext) videoStrokeApplyCoordinator$applyStroke$15.L$0;
                try {
                    ResultKt.throwOnFailure(obj6);
                    obj4 = coroutine_suspended;
                    context2 = context3;
                    objInvoke = obj6;
                    i = i8;
                    dVar3 = dVar9;
                    str3 = str5;
                    i2 = i7;
                    z5 = z10;
                    aVar2 = aVar5;
                    templateImageItem6 = templateImageItem2;
                    obj3 = null;
                    templateImageItem4 = templateImageItem17;
                    sessionContext4 = sessionContext7;
                    nshVar4 = nshVar7;
                    strokeParams3 = strokeParams9;
                    videoStrokeApplyCoordinator$applyStroke$13 = videoStrokeApplyCoordinator$applyStroke$15;
                    intRef3 = intRef6;
                    TemplateImageItem templateImageItem112 = (TemplateImageItem) objInvoke;
                    main2 = Dispatchers.getMain();
                    TemplateImageItem templateImageItem122 = templateImageItem6;
                    TemplateImageItem templateImageItem132 = templateImageItem4;
                    obj5 = obj4;
                    videoStrokeApplyCoordinator$applyStroke$updated$22 = new VideoStrokeApplyCoordinator$applyStroke$updated$2(this, aVar2, sessionContext4, intRef3, null);
                    videoStrokeApplyCoordinator$applyStroke$13.L$0 = sessionContext4;
                    videoStrokeApplyCoordinator$applyStroke$13.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem122);
                    videoStrokeApplyCoordinator$applyStroke$13.L$2 = strokeParams5;
                    videoStrokeApplyCoordinator$applyStroke$13.L$3 = SpillingKt.nullOutSpilledVariable(nshVar4);
                    videoStrokeApplyCoordinator$applyStroke$13.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                    videoStrokeApplyCoordinator$applyStroke$13.L$5 = SpillingKt.nullOutSpilledVariable(aVar2);
                    videoStrokeApplyCoordinator$applyStroke$13.L$6 = SpillingKt.nullOutSpilledVariable(str3);
                    videoStrokeApplyCoordinator$applyStroke$13.L$7 = SpillingKt.nullOutSpilledVariable(dVar3);
                    videoStrokeApplyCoordinator$applyStroke$13.L$8 = SpillingKt.nullOutSpilledVariable(strokeParams3);
                    videoStrokeApplyCoordinator$applyStroke$13.L$9 = SpillingKt.nullOutSpilledVariable(intRef3);
                    videoStrokeApplyCoordinator$applyStroke$13.L$10 = SpillingKt.nullOutSpilledVariable(templateImageItem132);
                    videoStrokeApplyCoordinator$applyStroke$13.L$11 = templateImageItem112;
                    videoStrokeApplyCoordinator$applyStroke$13.Z$0 = z5;
                    videoStrokeApplyCoordinator$applyStroke$13.I$0 = i;
                    videoStrokeApplyCoordinator$applyStroke$13.I$1 = i2;
                    videoStrokeApplyCoordinator$applyStroke$13.label = 5;
                    if (BuildersKt.withContext(main2, videoStrokeApplyCoordinator$applyStroke$updated$22, videoStrokeApplyCoordinator$applyStroke$13) != obj5) {
                    }
                } catch (Throwable th8) {
                    th = th8;
                    str3 = str5;
                    context2 = context3;
                    z5 = z10;
                    dVar3 = dVar9;
                    aVar2 = aVar5;
                    r9 = i7;
                    templateImageItem4 = templateImageItem17;
                    obj2 = coroutine_suspended;
                    sessionContext4 = sessionContext7;
                    r10 = i8;
                    nshVar4 = nshVar7;
                    strokeParams3 = strokeParams9;
                    videoStrokeApplyCoordinator$applyStroke$13 = videoStrokeApplyCoordinator$applyStroke$15;
                    intRef3 = intRef6;
                    main = Dispatchers.getMain();
                    videoStrokeApplyCoordinator$applyStroke$updated$2 = new VideoStrokeApplyCoordinator$applyStroke$updated$2(this, aVar2, sessionContext4, intRef3, null);
                    videoStrokeApplyCoordinator$applyStroke$13.L$0 = SpillingKt.nullOutSpilledVariable(sessionContext4);
                    videoStrokeApplyCoordinator$applyStroke$13.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                    videoStrokeApplyCoordinator$applyStroke$13.L$2 = SpillingKt.nullOutSpilledVariable(strokeParams5);
                    videoStrokeApplyCoordinator$applyStroke$13.L$3 = SpillingKt.nullOutSpilledVariable(nshVar4);
                    videoStrokeApplyCoordinator$applyStroke$13.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                    videoStrokeApplyCoordinator$applyStroke$13.L$5 = SpillingKt.nullOutSpilledVariable(aVar2);
                    videoStrokeApplyCoordinator$applyStroke$13.L$6 = SpillingKt.nullOutSpilledVariable(str3);
                    videoStrokeApplyCoordinator$applyStroke$13.L$7 = SpillingKt.nullOutSpilledVariable(dVar3);
                    videoStrokeApplyCoordinator$applyStroke$13.L$8 = SpillingKt.nullOutSpilledVariable(strokeParams3);
                    videoStrokeApplyCoordinator$applyStroke$13.L$9 = SpillingKt.nullOutSpilledVariable(intRef3);
                    videoStrokeApplyCoordinator$applyStroke$13.L$10 = SpillingKt.nullOutSpilledVariable(templateImageItem4);
                    videoStrokeApplyCoordinator$applyStroke$13.L$11 = th;
                    videoStrokeApplyCoordinator$applyStroke$13.Z$0 = z5;
                    videoStrokeApplyCoordinator$applyStroke$13.I$0 = r10;
                    videoStrokeApplyCoordinator$applyStroke$13.I$1 = r9;
                    videoStrokeApplyCoordinator$applyStroke$13.label = 6;
                    if (BuildersKt.withContext(main, videoStrokeApplyCoordinator$applyStroke$updated$2, videoStrokeApplyCoordinator$applyStroke$13) != obj2) {
                    }
                }
                break;
            case 5:
                int i9 = videoStrokeApplyCoordinator$applyStroke$15.I$1;
                i3 = videoStrokeApplyCoordinator$applyStroke$15.I$0;
                boolean z11 = videoStrokeApplyCoordinator$applyStroke$15.Z$0;
                TemplateImageItem templateImageItem18 = (TemplateImageItem) videoStrokeApplyCoordinator$applyStroke$15.L$11;
                templateImageItem9 = (TemplateImageItem) videoStrokeApplyCoordinator$applyStroke$15.L$10;
                Ref.IntRef intRef7 = (Ref.IntRef) videoStrokeApplyCoordinator$applyStroke$15.L$9;
                StrokeParams strokeParams10 = (StrokeParams) videoStrokeApplyCoordinator$applyStroke$15.L$8;
                dVar4 = (d) videoStrokeApplyCoordinator$applyStroke$15.L$7;
                str4 = (String) videoStrokeApplyCoordinator$applyStroke$15.L$6;
                aVar3 = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) videoStrokeApplyCoordinator$applyStroke$15.L$5;
                Context context4 = (Context) videoStrokeApplyCoordinator$applyStroke$15.L$4;
                nshVar5 = (nsh) videoStrokeApplyCoordinator$applyStroke$15.L$3;
                strokeParams6 = (StrokeParams) videoStrokeApplyCoordinator$applyStroke$15.L$2;
                TemplateImageItem templateImageItem19 = (TemplateImageItem) videoStrokeApplyCoordinator$applyStroke$15.L$1;
                SessionContext sessionContext8 = (SessionContext) videoStrokeApplyCoordinator$applyStroke$15.L$0;
                ResultKt.throwOnFailure(obj6);
                videoStrokeApplyCoordinator$applyStroke$13 = videoStrokeApplyCoordinator$applyStroke$15;
                intRef3 = intRef7;
                sessionContext5 = sessionContext8;
                z6 = z11;
                templateImageItem7 = templateImageItem18;
                context2 = context4;
                obj3 = null;
                templateImageItem8 = templateImageItem19;
                strokeParams3 = strokeParams10;
                i4 = i9;
                obj5 = coroutine_suspended;
                if (templateImageItem7 != null) {
                }
                break;
            case 6:
                Throwable th9 = (Throwable) videoStrokeApplyCoordinator$applyStroke$15.L$11;
                ResultKt.throwOnFailure(obj6);
                throw th9;
            case 7:
                TemplateImageItem templateImageItem20 = (TemplateImageItem) videoStrokeApplyCoordinator$applyStroke$15.L$11;
                ResultKt.throwOnFailure(obj6);
                return templateImageItem20;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x020f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(SessionContext sessionContext, TemplateImageItem templateImageItem, StrokeParams strokeParams, boolean z, nsh nshVar, int i, Continuation<? super TemplateImageItem> continuation) throws Throwable {
        VideoStrokeApplyCoordinator$applyStrokeDisabled$1 videoStrokeApplyCoordinator$applyStrokeDisabled$1;
        VideoStrokeApplyCoordinator videoStrokeApplyCoordinator;
        SessionContext sessionContext2;
        boolean z2;
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar;
        TemplateImageItem templateImageItem2;
        StrokeParams strokeParams2;
        nsh nshVar2;
        int i2;
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar2;
        TemplateImageItem templateImageItem3;
        int i3;
        MainCoroutineDispatcher main;
        VideoStrokeApplyCoordinator$applyStrokeDisabled$swapped$2 videoStrokeApplyCoordinator$applyStrokeDisabled$swapped$2;
        TemplateImageItem templateImageItem4;
        MainCoroutineDispatcher main2;
        VideoStrokeApplyCoordinator$applyStrokeDisabled$swapped$2 videoStrokeApplyCoordinator$applyStrokeDisabled$swapped$22;
        int i4;
        TemplateImageItem templateImageItem5;
        SessionContext sessionContext3;
        boolean z3;
        if (continuation instanceof VideoStrokeApplyCoordinator$applyStrokeDisabled$1) {
            videoStrokeApplyCoordinator$applyStrokeDisabled$1 = (VideoStrokeApplyCoordinator$applyStrokeDisabled$1) continuation;
            int i5 = videoStrokeApplyCoordinator$applyStrokeDisabled$1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                videoStrokeApplyCoordinator$applyStrokeDisabled$1.label = i5 - Integer.MIN_VALUE;
                videoStrokeApplyCoordinator = this;
            } else {
                videoStrokeApplyCoordinator = this;
                videoStrokeApplyCoordinator$applyStrokeDisabled$1 = new VideoStrokeApplyCoordinator$applyStrokeDisabled$1(videoStrokeApplyCoordinator, continuation);
            }
        }
        VideoStrokeApplyCoordinator$applyStrokeDisabled$1 videoStrokeApplyCoordinator$applyStrokeDisabled$12 = videoStrokeApplyCoordinator$applyStrokeDisabled$1;
        Object objInvoke = videoStrokeApplyCoordinator$applyStrokeDisabled$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = videoStrokeApplyCoordinator$applyStrokeDisabled$12.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            com.heytap.health.watchface.business.creation.category.template.preview.session.a session = sessionContext.getSession();
            TemplateImageItem templateImageItemCopy$default = TemplateImageItem.copy$default(wgo.a.a(templateImageItem), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, kql.b(strokeParams), null, null, null, null, null, -1, -268435457, 3, null);
            try {
                Function6<TemplateImageItem, TemplateImageItem, nsh, Boolean, Function1<? super Continuation<? super TemplateImageItem>, ? extends Object>, Continuation<? super TemplateImageItem>, Object> function6G = sessionContext.g();
                Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                VideoStrokeApplyCoordinator$applyStrokeDisabled$swapped$1 videoStrokeApplyCoordinator$applyStrokeDisabled$swapped$1 = new VideoStrokeApplyCoordinator$applyStrokeDisabled$swapped$1(session, i, templateImageItem, templateImageItemCopy$default, null);
                aVar = session;
                templateImageItem2 = templateImageItemCopy$default;
                sessionContext2 = sessionContext;
                try {
                    videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$0 = sessionContext2;
                    videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                    videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$2 = SpillingKt.nullOutSpilledVariable(strokeParams);
                    videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$3 = SpillingKt.nullOutSpilledVariable(nshVar);
                    videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$4 = aVar;
                    videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$5 = templateImageItem2;
                    z2 = z;
                    try {
                        videoStrokeApplyCoordinator$applyStrokeDisabled$12.Z$0 = z2;
                        videoStrokeApplyCoordinator$applyStrokeDisabled$12.I$0 = i;
                        videoStrokeApplyCoordinator$applyStrokeDisabled$12.label = 1;
                        objInvoke = function6G.invoke(templateImageItem, templateImageItem2, nshVar, boolBoxBoolean, videoStrokeApplyCoordinator$applyStrokeDisabled$swapped$1, videoStrokeApplyCoordinator$applyStrokeDisabled$12);
                        if (objInvoke != coroutine_suspended) {
                            strokeParams2 = strokeParams;
                            nshVar2 = nshVar;
                            i3 = i;
                            aVar2 = aVar;
                            templateImageItem3 = templateImageItem;
                            templateImageItem4 = (TemplateImageItem) objInvoke;
                            main2 = Dispatchers.getMain();
                            int i7 = i3;
                            videoStrokeApplyCoordinator$applyStrokeDisabled$swapped$22 = new VideoStrokeApplyCoordinator$applyStrokeDisabled$swapped$2(videoStrokeApplyCoordinator, aVar2, sessionContext2, i7, null);
                            i4 = i7;
                            videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$0 = sessionContext2;
                            videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem3);
                            videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$2 = SpillingKt.nullOutSpilledVariable(strokeParams2);
                            videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$3 = SpillingKt.nullOutSpilledVariable(nshVar2);
                            videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$4 = SpillingKt.nullOutSpilledVariable(aVar2);
                            videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$5 = templateImageItem2;
                            videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$6 = templateImageItem4;
                            videoStrokeApplyCoordinator$applyStrokeDisabled$12.Z$0 = z2;
                            videoStrokeApplyCoordinator$applyStrokeDisabled$12.I$0 = i4;
                            videoStrokeApplyCoordinator$applyStrokeDisabled$12.label = 2;
                            if (BuildersKt.withContext(main2, videoStrokeApplyCoordinator$applyStrokeDisabled$swapped$22, videoStrokeApplyCoordinator$applyStrokeDisabled$12) != coroutine_suspended) {
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        strokeParams2 = strokeParams;
                        nshVar2 = nshVar;
                        i2 = i;
                        aVar2 = aVar;
                        templateImageItem3 = templateImageItem;
                        main = Dispatchers.getMain();
                        videoStrokeApplyCoordinator$applyStrokeDisabled$swapped$2 = new VideoStrokeApplyCoordinator$applyStrokeDisabled$swapped$2(this, aVar2, sessionContext2, i2, null);
                        videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$0 = SpillingKt.nullOutSpilledVariable(sessionContext2);
                        videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem3);
                        videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$2 = SpillingKt.nullOutSpilledVariable(strokeParams2);
                        videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$3 = SpillingKt.nullOutSpilledVariable(nshVar2);
                        videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$4 = SpillingKt.nullOutSpilledVariable(aVar2);
                        videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$5 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                        videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$6 = th;
                        videoStrokeApplyCoordinator$applyStrokeDisabled$12.Z$0 = z2;
                        videoStrokeApplyCoordinator$applyStrokeDisabled$12.I$0 = i2;
                        videoStrokeApplyCoordinator$applyStrokeDisabled$12.label = 3;
                        if (BuildersKt.withContext(main, videoStrokeApplyCoordinator$applyStrokeDisabled$swapped$2, videoStrokeApplyCoordinator$applyStrokeDisabled$12) != coroutine_suspended) {
                            throw th;
                        }
                        return coroutine_suspended;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z2 = z;
                }
            } catch (Throwable th3) {
                th = th3;
                sessionContext2 = sessionContext;
                z2 = z;
                aVar = session;
                templateImageItem2 = templateImageItemCopy$default;
            }
        } else if (i6 == 1) {
            i3 = videoStrokeApplyCoordinator$applyStrokeDisabled$12.I$0;
            boolean z4 = videoStrokeApplyCoordinator$applyStrokeDisabled$12.Z$0;
            templateImageItem2 = (TemplateImageItem) videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$5;
            aVar2 = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$4;
            nshVar2 = (nsh) videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$3;
            strokeParams2 = (StrokeParams) videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$2;
            templateImageItem3 = (TemplateImageItem) videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$1;
            sessionContext2 = (SessionContext) videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$0;
            try {
                ResultKt.throwOnFailure(objInvoke);
                z2 = z4;
            } catch (Throwable th4) {
                th = th4;
                i2 = i3;
                z2 = z4;
                main = Dispatchers.getMain();
                videoStrokeApplyCoordinator$applyStrokeDisabled$swapped$2 = new VideoStrokeApplyCoordinator$applyStrokeDisabled$swapped$2(this, aVar2, sessionContext2, i2, null);
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$0 = SpillingKt.nullOutSpilledVariable(sessionContext2);
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem3);
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$2 = SpillingKt.nullOutSpilledVariable(strokeParams2);
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$3 = SpillingKt.nullOutSpilledVariable(nshVar2);
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$4 = SpillingKt.nullOutSpilledVariable(aVar2);
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$5 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$6 = th;
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.Z$0 = z2;
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.I$0 = i2;
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.label = 3;
                if (BuildersKt.withContext(main, videoStrokeApplyCoordinator$applyStrokeDisabled$swapped$2, videoStrokeApplyCoordinator$applyStrokeDisabled$12) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            try {
                templateImageItem4 = (TemplateImageItem) objInvoke;
                main2 = Dispatchers.getMain();
                int i72 = i3;
                videoStrokeApplyCoordinator$applyStrokeDisabled$swapped$22 = new VideoStrokeApplyCoordinator$applyStrokeDisabled$swapped$2(videoStrokeApplyCoordinator, aVar2, sessionContext2, i72, null);
                i4 = i72;
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$0 = sessionContext2;
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem3);
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$2 = SpillingKt.nullOutSpilledVariable(strokeParams2);
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$3 = SpillingKt.nullOutSpilledVariable(nshVar2);
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$4 = SpillingKt.nullOutSpilledVariable(aVar2);
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$5 = templateImageItem2;
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$6 = templateImageItem4;
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.Z$0 = z2;
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.I$0 = i4;
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.label = 2;
                if (BuildersKt.withContext(main2, videoStrokeApplyCoordinator$applyStrokeDisabled$swapped$22, videoStrokeApplyCoordinator$applyStrokeDisabled$12) != coroutine_suspended) {
                    templateImageItem5 = templateImageItem3;
                    sessionContext3 = sessionContext2;
                    z3 = z2;
                    if (templateImageItem4 != null) {
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                i2 = i3;
                main = Dispatchers.getMain();
                videoStrokeApplyCoordinator$applyStrokeDisabled$swapped$2 = new VideoStrokeApplyCoordinator$applyStrokeDisabled$swapped$2(this, aVar2, sessionContext2, i2, null);
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$0 = SpillingKt.nullOutSpilledVariable(sessionContext2);
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem3);
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$2 = SpillingKt.nullOutSpilledVariable(strokeParams2);
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$3 = SpillingKt.nullOutSpilledVariable(nshVar2);
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$4 = SpillingKt.nullOutSpilledVariable(aVar2);
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$5 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$6 = th;
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.Z$0 = z2;
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.I$0 = i2;
                videoStrokeApplyCoordinator$applyStrokeDisabled$12.label = 3;
                if (BuildersKt.withContext(main, videoStrokeApplyCoordinator$applyStrokeDisabled$swapped$2, videoStrokeApplyCoordinator$applyStrokeDisabled$12) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
        } else {
            if (i6 != 2) {
                if (i6 == 3) {
                    Throwable th6 = (Throwable) videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$6;
                    ResultKt.throwOnFailure(objInvoke);
                    throw th6;
                }
                if (i6 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                TemplateImageItem templateImageItem6 = (TemplateImageItem) videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$5;
                ResultKt.throwOnFailure(objInvoke);
                return templateImageItem6;
            }
            i4 = videoStrokeApplyCoordinator$applyStrokeDisabled$12.I$0;
            z3 = videoStrokeApplyCoordinator$applyStrokeDisabled$12.Z$0;
            templateImageItem4 = (TemplateImageItem) videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$6;
            templateImageItem2 = (TemplateImageItem) videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$5;
            aVar2 = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$4;
            nshVar2 = (nsh) videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$3;
            strokeParams2 = (StrokeParams) videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$2;
            templateImageItem5 = (TemplateImageItem) videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$1;
            sessionContext3 = (SessionContext) videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$0;
            ResultKt.throwOnFailure(objInvoke);
            if (templateImageItem4 != null) {
                return null;
            }
            MainCoroutineDispatcher main3 = Dispatchers.getMain();
            VideoStrokeApplyCoordinator$applyStrokeDisabled$2 videoStrokeApplyCoordinator$applyStrokeDisabled$2 = new VideoStrokeApplyCoordinator$applyStrokeDisabled$2(sessionContext3, templateImageItem2, z3, null);
            videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$0 = SpillingKt.nullOutSpilledVariable(sessionContext3);
            videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem5);
            videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$2 = SpillingKt.nullOutSpilledVariable(strokeParams2);
            videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$3 = SpillingKt.nullOutSpilledVariable(nshVar2);
            videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$4 = SpillingKt.nullOutSpilledVariable(aVar2);
            videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$5 = templateImageItem2;
            videoStrokeApplyCoordinator$applyStrokeDisabled$12.L$6 = SpillingKt.nullOutSpilledVariable(templateImageItem4);
            videoStrokeApplyCoordinator$applyStrokeDisabled$12.Z$0 = z3;
            videoStrokeApplyCoordinator$applyStrokeDisabled$12.I$0 = i4;
            videoStrokeApplyCoordinator$applyStrokeDisabled$12.label = 4;
            if (BuildersKt.withContext(main3, videoStrokeApplyCoordinator$applyStrokeDisabled$2, videoStrokeApplyCoordinator$applyStrokeDisabled$12) != coroutine_suspended) {
                return templateImageItem2;
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(SessionContext sessionContext, TemplateImageItem templateImageItem, StrokeParams strokeParams, nsh nshVar, Continuation<? super TemplateImageItem> continuation) {
        VideoStrokeApplyCoordinator$applyStrokeVisualOnly$1 videoStrokeApplyCoordinator$applyStrokeVisualOnly$1;
        TemplateImageItem templateImageItem2;
        StrokeParams strokeParams2;
        nsh nshVar2;
        SessionContext sessionContext2;
        TemplateImageItem templateImageItem3;
        StrokeParams strokeParams3;
        SessionContext sessionContext3;
        TemplateImageItem templateImageItem4;
        TemplateImageItem templateImageItem5;
        if (continuation instanceof VideoStrokeApplyCoordinator$applyStrokeVisualOnly$1) {
            videoStrokeApplyCoordinator$applyStrokeVisualOnly$1 = (VideoStrokeApplyCoordinator$applyStrokeVisualOnly$1) continuation;
            int i = videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.label = i - Integer.MIN_VALUE;
            } else {
                videoStrokeApplyCoordinator$applyStrokeVisualOnly$1 = new VideoStrokeApplyCoordinator$applyStrokeVisualOnly$1(this, continuation);
            }
        }
        Object objWithContext = videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            templateImageItem2 = templateImageItem;
            TemplateImageItem templateImageItemCopy$default = TemplateImageItem.copy$default(templateImageItem2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, kql.b(strokeParams), null, null, null, null, null, -1, -268435457, 3, null);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            VideoStrokeApplyCoordinator$applyStrokeVisualOnly$2 videoStrokeApplyCoordinator$applyStrokeVisualOnly$2 = new VideoStrokeApplyCoordinator$applyStrokeVisualOnly$2(sessionContext, templateImageItemCopy$default, null);
            videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$0 = sessionContext;
            videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$1 = templateImageItem2;
            videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$2 = SpillingKt.nullOutSpilledVariable(strokeParams);
            videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$3 = nshVar;
            videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$4 = templateImageItemCopy$default;
            videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.label = 1;
            if (BuildersKt.withContext(main, videoStrokeApplyCoordinator$applyStrokeVisualOnly$2, videoStrokeApplyCoordinator$applyStrokeVisualOnly$1) != coroutine_suspended) {
                strokeParams2 = strokeParams;
                nshVar2 = nshVar;
                sessionContext2 = sessionContext;
                templateImageItem3 = templateImageItemCopy$default;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                TemplateImageItem templateImageItem6 = (TemplateImageItem) videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$6;
                ResultKt.throwOnFailure(objWithContext);
                return templateImageItem6;
            }
            templateImageItem3 = (TemplateImageItem) videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$4;
            nshVar2 = (nsh) videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$3;
            strokeParams3 = (StrokeParams) videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$2;
            templateImageItem4 = (TemplateImageItem) videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$1;
            sessionContext3 = (SessionContext) videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$0;
            ResultKt.throwOnFailure(objWithContext);
            templateImageItem5 = (TemplateImageItem) objWithContext;
            if (templateImageItem5 == null) {
                yr6.a.c("VideoStrokeApplyCoord", "applyStrokeVisualOnly ring failed widgetId=" + templateImageItem4.getWidgetId());
            }
            TemplateImageItem templateImageItem7 = templateImageItem5 != null ? templateImageItem3 : templateImageItem5;
            MainCoroutineDispatcher main2 = Dispatchers.getMain();
            VideoStrokeApplyCoordinator$applyStrokeVisualOnly$3 videoStrokeApplyCoordinator$applyStrokeVisualOnly$3 = new VideoStrokeApplyCoordinator$applyStrokeVisualOnly$3(sessionContext3, templateImageItem7, null);
            videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$0 = SpillingKt.nullOutSpilledVariable(sessionContext3);
            videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem4);
            videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$2 = SpillingKt.nullOutSpilledVariable(strokeParams3);
            videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$3 = SpillingKt.nullOutSpilledVariable(nshVar2);
            videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem3);
            videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$5 = SpillingKt.nullOutSpilledVariable(templateImageItem5);
            videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$6 = templateImageItem7;
            videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.label = 3;
            return BuildersKt.withContext(main2, videoStrokeApplyCoordinator$applyStrokeVisualOnly$3, videoStrokeApplyCoordinator$applyStrokeVisualOnly$1) != coroutine_suspended ? coroutine_suspended : templateImageItem7;
        }
        templateImageItem3 = (TemplateImageItem) videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$4;
        nshVar2 = (nsh) videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$3;
        strokeParams2 = (StrokeParams) videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$2;
        TemplateImageItem templateImageItem8 = (TemplateImageItem) videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$1;
        sessionContext2 = (SessionContext) videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$0;
        ResultKt.throwOnFailure(objWithContext);
        templateImageItem2 = templateImageItem8;
        CoroutineDispatcher io2 = Dispatchers.getIO();
        VideoStrokeApplyCoordinator$applyStrokeVisualOnly$withRing$1 videoStrokeApplyCoordinator$applyStrokeVisualOnly$withRing$1 = new VideoStrokeApplyCoordinator$applyStrokeVisualOnly$withRing$1(sessionContext2, templateImageItem3, nshVar2, null);
        videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$0 = sessionContext2;
        videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$1 = templateImageItem2;
        videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$2 = SpillingKt.nullOutSpilledVariable(strokeParams2);
        videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$3 = SpillingKt.nullOutSpilledVariable(nshVar2);
        videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$4 = templateImageItem3;
        videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.label = 2;
        objWithContext = BuildersKt.withContext(io2, videoStrokeApplyCoordinator$applyStrokeVisualOnly$withRing$1, videoStrokeApplyCoordinator$applyStrokeVisualOnly$1);
        if (objWithContext != coroutine_suspended) {
            strokeParams3 = strokeParams2;
            sessionContext3 = sessionContext2;
            templateImageItem4 = templateImageItem2;
            templateImageItem5 = (TemplateImageItem) objWithContext;
            if (templateImageItem5 == null) {
            }
            if (templateImageItem5 != null) {
            }
            MainCoroutineDispatcher main22 = Dispatchers.getMain();
            VideoStrokeApplyCoordinator$applyStrokeVisualOnly$3 videoStrokeApplyCoordinator$applyStrokeVisualOnly$32 = new VideoStrokeApplyCoordinator$applyStrokeVisualOnly$3(sessionContext3, templateImageItem7, null);
            videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$0 = SpillingKt.nullOutSpilledVariable(sessionContext3);
            videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem4);
            videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$2 = SpillingKt.nullOutSpilledVariable(strokeParams3);
            videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$3 = SpillingKt.nullOutSpilledVariable(nshVar2);
            videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$4 = SpillingKt.nullOutSpilledVariable(templateImageItem3);
            videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$5 = SpillingKt.nullOutSpilledVariable(templateImageItem5);
            videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.L$6 = templateImageItem7;
            videoStrokeApplyCoordinator$applyStrokeVisualOnly$1.label = 3;
            if (BuildersKt.withContext(main22, videoStrokeApplyCoordinator$applyStrokeVisualOnly$32, videoStrokeApplyCoordinator$applyStrokeVisualOnly$1) != coroutine_suspended) {
            }
        }
    }

    public final void i(com.heytap.health.watchface.business.creation.category.template.preview.session.a session, SessionContext sessionContext, int applyGeneration) {
        if (session.X(applyGeneration)) {
            session.W0(false);
            sessionContext.d().invoke(session);
        }
    }

    public final TemplateImageItem j(TemplateImageItem item, d artifacts) {
        artifacts.K().delete();
        s98.Companion companion = s98.INSTANCE;
        artifacts.q(s98.c.c).delete();
        artifacts.q(s98.d.c).delete();
        artifacts.q(s98.b.c).delete();
        String widgetId = item.getWidgetId();
        if (widgetId != null) {
            artifacts.I(widgetId).delete();
        }
        return TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, 1071906815, 3, null);
    }

    public final String k(String path) {
        if (path == null) {
            return null;
        }
        if (StringsKt.isBlank(path)) {
            path = null;
        }
        if (path == null) {
            return null;
        }
        File file = new File(path);
        if (!file.isFile() || file.length() <= 0) {
            file = null;
        }
        if (file != null) {
            return file.getAbsolutePath();
        }
        return null;
    }

    public final void l() {
        this.renderAnimatedStrokeUseCase.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TemplateImageItem m(TemplateImageItem targetItem, StrokeParams previousParams, StrokeParams params, d artifacts, nsh fileStore) {
        String str;
        if (previousParams.getStrokeWidth() != params.getStrokeWidth() || INSTANCE.d(previousParams.getStyle(), params.getStyle()) || previousParams.getColor() != params.getColor()) {
            return null;
        }
        String strK = k(targetItem.getStrokeCoverImagePath());
        if (strK == null && (strK = artifacts.F()) == null) {
            return null;
        }
        Bitmap dofBitmap = targetItem.getDofBitmap();
        boolean z = (dofBitmap != null && !dofBitmap.isRecycled() && dofBitmap.getWidth() > 0 && dofBitmap.getHeight() > 0) || k(targetItem.getDofBitmapPath()) != null;
        if (z) {
            String borderDofBitmapPath = targetItem.getBorderDofBitmapPath();
            if (borderDofBitmapPath == null) {
                borderDofBitmapPath = k(new File(VideoEditDraftIo.a.b(fileStore), "template_matting_outline.png").getAbsolutePath());
                str = borderDofBitmapPath;
            } else {
                if (k(borderDofBitmapPath) == null) {
                    borderDofBitmapPath = null;
                }
                if (borderDofBitmapPath == null) {
                }
                str = borderDofBitmapPath;
            }
        } else {
            str = null;
        }
        if (z && str == null) {
            return null;
        }
        yr6.a.d("VideoStrokeApplyCoord", "applyStroke reuse stroke_cover widgetId=" + targetItem.getWidgetId() + " path=" + strK);
        TemplateImageItem templateImageItemCopy$default = TemplateImageItem.copy$default(targetItem, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, str, strK, null, null, null, -1, -1610612737, 3, null);
        templateImageItemCopy$default.setBorderDofBitmap(z ? targetItem.getBorderDofBitmap() : null);
        return templateImageItemCopy$default;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ VideoStrokeApplyCoordinator(RenderAnimatedStrokeUseCase renderAnimatedStrokeUseCase, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new RenderAnimatedStrokeUseCase(null, 1, 0 == true ? 1 : 0) : renderAnimatedStrokeUseCase);
    }
}
