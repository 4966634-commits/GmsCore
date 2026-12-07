package com.heytap.health.watchface.business.creation.category.template.preview;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watchface.business.creation.category.template.editor.action.CloudProbeResult;
import com.heytap.health.watchface.business.creation.category.template.editor.video.model.CoverContourPoint;
import com.heytap.health.watchface.business.creation.category.template.editor.video.model.VideoCoverStrokeMeta;
import com.heytap.health.watchface.business.creation.category.template.editor.video.session.VideoEditSessionHelper;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateLivephotoVideoMatting;
import com.oplus.aiunit.livephotomatting.data.ImageMattingResultData;
import com.oplus.aiunit.livephotomatting.data.ImageMattingResultRspData;
import com.oplus.aiunit.livephotomatting.data.LivephotoMattingRspData;
import com.oplus.aiunit.livephotomatting.data.VideoMattingResultData;
import com.oplus.aiunit.livephotomatting.request.CancelRequest;
import com.oplus.aiunit.livephotomatting.request.ImageMattingRequest;
import com.oplus.aiunit.livephotomatting.request.LivephotoMattingRequest;
import com.oplus.aiunit.livephotomatting.request.PreUploadRequest;
import com.oplus.aiunit.vision.ese;
import com.oplus.aiunit.vision.fse;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.i94;
import com.oplus.aiunit.vision.jjo;
import com.oplus.aiunit.vision.jql;
import com.oplus.aiunit.vision.jxa;
import com.oplus.aiunit.vision.l3n;
import com.oplus.aiunit.vision.n1;
import com.oplus.aiunit.vision.p1a;
import com.oplus.aiunit.vision.pho;
import com.oplus.aiunit.vision.q1;
import com.oplus.aiunit.vision.qho;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 n2\u00020\u0001:\u0006oV_dhYB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JE\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015JB\u0010\u001a\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00110\u0016H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ<\u0010\u001f\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u001f\u0010 J1\u0010%\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00172\b\u0010\u000e\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b%\u0010&JD\u0010*\u001a\u00020!2\u0006\u0010(\u001a\u00020'2\u0006\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00172\u0006\u0010)\u001a\u00020'2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00110\u0016H\u0082@¢\u0006\u0004\b*\u0010+J3\u0010,\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010(\u001a\u00020'2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b,\u0010-J3\u00100\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J,\u00104\u001a\u0002032\u0006\u00102\u001a\u00020'2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00110\u0016H\u0082@¢\u0006\u0004\b4\u00105Jj\u00108\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010(\u001a\u00020'2\u0006\u00102\u001a\u00020'2\u0006\u0010\"\u001a\u00020!2\b\u00106\u001a\u0004\u0018\u0001032\u0006\u00107\u001a\u00020'2\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00110\u0016H\u0082@¢\u0006\u0004\b8\u00109J!\u0010;\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\b\u0010:\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b;\u0010<J!\u0010=\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\b\u0010:\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b=\u0010<J\u000f\u0010>\u001a\u00020\bH\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0011H\u0002¢\u0006\u0004\b@\u0010\u0015J<\u0010C\u001a\u00020B2\u0006\u0010A\u001a\u00020\b2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00110\u0016H\u0082@¢\u0006\u0004\bC\u0010DJ \u0010F\u001a\u00020E2\u0006\u0010A\u001a\u00020\b2\u0006\u00102\u001a\u00020'H\u0082@¢\u0006\u0004\bF\u0010GJV\u0010H\u001a\u00020.2\u0006\u0010A\u001a\u00020\b2\u0006\u0010(\u001a\u00020'2\u0006\u00102\u001a\u00020'2\u0006\u0010\"\u001a\u00020!2\b\u00106\u001a\u0004\u0018\u0001032\u0006\u00107\u001a\u00020'2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00110\u0016H\u0082@¢\u0006\u0004\bH\u0010IJ'\u0010M\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020\u0017H\u0002¢\u0006\u0004\bM\u0010NJ\u001f\u0010P\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010O\u001a\u00020\bH\u0002¢\u0006\u0004\bP\u0010QJ-\u0010T\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\b\u0010R\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010S\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\bT\u0010UR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u001b\u0010]\u001a\u00020X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u001b\u0010b\u001a\u00020^8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010Z\u001a\u0004\b`\u0010aR\u0014\u0010f\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010j\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010m\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010l¨\u0006p"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting;", "", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "Lkotlinx/coroutines/CoroutineScope;", "scope", "", "sourceVideoUri", "Ljava/io/File;", "maskOutputFile", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$a;", "callback", "videoKey", "Lcom/oplus/aiunit/vision/jql;", "artifactStore", "", ExifInterface.LONGITUDE_WEST, "(Lkotlinx/coroutines/CoroutineScope;Ljava/lang/String;Ljava/io/File;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$a;Ljava/lang/String;Lcom/oplus/aiunit/vision/jql;)V", "w", "()V", "Lkotlin/Function1;", "", "onProgress", "Lcom/heytap/health/watchface/business/creation/category/template/editor/action/CloudProbeResult;", UserInfo.SEX_OTHER, "(Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/jql;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$c;", "P", "(Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$c;", "S", "(Ljava/lang/String;Ljava/io/File;Ljava/lang/String;Lcom/oplus/aiunit/vision/jql;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$d;", "imageStep", "coverWidth", "coverHeight", "z", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$d;IILjava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/editor/action/CloudProbeResult;", "Landroid/net/Uri;", "coverUri", "maskWriteBack", "C", "(Landroid/net/Uri;IILandroid/net/Uri;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", UserInfo.SEX_FEMALE, "(Ljava/lang/String;Lcom/oplus/aiunit/vision/jql;Landroid/net/Uri;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$d;)V", "Lcom/oplus/aiunit/livephotomatting/data/LivephotoMattingRspData;", "response", "G", "(Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/jql;Lcom/oplus/aiunit/livephotomatting/data/LivephotoMattingRspData;)V", "videoUri", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$e;", "N", "(Landroid/net/Uri;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "preUpload", "videoMaskWriteBack", "D", "(Ljava/lang/String;Landroid/net/Uri;Landroid/net/Uri;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$d;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$e;Landroid/net/Uri;Ljava/lang/String;Lcom/oplus/aiunit/vision/jql;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cloudMaskData", "Q", "(Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;", "R", ExifInterface.LONGITUDE_EAST, "()Ljava/lang/String;", "x", "sessionId", "Lcom/oplus/aiunit/livephotomatting/data/ImageMattingResultRspData;", "X", "(Ljava/lang/String;Landroid/net/Uri;Landroid/net/Uri;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/fse;", "Z", "(Ljava/lang/String;Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a0", "(Ljava/lang/String;Landroid/net/Uri;Landroid/net/Uri;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$d;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$e;Landroid/net/Uri;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$Stage;", "stage", "percent", "J", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$a;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$Stage;I)V", "maskPath", "L", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$a;Ljava/lang/String;)V", "reason", "errorCode", "H", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$a;Ljava/lang/String;Ljava/lang/Integer;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "Lcom/oplus/aiunit/vision/n1;", "b", "Lkotlin/Lazy;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Lcom/oplus/aiunit/vision/n1;", "client", "Lcom/oplus/aiunit/vision/l3n;", "c", "B", "()Lcom/oplus/aiunit/vision/l3n;", "uriHelper", "Landroid/os/Handler;", "d", "Landroid/os/Handler;", "mainHandler", "Lkotlinx/coroutines/Job;", "e", "Lkotlinx/coroutines/Job;", "mattingJob", "f", "Ljava/lang/String;", "activeSessionId", "g", "Stage", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateLivephotoVideoMatting.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateLivephotoVideoMatting.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,784:1\n1#2:785\n1#2:796\n1617#3,9:786\n1869#3:795\n1870#3:797\n1626#3:798\n351#4,11:799\n351#4,11:810\n351#4,11:821\n*S KotlinDebug\n*F\n+ 1 TemplateLivephotoVideoMatting.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting\n*L\n349#1:796\n349#1:786,9\n349#1:795\n349#1:797\n349#1:798\n490#1:799,11\n554#1:810,11\n605#1:821,11\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateLivephotoVideoMatting {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int h = 8;

    @NotNull
    public static final Set<Integer> i = SetsKt.setOf((Object[]) new Integer[]{400000, 400001, 451});

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context appContext;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy client;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy uriHelper;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Handler mainHandler;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Job mattingJob;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public String activeSessionId;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$Stage;", "", "<init>", "(Ljava/lang/String;I)V", "COVER_MATTING", "PRE_UPLOAD", "VIDEO_MATTING", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Stage {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Stage[] $VALUES;
        public static final Stage COVER_MATTING = new Stage("COVER_MATTING", 0);
        public static final Stage PRE_UPLOAD = new Stage("PRE_UPLOAD", 1);
        public static final Stage VIDEO_MATTING = new Stage("VIDEO_MATTING", 2);

        private static final /* synthetic */ Stage[] $values() {
            return new Stage[]{COVER_MATTING, PRE_UPLOAD, VIDEO_MATTING};
        }

        static {
            Stage[] stageArr$values = $values();
            $VALUES = stageArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(stageArr$values);
        }

        private Stage(String str, int i) {
        }

        @NotNull
        public static EnumEntries<Stage> getEntries() {
            return $ENTRIES;
        }

        public static Stage valueOf(String str) {
            return (Stage) Enum.valueOf(Stage.class, str);
        }

        public static Stage[] values() {
            return (Stage[]) $VALUES.clone();
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$a;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$Stage;", "stage", "", "percent", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$Stage;I)V", "", "maskPath", "onSuccess", "(Ljava/lang/String;)V", "reason", "errorCode", "b", "(Ljava/lang/String;Ljava/lang/Integer;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void a(@NotNull Stage stage, int percent);

        void b(@Nullable String reason, @Nullable Integer errorCode);

        void onSuccess(@NotNull String maskPath);
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\"\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0019R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$b;", "", "<init>", "()V", "", "errorCode", "d", "(Ljava/lang/Integer;)I", "Lcom/heytap/health/watchface/business/creation/category/template/editor/action/CloudProbeResult;", "c", "(Ljava/lang/Integer;)Lcom/heytap/health/watchface/business/creation/category/template/editor/action/CloudProbeResult;", "", "b", "(Ljava/lang/Integer;)Z", "Landroid/content/Context;", "context", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;)Z", "", "TAG", "Ljava/lang/String;", "BUSINESS_TAG", "MASK_TYPE_CLOUD_GEN", "SRC_TYPE_VIDEO", "COVER_MATTING_TIMEOUT_MS", "I", "SDK_ERROR_CODE_PHONE_NOT_SUPPORTED", "SDK_ERROR_CODE_MASK_MATCH_FAILED", "SDK_ERROR_CODE_MASK_MISMATCH_ALGO", "SDK_ERROR_CODE_MASK_MISMATCH_SERVER", "ERROR_CODE_NO_SUBJECT", "", "FEATURE_NOT_SUPPORTED_CODES", "Ljava/util/Set;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.TemplateLivephotoVideoMatting$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(@NotNull Context context) {
            Object objM4889constructorimpl;
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                Result.Companion companion = Result.INSTANCE;
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNull(applicationContext);
                boolean z = false;
                if (q1.g(applicationContext)) {
                    com.oplus.aiunit.core.data.a aVarD = q1.d(applicationContext, "ai_livephoto_matting", null, 4, null);
                    boolean isSupport = aVarD.getIsSupport();
                    boolean z2 = aVarD.getState() == 3;
                    if (isSupport && z2) {
                        z = true;
                    }
                    hnp.d("TemplateLivephotoMatting", "isSdkSupported supported=" + z + " reason=" + (z ? "ok" : "deviceUnsupported") + " deviceSupported=" + isSupport + " unitSupported=" + z2);
                } else {
                    hnp.d("TemplateLivephotoMatting", "isSdkSupported privacy unavailable");
                }
                objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(z));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                hnp.b("TemplateLivephotoMatting", "isSdkSupported failed err=" + thM4892exceptionOrNullimpl.getMessage());
                objM4889constructorimpl = Boolean.FALSE;
            }
            return ((Boolean) objM4889constructorimpl).booleanValue();
        }

        public final boolean b(@Nullable Integer errorCode) {
            if (errorCode != null && errorCode.intValue() == 803) {
                return true;
            }
            return (errorCode != null && errorCode.intValue() == -1001) || CollectionsKt.contains(TemplateLivephotoVideoMatting.i, errorCode);
        }

        @NotNull
        public final CloudProbeResult c(@Nullable Integer errorCode) {
            return (errorCode != null && errorCode.intValue() == 803) ? CloudProbeResult.PHONE_NOT_SUPPORTED : ((errorCode != null && errorCode.intValue() == -1001) || CollectionsKt.contains(TemplateLivephotoVideoMatting.i, errorCode)) ? CloudProbeResult.NOT_SUPPORTED : CloudProbeResult.ERROR;
        }

        public final int d(@Nullable Integer errorCode) {
            return (errorCode != null && errorCode.intValue() == 803) ? R$string.watch_face_video_phone_not_supported : ((errorCode != null && errorCode.intValue() == -1001) || CollectionsKt.contains(TemplateLivephotoVideoMatting.i, errorCode)) ? R$string.watch_face_video_feature_not_supported : R$string.watch_face_share_code_action_failed;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0012\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$c;", "", "Landroid/net/Uri;", "uri", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "<init>", "(Landroid/net/Uri;II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/net/Uri;", "b", "()Landroid/net/Uri;", "I", "c", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.TemplateLivephotoVideoMatting$c, reason: from toString */
    public static final /* data */ class CoverMattingInput {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Uri uri;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int width;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int height;

        public CoverMattingInput(@NotNull Uri uri, int i, int i2) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.uri = uri;
            this.width = i;
            this.height = i2;
        }

        /* renamed from: a, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Uri getUri() {
            return this.uri;
        }

        /* renamed from: c, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CoverMattingInput)) {
                return false;
            }
            CoverMattingInput coverMattingInput = (CoverMattingInput) other;
            return Intrinsics.areEqual(this.uri, coverMattingInput.uri) && this.width == coverMattingInput.width && this.height == coverMattingInput.height;
        }

        public int hashCode() {
            return (((this.uri.hashCode() * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height);
        }

        @NotNull
        public String toString() {
            return "CoverMattingInput(uri=" + this.uri + ", width=" + this.width + ", height=" + this.height + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0082\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b\u0012\u0014\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\b\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u001c\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R%\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\b\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b$\u0010#R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010%\u001a\u0004\b \u0010\u0011R\u0019\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\b\u0018\u0010\u0011¨\u0006'"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$d;", "", "Landroid/net/Uri;", "coverUri", "", "coverWidth", "coverHeight", "imageMaskUri", "", "subjectBbox", "strokeCoordinates", "", "objId", "bucketName", "<init>", "(Landroid/net/Uri;IILandroid/net/Uri;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/net/Uri;", "getCoverUri", "()Landroid/net/Uri;", "b", "I", "c", "d", "e", "Ljava/util/List;", "g", "()Ljava/util/List;", "f", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.TemplateLivephotoVideoMatting$d, reason: from toString */
    public static final /* data */ class ImageMattingStep {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Uri coverUri;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int coverWidth;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int coverHeight;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Uri imageMaskUri;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @Nullable
        public final List<Integer> subjectBbox;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        public final List<List<Integer>> strokeCoordinates;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @Nullable
        public final String objId;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @Nullable
        public final String bucketName;

        /* JADX WARN: Multi-variable type inference failed */
        public ImageMattingStep(@NotNull Uri coverUri, int i, int i2, @NotNull Uri imageMaskUri, @Nullable List<Integer> list, @Nullable List<? extends List<Integer>> list2, @Nullable String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(coverUri, "coverUri");
            Intrinsics.checkNotNullParameter(imageMaskUri, "imageMaskUri");
            this.coverUri = coverUri;
            this.coverWidth = i;
            this.coverHeight = i2;
            this.imageMaskUri = imageMaskUri;
            this.subjectBbox = list;
            this.strokeCoordinates = list2;
            this.objId = str;
            this.bucketName = str2;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final String getBucketName() {
            return this.bucketName;
        }

        /* renamed from: b, reason: from getter */
        public final int getCoverHeight() {
            return this.coverHeight;
        }

        /* renamed from: c, reason: from getter */
        public final int getCoverWidth() {
            return this.coverWidth;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final Uri getImageMaskUri() {
            return this.imageMaskUri;
        }

        @Nullable
        /* renamed from: e, reason: from getter */
        public final String getObjId() {
            return this.objId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImageMattingStep)) {
                return false;
            }
            ImageMattingStep imageMattingStep = (ImageMattingStep) other;
            return Intrinsics.areEqual(this.coverUri, imageMattingStep.coverUri) && this.coverWidth == imageMattingStep.coverWidth && this.coverHeight == imageMattingStep.coverHeight && Intrinsics.areEqual(this.imageMaskUri, imageMattingStep.imageMaskUri) && Intrinsics.areEqual(this.subjectBbox, imageMattingStep.subjectBbox) && Intrinsics.areEqual(this.strokeCoordinates, imageMattingStep.strokeCoordinates) && Intrinsics.areEqual(this.objId, imageMattingStep.objId) && Intrinsics.areEqual(this.bucketName, imageMattingStep.bucketName);
        }

        @Nullable
        public final List<List<Integer>> f() {
            return this.strokeCoordinates;
        }

        @Nullable
        public final List<Integer> g() {
            return this.subjectBbox;
        }

        public int hashCode() {
            int iHashCode = ((((((this.coverUri.hashCode() * 31) + Integer.hashCode(this.coverWidth)) * 31) + Integer.hashCode(this.coverHeight)) * 31) + this.imageMaskUri.hashCode()) * 31;
            List<Integer> list = this.subjectBbox;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            List<List<Integer>> list2 = this.strokeCoordinates;
            int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
            String str = this.objId;
            int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.bucketName;
            return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ImageMattingStep(coverUri=" + this.coverUri + ", coverWidth=" + this.coverWidth + ", coverHeight=" + this.coverHeight + ", imageMaskUri=" + this.imageMaskUri + ", subjectBbox=" + this.subjectBbox + ", strokeCoordinates=" + this.strokeCoordinates + ", objId=" + this.objId + ", bucketName=" + this.bucketName + ")";
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$e;", "", "", "objId", "bucketName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.TemplateLivephotoVideoMatting$e, reason: from toString */
    public static final /* data */ class PreUploadStep {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final String objId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final String bucketName;

        public PreUploadStep(@Nullable String str, @Nullable String str2) {
            this.objId = str;
            this.bucketName = str2;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final String getBucketName() {
            return this.bucketName;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final String getObjId() {
            return this.objId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PreUploadStep)) {
                return false;
            }
            PreUploadStep preUploadStep = (PreUploadStep) other;
            return Intrinsics.areEqual(this.objId, preUploadStep.objId) && Intrinsics.areEqual(this.bucketName, preUploadStep.bucketName);
        }

        public int hashCode() {
            String str = this.objId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.bucketName;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PreUploadStep(objId=" + this.objId + ", bucketName=" + this.bucketName + ")";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ+\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$f", "Lcom/oplus/aiunit/vision/p1a;", "Lcom/oplus/aiunit/livephotomatting/data/ImageMattingResultRspData;", "data", "", "f", "(Lcom/oplus/aiunit/livephotomatting/data/ImageMattingResultRspData;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "", "code", "", "message", "requestId", "g", "(ILjava/lang/String;Ljava/lang/String;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f implements p1a {
        public final /* synthetic */ Ref.ObjectRef<ImageMattingResultRspData> a;
        public final /* synthetic */ Function1<Integer, Unit> b;
        public final /* synthetic */ String c;
        public final /* synthetic */ Ref.BooleanRef d;
        public final /* synthetic */ CancellableContinuation<ImageMattingResultRspData> e;
        public final /* synthetic */ TemplateLivephotoVideoMatting f;

        /* JADX WARN: Multi-variable type inference failed */
        public f(Ref.ObjectRef<ImageMattingResultRspData> objectRef, Function1<? super Integer, Unit> function1, String str, Ref.BooleanRef booleanRef, CancellableContinuation<? super ImageMattingResultRspData> cancellableContinuation, TemplateLivephotoVideoMatting templateLivephotoVideoMatting) {
            this.a = objectRef;
            this.b = function1;
            this.c = str;
            this.d = booleanRef;
            this.e = cancellableContinuation;
            this.f = templateLivephotoVideoMatting;
        }

        @Override // com.oplus.aiunit.vision.p1a
        public void a() {
            this.b.invoke(40);
        }

        @Override // com.oplus.aiunit.vision.p1a
        public void b() {
            this.d.element = true;
            this.b.invoke(100);
            TemplateLivephotoVideoMatting.Y(this.a, this.d, this.e, this.f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.p1a
        public void f(ImageMattingResultRspData data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.a.element = data;
            this.b.invoke(80);
            List<ImageMattingResultData> imageMattingResult = data.getImageMattingResult();
            if ((imageMattingResult != null ? imageMattingResult.size() : 0) == 0) {
                hnp.d("TemplateLivephotoMatting", "suspendImageMatting no subject, skip wait download sessionId=" + this.c);
                this.d.element = true;
            }
            TemplateLivephotoVideoMatting.Y(this.a, this.d, this.e, this.f);
        }

        @Override // com.oplus.aiunit.vision.t41
        public void g(int code, String message, String requestId) {
            hnp.b("TemplateLivephotoMatting", "suspendImageMatting error:" + code + " message:" + message + " requestId:" + requestId);
            if (this.e.isActive()) {
                this.f.activeSessionId = null;
                CancellableContinuation<ImageMattingResultRspData> cancellableContinuation = this.e;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(new TemplateVideoMattingException("封面抠图失败 code=" + code + " msg=" + message, Integer.valueOf(code)))));
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class g implements Function1<Throwable, Unit> {
        public g() {
        }

        public final void a(Throwable th) {
            TemplateLivephotoVideoMatting.this.x();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$h", "Lcom/oplus/aiunit/vision/ese;", "Lcom/oplus/aiunit/vision/fse;", "data", "", "e", "(Lcom/oplus/aiunit/vision/fse;)V", "", "code", "", "message", "requestId", "g", "(ILjava/lang/String;Ljava/lang/String;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class h implements ese {
        public final /* synthetic */ CancellableContinuation<fse> a;
        public final /* synthetic */ String b;
        public final /* synthetic */ TemplateLivephotoVideoMatting c;

        /* JADX WARN: Multi-variable type inference failed */
        public h(CancellableContinuation<? super fse> cancellableContinuation, String str, TemplateLivephotoVideoMatting templateLivephotoVideoMatting) {
            this.a = cancellableContinuation;
            this.b = str;
            this.c = templateLivephotoVideoMatting;
        }

        @Override // com.oplus.aiunit.vision.ese
        public void e(fse data) {
            boolean zIsActive = this.a.isActive();
            boolean z = data == null;
            String strB = data != null ? data.b() : null;
            String strA = data != null ? data.a() : null;
            hnp.d("TemplateLivephotoMatting", "fact preUpload onUploadFinish active=" + zIsActive + " dataNull=" + z + " objId=" + strB + " bucket=" + strA + " sessionId=" + this.b);
            if (this.a.isActive()) {
                this.c.activeSessionId = null;
                if (data != null) {
                    this.a.resumeWith(Result.m4889constructorimpl(data));
                    return;
                }
                CancellableContinuation<fse> cancellableContinuation = this.a;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(new TemplateVideoMattingException("预上传返回为空", null, 2, null))));
            }
        }

        @Override // com.oplus.aiunit.vision.t41
        public void g(int code, String message, String requestId) {
            hnp.b("TemplateLivephotoMatting", "fact preUpload onError code=" + code + " msg=" + message + " requestId=" + requestId + " active=" + this.a.isActive() + " sessionId=" + this.b);
            if (this.a.isActive()) {
                this.c.activeSessionId = null;
                CancellableContinuation<fse> cancellableContinuation = this.a;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(new TemplateVideoMattingException("预上传失败 code=" + code + " msg=" + message, Integer.valueOf(code)))));
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class i implements Function1<Throwable, Unit> {
        public final /* synthetic */ String i;
        public final /* synthetic */ TemplateLivephotoVideoMatting j;

        public i(String str, TemplateLivephotoVideoMatting templateLivephotoVideoMatting) {
            this.i = str;
            this.j = templateLivephotoVideoMatting;
        }

        public final void a(Throwable th) {
            hnp.g("TemplateLivephotoMatting", "fact preUpload cancelled sessionId=" + this.i);
            this.j.x();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ+\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/preview/TemplateLivephotoVideoMatting$j", "Lcom/oplus/aiunit/vision/jxa;", "Lcom/oplus/aiunit/livephotomatting/data/LivephotoMattingRspData;", "data", "", "d", "(Lcom/oplus/aiunit/livephotomatting/data/LivephotoMattingRspData;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "", "code", "", "message", "requestId", "g", "(ILjava/lang/String;Ljava/lang/String;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class j implements jxa {
        public final /* synthetic */ CancellableContinuation<LivephotoMattingRspData> a;
        public final /* synthetic */ String b;
        public final /* synthetic */ TemplateLivephotoVideoMatting c;
        public final /* synthetic */ Function1<Integer, Unit> d;

        /* JADX WARN: Multi-variable type inference failed */
        public j(CancellableContinuation<? super LivephotoMattingRspData> cancellableContinuation, String str, TemplateLivephotoVideoMatting templateLivephotoVideoMatting, Function1<? super Integer, Unit> function1) {
            this.a = cancellableContinuation;
            this.b = str;
            this.c = templateLivephotoVideoMatting;
            this.d = function1;
        }

        @Override // com.oplus.aiunit.vision.jxa
        public void a() {
            hnp.d("TemplateLivephotoMatting", "fact videoMatting onUploadFinish sessionId=" + this.b);
            this.d.invoke(50);
        }

        @Override // com.oplus.aiunit.vision.jxa
        public void b() {
            hnp.d("TemplateLivephotoMatting", "fact videoMatting onDownloadFinish sessionId=" + this.b);
            this.d.invoke(90);
        }

        @Override // com.oplus.aiunit.vision.jxa
        public void d(LivephotoMattingRspData data) {
            Intrinsics.checkNotNullParameter(data, "data");
            boolean zIsActive = this.a.isActive();
            VideoMattingResultData videoMattingResult = data.getVideoMattingResult();
            String maskData = videoMattingResult != null ? videoMattingResult.getMaskData() : null;
            boolean z = maskData == null || StringsKt.isBlank(maskData);
            String str = this.b;
            StringBuilder sb = new StringBuilder();
            sb.append("fact videoMatting onDataAvailable active=");
            sb.append(zIsActive);
            sb.append(" hasMask=");
            sb.append(!z);
            sb.append(" sessionId=");
            sb.append(str);
            hnp.d("TemplateLivephotoMatting", sb.toString());
            if (this.a.isActive()) {
                this.c.activeSessionId = null;
                this.d.invoke(100);
                this.a.resumeWith(Result.m4889constructorimpl(data));
            }
        }

        @Override // com.oplus.aiunit.vision.t41
        public void g(int code, String message, String requestId) {
            hnp.b("TemplateLivephotoMatting", "fact videoMatting onError code=" + code + " msg=" + message + " requestId=" + requestId + " active=" + this.a.isActive() + " sessionId=" + this.b);
            if (this.a.isActive()) {
                this.c.activeSessionId = null;
                CancellableContinuation<LivephotoMattingRspData> cancellableContinuation = this.a;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(new TemplateVideoMattingException("视频抠图失败 code=" + code + " msg=" + message, Integer.valueOf(code)))));
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class k implements Function1<Throwable, Unit> {
        public final /* synthetic */ String i;
        public final /* synthetic */ TemplateLivephotoVideoMatting j;

        public k(String str, TemplateLivephotoVideoMatting templateLivephotoVideoMatting) {
            this.i = str;
            this.j = templateLivephotoVideoMatting;
        }

        public final void a(Throwable th) {
            hnp.g("TemplateLivephotoMatting", "fact videoMatting cancelled sessionId=" + this.i);
            this.j.x();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    public TemplateLivephotoVideoMatting(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.client = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.dvm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateLivephotoVideoMatting.y(this.i);
            }
        });
        this.uriHelper = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.evm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateLivephotoVideoMatting.b0(this.i);
            }
        });
        this.mainHandler = new Handler(Looper.getMainLooper());
    }

    public static final void I(a aVar, String str, Integer num) {
        aVar.b(str, num);
    }

    public static final void K(a aVar, Stage stage, int i2) {
        aVar.a(stage, RangesKt.coerceIn(i2, 0, 100));
    }

    public static final void M(a aVar, String str) {
        aVar.onSuccess(str);
    }

    public static final Unit T(TemplateLivephotoVideoMatting templateLivephotoVideoMatting, a aVar, int i2) {
        templateLivephotoVideoMatting.J(aVar, Stage.COVER_MATTING, ((i2 * 25) / 100) + 15);
        return Unit.INSTANCE;
    }

    public static final Unit U(TemplateLivephotoVideoMatting templateLivephotoVideoMatting, a aVar, int i2) {
        templateLivephotoVideoMatting.J(aVar, Stage.PRE_UPLOAD, ((i2 * 15) / 100) + 45);
        return Unit.INSTANCE;
    }

    public static final Unit V(TemplateLivephotoVideoMatting templateLivephotoVideoMatting, a aVar, int i2) {
        templateLivephotoVideoMatting.J(aVar, Stage.VIDEO_MATTING, ((i2 * 35) / 100) + 65);
        return Unit.INSTANCE;
    }

    public static final void Y(Ref.ObjectRef<ImageMattingResultRspData> objectRef, Ref.BooleanRef booleanRef, CancellableContinuation<? super ImageMattingResultRspData> cancellableContinuation, TemplateLivephotoVideoMatting templateLivephotoVideoMatting) {
        ImageMattingResultRspData imageMattingResultRspData = objectRef.element;
        if (imageMattingResultRspData != null && booleanRef.element && cancellableContinuation.isActive()) {
            templateLivephotoVideoMatting.activeSessionId = null;
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(imageMattingResultRspData));
        }
    }

    public static final l3n b0(TemplateLivephotoVideoMatting templateLivephotoVideoMatting) {
        return new l3n(templateLivephotoVideoMatting.appContext);
    }

    public static final n1 y(TemplateLivephotoVideoMatting templateLivephotoVideoMatting) {
        return new n1(templateLivephotoVideoMatting.appContext, "health_watchface_video_matting");
    }

    public final n1 A() {
        return (n1) this.client.getValue();
    }

    public final l3n B() {
        return (l3n) this.uriHelper.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object C(Uri uri, int i2, int i3, Uri uri2, Function1<? super Integer, Unit> function1, Continuation<? super ImageMattingStep> continuation) throws TemplateVideoMattingException {
        TemplateLivephotoVideoMatting$mattingCoverImage$1 templateLivephotoVideoMatting$mattingCoverImage$1;
        int i4;
        String str;
        int i5;
        Object obj;
        Uri uri3;
        Uri uri4;
        Function1<? super Integer, Unit> function12;
        ImageMattingResultData imageMattingResultData;
        ImageMattingResultRspData imageMattingResultRspData;
        int i6;
        Uri uri5;
        int i7;
        if (continuation instanceof TemplateLivephotoVideoMatting$mattingCoverImage$1) {
            templateLivephotoVideoMatting$mattingCoverImage$1 = (TemplateLivephotoVideoMatting$mattingCoverImage$1) continuation;
            int i8 = templateLivephotoVideoMatting$mattingCoverImage$1.label;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                templateLivephotoVideoMatting$mattingCoverImage$1.label = i8 - Integer.MIN_VALUE;
            } else {
                templateLivephotoVideoMatting$mattingCoverImage$1 = new TemplateLivephotoVideoMatting$mattingCoverImage$1(this, continuation);
            }
        }
        TemplateLivephotoVideoMatting$mattingCoverImage$1 templateLivephotoVideoMatting$mattingCoverImage$12 = templateLivephotoVideoMatting$mattingCoverImage$1;
        Object objF = templateLivephotoVideoMatting$mattingCoverImage$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i9 = templateLivephotoVideoMatting$mattingCoverImage$12.label;
        if (i9 == 0) {
            ResultKt.throwOnFailure(objF);
            String strE = E();
            templateLivephotoVideoMatting$mattingCoverImage$12.L$0 = uri;
            templateLivephotoVideoMatting$mattingCoverImage$12.L$1 = uri2;
            templateLivephotoVideoMatting$mattingCoverImage$12.L$2 = SpillingKt.nullOutSpilledVariable(function1);
            templateLivephotoVideoMatting$mattingCoverImage$12.L$3 = SpillingKt.nullOutSpilledVariable(strE);
            templateLivephotoVideoMatting$mattingCoverImage$12.I$0 = i2;
            i4 = i3;
            templateLivephotoVideoMatting$mattingCoverImage$12.I$1 = i4;
            templateLivephotoVideoMatting$mattingCoverImage$12.label = 1;
            Object objX = X(strE, uri, uri2, function1, templateLivephotoVideoMatting$mattingCoverImage$12);
            if (objX != coroutine_suspended) {
                str = strE;
                i5 = i2;
                obj = objX;
                uri3 = uri;
                uri4 = uri2;
                function12 = function1;
            }
            return coroutine_suspended;
        }
        if (i9 != 1) {
            if (i9 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i10 = templateLivephotoVideoMatting$mattingCoverImage$12.I$1;
            int i11 = templateLivephotoVideoMatting$mattingCoverImage$12.I$0;
            ImageMattingResultData imageMattingResultData2 = (ImageMattingResultData) templateLivephotoVideoMatting$mattingCoverImage$12.L$5;
            imageMattingResultRspData = (ImageMattingResultRspData) templateLivephotoVideoMatting$mattingCoverImage$12.L$4;
            Uri uri6 = (Uri) templateLivephotoVideoMatting$mattingCoverImage$12.L$0;
            ResultKt.throwOnFailure(objF);
            imageMattingResultData = imageMattingResultData2;
            i6 = i11;
            uri5 = uri6;
            i7 = i10;
            Uri uri7 = (Uri) objF;
            B().f(uri7);
            return new ImageMattingStep(uri5, i6, i7, uri7, imageMattingResultData.getBrokenDims(), imageMattingResultData.getStrokeCoordinates(), imageMattingResultRspData.getObjId(), imageMattingResultRspData.getBucketName());
        }
        int i12 = templateLivephotoVideoMatting$mattingCoverImage$12.I$1;
        i5 = templateLivephotoVideoMatting$mattingCoverImage$12.I$0;
        str = (String) templateLivephotoVideoMatting$mattingCoverImage$12.L$3;
        function12 = (Function1) templateLivephotoVideoMatting$mattingCoverImage$12.L$2;
        Uri uri8 = (Uri) templateLivephotoVideoMatting$mattingCoverImage$12.L$1;
        uri3 = (Uri) templateLivephotoVideoMatting$mattingCoverImage$12.L$0;
        ResultKt.throwOnFailure(objF);
        obj = objF;
        uri4 = uri8;
        i4 = i12;
        ImageMattingResultRspData imageMattingResultRspData2 = (ImageMattingResultRspData) obj;
        List<ImageMattingResultData> imageMattingResult = imageMattingResultRspData2.getImageMattingResult();
        Intrinsics.checkNotNullExpressionValue(imageMattingResult, "getImageMattingResult(...)");
        imageMattingResultData = (ImageMattingResultData) CollectionsKt.firstOrNull((List) imageMattingResult);
        if (imageMattingResultData == null) {
            throw new TemplateVideoMattingException("封面抠图未返回主体", Boxing.boxInt(-1001));
        }
        String maskData = imageMattingResultData.getMaskData();
        Intrinsics.checkNotNull(maskData);
        if (StringsKt.isBlank(maskData)) {
            maskData = null;
        }
        Uri uriQ = Q(uri4, maskData);
        TemplateVideoMattingMaskNormalizer templateVideoMattingMaskNormalizer = TemplateVideoMattingMaskNormalizer.a;
        Context context = this.appContext;
        List<Integer> brokenDims = imageMattingResultData.getBrokenDims();
        templateLivephotoVideoMatting$mattingCoverImage$12.L$0 = uri3;
        templateLivephotoVideoMatting$mattingCoverImage$12.L$1 = SpillingKt.nullOutSpilledVariable(uri4);
        templateLivephotoVideoMatting$mattingCoverImage$12.L$2 = SpillingKt.nullOutSpilledVariable(function12);
        templateLivephotoVideoMatting$mattingCoverImage$12.L$3 = SpillingKt.nullOutSpilledVariable(str);
        templateLivephotoVideoMatting$mattingCoverImage$12.L$4 = imageMattingResultRspData2;
        templateLivephotoVideoMatting$mattingCoverImage$12.L$5 = imageMattingResultData;
        templateLivephotoVideoMatting$mattingCoverImage$12.L$6 = SpillingKt.nullOutSpilledVariable(maskData);
        templateLivephotoVideoMatting$mattingCoverImage$12.L$7 = SpillingKt.nullOutSpilledVariable(uriQ);
        templateLivephotoVideoMatting$mattingCoverImage$12.I$0 = i5;
        templateLivephotoVideoMatting$mattingCoverImage$12.I$1 = i4;
        templateLivephotoVideoMatting$mattingCoverImage$12.label = 2;
        Uri uri9 = uri3;
        objF = templateVideoMattingMaskNormalizer.f(context, uri9, uriQ, brokenDims, templateLivephotoVideoMatting$mattingCoverImage$12);
        if (objF != coroutine_suspended) {
            imageMattingResultRspData = imageMattingResultRspData2;
            i6 = i5;
            uri5 = uri9;
            i7 = i4;
            Uri uri72 = (Uri) objF;
            B().f(uri72);
            return new ImageMattingStep(uri5, i6, i7, uri72, imageMattingResultData.getBrokenDims(), imageMattingResultData.getStrokeCoordinates(), imageMattingResultRspData.getObjId(), imageMattingResultRspData.getBucketName());
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object D(String str, Uri uri, Uri uri2, ImageMattingStep imageMattingStep, PreUploadStep preUploadStep, Uri uri3, String str2, jql jqlVar, Function1<? super Integer, Unit> function1, Continuation<? super Unit> continuation) throws TemplateVideoMattingException {
        TemplateLivephotoVideoMatting$mattingVideo$1 templateLivephotoVideoMatting$mattingVideo$1;
        String str3;
        jql jqlVar2;
        String str4;
        Uri uri4;
        if (continuation instanceof TemplateLivephotoVideoMatting$mattingVideo$1) {
            templateLivephotoVideoMatting$mattingVideo$1 = (TemplateLivephotoVideoMatting$mattingVideo$1) continuation;
            int i2 = templateLivephotoVideoMatting$mattingVideo$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                templateLivephotoVideoMatting$mattingVideo$1.label = i2 - Integer.MIN_VALUE;
            } else {
                templateLivephotoVideoMatting$mattingVideo$1 = new TemplateLivephotoVideoMatting$mattingVideo$1(this, continuation);
            }
        }
        TemplateLivephotoVideoMatting$mattingVideo$1 templateLivephotoVideoMatting$mattingVideo$12 = templateLivephotoVideoMatting$mattingVideo$1;
        Object objA0 = templateLivephotoVideoMatting$mattingVideo$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = templateLivephotoVideoMatting$mattingVideo$12.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA0);
            String strE = E();
            B().f(uri);
            B().f(uri2);
            B().f(imageMattingStep.getImageMaskUri());
            function1.invoke(Boxing.boxInt(10));
            templateLivephotoVideoMatting$mattingVideo$12.L$0 = str;
            templateLivephotoVideoMatting$mattingVideo$12.L$1 = SpillingKt.nullOutSpilledVariable(uri);
            templateLivephotoVideoMatting$mattingVideo$12.L$2 = SpillingKt.nullOutSpilledVariable(uri2);
            templateLivephotoVideoMatting$mattingVideo$12.L$3 = SpillingKt.nullOutSpilledVariable(imageMattingStep);
            templateLivephotoVideoMatting$mattingVideo$12.L$4 = SpillingKt.nullOutSpilledVariable(preUploadStep);
            templateLivephotoVideoMatting$mattingVideo$12.L$5 = uri3;
            str3 = str2;
            templateLivephotoVideoMatting$mattingVideo$12.L$6 = str3;
            jqlVar2 = jqlVar;
            templateLivephotoVideoMatting$mattingVideo$12.L$7 = jqlVar2;
            templateLivephotoVideoMatting$mattingVideo$12.L$8 = SpillingKt.nullOutSpilledVariable(function1);
            templateLivephotoVideoMatting$mattingVideo$12.L$9 = SpillingKt.nullOutSpilledVariable(strE);
            templateLivephotoVideoMatting$mattingVideo$12.label = 1;
            objA0 = a0(strE, uri, uri2, imageMattingStep, preUploadStep, uri3, function1, templateLivephotoVideoMatting$mattingVideo$12);
            if (objA0 == coroutine_suspended) {
                return coroutine_suspended;
            }
            str4 = str;
            uri4 = uri3;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jql jqlVar3 = (jql) templateLivephotoVideoMatting$mattingVideo$12.L$7;
            String str5 = (String) templateLivephotoVideoMatting$mattingVideo$12.L$6;
            uri4 = (Uri) templateLivephotoVideoMatting$mattingVideo$12.L$5;
            str4 = (String) templateLivephotoVideoMatting$mattingVideo$12.L$0;
            ResultKt.throwOnFailure(objA0);
            jqlVar2 = jqlVar3;
            str3 = str5;
        }
        LivephotoMattingRspData livephotoMattingRspData = (LivephotoMattingRspData) objA0;
        G(str4, str3, jqlVar2, livephotoMattingRspData);
        VideoMattingResultData videoMattingResult = livephotoMattingRspData.getVideoMattingResult();
        R(uri4, videoMattingResult != null ? videoMattingResult.getMaskData() : null);
        return Unit.INSTANCE;
    }

    public final String E() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.activeSessionId = string;
        return string;
    }

    public final void F(String videoKey, jql artifactStore, Uri coverUri, ImageMattingStep imageStep) throws TemplateVideoMattingException {
        List<List<Integer>> list;
        if (videoKey != null) {
            if (StringsKt.isBlank(videoKey)) {
                videoKey = null;
            }
            if (videoKey == null || artifactStore == null) {
                return;
            }
            artifactStore.c(B().a(coverUri));
            artifactStore.a(B().a(imageStep.getImageMaskUri()));
            List<Integer> listG = imageStep.g();
            List<List<Integer>> listF = imageStep.f();
            if (listG == null || listG.size() < 4 || (list = listF) == null || list.isEmpty()) {
                throw new TemplateVideoMattingException("封面描边坐标缺失 key=" + videoKey, null, 2, null);
            }
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listF.iterator();
            while (it.hasNext()) {
                List list2 = (List) it.next();
                CoverContourPoint coverContourPoint = list2.size() >= 2 ? new CoverContourPoint(((Number) list2.get(0)).intValue(), ((Number) list2.get(1)).intValue()) : null;
                if (coverContourPoint != null) {
                    arrayList.add(coverContourPoint);
                }
            }
            VideoCoverStrokeMeta videoCoverStrokeMeta = new VideoCoverStrokeMeta(imageStep.getCoverWidth(), imageStep.getCoverHeight(), listG.get(0).intValue(), listG.get(1).intValue(), listG.get(2).intValue(), listG.get(3).intValue(), arrayList);
            File fileH = artifactStore.h();
            qho.a.f(fileH, videoCoverStrokeMeta);
            artifactStore.b(fileH);
        }
    }

    public final void G(String sourceVideoUri, String videoKey, jql artifactStore, LivephotoMattingRspData response) {
        if (videoKey != null) {
            if (StringsKt.isBlank(videoKey)) {
                videoKey = null;
            }
            if (videoKey == null || artifactStore == null) {
                return;
            }
            pho.a.b(artifactStore, response, jjo.a.d(this.appContext, sourceVideoUri));
        }
    }

    public final void H(final a callback, final String reason, final Integer errorCode) {
        this.mainHandler.post(new Runnable() { // from class: com.oplus.aiunit.vision.fvm
            @Override // java.lang.Runnable
            public final void run() {
                TemplateLivephotoVideoMatting.I(callback, reason, errorCode);
            }
        });
    }

    public final void J(final a callback, final Stage stage, final int percent) {
        this.mainHandler.post(new Runnable() { // from class: com.oplus.aiunit.vision.gvm
            @Override // java.lang.Runnable
            public final void run() {
                TemplateLivephotoVideoMatting.K(callback, stage, percent);
            }
        });
    }

    public final void L(final a callback, final String maskPath) {
        this.mainHandler.post(new Runnable() { // from class: com.oplus.aiunit.vision.hvm
            @Override // java.lang.Runnable
            public final void run() {
                TemplateLivephotoVideoMatting.M(callback, maskPath);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object N(Uri uri, Function1<? super Integer, Unit> function1, Continuation<? super PreUploadStep> continuation) {
        TemplateLivephotoVideoMatting$preUploadVideo$1 templateLivephotoVideoMatting$preUploadVideo$1;
        if (continuation instanceof TemplateLivephotoVideoMatting$preUploadVideo$1) {
            templateLivephotoVideoMatting$preUploadVideo$1 = (TemplateLivephotoVideoMatting$preUploadVideo$1) continuation;
            int i2 = templateLivephotoVideoMatting$preUploadVideo$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                templateLivephotoVideoMatting$preUploadVideo$1.label = i2 - Integer.MIN_VALUE;
            } else {
                templateLivephotoVideoMatting$preUploadVideo$1 = new TemplateLivephotoVideoMatting$preUploadVideo$1(this, continuation);
            }
        }
        Object objZ = templateLivephotoVideoMatting$preUploadVideo$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = templateLivephotoVideoMatting$preUploadVideo$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objZ);
            String strE = E();
            function1.invoke(Boxing.boxInt(10));
            templateLivephotoVideoMatting$preUploadVideo$1.L$0 = SpillingKt.nullOutSpilledVariable(uri);
            templateLivephotoVideoMatting$preUploadVideo$1.L$1 = function1;
            templateLivephotoVideoMatting$preUploadVideo$1.L$2 = SpillingKt.nullOutSpilledVariable(strE);
            templateLivephotoVideoMatting$preUploadVideo$1.label = 1;
            objZ = Z(strE, uri, templateLivephotoVideoMatting$preUploadVideo$1);
            if (objZ == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function1 = (Function1) templateLivephotoVideoMatting$preUploadVideo$1.L$1;
            ResultKt.throwOnFailure(objZ);
        }
        fse fseVar = (fse) objZ;
        function1.invoke(Boxing.boxInt(100));
        return new PreUploadStep(fseVar.b(), fseVar.a());
    }

    @Nullable
    public final Object O(@NotNull String str, @Nullable String str2, @Nullable jql jqlVar, @NotNull Function1<? super Integer, Unit> function1, @NotNull Continuation<? super CloudProbeResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TemplateLivephotoVideoMatting$probeCoverMatting$3(this, str, str2, jqlVar, function1, null), continuation);
    }

    public final CoverMattingInput P(String sourceVideoUri) {
        l3n l3nVarB = B();
        Uri uri = Uri.parse(sourceVideoUri);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        Uri uriI = l3nVarB.i(uri);
        B().f(uriI);
        Bitmap bitmapG = VideoEditSessionHelper.a.g(this.appContext, uriI);
        if (bitmapG == null) {
            return null;
        }
        int width = bitmapG.getWidth();
        int height = bitmapG.getHeight();
        Uri uriJ = B().j(bitmapG);
        if (!bitmapG.isRecycled()) {
            bitmapG.recycle();
        }
        B().f(uriJ);
        return new CoverMattingInput(uriJ, width, height);
    }

    public final Uri Q(Uri maskWriteBack, String cloudMaskData) throws TemplateVideoMattingException {
        String lowerCase;
        long jC = B().c(maskWriteBack);
        if (jC >= 512) {
            return maskWriteBack;
        }
        if (cloudMaskData != null && !StringsKt.isBlank(cloudMaskData)) {
            Uri uri = Uri.parse(cloudMaskData);
            String scheme = uri.getScheme();
            if (scheme != null) {
                Locale US = Locale.US;
                Intrinsics.checkNotNullExpressionValue(US, "US");
                lowerCase = scheme.toLowerCase(US);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (Intrinsics.areEqual(lowerCase, DataCollection.CONTENT) || Intrinsics.areEqual(lowerCase, "file")) {
                l3n l3nVarB = B();
                Intrinsics.checkNotNull(uri);
                return l3nVarB.i(uri);
            }
        }
        throw new TemplateVideoMattingException("封面 mask 无本地可读文件 writeBack=" + maskWriteBack + " size=" + jC, null, 2, null);
    }

    public final Uri R(Uri maskWriteBack, String cloudMaskData) throws TemplateVideoMattingException {
        String lowerCase;
        long jC = B().c(maskWriteBack);
        if (jC >= 512) {
            return maskWriteBack;
        }
        if (cloudMaskData != null && !StringsKt.isBlank(cloudMaskData)) {
            Uri uri = Uri.parse(cloudMaskData);
            String scheme = uri.getScheme();
            if (scheme != null) {
                Locale US = Locale.US;
                Intrinsics.checkNotNullExpressionValue(US, "US");
                lowerCase = scheme.toLowerCase(US);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (Intrinsics.areEqual(lowerCase, DataCollection.CONTENT) || Intrinsics.areEqual(lowerCase, "file")) {
                l3n l3nVarB = B();
                Intrinsics.checkNotNull(uri);
                Uri uriI = l3nVarB.i(uri);
                if (B().c(uriI) >= 512) {
                    return uriI;
                }
            }
        }
        throw new TemplateVideoMattingException("视频 mask 无效 writeBack=" + maskWriteBack + " size=" + jC + " uri=" + cloudMaskData, null, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v8, types: [java.lang.Integer, kotlin.jvm.internal.DefaultConstructorMarker] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object S(String str, File file, String str2, jql jqlVar, final a aVar, Continuation<? super Unit> continuation) throws TemplateVideoMattingException {
        TemplateLivephotoVideoMatting$runMattingPipeline$1 templateLivephotoVideoMatting$runMattingPipeline$1;
        String str3;
        boolean z;
        TemplateLivephotoVideoMatting$runMattingPipeline$1 templateLivephotoVideoMatting$runMattingPipeline$12;
        Uri uri;
        Uri uri2;
        int i2;
        int i3;
        final a aVar2;
        Uri uri3;
        CoverMattingInput coverMattingInput;
        File file2;
        jql jqlVar2;
        String str4;
        ImageMattingStep imageMattingStep;
        File file3;
        String str5;
        a aVar3;
        Uri uri4;
        Object objN;
        Object objM4889constructorimpl;
        final a aVar4;
        jql jqlVar3;
        Throwable thM4892exceptionOrNullimpl;
        Uri uri5;
        Object obj;
        PreUploadStep preUploadStep;
        PreUploadStep preUploadStep2;
        String bucketName;
        ImageMattingStep imageMattingStep2;
        Uri uri6;
        Uri uriH;
        Function1<? super Integer, Unit> function1;
        String str6;
        ?? r14;
        File file4;
        final TemplateLivephotoVideoMatting templateLivephotoVideoMatting = this;
        if (continuation instanceof TemplateLivephotoVideoMatting$runMattingPipeline$1) {
            templateLivephotoVideoMatting$runMattingPipeline$1 = (TemplateLivephotoVideoMatting$runMattingPipeline$1) continuation;
            int i4 = templateLivephotoVideoMatting$runMattingPipeline$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                templateLivephotoVideoMatting$runMattingPipeline$1.label = i4 - Integer.MIN_VALUE;
            } else {
                templateLivephotoVideoMatting$runMattingPipeline$1 = new TemplateLivephotoVideoMatting$runMattingPipeline$1(templateLivephotoVideoMatting, continuation);
            }
        }
        TemplateLivephotoVideoMatting$runMattingPipeline$1 templateLivephotoVideoMatting$runMattingPipeline$13 = templateLivephotoVideoMatting$runMattingPipeline$1;
        Object obj2 = templateLivephotoVideoMatting$runMattingPipeline$13.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = templateLivephotoVideoMatting$runMattingPipeline$13.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj2);
            l3n l3nVarB = templateLivephotoVideoMatting.B();
            Uri uri7 = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri7, "parse(...)");
            Uri uriI = l3nVarB.i(uri7);
            templateLivephotoVideoMatting.B().f(uriI);
            Stage stage = Stage.COVER_MATTING;
            templateLivephotoVideoMatting.J(aVar, stage, 5);
            CoverMattingInput coverMattingInputP = P(str);
            if (coverMattingInputP == null) {
                throw new TemplateVideoMattingException("无法抽取视频首帧: " + str, null, 2, null);
            }
            Uri uri8 = coverMattingInputP.getUri();
            int width = coverMattingInputP.getWidth();
            int height = coverMattingInputP.getHeight();
            Uri uriB = templateLivephotoVideoMatting.B().b();
            templateLivephotoVideoMatting.B().g(uriB);
            templateLivephotoVideoMatting.J(aVar, stage, 15);
            Function1<? super Integer, Unit> function12 = new Function1() { // from class: com.oplus.aiunit.vision.avm
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return TemplateLivephotoVideoMatting.T(this.i, aVar, ((Integer) obj3).intValue());
                }
            };
            templateLivephotoVideoMatting$runMattingPipeline$13.L$0 = str;
            templateLivephotoVideoMatting$runMattingPipeline$13.L$1 = file;
            str3 = str2;
            templateLivephotoVideoMatting$runMattingPipeline$13.L$2 = str3;
            templateLivephotoVideoMatting$runMattingPipeline$13.L$3 = jqlVar;
            templateLivephotoVideoMatting$runMattingPipeline$13.L$4 = aVar;
            templateLivephotoVideoMatting$runMattingPipeline$13.L$5 = uriI;
            templateLivephotoVideoMatting$runMattingPipeline$13.L$6 = SpillingKt.nullOutSpilledVariable(coverMattingInputP);
            templateLivephotoVideoMatting$runMattingPipeline$13.L$7 = uri8;
            templateLivephotoVideoMatting$runMattingPipeline$13.L$8 = SpillingKt.nullOutSpilledVariable(uriB);
            templateLivephotoVideoMatting$runMattingPipeline$13.I$0 = width;
            templateLivephotoVideoMatting$runMattingPipeline$13.I$1 = height;
            templateLivephotoVideoMatting$runMattingPipeline$13.label = 1;
            z = true;
            templateLivephotoVideoMatting$runMattingPipeline$12 = templateLivephotoVideoMatting$runMattingPipeline$13;
            templateLivephotoVideoMatting = this;
            Object objC = templateLivephotoVideoMatting.C(uri8, width, height, uriB, function12, templateLivephotoVideoMatting$runMattingPipeline$12);
            if (objC != coroutine_suspended) {
                uri = uri8;
                obj2 = objC;
                uri2 = uriB;
                i2 = width;
                i3 = height;
                aVar2 = aVar;
                uri3 = uriI;
                coverMattingInput = coverMattingInputP;
                file2 = file;
                jqlVar2 = jqlVar;
                str4 = str;
            }
            return coroutine_suspended;
        }
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar4 = (a) templateLivephotoVideoMatting$runMattingPipeline$13.L$4;
                file4 = (File) templateLivephotoVideoMatting$runMattingPipeline$13.L$1;
                ResultKt.throwOnFailure(obj2);
                r14 = 0;
                if (!file4.isFile() && file4.length() >= 512) {
                    String absolutePath = file4.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    templateLivephotoVideoMatting.L(aVar4, absolutePath);
                    return Unit.INSTANCE;
                }
                throw new TemplateVideoMattingException("mask 产物无效: " + file4.getAbsolutePath() + " len=" + file4.length(), r14, 2, r14);
            }
            i3 = templateLivephotoVideoMatting$runMattingPipeline$13.I$1;
            i2 = templateLivephotoVideoMatting$runMattingPipeline$13.I$0;
            imageMattingStep = (ImageMattingStep) templateLivephotoVideoMatting$runMattingPipeline$13.L$9;
            Uri uri9 = (Uri) templateLivephotoVideoMatting$runMattingPipeline$13.L$8;
            uri = (Uri) templateLivephotoVideoMatting$runMattingPipeline$13.L$7;
            CoverMattingInput coverMattingInput2 = (CoverMattingInput) templateLivephotoVideoMatting$runMattingPipeline$13.L$6;
            Uri uri10 = (Uri) templateLivephotoVideoMatting$runMattingPipeline$13.L$5;
            a aVar5 = (a) templateLivephotoVideoMatting$runMattingPipeline$13.L$4;
            jql jqlVar4 = (jql) templateLivephotoVideoMatting$runMattingPipeline$13.L$3;
            String str7 = (String) templateLivephotoVideoMatting$runMattingPipeline$13.L$2;
            file3 = (File) templateLivephotoVideoMatting$runMattingPipeline$13.L$1;
            str5 = (String) templateLivephotoVideoMatting$runMattingPipeline$13.L$0;
            try {
                ResultKt.throwOnFailure(obj2);
                uri4 = uri9;
                templateLivephotoVideoMatting$runMattingPipeline$12 = templateLivephotoVideoMatting$runMattingPipeline$13;
                uri3 = uri10;
                aVar3 = aVar5;
                jqlVar2 = jqlVar4;
                str3 = str7;
                z = true;
                coverMattingInput = coverMattingInput2;
                try {
                    objM4889constructorimpl = Result.m4889constructorimpl((PreUploadStep) obj2);
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                    Uri uri11 = uri4;
                    File file5 = file3;
                    Object obj3 = objM4889constructorimpl;
                    aVar4 = aVar3;
                    jqlVar3 = jqlVar2;
                    thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(obj3);
                    if (thM4892exceptionOrNullimpl != null) {
                    }
                    preUploadStep = (PreUploadStep) (Result.m4895isFailureimpl(obj) ? null : obj);
                    if (preUploadStep != null) {
                    }
                    if (preUploadStep != null) {
                    }
                    if (preUploadStep != null) {
                    }
                    imageMattingStep2 = imageMattingStep;
                    StringBuilder sb = new StringBuilder();
                    uri6 = uri;
                    sb.append("fact preUpload done hasResult=");
                    sb.append(z);
                    sb.append(" objId=");
                    sb.append(objId);
                    sb.append(" bucket=");
                    sb.append(bucketName);
                    hnp.d("TemplateLivephotoMatting", sb.toString());
                    templateLivephotoVideoMatting.J(aVar4, Stage.PRE_UPLOAD, 60);
                    uriH = templateLivephotoVideoMatting.B().h(file5);
                    templateLivephotoVideoMatting.J(aVar4, Stage.VIDEO_MATTING, 65);
                    hnp.d("TemplateLivephotoMatting", "intent videoMatting start writeBack=" + uriH);
                    function1 = new Function1() { // from class: com.oplus.aiunit.vision.cvm
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return TemplateLivephotoVideoMatting.V(this.i, aVar4, ((Integer) obj4).intValue());
                        }
                    };
                    templateLivephotoVideoMatting$runMattingPipeline$12.L$0 = SpillingKt.nullOutSpilledVariable(str5);
                    templateLivephotoVideoMatting$runMattingPipeline$12.L$1 = file5;
                    templateLivephotoVideoMatting$runMattingPipeline$12.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                    templateLivephotoVideoMatting$runMattingPipeline$12.L$3 = SpillingKt.nullOutSpilledVariable(jqlVar3);
                    templateLivephotoVideoMatting$runMattingPipeline$12.L$4 = aVar4;
                    templateLivephotoVideoMatting$runMattingPipeline$12.L$5 = SpillingKt.nullOutSpilledVariable(uri3);
                    templateLivephotoVideoMatting$runMattingPipeline$12.L$6 = SpillingKt.nullOutSpilledVariable(coverMattingInput);
                    templateLivephotoVideoMatting$runMattingPipeline$12.L$7 = SpillingKt.nullOutSpilledVariable(uri6);
                    templateLivephotoVideoMatting$runMattingPipeline$12.L$8 = SpillingKt.nullOutSpilledVariable(uri5);
                    templateLivephotoVideoMatting$runMattingPipeline$12.L$9 = SpillingKt.nullOutSpilledVariable(imageMattingStep2);
                    templateLivephotoVideoMatting$runMattingPipeline$12.L$10 = SpillingKt.nullOutSpilledVariable(preUploadStep2);
                    templateLivephotoVideoMatting$runMattingPipeline$12.L$11 = SpillingKt.nullOutSpilledVariable(uriH);
                    templateLivephotoVideoMatting$runMattingPipeline$12.I$0 = i2;
                    templateLivephotoVideoMatting$runMattingPipeline$12.I$1 = i3;
                    templateLivephotoVideoMatting$runMattingPipeline$12.label = 3;
                    str6 = str3;
                    r14 = 0;
                    if (templateLivephotoVideoMatting.D(str5, uri6, uri3, imageMattingStep2, preUploadStep2, uriH, str6, jqlVar3, function1, templateLivephotoVideoMatting$runMattingPipeline$12) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
            } catch (Throwable th2) {
                th = th2;
                uri4 = uri9;
                templateLivephotoVideoMatting$runMattingPipeline$12 = templateLivephotoVideoMatting$runMattingPipeline$13;
                uri3 = uri10;
                aVar3 = aVar5;
                jqlVar2 = jqlVar4;
                str3 = str7;
                z = true;
                coverMattingInput = coverMattingInput2;
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                Uri uri112 = uri4;
                File file52 = file3;
                Object obj32 = objM4889constructorimpl;
                aVar4 = aVar3;
                jqlVar3 = jqlVar2;
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(obj32);
                if (thM4892exceptionOrNullimpl != null) {
                }
                preUploadStep = (PreUploadStep) (Result.m4895isFailureimpl(obj) ? null : obj);
                if (preUploadStep != null) {
                }
                if (preUploadStep != null) {
                }
                if (preUploadStep != null) {
                }
                imageMattingStep2 = imageMattingStep;
                StringBuilder sb2 = new StringBuilder();
                uri6 = uri;
                sb2.append("fact preUpload done hasResult=");
                sb2.append(z);
                sb2.append(" objId=");
                sb2.append(objId);
                sb2.append(" bucket=");
                sb2.append(bucketName);
                hnp.d("TemplateLivephotoMatting", sb2.toString());
                templateLivephotoVideoMatting.J(aVar4, Stage.PRE_UPLOAD, 60);
                uriH = templateLivephotoVideoMatting.B().h(file52);
                templateLivephotoVideoMatting.J(aVar4, Stage.VIDEO_MATTING, 65);
                hnp.d("TemplateLivephotoMatting", "intent videoMatting start writeBack=" + uriH);
                function1 = new Function1() { // from class: com.oplus.aiunit.vision.cvm
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        return TemplateLivephotoVideoMatting.V(this.i, aVar4, ((Integer) obj4).intValue());
                    }
                };
                templateLivephotoVideoMatting$runMattingPipeline$12.L$0 = SpillingKt.nullOutSpilledVariable(str5);
                templateLivephotoVideoMatting$runMattingPipeline$12.L$1 = file52;
                templateLivephotoVideoMatting$runMattingPipeline$12.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                templateLivephotoVideoMatting$runMattingPipeline$12.L$3 = SpillingKt.nullOutSpilledVariable(jqlVar3);
                templateLivephotoVideoMatting$runMattingPipeline$12.L$4 = aVar4;
                templateLivephotoVideoMatting$runMattingPipeline$12.L$5 = SpillingKt.nullOutSpilledVariable(uri3);
                templateLivephotoVideoMatting$runMattingPipeline$12.L$6 = SpillingKt.nullOutSpilledVariable(coverMattingInput);
                templateLivephotoVideoMatting$runMattingPipeline$12.L$7 = SpillingKt.nullOutSpilledVariable(uri6);
                templateLivephotoVideoMatting$runMattingPipeline$12.L$8 = SpillingKt.nullOutSpilledVariable(uri5);
                templateLivephotoVideoMatting$runMattingPipeline$12.L$9 = SpillingKt.nullOutSpilledVariable(imageMattingStep2);
                templateLivephotoVideoMatting$runMattingPipeline$12.L$10 = SpillingKt.nullOutSpilledVariable(preUploadStep2);
                templateLivephotoVideoMatting$runMattingPipeline$12.L$11 = SpillingKt.nullOutSpilledVariable(uriH);
                templateLivephotoVideoMatting$runMattingPipeline$12.I$0 = i2;
                templateLivephotoVideoMatting$runMattingPipeline$12.I$1 = i3;
                templateLivephotoVideoMatting$runMattingPipeline$12.label = 3;
                str6 = str3;
                r14 = 0;
                if (templateLivephotoVideoMatting.D(str5, uri6, uri3, imageMattingStep2, preUploadStep2, uriH, str6, jqlVar3, function1, templateLivephotoVideoMatting$runMattingPipeline$12) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            Uri uri1122 = uri4;
            File file522 = file3;
            Object obj322 = objM4889constructorimpl;
            aVar4 = aVar3;
            jqlVar3 = jqlVar2;
            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(obj322);
            if (thM4892exceptionOrNullimpl != null) {
                String message = thM4892exceptionOrNullimpl.getMessage();
                uri5 = uri1122;
                StringBuilder sb3 = new StringBuilder();
                obj = obj322;
                sb3.append("fact preUpload skipped: ");
                sb3.append(message);
                hnp.g("TemplateLivephotoMatting", sb3.toString());
            } else {
                uri5 = uri1122;
                obj = obj322;
            }
            preUploadStep = (PreUploadStep) (Result.m4895isFailureimpl(obj) ? null : obj);
            boolean z2 = preUploadStep != null ? z : false;
            String objId = preUploadStep != null ? preUploadStep.getObjId() : null;
            if (preUploadStep != null) {
                preUploadStep2 = preUploadStep;
                bucketName = preUploadStep.getBucketName();
            } else {
                preUploadStep2 = preUploadStep;
                bucketName = null;
            }
            imageMattingStep2 = imageMattingStep;
            StringBuilder sb22 = new StringBuilder();
            uri6 = uri;
            sb22.append("fact preUpload done hasResult=");
            sb22.append(z2);
            sb22.append(" objId=");
            sb22.append(objId);
            sb22.append(" bucket=");
            sb22.append(bucketName);
            hnp.d("TemplateLivephotoMatting", sb22.toString());
            templateLivephotoVideoMatting.J(aVar4, Stage.PRE_UPLOAD, 60);
            uriH = templateLivephotoVideoMatting.B().h(file522);
            templateLivephotoVideoMatting.J(aVar4, Stage.VIDEO_MATTING, 65);
            hnp.d("TemplateLivephotoMatting", "intent videoMatting start writeBack=" + uriH);
            function1 = new Function1() { // from class: com.oplus.aiunit.vision.cvm
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj4) {
                    return TemplateLivephotoVideoMatting.V(this.i, aVar4, ((Integer) obj4).intValue());
                }
            };
            templateLivephotoVideoMatting$runMattingPipeline$12.L$0 = SpillingKt.nullOutSpilledVariable(str5);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$1 = file522;
            templateLivephotoVideoMatting$runMattingPipeline$12.L$2 = SpillingKt.nullOutSpilledVariable(str3);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$3 = SpillingKt.nullOutSpilledVariable(jqlVar3);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$4 = aVar4;
            templateLivephotoVideoMatting$runMattingPipeline$12.L$5 = SpillingKt.nullOutSpilledVariable(uri3);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$6 = SpillingKt.nullOutSpilledVariable(coverMattingInput);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$7 = SpillingKt.nullOutSpilledVariable(uri6);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$8 = SpillingKt.nullOutSpilledVariable(uri5);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$9 = SpillingKt.nullOutSpilledVariable(imageMattingStep2);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$10 = SpillingKt.nullOutSpilledVariable(preUploadStep2);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$11 = SpillingKt.nullOutSpilledVariable(uriH);
            templateLivephotoVideoMatting$runMattingPipeline$12.I$0 = i2;
            templateLivephotoVideoMatting$runMattingPipeline$12.I$1 = i3;
            templateLivephotoVideoMatting$runMattingPipeline$12.label = 3;
            str6 = str3;
            r14 = 0;
            if (templateLivephotoVideoMatting.D(str5, uri6, uri3, imageMattingStep2, preUploadStep2, uriH, str6, jqlVar3, function1, templateLivephotoVideoMatting$runMattingPipeline$12) != coroutine_suspended) {
                file4 = file522;
                if (!file4.isFile()) {
                }
                throw new TemplateVideoMattingException("mask 产物无效: " + file4.getAbsolutePath() + " len=" + file4.length(), r14, 2, r14);
            }
            return coroutine_suspended;
        }
        int i6 = templateLivephotoVideoMatting$runMattingPipeline$13.I$1;
        int i7 = templateLivephotoVideoMatting$runMattingPipeline$13.I$0;
        Uri uri12 = (Uri) templateLivephotoVideoMatting$runMattingPipeline$13.L$8;
        Uri uri13 = (Uri) templateLivephotoVideoMatting$runMattingPipeline$13.L$7;
        CoverMattingInput coverMattingInput3 = (CoverMattingInput) templateLivephotoVideoMatting$runMattingPipeline$13.L$6;
        Uri uri14 = (Uri) templateLivephotoVideoMatting$runMattingPipeline$13.L$5;
        aVar2 = (a) templateLivephotoVideoMatting$runMattingPipeline$13.L$4;
        jqlVar2 = (jql) templateLivephotoVideoMatting$runMattingPipeline$13.L$3;
        str3 = (String) templateLivephotoVideoMatting$runMattingPipeline$13.L$2;
        file2 = (File) templateLivephotoVideoMatting$runMattingPipeline$13.L$1;
        str4 = (String) templateLivephotoVideoMatting$runMattingPipeline$13.L$0;
        ResultKt.throwOnFailure(obj2);
        coverMattingInput = coverMattingInput3;
        templateLivephotoVideoMatting$runMattingPipeline$12 = templateLivephotoVideoMatting$runMattingPipeline$13;
        z = true;
        uri3 = uri14;
        uri = uri13;
        uri2 = uri12;
        i2 = i7;
        i3 = i6;
        ImageMattingStep imageMattingStep3 = (ImageMattingStep) obj2;
        Uri uri15 = uri2;
        if (templateLivephotoVideoMatting.z(imageMattingStep3, i2, i3, str3) != CloudProbeResult.SUPPORTED) {
            throw new TemplateVideoMattingException("封面无有效主体", Boxing.boxInt(-1001));
        }
        templateLivephotoVideoMatting.F(str3, jqlVar2, uri, imageMattingStep3);
        templateLivephotoVideoMatting.J(aVar2, Stage.COVER_MATTING, 40);
        hnp.d("TemplateLivephotoMatting", "fact coverMatting done key=" + str3 + " cover=" + uri);
        templateLivephotoVideoMatting.J(aVar2, Stage.PRE_UPLOAD, 45);
        StringBuilder sb4 = new StringBuilder();
        sb4.append("intent preUpload start uri=");
        sb4.append(uri3);
        hnp.d("TemplateLivephotoMatting", sb4.toString());
        try {
            Result.Companion companion3 = Result.INSTANCE;
            Function1<? super Integer, Unit> function13 = new Function1() { // from class: com.oplus.aiunit.vision.bvm
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj4) {
                    return TemplateLivephotoVideoMatting.U(this.i, aVar2, ((Integer) obj4).intValue());
                }
            };
            templateLivephotoVideoMatting$runMattingPipeline$12.L$0 = str4;
            templateLivephotoVideoMatting$runMattingPipeline$12.L$1 = file2;
            templateLivephotoVideoMatting$runMattingPipeline$12.L$2 = str3;
            templateLivephotoVideoMatting$runMattingPipeline$12.L$3 = jqlVar2;
            templateLivephotoVideoMatting$runMattingPipeline$12.L$4 = aVar2;
            templateLivephotoVideoMatting$runMattingPipeline$12.L$5 = uri3;
            templateLivephotoVideoMatting$runMattingPipeline$12.L$6 = SpillingKt.nullOutSpilledVariable(coverMattingInput);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$7 = uri;
            templateLivephotoVideoMatting$runMattingPipeline$12.L$8 = SpillingKt.nullOutSpilledVariable(uri15);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$9 = imageMattingStep3;
            templateLivephotoVideoMatting$runMattingPipeline$12.L$10 = SpillingKt.nullOutSpilledVariable(templateLivephotoVideoMatting);
            templateLivephotoVideoMatting$runMattingPipeline$12.I$0 = i2;
            templateLivephotoVideoMatting$runMattingPipeline$12.I$1 = i3;
            templateLivephotoVideoMatting$runMattingPipeline$12.I$2 = 0;
            templateLivephotoVideoMatting$runMattingPipeline$12.label = 2;
            objN = templateLivephotoVideoMatting.N(uri3, function13, templateLivephotoVideoMatting$runMattingPipeline$12);
        } catch (Throwable th3) {
            th = th3;
            imageMattingStep = imageMattingStep3;
            file3 = file2;
            str5 = str4;
            aVar3 = aVar2;
            uri4 = uri15;
            Result.Companion companion22 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            Uri uri11222 = uri4;
            File file5222 = file3;
            Object obj3222 = objM4889constructorimpl;
            aVar4 = aVar3;
            jqlVar3 = jqlVar2;
            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(obj3222);
            if (thM4892exceptionOrNullimpl != null) {
            }
            preUploadStep = (PreUploadStep) (Result.m4895isFailureimpl(obj) ? null : obj);
            if (preUploadStep != null) {
            }
            if (preUploadStep != null) {
            }
            if (preUploadStep != null) {
            }
            imageMattingStep2 = imageMattingStep;
            StringBuilder sb222 = new StringBuilder();
            uri6 = uri;
            sb222.append("fact preUpload done hasResult=");
            sb222.append(z2);
            sb222.append(" objId=");
            sb222.append(objId);
            sb222.append(" bucket=");
            sb222.append(bucketName);
            hnp.d("TemplateLivephotoMatting", sb222.toString());
            templateLivephotoVideoMatting.J(aVar4, Stage.PRE_UPLOAD, 60);
            uriH = templateLivephotoVideoMatting.B().h(file5222);
            templateLivephotoVideoMatting.J(aVar4, Stage.VIDEO_MATTING, 65);
            hnp.d("TemplateLivephotoMatting", "intent videoMatting start writeBack=" + uriH);
            function1 = new Function1() { // from class: com.oplus.aiunit.vision.cvm
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj4) {
                    return TemplateLivephotoVideoMatting.V(this.i, aVar4, ((Integer) obj4).intValue());
                }
            };
            templateLivephotoVideoMatting$runMattingPipeline$12.L$0 = SpillingKt.nullOutSpilledVariable(str5);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$1 = file5222;
            templateLivephotoVideoMatting$runMattingPipeline$12.L$2 = SpillingKt.nullOutSpilledVariable(str3);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$3 = SpillingKt.nullOutSpilledVariable(jqlVar3);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$4 = aVar4;
            templateLivephotoVideoMatting$runMattingPipeline$12.L$5 = SpillingKt.nullOutSpilledVariable(uri3);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$6 = SpillingKt.nullOutSpilledVariable(coverMattingInput);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$7 = SpillingKt.nullOutSpilledVariable(uri6);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$8 = SpillingKt.nullOutSpilledVariable(uri5);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$9 = SpillingKt.nullOutSpilledVariable(imageMattingStep2);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$10 = SpillingKt.nullOutSpilledVariable(preUploadStep2);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$11 = SpillingKt.nullOutSpilledVariable(uriH);
            templateLivephotoVideoMatting$runMattingPipeline$12.I$0 = i2;
            templateLivephotoVideoMatting$runMattingPipeline$12.I$1 = i3;
            templateLivephotoVideoMatting$runMattingPipeline$12.label = 3;
            str6 = str3;
            r14 = 0;
            if (templateLivephotoVideoMatting.D(str5, uri6, uri3, imageMattingStep2, preUploadStep2, uriH, str6, jqlVar3, function1, templateLivephotoVideoMatting$runMattingPipeline$12) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (objN != coroutine_suspended) {
            imageMattingStep = imageMattingStep3;
            file3 = file2;
            str5 = str4;
            obj2 = objN;
            aVar3 = aVar2;
            uri4 = uri15;
            objM4889constructorimpl = Result.m4889constructorimpl((PreUploadStep) obj2);
            Uri uri112222 = uri4;
            File file52222 = file3;
            Object obj32222 = objM4889constructorimpl;
            aVar4 = aVar3;
            jqlVar3 = jqlVar2;
            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(obj32222);
            if (thM4892exceptionOrNullimpl != null) {
            }
            preUploadStep = (PreUploadStep) (Result.m4895isFailureimpl(obj) ? null : obj);
            if (preUploadStep != null) {
            }
            if (preUploadStep != null) {
            }
            if (preUploadStep != null) {
            }
            imageMattingStep2 = imageMattingStep;
            StringBuilder sb2222 = new StringBuilder();
            uri6 = uri;
            sb2222.append("fact preUpload done hasResult=");
            sb2222.append(z2);
            sb2222.append(" objId=");
            sb2222.append(objId);
            sb2222.append(" bucket=");
            sb2222.append(bucketName);
            hnp.d("TemplateLivephotoMatting", sb2222.toString());
            templateLivephotoVideoMatting.J(aVar4, Stage.PRE_UPLOAD, 60);
            uriH = templateLivephotoVideoMatting.B().h(file52222);
            templateLivephotoVideoMatting.J(aVar4, Stage.VIDEO_MATTING, 65);
            hnp.d("TemplateLivephotoMatting", "intent videoMatting start writeBack=" + uriH);
            function1 = new Function1() { // from class: com.oplus.aiunit.vision.cvm
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj4) {
                    return TemplateLivephotoVideoMatting.V(this.i, aVar4, ((Integer) obj4).intValue());
                }
            };
            templateLivephotoVideoMatting$runMattingPipeline$12.L$0 = SpillingKt.nullOutSpilledVariable(str5);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$1 = file52222;
            templateLivephotoVideoMatting$runMattingPipeline$12.L$2 = SpillingKt.nullOutSpilledVariable(str3);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$3 = SpillingKt.nullOutSpilledVariable(jqlVar3);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$4 = aVar4;
            templateLivephotoVideoMatting$runMattingPipeline$12.L$5 = SpillingKt.nullOutSpilledVariable(uri3);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$6 = SpillingKt.nullOutSpilledVariable(coverMattingInput);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$7 = SpillingKt.nullOutSpilledVariable(uri6);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$8 = SpillingKt.nullOutSpilledVariable(uri5);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$9 = SpillingKt.nullOutSpilledVariable(imageMattingStep2);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$10 = SpillingKt.nullOutSpilledVariable(preUploadStep2);
            templateLivephotoVideoMatting$runMattingPipeline$12.L$11 = SpillingKt.nullOutSpilledVariable(uriH);
            templateLivephotoVideoMatting$runMattingPipeline$12.I$0 = i2;
            templateLivephotoVideoMatting$runMattingPipeline$12.I$1 = i3;
            templateLivephotoVideoMatting$runMattingPipeline$12.label = 3;
            str6 = str3;
            r14 = 0;
            if (templateLivephotoVideoMatting.D(str5, uri6, uri3, imageMattingStep2, preUploadStep2, uriH, str6, jqlVar3, function1, templateLivephotoVideoMatting$runMattingPipeline$12) != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    public final void W(@NotNull CoroutineScope scope, @NotNull String sourceVideoUri, @NotNull File maskOutputFile, @NotNull a callback, @Nullable String videoKey, @Nullable jql artifactStore) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(sourceVideoUri, "sourceVideoUri");
        Intrinsics.checkNotNullParameter(maskOutputFile, "maskOutputFile");
        Intrinsics.checkNotNullParameter(callback, "callback");
        w();
        this.mattingJob = BuildersKt__Builders_commonKt.launch$default(scope, Dispatchers.getIO(), null, new TemplateLivephotoVideoMatting$start$1(this, sourceVideoUri, maskOutputFile, videoKey, artifactStore, callback, null), 2, null);
    }

    public final Object X(String str, Uri uri, Uri uri2, Function1<? super Integer, Unit> function1, Continuation<? super ImageMattingResultRspData> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        ImageMattingRequest imageMattingRequest = new ImageMattingRequest();
        imageMattingRequest.setRequestId(str);
        imageMattingRequest.setSessionId(str);
        imageMattingRequest.setImageUri(uri.toString());
        imageMattingRequest.setImageBackUriList(CollectionsKt.listOf(uri2.toString()));
        imageMattingRequest.setMaskUri(uri2.toString());
        imageMattingRequest.setExtension(MapsKt.mapOf(TuplesKt.to("needImageStrokeCoords", Boxing.boxInt(1))));
        imageMattingRequest.setTimeout(30000);
        A().r(imageMattingRequest, new f(new Ref.ObjectRef(), function1, str, new Ref.BooleanRef(), cancellableContinuationImpl, this));
        cancellableContinuationImpl.invokeOnCancellation(new g());
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final Object Z(String str, Uri uri, Continuation<? super fse> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        PreUploadRequest preUploadRequest = new PreUploadRequest();
        preUploadRequest.setRequestId(str);
        preUploadRequest.setUri(uri.toString());
        hnp.d("TemplateLivephotoMatting", "intent suspendPreUpload sessionId=" + str + " uri=" + uri);
        A().u(preUploadRequest, new h(cancellableContinuationImpl, str, this));
        cancellableContinuationImpl.invokeOnCancellation(new i(str, this));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final Object a0(String str, Uri uri, Uri uri2, ImageMattingStep imageMattingStep, PreUploadStep preUploadStep, Uri uri3, Function1<? super Integer, Unit> function1, Continuation<? super LivephotoMattingRspData> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        LivephotoMattingRequest livephotoMattingRequest = new LivephotoMattingRequest();
        livephotoMattingRequest.setRequestId(str);
        livephotoMattingRequest.setSessionId(str);
        livephotoMattingRequest.setSrcType(MimeTypes.BASE_TYPE_VIDEO);
        livephotoMattingRequest.setMaskType("cloudGen");
        livephotoMattingRequest.setCoverFrameIndex(Boxing.boxInt(0));
        livephotoMattingRequest.setCoverUri(uri.toString());
        livephotoMattingRequest.setCoverObjId(imageMattingStep.getObjId());
        livephotoMattingRequest.setBucketName(imageMattingStep.getBucketName());
        livephotoMattingRequest.setMaskUri(imageMattingStep.getImageMaskUri().toString());
        livephotoMattingRequest.setVideoUri(uri2.toString());
        livephotoMattingRequest.setVideoObjId(preUploadStep != null ? preUploadStep.getObjId() : null);
        livephotoMattingRequest.setVideoBucketName(preUploadStep != null ? preUploadStep.getBucketName() : null);
        livephotoMattingRequest.setVideoBackUri(uri3.toString());
        String objId = preUploadStep != null ? preUploadStep.getObjId() : null;
        hnp.d("TemplateLivephotoMatting", "intent createLivephotoMatting sessionId=" + str + " videoObjId=" + objId + " coverObjId=" + imageMattingStep.getObjId() + " videoUri=" + uri2 + " writeBack=" + uri3);
        A().s(livephotoMattingRequest, new j(cancellableContinuationImpl, str, this, function1));
        cancellableContinuationImpl.invokeOnCancellation(new k(str, this));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final void w() {
        Job job = this.mattingJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.mattingJob = null;
        x();
    }

    public final void x() {
        Object objM4889constructorimpl;
        String str = this.activeSessionId;
        if (str == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            n1 n1VarA = A();
            CancelRequest cancelRequest = new CancelRequest();
            cancelRequest.setRequestId(str);
            objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(n1VarA.q(cancelRequest)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            hnp.g("TemplateLivephotoMatting", "cancelRequest failed: " + thM4892exceptionOrNullimpl.getMessage());
        }
        this.activeSessionId = null;
    }

    public final CloudProbeResult z(ImageMattingStep imageStep, int coverWidth, int coverHeight, String videoKey) {
        List<Integer> listG = imageStep.g();
        List<List<Integer>> listF = imageStep.f();
        i94 i94Var = i94.a;
        i94.ValidationResult validationResultB = i94Var.b(listG, listF, coverWidth, coverHeight);
        if (validationResultB.getValid()) {
            i94.ValidationResult validationResultD = i94Var.d(this.appContext, imageStep.getImageMaskUri());
            if (validationResultD.getValid()) {
                return CloudProbeResult.SUPPORTED;
            }
            hnp.g("TemplateLivephotoMatting", "cover subject mask invalid reason=" + validationResultD.getReason() + " size=" + coverWidth + "x" + coverHeight + " key=" + videoKey);
            return CloudProbeResult.NOT_SUPPORTED;
        }
        hnp.g("TemplateLivephotoMatting", "cover subject geometry invalid reason=" + validationResultB.getReason() + " bbox=" + listG + " coordsCount=" + (listF != null ? listF.size() : 0) + " size=" + coverWidth + "x" + coverHeight + " key=" + videoKey);
        return CloudProbeResult.NOT_SUPPORTED;
    }
}
