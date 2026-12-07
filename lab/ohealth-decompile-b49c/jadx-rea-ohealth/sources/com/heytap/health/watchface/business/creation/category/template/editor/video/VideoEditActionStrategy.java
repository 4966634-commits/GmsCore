package com.heytap.health.watchface.business.creation.category.template.editor.video;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watchface.business.creation.category.template.editor.MediaEditKind;
import com.heytap.health.watchface.business.creation.category.template.editor.action.CloudProbeResult;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.StrokeParams;
import com.heytap.health.watchface.business.creation.category.template.editor.io.VideoEditDraftIo;
import com.heytap.health.watchface.business.creation.category.template.editor.video.VideoEditActionStrategy;
import com.heytap.health.watchface.business.creation.category.template.editor.video.session.VideoEditSessionHelper;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.QueryVideoStrokeCapabilityUseCase;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoCoverAssetPrepareUseCase;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoEffectPipeline;
import com.heytap.health.watchface.business.creation.category.template.engine.palette.ImageContentType;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateLivephotoVideoMatting;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateVideoMattingException;
import com.oplus.aiunit.vision.ApplyCutoutRequest;
import com.oplus.aiunit.vision.ApplyDofRequest;
import com.oplus.aiunit.vision.ApplyStrokeRequest;
import com.oplus.aiunit.vision.CommitChangesRequest;
import com.oplus.aiunit.vision.DetectRequest;
import com.oplus.aiunit.vision.DetectResult;
import com.oplus.aiunit.vision.DiscardChangesRequest;
import com.oplus.aiunit.vision.FrameSlot;
import com.oplus.aiunit.vision.MediaEditDofTogglePlan;
import com.oplus.aiunit.vision.MediaEditSessionContext;
import com.oplus.aiunit.vision.MediaEditUiState;
import com.oplus.aiunit.vision.MediaStrokeBean;
import com.oplus.aiunit.vision.StrokeApplyPlan;
import com.oplus.aiunit.vision.StrokeCapabilitySnapshot;
import com.oplus.aiunit.vision.TemplateFrameItem;
import com.oplus.aiunit.vision.TemplateFrameSubContent;
import com.oplus.aiunit.vision.VideoEditGateContext;
import com.oplus.aiunit.vision.e3n;
import com.oplus.aiunit.vision.ejo;
import com.oplus.aiunit.vision.erm;
import com.oplus.aiunit.vision.g3n;
import com.oplus.aiunit.vision.hi5;
import com.oplus.aiunit.vision.k3n;
import com.oplus.aiunit.vision.kql;
import com.oplus.aiunit.vision.l78;
import com.oplus.aiunit.vision.ln1;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.ntm;
import com.oplus.aiunit.vision.q83;
import com.oplus.aiunit.vision.qgo;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.s98;
import com.oplus.aiunit.vision.vnb;
import com.oplus.aiunit.vision.yeo;
import com.oplus.aiunit.vision.yio;
import com.oplus.aiunit.vision.yr6;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000®\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 ^2\u00020\u0001:\u0001NB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010!\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\"J\u0018\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0082@¢\u0006\u0004\b%\u0010&J)\u0010-\u001a\u00020'*\u00020'2\u0006\u0010)\u001a\u00020(2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*H\u0002¢\u0006\u0004\b-\u0010.J'\u00102\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u000fH\u0002¢\u0006\u0004\b2\u00103J\u001d\u00105\u001a\b\u0012\u0004\u0012\u00020+0*2\u0006\u00104\u001a\u00020(H\u0002¢\u0006\u0004\b5\u00106J\u0017\u0010:\u001a\u0002092\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b:\u0010;J%\u0010@\u001a\u0004\u0018\u00010?2\b\u0010=\u001a\u0004\u0018\u00010<2\b\u0010>\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b@\u0010AJ\u0018\u0010C\u001a\u00020'2\u0006\u0010$\u001a\u00020BH\u0096@¢\u0006\u0004\bC\u0010DJ\u0018\u0010F\u001a\u00020\u00062\u0006\u0010$\u001a\u00020EH\u0096@¢\u0006\u0004\bF\u0010GJ\u001f\u0010H\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\bH\u0010IJ\u001f\u0010J\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\bJ\u0010IJ'\u0010K\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0014H\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010N\u001a\u00020MH\u0016¢\u0006\u0004\bN\u0010OJ/\u0010Q\u001a\u00020P2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\fH\u0016¢\u0006\u0004\bQ\u0010RJ\u0010\u0010T\u001a\u00020SH\u0096@¢\u0006\u0004\bT\u0010UJ\u0018\u0010W\u001a\u00020\u00062\u0006\u0010$\u001a\u00020VH\u0096@¢\u0006\u0004\bW\u0010XJ\u001a\u0010Z\u001a\u0004\u0018\u00010\u00062\u0006\u0010$\u001a\u00020YH\u0096@¢\u0006\u0004\bZ\u0010[J\u0018\u0010\\\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0096@¢\u0006\u0004\b\\\u0010&J\u0018\u0010^\u001a\u00020M2\u0006\u0010$\u001a\u00020]H\u0096@¢\u0006\u0004\b^\u0010_J\u000f\u0010`\u001a\u00020MH\u0016¢\u0006\u0004\b`\u0010OJ\u0017\u0010a\u001a\u00020M2\u0006\u0010\u0003\u001a\u000207H\u0016¢\u0006\u0004\ba\u0010bJ\u0015\u0010c\u001a\u0002092\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u00020+H\u0016¢\u0006\u0004\be\u0010fJ\u000f\u0010g\u001a\u00020+H\u0016¢\u0006\u0004\bg\u0010fJ\u0017\u0010k\u001a\u00020j2\u0006\u0010i\u001a\u00020hH\u0016¢\u0006\u0004\bk\u0010lR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010mR\u001a\u0010r\u001a\u00020n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bT\u0010o\u001a\u0004\bp\u0010qR\u001b\u0010w\u001a\u00020s8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010t\u001a\u0004\bu\u0010vR\u0014\u0010z\u001a\u00020x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010yR \u0010~\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020|0{8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010}R'\u0010\u0084\u0001\u001a\u0002098\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0004\bk\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R+\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0085\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\be\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R+\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bC\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001Ra\u0010\u009d\u0001\u001a;\u0012\u0016\u0012\u00140\f¢\u0006\u000f\b\u0094\u0001\u0012\n\b\u0095\u0001\u0012\u0005\b\b(\u0096\u0001\u0012\u0016\u0012\u00140\f¢\u0006\u000f\b\u0094\u0001\u0012\n\b\u0095\u0001\u0012\u0005\b\b(\u0097\u0001\u0012\u0004\u0012\u00020\f\u0018\u00010\u0093\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bg\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R+\u0010¤\u0001\u001a\u0005\u0018\u00010\u009e\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bF\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R+\u0010«\u0001\u001a\u0005\u0018\u00010¥\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bJ\u0010¦\u0001\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0006\b©\u0001\u0010ª\u0001R\u0018\u0010\u00ad\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bQ\u0010¬\u0001¨\u0006®\u0001"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/VideoEditActionStrategy;", "Lcom/oplus/aiunit/vision/vnb;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Lcom/oplus/aiunit/vision/nsh;", "fileStore", "v", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/nsh;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "", "D", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Z", "", "coverPath", "Landroid/graphics/Bitmap;", "y", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;", "previousParams", "nextParams", "dofEnabled", UserInfo.SEX_OTHER, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;Z)Z", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoEffectPipeline$a;", "step", ExifInterface.LONGITUDE_EAST, "(Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoEffectPipeline$a;)Z", "targetDof", "targetStroke", "Lcom/oplus/aiunit/vision/q83;", UserInfo.SEX_FEMALE, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/nsh;ZZ)Lcom/oplus/aiunit/vision/q83;", "Lcom/oplus/aiunit/vision/vh3;", "request", "G", "(Lcom/oplus/aiunit/vision/vh3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/bp5;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/QueryVideoStrokeCapabilityUseCase$a;", "strokeCap", "", "", "videoStyles", "P", "(Lcom/oplus/aiunit/vision/bp5;Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/QueryVideoStrokeCapabilityUseCase$a;Ljava/util/List;)Lcom/oplus/aiunit/vision/bp5;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/d;", "artifacts", "videoKey", "w", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/d;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "capability", "z", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/QueryVideoStrokeCapabilityUseCase$a;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/job;", "session", "Lcom/oplus/aiunit/vision/hgo;", "x", "(Lcom/oplus/aiunit/vision/job;)Lcom/oplus/aiunit/vision/hgo;", "Lcom/oplus/aiunit/vision/qnm;", "engine", "widgetId", "Lcom/oplus/aiunit/vision/itm;", "I", "(Lcom/oplus/aiunit/vision/qnm;Ljava/lang/String;)Lcom/oplus/aiunit/vision/itm;", "Lcom/oplus/aiunit/vision/ap5;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/ap5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/bm0;", "k", "(Lcom/oplus/aiunit/vision/bm0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/nsh;)Lcom/oplus/aiunit/vision/q83;", CmcdData.STREAM_TYPE_LIVE, "b", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/nsh;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;)Lcom/oplus/aiunit/vision/q83;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "Lcom/oplus/aiunit/vision/fql;", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;Z)Lcom/oplus/aiunit/vision/fql;", "Lcom/oplus/aiunit/vision/gql;", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/am0;", "f", "(Lcom/oplus/aiunit/vision/am0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/gm0;", "o", "(Lcom/oplus/aiunit/vision/gm0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", TtmlNode.TAG_P, "Lcom/oplus/aiunit/vision/ja6;", "n", "(Lcom/oplus/aiunit/vision/ja6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "release", "d", "(Lcom/oplus/aiunit/vision/job;)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lcom/oplus/aiunit/vision/nsh;)Lcom/oplus/aiunit/vision/hgo;", CmcdData.STREAMING_FORMAT_HLS, "()I", "j", "Lcom/oplus/aiunit/vision/mob;", "uiState", "Lcom/oplus/aiunit/vision/fob;", "g", "(Lcom/oplus/aiunit/vision/mob;)Lcom/oplus/aiunit/vision/fob;", "Landroid/content/Context;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditKind;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditKind;", "getKind", "()Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditKind;", "kind", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/QueryVideoStrokeCapabilityUseCase;", "Lkotlin/Lazy;", "B", "()Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/QueryVideoStrokeCapabilityUseCase;", "queryStrokeCapabilityUseCase", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoCoverAssetPrepareUseCase;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoCoverAssetPrepareUseCase;", "coverAssetPrepareUseCase", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/action/CloudProbeResult;", "Ljava/util/concurrent/ConcurrentHashMap;", "cloudProbeCache", "Lcom/oplus/aiunit/vision/hgo;", "getGateContext", "()Lcom/oplus/aiunit/vision/hgo;", "setGateContext", "(Lcom/oplus/aiunit/vision/hgo;)V", "gateContext", "Lcom/oplus/aiunit/vision/qgo;", "Lcom/oplus/aiunit/vision/qgo;", "getSaveContextProvider", "()Lcom/oplus/aiunit/vision/qgo;", "L", "(Lcom/oplus/aiunit/vision/qgo;)V", "saveContextProvider", "Lcom/oplus/aiunit/vision/yeo;", "Lcom/oplus/aiunit/vision/yeo;", "getDofContextProvider", "()Lcom/oplus/aiunit/vision/yeo;", "J", "(Lcom/oplus/aiunit/vision/yeo;)V", "dofContextProvider", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "depthEnabled", "outlineEnabled", "Lkotlin/jvm/functions/Function2;", "getPrewarmAvailabilityProvider", "()Lkotlin/jvm/functions/Function2;", "K", "(Lkotlin/jvm/functions/Function2;)V", "prewarmAvailabilityProvider", "Lcom/oplus/aiunit/vision/yio;", "Lcom/oplus/aiunit/vision/yio;", "getStrokeContextProvider", "()Lcom/oplus/aiunit/vision/yio;", "M", "(Lcom/oplus/aiunit/vision/yio;)V", "strokeContextProvider", "Lcom/oplus/aiunit/vision/ejo;", "Lcom/oplus/aiunit/vision/ejo;", "C", "()Lcom/oplus/aiunit/vision/ejo;", "N", "(Lcom/oplus/aiunit/vision/ejo;)V", "strokeVisualSyncProvider", "Z", "dofClickNeedsProduction", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoEditActionStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoEditActionStrategy.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/VideoEditActionStrategy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,733:1\n1#2:734\n295#3,2:735\n774#3:737\n865#3,2:738\n*S KotlinDebug\n*F\n+ 1 VideoEditActionStrategy.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/VideoEditActionStrategy\n*L\n241#1:735,2\n680#1:737\n680#1:738,2\n*E\n"})
/* loaded from: classes2.dex */
public final class VideoEditActionStrategy implements vnb {
    public static final int o = 8;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final MediaEditKind kind;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy queryStrokeCapabilityUseCase;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final VideoCoverAssetPrepareUseCase coverAssetPrepareUseCase;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentHashMap<String, CloudProbeResult> cloudProbeCache;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public VideoEditGateContext gateContext;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public qgo saveContextProvider;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public yeo dofContextProvider;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Function2<? super Boolean, ? super Boolean, Boolean> prewarmAvailabilityProvider;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public yio strokeContextProvider;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public ejo strokeVisualSyncProvider;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean dofClickNeedsProduction;

    /* JADX WARN: Multi-variable type inference failed */
    public VideoEditActionStrategy(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.kind = MediaEditKind.VIDEO;
        this.queryStrokeCapabilityUseCase = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.zeo
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VideoEditActionStrategy.H();
            }
        });
        this.coverAssetPrepareUseCase = new VideoCoverAssetPrepareUseCase(context, null, 2, 0 == true ? 1 : 0);
        this.cloudProbeCache = new ConcurrentHashMap<>();
        this.gateContext = new VideoEditGateContext(null, null, null, null, null, false, 62, null);
    }

    public static final QueryVideoStrokeCapabilityUseCase H() {
        return new QueryVideoStrokeCapabilityUseCase(null, 1, null);
    }

    @NotNull
    public final VideoEditGateContext A(@NotNull nsh fileStore) {
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        return VideoEditGateContext.b(this.gateContext, fileStore.getRoot().getAbsolutePath(), null, null, null, null, false, 62, null);
    }

    public final QueryVideoStrokeCapabilityUseCase B() {
        return (QueryVideoStrokeCapabilityUseCase) this.queryStrokeCapabilityUseCase.getValue();
    }

    @Nullable
    /* renamed from: C, reason: from getter */
    public final ejo getStrokeVisualSyncProvider() {
        return this.strokeVisualSyncProvider;
    }

    public final boolean D(TemplateImageItem item) {
        Bitmap dofBitmap = item.getDofBitmap();
        if (dofBitmap != null && !dofBitmap.isRecycled() && dofBitmap.getWidth() > 0 && dofBitmap.getHeight() > 0) {
            return true;
        }
        String dofBitmapPath = item.getDofBitmapPath();
        if (dofBitmapPath != null) {
            if (StringsKt.isBlank(dofBitmapPath)) {
                dofBitmapPath = null;
            }
            if (dofBitmapPath != null) {
                File file = new File(dofBitmapPath);
                if (file.isFile() && file.length() > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean E(VideoEffectPipeline.a step) {
        return (step instanceof VideoEffectPipeline.a.FuseFromMasks) || (step instanceof VideoEffectPipeline.a.ProduceThenFuse);
    }

    public final q83 F(TemplateImageItem item, nsh fileStore, boolean targetDof, boolean targetStroke) {
        if (!targetDof && item.getDofEnabled()) {
            return q83.c.a;
        }
        if (!targetStroke && item.getStrokeParams().getEnabled() && targetDof == item.getDofEnabled()) {
            return q83.c.a;
        }
        VideoEffectPipeline.a aVarK = VideoEffectPipeline.a.k(item, targetDof, targetStroke, com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d.INSTANCE.b(VideoEditDraftIo.a.c(fileStore)));
        if ((aVarK instanceof VideoEffectPipeline.a.PlayFused) || (aVarK instanceof VideoEffectPipeline.a.FuseFromMasks) || Intrinsics.areEqual(aVarK, VideoEffectPipeline.a.c.a)) {
            return new q83.Cached(true, null, null, 6, null);
        }
        if (aVarK instanceof VideoEffectPipeline.a.ProduceThenFuse) {
            return q83.c.a;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final Object G(CommitChangesRequest commitChangesRequest, Continuation<? super TemplateImageItem> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new VideoEditActionStrategy$promoteStashedSlot$2(commitChangesRequest, null), continuation);
    }

    public final TemplateFrameItem I(qnm engine, String widgetId) {
        l78 framePalette;
        if (engine == null || (framePalette = engine.getFramePalette()) == null) {
            return null;
        }
        FrameSlot n78VarF = framePalette.f(widgetId);
        if (n78VarF == null && (n78VarF = (FrameSlot) CollectionsKt.firstOrNull((List) framePalette.d())) == null) {
            return null;
        }
        String strH = n78VarF.getId();
        String strL = n78VarF.getRelatedId();
        String strA = n78VarF.a();
        String strB = n78VarF.b();
        String strE = n78VarF.e();
        String strN = n78VarF.n();
        String strD = n78VarF.d();
        String strJ = n78VarF.j();
        String strA2 = n78VarF.a();
        String str = !StringsKt.isBlank(strA2) ? strA2 : null;
        String strB2 = n78VarF.b();
        String str2 = !StringsKt.isBlank(strB2) ? strB2 : null;
        boolean zC = n78VarF.getForceNoTint();
        String strE2 = n78VarF.e();
        String str3 = !StringsKt.isBlank(strE2) ? strE2 : null;
        String strN2 = n78VarF.n();
        String str4 = !StringsKt.isBlank(strN2) ? strN2 : null;
        String strD2 = n78VarF.d();
        return new TemplateFrameItem(strH, strL, strJ, strA, strB, strE, strN, strD, null, null, null, null, null, CollectionsKt.listOf(new TemplateFrameSubContent(str, str2, zC, str3, str4, !StringsKt.isBlank(strD2) ? strD2 : null, null, null, null, null, ntm.b(n78VarF.g()), 960, null)), 7936, null);
    }

    public final void J(@Nullable yeo yeoVar) {
        this.dofContextProvider = yeoVar;
    }

    public final void K(@Nullable Function2<? super Boolean, ? super Boolean, Boolean> function2) {
        this.prewarmAvailabilityProvider = function2;
    }

    public final void L(@Nullable qgo qgoVar) {
        this.saveContextProvider = qgoVar;
    }

    public final void M(@Nullable yio yioVar) {
        this.strokeContextProvider = yioVar;
    }

    public final void N(@Nullable ejo ejoVar) {
        this.strokeVisualSyncProvider = ejoVar;
    }

    public final boolean O(TemplateImageItem item, StrokeParams previousParams, StrokeParams nextParams, boolean dofEnabled) {
        if (!nextParams.getEnabled()) {
            return false;
        }
        if (previousParams.getStrokeWidth() == nextParams.getStrokeWidth() && previousParams.getStyle() == nextParams.getStyle()) {
            return E(VideoEffectPipeline.l(VideoEffectPipeline.a, item, dofEnabled, true, null, 8, null));
        }
        return true;
    }

    public final DetectResult P(DetectResult detectResult, QueryVideoStrokeCapabilityUseCase.Capability capability, List<Integer> list) {
        return DetectResult.b(detectResult, null, null, null, null, null, new MediaEditUiState(detectResult.getSupportsDof(), detectResult.getSupportsCutout(), detectResult.getSupportsStroke(), null, null, false, detectResult.getTemplateItem().getDofEnabled(), detectResult.getTemplateItem().getDofEnabled(), new MediaStrokeBean(StrokeParams.INSTANCE.d(StrokeParams.copy$default(kql.a(detectResult.getTemplateItem().getStrokeParams()), false, true, 0, 0.0f, 0.0f, 0, 0, 125, null), list), capability.getSupportDynamic(), list), false, false, 56, null), null, 0, 0, null, null, null, 4063, null);
    }

    @Override // com.oplus.aiunit.vision.vnb
    public void a() {
        this.cloudProbeCache.clear();
    }

    @Override // com.oplus.aiunit.vision.vnb
    @NotNull
    public q83 b(@NotNull TemplateImageItem item, @NotNull nsh fileStore, @NotNull StrokeParams nextParams) throws TemplateVideoMattingException {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        Intrinsics.checkNotNullParameter(nextParams, "nextParams");
        if (!nextParams.getEnabled()) {
            return q83.c.a;
        }
        String sourceUri = item.getSourceUri();
        if (sourceUri != null) {
            if (StringsKt.isBlank(sourceUri)) {
                sourceUri = null;
            }
            if (sourceUri != null) {
                String videoContentKey = item.getVideoContentKey();
                if (videoContentKey == null || StringsKt.isBlank(videoContentKey)) {
                    videoContentKey = null;
                }
                com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d dVarB = com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d.INSTANCE.b(VideoEditDraftIo.a.c(fileStore));
                if (dVarB == null) {
                    return q83.c.a;
                }
                if (dVarB.d() && !hi5.a.b(dVarB.g())) {
                    yr6.a.f("VideoEditActionStrategy", "prepareStrokeApply contours unusable widgetId=" + item.getWidgetId());
                    return new q83.a(Integer.valueOf(R$string.watch_face_video_stroke_processing), Integer.valueOf(R$string.watch_face_share_code_action_failed), new VideoEditActionStrategy$prepareStrokeApply$1(item, null));
                }
                if (videoContentKey == null || !dVarB.d()) {
                    return new q83.a(Integer.valueOf(R$string.watch_face_video_stroke_processing), Integer.valueOf(R$string.watch_face_share_code_action_failed), new VideoEditActionStrategy$prepareStrokeApply$2(this, videoContentKey, sourceUri, item, dVarB, null));
                }
                TemplateImageItem templateImageItemW = w(item, dVarB, videoContentKey);
                yr6.a.d("VideoEditActionStrategy", "prepareStrokeApply cached hit widgetId=" + item.getWidgetId());
                return new q83.Cached(true, templateImageItemW, null, 4, null);
            }
        }
        return q83.c.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.oplus.aiunit.vision.vnb
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object c(@NotNull Continuation<? super StrokeCapabilitySnapshot> continuation) throws Throwable {
        VideoEditActionStrategy$queryStrokeCapability$1 videoEditActionStrategy$queryStrokeCapability$1;
        if (continuation instanceof VideoEditActionStrategy$queryStrokeCapability$1) {
            videoEditActionStrategy$queryStrokeCapability$1 = (VideoEditActionStrategy$queryStrokeCapability$1) continuation;
            int i = videoEditActionStrategy$queryStrokeCapability$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                videoEditActionStrategy$queryStrokeCapability$1.label = i - Integer.MIN_VALUE;
            } else {
                videoEditActionStrategy$queryStrokeCapability$1 = new VideoEditActionStrategy$queryStrokeCapability$1(this, continuation);
            }
        }
        Object objA = videoEditActionStrategy$queryStrokeCapability$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = videoEditActionStrategy$queryStrokeCapability$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            QueryVideoStrokeCapabilityUseCase queryVideoStrokeCapabilityUseCaseB = B();
            videoEditActionStrategy$queryStrokeCapability$1.label = 1;
            objA = queryVideoStrokeCapabilityUseCaseB.a(videoEditActionStrategy$queryStrokeCapability$1);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        QueryVideoStrokeCapabilityUseCase.Capability capability = (QueryVideoStrokeCapabilityUseCase.Capability) objA;
        return new StrokeCapabilitySnapshot(capability.getSupported(), capability.getSupportDynamic(), capability.a());
    }

    @Override // com.oplus.aiunit.vision.vnb
    public void d(@NotNull MediaEditSessionContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.gateContext = x(context);
    }

    @Override // com.oplus.aiunit.vision.vnb
    @NotNull
    public q83 e(@NotNull TemplateImageItem item, @NotNull nsh fileStore) {
        TemplateImageItem templateImageItem;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        boolean dofEnabled = item.getDofEnabled();
        boolean z = !dofEnabled;
        if (!dofEnabled) {
            templateImageItem = item;
            boolean z2 = E(VideoEffectPipeline.l(VideoEffectPipeline.a, templateImageItem, z, item.getStrokeParams().getEnabled(), null, 8, null));
            this.dofClickNeedsProduction = z2;
            return F(templateImageItem, fileStore, z, templateImageItem.getStrokeParams().getEnabled());
        }
        templateImageItem = item;
        this.dofClickNeedsProduction = z2;
        return F(templateImageItem, fileStore, z, templateImageItem.getStrokeParams().getEnabled());
    }

    @Override // com.oplus.aiunit.vision.vnb
    @Nullable
    public Object f(@NotNull ApplyCutoutRequest applyCutoutRequest, @NotNull Continuation<? super TemplateImageItem> continuation) {
        return applyCutoutRequest.getItem();
    }

    @Override // com.oplus.aiunit.vision.vnb
    @NotNull
    public MediaEditDofTogglePlan g(@NotNull MediaEditUiState uiState) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        boolean z3 = !uiState.getDofState();
        Function2<? super Boolean, ? super Boolean, Boolean> function2 = this.prewarmAvailabilityProvider;
        if (function2 == null || !function2.invoke(Boolean.valueOf(z3), Boolean.valueOf(uiState.getStroke().getParams().getEnabled())).booleanValue()) {
            z = false;
            z2 = false;
        } else {
            z = true;
            z2 = false;
        }
        return new MediaEditDofTogglePlan(false, null, z3, true, (z || !this.dofClickNeedsProduction) ? z2 : true, Integer.valueOf(R$string.watch_face_video_stroke_processing), 2, null);
    }

    @Override // com.oplus.aiunit.vision.vnb
    @NotNull
    public MediaEditKind getKind() {
        return this.kind;
    }

    @Override // com.oplus.aiunit.vision.vnb
    public int h() {
        return R$string.watch_face_video_stroke_processing;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0362  */
    @Override // com.oplus.aiunit.vision.vnb
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object i(@NotNull DetectRequest detectRequest, @NotNull Continuation<? super DetectResult> continuation) throws Throwable {
        VideoEditActionStrategy$detect$1 videoEditActionStrategy$detect$1;
        String absolutePath;
        DetectRequest detectRequest2;
        QueryVideoStrokeCapabilityUseCase.Capability capability;
        String str;
        List<Integer> list;
        DetectRequest detectRequest3;
        Object objWithContext;
        List<Integer> list2;
        VideoCoverAssetPrepareUseCase.Result bVar;
        QueryVideoStrokeCapabilityUseCase.Capability capability2;
        DetectRequest detectRequest4;
        Bitmap bitmap;
        Bitmap bitmap2;
        List<Integer> list3;
        QueryVideoStrokeCapabilityUseCase.Capability capability3;
        DetectRequest detectRequest5;
        boolean zA;
        boolean zD;
        TemplateImageItem templateImageItemV;
        TemplateImageItem templateImageItemCopy$default;
        DetectRequest detectRequest6;
        if (continuation instanceof VideoEditActionStrategy$detect$1) {
            videoEditActionStrategy$detect$1 = (VideoEditActionStrategy$detect$1) continuation;
            int i = videoEditActionStrategy$detect$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                videoEditActionStrategy$detect$1.label = i - Integer.MIN_VALUE;
            } else {
                videoEditActionStrategy$detect$1 = new VideoEditActionStrategy$detect$1(this, continuation);
            }
        }
        VideoEditActionStrategy$detect$1 videoEditActionStrategy$detect$12 = videoEditActionStrategy$detect$1;
        Object objA = videoEditActionStrategy$detect$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = videoEditActionStrategy$detect$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            absolutePath = detectRequest.getFileStore().getRoot().getAbsolutePath();
            QueryVideoStrokeCapabilityUseCase queryVideoStrokeCapabilityUseCaseB = B();
            detectRequest2 = detectRequest;
            videoEditActionStrategy$detect$12.L$0 = detectRequest2;
            videoEditActionStrategy$detect$12.L$1 = absolutePath;
            videoEditActionStrategy$detect$12.label = 1;
            objA = queryVideoStrokeCapabilityUseCaseB.a(videoEditActionStrategy$detect$12);
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                list = (List) videoEditActionStrategy$detect$12.L$3;
                capability = (QueryVideoStrokeCapabilityUseCase.Capability) videoEditActionStrategy$detect$12.L$2;
                str = (String) videoEditActionStrategy$detect$12.L$1;
                detectRequest3 = (DetectRequest) videoEditActionStrategy$detect$12.L$0;
                ResultKt.throwOnFailure(objA);
                VideoCoverAssetPrepareUseCase.Result bVar2 = (VideoCoverAssetPrepareUseCase.Result) objA;
                CoroutineDispatcher io2 = Dispatchers.getIO();
                VideoEditActionStrategy$detect$coverBitmap$1 videoEditActionStrategy$detect$coverBitmap$1 = new VideoEditActionStrategy$detect$coverBitmap$1(this, bVar2, null);
                videoEditActionStrategy$detect$12.L$0 = detectRequest3;
                videoEditActionStrategy$detect$12.L$1 = str;
                videoEditActionStrategy$detect$12.L$2 = capability;
                videoEditActionStrategy$detect$12.L$3 = list;
                videoEditActionStrategy$detect$12.L$4 = bVar2;
                videoEditActionStrategy$detect$12.label = 3;
                objWithContext = BuildersKt.withContext(io2, videoEditActionStrategy$detect$coverBitmap$1, videoEditActionStrategy$detect$12);
                if (objWithContext != coroutine_suspended) {
                    list2 = list;
                    bVar = bVar2;
                    objA = objWithContext;
                    capability2 = capability;
                    String str2 = str;
                    detectRequest4 = detectRequest3;
                    bitmap = (Bitmap) objA;
                    VideoCoverAssetPrepareUseCase.Result bVar3 = bVar;
                    VideoEditSessionHelper videoEditSessionHelper = VideoEditSessionHelper.a;
                    Context context = this.context;
                    VideoEditGateContext videoEditGateContextB = VideoEditGateContext.b(this.gateContext, str2, null, null, null, null, false, 62, null);
                    TemplateImageItem templateImageItemC = bVar3.getTemplateItem();
                    videoEditActionStrategy$detect$12.L$0 = detectRequest4;
                    videoEditActionStrategy$detect$12.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    videoEditActionStrategy$detect$12.L$2 = capability2;
                    videoEditActionStrategy$detect$12.L$3 = list2;
                    videoEditActionStrategy$detect$12.L$4 = SpillingKt.nullOutSpilledVariable(bVar3);
                    videoEditActionStrategy$detect$12.L$5 = bitmap;
                    videoEditActionStrategy$detect$12.label = 4;
                    objA = videoEditSessionHelper.f(context, videoEditGateContextB, templateImageItemC, bitmap, false, videoEditActionStrategy$detect$12);
                    if (objA != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bitmap2 = (Bitmap) videoEditActionStrategy$detect$12.L$5;
                list3 = (List) videoEditActionStrategy$detect$12.L$3;
                capability3 = (QueryVideoStrokeCapabilityUseCase.Capability) videoEditActionStrategy$detect$12.L$2;
                detectRequest5 = (DetectRequest) videoEditActionStrategy$detect$12.L$0;
                try {
                    ResultKt.throwOnFailure(objA);
                    DetectResult detectResult = (DetectResult) objA;
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                        bitmap2.recycle();
                    }
                    TemplateImageItem templateItem = detectResult.getTemplateItem();
                    boolean z = !capability3.getSupported() && capability3.getSupportDynamic();
                    zA = TemplateLivephotoVideoMatting.INSTANCE.a(this.context);
                    boolean zIsLinkage = templateItem.isLinkage();
                    zD = g3n.a.d(templateItem);
                    boolean zD2 = D(detectRequest5.getItem());
                    Boolean boolBoxBoolean = ((!zA || zD2) && zD) ? Boxing.boxBoolean(true) : null;
                    Boolean bool = boolBoxBoolean;
                    Boolean boolBoxBoolean2 = (!zA && z) ? Boxing.boxBoolean(true) : null;
                    templateImageItemV = v(TemplateImageItem.copy$default(templateItem, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, !Intrinsics.areEqual(boolBoxBoolean, Boxing.boxBoolean(true)) && templateItem.getDofEnabled(), false, false, null, false, false, templateItem.isCoop(), 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -5, 3, null), detectRequest5.getFileStore());
                    if (templateImageItemV.isUninitializedContentTransform()) {
                        templateImageItemV = templateImageItemV.isCoop() ? com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.a.a.a(templateImageItemV, this.context, detectRequest5.getFileStore()) : erm.a.o(templateImageItemV, this.context);
                    }
                    templateImageItemCopy$default = templateImageItemV;
                    int screenWidth = detectRequest5.getDeviceInfo().getScreenWidth();
                    int screenHeight = detectRequest5.getDeviceInfo().getScreenHeight();
                    if (!templateImageItemCopy$default.isUninitializedContentTransform() || screenWidth <= 0 || screenHeight <= 0) {
                        detectRequest6 = detectRequest5;
                    } else {
                        Integer numBoxInt = Boxing.boxInt(templateImageItemCopy$default.getContentViewWidth());
                        if (numBoxInt.intValue() <= 0) {
                            numBoxInt = null;
                        }
                        int iIntValue = numBoxInt != null ? numBoxInt.intValue() : screenWidth;
                        detectRequest6 = detectRequest5;
                        float f = screenWidth / iIntValue;
                        if (iIntValue != screenWidth || templateImageItemCopy$default.getContentViewHeight() != screenHeight) {
                            templateImageItemCopy$default = TemplateImageItem.copy$default(templateImageItemCopy$default, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, templateImageItemCopy$default.getContentScale() * f, templateImageItemCopy$default.getContentTranslateX() * f, templateImageItemCopy$default.getContentTranslateY() * f, screenWidth, screenHeight, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -249, 3, null);
                        }
                    }
                    TemplateImageItem templateImageItem = templateImageItemCopy$default;
                    String str3 = "noVideoFgMask";
                    String str4 = zA ? "deviceUnsupported" : !zIsLinkage ? "notLinkage" : bool == null ? "noVideoFgMask" : "n/a";
                    if (zA && !zD2) {
                        str3 = "deviceUnsupported";
                    } else if (zD) {
                        str3 = !zA ? "carriedDof" : "ok";
                    }
                    List<Integer> list4 = list3;
                    QueryVideoStrokeCapabilityUseCase.Capability capability4 = capability3;
                    yr6.a.d("VideoEditActionStrategy", "detect capability widgetId=" + detectRequest6.getItem().getWidgetId() + " reason=" + str3 + " cutoutReason=" + str4 + " linkage=" + zIsLinkage + " hasVideoFgMask=" + zD + " isNewImage=" + detectRequest6.getIsNewImage() + " carriedDof=" + zD2 + " baseDof=" + detectResult.getSupportsDof() + " sdkStroke=" + z + " supportsDof=" + bool + " supportsCutout=" + ((Object) null) + " supportsStroke=" + boolBoxBoolean2 + " scale=" + templateImageItem.getContentScale() + " tw=" + templateImageItem.getTextureWindowVisibleW() + "x" + templateImageItem.getTextureWindowVisibleH());
                    return P(DetectResult.b(detectResult, bool, null, boolBoxBoolean2, templateImageItem, null, null, null, 0, 0, null, null, null, 4080, null), capability4, list4);
                } catch (Throwable th) {
                    th = th;
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                        bitmap2.recycle();
                    }
                    throw th;
                }
            }
            bVar = (VideoCoverAssetPrepareUseCase.Result) videoEditActionStrategy$detect$12.L$4;
            List<Integer> list5 = (List) videoEditActionStrategy$detect$12.L$3;
            capability = (QueryVideoStrokeCapabilityUseCase.Capability) videoEditActionStrategy$detect$12.L$2;
            str = (String) videoEditActionStrategy$detect$12.L$1;
            detectRequest3 = (DetectRequest) videoEditActionStrategy$detect$12.L$0;
            ResultKt.throwOnFailure(objA);
            list2 = list5;
            capability2 = capability;
            String str22 = str;
            detectRequest4 = detectRequest3;
            bitmap = (Bitmap) objA;
            VideoCoverAssetPrepareUseCase.Result bVar32 = bVar;
            try {
                VideoEditSessionHelper videoEditSessionHelper2 = VideoEditSessionHelper.a;
                Context context2 = this.context;
                VideoEditGateContext videoEditGateContextB2 = VideoEditGateContext.b(this.gateContext, str22, null, null, null, null, false, 62, null);
                TemplateImageItem templateImageItemC2 = bVar32.getTemplateItem();
                videoEditActionStrategy$detect$12.L$0 = detectRequest4;
                videoEditActionStrategy$detect$12.L$1 = SpillingKt.nullOutSpilledVariable(str22);
                videoEditActionStrategy$detect$12.L$2 = capability2;
                videoEditActionStrategy$detect$12.L$3 = list2;
                videoEditActionStrategy$detect$12.L$4 = SpillingKt.nullOutSpilledVariable(bVar32);
                videoEditActionStrategy$detect$12.L$5 = bitmap;
                videoEditActionStrategy$detect$12.label = 4;
                objA = videoEditSessionHelper2.f(context2, videoEditGateContextB2, templateImageItemC2, bitmap, false, videoEditActionStrategy$detect$12);
                if (objA != coroutine_suspended) {
                    bitmap2 = bitmap;
                    list3 = list2;
                    capability3 = capability2;
                    detectRequest5 = detectRequest4;
                    DetectResult detectResult2 = (DetectResult) objA;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                    }
                    TemplateImageItem templateItem2 = detectResult2.getTemplateItem();
                    if (capability3.getSupported()) {
                    }
                    zA = TemplateLivephotoVideoMatting.INSTANCE.a(this.context);
                    boolean zIsLinkage2 = templateItem2.isLinkage();
                    zD = g3n.a.d(templateItem2);
                    boolean zD22 = D(detectRequest5.getItem());
                    if (zA) {
                    }
                    Boolean bool2 = boolBoxBoolean;
                    Boolean boolBoxBoolean22 = (!zA && z) ? Boxing.boxBoolean(true) : null;
                    templateImageItemV = v(TemplateImageItem.copy$default(templateItem2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, !Intrinsics.areEqual(boolBoxBoolean, Boxing.boxBoolean(true)) && templateItem2.getDofEnabled(), false, false, null, false, false, templateItem2.isCoop(), 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -5, 3, null), detectRequest5.getFileStore());
                    if (templateImageItemV.isUninitializedContentTransform()) {
                    }
                    templateImageItemCopy$default = templateImageItemV;
                    int screenWidth2 = detectRequest5.getDeviceInfo().getScreenWidth();
                    int screenHeight2 = detectRequest5.getDeviceInfo().getScreenHeight();
                    if (templateImageItemCopy$default.isUninitializedContentTransform()) {
                        detectRequest6 = detectRequest5;
                    }
                    TemplateImageItem templateImageItem2 = templateImageItemCopy$default;
                    String str32 = "noVideoFgMask";
                    if (zA) {
                    }
                    if (zA) {
                        if (zD) {
                        }
                    }
                    List<Integer> list42 = list3;
                    QueryVideoStrokeCapabilityUseCase.Capability capability42 = capability3;
                    yr6.a.d("VideoEditActionStrategy", "detect capability widgetId=" + detectRequest6.getItem().getWidgetId() + " reason=" + str32 + " cutoutReason=" + str4 + " linkage=" + zIsLinkage2 + " hasVideoFgMask=" + zD + " isNewImage=" + detectRequest6.getIsNewImage() + " carriedDof=" + zD22 + " baseDof=" + detectResult2.getSupportsDof() + " sdkStroke=" + z + " supportsDof=" + bool2 + " supportsCutout=" + ((Object) null) + " supportsStroke=" + boolBoxBoolean22 + " scale=" + templateImageItem2.getContentScale() + " tw=" + templateImageItem2.getTextureWindowVisibleW() + "x" + templateImageItem2.getTextureWindowVisibleH());
                    return P(DetectResult.b(detectResult2, bool2, null, boolBoxBoolean22, templateImageItem2, null, null, null, 0, 0, null, null, null, 4080, null), capability42, list42);
                }
                return coroutine_suspended;
            } catch (Throwable th2) {
                th = th2;
                bitmap2 = bitmap;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                }
                throw th;
            }
        }
        absolutePath = (String) videoEditActionStrategy$detect$12.L$1;
        detectRequest2 = (DetectRequest) videoEditActionStrategy$detect$12.L$0;
        ResultKt.throwOnFailure(objA);
        QueryVideoStrokeCapabilityUseCase.Capability capability5 = (QueryVideoStrokeCapabilityUseCase.Capability) objA;
        List<Integer> listZ = z(capability5);
        CoroutineDispatcher io3 = Dispatchers.getIO();
        VideoEditActionStrategy$detect$coverPrepare$1 videoEditActionStrategy$detect$coverPrepare$1 = new VideoEditActionStrategy$detect$coverPrepare$1(detectRequest2, this, null);
        videoEditActionStrategy$detect$12.L$0 = detectRequest2;
        videoEditActionStrategy$detect$12.L$1 = absolutePath;
        videoEditActionStrategy$detect$12.L$2 = capability5;
        videoEditActionStrategy$detect$12.L$3 = listZ;
        videoEditActionStrategy$detect$12.label = 2;
        Object objWithContext2 = BuildersKt.withContext(io3, videoEditActionStrategy$detect$coverPrepare$1, videoEditActionStrategy$detect$12);
        if (objWithContext2 != coroutine_suspended) {
            capability = capability5;
            objA = objWithContext2;
            DetectRequest detectRequest7 = detectRequest2;
            str = absolutePath;
            list = listZ;
            detectRequest3 = detectRequest7;
            VideoCoverAssetPrepareUseCase.Result bVar22 = (VideoCoverAssetPrepareUseCase.Result) objA;
            CoroutineDispatcher io22 = Dispatchers.getIO();
            VideoEditActionStrategy$detect$coverBitmap$1 videoEditActionStrategy$detect$coverBitmap$12 = new VideoEditActionStrategy$detect$coverBitmap$1(this, bVar22, null);
            videoEditActionStrategy$detect$12.L$0 = detectRequest3;
            videoEditActionStrategy$detect$12.L$1 = str;
            videoEditActionStrategy$detect$12.L$2 = capability;
            videoEditActionStrategy$detect$12.L$3 = list;
            videoEditActionStrategy$detect$12.L$4 = bVar22;
            videoEditActionStrategy$detect$12.label = 3;
            objWithContext = BuildersKt.withContext(io22, videoEditActionStrategy$detect$coverBitmap$12, videoEditActionStrategy$detect$12);
            if (objWithContext != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    @Override // com.oplus.aiunit.vision.vnb
    public int j() {
        return R$string.watch_face_video_save_fail;
    }

    @Override // com.oplus.aiunit.vision.vnb
    @Nullable
    public Object k(@NotNull ApplyDofRequest applyDofRequest, @NotNull Continuation<? super TemplateImageItem> continuation) {
        yeo yeoVar = this.dofContextProvider;
        return yeoVar == null ? TemplateImageItem.copy$default(applyDofRequest.getItem(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, applyDofRequest.getEnabled(), false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null) : yeoVar.a(applyDofRequest.getItem(), applyDofRequest.getEnabled(), applyDofRequest.getFileStore(), continuation);
    }

    @Override // com.oplus.aiunit.vision.vnb
    @NotNull
    public q83 l(@NotNull TemplateImageItem item, @NotNull nsh fileStore) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        return F(item, fileStore, item.getDofEnabled(), !item.getStrokeParams().getEnabled());
    }

    @Override // com.oplus.aiunit.vision.vnb
    @NotNull
    public StrokeApplyPlan m(@NotNull TemplateImageItem item, @NotNull StrokeParams previousParams, @NotNull StrokeParams nextParams, boolean dofEnabled) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(previousParams, "previousParams");
        Intrinsics.checkNotNullParameter(nextParams, "nextParams");
        Function2<? super Boolean, ? super Boolean, Boolean> function2 = this.prewarmAvailabilityProvider;
        return new StrokeApplyPlan((function2 == null || !function2.invoke(Boolean.valueOf(dofEnabled), Boolean.valueOf(nextParams.getEnabled())).booleanValue()) && O(item, previousParams, nextParams, dofEnabled), Dispatchers.getMain().getImmediate(), Integer.valueOf(R$string.watch_face_video_stroke_processing));
    }

    @Override // com.oplus.aiunit.vision.vnb
    @Nullable
    public Object n(@NotNull DiscardChangesRequest discardChangesRequest, @NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new VideoEditActionStrategy$discardChanges$2(discardChangesRequest, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.vnb
    @Nullable
    public Object o(@NotNull ApplyStrokeRequest applyStrokeRequest, @NotNull Continuation<? super TemplateImageItem> continuation) {
        yio yioVar = this.strokeContextProvider;
        if (yioVar != null) {
            return yioVar.a(applyStrokeRequest.getItem(), applyStrokeRequest.getParams(), applyStrokeRequest.getFileStore(), continuation);
        }
        yr6.a.f("VideoEditActionStrategy", "applyStroke strokeContextProvider null widgetId=" + applyStrokeRequest.getItem().getWidgetId());
        return null;
    }

    @Override // com.oplus.aiunit.vision.vnb
    @Nullable
    public Object p(@NotNull CommitChangesRequest commitChangesRequest, @NotNull Continuation<? super TemplateImageItem> continuation) {
        qgo qgoVar = this.saveContextProvider;
        return qgoVar == null ? G(commitChangesRequest, continuation) : BuildersKt.withContext(Dispatchers.getMain(), new VideoEditActionStrategy$commitChanges$2(qgoVar, commitChangesRequest, null), continuation);
    }

    @Override // com.oplus.aiunit.vision.vnb
    public void release() {
        this.saveContextProvider = null;
        this.dofContextProvider = null;
        this.strokeContextProvider = null;
        this.strokeVisualSyncProvider = null;
        B().b();
        a();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f A[EDGE_INSN: B:36:0x006f->B:30:0x006f BREAK  A[LOOP:0: B:25:0x0055->B:38:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TemplateImageItem v(TemplateImageItem item, nsh fileStore) {
        String videoFusedUri;
        com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d dVarB;
        String strE;
        Iterator it;
        File file;
        if (item.isCoop() && (((videoFusedUri = item.getVideoFusedUri()) == null || StringsKt.isBlank(videoFusedUri)) && (dVarB = com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d.INSTANCE.b(VideoEditDraftIo.a.c(fileStore))) != null && (strE = dVarB.E()) != null)) {
            String widgetId = item.getWidgetId();
            Object obj = null;
            if (widgetId == null) {
                widgetId = "idx_no";
                it = CollectionsKt.listOf((Object[]) new File[]{dVarB.I(widgetId), dVarB.q(s98.c.c)}).iterator();
                while (true) {
                    if (it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (k3n.a.a(((File) next).getAbsolutePath())) {
                        obj = next;
                        break;
                    }
                }
                file = (File) obj;
                if (file != null) {
                    TemplateImageItem templateImageItemP = e3n.p(item, strE);
                    String absolutePath = file.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    return e3n.o(templateImageItemP, absolutePath, s98.c.c);
                }
            } else {
                if (StringsKt.isBlank(widgetId)) {
                    widgetId = null;
                }
                if (widgetId == null) {
                }
                it = CollectionsKt.listOf((Object[]) new File[]{dVarB.I(widgetId), dVarB.q(s98.c.c)}).iterator();
                while (true) {
                    if (it.hasNext()) {
                    }
                }
                file = (File) obj;
                if (file != null) {
                }
            }
        }
        return item;
    }

    public final TemplateImageItem w(TemplateImageItem item, com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d artifacts, String videoKey) throws TemplateVideoMattingException {
        String strE = artifacts.E();
        if (strE != null) {
            return TemplateImageItem.copy$default(com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.c.a.a(item, strE), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, videoKey, false, false, null, null, null, null, null, null, -1, -33554433, 3, null);
        }
        throw new TemplateVideoMattingException("matting mask missing key=" + videoKey, null, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final VideoEditGateContext x(MediaEditSessionContext session) {
        boolean z;
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a imagePalette;
        ImageContentType contentType;
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a imagePalette2;
        qnm template = session.getTemplate();
        String saveDirPath = session.getSaveDirPath();
        TemplateFrameItem templateFrameItemI = I(template, session.getWidgetId());
        String elementBgShadeMaskPath = null;
        String rootDir = template != null ? template.getRootDir() : null;
        if (template != null && (imagePalette2 = template.getImagePalette()) != null) {
            elementBgShadeMaskPath = imagePalette2.getElementBgShadeMaskPath();
        }
        String str = elementBgShadeMaskPath;
        if (template == null || (imagePalette = template.getImagePalette()) == null || (contentType = imagePalette.getContentType()) == null) {
            z = false;
        } else {
            z = true;
            if (!contentType.isMulti()) {
            }
        }
        return new VideoEditGateContext(saveDirPath, template, templateFrameItemI, rootDir, str, z);
    }

    public final Bitmap y(String coverPath) {
        if (coverPath == null) {
            return null;
        }
        if (StringsKt.isBlank(coverPath)) {
            coverPath = null;
        }
        if (coverPath == null) {
            return null;
        }
        File file = new File(coverPath);
        if (!file.isFile() || file.length() <= 0) {
            return null;
        }
        return ln1.b(file.getAbsolutePath());
    }

    public final List<Integer> z(QueryVideoStrokeCapabilityUseCase.Capability capability) {
        List<Integer> listListOf = CollectionsKt.listOf((Object[]) new Integer[]{4, 5, 6});
        if (!capability.getSupportDynamic()) {
            return CollectionsKt.emptyList();
        }
        List<Integer> listA = capability.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            if (listListOf.contains(Integer.valueOf(((Number) obj).intValue()))) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            listListOf = arrayList;
        }
        return listListOf;
    }
}
