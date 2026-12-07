package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.accessory.file.model.Constant;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.facekit.api.logic.DefaultFaceKitService;
import com.heytap.facekit.api.model.style.HealthBoundType;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.engine.compress.CompressType;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateApplyMapper;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.d;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.video.VideoPackExportStageTimer;
import com.heytap.health.watchface.business.creation.category.template.engine.palette.ImageContentType;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSource;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSourceCategory;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.PictureLayoutOption;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateRect;
import com.heytap.health.watchface.business.creation.category.template.install.TemplateCustomAssetStore;
import com.heytap.health.watchface.business.creation.category.template.preview.MatchedColorInfo;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.health.watchface.business.creation.category.template.preview.TimeRenderMode;
import com.heytap.health.watchface.business.creation.category.template.preview.color.TextColorTab;
import com.heytap.health.watchface.utils.RsWfPacker;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import com.oplus.aiunit.vision.ApplyEnv;
import com.oplus.aiunit.vision.ApplyExportResult;
import com.oplus.aiunit.vision.ColorChoice;
import com.oplus.aiunit.vision.FontWeightChoice;
import com.oplus.aiunit.vision.HealthBindingSpec;
import com.oplus.aiunit.vision.ImageTimeStyleSpec;
import com.oplus.aiunit.vision.PackContext;
import com.oplus.aiunit.vision.StyleSpec;
import com.oplus.aiunit.vision.TemplateScopedTimeColor;
import com.oplus.aiunit.vision.TemplateSlotPackExportOutcome;
import com.oplus.aiunit.vision.TemplateSlotPackResult;
import com.oplus.aiunit.vision.TemplateTextState;
import com.oplus.aiunit.vision.TemplateTimeRenderItem;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.TemplateWidgetSlotState;
import com.oplus.aiunit.vision.TextColorDecision;
import com.oplus.aiunit.vision.TextColorOption;
import com.oplus.aiunit.vision.TextOverride;
import com.oplus.aiunit.vision.TimeFontChoice;
import com.oplus.aiunit.vision.TimeStyleChoice;
import com.oplus.aiunit.vision.WatchFaceParseResult;
import com.oplus.aiunit.vision.WidgetCustomColorRow;
import com.oplus.aiunit.vision.WidgetCustomColorSpec;
import com.oplus.aiunit.vision.aqp;
import com.oplus.aiunit.vision.btl;
import com.oplus.aiunit.vision.com;
import com.oplus.aiunit.vision.ep7;
import com.oplus.aiunit.vision.f3n;
import com.oplus.aiunit.vision.gen;
import com.oplus.aiunit.vision.gva;
import com.oplus.aiunit.vision.hen;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.hom;
import com.oplus.aiunit.vision.in1;
import com.oplus.aiunit.vision.jen;
import com.oplus.aiunit.vision.jsl;
import com.oplus.aiunit.vision.jvm;
import com.oplus.aiunit.vision.jzm;
import com.oplus.aiunit.vision.kym;
import com.oplus.aiunit.vision.m7n;
import com.oplus.aiunit.vision.n3n;
import com.oplus.aiunit.vision.n6n;
import com.oplus.aiunit.vision.n7n;
import com.oplus.aiunit.vision.nva;
import com.oplus.aiunit.vision.nvm;
import com.oplus.aiunit.vision.otm;
import com.oplus.aiunit.vision.p3a;
import com.oplus.aiunit.vision.q1n;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.qpp;
import com.oplus.aiunit.vision.qtm;
import com.oplus.aiunit.vision.r1n;
import com.oplus.aiunit.vision.rc8;
import com.oplus.aiunit.vision.rpp;
import com.oplus.aiunit.vision.spp;
import com.oplus.aiunit.vision.stm;
import com.oplus.aiunit.vision.t1n;
import com.oplus.aiunit.vision.tkp;
import com.oplus.aiunit.vision.ts8;
import com.oplus.aiunit.vision.udn;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.v4n;
import com.oplus.aiunit.vision.w53;
import com.oplus.aiunit.vision.x0n;
import com.oplus.aiunit.vision.y6a;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000¼\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 u2\u00020\u0001:\f\u009d\u0002\u0098\u0002\u009a\u0002¥\u0002¡\u0002\u0096\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\"J+\u0010$\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b$\u0010%J#\u0010'\u001a\u0004\u0018\u00010\u00182\b\u0010&\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b'\u0010(J3\u0010+\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u0018H\u0002¢\u0006\u0004\b+\u0010,J+\u0010-\u001a\u0004\u0018\u00010\u00182\b\u0010&\u001a\u0004\u0018\u00010\u00182\u0006\u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u0018H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b/\u0010\u001cJ9\u00102\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\f\u00101\u001a\b\u0012\u0004\u0012\u0002000\u001fH\u0002¢\u0006\u0004\b2\u00103J \u00104\u001a\u00020\u001d2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\nH\u0082@¢\u0006\u0004\b4\u00105J\u001f\u00106\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b8\u00109J\u001f\u0010:\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b:\u0010;J\u001f\u0010<\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b<\u0010=J6\u0010@\u001a\b\u0012\u0004\u0012\u0002000\u001f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010?\u001a\u00020>2\u0006\u0010\u0019\u001a\u00020\u0018H\u0082@¢\u0006\u0004\b@\u0010AJ\u001f\u0010D\u001a\u00020C2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010B\u001a\u00020\u0018H\u0002¢\u0006\u0004\bD\u0010EJ3\u0010G\u001a\b\u0012\u0004\u0012\u00020F0\u001f2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\f\u00101\u001a\b\u0012\u0004\u0012\u0002000\u001fH\u0002¢\u0006\u0004\bG\u0010HJ%\u0010K\u001a\u00020\u001a2\u0006\u0010I\u001a\u00020C2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020F0\u001fH\u0002¢\u0006\u0004\bK\u0010LJ%\u0010M\u001a\u00020\u001a2\u0006\u0010I\u001a\u00020C2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020F0\u001fH\u0002¢\u0006\u0004\bM\u0010LJ'\u0010O\u001a\u00020\u001a2\u0006\u0010I\u001a\u00020C2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010N\u001a\u00020\u0018H\u0002¢\u0006\u0004\bO\u0010PJ3\u0010Q\u001a\b\u0012\u0004\u0012\u00020F0\u001f2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\f\u00101\u001a\b\u0012\u0004\u0012\u0002000\u001fH\u0002¢\u0006\u0004\bQ\u0010HJ9\u0010T\u001a\b\u0012\u0004\u0012\u00020F0\u001f2\f\u00101\u001a\b\u0012\u0004\u0012\u0002000\u001f2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020R0\u001f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\bT\u0010UJ\u0011\u0010W\u001a\u0004\u0018\u00010VH\u0002¢\u0006\u0004\bW\u0010XJQ\u0010\\\u001a\b\u0012\u0004\u0012\u00020F0\u001f2\f\u00101\u001a\b\u0012\u0004\u0012\u0002000\u001f2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020R0\u001f2\u0006\u0010Y\u001a\u00020V2\u0006\u0010Z\u001a\u00020\u00152\u0006\u0010[\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\\\u0010]J1\u0010_\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180^2\f\u00101\u001a\b\u0012\u0004\u0012\u0002000\u001f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b_\u0010`J;\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00180\u001f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010a\u001a\u00020\u00152\u0006\u0010b\u001a\u00020 2\f\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00180\u001fH\u0002¢\u0006\u0004\bd\u0010eJ7\u0010i\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010f\u001a\u00020>2\f\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00180\u001f2\b\b\u0002\u0010h\u001a\u00020\u0018H\u0002¢\u0006\u0004\bi\u0010jJ\u0017\u0010k\u001a\u00020\u001a2\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\bk\u0010lJ3\u0010m\u001a\b\u0012\u0004\u0012\u00020F0\u001f2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\f\u00101\u001a\b\u0012\u0004\u0012\u0002000\u001fH\u0002¢\u0006\u0004\bm\u0010HJ!\u0010r\u001a\u00020q2\u0006\u0010n\u001a\u0002002\b\b\u0002\u0010p\u001a\u00020oH\u0002¢\u0006\u0004\br\u0010sJ7\u0010v\u001a\u00020q2\u0006\u0010n\u001a\u0002002\u0006\u0010\u000b\u001a\u00020\u00152\u0006\u0010\\\u001a\u00020\u00152\u0006\u0010t\u001a\u00020\u00152\u0006\u0010u\u001a\u00020\u0015H\u0002¢\u0006\u0004\bv\u0010wJ7\u0010x\u001a\u00020q2\u0006\u0010n\u001a\u0002002\u0006\u0010\u000b\u001a\u00020\u00152\u0006\u0010\\\u001a\u00020\u00152\u0006\u0010t\u001a\u00020\u00152\u0006\u0010u\u001a\u00020\u0015H\u0002¢\u0006\u0004\bx\u0010wJ?\u0010}\u001a\b\u0012\u0004\u0012\u00020|0\u001f2\f\u0010z\u001a\b\u0012\u0004\u0012\u00020y0\u001f2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020R0\u001f2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020y0\u001fH\u0002¢\u0006\u0004\b}\u0010~J$\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020R0\u001f2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020R0\u001fH\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\"\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00182\f\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00180\u001fH\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J6\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020y0\u001f2\f\u00101\u001a\b\u0012\u0004\u0012\u0002000\u001f2\u0006\u0010Z\u001a\u00020\u00152\u0006\u0010[\u001a\u00020\u0015H\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u001c\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u00182\u0006\u0010n\u001a\u000200H\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001a\u0010\u0087\u0001\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u0018H\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001JD\u0010\u008a\u0001\u001a\u00020y2\u0007\u0010\u0089\u0001\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\u00152\u0006\u0010\\\u001a\u00020\u00152\u0006\u0010t\u001a\u00020\u00152\u0006\u0010u\u001a\u00020\u00152\u0007\u0010\u008a\u0001\u001a\u00020\u0015H\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001JD\u0010\u008d\u0001\u001a\u00020y2\u0007\u0010\u008c\u0001\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\u00152\u0006\u0010\\\u001a\u00020\u00152\u0006\u0010t\u001a\u00020\u00152\u0006\u0010u\u001a\u00020\u00152\u0007\u0010\u008a\u0001\u001a\u00020\u0015H\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008b\u0001J@\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020R0\u001f2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010b\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010a\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J!\u0010\u0091\u0001\u001a\u00030\u0090\u00012\f\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u001c\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u00182\u0006\u0010b\u001a\u00020 H\u0002¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J!\u0010\u0095\u0001\u001a\u00030\u0090\u00012\f\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0092\u0001J\u001e\u0010\u0096\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150^H\u0002¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J+\u0010t\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0098\u00012\f\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0005\bt\u0010\u0099\u0001J\u001f\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u00152\t\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u001a\u0010\u009d\u0001\u001a\u00020\u001a2\u0006\u0010I\u001a\u00020CH\u0002¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u001a\u0010\u009f\u0001\u001a\u00020\u001a2\u0006\u0010I\u001a\u00020CH\u0002¢\u0006\u0006\b\u009f\u0001\u0010\u009e\u0001J\u001c\u0010¢\u0001\u001a\u00020o2\b\u0010¡\u0001\u001a\u00030 \u0001H\u0002¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u0014\u0010¤\u0001\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\u0014\u0010¦\u0001\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0006\b¦\u0001\u0010¥\u0001J\u0014\u0010§\u0001\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0006\b§\u0001\u0010¥\u0001J\u0019\u0010©\u0001\u001a\t\u0012\u0005\u0012\u00030¨\u00010\u001fH\u0002¢\u0006\u0006\b©\u0001\u0010ª\u0001J7\u0010°\u0001\u001a\u0004\u0018\u00010 2\b\u0010¬\u0001\u001a\u00030«\u00012\r\u0010\u00ad\u0001\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\b\u0010¯\u0001\u001a\u00030®\u0001H\u0002¢\u0006\u0006\b°\u0001\u0010±\u0001JG\u0010¶\u0001\u001a\u00030«\u00012\t\u0010²\u0001\u001a\u0004\u0018\u00010 2\b\u0010¬\u0001\u001a\u00030«\u00012\u000e\u0010´\u0001\u001a\t\u0012\u0005\u0012\u00030³\u00010\u001f2\r\u0010µ\u0001\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0006\b¶\u0001\u0010·\u0001J\u001b\u0010¸\u0001\u001a\u00020o2\u0007\u0010²\u0001\u001a\u00020 H\u0002¢\u0006\u0006\b¸\u0001\u0010¹\u0001J \u0010º\u0001\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0006\bº\u0001\u0010»\u0001J\"\u0010¼\u0001\u001a\u00020 2\u0006\u0010b\u001a\u00020 2\u0006\u0010a\u001a\u00020\u0015H\u0002¢\u0006\u0006\b¼\u0001\u0010½\u0001JL\u0010Â\u0001\u001a\u00028\u0000\"\u0005\b\u0000\u0010©\u00012\u0007\u0010¾\u0001\u001a\u00020\u00182(\u0010Á\u0001\u001a#\u0012\u0018\u0012\u0016\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00000À\u0001\u0012\u0004\u0012\u00020\u001a0¿\u0001\u0012\u0004\u0012\u00020\u001a0¿\u0001H\u0002¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J\u0019\u0010Ä\u0001\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0005\bÄ\u0001\u00109J\u001a\u0010Æ\u0001\u001a\u00020\u001a2\u0007\u0010Å\u0001\u001a\u00020\u0018H\u0002¢\u0006\u0005\bÆ\u0001\u0010\u001cJV\u0010Ê\u0001\u001a\u00030É\u00012\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\n2\u0007\u0010Ç\u0001\u001a\u00020\u00152\u0006\u0010b\u001a\u00020 2\u0006\u0010Z\u001a\u00020\u00152\u0006\u0010[\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0007\u0010È\u0001\u001a\u00020oH\u0082@¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001JX\u0010Ì\u0001\u001a\b\u0012\u0004\u0012\u0002000\u001f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\n2\r\u0010µ\u0001\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010?\u001a\u00020>2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010Z\u001a\u00020\u00152\u0006\u0010[\u001a\u00020\u0015H\u0082@¢\u0006\u0006\bÌ\u0001\u0010Í\u0001J@\u0010Î\u0001\u001a\b\u0012\u0004\u0012\u0002000\u001f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\n2\r\u0010µ\u0001\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0082@¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001J@\u0010Ð\u0001\u001a\b\u0012\u0004\u0012\u0002000\u001f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\n2\r\u0010µ\u0001\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0082@¢\u0006\u0006\bÐ\u0001\u0010Ï\u0001J!\u0010Ñ\u0001\u001a\u00020 2\r\u0010µ\u0001\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0006\bÑ\u0001\u0010Ò\u0001J!\u0010Ó\u0001\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0005\bÓ\u0001\u0010=J0\u0010Ö\u0001\u001a\u0004\u0018\u00010\u00182\t\u0010Ô\u0001\u001a\u0004\u0018\u00010\u00182\u000f\u0010Õ\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u001fH\u0002¢\u0006\u0006\bÖ\u0001\u0010×\u0001J/\u0010Û\u0001\u001a\u00020\u001a2\t\u0010Ø\u0001\u001a\u0004\u0018\u00010\u00182\u0007\u0010Ù\u0001\u001a\u00020>2\u0007\u0010Ú\u0001\u001a\u00020\u0018H\u0002¢\u0006\u0006\bÛ\u0001\u0010Ü\u0001J$\u0010Þ\u0001\u001a\u00020\u001a2\u0007\u0010Ý\u0001\u001a\u00020>2\u0007\u0010Ú\u0001\u001a\u00020\u0018H\u0002¢\u0006\u0006\bÞ\u0001\u0010ß\u0001J\"\u0010à\u0001\u001a\u00020\u00182\u0007\u0010Ø\u0001\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0005\bà\u0001\u0010(J4\u0010â\u0001\u001a\b\u0012\u0004\u0012\u00020R0\u001f2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010á\u0001\u001a\u00030 \u0001H\u0002¢\u0006\u0006\bâ\u0001\u0010ã\u0001J+\u0010å\u0001\u001a\u0011\u0012\u0005\u0012\u00030ä\u0001\u0012\u0004\u0012\u00020\u0018\u0018\u00010^2\b\u0010¡\u0001\u001a\u00030 \u0001H\u0002¢\u0006\u0006\bå\u0001\u0010æ\u0001J:\u0010ê\u0001\u001a\u0005\u0018\u00010é\u00012\b\u0010¡\u0001\u001a\u00030 \u00012\b\u0010ç\u0001\u001a\u00030ä\u00012\u0007\u0010è\u0001\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0006\bê\u0001\u0010ë\u0001J/\u0010ì\u0001\u001a\u00030 \u00012\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010b\u001a\u0004\u0018\u00010 2\b\u0010a\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0006\bì\u0001\u0010í\u0001J)\u0010ñ\u0001\u001a\u00030 \u00012\b\u0010î\u0001\u001a\u00030 \u00012\n\u0010ð\u0001\u001a\u0005\u0018\u00010ï\u0001H\u0002¢\u0006\u0006\bñ\u0001\u0010ò\u0001J0\u0010ó\u0001\u001a\u00030 \u00012\u0006\u0010\u0005\u001a\u00020\u00042\t\u0010²\u0001\u001a\u0004\u0018\u00010 2\b\u0010î\u0001\u001a\u00030 \u0001H\u0002¢\u0006\u0006\bó\u0001\u0010ô\u0001J\u001c\u0010õ\u0001\u001a\u00020\u00182\b\u0010¡\u0001\u001a\u00030 \u0001H\u0002¢\u0006\u0006\bõ\u0001\u0010ö\u0001J)\u0010ø\u0001\u001a\u0005\u0018\u00010÷\u00012\b\u0010á\u0001\u001a\u00030 \u00012\b\u0010b\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0006\bø\u0001\u0010ù\u0001J,\u0010û\u0001\u001a\u0005\u0018\u00010÷\u00012\u0007\u0010ú\u0001\u001a\u00020V2\f\u00101\u001a\b\u0012\u0004\u0012\u0002000\u001fH\u0002¢\u0006\u0006\bû\u0001\u0010ü\u0001J#\u0010þ\u0001\u001a\u00020>2\u0007\u0010ý\u0001\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0006\bþ\u0001\u0010ÿ\u0001J$\u0010\u0081\u0002\u001a\u0004\u0018\u00010\u00182\u0007\u0010\u0080\u0002\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0005\b\u0081\u0002\u0010(J\u001a\u0010\u0082\u0002\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u0018H\u0002¢\u0006\u0006\b\u0082\u0002\u0010\u0088\u0001J\u001a\u0010\u0083\u0002\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0006\b\u0083\u0002\u0010\u0088\u0001J\u001b\u0010\u0085\u0002\u001a\u00020\u00182\u0007\u0010\u0084\u0002\u001a\u00020\u0018H\u0002¢\u0006\u0006\b\u0085\u0002\u0010\u0088\u0001J\u001a\u0010\u0086\u0002\u001a\u00020\u00182\u0006\u0010N\u001a\u00020\u0018H\u0002¢\u0006\u0006\b\u0086\u0002\u0010\u0088\u0001J\u0012\u0010\u0087\u0002\u001a\u00020oH\u0002¢\u0006\u0006\b\u0087\u0002\u0010\u0088\u0002J!\u0010\u0089\u0002\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0005\b\u0089\u0002\u0010;JE\u0010\u008b\u0002\u001a\u00020\u001a2\b\u0010&\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u00182\t\u0010\u008a\u0002\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010a\u001a\u00020\u00152\n\b\u0002\u0010b\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0006\b\u008b\u0002\u0010\u008c\u0002J6\u0010\u008e\u0002\u001a\u00020>2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u00182\u0007\u0010\u008d\u0002\u001a\u00020\u00182\t\u0010\u008a\u0002\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0006\b\u008e\u0002\u0010\u008f\u0002J.\u0010\u0090\u0002\u001a\u0004\u0018\u00010>2\u0006\u0010&\u001a\u00020\u00182\b\u0010b\u001a\u0004\u0018\u00010 2\u0006\u0010a\u001a\u00020\u0015H\u0002¢\u0006\u0006\b\u0090\u0002\u0010\u0091\u0002J!\u0010\u0092\u0002\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0005\b\u0092\u0002\u0010;J-\u0010\u0093\u0002\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010ç\u0001\u001a\u00030ä\u00012\u0007\u0010è\u0001\u001a\u00020\u0018H\u0002¢\u0006\u0006\b\u0093\u0002\u0010\u0094\u0002J\u0019\u0010\u0095\u0002\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0005\b\u0095\u0002\u0010\u001cR\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0002\u0010\u0097\u0002R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0002\u0010\u0099\u0002R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0002\u0010\u009b\u0002R\u001a\u0010\u009f\u0002\u001a\u0005\u0018\u00010\u009c\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0002\u0010\u009e\u0002R\u001a\u0010£\u0002\u001a\u0005\u0018\u00010 \u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0002\u0010¢\u0002R\u001a\u0010§\u0002\u001a\u0005\u0018\u00010¤\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0002\u0010¦\u0002R \u0010«\u0002\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¨\u0002\u0010©\u0002\u001a\u0006\bª\u0002\u0010¥\u0001¨\u0006¬\u0002"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateApplyMapper;", "", "Lcom/oplus/aiunit/vision/qnm;", "template", "Lcom/oplus/aiunit/vision/x2n;", "state", "Lcom/oplus/aiunit/vision/cm0;", "env", "<init>", "(Lcom/oplus/aiunit/vision/qnm;Lcom/oplus/aiunit/vision/x2n;Lcom/oplus/aiunit/vision/cm0;)V", "Lcom/oplus/aiunit/vision/o3e;", "x", "()Lcom/oplus/aiunit/vision/o3e;", "Landroid/content/Context;", "context", HttpHeaders.CTX, "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/engine/compress/CompressType;", "compress", "Lcom/oplus/aiunit/vision/dm0;", "i0", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/o3e;Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/engine/compress/CompressType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "r0", "()I", "", "packRoot", "", "Z", "(Ljava/lang/String;)V", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateApplyMapper$d;", "prepared", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "p0", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateApplyMapper$d;Lcom/oplus/aiunit/vision/o3e;)Ljava/util/List;", "items", "B0", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "path", "t1", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "oldBase", "newBase", "e0", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "P0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "X", "Lcom/oplus/aiunit/vision/m1n;", "slotResults", "z0", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "M0", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/o3e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n0", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateApplyMapper$d;Lcom/oplus/aiunit/vision/o3e;)V", "O0", "(Lcom/oplus/aiunit/vision/o3e;)Ljava/lang/String;", "t0", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/o3e;)V", "J0", "(Lcom/oplus/aiunit/vision/o3e;Ljava/lang/String;)V", "Ljava/io/File;", "imageRootDir", "m0", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/o3e;Ljava/io/File;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pkgName", "Lcom/heytap/facekit/api/logic/DefaultFaceKitService;", "f0", "(Ljava/lang/String;Ljava/lang/String;)Lcom/heytap/facekit/api/logic/DefaultFaceKitService;", "Lcom/oplus/aiunit/vision/ctl;", "P", "(Lcom/oplus/aiunit/vision/o3e;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "faceKit", "styles", "r", "(Lcom/heytap/facekit/api/logic/DefaultFaceKitService;Ljava/util/List;)V", TtmlNode.TAG_P, "installResPath", "o0", "(Lcom/heytap/facekit/api/logic/DefaultFaceKitService;Ljava/lang/String;Ljava/lang/String;)V", "S", "Lcom/oplus/aiunit/vision/c4a;", "timeStyles", ExifInterface.LONGITUDE_EAST, "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/us8;", "T0", "()Lcom/oplus/aiunit/vision/us8;", "baseHealthSpec", "screenW", "screenH", "y", "(Ljava/util/List;Ljava/util/List;Lcom/oplus/aiunit/vision/us8;IILjava/lang/String;)Ljava/util/List;", "Lkotlin/Pair;", "K0", "(Ljava/util/List;Ljava/lang/String;)Lkotlin/Pair;", "slotIndex", "item", "originalFileNames", "X0", "(Ljava/lang/String;ILcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/util/List;)Ljava/util/List;", "targetDir", "fileNames", "fileSuffix", "b0", "(Ljava/lang/String;Ljava/io/File;Ljava/util/List;Ljava/lang/String;)V", "a0", "(Ljava/io/File;)V", "M", "result", "", "multiHasVideoSlot", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateApplyMapper$b;", "L", "(Lcom/oplus/aiunit/vision/m1n;Z)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateApplyMapper$b;", "w", CmcdData.STREAMING_FORMAT_HLS, "N", "(Lcom/oplus/aiunit/vision/m1n;IIII)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateApplyMapper$b;", "K", "Lcom/oplus/aiunit/vision/btl;", "background", DownloadService.KEY_FOREGROUND, "Lcom/oplus/aiunit/vision/jsl;", UserInfo.SEX_OTHER, "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "h1", "(Ljava/util/List;)Ljava/util/List;", "p1", "(Ljava/util/List;)Ljava/lang/String;", "D", "(Ljava/util/List;II)Ljava/util/List;", "W0", "(Lcom/oplus/aiunit/vision/m1n;)Ljava/lang/String;", "A0", "(Ljava/lang/String;)Ljava/lang/String;", "src", "z", "(Ljava/lang/String;IIIII)Lcom/oplus/aiunit/vision/btl;", "frameFolder", "U", "Q", "(Lcom/oplus/aiunit/vision/o3e;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/Integer;)Ljava/util/List;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateApplyMapper$c;", "G", "(Ljava/util/List;)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateApplyMapper$c;", "q1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Ljava/lang/String;", "H", "b1", "()Lkotlin/Pair;", "", "(Ljava/util/List;)Ljava/util/Map;", "dataSourceId", "c1", "(Ljava/lang/String;)Ljava/lang/Integer;", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/facekit/api/logic/DefaultFaceKitService;)V", "F0", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "time", "r1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)Z", "n1", "()Ljava/lang/String;", "m1", "o1", "Lcom/oplus/aiunit/vision/l7n;", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/util/List;", "Lcom/oplus/aiunit/vision/f2n;", "slot", "images", "Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/ImageContentType;", "contentType", "V0", "(Lcom/oplus/aiunit/vision/f2n;Ljava/util/List;Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/ImageContentType;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "image", "Lcom/oplus/aiunit/vision/m6n;", "options", "imageItems", "D0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/f2n;Ljava/util/List;Ljava/util/List;)Lcom/oplus/aiunit/vision/f2n;", "s0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Z", "a1", "(Lcom/oplus/aiunit/vision/x2n;)Ljava/util/List;", "Q0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;I)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "actionName", "Lkotlin/Function1;", "Lkotlin/Result;", "block", "u", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "N0", "buildingDirPath", "s1", "index", "isLinkage", "Lcom/oplus/aiunit/vision/l1n;", "k0", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/o3e;ILcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IILjava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Landroid/content/Context;Lcom/oplus/aiunit/vision/o3e;Ljava/util/List;Ljava/io/File;Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "I", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/o3e;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "J", "Z0", "(Ljava/util/List;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "L0", "preferred", "fallbackPaths", "S0", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;", Constant.SOURCE_PATH, "sinkDir", "targetName", "d0", "(Ljava/lang/String;Ljava/io/File;Ljava/lang/String;)V", "file", "o", "(Ljava/io/File;Ljava/lang/String;)V", "R0", "timeState", "B", "(Lcom/oplus/aiunit/vision/o3e;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/ten;", "d1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)Lkotlin/Pair;", "style", "fontId", "Lkotlinx/serialization/json/JsonObject;", "k1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;Lcom/oplus/aiunit/vision/ten;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/serialization/json/JsonObject;", "g1", "(Lcom/oplus/aiunit/vision/x2n;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/Integer;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", TtmlNode.RUBY_BASE, "Lcom/oplus/aiunit/vision/c0n;", "scoped", "t", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;Lcom/oplus/aiunit/vision/c0n;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "E0", "(Lcom/oplus/aiunit/vision/x2n;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "j1", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/jpp;", ExifInterface.LONGITUDE_WEST, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Lcom/oplus/aiunit/vision/jpp;", "healthSpec", UserInfo.SEX_FEMALE, "(Lcom/oplus/aiunit/vision/us8;Ljava/util/List;)Lcom/oplus/aiunit/vision/jpp;", "rel", "e1", "(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;", "assetDir", "i1", "C0", "Y0", "outputRootPath", "C", "y0", "x0", "()Z", "I0", "outImageName", "u0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)V", "fileName", "U0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;", "f1", "(Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;I)Ljava/io/File;", "v0", "w0", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/ten;Ljava/lang/String;)V", "Y", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/qnm;", "b", "Lcom/oplus/aiunit/vision/x2n;", "c", "Lcom/oplus/aiunit/vision/cm0;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/a;", "d", "Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/a;", "imagePalette", "Lcom/oplus/aiunit/vision/hen;", "e", "Lcom/oplus/aiunit/vision/hen;", "timePalette", "Lcom/oplus/aiunit/vision/n7n;", "f", "Lcom/oplus/aiunit/vision/n7n;", "textPalette", "g", "Lkotlin/Lazy;", "q0", "editableWorkspaceRoot", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateApplyMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateApplyMapper.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateApplyMapper\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 VideoPackExportStageTimer.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/video/VideoPackExportStageTimer\n+ 6 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 7 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 8 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,2813:1\n3829#2:2814\n4344#2,2:2815\n13472#2,2:2828\n13472#2,2:2845\n13472#2:3045\n13473#2:3048\n13472#2,2:3050\n1869#3:2817\n1870#3:2819\n1563#3:2820\n1634#3,3:2821\n1563#3:2824\n1634#3,3:2825\n1573#3:2830\n1604#3,4:2831\n295#3,2:2835\n1869#3,2:2837\n1878#3,3:2839\n1878#3,3:2842\n1761#3,3:2847\n1617#3,9:2850\n1869#3:2859\n1870#3:2861\n1626#3:2862\n1869#3,2:2863\n1869#3,2:2865\n1869#3,2:2867\n1869#3,2:2869\n1878#3,3:2871\n1869#3,2:2874\n1617#3,9:2876\n1869#3:2885\n1870#3:2887\n1626#3:2888\n1869#3,2:2889\n1869#3,2:2891\n1878#3,3:2893\n1563#3:2896\n1634#3,3:2897\n1617#3,9:2900\n1869#3:2909\n1870#3:2911\n1626#3:2912\n295#3,2:2913\n360#3,7:2915\n295#3,2:2922\n1878#3,2:2924\n1761#3,3:2926\n1880#3:2929\n1573#3:2930\n1604#3,4:2931\n774#3:2935\n865#3,2:2936\n1563#3:2938\n1634#3,3:2939\n295#3,2:2942\n774#3:2950\n865#3,2:2951\n360#3,7:2965\n295#3,2:2972\n1999#3,14:2974\n1563#3:2988\n1634#3,3:2989\n774#3:2992\n865#3,2:2993\n295#3,2:2995\n295#3,2:2997\n1563#3:3005\n1634#3,3:3006\n1563#3:3009\n1634#3,3:3010\n1573#3:3013\n1604#3,4:3014\n1761#3,3:3018\n1573#3:3021\n1604#3,4:3022\n1563#3:3026\n1634#3,3:3027\n1878#3,3:3030\n295#3,2:3033\n1563#3:3035\n1634#3,3:3036\n1869#3,2:3039\n1869#3:3041\n295#3,2:3042\n1870#3:3044\n1869#3,2:3046\n1#4:2818\n1#4:2860\n1#4:2886\n1#4:2910\n32#5,6:2944\n32#5,6:2953\n23#5,6:2959\n27#6,3:2999\n30#6:3004\n216#7,2:3002\n18#8:3049\n*S KotlinDebug\n*F\n+ 1 TemplateApplyMapper.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateApplyMapper\n*L\n237#1:2814\n237#1:2815,2\n395#1:2828,2\n819#1:2845,2\n2730#1:3045\n2730#1:3048\n2767#1:3050,2\n242#1:2817\n242#1:2819\n312#1:2820\n312#1:2821,3\n351#1:2824\n351#1:2825,3\n418#1:2830\n418#1:2831,4\n632#1:2835,2\n688#1:2837,2\n712#1:2839,3\n795#1:2842,3\n836#1:2847,3\n837#1:2850,9\n837#1:2859\n837#1:2861\n837#1:2862\n1009#1:2863,2\n1010#1:2865,2\n1011#1:2867,2\n1037#1:2869,2\n1167#1:2871,3\n1253#1:2874,2\n1263#1:2876,9\n1263#1:2885\n1263#1:2887\n1263#1:2888\n1264#1:2889,2\n1270#1:2891,2\n1297#1:2893,3\n1382#1:2896\n1382#1:2897,3\n1383#1:2900,9\n1383#1:2909\n1383#1:2911\n1383#1:2912\n1420#1:2913,2\n1423#1:2915,7\n1428#1:2922,2\n1430#1:2924,2\n1437#1:2926,3\n1430#1:2929\n1475#1:2930\n1475#1:2931,4\n1489#1:2935\n1489#1:2936,2\n1490#1:2938\n1490#1:2939,3\n1491#1:2942,2\n1878#1:2950\n1878#1:2951,2\n1950#1:2965,7\n2013#1:2972,2\n2014#1:2974,14\n2074#1:2988\n2074#1:2989,3\n2074#1:2992\n2074#1:2993,2\n2075#1:2995,2\n2177#1:2997,2\n2314#1:3005\n2314#1:3006,3\n2341#1:3009\n2341#1:3010,3\n2413#1:3013\n2413#1:3014,4\n2424#1:3018,3\n2428#1:3021\n2428#1:3022,4\n2440#1:3026\n2440#1:3027,3\n2533#1:3030,3\n2587#1:3033,2\n2673#1:3035\n2673#1:3036,3\n2680#1:3039,2\n2701#1:3041\n2710#1:3042,2\n2701#1:3044\n2732#1:3046,2\n837#1:2860\n1263#1:2886\n1383#1:2910\n1760#1:2944,6\n1900#1:2953,6\n1922#1:2959,6\n2258#1:2999,3\n2258#1:3004\n2259#1:3002,2\n2766#1:3049\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateApplyMapper {
    public static final int i = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final qnm template;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TemplateUiState state;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ApplyEnv env;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final com.heytap.health.watchface.business.creation.category.template.engine.palette.a imagePalette;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public final hen timePalette;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public final n7n textPalette;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Lazy editableWorkspaceRoot;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateApplyMapper$b;", "", "", "Lcom/oplus/aiunit/vision/btl;", "background", DownloadService.KEY_FOREGROUND, "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "()Ljava/util/List;", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateApplyMapper$b, reason: from toString */
    public static final /* data */ class LayeredResources {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<btl> background;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<btl> foreground;

        /* JADX WARN: Multi-variable type inference failed */
        public LayeredResources(@NotNull List<? extends btl> background, @NotNull List<? extends btl> foreground) {
            Intrinsics.checkNotNullParameter(background, "background");
            Intrinsics.checkNotNullParameter(foreground, "foreground");
            this.background = background;
            this.foreground = foreground;
        }

        @NotNull
        public final List<btl> a() {
            return this.background;
        }

        @NotNull
        public final List<btl> b() {
            return this.foreground;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LayeredResources)) {
                return false;
            }
            LayeredResources layeredResources = (LayeredResources) other;
            return Intrinsics.areEqual(this.background, layeredResources.background) && Intrinsics.areEqual(this.foreground, layeredResources.foreground);
        }

        public int hashCode() {
            return (this.background.hashCode() * 31) + this.foreground.hashCode();
        }

        @NotNull
        public String toString() {
            return "LayeredResources(background=" + this.background + ", foreground=" + this.foreground + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateApplyMapper$c;", "", "", "", "src", "firstFrame", "fg", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "c", "()Ljava/util/List;", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateApplyMapper$c, reason: from toString */
    public static final /* data */ class MediaSources {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> src;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> firstFrame;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> fg;

        public MediaSources(@NotNull List<String> src, @NotNull List<String> firstFrame, @NotNull List<String> fg) {
            Intrinsics.checkNotNullParameter(src, "src");
            Intrinsics.checkNotNullParameter(firstFrame, "firstFrame");
            Intrinsics.checkNotNullParameter(fg, "fg");
            this.src = src;
            this.firstFrame = firstFrame;
            this.fg = fg;
        }

        @NotNull
        public final List<String> a() {
            return this.fg;
        }

        @NotNull
        public final List<String> b() {
            return this.firstFrame;
        }

        @NotNull
        public final List<String> c() {
            return this.src;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MediaSources)) {
                return false;
            }
            MediaSources mediaSources = (MediaSources) other;
            return Intrinsics.areEqual(this.src, mediaSources.src) && Intrinsics.areEqual(this.firstFrame, mediaSources.firstFrame) && Intrinsics.areEqual(this.fg, mediaSources.fg);
        }

        public int hashCode() {
            return (((this.src.hashCode() * 31) + this.firstFrame.hashCode()) * 31) + this.fg.hashCode();
        }

        @NotNull
        public String toString() {
            return "MediaSources(src=" + this.src + ", firstFrame=" + this.firstFrame + ", fg=" + this.fg + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateApplyMapper$d;", "", "", "packRoot", "", "Lcom/oplus/aiunit/vision/m1n;", "slotPackResults", "installResPath", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateApplyMapper$d, reason: from toString */
    public static final /* data */ class PreparedPackContext {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String packRoot;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<TemplateSlotPackResult> slotPackResults;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String installResPath;

        public PreparedPackContext(@NotNull String packRoot, @NotNull List<TemplateSlotPackResult> slotPackResults, @NotNull String installResPath) {
            Intrinsics.checkNotNullParameter(packRoot, "packRoot");
            Intrinsics.checkNotNullParameter(slotPackResults, "slotPackResults");
            Intrinsics.checkNotNullParameter(installResPath, "installResPath");
            this.packRoot = packRoot;
            this.slotPackResults = slotPackResults;
            this.installResPath = installResPath;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getInstallResPath() {
            return this.installResPath;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getPackRoot() {
            return this.packRoot;
        }

        @NotNull
        public final List<TemplateSlotPackResult> c() {
            return this.slotPackResults;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PreparedPackContext)) {
                return false;
            }
            PreparedPackContext preparedPackContext = (PreparedPackContext) other;
            return Intrinsics.areEqual(this.packRoot, preparedPackContext.packRoot) && Intrinsics.areEqual(this.slotPackResults, preparedPackContext.slotPackResults) && Intrinsics.areEqual(this.installResPath, preparedPackContext.installResPath);
        }

        public int hashCode() {
            return (((this.packRoot.hashCode() * 31) + this.slotPackResults.hashCode()) * 31) + this.installResPath.hashCode();
        }

        @NotNull
        public String toString() {
            return "PreparedPackContext(packRoot=" + this.packRoot + ", slotPackResults=" + this.slotPackResults + ", installResPath=" + this.installResPath + ")";
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\nJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\nJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u00020\b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateApplyMapper$e;", "", "Ljava/io/File;", "file", "<init>", "(Ljava/io/File;)V", "", "slotCount", "", "d", "(I)V", "slotIndex", "g", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "e", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateApplyMapper$f;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateApplyMapper$f;", "Lkotlin/Function1;", "transform", "n", "(Lkotlin/jvm/functions/Function1;)V", "snapshot", "o", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateApplyMapper$f;)V", "", ResourcesUtil.ResourceType.RAW, "k", "(Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateApplyMapper$f;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/io/File;", "b", "Ljava/lang/Object;", "lock", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTemplateApplyMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateApplyMapper.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateApplyMapper$SlotJobCheckpoint\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2813:1\n183#2,2:2814\n1617#3,9:2816\n1869#3:2825\n1870#3:2827\n1626#3:2828\n1#4:2826\n*S KotlinDebug\n*F\n+ 1 TemplateApplyMapper.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateApplyMapper$SlotJobCheckpoint\n*L\n1680#1:2814,2\n1685#1:2816,9\n1685#1:2825\n1685#1:2827\n1685#1:2828\n1685#1:2826\n*E\n"})
    public static final class e {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final File file;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Object lock;

        public e(@NotNull File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            this.file = file;
            this.lock = new Object();
        }

        public static final SlotJobSnapshot f(int i, SlotJobSnapshot snapshot) {
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            return SlotJobSnapshot.b(snapshot, null, SetsKt.minus(snapshot.d(), Integer.valueOf(i)), SetsKt.minus(snapshot.e(), Integer.valueOf(i)), SetsKt.plus(snapshot.c(), Integer.valueOf(i)), 1, null);
        }

        public static final SlotJobSnapshot h(int i, SlotJobSnapshot snapshot) {
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            return SlotJobSnapshot.b(snapshot, null, null, SetsKt.plus(snapshot.e(), Integer.valueOf(i)), null, 11, null);
        }

        public static final SlotJobSnapshot j(int i, SlotJobSnapshot snapshot) {
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            return snapshot.a(SetsKt.plus(snapshot.f(), Integer.valueOf(i)), SetsKt.minus(snapshot.d(), Integer.valueOf(i)), SetsKt.minus(snapshot.e(), Integer.valueOf(i)), SetsKt.minus(snapshot.c(), Integer.valueOf(i)));
        }

        public static final Set<Integer> l(String str, String str2) {
            String next;
            Iterator<String> it = StringsKt.lineSequence(str).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (StringsKt.startsWith$default(next, str2 + zzfjs.zzaO, false, 2, (Object) null)) {
                    break;
                }
            }
            String str3 = next;
            String strSubstringAfter$default = str3 != null ? StringsKt.substringAfter$default(str3, zzfjs.zzaO, (String) null, 2, (Object) null) : null;
            if (strSubstringAfter$default == null) {
                strSubstringAfter$default = "";
            }
            String str4 = strSubstringAfter$default;
            if (StringsKt.isBlank(str4)) {
                return SetsKt.emptySet();
            }
            List listSplit$default = StringsKt.split$default((CharSequence) str4, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList();
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) it2.next()).toString());
                if (intOrNull != null) {
                    arrayList.add(intOrNull);
                }
            }
            return CollectionsKt.toSet(arrayList);
        }

        public final void d(int slotCount) {
            synchronized (this.lock) {
                if (this.file.exists()) {
                    return;
                }
                o(new SlotJobSnapshot(SetsKt.emptySet(), CollectionsKt.toSet(RangesKt.until(0, slotCount)), SetsKt.emptySet(), SetsKt.emptySet()));
                Unit unit = Unit.INSTANCE;
            }
        }

        public final void e(final int slotIndex) {
            n(new Function1() { // from class: com.oplus.aiunit.vision.bom
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TemplateApplyMapper.e.f(slotIndex, (TemplateApplyMapper.SlotJobSnapshot) obj);
                }
            });
        }

        public final void g(final int slotIndex) {
            n(new Function1() { // from class: com.oplus.aiunit.vision.aom
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TemplateApplyMapper.e.h(slotIndex, (TemplateApplyMapper.SlotJobSnapshot) obj);
                }
            });
        }

        public final void i(final int slotIndex) {
            n(new Function1() { // from class: com.oplus.aiunit.vision.znm
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TemplateApplyMapper.e.j(slotIndex, (TemplateApplyMapper.SlotJobSnapshot) obj);
                }
            });
        }

        public final SlotJobSnapshot k(String raw) {
            return new SlotJobSnapshot(l(raw, "success"), l(raw, "pending"), l(raw, "retry"), l(raw, "fatal"));
        }

        @NotNull
        public final SlotJobSnapshot m() {
            synchronized (this.lock) {
                if (this.file.exists()) {
                    return k(FilesKt.readText$default(this.file, null, 1, null));
                }
                return new SlotJobSnapshot(SetsKt.emptySet(), SetsKt.emptySet(), SetsKt.emptySet(), SetsKt.emptySet());
            }
        }

        public final void n(Function1<? super SlotJobSnapshot, SlotJobSnapshot> transform) {
            synchronized (this.lock) {
                try {
                    o(transform.invoke(this.file.exists() ? k(FilesKt.readText$default(this.file, null, 1, null)) : new SlotJobSnapshot(SetsKt.emptySet(), SetsKt.emptySet(), SetsKt.emptySet(), SetsKt.emptySet())));
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void o(SlotJobSnapshot snapshot) {
            File parentFile = this.file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FilesKt.writeText$default(this.file, "success=" + CollectionsKt.joinToString$default(CollectionsKt.sorted(snapshot.f()), Consistents.CONTACT_DOS, null, null, 0, null, null, 62, null) + "\npending=" + CollectionsKt.joinToString$default(CollectionsKt.sorted(snapshot.d()), Consistents.CONTACT_DOS, null, null, 0, null, null, 62, null) + "\nretry=" + CollectionsKt.joinToString$default(CollectionsKt.sorted(snapshot.e()), Consistents.CONTACT_DOS, null, null, 0, null, null, 62, null) + "\nfatal=" + CollectionsKt.joinToString$default(CollectionsKt.sorted(snapshot.c()), Consistents.CONTACT_DOS, null, null, 0, null, null, 62, null) + '\n', null, 2, null);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\b\u0018\u00002\u00020\u0001B?\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\b\u0010\tJP\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateApplyMapper$f;", "", "", "", "successSlots", "pendingSlots", "retrySlots", "fatalSlots", "<init>", "(Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateApplyMapper$f;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Set;", "f", "()Ljava/util/Set;", "b", "d", "c", "e", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateApplyMapper$f, reason: from toString */
    public static final /* data */ class SlotJobSnapshot {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Set<Integer> successSlots;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Set<Integer> pendingSlots;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Set<Integer> retrySlots;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Set<Integer> fatalSlots;

        public SlotJobSnapshot(@NotNull Set<Integer> successSlots, @NotNull Set<Integer> pendingSlots, @NotNull Set<Integer> retrySlots, @NotNull Set<Integer> fatalSlots) {
            Intrinsics.checkNotNullParameter(successSlots, "successSlots");
            Intrinsics.checkNotNullParameter(pendingSlots, "pendingSlots");
            Intrinsics.checkNotNullParameter(retrySlots, "retrySlots");
            Intrinsics.checkNotNullParameter(fatalSlots, "fatalSlots");
            this.successSlots = successSlots;
            this.pendingSlots = pendingSlots;
            this.retrySlots = retrySlots;
            this.fatalSlots = fatalSlots;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SlotJobSnapshot b(SlotJobSnapshot slotJobSnapshot, Set set, Set set2, Set set3, Set set4, int i, Object obj) {
            if ((i & 1) != 0) {
                set = slotJobSnapshot.successSlots;
            }
            if ((i & 2) != 0) {
                set2 = slotJobSnapshot.pendingSlots;
            }
            if ((i & 4) != 0) {
                set3 = slotJobSnapshot.retrySlots;
            }
            if ((i & 8) != 0) {
                set4 = slotJobSnapshot.fatalSlots;
            }
            return slotJobSnapshot.a(set, set2, set3, set4);
        }

        @NotNull
        public final SlotJobSnapshot a(@NotNull Set<Integer> successSlots, @NotNull Set<Integer> pendingSlots, @NotNull Set<Integer> retrySlots, @NotNull Set<Integer> fatalSlots) {
            Intrinsics.checkNotNullParameter(successSlots, "successSlots");
            Intrinsics.checkNotNullParameter(pendingSlots, "pendingSlots");
            Intrinsics.checkNotNullParameter(retrySlots, "retrySlots");
            Intrinsics.checkNotNullParameter(fatalSlots, "fatalSlots");
            return new SlotJobSnapshot(successSlots, pendingSlots, retrySlots, fatalSlots);
        }

        @NotNull
        public final Set<Integer> c() {
            return this.fatalSlots;
        }

        @NotNull
        public final Set<Integer> d() {
            return this.pendingSlots;
        }

        @NotNull
        public final Set<Integer> e() {
            return this.retrySlots;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SlotJobSnapshot)) {
                return false;
            }
            SlotJobSnapshot slotJobSnapshot = (SlotJobSnapshot) other;
            return Intrinsics.areEqual(this.successSlots, slotJobSnapshot.successSlots) && Intrinsics.areEqual(this.pendingSlots, slotJobSnapshot.pendingSlots) && Intrinsics.areEqual(this.retrySlots, slotJobSnapshot.retrySlots) && Intrinsics.areEqual(this.fatalSlots, slotJobSnapshot.fatalSlots);
        }

        @NotNull
        public final Set<Integer> f() {
            return this.successSlots;
        }

        public int hashCode() {
            return (((((this.successSlots.hashCode() * 31) + this.pendingSlots.hashCode()) * 31) + this.retrySlots.hashCode()) * 31) + this.fatalSlots.hashCode();
        }

        @NotNull
        public String toString() {
            return "SlotJobSnapshot(successSlots=" + this.successSlots + ", pendingSlots=" + this.pendingSlots + ", retrySlots=" + this.retrySlots + ", fatalSlots=" + this.fatalSlots + ")";
        }
    }

    public TemplateApplyMapper(@NotNull qnm template, @NotNull TemplateUiState state, @NotNull ApplyEnv env) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(env, "env");
        this.template = template;
        this.state = state;
        this.env = env;
        this.imagePalette = template.getImagePalette();
        this.timePalette = template.getTimePalette();
        this.textPalette = template.getTextPalette();
        this.editableWorkspaceRoot = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.rnm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateApplyMapper.h0(this.i);
            }
        });
    }

    public static final Unit G0(DefaultFaceKitService defaultFaceKitService, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        defaultFaceKitService.i(callback);
        return Unit.INSTANCE;
    }

    public static final Unit H0(DefaultFaceKitService defaultFaceKitService, boolean z, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        defaultFaceKitService.f(z, callback);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ List R(TemplateApplyMapper templateApplyMapper, PackContext o3eVar, String str, TemplateImageItem templateImageItem, Integer num, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            templateImageItem = null;
        }
        if ((i2 & 8) != 0) {
            num = null;
        }
        return templateApplyMapper.Q(o3eVar, str, templateImageItem, num);
    }

    public static final boolean V(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.s8();
    }

    public static /* synthetic */ void c0(TemplateApplyMapper templateApplyMapper, String str, File file, List list, String str2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str2 = "png";
        }
        templateApplyMapper.b0(str, file, list, str2);
    }

    public static final Unit g0(DefaultFaceKitService defaultFaceKitService, String str, String str2, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        defaultFaceKitService.e(str, str2, callback);
        return Unit.INSTANCE;
    }

    public static final String h0(TemplateApplyMapper templateApplyMapper) {
        return q1n.a.u(templateApplyMapper.env.getTemplateTempDirPath(), templateApplyMapper.env.getPkgName(), templateApplyMapper.template.j()).getAbsolutePath();
    }

    public static /* synthetic */ Object j0(TemplateApplyMapper templateApplyMapper, Context context, PackContext o3eVar, CompressType compressType, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            o3eVar = templateApplyMapper.x();
        }
        if ((i2 & 4) != 0) {
            compressType = CompressType.ZIP;
        }
        return templateApplyMapper.i0(context, o3eVar, compressType, continuation);
    }

    public static final Object l0(TemplateSlotPackExportParams templateSlotPackExportParams, boolean z, Continuation<? super TemplateSlotPackExportOutcome> continuation) {
        return TemplateSlotPackDispatch.a.a(templateSlotPackExportParams, z, continuation);
    }

    public static final boolean l1(TemplateApplyMapper templateApplyMapper, String str, String rel) {
        Intrinsics.checkNotNullParameter(rel, "rel");
        return templateApplyMapper.e1(rel, str).exists();
    }

    public static final Unit q(DefaultFaceKitService defaultFaceKitService, List list, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        defaultFaceKitService.k(list, callback);
        return Unit.INSTANCE;
    }

    public static final Unit v(AtomicReference atomicReference, CountDownLatch countDownLatch, Result result) {
        atomicReference.set(result);
        countDownLatch.countDown();
        return Unit.INSTANCE;
    }

    public final Object A(Context context, PackContext o3eVar, List<TemplateImageItem> list, File file, String str, int i2, int i3, Continuation<? super List<TemplateSlotPackResult>> continuation) {
        ImageContentType contentType;
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVar = this.imagePalette;
        return (aVar == null || (contentType = aVar.getContentType()) == null || !contentType.isMulti()) ? TemplateVideoPackExporter.a.e0(context, list, i2, i3, new TemplateApplyMapper$buildImageSlotSources$2(this, list, context, o3eVar, i2, i3, str, null), continuation) : I(context, o3eVar, list, str, continuation);
    }

    public final String A0(String path) {
        return StringsKt.removePrefix(path, (CharSequence) "images/");
    }

    public final List<ImageTimeStyleSpec> B(PackContext ctx, String packRoot, TemplateTimeState timeState) {
        Pair<TimeStyleChoice, String> pairD1 = d1(timeState);
        if (pairD1 == null) {
            hnp.g("TemplateApplyMapper", "buildImageTimeStyleSpecs skip: time style/font missing");
            return CollectionsKt.emptyList();
        }
        TimeStyleChoice timeStyleChoiceComponent1 = pairD1.component1();
        String strComponent2 = pairD1.component2();
        PictureLayoutOption pictureLayout = timeStyleChoiceComponent1.getPictureLayout();
        if (pictureLayout != null && pictureLayout.getEnabled()) {
            JsonObject jsonObjectK1 = k1(timeState, timeStyleChoiceComponent1, strComponent2, packRoot);
            return jsonObjectK1 == null ? CollectionsKt.emptyList() : udn.a.a(timeStyleChoiceComponent1, jsonObjectK1, j1(timeState));
        }
        hnp.g("TemplateApplyMapper", "buildImageTimeStyleSpecs skip: picture layout disabled for style=" + timeStyleChoiceComponent1.getId());
        return CollectionsKt.emptyList();
    }

    public final List<TemplateImageItem> B0(List<TemplateImageItem> items, String packRoot) {
        List<TemplateImageItem> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (TemplateImageItem templateImageItem : list) {
            String strT1 = t1(templateImageItem.getBgPath(), packRoot);
            String strT12 = t1(templateImageItem.getFgPath(), packRoot);
            String strT13 = t1(templateImageItem.getSourceUri(), packRoot);
            String strT14 = t1(templateImageItem.getCover(), packRoot);
            String strT15 = t1(templateImageItem.getUserImagePath(), packRoot);
            String strT16 = t1(templateImageItem.getDofBitmapPath(), packRoot);
            String strT17 = t1(templateImageItem.getDofMaskPath(), packRoot);
            String strT18 = t1(templateImageItem.getBorderDofBitmapPath(), packRoot);
            String strT19 = t1(templateImageItem.getVideoFusedUri(), packRoot);
            arrayList.add(TemplateImageItem.copy$default(templateImageItem, strT1, strT12, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, strT13, strT14, false, null, strT15, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, strT16, strT17, 0L, null, null, t1(templateImageItem.getVideoMaskUri(), packRoot), t1(templateImageItem.getVideoStrokeMaskUri(), packRoot), strT19, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, strT18, t1(templateImageItem.getStrokeCoverImagePath(), packRoot), t1(templateImageItem.getStrokeBlackSourceVideoPath(), packRoot), null, null, -79691780, 535941119, 3, null));
        }
        return arrayList;
    }

    public final String C(String outputRootPath) {
        File file = new File(outputRootPath);
        file.mkdirs();
        String absolutePath = new File(file, this.env.getPkgName() + ".bin").getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    public final String C0(String path) {
        String strTrimStart = StringsKt.trimStart(StringsKt.replace$default(StringsKt.trim((CharSequence) path).toString(), "\\", "/", false, 4, (Object) null), '/');
        if (StringsKt.isBlank(strTrimStart) || StringsKt.startsWith$default(strTrimStart, "images/", false, 2, (Object) null)) {
            return strTrimStart;
        }
        return "images/" + strTrimStart;
    }

    public final List<btl> D(List<TemplateSlotPackResult> slotResults, int screenW, int screenH) {
        String str;
        ArrayList arrayList = new ArrayList();
        for (TemplateSlotPackResult templateSlotPackResult : slotResults) {
            TemplateImageItem item = templateSlotPackResult.getItem();
            Integer numValueOf = Integer.valueOf(item.getWidthPx());
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : screenW;
            Integer numValueOf2 = Integer.valueOf(item.getHeightPx());
            if (numValueOf2.intValue() <= 0) {
                numValueOf2 = null;
            }
            int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : screenH;
            if (item.isVideoSlot() && item.getDofEnabled() && b.r(b.a, item, false, 2, null) && (str = (String) CollectionsKt.firstOrNull((List) templateSlotPackResult.c())) != null) {
                arrayList.add(z(str, item.getPositionX(), item.getPositionY(), iIntValue, iIntValue2, 0));
            }
            String strW0 = W0(templateSlotPackResult);
            if (strW0 != null) {
                arrayList.add(z(strW0, item.getPositionX(), item.getPositionY(), iIntValue, iIntValue2, 0));
            }
        }
        return arrayList;
    }

    public final TemplateTextState D0(TemplateImageItem image, TemplateTextState slot, List<TextColorOption> options, List<TemplateImageItem> imageItems) {
        String paintHex;
        m7n m7nVar = m7n.a;
        String textColorStyleCurrent = this.state.getTextColorStyleCurrent();
        n7n textPalette = this.template.getTextPalette();
        TextColorDecision textColorDecisionB = m7nVar.b(image, slot, textColorStyleCurrent, options, imageItems, textPalette != null ? textPalette.getForceTintColorHex() : null);
        if (textColorDecisionB.getTab() == TextColorTab.AUTO || textColorDecisionB.getTab() == TextColorTab.REVERSED) {
            paintHex = textColorDecisionB.getPaintHex();
        } else {
            paintHex = textColorDecisionB.getPaintHex();
            if (paintHex == null) {
                paintHex = n6n.a.i(slot.getColorHex(), options);
            }
        }
        return TemplateTextState.b(slot, null, null, null, 0, null, null, paintHex, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, false, false, 33554367, null);
    }

    public final List<StyleSpec> E(List<TemplateSlotPackResult> slotResults, List<ImageTimeStyleSpec> timeStyles, String packRoot) {
        Pair<Integer, Integer> pairB1 = b1();
        int iIntValue = pairB1.component1().intValue();
        int iIntValue2 = pairB1.component2().intValue();
        HealthBindingSpec healthBindingSpecT0 = T0();
        return healthBindingSpecT0 != null ? y(slotResults, timeStyles, healthBindingSpecT0, iIntValue, iIntValue2, packRoot) : CollectionsKt.listOf(new StyleSpec(O(D(slotResults, iIntValue, iIntValue2), timeStyles, CollectionsKt.emptyList()), null, 2, null));
    }

    public final TemplateTimeState E0(TemplateUiState state, TemplateImageItem image, TemplateTimeState base) {
        List<TextColorOption> listEmptyList;
        String paintHex;
        w53<ColorChoice> w53VarD;
        hen henVar = this.timePalette;
        TimeStyleChoice timeStyleChoiceL = henVar != null ? henVar.l(base.getTimeStyleId()) : null;
        boolean z = timeStyleChoiceL != null && timeStyleChoiceL.getSupportColor();
        hen henVar2 = this.timePalette;
        if (henVar2 == null || (w53VarD = henVar2.d()) == null) {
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
        String colorHex = base.getColorHex();
        if (colorHex == null) {
            colorHex = base.getFinalColorHex();
        }
        String str = colorHex;
        gen genVar = gen.a;
        String timeColorStyleCurrent = state.getTimeColorStyleCurrent();
        hen henVar3 = this.timePalette;
        TextColorDecision textColorDecisionC = genVar.c(image, z, timeColorStyleCurrent, list, str, henVar3 != null ? henVar3.getForceTintColorHex() : null, timeStyleChoiceL != null ? timeStyleChoiceL.getDefaultColorHex() : null);
        if (!z || textColorDecisionC.getTab() == TextColorTab.AUTO || textColorDecisionC.getTab() == TextColorTab.REVERSED) {
            paintHex = textColorDecisionC.getPaintHex();
        } else {
            paintHex = textColorDecisionC.getPaintHex();
            if (paintHex == null) {
                paintHex = n6n.a.i(str, list);
            }
        }
        return genVar.a(base, paintHex);
    }

    public final WidgetCustomColorSpec F(HealthBindingSpec healthSpec, List<TemplateSlotPackResult> slotResults) {
        MatchedColorInfo matched;
        List<Integer> listC = healthSpec.c();
        if (listC.isEmpty()) {
            hnp.g("TemplateApplyMapper", "buildLinkageWidgetCustomColor skip: endValues empty");
            return null;
        }
        if (!qpp.a.a()) {
            hnp.d("TemplateApplyMapper", "buildLinkageWidgetCustomColor skip: firmware unsupported / no tint");
            return null;
        }
        rpp widgetPalette = this.template.getWidgetPalette();
        String defaultTintColorHex = widgetPalette != null ? widgetPalette.getDefaultTintColorHex() : null;
        rpp widgetPalette2 = this.template.getWidgetPalette();
        String forceTintColorHex = widgetPalette2 != null ? widgetPalette2.getForceTintColorHex() : null;
        List<Integer> list = listC;
        ArrayList<String> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i2 = 0;
        int i3 = 0;
        for (Object obj : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((Number) obj).intValue();
            TemplateSlotPackResult templateSlotPackResult = (TemplateSlotPackResult) CollectionsKt.getOrNull(slotResults, i3);
            TemplateImageItem item = templateSlotPackResult != null ? templateSlotPackResult.getItem() : null;
            arrayList.add(aqp.a.b(true, true, (item == null || (matched = item.getMatched()) == null) ? null : matched.getColor(), null, defaultTintColorHex, forceTintColorHex));
            i3 = i4;
        }
        if (!arrayList.isEmpty()) {
            for (String str : arrayList) {
                if (str == null || StringsKt.isBlank(str)) {
                    hnp.g("TemplateApplyMapper", "buildLinkageWidgetCustomColor skip: missing tint");
                    return null;
                }
            }
        }
        ArrayList<WidgetCustomColorRow> arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Object obj2 : list) {
            int i5 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            int iIntValue = ((Number) obj2).intValue();
            String str2 = (String) arrayList.get(i2);
            if (str2 == null) {
                return null;
            }
            arrayList2.add(new WidgetCustomColorRow(str2, str2, str2, iIntValue));
            i2 = i5;
        }
        HealthBoundType boundType = healthSpec.getBoundType();
        int size = arrayList2.size();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (WidgetCustomColorRow widgetCustomColorRow : arrayList2) {
            arrayList3.add("tint:" + widgetCustomColorRow.getTint() + " endValue:" + widgetCustomColorRow.getEndValue());
        }
        hnp.d("TemplateApplyMapper", "buildLinkageWidgetCustomColor ok boundType=" + boundType + " rows=" + size + " colors=" + arrayList3);
        return new WidgetCustomColorSpec(healthSpec.getBoundType(), arrayList2);
    }

    public final void F0(final DefaultFaceKitService faceKit) {
        u("save watchface", new Function1() { // from class: com.oplus.aiunit.vision.vnm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateApplyMapper.G0(faceKit, (Function1) obj);
            }
        });
        final boolean wristFreeScreenOn = this.env.getWristFreeScreenOn();
        hnp.a("TemplateApplyMapper", "export start packWatchFace wristFreeScreenOn=" + wristFreeScreenOn);
        u("pack watchface", new Function1() { // from class: com.oplus.aiunit.vision.wnm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateApplyMapper.H0(faceKit, wristFreeScreenOn, (Function1) obj);
            }
        });
    }

    public final MediaSources G(List<TemplateImageItem> items) {
        if (this.imagePalette == null || items.isEmpty()) {
            return new MediaSources(CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList());
        }
        if (this.imagePalette.getContentType().isMulti()) {
            return H(items);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        for (Object obj : items) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TemplateImageItem templateImageItem = (TemplateImageItem) obj;
            if (templateImageItem.isVideoSlot()) {
                String strQ1 = q1(templateImageItem);
                if (strQ1 == null || StringsKt.isBlank(strQ1)) {
                    hnp.g("TemplateApplyMapper", "buildMediaSources skip video item without source: widgetId=" + templateImageItem.getWidgetId() + " sourceUri=" + templateImageItem.getSourceUri() + " bgPath=" + templateImageItem.getBgPath());
                } else {
                    arrayList.add(strQ1);
                    arrayList2.add(strQ1);
                    String fgPath = templateImageItem.getFgPath();
                    arrayList3.add(fgPath != null ? fgPath : "");
                }
            } else {
                String bgPath = templateImageItem.getBgPath();
                if (bgPath == null || StringsKt.isBlank(bgPath)) {
                    hnp.g("TemplateApplyMapper", "buildMediaSources skip item without sourceUri: widgetId=" + templateImageItem.getWidgetId());
                } else {
                    arrayList.add(bgPath);
                    arrayList2.add(bgPath);
                    String fgPath2 = templateImageItem.getFgPath();
                    arrayList3.add(fgPath2 != null ? fgPath2 : "");
                }
            }
            i2 = i3;
        }
        return new MediaSources(arrayList, arrayList2, arrayList3);
    }

    public final MediaSources H(List<TemplateImageItem> items) {
        String str;
        String strJ;
        List<TemplateImageItem> list = items;
        Iterator<T> it = list.iterator();
        while (true) {
            str = null;
            if (!it.hasNext()) {
                strJ = null;
                break;
            }
            strJ = stm.a.j((TemplateImageItem) it.next());
            if (strJ == null || StringsKt.isBlank(strJ)) {
                strJ = null;
            }
            if (strJ != null) {
                break;
            }
        }
        if (strJ == null) {
            strJ = "";
        }
        Iterator<T> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            String strK = stm.a.k((TemplateImageItem) it2.next());
            if (strK == null || StringsKt.isBlank(strK)) {
                strK = null;
            }
            if (strK != null) {
                str = strK;
                break;
            }
        }
        return new MediaSources(CollectionsKt.listOf(strJ), CollectionsKt.listOf(strJ), CollectionsKt.listOf(str != null ? str : ""));
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object I(Context context, PackContext o3eVar, List<TemplateImageItem> list, String str, Continuation<? super List<TemplateSlotPackResult>> continuation) throws Throwable {
        TemplateApplyMapper$buildMultiMixedSlotSources$1 templateApplyMapper$buildMultiMixedSlotSources$1;
        long j;
        VideoPackExportStageTimer videoPackExportStageTimer;
        String str2;
        VideoPackExportStageTimer videoPackExportStageTimer2;
        String str3;
        long j2;
        a aVar;
        String strJ;
        List<TemplateImageItem> list2;
        String strQ0;
        String templateRootDirPath;
        kym packEditorProvider;
        boolean zSingleFrameVideoSlotExport;
        boolean z;
        boolean z2;
        Context context2;
        List<TemplateImageItem> list3;
        String str4;
        TemplateImageItem templateImageItem;
        d.SlotOverlayBundle slotOverlayBundle;
        List list4;
        VideoPackExportStageTimer videoPackExportStageTimer3;
        com assetLoader;
        long jCurrentTimeMillis;
        if (continuation instanceof TemplateApplyMapper$buildMultiMixedSlotSources$1) {
            templateApplyMapper$buildMultiMixedSlotSources$1 = (TemplateApplyMapper$buildMultiMixedSlotSources$1) continuation;
            int i2 = templateApplyMapper$buildMultiMixedSlotSources$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                templateApplyMapper$buildMultiMixedSlotSources$1.label = i2 - Integer.MIN_VALUE;
            } else {
                templateApplyMapper$buildMultiMixedSlotSources$1 = new TemplateApplyMapper$buildMultiMixedSlotSources$1(this, continuation);
            }
        }
        TemplateApplyMapper$buildMultiMixedSlotSources$1 templateApplyMapper$buildMultiMixedSlotSources$12 = templateApplyMapper$buildMultiMixedSlotSources$1;
        Object obj = templateApplyMapper$buildMultiMixedSlotSources$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = templateApplyMapper$buildMultiMixedSlotSources$12.label;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = templateApplyMapper$buildMultiMixedSlotSources$12.J$0;
            str3 = (String) templateApplyMapper$buildMultiMixedSlotSources$12.L$10;
            videoPackExportStageTimer2 = (VideoPackExportStageTimer) templateApplyMapper$buildMultiMixedSlotSources$12.L$9;
            videoPackExportStageTimer3 = (VideoPackExportStageTimer) templateApplyMapper$buildMultiMixedSlotSources$12.L$8;
            d.SlotOverlayBundle slotOverlayBundle2 = (d.SlotOverlayBundle) templateApplyMapper$buildMultiMixedSlotSources$12.L$7;
            TemplateImageItem templateImageItem2 = (TemplateImageItem) templateApplyMapper$buildMultiMixedSlotSources$12.L$6;
            list4 = (List) templateApplyMapper$buildMultiMixedSlotSources$12.L$4;
            String str5 = (String) templateApplyMapper$buildMultiMixedSlotSources$12.L$3;
            list3 = (List) templateApplyMapper$buildMultiMixedSlotSources$12.L$2;
            Context context3 = (Context) templateApplyMapper$buildMultiMixedSlotSources$12.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                z = false;
                z2 = true;
                slotOverlayBundle = slotOverlayBundle2;
                templateImageItem = templateImageItem2;
                str4 = str5;
                context2 = context3;
                videoPackExportStageTimer2.d(str3, System.currentTimeMillis() - j2);
                TemplateVideoPackExporter.SlotDepthExport slotDepthExport = (TemplateVideoPackExporter.SlotDepthExport) obj;
                hnp.d("TemplateApplyMapper", "exportSummary multiVideoHeadlessMixed slots=" + list3.size() + " video=" + list4.size() + " static=" + (list3.size() - list4.size()) + " source=multi-standalone");
                jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    TemplateSlotPackResult templateSlotPackResultA = n3n.a.a(new TemplateSlotPackBuildParams(context2, slotDepthExport, templateImageItem, 0, str4, this.env.getTemplateRootDirPath(), slotOverlayBundle, false, true, true, this.env.getExportMode() != TemplateExportMode.APPLY ? z2 : z, null, this.env.getExportMode(), 2048, null));
                    videoPackExportStageTimer3.d("copyToPack", System.currentTimeMillis() - jCurrentTimeMillis);
                    videoPackExportStageTimer3.b("videoSlots=" + list4.size() + " staticSlots=" + (list3.size() - list4.size()));
                    return CollectionsKt.listOf(templateSlotPackResultA);
                } catch (Throwable th) {
                    videoPackExportStageTimer3.d("copyToPack", System.currentTimeMillis() - jCurrentTimeMillis);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                videoPackExportStageTimer2.d(str3, System.currentTimeMillis() - j2);
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (((TemplateImageItem) obj2).isVideoSlot()) {
                arrayList.add(obj2);
            }
        }
        if (arrayList.isEmpty()) {
            templateApplyMapper$buildMultiMixedSlotSources$12.L$0 = SpillingKt.nullOutSpilledVariable(context);
            templateApplyMapper$buildMultiMixedSlotSources$12.L$1 = SpillingKt.nullOutSpilledVariable(o3eVar);
            templateApplyMapper$buildMultiMixedSlotSources$12.L$2 = SpillingKt.nullOutSpilledVariable(list);
            templateApplyMapper$buildMultiMixedSlotSources$12.L$3 = SpillingKt.nullOutSpilledVariable(str);
            templateApplyMapper$buildMultiMixedSlotSources$12.L$4 = SpillingKt.nullOutSpilledVariable(arrayList);
            templateApplyMapper$buildMultiMixedSlotSources$12.label = 1;
            Object objJ = J(context, o3eVar, list, str, templateApplyMapper$buildMultiMixedSlotSources$12);
            if (objJ != coroutine_suspended) {
                return objJ;
            }
        } else {
            Pair<Integer, Integer> pairB1 = b1();
            int iIntValue = pairB1.component1().intValue();
            int iIntValue2 = pairB1.component2().intValue();
            com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVar2 = this.imagePalette;
            List<TemplateImageItem> listC = (aVar2 == null || (assetLoader = this.template.getAssetLoader()) == null) ? null : qtm.a.c(aVar2, assetLoader);
            if (listC == null) {
                listC = CollectionsKt.emptyList();
            }
            TemplateImageItem templateImageItemZ0 = Z0(list);
            d.SlotOverlayBundle slotOverlayBundleK = d.k(d.a, o3eVar.getState(), this.textPalette, false, true, 4, null);
            VideoPackExportStageTimer videoPackExportStageTimer4 = new VideoPackExportStageTimer(0, "applyMultiVideoExport");
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            try {
                aVar = a.a;
                com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVar3 = this.imagePalette;
                if (aVar3 != null) {
                    try {
                        strJ = aVar3.j();
                    } catch (Throwable th3) {
                        th = th3;
                        j2 = jCurrentTimeMillis2;
                        videoPackExportStageTimer2 = videoPackExportStageTimer4;
                        str3 = "glExport";
                        videoPackExportStageTimer2.d(str3, System.currentTimeMillis() - j2);
                        throw th;
                    }
                } else {
                    strJ = null;
                }
                list2 = listC;
                strQ0 = q0();
                templateRootDirPath = this.env.getTemplateRootDirPath();
                packEditorProvider = this.env.getPackEditorProvider();
                zSingleFrameVideoSlotExport = this.env.getExportMode().singleFrameVideoSlotExport(true);
                templateApplyMapper$buildMultiMixedSlotSources$12.L$0 = context;
                templateApplyMapper$buildMultiMixedSlotSources$12.L$1 = SpillingKt.nullOutSpilledVariable(o3eVar);
                templateApplyMapper$buildMultiMixedSlotSources$12.L$2 = list;
                templateApplyMapper$buildMultiMixedSlotSources$12.L$3 = str;
                templateApplyMapper$buildMultiMixedSlotSources$12.L$4 = arrayList;
                templateApplyMapper$buildMultiMixedSlotSources$12.L$5 = SpillingKt.nullOutSpilledVariable(list2);
                templateApplyMapper$buildMultiMixedSlotSources$12.L$6 = templateImageItemZ0;
                templateApplyMapper$buildMultiMixedSlotSources$12.L$7 = slotOverlayBundleK;
                templateApplyMapper$buildMultiMixedSlotSources$12.L$8 = videoPackExportStageTimer4;
                templateApplyMapper$buildMultiMixedSlotSources$12.L$9 = videoPackExportStageTimer4;
                templateApplyMapper$buildMultiMixedSlotSources$12.L$10 = "glExport";
                templateApplyMapper$buildMultiMixedSlotSources$12.L$11 = SpillingKt.nullOutSpilledVariable(templateApplyMapper$buildMultiMixedSlotSources$12);
                templateApplyMapper$buildMultiMixedSlotSources$12.I$0 = iIntValue;
                templateApplyMapper$buildMultiMixedSlotSources$12.I$1 = iIntValue2;
                templateApplyMapper$buildMultiMixedSlotSources$12.I$2 = 0;
                templateApplyMapper$buildMultiMixedSlotSources$12.J$0 = jCurrentTimeMillis2;
                templateApplyMapper$buildMultiMixedSlotSources$12.I$3 = 0;
                templateApplyMapper$buildMultiMixedSlotSources$12.label = 2;
                videoPackExportStageTimer = videoPackExportStageTimer4;
                j = jCurrentTimeMillis2;
                z = false;
                z2 = true;
                str2 = "glExport";
            } catch (Throwable th4) {
                th = th4;
                j = jCurrentTimeMillis2;
                videoPackExportStageTimer = videoPackExportStageTimer4;
                str2 = "glExport";
            }
            try {
                Object objA = aVar.a(context, list, list2, templateImageItemZ0, iIntValue, iIntValue2, strJ, strQ0, str, templateRootDirPath, slotOverlayBundleK, packEditorProvider, zSingleFrameVideoSlotExport, templateApplyMapper$buildMultiMixedSlotSources$12);
                if (objA != coroutine_suspended) {
                    context2 = context;
                    list3 = list;
                    str4 = str;
                    obj = objA;
                    templateImageItem = templateImageItemZ0;
                    slotOverlayBundle = slotOverlayBundleK;
                    list4 = arrayList;
                    videoPackExportStageTimer2 = videoPackExportStageTimer;
                    videoPackExportStageTimer3 = videoPackExportStageTimer2;
                    str3 = str2;
                    j2 = j;
                    videoPackExportStageTimer2.d(str3, System.currentTimeMillis() - j2);
                    TemplateVideoPackExporter.SlotDepthExport slotDepthExport2 = (TemplateVideoPackExporter.SlotDepthExport) obj;
                    hnp.d("TemplateApplyMapper", "exportSummary multiVideoHeadlessMixed slots=" + list3.size() + " video=" + list4.size() + " static=" + (list3.size() - list4.size()) + " source=multi-standalone");
                    jCurrentTimeMillis = System.currentTimeMillis();
                    TemplateSlotPackResult templateSlotPackResultA2 = n3n.a.a(new TemplateSlotPackBuildParams(context2, slotDepthExport2, templateImageItem, 0, str4, this.env.getTemplateRootDirPath(), slotOverlayBundle, false, true, true, this.env.getExportMode() != TemplateExportMode.APPLY ? z2 : z, null, this.env.getExportMode(), 2048, null));
                    videoPackExportStageTimer3.d("copyToPack", System.currentTimeMillis() - jCurrentTimeMillis);
                    videoPackExportStageTimer3.b("videoSlots=" + list4.size() + " staticSlots=" + (list3.size() - list4.size()));
                    return CollectionsKt.listOf(templateSlotPackResultA2);
                }
            } catch (Throwable th5) {
                th = th5;
                videoPackExportStageTimer2 = videoPackExportStageTimer;
                str3 = str2;
                j2 = j;
                videoPackExportStageTimer2.d(str3, System.currentTimeMillis() - j2);
                throw th;
            }
        }
        return coroutine_suspended;
    }

    public final void I0(String packRoot, PackContext ctx) {
        ImageContentType contentType;
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVar = this.imagePalette;
        if (aVar == null || (contentType = aVar.getContentType()) == null || !contentType.isMulti()) {
            int i2 = 0;
            for (Object obj : a1(ctx.getState())) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                TemplateImageItem templateImageItem = (TemplateImageItem) obj;
                u0(templateImageItem.getUserImagePath(), packRoot, null, i2, templateImageItem);
                u0(templateImageItem.getDofBitmapPath(), packRoot, null, i2, templateImageItem);
                u0(templateImageItem.getDofMaskPath(), packRoot, null, i2, templateImageItem);
                u0(templateImageItem.getBorderDofBitmapPath(), packRoot, null, i2, templateImageItem);
                u0(templateImageItem.getSourceUri(), packRoot, null, i2, templateImageItem);
                u0(templateImageItem.getCover(), packRoot, null, i2, templateImageItem);
                u0(templateImageItem.getVideoFusedUri(), packRoot, null, i2, templateImageItem);
                i2 = i3;
            }
        }
        v0(packRoot, ctx);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object J(Context context, PackContext o3eVar, List<TemplateImageItem> list, String str, Continuation<? super List<TemplateSlotPackResult>> continuation) {
        TemplateApplyMapper$buildMultiStaticSlotSources$1 templateApplyMapper$buildMultiStaticSlotSources$1;
        Context context2;
        TemplateImageItem templateImageItem;
        d.SlotOverlayBundle slotOverlayBundle;
        String str2;
        List<TemplateImageItem> list2;
        com assetLoader;
        if (continuation instanceof TemplateApplyMapper$buildMultiStaticSlotSources$1) {
            templateApplyMapper$buildMultiStaticSlotSources$1 = (TemplateApplyMapper$buildMultiStaticSlotSources$1) continuation;
            int i2 = templateApplyMapper$buildMultiStaticSlotSources$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                templateApplyMapper$buildMultiStaticSlotSources$1.label = i2 - Integer.MIN_VALUE;
            } else {
                templateApplyMapper$buildMultiStaticSlotSources$1 = new TemplateApplyMapper$buildMultiStaticSlotSources$1(this, continuation);
            }
        }
        TemplateApplyMapper$buildMultiStaticSlotSources$1 templateApplyMapper$buildMultiStaticSlotSources$12 = templateApplyMapper$buildMultiStaticSlotSources$1;
        Object objH = templateApplyMapper$buildMultiStaticSlotSources$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = templateApplyMapper$buildMultiStaticSlotSources$12.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objH);
            Pair<Integer, Integer> pairB1 = b1();
            int iIntValue = pairB1.component1().intValue();
            int iIntValue2 = pairB1.component2().intValue();
            com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVar = this.imagePalette;
            List<TemplateImageItem> listC = (aVar == null || (assetLoader = this.template.getAssetLoader()) == null) ? null : qtm.a.c(aVar, assetLoader);
            if (listC == null) {
                listC = CollectionsKt.emptyList();
            }
            List<TemplateImageItem> list3 = listC;
            TemplateImageItem templateImageItemZ0 = Z0(list);
            d.SlotOverlayBundle slotOverlayBundleK = d.k(d.a, o3eVar.getState(), this.textPalette, false, true, 4, null);
            TemplateVideoPackExporter templateVideoPackExporter = TemplateVideoPackExporter.a;
            com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVar2 = this.imagePalette;
            String strJ = aVar2 != null ? aVar2.j() : null;
            String strQ0 = q0();
            templateApplyMapper$buildMultiStaticSlotSources$12.L$0 = context;
            templateApplyMapper$buildMultiStaticSlotSources$12.L$1 = SpillingKt.nullOutSpilledVariable(o3eVar);
            templateApplyMapper$buildMultiStaticSlotSources$12.L$2 = list;
            templateApplyMapper$buildMultiStaticSlotSources$12.L$3 = str;
            templateApplyMapper$buildMultiStaticSlotSources$12.L$4 = SpillingKt.nullOutSpilledVariable(list3);
            templateApplyMapper$buildMultiStaticSlotSources$12.L$5 = templateImageItemZ0;
            templateApplyMapper$buildMultiStaticSlotSources$12.L$6 = slotOverlayBundleK;
            templateApplyMapper$buildMultiStaticSlotSources$12.I$0 = iIntValue;
            templateApplyMapper$buildMultiStaticSlotSources$12.I$1 = iIntValue2;
            templateApplyMapper$buildMultiStaticSlotSources$12.label = 1;
            objH = templateVideoPackExporter.H(context, list, list3, templateImageItemZ0, iIntValue, iIntValue2, strJ, strQ0, slotOverlayBundleK, templateApplyMapper$buildMultiStaticSlotSources$12);
            if (objH == coroutine_suspended) {
                return coroutine_suspended;
            }
            context2 = context;
            templateImageItem = templateImageItemZ0;
            slotOverlayBundle = slotOverlayBundleK;
            str2 = str;
            list2 = list;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d.SlotOverlayBundle slotOverlayBundle2 = (d.SlotOverlayBundle) templateApplyMapper$buildMultiStaticSlotSources$12.L$6;
            TemplateImageItem templateImageItem2 = (TemplateImageItem) templateApplyMapper$buildMultiStaticSlotSources$12.L$5;
            String str3 = (String) templateApplyMapper$buildMultiStaticSlotSources$12.L$3;
            list2 = (List) templateApplyMapper$buildMultiStaticSlotSources$12.L$2;
            Context context3 = (Context) templateApplyMapper$buildMultiStaticSlotSources$12.L$0;
            ResultKt.throwOnFailure(objH);
            slotOverlayBundle = slotOverlayBundle2;
            templateImageItem = templateImageItem2;
            str2 = str3;
            context2 = context3;
        }
        TemplateVideoPackExporter.SlotDepthExport slotDepthExport = (TemplateVideoPackExporter.SlotDepthExport) objH;
        TemplateSlotPackResult templateSlotPackResultA = t1n.a.a(new TemplateSlotPackBuildParams(context2, slotDepthExport, templateImageItem, 0, str2, this.env.getTemplateRootDirPath(), slotOverlayBundle, false, true, false, this.env.getExportMode() == TemplateExportMode.APPLY, null, this.env.getExportMode(), 2560, null));
        hnp.d("TemplateApplyMapper", "exportSummary multi totalSlots=" + list2.size() + " successSlots=1 bg=" + templateSlotPackResultA.c().size() + " fg=" + templateSlotPackResultA.f().size() + " retryCount=" + slotDepthExport.getRetryCount());
        return CollectionsKt.listOf(templateSlotPackResultA);
    }

    public final void J0(PackContext ctx, String packRoot) {
        L0(ctx, packRoot);
    }

    public final LayeredResources K(TemplateSlotPackResult result, int x, int y, int w, int h) {
        TemplateApplyMapper templateApplyMapper;
        int i2;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String str = (String) CollectionsKt.firstOrNull((List) result.d());
        if (str == null) {
            str = (String) CollectionsKt.firstOrNull((List) result.c());
        }
        String str2 = str;
        if (str2 != null) {
            btl btlVarZ = z(str2, x, y, w, h, 0);
            templateApplyMapper = this;
            i2 = x;
            i3 = y;
            i4 = w;
            i5 = h;
            arrayList.add(btlVarZ);
        } else {
            templateApplyMapper = this;
            i2 = x;
            i3 = y;
            i4 = w;
            i5 = h;
        }
        String str3 = (String) CollectionsKt.firstOrNull((List) result.f());
        if (str3 != null) {
            if (Intrinsics.areEqual(str3, CollectionsKt.firstOrNull((List) result.c()))) {
                str3 = null;
            }
            String str4 = str3;
            if (str4 != null) {
                arrayList2.add(templateApplyMapper.z(str4, i2, i3, i4, i5, 0));
            }
        }
        return new LayeredResources(arrayList, arrayList2);
    }

    public final Pair<String, String> K0(List<TemplateSlotPackResult> slotResults, String packRoot) {
        File file = new File(packRoot, "images/health_vja");
        file.mkdirs();
        File file2 = new File(packRoot, "images/health_pda");
        file2.mkdirs();
        int i2 = 0;
        for (Object obj : slotResults) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TemplateSlotPackResult templateSlotPackResult = (TemplateSlotPackResult) obj;
            b0(packRoot, new File(file, String.valueOf(i2)), X0(packRoot, i2, templateSlotPackResult.getItem(), templateSlotPackResult.c()), "jpg");
            c0(this, packRoot, new File(file2, String.valueOf(i2)), templateSlotPackResult.f(), null, 8, null);
            File file3 = new File(file, i2 + "/00.jpg");
            File file4 = new File(file2, i2 + "/00.png");
            gva gvaVar = gva.a;
            if (!file3.isFile()) {
                file3 = null;
            }
            if (!file4.isFile()) {
                file4 = null;
            }
            gvaVar.g(i2, packRoot, file3, file4);
            i2 = i3;
        }
        hnp.d("TemplateApplyMapper", "prepareHealthLinkageResources done vja=" + file.getAbsolutePath() + " pda=" + file2.getAbsolutePath() + " slots=" + slotResults.size());
        return TuplesKt.to("health_vja", "health_pda");
    }

    public final LayeredResources L(TemplateSlotPackResult result, boolean multiHasVideoSlot) {
        int positionY;
        int i2;
        int i3;
        int i4;
        Pair<Integer, Integer> pairB1 = b1();
        int iIntValue = pairB1.component1().intValue();
        int iIntValue2 = pairB1.component2().intValue();
        TemplateImageItem item = result.getItem();
        Integer numValueOf = Integer.valueOf(item.getWidthPx());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue3 = numValueOf != null ? numValueOf.intValue() : iIntValue;
        Integer numValueOf2 = Integer.valueOf(item.getHeightPx());
        Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
        int iIntValue4 = num != null ? num.intValue() : iIntValue2;
        boolean z = multiHasVideoSlot || item.isVideoSlot();
        if (multiHasVideoSlot) {
            i3 = iIntValue2;
            i2 = iIntValue;
            i4 = 0;
            positionY = 0;
        } else {
            int positionX = item.getPositionX();
            positionY = item.getPositionY();
            i2 = iIntValue3;
            i3 = iIntValue4;
            i4 = positionX;
        }
        return z ? N(result, i4, positionY, i2, i3) : K(result, i4, positionY, i2, i3);
    }

    public final void L0(PackContext ctx, String packRoot) {
        q1n q1nVar = q1n.a;
        File fileK = q1nVar.k(packRoot);
        d0(ctx.getEnv().getPreviewFilePath(), fileK, "preview.png");
        String strS0 = S0(ctx.getEnv().getEditFilePath(), CollectionsKt.listOf((Object[]) new String[]{q1nVar.d(packRoot, "preview.png").getAbsolutePath(), ctx.getEnv().getPreviewFilePath()}));
        d0(strS0, fileK, "edit.png");
        d0(strS0, fileK, "preview_small.png");
        if (ctx.getEnv().getMirrorCoverToImageRoot()) {
            if (q1nVar.y(packRoot)) {
                return;
            }
            throw new IllegalStateException("mirror custom covers to images root failed packRoot=" + packRoot);
        }
        if (q1nVar.c(packRoot)) {
            return;
        }
        throw new IllegalStateException("clear images root covers failed packRoot=" + packRoot);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<StyleSpec> M(PackContext ctx, String packRoot, List<TemplateSlotPackResult> slotResults) {
        boolean z;
        StyleSpec styleSpec;
        ImageContentType contentType;
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVar = this.imagePalette;
        if (aVar == null || (contentType = aVar.getContentType()) == null) {
            z = false;
        } else {
            z = true;
            if (contentType.isMulti()) {
                List<TemplateImageItem> listA1 = a1(ctx.getState());
                if (!(listA1 instanceof Collection) || !listA1.isEmpty()) {
                    Iterator<T> it = listA1.iterator();
                    while (it.hasNext()) {
                        if (((TemplateImageItem) it.next()).isVideoSlot()) {
                            break;
                        }
                    }
                    z = false;
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (TemplateSlotPackResult templateSlotPackResult : slotResults) {
            LayeredResources layeredResourcesL = L(templateSlotPackResult, z);
            if (layeredResourcesL.a().isEmpty() && layeredResourcesL.b().isEmpty()) {
                hnp.g("TemplateApplyMapper", "buildRegularTemplateStyles skip empty resources slot=" + templateSlotPackResult.getSlotIndex());
                styleSpec = null;
            } else {
                styleSpec = new StyleSpec(O(layeredResourcesL.a(), h1(Q(ctx, packRoot, templateSlotPackResult.getItem(), Integer.valueOf(templateSlotPackResult.getSlotIndex()))), layeredResourcesL.b()), W(g1(ctx.getState(), templateSlotPackResult.getItem(), Integer.valueOf(templateSlotPackResult.getSlotIndex())), templateSlotPackResult.getItem()));
            }
            if (styleSpec != null) {
                arrayList.add(styleSpec);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object M0(Context context, PackContext o3eVar, Continuation<? super PreparedPackContext> continuation) {
        TemplateApplyMapper$preparePackResources$1 templateApplyMapper$preparePackResources$1;
        TemplateApplyMapper templateApplyMapper;
        PackContext o3eVar2;
        String str;
        ImageContentType contentType;
        if (continuation instanceof TemplateApplyMapper$preparePackResources$1) {
            templateApplyMapper$preparePackResources$1 = (TemplateApplyMapper$preparePackResources$1) continuation;
            int i2 = templateApplyMapper$preparePackResources$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                templateApplyMapper$preparePackResources$1.label = i2 - Integer.MIN_VALUE;
            } else {
                templateApplyMapper$preparePackResources$1 = new TemplateApplyMapper$preparePackResources$1(this, continuation);
            }
        }
        TemplateApplyMapper$preparePackResources$1 templateApplyMapper$preparePackResources$12 = templateApplyMapper$preparePackResources$1;
        Object objM0 = templateApplyMapper$preparePackResources$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = templateApplyMapper$preparePackResources$12.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objM0);
            String strO0 = O0(o3eVar);
            hnp.a("TemplateApplyMapper", "preparePackResources packRoot=" + strO0);
            File file = new File(strO0, "images");
            file.mkdirs();
            a0(file);
            t0(strO0, o3eVar);
            J0(o3eVar, strO0);
            templateApplyMapper$preparePackResources$12.L$0 = SpillingKt.nullOutSpilledVariable(context);
            templateApplyMapper$preparePackResources$12.L$1 = o3eVar;
            templateApplyMapper$preparePackResources$12.L$2 = strO0;
            templateApplyMapper$preparePackResources$12.L$3 = SpillingKt.nullOutSpilledVariable(file);
            templateApplyMapper$preparePackResources$12.label = 1;
            templateApplyMapper = this;
            objM0 = templateApplyMapper.m0(context, o3eVar, file, strO0, templateApplyMapper$preparePackResources$12);
            if (objM0 == coroutine_suspended) {
                return coroutine_suspended;
            }
            o3eVar2 = o3eVar;
            str = strO0;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) templateApplyMapper$preparePackResources$12.L$2;
            o3eVar2 = (PackContext) templateApplyMapper$preparePackResources$12.L$1;
            ResultKt.throwOnFailure(objM0);
            templateApplyMapper = this;
        }
        List list = (List) objM0;
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVar = templateApplyMapper.imagePalette;
        if (aVar != null && (contentType = aVar.getContentType()) != null && contentType.isMulti()) {
            templateApplyMapper.Y(str);
        }
        return new PreparedPackContext(str, list, templateApplyMapper.C(o3eVar2.getEnv().getOutputDirPath()));
    }

    public final LayeredResources N(TemplateSlotPackResult result, int x, int y, int w, int h) {
        TemplateApplyMapper templateApplyMapper;
        int i2;
        int i3;
        int i4;
        int i5;
        List listEmptyList;
        String strP1 = p1(result.c());
        String strP12 = p1(result.f());
        if (strP12 == null || Intrinsics.areEqual(strP12, strP1) || result.f().isEmpty()) {
            strP12 = null;
        }
        if (strP1 == null || StringsKt.isBlank(strP1)) {
            templateApplyMapper = this;
            i2 = x;
            i3 = y;
            i4 = w;
            i5 = h;
            listEmptyList = CollectionsKt.emptyList();
        } else {
            templateApplyMapper = this;
            i2 = x;
            i3 = y;
            i4 = w;
            i5 = h;
            listEmptyList = CollectionsKt.listOf(U(A0(strP1), x, y, w, h, 0));
        }
        List listEmptyList2 = (strP12 == null || StringsKt.isBlank(strP12)) ? CollectionsKt.emptyList() : CollectionsKt.listOf(templateApplyMapper.U(templateApplyMapper.A0(strP12), i2, i3, i4, i5, 0));
        if (listEmptyList.isEmpty() && listEmptyList2.isEmpty()) {
            hnp.g("TemplateApplyMapper", "buildRegularVideoLayeredResources empty slot=" + result.getSlotIndex());
        }
        return new LayeredResources(listEmptyList, listEmptyList2);
    }

    public final String N0(PackContext ctx) {
        File file = new File(this.template.getRootDir());
        File file2 = new File(ctx.getEnv().getOutputDirPath());
        if (!file2.exists()) {
            file2.mkdirs();
        }
        File file3 = new File(file2, this.env.getPkgName() + "_building");
        if (file3.exists()) {
            ep7 ep7Var = ep7.a;
            String absolutePath = file3.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            ep7Var.i(absolutePath);
        }
        ep7 ep7Var2 = ep7.a;
        String absolutePath2 = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        String absolutePath3 = file3.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath3, "getAbsolutePath(...)");
        if (!ep7Var2.f(absolutePath2, absolutePath3, false)) {
            throw new IllegalStateException("copy template dir failed: " + file.getAbsolutePath());
        }
        if (this.env.getExcludeLanguageWatchFaceNameJson()) {
            v4n v4nVar = v4n.a;
            boolean zF = v4nVar.f(file3);
            if (v4nVar.a(file3)) {
                throw new IllegalStateException("remove language_watchface_name.json failed: " + file3.getAbsolutePath());
            }
            hnp.d("TemplateApplyMapper", "preparePackRoot strip language_watchface_name.json removed=" + zF + " packRoot=" + file3.getAbsolutePath());
        }
        String absolutePath4 = file3.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath4, "getAbsolutePath(...)");
        return absolutePath4;
    }

    public final List<jsl> O(List<? extends btl> background, List<ImageTimeStyleSpec> timeStyles, List<? extends btl> foreground) {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        Iterator<T> it = background.iterator();
        while (it.hasNext()) {
            listCreateListBuilder.add(new jsl.Resource((btl) it.next()));
        }
        Iterator<T> it2 = timeStyles.iterator();
        while (it2.hasNext()) {
            listCreateListBuilder.add(new jsl.Time((ImageTimeStyleSpec) it2.next()));
        }
        Iterator<T> it3 = foreground.iterator();
        while (it3.hasNext()) {
            listCreateListBuilder.add(new jsl.Resource((btl) it3.next()));
        }
        return CollectionsKt.build(listCreateListBuilder);
    }

    public final String O0(PackContext ctx) {
        return N0(ctx);
    }

    public final List<StyleSpec> P(PackContext ctx, String packRoot, List<TemplateSlotPackResult> slotResults) {
        return S(ctx, packRoot, slotResults);
    }

    public final String P0(String path, String oldBase, String newBase) throws IOException {
        if (path != null && !StringsKt.isBlank(path)) {
            try {
                String canonicalPath = new File(path).getCanonicalPath();
                Intrinsics.checkNotNull(canonicalPath);
                if (StringsKt.startsWith$default(canonicalPath, oldBase, false, 2, (Object) null)) {
                    return new File(newBase, StringsKt.trimStart(StringsKt.removePrefix(canonicalPath, (CharSequence) oldBase), File.separatorChar)).getAbsolutePath();
                }
            } catch (Exception unused) {
            }
        }
        return path;
    }

    public final List<ImageTimeStyleSpec> Q(PackContext ctx, String packRoot, TemplateImageItem item, Integer slotIndex) {
        return B(ctx, packRoot, g1(ctx.getState(), item, slotIndex));
    }

    public final TemplateImageItem Q0(TemplateImageItem item, int slotIndex) {
        String strL;
        Object next;
        if (item.getBehindTime() && !item.getLocked() && ((strL = stm.a.l(item)) == null || StringsKt.isBlank(strL) || !new File(strL).exists())) {
            List listFilterNotNull = CollectionsKt.filterNotNull(CollectionsKt.listOf((Object[]) new String[]{item.getFgPath(), item.getBgPath()}));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listFilterNotNull) {
                if (!StringsKt.isBlank((String) obj)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(new File((String) it.next()));
            }
            Iterator it2 = arrayList2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                File file = (File) next;
                if (file.isFile() && file.exists()) {
                    break;
                }
            }
            File file2 = (File) next;
            String absolutePath = file2 != null ? file2.getAbsolutePath() : null;
            if (absolutePath != null && !StringsKt.isBlank(absolutePath)) {
                hnp.d("TemplateApplyMapper", "resolvePackImageItems remap multi slot=" + slotIndex + " widgetId=" + item.getWidgetId() + " -> " + absolutePath);
                return TemplateImageItem.copy$default(item, absolutePath, absolutePath, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -4, -1, 3, null);
            }
        }
        return item;
    }

    public final String R0(String sourcePath, String packRoot) {
        Object next;
        File file = new File(sourcePath);
        if (file.isAbsolute()) {
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            return absolutePath;
        }
        List listListOf = CollectionsKt.listOf((Object[]) new File[]{new File(packRoot, sourcePath), new File(this.template.getRootDir(), sourcePath), new File(this.env.getTemplateRootDirPath(), sourcePath)});
        Iterator it = listListOf.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((File) next).exists()) {
                break;
            }
        }
        File file2 = (File) next;
        if (file2 != null) {
            String absolutePath2 = file2.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
            return absolutePath2;
        }
        String absolutePath3 = ((File) CollectionsKt.first(listListOf)).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath3, "getAbsolutePath(...)");
        return absolutePath3;
    }

    public final List<StyleSpec> S(PackContext ctx, String packRoot, List<TemplateSlotPackResult> slotResults) {
        ImageContentType contentType;
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVar = this.imagePalette;
        List<StyleSpec> listM = (aVar == null || (contentType = aVar.getContentType()) == null || !contentType.isLinkage()) ? M(ctx, packRoot, slotResults) : E(slotResults, R(this, ctx, packRoot, null, null, 12, null), packRoot);
        if (listM.isEmpty()) {
            throw new IllegalStateException("buildTemplateStyles failed: styles empty");
        }
        return listM;
    }

    public final String S0(String preferred, List<String> fallbackPaths) {
        Object next;
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        listCreateListBuilder.add(preferred);
        listCreateListBuilder.addAll(fallbackPaths);
        List listFilterNotNull = CollectionsKt.filterNotNull(CollectionsKt.build(listCreateListBuilder));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listFilterNotNull, 10));
        Iterator it = listFilterNotNull.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            if (new File((String) next).exists()) {
                break;
            }
        }
        String str = (String) next;
        return str == null ? (String) CollectionsKt.firstOrNull((List) arrayList2) : str;
    }

    public final List<TextOverride> T() {
        ImageContentType contentType;
        n7n n7nVar = this.textPalette;
        if (n7nVar == null) {
            return CollectionsKt.emptyList();
        }
        List<TemplateImageItem> listB = jzm.a.b(this.state);
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVar = this.imagePalette;
        if (aVar == null || (contentType = aVar.getContentType()) == null) {
            contentType = ImageContentType.NORMAL;
        }
        w53<ColorChoice> w53VarD = n7nVar.d();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(w53VarD, 10));
        for (ColorChoice colorChoice : w53VarD) {
            arrayList.add(new TextColorOption(colorChoice.getId(), colorChoice.c()));
        }
        List<TemplateTextState> listO = this.state.o();
        ArrayList arrayList2 = new ArrayList();
        for (TemplateTextState templateTextState : listO) {
            TemplateTextState templateTextStateD0 = D0(V0(templateTextState, listB, contentType), templateTextState, arrayList, contentType.isMulti() ? listB : CollectionsKt.emptyList());
            String text = templateTextState.getText();
            String str = (text == null || text.length() <= 0) ? null : text;
            String colorHex = templateTextStateD0.getColorHex();
            String str2 = (colorHex == null || StringsKt.isBlank(colorHex)) ? null : colorHex;
            String strB = n7nVar.b(templateTextState.getFontId(), templateTextState.getSlotId());
            Float textSize = templateTextState.getTextSize();
            Integer numValueOf = textSize != null ? Integer.valueOf((int) textSize.floatValue()) : null;
            TextOverride textOverride = (str == null && str2 == null && strB == null && numValueOf == null) ? null : new TextOverride(templateTextState.getSlotId(), null, str, str2, strB, numValueOf);
            if (textOverride != null) {
                arrayList2.add(textOverride);
            }
        }
        return arrayList2;
    }

    public final HealthBindingSpec T0() {
        Object next;
        Object objM4889constructorimpl;
        List<Integer> listA;
        DataSource dataSource = this.template.getConfig().getDataSource();
        if (dataSource == null) {
            return null;
        }
        String dataSourceCategoryId = this.state.getDataSourceCategoryId();
        Iterator<T> it = dataSource.getOptions().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((DataSourceCategory) next).getCategoryId(), dataSourceCategoryId)) {
                break;
            }
        }
        DataSourceCategory dataSourceCategory = (DataSourceCategory) next;
        if (dataSourceCategory == null && (dataSourceCategory = (DataSourceCategory) CollectionsKt.firstOrNull((List) dataSource.getOptions())) == null) {
            return null;
        }
        String categoryName = dataSourceCategory.getCategoryName();
        if (StringsKt.isBlank(categoryName)) {
            categoryName = null;
        }
        if (categoryName == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(HealthBoundType.valueOf(categoryName));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        HealthBoundType healthBoundType = (HealthBoundType) objM4889constructorimpl;
        if (healthBoundType == null || (listA = ts8.a.a(dataSourceCategory.getOptions())) == null) {
            return null;
        }
        return new HealthBindingSpec(healthBoundType, "health_vja", listA, null, null, null, 56, null);
    }

    public final btl U(String frameFolder, int x, int y, int w, int h, int z) {
        Proto.DeviceInfo deviceInfoC = rc8.a.c();
        String model = deviceInfoC != null ? deviceInfoC.getModel() : null;
        if (model == null) {
            model = "";
        }
        if (((Boolean) ur5.e(model).a(new Function1() { // from class: com.oplus.aiunit.vision.ynm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TemplateApplyMapper.V((DeviceModel) obj));
            }
        })).booleanValue()) {
            return new btl.SequenceFrameRes(frameFolder, x, y, w, h, 41, null, null, 192, null);
        }
        return new btl.VjaRes(frameFolder, x, y, w, h, TemplateMultiStandaloneExport.a.n() ? 15 : null, null, null, null, null, 768, null);
    }

    public final File U0(String packRoot, String path, String fileName, String outImageName) {
        if (StringsKt.startsWith$default(path, "images", false, 2, (Object) null)) {
            return new File(packRoot, path);
        }
        q1n q1nVar = q1n.a;
        if (q1nVar.x(fileName)) {
            return new File(q1nVar.k(packRoot), fileName);
        }
        if (outImageName == null || StringsKt.isBlank(outImageName)) {
            return new File(packRoot, "images/" + fileName);
        }
        return new File(packRoot, "images/" + outImageName);
    }

    public final TemplateImageItem V0(TemplateTextState slot, List<TemplateImageItem> images, ImageContentType contentType) {
        Object obj = null;
        if (contentType.isMulti()) {
            Iterator<T> it = images.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (s0((TemplateImageItem) next)) {
                    obj = next;
                    break;
                }
            }
            TemplateImageItem templateImageItem = (TemplateImageItem) obj;
            return templateImageItem == null ? (TemplateImageItem) CollectionsKt.firstOrNull((List) images) : templateImageItem;
        }
        int i2 = 0;
        if (contentType.isLinkage()) {
            Iterator<TemplateTextState> it2 = this.state.o().iterator();
            int i3 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i3 = -1;
                    break;
                }
                if (Intrinsics.areEqual(it2.next().getSlotId(), slot.getSlotId())) {
                    break;
                }
                i3++;
            }
            if (i3 >= 0) {
                return (TemplateImageItem) CollectionsKt.getOrNull(images, i3);
            }
        }
        String relatedId = slot.getRelatedId();
        if (relatedId == null || StringsKt.isBlank(relatedId)) {
            relatedId = null;
        }
        if (relatedId != null) {
            Iterator<T> it3 = images.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Object next2 = it3.next();
                if (Intrinsics.areEqual(((TemplateImageItem) next2).getRelatedId(), relatedId)) {
                    obj = next2;
                    break;
                }
            }
            TemplateImageItem templateImageItem2 = (TemplateImageItem) obj;
            if (templateImageItem2 != null) {
                return templateImageItem2;
            }
        }
        for (Object obj2 : images) {
            int i4 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TemplateImageItem templateImageItem3 = (TemplateImageItem) obj2;
            List<TemplateTextState> listN = d.a.n(this.state, templateImageItem3, i2, images.size());
            if (!(listN instanceof Collection) || !listN.isEmpty()) {
                Iterator<T> it4 = listN.iterator();
                while (it4.hasNext()) {
                    if (Intrinsics.areEqual(((TemplateTextState) it4.next()).getSlotId(), slot.getSlotId())) {
                        return templateImageItem3;
                    }
                }
            }
            i2 = i4;
        }
        return (TemplateImageItem) CollectionsKt.firstOrNull((List) images);
    }

    public final WidgetCustomColorSpec W(TemplateTimeState timeState, TemplateImageItem item) {
        MatchedColorInfo matched;
        boolean zA = qpp.a.a();
        if (!zA) {
            hnp.d("TemplateApplyMapper", "buildWidgetCustomColor skip: firmware unsupported");
            return null;
        }
        aqp aqpVar = aqp.a;
        boolean zE = nva.a.e(this.template);
        String color = (item == null || (matched = item.getMatched()) == null) ? null : matched.getColor();
        String finalColorHex = timeState.getFinalColorHex();
        if (finalColorHex == null) {
            finalColorHex = timeState.getColorHex();
        }
        String str = finalColorHex;
        rpp widgetPalette = this.template.getWidgetPalette();
        String defaultTintColorHex = widgetPalette != null ? widgetPalette.getDefaultTintColorHex() : null;
        rpp widgetPalette2 = this.template.getWidgetPalette();
        String strB = aqpVar.b(true, zE, color, str, defaultTintColorHex, widgetPalette2 != null ? widgetPalette2.getForceTintColorHex() : null);
        if (strB == null) {
            hnp.d("TemplateApplyMapper", "buildWidgetCustomColor skip: no tint widgetId=" + (item != null ? item.getWidgetId() : null));
            return null;
        }
        hnp.d("TemplateApplyMapper", "buildWidgetCustomColor ok firmware=" + zA + " widgetId=" + (item != null ? item.getWidgetId() : null) + " tint=" + strB);
        return new WidgetCustomColorSpec(null, CollectionsKt.listOf(new WidgetCustomColorRow(strB, strB, strB, 100)));
    }

    public final String W0(TemplateSlotPackResult result) {
        ImageContentType contentType;
        TemplateImageItem item = result.getItem();
        if (!item.getDofEnabled()) {
            b bVar = b.a;
            com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVar = this.imagePalette;
            boolean z = false;
            if (aVar != null && (contentType = aVar.getContentType()) != null && contentType.isLinkage()) {
                z = true;
            }
            if (!bVar.n(item, z)) {
                String str = (String) CollectionsKt.firstOrNull((List) result.c());
                return str == null ? (String) CollectionsKt.firstOrNull((List) result.f()) : str;
            }
        }
        String str2 = (String) CollectionsKt.firstOrNull((List) result.f());
        return str2 == null ? (String) CollectionsKt.firstOrNull((List) result.c()) : str2;
    }

    public final void X(String packRoot) {
        File[] fileArrListFiles;
        File file = new File(packRoot, "images");
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    q1n q1nVar = q1n.a;
                    String name = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (q1nVar.x(name)) {
                        hnp.d("TemplateApplyMapper", "cleanupMisplacedCustomAliases removed=" + file2.getName() + " ok=" + file2.delete());
                    }
                }
            }
        }
    }

    public final List<String> X0(String packRoot, int slotIndex, TemplateImageItem item, List<String> originalFileNames) {
        if (!originalFileNames.isEmpty() && b.a.n(item, true)) {
            String str = "images/custom/" + ("bg_kit_" + slotIndex + ".jpg");
            if (new File(packRoot, str).isFile()) {
                return CollectionsKt.listOf(str);
            }
        }
        return originalFileNames;
    }

    public final void Y(String packRoot) {
        File[] fileArrListFiles;
        File file = new File(packRoot, "images");
        File file2 = new File(file, "edit_template");
        if (file2.isDirectory() && (fileArrListFiles = file2.listFiles()) != null) {
            for (File file3 : fileArrListFiles) {
                if (file3.isDirectory() && !Intrinsics.areEqual(file3.getName(), "slot_m")) {
                    Iterator it = CollectionsKt.listOf((Object[]) new String[]{"slot_fg_path.png", "save_fg.png"}).iterator();
                    while (it.hasNext()) {
                        File file4 = new File(file3, (String) it.next());
                        if (file4.exists() && !file4.delete()) {
                            hnp.g("TemplateApplyMapper", "cleanupMultiPerSlotFg failed path=" + file4.getAbsolutePath());
                        }
                    }
                }
            }
        }
        File file5 = new File(file, "slot_fg_path.png");
        if (!file5.exists()) {
            file5 = null;
        }
        if (file5 != null && !file5.delete()) {
            hnp.g("TemplateApplyMapper", "cleanupMultiPerSlotFg failed alias=" + file5.getAbsolutePath());
        }
        hnp.d("TemplateApplyMapper", "cleanupMultiPerSlotForegroundExports done packRoot=" + packRoot);
    }

    public final String Y0(String packRoot) {
        File file = new File(packRoot, "tempBin/bin");
        if (file.exists()) {
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            return absolutePath;
        }
        throw new IllegalStateException("mcu/bin directory not found in " + packRoot);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(String packRoot) {
        Object objM4889constructorimpl;
        File[] fileArrListFiles = new File(packRoot, "images/custom").listFiles();
        if (fileArrListFiles != null) {
            ArrayList<File> arrayList = new ArrayList();
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (!StringsKt.startsWith(name, "fg_kit_", true)) {
                        x0n x0nVar = x0n.a;
                        String name2 = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        if (x0nVar.a(name2)) {
                            arrayList.add(file);
                        }
                    }
                }
            }
            for (File file2 : arrayList) {
                x0n x0nVar2 = x0n.a;
                String name3 = file2.getName();
                Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                if (x0nVar2.a(name3)) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM4889constructorimpl = Result.m4889constructorimpl(BitmapFactory.decodeFile(file2.getAbsolutePath()));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                        objM4889constructorimpl = null;
                    }
                    if (objM4889constructorimpl == null) {
                        hnp.b("TemplateApplyMapper", "SHARE_LEGACY_INVALID_IMAGE file=" + file2.getAbsolutePath());
                    }
                }
                hnp.d("TemplateApplyMapper", "share cleanup legacy asset=" + file2.getName() + " ok=" + file2.delete());
            }
        }
    }

    public final TemplateImageItem Z0(List<TemplateImageItem> imageItems) {
        Object next;
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVar = this.imagePalette;
        Object next2 = null;
        String strJ = aVar != null ? aVar.j() : null;
        List<TemplateImageItem> list = imageItems;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((TemplateImageItem) next).getWidgetId(), strJ)) {
                break;
            }
        }
        TemplateImageItem templateImageItem = (TemplateImageItem) next;
        if (templateImageItem != null) {
            return templateImageItem;
        }
        Iterator<T> it2 = list.iterator();
        if (it2.hasNext()) {
            next2 = it2.next();
            if (it2.hasNext()) {
                TemplateImageItem templateImageItem2 = (TemplateImageItem) next2;
                int widthPx = templateImageItem2.getWidthPx() * templateImageItem2.getHeightPx();
                do {
                    Object next3 = it2.next();
                    TemplateImageItem templateImageItem3 = (TemplateImageItem) next3;
                    int widthPx2 = templateImageItem3.getWidthPx() * templateImageItem3.getHeightPx();
                    if (widthPx < widthPx2) {
                        next2 = next3;
                        widthPx = widthPx2;
                    }
                } while (it2.hasNext());
            }
        }
        TemplateImageItem templateImageItem4 = (TemplateImageItem) next2;
        return templateImageItem4 == null ? (TemplateImageItem) CollectionsKt.first((List) imageItems) : templateImageItem4;
    }

    public final void a0(File imageRootDir) {
        if (imageRootDir.isDirectory()) {
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{"health_vja", "health_pda"});
            File[] fileArrListFiles = imageRootDir.listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    if (file.isDirectory()) {
                        String name = file.getName();
                        Intrinsics.checkNotNull(name);
                        if (StringsKt.startsWith$default(name, "slot_", false, 2, (Object) null) || listListOf.contains(name)) {
                            Intrinsics.checkNotNull(file);
                            hnp.d("TemplateApplyMapper", "clearStaleSlotAndLinkageDirs removed=" + FilesKt.deleteRecursively(file) + " path=" + file.getAbsolutePath());
                        }
                    }
                }
            }
        }
    }

    public final List<TemplateImageItem> a1(TemplateUiState state) {
        ImageContentType contentType;
        List<TemplateImageItem> listB = jzm.a.b(state);
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVar = this.imagePalette;
        if (aVar == null || (contentType = aVar.getContentType()) == null || !contentType.isMulti()) {
            return listB;
        }
        List<TemplateImageItem> list = listB;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(Q0((TemplateImageItem) obj, i2));
            i2 = i3;
        }
        return arrayList;
    }

    public final void b0(String packRoot, File targetDir, List<String> fileNames, String fileSuffix) {
        if (fileNames.isEmpty()) {
            return;
        }
        targetDir.mkdirs();
        if (fileNames.size() <= 1) {
            String str = (String) CollectionsKt.firstOrNull((List) fileNames);
            if (str == null) {
                return;
            }
            File file = new File(packRoot, str);
            if (file.exists()) {
                FilesKt.copyTo$default(file, new File(targetDir, "00." + fileSuffix), true, 0, 4, null);
                return;
            }
            return;
        }
        int i2 = 0;
        for (Object obj : fileNames) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            File file2 = new File(packRoot, (String) obj);
            if (file2.exists()) {
                FilesKt.copyTo$default(file2, new File(targetDir, StringsKt.padStart(String.valueOf(i2), 2, '0') + "." + fileSuffix), true, 0, 4, null);
            }
            i2 = i3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair<Integer, Integer> b1() {
        int iIntValue;
        int iIntValue2;
        p3a p3aVarI;
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVar = this.imagePalette;
        TemplateRect rect = (aVar == null || (p3aVarI = aVar.i()) == null) ? null : p3aVarI.getRect();
        if (rect != null) {
            Integer numValueOf = Integer.valueOf(rect.getW());
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            iIntValue = numValueOf != null ? numValueOf.intValue() : TemplateImageItem.DEFAULT_WIDTH;
        }
        if (rect != null) {
            Integer numValueOf2 = Integer.valueOf(rect.getH());
            Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
            iIntValue2 = num != null ? num.intValue() : TemplateImageItem.DEFAULT_HEIGHT;
        }
        return TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
    }

    public final Integer c1(String dataSourceId) {
        Integer numInvoke;
        Function1<String, Integer> function1J = this.env.j();
        if (function1J != null && (numInvoke = function1J.invoke(dataSourceId)) != null) {
            return Integer.valueOf(numInvoke.intValue());
        }
        if (dataSourceId != null) {
            return StringsKt.toIntOrNull(dataSourceId);
        }
        return null;
    }

    public final void d0(String sourcePath, File sinkDir, String targetName) {
        if (sourcePath == null || StringsKt.isBlank(sourcePath)) {
            hnp.g("TemplateApplyMapper", "copyPackCoverAsset skip empty source target=" + targetName);
            return;
        }
        File file = new File(sourcePath);
        if (!file.exists()) {
            hnp.g("TemplateApplyMapper", "copyPackCoverAsset skip missing source=" + sourcePath + " target=" + targetName);
            return;
        }
        File file2 = new File(sinkDir, targetName);
        if (Intrinsics.areEqual(file.getAbsolutePath(), file2.getAbsolutePath())) {
            hnp.d("TemplateApplyMapper", "copyPackCoverAsset skip same file target=" + targetName);
            return;
        }
        if (Intrinsics.areEqual(targetName, "preview.png")) {
            File parentFile = file2.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            if (file.renameTo(file2) && file2.exists()) {
                hnp.d("TemplateApplyMapper", "copyPackCoverAsset move preview success source=" + sourcePath);
                o(file2, targetName);
                return;
            }
        }
        ep7 ep7Var = ep7.a;
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        String absolutePath2 = sinkDir.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        if (ep7Var.d(absolutePath, absolutePath2, targetName)) {
            o(file2, targetName);
            return;
        }
        throw new IllegalStateException("copy pack cover asset failed: " + sourcePath + " -> " + targetName);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair<TimeStyleChoice, String> d1(TemplateTimeState time) {
        hen henVar = this.timePalette;
        if (henVar == null) {
            return null;
        }
        TimeStyleChoice timeStyleChoiceL = henVar.l(time.getTimeStyleId());
        if (timeStyleChoiceL == null && (timeStyleChoiceL = (TimeStyleChoice) henVar.g().c()) == null) {
            return null;
        }
        String fontId = time.getFontId();
        if (fontId == null) {
            TimeFontChoice timeFontChoice = (TimeFontChoice) henVar.c(timeStyleChoiceL.getId()).c();
            if (timeFontChoice == null) {
                return null;
            }
            fontId = timeFontChoice.getId();
        } else {
            if (StringsKt.isBlank(fontId)) {
                fontId = null;
            }
            if (fontId == null) {
            }
        }
        return TuplesKt.to(timeStyleChoiceL, fontId);
    }

    public final List<TemplateImageItem> e0(List<TemplateImageItem> items, String oldBase, String newBase) throws IOException {
        String canonicalPath = new File(oldBase).getCanonicalPath();
        List<TemplateImageItem> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (TemplateImageItem templateImageItem : list) {
            String bgPath = templateImageItem.getBgPath();
            Intrinsics.checkNotNull(canonicalPath);
            String strP0 = P0(bgPath, canonicalPath, newBase);
            String strP02 = P0(templateImageItem.getFgPath(), canonicalPath, newBase);
            String strP03 = P0(templateImageItem.getSourceUri(), canonicalPath, newBase);
            String strP04 = P0(templateImageItem.getCover(), canonicalPath, newBase);
            String strP05 = P0(templateImageItem.getUserImagePath(), canonicalPath, newBase);
            String strP06 = P0(templateImageItem.getDofBitmapPath(), canonicalPath, newBase);
            String strP07 = P0(templateImageItem.getDofMaskPath(), canonicalPath, newBase);
            String strP08 = P0(templateImageItem.getBorderDofBitmapPath(), canonicalPath, newBase);
            String strP09 = P0(templateImageItem.getVideoFusedUri(), canonicalPath, newBase);
            arrayList.add(TemplateImageItem.copy$default(templateImageItem, strP0, strP02, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, strP03, strP04, false, null, strP05, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, strP06, strP07, 0L, null, null, P0(templateImageItem.getVideoMaskUri(), canonicalPath, newBase), P0(templateImageItem.getVideoStrokeMaskUri(), canonicalPath, newBase), strP09, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, strP08, P0(templateImageItem.getStrokeCoverImagePath(), canonicalPath, newBase), P0(templateImageItem.getStrokeBlackSourceVideoPath(), canonicalPath, newBase), null, null, -79691780, 535941119, 3, null));
        }
        return arrayList;
    }

    public final File e1(String rel, String packRoot) {
        String strR0 = R0(C0(rel), packRoot);
        return new File(strR0).exists() ? new File(strR0) : new File(R0(rel, packRoot));
    }

    public final DefaultFaceKitService f0(final String packRoot, final String pkgName) {
        final DefaultFaceKitService defaultFaceKitService = new DefaultFaceKitService();
        hnp.a("TemplateApplyMapper", "createAndLoadFaceKit loadWatchFace success manifest=" + ((WatchFaceParseResult) u("load watchface", new Function1() { // from class: com.oplus.aiunit.vision.tnm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateApplyMapper.g0(defaultFaceKitService, packRoot, pkgName, (Function1) obj);
            }
        })).getManifest());
        return defaultFaceKitService;
    }

    public final File f1(String path, TemplateImageItem item, int slotIndex) {
        File fileE;
        String name = new File(path).getName();
        Intrinsics.checkNotNull(name);
        if (StringsKt.isBlank(name)) {
            return null;
        }
        q1n q1nVar = q1n.a;
        String strA = q1nVar.A(path);
        if (strA != null && (fileE = q1n.E(q1nVar, q0(), strA, name, null, 8, null)) != null) {
            return fileE;
        }
        if (slotIndex < 0 || item == null) {
            return null;
        }
        return q1nVar.D(q0(), q1nVar.C(item, slotIndex), name, Integer.valueOf(slotIndex));
    }

    public final TemplateTimeState g1(TemplateUiState state, TemplateImageItem item, Integer slotIndex) {
        TemplateTimeState templateTimeStateF = state.getTimeRender().f();
        if (item != null && slotIndex != null && slotIndex.intValue() >= 0) {
            TemplateTimeState templateTimeStateG = state.getTimeRender().g(r1n.a(item, slotIndex.intValue()));
            if (templateTimeStateG != null) {
                templateTimeStateF = templateTimeStateG;
            }
        }
        TemplateTimeState templateTimeStateE0 = E0(state, item, templateTimeStateF);
        hen timePalette = this.template.getTimePalette();
        if ((timePalette != null ? timePalette.getForceTintColorHex() : null) != null || item == null || slotIndex == null || slotIndex.intValue() < 0) {
            return templateTimeStateE0;
        }
        String strA = r1n.a(item, slotIndex.intValue());
        TemplateScopedTimeColor templateScopedTimeColor = state.t().get(r1n.b(slotIndex.intValue()));
        if (templateScopedTimeColor == null) {
            templateScopedTimeColor = state.t().get(strA);
        }
        return t(templateTimeStateE0, templateScopedTimeColor);
    }

    public final List<ImageTimeStyleSpec> h1(List<ImageTimeStyleSpec> timeStyles) {
        return timeStyles;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i0(@NotNull Context context, @NotNull PackContext o3eVar, @NotNull CompressType compressType, @NotNull Continuation<? super ApplyExportResult> continuation) {
        TemplateApplyMapper$export$1 templateApplyMapper$export$1;
        if (continuation instanceof TemplateApplyMapper$export$1) {
            templateApplyMapper$export$1 = (TemplateApplyMapper$export$1) continuation;
            int i2 = templateApplyMapper$export$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                templateApplyMapper$export$1.label = i2 - Integer.MIN_VALUE;
            } else {
                templateApplyMapper$export$1 = new TemplateApplyMapper$export$1(this, continuation);
            }
        }
        Object objM0 = templateApplyMapper$export$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = templateApplyMapper$export$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objM0);
            hnp.a("TemplateApplyMapper", "export ctx " + o3eVar + " compress " + compressType);
            if (compressType != CompressType.ZIP) {
                hnp.g("TemplateApplyMapper", "Template export currently always packs as zip for install flow");
            }
            templateApplyMapper$export$1.L$0 = SpillingKt.nullOutSpilledVariable(context);
            templateApplyMapper$export$1.L$1 = o3eVar;
            templateApplyMapper$export$1.L$2 = SpillingKt.nullOutSpilledVariable(compressType);
            templateApplyMapper$export$1.label = 1;
            objM0 = M0(context, o3eVar, templateApplyMapper$export$1);
            if (objM0 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o3eVar = (PackContext) templateApplyMapper$export$1.L$1;
            ResultKt.throwOnFailure(objM0);
        }
        PreparedPackContext preparedPackContext = (PreparedPackContext) objM0;
        hnp.a("TemplateApplyMapper", "export preparedContext " + preparedPackContext);
        if (this.env.getExportMode() == TemplateExportMode.APPLY) {
            n0(preparedPackContext, o3eVar);
        } else {
            hnp.d("TemplateApplyMapper", "skip FaceKit export for mode=" + this.env.getExportMode());
        }
        List<TemplateImageItem> listB0 = B0(p0(preparedPackContext, o3eVar), preparedPackContext.getPackRoot());
        if (this.env.getExportMode() == TemplateExportMode.SHARE) {
            Z(preparedPackContext.getPackRoot());
        }
        s1(preparedPackContext.getPackRoot());
        return new ApplyExportResult(y0(preparedPackContext.getInstallResPath()), listB0);
    }

    public final String i1(String assetDir, String packRoot) {
        String strA = jen.a.a(assetDir, TtmlNode.TEXT_EMPHASIS_MARK_DOT);
        if (e1(strA, packRoot).exists()) {
            return C0(strA);
        }
        hnp.g("TemplateApplyMapper", "resolveTimeDigitAssets missing colon path=" + strA);
        return null;
    }

    public final String j1(TemplateTimeState time) {
        List<TextColorOption> listEmptyList;
        w53<ColorChoice> w53VarD;
        ColorChoice colorChoice;
        w53<ColorChoice> w53VarD2;
        String finalColorHex = time.getFinalColorHex();
        if (finalColorHex != null) {
            if (StringsKt.isBlank(finalColorHex)) {
                finalColorHex = null;
            }
            if (finalColorHex != null) {
                return finalColorHex;
            }
        }
        String colorHex = time.getColorHex();
        if (colorHex != null) {
            if (StringsKt.isBlank(colorHex)) {
                colorHex = null;
            }
            if (colorHex != null) {
                return colorHex;
            }
        }
        if (!r1(time)) {
            return "#FFFFFFFF";
        }
        hen henVar = this.timePalette;
        if (henVar == null || (w53VarD2 = henVar.d()) == null) {
            listEmptyList = null;
        } else {
            listEmptyList = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(w53VarD2, 10));
            for (ColorChoice colorChoice2 : w53VarD2) {
                listEmptyList.add(new TextColorOption(colorChoice2.getId(), colorChoice2.c()));
            }
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        n6n n6nVar = n6n.a;
        hen henVar2 = this.timePalette;
        String strI = n6nVar.i((henVar2 == null || (w53VarD = henVar2.d()) == null || (colorChoice = (ColorChoice) w53VarD.c()) == null) ? null : colorChoice.c(), listEmptyList);
        if (strI == null) {
            return "#FFFFFFFF";
        }
        String str = StringsKt.isBlank(strI) ? null : strI;
        return str != null ? str : "#FFFFFFFF";
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k0(Context context, PackContext o3eVar, int i2, TemplateImageItem templateImageItem, int i3, int i4, String str, boolean z, Continuation<? super TemplateSlotPackExportOutcome> continuation) throws Throwable {
        TemplateApplyMapper$exportOneImageSlot$1 templateApplyMapper$exportOneImageSlot$1;
        Object obj;
        boolean z2;
        Object obj2;
        VideoPackExportStageTimer videoPackExportStageTimer;
        String str2;
        long j;
        VideoPackExportStageTimer videoPackExportStageTimer2;
        TemplateSlotPackExportOutcome templateSlotPackExportOutcome;
        if (continuation instanceof TemplateApplyMapper$exportOneImageSlot$1) {
            templateApplyMapper$exportOneImageSlot$1 = (TemplateApplyMapper$exportOneImageSlot$1) continuation;
            int i5 = templateApplyMapper$exportOneImageSlot$1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                templateApplyMapper$exportOneImageSlot$1.label = i5 - Integer.MIN_VALUE;
            } else {
                templateApplyMapper$exportOneImageSlot$1 = new TemplateApplyMapper$exportOneImageSlot$1(this, continuation);
            }
        }
        TemplateApplyMapper$exportOneImageSlot$1 templateApplyMapper$exportOneImageSlot$12 = templateApplyMapper$exportOneImageSlot$1;
        Object objL0 = templateApplyMapper$exportOneImageSlot$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = templateApplyMapper$exportOneImageSlot$12.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(objL0);
            Integer numBoxInt = Boxing.boxInt(templateImageItem.getWidthPx());
            if (numBoxInt.intValue() <= 0) {
                numBoxInt = null;
            }
            int iIntValue = numBoxInt != null ? numBoxInt.intValue() : i3;
            Integer numBoxInt2 = Boxing.boxInt(templateImageItem.getHeightPx());
            if (numBoxInt2.intValue() <= 0) {
                numBoxInt2 = null;
            }
            int iIntValue2 = numBoxInt2 != null ? numBoxInt2.intValue() : i4;
            d.SlotOverlayBundle slotOverlayBundleM = d.m(d.a, o3eVar.getState(), templateImageItem, i2, this.textPalette, 0, false, true, 48, null);
            VideoPackExportStageTimer videoPackExportStageTimer3 = templateImageItem.isVideoSlot() ? new VideoPackExportStageTimer(i2, "applyExportSlot") : null;
            String strQ0 = q0();
            String templateRootDirPath = this.env.getTemplateRootDirPath();
            kym packEditorProvider = this.env.getPackEditorProvider();
            if (this.env.getExportMode() == TemplateExportMode.APPLY) {
                obj = coroutine_suspended;
                z2 = true;
            } else {
                obj = coroutine_suspended;
                z2 = false;
            }
            Object obj3 = obj;
            VideoPackExportStageTimer videoPackExportStageTimer4 = videoPackExportStageTimer3;
            int i7 = iIntValue;
            int i8 = iIntValue2;
            TemplateSlotPackExportParams templateSlotPackExportParams = new TemplateSlotPackExportParams(context, templateImageItem, i2, i7, i8, strQ0, str, templateRootDirPath, packEditorProvider, slotOverlayBundleM, z, z2, this.env.getExportMode().singleFrameVideoSlotExport(templateImageItem.isVideoSlot()), this.env.getExportMode());
            if (videoPackExportStageTimer4 != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    templateApplyMapper$exportOneImageSlot$12.L$0 = SpillingKt.nullOutSpilledVariable(context);
                    templateApplyMapper$exportOneImageSlot$12.L$1 = SpillingKt.nullOutSpilledVariable(o3eVar);
                    templateApplyMapper$exportOneImageSlot$12.L$2 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                    templateApplyMapper$exportOneImageSlot$12.L$3 = SpillingKt.nullOutSpilledVariable(str);
                    templateApplyMapper$exportOneImageSlot$12.L$4 = SpillingKt.nullOutSpilledVariable(slotOverlayBundleM);
                    templateApplyMapper$exportOneImageSlot$12.L$5 = videoPackExportStageTimer4;
                    templateApplyMapper$exportOneImageSlot$12.L$6 = SpillingKt.nullOutSpilledVariable(templateSlotPackExportParams);
                    templateApplyMapper$exportOneImageSlot$12.L$7 = videoPackExportStageTimer4;
                    templateApplyMapper$exportOneImageSlot$12.L$8 = "dispatchExportSlot";
                    templateApplyMapper$exportOneImageSlot$12.L$9 = SpillingKt.nullOutSpilledVariable(templateApplyMapper$exportOneImageSlot$12);
                    templateApplyMapper$exportOneImageSlot$12.I$0 = i2;
                    templateApplyMapper$exportOneImageSlot$12.I$1 = i3;
                    templateApplyMapper$exportOneImageSlot$12.I$2 = i4;
                    templateApplyMapper$exportOneImageSlot$12.Z$0 = z;
                    templateApplyMapper$exportOneImageSlot$12.I$3 = i7;
                    templateApplyMapper$exportOneImageSlot$12.I$4 = i8;
                    templateApplyMapper$exportOneImageSlot$12.I$5 = 0;
                    templateApplyMapper$exportOneImageSlot$12.J$0 = jCurrentTimeMillis;
                    templateApplyMapper$exportOneImageSlot$12.I$6 = 0;
                    templateApplyMapper$exportOneImageSlot$12.label = 1;
                    Object objL02 = l0(templateSlotPackExportParams, z, templateApplyMapper$exportOneImageSlot$12);
                    obj2 = obj3;
                    if (objL02 != obj2) {
                        str2 = "dispatchExportSlot";
                        j = jCurrentTimeMillis;
                        videoPackExportStageTimer2 = videoPackExportStageTimer4;
                        objL0 = objL02;
                        videoPackExportStageTimer = videoPackExportStageTimer2;
                        videoPackExportStageTimer2.d(str2, System.currentTimeMillis() - j);
                        templateSlotPackExportOutcome = (TemplateSlotPackExportOutcome) objL0;
                    }
                } catch (Throwable th) {
                    th = th;
                    str2 = "dispatchExportSlot";
                    j = jCurrentTimeMillis;
                    videoPackExportStageTimer2 = videoPackExportStageTimer4;
                    videoPackExportStageTimer2.d(str2, System.currentTimeMillis() - j);
                    throw th;
                }
            } else {
                obj2 = obj3;
                templateApplyMapper$exportOneImageSlot$12.L$0 = SpillingKt.nullOutSpilledVariable(context);
                templateApplyMapper$exportOneImageSlot$12.L$1 = SpillingKt.nullOutSpilledVariable(o3eVar);
                templateApplyMapper$exportOneImageSlot$12.L$2 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                templateApplyMapper$exportOneImageSlot$12.L$3 = SpillingKt.nullOutSpilledVariable(str);
                templateApplyMapper$exportOneImageSlot$12.L$4 = SpillingKt.nullOutSpilledVariable(slotOverlayBundleM);
                templateApplyMapper$exportOneImageSlot$12.L$5 = videoPackExportStageTimer4;
                templateApplyMapper$exportOneImageSlot$12.L$6 = SpillingKt.nullOutSpilledVariable(templateSlotPackExportParams);
                templateApplyMapper$exportOneImageSlot$12.I$0 = i2;
                templateApplyMapper$exportOneImageSlot$12.I$1 = i3;
                templateApplyMapper$exportOneImageSlot$12.I$2 = i4;
                templateApplyMapper$exportOneImageSlot$12.Z$0 = z;
                templateApplyMapper$exportOneImageSlot$12.I$3 = i7;
                templateApplyMapper$exportOneImageSlot$12.I$4 = i8;
                templateApplyMapper$exportOneImageSlot$12.label = 2;
                objL0 = l0(templateSlotPackExportParams, z, templateApplyMapper$exportOneImageSlot$12);
                if (objL0 != obj2) {
                    videoPackExportStageTimer = videoPackExportStageTimer4;
                    templateSlotPackExportOutcome = (TemplateSlotPackExportOutcome) objL0;
                }
            }
            return obj2;
        }
        if (i6 == 1) {
            j = templateApplyMapper$exportOneImageSlot$12.J$0;
            str2 = (String) templateApplyMapper$exportOneImageSlot$12.L$8;
            videoPackExportStageTimer2 = (VideoPackExportStageTimer) templateApplyMapper$exportOneImageSlot$12.L$7;
            videoPackExportStageTimer = (VideoPackExportStageTimer) templateApplyMapper$exportOneImageSlot$12.L$5;
            try {
                ResultKt.throwOnFailure(objL0);
                videoPackExportStageTimer2.d(str2, System.currentTimeMillis() - j);
                templateSlotPackExportOutcome = (TemplateSlotPackExportOutcome) objL0;
            } catch (Throwable th2) {
                th = th2;
                videoPackExportStageTimer2.d(str2, System.currentTimeMillis() - j);
                throw th;
            }
        } else {
            if (i6 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            videoPackExportStageTimer = (VideoPackExportStageTimer) templateApplyMapper$exportOneImageSlot$12.L$5;
            ResultKt.throwOnFailure(objL0);
            templateSlotPackExportOutcome = (TemplateSlotPackExportOutcome) objL0;
        }
        if (videoPackExportStageTimer != null) {
            videoPackExportStageTimer.b("retry=" + templateSlotPackExportOutcome.getRetryCount());
        }
        return templateSlotPackExportOutcome;
    }

    public final JsonObject k1(TemplateTimeState time, TimeStyleChoice style, String fontId, final String packRoot) {
        w53<FontWeightChoice> w53VarH;
        FontWeightChoice fontWeightChoice;
        hen henVar = this.timePalette;
        String strB = jen.a.b(style.g(), fontId, (henVar == null || (w53VarH = henVar.h()) == null || (fontWeightChoice = (FontWeightChoice) w53VarH.h(time.getFontWeightId())) == null) ? null : fontWeightChoice.b(), new Function1() { // from class: com.oplus.aiunit.vision.unm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TemplateApplyMapper.l1(this.i, packRoot, (String) obj));
            }
        });
        if (strB == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i2 = 0; i2 < 10; i2++) {
            String strC = jen.a.c(strB, i2);
            if (!e1(strC, packRoot).exists()) {
                hnp.g("TemplateApplyMapper", "resolveTimeDigitAssets missing digit=" + i2 + " path=" + strC);
                return null;
            }
            linkedHashMap.put(String.valueOf(i2), C0(strC));
        }
        String strI1 = i1(strB, packRoot);
        if (strI1 != null) {
            linkedHashMap.put(":", strI1);
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            JsonElementBuildersKt.put(jsonObjectBuilder, (String) entry.getKey(), (String) entry.getValue());
        }
        return jsonObjectBuilder.build();
    }

    public final Object m0(Context context, PackContext o3eVar, File file, String str, Continuation<? super List<TemplateSlotPackResult>> continuation) {
        List<TemplateImageItem> listA1 = a1(o3eVar.getState());
        if (listA1.isEmpty()) {
            throw new IllegalStateException("filtered image list is empty");
        }
        Pair<Integer, Integer> pairB1 = b1();
        return A(context, o3eVar, listA1, file, str, pairB1.component1().intValue(), pairB1.component2().intValue(), continuation);
    }

    public final String m1() {
        hen henVar = this.timePalette;
        if (henVar == null) {
            return null;
        }
        TemplateTimeState templateTimeStateF = this.state.getTimeRender().f();
        TimeFontChoice timeFontChoice = (TimeFontChoice) henVar.c(templateTimeStateF.getTimeStyleId()).h(templateTimeStateF.getFontId());
        if (timeFontChoice != null) {
            return timeFontChoice.getRelativePath();
        }
        return null;
    }

    public final void n0(PreparedPackContext prepared, PackContext ctx) {
        DefaultFaceKitService defaultFaceKitServiceF0 = f0(prepared.getPackRoot(), ctx.getEnv().getPkgName());
        r(defaultFaceKitServiceF0, P(ctx, prepared.getPackRoot(), prepared.c()));
        o0(defaultFaceKitServiceF0, prepared.getPackRoot(), prepared.getInstallResPath());
    }

    public final String n1() {
        TimeStyleChoice timeStyleChoiceL;
        hen henVar = this.timePalette;
        if (henVar == null || (timeStyleChoiceL = henVar.l(this.state.getTimeRender().f().getTimeStyleId())) == null) {
            return null;
        }
        String strG = timeStyleChoiceL.g();
        if (StringsKt.isBlank(strG)) {
            return null;
        }
        return strG;
    }

    public final void o(File file, String targetName) {
        ColorSpace colorSpace;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath());
        if (bitmapDecodeFile == null) {
            hnp.g("TemplateApplyMapper", "alignCoverColorSpace decode failed target=" + targetName);
            return;
        }
        int pixel = bitmapDecodeFile.getPixel(10, 20);
        ColorSpace colorSpace2 = bitmapDecodeFile.getColorSpace();
        String string = null;
        String name = colorSpace2 != null ? colorSpace2.getName() : null;
        try {
            if (!in1.N(bitmapDecodeFile, file.getAbsolutePath(), Bitmap.CompressFormat.PNG, 100)) {
                throw new IllegalStateException("cover color space write failed: " + targetName);
            }
            Bitmap bitmapDecodeFile2 = BitmapFactory.decodeFile(file.getAbsolutePath());
            Integer numValueOf = bitmapDecodeFile2 != null ? Integer.valueOf(bitmapDecodeFile2.getPixel(10, 20)) : null;
            String name2 = (bitmapDecodeFile2 == null || (colorSpace = bitmapDecodeFile2.getColorSpace()) == null) ? null : colorSpace.getName();
            if (bitmapDecodeFile2 != null) {
                bitmapDecodeFile2.recycle();
            }
            String string2 = Integer.toString(pixel, CharsKt.checkRadix(16));
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            if (numValueOf != null) {
                string = Integer.toString(numValueOf.intValue(), CharsKt.checkRadix(16));
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            hnp.d("TemplateApplyMapper", "alignCoverColorSpace ok target=" + targetName + " csBefore=" + name + " pxBefore=#" + string2 + " csAfter=" + name2 + " pxAfter=#" + string);
            if (bitmapDecodeFile.isRecycled()) {
                return;
            }
            bitmapDecodeFile.recycle();
        } catch (Throwable th) {
            if (!bitmapDecodeFile.isRecycled()) {
                bitmapDecodeFile.recycle();
            }
            throw th;
        }
    }

    public final void o0(DefaultFaceKitService faceKit, String packRoot, String installResPath) {
        F0(faceKit);
        String strY0 = Y0(packRoot);
        hnp.a("TemplateApplyMapper", "finalizeFaceKitAndPack mcuBinDir=" + strY0 + " installResPath=" + installResPath);
        int iA = RsWfPacker.b().a(strY0, installResPath);
        if (iA == 0) {
            return;
        }
        throw new IllegalStateException("doPack failed, code=" + iA + ", path=" + strY0);
    }

    public final String o1() {
        String strJ;
        hen henVar = this.timePalette;
        if (henVar == null || (strJ = henVar.h().j(this.state.getTimeRender().f().getFontWeightId())) == null || StringsKt.isBlank(strJ)) {
            return null;
        }
        return strJ;
    }

    public final void p(final DefaultFaceKitService faceKit, final List<StyleSpec> styles) {
        int size = styles.size();
        Iterator<T> it = styles.iterator();
        int size2 = 0;
        while (it.hasNext()) {
            size2 += ((StyleSpec) it.next()).a().size();
        }
        hnp.a("TemplateApplyMapper", "applyTemplateStyles setStyles styleCount=" + size + " elementCount=" + size2);
        u("set styles", new Function1() { // from class: com.oplus.aiunit.vision.snm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateApplyMapper.q(faceKit, styles, (Function1) obj);
            }
        });
    }

    public final List<TemplateImageItem> p0(PreparedPackContext prepared, PackContext ctx) throws IOException {
        ImageContentType contentType;
        List<TemplateImageItem> listZ = q1n.a.z(a1(ctx.getState()));
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVar = this.imagePalette;
        List<TemplateImageItem> listL = TemplateCustomAssetStore.a.l(prepared.getPackRoot(), (aVar == null || (contentType = aVar.getContentType()) == null || !contentType.isMulti()) ? TemplateCustomAssetStore.z(TemplateCustomAssetStore.a, prepared.getPackRoot(), z0(prepared.getPackRoot(), listZ, prepared.c()), null, 4, null) : jvm.a.d(prepared.getPackRoot(), TemplateCustomAssetStore.z(TemplateCustomAssetStore.a, prepared.getPackRoot(), listZ, null, 4, null), q0()));
        f3n.a.a(prepared.getPackRoot(), listL);
        List<TemplateImageItem> listE0 = e0(listL, this.template.getRootDir(), prepared.getPackRoot());
        nvm.a.w(prepared.getPackRoot(), this.env.getConfigFileName(), this.template.j(), ctx.getState(), listE0);
        X(prepared.getPackRoot());
        return listE0;
    }

    public final String p1(List<String> fileNames) {
        int iLastIndexOf$default;
        String str = (String) CollectionsKt.firstOrNull((List) fileNames);
        if (str == null || (iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str, '/', 0, false, 6, (Object) null)) <= 0) {
            return null;
        }
        String strSubstring = str.substring(0, iLastIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final String q0() {
        Object value = this.editableWorkspaceRoot.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public final String q1(TemplateImageItem item) {
        String sourceUri = item.getSourceUri();
        if (sourceUri == null || StringsKt.isBlank(sourceUri)) {
            sourceUri = null;
        }
        if (sourceUri != null && !StringsKt.isBlank(sourceUri)) {
            if (StringsKt.startsWith$default(sourceUri, "file://", false, 2, (Object) null)) {
                sourceUri = Uri.parse(sourceUri).getPath();
            }
            if (sourceUri != null && !StringsKt.isBlank(sourceUri)) {
                File file = new File(sourceUri);
                if (file.isFile() && file.exists()) {
                    return file.getAbsolutePath();
                }
            }
        }
        String bgPath = item.getBgPath();
        if (bgPath == null || StringsKt.isBlank(bgPath)) {
            bgPath = null;
        }
        if (bgPath == null || StringsKt.isBlank(bgPath) || !new File(bgPath).exists()) {
            return null;
        }
        return bgPath;
    }

    public final void r(DefaultFaceKitService faceKit, List<StyleSpec> styles) {
        p(faceKit, styles);
        s(faceKit);
    }

    public final int r0() {
        return TemplateMultiStandaloneExport.a.n() ? 15 : 24;
    }

    public final boolean r1(TemplateTimeState time) {
        TimeStyleChoice timeStyleChoiceL;
        w53<TimeStyleChoice> w53VarG;
        hen henVar = this.timePalette;
        if (henVar == null || (timeStyleChoiceL = henVar.l(time.getTimeStyleId())) == null) {
            hen henVar2 = this.timePalette;
            timeStyleChoiceL = (henVar2 == null || (w53VarG = henVar2.g()) == null) ? null : (TimeStyleChoice) w53VarG.c();
        }
        if (timeStyleChoiceL != null) {
            return timeStyleChoiceL.getSupportColor();
        }
        return true;
    }

    public final void s(DefaultFaceKitService faceKit) {
        Throwable thM4892exceptionOrNullimpl;
        List<TemplateWidgetSlotState> listB = this.state.getWidget().b();
        if (listB.isEmpty()) {
            return;
        }
        int i2 = 0;
        for (Object obj : listB) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TemplateWidgetSlotState templateWidgetSlotState = (TemplateWidgetSlotState) obj;
            Integer numC = spp.a.c(templateWidgetSlotState.getProviderId(), templateWidgetSlotState.getProviderNameId());
            int iIntValue = numC != null ? numC.intValue() : 0;
            hnp.d("TemplateApplyMapper", "applyWidget index " + i2 + " slot " + templateWidgetSlotState + " sdkProviderId " + iIntValue);
            Throwable thM4892exceptionOrNullimpl2 = Result.m4892exceptionOrNullimpl(faceKit.getEditWidget().b(i2, Integer.valueOf(iIntValue)));
            if (thM4892exceptionOrNullimpl2 != null) {
                throw new IllegalStateException("update widget text binding failed, index=" + i2 + ": " + thM4892exceptionOrNullimpl2.getMessage(), thM4892exceptionOrNullimpl2);
            }
            i2 = i3;
        }
        if (qpp.a.a()) {
            return;
        }
        aqp aqpVar = aqp.a;
        boolean zE = nva.a.e(this.template);
        rpp widgetPalette = this.template.getWidgetPalette();
        String defaultTintColorHex = widgetPalette != null ? widgetPalette.getDefaultTintColorHex() : null;
        rpp widgetPalette2 = this.template.getWidgetPalette();
        String strB = aqpVar.b(false, zE, null, null, defaultTintColorHex, widgetPalette2 != null ? widgetPalette2.getForceTintColorHex() : null);
        if (strB == null || (thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(faceKit.getEditWidget().a(strB))) == null) {
            return;
        }
        throw new IllegalStateException("update widget fixedColor binding failed: " + thM4892exceptionOrNullimpl.getMessage(), thM4892exceptionOrNullimpl);
    }

    public final boolean s0(TemplateImageItem image) {
        Bitmap origin = image.getOrigin();
        if (origin != null && !origin.isRecycled()) {
            return true;
        }
        Bitmap dofBitmap = image.getDofBitmap();
        return (dofBitmap == null || dofBitmap.isRecycled()) ? false : true;
    }

    public final void s1(String buildingDirPath) {
        File file = new File(buildingDirPath);
        if (!file.exists()) {
            throw new IllegalStateException("pack building dir missing: " + buildingDirPath);
        }
        File file2 = new File(file.getParentFile(), this.env.getPkgName());
        File file3 = new File(file.getParentFile(), this.env.getPkgName() + "_old");
        if (file3.exists()) {
            ep7 ep7Var = ep7.a;
            String absolutePath = file3.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            ep7Var.i(absolutePath);
        }
        if (file2.exists() && !file2.renameTo(file3)) {
            ep7 ep7Var2 = ep7.a;
            String absolutePath2 = file2.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
            ep7Var2.i(absolutePath2);
        }
        if (!file.renameTo(file2)) {
            throw new IllegalStateException("swap pack root failed: " + buildingDirPath + " -> " + file2.getAbsolutePath());
        }
        if (file3.exists()) {
            ep7 ep7Var3 = ep7.a;
            String absolutePath3 = file3.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath3, "getAbsolutePath(...)");
            ep7Var3.i(absolutePath3);
        }
        hnp.d("TemplateApplyMapper", "swapPackRootToFinal ok path=" + file2.getAbsolutePath());
    }

    public final TemplateTimeState t(TemplateTimeState base, TemplateScopedTimeColor scoped) {
        Integer numC;
        if (scoped == null) {
            return base;
        }
        TemplateTimeState templateTimeStateCopy$default = TemplateTimeState.copy$default(base, null, null, null, scoped.getColorHex(), scoped.getColorShade(), scoped.getFinalColorHex(), null, null, null, null, null, null, null, null, null, null, null, null, 262087, null);
        String finalColorHex = scoped.getFinalColorHex();
        if (finalColorHex == null) {
            finalColorHex = scoped.getColorHex();
        }
        if (finalColorHex != null && !StringsKt.isBlank(finalColorHex) && (numC = otm.a.c(finalColorHex)) != null) {
            int iIntValue = numC.intValue();
            Bitmap timeBp = base.getTimeBp();
            if (timeBp != null) {
                if (timeBp.isRecycled()) {
                    timeBp = null;
                }
                if (timeBp != null) {
                    return TemplateTimeState.copy$default(templateTimeStateCopy$default, null, null, null, null, 0.0f, null, in1.d(timeBp, iIntValue), null, null, null, null, null, null, null, null, null, null, null, 262079, null);
                }
            }
        }
        return templateTimeStateCopy$default;
    }

    public final void t0(String packRoot, PackContext ctx) {
        I0(packRoot, ctx);
    }

    public final String t1(String path, String packRoot) {
        String strI;
        return (path == null || StringsKt.isBlank(path) || (strI = nvm.a.I(path, packRoot)) == null) ? path : strI;
    }

    public final <T> T u(String actionName, Function1<? super Function1<? super Result<? extends T>, Unit>, Unit> block) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final AtomicReference atomicReference = new AtomicReference(null);
        block.invoke(new Function1() { // from class: com.oplus.aiunit.vision.xnm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateApplyMapper.v(atomicReference, countDownLatch, (Result) obj);
            }
        });
        if (!countDownLatch.await(15L, TimeUnit.SECONDS)) {
            throw new IllegalStateException(actionName + " timeout");
        }
        Result result = (Result) atomicReference.get();
        if (result != null) {
            T t = (T) result.getValue();
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(t);
            if (thM4892exceptionOrNullimpl != null) {
                throw new IllegalStateException(actionName + " failed: " + thM4892exceptionOrNullimpl.getMessage(), thM4892exceptionOrNullimpl);
            }
            if (t != null) {
                return t;
            }
        }
        throw new IllegalStateException(actionName + " callback result is null");
    }

    public final void u0(String path, String packRoot, String outImageName, int slotIndex, TemplateImageItem item) {
        Object next;
        File fileD;
        if (path == null || StringsKt.isBlank(path)) {
            return;
        }
        File file = new File(path);
        if (file.exists()) {
            return;
        }
        String name = file.getName();
        Intrinsics.checkNotNull(name);
        if (StringsKt.isBlank(name)) {
            return;
        }
        String strC = item != null ? q1n.a.C(item, slotIndex) : null;
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        listCreateListBuilder.add(new File(this.template.getRootDir(), path));
        listCreateListBuilder.add(new File(this.template.getRootDir(), "images/" + name));
        if (slotIndex >= 0 && strC != null && (fileD = q1n.a.D(q0(), strC, name, Integer.valueOf(slotIndex))) != null) {
            listCreateListBuilder.add(fileD);
        }
        File fileF1 = f1(path, item, slotIndex);
        if (fileF1 != null) {
            listCreateListBuilder.add(fileF1);
        }
        Iterator it = CollectionsKt.build(listCreateListBuilder).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((File) next).exists()) {
                    break;
                }
            }
        }
        File file2 = (File) next;
        if (file2 == null) {
            hnp.g("TemplateApplyMapper", "prePackHydrate missing path=" + path);
            return;
        }
        File fileU0 = U0(packRoot, path, name, outImageName);
        if (fileU0.exists()) {
            return;
        }
        File parentFile = fileU0.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        ep7 ep7Var = ep7.a;
        String absolutePath = file2.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        String parent = fileU0.getParent();
        if (parent == null) {
            parent = "";
        }
        String name2 = fileU0.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        boolean zD = ep7Var.d(absolutePath, parent, name2);
        hnp.d("TemplateApplyMapper", "prePackHydrate copied " + file2.getAbsolutePath() + " -> " + fileU0.getAbsolutePath() + " ok=" + zD);
        if (StringsKt.startsWith$default(path, "images", false, 2, (Object) null) || outImageName == null || StringsKt.isBlank(outImageName) || Intrinsics.areEqual(outImageName, name) || q1n.a.x(name)) {
            return;
        }
        File file3 = new File(packRoot, "images/" + name);
        if (file3.exists()) {
            return;
        }
        String absolutePath2 = file2.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        String parent2 = file3.getParent();
        String str = parent2 != null ? parent2 : "";
        String name3 = file3.getName();
        Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
        boolean zD2 = ep7Var.d(absolutePath2, str, name3);
        hnp.d("TemplateApplyMapper", "prePackHydrate alias copied " + file2.getAbsolutePath() + " -> " + file3.getAbsolutePath() + " ok=" + zD2);
    }

    public final void v0(String packRoot, PackContext ctx) {
        List<TemplateTimeState> listListOf;
        TimeStyleChoice timeStyleChoiceL;
        w53<TimeStyleChoice> w53VarG;
        w53<TimeFontChoice> w53VarC;
        TimeFontChoice timeFontChoice;
        if (ctx.getState().getTimeRender().getMode() == TimeRenderMode.SMART) {
            List<TemplateTimeRenderItem> listD = ctx.getState().getTimeRender().d();
            List arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listD, 10));
            Iterator<T> it = listD.iterator();
            while (it.hasNext()) {
                arrayList.add(((TemplateTimeRenderItem) it.next()).getTimeState());
            }
            if (arrayList.isEmpty()) {
                arrayList = CollectionsKt.listOf(ctx.getState().getTimeRender().f());
            }
            listListOf = arrayList;
        } else {
            listListOf = CollectionsKt.listOf(ctx.getState().getTimeRender().f());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (TemplateTimeState templateTimeState : listListOf) {
            hen henVar = this.timePalette;
            String id = null;
            if (henVar == null || (timeStyleChoiceL = henVar.l(templateTimeState.getTimeStyleId())) == null) {
                hen henVar2 = this.timePalette;
                timeStyleChoiceL = (henVar2 == null || (w53VarG = henVar2.g()) == null) ? null : (TimeStyleChoice) w53VarG.c();
                if (timeStyleChoiceL == null) {
                }
            }
            String fontId = templateTimeState.getFontId();
            if (fontId == null) {
                hen henVar3 = this.timePalette;
                if (henVar3 != null && (w53VarC = henVar3.c(timeStyleChoiceL.getId())) != null && (timeFontChoice = (TimeFontChoice) w53VarC.c()) != null) {
                    id = timeFontChoice.getId();
                }
                if (id != null) {
                    fontId = id;
                }
            }
            if (linkedHashSet.add(timeStyleChoiceL.getId() + "|" + fontId)) {
                w0(packRoot, timeStyleChoiceL, fontId);
            }
        }
    }

    public final Map<Integer, Integer> w(List<TemplateImageItem> items) {
        Integer numC1;
        Integer intOrNull;
        Integer numC12;
        Integer intOrNull2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVar = this.imagePalette;
        if (aVar != null && !items.isEmpty()) {
            if (aVar.getContentType().isMulti()) {
                String strJ = aVar.j();
                if (strJ != null && (intOrNull2 = StringsKt.toIntOrNull(strJ)) != null) {
                    int iIntValue = intOrNull2.intValue();
                    Integer numC13 = c1(aVar.d());
                    if (numC13 != null) {
                        linkedHashMap.put(Integer.valueOf(iIntValue), Integer.valueOf(numC13.intValue()));
                    }
                }
            } else {
                for (TemplateImageItem templateImageItem : items) {
                    String widgetId = templateImageItem.getWidgetId();
                    if (widgetId != null && (intOrNull = StringsKt.toIntOrNull(widgetId)) != null && (numC12 = c1(templateImageItem.getDataSourceId())) != null) {
                        linkedHashMap.put(intOrNull, numC12);
                    }
                }
                if (aVar.getContentType().isLinkage() && (numC1 = c1(aVar.d())) != null) {
                    List<p3a> listL = aVar.l();
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = listL.iterator();
                    while (it.hasNext()) {
                        String widgetId2 = ((p3a) it.next()).getWidgetId();
                        Integer intOrNull3 = widgetId2 != null ? StringsKt.toIntOrNull(widgetId2) : null;
                        if (intOrNull3 != null) {
                            arrayList.add(intOrNull3);
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        linkedHashMap.putIfAbsent(Integer.valueOf(((Number) it2.next()).intValue()), numC1);
                    }
                }
            }
        }
        for (TemplateWidgetSlotState templateWidgetSlotState : this.state.getWidget().b()) {
            Integer intOrNull4 = StringsKt.toIntOrNull(templateWidgetSlotState.getWidgetId());
            if (intOrNull4 != null) {
                if (templateWidgetSlotState.getEnabled()) {
                    spp sppVar = spp.a;
                    if (!sppVar.b(templateWidgetSlotState.getProviderId())) {
                        Integer numC = sppVar.c(templateWidgetSlotState.getProviderId(), templateWidgetSlotState.getProviderNameId());
                        if (numC == null) {
                            linkedHashMap.remove(intOrNull4);
                        } else {
                            linkedHashMap.put(intOrNull4, numC);
                            Unit unit = Unit.INSTANCE;
                        }
                    }
                }
                linkedHashMap.remove(intOrNull4);
            }
        }
        return linkedHashMap;
    }

    public final void w0(String packRoot, TimeStyleChoice style, String fontId) {
        String string;
        String strReplace$default;
        String strTrim;
        Object next;
        String strG = style.g();
        if (strG == null || (string = StringsKt.trim((CharSequence) strG).toString()) == null || (strReplace$default = StringsKt.replace$default(string, "\\", "/", false, 4, (Object) null)) == null || (strTrim = StringsKt.trim(strReplace$default, '/')) == null || StringsKt.isBlank(strTrim)) {
            return;
        }
        for (String str : CollectionsKt.listOf((Object[]) new String[]{"00", "01", "02", "03", "04", "05", "06", "07", "08", "09", TtmlNode.TEXT_EMPHASIS_MARK_DOT})) {
            String str2 = strTrim + "/" + fontId + "/" + str + ".png";
            String strC0 = C0(str2);
            File file = new File(packRoot, strC0);
            if (!file.exists()) {
                Iterator it = CollectionsKt.listOf((Object[]) new File[]{new File(this.template.getRootDir(), strC0), new File(this.template.getRootDir(), str2), new File(this.template.getRootDir(), "images/" + str2)}).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((File) next).exists()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                File file2 = (File) next;
                if (file2 == null) {
                    hnp.g("TemplateApplyMapper", "prePackHydrate missing time digit=" + str + " path=" + strC0);
                } else {
                    File parentFile = file.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    ep7 ep7Var = ep7.a;
                    String absolutePath = file2.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    String parent = file.getParent();
                    if (parent == null) {
                        parent = "";
                    }
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    ep7Var.d(absolutePath, parent, name);
                }
            }
        }
    }

    @NotNull
    public final PackContext x() {
        List<TemplateImageItem> listA1 = a1(this.state);
        MediaSources mediaSourcesG = G(listA1);
        return new PackContext(this.template, this.state, this.env, mediaSourcesG.c(), mediaSourcesG.b(), mediaSourcesG.a(), w(listA1), n1(), m1(), o1(), T());
    }

    public final boolean x0() {
        Object objM4889constructorimpl;
        String targetDeviceMac = this.env.getTargetDeviceMac();
        if (targetDeviceMac == null) {
            Proto.DeviceInfo deviceInfoB = rc8.a.b();
            targetDeviceMac = deviceInfoB != null ? deviceInfoB.getDeviceMac() : null;
        }
        if (targetDeviceMac == null || StringsKt.isBlank(targetDeviceMac)) {
            hnp.g("TemplateApplyMapper", "isSupportLz4Bin skip, target mac missing");
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(tkp.a(targetDeviceMac).n1()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            hnp.g("TemplateApplyMapper", "isSupportLz4Bin check fail: " + thM4892exceptionOrNullimpl.getMessage());
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = bool;
        }
        return ((Boolean) objM4889constructorimpl).booleanValue();
    }

    public final List<StyleSpec> y(List<TemplateSlotPackResult> slotResults, List<ImageTimeStyleSpec> timeStyles, HealthBindingSpec baseHealthSpec, int screenW, int screenH, String packRoot) {
        Pair<String, String> pairK0 = K0(slotResults, packRoot);
        String strComponent1 = pairK0.component1();
        String strComponent2 = pairK0.component2();
        btl.VjaRes vjaRes = new btl.VjaRes(strComponent1, 0, 0, screenW, screenH, Integer.valueOf(r0()), null, null, new HealthBindingSpec(baseHealthSpec.getBoundType(), strComponent1, baseHealthSpec.c(), null, null, null, 56, null), null, 704, null);
        btl.PdaRes pdaRes = new btl.PdaRes(strComponent2, 0, 0, TemplateImageItem.DEFAULT_WIDTH, 340, Integer.valueOf(r0()), null, new HealthBindingSpec(baseHealthSpec.getBoundType(), strComponent2, baseHealthSpec.c(), null, null, null, 56, null), null, y6a.PRIORITY_HIGH_20, null);
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        listCreateListBuilder.add(new jsl.Resource(vjaRes));
        Iterator<T> it = timeStyles.iterator();
        while (it.hasNext()) {
            listCreateListBuilder.add(new jsl.Time((ImageTimeStyleSpec) it.next()));
        }
        listCreateListBuilder.add(new jsl.Resource(pdaRes));
        return CollectionsKt.listOf(new StyleSpec(CollectionsKt.build(listCreateListBuilder), F(baseHealthSpec, slotResults)));
    }

    public final String y0(String installResPath) {
        if (!x0()) {
            return installResPath;
        }
        hnp.d("TemplateApplyMapper", "maybeCompressInstallRes lz4 enabled path=" + installResPath);
        return hom.a.a(installResPath);
    }

    public final btl z(String src, int x, int y, int w, int h, int z) {
        return new btl.ImageRes(src, x, y, w, h, null, 32, null);
    }

    public final List<TemplateImageItem> z0(String packRoot, List<TemplateImageItem> items, List<TemplateSlotPackResult> slotResults) {
        File file = new File(packRoot);
        List<TemplateImageItem> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TemplateImageItem templateImageItemCopy$default = (TemplateImageItem) obj;
            TemplateSlotPackResult templateSlotPackResult = (TemplateSlotPackResult) CollectionsKt.getOrNull(slotResults, i2);
            if (templateSlotPackResult != null) {
                if (templateImageItemCopy$default.isVideoSlot()) {
                    templateImageItemCopy$default = TemplateImageItem.copy$default(templateImageItemCopy$default, templateImageItemCopy$default.getBgPath(), templateImageItemCopy$default.getFgPath(), null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -4, -1, 3, null);
                } else {
                    String str = (String) CollectionsKt.firstOrNull((List) templateSlotPackResult.c());
                    String absolutePath = str != null ? new File(file, str).getAbsolutePath() : null;
                    String str2 = (String) CollectionsKt.firstOrNull((List) templateSlotPackResult.e());
                    if (str2 == null) {
                        str2 = (String) CollectionsKt.firstOrNull((List) templateSlotPackResult.f());
                    }
                    String absolutePath2 = str2 != null ? new File(file, str2).getAbsolutePath() : null;
                    if (absolutePath == null) {
                        absolutePath = templateImageItemCopy$default.getBgPath();
                    }
                    if (absolutePath2 == null) {
                        absolutePath2 = templateImageItemCopy$default.getFgPath();
                    }
                    templateImageItemCopy$default = TemplateImageItem.copy$default(templateImageItemCopy$default, absolutePath, absolutePath2, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -4, -1, 3, null);
                }
            }
            arrayList.add(templateImageItemCopy$default);
            i2 = i3;
        }
        return arrayList;
    }
}
