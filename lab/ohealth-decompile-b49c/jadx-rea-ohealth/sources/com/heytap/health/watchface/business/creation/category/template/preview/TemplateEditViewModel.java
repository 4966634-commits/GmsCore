package com.heytap.health.watchface.business.creation.category.template.preview;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.watchface.business.creation.category.template.engine.palette.ImageContentType;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.StickerElement;
import com.heytap.health.watchface.business.creation.category.template.install.TemplateInstallConfig;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.frame.TemplateFrameSelectionController;
import com.heytap.health.watchface.business.creation.category.template.preview.state.TemplateUiStateDefaultsMerger;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.ColorChoice;
import com.oplus.aiunit.vision.PerImageTimeResolveRequest;
import com.oplus.aiunit.vision.SmartTimeImageUpdate;
import com.oplus.aiunit.vision.SmartTimeStyleComputationResult;
import com.oplus.aiunit.vision.SmartTimeStyleMatchRequest;
import com.oplus.aiunit.vision.StickerContentItem;
import com.oplus.aiunit.vision.StickerSnapshot;
import com.oplus.aiunit.vision.TemplateConfigSnapshot;
import com.oplus.aiunit.vision.TemplateFrameItem;
import com.oplus.aiunit.vision.TemplateFrameState;
import com.oplus.aiunit.vision.TemplateImageState;
import com.oplus.aiunit.vision.TemplateMultiCompositeState;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.TemplateScopedTimeColor;
import com.oplus.aiunit.vision.TemplateStickerLayer;
import com.oplus.aiunit.vision.TemplateTextState;
import com.oplus.aiunit.vision.TemplateTimeRenderItem;
import com.oplus.aiunit.vision.TemplateTimeRenderState;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.TemplateWidgetSlotState;
import com.oplus.aiunit.vision.TextColorDecision;
import com.oplus.aiunit.vision.TextColorOption;
import com.oplus.aiunit.vision.TextSlot;
import com.oplus.aiunit.vision.TimeStyleChoice;
import com.oplus.aiunit.vision.WidgetOption;
import com.oplus.aiunit.vision.WidgetSlot;
import com.oplus.aiunit.vision.ah5;
import com.oplus.aiunit.vision.com;
import com.oplus.aiunit.vision.d3n;
import com.oplus.aiunit.vision.een;
import com.oplus.aiunit.vision.enh;
import com.oplus.aiunit.vision.eom;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.gen;
import com.oplus.aiunit.vision.hen;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.in1;
import com.oplus.aiunit.vision.jzm;
import com.oplus.aiunit.vision.l78;
import com.oplus.aiunit.vision.lhj;
import com.oplus.aiunit.vision.m2n;
import com.oplus.aiunit.vision.m7n;
import com.oplus.aiunit.vision.n7n;
import com.oplus.aiunit.vision.nva;
import com.oplus.aiunit.vision.otm;
import com.oplus.aiunit.vision.pum;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.qtm;
import com.oplus.aiunit.vision.r1n;
import com.oplus.aiunit.vision.rpp;
import com.oplus.aiunit.vision.spp;
import com.oplus.aiunit.vision.sva;
import com.oplus.aiunit.vision.tom;
import com.oplus.aiunit.vision.tym;
import com.oplus.aiunit.vision.vum;
import com.oplus.aiunit.vision.w53;
import com.oplus.aiunit.vision.yl0;
import com.oplus.aiunit.vision.zym;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000À\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\r\b\u0007\u0018\u0000 \u0090\u00012\u00020\u0001:\u0004\u0090\u0003\u0091\u0003B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u000eJ#\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ;\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00180\u000f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u00020\u00172\b\u0010\"\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J3\u0010-\u001a\b\u0012\u0004\u0012\u00020*0\u000f2\u0006\u0010)\u001a\u00020\u00142\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u000f2\u0006\u0010,\u001a\u00020%H\u0002¢\u0006\u0004\b-\u0010.J\u001f\u00101\u001a\u00020%2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J1\u00106\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u00105\u001a\b\u0012\u0004\u0012\u0002040\u000fH\u0002¢\u0006\u0004\b6\u00107J-\u0010<\u001a\u0004\u0018\u00010\u00172\u0006\u00109\u001a\u0002082\b\u0010:\u001a\u0004\u0018\u00010\u00172\b\u0010;\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b<\u0010=J\u001f\u0010@\u001a\u00020?2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010>\u001a\u00020\u0018H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010D\u001a\u00020C2\u0006\u0010B\u001a\u00020\u0010H\u0002¢\u0006\u0004\bD\u0010EJ\u001b\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170FH\u0002¢\u0006\u0004\bG\u0010HJ\u001b\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170FH\u0002¢\u0006\u0004\bI\u0010HJ\u001c\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170FH\u0082@¢\u0006\u0004\bJ\u0010\nJ.\u0010L\u001a\u00020\u00062\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170F2\b\b\u0002\u00109\u001a\u000208H\u0082@¢\u0006\u0004\bL\u0010MJ\u0019\u0010O\u001a\u00020\u00062\b\u0010N\u001a\u0004\u0018\u000108H\u0002¢\u0006\u0004\bO\u0010PJ\u0019\u0010Q\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\bQ\u0010RJ'\u0010U\u001a\u00020%2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010S\u001a\u00020\u00172\u0006\u0010T\u001a\u00020%H\u0002¢\u0006\u0004\bU\u0010VJ\u001f\u0010Y\u001a\u00020\u00062\u0006\u0010W\u001a\u00020C2\u0006\u0010X\u001a\u00020CH\u0002¢\u0006\u0004\bY\u0010ZJ\u0017\u0010\\\u001a\u00020\u00062\u0006\u0010[\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\\\u0010]J\u0013\u0010^\u001a\u00020\u0014*\u00020\u0014H\u0002¢\u0006\u0004\b^\u0010_J\u000f\u0010`\u001a\u00020\u0006H\u0002¢\u0006\u0004\b`\u0010\bJ#\u0010c\u001a\u00020\u00062\u0012\u0010b\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140aH\u0002¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u00020\u0006H\u0002¢\u0006\u0004\be\u0010\bJ\u0019\u0010g\u001a\u00020\u00172\b\u0010f\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\bg\u0010$J\u0015\u0010i\u001a\u00020\u00062\u0006\u0010h\u001a\u000208¢\u0006\u0004\bi\u0010jJ\u001d\u0010l\u001a\u00020\u00062\u0006\u0010k\u001a\u00020\u00172\u0006\u0010h\u001a\u000208¢\u0006\u0004\bl\u0010mJ\r\u0010n\u001a\u00020\u0006¢\u0006\u0004\bn\u0010\bJ\u0015\u0010p\u001a\u00020\u00062\u0006\u0010o\u001a\u00020C¢\u0006\u0004\bp\u0010qJ\u0015\u0010r\u001a\u00020\u00062\u0006\u0010N\u001a\u000208¢\u0006\u0004\br\u0010jJ\u001b\u0010t\u001a\u00020\u00062\f\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00170\u000f¢\u0006\u0004\bt\u0010\u001dJ\u0015\u0010v\u001a\u00020\u00062\u0006\u0010u\u001a\u000208¢\u0006\u0004\bv\u0010jJ\r\u0010w\u001a\u00020\u0006¢\u0006\u0004\bw\u0010\bJ\r\u0010x\u001a\u00020\u0006¢\u0006\u0004\bx\u0010\bJ\r\u0010y\u001a\u00020\u0006¢\u0006\u0004\by\u0010\bJ\u0015\u0010z\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\bz\u0010\u000eJ \u0010}\u001a\u00020\u00062\u0006\u0010{\u001a\u0002082\u0006\u0010|\u001a\u000208H\u0086@¢\u0006\u0004\b}\u0010~J\u0019\u0010\u0081\u0001\u001a\u00020\u00062\u0007\u0010\u0080\u0001\u001a\u00020\u007f¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001a\u0010\u0084\u0001\u001a\u00020\u00062\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0017¢\u0006\u0005\b\u0084\u0001\u0010]J\u0017\u0010\u0085\u0001\u001a\u00020\u00062\u0006\u0010k\u001a\u00020\u0017¢\u0006\u0005\b\u0085\u0001\u0010]J)\u0010\u0087\u0001\u001a\u00020\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\t\b\u0002\u0010\u0086\u0001\u001a\u00020C¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J0\u0010\u008c\u0001\u001a\u00020\u00062\u0007\u0010\u0089\u0001\u001a\u00020\u00102\u0007\u0010\u008a\u0001\u001a\u0002082\t\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0017H\u0086@¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J/\u0010\u0090\u0001\u001a\u00020\u00062\r\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u000b\b\u0002\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0017H\u0086@¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J,\u0010\u0092\u0001\u001a\u00020\u00062\u0006\u0010N\u001a\u0002082\u0007\u0010\u0089\u0001\u001a\u00020\u00102\t\b\u0002\u0010\u0086\u0001\u001a\u00020C¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u001c\u0010\u0096\u0001\u001a\u00020\u00062\n\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0094\u0001¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J \u0010\u0099\u0001\u001a\u00020\u00062\u0006\u0010k\u001a\u00020\u00172\u0007\u0010\u0098\u0001\u001a\u000208¢\u0006\u0005\b\u0099\u0001\u0010mJP\u0010\u009e\u0001\u001a\u00020\u00062\u000b\b\u0002\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u00172\u000b\b\u0002\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u00172\u000b\b\u0002\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u00172\u000b\b\u0002\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u0017¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u0019\u0010 \u0001\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010\u0017¢\u0006\u0005\b \u0001\u0010]J.\u0010£\u0001\u001a\u00020\u00062\b\u0010:\u001a\u0004\u0018\u00010\u00172\b\u0010¢\u0001\u001a\u00030¡\u00012\b\u0010;\u001a\u0004\u0018\u00010\u0017¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u0018\u0010¥\u0001\u001a\u00020%2\u0006\u0010T\u001a\u00020%¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u0010\u0010§\u0001\u001a\u00020C¢\u0006\u0006\b§\u0001\u0010¨\u0001J6\u0010©\u0001\u001a\u00020\u00062\b\u0010:\u001a\u0004\u0018\u00010\u00172\b\u0010¢\u0001\u001a\u00030¡\u00012\b\u0010;\u001a\u0004\u0018\u00010\u00172\u0006\u00109\u001a\u000208¢\u0006\u0006\b©\u0001\u0010ª\u0001JE\u0010¬\u0001\u001a\u00020\u00062\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170F2\u0015\b\u0002\u0010«\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020%0F2\b\b\u0002\u00109\u001a\u000208¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J¨\u0001\u0010»\u0001\u001a\u00020\u00062\n\u0010¯\u0001\u001a\u0005\u0018\u00010®\u00012\n\u0010°\u0001\u001a\u0005\u0018\u00010¡\u00012\n\u0010±\u0001\u001a\u0005\u0018\u00010¡\u00012\n\u0010²\u0001\u001a\u0005\u0018\u00010¡\u00012\n\u0010³\u0001\u001a\u0005\u0018\u00010¡\u00012\t\u0010´\u0001\u001a\u0004\u0018\u00010\u00172\t\u0010µ\u0001\u001a\u0004\u0018\u00010\u00172\f\b\u0002\u0010¶\u0001\u001a\u0005\u0018\u00010®\u00012\f\b\u0002\u0010·\u0001\u001a\u0005\u0018\u00010¡\u00012\f\b\u0002\u0010¸\u0001\u001a\u0005\u0018\u00010¡\u00012\f\b\u0002\u0010¹\u0001\u001a\u0005\u0018\u00010¡\u00012\f\b\u0002\u0010º\u0001\u001a\u0005\u0018\u00010¡\u0001¢\u0006\u0006\b»\u0001\u0010¼\u0001JL\u0010Ã\u0001\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%2\u0007\u0010½\u0001\u001a\u0002082\u0007\u0010¾\u0001\u001a\u0002082\t\u0010¿\u0001\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010Á\u0001\u001a\u00030À\u00012\t\b\u0002\u0010Â\u0001\u001a\u000208¢\u0006\u0006\bÃ\u0001\u0010Ä\u0001J\u000f\u0010Å\u0001\u001a\u00020\u0006¢\u0006\u0005\bÅ\u0001\u0010\bJ\u001a\u0010Ç\u0001\u001a\u00020\u00062\t\u0010Æ\u0001\u001a\u0004\u0018\u00010\u0017¢\u0006\u0005\bÇ\u0001\u0010]J\u000f\u0010È\u0001\u001a\u00020\u0006¢\u0006\u0005\bÈ\u0001\u0010\bJ\u001c\u0010É\u0001\u001a\u00020\u00062\u000b\b\u0002\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0017¢\u0006\u0005\bÉ\u0001\u0010]J\u000f\u0010Ê\u0001\u001a\u00020\u0006¢\u0006\u0005\bÊ\u0001\u0010\bJ \u0010Ë\u0001\u001a\u00020\u00062\u000b\b\u0002\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0017H\u0086@¢\u0006\u0006\bË\u0001\u0010Ì\u0001J¢\u0001\u0010Õ\u0001\u001a\u00020\u00062\n\b\u0002\u0010k\u001a\u0004\u0018\u00010\u00172\u000b\b\u0002\u0010Í\u0001\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u00172\u000b\b\u0002\u0010Î\u0001\u001a\u0004\u0018\u00010\u00172\u000b\b\u0002\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u00172\u000b\b\u0002\u0010Ï\u0001\u001a\u0004\u0018\u0001082\f\b\u0002\u0010Ð\u0001\u001a\u0005\u0018\u00010¡\u00012\f\b\u0002\u0010Ñ\u0001\u001a\u0005\u0018\u00010¡\u00012\f\b\u0002\u0010Ò\u0001\u001a\u0005\u0018\u00010¡\u00012\f\b\u0002\u0010Ó\u0001\u001a\u0005\u0018\u00010¡\u00012\f\b\u0002\u0010Ô\u0001\u001a\u0005\u0018\u00010¡\u0001¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001J\u0017\u0010×\u0001\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u0017¢\u0006\u0005\b×\u0001\u0010]J\u0012\u0010Ø\u0001\u001a\u0004\u0018\u00010?¢\u0006\u0006\bØ\u0001\u0010Ù\u0001J\u001a\u0010Ú\u0001\u001a\u0004\u0018\u00010?2\u0006\u0010k\u001a\u00020\u0017¢\u0006\u0006\bÚ\u0001\u0010Û\u0001J6\u0010Ü\u0001\u001a\u00020\u00062\u0006\u0010k\u001a\u00020\u00172\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170F2\b\b\u0002\u00109\u001a\u000208¢\u0006\u0006\bÜ\u0001\u0010Ý\u0001J\u0012\u0010Þ\u0001\u001a\u00020\u0006H\u0086@¢\u0006\u0005\bÞ\u0001\u0010\nJ\u0012\u0010ß\u0001\u001a\u00020\u0006H\u0086@¢\u0006\u0005\bß\u0001\u0010\nJ\u0012\u0010à\u0001\u001a\u00020\u0006H\u0086@¢\u0006\u0005\bà\u0001\u0010\nJ\u001b\u0010á\u0001\u001a\u00020\u00062\u0006\u0010k\u001a\u00020\u0017H\u0086@¢\u0006\u0006\bá\u0001\u0010Ì\u0001J3\u0010å\u0001\u001a\u00020\u00062\t\u0010â\u0001\u001a\u0004\u0018\u00010\u00172\t\u0010ã\u0001\u001a\u0004\u0018\u00010\u00172\u000b\b\u0002\u0010ä\u0001\u001a\u0004\u0018\u000108¢\u0006\u0006\bå\u0001\u0010æ\u0001J\u0019\u0010ç\u0001\u001a\u00020\u00062\b\u0010k\u001a\u0004\u0018\u00010\u0017¢\u0006\u0005\bç\u0001\u0010]J\u001f\u0010ê\u0001\u001a\u00020\u00062\u000e\u0010é\u0001\u001a\t\u0012\u0005\u0012\u00030è\u00010\u000f¢\u0006\u0005\bê\u0001\u0010\u001dJ\u000f\u0010ë\u0001\u001a\u00020\u0006¢\u0006\u0005\bë\u0001\u0010\bJ\u000f\u0010ì\u0001\u001a\u00020\u0006¢\u0006\u0005\bì\u0001\u0010\bJ\u0018\u0010î\u0001\u001a\u00020\u00062\u0007\u0010í\u0001\u001a\u00020\u0017¢\u0006\u0005\bî\u0001\u0010]J\u0018\u0010ð\u0001\u001a\u00020\u00062\u0007\u0010ï\u0001\u001a\u00020C¢\u0006\u0005\bð\u0001\u0010qJ\u000f\u0010ñ\u0001\u001a\u00020\u0006¢\u0006\u0005\bñ\u0001\u0010\bJ\u000f\u0010ò\u0001\u001a\u00020\u0006¢\u0006\u0005\bò\u0001\u0010\bJD\u0010ø\u0001\u001a\u00020\u00062\b\u0010ô\u0001\u001a\u00030ó\u00012\b\u0010ö\u0001\u001a\u00030õ\u00012\u0007\u0010½\u0001\u001a\u0002082\u0007\u0010¾\u0001\u001a\u0002082\t\u0010÷\u0001\u001a\u0004\u0018\u00010\u0017H\u0086@¢\u0006\u0006\bø\u0001\u0010ù\u0001R\u001e\u0010ý\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bû\u0001\u0010ü\u0001R#\u0010\u0083\u0002\u001a\t\u0012\u0004\u0012\u00020\u00140þ\u00018\u0006¢\u0006\u0010\n\u0006\bÿ\u0001\u0010\u0080\u0002\u001a\u0006\b\u0081\u0002\u0010\u0082\u0002R\u001e\u0010\u0085\u0002\u001a\t\u0012\u0004\u0012\u00020C0ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0002\u0010ü\u0001R#\u0010\u0088\u0002\u001a\t\u0012\u0004\u0012\u00020C0þ\u00018\u0006¢\u0006\u0010\n\u0006\b\u0086\u0002\u0010\u0080\u0002\u001a\u0006\b\u0087\u0002\u0010\u0082\u0002R\u001e\u0010\u008a\u0002\u001a\t\u0012\u0004\u0012\u00020C0ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0002\u0010ü\u0001R#\u0010\u008d\u0002\u001a\t\u0012\u0004\u0012\u00020C0þ\u00018\u0006¢\u0006\u0010\n\u0006\b\u008b\u0002\u0010\u0080\u0002\u001a\u0006\b\u008c\u0002\u0010\u0082\u0002R\u0019\u0010\u0090\u0002\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0002\u0010\u008f\u0002R\u001b\u0010\u0093\u0002\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0002\u0010\u0092\u0002R\u001e\u0010\u0095\u0002\u001a\t\u0012\u0004\u0012\u00020C0ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0002\u0010ü\u0001R#\u0010\u0098\u0002\u001a\t\u0012\u0004\u0012\u00020C0þ\u00018\u0006¢\u0006\u0010\n\u0006\b\u0096\u0002\u0010\u0080\u0002\u001a\u0006\b\u0097\u0002\u0010\u0082\u0002R\u001e\u0010\u009c\u0002\u001a\t\u0012\u0004\u0012\u00020\u00060\u0099\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0002\u0010\u009b\u0002R#\u0010 \u0002\u001a\t\u0012\u0004\u0012\u00020\u00060\u0099\u00028\u0006¢\u0006\u0010\n\u0006\b\u009d\u0002\u0010\u009b\u0002\u001a\u0006\b\u009e\u0002\u0010\u009f\u0002R%\u0010¢\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030è\u00010\u000f0ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0002\u0010ü\u0001R*\u0010¥\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030è\u00010\u000f0þ\u00018\u0006¢\u0006\u0010\n\u0006\b£\u0002\u0010\u0080\u0002\u001a\u0006\b¤\u0002\u0010\u0082\u0002R\u001e\u0010©\u0002\u001a\t\u0012\u0004\u0012\u0002080¦\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0002\u0010¨\u0002R#\u0010¯\u0002\u001a\t\u0012\u0004\u0012\u0002080ª\u00028\u0006¢\u0006\u0010\n\u0006\b«\u0002\u0010¬\u0002\u001a\u0006\b\u00ad\u0002\u0010®\u0002R\u001e\u0010±\u0002\u001a\t\u0012\u0004\u0012\u0002080¦\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0002\u0010¨\u0002R#\u0010´\u0002\u001a\t\u0012\u0004\u0012\u0002080ª\u00028\u0006¢\u0006\u0010\n\u0006\b²\u0002\u0010¬\u0002\u001a\u0006\b³\u0002\u0010®\u0002R\u001f\u0010·\u0002\u001a\n\u0012\u0005\u0012\u00030µ\u00020¦\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0002\u0010¨\u0002R$\u0010º\u0002\u001a\n\u0012\u0005\u0012\u00030µ\u00020ª\u00028\u0006¢\u0006\u0010\n\u0006\b¸\u0002\u0010¬\u0002\u001a\u0006\b¹\u0002\u0010®\u0002R\u001e\u0010¼\u0002\u001a\t\u0012\u0004\u0012\u00020\u00060¦\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b»\u0002\u0010¨\u0002R#\u0010¿\u0002\u001a\t\u0012\u0004\u0012\u00020\u00060ª\u00028\u0006¢\u0006\u0010\n\u0006\b½\u0002\u0010¬\u0002\u001a\u0006\b¾\u0002\u0010®\u0002R\u001e\u0010Á\u0002\u001a\t\u0012\u0004\u0012\u00020C0ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0002\u0010ü\u0001R\"\u0010o\u001a\t\u0012\u0004\u0012\u00020C0þ\u00018\u0006¢\u0006\u0010\n\u0006\bÂ\u0002\u0010\u0080\u0002\u001a\u0006\bÃ\u0002\u0010\u0082\u0002R\u0019\u0010Æ\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0002\u0010Å\u0002R#\u0010Ì\u0002\u001a\t\u0012\u0004\u0012\u00020\u00170Ç\u00028\u0006¢\u0006\u0010\n\u0006\bÈ\u0002\u0010É\u0002\u001a\u0006\bÊ\u0002\u0010Ë\u0002R*\u0010Ð\u0002\u001a\u0002082\u0007\u0010Í\u0002\u001a\u0002088\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bÅ\u0002\u0010Å\u0002\u001a\u0006\bÎ\u0002\u0010Ï\u0002R*\u0010Ó\u0002\u001a\u0002082\u0007\u0010Í\u0002\u001a\u0002088\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bÑ\u0002\u0010Å\u0002\u001a\u0006\bÒ\u0002\u0010Ï\u0002R\u001c\u0010×\u0002\u001a\u0005\u0018\u00010Ô\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÕ\u0002\u0010Ö\u0002R\u001b\u0010Ù\u0002\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0002\u0010\u0092\u0002R\u0019\u0010Û\u0002\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0002\u0010\u008f\u0002R\u0019\u0010Ý\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0002\u0010Å\u0002R\u001c\u0010á\u0002\u001a\u0005\u0018\u00010Þ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0002\u0010à\u0002R\u0018\u0010å\u0002\u001a\u00030â\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bã\u0002\u0010ä\u0002R\u0018\u0010è\u0002\u001a\u00030æ\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0002\u0010ç\u0002R\u0019\u0010ê\u0002\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bé\u0002\u0010\u008f\u0002R\u001c\u0010ì\u0002\u001a\u0005\u0018\u00010Þ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0002\u0010à\u0002R\u001c\u0010î\u0002\u001a\u0005\u0018\u00010Þ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bí\u0002\u0010à\u0002R\u001c\u0010ð\u0002\u001a\u0005\u0018\u00010Þ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0002\u0010à\u0002R\u001c\u0010ò\u0002\u001a\u0005\u0018\u00010Þ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0002\u0010à\u0002R\u0018\u0010õ\u0002\u001a\u00030ó\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bá\u0001\u0010ô\u0002R\u0018\u0010ö\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bL\u0010Å\u0002R\u0019\u0010÷\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0001\u0010Å\u0002R\u001b\u0010ù\u0002\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bø\u0002\u0010\u0092\u0002R\u0018\u0010ü\u0002\u001a\u00030ú\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0001\u0010û\u0002R\u001b\u0010ý\u0002\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bø\u0001\u0010\u0092\u0002R\u001b\u0010ÿ\u0002\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bà\u0001\u0010þ\u0002R!\u0010\u0084\u0003\u001a\u00030\u0080\u00038BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008c\u0001\u0010\u0081\u0003\u001a\u0006\b\u0082\u0003\u0010\u0083\u0003R#\u0010\u008a\u0003\u001a\t\u0012\u0004\u0012\u00020\u00170\u0085\u00038\u0006¢\u0006\u0010\n\u0006\b\u0086\u0003\u0010\u0087\u0003\u001a\u0006\b\u0088\u0003\u0010\u0089\u0003R\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b8F¢\u0006\b\u001a\u0006\b\u008b\u0003\u0010\u008c\u0003R\u0016\u0010\u008f\u0003\u001a\u0004\u0018\u00010\u00178F¢\u0006\b\u001a\u0006\b\u008d\u0003\u0010\u008e\u0003¨\u0006\u0092\u0003"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateEditViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "Y1", "()V", "K1", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/qnm;", "template", "W1", "(Lcom/oplus/aiunit/vision/qnm;)V", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "C0", "(Lcom/oplus/aiunit/vision/qnm;)Ljava/util/List;", "X1", "Lcom/oplus/aiunit/vision/x2n;", "state", "Lkotlin/Pair;", "", "Lcom/oplus/aiunit/vision/f2n;", "K0", "(Lcom/oplus/aiunit/vision/x2n;)Lkotlin/Pair;", "items", "z1", "(Ljava/util/List;)V", "textSlots", "imageItems", "J2", "(Ljava/util/List;Ljava/util/List;Lcom/oplus/aiunit/vision/qnm;)Ljava/util/List;", "hex", "p1", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "resolved", "I0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)V", "current", "Lcom/oplus/aiunit/vision/g2n;", "matchedItems", "preservedPrimary", "o1", "(Lcom/oplus/aiunit/vision/x2n;Ljava/util/List;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/hen;", "timePalette", "J1", "(Lcom/oplus/aiunit/vision/x2n;Lcom/oplus/aiunit/vision/hen;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "currentItems", "Lcom/oplus/aiunit/vision/jhj;", "imageUpdates", "n1", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "", "pickSource", "colorHex", "finalColorHex", "P1", "(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "slot", "Lcom/oplus/aiunit/vision/l6n;", "M1", "(Lcom/oplus/aiunit/vision/x2n;Lcom/oplus/aiunit/vision/f2n;)Lcom/oplus/aiunit/vision/l6n;", "image", "", "j1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Z", "", "T1", "()Ljava/util/Map;", "V1", "U1", "colorHexByImageKey", "j0", "(Ljava/util/Map;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "index", "C1", "(Ljava/lang/Integer;)V", "J0", "(Lcom/oplus/aiunit/vision/x2n;)Ljava/lang/String;", "imageKey", TtmlNode.RUBY_BASE, "v0", "(Lcom/oplus/aiunit/vision/x2n;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "hasFramePalette", "hasStickerContent", "w0", "(ZZ)V", "tag", "q1", "(Ljava/lang/String;)V", "M2", "(Lcom/oplus/aiunit/vision/x2n;)Lcom/oplus/aiunit/vision/x2n;", "y1", "Lkotlin/Function1;", "transform", "L2", "(Lkotlin/jvm/functions/Function1;)V", "x1", "path", "r1", "argb", "O0", "(I)V", "slotId", "N0", "(Ljava/lang/String;I)V", "F0", "transferring", "F2", "(Z)V", "h2", "uris", "R0", Element.ELEMENT_NAME_TOTAL, "H1", "l1", "D0", "E0", "x0", "screenWidth", "screenHeight", "s1", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/install/TemplateInstallConfig;", DBTableConstants.BreathRateTable.CONFIG, "Q1", "(Lcom/heytap/health/watchface/business/creation/category/template/install/TemplateInstallConfig;)V", "categoryId", "b2", "Z1", "recomputeSmartTime", "d2", "(Ljava/util/List;Z)V", "item", "itemIndex", "matchedTimeStyleId", "p0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "videoItems", "editableWorkspaceRoot", "r0", "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "A1", "(ILcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Z)V", "Lcom/oplus/aiunit/vision/x1n;", "sticker", "j2", "(Lcom/oplus/aiunit/vision/x1n;)V", "providerId", "G2", "timeStyleId", "fontId", "fontWeightId", "uiIgnore", "A2", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "w2", "", "colorShade", "s2", "(Ljava/lang/String;FLjava/lang/String;)V", "I1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "k1", "()Z", "u2", "(Ljava/lang/String;FLjava/lang/String;I)V", "resolvedTimeStateByImageKey", "D2", "(Ljava/util/Map;Ljava/util/Map;I)V", "Landroid/graphics/Bitmap;", "timeBp", "startX", "startY", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "styleType", "source", "timeBgBp", "timeBgStartX", "timeBgStartY", "timeBgWidth", "timeBgHeight", "y2", "(Landroid/graphics/Bitmap;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)V", "screenW", "screenH", "workspaceRoot", "Ljava/util/concurrent/atomic/AtomicInteger;", "atomicTimeGen", "timeGen", "t0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;IILjava/lang/String;Ljava/util/concurrent/atomic/AtomicInteger;I)V", "G0", "entryStyleId", "P0", "L0", "t1", "L1", "w1", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "text", TtmlNode.ATTR_TTS_FONT_FAMILY, TtmlNode.ATTR_TTS_FONT_WEIGHT, "textSize", "rectX", "rectY", "rectW", "rectH", "n2", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)V", "l2", "O1", "()Lcom/oplus/aiunit/vision/l6n;", "N1", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/l6n;", "q2", "(Ljava/lang/String;Ljava/util/Map;I)V", "m0", "k0", "o0", "i0", "relatedId", "dataSourceId", "fallbackRawIndex", "D1", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "E1", "Lcom/oplus/aiunit/vision/azm;", "frames", "K2", "G1", "F1", "wfUniqueId", "B0", DebugKt.DEBUG_PROPERTY_VALUE_ON, "I2", "m1", "S1", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/itm;", "frameItem", "outputDirPath", "n0", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/itm;IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/MutableStateFlow;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlinx/coroutines/flow/MutableStateFlow;", "_uiState", "Lkotlinx/coroutines/flow/StateFlow;", "j", "Lkotlinx/coroutines/flow/StateFlow;", "g1", "()Lkotlinx/coroutines/flow/StateFlow;", "uiState", "k", "_hasConfigChanged", CmcdData.STREAM_TYPE_LIVE, "V0", "hasConfigChanged", CmcdData.OBJECT_TYPE_MANIFEST, "_wristFreeScreenOn", "n", "h1", "wristFreeScreenOn", "o", "Z", "lastSyncedWristFreeScreenOn", TtmlNode.TAG_P, "Ljava/lang/String;", "wristFreeScreenOnWfUniqueId", "q", "_hasWristFreeScreenOnChanged", "r", "W0", "hasWristFreeScreenOnChanged", "Lcom/heytap/health/base/livedata/OLiveData;", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/health/base/livedata/OLiveData;", "_wristFreeScreenOnSyncFail", "t", "i1", "()Lcom/heytap/health/base/livedata/OLiveData;", "wristFreeScreenOnSyncFail", "u", "_previewFrames", "v", "a1", "previewFrames", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "w", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "_previewFocusRequests", "Lkotlinx/coroutines/flow/SharedFlow;", "x", "Lkotlinx/coroutines/flow/SharedFlow;", "Z0", "()Lkotlinx/coroutines/flow/SharedFlow;", "previewFocusRequests", "y", "_timePreviewLiveTintArgb", "z", "e1", "timePreviewLiveTintArgb", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateEditViewModel$b;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "_textPreviewLiveTint", "B", "d1", "textPreviewLiveTint", "C", "_previewLiveTintClear", "D", "b1", "previewLiveTintClear", ExifInterface.LONGITUDE_EAST, "_transferring", UserInfo.SEX_FEMALE, "f1", "G", "I", "selectedPreviewPageIndex", "Lkotlin/collections/ArrayDeque;", "H", "Lkotlin/collections/ArrayDeque;", "Y0", "()Lkotlin/collections/ArrayDeque;", "pendingPickedMediaUris", "value", "getBatchImportTotal", "()I", "batchImportTotal", "L", "getBatchImportIndex", "batchImportIndex", "Lcom/oplus/aiunit/vision/som;", "M", "Lcom/oplus/aiunit/vision/som;", "baselineSnapshot", "Q", "_initialApplyFingerprint", "R", "pendingBaselineReset", ExifInterface.LONGITUDE_WEST, "pendingInitBaselineTasks", "Lkotlinx/coroutines/Job;", "X", "Lkotlinx/coroutines/Job;", "smartTimeJob", "Lcom/oplus/aiunit/vision/lhj;", "Y", "Lcom/oplus/aiunit/vision/lhj;", "smartTimeCoordinator", "Lcom/oplus/aiunit/vision/tym;", "Lcom/oplus/aiunit/vision/tym;", "perImageTimeResolver", "d0", "paletteImageBootstrapSuppressed", "e0", "paletteImageBootstrapJob", "f0", "paletteStickerBootstrapJob", "g0", "primaryTimePreviewResolveJob", "h0", "applyTimeDofAdaptJob", "Lcom/oplus/aiunit/vision/een;", "Lcom/oplus/aiunit/vision/een;", "timeOverlapChecker", "cachedAdaptScreenW", "cachedAdaptScreenH", "l0", "cachedAdaptWorkspaceRoot", "Lcom/oplus/aiunit/vision/m2n;", "Lcom/oplus/aiunit/vision/m2n;", "primaryTimeStyleResolver", "restoredPackagedRootDir", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "lastDrawableTimeState", "Lcom/heytap/health/watchface/business/creation/category/template/preview/frame/TemplateFrameSelectionController;", "Lkotlin/Lazy;", "U0", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/frame/TemplateFrameSelectionController;", "frameSelectionController", "", "q0", "Ljava/util/Set;", "T0", "()Ljava/util/Set;", "allocatedWidgetIds", "c1", "()Lcom/oplus/aiunit/vision/qnm;", "X0", "()Ljava/lang/String;", "initialApplyFingerprint", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateEditViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateEditViewModel.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateEditViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,2382:1\n295#2,2:2383\n1869#2,2:2386\n774#2:2388\n865#2,2:2389\n1617#2,9:2391\n1869#2:2400\n1870#2:2402\n1626#2:2403\n1563#2:2404\n1634#2,3:2405\n774#2:2408\n865#2,2:2409\n1583#2,11:2411\n1878#2,2:2422\n1880#2:2425\n1594#2:2426\n1617#2,9:2427\n1869#2:2436\n1870#2:2438\n1626#2:2439\n1583#2,11:2440\n1878#2,2:2451\n1880#2:2454\n1594#2:2455\n774#2:2456\n865#2,2:2457\n295#2,2:2459\n1573#2:2461\n1604#2,4:2462\n774#2:2466\n865#2,2:2467\n1193#2,2:2469\n1267#2,4:2471\n1617#2,9:2475\n1869#2:2484\n1870#2:2486\n1626#2:2487\n1573#2:2488\n1604#2,4:2489\n295#2,2:2493\n1563#2:2495\n1634#2,3:2496\n295#2,2:2499\n295#2,2:2501\n295#2,2:2503\n1563#2:2505\n1634#2,3:2506\n1869#2,2:2516\n1563#2:2518\n1634#2,3:2519\n1878#2,3:2522\n1563#2:2525\n1634#2,3:2526\n1878#2,3:2529\n1878#2,3:2532\n295#2,2:2535\n295#2,2:2542\n295#2,2:2544\n1563#2:2546\n1634#2,3:2547\n295#2,2:2550\n295#2,2:2552\n295#2,2:2554\n774#2:2556\n865#2,2:2557\n1617#2,9:2559\n1869#2:2568\n1870#2:2570\n1626#2:2571\n1573#2:2572\n1604#2,4:2573\n774#2:2577\n865#2,2:2578\n1573#2:2580\n1604#2,4:2581\n1563#2:2585\n1634#2,2:2586\n295#2,2:2588\n1636#2:2590\n774#2:2591\n865#2,2:2592\n1252#2,4:2596\n1869#2,2:2600\n1563#2:2604\n1634#2,3:2605\n295#2,2:2608\n1563#2:2610\n1634#2,3:2611\n1252#2,4:2616\n1#3:2385\n1#3:2401\n1#3:2424\n1#3:2437\n1#3:2453\n1#3:2485\n1#3:2569\n536#4:2509\n521#4,6:2510\n463#4:2594\n413#4:2595\n463#4:2614\n413#4:2615\n504#4,7:2620\n230#5,5:2537\n216#6,2:2602\n216#6,2:2627\n*S KotlinDebug\n*F\n+ 1 TemplateEditViewModel.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateEditViewModel\n*L\n612#1:2383,2\n662#1:2386,2\n762#1:2388\n762#1:2389,2\n894#1:2391,9\n894#1:2400\n894#1:2402\n894#1:2403\n903#1:2404\n903#1:2405,3\n1442#1:2408\n1442#1:2409,2\n1526#1:2411,11\n1526#1:2422,2\n1526#1:2425\n1526#1:2426\n1581#1:2427,9\n1581#1:2436\n1581#1:2438\n1581#1:2439\n1582#1:2440,11\n1582#1:2451,2\n1582#1:2454\n1582#1:2455\n1593#1:2456\n1593#1:2457,2\n1640#1:2459,2\n1661#1:2461\n1661#1:2462,4\n1664#1:2466\n1664#1:2467,2\n1668#1:2469,2\n1668#1:2471,4\n1669#1:2475,9\n1669#1:2484\n1669#1:2486\n1669#1:2487\n1673#1:2488\n1673#1:2489,4\n1771#1:2493,2\n1775#1:2495\n1775#1:2496,3\n1791#1:2499,2\n1802#1:2501,2\n1829#1:2503,2\n1833#1:2505\n1833#1:2506,3\n1957#1:2516,2\n2009#1:2518\n2009#1:2519,3\n2011#1:2522,3\n2037#1:2525\n2037#1:2526,3\n2039#1:2529,3\n2061#1:2532,3\n2146#1:2535,2\n285#1:2542,2\n599#1:2544,2\n627#1:2546\n627#1:2547,3\n630#1:2550,2\n642#1:2552,2\n694#1:2554,2\n736#1:2556\n736#1:2557,2\n795#1:2559,9\n795#1:2568\n795#1:2570\n795#1:2571\n798#1:2572\n798#1:2573,4\n802#1:2577\n802#1:2578,2\n806#1:2580\n806#1:2581,4\n851#1:2585\n851#1:2586,2\n855#1:2588,2\n851#1:2590\n1047#1:2591\n1047#1:2592,2\n1102#1:2596,4\n1129#1:2600,2\n1729#1:2604\n1729#1:2605,3\n1746#1:2608,2\n1876#1:2610\n1876#1:2611,3\n1879#1:2616,4\n894#1:2401\n1526#1:2424\n1581#1:2437\n1582#1:2453\n1669#1:2485\n795#1:2569\n1945#1:2509\n1945#1:2510,6\n1102#1:2594\n1102#1:2595\n1879#1:2614\n1879#1:2615\n1881#1:2620,7\n2318#1:2537,5\n1134#1:2602,2\n1916#1:2627,2\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateEditViewModel extends AndroidViewModel {
    public static final int s0 = 8;

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final MutableSharedFlow<TextPreviewLiveTint> _textPreviewLiveTint;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final SharedFlow<TextPreviewLiveTint> textPreviewLiveTint;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final MutableSharedFlow<Unit> _previewLiveTintClear;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final SharedFlow<Unit> previewLiveTintClear;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final MutableStateFlow<Boolean> _transferring;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final StateFlow<Boolean> transferring;

    /* renamed from: G, reason: from kotlin metadata */
    public int selectedPreviewPageIndex;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final ArrayDeque<String> pendingPickedMediaUris;

    /* renamed from: I, reason: from kotlin metadata */
    public int batchImportTotal;

    /* renamed from: L, reason: from kotlin metadata */
    public int batchImportIndex;

    /* renamed from: M, reason: from kotlin metadata */
    @Nullable
    public TemplateConfigSnapshot baselineSnapshot;

    /* renamed from: Q, reason: from kotlin metadata */
    @Nullable
    public String _initialApplyFingerprint;

    /* renamed from: R, reason: from kotlin metadata */
    public boolean pendingBaselineReset;

    /* renamed from: W, reason: from kotlin metadata */
    public int pendingInitBaselineTasks;

    /* renamed from: X, reason: from kotlin metadata */
    @Nullable
    public Job smartTimeJob;

    /* renamed from: Y, reason: from kotlin metadata */
    @NotNull
    public final lhj smartTimeCoordinator;

    /* renamed from: Z, reason: from kotlin metadata */
    @NotNull
    public final tym perImageTimeResolver;

    /* renamed from: d0, reason: from kotlin metadata */
    public boolean paletteImageBootstrapSuppressed;

    /* renamed from: e0, reason: from kotlin metadata */
    @Nullable
    public Job paletteImageBootstrapJob;

    /* renamed from: f0, reason: from kotlin metadata */
    @Nullable
    public Job paletteStickerBootstrapJob;

    /* renamed from: g0, reason: from kotlin metadata */
    @Nullable
    public Job primaryTimePreviewResolveJob;

    /* renamed from: h0, reason: from kotlin metadata */
    @Nullable
    public Job applyTimeDofAdaptJob;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final MutableStateFlow<TemplateUiState> _uiState;

    /* renamed from: i0, reason: from kotlin metadata */
    @NotNull
    public final een timeOverlapChecker;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final StateFlow<TemplateUiState> uiState;

    /* renamed from: j0, reason: from kotlin metadata */
    public int cachedAdaptScreenW;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableStateFlow<Boolean> _hasConfigChanged;

    /* renamed from: k0, reason: from kotlin metadata */
    public int cachedAdaptScreenH;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final StateFlow<Boolean> hasConfigChanged;

    /* renamed from: l0, reason: from kotlin metadata */
    @Nullable
    public String cachedAdaptWorkspaceRoot;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final MutableStateFlow<Boolean> _wristFreeScreenOn;

    /* renamed from: m0, reason: from kotlin metadata */
    @NotNull
    public final m2n primaryTimeStyleResolver;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final StateFlow<Boolean> wristFreeScreenOn;

    /* renamed from: n0, reason: from kotlin metadata */
    @Nullable
    public String restoredPackagedRootDir;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean lastSyncedWristFreeScreenOn;

    /* renamed from: o0, reason: from kotlin metadata */
    @Nullable
    public TemplateTimeState lastDrawableTimeState;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public String wristFreeScreenOnWfUniqueId;

    /* renamed from: p0, reason: from kotlin metadata */
    @NotNull
    public final Lazy frameSelectionController;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final MutableStateFlow<Boolean> _hasWristFreeScreenOnChanged;

    /* renamed from: q0, reason: from kotlin metadata */
    @NotNull
    public final Set<String> allocatedWidgetIds;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final StateFlow<Boolean> hasWristFreeScreenOnChanged;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<Unit> _wristFreeScreenOnSyncFail;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<Unit> wristFreeScreenOnSyncFail;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final MutableStateFlow<List<TemplatePreviewFrame>> _previewFrames;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final StateFlow<List<TemplatePreviewFrame>> previewFrames;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final MutableSharedFlow<Integer> _previewFocusRequests;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final SharedFlow<Integer> previewFocusRequests;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final MutableSharedFlow<Integer> _timePreviewLiveTintArgb;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final SharedFlow<Integer> timePreviewLiveTintArgb;

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateEditViewModel$b;", "", "", "slotId", "", "argb", "<init>", "(Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "I", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel$b, reason: from toString */
    public static final /* data */ class TextPreviewLiveTint {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String slotId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int argb;

        public TextPreviewLiveTint(@NotNull String slotId, int i) {
            Intrinsics.checkNotNullParameter(slotId, "slotId");
            this.slotId = slotId;
            this.argb = i;
        }

        /* renamed from: a, reason: from getter */
        public final int getArgb() {
            return this.argb;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getSlotId() {
            return this.slotId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextPreviewLiveTint)) {
                return false;
            }
            TextPreviewLiveTint textPreviewLiveTint = (TextPreviewLiveTint) other;
            return Intrinsics.areEqual(this.slotId, textPreviewLiveTint.slotId) && this.argb == textPreviewLiveTint.argb;
        }

        public int hashCode() {
            return (this.slotId.hashCode() * 31) + Integer.hashCode(this.argb);
        }

        @NotNull
        public String toString() {
            return "TextPreviewLiveTint(slotId=" + this.slotId + ", argb=" + this.argb + ")";
        }
    }

    @Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0010\u001a\u00020\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/preview/TemplateEditViewModel$c", "Lcom/heytap/health/watchface/business/creation/category/template/preview/frame/TemplateFrameSelectionController$a;", "Lcom/oplus/aiunit/vision/x2n;", "c", "()Lcom/oplus/aiunit/vision/x2n;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "items", "", "e", "(Ljava/util/List;)V", "Lkotlin/Function1;", "transform", "d", "(Lkotlin/jvm/functions/Function1;)V", "index", "item", "b", "(ILcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)V", "f", "()V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements TemplateFrameSelectionController.a {
        public c() {
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.preview.frame.TemplateFrameSelectionController.a
        public int a() {
            return TemplateEditViewModel.this.selectedPreviewPageIndex;
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.preview.frame.TemplateFrameSelectionController.a
        public void b(int index, TemplateImageItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            TemplateEditViewModel.B1(TemplateEditViewModel.this, index, item, false, 4, null);
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.preview.frame.TemplateFrameSelectionController.a
        public TemplateUiState c() {
            return (TemplateUiState) TemplateEditViewModel.this._uiState.getValue();
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.preview.frame.TemplateFrameSelectionController.a
        public void d(Function1<? super TemplateUiState, TemplateUiState> transform) {
            Intrinsics.checkNotNullParameter(transform, "transform");
            TemplateEditViewModel.this.L2(transform);
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.preview.frame.TemplateFrameSelectionController.a
        public void e(List<TemplateImageItem> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            TemplateEditViewModel.e2(TemplateEditViewModel.this, items, false, 2, null);
        }

        @Override // com.heytap.health.watchface.business.creation.category.template.preview.frame.TemplateFrameSelectionController.a
        public void f() {
            TemplateEditViewModel.this.G0();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TemplateEditViewModel(@NotNull Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        MutableStateFlow<TemplateUiState> MutableStateFlow = StateFlowKt.MutableStateFlow(new TemplateUiState(null, null, null, null, null, null, null, null, 0, null, 0, null, null, null, null, null, null, null, null, null, 1048575, null));
        TemplateEditViewModel$_uiState$1$1 templateEditViewModel$_uiState$1$1 = new TemplateEditViewModel$_uiState$1$1(null);
        Intrinsics.checkNotNull(MutableStateFlow, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.LintKt.catch>");
        FlowKt.m6396catch(MutableStateFlow, templateEditViewModel$_uiState$1$1);
        this._uiState = MutableStateFlow;
        this.uiState = MutableStateFlow;
        Boolean bool = Boolean.FALSE;
        MutableStateFlow<Boolean> MutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this._hasConfigChanged = MutableStateFlow2;
        this.hasConfigChanged = MutableStateFlow2;
        MutableStateFlow<Boolean> MutableStateFlow3 = StateFlowKt.MutableStateFlow(bool);
        this._wristFreeScreenOn = MutableStateFlow3;
        this.wristFreeScreenOn = MutableStateFlow3;
        MutableStateFlow<Boolean> MutableStateFlow4 = StateFlowKt.MutableStateFlow(bool);
        this._hasWristFreeScreenOnChanged = MutableStateFlow4;
        this.hasWristFreeScreenOnChanged = MutableStateFlow4;
        OLiveData<Unit> oLiveData = new OLiveData<>();
        this._wristFreeScreenOnSyncFail = oLiveData;
        this.wristFreeScreenOnSyncFail = oLiveData;
        MutableStateFlow<List<TemplatePreviewFrame>> MutableStateFlow5 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._previewFrames = MutableStateFlow5;
        this.previewFrames = MutableStateFlow5;
        BufferOverflow bufferOverflow = BufferOverflow.DROP_OLDEST;
        MutableSharedFlow<Integer> MutableSharedFlow = SharedFlowKt.MutableSharedFlow(0, 16, bufferOverflow);
        this._previewFocusRequests = MutableSharedFlow;
        this.previewFocusRequests = MutableSharedFlow;
        MutableSharedFlow<Integer> MutableSharedFlow2 = SharedFlowKt.MutableSharedFlow(0, 1, bufferOverflow);
        this._timePreviewLiveTintArgb = MutableSharedFlow2;
        this.timePreviewLiveTintArgb = MutableSharedFlow2;
        MutableSharedFlow<TextPreviewLiveTint> MutableSharedFlow3 = SharedFlowKt.MutableSharedFlow(0, 1, bufferOverflow);
        this._textPreviewLiveTint = MutableSharedFlow3;
        this.textPreviewLiveTint = MutableSharedFlow3;
        MutableSharedFlow<Unit> MutableSharedFlow4 = SharedFlowKt.MutableSharedFlow(0, 1, bufferOverflow);
        this._previewLiveTintClear = MutableSharedFlow4;
        this.previewLiveTintClear = MutableSharedFlow4;
        MutableStateFlow<Boolean> MutableStateFlow6 = StateFlowKt.MutableStateFlow(bool);
        this._transferring = MutableStateFlow6;
        this.transferring = MutableStateFlow6;
        this.pendingPickedMediaUris = new ArrayDeque<>();
        this.smartTimeCoordinator = new DefaultSmartTimeStyleCoordinator(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        this.perImageTimeResolver = new DefaultTemplatePerImageTimeResolver(0 == true ? 1 : 0, 1, 0 == true ? 1 : 0);
        this.timeOverlapChecker = new een();
        this.primaryTimeStyleResolver = new ah5();
        this.frameSelectionController = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.vsm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateEditViewModel.S0(this.i);
            }
        });
        this.allocatedWidgetIds = new LinkedHashSet();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final TemplateUiState A0(qnm qnmVar, TemplateFrameItem templateFrameItem, List list, TemplateUiState current) {
        TemplateFrameItem selectedItem;
        Object next;
        TemplateFrameItem templateFrameItem2;
        Intrinsics.checkNotNullParameter(current, "current");
        l78 framePalette = qnmVar.getFramePalette();
        if ((framePalette == null || framePalette.getShowTab()) && (selectedItem = current.getFrame().getSelectedItem()) != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                TemplateFrameItem templateFrameItem3 = (TemplateFrameItem) next;
                if (templateFrameItem3.getId() != null && Intrinsics.areEqual(templateFrameItem3.getId(), selectedItem.getId())) {
                    break;
                }
            }
            templateFrameItem2 = (TemplateFrameItem) next;
            if (templateFrameItem2 == null) {
                templateFrameItem2 = templateFrameItem;
            }
        }
        return TemplateUiState.b(current, null, null, null, null, null, null, null, null, 0, null, 0, null, null, new TemplateFrameState(list, templateFrameItem2), null, null, null, null, null, null, 1040383, null);
    }

    public static /* synthetic */ void B1(TemplateEditViewModel templateEditViewModel, int i, TemplateImageItem templateImageItem, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        templateEditViewModel.A1(i, templateImageItem, z);
    }

    public static /* synthetic */ void B2(TemplateEditViewModel templateEditViewModel, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        templateEditViewModel.A2(str, str2, str3, str4, str5);
    }

    public static final TemplateUiState C2(String str, TemplateEditViewModel templateEditViewModel, String str2, String str3, String str4, String str5, TemplateUiState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        TemplateTimeState templateTimeStateF = state.getTimeRender().f();
        qnm template = state.getTemplate();
        hen timePalette = template != null ? template.getTimePalette() : null;
        if (str == null || timePalette == null || !timePalette.j(str)) {
            if (str != null) {
                templateEditViewModel.lastDrawableTimeState = null;
            }
        } else if (!timePalette.j(templateTimeStateF.getTimeStyleId())) {
            templateEditViewModel.lastDrawableTimeState = templateTimeStateF;
        }
        TemplateTimeState templateTimeStateA = d3n.a(templateTimeStateF, str, str2, str3, str4, timePalette);
        TemplateTimeRenderState templateTimeRenderStateH = (((str == null || Intrinsics.areEqual(str, templateTimeStateF.getTimeStyleId())) && ((str2 == null || Intrinsics.areEqual(str2, templateTimeStateF.getFontId())) && (str3 == null || Intrinsics.areEqual(str3, templateTimeStateF.getFontWeightId())))) || state.getTimeRender().getMode() != TimeRenderMode.NORMAL) ? state.getTimeRender().h(templateTimeStateA) : state.getTimeRender().i(templateTimeStateA);
        return str5 != null ? TemplateUiState.b(state, null, null, null, null, templateTimeRenderStateH, null, null, null, 0, null, 0, null, null, null, null, null, null, str5, null, null, 917487, null) : TemplateUiState.b(state, null, null, null, null, templateTimeRenderStateH, null, null, null, 0, null, 0, null, null, null, null, null, null, null, null, null, 1048559, null);
    }

    public static final TemplateUiState E2(Map map, TemplateEditViewModel templateEditViewModel, Map map2, int i, TemplateUiState state) {
        TemplateScopedTimeColor templateScopedTimeColor;
        Map map3;
        TemplateTimeState templateTimeState;
        Intrinsics.checkNotNullParameter(state, "state");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            String str = (String) entry.getValue();
            linkedHashMap.put(key, new TemplateScopedTimeColor(str, 1.0f, str));
        }
        TemplateTimeState templateTimeStateF = state.getTimeRender().f();
        String strJ0 = templateEditViewModel.J0(state);
        if (strJ0 == null || (templateScopedTimeColor = (TemplateScopedTimeColor) linkedHashMap.get(strJ0)) == null) {
            templateScopedTimeColor = (TemplateScopedTimeColor) CollectionsKt.firstOrNull(linkedHashMap.values());
        }
        List<TemplateImageItem> listB = jzm.a.b(state);
        int selectedPreviewPageIndex = state.getSelectedPreviewPageIndex();
        TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.getOrNull(listB, selectedPreviewPageIndex);
        if (templateImageItem == null) {
            map3 = map2;
            templateTimeState = null;
        } else {
            String strA = r1n.a(templateImageItem, selectedPreviewPageIndex);
            map3 = map2;
            templateTimeState = (TemplateTimeState) map3.get(strA);
        }
        if (templateTimeState == null) {
            TemplateTimeState templateTimeStateCopy$default = templateScopedTimeColor != null ? TemplateTimeState.copy$default(templateTimeStateF, null, null, null, templateScopedTimeColor.getColorHex(), templateScopedTimeColor.getColorShade(), templateScopedTimeColor.getFinalColorHex(), null, null, null, null, null, null, null, null, null, null, null, null, 262087, null) : null;
            if (templateTimeStateCopy$default != null) {
                templateTimeStateF = templateTimeStateCopy$default;
            }
        } else {
            templateTimeStateF = templateTimeState;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (TemplateTimeRenderItem templateTimeRenderItem : CollectionsKt.drop(state.getTimeRender().d(), 1)) {
            String imageKey = templateTimeRenderItem.getImageKey();
            if (imageKey != null) {
                if (StringsKt.isBlank(imageKey)) {
                    imageKey = null;
                }
                if (imageKey != null) {
                    linkedHashMap2.put(imageKey, templateTimeRenderItem);
                }
            }
        }
        for (Map.Entry entry2 : map3.entrySet()) {
            String str2 = (String) entry2.getKey();
            TemplateTimeState templateTimeState2 = (TemplateTimeState) entry2.getValue();
            TemplateTimeRenderItem templateTimeRenderItem2 = (TemplateTimeRenderItem) linkedHashMap2.get(str2);
            String timeStyleId = templateTimeState2.getTimeStyleId();
            if (timeStyleId == null) {
                timeStyleId = templateTimeRenderItem2 != null ? templateTimeRenderItem2.getMatchedTimeStyleId() : null;
            }
            linkedHashMap2.put(str2, new TemplateTimeRenderItem(str2, timeStyleId, templateTimeState2));
        }
        TemplateTimeRenderItem templateTimeRenderItem3 = new TemplateTimeRenderItem(null, templateTimeStateF.getTimeStyleId(), templateTimeStateF);
        TemplateTimeRenderState timeRender = state.getTimeRender();
        List listListOf = CollectionsKt.listOf(templateTimeRenderItem3);
        Collection collectionValues = linkedHashMap2.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        TemplateTimeRenderState templateTimeRenderStateB = TemplateTimeRenderState.b(timeRender, null, null, CollectionsKt.plus((Collection) listListOf, (Iterable) CollectionsKt.toList(collectionValues)), null, 11, null);
        String strP1 = templateEditViewModel.P1(i, null, null);
        if (strP1 == null) {
            strP1 = state.getTimeColorStyleCurrent();
        }
        return TemplateUiState.b(state, null, null, null, null, templateTimeRenderStateB, null, null, null, 0, linkedHashMap, i, null, null, null, null, null, null, null, null, strP1, 522735, null);
    }

    public static final TemplateUiState H0(TemplateUiState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return state.getUiIgnore().length() == 0 ? state : TemplateUiState.b(state, null, null, null, null, null, null, null, null, 0, null, 0, null, null, null, null, null, null, "", null, null, 917503, null);
    }

    public static final TemplateUiState H2(String str, int i, TemplateUiState state) {
        rpp widgetPalette;
        WidgetSlot widgetSlotE;
        Object next;
        String preview;
        File fileC;
        Intrinsics.checkNotNullParameter(state, "state");
        qnm template = state.getTemplate();
        if (template == null || (widgetPalette = template.getWidgetPalette()) == null) {
            return state;
        }
        List<TemplateWidgetSlotState> listB = state.getWidget().b();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
        for (TemplateWidgetSlotState templateWidgetSlotStateA : listB) {
            if (Intrinsics.areEqual(templateWidgetSlotStateA.getSlotId(), str) && (widgetSlotE = widgetPalette.e(str)) != null) {
                String absolutePath = null;
                int iE = spp.e(spp.a, i, null, 2, null);
                Iterator<T> it = widgetSlotE.e().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((WidgetOption) next).getProviderId() == iE) {
                        break;
                    }
                }
                WidgetOption widgetOption = (WidgetOption) next;
                if (widgetOption != null) {
                    iE = widgetOption.getProviderId();
                }
                String nameId = widgetOption != null ? widgetOption.getNameId() : null;
                String font = widgetOption != null ? widgetOption.getFont() : null;
                String color = widgetOption != null ? widgetOption.getColor() : null;
                String align = widgetOption != null ? widgetOption.getAlign() : null;
                Integer textSize = widgetOption != null ? widgetOption.getTextSize() : null;
                if (widgetOption != null && (preview = widgetOption.getPreview()) != null) {
                    if (StringsKt.isBlank(preview)) {
                        preview = null;
                    }
                    if (preview != null && (fileC = state.getTemplate().getAssetLoader().c(preview)) != null) {
                        absolutePath = fileC.getAbsolutePath();
                    }
                }
                templateWidgetSlotStateA = templateWidgetSlotStateA.a((15367 & 1) != 0 ? templateWidgetSlotStateA.slotId : null, (15367 & 2) != 0 ? templateWidgetSlotStateA.nameId : null, (15367 & 4) != 0 ? templateWidgetSlotStateA.widgetId : null, (15367 & 8) != 0 ? templateWidgetSlotStateA.providerId : iE, (15367 & 16) != 0 ? templateWidgetSlotStateA.providerNameId : nameId, (15367 & 32) != 0 ? templateWidgetSlotStateA.font : font, (15367 & 64) != 0 ? templateWidgetSlotStateA.color : color, (15367 & 128) != 0 ? templateWidgetSlotStateA.align : align, (15367 & 256) != 0 ? templateWidgetSlotStateA.textSize : textSize, (15367 & 512) != 0 ? templateWidgetSlotStateA.previewPath : absolutePath, (15367 & 1024) != 0 ? templateWidgetSlotStateA.positionX : 0, (15367 & 2048) != 0 ? templateWidgetSlotStateA.positionY : 0, (15367 & 4096) != 0 ? templateWidgetSlotStateA.width : 0, (15367 & 8192) != 0 ? templateWidgetSlotStateA.height : 0, (15367 & 16384) != 0 ? templateWidgetSlotStateA.enabled : !spp.a.b(iE));
            }
            arrayList.add(templateWidgetSlotStateA);
        }
        return TemplateUiState.b(state, null, null, null, null, null, null, null, null, 0, null, 0, null, null, null, state.getWidget().a(arrayList), null, null, null, null, null, 1032191, null);
    }

    public static final TemplateUiState M0(TemplateUiState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        TemplateTimeState templateTimeStateF = state.getTimeRender().f();
        return TemplateUiState.b(state, null, null, null, null, state.getTimeRender().a(TimeRenderMode.NORMAL, null, CollectionsKt.listOf(new TemplateTimeRenderItem(null, templateTimeStateF.getTimeStyleId(), templateTimeStateF)), null), null, null, null, 0, null, 0, null, null, null, null, null, null, null, null, null, 1048559, null);
    }

    public static final TemplateUiState Q0(String str, TemplateUiState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return TemplateUiState.b(state, null, null, null, null, TemplateTimeRenderState.b(state.getTimeRender(), TimeRenderMode.SMART, str == null ? state.getTimeRender().getEntryStyleId() : str, null, null, 12, null), null, null, null, 0, null, 0, null, null, null, null, null, null, null, null, null, 1048559, null);
    }

    public static final TemplateUiState R1(TemplateEditViewModel templateEditViewModel, TemplateInstallConfig templateInstallConfig, TemplateUiState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return TemplateUiState.b(templateEditViewModel.M2(pum.a.o(templateInstallConfig, state, templateEditViewModel.restoredPackagedRootDir)), null, null, null, null, null, null, null, null, 0, null, 0, null, MapsKt.emptyMap(), null, null, null, null, null, null, null, 1043455, null);
    }

    public static final TemplateFrameSelectionController S0(TemplateEditViewModel templateEditViewModel) {
        return new TemplateFrameSelectionController(templateEditViewModel.new c());
    }

    public static final TemplateUiState a2(String str, TemplateUiState state) {
        String str2;
        Object next;
        Intrinsics.checkNotNullParameter(state, "state");
        Iterator<T> it = state.o().iterator();
        while (true) {
            if (!it.hasNext()) {
                str2 = str;
                next = null;
                break;
            }
            next = it.next();
            str2 = str;
            if (Intrinsics.areEqual(((TemplateTextState) next).getSlotId(), str2)) {
                break;
            }
        }
        TemplateTextState templateTextState = (TemplateTextState) next;
        return templateTextState == null ? state : TemplateUiState.b(state, null, null, null, null, null, templateTextState, null, str2, 0, null, 0, null, null, null, null, null, null, null, null, null, 1048415, null);
    }

    public static final TemplateUiState c2(String str, TemplateEditViewModel templateEditViewModel, TemplateUiState state) {
        n7n textPalette;
        Intrinsics.checkNotNullParameter(state, "state");
        qnm template = state.getTemplate();
        nva nvaVar = nva.a;
        List<TemplateTextState> listA = nvaVar.a(state.o(), template, str);
        Object obj = null;
        List<TextSlot> listJ = (template == null || (textPalette = template.getTextPalette()) == null) ? null : textPalette.j();
        if (listJ == null) {
            listJ = CollectionsKt.emptyList();
        }
        if (nvaVar.e(template) && !state.getImage().b().isEmpty()) {
            listA = nvaVar.p(listA, state.getImage().b(), template, listJ);
        }
        List<TemplateTextState> list = listA;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((TemplateTextState) next).getSlotId(), state.getSelectedTextSlotId())) {
                obj = next;
                break;
            }
        }
        TemplateTextState text = (TemplateTextState) obj;
        if (text == null && (text = (TemplateTextState) CollectionsKt.firstOrNull((List) list)) == null) {
            text = state.getText();
        }
        return templateEditViewModel.M2(TemplateUiState.b(state, null, null, str, null, null, text, list, null, 0, null, 0, null, null, null, null, null, null, null, null, null, 1048475, null));
    }

    public static /* synthetic */ void e2(TemplateEditViewModel templateEditViewModel, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        templateEditViewModel.d2(list, z);
    }

    public static final CharSequence f2(TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.getWidgetId() + ":edit=" + item.getEditVersion() + ",replaced=" + item.getUserImageReplaced() + ",behindTime=" + item.getBehindTime() + ",bg=" + item.getBgPath() + ",fg=" + item.getFgPath() + ",tw=" + item.getTextureWindowVisibleW() + ",pan=(" + item.getTextureWindowPanX() + Consistents.CONTACT_DOS + item.getTextureWindowPanY() + ")";
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final TemplateUiState g2(TemplateEditViewModel templateEditViewModel, List list, TemplateUiState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        List<TemplateTextState> listJ2 = templateEditViewModel.J2(state.o(), list, state.getTemplate());
        String selectedTextSlotId = state.getSelectedTextSlotId();
        Object obj = null;
        if (selectedTextSlotId == null) {
            selectedTextSlotId = state.getText().getSlotId();
        } else {
            if (StringsKt.isBlank(selectedTextSlotId)) {
                selectedTextSlotId = null;
            }
            if (selectedTextSlotId == null) {
            }
        }
        Iterator<T> it = listJ2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((TemplateTextState) next).getSlotId(), selectedTextSlotId)) {
                obj = next;
                break;
            }
        }
        TemplateTextState text = (TemplateTextState) obj;
        if (text == null && (text = (TemplateTextState) CollectionsKt.firstOrNull((List) listJ2)) == null) {
            text = state.getText();
        }
        TemplateTextState templateTextState = text;
        TemplateImageState templateImageState = new TemplateImageState(list);
        String slotId = templateTextState.getSlotId();
        if (StringsKt.isBlank(slotId)) {
            slotId = state.getSelectedTextSlotId();
        }
        return templateEditViewModel.M2(TemplateUiState.b(state, null, null, null, templateImageState, null, templateTextState, listJ2, slotId, 0, null, 0, null, null, null, null, null, new TemplateMultiCompositeState(null, null, null, 0L, null, 31, null), null, null, null, 982807, null));
    }

    public static final TemplateUiState i2(int i, TemplateEditViewModel templateEditViewModel, TemplateUiState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return state.getSelectedPreviewPageIndex() == i ? state : templateEditViewModel.M2(TemplateUiState.b(state, null, null, null, null, null, null, null, null, i, null, 0, null, null, null, null, null, null, null, null, null, 1048319, null));
    }

    public static final TemplateUiState k2(TemplateStickerLayer templateStickerLayer, TemplateUiState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return TemplateUiState.b(it, null, null, null, null, null, null, null, null, 0, null, 0, null, null, null, null, templateStickerLayer, null, null, null, null, 1015807, null);
    }

    public static /* synthetic */ Object l0(TemplateEditViewModel templateEditViewModel, Map map, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 1;
        }
        return templateEditViewModel.j0(map, i, continuation);
    }

    public static final TemplateUiState m2(String str, TemplateUiState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return TemplateUiState.b(it, null, null, null, null, null, null, null, null, 0, null, 0, null, null, null, null, null, null, null, str, null, 786431, null);
    }

    public static /* synthetic */ void o2(TemplateEditViewModel templateEditViewModel, String str, String str2, String str3, String str4, String str5, Integer num, Float f, Float f2, Float f3, Float f4, Float f5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        if ((i & 32) != 0) {
            num = null;
        }
        if ((i & 64) != 0) {
            f = null;
        }
        if ((i & 128) != 0) {
            f2 = null;
        }
        if ((i & 256) != 0) {
            f3 = null;
        }
        if ((i & 512) != 0) {
            f4 = null;
        }
        if ((i & 1024) != 0) {
            f5 = null;
        }
        templateEditViewModel.n2(str, str2, str3, str4, str5, num, f, f2, f3, f4, f5);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final TemplateUiState p2(TemplateEditViewModel templateEditViewModel, String str, String str2, String str3, String str4, String str5, Integer num, Float f, Float f2, Float f3, Float f4, Float f5, TemplateUiState state) {
        String str6;
        Intrinsics.checkNotNullParameter(state, "state");
        String strComponent1 = templateEditViewModel.K0(state).component1();
        Object obj = null;
        if (str == null) {
            str6 = strComponent1;
        } else {
            String str7 = !StringsKt.isBlank(str) ? str : null;
            if (str7 != null) {
                str6 = str7;
            }
        }
        if (StringsKt.isBlank(str6)) {
            return state;
        }
        boolean zE = nva.a.e(state.getTemplate());
        List<TemplateTextState> listO = state.o();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listO, 10));
        for (TemplateTextState templateTextStateB : listO) {
            if (Intrinsics.areEqual(templateTextStateB.getSlotId(), str6)) {
                templateTextStateB = TemplateTextState.b(templateTextStateB, null, null, null, 0, null, str2 == null ? templateTextStateB.getText() : str2, str3 == null ? templateTextStateB.getColorHex() : str3, str4 == null ? templateTextStateB.getFontFamily() : str4, str5 == null ? templateTextStateB.getFontId() : str5, num == null ? templateTextStateB.getFontWeight() : num, f == null ? templateTextStateB.getTextSize() : f, f2 == null ? templateTextStateB.u() : f2, f3 == null ? templateTextStateB.v() : f3, f4 == null ? templateTextStateB.getRectW() : f4, f5 == null ? templateTextStateB.getRectH() : f5, templateTextStateB.getChanged() || (zE && str2 != null), null, null, null, null, null, null, null, false, false, 33488927, null);
            }
            arrayList.add(templateTextStateB);
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((TemplateTextState) next).getSlotId(), str6)) {
                obj = next;
                break;
            }
        }
        TemplateTextState text = (TemplateTextState) obj;
        if (text == null) {
            text = state.getText();
        }
        return TemplateUiState.b(state, null, null, null, null, null, text, arrayList, str6, 0, null, 0, null, null, null, null, null, null, null, null, null, 1048351, null);
    }

    public static final TemplateUiState q0(String str, String str2, TemplateTimeState templateTimeState, TemplateUiState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        List<TemplateTimeRenderItem> listD = state.getTimeRender().d();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD) {
            if (!Intrinsics.areEqual(((TemplateTimeRenderItem) obj).getImageKey(), str)) {
                arrayList.add(obj);
            }
        }
        return TemplateUiState.b(state, null, null, null, null, TemplateTimeRenderState.b(state.getTimeRender(), null, null, CollectionsKt.plus((Collection<? extends TemplateTimeRenderItem>) arrayList, new TemplateTimeRenderItem(str, str2, templateTimeState)), null, 11, null), null, null, null, 0, null, 0, null, null, null, null, null, null, null, null, null, 1048559, null);
    }

    public static final TemplateUiState r2(Map map, TemplateEditViewModel templateEditViewModel, String str, int i, TemplateUiState state) {
        String str2;
        Intrinsics.checkNotNullParameter(state, "state");
        Map mutableMap = MapsKt.toMutableMap(state.p());
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            Map mapEmptyMap = (Map) mutableMap.get(str3);
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            mutableMap.put(str3, MapsKt.plus(mapEmptyMap, TuplesKt.to(str, str4)));
        }
        String strJ0 = templateEditViewModel.J0(state);
        if (strJ0 == null || (str2 = (String) map.get(strJ0)) == null) {
            str2 = (String) CollectionsKt.firstOrNull(map.values());
        }
        String str5 = str2;
        return TemplateUiState.b(state, null, null, null, null, null, (str5 == null || StringsKt.isBlank(str5) || !Intrinsics.areEqual(state.getText().getSlotId(), str)) ? state.getText() : TemplateTextState.b(state.getText(), null, null, null, 0, null, null, str5, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, false, false, 33554367, null), null, null, 0, null, 0, mutableMap, MapsKt.plus(state.m(), TuplesKt.to(str, Integer.valueOf(i))), null, null, null, null, null, null, null, 1042399, null);
    }

    public static final TemplateUiState s0(SmartTimeStyleComputationResult smartTimeStyleComputationResult, List list, TemplateEditViewModel templateEditViewModel, TemplateTimeState templateTimeState, TemplateUiState current) {
        Intrinsics.checkNotNullParameter(current, "current");
        if (current.getTimeRender().getMode() != TimeRenderMode.SMART) {
            return current;
        }
        List<TemplateTimeRenderItem> listB = smartTimeStyleComputationResult.b();
        ArrayList arrayList = new ArrayList();
        for (TemplateTimeRenderItem templateTimeRenderItem : listB) {
            String imageKey = templateTimeRenderItem.getImageKey();
            Pair pair = null;
            if (imageKey != null) {
                if (StringsKt.isBlank(imageKey)) {
                    imageKey = null;
                }
                if (imageKey != null) {
                    pair = TuplesKt.to(imageKey, templateTimeRenderItem);
                }
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map map = MapsKt.toMap(arrayList);
        List list2 = list;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        int i = 0;
        int i2 = 0;
        for (Object obj : list2) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList2.add(r1n.a((TemplateImageItem) obj, i2));
            i2 = i3;
        }
        Set set = CollectionsKt.toSet(arrayList2);
        List<TemplateTimeRenderItem> listD = current.getTimeRender().d();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listD) {
            String imageKey2 = ((TemplateTimeRenderItem) obj2).getImageKey();
            if (imageKey2 == null || StringsKt.isBlank(imageKey2) || !set.contains(imageKey2)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (Object obj3 : list2) {
            int i4 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String strA = r1n.a((TemplateImageItem) obj3, i);
            TemplateTimeRenderItem templateTimeRenderItem2 = (TemplateTimeRenderItem) map.get(strA);
            if (templateTimeRenderItem2 == null) {
                TemplateTimeState templateTimeStateG = current.getTimeRender().g(strA);
                if (templateTimeStateG == null) {
                    templateTimeStateG = templateTimeState;
                }
                templateTimeRenderItem2 = new TemplateTimeRenderItem(strA, templateTimeStateG.getTimeStyleId(), templateTimeStateG);
            }
            arrayList4.add(templateTimeRenderItem2);
            i = i4;
        }
        return TemplateUiState.b(current, null, null, null, null, TemplateTimeRenderState.b(current.getTimeRender(), null, null, CollectionsKt.plus((Collection) arrayList3, (Iterable) arrayList4), null, 11, null), null, null, null, 0, null, 0, null, null, null, null, null, null, null, null, null, 1048559, null);
    }

    public static final TemplateUiState t2(String str, float f, String str2, TemplateUiState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        TemplateTimeState templateTimeStateCopy$default = TemplateTimeState.copy$default(state.getTimeRender().f(), null, null, null, str, f, str2, null, null, null, null, null, null, null, null, null, null, null, null, 262087, null);
        String timeColorStyleCurrent = str2 == null ? str : str2;
        if (timeColorStyleCurrent == null || StringsKt.isBlank(timeColorStyleCurrent)) {
            timeColorStyleCurrent = null;
        }
        TemplateTimeRenderState templateTimeRenderStateH = state.getTimeRender().h(templateTimeStateCopy$default);
        if (timeColorStyleCurrent == null) {
            timeColorStyleCurrent = state.getTimeColorStyleCurrent();
        }
        return TemplateUiState.b(state, null, null, null, null, templateTimeRenderStateH, null, null, null, 0, null, 0, null, null, null, null, null, null, null, null, timeColorStyleCurrent, 523247, null);
    }

    public static /* synthetic */ void u0(TemplateEditViewModel templateEditViewModel, TemplateTimeState templateTimeState, int i, int i2, String str, AtomicInteger atomicInteger, int i3, int i4, Object obj) {
        if ((i4 & 16) != 0) {
            atomicInteger = new AtomicInteger(0);
        }
        templateEditViewModel.t0(templateTimeState, i, i2, str, atomicInteger, (i4 & 32) != 0 ? 0 : i3);
    }

    public static /* synthetic */ void u1(TemplateEditViewModel templateEditViewModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        templateEditViewModel.t1(str);
    }

    public static final TemplateUiState v1(TemplateEditViewModel templateEditViewModel, TemplateTimeState templateTimeState, TemplateUiState current) {
        Intrinsics.checkNotNullParameter(current, "current");
        return TemplateUiState.b(current, null, null, null, null, TemplateTimeRenderState.b(current.getTimeRender(), null, null, templateEditViewModel.o1(current, CollectionsKt.emptyList(), templateTimeState), null, 3, null), null, null, null, 0, null, 0, null, null, null, null, null, null, null, null, null, 1048559, null);
    }

    public static final TemplateUiState v2(Bitmap bitmap, Bitmap bitmap2, String str, float f, String str2, TemplateEditViewModel templateEditViewModel, int i, boolean z, TemplateUiState state) {
        Collection collectionEmptyList;
        Intrinsics.checkNotNullParameter(state, "state");
        TemplateTimeState templateTimeStateF = state.getTimeRender().f();
        TemplateTimeState templateTimeStateCopy$default = TemplateTimeState.copy$default(templateTimeStateF, null, null, null, str, f, str2, (bitmap == null || templateTimeStateF.getTimeBp() != bitmap2) ? templateTimeStateF.getTimeBp() : bitmap, null, null, null, null, null, null, null, null, null, null, null, 262023, null);
        String strP1 = templateEditViewModel.P1(i, str, str2);
        if (!z) {
            String strJ0 = templateEditViewModel.J0(state);
            if (strJ0 == null || StringsKt.isBlank(strJ0)) {
                TemplateTimeRenderState templateTimeRenderStateH = state.getTimeRender().h(templateTimeStateCopy$default);
                if (strP1 == null) {
                    strP1 = state.getTimeColorStyleCurrent();
                }
                return TemplateUiState.b(state, null, null, null, null, templateTimeRenderStateH, null, null, null, 0, null, i, null, null, null, null, null, null, null, null, strP1, 523247, null);
            }
            TemplateScopedTimeColor templateScopedTimeColor = new TemplateScopedTimeColor(str, f, str2);
            TemplateTimeRenderState templateTimeRenderStateH2 = state.getTimeRender().h(templateTimeStateCopy$default);
            Map mapPlus = MapsKt.plus(state.t(), TuplesKt.to(strJ0, templateScopedTimeColor));
            if (strP1 == null) {
                strP1 = state.getTimeColorStyleCurrent();
            }
            return TemplateUiState.b(state, null, null, null, null, templateTimeRenderStateH2, null, null, null, 0, mapPlus, i, null, null, null, null, null, null, null, null, strP1, 522735, null);
        }
        if (state.getTimeRender().getMode() == TimeRenderMode.SMART) {
            List<TemplateTimeRenderItem> listD = state.getTimeRender().d();
            collectionEmptyList = new ArrayList();
            for (Object obj : listD) {
                String imageKey = ((TemplateTimeRenderItem) obj).getImageKey();
                if (!(imageKey == null || StringsKt.isBlank(imageKey))) {
                    collectionEmptyList.add(obj);
                }
            }
        } else {
            collectionEmptyList = CollectionsKt.emptyList();
        }
        TemplateTimeRenderState templateTimeRenderStateB = TemplateTimeRenderState.b(state.getTimeRender(), null, null, CollectionsKt.plus((Collection) CollectionsKt.listOf(new TemplateTimeRenderItem(null, templateTimeStateCopy$default.getTimeStyleId(), templateTimeStateCopy$default)), (Iterable) collectionEmptyList), null, 11, null);
        Map mapEmptyMap = MapsKt.emptyMap();
        if (strP1 == null) {
            strP1 = state.getTimeColorStyleCurrent();
        }
        return TemplateUiState.b(state, null, null, null, null, templateTimeRenderStateB, null, null, null, 0, mapEmptyMap, i, null, null, null, null, null, null, null, null, strP1, 522735, null);
    }

    public static final TemplateUiState x2(String str, TemplateUiState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return TemplateUiState.b(it, null, null, null, null, null, null, null, null, 0, null, 0, null, null, null, null, null, null, null, null, str, 524287, null);
    }

    public static final TemplateUiState y0(TemplateEditViewModel templateEditViewModel, qnm qnmVar, TemplateUiState current) {
        Intrinsics.checkNotNullParameter(current, "current");
        return templateEditViewModel.M2(TemplateUiStateDefaultsMerger.a.h(qnmVar, current));
    }

    public static final Unit z0(TemplateEditViewModel templateEditViewModel, final qnm qnmVar, final List loaded, final TemplateFrameItem templateFrameItem) {
        Intrinsics.checkNotNullParameter(loaded, "loaded");
        templateEditViewModel.L2(new Function1() { // from class: com.oplus.aiunit.vision.usm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateEditViewModel.A0(qnmVar, templateFrameItem, loaded, (TemplateUiState) obj);
            }
        });
        TemplateFrameItem selectedItem = templateEditViewModel._uiState.getValue().getFrame().getSelectedItem();
        if (selectedItem != null) {
            templateEditViewModel.U0().f(selectedItem, false);
        }
        templateEditViewModel.q1("frameBitmaps");
        return Unit.INSTANCE;
    }

    public static final TemplateUiState z2(Bitmap bitmap, String str, Float f, Float f2, Float f3, Float f4, String str2, Bitmap bitmap2, Float f5, Float f6, Float f7, Float f8, TemplateUiState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        TemplateTimeState templateTimeStateCopy$default = TemplateTimeState.copy$default(state.getTimeRender().f(), null, null, null, null, 0.0f, null, bitmap, str, f, f2, f3, f4, str2, bitmap2, f5, f6, f7, f8, 63, null);
        return TemplateUiState.b(state, null, null, null, null, state.getTimeRender().getMode() == TimeRenderMode.NORMAL ? state.getTimeRender().i(templateTimeStateCopy$default) : state.getTimeRender().h(templateTimeStateCopy$default), null, null, null, 0, null, 0, null, null, null, null, null, null, null, null, null, 1048559, null);
    }

    public final void A1(int index, @NotNull TemplateImageItem item, boolean recomputeSmartTime) {
        Intrinsics.checkNotNullParameter(item, "item");
        List<TemplateImageItem> listB = this._uiState.getValue().getImage().b();
        if (index < 0 || index >= listB.size()) {
            return;
        }
        List<TemplateImageItem> mutableList = CollectionsKt.toMutableList((Collection) listB);
        mutableList.set(index, item);
        d2(mutableList, recomputeSmartTime);
    }

    public final void A2(@Nullable final String timeStyleId, @Nullable final String fontId, @Nullable final String fontWeightId, @Nullable final String colorHex, @Nullable final String uiIgnore) {
        L2(new Function1() { // from class: com.oplus.aiunit.vision.fsm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateEditViewModel.C2(timeStyleId, this, fontId, fontWeightId, colorHex, uiIgnore, (TemplateUiState) obj);
            }
        });
    }

    public final void B0(@NotNull String wfUniqueId) {
        Intrinsics.checkNotNullParameter(wfUniqueId, "wfUniqueId");
        if (StringsKt.isBlank(wfUniqueId)) {
            return;
        }
        this.wristFreeScreenOnWfUniqueId = wfUniqueId;
        boolean zI = enh.i(wfUniqueId);
        boolean zJ = enh.j(wfUniqueId);
        this._wristFreeScreenOn.setValue(Boolean.valueOf(zJ));
        this.lastSyncedWristFreeScreenOn = zI;
        y1();
        hnp.d("WfScreenOnSync", "bindWristFreeScreenOnIdentity uid=" + wfUniqueId + " isOn=" + zJ + " applied=" + zI + " dirty=" + this._hasWristFreeScreenOnChanged.getValue());
    }

    public final List<TemplateImageItem> C0(qnm template) {
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a imagePalette = template.getImagePalette();
        if (imagePalette == null) {
            return CollectionsKt.emptyList();
        }
        if ((imagePalette.getContentType() == ImageContentType.NORMAL || imagePalette.getContentType() == ImageContentType.LINKAGE) && !imagePalette.e().isEmpty()) {
            List<TemplateImageItem> listA = qtm.a.a(imagePalette, template.getAssetLoader(), template.getFramePalette(), template.getTimePalette(), this._uiState.getValue().getTimeRender().f().getTimeStyleId());
            if (!listA.isEmpty()) {
                return vum.a.j(listA, template.getRootDir());
            }
            hnp.g("TemplateEditViewModel", "palette bootstrap factory empty templateId=" + template.j() + " slots=" + imagePalette.e().size() + " root=" + template.getRootDir());
            return CollectionsKt.emptyList();
        }
        return CollectionsKt.emptyList();
    }

    public final void C1(Integer index) {
        if (index == null || index.intValue() < 0) {
            return;
        }
        this._previewFocusRequests.tryEmit(index);
    }

    public final void D0() {
        this.batchImportTotal = 0;
        this.batchImportIndex = 0;
    }

    public final void D1(@Nullable String relatedId, @Nullable String dataSourceId, @Nullable Integer fallbackRawIndex) {
        TemplateUiState value = this._uiState.getValue();
        zym zymVar = zym.a;
        Integer numC = zymVar.c(value, fallbackRawIndex);
        if (numC == null) {
            numC = zymVar.d(value, relatedId, dataSourceId);
        }
        C1(numC);
    }

    public final void D2(@NotNull final Map<String, String> colorHexByImageKey, @NotNull final Map<String, TemplateTimeState> resolvedTimeStateByImageKey, final int pickSource) {
        Intrinsics.checkNotNullParameter(colorHexByImageKey, "colorHexByImageKey");
        Intrinsics.checkNotNullParameter(resolvedTimeStateByImageKey, "resolvedTimeStateByImageKey");
        if (colorHexByImageKey.isEmpty()) {
            return;
        }
        L2(new Function1() { // from class: com.oplus.aiunit.vision.csm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateEditViewModel.E2(colorHexByImageKey, this, resolvedTimeStateByImageKey, pickSource, (TemplateUiState) obj);
            }
        });
    }

    public final void E0() {
        this.pendingPickedMediaUris.clear();
        D0();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E1(@Nullable String slotId) {
        TemplateUiState value = this._uiState.getValue();
        Object obj = null;
        if (slotId == null) {
            slotId = value.getSelectedTextSlotId();
        } else {
            if (StringsKt.isBlank(slotId)) {
                slotId = null;
            }
            if (slotId == null) {
            }
        }
        if (nva.a.e(value.getTemplate())) {
            C1(zym.a.e(value, slotId));
            return;
        }
        Iterator<T> it = value.o().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((TemplateTextState) next).getSlotId(), slotId)) {
                obj = next;
                break;
            }
        }
        TemplateTextState templateTextState = (TemplateTextState) obj;
        if (templateTextState == null) {
            return;
        }
        zym zymVar = zym.a;
        Integer numD = zymVar.d(value, templateTextState.getRelatedId(), templateTextState.getDataSourceId());
        if (numD != null) {
            C1(numD);
        } else {
            C1(zymVar.e(value, slotId));
        }
    }

    public final void F0() {
        this._previewLiveTintClear.tryEmit(Unit.INSTANCE);
    }

    public final void F1() {
        int i = this.pendingInitBaselineTasks;
        if (i == 0) {
            G1();
            return;
        }
        hnp.a("TemplateEditViewModel", "resetBaselineIfInitCompleted skipped remaining=" + i + " templateId=" + this._uiState.getValue().getTemplateId());
    }

    public final void F2(boolean transferring) {
        this._transferring.setValue(Boolean.valueOf(transferring));
    }

    public final void G0() {
        L2(new Function1() { // from class: com.oplus.aiunit.vision.ctm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateEditViewModel.H0((TemplateUiState) obj);
            }
        });
    }

    public final void G1() {
        TemplateUiState value = this._uiState.getValue();
        this.baselineSnapshot = tom.a.a(value);
        this._hasConfigChanged.setValue(Boolean.FALSE);
        if (this._initialApplyFingerprint == null) {
            this._initialApplyFingerprint = yl0.b(yl0.a, value, 0, 2, null).c();
        }
        hnp.d("TemplateEditViewModel", "configChange resetBaseline templateId=" + value.getTemplateId());
    }

    public final void G2(@NotNull final String slotId, final int providerId) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        L2(new Function1() { // from class: com.oplus.aiunit.vision.rsm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateEditViewModel.H2(slotId, providerId, (TemplateUiState) obj);
            }
        });
    }

    public final void H1(int total) {
        this.batchImportTotal = total;
        this.batchImportIndex = 0;
    }

    public final void I0(TemplateTimeState resolved) {
        y2(resolved.getTimeBp(), resolved.getStartX(), resolved.getStartY(), resolved.getWidth(), resolved.getHeight(), resolved.getStyleType(), resolved.getSource(), resolved.getTimeBgBp(), resolved.getTimeBgStartX(), resolved.getTimeBgStartY(), resolved.getTimeBgWidth(), resolved.getTimeBgHeight());
    }

    @NotNull
    public final TemplateTimeState I1(@NotNull TemplateTimeState base) {
        Intrinsics.checkNotNullParameter(base, "base");
        TemplateUiState value = this._uiState.getValue();
        String strJ0 = J0(value);
        return strJ0 == null ? base : v0(value, strJ0, base);
    }

    public final void I2(boolean on) {
        boolean zBooleanValue = this._wristFreeScreenOn.getValue().booleanValue();
        if (zBooleanValue == on) {
            return;
        }
        this._wristFreeScreenOn.setValue(Boolean.valueOf(on));
        y1();
        hnp.d("WfScreenOnSync", "setWristFreeScreenOn from=" + zBooleanValue + " to=" + on + " dirty=" + this._hasWristFreeScreenOnChanged.getValue());
    }

    public final String J0(TemplateUiState state) {
        List<TemplateImageItem> listB = jzm.a.b(state);
        int selectedPreviewPageIndex = state.getSelectedPreviewPageIndex();
        if (((TemplateImageItem) CollectionsKt.getOrNull(listB, selectedPreviewPageIndex)) == null) {
            return null;
        }
        return r1n.b(selectedPreviewPageIndex);
    }

    public final TemplateTimeState J1(TemplateUiState state, hen timePalette) {
        TimeStyleChoice next;
        TemplateTimeState templateTimeStateF = state.getTimeRender().f();
        TemplateTimeState templateTimeState = this.lastDrawableTimeState;
        if (templateTimeState != null) {
            String fontId = templateTimeStateF.getFontId();
            if (fontId == null) {
                fontId = templateTimeState.getFontId();
            }
            String str = fontId;
            String fontWeightId = templateTimeStateF.getFontWeightId();
            if (fontWeightId == null) {
                fontWeightId = templateTimeState.getFontWeightId();
            }
            return TemplateTimeState.copy$default(templateTimeState, null, str, fontWeightId, null, 0.0f, null, null, null, null, null, null, null, null, null, null, null, null, null, 262137, null);
        }
        if (!timePalette.j(templateTimeStateF.getTimeStyleId())) {
            return templateTimeStateF;
        }
        Iterator<TimeStyleChoice> it = timePalette.g().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!next.getIsSmartComposition()) {
                break;
            }
        }
        TimeStyleChoice timeStyleChoice = next;
        String id = timeStyleChoice != null ? timeStyleChoice.getId() : null;
        if (id == null || StringsKt.isBlank(id)) {
            return templateTimeStateF;
        }
        String strI = timePalette.c(id).i(templateTimeStateF.getFontId());
        if (strI == null && (strI = timePalette.c(id).i(null)) == null) {
            strI = templateTimeStateF.getFontId();
        }
        return TemplateTimeState.copy$default(templateTimeStateF, id, strI, null, null, 0.0f, null, null, null, null, null, null, null, null, null, null, null, null, null, 262140, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<TemplateTextState> J2(List<TemplateTextState> textSlots, List<TemplateImageItem> imageItems, qnm template) {
        String str;
        Pair pair;
        n7n textPalette;
        if (!textSlots.isEmpty() && !imageItems.isEmpty()) {
            nva nvaVar = nva.a;
            List<TextSlot> listEmptyList = null;
            if (nvaVar.e(template)) {
                if (template != null && (textPalette = template.getTextPalette()) != null) {
                    listEmptyList = textPalette.j();
                }
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                return nvaVar.p(textSlots, imageItems, template, listEmptyList);
            }
            ArrayList arrayList = new ArrayList();
            for (TemplateImageItem templateImageItem : imageItems) {
                String relatedId = templateImageItem.getRelatedId();
                if (relatedId == null) {
                    pair = null;
                } else {
                    if (StringsKt.isBlank(relatedId)) {
                        relatedId = null;
                    }
                    if (relatedId != null) {
                        pair = TuplesKt.to(relatedId, p1(templateImageItem.getBgColor()));
                    }
                }
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            Map map = MapsKt.toMap(arrayList);
            if (!map.isEmpty()) {
                List<TemplateTextState> list = textSlots;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                boolean z = false;
                for (TemplateTextState templateTextStateB : list) {
                    String relatedId2 = templateTextStateB.getRelatedId();
                    if (relatedId2 != null) {
                        if (StringsKt.isBlank(relatedId2)) {
                            relatedId2 = null;
                        }
                        if (relatedId2 != null && (str = (String) map.get(relatedId2)) != null && !StringsKt.equals(templateTextStateB.getColorHex(), str, true)) {
                            z = true;
                            templateTextStateB = TemplateTextState.b(templateTextStateB, null, null, null, 0, null, null, str, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, false, false, 33554367, null);
                        }
                    }
                    arrayList2.add(templateTextStateB);
                }
                if (z) {
                    return arrayList2;
                }
            }
        }
        return textSlots;
    }

    public final Pair<String, TemplateTextState> K0(TemplateUiState state) {
        Object next;
        Iterator<T> it = state.o().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((TemplateTextState) next).getSlotId(), state.getSelectedTextSlotId())) {
                break;
            }
        }
        TemplateTextState templateTextState = (TemplateTextState) next;
        if (templateTextState == null && (templateTextState = (TemplateTextState) CollectionsKt.firstOrNull((List) state.o())) == null) {
            templateTextState = new TemplateTextState(null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, false, false, 33554431, null);
        }
        String slotId = templateTextState.getSlotId();
        if (StringsKt.isBlank(slotId) && (slotId = state.getSelectedTextSlotId()) == null) {
            slotId = "";
        }
        return TuplesKt.to(slotId, templateTextState);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object K1(Continuation<? super Unit> continuation) {
        TemplateEditViewModel$resolvePrimaryTimePreviewIfNeeded$1 templateEditViewModel$resolvePrimaryTimePreviewIfNeeded$1;
        if (continuation instanceof TemplateEditViewModel$resolvePrimaryTimePreviewIfNeeded$1) {
            templateEditViewModel$resolvePrimaryTimePreviewIfNeeded$1 = (TemplateEditViewModel$resolvePrimaryTimePreviewIfNeeded$1) continuation;
            int i = templateEditViewModel$resolvePrimaryTimePreviewIfNeeded$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateEditViewModel$resolvePrimaryTimePreviewIfNeeded$1.label = i - Integer.MIN_VALUE;
            } else {
                templateEditViewModel$resolvePrimaryTimePreviewIfNeeded$1 = new TemplateEditViewModel$resolvePrimaryTimePreviewIfNeeded$1(this, continuation);
            }
        }
        Object objWithContext = templateEditViewModel$resolvePrimaryTimePreviewIfNeeded$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateEditViewModel$resolvePrimaryTimePreviewIfNeeded$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            qnm template = this._uiState.getValue().getTemplate();
            if (template != null && this._uiState.getValue().getTimeRender().getMode() != TimeRenderMode.SMART && template.getTimePalette() != null && !eom.a.g(this._uiState.getValue(), true)) {
                CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                TemplateEditViewModel$resolvePrimaryTimePreviewIfNeeded$resolved$1 templateEditViewModel$resolvePrimaryTimePreviewIfNeeded$resolved$1 = new TemplateEditViewModel$resolvePrimaryTimePreviewIfNeeded$resolved$1(this, template, null);
                templateEditViewModel$resolvePrimaryTimePreviewIfNeeded$1.L$0 = SpillingKt.nullOutSpilledVariable(template);
                templateEditViewModel$resolvePrimaryTimePreviewIfNeeded$1.label = 1;
                objWithContext = BuildersKt.withContext(coroutineDispatcher, templateEditViewModel$resolvePrimaryTimePreviewIfNeeded$resolved$1, templateEditViewModel$resolvePrimaryTimePreviewIfNeeded$1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objWithContext);
        TemplateTimeState templateTimeState = (TemplateTimeState) objWithContext;
        if (templateTimeState == null) {
            return Unit.INSTANCE;
        }
        int i3 = this.cachedAdaptScreenW;
        int i4 = this.cachedAdaptScreenH;
        if (i3 <= 0 || i4 <= 0) {
            y2(templateTimeState.getTimeBp(), templateTimeState.getStartX(), templateTimeState.getStartY(), templateTimeState.getWidth(), templateTimeState.getHeight(), templateTimeState.getStyleType(), templateTimeState.getSource(), templateTimeState.getTimeBgBp(), templateTimeState.getTimeBgStartX(), templateTimeState.getTimeBgStartY(), templateTimeState.getTimeBgWidth(), templateTimeState.getTimeBgHeight());
        } else {
            u0(this, templateTimeState, i3, i4, this.cachedAdaptWorkspaceRoot, null, 0, 48, null);
        }
        return Unit.INSTANCE;
    }

    public final void K2(@NotNull List<TemplatePreviewFrame> frames) {
        Intrinsics.checkNotNullParameter(frames, "frames");
        this._previewFrames.setValue(frames);
    }

    public final void L0() {
        Job job = this.smartTimeJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.smartTimeJob = null;
        this.lastDrawableTimeState = null;
        L2(new Function1() { // from class: com.oplus.aiunit.vision.hsm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateEditViewModel.M0((TemplateUiState) obj);
            }
        });
    }

    public final void L1() {
        qnm template;
        hen timePalette;
        String time;
        TemplateUiState value = this._uiState.getValue();
        if (value.getTimeRender().getMode() != TimeRenderMode.SMART || (template = value.getTemplate()) == null || (timePalette = template.getTimePalette()) == null) {
            return;
        }
        TemplateTimeState templateTimeStateJ1 = J1(value, timePalette);
        List<TemplateImageItem> listB = jzm.a.b(value);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listB.iterator();
        int i = 0;
        while (true) {
            PerImageTimeResolveRequest perImageTimeResolveRequest = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TemplateImageItem templateImageItem = (TemplateImageItem) next;
            MatchedColorInfo matched = templateImageItem.getMatched();
            if (matched != null && (time = matched.getTime()) != null) {
                if (StringsKt.isBlank(time)) {
                    time = null;
                }
                if (time != null) {
                    perImageTimeResolveRequest = new PerImageTimeResolveRequest(r1n.a(templateImageItem, i), time, templateTimeStateJ1);
                }
            }
            if (perImageTimeResolveRequest != null) {
                arrayList.add(perImageTimeResolveRequest);
            }
            i = i2;
        }
        if (arrayList.isEmpty()) {
            u1(this, null, 1, null);
            return;
        }
        Job job = this.smartTimeJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.smartTimeJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new TemplateEditViewModel$resolveSmartTimeFromPersistedMatches$1(this, template, arrayList, templateTimeStateJ1, null), 3, null);
    }

    public final void L2(Function1<? super TemplateUiState, TemplateUiState> transform) {
        TemplateUiState value;
        MutableStateFlow<TemplateUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, transform.invoke(value)));
        x1();
    }

    public final TextColorDecision M1(TemplateUiState state, TemplateTextState slot) {
        ImageContentType contentType;
        TemplateImageItem templateImageItem;
        List<TextColorOption> listEmptyList;
        n7n textPalette;
        n7n textPalette2;
        w53<ColorChoice> w53VarD;
        Object next;
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a imagePalette;
        List<TemplateImageItem> listB = jzm.a.b(state);
        qnm template = state.getTemplate();
        if (template == null || (imagePalette = template.getImagePalette()) == null || (contentType = imagePalette.getContentType()) == null) {
            TemplateImageItem templateImageItem2 = (TemplateImageItem) CollectionsKt.firstOrNull((List) listB);
            contentType = templateImageItem2 != null ? templateImageItem2.getContentType() : ImageContentType.NORMAL;
        }
        String forceTintColorHex = null;
        if (contentType.isMulti()) {
            Iterator<T> it = listB.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (j1((TemplateImageItem) next)) {
                    break;
                }
            }
            templateImageItem = (TemplateImageItem) next;
            if (templateImageItem == null) {
                templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) listB);
            }
        } else {
            templateImageItem = (TemplateImageItem) CollectionsKt.getOrNull(listB, state.getSelectedPreviewPageIndex());
        }
        TemplateImageItem templateImageItem3 = templateImageItem;
        qnm template2 = state.getTemplate();
        if (template2 == null || (textPalette2 = template2.getTextPalette()) == null || (w53VarD = textPalette2.d()) == null) {
            listEmptyList = null;
        } else {
            listEmptyList = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(w53VarD, 10));
            for (ColorChoice colorChoice : w53VarD) {
                listEmptyList.add(new TextColorOption(colorChoice.getId(), colorChoice.c()));
            }
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<TextColorOption> list = listEmptyList;
        m7n m7nVar = m7n.a;
        String textColorStyleCurrent = state.getTextColorStyleCurrent();
        if (!contentType.isMulti()) {
            listB = CollectionsKt.listOfNotNull(templateImageItem3);
        }
        List<TemplateImageItem> list2 = listB;
        qnm template3 = state.getTemplate();
        if (template3 != null && (textPalette = template3.getTextPalette()) != null) {
            forceTintColorHex = textPalette.getForceTintColorHex();
        }
        return m7nVar.b(templateImageItem3, slot, textColorStyleCurrent, list, list2, forceTintColorHex);
    }

    public final TemplateUiState M2(TemplateUiState templateUiState) {
        return sva.a.d(templateUiState);
    }

    public final void N0(@NotNull String slotId, int argb) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        if (StringsKt.isBlank(slotId)) {
            return;
        }
        this._textPreviewLiveTint.tryEmit(new TextPreviewLiveTint(slotId, argb));
    }

    @Nullable
    public final TextColorDecision N1(@NotNull String slotId) {
        Object next;
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        if (StringsKt.isBlank(slotId)) {
            return null;
        }
        TemplateUiState value = this._uiState.getValue();
        Iterator<T> it = value.o().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((TemplateTextState) next).getSlotId(), slotId)) {
                break;
            }
        }
        TemplateTextState templateTextState = (TemplateTextState) next;
        if (templateTextState == null) {
            TemplateTextState text = value.getText();
            templateTextState = Intrinsics.areEqual(text.getSlotId(), slotId) ? text : null;
            if (templateTextState == null) {
                return null;
            }
        }
        return M1(value, templateTextState);
    }

    public final void O0(int argb) {
        this._timePreviewLiveTintArgb.tryEmit(Integer.valueOf(argb));
    }

    @Nullable
    public final TextColorDecision O1() {
        hen timePalette;
        ImageContentType contentType;
        TemplateImageItem templateImageItem;
        Object next;
        TemplateUiState value = this._uiState.getValue();
        qnm template = value.getTemplate();
        if (template == null || (timePalette = template.getTimePalette()) == null) {
            return null;
        }
        TemplateTimeState templateTimeStateF = value.getTimeRender().f();
        TimeStyleChoice timeStyleChoiceL = timePalette.l(templateTimeStateF.getTimeStyleId());
        boolean z = timeStyleChoiceL != null && timeStyleChoiceL.getSupportColor();
        List<TemplateImageItem> listB = jzm.a.b(value);
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a imagePalette = template.getImagePalette();
        if (imagePalette == null || (contentType = imagePalette.getContentType()) == null) {
            TemplateImageItem templateImageItem2 = (TemplateImageItem) CollectionsKt.firstOrNull((List) listB);
            contentType = templateImageItem2 != null ? templateImageItem2.getContentType() : ImageContentType.NORMAL;
        }
        if (contentType.isMulti()) {
            Iterator<T> it = listB.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (j1((TemplateImageItem) next)) {
                    break;
                }
            }
            templateImageItem = (TemplateImageItem) next;
            if (templateImageItem == null) {
                templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) listB);
            }
        } else {
            templateImageItem = (TemplateImageItem) CollectionsKt.getOrNull(listB, value.getSelectedPreviewPageIndex());
        }
        TemplateImageItem templateImageItem3 = templateImageItem;
        w53<ColorChoice> w53VarD = timePalette.d();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(w53VarD, 10));
        for (ColorChoice colorChoice : w53VarD) {
            arrayList.add(new TextColorOption(colorChoice.getId(), colorChoice.c()));
        }
        TimeStyleChoice timeStyleChoiceL2 = timePalette.l(templateTimeStateF.getTimeStyleId());
        gen genVar = gen.a;
        String timeColorStyleCurrent = value.getTimeColorStyleCurrent();
        String colorHex = templateTimeStateF.getColorHex();
        if (colorHex == null) {
            colorHex = templateTimeStateF.getFinalColorHex();
        }
        return genVar.c(templateImageItem3, z, timeColorStyleCurrent, arrayList, colorHex, timePalette.getForceTintColorHex(), timeStyleChoiceL2 != null ? timeStyleChoiceL2.getDefaultColorHex() : null);
    }

    public final void P0(@Nullable final String entryStyleId) {
        L2(new Function1() { // from class: com.oplus.aiunit.vision.ism
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateEditViewModel.Q0(entryStyleId, (TemplateUiState) obj);
            }
        });
    }

    public final String P1(int pickSource, String colorHex, String finalColorHex) {
        if (pickSource == 1) {
            return "AUTO";
        }
        if (pickSource == 3) {
            return "REVERSED";
        }
        if (finalColorHex != null) {
            colorHex = finalColorHex;
        }
        if (colorHex == null || StringsKt.isBlank(colorHex)) {
            return null;
        }
        return colorHex;
    }

    public final void Q1(@NotNull TemplateInstallConfig config) {
        final TemplateInstallConfig templateInstallConfig;
        Intrinsics.checkNotNullParameter(config, "config");
        this.paletteImageBootstrapSuppressed = true;
        Job job = this.paletteImageBootstrapJob;
        String strF = null;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.paletteStickerBootstrapJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        Job job3 = this.primaryTimePreviewResolveJob;
        if (job3 != null) {
            Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        this.pendingInitBaselineTasks = 0;
        qnm template = this._uiState.getValue().getTemplate();
        if (config.getPackageName() != null) {
            templateInstallConfig = config;
            strF = pum.f(pum.a, templateInstallConfig, template, null, 4, null);
        } else {
            templateInstallConfig = config;
        }
        this.restoredPackagedRootDir = strF;
        L2(new Function1() { // from class: com.oplus.aiunit.vision.ksm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateEditViewModel.R1(this.i, templateInstallConfig, (TemplateUiState) obj);
            }
        });
        z1(this._uiState.getValue().getImage().b());
        G1();
        this.pendingBaselineReset = false;
        hnp.d("TemplateEditViewModel", "restoreInstallConfig images=" + templateInstallConfig.getImage().size() + " textSlots=" + templateInstallConfig.getTextSlots().size() + " widgetSlots=" + templateInstallConfig.getWidgetSlots().size() + " frame=" + templateInstallConfig.getSelectedFrameId() + " stickers=" + templateInstallConfig.getStickerSnapshots().size() + " category=" + templateInstallConfig.getDataSourceCategoryId() + " hasChanged=" + this._hasConfigChanged.getValue());
        Y1();
    }

    public final void R0(@NotNull List<String> uris) {
        Intrinsics.checkNotNullParameter(uris, "uris");
        this.pendingPickedMediaUris.addAll(uris);
    }

    public final void S1() {
        boolean zBooleanValue = this._wristFreeScreenOn.getValue().booleanValue();
        boolean z = this.lastSyncedWristFreeScreenOn;
        if (zBooleanValue == z) {
            y1();
            return;
        }
        this._wristFreeScreenOn.setValue(Boolean.valueOf(z));
        y1();
        String str = this.wristFreeScreenOnWfUniqueId;
        if (str != null) {
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                enh.r(str, this.lastSyncedWristFreeScreenOn);
            }
        }
        this._wristFreeScreenOnSyncFail.postValue(Unit.INSTANCE);
        hnp.d("WfScreenOnSync", "rollbackWristFreeScreenOn from=" + zBooleanValue + " to=" + this.lastSyncedWristFreeScreenOn + " dirty=" + this._hasWristFreeScreenOnChanged.getValue());
    }

    @NotNull
    public final Set<String> T0() {
        return this.allocatedWidgetIds;
    }

    public final Map<String, String> T1() {
        hen timePalette;
        String string;
        TemplateUiState value = this._uiState.getValue();
        qnm template = value.getTemplate();
        if (template != null && (timePalette = template.getTimePalette()) != null) {
            List<TemplateImageItem> listB = jzm.a.b(value);
            if (listB.isEmpty()) {
                return MapsKt.emptyMap();
            }
            TemplateTimeState templateTimeStateF = value.getTimeRender().f();
            TimeStyleChoice timeStyleChoiceL = timePalette.l(templateTimeStateF.getTimeStyleId());
            int i = 0;
            boolean z = timeStyleChoiceL != null && timeStyleChoiceL.getSupportColor();
            w53<ColorChoice> w53VarD = timePalette.d();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(w53VarD, 10));
            for (ColorChoice colorChoice : w53VarD) {
                arrayList.add(new TextColorOption(colorChoice.getId(), colorChoice.c()));
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : listB) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                TemplateImageItem templateImageItem = (TemplateImageItem) obj;
                gen genVar = gen.a;
                String colorHex = templateTimeStateF.getColorHex();
                if (colorHex == null) {
                    colorHex = templateTimeStateF.getFinalColorHex();
                }
                String str = colorHex;
                String forceTintColorHex = timePalette.getForceTintColorHex();
                TimeStyleChoice timeStyleChoiceL2 = timePalette.l(templateTimeStateF.getTimeStyleId());
                String paintHex = genVar.c(templateImageItem, z, "AUTO", arrayList, str, forceTintColorHex, timeStyleChoiceL2 != null ? timeStyleChoiceL2.getDefaultColorHex() : null).getPaintHex();
                if (paintHex != null && (string = StringsKt.trim((CharSequence) paintHex).toString()) != null) {
                    String str2 = string.length() > 0 ? string : null;
                    if (str2 != null) {
                        linkedHashMap.put(r1n.b(i), str2);
                    }
                }
                i = i2;
            }
            return linkedHashMap;
        }
        return MapsKt.emptyMap();
    }

    public final TemplateFrameSelectionController U0() {
        return (TemplateFrameSelectionController) this.frameSelectionController.getValue();
    }

    /* JADX WARN: Path cross not found for [B:31:0x00bc, B:26:0x00b2], limit reached: 46 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0117 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0131 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00cc -> B:39:0x00ce). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0115 -> B:43:0x0118). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object U1(Continuation<? super Map<String, String>> continuation) {
        TemplateEditViewModel$sampleEyedropperHexByPreviewKey$1 templateEditViewModel$sampleEyedropperHexByPreviewKey$1;
        Iterable iterable;
        Iterator it;
        Context context;
        TemplateUiState templateUiState;
        List<TemplateImageItem> list;
        LinkedHashMap linkedHashMap;
        int i;
        int i2;
        if (continuation instanceof TemplateEditViewModel$sampleEyedropperHexByPreviewKey$1) {
            templateEditViewModel$sampleEyedropperHexByPreviewKey$1 = (TemplateEditViewModel$sampleEyedropperHexByPreviewKey$1) continuation;
            int i3 = templateEditViewModel$sampleEyedropperHexByPreviewKey$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                templateEditViewModel$sampleEyedropperHexByPreviewKey$1.label = i3 - Integer.MIN_VALUE;
            } else {
                templateEditViewModel$sampleEyedropperHexByPreviewKey$1 = new TemplateEditViewModel$sampleEyedropperHexByPreviewKey$1(this, continuation);
            }
        }
        Object objWithContext = templateEditViewModel$sampleEyedropperHexByPreviewKey$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = templateEditViewModel$sampleEyedropperHexByPreviewKey$1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            TemplateUiState value = this._uiState.getValue();
            List<TemplateImageItem> listB = jzm.a.b(value);
            if (listB.isEmpty()) {
                return MapsKt.emptyMap();
            }
            Context applicationContext = getApplication().getApplicationContext();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            List<TemplateImageItem> list2 = listB;
            iterable = list2;
            it = list2.iterator();
            context = applicationContext;
            templateUiState = value;
            list = listB;
            linkedHashMap = linkedHashMap2;
            i = 0;
            i2 = 0;
            if (it.hasNext()) {
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = templateEditViewModel$sampleEyedropperHexByPreviewKey$1.I$2;
            int i5 = templateEditViewModel$sampleEyedropperHexByPreviewKey$1.I$1;
            i2 = templateEditViewModel$sampleEyedropperHexByPreviewKey$1.I$0;
            it = (Iterator) templateEditViewModel$sampleEyedropperHexByPreviewKey$1.L$5;
            iterable = (Iterable) templateEditViewModel$sampleEyedropperHexByPreviewKey$1.L$4;
            linkedHashMap = (LinkedHashMap) templateEditViewModel$sampleEyedropperHexByPreviewKey$1.L$3;
            context = (Context) templateEditViewModel$sampleEyedropperHexByPreviewKey$1.L$2;
            list = (List) templateEditViewModel$sampleEyedropperHexByPreviewKey$1.L$1;
            templateUiState = (TemplateUiState) templateEditViewModel$sampleEyedropperHexByPreviewKey$1.L$0;
            ResultKt.throwOnFailure(objWithContext);
            boolean z = true;
            Integer num = (Integer) objWithContext;
            if (num != null) {
                linkedHashMap.put(r1n.b(i), otm.a.a(num.intValue()));
            }
            i = i5;
            if (it.hasNext()) {
                Object next = it.next();
                i5 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                TemplateImageItem templateImageItem = (TemplateImageItem) next;
                Bitmap origin = templateImageItem.getOrigin();
                if (origin != null) {
                    if (origin.isRecycled()) {
                        origin = null;
                    }
                    if (origin == null) {
                    }
                    CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                    TemplateEditViewModel$sampleEyedropperHexByPreviewKey$2$picked$1 templateEditViewModel$sampleEyedropperHexByPreviewKey$2$picked$1 = new TemplateEditViewModel$sampleEyedropperHexByPreviewKey$2$picked$1(origin, context, null);
                    templateEditViewModel$sampleEyedropperHexByPreviewKey$1.L$0 = SpillingKt.nullOutSpilledVariable(templateUiState);
                    templateEditViewModel$sampleEyedropperHexByPreviewKey$1.L$1 = SpillingKt.nullOutSpilledVariable(list);
                    templateEditViewModel$sampleEyedropperHexByPreviewKey$1.L$2 = context;
                    templateEditViewModel$sampleEyedropperHexByPreviewKey$1.L$3 = linkedHashMap;
                    templateEditViewModel$sampleEyedropperHexByPreviewKey$1.L$4 = SpillingKt.nullOutSpilledVariable(iterable);
                    templateEditViewModel$sampleEyedropperHexByPreviewKey$1.L$5 = it;
                    templateEditViewModel$sampleEyedropperHexByPreviewKey$1.L$6 = SpillingKt.nullOutSpilledVariable(next);
                    templateEditViewModel$sampleEyedropperHexByPreviewKey$1.L$7 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                    templateEditViewModel$sampleEyedropperHexByPreviewKey$1.L$8 = SpillingKt.nullOutSpilledVariable(origin);
                    templateEditViewModel$sampleEyedropperHexByPreviewKey$1.I$0 = i2;
                    templateEditViewModel$sampleEyedropperHexByPreviewKey$1.I$1 = i5;
                    templateEditViewModel$sampleEyedropperHexByPreviewKey$1.I$2 = i;
                    templateEditViewModel$sampleEyedropperHexByPreviewKey$1.I$3 = 0;
                    z = true;
                    templateEditViewModel$sampleEyedropperHexByPreviewKey$1.label = 1;
                    objWithContext = BuildersKt.withContext(coroutineDispatcher, templateEditViewModel$sampleEyedropperHexByPreviewKey$2$picked$1, templateEditViewModel$sampleEyedropperHexByPreviewKey$1);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Integer num2 = (Integer) objWithContext;
                    if (num2 != null) {
                    }
                    i = i5;
                    if (it.hasNext()) {
                        return linkedHashMap;
                    }
                }
                origin = templateImageItem.getDofBitmap();
                if (origin == null || origin.isRecycled()) {
                    origin = null;
                }
                if (origin == null) {
                    z = true;
                    i = i5;
                    if (it.hasNext()) {
                    }
                }
                CoroutineDispatcher coroutineDispatcher2 = Dispatchers.getDefault();
                TemplateEditViewModel$sampleEyedropperHexByPreviewKey$2$picked$1 templateEditViewModel$sampleEyedropperHexByPreviewKey$2$picked$12 = new TemplateEditViewModel$sampleEyedropperHexByPreviewKey$2$picked$1(origin, context, null);
                templateEditViewModel$sampleEyedropperHexByPreviewKey$1.L$0 = SpillingKt.nullOutSpilledVariable(templateUiState);
                templateEditViewModel$sampleEyedropperHexByPreviewKey$1.L$1 = SpillingKt.nullOutSpilledVariable(list);
                templateEditViewModel$sampleEyedropperHexByPreviewKey$1.L$2 = context;
                templateEditViewModel$sampleEyedropperHexByPreviewKey$1.L$3 = linkedHashMap;
                templateEditViewModel$sampleEyedropperHexByPreviewKey$1.L$4 = SpillingKt.nullOutSpilledVariable(iterable);
                templateEditViewModel$sampleEyedropperHexByPreviewKey$1.L$5 = it;
                templateEditViewModel$sampleEyedropperHexByPreviewKey$1.L$6 = SpillingKt.nullOutSpilledVariable(next);
                templateEditViewModel$sampleEyedropperHexByPreviewKey$1.L$7 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                templateEditViewModel$sampleEyedropperHexByPreviewKey$1.L$8 = SpillingKt.nullOutSpilledVariable(origin);
                templateEditViewModel$sampleEyedropperHexByPreviewKey$1.I$0 = i2;
                templateEditViewModel$sampleEyedropperHexByPreviewKey$1.I$1 = i5;
                templateEditViewModel$sampleEyedropperHexByPreviewKey$1.I$2 = i;
                templateEditViewModel$sampleEyedropperHexByPreviewKey$1.I$3 = 0;
                z = true;
                templateEditViewModel$sampleEyedropperHexByPreviewKey$1.label = 1;
                objWithContext = BuildersKt.withContext(coroutineDispatcher2, templateEditViewModel$sampleEyedropperHexByPreviewKey$2$picked$12, templateEditViewModel$sampleEyedropperHexByPreviewKey$1);
                if (objWithContext == coroutine_suspended) {
                }
                Integer num22 = (Integer) objWithContext;
                if (num22 != null) {
                }
                i = i5;
                if (it.hasNext()) {
                }
            }
        }
    }

    @NotNull
    public final StateFlow<Boolean> V0() {
        return this.hasConfigChanged;
    }

    public final Map<String, String> V1() {
        hen timePalette;
        String string;
        TemplateUiState value = this._uiState.getValue();
        qnm template = value.getTemplate();
        if (template != null && (timePalette = template.getTimePalette()) != null) {
            List<TemplateImageItem> listB = jzm.a.b(value);
            if (listB.isEmpty()) {
                return MapsKt.emptyMap();
            }
            TemplateTimeState templateTimeStateF = value.getTimeRender().f();
            TimeStyleChoice timeStyleChoiceL = timePalette.l(templateTimeStateF.getTimeStyleId());
            int i = 0;
            boolean z = timeStyleChoiceL != null && timeStyleChoiceL.getSupportColor();
            w53<ColorChoice> w53VarD = timePalette.d();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(w53VarD, 10));
            for (ColorChoice colorChoice : w53VarD) {
                arrayList.add(new TextColorOption(colorChoice.getId(), colorChoice.c()));
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : listB) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                TemplateImageItem templateImageItem = (TemplateImageItem) obj;
                gen genVar = gen.a;
                String colorHex = templateTimeStateF.getColorHex();
                if (colorHex == null) {
                    colorHex = templateTimeStateF.getFinalColorHex();
                }
                String str = colorHex;
                String forceTintColorHex = timePalette.getForceTintColorHex();
                TimeStyleChoice timeStyleChoiceL2 = timePalette.l(templateTimeStateF.getTimeStyleId());
                String paintHex = genVar.c(templateImageItem, z, "REVERSED", arrayList, str, forceTintColorHex, timeStyleChoiceL2 != null ? timeStyleChoiceL2.getDefaultColorHex() : null).getPaintHex();
                if (paintHex != null && (string = StringsKt.trim((CharSequence) paintHex).toString()) != null) {
                    String str2 = string.length() > 0 ? string : null;
                    if (str2 != null) {
                        linkedHashMap.put(r1n.b(i), str2);
                    }
                }
                i = i2;
            }
            return linkedHashMap;
        }
        return MapsKt.emptyMap();
    }

    @NotNull
    public final StateFlow<Boolean> W0() {
        return this.hasWristFreeScreenOnChanged;
    }

    public final void W1(qnm template) {
        Job job = this.paletteImageBootstrapJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.paletteImageBootstrapJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new TemplateEditViewModel$schedulePaletteImageBootstrap$1(this, template, null), 3, null);
    }

    @Nullable
    /* renamed from: X0, reason: from getter */
    public final String get_initialApplyFingerprint() {
        return this._initialApplyFingerprint;
    }

    public final void X1(qnm template) {
        Job job = this.paletteStickerBootstrapJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        StickerElement stickerElementE = template.getConfig().e();
        List<StickerContentItem> content = stickerElementE != null ? stickerElementE.getContent() : null;
        if (content == null) {
            content = CollectionsKt.emptyList();
        }
        if (content.isEmpty()) {
            return;
        }
        this.paletteStickerBootstrapJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new TemplateEditViewModel$schedulePaletteStickerBootstrap$1(this, template, content, null), 3, null);
    }

    @NotNull
    public final ArrayDeque<String> Y0() {
        return this.pendingPickedMediaUris;
    }

    public final void Y1() {
        Job job = this.primaryTimePreviewResolveJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.primaryTimePreviewResolveJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new TemplateEditViewModel$schedulePrimaryTimePreviewResolve$1(this, null), 3, null);
    }

    @NotNull
    public final SharedFlow<Integer> Z0() {
        return this.previewFocusRequests;
    }

    public final void Z1(@NotNull final String slotId) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        L2(new Function1() { // from class: com.oplus.aiunit.vision.dsm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateEditViewModel.a2(slotId, (TemplateUiState) obj);
            }
        });
        E1(slotId);
    }

    @NotNull
    public final StateFlow<List<TemplatePreviewFrame>> a1() {
        return this.previewFrames;
    }

    @NotNull
    public final SharedFlow<Unit> b1() {
        return this.previewLiveTintClear;
    }

    public final void b2(@Nullable final String categoryId) {
        L2(new Function1() { // from class: com.oplus.aiunit.vision.gsm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateEditViewModel.c2(categoryId, this, (TemplateUiState) obj);
            }
        });
        u1(this, null, 1, null);
    }

    @Nullable
    public final qnm c1() {
        return this._uiState.getValue().getTemplate();
    }

    @NotNull
    public final SharedFlow<TextPreviewLiveTint> d1() {
        return this.textPreviewLiveTint;
    }

    public final void d2(@NotNull List<TemplateImageItem> items, boolean recomputeSmartTime) {
        Intrinsics.checkNotNullParameter(items, "items");
        z1(items);
        qnm template = this._uiState.getValue().getTemplate();
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a imagePalette = template != null ? template.getImagePalette() : null;
        qnm template2 = this._uiState.getValue().getTemplate();
        com assetLoader = template2 != null ? template2.getAssetLoader() : null;
        final List<TemplateImageItem> listE = (imagePalette == null || assetLoader == null) ? items : qtm.a.e(imagePalette, assetLoader, items);
        hnp.d("TemplateEditViewModel", "setImageContents count=" + listE.size() + " summary=" + CollectionsKt.joinToString$default(listE, ";", null, null, 0, null, new Function1() { // from class: com.oplus.aiunit.vision.ysm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateEditViewModel.f2((TemplateImageItem) obj);
            }
        }, 30, null));
        L2(new Function1() { // from class: com.oplus.aiunit.vision.zsm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateEditViewModel.g2(this.i, listE, (TemplateUiState) obj);
            }
        });
        if (this.pendingBaselineReset && !items.isEmpty() && this.pendingInitBaselineTasks == 0) {
            this.pendingBaselineReset = false;
            G1();
        }
        if (recomputeSmartTime) {
            u1(this, null, 1, null);
        }
    }

    @NotNull
    public final SharedFlow<Integer> e1() {
        return this.timePreviewLiveTintArgb;
    }

    @NotNull
    public final StateFlow<Boolean> f1() {
        return this.transferring;
    }

    @NotNull
    public final StateFlow<TemplateUiState> g1() {
        return this.uiState;
    }

    @NotNull
    public final StateFlow<Boolean> h1() {
        return this.wristFreeScreenOn;
    }

    public final void h2(final int index) {
        if (index < 0) {
            return;
        }
        this.selectedPreviewPageIndex = index;
        L2(new Function1() { // from class: com.oplus.aiunit.vision.jsm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateEditViewModel.i2(index, this, (TemplateUiState) obj);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i0(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        TemplateEditViewModel$applyEyedropperTextColorsForVisibleImages$1 templateEditViewModel$applyEyedropperTextColorsForVisibleImages$1;
        if (continuation instanceof TemplateEditViewModel$applyEyedropperTextColorsForVisibleImages$1) {
            templateEditViewModel$applyEyedropperTextColorsForVisibleImages$1 = (TemplateEditViewModel$applyEyedropperTextColorsForVisibleImages$1) continuation;
            int i = templateEditViewModel$applyEyedropperTextColorsForVisibleImages$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateEditViewModel$applyEyedropperTextColorsForVisibleImages$1.label = i - Integer.MIN_VALUE;
            } else {
                templateEditViewModel$applyEyedropperTextColorsForVisibleImages$1 = new TemplateEditViewModel$applyEyedropperTextColorsForVisibleImages$1(this, continuation);
            }
        }
        Object objU1 = templateEditViewModel$applyEyedropperTextColorsForVisibleImages$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateEditViewModel$applyEyedropperTextColorsForVisibleImages$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objU1);
            if (StringsKt.isBlank(str)) {
                return Unit.INSTANCE;
            }
            templateEditViewModel$applyEyedropperTextColorsForVisibleImages$1.L$0 = str;
            templateEditViewModel$applyEyedropperTextColorsForVisibleImages$1.label = 1;
            objU1 = U1(templateEditViewModel$applyEyedropperTextColorsForVisibleImages$1);
            if (objU1 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) templateEditViewModel$applyEyedropperTextColorsForVisibleImages$1.L$0;
            ResultKt.throwOnFailure(objU1);
        }
        Map<String, String> map = (Map) objU1;
        if (map.isEmpty()) {
            return Unit.INSTANCE;
        }
        q2(str, map, 1);
        return Unit.INSTANCE;
    }

    @NotNull
    public final OLiveData<Unit> i1() {
        return this.wristFreeScreenOnSyncFail;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j0(Map<String, String> map, int i, Continuation<? super Unit> continuation) {
        TemplateEditViewModel$applyEyedropperTimeColorsForVisibleImages$2 templateEditViewModel$applyEyedropperTimeColorsForVisibleImages$2;
        TemplateEditViewModel templateEditViewModel;
        Map<String, String> map2;
        if (continuation instanceof TemplateEditViewModel$applyEyedropperTimeColorsForVisibleImages$2) {
            templateEditViewModel$applyEyedropperTimeColorsForVisibleImages$2 = (TemplateEditViewModel$applyEyedropperTimeColorsForVisibleImages$2) continuation;
            int i2 = templateEditViewModel$applyEyedropperTimeColorsForVisibleImages$2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                templateEditViewModel$applyEyedropperTimeColorsForVisibleImages$2.label = i2 - Integer.MIN_VALUE;
            } else {
                templateEditViewModel$applyEyedropperTimeColorsForVisibleImages$2 = new TemplateEditViewModel$applyEyedropperTimeColorsForVisibleImages$2(this, continuation);
            }
        }
        Object objWithContext = templateEditViewModel$applyEyedropperTimeColorsForVisibleImages$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = templateEditViewModel$applyEyedropperTimeColorsForVisibleImages$2.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            TemplateUiState value = this._uiState.getValue();
            qnm template = value.getTemplate();
            if (template == null) {
                return Unit.INSTANCE;
            }
            List<TemplateImageItem> listB = jzm.a.b(value);
            if (listB.isEmpty() || map.isEmpty()) {
                return Unit.INSTANCE;
            }
            TemplateTimeState templateTimeStateF = value.getTimeRender().f();
            CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
            templateEditViewModel = this;
            TemplateEditViewModel$applyEyedropperTimeColorsForVisibleImages$resolvedByImageKey$1 templateEditViewModel$applyEyedropperTimeColorsForVisibleImages$resolvedByImageKey$1 = new TemplateEditViewModel$applyEyedropperTimeColorsForVisibleImages$resolvedByImageKey$1(listB, map, value, templateTimeStateF, templateEditViewModel, template, null);
            templateEditViewModel$applyEyedropperTimeColorsForVisibleImages$2.L$0 = map;
            templateEditViewModel$applyEyedropperTimeColorsForVisibleImages$2.L$1 = SpillingKt.nullOutSpilledVariable(value);
            templateEditViewModel$applyEyedropperTimeColorsForVisibleImages$2.L$2 = SpillingKt.nullOutSpilledVariable(template);
            templateEditViewModel$applyEyedropperTimeColorsForVisibleImages$2.L$3 = SpillingKt.nullOutSpilledVariable(listB);
            templateEditViewModel$applyEyedropperTimeColorsForVisibleImages$2.L$4 = SpillingKt.nullOutSpilledVariable(templateTimeStateF);
            templateEditViewModel$applyEyedropperTimeColorsForVisibleImages$2.I$0 = i;
            templateEditViewModel$applyEyedropperTimeColorsForVisibleImages$2.label = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcher, templateEditViewModel$applyEyedropperTimeColorsForVisibleImages$resolvedByImageKey$1, templateEditViewModel$applyEyedropperTimeColorsForVisibleImages$2);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            map2 = map;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = templateEditViewModel$applyEyedropperTimeColorsForVisibleImages$2.I$0;
            map2 = (Map) templateEditViewModel$applyEyedropperTimeColorsForVisibleImages$2.L$0;
            ResultKt.throwOnFailure(objWithContext);
            templateEditViewModel = this;
        }
        templateEditViewModel.D2(map2, (LinkedHashMap) objWithContext, i);
        return Unit.INSTANCE;
    }

    public final boolean j1(TemplateImageItem image) {
        Bitmap origin = image.getOrigin();
        if (origin != null && !origin.isRecycled()) {
            return true;
        }
        Bitmap dofBitmap = image.getDofBitmap();
        return (dofBitmap == null || dofBitmap.isRecycled()) ? false : true;
    }

    public final void j2(@Nullable final TemplateStickerLayer sticker) {
        List<StickerSnapshot> listB;
        hnp.d("TemplateEditViewModel", "setStickerContents -> " + ((sticker == null || (listB = sticker.b()) == null) ? null : Integer.valueOf(listB.size())));
        L2(new Function1() { // from class: com.oplus.aiunit.vision.osm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateEditViewModel.k2(sticker, (TemplateUiState) obj);
            }
        });
    }

    @Nullable
    public final Object k0(@NotNull Continuation<? super Unit> continuation) {
        Object objL0;
        Map<String, String> mapT1 = T1();
        return (!mapT1.isEmpty() && (objL0 = l0(this, mapT1, 0, continuation, 2, null)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objL0 : Unit.INSTANCE;
    }

    public final boolean k1() {
        TemplateUiState value = this._uiState.getValue();
        String strJ0 = J0(value);
        if (strJ0 == null) {
            return false;
        }
        return value.t().containsKey(strJ0);
    }

    public final void l1() {
        this.batchImportIndex++;
    }

    public final void l2(@NotNull final String current) {
        Intrinsics.checkNotNullParameter(current, "current");
        if (StringsKt.isBlank(current)) {
            return;
        }
        L2(new Function1() { // from class: com.oplus.aiunit.vision.tsm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateEditViewModel.m2(current, (TemplateUiState) obj);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m0(@NotNull Continuation<? super Unit> continuation) {
        TemplateEditViewModel$applyEyedropperToolColorsIfSelected$1 templateEditViewModel$applyEyedropperToolColorsIfSelected$1;
        TemplateUiState value;
        int i;
        TemplateEditViewModel templateEditViewModel;
        Set set;
        TemplateUiState templateUiState;
        Set set2;
        Map<String, String> map;
        if (continuation instanceof TemplateEditViewModel$applyEyedropperToolColorsIfSelected$1) {
            templateEditViewModel$applyEyedropperToolColorsIfSelected$1 = (TemplateEditViewModel$applyEyedropperToolColorsIfSelected$1) continuation;
            int i2 = templateEditViewModel$applyEyedropperToolColorsIfSelected$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                templateEditViewModel$applyEyedropperToolColorsIfSelected$1.label = i2 - Integer.MIN_VALUE;
            } else {
                templateEditViewModel$applyEyedropperToolColorsIfSelected$1 = new TemplateEditViewModel$applyEyedropperToolColorsIfSelected$1(this, continuation);
            }
        }
        TemplateEditViewModel$applyEyedropperToolColorsIfSelected$1 templateEditViewModel$applyEyedropperToolColorsIfSelected$12 = templateEditViewModel$applyEyedropperToolColorsIfSelected$1;
        Object objU1 = templateEditViewModel$applyEyedropperToolColorsIfSelected$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = templateEditViewModel$applyEyedropperToolColorsIfSelected$12.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objU1);
            value = this._uiState.getValue();
            i = value.getTimeColorPickSource() == 1 ? 1 : 0;
            Map<String, Integer> mapM = value.m();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Integer> entry : mapM.entrySet()) {
                if (entry.getValue().intValue() == 1) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Set setKeySet = linkedHashMap.keySet();
            if (i == 0 && setKeySet.isEmpty()) {
                return Unit.INSTANCE;
            }
            if (i != 0) {
                Map<String, String> mapT1 = T1();
                if (!mapT1.isEmpty()) {
                    templateEditViewModel$applyEyedropperToolColorsIfSelected$12.L$0 = SpillingKt.nullOutSpilledVariable(value);
                    templateEditViewModel$applyEyedropperToolColorsIfSelected$12.L$1 = setKeySet;
                    templateEditViewModel$applyEyedropperToolColorsIfSelected$12.L$2 = SpillingKt.nullOutSpilledVariable(mapT1);
                    templateEditViewModel$applyEyedropperToolColorsIfSelected$12.I$0 = i;
                    templateEditViewModel$applyEyedropperToolColorsIfSelected$12.label = 1;
                    templateEditViewModel = this;
                    if (l0(templateEditViewModel, mapT1, 0, templateEditViewModel$applyEyedropperToolColorsIfSelected$12, 2, null) != coroutine_suspended) {
                        templateUiState = value;
                        set = setKeySet;
                    }
                    return coroutine_suspended;
                }
            }
            templateEditViewModel = this;
            set = setKeySet;
            if (!set.isEmpty()) {
                return Unit.INSTANCE;
            }
            templateEditViewModel$applyEyedropperToolColorsIfSelected$12.L$0 = SpillingKt.nullOutSpilledVariable(value);
            templateEditViewModel$applyEyedropperToolColorsIfSelected$12.L$1 = set;
            templateEditViewModel$applyEyedropperToolColorsIfSelected$12.L$2 = null;
            templateEditViewModel$applyEyedropperToolColorsIfSelected$12.I$0 = i;
            templateEditViewModel$applyEyedropperToolColorsIfSelected$12.label = 2;
            objU1 = templateEditViewModel.U1(templateEditViewModel$applyEyedropperToolColorsIfSelected$12);
            if (objU1 != coroutine_suspended) {
                set2 = set;
                map = (Map) objU1;
                if (!map.isEmpty()) {
                }
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            set2 = (Set) templateEditViewModel$applyEyedropperToolColorsIfSelected$12.L$1;
            ResultKt.throwOnFailure(objU1);
            templateEditViewModel = this;
            map = (Map) objU1;
            if (!map.isEmpty()) {
                return Unit.INSTANCE;
            }
            Iterator it = set2.iterator();
            while (it.hasNext()) {
                templateEditViewModel.q2((String) it.next(), map, 1);
            }
            return Unit.INSTANCE;
        }
        int i4 = templateEditViewModel$applyEyedropperToolColorsIfSelected$12.I$0;
        set = (Set) templateEditViewModel$applyEyedropperToolColorsIfSelected$12.L$1;
        templateUiState = (TemplateUiState) templateEditViewModel$applyEyedropperToolColorsIfSelected$12.L$0;
        ResultKt.throwOnFailure(objU1);
        i = i4;
        templateEditViewModel = this;
        value = templateUiState;
        if (!set.isEmpty()) {
        }
    }

    public final void m1() {
        this.lastSyncedWristFreeScreenOn = this._wristFreeScreenOn.getValue().booleanValue();
        y1();
        String str = this.wristFreeScreenOnWfUniqueId;
        if (str != null) {
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                enh.q(str, this.lastSyncedWristFreeScreenOn);
                enh.r(str, this.lastSyncedWristFreeScreenOn);
            }
        }
        hnp.d("WfScreenOnSync", "markWristFreeScreenOnSynced isOn=" + this.lastSyncedWristFreeScreenOn + " dirty=" + this._hasWristFreeScreenOnChanged.getValue());
    }

    @Nullable
    public final Object n0(@NotNull Context context, @NotNull TemplateFrameItem templateFrameItem, int i, int i2, @Nullable String str, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        Object objD = U0().d(context, templateFrameItem, i, i2, str, continuation);
        return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<TemplateImageItem> n1(List<TemplateImageItem> currentItems, List<SmartTimeImageUpdate> imageUpdates) {
        if (!imageUpdates.isEmpty()) {
            List<TemplateImageItem> list = currentItems;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            boolean z = false;
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                TemplateImageItem templateImageItem = (TemplateImageItem) obj;
                arrayList.add(TuplesKt.to(r1n.a(templateImageItem, i), templateImageItem));
                i = i2;
            }
            Map map = MapsKt.toMap(arrayList);
            ArrayList<SmartTimeImageUpdate> arrayList2 = new ArrayList();
            for (Object obj2 : imageUpdates) {
                SmartTimeImageUpdate smartTimeImageUpdate = (SmartTimeImageUpdate) obj2;
                TemplateImageItem item = (TemplateImageItem) map.get(smartTimeImageUpdate.getImageKey());
                if (item == null) {
                    item = smartTimeImageUpdate.getItem();
                }
                if (!item.isVideoSlot()) {
                    arrayList2.add(obj2);
                }
            }
            if (!arrayList2.isEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList2, 10)), 16));
                for (SmartTimeImageUpdate smartTimeImageUpdate2 : arrayList2) {
                    Pair pair = TuplesKt.to(smartTimeImageUpdate2.getImageKey(), smartTimeImageUpdate2.getItem());
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it = arrayList2.iterator();
                while (true) {
                    Pair pair2 = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    SmartTimeImageUpdate smartTimeImageUpdate3 = (SmartTimeImageUpdate) it.next();
                    String widgetId = smartTimeImageUpdate3.getItem().getWidgetId();
                    if (widgetId != null) {
                        if (StringsKt.isBlank(widgetId)) {
                            widgetId = null;
                        }
                        if (widgetId != null) {
                            pair2 = TuplesKt.to(widgetId, smartTimeImageUpdate3.getItem());
                        }
                    }
                    if (pair2 != null) {
                        arrayList3.add(pair2);
                    }
                }
                Map map2 = MapsKt.toMap(arrayList3);
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                int i3 = 0;
                for (Object obj3 : list) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    TemplateImageItem templateImageItem2 = (TemplateImageItem) obj3;
                    TemplateImageItem templateImageItem3 = (TemplateImageItem) linkedHashMap.get(r1n.a(templateImageItem2, i3));
                    if (templateImageItem3 == null) {
                        String widgetId2 = templateImageItem2.getWidgetId();
                        if (widgetId2 == null) {
                            templateImageItem3 = null;
                        } else {
                            if (StringsKt.isBlank(widgetId2)) {
                                widgetId2 = null;
                            }
                            if (widgetId2 != null) {
                                templateImageItem3 = (TemplateImageItem) map2.get(widgetId2);
                            }
                        }
                    }
                    if (templateImageItem3 != null && !Intrinsics.areEqual(templateImageItem3, templateImageItem2)) {
                        z = true;
                        templateImageItem2 = templateImageItem3;
                    }
                    arrayList4.add(templateImageItem2);
                    i3 = i4;
                }
                if (z) {
                    return arrayList4;
                }
            }
        }
        return currentItems;
    }

    public final void n2(@Nullable final String slotId, @Nullable final String text, @Nullable final String colorHex, @Nullable final String fontFamily, @Nullable final String fontId, @Nullable final Integer fontWeight, @Nullable final Float textSize, @Nullable final Float rectX, @Nullable final Float rectY, @Nullable final Float rectW, @Nullable final Float rectH) {
        L2(new Function1() { // from class: com.oplus.aiunit.vision.msm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateEditViewModel.p2(this.i, slotId, text, colorHex, fontFamily, fontId, fontWeight, textSize, rectX, rectY, rectW, rectH, (TemplateUiState) obj);
            }
        });
    }

    @Nullable
    public final Object o0(@NotNull Continuation<? super Unit> continuation) {
        Object objJ0;
        Map<String, String> mapV1 = V1();
        return (!mapV1.isEmpty() && (objJ0 = j0(mapV1, 3, continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objJ0 : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<TemplateTimeRenderItem> o1(TemplateUiState current, List<TemplateTimeRenderItem> matchedItems, TemplateTimeState preservedPrimary) {
        TemplateTimeRenderItem templateTimeRenderItem;
        List<TemplateImageItem> listB = jzm.a.b(current);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = matchedItems.iterator();
        while (true) {
            String str = null;
            if (!it.hasNext()) {
                break;
            }
            String imageKey = ((TemplateTimeRenderItem) it.next()).getImageKey();
            if (imageKey != null && !StringsKt.isBlank(imageKey)) {
                str = imageKey;
            }
            if (str != null) {
                arrayList.add(str);
            }
        }
        Set set = CollectionsKt.toSet(arrayList);
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        for (Object obj : listB) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TemplateImageItem templateImageItem = (TemplateImageItem) obj;
            if (templateImageItem.isVideoSlot()) {
                String strA = r1n.a(templateImageItem, i);
                if (!set.contains(strA)) {
                    TemplateTimeState templateTimeStateG = current.getTimeRender().g(strA);
                    if (templateTimeStateG == null) {
                        templateTimeStateG = preservedPrimary;
                    }
                    templateTimeRenderItem = new TemplateTimeRenderItem(strA, templateTimeStateG.getTimeStyleId(), templateTimeStateG);
                }
            } else {
                templateTimeRenderItem = null;
            }
            if (templateTimeRenderItem != null) {
                arrayList2.add(templateTimeRenderItem);
            }
            i = i2;
        }
        List listPlus = CollectionsKt.plus((Collection) matchedItems, (Iterable) arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listPlus) {
            String imageKey2 = ((TemplateTimeRenderItem) obj2).getImageKey();
            if (!(imageKey2 == null || StringsKt.isBlank(imageKey2))) {
                arrayList3.add(obj2);
            }
        }
        String entryStyleId = current.getTimeRender().getEntryStyleId();
        String str2 = (entryStyleId == null || StringsKt.isBlank(entryStyleId)) ? null : entryStyleId;
        return !arrayList3.isEmpty() ? (current.getTimeRender().getMode() != TimeRenderMode.SMART || str2 == null) ? arrayList3 : CollectionsKt.plus((Collection) CollectionsKt.listOf(new TemplateTimeRenderItem(null, str2, new TemplateTimeState(str2, preservedPrimary.getFontId(), preservedPrimary.getFontWeightId(), preservedPrimary.getColorHex(), preservedPrimary.getColorShade(), preservedPrimary.getFinalColorHex(), null, null, null, null, null, null, null, null, null, null, null, null, 262080, null))), (Iterable) arrayList3) : CollectionsKt.listOf(new TemplateTimeRenderItem(null, preservedPrimary.getTimeStyleId(), preservedPrimary));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p0(@NotNull TemplateImageItem templateImageItem, int i, @Nullable String str, @NotNull Continuation<? super Unit> continuation) {
        TemplateEditViewModel$applySmartLayoutTimeStyleForNewImage$1 templateEditViewModel$applySmartLayoutTimeStyleForNewImage$1;
        qnm template;
        final String str2;
        final String str3;
        if (continuation instanceof TemplateEditViewModel$applySmartLayoutTimeStyleForNewImage$1) {
            templateEditViewModel$applySmartLayoutTimeStyleForNewImage$1 = (TemplateEditViewModel$applySmartLayoutTimeStyleForNewImage$1) continuation;
            int i2 = templateEditViewModel$applySmartLayoutTimeStyleForNewImage$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                templateEditViewModel$applySmartLayoutTimeStyleForNewImage$1.label = i2 - Integer.MIN_VALUE;
            } else {
                templateEditViewModel$applySmartLayoutTimeStyleForNewImage$1 = new TemplateEditViewModel$applySmartLayoutTimeStyleForNewImage$1(this, continuation);
            }
        }
        TemplateEditViewModel$applySmartLayoutTimeStyleForNewImage$1 templateEditViewModel$applySmartLayoutTimeStyleForNewImage$12 = templateEditViewModel$applySmartLayoutTimeStyleForNewImage$1;
        Object objWithContext = templateEditViewModel$applySmartLayoutTimeStyleForNewImage$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = templateEditViewModel$applySmartLayoutTimeStyleForNewImage$12.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            if (this._uiState.getValue().getTimeRender().getMode() == TimeRenderMode.SMART && str != null && (template = this._uiState.getValue().getTemplate()) != null) {
                String strA = r1n.a(templateImageItem, i);
                TemplateTimeState templateTimeStateF = this._uiState.getValue().getTimeRender().f();
                str2 = str;
                TemplateTimeState templateTimeStateB = d3n.b(templateTimeStateF, str2, null, null, null, template.getTimePalette(), 14, null);
                CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                TemplateEditViewModel$applySmartLayoutTimeStyleForNewImage$resolved$1 templateEditViewModel$applySmartLayoutTimeStyleForNewImage$resolved$1 = new TemplateEditViewModel$applySmartLayoutTimeStyleForNewImage$resolved$1(this, template, templateTimeStateB, null);
                templateEditViewModel$applySmartLayoutTimeStyleForNewImage$12.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                templateEditViewModel$applySmartLayoutTimeStyleForNewImage$12.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                templateEditViewModel$applySmartLayoutTimeStyleForNewImage$12.L$2 = str2;
                templateEditViewModel$applySmartLayoutTimeStyleForNewImage$12.L$3 = SpillingKt.nullOutSpilledVariable(template);
                templateEditViewModel$applySmartLayoutTimeStyleForNewImage$12.L$4 = strA;
                templateEditViewModel$applySmartLayoutTimeStyleForNewImage$12.L$5 = SpillingKt.nullOutSpilledVariable(templateTimeStateF);
                templateEditViewModel$applySmartLayoutTimeStyleForNewImage$12.L$6 = SpillingKt.nullOutSpilledVariable(templateTimeStateB);
                templateEditViewModel$applySmartLayoutTimeStyleForNewImage$12.I$0 = i;
                templateEditViewModel$applySmartLayoutTimeStyleForNewImage$12.label = 1;
                objWithContext = BuildersKt.withContext(coroutineDispatcher, templateEditViewModel$applySmartLayoutTimeStyleForNewImage$resolved$1, templateEditViewModel$applySmartLayoutTimeStyleForNewImage$12);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str3 = strA;
            }
            return Unit.INSTANCE;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str3 = (String) templateEditViewModel$applySmartLayoutTimeStyleForNewImage$12.L$4;
        str2 = (String) templateEditViewModel$applySmartLayoutTimeStyleForNewImage$12.L$2;
        ResultKt.throwOnFailure(objWithContext);
        final TemplateTimeState templateTimeState = (TemplateTimeState) objWithContext;
        if (templateTimeState == null) {
            return Unit.INSTANCE;
        }
        L2(new Function1() { // from class: com.oplus.aiunit.vision.xsm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateEditViewModel.q0(str3, str2, templateTimeState, (TemplateUiState) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public final String p1(String hex) {
        return hex == null ? "#000000" : hex;
    }

    public final void q1(String tag) {
        int i = this.pendingInitBaselineTasks;
        if (i <= 0) {
            return;
        }
        int i2 = i - 1;
        this.pendingInitBaselineTasks = i2;
        hnp.a("TemplateEditViewModel", "initBaseline completed tag=" + tag + " remaining=" + i2);
        if (this.pendingInitBaselineTasks == 0) {
            G1();
        }
    }

    public final void q2(@NotNull final String slotId, @NotNull final Map<String, String> colorHexByImageKey, final int pickSource) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        Intrinsics.checkNotNullParameter(colorHexByImageKey, "colorHexByImageKey");
        if (StringsKt.isBlank(slotId) || colorHexByImageKey.isEmpty()) {
            return;
        }
        L2(new Function1() { // from class: com.oplus.aiunit.vision.btm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateEditViewModel.r2(colorHexByImageKey, this, slotId, pickSource, (TemplateUiState) obj);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d2 A[PHI: r9
  0x00d2: PHI (r9v5 java.lang.String) = (r9v1 java.lang.String), (r9v8 java.lang.String) binds: [B:50:0x00dc, B:44:0x00cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r0(@NotNull List<TemplateImageItem> list, @Nullable String str, @NotNull Continuation<? super Unit> continuation) {
        TemplateEditViewModel$applySmartTimeStyleForVideos$1 templateEditViewModel$applySmartTimeStyleForVideos$1;
        qnm template;
        hen timePalette;
        String str2;
        final TemplateTimeState templateTimeState;
        final List list2;
        if (continuation instanceof TemplateEditViewModel$applySmartTimeStyleForVideos$1) {
            templateEditViewModel$applySmartTimeStyleForVideos$1 = (TemplateEditViewModel$applySmartTimeStyleForVideos$1) continuation;
            int i = templateEditViewModel$applySmartTimeStyleForVideos$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateEditViewModel$applySmartTimeStyleForVideos$1.label = i - Integer.MIN_VALUE;
            } else {
                templateEditViewModel$applySmartTimeStyleForVideos$1 = new TemplateEditViewModel$applySmartTimeStyleForVideos$1(this, continuation);
            }
        }
        Object objA = templateEditViewModel$applySmartTimeStyleForVideos$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateEditViewModel$applySmartTimeStyleForVideos$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            TemplateUiState value = this._uiState.getValue();
            if (value.getTimeRender().getMode() == TimeRenderMode.SMART && (template = value.getTemplate()) != null && (timePalette = template.getTimePalette()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    TemplateImageItem templateImageItem = (TemplateImageItem) obj;
                    if (templateImageItem.isVideoSlot() && DefaultSmartTimeStyleMatcher.INSTANCE.a(templateImageItem)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    hnp.d("TemplateEditViewModel", "applySmartTimeStyleForVideos skip: no video with readable cover");
                    return Unit.INSTANCE;
                }
                if (str == null) {
                    str2 = this.cachedAdaptWorkspaceRoot;
                    String str3 = (str2 == null || StringsKt.isBlank(str2)) ? null : str2;
                    if (str3 == null || StringsKt.isBlank(str3)) {
                        hnp.g("TemplateEditViewModel", "applySmartTimeStyleForVideos skip blank editableWorkspaceRoot");
                        return Unit.INSTANCE;
                    }
                    TemplateTimeState templateTimeStateJ1 = J1(value, timePalette);
                    List list3 = CollectionsKt.toList(timePalette.g());
                    String strJ = template.j();
                    Integer numBoxInt = Boxing.boxInt(((TemplateImageItem) CollectionsKt.first((List) arrayList)).getWidthPx());
                    if (numBoxInt.intValue() <= 0) {
                        numBoxInt = null;
                    }
                    int iIntValue = numBoxInt != null ? numBoxInt.intValue() : TemplateImageItem.DEFAULT_WIDTH;
                    Integer numBoxInt2 = Boxing.boxInt(((TemplateImageItem) CollectionsKt.first((List) arrayList)).getHeightPx());
                    Integer num = numBoxInt2.intValue() > 0 ? numBoxInt2 : null;
                    SmartTimeStyleMatchRequest smartTimeStyleMatchRequest = new SmartTimeStyleMatchRequest(arrayList, list3, strJ, iIntValue, num != null ? num.intValue() : TemplateImageItem.DEFAULT_HEIGHT, str3, null, 64, null);
                    lhj lhjVar = this.smartTimeCoordinator;
                    templateEditViewModel$applySmartTimeStyleForVideos$1.L$0 = SpillingKt.nullOutSpilledVariable(list);
                    templateEditViewModel$applySmartTimeStyleForVideos$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
                    templateEditViewModel$applySmartTimeStyleForVideos$1.L$2 = SpillingKt.nullOutSpilledVariable(value);
                    templateEditViewModel$applySmartTimeStyleForVideos$1.L$3 = SpillingKt.nullOutSpilledVariable(template);
                    templateEditViewModel$applySmartTimeStyleForVideos$1.L$4 = SpillingKt.nullOutSpilledVariable(timePalette);
                    templateEditViewModel$applySmartTimeStyleForVideos$1.L$5 = arrayList;
                    templateEditViewModel$applySmartTimeStyleForVideos$1.L$6 = SpillingKt.nullOutSpilledVariable(str3);
                    templateEditViewModel$applySmartTimeStyleForVideos$1.L$7 = templateTimeStateJ1;
                    templateEditViewModel$applySmartTimeStyleForVideos$1.L$8 = SpillingKt.nullOutSpilledVariable(smartTimeStyleMatchRequest);
                    templateEditViewModel$applySmartTimeStyleForVideos$1.label = 1;
                    objA = lhjVar.a(template, smartTimeStyleMatchRequest, templateTimeStateJ1, templateEditViewModel$applySmartTimeStyleForVideos$1);
                    if (objA == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    templateTimeState = templateTimeStateJ1;
                    list2 = arrayList;
                } else {
                    str2 = !StringsKt.isBlank(str) ? str : null;
                    if (str2 == null) {
                    }
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        templateTimeState = (TemplateTimeState) templateEditViewModel$applySmartTimeStyleForVideos$1.L$7;
        list2 = (List) templateEditViewModel$applySmartTimeStyleForVideos$1.L$5;
        ResultKt.throwOnFailure(objA);
        final SmartTimeStyleComputationResult smartTimeStyleComputationResult = (SmartTimeStyleComputationResult) objA;
        hnp.d("TemplateEditViewModel", "applySmartTimeStyleForVideos targets=" + list2.size() + " matched=" + smartTimeStyleComputationResult.b().size());
        L2(new Function1() { // from class: com.oplus.aiunit.vision.wsm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return TemplateEditViewModel.s0(smartTimeStyleComputationResult, list2, this, templateTimeState, (TemplateUiState) obj2);
            }
        });
        return Unit.INSTANCE;
    }

    public final String r1(String path) {
        if (path == null || StringsKt.isBlank(path)) {
            return AbstractJsonLexerKt.NULL;
        }
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) path, '/', 0, false, 6, (Object) null);
        if (iLastIndexOf$default < 0 || iLastIndexOf$default >= StringsKt.getLastIndex(path)) {
            return path;
        }
        String strSubstring = path.substring(iLastIndexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0089, code lost:
    
        if (r13.join(r0) == r1) goto L60;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v17 */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s1(int i, int i2, @NotNull Continuation<? super Unit> continuation) {
        TemplateEditViewModel$prepareChromeForApply$1 templateEditViewModel$prepareChromeForApply$1;
        Job job;
        int i3;
        int i4;
        Job job2;
        Job job3;
        int i5;
        int i6;
        boolean zG;
        int i7;
        int i8;
        int i9;
        TemplateStickerLayer templateStickerLayer;
        if (continuation instanceof TemplateEditViewModel$prepareChromeForApply$1) {
            templateEditViewModel$prepareChromeForApply$1 = (TemplateEditViewModel$prepareChromeForApply$1) continuation;
            int i10 = templateEditViewModel$prepareChromeForApply$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                templateEditViewModel$prepareChromeForApply$1.label = i10 - Integer.MIN_VALUE;
            } else {
                templateEditViewModel$prepareChromeForApply$1 = new TemplateEditViewModel$prepareChromeForApply$1(this, continuation);
            }
        }
        Object objWithContext = templateEditViewModel$prepareChromeForApply$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (templateEditViewModel$prepareChromeForApply$1.label) {
            case 0:
                ResultKt.throwOnFailure(objWithContext);
                Job job4 = this.paletteImageBootstrapJob;
                if (job4 != null) {
                    templateEditViewModel$prepareChromeForApply$1.I$0 = i;
                    templateEditViewModel$prepareChromeForApply$1.I$1 = i2;
                    templateEditViewModel$prepareChromeForApply$1.label = 1;
                    if (job4.join(templateEditViewModel$prepareChromeForApply$1) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                job = this.paletteStickerBootstrapJob;
                if (job != null) {
                    templateEditViewModel$prepareChromeForApply$1.I$0 = i;
                    templateEditViewModel$prepareChromeForApply$1.I$1 = i2;
                    templateEditViewModel$prepareChromeForApply$1.label = 2;
                    break;
                }
                int i11 = i2;
                i3 = i;
                i4 = i11;
                job2 = this.primaryTimePreviewResolveJob;
                if (job2 != null) {
                    templateEditViewModel$prepareChromeForApply$1.I$0 = i3;
                    templateEditViewModel$prepareChromeForApply$1.I$1 = i4;
                    templateEditViewModel$prepareChromeForApply$1.label = 3;
                    if (job2.join(templateEditViewModel$prepareChromeForApply$1) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                job3 = this.smartTimeJob;
                if (job3 != null) {
                    templateEditViewModel$prepareChromeForApply$1.I$0 = i3;
                    templateEditViewModel$prepareChromeForApply$1.I$1 = i4;
                    templateEditViewModel$prepareChromeForApply$1.label = 4;
                    if (job3.join(templateEditViewModel$prepareChromeForApply$1) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                i5 = i3;
                i6 = i4;
                qnm template = this._uiState.getValue().getTemplate();
                ?? r11 = (template != null ? template.getTimePalette() : null) != null ? 1 : 0;
                zG = eom.a.g(this._uiState.getValue(), r11);
                i7 = r11;
                if (!zG) {
                    if (this._uiState.getValue().getTimeRender().getMode() == TimeRenderMode.NORMAL) {
                        templateEditViewModel$prepareChromeForApply$1.I$0 = i5;
                        templateEditViewModel$prepareChromeForApply$1.I$1 = i6;
                        templateEditViewModel$prepareChromeForApply$1.I$2 = r11;
                        templateEditViewModel$prepareChromeForApply$1.label = 5;
                        i7 = r11;
                        if (K1(templateEditViewModel$prepareChromeForApply$1) != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    }
                    Job job5 = this.smartTimeJob;
                    i7 = r11;
                    if (job5 != null) {
                        templateEditViewModel$prepareChromeForApply$1.I$0 = i5;
                        templateEditViewModel$prepareChromeForApply$1.I$1 = i6;
                        templateEditViewModel$prepareChromeForApply$1.I$2 = r11;
                        templateEditViewModel$prepareChromeForApply$1.label = 6;
                        i7 = r11;
                        if (job5.join(templateEditViewModel$prepareChromeForApply$1) != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    }
                }
                CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                TemplateEditViewModel$prepareChromeForApply$ensured$1 templateEditViewModel$prepareChromeForApply$ensured$1 = new TemplateEditViewModel$prepareChromeForApply$ensured$1(this, i5, i6, null);
                templateEditViewModel$prepareChromeForApply$1.I$0 = i5;
                templateEditViewModel$prepareChromeForApply$1.I$1 = i6;
                templateEditViewModel$prepareChromeForApply$1.I$2 = i7;
                templateEditViewModel$prepareChromeForApply$1.label = 7;
                objWithContext = BuildersKt.withContext(coroutineDispatcher, templateEditViewModel$prepareChromeForApply$ensured$1, templateEditViewModel$prepareChromeForApply$1);
                if (objWithContext != coroutine_suspended) {
                    i8 = i5;
                    i9 = i7;
                    templateStickerLayer = (TemplateStickerLayer) objWithContext;
                    if (templateStickerLayer != null) {
                        j2(templateStickerLayer);
                        hnp.d("TemplateEditViewModel", "prepareChromeForApply sticker rebake " + templateStickerLayer.getBitmap().getWidth() + "x" + templateStickerLayer.getBitmap().getHeight() + " count=" + templateStickerLayer.b().size());
                    }
                    eom eomVar = eom.a;
                    hnp.d("TemplateEditViewModel", "prepareChromeForApply done timeReady=" + eomVar.g(this._uiState.getValue(), i9 != 0) + " stickerReady=" + eomVar.f(this._uiState.getValue().getSticker()) + " screen=" + i8 + "x" + i6 + " mode=" + this._uiState.getValue().getTimeRender().getMode());
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            case 1:
                i2 = templateEditViewModel$prepareChromeForApply$1.I$1;
                i = templateEditViewModel$prepareChromeForApply$1.I$0;
                ResultKt.throwOnFailure(objWithContext);
                job = this.paletteStickerBootstrapJob;
                if (job != null) {
                }
                int i112 = i2;
                i3 = i;
                i4 = i112;
                job2 = this.primaryTimePreviewResolveJob;
                if (job2 != null) {
                }
                job3 = this.smartTimeJob;
                if (job3 != null) {
                }
                i5 = i3;
                i6 = i4;
                qnm template2 = this._uiState.getValue().getTemplate();
                if ((template2 != null ? template2.getTimePalette() : null) != null) {
                }
                zG = eom.a.g(this._uiState.getValue(), r11);
                i7 = r11;
                if (!zG) {
                }
                CoroutineDispatcher coroutineDispatcher2 = Dispatchers.getDefault();
                TemplateEditViewModel$prepareChromeForApply$ensured$1 templateEditViewModel$prepareChromeForApply$ensured$12 = new TemplateEditViewModel$prepareChromeForApply$ensured$1(this, i5, i6, null);
                templateEditViewModel$prepareChromeForApply$1.I$0 = i5;
                templateEditViewModel$prepareChromeForApply$1.I$1 = i6;
                templateEditViewModel$prepareChromeForApply$1.I$2 = i7;
                templateEditViewModel$prepareChromeForApply$1.label = 7;
                objWithContext = BuildersKt.withContext(coroutineDispatcher2, templateEditViewModel$prepareChromeForApply$ensured$12, templateEditViewModel$prepareChromeForApply$1);
                if (objWithContext != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 2:
                i4 = templateEditViewModel$prepareChromeForApply$1.I$1;
                i3 = templateEditViewModel$prepareChromeForApply$1.I$0;
                ResultKt.throwOnFailure(objWithContext);
                job2 = this.primaryTimePreviewResolveJob;
                if (job2 != null) {
                }
                job3 = this.smartTimeJob;
                if (job3 != null) {
                }
                i5 = i3;
                i6 = i4;
                qnm template22 = this._uiState.getValue().getTemplate();
                if ((template22 != null ? template22.getTimePalette() : null) != null) {
                }
                zG = eom.a.g(this._uiState.getValue(), r11);
                i7 = r11;
                if (!zG) {
                }
                CoroutineDispatcher coroutineDispatcher22 = Dispatchers.getDefault();
                TemplateEditViewModel$prepareChromeForApply$ensured$1 templateEditViewModel$prepareChromeForApply$ensured$122 = new TemplateEditViewModel$prepareChromeForApply$ensured$1(this, i5, i6, null);
                templateEditViewModel$prepareChromeForApply$1.I$0 = i5;
                templateEditViewModel$prepareChromeForApply$1.I$1 = i6;
                templateEditViewModel$prepareChromeForApply$1.I$2 = i7;
                templateEditViewModel$prepareChromeForApply$1.label = 7;
                objWithContext = BuildersKt.withContext(coroutineDispatcher22, templateEditViewModel$prepareChromeForApply$ensured$122, templateEditViewModel$prepareChromeForApply$1);
                if (objWithContext != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 3:
                i4 = templateEditViewModel$prepareChromeForApply$1.I$1;
                i3 = templateEditViewModel$prepareChromeForApply$1.I$0;
                ResultKt.throwOnFailure(objWithContext);
                job3 = this.smartTimeJob;
                if (job3 != null) {
                }
                i5 = i3;
                i6 = i4;
                qnm template222 = this._uiState.getValue().getTemplate();
                if ((template222 != null ? template222.getTimePalette() : null) != null) {
                }
                zG = eom.a.g(this._uiState.getValue(), r11);
                i7 = r11;
                if (!zG) {
                }
                CoroutineDispatcher coroutineDispatcher222 = Dispatchers.getDefault();
                TemplateEditViewModel$prepareChromeForApply$ensured$1 templateEditViewModel$prepareChromeForApply$ensured$1222 = new TemplateEditViewModel$prepareChromeForApply$ensured$1(this, i5, i6, null);
                templateEditViewModel$prepareChromeForApply$1.I$0 = i5;
                templateEditViewModel$prepareChromeForApply$1.I$1 = i6;
                templateEditViewModel$prepareChromeForApply$1.I$2 = i7;
                templateEditViewModel$prepareChromeForApply$1.label = 7;
                objWithContext = BuildersKt.withContext(coroutineDispatcher222, templateEditViewModel$prepareChromeForApply$ensured$1222, templateEditViewModel$prepareChromeForApply$1);
                if (objWithContext != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 4:
                i4 = templateEditViewModel$prepareChromeForApply$1.I$1;
                i3 = templateEditViewModel$prepareChromeForApply$1.I$0;
                ResultKt.throwOnFailure(objWithContext);
                i5 = i3;
                i6 = i4;
                qnm template2222 = this._uiState.getValue().getTemplate();
                if ((template2222 != null ? template2222.getTimePalette() : null) != null) {
                }
                zG = eom.a.g(this._uiState.getValue(), r11);
                i7 = r11;
                if (!zG) {
                }
                CoroutineDispatcher coroutineDispatcher2222 = Dispatchers.getDefault();
                TemplateEditViewModel$prepareChromeForApply$ensured$1 templateEditViewModel$prepareChromeForApply$ensured$12222 = new TemplateEditViewModel$prepareChromeForApply$ensured$1(this, i5, i6, null);
                templateEditViewModel$prepareChromeForApply$1.I$0 = i5;
                templateEditViewModel$prepareChromeForApply$1.I$1 = i6;
                templateEditViewModel$prepareChromeForApply$1.I$2 = i7;
                templateEditViewModel$prepareChromeForApply$1.label = 7;
                objWithContext = BuildersKt.withContext(coroutineDispatcher2222, templateEditViewModel$prepareChromeForApply$ensured$12222, templateEditViewModel$prepareChromeForApply$1);
                if (objWithContext != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 5:
            case 6:
                int i12 = templateEditViewModel$prepareChromeForApply$1.I$2;
                i6 = templateEditViewModel$prepareChromeForApply$1.I$1;
                i5 = templateEditViewModel$prepareChromeForApply$1.I$0;
                ResultKt.throwOnFailure(objWithContext);
                i7 = i12;
                CoroutineDispatcher coroutineDispatcher22222 = Dispatchers.getDefault();
                TemplateEditViewModel$prepareChromeForApply$ensured$1 templateEditViewModel$prepareChromeForApply$ensured$122222 = new TemplateEditViewModel$prepareChromeForApply$ensured$1(this, i5, i6, null);
                templateEditViewModel$prepareChromeForApply$1.I$0 = i5;
                templateEditViewModel$prepareChromeForApply$1.I$1 = i6;
                templateEditViewModel$prepareChromeForApply$1.I$2 = i7;
                templateEditViewModel$prepareChromeForApply$1.label = 7;
                objWithContext = BuildersKt.withContext(coroutineDispatcher22222, templateEditViewModel$prepareChromeForApply$ensured$122222, templateEditViewModel$prepareChromeForApply$1);
                if (objWithContext != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 7:
                int i13 = templateEditViewModel$prepareChromeForApply$1.I$2;
                i6 = templateEditViewModel$prepareChromeForApply$1.I$1;
                i8 = templateEditViewModel$prepareChromeForApply$1.I$0;
                ResultKt.throwOnFailure(objWithContext);
                i9 = i13;
                templateStickerLayer = (TemplateStickerLayer) objWithContext;
                if (templateStickerLayer != null) {
                }
                eom eomVar2 = eom.a;
                hnp.d("TemplateEditViewModel", "prepareChromeForApply done timeReady=" + eomVar2.g(this._uiState.getValue(), i9 != 0) + " stickerReady=" + eomVar2.f(this._uiState.getValue().getSticker()) + " screen=" + i8 + "x" + i6 + " mode=" + this._uiState.getValue().getTimeRender().getMode());
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void s2(@Nullable final String colorHex, final float colorShade, @Nullable final String finalColorHex) {
        L2(new Function1() { // from class: com.oplus.aiunit.vision.esm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateEditViewModel.t2(colorHex, colorShade, finalColorHex, (TemplateUiState) obj);
            }
        });
    }

    public final void t0(@NotNull TemplateTimeState resolved, int screenW, int screenH, @Nullable String workspaceRoot, @NotNull AtomicInteger atomicTimeGen, int timeGen) {
        Intrinsics.checkNotNullParameter(resolved, "resolved");
        Intrinsics.checkNotNullParameter(atomicTimeGen, "atomicTimeGen");
        if (screenW > 0 && screenH > 0) {
            this.cachedAdaptScreenW = screenW;
            this.cachedAdaptScreenH = screenH;
        }
        if (workspaceRoot != null && !StringsKt.isBlank(workspaceRoot)) {
            this.cachedAdaptWorkspaceRoot = workspaceRoot;
        }
        Job job = this.applyTimeDofAdaptJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.applyTimeDofAdaptJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), fw8.a.b("timeTab2"), null, new TemplateEditViewModel$applyTimeResolvedWithDofAdapt$1(this, atomicTimeGen, timeGen, resolved, screenW, screenH, workspaceRoot, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t1(@Nullable String editableWorkspaceRoot) {
        qnm template;
        hen timePalette;
        String str;
        TemplateUiState value = this._uiState.getValue();
        if (value.getTimeRender().getMode() != TimeRenderMode.SMART || (template = value.getTemplate()) == null || (timePalette = template.getTimePalette()) == null) {
            return;
        }
        if (editableWorkspaceRoot == null) {
            str = this.cachedAdaptWorkspaceRoot;
            if (str == null || StringsKt.isBlank(str)) {
                str = null;
            }
        } else {
            str = !StringsKt.isBlank(editableWorkspaceRoot) ? editableWorkspaceRoot : null;
            if (str == null) {
            }
        }
        if (str == null || StringsKt.isBlank(str)) {
            hnp.g("TemplateEditViewModel", "recomputeSmartTime skip blank editableWorkspaceRoot templateId=" + template.j());
            return;
        }
        List<TemplateImageItem> listB = jzm.a.b(value);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB) {
            TemplateImageItem templateImageItem = (TemplateImageItem) obj;
            if (!templateImageItem.isVideoSlot() || DefaultSmartTimeStyleMatcher.INSTANCE.a(templateImageItem)) {
                arrayList.add(obj);
            }
        }
        final TemplateTimeState templateTimeStateJ1 = J1(value, timePalette);
        if (arrayList.isEmpty()) {
            hnp.d("TemplateEditViewModel", "recomputeSmartTime keep existing time styles (no match candidates) templateId=" + template.j());
            L2(new Function1() { // from class: com.oplus.aiunit.vision.nsm
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return TemplateEditViewModel.v1(this.i, templateTimeStateJ1, (TemplateUiState) obj2);
                }
            });
            return;
        }
        List list = CollectionsKt.toList(timePalette.g());
        String strJ = template.j();
        TemplateImageItem templateImageItem2 = (TemplateImageItem) CollectionsKt.firstOrNull((List) arrayList);
        int widthPx = templateImageItem2 != null ? templateImageItem2.getWidthPx() : TemplateImageItem.DEFAULT_WIDTH;
        TemplateImageItem templateImageItem3 = (TemplateImageItem) CollectionsKt.firstOrNull((List) arrayList);
        SmartTimeStyleMatchRequest smartTimeStyleMatchRequest = new SmartTimeStyleMatchRequest(arrayList, list, strJ, widthPx, templateImageItem3 != null ? templateImageItem3.getHeightPx() : TemplateImageItem.DEFAULT_HEIGHT, str, null, 64, null);
        Job job = this.smartTimeJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.smartTimeJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new TemplateEditViewModel$recomputeSmartTimeStyleForCurrentCategory$2(this, template, smartTimeStyleMatchRequest, templateTimeStateJ1, str, null), 3, null);
    }

    public final void u2(@Nullable final String colorHex, final float colorShade, @Nullable final String finalColorHex, final int pickSource) {
        Bitmap timeBp;
        final boolean z = pickSource == 0 || pickSource == 2;
        Integer numC = otm.a.c(finalColorHex == null ? colorHex : finalColorHex);
        Bitmap bitmapD = null;
        final Bitmap bitmap = (!z || numC == null || (timeBp = this._uiState.getValue().getTimeRender().f().getTimeBp()) == null || timeBp.isRecycled()) ? null : timeBp;
        if (bitmap != null && numC != null) {
            bitmapD = in1.d(bitmap, numC.intValue());
        }
        final Bitmap bitmap2 = bitmapD;
        L2(new Function1() { // from class: com.oplus.aiunit.vision.lsm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateEditViewModel.v2(bitmap2, bitmap, colorHex, colorShade, finalColorHex, this, pickSource, z, (TemplateUiState) obj);
            }
        });
        if (bitmap2 == null || this._uiState.getValue().getTimeRender().f().getTimeBp() == bitmap2) {
            return;
        }
        bitmap2.recycle();
    }

    public final TemplateTimeState v0(TemplateUiState state, String imageKey, TemplateTimeState base) {
        TemplateScopedTimeColor templateScopedTimeColor = state.t().get(imageKey);
        return templateScopedTimeColor == null ? base : TemplateTimeState.copy$default(base, null, null, null, templateScopedTimeColor.getColorHex(), templateScopedTimeColor.getColorShade(), templateScopedTimeColor.getFinalColorHex(), null, null, null, null, null, null, null, null, null, null, null, null, 262087, null);
    }

    public final void w0(boolean hasFramePalette, boolean hasStickerContent) {
        this.baselineSnapshot = null;
        this._hasConfigChanged.setValue(Boolean.FALSE);
        int i = (hasFramePalette ? 1 : 0) + 1 + (hasStickerContent ? 1 : 0);
        this.pendingInitBaselineTasks = i;
        hnp.d("TemplateEditViewModel", "initBaseline begin tasks=" + i + " frame=" + hasFramePalette + " sticker=" + hasStickerContent + " templateId=" + this._uiState.getValue().getTemplateId());
    }

    @Nullable
    public final Object w1(@Nullable String str, @NotNull Continuation<? super Unit> continuation) {
        Object objJoin;
        t1(str);
        Job job = this.smartTimeJob;
        return (job == null || (objJoin = job.join(continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objJoin;
    }

    public final void w2(@Nullable String current) {
        final String string;
        if (current == null || (string = StringsKt.trim((CharSequence) current).toString()) == null) {
            return;
        }
        if (string.length() <= 0) {
            string = null;
        }
        if (string == null) {
            return;
        }
        L2(new Function1() { // from class: com.oplus.aiunit.vision.ssm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateEditViewModel.x2(string, (TemplateUiState) obj);
            }
        });
    }

    public final void x0(@NotNull final qnm template) {
        ImageContentType contentType;
        Intrinsics.checkNotNullParameter(template, "template");
        this.paletteImageBootstrapSuppressed = false;
        this.restoredPackagedRootDir = null;
        L2(new Function1() { // from class: com.oplus.aiunit.vision.psm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateEditViewModel.y0(this.i, template, (TemplateUiState) obj);
            }
        });
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a imagePalette = template.getImagePalette();
        if (imagePalette == null || (contentType = imagePalette.getContentType()) == null) {
            contentType = ImageContentType.NORMAL;
        }
        this.pendingBaselineReset = contentType.isMulti() || contentType.isLinkage();
        StickerElement stickerElementE = template.getConfig().e();
        List<StickerContentItem> content = stickerElementE != null ? stickerElementE.getContent() : null;
        if (content == null) {
            content = CollectionsKt.emptyList();
        }
        w0(template.getFramePalette() != null, !content.isEmpty());
        TemplateUiStateDefaultsMerger.a.i(ViewModelKt.getViewModelScope(this), template, new Function2() { // from class: com.oplus.aiunit.vision.qsm
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TemplateEditViewModel.z0(this.i, template, (List) obj, (TemplateFrameItem) obj2);
            }
        });
        hen timePalette = template.getTimePalette();
        String timeStyleId = this._uiState.getValue().getTimeRender().f().getTimeStyleId();
        if (timePalette != null && timePalette.j(timeStyleId)) {
            P0(timeStyleId);
            u1(this, null, 1, null);
        }
        W1(template);
        X1(template);
        Y1();
    }

    public final void x1() {
        TemplateConfigSnapshot templateConfigSnapshot = this.baselineSnapshot;
        if (templateConfigSnapshot == null) {
            if (this._hasConfigChanged.getValue().booleanValue()) {
                hnp.d("TemplateEditViewModel", "configChange baseline=null -> hasChanged=false");
            }
            this._hasConfigChanged.setValue(Boolean.FALSE);
            return;
        }
        tom tomVar = tom.a;
        TemplateConfigSnapshot templateConfigSnapshotA = tomVar.a(this._uiState.getValue());
        boolean zD = tomVar.d(templateConfigSnapshot, templateConfigSnapshotA);
        if (zD != this._hasConfigChanged.getValue().booleanValue() || zD) {
            String strB = zD ? tomVar.b(templateConfigSnapshot, templateConfigSnapshotA) : "none";
            hnp.d("TemplateEditViewModel", "configChange hasChanged=" + zD + " diff=" + strB + " templateId=" + templateConfigSnapshotA.getTemplateId());
        }
        this._hasConfigChanged.setValue(Boolean.valueOf(zD));
    }

    public final void y1() {
        this._hasWristFreeScreenOnChanged.setValue(Boolean.valueOf(this._wristFreeScreenOn.getValue().booleanValue() != this.lastSyncedWristFreeScreenOn));
    }

    public final void y2(@Nullable final Bitmap timeBp, @Nullable final Float startX, @Nullable final Float startY, @Nullable final Float width, @Nullable final Float height, @Nullable final String styleType, @Nullable final String source, @Nullable final Bitmap timeBgBp, @Nullable final Float timeBgStartX, @Nullable final Float timeBgStartY, @Nullable final Float timeBgWidth, @Nullable final Float timeBgHeight) {
        L2(new Function1() { // from class: com.oplus.aiunit.vision.atm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateEditViewModel.z2(timeBp, source, startX, startY, width, height, styleType, timeBgBp, timeBgStartX, timeBgStartY, timeBgWidth, timeBgHeight, (TemplateUiState) obj);
            }
        });
    }

    public final void z1(List<TemplateImageItem> items) {
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            String widgetId = ((TemplateImageItem) it.next()).getWidgetId();
            if (widgetId != null) {
                if (StringsKt.isBlank(widgetId)) {
                    widgetId = null;
                }
                if (widgetId != null) {
                    this.allocatedWidgetIds.add(widgetId);
                }
            }
        }
    }
}
