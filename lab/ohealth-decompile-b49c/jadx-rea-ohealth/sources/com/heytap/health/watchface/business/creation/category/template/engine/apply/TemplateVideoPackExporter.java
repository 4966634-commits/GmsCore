package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.video.api.ExportFrameTrack;
import com.heytap.health.video.api.MainContentExportTrack;
import com.heytap.health.video.model.ExportImageFormat;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.d;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay.OverlayScene;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.video.VideoPackExportStageTimer;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.oplus.aiunit.vision.ExportTimeRange;
import com.oplus.aiunit.vision.ExportTrackOutput;
import com.oplus.aiunit.vision.PackLayerAssignment;
import com.oplus.aiunit.vision.TemplateStickerLayer;
import com.oplus.aiunit.vision.dom;
import com.oplus.aiunit.vision.gdn;
import com.oplus.aiunit.vision.hho;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.in1;
import com.oplus.aiunit.vision.kym;
import com.oplus.aiunit.vision.m3n;
import com.oplus.aiunit.vision.q1n;
import com.oplus.aiunit.vision.r3e;
import com.oplus.aiunit.vision.r78;
import com.oplus.aiunit.vision.vk7;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b1\bÁ\u0002\u0018\u00002\u00020\u0001:\u000e½\u0001·\u0001¾\u0001¿\u0001À\u0001Á\u0001Â\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJZ\u0010\u0015\u001a\u00028\u0000\"\u0004\b\u0000\u0010\n2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u001c\u0010\u0014\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012H\u0080@¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u0092\u0001\u0010*\u001a\u00020)2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020$2\b\b\u0002\u0010&\u001a\u00020\"2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'H\u0086@¢\u0006\u0004\b*\u0010+Jj\u0010/\u001a\u00020)2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010-\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\b\u0010.\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001b\u001a\u00020\u00062\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 H\u0086@¢\u0006\u0004\b/\u00100J¦\u0001\u00101\u001a\u00020)2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010-\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\b\u0010.\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020$2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'H\u0086@¢\u0006\u0004\b1\u00102JK\u00108\u001a\u0002072\u0006\u00103\u001a\u00020)2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u00104\u001a\u00020\"2\n\b\u0002\u00106\u001a\u0004\u0018\u000105¢\u0006\u0004\b8\u00109JW\u0010>\u001a\u00020=2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00103\u001a\u00020)2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00062\b\b\u0002\u0010:\u001a\u00020\"2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010;2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b>\u0010?J-\u0010@\u001a\u0002072\u0006\u00103\u001a\u00020)2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b@\u0010AJ/\u0010F\u001a\u00020\"2\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020B2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010E\u001a\u000205H\u0002¢\u0006\u0004\bF\u0010GJ/\u0010I\u001a\u00020B2\u0006\u00103\u001a\u00020)2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010H\u001a\u00020\"2\u0006\u00104\u001a\u00020\"H\u0002¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\"2\u0006\u0010K\u001a\u00020BH\u0002¢\u0006\u0004\bL\u0010MJ=\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\u0006\u00103\u001a\u00020)2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010D\u001a\u00020B2\u0006\u0010N\u001a\u00020\u0006H\u0002¢\u0006\u0004\bO\u0010PJ\u001f\u0010Q\u001a\u00020\"2\u0006\u00103\u001a\u00020)2\u0006\u0010\u001a\u001a\u00020\u000eH\u0002¢\u0006\u0004\bQ\u0010RJ'\u0010S\u001a\u00020B2\u0006\u0010D\u001a\u00020B2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010H\u001a\u00020\"H\u0002¢\u0006\u0004\bS\u0010TJ\u009c\u0001\u0010\\\u001a\u00020[2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010U\u001a\u00020\"2\u0006\u0010V\u001a\u00020B2\u0006\u0010X\u001a\u00020W2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020$2\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010Y2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'2\b\b\u0002\u0010&\u001a\u00020\"H\u0082@¢\u0006\u0004\b\\\u0010]J\u0017\u0010_\u001a\u00020^2\u0006\u0010V\u001a\u00020BH\u0002¢\u0006\u0004\b_\u0010`Js\u0010m\u001a\u00020^2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010b\u001a\u00020a2\u0006\u0010c\u001a\u00020B2\u0006\u0010d\u001a\u00020B2\u0006\u0010e\u001a\u00020\u00042\u0006\u0010f\u001a\u00020\u00042\b\b\u0002\u0010g\u001a\u00020\"2\b\b\u0002\u0010h\u001a\u00020\"2\u000e\b\u0002\u0010j\u001a\b\u0012\u0004\u0012\u00020i0\r2\u000e\b\u0002\u0010l\u001a\b\u0012\u0004\u0012\u00020k0\rH\u0002¢\u0006\u0004\bm\u0010nJ3\u0010o\u001a\u00020^2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010j\u001a\b\u0012\u0004\u0012\u00020i0\r2\f\u0010l\u001a\b\u0012\u0004\u0012\u00020k0\rH\u0002¢\u0006\u0004\bo\u0010pJ7\u0010q\u001a\u00020\u00062\u0006\u0010b\u001a\u00020a2\u0006\u0010c\u001a\u00020B2\u0006\u0010d\u001a\u00020B2\u000e\b\u0002\u0010l\u001a\b\u0012\u0004\u0012\u00020k0\rH\u0002¢\u0006\u0004\bq\u0010rJ-\u0010t\u001a\u00020\u00062\u0006\u0010s\u001a\u00020a2\u0006\u0010\u001a\u001a\u00020\u000e2\f\u0010l\u001a\b\u0012\u0004\u0012\u00020k0\rH\u0002¢\u0006\u0004\bt\u0010uJ\u0017\u0010v\u001a\u00020\u00062\u0006\u0010K\u001a\u00020BH\u0002¢\u0006\u0004\bv\u0010wJ\u0019\u0010x\u001a\u0004\u0018\u00010B2\u0006\u0010K\u001a\u00020BH\u0002¢\u0006\u0004\bx\u0010yJ\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020B0\r2\u0006\u0010K\u001a\u00020BH\u0002¢\u0006\u0004\b\n\u0010zJ%\u0010}\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010|2\u0006\u0010{\u001a\u00020BH\u0002¢\u0006\u0004\b}\u0010~J\u0019\u0010\u007f\u001a\u00020\"2\b\u0010K\u001a\u0004\u0018\u00010BH\u0002¢\u0006\u0004\b\u007f\u0010MJ2\u0010\u0080\u0001\u001a\u00020a2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010b\u001a\u00020a2\u0006\u0010c\u001a\u00020B2\u0006\u0010d\u001a\u00020BH\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001b\u0010\u0083\u0001\u001a\u00020W2\u0007\u0010\u0082\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J1\u0010\u0086\u0001\u001a\u00020W2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00062\r\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u001c\u0010\u0089\u0001\u001a\u00030\u0088\u00012\u0007\u0010\u0082\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J,\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001Jp\u0010\u008e\u0001\u001a\u00020)2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010b\u001a\u00020a2\u0006\u0010V\u001a\u00020B2\b\u0010!\u001a\u0004\u0018\u00010 2\u0007\u0010\u008d\u0001\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00062\b\b\u0002\u0010&\u001a\u00020\"H\u0082@¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001Jk\u0010\u0090\u0001\u001a\u00020)2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010-\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010b\u001a\u00020a2\b\u0010.\u001a\u0004\u0018\u00010\u00062\u0006\u0010V\u001a\u00020B2\b\u0010!\u001a\u0004\u0018\u00010 H\u0082@¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001JJ\u0010\u0096\u0001\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020B0|2\u0006\u0010V\u001a\u00020B2\b\u0010\u0093\u0001\u001a\u00030\u0092\u00012\u0007\u0010\u0094\u0001\u001a\u00020\u00042\u0007\u0010\u0095\u0001\u001a\u00020\u00042\u0006\u0010b\u001a\u00020aH\u0002¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001JX\u0010\u009a\u0001\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020B0|2\u0006\u0010V\u001a\u00020B2\u0006\u0010b\u001a\u00020a2\n\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0092\u00012\n\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0092\u00012\u0007\u0010\u0094\u0001\u001a\u00020\u00042\u0007\u0010\u0095\u0001\u001a\u00020\u0004H\u0002¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J6\u0010\u009d\u0001\u001a\u00020^2\u0006\u0010K\u001a\u00020B2\b\u0010\u009c\u0001\u001a\u00030\u0092\u00012\u0007\u0010\u0094\u0001\u001a\u00020\u00042\u0007\u0010\u0095\u0001\u001a\u00020\u0004H\u0002¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J/\u0010\u009f\u0001\u001a\u00030\u0092\u00012\b\u0010\u009c\u0001\u001a\u00030\u0092\u00012\u0007\u0010\u0094\u0001\u001a\u00020\u00042\u0007\u0010\u0095\u0001\u001a\u00020\u0004H\u0002¢\u0006\u0006\b\u009f\u0001\u0010 \u0001JC\u0010£\u0001\u001a\u00030\u0092\u00012\u0006\u0010!\u001a\u00020 2\u0007\u0010\u0094\u0001\u001a\u00020\u00042\u0007\u0010\u0095\u0001\u001a\u00020\u00042\t\b\u0002\u0010¡\u0001\u001a\u00020\"2\t\b\u0002\u0010¢\u0001\u001a\u00020\"H\u0002¢\u0006\u0006\b£\u0001\u0010¤\u0001J9\u0010¦\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\u0006\u0010C\u001a\u00020B2\u0007\u0010¥\u0001\u001a\u00020B2\u0006\u0010D\u001a\u00020B2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0006\b¦\u0001\u0010§\u0001JO\u0010ª\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\u0006\u0010C\u001a\u00020B2\u0007\u0010¥\u0001\u001a\u00020B2\u0006\u0010D\u001a\u00020B2\u0007\u0010¨\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u000b\b\u0002\u0010©\u0001\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0006\bª\u0001\u0010«\u0001J_\u0010°\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\u0006\u0010C\u001a\u00020B2\u0007\u0010¬\u0001\u001a\u00020B2\u0006\u0010D\u001a\u00020B2\u0007\u0010\u00ad\u0001\u001a\u00020\u00062\u000b\b\u0002\u0010®\u0001\u001a\u0004\u0018\u00010\u00062\u000b\b\u0002\u0010©\u0001\u001a\u0004\u0018\u00010\u00042\t\b\u0002\u0010¯\u0001\u001a\u00020\"H\u0002¢\u0006\u0006\b°\u0001\u0010±\u0001J/\u0010µ\u0001\u001a\u00020\"2\u0007\u0010²\u0001\u001a\u00020B2\u0007\u0010³\u0001\u001a\u00020B2\t\b\u0002\u0010´\u0001\u001a\u00020\"H\u0002¢\u0006\u0006\bµ\u0001\u0010¶\u0001R\u0017\u0010¹\u0001\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R\u0018\u0010¼\u0001\u001a\u00030\u0088\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bº\u0001\u0010»\u0001¨\u0006Ã\u0001"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter;", "", "<init>", "()V", "", "slotIndex", "", "k0", "(I)Ljava/lang/String;", "g0", ExifInterface.GPS_DIRECTION_TRUE, "Landroid/content/Context;", "context", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "imageItems", "screenW", "screenH", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "e0", "(Landroid/content/Context;Ljava/util/List;IILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fps", "f0", "(I)I", "item", "templateTempDirPath", "packRoot", "templateRootDirPath", "Lcom/oplus/aiunit/vision/kym;", "packEditorProvider", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;", "overlayBundle", "", "singleFrameExport", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;", "overlayExportPolicy", "isLinkage", "Lcom/heytap/health/video/model/ExportImageFormat;", "bgImageFormat", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;", "L", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/kym;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;ZLcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;ZLcom/heytap/health/video/model/ExportImageFormat;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "backplateItems", "referenceItem", "primaryWidgetId", "H", "(Landroid/content/Context;Ljava/util/List;Ljava/util/List;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IILjava/lang/String;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "J", "(Landroid/content/Context;Ljava/util/List;Ljava/util/List;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/kym;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;ZLcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;Lcom/heytap/health/video/model/ExportImageFormat;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "depth", "preferPortraitAsBgFallback", "Lcom/oplus/aiunit/vision/x1n;", "kitSticker", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$b;", "y", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILjava/lang/String;Ljava/lang/String;ZLcom/oplus/aiunit/vision/x1n;)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$b;", "slotContentOnBackground", "Lcom/oplus/aiunit/vision/q3e;", "assignment", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$d;", "B", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILjava/lang/String;ZLcom/oplus/aiunit/vision/q3e;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$d;", "z", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILjava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$b;", "Ljava/io/File;", "sourceDir", "packRootFile", "sticker", "o0", "(Ljava/io/File;Ljava/io/File;ILcom/oplus/aiunit/vision/x1n;)Z", "exportMultiFrame", "Y", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZZ)Ljava/io/File;", "dir", "Q", "(Ljava/io/File;)Z", "slotRel", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILjava/io/File;Ljava/lang/String;)Ljava/util/List;", "S", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Z", "Z", "(Ljava/io/File;IZ)Ljava/io/File;", "dofEnabled", "outputRoot", "Lcom/oplus/aiunit/vision/qb7;", "timeRange", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/video/VideoPackExportStageTimer;", "videoTiming", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$a;", "d0", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IIIZLjava/io/File;Lcom/oplus/aiunit/vision/qb7;Lcom/oplus/aiunit/vision/kym;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;ZLcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/video/VideoPackExportStageTimer;Lcom/heytap/health/video/model/ExportImageFormat;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "U", "(Ljava/io/File;)V", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackDepthSplitLayout;", "sdkLayout", "bgDir", "portraitDir", "expectedWidth", "expectedHeight", "isVideo", "videoContentOnBackground", "Lcom/heytap/health/video/api/ExportFrameTrack;", "requestedTracks", "Lcom/oplus/aiunit/vision/sb7;", "outputs", "h0", "(ILcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackDepthSplitLayout;Ljava/io/File;Ljava/io/File;IIZZLjava/util/List;Ljava/util/List;)V", "j0", "(ILjava/util/List;Ljava/util/List;)V", "D", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackDepthSplitLayout;Ljava/io/File;Ljava/io/File;Ljava/util/List;)Ljava/lang/String;", TtmlNode.TAG_LAYOUT, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackDepthSplitLayout;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/util/List;)Ljava/lang/String;", UserInfo.SEX_FEMALE, "(Ljava/io/File;)Ljava/lang/String;", UserInfo.SEX_OTHER, "(Ljava/io/File;)Ljava/io/File;", "(Ljava/io/File;)Ljava/util/List;", "file", "Lkotlin/Pair;", "C", "(Ljava/io/File;)Lkotlin/Pair;", "R", ExifInterface.LONGITUDE_WEST, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackDepthSplitLayout;Ljava/io/File;Ljava/io/File;)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackDepthSplitLayout;", "videoPath", "q", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/qb7;", "videoItems", TtmlNode.TAG_P, "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/oplus/aiunit/vision/qb7;", "", "X", "(Ljava/lang/String;)J", "a0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "editableWorkspaceRoot", "N", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IIILcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackDepthSplitLayout;Ljava/io/File;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "I", "(Ljava/util/List;Ljava/util/List;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IILcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackDepthSplitLayout;Ljava/lang/String;Ljava/io/File;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/Bitmap;", "mergedBitmap", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "n0", "(Ljava/io/File;Landroid/graphics/Bitmap;IILcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackDepthSplitLayout;)Lkotlin/Pair;", "bgBitmap", "portraitBitmap", "m0", "(Ljava/io/File;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackDepthSplitLayout;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;II)Lkotlin/Pair;", "bitmap", "l0", "(Ljava/io/File;Landroid/graphics/Bitmap;II)V", "G", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "includeTimeBg", "includeSticker", "r", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;IIZZ)Landroid/graphics/Bitmap;", "targetDir", "v", "(Ljava/io/File;Ljava/io/File;Ljava/io/File;I)Ljava/util/List;", "layerLabel", "maxFrames", "t", "(Ljava/io/File;Ljava/io/File;Ljava/io/File;Ljava/lang/String;ILjava/lang/Integer;)Ljava/util/List;", "packTargetDir", "namePrefix", "simpleSingleFrameName", "convertToJpg", "w", "(Ljava/io/File;Ljava/io/File;Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Z)Ljava/util/List;", "source", TypedValues.AttributesType.S_TARGET, "useStandardJpeg422", "b0", "(Ljava/io/File;Ljava/io/File;Z)Z", "b", "Lcom/oplus/aiunit/vision/qb7;", "STATIC_TIME_RANGE", "P", "()J", "MAX_EXPORT_DURATION_MS", "PackLayer", "d", "c", "ExportTaskState", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "SlotExportDispatcher", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateVideoPackExporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVideoPackExporter.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1959:1\n1761#2,3:1960\n1761#2,3:1966\n1563#2:1969\n1634#2,3:1970\n774#2:1973\n865#2:1974\n295#2,2:1975\n866#2:1977\n1563#2:1978\n1634#2,3:1979\n1761#2,3:1982\n1761#2,3:1985\n1761#2,3:1988\n1056#2:1994\n1617#2,9:1995\n1869#2:2004\n1870#2:2006\n1626#2:2007\n1056#2:2011\n1563#2:2012\n1634#2,3:2013\n1056#2:2019\n1563#2:2020\n1634#2,3:2021\n1056#2:2027\n1573#2:2028\n1604#2,4:2029\n1#3:1963\n1#3:2005\n12637#4,2:1964\n3829#4:1991\n4344#4,2:1992\n3829#4:2008\n4344#4,2:2009\n3829#4:2016\n4344#4,2:2017\n3829#4:2024\n4344#4,2:2025\n*S KotlinDebug\n*F\n+ 1 TemplateVideoPackExporter.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter\n*L\n183#1:1960,3\n819#1:1966,3\n870#1:1969\n870#1:1970,3\n1130#1:1973\n1130#1:1974\n1131#1:1975,2\n1130#1:1977\n1137#1:1978\n1137#1:1979,3\n1155#1:1982,3\n1158#1:1985,3\n1180#1:1988,3\n1205#1:1994\n1267#1:1995,9\n1267#1:2004\n1267#1:2006\n1267#1:2007\n1755#1:2011\n1759#1:2012\n1759#1:2013,3\n1801#1:2019\n1812#1:2020\n1812#1:2021,3\n1854#1:2027\n1901#1:2028\n1901#1:2029,4\n1267#1:2005\n740#1:1964,2\n1195#1:1991\n1195#1:1992,2\n1747#1:2008\n1747#1:2009,2\n1793#1:2016\n1793#1:2017,2\n1846#1:2024\n1846#1:2025,2\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateVideoPackExporter {

    @NotNull
    public static final TemplateVideoPackExporter a = new TemplateVideoPackExporter();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final ExportTimeRange STATIC_TIME_RANGE = new ExportTimeRange(0, 0L, 1);
    public static final int c = 8;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$ExportTaskState;", "", "<init>", "(Ljava/lang/String;I)V", "PENDING", "READY", "EXPORTING", "COMPLETED", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ExportTaskState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ExportTaskState[] $VALUES;
        public static final ExportTaskState PENDING = new ExportTaskState("PENDING", 0);
        public static final ExportTaskState READY = new ExportTaskState("READY", 1);
        public static final ExportTaskState EXPORTING = new ExportTaskState("EXPORTING", 2);
        public static final ExportTaskState COMPLETED = new ExportTaskState("COMPLETED", 3);

        private static final /* synthetic */ ExportTaskState[] $values() {
            return new ExportTaskState[]{PENDING, READY, EXPORTING, COMPLETED};
        }

        static {
            ExportTaskState[] exportTaskStateArr$values = $values();
            $VALUES = exportTaskStateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(exportTaskStateArr$values);
        }

        private ExportTaskState(String str, int i) {
        }

        @NotNull
        public static EnumEntries<ExportTaskState> getEntries() {
            return $ENTRIES;
        }

        public static ExportTaskState valueOf(String str) {
            return (ExportTaskState) Enum.valueOf(ExportTaskState.class, str);
        }

        public static ExportTaskState[] values() {
            return (ExportTaskState[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$PackLayer;", "", "<init>", "(Ljava/lang/String;I)V", "BACKGROUND", "FOREGROUND", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PackLayer {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PackLayer[] $VALUES;
        public static final PackLayer BACKGROUND = new PackLayer("BACKGROUND", 0);
        public static final PackLayer FOREGROUND = new PackLayer("FOREGROUND", 1);

        private static final /* synthetic */ PackLayer[] $values() {
            return new PackLayer[]{BACKGROUND, FOREGROUND};
        }

        static {
            PackLayer[] packLayerArr$values = $values();
            $VALUES = packLayerArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(packLayerArr$values);
        }

        private PackLayer(String str, int i) {
        }

        @NotNull
        public static EnumEntries<PackLayer> getEntries() {
            return $ENTRIES;
        }

        public static PackLayer valueOf(String str) {
            return (PackLayer) Enum.valueOf(PackLayer.class, str);
        }

        public static PackLayer[] values() {
            return (PackLayer[]) $VALUES.clone();
        }
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u001c\u0010\t\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007H\u0086@¢\u0006\u0004\b\n\u0010\u000bJ<\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\f\u001a\u00020\u00052\u001c\u0010\t\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007H\u0086@¢\u0006\u0004\b\r\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$SlotExportDispatcher;", "", "<init>", "()V", ExifInterface.GPS_DIRECTION_TRUE, "", "permits", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "b", "(ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "slotIndex", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$ExportTaskState;", "state", "", "c", "(ILcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$ExportTaskState;)V", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/sync/Mutex;", "installLock", "Lkotlinx/coroutines/sync/Semaphore;", "Lkotlinx/coroutines/sync/Semaphore;", "batch", "Ljava/util/concurrent/ConcurrentHashMap;", "d", "Ljava/util/concurrent/ConcurrentHashMap;", "stateMap", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTemplateVideoPackExporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVideoPackExporter.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$SlotExportDispatcher\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreKt\n*L\n1#1,1959:1\n116#2,8:1960\n125#2,2:1969\n1#3:1968\n81#4,6:1971\n*S KotlinDebug\n*F\n+ 1 TemplateVideoPackExporter.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$SlotExportDispatcher\n*L\n141#1:1960,8\n141#1:1969,2\n154#1:1971,6\n*E\n"})
    public static final class SlotExportDispatcher {

        /* renamed from: c, reason: from kotlin metadata */
        @Nullable
        public static volatile Semaphore batch;

        @NotNull
        public static final SlotExportDispatcher a = new SlotExportDispatcher();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Mutex installLock = MutexKt.Mutex$default(false, 1, null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final ConcurrentHashMap<Integer, ExportTaskState> stateMap = new ConcurrentHashMap<>();

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final <T> Object a(int i, @NotNull Function1<? super Continuation<? super T>, ? extends Object> function1, @NotNull Continuation<? super T> continuation) throws Throwable {
            TemplateVideoPackExporter$SlotExportDispatcher$dispatch$1 templateVideoPackExporter$SlotExportDispatcher$dispatch$1;
            Semaphore semaphore;
            Semaphore semaphore2;
            Function1<? super Continuation<? super T>, ? extends Object> function12;
            int i2;
            int i3;
            Throwable th;
            int i4;
            Semaphore semaphore3;
            if (continuation instanceof TemplateVideoPackExporter$SlotExportDispatcher$dispatch$1) {
                templateVideoPackExporter$SlotExportDispatcher$dispatch$1 = (TemplateVideoPackExporter$SlotExportDispatcher$dispatch$1) continuation;
                int i5 = templateVideoPackExporter$SlotExportDispatcher$dispatch$1.label;
                if ((i5 & Integer.MIN_VALUE) != 0) {
                    templateVideoPackExporter$SlotExportDispatcher$dispatch$1.label = i5 - Integer.MIN_VALUE;
                } else {
                    templateVideoPackExporter$SlotExportDispatcher$dispatch$1 = new TemplateVideoPackExporter$SlotExportDispatcher$dispatch$1(this, continuation);
                }
            }
            Object objInvoke = templateVideoPackExporter$SlotExportDispatcher$dispatch$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = templateVideoPackExporter$SlotExportDispatcher$dispatch$1.label;
            try {
            } catch (Throwable th2) {
                th = th2;
                semaphore = i;
            }
            try {
                try {
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(objInvoke);
                        semaphore2 = batch;
                        if (semaphore2 == null) {
                            throw new IllegalStateException("slot export batch is not open");
                        }
                        c(i, ExportTaskState.PENDING);
                        templateVideoPackExporter$SlotExportDispatcher$dispatch$1.L$0 = function1;
                        templateVideoPackExporter$SlotExportDispatcher$dispatch$1.L$1 = SpillingKt.nullOutSpilledVariable(semaphore2);
                        templateVideoPackExporter$SlotExportDispatcher$dispatch$1.L$2 = semaphore2;
                        templateVideoPackExporter$SlotExportDispatcher$dispatch$1.I$0 = i;
                        templateVideoPackExporter$SlotExportDispatcher$dispatch$1.I$1 = 0;
                        templateVideoPackExporter$SlotExportDispatcher$dispatch$1.label = 1;
                        if (semaphore2.acquire(templateVideoPackExporter$SlotExportDispatcher$dispatch$1) != coroutine_suspended) {
                            function12 = function1;
                            semaphore = semaphore2;
                            i2 = 0;
                            i3 = i;
                        }
                        return coroutine_suspended;
                    }
                    if (i6 != 1) {
                        if (i6 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i4 = templateVideoPackExporter$SlotExportDispatcher$dispatch$1.I$0;
                        semaphore3 = (Semaphore) templateVideoPackExporter$SlotExportDispatcher$dispatch$1.L$2;
                        try {
                            ResultKt.throwOnFailure(objInvoke);
                            a.c(i4, ExportTaskState.COMPLETED);
                            stateMap.remove(Boxing.boxInt(i4));
                            semaphore3.release();
                            return objInvoke;
                        } catch (Throwable th3) {
                            th = th3;
                            a.c(i4, ExportTaskState.COMPLETED);
                            stateMap.remove(Boxing.boxInt(i4));
                            throw th;
                        }
                    }
                    i2 = templateVideoPackExporter$SlotExportDispatcher$dispatch$1.I$1;
                    int i7 = templateVideoPackExporter$SlotExportDispatcher$dispatch$1.I$0;
                    semaphore = (Semaphore) templateVideoPackExporter$SlotExportDispatcher$dispatch$1.L$2;
                    semaphore2 = (Semaphore) templateVideoPackExporter$SlotExportDispatcher$dispatch$1.L$1;
                    function12 = (Function1) templateVideoPackExporter$SlotExportDispatcher$dispatch$1.L$0;
                    ResultKt.throwOnFailure(objInvoke);
                    i3 = i7;
                    templateVideoPackExporter$SlotExportDispatcher$dispatch$1.L$0 = SpillingKt.nullOutSpilledVariable(function12);
                    templateVideoPackExporter$SlotExportDispatcher$dispatch$1.L$1 = SpillingKt.nullOutSpilledVariable(semaphore2);
                    templateVideoPackExporter$SlotExportDispatcher$dispatch$1.L$2 = semaphore;
                    templateVideoPackExporter$SlotExportDispatcher$dispatch$1.I$0 = i3;
                    templateVideoPackExporter$SlotExportDispatcher$dispatch$1.I$1 = i2;
                    templateVideoPackExporter$SlotExportDispatcher$dispatch$1.I$2 = 0;
                    templateVideoPackExporter$SlotExportDispatcher$dispatch$1.label = 2;
                    objInvoke = function12.invoke(templateVideoPackExporter$SlotExportDispatcher$dispatch$1);
                    if (objInvoke != coroutine_suspended) {
                        i4 = i3;
                        semaphore3 = semaphore;
                        a.c(i4, ExportTaskState.COMPLETED);
                        stateMap.remove(Boxing.boxInt(i4));
                        semaphore3.release();
                        return objInvoke;
                    }
                    return coroutine_suspended;
                } catch (Throwable th4) {
                    th = th4;
                    i4 = i3;
                    a.c(i4, ExportTaskState.COMPLETED);
                    stateMap.remove(Boxing.boxInt(i4));
                    throw th;
                }
                SlotExportDispatcher slotExportDispatcher = a;
                slotExportDispatcher.c(i3, ExportTaskState.READY);
                slotExportDispatcher.c(i3, ExportTaskState.EXPORTING);
            } catch (Throwable th5) {
                th = th5;
                semaphore.release();
                throw th;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r8v0, types: [int] */
        /* JADX WARN: Type inference failed for: r8v1, types: [kotlinx.coroutines.sync.Mutex] */
        /* JADX WARN: Type inference failed for: r8v4 */
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final <T> Object b(int i, @NotNull Function1<? super Continuation<? super T>, ? extends Object> function1, @NotNull Continuation<? super T> continuation) throws Throwable {
            TemplateVideoPackExporter$SlotExportDispatcher$runBatch$1 templateVideoPackExporter$SlotExportDispatcher$runBatch$1;
            Mutex mutex;
            Function1<? super Continuation<? super T>, ? extends Object> function12;
            int i2;
            int i3;
            Throwable th;
            Mutex mutex2;
            if (continuation instanceof TemplateVideoPackExporter$SlotExportDispatcher$runBatch$1) {
                templateVideoPackExporter$SlotExportDispatcher$runBatch$1 = (TemplateVideoPackExporter$SlotExportDispatcher$runBatch$1) continuation;
                int i4 = templateVideoPackExporter$SlotExportDispatcher$runBatch$1.label;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    templateVideoPackExporter$SlotExportDispatcher$runBatch$1.label = i4 - Integer.MIN_VALUE;
                } else {
                    templateVideoPackExporter$SlotExportDispatcher$runBatch$1 = new TemplateVideoPackExporter$SlotExportDispatcher$runBatch$1(this, continuation);
                }
            }
            Object obj = templateVideoPackExporter$SlotExportDispatcher$runBatch$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i5 = templateVideoPackExporter$SlotExportDispatcher$runBatch$1.label;
            try {
                try {
                    if (i5 == 0) {
                        ResultKt.throwOnFailure(obj);
                        mutex = installLock;
                        templateVideoPackExporter$SlotExportDispatcher$runBatch$1.L$0 = function1;
                        templateVideoPackExporter$SlotExportDispatcher$runBatch$1.L$1 = mutex;
                        templateVideoPackExporter$SlotExportDispatcher$runBatch$1.I$0 = i;
                        templateVideoPackExporter$SlotExportDispatcher$runBatch$1.I$1 = 0;
                        templateVideoPackExporter$SlotExportDispatcher$runBatch$1.label = 1;
                        if (mutex.lock(null, templateVideoPackExporter$SlotExportDispatcher$runBatch$1) != coroutine_suspended) {
                            function12 = function1;
                            i2 = 0;
                            i3 = i;
                        }
                        return coroutine_suspended;
                    }
                    if (i5 != 1) {
                        if (i5 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mutex2 = (Mutex) templateVideoPackExporter$SlotExportDispatcher$runBatch$1.L$1;
                        try {
                            ResultKt.throwOnFailure(obj);
                            batch = null;
                            mutex2.unlock(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            batch = null;
                            throw th;
                        }
                    }
                    int i6 = templateVideoPackExporter$SlotExportDispatcher$runBatch$1.I$1;
                    int i7 = templateVideoPackExporter$SlotExportDispatcher$runBatch$1.I$0;
                    Mutex mutex3 = (Mutex) templateVideoPackExporter$SlotExportDispatcher$runBatch$1.L$1;
                    function12 = (Function1) templateVideoPackExporter$SlotExportDispatcher$runBatch$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    i2 = i6;
                    i3 = i7;
                    mutex = mutex3;
                    if (batch != null) {
                        throw new IllegalStateException("slot export batch already open");
                    }
                    batch = SemaphoreKt.Semaphore$default(i3, 0, 2, null);
                    try {
                        templateVideoPackExporter$SlotExportDispatcher$runBatch$1.L$0 = SpillingKt.nullOutSpilledVariable(function12);
                        templateVideoPackExporter$SlotExportDispatcher$runBatch$1.L$1 = mutex;
                        templateVideoPackExporter$SlotExportDispatcher$runBatch$1.I$0 = i3;
                        templateVideoPackExporter$SlotExportDispatcher$runBatch$1.I$1 = i2;
                        templateVideoPackExporter$SlotExportDispatcher$runBatch$1.I$2 = 0;
                        templateVideoPackExporter$SlotExportDispatcher$runBatch$1.label = 2;
                        Object objInvoke = function12.invoke(templateVideoPackExporter$SlotExportDispatcher$runBatch$1);
                        if (objInvoke != coroutine_suspended) {
                            mutex2 = mutex;
                            obj = objInvoke;
                            batch = null;
                            mutex2.unlock(null);
                            return obj;
                        }
                        return coroutine_suspended;
                    } catch (Throwable th3) {
                        th = th3;
                        batch = null;
                        throw th;
                    }
                } catch (Throwable th4) {
                    i = mutex;
                    th = th4;
                    i.unlock(null);
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }

        public final void c(int slotIndex, ExportTaskState state) {
            stateMap.put(Integer.valueOf(slotIndex), state);
            hnp.d("TemplateVideoPackExporter", "slotExport state slot=" + slotIndex + " -> " + state);
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0082\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010\u0014R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b!\u0010\u0014R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\"\u001a\u0004\b#\u0010$R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u001b\u0010'¨\u0006("}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$a;", "", "Ljava/io/File;", "bgDir", "portraitDir", "", "source", "", "retryCount", "sessionRecreateCount", "", "recovered", "", "Lcom/oplus/aiunit/vision/sb7;", "outputs", "<init>", "(Ljava/io/File;Ljava/io/File;Ljava/lang/String;IIZLjava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/io/File;", "()Ljava/io/File;", "b", "c", "Ljava/lang/String;", "f", "d", "I", "e", "Z", "getRecovered", "()Z", "g", "Ljava/util/List;", "()Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter$a, reason: from toString */
    public static final /* data */ class ExportPhaseResult {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final File bgDir;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final File portraitDir;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String source;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int retryCount;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int sessionRecreateCount;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean recovered;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ExportTrackOutput> outputs;

        public ExportPhaseResult(@NotNull File bgDir, @NotNull File portraitDir, @NotNull String source, int i, int i2, boolean z, @NotNull List<ExportTrackOutput> outputs) {
            Intrinsics.checkNotNullParameter(bgDir, "bgDir");
            Intrinsics.checkNotNullParameter(portraitDir, "portraitDir");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(outputs, "outputs");
            this.bgDir = bgDir;
            this.portraitDir = portraitDir;
            this.source = source;
            this.retryCount = i;
            this.sessionRecreateCount = i2;
            this.recovered = z;
            this.outputs = outputs;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final File getBgDir() {
            return this.bgDir;
        }

        @NotNull
        public final List<ExportTrackOutput> b() {
            return this.outputs;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final File getPortraitDir() {
            return this.portraitDir;
        }

        /* renamed from: d, reason: from getter */
        public final int getRetryCount() {
            return this.retryCount;
        }

        /* renamed from: e, reason: from getter */
        public final int getSessionRecreateCount() {
            return this.sessionRecreateCount;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExportPhaseResult)) {
                return false;
            }
            ExportPhaseResult exportPhaseResult = (ExportPhaseResult) other;
            return Intrinsics.areEqual(this.bgDir, exportPhaseResult.bgDir) && Intrinsics.areEqual(this.portraitDir, exportPhaseResult.portraitDir) && Intrinsics.areEqual(this.source, exportPhaseResult.source) && this.retryCount == exportPhaseResult.retryCount && this.sessionRecreateCount == exportPhaseResult.sessionRecreateCount && this.recovered == exportPhaseResult.recovered && Intrinsics.areEqual(this.outputs, exportPhaseResult.outputs);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        public int hashCode() {
            return (((((((((((this.bgDir.hashCode() * 31) + this.portraitDir.hashCode()) * 31) + this.source.hashCode()) * 31) + Integer.hashCode(this.retryCount)) * 31) + Integer.hashCode(this.sessionRecreateCount)) * 31) + Boolean.hashCode(this.recovered)) * 31) + this.outputs.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExportPhaseResult(bgDir=" + this.bgDir + ", portraitDir=" + this.portraitDir + ", source=" + this.source + ", retryCount=" + this.retryCount + ", sessionRecreateCount=" + this.sessionRecreateCount + ", recovered=" + this.recovered + ", outputs=" + this.outputs + ")";
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$d;", "", "", "slotRelativeDir", "", "bgRelativePaths", "portraitRelativePaths", "", "frameSpacingMs", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getSlotRelativeDir", "b", "Ljava/util/List;", "()Ljava/util/List;", "c", "d", "I", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter$d, reason: from toString */
    public static final /* data */ class VideoSequencePackResult {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String slotRelativeDir;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> bgRelativePaths;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> portraitRelativePaths;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int frameSpacingMs;

        public VideoSequencePackResult(@NotNull String slotRelativeDir, @NotNull List<String> bgRelativePaths, @NotNull List<String> portraitRelativePaths, int i) {
            Intrinsics.checkNotNullParameter(slotRelativeDir, "slotRelativeDir");
            Intrinsics.checkNotNullParameter(bgRelativePaths, "bgRelativePaths");
            Intrinsics.checkNotNullParameter(portraitRelativePaths, "portraitRelativePaths");
            this.slotRelativeDir = slotRelativeDir;
            this.bgRelativePaths = bgRelativePaths;
            this.portraitRelativePaths = portraitRelativePaths;
            this.frameSpacingMs = i;
        }

        @NotNull
        public final List<String> a() {
            return this.bgRelativePaths;
        }

        /* renamed from: b, reason: from getter */
        public final int getFrameSpacingMs() {
            return this.frameSpacingMs;
        }

        @NotNull
        public final List<String> c() {
            return this.portraitRelativePaths;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VideoSequencePackResult)) {
                return false;
            }
            VideoSequencePackResult videoSequencePackResult = (VideoSequencePackResult) other;
            return Intrinsics.areEqual(this.slotRelativeDir, videoSequencePackResult.slotRelativeDir) && Intrinsics.areEqual(this.bgRelativePaths, videoSequencePackResult.bgRelativePaths) && Intrinsics.areEqual(this.portraitRelativePaths, videoSequencePackResult.portraitRelativePaths) && this.frameSpacingMs == videoSequencePackResult.frameSpacingMs;
        }

        public int hashCode() {
            return (((((this.slotRelativeDir.hashCode() * 31) + this.bgRelativePaths.hashCode()) * 31) + this.portraitRelativePaths.hashCode()) * 31) + Integer.hashCode(this.frameSpacingMs);
        }

        @NotNull
        public String toString() {
            return "VideoSequencePackResult(slotRelativeDir=" + this.slotRelativeDir + ", bgRelativePaths=" + this.bgRelativePaths + ", portraitRelativePaths=" + this.portraitRelativePaths + ", frameSpacingMs=" + this.frameSpacingMs + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class e {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ExportImageFormat.values().length];
            try {
                iArr[ExportImageFormat.JPEG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExportImageFormat.WEBP_LOSSY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExportImageFormat.PNG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Bitmap.CompressFormat.values().length];
            try {
                iArr2[Bitmap.CompressFormat.JPEG.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[Bitmap.CompressFormat.WEBP.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 TemplateVideoPackExporter.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter\n*L\n1#1,328:1\n1801#2:329\n*E\n"})
    public static final class f<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(((File) t).getName(), ((File) t2).getName());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 TemplateVideoPackExporter.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter\n*L\n1#1,328:1\n1755#2:329\n*E\n"})
    public static final class g<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(((File) t).getName(), ((File) t2).getName());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 TemplateVideoPackExporter.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter\n*L\n1#1,328:1\n1854#2:329\n*E\n"})
    public static final class h<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(((File) t).getName(), ((File) t2).getName());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 TemplateVideoPackExporter.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter\n*L\n1#1,328:1\n1205#2:329\n*E\n"})
    public static final class i<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(((File) t).getName(), ((File) t2).getName());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String E(TemplateVideoPackExporter templateVideoPackExporter, PackDepthSplitLayout packDepthSplitLayout, File file, File file2, List list, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            list = CollectionsKt.emptyList();
        }
        return templateVideoPackExporter.D(packDepthSplitLayout, file, file2, list);
    }

    public static /* synthetic */ boolean c0(TemplateVideoPackExporter templateVideoPackExporter, File file, File file2, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return templateVideoPackExporter.b0(file, file2, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void i0(TemplateVideoPackExporter templateVideoPackExporter, int i2, PackDepthSplitLayout packDepthSplitLayout, File file, File file2, int i3, int i4, boolean z, boolean z2, List list, List list2, int i5, Object obj) {
        if ((i5 & 64) != 0) {
            z = false;
        }
        if ((i5 & 128) != 0) {
            z2 = false;
        }
        if ((i5 & 256) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i5 & 512) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        templateVideoPackExporter.h0(i2, packDepthSplitLayout, file, file2, i3, i4, z, z2, list, list2);
    }

    public static /* synthetic */ Bitmap s(TemplateVideoPackExporter templateVideoPackExporter, d.SlotOverlayBundle slotOverlayBundle, int i2, int i3, boolean z, boolean z2, int i4, Object obj) {
        if ((i4 & 8) != 0) {
            z = true;
        }
        if ((i4 & 16) != 0) {
            z2 = true;
        }
        return templateVideoPackExporter.r(slotOverlayBundle, i2, i3, z, z2);
    }

    public static /* synthetic */ List u(TemplateVideoPackExporter templateVideoPackExporter, File file, File file2, File file3, String str, int i2, Integer num, int i3, Object obj) {
        if ((i3 & 32) != 0) {
            num = null;
        }
        return templateVideoPackExporter.t(file, file2, file3, str, i2, num);
    }

    public static /* synthetic */ List x(TemplateVideoPackExporter templateVideoPackExporter, File file, File file2, File file3, String str, String str2, Integer num, boolean z, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            str2 = null;
        }
        if ((i2 & 32) != 0) {
            num = null;
        }
        if ((i2 & 64) != 0) {
            z = false;
        }
        return templateVideoPackExporter.w(file, file2, file3, str, str2, num, z);
    }

    public final List<String> A(SlotDepthExport depth, TemplateImageItem item, int slotIndex, File packRootFile, String slotRel) {
        File file = new File(packRootFile, slotRel + "/bg");
        if (R(depth.getBgDir())) {
            return t(depth.getBgDir(), file, packRootFile, "bg", slotIndex, S(depth, item) ? 1 : null);
        }
        throw new IllegalStateException("video bg export empty slot=" + slotIndex + " dir=" + depth.getBgDir().getAbsolutePath() + " dof=" + depth.getDofEnabled() + " layout=" + depth.getLayout() + " (no portrait fallback / no bake shade)");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x012b A[EDGE_INSN: B:22:0x012b->B:43:0x017f BREAK  A[LOOP:1: B:32:0x0153->B:70:?]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x012d  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final VideoSequencePackResult B(@NotNull Context context, @NotNull SlotDepthExport depth, @NotNull TemplateImageItem item, int slotIndex, @NotNull String packRoot, boolean slotContentOnBackground, @Nullable PackLayerAssignment assignment, @Nullable d.SlotOverlayBundle overlayBundle) {
        boolean z;
        boolean z2;
        String str;
        List<String> listV;
        String str2;
        List<String> list;
        String str3;
        boolean z3;
        List listEmptyList;
        int i2 = slotIndex;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(depth, "depth");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(packRoot, "packRoot");
        File file = new File(packRoot);
        String strK0 = k0(i2);
        File file2 = new File(file, strK0);
        if (file2.exists()) {
            hnp.d("TemplateVideoPackExporter", "cleanVideoSlotDir before copy slot=" + i2 + " deleted=" + FilesKt.deleteRecursively(file2) + " path=" + file2.getAbsolutePath());
        }
        b bVar = b.a;
        if (bVar.k(item, depth)) {
            if (!R(depth.getBgDir())) {
                throw new IllegalStateException("frameSplitDepthOff video bg empty slot=" + i2 + " dir=" + depth.getBgDir().getAbsolutePath());
            }
            List listU = u(this, depth.getBgDir(), new File(file, strK0 + "/bg"), file, "bg", i2, null, 32, null);
            List<String> listJ = r78.a.j(item, file, strK0);
            int iF0 = f0(depth.getTimeRange().getFps());
            hnp.d("TemplateVideoPackExporter", "copyVideoSequenceToPack frameSplitDepthOff slot=" + i2 + " bgSource=bgDir bgFrames=" + listU.size() + " portraitFrames=" + listJ.size() + " spacingMs=" + iF0);
            return new VideoSequencePackResult(strK0, listU, listJ, iF0);
        }
        boolean z4 = assignment != null && r3e.a.d(assignment) == MainContentExportTrack.BACKGROUND;
        if (assignment != null) {
            if (!assignment.b().isEmpty()) {
                z = true;
                break;
            }
            z = false;
        } else if (!depth.f().isEmpty()) {
            List<ExportTrackOutput> listF = depth.f();
            if (!(listF instanceof Collection) || !listF.isEmpty()) {
                Iterator<T> it = listF.iterator();
                while (it.hasNext()) {
                    if (((ExportTrackOutput) it.next()).getTrack() == ExportFrameTrack.BACKGROUND) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
        } else if (bVar.a(depth.getLayout()) || R(depth.getBgDir()) || z4) {
        }
        if (z) {
            z2 = z;
            listV = A(depth, item, i2, file, strK0);
            str = strK0;
            i2 = i2;
            file = file;
        } else {
            z2 = z;
            str = strK0;
            listV = v(depth.getBgDir(), new File(file, str + "/bg"), file, i2);
        }
        List<String> list2 = listV;
        boolean zE = assignment != null ? assignment.e() : true;
        if (!zE) {
            listEmptyList = CollectionsKt.emptyList();
            str2 = str;
            list = list2;
            str3 = " bgFrames=";
            z3 = zE;
        } else if (R(depth.getPortraitDir())) {
            str2 = str;
            list = list2;
            str3 = " bgFrames=";
            z3 = zE;
            listEmptyList = u(this, depth.getPortraitDir(), new File(file, str + "/portrait"), file, "portrait", i2, null, 32, null);
        } else {
            str2 = str;
            list = list2;
            str3 = " bgFrames=";
            z3 = zE;
            if (slotContentOnBackground && !list.isEmpty()) {
                hnp.d("TemplateVideoPackExporter", "copyVideoSequenceToPack skip blank portrait placeholders slot=" + i2 + str3 + list.size());
            }
            listEmptyList = CollectionsKt.emptyList();
        }
        int iF02 = f0(depth.getTimeRange().getFps());
        int size = list.size();
        int size2 = listEmptyList.size();
        List<ExportTrackOutput> listF2 = depth.f();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listF2, 10));
        Iterator it2 = listF2.iterator();
        while (it2.hasNext()) {
            ExportTrackOutput exportTrackOutput = (ExportTrackOutput) it2.next();
            Iterator it3 = it2;
            arrayList.add(exportTrackOutput.getTrack() + ":" + exportTrackOutput.getBase() + ":" + exportTrackOutput.getFrameCount());
            it2 = it3;
            listEmptyList = listEmptyList;
        }
        List list3 = listEmptyList;
        hnp.d("TemplateVideoPackExporter", "copyVideoSequenceToPack slot=" + i2 + str3 + size + " portraitFrames=" + size2 + " dual=" + z3 + " mainOnBg=" + z4 + " needBg=" + z2 + " sdkOutputs=" + arrayList + " spacingMs=" + iF02);
        return new VideoSequencePackResult(str2, list, list3, iF02);
    }

    public final Pair<Integer, Integer> C(File file) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        if (i2 <= 0 || i3 <= 0) {
            return null;
        }
        return TuplesKt.to(Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public final String D(PackDepthSplitLayout sdkLayout, File bgDir, File portraitDir, List<ExportTrackOutput> outputs) {
        boolean zA;
        String str;
        String str2;
        boolean z = true;
        if (outputs.isEmpty()) {
            zA = b.a.a(sdkLayout);
        } else {
            List<ExportTrackOutput> list = outputs;
            if ((list instanceof Collection) && list.isEmpty()) {
                zA = false;
            } else {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((ExportTrackOutput) it.next()).getTrack() == ExportFrameTrack.BACKGROUND) {
                        zA = true;
                        break;
                    }
                }
                zA = false;
            }
        }
        if (!outputs.isEmpty()) {
            List<ExportTrackOutput> list2 = outputs;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                z = false;
            } else {
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (((ExportTrackOutput) it2.next()).getTrack() == ExportFrameTrack.PORTRAIT) {
                        break;
                    }
                }
                z = false;
            }
        }
        if (zA) {
            str = "bg=" + F(bgDir);
        } else {
            str = "bg=skipped";
        }
        if (z) {
            str2 = "portrait=" + F(portraitDir);
        } else {
            str2 = "portrait=skipped";
        }
        return str + " " + str2;
    }

    public final String F(File dir) {
        File fileO = O(dir);
        if (fileO == null) {
            return "missing";
        }
        Pair<Integer, Integer> pairC = C(fileO);
        if (pairC == null) {
            return "decodeFailed";
        }
        return pairC.getFirst() + "x" + pairC.getSecond() + " bytes=" + fileO.length();
    }

    public final Bitmap G(Bitmap bitmap, int width, int height) {
        if (bitmap.getWidth() == width && bitmap.getHeight() == height) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        return bitmapCreateScaledBitmap;
    }

    @Nullable
    public final Object H(@NotNull Context context, @NotNull List<TemplateImageItem> list, @NotNull List<TemplateImageItem> list2, @NotNull TemplateImageItem templateImageItem, int i2, int i3, @Nullable String str, @NotNull String str2, @Nullable d.SlotOverlayBundle slotOverlayBundle, @NotNull Continuation<? super SlotDepthExport> continuation) {
        return SlotExportDispatcher.a.b(Integer.MAX_VALUE, new TemplateVideoPackExporter$exportMultiSlotLayers$2(list, list2, str2, templateImageItem, i2, i3, str, slotOverlayBundle, null), continuation);
    }

    public final Object I(List<TemplateImageItem> list, List<TemplateImageItem> list2, TemplateImageItem templateImageItem, int i2, int i3, PackDepthSplitLayout packDepthSplitLayout, String str, File file, d.SlotOverlayBundle slotOverlayBundle, Continuation<? super SlotDepthExport> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TemplateVideoPackExporter$exportMultiSlotViaCpu$2(i2, i3, list, list2, slotOverlayBundle, file, packDepthSplitLayout, null), continuation);
    }

    @Nullable
    public final Object J(@NotNull Context context, @NotNull List<TemplateImageItem> list, @NotNull List<TemplateImageItem> list2, @NotNull TemplateImageItem templateImageItem, int i2, int i3, @Nullable String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable kym kymVar, @Nullable d.SlotOverlayBundle slotOverlayBundle, boolean z, @NotNull OverlayScene overlayScene, @Nullable ExportImageFormat exportImageFormat, @NotNull Continuation<? super SlotDepthExport> continuation) {
        return e0(context, list, i2, i3, new TemplateVideoPackExporter$exportMultiVideoSlotLayers$2(list, overlayScene, z, str2, str3, list2, i2, i3, templateImageItem, context, slotOverlayBundle, exportImageFormat, null), continuation);
    }

    @Nullable
    public final Object L(@NotNull Context context, @NotNull TemplateImageItem templateImageItem, int i2, int i3, int i4, @NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable kym kymVar, @Nullable d.SlotOverlayBundle slotOverlayBundle, boolean z, @NotNull OverlayScene overlayScene, boolean z2, @Nullable ExportImageFormat exportImageFormat, @NotNull Continuation<? super SlotDepthExport> continuation) {
        return SlotExportDispatcher.a.a(i2, new TemplateVideoPackExporter$exportSlotLayers$2(templateImageItem, overlayScene, z, str, str2, i2, str3, context, i3, i4, slotOverlayBundle, z2, kymVar, exportImageFormat, null), continuation);
    }

    public final Object N(Context context, TemplateImageItem templateImageItem, int i2, int i3, int i4, PackDepthSplitLayout packDepthSplitLayout, File file, d.SlotOverlayBundle slotOverlayBundle, String str, String str2, boolean z, Continuation<? super SlotDepthExport> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TemplateVideoPackExporter$exportStaticSlotViaCpu$2(i3, i4, templateImageItem, i2, str, str2, context, z, slotOverlayBundle, file, packDepthSplitLayout, null), continuation);
    }

    public final File O(File dir) {
        return (File) CollectionsKt.firstOrNull((List) T(dir));
    }

    public final long P() {
        return C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
    }

    public final boolean Q(File dir) {
        File[] fileArrListFiles;
        if (dir.exists() && dir.isDirectory() && (fileArrListFiles = dir.listFiles()) != null) {
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (!StringsKt.endsWith(name, ".png", true)) {
                        String name2 = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        if (!StringsKt.endsWith(name2, ".jpg", true)) {
                            String name3 = file.getName();
                            Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                            if (!StringsKt.endsWith(name3, ".jpeg", true)) {
                                String name4 = file.getName();
                                Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
                                if (StringsKt.endsWith(name4, ".webp", true)) {
                                }
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean R(File dir) {
        if (dir == null) {
            return false;
        }
        return !T(dir).isEmpty();
    }

    public final boolean S(SlotDepthExport depth, TemplateImageItem item) {
        return b.a.q(item, depth.getIsVideo());
    }

    public final List<File> T(File dir) {
        if (!dir.exists() || !dir.isDirectory()) {
            return CollectionsKt.emptyList();
        }
        File[] fileArrListFiles = dir.listFiles();
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList();
            for (File file : fileArrListFiles) {
                if (file.isFile() && file.length() > 0) {
                    Intrinsics.checkNotNull(file);
                    if (StringsKt.equals(FilesKt.getExtension(file), "png", true) || StringsKt.equals(FilesKt.getExtension(file), "jpg", true) || StringsKt.equals(FilesKt.getExtension(file), "jpeg", true) || StringsKt.equals(FilesKt.getExtension(file), "webp", true)) {
                        arrayList.add(file);
                    }
                }
            }
            List<File> listSortedWith = CollectionsKt.sortedWith(arrayList, new i());
            if (listSortedWith != null) {
                return listSortedWith;
            }
        }
        return CollectionsKt.emptyList();
    }

    public final void U(File outputRoot) {
        if (outputRoot.exists()) {
            FilesKt.deleteRecursively(outputRoot);
        }
        outputRoot.mkdirs();
    }

    public final String V(PackDepthSplitLayout layout, TemplateImageItem item, List<ExportTrackOutput> outputs) {
        if (outputs.isEmpty()) {
            return b.a.b(PackLayer.BACKGROUND, layout, item);
        }
        List<ExportTrackOutput> list = outputs;
        if ((list instanceof Collection) && list.isEmpty()) {
            return "none";
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((ExportTrackOutput) it.next()).getTrack() == ExportFrameTrack.BACKGROUND) {
                return "bg";
            }
        }
        return "none";
    }

    public final PackDepthSplitLayout W(TemplateImageItem item, PackDepthSplitLayout sdkLayout, File bgDir, File portraitDir) {
        if (item.isVideoSlot() && !item.getDofEnabled()) {
            b bVar = b.a;
            if (bVar.a(sdkLayout) && !R(bgDir) && R(portraitDir) && !bVar.a(sdkLayout)) {
                return PackDepthSplitLayout.DEPTH_OFF_MASKED_SINGLE;
            }
        }
        return sdkLayout;
    }

    public final long X(String videoPath) {
        return RangesKt.coerceIn(hho.a.b(videoPath, 100L, 24), 100L, P());
    }

    public final File Y(SlotDepthExport depth, TemplateImageItem item, boolean exportMultiFrame, boolean preferPortraitAsBgFallback) {
        if (!exportMultiFrame) {
            return Q(depth.getBgDir()) ? depth.getBgDir() : (preferPortraitAsBgFallback && !item.getDofEnabled() && Q(depth.getPortraitDir())) ? depth.getPortraitDir() : depth.getBgDir();
        }
        File fileG = b.a.g(PackLayer.BACKGROUND, depth.getLayout(), item, depth.getBgDir(), depth.getPortraitDir());
        return fileG == null ? depth.getBgDir() : fileG;
    }

    public final File Z(File packRootFile, int slotIndex, boolean exportMultiFrame) {
        if (exportMultiFrame) {
            return new File(packRootFile, g0(slotIndex));
        }
        q1n q1nVar = q1n.a;
        String absolutePath = packRootFile.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return q1nVar.k(absolutePath);
    }

    public final String a0(TemplateImageItem item, String templateTempDirPath, String packRoot) {
        return m3n.a.l(item.getSourceUri(), templateTempDirPath, packRoot);
    }

    public final boolean b0(File source, File target, boolean useStandardJpeg422) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(source.getAbsolutePath());
        if (bitmapDecodeFile == null) {
            hnp.g("TemplateVideoPackExporter", "rewritePackFrameAsDisplayP3 decode failed: " + source.getAbsolutePath());
            return false;
        }
        try {
            String name = target.getName();
            Intrinsics.checkNotNull(name);
            Bitmap.CompressFormat compressFormat = (StringsKt.endsWith(name, ".jpg", true) || StringsKt.endsWith(name, ".jpeg", true)) ? Bitmap.CompressFormat.JPEG : StringsKt.endsWith(name, ".webp", true) ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.PNG;
            int i2 = e.$EnumSwitchMapping$1[compressFormat.ordinal()];
            int i3 = 95;
            if (i2 != 1 && i2 != 2) {
                i3 = 100;
            }
            File parentFile = target.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            boolean zO = in1.O(bitmapDecodeFile, target.getAbsolutePath(), compressFormat, i3, useStandardJpeg422);
            if (!bitmapDecodeFile.isRecycled()) {
                bitmapDecodeFile.recycle();
            }
            return zO;
        } catch (Throwable th) {
            if (!bitmapDecodeFile.isRecycled()) {
                bitmapDecodeFile.recycle();
            }
            throw th;
        }
    }

    public final Object d0(Context context, TemplateImageItem templateImageItem, int i2, int i3, int i4, boolean z, File file, ExportTimeRange exportTimeRange, kym kymVar, d.SlotOverlayBundle slotOverlayBundle, boolean z2, OverlayScene overlayScene, VideoPackExportStageTimer videoPackExportStageTimer, ExportImageFormat exportImageFormat, boolean z3, Continuation<? super ExportPhaseResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TemplateVideoPackExporter$runExportSession$2(kymVar, i2, templateImageItem, videoPackExportStageTimer, overlayScene, z, z2, file, context, i3, i4, exportTimeRange, slotOverlayBundle, exportImageFormat, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0107 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0108 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <T> Object e0(@NotNull Context context, @NotNull List<TemplateImageItem> list, int i2, int i3, @NotNull Function1<? super Continuation<? super T>, ? extends Object> function1, @NotNull Continuation<? super T> continuation) throws Throwable {
        TemplateVideoPackExporter$runMeasuredExportBatch$1 templateVideoPackExporter$runMeasuredExportBatch$1;
        List<Uri> list2;
        Context context2;
        int iIntValue;
        if (continuation instanceof TemplateVideoPackExporter$runMeasuredExportBatch$1) {
            templateVideoPackExporter$runMeasuredExportBatch$1 = (TemplateVideoPackExporter$runMeasuredExportBatch$1) continuation;
            int i4 = templateVideoPackExporter$runMeasuredExportBatch$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                templateVideoPackExporter$runMeasuredExportBatch$1.label = i4 - Integer.MIN_VALUE;
            } else {
                templateVideoPackExporter$runMeasuredExportBatch$1 = new TemplateVideoPackExporter$runMeasuredExportBatch$1(this, continuation);
            }
        }
        Object obj = templateVideoPackExporter$runMeasuredExportBatch$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = templateVideoPackExporter$runMeasuredExportBatch$1.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            List<TemplateImageItem> list3 = list;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                Iterator<T> it = list3.iterator();
                while (it.hasNext()) {
                    if (((TemplateImageItem) it.next()).isVideoSlot()) {
                        List<Uri> listI = TemplateMultiStandaloneExport.a.i(context, list, i2, i3);
                        AvcDecoderConcurrency avcDecoderConcurrency = AvcDecoderConcurrency.a;
                        templateVideoPackExporter$runMeasuredExportBatch$1.L$0 = SpillingKt.nullOutSpilledVariable(context);
                        templateVideoPackExporter$runMeasuredExportBatch$1.L$1 = SpillingKt.nullOutSpilledVariable(list);
                        templateVideoPackExporter$runMeasuredExportBatch$1.L$2 = function1;
                        templateVideoPackExporter$runMeasuredExportBatch$1.L$3 = listI;
                        templateVideoPackExporter$runMeasuredExportBatch$1.I$0 = i2;
                        templateVideoPackExporter$runMeasuredExportBatch$1.I$1 = i3;
                        templateVideoPackExporter$runMeasuredExportBatch$1.label = 1;
                        Object objH = avcDecoderConcurrency.h(context, listI, templateVideoPackExporter$runMeasuredExportBatch$1);
                        if (objH != coroutine_suspended) {
                            list2 = listI;
                            obj = objH;
                            context2 = context;
                        }
                    }
                }
            }
            hnp.d("TemplateVideoPackExporter", "slot export batch no avc probe videos=0");
            iIntValue = Integer.MAX_VALUE;
            SlotExportDispatcher slotExportDispatcher = SlotExportDispatcher.a;
            templateVideoPackExporter$runMeasuredExportBatch$1.L$0 = SpillingKt.nullOutSpilledVariable(context);
            templateVideoPackExporter$runMeasuredExportBatch$1.L$1 = SpillingKt.nullOutSpilledVariable(list);
            templateVideoPackExporter$runMeasuredExportBatch$1.L$2 = SpillingKt.nullOutSpilledVariable(function1);
            templateVideoPackExporter$runMeasuredExportBatch$1.L$3 = null;
            templateVideoPackExporter$runMeasuredExportBatch$1.I$0 = i2;
            templateVideoPackExporter$runMeasuredExportBatch$1.I$1 = i3;
            templateVideoPackExporter$runMeasuredExportBatch$1.I$2 = iIntValue;
            templateVideoPackExporter$runMeasuredExportBatch$1.label = 2;
            Object objB = slotExportDispatcher.b(iIntValue, function1, templateVideoPackExporter$runMeasuredExportBatch$1);
            return objB != coroutine_suspended ? coroutine_suspended : objB;
        }
        if (i5 != 1) {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        i3 = templateVideoPackExporter$runMeasuredExportBatch$1.I$1;
        i2 = templateVideoPackExporter$runMeasuredExportBatch$1.I$0;
        list2 = (List) templateVideoPackExporter$runMeasuredExportBatch$1.L$3;
        function1 = (Function1) templateVideoPackExporter$runMeasuredExportBatch$1.L$2;
        list = (List) templateVideoPackExporter$runMeasuredExportBatch$1.L$1;
        context2 = (Context) templateVideoPackExporter$runMeasuredExportBatch$1.L$0;
        ResultKt.throwOnFailure(obj);
        Number number = (Number) obj;
        hnp.d("TemplateVideoPackExporter", "slot export batch probe permits=" + number.intValue() + " files=" + list2.size());
        iIntValue = number.intValue();
        context = context2;
        SlotExportDispatcher slotExportDispatcher2 = SlotExportDispatcher.a;
        templateVideoPackExporter$runMeasuredExportBatch$1.L$0 = SpillingKt.nullOutSpilledVariable(context);
        templateVideoPackExporter$runMeasuredExportBatch$1.L$1 = SpillingKt.nullOutSpilledVariable(list);
        templateVideoPackExporter$runMeasuredExportBatch$1.L$2 = SpillingKt.nullOutSpilledVariable(function1);
        templateVideoPackExporter$runMeasuredExportBatch$1.L$3 = null;
        templateVideoPackExporter$runMeasuredExportBatch$1.I$0 = i2;
        templateVideoPackExporter$runMeasuredExportBatch$1.I$1 = i3;
        templateVideoPackExporter$runMeasuredExportBatch$1.I$2 = iIntValue;
        templateVideoPackExporter$runMeasuredExportBatch$1.label = 2;
        Object objB2 = slotExportDispatcher2.b(iIntValue, function1, templateVideoPackExporter$runMeasuredExportBatch$1);
        if (objB2 != coroutine_suspended) {
        }
    }

    public final int f0(int fps) {
        return RangesKt.coerceAtLeast((int) (1000.0f / RangesKt.coerceAtLeast(fps, 1)), 1);
    }

    @NotNull
    public final String g0(int slotIndex) {
        return q1n.a.O(slotIndex);
    }

    public final void h0(int slotIndex, PackDepthSplitLayout sdkLayout, File bgDir, File portraitDir, int expectedWidth, int expectedHeight, boolean isVideo, boolean videoContentOnBackground, List<? extends ExportFrameTrack> requestedTracks, List<ExportTrackOutput> outputs) {
        if (isVideo) {
            if (!requestedTracks.isEmpty()) {
                j0(slotIndex, requestedTracks, outputs);
                return;
            }
            if (!videoContentOnBackground) {
                bgDir = portraitDir;
            }
            String str = videoContentOnBackground ? "bg" : "portrait";
            if (T(bgDir).size() > 0) {
                return;
            }
            throw new IllegalStateException("slot=" + slotIndex + " " + str + " missing exported frames");
        }
    }

    public final void j0(int slotIndex, List<? extends ExportFrameTrack> requestedTracks, List<ExportTrackOutput> outputs) {
        Object next;
        ArrayList arrayList = new ArrayList();
        for (Object obj : requestedTracks) {
            ExportFrameTrack exportFrameTrack = (ExportFrameTrack) obj;
            Iterator<T> it = outputs.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((ExportTrackOutput) next).getTrack() == exportFrameTrack) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ExportTrackOutput exportTrackOutput = (ExportTrackOutput) next;
            if (exportTrackOutput == null || a.T(exportTrackOutput.getFrameDir()).isEmpty()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        List<ExportTrackOutput> list = outputs;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((ExportTrackOutput) it2.next()).getTrack());
        }
        throw new IllegalStateException("slot=" + slotIndex + " tracks missing exported frames=" + arrayList + " requested=" + requestedTracks + " reported=" + arrayList2);
    }

    @NotNull
    public final String k0(int slotIndex) {
        return "images/slot_" + slotIndex + "/video";
    }

    public final void l0(File dir, Bitmap bitmap, int width, int height) throws Throwable {
        dir.mkdirs();
        Bitmap bitmapG = G(bitmap, width, height);
        in1.K(bitmapG, new File(dir, "frame_000000.png").getAbsolutePath());
        if (bitmapG == bitmap || bitmapG.isRecycled()) {
            return;
        }
        bitmapG.recycle();
    }

    public final Pair<File, File> m0(File outputRoot, PackDepthSplitLayout sdkLayout, Bitmap bgBitmap, Bitmap portraitBitmap, int width, int height) throws Throwable {
        File file = new File(outputRoot, "bg");
        File file2 = new File(outputRoot, "portrait");
        file.mkdirs();
        file2.mkdirs();
        if (bgBitmap != null) {
            l0(file, bgBitmap, width, height);
        } else if (b.a.a(sdkLayout)) {
            throw new IllegalStateException("cpu static bg missing layout=" + sdkLayout);
        }
        if (portraitBitmap != null) {
            a.l0(file2, portraitBitmap, width, height);
        }
        return TuplesKt.to(file, file2);
    }

    public final Pair<File, File> n0(File outputRoot, Bitmap mergedBitmap, int width, int height, PackDepthSplitLayout sdkLayout) throws Throwable {
        File file = new File(outputRoot, "bg");
        File file2 = new File(outputRoot, "portrait");
        file.mkdirs();
        file2.mkdirs();
        if (b.a.a(sdkLayout)) {
            l0(file, mergedBitmap, width, height);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            bitmapCreateBitmap.eraseColor(0);
            l0(file2, bitmapCreateBitmap, 1, 1);
            if (!bitmapCreateBitmap.isRecycled()) {
                bitmapCreateBitmap.recycle();
            }
        } else {
            l0(file2, mergedBitmap, width, height);
        }
        return TuplesKt.to(file, file2);
    }

    public final boolean o0(File sourceDir, File packRootFile, int slotIndex, TemplateStickerLayer sticker) {
        File fileO;
        Bitmap bitmap = sticker.getBitmap();
        if (bitmap.isRecycled()) {
            bitmap = null;
        }
        if (bitmap == null || (fileO = O(sourceDir)) == null) {
            return false;
        }
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(fileO.getAbsolutePath());
        if (bitmapDecodeFile == null) {
            hnp.g("TemplateVideoPackExporter", "kit bg decode failed slot=" + slotIndex + " path=" + fileO.getAbsolutePath());
            return false;
        }
        try {
            Bitmap bitmapV = in1.v(bitmapDecodeFile, bitmap);
            if (bitmapV == null) {
                return false;
            }
            q1n q1nVar = q1n.a;
            String absolutePath = packRootFile.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            File file = new File(q1nVar.k(absolutePath), q1nVar.f(slotIndex));
            try {
                boolean zO = in1.O(bitmapV, file.getAbsolutePath(), Bitmap.CompressFormat.JPEG, 95, true);
                hnp.d("TemplateVideoPackExporter", "kit bg with sticker slot=" + slotIndex + " written=" + zO + " source=" + fileO.getName() + " dest=" + file.getAbsolutePath());
                return zO;
            } finally {
                if (!bitmapV.isRecycled()) {
                    bitmapV.recycle();
                }
            }
        } finally {
            if (!bitmapDecodeFile.isRecycled()) {
                bitmapDecodeFile.recycle();
            }
        }
    }

    public final ExportTimeRange p(String templateTempDirPath, String packRoot, List<TemplateImageItem> videoItems) {
        ArrayList arrayList = new ArrayList();
        for (TemplateImageItem templateImageItem : videoItems) {
            TemplateVideoPackExporter templateVideoPackExporter = a;
            String strA0 = templateVideoPackExporter.a0(templateImageItem, templateTempDirPath, packRoot);
            Long lValueOf = strA0 != null ? Long.valueOf(templateVideoPackExporter.X(strA0)) : null;
            if (lValueOf != null) {
                arrayList.add(lValueOf);
            }
        }
        Long l = (Long) CollectionsKt.maxOrNull((Iterable) arrayList);
        return new ExportTimeRange(0L, Long.valueOf(l != null ? l.longValue() : 100L), 24);
    }

    public final ExportTimeRange q(String videoPath) {
        return new ExportTimeRange(0L, Long.valueOf(X(videoPath)), 24);
    }

    public final Bitmap r(d.SlotOverlayBundle overlayBundle, int width, int height, boolean includeTimeBg, boolean includeSticker) {
        Bitmap bitmapB = c.a.b(null, overlayBundle, width, height, includeSticker);
        if (bitmapB == null) {
            bitmapB = Bitmap.createBitmap(RangesKt.coerceAtLeast(width, 1), RangesKt.coerceAtLeast(height, 1), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapB, "createBitmap(...)");
        }
        TemplateTimeState time = overlayBundle.getTime();
        if (!includeTimeBg || time == null) {
            return bitmapB;
        }
        gdn gdnVar = gdn.a;
        if (gdnVar.b(time) == null) {
            return bitmapB;
        }
        Bitmap bitmapA = gdnVar.a(bitmapB, time, width, height);
        hnp.d("TemplateVideoPackExporter", "composeExportableForegroundOverlay timeBg baked onto fg " + width + "x" + height);
        return bitmapA;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<String> t(File sourceDir, File targetDir, File packRootFile, String layerLabel, int slotIndex, Integer maxFrames) {
        List listTake;
        if (!sourceDir.exists() || !sourceDir.isDirectory()) {
            throw new IllegalStateException("video " + layerLabel + " export empty slot=" + slotIndex + " dir=" + sourceDir.getAbsolutePath());
        }
        File[] fileArrListFiles = sourceDir.listFiles();
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList();
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (!StringsKt.endsWith(name, ".png", true)) {
                        String name2 = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        if (!StringsKt.endsWith(name2, ".jpg", true)) {
                            String name3 = file.getName();
                            Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                            if (!StringsKt.endsWith(name3, ".jpeg", true)) {
                                String name4 = file.getName();
                                Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
                                if (StringsKt.endsWith(name4, ".webp", true)) {
                                    arrayList.add(file);
                                }
                            }
                        }
                    }
                }
            }
            listTake = CollectionsKt.sortedWith(arrayList, new f());
        } else {
            listTake = null;
        }
        if (listTake == null) {
            listTake = CollectionsKt.emptyList();
        }
        if (maxFrames != null) {
            listTake = CollectionsKt.take(listTake, maxFrames.intValue());
        }
        if (listTake.isEmpty()) {
            throw new IllegalStateException("video " + layerLabel + " export empty slot=" + slotIndex + " dir=" + sourceDir.getAbsolutePath());
        }
        targetDir.mkdirs();
        List<File> list = listTake;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (File file2 : list) {
            File file3 = new File(targetDir, file2.getName());
            TemplateVideoPackExporter templateVideoPackExporter = a;
            Intrinsics.checkNotNull(file2);
            if (!c0(templateVideoPackExporter, file2, file3, false, 4, null)) {
                throw new IllegalStateException("video " + layerLabel + " P3 rewrite failed slot=" + slotIndex + " " + file2.getAbsolutePath() + " -> " + file3.getAbsolutePath());
            }
            String path = FilesKt.relativeTo(new File(targetDir, file2.getName()), packRootFile).getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            arrayList2.add(StringsKt.replace$default(path, AbstractJsonLexerKt.STRING_ESC, '/', false, 4, (Object) null));
        }
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<String> v(File sourceDir, File targetDir, File packRootFile, int slotIndex) {
        List listEmptyList;
        if (!sourceDir.exists() || !sourceDir.isDirectory()) {
            return CollectionsKt.emptyList();
        }
        File[] fileArrListFiles = sourceDir.listFiles();
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList();
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (!StringsKt.endsWith(name, ".png", true)) {
                        String name2 = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        if (!StringsKt.endsWith(name2, ".jpg", true)) {
                            String name3 = file.getName();
                            Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                            if (!StringsKt.endsWith(name3, ".jpeg", true)) {
                                String name4 = file.getName();
                                Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
                                if (StringsKt.endsWith(name4, ".webp", true)) {
                                    arrayList.add(file);
                                }
                            }
                        }
                    }
                }
            }
            listEmptyList = CollectionsKt.sortedWith(arrayList, new g());
        } else {
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        targetDir.mkdirs();
        List<File> list = listEmptyList;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (File file2 : list) {
            File file3 = new File(targetDir, file2.getName());
            TemplateVideoPackExporter templateVideoPackExporter = a;
            Intrinsics.checkNotNull(file2);
            if (!c0(templateVideoPackExporter, file2, file3, false, 4, null)) {
                throw new IllegalStateException("copyExportFrameDirToPackOptional P3 rewrite failed: " + file2.getAbsolutePath() + " -> " + file3.getAbsolutePath());
            }
            String path = FilesKt.relativeTo(new File(targetDir, file2.getName()), packRootFile).getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            arrayList2.add(StringsKt.replace$default(path, AbstractJsonLexerKt.STRING_ESC, '/', false, 4, (Object) null));
        }
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<String> w(File sourceDir, File packTargetDir, File packRootFile, String namePrefix, String simpleSingleFrameName, Integer maxFrames, boolean convertToJpg) {
        List listTake;
        File file;
        boolean zC0;
        if (!sourceDir.exists() || !sourceDir.isDirectory()) {
            return CollectionsKt.emptyList();
        }
        File[] fileArrListFiles = sourceDir.listFiles();
        int i2 = 0;
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList();
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    String name = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (!StringsKt.endsWith(name, ".png", true)) {
                        String name2 = file2.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        if (!StringsKt.endsWith(name2, ".jpg", true)) {
                            String name3 = file2.getName();
                            Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                            if (!StringsKt.endsWith(name3, ".jpeg", true)) {
                                String name4 = file2.getName();
                                Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
                                if (StringsKt.endsWith(name4, ".webp", true)) {
                                    arrayList.add(file2);
                                }
                            }
                        }
                    }
                }
            }
            listTake = CollectionsKt.sortedWith(arrayList, new h());
        } else {
            listTake = null;
        }
        if (listTake == null) {
            listTake = CollectionsKt.emptyList();
        }
        if (maxFrames != null) {
            listTake = CollectionsKt.take(listTake, maxFrames.intValue());
        }
        packTargetDir.mkdirs();
        if (listTake.size() != 1 || simpleSingleFrameName == null || StringsKt.isBlank(simpleSingleFrameName)) {
            List list = listTake;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                File file3 = (File) obj;
                Intrinsics.checkNotNull(file3);
                String extension = FilesKt.getExtension(file3);
                if (StringsKt.isBlank(extension)) {
                    extension = "png";
                }
                String str = namePrefix + "_" + StringsKt.padStart(String.valueOf(i2), 6, '0') + "." + extension;
                dom.a.a(file3, str);
                if (!c0(a, file3, new File(packTargetDir, str), false, 4, null)) {
                    throw new IllegalStateException("copy frame failed: " + file3.getAbsolutePath() + " -> " + str);
                }
                String path = FilesKt.relativeTo(new File(packTargetDir, str), packRootFile).getPath();
                Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                arrayList2.add(StringsKt.replace$default(path, AbstractJsonLexerKt.STRING_ESC, '/', false, 4, (Object) null));
                i2 = i3;
            }
            return arrayList2;
        }
        File file4 = (File) CollectionsKt.first(listTake);
        dom domVar = dom.a;
        Intrinsics.checkNotNull(file4);
        domVar.a(file4, simpleSingleFrameName);
        if (convertToJpg) {
            String name5 = file4.getName();
            Intrinsics.checkNotNullExpressionValue(name5, "getName(...)");
            if (StringsKt.endsWith(name5, ".png", true)) {
                String str2 = StringsKt.substringBeforeLast$default(simpleSingleFrameName, ".", (String) null, 2, (Object) null) + ".jpg";
                if (b0(file4, new File(packTargetDir, str2), true)) {
                    String path2 = FilesKt.relativeTo(new File(packTargetDir, str2), packRootFile).getPath();
                    Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
                    return CollectionsKt.listOf(StringsKt.replace$default(path2, AbstractJsonLexerKt.STRING_ESC, '/', false, 4, (Object) null));
                }
                throw new IllegalStateException("copyFramesToPack convertToJpg failed: " + file4.getAbsolutePath());
            }
        }
        File file5 = new File(packTargetDir, simpleSingleFrameName);
        vk7 vk7Var = vk7.a;
        if (vk7Var.h(simpleSingleFrameName)) {
            zC0 = vk7Var.c(file4, file5);
            file = file4;
        } else {
            file = file4;
            zC0 = c0(this, file, file5, false, 4, null);
        }
        if (zC0) {
            String path3 = FilesKt.relativeTo(new File(packTargetDir, simpleSingleFrameName), packRootFile).getPath();
            Intrinsics.checkNotNullExpressionValue(path3, "getPath(...)");
            return CollectionsKt.listOf(StringsKt.replace$default(path3, AbstractJsonLexerKt.STRING_ESC, '/', false, 4, (Object) null));
        }
        throw new IllegalStateException("copy frame failed: " + file.getAbsolutePath() + " -> " + simpleSingleFrameName);
    }

    @NotNull
    public final SequencePackResult y(@NotNull SlotDepthExport depth, @NotNull TemplateImageItem item, int slotIndex, @NotNull String packRoot, @NotNull String templateRootDirPath, boolean preferPortraitAsBgFallback, @Nullable TemplateStickerLayer kitSticker) {
        TemplateVideoPackExporter templateVideoPackExporter;
        File file;
        List<String> list;
        StringBuilder sb;
        String str;
        File bgNoTextDir;
        Intrinsics.checkNotNullParameter(depth, "depth");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(packRoot, "packRoot");
        Intrinsics.checkNotNullParameter(templateRootDirPath, "templateRootDirPath");
        boolean z = depth.getIsVideo() && !depth.getDofEnabled();
        boolean isVideo = depth.getIsVideo();
        boolean z2 = !isVideo;
        File file2 = new File(packRoot);
        File fileZ = Z(file2, slotIndex, z);
        boolean zN = b.a.n(item, true);
        File bgNoTextDir2 = (zN && (bgNoTextDir = depth.getBgNoTextDir()) != null && bgNoTextDir.exists()) ? depth.getBgNoTextDir() : Y(depth, item, z, preferPortraitAsBgFallback);
        String string = null;
        Integer num = z ? null : 1;
        if (!z) {
            if (isVideo) {
                sb = new StringBuilder();
                sb.append("bg_");
                sb.append(slotIndex);
                str = ".png";
            } else {
                sb = new StringBuilder();
                sb.append("bg_");
                sb.append(slotIndex);
                str = ".jpg";
            }
            sb.append(str);
            string = sb.toString();
        }
        List<String> listW = w(bgNoTextDir2, fileZ, file2, "bg", string, num, z2);
        if (zN && depth.getBgDir().exists()) {
            q1n q1nVar = q1n.a;
            File fileK = q1nVar.k(packRoot);
            String strF = q1nVar.f(slotIndex);
            list = listW;
            file = bgNoTextDir2;
            templateVideoPackExporter = this;
            templateVideoPackExporter.w(depth.getBgDir(), fileK, file2, "bg", strF, 1, true);
        } else {
            templateVideoPackExporter = this;
            file = bgNoTextDir2;
            list = listW;
        }
        if (list.isEmpty()) {
            throw new IllegalStateException("bg export empty slot=" + slotIndex + " layout=" + depth.getLayout());
        }
        if (kitSticker == null || templateVideoPackExporter.o0(file, file2, slotIndex, kitSticker)) {
            return new SequencePackResult(list, z ? templateVideoPackExporter.f0(depth.getTimeRange().getFps()) : 0);
        }
        throw new IllegalStateException("kit bg with sticker write failed slot=" + slotIndex + " dir=" + file.getAbsolutePath());
    }

    @NotNull
    public final SequencePackResult z(@NotNull SlotDepthExport depth, @NotNull TemplateImageItem item, int slotIndex, @NotNull String packRoot) {
        String str;
        Intrinsics.checkNotNullParameter(depth, "depth");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(packRoot, "packRoot");
        boolean z = depth.getIsVideo() && depth.getDofEnabled();
        File file = new File(packRoot);
        File fileZ = Z(file, slotIndex, z);
        File portraitDir = depth.getPortraitDir();
        String str2 = z ? "fg" : "fg_kit";
        if (z) {
            str = null;
        } else {
            str = "fg_kit_" + slotIndex + ".png";
        }
        return new SequencePackResult(x(this, portraitDir, fileZ, file, str2, str, z ? null : 1, false, 64, null), z ? f0(depth.getTimeRange().getFps()) : 0);
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$b;", "", "", "", "frameFileNames", "", "frameSpacingMs", "<init>", "(Ljava/util/List;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "()Ljava/util/List;", "b", "I", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter$b, reason: from toString */
    public static final /* data */ class SequencePackResult {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> frameFileNames;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int frameSpacingMs;

        public SequencePackResult(@NotNull List<String> frameFileNames, int i) {
            Intrinsics.checkNotNullParameter(frameFileNames, "frameFileNames");
            this.frameFileNames = frameFileNames;
            this.frameSpacingMs = i;
        }

        @NotNull
        public final List<String> a() {
            return this.frameFileNames;
        }

        /* renamed from: b, reason: from getter */
        public final int getFrameSpacingMs() {
            return this.frameSpacingMs;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SequencePackResult)) {
                return false;
            }
            SequencePackResult sequencePackResult = (SequencePackResult) other;
            return Intrinsics.areEqual(this.frameFileNames, sequencePackResult.frameFileNames) && this.frameSpacingMs == sequencePackResult.frameSpacingMs;
        }

        public int hashCode() {
            return (this.frameFileNames.hashCode() * 31) + Integer.hashCode(this.frameSpacingMs);
        }

        @NotNull
        public String toString() {
            return "SequencePackResult(frameFileNames=" + this.frameFileNames + ", frameSpacingMs=" + this.frameSpacingMs + ")";
        }

        public /* synthetic */ SequencePackResult(List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, (i2 & 2) != 0 ? 0 : i);
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b!\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b$\u0010\u0018R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\"\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b#\u0010/R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b)\u00101\u001a\u0004\b0\u0010\u001aR\u0017\u0010\u0011\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b.\u00101\u001a\u0004\b2\u0010\u001aR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b+\u00105¨\u00066"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;", "", "Ljava/io/File;", "bgDir", "portraitDir", "bgNoTextDir", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackDepthSplitLayout;", TtmlNode.TAG_LAYOUT, "Lcom/oplus/aiunit/vision/qb7;", "timeRange", "", "exportSource", "", "isVideo", "dofEnabled", "", "retryCount", "sessionRecreateCount", "", "Lcom/oplus/aiunit/vision/sb7;", "outputs", "<init>", "(Ljava/io/File;Ljava/io/File;Ljava/io/File;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackDepthSplitLayout;Lcom/oplus/aiunit/vision/qb7;Ljava/lang/String;ZZIILjava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/io/File;", "()Ljava/io/File;", "b", "g", "c", "d", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackDepthSplitLayout;", "e", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackDepthSplitLayout;", "Lcom/oplus/aiunit/vision/qb7;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/oplus/aiunit/vision/qb7;", "f", "Ljava/lang/String;", "Z", "j", "()Z", CmcdData.STREAMING_FORMAT_HLS, "I", "getSessionRecreateCount", "k", "Ljava/util/List;", "()Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter$c, reason: from toString */
    public static final /* data */ class SlotDepthExport {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final File bgDir;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final File portraitDir;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final File bgNoTextDir;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final PackDepthSplitLayout layout;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExportTimeRange timeRange;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String exportSource;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final boolean isVideo;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final boolean dofEnabled;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final int retryCount;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final int sessionRecreateCount;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ExportTrackOutput> outputs;

        public SlotDepthExport(@NotNull File bgDir, @NotNull File portraitDir, @Nullable File file, @NotNull PackDepthSplitLayout layout, @NotNull ExportTimeRange timeRange, @NotNull String exportSource, boolean z, boolean z2, int i, int i2, @NotNull List<ExportTrackOutput> outputs) {
            Intrinsics.checkNotNullParameter(bgDir, "bgDir");
            Intrinsics.checkNotNullParameter(portraitDir, "portraitDir");
            Intrinsics.checkNotNullParameter(layout, "layout");
            Intrinsics.checkNotNullParameter(timeRange, "timeRange");
            Intrinsics.checkNotNullParameter(exportSource, "exportSource");
            Intrinsics.checkNotNullParameter(outputs, "outputs");
            this.bgDir = bgDir;
            this.portraitDir = portraitDir;
            this.bgNoTextDir = file;
            this.layout = layout;
            this.timeRange = timeRange;
            this.exportSource = exportSource;
            this.isVideo = z;
            this.dofEnabled = z2;
            this.retryCount = i;
            this.sessionRecreateCount = i2;
            this.outputs = outputs;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final File getBgDir() {
            return this.bgDir;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final File getBgNoTextDir() {
            return this.bgNoTextDir;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getDofEnabled() {
            return this.dofEnabled;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getExportSource() {
            return this.exportSource;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final PackDepthSplitLayout getLayout() {
            return this.layout;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SlotDepthExport)) {
                return false;
            }
            SlotDepthExport slotDepthExport = (SlotDepthExport) other;
            return Intrinsics.areEqual(this.bgDir, slotDepthExport.bgDir) && Intrinsics.areEqual(this.portraitDir, slotDepthExport.portraitDir) && Intrinsics.areEqual(this.bgNoTextDir, slotDepthExport.bgNoTextDir) && this.layout == slotDepthExport.layout && Intrinsics.areEqual(this.timeRange, slotDepthExport.timeRange) && Intrinsics.areEqual(this.exportSource, slotDepthExport.exportSource) && this.isVideo == slotDepthExport.isVideo && this.dofEnabled == slotDepthExport.dofEnabled && this.retryCount == slotDepthExport.retryCount && this.sessionRecreateCount == slotDepthExport.sessionRecreateCount && Intrinsics.areEqual(this.outputs, slotDepthExport.outputs);
        }

        @NotNull
        public final List<ExportTrackOutput> f() {
            return this.outputs;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final File getPortraitDir() {
            return this.portraitDir;
        }

        /* renamed from: h, reason: from getter */
        public final int getRetryCount() {
            return this.retryCount;
        }

        public int hashCode() {
            int iHashCode = ((this.bgDir.hashCode() * 31) + this.portraitDir.hashCode()) * 31;
            File file = this.bgNoTextDir;
            return ((((((((((((((((iHashCode + (file == null ? 0 : file.hashCode())) * 31) + this.layout.hashCode()) * 31) + this.timeRange.hashCode()) * 31) + this.exportSource.hashCode()) * 31) + Boolean.hashCode(this.isVideo)) * 31) + Boolean.hashCode(this.dofEnabled)) * 31) + Integer.hashCode(this.retryCount)) * 31) + Integer.hashCode(this.sessionRecreateCount)) * 31) + this.outputs.hashCode();
        }

        @NotNull
        /* renamed from: i, reason: from getter */
        public final ExportTimeRange getTimeRange() {
            return this.timeRange;
        }

        /* renamed from: j, reason: from getter */
        public final boolean getIsVideo() {
            return this.isVideo;
        }

        @NotNull
        public String toString() {
            return "SlotDepthExport(bgDir=" + this.bgDir + ", portraitDir=" + this.portraitDir + ", bgNoTextDir=" + this.bgNoTextDir + ", layout=" + this.layout + ", timeRange=" + this.timeRange + ", exportSource=" + this.exportSource + ", isVideo=" + this.isVideo + ", dofEnabled=" + this.dofEnabled + ", retryCount=" + this.retryCount + ", sessionRecreateCount=" + this.sessionRecreateCount + ", outputs=" + this.outputs + ")";
        }

        public /* synthetic */ SlotDepthExport(File file, File file2, File file3, PackDepthSplitLayout packDepthSplitLayout, ExportTimeRange exportTimeRange, String str, boolean z, boolean z2, int i, int i2, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(file, file2, (i3 & 4) != 0 ? null : file3, packDepthSplitLayout, exportTimeRange, str, z, z2, i, i2, (i3 & 1024) != 0 ? CollectionsKt.emptyList() : list);
        }
    }
}
