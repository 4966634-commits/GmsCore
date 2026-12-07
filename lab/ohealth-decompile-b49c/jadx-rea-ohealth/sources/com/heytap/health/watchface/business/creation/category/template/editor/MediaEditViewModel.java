package com.heytap.health.watchface.business.creation.category.template.editor;

import android.app.Application;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.StringRes;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.editor.MediaEditViewModel;
import com.heytap.health.watchface.business.creation.category.template.editor.a;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.StrokeParams;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeApplyCoordinator;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimResult;
import com.oplus.aiunit.vision.ApplyStrokeRequest;
import com.oplus.aiunit.vision.CommitChangesRequest;
import com.oplus.aiunit.vision.DetectProcessPlan;
import com.oplus.aiunit.vision.LoadingDialogState;
import com.oplus.aiunit.vision.MediaEditDofTogglePlan;
import com.oplus.aiunit.vision.MediaEditSessionContext;
import com.oplus.aiunit.vision.MediaEditUiState;
import com.oplus.aiunit.vision.MediaStrokeBean;
import com.oplus.aiunit.vision.StrokeApplyPlan;
import com.oplus.aiunit.vision.hob;
import com.oplus.aiunit.vision.iob;
import com.oplus.aiunit.vision.kql;
import com.oplus.aiunit.vision.lob;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.osh;
import com.oplus.aiunit.vision.otm;
import com.oplus.aiunit.vision.q83;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.rc8;
import com.oplus.aiunit.vision.vnb;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.xob;
import com.oplus.aiunit.vision.xt7;
import com.oplus.aiunit.vision.yr6;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000¶\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010#\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u0094\u00022\u00020\u0001:\u0002\u0095\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\nJ\u0010\u0010\u0019\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ(\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0082@¢\u0006\u0004\b\u001f\u0010 J)\u0010%\u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u000fH\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\bH\u0002¢\u0006\u0004\b'\u0010\nJ!\u0010+\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u000f2\b\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J'\u00102\u001a\u00020\"2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u00101\u001a\u00020-2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\b2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b4\u00105J(\u00109\u001a\u00020\b2\u0017\u00108\u001a\u0013\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-06¢\u0006\u0002\b7H\u0002¢\u0006\u0004\b9\u0010:J\u001f\u0010;\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u00101\u001a\u00020-H\u0002¢\u0006\u0004\b;\u00100J0\u0010<\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u00101\u001a\u00020-2\u0006\u0010.\u001a\u00020-2\u0006\u0010\u001e\u001a\u00020\u001dH\u0082@¢\u0006\u0004\b<\u0010=J$\u0010A\u001a\u00020\b2\u0006\u0010?\u001a\u00020>2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\fH\u0082@¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\"2\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\bC\u0010DJ\u001b\u0010F\u001a\u00020E2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\bH\u0010IJ\u001b\u0010M\u001a\u0004\u0018\u00010L2\b\u0010K\u001a\u0004\u0018\u00010JH\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010Q\u001a\u00020\b2\u0006\u0010P\u001a\u00020OH\u0002¢\u0006\u0004\bQ\u0010RJ%\u0010V\u001a\u00020\b2\n\b\u0003\u0010T\u001a\u0004\u0018\u00010S2\b\b\u0002\u0010U\u001a\u00020\"H\u0002¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020\bH\u0002¢\u0006\u0004\bX\u0010\nJU\u0010_\u001a\u00020\b2\n\b\u0003\u0010Y\u001a\u0004\u0018\u00010S2\b\b\u0002\u0010U\u001a\u00020\"2\u0010\b\u0002\u0010[\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010Z2\u001c\u0010^\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\\\u0012\u0006\u0012\u0004\u0018\u00010]06H\u0002¢\u0006\u0004\b_\u0010`J^\u0010b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010a2\n\b\u0003\u0010Y\u001a\u0004\u0018\u00010S2\b\b\u0002\u0010U\u001a\u00020\"2\u0010\b\u0002\u0010[\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010Z2\u001c\u0010^\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\\\u0012\u0006\u0012\u0004\u0018\u00010]06H\u0082@¢\u0006\u0004\bb\u0010cJ\r\u0010d\u001a\u00020\u001d¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\bf\u0010eJ\r\u0010h\u001a\u00020g¢\u0006\u0004\bh\u0010iJ\u0015\u0010l\u001a\u00020\b2\u0006\u0010k\u001a\u00020j¢\u0006\u0004\bl\u0010mJ\u0015\u0010n\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u000f¢\u0006\u0004\bn\u0010IJ\u0015\u0010q\u001a\u00020\b2\u0006\u0010p\u001a\u00020o¢\u0006\u0004\bq\u0010rJ\r\u0010s\u001a\u00020\b¢\u0006\u0004\bs\u0010\nJ\r\u0010t\u001a\u00020\b¢\u0006\u0004\bt\u0010\nJ%\u0010y\u001a\u00020\b2\u0006\u0010v\u001a\u00020u2\u0006\u0010w\u001a\u00020u2\u0006\u0010x\u001a\u00020u¢\u0006\u0004\by\u0010zJ!\u0010{\u001a\u00020\b2\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f06¢\u0006\u0004\b{\u0010:J\u0015\u0010|\u001a\u00020\b2\u0006\u0010@\u001a\u00020\f¢\u0006\u0004\b|\u0010}J\u0016\u0010\u007f\u001a\u00020\b2\u0006\u0010~\u001a\u00020\"¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u000f\u0010\u0081\u0001\u001a\u00020\b¢\u0006\u0005\b\u0081\u0001\u0010\nJ\u000f\u0010\u0082\u0001\u001a\u00020\b¢\u0006\u0005\b\u0082\u0001\u0010\nJ\u000f\u0010\u0083\u0001\u001a\u00020\b¢\u0006\u0005\b\u0083\u0001\u0010\nJ\u000f\u0010\u0084\u0001\u001a\u00020\b¢\u0006\u0005\b\u0084\u0001\u0010\nJ\u0019\u0010\u0086\u0001\u001a\u00020\b2\u0007\u0010\u0085\u0001\u001a\u00020\"¢\u0006\u0006\b\u0086\u0001\u0010\u0080\u0001J\u001b\u0010\u0088\u0001\u001a\u00020\b2\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010S¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u0019\u0010\u008a\u0001\u001a\u00020\b2\u0007\u0010\u0085\u0001\u001a\u00020\"¢\u0006\u0006\b\u008a\u0001\u0010\u0080\u0001J)\u0010\u008c\u0001\u001a\u00020\b2\u0018\u0010\u008b\u0001\u001a\u0013\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-06¢\u0006\u0002\b7¢\u0006\u0005\b\u008c\u0001\u0010:J\u000f\u0010\u008d\u0001\u001a\u00020\b¢\u0006\u0005\b\u008d\u0001\u0010\nJ\u000f\u0010\u008e\u0001\u001a\u00020\b¢\u0006\u0005\b\u008e\u0001\u0010\nJ\u0011\u0010\u008f\u0001\u001a\u00020\bH\u0014¢\u0006\u0005\b\u008f\u0001\u0010\nJ\u0019\u0010\u0091\u0001\u001a\u00020\b2\u0007\u0010\u0090\u0001\u001a\u00020S¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u0019\u0010\u0094\u0001\u001a\u00020\b2\u0007\u0010\u0093\u0001\u001a\u00020\"¢\u0006\u0006\b\u0094\u0001\u0010\u0080\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\u009a\u0001\u001a\u00030\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001d\u0010 \u0001\u001a\u00030\u009b\u00018\u0006¢\u0006\u0010\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001b\u0010£\u0001\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u001c\u0010§\u0001\u001a\u0005\u0018\u00010¤\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R(\u0010¬\u0001\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b¨\u0001\u00109\u001a\u0006\b©\u0001\u0010ª\u0001\"\u0006\b«\u0001\u0010\u0080\u0001R\u001b\u0010¯\u0001\u001a\u00020\"8\u0006¢\u0006\u000f\n\u0005\b\u00ad\u0001\u00109\u001a\u0006\b®\u0001\u0010ª\u0001R \u0010³\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000f0°\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R$\u0010(\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000f0´\u00018\u0006¢\u0006\u0010\n\u0006\bµ\u0001\u0010¶\u0001\u001a\u0006\b·\u0001\u0010¸\u0001R*\u0010¾\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001\"\u0005\b½\u0001\u0010IR6\u0010Ä\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\r\u0010¿\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bÀ\u0001\u0010Á\u0001\u001a\u0006\bÂ\u0001\u0010Ã\u0001R\u001e\u0010È\u0001\u001a\t\u0012\u0004\u0012\u00020\f0Å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R+\u0010Ï\u0001\u001a\u0004\u0018\u00010J8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÉ\u0001\u0010Ê\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001\"\u0006\bÍ\u0001\u0010Î\u0001R,\u0010×\u0001\u001a\u0005\u0018\u00010Ð\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÑ\u0001\u0010Ò\u0001\u001a\u0006\bÓ\u0001\u0010Ô\u0001\"\u0006\bÕ\u0001\u0010Ö\u0001R(\u0010Ý\u0001\u001a\u00020g8\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0006\bØ\u0001\u0010Ù\u0001\u001a\u0005\bÚ\u0001\u0010i\"\u0006\bÛ\u0001\u0010Ü\u0001R\u0019\u0010à\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0001\u0010ß\u0001R0\u0010æ\u0001\u001a\u0005\u0018\u00010á\u00012\n\u0010¿\u0001\u001a\u0005\u0018\u00010á\u00018\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bâ\u0001\u0010ã\u0001\u001a\u0006\bä\u0001\u0010å\u0001R0\u0010é\u0001\u001a\u0005\u0018\u00010á\u00012\n\u0010¿\u0001\u001a\u0005\u0018\u00010á\u00018\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bç\u0001\u0010ã\u0001\u001a\u0006\bè\u0001\u0010å\u0001R8\u0010ì\u0001\u001a\t\u0012\u0005\u0012\u00030á\u00010\u000e2\u000e\u0010¿\u0001\u001a\t\u0012\u0005\u0012\u00030á\u00010\u000e8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bê\u0001\u0010Á\u0001\u001a\u0006\bë\u0001\u0010Ã\u0001R0\u0010ï\u0001\u001a\u0005\u0018\u00010á\u00012\n\u0010¿\u0001\u001a\u0005\u0018\u00010á\u00018\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bí\u0001\u0010ã\u0001\u001a\u0006\bî\u0001\u0010å\u0001R\u0019\u0010ò\u0001\u001a\u00020u8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bð\u0001\u0010ñ\u0001R\u0018\u0010ó\u0001\u001a\u00020u8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\ba\u0010ñ\u0001R\u0019\u0010õ\u0001\u001a\u00020u8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bô\u0001\u0010ñ\u0001R\u001f\u0010÷\u0001\u001a\n\u0012\u0005\u0012\u00030ö\u00010°\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bñ\u0001\u0010²\u0001R$\u0010ú\u0001\u001a\n\u0012\u0005\u0012\u00030ö\u00010´\u00018\u0006¢\u0006\u0010\n\u0006\bø\u0001\u0010¶\u0001\u001a\u0006\bù\u0001\u0010¸\u0001R\u001e\u0010þ\u0001\u001a\t\u0012\u0004\u0012\u00020O0û\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bü\u0001\u0010ý\u0001R\"\u0010P\u001a\t\u0012\u0004\u0012\u00020O0ÿ\u00018\u0006¢\u0006\u0010\n\u0006\b\u0080\u0002\u0010\u0081\u0002\u001a\u0006\b\u0082\u0002\u0010\u0083\u0002R)\u0010\u0089\u0002\u001a\u0014\u0012\u000f\u0012\r \u0086\u0002*\u0005\u0018\u00010\u0085\u00020\u0085\u00020\u0084\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0002\u0010\u0088\u0002R$\u0010\u008f\u0002\u001a\n\u0012\u0005\u0012\u00030\u0085\u00020\u008a\u00028\u0006¢\u0006\u0010\n\u0006\b\u008b\u0002\u0010\u008c\u0002\u001a\u0006\b\u008d\u0002\u0010\u008e\u0002R\u0015\u0010\u0093\u0002\u001a\u00030\u0090\u00028F¢\u0006\b\u001a\u0006\b\u0091\u0002\u0010\u0092\u0002¨\u0006\u0096\u0002"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", zzfjs.zzaA, "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "f0", "()V", "e1", "", "primaryWidgetId", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "X", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "item", "Y", "(Landroid/app/Application;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "current", "o1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "X0", "Y0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/fob;", "plan", "Lcom/oplus/aiunit/vision/vnb;", "strategy", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/fob;Lcom/oplus/aiunit/vision/vnb;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "currentWidgetId", "", "dofEnabled", "currentItem", "m0", "(Ljava/lang/String;ZLcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)V", "s1", "templateItem", "Landroid/net/Uri;", "uri", "Z0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/net/Uri;)V", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;", "nextParams", "d0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;)V", "previousParams", "m1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;)Z", "g1", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;)V", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "transform", "Z", "(Lkotlin/jvm/functions/Function1;)V", "f1", ExifInterface.LONGITUDE_WEST, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;Lcom/oplus/aiunit/vision/vnb;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditKind;", "targetKind", "widgetId", "q1", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditKind;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "F0", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditKind;)Z", "Lcom/oplus/aiunit/vision/job;", "h1", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/job;", "r1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "state", "Landroid/graphics/RectF;", "d1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)Landroid/graphics/RectF;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/a;", "effect", "l0", "(Lcom/heytap/health/watchface/business/creation/category/template/editor/a;)V", "", "messageRes", "withProgress", "n1", "(Ljava/lang/Integer;Z)V", "E0", "loadingMessageRes", "Lkotlin/Function0;", "onError", "Lkotlin/coroutines/Continuation;", "", Constants.EXTRA_INTENT_ACTION, "i0", "(Ljava/lang/Integer;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "D", "k0", "(Ljava/lang/Integer;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c1", "()Lcom/oplus/aiunit/vision/vnb;", "W0", "Lcom/oplus/aiunit/vision/nsh;", "b1", "()Lcom/oplus/aiunit/vision/nsh;", "Landroid/content/Intent;", "intent", "e0", "(Landroid/content/Intent;)V", "Q0", "Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimResult;", "result", "N0", "(Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimResult;)V", "G0", "L0", "", "scale", "tx", "ty", "y1", "(FFF)V", "x1", "p1", "(Ljava/lang/String;)V", "motion", "O0", "(Z)V", "J0", "H0", "R0", "P0", "enabled", "I0", "color", "t1", "(Ljava/lang/Integer;)V", "T0", "block", "V0", "g0", "h0", "onCleared", "percent", "w1", "(I)V", "dofState", "u1", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/lifecycle/SavedStateHandle;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/LocalMediaResolver;", "j", "Lcom/heytap/health/watchface/business/creation/category/template/editor/LocalMediaResolver;", "localMediaResolver", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "k", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "o0", "()Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/vnb;", "mediaStrategy", "Lkotlinx/coroutines/Job;", CmcdData.OBJECT_TYPE_MANIFEST, "Lkotlinx/coroutines/Job;", "visualStrokeSyncJob", "n", "z0", "()Z", "k1", "supportDofRaw", "o", "t0", "motionEnabled", "Lkotlinx/coroutines/flow/MutableStateFlow;", TtmlNode.TAG_P, "Lkotlinx/coroutines/flow/MutableStateFlow;", "_templateItem", "Lkotlinx/coroutines/flow/StateFlow;", "q", "Lkotlinx/coroutines/flow/StateFlow;", "B0", "()Lkotlinx/coroutines/flow/StateFlow;", "r", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "u0", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "j1", "originItem", "value", CmcdData.STREAMING_FORMAT_SS, "Ljava/util/List;", "y0", "()Ljava/util/List;", "sessionItems", "", "t", "Ljava/util/Set;", "switchedWidgetIds", "u", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "C0", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "setTimeState", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)V", "timeState", "Lcom/oplus/aiunit/vision/qnm;", "v", "Lcom/oplus/aiunit/vision/qnm;", "A0", "()Lcom/oplus/aiunit/vision/qnm;", "l1", "(Lcom/oplus/aiunit/vision/qnm;)V", "template", "w", "Lcom/oplus/aiunit/vision/nsh;", "r0", "i1", "(Lcom/oplus/aiunit/vision/nsh;)V", "fileStore", "x", "Ljava/lang/String;", "sessionSaveDirPath", "Landroid/graphics/Bitmap;", "y", "Landroid/graphics/Bitmap;", "w0", "()Landroid/graphics/Bitmap;", "overlayTimeBitmap", "z", "v0", "overlayTextBitmap", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "x0", "overlayTopBitmaps", "B", "n0", "backgroundBitmap", "C", UserInfo.SEX_FEMALE, "latestScale", "latestTx", ExifInterface.LONGITUDE_EAST, "latestTy", "Lcom/oplus/aiunit/vision/mob;", "_uiState", "G", "D0", "uiState", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "H", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "_effect", "Lkotlinx/coroutines/flow/SharedFlow;", "I", "Lkotlinx/coroutines/flow/SharedFlow;", "q0", "()Lkotlinx/coroutines/flow/SharedFlow;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/oplus/aiunit/vision/wxa;", "kotlin.jvm.PlatformType", "L", "Landroidx/lifecycle/MutableLiveData;", "_loadingLv", "Landroidx/lifecycle/LiveData;", "M", "Landroidx/lifecycle/LiveData;", "s0", "()Landroidx/lifecycle/LiveData;", "loadingState", "Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditDofOverlayKind;", "p0", "()Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditDofOverlayKind;", "dofOverlayKind", "Q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaEditViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaEditViewModel.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,1218:1\n1#2:1219\n774#3:1220\n865#3,2:1221\n774#3:1223\n865#3,2:1224\n1563#3:1226\n1634#3,3:1227\n774#3:1230\n865#3,2:1231\n1563#3:1233\n1634#3,3:1234\n1563#3:1242\n1634#3,3:1243\n295#3,2:1246\n1563#3:1258\n1634#3,3:1259\n1563#3:1287\n1634#3,3:1288\n230#4,5:1237\n230#4,5:1248\n230#4,5:1253\n230#4,5:1262\n230#4,5:1267\n230#4,5:1272\n230#4,5:1277\n230#4,5:1282\n230#4,5:1291\n230#4,5:1296\n230#4,5:1301\n230#4,5:1306\n*S KotlinDebug\n*F\n+ 1 MediaEditViewModel.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditViewModel\n*L\n145#1:1220\n145#1:1221,2\n323#1:1223\n323#1:1224,2\n323#1:1226\n323#1:1227,3\n328#1:1230\n328#1:1231,2\n328#1:1233\n328#1:1234,3\n382#1:1242\n382#1:1243,3\n384#1:1246,2\n587#1:1258\n587#1:1259,3\n1034#1:1287\n1034#1:1288,3\n363#1:1237,5\n459#1:1248,5\n569#1:1253,5\n601#1:1262,5\n623#1:1267,5\n661#1:1272,5\n873#1:1277,5\n1014#1:1282,5\n1038#1:1291,5\n1045#1:1296,5\n1049#1:1301,5\n1179#1:1306,5\n*E\n"})
/* loaded from: classes2.dex */
public final class MediaEditViewModel extends AndroidViewModel {

    /* renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int R = 8;

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public List<Bitmap> overlayTopBitmaps;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public Bitmap backgroundBitmap;

    /* renamed from: C, reason: from kotlin metadata */
    public float latestScale;

    /* renamed from: D, reason: from kotlin metadata */
    public float latestTx;

    /* renamed from: E, reason: from kotlin metadata */
    public float latestTy;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final MutableStateFlow<MediaEditUiState> _uiState;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final StateFlow<MediaEditUiState> uiState;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final MutableSharedFlow<a> _effect;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public final SharedFlow<a> effect;

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<LoadingDialogState> _loadingLv;

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public final LiveData<LoadingDialogState> loadingState;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final SavedStateHandle savedStateHandle;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final LocalMediaResolver localMediaResolver;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Proto.DeviceInfo deviceInfo;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public vnb mediaStrategy;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public Job visualStrokeSyncJob;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean supportDofRaw;

    /* renamed from: o, reason: from kotlin metadata */
    public final boolean motionEnabled;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final MutableStateFlow<TemplateImageItem> _templateItem;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final StateFlow<TemplateImageItem> templateItem;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public TemplateImageItem originItem;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public List<TemplateImageItem> sessionItems;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Set<String> switchedWidgetIds;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public TemplateTimeState timeState;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public qnm template;

    /* renamed from: w, reason: from kotlin metadata */
    public nsh fileStore;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public String sessionSaveDirPath;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public Bitmap overlayTimeBitmap;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public Bitmap overlayTextBitmap;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditViewModel$a;", "", "<init>", "()V", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "c", "(Landroidx/lifecycle/SavedStateHandle;)Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "b", "()Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "", "TAG", "Ljava/lang/String;", "KEY_SESSION_RESTORED", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMediaEditViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaEditViewModel.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditViewModel$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1218:1\n1#2:1219\n*E\n"})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.MediaEditViewModel$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Proto.DeviceInfo b() {
            Proto.DeviceInfo deviceInfoBuild = Proto.DeviceInfo.newBuilder().setScreenWidth(TemplateImageItem.DEFAULT_WIDTH).setScreenHeight(TemplateImageItem.DEFAULT_HEIGHT).setScreenType(Proto.ScreenType.SCREEN_TYPE_SQUARE).build();
            Intrinsics.checkNotNullExpressionValue(deviceInfoBuild, "build(...)");
            return deviceInfoBuild;
        }

        public final Proto.DeviceInfo c(SavedStateHandle savedStateHandle) {
            Object objM4889constructorimpl;
            byte[] bArr = (byte[]) savedStateHandle.get("bundle_device_info");
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(bArr != null ? Proto.DeviceInfo.parseFrom(bArr) : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Proto.DeviceInfo deviceInfo = (Proto.DeviceInfo) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
            if (deviceInfo != null && deviceInfo.getScreenWidth() > 0 && deviceInfo.getScreenHeight() > 0) {
                return deviceInfo;
            }
            Proto.DeviceInfo deviceInfoC = rc8.a.c();
            return (deviceInfoC == null || deviceInfoC.getScreenWidth() <= 0 || deviceInfoC.getScreenHeight() <= 0) ? b() : deviceInfoC;
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaEditViewModel(@NotNull Application app, @NotNull SavedStateHandle savedStateHandle) {
        super(app);
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        this.savedStateHandle = savedStateHandle;
        this.localMediaResolver = new LocalMediaResolver(app);
        this.deviceInfo = INSTANCE.c(savedStateHandle);
        this.supportDofRaw = true;
        Boolean bool = (Boolean) savedStateHandle.get("extra_motion_enabled");
        this.motionEnabled = bool != null ? bool.booleanValue() : true;
        MutableStateFlow<TemplateImageItem> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._templateItem = MutableStateFlow;
        this.templateItem = FlowKt.asStateFlow(MutableStateFlow);
        this.sessionItems = CollectionsKt.emptyList();
        this.switchedWidgetIds = new LinkedHashSet();
        this.sessionSaveDirPath = "";
        this.overlayTopBitmaps = CollectionsKt.emptyList();
        this.latestScale = 1.0f;
        MutableStateFlow<MediaEditUiState> MutableStateFlow2 = StateFlowKt.MutableStateFlow(new MediaEditUiState(null, null, null, null, null, false, false, false, null, false, false, 2047, null));
        this._uiState = MutableStateFlow2;
        this.uiState = FlowKt.asStateFlow(MutableStateFlow2);
        MutableSharedFlow<a> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 8, null, 5, null);
        this._effect = mutableSharedFlowMutableSharedFlow$default;
        this.effect = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        MutableLiveData<LoadingDialogState> mutableLiveData = new MutableLiveData<>(new LoadingDialogState(false, null, null, 6, null));
        this._loadingLv = mutableLiveData;
        this.loadingState = mutableLiveData;
        e1();
        f0();
    }

    public static final Unit K0(q83 q83Var, MediaEditViewModel mediaEditViewModel) {
        Integer errorToastRes = ((q83.a) q83Var).getErrorToastRes();
        if (errorToastRes != null) {
            mediaEditViewModel.l0(new a.ShowToast(errorToastRes.intValue()));
        }
        return Unit.INSTANCE;
    }

    public static final Unit M0(MediaEditViewModel mediaEditViewModel, vnb vnbVar) {
        mediaEditViewModel.l0(new a.ShowToast(vnbVar.j()));
        return Unit.INSTANCE;
    }

    public static final Unit S0(q83 q83Var, MediaEditViewModel mediaEditViewModel) {
        Integer errorToastRes = ((q83.a) q83Var).getErrorToastRes();
        if (errorToastRes != null) {
            mediaEditViewModel.l0(new a.ShowToast(errorToastRes.intValue()));
        }
        return Unit.INSTANCE;
    }

    public static final StrokeParams U0(boolean z, StrokeParams commitStrokeChange) {
        Intrinsics.checkNotNullParameter(commitStrokeChange, "$this$commitStrokeChange");
        return StrokeParams.copy$default(commitStrokeChange, z, false, 0, 0.0f, 0.0f, 0, 0, 126, null);
    }

    public static final Unit a0(MediaEditViewModel mediaEditViewModel, TemplateImageItem templateImageItem, StrokeParams strokeParams) {
        mediaEditViewModel.f1(templateImageItem, strokeParams);
        return Unit.INSTANCE;
    }

    public static final Unit a1(MediaEditViewModel mediaEditViewModel) {
        mediaEditViewModel.l0(new a.ShowToast(R$string.watch_face_video_save_fail));
        return Unit.INSTANCE;
    }

    public static final Unit b0(MediaEditViewModel mediaEditViewModel, TemplateImageItem templateImageItem, StrokeParams strokeParams) {
        mediaEditViewModel.f1(templateImageItem, strokeParams);
        return Unit.INSTANCE;
    }

    public static final Unit c0(MediaEditViewModel mediaEditViewModel, TemplateImageItem templateImageItem, StrokeParams strokeParams, q83 q83Var) {
        mediaEditViewModel.f1(templateImageItem, strokeParams);
        Integer errorToastRes = ((q83.a) q83Var).getErrorToastRes();
        if (errorToastRes != null) {
            mediaEditViewModel.l0(new a.ShowToast(errorToastRes.intValue()));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void j0(MediaEditViewModel mediaEditViewModel, Integer num, boolean z, Function0 function0, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            function0 = null;
        }
        mediaEditViewModel.i0(num, z, function0, function1);
    }

    public static final TemplateImageItem v1(MediaEditViewModel mediaEditViewModel, boolean z, TemplateImageItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return TemplateImageItem.copy$default(it, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, mediaEditViewModel._uiState.getValue().getDofUserPrefer() && z, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null);
    }

    @Nullable
    /* renamed from: A0, reason: from getter */
    public final qnm getTemplate() {
        return this.template;
    }

    @NotNull
    public final StateFlow<TemplateImageItem> B0() {
        return this.templateItem;
    }

    @Nullable
    /* renamed from: C0, reason: from getter */
    public final TemplateTimeState getTimeState() {
        return this.timeState;
    }

    @NotNull
    public final StateFlow<MediaEditUiState> D0() {
        return this.uiState;
    }

    public final void E0() {
        this._loadingLv.postValue(new LoadingDialogState(false, null, null, 6, null));
    }

    public final boolean F0(MediaEditKind targetKind) {
        vnb vnbVar = this.mediaStrategy;
        return (vnbVar != null ? vnbVar.getKind() : null) == targetKind;
    }

    public final void G0() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new MediaEditViewModel$onCancelClicked$1(this._templateItem.getValue(), this, null), 3, null);
    }

    public final void H0() {
        MediaEditUiState value;
        MediaEditUiState mediaEditUiStateB;
        MutableStateFlow<MediaEditUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            mediaEditUiStateB = value;
            if (Intrinsics.areEqual(mediaEditUiStateB.getSupportsCutout(), Boolean.TRUE)) {
                boolean cutoutPanelVisible = mediaEditUiStateB.getCutoutPanelVisible();
                mediaEditUiStateB = MediaEditUiState.b(mediaEditUiStateB, null, null, null, null, null, false, false, false, null, !cutoutPanelVisible, !cutoutPanelVisible ? false : mediaEditUiStateB.getStrokePanelVisible(), 511, null);
            }
        } while (!mutableStateFlow.compareAndSet(value, mediaEditUiStateB));
    }

    public final void I0(boolean enabled) {
        TemplateImageItem value = this._templateItem.getValue();
        if (value == null) {
            return;
        }
        j0(this, Integer.valueOf(R$string.watch_face_video_ai_matting), false, null, new MediaEditViewModel$onCutoutPanelToggle$1(value, this, enabled, null), 6, null);
    }

    public final void J0() {
        MediaEditUiState value;
        TemplateImageItem value2 = this._templateItem.getValue();
        if (value2 != null && Intrinsics.areEqual(this._uiState.getValue().getSupportsDof(), Boolean.TRUE)) {
            final q83 q83VarE = c1().e(value2, r0());
            yr6.a.d("MediaEditVM", "prepareDofClick " + q83VarE);
            if (q83VarE instanceof q83.c) {
                X0();
                return;
            }
            if (!(q83VarE instanceof q83.Cached)) {
                if (!(q83VarE instanceof q83.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                i0(((q83.a) q83VarE).getLoadingMessageRes(), true, new Function0() { // from class: com.oplus.aiunit.vision.tob
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MediaEditViewModel.K0(q83VarE, this);
                    }
                }, new MediaEditViewModel$onDofClicked$4(q83VarE, this, null));
                return;
            }
            q83.Cached cached = (q83.Cached) q83VarE;
            if (cached.getSupported()) {
                X0();
                return;
            }
            Integer notSupportedToastRes = cached.getNotSupportedToastRes();
            if (notSupportedToastRes != null) {
                l0(new a.ShowToast(notSupportedToastRes.intValue()));
            }
            MutableStateFlow<MediaEditUiState> mutableStateFlow = this._uiState;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, MediaEditUiState.b(value, Boolean.FALSE, null, null, null, null, false, false, false, null, false, false, 2014, null)));
        }
    }

    public final void L0() {
        MediaEditUiState value = this._uiState.getValue();
        TemplateImageItem value2 = this._templateItem.getValue();
        if (value2 == null) {
            yr6.a.f("MediaEditVM", "onDoneClicked workingItem null");
            l0(a.C0434a.a);
        } else {
            final vnb vnbVarC1 = c1();
            j0(this, Integer.valueOf(vnbVarC1.h()), false, new Function0() { // from class: com.oplus.aiunit.vision.wob
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MediaEditViewModel.M0(this.i, vnbVarC1);
                }
            }, new MediaEditViewModel$onDoneClicked$2(this, value2, vnbVarC1, value, null), 2, null);
        }
    }

    public final void N0(@NotNull TemplateVideoTrimResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        vnb mediaStrategy = getMediaStrategy();
        if (mediaStrategy != null) {
            mediaStrategy.a();
        }
        TemplateImageItem value = this._templateItem.getValue();
        if (value == null) {
            return;
        }
        Z0(TemplateImageItem.copy$default(TemplateImageItem.copy$default(value.forRepickedMedia(result.getVideoUri(), result.getMediaType(), this.motionEnabled), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, result.getCoverUri().getPath(), false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -8388609, -1, 3, null), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, value.getCutoutEnabled(), 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -5, 3, null), result.getVideoUri());
    }

    public final void O0(boolean motion) {
        if (!this.motionEnabled) {
            xt7.m(w0h.k(R$string.watch_face_template_video_motion_max_static_tips_toast, 6));
            return;
        }
        TemplateImageItem value = this._templateItem.getValue();
        if (value == null || value.getMotionEnabled() == motion) {
            return;
        }
        yr6 yr6Var = yr6.a;
        String widgetId = value.getWidgetId();
        TemplateImageItem templateImageItem = this.originItem;
        Boolean boolValueOf = templateImageItem != null ? Boolean.valueOf(templateImageItem.getMotionEnabled()) : null;
        yr6Var.d("MediaEditVM", "onMotionClicked motion=" + motion + " widgetId=" + widgetId + " originMotion=" + boolValueOf + " itemMotion=" + value.getMotionEnabled() + " latestScale=" + this.latestScale);
        TemplateImageItem templateImageItem2 = this.originItem;
        if (templateImageItem2 == null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(value.getContentViewWidth());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : this.deviceInfo.getScreenWidth();
        Integer numValueOf2 = Integer.valueOf(value.getContentViewHeight());
        Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
        Q0(TemplateImageItem.copy$default(templateImageItem2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, motion, null, null, false, false, false, false, null, false, false, false, this.latestScale, this.latestTx, this.latestTy, iIntValue, num != null ? num.intValue() : this.deviceInfo.getScreenHeight(), null, null, null, false, null, null, 0L, null, null, null, null, null, null, value.getTextureWindowVisibleW(), value.getTextureWindowVisibleH(), value.getTextureWindowPanX(), value.getTextureWindowPanY(), null, false, false, new TemplateStrokeParams(false, 0, 0.0f, 0.0f, 0, 0, 63, null), null, null, null, null, null, -16777217, -299892985, 3, null));
    }

    public final void P0() {
        l0(a.c.a);
    }

    public final void Q0(@NotNull TemplateImageItem templateItem) {
        Intrinsics.checkNotNullParameter(templateItem, "templateItem");
        this.originItem = TemplateImageItem.copy$default(templateItem, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -1, 3, null);
        Z0(templateItem, null);
    }

    public final void R0() {
        vnb mediaStrategy;
        TemplateImageItem value;
        MediaEditUiState value2;
        if (!Intrinsics.areEqual(this._uiState.getValue().getSupportsStroke(), Boolean.TRUE) || (mediaStrategy = getMediaStrategy()) == null || (value = this._templateItem.getValue()) == null) {
            return;
        }
        final q83 q83VarL = mediaStrategy.l(value, r0());
        yr6.a.d("MediaEditVM", "prepareStrokeClick " + q83VarL);
        if (q83VarL instanceof q83.c) {
            s1();
            return;
        }
        if (!(q83VarL instanceof q83.Cached)) {
            if (!(q83VarL instanceof q83.a)) {
                throw new NoWhenBranchMatchedException();
            }
            i0(((q83.a) q83VarL).getLoadingMessageRes(), true, new Function0() { // from class: com.oplus.aiunit.vision.uob
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MediaEditViewModel.S0(q83VarL, this);
                }
            }, new MediaEditViewModel$onStrokeActionClicked$4(q83VarL, this, null));
            return;
        }
        q83.Cached cached = (q83.Cached) q83VarL;
        if (cached.getSupported()) {
            s1();
            return;
        }
        Integer notSupportedToastRes = cached.getNotSupportedToastRes();
        if (notSupportedToastRes != null) {
            l0(new a.ShowToast(notSupportedToastRes.intValue()));
        }
        MutableStateFlow<MediaEditUiState> mutableStateFlow = this._uiState;
        do {
            value2 = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value2, MediaEditUiState.b(value2, Boolean.FALSE, null, null, null, null, false, false, false, null, false, false, 2014, null)));
    }

    public final void T0(final boolean enabled) {
        Z(new Function1() { // from class: com.oplus.aiunit.vision.oob
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MediaEditViewModel.U0(enabled, (StrokeParams) obj);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object V(TemplateImageItem templateImageItem, MediaEditDofTogglePlan mediaEditDofTogglePlan, vnb vnbVar, Continuation<? super Unit> continuation) {
        MediaEditViewModel$applyDofToggle$1 mediaEditViewModel$applyDofToggle$1;
        MediaEditUiState value;
        if (continuation instanceof MediaEditViewModel$applyDofToggle$1) {
            mediaEditViewModel$applyDofToggle$1 = (MediaEditViewModel$applyDofToggle$1) continuation;
            int i = mediaEditViewModel$applyDofToggle$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                mediaEditViewModel$applyDofToggle$1.label = i - Integer.MIN_VALUE;
            } else {
                mediaEditViewModel$applyDofToggle$1 = new MediaEditViewModel$applyDofToggle$1(this, continuation);
            }
        }
        MediaEditViewModel$applyDofToggle$1 mediaEditViewModel$applyDofToggle$12 = mediaEditViewModel$applyDofToggle$1;
        Object objWithContext = mediaEditViewModel$applyDofToggle$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = mediaEditViewModel$applyDofToggle$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            if (!Intrinsics.areEqual(this._uiState.getValue().getSupportsDof(), Boxing.boxBoolean(true))) {
                return Unit.INSTANCE;
            }
            CoroutineContext main = mediaEditDofTogglePlan.getUseMainDispatcher() ? Dispatchers.getMain() : Dispatchers.getIO();
            MediaEditViewModel$applyDofToggle$updated$1 mediaEditViewModel$applyDofToggle$updated$1 = new MediaEditViewModel$applyDofToggle$updated$1(vnbVar, templateImageItem, mediaEditDofTogglePlan, this, null);
            mediaEditViewModel$applyDofToggle$12.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItem);
            mediaEditViewModel$applyDofToggle$12.L$1 = SpillingKt.nullOutSpilledVariable(mediaEditDofTogglePlan);
            mediaEditViewModel$applyDofToggle$12.L$2 = SpillingKt.nullOutSpilledVariable(vnbVar);
            mediaEditViewModel$applyDofToggle$12.L$3 = SpillingKt.nullOutSpilledVariable(main);
            mediaEditViewModel$applyDofToggle$12.label = 1;
            objWithContext = BuildersKt.withContext(main, mediaEditViewModel$applyDofToggle$updated$1, mediaEditViewModel$applyDofToggle$12);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        TemplateImageItem templateImageItem2 = (TemplateImageItem) objWithContext;
        boolean dofEnabled = templateImageItem2.getDofEnabled();
        this._templateItem.setValue(templateImageItem2);
        m0(templateImageItem2.getWidgetId(), dofEnabled, templateImageItem2);
        MutableStateFlow<MediaEditUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, MediaEditUiState.b(value, null, null, null, null, null, false, dofEnabled, dofEnabled, null, false, false, 1855, null)));
        return Unit.INSTANCE;
    }

    public final void V0(@NotNull Function1<? super StrokeParams, StrokeParams> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        TemplateImageItem value = this._templateItem.getValue();
        if (value == null) {
            return;
        }
        StrokeParams params = this._uiState.getValue().getStroke().getParams();
        StrokeParams strokeParamsInvoke = block.invoke(params);
        if (m1(value, params, strokeParamsInvoke)) {
            d0(value, strokeParamsInvoke);
        } else {
            Z(block);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object W(TemplateImageItem templateImageItem, StrokeParams strokeParams, StrokeParams strokeParams2, vnb vnbVar, Continuation<? super Unit> continuation) {
        MediaEditViewModel$applyStrokeAndUpdate$1 mediaEditViewModel$applyStrokeAndUpdate$1;
        Object obj;
        StrokeParams strokeParams3;
        StrokeParams strokeParams4;
        TemplateImageItem templateImageItem2 = templateImageItem;
        if (continuation instanceof MediaEditViewModel$applyStrokeAndUpdate$1) {
            mediaEditViewModel$applyStrokeAndUpdate$1 = (MediaEditViewModel$applyStrokeAndUpdate$1) continuation;
            int i = mediaEditViewModel$applyStrokeAndUpdate$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                mediaEditViewModel$applyStrokeAndUpdate$1.label = i - Integer.MIN_VALUE;
            } else {
                mediaEditViewModel$applyStrokeAndUpdate$1 = new MediaEditViewModel$applyStrokeAndUpdate$1(this, continuation);
            }
        }
        Object obj2 = mediaEditViewModel$applyStrokeAndUpdate$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = mediaEditViewModel$applyStrokeAndUpdate$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            ApplyStrokeRequest applyStrokeRequest = new ApplyStrokeRequest(templateImageItem2, strokeParams2, r0(), this.deviceInfo);
            mediaEditViewModel$applyStrokeAndUpdate$1.L$0 = templateImageItem2;
            mediaEditViewModel$applyStrokeAndUpdate$1.L$1 = strokeParams;
            mediaEditViewModel$applyStrokeAndUpdate$1.L$2 = strokeParams2;
            mediaEditViewModel$applyStrokeAndUpdate$1.L$3 = SpillingKt.nullOutSpilledVariable(vnbVar);
            mediaEditViewModel$applyStrokeAndUpdate$1.label = 1;
            Object objO = vnbVar.o(applyStrokeRequest, mediaEditViewModel$applyStrokeAndUpdate$1);
            if (objO == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objO;
            strokeParams3 = strokeParams2;
            strokeParams4 = strokeParams;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            StrokeParams strokeParams5 = (StrokeParams) mediaEditViewModel$applyStrokeAndUpdate$1.L$2;
            strokeParams4 = (StrokeParams) mediaEditViewModel$applyStrokeAndUpdate$1.L$1;
            TemplateImageItem templateImageItem3 = (TemplateImageItem) mediaEditViewModel$applyStrokeAndUpdate$1.L$0;
            ResultKt.throwOnFailure(obj2);
            strokeParams3 = strokeParams5;
            templateImageItem2 = templateImageItem3;
            obj = obj2;
        }
        TemplateImageItem templateImageItem4 = (TemplateImageItem) obj;
        if (templateImageItem4 == null) {
            f1(templateImageItem2, strokeParams4);
        } else {
            TemplateImageItem templateImageItemCopy$default = TemplateImageItem.copy$default(templateImageItem4, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, kql.b(strokeParams3), null, null, null, null, null, -1, -268435457, 3, null);
            this._templateItem.setValue(templateImageItemCopy$default);
            if (!this.sessionItems.isEmpty()) {
                List<TemplateImageItem> list = this.sessionItems;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (TemplateImageItem templateImageItem5 : list) {
                    if (Intrinsics.areEqual(templateImageItem5.getWidgetId(), templateImageItemCopy$default.getWidgetId())) {
                        templateImageItem5 = templateImageItemCopy$default;
                    }
                    arrayList.add(templateImageItem5);
                }
                this.sessionItems = arrayList;
            }
            MutableStateFlow<MediaEditUiState> mutableStateFlow = this._uiState;
            while (true) {
                MediaEditUiState value = mutableStateFlow.getValue();
                MediaEditUiState mediaEditUiState = value;
                StrokeParams strokeParams6 = strokeParams3;
                if (mutableStateFlow.compareAndSet(value, MediaEditUiState.b(mediaEditUiState, null, null, null, null, null, false, false, false, MediaStrokeBean.b(mediaEditUiState.getStroke(), strokeParams6, false, null, 6, null), false, false, 1791, null))) {
                    break;
                }
                strokeParams3 = strokeParams6;
            }
        }
        return Unit.INSTANCE;
    }

    @Nullable
    /* renamed from: W0, reason: from getter */
    public final vnb getMediaStrategy() {
        return this.mediaStrategy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r10v18, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r19v0, types: [androidx.lifecycle.AndroidViewModel, com.heytap.health.watchface.business.creation.category.template.editor.MediaEditViewModel] */
    /* JADX WARN: Type inference failed for: r6v18, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0140 -> B:37:0x014a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0201 -> B:61:0x020b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object X(String str, Continuation<? super List<TemplateImageItem>> continuation) throws Throwable {
        MediaEditViewModel$commitSessionItems$1 mediaEditViewModel$commitSessionItems$1;
        Iterator it;
        Application application;
        Object obj;
        Object obj2;
        int i;
        Collection collection;
        int i2;
        Iterator it2;
        Application application2;
        Object obj3;
        Object obj4;
        int i3;
        ArrayList arrayList;
        int i4;
        Object next;
        String str2 = str;
        if (continuation instanceof MediaEditViewModel$commitSessionItems$1) {
            mediaEditViewModel$commitSessionItems$1 = (MediaEditViewModel$commitSessionItems$1) continuation;
            int i5 = mediaEditViewModel$commitSessionItems$1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                mediaEditViewModel$commitSessionItems$1.label = i5 - Integer.MIN_VALUE;
            } else {
                mediaEditViewModel$commitSessionItems$1 = new MediaEditViewModel$commitSessionItems$1(this, continuation);
            }
        }
        Object obj5 = mediaEditViewModel$commitSessionItems$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = mediaEditViewModel$commitSessionItems$1.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(obj5);
            if (this.sessionItems.isEmpty()) {
                return CollectionsKt.emptyList();
            }
            Application application3 = getApplication();
            TemplateImageItem templateImageItem = this.originItem;
            if (templateImageItem == null || !templateImageItem.isCoop()) {
                Set<String> set = this.switchedWidgetIds;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj6 : set) {
                    if (!Intrinsics.areEqual((String) obj6, str2)) {
                        arrayList2.add(obj6);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                it = arrayList2.iterator();
                application = application3;
                obj = arrayList2;
                obj2 = obj;
                i = 0;
                collection = arrayList3;
                i2 = 0;
                if (it.hasNext()) {
                }
            } else {
                List<TemplateImageItem> list = this.sessionItems;
                ArrayList arrayList4 = new ArrayList();
                for (Object obj7 : list) {
                    if (!Intrinsics.areEqual(((TemplateImageItem) obj7).getWidgetId(), str2)) {
                        arrayList4.add(obj7);
                    }
                }
                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
                it2 = arrayList4.iterator();
                application2 = application3;
                obj3 = arrayList4;
                obj4 = obj3;
                i3 = 0;
                arrayList = arrayList5;
                i4 = 0;
                if (it2.hasNext()) {
                }
            }
        } else if (i6 == 1) {
            int i7 = mediaEditViewModel$commitSessionItems$1.I$1;
            int i8 = mediaEditViewModel$commitSessionItems$1.I$0;
            ?? r6 = (Collection) mediaEditViewModel$commitSessionItems$1.L$8;
            Iterator it3 = (Iterator) mediaEditViewModel$commitSessionItems$1.L$5;
            ?? r10 = (Collection) mediaEditViewModel$commitSessionItems$1.L$4;
            Object obj8 = (Iterable) mediaEditViewModel$commitSessionItems$1.L$3;
            Object obj9 = (Iterable) mediaEditViewModel$commitSessionItems$1.L$2;
            Application application4 = (Application) mediaEditViewModel$commitSessionItems$1.L$1;
            String str3 = (String) mediaEditViewModel$commitSessionItems$1.L$0;
            ResultKt.throwOnFailure(obj5);
            MediaEditViewModel$commitSessionItems$1 mediaEditViewModel$commitSessionItems$12 = mediaEditViewModel$commitSessionItems$1;
            int i9 = i7;
            str2 = str3;
            Application application5 = application4;
            Object obj10 = obj9;
            Object obj11 = obj8;
            Iterator it4 = it3;
            ArrayList arrayList6 = r6;
            int i10 = i8;
            MediaEditViewModel$commitSessionItems$1 mediaEditViewModel$commitSessionItems$13 = mediaEditViewModel$commitSessionItems$12;
            ArrayList arrayList7 = r10;
            arrayList6.add((TemplateImageItem) obj5);
            i3 = i9;
            mediaEditViewModel$commitSessionItems$1 = mediaEditViewModel$commitSessionItems$13;
            i4 = i10;
            arrayList = arrayList7;
            it2 = it4;
            obj3 = obj11;
            obj4 = obj10;
            application2 = application5;
            if (it2.hasNext()) {
                Object next2 = it2.next();
                TemplateImageItem templateImageItem2 = (TemplateImageItem) next2;
                mediaEditViewModel$commitSessionItems$1.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                mediaEditViewModel$commitSessionItems$1.L$1 = application2;
                mediaEditViewModel$commitSessionItems$1.L$2 = SpillingKt.nullOutSpilledVariable(obj4);
                mediaEditViewModel$commitSessionItems$1.L$3 = SpillingKt.nullOutSpilledVariable(obj3);
                mediaEditViewModel$commitSessionItems$1.L$4 = arrayList;
                mediaEditViewModel$commitSessionItems$1.L$5 = it2;
                mediaEditViewModel$commitSessionItems$1.L$6 = SpillingKt.nullOutSpilledVariable(next2);
                mediaEditViewModel$commitSessionItems$1.L$7 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                mediaEditViewModel$commitSessionItems$1.L$8 = arrayList;
                mediaEditViewModel$commitSessionItems$1.I$0 = i4;
                mediaEditViewModel$commitSessionItems$1.I$1 = i3;
                mediaEditViewModel$commitSessionItems$1.I$2 = 0;
                mediaEditViewModel$commitSessionItems$1.label = 1;
                Object objY = Y(application2, templateImageItem2, mediaEditViewModel$commitSessionItems$1);
                if (objY != coroutine_suspended) {
                    application5 = application2;
                    obj10 = obj4;
                    obj11 = obj3;
                    it4 = it2;
                    arrayList6 = arrayList;
                    i10 = i4;
                    mediaEditViewModel$commitSessionItems$13 = mediaEditViewModel$commitSessionItems$1;
                    i9 = i3;
                    obj5 = objY;
                    arrayList7 = arrayList6;
                    arrayList6.add((TemplateImageItem) obj5);
                    i3 = i9;
                    mediaEditViewModel$commitSessionItems$1 = mediaEditViewModel$commitSessionItems$13;
                    i4 = i10;
                    arrayList = arrayList7;
                    it2 = it4;
                    obj3 = obj11;
                    obj4 = obj10;
                    application2 = application5;
                    if (it2.hasNext()) {
                        return arrayList;
                    }
                }
                return coroutine_suspended;
            }
        } else {
            if (i6 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i11 = mediaEditViewModel$commitSessionItems$1.I$1;
            int i12 = mediaEditViewModel$commitSessionItems$1.I$0;
            collection = (Collection) mediaEditViewModel$commitSessionItems$1.L$8;
            Iterator it5 = (Iterator) mediaEditViewModel$commitSessionItems$1.L$5;
            Collection collection2 = (Collection) mediaEditViewModel$commitSessionItems$1.L$4;
            Object obj12 = (Iterable) mediaEditViewModel$commitSessionItems$1.L$3;
            Object obj13 = (Iterable) mediaEditViewModel$commitSessionItems$1.L$2;
            Application application6 = (Application) mediaEditViewModel$commitSessionItems$1.L$1;
            String str4 = (String) mediaEditViewModel$commitSessionItems$1.L$0;
            ResultKt.throwOnFailure(obj5);
            MediaEditViewModel$commitSessionItems$1 mediaEditViewModel$commitSessionItems$14 = mediaEditViewModel$commitSessionItems$1;
            int i13 = i11;
            str2 = str4;
            Application application7 = application6;
            Object obj14 = obj13;
            Object obj15 = obj12;
            Iterator it6 = it5;
            Collection collection3 = collection2;
            char c = 2;
            int i14 = i12;
            MediaEditViewModel$commitSessionItems$1 mediaEditViewModel$commitSessionItems$15 = mediaEditViewModel$commitSessionItems$14;
            collection.add((TemplateImageItem) obj5);
            i = i13;
            mediaEditViewModel$commitSessionItems$1 = mediaEditViewModel$commitSessionItems$15;
            i2 = i14;
            collection = collection3;
            it = it6;
            obj = obj15;
            obj2 = obj14;
            application = application7;
            if (it.hasNext()) {
                Object next3 = it.next();
                String str5 = (String) next3;
                Iterator it7 = this.sessionItems.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it7.next();
                    if (Intrinsics.areEqual(((TemplateImageItem) next).getWidgetId(), str5)) {
                        break;
                    }
                }
                Intrinsics.checkNotNull(next);
                mediaEditViewModel$commitSessionItems$1.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                mediaEditViewModel$commitSessionItems$1.L$1 = application;
                mediaEditViewModel$commitSessionItems$1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                mediaEditViewModel$commitSessionItems$1.L$3 = SpillingKt.nullOutSpilledVariable(obj);
                mediaEditViewModel$commitSessionItems$1.L$4 = collection;
                mediaEditViewModel$commitSessionItems$1.L$5 = it;
                mediaEditViewModel$commitSessionItems$1.L$6 = SpillingKt.nullOutSpilledVariable(next3);
                mediaEditViewModel$commitSessionItems$1.L$7 = SpillingKt.nullOutSpilledVariable(str5);
                mediaEditViewModel$commitSessionItems$1.L$8 = collection;
                mediaEditViewModel$commitSessionItems$1.I$0 = i2;
                mediaEditViewModel$commitSessionItems$1.I$1 = i;
                mediaEditViewModel$commitSessionItems$1.I$2 = 0;
                c = 2;
                mediaEditViewModel$commitSessionItems$1.label = 2;
                Object objY2 = Y(application, (TemplateImageItem) next, mediaEditViewModel$commitSessionItems$1);
                if (objY2 != coroutine_suspended) {
                    MediaEditViewModel$commitSessionItems$1 mediaEditViewModel$commitSessionItems$16 = mediaEditViewModel$commitSessionItems$1;
                    i13 = i;
                    obj5 = objY2;
                    i14 = i2;
                    mediaEditViewModel$commitSessionItems$15 = mediaEditViewModel$commitSessionItems$16;
                    application7 = application;
                    obj14 = obj2;
                    obj15 = obj;
                    it6 = it;
                    collection3 = collection;
                    collection.add((TemplateImageItem) obj5);
                    i = i13;
                    mediaEditViewModel$commitSessionItems$1 = mediaEditViewModel$commitSessionItems$15;
                    i2 = i14;
                    collection = collection3;
                    it = it6;
                    obj = obj15;
                    obj2 = obj14;
                    application = application7;
                    if (it.hasNext()) {
                        return (List) collection;
                    }
                }
                return coroutine_suspended;
            }
        }
    }

    public final void X0() {
        TemplateImageItem value = this._templateItem.getValue();
        if (value != null && Intrinsics.areEqual(this._uiState.getValue().getSupportsDof(), Boolean.TRUE)) {
            vnb vnbVarC1 = c1();
            MediaEditDofTogglePlan mediaEditDofTogglePlanG = vnbVarC1.g(this._uiState.getValue());
            if (mediaEditDofTogglePlanG.getBlocked()) {
                Integer blockedToastRes = mediaEditDofTogglePlanG.getBlockedToastRes();
                if (blockedToastRes != null) {
                    l0(new a.ShowToast(blockedToastRes.intValue()));
                    return;
                }
                return;
            }
            MediaEditViewModel$performDofToggle$applyDofAction$1 mediaEditViewModel$performDofToggle$applyDofAction$1 = new MediaEditViewModel$performDofToggle$applyDofAction$1(this, value, mediaEditDofTogglePlanG, vnbVarC1, null);
            if (mediaEditDofTogglePlanG.getShowLoading()) {
                j0(this, mediaEditDofTogglePlanG.getLoadingMessageRes(), false, null, mediaEditViewModel$performDofToggle$applyDofAction$1, 6, null);
            } else {
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getMain().getImmediate(), null, new MediaEditViewModel$performDofToggle$2(mediaEditViewModel$performDofToggle$applyDofAction$1, null), 2, null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object Y(Application application, TemplateImageItem templateImageItem, Continuation<? super TemplateImageItem> continuation) throws Throwable {
        MediaEditViewModel$commitSiblingSessionItem$1 mediaEditViewModel$commitSiblingSessionItem$1;
        nsh nshVarD;
        vnb vnbVar;
        if (continuation instanceof MediaEditViewModel$commitSiblingSessionItem$1) {
            mediaEditViewModel$commitSiblingSessionItem$1 = (MediaEditViewModel$commitSiblingSessionItem$1) continuation;
            int i = mediaEditViewModel$commitSiblingSessionItem$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                mediaEditViewModel$commitSiblingSessionItem$1.label = i - Integer.MIN_VALUE;
            } else {
                mediaEditViewModel$commitSiblingSessionItem$1 = new MediaEditViewModel$commitSiblingSessionItem$1(this, continuation);
            }
        }
        Object obj = mediaEditViewModel$commitSiblingSessionItem$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = mediaEditViewModel$commitSiblingSessionItem$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            yr6.a.d("MediaEditVM", "commitSiblingSessionItem -> " + templateImageItem.getWidgetId());
            nshVarD = osh.d(this.sessionSaveDirPath, templateImageItem.getWidgetId());
            vnb vnbVarA = vnb.INSTANCE.a(application, hob.a(templateImageItem));
            try {
                CommitChangesRequest commitChangesRequest = new CommitChangesRequest(templateImageItem, new MediaEditUiState(null, null, null, null, null, false, templateImageItem.getDofEnabled(), false, null, false, false, 1983, null), nshVarD, this.deviceInfo);
                mediaEditViewModel$commitSiblingSessionItem$1.L$0 = SpillingKt.nullOutSpilledVariable(application);
                mediaEditViewModel$commitSiblingSessionItem$1.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                mediaEditViewModel$commitSiblingSessionItem$1.L$2 = nshVarD;
                mediaEditViewModel$commitSiblingSessionItem$1.L$3 = vnbVarA;
                mediaEditViewModel$commitSiblingSessionItem$1.label = 1;
                Object objP = vnbVarA.p(commitChangesRequest, mediaEditViewModel$commitSiblingSessionItem$1);
                if (objP == coroutine_suspended) {
                    return coroutine_suspended;
                }
                vnbVar = vnbVarA;
                obj = objP;
            } catch (Throwable th) {
                th = th;
                vnbVar = vnbVarA;
                vnbVar.release();
                osh.a(nshVarD);
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            vnbVar = (vnb) mediaEditViewModel$commitSiblingSessionItem$1.L$3;
            nshVarD = (nsh) mediaEditViewModel$commitSiblingSessionItem$1.L$2;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th2) {
                th = th2;
                vnbVar.release();
                osh.a(nshVarD);
                throw th;
            }
        }
        TemplateImageItem templateImageItem2 = (TemplateImageItem) obj;
        vnbVar.release();
        osh.a(nshVarD);
        return templateImageItem2;
    }

    public final Object Y0(Continuation<? super Unit> continuation) {
        TemplateImageItem value = this._templateItem.getValue();
        if (value != null && Intrinsics.areEqual(this._uiState.getValue().getSupportsDof(), Boxing.boxBoolean(true))) {
            vnb vnbVarC1 = c1();
            MediaEditDofTogglePlan mediaEditDofTogglePlanG = vnbVarC1.g(this._uiState.getValue());
            if (mediaEditDofTogglePlanG.getBlocked()) {
                Integer blockedToastRes = mediaEditDofTogglePlanG.getBlockedToastRes();
                if (blockedToastRes != null) {
                    l0(new a.ShowToast(blockedToastRes.intValue()));
                }
                return Unit.INSTANCE;
            }
            if (mediaEditDofTogglePlanG.getShowLoading()) {
                this._loadingLv.postValue(new LoadingDialogState(true, mediaEditDofTogglePlanG.getLoadingMessageRes(), null, 4, null));
            }
            Object objV = V(value, mediaEditDofTogglePlanG, vnbVarC1, continuation);
            return objV == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objV : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public final void Z(Function1<? super StrokeParams, StrokeParams> transform) {
        final TemplateImageItem value = this._templateItem.getValue();
        if (value == null) {
            return;
        }
        final StrokeParams params = this._uiState.getValue().getStroke().getParams();
        StrokeParams strokeParamsInvoke = transform.invoke(params);
        vnb vnbVarC1 = c1();
        StrokeApplyPlan strokeApplyPlanM = vnbVarC1.m(value, params, strokeParamsInvoke, this._uiState.getValue().getDofState());
        if (!strokeApplyPlanM.getShowLoading()) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), strokeApplyPlanM.getDispatcher(), null, new MediaEditViewModel$commitStrokeChange$7(this, value, params, strokeParamsInvoke, vnbVarC1, null), 2, null);
            return;
        }
        final q83 q83VarB = vnbVarC1.b(value, r0(), strokeParamsInvoke);
        yr6.a.d("MediaEditVM", "prepareStrokeApply enabled=" + strokeParamsInvoke.getEnabled() + " " + q83VarB);
        if (q83VarB instanceof q83.c) {
            j0(this, strokeApplyPlanM.getLoadingMessageRes(), false, new Function0() { // from class: com.oplus.aiunit.vision.qob
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MediaEditViewModel.a0(this.i, value, params);
                }
            }, new MediaEditViewModel$commitStrokeChange$2(this, value, params, strokeParamsInvoke, vnbVarC1, null), 2, null);
        } else if (q83VarB instanceof q83.Cached) {
            j0(this, strokeApplyPlanM.getLoadingMessageRes(), false, new Function0() { // from class: com.oplus.aiunit.vision.rob
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MediaEditViewModel.b0(this.i, value, params);
                }
            }, new MediaEditViewModel$commitStrokeChange$4(this, q83VarB, value, params, strokeParamsInvoke, vnbVarC1, null), 2, null);
        } else {
            if (!(q83VarB instanceof q83.a)) {
                throw new NoWhenBranchMatchedException();
            }
            i0(((q83.a) q83VarB).getLoadingMessageRes(), true, new Function0() { // from class: com.oplus.aiunit.vision.sob
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MediaEditViewModel.c0(this.i, value, params, q83VarB);
                }
            }, new MediaEditViewModel$commitStrokeChange$6(q83VarB, this, value, params, strokeApplyPlanM, strokeParamsInvoke, vnbVarC1, null));
        }
    }

    public final void Z0(TemplateImageItem templateItem, Uri uri) {
        DetectProcessPlan detectProcessPlanB = vnb.INSTANCE.b(hob.a(templateItem));
        MediaEditViewModel$processMedia$processBlock$1 mediaEditViewModel$processMedia$processBlock$1 = new MediaEditViewModel$processMedia$processBlock$1(uri, templateItem, this, null);
        if (detectProcessPlanB.getShowLoading()) {
            j0(this, Integer.valueOf(R$string.watch_face_video_ai_matting), false, new Function0() { // from class: com.oplus.aiunit.vision.pob
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MediaEditViewModel.a1(this.i);
                }
            }, new MediaEditViewModel$processMedia$2(mediaEditViewModel$processMedia$processBlock$1, null), 2, null);
        } else {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), detectProcessPlanB.getDispatcher(), null, new MediaEditViewModel$processMedia$3(mediaEditViewModel$processMedia$processBlock$1, null), 2, null);
        }
    }

    @NotNull
    public final nsh b1() {
        return r0();
    }

    @NotNull
    public final vnb c1() {
        vnb vnbVar = this.mediaStrategy;
        if (vnbVar != null) {
            return vnbVar;
        }
        throw new IllegalStateException("mediaStrategy not initialized");
    }

    public final void d0(TemplateImageItem item, StrokeParams nextParams) {
        MediaEditUiState value;
        MediaEditUiState mediaEditUiState;
        MutableStateFlow<MediaEditUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            mediaEditUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, MediaEditUiState.b(mediaEditUiState, null, null, null, null, null, false, false, false, MediaStrokeBean.b(mediaEditUiState.getStroke(), nextParams, false, null, 6, null), false, false, 1791, null)));
        this._templateItem.setValue(TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, kql.b(nextParams), null, null, null, null, null, -1, -268435457, 3, null));
        g1(nextParams);
    }

    public final RectF d1(TemplateTimeState state) {
        Float startX;
        if (state == null || (startX = state.getStartX()) == null) {
            return null;
        }
        float fFloatValue = startX.floatValue();
        Float startY = state.getStartY();
        if (startY == null) {
            return null;
        }
        float fFloatValue2 = startY.floatValue();
        Float width = state.getWidth();
        if (width == null) {
            return null;
        }
        float fFloatValue3 = width.floatValue();
        Float height = state.getHeight();
        if (height == null) {
            return null;
        }
        float fFloatValue4 = height.floatValue();
        if (fFloatValue3 <= 0.0f || fFloatValue4 <= 0.0f) {
            return null;
        }
        return new RectF(fFloatValue, fFloatValue2, fFloatValue3 + fFloatValue, fFloatValue4 + fFloatValue2);
    }

    public final void e0(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Bundle extras = intent.getExtras();
        Bitmap bitmap = null;
        IBinder binder = extras != null ? extras.getBinder("extra_overlay_binder") : null;
        iob iobVar = binder instanceof iob ? (iob) binder : null;
        if (iobVar == null) {
            return;
        }
        Bitmap timeBitmap = iobVar.getTimeBitmap();
        if (!xob.b(timeBitmap)) {
            timeBitmap = null;
        }
        this.overlayTimeBitmap = timeBitmap;
        Bitmap textBitmap = iobVar.getTextBitmap();
        if (!xob.b(textBitmap)) {
            textBitmap = null;
        }
        this.overlayTextBitmap = textBitmap;
        List<Bitmap> listE = iobVar.e();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listE) {
            if (xob.b((Bitmap) obj)) {
                arrayList.add(obj);
            }
        }
        this.overlayTopBitmaps = arrayList;
        Bitmap backgroundBitmap = iobVar.getBackgroundBitmap();
        if (backgroundBitmap != null && xob.b(backgroundBitmap)) {
            bitmap = backgroundBitmap;
        }
        this.backgroundBitmap = bitmap;
        iobVar.a();
        yr6 yr6Var = yr6.a;
        yr6Var.d("MediaEditVM", "consumeOverlayBinder kind=" + p0() + " timeBmp=" + yr6Var.a(this.overlayTimeBitmap) + " textBmp=" + yr6Var.a(this.overlayTextBitmap) + " topCount=" + this.overlayTopBitmaps.size());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e1() {
        String path = (String) this.savedStateHandle.get("extra_save_dir");
        if (path == null) {
            path = getApplication().getCacheDir().getPath();
        } else {
            if (StringsKt.isBlank(path)) {
                path = null;
            }
            if (path == null) {
            }
        }
        Intrinsics.checkNotNull(path);
        this.sessionSaveDirPath = path;
        this.timeState = (TemplateTimeState) this.savedStateHandle.get("extra_time_state");
        Object obj = this.savedStateHandle.get("media_edit_session_restored");
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(obj, bool)) {
            return;
        }
        this.savedStateHandle.set("media_edit_session_restored", bool);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new MediaEditViewModel$restoreSessionFromSavedState$1(this, path, null), 3, null);
    }

    public final void f0() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new MediaEditViewModel$detectPhoneMattingCapability$1(this, null), 2, null);
    }

    public final void f1(TemplateImageItem item, StrokeParams previousParams) {
        MediaEditUiState value;
        MediaEditUiState mediaEditUiState;
        TemplateStrokeParams templateStrokeParamsB = kql.b(previousParams);
        TemplateImageItem value2 = this._templateItem.getValue();
        if (value2 == null) {
            value2 = item;
        }
        this._templateItem.setValue(TemplateImageItem.copy$default(value2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, templateStrokeParamsB, null, null, null, null, null, -1, -268435457, 3, null));
        MutableStateFlow<MediaEditUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            mediaEditUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, MediaEditUiState.b(mediaEditUiState, null, null, null, null, null, false, false, false, MediaStrokeBean.b(mediaEditUiState.getStroke(), previousParams, false, null, 6, null), false, false, 1791, null)));
    }

    public final void g0() {
        MediaEditUiState value;
        MutableStateFlow<MediaEditUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, MediaEditUiState.b(value, null, null, null, null, null, false, false, false, null, false, false, 1535, null)));
    }

    public final void g1(StrokeParams nextParams) {
        Job job = this.visualStrokeSyncJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.visualStrokeSyncJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getMain().getImmediate(), null, new MediaEditViewModel$scheduleVisualStrokeSync$1(this, nextParams, null), 2, null);
    }

    public final void h0() {
        MediaEditUiState value;
        MutableStateFlow<MediaEditUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, MediaEditUiState.b(value, null, null, null, null, null, false, false, false, null, false, false, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null)));
    }

    public final MediaEditSessionContext h1(String widgetId) {
        String absolutePath = r0().getRoot().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return new MediaEditSessionContext(absolutePath, this.template, widgetId);
    }

    public final void i0(@StringRes Integer loadingMessageRes, boolean withProgress, Function0<Unit> onError, Function1<? super Continuation<? super Unit>, ? extends Object> action) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new MediaEditViewModel$doWithLoadingDialog$1(this, loadingMessageRes, withProgress, onError, action, null), 2, null);
    }

    public final void i1(@NotNull nsh nshVar) {
        Intrinsics.checkNotNullParameter(nshVar, "<set-?>");
        this.fileStore = nshVar;
    }

    public final void j1(@Nullable TemplateImageItem templateImageItem) {
        this.originItem = templateImageItem;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <D> Object k0(@StringRes Integer num, boolean z, Function0<Unit> function0, Function1<? super Continuation<? super D>, ? extends Object> function1, Continuation<? super D> continuation) {
        MediaEditViewModel$doWithLoadingDialogSuspend$1 mediaEditViewModel$doWithLoadingDialogSuspend$1;
        if (continuation instanceof MediaEditViewModel$doWithLoadingDialogSuspend$1) {
            mediaEditViewModel$doWithLoadingDialogSuspend$1 = (MediaEditViewModel$doWithLoadingDialogSuspend$1) continuation;
            int i = mediaEditViewModel$doWithLoadingDialogSuspend$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                mediaEditViewModel$doWithLoadingDialogSuspend$1.label = i - Integer.MIN_VALUE;
            } else {
                mediaEditViewModel$doWithLoadingDialogSuspend$1 = new MediaEditViewModel$doWithLoadingDialogSuspend$1(this, continuation);
            }
        }
        Object objInvoke = mediaEditViewModel$doWithLoadingDialogSuspend$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = mediaEditViewModel$doWithLoadingDialogSuspend$1.label;
        try {
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(objInvoke);
                    n1(num, z);
                    mediaEditViewModel$doWithLoadingDialogSuspend$1.L$0 = SpillingKt.nullOutSpilledVariable(num);
                    mediaEditViewModel$doWithLoadingDialogSuspend$1.L$1 = function0;
                    mediaEditViewModel$doWithLoadingDialogSuspend$1.L$2 = SpillingKt.nullOutSpilledVariable(function1);
                    mediaEditViewModel$doWithLoadingDialogSuspend$1.Z$0 = z;
                    mediaEditViewModel$doWithLoadingDialogSuspend$1.label = 1;
                    objInvoke = function1.invoke(mediaEditViewModel$doWithLoadingDialogSuspend$1);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    function0 = (Function0) mediaEditViewModel$doWithLoadingDialogSuspend$1.L$1;
                    ResultKt.throwOnFailure(objInvoke);
                }
                return objInvoke;
            } catch (Exception e) {
                yr6.a.f("MediaEditVM", "doWithLoadingDialog failed: " + e.getMessage());
                if (function0 != null) {
                    function0.invoke();
                }
                E0();
                return null;
            }
        } finally {
            E0();
        }
    }

    public final void k1(boolean z) {
        this.supportDofRaw = z;
    }

    public final void l0(a effect) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new MediaEditViewModel$emitEffect$1(this, effect, null), 3, null);
    }

    public final void l1(@Nullable qnm qnmVar) {
        this.template = qnmVar;
    }

    public final void m0(String currentWidgetId, boolean dofEnabled, TemplateImageItem currentItem) {
        if (!currentItem.isCoop() || this.sessionItems.isEmpty()) {
            return;
        }
        List<TemplateImageItem> list = this.sessionItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (TemplateImageItem templateImageItem : list) {
            arrayList.add(Intrinsics.areEqual(templateImageItem.getWidgetId(), currentWidgetId) ? currentItem : TemplateImageItem.copy$default(templateImageItem, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, !dofEnabled, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null));
        }
        this.sessionItems = arrayList;
        yr6.a.d("MediaEditVM", "enforceGroupDofMutex widgetId=" + currentWidgetId + " dofEnabled=" + dofEnabled + " sessionSize=" + arrayList.size());
    }

    public final boolean m1(TemplateImageItem item, StrokeParams previousParams, StrokeParams nextParams) {
        if (c1().getKind() == MediaEditKind.VIDEO && StrokeParams.INSTANCE.c(nextParams, previousParams) && nextParams.getEnabled()) {
            return !VideoStrokeApplyCoordinator.INSTANCE.e(item, previousParams, nextParams, this._uiState.getValue().getDofState());
        }
        return false;
    }

    @Nullable
    /* renamed from: n0, reason: from getter */
    public final Bitmap getBackgroundBitmap() {
        return this.backgroundBitmap;
    }

    public final void n1(@StringRes Integer messageRes, boolean withProgress) {
        this._loadingLv.postValue(new LoadingDialogState(true, messageRes, withProgress ? 0 : null));
    }

    @NotNull
    /* renamed from: o0, reason: from getter */
    public final Proto.DeviceInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    public final TemplateImageItem o1(TemplateImageItem current) {
        MediaEditUiState value = this._uiState.getValue();
        return TemplateImageItem.copy$default(current, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, value.getDofState(), false, false, null, false, false, false, this.latestScale, this.latestTx, this.latestTy, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, kql.b(value.getStroke().getParams()), null, null, null, null, null, -268435457, -268435513, 3, null);
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        Job job = this.visualStrokeSyncJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        lob lobVar = lob.a;
        TemplateImageItem value = this._templateItem.getValue();
        lobVar.c(value != null ? value.getWidgetId() : null);
        this.originItem = null;
        this.sessionItems = CollectionsKt.emptyList();
        this.overlayTimeBitmap = null;
        this.overlayTextBitmap = null;
        this.overlayTopBitmaps = CollectionsKt.emptyList();
        this.backgroundBitmap = null;
        this.localMediaResolver.w();
        vnb vnbVar = this.mediaStrategy;
        if (vnbVar != null) {
            vnbVar.release();
        }
        this.mediaStrategy = null;
        super.onCleared();
    }

    @NotNull
    public final MediaEditDofOverlayKind p0() {
        TemplateImageItem templateImageItem = this.originItem;
        return (templateImageItem == null || !templateImageItem.isCoop()) ? xob.b(this.overlayTimeBitmap) ? MediaEditDofOverlayKind.Time : xob.b(this.overlayTextBitmap) ? MediaEditDofOverlayKind.Text : this.timeState != null ? MediaEditDofOverlayKind.Time : MediaEditDofOverlayKind.Empty : MediaEditDofOverlayKind.Empty;
    }

    public final void p1(@NotNull String widgetId) {
        Object next;
        Intrinsics.checkNotNullParameter(widgetId, "widgetId");
        TemplateImageItem value = this._templateItem.getValue();
        if (value == null || Intrinsics.areEqual(value.getWidgetId(), widgetId)) {
            return;
        }
        String widgetId2 = value.getWidgetId();
        if (widgetId2 != null) {
            this.switchedWidgetIds.add(widgetId2);
        }
        TemplateImageItem templateImageItemO1 = o1(value);
        List<TemplateImageItem> list = this.sessionItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (TemplateImageItem templateImageItem : list) {
            if (Intrinsics.areEqual(templateImageItem.getWidgetId(), value.getWidgetId())) {
                templateImageItem = templateImageItemO1;
            }
            arrayList.add(templateImageItem);
        }
        this.sessionItems = arrayList;
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((TemplateImageItem) next).getWidgetId(), widgetId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        TemplateImageItem templateImageItem2 = (TemplateImageItem) next;
        if (templateImageItem2 == null) {
            yr6.a.f("MediaEditVM", "switchMainItem target not found widgetId=" + widgetId);
            return;
        }
        yr6.a.d("MediaEditVM", "switchMainItem " + value.getWidgetId() + " -> " + widgetId + " fromKind=" + hob.a(value) + " toKind=" + hob.a(templateImageItem2) + " dof=" + templateImageItemO1.getDofEnabled() + " stroke=" + templateImageItemO1.getStrokeParams().getEnabled());
        i1(osh.d(this.sessionSaveDirPath, widgetId));
        Q0(templateImageItem2);
    }

    @NotNull
    public final SharedFlow<a> q0() {
        return this.effect;
    }

    public final Object q1(MediaEditKind mediaEditKind, String str, Continuation<? super Unit> continuation) {
        if (F0(mediaEditKind)) {
            c1().d(h1(str));
            return Unit.INSTANCE;
        }
        vnb vnbVar = this.mediaStrategy;
        if (vnbVar != null) {
            vnbVar.release();
        }
        this.mediaStrategy = vnb.INSTANCE.a(getApplication(), mediaEditKind);
        c1().d(h1(str));
        return Unit.INSTANCE;
    }

    @NotNull
    public final nsh r0() {
        nsh nshVar = this.fileStore;
        if (nshVar != null) {
            return nshVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fileStore");
        return null;
    }

    public final void r1(TemplateImageItem item) {
        this.latestScale = item.getContentScale();
        this.latestTx = item.getContentTranslateX();
        this.latestTy = item.getContentTranslateY();
    }

    @NotNull
    public final LiveData<LoadingDialogState> s0() {
        return this.loadingState;
    }

    public final void s1() {
        MediaEditUiState value;
        MediaEditUiState mediaEditUiStateB;
        MutableStateFlow<MediaEditUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            mediaEditUiStateB = value;
            if (Intrinsics.areEqual(mediaEditUiStateB.getSupportsStroke(), Boolean.TRUE)) {
                boolean strokePanelVisible = mediaEditUiStateB.getStrokePanelVisible();
                mediaEditUiStateB = MediaEditUiState.b(mediaEditUiStateB, null, null, null, null, null, false, false, false, null, !strokePanelVisible ? false : mediaEditUiStateB.getCutoutPanelVisible(), !strokePanelVisible, 511, null);
            }
        } while (!mutableStateFlow.compareAndSet(value, mediaEditUiStateB));
    }

    /* renamed from: t0, reason: from getter */
    public final boolean getMotionEnabled() {
        return this.motionEnabled;
    }

    public final void t1(@Nullable Integer color) {
        String strA;
        TemplateImageItem value = this._templateItem.getValue();
        if (value == null) {
            return;
        }
        if (color != null) {
            strA = otm.a.a(color.intValue());
        } else {
            strA = null;
        }
        this._templateItem.setValue(TemplateImageItem.copy$default(value, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, true, 0.0f, 0.0f, 0.0f, 0, 0, strA, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -261, 3, null));
        I0(true);
    }

    @Nullable
    /* renamed from: u0, reason: from getter */
    public final TemplateImageItem getOriginItem() {
        return this.originItem;
    }

    public final void u1(final boolean dofState) {
        MediaEditUiState value;
        x1(new Function1() { // from class: com.oplus.aiunit.vision.vob
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MediaEditViewModel.v1(this.i, dofState, (TemplateImageItem) obj);
            }
        });
        MutableStateFlow<MediaEditUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, MediaEditUiState.b(value, Boolean.valueOf(dofState), null, null, null, null, false, this._uiState.getValue().getDofUserPrefer() && dofState, false, null, false, false, 1982, null)));
    }

    @Nullable
    /* renamed from: v0, reason: from getter */
    public final Bitmap getOverlayTextBitmap() {
        return this.overlayTextBitmap;
    }

    @Nullable
    /* renamed from: w0, reason: from getter */
    public final Bitmap getOverlayTimeBitmap() {
        return this.overlayTimeBitmap;
    }

    public final void w1(int percent) {
        LoadingDialogState value = this._loadingLv.getValue();
        if (value != null && value.getIsShowing()) {
            this._loadingLv.postValue(LoadingDialogState.b(value, false, null, Integer.valueOf(RangesKt.coerceIn(percent, 0, 100)), 3, null));
        }
    }

    @NotNull
    public final List<Bitmap> x0() {
        return this.overlayTopBitmaps;
    }

    public final void x1(@NotNull Function1<? super TemplateImageItem, TemplateImageItem> transform) {
        TemplateImageItem value;
        TemplateImageItem templateImageItem;
        Intrinsics.checkNotNullParameter(transform, "transform");
        MutableStateFlow<TemplateImageItem> mutableStateFlow = this._templateItem;
        do {
            value = mutableStateFlow.getValue();
            templateImageItem = value;
        } while (!mutableStateFlow.compareAndSet(value, templateImageItem != null ? transform.invoke(templateImageItem) : null));
    }

    @NotNull
    public final List<TemplateImageItem> y0() {
        return this.sessionItems;
    }

    public final void y1(float scale, float tx, float ty) {
        this.latestScale = scale;
        this.latestTx = tx;
        this.latestTy = ty;
    }

    /* renamed from: z0, reason: from getter */
    public final boolean getSupportDofRaw() {
        return this.supportDofRaw;
    }
}
